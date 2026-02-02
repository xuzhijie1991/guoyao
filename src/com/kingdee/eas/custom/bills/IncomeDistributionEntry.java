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

public class IncomeDistributionEntry extends CoreBillEntryBase implements IIncomeDistributionEntry
{
    public IncomeDistributionEntry()
    {
        super();
        registerInterface(IIncomeDistributionEntry.class, this);
    }
    public IncomeDistributionEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IIncomeDistributionEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("24520A1E");
    }
    private IncomeDistributionEntryController getController() throws BOSException
    {
        return (IncomeDistributionEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public IncomeDistributionEntryInfo getIncomeDistributionEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeDistributionEntryInfo(getContext(), pk);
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
    public IncomeDistributionEntryInfo getIncomeDistributionEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeDistributionEntryInfo(getContext(), pk, selector);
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
    public IncomeDistributionEntryInfo getIncomeDistributionEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeDistributionEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public IncomeDistributionEntryCollection getIncomeDistributionEntryCollection() throws BOSException
    {
        try {
            return getController().getIncomeDistributionEntryCollection(getContext());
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
    public IncomeDistributionEntryCollection getIncomeDistributionEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getIncomeDistributionEntryCollection(getContext(), view);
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
    public IncomeDistributionEntryCollection getIncomeDistributionEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getIncomeDistributionEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}