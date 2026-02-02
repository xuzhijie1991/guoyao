/**
 * 进项认证单
 * @author weishengli
 * @date 2019.09.11
 * @description 税务·进项认证中间单据EditUI
 */
package com.kingdee.eas.custom.businessbills.client;

import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;

/**
 * 进项认证单
 * @see com.kingdee.eas.custom.businessbills.client.IncomeCertificationEditUI
 */
public class IncomeCertificationEditUI extends AbstractIncomeCertificationEditUI
{
    /**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = -6965302768329208019L;
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(IncomeCertificationEditUI.class);
    
    /**
     * UI构造
     */
    public IncomeCertificationEditUI() throws Exception
    {
        super();
    }
    
    /**
     * 界面重载
     */
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	//分录明细标识
    	this.kdtEntry_detailPanel.setVisible(false);
    	this.kdtEntry_detailPanel.setTitle("发票明细");//标题
    	this.kdtEntry_detailPanel.getAddNewLineButton().setVisible(false);//新增分录按钮·不可见
    	this.kdtEntry_detailPanel.getInsertLineButton().setVisible(false);//插入分录按钮·不可见
    	this.kdtEntry_detailPanel.getRemoveLinesButton().setVisible(false);//删除分录按钮·不可见
    	logger.info("界面重载...");
    }
    
    /**
     * 加载字段
     */
    public void loadFields()
    {
        super.loadFields();
    }

    /**
     * 字段存储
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
        return com.kingdee.eas.custom.businessbills.IncomeCertificationFactory.getRemoteInstance();
    }

    /**
     *创建新数据
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.IncomeCertificationInfo objectValue = new com.kingdee.eas.custom.businessbills.IncomeCertificationInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
        return objectValue;
    }

}