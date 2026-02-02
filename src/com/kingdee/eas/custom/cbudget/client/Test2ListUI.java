/*     */ package com.kingdee.eas.custom.cbudget.client;
/*     */ 
/*     */ import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent;
/*     */ import com.kingdee.bos.dao.IObjectValue;
/*     */ import com.kingdee.bos.ui.face.CoreUIObject;
/*     */ import com.kingdee.eas.custom.cbudget.Test2Factory;
/*     */ import com.kingdee.eas.custom.cbudget.Test2Info;
/*     */ import com.kingdee.eas.framework.ICoreBase;
/*     */ import java.awt.event.ActionEvent;
import org.apache.log4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Test2ListUI
/*     */   extends AbstractTest2ListUI
/*     */ {
public Test2ListUI() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
/*  17 */   private static final Logger logger = CoreUIObject.getLogger(Test2ListUI.class);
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
/*     */   public void storeFields() {
/*  32 */     super.storeFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void tblMain_tableClicked(KDTMouseEvent e) throws Exception {
/*  40 */     super.tblMain_tableClicked(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void menuItemImportData_actionPerformed(ActionEvent e) throws Exception {
/*  48 */     super.menuItemImportData_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPageSetup_actionPerformed(ActionEvent e) throws Exception {
/*  56 */     super.actionPageSetup_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExitCurrent_actionPerformed(ActionEvent e) throws Exception {
/*  64 */     super.actionExitCurrent_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionHelp_actionPerformed(ActionEvent e) throws Exception {
/*  72 */     super.actionHelp_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionAbout_actionPerformed(ActionEvent e) throws Exception {
/*  80 */     super.actionAbout_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionOnLoad_actionPerformed(ActionEvent e) throws Exception {
/*  88 */     super.actionOnLoad_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionSendMessage_actionPerformed(ActionEvent e) throws Exception {
/*  96 */     super.actionSendMessage_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCalculator_actionPerformed(ActionEvent e) throws Exception {
/* 104 */     super.actionCalculator_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExport_actionPerformed(ActionEvent e) throws Exception {
/* 112 */     super.actionExport_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExportSelected_actionPerformed(ActionEvent e) throws Exception {
/* 120 */     super.actionExportSelected_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionRegProduct_actionPerformed(ActionEvent e) throws Exception {
/* 128 */     super.actionRegProduct_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPersonalSite_actionPerformed(ActionEvent e) throws Exception {
/* 136 */     super.actionPersonalSite_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionProcductVal_actionPerformed(ActionEvent e) throws Exception {
/* 144 */     super.actionProcductVal_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExportSave_actionPerformed(ActionEvent e) throws Exception {
/* 152 */     super.actionExportSave_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExportSelectedSave_actionPerformed(ActionEvent e) throws Exception {
/* 160 */     super.actionExportSelectedSave_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionKnowStore_actionPerformed(ActionEvent e) throws Exception {
/* 168 */     super.actionKnowStore_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionAnswer_actionPerformed(ActionEvent e) throws Exception {
/* 176 */     super.actionAnswer_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionRemoteAssist_actionPerformed(ActionEvent e) throws Exception {
/* 184 */     super.actionRemoteAssist_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPopupCopy_actionPerformed(ActionEvent e) throws Exception {
/* 192 */     super.actionPopupCopy_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionHTMLForMail_actionPerformed(ActionEvent e) throws Exception {
/* 200 */     super.actionHTMLForMail_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExcelForMail_actionPerformed(ActionEvent e) throws Exception {
/* 208 */     super.actionExcelForMail_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionHTMLForRpt_actionPerformed(ActionEvent e) throws Exception {
/* 216 */     super.actionHTMLForRpt_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExcelForRpt_actionPerformed(ActionEvent e) throws Exception {
/* 224 */     super.actionExcelForRpt_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionLinkForRpt_actionPerformed(ActionEvent e) throws Exception {
/* 232 */     super.actionLinkForRpt_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPopupPaste_actionPerformed(ActionEvent e) throws Exception {
/* 240 */     super.actionPopupPaste_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionToolBarCustom_actionPerformed(ActionEvent e) throws Exception {
/* 248 */     super.actionToolBarCustom_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloudFeed_actionPerformed(ActionEvent e) throws Exception {
/* 256 */     super.actionCloudFeed_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloudShare_actionPerformed(ActionEvent e) throws Exception {
/* 264 */     super.actionCloudShare_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloudScreen_actionPerformed(ActionEvent e) throws Exception {
/* 272 */     super.actionCloudScreen_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionXunTongFeed_actionPerformed(ActionEvent e) throws Exception {
/* 280 */     super.actionXunTongFeed_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionAddNew_actionPerformed(ActionEvent e) throws Exception {
/* 288 */     super.actionAddNew_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionView_actionPerformed(ActionEvent e) throws Exception {
/* 296 */     super.actionView_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionEdit_actionPerformed(ActionEvent e) throws Exception {
/* 304 */     super.actionEdit_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionRemove_actionPerformed(ActionEvent e) throws Exception {
/* 312 */     super.actionRemove_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionRefresh_actionPerformed(ActionEvent e) throws Exception {
/* 320 */     super.actionRefresh_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPrint_actionPerformed(ActionEvent e) throws Exception {
/* 328 */     super.actionPrint_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPrintPreview_actionPerformed(ActionEvent e) throws Exception {
/* 336 */     super.actionPrintPreview_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionLocate_actionPerformed(ActionEvent e) throws Exception {
/* 344 */     super.actionLocate_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionQuery_actionPerformed(ActionEvent e) throws Exception {
/* 352 */     super.actionQuery_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionImportData_actionPerformed(ActionEvent e) throws Exception {
/* 360 */     super.actionImportData_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionAttachment_actionPerformed(ActionEvent e) throws Exception {
/* 368 */     super.actionAttachment_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExportData_actionPerformed(ActionEvent e) throws Exception {
/* 376 */     super.actionExportData_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionToExcel_actionPerformed(ActionEvent e) throws Exception {
/* 384 */     super.actionToExcel_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionStartWorkFlow_actionPerformed(ActionEvent e) throws Exception {
/* 392 */     super.actionStartWorkFlow_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPublishReport_actionPerformed(ActionEvent e) throws Exception {
/* 400 */     super.actionPublishReport_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCancel_actionPerformed(ActionEvent e) throws Exception {
/* 408 */     super.actionCancel_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCancelCancel_actionPerformed(ActionEvent e) throws Exception {
/* 416 */     super.actionCancelCancel_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionQueryScheme_actionPerformed(ActionEvent e) throws Exception {
/* 424 */     super.actionQueryScheme_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ICoreBase getBizInterface() throws Exception {
/* 432 */     return (ICoreBase)Test2Factory.getRemoteInstance();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected IObjectValue createNewData() {
/* 440 */     Test2Info objectValue = new Test2Info();
/*     */     
/* 442 */     return (IObjectValue)objectValue;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\Test2ListUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */