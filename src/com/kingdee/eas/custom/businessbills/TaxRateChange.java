package com.kingdee.eas.custom.businessbills;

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
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class TaxRateChange extends CoreBillBase implements ITaxRateChange
{
    public TaxRateChange()
    {
        super();
        registerInterface(ITaxRateChange.class, this);
    }
    public TaxRateChange(Context ctx)
    {
        super(ctx);
        registerInterface(ITaxRateChange.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("C6EDC2B4");
    }
    private TaxRateChangeController getController() throws BOSException
    {
        return (TaxRateChangeController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public TaxRateChangeCollection getTaxRateChangeCollection() throws BOSException
    {
        try {
            return getController().getTaxRateChangeCollection(getContext());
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
    public TaxRateChangeCollection getTaxRateChangeCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getTaxRateChangeCollection(getContext(), view);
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
    public TaxRateChangeCollection getTaxRateChangeCollection(String oql) throws BOSException
    {
        try {
            return getController().getTaxRateChangeCollection(getContext(), oql);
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
    public TaxRateChangeInfo getTaxRateChangeInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getTaxRateChangeInfo(getContext(), pk);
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
    public TaxRateChangeInfo getTaxRateChangeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getTaxRateChangeInfo(getContext(), pk, selector);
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
    public TaxRateChangeInfo getTaxRateChangeInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getTaxRateChangeInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}