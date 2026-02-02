package com.kingdee.eas.custom.businessbills;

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
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class TaxRateChangeEntry extends CoreBillEntryBase implements ITaxRateChangeEntry
{
    public TaxRateChangeEntry()
    {
        super();
        registerInterface(ITaxRateChangeEntry.class, this);
    }
    public TaxRateChangeEntry(Context ctx)
    {
        super(ctx);
        registerInterface(ITaxRateChangeEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("C883E61E");
    }
    private TaxRateChangeEntryController getController() throws BOSException
    {
        return (TaxRateChangeEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public TaxRateChangeEntryInfo getTaxRateChangeEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getTaxRateChangeEntryInfo(getContext(), pk);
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
    public TaxRateChangeEntryInfo getTaxRateChangeEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getTaxRateChangeEntryInfo(getContext(), pk, selector);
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
    public TaxRateChangeEntryInfo getTaxRateChangeEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getTaxRateChangeEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public TaxRateChangeEntryCollection getTaxRateChangeEntryCollection() throws BOSException
    {
        try {
            return getController().getTaxRateChangeEntryCollection(getContext());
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
    public TaxRateChangeEntryCollection getTaxRateChangeEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getTaxRateChangeEntryCollection(getContext(), view);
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
    public TaxRateChangeEntryCollection getTaxRateChangeEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getTaxRateChangeEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}