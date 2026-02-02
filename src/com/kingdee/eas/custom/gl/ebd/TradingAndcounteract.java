package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.eas.custom.gl.ebd.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class TradingAndcounteract extends CoreBillBase implements ITradingAndcounteract
{
    public TradingAndcounteract()
    {
        super();
        registerInterface(ITradingAndcounteract.class, this);
    }
    public TradingAndcounteract(Context ctx)
    {
        super(ctx);
        registerInterface(ITradingAndcounteract.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("E48CBA71");
    }
    private TradingAndcounteractController getController() throws BOSException
    {
        return (TradingAndcounteractController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public TradingAndcounteractCollection getTradingAndcounteractCollection() throws BOSException
    {
        try {
            return getController().getTradingAndcounteractCollection(getContext());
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
    public TradingAndcounteractCollection getTradingAndcounteractCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getTradingAndcounteractCollection(getContext(), view);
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
    public TradingAndcounteractCollection getTradingAndcounteractCollection(String oql) throws BOSException
    {
        try {
            return getController().getTradingAndcounteractCollection(getContext(), oql);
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
    public TradingAndcounteractInfo getTradingAndcounteractInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getTradingAndcounteractInfo(getContext(), pk);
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
    public TradingAndcounteractInfo getTradingAndcounteractInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getTradingAndcounteractInfo(getContext(), pk, selector);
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
    public TradingAndcounteractInfo getTradingAndcounteractInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getTradingAndcounteractInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}