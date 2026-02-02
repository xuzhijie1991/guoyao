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

public class RentTaxChange extends CoreBillBase implements IRentTaxChange
{
    public RentTaxChange()
    {
        super();
        registerInterface(IRentTaxChange.class, this);
    }
    public RentTaxChange(Context ctx)
    {
        super(ctx);
        registerInterface(IRentTaxChange.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("64B4C3BB");
    }
    private RentTaxChangeController getController() throws BOSException
    {
        return (RentTaxChangeController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RentTaxChangeCollection getRentTaxChangeCollection() throws BOSException
    {
        try {
            return getController().getRentTaxChangeCollection(getContext());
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
    public RentTaxChangeCollection getRentTaxChangeCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRentTaxChangeCollection(getContext(), view);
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
    public RentTaxChangeCollection getRentTaxChangeCollection(String oql) throws BOSException
    {
        try {
            return getController().getRentTaxChangeCollection(getContext(), oql);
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
    public RentTaxChangeInfo getRentTaxChangeInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRentTaxChangeInfo(getContext(), pk);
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
    public RentTaxChangeInfo getRentTaxChangeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRentTaxChangeInfo(getContext(), pk, selector);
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
    public RentTaxChangeInfo getRentTaxChangeInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRentTaxChangeInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}