/*   */ package com.kingdee.eas.custom.cbudget.util;
/*   */ 
/*   */ public class StringUtil {
/*   */   public static final boolean isEmpty4JSON(String s) {
/* 5 */     if (s == null) return true; 
/* 6 */     if (s.trim().length() == 0) return true; 
/* 7 */     if (s.equals("null")) return true; 
/* 8 */     if (s.equals("\"null\"")) return true; 
/* 9 */     return false;
/*   */   }
/*   */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\StringUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */