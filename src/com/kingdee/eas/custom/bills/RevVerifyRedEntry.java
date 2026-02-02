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

public class RevVerifyRedEntry extends CoreBillEntryBase implements IRevVerifyRedEntry
{
    public RevVerifyRedEntry()
    {
        super();
        registerInterface(IRevVerifyRedEntry.class, this);
    }
    public RevVerifyRedEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IRevVerifyRedEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("ED7B78B6");
    }
    private RevVerifyRedEntryController getController() throws BOSException
    {
        return (RevVerifyRedEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public RevVerifyRedEntryInfo getRevVerifyRedEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyRedEntryInfo(getContext(), pk);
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
    public RevVerifyRedEntryInfo getRevVerifyRedEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyRedEntryInfo(getContext(), pk, selector);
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
    public RevVerifyRedEntryInfo getRevVerifyRedEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRevVerifyRedEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RevVerifyRedEntryCollection getRevVerifyRedEntryCollection() throws BOSException
    {
        try {
            return getController().getRevVerifyRedEntryCollection(getContext());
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
    public RevVerifyRedEntryCollection getRevVerifyRedEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRevVerifyRedEntryCollection(getContext(), view);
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
    public RevVerifyRedEntryCollection getRevVerifyRedEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getRevVerifyRedEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}