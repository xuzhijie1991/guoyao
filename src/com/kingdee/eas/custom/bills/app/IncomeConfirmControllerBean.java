package com.kingdee.eas.custom.bills.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.custom.bills.IncomeConfirmCollection;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.custom.bills.IncomeConfirmInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.tm.im.client.CreatICVoucher4ThreadTask;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.MultiThreadUtils;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class IncomeConfirmControllerBean extends AbstractIncomeConfirmControllerBean
{
    private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.bills.app.IncomeConfirmControllerBean");
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model) throws BOSException, EASBizException {
    	//收入确认
    	IncomeConfirmInfo ici = (IncomeConfirmInfo) model;
    	//生成凭证数据集
    	List<StringBuffer>  dataList= (ArrayList<StringBuffer>) ici.get("dataList");
    	//如果数据集不为空，则标志为生成凭证操作
    	if(dataList != null && dataList.size() > 0){
    		//创建多线程处理任务
			MultiThreadUtils<StringBuffer> threadUtils = MultiThreadUtils.newInstance(5);
			ITask<ResultBean<String>, StringBuffer> task = new CreatICVoucher4ThreadTask();
			//上下文参数
			Map<String,Object> params = new HashMap<String, Object>();
			params.put("ctx", ctx);
			// 执行多线程处理，并返回处理结果
			ResultBean<List<ResultBean<String>>> resultBean = threadUtils.execute(dataList, params, task);
			List<ResultBean<String>> data = resultBean.getData();
			for (int i = 0; i < data.size(); i++) {
				//日志打印
				logger.error(data.get(i).getData());
			}
			return null;
    	}else{
    		return super._save(ctx, model);
    	}
    }
}