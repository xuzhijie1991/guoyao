/*     */ package com.kingdee.eas.custom.cbudget.util;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.util.BOSUuid;
/*     */ import com.kingdee.eas.basedata.assistant.CurrencyInfo;
/*     */ import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.CostCenterOrgUnitInfo;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.cp.bc.ExpenseTypeInfo;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillEntryInfo;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillFactory;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillInfo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.GetBudgetBo;
/*     */ import com.kingdee.eas.framework.CoreBaseInfo;
/*     */ import com.kingdee.eas.ma.nbudget.BgControlCaller;
/*     */ import com.kingdee.eas.ma.nbudget.face.IBalance;
/*     */ import com.kingdee.eas.ma.nbudget.face.IBudgetBalance;
/*     */ import com.kingdee.util.NumericExceptionSubItem;
/*     */ import java.util.List;
/*     */ import org.apache.log4j.Logger;
/*     */ 
/*     */ public class NewBgAppUtil
/*     */   extends BgControlCaller {
/*  26 */   private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.cbudget.util.NewBgAppUtil");
/*     */   
/*     */   private static NewBgAppUtil instance;
/*     */   
/*     */   public static NewBgAppUtil getInstance() {
/*  31 */     if (instance == null) instance = new NewBgAppUtil(); 
/*  32 */     return instance;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String[] getBalance(Context ctx, GetBudgetBo getBudgetBo) throws EASBizException, BOSException {
/*  37 */     IObjectPK pk = inquiryUpdate(ctx, getBudgetBo);
/*     */     
/*  39 */     IBudgetBalance service = getInstance().queryBalance(ctx, BOSUuid.read(pk.getKeyValue("id").toString()));
/*  40 */     List<IBalance> data = service.getBalance();
/*  41 */     if (data.size() != 1) {
/*  42 */       throw new CustomException(new NumericExceptionSubItem(
/*  43 */             "800", "无法查询到预算"));
/*     */     }
/*  45 */     IBalance bal = data.get(0);
/*  46 */     String budgetAmount = (bal.getBudget() == null) ? "" : bal.getBudget().toString();
/*  47 */     String acctAmount = (bal.getActual() == null) ? "" : bal.getActual().toString();
/*  48 */     String balAmount = (bal.getBalance() == null) ? "" : bal.getBalance().toString();
/*  49 */     return new String[] { "1", "", budgetAmount, acctAmount, balAmount };
/*     */   }
/*     */ 
/*     */   
/*     */   private static IObjectPK inquiryUpdate(Context ctx, GetBudgetBo getBudgetBo) throws BOSException, EASBizException {
/*  54 */     String defaultNumber = ParamUtil.getSystemParameterValue(ctx, "CBG_NUMBER_FOR_GET_BUDGET");
/*  55 */     if (defaultNumber == null) {
/*  56 */       throw new CustomException(new NumericExceptionSubItem(
/*  57 */             "800", "查询预算所使用的默认单据号没有配置，请联系管理员"));
/*     */     }
/*  59 */     OtherExpenseBillInfo info = CommonUtil.getOtherExpenseBillByNumber(ctx, defaultNumber);
/*  60 */     if (info == null) {
/*  61 */       throw new CustomException(new NumericExceptionSubItem(
/*  62 */             "800", "找不到查询预算所使用的默认单据，请联系管理员"));
/*     */     }
/*     */     
/*  65 */     CostCenterOrgUnitInfo costedDept = CommonUtil.getCostCenterOrgUnitInfoByNumber(ctx, getBudgetBo.getCostedDept());
/*  66 */     if (costedDept == null) {
/*  67 */       throw new CustomException(new NumericExceptionSubItem(
/*  68 */             "800", "系统中找不到costedDept对应的费用支付部门"));
/*     */     }
/*  70 */     info.setCostedDept(costedDept);
/*     */     
/*  72 */     CompanyOrgUnitInfo company = CommonUtil.getCompanyOrgUnitInfoByNumber(ctx, getBudgetBo.getCompany());
/*  73 */     if (company == null) {
/*  74 */       throw new CustomException(new NumericExceptionSubItem(
/*  75 */             "800", "系统中找不到company对应的费用支付公司"));
/*     */     }
/*  77 */     info.setCompany(company);
/*     */     
/*  79 */     if (getBudgetBo.getBizDate() == null) {
/*  80 */       throw new CustomException(new NumericExceptionSubItem(
/*  81 */             "800", "BizDate不能为空"));
/*     */     }
/*  83 */     info.setBizDate(getBudgetBo.getBizDate());
/*  84 */     info.setBizReqDate(getBudgetBo.getBizDate());
/*     */     
/*  86 */     CurrencyInfo currencyInfo = CommonUtil.getCurrencyInfoByNumber(ctx, "BB01");
/*  87 */     info.setCurrencyType(currencyInfo);
/*     */     
/*  89 */     if (info.getEntries().size() != 1) {
/*  90 */       throw new CustomException(new NumericExceptionSubItem(
/*  91 */             "800", "查询预算所使用的默认单据明细不是1条，请联系管理员"));
/*     */     }
/*     */     
/*  94 */     OtherExpenseBillEntryInfo entry = info.getEntries().get(0);
/*     */     
/*  96 */     ExpenseTypeInfo expenseTypeInfo = CommonUtil.getExpenseTypeInfoByNumber(ctx, getBudgetBo.getExpenseType());
/*  97 */     if (expenseTypeInfo == null) {
/*  98 */       throw new CustomException(new NumericExceptionSubItem(
/*  99 */             "800", "系统中找不到expenseType对应的费用类型"));
/*     */     }
/* 101 */     entry.setExpenseType(expenseTypeInfo);
/*     */     
/* 103 */     return OtherExpenseBillFactory.getLocalInstance(ctx).submit((CoreBaseInfo)info);
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\NewBgAppUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */