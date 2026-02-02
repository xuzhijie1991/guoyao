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

public class CostTypes extends DataBase implements ICostTypes
{
    public CostTypes()
    {
        super();
        registerInterface(ICostTypes.class, this);
    }
    public CostTypes(Context ctx)
    {
        super(ctx);
        registerInterface(ICostTypes.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("190BE63A");
    }
    private CostTypesController getController() throws BOSException
    {
        return (CostTypesController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public CostTypesInfo getCostTypesInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getCostTypesInfo(getContext(), pk);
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
    public CostTypesInfo getCostTypesInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getCostTypesInfo(getContext(), pk, selector);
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
    public CostTypesInfo getCostTypesInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getCostTypesInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public CostTypesCollection getCostTypesCollection() throws BOSException
    {
        try {
            return getController().getCostTypesCollection(getContext());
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
    public CostTypesCollection getCostTypesCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getCostTypesCollection(getContext(), view);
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
    public CostTypesCollection getCostTypesCollection(String oql) throws BOSException
    {
        try {
            return getController().getCostTypesCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}