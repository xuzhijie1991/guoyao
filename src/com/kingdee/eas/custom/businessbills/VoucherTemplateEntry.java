package com.kingdee.eas.custom.businessbills;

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
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBillEntryBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class VoucherTemplateEntry extends CoreBillEntryBase implements IVoucherTemplateEntry
{
    public VoucherTemplateEntry()
    {
        super();
        registerInterface(IVoucherTemplateEntry.class, this);
    }
    public VoucherTemplateEntry(Context ctx)
    {
        super(ctx);
        registerInterface(IVoucherTemplateEntry.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("BFBB5DF1");
    }
    private VoucherTemplateEntryController getController() throws BOSException
    {
        return (VoucherTemplateEntryController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public VoucherTemplateEntryInfo getVoucherTemplateEntryInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherTemplateEntryInfo(getContext(), pk);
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
    public VoucherTemplateEntryInfo getVoucherTemplateEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherTemplateEntryInfo(getContext(), pk, selector);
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
    public VoucherTemplateEntryInfo getVoucherTemplateEntryInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherTemplateEntryInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public VoucherTemplateEntryCollection getVoucherTemplateEntryCollection() throws BOSException
    {
        try {
            return getController().getVoucherTemplateEntryCollection(getContext());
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
    public VoucherTemplateEntryCollection getVoucherTemplateEntryCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getVoucherTemplateEntryCollection(getContext(), view);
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
    public VoucherTemplateEntryCollection getVoucherTemplateEntryCollection(String oql) throws BOSException
    {
        try {
            return getController().getVoucherTemplateEntryCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}