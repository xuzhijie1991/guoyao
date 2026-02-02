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

public class SingleBankChange extends CoreBillBase implements ISingleBankChange
{
    public SingleBankChange()
    {
        super();
        registerInterface(ISingleBankChange.class, this);
    }
    public SingleBankChange(Context ctx)
    {
        super(ctx);
        registerInterface(ISingleBankChange.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("ACB7FC5B");
    }
    private SingleBankChangeController getController() throws BOSException
    {
        return (SingleBankChangeController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public SingleBankChangeCollection getSingleBankChangeCollection() throws BOSException
    {
        try {
            return getController().getSingleBankChangeCollection(getContext());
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
    public SingleBankChangeCollection getSingleBankChangeCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getSingleBankChangeCollection(getContext(), view);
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
    public SingleBankChangeCollection getSingleBankChangeCollection(String oql) throws BOSException
    {
        try {
            return getController().getSingleBankChangeCollection(getContext(), oql);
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
    public SingleBankChangeInfo getSingleBankChangeInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getSingleBankChangeInfo(getContext(), pk);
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
    public SingleBankChangeInfo getSingleBankChangeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getSingleBankChangeInfo(getContext(), pk, selector);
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
    public SingleBankChangeInfo getSingleBankChangeInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getSingleBankChangeInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}