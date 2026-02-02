/**
 * output package name
 */
package com.kingdee.eas.custom.client;

import java.awt.event.*;

import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.base.permission.client.util.UITools;
import com.kingdee.eas.custom.ExcelUtil;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class BLInit extends AbstractBLInit
{
    private static final Logger logger = CoreUIObject.getLogger(BLInit.class);
    
    /**
     * output class constructor
     */
    public BLInit() throws Exception
    {
        super();
    }

    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.btnSelectHead.setEnabled(true);
    	this.btnSelectEntry.setEnabled(true);
    	this.btnSelectAssEntry.setEnabled(true);
    	this.btnImpHead.setEnabled(true);
    	this.btnImpEntry.setEnabled(true);
    	this.btnImpAssEntry.setEnabled(true);
    	this.btnSelectHead2.setEnabled(true);
    	this.btnCalculateTax.setEnabled(true);
    }

    @Override
    public void actionSelectHead_actionPerformed(ActionEvent e)
    		throws Exception {
    	String filePath = ExcelUtil.SelectFile();
		this.txtHead.setText(filePath);
    }
    
    @Override
    public void actionSelectEntry_actionPerformed(ActionEvent e)
    		throws Exception {
    	String filePath = ExcelUtil.SelectFile();
		this.txtEntry.setText(filePath);
    }
    
    @Override
    public void actionSelectAssEntry_actionPerformed(ActionEvent e)
    		throws Exception {
    	String filePath = ExcelUtil.SelectFile();
		this.txtAssEntry.setText(filePath);
    }
    
    @Override
    public void actionSelectHead2_actionPerformed(ActionEvent e)
    		throws Exception {
    	String filePath = ExcelUtil.SelectFile();
    	this.txtHead2.setText(filePath);
    }
    
    @Override
    public void actionImpHead_actionPerformed(ActionEvent e) throws Exception {
    	final String filePath = this.txtHead.getText();
    	if(filePath == null || "".equals(filePath)) {
    		MsgBox.showError("请先选择文件");
    		SysUtil.abort();
    	}
    	LongTimeDialog dialog = UITools.getDialog(this);
    	dialog.setLongTimeTask(new ILongTimeTask() {
	    	public Object exec() throws Exception {
		    	Thread.sleep(500); 
		    	long startTime = System.currentTimeMillis();
		    	try {
		    		BLImportUtil.impHead(filePath);
		    		long endTime = System.currentTimeMillis();
			    	long disTime = endTime - startTime;
			    	MsgBox.showInfo("导入完成，耗时【" + disTime + "】毫秒");
		    	} catch (Exception ex) {
		    		MsgBox.showError(ex.getMessage());
		    	}
		    	return null;
	    	}
    	    public void afterExec(Object result) throws Exception {}
	    });
	    dialog.show();
    }
    
    @Override
    public void actionImpEntry_actionPerformed(ActionEvent e) throws Exception {
    	final String filePath = this.txtEntry.getText();
    	if(filePath == null || "".equals(filePath)) {
    		MsgBox.showError("请先选择文件");
    		SysUtil.abort();
    	}
    	LongTimeDialog dialog = UITools.getDialog(this);
    	dialog.setLongTimeTask(new ILongTimeTask() {
	    	public Object exec() throws Exception {
		    	Thread.sleep(500); 
		    	long startTime = System.currentTimeMillis();
		    	try {
		    		BLImportUtil.impEntry(filePath);
		    		long endTime = System.currentTimeMillis();
			    	long disTime = endTime - startTime;
			    	MsgBox.showInfo("导入完成，耗时【" + disTime + "】毫秒");
		    	} catch (Exception ex) {
		    		MsgBox.showError(ex.getMessage());
		    	}
		    	return null;
	    	}
    	    public void afterExec(Object result) throws Exception {}
	    });
	    dialog.show();
    }
    
    @Override
    public void actionImpAssEntry_actionPerformed(ActionEvent e)
    		throws Exception {
    	final String filePath = this.txtAssEntry.getText();
    	if(filePath == null || "".equals(filePath)) {
    		MsgBox.showError("请先选择文件");
    		SysUtil.abort();
    	}
    	LongTimeDialog dialog = UITools.getDialog(this);
    	dialog.setLongTimeTask(new ILongTimeTask() {
	    	public Object exec() throws Exception {
		    	Thread.sleep(500); 
		    	long startTime = System.currentTimeMillis();
		    	try {
		    		BLImportUtil.impAssEntry(filePath);
		    		long endTime = System.currentTimeMillis();
			    	long disTime = endTime - startTime;
			    	MsgBox.showInfo("导入完成，耗时【" + disTime + "】毫秒");
		    	} catch (Exception ex) {
		    		MsgBox.showError(ex.getMessage());
		    	}
		    	return null;
	    	}
    	    public void afterExec(Object result) throws Exception {}
	    });
	    dialog.show();
    }
    
    @Override
    public void actionImpTax_actionPerformed(ActionEvent e) throws Exception {
    	final String filePath = this.txtHead2.getText();
    	if(filePath == null || "".equals(filePath)) {
    		MsgBox.showError("请先选择文件");
    		SysUtil.abort();
    	}
    	LongTimeDialog dialog = UITools.getDialog(this);
    	dialog.setLongTimeTask(new ILongTimeTask() {
	    	public Object exec() throws Exception {
		    	Thread.sleep(500); 
		    	long startTime = System.currentTimeMillis();
		    	try {
		    		BLImportUtil.impHead2(filePath);
		    		long endTime = System.currentTimeMillis();
			    	long disTime = endTime - startTime;
			    	MsgBox.showInfo("导入完成，耗时【" + disTime + "】毫秒");
		    	} catch (Exception ex) {
		    		MsgBox.showError(ex.getMessage());
		    	}
		    	return null;
	    	}
    	    public void afterExec(Object result) throws Exception {}
	    });
	    dialog.show();
    }
}