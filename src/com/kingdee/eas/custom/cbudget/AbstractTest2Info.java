/*     */ package com.kingdee.eas.custom.cbudget;
/*     */ 
/*     */ import com.kingdee.bos.util.BOSObjectType;
/*     */ import com.kingdee.eas.framework.DataBaseInfo;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ 
/*     */ 
/*     */ public class AbstractTest2Info
/*     */   extends DataBaseInfo
/*     */   implements Serializable
/*     */ {
/*     */   public AbstractTest2Info() {
/*  14 */     this("id");
/*     */   }
/*     */   
/*     */   protected AbstractTest2Info(String pkField) {
/*  18 */     super(pkField);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isGetBudget() {
/*  25 */     return getBoolean("getBudget");
/*     */   }
/*     */   
/*     */   public void setGetBudget(boolean item) {
/*  29 */     setBoolean("getBudget", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInquiryAdd() {
/*  36 */     return getBoolean("inquiryAdd");
/*     */   }
/*     */   
/*     */   public void setInquiryAdd(boolean item) {
/*  40 */     setBoolean("inquiryAdd", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOaBillId() {
/*  47 */     return getString("oaBillId");
/*     */   }
/*     */   
/*     */   public void setOaBillId(String item) {
/*  51 */     setString("oaBillId", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOaBillNumber() {
/*  58 */     return getString("oaBillNumber");
/*     */   }
/*     */   
/*     */   public void setOaBillNumber(String item) {
/*  62 */     setString("oaBillNumber", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal getAmount() {
/*  69 */     return getBigDecimal("amount");
/*     */   }
/*     */   
/*     */   public void setAmount(BigDecimal item) {
/*  73 */     setBigDecimal("amount", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInquryAudit() {
/*  80 */     return getBoolean("inquryAudit");
/*     */   }
/*     */   
/*     */   public void setInquryAudit(boolean item) {
/*  84 */     setBoolean("inquryAudit", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getInquryAuditOaBillId() {
/*  91 */     return getString("inquryAuditOaBillId");
/*     */   }
/*     */   
/*     */   public void setInquryAuditOaBillId(String item) {
/*  95 */     setString("inquryAuditOaBillId", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInquiryClose() {
/* 102 */     return getBoolean("inquiryClose");
/*     */   }
/*     */   
/*     */   public void setInquiryClose(boolean item) {
/* 106 */     setBoolean("inquiryClose", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getInqiryCloseOaBillId() {
/* 113 */     return getString("inqiryCloseOaBillId");
/*     */   }
/*     */   
/*     */   public void setInqiryCloseOaBillId(String item) {
/* 117 */     setString("inqiryCloseOaBillId", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInquiryReject() {
/* 124 */     return getBoolean("inquiryReject");
/*     */   }
/*     */   
/*     */   public void setInquiryReject(boolean item) {
/* 128 */     setBoolean("inquiryReject", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getInquiryRejectOaBillId() {
/* 135 */     return getString("inquiryRejectOaBillId");
/*     */   }
/*     */   
/*     */   public void setInquiryRejectOaBillId(String item) {
/* 139 */     setString("inquiryRejectOaBillId", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isClaimAdd() {
/* 146 */     return getBoolean("claimAdd");
/*     */   }
/*     */   
/*     */   public void setClaimAdd(boolean item) {
/* 150 */     setBoolean("claimAdd", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClaimOaBillId() {
/* 157 */     return getString("claimOaBillId");
/*     */   }
/*     */   
/*     */   public void setClaimOaBillId(String item) {
/* 161 */     setString("claimOaBillId", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClaimOaBillNumber() {
/* 168 */     return getString("claimOaBillNumber");
/*     */   }
/*     */   
/*     */   public void setClaimOaBillNumber(String item) {
/* 172 */     setString("claimOaBillNumber", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClaimAmount() {
/* 179 */     return getString("claimAmount");
/*     */   }
/*     */   
/*     */   public void setClaimAmount(String item) {
/* 183 */     setString("claimAmount", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOaInquiryBillId() {
/* 190 */     return getString("oaInquiryBillId");
/*     */   }
/*     */   
/*     */   public void setOaInquiryBillId(String item) {
/* 194 */     setString("oaInquiryBillId", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOaInquiryBillBumber() {
/* 201 */     return getString("oaInquiryBillBumber");
/*     */   }
/*     */   
/*     */   public void setOaInquiryBillBumber(String item) {
/* 205 */     setString("oaInquiryBillBumber", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOaPrepayBillId() {
/* 212 */     return getString("oaPrepayBillId");
/*     */   }
/*     */   
/*     */   public void setOaPrepayBillId(String item) {
/* 216 */     setString("oaPrepayBillId", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOaPrepayBillNumber() {
/* 223 */     return getString("oaPrepayBillNumber");
/*     */   }
/*     */   
/*     */   public void setOaPrepayBillNumber(String item) {
/* 227 */     setString("oaPrepayBillNumber", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isIsPrepay() {
/* 234 */     return getBoolean("isPrepay");
/*     */   }
/*     */   
/*     */   public void setIsPrepay(boolean item) {
/* 238 */     setBoolean("isPrepay", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSupplier() {
/* 245 */     return getString("supplier");
/*     */   }
/*     */   
/*     */   public void setSupplier(String item) {
/* 249 */     setString("supplier", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOaFlowType() {
/* 256 */     return getString("oaFlowType");
/*     */   }
/*     */   
/*     */   public void setOaFlowType(String item) {
/* 260 */     setString("oaFlowType", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCarNumber() {
/* 267 */     return getString("carNumber");
/*     */   }
/*     */   
/*     */   public void setCarNumber(String item) {
/* 271 */     setString("carNumber", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAdminOrg() {
/* 278 */     return getBoolean("adminOrg");
/*     */   }
/*     */   
/*     */   public void setAdminOrg(boolean item) {
/* 282 */     setBoolean("adminOrg", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isPerson() {
/* 289 */     return getBoolean("person");
/*     */   }
/*     */   
/*     */   public void setPerson(boolean item) {
/* 293 */     setBoolean("person", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isParttime() {
/* 300 */     return getBoolean("parttime");
/*     */   }
/*     */   
/*     */   public void setParttime(boolean item) {
/* 304 */     setBoolean("parttime", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOrgNumber() {
/* 311 */     return getString("orgNumber");
/*     */   }
/*     */   
/*     */   public void setOrgNumber(String item) {
/* 315 */     setString("orgNumber", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOrgName() {
/* 322 */     return getString("orgName");
/*     */   }
/*     */   
/*     */   public void setOrgName(String item) {
/* 326 */     setString("orgName", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getOrgParent() {
/* 333 */     return getString("orgParent");
/*     */   }
/*     */   
/*     */   public void setOrgParent(String item) {
/* 337 */     setString("orgParent", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPersonNumber() {
/* 344 */     return getString("personNumber");
/*     */   }
/*     */   
/*     */   public void setPersonNumber(String item) {
/* 348 */     setString("personNumber", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPersonName() {
/* 355 */     return getString("personName");
/*     */   }
/*     */   
/*     */   public void setPersonName(String item) {
/* 359 */     setString("personName", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPersonOrg() {
/* 366 */     return getString("personOrg");
/*     */   }
/*     */   
/*     */   public void setPersonOrg(String item) {
/* 370 */     setString("personOrg", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParttimeNumber() {
/* 377 */     return getString("parttimeNumber");
/*     */   }
/*     */   
/*     */   public void setParttimeNumber(String item) {
/* 381 */     setString("parttimeNumber", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParttimeOrg() {
/* 388 */     return getString("parttimeOrg");
/*     */   }
/*     */   
/*     */   public void setParttimeOrg(String item) {
/* 392 */     setString("parttimeOrg", item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClaimPerson() {
/* 399 */     return getString("claimPerson");
/*     */   }
/*     */   
/*     */   public void setClaimPerson(String item) {
/* 403 */     setString("claimPerson", item);
/*     */   }
/*     */   
/*     */   public BOSObjectType getBOSType() {
/* 407 */     return new BOSObjectType("0DE519B5");
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\AbstractTest2Info.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */