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

public class DistributionTaxIn extends CoreBillBase implements IDistributionTaxIn
{
    public DistributionTaxIn()
    {
        super();
        registerInterface(IDistributionTaxIn.class, this);
    }
    public DistributionTaxIn(Context ctx)
    {
        super(ctx);
        registerInterface(IDistributionTaxIn.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("1D1A9545");
    }
    private DistributionTaxInController getController() throws BOSException
    {
        return (DistributionTaxInController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public DistributionTaxInCollection getDistributionTaxInCollection() throws BOSException
    {
        try {
            return getController().getDistributionTaxInCollection(getContext());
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
    public DistributionTaxInCollection getDistributionTaxInCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getDistributionTaxInCollection(getContext(), view);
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
    public DistributionTaxInCollection getDistributionTaxInCollection(String oql) throws BOSException
    {
        try {
            return getController().getDistributionTaxInCollection(getContext(), oql);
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
    public DistributionTaxInInfo getDistributionTaxInInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getDistributionTaxInInfo(getContext(), pk);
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
    public DistributionTaxInInfo getDistributionTaxInInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getDistributionTaxInInfo(getContext(), pk, selector);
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
    public DistributionTaxInInfo getDistributionTaxInInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getDistributionTaxInInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}