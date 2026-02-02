package com.kingdee.eas.custom.gl.customer;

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
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.custom.gl.customer.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class CustomerNameChange extends CoreBillBase implements ICustomerNameChange
{
    public CustomerNameChange()
    {
        super();
        registerInterface(ICustomerNameChange.class, this);
    }
    public CustomerNameChange(Context ctx)
    {
        super(ctx);
        registerInterface(ICustomerNameChange.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("B663C6A5");
    }
    private CustomerNameChangeController getController() throws BOSException
    {
        return (CustomerNameChangeController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public CustomerNameChangeCollection getCustomerNameChangeCollection() throws BOSException
    {
        try {
            return getController().getCustomerNameChangeCollection(getContext());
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
    public CustomerNameChangeCollection getCustomerNameChangeCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getCustomerNameChangeCollection(getContext(), view);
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
    public CustomerNameChangeCollection getCustomerNameChangeCollection(String oql) throws BOSException
    {
        try {
            return getController().getCustomerNameChangeCollection(getContext(), oql);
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
    public CustomerNameChangeInfo getCustomerNameChangeInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomerNameChangeInfo(getContext(), pk);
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
    public CustomerNameChangeInfo getCustomerNameChangeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomerNameChangeInfo(getContext(), pk, selector);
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
    public CustomerNameChangeInfo getCustomerNameChangeInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomerNameChangeInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}