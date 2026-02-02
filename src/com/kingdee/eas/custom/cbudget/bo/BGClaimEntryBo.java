/*     */ package com.kingdee.eas.custom.cbudget.bo;
/*     */ 
/*     */ import java.math.BigDecimal;
/*     */ import java.util.Date;
/*     */ 
/*     */ public class BGClaimEntryBo {
/*     */   private String expenseType;
/*     */   private String purpose;
/*     */   private String costCenter;
/*     */   private String company;
/*     */   private String currency;
/*     */   private BigDecimal exchangeRate;
/*     */   private String comment;
/*     */   private Date happenTime;
/*     */   private Date billingDate;
/*     */   private BigDecimal amountWithoutTax;
/*     */   private BigDecimal taxRate;
/*     */   private BigDecimal tax;
/*     */   private String person;
/*     */   private String fapiao;
/*     */   private String invoiceType;
/*     */   
/*     */   public String getInvoiceType() {
	/*  23 */     return this.invoiceType;
	/*     */   }
	/*     */   public void setInvoiceType(String invoiceType_) {
	/*  26 */     this.invoiceType = invoiceType_;
	/*     */   }

/*     */   public String getExpenseType() {
/*  23 */     return this.expenseType;
/*     */   }
/*     */   public void setExpenseType(String expenseType) {
/*  26 */     this.expenseType = expenseType;
/*     */   }
/*     */   public String getPurpose() {
/*  29 */     return this.purpose;
/*     */   }
/*     */   public void setPurpose(String purpose) {
/*  32 */     this.purpose = purpose;
/*     */   }
/*     */   public String getCostCenter() {
/*  35 */     return this.costCenter;
/*     */   }
/*     */   public void setCostCenter(String costCenter) {
/*  38 */     this.costCenter = costCenter;
/*     */   }
/*     */   public String getCompany() {
/*  41 */     return this.company;
/*     */   }
/*     */   public void setCompany(String company) {
/*  44 */     this.company = company;
/*     */   }
/*     */   public String getCurrency() {
/*  47 */     return this.currency;
/*     */   }
/*     */   public void setCurrency(String currency) {
/*  50 */     this.currency = currency;
/*     */   }
/*     */   public BigDecimal getExchangeRate() {
/*  53 */     return this.exchangeRate;
/*     */   }
/*     */   public void setExchangeRate(BigDecimal exchangeRate) {
/*  56 */     this.exchangeRate = exchangeRate;
/*     */   }
/*     */   public String getComment() {
/*  59 */     return this.comment;
/*     */   }
/*     */   public void setComment(String comment) {
/*  62 */     this.comment = comment;
/*     */   }
/*     */   public Date getHappenTime() {
/*  65 */     return this.happenTime;
/*     */   }
/*     */   public void setHappenTime(Date happenTime) {
/*  68 */     this.happenTime = happenTime;
/*     */   }
/*     */   public Date getBillingDate() {
/*  71 */     return this.billingDate;
/*     */   }
/*     */   public void setBillingDate(Date billingDate) {
/*  74 */     this.billingDate = billingDate;
/*     */   }
/*     */   public BigDecimal getAmountWithoutTax() {
/*  77 */     return this.amountWithoutTax;
/*     */   }
/*     */   public void setAmountWithoutTax(BigDecimal amountWithoutTax) {
/*  80 */     this.amountWithoutTax = amountWithoutTax;
/*     */   }
/*     */   public BigDecimal getTaxRate() {
/*  83 */     return this.taxRate;
/*     */   }
/*     */   public void setTaxRate(BigDecimal taxRate) {
/*  86 */     this.taxRate = taxRate;
/*     */   }
/*     */   public void setTax(BigDecimal tax) {
/*  89 */     this.tax = tax;
/*     */   }
/*     */   public BigDecimal getTax() {
/*  92 */     return this.tax;
/*     */   }
/*     */   public void setPerson(String person) {
/*  95 */     this.person = person;
/*     */   }
/*     */   public String getPerson() {
/*  98 */     return this.person;
/*     */   }
/*     */   public void setFapiao(String fapiao) {
/* 101 */     this.fapiao = fapiao;
/*     */   }
/*     */   public String getFapiao() {
/* 104 */     return this.fapiao;
/*     */   }
/*     */ }
