package com.kingdee.eas.custom.commonutil.utils;

import java.text.DecimalFormat;

import javax.swing.text.NumberFormatter;

import com.kingdee.bos.ctrl.kdf.table.IColumn;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.swing.KDFormattedTextField;
import com.kingdee.bos.ui.face.ItemAction;

public class ClientUtils {
	public static void removeBtn(ItemAction[] actionBtns){
		if (actionBtns == null) {
			return;
		}
		for (int i = 0; i < actionBtns.length; i++) {
			ItemAction itemAction = actionBtns[i];
			itemAction.setVisible(false);
			itemAction.setEnabled(false);
		}
	}
	
	private static final String DEFAULT_NUMBER_FORMAT = "###,###,##0.00";
	public static void listNumberFormat(KDTable tblMain, String[] columnNames){
		listNumberFormat(tblMain, columnNames, DEFAULT_NUMBER_FORMAT);
	}
	public static void listNumberFormat(KDTable tblMain, String[] columnNames, String format){
		if (tblMain == null) {
			return;
		}
		for (int i = 0; i < columnNames.length; i++) {
			tblMain.getColumn(columnNames[i]).getStyleAttributes().setNumberFormat(format);
		}
	}
	
	public static void editNumberFormat(KDFormattedTextField[] formattedTextFields) {
		// TODO Auto-generated method stub
		editNumberFormat(formattedTextFields, DEFAULT_NUMBER_FORMAT);
	}
	public static void editNumberFormat(KDFormattedTextField[] formattedTextFields, String format) {
		// TODO Auto-generated method stub
		for (int i = 0; i < formattedTextFields.length; i++) {
			formattedTextFields[i].setDisplayFormatter(new NumberFormatter(new DecimalFormat(format)));
		}
	}
	
	public static void setWidth150(KDTable tblMain, String[] columnNames){
		setWidthCustom(tblMain, columnNames, 150);
	}
	public static void setWidth200(KDTable tblMain, String[] columnNames){
		setWidthCustom(tblMain, columnNames, 200);
	}
	public static void setWidthCustom(KDTable tblMain, String[] columnNames, int width){
		if (tblMain == null) {
			return;
		}
		for (int i = 0; i < columnNames.length; i++) {
			IColumn column = tblMain.getColumn(columnNames[i]);
			if (column == null) {
				continue;
			}
			column.setWidth(width);
		}
	}
}
