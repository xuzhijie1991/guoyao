package com.kingdee.eas.custom.bills.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface IncomeConfirmCacheTaskFacadeController extends BizController
{
    public String taskCache(Context ctx) throws BOSException, RemoteException;
    public void debitMappingCache(Context ctx, IObjectValue model) throws BOSException, RemoteException;
    public String debitMappingCheck(Context ctx, String offset, boolean isForceUpdate) throws BOSException, RemoteException;
}