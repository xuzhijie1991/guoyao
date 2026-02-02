/*      */ package com.kingdee.eas.custom.cbudget.client;
/*      */ 
/*      */ import com.kingdee.bos.ctrl.kdf.table.ICell;
/*      */ import com.kingdee.bos.ctrl.kdf.table.IRow;
/*      */ import com.kingdee.bos.ctrl.kdf.table.KDTable;
/*      */ import com.kingdee.bos.ctrl.kdf.util.style.Styles;
/*      */ import com.kingdee.bos.ui.face.CoreUIObject;
/*      */ import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
/*      */ import com.kingdee.eas.custom.cbudget.util.CustomException;
/*      */ import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
/*      */ import com.kingdee.eas.framework.report.util.KDTableUtil;
/*      */ import com.kingdee.eas.framework.report.util.RptTableColumn;
/*      */ import com.kingdee.eas.framework.report.util.RptTableHeader;
/*      */ import com.kingdee.jdbc.rowset.IRowSet;
/*      */ import com.kingdee.util.NumericExceptionSubItem;
/*      */ import java.awt.Color;
/*      */ import java.awt.event.ActionEvent;
/*      */ import java.math.BigDecimal;
/*      */ import java.sql.SQLException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
import org.apache.log4j.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ThreeFundsReportUI
/*      */   extends AbstractThreeFundsReportUI
/*      */ {
public ThreeFundsReportUI() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
/*   40 */   private static final Logger logger = CoreUIObject.getLogger(ThreeFundsReportUI.class);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*   49 */   private RptTableHeader tableHeader = null;
/*      */ 
/*      */   
/*      */   public void onLoad() throws Exception {
/*   53 */     super.onLoad();
/*      */     
/*   55 */     this.btnSearch.setEnabled(true);
/*      */     
/*   57 */     this.tblMain.checkParsed();
/*   58 */     this.tblMain.removeColumns();
/*   59 */     this.tableHeader = constructTableHeader();
/*   60 */     KDTableUtil.setHeader(this.tableHeader, this.tblMain);
/*      */     
/*   62 */     this.tblMain.checkParsed();
/*   63 */     this.tblMain.getSelectManager().setSelectMode(10);
/*   64 */     this.tblMain.setEditable(false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void actionSearch_actionPerformed(ActionEvent e) throws Exception {
/*   69 */     this.tblMain.removeRows();
/*      */     
/*   71 */     insertRows(getRowSet(), this.tblMain);
/*   72 */     endDataFill();
/*      */   }
/*      */   
/*      */   private void endDataFill() {
/*   76 */     this.tblMain.setRefresh(true);
/*   77 */     this.tblMain.revalidate();
/*      */     
/*   79 */     setTotal();
/*   80 */     this.tblMain.getGroupManager().setTotalize(true);
/*   81 */     this.tblMain.getGroupManager().group();
/*   82 */     updateTotal();
/*      */   }
/*      */   
/*      */   protected void updateTotal() {
/*   86 */     IRow totalRow = this.tblMain.getRow(this.tblMain.getRowCount() - 1);
/*      */     
/*   88 */     String[] cols = { "totalAmtFee1", "totalAmtFee2", "totalAmtFee3", 
/*   89 */         "month1Fee1", "month1Fee2", "month1Fee3", 
/*   90 */         "month2Fee1", "month2Fee2", "month2Fee3", 
/*   91 */         "month3Fee1", "month3Fee2", "month3Fee3", 
/*   92 */         "month4Fee1", "month4Fee2", "month4Fee3", 
/*   93 */         "month5Fee1", "month5Fee2", "month5Fee3", 
/*   94 */         "month6Fee1", "month6Fee2", "month6Fee3", 
/*   95 */         "month7Fee1", "month7Fee2", "month7Fee3", 
/*   96 */         "month8Fee1", "month8Fee2", "month8Fee3", 
/*   97 */         "month9Fee1", "month9Fee2", "month9Fee3", 
/*   98 */         "month10Fee1", "month10Fee2", "month10Fee3", 
/*   99 */         "month11Fee1", "month11Fee2", "month11Fee3", 
/*  100 */         "month12Fee1", "month12Fee2", "month12Fee3" }; byte b;
/*      */     int i;
/*      */     String[] arrayOfString1;
/*  103 */     for (i = (arrayOfString1 = cols).length, b = 0; b < i; ) { String colName = arrayOfString1[b];
/*  104 */       ICell cell4Total = totalRow.getCell(colName);
/*  105 */       if (cell4Total != null && cell4Total.getValue() instanceof BigDecimal)
/*  106 */         cell4Total.setValue(((BigDecimal)cell4Total.getValue()).divide(new BigDecimal(2), 4)); 
/*      */       b++; }
/*      */   
/*      */   }
/*      */   
/*      */   protected void setTotal() {
/*  112 */     this.tblMain.getGroupManager().setGroup(true);
/*  113 */     this.tblMain.getGroupManager().setTotalize(true);
/*  114 */     IRow totalRow = this.tblMain.getGroupManager().getStatRowTemplate(-1);
/*  115 */     totalRow.getStyleAttributes().setBackground(Color.yellow);
/*  116 */     totalRow.getCell("company").setValue("合计");
/*  117 */     totalRow.getCell("company").getStyleAttributes().setBackground(Color.yellow);
/*      */     
/*  119 */     String[] cols = { "totalAmtFee1", "totalAmtFee2", "totalAmtFee3", 
/*  120 */         "month1Fee1", "month1Fee2", "month1Fee3", 
/*  121 */         "month2Fee1", "month2Fee2", "month2Fee3", 
/*  122 */         "month3Fee1", "month3Fee2", "month3Fee3", 
/*  123 */         "month4Fee1", "month4Fee2", "month4Fee3", 
/*  124 */         "month5Fee1", "month5Fee2", "month5Fee3", 
/*  125 */         "month6Fee1", "month6Fee2", "month6Fee3", 
/*  126 */         "month7Fee1", "month7Fee2", "month7Fee3", 
/*  127 */         "month8Fee1", "month8Fee2", "month8Fee3", 
/*  128 */         "month9Fee1", "month9Fee2", "month9Fee3", 
/*  129 */         "month10Fee1", "month10Fee2", "month10Fee3", 
/*  130 */         "month11Fee1", "month11Fee2", "month11Fee3", 
/*  131 */         "month12Fee1", "month12Fee2", "month12Fee3" }; byte b; int i;
/*      */     String[] arrayOfString1;
/*  133 */     for (i = (arrayOfString1 = cols).length, b = 0; b < i; ) { String colName = arrayOfString1[b];
/*  134 */       ICell cell4Total = totalRow.getCell(colName);
/*  135 */       if (cell4Total != null) {
/*  136 */         cell4Total.getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.RIGHT);
/*  137 */         cell4Total.getStyleAttributes().setNumberFormat("#,##0.00");
/*  138 */         cell4Total.getStyleAttributes().setBackground(Color.yellow);
/*  139 */         cell4Total.setExpressions("SUM");
/*      */       } 
/*      */       b++; }
/*      */   
/*      */   }
/*      */   
/*      */   class DataModel {
/*      */     public String companyId;
/*      */     public String companyName;
/*      */     public String adminOrgId;
/*      */     public String adminOrgName;
/*      */     public String personId;
/*      */     public String personName;
/*      */     public String accViewNumber;
/*      */     public int periodYear;
/*      */     public int periodNumber;
/*      */     public BigDecimal debitAmount; }
/*      */   
/*      */   class LineModel {
/*  158 */     public List<ThreeFundsReportUI.DataModel> dataModelList = new ArrayList<ThreeFundsReportUI.DataModel>();
/*      */     public boolean isSumLine = false;
/*      */     public String companyId;
/*      */     public String departmentId;
/*      */     public String personId;
/*      */     public String company;
/*      */     public String department;
/*      */     public String person;
/*  166 */     public BigDecimal totalAmtFee1 = BigDecimal.ZERO;
/*  167 */     public BigDecimal totalAmtFee2 = BigDecimal.ZERO;
/*  168 */     public BigDecimal totalAmtFee3 = BigDecimal.ZERO;
/*  169 */     public BigDecimal month1Fee1 = BigDecimal.ZERO;
/*  170 */     public BigDecimal month1Fee2 = BigDecimal.ZERO;
/*  171 */     public BigDecimal month1Fee3 = BigDecimal.ZERO;
/*  172 */     public BigDecimal month2Fee1 = BigDecimal.ZERO;
/*  173 */     public BigDecimal month2Fee2 = BigDecimal.ZERO;
/*  174 */     public BigDecimal month2Fee3 = BigDecimal.ZERO;
/*  175 */     public BigDecimal month3Fee1 = BigDecimal.ZERO;
/*  176 */     public BigDecimal month3Fee2 = BigDecimal.ZERO;
/*  177 */     public BigDecimal month3Fee3 = BigDecimal.ZERO;
/*  178 */     public BigDecimal month4Fee1 = BigDecimal.ZERO;
/*  179 */     public BigDecimal month4Fee2 = BigDecimal.ZERO;
/*  180 */     public BigDecimal month4Fee3 = BigDecimal.ZERO;
/*  181 */     public BigDecimal month5Fee1 = BigDecimal.ZERO;
/*  182 */     public BigDecimal month5Fee2 = BigDecimal.ZERO;
/*  183 */     public BigDecimal month5Fee3 = BigDecimal.ZERO;
/*  184 */     public BigDecimal month6Fee1 = BigDecimal.ZERO;
/*  185 */     public BigDecimal month6Fee2 = BigDecimal.ZERO;
/*  186 */     public BigDecimal month6Fee3 = BigDecimal.ZERO;
/*  187 */     public BigDecimal month7Fee1 = BigDecimal.ZERO;
/*  188 */     public BigDecimal month7Fee2 = BigDecimal.ZERO;
/*  189 */     public BigDecimal month7Fee3 = BigDecimal.ZERO;
/*  190 */     public BigDecimal month8Fee1 = BigDecimal.ZERO;
/*  191 */     public BigDecimal month8Fee2 = BigDecimal.ZERO;
/*  192 */     public BigDecimal month8Fee3 = BigDecimal.ZERO;
/*  193 */     public BigDecimal month9Fee1 = BigDecimal.ZERO;
/*  194 */     public BigDecimal month9Fee2 = BigDecimal.ZERO;
/*  195 */     public BigDecimal month9Fee3 = BigDecimal.ZERO;
/*  196 */     public BigDecimal month10Fee1 = BigDecimal.ZERO;
/*  197 */     public BigDecimal month10Fee2 = BigDecimal.ZERO;
/*  198 */     public BigDecimal month10Fee3 = BigDecimal.ZERO;
/*  199 */     public BigDecimal month11Fee1 = BigDecimal.ZERO;
/*  200 */     public BigDecimal month11Fee2 = BigDecimal.ZERO;
/*  201 */     public BigDecimal month11Fee3 = BigDecimal.ZERO;
/*  202 */     public BigDecimal month12Fee1 = BigDecimal.ZERO;
/*  203 */     public BigDecimal month12Fee2 = BigDecimal.ZERO;
/*  204 */     public BigDecimal month12Fee3 = BigDecimal.ZERO;
/*      */     
/*      */     public Object getByIndex(int i) {
/*  207 */       switch (i) {
/*      */         case 0:
/*  209 */           return this.company;
/*      */         case 1:
/*  211 */           return this.department;
/*      */         case 2:
/*  213 */           return this.person;
/*      */         case 3:
/*  215 */           return this.totalAmtFee1;
/*      */         case 4:
/*  217 */           return this.totalAmtFee2;
/*      */         case 5:
/*  219 */           return this.totalAmtFee3;
/*      */         case 6:
/*  221 */           return this.month1Fee1;
/*      */         case 7:
/*  223 */           return this.month1Fee2;
/*      */         case 8:
/*  225 */           return this.month1Fee3;
/*      */         case 9:
/*  227 */           return this.month2Fee1;
/*      */         case 10:
/*  229 */           return this.month2Fee2;
/*      */         case 11:
/*  231 */           return this.month2Fee3;
/*      */         case 12:
/*  233 */           return this.month3Fee1;
/*      */         case 13:
/*  235 */           return this.month3Fee2;
/*      */         case 14:
/*  237 */           return this.month3Fee3;
/*      */         case 15:
/*  239 */           return this.month4Fee1;
/*      */         case 16:
/*  241 */           return this.month4Fee2;
/*      */         case 17:
/*  243 */           return this.month4Fee3;
/*      */         case 18:
/*  245 */           return this.month5Fee1;
/*      */         case 19:
/*  247 */           return this.month5Fee2;
/*      */         case 20:
/*  249 */           return this.month5Fee3;
/*      */         case 21:
/*  251 */           return this.month6Fee1;
/*      */         case 22:
/*  253 */           return this.month6Fee2;
/*      */         case 23:
/*  255 */           return this.month6Fee3;
/*      */         case 24:
/*  257 */           return this.month7Fee1;
/*      */         case 25:
/*  259 */           return this.month7Fee2;
/*      */         case 26:
/*  261 */           return this.month7Fee3;
/*      */         case 27:
/*  263 */           return this.month8Fee1;
/*      */         case 28:
/*  265 */           return this.month8Fee2;
/*      */         case 29:
/*  267 */           return this.month8Fee3;
/*      */         case 30:
/*  269 */           return this.month9Fee1;
/*      */         case 31:
/*  271 */           return this.month9Fee2;
/*      */         case 32:
/*  273 */           return this.month9Fee3;
/*      */         case 33:
/*  275 */           return this.month10Fee1;
/*      */         case 34:
/*  277 */           return this.month10Fee2;
/*      */         case 35:
/*  279 */           return this.month10Fee3;
/*      */         case 36:
/*  281 */           return this.month11Fee1;
/*      */         case 37:
/*  283 */           return this.month11Fee2;
/*      */         case 38:
/*  285 */           return this.month11Fee3;
/*      */         case 39:
/*  287 */           return this.month12Fee1;
/*      */         case 40:
/*  289 */           return this.month12Fee2;
/*      */         case 41:
/*  291 */           return this.month12Fee3;
/*      */       } 
/*  293 */       return null;
/*      */     }
/*      */   }
/*      */   
/*      */   public void insertRows(IRowSet rs, KDTable table) throws SQLException {
/*  298 */     if (rs == null || rs.size() == 0) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  312 */     String currentCompanyId = null;
/*  313 */     String currentAdminOrgId = null;
/*  314 */     String currentPersonId = null;
/*  315 */     List<LineModel> lineList = new ArrayList<LineModel>();
/*  316 */     LineModel lineModel = new LineModel();
/*  317 */     while (rs.next()) {
/*  318 */       DataModel model = new DataModel();
/*  319 */       model.companyId = rs.getString("companyId");
/*  320 */       model.companyName = rs.getString("companyName");
/*  321 */       model.adminOrgId = rs.getString("adminOrgId");
/*  322 */       model.adminOrgName = rs.getString("adminOrgName");
/*  323 */       model.personId = rs.getString("personId");
/*  324 */       model.personName = rs.getString("personName");
/*  325 */       model.accViewNumber = rs.getString("accViewNumber");
/*  326 */       model.periodYear = rs.getInt("periodYear");
/*  327 */       model.periodNumber = rs.getInt("periodNumber");
/*  328 */       model.debitAmount = rs.getBigDecimal("debitAmount");
/*      */       
/*  330 */       if (currentCompanyId == null) {
/*  331 */         currentCompanyId = model.companyId;
/*      */       }
/*  333 */       if (currentAdminOrgId == null) {
/*  334 */         currentAdminOrgId = model.adminOrgId;
/*      */       }
/*  336 */       if (currentPersonId == null) {
/*  337 */         currentPersonId = model.personId;
/*  338 */         lineList.add(lineModel);
/*      */       } 
/*      */       
/*  341 */       if (!currentCompanyId.equals(model.companyId) || !currentAdminOrgId.equals(model.adminOrgId) || !currentPersonId.equals(model.personId)) {
/*  342 */         lineModel = new LineModel();
/*  343 */         lineList.add(lineModel);
/*  344 */         currentCompanyId = model.companyId;
/*  345 */         currentAdminOrgId = model.adminOrgId;
/*  346 */         currentPersonId = model.personId;
/*      */       } 
/*      */       
/*  349 */       lineModel.companyId = model.companyId;
/*  350 */       lineModel.company = model.companyName;
/*  351 */       lineModel.departmentId = model.adminOrgId;
/*  352 */       lineModel.department = model.adminOrgName;
/*  353 */       lineModel.personId = model.personId;
/*  354 */       lineModel.person = model.personName;
/*  355 */       lineModel.dataModelList.add(model);
/*      */     } 
/*      */     
/*  358 */     currentCompanyId = null;
/*  359 */     String currentCompanyName = null;
/*  360 */     currentAdminOrgId = null;
/*  361 */     String currentAdminOrgName = null;
/*  362 */     BigDecimal sumtotalAmtFee1 = BigDecimal.ZERO;
/*  363 */     BigDecimal sumtotalAmtFee2 = BigDecimal.ZERO;
/*  364 */     BigDecimal sumtotalAmtFee3 = BigDecimal.ZERO;
/*  365 */     BigDecimal sumMonth1Fee1 = BigDecimal.ZERO;
/*  366 */     BigDecimal sumMonth1Fee2 = BigDecimal.ZERO;
/*  367 */     BigDecimal sumMonth1Fee3 = BigDecimal.ZERO;
/*  368 */     BigDecimal sumMonth2Fee1 = BigDecimal.ZERO;
/*  369 */     BigDecimal sumMonth2Fee2 = BigDecimal.ZERO;
/*  370 */     BigDecimal sumMonth2Fee3 = BigDecimal.ZERO;
/*  371 */     BigDecimal sumMonth3Fee1 = BigDecimal.ZERO;
/*  372 */     BigDecimal sumMonth3Fee2 = BigDecimal.ZERO;
/*  373 */     BigDecimal sumMonth3Fee3 = BigDecimal.ZERO;
/*  374 */     BigDecimal sumMonth4Fee1 = BigDecimal.ZERO;
/*  375 */     BigDecimal sumMonth4Fee2 = BigDecimal.ZERO;
/*  376 */     BigDecimal sumMonth4Fee3 = BigDecimal.ZERO;
/*  377 */     BigDecimal sumMonth5Fee1 = BigDecimal.ZERO;
/*  378 */     BigDecimal sumMonth5Fee2 = BigDecimal.ZERO;
/*  379 */     BigDecimal sumMonth5Fee3 = BigDecimal.ZERO;
/*  380 */     BigDecimal sumMonth6Fee1 = BigDecimal.ZERO;
/*  381 */     BigDecimal sumMonth6Fee2 = BigDecimal.ZERO;
/*  382 */     BigDecimal sumMonth6Fee3 = BigDecimal.ZERO;
/*  383 */     BigDecimal sumMonth7Fee1 = BigDecimal.ZERO;
/*  384 */     BigDecimal sumMonth7Fee2 = BigDecimal.ZERO;
/*  385 */     BigDecimal sumMonth7Fee3 = BigDecimal.ZERO;
/*  386 */     BigDecimal sumMonth8Fee1 = BigDecimal.ZERO;
/*  387 */     BigDecimal sumMonth8Fee2 = BigDecimal.ZERO;
/*  388 */     BigDecimal sumMonth8Fee3 = BigDecimal.ZERO;
/*  389 */     BigDecimal sumMonth9Fee1 = BigDecimal.ZERO;
/*  390 */     BigDecimal sumMonth9Fee2 = BigDecimal.ZERO;
/*  391 */     BigDecimal sumMonth9Fee3 = BigDecimal.ZERO;
/*  392 */     BigDecimal sumMonth10Fee1 = BigDecimal.ZERO;
/*  393 */     BigDecimal sumMonth10Fee2 = BigDecimal.ZERO;
/*  394 */     BigDecimal sumMonth10Fee3 = BigDecimal.ZERO;
/*  395 */     BigDecimal sumMonth11Fee1 = BigDecimal.ZERO;
/*  396 */     BigDecimal sumMonth11Fee2 = BigDecimal.ZERO;
/*  397 */     BigDecimal sumMonth11Fee3 = BigDecimal.ZERO;
/*  398 */     BigDecimal sumMonth12Fee1 = BigDecimal.ZERO;
/*  399 */     BigDecimal sumMonth12Fee2 = BigDecimal.ZERO;
/*  400 */     BigDecimal sumMonth12Fee3 = BigDecimal.ZERO;
/*  401 */     List<LineModel> lineListIncludeSum = new ArrayList<LineModel>();
/*  402 */     for (int i = 0; i < lineList.size(); i++) {
/*  403 */       LineModel oneLineModel = lineList.get(i);
/*  404 */       if (currentCompanyId == null) {
/*  405 */         currentCompanyId = oneLineModel.companyId;
/*  406 */         currentCompanyName = oneLineModel.company;
/*      */       } 
/*  408 */       if (currentAdminOrgId == null) {
/*  409 */         currentAdminOrgId = oneLineModel.departmentId;
/*  410 */         currentAdminOrgName = oneLineModel.department;
/*      */       } 
/*      */       
/*  413 */       LineModel sumLine = null;
/*  414 */       if (!currentCompanyId.equals(oneLineModel.companyId) || !currentAdminOrgId.equals(oneLineModel.departmentId)) {
/*      */         
/*  416 */         sumLine = new LineModel();
/*  417 */         sumLine.company = currentCompanyName;
/*  418 */         sumLine.department = currentAdminOrgName;
/*  419 */         sumLine.person = "部门合计";
/*      */         
/*  421 */         currentCompanyId = oneLineModel.companyId;
/*  422 */         currentCompanyName = oneLineModel.company;
/*  423 */         currentAdminOrgId = oneLineModel.departmentId;
/*  424 */         currentAdminOrgName = oneLineModel.department;
/*      */         
/*  426 */         sumLine.totalAmtFee1 = sumtotalAmtFee1;
/*  427 */         sumLine.totalAmtFee2 = sumtotalAmtFee2;
/*  428 */         sumLine.totalAmtFee3 = sumtotalAmtFee3;
/*  429 */         sumLine.month1Fee1 = sumMonth1Fee1;
/*  430 */         sumLine.month1Fee2 = sumMonth1Fee2;
/*  431 */         sumLine.month1Fee3 = sumMonth1Fee3;
/*  432 */         sumLine.month2Fee1 = sumMonth2Fee1;
/*  433 */         sumLine.month2Fee2 = sumMonth2Fee2;
/*  434 */         sumLine.month2Fee3 = sumMonth2Fee3;
/*  435 */         sumLine.month3Fee1 = sumMonth3Fee1;
/*  436 */         sumLine.month3Fee2 = sumMonth3Fee2;
/*  437 */         sumLine.month3Fee3 = sumMonth3Fee3;
/*  438 */         sumLine.month4Fee1 = sumMonth4Fee1;
/*  439 */         sumLine.month4Fee2 = sumMonth4Fee2;
/*  440 */         sumLine.month4Fee3 = sumMonth4Fee3;
/*  441 */         sumLine.month5Fee1 = sumMonth5Fee1;
/*  442 */         sumLine.month5Fee2 = sumMonth5Fee2;
/*  443 */         sumLine.month5Fee3 = sumMonth5Fee3;
/*  444 */         sumLine.month6Fee1 = sumMonth6Fee1;
/*  445 */         sumLine.month6Fee2 = sumMonth6Fee2;
/*  446 */         sumLine.month6Fee3 = sumMonth6Fee3;
/*  447 */         sumLine.month7Fee1 = sumMonth7Fee1;
/*  448 */         sumLine.month7Fee2 = sumMonth7Fee2;
/*  449 */         sumLine.month7Fee3 = sumMonth7Fee3;
/*  450 */         sumLine.month8Fee1 = sumMonth8Fee1;
/*  451 */         sumLine.month8Fee2 = sumMonth8Fee2;
/*  452 */         sumLine.month8Fee3 = sumMonth8Fee3;
/*  453 */         sumLine.month9Fee1 = sumMonth9Fee1;
/*  454 */         sumLine.month9Fee2 = sumMonth9Fee2;
/*  455 */         sumLine.month9Fee3 = sumMonth9Fee3;
/*  456 */         sumLine.month10Fee1 = sumMonth10Fee1;
/*  457 */         sumLine.month10Fee2 = sumMonth10Fee2;
/*  458 */         sumLine.month10Fee3 = sumMonth10Fee3;
/*  459 */         sumLine.month11Fee1 = sumMonth11Fee1;
/*  460 */         sumLine.month11Fee2 = sumMonth11Fee2;
/*  461 */         sumLine.month11Fee3 = sumMonth11Fee3;
/*  462 */         sumLine.month12Fee1 = sumMonth12Fee1;
/*  463 */         sumLine.month12Fee2 = sumMonth12Fee2;
/*  464 */         sumLine.month12Fee3 = sumMonth12Fee3;
/*      */         
/*  466 */         lineListIncludeSum.add(sumLine);
/*      */         
/*  468 */         sumtotalAmtFee1 = BigDecimal.ZERO;
/*  469 */         sumtotalAmtFee2 = BigDecimal.ZERO;
/*  470 */         sumtotalAmtFee3 = BigDecimal.ZERO;
/*  471 */         sumMonth1Fee1 = BigDecimal.ZERO;
/*  472 */         sumMonth1Fee2 = BigDecimal.ZERO;
/*  473 */         sumMonth1Fee3 = BigDecimal.ZERO;
/*  474 */         sumMonth2Fee1 = BigDecimal.ZERO;
/*  475 */         sumMonth2Fee2 = BigDecimal.ZERO;
/*  476 */         sumMonth2Fee3 = BigDecimal.ZERO;
/*  477 */         sumMonth3Fee1 = BigDecimal.ZERO;
/*  478 */         sumMonth3Fee2 = BigDecimal.ZERO;
/*  479 */         sumMonth3Fee3 = BigDecimal.ZERO;
/*  480 */         sumMonth4Fee1 = BigDecimal.ZERO;
/*  481 */         sumMonth4Fee2 = BigDecimal.ZERO;
/*  482 */         sumMonth4Fee3 = BigDecimal.ZERO;
/*  483 */         sumMonth5Fee1 = BigDecimal.ZERO;
/*  484 */         sumMonth5Fee2 = BigDecimal.ZERO;
/*  485 */         sumMonth5Fee3 = BigDecimal.ZERO;
/*  486 */         sumMonth6Fee1 = BigDecimal.ZERO;
/*  487 */         sumMonth6Fee2 = BigDecimal.ZERO;
/*  488 */         sumMonth6Fee3 = BigDecimal.ZERO;
/*  489 */         sumMonth7Fee1 = BigDecimal.ZERO;
/*  490 */         sumMonth7Fee2 = BigDecimal.ZERO;
/*  491 */         sumMonth7Fee3 = BigDecimal.ZERO;
/*  492 */         sumMonth8Fee1 = BigDecimal.ZERO;
/*  493 */         sumMonth8Fee2 = BigDecimal.ZERO;
/*  494 */         sumMonth8Fee3 = BigDecimal.ZERO;
/*  495 */         sumMonth9Fee1 = BigDecimal.ZERO;
/*  496 */         sumMonth9Fee2 = BigDecimal.ZERO;
/*  497 */         sumMonth9Fee3 = BigDecimal.ZERO;
/*  498 */         sumMonth10Fee1 = BigDecimal.ZERO;
/*  499 */         sumMonth10Fee2 = BigDecimal.ZERO;
/*  500 */         sumMonth10Fee3 = BigDecimal.ZERO;
/*  501 */         sumMonth11Fee1 = BigDecimal.ZERO;
/*  502 */         sumMonth11Fee2 = BigDecimal.ZERO;
/*  503 */         sumMonth11Fee3 = BigDecimal.ZERO;
/*  504 */         sumMonth12Fee1 = BigDecimal.ZERO;
/*  505 */         sumMonth12Fee2 = BigDecimal.ZERO;
/*  506 */         sumMonth12Fee3 = BigDecimal.ZERO;
/*      */       } 
/*      */       
/*  509 */       lineListIncludeSum.add(oneLineModel);
/*      */       
/*  511 */       for (int k = 0; k < oneLineModel.dataModelList.size(); k++) {
/*  512 */         DataModel dataModel = oneLineModel.dataModelList.get(k);
/*  513 */         if (dataModel.periodNumber == 1 && "1".equals(dataModel.accViewNumber)) {
/*  514 */           oneLineModel.month1Fee1 = dataModel.debitAmount;
/*  515 */           sumMonth1Fee1 = sumMonth1Fee1.add(oneLineModel.month1Fee1);
/*  516 */         } else if (dataModel.periodNumber == 1 && "2".equals(dataModel.accViewNumber)) {
/*  517 */           oneLineModel.month1Fee2 = dataModel.debitAmount;
/*  518 */           sumMonth1Fee2 = sumMonth1Fee2.add(oneLineModel.month1Fee2);
/*  519 */         } else if (dataModel.periodNumber == 1 && "3".equals(dataModel.accViewNumber)) {
/*  520 */           oneLineModel.month1Fee3 = dataModel.debitAmount;
/*  521 */           sumMonth1Fee3 = sumMonth1Fee3.add(oneLineModel.month1Fee3);
/*  522 */         } else if (dataModel.periodNumber == 2 && "1".equals(dataModel.accViewNumber)) {
/*  523 */           oneLineModel.month2Fee1 = dataModel.debitAmount;
/*  524 */           sumMonth2Fee1 = sumMonth2Fee1.add(oneLineModel.month2Fee1);
/*  525 */         } else if (dataModel.periodNumber == 2 && "2".equals(dataModel.accViewNumber)) {
/*  526 */           oneLineModel.month2Fee2 = dataModel.debitAmount;
/*  527 */           sumMonth2Fee2 = sumMonth2Fee2.add(oneLineModel.month2Fee2);
/*  528 */         } else if (dataModel.periodNumber == 2 && "3".equals(dataModel.accViewNumber)) {
/*  529 */           oneLineModel.month2Fee3 = dataModel.debitAmount;
/*  530 */           sumMonth2Fee3 = sumMonth2Fee3.add(oneLineModel.month2Fee3);
/*  531 */         } else if (dataModel.periodNumber == 3 && "1".equals(dataModel.accViewNumber)) {
/*  532 */           oneLineModel.month3Fee1 = dataModel.debitAmount;
/*  533 */           sumMonth3Fee1 = sumMonth3Fee1.add(oneLineModel.month3Fee1);
/*  534 */         } else if (dataModel.periodNumber == 3 && "2".equals(dataModel.accViewNumber)) {
/*  535 */           oneLineModel.month3Fee2 = dataModel.debitAmount;
/*  536 */           sumMonth3Fee2 = sumMonth3Fee2.add(oneLineModel.month3Fee2);
/*  537 */         } else if (dataModel.periodNumber == 3 && "3".equals(dataModel.accViewNumber)) {
/*  538 */           oneLineModel.month3Fee3 = dataModel.debitAmount;
/*  539 */           sumMonth3Fee3 = sumMonth3Fee3.add(oneLineModel.month3Fee3);
/*  540 */         } else if (dataModel.periodNumber == 4 && "1".equals(dataModel.accViewNumber)) {
/*  541 */           oneLineModel.month4Fee1 = dataModel.debitAmount;
/*  542 */           sumMonth4Fee1 = sumMonth4Fee1.add(oneLineModel.month4Fee1);
/*  543 */         } else if (dataModel.periodNumber == 4 && "2".equals(dataModel.accViewNumber)) {
/*  544 */           oneLineModel.month4Fee2 = dataModel.debitAmount;
/*  545 */           sumMonth4Fee2 = sumMonth4Fee2.add(oneLineModel.month4Fee2);
/*  546 */         } else if (dataModel.periodNumber == 4 && "3".equals(dataModel.accViewNumber)) {
/*  547 */           oneLineModel.month4Fee3 = dataModel.debitAmount;
/*  548 */           sumMonth4Fee3 = sumMonth4Fee3.add(oneLineModel.month4Fee3);
/*  549 */         } else if (dataModel.periodNumber == 5 && "1".equals(dataModel.accViewNumber)) {
/*  550 */           oneLineModel.month5Fee1 = dataModel.debitAmount;
/*  551 */           sumMonth5Fee1 = sumMonth5Fee1.add(oneLineModel.month5Fee1);
/*  552 */         } else if (dataModel.periodNumber == 5 && "2".equals(dataModel.accViewNumber)) {
/*  553 */           oneLineModel.month5Fee2 = dataModel.debitAmount;
/*  554 */           sumMonth5Fee2 = sumMonth5Fee2.add(oneLineModel.month5Fee2);
/*  555 */         } else if (dataModel.periodNumber == 5 && "3".equals(dataModel.accViewNumber)) {
/*  556 */           oneLineModel.month5Fee3 = dataModel.debitAmount;
/*  557 */           sumMonth5Fee3 = sumMonth5Fee3.add(oneLineModel.month5Fee3);
/*  558 */         } else if (dataModel.periodNumber == 6 && "1".equals(dataModel.accViewNumber)) {
/*  559 */           oneLineModel.month6Fee1 = dataModel.debitAmount;
/*  560 */           sumMonth6Fee1 = sumMonth6Fee1.add(oneLineModel.month6Fee1);
/*  561 */         } else if (dataModel.periodNumber == 6 && "2".equals(dataModel.accViewNumber)) {
/*  562 */           oneLineModel.month6Fee2 = dataModel.debitAmount;
/*  563 */           sumMonth6Fee2 = sumMonth6Fee2.add(oneLineModel.month6Fee2);
/*  564 */         } else if (dataModel.periodNumber == 6 && "3".equals(dataModel.accViewNumber)) {
/*  565 */           oneLineModel.month6Fee3 = dataModel.debitAmount;
/*  566 */           sumMonth6Fee3 = sumMonth6Fee3.add(oneLineModel.month6Fee3);
/*  567 */         } else if (dataModel.periodNumber == 7 && "1".equals(dataModel.accViewNumber)) {
/*  568 */           oneLineModel.month7Fee1 = dataModel.debitAmount;
/*  569 */           sumMonth7Fee1 = sumMonth7Fee1.add(oneLineModel.month7Fee1);
/*  570 */         } else if (dataModel.periodNumber == 7 && "2".equals(dataModel.accViewNumber)) {
/*  571 */           oneLineModel.month7Fee2 = dataModel.debitAmount;
/*  572 */           sumMonth7Fee2 = sumMonth7Fee2.add(oneLineModel.month7Fee2);
/*  573 */         } else if (dataModel.periodNumber == 7 && "3".equals(dataModel.accViewNumber)) {
/*  574 */           oneLineModel.month7Fee3 = dataModel.debitAmount;
/*  575 */           sumMonth7Fee3 = sumMonth7Fee3.add(oneLineModel.month7Fee3);
/*  576 */         } else if (dataModel.periodNumber == 8 && "1".equals(dataModel.accViewNumber)) {
/*  577 */           oneLineModel.month8Fee1 = dataModel.debitAmount;
/*  578 */           sumMonth8Fee1 = sumMonth8Fee1.add(oneLineModel.month8Fee1);
/*  579 */         } else if (dataModel.periodNumber == 8 && "2".equals(dataModel.accViewNumber)) {
/*  580 */           oneLineModel.month8Fee2 = dataModel.debitAmount;
/*  581 */           sumMonth8Fee2 = sumMonth8Fee2.add(oneLineModel.month8Fee2);
/*  582 */         } else if (dataModel.periodNumber == 8 && "3".equals(dataModel.accViewNumber)) {
/*  583 */           oneLineModel.month8Fee3 = dataModel.debitAmount;
/*  584 */           sumMonth8Fee3 = sumMonth8Fee3.add(oneLineModel.month8Fee3);
/*  585 */         } else if (dataModel.periodNumber == 9 && "1".equals(dataModel.accViewNumber)) {
/*  586 */           oneLineModel.month9Fee1 = dataModel.debitAmount;
/*  587 */           sumMonth9Fee1 = sumMonth9Fee1.add(oneLineModel.month9Fee1);
/*  588 */         } else if (dataModel.periodNumber == 9 && "2".equals(dataModel.accViewNumber)) {
/*  589 */           oneLineModel.month9Fee2 = dataModel.debitAmount;
/*  590 */           sumMonth9Fee2 = sumMonth9Fee2.add(oneLineModel.month9Fee2);
/*  591 */         } else if (dataModel.periodNumber == 9 && "3".equals(dataModel.accViewNumber)) {
/*  592 */           oneLineModel.month9Fee3 = dataModel.debitAmount;
/*  593 */           sumMonth9Fee3 = sumMonth9Fee3.add(oneLineModel.month9Fee3);
/*  594 */         } else if (dataModel.periodNumber == 10 && "1".equals(dataModel.accViewNumber)) {
/*  595 */           oneLineModel.month10Fee1 = dataModel.debitAmount;
/*  596 */           sumMonth10Fee1 = sumMonth10Fee1.add(oneLineModel.month10Fee1);
/*  597 */         } else if (dataModel.periodNumber == 10 && "2".equals(dataModel.accViewNumber)) {
/*  598 */           oneLineModel.month10Fee2 = dataModel.debitAmount;
/*  599 */           sumMonth10Fee2 = sumMonth10Fee2.add(oneLineModel.month10Fee2);
/*  600 */         } else if (dataModel.periodNumber == 10 && "3".equals(dataModel.accViewNumber)) {
/*  601 */           oneLineModel.month10Fee3 = dataModel.debitAmount;
/*  602 */           sumMonth10Fee3 = sumMonth10Fee3.add(oneLineModel.month10Fee3);
/*  603 */         } else if (dataModel.periodNumber == 11 && "1".equals(dataModel.accViewNumber)) {
/*  604 */           oneLineModel.month11Fee1 = dataModel.debitAmount;
/*  605 */           sumMonth11Fee1 = sumMonth11Fee1.add(oneLineModel.month11Fee1);
/*  606 */         } else if (dataModel.periodNumber == 11 && "2".equals(dataModel.accViewNumber)) {
/*  607 */           oneLineModel.month11Fee2 = dataModel.debitAmount;
/*  608 */           sumMonth11Fee2 = sumMonth11Fee2.add(oneLineModel.month11Fee2);
/*  609 */         } else if (dataModel.periodNumber == 11 && "3".equals(dataModel.accViewNumber)) {
/*  610 */           oneLineModel.month11Fee3 = dataModel.debitAmount;
/*  611 */           sumMonth11Fee3 = sumMonth11Fee3.add(oneLineModel.month11Fee3);
/*  612 */         } else if (dataModel.periodNumber == 12 && "1".equals(dataModel.accViewNumber)) {
/*  613 */           oneLineModel.month12Fee1 = oneLineModel.month12Fee1.add(dataModel.debitAmount);
/*  614 */           sumMonth12Fee1 = sumMonth12Fee1.add(oneLineModel.month12Fee1);
/*  615 */         } else if (dataModel.periodNumber == 12 && "2".equals(dataModel.accViewNumber)) {
/*  616 */           oneLineModel.month12Fee2 = oneLineModel.month12Fee2.add(dataModel.debitAmount);
/*  617 */           sumMonth12Fee2 = sumMonth12Fee2.add(oneLineModel.month12Fee2);
/*  618 */         } else if (dataModel.periodNumber == 12 && "3".equals(dataModel.accViewNumber)) {
/*  619 */           oneLineModel.month12Fee3 = oneLineModel.month12Fee3.add(dataModel.debitAmount);
/*  620 */           sumMonth12Fee3 = sumMonth12Fee3.add(oneLineModel.month12Fee3);
/*  621 */         } else if (dataModel.periodNumber == 13 && "1".equals(dataModel.accViewNumber)) {
/*  622 */           oneLineModel.month12Fee1 = oneLineModel.month12Fee1.add(dataModel.debitAmount);
/*  623 */           sumMonth12Fee1 = sumMonth12Fee1.add(oneLineModel.month12Fee1);
/*  624 */         } else if (dataModel.periodNumber == 13 && "2".equals(dataModel.accViewNumber)) {
/*  625 */           oneLineModel.month12Fee2 = oneLineModel.month12Fee2.add(dataModel.debitAmount);
/*  626 */           oneLineModel.month12Fee2 = oneLineModel.month12Fee2.add(dataModel.debitAmount);
/*  627 */         } else if (dataModel.periodNumber == 13 && "3".equals(dataModel.accViewNumber)) {
/*  628 */           oneLineModel.month12Fee3 = oneLineModel.month12Fee3.add(dataModel.debitAmount);
/*  629 */           sumMonth12Fee3 = sumMonth12Fee3.add(oneLineModel.month12Fee3);
/*      */         } 
/*      */       } 
/*      */       
/*  633 */       oneLineModel.totalAmtFee1 = 
/*  634 */         oneLineModel.month1Fee1.add(oneLineModel.month2Fee1).add(oneLineModel.month3Fee1).add(oneLineModel.month4Fee1)
/*  635 */         .add(oneLineModel.month5Fee1).add(oneLineModel.month6Fee1)
/*  636 */         .add(oneLineModel.month7Fee1).add(oneLineModel.month8Fee1)
/*  637 */         .add(oneLineModel.month9Fee1).add(oneLineModel.month10Fee1)
/*  638 */         .add(oneLineModel.month11Fee1).add(oneLineModel.month12Fee1);
/*  639 */       oneLineModel.totalAmtFee2 = 
/*  640 */         oneLineModel.month1Fee2.add(oneLineModel.month2Fee2).add(oneLineModel.month3Fee2).add(oneLineModel.month4Fee2)
/*  641 */         .add(oneLineModel.month5Fee2).add(oneLineModel.month6Fee2)
/*  642 */         .add(oneLineModel.month7Fee2).add(oneLineModel.month8Fee2)
/*  643 */         .add(oneLineModel.month9Fee2).add(oneLineModel.month10Fee2)
/*  644 */         .add(oneLineModel.month11Fee2).add(oneLineModel.month12Fee2);
/*  645 */       oneLineModel.totalAmtFee3 = 
/*  646 */         oneLineModel.month1Fee3.add(oneLineModel.month2Fee3).add(oneLineModel.month3Fee3).add(oneLineModel.month4Fee3)
/*  647 */         .add(oneLineModel.month5Fee3).add(oneLineModel.month6Fee3)
/*  648 */         .add(oneLineModel.month7Fee3).add(oneLineModel.month8Fee3)
/*  649 */         .add(oneLineModel.month9Fee3).add(oneLineModel.month10Fee3)
/*  650 */         .add(oneLineModel.month11Fee3).add(oneLineModel.month12Fee3);
/*  651 */       sumtotalAmtFee1 = sumtotalAmtFee1.add(oneLineModel.totalAmtFee1);
/*  652 */       sumtotalAmtFee2 = sumtotalAmtFee2.add(oneLineModel.totalAmtFee2);
/*  653 */       sumtotalAmtFee3 = sumtotalAmtFee3.add(oneLineModel.totalAmtFee3);
/*      */       
/*  655 */       if (i == lineList.size() - 1) {
/*      */         
/*  657 */         sumLine = new LineModel();
/*  658 */         sumLine.company = currentCompanyName;
/*  659 */         sumLine.department = currentAdminOrgName;
/*  660 */         sumLine.person = "部门合计";
/*      */         
/*  662 */         currentCompanyId = oneLineModel.companyId;
/*  663 */         currentCompanyName = oneLineModel.company;
/*  664 */         currentAdminOrgId = oneLineModel.departmentId;
/*  665 */         currentAdminOrgName = oneLineModel.department;
/*      */         
/*  667 */         sumLine.totalAmtFee1 = sumtotalAmtFee1;
/*  668 */         sumLine.totalAmtFee2 = sumtotalAmtFee2;
/*  669 */         sumLine.totalAmtFee3 = sumtotalAmtFee3;
/*  670 */         sumLine.month1Fee1 = sumMonth1Fee1;
/*  671 */         sumLine.month1Fee2 = sumMonth1Fee2;
/*  672 */         sumLine.month1Fee3 = sumMonth1Fee3;
/*  673 */         sumLine.month2Fee1 = sumMonth2Fee1;
/*  674 */         sumLine.month2Fee2 = sumMonth2Fee2;
/*  675 */         sumLine.month2Fee3 = sumMonth2Fee3;
/*  676 */         sumLine.month3Fee1 = sumMonth3Fee1;
/*  677 */         sumLine.month3Fee2 = sumMonth3Fee2;
/*  678 */         sumLine.month3Fee3 = sumMonth3Fee3;
/*  679 */         sumLine.month4Fee1 = sumMonth4Fee1;
/*  680 */         sumLine.month4Fee2 = sumMonth4Fee2;
/*  681 */         sumLine.month4Fee3 = sumMonth4Fee3;
/*  682 */         sumLine.month5Fee1 = sumMonth5Fee1;
/*  683 */         sumLine.month5Fee2 = sumMonth5Fee2;
/*  684 */         sumLine.month5Fee3 = sumMonth5Fee3;
/*  685 */         sumLine.month6Fee1 = sumMonth6Fee1;
/*  686 */         sumLine.month6Fee2 = sumMonth6Fee2;
/*  687 */         sumLine.month6Fee3 = sumMonth6Fee3;
/*  688 */         sumLine.month7Fee1 = sumMonth7Fee1;
/*  689 */         sumLine.month7Fee2 = sumMonth7Fee2;
/*  690 */         sumLine.month7Fee3 = sumMonth7Fee3;
/*  691 */         sumLine.month8Fee1 = sumMonth8Fee1;
/*  692 */         sumLine.month8Fee2 = sumMonth8Fee2;
/*  693 */         sumLine.month8Fee3 = sumMonth8Fee3;
/*  694 */         sumLine.month9Fee1 = sumMonth9Fee1;
/*  695 */         sumLine.month9Fee2 = sumMonth9Fee2;
/*  696 */         sumLine.month9Fee3 = sumMonth9Fee3;
/*  697 */         sumLine.month10Fee1 = sumMonth10Fee1;
/*  698 */         sumLine.month10Fee2 = sumMonth10Fee2;
/*  699 */         sumLine.month10Fee3 = sumMonth10Fee3;
/*  700 */         sumLine.month11Fee1 = sumMonth11Fee1;
/*  701 */         sumLine.month11Fee2 = sumMonth11Fee2;
/*  702 */         sumLine.month11Fee3 = sumMonth11Fee3;
/*  703 */         sumLine.month12Fee1 = sumMonth12Fee1;
/*  704 */         sumLine.month12Fee2 = sumMonth12Fee2;
/*  705 */         sumLine.month12Fee3 = sumMonth12Fee3;
/*      */         
/*  707 */         lineListIncludeSum.add(sumLine);
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  713 */     IRow row = null;
/*  714 */     int rowIndex = 0;
/*  715 */     for (int j = 0; j < lineListIncludeSum.size(); j++) {
/*  716 */       LineModel oneLineModel = lineListIncludeSum.get(j);
/*  717 */       row = this.tblMain.addRow(rowIndex++);
/*  718 */       for (int k = 0; k < 42; k++) {
/*  719 */         String fld = this.tableHeader.getColumn(k).getName();
/*  720 */         row.getCell(fld).setValue(oneLineModel.getByIndex(k));
/*  721 */         if ("部门合计".equals(oneLineModel.getByIndex(k))) {
/*  722 */           row.getStyleAttributes().setBackground(Color.GREEN);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public IRowSet getRowSet() throws Exception {
/*  732 */     if (this.kDYear.getText() == null || "".equals(this.kDYear.getText())) {
/*  733 */       throw new CustomException(new NumericExceptionSubItem(
/*  734 */             "800", "必须填写年份"));
/*      */     }
/*  736 */     int year = Integer.parseInt(this.kDYear.getText());
/*  737 */     String companyId = null;
/*  738 */     if (this.kDCompany.getValue() != null) {
/*  739 */       companyId = ((CompanyOrgUnitInfo)this.kDCompany.getValue()).getId().toString();
/*      */     }
/*  741 */     List<Object> paramList = new ArrayList();
/*      */     
/*  743 */     StringBuilder builder = new StringBuilder();
/*  744 */     builder.append(
/*  745 */         " /*dialect*/ select  \tcompany.fid companyId, \t\t\tcompany.fname_l2 companyName, \t\t\tadminOrg.Fid adminOrgId, \t\t\tadminOrg.Fname_L2 adminOrgName, \t\t\tperson.fid as personId,  \t\t\tperson.fname_l2 as personName,  \t\t\t'1' as accViewNumber,  \t\t\tassBal.FPeriodYear as periodYear, \t\t\tassBal.FPeriodNumber as periodNumber,  \t\t\tsum(assBal.FDebitLocal) as debitAmount from T_GL_AssistBalance assBal inner join T_BD_AccountView accView on assBal.FACCOUNTID = accView.Fid inner join T_BD_AssistantHG assHG on assBal.FASSISTGRPID = assHG.Fid inner join T_BD_Period periodd on assBal.FPERIODID = periodd.fid inner join t_BD_person person on (assHG.Fpersonid = person.fid) inner join T_ORG_PositionMember posMember on (person.fid = posMember.Fpersonid and posMember.Fisprimary = 1) inner join T_ORG_POSITION position on (posMember.Fpositionid = position.fid) inner join t_org_admin adminOrg on (position.fadminorgunitid = adminOrg.Fid) inner join t_org_company company on (adminOrg.fcontrolunitid = company.fid) where accView.Fnumber in ( '6601004001','6601004002','6601004003','6601004004','6601004005','6601004009', '6602003001','6602003002','6602003003','6602003004','6602003005','6602003009')     and assBal.FCURRENCYID='11111111-1111-1111-1111-111111111111DEB58FDC'  and assBal.FBalType=1  and assBal.FPeriodYear=?    ");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  771 */     paramList.add(Integer.valueOf(year));
/*  772 */     if (companyId != null) {
/*  773 */       builder.append(" and company.fid=?    ");
/*  774 */       paramList.add(companyId);
/*      */     } 
/*      */     
/*  777 */     builder.append(
/*  778 */         " group by company.fid,company.fname_l2,adminOrg.Fid,adminOrg.Fname_L2,person.fid,person.fname_l2,assBal.FPeriodYear,assBal.FPeriodNumber union all select  company.fid companyId,         company.fname_l2 companyName,         adminOrg.Fid adminOrgId,         adminOrg.Fname_L2 adminOrgName,         person.fid as personId,          person.fname_l2 as personName,          '2' as accViewNumber,          assBal.FPeriodYear as periodYear,         assBal.FPeriodNumber as periodNumber,          sum(assBal.FDebitLocal) as debitAmount from T_GL_AssistBalance assBal inner join T_BD_AccountView accView on assBal.FACCOUNTID = accView.Fid inner join T_BD_AssistantHG assHG on assBal.FASSISTGRPID = assHG.Fid inner join T_BD_Period periodd on assBal.FPERIODID = periodd.fid inner join t_BD_person person on (assHG.Fpersonid = person.fid) inner join T_ORG_PositionMember posMember on (person.fid = posMember.Fpersonid and posMember.Fisprimary = 1) inner join T_ORG_POSITION position on (posMember.Fpositionid = position.fid) inner join t_org_admin adminOrg on (position.fadminorgunitid = adminOrg.Fid) inner join t_org_company company on (adminOrg.fcontrolunitid = company.fid) where accView.Fnumber in ('6601002','6602007')     and assBal.FCURRENCYID='11111111-1111-1111-1111-111111111111DEB58FDC'  and assBal.FBalType=1  and assBal.FPeriodYear=?    ");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  806 */     paramList.add(Integer.valueOf(year));
/*  807 */     if (companyId != null) {
/*  808 */       builder.append(" and company.fid=?    ");
/*  809 */       paramList.add(companyId);
/*      */     } 
/*      */     
/*  812 */     builder.append(
/*  813 */         " group by company.fid,company.fname_l2,adminOrg.Fid,adminOrg.Fname_L2,person.fid,person.fname_l2,assBal.FPeriodYear,assBal.FPeriodNumber union all select  company.fid companyId,         company.fname_l2 companyName,         adminOrg.Fid adminOrgId,         adminOrg.Fname_L2 adminOrgName,         person.fid as personId,          person.fname_l2 as personName,          '3' as accViewNumber,          assBal.FPeriodYear as periodYear,         assBal.FPeriodNumber as periodNumber,          sum(assBal.FDebitLocal) as debitAmount from T_GL_AssistBalance assBal inner join T_BD_AccountView accView on assBal.FACCOUNTID = accView.Fid inner join T_BD_AssistantHG assHG on assBal.FASSISTGRPID = assHG.Fid inner join T_BD_Period periodd on assBal.FPERIODID = periodd.fid inner join t_BD_person person on (assHG.Fpersonid = person.fid) inner join T_ORG_PositionMember posMember on (person.fid = posMember.Fpersonid and posMember.Fisprimary = 1) inner join T_ORG_POSITION position on (posMember.Fpositionid = position.fid) inner join t_org_admin adminOrg on (position.fadminorgunitid = adminOrg.Fid) inner join t_org_company company on (adminOrg.fcontrolunitid = company.fid) where accView.Fnumber in ('6601008','6602017')     and assBal.FCURRENCYID='11111111-1111-1111-1111-111111111111DEB58FDC'  and assBal.FBalType=1  and assBal.FPeriodYear=?    ");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  841 */     paramList.add(Integer.valueOf(year));
/*  842 */     if (companyId != null) {
/*  843 */       builder.append(" and company.fid=?    ");
/*  844 */       paramList.add(companyId);
/*      */     } 
/*      */     
/*  847 */     builder.append(
/*  848 */         " group by company.fid,company.fname_l2,adminOrg.Fid,adminOrg.Fname_L2,person.fid,person.fname_l2,assBal.FPeriodYear,assBal.FPeriodNumber order by companyId,adminOrgId,personId");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  857 */     return FMIsqlFacadeFactory.getRemoteInstance().executeQuery(builder.toString(), paramList.toArray());
/*      */   }
/*      */   
/*      */   protected void setTableStateRow() {
/*  861 */     this.tblMain.getGroupManager().setGroup(true);
/*  862 */     this.tblMain.getGroupManager().setTotalize(true);
/*  863 */     IRow totalRow = this.tblMain.getGroupManager().getStatRowTemplate(-1);
/*  864 */     totalRow.getStyleAttributes().setBackground(Color.yellow);
/*  865 */     totalRow.getCell("company").setValue("合计");
/*  866 */     totalRow.getCell("company").getStyleAttributes().setBackground(Color.yellow);
/*      */     
/*  868 */     String[] cols = { "totalAmtFee1", "totalAmtFee2", "totalAmtFee3", 
/*  869 */         "month1Fee1", "month1Fee2", "month1Fee3", 
/*  870 */         "month2Fee1", "month2Fee2", "month2Fee3", 
/*  871 */         "month3Fee1", "month3Fee2", "month3Fee3", 
/*  872 */         "month4Fee1", "month4Fee2", "month4Fee3", 
/*  873 */         "month5Fee1", "month5Fee2", "month5Fee3", 
/*  874 */         "month6Fee1", "month6Fee2", "month6Fee3", 
/*  875 */         "month7Fee1", "month7Fee2", "month7Fee3", 
/*  876 */         "month8Fee1", "month8Fee2", "month8Fee3", 
/*  877 */         "month9Fee1", "month9Fee2", "month9Fee3", 
/*  878 */         "month10Fee1", "month10Fee2", "month10Fee3", 
/*  879 */         "month11Fee1", "month11Fee2", "month11Fee3", 
/*  880 */         "month12Fee1", "month12Fee2", "month12Fee3" }; byte b; int i;
/*      */     String[] arrayOfString1;
/*  882 */     for (i = (arrayOfString1 = cols).length, b = 0; b < i; ) { String colName = arrayOfString1[b];
/*  883 */       ICell cell4Total = totalRow.getCell(colName);
/*  884 */       if (cell4Total != null) {
/*  885 */         cell4Total.getStyleAttributes().setHorizontalAlign(Styles.HorizontalAlignment.RIGHT);
/*  886 */         cell4Total.getStyleAttributes().setNumberFormat("#,##0.00");
/*  887 */         cell4Total.getStyleAttributes().setBackground(Color.yellow);
/*  888 */         cell4Total.setExpressions("SUM");
/*      */       } 
/*      */       b++; }
/*      */   
/*      */   }
/*      */   private RptTableHeader constructTableHeader() {
/*  894 */     RptTableHeader header = new RptTableHeader();
/*  895 */     RptTableColumn company = new RptTableColumn("company");
/*  896 */     header.addColumn(company);
/*  897 */     RptTableColumn department = new RptTableColumn("department");
/*  898 */     header.addColumn(department);
/*  899 */     RptTableColumn person = new RptTableColumn("person");
/*  900 */     header.addColumn(person);
/*  901 */     RptTableColumn totalAmtFee1 = new RptTableColumn("totalAmtFee1");
/*  902 */     totalAmtFee1.setAligment(2);
/*  903 */     totalAmtFee1.setFormatPattern("##,##0.00");
/*  904 */     header.addColumn(totalAmtFee1);
/*  905 */     RptTableColumn totalAmtFee2 = new RptTableColumn("totalAmtFee2");
/*  906 */     totalAmtFee2.setAligment(2);
/*  907 */     totalAmtFee2.setFormatPattern("##,##0.00");
/*  908 */     header.addColumn(totalAmtFee2);
/*  909 */     RptTableColumn totalAmtFee3 = new RptTableColumn("totalAmtFee3");
/*  910 */     totalAmtFee3.setAligment(2);
/*  911 */     totalAmtFee3.setFormatPattern("##,##0.00");
/*  912 */     header.addColumn(totalAmtFee3);
/*  913 */     RptTableColumn month1Fee1 = new RptTableColumn("month1Fee1");
/*  914 */     month1Fee1.setAligment(2);
/*  915 */     month1Fee1.setFormatPattern("##,##0.00");
/*  916 */     header.addColumn(month1Fee1);
/*  917 */     RptTableColumn month1Fee2 = new RptTableColumn("month1Fee2");
/*  918 */     month1Fee2.setAligment(2);
/*  919 */     month1Fee2.setFormatPattern("##,##0.00");
/*  920 */     header.addColumn(month1Fee2);
/*  921 */     RptTableColumn month1Fee3 = new RptTableColumn("month1Fee3");
/*  922 */     month1Fee3.setAligment(2);
/*  923 */     month1Fee3.setFormatPattern("##,##0.00");
/*  924 */     header.addColumn(month1Fee3);
/*  925 */     RptTableColumn month2Fee1 = new RptTableColumn("month2Fee1");
/*  926 */     month2Fee1.setAligment(2);
/*  927 */     month2Fee1.setFormatPattern("##,##0.00");
/*  928 */     header.addColumn(month2Fee1);
/*  929 */     RptTableColumn month2Fee2 = new RptTableColumn("month2Fee2");
/*  930 */     month2Fee2.setAligment(2);
/*  931 */     month2Fee2.setFormatPattern("##,##0.00");
/*  932 */     header.addColumn(month2Fee2);
/*  933 */     RptTableColumn month2Fee3 = new RptTableColumn("month2Fee3");
/*  934 */     month2Fee3.setAligment(2);
/*  935 */     month2Fee3.setFormatPattern("##,##0.00");
/*  936 */     header.addColumn(month2Fee3);
/*  937 */     RptTableColumn month3Fee1 = new RptTableColumn("month3Fee1");
/*  938 */     month3Fee1.setAligment(2);
/*  939 */     month3Fee1.setFormatPattern("##,##0.00");
/*  940 */     header.addColumn(month3Fee1);
/*  941 */     RptTableColumn month3Fee2 = new RptTableColumn("month3Fee2");
/*  942 */     month3Fee2.setAligment(2);
/*  943 */     month3Fee2.setFormatPattern("##,##0.00");
/*  944 */     header.addColumn(month3Fee2);
/*  945 */     RptTableColumn month3Fee3 = new RptTableColumn("month3Fee3");
/*  946 */     month3Fee3.setAligment(2);
/*  947 */     month3Fee3.setFormatPattern("##,##0.00");
/*  948 */     header.addColumn(month3Fee3);
/*  949 */     RptTableColumn month4Fee1 = new RptTableColumn("month4Fee1");
/*  950 */     month4Fee1.setAligment(2);
/*  951 */     month4Fee1.setFormatPattern("##,##0.00");
/*  952 */     header.addColumn(month4Fee1);
/*  953 */     RptTableColumn month4Fee2 = new RptTableColumn("month4Fee2");
/*  954 */     month4Fee2.setAligment(2);
/*  955 */     month4Fee2.setFormatPattern("##,##0.00");
/*  956 */     header.addColumn(month4Fee2);
/*  957 */     RptTableColumn month4Fee3 = new RptTableColumn("month4Fee3");
/*  958 */     month4Fee3.setAligment(2);
/*  959 */     month4Fee3.setFormatPattern("##,##0.00");
/*  960 */     header.addColumn(month4Fee3);
/*  961 */     RptTableColumn month5Fee1 = new RptTableColumn("month5Fee1");
/*  962 */     month5Fee1.setAligment(2);
/*  963 */     month5Fee1.setFormatPattern("##,##0.00");
/*  964 */     header.addColumn(month5Fee1);
/*  965 */     RptTableColumn month5Fee2 = new RptTableColumn("month5Fee2");
/*  966 */     month5Fee2.setAligment(2);
/*  967 */     month5Fee2.setFormatPattern("##,##0.00");
/*  968 */     header.addColumn(month5Fee2);
/*  969 */     RptTableColumn month5Fee3 = new RptTableColumn("month5Fee3");
/*  970 */     month5Fee3.setAligment(2);
/*  971 */     month5Fee3.setFormatPattern("##,##0.00");
/*  972 */     header.addColumn(month5Fee3);
/*  973 */     RptTableColumn month6Fee1 = new RptTableColumn("month6Fee1");
/*  974 */     month6Fee1.setAligment(2);
/*  975 */     month6Fee1.setFormatPattern("##,##0.00");
/*  976 */     header.addColumn(month6Fee1);
/*  977 */     RptTableColumn month6Fee2 = new RptTableColumn("month6Fee2");
/*  978 */     month6Fee2.setAligment(2);
/*  979 */     month6Fee2.setFormatPattern("##,##0.00");
/*  980 */     header.addColumn(month6Fee2);
/*  981 */     RptTableColumn month6Fee3 = new RptTableColumn("month6Fee3");
/*  982 */     month6Fee3.setAligment(2);
/*  983 */     month6Fee3.setFormatPattern("##,##0.00");
/*  984 */     header.addColumn(month6Fee3);
/*  985 */     RptTableColumn month7Fee1 = new RptTableColumn("month7Fee1");
/*  986 */     month7Fee1.setAligment(2);
/*  987 */     month7Fee1.setFormatPattern("##,##0.00");
/*  988 */     header.addColumn(month7Fee1);
/*  989 */     RptTableColumn month7Fee2 = new RptTableColumn("month7Fee2");
/*  990 */     month7Fee2.setAligment(2);
/*  991 */     month7Fee2.setFormatPattern("##,##0.00");
/*  992 */     header.addColumn(month7Fee2);
/*  993 */     RptTableColumn month7Fee3 = new RptTableColumn("month7Fee3");
/*  994 */     month7Fee3.setAligment(2);
/*  995 */     month7Fee3.setFormatPattern("##,##0.00");
/*  996 */     header.addColumn(month7Fee3);
/*  997 */     RptTableColumn month8Fee1 = new RptTableColumn("month8Fee1");
/*  998 */     month8Fee1.setAligment(2);
/*  999 */     month8Fee1.setFormatPattern("##,##0.00");
/* 1000 */     header.addColumn(month8Fee1);
/* 1001 */     RptTableColumn month8Fee2 = new RptTableColumn("month8Fee2");
/* 1002 */     month8Fee2.setAligment(2);
/* 1003 */     month8Fee2.setFormatPattern("##,##0.00");
/* 1004 */     header.addColumn(month8Fee2);
/* 1005 */     RptTableColumn month8Fee3 = new RptTableColumn("month8Fee3");
/* 1006 */     month8Fee3.setAligment(2);
/* 1007 */     month8Fee3.setFormatPattern("##,##0.00");
/* 1008 */     header.addColumn(month8Fee3);
/* 1009 */     RptTableColumn month9Fee1 = new RptTableColumn("month9Fee1");
/* 1010 */     month9Fee1.setAligment(2);
/* 1011 */     month9Fee1.setFormatPattern("##,##0.00");
/* 1012 */     header.addColumn(month9Fee1);
/* 1013 */     RptTableColumn month9Fee2 = new RptTableColumn("month9Fee2");
/* 1014 */     month9Fee2.setAligment(2);
/* 1015 */     month9Fee2.setFormatPattern("##,##0.00");
/* 1016 */     header.addColumn(month9Fee2);
/* 1017 */     RptTableColumn month9Fee3 = new RptTableColumn("month9Fee3");
/* 1018 */     month9Fee3.setAligment(2);
/* 1019 */     month9Fee3.setFormatPattern("##,##0.00");
/* 1020 */     header.addColumn(month9Fee3);
/* 1021 */     RptTableColumn month10Fee1 = new RptTableColumn("month10Fee1");
/* 1022 */     month10Fee1.setAligment(2);
/* 1023 */     month10Fee1.setFormatPattern("##,##0.00");
/* 1024 */     header.addColumn(month10Fee1);
/* 1025 */     RptTableColumn month10Fee2 = new RptTableColumn("month10Fee2");
/* 1026 */     month10Fee2.setAligment(2);
/* 1027 */     month10Fee2.setFormatPattern("##,##0.00");
/* 1028 */     header.addColumn(month10Fee2);
/* 1029 */     RptTableColumn month10Fee3 = new RptTableColumn("month10Fee3");
/* 1030 */     month10Fee3.setAligment(2);
/* 1031 */     month10Fee3.setFormatPattern("##,##0.00");
/* 1032 */     header.addColumn(month10Fee3);
/* 1033 */     RptTableColumn month11Fee1 = new RptTableColumn("month11Fee1");
/* 1034 */     month11Fee1.setAligment(2);
/* 1035 */     month11Fee1.setFormatPattern("##,##0.00");
/* 1036 */     header.addColumn(month11Fee1);
/* 1037 */     RptTableColumn month11Fee2 = new RptTableColumn("month11Fee2");
/* 1038 */     month11Fee2.setAligment(2);
/* 1039 */     month11Fee2.setFormatPattern("##,##0.00");
/* 1040 */     header.addColumn(month11Fee2);
/* 1041 */     RptTableColumn month11Fee3 = new RptTableColumn("month11Fee3");
/* 1042 */     month11Fee3.setAligment(2);
/* 1043 */     month11Fee3.setFormatPattern("##,##0.00");
/* 1044 */     header.addColumn(month11Fee3);
/* 1045 */     RptTableColumn month12Fee1 = new RptTableColumn("month12Fee1");
/* 1046 */     month12Fee1.setAligment(2);
/* 1047 */     month12Fee1.setFormatPattern("##,##0.00");
/* 1048 */     header.addColumn(month12Fee1);
/* 1049 */     RptTableColumn month12Fee2 = new RptTableColumn("month12Fee2");
/* 1050 */     month12Fee2.setAligment(2);
/* 1051 */     month12Fee2.setFormatPattern("##,##0.00");
/* 1052 */     header.addColumn(month12Fee2);
/* 1053 */     RptTableColumn month12Fee3 = new RptTableColumn("month12Fee3");
/* 1054 */     month12Fee3.setAligment(2);
/* 1055 */     month12Fee3.setFormatPattern("##,##0.00");
/* 1056 */     header.addColumn(month12Fee3);
/*      */     
/* 1058 */     String[][] labels = { { 
/* 1059 */           "公司名称", "部门名称", "个人名称", "实际金额（合计）", "实际金额（合计）", "实际金额（合计）", 
/* 1060 */           "1月", "1月", "1月", "2月", "2月", "2月", 
/* 1061 */           "3月", "3月", "3月", "4月", "4月", "4月", 
/* 1062 */           "5月", "5月", "5月", "6月", "6月", "6月", 
/* 1063 */           "7月", "7月", "7月", "8月", "8月", "8月", 
/* 1064 */           "9月", "9月", "9月", "10月", "10月", "10月", 
/* 1065 */           "11月", "11月", "11月", "12月", "12月", "12月" }, { 
/* 1066 */           "公司名称", "部门名称", "个人名称", "差旅费", "招待费", "交通费", 
/* 1067 */           "差旅费", "招待费", "交通费", "差旅费", "招待费", "交通费", 
/* 1068 */           "差旅费", "招待费", "交通费", "差旅费", "招待费", "交通费", 
/* 1069 */           "差旅费", "招待费", "交通费", "差旅费", "招待费", "交通费", 
/* 1070 */           "差旅费", "招待费", "交通费", "差旅费", "招待费", "交通费", 
/* 1071 */           "差旅费", "招待费", "交通费", "差旅费", "招待费", "交通费", 
/* 1072 */           "差旅费", "招待费", "交通费", "差旅费", "招待费", "交通费" } };
/*      */     
/* 1074 */     header.setLabels((Object[][])labels, true);
/* 1075 */     return header;
/*      */   }
/*      */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\ThreeFundsReportUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */