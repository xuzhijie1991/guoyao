package com.kingdee.eas.custom.commonutil.facade.app;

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
import com.kingdee.bos.dao.IObjectValue;
import java.io.File;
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
        return new BOSObjectType("530BBC9F");
    }

    public void checkMulCalls(Context ctx, int limit) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("55eddcea-8104-4261-9022-4c1cefe7fab5"), new Object[]{ctx, new Integer(limit)});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _checkMulCalls(ctx, limit);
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
    protected abstract void _checkMulCalls(Context ctx, int limit) throws BOSException, EASBizException;

    public void checkRomoteLocate(Context ctx) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("9d7dbda3-9a27-4490-8018-7b55c7641cf2"), new Object[]{ctx});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _checkRomoteLocate(ctx);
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
    protected abstract void _checkRomoteLocate(Context ctx) throws BOSException, EASBizException;

    public String getCurrentTimeStamp(Context ctx) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("af5b6089-ab5a-4cde-8966-62bc378f4b8c"), new Object[]{ctx});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_getCurrentTimeStamp(ctx);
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
    protected abstract String _getCurrentTimeStamp(Context ctx) throws BOSException;

    public void addLog(Context ctx, String interfaceType, String eleasingCode, String requestStr, String responseStr, boolean isSuccess, String remark) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("fc902aba-7d76-4ff8-b7b1-1cb1b7668893"), new Object[]{ctx, interfaceType, eleasingCode, requestStr, responseStr, new Boolean(isSuccess), remark});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _addLog(ctx, interfaceType, eleasingCode, requestStr, responseStr, isSuccess, remark);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract void _addLog(Context ctx, String interfaceType, String eleasingCode, String requestStr, String responseStr, boolean isSuccess, String remark) throws BOSException;

    public void sendMsg(Context ctx, String title, String body, String sender, String receiveID) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("11cc15ff-6d82-4c8d-b25c-958e7acd3113"), new Object[]{ctx, title, body, sender, receiveID});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _sendMsg(ctx, title, body, sender, receiveID);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract void _sendMsg(Context ctx, String title, String body, String sender, String receiveID) throws BOSException;

    public String getCustomNum(Context ctx, IObjectValue model, int ws) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("4f55ef79-644e-47b2-b28c-535daaa333a6"), new Object[]{ctx, model, new Integer(ws)});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_getCustomNum(ctx, model, ws);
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
    protected abstract String _getCustomNum(Context ctx, IObjectValue model, int ws) throws BOSException, EASBizException;

    public String getTxtContents(Context ctx, String filePath) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("441185b6-c40e-4532-9669-08b829becf51"), new Object[]{ctx, filePath});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_getTxtContents(ctx, filePath);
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
    protected abstract String _getTxtContents(Context ctx, String filePath) throws BOSException, EASBizException;

    public void downloadTxt(Context ctx, File file, String filepath) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("ca83cb6f-7c46-4c2b-8cce-666aaa0accb4"), new Object[]{ctx, file, filepath});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _downloadTxt(ctx, file, filepath);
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
    protected abstract void _downloadTxt(Context ctx, File file, String filepath) throws BOSException, EASBizException;

    public void callbackLogOfFail(Context ctx, String eleasingCode, String msg) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("f1aa119c-dead-4fe3-8bc3-6c17679c2fa5"), new Object[]{ctx, eleasingCode, msg});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _callbackLogOfFail(ctx, eleasingCode, msg);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract void _callbackLogOfFail(Context ctx, String eleasingCode, String msg) throws BOSException;

    public JSONObject batchCall(Context ctx, String type, ArrayList logIds) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("e3c93441-e9bd-4d66-960b-e085dcd39476"), new Object[]{ctx, type, logIds});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_batchCall(ctx, type, logIds);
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
    protected abstract JSONObject _batchCall(Context ctx, String type, ArrayList logIds) throws BOSException;

}