package com.kingdee.eas.custom.gl.cf.app;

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

public interface ArcVoucherCFFacadeController extends BizController
{
    public void genSingleBankApplyVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void genTeamBankApplyVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void genRepayCapitalAndInterestVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void genQuotaLimitVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void genPaymentCAPVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void genPaymentFINVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void genPaymentRFVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void genAccruedInterestVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void genCostShareVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public String getDefaultTemplateNum(Context ctx, String billID) throws BOSException, EASBizException, RemoteException;
    public void genSingleBankChangeVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
}