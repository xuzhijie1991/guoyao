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
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface CapitalBizPostFacadeController extends BizController
{
    public String test(Context ctx, String jsonStr) throws BOSException, RemoteException;
    public String sysBank(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String singleBankApply(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String teamBankApply(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String repayCapitalAndInterest(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String repayCapitalAndInterestBatch(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String quotaLimit(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String paymentCAP(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String paymentFIN(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String paymentRF(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String accruedInterest(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String costShare(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String quotaLimitBatch(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String accruedInterestBatch(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
    public String singleBankChange(Context ctx, String eleasingCode, String jsonStr) throws BOSException, RemoteException;
}