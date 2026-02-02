package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.custom.basedata.app.*;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BizPeriodSigleWay extends DataBase implements IBizPeriodSigleWay
{
    public BizPeriodSigleWay()
    {
        super();
        registerInterface(IBizPeriodSigleWay.class, this);
    }
    public BizPeriodSigleWay(Context ctx)
    {
        super(ctx);
        registerInterface(IBizPeriodSigleWay.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("386524F1");
    }
    private BizPeriodSigleWayController getController() throws BOSException
    {
        return (BizPeriodSigleWayController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public BizPeriodSigleWayInfo getBizPeriodSigleWayInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getBizPeriodSigleWayInfo(getContext(), pk);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@param selector 取值
     *@return
     */
    public BizPeriodSigleWayInfo getBizPeriodSigleWayInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getBizPeriodSigleWayInfo(getContext(), pk, selector);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取值-System defined method
     *@param oql 取值
     *@return
     */
    public BizPeriodSigleWayInfo getBizPeriodSigleWayInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getBizPeriodSigleWayInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public BizPeriodSigleWayCollection getBizPeriodSigleWayCollection() throws BOSException
    {
        try {
            return getController().getBizPeriodSigleWayCollection(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@param view 取集合
     *@return
     */
    public BizPeriodSigleWayCollection getBizPeriodSigleWayCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getBizPeriodSigleWayCollection(getContext(), view);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@param oql 取集合
     *@return
     */
    public BizPeriodSigleWayCollection getBizPeriodSigleWayCollection(String oql) throws BOSException
    {
        try {
            return getController().getBizPeriodSigleWayCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}