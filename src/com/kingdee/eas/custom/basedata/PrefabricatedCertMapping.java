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

public class PrefabricatedCertMapping extends DataBase implements IPrefabricatedCertMapping
{
    public PrefabricatedCertMapping()
    {
        super();
        registerInterface(IPrefabricatedCertMapping.class, this);
    }
    public PrefabricatedCertMapping(Context ctx)
    {
        super(ctx);
        registerInterface(IPrefabricatedCertMapping.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("8B8FE5F8");
    }
    private PrefabricatedCertMappingController getController() throws BOSException
    {
        return (PrefabricatedCertMappingController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public PrefabricatedCertMappingInfo getPrefabricatedCertMappingInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getPrefabricatedCertMappingInfo(getContext(), pk);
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
    public PrefabricatedCertMappingInfo getPrefabricatedCertMappingInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getPrefabricatedCertMappingInfo(getContext(), pk, selector);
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
    public PrefabricatedCertMappingInfo getPrefabricatedCertMappingInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getPrefabricatedCertMappingInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public PrefabricatedCertMappingCollection getPrefabricatedCertMappingCollection() throws BOSException
    {
        try {
            return getController().getPrefabricatedCertMappingCollection(getContext());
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
    public PrefabricatedCertMappingCollection getPrefabricatedCertMappingCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getPrefabricatedCertMappingCollection(getContext(), view);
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
    public PrefabricatedCertMappingCollection getPrefabricatedCertMappingCollection(String oql) throws BOSException
    {
        try {
            return getController().getPrefabricatedCertMappingCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}