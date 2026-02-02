/*    */ package com.kingdee.eas.custom.cbudget.util;
/*    */ 
/*    */ import com.kingdee.bos.BOSException;
/*    */ import com.kingdee.bos.Context;
/*    */ import com.kingdee.eas.common.EASBizException;
/*    */ import com.kingdee.eas.util.app.DbUtil;
/*    */ import java.sql.Timestamp;
/*    */ import org.apache.log4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NewResultAppUtil
/*    */ {
/*    */   public static final String RES_SUCCESS = "1";
/*    */   public static final String RES_FAIL = "0";
/*    */   public static final String BOSID = "89898989";
/*    */   public static final String SYSTEM_OA = "OA";
/* 18 */   private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.cbudget.util.NewResultAppUtil");
/*    */ 
/*    */   
/*    */   public static void interfaceLog(Context ctx, String method, String param) throws BOSException, EASBizException {
/*    */     try {
/* 23 */       String sql = "insert into CT_CBG_LOG(FID, CFSYSTEM, CFMETHOD, CFPARAM, CFDATETIME) values(newbosid(?), ?, ?, ?, ?)";
/*    */       
/* 25 */       Object[] obj = { "89898989", "OA", method, param, new Timestamp(System.currentTimeMillis()) };
/* 26 */       DbUtil.execute(ctx, sql, obj);
/* 27 */     } catch (Exception e) {
/* 28 */       logger.error(e);
/* 29 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\NewResultAppUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */