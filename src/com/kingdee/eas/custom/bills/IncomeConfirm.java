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

public class IncomeConfirm extends CoreBillBase implements IIncomeConfirm
{
    public IncomeConfirm()
    {
        super();
        registerInterface(IIncomeConfirm.class, this);
    }
    public IncomeConfirm(Context ctx)
    {
        super(ctx);
        registerInterface(IIncomeConfirm.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("8E0AB890");
    }
    private IncomeConfirmController getController() throws BOSException
    {
        return (IncomeConfirmController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public IncomeConfirmCollection getIncomeConfirmCollection() throws BOSException
    {
        try {
            return getController().getIncomeConfirmCollection(getContext());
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
    public IncomeConfirmCollection getIncomeConfirmCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getIncomeConfirmCollection(getContext(), view);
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
    public IncomeConfirmCollection getIncomeConfirmCollection(String oql) throws BOSException
    {
        try {
            return getController().getIncomeConfirmCollection(getContext(), oql);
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
    public IncomeConfirmInfo getIncomeConfirmInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeConfirmInfo(getContext(), pk);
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
    public IncomeConfirmInfo getIncomeConfirmInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeConfirmInfo(getContext(), pk, selector);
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
    public IncomeConfirmInfo getIncomeConfirmInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeConfirmInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}