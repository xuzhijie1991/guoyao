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

public class PayComfirmEntry extends CoreBillEntryBase implements IPayComfirmEntry
{
    public PayComfirmEntry()
    {
        super();
        registerInterface(IPayComfirmEntry.class, this);
    }
    public PayComfirmEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IPayComfirmEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("DF6C92B4");
    }
    private PayComfirmEntryController getController() throws BOSException
    {
        return (PayComfirmEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public PayComfirmEntryInfo getPayComfirmEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getPayComfirmEntryInfo(getContext(), pk);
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
    public PayComfirmEntryInfo getPayComfirmEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getPayComfirmEntryInfo(getContext(), pk, selector);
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
    public PayComfirmEntryInfo getPayComfirmEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getPayComfirmEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public PayComfirmEntryCollection getPayComfirmEntryCollection() throws BOSException
    {
        try {
            return getController().getPayComfirmEntryCollection(getContext());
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
    public PayComfirmEntryCollection getPayComfirmEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getPayComfirmEntryCollection(getContext(), view);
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
    public PayComfirmEntryCollection getPayComfirmEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getPayComfirmEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}