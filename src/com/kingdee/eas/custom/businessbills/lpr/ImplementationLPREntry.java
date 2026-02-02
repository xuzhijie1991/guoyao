package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.eas.custom.businessbills.lpr.app.*;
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

public class ImplementationLPREntry extends CoreBillEntryBase implements IImplementationLPREntry
{
    public ImplementationLPREntry()
    {
        super();
        registerInterface(IImplementationLPREntry.class, this);
    }
    public ImplementationLPREntry(Context ctx)
    {
        super(ctx);
        registerInterface(IImplementationLPREntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("A063851D");
    }
    private ImplementationLPREntryController getController() throws BOSException
    {
        return (ImplementationLPREntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ImplementationLPREntryInfo getImplementationLPREntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getImplementationLPREntryInfo(getContext(), pk);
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
    public ImplementationLPREntryInfo getImplementationLPREntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getImplementationLPREntryInfo(getContext(), pk, selector);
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
    public ImplementationLPREntryInfo getImplementationLPREntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getImplementationLPREntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ImplementationLPREntryCollection getImplementationLPREntryCollection() throws BOSException
    {
        try {
            return getController().getImplementationLPREntryCollection(getContext());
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
    public ImplementationLPREntryCollection getImplementationLPREntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getImplementationLPREntryCollection(getContext(), view);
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
    public ImplementationLPREntryCollection getImplementationLPREntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getImplementationLPREntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}