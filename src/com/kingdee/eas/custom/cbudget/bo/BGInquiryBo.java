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
/*     */ public class BGInquiryBo
/*     */ {
/*     */   private String oaBillName;
/*     */   private String oaBillId;
/*     */   private String number;
/*     */   private String applier;
/*     */   private Date bizDate;
/*     */   private String payMode;
/*     */   private String orgUnit;
/*     */   
/*     */   public String getOaBillName() {
/*  24 */     return this.oaBillName;
/*     */   } private String applierCompany; private String costedDept; private String company; private String cause; private String tel; private String prior; private List<BGInquiryEntryBo> bGInquiryEntryBoList; private String oaBillType;
/*     */   public void setOaBillName(String oaBillName) {
/*  27 */     this.oaBillName = oaBillName;
/*     */   }
/*     */   public String getOaBillId() {
/*  30 */     return this.oaBillId;
/*     */   }
/*     */   public void setOaBillId(String oaBillId) {
/*  33 */     this.oaBillId = oaBillId;
/*     */   }
/*     */   public String getNumber() {
/*  36 */     return this.number;
/*     */   }
/*     */   public void setNumber(String number) {
/*  39 */     this.number = number;
/*     */   }
/*     */   public String getApplier() {
/*  42 */     return this.applier;
/*     */   }
/*     */   public void setApplier(String applier) {
/*  45 */     this.applier = applier;
/*     */   }
/*     */   public Date getBizDate() {
/*  48 */     return this.bizDate;
/*     */   }
/*     */   public void setBizDate(Date bizDate) {
/*  51 */     this.bizDate = bizDate;
/*     */   }
/*     */   public String getPayMode() {
/*  54 */     return this.payMode;
/*     */   }
/*     */   public void setPayMode(String payMode) {
/*  57 */     this.payMode = payMode;
/*     */   }
/*     */   public String getOrgUnit() {
/*  60 */     return this.orgUnit;
/*     */   }
/*     */   public void setOrgUnit(String orgUnit) {
/*  63 */     this.orgUnit = orgUnit;
/*     */   }
/*     */   public String getApplierCompany() {
/*  66 */     return this.applierCompany;
/*     */   }
/*     */   public void setApplierCompany(String applierCompany) {
/*  69 */     this.applierCompany = applierCompany;
/*     */   }
/*     */   public String getCostedDept() {
/*  72 */     return this.costedDept;
/*     */   }
/*     */   public void setCostedDept(String costedDept) {
/*  75 */     this.costedDept = costedDept;
/*     */   }
/*     */   public String getCompany() {
/*  78 */     return this.company;
/*     */   }
/*     */   public void setCompany(String company) {
/*  81 */     this.company = company;
/*     */   }
/*     */   public String getCause() {
/*  84 */     return this.cause;
/*     */   }
/*     */   public void setCause(String cause) {
/*  87 */     this.cause = cause;
/*     */   }
/*     */   public String getTel() {
/*  90 */     return this.tel;
/*     */   }
/*     */   public void setTel(String tel) {
/*  93 */     this.tel = tel;
/*     */   }
/*     */   public String getPrior() {
/*  96 */     return this.prior;
/*     */   }
/*     */   public void setPrior(String prior) {
/*  99 */     this.prior = prior;
/*     */   }
/*     */   public List<BGInquiryEntryBo> getBGInquiryEntryBoList() {
/* 102 */     if (this.bGInquiryEntryBoList == null) this.bGInquiryEntryBoList = new ArrayList<BGInquiryEntryBo>(); 
/* 103 */     return this.bGInquiryEntryBoList;
/*     */   }
/*     */   public void setBGInquiryEntryBoList(List<BGInquiryEntryBo> inquiryEntryBoList) {
/* 106 */     this.bGInquiryEntryBoList = inquiryEntryBoList;
/*     */   }
/*     */   public void setOaBillType(String oaBillType) {
/* 109 */     this.oaBillType = oaBillType;
/*     */   }
/*     */   public String getOaBillType() {
/* 112 */     return this.oaBillType;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\bo\BGInquiryBo.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */