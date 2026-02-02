/*     */ package com.kingdee.eas.custom.cbudget.client;
/*     */ 
/*     */ import com.kingdee.bos.ctrl.kdf.table.ICell;
/*     */ import com.kingdee.bos.ctrl.kdf.table.IRow;
/*     */ import com.kingdee.bos.ctrl.kdf.table.KDTable;
/*     */ import com.kingdee.bos.ctrl.kdf.util.style.Styles;
/*     */ import com.kingdee.bos.ui.face.CoreUIObject;
/*     */ import com.kingdee.eas.common.client.SysContext;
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
/*     */ public class PayrollReportUI
/*     */   extends AbstractPayrollReportUI
/*     */ {
public PayrollReportUI() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
/*  33 */   private static final Logger logger = CoreUIObject.getLogger(PayrollReportUI.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  43 */   private RptTableHeader tableHeader = null;
/*     */ 
/*     */   
/*     */   public void onLoad() throws Exception {
/*  47 */     super.onLoad();
/*     */     
/*  49 */     this.btnSearch.setEnabled(true);
/*     */     
/*  51 */     this.tblMain.checkParsed();
/*  52 */     this.tblMain.removeColumns();
/*  53 */     this.tableHeader = constructTableHeader();
/*  54 */     KDTableUtil.setHeader(this.tableHeader, this.tblMain);
/*     */     
/*  56 */     this.tblMain.checkParsed();
/*  57 */     this.tblMain.getSelectManager().setSelectMode(10);
/*  58 */     this.tblMain.setEditable(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionSearch_actionPerformed(ActionEvent e) throws Exception {
/*  63 */     this.tblMain.removeRows();
/*  64 */     setTableStateRow();
/*  65 */     insertRows(getRowSet(), this.tblMain);
/*  66 */     endDataFill();
/*     */   }
/*     */   
/*     */   private void endDataFill() {
/*  70 */     this.tblMain.setRefresh(true);
/*  71 */     this.tblMain.revalidate();
/*     */     
/*  73 */     this.tblMain.getGroupManager().setTotalize(true);
/*  74 */     this.tblMain.getGroupManager().group();
/*     */   }
/*     */   
/*     */   public void insertRows(IRowSet rs, KDTable table) throws SQLException {
/*  78 */     if (rs == null || rs.size() == 0)
/*     */       return; 
/*  80 */     IRow row = null;
/*  81 */     int rowIndex = 0;
/*  82 */     while (rs.next()) {
/*  83 */       row = this.tblMain.addRow(rowIndex++);
/*  84 */       for (int i = 0, size = this.tableHeader.getColumnCount(); i < size; i++) {
/*  85 */         String fld = this.tableHeader.getColumn(i).getName();
/*  86 */         row.getCell(fld).setValue(rs.getObject(fld));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public IRowSet getRowSet() throws Exception {
/*  93 */     String companyId = SysContext.getSysContext().getCurrentFIUnit().getId().toString();
/*     */     
/*  95 */     java.sql.Date fromDate = null;
/*  96 */     if (this.kDDatePickerFrom.getValue() != null) {
/*  97 */       fromDate = DateUtil.convertSqlDate((Date)this.kDDatePickerFrom.getValue());
/*     */     }
/*  99 */     java.sql.Date toDate = null;
/* 100 */     if (this.kDDatePickerTo.getValue() != null) {
/* 101 */       toDate = DateUtil.convertSqlDate((Date)this.kDDatePickerTo.getValue());
/*     */     }
/*     */     
/* 104 */     StringBuilder builder = new StringBuilder();
/* 105 */     builder.append(" select FNUMBER as number, CFOABILLNUMBER as oaBillNumber, CFPAYEE as payee, CFPAYEEBANK as payeeBank, CFPAYEEACCOUNT as payeeAccount, CFAMTNOCTRIP as totalAmount, FCREATETIME as createdTime from t_bc_bizaccountbill where CFOAFLOWTYPE not in ('06','07') and FCompanyID=? ");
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
/* 116 */     List<Object> paramArray = new ArrayList();
/* 117 */     paramArray.add(companyId);
/* 118 */     if (fromDate != null) {
/* 119 */       builder.append("and FCREATETIME >= ? ");
/* 120 */       paramArray.add(fromDate);
/*     */     } 
/* 122 */     if (toDate != null) {
/* 123 */       builder.append("and FCREATETIME <= ? ");
/* 124 */       paramArray.add(toDate);
/*     */     } 
/* 126 */     builder.append("order by FCREATETIME desc");
/*     */     
/* 128 */     return FMIsqlFacadeFactory.getRemoteInstance().executeQuery(builder.toString(), paramArray.toArray());
/*     */   }
/*     */   
/*     */   protected void setTableStateRow() {
/* 132 */     this.tblMain.getGroupManager().setGroup(true);
/* 133 */     this.tblMain.getGroupManager().setTotalize(true);
/* 134 */     IRow totalRow = this.tblMain.getGroupManager().getStatRowTemplate(-1);
/* 135 */     totalRow.getStyleAttributes().setBackground(Color.yellow);
/* 136 */     totalRow.getCell("number").setValue("合计");
/* 137 */     totalRow.getCell("number").getStyleAttributes().setBackground(Color.yellow);
/*     */     
/* 139 */     String[] cols = { "totalAmount" }; byte b; int i; String[] arrayOfString1;
/* 140 */     for (i = (arrayOfString1 = cols).length, b = 0; b < i; ) { String colName = arrayOfString1[b];
/* 141 */       ICell cell4Total = totalRow.getCell(colName);
/* 142 */       if (cell4Total != null) {
/* 143 */         cell4Total.getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.RIGHT);
/* 144 */         cell4Total.getStyleAttributes().setNumberFormat("#,##0.00");
/* 145 */         cell4Total.getStyleAttributes().setBackground(Color.yellow);
/* 146 */         cell4Total.setExpressions("SUM");
/*     */       } 
/*     */       b++; }
/*     */   
/*     */   }
/*     */   class Field { String name;
/*     */     public String getName() {
/* 153 */       return this.name;
/*     */     }
/*     */     String label;
/*     */     public String getLabel() {
/* 157 */       return this.label;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Field(String name, String label) {
/* 164 */       this.name = name;
/* 165 */       this.label = label;
/*     */     } }
/*     */ 
/*     */   
/*     */   private RptTableHeader constructTableHeader() {
/* 170 */     List<Field> fields = new ArrayList<Field>();
/* 171 */     fields.add(new Field("number", "单据编号"));
/* 172 */     fields.add(new Field("oaBillNumber", "OA的单据编号"));
/* 173 */     fields.add(new Field("payee", "收款人/单位"));
/* 174 */     fields.add(new Field("payeeBank", "收款银行"));
/* 175 */     fields.add(new Field("payeeAccount", "收款账号"));
/* 176 */     fields.add(new Field("totalAmount", "单据总金额"));
/* 177 */     fields.add(new Field("createdTime", "制单时间"));
/*     */     
/* 179 */     RptTableHeader header = new RptTableHeader();
/* 180 */     RptTableColumn col = null;
/* 181 */     String[][] labels = new String[1][fields.size()];
/* 182 */     for (int i = 0; i < fields.size(); i++) {
/* 183 */       Field fld = fields.get(i);
/* 184 */       col = new RptTableColumn(fld.getName());
/* 185 */       if ("number".equals(fld.getName())) {
/* 186 */         col.setWidth(150);
/* 187 */       } else if ("oaBillNumber".equals(fld.getName())) {
/* 188 */         col.setWidth(150);
/* 189 */       } else if ("payee".equals(fld.getName())) {
/* 190 */         col.setWidth(150);
/* 191 */       } else if ("payeeAccount".equals(fld.getName())) {
/* 192 */         col.setWidth(150);
/* 193 */       } else if ("totalAmount".equals(fld.getName())) {
/*     */         
/* 195 */         col.setAligment(2);
/* 196 */         col.setWidth(150);
/* 197 */         col.setFormatPattern("##,##0.00");
/* 198 */       } else if ("createdTime".equals(fld.getName())) {
/* 199 */         col.setWidth(150);
/*     */       } 
/* 201 */       header.addColumn(col);
/* 202 */       labels[0][i] = fld.getLabel();
/*     */     } 
/* 204 */     header.setLabels((Object[][])labels, true);
/* 205 */     return header;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\PayrollReportUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */