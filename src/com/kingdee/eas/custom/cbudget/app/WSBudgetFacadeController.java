package com.kingdee.eas.custom.cbudget.app;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.framework.ejb.BizController;
import com.kingdee.eas.common.EASBizException;
import java.rmi.RemoteException;

public interface WSBudgetFacadeController extends BizController {
  String[] getBudget(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] inquiryAdd(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] inquiryAudit(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] inquiryReject(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] inquiryClose(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] claimAdd(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] addAdminOrg(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] addPerson(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] addPartTime(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] innerAddAdminOrg(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] innerAddPartTime(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] innerAddPerson(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] innerClaimAdd(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] innerInquiryClose(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] innerInquiryReject(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] innerInquiryAudit(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
  
  String[] innerInquiryAdd(Context paramContext, String paramString) throws BOSException, EASBizException, RemoteException;
}


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\app\WSBudgetFacadeController.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */