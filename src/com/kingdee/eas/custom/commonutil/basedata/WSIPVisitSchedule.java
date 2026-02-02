package com.kingdee.eas.custom.commonutil.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.eas.custom.commonutil.basedata.app.*;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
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

public class WSIPVisitSchedule extends CoreBillBase implements IWSIPVisitSchedule
{
    public WSIPVisitSchedule()
    {
        super();
        registerInterface(IWSIPVisitSchedule.class, this);
    }
    public WSIPVisitSchedule(Context ctx)
    {
        super(ctx);
        registerInterface(IWSIPVisitSchedule.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("5E49DF28");
    }
    private WSIPVisitScheduleController getController() throws BOSException
    {
        return (WSIPVisitScheduleController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public WSIPVisitScheduleCollection getWSIPVisitScheduleCollection() throws BOSException
    {
        try {
            return getController().getWSIPVisitScheduleCollection(getContext());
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
    public WSIPVisitScheduleCollection getWSIPVisitScheduleCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getWSIPVisitScheduleCollection(getContext(), view);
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
    public WSIPVisitScheduleCollection getWSIPVisitScheduleCollection(String oql) throws BOSException
    {
        try {
            return getController().getWSIPVisitScheduleCollection(getContext(), oql);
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
    public WSIPVisitScheduleInfo getWSIPVisitScheduleInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getWSIPVisitScheduleInfo(getContext(), pk);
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
    public WSIPVisitScheduleInfo getWSIPVisitScheduleInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getWSIPVisitScheduleInfo(getContext(), pk, selector);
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
    public WSIPVisitScheduleInfo getWSIPVisitScheduleInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getWSIPVisitScheduleInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}