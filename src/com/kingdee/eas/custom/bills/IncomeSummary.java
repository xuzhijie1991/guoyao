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

public class IncomeSummary extends CoreBillBase implements IIncomeSummary
{
    public IncomeSummary()
    {
        super();
        registerInterface(IIncomeSummary.class, this);
    }
    public IncomeSummary(Context ctx)
    {
        super(ctx);
        registerInterface(IIncomeSummary.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("E6A07976");
    }
    private IncomeSummaryController getController() throws BOSException
    {
        return (IncomeSummaryController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public IncomeSummaryCollection getIncomeSummaryCollection() throws BOSException
    {
        try {
            return getController().getIncomeSummaryCollection(getContext());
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
    public IncomeSummaryCollection getIncomeSummaryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getIncomeSummaryCollection(getContext(), view);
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
    public IncomeSummaryCollection getIncomeSummaryCollection(String oql) throws BOSException
    {
        try {
            return getController().getIncomeSummaryCollection(getContext(), oql);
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
    public IncomeSummaryInfo getIncomeSummaryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeSummaryInfo(getContext(), pk);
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
    public IncomeSummaryInfo getIncomeSummaryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeSummaryInfo(getContext(), pk, selector);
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
    public IncomeSummaryInfo getIncomeSummaryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getIncomeSummaryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}