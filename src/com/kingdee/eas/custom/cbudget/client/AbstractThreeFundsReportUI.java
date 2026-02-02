/*     */ package com.kingdee.eas.custom.cbudget.client;
/*     */ 
/*     */ import com.kingdee.bos.appframework.client.servicebinding.ActionProxyFactory;
/*     */ import com.kingdee.bos.appframework.client.servicebinding.IBindService;
/*     */ import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
/*     */ import com.kingdee.bos.ctrl.kdf.table.KDTable;
/*     */ import com.kingdee.bos.ctrl.swing.KDButton;
/*     */ import com.kingdee.bos.ctrl.swing.KDLabel;
/*     */ import com.kingdee.bos.ctrl.swing.KDLayout;
/*     */ import com.kingdee.bos.ctrl.swing.KDNumberTextField;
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
/*     */ public abstract class AbstractThreeFundsReportUI
/*     */   extends CoreUI
/*     */ {
/*  48 */   private static final Logger logger = CoreUIObject.getLogger(AbstractThreeFundsReportUI.class);
/*     */   protected KDButton btnSearch;
/*     */   protected KDTable tblMain;
/*     */   protected KDLabel kDLabel1;
/*     */   protected KDLabel kDLabel2;
/*     */   protected KDBizPromptBox kDCompany;
/*     */   protected KDNumberTextField kDYear;
/*  55 */   protected ActionSearch actionSearch = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractThreeFundsReportUI() throws Exception {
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
/*  72 */     this.resHelper = new ResourceBundleHelper(AbstractThreeFundsReportUI.class.getName());
/*  73 */     setUITitle(this.resHelper.getString("this.title"));
/*     */     
/*  75 */     this.actionSearch = new ActionSearch((IUIObject)this);
/*  76 */     getActionManager().registerAction("actionSearch", this.actionSearch);
/*  77 */     this.actionSearch.addService((IBindService)new PermissionService());
/*  78 */     this.btnSearch = new KDButton();
/*  79 */     this.tblMain = new KDTable();
/*  80 */     this.kDLabel1 = new KDLabel();
/*  81 */     this.kDLabel2 = new KDLabel();
/*  82 */     this.kDCompany = new KDBizPromptBox();
/*  83 */     this.kDYear = new KDNumberTextField();
/*  84 */     this.btnSearch.setName("btnSearch");
/*  85 */     this.tblMain.setName("tblMain");
/*  86 */     this.kDLabel1.setName("kDLabel1");
/*  87 */     this.kDLabel2.setName("kDLabel2");
/*  88 */     this.kDCompany.setName("kDCompany");
/*  89 */     this.kDYear.setName("kDYear");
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
/* 102 */     this.btnSearch.setAction((Action)ActionProxyFactory.getProxy(this.actionSearch, new Class[] { IItemAction.class }, getServiceContext()));
/* 103 */     this.btnSearch.setText(this.resHelper.getString("btnSearch.text"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 109 */     this.kDLabel1.setText(this.resHelper.getString("kDLabel1.text"));
/*     */     
/* 111 */     this.kDLabel2.setText(this.resHelper.getString("kDLabel2.text"));
/*     */     
/* 113 */     this.kDCompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");
/*     */     
/* 115 */     this.kDYear.setRequired(true);
/* 116 */     this.kDYear.setGroupingUsed(false);
/*     */     
/* 118 */     registerBindings();
/* 119 */     registerUIState();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public KDToolBar[] getUIMultiToolBar() {
/* 125 */     List list = new ArrayList();
/* 126 */     KDToolBar[] bars = super.getUIMultiToolBar();
/* 127 */     if (bars != null) {
/* 128 */       list.addAll(Arrays.asList(bars));
/*     */     }
/* 130 */     return (KDToolBar[])list.toArray((Object[])new KDToolBar[list.size()]);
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
/* 141 */     setBounds(new Rectangle(10, 10, 1013, 629));
/* 142 */     setLayout((LayoutManager)new KDLayout());
/* 143 */     putClientProperty("OriginalBounds", new Rectangle(10, 10, 1013, 629));
/* 144 */     this.btnSearch.setBounds(new Rectangle(559, 13, 109, 21));
/* 145 */     add((Component)this.btnSearch, new KDLayout.Constraints(559, 13, 109, 21, 5));
/* 146 */     this.tblMain.setBounds(new Rectangle(8, 46, 999, 575));
/* 147 */     add((Component)this.tblMain, new KDLayout.Constraints(8, 46, 999, 575, 46));
/* 148 */     this.kDLabel1.setBounds(new Rectangle(13, 13, 60, 19));
/* 149 */     add((Component)this.kDLabel1, new KDLayout.Constraints(13, 13, 60, 19, 0));
/* 150 */     this.kDLabel2.setBounds(new Rectangle(253, 13, 71, 19));
/* 151 */     add((Component)this.kDLabel2, new KDLayout.Constraints(253, 13, 71, 19, 0));
/* 152 */     this.kDCompany.setBounds(new Rectangle(333, 13, 170, 19));
/* 153 */     add((Component)this.kDCompany, new KDLayout.Constraints(333, 13, 170, 19, 0));
/* 154 */     this.kDYear.setBounds(new Rectangle(76, 13, 145, 19));
/* 155 */     add((Component)this.kDYear, new KDLayout.Constraints(76, 13, 145, 19, 0));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initUIMenuBarLayout() {
/* 165 */     this.menuBar.add((JMenu)this.menuFile);
/* 166 */     this.menuBar.add((JMenu)this.menuTool);
/* 167 */     this.menuBar.add((JMenu)this.MenuService);
/* 168 */     this.menuBar.add((JMenu)this.menuHelp);
/*     */     
/* 170 */     this.menuFile.add((JMenuItem)this.menuItemPageSetup);
/* 171 */     this.menuFile.add((Component)this.kDSeparator1);
/* 172 */     this.menuFile.add((JMenuItem)this.menuItemCloudFeed);
/* 173 */     this.menuFile.add((JMenuItem)this.menuItemCloudScreen);
/* 174 */     this.menuFile.add((JMenuItem)this.menuItemCloudShare);
/* 175 */     this.menuFile.add((Component)this.kdSeparatorFWFile1);
/* 176 */     this.menuFile.add((JMenuItem)this.menuItemExitCurrent);
/*     */     
/* 178 */     this.menuTool.add((JMenuItem)this.menuItemSendMessage);
/* 179 */     this.menuTool.add((JMenuItem)this.menuItemCalculator);
/* 180 */     this.menuTool.add((JMenuItem)this.menuItemToolBarCustom);
/*     */     
/* 182 */     this.MenuService.add((JMenuItem)this.MenuItemKnowStore);
/* 183 */     this.MenuService.add((JMenuItem)this.MenuItemAnwser);
/* 184 */     this.MenuService.add((Component)this.SepratorService);
/* 185 */     this.MenuService.add((JMenuItem)this.MenuItemRemoteAssist);
/*     */     
/* 187 */     this.menuHelp.add((JMenuItem)this.menuItemHelp);
/* 188 */     this.menuHelp.add((Component)this.kDSeparator12);
/* 189 */     this.menuHelp.add((JMenuItem)this.menuItemRegPro);
/* 190 */     this.menuHelp.add((JMenuItem)this.menuItemPersonalSite);
/* 191 */     this.menuHelp.add(this.helpseparatorDiv);
/* 192 */     this.menuHelp.add((JMenuItem)this.menuitemProductval);
/* 193 */     this.menuHelp.add((Component)this.kDSeparatorProduct);
/* 194 */     this.menuHelp.add((JMenuItem)this.menuItemAbout);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initUIToolBarLayout() {
/* 203 */     this.toolBar.add((Component)this.btnPageSetup);
/* 204 */     this.toolBar.add((Component)this.btnCloud);
/* 205 */     this.toolBar.add((Component)this.btnXunTong);
/* 206 */     this.toolBar.add((Component)this.kDSeparatorCloud);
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
/* 218 */     return "com.kingdee.eas.custom.cbudget.app.ThreeFundsReportUIHandler";
/*     */   }
/*     */   public IUIActionPostman prepareInit() {
/* 221 */     IUIActionPostman clientHanlder = super.prepareInit();
/* 222 */     if (clientHanlder != null) {
/* 223 */       RequestContext request = new RequestContext();
/* 224 */       request.setClassName(getUIHandlerClassName());
/* 225 */       clientHanlder.setRequestContext((Serializable)request);
/*     */     } 
/* 227 */     return clientHanlder;
/*     */   }
/*     */   
/*     */   public boolean isPrepareInit() {
/* 231 */     return false;
/*     */   }
/*     */   protected void initUIP() {
/* 234 */     super.initUIP();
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
/* 247 */     IObjectValue ov = dataObject;
/* 248 */     super.setDataObject(ov);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadFields() {
/* 256 */     this.dataBinder.loadFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void storeFields() {
/* 263 */     this.dataBinder.storeFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void registerValidator() {
/* 270 */     getValidateHelper().setCustomValidator(getValidator());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOprtState(String oprtType) {
/* 280 */     super.setOprtState(oprtType);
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
/* 292 */     RequestContext request = new RequestContext();
/* 293 */     if (request != null) {
/* 294 */       request.setClassName(getUIHandlerClassName());
/*     */     }
/* 296 */     return request;
/*     */   }
/*     */   
/*     */   public boolean isPrepareActionSearch() {
/* 300 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected class ActionSearch
/*     */     extends ItemAction
/*     */   {
/*     */     public ActionSearch() {
/* 310 */       this((IUIObject)null);
/*     */     }
/*     */ 
/*     */     
/*     */     public ActionSearch(IUIObject uiObject) {
/* 315 */       super(uiObject);
/*     */       
/* 317 */       String _tempStr = null;
/* 318 */       setEnabled(false);
/* 319 */       _tempStr = resHelper.getString("ActionSearch.SHORT_DESCRIPTION");
/* 320 */       putValue("ShortDescription", _tempStr);
/* 321 */       _tempStr = resHelper.getString("ActionSearch.LONG_DESCRIPTION");
/* 322 */       putValue("LongDescription", _tempStr);
/* 323 */       _tempStr = resHelper.getString("ActionSearch.NAME");
/* 324 */       putValue("Name", _tempStr);
/*     */     }
/*     */ 
/*     */     
/*     */     public void actionPerformed(ActionEvent e) {
/* 329 */       AbstractThreeFundsReportUI.this.getUIContext().put("ORG.PK", AbstractThreeFundsReportUI.this.getOrgPK(this));
/* 330 */       innerActionPerformed("eas", (CoreUIObject)AbstractThreeFundsReportUI.this, "ActionSearch", "actionSearch_actionPerformed", e);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IMetaDataPK getMetaDataPK() {
/* 339 */     return (IMetaDataPK)new MetaDataPK("com.kingdee.eas.custom.cbudget.client", "ThreeFundsReportUI");
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\AbstractThreeFundsReportUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */