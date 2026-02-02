package com.kingdee.eas.custom.gl.autovoucher;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.gl.autovoucher.app.*;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class VoucherThreadRecords extends DataBase implements IVoucherThreadRecords
{
    public VoucherThreadRecords()
    {
        super();
        registerInterface(IVoucherThreadRecords.class, this);
    }
    public VoucherThreadRecords(Context ctx)
    {
        super(ctx);
        registerInterface(IVoucherThreadRecords.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("4DB623F7");
    }
    private VoucherThreadRecordsController getController() throws BOSException
    {
        return (VoucherThreadRecordsController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public VoucherThreadRecordsInfo getVoucherThreadRecordsInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherThreadRecordsInfo(getContext(), pk);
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
    public VoucherThreadRecordsInfo getVoucherThreadRecordsInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherThreadRecordsInfo(getContext(), pk, selector);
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
    public VoucherThreadRecordsInfo getVoucherThreadRecordsInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherThreadRecordsInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public VoucherThreadRecordsCollection getVoucherThreadRecordsCollection() throws BOSException
    {
        try {
            return getController().getVoucherThreadRecordsCollection(getContext());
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
    public VoucherThreadRecordsCollection getVoucherThreadRecordsCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getVoucherThreadRecordsCollection(getContext(), view);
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
    public VoucherThreadRecordsCollection getVoucherThreadRecordsCollection(String oql) throws BOSException
    {
        try {
            return getController().getVoucherThreadRecordsCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}