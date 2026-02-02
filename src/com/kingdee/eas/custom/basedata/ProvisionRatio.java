package com.kingdee.eas.custom.basedata;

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
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.custom.basedata.app.*;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ProvisionRatio extends DataBase implements IProvisionRatio
{
    public ProvisionRatio()
    {
        super();
        registerInterface(IProvisionRatio.class, this);
    }
    public ProvisionRatio(Context ctx)
    {
        super(ctx);
        registerInterface(IProvisionRatio.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("9065FF9E");
    }
    private ProvisionRatioController getController() throws BOSException
    {
        return (ProvisionRatioController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ProvisionRatioInfo getProvisionRatioInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getProvisionRatioInfo(getContext(), pk);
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
    public ProvisionRatioInfo getProvisionRatioInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getProvisionRatioInfo(getContext(), pk, selector);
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
    public ProvisionRatioInfo getProvisionRatioInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getProvisionRatioInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ProvisionRatioCollection getProvisionRatioCollection() throws BOSException
    {
        try {
            return getController().getProvisionRatioCollection(getContext());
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
    public ProvisionRatioCollection getProvisionRatioCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getProvisionRatioCollection(getContext(), view);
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
    public ProvisionRatioCollection getProvisionRatioCollection(String oql) throws BOSException
    {
        try {
            return getController().getProvisionRatioCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}