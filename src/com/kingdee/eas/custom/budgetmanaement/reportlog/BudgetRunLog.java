package com.kingdee.eas.custom.budgetmanaement.reportlog;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.eas.custom.budgetmanaement.reportlog.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BudgetRunLog extends CoreBillBase implements IBudgetRunLog
{
    public BudgetRunLog()
    {
        super();
        registerInterface(IBudgetRunLog.class, this);
    }
    public BudgetRunLog(Context ctx)
    {
        super(ctx);
        registerInterface(IBudgetRunLog.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("26AFFE58");
    }
    private BudgetRunLogController getController() throws BOSException
    {
        return (BudgetRunLogController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public BudgetRunLogCollection getBudgetRunLogCollection() throws BOSException
    {
        try {
            return getController().getBudgetRunLogCollection(getContext());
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
    public BudgetRunLogCollection getBudgetRunLogCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getBudgetRunLogCollection(getContext(), view);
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
    public BudgetRunLogCollection getBudgetRunLogCollection(String oql) throws BOSException
    {
        try {
            return getController().getBudgetRunLogCollection(getContext(), oql);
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
    public BudgetRunLogInfo getBudgetRunLogInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getBudgetRunLogInfo(getContext(), pk);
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
    public BudgetRunLogInfo getBudgetRunLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getBudgetRunLogInfo(getContext(), pk, selector);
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
    public BudgetRunLogInfo getBudgetRunLogInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getBudgetRunLogInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}