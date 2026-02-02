/*     */ package com.kingdee.eas.custom.cbudget.client;
/*     */ 
/*     */ import com.kingdee.bos.appframework.client.servicebinding.ActionProxyFactory;
/*     */ import com.kingdee.bos.appframework.client.servicebinding.IBindService;
/*     */ import com.kingdee.bos.ctrl.kdf.table.KDTable;
/*     */ import com.kingdee.bos.ctrl.swing.KDButton;
/*     */ import com.kingdee.bos.ctrl.swing.KDDatePicker;
/*     */ import com.kingdee.bos.ctrl.swing.KDLabel;
/*     */ import com.kingdee.bos.ctrl.swing.KDLayout;
/*     */ import com.kingdee.bos.ctrl.swing.KDToolBar;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.dao.IObjectValue;
/*     */ import com.kingdee.bos.metadata.IMetaDataPK;
/*     */ import com.kingdee.bos.metadata.MetaDataPK;
/*     */ import com.kingdee.bos.ui.face.CoreUIObject;
/*     */ import com.kingdee.bos.ui.face.IItemAction;
/*     */ import com.kingdee.bos.ui.face.IUIObject;
/*     */ import com.kingdee.bos.ui.face.ItemAction;
/*     */ import com.kingdee.bos.ui.util.IUIActionPostman;
/*     */ import com.kingdee.bos.ui.util.ResourceBundleHelper;
/*     */ import com.kingdee.eas.framework.batchHandler.RequestContext;
/*     */ import com.kingdee.eas.framework.client.AbstractCoreUI;
/*     */ import com.kingdee.eas.framework.client.CoreUI;
/*     */ import com.kingdee.eas.framework.client.service.PermissionService;
/*     */ import java.awt.Component;
/*     */ import java.awt.LayoutManager;
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import javax.swing.Action;
/*     */ import javax.swing.JMenu;
/*     */ import javax.swing.JMenuItem;
/*     */ import org.apache.log4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractPayrollReportUI
/*     */   extends CoreUI
/*     */ {
/*  48 */   private static final Logger logger = CoreUIObject.getLogger(AbstractPayrollReportUI.class);
/*     */   protected KDLabel kDLabel1;
/*     */   protected KDDatePicker kDDatePickerFrom;
/*     */   protected KDLabel kDLabel2;
/*     */   protected KDDatePicker kDDatePickerTo;
/*     */   protected KDButton btnSearch;
/*     */   protected KDTable tblMain;
/*  55 */   protected ActionSearch actionSearch = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractPayrollReportUI() throws Exception {
/*  62 */     jbInit();
/*     */     
/*  64 */     initUIP();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void jbInit() throws Exception {
/*  72 */     this.resHelper = new ResourceBundleHelper(AbstractPayrollReportUI.class.getName());
/*  73 */     setUITitle(this.resHelper.getString("this.title"));
/*     */     
/*  75 */     this.actionSearch = new ActionSearch((IUIObject)this);
/*  76 */     getActionManager().registerAction("actionSearch", this.actionSearch);
/*  77 */     this.actionSearch.addService((IBindService)new PermissionService());
/*  78 */     this.kDLabel1 = new KDLabel();
/*  79 */     this.kDDatePickerFrom = new KDDatePicker();
/*  80 */     this.kDLabel2 = new KDLabel();
/*  81 */     this.kDDatePickerTo = new KDDatePicker();
/*  82 */     this.btnSearch = new KDButton();
/*  83 */     this.tblMain = new KDTable();
/*  84 */     this.kDLabel1.setName("kDLabel1");
/*  85 */     this.kDDatePickerFrom.setName("kDDatePickerFrom");
/*  86 */     this.kDLabel2.setName("kDLabel2");
/*  87 */     this.kDDatePickerTo.setName("kDDatePickerTo");
/*  88 */     this.btnSearch.setName("btnSearch");
/*  89 */     this.tblMain.setName("tblMain");
/*     */     
/*  91 */     this.btnPageSetup.setVisible(false);
/*  92 */     this.btnCloud.setVisible(false);
/*  93 */     this.btnXunTong.setVisible(false);
/*  94 */     this.kDSeparatorCloud.setVisible(false);
/*  95 */     this.menuItemPageSetup.setVisible(false);
/*  96 */     this.menuItemCloudFeed.setVisible(false);
/*  97 */     this.menuItemCloudScreen.setEnabled(false);
/*  98 */     this.menuItemCloudScreen.setVisible(false);
/*  99 */     this.menuItemCloudShare.setVisible(false);
/* 100 */     this.kdSeparatorFWFile1.setVisible(false);
/*     */     
/* 102 */     this.kDLabel1.setText(this.resHelper.getString("kDLabel1.text"));
/*     */ 
/*     */     
/* 105 */     this.kDLabel2.setText(this.resHelper.getString("kDLabel2.text"));
/*     */ 
/*     */     
/* 108 */     this.btnSearch.setAction((Action)ActionProxyFactory.getProxy(this.actionSearch, new Class[] { IItemAction.class }, getServiceContext()));
/* 109 */     this.btnSearch.setText(this.resHelper.getString("btnSearch.text"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 115 */     registerBindings();
/* 116 */     registerUIState();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public KDToolBar[] getUIMultiToolBar() {
/* 122 */     List list = new ArrayList();
/* 123 */     KDToolBar[] bars = super.getUIMultiToolBar();
/* 124 */     if (bars != null) {
/* 125 */       list.addAll(Arrays.asList(bars));
/*     */     }
/* 127 */     return (KDToolBar[])list.toArray((Object[])new KDToolBar[list.size()]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initUIContentLayout() {
/* 138 */     setBounds(new Rectangle(10, 10, 1013, 629));
/* 139 */     setLayout((LayoutManager)new KDLayout());
/* 140 */     putClientProperty("OriginalBounds", new Rectangle(10, 10, 1013, 629));
/* 141 */     this.kDLabel1.setBounds(new Rectangle(16, 10, 100, 19));
/* 142 */     add((Component)this.kDLabel1, new KDLayout.Constraints(16, 10, 100, 19, 0));
/* 143 */     this.kDDatePickerFrom.setBounds(new Rectangle(127, 10, 170, 19));
/* 144 */     add((Component)this.kDDatePickerFrom, new KDLayout.Constraints(127, 10, 170, 19, 0));
/* 145 */     this.kDLabel2.setBounds(new Rectangle(331, 10, 47, 19));
/* 146 */     add((Component)this.kDLabel2, new KDLayout.Constraints(331, 10, 47, 19, 0));
/* 147 */     this.kDDatePickerTo.setBounds(new Rectangle(381, 10, 170, 19));
/* 148 */     add((Component)this.kDDatePickerTo, new KDLayout.Constraints(381, 10, 170, 19, 0));
/* 149 */     this.btnSearch.setBounds(new Rectangle(584, 11, 73, 21));
/* 150 */     add((Component)this.btnSearch, new KDLayout.Constraints(584, 11, 73, 21, 0));
/* 151 */     this.tblMain.setBounds(new Rectangle(10, 42, 990, 575));
/* 152 */     add((Component)this.tblMain, new KDLayout.Constraints(10, 42, 990, 575, 46));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initUIMenuBarLayout() {
/* 162 */     this.menuBar.add((JMenu)this.menuFile);
/* 163 */     this.menuBar.add((JMenu)this.menuTool);
/* 164 */     this.menuBar.add((JMenu)this.MenuService);
/* 165 */     this.menuBar.add((JMenu)this.menuHelp);
/*     */     
/* 167 */     this.menuFile.add((JMenuItem)this.menuItemPageSetup);
/* 168 */     this.menuFile.add((Component)this.kDSeparator1);
/* 169 */     this.menuFile.add((JMenuItem)this.menuItemCloudFeed);
/* 170 */     this.menuFile.add((JMenuItem)this.menuItemCloudScreen);
/* 171 */     this.menuFile.add((JMenuItem)this.menuItemCloudShare);
/* 172 */     this.menuFile.add((Component)this.kdSeparatorFWFile1);
/* 173 */     this.menuFile.add((JMenuItem)this.menuItemExitCurrent);
/*     */     
/* 175 */     this.menuTool.add((JMenuItem)this.menuItemSendMessage);
/* 176 */     this.menuTool.add((JMenuItem)this.menuItemCalculator);
/* 177 */     this.menuTool.add((JMenuItem)this.menuItemToolBarCustom);
/*     */     
/* 179 */     this.MenuService.add((JMenuItem)this.MenuItemKnowStore);
/* 180 */     this.MenuService.add((JMenuItem)this.MenuItemAnwser);
/* 181 */     this.MenuService.add((Component)this.SepratorService);
/* 182 */     this.MenuService.add((JMenuItem)this.MenuItemRemoteAssist);
/*     */     
/* 184 */     this.menuHelp.add((JMenuItem)this.menuItemHelp);
/* 185 */     this.menuHelp.add((Component)this.kDSeparator12);
/* 186 */     this.menuHelp.add((JMenuItem)this.menuItemRegPro);
/* 187 */     this.menuHelp.add((JMenuItem)this.menuItemPersonalSite);
/* 188 */     this.menuHelp.add(this.helpseparatorDiv);
/* 189 */     this.menuHelp.add((JMenuItem)this.menuitemProductval);
/* 190 */     this.menuHelp.add((Component)this.kDSeparatorProduct);
/* 191 */     this.menuHelp.add((JMenuItem)this.menuItemAbout);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initUIToolBarLayout() {
/* 200 */     this.toolBar.add((Component)this.btnPageSetup);
/* 201 */     this.toolBar.add((Component)this.btnCloud);
/* 202 */     this.toolBar.add((Component)this.btnXunTong);
/* 203 */     this.toolBar.add((Component)this.kDSeparatorCloud);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void registerBindings() {}
/*     */ 
/*     */   
/*     */   private void registerUIState() {}
/*     */ 
/*     */   
/*     */   public String getUIHandlerClassName() {
/* 215 */     return "com.kingdee.eas.custom.cbudget.app.PayrollReportUIHandler";
/*     */   }
/*     */   public IUIActionPostman prepareInit() {
/* 218 */     IUIActionPostman clientHanlder = super.prepareInit();
/* 219 */     if (clientHanlder != null) {
/* 220 */       RequestContext request = new RequestContext();
/* 221 */       request.setClassName(getUIHandlerClassName());
/* 222 */       clientHanlder.setRequestContext((Serializable)request);
/*     */     } 
/* 224 */     return clientHanlder;
/*     */   }
/*     */   
/*     */   public boolean isPrepareInit() {
/* 228 */     return false;
/*     */   }
/*     */   protected void initUIP() {
/* 231 */     super.initUIP();
/*     */   }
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
/*     */   public void setDataObject(IObjectValue dataObject) {
/* 244 */     IObjectValue ov = dataObject;
/* 245 */     super.setDataObject(ov);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadFields() {
/* 253 */     this.dataBinder.loadFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void storeFields() {
/* 260 */     this.dataBinder.storeFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void registerValidator() {
/* 267 */     getValidateHelper().setCustomValidator(getValidator());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOprtState(String oprtType) {
/* 277 */     super.setOprtState(oprtType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionSearch_actionPerformed(ActionEvent e) throws Exception {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RequestContext prepareActionSearch(IItemAction itemAction) throws Exception {
/* 289 */     RequestContext request = new RequestContext();
/* 290 */     if (request != null) {
/* 291 */       request.setClassName(getUIHandlerClassName());
/*     */     }
/* 293 */     return request;
/*     */   }
/*     */   
/*     */   public boolean isPrepareActionSearch() {
/* 297 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected class ActionSearch
/*     */     extends ItemAction
/*     */   {
/*     */     public ActionSearch() {
/* 307 */       this((IUIObject)null);
/*     */     }
/*     */ 
/*     */     
/*     */     public ActionSearch(IUIObject uiObject) {
/* 312 */       super(uiObject);
/*     */       
/* 314 */       String _tempStr = null;
/* 315 */       setEnabled(false);
/* 316 */       _tempStr = resHelper.getString("ActionSearch.SHORT_DESCRIPTION");
/* 317 */       putValue("ShortDescription", _tempStr);
/* 318 */       _tempStr = resHelper.getString("ActionSearch.LONG_DESCRIPTION");
/* 319 */       putValue("LongDescription", _tempStr);
/* 320 */       _tempStr = resHelper.getString("ActionSearch.NAME");
/* 321 */       putValue("Name", _tempStr);
/*     */     }
/*     */ 
/*     */     
/*     */     public void actionPerformed(ActionEvent e) {
/* 326 */       AbstractPayrollReportUI.this.getUIContext().put("ORG.PK", AbstractPayrollReportUI.this.getOrgPK(this));
/* 327 */       innerActionPerformed("eas", (CoreUIObject)AbstractPayrollReportUI.this, "ActionSearch", "actionSearch_actionPerformed", e);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IMetaDataPK getMetaDataPK() {
/* 336 */     return (IMetaDataPK)new MetaDataPK("com.kingdee.eas.custom.cbudget.client", "PayrollReportUI");
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\AbstractPayrollReportUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */