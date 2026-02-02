package com.kingdee.eas.custom.basedata.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface BizPeriodMaintainFacadeController extends BizController
{
    public String bizPeriodMaintain(Context ctx) throws BOSException, EASBizException, RemoteException;
    public String glUpdateIncomeData(Context ctx) throws BOSException, RemoteException;
    public String adjInterest(Context ctx) throws BOSException, EASBizException, RemoteException;
    public String incomeComput(Context ctx) throws BOSException, EASBizException, RemoteException;
    public String redoLogforBank(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void redoInterfaceLog(Context ctx) throws BOSException, RemoteException;
    public void redoInvoiceResponse(Context ctx, int preDayNumber) throws BOSException, EASBizException, RemoteException;
    public void redoPrintBillResponse(Context ctx, int preDayNumber) throws BOSException, RemoteException;
}