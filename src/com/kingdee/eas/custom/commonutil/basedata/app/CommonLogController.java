package com.kingdee.eas.custom.commonutil.basedata.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.app.DataBaseController;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface CommonLogController extends DataBaseController
{
    public CommonLogInfo getCommonLogInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public CommonLogInfo getCommonLogInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public CommonLogInfo getCommonLogInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public CommonLogCollection getCommonLogCollection(Context ctx) throws BOSException, RemoteException;
    public CommonLogCollection getCommonLogCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public CommonLogCollection getCommonLogCollection(Context ctx, String oql) throws BOSException, RemoteException;
}