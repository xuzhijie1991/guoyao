package com.kingdee.eas.custom.businessbills;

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
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class VoucherTemplate extends CoreBillBase implements IVoucherTemplate
{
    public VoucherTemplate()
    {
        super();
        registerInterface(IVoucherTemplate.class, this);
    }
    public VoucherTemplate(Context ctx)
    {
        super(ctx);
        registerInterface(IVoucherTemplate.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("2CE97301");
    }
    private VoucherTemplateController getController() throws BOSException
    {
        return (VoucherTemplateController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public VoucherTemplateCollection getVoucherTemplateCollection() throws BOSException
    {
        try {
            return getController().getVoucherTemplateCollection(getContext());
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
    public VoucherTemplateCollection getVoucherTemplateCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getVoucherTemplateCollection(getContext(), view);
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
    public VoucherTemplateCollection getVoucherTemplateCollection(String oql) throws BOSException
    {
        try {
            return getController().getVoucherTemplateCollection(getContext(), oql);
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
    public VoucherTemplateInfo getVoucherTemplateInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherTemplateInfo(getContext(), pk);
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
    public VoucherTemplateInfo getVoucherTemplateInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherTemplateInfo(getContext(), pk, selector);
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
    public VoucherTemplateInfo getVoucherTemplateInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherTemplateInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}