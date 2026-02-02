package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.jdbc.rowset.IRowSet;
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

public class InterfaceLog extends CoreBillBase implements IInterfaceLog
{
    public InterfaceLog()
    {
        super();
        registerInterface(IInterfaceLog.class, this);
    }
    public InterfaceLog(Context ctx)
    {
        super(ctx);
        registerInterface(IInterfaceLog.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("A76D4832");
    }
    private InterfaceLogController getController() throws BOSException
    {
        return (InterfaceLogController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public InterfaceLogCollection getInterfaceLogCollection() throws BOSException
    {
        try {
            return getController().getInterfaceLogCollection(getContext());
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
    public InterfaceLogCollection getInterfaceLogCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getInterfaceLogCollection(getContext(), view);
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
    public InterfaceLogCollection getInterfaceLogCollection(String oql) throws BOSException
    {
        try {
            return getController().getInterfaceLogCollection(getContext(), oql);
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
    public InterfaceLogInfo getInterfaceLogInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getInterfaceLogInfo(getContext(), pk);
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
    public InterfaceLogInfo getInterfaceLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getInterfaceLogInfo(getContext(), pk, selector);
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
    public InterfaceLogInfo getInterfaceLogInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getInterfaceLogInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成日志-User defined method
     *@param json json
     *@param reasonJson reasonJson
     *@param errorType errorType
     *@param bizType bizType
     *@param billType billType
     *@param isSuccess isSuccess
     *@param isPartSuccess isPartSuccess
     *@param decription decription
     *@param logId 外部指定的日志实体ID
     *@param mainLogId 主日志ID
     *@param bizSysNo 业务系统编码
     *@return
     */
    public boolean genInterfaceLog(String json, String reasonJson, String errorType, String bizType, String billType, boolean isSuccess, boolean isPartSuccess, String decription, String logId, String mainLogId, String bizSysNo) throws BOSException
    {
        try {
            return getController().genInterfaceLog(getContext(), json, reasonJson, errorType, bizType, billType, isSuccess, isPartSuccess, decription, logId, mainLogId, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *重新执行-User defined method
     *@param model 接口日志info
     *@return
     */
    public InterfaceLogInfo redo(InterfaceLogInfo model) throws BOSException
    {
        try {
            return getController().redo(getContext(), model);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *根据高可用方案调整，生成日志功能无条件先调用，实际执行后更新日志后续单独在此方法内处理-User defined method
     *@param logId 需要更新的日志ID
     *@param json 可能不使用，以防万一
     *@param reasonJson 可能不适用，以防万一
     *@param errorType errorType
     *@param bizType bizType
     *@param billType billType
     *@param isSuccess isSuccess
     *@param isPartSuccess isPartSuccess
     *@param description description
     *@return
     */
    public boolean updateInterfaceLog(String logId, String json, String reasonJson, String errorType, String bizType, String billType, boolean isSuccess, boolean isPartSuccess, String description) throws BOSException
    {
        try {
            return getController().updateInterfaceLog(getContext(), logId, json, reasonJson, errorType, bizType, billType, isSuccess, isPartSuccess, description);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *获取指定页日志数据-User defined method
     *@param sql sql
     *@param pageSize 页大小
     *@param curPage 当前页
     *@return
     */
    public IRowSet getPageInterceLog(String sql, int pageSize, int curPage) throws BOSException
    {
        try {
            return getController().getPageInterceLog(getContext(), sql, pageSize, curPage);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}