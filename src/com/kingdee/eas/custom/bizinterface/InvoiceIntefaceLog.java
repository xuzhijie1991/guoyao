package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.eas.custom.bizinterface.app.*;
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

public class InvoiceIntefaceLog extends DataBase implements IInvoiceIntefaceLog
{
    public InvoiceIntefaceLog()
    {
        super();
        registerInterface(IInvoiceIntefaceLog.class, this);
    }
    public InvoiceIntefaceLog(Context ctx)
    {
        super(ctx);
        registerInterface(IInvoiceIntefaceLog.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("15A686A1");
    }
    private InvoiceIntefaceLogController getController() throws BOSException
    {
        return (InvoiceIntefaceLogController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public InvoiceIntefaceLogInfo getInvoiceIntefaceLogInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getInvoiceIntefaceLogInfo(getContext(), pk);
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
    public InvoiceIntefaceLogInfo getInvoiceIntefaceLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getInvoiceIntefaceLogInfo(getContext(), pk, selector);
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
    public InvoiceIntefaceLogInfo getInvoiceIntefaceLogInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getInvoiceIntefaceLogInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public InvoiceIntefaceLogCollection getInvoiceIntefaceLogCollection() throws BOSException
    {
        try {
            return getController().getInvoiceIntefaceLogCollection(getContext());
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
    public InvoiceIntefaceLogCollection getInvoiceIntefaceLogCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getInvoiceIntefaceLogCollection(getContext(), view);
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
    public InvoiceIntefaceLogCollection getInvoiceIntefaceLogCollection(String oql) throws BOSException
    {
        try {
            return getController().getInvoiceIntefaceLogCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *服务端读取本地文件-User defined method
     *@param dyncFolder 动态文件夹地址，需要读取的文件所在的文件夹
     *@param dyncFileName 动态文件名称
     *@param characterCode 读取文件所需的统一字符编码
     *@return
     */
    public String readDateFromFileByJsonCashUtil(String dyncFolder, String dyncFileName, String characterCode) throws BOSException, EASBizException
    {
        try {
            return getController().readDateFromFileByJsonCashUtil(getContext(), dyncFolder, dyncFileName, characterCode);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *回传对应的信息给Eleasing-User defined method
     *@param requestDateJsonStr 用于返回的Json数据，字符串形式
     */
    public void callEleasingInterfaceRes(String requestDateJsonStr) throws BOSException, EASBizException
    {
        try {
            getController().callEleasingInterfaceRes(getContext(), requestDateJsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}