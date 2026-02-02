/*    */ package com.kingdee.eas.custom.cbudget;
/*    */ 
/*    */ import com.kingdee.bos.BOSException;
/*    */ import com.kingdee.bos.BOSObjectFactory;
/*    */ import com.kingdee.bos.Context;
/*    */ import com.kingdee.bos.util.BOSObjectType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class WSBudgetFacadeFactory
/*    */ {
/*    */   public static IWSBudgetFacade getRemoteInstance() throws BOSException {
/* 15 */     return (IWSBudgetFacade)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("72FDE0E6"), IWSBudgetFacade.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public static IWSBudgetFacade getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException {
/* 20 */     return (IWSBudgetFacade)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("72FDE0E6"), IWSBudgetFacade.class, objectCtx);
/*    */   }
/*    */   
/*    */   public static IWSBudgetFacade getLocalInstance(Context ctx) throws BOSException {
/* 24 */     return (IWSBudgetFacade)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("72FDE0E6"));
/*    */   }
/*    */   
/*    */   public static IWSBudgetFacade getLocalInstance(String sessionID) throws BOSException {
/* 28 */     return (IWSBudgetFacade)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("72FDE0E6"));
/*    */   }
/*    */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\WSBudgetFacadeFactory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */