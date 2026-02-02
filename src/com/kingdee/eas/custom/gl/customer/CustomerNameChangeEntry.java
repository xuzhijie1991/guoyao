package com.kingdee.eas.custom.gl.customer;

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
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.custom.gl.customer.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class CustomerNameChangeEntry extends CoreBillEntryBase implements ICustomerNameChangeEntry
{
    public CustomerNameChangeEntry()
    {
        super();
        registerInterface(ICustomerNameChangeEntry.class, this);
    }
    public CustomerNameChangeEntry(Context ctx)
    {
        super(ctx);
        registerInterface(ICustomerNameChangeEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("CC97B0CD");
    }
    private CustomerNameChangeEntryController getController() throws BOSException
    {
        return (CustomerNameChangeEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public CustomerNameChangeEntryInfo getCustomerNameChangeEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomerNameChangeEntryInfo(getContext(), pk);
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
    public CustomerNameChangeEntryInfo getCustomerNameChangeEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomerNameChangeEntryInfo(getContext(), pk, selector);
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
    public CustomerNameChangeEntryInfo getCustomerNameChangeEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomerNameChangeEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public CustomerNameChangeEntryCollection getCustomerNameChangeEntryCollection() throws BOSException
    {
        try {
            return getController().getCustomerNameChangeEntryCollection(getContext());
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
    public CustomerNameChangeEntryCollection getCustomerNameChangeEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getCustomerNameChangeEntryCollection(getContext(), view);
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
    public CustomerNameChangeEntryCollection getCustomerNameChangeEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getCustomerNameChangeEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}