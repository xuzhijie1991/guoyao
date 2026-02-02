package com.kingdee.eas.custom.gl.cf;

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
import com.kingdee.eas.custom.gl.cf.app.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class RepayCapitalAndInterest extends CoreBillBase implements IRepayCapitalAndInterest
{
    public RepayCapitalAndInterest()
    {
        super();
        registerInterface(IRepayCapitalAndInterest.class, this);
    }
    public RepayCapitalAndInterest(Context ctx)
    {
        super(ctx);
        registerInterface(IRepayCapitalAndInterest.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("2866B747");
    }
    private RepayCapitalAndInterestController getController() throws BOSException
    {
        return (RepayCapitalAndInterestController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RepayCapitalAndInterestCollection getRepayCapitalAndInterestCollection() throws BOSException
    {
        try {
            return getController().getRepayCapitalAndInterestCollection(getContext());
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
    public RepayCapitalAndInterestCollection getRepayCapitalAndInterestCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRepayCapitalAndInterestCollection(getContext(), view);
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
    public RepayCapitalAndInterestCollection getRepayCapitalAndInterestCollection(String oql) throws BOSException
    {
        try {
            return getController().getRepayCapitalAndInterestCollection(getContext(), oql);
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
    public RepayCapitalAndInterestInfo getRepayCapitalAndInterestInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRepayCapitalAndInterestInfo(getContext(), pk);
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
    public RepayCapitalAndInterestInfo getRepayCapitalAndInterestInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRepayCapitalAndInterestInfo(getContext(), pk, selector);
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
    public RepayCapitalAndInterestInfo getRepayCapitalAndInterestInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRepayCapitalAndInterestInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}