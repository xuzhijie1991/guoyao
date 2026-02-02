package com.kingdee.eas.custom.bills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.bills.app.*;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BasAssChangeTaxEntry extends CoreBillEntryBase implements IBasAssChangeTaxEntry
{
    public BasAssChangeTaxEntry()
    {
        super();
        registerInterface(IBasAssChangeTaxEntry.class, this);
    }
    public BasAssChangeTaxEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IBasAssChangeTaxEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F51224AB");
    }
    private BasAssChangeTaxEntryController getController() throws BOSException
    {
        return (BasAssChangeTaxEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public BasAssChangeTaxEntryInfo getBasAssChangeTaxEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getBasAssChangeTaxEntryInfo(getContext(), pk);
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
    public BasAssChangeTaxEntryInfo getBasAssChangeTaxEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getBasAssChangeTaxEntryInfo(getContext(), pk, selector);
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
    public BasAssChangeTaxEntryInfo getBasAssChangeTaxEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getBasAssChangeTaxEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public BasAssChangeTaxEntryCollection getBasAssChangeTaxEntryCollection() throws BOSException
    {
        try {
            return getController().getBasAssChangeTaxEntryCollection(getContext());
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
    public BasAssChangeTaxEntryCollection getBasAssChangeTaxEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getBasAssChangeTaxEntryCollection(getContext(), view);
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
    public BasAssChangeTaxEntryCollection getBasAssChangeTaxEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getBasAssChangeTaxEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}