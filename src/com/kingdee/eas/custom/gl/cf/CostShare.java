package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.gl.cf.app.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class CostShare extends CoreBillBase implements ICostShare
{
    public CostShare()
    {
        super();
        registerInterface(ICostShare.class, this);
    }
    public CostShare(Context ctx)
    {
        super(ctx);
        registerInterface(ICostShare.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("C293410B");
    }
    private CostShareController getController() throws BOSException
    {
        return (CostShareController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public CostShareCollection getCostShareCollection() throws BOSException
    {
        try {
            return getController().getCostShareCollection(getContext());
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
    public CostShareCollection getCostShareCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getCostShareCollection(getContext(), view);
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
    public CostShareCollection getCostShareCollection(String oql) throws BOSException
    {
        try {
            return getController().getCostShareCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public CostShareInfo getCostShareInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getCostShareInfo(getContext(), pk);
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
    public CostShareInfo getCostShareInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getCostShareInfo(getContext(), pk, selector);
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
    public CostShareInfo getCostShareInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getCostShareInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}