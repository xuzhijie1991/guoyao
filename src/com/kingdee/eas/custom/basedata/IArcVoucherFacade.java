package com.kingdee.eas.custom.basedata;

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

public interface IArcVoucherFacade extends IBizCtrl
{
    public void GenerateReceiptManagementVoucher() throws BOSException, EASBizException;
    public void GeneratePayConfirmVoucher() throws BOSException, EASBizException;
    public void GeneratePutPaymentVoucher() throws BOSException, EASBizException;
    public void GenerateRentCreationVoucher() throws BOSException, EASBizException;
    public void GeneratePaymentManagementVoucher() throws BOSException, EASBizException;
    public void GenerateAdvanceManagementVoucher() throws BOSException, EASBizException;
    public void GenerateIncomeConfirmVoucher() throws BOSException, EASBizException;
    public void GenerateMarginDeductionVoucher() throws BOSException, EASBizException;
    public void GenerateChangeManageVoucher() throws BOSException, EASBizException;
    public void GenerateAdjustInterestMatterVoucher() throws BOSException, EASBizException;
    public void GenerateBasAssChangeTaxVoucher() throws BOSException, EASBizException;
    public void GenerateRentTaxChangeVoucher() throws BOSException, EASBizException;
    public void GenerateRevVerifyRedVoucher() throws BOSException, EASBizException;
    public void GenerateRevVerifyVoucher() throws BOSException, EASBizException;
    public void GeneratePreVerifyVoucher() throws BOSException, EASBizException;
    public void GeneratePreVerifyRedVoucher() throws BOSException, EASBizException;
}