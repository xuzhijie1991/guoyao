package com.kingdee.eas.custom.gl.dei.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.eas.custom.gl.dei.basedata.app.*;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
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

public class ParamsConfig extends DataBase implements IParamsConfig
{
    public ParamsConfig()
    {
        super();
        registerInterface(IParamsConfig.class, this);
    }
    public ParamsConfig(Context ctx)
    {
        super(ctx);
        registerInterface(IParamsConfig.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F8F32911");
    }
    private ParamsConfigController getController() throws BOSException
    {
        return (ParamsConfigController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ParamsConfigInfo getParamsConfigInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getParamsConfigInfo(getContext(), pk);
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
    public ParamsConfigInfo getParamsConfigInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getParamsConfigInfo(getContext(), pk, selector);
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
    public ParamsConfigInfo getParamsConfigInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getParamsConfigInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ParamsConfigCollection getParamsConfigCollection() throws BOSException
    {
        try {
            return getController().getParamsConfigCollection(getContext());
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
    public ParamsConfigCollection getParamsConfigCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getParamsConfigCollection(getContext(), view);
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
    public ParamsConfigCollection getParamsConfigCollection(String oql) throws BOSException
    {
        try {
            return getController().getParamsConfigCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}