package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public interface IInterfaceLog extends ICoreBillBase
{
    public InterfaceLogCollection getInterfaceLogCollection() throws BOSException;
    public InterfaceLogCollection getInterfaceLogCollection(EntityViewInfo view) throws BOSException;
    public InterfaceLogCollection getInterfaceLogCollection(String oql) throws BOSException;
    public InterfaceLogInfo getInterfaceLogInfo(IObjectPK pk) throws BOSException, EASBizException;
    public InterfaceLogInfo getInterfaceLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public InterfaceLogInfo getInterfaceLogInfo(String oql) throws BOSException, EASBizException;
    public boolean genInterfaceLog(String json, String reasonJson, String errorType, String bizType, String billType, boolean isSuccess, boolean isPartSuccess, String decription, String logId, String mainLogId, String bizSysNo) throws BOSException;
    public InterfaceLogInfo redo(InterfaceLogInfo model) throws BOSException;
    public boolean updateInterfaceLog(String logId, String json, String reasonJson, String errorType, String bizType, String billType, boolean isSuccess, boolean isPartSuccess, String description) throws BOSException;
    public IRowSet getPageInterceLog(String sql, int pageSize, int curPage) throws BOSException;
}