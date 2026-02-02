package com.kingdee.eas.custom.client;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JFileChooser;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Footer;
import org.apache.poi.ss.usermodel.Header;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.eas.framework.report.util.RptTableHeader;

/**
 * Excel导出公共类
  */
public class ExcelXLSX {
	
	public static String SelectFile() {
		String filePath = "";
		JFileChooser chooser = new JFileChooser();
		chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
		int returnVal = chooser.showOpenDialog(null);
		if (returnVal == 0) {
			filePath = chooser.getSelectedFile().getAbsolutePath();
		}
		return filePath;
	}
	
	public static <T> List<List<T>> splistList(List<T> list,int subNum) {
        List<List<T>> tNewList = new ArrayList<List<T>>();
        int priIndex = 0;
        int lastPriIndex = 0;
        int insertTimes = list.size()/subNum;
        List<T> subList = new ArrayList<T>();
        for (int i = 0;i <= insertTimes;i++) {
            priIndex = subNum*i;
            lastPriIndex = priIndex + subNum;
            if (i == insertTimes) {
                subList = list.subList(priIndex,list.size());
            } else {
                subList = list.subList(priIndex,lastPriIndex);
            }
            if (subList.size() > 0) {
                tNewList.add(subList);
            }
        }
        return tNewList;
    }

	public static <T> Workbook export2Excel(List<IncomeBookInternalHeadBean> resultList
			, List<String> periodList, RptTableHeader tableHeader) throws Exception {
		Workbook newWorkBook2007 = new XSSFWorkbook();
		Sheet sheet = newWorkBook2007.createSheet("sheet1");
		// 设置题头
		Header header = sheet.getHeader();
		header.setCenter("");
		// 设置脚注
		Footer footer = sheet.getFooter();
		footer.setCenter("");
		int[] columnWidths = new int[tableHeader.getColumnCount()];
		// 创建表头
		String[] columnNames = new String[tableHeader.getColumnCount()];
		for(int i = 0; i < tableHeader.getColumnCount(); i ++) {
			columnNames[i] = tableHeader.getColumn(i).getName();
		}
		createTableHeader(sheet, 0, "", columnNames, columnWidths);
		// 填充表内容
		createTableContent(sheet, 1, resultList, periodList);
		return newWorkBook2007;
	}

	private static void createTableHeader(Sheet sheet, int index,String headerTitle, String[] columnNames, int[] columnWidths) {

		Row headerRow = sheet.createRow(index);
		// 设置字体
		Font font = sheet.getWorkbook().createFont();
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);// 粗体显示
		// 设置背景色
		CellStyle style = sheet.getWorkbook().createCellStyle();
		style.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setFont(font);
		for (int i = 0; i < columnNames.length; i++) {
			Cell headerCell = headerRow.createCell(i);
			headerCell.setCellStyle(style);
			headerCell.setCellValue(columnNames[i]);
		}
		for (int i = 0; i < columnNames.length; i++) {
			columnWidths[i] = (columnNames[i].getBytes().length + 2) * 256;
			sheet.setColumnWidth(i, columnWidths[i]);
		}
	}
	
	private static void fillCell(Object object, Cell cell) {
		String content = null;
		if(object == null) return;
		if (object  instanceof Date) {// 对日期格式进行特殊处理
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			content = sdf.format((Date) object);
			cell.setCellValue(content);
		}else if (object  instanceof BigDecimal) {// 对日期格式进行特殊处理
			 cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			 Double str =  Double.parseDouble(object.toString());
			 cell.setCellValue(str);
		} else {
			content = object.toString();
			  Boolean isNum = false;//data是否为数值型
                Boolean isInteger=false;//data是否为整数
                Boolean isPercent=false;//data是否为百分数
                if (content != null || "".equals(content)) {
                    //判断data是否为数值型
                    isNum = content.toString().matches("^(-?\\d+)(\\.\\d+)?$");
                    //判断data是否为整数（小数部分是否为0）
                    isInteger=content.toString().matches("^[-\\+]?[\\d]*$");
                    //判断data是否为百分数（是否包含“%”）
                    isPercent=content.toString().contains("%");
                }
               
                //如果单元格内容是数值类型，涉及到金钱（金额、本、利），则设置cell的类型为数值型，设置data的类型为数值类型
                if (isNum && !isPercent) {
                    cell.setCellType(Cell.CELL_TYPE_NUMERIC);
                    // 设置单元格内容为double类型
                   Double str =  Double.parseDouble(content.toString());
                   if(str.toString().contains("E")){
                	   cell.setCellValue(content.toString());
                   }else{
                	   cell.setCellValue(str);
                   }
                } else {
                    // 设置单元格内容为字符型
                	cell.setCellValue(content.toString());
                }
		}
	}

	private static <T> void createTableContent(Sheet sheet, int rowIndexBegin
			,List<IncomeBookInternalHeadBean> resultList
			, List<String> periodList) throws Exception {
		for(int i = 0; i < resultList.size(); i ++) {
			IncomeBookInternalHeadBean result = resultList.get(i);
			Row row = sheet.createRow(rowIndexBegin++);
			int cellIndex = 0;
			fillCell(result.getCompany(), row.createCell(cellIndex++));
			fillCell(result.getContractNumber(), row.createCell(cellIndex++));
			fillCell(result.getVersion(), row.createCell(cellIndex++));
			fillCell(result.getTenantName(), row.createCell(cellIndex++));
			fillCell(result.getRentType(), row.createCell(cellIndex++));
			fillCell(result.getIncomeType(), row.createCell(cellIndex++));
			fillCell(result.getDepartment(), row.createCell(cellIndex++));
			fillCell(result.getRate(), row.createCell(cellIndex++));
			fillCell(result.getLevel1(), row.createCell(cellIndex++));
			fillCell(result.getLevel2(), row.createCell(cellIndex++));
			fillCell(result.getLevel3(), row.createCell(cellIndex++));
			fillCell(result.getStartDate(), row.createCell(cellIndex++));
			fillCell(result.getEndDate(), row.createCell(cellIndex++));
			fillCell(result.getPackageDate(), row.createCell(cellIndex++));
			fillCell(result.getIssueDate(), row.createCell(cellIndex++));
			fillCell(result.getOutDate(), row.createCell(cellIndex++));
			Map<String, BigDecimal> map = new HashMap<String, BigDecimal>();
			for(int k = 0; k < result.getBodyList().size(); k ++) {
				IncomeBookInternalBodyBean body = result.getBodyList().get(k);
				map.put(body.getPeriod(), body.getAmount().add(body.getSubAmount()));
			}
			for(int k = 0; k < periodList.size(); k ++) {
				String period = periodList.get(k);
				fillCell(map.get(period), row.createCell(cellIndex++));
			}
		}
	}
	
	public static void saveWorkBookTemp(Workbook workbook, String dstFile) {
		File file = new File(dstFile);
		OutputStream os = null;
		try {
			os = new FileOutputStream(file);
			workbook.write(os);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (os != null) {
				try {
					os.close();
				} catch (IOException e) {
					System.out.println(e);
				}
			}
		}
	}
}