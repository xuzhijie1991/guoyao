package com.kingdee.eas.custom.basedata;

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
import com.kingdee.eas.custom.basedata.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class AppendTax extends CoreBillBase implements IAppendTax
{
    public AppendTax()
    {
        super();
        registerInterface(IAppendTax.class, this);
    }
    public AppendTax(Context ctx)
    {
        super(ctx);
        registerInterface(IAppendTax.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("187B6DC9");
    }
    private AppendTaxController getController() throws BOSException
    {
        return (AppendTaxController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public AppendTaxCollection getAppendTaxCollection() throws BOSException
    {
        try {
            return getController().getAppendTaxCollection(getContext());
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
    public AppendTaxCollection getAppendTaxCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getAppendTaxCollection(getContext(), view);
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
    public AppendTaxCollection getAppendTaxCollection(String oql) throws BOSException
    {
        try {
            return getController().getAppendTaxCollection(getContext(), oql);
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
    public AppendTaxInfo getAppendTaxInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getAppendTaxInfo(getContext(), pk);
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
    public AppendTaxInfo getAppendTaxInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getAppendTaxInfo(getContext(), pk, selector);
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
    public AppendTaxInfo getAppendTaxInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getAppendTaxInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}