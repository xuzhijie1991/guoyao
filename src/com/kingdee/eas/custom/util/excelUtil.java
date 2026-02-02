package com.kingdee.eas.custom.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JFileChooser;

import org.apache.poi4cp.hssf.usermodel.HSSFCellStyle;
import org.apache.poi4cp.hssf.usermodel.HSSFFont;
import org.apache.poi4cp.hssf.usermodel.HSSFRow;
import org.apache.poi4cp.hssf.usermodel.HSSFSheet;
import org.apache.poi4cp.hssf.usermodel.HSSFWorkbook;
import org.apache.poi4cp.hssf.util.CellRangeAddress;
import org.apache.poi4cp.hssf.util.HSSFColor;
import org.apache.poi4cp.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi4cp.ss.usermodel.Cell;
import org.apache.poi4cp.ss.usermodel.CellStyle;
import org.apache.poi4cp.ss.usermodel.DataFormat;
import org.apache.poi4cp.ss.usermodel.DataFormatter;
import org.apache.poi4cp.ss.usermodel.DateUtil;
import org.apache.poi4cp.ss.usermodel.Row;
import org.apache.poi4cp.ss.usermodel.Sheet;
import org.apache.poi4cp.ss.usermodel.Workbook;
import org.apache.poi4cp.ss.usermodel.WorkbookFactory;

import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

public class excelUtil {

	/**
	 * 导入逻辑代码
	 * @param tblMain
	 * @return
	 * @throws Exception
	 */
	public static List<Map<String, Object>> setExcelImport(int rowStart) throws Exception {
		Date date = new Date();
		//注意日期格式是HH-mm-SS，不是HH:mm:SS   Excel文件名不允许有":"
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm-SS");  
		String now = sdf.format(date);
		//获取用户选择的导入的文件
		String url = null ;
		String dec = null ;
		JFileChooser chooser = new JFileChooser();
		chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);//设置只能选择文件
		int returnVal = chooser.showOpenDialog(null);
		if(returnVal == JFileChooser.APPROVE_OPTION) {
			url =chooser.getSelectedFile().getPath() ;
		}
		if(url==null){
			throw new EASBizException(new NumericExceptionSubItem("","请选择excel"));
		}
		File fileParent = new File(url);
		InputStream inputStream = new FileInputStream(fileParent);
		String fileName  = fileParent.getName();
		String fileType  = fileName.substring(fileName.lastIndexOf("."));
		if (!fileType.toUpperCase().equals(".XLS")&&!fileType.toUpperCase().equals(".XLSX")) {
			throw new EASBizException(new NumericExceptionSubItem("","文件类型错误"));
		}
		return readeExcelData(inputStream,0,2,rowStart);
	}

	/**
	 * 导入逻辑代码
	 * @param excelInputSteam 输入流
	 * @param sheetNumber  sheet页号
	 * @param headerNumber 头部行号
	 * @param rowStart  数据开始行
	 * @return
	 * @throws IOException
	 * @throws InvalidFormatException
	 * @throws EASBizException
	 */
	public static List<Map<String, Object>> readeExcelData(InputStream excelInputSteam,
			int sheetNumber,
			int headerNumber,
			int rowStart) throws IOException, InvalidFormatException, EASBizException {
		try {
			//需要的变量以及要返回的数据
			List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
			List<String> headers = new ArrayList<String>();
			//生成工作表
			Workbook workbook = WorkbookFactory.create(excelInputSteam);
			Sheet sheet = workbook.getSheetAt(sheetNumber);
			Row header = sheet.getRow(headerNumber);
			//最后一行数据
			int rowEnd = sheet.getLastRowNum();
			DataFormatter dataFormatter = new DataFormatter();
			//获取标题信息
			for (int i = 0; i < header.getLastCellNum(); ++i) {
				Cell cell = header.getCell(i);
				headers.add(dataFormatter.formatCellValue(cell));
			}
			//获取内容信息
			for (int i = rowStart; i <= rowEnd; ++i) {
				Row currentRow = sheet.getRow(i);
				if (currentRow == null) {
					continue;
				}
				Map<String, Object> dataMap = new HashMap<String, Object>();
				for (int j = 0; j < currentRow.getLastCellNum(); ++j) {
					//将null转化为Blank
					Cell data = currentRow.getCell(j, Row.CREATE_NULL_AS_BLANK);
					if (data == null) {     //感觉这个if有点多余
						dataMap.put(headers.get(j), null);
					} else {
						switch (data.getCellType()) {   //不同的类型分别进行存储
						case Cell.CELL_TYPE_STRING:
							dataMap.put(headers.get(j), data.getRichStringCellValue().getString());
							break;
						case Cell.CELL_TYPE_NUMERIC:
							if(!headers.get(j).equals("period")){
								if (DateUtil.isCellDateFormatted(data)) {
									dataMap.put(headers.get(j), data.getDateCellValue());
								} else {
									dataMap.put(headers.get(j), data.getNumericCellValue());
								}
							}else{
								data.setCellType(Cell.CELL_TYPE_STRING);
								dataMap.put(headers.get(j), data.getStringCellValue());
							}
							break;
						case Cell.CELL_TYPE_FORMULA:
							dataMap.put(headers.get(j), data.getCellFormula());
							break;
						case Cell.CELL_TYPE_BOOLEAN:
							dataMap.put(headers.get(j), data.getBooleanCellValue());
							break;
						default:
							dataMap.put(headers.get(j), null);
						}
					}
				}
				result.add(dataMap);
			}
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			throw new EASBizException(new NumericExceptionSubItem("","数据导入异常，失败原因为："+e.getLocalizedMessage()));
		}finally{
			try {
				excelInputSteam.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	/**
	 * 模板导出
	 * @param key 行名称
	 * @param value 行名
	 * @param name 单据名称
	 * @throws EASBizException
	 */
	public static void Template(String[] key,String[] value,String name) throws EASBizException{
		try {
			JFileChooser chooser = new JFileChooser();
			chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);//设置只能选择目录
			int returnVal = chooser.showOpenDialog(null);
			//获取用户选择的导出路径
			String url = null ;
			if(returnVal == JFileChooser.APPROVE_OPTION) {
				url =chooser.getSelectedFile().getPath() ;
			}
			if(returnVal == 0){
				File file = new File(url+"\\"+name+"模板.xls");
				HSSFWorkbook workBook = new HSSFWorkbook();
				//设置字体样式
				HSSFFont font = workBook.createFont();
				font.setColor(HSSFColor.BLACK.index);                 // 颜色
				font.setFontHeightInPoints((short) 15);             // 字体大小
				font.setFontName("仿宋_GB2312");                     // 字体
				font.setBoldweight(HSSFFont.BOLDWEIGHT_NORMAL);     // 加粗
				//设置单元格样式
				HSSFCellStyle cellStyle = workBook.createCellStyle();
				cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); //下边框
				cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);   //左边框
				cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);    //上边框
				cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);  //右边框

				cellStyle.setAlignment(HSSFCellStyle.ALIGN_JUSTIFY);
				cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);   
				//cellStyle.setFillForegroundColor(HSSFColor.RED.index);           //设置前景色 
				cellStyle.setFillBackgroundColor(HSSFColor.LIGHT_YELLOW.index);    //设置背景颜色    
				cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中
				//设置日期格式  其他类型的字段，也在cellStyle下设置
				//cellStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat(“m/d/yy h:mm”));  
				cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中

				//建立新的sheet对象（excel的表单）
				HSSFSheet sheet = workBook.createSheet(name);       //创建工作表（Excel页签）
				sheet.setDefaultRowHeightInPoints(10);                //设置行高
				HSSFRow row = sheet.createRow(0); //创建Excel的第一行
				row.createCell(0).setCellValue(name);        //给第一行的单元格赋值    
				row.getCell(0).setCellStyle(cellStyle);
				row.getCell(0).getCellStyle().setFont(font);         //设置字体格式   (注意：字体样式写在单元格样式后)
				//row1.setRowStyle(cellStyle);                       //将样式应用到行，但有些样式只对单元格起作用
				//合并单元格          构造参数依次为起始行，截至行，起始列， 截至列
				sheet.addMergedRegion(new CellRangeAddress(0,0,0,key.length));
				HSSFRow row0 = sheet.createRow(1);
				CellStyle style1 = workBook.createCellStyle();
				style1.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中 
				style1.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中
				// 设置为文本格式，防止变成科学计数法
				DataFormat format = workBook.createDataFormat();
				style1.setDataFormat(format.getFormat("@"));
				CellStyle style2 = workBook.createCellStyle();
				style2.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中 
				style2.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中
				HSSFRow row1 = sheet.createRow(2);
				for (int i = 0; i < value.length; i++) {
					sheet.setDefaultColumnStyle(i, style1);//设置整列单元格数据格式为文本
					sheet.setColumnWidth(i, 30*256);
					row0.createCell(i).setCellValue(value[i]);
					row1.createCell(i).setCellValue(key[i]);
					row1.getCell(i).setCellStyle(style2);
				}
				//File srcFile = new File(url);
				if(file.exists()){  //当文件已存在时，
					//处理方式二：
					//将Excel复制到指定地方在创建新的Excel。
					//cutFile(srcFile, decFile);

					//处理方式一：
					//删除原有 。导出时，最好关闭原有的Excel，并且打卡新导出的Excel时，最好刷新下当前文件夹，以为重复操作有时会存在缓存。
					file.delete();
				}
				OutputStream fileOut = new FileOutputStream(file);
				workBook.write(fileOut);
				fileOut.close();
				MsgBox.showConfirm2(name+"模板导出成功！");
			}
		} catch (Exception e2) {
			// TODO: handle exception
			e2.printStackTrace();
			throw new  EASBizException(new NumericExceptionSubItem("","模板导出失败，失败原因："+e2.getMessage()));
		}
	}
	
	/**
	 * 朱峻宵：判断字符串是否为合法日期
	 * @param strDate
	 * @return
	 */
	public static boolean isValidDate(String strDate) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        try {
            // 设置lenient为false. 否则SimpleDateFormat会比较宽松地验证日期，比如2018-02-29会被接受，并转换成2018-03-01 
            
            format.setLenient(false);
            Date date = format.parse(strDate);
            
            //判断传入的yyyy年-MM月-dd日 字符串是否为数字
            String[] sArray = strDate.split("-");
            for (String s : sArray) {
                boolean isNum = s.matches("[0-9]+");
                //+表示1个或多个（如"3"或"225"），*表示0个或多个（[0-9]*）（如""或"1"或"22"），?表示0个或1个([0-9]?)(如""或"7")
                if (!isNum) {
                    return false;
                }
            }
        } catch (Exception e) {
            // e.printStackTrace();
            // 如果throw java.text.ParseException或者NullPointerException，就说明格式不对
            return false;
        }
 
        return true;
	}
}
