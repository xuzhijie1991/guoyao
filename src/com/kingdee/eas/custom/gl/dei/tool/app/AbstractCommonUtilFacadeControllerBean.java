package com.kingdee.eas.custom.gl.dei.tool.app;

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
import com.kingdee.eas.framework.Result;
import com.kingdee.eas.framework.LineResult;
import com.kingdee.eas.framework.exception.EASMultiException;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;

import java.util.ArrayList;
import java.lang.String;
import com.kingdee.eas.common.EASBizException;
import com.alibaba.fastjson.JSONObject;



public abstract class AbstractCommonUtilFacadeControllerBean extends AbstractBizControllerBean implements CommonUtilFacadeController
{
    protected AbstractCommonUtilFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("40073CB3");
    }

    public JSONObject getTemplateJson(Context ctx, String templateNum) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("49ad631a-847c-4825-82c0-adaef7a45b40"), new Object[]{ctx, templateNum});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_getTemplateJson(ctx, templateNum);
            svcCtx.setMethodReturnValue(retValue);
            }
            invokeServiceAfter(svcCtx);
            return (JSONObject)svcCtx.getMethodReturnValue();
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract JSONObject _getTemplateJson(Context ctx, String templateNum) throws BOSException;

    public void test(Context ctx, String param) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("9d707234-83e8-478e-b98c-933e7a4094d9"), new Object[]{ctx, param});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _test(ctx, param);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            throw ex;
        } catch (EASBizException ex0) {
            throw ex0;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract void _test(Context ctx, String param) throws BOSException, EASBizException;

    public String getAccessToken(Context ctx, boolean isCurrentUser) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("c6b50fc5-7065-4407-93bd-5513bfc1c921"), new Object[]{ctx, new Boolean(isCurrentUser)});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_getAccessToken(ctx, isCurrentUser);
            svcCtx.setMethodReturnValue(retValue);
            }
            invokeServiceAfter(svcCtx);
            return (String)svcCtx.getMethodReturnValue();
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract String _getAccessToken(Context ctx, boolean isCurrentUser) throws BOSException;

    public void callEleasingFun(Context ctx, ArrayList invoiceIDList) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("8aa3d1ee-f92b-401d-916c-53fb1e660267"), new Object[]{ctx, invoiceIDList});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _callEleasingFun(ctx, invoiceIDList);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            throw ex;
        } catch (EASBizException ex0) {
            throw ex0;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract void _callEleasingFun(Context ctx, ArrayList invoiceIDList) throws BOSException, EASBizException;

}