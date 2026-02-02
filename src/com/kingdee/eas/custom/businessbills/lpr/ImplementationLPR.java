package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.eas.custom.businessbills.lpr.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ImplementationLPR extends CoreBillBase implements IImplementationLPR
{
    public ImplementationLPR()
    {
        super();
        registerInterface(IImplementationLPR.class, this);
    }
    public ImplementationLPR(Context ctx)
    {
        super(ctx);
        registerInterface(IImplementationLPR.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("1BF88055");
    }
    private ImplementationLPRController getController() throws BOSException
    {
        return (ImplementationLPRController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ImplementationLPRCollection getImplementationLPRCollection() throws BOSException
    {
        try {
            return getController().getImplementationLPRCollection(getContext());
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
    public ImplementationLPRCollection getImplementationLPRCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getImplementationLPRCollection(getContext(), view);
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
    public ImplementationLPRCollection getImplementationLPRCollection(String oql) throws BOSException
    {
        try {
            return getController().getImplementationLPRCollection(getContext(), oql);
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
    public ImplementationLPRInfo getImplementationLPRInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getImplementationLPRInfo(getContext(), pk);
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
    public ImplementationLPRInfo getImplementationLPRInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getImplementationLPRInfo(getContext(), pk, selector);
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
    public ImplementationLPRInfo getImplementationLPRInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getImplementationLPRInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}