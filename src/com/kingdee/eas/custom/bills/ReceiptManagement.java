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

public class ReceiptManagement extends CoreBillBase implements IReceiptManagement
{
    public ReceiptManagement()
    {
        super();
        registerInterface(IReceiptManagement.class, this);
    }
    public ReceiptManagement(Context ctx)
    {
        super(ctx);
        registerInterface(IReceiptManagement.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("5D0037D4");
    }
    private ReceiptManagementController getController() throws BOSException
    {
        return (ReceiptManagementController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ReceiptManagementCollection getReceiptManagementCollection() throws BOSException
    {
        try {
            return getController().getReceiptManagementCollection(getContext());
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
    public ReceiptManagementCollection getReceiptManagementCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getReceiptManagementCollection(getContext(), view);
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
    public ReceiptManagementCollection getReceiptManagementCollection(String oql) throws BOSException
    {
        try {
            return getController().getReceiptManagementCollection(getContext(), oql);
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
    public ReceiptManagementInfo getReceiptManagementInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getReceiptManagementInfo(getContext(), pk);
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
    public ReceiptManagementInfo getReceiptManagementInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getReceiptManagementInfo(getContext(), pk, selector);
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
    public ReceiptManagementInfo getReceiptManagementInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getReceiptManagementInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}