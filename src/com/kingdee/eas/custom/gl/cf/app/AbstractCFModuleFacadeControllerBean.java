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

import java.lang.StringBuffer;
import java.lang.String;
import java.util.Set;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;



public abstract class AbstractCFModuleFacadeControllerBean extends AbstractBizControllerBean implements CFModuleFacadeController
{
    protected AbstractCFModuleFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("F735D0B0");
    }

    public String removeProVoucher(Context ctx, String billID, String billNum) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("e83a74cd-84cf-4475-bf84-ff732c5ede3d"), new Object[]{ctx, billID, billNum});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_removeProVoucher(ctx, billID, billNum);
            svcCtx.setMethodReturnValue(retValue);
            }
            invokeServiceAfter(svcCtx);
            return (String)svcCtx.getMethodReturnValue();
        } catch (BOSException ex) {
            this.setRollbackOnly();
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract String _removeProVoucher(Context ctx, String billID, String billNum) throws BOSException;

    public void checkValiateOfRemove(Context ctx, ActProVoucherInfo billInfo) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("7807c9a7-483f-464d-a22d-bb0629ca9da0"), new Object[]{ctx, billInfo});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _checkValiateOfRemove(ctx, billInfo);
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
    protected abstract void _checkValiateOfRemove(Context ctx, IObjectValue billInfo) throws BOSException, EASBizException;

    public StringBuffer checkActPro4LoanKind(Context ctx, String templeteNum) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("6f4100c6-72a6-45b5-ada3-4bec4d0dbce8"), new Object[]{ctx, templeteNum});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            StringBuffer retValue = (StringBuffer)_checkActPro4LoanKind(ctx, templeteNum);
            svcCtx.setMethodReturnValue(retValue);
            }
            invokeServiceAfter(svcCtx);
            return (StringBuffer)svcCtx.getMethodReturnValue();
        } catch (BOSException ex) {
            throw ex;
        } catch (EASBizException ex0) {
            throw ex0;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected abstract StringBuffer _checkActPro4LoanKind(Context ctx, String templeteNum) throws BOSException, EASBizException;

    public String genProVoucherPackage(Context ctx, Set billIds) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("7925964d-2bc9-4870-9dcd-33bec77f8a9e"), new Object[]{ctx, billIds});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_genProVoucherPackage(ctx, billIds);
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
    protected abstract String _genProVoucherPackage(Context ctx, Set billIds) throws BOSException, EASBizException;

    public void creatBotpRelation(Context ctx, String sourceBillId, String destBillId) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("2be0e70d-2b95-4fd1-b7d7-1fdbb8eb1f84"), new Object[]{ctx, sourceBillId, destBillId});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _creatBotpRelation(ctx, sourceBillId, destBillId);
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
    protected abstract void _creatBotpRelation(Context ctx, String sourceBillId, String destBillId) throws BOSException, EASBizException;

    public String removeProVoucherPackage(Context ctx, Set billIds) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("996e5b33-c4d1-4a97-a371-cec1e724a54b"), new Object[]{ctx, billIds});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_removeProVoucherPackage(ctx, billIds);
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
    protected abstract String _removeProVoucherPackage(Context ctx, Set billIds) throws BOSException, EASBizException;

}