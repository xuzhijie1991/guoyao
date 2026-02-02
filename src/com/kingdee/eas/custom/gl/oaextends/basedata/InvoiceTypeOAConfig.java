package com.kingdee.eas.custom.gl.oaextends.basedata;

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
import com.kingdee.eas.custom.gl.oaextends.basedata.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class InvoiceTypeOAConfig extends DataBase implements IInvoiceTypeOAConfig
{
    public InvoiceTypeOAConfig()
    {
        super();
        registerInterface(IInvoiceTypeOAConfig.class, this);
    }
    public InvoiceTypeOAConfig(Context ctx)
    {
        super(ctx);
        registerInterface(IInvoiceTypeOAConfig.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("71E8D893");
    }
    private InvoiceTypeOAConfigController getController() throws BOSException
    {
        return (InvoiceTypeOAConfigController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public InvoiceTypeOAConfigInfo getInvoiceTypeOAConfigInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getInvoiceTypeOAConfigInfo(getContext(), pk);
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
    public InvoiceTypeOAConfigInfo getInvoiceTypeOAConfigInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getInvoiceTypeOAConfigInfo(getContext(), pk, selector);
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
    public InvoiceTypeOAConfigInfo getInvoiceTypeOAConfigInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getInvoiceTypeOAConfigInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public InvoiceTypeOAConfigCollection getInvoiceTypeOAConfigCollection() throws BOSException
    {
        try {
            return getController().getInvoiceTypeOAConfigCollection(getContext());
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
    public InvoiceTypeOAConfigCollection getInvoiceTypeOAConfigCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getInvoiceTypeOAConfigCollection(getContext(), view);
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
    public InvoiceTypeOAConfigCollection getInvoiceTypeOAConfigCollection(String oql) throws BOSException
    {
        try {
            return getController().getInvoiceTypeOAConfigCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}