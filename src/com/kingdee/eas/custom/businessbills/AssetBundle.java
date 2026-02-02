package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class AssetBundle extends CoreBillBase implements IAssetBundle
{
    public AssetBundle()
    {
        super();
        registerInterface(IAssetBundle.class, this);
    }
    public AssetBundle(Context ctx)
    {
        super(ctx);
        registerInterface(IAssetBundle.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F6B719CB");
    }
    private AssetBundleController getController() throws BOSException
    {
        return (AssetBundleController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public AssetBundleCollection getAssetBundleCollection() throws BOSException
    {
        try {
            return getController().getAssetBundleCollection(getContext());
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
    public AssetBundleCollection getAssetBundleCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getAssetBundleCollection(getContext(), view);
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
    public AssetBundleCollection getAssetBundleCollection(String oql) throws BOSException
    {
        try {
            return getController().getAssetBundleCollection(getContext(), oql);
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
    public AssetBundleInfo getAssetBundleInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getAssetBundleInfo(getContext(), pk);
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
    public AssetBundleInfo getAssetBundleInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getAssetBundleInfo(getContext(), pk, selector);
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
    public AssetBundleInfo getAssetBundleInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getAssetBundleInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}