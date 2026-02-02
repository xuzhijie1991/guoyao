package com.kingdee.eas.custom.gl.pwci;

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



public abstract class AbstractFHIntegrationFacadeControllerBean extends AbstractBizControllerBean implements FHIntegrationFacadeController
{
    protected AbstractFHIntegrationFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("434D7A1C");
    }

    public String voucherSub(Context ctx, String json, String transactionCode) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("407d3217-6552-4ac2-bb2c-7a41105d4861"), new Object[]{ctx, json, transactionCode});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_voucherSub(ctx, json, transactionCode);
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
    protected abstract String _voucherSub(Context ctx, String json, String transactionCode) throws BOSException, EASBizException;

    public void addLog(Context ctx, String interfaceType, String requestMsg, String responseMsg, boolean isSuccess) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("ba9d8da7-7160-4fb7-a399-68dd2e0b2bb2"), new Object[]{ctx, interfaceType, requestMsg, responseMsg, new Boolean(isSuccess)});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _addLog(ctx, interfaceType, requestMsg, responseMsg, isSuccess);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract void _addLog(Context ctx, String interfaceType, String requestMsg, String responseMsg, boolean isSuccess) throws BOSException;

}