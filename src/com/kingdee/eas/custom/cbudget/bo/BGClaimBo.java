/*     */ package com.kingdee.eas.custom.cbudget.bo;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ public class BGClaimBo
/*     */ {
/*     */   private String oaBillName;
/*     */   private String applier;
/*     */   private Date bizDate;
/*     */   private String payMode;
/*     */   private String orgUnit;
/*     */   private String applierCompany;
/*     */   private String costedDept;
/*     */   private String company;
/*     */   private String cause;
/*     */   private String tel;
/*     */   private String prior;
/*     */   private List<BGClaimEntryBo> bGClaimEntryBoList;
/*     */   private String oaBillType;
/*     */   
/*     */   public String getOaBillName() {
/*  35 */     return this.oaBillName;
/*     */   } private String oaBillId; private String number; private String oaInquiryBillId; private String oaInquiryBillNumber; private String oaPrepayBillId; private String oaPrepayBillNumber; private boolean isPrepary; private String supplier; private String carNumber; private String payee; private String payeeBank; private String payeeAccount; private int attachNumber;
/*     */   public void setOaBillName(String oaBillName) {
/*  38 */     this.oaBillName = oaBillName;
/*     */   }
/*     */   public String getOaBillId() {
/*  41 */     return this.oaBillId;
/*     */   }
/*     */   public void setOaBillId(String oaBillId) {
/*  44 */     this.oaBillId = oaBillId;
/*     */   }
/*     */   public String getNumber() {
/*  47 */     return this.number;
/*     */   }
/*     */   public void setNumber(String number) {
/*  50 */     this.number = number;
/*     */   }
/*     */   public String getApplier() {
/*  53 */     return this.applier;
/*     */   }
/*     */   public void setApplier(String applier) {
/*  56 */     this.applier = applier;
/*     */   }
/*     */   public Date getBizDate() {
/*  59 */     return this.bizDate;
/*     */   }
/*     */   public void setBizDate(Date bizDate) {
/*  62 */     this.bizDate = bizDate;
/*     */   }
/*     */   public String getPayMode() {
/*  65 */     return this.payMode;
/*     */   }
/*     */   public void setPayMode(String payMode) {
/*  68 */     this.payMode = payMode;
/*     */   }
/*     */   public String getOrgUnit() {
/*  71 */     return this.orgUnit;
/*     */   }
/*     */   public void setOrgUnit(String orgUnit) {
/*  74 */     this.orgUnit = orgUnit;
/*     */   }
/*     */   public String getApplierCompany() {
/*  77 */     return this.applierCompany;
/*     */   }
/*     */   public void setApplierCompany(String applierCompany) {
/*  80 */     this.applierCompany = applierCompany;
/*     */   }
/*     */   public String getCostedDept() {
/*  83 */     return this.costedDept;
/*     */   }
/*     */   public void setCostedDept(String costedDept) {
/*  86 */     this.costedDept = costedDept;
/*     */   }
/*     */   public String getCompany() {
/*  89 */     return this.company;
/*     */   }
/*     */   public void setCompany(String company) {
/*  92 */     this.company = company;
/*     */   }
/*     */   public String getCause() {
/*  95 */     return this.cause;
/*     */   }
/*     */   public void setCause(String cause) {
/*  98 */     this.cause = cause;
/*     */   }
/*     */   public String getTel() {
/* 101 */     return this.tel;
/*     */   }
/*     */   public void setTel(String tel) {
/* 104 */     this.tel = tel;
/*     */   }
/*     */   public String getPrior() {
/* 107 */     return this.prior;
/*     */   }
/*     */   public void setPrior(String prior) {
/* 110 */     this.prior = prior;
/*     */   }
/*     */   public List<BGClaimEntryBo> getBGClaimEntryBoList() {
/* 113 */     if (this.bGClaimEntryBoList == null) this.bGClaimEntryBoList = new ArrayList<BGClaimEntryBo>(); 
/* 114 */     return this.bGClaimEntryBoList;
/*     */   }
/*     */   public void setBGClaimEntryBoList(List<BGClaimEntryBo> claimEntryBoList) {
/* 117 */     this.bGClaimEntryBoList = claimEntryBoList;
/*     */   }
/*     */   public void setOaBillType(String oaBillType) {
/* 120 */     this.oaBillType = oaBillType;
/*     */   }
/*     */   public String getOaBillType() {
/* 123 */     return this.oaBillType;
/*     */   }
/*     */   public void setOaInquiryBillId(String oaInquiryBillId) {
/* 126 */     this.oaInquiryBillId = oaInquiryBillId;
/*     */   }
/*     */   public String getOaInquiryBillId() {
/* 129 */     return this.oaInquiryBillId;
/*     */   }
/*     */   public void setOaInquiryBillNumber(String oaInquiryBillNumber) {
/* 132 */     this.oaInquiryBillNumber = oaInquiryBillNumber;
/*     */   }
/*     */   public String getOaInquiryBillNumber() {
/* 135 */     return this.oaInquiryBillNumber;
/*     */   }
/*     */   public void setOaPrepayBillId(String oaPrepayBillId) {
/* 138 */     this.oaPrepayBillId = oaPrepayBillId;
/*     */   }
/*     */   public String getOaPrepayBillId() {
/* 141 */     return this.oaPrepayBillId;
/*     */   }
/*     */   public void setOaPrepayBillNumber(String oaPrepayBillNumber) {
/* 144 */     this.oaPrepayBillNumber = oaPrepayBillNumber;
/*     */   }
/*     */   public String getOaPrepayBillNumber() {
/* 147 */     return this.oaPrepayBillNumber;
/*     */   }
/*     */   public void setPrepary(boolean isPrepary) {
/* 150 */     this.isPrepary = isPrepary;
/*     */   }
/*     */   public boolean isPrepary() {
/* 153 */     return this.isPrepary;
/*     */   }
/*     */   public void setSupplier(String supplier) {
/* 156 */     this.supplier = supplier;
/*     */   }
/*     */   public String getSupplier() {
/* 159 */     return this.supplier;
/*     */   }
/*     */   public void setCarNumber(String carNumber) {
/* 162 */     this.carNumber = carNumber;
/*     */   }
/*     */   public String getCarNumber() {
/* 165 */     return this.carNumber;
/*     */   }
/*     */   public void setPayee(String payee) {
/* 168 */     this.payee = payee;
/*     */   }
/*     */   public String getPayee() {
/* 171 */     return this.payee;
/*     */   }
/*     */   public void setPayeeBank(String payeeBank) {
/* 174 */     this.payeeBank = payeeBank;
/*     */   }
/*     */   public String getPayeeBank() {
/* 177 */     return this.payeeBank;
/*     */   }
/*     */   public void setPayeeAccount(String payeeAccount) {
/* 180 */     this.payeeAccount = payeeAccount;
/*     */   }
/*     */   public String getPayeeAccount() {
/* 183 */     return this.payeeAccount;
/*     */   }
/*     */   public void setAttachNumber(int attachNumber) {
/* 186 */     this.attachNumber = attachNumber;
/*     */   }
/*     */   public int getAttachNumber() {
/* 189 */     return this.attachNumber;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\bo\BGClaimBo.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */