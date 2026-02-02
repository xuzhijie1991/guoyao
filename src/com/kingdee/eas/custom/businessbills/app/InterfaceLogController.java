package com.kingdee.eas.custom.businessbills.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.app.CoreBillBaseController;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface InterfaceLogController extends CoreBillBaseController
{
    public InterfaceLogCollection getInterfaceLogCollection(Context ctx) throws BOSException, RemoteException;
    public InterfaceLogCollection getInterfaceLogCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public InterfaceLogCollection getInterfaceLogCollection(Context ctx, String oql) throws BOSException, RemoteException;
    public InterfaceLogInfo getInterfaceLogInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public InterfaceLogInfo getInterfaceLogInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public InterfaceLogInfo getInterfaceLogInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public boolean genInterfaceLog(Context ctx, String json, String reasonJson, String errorType, String bizType, String billType, boolean isSuccess, boolean isPartSuccess, String decription, String logId, String mainLogId, String bizSysNo) throws BOSException, RemoteException;
    public InterfaceLogInfo redo(Context ctx, InterfaceLogInfo model) throws BOSException, RemoteException;
    public boolean updateInterfaceLog(Context ctx, String logId, String json, String reasonJson, String errorType, String bizType, String billType, boolean isSuccess, boolean isPartSuccess, String description) throws BOSException, RemoteException;
    public IRowSet getPageInterceLog(Context ctx, String sql, int pageSize, int curPage) throws BOSException, RemoteException;
}