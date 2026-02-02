/**
 * 预制凭证（税务）界面
 */
package com.kingdee.eas.custom.businessbills.client;

//import org.apache.log4j.Logger;
//import com.kingdee.bos.dao.query.IQueryExecutor;
//import com.kingdee.bos.metadata.IMetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
//import com.kingdee.bos.metadata.entity.FilterInfo;
//import com.kingdee.bos.metadata.entity.FilterItemInfo;
//import com.kingdee.bos.metadata.query.util.CompareType;
//import com.kingdee.bos.ui.face.CoreUIObject;

/**
 * output class name
 */
public class ActProVoucher4TaxListUI extends AbstractActProVoucher4TaxListUI
{
    /**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = -1832512610489268704L;
	//日志对象
	//private static final Logger logger = CoreUIObject.getLogger(ActProVoucher4TaxListUI.class);
    
    /**
     * UI构造
     */
    public ActProVoucher4TaxListUI() throws Exception
    {
        super();
    }
    
    /**
     * 界面重载
     */
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    }
    
    /**
     * 过滤
     */
    /*@Override
    protected IQueryExecutor getQueryExecutor(IMetaDataPK arg0,EntityViewInfo arg1) {
    	//条件承载
    	EntityViewInfo evi =new EntityViewInfo();
    	 //设置过滤
    	FilterInfo filter = new FilterInfo();
    	filter.getFilterItems().add(new FilterItemInfo("event","销项开票%",CompareType.LIKE));
    	filter.getFilterItems().add(new FilterItemInfo("event","进项认证%",CompareType.LIKE));
    	filter.setMaskString("#0 or #1 ");
    	evi.setFilter(filter);
    	return super.getQueryExecutor(arg0, evi);
    }*/
    
    /**
     * 字段存储
     */
    public void storeFields()
    {
        super.storeFields();
    }

}