package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.eas.custom.gl.ebd.app.*;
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

public class CostMapEntry extends CoreBillEntryBase implements ICostMapEntry
{
    public CostMapEntry()
    {
        super();
        registerInterface(ICostMapEntry.class, this);
    }
    public CostMapEntry(Context ctx)
    {
        super(ctx);
        registerInterface(ICostMapEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("CEC5E048");
    }
    private CostMapEntryController getController() throws BOSException
    {
        return (CostMapEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public CostMapEntryInfo getCostMapEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getCostMapEntryInfo(getContext(), pk);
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
    public CostMapEntryInfo getCostMapEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getCostMapEntryInfo(getContext(), pk, selector);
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
    public CostMapEntryInfo getCostMapEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getCostMapEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public CostMapEntryCollection getCostMapEntryCollection() throws BOSException
    {
        try {
            return getController().getCostMapEntryCollection(getContext());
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
    public CostMapEntryCollection getCostMapEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getCostMapEntryCollection(getContext(), view);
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
    public CostMapEntryCollection getCostMapEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getCostMapEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}