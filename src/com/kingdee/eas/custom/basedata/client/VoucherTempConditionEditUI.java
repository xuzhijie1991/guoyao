/**
 * output package name
 */
package com.kingdee.eas.custom.basedata.client;

import java.awt.Dimension;
import java.awt.Toolkit;

import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;

/**
 * 预制证关联判断条件EditUI
 */
public class VoucherTempConditionEditUI extends AbstractVoucherTempConditionEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(VoucherTempConditionEditUI.class);
    
    /**
     * UI构造
     */
    public VoucherTempConditionEditUI() throws Exception
    {
        super();
    }
    /**
     * 加载字段
     */
    public void loadFields()
    {
        super.loadFields();
    }

    /**
     * 界面重载
     */
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	//设置界面大小
    	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    	screenSize.setSize(350,250);
    	this.setPreferredSize(screenSize);
    }
    
    /**
     * 存储
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * 业务接口
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.basedata.VoucherTempConditionFactory.getRemoteInstance();
    }

    /**
     * 创建数据
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.basedata.VoucherTempConditionInfo objectValue = new com.kingdee.eas.custom.basedata.VoucherTempConditionInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}