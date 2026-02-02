package com.kingdee.eas.custom.bills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.bills.app.*;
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

public class PreVerifyEntry extends CoreBillEntryBase implements IPreVerifyEntry
{
    public PreVerifyEntry()
    {
        super();
        registerInterface(IPreVerifyEntry.class, this);
    }
    public PreVerifyEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IPreVerifyEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("24F0103D");
    }
    private PreVerifyEntryController getController() throws BOSException
    {
        return (PreVerifyEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public PreVerifyEntryInfo getPreVerifyEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getPreVerifyEntryInfo(getContext(), pk);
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
    public PreVerifyEntryInfo getPreVerifyEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getPreVerifyEntryInfo(getContext(), pk, selector);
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
    public PreVerifyEntryInfo getPreVerifyEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getPreVerifyEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public PreVerifyEntryCollection getPreVerifyEntryCollection() throws BOSException
    {
        try {
            return getController().getPreVerifyEntryCollection(getContext());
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
    public PreVerifyEntryCollection getPreVerifyEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getPreVerifyEntryCollection(getContext(), view);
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
    public PreVerifyEntryCollection getPreVerifyEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getPreVerifyEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}