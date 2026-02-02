package com.kingdee.eas.custom.gl.bizupdate.basedata.app;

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

import java.lang.String;
import com.kingdee.eas.common.EASBizException;
import com.alibaba.fastjson.JSONObject;



public abstract class AbstractBizUpdateFacadeControllerBean extends AbstractBizControllerBean implements BizUpdateFacadeController
{
    protected AbstractBizUpdateFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("37798659");
    }

    public void clearBigLog4Invoice(Context ctx) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("39440cca-d462-4b6c-aa4d-ade4a294528d"), new Object[]{ctx});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _clearBigLog4Invoice(ctx);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract void _clearBigLog4Invoice(Context ctx) throws BOSException;

    public String callbackBiz(Context ctx, String bizSysNo, JSONObject jsonObj) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("bd4c8870-8a35-4ef2-87b0-5f62b25cd8b2"), new Object[]{ctx, bizSysNo, jsonObj});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_callbackBiz(ctx, bizSysNo, jsonObj);
            svcCtx.setMethodReturnValue(retValue);
            }
            invokeServiceAfter(svcCtx);
            return (String)svcCtx.getMethodReturnValue();
        } catch (BOSException ex) {
            throw ex;
        } catch (EASBizException ex0) {
            throw ex0;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract String _callbackBiz(Context ctx, String bizSysNo, JSONObject jsonObj) throws BOSException, EASBizException;

    public String stressTestOfInvoice(Context ctx, int times, boolean isSDP) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("9e80e738-3698-4784-9c37-533254fcc375"), new Object[]{ctx, new Integer(times), new Boolean(isSDP)});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_stressTestOfInvoice(ctx, times, isSDP);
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
    protected abstract String _stressTestOfInvoice(Context ctx, int times, boolean isSDP) throws BOSException;

    public void newInvocieReturn(Context ctx, int preDayNumber) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("24fa9016-e04b-4dc4-a2d7-6a197e4c2574"), new Object[]{ctx, new Integer(preDayNumber)});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _newInvocieReturn(ctx, preDayNumber);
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
    protected abstract void _newInvocieReturn(Context ctx, int preDayNumber) throws BOSException, EASBizException;

    public void newPrintReturn(Context ctx, int preDayNumber) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("9af12a5c-a6f3-4668-be6c-dbfa5329091c"), new Object[]{ctx, new Integer(preDayNumber)});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _newPrintReturn(ctx, preDayNumber);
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
    protected abstract void _newPrintReturn(Context ctx, int preDayNumber) throws BOSException, EASBizException;

    public void dealWork(Context ctx, String bizSysNo) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("4253a0cb-ea02-4501-be6b-00dd2de461af"), new Object[]{ctx, bizSysNo});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _dealWork(ctx, bizSysNo);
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
    protected abstract void _dealWork(Context ctx, String bizSysNo) throws BOSException, EASBizException;

    public void runData(Context ctx, String bizSysNo) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("30ba5df6-4170-43dc-934a-0a6d8c73a48d"), new Object[]{ctx, bizSysNo});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _runData(ctx, bizSysNo);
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
    protected abstract void _runData(Context ctx, String bizSysNo) throws BOSException, EASBizException;

}