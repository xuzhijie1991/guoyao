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
public abstract class AbstractPayComfirmEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractPayComfirmEditUI.class);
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
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontract;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenant;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalAmount;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisRed;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contexportDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractStatus;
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
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontract;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtbizType;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmttenant;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalAmount;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkexportDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDate;
    protected com.kingdee.bos.ctrl.swing.KDComboBox contractStatus;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkreceDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.eas.custom.bills.PayComfirmInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractPayComfirmEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractPayComfirmEditUI.class.getName());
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
        this.contcontract = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenant = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisRed = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contexportDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractStatus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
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
        this.prmtcontract = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtbizType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmttenant = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txttotalAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkexportDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkstartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.contractStatus = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.pkreceDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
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
        this.contcontract.setName("contcontract");
        this.contbizType.setName("contbizType");
        this.conttenant.setName("conttenant");
        this.conttotalAmount.setName("conttotalAmount");
        this.chkisRed.setName("chkisRed");
        this.contcompany.setName("contcompany");
        this.contexportDate.setName("contexportDate");
        this.contstartDate.setName("contstartDate");
        this.contcontractStatus.setName("contcontractStatus");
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
        this.prmtcontract.setName("prmtcontract");
        this.txtbizType.setName("txtbizType");
        this.prmttenant.setName("prmttenant");
        this.txttotalAmount.setName("txttotalAmount");
        this.prmtcompany.setName("prmtcompany");
        this.pkexportDate.setName("pkexportDate");
        this.pkstartDate.setName("pkstartDate");
        this.contractStatus.setName("contractStatus");
        this.pkreceDate.setName("pkreceDate");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
        // CoreUI		
        this.btnAddNew.setEnabled(false);		
        this.btnAddNew.setVisible(false);		
        this.btnEdit.setEnabled(false);		
        this.btnEdit.setVisible(false);		
        this.btnSave.setEnabled(false);		
        this.btnSave.setVisible(false);		
        this.btnSubmit.setEnabled(false);		
        this.btnSubmit.setVisible(false);		
        this.btnCopy.setEnabled(false);		
        this.btnCopy.setVisible(false);		
        this.btnRemove.setEnabled(false);		
        this.btnRemove.setVisible(false);		
        this.btnPrint.setEnabled(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setEnabled(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemAddNew.setEnabled(false);		
        this.menuItemAddNew.setVisible(false);		
        this.menuItemSave.setEnabled(false);		
        this.menuItemSave.setVisible(false);		
        this.menuItemCopy.setEnabled(false);		
        this.menuItemCopy.setVisible(false);		
        this.btnAttachment.setEnabled(false);		
        this.btnAttachment.setVisible(false);		
        this.menuItemEdit.setEnabled(false);		
        this.menuItemEdit.setVisible(false);		
        this.menuItemRemove.setEnabled(false);		
        this.menuItemRemove.setVisible(false);		
        this.MenuItemAttachment.setVisible(false);		
        this.MenuItemAttachment.setEnabled(false);		
        this.btnTraceUp.setVisible(false);		
        this.btnTraceDown.setVisible(false);		
        this.btnWorkFlowG.setEnabled(false);		
        this.btnWorkFlowG.setVisible(false);		
        this.btnCreateFrom.setEnabled(false);		
        this.btnCreateFrom.setVisible(false);		
        this.btnCreateTo.setVisible(true);		
        this.btnAddLine.setVisible(false);		
        this.btnCopyLine.setVisible(false);		
        this.btnInsertLine.setVisible(false);		
        this.btnRemoveLine.setVisible(false);		
        this.btnAuditResult.setVisible(false);		
        this.btnAuditResult.setEnabled(false);		
        this.btnMultiapprove.setEnabled(false);		
        this.btnMultiapprove.setVisible(false);		
        this.btnNextPerson.setEnabled(false);		
        this.btnNextPerson.setVisible(false);		
        this.separator1.setVisible(false);		
        this.menuItemCreateFrom.setVisible(false);		
        this.menuItemCreateFrom.setEnabled(false);		
        this.menuItemCreateTo.setVisible(true);		
        this.menuItemCopyFrom.setEnabled(false);		
        this.menuItemCopyFrom.setVisible(false);		
        this.separator3.setVisible(false);		
        this.menuItemTraceUp.setVisible(false);		
        this.menuItemTraceDown.setVisible(false);		
        this.menuTable1.setVisible(false);		
        this.menuItemAddLine.setVisible(false);		
        this.menuItemCopyLine.setVisible(false);		
        this.menuItemInsertLine.setVisible(false);		
        this.menuItemRemoveLine.setVisible(false);		
        this.menuWorkflow.setEnabled(false);		
        this.menuWorkflow.setVisible(false);		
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
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol1\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol6\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol9\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol11\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol12\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol13\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol14\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol15\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol17\"><c:Protection hidden=\"true\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"payId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"planId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"relativePayId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"revDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"contractNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"issue\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"feeType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"payFund\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"isRed\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"revObject\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"amount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"revBank\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /><t:Column t:key=\"revAccount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol13\" /><t:Column t:key=\"revAccountNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol14\" /><t:Column t:key=\"bankAccount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol15\" /><t:Column t:key=\"bankAccountName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"sourceSys\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol17\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{payId}</t:Cell><t:Cell>$Resource{planId}</t:Cell><t:Cell>$Resource{relativePayId}</t:Cell><t:Cell>$Resource{revDate}</t:Cell><t:Cell>$Resource{contractNumber}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{feeType}</t:Cell><t:Cell>$Resource{payFund}</t:Cell><t:Cell>$Resource{isRed}</t:Cell><t:Cell>$Resource{revObject}</t:Cell><t:Cell>$Resource{amount}</t:Cell><t:Cell>$Resource{revBank}</t:Cell><t:Cell>$Resource{revAccount}</t:Cell><t:Cell>$Resource{revAccountNumber}</t:Cell><t:Cell>$Resource{bankAccount}</t:Cell><t:Cell>$Resource{bankAccountName}</t:Cell><t:Cell>$Resource{sourceSys}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));

                this.kdtEntrys.putBindContents("editData",new String[] {"id","payId","planId","relativePayId","revDate","contractNumber","issue","feeType","payFund","isRed","revObject","amount","revBank","revAccount","revAccountNumber","bankAccount","bankAccountName","sourceSys"});


        this.kdtEntrys.checkParsed();
        KDTextField kdtEntrys_payId_TextField = new KDTextField();
        kdtEntrys_payId_TextField.setName("kdtEntrys_payId_TextField");
        kdtEntrys_payId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_payId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_payId_TextField);
        this.kdtEntrys.getColumn("payId").setEditor(kdtEntrys_payId_CellEditor);
        KDTextField kdtEntrys_planId_TextField = new KDTextField();
        kdtEntrys_planId_TextField.setName("kdtEntrys_planId_TextField");
        kdtEntrys_planId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_planId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_planId_TextField);
        this.kdtEntrys.getColumn("planId").setEditor(kdtEntrys_planId_CellEditor);
        KDTextField kdtEntrys_relativePayId_TextField = new KDTextField();
        kdtEntrys_relativePayId_TextField.setName("kdtEntrys_relativePayId_TextField");
        kdtEntrys_relativePayId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_relativePayId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_relativePayId_TextField);
        this.kdtEntrys.getColumn("relativePayId").setEditor(kdtEntrys_relativePayId_CellEditor);
        KDDatePicker kdtEntrys_revDate_DatePicker = new KDDatePicker();
        kdtEntrys_revDate_DatePicker.setName("kdtEntrys_revDate_DatePicker");
        kdtEntrys_revDate_DatePicker.setVisible(true);
        kdtEntrys_revDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_revDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revDate_DatePicker);
        this.kdtEntrys.getColumn("revDate").setEditor(kdtEntrys_revDate_CellEditor);
        KDTextField kdtEntrys_contractNumber_TextField = new KDTextField();
        kdtEntrys_contractNumber_TextField.setName("kdtEntrys_contractNumber_TextField");
        kdtEntrys_contractNumber_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_contractNumber_CellEditor = new KDTDefaultCellEditor(kdtEntrys_contractNumber_TextField);
        this.kdtEntrys.getColumn("contractNumber").setEditor(kdtEntrys_contractNumber_CellEditor);
        KDTextField kdtEntrys_issue_TextField = new KDTextField();
        kdtEntrys_issue_TextField.setName("kdtEntrys_issue_TextField");
        kdtEntrys_issue_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_issue_CellEditor = new KDTDefaultCellEditor(kdtEntrys_issue_TextField);
        this.kdtEntrys.getColumn("issue").setEditor(kdtEntrys_issue_CellEditor);
        final KDBizPromptBox kdtEntrys_feeType_PromptBox = new KDBizPromptBox();
        kdtEntrys_feeType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtEntrys_feeType_PromptBox.setVisible(true);
        kdtEntrys_feeType_PromptBox.setEditable(true);
        kdtEntrys_feeType_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_feeType_PromptBox.setEditFormat("$number$");
        kdtEntrys_feeType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_feeType_CellEditor = new KDTDefaultCellEditor(kdtEntrys_feeType_PromptBox);
        this.kdtEntrys.getColumn("feeType").setEditor(kdtEntrys_feeType_CellEditor);
        ObjectValueRender kdtEntrys_feeType_OVR = new ObjectValueRender();
        kdtEntrys_feeType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("feeType").setRenderer(kdtEntrys_feeType_OVR);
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
        KDCheckBox kdtEntrys_isRed_CheckBox = new KDCheckBox();
        kdtEntrys_isRed_CheckBox.setName("kdtEntrys_isRed_CheckBox");
        KDTDefaultCellEditor kdtEntrys_isRed_CellEditor = new KDTDefaultCellEditor(kdtEntrys_isRed_CheckBox);
        this.kdtEntrys.getColumn("isRed").setEditor(kdtEntrys_isRed_CellEditor);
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
        KDFormattedTextField kdtEntrys_amount_TextField = new KDFormattedTextField();
        kdtEntrys_amount_TextField.setName("kdtEntrys_amount_TextField");
        kdtEntrys_amount_TextField.setVisible(true);
        kdtEntrys_amount_TextField.setEditable(true);
        kdtEntrys_amount_TextField.setHorizontalAlignment(2);
        kdtEntrys_amount_TextField.setDataType(1);
        	kdtEntrys_amount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_amount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_amount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_amount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_amount_TextField);
        this.kdtEntrys.getColumn("amount").setEditor(kdtEntrys_amount_CellEditor);
        KDTextField kdtEntrys_revBank_TextField = new KDTextField();
        kdtEntrys_revBank_TextField.setName("kdtEntrys_revBank_TextField");
        kdtEntrys_revBank_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_revBank_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revBank_TextField);
        this.kdtEntrys.getColumn("revBank").setEditor(kdtEntrys_revBank_CellEditor);
        KDTextField kdtEntrys_revAccount_TextField = new KDTextField();
        kdtEntrys_revAccount_TextField.setName("kdtEntrys_revAccount_TextField");
        kdtEntrys_revAccount_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_revAccount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revAccount_TextField);
        this.kdtEntrys.getColumn("revAccount").setEditor(kdtEntrys_revAccount_CellEditor);
        KDTextField kdtEntrys_revAccountNumber_TextField = new KDTextField();
        kdtEntrys_revAccountNumber_TextField.setName("kdtEntrys_revAccountNumber_TextField");
        kdtEntrys_revAccountNumber_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_revAccountNumber_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revAccountNumber_TextField);
        this.kdtEntrys.getColumn("revAccountNumber").setEditor(kdtEntrys_revAccountNumber_CellEditor);
        KDTextField kdtEntrys_bankAccount_TextField = new KDTextField();
        kdtEntrys_bankAccount_TextField.setName("kdtEntrys_bankAccount_TextField");
        kdtEntrys_bankAccount_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_bankAccount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bankAccount_TextField);
        this.kdtEntrys.getColumn("bankAccount").setEditor(kdtEntrys_bankAccount_CellEditor);
        final KDBizPromptBox kdtEntrys_bankAccountName_PromptBox = new KDBizPromptBox();
        kdtEntrys_bankAccountName_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.BankAccountQuery");
        kdtEntrys_bankAccountName_PromptBox.setVisible(true);
        kdtEntrys_bankAccountName_PromptBox.setEditable(true);
        kdtEntrys_bankAccountName_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_bankAccountName_PromptBox.setEditFormat("$number$");
        kdtEntrys_bankAccountName_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_bankAccountName_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bankAccountName_PromptBox);
        this.kdtEntrys.getColumn("bankAccountName").setEditor(kdtEntrys_bankAccountName_CellEditor);
        ObjectValueRender kdtEntrys_bankAccountName_OVR = new ObjectValueRender();
        kdtEntrys_bankAccountName_OVR.setFormat(new BizDataFormat("$bankSimpleName$"));
        this.kdtEntrys.getColumn("bankAccountName").setRenderer(kdtEntrys_bankAccountName_OVR);
        KDTextField kdtEntrys_sourceSys_TextField = new KDTextField();
        kdtEntrys_sourceSys_TextField.setName("kdtEntrys_sourceSys_TextField");
        kdtEntrys_sourceSys_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_sourceSys_CellEditor = new KDTDefaultCellEditor(kdtEntrys_sourceSys_TextField);
        this.kdtEntrys.getColumn("sourceSys").setEditor(kdtEntrys_sourceSys_CellEditor);
        // contcontract		
        this.contcontract.setBoundLabelText(resHelper.getString("contcontract.boundLabelText"));		
        this.contcontract.setBoundLabelLength(100);		
        this.contcontract.setBoundLabelUnderline(true);		
        this.contcontract.setVisible(true);
        // contbizType		
        this.contbizType.setBoundLabelText(resHelper.getString("contbizType.boundLabelText"));		
        this.contbizType.setBoundLabelLength(100);		
        this.contbizType.setBoundLabelUnderline(true);		
        this.contbizType.setVisible(true);		
        this.contbizType.setEnabled(false);
        // conttenant		
        this.conttenant.setBoundLabelText(resHelper.getString("conttenant.boundLabelText"));		
        this.conttenant.setBoundLabelLength(100);		
        this.conttenant.setBoundLabelUnderline(true);		
        this.conttenant.setVisible(true);
        // conttotalAmount		
        this.conttotalAmount.setBoundLabelText(resHelper.getString("conttotalAmount.boundLabelText"));		
        this.conttotalAmount.setBoundLabelLength(100);		
        this.conttotalAmount.setBoundLabelUnderline(true);		
        this.conttotalAmount.setVisible(true);
        // chkisRed		
        this.chkisRed.setText(resHelper.getString("chkisRed.text"));		
        this.chkisRed.setHorizontalAlignment(2);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(false);
        // contexportDate		
        this.contexportDate.setBoundLabelText(resHelper.getString("contexportDate.boundLabelText"));		
        this.contexportDate.setBoundLabelLength(100);		
        this.contexportDate.setBoundLabelUnderline(true);		
        this.contexportDate.setVisible(true);
        // contstartDate		
        this.contstartDate.setBoundLabelText(resHelper.getString("contstartDate.boundLabelText"));		
        this.contstartDate.setBoundLabelLength(100);		
        this.contstartDate.setBoundLabelUnderline(true);		
        this.contstartDate.setVisible(true);
        // contcontractStatus		
        this.contcontractStatus.setBoundLabelText(resHelper.getString("contcontractStatus.boundLabelText"));		
        this.contcontractStatus.setBoundLabelLength(100);		
        this.contcontractStatus.setBoundLabelUnderline(true);		
        this.contcontractStatus.setVisible(true);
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
        // prmtcontract		
        this.prmtcontract.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtcontract.setEditable(true);		
        this.prmtcontract.setDisplayFormat("$number$");		
        this.prmtcontract.setEditFormat("$number$");		
        this.prmtcontract.setCommitFormat("$number$");		
        this.prmtcontract.setRequired(false);
        prmtcontract.addDataChangeListener(new DataChangeListener() {
		public void dataChanged(DataChangeEvent e) {
			try {
				prmtcontract_Changed();
			}
			catch (Exception exc) {
				handUIException(exc);
			}
		}
	});

        // txtbizType		
        this.txtbizType.setVisible(true);		
        this.txtbizType.setHorizontalAlignment(2);		
        this.txtbizType.setMaxLength(80);		
        this.txtbizType.setRequired(false);		
        this.txtbizType.setEnabled(false);
        // prmttenant		
        this.prmttenant.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");		
        this.prmttenant.setEditable(true);		
        this.prmttenant.setDisplayFormat("$name$");		
        this.prmttenant.setEditFormat("$number$");		
        this.prmttenant.setCommitFormat("$number$");		
        this.prmttenant.setRequired(false);
        // txttotalAmount		
        this.txttotalAmount.setHorizontalAlignment(2);		
        this.txttotalAmount.setDataType(1);		
        this.txttotalAmount.setSupportedEmpty(true);		
        this.txttotalAmount.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalAmount.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalAmount.setPrecision(2);		
        this.txttotalAmount.setRequired(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setVisible(false);		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$name$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // pkexportDate		
        this.pkexportDate.setRequired(false);
        // pkstartDate		
        this.pkstartDate.setRequired(false);
        // contractStatus		
        this.contractStatus.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.tenantStatus").toArray());		
        this.contractStatus.setRequired(false);
        // pkreceDate		
        this.pkreceDate.setRequired(false);		
        this.pkreceDate.setEnabled(false);
        // txterrorMsg4Voucher		
        this.txterrorMsg4Voucher.setVisible(false);		
        this.txterrorMsg4Voucher.setHorizontalAlignment(2);		
        this.txterrorMsg4Voucher.setMaxLength(200);		
        this.txterrorMsg4Voucher.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtNumber,pkBizDate,txtDescription,prmtAuditor,prmtCreator,kDDateCreateTime,prmtLastUpdateUser,kDDateLastUpdateTime,prmtcontract,txtbizType,prmttenant,txttotalAmount,chkisRed,prmtcompany,pkexportDate,pkstartDate,contractStatus,pkreceDate,txterrorMsg4Voucher,kdtEntrys}));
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
        contCreator.setBounds(new Rectangle(932, 234, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(932, 234, 270, 19, 0));
        contCreateTime.setBounds(new Rectangle(915, 323, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(915, 323, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(915, 270, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(915, 270, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(911, 342, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(911, 342, 270, 19, 0));
        contNumber.setBounds(new Rectangle(15, 10, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(15, 10, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(15, 37, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(15, 37, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(895, 80, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(895, 80, 270, 19, 0));
        contAuditor.setBounds(new Rectangle(921, 198, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(921, 198, 270, 19, 0));
        kdtEntrys.setBounds(new Rectangle(7, 119, 991, 499));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.bills.PayComfirmEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, new KDLayout.Constraints(7, 119, 991, 499, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        contcontract.setBounds(new Rectangle(339, 10, 270, 19));
        this.add(contcontract, new KDLayout.Constraints(339, 10, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizType.setBounds(new Rectangle(663, 10, 270, 19));
        this.add(contbizType, new KDLayout.Constraints(663, 10, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttenant.setBounds(new Rectangle(339, 37, 270, 19));
        this.add(conttenant, new KDLayout.Constraints(339, 37, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalAmount.setBounds(new Rectangle(663, 37, 270, 19));
        this.add(conttotalAmount, new KDLayout.Constraints(663, 37, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisRed.setBounds(new Rectangle(897, 135, 270, 19));
        this.add(chkisRed, new KDLayout.Constraints(897, 135, 270, 19, 0));
        contcompany.setBounds(new Rectangle(943, 25, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(943, 25, 270, 19, 0));
        contexportDate.setBounds(new Rectangle(663, 65, 270, 19));
        this.add(contexportDate, new KDLayout.Constraints(663, 65, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contstartDate.setBounds(new Rectangle(339, 65, 270, 19));
        this.add(contstartDate, new KDLayout.Constraints(339, 65, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontractStatus.setBounds(new Rectangle(15, 65, 270, 19));
        this.add(contcontractStatus, new KDLayout.Constraints(15, 65, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contreceDate.setBounds(new Rectangle(15, 92, 270, 19));
        this.add(contreceDate, new KDLayout.Constraints(15, 92, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conterrorMsg4Voucher.setBounds(new Rectangle(339, 92, 270, 19));
        this.add(conterrorMsg4Voucher, new KDLayout.Constraints(339, 92, 270, 19, 0));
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
        //contcontract
        contcontract.setBoundEditor(prmtcontract);
        //contbizType
        contbizType.setBoundEditor(txtbizType);
        //conttenant
        conttenant.setBoundEditor(prmttenant);
        //conttotalAmount
        conttotalAmount.setBoundEditor(txttotalAmount);
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contexportDate
        contexportDate.setBoundEditor(pkexportDate);
        //contstartDate
        contstartDate.setBoundEditor(pkstartDate);
        //contcontractStatus
        contcontractStatus.setBoundEditor(contractStatus);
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


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtEntrys, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.bills.PayComfirmEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.payId", String.class, this.kdtEntrys, "payId.text");
		dataBinder.registerBinding("entrys.planId", String.class, this.kdtEntrys, "planId.text");
		dataBinder.registerBinding("entrys.relativePayId", String.class, this.kdtEntrys, "relativePayId.text");
		dataBinder.registerBinding("entrys.revDate", java.util.Date.class, this.kdtEntrys, "revDate.text");
		dataBinder.registerBinding("entrys.contractNumber", String.class, this.kdtEntrys, "contractNumber.text");
		dataBinder.registerBinding("entrys.issue", String.class, this.kdtEntrys, "issue.text");
		dataBinder.registerBinding("entrys.feeType", java.lang.Object.class, this.kdtEntrys, "feeType.text");
		dataBinder.registerBinding("entrys.isRed", boolean.class, this.kdtEntrys, "isRed.text");
		dataBinder.registerBinding("entrys.revObject", java.lang.Object.class, this.kdtEntrys, "revObject.text");
		dataBinder.registerBinding("entrys.amount", java.math.BigDecimal.class, this.kdtEntrys, "amount.text");
		dataBinder.registerBinding("entrys.revBank", String.class, this.kdtEntrys, "revBank.text");
		dataBinder.registerBinding("entrys.revAccount", String.class, this.kdtEntrys, "revAccount.text");
		dataBinder.registerBinding("entrys.revAccountNumber", String.class, this.kdtEntrys, "revAccountNumber.text");
		dataBinder.registerBinding("entrys.sourceSys", String.class, this.kdtEntrys, "sourceSys.text");
		dataBinder.registerBinding("entrys.bankAccount", String.class, this.kdtEntrys, "bankAccount.text");
		dataBinder.registerBinding("entrys.payFund", java.lang.Object.class, this.kdtEntrys, "payFund.text");
		dataBinder.registerBinding("entrys.bankAccountName", java.lang.Object.class, this.kdtEntrys, "bankAccountName.text");
		dataBinder.registerBinding("isRed", boolean.class, this.chkisRed, "selected");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("contract", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontract, "data");
		dataBinder.registerBinding("contract.tenBizType", com.kingdee.eas.custom.basedata.TenBizTypeInfo.class, this.txtbizType, "text");
		dataBinder.registerBinding("tenant", com.kingdee.eas.basedata.master.cssp.CustomerInfo.class, this.prmttenant, "data");
		dataBinder.registerBinding("totalAmount", java.math.BigDecimal.class, this.txttotalAmount, "value");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("exportDate", java.util.Date.class, this.pkexportDate, "value");
		dataBinder.registerBinding("startDate", java.util.Date.class, this.pkstartDate, "value");
		dataBinder.registerBinding("contractStatus", com.kingdee.eas.custom.businessbills.tenantStatus.class, this.contractStatus, "selectedItem");
		dataBinder.registerBinding("receDate", java.util.Date.class, this.pkreceDate, "value");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.PayComfirmEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.bills.PayComfirmInfo)ov;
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
		getValidateHelper().registerBindProperty("entrys.payId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.planId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.relativePayId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.contractNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.feeType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.isRed", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revObject", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.amount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revBank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revAccountNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.sourceSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bankAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.payFund", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bankAccountName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isRed", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contract", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contract.tenBizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenant", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("exportDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractStatus", ValidateHelper.ON_SAVE);    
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
     * output prmtcontract_Changed() method
     */
    public void prmtcontract_Changed() throws Exception
    {
        System.out.println("prmtcontract_Changed() Function is executed!");
            txtbizType.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"tenBizType.name")));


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
    	sic.add(new SelectorItemInfo("entrys.payId"));
    	sic.add(new SelectorItemInfo("entrys.planId"));
    	sic.add(new SelectorItemInfo("entrys.relativePayId"));
    	sic.add(new SelectorItemInfo("entrys.revDate"));
    	sic.add(new SelectorItemInfo("entrys.contractNumber"));
    	sic.add(new SelectorItemInfo("entrys.issue"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.feeType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.feeType.id"));
			sic.add(new SelectorItemInfo("entrys.feeType.name"));
        	sic.add(new SelectorItemInfo("entrys.feeType.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.isRed"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.revObject.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.revObject.id"));
			sic.add(new SelectorItemInfo("entrys.revObject.name"));
        	sic.add(new SelectorItemInfo("entrys.revObject.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.amount"));
    	sic.add(new SelectorItemInfo("entrys.revBank"));
    	sic.add(new SelectorItemInfo("entrys.revAccount"));
    	sic.add(new SelectorItemInfo("entrys.revAccountNumber"));
    	sic.add(new SelectorItemInfo("entrys.sourceSys"));
    	sic.add(new SelectorItemInfo("entrys.bankAccount"));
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
			sic.add(new SelectorItemInfo("entrys.bankAccountName.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.bankAccountName.id"));
			sic.add(new SelectorItemInfo("entrys.bankAccountName.bankSimpleName"));
			sic.add(new SelectorItemInfo("entrys.bankAccountName.name"));
        	sic.add(new SelectorItemInfo("entrys.bankAccountName.number"));
		}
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("contract.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("contract.id"));
        	sic.add(new SelectorItemInfo("contract.number"));
        	sic.add(new SelectorItemInfo("contract.name"));
		}
        sic.add(new SelectorItemInfo("contract.tenBizType"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("tenant.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("tenant.id"));
        	sic.add(new SelectorItemInfo("tenant.number"));
        	sic.add(new SelectorItemInfo("tenant.name"));
		}
        sic.add(new SelectorItemInfo("totalAmount"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("company.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("company.id"));
        	sic.add(new SelectorItemInfo("company.number"));
        	sic.add(new SelectorItemInfo("company.name"));
		}
        sic.add(new SelectorItemInfo("exportDate"));
        sic.add(new SelectorItemInfo("startDate"));
        sic.add(new SelectorItemInfo("contractStatus"));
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
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "PayComfirmEditUI");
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
        return com.kingdee.eas.custom.bills.client.PayComfirmEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.PayComfirmFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.PayComfirmInfo objectValue = new com.kingdee.eas.custom.bills.PayComfirmInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/bills/PayComfirm";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.bills.app.PayComfirmQuery");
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
		vo.put("contractStatus","1");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}