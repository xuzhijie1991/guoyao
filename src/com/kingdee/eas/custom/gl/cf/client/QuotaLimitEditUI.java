/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.custom.commonutil.utils.ClientUtils;
import com.kingdee.eas.framework.*;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.swing.KDFormattedTextField;

/**
 * output class name
 */
public class QuotaLimitEditUI extends AbstractQuotaLimitEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(QuotaLimitEditUI.class);
    
    /**
     * output class constructor
     */
    public QuotaLimitEditUI() throws Exception
    {
        super();
    }
    /**
     * output loadFields method
     */
    public void loadFields()
    {
        super.loadFields();
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    @Override
    public void onLoad() throws Exception {
    	// TODO Auto-generated method stub
    	super.onLoad();
    	this.dataSouce.setEnabled(false);
    	btnSubmit.setVisible(false);
    	ClientUtils.editNumberFormat(new KDFormattedTextField[]{txtactAmountRI, txttaxLimit});
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.QuotaLimitFactory.getRemoteInstance();
    }

    /**
     * output createNewDetailData method
     */
    protected IObjectValue createNewDetailData(KDTable table)
    {
		
        return null;
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.QuotaLimitInfo objectValue = new com.kingdee.eas.custom.gl.cf.QuotaLimitInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}