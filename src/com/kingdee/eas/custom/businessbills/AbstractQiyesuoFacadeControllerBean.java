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

import java.util.Map;
import java.lang.String;



public abstract class AbstractQiyesuoFacadeControllerBean extends AbstractBizControllerBean implements QiyesuoFacadeController
{
    protected AbstractQiyesuoFacadeControllerBean()
    {
    }

    protected BOSObjectType getBOSType()
    {
        return new BOSObjectType("D8BB76A9");
    }

    public Map foundDownUrl(Context ctx, String url, String appkey, String appsecret, long category, long sealId, byte[] fileOutStr, String easpath) throws BOSException
    {
        try {
            ServiceContext svcCtx = createServiceContext(new MetaDataPK("26fd4a2a-3cfe-4446-9ea0-a7fa129c8fb0"), new Object[]{ctx, url, appkey, appsecret, new Long(category), new Long(sealId), fileOutStr, easpath});
            invokeServiceBefore(svcCtx);
            if(!svcCtx.invokeBreak()) {
            Map retValue = (Map)_foundDownUrl(ctx, url, appkey, appsecret, category, sealId, fileOutStr, easpath);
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
    protected Map _foundDownUrl(Context ctx, String url, String appkey, String appsecret, long category, long sealId, byte[] fileOutStr, String easpath) throws BOSException
    {    	
        return null;
    }

}