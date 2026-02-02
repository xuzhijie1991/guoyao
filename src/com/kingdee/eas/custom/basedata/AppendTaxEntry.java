package com.kingdee.eas.custom.basedata;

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
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.custom.basedata.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class AppendTaxEntry extends CoreBillEntryBase implements IAppendTaxEntry
{
    public AppendTaxEntry()
    {
        super();
        registerInterface(IAppendTaxEntry.class, this);
    }
    public AppendTaxEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IAppendTaxEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("579EE029");
    }
    private AppendTaxEntryController getController() throws BOSException
    {
        return (AppendTaxEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public AppendTaxEntryInfo getAppendTaxEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getAppendTaxEntryInfo(getContext(), pk);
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
    public AppendTaxEntryInfo getAppendTaxEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getAppendTaxEntryInfo(getContext(), pk, selector);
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
    public AppendTaxEntryInfo getAppendTaxEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getAppendTaxEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public AppendTaxEntryCollection getAppendTaxEntryCollection() throws BOSException
    {
        try {
            return getController().getAppendTaxEntryCollection(getContext());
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
    public AppendTaxEntryCollection getAppendTaxEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getAppendTaxEntryCollection(getContext(), view);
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
    public AppendTaxEntryCollection getAppendTaxEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getAppendTaxEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}