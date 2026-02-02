/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.lpr.client;

import org.apache.log4j.*;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.border.*;
import javax.swing.BorderFactory;
import javax.swing.event.*;
import javax.swing.KeyStroke;

import com.kingdee.bos.ctrl.swing.*;
import com.kingdee.bos.ctrl.kdf.table.*;
import com.kingdee.bos.ctrl.kdf.data.event.*;
import com.kingdee.bos.dao.*;
import com.kingdee.bos.dao.query.*;
import com.kingdee.bos.metadata.*;
import com.kingdee.bos.metadata.entity.*;
import com.kingdee.bos.ui.face.*;
import com.kingdee.bos.ui.util.ResourceBundleHelper;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.enums.EnumUtils;
import com.kingdee.bos.ui.face.UIRuleUtil;
import com.kingdee.bos.ctrl.swing.event.*;
import com.kingdee.bos.ctrl.kdf.table.event.*;
import com.kingdee.bos.ctrl.extendcontrols.*;
import com.kingdee.bos.ctrl.kdf.util.render.*;
import com.kingdee.bos.ui.face.IItemAction;
import com.kingdee.eas.framework.batchHandler.RequestContext;
import com.kingdee.bos.ui.util.IUIActionPostman;
import com.kingdee.bos.appframework.client.servicebinding.ActionProxyFactory;
import com.kingdee.bos.appframework.uistatemanage.ActionStateConst;
import com.kingdee.bos.appframework.validator.ValidateHelper;
import com.kingdee.bos.appframework.uip.UINavigator;


/**
 * output class name
 */
public abstract class AbstractImplementationLPREditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractImplementationLPREditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contflowUnid;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrentBatch;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustRent;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustStatus;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustStartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustEndDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustWrongMsg;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustBill;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contmessageReceiptStartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contmessageReceiptEndDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtflowUnid;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcurrentBatch;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtadjustRent;
    protected com.kingdee.bos.ctrl.swing.KDComboBox adjustStatus;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkadjustStartDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkadjustEndDate;
    protected com.kingdee.bos.ctrl.swing.KDTextArea kDTextArea1;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtadjustBill;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkmessageReceiptStartDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkmessageReceiptEndDate;
    protected com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractImplementationLPREditUI() throws Exception
    {
        super();
        this.defaultObjectName = "editData";
        jbInit();
        
        initUIP();
    }

    /**
     * output jbInit method
     */
    private void jbInit() throws Exception
    {
        this.resHelper = new ResourceBundleHelper(AbstractImplementationLPREditUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        //actionSubmit
        String _tempStr = null;
        actionSubmit.setEnabled(true);
        actionSubmit.setDaemonRun(false);

        actionSubmit.putValue(ItemAction.ACCELERATOR_KEY, KeyStroke.getKeyStroke("ctrl S"));
        _tempStr = resHelper.getString("ActionSubmit.SHORT_DESCRIPTION");
        actionSubmit.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
        _tempStr = resHelper.getString("ActionSubmit.LONG_DESCRIPTION");
        actionSubmit.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
        _tempStr = resHelper.getString("ActionSubmit.NAME");
        actionSubmit.putValue(ItemAction.NAME, _tempStr);
        this.actionSubmit.setBindWorkFlow(true);
         this.actionSubmit.addService(new com.kingdee.eas.framework.client.service.PermissionService());
         this.actionSubmit.addService(new com.kingdee.eas.framework.client.service.NetFunctionService());
         this.actionSubmit.addService(new com.kingdee.eas.framework.client.service.UserMonitorService());
        //actionPrint
        actionPrint.setEnabled(true);
        actionPrint.setDaemonRun(false);

        actionPrint.putValue(ItemAction.ACCELERATOR_KEY, KeyStroke.getKeyStroke("ctrl P"));
        _tempStr = resHelper.getString("ActionPrint.SHORT_DESCRIPTION");
        actionPrint.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
        _tempStr = resHelper.getString("ActionPrint.LONG_DESCRIPTION");
        actionPrint.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
        _tempStr = resHelper.getString("ActionPrint.NAME");
        actionPrint.putValue(ItemAction.NAME, _tempStr);
         this.actionPrint.addService(new com.kingdee.eas.framework.client.service.PermissionService());
         this.actionPrint.addService(new com.kingdee.eas.framework.client.service.NetFunctionService());
         this.actionPrint.addService(new com.kingdee.eas.framework.client.service.UserMonitorService());
        //actionPrintPreview
        actionPrintPreview.setEnabled(true);
        actionPrintPreview.setDaemonRun(false);

        actionPrintPreview.putValue(ItemAction.ACCELERATOR_KEY, KeyStroke.getKeyStroke("shift ctrl P"));
        _tempStr = resHelper.getString("ActionPrintPreview.SHORT_DESCRIPTION");
        actionPrintPreview.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
        _tempStr = resHelper.getString("ActionPrintPreview.LONG_DESCRIPTION");
        actionPrintPreview.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
        _tempStr = resHelper.getString("ActionPrintPreview.NAME");
        actionPrintPreview.putValue(ItemAction.NAME, _tempStr);
         this.actionPrintPreview.addService(new com.kingdee.eas.framework.client.service.PermissionService());
         this.actionPrintPreview.addService(new com.kingdee.eas.framework.client.service.NetFunctionService());
         this.actionPrintPreview.addService(new com.kingdee.eas.framework.client.service.UserMonitorService());
        this.contflowUnid = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcurrentBatch = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustRent = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustStatus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustStartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustEndDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustWrongMsg = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustBill = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contmessageReceiptStartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contmessageReceiptEndDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtflowUnid = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtcontractNumber = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtcurrentBatch = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtadjustRent = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.adjustStatus = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.pkadjustStartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkadjustEndDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.kDTextArea1 = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.prmtadjustBill = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkmessageReceiptStartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkmessageReceiptEndDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.contflowUnid.setName("contflowUnid");
        this.contcontractNumber.setName("contcontractNumber");
        this.contcurrentBatch.setName("contcurrentBatch");
        this.contadjustRent.setName("contadjustRent");
        this.contadjustStatus.setName("contadjustStatus");
        this.contadjustStartDate.setName("contadjustStartDate");
        this.contadjustEndDate.setName("contadjustEndDate");
        this.contadjustWrongMsg.setName("contadjustWrongMsg");
        this.contadjustBill.setName("contadjustBill");
        this.contmessageReceiptStartDate.setName("contmessageReceiptStartDate");
        this.contmessageReceiptEndDate.setName("contmessageReceiptEndDate");
        this.txtflowUnid.setName("txtflowUnid");
        this.prmtcontractNumber.setName("prmtcontractNumber");
        this.txtcurrentBatch.setName("txtcurrentBatch");
        this.txtadjustRent.setName("txtadjustRent");
        this.adjustStatus.setName("adjustStatus");
        this.pkadjustStartDate.setName("pkadjustStartDate");
        this.pkadjustEndDate.setName("pkadjustEndDate");
        this.kDTextArea1.setName("kDTextArea1");
        this.prmtadjustBill.setName("prmtadjustBill");
        this.pkmessageReceiptStartDate.setName("pkmessageReceiptStartDate");
        this.pkmessageReceiptEndDate.setName("pkmessageReceiptEndDate");
        // CoreUI		
        this.btnTraceUp.setVisible(false);		
        this.btnTraceDown.setVisible(false);		
        this.btnCreateTo.setVisible(true);		
        this.btnAddLine.setVisible(false);		
        this.btnCopyLine.setVisible(false);		
        this.btnInsertLine.setVisible(false);		
        this.btnRemoveLine.setVisible(false);		
        this.btnAuditResult.setVisible(false);		
        this.separator1.setVisible(false);		
        this.menuItemCreateTo.setVisible(true);		
        this.separator3.setVisible(false);		
        this.menuItemTraceUp.setVisible(false);		
        this.menuItemTraceDown.setVisible(false);		
        this.menuTable1.setVisible(false);		
        this.menuItemAddLine.setVisible(false);		
        this.menuItemCopyLine.setVisible(false);		
        this.menuItemInsertLine.setVisible(false);		
        this.menuItemRemoveLine.setVisible(false);		
        this.menuItemViewSubmitProccess.setVisible(false);		
        this.menuItemViewDoProccess.setVisible(false);		
        this.menuItemAuditResult.setVisible(false);
        // contflowUnid		
        this.contflowUnid.setBoundLabelText(resHelper.getString("contflowUnid.boundLabelText"));		
        this.contflowUnid.setBoundLabelLength(100);		
        this.contflowUnid.setBoundLabelUnderline(true);		
        this.contflowUnid.setVisible(true);
        // contcontractNumber		
        this.contcontractNumber.setBoundLabelText(resHelper.getString("contcontractNumber.boundLabelText"));		
        this.contcontractNumber.setBoundLabelLength(100);		
        this.contcontractNumber.setBoundLabelUnderline(true);		
        this.contcontractNumber.setVisible(true);
        // contcurrentBatch		
        this.contcurrentBatch.setBoundLabelText(resHelper.getString("contcurrentBatch.boundLabelText"));		
        this.contcurrentBatch.setBoundLabelLength(100);		
        this.contcurrentBatch.setBoundLabelUnderline(true);		
        this.contcurrentBatch.setVisible(true);
        // contadjustRent		
        this.contadjustRent.setBoundLabelText(resHelper.getString("contadjustRent.boundLabelText"));		
        this.contadjustRent.setBoundLabelLength(100);		
        this.contadjustRent.setBoundLabelUnderline(true);		
        this.contadjustRent.setVisible(true);
        // contadjustStatus		
        this.contadjustStatus.setBoundLabelText(resHelper.getString("contadjustStatus.boundLabelText"));		
        this.contadjustStatus.setBoundLabelLength(100);		
        this.contadjustStatus.setBoundLabelUnderline(true);		
        this.contadjustStatus.setVisible(true);
        // contadjustStartDate		
        this.contadjustStartDate.setBoundLabelText(resHelper.getString("contadjustStartDate.boundLabelText"));		
        this.contadjustStartDate.setBoundLabelLength(100);		
        this.contadjustStartDate.setBoundLabelUnderline(true);		
        this.contadjustStartDate.setVisible(true);
        // contadjustEndDate		
        this.contadjustEndDate.setBoundLabelText(resHelper.getString("contadjustEndDate.boundLabelText"));		
        this.contadjustEndDate.setBoundLabelLength(100);		
        this.contadjustEndDate.setBoundLabelUnderline(true);		
        this.contadjustEndDate.setVisible(true);
        // contadjustWrongMsg		
        this.contadjustWrongMsg.setBoundLabelText(resHelper.getString("contadjustWrongMsg.boundLabelText"));		
        this.contadjustWrongMsg.setBoundLabelLength(100);		
        this.contadjustWrongMsg.setBoundLabelUnderline(true);		
        this.contadjustWrongMsg.setVisible(true);
        // contadjustBill		
        this.contadjustBill.setBoundLabelText(resHelper.getString("contadjustBill.boundLabelText"));		
        this.contadjustBill.setBoundLabelLength(100);		
        this.contadjustBill.setBoundLabelUnderline(true);		
        this.contadjustBill.setVisible(true);
        // contmessageReceiptStartDate		
        this.contmessageReceiptStartDate.setBoundLabelText(resHelper.getString("contmessageReceiptStartDate.boundLabelText"));		
        this.contmessageReceiptStartDate.setBoundLabelLength(100);		
        this.contmessageReceiptStartDate.setBoundLabelUnderline(true);		
        this.contmessageReceiptStartDate.setVisible(true);
        // contmessageReceiptEndDate		
        this.contmessageReceiptEndDate.setBoundLabelText(resHelper.getString("contmessageReceiptEndDate.boundLabelText"));		
        this.contmessageReceiptEndDate.setBoundLabelLength(100);		
        this.contmessageReceiptEndDate.setBoundLabelUnderline(true);		
        this.contmessageReceiptEndDate.setVisible(true);
        // txtflowUnid		
        this.txtflowUnid.setVisible(true);		
        this.txtflowUnid.setHorizontalAlignment(2);		
        this.txtflowUnid.setMaxLength(255);		
        this.txtflowUnid.setRequired(false);
        // prmtcontractNumber		
        this.prmtcontractNumber.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtcontractNumber.setVisible(true);		
        this.prmtcontractNumber.setEditable(true);		
        this.prmtcontractNumber.setDisplayFormat("$number$");		
        this.prmtcontractNumber.setEditFormat("$number$");		
        this.prmtcontractNumber.setCommitFormat("$number$");		
        this.prmtcontractNumber.setRequired(false);
        // txtcurrentBatch		
        this.txtcurrentBatch.setVisible(true);		
        this.txtcurrentBatch.setHorizontalAlignment(2);		
        this.txtcurrentBatch.setDataType(0);		
        this.txtcurrentBatch.setSupportedEmpty(true);		
        this.txtcurrentBatch.setRequired(false);
        // txtadjustRent		
        this.txtadjustRent.setVisible(true);		
        this.txtadjustRent.setHorizontalAlignment(2);		
        this.txtadjustRent.setDataType(1);		
        this.txtadjustRent.setSupportedEmpty(true);		
        this.txtadjustRent.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtadjustRent.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtadjustRent.setPrecision(2);		
        this.txtadjustRent.setRequired(false);
        // adjustStatus		
        this.adjustStatus.setVisible(true);		
        this.adjustStatus.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus").toArray());		
        this.adjustStatus.setRequired(false);
        // pkadjustStartDate		
        this.pkadjustStartDate.setVisible(true);		
        this.pkadjustStartDate.setRequired(false);
        // pkadjustEndDate		
        this.pkadjustEndDate.setVisible(true);		
        this.pkadjustEndDate.setRequired(false);
        // kDTextArea1
        // prmtadjustBill		
        this.prmtadjustBill.setQueryInfo("com.kingdee.eas.custom.businessbills.app.AdjustInterestMatterQuery");		
        this.prmtadjustBill.setVisible(true);		
        this.prmtadjustBill.setEditable(true);		
        this.prmtadjustBill.setDisplayFormat("$number$");		
        this.prmtadjustBill.setEditFormat("$number$");		
        this.prmtadjustBill.setCommitFormat("$number$");		
        this.prmtadjustBill.setRequired(false);
        // pkmessageReceiptStartDate		
        this.pkmessageReceiptStartDate.setVisible(true);		
        this.pkmessageReceiptStartDate.setRequired(false);
        // pkmessageReceiptEndDate		
        this.pkmessageReceiptEndDate.setVisible(true);		
        this.pkmessageReceiptEndDate.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtflowUnid,prmtcontractNumber,txtcurrentBatch,txtadjustRent,adjustStatus,pkadjustStartDate,pkadjustEndDate,pkmessageReceiptStartDate,prmtadjustBill,pkmessageReceiptEndDate}));
        this.setFocusCycleRoot(true);
		//Register control's property binding
		registerBindings();
		registerUIState();


    }

	public com.kingdee.bos.ctrl.swing.KDToolBar[] getUIMultiToolBar(){
		java.util.List list = new java.util.ArrayList();
		com.kingdee.bos.ctrl.swing.KDToolBar[] bars = super.getUIMultiToolBar();
		if (bars != null) {
			list.addAll(java.util.Arrays.asList(bars));
		}
		return (com.kingdee.bos.ctrl.swing.KDToolBar[])list.toArray(new com.kingdee.bos.ctrl.swing.KDToolBar[list.size()]);
	}




    /**
     * output initUIContentLayout method
     */
    public void initUIContentLayout()
    {
        this.setBounds(new Rectangle(0, 0, 645, 337));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 645, 337));
        contflowUnid.setBounds(new Rectangle(15, 13, 270, 19));
        this.add(contflowUnid, new KDLayout.Constraints(15, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontractNumber.setBounds(new Rectangle(352, 42, 270, 19));
        this.add(contcontractNumber, new KDLayout.Constraints(352, 42, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcurrentBatch.setBounds(new Rectangle(352, 13, 270, 19));
        this.add(contcurrentBatch, new KDLayout.Constraints(352, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contadjustRent.setBounds(new Rectangle(15, 71, 270, 19));
        this.add(contadjustRent, new KDLayout.Constraints(15, 71, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustStatus.setBounds(new Rectangle(15, 42, 270, 19));
        this.add(contadjustStatus, new KDLayout.Constraints(15, 42, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustStartDate.setBounds(new Rectangle(15, 135, 270, 19));
        this.add(contadjustStartDate, new KDLayout.Constraints(15, 135, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustEndDate.setBounds(new Rectangle(352, 135, 270, 19));
        this.add(contadjustEndDate, new KDLayout.Constraints(352, 135, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustWrongMsg.setBounds(new Rectangle(15, 170, 607, 149));
        this.add(contadjustWrongMsg, new KDLayout.Constraints(15, 170, 607, 149, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustBill.setBounds(new Rectangle(352, 71, 270, 19));
        this.add(contadjustBill, new KDLayout.Constraints(352, 71, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contmessageReceiptStartDate.setBounds(new Rectangle(15, 102, 270, 19));
        this.add(contmessageReceiptStartDate, new KDLayout.Constraints(15, 102, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contmessageReceiptEndDate.setBounds(new Rectangle(352, 102, 270, 19));
        this.add(contmessageReceiptEndDate, new KDLayout.Constraints(352, 102, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //contflowUnid
        contflowUnid.setBoundEditor(txtflowUnid);
        //contcontractNumber
        contcontractNumber.setBoundEditor(prmtcontractNumber);
        //contcurrentBatch
        contcurrentBatch.setBoundEditor(txtcurrentBatch);
        //contadjustRent
        contadjustRent.setBoundEditor(txtadjustRent);
        //contadjustStatus
        contadjustStatus.setBoundEditor(adjustStatus);
        //contadjustStartDate
        contadjustStartDate.setBoundEditor(pkadjustStartDate);
        //contadjustEndDate
        contadjustEndDate.setBoundEditor(pkadjustEndDate);
        //contadjustWrongMsg
        contadjustWrongMsg.setBoundEditor(kDTextArea1);
        //contadjustBill
        contadjustBill.setBoundEditor(prmtadjustBill);
        //contmessageReceiptStartDate
        contmessageReceiptStartDate.setBoundEditor(pkmessageReceiptStartDate);
        //contmessageReceiptEndDate
        contmessageReceiptEndDate.setBoundEditor(pkmessageReceiptEndDate);

    }


    /**
     * output initUIMenuBarLayout method
     */
    public void initUIMenuBarLayout()
    {
        this.menuBar.add(menuFile);
        this.menuBar.add(menuEdit);
        this.menuBar.add(MenuService);
        this.menuBar.add(menuView);
        this.menuBar.add(menuBiz);
        this.menuBar.add(menuTable1);
        this.menuBar.add(menuTool);
        this.menuBar.add(menuWorkflow);
        this.menuBar.add(menuHelp);
        //menuFile
        menuFile.add(menuItemAddNew);
        menuFile.add(kDSeparator1);
        menuFile.add(menuItemCloudFeed);
        menuFile.add(menuItemSave);
        menuFile.add(menuItemCloudScreen);
        menuFile.add(menuItemSubmit);
        menuFile.add(menuItemCloudShare);
        menuFile.add(menuSubmitOption);
        menuFile.add(kdSeparatorFWFile1);
        menuFile.add(rMenuItemSubmit);
        menuFile.add(rMenuItemSubmitAndAddNew);
        menuFile.add(rMenuItemSubmitAndPrint);
        menuFile.add(separatorFile1);
        menuFile.add(MenuItemAttachment);
        menuFile.add(kDSeparator2);
        menuFile.add(menuItemPageSetup);
        menuFile.add(menuItemPrint);
        menuFile.add(menuItemPrintPreview);
        menuFile.add(kDSeparator6);
        menuFile.add(menuItemSendMail);
        menuFile.add(kDSeparator3);
        menuFile.add(menuItemExitCurrent);
        //menuSubmitOption
        menuSubmitOption.add(chkMenuItemSubmitAndAddNew);
        menuSubmitOption.add(chkMenuItemSubmitAndPrint);
        //menuEdit
        menuEdit.add(menuItemCopy);
        menuEdit.add(menuItemEdit);
        menuEdit.add(menuItemRemove);
        menuEdit.add(kDSeparator4);
        menuEdit.add(menuItemReset);
        menuEdit.add(separator1);
        menuEdit.add(menuItemCreateFrom);
        menuEdit.add(menuItemCreateTo);
        menuEdit.add(menuItemCopyFrom);
        menuEdit.add(separatorEdit1);
        menuEdit.add(menuItemEnterToNextRow);
        menuEdit.add(separator2);
        //MenuService
        MenuService.add(MenuItemKnowStore);
        MenuService.add(MenuItemAnwser);
        MenuService.add(SepratorService);
        MenuService.add(MenuItemRemoteAssist);
        //menuView
        menuView.add(menuItemFirst);
        menuView.add(menuItemPre);
        menuView.add(menuItemNext);
        menuView.add(menuItemLast);
        menuView.add(separator3);
        menuView.add(menuItemTraceUp);
        menuView.add(menuItemTraceDown);
        menuView.add(kDSeparator7);
        menuView.add(menuItemLocate);
        //menuBiz
        menuBiz.add(menuItemCancelCancel);
        menuBiz.add(menuItemCancel);
        menuBiz.add(MenuItemVoucher);
        menuBiz.add(menuItemDelVoucher);
        //menuTable1
        menuTable1.add(menuItemAddLine);
        menuTable1.add(menuItemCopyLine);
        menuTable1.add(menuItemInsertLine);
        menuTable1.add(menuItemRemoveLine);
        //menuTool
        menuTool.add(menuItemSendMessage);
        menuTool.add(menuItemMsgFormat);
        menuTool.add(menuItemCalculator);
        menuTool.add(menuItemToolBarCustom);
        //menuWorkflow
        menuWorkflow.add(menuItemStartWorkFlow);
        menuWorkflow.add(separatorWF1);
        menuWorkflow.add(menuItemViewSubmitProccess);
        menuWorkflow.add(menuItemViewDoProccess);
        menuWorkflow.add(MenuItemWFG);
        menuWorkflow.add(menuItemWorkFlowList);
        menuWorkflow.add(separatorWF2);
        menuWorkflow.add(menuItemMultiapprove);
        menuWorkflow.add(menuItemNextPerson);
        menuWorkflow.add(menuItemAuditResult);
        menuWorkflow.add(kDSeparator5);
        menuWorkflow.add(kDMenuItemSendMessage);
        //menuHelp
        menuHelp.add(menuItemHelp);
        menuHelp.add(kDSeparator12);
        menuHelp.add(menuItemRegPro);
        menuHelp.add(menuItemPersonalSite);
        menuHelp.add(helpseparatorDiv);
        menuHelp.add(menuitemProductval);
        menuHelp.add(kDSeparatorProduct);
        menuHelp.add(menuItemAbout);

    }

    /**
     * output initUIToolBarLayout method
     */
    public void initUIToolBarLayout()
    {
        this.toolBar.add(btnAddNew);
        this.toolBar.add(btnCloud);
        this.toolBar.add(btnEdit);
        this.toolBar.add(btnXunTong);
        this.toolBar.add(btnSave);
        this.toolBar.add(kDSeparatorCloud);
        this.toolBar.add(btnReset);
        this.toolBar.add(btnSubmit);
        this.toolBar.add(btnCopy);
        this.toolBar.add(btnRemove);
        this.toolBar.add(btnCancelCancel);
        this.toolBar.add(btnCancel);
        this.toolBar.add(btnAttachment);
        this.toolBar.add(separatorFW1);
        this.toolBar.add(btnPageSetup);
        this.toolBar.add(btnPrint);
        this.toolBar.add(btnPrintPreview);
        this.toolBar.add(separatorFW2);
        this.toolBar.add(btnFirst);
        this.toolBar.add(btnPre);
        this.toolBar.add(btnNext);
        this.toolBar.add(btnLast);
        this.toolBar.add(separatorFW3);
        this.toolBar.add(btnTraceUp);
        this.toolBar.add(btnTraceDown);
        this.toolBar.add(btnWorkFlowG);
        this.toolBar.add(btnSignature);
        this.toolBar.add(btnViewSignature);
        this.toolBar.add(separatorFW4);
        this.toolBar.add(btnNumberSign);
        this.toolBar.add(separatorFW7);
        this.toolBar.add(btnCreateFrom);
        this.toolBar.add(btnCopyFrom);
        this.toolBar.add(btnCreateTo);
        this.toolBar.add(separatorFW5);
        this.toolBar.add(separatorFW8);
        this.toolBar.add(btnAddLine);
        this.toolBar.add(btnCopyLine);
        this.toolBar.add(btnInsertLine);
        this.toolBar.add(btnRemoveLine);
        this.toolBar.add(separatorFW6);
        this.toolBar.add(separatorFW9);
        this.toolBar.add(btnVoucher);
        this.toolBar.add(btnDelVoucher);
        this.toolBar.add(btnAuditResult);
        this.toolBar.add(btnMultiapprove);
        this.toolBar.add(btnWFViewdoProccess);
        this.toolBar.add(btnWFViewSubmitProccess);
        this.toolBar.add(btnNextPerson);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("flowUnid", String.class, this.txtflowUnid, "text");
		dataBinder.registerBinding("contractNumber", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontractNumber, "data");
		dataBinder.registerBinding("currentBatch", int.class, this.txtcurrentBatch, "value");
		dataBinder.registerBinding("adjustRent", java.math.BigDecimal.class, this.txtadjustRent, "value");
		dataBinder.registerBinding("adjustStatus", com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus.class, this.adjustStatus, "selectedItem");
		dataBinder.registerBinding("adjustStartDate", java.util.Date.class, this.pkadjustStartDate, "value");
		dataBinder.registerBinding("adjustEndDate", java.util.Date.class, this.pkadjustEndDate, "value");
		dataBinder.registerBinding("adjustBill", com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo.class, this.prmtadjustBill, "data");
		dataBinder.registerBinding("messageReceiptStartDate", java.util.Date.class, this.pkmessageReceiptStartDate, "value");
		dataBinder.registerBinding("messageReceiptEndDate", java.util.Date.class, this.pkmessageReceiptEndDate, "value");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.lpr.app.ImplementationLPREditUIHandler";
	}
	public IUIActionPostman prepareInit() {
		IUIActionPostman clientHanlder = super.prepareInit();
		if (clientHanlder != null) {
			RequestContext request = new RequestContext();
    		request.setClassName(getUIHandlerClassName());
			clientHanlder.setRequestContext(request);
		}
		return clientHanlder;
    }
	
	public boolean isPrepareInit() {
    	return false;
    }
    protected void initUIP() {
        super.initUIP();
    }


    /**
     * output onShow method
     */
    public void onShow() throws Exception
    {
        super.onShow();
        this.txtflowUnid.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo)ov;
    }

    /**
     * output loadFields method
     */
    public void loadFields()
    {
        dataBinder.loadFields();
    }
		protected void setOrgF7(KDBizPromptBox f7,com.kingdee.eas.basedata.org.OrgType orgType) throws Exception
		{
			com.kingdee.eas.basedata.org.client.f7.NewOrgUnitFilterInfoProducer oufip = new com.kingdee.eas.basedata.org.client.f7.NewOrgUnitFilterInfoProducer(orgType);
			oufip.getModel().setIsCUFilter(true);
			f7.setFilterInfoProducer(oufip);
		}

    /**
     * output storeFields method
     */
    public void storeFields()
    {
		dataBinder.storeFields();
    }

	/**
	 * ????????§µ??
	 */
	protected void registerValidator() {
    	getValidateHelper().setCustomValidator( getValidator() );
		getValidateHelper().registerBindProperty("flowUnid", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currentBatch", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustStatus", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustStartDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustEndDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustBill", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("messageReceiptStartDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("messageReceiptEndDate", ValidateHelper.ON_SAVE);    		
	}



    /**
     * output setOprtState method
     */
    public void setOprtState(String oprtType)
    {
        super.setOprtState(oprtType);
        if (STATUS_ADDNEW.equals(this.oprtState)) {
        } else if (STATUS_EDIT.equals(this.oprtState)) {
        } else if (STATUS_VIEW.equals(this.oprtState)) {
        } else if (STATUS_FINDVIEW.equals(this.oprtState)) {
        }
    }

    /**
     * output getSelectors method
     */
    public SelectorItemCollection getSelectors()
    {
        SelectorItemCollection sic = new SelectorItemCollection();
		String selectorAll = System.getProperty("selector.all");
		if(StringUtils.isEmpty(selectorAll)){
			selectorAll = "true";
		}
        sic.add(new SelectorItemInfo("flowUnid"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("contractNumber.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("contractNumber.id"));
        	sic.add(new SelectorItemInfo("contractNumber.number"));
        	sic.add(new SelectorItemInfo("contractNumber.name"));
		}
        sic.add(new SelectorItemInfo("currentBatch"));
        sic.add(new SelectorItemInfo("adjustRent"));
        sic.add(new SelectorItemInfo("adjustStatus"));
        sic.add(new SelectorItemInfo("adjustStartDate"));
        sic.add(new SelectorItemInfo("adjustEndDate"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("adjustBill.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("adjustBill.id"));
        	sic.add(new SelectorItemInfo("adjustBill.number"));
		}
        sic.add(new SelectorItemInfo("messageReceiptStartDate"));
        sic.add(new SelectorItemInfo("messageReceiptEndDate"));
        return sic;
    }        
    	

    /**
     * output actionSubmit_actionPerformed method
     */
    public void actionSubmit_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSubmit_actionPerformed(e);
    }
    	

    /**
     * output actionPrint_actionPerformed method
     */
    public void actionPrint_actionPerformed(ActionEvent e) throws Exception
    {
        ArrayList idList = new ArrayList();
    	if (editData != null && !StringUtils.isEmpty(editData.getString("id"))) {
    		idList.add(editData.getString("id"));
    	}
        if (idList == null || idList.size() == 0 || getTDQueryPK() == null || getTDFileName() == null)
            return;
        com.kingdee.bos.ctrl.kdf.data.impl.BOSQueryDelegate data = new com.kingdee.eas.framework.util.CommonDataProvider(idList,getTDQueryPK());
        com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper appHlp = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper();
        appHlp.print(getTDFileName(), data, javax.swing.SwingUtilities.getWindowAncestor(this));
    }
    	

    /**
     * output actionPrintPreview_actionPerformed method
     */
    public void actionPrintPreview_actionPerformed(ActionEvent e) throws Exception
    {
        ArrayList idList = new ArrayList();
        if (editData != null && !StringUtils.isEmpty(editData.getString("id"))) {
    		idList.add(editData.getString("id"));
    	}
        if (idList == null || idList.size() == 0 || getTDQueryPK() == null || getTDFileName() == null)
            return;
        com.kingdee.bos.ctrl.kdf.data.impl.BOSQueryDelegate data = new com.kingdee.eas.framework.util.CommonDataProvider(idList,getTDQueryPK());
        com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper appHlp = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper();
        appHlp.printPreview(getTDFileName(), data, javax.swing.SwingUtilities.getWindowAncestor(this));
    }
	public RequestContext prepareActionSubmit(IItemAction itemAction) throws Exception {
			RequestContext request = super.prepareActionSubmit(itemAction);		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionSubmit() {
    	return false;
    }
	public RequestContext prepareActionPrint(IItemAction itemAction) throws Exception {
			RequestContext request = super.prepareActionPrint(itemAction);		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionPrint() {
    	return false;
    }
	public RequestContext prepareActionPrintPreview(IItemAction itemAction) throws Exception {
			RequestContext request = super.prepareActionPrintPreview(itemAction);		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionPrintPreview() {
    	return false;
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.lpr.client", "ImplementationLPREditUI");
    }
    /**
     * output isBindWorkFlow method
     */
    public boolean isBindWorkFlow()
    {
        return true;
    }

    /**
     * output getEditUIName method
     */
    protected String getEditUIName()
    {
        return com.kingdee.eas.custom.businessbills.lpr.client.ImplementationLPREditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo objectValue = new com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/lpr/ImplementationLPR";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.lpr.app.ImplementationLPRQuery");
	}
    

    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {        
        return null;
	}
    /**
     * output applyDefaultValue method
     */
    protected void applyDefaultValue(IObjectValue vo) {        
		vo.put("adjustStatus","0");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}