package com.kingdee.eas.custom.budgetmanaement.basicdata;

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
import com.kingdee.eas.custom.budgetmanaement.basicdata.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class CostAddRate extends DataBase implements ICostAddRate
{
    public CostAddRate()
    {
        super();
        registerInterface(ICostAddRate.class, this);
    }
    public CostAddRate(Context ctx)
    {
        super(ctx);
        registerInterface(ICostAddRate.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F40D22A2");
    }
    private CostAddRateController getController() throws BOSException
    {
        return (CostAddRateController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public CostAddRateInfo getCostAddRateInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getCostAddRateInfo(getContext(), pk);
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
    public CostAddRateInfo getCostAddRateInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getCostAddRateInfo(getContext(), pk, selector);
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
    public CostAddRateInfo getCostAddRateInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getCostAddRateInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public CostAddRateCollection getCostAddRateCollection() throws BOSException
    {
        try {
            return getController().getCostAddRateCollection(getContext());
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
    public CostAddRateCollection getCostAddRateCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getCostAddRateCollection(getContext(), view);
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
    public CostAddRateCollection getCostAddRateCollection(String oql) throws BOSException
    {
        try {
            return getController().getCostAddRateCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}