/*     */ package com.kingdee.eas.custom.cbudget.util;
/*     */ 
/*     */ import java.util.HashMap;
import java.util.Map;

import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.metadata.entity.EntityViewInfo;
/*     */ import com.kingdee.bos.metadata.entity.FilterInfo;
/*     */ import com.kingdee.bos.metadata.entity.FilterItemInfo;
/*     */ import com.kingdee.bos.metadata.entity.SelectorItemInfo;
/*     */ import com.kingdee.bos.metadata.query.util.CompareType;
/*     */ import com.kingdee.eas.base.permission.UserCollection;
/*     */ import com.kingdee.eas.base.permission.UserFactory;
/*     */ import com.kingdee.eas.base.permission.UserInfo;
/*     */ import com.kingdee.eas.basedata.assistant.CurrencyCollection;
/*     */ import com.kingdee.eas.basedata.assistant.CurrencyFactory;
/*     */ import com.kingdee.eas.basedata.assistant.CurrencyInfo;
/*     */ import com.kingdee.eas.basedata.assistant.SettlementTypeCollection;
/*     */ import com.kingdee.eas.basedata.assistant.SettlementTypeFactory;
/*     */ import com.kingdee.eas.basedata.assistant.SettlementTypeInfo;
/*     */ import com.kingdee.eas.basedata.master.cssp.CSSPGroupCollection;
/*     */ import com.kingdee.eas.basedata.master.cssp.CSSPGroupFactory;
/*     */ import com.kingdee.eas.basedata.master.cssp.CSSPGroupInfo;
/*     */ import com.kingdee.eas.basedata.master.cssp.CSSPGroupStandardCollection;
/*     */ import com.kingdee.eas.basedata.master.cssp.CSSPGroupStandardFactory;
/*     */ import com.kingdee.eas.basedata.master.cssp.CSSPGroupStandardInfo;
/*     */ import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
/*     */ import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
/*     */ import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
/*     */ import com.kingdee.eas.basedata.org.AdminOrgUnitCollection;
/*     */ import com.kingdee.eas.basedata.org.AdminOrgUnitFactory;
/*     */ import com.kingdee.eas.basedata.org.AdminOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
/*     */ import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
/*     */ import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.CostCenterOrgUnitCollection;
/*     */ import com.kingdee.eas.basedata.org.CostCenterOrgUnitFactory;
/*     */ import com.kingdee.eas.basedata.org.CostCenterOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.CtrlUnitCollection;
/*     */ import com.kingdee.eas.basedata.org.CtrlUnitFactory;
/*     */ import com.kingdee.eas.basedata.org.CtrlUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.FullOrgUnitCollection;
/*     */ import com.kingdee.eas.basedata.org.FullOrgUnitFactory;
/*     */ import com.kingdee.eas.basedata.org.FullOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.OrgUnitLayerTypeCollection;
/*     */ import com.kingdee.eas.basedata.org.OrgUnitLayerTypeFactory;
/*     */ import com.kingdee.eas.basedata.org.OrgUnitLayerTypeInfo;
/*     */ import com.kingdee.eas.basedata.org.PositionCollection;
/*     */ import com.kingdee.eas.basedata.org.PositionFactory;
/*     */ import com.kingdee.eas.basedata.org.PositionInfo;
/*     */ import com.kingdee.eas.basedata.person.PersonCollection;
/*     */ import com.kingdee.eas.basedata.person.PersonFactory;
/*     */ import com.kingdee.eas.basedata.person.PersonInfo;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.cp.bc.BizAccountBillCollection;
/*     */ import com.kingdee.eas.cp.bc.BizAccountBillFactory;
/*     */ import com.kingdee.eas.cp.bc.BizAccountBillInfo;
/*     */ import com.kingdee.eas.cp.bc.ExpenseTypeCollection;
/*     */ import com.kingdee.eas.cp.bc.ExpenseTypeFactory;
/*     */ import com.kingdee.eas.cp.bc.ExpenseTypeInfo;
/*     */ import com.kingdee.eas.cp.bc.OperationTypeCollection;
/*     */ import com.kingdee.eas.cp.bc.OperationTypeFactory;
/*     */ import com.kingdee.eas.cp.bc.OperationTypeInfo;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillCollection;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillFactory;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillInfo;
import com.kingdee.eas.custom.gl.oaextends.basedata.InvoiceTypeOAConfig;
import com.kingdee.eas.custom.gl.oaextends.basedata.InvoiceTypeOAConfigCollection;
import com.kingdee.eas.custom.gl.oaextends.basedata.InvoiceTypeOAConfigFactory;
/*     */ import com.kingdee.eas.hr.base.EmployeeTypeCollection;
/*     */ import com.kingdee.eas.hr.base.EmployeeTypeFactory;
/*     */ import com.kingdee.eas.hr.base.EmployeeTypeInfo;
/*     */ import com.kingdee.eas.hr.emp.PersonPositionCollection;
/*     */ import com.kingdee.eas.hr.emp.PersonPositionFactory;
import com.kingdee.util.NumericExceptionSubItem;
/*     */ 
/*     */ public class CommonUtil {
/*     */   public static CSSPGroupInfo getCSSPGroupInfoByNumberOnlyId(Context ctx, String number) throws BOSException, EASBizException {
/*     */     CSSPGroupCollection coll;
/*  75 */     EntityViewInfo viewInfo = new EntityViewInfo();
/*  76 */     viewInfo.setFilter(new FilterInfo());
/*  77 */     viewInfo.getFilter().getFilterItems().add(
/*  78 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/*  79 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/*  81 */     if (ctx != null) {
/*  82 */       coll = CSSPGroupFactory.getLocalInstance(ctx).getCSSPGroupCollection(viewInfo);
/*     */     } else {
/*  84 */       coll = CSSPGroupFactory.getRemoteInstance().getCSSPGroupCollection(viewInfo);
/*     */     } 
/*  86 */     if (coll.size() == 0) return null; 
/*  87 */     return coll.get(0);
/*     */   } public static CSSPGroupStandardInfo getCSSPGroupStandardInfoOnlyId(Context ctx) throws BOSException, EASBizException {
/*     */     CSSPGroupStandardCollection coll;
/*  90 */     EntityViewInfo viewInfo = new EntityViewInfo();
/*  91 */     viewInfo.setFilter(new FilterInfo());
/*  92 */     viewInfo.getFilter().getFilterItems().add(
/*  93 */         new FilterItemInfo("id", "00000000-0000-0000-0000-000000000001BC122A7F", CompareType.EQUALS));
/*  94 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/*  96 */     if (ctx != null) {
/*  97 */       coll = CSSPGroupStandardFactory.getLocalInstance(ctx).getCSSPGroupStandardCollection(viewInfo);
/*     */     } else {
/*  99 */       coll = CSSPGroupStandardFactory.getRemoteInstance().getCSSPGroupStandardCollection(viewInfo);
/*     */     } 
/* 101 */     if (coll.size() == 0) return null; 
/* 102 */     return coll.get(0);
/*     */   }
/*     */   public static CtrlUnitInfo getRootCtrlUnitOnlyId(Context ctx) throws BOSException, EASBizException {
/*     */     CtrlUnitCollection coll;
/* 106 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 107 */     viewInfo.setFilter(new FilterInfo());
/* 108 */     viewInfo.getFilter().getFilterItems().add(
/* 109 */         new FilterItemInfo("id", "00000000-0000-0000-0000-000000000000CCE7AED4", CompareType.EQUALS));
/* 110 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 112 */     if (ctx != null) {
/* 113 */       coll = CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection(viewInfo);
/*     */     } else {
/* 115 */       coll = CtrlUnitFactory.getRemoteInstance().getCtrlUnitCollection(viewInfo);
/*     */     } 
/* 117 */     if (coll.size() == 0) return null; 
/* 118 */     return coll.get(0);
/*     */   } public static CompanyOrgUnitInfo getRootCompanyOrgUnitInfoOnlyId(Context ctx) throws BOSException, EASBizException {
/*     */     CompanyOrgUnitCollection coll;
/* 121 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 122 */     viewInfo.setFilter(new FilterInfo());
/* 123 */     viewInfo.getFilter().getFilterItems().add(
/* 124 */         new FilterItemInfo("id", "00000000-0000-0000-0000-000000000000CCE7AED4", CompareType.EQUALS));
/* 125 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 127 */     if (ctx != null) {
/* 128 */       coll = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection(viewInfo);
/*     */     } else {
/* 130 */       coll = CompanyOrgUnitFactory.getRemoteInstance().getCompanyOrgUnitCollection(viewInfo);
/*     */     } 
/* 132 */     if (coll.size() == 0) return null; 
/* 133 */     return coll.get(0);
/*     */   } public static CtrlUnitCollection getCtrlUnitCollectionOnlyId(Context ctx) throws BOSException, EASBizException {
/*     */     CtrlUnitCollection coll;
/* 136 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 137 */     viewInfo.setFilter(new FilterInfo());
/* 138 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 140 */     if (ctx != null) {
/* 141 */       coll = CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection(viewInfo);
/*     */     } else {
/* 143 */       coll = CtrlUnitFactory.getRemoteInstance().getCtrlUnitCollection(viewInfo);
/*     */     } 
/* 145 */     return coll;
/*     */   }
/*     */   public static UserInfo getUserInfoByUserName(Context ctx, String username) throws BOSException, EASBizException {
/*     */     UserCollection coll;
/* 149 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 150 */     viewInfo.setFilter(new FilterInfo());
/* 151 */     viewInfo.getFilter().getFilterItems().add(
/* 152 */         new FilterItemInfo("number", username, CompareType.EQUALS));
/* 153 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 155 */     if (ctx != null) {
/* 156 */       coll = UserFactory.getLocalInstance(ctx).getUserCollection(viewInfo);
/*     */     } else {
/* 158 */       coll = UserFactory.getRemoteInstance().getUserCollection(viewInfo);
/*     */     } 
/* 160 */     if (coll.size() == 0) return null; 
/* 161 */     return coll.get(0);
/*     */   } public static SupplierInfo getSupplierInfoByNumberOnlyId(Context ctx, String number) throws BOSException, EASBizException {
/*     */     SupplierCollection coll;
/* 164 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 165 */     viewInfo.setFilter(new FilterInfo());
/* 166 */     viewInfo.getFilter().getFilterItems().add(
/* 167 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 168 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 170 */     if (ctx != null) {
/* 171 */       coll = SupplierFactory.getLocalInstance(ctx).getSupplierCollection(viewInfo);
/*     */     } else {
/* 173 */       coll = SupplierFactory.getRemoteInstance().getSupplierCollection(viewInfo);
/*     */     } 
/* 175 */     if (coll.size() == 0) return null; 
/* 176 */     return coll.get(0);
/*     */   } public static SupplierInfo getSupplierInfoByNameOnlyId(Context ctx, String name) throws BOSException, EASBizException {
/*     */     SupplierCollection coll;
/* 179 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 180 */     viewInfo.setFilter(new FilterInfo());
/* 181 */     viewInfo.getFilter().getFilterItems().add(
/* 182 */         new FilterItemInfo("name", name, CompareType.EQUALS));
/* 183 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 185 */     if (ctx != null) {
/* 186 */       coll = SupplierFactory.getLocalInstance(ctx).getSupplierCollection(viewInfo);
/*     */     } else {
/* 188 */       coll = SupplierFactory.getRemoteInstance().getSupplierCollection(viewInfo);
/*     */     } 
/* 190 */     if (coll.size() == 0) return null; 
/* 191 */     return coll.get(0);
/*     */   }
/*     */   public static PositionInfo getPositionInfoByPersonId(Context ctx, String personId) throws BOSException, EASBizException {
/*     */     PersonPositionCollection coll;
/* 195 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 196 */     viewInfo.setFilter(new FilterInfo());
/* 197 */     viewInfo.getFilter().getFilterItems().add(
/* 198 */         new FilterItemInfo("person.id", personId, CompareType.EQUALS));
/* 199 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 200 */     viewInfo.getSelector().add(new SelectorItemInfo("primaryPosition.*"));
/*     */     
/* 202 */     if (ctx != null) {
/* 203 */       coll = PersonPositionFactory.getLocalInstance(ctx).getPersonPositionCollection(viewInfo);
/*     */     } else {
/* 205 */       coll = PersonPositionFactory.getRemoteInstance().getPersonPositionCollection(viewInfo);
/*     */     } 
/* 207 */     if (coll.size() == 0) return null; 
/* 208 */     return coll.get(0).getPrimaryPosition();
/*     */   }
/*     */   public static PositionInfo getPositionInfoByName(Context ctx, String name, AdminOrgUnitInfo orgUnit) throws BOSException, EASBizException {
/*     */     PositionCollection coll;
/* 212 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 213 */     viewInfo.setFilter(new FilterInfo());
/* 214 */     viewInfo.getFilter().getFilterItems().add(
/* 215 */         new FilterItemInfo("name", name, CompareType.EQUALS));
/* 216 */     viewInfo.getFilter().getFilterItems().add(
/* 217 */         new FilterItemInfo("adminOrgUnit.id", orgUnit.getId().toString(), CompareType.EQUALS));
/* 218 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 220 */     if (ctx != null) {
/* 221 */       coll = PositionFactory.getLocalInstance(ctx).getPositionCollection(viewInfo);
/*     */     } else {
/* 223 */       coll = PositionFactory.getRemoteInstance().getPositionCollection(viewInfo);
/*     */     } 
/* 225 */     if (coll.size() == 0) return null; 
/* 226 */     return coll.get(0);
/*     */   } public static PositionInfo getPositionInfoByNumberOnlyId(Context ctx, String number) throws BOSException, EASBizException {
/*     */     PositionCollection coll;
/* 229 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 230 */     viewInfo.setFilter(new FilterInfo());
/* 231 */     viewInfo.getFilter().getFilterItems().add(
/* 232 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 233 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 235 */     if (ctx != null) {
/* 236 */       coll = PositionFactory.getLocalInstance(ctx).getPositionCollection(viewInfo);
/*     */     } else {
/* 238 */       coll = PositionFactory.getRemoteInstance().getPositionCollection(viewInfo);
/*     */     } 
/* 240 */     if (coll.size() == 0) return null; 
/* 241 */     return coll.get(0);
/*     */   } public static EmployeeTypeInfo getDefaultEmployeeType(Context ctx) throws BOSException, EASBizException {
/*     */     EmployeeTypeCollection coll;
/* 244 */     String empType = ParamUtil.getSystemParameterValue(ctx, "CBG_DEFAULT_EMP_TYPE");
/* 245 */     if (empType == null) {
/* 246 */       throw new EASBizException(new NumericExceptionSubItem(
/* 247 */             "800", "CBG_DEFAULT_EMP_TYPE没有配置，请联系管理员"));
/*     */     }
/* 249 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 250 */     viewInfo.setFilter(new FilterInfo());
/* 251 */     viewInfo.getFilter().getFilterItems().add(new FilterItemInfo("number", empType, CompareType.EQUALS));
/* 252 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 254 */     if (ctx != null) {
/* 255 */       coll = EmployeeTypeFactory.getLocalInstance(ctx).getEmployeeTypeCollection(viewInfo);
/*     */     } else {
/* 257 */       coll = EmployeeTypeFactory.getRemoteInstance().getEmployeeTypeCollection(viewInfo);
/*     */     } 
/* 259 */     if (coll.size() == 0) return null; 
/* 260 */     return coll.get(0);
/*     */   }
/*     */   public static PersonInfo getPersonInfoByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     PersonCollection coll;
/* 264 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 265 */     viewInfo.setFilter(new FilterInfo());
/* 266 */     viewInfo.getFilter().getFilterItems().add(
/* 267 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 268 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 270 */     if (ctx != null) {
/* 271 */       coll = PersonFactory.getLocalInstance(ctx).getPersonCollection(viewInfo);
/*     */     } else {
/* 273 */       coll = PersonFactory.getRemoteInstance().getPersonCollection(viewInfo);
/*     */     } 
/* 275 */     if (coll.size() == 0) return null; 
/* 276 */     return coll.get(0);
/*     */   } public static PersonInfo getPersonInfoByNumberOnlyId(Context ctx, String number) throws BOSException, EASBizException {
/*     */     PersonCollection coll;
/* 279 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 280 */     viewInfo.setFilter(new FilterInfo());
/* 281 */     viewInfo.getFilter().getFilterItems().add(
/* 282 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 283 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 285 */     if (ctx != null) {
/* 286 */       coll = PersonFactory.getLocalInstance(ctx).getPersonCollection(viewInfo);
/*     */     } else {
/* 288 */       coll = PersonFactory.getRemoteInstance().getPersonCollection(viewInfo);
/*     */     } 
/* 290 */     if (coll.size() == 0) return null; 
/* 291 */     return coll.get(0);
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean hasOtherExpenseBillByOaBillIdWithChecking(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     OtherExpenseBillCollection coll;
/* 329 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 330 */     viewInfo.setFilter(new FilterInfo());
/* 331 */     viewInfo.getFilter().getFilterItems().add(
/* 332 */         new FilterItemInfo("oaBillId", oaBillId, CompareType.EQUALS));
/* 333 */     viewInfo.getFilter().getFilterItems().add(
/* 334 */         new FilterItemInfo("state", Integer.valueOf(30), CompareType.EQUALS));
/* 335 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 337 */     if (ctx != null) {
/* 338 */       coll = OtherExpenseBillFactory.getLocalInstance(ctx).getOtherExpenseBillCollection(viewInfo);
/*     */     } else {
/* 340 */       coll = OtherExpenseBillFactory.getRemoteInstance().getOtherExpenseBillCollection(viewInfo);
/*     */     } 
/* 342 */     if (coll.size() > 0) return true; 
/* 343 */     return false;
/*     */   } public static boolean hasOtherExpenseBillByOaBillIdWithChecked(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     OtherExpenseBillCollection coll;
/* 346 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 347 */     viewInfo.setFilter(new FilterInfo());
/* 348 */     viewInfo.getFilter().getFilterItems().add(
/* 349 */         new FilterItemInfo("oaBillId", oaBillId, CompareType.EQUALS));
/* 350 */     viewInfo.getFilter().getFilterItems().add(
/* 351 */         new FilterItemInfo("state", Integer.valueOf(60), CompareType.EQUALS));
/* 352 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 354 */     if (ctx != null) {
/* 355 */       coll = OtherExpenseBillFactory.getLocalInstance(ctx).getOtherExpenseBillCollection(viewInfo);
/*     */     } else {
/* 357 */       coll = OtherExpenseBillFactory.getRemoteInstance().getOtherExpenseBillCollection(viewInfo);
/*     */     } 
/* 359 */     if (coll.size() > 0) return true; 
/* 360 */     return false;
/*     */   }
/*     */   public static OtherExpenseBillInfo getCheckingOtherExpenseBillByOaBillId(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     OtherExpenseBillCollection coll;
/* 364 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 365 */     viewInfo.setFilter(new FilterInfo());
/* 366 */     viewInfo.getFilter().getFilterItems().add(
/* 367 */         new FilterItemInfo("oaBillId", oaBillId, CompareType.EQUALS));
/* 368 */     viewInfo.getFilter().getFilterItems().add(
/* 369 */         new FilterItemInfo("state", Integer.valueOf(30), CompareType.EQUALS));
/* 370 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 371 */     viewInfo.getSelector().add(new SelectorItemInfo("state.*"));
/* 372 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.*"));
/* 373 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.expenseType.*"));
/*     */     
/* 375 */     if (ctx != null) {
/* 376 */       coll = OtherExpenseBillFactory.getLocalInstance(ctx).getOtherExpenseBillCollection(viewInfo);
/*     */     } else {
/* 378 */       coll = OtherExpenseBillFactory.getRemoteInstance().getOtherExpenseBillCollection(viewInfo);
/*     */     } 
/* 380 */     if (coll.size() == 0) return null; 
/* 381 */     return coll.get(0);
/*     */   } public static OtherExpenseBillInfo getAuditedOtherExpenseBillByOaBillId(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     OtherExpenseBillCollection coll;
/* 384 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 385 */     viewInfo.setFilter(new FilterInfo());
/* 386 */     viewInfo.getFilter().getFilterItems().add(
/* 387 */         new FilterItemInfo("oaBillId", oaBillId, CompareType.EQUALS));
/* 388 */     viewInfo.getFilter().getFilterItems().add(
/* 389 */         new FilterItemInfo("state", Integer.valueOf(60), CompareType.EQUALS));
/* 390 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 391 */     viewInfo.getSelector().add(new SelectorItemInfo("state.*"));
/* 392 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.*"));
/* 393 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.expenseType.*"));
/*     */     
/* 395 */     if (ctx != null) {
/* 396 */       coll = OtherExpenseBillFactory.getLocalInstance(ctx).getOtherExpenseBillCollection(viewInfo);
/*     */     } else {
/* 398 */       coll = OtherExpenseBillFactory.getRemoteInstance().getOtherExpenseBillCollection(viewInfo);
/*     */     } 
/* 400 */     if (coll.size() == 0) return null; 
/* 401 */     return coll.get(0);
/*     */   }
/*     */   public static boolean hasBizAccountBillByOaBillId(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     BizAccountBillCollection coll;
/* 405 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 406 */     viewInfo.setFilter(new FilterInfo());
/* 407 */     viewInfo.getFilter().getFilterItems().add(
/* 408 */         new FilterItemInfo("oaBillId", oaBillId, CompareType.EQUALS));
/* 409 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 411 */     if (ctx != null) {
/* 412 */       coll = BizAccountBillFactory.getLocalInstance(ctx).getBizAccountBillCollection(viewInfo);
/*     */     } else {
/* 414 */       coll = BizAccountBillFactory.getRemoteInstance().getBizAccountBillCollection(viewInfo);
/*     */     } 
/* 416 */     if (coll.size() > 0) return true; 
/* 417 */     return false;
/*     */   }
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
/*     */   public static OtherExpenseBillInfo getOtherExpenseBillByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     OtherExpenseBillCollection coll;
/* 441 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 442 */     viewInfo.setFilter(new FilterInfo());
/* 443 */     viewInfo.getFilter().getFilterItems().add(
/* 444 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 445 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 446 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.*"));
/* 447 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.expenseType.*"));
/*     */     
/* 449 */     if (ctx != null) {
/* 450 */       coll = OtherExpenseBillFactory.getLocalInstance(ctx).getOtherExpenseBillCollection(viewInfo);
/*     */     } else {
/* 452 */       coll = OtherExpenseBillFactory.getRemoteInstance().getOtherExpenseBillCollection(viewInfo);
/*     */     } 
/* 454 */     if (coll.size() == 0) return null; 
/* 455 */     return coll.get(0);
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BizAccountBillInfo getAuditBizAccountBillByOaBillId2(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     BizAccountBillCollection coll;
/* 478 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 479 */     viewInfo.setFilter(new FilterInfo());
/* 480 */     viewInfo.getFilter().getFilterItems().add(
/* 481 */         new FilterItemInfo("oaBillId", oaBillId, CompareType.EQUALS));
/* 482 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 483 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.*"));
/* 484 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.expenseType.*"));
/*     */     
/* 486 */     if (ctx != null) {
/* 487 */       coll = BizAccountBillFactory.getLocalInstance(ctx).getBizAccountBillCollection(viewInfo);
/*     */     } else {
/* 489 */       coll = BizAccountBillFactory.getRemoteInstance().getBizAccountBillCollection(viewInfo);
/*     */     } 
/* 491 */     if (coll.size() == 0) return null; 
/* 492 */     return coll.get(0);
/*     */   } public static BizAccountBillInfo getAuditPrepayBizAccountBillByOaBillId(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*     */     BizAccountBillCollection coll;
/* 495 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 496 */     viewInfo.setFilter(new FilterInfo());
/* 497 */     viewInfo.getFilter().getFilterItems().add(
/* 498 */         new FilterItemInfo("oaBillId", oaBillId, CompareType.EQUALS));
/* 499 */     viewInfo.getFilter().getFilterItems().add(
/* 500 */         new FilterItemInfo("isPrepay", Boolean.valueOf(true), CompareType.EQUALS));
/* 501 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 502 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.*"));
/* 503 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.expenseType.*"));
/*     */     
/* 505 */     if (ctx != null) {
/* 506 */       coll = BizAccountBillFactory.getLocalInstance(ctx).getBizAccountBillCollection(viewInfo);
/*     */     } else {
/* 508 */       coll = BizAccountBillFactory.getRemoteInstance().getBizAccountBillCollection(viewInfo);
/*     */     } 
/* 510 */     if (coll.size() == 0) return null; 
/* 511 */     return coll.get(0);
/*     */   }
/*     */   public static BizAccountBillInfo getBizAccountBillByID(Context ctx, String id) throws BOSException, EASBizException {
/*     */     BizAccountBillCollection coll;
/* 515 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 516 */     viewInfo.setFilter(new FilterInfo());
/* 517 */     viewInfo.getFilter().getFilterItems().add(
/* 518 */         new FilterItemInfo("id", id, CompareType.EQUALS));
/* 519 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 520 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.*"));
/* 521 */     viewInfo.getSelector().add(new SelectorItemInfo("entries.expenseType.*"));
/*     */     
/* 523 */     if (ctx != null) {
/* 524 */       coll = BizAccountBillFactory.getLocalInstance(ctx).getBizAccountBillCollection(viewInfo);
/*     */     } else {
/* 526 */       coll = BizAccountBillFactory.getRemoteInstance().getBizAccountBillCollection(viewInfo);
/*     */     } 
/* 528 */     if (coll.size() == 0) return null; 
/* 529 */     return coll.get(0);
/*     */   }
/*     */   public static boolean hasOtherExpenseBillByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     OtherExpenseBillCollection coll;
/* 533 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 534 */     viewInfo.setFilter(new FilterInfo());
/* 535 */     viewInfo.getFilter().getFilterItems().add(
/* 536 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 537 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 539 */     if (ctx != null) {
/* 540 */       coll = OtherExpenseBillFactory.getLocalInstance(ctx).getOtherExpenseBillCollection(viewInfo);
/*     */     } else {
/* 542 */       coll = OtherExpenseBillFactory.getRemoteInstance().getOtherExpenseBillCollection(viewInfo);
/*     */     } 
/* 544 */     if (coll.size() > 0) return true; 
/* 545 */     return false;
/*     */   }
/*     */   public static boolean hasBizAccountBillByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     BizAccountBillCollection coll;
/* 549 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 550 */     viewInfo.setFilter(new FilterInfo());
/* 551 */     viewInfo.getFilter().getFilterItems().add(
/* 552 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 553 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 555 */     if (ctx != null) {
/* 556 */       coll = BizAccountBillFactory.getLocalInstance(ctx).getBizAccountBillCollection(viewInfo);
/*     */     } else {
/* 558 */       coll = BizAccountBillFactory.getRemoteInstance().getBizAccountBillCollection(viewInfo);
/*     */     } 
/* 560 */     if (coll.size() > 0) return true; 
/* 561 */     return false;
/*     */   }
/*     */   public static SettlementTypeInfo getSettlementTypeInfoByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     SettlementTypeCollection coll;
/* 565 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 566 */     viewInfo.setFilter(new FilterInfo());
/* 567 */     viewInfo.getFilter().getFilterItems().add(
/* 568 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 569 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 571 */     if (ctx != null) {
/* 572 */       coll = SettlementTypeFactory.getLocalInstance(ctx).getSettlementTypeCollection(viewInfo);
/*     */     } else {
/* 574 */       coll = SettlementTypeFactory.getRemoteInstance().getSettlementTypeCollection(viewInfo);
/*     */     } 
/* 576 */     if (coll.size() == 0) return null; 
/* 577 */     return coll.get(0);
/*     */   }
/*     */   public static AdminOrgUnitInfo getAdminOrgUnitInfoByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     AdminOrgUnitCollection coll;
/* 581 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 582 */     viewInfo.setFilter(new FilterInfo());
/* 583 */     viewInfo.getFilter().getFilterItems().add(
/* 584 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 585 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 587 */     if (ctx != null) {
/* 588 */       coll = AdminOrgUnitFactory.getLocalInstance(ctx).getAdminOrgUnitCollection(viewInfo);
/*     */     } else {
/* 590 */       coll = AdminOrgUnitFactory.getRemoteInstance().getAdminOrgUnitCollection(viewInfo);
/*     */     } 
/* 592 */     if (coll.size() == 0) return null; 
/* 593 */     return coll.get(0);
/*     */   }
/*     */   public static CompanyOrgUnitInfo getCompanyOrgUnitInfoByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     CompanyOrgUnitCollection coll;
/* 597 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 598 */     viewInfo.setFilter(new FilterInfo());
/* 599 */     viewInfo.getFilter().getFilterItems().add(
/* 600 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 601 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 603 */     if (ctx != null) {
/* 604 */       coll = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection(viewInfo);
/*     */     } else {
/* 606 */       coll = CompanyOrgUnitFactory.getRemoteInstance().getCompanyOrgUnitCollection(viewInfo);
/*     */     } 
/* 608 */     if (coll.size() == 0) return null; 
/* 609 */     return coll.get(0);
/*     */   }
/*     */   public static CostCenterOrgUnitInfo getCostCenterOrgUnitInfoByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     CostCenterOrgUnitCollection coll;
/* 613 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 614 */     viewInfo.setFilter(new FilterInfo());
/* 615 */     viewInfo.getFilter().getFilterItems().add(
/* 616 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 617 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 619 */     if (ctx != null) {
/* 620 */       coll = CostCenterOrgUnitFactory.getLocalInstance(ctx).getCostCenterOrgUnitCollection(viewInfo);
/*     */     } else {
/* 622 */       coll = CostCenterOrgUnitFactory.getRemoteInstance().getCostCenterOrgUnitCollection(viewInfo);
/*     */     } 
/* 624 */     if (coll.size() == 0) return null; 
/* 625 */     return coll.get(0);
/*     */   }
/*     */   public static ExpenseTypeInfo getExpenseTypeInfoByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     ExpenseTypeCollection coll;
/* 629 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 630 */     viewInfo.setFilter(new FilterInfo());
/* 631 */     viewInfo.getFilter().getFilterItems().add(
/* 632 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 633 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/* 634 */     viewInfo.getSelector().add(new SelectorItemInfo("operationType.*"));
/*     */     
/* 636 */     if (ctx != null) {
/* 637 */       coll = ExpenseTypeFactory.getLocalInstance(ctx).getExpenseTypeCollection(viewInfo);
/*     */     } else {
/* 639 */       coll = ExpenseTypeFactory.getRemoteInstance().getExpenseTypeCollection(viewInfo);
/*     */     } 
/* 641 */     if (coll.size() == 0) return null; 
/* 642 */     return coll.get(0);
/*     */   }
/*     */   public static CurrencyInfo getCurrencyInfoByNumber(Context ctx, String number) throws BOSException, EASBizException {
/*     */     CurrencyCollection coll;
/* 646 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 647 */     viewInfo.setFilter(new FilterInfo());
/* 648 */     viewInfo.getFilter().getFilterItems().add(
/* 649 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 650 */     viewInfo.getSelector().add(new SelectorItemInfo("*"));
/*     */     
/* 652 */     if (ctx != null) {
/* 653 */       coll = CurrencyFactory.getLocalInstance(ctx).getCurrencyCollection(viewInfo);
/*     */     } else {
/* 655 */       coll = CurrencyFactory.getRemoteInstance().getCurrencyCollection(viewInfo);
/*     */     } 
/* 657 */     if (coll.size() == 0) return null; 
/* 658 */     return coll.get(0);
/*     */   } public static AdminOrgUnitInfo getAdminOrgUnitInfoByNumberOnlyId(Context ctx, String number) throws BOSException, EASBizException {
/*     */     AdminOrgUnitCollection coll;
/* 661 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 662 */     viewInfo.setFilter(new FilterInfo());
/* 663 */     viewInfo.getFilter().getFilterItems().add(
/* 664 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 665 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 667 */     if (ctx != null) {
/* 668 */       coll = AdminOrgUnitFactory.getLocalInstance(ctx).getAdminOrgUnitCollection(viewInfo);
/*     */     } else {
/* 670 */       coll = AdminOrgUnitFactory.getRemoteInstance().getAdminOrgUnitCollection(viewInfo);
/*     */     } 
/* 672 */     if (coll.size() == 0) return null; 
/* 673 */     return coll.get(0);
/*     */   }
/*     */   public static FullOrgUnitInfo getFullOrgUnitInfoByNumberOnlyIdWithCU(Context ctx, String number) throws BOSException, EASBizException {
/*     */     FullOrgUnitCollection coll;
/* 677 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 678 */     viewInfo.setFilter(new FilterInfo());
/* 679 */     viewInfo.getFilter().getFilterItems().add(
/* 680 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 681 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/* 682 */     viewInfo.getSelector().add(new SelectorItemInfo("CU.id"));
/*     */     
/* 684 */     if (ctx != null) {
/* 685 */       coll = FullOrgUnitFactory.getLocalInstance(ctx).getFullOrgUnitCollection(viewInfo);
/*     */     } else {
/* 687 */       coll = FullOrgUnitFactory.getRemoteInstance().getFullOrgUnitCollection(viewInfo);
/*     */     } 
/* 689 */     if (coll.size() == 0) return null; 
/* 690 */     return coll.get(0);
/*     */   } public static OrgUnitLayerTypeInfo getOrgUnitLayerTypeInfoForDepartment(Context ctx) throws BOSException, EASBizException {
/*     */     OrgUnitLayerTypeCollection coll;
/* 693 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 694 */     viewInfo.setFilter(new FilterInfo());
/* 695 */     viewInfo.getFilter().getFilterItems().add(
/* 696 */         new FilterItemInfo("id", "00000000-0000-0000-0000-00000000000362824988", CompareType.EQUALS));
/* 697 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 699 */     if (ctx != null) {
/* 700 */       coll = OrgUnitLayerTypeFactory.getLocalInstance(ctx).getOrgUnitLayerTypeCollection(viewInfo);
/*     */     } else {
/* 702 */       coll = OrgUnitLayerTypeFactory.getRemoteInstance().getOrgUnitLayerTypeCollection(viewInfo);
/*     */     } 
/* 704 */     if (coll.size() == 0) return null; 
/* 705 */     return coll.get(0);
/*     */   }
/*     */   public static OperationTypeInfo getOperationTypeInfoByNumberOnlyId(Context ctx, String number) throws BOSException, EASBizException {
/*     */     OperationTypeCollection coll;
/* 709 */     EntityViewInfo viewInfo = new EntityViewInfo();
/* 710 */     viewInfo.setFilter(new FilterInfo());
/* 711 */     viewInfo.getFilter().getFilterItems().add(
/* 712 */         new FilterItemInfo("number", number, CompareType.EQUALS));
/* 713 */     viewInfo.getSelector().add(new SelectorItemInfo("id"));
/*     */     
/* 715 */     if (ctx != null) {
/* 716 */       coll = OperationTypeFactory.getLocalInstance(ctx).getOperationTypeCollection(viewInfo);
/*     */     } else {
/* 718 */       coll = OperationTypeFactory.getRemoteInstance().getOperationTypeCollection(viewInfo);
/*     */     } 
/* 720 */     if (coll.size() == 0) return null; 
/* 721 */     return coll.get(0);
/*     */   }
/*     */
public static Map<String, String> getInvoiceTypeMap(Context ctx) throws BOSException {
	Map<String, String> invocieTypeMap = new HashMap<String, String>();
	InvoiceTypeOAConfigCollection col;
	EntityViewInfo evi = new EntityViewInfo();
	FilterInfo filter = new FilterInfo();
	filter.getFilterItems().add(new FilterItemInfo("disable", Boolean.valueOf(false), CompareType.EQUALS));
	evi.setFilter(filter);
	evi.getSelector().add(new SelectorItemInfo("id"));
	evi.getSelector().add(new SelectorItemInfo("number"));
	if (ctx != null) {
		col = InvoiceTypeOAConfigFactory.getLocalInstance(ctx).getInvoiceTypeOAConfigCollection(evi);
	} else {
		col = InvoiceTypeOAConfigFactory.getRemoteInstance().getInvoiceTypeOAConfigCollection(evi);
	}
	if (col.size() != 0) {
		for (int i = 0; i < col.size(); i++) {
			invocieTypeMap.put(col.get(i).getNumber(), col.get(i).getId().toString());
		}
	} 
	return invocieTypeMap;
} }

