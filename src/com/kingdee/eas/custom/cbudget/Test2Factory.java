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
/*    */ public class Test2Factory
/*    */ {
/*    */   public static ITest2 getRemoteInstance() throws BOSException {
/* 15 */     return (ITest2)BOSObjectFactory.createRemoteBOSObject(new BOSObjectType("0DE519B5"), ITest2.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ITest2 getRemoteInstanceWithObjectContext(Context objectCtx) throws BOSException {
/* 20 */     return (ITest2)BOSObjectFactory.createRemoteBOSObjectWithObjectContext(new BOSObjectType("0DE519B5"), ITest2.class, objectCtx);
/*    */   }
/*    */   
/*    */   public static ITest2 getLocalInstance(Context ctx) throws BOSException {
/* 24 */     return (ITest2)BOSObjectFactory.createBOSObject(ctx, new BOSObjectType("0DE519B5"));
/*    */   }
/*    */   
/*    */   public static ITest2 getLocalInstance(String sessionID) throws BOSException {
/* 28 */     return (ITest2)BOSObjectFactory.createBOSObject(sessionID, new BOSObjectType("0DE519B5"));
/*    */   }
/*    */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\Test2Factory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */