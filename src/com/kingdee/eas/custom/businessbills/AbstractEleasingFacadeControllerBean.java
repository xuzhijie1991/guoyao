package com.kingdee.eas.custom.businessbills;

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



public abstract class AbstractEleasingFacadeControllerBean extends AbstractBizControllerBean implements EleasingFacadeController
{
    protected AbstractEleasingFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("CECC6086");
    }

    public String test(Context ctx, String json) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("6952653e-53fb-490e-ae0c-f051ed47a9db"), new Object[]{ctx, json});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_test(ctx, json);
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
    protected String _test(Context ctx, String json) throws BOSException
    {    	
        return null;
    }

    public String contractBase(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("49551f24-6804-4593-9200-5f5568495fdf"), new Object[]{ctx, json, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_contractBase(ctx, json, eleasingCode, bizSysNo);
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
    protected String _contractBase(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {    	
        return null;
    }

    public String contractRentSeq(Context ctx, String json) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("e7237375-b368-4c09-8cf5-f4761e4e77fe"), new Object[]{ctx, json});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_contractRentSeq(ctx, json);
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
    protected String _contractRentSeq(Context ctx, String json) throws BOSException
    {    	
        return null;
    }

    public String contractRevPlan(Context ctx, String json) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("786adfbc-a7f0-4b10-8d67-8e221e206485"), new Object[]{ctx, json});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_contractRevPlan(ctx, json);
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
    protected String _contractRevPlan(Context ctx, String json) throws BOSException
    {    	
        return null;
    }

    public String contractState(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("0bf1977d-127f-43fd-8bfd-f87df441d7f5"), new Object[]{ctx, json, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_contractState(ctx, json, eleasingCode, bizSysNo);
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
    protected String _contractState(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {    	
        return null;
    }

    public String fundBill(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("ac8975fa-854b-4dc4-ae01-fd619c0df741"), new Object[]{ctx, json, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_fundBill(ctx, json, eleasingCode, bizSysNo);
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
    protected String _fundBill(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {    	
        return null;
    }

    public String rentBill(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("455e9f56-d56a-4b61-afd9-e50e2d38bea7"), new Object[]{ctx, json, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_rentBill(ctx, json, eleasingCode, bizSysNo);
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
    protected String _rentBill(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {    	
        return null;
    }

    public String preBill(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("b50ba2f1-3212-4b91-b99c-c588e35d8331"), new Object[]{ctx, json, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_preBill(ctx, json, eleasingCode, bizSysNo);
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
    protected String _preBill(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {    	
        return null;
    }

    public String proportionRecord(Context ctx, String json) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("236af977-5354-4c47-8ce6-5f22e0130c92"), new Object[]{ctx, json});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_proportionRecord(ctx, json);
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
    protected String _proportionRecord(Context ctx, String json) throws BOSException
    {    	
        return null;
    }

    public String interestRateChange(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("69647909-d997-48f3-942d-8fd9a3648e25"), new Object[]{ctx, json, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_interestRateChange(ctx, json, eleasingCode, bizSysNo);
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
    protected String _interestRateChange(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {    	
        return null;
    }

    public String invoice(Context ctx, String json, String eleasingCode) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("5e56bdf9-221d-49bf-a052-0c77d9fc7bd5"), new Object[]{ctx, json, eleasingCode});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_invoice(ctx, json, eleasingCode);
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
    protected String _invoice(Context ctx, String json, String eleasingCode) throws BOSException
    {    	
        return null;
    }

    public String payConfirm(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("3a4a505c-c224-4962-8bcc-5db5ba956d18"), new Object[]{ctx, json, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_payConfirm(ctx, json, eleasingCode, bizSysNo);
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
    protected String _payConfirm(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {    	
        return null;
    }

    public String cancelOrRedInvoice(Context ctx, String json, String eleasingCode) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("64ffb48c-6824-449c-984d-97ae400393a6"), new Object[]{ctx, json, eleasingCode});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_cancelOrRedInvoice(ctx, json, eleasingCode);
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
    protected String _cancelOrRedInvoice(Context ctx, String json, String eleasingCode) throws BOSException
    {    	
        return null;
    }

    public String queryInvoice(Context ctx, String json, String eleasingCode) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("03883231-c1ad-4821-8aae-395e918249ea"), new Object[]{ctx, json, eleasingCode});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_queryInvoice(ctx, json, eleasingCode);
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
    protected String _queryInvoice(Context ctx, String json, String eleasingCode) throws BOSException
    {    	
        return null;
    }

    public String closeAccount(Context ctx, String json, String eleasingCode) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("9ef12b9f-e447-4067-9e65-b9b4b96fc7f9"), new Object[]{ctx, json, eleasingCode});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_closeAccount(ctx, json, eleasingCode);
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
    protected String _closeAccount(Context ctx, String json, String eleasingCode) throws BOSException
    {    	
        return null;
    }

    public String marginDeduction(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("03a5b304-e575-4c4a-9794-21ed80fa4fe0"), new Object[]{ctx, json, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_marginDeduction(ctx, json, eleasingCode, bizSysNo);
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
    protected String _marginDeduction(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {    	
        return null;
    }

    public String putPayment(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("b7c43de0-8aed-4b5c-ad66-cd1f3d3b0fa7"), new Object[]{ctx, json, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_putPayment(ctx, json, eleasingCode, bizSysNo);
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
    protected String _putPayment(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException
    {    	
        return null;
    }

    public String customerChange(Context ctx, String csm, String eleasingCode) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("431b08e7-b643-4da9-b5b8-3b3998252263"), new Object[]{ctx, csm, eleasingCode});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_customerChange(ctx, csm, eleasingCode);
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
    protected abstract String _customerChange(Context ctx, String csm, String eleasingCode) throws BOSException, EASBizException;

    public String customerChange(Context ctx, String csm, String eleasingCode, String bizSysNo) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("957cb6ce-04c9-496d-a7c1-f86e7c23bc55"), new Object[]{ctx, csm, eleasingCode, bizSysNo});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_customerChange(ctx, csm, eleasingCode, bizSysNo);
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
    protected abstract String _customerChange(Context ctx, String csm, String eleasingCode, String bizSysNo) throws BOSException, EASBizException;

}