package com.kingdee.eas.custom.commonutil.facade;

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

import java.lang.String;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;

public class DBUtilsFacadeControllerBean extends AbstractDBUtilsFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.commonutil.facade.DBUtilsFacadeControllerBean");
    protected void _executeSqlVoid(Context ctx, String executeSql)throws BOSException, EASBizException
    {
    	if (StringUtils.isEmpty(executeSql)) { return; }
    	DbUtil.execute(ctx, executeSql);
    }
	@Override
	protected IRowSet _executeQuery(Context ctx, String executeSql)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		if (StringUtils.isEmpty(executeSql)) { return null; }
    	return DbUtil.executeQuery(ctx, executeSql);
	}
    
}