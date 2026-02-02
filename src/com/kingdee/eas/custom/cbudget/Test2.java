/*     */ package com.kingdee.eas.custom.cbudget;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.framework.ejb.EJBRemoteException;
/*     */ import com.kingdee.bos.metadata.entity.EntityViewInfo;
/*     */ import com.kingdee.bos.metadata.entity.SelectorItemCollection;
/*     */ import com.kingdee.bos.util.BOSObjectType;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.custom.cbudget.app.Test2Controller;
/*     */ import com.kingdee.eas.framework.DataBase;
/*     */ import java.rmi.RemoteException;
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
/*     */ public class Test2
/*     */   extends DataBase
/*     */   implements ITest2
/*     */ {
/*     */   public Test2() {
/*  29 */     registerInterface(ITest2.class, this);
/*     */   }
/*     */   
/*     */   public Test2(Context ctx) {
/*  33 */     super(ctx);
/*  34 */     registerInterface(ITest2.class, this);
/*     */   }
/*     */   
/*     */   public BOSObjectType getType() {
/*  38 */     return new BOSObjectType("0DE519B5");
/*     */   }
/*     */   
/*     */   private Test2Controller getController() throws BOSException {
/*  42 */     return (Test2Controller)getBizController();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Test2Info getTest2Info(IObjectPK pk) throws BOSException, EASBizException {
/*     */     try {
/*  52 */       return getController().getTest2Info(getContext(), pk);
/*     */     }
/*  54 */     catch (RemoteException err) {
/*  55 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Test2Info getTest2Info(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException {
/*     */     try {
/*  67 */       return getController().getTest2Info(getContext(), pk, selector);
/*     */     }
/*  69 */     catch (RemoteException err) {
/*  70 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Test2Info getTest2Info(String oql) throws BOSException, EASBizException {
/*     */     try {
/*  81 */       return getController().getTest2Info(getContext(), oql);
/*     */     }
/*  83 */     catch (RemoteException err) {
/*  84 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Test2Collection getTest2Collection() throws BOSException {
/*     */     try {
/*  94 */       return getController().getTest2Collection(getContext());
/*     */     }
/*  96 */     catch (RemoteException err) {
/*  97 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Test2Collection getTest2Collection(EntityViewInfo view) throws BOSException {
/*     */     try {
/* 108 */       return getController().getTest2Collection(getContext(), view);
/*     */     }
/* 110 */     catch (RemoteException err) {
/* 111 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Test2Collection getTest2Collection(String oql) throws BOSException {
/*     */     try {
/* 122 */       return getController().getTest2Collection(getContext(), oql);
/*     */     }
/* 124 */     catch (RemoteException err) {
/* 125 */       throw new EJBRemoteException(err);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\Test2.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */