/*     */ package com.kingdee.eas.custom.cbudget.client;
/*     */ 
/*     */ import com.kingdee.bos.appframework.client.servicebinding.ActionProxyFactory;
/*     */ import com.kingdee.bos.appframework.client.servicebinding.IBindService;
/*     */ import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
/*     */ import com.kingdee.bos.ctrl.kdf.table.KDTable;
/*     */ import com.kingdee.bos.ctrl.swing.KDButton;
/*     */ import com.kingdee.bos.ctrl.swing.KDComboBox;
/*     */ import com.kingdee.bos.ctrl.swing.KDDatePicker;
/*     */ import com.kingdee.bos.ctrl.swing.KDLabel;
/*     */ import com.kingdee.bos.ctrl.swing.KDLayout;
/*     */ import com.kingdee.bos.ctrl.swing.KDToolBar;
/*     */ import com.kingdee.bos.ctrl.swing.event.DataChangeEvent;
/*     */ import com.kingdee.bos.ctrl.swing.event.DataChangeListener;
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
/*     */ import java.awt.event.ActionListener;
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
/*     */ public abstract class AbstractDetailAccountReportUI
/*     */   extends CoreUI
/*     */ {
/*  48 */   private static final Logger logger = CoreUIObject.getLogger(AbstractDetailAccountReportUI.class);
/*     */   protected KDButton btnSearch;
/*     */   protected KDTable tblMain;
/*     */   protected KDDatePicker kDDatePickerFrom;
/*     */   protected KDDatePicker kDDatePickerTo;
/*     */   protected KDLabel kDLabel1;
/*     */   protected KDLabel kDLabel2;
/*     */   protected KDBizPromptBox kDBizPromptCompany;
/*     */   protected KDLabel kDLabel3;
/*     */   protected KDBizPromptBox kDBizPromptBoxACFrom;
/*     */   protected KDBizPromptBox kDBizPromptBoxACTo;
/*     */   protected KDLabel kDLabel4;
/*     */   protected KDLabel kDLabel5;
/*     */   protected KDLabel kDLabel6;
/*     */   protected KDComboBox kDComboBoxCurrency;
/*  63 */   protected ActionSearch actionSearch = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractDetailAccountReportUI() throws Exception {
/*  70 */     jbInit();
/*     */     
/*  72 */     initUIP();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void jbInit() throws Exception {
/*  80 */     this.resHelper = new ResourceBundleHelper(AbstractDetailAccountReportUI.class.getName());
/*  81 */     setUITitle(this.resHelper.getString("this.title"));
/*     */     
/*  83 */     this.actionSearch = new ActionSearch((IUIObject)this);
/*  84 */     getActionManager().registerAction("actionSearch", this.actionSearch);
/*  85 */     this.actionSearch.addService((IBindService)new PermissionService());
/*  86 */     this.btnSearch = new KDButton();
/*  87 */     this.tblMain = new KDTable();
/*  88 */     this.kDDatePickerFrom = new KDDatePicker();
/*  89 */     this.kDDatePickerTo = new KDDatePicker();
/*  90 */     this.kDLabel1 = new KDLabel();
/*  91 */     this.kDLabel2 = new KDLabel();
/*  92 */     this.kDBizPromptCompany = new KDBizPromptBox();
/*  93 */     this.kDLabel3 = new KDLabel();
/*  94 */     this.kDBizPromptBoxACFrom = new KDBizPromptBox();
/*  95 */     this.kDBizPromptBoxACTo = new KDBizPromptBox();
/*  96 */     this.kDLabel4 = new KDLabel();
/*  97 */     this.kDLabel5 = new KDLabel();
/*  98 */     this.kDLabel6 = new KDLabel();
/*  99 */     this.kDComboBoxCurrency = new KDComboBox();
/* 100 */     this.btnSearch.setName("btnSearch");
/* 101 */     this.tblMain.setName("tblMain");
/* 102 */     this.kDDatePickerFrom.setName("kDDatePickerFrom");
/* 103 */     this.kDDatePickerTo.setName("kDDatePickerTo");
/* 104 */     this.kDLabel1.setName("kDLabel1");
/* 105 */     this.kDLabel2.setName("kDLabel2");
/* 106 */     this.kDBizPromptCompany.setName("kDBizPromptCompany");
/* 107 */     this.kDLabel3.setName("kDLabel3");
/* 108 */     this.kDBizPromptBoxACFrom.setName("kDBizPromptBoxACFrom");
/* 109 */     this.kDBizPromptBoxACTo.setName("kDBizPromptBoxACTo");
/* 110 */     this.kDLabel4.setName("kDLabel4");
/* 111 */     this.kDLabel5.setName("kDLabel5");
/* 112 */     this.kDLabel6.setName("kDLabel6");
/* 113 */     this.kDComboBoxCurrency.setName("kDComboBoxCurrency");
/*     */     
/* 115 */     this.btnPageSetup.setVisible(false);
/* 116 */     this.btnCloud.setVisible(false);
/* 117 */     this.btnXunTong.setVisible(false);
/* 118 */     this.kDSeparatorCloud.setVisible(false);
/* 119 */     this.menuItemPageSetup.setVisible(false);
/* 120 */     this.menuItemCloudFeed.setVisible(false);
/* 121 */     this.menuItemCloudScreen.setEnabled(false);
/* 122 */     this.menuItemCloudScreen.setVisible(false);
/* 123 */     this.menuItemCloudShare.setVisible(false);
/* 124 */     this.kdSeparatorFWFile1.setVisible(false);
/*     */     
/* 126 */     this.btnSearch.setAction((Action)ActionProxyFactory.getProxy(this.actionSearch, new Class[] { IItemAction.class }, getServiceContext()));
/* 127 */     this.btnSearch.setText(this.resHelper.getString("btnSearch.text"));
/* 128 */     this.btnSearch.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent e) {
/* 130 */             AbstractDetailAccountReportUI.this.beforeActionPerformed(e);
/*     */             try {
/* 132 */               AbstractDetailAccountReportUI.this.btnSearch_actionPerformed(e);
/* 133 */             } catch (Exception exc) {
/* 134 */               AbstractDetailAccountReportUI.this.handUIException(exc);
/*     */             } finally {
/* 136 */               AbstractDetailAccountReportUI.this.afterActionPerformed(e);
/*     */             } 
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 145 */     this.kDDatePickerFrom.addDataChangeListener(new DataChangeListener() {
/*     */           public void dataChanged(DataChangeEvent e) {
/*     */             try {
/* 148 */               AbstractDetailAccountReportUI.this.kDDatePickerFrom_dataChanged(e);
/* 149 */             } catch (Exception exc) {
/* 150 */               AbstractDetailAccountReportUI.this.handUIException(exc);
/*     */             } 
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 157 */     this.kDLabel1.setText(this.resHelper.getString("kDLabel1.text"));
/*     */     
/* 159 */     this.kDLabel2.setText(this.resHelper.getString("kDLabel2.text"));
/*     */     
/* 161 */     this.kDBizPromptCompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");
/*     */     
/* 163 */     this.kDLabel3.setText(this.resHelper.getString("kDLabel3.text"));
/*     */     
/* 165 */     this.kDBizPromptBoxACFrom.setQueryInfo("com.kingdee.eas.basedata.master.account.app.AccountViewQuery");
/*     */     
/* 167 */     this.kDBizPromptBoxACTo.setQueryInfo("com.kingdee.eas.basedata.master.account.app.AccountViewQuery");
/*     */     
/* 169 */     this.kDLabel4.setText(this.resHelper.getString("kDLabel4.text"));
/*     */     
/* 171 */     this.kDLabel5.setText(this.resHelper.getString("kDLabel5.text"));
/*     */     
/* 173 */     this.kDLabel6.setText(this.resHelper.getString("kDLabel6.text"));
/*     */ 
/*     */     
/* 176 */     registerBindings();
/* 177 */     registerUIState();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public KDToolBar[] getUIMultiToolBar() {
/* 183 */     List list = new ArrayList();
/* 184 */     KDToolBar[] bars = super.getUIMultiToolBar();
/* 185 */     if (bars != null) {
/* 186 */       list.addAll(Arrays.asList(bars));
/*     */     }
/* 188 */     return (KDToolBar[])list.toArray((Object[])new KDToolBar[list.size()]);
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
/* 199 */     setBounds(new Rectangle(10, 10, 1013, 629));
/* 200 */     setLayout((LayoutManager)new KDLayout());
/* 201 */     putClientProperty("OriginalBounds", new Rectangle(10, 10, 1013, 629));
/* 202 */     this.btnSearch.setBounds(new Rectangle(775, 42, 121, 21));
/* 203 */     add((Component)this.btnSearch, new KDLayout.Constraints(775, 42, 121, 21, 1));
/* 204 */     this.tblMain.setBounds(new Rectangle(7, 81, 1000, 540));
/* 205 */     add((Component)this.tblMain, new KDLayout.Constraints(7, 81, 1000, 540, 46));
/* 206 */     this.kDDatePickerFrom.setBounds(new Rectangle(341, 10, 150, 19));
/* 207 */     add((Component)this.kDDatePickerFrom, new KDLayout.Constraints(341, 10, 150, 19, 1));
/* 208 */     this.kDDatePickerTo.setBounds(new Rectangle(559, 14, 170, 19));
/* 209 */     add((Component)this.kDDatePickerTo, new KDLayout.Constraints(559, 14, 170, 19, 1));
/* 210 */     this.kDLabel1.setBounds(new Rectangle(257, 10, 78, 19));
/* 211 */     add((Component)this.kDLabel1, new KDLayout.Constraints(257, 10, 78, 19, 5));
/* 212 */     this.kDLabel2.setBounds(new Rectangle(519, 14, 31, 19));
/* 213 */     add((Component)this.kDLabel2, new KDLayout.Constraints(519, 14, 31, 19, 1));
/* 214 */     this.kDBizPromptCompany.setBounds(new Rectangle(72, 10, 170, 19));
/* 215 */     add((Component)this.kDBizPromptCompany, new KDLayout.Constraints(72, 10, 170, 19, 0));
/* 216 */     this.kDLabel3.setBounds(new Rectangle(10, 10, 50, 19));
/* 217 */     add((Component)this.kDLabel3, new KDLayout.Constraints(10, 10, 50, 19, 0));
/* 218 */     this.kDBizPromptBoxACFrom.setBounds(new Rectangle(73, 41, 170, 19));
/* 219 */     add((Component)this.kDBizPromptBoxACFrom, new KDLayout.Constraints(73, 41, 170, 19, 0));
/* 220 */     this.kDBizPromptBoxACTo.setBounds(new Rectangle(319, 41, 170, 19));
/* 221 */     add((Component)this.kDBizPromptBoxACTo, new KDLayout.Constraints(319, 41, 170, 19, 0));
/* 222 */     this.kDLabel4.setBounds(new Rectangle(13, 42, 100, 19));
/* 223 */     add((Component)this.kDLabel4, new KDLayout.Constraints(13, 42, 100, 19, 0));
/* 224 */     this.kDLabel5.setBounds(new Rectangle(506, 43, 45, 19));
/* 225 */     add((Component)this.kDLabel5, new KDLayout.Constraints(506, 43, 45, 19, 0));
/* 226 */     this.kDLabel6.setBounds(new Rectangle(259, 41, 42, 19));
/* 227 */     add((Component)this.kDLabel6, new KDLayout.Constraints(259, 41, 42, 19, 0));
/* 228 */     this.kDComboBoxCurrency.setBounds(new Rectangle(559, 44, 170, 19));
/* 229 */     add((Component)this.kDComboBoxCurrency, new KDLayout.Constraints(559, 44, 170, 19, 0));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initUIMenuBarLayout() {
/* 239 */     this.menuBar.add((JMenu)this.menuFile);
/* 240 */     this.menuBar.add((JMenu)this.menuTool);
/* 241 */     this.menuBar.add((JMenu)this.MenuService);
/* 242 */     this.menuBar.add((JMenu)this.menuHelp);
/*     */     
/* 244 */     this.menuFile.add((JMenuItem)this.menuItemPageSetup);
/* 245 */     this.menuFile.add((Component)this.kDSeparator1);
/* 246 */     this.menuFile.add((JMenuItem)this.menuItemCloudFeed);
/* 247 */     this.menuFile.add((JMenuItem)this.menuItemCloudScreen);
/* 248 */     this.menuFile.add((JMenuItem)this.menuItemCloudShare);
/* 249 */     this.menuFile.add((Component)this.kdSeparatorFWFile1);
/* 250 */     this.menuFile.add((JMenuItem)this.menuItemExitCurrent);
/*     */     
/* 252 */     this.menuTool.add((JMenuItem)this.menuItemSendMessage);
/* 253 */     this.menuTool.add((JMenuItem)this.menuItemCalculator);
/* 254 */     this.menuTool.add((JMenuItem)this.menuItemToolBarCustom);
/*     */     
/* 256 */     this.MenuService.add((JMenuItem)this.MenuItemKnowStore);
/* 257 */     this.MenuService.add((JMenuItem)this.MenuItemAnwser);
/* 258 */     this.MenuService.add((Component)this.SepratorService);
/* 259 */     this.MenuService.add((JMenuItem)this.MenuItemRemoteAssist);
/*     */     
/* 261 */     this.menuHelp.add((JMenuItem)this.menuItemHelp);
/* 262 */     this.menuHelp.add((Component)this.kDSeparator12);
/* 263 */     this.menuHelp.add((JMenuItem)this.menuItemRegPro);
/* 264 */     this.menuHelp.add((JMenuItem)this.menuItemPersonalSite);
/* 265 */     this.menuHelp.add(this.helpseparatorDiv);
/* 266 */     this.menuHelp.add((JMenuItem)this.menuitemProductval);
/* 267 */     this.menuHelp.add((Component)this.kDSeparatorProduct);
/* 268 */     this.menuHelp.add((JMenuItem)this.menuItemAbout);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initUIToolBarLayout() {
/* 277 */     this.toolBar.add((Component)this.btnPageSetup);
/* 278 */     this.toolBar.add((Component)this.btnCloud);
/* 279 */     this.toolBar.add((Component)this.btnXunTong);
/* 280 */     this.toolBar.add((Component)this.kDSeparatorCloud);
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
/* 292 */     return "com.kingdee.eas.custom.cbudget.app.DetailAccountReportUIHandler";
/*     */   }
/*     */   public IUIActionPostman prepareInit() {
/* 295 */     IUIActionPostman clientHanlder = super.prepareInit();
/* 296 */     if (clientHanlder != null) {
/* 297 */       RequestContext request = new RequestContext();
/* 298 */       request.setClassName(getUIHandlerClassName());
/* 299 */       clientHanlder.setRequestContext((Serializable)request);
/*     */     } 
/* 301 */     return clientHanlder;
/*     */   }
/*     */   
/*     */   public boolean isPrepareInit() {
/* 305 */     return false;
/*     */   }
/*     */   protected void initUIP() {
/* 308 */     super.initUIP();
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
/* 321 */     IObjectValue ov = dataObject;
/* 322 */     super.setDataObject(ov);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadFields() {
/* 330 */     this.dataBinder.loadFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void storeFields() {
/* 337 */     this.dataBinder.storeFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void registerValidator() {
/* 344 */     getValidateHelper().setCustomValidator(getValidator());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOprtState(String oprtType) {
/* 354 */     super.setOprtState(oprtType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void btnSearch_actionPerformed(ActionEvent e) throws Exception {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void kDDatePickerFrom_dataChanged(DataChangeEvent e) throws Exception {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionSearch_actionPerformed(ActionEvent e) throws Exception {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RequestContext prepareActionSearch(IItemAction itemAction) throws Exception {
/* 380 */     RequestContext request = new RequestContext();
/* 381 */     if (request != null) {
/* 382 */       request.setClassName(getUIHandlerClassName());
/*     */     }
/* 384 */     return request;
/*     */   }
/*     */   
/*     */   public boolean isPrepareActionSearch() {
/* 388 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected class ActionSearch
/*     */     extends ItemAction
/*     */   {
/*     */     public ActionSearch() {
/* 398 */       this((IUIObject)null);
/*     */     }
/*     */ 
/*     */     
/*     */     public ActionSearch(IUIObject uiObject) {
/* 403 */       super(uiObject);
/*     */       
/* 405 */       String _tempStr = null;
/* 406 */       setEnabled(false);
/* 407 */       _tempStr = resHelper.getString("ActionSearch.SHORT_DESCRIPTION");
/* 408 */       putValue("ShortDescription", _tempStr);
/* 409 */       _tempStr = resHelper.getString("ActionSearch.LONG_DESCRIPTION");
/* 410 */       putValue("LongDescription", _tempStr);
/* 411 */       _tempStr = resHelper.getString("ActionSearch.NAME");
/* 412 */       putValue("Name", _tempStr);
/*     */     }
/*     */ 
/*     */     
/*     */     public void actionPerformed(ActionEvent e) {
/* 417 */       AbstractDetailAccountReportUI.this.getUIContext().put("ORG.PK", AbstractDetailAccountReportUI.this.getOrgPK(this));
/* 418 */       innerActionPerformed("eas", (CoreUIObject)AbstractDetailAccountReportUI.this, "ActionSearch", "actionSearch_actionPerformed", e);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IMetaDataPK getMetaDataPK() {
/* 427 */     return (IMetaDataPK)new MetaDataPK("com.kingdee.eas.custom.cbudget.client", "DetailAccountReportUI");
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\AbstractDetailAccountReportUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */