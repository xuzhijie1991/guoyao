package com.kingdee.eas.custom.gl.cf;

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

public interface ICapitalBizPostFacade extends IBizCtrl
{
    public String test(String jsonStr) throws BOSException;
    public String sysBank(String eleasingCode, String jsonStr) throws BOSException;
    public String singleBankApply(String eleasingCode, String jsonStr) throws BOSException;
    public String teamBankApply(String eleasingCode, String jsonStr) throws BOSException;
    public String repayCapitalAndInterest(String eleasingCode, String jsonStr) throws BOSException;
    public String repayCapitalAndInterestBatch(String eleasingCode, String jsonStr) throws BOSException;
    public String quotaLimit(String eleasingCode, String jsonStr) throws BOSException;
    public String paymentCAP(String eleasingCode, String jsonStr) throws BOSException;
    public String paymentFIN(String eleasingCode, String jsonStr) throws BOSException;
    public String paymentRF(String eleasingCode, String jsonStr) throws BOSException;
    public String accruedInterest(String eleasingCode, String jsonStr) throws BOSException;
    public String costShare(String eleasingCode, String jsonStr) throws BOSException;
    public String quotaLimitBatch(String eleasingCode, String jsonStr) throws BOSException;
    public String accruedInterestBatch(String eleasingCode, String jsonStr) throws BOSException;
    public String singleBankChange(String eleasingCode, String jsonStr) throws BOSException;
}