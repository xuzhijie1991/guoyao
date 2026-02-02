package com.kingdee.eas.custom.gl.cf.app;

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



public abstract class AbstractCapitalBizPostFacadeControllerBean extends AbstractBizControllerBean implements CapitalBizPostFacadeController
{
    protected AbstractCapitalBizPostFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("CD72B3AC");
    }

    public String test(Context ctx, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("a83c7ca0-9233-4c18-9b67-60e7e869a7dd"), new Object[]{ctx, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_test(ctx, jsonStr);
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
    protected abstract String _test(Context ctx, String jsonStr) throws BOSException;

    public String sysBank(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("dd582ed8-5483-4c64-8a2f-9a5cc71b0394"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_sysBank(ctx, eleasingCode, jsonStr);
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
    protected abstract String _sysBank(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String singleBankApply(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("7cca035b-fb55-43ec-ab3e-c667ff595d07"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_singleBankApply(ctx, eleasingCode, jsonStr);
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
    protected abstract String _singleBankApply(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String teamBankApply(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("d9844993-e751-49bc-85ea-feb5e2713bc5"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_teamBankApply(ctx, eleasingCode, jsonStr);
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
    protected abstract String _teamBankApply(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String repayCapitalAndInterest(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("ab962506-8340-4691-b28b-155844711d91"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_repayCapitalAndInterest(ctx, eleasingCode, jsonStr);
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
    protected abstract String _repayCapitalAndInterest(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String repayCapitalAndInterestBatch(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("b7b1c545-cdb2-4f0f-83f4-2fe943b996ba"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_repayCapitalAndInterestBatch(ctx, eleasingCode, jsonStr);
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
    protected abstract String _repayCapitalAndInterestBatch(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String quotaLimit(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("c7de40d8-80e2-47cd-8777-d14b9297d74d"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_quotaLimit(ctx, eleasingCode, jsonStr);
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
    protected abstract String _quotaLimit(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String paymentCAP(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("bf778f23-02bc-4ef8-b436-4c3920076ec8"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_paymentCAP(ctx, eleasingCode, jsonStr);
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
    protected abstract String _paymentCAP(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String paymentFIN(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("e9a2f36c-3b28-4b0c-9090-8f8a5ffc614c"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_paymentFIN(ctx, eleasingCode, jsonStr);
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
    protected abstract String _paymentFIN(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String paymentRF(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("2266dcd1-b252-4d26-8052-83a437083be5"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_paymentRF(ctx, eleasingCode, jsonStr);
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
    protected abstract String _paymentRF(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String accruedInterest(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("afa5336d-2919-450d-8e17-0a8ac2b5c97d"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_accruedInterest(ctx, eleasingCode, jsonStr);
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
    protected abstract String _accruedInterest(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String costShare(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("e822bc75-9c59-45a3-8d0e-52618d548179"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_costShare(ctx, eleasingCode, jsonStr);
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
    protected abstract String _costShare(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String quotaLimitBatch(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("f69af511-3d16-434b-bb42-2f7fee92d81c"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_quotaLimitBatch(ctx, eleasingCode, jsonStr);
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
    protected abstract String _quotaLimitBatch(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String accruedInterestBatch(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("4068be38-3559-4e36-80b0-3c81029dba12"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_accruedInterestBatch(ctx, eleasingCode, jsonStr);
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
    protected abstract String _accruedInterestBatch(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

    public String singleBankChange(Context ctx, String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("b84e1c15-a671-464c-9254-e4e6622917f0"), new Object[]{ctx, eleasingCode, jsonStr});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_singleBankChange(ctx, eleasingCode, jsonStr);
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
    protected abstract String _singleBankChange(Context ctx, String eleasingCode, String jsonStr) throws BOSException;

}