package com.kingdee.eas.custom.gl.cf.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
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
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.base.botp.BOTBillOperStateEnum;
import com.kingdee.eas.custom.gl.cf.AccruedInterestCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.gl.cf.AccruedInterestInfo;
import com.kingdee.eas.custom.gl.cf.utils.CFBillCommonUtil;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class AccruedInterestControllerBean extends AbstractAccruedInterestControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.cf.app.AccruedInterestControllerBean");
    private CFBillCommonUtil util = new CFBillCommonUtil();
    @Override
    protected void _delete(Context ctx, IObjectPK pk) throws BOSException,
    		EASBizException {
    	// TODO Auto-generated method stub
    	util.beforeDelete(ctx, pk);
    	super._delete(ctx, pk);
    }
    
    @Override
    protected IObjectPK[] _addnewBatchData(Context ctx, IObjectCollection col)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	IObjectPK[] arr = new IObjectPK[col.size()];
    	for (int i = 0; i < col.size(); i++) {
    		IObjectValue model = col.getObject(i);
    		IObjectPK pk = _addnew(ctx, model);
    		arr[i] = pk;
    	}
    	return arr;
    }
    
    @Override
    protected IObjectPK _addnew(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	model.put("prefix", "YJKJ");
    	util.beforeAddNew4CF(ctx, model);
    	return super._addnew(ctx, model);
    }
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	Object object = model.get("id");
		boolean isSave = true;
		if (object != null) {
			// 手动新增
			isSave = false;
		}
    	IObjectPK objectPK = super._save(ctx, model);
    	util.afterSave4Log(ctx, model, "应计会计利息", isSave);
    	return objectPK;
    }
    @Override
    protected void _reverseSave(Context ctx, IObjectPK srcBillPK,
    		IObjectValue srcBillVO, BOTBillOperStateEnum billOperStateEnum,
    		IObjectValue relationInfo) throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	super._reverseSave(ctx, srcBillPK, srcBillVO, billOperStateEnum, relationInfo);
    }
    
    @Override
    protected void _reverseSave(Context ctx, IObjectPK pk, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	super._reverseSave(ctx, pk, model);
    }
    
    @Override
    protected void _reverseSave(Context ctx, IObjectPK srcBillPK,
    		IObjectValue srcBillVO, BOTBillOperStateEnum billOperStateEnun,
    		IObjectValue relationInfo, IObjectValue destBillVO)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	super._reverseSave(ctx, srcBillPK, srcBillVO, billOperStateEnun, relationInfo,
    			destBillVO);
    }
   
    @Override
    protected void _newHandleAfterTransform(Context ctx, String action,
    		IObjectValue objectValue, String mappingId,
    		IObjectCollection relationCol) throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	super
    			._newHandleAfterTransform(ctx, action, objectValue, mappingId,
    					relationCol);
    }
}