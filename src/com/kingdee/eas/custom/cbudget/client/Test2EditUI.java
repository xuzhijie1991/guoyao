/*     */ package com.kingdee.eas.custom.cbudget.client;
/*     */ 
/*     */ import com.kingdee.bos.dao.IObjectValue;
/*     */ import com.kingdee.bos.ui.face.CoreUIObject;
/*     */ import com.kingdee.eas.base.permission.UserInfo;
/*     */ import com.kingdee.eas.common.client.SysContext;
/*     */ import com.kingdee.eas.custom.cbudget.Test2Factory;
/*     */ import com.kingdee.eas.custom.cbudget.Test2Info;
/*     */ import com.kingdee.eas.framework.ICoreBase;
/*     */ import java.awt.event.ActionEvent;
import org.apache.log4j.Logger;
/*     */ 
/*     */ 
/*     */ public class Test2EditUI
/*     */   extends AbstractTest2EditUI
/*     */ {
public Test2EditUI() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
/*  17 */   private static final Logger logger = CoreUIObject.getLogger(Test2EditUI.class);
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
/*     */   public void loadFields() {
/*  31 */     super.loadFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void storeFields() {
/*  39 */     super.storeFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPageSetup_actionPerformed(ActionEvent e) throws Exception {
/*  47 */     super.actionPageSetup_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExitCurrent_actionPerformed(ActionEvent e) throws Exception {
/*  55 */     super.actionExitCurrent_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionHelp_actionPerformed(ActionEvent e) throws Exception {
/*  63 */     super.actionHelp_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionAbout_actionPerformed(ActionEvent e) throws Exception {
/*  71 */     super.actionAbout_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionOnLoad_actionPerformed(ActionEvent e) throws Exception {
/*  79 */     super.actionOnLoad_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionSendMessage_actionPerformed(ActionEvent e) throws Exception {
/*  87 */     super.actionSendMessage_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCalculator_actionPerformed(ActionEvent e) throws Exception {
/*  95 */     super.actionCalculator_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExport_actionPerformed(ActionEvent e) throws Exception {
/* 103 */     super.actionExport_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExportSelected_actionPerformed(ActionEvent e) throws Exception {
/* 111 */     super.actionExportSelected_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionRegProduct_actionPerformed(ActionEvent e) throws Exception {
/* 119 */     super.actionRegProduct_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPersonalSite_actionPerformed(ActionEvent e) throws Exception {
/* 127 */     super.actionPersonalSite_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionProcductVal_actionPerformed(ActionEvent e) throws Exception {
/* 135 */     super.actionProcductVal_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExportSave_actionPerformed(ActionEvent e) throws Exception {
/* 143 */     super.actionExportSave_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExportSelectedSave_actionPerformed(ActionEvent e) throws Exception {
/* 151 */     super.actionExportSelectedSave_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionKnowStore_actionPerformed(ActionEvent e) throws Exception {
/* 159 */     super.actionKnowStore_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionAnswer_actionPerformed(ActionEvent e) throws Exception {
/* 167 */     super.actionAnswer_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionRemoteAssist_actionPerformed(ActionEvent e) throws Exception {
/* 175 */     super.actionRemoteAssist_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPopupCopy_actionPerformed(ActionEvent e) throws Exception {
/* 183 */     super.actionPopupCopy_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionHTMLForMail_actionPerformed(ActionEvent e) throws Exception {
/* 191 */     super.actionHTMLForMail_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExcelForMail_actionPerformed(ActionEvent e) throws Exception {
/* 199 */     super.actionExcelForMail_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionHTMLForRpt_actionPerformed(ActionEvent e) throws Exception {
/* 207 */     super.actionHTMLForRpt_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionExcelForRpt_actionPerformed(ActionEvent e) throws Exception {
/* 215 */     super.actionExcelForRpt_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionLinkForRpt_actionPerformed(ActionEvent e) throws Exception {
/* 223 */     super.actionLinkForRpt_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPopupPaste_actionPerformed(ActionEvent e) throws Exception {
/* 231 */     super.actionPopupPaste_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionToolBarCustom_actionPerformed(ActionEvent e) throws Exception {
/* 239 */     super.actionToolBarCustom_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloudFeed_actionPerformed(ActionEvent e) throws Exception {
/* 247 */     super.actionCloudFeed_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloudShare_actionPerformed(ActionEvent e) throws Exception {
/* 255 */     super.actionCloudShare_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloudScreen_actionPerformed(ActionEvent e) throws Exception {
/* 263 */     super.actionCloudScreen_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionXunTongFeed_actionPerformed(ActionEvent e) throws Exception {
/* 271 */     super.actionXunTongFeed_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionSave_actionPerformed(ActionEvent e) throws Exception {
/* 279 */     super.actionSave_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionSubmit_actionPerformed(ActionEvent e) throws Exception {
/* 287 */     super.actionSubmit_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCancel_actionPerformed(ActionEvent e) throws Exception {
/* 295 */     super.actionCancel_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCancelCancel_actionPerformed(ActionEvent e) throws Exception {
/* 303 */     super.actionCancelCancel_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionFirst_actionPerformed(ActionEvent e) throws Exception {
/* 311 */     super.actionFirst_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPre_actionPerformed(ActionEvent e) throws Exception {
/* 319 */     super.actionPre_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionNext_actionPerformed(ActionEvent e) throws Exception {
/* 327 */     super.actionNext_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionLast_actionPerformed(ActionEvent e) throws Exception {
/* 335 */     super.actionLast_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPrint_actionPerformed(ActionEvent e) throws Exception {
/* 343 */     super.actionPrint_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPrintPreview_actionPerformed(ActionEvent e) throws Exception {
/* 351 */     super.actionPrintPreview_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCopy_actionPerformed(ActionEvent e) throws Exception {
/* 359 */     super.actionCopy_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionAddNew_actionPerformed(ActionEvent e) throws Exception {
/* 367 */     super.actionAddNew_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionEdit_actionPerformed(ActionEvent e) throws Exception {
/* 375 */     super.actionEdit_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionRemove_actionPerformed(ActionEvent e) throws Exception {
/* 383 */     super.actionRemove_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionAttachment_actionPerformed(ActionEvent e) throws Exception {
/* 391 */     super.actionAttachment_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionSubmitOption_actionPerformed(ActionEvent e) throws Exception {
/* 399 */     super.actionSubmitOption_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionReset_actionPerformed(ActionEvent e) throws Exception {
/* 407 */     super.actionReset_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionMsgFormat_actionPerformed(ActionEvent e) throws Exception {
/* 415 */     super.actionMsgFormat_actionPerformed(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ICoreBase getBizInterface() throws Exception {
/* 423 */     return (ICoreBase)Test2Factory.getRemoteInstance();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected IObjectValue createNewData() {
/* 431 */     Test2Info objectValue = new Test2Info();
/* 432 */     objectValue.setCreator((UserInfo)SysContext.getSysContext().getCurrentUser());
/*     */     
/* 434 */     return (IObjectValue)objectValue;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\Test2EditUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */