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

public class IncomeDistribution extends CoreBillBase implements IIncomeDistribution
{
    public IncomeDistribution()
    {
        super();
        registerInterface(IIncomeDistribution.class, this);
    }
    public IncomeDistribution(Context ctx)
    {
        super(ctx);
        registerInterface(IIncomeDistribution.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("C3D91EB4");
    }
    private IncomeDistributionController getController() throws BOSException
    {
        return (IncomeDistributionController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public IncomeDistributionCollection getIncomeDistributionCollection() throws BOSException
    {
        try {
            return getController().getIncomeDistributionCollection(getContext());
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
    public IncomeDistributionCollection getIncomeDistributionCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getIncomeDistributionCollection(getContext(), view);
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
    public IncomeDistributionCollection getIncomeDistributionCollection(String oql) throws BOSException
    {
        try {
            return getController().getIncomeDistributionCollection(getContext(), oql);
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
    public IncomeDistributionInfo getIncomeDistributionInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeDistributionInfo(getContext(), pk);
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
    public IncomeDistributionInfo getIncomeDistributionInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeDistributionInfo(getContext(), pk, selector);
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
    public IncomeDistributionInfo getIncomeDistributionInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeDistributionInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}