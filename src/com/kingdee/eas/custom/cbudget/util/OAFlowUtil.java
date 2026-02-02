/*    */ package com.kingdee.eas.custom.cbudget.util;
/*    */ 
/*    */ public class OAFlowUtil {
/*    */   public static String getFlowNameByType(String type) {
/*  5 */     if ("01".equals(type))
/*  6 */       return "出差申请单"; 
/*  7 */     if ("02".equals(type))
/*  8 */       return "差旅费用报销单"; 
/*  9 */     if ("03".equals(type))
/* 10 */       return "业务招待费报销单"; 
/* 11 */     if ("04".equals(type))
/* 12 */       return "市内交通费报销单"; 
/* 13 */     if ("05".equals(type))
/* 14 */       return "其他费用报销单"; 
/* 15 */     if ("06".equals(type))
/* 16 */       return "对公付款审批单"; 
/* 17 */     if ("07".equals(type)) {
/* 18 */       return "预付款核销单";
/*    */     }
/* 20 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\OAFlowUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */