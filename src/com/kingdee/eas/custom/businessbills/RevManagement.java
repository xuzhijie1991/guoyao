package com.kingdee.eas.custom.businessbills;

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
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class RevManagement extends CoreBillBase implements IRevManagement
{
    public RevManagement()
    {
        super();
        registerInterface(IRevManagement.class, this);
    }
    public RevManagement(Context ctx)
    {
        super(ctx);
        registerInterface(IRevManagement.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("13DF393F");
    }
    private RevManagementController getController() throws BOSException
    {
        return (RevManagementController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RevManagementCollection getRevManagementCollection() throws BOSException
    {
        try {
            return getController().getRevManagementCollection(getContext());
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
    public RevManagementCollection getRevManagementCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRevManagementCollection(getContext(), view);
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
    public RevManagementCollection getRevManagementCollection(String oql) throws BOSException
    {
        try {
            return getController().getRevManagementCollection(getContext(), oql);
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
    public RevManagementInfo getRevManagementInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRevManagementInfo(getContext(), pk);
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
    public RevManagementInfo getRevManagementInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRevManagementInfo(getContext(), pk, selector);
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
    public RevManagementInfo getRevManagementInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRevManagementInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}