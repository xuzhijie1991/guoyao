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

public class PreVerifyRed extends CoreBillBase implements IPreVerifyRed
{
    public PreVerifyRed()
    {
        super();
        registerInterface(IPreVerifyRed.class, this);
    }
    public PreVerifyRed(Context ctx)
    {
        super(ctx);
        registerInterface(IPreVerifyRed.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("49D4371C");
    }
    private PreVerifyRedController getController() throws BOSException
    {
        return (PreVerifyRedController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public PreVerifyRedCollection getPreVerifyRedCollection() throws BOSException
    {
        try {
            return getController().getPreVerifyRedCollection(getContext());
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
    public PreVerifyRedCollection getPreVerifyRedCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getPreVerifyRedCollection(getContext(), view);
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
    public PreVerifyRedCollection getPreVerifyRedCollection(String oql) throws BOSException
    {
        try {
            return getController().getPreVerifyRedCollection(getContext(), oql);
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
    public PreVerifyRedInfo getPreVerifyRedInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getPreVerifyRedInfo(getContext(), pk);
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
    public PreVerifyRedInfo getPreVerifyRedInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getPreVerifyRedInfo(getContext(), pk, selector);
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
    public PreVerifyRedInfo getPreVerifyRedInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getPreVerifyRedInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}