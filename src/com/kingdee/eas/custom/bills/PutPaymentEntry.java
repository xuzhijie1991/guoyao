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

public class PutPaymentEntry extends CoreBillEntryBase implements IPutPaymentEntry
{
    public PutPaymentEntry()
    {
        super();
        registerInterface(IPutPaymentEntry.class, this);
    }
    public PutPaymentEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IPutPaymentEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("35D97434");
    }
    private PutPaymentEntryController getController() throws BOSException
    {
        return (PutPaymentEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public PutPaymentEntryInfo getPutPaymentEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getPutPaymentEntryInfo(getContext(), pk);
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
    public PutPaymentEntryInfo getPutPaymentEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getPutPaymentEntryInfo(getContext(), pk, selector);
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
    public PutPaymentEntryInfo getPutPaymentEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getPutPaymentEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public PutPaymentEntryCollection getPutPaymentEntryCollection() throws BOSException
    {
        try {
            return getController().getPutPaymentEntryCollection(getContext());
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
    public PutPaymentEntryCollection getPutPaymentEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getPutPaymentEntryCollection(getContext(), view);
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
    public PutPaymentEntryCollection getPutPaymentEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getPutPaymentEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}