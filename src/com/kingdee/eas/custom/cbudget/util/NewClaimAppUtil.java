/*     */ package com.kingdee.eas.custom.cbudget.util;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.dao.IObjectValue;
/*     */ import com.kingdee.bos.util.BOSUuid;
/*     */ import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
/*     */ import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.base.permission.UserFactory;
/*     */ import com.kingdee.eas.base.permission.UserInfo;
/*     */ import com.kingdee.eas.basedata.assistant.CurrencyInfo;
/*     */ import com.kingdee.eas.basedata.assistant.SettlementTypeInfo;
/*     */ import com.kingdee.eas.basedata.master.cssp.CSSPGroupInfo;
/*     */ import com.kingdee.eas.basedata.master.cssp.CSSPGroupStandardInfo;
/*     */ import com.kingdee.eas.basedata.master.cssp.SupplierCompanyInfoFactory;
/*     */ import com.kingdee.eas.basedata.master.cssp.SupplierCompanyInfoInfo;
/*     */ import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
/*     */ import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
/*     */ import com.kingdee.eas.basedata.master.cssp.UsedStatusEnum;
/*     */ import com.kingdee.eas.basedata.org.AdminOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.CostCenterOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.CtrlUnitCollection;
/*     */ import com.kingdee.eas.basedata.org.CtrlUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.OrgSwitchFacadeFactory;
/*     */ import com.kingdee.eas.basedata.org.OrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.PositionInfo;
/*     */ import com.kingdee.eas.basedata.person.PersonInfo;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.cp.bc.AmountControlTypeEnum;
/*     */ import com.kingdee.eas.cp.bc.BizAccountBillAccountEntryInfo;
/*     */ import com.kingdee.eas.cp.bc.BizAccountBillEntryInfo;
/*     */ import com.kingdee.eas.cp.bc.BizAccountBillFactory;
/*     */ import com.kingdee.eas.cp.bc.BizAccountBillInfo;
/*     */ import com.kingdee.eas.cp.bc.ExpenseTypeInfo;
/*     */ import com.kingdee.eas.cp.bc.ImageStateEnum;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillInfo;
/*     */ import com.kingdee.eas.cp.bc.PriorEnum;
/*     */ import com.kingdee.eas.cp.bc.StateEnum;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGClaimBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGClaimEntryBo;
/*     */ import com.kingdee.eas.framework.CoreBaseInfo;
/*     */ import com.kingdee.eas.framework.EffectedStatusEnum;
/*     */ import com.kingdee.eas.util.app.ContextUtil;
/*     */ import com.kingdee.eas.util.app.DbUtil;
/*     */ import com.kingdee.util.NumericExceptionSubItem;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
import java.util.HashMap;
/*     */ import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NewClaimAppUtil
/*     */ {
/*  58 */   private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.cbudget.util.NewClaimAppUtil");
/*     */ 
/*     */   
/*     */   public static String[] claimAdd(Context ctx, BGClaimBo claimBo) throws BOSException, EASBizException {
/*  62 */     String id = innerClaimAdd(ctx, claimBo);
/*  63 */     return new String[] { "1", "", id };
/*     */   }
/*     */   
/*     */   private static String innerClaimAdd(Context ctx, BGClaimBo claimBo) throws BOSException, EASBizException {
/*  67 */     Timestamp currentTime = new Timestamp(System.currentTimeMillis());
/*  68 */     Date currentDate = new Date();
/*  69 */     UserInfo userInfo = CommonUtil.getUserInfoByUserName(ctx, ctx.getUserName());
/*  70 */     CurrencyInfo currencyInfo = CommonUtil.getCurrencyInfoByNumber(ctx, "BB01");
/*     */     
/*  72 */     String defaultCollName = ParamUtil.getSystemParameterValue(ctx, "CBG_DEFAULT_COLL_NAME");
/*     */     
/*  74 */     BizAccountBillInfo info = new BizAccountBillInfo();
/*  75 */     info.setCreator(userInfo);
/*  76 */     info.setCreateTime(currentTime);
/*  77 */     info.setLastUpdateUser(userInfo);
/*  78 */     info.setLastUpdateTime(currentTime);
/*  79 */     info.setBiller(userInfo);
/*  80 */     info.setBillDate(currentDate);
/*  81 */     info.setAuditor(userInfo);
/*  82 */     info.setAuditDate(currentDate);
/*  83 */     info.setCurrencyType(currencyInfo);
/*  84 */     info.setApplierUser(userInfo);
/*  85 */     info.setState(StateEnum.CHECKED);
/*  86 */     info.setAmountControlType(AmountControlTypeEnum.oneTOmore);
/*  87 */     info.setIsRefPaperPark(ImageStateEnum.NO_IMAGE);
/*     */     
/*  89 */     String oaFlowName = OAFlowUtil.getFlowNameByType(claimBo.getOaBillType());
/*  90 */     if (oaFlowName == null) {
/*  91 */       throw new CustomException(new NumericExceptionSubItem(
/*  92 */             "800", "错误的OaBillType"));
/*     */     }
/*     */     
/*  95 */     if (StringUtil.isEmpty4JSON(claimBo.getOaBillName())) {
/*  96 */       throw new CustomException(new NumericExceptionSubItem(
/*  97 */             "800", "OaBillName不能为空"));
/*     */     }
/*  99 */     info.setName(claimBo.getOaBillName());
/*     */     
/* 101 */     if (StringUtil.isEmpty4JSON(claimBo.getOaBillId())) {
/* 102 */       throw new CustomException(new NumericExceptionSubItem(
/* 103 */             "800", "OaBillId不能为空"));
/*     */     }
/*     */     
/* 106 */     boolean hasBizAccountBillByOaBillId = CommonUtil.hasBizAccountBillByOaBillId(ctx, claimBo.getOaBillId());
/* 107 */     if (hasBizAccountBillByOaBillId) {
/* 108 */       throw new CustomException(new NumericExceptionSubItem(
/* 109 */             "800", "系统中已存在相同的OaBillId"));
/*     */     }
/*     */ 
/*     */     
/* 113 */     if (StringUtil.isEmpty4JSON(claimBo.getNumber())) {
/* 114 */       throw new CustomException(new NumericExceptionSubItem(
/* 115 */             "800", "Number不能为空"));
/*     */     }
/*     */     
/* 118 */     OtherExpenseBillInfo inquiryInfo = null;
/* 119 */     if ("02".equals(claimBo.getOaBillType())) {
/* 120 */       if (StringUtil.isEmpty4JSON(claimBo.getOaInquiryBillId()) || StringUtil.isEmpty4JSON(claimBo.getOaInquiryBillNumber())) {
/* 121 */         throw new CustomException(new NumericExceptionSubItem(
/* 122 */               "800", "差旅费用报销单oaInquiryBillId和oaInquiryBillNumber不能为空"));
/*     */       }
/* 124 */       inquiryInfo = CommonUtil.getAuditedOtherExpenseBillByOaBillId(ctx, claimBo.getOaInquiryBillId());
/* 125 */       if (inquiryInfo == null) {
/* 126 */         throw new CustomException(new NumericExceptionSubItem(
/* 127 */               "800", "系统中找不到oaInquiryBillId对应的审核状态的申请单"));
/*     */       }
/*     */       
/* 130 */       info.setSourceBillId(inquiryInfo.getId().toString());
/*     */     } 
/*     */     
/* 133 */     BizAccountBillInfo prepayBill = null;
/* 134 */     if ("07".equals(claimBo.getOaBillType())) {
/* 135 */       if (StringUtil.isEmpty4JSON(claimBo.getOaPrepayBillId()) || StringUtil.isEmpty4JSON(claimBo.getOaPrepayBillNumber())) {
/* 136 */         throw new CustomException(new NumericExceptionSubItem(
/* 137 */               "800", "预付款核销单oaPrepayBillId和oaPrepayBillNumber不能为空"));
/*     */       }
/* 139 */       prepayBill = CommonUtil.getAuditPrepayBizAccountBillByOaBillId(ctx, claimBo.getOaPrepayBillId());
/* 140 */       if (prepayBill == null) {
/* 141 */         throw new CustomException(new NumericExceptionSubItem(
/* 142 */               "800", "系统中找不到oaPrepayBillId对应的审核状态的预付款单"));
/*     */       }
/*     */     } 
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
/* 156 */     PersonInfo personInfo = CommonUtil.getPersonInfoByNumber(ctx, claimBo.getApplier());
/* 157 */     if (personInfo == null) {
/* 158 */       throw new CustomException(new NumericExceptionSubItem(
/* 159 */             "800", "系统中找不到applier对应的员工"));
/*     */     }
/* 161 */     info.setApplier(personInfo);
/*     */     
/* 163 */     PositionInfo positionInfo = CommonUtil.getPositionInfoByPersonId(ctx, personInfo.getId().toString());
/* 164 */     info.setPosition(positionInfo);
/*     */     
/* 166 */     if (claimBo.getBizDate() == null) {
/* 167 */       throw new CustomException(new NumericExceptionSubItem(
/* 168 */             "800", "BizDate不能为空"));
/*     */     }
/* 170 */     info.setBizDate(claimBo.getBizDate());
/* 171 */     info.setBizReqDate(claimBo.getBizDate());
/*     */     
/* 173 */     SettlementTypeInfo settlementTypeInfo = CommonUtil.getSettlementTypeInfoByNumber(ctx, claimBo.getPayMode());
/* 174 */     if (settlementTypeInfo == null) {
/* 175 */       throw new CustomException(new NumericExceptionSubItem(
/* 176 */             "800", "系统中找不到payMode对应的支付方式"));
/*     */     }
/* 178 */     info.setPayMode(settlementTypeInfo);
/*     */     
/* 180 */     AdminOrgUnitInfo orgUnit = CommonUtil.getAdminOrgUnitInfoByNumber(ctx, claimBo.getOrgUnit());
/* 181 */     if (orgUnit == null) {
/* 182 */       throw new CustomException(new NumericExceptionSubItem(
/* 183 */             "800", "系统中找不到orgUnit对应的申请人部门"));
/*     */     }
/* 185 */     info.setOrgUnit(orgUnit);
/*     */     
/* 187 */     CompanyOrgUnitInfo applierCompany = CommonUtil.getCompanyOrgUnitInfoByNumber(ctx, claimBo.getApplierCompany());
/* 188 */     if (applierCompany == null) {
/* 189 */       throw new CustomException(new NumericExceptionSubItem(
/* 190 */             "800", "系统中找不到applierCompany对应的申请人公司"));
/*     */     }
/* 192 */     info.setApplierCompany(applierCompany);
/*     */     
/* 194 */     CostCenterOrgUnitInfo costedDept = CommonUtil.getCostCenterOrgUnitInfoByNumber(ctx, claimBo.getCostedDept());
/* 195 */     if (costedDept == null) {
/* 196 */       throw new CustomException(new NumericExceptionSubItem(
/* 197 */             "800", "系统中找不到costedDept对应的费用支付部门"));
/*     */     }
/* 199 */     info.setCostedDept(costedDept);
/*     */     
/* 201 */     CompanyOrgUnitInfo company = CommonUtil.getCompanyOrgUnitInfoByNumber(ctx, claimBo.getCompany());
/* 202 */     if (company == null) {
/* 203 */       throw new CustomException(new NumericExceptionSubItem(
/* 204 */             "800", "系统中找不到company对应的费用支付公司"));
/*     */     }
/* 206 */     info.setCompany(company);
/* 207 */     info.setCU(company.getCU());
/*     */     
/* 209 */     OrgSwitchFacadeFactory.getLocalInstance(ctx).orgSwitch(info.getCompany().getId().toString());
/* 210 */     OrgUnitInfo envOrgUnit = ContextUtil.getCurrentOrgUnit(ctx);
/* 211 */     ICodingRuleManager iCodingRuleManager = CodingRuleManagerFactory.getLocalInstance(ctx);
/* 212 */     boolean hasCodingRule = iCodingRuleManager.isExist((IObjectValue)new BizAccountBillInfo(), envOrgUnit.getId().toString());
/* 213 */     if (!hasCodingRule) {
/* 214 */       throw new CustomException(new NumericExceptionSubItem(
/* 215 */             "800", "EAS中未配置编码规则，请联系管理员"));
/*     */     }
/* 217 */     String number = iCodingRuleManager.getNumber((IObjectValue)new BizAccountBillInfo(), envOrgUnit.getId().toString());
/* 218 */     info.setNumber(number);
/* 219 */     info.setImageNo(number);
/*     */     
/* 221 */     if (claimBo.getCause() != null && 
/* 222 */       claimBo.getCause().length() > 200) {
/* 223 */       claimBo.setCause(claimBo.getCause().substring(0, 200));
/*     */     }
/*     */     
/* 226 */     info.setCause(claimBo.getCause());
/*     */     
/* 228 */     info.setTel(claimBo.getTel());
/*     */     
/* 230 */     if (StringUtil.isEmpty4JSON(claimBo.getPrior())) {
/* 231 */       info.setPrior(PriorEnum.MIDDLE);
/* 232 */     } else if ("30".equals(claimBo.getPrior())) {
/* 233 */       info.setPrior(PriorEnum.LOW);
/* 234 */     } else if ("20".equals(claimBo.getPrior())) {
/* 235 */       info.setPrior(PriorEnum.MIDDLE);
/* 236 */     } else if ("10".equals(claimBo.getPrior())) {
/* 237 */       info.setPrior(PriorEnum.HIGH);
/*     */     } else {
/* 239 */       throw new CustomException(new NumericExceptionSubItem(
/* 240 */             "800", "prior只能是固定值10/20/30"));
/*     */     } 
/*     */     
/* 243 */     if (StringUtil.isEmpty4JSON(claimBo.getPayee())) {
/* 244 */       throw new CustomException(new NumericExceptionSubItem(
/* 245 */             "800", "Payee不能为空"));
/*     */     }
/* 247 */     if (StringUtil.isEmpty4JSON(claimBo.getPayeeBank())) {
/* 248 */       throw new CustomException(new NumericExceptionSubItem(
/* 249 */             "800", "PayeeBank不能为空"));
/*     */     }
/* 251 */     if (StringUtil.isEmpty4JSON(claimBo.getPayeeAccount())) {
/* 252 */       throw new CustomException(new NumericExceptionSubItem(
/* 253 */             "800", "PayeeAccount不能为空"));
/*     */     }
/*     */     
/* 256 */     String supplierTypeCode = ParamUtil.getSystemParameterValue(ctx, "CBG_DEFAULT_SUPPLIER_TYPE");
/* 257 */     if (supplierTypeCode == null) {
/* 258 */       throw new CustomException(new NumericExceptionSubItem(
/* 259 */             "800", "没有维护供应商类型，请联系系统管理员"));
/*     */     }
/*     */     
/* 262 */     CSSPGroupInfo cSSPGroupInfo = CommonUtil.getCSSPGroupInfoByNumberOnlyId(ctx, supplierTypeCode);
/* 263 */     if (cSSPGroupInfo == null) {
/* 264 */       throw new CustomException(new NumericExceptionSubItem(
/* 265 */             "800", "找不到供应商类型，请联系系统管理员"));
/*     */     }
/*     */     
/* 268 */     if (claimBo.getBGClaimEntryBoList().size() == 0) {
/* 269 */       throw new CustomException(new NumericExceptionSubItem(
/* 270 */             "800", "BGClaimEntryBo数量至少是1"));
/*     */     }
/*     */     
/* 273 */     String ctripExpType = ParamUtil.getSystemParameterValue(ctx, "CBG_CTRIP_EXPTYPE");
/* 274 */     if (ctripExpType == null) {
/* 275 */       throw new CustomException(new NumericExceptionSubItem(
/* 276 */             "800", "CBG_CTRIP_EXPTYPE参数没有维护，请联系管理员"));
/*     */     }
/* 278 */     String[] ctripExpTypeArray = ctripExpType.split(",");
/* 279 */     List<String> ctripExpTypeList = new ArrayList<String>();
/* 280 */     for (int i = 0; i < ctripExpTypeArray.length; i++) {
/* 281 */       ctripExpTypeList.add(ctripExpTypeArray[i]);
/*     */     }
/*     */     
Map<String, String> invoiceTypeMap = CommonUtil.getInvoiceTypeMap(ctx);
/* 284 */     List<String> expenseTypeList = new ArrayList<String>();
/* 285 */     BigDecimal totalAmount = new BigDecimal(0);
/* 286 */     BigDecimal totalApprovedAmount = new BigDecimal(0);
/* 287 */     BigDecimal noCtripAmount = new BigDecimal(0);
/* 288 */     for (int j = 0; j < claimBo.getBGClaimEntryBoList().size(); j++) {
/* 289 */       BizAccountBillEntryInfo entryInfo = new BizAccountBillEntryInfo();
/* 290 */       BGClaimEntryBo claimEntryBo = claimBo.getBGClaimEntryBoList().get(j);
/*     */       
/* 292 */       ExpenseTypeInfo expenseTypeInfo = CommonUtil.getExpenseTypeInfoByNumber(ctx, claimEntryBo.getExpenseType());
/* 293 */       if (expenseTypeInfo == null) {
/* 294 */         throw new CustomException(new NumericExceptionSubItem(
/* 295 */               "800", "第[" + (j + 1) + "]行明细，系统中找不到expenseType对应的费用类型"));
/*     */       }
/* 297 */       entryInfo.setExpenseType(expenseTypeInfo);
/*     */       
/* 299 */       entryInfo.setOperationType(expenseTypeInfo.getOperationType());
/*     */       
/* 301 */       entryInfo.setPurpose(claimEntryBo.getPurpose());
/*     */       
/* 303 */       CostCenterOrgUnitInfo costCenter = CommonUtil.getCostCenterOrgUnitInfoByNumber(ctx, claimEntryBo.getCostCenter());
/* 304 */       if (costCenter == null) {
/* 305 */         throw new CustomException(new NumericExceptionSubItem(
/* 306 */               "800", "第[" + (j + 1) + "]行明细，系统中找不到CostCenter对应的费用支付部门"));
/*     */       }
/* 308 */       entryInfo.setCostCenter(costCenter);
/*     */       
/* 310 */       if (!"06".equals(claimBo.getOaBillType())) {
/* 311 */         expenseTypeList.contains(String.valueOf(claimEntryBo.getCostCenter()) + "|" + claimEntryBo.getExpenseType());
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 317 */       expenseTypeList.add(String.valueOf(claimEntryBo.getCostCenter()) + "|" + claimEntryBo.getExpenseType());
/*     */       
/* 319 */       CompanyOrgUnitInfo entryCompany = CommonUtil.getCompanyOrgUnitInfoByNumber(ctx, claimEntryBo.getCompany());
/* 320 */       if (entryCompany == null) {
/* 321 */         throw new CustomException(new NumericExceptionSubItem(
/* 322 */               "800", "第[" + (j + 1) + "]行明细，系统中找不到company对应的费用支付公司"));
/*     */       }
/* 324 */       entryInfo.setCompany(entryCompany);
/*     */       
/* 326 */       entryInfo.setCurrencyType(currencyInfo);
/*     */       
/* 328 */       entryInfo.setExchangeRate(new BigDecimal(1));
/*     */       
/* 330 */       entryInfo.setComment(claimEntryBo.getComment());
/*     */       
/* 332 */       if (claimEntryBo.getHappenTime() != null) {
/* 333 */         entryInfo.setHappenTime(claimEntryBo.getHappenTime());
/*     */       } else {
/* 335 */         entryInfo.setHappenTime(new Date());
/*     */       } 
/*     */       
/* 338 */       entryInfo.setBillingDate(claimEntryBo.getBillingDate());
/*     */       
/* 340 */       if (claimEntryBo.getAmountWithoutTax() == null) {
/* 341 */         throw new CustomException(new NumericExceptionSubItem(
/* 342 */               "800", "第[" + (j + 1) + "]行明细，amountWithoutTax不能为空"));
/*     */       }
/*     */       
/* 345 */       claimEntryBo.setAmountWithoutTax(claimEntryBo.getAmountWithoutTax().setScale(2, 4));
/* 346 */       entryInfo.setAmountWithoutTax(claimEntryBo.getAmountWithoutTax());
/* 347 */       entryInfo.setAmountApprovedWithoutTax(claimEntryBo.getAmountWithoutTax());
/*     */       
/* 349 */       if (claimEntryBo.getTaxRate() == null) {
/* 350 */         throw new CustomException(new NumericExceptionSubItem(
/* 351 */               "800", "第[" + (j + 1) + "]行明细，taxRate不能为空"));
/*     */       }
/*     */       
/* 354 */       claimEntryBo.setTaxRate(
/* 355 */           claimEntryBo.getTaxRate().multiply(
/* 356 */             new BigDecimal(100)).setScale(2, 4));
/* 357 */       entryInfo.setTaxRate(claimEntryBo.getTaxRate());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 365 */       if (claimEntryBo.getTax() == null) {
/* 366 */         throw new CustomException(new NumericExceptionSubItem(
/* 367 */               "800", "第[" + (j + 1) + "]行明细，tax不能为空"));
/*     */       }
/*     */       
/* 370 */       claimEntryBo.setTax(claimEntryBo.getTax().setScale(2, 4));
/* 371 */       BigDecimal tax = claimEntryBo.getTax();
/*     */       
/* 373 */       BigDecimal amount = claimEntryBo.getAmountWithoutTax().add(tax);
/* 374 */       entryInfo.setTax(tax);
/* 375 */       entryInfo.setAmountOri(amount);
/* 376 */       entryInfo.setAmount(amount);
/*     */       
/* 378 */       if (!ctripExpTypeList.contains(claimEntryBo.getExpenseType())) {
/* 379 */         noCtripAmount = noCtripAmount.add(amount);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 388 */       BigDecimal approvedTax = tax;
/* 389 */       BigDecimal amountApproved = claimEntryBo.getAmountWithoutTax().add(approvedTax);
/* 390 */       entryInfo.setTaxApproved(approvedTax);
/* 391 */       entryInfo.setAmountApprovedOri(amountApproved);
/* 392 */       entryInfo.setAmountApproved(amountApproved);
/* 393 */       entryInfo.setBudgetDoOri(amountApproved);
/* 394 */       entryInfo.setBudgetDo(amountApproved);
/* 395 */       entryInfo.setSeq(j + 1);
/*     */       
/* 397 */       totalAmount = totalAmount.add(amount);
/* 398 */       totalApprovedAmount = totalApprovedAmount.add(amountApproved);
/*     */       
/* 400 */       entryInfo.setBill(info);
/*     */       
/* 402 */       if ("06".equals(claimBo.getOaBillType()) && 
/* 403 */         !StringUtil.isEmpty4JSON(claimEntryBo.getPerson())) {
/* 404 */         PersonInfo entryPersonInfo = CommonUtil.getPersonInfoByNumber(ctx, claimEntryBo.getPerson());
/* 405 */         if (entryPersonInfo == null) {
/* 406 */           throw new CustomException(new NumericExceptionSubItem(
/* 407 */                 "800", "person对应的值" + claimEntryBo.getPerson() + "在系统中找不到对应的职员"));
/*     */         }
/*     */       } 
/*     */ 
				/**
				 * 发票类型
				 * */
				if (!StringUtil.isEmpty4JSON(claimEntryBo.getInvoiceType())) {
					entryInfo.put("invoiceTypeOA", invoiceTypeMap.get(claimEntryBo.getInvoiceType()));
				}
/*     */       
/* 412 */       info.getEntries().add(entryInfo);
/*     */     } 
/*     */     
/* 415 */     BizAccountBillAccountEntryInfo accountEntryInfo = new BizAccountBillAccountEntryInfo();
/* 416 */     accountEntryInfo.setBill(info);
/* 417 */     accountEntryInfo.setAmount(totalAmount);
/* 418 */     accountEntryInfo.setAmountOri(totalAmount);
/* 419 */     accountEntryInfo.setPayMode(settlementTypeInfo);
/* 420 */     accountEntryInfo.setExchangeRate(new BigDecimal(1));
/* 421 */     accountEntryInfo.setCurrencyType(currencyInfo);
/* 422 */     accountEntryInfo.setPayerName(defaultCollName);
/* 423 */     info.getCollectionEntries().add(accountEntryInfo);
/*     */     
/* 425 */     info.setAmount(totalAmount);
/* 426 */     info.setAmountUsed(BigDecimal.ZERO);
/* 427 */     info.setAmountApproved(totalApprovedAmount);
/* 428 */     info.setAmountEncashed(totalAmount);
/* 429 */     info.setAmountBalance(totalAmount);
/*     */     
/* 431 */     info.setAmountNotPaid(totalAmount);
/*     */     
/* 433 */     IObjectPK pk = BizAccountBillFactory.getLocalInstance(ctx).submit((CoreBaseInfo)info);
/*     */     
/* 435 */     depOperation(ctx, claimBo, pk, inquiryInfo, prepayBill, noCtripAmount, cSSPGroupInfo);
/*     */ 
/*     */     
/* 438 */     budgetOperation(ctx, claimBo, pk);
/*     */     
/* 440 */     return pk.getKeyValue("id").toString();
/*     */   }
/*     */ 
/*     */   
/*     */   private static void budgetOperation(Context ctx, BGClaimBo claimBo, IObjectPK pk) throws BOSException, EASBizException {
/* 445 */     if ("02".equals(claimBo.getOaBillType())) {
/*     */ 
/*     */       
/* 448 */       NewInquiryAppUtil.inquiryClose(ctx, claimBo.getOaInquiryBillId());
/*     */       
/* 450 */       NewBgAppUtil.getInstance().requestBudget(ctx, BOSUuid.read(pk.getKeyValue("id").toString()));
/* 451 */     } else if ("03".equals(claimBo.getOaBillType()) || "04".equals(claimBo.getOaBillType()) || "05".equals(claimBo.getOaBillType())) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 456 */       NewBgAppUtil.getInstance().requestBudget(ctx, BOSUuid.read(pk.getKeyValue("id").toString()));
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String tryGetOrCreateSupplier(Context ctx, BGClaimBo claimBo, CSSPGroupInfo cSSPGroupInfo) throws BOSException, EASBizException {
/* 461 */     if (StringUtil.isEmpty4JSON(claimBo.getSupplier())) return null;
/*     */     
/* 463 */     SupplierInfo supplierInfo = CommonUtil.getSupplierInfoByNameOnlyId(ctx, claimBo.getSupplier());
/* 464 */     if (supplierInfo != null) return supplierInfo.getId().toString();
/*     */     
/* 466 */     Timestamp currentTime = new Timestamp(System.currentTimeMillis());
///* 467 */     UserInfo userInfo = CommonUtil.getUserInfoByUserName(ctx, ctx.getUserName());
				UserInfo userInfo = UserFactory.getLocalInstance(ctx).getUserByID(ctx.getCaller());
/* 468 */     CurrencyInfo currencyInfo = CommonUtil.getCurrencyInfoByNumber(ctx, "BB01");
/*     */     
/* 470 */     CSSPGroupStandardInfo cSSPGroupStandard = CommonUtil.getCSSPGroupStandardInfoOnlyId(ctx);
/* 471 */     CtrlUnitInfo rootCtrlUnitInfo = CommonUtil.getRootCtrlUnitOnlyId(ctx);
/* 472 */     CompanyOrgUnitInfo rootCompany = CommonUtil.getRootCompanyOrgUnitInfoOnlyId(ctx);
/*     */     
/* 474 */     ICodingRuleManager iCodingRuleManager = CodingRuleManagerFactory.getLocalInstance(ctx);
/* 475 */     boolean hasCodingRule = iCodingRuleManager.isExist((IObjectValue)new SupplierInfo(), "");
/* 476 */     if (!hasCodingRule) {
/* 477 */       throw new CustomException(new NumericExceptionSubItem(
/* 478 */             "800", "EAS中未配置供应商编码规则，请联系管理员"));
/*     */     }
/*     */ 
/*     */     
/* 482 */     SupplierInfo newSupplierInfo = new SupplierInfo();
///* 483 */     newSupplierInfo.setId(BOSUuid.create(newSupplierInfo.getBOSType()));
/* 484 */     newSupplierInfo.setName(claimBo.getSupplier());
/* 485 */     newSupplierInfo.setCreator(userInfo);
/* 486 */     newSupplierInfo.setCreateTime(currentTime);
/* 487 */     newSupplierInfo.setLastUpdateUser(userInfo);
/* 488 */     newSupplierInfo.setLastUpdateTime(currentTime);
/* 489 */     newSupplierInfo.setUsedStatus(UsedStatusEnum.APPROVED);
/* 490 */     newSupplierInfo.setEffectedStatus(EffectedStatusEnum.EFFECTED);
/* 491 */     newSupplierInfo.setCU(rootCtrlUnitInfo);
/* 492 */     newSupplierInfo.setAdminCU(rootCtrlUnitInfo);
/* 493 */     newSupplierInfo.setVersion(1);
/* 494 */     newSupplierInfo.setIsInternalCompany(false);
/* 495 */     newSupplierInfo.setIsMultiCopy(false);
/* 496 */     newSupplierInfo.setBrowseGroup(cSSPGroupInfo);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 501 */     IObjectPK pk = SupplierFactory.getLocalInstance(ctx).addnew((CoreBaseInfo)newSupplierInfo);
/*     */     
/* 503 */     SupplierCompanyInfoInfo supplierCompany = new SupplierCompanyInfoInfo();
/* 504 */     supplierCompany.setId(BOSUuid.create(supplierCompany.getBOSType()));
/* 505 */     supplierCompany.setCompanyOrgUnit(rootCompany);
/* 506 */     supplierCompany.setSupplier(newSupplierInfo);
/* 507 */     supplierCompany.setCreator(userInfo);
/* 508 */     supplierCompany.setCreateTime(currentTime);
/* 509 */     supplierCompany.setLastUpdateUser(userInfo);
/* 510 */     supplierCompany.setLastUpdateTime(currentTime);
/* 511 */     supplierCompany.setSettlementCurrency(currencyInfo);
/* 512 */     supplierCompany.setEffectedStatus(EffectedStatusEnum.EFFECTED);
/* 513 */     supplierCompany.setCU(rootCtrlUnitInfo);
/* 514 */     SupplierCompanyInfoFactory.getLocalInstance(ctx).addnew((CoreBaseInfo)supplierCompany);
/*     */ 
/*     */     
/* 517 */     String sql = "insert into t_bd_suppliergroupdetail(FID,FSUPPLIERGROUPSTANDARDID,FSUPPLIERGROUPID,FSUPPLIERID)  values(newbosid('F3860252'),?,?,?)";
/*     */     
/* 519 */     Object[] obj = {
/* 520 */         cSSPGroupStandard.getId().toString(), cSSPGroupInfo.getId().toString(), newSupplierInfo.getId().toString() };
/* 521 */     DbUtil.execute(ctx, sql, obj);
/*     */ 
/*     */     
/* 524 */     CtrlUnitCollection ctrlColl = CommonUtil.getCtrlUnitCollectionOnlyId(ctx);
/* 525 */     for (int i = 0; i < ctrlColl.size(); i++) {
/* 526 */       if (!"00000000-0000-0000-0000-000000000000CCE7AED4".equals(ctrlColl.get(i).getId().toString())) {
/*     */ 
/*     */         
/* 529 */         String str = "insert into T_BD_DataBaseDAssign(FID,FCREATORID,FCREATETIME,FLASTUPDATEUSERID,FLASTUPDATETIME,FCONTROLUNITID,FDATABASEDID,FASSIGNCUID,FBOSOBJECTTYPE,FSTATUS) values(newbosid('6C8AF54D'),?,?,?,?,'00000000-0000-0000-0000-000000000000CCE7AED4',?,?,'37C67DFC',0)";
/*     */ 
/*     */ 
/*     */         
/* 533 */         Object[] arrayOfObject = {
/* 534 */             userInfo.getId().toString(), 
/* 535 */             new Timestamp(System.currentTimeMillis()), 
/* 536 */             userInfo.getId().toString(), 
/* 537 */             new Timestamp(System.currentTimeMillis()), 
/* 538 */             pk.getKeyValue("id").toString(), 
/* 539 */             ctrlColl.get(i).getId().toString() };
/* 540 */         DbUtil.execute(ctx, str, arrayOfObject);
/*     */         
/* 542 */         CompanyOrgUnitInfo comInfo = new CompanyOrgUnitInfo();
/* 543 */         comInfo.setId(ctrlColl.get(i).getId());
/*     */         
/* 545 */         SupplierCompanyInfoInfo supplierCompanyDis = new SupplierCompanyInfoInfo();
/* 546 */         supplierCompanyDis.setCompanyOrgUnit(comInfo);
/* 547 */         supplierCompanyDis.setSupplier(newSupplierInfo);
/* 548 */         supplierCompanyDis.setCreator(userInfo);
/* 549 */         supplierCompanyDis.setCreateTime(currentTime);
/* 550 */         supplierCompanyDis.setLastUpdateUser(userInfo);
/* 551 */         supplierCompanyDis.setLastUpdateTime(currentTime);
/* 552 */         supplierCompanyDis.setSettlementCurrency(currencyInfo);
/* 553 */         supplierCompanyDis.setEffectedStatus(EffectedStatusEnum.EFFECTED);
/* 554 */         supplierCompanyDis.setCU(ctrlColl.get(i));
/* 555 */         SupplierCompanyInfoFactory.getLocalInstance(ctx).addnew((CoreBaseInfo)supplierCompanyDis);
/*     */       } 
/*     */     } 
/* 558 */     return pk.getKeyValue("id").toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void depOperation(Context ctx, BGClaimBo claimBo, IObjectPK pk, OtherExpenseBillInfo inquiryInfo, BizAccountBillInfo prepayBill, BigDecimal noCtripAmount, CSSPGroupInfo cSSPGroupInfo) throws BOSException, EASBizException {
/* 565 */     String oaFlowType = claimBo.getOaBillType();
/* 566 */     String oaFlowName = OAFlowUtil.getFlowNameByType(claimBo.getOaBillType());
/* 567 */     String oaBillId = claimBo.getOaBillId();
/* 568 */     String oaBillNumber = claimBo.getNumber();
/* 569 */     String easInquiryId = null;
/* 570 */     String easInquiryNumber = null;
/* 571 */     if ("02".equals(claimBo.getOaBillType())) {
/* 572 */       easInquiryId = inquiryInfo.getId().toString();
/* 573 */       easInquiryNumber = inquiryInfo.getNumber();
/*     */     } 
/* 575 */     String easPrePayId = null;
/* 576 */     String easPrePayNumber = null;
/* 577 */     if ("07".equals(claimBo.getOaBillType())) {
/* 578 */       easPrePayId = prepayBill.getId().toString();
/* 579 */       easPrePayNumber = prepayBill.getNumber();
/*     */     } 
/* 581 */     boolean isPrepay = false;
/* 582 */     if ("06".equals(claimBo.getOaBillType())) {
/* 583 */       isPrepay = claimBo.isPrepary();
/*     */     }
/*     */     
/* 586 */     String supplierId = tryGetOrCreateSupplier(ctx, claimBo, cSSPGroupInfo);
/*     */     
/* 588 */     String carNumber = claimBo.getCarNumber();
/*     */     
/* 590 */     String sql = "update t_bc_bizaccountbill set CFOAFLOWTYPE=?, CFOAFLOWNAME=?, CFOABILLID=?, CFOABILLNUMBER=?, ";
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 595 */     if (easInquiryId != null && easInquiryNumber != null) {
/* 596 */       sql = String.valueOf(sql) + "CFEASINQUIRYID=?, CFEASINQUIRYNUMBER=?, ";
/*     */     }
/*     */     
/* 599 */     if (easPrePayId != null && easPrePayNumber != null) {
/* 600 */       sql = String.valueOf(sql) + "CFEASPREPAYID=?, CFEASPREPAYNUMBER=?, ";
/*     */     }
/*     */     
/* 603 */     if (supplierId != null) {
/* 604 */       sql = String.valueOf(sql) + "CFSUPPLIERID=?, ";
/*     */     }
/* 606 */     if (!StringUtil.isEmpty4JSON(carNumber)) {
/* 607 */       sql = String.valueOf(sql) + "CFCARNUMBER=?, ";
/*     */     }
/* 609 */     sql = String.valueOf(sql) + "CFAMTNOCTRIP=?, CFISPREPAY=?, CFPAYEE=?, CFPAYEEBANK=?, CFPAYEEACCOUNT=?, CFATTACHNUMBER=? where fid=?";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 616 */     List<Object> objList = new ArrayList();
/* 617 */     objList.add(oaFlowType);
/* 618 */     objList.add(oaFlowName);
/* 619 */     objList.add(oaBillId);
/* 620 */     objList.add(oaBillNumber);
/* 621 */     if (easInquiryId != null && easInquiryNumber != null) {
/* 622 */       objList.add(easInquiryId);
/* 623 */       objList.add(easInquiryNumber);
/*     */     } 
/* 625 */     if (easPrePayId != null && easPrePayNumber != null) {
/* 626 */       objList.add(easPrePayId);
/* 627 */       objList.add(easPrePayNumber);
/*     */     } 
/* 629 */     if (supplierId != null) {
/* 630 */       objList.add(supplierId);
/*     */     }
/* 632 */     if (!StringUtil.isEmpty4JSON(carNumber)) {
/* 633 */       objList.add(carNumber);
/*     */     }
/* 635 */     objList.add(noCtripAmount);
/* 636 */     objList.add(Boolean.valueOf(isPrepay));
/* 637 */     objList.add(claimBo.getPayee());
/* 638 */     objList.add(claimBo.getPayeeBank());
/* 639 */     objList.add(claimBo.getPayeeAccount());
/* 640 */     objList.add(Integer.valueOf(claimBo.getAttachNumber()));
/* 641 */     objList.add(pk.getKeyValue("id").toString());
/* 642 */     Object[] obj = objList.toArray();
/* 643 */     DbUtil.execute(ctx, sql, obj);
/*     */ 
/*     */ 
/*     */     
/* 647 */     BizAccountBillInfo bizInfo = CommonUtil.getBizAccountBillByID(ctx, pk.getKeyValue("id").toString());
/* 648 */     if ("06".equals(claimBo.getOaBillType()))
/* 649 */       for (int i = 0; i < claimBo.getBGClaimEntryBoList().size(); i++) {
/* 650 */         BGClaimEntryBo bgEntryBo = claimBo.getBGClaimEntryBoList().get(i);
/* 651 */         if (!StringUtil.isEmpty4JSON(bgEntryBo.getPerson())) {
/*     */ 
/*     */           
/* 654 */           PersonInfo personInfo = CommonUtil.getPersonInfoByNumber(ctx, bgEntryBo.getPerson());
/* 655 */           for (int k = 0; k < bizInfo.getEntries().size(); k++) {
/* 656 */             BizAccountBillEntryInfo bizEntry = bizInfo.getEntries().get(k);
/* 657 */             if (bizEntry.getSeq() == i + 1) {
/* 658 */               String entrySql = "update t_bc_bizaccountbillentry set CFPERSONID=? where FID=?";
/* 659 */               Object[] entryObj = {
/* 660 */                   personInfo.getId().toString(), 
/* 661 */                   bizEntry.getId().toString() };
/* 662 */               DbUtil.execute(ctx, entrySql, entryObj);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }  

/* 667 */     for (int j = 0; j < claimBo.getBGClaimEntryBoList().size(); j++) {
/* 668 */       BGClaimEntryBo bgEntryBo = claimBo.getBGClaimEntryBoList().get(j);
/* 669 */       for (int i = 0; i < bizInfo.getEntries().size(); i++) {
/* 670 */         BizAccountBillEntryInfo bizEntry = bizInfo.getEntries().get(i);
/* 671 */         if (bizEntry.getSeq() == j + 1) {
/* 672 */           String entrySql = "update t_bc_bizaccountbillentry set CFFAPIAO=? where FID=?";
/* 673 */           Object[] entryObj = {
/* 674 */               bgEntryBo.getFapiao(), 
/* 675 */               bizEntry.getId().toString() };
/* 676 */           DbUtil.execute(ctx, entrySql, entryObj);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }
