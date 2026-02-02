package com.kingdee.eas.custom.gl.dei.bizbill;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.eas.custom.gl.dei.bizbill.app.*;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class RedConfirmBillEntry extends CoreBillEntryBase implements IRedConfirmBillEntry
{
    public RedConfirmBillEntry()
    {
        super();
        registerInterface(IRedConfirmBillEntry.class, this);
    }
    public RedConfirmBillEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IRedConfirmBillEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("D9FBC244");
    }
    private RedConfirmBillEntryController getController() throws BOSException
    {
        return (RedConfirmBillEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public RedConfirmBillEntryInfo getRedConfirmBillEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRedConfirmBillEntryInfo(getContext(), pk);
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
    public RedConfirmBillEntryInfo getRedConfirmBillEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRedConfirmBillEntryInfo(getContext(), pk, selector);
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
    public RedConfirmBillEntryInfo getRedConfirmBillEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRedConfirmBillEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RedConfirmBillEntryCollection getRedConfirmBillEntryCollection() throws BOSException
    {
        try {
            return getController().getRedConfirmBillEntryCollection(getContext());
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
    public RedConfirmBillEntryCollection getRedConfirmBillEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRedConfirmBillEntryCollection(getContext(), view);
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
    public RedConfirmBillEntryCollection getRedConfirmBillEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getRedConfirmBillEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}