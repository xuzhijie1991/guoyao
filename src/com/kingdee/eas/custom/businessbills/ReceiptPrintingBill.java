package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import java.util.Map;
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

public class ReceiptPrintingBill extends CoreBillBase implements IReceiptPrintingBill
{
    public ReceiptPrintingBill()
    {
        super();
        registerInterface(IReceiptPrintingBill.class, this);
    }
    public ReceiptPrintingBill(Context ctx)
    {
        super(ctx);
        registerInterface(IReceiptPrintingBill.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("56A6BF4D");
    }
    private ReceiptPrintingBillController getController() throws BOSException
    {
        return (ReceiptPrintingBillController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ReceiptPrintingBillCollection getReceiptPrintingBillCollection() throws BOSException
    {
        try {
            return getController().getReceiptPrintingBillCollection(getContext());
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
    public ReceiptPrintingBillCollection getReceiptPrintingBillCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getReceiptPrintingBillCollection(getContext(), view);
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
    public ReceiptPrintingBillCollection getReceiptPrintingBillCollection(String oql) throws BOSException
    {
        try {
            return getController().getReceiptPrintingBillCollection(getContext(), oql);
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
    public ReceiptPrintingBillInfo getReceiptPrintingBillInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getReceiptPrintingBillInfo(getContext(), pk);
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
    public ReceiptPrintingBillInfo getReceiptPrintingBillInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getReceiptPrintingBillInfo(getContext(), pk, selector);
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
    public ReceiptPrintingBillInfo getReceiptPrintingBillInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getReceiptPrintingBillInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *afterPrint-User defined method
     *@param model model
     */
    public void afterPrint(ReceiptPrintingBillInfo model) throws BOSException
    {
        try {
            getController().afterPrint(getContext(), model);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *调用契约锁接口-User defined method
     *@param map 参数map
     *@return
     */
    public Map foundDownUrl(Map map) throws BOSException
    {
        try {
            return getController().foundDownUrl(getContext(), map);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}