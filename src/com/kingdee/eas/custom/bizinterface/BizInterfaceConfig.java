package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.eas.custom.bizinterface.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BizInterfaceConfig extends DataBase implements IBizInterfaceConfig
{
    public BizInterfaceConfig()
    {
        super();
        registerInterface(IBizInterfaceConfig.class, this);
    }
    public BizInterfaceConfig(Context ctx)
    {
        super(ctx);
        registerInterface(IBizInterfaceConfig.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("902A87C5");
    }
    private BizInterfaceConfigController getController() throws BOSException
    {
        return (BizInterfaceConfigController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public BizInterfaceConfigInfo getBizInterfaceConfigInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getBizInterfaceConfigInfo(getContext(), pk);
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
    public BizInterfaceConfigInfo getBizInterfaceConfigInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getBizInterfaceConfigInfo(getContext(), pk, selector);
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
    public BizInterfaceConfigInfo getBizInterfaceConfigInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getBizInterfaceConfigInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public BizInterfaceConfigCollection getBizInterfaceConfigCollection() throws BOSException
    {
        try {
            return getController().getBizInterfaceConfigCollection(getContext());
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
    public BizInterfaceConfigCollection getBizInterfaceConfigCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getBizInterfaceConfigCollection(getContext(), view);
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
    public BizInterfaceConfigCollection getBizInterfaceConfigCollection(String oql) throws BOSException
    {
        try {
            return getController().getBizInterfaceConfigCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}