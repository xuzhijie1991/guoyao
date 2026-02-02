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
public abstract class AbstractAdvanceManagementEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractAdvanceManagementEditUI.class);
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
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbusinessScenarios;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDComboBox businessScenarios;
    protected com.kingdee.eas.custom.bills.AdvanceManagementInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractAdvanceManagementEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractAdvanceManagementEditUI.class.getName());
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
        this.contbusinessScenarios = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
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
        this.contbusinessScenarios.setName("contbusinessScenarios");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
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
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol1\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol4\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol5\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>#,##0.00</c:NumberFormat></c:Style><c:Style id=\"sCol8\"><c:Protection locked=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>#,##0.00</c:NumberFormat></c:Style><c:Style id=\"sCol10\"><c:Protection locked=\"true\" hidden=\"true\" /></c:Style><c:Style id=\"sCol11\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol12\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>#,##0.00</c:NumberFormat></c:Style><c:Style id=\"sCol13\"><c:Protection locked=\"true\" hidden=\"true\" /></c:Style><c:Style id=\"sCol14\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol15\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol16\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol17\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol18\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol19\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol20\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol21\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol22\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol23\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol24\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol25\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol26\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol27\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol28\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol29\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol30\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol31\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"accountView\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"advanceBizNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"2\" t:styleID=\"sCol2\" /><t:Column t:key=\"supplier\" t:width=\"130\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"3\" t:styleID=\"sCol3\" /><t:Column t:key=\"supplierName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"4\" t:styleID=\"sCol4\" /><t:Column t:key=\"amount\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"true\" t:required=\"false\" t:index=\"5\" t:styleID=\"sCol5\" /><t:Column t:key=\"costType\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"6\" /><t:Column t:key=\"bizNumber\" t:width=\"130\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"7\" /><t:Column t:key=\"issue\" t:width=\"40\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"advanceAmount\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"eBankNumber\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"bankDate\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"cashAmount\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /><t:Column t:key=\"bankAccountName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"13\" t:styleID=\"sCol13\" /><t:Column t:key=\"remark\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"14\" t:styleID=\"sCol14\" /><t:Column t:key=\"sourceSys\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"15\" t:styleID=\"sCol15\" /><t:Column t:key=\"revId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"16\" t:styleID=\"sCol16\" /><t:Column t:key=\"verPeriod\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"17\" t:styleID=\"sCol17\" /><t:Column t:key=\"cloPeriod\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"18\" t:styleID=\"sCol18\" /><t:Column t:key=\"bankAccount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"19\" t:styleID=\"sCol19\" /><t:Column t:key=\"exportDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol20\" /><t:Column t:key=\"startDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol21\" /><t:Column t:key=\"planId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol22\" /><t:Column t:key=\"appId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol23\" /><t:Column t:key=\"rentAppId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol24\" /><t:Column t:key=\"rentPlanId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol25\" /><t:Column t:key=\"isVerification\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol26\" /><t:Column t:key=\"company\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol27\" /><t:Column t:key=\"status\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol28\" /><t:Column t:key=\"noToVoucher\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol29\" /><t:Column t:key=\"bizDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol30\" /><t:Column t:key=\"receDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol31\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{accountView}</t:Cell><t:Cell>$Resource{advanceBizNumber}</t:Cell><t:Cell>$Resource{supplier}</t:Cell><t:Cell>$Resource{supplierName}</t:Cell><t:Cell>$Resource{amount}</t:Cell><t:Cell>$Resource{costType}</t:Cell><t:Cell>$Resource{bizNumber}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{advanceAmount}</t:Cell><t:Cell>$Resource{eBankNumber}</t:Cell><t:Cell>$Resource{bankDate}</t:Cell><t:Cell>$Resource{cashAmount}</t:Cell><t:Cell>$Resource{bankAccountName}</t:Cell><t:Cell>$Resource{remark}</t:Cell><t:Cell>$Resource{sourceSys}</t:Cell><t:Cell>$Resource{revId}</t:Cell><t:Cell>$Resource{verPeriod}</t:Cell><t:Cell>$Resource{cloPeriod}</t:Cell><t:Cell>$Resource{bankAccount}</t:Cell><t:Cell>$Resource{exportDate}</t:Cell><t:Cell>$Resource{startDate}</t:Cell><t:Cell>$Resource{planId}</t:Cell><t:Cell>$Resource{appId}</t:Cell><t:Cell>$Resource{rentAppId}</t:Cell><t:Cell>$Resource{rentPlanId}</t:Cell><t:Cell>$Resource{isVerification}</t:Cell><t:Cell>$Resource{company}</t:Cell><t:Cell>$Resource{status}</t:Cell><t:Cell>$Resource{noToVoucher}</t:Cell><t:Cell>$Resource{bizDate}</t:Cell><t:Cell>$Resource{receDate}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));
        this.kdtEntrys.addKDTEditListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTEditAdapter() {
            public void editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) {
                try {
                    kdtEntrys_editStopped(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
            public void editStopping(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) {
                try {
                    kdtEntrys_editStopping(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
            public void editValueChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) {
                try {
                    kdtEntrys_editValueChanged(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });

                this.kdtEntrys.putBindContents("editData",new String[] {"id","accountView","advanceBizNumber","supplier","supplierName","amount","costType","bizNumber","issue","advanceAmount","eBankNumber","bankDate","cashAmount","bankAccountName","remark","sourceSys","revId","verPeriod","cloPeriod","bankAccount","exportDate","startDate","planId","appId","rentAppId","rentPlanId","isVerification","company","status","noToVoucher","bizDate","receDate"});


        this.kdtEntrys.checkParsed();
        final KDBizPromptBox kdtEntrys_accountView_PromptBox = new KDBizPromptBox();
        kdtEntrys_accountView_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
        kdtEntrys_accountView_PromptBox.setVisible(true);
        kdtEntrys_accountView_PromptBox.setEditable(true);
        kdtEntrys_accountView_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_accountView_PromptBox.setEditFormat("$number$");
        kdtEntrys_accountView_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_accountView_CellEditor = new KDTDefaultCellEditor(kdtEntrys_accountView_PromptBox);
        this.kdtEntrys.getColumn("accountView").setEditor(kdtEntrys_accountView_CellEditor);
        ObjectValueRender kdtEntrys_accountView_OVR = new ObjectValueRender();
        kdtEntrys_accountView_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("accountView").setRenderer(kdtEntrys_accountView_OVR);
        KDTextField kdtEntrys_advanceBizNumber_TextField = new KDTextField();
        kdtEntrys_advanceBizNumber_TextField.setName("kdtEntrys_advanceBizNumber_TextField");
        kdtEntrys_advanceBizNumber_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_advanceBizNumber_CellEditor = new KDTDefaultCellEditor(kdtEntrys_advanceBizNumber_TextField);
        this.kdtEntrys.getColumn("advanceBizNumber").setEditor(kdtEntrys_advanceBizNumber_CellEditor);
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
        KDTextField kdtEntrys_supplierName_TextField = new KDTextField();
        kdtEntrys_supplierName_TextField.setName("kdtEntrys_supplierName_TextField");
        kdtEntrys_supplierName_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_supplierName_CellEditor = new KDTDefaultCellEditor(kdtEntrys_supplierName_TextField);
        this.kdtEntrys.getColumn("supplierName").setEditor(kdtEntrys_supplierName_CellEditor);
        KDFormattedTextField kdtEntrys_amount_TextField = new KDFormattedTextField();
        kdtEntrys_amount_TextField.setName("kdtEntrys_amount_TextField");
        kdtEntrys_amount_TextField.setVisible(true);
        kdtEntrys_amount_TextField.setEditable(true);
        kdtEntrys_amount_TextField.setHorizontalAlignment(2);
        kdtEntrys_amount_TextField.setDataType(1);
        	kdtEntrys_amount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_amount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_amount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_amount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_amount_TextField);
        this.kdtEntrys.getColumn("amount").setEditor(kdtEntrys_amount_CellEditor);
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
        KDFormattedTextField kdtEntrys_advanceAmount_TextField = new KDFormattedTextField();
        kdtEntrys_advanceAmount_TextField.setName("kdtEntrys_advanceAmount_TextField");
        kdtEntrys_advanceAmount_TextField.setVisible(true);
        kdtEntrys_advanceAmount_TextField.setEditable(true);
        kdtEntrys_advanceAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_advanceAmount_TextField.setDataType(1);
        	kdtEntrys_advanceAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_advanceAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_advanceAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_advanceAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_advanceAmount_TextField);
        this.kdtEntrys.getColumn("advanceAmount").setEditor(kdtEntrys_advanceAmount_CellEditor);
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
        KDFormattedTextField kdtEntrys_cashAmount_TextField = new KDFormattedTextField();
        kdtEntrys_cashAmount_TextField.setName("kdtEntrys_cashAmount_TextField");
        kdtEntrys_cashAmount_TextField.setVisible(true);
        kdtEntrys_cashAmount_TextField.setEditable(true);
        kdtEntrys_cashAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_cashAmount_TextField.setDataType(1);
        	kdtEntrys_cashAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_cashAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_cashAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_cashAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_cashAmount_TextField);
        this.kdtEntrys.getColumn("cashAmount").setEditor(kdtEntrys_cashAmount_CellEditor);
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
        KDTextField kdtEntrys_remark_TextField = new KDTextField();
        kdtEntrys_remark_TextField.setName("kdtEntrys_remark_TextField");
        kdtEntrys_remark_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_remark_CellEditor = new KDTDefaultCellEditor(kdtEntrys_remark_TextField);
        this.kdtEntrys.getColumn("remark").setEditor(kdtEntrys_remark_CellEditor);
        KDTextField kdtEntrys_sourceSys_TextField = new KDTextField();
        kdtEntrys_sourceSys_TextField.setName("kdtEntrys_sourceSys_TextField");
        kdtEntrys_sourceSys_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_sourceSys_CellEditor = new KDTDefaultCellEditor(kdtEntrys_sourceSys_TextField);
        this.kdtEntrys.getColumn("sourceSys").setEditor(kdtEntrys_sourceSys_CellEditor);
        KDTextField kdtEntrys_revId_TextField = new KDTextField();
        kdtEntrys_revId_TextField.setName("kdtEntrys_revId_TextField");
        kdtEntrys_revId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_revId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revId_TextField);
        this.kdtEntrys.getColumn("revId").setEditor(kdtEntrys_revId_CellEditor);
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
        KDTextField kdtEntrys_planId_TextField = new KDTextField();
        kdtEntrys_planId_TextField.setName("kdtEntrys_planId_TextField");
        kdtEntrys_planId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_planId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_planId_TextField);
        this.kdtEntrys.getColumn("planId").setEditor(kdtEntrys_planId_CellEditor);
        KDTextField kdtEntrys_appId_TextField = new KDTextField();
        kdtEntrys_appId_TextField.setName("kdtEntrys_appId_TextField");
        kdtEntrys_appId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_appId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appId_TextField);
        this.kdtEntrys.getColumn("appId").setEditor(kdtEntrys_appId_CellEditor);
        KDTextField kdtEntrys_rentAppId_TextField = new KDTextField();
        kdtEntrys_rentAppId_TextField.setName("kdtEntrys_rentAppId_TextField");
        kdtEntrys_rentAppId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_rentAppId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_rentAppId_TextField);
        this.kdtEntrys.getColumn("rentAppId").setEditor(kdtEntrys_rentAppId_CellEditor);
        KDTextField kdtEntrys_rentPlanId_TextField = new KDTextField();
        kdtEntrys_rentPlanId_TextField.setName("kdtEntrys_rentPlanId_TextField");
        kdtEntrys_rentPlanId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_rentPlanId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_rentPlanId_TextField);
        this.kdtEntrys.getColumn("rentPlanId").setEditor(kdtEntrys_rentPlanId_CellEditor);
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
        KDComboBox kdtEntrys_status_ComboBox = new KDComboBox();
        kdtEntrys_status_ComboBox.setName("kdtEntrys_status_ComboBox");
        kdtEntrys_status_ComboBox.setVisible(true);
        kdtEntrys_status_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.tenantStatus").toArray());
        KDTDefaultCellEditor kdtEntrys_status_CellEditor = new KDTDefaultCellEditor(kdtEntrys_status_ComboBox);
        this.kdtEntrys.getColumn("status").setEditor(kdtEntrys_status_CellEditor);
        KDCheckBox kdtEntrys_noToVoucher_CheckBox = new KDCheckBox();
        kdtEntrys_noToVoucher_CheckBox.setName("kdtEntrys_noToVoucher_CheckBox");
        KDTDefaultCellEditor kdtEntrys_noToVoucher_CellEditor = new KDTDefaultCellEditor(kdtEntrys_noToVoucher_CheckBox);
        this.kdtEntrys.getColumn("noToVoucher").setEditor(kdtEntrys_noToVoucher_CellEditor);
        KDDatePicker kdtEntrys_bizDate_DatePicker = new KDDatePicker();
        kdtEntrys_bizDate_DatePicker.setName("kdtEntrys_bizDate_DatePicker");
        kdtEntrys_bizDate_DatePicker.setVisible(true);
        kdtEntrys_bizDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_bizDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bizDate_DatePicker);
        this.kdtEntrys.getColumn("bizDate").setEditor(kdtEntrys_bizDate_CellEditor);
        KDDatePicker kdtEntrys_receDate_DatePicker = new KDDatePicker();
        kdtEntrys_receDate_DatePicker.setName("kdtEntrys_receDate_DatePicker");
        kdtEntrys_receDate_DatePicker.setVisible(true);
        kdtEntrys_receDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_receDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_receDate_DatePicker);
        this.kdtEntrys.getColumn("receDate").setEditor(kdtEntrys_receDate_CellEditor);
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
        // businessScenarios		
        this.businessScenarios.setVisible(true);		
        this.businessScenarios.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.BusinessScenariosEnum").toArray());		
        this.businessScenarios.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtNumber,pkBizDate,txtDescription,prmtAuditor,prmtCreator,kDDateCreateTime,prmtLastUpdateUser,kDDateLastUpdateTime,kdtEntrys,businessScenarios}));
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
        contCreator.setBounds(new Rectangle(440, 546, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(440, 546, 270, 19, 0));
        contCreateTime.setBounds(new Rectangle(730, 546, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(730, 546, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(440, 577, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(440, 577, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(730, 577, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(730, 577, 270, 19, 0));
        contNumber.setBounds(new Rectangle(15, 602, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(15, 602, 270, 19, 0));
        contBizDate.setBounds(new Rectangle(440, 602, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(440, 602, 270, 19, 0));
        contDescription.setBounds(new Rectangle(730, 602, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(730, 602, 270, 19, 0));
        contAuditor.setBounds(new Rectangle(15, 550, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(15, 550, 270, 19, 0));
        kdtEntrys.setBounds(new Rectangle(15, 21, 991, 522));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, new KDLayout.Constraints(15, 21, 991, 522, KDLayout.Constraints.ANCHOR_TOP_SCALE | KDLayout.Constraints.ANCHOR_BOTTOM_SCALE | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
		kdtEntrys_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("status","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        contbusinessScenarios.setBounds(new Rectangle(664, 2, 270, 19));
        this.add(contbusinessScenarios, new KDLayout.Constraints(664, 2, 270, 19, 0));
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
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.accountView", java.lang.Object.class, this.kdtEntrys, "accountView.text");
		dataBinder.registerBinding("entrys.bizNumber", java.lang.Object.class, this.kdtEntrys, "bizNumber.text");
		dataBinder.registerBinding("entrys.supplier", java.lang.Object.class, this.kdtEntrys, "supplier.text");
		dataBinder.registerBinding("entrys.amount", java.math.BigDecimal.class, this.kdtEntrys, "amount.text");
		dataBinder.registerBinding("entrys.advanceBizNumber", String.class, this.kdtEntrys, "advanceBizNumber.text");
		dataBinder.registerBinding("entrys.issue", String.class, this.kdtEntrys, "issue.text");
		dataBinder.registerBinding("entrys.advanceAmount", java.math.BigDecimal.class, this.kdtEntrys, "advanceAmount.text");
		dataBinder.registerBinding("entrys.eBankNumber", String.class, this.kdtEntrys, "eBankNumber.text");
		dataBinder.registerBinding("entrys.bankDate", java.util.Date.class, this.kdtEntrys, "bankDate.text");
		dataBinder.registerBinding("entrys.cashAmount", java.math.BigDecimal.class, this.kdtEntrys, "cashAmount.text");
		dataBinder.registerBinding("entrys.bankAccount", String.class, this.kdtEntrys, "bankAccount.text");
		dataBinder.registerBinding("entrys.supplierName", String.class, this.kdtEntrys, "supplierName.text");
		dataBinder.registerBinding("entrys.costType", java.lang.Object.class, this.kdtEntrys, "costType.text");
		dataBinder.registerBinding("entrys.remark", String.class, this.kdtEntrys, "remark.text");
		dataBinder.registerBinding("entrys.sourceSys", String.class, this.kdtEntrys, "sourceSys.text");
		dataBinder.registerBinding("entrys.revId", String.class, this.kdtEntrys, "revId.text");
		dataBinder.registerBinding("entrys.verPeriod", String.class, this.kdtEntrys, "verPeriod.text");
		dataBinder.registerBinding("entrys.cloPeriod", String.class, this.kdtEntrys, "cloPeriod.text");
		dataBinder.registerBinding("entrys.bankAccountName", java.lang.Object.class, this.kdtEntrys, "bankAccountName.text");
		dataBinder.registerBinding("entrys.exportDate", java.util.Date.class, this.kdtEntrys, "exportDate.text");
		dataBinder.registerBinding("entrys.startDate", java.util.Date.class, this.kdtEntrys, "startDate.text");
		dataBinder.registerBinding("entrys.planId", String.class, this.kdtEntrys, "planId.text");
		dataBinder.registerBinding("entrys.appId", String.class, this.kdtEntrys, "appId.text");
		dataBinder.registerBinding("entrys.rentAppId", String.class, this.kdtEntrys, "rentAppId.text");
		dataBinder.registerBinding("entrys.rentPlanId", String.class, this.kdtEntrys, "rentPlanId.text");
		dataBinder.registerBinding("entrys.isVerification", boolean.class, this.kdtEntrys, "isVerification.text");
		dataBinder.registerBinding("entrys.company", java.lang.Object.class, this.kdtEntrys, "company.text");
		dataBinder.registerBinding("entrys.status", com.kingdee.util.enums.Enum.class, this.kdtEntrys, "status.text");
		dataBinder.registerBinding("entrys.noToVoucher", boolean.class, this.kdtEntrys, "noToVoucher.text");
		dataBinder.registerBinding("entrys.bizDate", java.util.Date.class, this.kdtEntrys, "bizDate.text");
		dataBinder.registerBinding("entrys.receDate", java.util.Date.class, this.kdtEntrys, "receDate.text");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("businessScenarios", com.kingdee.eas.custom.businessbills.BusinessScenariosEnum.class, this.businessScenarios, "selectedItem");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.AdvanceManagementEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.bills.AdvanceManagementInfo)ov;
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
		getValidateHelper().registerBindProperty("entrys.accountView", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bizNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.supplier", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.amount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.advanceBizNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.advanceAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.eBankNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bankDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.cashAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bankAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.supplierName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.remark", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.sourceSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.verPeriod", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.cloPeriod", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bankAccountName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.exportDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.planId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.rentAppId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.rentPlanId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.isVerification", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.status", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.noToVoucher", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.receDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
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
     * output kdtEntrys_editStopped method
     */
    protected void kdtEntrys_editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
    {
    }

    /**
     * output kdtEntrys_editStopping method
     */
    protected void kdtEntrys_editStopping(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
    {
    }

    /**
     * output kdtEntrys_editValueChanged method
     */
    protected void kdtEntrys_editValueChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.accountView.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.accountView.id"));
			sic.add(new SelectorItemInfo("entrys.accountView.name"));
        	sic.add(new SelectorItemInfo("entrys.accountView.number"));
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.supplier.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.supplier.id"));
			sic.add(new SelectorItemInfo("entrys.supplier.name"));
        	sic.add(new SelectorItemInfo("entrys.supplier.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.amount"));
    	sic.add(new SelectorItemInfo("entrys.advanceBizNumber"));
    	sic.add(new SelectorItemInfo("entrys.issue"));
    	sic.add(new SelectorItemInfo("entrys.advanceAmount"));
    	sic.add(new SelectorItemInfo("entrys.eBankNumber"));
    	sic.add(new SelectorItemInfo("entrys.bankDate"));
    	sic.add(new SelectorItemInfo("entrys.cashAmount"));
    	sic.add(new SelectorItemInfo("entrys.bankAccount"));
    	sic.add(new SelectorItemInfo("entrys.supplierName"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.costType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.costType.id"));
			sic.add(new SelectorItemInfo("entrys.costType.name"));
        	sic.add(new SelectorItemInfo("entrys.costType.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.remark"));
    	sic.add(new SelectorItemInfo("entrys.sourceSys"));
    	sic.add(new SelectorItemInfo("entrys.revId"));
    	sic.add(new SelectorItemInfo("entrys.verPeriod"));
    	sic.add(new SelectorItemInfo("entrys.cloPeriod"));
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
    	sic.add(new SelectorItemInfo("entrys.exportDate"));
    	sic.add(new SelectorItemInfo("entrys.startDate"));
    	sic.add(new SelectorItemInfo("entrys.planId"));
    	sic.add(new SelectorItemInfo("entrys.appId"));
    	sic.add(new SelectorItemInfo("entrys.rentAppId"));
    	sic.add(new SelectorItemInfo("entrys.rentPlanId"));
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
    	sic.add(new SelectorItemInfo("entrys.status"));
    	sic.add(new SelectorItemInfo("entrys.noToVoucher"));
    	sic.add(new SelectorItemInfo("entrys.bizDate"));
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
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "AdvanceManagementEditUI");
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
        return com.kingdee.eas.custom.bills.client.AdvanceManagementEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.AdvanceManagementFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.AdvanceManagementInfo objectValue = new com.kingdee.eas.custom.bills.AdvanceManagementInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/bills/AdvanceManagement";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.bills.app.AdvanceManagementQuery");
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