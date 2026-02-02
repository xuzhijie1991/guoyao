package com.kingdee.eas.custom.dataacquist.bill;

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
import com.kingdee.eas.custom.dataacquist.bill.app.*;
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BudgetAndExecuteEntry extends CoreBillEntryBase implements IBudgetAndExecuteEntry
{
    public BudgetAndExecuteEntry()
    {
        super();
        registerInterface(IBudgetAndExecuteEntry.class, this);
    }
    public BudgetAndExecuteEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IBudgetAndExecuteEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("0F5E4467");
    }
    private BudgetAndExecuteEntryController getController() throws BOSException
    {
        return (BudgetAndExecuteEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public BudgetAndExecuteEntryInfo getBudgetAndExecuteEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getBudgetAndExecuteEntryInfo(getContext(), pk);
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
    public BudgetAndExecuteEntryInfo getBudgetAndExecuteEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getBudgetAndExecuteEntryInfo(getContext(), pk, selector);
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
    public BudgetAndExecuteEntryInfo getBudgetAndExecuteEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getBudgetAndExecuteEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public BudgetAndExecuteEntryCollection getBudgetAndExecuteEntryCollection() throws BOSException
    {
        try {
            return getController().getBudgetAndExecuteEntryCollection(getContext());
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
    public BudgetAndExecuteEntryCollection getBudgetAndExecuteEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getBudgetAndExecuteEntryCollection(getContext(), view);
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
    public BudgetAndExecuteEntryCollection getBudgetAndExecuteEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getBudgetAndExecuteEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}