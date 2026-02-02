package com.kingdee.eas.custom.businessbills;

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
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class TenantContractEntry extends CoreBillEntryBase implements ITenantContractEntry
{
    public TenantContractEntry()
    {
        super();
        registerInterface(ITenantContractEntry.class, this);
    }
    public TenantContractEntry(Context ctx)
    {
        super(ctx);
        registerInterface(ITenantContractEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("052CCB2F");
    }
    private TenantContractEntryController getController() throws BOSException
    {
        return (TenantContractEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public TenantContractEntryInfo getTenantContractEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getTenantContractEntryInfo(getContext(), pk);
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
    public TenantContractEntryInfo getTenantContractEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getTenantContractEntryInfo(getContext(), pk, selector);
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
    public TenantContractEntryInfo getTenantContractEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getTenantContractEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public TenantContractEntryCollection getTenantContractEntryCollection() throws BOSException
    {
        try {
            return getController().getTenantContractEntryCollection(getContext());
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
    public TenantContractEntryCollection getTenantContractEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getTenantContractEntryCollection(getContext(), view);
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
    public TenantContractEntryCollection getTenantContractEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getTenantContractEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}