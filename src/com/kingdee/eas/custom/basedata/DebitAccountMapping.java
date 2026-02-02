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

public class DebitAccountMapping extends DataBase implements IDebitAccountMapping
{
    public DebitAccountMapping()
    {
        super();
        registerInterface(IDebitAccountMapping.class, this);
    }
    public DebitAccountMapping(Context ctx)
    {
        super(ctx);
        registerInterface(IDebitAccountMapping.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("5F1D0385");
    }
    private DebitAccountMappingController getController() throws BOSException
    {
        return (DebitAccountMappingController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public DebitAccountMappingInfo getDebitAccountMappingInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getDebitAccountMappingInfo(getContext(), pk);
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
    public DebitAccountMappingInfo getDebitAccountMappingInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getDebitAccountMappingInfo(getContext(), pk, selector);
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
    public DebitAccountMappingInfo getDebitAccountMappingInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getDebitAccountMappingInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public DebitAccountMappingCollection getDebitAccountMappingCollection() throws BOSException
    {
        try {
            return getController().getDebitAccountMappingCollection(getContext());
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
    public DebitAccountMappingCollection getDebitAccountMappingCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getDebitAccountMappingCollection(getContext(), view);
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
    public DebitAccountMappingCollection getDebitAccountMappingCollection(String oql) throws BOSException
    {
        try {
            return getController().getDebitAccountMappingCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}