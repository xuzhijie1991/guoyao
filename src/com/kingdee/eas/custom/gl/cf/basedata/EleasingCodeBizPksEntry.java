package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.custom.gl.cf.basedata.app.*;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class EleasingCodeBizPksEntry extends CoreBillEntryBase implements IEleasingCodeBizPksEntry
{
    public EleasingCodeBizPksEntry()
    {
        super();
        registerInterface(IEleasingCodeBizPksEntry.class, this);
    }
    public EleasingCodeBizPksEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IEleasingCodeBizPksEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("836382C8");
    }
    private EleasingCodeBizPksEntryController getController() throws BOSException
    {
        return (EleasingCodeBizPksEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public EleasingCodeBizPksEntryInfo getEleasingCodeBizPksEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getEleasingCodeBizPksEntryInfo(getContext(), pk);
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
    public EleasingCodeBizPksEntryInfo getEleasingCodeBizPksEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getEleasingCodeBizPksEntryInfo(getContext(), pk, selector);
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
    public EleasingCodeBizPksEntryInfo getEleasingCodeBizPksEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getEleasingCodeBizPksEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public EleasingCodeBizPksEntryCollection getEleasingCodeBizPksEntryCollection() throws BOSException
    {
        try {
            return getController().getEleasingCodeBizPksEntryCollection(getContext());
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
    public EleasingCodeBizPksEntryCollection getEleasingCodeBizPksEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getEleasingCodeBizPksEntryCollection(getContext(), view);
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
    public EleasingCodeBizPksEntryCollection getEleasingCodeBizPksEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getEleasingCodeBizPksEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}