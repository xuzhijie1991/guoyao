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

public class ConfirmIncomeEntry extends CoreBillEntryBase implements IConfirmIncomeEntry
{
    public ConfirmIncomeEntry()
    {
        super();
        registerInterface(IConfirmIncomeEntry.class, this);
    }
    public ConfirmIncomeEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IConfirmIncomeEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("36253150");
    }
    private ConfirmIncomeEntryController getController() throws BOSException
    {
        return (ConfirmIncomeEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ConfirmIncomeEntryInfo getConfirmIncomeEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getConfirmIncomeEntryInfo(getContext(), pk);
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
    public ConfirmIncomeEntryInfo getConfirmIncomeEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getConfirmIncomeEntryInfo(getContext(), pk, selector);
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
    public ConfirmIncomeEntryInfo getConfirmIncomeEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getConfirmIncomeEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ConfirmIncomeEntryCollection getConfirmIncomeEntryCollection() throws BOSException
    {
        try {
            return getController().getConfirmIncomeEntryCollection(getContext());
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
    public ConfirmIncomeEntryCollection getConfirmIncomeEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getConfirmIncomeEntryCollection(getContext(), view);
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
    public ConfirmIncomeEntryCollection getConfirmIncomeEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getConfirmIncomeEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}