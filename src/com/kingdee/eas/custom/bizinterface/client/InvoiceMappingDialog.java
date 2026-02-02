/**
 * output package name
 */
package com.kingdee.eas.custom.bizinterface.client;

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
public class InvoiceMappingDialog extends AbstractInvoiceMappingDialog
{
    private static final Logger logger = CoreUIObject.getLogger(InvoiceMappingDialog.class);
    private Map<String, String> pageData = new HashMap<String, String>();
    
    
    /**
     * output class constructor
     */
    public InvoiceMappingDialog() throws Exception
    {
        super();
        this.btnSend.setEnabled(true);
    }
    
    @Override
    protected void btnSend_actionPerformed(ActionEvent e) throws Exception {
    	if(this.taxJson.getText() == null || "".equals(this.taxJson.getText())) {
    		MsgBox.showError("«Î ‰»Î±®Œƒ");
    		return;
    	}
    	this.pageData.put("taxJson", this.taxJson.getText());
    	this.destroyWindow();
    }

	public void setPageData(Map<String, String> pageData) {
		this.pageData = pageData;
	}

	public Map<String, String> getPageData() {
		return pageData;
	}
}