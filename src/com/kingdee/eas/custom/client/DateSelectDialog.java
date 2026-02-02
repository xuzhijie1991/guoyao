/**
 * output package name
 */
package com.kingdee.eas.custom.client;

import java.awt.event.*;
import java.util.Date;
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
public class DateSelectDialog extends AbstractDateSelectDialog
{
    private static final Logger logger = CoreUIObject.getLogger(DateSelectDialog.class);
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
    public DateSelectDialog() throws Exception
    {
        super();
    }

    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.btnConfirm.setEnabled(true);
    	this.chooseDate.setValue(new Date());
    }

    @Override
    public void actionConfirm_actionPerformed(ActionEvent e) throws Exception {
    	if (this.chooseDate.getValue() == null) {
    		MsgBox.showError("请选择数日期");
    	} else {
			this.pageData.put("chooseDate", this.chooseDate.getValue());
			this.destroyWindow();
    	}
    }
}