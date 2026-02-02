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

import java.util.Map;
import java.lang.String;
import java.util.Set;
import com.alibaba.fastjson.JSONObject;



public abstract class AbstractDegitalElecInvoiceFacadeControllerBean extends AbstractBizControllerBean implements DegitalElecInvoiceFacadeController
{
    protected AbstractDegitalElecInvoiceFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("F6EB9F92");
    }

    public JSONObject invoiceApply2XH(Context ctx, String bizID, String json) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("5a168719-4b03-4d24-88f4-e9ea3936f940"), new Object[]{ctx, bizID, json});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_invoiceApply2XH(ctx, bizID, json);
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
    protected abstract JSONObject _invoiceApply2XH(Context ctx, String bizID, String json) throws BOSException;

    public JSONObject invoiceApply2XHBatch(Context ctx, String bizID, String json) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("2bc0a6e0-9556-45e7-b95d-ad886f44fc4b"), new Object[]{ctx, bizID, json});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_invoiceApply2XHBatch(ctx, bizID, json);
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
    protected abstract JSONObject _invoiceApply2XHBatch(Context ctx, String bizID, String json) throws BOSException;

    public JSONObject invoiceApply2XHFront(Context ctx, Set billIdSet) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("e86844ff-cfa4-4a5e-9b81-b6855a569034"), new Object[]{ctx, billIdSet});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_invoiceApply2XHFront(ctx, billIdSet);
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
    protected abstract JSONObject _invoiceApply2XHFront(Context ctx, Set billIdSet) throws BOSException;

    public JSONObject redConfirm2XH(Context ctx, String bizID, String json) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("ef035b39-93f5-4c5c-8341-96cd7d3e0ff1"), new Object[]{ctx, bizID, json});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_redConfirm2XH(ctx, bizID, json);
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
    protected abstract JSONObject _redConfirm2XH(Context ctx, String bizID, String json) throws BOSException;

    public JSONObject redConfirm2XHFront(Context ctx, Set billIdSet) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("28df7495-ec83-42bb-b7c0-279fdcb7d17c"), new Object[]{ctx, billIdSet});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_redConfirm2XHFront(ctx, billIdSet);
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
    protected abstract JSONObject _redConfirm2XHFront(Context ctx, Set billIdSet) throws BOSException;

    public JSONObject redConfirm2XHBatch(Context ctx, String bizID, String jsonArr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("82e876cc-1f7f-4892-9a34-efe055941292"), new Object[]{ctx, bizID, jsonArr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_redConfirm2XHBatch(ctx, bizID, jsonArr);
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
    protected abstract JSONObject _redConfirm2XHBatch(Context ctx, String bizID, String jsonArr) throws BOSException;

    public JSONObject invoiceApply2XHWithDraw(Context ctx, String bizID, String json) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("d528d1b8-4d7b-4572-871d-6ffcc6225aae"), new Object[]{ctx, bizID, json});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_invoiceApply2XHWithDraw(ctx, bizID, json);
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
    protected abstract JSONObject _invoiceApply2XHWithDraw(Context ctx, String bizID, String json) throws BOSException;

    public JSONObject invoiceApply2XHWithDrawBatch(Context ctx, String bizID, String json) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("5abda4e5-f40b-432d-aa5e-4ee5d342434c"), new Object[]{ctx, bizID, json});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_invoiceApply2XHWithDrawBatch(ctx, bizID, json);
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
    protected abstract JSONObject _invoiceApply2XHWithDrawBatch(Context ctx, String bizID, String json) throws BOSException;

    public JSONObject invoiceApply2XHWithDrawFront(Context ctx, Set billSet) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("02083538-0a9f-452e-9419-29f0a0ccc3be"), new Object[]{ctx, billSet});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            JSONObject retValue = (JSONObject)_invoiceApply2XHWithDrawFront(ctx, billSet);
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
    protected abstract JSONObject _invoiceApply2XHWithDrawFront(Context ctx, Set billSet) throws BOSException;

    public void redConfirm2XHRevoke(Context ctx, JSONObject jsonObj) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("c1a3a445-adbb-47b9-bab7-e7397bba982d"), new Object[]{ctx, jsonObj});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _redConfirm2XHRevoke(ctx, jsonObj);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract void _redConfirm2XHRevoke(Context ctx, JSONObject jsonObj) throws BOSException;

    public Map redConfirm2XHRevokeFront(Context ctx, Set billIdSet) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("3a75f6f3-fe70-41ab-9cfb-a4ea61ff7620"), new Object[]{ctx, billIdSet});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            Map retValue = (Map)_redConfirm2XHRevokeFront(ctx, billIdSet);
            svcCtx.setMethodReturnValue(retValue);
            }
            invokeServiceAfter(svcCtx);
            return (Map)svcCtx.getMethodReturnValue();
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract Map _redConfirm2XHRevokeFront(Context ctx, Set billIdSet) throws BOSException;

    public void botpMakeInvoiceOfXH(Context ctx, String params) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("bc723776-b9aa-4741-a8cf-586ddc1c3801"), new Object[]{ctx, params});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _botpMakeInvoiceOfXH(ctx, params);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract void _botpMakeInvoiceOfXH(Context ctx, String params) throws BOSException;

    public String callXH(Context ctx, String type, String params) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("43e79d34-15e9-4681-b1fb-83c294d3bebb"), new Object[]{ctx, type, params});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_callXH(ctx, type, params);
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
    protected abstract String _callXH(Context ctx, String type, String params) throws BOSException;

}