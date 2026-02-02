/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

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
public abstract class AbstractRevVerifyRedEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractRevVerifyRedEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbankDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbankAccount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbusinessScenarios;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreceiptAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsumClaimAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsumNoTaxAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsumTax;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisRed;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkbankDate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbankAccount;
    protected com.kingdee.bos.ctrl.swing.KDComboBox businessScenarios;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtreceiptAmount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtsumClaimAmount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtsumNoTaxAmount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtsumTax;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.eas.custom.bills.RevVerifyRedInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractRevVerifyRedEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractRevVerifyRedEditUI.class.getName());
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
        this.contCreator = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCreateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateUser = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.conteNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbankDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbankAccount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbusinessScenarios = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contreceiptAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsumClaimAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsumNoTaxAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsumTax = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisRed = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.conterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txteNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkbankDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtbankAccount = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.businessScenarios = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtreceiptAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtsumClaimAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtsumNoTaxAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtsumTax = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.kdtEntrys.setName("kdtEntrys");
        this.conteNumber.setName("conteNumber");
        this.contbankDate.setName("contbankDate");
        this.contbankAccount.setName("contbankAccount");
        this.contbusinessScenarios.setName("contbusinessScenarios");
        this.contreceiptAmount.setName("contreceiptAmount");
        this.contsumClaimAmount.setName("contsumClaimAmount");
        this.contsumNoTaxAmount.setName("contsumNoTaxAmount");
        this.contsumTax.setName("contsumTax");
        this.chkisRed.setName("chkisRed");
        this.conterrorMsg4Voucher.setName("conterrorMsg4Voucher");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.txteNumber.setName("txteNumber");
        this.pkbankDate.setName("pkbankDate");
        this.prmtbankAccount.setName("prmtbankAccount");
        this.businessScenarios.setName("businessScenarios");
        this.txtreceiptAmount.setName("txtreceiptAmount");
        this.txtsumClaimAmount.setName("txtsumClaimAmount");
        this.txtsumNoTaxAmount.setName("txtsumNoTaxAmount");
        this.txtsumTax.setName("txtsumTax");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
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
        // contCreator		
        this.contCreator.setBoundLabelText(resHelper.getString("contCreator.boundLabelText"));		
        this.contCreator.setBoundLabelLength(100);		
        this.contCreator.setBoundLabelUnderline(true);		
        this.contCreator.setEnabled(false);
        // contCreateTime		
        this.contCreateTime.setBoundLabelText(resHelper.getString("contCreateTime.boundLabelText"));		
        this.contCreateTime.setBoundLabelLength(100);		
        this.contCreateTime.setBoundLabelUnderline(true);		
        this.contCreateTime.setEnabled(false);
        // contLastUpdateUser		
        this.contLastUpdateUser.setBoundLabelText(resHelper.getString("contLastUpdateUser.boundLabelText"));		
        this.contLastUpdateUser.setBoundLabelLength(100);		
        this.contLastUpdateUser.setBoundLabelUnderline(true);		
        this.contLastUpdateUser.setEnabled(false);		
        this.contLastUpdateUser.setVisible(false);
        // contLastUpdateTime		
        this.contLastUpdateTime.setBoundLabelText(resHelper.getString("contLastUpdateTime.boundLabelText"));		
        this.contLastUpdateTime.setBoundLabelLength(100);		
        this.contLastUpdateTime.setBoundLabelUnderline(true);		
        this.contLastUpdateTime.setEnabled(false);		
        this.contLastUpdateTime.setVisible(false);
        // contNumber		
        this.contNumber.setBoundLabelText(resHelper.getString("contNumber.boundLabelText"));		
        this.contNumber.setBoundLabelLength(100);		
        this.contNumber.setBoundLabelUnderline(true);
        // contBizDate		
        this.contBizDate.setBoundLabelText(resHelper.getString("contBizDate.boundLabelText"));		
        this.contBizDate.setBoundLabelLength(100);		
        this.contBizDate.setBoundLabelUnderline(true);		
        this.contBizDate.setBoundLabelAlignment(7);		
        this.contBizDate.setVisible(true);
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol15\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol16\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol17\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"costTyoe\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"payFund\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"bizNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"issue\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"claimAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"noTaxAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"Tax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"revObject\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"company\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"planId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"revId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"isPackage\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"isExport\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"isStart\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"receDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol15\" /><t:Column t:key=\"revPrincipal\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol16\" /><t:Column t:key=\"revInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol17\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{costTyoe}</t:Cell><t:Cell>$Resource{payFund}</t:Cell><t:Cell>$Resource{bizNumber}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{claimAmount}</t:Cell><t:Cell>$Resource{noTaxAmount}</t:Cell><t:Cell>$Resource{Tax}</t:Cell><t:Cell>$Resource{revObject}</t:Cell><t:Cell>$Resource{company}</t:Cell><t:Cell>$Resource{planId}</t:Cell><t:Cell>$Resource{revId}</t:Cell><t:Cell>$Resource{isPackage}</t:Cell><t:Cell>$Resource{isExport}</t:Cell><t:Cell>$Resource{isStart}</t:Cell><t:Cell>$Resource{receDate}</t:Cell><t:Cell>$Resource{revPrincipal}</t:Cell><t:Cell>$Resource{revInterest}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));

                this.kdtEntrys.putBindContents("editData",new String[] {"id","costTyoe","payFund","bizNumber","issue","claimAmount","noTaxAmount","Tax","revObject","company","planId","revId","isPackage","isExport","isStart","receDate","revPrincipal","revInterest"});


        this.kdtEntrys.checkParsed();
        final KDBizPromptBox kdtEntrys_costTyoe_PromptBox = new KDBizPromptBox();
        kdtEntrys_costTyoe_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtEntrys_costTyoe_PromptBox.setVisible(true);
        kdtEntrys_costTyoe_PromptBox.setEditable(true);
        kdtEntrys_costTyoe_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_costTyoe_PromptBox.setEditFormat("$number$");
        kdtEntrys_costTyoe_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_costTyoe_CellEditor = new KDTDefaultCellEditor(kdtEntrys_costTyoe_PromptBox);
        this.kdtEntrys.getColumn("costTyoe").setEditor(kdtEntrys_costTyoe_CellEditor);
        ObjectValueRender kdtEntrys_costTyoe_OVR = new ObjectValueRender();
        kdtEntrys_costTyoe_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("costTyoe").setRenderer(kdtEntrys_costTyoe_OVR);
        final KDBizPromptBox kdtEntrys_payFund_PromptBox = new KDBizPromptBox();
        kdtEntrys_payFund_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.PayFundQuery");
        kdtEntrys_payFund_PromptBox.setVisible(true);
        kdtEntrys_payFund_PromptBox.setEditable(true);
        kdtEntrys_payFund_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_payFund_PromptBox.setEditFormat("$number$");
        kdtEntrys_payFund_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_payFund_CellEditor = new KDTDefaultCellEditor(kdtEntrys_payFund_PromptBox);
        this.kdtEntrys.getColumn("payFund").setEditor(kdtEntrys_payFund_CellEditor);
        ObjectValueRender kdtEntrys_payFund_OVR = new ObjectValueRender();
        kdtEntrys_payFund_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("payFund").setRenderer(kdtEntrys_payFund_OVR);
        final KDBizPromptBox kdtEntrys_bizNumber_PromptBox = new KDBizPromptBox();
        kdtEntrys_bizNumber_PromptBox.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");
        kdtEntrys_bizNumber_PromptBox.setVisible(true);
        kdtEntrys_bizNumber_PromptBox.setEditable(true);
        kdtEntrys_bizNumber_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_bizNumber_PromptBox.setEditFormat("$number$");
        kdtEntrys_bizNumber_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_bizNumber_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bizNumber_PromptBox);
        this.kdtEntrys.getColumn("bizNumber").setEditor(kdtEntrys_bizNumber_CellEditor);
        ObjectValueRender kdtEntrys_bizNumber_OVR = new ObjectValueRender();
        kdtEntrys_bizNumber_OVR.setFormat(new BizDataFormat("$number$"));
        this.kdtEntrys.getColumn("bizNumber").setRenderer(kdtEntrys_bizNumber_OVR);
        KDTextField kdtEntrys_issue_TextField = new KDTextField();
        kdtEntrys_issue_TextField.setName("kdtEntrys_issue_TextField");
        kdtEntrys_issue_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_issue_CellEditor = new KDTDefaultCellEditor(kdtEntrys_issue_TextField);
        this.kdtEntrys.getColumn("issue").setEditor(kdtEntrys_issue_CellEditor);
        KDFormattedTextField kdtEntrys_claimAmount_TextField = new KDFormattedTextField();
        kdtEntrys_claimAmount_TextField.setName("kdtEntrys_claimAmount_TextField");
        kdtEntrys_claimAmount_TextField.setVisible(true);
        kdtEntrys_claimAmount_TextField.setEditable(true);
        kdtEntrys_claimAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_claimAmount_TextField.setDataType(1);
        	kdtEntrys_claimAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_claimAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_claimAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_claimAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_claimAmount_TextField);
        this.kdtEntrys.getColumn("claimAmount").setEditor(kdtEntrys_claimAmount_CellEditor);
        KDFormattedTextField kdtEntrys_noTaxAmount_TextField = new KDFormattedTextField();
        kdtEntrys_noTaxAmount_TextField.setName("kdtEntrys_noTaxAmount_TextField");
        kdtEntrys_noTaxAmount_TextField.setVisible(true);
        kdtEntrys_noTaxAmount_TextField.setEditable(true);
        kdtEntrys_noTaxAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_noTaxAmount_TextField.setDataType(1);
        	kdtEntrys_noTaxAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_noTaxAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_noTaxAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_noTaxAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_noTaxAmount_TextField);
        this.kdtEntrys.getColumn("noTaxAmount").setEditor(kdtEntrys_noTaxAmount_CellEditor);
        KDFormattedTextField kdtEntrys_Tax_TextField = new KDFormattedTextField();
        kdtEntrys_Tax_TextField.setName("kdtEntrys_Tax_TextField");
        kdtEntrys_Tax_TextField.setVisible(true);
        kdtEntrys_Tax_TextField.setEditable(true);
        kdtEntrys_Tax_TextField.setHorizontalAlignment(2);
        kdtEntrys_Tax_TextField.setDataType(1);
        	kdtEntrys_Tax_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_Tax_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_Tax_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_Tax_CellEditor = new KDTDefaultCellEditor(kdtEntrys_Tax_TextField);
        this.kdtEntrys.getColumn("Tax").setEditor(kdtEntrys_Tax_CellEditor);
        final KDBizPromptBox kdtEntrys_revObject_PromptBox = new KDBizPromptBox();
        kdtEntrys_revObject_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierDefaultQuery");
        kdtEntrys_revObject_PromptBox.setVisible(true);
        kdtEntrys_revObject_PromptBox.setEditable(true);
        kdtEntrys_revObject_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_revObject_PromptBox.setEditFormat("$number$");
        kdtEntrys_revObject_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_revObject_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revObject_PromptBox);
        this.kdtEntrys.getColumn("revObject").setEditor(kdtEntrys_revObject_CellEditor);
        ObjectValueRender kdtEntrys_revObject_OVR = new ObjectValueRender();
        kdtEntrys_revObject_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("revObject").setRenderer(kdtEntrys_revObject_OVR);
        final KDBizPromptBox kdtEntrys_company_PromptBox = new KDBizPromptBox();
        kdtEntrys_company_PromptBox.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery4AsstAcct");
        kdtEntrys_company_PromptBox.setVisible(true);
        kdtEntrys_company_PromptBox.setEditable(true);
        kdtEntrys_company_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_company_PromptBox.setEditFormat("$number$");
        kdtEntrys_company_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_company_CellEditor = new KDTDefaultCellEditor(kdtEntrys_company_PromptBox);
        this.kdtEntrys.getColumn("company").setEditor(kdtEntrys_company_CellEditor);
        ObjectValueRender kdtEntrys_company_OVR = new ObjectValueRender();
        kdtEntrys_company_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("company").setRenderer(kdtEntrys_company_OVR);
        KDTextField kdtEntrys_planId_TextField = new KDTextField();
        kdtEntrys_planId_TextField.setName("kdtEntrys_planId_TextField");
        kdtEntrys_planId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_planId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_planId_TextField);
        this.kdtEntrys.getColumn("planId").setEditor(kdtEntrys_planId_CellEditor);
        KDTextField kdtEntrys_revId_TextField = new KDTextField();
        kdtEntrys_revId_TextField.setName("kdtEntrys_revId_TextField");
        kdtEntrys_revId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_revId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revId_TextField);
        this.kdtEntrys.getColumn("revId").setEditor(kdtEntrys_revId_CellEditor);
        KDCheckBox kdtEntrys_isPackage_CheckBox = new KDCheckBox();
        kdtEntrys_isPackage_CheckBox.setName("kdtEntrys_isPackage_CheckBox");
        KDTDefaultCellEditor kdtEntrys_isPackage_CellEditor = new KDTDefaultCellEditor(kdtEntrys_isPackage_CheckBox);
        this.kdtEntrys.getColumn("isPackage").setEditor(kdtEntrys_isPackage_CellEditor);
        KDCheckBox kdtEntrys_isExport_CheckBox = new KDCheckBox();
        kdtEntrys_isExport_CheckBox.setName("kdtEntrys_isExport_CheckBox");
        KDTDefaultCellEditor kdtEntrys_isExport_CellEditor = new KDTDefaultCellEditor(kdtEntrys_isExport_CheckBox);
        this.kdtEntrys.getColumn("isExport").setEditor(kdtEntrys_isExport_CellEditor);
        KDCheckBox kdtEntrys_isStart_CheckBox = new KDCheckBox();
        kdtEntrys_isStart_CheckBox.setName("kdtEntrys_isStart_CheckBox");
        KDTDefaultCellEditor kdtEntrys_isStart_CellEditor = new KDTDefaultCellEditor(kdtEntrys_isStart_CheckBox);
        this.kdtEntrys.getColumn("isStart").setEditor(kdtEntrys_isStart_CellEditor);
        KDDatePicker kdtEntrys_receDate_DatePicker = new KDDatePicker();
        kdtEntrys_receDate_DatePicker.setName("kdtEntrys_receDate_DatePicker");
        kdtEntrys_receDate_DatePicker.setVisible(true);
        kdtEntrys_receDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_receDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_receDate_DatePicker);
        this.kdtEntrys.getColumn("receDate").setEditor(kdtEntrys_receDate_CellEditor);
        KDFormattedTextField kdtEntrys_revPrincipal_TextField = new KDFormattedTextField();
        kdtEntrys_revPrincipal_TextField.setName("kdtEntrys_revPrincipal_TextField");
        kdtEntrys_revPrincipal_TextField.setVisible(true);
        kdtEntrys_revPrincipal_TextField.setEditable(true);
        kdtEntrys_revPrincipal_TextField.setHorizontalAlignment(2);
        kdtEntrys_revPrincipal_TextField.setDataType(1);
        	kdtEntrys_revPrincipal_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_revPrincipal_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_revPrincipal_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_revPrincipal_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revPrincipal_TextField);
        this.kdtEntrys.getColumn("revPrincipal").setEditor(kdtEntrys_revPrincipal_CellEditor);
        KDFormattedTextField kdtEntrys_revInterest_TextField = new KDFormattedTextField();
        kdtEntrys_revInterest_TextField.setName("kdtEntrys_revInterest_TextField");
        kdtEntrys_revInterest_TextField.setVisible(true);
        kdtEntrys_revInterest_TextField.setEditable(true);
        kdtEntrys_revInterest_TextField.setHorizontalAlignment(2);
        kdtEntrys_revInterest_TextField.setDataType(1);
        	kdtEntrys_revInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_revInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_revInterest_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_revInterest_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revInterest_TextField);
        this.kdtEntrys.getColumn("revInterest").setEditor(kdtEntrys_revInterest_CellEditor);
        // conteNumber		
        this.conteNumber.setBoundLabelText(resHelper.getString("conteNumber.boundLabelText"));		
        this.conteNumber.setBoundLabelLength(100);		
        this.conteNumber.setBoundLabelUnderline(true);		
        this.conteNumber.setVisible(true);
        // contbankDate		
        this.contbankDate.setBoundLabelText(resHelper.getString("contbankDate.boundLabelText"));		
        this.contbankDate.setBoundLabelLength(100);		
        this.contbankDate.setBoundLabelUnderline(true);		
        this.contbankDate.setVisible(true);
        // contbankAccount		
        this.contbankAccount.setBoundLabelText(resHelper.getString("contbankAccount.boundLabelText"));		
        this.contbankAccount.setBoundLabelLength(100);		
        this.contbankAccount.setBoundLabelUnderline(true);		
        this.contbankAccount.setVisible(true);
        // contbusinessScenarios		
        this.contbusinessScenarios.setBoundLabelText(resHelper.getString("contbusinessScenarios.boundLabelText"));		
        this.contbusinessScenarios.setBoundLabelLength(100);		
        this.contbusinessScenarios.setBoundLabelUnderline(true);		
        this.contbusinessScenarios.setVisible(true);
        // contreceiptAmount		
        this.contreceiptAmount.setBoundLabelText(resHelper.getString("contreceiptAmount.boundLabelText"));		
        this.contreceiptAmount.setBoundLabelLength(100);		
        this.contreceiptAmount.setBoundLabelUnderline(true);		
        this.contreceiptAmount.setVisible(true);
        // contsumClaimAmount		
        this.contsumClaimAmount.setBoundLabelText(resHelper.getString("contsumClaimAmount.boundLabelText"));		
        this.contsumClaimAmount.setBoundLabelLength(100);		
        this.contsumClaimAmount.setBoundLabelUnderline(true);		
        this.contsumClaimAmount.setVisible(true);
        // contsumNoTaxAmount		
        this.contsumNoTaxAmount.setBoundLabelText(resHelper.getString("contsumNoTaxAmount.boundLabelText"));		
        this.contsumNoTaxAmount.setBoundLabelLength(100);		
        this.contsumNoTaxAmount.setBoundLabelUnderline(true);		
        this.contsumNoTaxAmount.setVisible(true);
        // contsumTax		
        this.contsumTax.setBoundLabelText(resHelper.getString("contsumTax.boundLabelText"));		
        this.contsumTax.setBoundLabelLength(100);		
        this.contsumTax.setBoundLabelUnderline(true);		
        this.contsumTax.setVisible(true);
        // chkisRed		
        this.chkisRed.setText(resHelper.getString("chkisRed.text"));		
        this.chkisRed.setHorizontalAlignment(2);
        // conterrorMsg4Voucher		
        this.conterrorMsg4Voucher.setBoundLabelText(resHelper.getString("conterrorMsg4Voucher.boundLabelText"));		
        this.conterrorMsg4Voucher.setBoundLabelLength(100);		
        this.conterrorMsg4Voucher.setBoundLabelUnderline(true);		
        this.conterrorMsg4Voucher.setVisible(false);
        // prmtCreator		
        this.prmtCreator.setEnabled(false);
        // kDDateCreateTime		
        this.kDDateCreateTime.setTimeEnabled(true);		
        this.kDDateCreateTime.setEnabled(false);
        // prmtLastUpdateUser		
        this.prmtLastUpdateUser.setEnabled(false);
        // kDDateLastUpdateTime		
        this.kDDateLastUpdateTime.setTimeEnabled(true);		
        this.kDDateLastUpdateTime.setEnabled(false);
        // txtNumber		
        this.txtNumber.setMaxLength(80);
        // pkBizDate		
        this.pkBizDate.setEnabled(true);
        // txtDescription		
        this.txtDescription.setMaxLength(80);
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);
        // txteNumber		
        this.txteNumber.setHorizontalAlignment(2);		
        this.txteNumber.setMaxLength(255);		
        this.txteNumber.setRequired(false);
        // pkbankDate		
        this.pkbankDate.setRequired(false);
        // prmtbankAccount		
        this.prmtbankAccount.setQueryInfo("com.kingdee.eas.custom.basedata.app.BankAccountQuery");		
        this.prmtbankAccount.setEditable(true);		
        this.prmtbankAccount.setDisplayFormat("$bankSimpleName$");		
        this.prmtbankAccount.setEditFormat("$number$");		
        this.prmtbankAccount.setCommitFormat("$number$");		
        this.prmtbankAccount.setRequired(false);
        // businessScenarios		
        this.businessScenarios.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.BusinessScenariosEnum").toArray());		
        this.businessScenarios.setRequired(false);
        // txtreceiptAmount		
        this.txtreceiptAmount.setHorizontalAlignment(2);		
        this.txtreceiptAmount.setDataType(1);		
        this.txtreceiptAmount.setSupportedEmpty(true);		
        this.txtreceiptAmount.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtreceiptAmount.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtreceiptAmount.setPrecision(2);		
        this.txtreceiptAmount.setRequired(false);
        // txtsumClaimAmount		
        this.txtsumClaimAmount.setHorizontalAlignment(2);		
        this.txtsumClaimAmount.setDataType(1);		
        this.txtsumClaimAmount.setSupportedEmpty(true);		
        this.txtsumClaimAmount.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtsumClaimAmount.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtsumClaimAmount.setPrecision(2);		
        this.txtsumClaimAmount.setRequired(false);
        // txtsumNoTaxAmount		
        this.txtsumNoTaxAmount.setHorizontalAlignment(2);		
        this.txtsumNoTaxAmount.setDataType(1);		
        this.txtsumNoTaxAmount.setSupportedEmpty(true);		
        this.txtsumNoTaxAmount.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtsumNoTaxAmount.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtsumNoTaxAmount.setPrecision(2);		
        this.txtsumNoTaxAmount.setRequired(false);
        // txtsumTax		
        this.txtsumTax.setHorizontalAlignment(2);		
        this.txtsumTax.setDataType(1);		
        this.txtsumTax.setSupportedEmpty(true);		
        this.txtsumTax.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtsumTax.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtsumTax.setPrecision(2);		
        this.txtsumTax.setRequired(false);
        // txterrorMsg4Voucher		
        this.txterrorMsg4Voucher.setVisible(false);		
        this.txterrorMsg4Voucher.setHorizontalAlignment(2);		
        this.txterrorMsg4Voucher.setMaxLength(200);		
        this.txterrorMsg4Voucher.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtNumber,pkBizDate,txtDescription,prmtAuditor,prmtCreator,kDDateCreateTime,prmtLastUpdateUser,kDDateLastUpdateTime,txteNumber,pkbankDate,prmtbankAccount,businessScenarios,txtreceiptAmount,txtsumClaimAmount,txtsumNoTaxAmount,txtsumTax,chkisRed,txterrorMsg4Voucher,kdtEntrys}));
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
        this.setBounds(new Rectangle(0, 0, 1013, 629));
        this.setLayout(null);
        contCreator.setBounds(new Rectangle(372, 566, 270, 19));
        this.add(contCreator, null);
        contCreateTime.setBounds(new Rectangle(730, 566, 270, 19));
        this.add(contCreateTime, null);
        contLastUpdateUser.setBounds(new Rectangle(372, 597, 270, 19));
        this.add(contLastUpdateUser, null);
        contLastUpdateTime.setBounds(new Rectangle(730, 597, 270, 19));
        this.add(contLastUpdateTime, null);
        contNumber.setBounds(new Rectangle(28, 16, 270, 19));
        this.add(contNumber, null);
        contBizDate.setBounds(new Rectangle(357, 100, 270, 19));
        this.add(contBizDate, null);
        contDescription.setBounds(new Rectangle(687, 100, 270, 19));
        this.add(contDescription, null);
        contAuditor.setBounds(new Rectangle(15, 570, 270, 19));
        this.add(contAuditor, null);
        kdtEntrys.setBounds(new Rectangle(12, 139, 991, 410));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.bills.RevVerifyRedEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, null);
        conteNumber.setBounds(new Rectangle(357, 16, 270, 19));
        this.add(conteNumber, null);
        contbankDate.setBounds(new Rectangle(687, 16, 270, 19));
        this.add(contbankDate, null);
        contbankAccount.setBounds(new Rectangle(28, 44, 270, 19));
        this.add(contbankAccount, null);
        contbusinessScenarios.setBounds(new Rectangle(357, 44, 270, 19));
        this.add(contbusinessScenarios, null);
        contreceiptAmount.setBounds(new Rectangle(687, 44, 270, 19));
        this.add(contreceiptAmount, null);
        contsumClaimAmount.setBounds(new Rectangle(28, 72, 270, 19));
        this.add(contsumClaimAmount, null);
        contsumNoTaxAmount.setBounds(new Rectangle(357, 72, 270, 19));
        this.add(contsumNoTaxAmount, null);
        contsumTax.setBounds(new Rectangle(687, 72, 270, 19));
        this.add(contsumTax, null);
        chkisRed.setBounds(new Rectangle(28, 100, 270, 19));
        this.add(chkisRed, null);
        conterrorMsg4Voucher.setBounds(new Rectangle(22, 601, 270, 19));
        this.add(conterrorMsg4Voucher, null);
        //contCreator
        contCreator.setBoundEditor(prmtCreator);
        //contCreateTime
        contCreateTime.setBoundEditor(kDDateCreateTime);
        //contLastUpdateUser
        contLastUpdateUser.setBoundEditor(prmtLastUpdateUser);
        //contLastUpdateTime
        contLastUpdateTime.setBoundEditor(kDDateLastUpdateTime);
        //contNumber
        contNumber.setBoundEditor(txtNumber);
        //contBizDate
        contBizDate.setBoundEditor(pkBizDate);
        //contDescription
        contDescription.setBoundEditor(txtDescription);
        //contAuditor
        contAuditor.setBoundEditor(prmtAuditor);
        //conteNumber
        conteNumber.setBoundEditor(txteNumber);
        //contbankDate
        contbankDate.setBoundEditor(pkbankDate);
        //contbankAccount
        contbankAccount.setBoundEditor(prmtbankAccount);
        //contbusinessScenarios
        contbusinessScenarios.setBoundEditor(businessScenarios);
        //contreceiptAmount
        contreceiptAmount.setBoundEditor(txtreceiptAmount);
        //contsumClaimAmount
        contsumClaimAmount.setBoundEditor(txtsumClaimAmount);
        //contsumNoTaxAmount
        contsumNoTaxAmount.setBoundEditor(txtsumNoTaxAmount);
        //contsumTax
        contsumTax.setBoundEditor(txtsumTax);
        //conterrorMsg4Voucher
        conterrorMsg4Voucher.setBoundEditor(txterrorMsg4Voucher);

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
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtEntrys, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.bills.RevVerifyRedEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.costTyoe", java.lang.Object.class, this.kdtEntrys, "costTyoe.text");
		dataBinder.registerBinding("entrys.payFund", java.lang.Object.class, this.kdtEntrys, "payFund.text");
		dataBinder.registerBinding("entrys.bizNumber", java.lang.Object.class, this.kdtEntrys, "bizNumber.text");
		dataBinder.registerBinding("entrys.issue", String.class, this.kdtEntrys, "issue.text");
		dataBinder.registerBinding("entrys.claimAmount", java.math.BigDecimal.class, this.kdtEntrys, "claimAmount.text");
		dataBinder.registerBinding("entrys.noTaxAmount", java.math.BigDecimal.class, this.kdtEntrys, "noTaxAmount.text");
		dataBinder.registerBinding("entrys.Tax", java.math.BigDecimal.class, this.kdtEntrys, "Tax.text");
		dataBinder.registerBinding("entrys.revObject", java.lang.Object.class, this.kdtEntrys, "revObject.text");
		dataBinder.registerBinding("entrys.company", java.lang.Object.class, this.kdtEntrys, "company.text");
		dataBinder.registerBinding("entrys.planId", String.class, this.kdtEntrys, "planId.text");
		dataBinder.registerBinding("entrys.revId", String.class, this.kdtEntrys, "revId.text");
		dataBinder.registerBinding("entrys.isPackage", boolean.class, this.kdtEntrys, "isPackage.text");
		dataBinder.registerBinding("entrys.isExport", boolean.class, this.kdtEntrys, "isExport.text");
		dataBinder.registerBinding("entrys.isStart", boolean.class, this.kdtEntrys, "isStart.text");
		dataBinder.registerBinding("entrys.receDate", java.util.Date.class, this.kdtEntrys, "receDate.text");
		dataBinder.registerBinding("entrys.revPrincipal", java.math.BigDecimal.class, this.kdtEntrys, "revPrincipal.text");
		dataBinder.registerBinding("entrys.revInterest", java.math.BigDecimal.class, this.kdtEntrys, "revInterest.text");
		dataBinder.registerBinding("isRed", boolean.class, this.chkisRed, "selected");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("eNumber", String.class, this.txteNumber, "text");
		dataBinder.registerBinding("bankDate", java.util.Date.class, this.pkbankDate, "value");
		dataBinder.registerBinding("bankAccount", com.kingdee.eas.custom.basedata.BankAccountInfo.class, this.prmtbankAccount, "data");
		dataBinder.registerBinding("businessScenarios", com.kingdee.eas.custom.businessbills.BusinessScenariosEnum.class, this.businessScenarios, "selectedItem");
		dataBinder.registerBinding("receiptAmount", java.math.BigDecimal.class, this.txtreceiptAmount, "value");
		dataBinder.registerBinding("sumClaimAmount", java.math.BigDecimal.class, this.txtsumClaimAmount, "value");
		dataBinder.registerBinding("sumNoTaxAmount", java.math.BigDecimal.class, this.txtsumNoTaxAmount, "value");
		dataBinder.registerBinding("sumTax", java.math.BigDecimal.class, this.txtsumTax, "value");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.RevVerifyRedEditUIHandler";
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
        this.txtNumber.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.bills.RevVerifyRedInfo)ov;
    }
    protected void removeByPK(IObjectPK pk) throws Exception {
    	IObjectValue editData = this.editData;
    	super.removeByPK(pk);
    	recycleNumberByOrg(editData,"NONE",editData.getString("number"));
    }
    
    protected void recycleNumberByOrg(IObjectValue editData,String orgType,String number) {
        if (!StringUtils.isEmpty(number))
        {
            try {
            	String companyID = null;            
            	com.kingdee.eas.base.codingrule.ICodingRuleManager iCodingRuleManager = com.kingdee.eas.base.codingrule.CodingRuleManagerFactory.getRemoteInstance();
				if(!com.kingdee.util.StringUtils.isEmpty(orgType) && !"NONE".equalsIgnoreCase(orgType) && com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit(com.kingdee.eas.basedata.org.OrgType.getEnum(orgType))!=null) {
					companyID =com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit(com.kingdee.eas.basedata.org.OrgType.getEnum(orgType)).getString("id");
				}
				else if (com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit() != null) {
					companyID = ((com.kingdee.eas.basedata.org.OrgUnitInfo)com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit()).getString("id");
            	}				
				if (!StringUtils.isEmpty(companyID) && iCodingRuleManager.isExist(editData, companyID) && iCodingRuleManager.isUseIntermitNumber(editData, companyID)) {
					iCodingRuleManager.recycleNumber(editData,companyID,number);					
				}
            }
            catch (Exception e)
            {
                handUIException(e);
            }
        }
    }
    protected void setAutoNumberByOrg(String orgType) {
    	if (editData == null) return;
		if (editData.getNumber() == null) {
            try {
            	String companyID = null;
				if(!com.kingdee.util.StringUtils.isEmpty(orgType) && !"NONE".equalsIgnoreCase(orgType) && com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit(com.kingdee.eas.basedata.org.OrgType.getEnum(orgType))!=null) {
					companyID = com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit(com.kingdee.eas.basedata.org.OrgType.getEnum(orgType)).getString("id");
				}
				else if (com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit() != null) {
					companyID = ((com.kingdee.eas.basedata.org.OrgUnitInfo)com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit()).getString("id");
            	}
				com.kingdee.eas.base.codingrule.ICodingRuleManager iCodingRuleManager = com.kingdee.eas.base.codingrule.CodingRuleManagerFactory.getRemoteInstance();
		        if (iCodingRuleManager.isExist(editData, companyID)) {
		            if (iCodingRuleManager.isAddView(editData, companyID)) {
		            	editData.setNumber(iCodingRuleManager.getNumber(editData,companyID));
		            }
	                txtNumber.setEnabled(false);
		        }
            }
            catch (Exception e) {
                handUIException(e);
                this.oldData = editData;
                com.kingdee.eas.util.SysUtil.abort();
            } 
        } 
        else {
            if (editData.getNumber().trim().length() > 0) {
                txtNumber.setText(editData.getNumber());
            }
        }
    }

    /**
     * output loadFields method
     */
    public void loadFields()
    {
        		setAutoNumberByOrg("NONE");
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
		getValidateHelper().registerBindProperty("entrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.costTyoe", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.payFund", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bizNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.claimAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.noTaxAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.Tax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revObject", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.planId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.isPackage", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.isExport", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.isStart", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.receDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revPrincipal", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isRed", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("eNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bankDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bankAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("businessScenarios", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("receiptAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sumClaimAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sumNoTaxAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sumTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("errorMsg4Voucher", ValidateHelper.ON_SAVE);    		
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
    	sic.add(new SelectorItemInfo("entrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.*"));
		}
		else{
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.costTyoe.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.costTyoe.id"));
			sic.add(new SelectorItemInfo("entrys.costTyoe.name"));
        	sic.add(new SelectorItemInfo("entrys.costTyoe.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.payFund.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.payFund.id"));
			sic.add(new SelectorItemInfo("entrys.payFund.name"));
        	sic.add(new SelectorItemInfo("entrys.payFund.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.bizNumber.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.bizNumber.id"));
			sic.add(new SelectorItemInfo("entrys.bizNumber.number"));
			sic.add(new SelectorItemInfo("entrys.bizNumber.name"));
		}
    	sic.add(new SelectorItemInfo("entrys.issue"));
    	sic.add(new SelectorItemInfo("entrys.claimAmount"));
    	sic.add(new SelectorItemInfo("entrys.noTaxAmount"));
    	sic.add(new SelectorItemInfo("entrys.Tax"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.revObject.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.revObject.id"));
			sic.add(new SelectorItemInfo("entrys.revObject.name"));
        	sic.add(new SelectorItemInfo("entrys.revObject.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.company.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.company.id"));
			sic.add(new SelectorItemInfo("entrys.company.name"));
        	sic.add(new SelectorItemInfo("entrys.company.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.planId"));
    	sic.add(new SelectorItemInfo("entrys.revId"));
    	sic.add(new SelectorItemInfo("entrys.isPackage"));
    	sic.add(new SelectorItemInfo("entrys.isExport"));
    	sic.add(new SelectorItemInfo("entrys.isStart"));
    	sic.add(new SelectorItemInfo("entrys.receDate"));
    	sic.add(new SelectorItemInfo("entrys.revPrincipal"));
    	sic.add(new SelectorItemInfo("entrys.revInterest"));
        sic.add(new SelectorItemInfo("isRed"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("creator.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("creator.id"));
        	sic.add(new SelectorItemInfo("creator.number"));
        	sic.add(new SelectorItemInfo("creator.name"));
		}
        sic.add(new SelectorItemInfo("createTime"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("lastUpdateUser.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("lastUpdateUser.id"));
        	sic.add(new SelectorItemInfo("lastUpdateUser.number"));
        	sic.add(new SelectorItemInfo("lastUpdateUser.name"));
		}
        sic.add(new SelectorItemInfo("lastUpdateTime"));
        sic.add(new SelectorItemInfo("number"));
        sic.add(new SelectorItemInfo("bizDate"));
        sic.add(new SelectorItemInfo("description"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("auditor.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("auditor.id"));
        	sic.add(new SelectorItemInfo("auditor.number"));
        	sic.add(new SelectorItemInfo("auditor.name"));
		}
        sic.add(new SelectorItemInfo("eNumber"));
        sic.add(new SelectorItemInfo("bankDate"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bankAccount.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bankAccount.id"));
        	sic.add(new SelectorItemInfo("bankAccount.number"));
        	sic.add(new SelectorItemInfo("bankAccount.name"));
        	sic.add(new SelectorItemInfo("bankAccount.bankSimpleName"));
		}
        sic.add(new SelectorItemInfo("businessScenarios"));
        sic.add(new SelectorItemInfo("receiptAmount"));
        sic.add(new SelectorItemInfo("sumClaimAmount"));
        sic.add(new SelectorItemInfo("sumNoTaxAmount"));
        sic.add(new SelectorItemInfo("sumTax"));
        sic.add(new SelectorItemInfo("errorMsg4Voucher"));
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
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "RevVerifyRedEditUI");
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
        return com.kingdee.eas.custom.bills.client.RevVerifyRedEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.RevVerifyRedFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.RevVerifyRedInfo objectValue = new com.kingdee.eas.custom.bills.RevVerifyRedInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/bills/RevVerifyRed";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.bills.app.RevVerifyRedQuery");
	}
    

    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {
        return kdtEntrys;
	}
    /**
     * output applyDefaultValue method
     */
    protected void applyDefaultValue(IObjectValue vo) {        
		vo.put("businessScenarios","1");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}