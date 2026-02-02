package com.kingdee.eas.custom.bills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.bills.app.*;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class RevVerifyRed extends CoreBillBase implements IRevVerifyRed
{
    public RevVerifyRed()
    {
        super();
        registerInterface(IRevVerifyRed.class, this);
    }
    public RevVerifyRed(Context ctx)
    {
        super(ctx);
        registerInterface(IRevVerifyRed.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("027AF11C");
    }
    private RevVerifyRedController getController() throws BOSException
    {
        return (RevVerifyRedController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RevVerifyRedCollection getRevVerifyRedCollection() throws BOSException
    {
        try {
            return getController().getRevVerifyRedCollection(getContext());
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
    public RevVerifyRedCollection getRevVerifyRedCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRevVerifyRedCollection(getContext(), view);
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
    public RevVerifyRedCollection getRevVerifyRedCollection(String oql) throws BOSException
    {
        try {
            return getController().getRevVerifyRedCollection(getContext(), oql);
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
    public RevVerifyRedInfo getRevVerifyRedInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyRedInfo(getContext(), pk);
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
    public RevVerifyRedInfo getRevVerifyRedInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyRedInfo(getContext(), pk, selector);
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
    public RevVerifyRedInfo getRevVerifyRedInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyRedInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}