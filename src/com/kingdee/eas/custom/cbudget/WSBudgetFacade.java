/*     */ package com.kingdee.eas.custom.cbudget;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.framework.AbstractBizCtrl;
/*     */ import com.kingdee.bos.framework.ejb.EJBRemoteException;
/*     */ import com.kingdee.bos.util.BOSObjectType;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.custom.cbudget.app.WSBudgetFacadeController;
/*     */ import java.rmi.RemoteException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WSBudgetFacade
/*     */   extends AbstractBizCtrl
/*     */   implements IWSBudgetFacade
/*     */ {
/*     */   public WSBudgetFacade() {
/*  22 */     registerInterface(IWSBudgetFacade.class, this);
/*     */   }
/*     */   
/*     */   public WSBudgetFacade(Context ctx) {
/*  26 */     super(ctx);
/*  27 */     registerInterface(IWSBudgetFacade.class, this);
/*     */   }
/*     */   
/*     */   public BOSObjectType getType() {
/*  31 */     return new BOSObjectType("72FDE0E6");
/*     */   }
/*     */   
/*     */   private WSBudgetFacadeController getController() throws BOSException {
/*  35 */     return (WSBudgetFacadeController)getBizController();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getBudget(String getBudgetBo) throws BOSException, EASBizException {
/*     */     try {
/*  45 */       return getController().getBudget(getContext(), getBudgetBo);
/*     */     }
/*  47 */     catch (RemoteException err) {
/*  48 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] inquiryAdd(String bGInquiryBo) throws BOSException, EASBizException {
/*     */     try {
/*  59 */       return getController().inquiryAdd(getContext(), bGInquiryBo);
/*     */     }
/*  61 */     catch (RemoteException err) {
/*  62 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] inquiryAudit(String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/*  73 */       return getController().inquiryAudit(getContext(), oaBillId);
/*     */     }
/*  75 */     catch (RemoteException err) {
/*  76 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] inquiryReject(String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/*  87 */       return getController().inquiryReject(getContext(), oaBillId);
/*     */     }
/*  89 */     catch (RemoteException err) {
/*  90 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] inquiryClose(String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 101 */       return getController().inquiryClose(getContext(), oaBillId);
/*     */     }
/* 103 */     catch (RemoteException err) {
/* 104 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] claimAdd(String bGClaimBo) throws BOSException, EASBizException {
/*     */     try {
/* 115 */       return getController().claimAdd(getContext(), bGClaimBo);
/*     */     }
/* 117 */     catch (RemoteException err) {
/* 118 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] addAdminOrg(String adminOrgBo) throws BOSException, EASBizException {
/*     */     try {
/* 129 */       return getController().addAdminOrg(getContext(), adminOrgBo);
/*     */     }
/* 131 */     catch (RemoteException err) {
/* 132 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] addPerson(String personBo) throws BOSException, EASBizException {
/*     */     try {
/* 143 */       return getController().addPerson(getContext(), personBo);
/*     */     }
/* 145 */     catch (RemoteException err) {
/* 146 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] addPartTime(String partTimeBo) throws BOSException, EASBizException {
/*     */     try {
/* 157 */       return getController().addPartTime(getContext(), partTimeBo);
/*     */     }
/* 159 */     catch (RemoteException err) {
/* 160 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] innerAddAdminOrg(String adminOrgBo) throws BOSException, EASBizException {
/*     */     try {
/* 171 */       return getController().innerAddAdminOrg(getContext(), adminOrgBo);
/*     */     }
/* 173 */     catch (RemoteException err) {
/* 174 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] innerAddPartTime(String partTimeBo) throws BOSException, EASBizException {
/*     */     try {
/* 185 */       return getController().innerAddPartTime(getContext(), partTimeBo);
/*     */     }
/* 187 */     catch (RemoteException err) {
/* 188 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] innerAddPerson(String personBo) throws BOSException, EASBizException {
/*     */     try {
/* 199 */       return getController().innerAddPerson(getContext(), personBo);
/*     */     }
/* 201 */     catch (RemoteException err) {
/* 202 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] innerClaimAdd(String bGClaimBo) throws BOSException, EASBizException {
/*     */     try {
/* 213 */       return getController().innerClaimAdd(getContext(), bGClaimBo);
/*     */     }
/* 215 */     catch (RemoteException err) {
/* 216 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] innerInquiryClose(String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 227 */       return getController().innerInquiryClose(getContext(), oaBillId);
/*     */     }
/* 229 */     catch (RemoteException err) {
/* 230 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] innerInquiryReject(String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 241 */       return getController().innerInquiryReject(getContext(), oaBillId);
/*     */     }
/* 243 */     catch (RemoteException err) {
/* 244 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] innerInquiryAudit(String oaBillId) throws BOSException, EASBizException {
/*     */     try {
/* 255 */       return getController().innerInquiryAudit(getContext(), oaBillId);
/*     */     }
/* 257 */     catch (RemoteException err) {
/* 258 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] innerInquiryAdd(String bGInquiryBo) throws BOSException, EASBizException {
/*     */     try {
/* 269 */       return getController().innerInquiryAdd(getContext(), bGInquiryBo);
/*     */     }
/* 271 */     catch (RemoteException err) {
/* 272 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\WSBudgetFacade.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */