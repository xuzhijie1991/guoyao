package com.kingdee.eas.custom.gl.bizupdate.bills;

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
import com.kingdee.eas.custom.gl.bizupdate.bills.app.*;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BizInteractLog extends CoreBillBase implements IBizInteractLog
{
    public BizInteractLog()
    {
        super();
        registerInterface(IBizInteractLog.class, this);
    }
    public BizInteractLog(Context ctx)
    {
        super(ctx);
        registerInterface(IBizInteractLog.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("435F184D");
    }
    private BizInteractLogController getController() throws BOSException
    {
        return (BizInteractLogController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public BizInteractLogCollection getBizInteractLogCollection() throws BOSException
    {
        try {
            return getController().getBizInteractLogCollection(getContext());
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
    public BizInteractLogCollection getBizInteractLogCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getBizInteractLogCollection(getContext(), view);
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
    public BizInteractLogCollection getBizInteractLogCollection(String oql) throws BOSException
    {
        try {
            return getController().getBizInteractLogCollection(getContext(), oql);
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
    public BizInteractLogInfo getBizInteractLogInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getBizInteractLogInfo(getContext(), pk);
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
    public BizInteractLogInfo getBizInteractLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getBizInteractLogInfo(getContext(), pk, selector);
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
    public BizInteractLogInfo getBizInteractLogInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getBizInteractLogInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}