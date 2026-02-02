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

public class PutPayment extends CoreBillBase implements IPutPayment
{
    public PutPayment()
    {
        super();
        registerInterface(IPutPayment.class, this);
    }
    public PutPayment(Context ctx)
    {
        super(ctx);
        registerInterface(IPutPayment.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("78113EDE");
    }
    private PutPaymentController getController() throws BOSException
    {
        return (PutPaymentController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public PutPaymentCollection getPutPaymentCollection() throws BOSException
    {
        try {
            return getController().getPutPaymentCollection(getContext());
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
    public PutPaymentCollection getPutPaymentCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getPutPaymentCollection(getContext(), view);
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
    public PutPaymentCollection getPutPaymentCollection(String oql) throws BOSException
    {
        try {
            return getController().getPutPaymentCollection(getContext(), oql);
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
    public PutPaymentInfo getPutPaymentInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getPutPaymentInfo(getContext(), pk);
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
    public PutPaymentInfo getPutPaymentInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getPutPaymentInfo(getContext(), pk, selector);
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
    public PutPaymentInfo getPutPaymentInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getPutPaymentInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}