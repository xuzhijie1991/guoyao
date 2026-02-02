package com.kingdee.eas.custom.bizinterface.client;
import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;

/**
 * 税务数据映射Edit界面
 * @author weishengli
 * @date 2019.10.23
 */
public class InvoiceMappingEditUI extends AbstractInvoiceMappingEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(InvoiceMappingEditUI.class);
    
    /**
     * UI构造
     */
    public InvoiceMappingEditUI() throws Exception
    {
        super();
    }
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.kdtMoreInvoiceEntry_detailPanel.setTitle("明细数据");
    	this.txttransNo.setVisible(false);
    }
    
    /**
     * 字段加载
     */
    public void loadFields()
    {
        super.loadFields();
    }

    /**
     * 存储字段
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo objectValue = new com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}