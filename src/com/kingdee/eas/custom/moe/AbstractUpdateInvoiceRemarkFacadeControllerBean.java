package com.kingdee.eas.custom.moe;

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



public abstract class AbstractUpdateInvoiceRemarkFacadeControllerBean extends AbstractBizControllerBean implements UpdateInvoiceRemarkFacadeController
{
    protected AbstractUpdateInvoiceRemarkFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("F27CE03B");
    }

    public String UpdateInvoiceRemarkInRpt(Context ctx, Map pmss_updateInvoiceRemark, String psParam) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("75e9db88-fa82-4fee-9488-5bb55b439da5"), new Object[]{ctx, pmss_updateInvoiceRemark, psParam});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_UpdateInvoiceRemarkInRpt(ctx, pmss_updateInvoiceRemark, psParam);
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
    protected String _UpdateInvoiceRemarkInRpt(Context ctx, Map pmss_updateInvoiceRemark, String psParam) throws BOSException
    {    	
        return null;
    }

}