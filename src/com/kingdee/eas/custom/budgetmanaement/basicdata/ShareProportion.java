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

public class ShareProportion extends DataBase implements IShareProportion
{
    public ShareProportion()
    {
        super();
        registerInterface(IShareProportion.class, this);
    }
    public ShareProportion(Context ctx)
    {
        super(ctx);
        registerInterface(IShareProportion.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("763298E7");
    }
    private ShareProportionController getController() throws BOSException
    {
        return (ShareProportionController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public ShareProportionInfo getShareProportionInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getShareProportionInfo(getContext(), pk);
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
    public ShareProportionInfo getShareProportionInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getShareProportionInfo(getContext(), pk, selector);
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
    public ShareProportionInfo getShareProportionInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getShareProportionInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ShareProportionCollection getShareProportionCollection() throws BOSException
    {
        try {
            return getController().getShareProportionCollection(getContext());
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
    public ShareProportionCollection getShareProportionCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getShareProportionCollection(getContext(), view);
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
    public ShareProportionCollection getShareProportionCollection(String oql) throws BOSException
    {
        try {
            return getController().getShareProportionCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}