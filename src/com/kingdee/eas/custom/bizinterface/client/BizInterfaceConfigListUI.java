/**
 * 业务接口配置
 */
package com.kingdee.eas.custom.bizinterface.client;

import java.awt.event.*;
import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.framework.*;

/**
 * 业务接口配置ListUI
 */
public class BizInterfaceConfigListUI extends AbstractBizInterfaceConfigListUI
{
    private static final Logger logger = CoreUIObject.getLogger(BizInterfaceConfigListUI.class);
    
    /**
     * output class constructor
     */
    public BizInterfaceConfigListUI() throws Exception
    {
        super();
    }

   /**
    * 界面重载
    */
    public void onLoad() throws Exception {
    	super.onLoad();
    }
    
    /**
     * output storeFields method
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
        return com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo objectValue = new com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo();
		
        return objectValue;
    }

}