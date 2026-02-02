package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.eas.custom.gl.ebd.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class CostMap extends CoreBillBase implements ICostMap
{
    public CostMap()
    {
        super();
        registerInterface(ICostMap.class, this);
    }
    public CostMap(Context ctx)
    {
        super(ctx);
        registerInterface(ICostMap.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F72E964A");
    }
    private CostMapController getController() throws BOSException
    {
        return (CostMapController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public CostMapCollection getCostMapCollection() throws BOSException
    {
        try {
            return getController().getCostMapCollection(getContext());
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
    public CostMapCollection getCostMapCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getCostMapCollection(getContext(), view);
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
    public CostMapCollection getCostMapCollection(String oql) throws BOSException
    {
        try {
            return getController().getCostMapCollection(getContext(), oql);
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
    public CostMapInfo getCostMapInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getCostMapInfo(getContext(), pk);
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
    public CostMapInfo getCostMapInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getCostMapInfo(getContext(), pk, selector);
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
    public CostMapInfo getCostMapInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getCostMapInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}