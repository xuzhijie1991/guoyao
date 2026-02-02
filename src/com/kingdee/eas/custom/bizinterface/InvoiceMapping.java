package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.eas.custom.bizinterface.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class InvoiceMapping extends DataBase implements IInvoiceMapping
{
    public InvoiceMapping()
    {
        super();
        registerInterface(IInvoiceMapping.class, this);
    }
    public InvoiceMapping(Context ctx)
    {
        super(ctx);
        registerInterface(IInvoiceMapping.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F0AB5EDE");
    }
    private InvoiceMappingController getController() throws BOSException
    {
        return (InvoiceMappingController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public InvoiceMappingInfo getInvoiceMappingInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getInvoiceMappingInfo(getContext(), pk);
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
    public InvoiceMappingInfo getInvoiceMappingInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getInvoiceMappingInfo(getContext(), pk, selector);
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
    public InvoiceMappingInfo getInvoiceMappingInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getInvoiceMappingInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public InvoiceMappingCollection getInvoiceMappingCollection() throws BOSException
    {
        try {
            return getController().getInvoiceMappingCollection(getContext());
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
    public InvoiceMappingCollection getInvoiceMappingCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getInvoiceMappingCollection(getContext(), view);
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
    public InvoiceMappingCollection getInvoiceMappingCollection(String oql) throws BOSException
    {
        try {
            return getController().getInvoiceMappingCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}