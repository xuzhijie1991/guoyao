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

public class IncomeCalculate extends CoreBillBase implements IIncomeCalculate
{
    public IncomeCalculate()
    {
        super();
        registerInterface(IIncomeCalculate.class, this);
    }
    public IncomeCalculate(Context ctx)
    {
        super(ctx);
        registerInterface(IIncomeCalculate.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("19A9A136");
    }
    private IncomeCalculateController getController() throws BOSException
    {
        return (IncomeCalculateController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public IncomeCalculateCollection getIncomeCalculateCollection() throws BOSException
    {
        try {
            return getController().getIncomeCalculateCollection(getContext());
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
    public IncomeCalculateCollection getIncomeCalculateCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getIncomeCalculateCollection(getContext(), view);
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
    public IncomeCalculateCollection getIncomeCalculateCollection(String oql) throws BOSException
    {
        try {
            return getController().getIncomeCalculateCollection(getContext(), oql);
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
    public IncomeCalculateInfo getIncomeCalculateInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeCalculateInfo(getContext(), pk);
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
    public IncomeCalculateInfo getIncomeCalculateInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeCalculateInfo(getContext(), pk, selector);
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
    public IncomeCalculateInfo getIncomeCalculateInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeCalculateInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}