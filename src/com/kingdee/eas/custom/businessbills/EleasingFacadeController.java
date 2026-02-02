package com.kingdee.eas.custom.businessbills;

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

public interface EleasingFacadeController extends BizController
{
    public String test(Context ctx, String json) throws BOSException, RemoteException;
    public String contractBase(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException, RemoteException;
    public String contractRentSeq(Context ctx, String json) throws BOSException, RemoteException;
    public String contractRevPlan(Context ctx, String json) throws BOSException, RemoteException;
    public String contractState(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException, RemoteException;
    public String fundBill(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException, RemoteException;
    public String rentBill(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException, RemoteException;
    public String preBill(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException, RemoteException;
    public String proportionRecord(Context ctx, String json) throws BOSException, RemoteException;
    public String interestRateChange(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException, RemoteException;
    public String invoice(Context ctx, String json, String eleasingCode) throws BOSException, RemoteException;
    public String payConfirm(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException, RemoteException;
    public String cancelOrRedInvoice(Context ctx, String json, String eleasingCode) throws BOSException, RemoteException;
    public String queryInvoice(Context ctx, String json, String eleasingCode) throws BOSException, RemoteException;
    public String closeAccount(Context ctx, String json, String eleasingCode) throws BOSException, RemoteException;
    public String marginDeduction(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException, RemoteException;
    public String putPayment(Context ctx, String json, String eleasingCode, String bizSysNo) throws BOSException, RemoteException;
    public String customerChange(Context ctx, String csm, String eleasingCode) throws BOSException, EASBizException, RemoteException;
    public String customerChange(Context ctx, String csm, String eleasingCode, String bizSysNo) throws BOSException, EASBizException, RemoteException;
}