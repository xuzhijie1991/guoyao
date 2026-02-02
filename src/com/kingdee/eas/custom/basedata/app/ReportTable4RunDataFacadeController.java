package com.kingdee.eas.custom.basedata.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface ReportTable4RunDataFacadeController extends BizController
{
    public void updateUnpaidRentAndIncome(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void updateUnpaidRentAndIncome4wd(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void updateCappitalCost(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void contractRentMidPro(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void invoiceInfoPro(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void contractChangeReloadData(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void budgetReportPOne(Context ctx) throws BOSException, EASBizException, RemoteException;
}