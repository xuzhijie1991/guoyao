package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.businessbills.*;
import java.util.Map;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public class QiyesuoFacade extends AbstractBizCtrl implements IQiyesuoFacade
{
    public QiyesuoFacade()
    {
        super();
        registerInterface(IQiyesuoFacade.class, this);
    }
    public QiyesuoFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IQiyesuoFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("D8BB76A9");
    }
    private QiyesuoFacadeController getController() throws BOSException
    {
        return (QiyesuoFacadeController)getBizController();
    }
    /**
     *创建下载地址-User defined method
     *@param url url
     *@param appkey appkey
     *@param appsecret appsecret
     *@param category category
     *@param sealId sealId
     *@param fileOutStr pdf文件流
     *@param easpath 服务器固定地址
     *@return
     */
    public Map foundDownUrl(String url, String appkey, String appsecret, long category, long sealId, byte[] fileOutStr, String easpath) throws BOSException
    {
        try {
            return getController().foundDownUrl(getContext(), url, appkey, appsecret, category, sealId, fileOutStr, easpath);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}