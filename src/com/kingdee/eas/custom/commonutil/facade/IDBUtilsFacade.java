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

public interface IDBUtilsFacade extends IBizCtrl
{
    public void executeSqlVoid(String executeSql) throws BOSException, EASBizException;
    public IRowSet executeQuery(String executeSql) throws BOSException, EASBizException;
}