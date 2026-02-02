package com.kingdee.eas.custom.gl.autovoucher.app;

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
import java.util.Set;
import com.kingdee.eas.common.EASBizException;



public abstract class AbstractAutoSubmitVoucherFacadeControllerBean extends AbstractBizControllerBean implements AutoSubmitVoucherFacadeController
{
    protected AbstractAutoSubmitVoucherFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("31642334");
    }

    public void autoSubmitVoucher(Context ctx) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("0b0b896c-2cde-4ff6-b37e-df09ae156fe2"), new Object[]{ctx});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _autoSubmitVoucher(ctx);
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
    protected void _autoSubmitVoucher(Context ctx) throws BOSException, EASBizException
    {    	
        return;
    }

    public void threadExec(Context ctx, Set configIds) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("3149e185-a389-4d21-be85-394ca30b349e"), new Object[]{ctx, configIds});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _threadExec(ctx, configIds);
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
    protected abstract void _threadExec(Context ctx, Set configIds) throws BOSException, EASBizException;

    public void threadForbid(Context ctx, String threadNum) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("68a0f5ad-9e8c-471a-acbf-80e12eba3ce4"), new Object[]{ctx, threadNum});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _threadForbid(ctx, threadNum);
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
    protected abstract void _threadForbid(Context ctx, String threadNum) throws BOSException, EASBizException;

    public void setSort(Context ctx, String IDs) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("2dc1e741-69f6-4ecd-bfab-f16d909f9a3e"), new Object[]{ctx, IDs});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _setSort(ctx, IDs);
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
    protected abstract void _setSort(Context ctx, String IDs) throws BOSException, EASBizException;

}