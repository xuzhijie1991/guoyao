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

public class RebateShare extends CoreBillBase implements IRebateShare
{
    public RebateShare()
    {
        super();
        registerInterface(IRebateShare.class, this);
    }
    public RebateShare(Context ctx)
    {
        super(ctx);
        registerInterface(IRebateShare.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("B1F55FF5");
    }
    private RebateShareController getController() throws BOSException
    {
        return (RebateShareController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RebateShareCollection getRebateShareCollection() throws BOSException
    {
        try {
            return getController().getRebateShareCollection(getContext());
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
    public RebateShareCollection getRebateShareCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRebateShareCollection(getContext(), view);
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
    public RebateShareCollection getRebateShareCollection(String oql) throws BOSException
    {
        try {
            return getController().getRebateShareCollection(getContext(), oql);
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
    public RebateShareInfo getRebateShareInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRebateShareInfo(getContext(), pk);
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
    public RebateShareInfo getRebateShareInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRebateShareInfo(getContext(), pk, selector);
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
    public RebateShareInfo getRebateShareInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRebateShareInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *刷新/生成此返利分摊关联的所有凭证-User defined method
     *@param rebateShareId 返利分摊ID
     */
    public void refVoucher(String rebateShareId) throws BOSException, EASBizException
    {
        try {
            getController().refVoucher(getContext(), rebateShareId);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}