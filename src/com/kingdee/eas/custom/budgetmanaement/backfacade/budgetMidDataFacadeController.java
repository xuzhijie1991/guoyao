package com.kingdee.eas.custom.budgetmanaement.backfacade;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface budgetMidDataFacadeController extends BizController
{
    public void incomeChecker(Context ctx) throws BOSException, RemoteException;
    public void incomeHandle(Context ctx) throws BOSException, RemoteException;
}