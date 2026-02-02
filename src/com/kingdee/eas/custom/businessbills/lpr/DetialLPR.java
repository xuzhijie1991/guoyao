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

public class DetialLPR extends CoreBillBase implements IDetialLPR
{
    public DetialLPR()
    {
        super();
        registerInterface(IDetialLPR.class, this);
    }
    public DetialLPR(Context ctx)
    {
        super(ctx);
        registerInterface(IDetialLPR.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F88CED46");
    }
    private DetialLPRController getController() throws BOSException
    {
        return (DetialLPRController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public DetialLPRCollection getDetialLPRCollection() throws BOSException
    {
        try {
            return getController().getDetialLPRCollection(getContext());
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
    public DetialLPRCollection getDetialLPRCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getDetialLPRCollection(getContext(), view);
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
    public DetialLPRCollection getDetialLPRCollection(String oql) throws BOSException
    {
        try {
            return getController().getDetialLPRCollection(getContext(), oql);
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
    public DetialLPRInfo getDetialLPRInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getDetialLPRInfo(getContext(), pk);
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
    public DetialLPRInfo getDetialLPRInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getDetialLPRInfo(getContext(), pk, selector);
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
    public DetialLPRInfo getDetialLPRInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getDetialLPRInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}