package com.kingdee.eas.custom.gl.cf.app;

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

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface CFModuleFacadeController extends BizController
{
    public String removeProVoucher(Context ctx, String billID, String billNum) throws BOSException, RemoteException;
    public void checkValiateOfRemove(Context ctx, ActProVoucherInfo billInfo) throws BOSException, EASBizException, RemoteException;
    public StringBuffer checkActPro4LoanKind(Context ctx, String templeteNum) throws BOSException, EASBizException, RemoteException;
    public String genProVoucherPackage(Context ctx, Set billIds) throws BOSException, EASBizException, RemoteException;
    public void creatBotpRelation(Context ctx, String sourceBillId, String destBillId) throws BOSException, EASBizException, RemoteException;
    public String removeProVoucherPackage(Context ctx, Set billIds) throws BOSException, EASBizException, RemoteException;
}