/*     */ package com.kingdee.eas.custom.cbudget.app.webservice;
/*     */ 
/*     */ import com.kingdee.bos.BOSObjectFactory;
/*     */ import com.kingdee.bos.orm.core.ORMEngine;
/*     */ import com.kingdee.bos.webservice.BeanConvertHelper;
/*     */ import com.kingdee.bos.webservice.WSConfig;
/*     */ import com.kingdee.bos.webservice.WSInvokeException;
/*     */ import com.kingdee.eas.custom.cbudget.IWSBudgetFacade;
/*     */ import org.apache.axis.Message;
/*     */ import org.apache.axis.MessageContext;
/*     */ import org.apache.axis.message.SOAPEnvelope;
/*     */ import org.apache.axis.message.SOAPHeaderElement;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WSWSBudgetFacadeSrvProxy
/*     */ {
/*     */   public String[] inquiryAudit(String oaBillId) throws WSInvokeException {
/*     */     try {
/*  29 */       return getController().inquiryAudit(
/*  30 */           oaBillId);
/*     */     }
/*  32 */     catch (Throwable e) {
/*  33 */       throw new WSInvokeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String[] addPerson(String personBo) throws WSInvokeException {
/*     */     try {
/*  39 */       return getController().addPerson(
/*  40 */           personBo);
/*     */     }
/*  42 */     catch (Throwable e) {
/*  43 */       throw new WSInvokeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String[] addPartTime(String partTimeBo) throws WSInvokeException {
/*     */     try {
/*  49 */       return getController().addPartTime(
/*  50 */           partTimeBo);
/*     */     }
/*  52 */     catch (Throwable e) {
/*  53 */       throw new WSInvokeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String[] inquiryReject(String oaBillId) throws WSInvokeException {
/*     */     try {
/*  59 */       return getController().inquiryReject(
/*  60 */           oaBillId);
/*     */     }
/*  62 */     catch (Throwable e) {
/*  63 */       throw new WSInvokeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String[] inquiryAdd(String bGInquiryBo) throws WSInvokeException {
/*     */     try {
/*  69 */       return getController().inquiryAdd(
/*  70 */           bGInquiryBo);
/*     */     }
/*  72 */     catch (Throwable e) {
/*  73 */       throw new WSInvokeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String[] addAdminOrg(String adminOrgBo) throws WSInvokeException {
/*     */     try {
/*  79 */       return getController().addAdminOrg(
/*  80 */           adminOrgBo);
/*     */     }
/*  82 */     catch (Throwable e) {
/*  83 */       throw new WSInvokeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String[] inquiryClose(String oaBillId) throws WSInvokeException {
/*     */     try {
/*  89 */       return getController().inquiryClose(
/*  90 */           oaBillId);
/*     */     }
/*  92 */     catch (Throwable e) {
/*  93 */       throw new WSInvokeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String[] getBudget(String getBudgetBo) throws WSInvokeException {
/*     */     try {
/*  99 */       return getController().getBudget(
/* 100 */           getBudgetBo);
/*     */     }
/* 102 */     catch (Throwable e) {
/* 103 */       throw new WSInvokeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String[] claimAdd(String bGClaimBo) throws WSInvokeException {
/*     */     try {
/* 109 */       return getController().claimAdd(
/* 110 */           bGClaimBo);
/*     */     }
/* 112 */     catch (Throwable e) {
/* 113 */       throw new WSInvokeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private IWSBudgetFacade getController() {
/*     */     try {
/* 119 */       if (WSConfig.getRomoteLocate() != null && WSConfig.getRomoteLocate().equals("false")) {
/* 120 */         Message message = MessageContext.getCurrentContext().getRequestMessage();
/* 121 */         SOAPEnvelope soap = message.getSOAPEnvelope();
/* 122 */         SOAPHeaderElement headerElement = soap.getHeaderByName("http://login.webservice.bos.kingdee.com", "SessionId");
/* 123 */         String SessionId = headerElement.getValue();
/* 124 */         return (IWSBudgetFacade)BOSObjectFactory.createBOSObject(SessionId, "com.kingdee.eas.custom.cbudget.WSBudgetFacade");
/*     */       } 
/* 126 */       return (IWSBudgetFacade)BOSObjectFactory.createRemoteBOSObject(WSConfig.getSrvURL(), "com.kingdee.eas.custom.cbudget.WSBudgetFacade", IWSBudgetFacade.class);
/*     */     
/*     */     }
/* 129 */     catch (Throwable e) {
/* 130 */       return (IWSBudgetFacade)ORMEngine.createRemoteObject(WSConfig.getSrvURL(), "com.kingdee.eas.custom.cbudget.WSBudgetFacade", IWSBudgetFacade.class);
/*     */     } 
/*     */   }
/*     */   
/*     */   private BeanConvertHelper getBeanConvertor() {
/* 135 */     return new BeanConvertHelper();
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\app\webservice\WSWSBudgetFacadeSrvProxy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */