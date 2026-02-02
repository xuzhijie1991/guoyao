/*     */ package com.kingdee.eas.custom.cbudget.client;
/*     */ 
/*     */ import com.kingdee.bos.ctrl.swing.KDLayout;
/*     */ import com.kingdee.bos.ctrl.swing.KDToolBar;
/*     */ import com.kingdee.bos.ctrl.swing.StringUtils;
/*     */ import com.kingdee.bos.dao.IObjectPK;
/*     */ import com.kingdee.bos.dao.IObjectValue;
/*     */ import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
/*     */ import com.kingdee.bos.metadata.IMetaDataPK;
/*     */ import com.kingdee.bos.metadata.MetaDataPK;
/*     */ import com.kingdee.bos.metadata.entity.SelectorItemCollection;
/*     */ import com.kingdee.bos.metadata.entity.SelectorItemInfo;
/*     */ import com.kingdee.bos.ui.face.CoreUIObject;
/*     */ import com.kingdee.bos.ui.util.IUIActionPostman;
/*     */ import com.kingdee.bos.ui.util.ResourceBundleHelper;
/*     */ import com.kingdee.bos.util.BOSUuid;
/*     */ import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
/*     */ import com.kingdee.eas.base.codingrule.ICodingRuleManager;
/*     */ import com.kingdee.eas.basedata.org.OrgType;
/*     */ import com.kingdee.eas.common.client.SysContext;
/*     */ import com.kingdee.eas.custom.cbudget.Test2Factory;
/*     */ import com.kingdee.eas.custom.cbudget.Test2Info;
/*     */ import com.kingdee.eas.framework.CoreBaseInfo;
/*     */ import com.kingdee.eas.framework.ICoreBase;
/*     */ import com.kingdee.eas.framework.batchHandler.RequestContext;
/*     */ import com.kingdee.eas.framework.client.ListUI;
/*     */ import java.awt.Component;
/*     */ import java.awt.LayoutManager;
/*     */ import java.awt.Rectangle;
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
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
/*     */ public abstract class AbstractTest2ListUI
/*     */   extends ListUI
/*     */ {
/*  48 */   private static final Logger logger = CoreUIObject.getLogger(AbstractTest2ListUI.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractTest2ListUI() throws Exception {
/*  55 */     this.defaultObjectName = "mainQuery";
/*  56 */     jbInit();
/*     */     
/*  58 */     initUIP();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void jbInit() throws Exception {
/*  66 */     this.resHelper = new ResourceBundleHelper(AbstractTest2ListUI.class.getName());
/*  67 */     setUITitle(this.resHelper.getString("this.title"));
/*  68 */     this.mainQueryPK = (IMetaDataPK)new MetaDataPK("com.kingdee.eas.custom.cbudget.app", "Test2Query");
/*     */     
/*  70 */     String tblMainStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol1\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol6\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol8\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol10\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol15\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"number\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"simpleName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"description\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"createTime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"lastUpdateTime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"creator.number\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"creator.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"lastUpdateUser.number\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"lastUpdateUser.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"getBudget\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"inquiryAdd\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"oaBillId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"oaBillNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"amount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol15\" /><t:Column t:key=\"inquryAudit\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"inquryAuditOaBillId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"inquiryClose\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"inqiryCloseOaBillId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"inquiryReject\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"inquiryRejectOaBillId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"claimAdd\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"claimOaBillId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"claimOaBillNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"claimAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"oaInquiryBillId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"oaInquiryBillBumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"oaPrepayBillId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"oaPrepayBillNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"isPrepay\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"supplier\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"oaFlowType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"carNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"adminOrg\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"person\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"parttime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"orgNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"orgName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"orgParent\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"personNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"personName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"personOrg\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"parttimeNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"parttimeOrg\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"claimPerson\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{number}</t:Cell><t:Cell>$Resource{name}</t:Cell><t:Cell>$Resource{simpleName}</t:Cell><t:Cell>$Resource{description}</t:Cell><t:Cell>$Resource{createTime}</t:Cell><t:Cell>$Resource{lastUpdateTime}</t:Cell><t:Cell>$Resource{creator.number}</t:Cell><t:Cell>$Resource{creator.name}</t:Cell><t:Cell>$Resource{lastUpdateUser.number}</t:Cell><t:Cell>$Resource{lastUpdateUser.name}</t:Cell><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{getBudget}</t:Cell><t:Cell>$Resource{inquiryAdd}</t:Cell><t:Cell>$Resource{oaBillId}</t:Cell><t:Cell>$Resource{oaBillNumber}</t:Cell><t:Cell>$Resource{amount}</t:Cell><t:Cell>$Resource{inquryAudit}</t:Cell><t:Cell>$Resource{inquryAuditOaBillId}</t:Cell><t:Cell>$Resource{inquiryClose}</t:Cell><t:Cell>$Resource{inqiryCloseOaBillId}</t:Cell><t:Cell>$Resource{inquiryReject}</t:Cell><t:Cell>$Resource{inquiryRejectOaBillId}</t:Cell><t:Cell>$Resource{claimAdd}</t:Cell><t:Cell>$Resource{claimOaBillId}</t:Cell><t:Cell>$Resource{claimOaBillNumber}</t:Cell><t:Cell>$Resource{claimAmount}</t:Cell><t:Cell>$Resource{oaInquiryBillId}</t:Cell><t:Cell>$Resource{oaInquiryBillBumber}</t:Cell><t:Cell>$Resource{oaPrepayBillId}</t:Cell><t:Cell>$Resource{oaPrepayBillNumber}</t:Cell><t:Cell>$Resource{isPrepay}</t:Cell><t:Cell>$Resource{supplier}</t:Cell><t:Cell>$Resource{oaFlowType}</t:Cell><t:Cell>$Resource{carNumber}</t:Cell><t:Cell>$Resource{adminOrg}</t:Cell><t:Cell>$Resource{person}</t:Cell><t:Cell>$Resource{parttime}</t:Cell><t:Cell>$Resource{orgNumber}</t:Cell><t:Cell>$Resource{orgName}</t:Cell><t:Cell>$Resource{orgParent}</t:Cell><t:Cell>$Resource{personNumber}</t:Cell><t:Cell>$Resource{personName}</t:Cell><t:Cell>$Resource{personOrg}</t:Cell><t:Cell>$Resource{parttimeNumber}</t:Cell><t:Cell>$Resource{parttimeOrg}</t:Cell><t:Cell>$Resource{claimPerson}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
/*     */     
/*  72 */     this.tblMain.setFormatXml(this.resHelper.translateString("tblMain", tblMainStrXML));
/*  73 */     this.tblMain.putBindContents("mainQuery", new String[] { "number", "name", "simpleName", "description", "createTime", "lastUpdateTime", "creator.number", "creator.name", "lastUpdateUser.number", "lastUpdateUser.name", "id", "getBudget", "inquiryAdd", "oaBillId", "oaBillNumber", "amount", "inquryAudit", "inquryAuditOaBillId", "inquiryClose", "inqiryCloseOaBillId", "inquiryReject", "inquiryRejectOaBillId", "claimAdd", "claimOaBillId", "claimOaBillNumber", "claimAmount", "oaInquiryBillId", "oaInquiryBillBumber", "oaPrepayBillId", "oaPrepayBillNumber", "isPrepay", "supplier", "oaFlowType", "carNumber", "adminOrg", "person", "parttime", "orgNumber", "orgName", "orgParent", "personNumber", "personName", "personOrg", "parttimeNumber", "parttimeOrg", "claimPerson" });
/*     */ 
/*     */     
/*  76 */     this.tblMain.checkParsed();
/*  77 */     this.tblMain.getGroupManager().setGroup(true);
/*     */     
/*  79 */     registerBindings();
/*  80 */     registerUIState();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public KDToolBar[] getUIMultiToolBar() {
/*  86 */     List list = new ArrayList();
/*  87 */     KDToolBar[] bars = super.getUIMultiToolBar();
/*  88 */     if (bars != null) {
/*  89 */       list.addAll(Arrays.asList(bars));
/*     */     }
/*  91 */     return (KDToolBar[])list.toArray((Object[])new KDToolBar[list.size()]);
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
/* 102 */     setBounds(new Rectangle(10, 10, 1013, 629));
/* 103 */     setLayout((LayoutManager)new KDLayout());
/* 104 */     putClientProperty("OriginalBounds", new Rectangle(10, 10, 1013, 629));
/* 105 */     this.tblMain.setBounds(new Rectangle(10, 10, 996, 580));
/* 106 */     add((Component)this.tblMain, new KDLayout.Constraints(10, 10, 996, 580, 15));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initUIMenuBarLayout() {
/* 116 */     this.menuBar.add((JMenu)this.menuFile);
/* 117 */     this.menuBar.add((JMenu)this.menuEdit);
/* 118 */     this.menuBar.add((JMenu)this.MenuService);
/* 119 */     this.menuBar.add((JMenu)this.menuView);
/* 120 */     this.menuBar.add((JMenu)this.menuBiz);
/* 121 */     this.menuBar.add((JMenu)this.menuTool);
/* 122 */     this.menuBar.add((JMenu)this.menuTools);
/* 123 */     this.menuBar.add((JMenu)this.menuHelp);
/*     */     
/* 125 */     this.menuFile.add((JMenuItem)this.menuItemAddNew);
/* 126 */     this.menuFile.add((JMenuItem)this.menuItemImportData);
/* 127 */     this.menuFile.add((JMenuItem)this.menuItemCloudFeed);
/* 128 */     this.menuFile.add((JMenuItem)this.menuItemExportData);
/* 129 */     this.menuFile.add((JMenuItem)this.menuItemCloudScreen);
/* 130 */     this.menuFile.add(this.separatorFile1);
/* 131 */     this.menuFile.add((JMenuItem)this.menuItemCloudShare);
/* 132 */     this.menuFile.add((JMenuItem)this.MenuItemAttachment);
/* 133 */     this.menuFile.add((Component)this.kDSeparator1);
/* 134 */     this.menuFile.add((Component)this.kdSeparatorFWFile1);
/* 135 */     this.menuFile.add((JMenuItem)this.menuItemPageSetup);
/* 136 */     this.menuFile.add((JMenuItem)this.menuItemPrint);
/* 137 */     this.menuFile.add((JMenuItem)this.menuItemPrintPreview);
/* 138 */     this.menuFile.add((Component)this.kDSeparator2);
/* 139 */     this.menuFile.add((JMenuItem)this.menuItemExitCurrent);
/*     */     
/* 141 */     this.menuEdit.add((JMenuItem)this.menuItemEdit);
/* 142 */     this.menuEdit.add((JMenuItem)this.menuItemRemove);
/*     */     
/* 144 */     this.MenuService.add((JMenuItem)this.MenuItemKnowStore);
/* 145 */     this.MenuService.add((JMenuItem)this.MenuItemAnwser);
/* 146 */     this.MenuService.add((Component)this.SepratorService);
/* 147 */     this.MenuService.add((JMenuItem)this.MenuItemRemoteAssist);
/*     */     
/* 149 */     this.menuView.add((JMenuItem)this.menuItemView);
/* 150 */     this.menuView.add((JMenuItem)this.menuItemLocate);
/* 151 */     this.menuView.add(this.separatorView1);
/* 152 */     this.menuView.add((JMenuItem)this.menuItemQuery);
/* 153 */     this.menuView.add((JMenuItem)this.menuItemQueryScheme);
/* 154 */     this.menuView.add((JMenuItem)this.menuItemRefresh);
/*     */     
/* 156 */     this.menuBiz.add((JMenuItem)this.menuItemCancelCancel);
/* 157 */     this.menuBiz.add((JMenuItem)this.menuItemCancel);
/*     */     
/* 159 */     this.menuTool.add((JMenuItem)this.menuItemSendMessage);
/* 160 */     this.menuTool.add((JMenuItem)this.menuItemCalculator);
/* 161 */     this.menuTool.add((JMenuItem)this.menuItemToolBarCustom);
/*     */     
/* 163 */     this.menuTools.add((JMenuItem)this.menuMail);
/* 164 */     this.menuTools.add((JMenuItem)this.menuItemStartWorkFlow);
/* 165 */     this.menuTools.add((JMenuItem)this.menuItemPublishReport);
/*     */     
/* 167 */     this.menuMail.add((JMenuItem)this.menuItemToHTML);
/* 168 */     this.menuMail.add((JMenuItem)this.menuItemCopyScreen);
/* 169 */     this.menuMail.add((JMenuItem)this.menuItemToExcel);
/*     */     
/* 171 */     this.menuHelp.add((JMenuItem)this.menuItemHelp);
/* 172 */     this.menuHelp.add((Component)this.kDSeparator12);
/* 173 */     this.menuHelp.add((JMenuItem)this.menuItemRegPro);
/* 174 */     this.menuHelp.add((JMenuItem)this.menuItemPersonalSite);
/* 175 */     this.menuHelp.add(this.helpseparatorDiv);
/* 176 */     this.menuHelp.add((JMenuItem)this.menuitemProductval);
/* 177 */     this.menuHelp.add((Component)this.kDSeparatorProduct);
/* 178 */     this.menuHelp.add((JMenuItem)this.menuItemAbout);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initUIToolBarLayout() {
/* 187 */     this.toolBar.add((Component)this.btnAddNew);
/* 188 */     this.toolBar.add((Component)this.btnCloud);
/* 189 */     this.toolBar.add((Component)this.btnView);
/* 190 */     this.toolBar.add((Component)this.btnXunTong);
/* 191 */     this.toolBar.add((Component)this.btnEdit);
/* 192 */     this.toolBar.add((Component)this.kDSeparatorCloud);
/* 193 */     this.toolBar.add((Component)this.btnRemove);
/* 194 */     this.toolBar.add((Component)this.btnRefresh);
/* 195 */     this.toolBar.add((Component)this.btnQuery);
/* 196 */     this.toolBar.add((Component)this.btnLocate);
/* 197 */     this.toolBar.add((Component)this.btnAttachment);
/* 198 */     this.toolBar.add(this.separatorFW1);
/* 199 */     this.toolBar.add((Component)this.btnPageSetup);
/* 200 */     this.toolBar.add((Component)this.btnPrint);
/* 201 */     this.toolBar.add((Component)this.btnPrintPreview);
/* 202 */     this.toolBar.add(this.separatorFW2);
/* 203 */     this.toolBar.add((Component)this.btnCancelCancel);
/* 204 */     this.toolBar.add((Component)this.btnCancel);
/* 205 */     this.toolBar.add((Component)this.btnQueryScheme);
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
/* 217 */     return "com.kingdee.eas.custom.cbudget.app.Test2ListUIHandler";
/*     */   }
/*     */   public IUIActionPostman prepareInit() {
/* 220 */     IUIActionPostman clientHanlder = super.prepareInit();
/* 221 */     if (clientHanlder != null) {
/* 222 */       RequestContext request = new RequestContext();
/* 223 */       request.setClassName(getUIHandlerClassName());
/* 224 */       clientHanlder.setRequestContext((Serializable)request);
/*     */     } 
/* 226 */     return clientHanlder;
/*     */   }
/*     */   
/*     */   public boolean isPrepareInit() {
/* 230 */     return false;
/*     */   }
/*     */   protected void initUIP() {
/* 233 */     super.initUIP();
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
/* 246 */     IObjectValue ov = dataObject;
/* 247 */     super.setDataObject(ov);
/*     */   }
/*     */   protected void Remove() throws Exception {
/* 250 */     CoreBaseInfo coreBaseInfo = getBizInterface().getValue((IObjectPK)new ObjectUuidPK(BOSUuid.read(getSelectedKeyValue())));
/* 251 */     super.Remove();
/* 252 */     recycleNumberByOrg((IObjectValue)coreBaseInfo, "", coreBaseInfo.getString("number"));
/*     */   }
/*     */   protected void recycleNumberByOrg(IObjectValue editData, String orgType, String number) {
/* 255 */     if (!StringUtils.isEmpty(number)) {
/*     */       
/*     */       try {
/* 258 */         String companyID = null;
/* 259 */         ICodingRuleManager iCodingRuleManager = CodingRuleManagerFactory.getRemoteInstance();
/* 260 */         if (!StringUtils.isEmpty(orgType) && !"NONE".equalsIgnoreCase(orgType) && SysContext.getSysContext().getCurrentOrgUnit(OrgType.getEnum(orgType)) != null) {
/* 261 */           companyID = SysContext.getSysContext().getCurrentOrgUnit(OrgType.getEnum(orgType)).getString("id");
/*     */         }
/* 263 */         else if (SysContext.getSysContext().getCurrentOrgUnit() != null) {
/* 264 */           companyID = SysContext.getSysContext().getCurrentOrgUnit().getString("id");
/*     */         } 
/* 266 */         if (!StringUtils.isEmpty(companyID) && iCodingRuleManager.isExist(editData, companyID) && iCodingRuleManager.isUseIntermitNumber(editData, companyID)) {
/* 267 */           iCodingRuleManager.recycleNumber(editData, companyID, number);
/*     */         }
/*     */       }
/* 270 */       catch (Exception e) {
/*     */         
/* 272 */         handUIException(e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadFields() {
/* 282 */     this.dataBinder.loadFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void storeFields() {
/* 289 */     this.dataBinder.storeFields();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void registerValidator() {
/* 296 */     getValidateHelper().setCustomValidator(getValidator());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOprtState(String oprtType) {
/* 306 */     super.setOprtState(oprtType);
/*     */   }
/*     */   
/*     */   public SelectorItemCollection getBOTPSelectors() {
/* 310 */     SelectorItemCollection sic = new SelectorItemCollection();
/* 311 */     return sic;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SelectorItemCollection getSelectors() {
/* 319 */     SelectorItemCollection sic = new SelectorItemCollection();
/* 320 */     String selectorAll = System.getProperty("selector.all");
/* 321 */     if (StringUtils.isEmpty(selectorAll)) {
/* 322 */       selectorAll = "true";
/*     */     }
/* 324 */     sic.add(new SelectorItemInfo("lastUpdateUser.name"));
/* 325 */     sic.add(new SelectorItemInfo("name"));
/* 326 */     sic.add(new SelectorItemInfo("number"));
/* 327 */     sic.add(new SelectorItemInfo("description"));
/* 328 */     sic.add(new SelectorItemInfo("simpleName"));
/* 329 */     sic.add(new SelectorItemInfo("createTime"));
/* 330 */     sic.add(new SelectorItemInfo("lastUpdateTime"));
/* 331 */     sic.add(new SelectorItemInfo("creator.name"));
/* 332 */     sic.add(new SelectorItemInfo("creator.number"));
/* 333 */     sic.add(new SelectorItemInfo("lastUpdateUser.number"));
/* 334 */     sic.add(new SelectorItemInfo("id"));
/* 335 */     sic.add(new SelectorItemInfo("getBudget"));
/* 336 */     sic.add(new SelectorItemInfo("inquiryAdd"));
/* 337 */     sic.add(new SelectorItemInfo("oaBillId"));
/* 338 */     sic.add(new SelectorItemInfo("oaBillNumber"));
/* 339 */     sic.add(new SelectorItemInfo("amount"));
/* 340 */     sic.add(new SelectorItemInfo("inquryAudit"));
/* 341 */     sic.add(new SelectorItemInfo("inquryAuditOaBillId"));
/* 342 */     sic.add(new SelectorItemInfo("inquiryClose"));
/* 343 */     sic.add(new SelectorItemInfo("inqiryCloseOaBillId"));
/* 344 */     sic.add(new SelectorItemInfo("inquiryReject"));
/* 345 */     sic.add(new SelectorItemInfo("inquiryRejectOaBillId"));
/* 346 */     sic.add(new SelectorItemInfo("claimAdd"));
/* 347 */     sic.add(new SelectorItemInfo("claimOaBillId"));
/* 348 */     sic.add(new SelectorItemInfo("claimOaBillNumber"));
/* 349 */     sic.add(new SelectorItemInfo("claimAmount"));
/* 350 */     sic.add(new SelectorItemInfo("oaInquiryBillId"));
/* 351 */     sic.add(new SelectorItemInfo("oaInquiryBillBumber"));
/* 352 */     sic.add(new SelectorItemInfo("oaPrepayBillId"));
/* 353 */     sic.add(new SelectorItemInfo("oaPrepayBillNumber"));
/* 354 */     sic.add(new SelectorItemInfo("isPrepay"));
/* 355 */     sic.add(new SelectorItemInfo("supplier"));
/* 356 */     sic.add(new SelectorItemInfo("oaFlowType"));
/* 357 */     sic.add(new SelectorItemInfo("carNumber"));
/* 358 */     sic.add(new SelectorItemInfo("adminOrg"));
/* 359 */     sic.add(new SelectorItemInfo("person"));
/* 360 */     sic.add(new SelectorItemInfo("parttime"));
/* 361 */     sic.add(new SelectorItemInfo("orgNumber"));
/* 362 */     sic.add(new SelectorItemInfo("orgName"));
/* 363 */     sic.add(new SelectorItemInfo("orgParent"));
/* 364 */     sic.add(new SelectorItemInfo("personNumber"));
/* 365 */     sic.add(new SelectorItemInfo("personName"));
/* 366 */     sic.add(new SelectorItemInfo("personOrg"));
/* 367 */     sic.add(new SelectorItemInfo("parttimeNumber"));
/* 368 */     sic.add(new SelectorItemInfo("parttimeOrg"));
/* 369 */     sic.add(new SelectorItemInfo("claimPerson"));
/* 370 */     return sic;
/*     */   }
/*     */   
/*     */   protected List getQuerySorterFields() {
/* 374 */     List<String> sorterFieldList = new ArrayList();
/* 375 */     sorterFieldList.add("number");
/* 376 */     return sorterFieldList;
/*     */   }
/*     */ 
/*     */   
/*     */   protected List getQueryPKFields() {
/* 381 */     List<String> pkList = new ArrayList();
/* 382 */     pkList.add("id");
/* 383 */     return pkList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IMetaDataPK getMetaDataPK() {
/* 391 */     return (IMetaDataPK)new MetaDataPK("com.kingdee.eas.custom.cbudget.client", "Test2ListUI");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String getEditUIName() {
/* 399 */     return Test2EditUI.class.getName();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ICoreBase getBizInterface() throws Exception {
/* 407 */     return (ICoreBase)Test2Factory.getRemoteInstance();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected IObjectValue createNewData() {
/* 415 */     Test2Info objectValue = new Test2Info();
/* 416 */     return (IObjectValue)objectValue;
/*     */   }
/*     */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\AbstractTest2ListUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */