package com.kingdee.eas.custom.gl.customer.app;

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

import com.kingdee.bos.dao.IObjectValue;
import java.lang.String;
import com.kingdee.eas.common.EASBizException;



public abstract class AbstractCustomerPostFacadeControllerBean extends AbstractBizControllerBean implements CustomerPostFacadeController
{
    protected AbstractCustomerPostFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("4835DDE4");
    }

    public String customerChange(Context ctx, String csm) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("a4a53138-def4-4760-b85f-5ca0ff098cf2"), new Object[]{ctx, csm});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            String retValue = (String)_customerChange(ctx, csm);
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
    protected  String _customerChange(Context ctx, String csm) throws BOSException, EASBizException{
    	return null;
    }

    public void customerChangeEas(Context ctx, String billNumber, String csm) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("aab4e087-b964-4175-b92c-705efdfc3f19"), new Object[]{ctx, billNumber, csm});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _customerChangeEas(ctx, billNumber, csm);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            this.setRollbackOnly();
            throw ex;
        } catch (EASBizException ex0) {
            this.setRollbackOnly();
            throw ex0;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected  void _customerChangeEas(Context ctx, String billNumber, String csm) throws BOSException, EASBizException{
    	
    }

    public void addLog(Context ctx, String name, String requestMsg, String responseMsg, boolean isSucceed) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("c4e78d02-c16e-45ce-9561-dc7151ed8098"), new Object[]{ctx, name, requestMsg, responseMsg, new Boolean(isSucceed)});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _addLog(ctx, name, requestMsg, responseMsg, isSucceed);
            }
            invokeServiceAfter(svcCtx);
        } catch (BOSException ex) {
            this.setRollbackOnly();
            throw ex;
        } finally {
            super.cleanUpServiceState();
        }
    }
    protected  void _addLog(Context ctx, String name, String requestMsg, String responseMsg, boolean isSucceed) throws BOSException{
    	
    }

    public void manual(Context ctx, IObjectValue billi) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("fc362196-b749-4ff7-9abe-b14720c912ba"), new Object[]{ctx, billi});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _manual(ctx, billi);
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
    protected  void _manual(Context ctx, IObjectValue billi) throws BOSException, EASBizException{
    	
    }

}