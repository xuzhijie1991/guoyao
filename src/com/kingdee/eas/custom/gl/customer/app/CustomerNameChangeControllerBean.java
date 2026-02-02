package com.kingdee.eas.custom.gl.customer.app;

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
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo;
import com.kingdee.eas.custom.gl.customer.StateEnum;
import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeCollection;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class CustomerNameChangeControllerBean extends AbstractCustomerNameChangeControllerBean
{
	private static Logger logger =
		Logger.getLogger("com.kingdee.eas.custom.gl.customer.app.CustomerNameChangeControllerBean");




	@Override
	protected IObjectPK _save(Context ctx, IObjectValue model)
	throws BOSException, EASBizException {
		CustomerNameChangeInfo changeInfo =(CustomerNameChangeInfo)model;
	
		return super._save(ctx, model);
	}
	@Override
	protected void _delete(Context ctx, IObjectPK pk) throws BOSException,
			EASBizException {
		
		CustomerNameChangeInfo customerNameChangeInfo = getCustomerNameChangeInfo(ctx,"SELECT * WHERE ID='"+pk+"'");
		
		if(!customerNameChangeInfo.isUserCreate()){
			throw new EASBizException(new NumericExceptionSubItem("",  "接口数据用户不能删除！"));
		}else{
			if(customerNameChangeInfo.getState().equals(StateEnum.SUCCEED)){
				throw new EASBizException(new NumericExceptionSubItem("",  "已经执行过更新，不能删除！"));
			}
		}
		
		
		super._delete(ctx, pk);
	}
}