package com.kingdee.eas.custom.bills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.bills.app.*;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BasAssChangeTax extends CoreBillBase implements IBasAssChangeTax
{
    public BasAssChangeTax()
    {
        super();
        registerInterface(IBasAssChangeTax.class, this);
    }
    public BasAssChangeTax(Context ctx)
    {
        super(ctx);
        registerInterface(IBasAssChangeTax.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("2F4BE007");
    }
    private BasAssChangeTaxController getController() throws BOSException
    {
        return (BasAssChangeTaxController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public BasAssChangeTaxCollection getBasAssChangeTaxCollection() throws BOSException
    {
        try {
            return getController().getBasAssChangeTaxCollection(getContext());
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
    public BasAssChangeTaxCollection getBasAssChangeTaxCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getBasAssChangeTaxCollection(getContext(), view);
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
    public BasAssChangeTaxCollection getBasAssChangeTaxCollection(String oql) throws BOSException
    {
        try {
            return getController().getBasAssChangeTaxCollection(getContext(), oql);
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
    public BasAssChangeTaxInfo getBasAssChangeTaxInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getBasAssChangeTaxInfo(getContext(), pk);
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
    public BasAssChangeTaxInfo getBasAssChangeTaxInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getBasAssChangeTaxInfo(getContext(), pk, selector);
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
    public BasAssChangeTaxInfo getBasAssChangeTaxInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getBasAssChangeTaxInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}