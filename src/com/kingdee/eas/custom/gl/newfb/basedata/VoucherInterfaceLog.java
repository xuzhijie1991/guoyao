package com.kingdee.eas.custom.gl.newfb.basedata;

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
import com.kingdee.eas.custom.gl.newfb.basedata.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class VoucherInterfaceLog extends DataBase implements IVoucherInterfaceLog
{
    public VoucherInterfaceLog()
    {
        super();
        registerInterface(IVoucherInterfaceLog.class, this);
    }
    public VoucherInterfaceLog(Context ctx)
    {
        super(ctx);
        registerInterface(IVoucherInterfaceLog.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("0D56703C");
    }
    private VoucherInterfaceLogController getController() throws BOSException
    {
        return (VoucherInterfaceLogController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public VoucherInterfaceLogInfo getVoucherInterfaceLogInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherInterfaceLogInfo(getContext(), pk);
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
    public VoucherInterfaceLogInfo getVoucherInterfaceLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherInterfaceLogInfo(getContext(), pk, selector);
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
    public VoucherInterfaceLogInfo getVoucherInterfaceLogInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getVoucherInterfaceLogInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public VoucherInterfaceLogCollection getVoucherInterfaceLogCollection() throws BOSException
    {
        try {
            return getController().getVoucherInterfaceLogCollection(getContext());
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
    public VoucherInterfaceLogCollection getVoucherInterfaceLogCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getVoucherInterfaceLogCollection(getContext(), view);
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
    public VoucherInterfaceLogCollection getVoucherInterfaceLogCollection(String oql) throws BOSException
    {
        try {
            return getController().getVoucherInterfaceLogCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}