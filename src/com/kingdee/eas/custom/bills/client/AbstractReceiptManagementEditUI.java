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
public abstract class AbstractReceiptManagementEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractReceiptManagementEditUI.class);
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
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contInterNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbusinessScenarios;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtInterNumber;
    protected com.kingdee.bos.ctrl.swing.KDComboBox businessScenarios;
    protected com.kingdee.eas.custom.bills.ReceiptManagementInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractReceiptManagementEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractReceiptManagementEditUI.class.getName());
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
        this.contInterNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbusinessScenarios = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtInterNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.businessScenarios = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.kdtEntrys.setName("kdtEntrys");
        this.contInterNumber.setName("contInterNumber");
        this.contbusinessScenarios.setName("contbusinessScenarios");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.txtInterNumber.setName("txtInterNumber");
        this.businessScenarios.setName("businessScenarios");
        // CoreUI		
        this.btnSubmit.setVisible(false);		
        this.btnCopy.setVisible(false);		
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
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol1\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol8\"><c:Protection locked=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol10\"><c:Protection locked=\"true\" /><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol12\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol13\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol14\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol15\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol16\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol17\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol18\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol19\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol20\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol21\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol22\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol23\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol24\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol25\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol26\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol27\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol28\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol29\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol30\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol31\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol32\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol33\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"0\" t:styleID=\"sCol0\" /><t:Column t:key=\"eBankNumber\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"1\" t:styleID=\"sCol1\" /><t:Column t:key=\"bankDate\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"2\" t:styleID=\"sCol2\" /><t:Column t:key=\"receiptAmount\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"3\" t:styleID=\"sCol3\" /><t:Column t:key=\"bankAccountName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"4\" /><t:Column t:key=\"costType\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"5\" /><t:Column t:key=\"payFund\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"6\" /><t:Column t:key=\"bizNumber\" t:width=\"130\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"7\" /><t:Column t:key=\"issue\" t:width=\"40\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"8\" t:styleID=\"sCol8\" /><t:Column t:key=\"claimAmount\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"9\" t:styleID=\"sCol9\" /><t:Column t:key=\"eNoClaimAmount\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"10\" t:styleID=\"sCol10\" /><t:Column t:key=\"revObject\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"11\" /><t:Column t:key=\"revPrincipal\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"12\" t:styleID=\"sCol12\" /><t:Column t:key=\"revInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"13\" t:styleID=\"sCol13\" /><t:Column t:key=\"revPunish\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"14\" t:styleID=\"sCol14\" /><t:Column t:key=\"sourceSys\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"15\" t:styleID=\"sCol15\" /><t:Column t:key=\"revId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"16\" t:styleID=\"sCol16\" /><t:Column t:key=\"planId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"17\" t:styleID=\"sCol17\" /><t:Column t:key=\"isRed\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"18\" t:styleID=\"sCol18\" /><t:Column t:key=\"relativeRevId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"19\" t:styleID=\"sCol19\" /><t:Column t:key=\"preId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"20\" t:styleID=\"sCol20\" /><t:Column t:key=\"verPeriod\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"21\" t:styleID=\"sCol21\" /><t:Column t:key=\"cloPeriod\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"22\" t:styleID=\"sCol22\" /><t:Column t:key=\"bankAccount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"23\" t:styleID=\"sCol23\" /><t:Column t:key=\"notCancelAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"24\" t:styleID=\"sCol24\" /><t:Column t:key=\"advId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"25\" t:styleID=\"sCol25\" /><t:Column t:key=\"exportDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"26\" t:styleID=\"sCol26\" /><t:Column t:key=\"startDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"27\" t:styleID=\"sCol27\" /><t:Column t:key=\"isVerification\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"28\" t:styleID=\"sCol28\" /><t:Column t:key=\"company\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"29\" t:styleID=\"sCol29\" /><t:Column t:key=\"noToVoucher\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"30\" t:styleID=\"sCol30\" /><t:Column t:key=\"supplier\" t:width=\"130\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"31\" t:styleID=\"sCol31\" /><t:Column t:key=\"status\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol32\" /><t:Column t:key=\"receDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol33\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{eBankNumber}</t:Cell><t:Cell>$Resource{bankDate}</t:Cell><t:Cell>$Resource{receiptAmount}</t:Cell><t:Cell>$Resource{bankAccountName}</t:Cell><t:Cell>$Resource{costType}</t:Cell><t:Cell>$Resource{payFund}</t:Cell><t:Cell>$Resource{bizNumber}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{claimAmount}</t:Cell><t:Cell>$Resource{eNoClaimAmount}</t:Cell><t:Cell>$Resource{revObject}</t:Cell><t:Cell>$Resource{revPrincipal}</t:Cell><t:Cell>$Resource{revInterest}</t:Cell><t:Cell>$Resource{revPunish}</t:Cell><t:Cell>$Resource{sourceSys}</t:Cell><t:Cell>$Resource{revId}</t:Cell><t:Cell>$Resource{planId}</t:Cell><t:Cell>$Resource{isRed}</t:Cell><t:Cell>$Resource{relativeRevId}</t:Cell><t:Cell>$Resource{preId}</t:Cell><t:Cell>$Resource{verPeriod}</t:Cell><t:Cell>$Resource{cloPeriod}</t:Cell><t:Cell>$Resource{bankAccount}</t:Cell><t:Cell>$Resource{notCancelAmount}</t:Cell><t:Cell>$Resource{advId}</t:Cell><t:Cell>$Resource{exportDate}</t:Cell><t:Cell>$Resource{startDate}</t:Cell><t:Cell>$Resource{isVerification}</t:Cell><t:Cell>$Resource{company}</t:Cell><t:Cell>$Resource{noToVoucher}</t:Cell><t:Cell>$Resource{supplier}</t:Cell><t:Cell>$Resource{status}</t:Cell><t:Cell>$Resource{receDate}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));
        this.kdtEntrys.addKDTMouseListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTMouseListener() {
            public void tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) {
                try {
                    kdtEntrys_tableClicked(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        this.kdtEntrys.addKDTSelectListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTSelectListener() {
            public void tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) {
                try {
                    kdtEntrys_tableSelectChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        this.kdtEntrys.addKDTEditListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTEditAdapter() {
            public void editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) {
                try {
                    kdtEntrys_editStopped(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });

                this.kdtEntrys.putBindContents("editData",new String[] {"id","eBankNumber","bankDate","receiptAmount","bankAccountName","costType","payFund","bizNumber","issue","claimAmount","eNoClaimAmount","revObject","revPrincipal","revInterest","revPunish","sourceSys","revId","planId","isRed","relativeRevId","preId","verPeriod","cloPeriod","bankAccount","notCancelAmount","advId","exportDate","startDate","isVerification","company","noToVoucher","supplier","status","receDate"});


        this.kdtEntrys.checkParsed();
        KDTextField kdtEntrys_eBankNumber_TextField = new KDTextField();
        kdtEntrys_eBankNumber_TextField.setName("kdtEntrys_eBankNumber_TextField");
        kdtEntrys_eBankNumber_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_eBankNumber_CellEditor = new KDTDefaultCellEditor(kdtEntrys_eBankNumber_TextField);
        this.kdtEntrys.getColumn("eBankNumber").setEditor(kdtEntrys_eBankNumber_CellEditor);
        KDDatePicker kdtEntrys_bankDate_DatePicker = new KDDatePicker();
        kdtEntrys_bankDate_DatePicker.setName("kdtEntrys_bankDate_DatePicker");
        kdtEntrys_bankDate_DatePicker.setVisible(true);
        kdtEntrys_bankDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_bankDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bankDate_DatePicker);
        this.kdtEntrys.getColumn("bankDate").setEditor(kdtEntrys_bankDate_CellEditor);
        KDFormattedTextField kdtEntrys_receiptAmount_TextField = new KDFormattedTextField();
        kdtEntrys_receiptAmount_TextField.setName("kdtEntrys_receiptAmount_TextField");
        kdtEntrys_receiptAmount_TextField.setVisible(true);
        kdtEntrys_receiptAmount_TextField.setEditable(true);
        kdtEntrys_receiptAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_receiptAmount_TextField.setDataType(1);
        	kdtEntrys_receiptAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_receiptAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_receiptAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_receiptAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_receiptAmount_TextField);
        this.kdtEntrys.getColumn("receiptAmount").setEditor(kdtEntrys_receiptAmount_CellEditor);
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
        KDFormattedTextField kdtEntrys_eNoClaimAmount_TextField = new KDFormattedTextField();
        kdtEntrys_eNoClaimAmount_TextField.setName("kdtEntrys_eNoClaimAmount_TextField");
        kdtEntrys_eNoClaimAmount_TextField.setVisible(true);
        kdtEntrys_eNoClaimAmount_TextField.setEditable(true);
        kdtEntrys_eNoClaimAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_eNoClaimAmount_TextField.setDataType(1);
        	kdtEntrys_eNoClaimAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_eNoClaimAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_eNoClaimAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_eNoClaimAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_eNoClaimAmount_TextField);
        this.kdtEntrys.getColumn("eNoClaimAmount").setEditor(kdtEntrys_eNoClaimAmount_CellEditor);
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
        KDFormattedTextField kdtEntrys_revPunish_TextField = new KDFormattedTextField();
        kdtEntrys_revPunish_TextField.setName("kdtEntrys_revPunish_TextField");
        kdtEntrys_revPunish_TextField.setVisible(true);
        kdtEntrys_revPunish_TextField.setEditable(true);
        kdtEntrys_revPunish_TextField.setHorizontalAlignment(2);
        kdtEntrys_revPunish_TextField.setDataType(1);
        	kdtEntrys_revPunish_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_revPunish_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_revPunish_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_revPunish_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revPunish_TextField);
        this.kdtEntrys.getColumn("revPunish").setEditor(kdtEntrys_revPunish_CellEditor);
        KDTextField kdtEntrys_sourceSys_TextField = new KDTextField();
        kdtEntrys_sourceSys_TextField.setName("kdtEntrys_sourceSys_TextField");
        kdtEntrys_sourceSys_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_sourceSys_CellEditor = new KDTDefaultCellEditor(kdtEntrys_sourceSys_TextField);
        this.kdtEntrys.getColumn("sourceSys").setEditor(kdtEntrys_sourceSys_CellEditor);
        KDTextField kdtEntrys_revId_TextField = new KDTextField();
        kdtEntrys_revId_TextField.setName("kdtEntrys_revId_TextField");
        kdtEntrys_revId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_revId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revId_TextField);
        this.kdtEntrys.getColumn("revId").setEditor(kdtEntrys_revId_CellEditor);
        KDTextField kdtEntrys_planId_TextField = new KDTextField();
        kdtEntrys_planId_TextField.setName("kdtEntrys_planId_TextField");
        kdtEntrys_planId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_planId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_planId_TextField);
        this.kdtEntrys.getColumn("planId").setEditor(kdtEntrys_planId_CellEditor);
        KDCheckBox kdtEntrys_isRed_CheckBox = new KDCheckBox();
        kdtEntrys_isRed_CheckBox.setName("kdtEntrys_isRed_CheckBox");
        KDTDefaultCellEditor kdtEntrys_isRed_CellEditor = new KDTDefaultCellEditor(kdtEntrys_isRed_CheckBox);
        this.kdtEntrys.getColumn("isRed").setEditor(kdtEntrys_isRed_CellEditor);
        KDTextField kdtEntrys_relativeRevId_TextField = new KDTextField();
        kdtEntrys_relativeRevId_TextField.setName("kdtEntrys_relativeRevId_TextField");
        kdtEntrys_relativeRevId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_relativeRevId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_relativeRevId_TextField);
        this.kdtEntrys.getColumn("relativeRevId").setEditor(kdtEntrys_relativeRevId_CellEditor);
        KDTextField kdtEntrys_preId_TextField = new KDTextField();
        kdtEntrys_preId_TextField.setName("kdtEntrys_preId_TextField");
        kdtEntrys_preId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_preId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_preId_TextField);
        this.kdtEntrys.getColumn("preId").setEditor(kdtEntrys_preId_CellEditor);
        KDTextField kdtEntrys_verPeriod_TextField = new KDTextField();
        kdtEntrys_verPeriod_TextField.setName("kdtEntrys_verPeriod_TextField");
        kdtEntrys_verPeriod_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_verPeriod_CellEditor = new KDTDefaultCellEditor(kdtEntrys_verPeriod_TextField);
        this.kdtEntrys.getColumn("verPeriod").setEditor(kdtEntrys_verPeriod_CellEditor);
        KDTextField kdtEntrys_cloPeriod_TextField = new KDTextField();
        kdtEntrys_cloPeriod_TextField.setName("kdtEntrys_cloPeriod_TextField");
        kdtEntrys_cloPeriod_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_cloPeriod_CellEditor = new KDTDefaultCellEditor(kdtEntrys_cloPeriod_TextField);
        this.kdtEntrys.getColumn("cloPeriod").setEditor(kdtEntrys_cloPeriod_CellEditor);
        KDTextField kdtEntrys_bankAccount_TextField = new KDTextField();
        kdtEntrys_bankAccount_TextField.setName("kdtEntrys_bankAccount_TextField");
        kdtEntrys_bankAccount_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_bankAccount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bankAccount_TextField);
        this.kdtEntrys.getColumn("bankAccount").setEditor(kdtEntrys_bankAccount_CellEditor);
        KDFormattedTextField kdtEntrys_notCancelAmount_TextField = new KDFormattedTextField();
        kdtEntrys_notCancelAmount_TextField.setName("kdtEntrys_notCancelAmount_TextField");
        kdtEntrys_notCancelAmount_TextField.setVisible(true);
        kdtEntrys_notCancelAmount_TextField.setEditable(true);
        kdtEntrys_notCancelAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_notCancelAmount_TextField.setDataType(1);
        	kdtEntrys_notCancelAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_notCancelAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_notCancelAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_notCancelAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_notCancelAmount_TextField);
        this.kdtEntrys.getColumn("notCancelAmount").setEditor(kdtEntrys_notCancelAmount_CellEditor);
        KDTextField kdtEntrys_advId_TextField = new KDTextField();
        kdtEntrys_advId_TextField.setName("kdtEntrys_advId_TextField");
        kdtEntrys_advId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_advId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_advId_TextField);
        this.kdtEntrys.getColumn("advId").setEditor(kdtEntrys_advId_CellEditor);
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
        KDCheckBox kdtEntrys_isVerification_CheckBox = new KDCheckBox();
        kdtEntrys_isVerification_CheckBox.setName("kdtEntrys_isVerification_CheckBox");
        KDTDefaultCellEditor kdtEntrys_isVerification_CellEditor = new KDTDefaultCellEditor(kdtEntrys_isVerification_CheckBox);
        this.kdtEntrys.getColumn("isVerification").setEditor(kdtEntrys_isVerification_CellEditor);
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
        KDCheckBox kdtEntrys_noToVoucher_CheckBox = new KDCheckBox();
        kdtEntrys_noToVoucher_CheckBox.setName("kdtEntrys_noToVoucher_CheckBox");
        KDTDefaultCellEditor kdtEntrys_noToVoucher_CellEditor = new KDTDefaultCellEditor(kdtEntrys_noToVoucher_CheckBox);
        this.kdtEntrys.getColumn("noToVoucher").setEditor(kdtEntrys_noToVoucher_CellEditor);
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
        KDComboBox kdtEntrys_status_ComboBox = new KDComboBox();
        kdtEntrys_status_ComboBox.setName("kdtEntrys_status_ComboBox");
        kdtEntrys_status_ComboBox.setVisible(true);
        kdtEntrys_status_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.tenantStatus").toArray());
        KDTDefaultCellEditor kdtEntrys_status_CellEditor = new KDTDefaultCellEditor(kdtEntrys_status_ComboBox);
        this.kdtEntrys.getColumn("status").setEditor(kdtEntrys_status_CellEditor);
        KDDatePicker kdtEntrys_receDate_DatePicker = new KDDatePicker();
        kdtEntrys_receDate_DatePicker.setName("kdtEntrys_receDate_DatePicker");
        kdtEntrys_receDate_DatePicker.setVisible(true);
        kdtEntrys_receDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_receDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_receDate_DatePicker);
        this.kdtEntrys.getColumn("receDate").setEditor(kdtEntrys_receDate_CellEditor);
        // contInterNumber		
        this.contInterNumber.setBoundLabelText(resHelper.getString("contInterNumber.boundLabelText"));		
        this.contInterNumber.setBoundLabelLength(100);		
        this.contInterNumber.setBoundLabelUnderline(true);		
        this.contInterNumber.setVisible(false);
        // contbusinessScenarios		
        this.contbusinessScenarios.setBoundLabelText(resHelper.getString("contbusinessScenarios.boundLabelText"));		
        this.contbusinessScenarios.setBoundLabelLength(100);		
        this.contbusinessScenarios.setBoundLabelUnderline(true);		
        this.contbusinessScenarios.setVisible(false);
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
        // txtInterNumber		
        this.txtInterNumber.setVisible(false);		
        this.txtInterNumber.setHorizontalAlignment(2);		
        this.txtInterNumber.setMaxLength(255);		
        this.txtInterNumber.setRequired(false);
        // businessScenarios		
        this.businessScenarios.setVisible(true);		
        this.businessScenarios.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.BusinessScenariosEnum").toArray());		
        this.businessScenarios.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txtNumber,txtInterNumber,kdtEntrys,businessScenarios}));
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
        contCreator.setBounds(new Rectangle(440, 545, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(440, 545, 270, 19, 0));
        contCreateTime.setBounds(new Rectangle(730, 545, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(730, 545, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(440, 576, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(440, 576, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(730, 576, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(730, 576, 270, 19, 0));
        contNumber.setBounds(new Rectangle(15, 605, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(15, 605, 270, 19, 0));
        contBizDate.setBounds(new Rectangle(440, 605, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(440, 605, 270, 19, 0));
        contDescription.setBounds(new Rectangle(730, 605, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(730, 605, 270, 19, 0));
        contAuditor.setBounds(new Rectangle(15, 549, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(15, 549, 270, 19, 0));
        kdtEntrys.setBounds(new Rectangle(17, 23, 992, 601));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, new KDLayout.Constraints(17, 23, 992, 601, KDLayout.Constraints.ANCHOR_TOP_SCALE | KDLayout.Constraints.ANCHOR_BOTTOM_SCALE | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
		kdtEntrys_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("status","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        contInterNumber.setBounds(new Rectangle(14, 0, 270, 19));
        this.add(contInterNumber, new KDLayout.Constraints(14, 0, 270, 19, 0));
        contbusinessScenarios.setBounds(new Rectangle(677, 2, 270, 19));
        this.add(contbusinessScenarios, new KDLayout.Constraints(677, 2, 270, 19, 0));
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
        //contInterNumber
        contInterNumber.setBoundEditor(txtInterNumber);
        //contbusinessScenarios
        contbusinessScenarios.setBoundEditor(businessScenarios);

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
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.eBankNumber", String.class, this.kdtEntrys, "eBankNumber.text");
		dataBinder.registerBinding("entrys.bankDate", java.util.Date.class, this.kdtEntrys, "bankDate.text");
		dataBinder.registerBinding("entrys.bankAccount", String.class, this.kdtEntrys, "bankAccount.text");
		dataBinder.registerBinding("entrys.receiptAmount", java.math.BigDecimal.class, this.kdtEntrys, "receiptAmount.text");
		dataBinder.registerBinding("entrys.bizNumber", java.lang.Object.class, this.kdtEntrys, "bizNumber.text");
		dataBinder.registerBinding("entrys.issue", String.class, this.kdtEntrys, "issue.text");
		dataBinder.registerBinding("entrys.claimAmount", java.math.BigDecimal.class, this.kdtEntrys, "claimAmount.text");
		dataBinder.registerBinding("entrys.eNoClaimAmount", java.math.BigDecimal.class, this.kdtEntrys, "eNoClaimAmount.text");
		dataBinder.registerBinding("entrys.costType", java.lang.Object.class, this.kdtEntrys, "costType.text");
		dataBinder.registerBinding("entrys.revPrincipal", java.math.BigDecimal.class, this.kdtEntrys, "revPrincipal.text");
		dataBinder.registerBinding("entrys.revInterest", java.math.BigDecimal.class, this.kdtEntrys, "revInterest.text");
		dataBinder.registerBinding("entrys.revPunish", java.math.BigDecimal.class, this.kdtEntrys, "revPunish.text");
		dataBinder.registerBinding("entrys.sourceSys", String.class, this.kdtEntrys, "sourceSys.text");
		dataBinder.registerBinding("entrys.revId", String.class, this.kdtEntrys, "revId.text");
		dataBinder.registerBinding("entrys.planId", String.class, this.kdtEntrys, "planId.text");
		dataBinder.registerBinding("entrys.isRed", boolean.class, this.kdtEntrys, "isRed.text");
		dataBinder.registerBinding("entrys.relativeRevId", String.class, this.kdtEntrys, "relativeRevId.text");
		dataBinder.registerBinding("entrys.preId", String.class, this.kdtEntrys, "preId.text");
		dataBinder.registerBinding("entrys.revObject", java.lang.Object.class, this.kdtEntrys, "revObject.text");
		dataBinder.registerBinding("entrys.supplier", java.lang.Object.class, this.kdtEntrys, "supplier.text");
		dataBinder.registerBinding("entrys.verPeriod", String.class, this.kdtEntrys, "verPeriod.text");
		dataBinder.registerBinding("entrys.cloPeriod", String.class, this.kdtEntrys, "cloPeriod.text");
		dataBinder.registerBinding("entrys.payFund", java.lang.Object.class, this.kdtEntrys, "payFund.text");
		dataBinder.registerBinding("entrys.bankAccountName", java.lang.Object.class, this.kdtEntrys, "bankAccountName.text");
		dataBinder.registerBinding("entrys.notCancelAmount", java.math.BigDecimal.class, this.kdtEntrys, "notCancelAmount.text");
		dataBinder.registerBinding("entrys.advId", String.class, this.kdtEntrys, "advId.text");
		dataBinder.registerBinding("entrys.exportDate", java.util.Date.class, this.kdtEntrys, "exportDate.text");
		dataBinder.registerBinding("entrys.startDate", java.util.Date.class, this.kdtEntrys, "startDate.text");
		dataBinder.registerBinding("entrys.isVerification", boolean.class, this.kdtEntrys, "isVerification.text");
		dataBinder.registerBinding("entrys.company", java.lang.Object.class, this.kdtEntrys, "company.text");
		dataBinder.registerBinding("entrys.noToVoucher", boolean.class, this.kdtEntrys, "noToVoucher.text");
		dataBinder.registerBinding("entrys.status", com.kingdee.util.enums.Enum.class, this.kdtEntrys, "status.text");
		dataBinder.registerBinding("entrys.receDate", java.util.Date.class, this.kdtEntrys, "receDate.text");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("InterNumber", String.class, this.txtInterNumber, "text");
		dataBinder.registerBinding("businessScenarios", com.kingdee.eas.custom.businessbills.BusinessScenariosEnum.class, this.businessScenarios, "selectedItem");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.ReceiptManagementEditUIHandler";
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
        this.kDDateLastUpdateTime.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.bills.ReceiptManagementInfo)ov;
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
		getValidateHelper().registerBindProperty("entrys.bankDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bankAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.receiptAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bizNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.claimAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.eNoClaimAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revPrincipal", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revPunish", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.sourceSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.planId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.isRed", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.relativeRevId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.preId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revObject", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.supplier", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.verPeriod", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.cloPeriod", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.payFund", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bankAccountName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.notCancelAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.advId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.exportDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.isVerification", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.noToVoucher", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.status", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.receDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("InterNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("businessScenarios", ValidateHelper.ON_SAVE);    		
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
     * output kdtEntrys_tableClicked method
     */
    protected void kdtEntrys_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
    }

    /**
     * output kdtEntrys_editStopped method
     */
    protected void kdtEntrys_editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
    {
    }

    /**
     * output kdtEntrys_tableSelectChanged method
     */
    protected void kdtEntrys_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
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
    	sic.add(new SelectorItemInfo("entrys.bankDate"));
    	sic.add(new SelectorItemInfo("entrys.bankAccount"));
    	sic.add(new SelectorItemInfo("entrys.receiptAmount"));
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
    	sic.add(new SelectorItemInfo("entrys.eNoClaimAmount"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.costType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.costType.id"));
			sic.add(new SelectorItemInfo("entrys.costType.name"));
        	sic.add(new SelectorItemInfo("entrys.costType.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.revPrincipal"));
    	sic.add(new SelectorItemInfo("entrys.revInterest"));
    	sic.add(new SelectorItemInfo("entrys.revPunish"));
    	sic.add(new SelectorItemInfo("entrys.sourceSys"));
    	sic.add(new SelectorItemInfo("entrys.revId"));
    	sic.add(new SelectorItemInfo("entrys.planId"));
    	sic.add(new SelectorItemInfo("entrys.isRed"));
    	sic.add(new SelectorItemInfo("entrys.relativeRevId"));
    	sic.add(new SelectorItemInfo("entrys.preId"));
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
			sic.add(new SelectorItemInfo("entrys.supplier.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.supplier.id"));
			sic.add(new SelectorItemInfo("entrys.supplier.name"));
        	sic.add(new SelectorItemInfo("entrys.supplier.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.verPeriod"));
    	sic.add(new SelectorItemInfo("entrys.cloPeriod"));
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
    	sic.add(new SelectorItemInfo("entrys.notCancelAmount"));
    	sic.add(new SelectorItemInfo("entrys.advId"));
    	sic.add(new SelectorItemInfo("entrys.exportDate"));
    	sic.add(new SelectorItemInfo("entrys.startDate"));
    	sic.add(new SelectorItemInfo("entrys.isVerification"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.company.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.company.id"));
			sic.add(new SelectorItemInfo("entrys.company.name"));
        	sic.add(new SelectorItemInfo("entrys.company.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.noToVoucher"));
    	sic.add(new SelectorItemInfo("entrys.status"));
    	sic.add(new SelectorItemInfo("entrys.receDate"));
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
        sic.add(new SelectorItemInfo("InterNumber"));
        sic.add(new SelectorItemInfo("businessScenarios"));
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
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "ReceiptManagementEditUI");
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
        return com.kingdee.eas.custom.bills.client.ReceiptManagementEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.ReceiptManagementFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.ReceiptManagementInfo objectValue = new com.kingdee.eas.custom.bills.ReceiptManagementInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/bills/ReceiptManagement";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.bills.app.ReceiptManagementQuery");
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