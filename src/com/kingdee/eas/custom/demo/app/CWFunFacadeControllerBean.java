package com.kingdee.eas.custom.demo.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.Date;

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

import com.kingdee.eas.base.permission.UserFactory;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.demo.IInterfaceDetails;
import com.kingdee.eas.custom.demo.InterfaceDetailsFactory;
import com.kingdee.eas.custom.demo.InterfaceDetailsInfo;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysCollection;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.util.NumericExceptionSubItem;

public class CWFunFacadeControllerBean extends AbstractCWFunFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.demo.app.CWFunFacadeControllerBean");
    protected String _fun1(Context ctx, String sourceSys, String params)throws BOSException, EASBizException
    {
    	logDetails(ctx, sourceSys, params, "fun1");
        return null;
    }
    protected String _fun2(Context ctx, String sourceSys, String params)throws BOSException, EASBizException
    {
    	logDetails(ctx, sourceSys, params, "fun1");
        return null;
    }
    
    
    private void logDetails(Context ctx, String sourceSys, String params, String funName) throws EASBizException{
    	SourceSysInfo sourceSysInfo = null;
    	try {
    		SourceSysCollection col = SourceSysFactory.getLocalInstance(ctx).getSourceSysCollection("where number = '" + sourceSys+ "'");
    		sourceSysInfo = col.get(0);
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			throw new EASBizException(new NumericExceptionSubItem("", sourceSys + "编码查找来源系统异常。" + e.getMessage()));
		}
		if (sourceSysInfo == null) {
			throw new EASBizException(new NumericExceptionSubItem("", sourceSys + "编码没有找到对应的来源系统"));
		}
		try {
			IInterfaceDetails localInstance = InterfaceDetailsFactory.getLocalInstance(ctx);
			InterfaceDetailsInfo billInfo = new InterfaceDetailsInfo();
			billInfo.setReceDate(new Date());
//			billInfo.put("prefix", "MULBIZ");
//			billInfo.setNumber(CommonUtilFacadeFactory.getLocalInstance(ctx).getCustomNum(billInfo, 4));
			billInfo.setName(sourceSysInfo.getName() + "接口详情");
			billInfo.setSourceSys(sourceSysInfo);
			billInfo.setRequest(params);
			billInfo.setMethodName(funName);
			UserInfo caller = UserFactory.getLocalInstance(ctx).getUserByID(ctx.getCaller());
			billInfo.setCaller(caller);
			localInstance.addnew(billInfo);
		} catch (BOSException e) {
			logger.error("接口日志保存异常。" + e.getMessage());
		}
    }
}