package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.gl.cf.app.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class PaymentFIN extends CoreBillBase implements IPaymentFIN
{
    public PaymentFIN()
    {
        super();
        registerInterface(IPaymentFIN.class, this);
    }
    public PaymentFIN(Context ctx)
    {
        super(ctx);
        registerInterface(IPaymentFIN.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F7E0BE4C");
    }
    private PaymentFINController getController() throws BOSException
    {
        return (PaymentFINController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public PaymentFINCollection getPaymentFINCollection() throws BOSException
    {
        try {
            return getController().getPaymentFINCollection(getContext());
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
    public PaymentFINCollection getPaymentFINCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getPaymentFINCollection(getContext(), view);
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
    public PaymentFINCollection getPaymentFINCollection(String oql) throws BOSException
    {
        try {
            return getController().getPaymentFINCollection(getContext(), oql);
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
    public PaymentFINInfo getPaymentFINInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getPaymentFINInfo(getContext(), pk);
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
    public PaymentFINInfo getPaymentFINInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getPaymentFINInfo(getContext(), pk, selector);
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
    public PaymentFINInfo getPaymentFINInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getPaymentFINInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}