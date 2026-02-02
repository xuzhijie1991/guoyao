/*    */ package com.kingdee.eas.custom.cbudget.util;
/*    */ 
/*    */ import com.kingdee.bos.BOSException;
/*    */ import com.kingdee.bos.Context;
/*    */ import com.kingdee.bos.metadata.entity.EntityViewInfo;
/*    */ import com.kingdee.bos.metadata.entity.FilterInfo;
/*    */ import com.kingdee.bos.metadata.entity.FilterItemInfo;
/*    */ import com.kingdee.bos.metadata.entity.SelectorItemInfo;
/*    */ import com.kingdee.bos.metadata.query.util.CompareType;
/*    */ import com.kingdee.eas.base.param.ParamCollection;
/*    */ import com.kingdee.eas.base.param.ParamFactory;
/*    */ import com.kingdee.eas.base.param.ParamInfo;
/*    */ import com.kingdee.eas.base.param.ParamItemCollection;
/*    */ import com.kingdee.eas.base.param.ParamItemFactory;
/*    */ import com.kingdee.eas.common.EASBizException;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ParamUtil
/*    */ {
/*    */   public static final String CBG_DEFAULT_COLL_NAME = "CBG_DEFAULT_COLL_NAME";
/*    */   public static final String CBG_NUMBER_FOR_GET_BUDGET = "CBG_NUMBER_FOR_GET_BUDGET";
/*    */   public static final String CBG_DEFAULT_POS_NAME = "CBG_DEFAULT_POS_NAME";
/*    */   public static final String CBG_DEFAULT_EMP_TYPE = "CBG_DEFAULT_EMP_TYPE";
/*    */   public static final String CBG_DEFAULT_SUPPLIER_TYPE = "CBG_DEFAULT_SUPPLIER_TYPE";
/*    */   public static final String CBG_CTRIP_EXPTYPE = "CBG_CTRIP_EXPTYPE";
/*    */   
/*    */   public static boolean getSystemParameterBooleanValue(Context ctx, String key) {
/*    */     try {
/* 30 */       String parameterValue = getSystemParameterValue(ctx, key);
/* 31 */       if ("Y".equals(parameterValue)) return true; 
/* 32 */       return false;
/* 33 */     } catch (Exception e) {
/* 34 */       return false;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static String getSystemParameterValue(Context ctx, String key) throws EASBizException, BOSException {
/* 41 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 42 */     viewInfo.setFilter(new FilterInfo());
/* 43 */     viewInfo.getFilter().getFilterItems().add(
/* 44 */         new FilterItemInfo("number", key, CompareType.EQUALS));
/* 45 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 46 */     ParamCollection paramCollection = null;
/* 47 */     if (ctx != null) {
/* 48 */       paramCollection = ParamFactory.getLocalInstance(ctx).getParamCollection(viewInfo);
/*    */     } else {
/* 50 */       paramCollection = ParamFactory.getRemoteInstance().getParamCollection(viewInfo);
/*    */     } 
/* 52 */     if (paramCollection.size() == 0) {
/* 53 */       return null;
/*    */     }
/* 55 */     ParamInfo paramInfo = paramCollection.get(0);
/*    */     
/* 57 */     EntityViewInfo itemViewInfo = new EntityViewInfo();
/* 58 */     itemViewInfo.setFilter(new FilterInfo());
/* 59 */     itemViewInfo.getFilter().getFilterItems().add(
/* 60 */         new FilterItemInfo("keyid", paramInfo.getId().toString(), CompareType.EQUALS));
/* 61 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 62 */     ParamItemCollection paramItemInfoCollection = null;
/* 63 */     if (ctx != null) {
/* 64 */       paramItemInfoCollection = ParamItemFactory.getLocalInstance(ctx).getParamItemCollection(itemViewInfo);
/*    */     } else {
/* 66 */       paramItemInfoCollection = ParamItemFactory.getRemoteInstance().getParamItemCollection(itemViewInfo);
/*    */     } 
/*    */     
/* 69 */     String itemValue = null;
/* 70 */     if (paramItemInfoCollection.size() > 0) {
/* 71 */       itemValue = paramItemInfoCollection.get(0).getValue();
/*    */     } else {
/* 73 */       itemValue = paramInfo.getDefaultValue();
/*    */     } 
/* 75 */     return itemValue;
/*    */   }
/*    */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\ParamUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */