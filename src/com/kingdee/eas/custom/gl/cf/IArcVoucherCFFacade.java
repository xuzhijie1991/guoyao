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
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public interface IArcVoucherCFFacade extends IBizCtrl
{
    public void genSingleBankApplyVoucher() throws BOSException, EASBizException;
    public void genTeamBankApplyVoucher() throws BOSException, EASBizException;
    public void genRepayCapitalAndInterestVoucher() throws BOSException, EASBizException;
    public void genQuotaLimitVoucher() throws BOSException, EASBizException;
    public void genPaymentCAPVoucher() throws BOSException, EASBizException;
    public void genPaymentFINVoucher() throws BOSException, EASBizException;
    public void genPaymentRFVoucher() throws BOSException, EASBizException;
    public void genAccruedInterestVoucher() throws BOSException, EASBizException;
    public void genCostShareVoucher() throws BOSException, EASBizException;
    public String getDefaultTemplateNum(String billID) throws BOSException, EASBizException;
    public void genSingleBankChangeVoucher() throws BOSException, EASBizException;
}