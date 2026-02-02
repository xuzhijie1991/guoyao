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
public abstract class AbstractPutPaymentEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractPutPaymentEditUI.class);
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
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenant;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalAmout;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiod;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpreVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contoffVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisRed;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbusinessScenarios;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstatus;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkfirstPutPayment;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisXW;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreceDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmttenant;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalAmout;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtperiod;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtpreVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtoffVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDComboBox businessScenarios;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.swing.KDComboBox status;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkreceDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton proVoucher;
    protected com.kingdee.eas.custom.bills.PutPaymentInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractPutPaymentEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractPutPaymentEditUI.class.getName());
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
        this.conttenant = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalAmout = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbizNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiod = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpreVoucherNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contoffVoucherNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisRed = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contbusinessScenarios = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstatus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkfirstPutPayment = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisXW = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contreceDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmttenant = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txttotalAmout = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtbizNumber = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtperiod = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtpreVoucherNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtoffVoucherNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.businessScenarios = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.status = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.pkreceDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.proVoucher = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.kdtEntrys.setName("kdtEntrys");
        this.conttenant.setName("conttenant");
        this.conttotalAmout.setName("conttotalAmout");
        this.contbizNumber.setName("contbizNumber");
        this.contperiod.setName("contperiod");
        this.contpreVoucherNum.setName("contpreVoucherNum");
        this.contoffVoucherNum.setName("contoffVoucherNum");
        this.chkisRed.setName("chkisRed");
        this.contbusinessScenarios.setName("contbusinessScenarios");
        this.contcompany.setName("contcompany");
        this.contstatus.setName("contstatus");
        this.chkfirstPutPayment.setName("chkfirstPutPayment");
        this.chkisXW.setName("chkisXW");
        this.contreceDate.setName("contreceDate");
        this.conterrorMsg4Voucher.setName("conterrorMsg4Voucher");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.prmttenant.setName("prmttenant");
        this.txttotalAmout.setName("txttotalAmout");
        this.prmtbizNumber.setName("prmtbizNumber");
        this.prmtperiod.setName("prmtperiod");
        this.txtpreVoucherNum.setName("txtpreVoucherNum");
        this.txtoffVoucherNum.setName("txtoffVoucherNum");
        this.businessScenarios.setName("businessScenarios");
        this.prmtcompany.setName("prmtcompany");
        this.status.setName("status");
        this.pkreceDate.setName("pkreceDate");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
        this.proVoucher.setName("proVoucher");
        // CoreUI		
        this.btnAddNew.setVisible(false);		
        this.btnEdit.setVisible(false);		
        this.btnSave.setVisible(false);		
        this.btnSubmit.setVisible(false);		
        this.btnCopy.setVisible(false);		
        this.btnRemove.setVisible(false);		
        this.btnFirst.setVisible(false);		
        this.btnPre.setVisible(false);		
        this.btnNext.setVisible(false);		
        this.btnLast.setVisible(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setVisible(false);		
        this.btnAttachment.setVisible(false);		
        this.btnTraceUp.setVisible(false);		
        this.btnTraceDown.setVisible(false);		
        this.btnWorkFlowG.setVisible(false);		
        this.btnCreateFrom.setVisible(false);		
        this.btnAddLine.setVisible(false);		
        this.btnCopyLine.setVisible(false);		
        this.btnInsertLine.setVisible(false);		
        this.btnRemoveLine.setVisible(false);		
        this.btnAuditResult.setVisible(false);		
        this.btnMultiapprove.setVisible(false);		
        this.btnNextPerson.setVisible(false);		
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
        this.contCreator.setVisible(false);
        // contCreateTime		
        this.contCreateTime.setBoundLabelText(resHelper.getString("contCreateTime.boundLabelText"));		
        this.contCreateTime.setBoundLabelLength(100);		
        this.contCreateTime.setBoundLabelUnderline(true);		
        this.contCreateTime.setEnabled(false);		
        this.contCreateTime.setVisible(false);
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
        this.contDescription.setVisible(false);
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);		
        this.contAuditor.setVisible(false);
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol8\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol9\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol10\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol11\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol12\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol13\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol14\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol15\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol16\"><c:Protection hidden=\"true\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"eBankNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"supplier\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"payWay\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"issue\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"payType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"bankAccount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"costType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"amount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"sourceSys\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"exportDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"startDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"revId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /><t:Column t:key=\"planId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol13\" /><t:Column t:key=\"appId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol14\" /><t:Column t:key=\"bankDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol15\" /><t:Column t:key=\"relativeRevId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol16\" /><t:Column t:key=\"mappCostType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{eBankNumber}</t:Cell><t:Cell>$Resource{supplier}</t:Cell><t:Cell>$Resource{payWay}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{payType}</t:Cell><t:Cell>$Resource{bankAccount}</t:Cell><t:Cell>$Resource{costType}</t:Cell><t:Cell>$Resource{amount}</t:Cell><t:Cell>$Resource{sourceSys}</t:Cell><t:Cell>$Resource{exportDate}</t:Cell><t:Cell>$Resource{startDate}</t:Cell><t:Cell>$Resource{revId}</t:Cell><t:Cell>$Resource{planId}</t:Cell><t:Cell>$Resource{appId}</t:Cell><t:Cell>$Resource{bankDate}</t:Cell><t:Cell>$Resource{relativeRevId}</t:Cell><t:Cell>$Resource{mappCostType}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));

                this.kdtEntrys.putBindContents("editData",new String[] {"id","eBankNumber","supplier","payWay","issue","payType","bankAccount","costType","amount","sourceSys","exportDate","startDate","revId","planId","appId","bankDate","relativeRevId","mappCostType"});


        this.kdtEntrys.checkParsed();
        KDTextField kdtEntrys_eBankNumber_TextField = new KDTextField();
        kdtEntrys_eBankNumber_TextField.setName("kdtEntrys_eBankNumber_TextField");
        kdtEntrys_eBankNumber_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_eBankNumber_CellEditor = new KDTDefaultCellEditor(kdtEntrys_eBankNumber_TextField);
        this.kdtEntrys.getColumn("eBankNumber").setEditor(kdtEntrys_eBankNumber_CellEditor);
        final KDBizPromptBox kdtEntrys_supplier_PromptBox = new KDBizPromptBox();
        kdtEntrys_supplier_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierDefaultQuery");
        kdtEntrys_supplier_PromptBox.setVisible(true);
        kdtEntrys_supplier_PromptBox.setEditable(true);
        kdtEntrys_supplier_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_supplier_PromptBox.setEditFormat("$number$");
        kdtEntrys_supplier_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_supplier_CellEditor = new KDTDefaultCellEditor(kdtEntrys_supplier_PromptBox);
        this.kdtEntrys.getColumn("supplier").setEditor(kdtEntrys_supplier_CellEditor);
        ObjectValueRender kdtEntrys_supplier_OVR = new ObjectValueRender();
        kdtEntrys_supplier_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("supplier").setRenderer(kdtEntrys_supplier_OVR);
        KDComboBox kdtEntrys_payWay_ComboBox = new KDComboBox();
        kdtEntrys_payWay_ComboBox.setName("kdtEntrys_payWay_ComboBox");
        kdtEntrys_payWay_ComboBox.setVisible(true);
        kdtEntrys_payWay_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.RevDirectionEnum").toArray());
        KDTDefaultCellEditor kdtEntrys_payWay_CellEditor = new KDTDefaultCellEditor(kdtEntrys_payWay_ComboBox);
        this.kdtEntrys.getColumn("payWay").setEditor(kdtEntrys_payWay_CellEditor);
        KDTextField kdtEntrys_issue_TextField = new KDTextField();
        kdtEntrys_issue_TextField.setName("kdtEntrys_issue_TextField");
        kdtEntrys_issue_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_issue_CellEditor = new KDTDefaultCellEditor(kdtEntrys_issue_TextField);
        this.kdtEntrys.getColumn("issue").setEditor(kdtEntrys_issue_CellEditor);
        final KDBizPromptBox kdtEntrys_payType_PromptBox = new KDBizPromptBox();
        kdtEntrys_payType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.PayFundQuery");
        kdtEntrys_payType_PromptBox.setVisible(true);
        kdtEntrys_payType_PromptBox.setEditable(true);
        kdtEntrys_payType_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_payType_PromptBox.setEditFormat("$number$");
        kdtEntrys_payType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_payType_CellEditor = new KDTDefaultCellEditor(kdtEntrys_payType_PromptBox);
        this.kdtEntrys.getColumn("payType").setEditor(kdtEntrys_payType_CellEditor);
        ObjectValueRender kdtEntrys_payType_OVR = new ObjectValueRender();
        kdtEntrys_payType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("payType").setRenderer(kdtEntrys_payType_OVR);
        final KDBizPromptBox kdtEntrys_bankAccount_PromptBox = new KDBizPromptBox();
        kdtEntrys_bankAccount_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.BankAccountQuery");
        kdtEntrys_bankAccount_PromptBox.setVisible(true);
        kdtEntrys_bankAccount_PromptBox.setEditable(true);
        kdtEntrys_bankAccount_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_bankAccount_PromptBox.setEditFormat("$number$");
        kdtEntrys_bankAccount_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_bankAccount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bankAccount_PromptBox);
        this.kdtEntrys.getColumn("bankAccount").setEditor(kdtEntrys_bankAccount_CellEditor);
        ObjectValueRender kdtEntrys_bankAccount_OVR = new ObjectValueRender();
        kdtEntrys_bankAccount_OVR.setFormat(new BizDataFormat("$bankSimpleName$"));
        this.kdtEntrys.getColumn("bankAccount").setRenderer(kdtEntrys_bankAccount_OVR);
        final KDBizPromptBox kdtEntrys_costType_PromptBox = new KDBizPromptBox();
        kdtEntrys_costType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtEntrys_costType_PromptBox.setVisible(true);
        kdtEntrys_costType_PromptBox.setEditable(true);
        kdtEntrys_costType_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_costType_PromptBox.setEditFormat("$number$");
        kdtEntrys_costType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_costType_CellEditor = new KDTDefaultCellEditor(kdtEntrys_costType_PromptBox);
        this.kdtEntrys.getColumn("costType").setEditor(kdtEntrys_costType_CellEditor);
        ObjectValueRender kdtEntrys_costType_OVR = new ObjectValueRender();
        kdtEntrys_costType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("costType").setRenderer(kdtEntrys_costType_OVR);
        KDFormattedTextField kdtEntrys_amount_TextField = new KDFormattedTextField();
        kdtEntrys_amount_TextField.setName("kdtEntrys_amount_TextField");
        kdtEntrys_amount_TextField.setVisible(true);
        kdtEntrys_amount_TextField.setEditable(true);
        kdtEntrys_amount_TextField.setHorizontalAlignment(2);
        kdtEntrys_amount_TextField.setDataType(1);
        	kdtEntrys_amount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_amount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_amount_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_amount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_amount_TextField);
        this.kdtEntrys.getColumn("amount").setEditor(kdtEntrys_amount_CellEditor);
        KDTextField kdtEntrys_sourceSys_TextField = new KDTextField();
        kdtEntrys_sourceSys_TextField.setName("kdtEntrys_sourceSys_TextField");
        kdtEntrys_sourceSys_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_sourceSys_CellEditor = new KDTDefaultCellEditor(kdtEntrys_sourceSys_TextField);
        this.kdtEntrys.getColumn("sourceSys").setEditor(kdtEntrys_sourceSys_CellEditor);
        KDDatePicker kdtEntrys_exportDate_DatePicker = new KDDatePicker();
        kdtEntrys_exportDate_DatePicker.setName("kdtEntrys_exportDate_DatePicker");
        kdtEntrys_exportDate_DatePicker.setVisible(true);
        kdtEntrys_exportDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_exportDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_exportDate_DatePicker);
        this.kdtEntrys.getColumn("exportDate").setEditor(kdtEntrys_exportDate_CellEditor);
        KDDatePicker kdtEntrys_startDate_DatePicker = new KDDatePicker();
        kdtEntrys_startDate_DatePicker.setName("kdtEntrys_startDate_DatePicker");
        kdtEntrys_startDate_DatePicker.setVisible(true);
        kdtEntrys_startDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_startDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_startDate_DatePicker);
        this.kdtEntrys.getColumn("startDate").setEditor(kdtEntrys_startDate_CellEditor);
        KDTextField kdtEntrys_revId_TextField = new KDTextField();
        kdtEntrys_revId_TextField.setName("kdtEntrys_revId_TextField");
        kdtEntrys_revId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_revId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revId_TextField);
        this.kdtEntrys.getColumn("revId").setEditor(kdtEntrys_revId_CellEditor);
        KDTextField kdtEntrys_planId_TextField = new KDTextField();
        kdtEntrys_planId_TextField.setName("kdtEntrys_planId_TextField");
        kdtEntrys_planId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_planId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_planId_TextField);
        this.kdtEntrys.getColumn("planId").setEditor(kdtEntrys_planId_CellEditor);
        KDTextField kdtEntrys_appId_TextField = new KDTextField();
        kdtEntrys_appId_TextField.setName("kdtEntrys_appId_TextField");
        kdtEntrys_appId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_appId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appId_TextField);
        this.kdtEntrys.getColumn("appId").setEditor(kdtEntrys_appId_CellEditor);
        KDDatePicker kdtEntrys_bankDate_DatePicker = new KDDatePicker();
        kdtEntrys_bankDate_DatePicker.setName("kdtEntrys_bankDate_DatePicker");
        kdtEntrys_bankDate_DatePicker.setVisible(true);
        kdtEntrys_bankDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_bankDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bankDate_DatePicker);
        this.kdtEntrys.getColumn("bankDate").setEditor(kdtEntrys_bankDate_CellEditor);
        KDTextField kdtEntrys_relativeRevId_TextField = new KDTextField();
        kdtEntrys_relativeRevId_TextField.setName("kdtEntrys_relativeRevId_TextField");
        kdtEntrys_relativeRevId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_relativeRevId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_relativeRevId_TextField);
        this.kdtEntrys.getColumn("relativeRevId").setEditor(kdtEntrys_relativeRevId_CellEditor);
        final KDBizPromptBox kdtEntrys_mappCostType_PromptBox = new KDBizPromptBox();
        kdtEntrys_mappCostType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtEntrys_mappCostType_PromptBox.setVisible(true);
        kdtEntrys_mappCostType_PromptBox.setEditable(true);
        kdtEntrys_mappCostType_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_mappCostType_PromptBox.setEditFormat("$number$");
        kdtEntrys_mappCostType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_mappCostType_CellEditor = new KDTDefaultCellEditor(kdtEntrys_mappCostType_PromptBox);
        this.kdtEntrys.getColumn("mappCostType").setEditor(kdtEntrys_mappCostType_CellEditor);
        ObjectValueRender kdtEntrys_mappCostType_OVR = new ObjectValueRender();
        kdtEntrys_mappCostType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("mappCostType").setRenderer(kdtEntrys_mappCostType_OVR);
        // conttenant		
        this.conttenant.setBoundLabelText(resHelper.getString("conttenant.boundLabelText"));		
        this.conttenant.setBoundLabelLength(100);		
        this.conttenant.setBoundLabelUnderline(true);
        // conttotalAmout		
        this.conttotalAmout.setBoundLabelText(resHelper.getString("conttotalAmout.boundLabelText"));		
        this.conttotalAmout.setBoundLabelLength(100);		
        this.conttotalAmout.setBoundLabelUnderline(true);		
        this.conttotalAmout.setVisible(true);
        // contbizNumber		
        this.contbizNumber.setBoundLabelText(resHelper.getString("contbizNumber.boundLabelText"));		
        this.contbizNumber.setBoundLabelLength(100);		
        this.contbizNumber.setBoundLabelUnderline(true);		
        this.contbizNumber.setVisible(true);
        // contperiod		
        this.contperiod.setBoundLabelText(resHelper.getString("contperiod.boundLabelText"));		
        this.contperiod.setBoundLabelLength(100);		
        this.contperiod.setBoundLabelUnderline(true);		
        this.contperiod.setVisible(true);
        // contpreVoucherNum		
        this.contpreVoucherNum.setBoundLabelText(resHelper.getString("contpreVoucherNum.boundLabelText"));		
        this.contpreVoucherNum.setBoundLabelLength(100);		
        this.contpreVoucherNum.setBoundLabelUnderline(true);		
        this.contpreVoucherNum.setVisible(true);
        // contoffVoucherNum		
        this.contoffVoucherNum.setBoundLabelText(resHelper.getString("contoffVoucherNum.boundLabelText"));		
        this.contoffVoucherNum.setBoundLabelLength(100);		
        this.contoffVoucherNum.setBoundLabelUnderline(true);		
        this.contoffVoucherNum.setVisible(true);
        // chkisRed		
        this.chkisRed.setText(resHelper.getString("chkisRed.text"));		
        this.chkisRed.setHorizontalAlignment(2);
        // contbusinessScenarios		
        this.contbusinessScenarios.setBoundLabelText(resHelper.getString("contbusinessScenarios.boundLabelText"));		
        this.contbusinessScenarios.setBoundLabelLength(100);		
        this.contbusinessScenarios.setBoundLabelUnderline(true);		
        this.contbusinessScenarios.setVisible(false);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contstatus		
        this.contstatus.setBoundLabelText(resHelper.getString("contstatus.boundLabelText"));		
        this.contstatus.setBoundLabelLength(100);		
        this.contstatus.setBoundLabelUnderline(true);		
        this.contstatus.setVisible(true);
        // chkfirstPutPayment		
        this.chkfirstPutPayment.setText(resHelper.getString("chkfirstPutPayment.text"));		
        this.chkfirstPutPayment.setHorizontalAlignment(2);
        // chkisXW		
        this.chkisXW.setText(resHelper.getString("chkisXW.text"));		
        this.chkisXW.setHorizontalAlignment(2);
        // contreceDate		
        this.contreceDate.setBoundLabelText(resHelper.getString("contreceDate.boundLabelText"));		
        this.contreceDate.setBoundLabelLength(100);		
        this.contreceDate.setBoundLabelUnderline(true);		
        this.contreceDate.setVisible(true);
        // conterrorMsg4Voucher		
        this.conterrorMsg4Voucher.setBoundLabelText(resHelper.getString("conterrorMsg4Voucher.boundLabelText"));		
        this.conterrorMsg4Voucher.setBoundLabelLength(100);		
        this.conterrorMsg4Voucher.setBoundLabelUnderline(true);		
        this.conterrorMsg4Voucher.setVisible(true);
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
        this.prmtAuditor.setVisible(false);
        // prmttenant		
        this.prmttenant.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.PSupplierQuery");		
        this.prmttenant.setEditable(true);		
        this.prmttenant.setDisplayFormat("$name$");		
        this.prmttenant.setEditFormat("$number$");		
        this.prmttenant.setCommitFormat("$number$");		
        this.prmttenant.setRequired(false);
        // txttotalAmout		
        this.txttotalAmout.setHorizontalAlignment(2);		
        this.txttotalAmout.setDataType(1);		
        this.txttotalAmout.setSupportedEmpty(true);		
        this.txttotalAmout.setMinimumValue( new java.math.BigDecimal("-1.0E24"));		
        this.txttotalAmout.setMaximumValue( new java.math.BigDecimal("1.0E24"));		
        this.txttotalAmout.setPrecision(4);		
        this.txttotalAmout.setRequired(false);
        // prmtbizNumber		
        this.prmtbizNumber.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtbizNumber.setEditable(true);		
        this.prmtbizNumber.setDisplayFormat("$number$");		
        this.prmtbizNumber.setEditFormat("$number$");		
        this.prmtbizNumber.setCommitFormat("$number$");		
        this.prmtbizNumber.setRequired(false);
        this.prmtbizNumber.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    prmtbizNumber_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // prmtperiod		
        this.prmtperiod.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7PeriodQuery");		
        this.prmtperiod.setEditable(true);		
        this.prmtperiod.setDisplayFormat("$number$");		
        this.prmtperiod.setEditFormat("$number$");		
        this.prmtperiod.setCommitFormat("$number$");		
        this.prmtperiod.setRequired(false);
        // txtpreVoucherNum		
        this.txtpreVoucherNum.setHorizontalAlignment(2);		
        this.txtpreVoucherNum.setMaxLength(255);		
        this.txtpreVoucherNum.setRequired(false);		
        this.txtpreVoucherNum.setEnabled(false);
        // txtoffVoucherNum		
        this.txtoffVoucherNum.setHorizontalAlignment(2);		
        this.txtoffVoucherNum.setMaxLength(255);		
        this.txtoffVoucherNum.setRequired(false);		
        this.txtoffVoucherNum.setEnabled(false);
        // businessScenarios		
        this.businessScenarios.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.BusinessScenariosEnum").toArray());		
        this.businessScenarios.setRequired(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$name$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // status		
        this.status.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.tenantStatus").toArray());		
        this.status.setRequired(false);
        // pkreceDate		
        this.pkreceDate.setRequired(false);		
        this.pkreceDate.setEnabled(false);
        // txterrorMsg4Voucher		
        this.txterrorMsg4Voucher.setVisible(false);		
        this.txterrorMsg4Voucher.setHorizontalAlignment(2);		
        this.txterrorMsg4Voucher.setMaxLength(200);		
        this.txterrorMsg4Voucher.setRequired(false);
        // proVoucher		
        this.proVoucher.setText(resHelper.getString("proVoucher.text"));
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {prmttenant,txttotalAmout,prmtbizNumber,prmtperiod,txtpreVoucherNum,txtoffVoucherNum,chkisRed,kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txtNumber,businessScenarios,prmtcompany,status,chkfirstPutPayment,chkisXW,pkreceDate,txterrorMsg4Voucher,kdtEntrys}));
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
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1013, 629));
        contCreator.setBounds(new Rectangle(440, 524, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(440, 524, 270, 19, 0));
        contCreateTime.setBounds(new Rectangle(730, 524, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(730, 524, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(440, 555, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(440, 555, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(730, 555, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(730, 555, 270, 19, 0));
        contNumber.setBounds(new Rectangle(34, 8, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(34, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(34, 41, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(34, 41, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(259, 586, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(259, 586, 270, 19, 0));
        contAuditor.setBounds(new Rectangle(15, 528, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(15, 528, 270, 19, 0));
        kdtEntrys.setBounds(new Rectangle(12, 142, 991, 370));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.bills.PutPaymentEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, new KDLayout.Constraints(12, 142, 991, 370, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtEntrys_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("payWay","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        conttenant.setBounds(new Rectangle(383, 8, 270, 19));
        this.add(conttenant, new KDLayout.Constraints(383, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalAmout.setBounds(new Rectangle(732, 8, 270, 19));
        this.add(conttotalAmout, new KDLayout.Constraints(732, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contbizNumber.setBounds(new Rectangle(383, 39, 270, 19));
        this.add(contbizNumber, new KDLayout.Constraints(383, 39, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contperiod.setBounds(new Rectangle(732, 39, 270, 19));
        this.add(contperiod, new KDLayout.Constraints(732, 39, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contpreVoucherNum.setBounds(new Rectangle(383, 74, 270, 19));
        this.add(contpreVoucherNum, new KDLayout.Constraints(383, 74, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contoffVoucherNum.setBounds(new Rectangle(732, 74, 270, 19));
        this.add(contoffVoucherNum, new KDLayout.Constraints(732, 74, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        chkisRed.setBounds(new Rectangle(36, 109, 78, 19));
        this.add(chkisRed, new KDLayout.Constraints(36, 109, 78, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbusinessScenarios.setBounds(new Rectangle(713, 582, 270, 19));
        this.add(contbusinessScenarios, new KDLayout.Constraints(713, 582, 270, 19, 0));
        contcompany.setBounds(new Rectangle(36, 74, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(36, 74, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstatus.setBounds(new Rectangle(383, 109, 270, 19));
        this.add(contstatus, new KDLayout.Constraints(383, 109, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkfirstPutPayment.setBounds(new Rectangle(234, 109, 82, 19));
        this.add(chkfirstPutPayment, new KDLayout.Constraints(234, 109, 82, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisXW.setBounds(new Rectangle(120, 109, 98, 19));
        this.add(chkisXW, new KDLayout.Constraints(120, 109, 98, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contreceDate.setBounds(new Rectangle(732, 109, 270, 19));
        this.add(contreceDate, new KDLayout.Constraints(732, 109, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conterrorMsg4Voucher.setBounds(new Rectangle(24, 561, 270, 19));
        this.add(conterrorMsg4Voucher, new KDLayout.Constraints(24, 561, 270, 19, 0));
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
        //conttenant
        conttenant.setBoundEditor(prmttenant);
        //conttotalAmout
        conttotalAmout.setBoundEditor(txttotalAmout);
        //contbizNumber
        contbizNumber.setBoundEditor(prmtbizNumber);
        //contperiod
        contperiod.setBoundEditor(prmtperiod);
        //contpreVoucherNum
        contpreVoucherNum.setBoundEditor(txtpreVoucherNum);
        //contoffVoucherNum
        contoffVoucherNum.setBoundEditor(txtoffVoucherNum);
        //contbusinessScenarios
        contbusinessScenarios.setBoundEditor(businessScenarios);
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contstatus
        contstatus.setBoundEditor(status);
        //contreceDate
        contreceDate.setBoundEditor(pkreceDate);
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
        this.toolBar.add(proVoucher);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtEntrys, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.bills.PutPaymentEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.eBankNumber", String.class, this.kdtEntrys, "eBankNumber.text");
		dataBinder.registerBinding("entrys.supplier", java.lang.Object.class, this.kdtEntrys, "supplier.text");
		dataBinder.registerBinding("entrys.payType", java.lang.Object.class, this.kdtEntrys, "payType.text");
		dataBinder.registerBinding("entrys.bankAccount", java.lang.Object.class, this.kdtEntrys, "bankAccount.text");
		dataBinder.registerBinding("entrys.costType", java.lang.Object.class, this.kdtEntrys, "costType.text");
		dataBinder.registerBinding("entrys.amount", java.math.BigDecimal.class, this.kdtEntrys, "amount.text");
		dataBinder.registerBinding("entrys.sourceSys", String.class, this.kdtEntrys, "sourceSys.text");
		dataBinder.registerBinding("entrys.exportDate", java.util.Date.class, this.kdtEntrys, "exportDate.text");
		dataBinder.registerBinding("entrys.startDate", java.util.Date.class, this.kdtEntrys, "startDate.text");
		dataBinder.registerBinding("entrys.revId", String.class, this.kdtEntrys, "revId.text");
		dataBinder.registerBinding("entrys.planId", String.class, this.kdtEntrys, "planId.text");
		dataBinder.registerBinding("entrys.appId", String.class, this.kdtEntrys, "appId.text");
		dataBinder.registerBinding("entrys.bankDate", java.util.Date.class, this.kdtEntrys, "bankDate.text");
		dataBinder.registerBinding("entrys.payWay", com.kingdee.util.enums.Enum.class, this.kdtEntrys, "payWay.text");
		dataBinder.registerBinding("entrys.issue", String.class, this.kdtEntrys, "issue.text");
		dataBinder.registerBinding("entrys.relativeRevId", String.class, this.kdtEntrys, "relativeRevId.text");
		dataBinder.registerBinding("entrys.mappCostType", java.lang.Object.class, this.kdtEntrys, "mappCostType.text");
		dataBinder.registerBinding("isRed", boolean.class, this.chkisRed, "selected");
		dataBinder.registerBinding("firstPutPayment", boolean.class, this.chkfirstPutPayment, "selected");
		dataBinder.registerBinding("isXW", boolean.class, this.chkisXW, "selected");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("tenant", com.kingdee.eas.basedata.master.cssp.SupplierInfo.class, this.prmttenant, "data");
		dataBinder.registerBinding("totalAmout", java.math.BigDecimal.class, this.txttotalAmout, "value");
		dataBinder.registerBinding("bizNumber", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtbizNumber, "data");
		dataBinder.registerBinding("period", com.kingdee.eas.basedata.assistant.PeriodInfo.class, this.prmtperiod, "data");
		dataBinder.registerBinding("preVoucherNum", String.class, this.txtpreVoucherNum, "text");
		dataBinder.registerBinding("offVoucherNum", String.class, this.txtoffVoucherNum, "text");
		dataBinder.registerBinding("businessScenarios", com.kingdee.eas.custom.businessbills.BusinessScenariosEnum.class, this.businessScenarios, "selectedItem");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("status", com.kingdee.eas.custom.businessbills.tenantStatus.class, this.status, "selectedItem");
		dataBinder.registerBinding("receDate", java.util.Date.class, this.pkreceDate, "value");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.PutPaymentEditUIHandler";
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
        this.prmttenant.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.bills.PutPaymentInfo)ov;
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
		getValidateHelper().registerBindProperty("entrys.eBankNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.supplier", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.payType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bankAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.amount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.sourceSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.exportDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.planId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bankDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.payWay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.relativeRevId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.mappCostType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isRed", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("firstPutPayment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isXW", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenant", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalAmout", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("preVoucherNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("offVoucherNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("businessScenarios", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("status", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("receDate", ValidateHelper.ON_SAVE);    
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
     * output prmtbizNumber_dataChanged method
     */
    protected void prmtbizNumber_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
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
    	sic.add(new SelectorItemInfo("entrys.eBankNumber"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.supplier.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.supplier.id"));
			sic.add(new SelectorItemInfo("entrys.supplier.name"));
        	sic.add(new SelectorItemInfo("entrys.supplier.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.payType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.payType.id"));
			sic.add(new SelectorItemInfo("entrys.payType.name"));
        	sic.add(new SelectorItemInfo("entrys.payType.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.bankAccount.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.bankAccount.id"));
			sic.add(new SelectorItemInfo("entrys.bankAccount.bankSimpleName"));
			sic.add(new SelectorItemInfo("entrys.bankAccount.name"));
        	sic.add(new SelectorItemInfo("entrys.bankAccount.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.costType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.costType.id"));
			sic.add(new SelectorItemInfo("entrys.costType.name"));
        	sic.add(new SelectorItemInfo("entrys.costType.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.amount"));
    	sic.add(new SelectorItemInfo("entrys.sourceSys"));
    	sic.add(new SelectorItemInfo("entrys.exportDate"));
    	sic.add(new SelectorItemInfo("entrys.startDate"));
    	sic.add(new SelectorItemInfo("entrys.revId"));
    	sic.add(new SelectorItemInfo("entrys.planId"));
    	sic.add(new SelectorItemInfo("entrys.appId"));
    	sic.add(new SelectorItemInfo("entrys.bankDate"));
    	sic.add(new SelectorItemInfo("entrys.payWay"));
    	sic.add(new SelectorItemInfo("entrys.issue"));
    	sic.add(new SelectorItemInfo("entrys.relativeRevId"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.mappCostType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.mappCostType.id"));
			sic.add(new SelectorItemInfo("entrys.mappCostType.name"));
        	sic.add(new SelectorItemInfo("entrys.mappCostType.number"));
		}
        sic.add(new SelectorItemInfo("isRed"));
        sic.add(new SelectorItemInfo("firstPutPayment"));
        sic.add(new SelectorItemInfo("isXW"));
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("tenant.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("tenant.id"));
        	sic.add(new SelectorItemInfo("tenant.number"));
        	sic.add(new SelectorItemInfo("tenant.name"));
		}
        sic.add(new SelectorItemInfo("totalAmout"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizNumber.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizNumber.id"));
        	sic.add(new SelectorItemInfo("bizNumber.number"));
        	sic.add(new SelectorItemInfo("bizNumber.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("period.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("period.id"));
        	sic.add(new SelectorItemInfo("period.number"));
		}
        sic.add(new SelectorItemInfo("preVoucherNum"));
        sic.add(new SelectorItemInfo("offVoucherNum"));
        sic.add(new SelectorItemInfo("businessScenarios"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("company.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("company.id"));
        	sic.add(new SelectorItemInfo("company.number"));
        	sic.add(new SelectorItemInfo("company.name"));
		}
        sic.add(new SelectorItemInfo("status"));
        sic.add(new SelectorItemInfo("receDate"));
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
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "PutPaymentEditUI");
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
        return com.kingdee.eas.custom.bills.client.PutPaymentEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.PutPaymentFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.PutPaymentInfo objectValue = new com.kingdee.eas.custom.bills.PutPaymentInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/bills/PutPayment";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.bills.app.PutPaymentQuery");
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
vo.put("status","1");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}