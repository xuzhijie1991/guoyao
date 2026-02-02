/**
 * output package name
 */
package com.kingdee.eas.custom.bizinterface.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class BizInterfaceConfigEditUI extends AbstractBizInterfaceConfigEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(BizInterfaceConfigEditUI.class);
    
    /**
     * output class constructor
     */
    public BizInterfaceConfigEditUI() throws Exception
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

    /**
     * 界面重载
     */
    public void onLoad() throws Exception {
    	super.onLoad();
    	kdtEntry4Filter_detailPanel.setTitle("数据过滤");
    	kdtEntry4UserFilter_detailPanel.setTitle("用户过滤");
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo objectValue = new com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}