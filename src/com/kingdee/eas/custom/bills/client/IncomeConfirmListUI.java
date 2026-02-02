/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class IncomeConfirmListUI extends AbstractIncomeConfirmListUI
{
    private static final Logger logger = CoreUIObject.getLogger(IncomeConfirmListUI.class);
    
    /**
     * output class constructor
     */
    public IncomeConfirmListUI() throws Exception
    {
        super();
    }
    
    @Override
    protected String getEditUIModal() {
    	return "com.kingdee.eas.base.uiframe.client.UINewTabFactory";
    }
    
    /**
     * output storeFields method
     */
    public void onLoad() throws Exception {
    	super.onLoad();
//    	this.actionLocate.setVisible(false);
//    	this.actionAddNew.setVisible(false);
//    	this.actionEdit.setVisible(false);
//    	this.actionRemove.setVisible(false);
//    	this.actionAttachment.setVisible(false);
//    	this.actionCreateTo.setVisible(false);
//    	this.actionWorkFlowG.setVisible(false);
//    	this.actionAuditResult.setVisible(false);
    }
    
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.IncomeConfirmFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.IncomeConfirmInfo objectValue = new com.kingdee.eas.custom.bills.IncomeConfirmInfo();
		
        return objectValue;
    }

}