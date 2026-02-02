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

public interface IEleasingFacade extends IBizCtrl
{
    public String test(String json) throws BOSException;
    public String contractBase(String json, String eleasingCode, String bizSysNo) throws BOSException;
    public String contractRentSeq(String json) throws BOSException;
    public String contractRevPlan(String json) throws BOSException;
    public String contractState(String json, String eleasingCode, String bizSysNo) throws BOSException;
    public String fundBill(String json, String eleasingCode, String bizSysNo) throws BOSException;
    public String rentBill(String json, String eleasingCode, String bizSysNo) throws BOSException;
    public String preBill(String json, String eleasingCode, String bizSysNo) throws BOSException;
    public String proportionRecord(String json) throws BOSException;
    public String interestRateChange(String json, String eleasingCode, String bizSysNo) throws BOSException;
    public String invoice(String json, String eleasingCode) throws BOSException;
    public String payConfirm(String json, String eleasingCode, String bizSysNo) throws BOSException;
    public String cancelOrRedInvoice(String json, String eleasingCode) throws BOSException;
    public String queryInvoice(String json, String eleasingCode) throws BOSException;
    public String closeAccount(String json, String eleasingCode) throws BOSException;
    public String marginDeduction(String json, String eleasingCode, String bizSysNo) throws BOSException;
    public String putPayment(String json, String eleasingCode, String bizSysNo) throws BOSException;
    public String customerChange(String csm, String eleasingCode) throws BOSException, EASBizException;
    public String customerChange(String csm, String eleasingCode, String bizSysNo) throws BOSException, EASBizException;
}