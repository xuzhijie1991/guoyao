/**
 * output package name
 */
package com.kingdee.eas.custom.client;

import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class FilePathSelect extends AbstractFilePathSelect
{
    private static final Logger logger = CoreUIObject.getLogger(FilePathSelect.class);
    
    private Map<String, Object> pageData = new HashMap<String, Object>();
    
    public Map<String, Object> getPageData() {
		return pageData;
	}

	public void setPageData(Map<String, Object> pageData) {
		this.pageData = pageData;
	}
	
    /**
     * output class constructor
     */
    public FilePathSelect() throws Exception
    {
        super();
    }
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.filePath.setEditable(false);
    	this.btnConfirm.setEnabled(true);
    	this.btnSelect.setEnabled(true);
    }

    @Override
    public void actionSelect_actionPerformed(ActionEvent e) throws Exception {
    	String filePath = ExcelXLSX.SelectFile();
    	this.filePath.setText(filePath);
    }
    
    @Override
    public void actionConfirm_actionPerformed(ActionEvent e) throws Exception {
    	if(this.filePath.getText() == null || "".equals(this.filePath.getText())) {
    		MsgBox.showError("请选择文件路径");
    		return;
    	} 
    	this.pageData.put("filePath", this.filePath.getText());
		this.destroyWindow();
    }

}