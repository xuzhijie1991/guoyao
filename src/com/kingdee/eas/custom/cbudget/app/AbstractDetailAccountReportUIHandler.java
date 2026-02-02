/*    */ package com.kingdee.eas.custom.cbudget.app;
/*    */ 
/*    */ import com.kingdee.bos.Context;
/*    */ import com.kingdee.eas.framework.app.CoreUIHandler;
/*    */ import com.kingdee.eas.framework.batchHandler.RequestContext;
/*    */ import com.kingdee.eas.framework.batchHandler.ResponseContext;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class AbstractDetailAccountReportUIHandler
/*    */   extends CoreUIHandler
/*    */ {
/*    */   public void handleActionSearch(RequestContext request, ResponseContext response, Context context) throws Exception {
/* 18 */     _handleActionSearch(request, response, context);
/*    */   }
/*    */   
/*    */   protected void _handleActionSearch(RequestContext request, ResponseContext response, Context context) throws Exception {}
/*    */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\app\AbstractDetailAccountReportUIHandler.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */