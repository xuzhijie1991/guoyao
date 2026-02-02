/*     */ package com.kingdee.eas.custom.cbudget.client;
/*     */ 
/*     */ import com.kingdee.bos.ctrl.kdf.table.ICell;
/*     */ import com.kingdee.bos.ctrl.kdf.table.IRow;
/*     */ import com.kingdee.bos.ctrl.kdf.table.KDTable;
/*     */ import com.kingdee.bos.ctrl.kdf.util.style.Styles;
/*     */ import com.kingdee.bos.metadata.entity.EntityViewInfo;
/*     */ import com.kingdee.bos.metadata.entity.FilterInfo;
/*     */ import com.kingdee.bos.metadata.entity.FilterItemInfo;
/*     */ import com.kingdee.bos.metadata.query.util.CompareType;
/*     */ import com.kingdee.bos.ui.face.CoreUIObject;
/*     */ import com.kingdee.eas.basedata.master.account.AccountViewInfo;
/*     */ import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
/*     */ import com.kingdee.eas.custom.cbudget.util.DateUtil;
/*     */ import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
/*     */ import com.kingdee.eas.framework.report.util.KDTableUtil;
/*     */ import com.kingdee.eas.framework.report.util.RptTableColumn;
/*     */ import com.kingdee.eas.framework.report.util.RptTableHeader;
/*     */ import com.kingdee.jdbc.rowset.IRowSet;
/*     */ import java.awt.Color;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
import java.util.Date;
/*     */ import java.util.List;
import org.apache.log4j.Logger;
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
/*     */ public class DetailAccountReportUI
/*     */   extends AbstractDetailAccountReportUI
/*     */ {
/*  43 */   private static final Logger logger = CoreUIObject.getLogger(DetailAccountReportUI.class);
/*  44 */   private String ALL_CURRENCY = "(所有币别)";
/*     */ 
/*     */ 
/*     */   
/*     */   private RptTableHeader tableHeader;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DetailAccountReportUI() throws Exception {
/*  54 */     this.tableHeader = null;
/*     */   }
/*     */   
/*     */   public void onLoad() throws Exception {
/*  58 */     super.onLoad();
/*     */     
/*  60 */     this.btnSearch.setEnabled(true);
/*     */     
/*  62 */     this.kDComboBoxCurrency.addItems(new Object[] { this.ALL_CURRENCY, "人民币", "美元", "港币" });
/*     */     
/*  64 */     this.tblMain.checkParsed();
/*  65 */     this.tblMain.removeColumns();
/*  66 */     this.tableHeader = constructTableHeader();
/*  67 */     KDTableUtil.setHeader(this.tableHeader, this.tblMain);
/*     */     
/*  69 */     this.tblMain.checkParsed();
/*  70 */     this.tblMain.getSelectManager().setSelectMode(10);
/*  71 */     this.tblMain.setEditable(false);
/*     */     
/*  73 */     EntityViewInfo view = new EntityViewInfo();
/*  74 */     FilterInfo filterInfo = new FilterInfo();
/*  75 */     filterInfo.getFilterItems().add(new FilterItemInfo("companyID.id", "00000000-0000-0000-0000-000000000000CCE7AED4", CompareType.EQUALS));
/*  76 */     view.setFilter(filterInfo);
/*  77 */     this.kDBizPromptBoxACFrom.setEntityViewInfo(view);
/*  78 */     this.kDBizPromptBoxACTo.setEntityViewInfo(view);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionSearch_actionPerformed(ActionEvent e) throws Exception {
/*  83 */     this.tblMain.removeRows();
/*  84 */     setTableStateRow();
/*  85 */     insertRows(getRowSet(), this.tblMain);
/*  86 */     endDataFill();
/*     */   }
/*     */   
/*     */   private void endDataFill() {
/*  90 */     this.tblMain.setRefresh(true);
/*  91 */     this.tblMain.revalidate();
/*     */     
/*  93 */     this.tblMain.getGroupManager().setTotalize(true);
/*  94 */     this.tblMain.getGroupManager().group();
/*     */   }
/*     */   
/*     */   public void insertRows(IRowSet rs, KDTable table) throws SQLException {
/*  98 */     if (rs == null || rs.size() == 0)
/*     */       return; 
/* 100 */     IRow row = null;
/* 101 */     int rowIndex = 0;
/* 102 */     while (rs.next()) {
/* 103 */       row = this.tblMain.addRow(rowIndex++);
/* 104 */       for (int i = 0, size = this.tableHeader.getColumnCount(); i < size; i++) {
/* 105 */         String fld = this.tableHeader.getColumn(i).getName();
/*     */         
/* 107 */         if (i == 1) {
/* 108 */           Date date = rs.getDate(fld);
/* 109 */           int year = DateUtil.getYear(date);
/* 110 */           row.getCell(fld).setValue(Integer.valueOf(year));
/*     */         }
/* 112 */         else if (i == 2) {
/* 113 */           Date date = rs.getDate(fld);
/* 114 */           int month = DateUtil.getMonth(date);
/* 115 */           row.getCell(fld).setValue(Integer.valueOf(month));
/*     */         }
/* 117 */         else if (i == 3) {
/* 118 */           Date date = rs.getDate(fld);
/* 119 */           int day = DateUtil.getDay(date);
/* 120 */           row.getCell(fld).setValue(Integer.valueOf(day));
/*     */         } else {
/* 122 */           row.getCell(fld).setValue(rs.getObject(fld));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public IRowSet getRowSet() throws Exception {
/* 130 */     java.sql.Date fromDate = null;
/* 131 */     if (this.kDDatePickerFrom.getValue() != null) {
/* 132 */       fromDate = DateUtil.convertSqlDate((Date)this.kDDatePickerFrom.getValue());
/*     */     }
/* 134 */     java.sql.Date toDate = null;
/* 135 */     if (this.kDDatePickerTo.getValue() != null) {
/* 136 */       toDate = DateUtil.convertSqlDate((Date)this.kDDatePickerTo.getValue());
/*     */     }
/* 138 */     CompanyOrgUnitInfo company = null;
/* 139 */     if (this.kDBizPromptCompany.getValue() != null) {
/* 140 */       company = (CompanyOrgUnitInfo)this.kDBizPromptCompany.getValue();
/*     */     }
/* 142 */     AccountViewInfo fromAc = null;
/* 143 */     if (this.kDBizPromptBoxACFrom.getValue() != null) {
/* 144 */       fromAc = (AccountViewInfo)this.kDBizPromptBoxACFrom.getValue();
/*     */     }
/* 146 */     AccountViewInfo toAc = null;
/* 147 */     if (this.kDBizPromptBoxACTo.getValue() != null) {
/* 148 */       toAc = (AccountViewInfo)this.kDBizPromptBoxACTo.getValue();
/*     */     }
/* 150 */     String currencyDesc = this.ALL_CURRENCY;
/* 151 */     if (this.kDComboBoxCurrency.getSelectedItem() != null && !"".equals(this.kDComboBoxCurrency.getSelectedItem())) {
/* 152 */       currencyDesc = this.kDComboBoxCurrency.getSelectedItem().toString();
/*     */     }
/*     */     
/* 155 */     StringBuilder builder = new StringBuilder();
/* 156 */     builder.append(" select voucher.FBookedDate as bookdate1,  voucher.FBookedDate as bookdate2, voucher.FBookedDate as bookdate3, voucher.fbizdate as bizdate1, voucher.fbizdate as bizdate2, voucher.fbizdate as bizdate3, voucher.fnumber as number, accView.Fnumber as accnumber, accView.FLongName_L2 as accname, voucherEntry.Fdescription as description, currency.fname_l2 as currency, case when assistRecord.FID is null then (  \t\t((case voucherEntry.FEntryDC when 1 then voucherEntry.FOriginalAmount else 0 end)   \t\t- (case voucherEntry.FEntryDC when 0 then voucherEntry.FOriginalAmount else 0 end))  \t) else (  \t\t((case voucherEntry.FEntryDC when 1 then assistRecord.FOriginalAmount else 0 end)   \t\t- (case voucherEntry.FEntryDC when 0 then assistRecord.FOriginalAmount else 0 end))  \t) end as originalAmount,  case when assistRecord.FID is null then (  \t\t((case voucherEntry.FEntryDC when 1 then voucherEntry.FLocalAmount else 0 end)   \t\t- (case voucherEntry.FEntryDC when 0 then voucherEntry.FLocalAmount else 0 end))  \t) else (  \t\t((case voucherEntry.FEntryDC when 1 then assistRecord.FLocalAmount else 0 end)   \t\t- (case voucherEntry.FEntryDC when 0 then assistRecord.FLocalAmount else 0 end))  \t) end as localAmount,  customer.fname_l2 as customername,  supplier.fname_l2 as suppliername,  accountBanks.Fname_L2 as accbankname,  costCenter.Fname_L2 as costCentername,  person.fname_l2 as personname,  bank.fname_l2 as bankname,  innerAccount.Fname_L2 as inneraccname, asstActType1.Fname_L2 as asst1name, asstActType2.Fname_L2 as asst2name, asstActType3.Fname_L2 as asst3name, asstActType4.Fname_L2 as asst4name, asstActType5.Fname_L2 as asst5name,  asstActType6.Fname_L2 as asst6name, asstActType7.Fname_L2 as asst7name,  asstActType8.Fname_L2 as asst8name,  asstActType9.Fname_L2 as asst9name,  company.Fname_L2 as company  from T_GL_VoucherEntry voucherEntry inner join T_GL_Voucher voucher on (voucherEntry.fbillid = voucher.fid) inner join T_Org_Company company on (voucher.FCOMPANYID = company.fid) inner join T_BD_AccountView accView on (voucherEntry.Faccountid = accView.Fid) inner join t_bd_currency currency on (voucherEntry.Fcurrencyid = currency.fid) left join T_GL_VoucherAssistRecord assistRecord on (voucherEntry.fid = assistRecord.Fentryid) left join T_BD_AssistantHG assistHG on (assistRecord.Fassgrpid = assistHG.Fid) left join T_BD_CUSTOMER customer on (assistHG.Fcustomerid = customer.fid) left join T_BD_SUPPLIER supplier on (assistHG.Fproviderid = supplier.fid) left join T_BD_AccountBanks accountBanks on (assistHG.FBankAccountID = accountBanks.Fid) left join T_ORG_CostCenter costCenter on (assistHG.FCostOrgID = costCenter.Fid) left join T_BD_Person person on (assistHG.FPersonID = person.fid) left join T_BD_Bank bank on (assistHG.FRegionID = bank.fid) left join T_FS_InnerAccount innerAccount on (assistHG.FInnerAccountId = innerAccount.Fid) left join T_BD_GeneralAsstActType asstActType1 on (assistHG.FGeneralAssActType1ID = asstActType1.Fid) left join T_BD_GeneralAsstActType asstActType2 on (assistHG.FGeneralAssActType2ID = asstActType2.Fid) left join T_BD_GeneralAsstActType asstActType3 on (assistHG.FGeneralAssActType3ID = asstActType3.Fid) left join T_BD_GeneralAsstActType asstActType4 on (assistHG.FGeneralAssActType4ID = asstActType4.Fid) left join T_BD_GeneralAsstActType asstActType5 on (assistHG.FGeneralAssActType5ID = asstActType5.Fid) left join T_BD_GeneralAsstActType asstActType6 on (assistHG.FGeneralAssActType6ID = asstActType6.Fid) left join T_BD_GeneralAsstActType asstActType7 on (assistHG.FGeneralAssActType7ID = asstActType7.Fid) left join T_BD_GeneralAsstActType asstActType8 on (assistHG.FGeneralAssActType8ID = asstActType8.Fid) left join T_BD_GeneralAsstActType asstActType9 on (assistHG.FGeneralAssActType9ID = asstActType9.Fid) where voucher.FBizStatus in (1,3,5) ");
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
/*     */ 
/*     */     
/* 227 */     List<Object> paramArray = new ArrayList();
/* 228 */     if (fromDate != null) {
/* 229 */       builder.append(" and voucher.FBookedDate >= ? ");
/* 230 */       paramArray.add(fromDate);
/*     */     } 
/* 232 */     if (toDate != null) {
/* 233 */       builder.append(" and voucher.FBookedDate <= ? ");
/* 234 */       paramArray.add(toDate);
/*     */     } 
/* 236 */     if (company != null) {
/* 237 */       builder.append(" and voucher.FCOMPANYID = ? ");
/* 238 */       paramArray.add(company.getId().toString());
/*     */     } 
/* 240 */     if (fromAc != null) {
/* 241 */       builder.append(" and accView.fnumber >= ? ");
/* 242 */       paramArray.add(fromAc.getNumber());
/*     */     } 
/* 244 */     if (toAc != null) {
/* 245 */       builder.append(" and accView.fnumber <= ? ");
/* 246 */       paramArray.add(toAc.getNumber());
/*     */     } 
/* 248 */     if (!this.ALL_CURRENCY.equals(currencyDesc)) {
/* 249 */       builder.append(" and currency.fid=(select fid from T_BD_Currency where FName_L2=?) ");
/* 250 */       paramArray.add(currencyDesc);
/*     */     } 
/* 252 */     builder.append(" order by voucher.FCOMPANYID,accView.Fnumber, voucher.FBookedDate, voucherEntry.FBillID desc");
/*     */     
/* 254 */     return FMIsqlFacadeFactory.getRemoteInstance().executeQuery(builder.toString(), paramArray.toArray());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setTableStateRow() {
/* 259 */     this.tblMain.getGroupManager().setGroup(true);
/* 260 */     this.tblMain.getGroupManager().setTotalize(true);
/* 261 */     IRow totalRow = this.tblMain.getGroupManager().getStatRowTemplate(-1);
/* 262 */     totalRow.getStyleAttributes().setBackground(Color.yellow);
/* 263 */     totalRow.getCell("company").setValue("合计");
/* 264 */     totalRow.getCell("company").getStyleAttributes().setBackground(Color.yellow);
/*     */     
/* 266 */     String[] cols = { "originalAmount", "localAmount" }; byte b; int i; String[] arrayOfString1;
/* 267 */     for (i = (arrayOfString1 = cols).length, b = 0; b < i; ) { String colName = arrayOfString1[b];
/* 268 */       ICell cell4Total = totalRow.getCell(colName);
/* 269 */       if (cell4Total != null) {
/* 270 */         cell4Total.getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.RIGHT);
/* 271 */         cell4Total.getStyleAttributes().setNumberFormat("#,##0.00");
/* 272 */         cell4Total.getStyleAttributes().setBackground(Color.yellow);
/* 273 */         cell4Total.setExpressions("SUM");
/*     */       } 
/*     */       b++; }
/*     */   
/*     */   }
/*     */   class Field { String name;
/*     */     public String getName() {
/* 280 */       return this.name;
/*     */     }
/*     */     String label;
/*     */     public String getLabel() {
/* 284 */       return this.label;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Field(String name, String label) {
/* 291 */       this.name = name;
/* 292 */       this.label = label;
/*     */     } }
/*     */ 
/*     */   
/*     */   private RptTableHeader constructTableHeader() {
/* 297 */     List<Field> subFields = new ArrayList<Field>();
/*     */     try {
/* 299 */       StringBuilder builder = new StringBuilder();
/* 300 */       builder.append(" select aat.fname_l2 from T_BD_AsstActType aat where aat.frealtiondataobject='T_BD_GeneralAsstActType' order by aat.fmappingfieldname");
/*     */       
/* 302 */       IRowSet tableHeader = FMIsqlFacadeFactory.getRemoteInstance().executeQuery(builder.toString(), new Object[0]);
/* 303 */       int j = 1;
/* 304 */       while (tableHeader.next()) {
/* 305 */         if (tableHeader.getObject(1) != null) {
/* 306 */           String returnvalue = tableHeader.getObject(1).toString();
/* 307 */           if (!"预览项目".equals(returnvalue) && 
/* 308 */             !"预留项目1".equals(returnvalue) && 
/* 309 */             !"预留项目2".equals(returnvalue) && 
/* 310 */             !"预留项目3".equals(returnvalue) && 
/* 311 */             !"预留项目4".equals(returnvalue)) {
/* 312 */             subFields.add(new Field("asst" + j + "name", returnvalue));
/*     */           }
/*     */         } 
/* 315 */         j++;
/*     */       } 
/* 317 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 321 */     List<Field> fields = new ArrayList<Field>();
/* 322 */     fields.add(new Field("company", "公司"));
/* 323 */     fields.add(new Field("bookdate1", "入账年"));
/* 324 */     fields.add(new Field("bookdate2", "入账月"));
/* 325 */     fields.add(new Field("bookdate3", "入账日"));
/*     */ 
/*     */ 
/*     */     
/* 329 */     fields.add(new Field("number", "凭证号"));
/* 330 */     fields.add(new Field("accnumber", "账户"));
/* 331 */     fields.add(new Field("accname", "账户说明"));
/* 332 */     fields.add(new Field("description", "摘要"));
/* 333 */     fields.add(new Field("currency", "币种"));
/* 334 */     fields.add(new Field("originalAmount", "借-贷(原币)"));
/* 335 */     fields.add(new Field("localAmount", "借-贷(本位币)"));
/*     */ 
/*     */ 
/*     */     
/* 339 */     fields.add(new Field("suppliername", "供应商"));
/* 340 */     fields.add(new Field("accbankname", "银行账户"));
/* 341 */     fields.add(new Field("costCentername", "成本中心"));
/* 342 */     fields.add(new Field("personname", "职员"));
/* 343 */     fields.add(new Field("bankname", "金融机构"));
/*     */     
/* 345 */     fields.addAll(subFields);
/*     */     
/* 347 */     RptTableHeader header = new RptTableHeader();
/* 348 */     RptTableColumn col = null;
/* 349 */     String[][] labels = new String[1][fields.size()];
/* 350 */     for (int i = 0; i < fields.size(); i++) {
/* 351 */       Field fld = fields.get(i);
/* 352 */       col = new RptTableColumn(fld.getName());
/* 353 */       if ("originalAmount".equals(fld.getName())) {
/*     */         
/* 355 */         col.setAligment(2);
/* 356 */         col.setWidth(150);
/* 357 */         col.setFormatPattern("##,##0.00");
/* 358 */       } else if ("localAmount".equals(fld.getName())) {
/*     */         
/* 360 */         col.setAligment(2);
/* 361 */         col.setWidth(150);
/* 362 */         col.setFormatPattern("##,##0.00");
/*     */       } 
/* 364 */       header.addColumn(col);
/* 365 */       labels[0][i] = fld.getLabel();
/*     */     } 
/* 367 */     header.setLabels((Object[][])labels, true);
/* 368 */     return header;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\DetailAccountReportUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */