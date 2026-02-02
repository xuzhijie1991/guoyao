/*      */ package com.kingdee.eas.custom.cbudget.client;
/*      */ import com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox;
/*      */ import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
/*      */ import com.kingdee.bos.ctrl.extendcontrols.ext.IFilterInfoProducer;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
/*      */ import com.kingdee.bos.ctrl.swing.KDCheckBox;
/*      */ import com.kingdee.bos.ctrl.swing.KDFormattedTextField;
/*      */ import com.kingdee.bos.ctrl.swing.KDLabelContainer;
/*      */ import com.kingdee.bos.ctrl.swing.KDTextField;
/*      */ import com.kingdee.bos.ctrl.swing.KDToolBar;
/*      */ import com.kingdee.bos.ctrl.swing.StringUtils;
/*      */ import com.kingdee.bos.dao.AbstractObjectValue;
/*      */ import com.kingdee.bos.dao.IObjectPK;
/*      */ import com.kingdee.bos.dao.IObjectValue;
/*      */ import com.kingdee.bos.metadata.IMetaDataPK;
/*      */ import com.kingdee.bos.metadata.MetaDataPK;
/*      */ import com.kingdee.bos.metadata.entity.SelectorItemCollection;
/*      */ import com.kingdee.bos.metadata.entity.SelectorItemInfo;
/*      */ import com.kingdee.bos.ui.UIFocusTraversalPolicy;
/*      */ import com.kingdee.bos.ui.face.CoreUIObject;
/*      */ import com.kingdee.bos.ui.util.IUIActionPostman;
/*      */ import com.kingdee.bos.ui.util.ResourceBundleHelper;
/*      */ import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
/*      */ import com.kingdee.eas.base.codingrule.ICodingRuleManager;
/*      */ import com.kingdee.eas.base.permission.UserInfo;
/*      */ import com.kingdee.eas.basedata.org.OrgType;
/*      */ import com.kingdee.eas.basedata.org.client.f7.NewOrgUnitFilterInfoProducer;
/*      */ import com.kingdee.eas.common.client.SysContext;
/*      */ import com.kingdee.eas.custom.cbudget.Test2Factory;
/*      */ import com.kingdee.eas.custom.cbudget.Test2Info;
/*      */ import com.kingdee.eas.framework.ICoreBase;
/*      */ import com.kingdee.eas.framework.batchHandler.RequestContext;
/*      */ import com.kingdee.eas.framework.client.EditUI;
import com.kingdee.eas.util.SysUtil;

/*      */ import java.awt.Component;
/*      */ import java.awt.FocusTraversalPolicy;
/*      */ import java.awt.Rectangle;
/*      */ import java.io.Serializable;
/*      */ import java.math.BigDecimal;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.List;
/*      */ import javax.swing.JComponent;
/*      */ import javax.swing.JMenu;
/*      */ import javax.swing.JMenuItem;
import org.apache.log4j.Logger;
/*      */ 
/*      */ public abstract class AbstractTest2EditUI extends EditUI {
/*   48 */   private static final Logger logger = CoreUIObject.getLogger(AbstractTest2EditUI.class);
/*      */   protected KDLabelContainer kDLabelContainer1;
/*      */   protected KDLabelContainer kDLabelContainer2;
/*      */   protected KDLabelContainer kDLabelContainer3;
/*      */   protected KDLabelContainer kDLabelContainer4;
/*      */   protected KDCheckBox chkgetBudget;
/*      */   protected KDCheckBox chkinquiryAdd;
/*      */   protected KDLabelContainer contoaBillId;
/*      */   protected KDLabelContainer contoaBillNumber;
/*      */   protected KDLabelContainer contamount;
/*      */   protected KDCheckBox chkinquryAudit;
/*      */   protected KDLabelContainer continquryAuditOaBillId;
/*      */   protected KDCheckBox chkinquiryClose;
/*      */   protected KDLabelContainer continqiryCloseOaBillId;
/*      */   protected KDCheckBox chkinquiryReject;
/*      */   protected KDLabelContainer continquiryRejectOaBillId;
/*      */   protected KDCheckBox chkclaimAdd;
/*      */   protected KDLabelContainer contclaimOaBillId;
/*      */   protected KDLabelContainer contclaimOaBillNumber;
/*      */   protected KDLabelContainer contclaimAmount;
/*      */   protected KDLabelContainer contoaInquiryBillId;
/*      */   protected KDLabelContainer contoaInquiryBillBumber;
/*      */   protected KDLabelContainer contoaPrepayBillId;
/*      */   protected KDLabelContainer contoaPrepayBillNumber;
/*      */   protected KDCheckBox chkisPrepay;
/*      */   protected KDLabelContainer contsupplier;
/*      */   protected KDLabelContainer contoaFlowType;
/*      */   protected KDLabelContainer contcarNumber;
/*      */   protected KDCheckBox chkadminOrg;
/*      */   protected KDCheckBox chkperson;
/*      */   protected KDCheckBox chkparttime;
/*      */   protected KDLabelContainer contorgNumber;
/*      */   protected KDLabelContainer contorgName;
/*      */   protected KDLabelContainer contorgParent;
/*      */   protected KDLabelContainer contpersonNumber;
/*      */   protected KDLabelContainer contpersonName;
/*      */   protected KDLabelContainer contpersonOrg;
/*      */   protected KDLabelContainer contparttimeNumber;
/*      */   protected KDLabelContainer contparttimeOrg;
/*      */   protected KDLabelContainer contclaimPerson;
/*      */   protected KDTextField txtNumber;
/*      */   protected KDBizMultiLangBox txtName;
/*      */   protected KDTextField txtSimpleName;
/*      */   protected KDBizMultiLangBox txtDescription;
/*      */   protected KDTextField txtoaBillId;
/*      */   protected KDTextField txtoaBillNumber;
/*      */   protected KDFormattedTextField txtamount;
/*      */   protected KDTextField txtinquryAuditOaBillId;
/*      */   protected KDTextField txtinqiryCloseOaBillId;
/*      */   protected KDTextField txtinquiryRejectOaBillId;
/*      */   protected KDTextField txtclaimOaBillId;
/*      */   protected KDTextField txtclaimOaBillNumber;
/*      */   protected KDTextField txtclaimAmount;
/*      */   protected KDTextField txtoaInquiryBillId;
/*      */   protected KDTextField txtoaInquiryBillBumber;
/*      */   protected KDTextField txtoaPrepayBillId;
/*      */   protected KDTextField txtoaPrepayBillNumber;
/*      */   protected KDTextField txtsupplier;
/*      */   protected KDTextField txtoaFlowType;
/*      */   protected KDTextField txtcarNumber;
/*      */   protected KDTextField txtorgNumber;
/*      */   protected KDTextField txtorgName;
/*      */   protected KDTextField txtorgParent;
/*      */   protected KDTextField txtpersonNumber;
/*      */   protected KDTextField txtpersonName;
/*      */   protected KDTextField txtpersonOrg;
/*      */   protected KDTextField txtparttimeNumber;
/*      */   protected KDTextField txtparttimeOrg;
/*      */   protected KDTextField txtclaimPerson;
/*  117 */   protected Test2Info editData = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public AbstractTest2EditUI() throws Exception {
/*  124 */     this.defaultObjectName = "editData";
/*  125 */     jbInit();
/*      */     
/*  127 */     initUIP();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void jbInit() throws Exception {
/*  135 */     this.resHelper = new ResourceBundleHelper(AbstractTest2EditUI.class.getName());
/*  136 */     setUITitle(this.resHelper.getString("this.title"));
/*  137 */     this.kDLabelContainer1 = new KDLabelContainer();
/*  138 */     this.kDLabelContainer2 = new KDLabelContainer();
/*  139 */     this.kDLabelContainer3 = new KDLabelContainer();
/*  140 */     this.kDLabelContainer4 = new KDLabelContainer();
/*  141 */     this.chkgetBudget = new KDCheckBox();
/*  142 */     this.chkinquiryAdd = new KDCheckBox();
/*  143 */     this.contoaBillId = new KDLabelContainer();
/*  144 */     this.contoaBillNumber = new KDLabelContainer();
/*  145 */     this.contamount = new KDLabelContainer();
/*  146 */     this.chkinquryAudit = new KDCheckBox();
/*  147 */     this.continquryAuditOaBillId = new KDLabelContainer();
/*  148 */     this.chkinquiryClose = new KDCheckBox();
/*  149 */     this.continqiryCloseOaBillId = new KDLabelContainer();
/*  150 */     this.chkinquiryReject = new KDCheckBox();
/*  151 */     this.continquiryRejectOaBillId = new KDLabelContainer();
/*  152 */     this.chkclaimAdd = new KDCheckBox();
/*  153 */     this.contclaimOaBillId = new KDLabelContainer();
/*  154 */     this.contclaimOaBillNumber = new KDLabelContainer();
/*  155 */     this.contclaimAmount = new KDLabelContainer();
/*  156 */     this.contoaInquiryBillId = new KDLabelContainer();
/*  157 */     this.contoaInquiryBillBumber = new KDLabelContainer();
/*  158 */     this.contoaPrepayBillId = new KDLabelContainer();
/*  159 */     this.contoaPrepayBillNumber = new KDLabelContainer();
/*  160 */     this.chkisPrepay = new KDCheckBox();
/*  161 */     this.contsupplier = new KDLabelContainer();
/*  162 */     this.contoaFlowType = new KDLabelContainer();
/*  163 */     this.contcarNumber = new KDLabelContainer();
/*  164 */     this.chkadminOrg = new KDCheckBox();
/*  165 */     this.chkperson = new KDCheckBox();
/*  166 */     this.chkparttime = new KDCheckBox();
/*  167 */     this.contorgNumber = new KDLabelContainer();
/*  168 */     this.contorgName = new KDLabelContainer();
/*  169 */     this.contorgParent = new KDLabelContainer();
/*  170 */     this.contpersonNumber = new KDLabelContainer();
/*  171 */     this.contpersonName = new KDLabelContainer();
/*  172 */     this.contpersonOrg = new KDLabelContainer();
/*  173 */     this.contparttimeNumber = new KDLabelContainer();
/*  174 */     this.contparttimeOrg = new KDLabelContainer();
/*  175 */     this.contclaimPerson = new KDLabelContainer();
/*  176 */     this.txtNumber = new KDTextField();
/*  177 */     this.txtName = new KDBizMultiLangBox();
/*  178 */     this.txtSimpleName = new KDTextField();
/*  179 */     this.txtDescription = new KDBizMultiLangBox();
/*  180 */     this.txtoaBillId = new KDTextField();
/*  181 */     this.txtoaBillNumber = new KDTextField();
/*  182 */     this.txtamount = new KDFormattedTextField();
/*  183 */     this.txtinquryAuditOaBillId = new KDTextField();
/*  184 */     this.txtinqiryCloseOaBillId = new KDTextField();
/*  185 */     this.txtinquiryRejectOaBillId = new KDTextField();
/*  186 */     this.txtclaimOaBillId = new KDTextField();
/*  187 */     this.txtclaimOaBillNumber = new KDTextField();
/*  188 */     this.txtclaimAmount = new KDTextField();
/*  189 */     this.txtoaInquiryBillId = new KDTextField();
/*  190 */     this.txtoaInquiryBillBumber = new KDTextField();
/*  191 */     this.txtoaPrepayBillId = new KDTextField();
/*  192 */     this.txtoaPrepayBillNumber = new KDTextField();
/*  193 */     this.txtsupplier = new KDTextField();
/*  194 */     this.txtoaFlowType = new KDTextField();
/*  195 */     this.txtcarNumber = new KDTextField();
/*  196 */     this.txtorgNumber = new KDTextField();
/*  197 */     this.txtorgName = new KDTextField();
/*  198 */     this.txtorgParent = new KDTextField();
/*  199 */     this.txtpersonNumber = new KDTextField();
/*  200 */     this.txtpersonName = new KDTextField();
/*  201 */     this.txtpersonOrg = new KDTextField();
/*  202 */     this.txtparttimeNumber = new KDTextField();
/*  203 */     this.txtparttimeOrg = new KDTextField();
/*  204 */     this.txtclaimPerson = new KDTextField();
/*  205 */     this.kDLabelContainer1.setName("kDLabelContainer1");
/*  206 */     this.kDLabelContainer2.setName("kDLabelContainer2");
/*  207 */     this.kDLabelContainer3.setName("kDLabelContainer3");
/*  208 */     this.kDLabelContainer4.setName("kDLabelContainer4");
/*  209 */     this.chkgetBudget.setName("chkgetBudget");
/*  210 */     this.chkinquiryAdd.setName("chkinquiryAdd");
/*  211 */     this.contoaBillId.setName("contoaBillId");
/*  212 */     this.contoaBillNumber.setName("contoaBillNumber");
/*  213 */     this.contamount.setName("contamount");
/*  214 */     this.chkinquryAudit.setName("chkinquryAudit");
/*  215 */     this.continquryAuditOaBillId.setName("continquryAuditOaBillId");
/*  216 */     this.chkinquiryClose.setName("chkinquiryClose");
/*  217 */     this.continqiryCloseOaBillId.setName("continqiryCloseOaBillId");
/*  218 */     this.chkinquiryReject.setName("chkinquiryReject");
/*  219 */     this.continquiryRejectOaBillId.setName("continquiryRejectOaBillId");
/*  220 */     this.chkclaimAdd.setName("chkclaimAdd");
/*  221 */     this.contclaimOaBillId.setName("contclaimOaBillId");
/*  222 */     this.contclaimOaBillNumber.setName("contclaimOaBillNumber");
/*  223 */     this.contclaimAmount.setName("contclaimAmount");
/*  224 */     this.contoaInquiryBillId.setName("contoaInquiryBillId");
/*  225 */     this.contoaInquiryBillBumber.setName("contoaInquiryBillBumber");
/*  226 */     this.contoaPrepayBillId.setName("contoaPrepayBillId");
/*  227 */     this.contoaPrepayBillNumber.setName("contoaPrepayBillNumber");
/*  228 */     this.chkisPrepay.setName("chkisPrepay");
/*  229 */     this.contsupplier.setName("contsupplier");
/*  230 */     this.contoaFlowType.setName("contoaFlowType");
/*  231 */     this.contcarNumber.setName("contcarNumber");
/*  232 */     this.chkadminOrg.setName("chkadminOrg");
/*  233 */     this.chkperson.setName("chkperson");
/*  234 */     this.chkparttime.setName("chkparttime");
/*  235 */     this.contorgNumber.setName("contorgNumber");
/*  236 */     this.contorgName.setName("contorgName");
/*  237 */     this.contorgParent.setName("contorgParent");
/*  238 */     this.contpersonNumber.setName("contpersonNumber");
/*  239 */     this.contpersonName.setName("contpersonName");
/*  240 */     this.contpersonOrg.setName("contpersonOrg");
/*  241 */     this.contparttimeNumber.setName("contparttimeNumber");
/*  242 */     this.contparttimeOrg.setName("contparttimeOrg");
/*  243 */     this.contclaimPerson.setName("contclaimPerson");
/*  244 */     this.txtNumber.setName("txtNumber");
/*  245 */     this.txtName.setName("txtName");
/*  246 */     this.txtSimpleName.setName("txtSimpleName");
/*  247 */     this.txtDescription.setName("txtDescription");
/*  248 */     this.txtoaBillId.setName("txtoaBillId");
/*  249 */     this.txtoaBillNumber.setName("txtoaBillNumber");
/*  250 */     this.txtamount.setName("txtamount");
/*  251 */     this.txtinquryAuditOaBillId.setName("txtinquryAuditOaBillId");
/*  252 */     this.txtinqiryCloseOaBillId.setName("txtinqiryCloseOaBillId");
/*  253 */     this.txtinquiryRejectOaBillId.setName("txtinquiryRejectOaBillId");
/*  254 */     this.txtclaimOaBillId.setName("txtclaimOaBillId");
/*  255 */     this.txtclaimOaBillNumber.setName("txtclaimOaBillNumber");
/*  256 */     this.txtclaimAmount.setName("txtclaimAmount");
/*  257 */     this.txtoaInquiryBillId.setName("txtoaInquiryBillId");
/*  258 */     this.txtoaInquiryBillBumber.setName("txtoaInquiryBillBumber");
/*  259 */     this.txtoaPrepayBillId.setName("txtoaPrepayBillId");
/*  260 */     this.txtoaPrepayBillNumber.setName("txtoaPrepayBillNumber");
/*  261 */     this.txtsupplier.setName("txtsupplier");
/*  262 */     this.txtoaFlowType.setName("txtoaFlowType");
/*  263 */     this.txtcarNumber.setName("txtcarNumber");
/*  264 */     this.txtorgNumber.setName("txtorgNumber");
/*  265 */     this.txtorgName.setName("txtorgName");
/*  266 */     this.txtorgParent.setName("txtorgParent");
/*  267 */     this.txtpersonNumber.setName("txtpersonNumber");
/*  268 */     this.txtpersonName.setName("txtpersonName");
/*  269 */     this.txtpersonOrg.setName("txtpersonOrg");
/*  270 */     this.txtparttimeNumber.setName("txtparttimeNumber");
/*  271 */     this.txtparttimeOrg.setName("txtparttimeOrg");
/*  272 */     this.txtclaimPerson.setName("txtclaimPerson");
/*      */     
/*  274 */     this.btnPrint.setVisible(false);
/*  275 */     this.btnPrintPreview.setVisible(false);
/*  276 */     this.menuItemPrint.setVisible(false);
/*  277 */     this.menuItemPrintPreview.setVisible(false);
/*      */     
/*  279 */     this.kDLabelContainer1.setBoundLabelText(this.resHelper.getString("kDLabelContainer1.boundLabelText"));
/*  280 */     this.kDLabelContainer1.setBoundLabelLength(100);
/*  281 */     this.kDLabelContainer1.setBoundLabelUnderline(true);
/*  282 */     this.kDLabelContainer1.setVisible(false);
/*      */     
/*  284 */     this.kDLabelContainer2.setBoundLabelText(this.resHelper.getString("kDLabelContainer2.boundLabelText"));
/*  285 */     this.kDLabelContainer2.setBoundLabelLength(100);
/*  286 */     this.kDLabelContainer2.setBoundLabelUnderline(true);
/*  287 */     this.kDLabelContainer2.setVisible(false);
/*      */     
/*  289 */     this.kDLabelContainer3.setBoundLabelText(this.resHelper.getString("kDLabelContainer3.boundLabelText"));
/*  290 */     this.kDLabelContainer3.setBoundLabelLength(100);
/*  291 */     this.kDLabelContainer3.setBoundLabelUnderline(true);
/*  292 */     this.kDLabelContainer3.setVisible(false);
/*      */     
/*  294 */     this.kDLabelContainer4.setBoundLabelText(this.resHelper.getString("kDLabelContainer4.boundLabelText"));
/*  295 */     this.kDLabelContainer4.setBoundLabelLength(100);
/*  296 */     this.kDLabelContainer4.setBoundLabelUnderline(true);
/*  297 */     this.kDLabelContainer4.setBoundLabelAlignment(7);
/*  298 */     this.kDLabelContainer4.setVisible(false);
/*      */     
/*  300 */     this.chkgetBudget.setText(this.resHelper.getString("chkgetBudget.text"));
/*  301 */     this.chkgetBudget.setVisible(true);
/*  302 */     this.chkgetBudget.setHorizontalAlignment(2);
/*      */     
/*  304 */     this.chkinquiryAdd.setText(this.resHelper.getString("chkinquiryAdd.text"));
/*  305 */     this.chkinquiryAdd.setVisible(true);
/*  306 */     this.chkinquiryAdd.setHorizontalAlignment(2);
/*      */     
/*  308 */     this.contoaBillId.setBoundLabelText(this.resHelper.getString("contoaBillId.boundLabelText"));
/*  309 */     this.contoaBillId.setBoundLabelLength(100);
/*  310 */     this.contoaBillId.setBoundLabelUnderline(true);
/*  311 */     this.contoaBillId.setVisible(true);
/*      */     
/*  313 */     this.contoaBillNumber.setBoundLabelText(this.resHelper.getString("contoaBillNumber.boundLabelText"));
/*  314 */     this.contoaBillNumber.setBoundLabelLength(100);
/*  315 */     this.contoaBillNumber.setBoundLabelUnderline(true);
/*  316 */     this.contoaBillNumber.setVisible(true);
/*      */     
/*  318 */     this.contamount.setBoundLabelText(this.resHelper.getString("contamount.boundLabelText"));
/*  319 */     this.contamount.setBoundLabelLength(100);
/*  320 */     this.contamount.setBoundLabelUnderline(true);
/*  321 */     this.contamount.setVisible(true);
/*      */     
/*  323 */     this.chkinquryAudit.setText(this.resHelper.getString("chkinquryAudit.text"));
/*  324 */     this.chkinquryAudit.setVisible(true);
/*  325 */     this.chkinquryAudit.setHorizontalAlignment(2);
/*      */     
/*  327 */     this.continquryAuditOaBillId.setBoundLabelText(this.resHelper.getString("continquryAuditOaBillId.boundLabelText"));
/*  328 */     this.continquryAuditOaBillId.setBoundLabelLength(200);
/*  329 */     this.continquryAuditOaBillId.setBoundLabelUnderline(true);
/*  330 */     this.continquryAuditOaBillId.setVisible(true);
/*      */     
/*  332 */     this.chkinquiryClose.setText(this.resHelper.getString("chkinquiryClose.text"));
/*  333 */     this.chkinquiryClose.setVisible(true);
/*  334 */     this.chkinquiryClose.setHorizontalAlignment(2);
/*      */     
/*  336 */     this.continqiryCloseOaBillId.setBoundLabelText(this.resHelper.getString("continqiryCloseOaBillId.boundLabelText"));
/*  337 */     this.continqiryCloseOaBillId.setBoundLabelLength(180);
/*  338 */     this.continqiryCloseOaBillId.setBoundLabelUnderline(true);
/*  339 */     this.continqiryCloseOaBillId.setVisible(true);
/*      */     
/*  341 */     this.chkinquiryReject.setText(this.resHelper.getString("chkinquiryReject.text"));
/*  342 */     this.chkinquiryReject.setVisible(true);
/*  343 */     this.chkinquiryReject.setHorizontalAlignment(2);
/*      */     
/*  345 */     this.continquiryRejectOaBillId.setBoundLabelText(this.resHelper.getString("continquiryRejectOaBillId.boundLabelText"));
/*  346 */     this.continquiryRejectOaBillId.setBoundLabelLength(200);
/*  347 */     this.continquiryRejectOaBillId.setBoundLabelUnderline(true);
/*  348 */     this.continquiryRejectOaBillId.setVisible(true);
/*      */     
/*  350 */     this.chkclaimAdd.setText(this.resHelper.getString("chkclaimAdd.text"));
/*  351 */     this.chkclaimAdd.setVisible(true);
/*  352 */     this.chkclaimAdd.setHorizontalAlignment(2);
/*      */     
/*  354 */     this.contclaimOaBillId.setBoundLabelText(this.resHelper.getString("contclaimOaBillId.boundLabelText"));
/*  355 */     this.contclaimOaBillId.setBoundLabelLength(150);
/*  356 */     this.contclaimOaBillId.setBoundLabelUnderline(true);
/*  357 */     this.contclaimOaBillId.setVisible(true);
/*      */     
/*  359 */     this.contclaimOaBillNumber.setBoundLabelText(this.resHelper.getString("contclaimOaBillNumber.boundLabelText"));
/*  360 */     this.contclaimOaBillNumber.setBoundLabelLength(150);
/*  361 */     this.contclaimOaBillNumber.setBoundLabelUnderline(true);
/*  362 */     this.contclaimOaBillNumber.setVisible(true);
/*      */     
/*  364 */     this.contclaimAmount.setBoundLabelText(this.resHelper.getString("contclaimAmount.boundLabelText"));
/*  365 */     this.contclaimAmount.setBoundLabelLength(100);
/*  366 */     this.contclaimAmount.setBoundLabelUnderline(true);
/*  367 */     this.contclaimAmount.setVisible(true);
/*      */     
/*  369 */     this.contoaInquiryBillId.setBoundLabelText(this.resHelper.getString("contoaInquiryBillId.boundLabelText"));
/*  370 */     this.contoaInquiryBillId.setBoundLabelLength(150);
/*  371 */     this.contoaInquiryBillId.setBoundLabelUnderline(true);
/*  372 */     this.contoaInquiryBillId.setVisible(true);
/*      */     
/*  374 */     this.contoaInquiryBillBumber.setBoundLabelText(this.resHelper.getString("contoaInquiryBillBumber.boundLabelText"));
/*  375 */     this.contoaInquiryBillBumber.setBoundLabelLength(180);
/*  376 */     this.contoaInquiryBillBumber.setBoundLabelUnderline(true);
/*  377 */     this.contoaInquiryBillBumber.setVisible(true);
/*      */     
/*  379 */     this.contoaPrepayBillId.setBoundLabelText(this.resHelper.getString("contoaPrepayBillId.boundLabelText"));
/*  380 */     this.contoaPrepayBillId.setBoundLabelLength(150);
/*  381 */     this.contoaPrepayBillId.setBoundLabelUnderline(true);
/*  382 */     this.contoaPrepayBillId.setVisible(true);
/*      */     
/*  384 */     this.contoaPrepayBillNumber.setBoundLabelText(this.resHelper.getString("contoaPrepayBillNumber.boundLabelText"));
/*  385 */     this.contoaPrepayBillNumber.setBoundLabelLength(150);
/*  386 */     this.contoaPrepayBillNumber.setBoundLabelUnderline(true);
/*  387 */     this.contoaPrepayBillNumber.setVisible(true);
/*      */     
/*  389 */     this.chkisPrepay.setText(this.resHelper.getString("chkisPrepay.text"));
/*  390 */     this.chkisPrepay.setVisible(true);
/*  391 */     this.chkisPrepay.setHorizontalAlignment(2);
/*      */     
/*  393 */     this.contsupplier.setBoundLabelText(this.resHelper.getString("contsupplier.boundLabelText"));
/*  394 */     this.contsupplier.setBoundLabelLength(100);
/*  395 */     this.contsupplier.setBoundLabelUnderline(true);
/*  396 */     this.contsupplier.setVisible(true);
/*      */     
/*  398 */     this.contoaFlowType.setBoundLabelText(this.resHelper.getString("contoaFlowType.boundLabelText"));
/*  399 */     this.contoaFlowType.setBoundLabelLength(100);
/*  400 */     this.contoaFlowType.setBoundLabelUnderline(true);
/*  401 */     this.contoaFlowType.setVisible(true);
/*      */     
/*  403 */     this.contcarNumber.setBoundLabelText(this.resHelper.getString("contcarNumber.boundLabelText"));
/*  404 */     this.contcarNumber.setBoundLabelLength(100);
/*  405 */     this.contcarNumber.setBoundLabelUnderline(true);
/*  406 */     this.contcarNumber.setVisible(true);
/*      */     
/*  408 */     this.chkadminOrg.setText(this.resHelper.getString("chkadminOrg.text"));
/*  409 */     this.chkadminOrg.setVisible(true);
/*  410 */     this.chkadminOrg.setHorizontalAlignment(2);
/*      */     
/*  412 */     this.chkperson.setText(this.resHelper.getString("chkperson.text"));
/*  413 */     this.chkperson.setVisible(true);
/*  414 */     this.chkperson.setHorizontalAlignment(2);
/*      */     
/*  416 */     this.chkparttime.setText(this.resHelper.getString("chkparttime.text"));
/*  417 */     this.chkparttime.setVisible(true);
/*  418 */     this.chkparttime.setHorizontalAlignment(2);
/*      */     
/*  420 */     this.contorgNumber.setBoundLabelText(this.resHelper.getString("contorgNumber.boundLabelText"));
/*  421 */     this.contorgNumber.setBoundLabelLength(100);
/*  422 */     this.contorgNumber.setBoundLabelUnderline(true);
/*  423 */     this.contorgNumber.setVisible(true);
/*      */     
/*  425 */     this.contorgName.setBoundLabelText(this.resHelper.getString("contorgName.boundLabelText"));
/*  426 */     this.contorgName.setBoundLabelLength(100);
/*  427 */     this.contorgName.setBoundLabelUnderline(true);
/*  428 */     this.contorgName.setVisible(true);
/*      */     
/*  430 */     this.contorgParent.setBoundLabelText(this.resHelper.getString("contorgParent.boundLabelText"));
/*  431 */     this.contorgParent.setBoundLabelLength(100);
/*  432 */     this.contorgParent.setBoundLabelUnderline(true);
/*  433 */     this.contorgParent.setVisible(true);
/*      */     
/*  435 */     this.contpersonNumber.setBoundLabelText(this.resHelper.getString("contpersonNumber.boundLabelText"));
/*  436 */     this.contpersonNumber.setBoundLabelLength(100);
/*  437 */     this.contpersonNumber.setBoundLabelUnderline(true);
/*  438 */     this.contpersonNumber.setVisible(true);
/*      */     
/*  440 */     this.contpersonName.setBoundLabelText(this.resHelper.getString("contpersonName.boundLabelText"));
/*  441 */     this.contpersonName.setBoundLabelLength(100);
/*  442 */     this.contpersonName.setBoundLabelUnderline(true);
/*  443 */     this.contpersonName.setVisible(true);
/*      */     
/*  445 */     this.contpersonOrg.setBoundLabelText(this.resHelper.getString("contpersonOrg.boundLabelText"));
/*  446 */     this.contpersonOrg.setBoundLabelLength(100);
/*  447 */     this.contpersonOrg.setBoundLabelUnderline(true);
/*  448 */     this.contpersonOrg.setVisible(true);
/*      */     
/*  450 */     this.contparttimeNumber.setBoundLabelText(this.resHelper.getString("contparttimeNumber.boundLabelText"));
/*  451 */     this.contparttimeNumber.setBoundLabelLength(150);
/*  452 */     this.contparttimeNumber.setBoundLabelUnderline(true);
/*  453 */     this.contparttimeNumber.setVisible(true);
/*      */     
/*  455 */     this.contparttimeOrg.setBoundLabelText(this.resHelper.getString("contparttimeOrg.boundLabelText"));
/*  456 */     this.contparttimeOrg.setBoundLabelLength(100);
/*  457 */     this.contparttimeOrg.setBoundLabelUnderline(true);
/*  458 */     this.contparttimeOrg.setVisible(true);
/*      */     
/*  460 */     this.contclaimPerson.setBoundLabelText(this.resHelper.getString("contclaimPerson.boundLabelText"));
/*  461 */     this.contclaimPerson.setBoundLabelLength(100);
/*  462 */     this.contclaimPerson.setBoundLabelUnderline(true);
/*  463 */     this.contclaimPerson.setVisible(true);
/*      */     
/*  465 */     this.txtNumber.setMaxLength(80);
/*  466 */     this.txtNumber.setVisible(false);
/*  467 */     this.txtNumber.setEnabled(false);
/*      */     
/*  469 */     this.txtName.setEnabled(false);
/*  470 */     this.txtName.setVisible(false);
/*      */     
/*  472 */     this.txtSimpleName.setMaxLength(80);
/*  473 */     this.txtSimpleName.setVisible(false);
/*  474 */     this.txtSimpleName.setEnabled(false);
/*      */     
/*  476 */     this.txtDescription.setEnabled(false);
/*  477 */     this.txtDescription.setVisible(false);
/*      */     
/*  479 */     this.txtoaBillId.setVisible(true);
/*  480 */     this.txtoaBillId.setHorizontalAlignment(2);
/*  481 */     this.txtoaBillId.setMaxLength(100);
/*  482 */     this.txtoaBillId.setRequired(false);
/*      */     
/*  484 */     this.txtoaBillNumber.setVisible(true);
/*  485 */     this.txtoaBillNumber.setHorizontalAlignment(2);
/*  486 */     this.txtoaBillNumber.setMaxLength(100);
/*  487 */     this.txtoaBillNumber.setRequired(false);
/*      */     
/*  489 */     this.txtamount.setVisible(true);
/*  490 */     this.txtamount.setHorizontalAlignment(2);
/*  491 */     this.txtamount.setDataType(1);
/*  492 */     this.txtamount.setSupportedEmpty(true);
/*  493 */     this.txtamount.setMinimumValue(new BigDecimal("-1.0E18"));
/*  494 */     this.txtamount.setMaximumValue(new BigDecimal("1.0E18"));
/*  495 */     this.txtamount.setPrecision(2);
/*  496 */     this.txtamount.setRequired(false);
/*      */     
/*  498 */     this.txtinquryAuditOaBillId.setVisible(true);
/*  499 */     this.txtinquryAuditOaBillId.setHorizontalAlignment(2);
/*  500 */     this.txtinquryAuditOaBillId.setMaxLength(100);
/*  501 */     this.txtinquryAuditOaBillId.setRequired(false);
/*      */     
/*  503 */     this.txtinqiryCloseOaBillId.setVisible(true);
/*  504 */     this.txtinqiryCloseOaBillId.setHorizontalAlignment(2);
/*  505 */     this.txtinqiryCloseOaBillId.setMaxLength(100);
/*  506 */     this.txtinqiryCloseOaBillId.setRequired(false);
/*      */     
/*  508 */     this.txtinquiryRejectOaBillId.setVisible(true);
/*  509 */     this.txtinquiryRejectOaBillId.setHorizontalAlignment(2);
/*  510 */     this.txtinquiryRejectOaBillId.setMaxLength(100);
/*  511 */     this.txtinquiryRejectOaBillId.setRequired(false);
/*      */     
/*  513 */     this.txtclaimOaBillId.setVisible(true);
/*  514 */     this.txtclaimOaBillId.setHorizontalAlignment(2);
/*  515 */     this.txtclaimOaBillId.setMaxLength(100);
/*  516 */     this.txtclaimOaBillId.setRequired(false);
/*      */     
/*  518 */     this.txtclaimOaBillNumber.setVisible(true);
/*  519 */     this.txtclaimOaBillNumber.setHorizontalAlignment(2);
/*  520 */     this.txtclaimOaBillNumber.setMaxLength(100);
/*  521 */     this.txtclaimOaBillNumber.setRequired(false);
/*      */     
/*  523 */     this.txtclaimAmount.setVisible(true);
/*  524 */     this.txtclaimAmount.setHorizontalAlignment(2);
/*  525 */     this.txtclaimAmount.setMaxLength(100);
/*  526 */     this.txtclaimAmount.setRequired(false);
/*      */     
/*  528 */     this.txtoaInquiryBillId.setVisible(true);
/*  529 */     this.txtoaInquiryBillId.setHorizontalAlignment(2);
/*  530 */     this.txtoaInquiryBillId.setMaxLength(100);
/*  531 */     this.txtoaInquiryBillId.setRequired(false);
/*      */     
/*  533 */     this.txtoaInquiryBillBumber.setVisible(true);
/*  534 */     this.txtoaInquiryBillBumber.setHorizontalAlignment(2);
/*  535 */     this.txtoaInquiryBillBumber.setMaxLength(100);
/*  536 */     this.txtoaInquiryBillBumber.setRequired(false);
/*      */     
/*  538 */     this.txtoaPrepayBillId.setVisible(true);
/*  539 */     this.txtoaPrepayBillId.setHorizontalAlignment(2);
/*  540 */     this.txtoaPrepayBillId.setMaxLength(100);
/*  541 */     this.txtoaPrepayBillId.setRequired(false);
/*      */     
/*  543 */     this.txtoaPrepayBillNumber.setVisible(true);
/*  544 */     this.txtoaPrepayBillNumber.setHorizontalAlignment(2);
/*  545 */     this.txtoaPrepayBillNumber.setMaxLength(100);
/*  546 */     this.txtoaPrepayBillNumber.setRequired(false);
/*      */     
/*  548 */     this.txtsupplier.setVisible(true);
/*  549 */     this.txtsupplier.setHorizontalAlignment(2);
/*  550 */     this.txtsupplier.setMaxLength(100);
/*  551 */     this.txtsupplier.setRequired(false);
/*      */     
/*  553 */     this.txtoaFlowType.setVisible(true);
/*  554 */     this.txtoaFlowType.setHorizontalAlignment(2);
/*  555 */     this.txtoaFlowType.setMaxLength(100);
/*  556 */     this.txtoaFlowType.setRequired(false);
/*      */     
/*  558 */     this.txtcarNumber.setVisible(true);
/*  559 */     this.txtcarNumber.setHorizontalAlignment(2);
/*  560 */     this.txtcarNumber.setMaxLength(100);
/*  561 */     this.txtcarNumber.setRequired(false);
/*      */     
/*  563 */     this.txtorgNumber.setVisible(true);
/*  564 */     this.txtorgNumber.setHorizontalAlignment(2);
/*  565 */     this.txtorgNumber.setMaxLength(100);
/*  566 */     this.txtorgNumber.setRequired(false);
/*      */     
/*  568 */     this.txtorgName.setVisible(true);
/*  569 */     this.txtorgName.setHorizontalAlignment(2);
/*  570 */     this.txtorgName.setMaxLength(100);
/*  571 */     this.txtorgName.setRequired(false);
/*      */     
/*  573 */     this.txtorgParent.setVisible(true);
/*  574 */     this.txtorgParent.setHorizontalAlignment(2);
/*  575 */     this.txtorgParent.setMaxLength(100);
/*  576 */     this.txtorgParent.setRequired(false);
/*      */     
/*  578 */     this.txtpersonNumber.setVisible(true);
/*  579 */     this.txtpersonNumber.setHorizontalAlignment(2);
/*  580 */     this.txtpersonNumber.setMaxLength(100);
/*  581 */     this.txtpersonNumber.setRequired(false);
/*      */     
/*  583 */     this.txtpersonName.setVisible(true);
/*  584 */     this.txtpersonName.setHorizontalAlignment(2);
/*  585 */     this.txtpersonName.setMaxLength(100);
/*  586 */     this.txtpersonName.setRequired(false);
/*      */     
/*  588 */     this.txtpersonOrg.setVisible(true);
/*  589 */     this.txtpersonOrg.setHorizontalAlignment(2);
/*  590 */     this.txtpersonOrg.setMaxLength(100);
/*  591 */     this.txtpersonOrg.setRequired(false);
/*      */     
/*  593 */     this.txtparttimeNumber.setVisible(true);
/*  594 */     this.txtparttimeNumber.setHorizontalAlignment(2);
/*  595 */     this.txtparttimeNumber.setMaxLength(100);
/*  596 */     this.txtparttimeNumber.setRequired(false);
/*      */     
/*  598 */     this.txtparttimeOrg.setVisible(true);
/*  599 */     this.txtparttimeOrg.setHorizontalAlignment(2);
/*  600 */     this.txtparttimeOrg.setMaxLength(100);
/*  601 */     this.txtparttimeOrg.setRequired(false);
/*      */     
/*  603 */     this.txtclaimPerson.setVisible(true);
/*  604 */     this.txtclaimPerson.setHorizontalAlignment(2);
/*  605 */     this.txtclaimPerson.setMaxLength(100);
/*  606 */     this.txtclaimPerson.setRequired(false);
/*  607 */     setFocusTraversalPolicy((FocusTraversalPolicy)new UIFocusTraversalPolicy(new Component[] { (Component)this.chkgetBudget, (Component)this.chkinquiryAdd, (Component)this.txtoaBillId, (Component)this.txtoaBillNumber, (Component)this.txtamount, (Component)this.chkinquryAudit, (Component)this.txtinquryAuditOaBillId, (Component)this.chkinquiryClose, (Component)this.txtinqiryCloseOaBillId, (Component)this.chkinquiryReject, (Component)this.txtinquiryRejectOaBillId, (Component)this.chkclaimAdd, (Component)this.txtclaimOaBillId, (Component)this.txtclaimOaBillNumber, (Component)this.txtclaimAmount, (Component)this.txtoaInquiryBillId, (Component)this.txtoaInquiryBillBumber, (Component)this.txtoaPrepayBillId, (Component)this.txtoaPrepayBillNumber, (Component)this.chkisPrepay, (Component)this.txtsupplier, (Component)this.txtoaFlowType, (Component)this.txtcarNumber, (Component)this.chkadminOrg, (Component)this.chkperson, (Component)this.chkparttime, (Component)this.txtorgNumber, (Component)this.txtorgName, (Component)this.txtorgParent, (Component)this.txtpersonNumber, (Component)this.txtpersonName, (Component)this.txtpersonOrg, (Component)this.txtparttimeNumber, (Component)this.txtparttimeOrg, (Component)this.txtclaimPerson }));
/*  608 */     setFocusCycleRoot(true);
/*      */     
/*  610 */     registerBindings();
/*  611 */     registerUIState();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public KDToolBar[] getUIMultiToolBar() {
/*  617 */     List list = new ArrayList();
/*  618 */     KDToolBar[] bars = super.getUIMultiToolBar();
/*  619 */     if (bars != null) {
/*  620 */       list.addAll(Arrays.asList(bars));
/*      */     }
/*  622 */     return (KDToolBar[])list.toArray((Object[])new KDToolBar[list.size()]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void initUIContentLayout() {
/*  633 */     setBounds(new Rectangle(0, 0, 988, 645));
/*  634 */     setLayout(null);
/*  635 */     this.kDLabelContainer1.setBounds(new Rectangle(597, 704, 270, 19));
/*  636 */     add((Component)this.kDLabelContainer1, null);
/*  637 */     this.kDLabelContainer2.setBounds(new Rectangle(597, 741, 270, 19));
/*  638 */     add((Component)this.kDLabelContainer2, null);
/*  639 */     this.kDLabelContainer3.setBounds(new Rectangle(597, 778, 270, 19));
/*  640 */     add((Component)this.kDLabelContainer3, null);
/*  641 */     this.kDLabelContainer4.setBounds(new Rectangle(597, 815, 270, 19));
/*  642 */     add((Component)this.kDLabelContainer4, null);
/*  643 */     this.chkgetBudget.setBounds(new Rectangle(46, 50, 136, 19));
/*  644 */     add((Component)this.chkgetBudget, null);
/*  645 */     this.chkinquiryAdd.setBounds(new Rectangle(45, 83, 126, 19));
/*  646 */     add((Component)this.chkinquiryAdd, null);
/*  647 */     this.contoaBillId.setBounds(new Rectangle(188, 82, 214, 19));
/*  648 */     add((Component)this.contoaBillId, null);
/*  649 */     this.contoaBillNumber.setBounds(new Rectangle(421, 82, 270, 19));
/*  650 */     add((Component)this.contoaBillNumber, null);
/*  651 */     this.contamount.setBounds(new Rectangle(709, 81, 214, 19));
/*  652 */     add((Component)this.contamount, null);
/*  653 */     this.chkinquryAudit.setBounds(new Rectangle(44, 117, 121, 19));
/*  654 */     add((Component)this.chkinquryAudit, null);
/*  655 */     this.continquryAuditOaBillId.setBounds(new Rectangle(188, 115, 335, 19));
/*  656 */     add((Component)this.continquryAuditOaBillId, null);
/*  657 */     this.chkinquiryClose.setBounds(new Rectangle(42, 183, 131, 19));
/*  658 */     add((Component)this.chkinquiryClose, null);
/*  659 */     this.continqiryCloseOaBillId.setBounds(new Rectangle(187, 181, 337, 19));
/*  660 */     add((Component)this.continqiryCloseOaBillId, null);
/*  661 */     this.chkinquiryReject.setBounds(new Rectangle(42, 152, 147, 19));
/*  662 */     add((Component)this.chkinquiryReject, null);
/*  663 */     this.continquiryRejectOaBillId.setBounds(new Rectangle(190, 151, 334, 19));
/*  664 */     add((Component)this.continquiryRejectOaBillId, null);
/*  665 */     this.chkclaimAdd.setBounds(new Rectangle(42, 230, 142, 19));
/*  666 */     add((Component)this.chkclaimAdd, null);
/*  667 */     this.contclaimOaBillId.setBounds(new Rectangle(180, 227, 270, 19));
/*  668 */     add((Component)this.contclaimOaBillId, null);
/*  669 */     this.contclaimOaBillNumber.setBounds(new Rectangle(481, 225, 270, 19));
/*  670 */     add((Component)this.contclaimOaBillNumber, null);
/*  671 */     this.contclaimAmount.setBounds(new Rectangle(762, 226, 211, 19));
/*  672 */     add((Component)this.contclaimAmount, null);
/*  673 */     this.contoaInquiryBillId.setBounds(new Rectangle(180, 262, 270, 19));
/*  674 */     add((Component)this.contoaInquiryBillId, null);
/*  675 */     this.contoaInquiryBillBumber.setBounds(new Rectangle(482, 259, 270, 19));
/*  676 */     add((Component)this.contoaInquiryBillBumber, null);
/*  677 */     this.contoaPrepayBillId.setBounds(new Rectangle(181, 297, 270, 19));
/*  678 */     add((Component)this.contoaPrepayBillId, null);
/*  679 */     this.contoaPrepayBillNumber.setBounds(new Rectangle(483, 294, 270, 19));
/*  680 */     add((Component)this.contoaPrepayBillNumber, null);
/*  681 */     this.chkisPrepay.setBounds(new Rectangle(766, 260, 211, 19));
/*  682 */     add((Component)this.chkisPrepay, null);
/*  683 */     this.contsupplier.setBounds(new Rectangle(182, 330, 270, 19));
/*  684 */     add((Component)this.contsupplier, null);
/*  685 */     this.contoaFlowType.setBounds(new Rectangle(182, 366, 270, 19));
/*  686 */     add((Component)this.contoaFlowType, null);
/*  687 */     this.contcarNumber.setBounds(new Rectangle(775, 368, 200, 19));
/*  688 */     add((Component)this.contcarNumber, null);
/*  689 */     this.chkadminOrg.setBounds(new Rectangle(53, 409, 117, 19));
/*  690 */     add((Component)this.chkadminOrg, null);
/*  691 */     this.chkperson.setBounds(new Rectangle(53, 467, 113, 19));
/*  692 */     add((Component)this.chkperson, null);
/*  693 */     this.chkparttime.setBounds(new Rectangle(54, 524, 114, 19));
/*  694 */     add((Component)this.chkparttime, null);
/*  695 */     this.contorgNumber.setBounds(new Rectangle(183, 404, 270, 19));
/*  696 */     add((Component)this.contorgNumber, null);
/*  697 */     this.contorgName.setBounds(new Rectangle(483, 403, 270, 19));
/*  698 */     add((Component)this.contorgName, null);
/*  699 */     this.contorgParent.setBounds(new Rectangle(183, 430, 270, 19));
/*  700 */     add((Component)this.contorgParent, null);
/*  701 */     this.contpersonNumber.setBounds(new Rectangle(178, 467, 270, 19));
/*  702 */     add((Component)this.contpersonNumber, null);
/*  703 */     this.contpersonName.setBounds(new Rectangle(477, 468, 270, 19));
/*  704 */     add((Component)this.contpersonName, null);
/*  705 */     this.contpersonOrg.setBounds(new Rectangle(179, 492, 270, 19));
/*  706 */     add((Component)this.contpersonOrg, null);
/*  707 */     this.contparttimeNumber.setBounds(new Rectangle(175, 526, 270, 19));
/*  708 */     add((Component)this.contparttimeNumber, null);
/*  709 */     this.contparttimeOrg.setBounds(new Rectangle(472, 526, 270, 19));
/*  710 */     add((Component)this.contparttimeOrg, null);
/*  711 */     this.contclaimPerson.setBounds(new Rectangle(485, 367, 270, 19));
/*  712 */     add((Component)this.contclaimPerson, null);
/*      */     
/*  714 */     this.kDLabelContainer1.setBoundEditor((JComponent)this.txtNumber);
/*      */     
/*  716 */     this.kDLabelContainer2.setBoundEditor((JComponent)this.txtName);
/*      */     
/*  718 */     this.kDLabelContainer3.setBoundEditor((JComponent)this.txtSimpleName);
/*      */     
/*  720 */     this.kDLabelContainer4.setBoundEditor((JComponent)this.txtDescription);
/*      */     
/*  722 */     this.contoaBillId.setBoundEditor((JComponent)this.txtoaBillId);
/*      */     
/*  724 */     this.contoaBillNumber.setBoundEditor((JComponent)this.txtoaBillNumber);
/*      */     
/*  726 */     this.contamount.setBoundEditor((JComponent)this.txtamount);
/*      */     
/*  728 */     this.continquryAuditOaBillId.setBoundEditor((JComponent)this.txtinquryAuditOaBillId);
/*      */     
/*  730 */     this.continqiryCloseOaBillId.setBoundEditor((JComponent)this.txtinqiryCloseOaBillId);
/*      */     
/*  732 */     this.continquiryRejectOaBillId.setBoundEditor((JComponent)this.txtinquiryRejectOaBillId);
/*      */     
/*  734 */     this.contclaimOaBillId.setBoundEditor((JComponent)this.txtclaimOaBillId);
/*      */     
/*  736 */     this.contclaimOaBillNumber.setBoundEditor((JComponent)this.txtclaimOaBillNumber);
/*      */     
/*  738 */     this.contclaimAmount.setBoundEditor((JComponent)this.txtclaimAmount);
/*      */     
/*  740 */     this.contoaInquiryBillId.setBoundEditor((JComponent)this.txtoaInquiryBillId);
/*      */     
/*  742 */     this.contoaInquiryBillBumber.setBoundEditor((JComponent)this.txtoaInquiryBillBumber);
/*      */     
/*  744 */     this.contoaPrepayBillId.setBoundEditor((JComponent)this.txtoaPrepayBillId);
/*      */     
/*  746 */     this.contoaPrepayBillNumber.setBoundEditor((JComponent)this.txtoaPrepayBillNumber);
/*      */     
/*  748 */     this.contsupplier.setBoundEditor((JComponent)this.txtsupplier);
/*      */     
/*  750 */     this.contoaFlowType.setBoundEditor((JComponent)this.txtoaFlowType);
/*      */     
/*  752 */     this.contcarNumber.setBoundEditor((JComponent)this.txtcarNumber);
/*      */     
/*  754 */     this.contorgNumber.setBoundEditor((JComponent)this.txtorgNumber);
/*      */     
/*  756 */     this.contorgName.setBoundEditor((JComponent)this.txtorgName);
/*      */     
/*  758 */     this.contorgParent.setBoundEditor((JComponent)this.txtorgParent);
/*      */     
/*  760 */     this.contpersonNumber.setBoundEditor((JComponent)this.txtpersonNumber);
/*      */     
/*  762 */     this.contpersonName.setBoundEditor((JComponent)this.txtpersonName);
/*      */     
/*  764 */     this.contpersonOrg.setBoundEditor((JComponent)this.txtpersonOrg);
/*      */     
/*  766 */     this.contparttimeNumber.setBoundEditor((JComponent)this.txtparttimeNumber);
/*      */     
/*  768 */     this.contparttimeOrg.setBoundEditor((JComponent)this.txtparttimeOrg);
/*      */     
/*  770 */     this.contclaimPerson.setBoundEditor((JComponent)this.txtclaimPerson);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void initUIMenuBarLayout() {
/*  780 */     this.menuBar.add((JMenu)this.menuFile);
/*  781 */     this.menuBar.add((JMenu)this.menuEdit);
/*  782 */     this.menuBar.add((JMenu)this.MenuService);
/*  783 */     this.menuBar.add((JMenu)this.menuView);
/*  784 */     this.menuBar.add((JMenu)this.menuBiz);
/*  785 */     this.menuBar.add((JMenu)this.menuTool);
/*  786 */     this.menuBar.add((JMenu)this.menuHelp);
/*      */     
/*  788 */     this.menuFile.add((JMenuItem)this.menuItemAddNew);
/*  789 */     this.menuFile.add((Component)this.kDSeparator1);
/*  790 */     this.menuFile.add((JMenuItem)this.menuItemCloudFeed);
/*  791 */     this.menuFile.add((JMenuItem)this.menuItemSave);
/*  792 */     this.menuFile.add((JMenuItem)this.menuItemCloudScreen);
/*  793 */     this.menuFile.add((JMenuItem)this.menuItemSubmit);
/*  794 */     this.menuFile.add((JMenuItem)this.menuItemCloudShare);
/*  795 */     this.menuFile.add((JMenuItem)this.menuSubmitOption);
/*  796 */     this.menuFile.add((Component)this.kdSeparatorFWFile1);
/*  797 */     this.menuFile.add((JMenuItem)this.rMenuItemSubmit);
/*  798 */     this.menuFile.add((JMenuItem)this.rMenuItemSubmitAndAddNew);
/*  799 */     this.menuFile.add((JMenuItem)this.rMenuItemSubmitAndPrint);
/*  800 */     this.menuFile.add((Component)this.separatorFile1);
/*  801 */     this.menuFile.add((JMenuItem)this.MenuItemAttachment);
/*  802 */     this.menuFile.add((Component)this.kDSeparator2);
/*  803 */     this.menuFile.add((JMenuItem)this.menuItemPageSetup);
/*  804 */     this.menuFile.add((JMenuItem)this.menuItemPrint);
/*  805 */     this.menuFile.add((JMenuItem)this.menuItemPrintPreview);
/*  806 */     this.menuFile.add((Component)this.kDSeparator3);
/*  807 */     this.menuFile.add((JMenuItem)this.menuItemExitCurrent);
/*      */     
/*  809 */     this.menuSubmitOption.add((JMenuItem)this.chkMenuItemSubmitAndAddNew);
/*  810 */     this.menuSubmitOption.add((JMenuItem)this.chkMenuItemSubmitAndPrint);
/*      */     
/*  812 */     this.menuEdit.add((JMenuItem)this.menuItemCopy);
/*  813 */     this.menuEdit.add((JMenuItem)this.menuItemEdit);
/*  814 */     this.menuEdit.add((JMenuItem)this.menuItemRemove);
/*  815 */     this.menuEdit.add((Component)this.kDSeparator4);
/*  816 */     this.menuEdit.add((JMenuItem)this.menuItemReset);
/*      */     
/*  818 */     this.MenuService.add((JMenuItem)this.MenuItemKnowStore);
/*  819 */     this.MenuService.add((JMenuItem)this.MenuItemAnwser);
/*  820 */     this.MenuService.add((Component)this.SepratorService);
/*  821 */     this.MenuService.add((JMenuItem)this.MenuItemRemoteAssist);
/*      */     
/*  823 */     this.menuView.add((JMenuItem)this.menuItemFirst);
/*  824 */     this.menuView.add((JMenuItem)this.menuItemPre);
/*  825 */     this.menuView.add((JMenuItem)this.menuItemNext);
/*  826 */     this.menuView.add((JMenuItem)this.menuItemLast);
/*      */     
/*  828 */     this.menuBiz.add((JMenuItem)this.menuItemCancelCancel);
/*  829 */     this.menuBiz.add((JMenuItem)this.menuItemCancel);
/*      */     
/*  831 */     this.menuTool.add((JMenuItem)this.menuItemMsgFormat);
/*  832 */     this.menuTool.add((JMenuItem)this.menuItemSendMessage);
/*  833 */     this.menuTool.add((JMenuItem)this.menuItemCalculator);
/*  834 */     this.menuTool.add((JMenuItem)this.menuItemToolBarCustom);
/*      */     
/*  836 */     this.menuHelp.add((JMenuItem)this.menuItemHelp);
/*  837 */     this.menuHelp.add((Component)this.kDSeparator12);
/*  838 */     this.menuHelp.add((JMenuItem)this.menuItemRegPro);
/*  839 */     this.menuHelp.add((JMenuItem)this.menuItemPersonalSite);
/*  840 */     this.menuHelp.add(this.helpseparatorDiv);
/*  841 */     this.menuHelp.add((JMenuItem)this.menuitemProductval);
/*  842 */     this.menuHelp.add((Component)this.kDSeparatorProduct);
/*  843 */     this.menuHelp.add((JMenuItem)this.menuItemAbout);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void initUIToolBarLayout() {
/*  852 */     this.toolBar.add((Component)this.btnAddNew);
/*  853 */     this.toolBar.add((Component)this.btnCloud);
/*  854 */     this.toolBar.add((Component)this.btnEdit);
/*  855 */     this.toolBar.add((Component)this.btnXunTong);
/*  856 */     this.toolBar.add((Component)this.btnReset);
/*  857 */     this.toolBar.add((Component)this.kDSeparatorCloud);
/*  858 */     this.toolBar.add((Component)this.btnSave);
/*  859 */     this.toolBar.add((Component)this.btnSubmit);
/*  860 */     this.toolBar.add((Component)this.btnCopy);
/*  861 */     this.toolBar.add((Component)this.btnRemove);
/*  862 */     this.toolBar.add((Component)this.btnAttachment);
/*  863 */     this.toolBar.add(this.separatorFW1);
/*  864 */     this.toolBar.add((Component)this.btnPageSetup);
/*  865 */     this.toolBar.add((Component)this.btnPrint);
/*  866 */     this.toolBar.add((Component)this.btnPrintPreview);
/*  867 */     this.toolBar.add(this.separatorFW2);
/*  868 */     this.toolBar.add((Component)this.btnFirst);
/*  869 */     this.toolBar.add((Component)this.btnPre);
/*  870 */     this.toolBar.add((Component)this.btnNext);
/*  871 */     this.toolBar.add((Component)this.btnLast);
/*  872 */     this.toolBar.add(this.separatorFW3);
/*  873 */     this.toolBar.add((Component)this.btnCancelCancel);
/*  874 */     this.toolBar.add((Component)this.btnCancel);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void registerBindings() {
/*  881 */     this.dataBinder.registerBinding("getBudget", boolean.class, (Component)this.chkgetBudget, "selected");
/*  882 */     this.dataBinder.registerBinding("inquiryAdd", boolean.class, (Component)this.chkinquiryAdd, "selected");
/*  883 */     this.dataBinder.registerBinding("inquryAudit", boolean.class, (Component)this.chkinquryAudit, "selected");
/*  884 */     this.dataBinder.registerBinding("inquiryClose", boolean.class, (Component)this.chkinquiryClose, "selected");
/*  885 */     this.dataBinder.registerBinding("inquiryReject", boolean.class, (Component)this.chkinquiryReject, "selected");
/*  886 */     this.dataBinder.registerBinding("claimAdd", boolean.class, (Component)this.chkclaimAdd, "selected");
/*  887 */     this.dataBinder.registerBinding("isPrepay", boolean.class, (Component)this.chkisPrepay, "selected");
/*  888 */     this.dataBinder.registerBinding("adminOrg", boolean.class, (Component)this.chkadminOrg, "selected");
/*  889 */     this.dataBinder.registerBinding("person", boolean.class, (Component)this.chkperson, "selected");
/*  890 */     this.dataBinder.registerBinding("parttime", boolean.class, (Component)this.chkparttime, "selected");
/*  891 */     this.dataBinder.registerBinding("number", String.class, (Component)this.txtNumber, "text");
/*  892 */     this.dataBinder.registerBinding("name", String.class, (Component)this.txtName, "_multiLangItem");
/*  893 */     this.dataBinder.registerBinding("simpleName", String.class, (Component)this.txtSimpleName, "text");
/*  894 */     this.dataBinder.registerBinding("description", String.class, (Component)this.txtDescription, "_multiLangItem");
/*  895 */     this.dataBinder.registerBinding("oaBillId", String.class, (Component)this.txtoaBillId, "text");
/*  896 */     this.dataBinder.registerBinding("oaBillNumber", String.class, (Component)this.txtoaBillNumber, "text");
/*  897 */     this.dataBinder.registerBinding("amount", BigDecimal.class, (Component)this.txtamount, "value");
/*  898 */     this.dataBinder.registerBinding("inquryAuditOaBillId", String.class, (Component)this.txtinquryAuditOaBillId, "text");
/*  899 */     this.dataBinder.registerBinding("inqiryCloseOaBillId", String.class, (Component)this.txtinqiryCloseOaBillId, "text");
/*  900 */     this.dataBinder.registerBinding("inquiryRejectOaBillId", String.class, (Component)this.txtinquiryRejectOaBillId, "text");
/*  901 */     this.dataBinder.registerBinding("claimOaBillId", String.class, (Component)this.txtclaimOaBillId, "text");
/*  902 */     this.dataBinder.registerBinding("claimOaBillNumber", String.class, (Component)this.txtclaimOaBillNumber, "text");
/*  903 */     this.dataBinder.registerBinding("claimAmount", String.class, (Component)this.txtclaimAmount, "text");
/*  904 */     this.dataBinder.registerBinding("oaInquiryBillId", String.class, (Component)this.txtoaInquiryBillId, "text");
/*  905 */     this.dataBinder.registerBinding("oaInquiryBillBumber", String.class, (Component)this.txtoaInquiryBillBumber, "text");
/*  906 */     this.dataBinder.registerBinding("oaPrepayBillId", String.class, (Component)this.txtoaPrepayBillId, "text");
/*  907 */     this.dataBinder.registerBinding("oaPrepayBillNumber", String.class, (Component)this.txtoaPrepayBillNumber, "text");
/*  908 */     this.dataBinder.registerBinding("supplier", String.class, (Component)this.txtsupplier, "text");
/*  909 */     this.dataBinder.registerBinding("oaFlowType", String.class, (Component)this.txtoaFlowType, "text");
/*  910 */     this.dataBinder.registerBinding("carNumber", String.class, (Component)this.txtcarNumber, "text");
/*  911 */     this.dataBinder.registerBinding("orgNumber", String.class, (Component)this.txtorgNumber, "text");
/*  912 */     this.dataBinder.registerBinding("orgName", String.class, (Component)this.txtorgName, "text");
/*  913 */     this.dataBinder.registerBinding("orgParent", String.class, (Component)this.txtorgParent, "text");
/*  914 */     this.dataBinder.registerBinding("personNumber", String.class, (Component)this.txtpersonNumber, "text");
/*  915 */     this.dataBinder.registerBinding("personName", String.class, (Component)this.txtpersonName, "text");
/*  916 */     this.dataBinder.registerBinding("personOrg", String.class, (Component)this.txtpersonOrg, "text");
/*  917 */     this.dataBinder.registerBinding("parttimeNumber", String.class, (Component)this.txtparttimeNumber, "text");
/*  918 */     this.dataBinder.registerBinding("parttimeOrg", String.class, (Component)this.txtparttimeOrg, "text");
/*  919 */     this.dataBinder.registerBinding("claimPerson", String.class, (Component)this.txtclaimPerson, "text");
/*      */   }
/*      */   
/*      */   private void registerUIState() {
/*  923 */     getActionManager().registerUIState("ADDNEW", (Component)this.txtName, 1);
/*  924 */     getActionManager().registerUIState("ADDNEW", (Component)this.txtDescription, 1);
/*  925 */     getActionManager().registerUIState("ADDNEW", (Component)this.txtNumber, 1);
/*  926 */     getActionManager().registerUIState("ADDNEW", (Component)this.txtSimpleName, 1);
/*  927 */     getActionManager().registerUIState("EDIT", (Component)this.txtName, 1);
/*  928 */     getActionManager().registerUIState("EDIT", (Component)this.txtDescription, 1);
/*  929 */     getActionManager().registerUIState("EDIT", (Component)this.txtNumber, 1);
/*  930 */     getActionManager().registerUIState("EDIT", (Component)this.txtSimpleName, 1);
/*  931 */     getActionManager().registerUIState("VIEW", (Component)this.txtName, 0);
/*  932 */     getActionManager().registerUIState("VIEW", (Component)this.txtDescription, 0);
/*  933 */     getActionManager().registerUIState("VIEW", (Component)this.txtNumber, 0);
/*  934 */     getActionManager().registerUIState("VIEW", (Component)this.txtSimpleName, 0);
/*      */   }
/*      */   public String getUIHandlerClassName() {
/*  937 */     return "com.kingdee.eas.custom.cbudget.app.Test2EditUIHandler";
/*      */   }
/*      */   public IUIActionPostman prepareInit() {
/*  940 */     IUIActionPostman clientHanlder = super.prepareInit();
/*  941 */     if (clientHanlder != null) {
/*  942 */       RequestContext request = new RequestContext();
/*  943 */       request.setClassName(getUIHandlerClassName());
/*  944 */       clientHanlder.setRequestContext((Serializable)request);
/*      */     } 
/*  946 */     return clientHanlder;
/*      */   }
/*      */   
/*      */   public boolean isPrepareInit() {
/*  950 */     return false;
/*      */   }
/*      */   protected void initUIP() {
/*  953 */     super.initUIP();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onShow() throws Exception {
/*  962 */     super.onShow();
/*  963 */     this.chkgetBudget.requestFocusInWindow();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDataObject(IObjectValue dataObject) {
/*  974 */     IObjectValue ov = dataObject;
/*  975 */     super.setDataObject(ov);
/*  976 */     this.editData = (Test2Info)ov;
/*      */   }
/*      */   protected void removeByPK(IObjectPK pk) throws Exception {
/*  979 */     Test2Info test2Info = this.editData;
/*  980 */     super.removeByPK(pk);
/*  981 */     recycleNumberByOrg((IObjectValue)test2Info, "NONE", test2Info.getString("number"));
/*      */   }
/*      */   
/*      */   protected void recycleNumberByOrg(IObjectValue editData, String orgType, String number) {
/*  985 */     if (!StringUtils.isEmpty(number))
/*      */       
/*      */       try {
/*  988 */         String companyID = null;
/*  989 */         ICodingRuleManager iCodingRuleManager = CodingRuleManagerFactory.getRemoteInstance();
/*  990 */         if (!StringUtils.isEmpty(orgType) && !"NONE".equalsIgnoreCase(orgType) && SysContext.getSysContext().getCurrentOrgUnit(OrgType.getEnum(orgType)) != null) {
/*  991 */           companyID = SysContext.getSysContext().getCurrentOrgUnit(OrgType.getEnum(orgType)).getString("id");
/*      */         }
/*  993 */         else if (SysContext.getSysContext().getCurrentOrgUnit() != null) {
/*  994 */           companyID = SysContext.getSysContext().getCurrentOrgUnit().getString("id");
/*      */         } 
/*  996 */         if (!StringUtils.isEmpty(companyID) && iCodingRuleManager.isExist(editData, companyID) && iCodingRuleManager.isUseIntermitNumber(editData, companyID)) {
/*  997 */           iCodingRuleManager.recycleNumber(editData, companyID, number);
/*      */         }
/*      */       }
/* 1000 */       catch (Exception e) {
/*      */         
/* 1002 */         handUIException(e);
/*      */       }  
/*      */   }
/*      */   
/*      */   protected void setAutoNumberByOrg(String orgType) {
/* 1007 */     if (this.editData == null)
/* 1008 */       return;  if (this.editData.getNumber() == null) {
/*      */       try {
/* 1010 */         String companyID = null;
/* 1011 */         if (!StringUtils.isEmpty(orgType) && !"NONE".equalsIgnoreCase(orgType) && SysContext.getSysContext().getCurrentOrgUnit(OrgType.getEnum(orgType)) != null) {
/* 1012 */           companyID = SysContext.getSysContext().getCurrentOrgUnit(OrgType.getEnum(orgType)).getString("id");
/*      */         }
/* 1014 */         else if (SysContext.getSysContext().getCurrentOrgUnit() != null) {
/* 1015 */           companyID = SysContext.getSysContext().getCurrentOrgUnit().getString("id");
/*      */         } 
/* 1017 */         ICodingRuleManager iCodingRuleManager = CodingRuleManagerFactory.getRemoteInstance();
/* 1018 */         if (iCodingRuleManager.isExist((IObjectValue)this.editData, companyID)) {
/* 1019 */           if (iCodingRuleManager.isAddView((IObjectValue)this.editData, companyID)) {
/* 1020 */             this.editData.setNumber(iCodingRuleManager.getNumber((IObjectValue)this.editData, companyID));
/*      */           }
/* 1022 */           this.txtNumber.setEnabled(false);
/*      */         }
/*      */       
/* 1025 */       } catch (Exception e) {
/* 1026 */         handUIException(e);
/* 1027 */         this.oldData = (AbstractObjectValue)this.editData;
/* 1028 */         SysUtil.abort();
/*      */       }
/*      */     
/*      */     }
/* 1032 */     else if (this.editData.getNumber().trim().length() > 0) {
/* 1033 */       this.txtNumber.setText(this.editData.getNumber());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void loadFields() {
/* 1043 */     setAutoNumberByOrg("NONE");
/* 1044 */     this.dataBinder.loadFields();
/*      */   }
/*      */   
/*      */   protected void setOrgF7(KDBizPromptBox f7, OrgType orgType) throws Exception {
/* 1048 */     NewOrgUnitFilterInfoProducer oufip = new NewOrgUnitFilterInfoProducer(orgType);
/* 1049 */     oufip.getModel().setIsCUFilter(true);
/* 1050 */     f7.setFilterInfoProducer((IFilterInfoProducer)oufip);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void storeFields() {
/* 1058 */     this.dataBinder.storeFields();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void registerValidator() {
/* 1065 */     getValidateHelper().setCustomValidator(getValidator());
/* 1066 */     getValidateHelper().registerBindProperty("getBudget", "Save");
/* 1067 */     getValidateHelper().registerBindProperty("inquiryAdd", "Save");
/* 1068 */     getValidateHelper().registerBindProperty("inquryAudit", "Save");
/* 1069 */     getValidateHelper().registerBindProperty("inquiryClose", "Save");
/* 1070 */     getValidateHelper().registerBindProperty("inquiryReject", "Save");
/* 1071 */     getValidateHelper().registerBindProperty("claimAdd", "Save");
/* 1072 */     getValidateHelper().registerBindProperty("isPrepay", "Save");
/* 1073 */     getValidateHelper().registerBindProperty("adminOrg", "Save");
/* 1074 */     getValidateHelper().registerBindProperty("person", "Save");
/* 1075 */     getValidateHelper().registerBindProperty("parttime", "Save");
/* 1076 */     getValidateHelper().registerBindProperty("number", "Save");
/* 1077 */     getValidateHelper().registerBindProperty("name", "Save");
/* 1078 */     getValidateHelper().registerBindProperty("simpleName", "Save");
/* 1079 */     getValidateHelper().registerBindProperty("description", "Save");
/* 1080 */     getValidateHelper().registerBindProperty("oaBillId", "Save");
/* 1081 */     getValidateHelper().registerBindProperty("oaBillNumber", "Save");
/* 1082 */     getValidateHelper().registerBindProperty("amount", "Save");
/* 1083 */     getValidateHelper().registerBindProperty("inquryAuditOaBillId", "Save");
/* 1084 */     getValidateHelper().registerBindProperty("inqiryCloseOaBillId", "Save");
/* 1085 */     getValidateHelper().registerBindProperty("inquiryRejectOaBillId", "Save");
/* 1086 */     getValidateHelper().registerBindProperty("claimOaBillId", "Save");
/* 1087 */     getValidateHelper().registerBindProperty("claimOaBillNumber", "Save");
/* 1088 */     getValidateHelper().registerBindProperty("claimAmount", "Save");
/* 1089 */     getValidateHelper().registerBindProperty("oaInquiryBillId", "Save");
/* 1090 */     getValidateHelper().registerBindProperty("oaInquiryBillBumber", "Save");
/* 1091 */     getValidateHelper().registerBindProperty("oaPrepayBillId", "Save");
/* 1092 */     getValidateHelper().registerBindProperty("oaPrepayBillNumber", "Save");
/* 1093 */     getValidateHelper().registerBindProperty("supplier", "Save");
/* 1094 */     getValidateHelper().registerBindProperty("oaFlowType", "Save");
/* 1095 */     getValidateHelper().registerBindProperty("carNumber", "Save");
/* 1096 */     getValidateHelper().registerBindProperty("orgNumber", "Save");
/* 1097 */     getValidateHelper().registerBindProperty("orgName", "Save");
/* 1098 */     getValidateHelper().registerBindProperty("orgParent", "Save");
/* 1099 */     getValidateHelper().registerBindProperty("personNumber", "Save");
/* 1100 */     getValidateHelper().registerBindProperty("personName", "Save");
/* 1101 */     getValidateHelper().registerBindProperty("personOrg", "Save");
/* 1102 */     getValidateHelper().registerBindProperty("parttimeNumber", "Save");
/* 1103 */     getValidateHelper().registerBindProperty("parttimeOrg", "Save");
/* 1104 */     getValidateHelper().registerBindProperty("claimPerson", "Save");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOprtState(String oprtType) {
/* 1114 */     super.setOprtState(oprtType);
/* 1115 */     if ("ADDNEW".equals(this.oprtState)) {
/* 1116 */       this.txtName.setEnabled(true);
/* 1117 */       this.txtDescription.setEnabled(true);
/* 1118 */       this.txtNumber.setEnabled(true);
/* 1119 */       this.txtSimpleName.setEnabled(true);
/* 1120 */     } else if ("EDIT".equals(this.oprtState)) {
/* 1121 */       this.txtName.setEnabled(true);
/* 1122 */       this.txtDescription.setEnabled(true);
/* 1123 */       this.txtNumber.setEnabled(true);
/* 1124 */       this.txtSimpleName.setEnabled(true);
/* 1125 */     } else if ("VIEW".equals(this.oprtState)) {
/* 1126 */       this.txtName.setEnabled(false);
/* 1127 */       this.txtDescription.setEnabled(false);
/* 1128 */       this.txtNumber.setEnabled(false);
/* 1129 */       this.txtSimpleName.setEnabled(false);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SelectorItemCollection getSelectors() {
/* 1138 */     SelectorItemCollection sic = new SelectorItemCollection();
/* 1139 */     String selectorAll = System.getProperty("selector.all");
/* 1140 */     if (StringUtils.isEmpty(selectorAll)) {
/* 1141 */       selectorAll = "true";
/*      */     }
/* 1143 */     sic.add(new SelectorItemInfo("getBudget"));
/* 1144 */     sic.add(new SelectorItemInfo("inquiryAdd"));
/* 1145 */     sic.add(new SelectorItemInfo("inquryAudit"));
/* 1146 */     sic.add(new SelectorItemInfo("inquiryClose"));
/* 1147 */     sic.add(new SelectorItemInfo("inquiryReject"));
/* 1148 */     sic.add(new SelectorItemInfo("claimAdd"));
/* 1149 */     sic.add(new SelectorItemInfo("isPrepay"));
/* 1150 */     sic.add(new SelectorItemInfo("adminOrg"));
/* 1151 */     sic.add(new SelectorItemInfo("person"));
/* 1152 */     sic.add(new SelectorItemInfo("parttime"));
/* 1153 */     sic.add(new SelectorItemInfo("number"));
/* 1154 */     sic.add(new SelectorItemInfo("name"));
/* 1155 */     sic.add(new SelectorItemInfo("simpleName"));
/* 1156 */     sic.add(new SelectorItemInfo("description"));
/* 1157 */     sic.add(new SelectorItemInfo("oaBillId"));
/* 1158 */     sic.add(new SelectorItemInfo("oaBillNumber"));
/* 1159 */     sic.add(new SelectorItemInfo("amount"));
/* 1160 */     sic.add(new SelectorItemInfo("inquryAuditOaBillId"));
/* 1161 */     sic.add(new SelectorItemInfo("inqiryCloseOaBillId"));
/* 1162 */     sic.add(new SelectorItemInfo("inquiryRejectOaBillId"));
/* 1163 */     sic.add(new SelectorItemInfo("claimOaBillId"));
/* 1164 */     sic.add(new SelectorItemInfo("claimOaBillNumber"));
/* 1165 */     sic.add(new SelectorItemInfo("claimAmount"));
/* 1166 */     sic.add(new SelectorItemInfo("oaInquiryBillId"));
/* 1167 */     sic.add(new SelectorItemInfo("oaInquiryBillBumber"));
/* 1168 */     sic.add(new SelectorItemInfo("oaPrepayBillId"));
/* 1169 */     sic.add(new SelectorItemInfo("oaPrepayBillNumber"));
/* 1170 */     sic.add(new SelectorItemInfo("supplier"));
/* 1171 */     sic.add(new SelectorItemInfo("oaFlowType"));
/* 1172 */     sic.add(new SelectorItemInfo("carNumber"));
/* 1173 */     sic.add(new SelectorItemInfo("orgNumber"));
/* 1174 */     sic.add(new SelectorItemInfo("orgName"));
/* 1175 */     sic.add(new SelectorItemInfo("orgParent"));
/* 1176 */     sic.add(new SelectorItemInfo("personNumber"));
/* 1177 */     sic.add(new SelectorItemInfo("personName"));
/* 1178 */     sic.add(new SelectorItemInfo("personOrg"));
/* 1179 */     sic.add(new SelectorItemInfo("parttimeNumber"));
/* 1180 */     sic.add(new SelectorItemInfo("parttimeOrg"));
/* 1181 */     sic.add(new SelectorItemInfo("claimPerson"));
/* 1182 */     return sic;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public IMetaDataPK getMetaDataPK() {
/* 1190 */     return (IMetaDataPK)new MetaDataPK("com.kingdee.eas.custom.cbudget.client", "Test2EditUI");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getEditUIName() {
/* 1198 */     return Test2EditUI.class.getName();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ICoreBase getBizInterface() throws Exception {
/* 1206 */     return (ICoreBase)Test2Factory.getRemoteInstance();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected IObjectValue createNewData() {
/* 1214 */     Test2Info objectValue = new Test2Info();
/* 1215 */     objectValue.setCreator((UserInfo)SysContext.getSysContext().getCurrentUser());
/* 1216 */     return (IObjectValue)objectValue;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected KDTable getDetailTable() {
/* 1225 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void applyDefaultValue(IObjectValue vo) {}
/*      */ 
/*      */   
/*      */   protected void setFieldsNull(AbstractObjectValue arg0) {
/* 1233 */     super.setFieldsNull(arg0);
/* 1234 */     arg0.put("number", null);
/*      */   }
/*      */ }


/* Location:              C:\Users\Administrator\Desktop\xuzhijie\20241119\guoyao-lib20190409.jar!\com\kingdee\eas\custom\cbudget\client\AbstractTest2EditUI.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */