/*     */ package com.kingdee.eas.custom.cbudget.app;
/*     */ 
/*     */ import com.kingdee.bos.BOSException;
/*     */ import com.kingdee.bos.Context;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.dao.IObjectValue;
/*     */ import com.kingdee.eas.base.ssc.tool.JSONUtil;
/*     */ import com.kingdee.eas.common.EASBizException;
/*     */ import com.kingdee.eas.custom.cbudget.Test2Info;
/*     */ import com.kingdee.eas.custom.cbudget.WSBudgetFacadeFactory;
/*     */ import com.kingdee.eas.custom.cbudget.bo.AdminOrgBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGClaimBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGClaimEntryBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGInquiryBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.BGInquiryEntryBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.GetBudgetBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.PartTimeBo;
/*     */ import com.kingdee.eas.custom.cbudget.bo.PersonBo;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.Date;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.apache.log4j.Logger;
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
/*     */ public class Test2ControllerBean
/*     */   extends AbstractTest2ControllerBean
/*     */ {
/*  55 */   private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.cbudget.app.Test2ControllerBean");
/*     */ 
/*     */ 
/*     */   
/*     */   protected IObjectPK _submit(Context ctx, IObjectValue model) throws BOSException, EASBizException {
/*  60 */     Test2Info testInfo = (Test2Info)model;
/*  61 */     IObjectPK res = super._submit(ctx, model);
/*     */     
/*  63 */     if (testInfo.isGetBudget()) {
/*  64 */       GetBudgetBo getBudgetBo = new GetBudgetBo();
/*  65 */       getBudgetBo.setCostedDept("01003");
/*  66 */       getBudgetBo.setCompany("01003");
/*  67 */       getBudgetBo.setBizDate(new Date());
/*  68 */       getBudgetBo.setExpenseType("FY003");
/*  69 */       String[] result = WSBudgetFacadeFactory.getLocalInstance(ctx).getBudget(JSONUtil.bean2json(getBudgetBo));
/*  70 */       String result2 = "";
/*  71 */       for (int i = 0; i < result.length; i++) {
/*  72 */         result2 = String.valueOf(result2) + "|" + result[i];
/*     */       }
/*  74 */       System.out.println("预算查询结果：" + result2);
/*  75 */     } else if (testInfo.isInquiryAdd()) {
/*  76 */       BGInquiryBo inquiryBo = new BGInquiryBo();
/*  77 */       inquiryBo.setOaBillName("OA出差申请流程");
/*  78 */       inquiryBo.setOaBillType("01");
/*  79 */       inquiryBo.setOaBillId(testInfo.getOaBillId());
/*  80 */       inquiryBo.setNumber(testInfo.getOaBillNumber());
/*  81 */       inquiryBo.setApplier("003");
/*  82 */       inquiryBo.setBizDate(new Date());
/*  83 */       inquiryBo.setPayMode("02");
/*  84 */       inquiryBo.setOrgUnit("01003");
/*  85 */       inquiryBo.setApplierCompany("01003");
/*  86 */       inquiryBo.setCostedDept("01003");
/*  87 */       inquiryBo.setCompany("01003");
/*  88 */       inquiryBo.setCause("原由1");
/*  89 */       inquiryBo.setTel("18500001111");
/*  90 */       inquiryBo.setPrior("10");
/*  91 */       for (int i = 0; i < 2; i++) {
/*  92 */         BGInquiryEntryBo entryBo = new BGInquiryEntryBo();
/*  93 */         if (i == 0) {
/*  94 */           entryBo.setExpenseType("FY003");
/*     */         } else {
/*  96 */           entryBo.setExpenseType("FY004");
/*     */         } 
/*  98 */         entryBo.setPurpose("原因2");
/*  99 */         entryBo.setAmountOri(testInfo.getAmount());
/* 100 */         entryBo.setComment("备注2");
/* 101 */         inquiryBo.getBGInquiryEntryBoList().add(entryBo);
/*     */       } 
/* 103 */       String[] result = WSBudgetFacadeFactory.getLocalInstance(ctx).inquiryAdd(JSONUtil.bean2json(inquiryBo));
/* 104 */       String result2 = "";
/* 105 */       for (int j = 0; j < result.length; j++) {
/* 106 */         result2 = String.valueOf(result2) + "|" + result[j];
/*     */       }
/* 108 */       System.out.println("申请单新增：" + result2);
/* 109 */     } else if (testInfo.isInquryAudit()) {
/* 110 */       String oaBillId = testInfo.getInquryAuditOaBillId();
/* 111 */       String[] result = WSBudgetFacadeFactory.getLocalInstance(ctx).inquiryAudit(oaBillId);
/* 112 */       String result2 = "";
/* 113 */       for (int i = 0; i < result.length; i++) {
/* 114 */         result2 = String.valueOf(result2) + "|" + result[i];
/*     */       }
/* 116 */       System.out.println("申请单审核：" + result2);
/* 117 */     } else if (testInfo.isInquiryReject()) {
/* 118 */       String oaBillId = testInfo.getInquiryRejectOaBillId();
/* 119 */       String[] result = WSBudgetFacadeFactory.getLocalInstance(ctx).inquiryReject(oaBillId);
/* 120 */       String result2 = "";
/* 121 */       for (int i = 0; i < result.length; i++) {
/* 122 */         result2 = String.valueOf(result2) + "|" + result[i];
/*     */       }
/* 124 */       System.out.println("申请单审核不通过：" + result2);
/* 125 */     } else if (testInfo.isInquiryClose()) {
/* 126 */       String oaBillId = testInfo.getInqiryCloseOaBillId();
/* 127 */       String[] result = WSBudgetFacadeFactory.getLocalInstance(ctx).inquiryClose(oaBillId);
/* 128 */       String result2 = "";
/* 129 */       for (int i = 0; i < result.length; i++) {
/* 130 */         result2 = String.valueOf(result2) + "|" + result[i];
/*     */       }
/* 132 */       System.out.println("申请单关闭：" + result2);
/* 133 */     } else if (testInfo.isClaimAdd()) {
/* 134 */       BGClaimBo claimBo = new BGClaimBo();
/* 135 */       claimBo.setOaBillName("OA费用报销单");
/* 136 */       claimBo.setOaBillId(testInfo.getClaimOaBillId());
/* 137 */       claimBo.setNumber(testInfo.getClaimOaBillNumber());
/*     */       
/* 139 */       claimBo.setOaBillType(testInfo.getOaFlowType());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 146 */       claimBo.setApplier("004");
/* 147 */       claimBo.setBizDate(new Date());
/* 148 */       claimBo.setPayMode("02");
/* 149 */       claimBo.setOrgUnit("01003");
/* 150 */       claimBo.setApplierCompany("01003");
/* 151 */       claimBo.setCostedDept("01003");
/* 152 */       claimBo.setCompany("01003");
/* 153 */       claimBo.setCause("原由1");
/* 154 */       claimBo.setTel("18500001111");
/* 155 */       claimBo.setPrior("10");
/*     */       
/* 157 */       claimBo.setPayee("小宋");
/* 158 */       claimBo.setPayeeBank("招商银行");
/* 159 */       claimBo.setPayeeAccount("88888888");
/* 160 */       claimBo.setAttachNumber(3);
/*     */       
/* 162 */       claimBo.setSupplier(testInfo.getSupplier());
/*     */       
/* 164 */       for (int i = 0; i < 2; i++) {
/* 165 */         BGClaimEntryBo entryBo = new BGClaimEntryBo();
/* 166 */         if (i == 0) {
/* 167 */           entryBo.setExpenseType("FY003");
/* 168 */           entryBo.setCostCenter("01003");
/* 169 */           entryBo.setCompany("01003");
/* 170 */           entryBo.setFapiao("FY003001");
/*     */         } else {
/* 172 */           entryBo.setExpenseType("FY004");
/* 173 */           entryBo.setCostCenter("01003");
/* 174 */           entryBo.setCompany("01003");
/* 175 */           entryBo.setFapiao("FY004001");
/*     */         } 
/* 177 */         entryBo.setPerson(testInfo.getClaimPerson());
/* 178 */         entryBo.setPurpose("原因2");
/* 179 */         entryBo.setCurrency("BB01");
/* 180 */         entryBo.setExchangeRate(new BigDecimal(1));
/* 181 */         entryBo.setComment("备注2");
/* 182 */         entryBo.setAmountWithoutTax(new BigDecimal(1145454.55D));
/* 183 */         entryBo.setTaxRate((new BigDecimal(0.2D)).setScale(2, 4));
/* 184 */         entryBo.setTax(new BigDecimal(114545.45D));
/* 185 */         claimBo.getBGClaimEntryBoList().add(entryBo);
/*     */       } 
/* 187 */       String[] result = WSBudgetFacadeFactory.getLocalInstance(ctx).claimAdd(JSONUtil.bean2json(claimBo));
/* 188 */       String result2 = "";
/* 189 */       for (int j = 0; j < result.length; j++) {
/* 190 */         result2 = String.valueOf(result2) + "|" + result[j];
/*     */       }
/* 192 */       System.out.println("报销单新增：" + result2);
/* 193 */     } else if (testInfo.isAdminOrg()) {
/* 194 */       AdminOrgBo adminOrgBo = new AdminOrgBo();
/* 195 */       adminOrgBo.setNumber(testInfo.getOrgNumber());
/* 196 */       adminOrgBo.setName(testInfo.getOrgName());
/* 197 */       adminOrgBo.setParentNumber(testInfo.getOrgParent());
/* 198 */       String[] result = WSBudgetFacadeFactory.getLocalInstance(ctx).addAdminOrg(JSONUtil.bean2json(adminOrgBo));
/* 199 */       String result2 = "";
/* 200 */       for (int i = 0; i < result.length; i++) {
/* 201 */         result2 = String.valueOf(result2) + "|" + result[i];
/*     */       }
/* 203 */       System.out.println("部门新增：" + result2);
/* 204 */     } else if (testInfo.isPerson()) {
/* 205 */       PersonBo personBo = new PersonBo();
/* 206 */       personBo.setNumber(testInfo.getPersonNumber());
/* 207 */       personBo.setName(testInfo.getPersonName());
/* 208 */       personBo.setOrgUnit(testInfo.getPersonOrg());
/* 209 */       personBo.setBirth(null);
/* 210 */       personBo.setGender(2);
/*     */       
/* 212 */       String json = JSONObject.fromObject(personBo).toString();
/*     */       
/* 214 */       String[] result = WSBudgetFacadeFactory.getLocalInstance(ctx).addPerson(json);
/* 215 */       String result2 = "";
/* 216 */       for (int i = 0; i < result.length; i++) {
/* 217 */         result2 = String.valueOf(result2) + "|" + result[i];
/*     */       }
/* 219 */       System.out.println("员工新增：" + result2);
/* 220 */     } else if (testInfo.isParttime()) {
/* 221 */       PartTimeBo partTimeBo = new PartTimeBo();
/* 222 */       partTimeBo.setNumber(testInfo.getParttimeNumber());
/* 223 */       partTimeBo.setOrgUnit(testInfo.getParttimeOrg());
/* 224 */       String[] result = WSBudgetFacadeFactory.getLocalInstance(ctx).addPartTime(JSONUtil.bean2json(partTimeBo));
/* 225 */       String result2 = "";
/* 226 */       for (int i = 0; i < result.length; i++) {
/* 227 */         result2 = String.valueOf(result2) + "|" + result[i];
/*     */       }
/* 229 */       System.out.println("兼职新增：" + result2);
/*     */     } 
/*     */     
/* 232 */     return res;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\app\Test2ControllerBean.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */