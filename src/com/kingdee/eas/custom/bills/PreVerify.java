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

public class PreVerify extends CoreBillBase implements IPreVerify
{
    public PreVerify()
    {
        super();
        registerInterface(IPreVerify.class, this);
    }
    public PreVerify(Context ctx)
    {
        super(ctx);
        registerInterface(IPreVerify.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("20498135");
    }
    private PreVerifyController getController() throws BOSException
    {
        return (PreVerifyController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public PreVerifyCollection getPreVerifyCollection() throws BOSException
    {
        try {
            return getController().getPreVerifyCollection(getContext());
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
    public PreVerifyCollection getPreVerifyCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getPreVerifyCollection(getContext(), view);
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
    public PreVerifyCollection getPreVerifyCollection(String oql) throws BOSException
    {
        try {
            return getController().getPreVerifyCollection(getContext(), oql);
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
    public PreVerifyInfo getPreVerifyInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getPreVerifyInfo(getContext(), pk);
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
    public PreVerifyInfo getPreVerifyInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getPreVerifyInfo(getContext(), pk, selector);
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
    public PreVerifyInfo getPreVerifyInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getPreVerifyInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}