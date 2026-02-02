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

public class SingleBankApply extends CoreBillBase implements ISingleBankApply
{
    public SingleBankApply()
    {
        super();
        registerInterface(ISingleBankApply.class, this);
    }
    public SingleBankApply(Context ctx)
    {
        super(ctx);
        registerInterface(ISingleBankApply.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("B2E55963");
    }
    private SingleBankApplyController getController() throws BOSException
    {
        return (SingleBankApplyController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public SingleBankApplyCollection getSingleBankApplyCollection() throws BOSException
    {
        try {
            return getController().getSingleBankApplyCollection(getContext());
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
    public SingleBankApplyCollection getSingleBankApplyCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getSingleBankApplyCollection(getContext(), view);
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
    public SingleBankApplyCollection getSingleBankApplyCollection(String oql) throws BOSException
    {
        try {
            return getController().getSingleBankApplyCollection(getContext(), oql);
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
    public SingleBankApplyInfo getSingleBankApplyInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getSingleBankApplyInfo(getContext(), pk);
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
    public SingleBankApplyInfo getSingleBankApplyInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getSingleBankApplyInfo(getContext(), pk, selector);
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
    public SingleBankApplyInfo getSingleBankApplyInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getSingleBankApplyInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}