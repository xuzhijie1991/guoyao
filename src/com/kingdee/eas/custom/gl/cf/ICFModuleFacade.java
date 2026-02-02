package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import java.lang.StringBuffer;
import com.kingdee.bos.BOSException;
import java.lang.String;
import java.util.Set;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.bos.util.*;

public interface ICFModuleFacade extends IBizCtrl
{
    public String removeProVoucher(String billID, String billNum) throws BOSException;
    public void checkValiateOfRemove(ActProVoucherInfo billInfo) throws BOSException, EASBizException;
    public StringBuffer checkActPro4LoanKind(String templeteNum) throws BOSException, EASBizException;
    public String genProVoucherPackage(Set billIds) throws BOSException, EASBizException;
    public void creatBotpRelation(String sourceBillId, String destBillId) throws BOSException, EASBizException;
    public String removeProVoucherPackage(Set billIds) throws BOSException, EASBizException;
}