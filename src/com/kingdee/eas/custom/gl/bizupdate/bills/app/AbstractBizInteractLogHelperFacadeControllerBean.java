package com.kingdee.eas.custom.gl.bizupdate.bills.app;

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



public abstract class AbstractBizInteractLogHelperFacadeControllerBean extends AbstractBizControllerBean implements BizInteractLogHelperFacadeController
{
    protected AbstractBizInteractLogHelperFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("0F5712D5");
    }

    public void deal(Context ctx, String bizSysNo, String bizMethodNo, String tranNo, String data, int state) throws BOSException, EASBizException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("f005e115-79d3-4682-95c9-b3727801cae0"), new Object[]{ctx, bizSysNo, bizMethodNo, tranNo, data, new Integer(state)});
            invokeServiceBefore(svcCtx);
              if(!svcCtx.invokeBreak()) {
            _deal(ctx, bizSysNo, bizMethodNo, tranNo, data, state);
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
    protected abstract void _deal(Context ctx, String bizSysNo, String bizMethodNo, String tranNo, String data, int state) throws BOSException, EASBizException;

}