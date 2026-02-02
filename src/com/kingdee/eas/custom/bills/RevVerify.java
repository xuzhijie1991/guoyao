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

public class RevVerify extends CoreBillBase implements IRevVerify
{
    public RevVerify()
    {
        super();
        registerInterface(IRevVerify.class, this);
    }
    public RevVerify(Context ctx)
    {
        super(ctx);
        registerInterface(IRevVerify.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("85AD0735");
    }
    private RevVerifyController getController() throws BOSException
    {
        return (RevVerifyController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RevVerifyCollection getRevVerifyCollection() throws BOSException
    {
        try {
            return getController().getRevVerifyCollection(getContext());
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
    public RevVerifyCollection getRevVerifyCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRevVerifyCollection(getContext(), view);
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
    public RevVerifyCollection getRevVerifyCollection(String oql) throws BOSException
    {
        try {
            return getController().getRevVerifyCollection(getContext(), oql);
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
    public RevVerifyInfo getRevVerifyInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyInfo(getContext(), pk);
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
    public RevVerifyInfo getRevVerifyInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyInfo(getContext(), pk, selector);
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
    public RevVerifyInfo getRevVerifyInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}