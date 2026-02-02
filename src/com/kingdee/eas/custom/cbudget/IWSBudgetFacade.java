package com.kingdee.eas.custom.cbudget;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.IBizCtrl;
import com.kingdee.eas.common.EASBizException;

public interface IWSBudgetFacade extends IBizCtrl {
  String[] getBudget(String paramString) throws BOSException, EASBizException;
  
  String[] inquiryAdd(String paramString) throws BOSException, EASBizException;
  
  String[] inquiryAudit(String paramString) throws BOSException, EASBizException;
  
  String[] inquiryReject(String paramString) throws BOSException, EASBizException;
  
  String[] inquiryClose(String paramString) throws BOSException, EASBizException;
  
  String[] claimAdd(String paramString) throws BOSException, EASBizException;
  
  String[] addAdminOrg(String paramString) throws BOSException, EASBizException;
  
  String[] addPerson(String paramString) throws BOSException, EASBizException;
  
  String[] addPartTime(String paramString) throws BOSException, EASBizException;
  
  String[] innerAddAdminOrg(String paramString) throws BOSException, EASBizException;
  
  String[] innerAddPartTime(String paramString) throws BOSException, EASBizException;
  
  String[] innerAddPerson(String paramString) throws BOSException, EASBizException;
  
  String[] innerClaimAdd(String paramString) throws BOSException, EASBizException;
  
  String[] innerInquiryClose(String paramString) throws BOSException, EASBizException;
  
  String[] innerInquiryReject(String paramString) throws BOSException, EASBizException;
  
  String[] innerInquiryAudit(String paramString) throws BOSException, EASBizException;
  
  String[] innerInquiryAdd(String paramString) throws BOSException, EASBizException;
}


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\IWSBudgetFacade.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */