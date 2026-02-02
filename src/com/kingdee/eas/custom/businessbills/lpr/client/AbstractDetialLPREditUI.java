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
public abstract class AbstractDetialLPREditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractDetialLPREditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contflowUnid;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrentBatch;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractProjectName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractCustomeName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalBatch;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustBill;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtflowUnid;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcurrentBatch;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcontractProjectName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcontractCustomeName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttotalBatch;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtadjustBill;
    protected com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractDetialLPREditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractDetialLPREditUI.class.getName());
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
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdtEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.contflowUnid = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcurrentBatch = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractProjectName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractCustomeName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalBatch = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustBill = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtflowUnid = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtcurrentBatch = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtcontractNumber = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtcontractProjectName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtcontractCustomeName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttotalBatch = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtadjustBill = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.contDescription.setName("contDescription");
        this.kdtEntry.setName("kdtEntry");
        this.contflowUnid.setName("contflowUnid");
        this.contcurrentBatch.setName("contcurrentBatch");
        this.contcontractNumber.setName("contcontractNumber");
        this.contcontractProjectName.setName("contcontractProjectName");
        this.contcontractCustomeName.setName("contcontractCustomeName");
        this.conttotalBatch.setName("conttotalBatch");
        this.contadjustBill.setName("contadjustBill");
        this.txtDescription.setName("txtDescription");
        this.txtflowUnid.setName("txtflowUnid");
        this.txtcurrentBatch.setName("txtcurrentBatch");
        this.prmtcontractNumber.setName("prmtcontractNumber");
        this.txtcontractProjectName.setName("txtcontractProjectName");
        this.txtcontractCustomeName.setName("txtcontractCustomeName");
        this.txttotalBatch.setName("txttotalBatch");
        this.prmtadjustBill.setName("prmtadjustBill");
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
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);
        // kdtEntry
		String kdtEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol1\"><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"period\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"beforeInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"afterInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"beforeRent\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"afterRent\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"adjustStatus\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"description\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{period}</t:Cell><t:Cell>$Resource{beforeInterest}</t:Cell><t:Cell>$Resource{afterInterest}</t:Cell><t:Cell>$Resource{beforeRent}</t:Cell><t:Cell>$Resource{afterRent}</t:Cell><t:Cell>$Resource{adjustStatus}</t:Cell><t:Cell>$Resource{description}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntry.setFormatXml(resHelper.translateString("kdtEntry",kdtEntryStrXML));

                this.kdtEntry.putBindContents("editData",new String[] {"seq","period","beforeInterest","afterInterest","beforeRent","afterRent","adjustStatus","description"});


        this.kdtEntry.checkParsed();
        KDFormattedTextField kdtEntry_seq_TextField = new KDFormattedTextField();
        kdtEntry_seq_TextField.setName("kdtEntry_seq_TextField");
        kdtEntry_seq_TextField.setVisible(true);
        kdtEntry_seq_TextField.setEditable(true);
        kdtEntry_seq_TextField.setHorizontalAlignment(2);
        kdtEntry_seq_TextField.setDataType(0);
        KDTDefaultCellEditor kdtEntry_seq_CellEditor = new KDTDefaultCellEditor(kdtEntry_seq_TextField);
        this.kdtEntry.getColumn("seq").setEditor(kdtEntry_seq_CellEditor);
        KDFormattedTextField kdtEntry_period_TextField = new KDFormattedTextField();
        kdtEntry_period_TextField.setName("kdtEntry_period_TextField");
        kdtEntry_period_TextField.setVisible(true);
        kdtEntry_period_TextField.setEditable(true);
        kdtEntry_period_TextField.setHorizontalAlignment(2);
        kdtEntry_period_TextField.setDataType(0);
        KDTDefaultCellEditor kdtEntry_period_CellEditor = new KDTDefaultCellEditor(kdtEntry_period_TextField);
        this.kdtEntry.getColumn("period").setEditor(kdtEntry_period_CellEditor);
        KDFormattedTextField kdtEntry_beforeInterest_TextField = new KDFormattedTextField();
        kdtEntry_beforeInterest_TextField.setName("kdtEntry_beforeInterest_TextField");
        kdtEntry_beforeInterest_TextField.setVisible(true);
        kdtEntry_beforeInterest_TextField.setEditable(true);
        kdtEntry_beforeInterest_TextField.setHorizontalAlignment(2);
        kdtEntry_beforeInterest_TextField.setDataType(1);
        	kdtEntry_beforeInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntry_beforeInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntry_beforeInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntry_beforeInterest_CellEditor = new KDTDefaultCellEditor(kdtEntry_beforeInterest_TextField);
        this.kdtEntry.getColumn("beforeInterest").setEditor(kdtEntry_beforeInterest_CellEditor);
        KDFormattedTextField kdtEntry_afterInterest_TextField = new KDFormattedTextField();
        kdtEntry_afterInterest_TextField.setName("kdtEntry_afterInterest_TextField");
        kdtEntry_afterInterest_TextField.setVisible(true);
        kdtEntry_afterInterest_TextField.setEditable(true);
        kdtEntry_afterInterest_TextField.setHorizontalAlignment(2);
        kdtEntry_afterInterest_TextField.setDataType(1);
        	kdtEntry_afterInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntry_afterInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntry_afterInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntry_afterInterest_CellEditor = new KDTDefaultCellEditor(kdtEntry_afterInterest_TextField);
        this.kdtEntry.getColumn("afterInterest").setEditor(kdtEntry_afterInterest_CellEditor);
        KDFormattedTextField kdtEntry_beforeRent_TextField = new KDFormattedTextField();
        kdtEntry_beforeRent_TextField.setName("kdtEntry_beforeRent_TextField");
        kdtEntry_beforeRent_TextField.setVisible(true);
        kdtEntry_beforeRent_TextField.setEditable(true);
        kdtEntry_beforeRent_TextField.setHorizontalAlignment(2);
        kdtEntry_beforeRent_TextField.setDataType(1);
        	kdtEntry_beforeRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntry_beforeRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntry_beforeRent_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntry_beforeRent_CellEditor = new KDTDefaultCellEditor(kdtEntry_beforeRent_TextField);
        this.kdtEntry.getColumn("beforeRent").setEditor(kdtEntry_beforeRent_CellEditor);
        KDFormattedTextField kdtEntry_afterRent_TextField = new KDFormattedTextField();
        kdtEntry_afterRent_TextField.setName("kdtEntry_afterRent_TextField");
        kdtEntry_afterRent_TextField.setVisible(true);
        kdtEntry_afterRent_TextField.setEditable(true);
        kdtEntry_afterRent_TextField.setHorizontalAlignment(2);
        kdtEntry_afterRent_TextField.setDataType(1);
        	kdtEntry_afterRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntry_afterRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntry_afterRent_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntry_afterRent_CellEditor = new KDTDefaultCellEditor(kdtEntry_afterRent_TextField);
        this.kdtEntry.getColumn("afterRent").setEditor(kdtEntry_afterRent_CellEditor);
        KDComboBox kdtEntry_adjustStatus_ComboBox = new KDComboBox();
        kdtEntry_adjustStatus_ComboBox.setName("kdtEntry_adjustStatus_ComboBox");
        kdtEntry_adjustStatus_ComboBox.setVisible(true);
        kdtEntry_adjustStatus_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.lpr.AdjustStatusEnum").toArray());
        KDTDefaultCellEditor kdtEntry_adjustStatus_CellEditor = new KDTDefaultCellEditor(kdtEntry_adjustStatus_ComboBox);
        this.kdtEntry.getColumn("adjustStatus").setEditor(kdtEntry_adjustStatus_CellEditor);
        KDTextField kdtEntry_description_TextField = new KDTextField();
        kdtEntry_description_TextField.setName("kdtEntry_description_TextField");
        kdtEntry_description_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntry_description_CellEditor = new KDTDefaultCellEditor(kdtEntry_description_TextField);
        this.kdtEntry.getColumn("description").setEditor(kdtEntry_description_CellEditor);
        // contflowUnid		
        this.contflowUnid.setBoundLabelText(resHelper.getString("contflowUnid.boundLabelText"));		
        this.contflowUnid.setBoundLabelLength(100);		
        this.contflowUnid.setBoundLabelUnderline(true);		
        this.contflowUnid.setVisible(true);
        // contcurrentBatch		
        this.contcurrentBatch.setBoundLabelText(resHelper.getString("contcurrentBatch.boundLabelText"));		
        this.contcurrentBatch.setBoundLabelLength(100);		
        this.contcurrentBatch.setBoundLabelUnderline(true);		
        this.contcurrentBatch.setVisible(true);
        // contcontractNumber		
        this.contcontractNumber.setBoundLabelText(resHelper.getString("contcontractNumber.boundLabelText"));		
        this.contcontractNumber.setBoundLabelLength(100);		
        this.contcontractNumber.setBoundLabelUnderline(true);		
        this.contcontractNumber.setVisible(true);
        // contcontractProjectName		
        this.contcontractProjectName.setBoundLabelText(resHelper.getString("contcontractProjectName.boundLabelText"));		
        this.contcontractProjectName.setBoundLabelLength(100);		
        this.contcontractProjectName.setBoundLabelUnderline(true);		
        this.contcontractProjectName.setVisible(true);
        // contcontractCustomeName		
        this.contcontractCustomeName.setBoundLabelText(resHelper.getString("contcontractCustomeName.boundLabelText"));		
        this.contcontractCustomeName.setBoundLabelLength(100);		
        this.contcontractCustomeName.setBoundLabelUnderline(true);		
        this.contcontractCustomeName.setVisible(true);
        // conttotalBatch		
        this.conttotalBatch.setBoundLabelText(resHelper.getString("conttotalBatch.boundLabelText"));		
        this.conttotalBatch.setBoundLabelLength(100);		
        this.conttotalBatch.setBoundLabelUnderline(true);		
        this.conttotalBatch.setVisible(true);
        // contadjustBill		
        this.contadjustBill.setBoundLabelText(resHelper.getString("contadjustBill.boundLabelText"));		
        this.contadjustBill.setBoundLabelLength(100);		
        this.contadjustBill.setBoundLabelUnderline(true);		
        this.contadjustBill.setVisible(true);
        // txtDescription		
        this.txtDescription.setMaxLength(80);
        // txtflowUnid		
        this.txtflowUnid.setVisible(true);		
        this.txtflowUnid.setHorizontalAlignment(2);		
        this.txtflowUnid.setMaxLength(255);		
        this.txtflowUnid.setRequired(false);
        // txtcurrentBatch		
        this.txtcurrentBatch.setVisible(true);		
        this.txtcurrentBatch.setHorizontalAlignment(2);		
        this.txtcurrentBatch.setDataType(0);		
        this.txtcurrentBatch.setSupportedEmpty(true);		
        this.txtcurrentBatch.setRequired(false);
        // prmtcontractNumber		
        this.prmtcontractNumber.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtcontractNumber.setVisible(true);		
        this.prmtcontractNumber.setEditable(true);		
        this.prmtcontractNumber.setDisplayFormat("$number$");		
        this.prmtcontractNumber.setEditFormat("$number$");		
        this.prmtcontractNumber.setCommitFormat("$number$");		
        this.prmtcontractNumber.setRequired(false);
        // txtcontractProjectName		
        this.txtcontractProjectName.setVisible(true);		
        this.txtcontractProjectName.setHorizontalAlignment(2);		
        this.txtcontractProjectName.setMaxLength(255);		
        this.txtcontractProjectName.setRequired(false);
        // txtcontractCustomeName		
        this.txtcontractCustomeName.setVisible(true);		
        this.txtcontractCustomeName.setHorizontalAlignment(2);		
        this.txtcontractCustomeName.setMaxLength(255);		
        this.txtcontractCustomeName.setRequired(false);
        // txttotalBatch		
        this.txttotalBatch.setVisible(true);		
        this.txttotalBatch.setHorizontalAlignment(2);		
        this.txttotalBatch.setMaxLength(100);		
        this.txttotalBatch.setRequired(false);
        // prmtadjustBill		
        this.prmtadjustBill.setQueryInfo("com.kingdee.eas.custom.businessbills.app.AdjustInterestMatterQuery");		
        this.prmtadjustBill.setVisible(true);		
        this.prmtadjustBill.setEditable(true);		
        this.prmtadjustBill.setDisplayFormat("$number$");		
        this.prmtadjustBill.setEditFormat("$number$");		
        this.prmtadjustBill.setCommitFormat("$number$");		
        this.prmtadjustBill.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtflowUnid,txtcurrentBatch,prmtcontractNumber,txtcontractProjectName,txtcontractCustomeName,txttotalBatch,prmtadjustBill}));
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
        this.setBounds(new Rectangle(0, 0, 1013, 341));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1013, 341));
        contDescription.setBounds(new Rectangle(14, 68, 626, 19));
        this.add(contDescription, new KDLayout.Constraints(14, 68, 626, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kdtEntry.setBounds(new Rectangle(14, 98, 984, 218));
        kdtEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntry,new com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryInfo(),null,false);
        this.add(kdtEntry_detailPanel, new KDLayout.Constraints(14, 98, 984, 218, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
		kdtEntry_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("adjustStatus","0");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        contflowUnid.setBounds(new Rectangle(14, 10, 270, 19));
        this.add(contflowUnid, new KDLayout.Constraints(14, 10, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcurrentBatch.setBounds(new Rectangle(14, 39, 270, 19));
        this.add(contcurrentBatch, new KDLayout.Constraints(14, 39, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontractNumber.setBounds(new Rectangle(729, 10, 270, 19));
        this.add(contcontractNumber, new KDLayout.Constraints(729, 10, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcontractProjectName.setBounds(new Rectangle(371, 39, 270, 19));
        this.add(contcontractProjectName, new KDLayout.Constraints(371, 39, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontractCustomeName.setBounds(new Rectangle(729, 39, 270, 19));
        this.add(contcontractCustomeName, new KDLayout.Constraints(729, 39, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttotalBatch.setBounds(new Rectangle(371, 10, 270, 19));
        this.add(conttotalBatch, new KDLayout.Constraints(371, 10, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustBill.setBounds(new Rectangle(729, 68, 270, 19));
        this.add(contadjustBill, new KDLayout.Constraints(729, 68, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //contDescription
        contDescription.setBoundEditor(txtDescription);
        //contflowUnid
        contflowUnid.setBoundEditor(txtflowUnid);
        //contcurrentBatch
        contcurrentBatch.setBoundEditor(txtcurrentBatch);
        //contcontractNumber
        contcontractNumber.setBoundEditor(prmtcontractNumber);
        //contcontractProjectName
        contcontractProjectName.setBoundEditor(txtcontractProjectName);
        //contcontractCustomeName
        contcontractCustomeName.setBoundEditor(txtcontractCustomeName);
        //conttotalBatch
        conttotalBatch.setBoundEditor(txttotalBatch);
        //contadjustBill
        contadjustBill.setBoundEditor(prmtadjustBill);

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
		dataBinder.registerBinding("Entry.seq", int.class, this.kdtEntry, "seq.text");
		dataBinder.registerBinding("Entry", com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryInfo.class, this.kdtEntry, "userObject");
		dataBinder.registerBinding("Entry.period", int.class, this.kdtEntry, "period.text");
		dataBinder.registerBinding("Entry.beforeInterest", java.math.BigDecimal.class, this.kdtEntry, "beforeInterest.text");
		dataBinder.registerBinding("Entry.afterInterest", java.math.BigDecimal.class, this.kdtEntry, "afterInterest.text");
		dataBinder.registerBinding("Entry.beforeRent", java.math.BigDecimal.class, this.kdtEntry, "beforeRent.text");
		dataBinder.registerBinding("Entry.afterRent", java.math.BigDecimal.class, this.kdtEntry, "afterRent.text");
		dataBinder.registerBinding("Entry.adjustStatus", com.kingdee.util.enums.Enum.class, this.kdtEntry, "adjustStatus.text");
		dataBinder.registerBinding("Entry.description", String.class, this.kdtEntry, "description.text");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("flowUnid", String.class, this.txtflowUnid, "text");
		dataBinder.registerBinding("currentBatch", int.class, this.txtcurrentBatch, "value");
		dataBinder.registerBinding("contractNumber", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontractNumber, "data");
		dataBinder.registerBinding("contractProjectName", String.class, this.txtcontractProjectName, "text");
		dataBinder.registerBinding("contractCustomeName", String.class, this.txtcontractCustomeName, "text");
		dataBinder.registerBinding("totalBatch", String.class, this.txttotalBatch, "text");
		dataBinder.registerBinding("adjustBill", com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo.class, this.prmtadjustBill, "data");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.lpr.app.DetialLPREditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo)ov;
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
		getValidateHelper().registerBindProperty("Entry.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.beforeInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.afterInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.beforeRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.afterRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.adjustStatus", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("flowUnid", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currentBatch", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractProjectName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractCustomeName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalBatch", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustBill", ValidateHelper.ON_SAVE);    		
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
    	sic.add(new SelectorItemInfo("Entry.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entry.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("Entry.period"));
    	sic.add(new SelectorItemInfo("Entry.beforeInterest"));
    	sic.add(new SelectorItemInfo("Entry.afterInterest"));
    	sic.add(new SelectorItemInfo("Entry.beforeRent"));
    	sic.add(new SelectorItemInfo("Entry.afterRent"));
    	sic.add(new SelectorItemInfo("Entry.adjustStatus"));
    	sic.add(new SelectorItemInfo("Entry.description"));
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("flowUnid"));
        sic.add(new SelectorItemInfo("currentBatch"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("contractNumber.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("contractNumber.id"));
        	sic.add(new SelectorItemInfo("contractNumber.number"));
        	sic.add(new SelectorItemInfo("contractNumber.name"));
		}
        sic.add(new SelectorItemInfo("contractProjectName"));
        sic.add(new SelectorItemInfo("contractCustomeName"));
        sic.add(new SelectorItemInfo("totalBatch"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("adjustBill.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("adjustBill.id"));
        	sic.add(new SelectorItemInfo("adjustBill.number"));
		}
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
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.lpr.client", "DetialLPREditUI");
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
        return com.kingdee.eas.custom.businessbills.lpr.client.DetialLPREditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.lpr.DetialLPRFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo objectValue = new com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/lpr/DetialLPR";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.lpr.app.DetialLPRQuery");
	}
    

    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {
        return kdtEntry;
	}
    /**
     * output applyDefaultValue method
     */
    protected void applyDefaultValue(IObjectValue vo) {        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}