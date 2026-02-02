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

public class DistributionTaxInEntry extends CoreBillEntryBase implements IDistributionTaxInEntry
{
    public DistributionTaxInEntry()
    {
        super();
        registerInterface(IDistributionTaxInEntry.class, this);
    }
    public DistributionTaxInEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IDistributionTaxInEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("BEF9062D");
    }
    private DistributionTaxInEntryController getController() throws BOSException
    {
        return (DistributionTaxInEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public DistributionTaxInEntryInfo getDistributionTaxInEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getDistributionTaxInEntryInfo(getContext(), pk);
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
    public DistributionTaxInEntryInfo getDistributionTaxInEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getDistributionTaxInEntryInfo(getContext(), pk, selector);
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
    public DistributionTaxInEntryInfo getDistributionTaxInEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getDistributionTaxInEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public DistributionTaxInEntryCollection getDistributionTaxInEntryCollection() throws BOSException
    {
        try {
            return getController().getDistributionTaxInEntryCollection(getContext());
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
    public DistributionTaxInEntryCollection getDistributionTaxInEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getDistributionTaxInEntryCollection(getContext(), view);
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
    public DistributionTaxInEntryCollection getDistributionTaxInEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getDistributionTaxInEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}