/*    */ package com.kingdee.eas.custom.cbudget.util;
/*    */ 
/*    */ import com.kingdee.eas.common.EASBizException;
/*    */ import com.kingdee.util.NumericExceptionSubItem;
/*    */ 
/*    */ public class CustomException extends EASBizException {
/*    */   private static final long serialVersionUID = 3462783451113511011L;
/*    */   
/*    */   public CustomException(NumericExceptionSubItem info) {
/* 10 */     super(info, null, null);
/*    */   }
/*    */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\CustomException.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */