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
public abstract class AbstractIncomeSummaryEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractIncomeSummaryEditUI.class);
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
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenant;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contincomeType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepartureDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstatus;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnoTaxAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdifference;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdistributionSum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartMonth;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendMonth;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contremark;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmttenant;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizType;
    protected com.kingdee.bos.ctrl.swing.KDComboBox incomeType;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkdepartureDate;
    protected com.kingdee.bos.ctrl.swing.KDComboBox status;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnoTaxAmount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtadjustAmount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtdifference;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtdistributionSum;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtstartMonth;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtendMonth;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtremark;
    protected com.kingdee.eas.custom.bills.IncomeSummaryInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractIncomeSummaryEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractIncomeSummaryEditUI.class.getName());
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
        this.contbizNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenant = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contincomeType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepartureDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstatus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnoTaxAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdifference = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdistributionSum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartMonth = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendMonth = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contremark = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtbizNumber = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmttenant = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtbizType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.incomeType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.pkstartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkdepartureDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.status = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtnoTaxAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtadjustAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdifference = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdistributionSum = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtstartMonth = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtendMonth = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtremark = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.kdtEntrys.setName("kdtEntrys");
        this.contbizNumber.setName("contbizNumber");
        this.conttenant.setName("conttenant");
        this.contcompany.setName("contcompany");
        this.contbizType.setName("contbizType");
        this.contincomeType.setName("contincomeType");
        this.contstartDate.setName("contstartDate");
        this.contdepartureDate.setName("contdepartureDate");
        this.contstatus.setName("contstatus");
        this.contnoTaxAmount.setName("contnoTaxAmount");
        this.contadjustAmount.setName("contadjustAmount");
        this.contdifference.setName("contdifference");
        this.contdistributionSum.setName("contdistributionSum");
        this.contstartMonth.setName("contstartMonth");
        this.contendMonth.setName("contendMonth");
        this.contremark.setName("contremark");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.prmtbizNumber.setName("prmtbizNumber");
        this.prmttenant.setName("prmttenant");
        this.prmtcompany.setName("prmtcompany");
        this.prmtbizType.setName("prmtbizType");
        this.incomeType.setName("incomeType");
        this.pkstartDate.setName("pkstartDate");
        this.pkdepartureDate.setName("pkdepartureDate");
        this.status.setName("status");
        this.txtnoTaxAmount.setName("txtnoTaxAmount");
        this.txtadjustAmount.setName("txtadjustAmount");
        this.txtdifference.setName("txtdifference");
        this.txtdistributionSum.setName("txtdistributionSum");
        this.txtstartMonth.setName("txtstartMonth");
        this.txtendMonth.setName("txtendMonth");
        this.txtremark.setName("txtremark");
        // CoreUI		
        this.btnAddNew.setVisible(false);		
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
        this.contNumber.setVisible(false);
        // contBizDate		
        this.contBizDate.setBoundLabelText(resHelper.getString("contBizDate.boundLabelText"));		
        this.contBizDate.setBoundLabelLength(100);		
        this.contBizDate.setBoundLabelUnderline(true);		
        this.contBizDate.setBoundLabelAlignment(7);		
        this.contBizDate.setVisible(false);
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
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol8\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"bizType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"incomeType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"startDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"departureDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"status\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"noTaxAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"adjustAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"differences\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"distributionSum\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{bizType}</t:Cell><t:Cell>$Resource{incomeType}</t:Cell><t:Cell>$Resource{startDate}</t:Cell><t:Cell>$Resource{departureDate}</t:Cell><t:Cell>$Resource{status}</t:Cell><t:Cell>$Resource{noTaxAmount}</t:Cell><t:Cell>$Resource{adjustAmount}</t:Cell><t:Cell>$Resource{differences}</t:Cell><t:Cell>$Resource{distributionSum}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));		
        this.kdtEntrys.setVisible(false);

                this.kdtEntrys.putBindContents("editData",new String[] {"id","bizType","incomeType","startDate","departureDate","status","noTaxAmount","adjustAmount","differences","distributionSum"});


        this.kdtEntrys.checkParsed();
        final KDBizPromptBox kdtEntrys_bizType_PromptBox = new KDBizPromptBox();
        kdtEntrys_bizType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenantBizTypeQuery");
        kdtEntrys_bizType_PromptBox.setVisible(true);
        kdtEntrys_bizType_PromptBox.setEditable(true);
        kdtEntrys_bizType_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_bizType_PromptBox.setEditFormat("$number$");
        kdtEntrys_bizType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_bizType_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bizType_PromptBox);
        this.kdtEntrys.getColumn("bizType").setEditor(kdtEntrys_bizType_CellEditor);
        ObjectValueRender kdtEntrys_bizType_OVR = new ObjectValueRender();
        kdtEntrys_bizType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("bizType").setRenderer(kdtEntrys_bizType_OVR);
        KDComboBox kdtEntrys_incomeType_ComboBox = new KDComboBox();
        kdtEntrys_incomeType_ComboBox.setName("kdtEntrys_incomeType_ComboBox");
        kdtEntrys_incomeType_ComboBox.setVisible(true);
        kdtEntrys_incomeType_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.incomeType").toArray());
        KDTDefaultCellEditor kdtEntrys_incomeType_CellEditor = new KDTDefaultCellEditor(kdtEntrys_incomeType_ComboBox);
        this.kdtEntrys.getColumn("incomeType").setEditor(kdtEntrys_incomeType_CellEditor);
        KDDatePicker kdtEntrys_startDate_DatePicker = new KDDatePicker();
        kdtEntrys_startDate_DatePicker.setName("kdtEntrys_startDate_DatePicker");
        kdtEntrys_startDate_DatePicker.setVisible(true);
        kdtEntrys_startDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_startDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_startDate_DatePicker);
        this.kdtEntrys.getColumn("startDate").setEditor(kdtEntrys_startDate_CellEditor);
        KDDatePicker kdtEntrys_departureDate_DatePicker = new KDDatePicker();
        kdtEntrys_departureDate_DatePicker.setName("kdtEntrys_departureDate_DatePicker");
        kdtEntrys_departureDate_DatePicker.setVisible(true);
        kdtEntrys_departureDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_departureDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_departureDate_DatePicker);
        this.kdtEntrys.getColumn("departureDate").setEditor(kdtEntrys_departureDate_CellEditor);
        KDComboBox kdtEntrys_status_ComboBox = new KDComboBox();
        kdtEntrys_status_ComboBox.setName("kdtEntrys_status_ComboBox");
        kdtEntrys_status_ComboBox.setVisible(true);
        kdtEntrys_status_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.interestState").toArray());
        KDTDefaultCellEditor kdtEntrys_status_CellEditor = new KDTDefaultCellEditor(kdtEntrys_status_ComboBox);
        this.kdtEntrys.getColumn("status").setEditor(kdtEntrys_status_CellEditor);
        KDFormattedTextField kdtEntrys_noTaxAmount_TextField = new KDFormattedTextField();
        kdtEntrys_noTaxAmount_TextField.setName("kdtEntrys_noTaxAmount_TextField");
        kdtEntrys_noTaxAmount_TextField.setVisible(true);
        kdtEntrys_noTaxAmount_TextField.setEditable(true);
        kdtEntrys_noTaxAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_noTaxAmount_TextField.setDataType(1);
        	kdtEntrys_noTaxAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_noTaxAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_noTaxAmount_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_noTaxAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_noTaxAmount_TextField);
        this.kdtEntrys.getColumn("noTaxAmount").setEditor(kdtEntrys_noTaxAmount_CellEditor);
        KDFormattedTextField kdtEntrys_adjustAmount_TextField = new KDFormattedTextField();
        kdtEntrys_adjustAmount_TextField.setName("kdtEntrys_adjustAmount_TextField");
        kdtEntrys_adjustAmount_TextField.setVisible(true);
        kdtEntrys_adjustAmount_TextField.setEditable(true);
        kdtEntrys_adjustAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_adjustAmount_TextField.setDataType(1);
        	kdtEntrys_adjustAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_adjustAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_adjustAmount_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_adjustAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_adjustAmount_TextField);
        this.kdtEntrys.getColumn("adjustAmount").setEditor(kdtEntrys_adjustAmount_CellEditor);
        KDFormattedTextField kdtEntrys_differences_TextField = new KDFormattedTextField();
        kdtEntrys_differences_TextField.setName("kdtEntrys_differences_TextField");
        kdtEntrys_differences_TextField.setVisible(true);
        kdtEntrys_differences_TextField.setEditable(true);
        kdtEntrys_differences_TextField.setHorizontalAlignment(2);
        kdtEntrys_differences_TextField.setDataType(1);
        	kdtEntrys_differences_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_differences_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_differences_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_differences_CellEditor = new KDTDefaultCellEditor(kdtEntrys_differences_TextField);
        this.kdtEntrys.getColumn("differences").setEditor(kdtEntrys_differences_CellEditor);
        KDFormattedTextField kdtEntrys_distributionSum_TextField = new KDFormattedTextField();
        kdtEntrys_distributionSum_TextField.setName("kdtEntrys_distributionSum_TextField");
        kdtEntrys_distributionSum_TextField.setVisible(true);
        kdtEntrys_distributionSum_TextField.setEditable(true);
        kdtEntrys_distributionSum_TextField.setHorizontalAlignment(2);
        kdtEntrys_distributionSum_TextField.setDataType(1);
        	kdtEntrys_distributionSum_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_distributionSum_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_distributionSum_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_distributionSum_CellEditor = new KDTDefaultCellEditor(kdtEntrys_distributionSum_TextField);
        this.kdtEntrys.getColumn("distributionSum").setEditor(kdtEntrys_distributionSum_CellEditor);
        // contbizNumber		
        this.contbizNumber.setBoundLabelText(resHelper.getString("contbizNumber.boundLabelText"));		
        this.contbizNumber.setBoundLabelLength(100);		
        this.contbizNumber.setBoundLabelUnderline(true);		
        this.contbizNumber.setVisible(true);
        // conttenant		
        this.conttenant.setBoundLabelText(resHelper.getString("conttenant.boundLabelText"));		
        this.conttenant.setBoundLabelLength(100);		
        this.conttenant.setBoundLabelUnderline(true);		
        this.conttenant.setVisible(true);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contbizType		
        this.contbizType.setBoundLabelText(resHelper.getString("contbizType.boundLabelText"));		
        this.contbizType.setBoundLabelLength(100);		
        this.contbizType.setBoundLabelUnderline(true);		
        this.contbizType.setVisible(true);
        // contincomeType		
        this.contincomeType.setBoundLabelText(resHelper.getString("contincomeType.boundLabelText"));		
        this.contincomeType.setBoundLabelLength(100);		
        this.contincomeType.setBoundLabelUnderline(true);		
        this.contincomeType.setVisible(true);
        // contstartDate		
        this.contstartDate.setBoundLabelText(resHelper.getString("contstartDate.boundLabelText"));		
        this.contstartDate.setBoundLabelLength(100);		
        this.contstartDate.setBoundLabelUnderline(true);		
        this.contstartDate.setVisible(true);
        // contdepartureDate		
        this.contdepartureDate.setBoundLabelText(resHelper.getString("contdepartureDate.boundLabelText"));		
        this.contdepartureDate.setBoundLabelLength(100);		
        this.contdepartureDate.setBoundLabelUnderline(true);		
        this.contdepartureDate.setVisible(true);
        // contstatus		
        this.contstatus.setBoundLabelText(resHelper.getString("contstatus.boundLabelText"));		
        this.contstatus.setBoundLabelLength(100);		
        this.contstatus.setBoundLabelUnderline(true);		
        this.contstatus.setVisible(true);
        // contnoTaxAmount		
        this.contnoTaxAmount.setBoundLabelText(resHelper.getString("contnoTaxAmount.boundLabelText"));		
        this.contnoTaxAmount.setBoundLabelLength(100);		
        this.contnoTaxAmount.setBoundLabelUnderline(true);		
        this.contnoTaxAmount.setVisible(true);
        // contadjustAmount		
        this.contadjustAmount.setBoundLabelText(resHelper.getString("contadjustAmount.boundLabelText"));		
        this.contadjustAmount.setBoundLabelLength(100);		
        this.contadjustAmount.setBoundLabelUnderline(true);		
        this.contadjustAmount.setVisible(true);
        // contdifference		
        this.contdifference.setBoundLabelText(resHelper.getString("contdifference.boundLabelText"));		
        this.contdifference.setBoundLabelLength(100);		
        this.contdifference.setBoundLabelUnderline(true);		
        this.contdifference.setVisible(true);
        // contdistributionSum		
        this.contdistributionSum.setBoundLabelText(resHelper.getString("contdistributionSum.boundLabelText"));		
        this.contdistributionSum.setBoundLabelLength(100);		
        this.contdistributionSum.setBoundLabelUnderline(true);		
        this.contdistributionSum.setVisible(true);
        // contstartMonth		
        this.contstartMonth.setBoundLabelText(resHelper.getString("contstartMonth.boundLabelText"));		
        this.contstartMonth.setBoundLabelLength(100);		
        this.contstartMonth.setBoundLabelUnderline(true);		
        this.contstartMonth.setVisible(true);
        // contendMonth		
        this.contendMonth.setBoundLabelText(resHelper.getString("contendMonth.boundLabelText"));		
        this.contendMonth.setBoundLabelLength(100);		
        this.contendMonth.setBoundLabelUnderline(true);		
        this.contendMonth.setVisible(true);
        // contremark		
        this.contremark.setBoundLabelText(resHelper.getString("contremark.boundLabelText"));		
        this.contremark.setBoundLabelLength(100);		
        this.contremark.setBoundLabelUnderline(true);		
        this.contremark.setVisible(true);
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
        // prmtbizNumber		
        this.prmtbizNumber.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtbizNumber.setEditable(true);		
        this.prmtbizNumber.setDisplayFormat("$number$");		
        this.prmtbizNumber.setEditFormat("$number$");		
        this.prmtbizNumber.setCommitFormat("$number$");		
        this.prmtbizNumber.setRequired(false);
        // prmttenant		
        this.prmttenant.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");		
        this.prmttenant.setEditable(true);		
        this.prmttenant.setDisplayFormat("$name$");		
        this.prmttenant.setEditFormat("$number$");		
        this.prmttenant.setCommitFormat("$number$");		
        this.prmttenant.setRequired(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$number$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // prmtbizType		
        this.prmtbizType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");		
        this.prmtbizType.setVisible(true);		
        this.prmtbizType.setEditable(true);		
        this.prmtbizType.setDisplayFormat("$name$");		
        this.prmtbizType.setEditFormat("$number$");		
        this.prmtbizType.setCommitFormat("$number$");		
        this.prmtbizType.setRequired(false);
        // incomeType		
        this.incomeType.setVisible(true);		
        this.incomeType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.incomeType").toArray());		
        this.incomeType.setRequired(false);
        // pkstartDate		
        this.pkstartDate.setVisible(true);		
        this.pkstartDate.setRequired(false);
        // pkdepartureDate		
        this.pkdepartureDate.setVisible(true);		
        this.pkdepartureDate.setRequired(false);
        // status		
        this.status.setVisible(true);		
        this.status.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.interestState").toArray());		
        this.status.setRequired(false);
        // txtnoTaxAmount		
        this.txtnoTaxAmount.setVisible(true);		
        this.txtnoTaxAmount.setHorizontalAlignment(2);		
        this.txtnoTaxAmount.setDataType(1);		
        this.txtnoTaxAmount.setSupportedEmpty(true);		
        this.txtnoTaxAmount.setMinimumValue( new java.math.BigDecimal("-1.0E24"));		
        this.txtnoTaxAmount.setMaximumValue( new java.math.BigDecimal("1.0E24"));		
        this.txtnoTaxAmount.setPrecision(4);		
        this.txtnoTaxAmount.setRequired(false);
        // txtadjustAmount		
        this.txtadjustAmount.setVisible(true);		
        this.txtadjustAmount.setHorizontalAlignment(2);		
        this.txtadjustAmount.setDataType(1);		
        this.txtadjustAmount.setSupportedEmpty(true);		
        this.txtadjustAmount.setMinimumValue( new java.math.BigDecimal("-1.0E24"));		
        this.txtadjustAmount.setMaximumValue( new java.math.BigDecimal("1.0E24"));		
        this.txtadjustAmount.setPrecision(4);		
        this.txtadjustAmount.setRequired(false);
        // txtdifference		
        this.txtdifference.setVisible(true);		
        this.txtdifference.setHorizontalAlignment(2);		
        this.txtdifference.setDataType(1);		
        this.txtdifference.setSupportedEmpty(true);		
        this.txtdifference.setMinimumValue( new java.math.BigDecimal("-1.0E24"));		
        this.txtdifference.setMaximumValue( new java.math.BigDecimal("1.0E24"));		
        this.txtdifference.setPrecision(4);		
        this.txtdifference.setRequired(false);
        // txtdistributionSum		
        this.txtdistributionSum.setVisible(true);		
        this.txtdistributionSum.setHorizontalAlignment(2);		
        this.txtdistributionSum.setDataType(1);		
        this.txtdistributionSum.setSupportedEmpty(true);		
        this.txtdistributionSum.setMinimumValue( new java.math.BigDecimal("-1.0E24"));		
        this.txtdistributionSum.setMaximumValue( new java.math.BigDecimal("1.0E24"));		
        this.txtdistributionSum.setPrecision(4);		
        this.txtdistributionSum.setRequired(false);
        // txtstartMonth		
        this.txtstartMonth.setVisible(true);		
        this.txtstartMonth.setHorizontalAlignment(2);		
        this.txtstartMonth.setMaxLength(100);		
        this.txtstartMonth.setRequired(false);
        // txtendMonth		
        this.txtendMonth.setVisible(true);		
        this.txtendMonth.setHorizontalAlignment(2);		
        this.txtendMonth.setMaxLength(100);		
        this.txtendMonth.setRequired(false);
        // txtremark		
        this.txtremark.setVisible(true);		
        this.txtremark.setHorizontalAlignment(2);		
        this.txtremark.setMaxLength(255);		
        this.txtremark.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtNumber,pkBizDate,txtDescription,prmtAuditor,prmtCreator,kDDateCreateTime,prmtLastUpdateUser,kDDateLastUpdateTime,prmtbizNumber,prmttenant,prmtcompany,kdtEntrys,prmtbizType,incomeType,pkstartDate,pkdepartureDate,status,txtnoTaxAmount,txtadjustAmount,txtdifference,txtdistributionSum,txtstartMonth,txtendMonth}));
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
        contNumber.setBounds(new Rectangle(44, 589, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(44, 589, 270, 19, 0));
        contBizDate.setBounds(new Rectangle(351, 589, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(351, 589, 270, 19, 0));
        contDescription.setBounds(new Rectangle(729, 589, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(729, 589, 270, 19, 0));
        contAuditor.setBounds(new Rectangle(15, 528, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(15, 528, 270, 19, 0));
        kdtEntrys.setBounds(new Rectangle(1, 334, 1005, 183));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.bills.IncomeSummaryEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, new KDLayout.Constraints(1, 334, 1005, 183, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtEntrys_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("incomeType","0");
vo.put("status","0");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        contbizNumber.setBounds(new Rectangle(369, 37, 270, 19));
        this.add(contbizNumber, new KDLayout.Constraints(369, 37, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttenant.setBounds(new Rectangle(700, 37, 270, 19));
        this.add(conttenant, new KDLayout.Constraints(700, 37, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcompany.setBounds(new Rectangle(44, 37, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(44, 37, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizType.setBounds(new Rectangle(44, 75, 270, 19));
        this.add(contbizType, new KDLayout.Constraints(44, 75, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contincomeType.setBounds(new Rectangle(369, 75, 270, 19));
        this.add(contincomeType, new KDLayout.Constraints(369, 75, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDate.setBounds(new Rectangle(700, 75, 270, 19));
        this.add(contstartDate, new KDLayout.Constraints(700, 75, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contdepartureDate.setBounds(new Rectangle(44, 117, 270, 19));
        this.add(contdepartureDate, new KDLayout.Constraints(44, 117, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstatus.setBounds(new Rectangle(369, 117, 270, 19));
        this.add(contstatus, new KDLayout.Constraints(369, 117, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contnoTaxAmount.setBounds(new Rectangle(700, 117, 270, 19));
        this.add(contnoTaxAmount, new KDLayout.Constraints(700, 117, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contadjustAmount.setBounds(new Rectangle(44, 162, 270, 19));
        this.add(contadjustAmount, new KDLayout.Constraints(44, 162, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdifference.setBounds(new Rectangle(369, 162, 270, 19));
        this.add(contdifference, new KDLayout.Constraints(369, 162, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdistributionSum.setBounds(new Rectangle(700, 162, 270, 19));
        this.add(contdistributionSum, new KDLayout.Constraints(700, 162, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contstartMonth.setBounds(new Rectangle(44, 206, 270, 19));
        this.add(contstartMonth, new KDLayout.Constraints(44, 206, 270, 19, 0));
        contendMonth.setBounds(new Rectangle(369, 206, 270, 19));
        this.add(contendMonth, new KDLayout.Constraints(369, 206, 270, 19, 0));
        contremark.setBounds(new Rectangle(700, 206, 270, 19));
        this.add(contremark, new KDLayout.Constraints(700, 206, 270, 19, 0));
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
        //contbizNumber
        contbizNumber.setBoundEditor(prmtbizNumber);
        //conttenant
        conttenant.setBoundEditor(prmttenant);
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contbizType
        contbizType.setBoundEditor(prmtbizType);
        //contincomeType
        contincomeType.setBoundEditor(incomeType);
        //contstartDate
        contstartDate.setBoundEditor(pkstartDate);
        //contdepartureDate
        contdepartureDate.setBoundEditor(pkdepartureDate);
        //contstatus
        contstatus.setBoundEditor(status);
        //contnoTaxAmount
        contnoTaxAmount.setBoundEditor(txtnoTaxAmount);
        //contadjustAmount
        contadjustAmount.setBoundEditor(txtadjustAmount);
        //contdifference
        contdifference.setBoundEditor(txtdifference);
        //contdistributionSum
        contdistributionSum.setBoundEditor(txtdistributionSum);
        //contstartMonth
        contstartMonth.setBoundEditor(txtstartMonth);
        //contendMonth
        contendMonth.setBoundEditor(txtendMonth);
        //contremark
        contremark.setBoundEditor(txtremark);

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
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.bills.IncomeSummaryEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.incomeType", com.kingdee.util.enums.Enum.class, this.kdtEntrys, "incomeType.text");
		dataBinder.registerBinding("entrys.startDate", java.util.Date.class, this.kdtEntrys, "startDate.text");
		dataBinder.registerBinding("entrys.departureDate", java.util.Date.class, this.kdtEntrys, "departureDate.text");
		dataBinder.registerBinding("entrys.status", com.kingdee.util.enums.Enum.class, this.kdtEntrys, "status.text");
		dataBinder.registerBinding("entrys.noTaxAmount", java.math.BigDecimal.class, this.kdtEntrys, "noTaxAmount.text");
		dataBinder.registerBinding("entrys.adjustAmount", java.math.BigDecimal.class, this.kdtEntrys, "adjustAmount.text");
		dataBinder.registerBinding("entrys.differences", java.math.BigDecimal.class, this.kdtEntrys, "differences.text");
		dataBinder.registerBinding("entrys.distributionSum", java.math.BigDecimal.class, this.kdtEntrys, "distributionSum.text");
		dataBinder.registerBinding("entrys.bizType", java.lang.Object.class, this.kdtEntrys, "bizType.text");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("bizNumber", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtbizNumber, "data");
		dataBinder.registerBinding("tenant", com.kingdee.eas.basedata.master.cssp.CustomerInfo.class, this.prmttenant, "data");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("bizType", com.kingdee.eas.custom.basedata.TenBizTypeInfo.class, this.prmtbizType, "data");
		dataBinder.registerBinding("incomeType", com.kingdee.eas.custom.businessbills.incomeType.class, this.incomeType, "selectedItem");
		dataBinder.registerBinding("startDate", java.util.Date.class, this.pkstartDate, "value");
		dataBinder.registerBinding("departureDate", java.util.Date.class, this.pkdepartureDate, "value");
		dataBinder.registerBinding("status", com.kingdee.eas.custom.businessbills.interestState.class, this.status, "selectedItem");
		dataBinder.registerBinding("noTaxAmount", java.math.BigDecimal.class, this.txtnoTaxAmount, "value");
		dataBinder.registerBinding("adjustAmount", java.math.BigDecimal.class, this.txtadjustAmount, "value");
		dataBinder.registerBinding("difference", java.math.BigDecimal.class, this.txtdifference, "value");
		dataBinder.registerBinding("distributionSum", java.math.BigDecimal.class, this.txtdistributionSum, "value");
		dataBinder.registerBinding("startMonth", String.class, this.txtstartMonth, "text");
		dataBinder.registerBinding("endMonth", String.class, this.txtendMonth, "text");
		dataBinder.registerBinding("remark", String.class, this.txtremark, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.IncomeSummaryEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.bills.IncomeSummaryInfo)ov;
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
		getValidateHelper().registerBindProperty("entrys.incomeType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.departureDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.status", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.noTaxAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.adjustAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.differences", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.distributionSum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenant", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("incomeType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("departureDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("status", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("noTaxAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("difference", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("distributionSum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startMonth", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endMonth", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("remark", ValidateHelper.ON_SAVE);    		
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
    	sic.add(new SelectorItemInfo("entrys.incomeType"));
    	sic.add(new SelectorItemInfo("entrys.startDate"));
    	sic.add(new SelectorItemInfo("entrys.departureDate"));
    	sic.add(new SelectorItemInfo("entrys.status"));
    	sic.add(new SelectorItemInfo("entrys.noTaxAmount"));
    	sic.add(new SelectorItemInfo("entrys.adjustAmount"));
    	sic.add(new SelectorItemInfo("entrys.differences"));
    	sic.add(new SelectorItemInfo("entrys.distributionSum"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.bizType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.bizType.id"));
			sic.add(new SelectorItemInfo("entrys.bizType.name"));
        	sic.add(new SelectorItemInfo("entrys.bizType.number"));
		}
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
			sic.add(new SelectorItemInfo("bizNumber.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizNumber.id"));
        	sic.add(new SelectorItemInfo("bizNumber.number"));
        	sic.add(new SelectorItemInfo("bizNumber.name"));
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("company.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("company.id"));
        	sic.add(new SelectorItemInfo("company.number"));
        	sic.add(new SelectorItemInfo("company.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizType.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizType.id"));
        	sic.add(new SelectorItemInfo("bizType.number"));
        	sic.add(new SelectorItemInfo("bizType.name"));
		}
        sic.add(new SelectorItemInfo("incomeType"));
        sic.add(new SelectorItemInfo("startDate"));
        sic.add(new SelectorItemInfo("departureDate"));
        sic.add(new SelectorItemInfo("status"));
        sic.add(new SelectorItemInfo("noTaxAmount"));
        sic.add(new SelectorItemInfo("adjustAmount"));
        sic.add(new SelectorItemInfo("difference"));
        sic.add(new SelectorItemInfo("distributionSum"));
        sic.add(new SelectorItemInfo("startMonth"));
        sic.add(new SelectorItemInfo("endMonth"));
        sic.add(new SelectorItemInfo("remark"));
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
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "IncomeSummaryEditUI");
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
        return com.kingdee.eas.custom.bills.client.IncomeSummaryEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.IncomeSummaryFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.IncomeSummaryInfo objectValue = new com.kingdee.eas.custom.bills.IncomeSummaryInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/bills/IncomeSummary";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.bills.app.IncomeSummaryQuery");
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
		vo.put("incomeType","0");
vo.put("status","0");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}