package com.kingdee.eas.custom;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.JFileChooser;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
	public static final int SHEET_0 = 0;
	public static final int SHEET_1 = 1;

	public static String SelectFile() {
		String filePath = "";
		JFileChooser chooser = new JFileChooser();

		ExcelFileFilter filter = new ExcelFileFilter(new String[] { "xls", "xlsx" },
				"Excel file(*.xls,*.xlsx)");
		chooser.setFileFilter(filter);
		int returnVal = chooser.showOpenDialog(null);
		if (returnVal == 0) {
			File file = chooser.getSelectedFile();
			filePath = file.getPath();
		}
		return filePath;
	}

	public static Workbook readExcelFile(String filePath) throws Exception {
		Workbook wb = null;
		String extString = filePath.substring(filePath.lastIndexOf("."));
		InputStream is = new FileInputStream(filePath);
		if (".xls".equals(extString)) {
			wb = new HSSFWorkbook(is);
		} else if (".xlsx".equals(extString)) {
			wb = new XSSFWorkbook(is);
		} else {
			wb = null;
		}
		System.out.println(wb.getSheetName(0));
		return wb;
	}
}
