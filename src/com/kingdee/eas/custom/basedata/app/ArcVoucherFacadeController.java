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

public interface ArcVoucherFacadeController extends BizController
{
    public void GenerateReceiptManagementVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GeneratePayConfirmVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GeneratePutPaymentVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateRentCreationVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GeneratePaymentManagementVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateAdvanceManagementVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateIncomeConfirmVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateMarginDeductionVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateChangeManageVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateAdjustInterestMatterVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateBasAssChangeTaxVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateRentTaxChangeVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateRevVerifyRedVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GenerateRevVerifyVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GeneratePreVerifyVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void GeneratePreVerifyRedVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
}