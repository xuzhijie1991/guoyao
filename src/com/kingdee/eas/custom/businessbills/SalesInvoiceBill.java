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
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class SalesInvoiceBill extends DataBase implements ISalesInvoiceBill
{
    public SalesInvoiceBill()
    {
        super();
        registerInterface(ISalesInvoiceBill.class, this);
    }
    public SalesInvoiceBill(Context ctx)
    {
        super(ctx);
        registerInterface(ISalesInvoiceBill.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("DDEBF18F");
    }
    private SalesInvoiceBillController getController() throws BOSException
    {
        return (SalesInvoiceBillController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public SalesInvoiceBillInfo getSalesInvoiceBillInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getSalesInvoiceBillInfo(getContext(), pk);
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
    public SalesInvoiceBillInfo getSalesInvoiceBillInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getSalesInvoiceBillInfo(getContext(), pk, selector);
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
    public SalesInvoiceBillInfo getSalesInvoiceBillInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getSalesInvoiceBillInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public SalesInvoiceBillCollection getSalesInvoiceBillCollection() throws BOSException
    {
        try {
            return getController().getSalesInvoiceBillCollection(getContext());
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
    public SalesInvoiceBillCollection getSalesInvoiceBillCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getSalesInvoiceBillCollection(getContext(), view);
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
    public SalesInvoiceBillCollection getSalesInvoiceBillCollection(String oql) throws BOSException
    {
        try {
            return getController().getSalesInvoiceBillCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}