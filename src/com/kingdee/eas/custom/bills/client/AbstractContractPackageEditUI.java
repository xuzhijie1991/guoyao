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
public abstract class AbstractContractPackageEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractContractPackageEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contassetBundleName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpacketDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepartureDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbackDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contissueDate;
    protected com.kingdee.bos.ctrl.swing.KDTabbedPane kDTabbedPane1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtassetBundleName;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkpacketDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkdepartureDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkbackDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkissueDate;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel2;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel1;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtRentCount;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtRentCount_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton countData;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton importExcel;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton export;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDRefreshBase;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton refreshVoucher;
    protected com.kingdee.eas.custom.bills.ContractPackageInfo editData = null;
    protected countAmount countAmount = null;
    protected refreshBase refreshBase = null;
    protected refreshVouch refreshVouch = null;
    protected actionExportEdit actionExportEdit = null;
    protected actionImportEdit actionImportEdit = null;
    /**
     * output class constructor
     */
    public AbstractContractPackageEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractContractPackageEditUI.class.getName());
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
        //countAmount
        this.countAmount = new countAmount(this);
        getActionManager().registerAction("countAmount", countAmount);
         this.countAmount.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //refreshBase
        this.refreshBase = new refreshBase(this);
        getActionManager().registerAction("refreshBase", refreshBase);
         this.refreshBase.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //refreshVouch
        this.refreshVouch = new refreshVouch(this);
        getActionManager().registerAction("refreshVouch", refreshVouch);
         this.refreshVouch.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionExportEdit
        this.actionExportEdit = new actionExportEdit(this);
        getActionManager().registerAction("actionExportEdit", actionExportEdit);
         this.actionExportEdit.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionImportEdit
        this.actionImportEdit = new actionImportEdit(this);
        getActionManager().registerAction("actionImportEdit", actionImportEdit);
         this.actionImportEdit.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.contCreator = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCreateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateUser = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contassetBundleName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpacketDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepartureDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbackDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contissueDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDTabbedPane1 = new com.kingdee.bos.ctrl.swing.KDTabbedPane();
        this.contNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtassetBundleName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkpacketDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkdepartureDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkbackDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkissueDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.kDPanel2 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kDPanel1 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtRentCount = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.countData = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.importExcel = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.export = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDRefreshBase = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.refreshVoucher = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.contassetBundleName.setName("contassetBundleName");
        this.contpacketDate.setName("contpacketDate");
        this.contdepartureDate.setName("contdepartureDate");
        this.contbackDate.setName("contbackDate");
        this.contissueDate.setName("contissueDate");
        this.kDTabbedPane1.setName("kDTabbedPane1");
        this.contNumber.setName("contNumber");
        this.contcompany.setName("contcompany");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.txtassetBundleName.setName("txtassetBundleName");
        this.pkpacketDate.setName("pkpacketDate");
        this.pkdepartureDate.setName("pkdepartureDate");
        this.pkbackDate.setName("pkbackDate");
        this.pkissueDate.setName("pkissueDate");
        this.kDPanel2.setName("kDPanel2");
        this.kDPanel1.setName("kDPanel1");
        this.kdtEntrys.setName("kdtEntrys");
        this.kdtRentCount.setName("kdtRentCount");
        this.txtNumber.setName("txtNumber");
        this.prmtcompany.setName("prmtcompany");
        this.countData.setName("countData");
        this.importExcel.setName("importExcel");
        this.export.setName("export");
        this.kDRefreshBase.setName("kDRefreshBase");
        this.refreshVoucher.setName("refreshVoucher");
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
        // contassetBundleName		
        this.contassetBundleName.setBoundLabelText(resHelper.getString("contassetBundleName.boundLabelText"));		
        this.contassetBundleName.setBoundLabelLength(100);		
        this.contassetBundleName.setBoundLabelUnderline(true);		
        this.contassetBundleName.setVisible(true);
        // contpacketDate		
        this.contpacketDate.setBoundLabelText(resHelper.getString("contpacketDate.boundLabelText"));		
        this.contpacketDate.setBoundLabelLength(100);		
        this.contpacketDate.setBoundLabelUnderline(true);		
        this.contpacketDate.setVisible(true);
        // contdepartureDate		
        this.contdepartureDate.setBoundLabelText(resHelper.getString("contdepartureDate.boundLabelText"));		
        this.contdepartureDate.setBoundLabelLength(100);		
        this.contdepartureDate.setBoundLabelUnderline(true);		
        this.contdepartureDate.setVisible(true);
        // contbackDate		
        this.contbackDate.setBoundLabelText(resHelper.getString("contbackDate.boundLabelText"));		
        this.contbackDate.setBoundLabelLength(100);		
        this.contbackDate.setBoundLabelUnderline(true);		
        this.contbackDate.setVisible(true);
        // contissueDate		
        this.contissueDate.setBoundLabelText(resHelper.getString("contissueDate.boundLabelText"));		
        this.contissueDate.setBoundLabelLength(100);		
        this.contissueDate.setBoundLabelUnderline(true);		
        this.contissueDate.setVisible(true);
        // kDTabbedPane1
        // contNumber		
        this.contNumber.setBoundLabelText(resHelper.getString("contNumber.boundLabelText"));		
        this.contNumber.setBoundLabelLength(100);		
        this.contNumber.setBoundLabelUnderline(true);		
        this.contNumber.setVisible(false);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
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
        // pkBizDate		
        this.pkBizDate.setEnabled(true);
        // txtDescription		
        this.txtDescription.setMaxLength(80);
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);
        // txtassetBundleName		
        this.txtassetBundleName.setHorizontalAlignment(2);		
        this.txtassetBundleName.setMaxLength(100);		
        this.txtassetBundleName.setRequired(true);
        // pkpacketDate		
        this.pkpacketDate.setRequired(false);
        // pkdepartureDate		
        this.pkdepartureDate.setRequired(false);
        this.pkdepartureDate.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    pkdepartureDate_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // pkbackDate		
        this.pkbackDate.setRequired(false);
        // pkissueDate		
        this.pkissueDate.setRequired(false);
        // kDPanel2
        // kDPanel1
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"contractNo\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" /><t:Column t:key=\"issue\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" /><t:Column t:key=\"appDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"appRent\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"appPrincipal\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{contractNo}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{appDate}</t:Cell><t:Cell>$Resource{appRent}</t:Cell><t:Cell>$Resource{appPrincipal}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));
        this.kdtEntrys.addKDTEditListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTEditAdapter() {
            public void editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) {
                try {
                    kdtEntrys_editStopped(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });

                this.kdtEntrys.putBindContents("editData",new String[] {"id","contractNo","issue","appDate","appRent","appPrincipal"});


        this.kdtEntrys.checkParsed();
        final KDBizPromptBox kdtEntrys_contractNo_PromptBox = new KDBizPromptBox();
        kdtEntrys_contractNo_PromptBox.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");
        kdtEntrys_contractNo_PromptBox.setVisible(true);
        kdtEntrys_contractNo_PromptBox.setEditable(true);
        kdtEntrys_contractNo_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_contractNo_PromptBox.setEditFormat("$number$");
        kdtEntrys_contractNo_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_contractNo_CellEditor = new KDTDefaultCellEditor(kdtEntrys_contractNo_PromptBox);
        this.kdtEntrys.getColumn("contractNo").setEditor(kdtEntrys_contractNo_CellEditor);
        ObjectValueRender kdtEntrys_contractNo_OVR = new ObjectValueRender();
        kdtEntrys_contractNo_OVR.setFormat(new BizDataFormat("$number$"));
        this.kdtEntrys.getColumn("contractNo").setRenderer(kdtEntrys_contractNo_OVR);
        KDTextField kdtEntrys_issue_TextField = new KDTextField();
        kdtEntrys_issue_TextField.setName("kdtEntrys_issue_TextField");
        kdtEntrys_issue_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_issue_CellEditor = new KDTDefaultCellEditor(kdtEntrys_issue_TextField);
        this.kdtEntrys.getColumn("issue").setEditor(kdtEntrys_issue_CellEditor);
        KDDatePicker kdtEntrys_appDate_DatePicker = new KDDatePicker();
        kdtEntrys_appDate_DatePicker.setName("kdtEntrys_appDate_DatePicker");
        kdtEntrys_appDate_DatePicker.setVisible(true);
        kdtEntrys_appDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_appDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appDate_DatePicker);
        this.kdtEntrys.getColumn("appDate").setEditor(kdtEntrys_appDate_CellEditor);
        KDFormattedTextField kdtEntrys_appRent_TextField = new KDFormattedTextField();
        kdtEntrys_appRent_TextField.setName("kdtEntrys_appRent_TextField");
        kdtEntrys_appRent_TextField.setVisible(true);
        kdtEntrys_appRent_TextField.setEditable(true);
        kdtEntrys_appRent_TextField.setHorizontalAlignment(2);
        kdtEntrys_appRent_TextField.setDataType(1);
        	kdtEntrys_appRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_appRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_appRent_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_appRent_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appRent_TextField);
        this.kdtEntrys.getColumn("appRent").setEditor(kdtEntrys_appRent_CellEditor);
        KDFormattedTextField kdtEntrys_appPrincipal_TextField = new KDFormattedTextField();
        kdtEntrys_appPrincipal_TextField.setName("kdtEntrys_appPrincipal_TextField");
        kdtEntrys_appPrincipal_TextField.setVisible(true);
        kdtEntrys_appPrincipal_TextField.setEditable(true);
        kdtEntrys_appPrincipal_TextField.setHorizontalAlignment(2);
        kdtEntrys_appPrincipal_TextField.setDataType(1);
        	kdtEntrys_appPrincipal_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_appPrincipal_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_appPrincipal_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_appPrincipal_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appPrincipal_TextField);
        this.kdtEntrys.getColumn("appPrincipal").setEditor(kdtEntrys_appPrincipal_CellEditor);
        // kdtRentCount
		String kdtRentCountStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"contractNo\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"pacRentCount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"pacPrinCount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{contractNo}</t:Cell><t:Cell>$Resource{pacRentCount}</t:Cell><t:Cell>$Resource{pacPrinCount}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtRentCount.setFormatXml(resHelper.translateString("kdtRentCount",kdtRentCountStrXML));
        this.kdtRentCount.addKDTEditListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTEditAdapter() {
            public void editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) {
                try {
                    kdtRentCount_editStopped(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });

                this.kdtRentCount.putBindContents("editData",new String[] {"seq","contractNo","pacRentCount","pacPrinCount"});


        this.kdtRentCount.checkParsed();
        final KDBizPromptBox kdtRentCount_contractNo_PromptBox = new KDBizPromptBox();
        kdtRentCount_contractNo_PromptBox.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");
        kdtRentCount_contractNo_PromptBox.setVisible(true);
        kdtRentCount_contractNo_PromptBox.setEditable(true);
        kdtRentCount_contractNo_PromptBox.setDisplayFormat("$number$");
        kdtRentCount_contractNo_PromptBox.setEditFormat("$number$");
        kdtRentCount_contractNo_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRentCount_contractNo_CellEditor = new KDTDefaultCellEditor(kdtRentCount_contractNo_PromptBox);
        this.kdtRentCount.getColumn("contractNo").setEditor(kdtRentCount_contractNo_CellEditor);
        ObjectValueRender kdtRentCount_contractNo_OVR = new ObjectValueRender();
        kdtRentCount_contractNo_OVR.setFormat(new BizDataFormat("$number$"));
        this.kdtRentCount.getColumn("contractNo").setRenderer(kdtRentCount_contractNo_OVR);
        KDFormattedTextField kdtRentCount_pacRentCount_TextField = new KDFormattedTextField();
        kdtRentCount_pacRentCount_TextField.setName("kdtRentCount_pacRentCount_TextField");
        kdtRentCount_pacRentCount_TextField.setVisible(true);
        kdtRentCount_pacRentCount_TextField.setEditable(true);
        kdtRentCount_pacRentCount_TextField.setHorizontalAlignment(2);
        kdtRentCount_pacRentCount_TextField.setDataType(1);
        	kdtRentCount_pacRentCount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRentCount_pacRentCount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRentCount_pacRentCount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentCount_pacRentCount_CellEditor = new KDTDefaultCellEditor(kdtRentCount_pacRentCount_TextField);
        this.kdtRentCount.getColumn("pacRentCount").setEditor(kdtRentCount_pacRentCount_CellEditor);
        KDFormattedTextField kdtRentCount_pacPrinCount_TextField = new KDFormattedTextField();
        kdtRentCount_pacPrinCount_TextField.setName("kdtRentCount_pacPrinCount_TextField");
        kdtRentCount_pacPrinCount_TextField.setVisible(true);
        kdtRentCount_pacPrinCount_TextField.setEditable(true);
        kdtRentCount_pacPrinCount_TextField.setHorizontalAlignment(2);
        kdtRentCount_pacPrinCount_TextField.setDataType(1);
        	kdtRentCount_pacPrinCount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRentCount_pacPrinCount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRentCount_pacPrinCount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentCount_pacPrinCount_CellEditor = new KDTDefaultCellEditor(kdtRentCount_pacPrinCount_TextField);
        this.kdtRentCount.getColumn("pacPrinCount").setEditor(kdtRentCount_pacPrinCount_CellEditor);
        // txtNumber		
        this.txtNumber.setMaxLength(80);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setVisible(true);		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$number$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(true);
        this.prmtcompany.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    prmtcompany_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // countData
        this.countData.setAction((IItemAction)ActionProxyFactory.getProxy(countAmount, new Class[] { IItemAction.class }, getServiceContext()));		
        this.countData.setText(resHelper.getString("countData.text"));
        this.countData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    countData_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // importExcel
        this.importExcel.setAction((IItemAction)ActionProxyFactory.getProxy(actionImportEdit, new Class[] { IItemAction.class }, getServiceContext()));		
        this.importExcel.setText(resHelper.getString("importExcel.text"));
        this.importExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    importExcel_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // export
        this.export.setAction((IItemAction)ActionProxyFactory.getProxy(actionExportEdit, new Class[] { IItemAction.class }, getServiceContext()));		
        this.export.setText(resHelper.getString("export.text"));
        this.export.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    export_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDRefreshBase
        this.kDRefreshBase.setAction((IItemAction)ActionProxyFactory.getProxy(refreshBase, new Class[] { IItemAction.class }, getServiceContext()));		
        this.kDRefreshBase.setText(resHelper.getString("kDRefreshBase.text"));
        this.kDRefreshBase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDRefreshBase_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // refreshVoucher
        this.refreshVoucher.setAction((IItemAction)ActionProxyFactory.getProxy(refreshVouch, new Class[] { IItemAction.class }, getServiceContext()));		
        this.refreshVoucher.setText(resHelper.getString("refreshVoucher.text"));		
        this.refreshVoucher.setEnabled(false);
        this.refreshVoucher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    refreshVoucher_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtassetBundleName,pkpacketDate,pkdepartureDate,pkbackDate,kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txtNumber,pkissueDate,kdtEntrys,kdtRentCount,prmtcompany}));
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
        contCreator.setBounds(new Rectangle(301, 571, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(301, 571, 270, 19, 0));
        contCreateTime.setBounds(new Rectangle(591, 571, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(591, 571, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(301, 602, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(301, 602, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(591, 602, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(591, 602, 270, 19, 0));
        contBizDate.setBounds(new Rectangle(12, 583, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(12, 583, 270, 19, 0));
        contDescription.setBounds(new Rectangle(11, 603, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(11, 603, 270, 19, 0));
        contAuditor.setBounds(new Rectangle(13, 564, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(13, 564, 270, 19, 0));
        contassetBundleName.setBounds(new Rectangle(13, 7, 270, 19));
        this.add(contassetBundleName, new KDLayout.Constraints(13, 7, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpacketDate.setBounds(new Rectangle(13, 35, 270, 19));
        this.add(contpacketDate, new KDLayout.Constraints(13, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepartureDate.setBounds(new Rectangle(645, 35, 270, 19));
        this.add(contdepartureDate, new KDLayout.Constraints(645, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbackDate.setBounds(new Rectangle(333, 7, 270, 19));
        this.add(contbackDate, new KDLayout.Constraints(333, 7, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contissueDate.setBounds(new Rectangle(333, 35, 270, 19));
        this.add(contissueDate, new KDLayout.Constraints(333, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDTabbedPane1.setBounds(new Rectangle(3, 59, 1006, 497));
        this.add(kDTabbedPane1, new KDLayout.Constraints(3, 59, 1006, 497, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        contNumber.setBounds(new Rectangle(884, 572, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(884, 572, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcompany.setBounds(new Rectangle(645, 7, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(645, 7, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //contCreator
        contCreator.setBoundEditor(prmtCreator);
        //contCreateTime
        contCreateTime.setBoundEditor(kDDateCreateTime);
        //contLastUpdateUser
        contLastUpdateUser.setBoundEditor(prmtLastUpdateUser);
        //contLastUpdateTime
        contLastUpdateTime.setBoundEditor(kDDateLastUpdateTime);
        //contBizDate
        contBizDate.setBoundEditor(pkBizDate);
        //contDescription
        contDescription.setBoundEditor(txtDescription);
        //contAuditor
        contAuditor.setBoundEditor(prmtAuditor);
        //contassetBundleName
        contassetBundleName.setBoundEditor(txtassetBundleName);
        //contpacketDate
        contpacketDate.setBoundEditor(pkpacketDate);
        //contdepartureDate
        contdepartureDate.setBoundEditor(pkdepartureDate);
        //contbackDate
        contbackDate.setBoundEditor(pkbackDate);
        //contissueDate
        contissueDate.setBoundEditor(pkissueDate);
        //kDTabbedPane1
        kDTabbedPane1.add(kDPanel2, resHelper.getString("kDPanel2.constraints"));
        kDTabbedPane1.add(kDPanel1, resHelper.getString("kDPanel1.constraints"));
        //kDPanel2
        kDPanel2.setLayout(new KDLayout());
        kDPanel2.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1005, 464));        kdtEntrys.setBounds(new Rectangle(4, 3, 993, 419));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.bills.ContractPackageEntryInfo(),null,false);
        kDPanel2.add(kdtEntrys_detailPanel, new KDLayout.Constraints(4, 3, 993, 419, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        //kDPanel1
        kDPanel1.setLayout(new KDLayout());
        kDPanel1.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1005, 464));        kdtRentCount.setBounds(new Rectangle(8, 4, 991, 454));
        kdtRentCount_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtRentCount,new com.kingdee.eas.custom.bills.ContractPackageRentCountInfo(),null,false);
        kDPanel1.add(kdtRentCount_detailPanel, new KDLayout.Constraints(8, 4, 991, 454, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        //contNumber
        contNumber.setBoundEditor(txtNumber);
        //contcompany
        contcompany.setBoundEditor(prmtcompany);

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
        this.toolBar.add(countData);
        this.toolBar.add(importExcel);
        this.toolBar.add(export);
        this.toolBar.add(kDRefreshBase);
        this.toolBar.add(refreshVoucher);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("assetBundleName", String.class, this.txtassetBundleName, "text");
		dataBinder.registerBinding("packetDate", java.util.Date.class, this.pkpacketDate, "value");
		dataBinder.registerBinding("departureDate", java.util.Date.class, this.pkdepartureDate, "value");
		dataBinder.registerBinding("backDate", java.util.Date.class, this.pkbackDate, "value");
		dataBinder.registerBinding("issueDate", java.util.Date.class, this.pkissueDate, "value");
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtEntrys, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.bills.ContractPackageEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.contractNo", java.lang.Object.class, this.kdtEntrys, "contractNo.text");
		dataBinder.registerBinding("entrys.issue", String.class, this.kdtEntrys, "issue.text");
		dataBinder.registerBinding("entrys.appDate", java.util.Date.class, this.kdtEntrys, "appDate.text");
		dataBinder.registerBinding("entrys.appRent", java.math.BigDecimal.class, this.kdtEntrys, "appRent.text");
		dataBinder.registerBinding("entrys.appPrincipal", java.math.BigDecimal.class, this.kdtEntrys, "appPrincipal.text");
		dataBinder.registerBinding("RentCount.seq", int.class, this.kdtRentCount, "seq.text");
		dataBinder.registerBinding("RentCount", com.kingdee.eas.custom.bills.ContractPackageRentCountInfo.class, this.kdtRentCount, "userObject");
		dataBinder.registerBinding("RentCount.pacRentCount", java.math.BigDecimal.class, this.kdtRentCount, "pacRentCount.text");
		dataBinder.registerBinding("RentCount.pacPrinCount", java.math.BigDecimal.class, this.kdtRentCount, "pacPrinCount.text");
		dataBinder.registerBinding("RentCount.contractNo", java.lang.Object.class, this.kdtRentCount, "contractNo.text");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.ContractPackageEditUIHandler";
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
        this.txtassetBundleName.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.bills.ContractPackageInfo)ov;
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
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("assetBundleName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("packetDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("departureDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("backDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("issueDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.contractNo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appPrincipal", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RentCount.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RentCount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RentCount.pacRentCount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RentCount.pacPrinCount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RentCount.contractNo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    		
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
     * output pkdepartureDate_dataChanged method
     */
    protected void pkdepartureDate_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output kdtEntrys_editStopped method
     */
    protected void kdtEntrys_editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
    {
    }

    /**
     * output kdtRentCount_editStopped method
     */
    protected void kdtRentCount_editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
    {
    }

    /**
     * output prmtcompany_dataChanged method
     */
    protected void prmtcompany_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output countData_actionPerformed method
     */
    protected void countData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output importExcel_actionPerformed method
     */
    protected void importExcel_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output export_actionPerformed method
     */
    protected void export_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDRefreshBase_actionPerformed method
     */
    protected void kDRefreshBase_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output refreshVoucher_actionPerformed method
     */
    protected void refreshVoucher_actionPerformed(java.awt.event.ActionEvent e) throws Exception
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
        sic.add(new SelectorItemInfo("assetBundleName"));
        sic.add(new SelectorItemInfo("packetDate"));
        sic.add(new SelectorItemInfo("departureDate"));
        sic.add(new SelectorItemInfo("backDate"));
        sic.add(new SelectorItemInfo("issueDate"));
    	sic.add(new SelectorItemInfo("entrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.*"));
		}
		else{
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.contractNo.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.contractNo.id"));
			sic.add(new SelectorItemInfo("entrys.contractNo.number"));
			sic.add(new SelectorItemInfo("entrys.contractNo.name"));
		}
    	sic.add(new SelectorItemInfo("entrys.issue"));
    	sic.add(new SelectorItemInfo("entrys.appDate"));
    	sic.add(new SelectorItemInfo("entrys.appRent"));
    	sic.add(new SelectorItemInfo("entrys.appPrincipal"));
    	sic.add(new SelectorItemInfo("RentCount.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RentCount.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("RentCount.pacRentCount"));
    	sic.add(new SelectorItemInfo("RentCount.pacPrinCount"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RentCount.contractNo.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("RentCount.contractNo.id"));
			sic.add(new SelectorItemInfo("RentCount.contractNo.number"));
			sic.add(new SelectorItemInfo("RentCount.contractNo.name"));
		}
        sic.add(new SelectorItemInfo("number"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("company.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("company.id"));
        	sic.add(new SelectorItemInfo("company.number"));
        	sic.add(new SelectorItemInfo("company.name"));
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
    	

    /**
     * output countAmount_actionPerformed method
     */
    public void countAmount_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output refreshBase_actionPerformed method
     */
    public void refreshBase_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output refreshVouch_actionPerformed method
     */
    public void refreshVouch_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionExportEdit_actionPerformed method
     */
    public void actionExportEdit_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionImportEdit_actionPerformed method
     */
    public void actionImportEdit_actionPerformed(ActionEvent e) throws Exception
    {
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
	public RequestContext preparecountAmount(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPreparecountAmount() {
    	return false;
    }
	public RequestContext preparerefreshBase(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPreparerefreshBase() {
    	return false;
    }
	public RequestContext preparerefreshVouch(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPreparerefreshVouch() {
    	return false;
    }
	public RequestContext prepareactionExportEdit(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareactionExportEdit() {
    	return false;
    }
	public RequestContext prepareactionImportEdit(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareactionImportEdit() {
    	return false;
    }

    /**
     * output countAmount class
     */     
    protected class countAmount extends ItemAction {     
    
        public countAmount()
        {
            this(null);
        }

        public countAmount(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("countAmount.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("countAmount.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("countAmount.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractContractPackageEditUI.this, "countAmount", "countAmount_actionPerformed", e);
        }
    }

    /**
     * output refreshBase class
     */     
    protected class refreshBase extends ItemAction {     
    
        public refreshBase()
        {
            this(null);
        }

        public refreshBase(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("refreshBase.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("refreshBase.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("refreshBase.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractContractPackageEditUI.this, "refreshBase", "refreshBase_actionPerformed", e);
        }
    }

    /**
     * output refreshVouch class
     */     
    protected class refreshVouch extends ItemAction {     
    
        public refreshVouch()
        {
            this(null);
        }

        public refreshVouch(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("refreshVouch.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("refreshVouch.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("refreshVouch.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractContractPackageEditUI.this, "refreshVouch", "refreshVouch_actionPerformed", e);
        }
    }

    /**
     * output actionExportEdit class
     */     
    protected class actionExportEdit extends ItemAction {     
    
        public actionExportEdit()
        {
            this(null);
        }

        public actionExportEdit(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("actionExportEdit.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("actionExportEdit.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("actionExportEdit.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractContractPackageEditUI.this, "actionExportEdit", "actionExportEdit_actionPerformed", e);
        }
    }

    /**
     * output actionImportEdit class
     */     
    protected class actionImportEdit extends ItemAction {     
    
        public actionImportEdit()
        {
            this(null);
        }

        public actionImportEdit(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("actionImportEdit.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("actionImportEdit.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("actionImportEdit.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractContractPackageEditUI.this, "actionImportEdit", "actionImportEdit_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "ContractPackageEditUI");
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
        return com.kingdee.eas.custom.bills.client.ContractPackageEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.ContractPackageFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.ContractPackageInfo objectValue = new com.kingdee.eas.custom.bills.ContractPackageInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/bills/ContractPackage";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.bills.app.ContractPackageQuery");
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
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}