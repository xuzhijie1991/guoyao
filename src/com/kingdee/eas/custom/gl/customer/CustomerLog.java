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
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.custom.gl.customer.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class CustomerLog extends DataBase implements ICustomerLog
{
    public CustomerLog()
    {
        super();
        registerInterface(ICustomerLog.class, this);
    }
    public CustomerLog(Context ctx)
    {
        super(ctx);
        registerInterface(ICustomerLog.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F1FF29FA");
    }
    private CustomerLogController getController() throws BOSException
    {
        return (CustomerLogController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public CustomerLogInfo getCustomerLogInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomerLogInfo(getContext(), pk);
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
    public CustomerLogInfo getCustomerLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomerLogInfo(getContext(), pk, selector);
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
    public CustomerLogInfo getCustomerLogInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomerLogInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public CustomerLogCollection getCustomerLogCollection() throws BOSException
    {
        try {
            return getController().getCustomerLogCollection(getContext());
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
    public CustomerLogCollection getCustomerLogCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getCustomerLogCollection(getContext(), view);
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
    public CustomerLogCollection getCustomerLogCollection(String oql) throws BOSException
    {
        try {
            return getController().getCustomerLogCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}