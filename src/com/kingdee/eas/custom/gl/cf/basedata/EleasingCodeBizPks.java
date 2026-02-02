package com.kingdee.eas.custom.gl.cf.basedata;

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
import com.kingdee.eas.custom.gl.cf.basedata.app.*;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class EleasingCodeBizPks extends CoreBillBase implements IEleasingCodeBizPks
{
    public EleasingCodeBizPks()
    {
        super();
        registerInterface(IEleasingCodeBizPks.class, this);
    }
    public EleasingCodeBizPks(Context ctx)
    {
        super(ctx);
        registerInterface(IEleasingCodeBizPks.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("E23563CA");
    }
    private EleasingCodeBizPksController getController() throws BOSException
    {
        return (EleasingCodeBizPksController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public EleasingCodeBizPksCollection getEleasingCodeBizPksCollection() throws BOSException
    {
        try {
            return getController().getEleasingCodeBizPksCollection(getContext());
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
    public EleasingCodeBizPksCollection getEleasingCodeBizPksCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getEleasingCodeBizPksCollection(getContext(), view);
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
    public EleasingCodeBizPksCollection getEleasingCodeBizPksCollection(String oql) throws BOSException
    {
        try {
            return getController().getEleasingCodeBizPksCollection(getContext(), oql);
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
    public EleasingCodeBizPksInfo getEleasingCodeBizPksInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getEleasingCodeBizPksInfo(getContext(), pk);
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
    public EleasingCodeBizPksInfo getEleasingCodeBizPksInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getEleasingCodeBizPksInfo(getContext(), pk, selector);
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
    public EleasingCodeBizPksInfo getEleasingCodeBizPksInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getEleasingCodeBizPksInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}