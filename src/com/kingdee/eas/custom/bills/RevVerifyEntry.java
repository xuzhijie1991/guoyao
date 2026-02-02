package com.kingdee.eas.custom.bills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.bills.app.*;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class RevVerifyEntry extends CoreBillEntryBase implements IRevVerifyEntry
{
    public RevVerifyEntry()
    {
        super();
        registerInterface(IRevVerifyEntry.class, this);
    }
    public RevVerifyEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IRevVerifyEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("4ED04A3D");
    }
    private RevVerifyEntryController getController() throws BOSException
    {
        return (RevVerifyEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public RevVerifyEntryInfo getRevVerifyEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyEntryInfo(getContext(), pk);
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
    public RevVerifyEntryInfo getRevVerifyEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyEntryInfo(getContext(), pk, selector);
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
    public RevVerifyEntryInfo getRevVerifyEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RevVerifyEntryCollection getRevVerifyEntryCollection() throws BOSException
    {
        try {
            return getController().getRevVerifyEntryCollection(getContext());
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
    public RevVerifyEntryCollection getRevVerifyEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRevVerifyEntryCollection(getContext(), view);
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
    public RevVerifyEntryCollection getRevVerifyEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getRevVerifyEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}