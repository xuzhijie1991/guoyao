package com.kingdee.eas.custom.commonutil.facade;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface DBUtilsFacadeController extends BizController
{
    public void executeSqlVoid(Context ctx, String executeSql) throws BOSException, EASBizException, RemoteException;
    public IRowSet executeQuery(Context ctx, String executeSql) throws BOSException, EASBizException, RemoteException;
}