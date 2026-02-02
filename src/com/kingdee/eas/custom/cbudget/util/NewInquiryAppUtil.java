/*     */ package com.kingdee.eas.custom.cbudget.util;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.dao.IObjectValue;
/*     */ import com.kingdee.bos.metadata.entity.SelectorItemCollection;
/*     */ import com.kingdee.bos.metadata.entity.SelectorItemInfo;
/*     */ import com.kingdee.bos.util.BOSUuid;
/*     */ import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
/*     */ import com.kingdee.eas.base.codingrule.ICodingRuleManager;
/*     */ import com.kingdee.eas.base.permission.UserInfo;
/*     */ import com.kingdee.eas.basedata.assistant.CurrencyInfo;
/*     */ import com.kingdee.eas.basedata.assistant.SettlementTypeInfo;
/*     */ import com.kingdee.eas.basedata.org.AdminOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.CostCenterOrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.OrgSwitchFacadeFactory;
/*     */ import com.kingdee.eas.basedata.org.OrgUnitInfo;
/*     */ import com.kingdee.eas.basedata.org.PositionInfo;
/*     */ import com.kingdee.eas.basedata.person.PersonInfo;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.cp.bc.AmountControlTypeEnum;
/*     */ import com.kingdee.eas.cp.bc.ExpenseTypeInfo;
/*     */ import com.kingdee.eas.cp.bc.ImageStateEnum;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillEntryInfo;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillFactory;
/*     */ import com.kingdee.eas.cp.bc.OtherExpenseBillInfo;
/*     */ import com.kingdee.eas.cp.bc.PriorEnum;
/*     */ import com.kingdee.eas.cp.bc.StateEnum;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGInquiryBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGInquiryEntryBo;
/*     */ import com.kingdee.eas.framework.CoreBaseInfo;
/*     */ import com.kingdee.eas.util.app.ContextUtil;
/*     */ import com.kingdee.eas.util.app.DbUtil;
/*     */ import com.kingdee.util.NumericExceptionSubItem;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.apache.log4j.Logger;
/*     */ 
/*     */ public class NewInquiryAppUtil {
/*  45 */   private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.cbudget.util.NewInquiryAppUtil");
/*     */ 
/*     */   
/*     */   public static String[] inquiryAdd(Context ctx, BGInquiryBo inquiryBo) throws BOSException, EASBizException {
/*  49 */     String id = innerInquiryAdd(ctx, inquiryBo);
/*  50 */     return new String[] { "1", "", id };
/*     */   }
/*     */ 
/*     */   
/*     */   public static String[] inquiryAudit(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*  55 */     String id = innerInquiryAudit(ctx, oaBillId);
/*  56 */     return new String[] { "1", "", id };
/*     */   }
/*     */ 
/*     */   
/*     */   public static String[] inquiryReject(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*  61 */     String id = innerInquiryReject(ctx, oaBillId);
/*  62 */     return new String[] { "1", "", id };
/*     */   }
/*     */ 
/*     */   
/*     */   public static String[] inquiryClose(Context ctx, String oaBillId) throws BOSException, EASBizException {
/*  67 */     String id = innerInquiryClose(ctx, oaBillId);
/*  68 */     return new String[] { "1", "", id };
/*     */   }
/*     */ 
/*     */   
/*     */   private static String innerInquiryAdd(Context ctx, BGInquiryBo inquiryBo) throws BOSException, EASBizException {
/*  73 */     Timestamp currentTime = new Timestamp(System.currentTimeMillis());
/*  74 */     Date currentDate = new Date();
/*  75 */     UserInfo userInfo = CommonUtil.getUserInfoByUserName(ctx, ctx.getUserName());
/*  76 */     CurrencyInfo currencyInfo = CommonUtil.getCurrencyInfoByNumber(ctx, "BB01");
/*     */     
/*  78 */     OtherExpenseBillInfo info = new OtherExpenseBillInfo();
/*  79 */     info.setCreator(userInfo);
/*  80 */     info.setCreateTime(currentTime);
/*  81 */     info.setLastUpdateUser(userInfo);
/*  82 */     info.setLastUpdateTime(currentTime);
/*  83 */     info.setBiller(userInfo);
/*  84 */     info.setBillDate(currentDate);
/*     */ 
/*     */     
/*  87 */     info.setCurrencyType(currencyInfo);
/*  88 */     info.setApplierUser(userInfo);
/*     */     
/*  90 */     info.setState(StateEnum.CHECKING);
/*  91 */     info.setAmountControlType(AmountControlTypeEnum.oneTOmore);
/*  92 */     info.setIsRefPaperPark(ImageStateEnum.NO_IMAGE);
/*     */     
/*  94 */     if (StringUtil.isEmpty4JSON(inquiryBo.getOaBillName())) {
/*  95 */       throw new CustomException(new NumericExceptionSubItem(
/*  96 */             "800", "OaBillName不能为空"));
/*     */     }
/*  98 */     info.setName(inquiryBo.getOaBillName());
/*     */     
/* 100 */     if (StringUtil.isEmpty4JSON(inquiryBo.getOaBillId())) {
/* 101 */       throw new CustomException(new NumericExceptionSubItem(
/* 102 */             "800", "OaBillId不能为空"));
/*     */     }
/*     */     
/* 105 */     boolean hasOtherExpenseBillByOaBillIdWithChecking = CommonUtil.hasOtherExpenseBillByOaBillIdWithChecking(ctx, inquiryBo.getOaBillId());
/* 106 */     if (hasOtherExpenseBillByOaBillIdWithChecking) {
/* 107 */       throw new CustomException(new NumericExceptionSubItem(
/* 108 */             "800", "系统中已存在相同的OaBillId并且是审核中状态，请先调用审核不通过接口"));
/*     */     }
/* 110 */     boolean hasOtherExpenseBillByOaBillIdWithChecked = CommonUtil.hasOtherExpenseBillByOaBillIdWithChecked(ctx, inquiryBo.getOaBillId());
/* 111 */     if (hasOtherExpenseBillByOaBillIdWithChecked) {
/* 112 */       throw new CustomException(new NumericExceptionSubItem(
/* 113 */             "800", "系统中已存在相同的OaBillId并且是已审核状态，请先调用关闭接口"));
/*     */     }
/*     */ 
/*     */     
/* 117 */     if (StringUtil.isEmpty4JSON(inquiryBo.getOaBillType())) {
/* 118 */       throw new CustomException(new NumericExceptionSubItem(
/* 119 */             "800", "oaBillType不能为空"));
/*     */     }
/* 121 */     if (!"01".equals(inquiryBo.getOaBillType())) {
/* 122 */       throw new CustomException(new NumericExceptionSubItem(
/* 123 */             "800", "申请单只支持oaBillType值为01"));
/*     */     }
/*     */     
/* 126 */     if (StringUtil.isEmpty4JSON(inquiryBo.getNumber())) {
/* 127 */       throw new CustomException(new NumericExceptionSubItem(
/* 128 */             "800", "Number不能为空"));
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
/* 141 */     PersonInfo personInfo = CommonUtil.getPersonInfoByNumber(ctx, inquiryBo.getApplier());
/* 142 */     if (personInfo == null) {
/* 143 */       throw new CustomException(new NumericExceptionSubItem(
/* 144 */             "800", "系统中找不到applier对应的员工"));
/*     */     }
/* 146 */     info.setApplier(personInfo);
/*     */     
/* 148 */     PositionInfo positionInfo = CommonUtil.getPositionInfoByPersonId(ctx, personInfo.getId().toString());
/* 149 */     info.setPosition(positionInfo);
/*     */     
/* 151 */     if (inquiryBo.getBizDate() == null) {
/* 152 */       throw new CustomException(new NumericExceptionSubItem(
/* 153 */             "800", "BizDate不能为空"));
/*     */     }
/* 155 */     info.setBizDate(inquiryBo.getBizDate());
/* 156 */     info.setBizReqDate(inquiryBo.getBizDate());
/*     */     
/* 158 */     SettlementTypeInfo settlementTypeInfo = CommonUtil.getSettlementTypeInfoByNumber(ctx, inquiryBo.getPayMode());
/* 159 */     if (settlementTypeInfo == null) {
/* 160 */       throw new CustomException(new NumericExceptionSubItem(
/* 161 */             "800", "系统中找不到payMode对应的支付方式"));
/*     */     }
/* 163 */     info.setPayMode(settlementTypeInfo);
/*     */     
/* 165 */     AdminOrgUnitInfo orgUnit = CommonUtil.getAdminOrgUnitInfoByNumber(ctx, inquiryBo.getOrgUnit());
/* 166 */     if (orgUnit == null) {
/* 167 */       throw new CustomException(new NumericExceptionSubItem(
/* 168 */             "800", "系统中找不到orgUnit对应的申请人部门"));
/*     */     }
/* 170 */     info.setOrgUnit(orgUnit);
/*     */     
/* 172 */     CompanyOrgUnitInfo applierCompany = CommonUtil.getCompanyOrgUnitInfoByNumber(ctx, inquiryBo.getApplierCompany());
/* 173 */     if (applierCompany == null) {
/* 174 */       throw new CustomException(new NumericExceptionSubItem(
/* 175 */             "800", "系统中找不到applierCompany对应的申请人公司"));
/*     */     }
/* 177 */     info.setApplierCompany(applierCompany);
/*     */     
/* 179 */     CostCenterOrgUnitInfo costedDept = CommonUtil.getCostCenterOrgUnitInfoByNumber(ctx, inquiryBo.getCostedDept());
/* 180 */     if (costedDept == null) {
/* 181 */       throw new CustomException(new NumericExceptionSubItem(
/* 182 */             "800", "系统中找不到costedDept对应的费用支付部门"));
/*     */     }
/* 184 */     info.setCostedDept(costedDept);
/*     */     
/* 186 */     CompanyOrgUnitInfo company = CommonUtil.getCompanyOrgUnitInfoByNumber(ctx, inquiryBo.getCompany());
/* 187 */     if (company == null) {
/* 188 */       throw new CustomException(new NumericExceptionSubItem(
/* 189 */             "800", "系统中找不到company对应的费用支付公司"));
/*     */     }
/* 191 */     info.setCompany(company);
/* 192 */     info.setCU(company.getCU());
/*     */     
/* 194 */     OrgSwitchFacadeFactory.getLocalInstance(ctx).orgSwitch(info.getCompany().getId().toString());
/*     */     
/* 196 */     OrgUnitInfo envOrgUnit = ContextUtil.getCurrentOrgUnit(ctx);
/* 197 */     ICodingRuleManager iCodingRuleManager = CodingRuleManagerFactory.getLocalInstance(ctx);
/* 198 */     boolean hasCodingRule = iCodingRuleManager.isExist((IObjectValue)new OtherExpenseBillInfo(), envOrgUnit.getId().toString());
/* 199 */     if (!hasCodingRule) {
/* 200 */       throw new CustomException(new NumericExceptionSubItem(
/* 201 */             "800", "EAS中未配置编码规则，请联系管理员"));
/*     */     }
/* 203 */     String number = iCodingRuleManager.getNumber((IObjectValue)new OtherExpenseBillInfo(), envOrgUnit.getId().toString());
/* 204 */     info.setNumber(number);
/* 205 */     info.setImageNo(number);
/*     */     
/* 207 */     if (inquiryBo.getCause() != null && 
/* 208 */       inquiryBo.getCause().length() > 200) {
/* 209 */       inquiryBo.setCause(inquiryBo.getCause().substring(0, 200));
/*     */     }
/*     */     
/* 212 */     info.setCause(inquiryBo.getCause());
/*     */     
/* 214 */     info.setTel(inquiryBo.getTel());
/*     */     
/* 216 */     if (StringUtil.isEmpty4JSON(inquiryBo.getPrior())) {
/* 217 */       info.setPrior(PriorEnum.MIDDLE);
/* 218 */     } else if ("30".equals(inquiryBo.getPrior())) {
/* 219 */       info.setPrior(PriorEnum.LOW);
/* 220 */     } else if ("20".equals(inquiryBo.getPrior())) {
/* 221 */       info.setPrior(PriorEnum.MIDDLE);
/* 222 */     } else if ("10".equals(inquiryBo.getPrior())) {
/* 223 */       info.setPrior(PriorEnum.HIGH);
/*     */     } else {
/* 225 */       throw new CustomException(new NumericExceptionSubItem(
/* 226 */             "800", "prior只能是固定值10/20/30"));
/*     */     } 
/*     */     
/* 229 */     if (inquiryBo.getBGInquiryEntryBoList().size() == 0) {
/* 230 */       throw new CustomException(new NumericExceptionSubItem(
/* 231 */             "800", "BGInquiryEntryBo数量至少是1"));
/*     */     }
/*     */     
/* 234 */     List<String> expenseTypeList = new ArrayList<String>();
/* 235 */     BigDecimal totalAmount = BigDecimal.ZERO;
/* 236 */     for (int i = 0; i < inquiryBo.getBGInquiryEntryBoList().size(); i++) {
/* 237 */       OtherExpenseBillEntryInfo entryInfo = new OtherExpenseBillEntryInfo();
/* 238 */       BGInquiryEntryBo inquiryEntryBo = inquiryBo.getBGInquiryEntryBoList().get(i);
/*     */       
/* 240 */       expenseTypeList.contains(inquiryEntryBo.getExpenseType());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 245 */       expenseTypeList.add(inquiryEntryBo.getExpenseType());
/*     */       
/* 247 */       ExpenseTypeInfo expenseTypeInfo = CommonUtil.getExpenseTypeInfoByNumber(ctx, inquiryEntryBo.getExpenseType());
/* 248 */       if (expenseTypeInfo == null) {
/* 249 */         throw new CustomException(new NumericExceptionSubItem(
/* 250 */               "800", "第[" + (i + 1) + "]行明细，系统中找不到expenseType对应的费用类型"));
/*     */       }
/* 252 */       entryInfo.setExpenseType(expenseTypeInfo);
/*     */       
/* 254 */       if (!StringUtil.isEmpty4JSON(inquiryEntryBo.getPurpose())) {
/* 255 */         entryInfo.setPurpose(inquiryEntryBo.getPurpose());
/*     */       } else {
/* 257 */         entryInfo.setPurpose("默认");
/*     */       } 
/*     */       
/* 260 */       if (inquiryEntryBo.getAmountOri() == null) {
/* 261 */         throw new CustomException(new NumericExceptionSubItem(
/* 262 */               "800", "第[" + (i + 1) + "]行明细，amountOri不能为空"));
/*     */       }
/*     */       
/* 265 */       inquiryEntryBo.setAmountOri(inquiryEntryBo.getAmountOri().setScale(2, 4));
/*     */       
/* 267 */       entryInfo.setAmountOri(inquiryEntryBo.getAmountOri());
/* 268 */       entryInfo.setAmount(inquiryEntryBo.getAmountOri());
/* 269 */       entryInfo.setAmountApprovedOri(inquiryEntryBo.getAmountOri());
/* 270 */       entryInfo.setAmountApproved(inquiryEntryBo.getAmountOri());
/* 271 */       entryInfo.setAmountBalanceOri(inquiryEntryBo.getAmountOri());
/* 272 */       entryInfo.setAmountBalance(inquiryEntryBo.getAmountOri());
/* 273 */       entryInfo.setBudgetDoOri(inquiryEntryBo.getAmountOri());
/* 274 */       entryInfo.setBudgetDo(inquiryEntryBo.getAmountOri());
/* 275 */       entryInfo.setAmountUsedOri(BigDecimal.ZERO);
/* 276 */       entryInfo.setAmountUsed(BigDecimal.ZERO);
/* 277 */       entryInfo.setBudgetUsedOri(BigDecimal.ZERO);
/* 278 */       entryInfo.setBudgetUsed(BigDecimal.ZERO);
/* 279 */       entryInfo.setBudgetBalance(inquiryEntryBo.getAmountOri());
/*     */       
/* 281 */       totalAmount = totalAmount.add(inquiryEntryBo.getAmountOri());
/*     */       
/* 283 */       entryInfo.setCurrencyType(currencyInfo);
/*     */       
/* 285 */       entryInfo.setExchangeRate(new BigDecimal(1));
/*     */       
/* 287 */       entryInfo.setComment(inquiryEntryBo.getComment());
/*     */       
/* 289 */       entryInfo.setBill(info);
/* 290 */       info.getEntries().add(entryInfo);
/*     */     } 
/*     */     
/* 293 */     info.setAmount(totalAmount);
/* 294 */     info.setAmountApproved(totalAmount);
/* 295 */     info.setAmountBalance(totalAmount);
/*     */     
/* 297 */     IObjectPK pk = OtherExpenseBillFactory.getLocalInstance(ctx).submit((CoreBaseInfo)info);
/*     */     
/* 299 */     NewBgAppUtil.getInstance().requestBudget(ctx, BOSUuid.read(pk.getKeyValue("id").toString()));
/*     */     
/* 301 */     String oaFlowName = OAFlowUtil.getFlowNameByType(inquiryBo.getOaBillType());
/* 302 */     String sql = "update t_bc_otherexpensebill set CFOAFLOWTYPE=?, CFOAFLOWNAME=?, CFOABILLID=?, CFOABILLNUMBER=? where fid=?";
/* 303 */     Object[] obj = {
/* 304 */         inquiryBo.getOaBillType(), oaFlowName, inquiryBo.getOaBillId(), inquiryBo.getNumber(), pk.getKeyValue("id").toString() };
/* 305 */     DbUtil.execute(ctx, sql, obj);
/*     */     
/* 307 */     return pk.getKeyValue("id").toString();
/*     */   }
/*     */   
/*     */   private static String innerInquiryAudit(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 311 */     Date currentDate = new Date();
/* 312 */     UserInfo userInfo = CommonUtil.getUserInfoByUserName(ctx, ctx.getUserName());
/*     */     
/* 314 */     OtherExpenseBillInfo info = CommonUtil.getCheckingOtherExpenseBillByOaBillId(ctx, oaBillId);
/* 315 */     if (info == null) {
/* 316 */       throw new CustomException(new NumericExceptionSubItem(
/* 317 */             "800", "系统中找不到oaBillId对应的状态为提交的申请单"));
/*     */     }
/* 319 */     info.setState(StateEnum.CHECKED);
/* 320 */     info.setAuditor(userInfo);
/* 321 */     info.setAuditDate(currentDate);
/*     */     
/* 323 */     SelectorItemCollection sic = new SelectorItemCollection();
/* 324 */     sic.add(new SelectorItemInfo("id"));
/* 325 */     sic.add(new SelectorItemInfo("state"));
/* 326 */     sic.add(new SelectorItemInfo("auditor"));
/* 327 */     sic.add(new SelectorItemInfo("auditDate"));
/*     */     
/* 329 */     OtherExpenseBillFactory.getLocalInstance(ctx).updatePartial((CoreBaseInfo)info, sic);
/* 330 */     return info.getId().toString();
/*     */   }
/*     */   
/*     */   private static String innerInquiryReject(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 334 */     Date currentDate = new Date();
/* 335 */     UserInfo userInfo = CommonUtil.getUserInfoByUserName(ctx, ctx.getUserName());
/*     */     
/* 337 */     OtherExpenseBillInfo info = CommonUtil.getCheckingOtherExpenseBillByOaBillId(ctx, oaBillId);
/* 338 */     if (info == null) {
/* 339 */       throw new CustomException(new NumericExceptionSubItem(
/* 340 */             "800", "系统中找不到oaBillId对应的状态为提交的申请单"));
/*     */     }
/* 342 */     info.setState(StateEnum.CHECKFAILD);
/* 343 */     info.setAuditor(userInfo);
/* 344 */     info.setAuditDate(currentDate);
/*     */     
/* 346 */     SelectorItemCollection sic = new SelectorItemCollection();
/* 347 */     sic.add(new SelectorItemInfo("id"));
/* 348 */     sic.add(new SelectorItemInfo("state"));
/* 349 */     sic.add(new SelectorItemInfo("auditor"));
/* 350 */     sic.add(new SelectorItemInfo("auditDate"));
/*     */     
/* 352 */     OtherExpenseBillFactory.getLocalInstance(ctx).updatePartial((CoreBaseInfo)info, sic);
/*     */     
/* 354 */     NewBgAppUtil.getInstance().returnBudget(ctx, BOSUuid.read(info.getId().toString()));
/* 355 */     return info.getId().toString();
/*     */   }
/*     */   
/*     */   private static String innerInquiryClose(Context ctx, String oaBillId) throws BOSException, EASBizException {
/* 359 */     Date currentDate = new Date();
/* 360 */     UserInfo userInfo = CommonUtil.getUserInfoByUserName(ctx, ctx.getUserName());
/*     */     
/* 362 */     OtherExpenseBillInfo info = CommonUtil.getAuditedOtherExpenseBillByOaBillId(ctx, oaBillId);
/* 363 */     if (info == null) {
/* 364 */       throw new CustomException(new NumericExceptionSubItem(
/* 365 */             "800", "系统中找不到oaBillId对应的状态为审核的申请单"));
/*     */     }
/* 367 */     info.setState(StateEnum.CLOSED);
/* 368 */     info.setAuditor(userInfo);
/* 369 */     info.setAuditDate(currentDate);
/*     */     
/* 371 */     SelectorItemCollection sic = new SelectorItemCollection();
/* 372 */     sic.add(new SelectorItemInfo("id"));
/* 373 */     sic.add(new SelectorItemInfo("state"));
/* 374 */     sic.add(new SelectorItemInfo("auditor"));
/* 375 */     sic.add(new SelectorItemInfo("auditDate"));
/*     */     
/* 377 */     OtherExpenseBillFactory.getLocalInstance(ctx).updatePartial((CoreBaseInfo)info, sic);
/*     */     
/* 379 */     NewBgAppUtil.getInstance().returnBudget(ctx, BOSUuid.read(info.getId().toString()));
/* 380 */     return info.getId().toString();
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudge\\util\NewInquiryAppUtil.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */