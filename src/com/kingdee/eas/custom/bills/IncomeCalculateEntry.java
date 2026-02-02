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

public class IncomeCalculateEntry extends CoreBillEntryBase implements IIncomeCalculateEntry
{
    public IncomeCalculateEntry()
    {
        super();
        registerInterface(IIncomeCalculateEntry.class, this);
    }
    public IncomeCalculateEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IIncomeCalculateEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("A458C8DC");
    }
    private IncomeCalculateEntryController getController() throws BOSException
    {
        return (IncomeCalculateEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public IncomeCalculateEntryInfo getIncomeCalculateEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeCalculateEntryInfo(getContext(), pk);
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
    public IncomeCalculateEntryInfo getIncomeCalculateEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeCalculateEntryInfo(getContext(), pk, selector);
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
    public IncomeCalculateEntryInfo getIncomeCalculateEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeCalculateEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public IncomeCalculateEntryCollection getIncomeCalculateEntryCollection() throws BOSException
    {
        try {
            return getController().getIncomeCalculateEntryCollection(getContext());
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
    public IncomeCalculateEntryCollection getIncomeCalculateEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getIncomeCalculateEntryCollection(getContext(), view);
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
    public IncomeCalculateEntryCollection getIncomeCalculateEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getIncomeCalculateEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}