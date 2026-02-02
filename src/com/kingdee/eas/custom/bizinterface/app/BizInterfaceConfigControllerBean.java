package com.kingdee.eas.custom.bizinterface.app;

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

import com.kingdee.eas.framework.app.DataBaseControllerBean;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigCollection;
import com.kingdee.eas.framework.ObjectBaseCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.DataBaseCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BizInterfaceConfigControllerBean extends AbstractBizInterfaceConfigControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bizinterface.app.BizInterfaceConfigControllerBean");

	@Override
	protected IObjectCollection _getCollection(Context ctx,
			IServiceContext svcCtx, EntityViewInfo view) throws BOSException {
		// TODO Auto-generated method stub
		return super._getCollection(ctx, svcCtx, view);
	}

	@Override
	protected IObjectCollection _getCollection(Context ctx,
			IServiceContext svcCtx, String oql) throws BOSException {
		// TODO Auto-generated method stub
		return super._getCollection(ctx, svcCtx, oql);
	}

	@Override
	protected IObjectCollection _getCollection(Context ctx,
			IServiceContext svcCtx) throws BOSException {
		// TODO Auto-generated method stub
		return super._getCollection(ctx, svcCtx);
	}

	@Override
	public BizInterfaceConfigCollection getBizInterfaceConfigCollection(
			Context ctx, EntityViewInfo view) throws BOSException {
		// TODO Auto-generated method stub
		return super.getBizInterfaceConfigCollection(ctx, view);
	}

	@Override
	public BizInterfaceConfigCollection getBizInterfaceConfigCollection(
			Context ctx, String oql) throws BOSException {
		// TODO Auto-generated method stub
		return super.getBizInterfaceConfigCollection(ctx, oql);
	}

	@Override
	public BizInterfaceConfigCollection getBizInterfaceConfigCollection(
			Context ctx) throws BOSException {
		// TODO Auto-generated method stub
		return super.getBizInterfaceConfigCollection(ctx);
	}
}