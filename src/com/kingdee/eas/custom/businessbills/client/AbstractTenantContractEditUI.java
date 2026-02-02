/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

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
public abstract class AbstractTenantContractEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractTenantContractEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTabbedPane panelEntrys;
    protected com.kingdee.bos.ctrl.swing.KDTabbedPane tabPanelMain;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contexportRate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsupplier;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDPanel rentTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel revTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel revCalTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel cashTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel RentChangeTab;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtRentEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtRentEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtRevEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtRevEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton aboutEBank;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtRevCalEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtRevCalEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtCashEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtCashEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtOtherEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtOtherEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDPanel panelBase;
    protected com.kingdee.bos.ctrl.swing.KDPanel panelSub;
    protected com.kingdee.bos.ctrl.swing.KDPanel invDateils;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalRent;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalInterest;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalInterestNoTax;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenant;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnetfinancing;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrebate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcharge;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contconsult;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conthirePurchase;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continitialPayment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdeposit;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteuipment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contexportDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpublishDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpackageDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpackage;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterestState;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteleasingId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpremiumIn;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpremiumOut;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestWay;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contIRR;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contXIRR;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterestRate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherOut;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contimportDate;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisNotShare;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsysSource;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstatus;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsuppliers;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepartStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizTypeDisplay;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contchangeDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contproject;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenantStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprovince;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrefFeeType;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherAmount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalRent;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalInterest;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalInterestNoTax;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmttenant;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnetfinancing;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrebate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcharge;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtconsult;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txthirePurchase;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinitialPayment;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtdeposit;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txteuipment;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkendDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkexportDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkpublishDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkpackageDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtpackage;
    protected com.kingdee.bos.ctrl.swing.KDComboBox interestState;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteleasingId;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtpremiumIn;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtpremiumOut;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestWay;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestTime;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtIRR;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtXIRR;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinterestRate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherOut;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkimportDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsysSource;
    protected com.kingdee.bos.ctrl.swing.KDComboBox status;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsuppliers;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtdepartStr;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizTypeDisplay;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkchangeDate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtproject;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttenantStr;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprovince;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtrefFeeType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contname;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprojectNum;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisImport;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepartment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsubDepartment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contInvestment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryG1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryG2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryG3;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisLast;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisCheck;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpayType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contversion;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsourceSys;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contalsoRentInt;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprojectName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprojectNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contIRR_ele;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contXIRR_ele;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterestRate_ele;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestWay_ele;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestTime_ele;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkeasClose;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizDepartStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsubBizDepartStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrelateBizNo;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreceDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtname;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprojectNum;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtdepartment;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtsubDepartment;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtInvestment;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryG1;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryG2;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryG3;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtpayType;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtversion;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsourceSys;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtalsoRentInt;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprojectName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprojectNumber;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtIRR_ele;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtXIRR_ele;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinterestRate_ele;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestWay_ele;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestTime_ele;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtbizDepartStr;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsubBizDepartStr;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtrelateBizNo;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkreceDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continvType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contaddress;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttaxCoding;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contopenBank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcardBank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttelephone;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttaxerTyper;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepart;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisElectronicInvoice;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdept;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenBizType;
    protected com.kingdee.bos.ctrl.swing.KDComboBox invType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtaddress;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttaxCoding;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtopenBank;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcardBank;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttelephone;
    protected com.kingdee.bos.ctrl.swing.KDComboBox taxerTyper;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtdepart;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtdept;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmttenBizType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtexportRate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtsupplier;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton exportData;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton newExport;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton newImport;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnBillEdit;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDCalculateIncome;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnRentChange;
    protected com.kingdee.eas.custom.businessbills.TenantContractInfo editData = null;
    protected ActionBillEdit actionBillEdit = null;
    protected ActionIncDisCal actionIncDisCal = null;
    protected ActionRentChange actionRentChange = null;
    protected ActionGenerateChangeManage actionGenerateChangeManage = null;
    protected ActionGenerateRentCreat actionGenerateRentCreat = null;
    protected ActionExportData actionExportData = null;
    protected ActionNewExport actionNewExport = null;
    protected ActionNewImport actionNewImport = null;
    /**
     * output class constructor
     */
    public AbstractTenantContractEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractTenantContractEditUI.class.getName());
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
        //actionBillEdit
        this.actionBillEdit = new ActionBillEdit(this);
        getActionManager().registerAction("actionBillEdit", actionBillEdit);
         this.actionBillEdit.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionIncDisCal
        this.actionIncDisCal = new ActionIncDisCal(this);
        getActionManager().registerAction("actionIncDisCal", actionIncDisCal);
         this.actionIncDisCal.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionRentChange
        this.actionRentChange = new ActionRentChange(this);
        getActionManager().registerAction("actionRentChange", actionRentChange);
         this.actionRentChange.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionGenerateChangeManage
        this.actionGenerateChangeManage = new ActionGenerateChangeManage(this);
        getActionManager().registerAction("actionGenerateChangeManage", actionGenerateChangeManage);
         this.actionGenerateChangeManage.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionGenerateRentCreat
        this.actionGenerateRentCreat = new ActionGenerateRentCreat(this);
        getActionManager().registerAction("actionGenerateRentCreat", actionGenerateRentCreat);
         this.actionGenerateRentCreat.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionExportData
        this.actionExportData = new ActionExportData(this);
        getActionManager().registerAction("actionExportData", actionExportData);
         this.actionExportData.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionNewExport
        this.actionNewExport = new ActionNewExport(this);
        getActionManager().registerAction("actionNewExport", actionNewExport);
         this.actionNewExport.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionNewImport
        this.actionNewImport = new ActionNewImport(this);
        getActionManager().registerAction("actionNewImport", actionNewImport);
         this.actionNewImport.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.contCreator = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCreateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateUser = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.panelEntrys = new com.kingdee.bos.ctrl.swing.KDTabbedPane();
        this.tabPanelMain = new com.kingdee.bos.ctrl.swing.KDTabbedPane();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contexportRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsupplier = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.rentTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.revTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.revCalTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.cashTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.RentChangeTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kdtRentEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtRevEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.aboutEBank = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kdtRevCalEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtCashEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtOtherEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.panelBase = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.panelSub = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.invDateils = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalRent = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalInterest = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalInterestNoTax = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenant = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnetfinancing = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrebate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcharge = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contconsult = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conthirePurchase = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continitialPayment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdeposit = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteuipment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contexportDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpublishDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpackageDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpackage = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continterestState = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteleasingId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpremiumIn = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpremiumOut = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestWay = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contIRR = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contXIRR = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continterestRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherOut = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contimportDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisNotShare = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contsysSource = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstatus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsuppliers = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepartStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbizTypeDisplay = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contchangeDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contproject = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenantStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprovince = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrefFeeType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtotherAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalRent = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalInterest = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalInterestNoTax = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmttenant = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtnetfinancing = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrebate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtcharge = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtconsult = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txthirePurchase = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinitialPayment = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdeposit = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txteuipment = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.pkendDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkstartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkexportDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkpublishDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkpackageDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtpackage = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.interestState = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txteleasingId = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtpremiumIn = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtpremiumOut = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtadjustInterestWay = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtadjustInterestTime = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtIRR = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtXIRR = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinterestRate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherOut = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.pkimportDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtsysSource = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.status = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtsuppliers = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtdepartStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtbizTypeDisplay = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkchangeDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtproject = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txttenantStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtprovince = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtrefFeeType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contname = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprojectNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisImport = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contdepartment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsubDepartment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contInvestment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryG1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryG2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryG3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisLast = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisCheck = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contpayType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contversion = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsourceSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contalsoRentInt = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprojectName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprojectNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contIRR_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contXIRR_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continterestRate_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestWay_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestTime_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkeasClose = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contbizDepartStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsubBizDepartStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrelateBizNo = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contreceDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtname = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtprojectNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtdepartment = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtsubDepartment = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtInvestment = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtindustryG1 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryG2 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryG3 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtpayType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtversion = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtsourceSys = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtalsoRentInt = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtprojectName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtprojectNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtIRR_ele = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtXIRR_ele = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinterestRate_ele = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtadjustInterestWay_ele = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtadjustInterestTime_ele = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtbizDepartStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtsubBizDepartStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtrelateBizNo = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkreceDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.continvType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contaddress = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttaxCoding = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contopenBank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcardBank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttelephone = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttaxerTyper = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepart = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisElectronicInvoice = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contdept = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenBizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.invType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtaddress = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttaxCoding = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtopenBank = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtcardBank = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttelephone = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.taxerTyper = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.prmtdepart = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtdept = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmttenBizType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtexportRate = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtsupplier = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.exportData = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.newExport = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.newImport = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnBillEdit = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDCalculateIncome = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnRentChange = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contAuditor.setName("contAuditor");
        this.panelEntrys.setName("panelEntrys");
        this.tabPanelMain.setName("tabPanelMain");
        this.contDescription.setName("contDescription");
        this.contexportRate.setName("contexportRate");
        this.contsupplier.setName("contsupplier");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.prmtAuditor.setName("prmtAuditor");
        this.rentTab.setName("rentTab");
        this.revTab.setName("revTab");
        this.revCalTab.setName("revCalTab");
        this.cashTab.setName("cashTab");
        this.RentChangeTab.setName("RentChangeTab");
        this.kdtRentEntry.setName("kdtRentEntry");
        this.kdtRevEntry.setName("kdtRevEntry");
        this.aboutEBank.setName("aboutEBank");
        this.kdtRevCalEntry.setName("kdtRevCalEntry");
        this.kdtCashEntry.setName("kdtCashEntry");
        this.kdtOtherEntrys.setName("kdtOtherEntrys");
        this.panelBase.setName("panelBase");
        this.panelSub.setName("panelSub");
        this.invDateils.setName("invDateils");
        this.contcompany.setName("contcompany");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contotherAmount.setName("contotherAmount");
        this.conttotalRent.setName("conttotalRent");
        this.conttotalInterest.setName("conttotalInterest");
        this.conttotalInterestNoTax.setName("conttotalInterestNoTax");
        this.conttenant.setName("conttenant");
        this.contnetfinancing.setName("contnetfinancing");
        this.contrebate.setName("contrebate");
        this.contcharge.setName("contcharge");
        this.contconsult.setName("contconsult");
        this.conthirePurchase.setName("conthirePurchase");
        this.continitialPayment.setName("continitialPayment");
        this.contdeposit.setName("contdeposit");
        this.conteuipment.setName("conteuipment");
        this.contendDate.setName("contendDate");
        this.contstartDate.setName("contstartDate");
        this.contexportDate.setName("contexportDate");
        this.contpublishDate.setName("contpublishDate");
        this.contpackageDate.setName("contpackageDate");
        this.contpackage.setName("contpackage");
        this.continterestState.setName("continterestState");
        this.conteleasingId.setName("conteleasingId");
        this.contpremiumIn.setName("contpremiumIn");
        this.contpremiumOut.setName("contpremiumOut");
        this.contadjustInterestWay.setName("contadjustInterestWay");
        this.contadjustInterestTime.setName("contadjustInterestTime");
        this.contIRR.setName("contIRR");
        this.contXIRR.setName("contXIRR");
        this.continterestRate.setName("continterestRate");
        this.contotherOut.setName("contotherOut");
        this.contimportDate.setName("contimportDate");
        this.chkisNotShare.setName("chkisNotShare");
        this.contsysSource.setName("contsysSource");
        this.contstatus.setName("contstatus");
        this.contsuppliers.setName("contsuppliers");
        this.contdepartStr.setName("contdepartStr");
        this.contbizTypeDisplay.setName("contbizTypeDisplay");
        this.contchangeDate.setName("contchangeDate");
        this.contproject.setName("contproject");
        this.conttenantStr.setName("conttenantStr");
        this.contprovince.setName("contprovince");
        this.contrefFeeType.setName("contrefFeeType");
        this.prmtcompany.setName("prmtcompany");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtotherAmount.setName("txtotherAmount");
        this.txttotalRent.setName("txttotalRent");
        this.txttotalInterest.setName("txttotalInterest");
        this.txttotalInterestNoTax.setName("txttotalInterestNoTax");
        this.prmttenant.setName("prmttenant");
        this.txtnetfinancing.setName("txtnetfinancing");
        this.txtrebate.setName("txtrebate");
        this.txtcharge.setName("txtcharge");
        this.txtconsult.setName("txtconsult");
        this.txthirePurchase.setName("txthirePurchase");
        this.txtinitialPayment.setName("txtinitialPayment");
        this.txtdeposit.setName("txtdeposit");
        this.txteuipment.setName("txteuipment");
        this.pkendDate.setName("pkendDate");
        this.pkstartDate.setName("pkstartDate");
        this.pkexportDate.setName("pkexportDate");
        this.pkpublishDate.setName("pkpublishDate");
        this.pkpackageDate.setName("pkpackageDate");
        this.txtpackage.setName("txtpackage");
        this.interestState.setName("interestState");
        this.txteleasingId.setName("txteleasingId");
        this.txtpremiumIn.setName("txtpremiumIn");
        this.txtpremiumOut.setName("txtpremiumOut");
        this.txtadjustInterestWay.setName("txtadjustInterestWay");
        this.txtadjustInterestTime.setName("txtadjustInterestTime");
        this.txtIRR.setName("txtIRR");
        this.txtXIRR.setName("txtXIRR");
        this.txtinterestRate.setName("txtinterestRate");
        this.txtotherOut.setName("txtotherOut");
        this.pkimportDate.setName("pkimportDate");
        this.txtsysSource.setName("txtsysSource");
        this.status.setName("status");
        this.txtsuppliers.setName("txtsuppliers");
        this.txtdepartStr.setName("txtdepartStr");
        this.prmtbizTypeDisplay.setName("prmtbizTypeDisplay");
        this.pkchangeDate.setName("pkchangeDate");
        this.prmtproject.setName("prmtproject");
        this.txttenantStr.setName("txttenantStr");
        this.txtprovince.setName("txtprovince");
        this.txtrefFeeType.setName("txtrefFeeType");
        this.contname.setName("contname");
        this.contprojectNum.setName("contprojectNum");
        this.chkisImport.setName("chkisImport");
        this.contdepartment.setName("contdepartment");
        this.contsubDepartment.setName("contsubDepartment");
        this.contInvestment.setName("contInvestment");
        this.contindustryG1.setName("contindustryG1");
        this.contindustryG2.setName("contindustryG2");
        this.contindustryG3.setName("contindustryG3");
        this.chkisLast.setName("chkisLast");
        this.chkisCheck.setName("chkisCheck");
        this.contpayType.setName("contpayType");
        this.contversion.setName("contversion");
        this.contsourceSys.setName("contsourceSys");
        this.contalsoRentInt.setName("contalsoRentInt");
        this.contprojectName.setName("contprojectName");
        this.contprojectNumber.setName("contprojectNumber");
        this.contIRR_ele.setName("contIRR_ele");
        this.contXIRR_ele.setName("contXIRR_ele");
        this.continterestRate_ele.setName("continterestRate_ele");
        this.contadjustInterestWay_ele.setName("contadjustInterestWay_ele");
        this.contadjustInterestTime_ele.setName("contadjustInterestTime_ele");
        this.chkeasClose.setName("chkeasClose");
        this.contbizDepartStr.setName("contbizDepartStr");
        this.contsubBizDepartStr.setName("contsubBizDepartStr");
        this.contrelateBizNo.setName("contrelateBizNo");
        this.contreceDate.setName("contreceDate");
        this.txtname.setName("txtname");
        this.txtprojectNum.setName("txtprojectNum");
        this.prmtdepartment.setName("prmtdepartment");
        this.prmtsubDepartment.setName("prmtsubDepartment");
        this.txtInvestment.setName("txtInvestment");
        this.txtindustryG1.setName("txtindustryG1");
        this.txtindustryG2.setName("txtindustryG2");
        this.txtindustryG3.setName("txtindustryG3");
        this.txtpayType.setName("txtpayType");
        this.txtversion.setName("txtversion");
        this.txtsourceSys.setName("txtsourceSys");
        this.txtalsoRentInt.setName("txtalsoRentInt");
        this.txtprojectName.setName("txtprojectName");
        this.txtprojectNumber.setName("txtprojectNumber");
        this.txtIRR_ele.setName("txtIRR_ele");
        this.txtXIRR_ele.setName("txtXIRR_ele");
        this.txtinterestRate_ele.setName("txtinterestRate_ele");
        this.txtadjustInterestWay_ele.setName("txtadjustInterestWay_ele");
        this.txtadjustInterestTime_ele.setName("txtadjustInterestTime_ele");
        this.txtbizDepartStr.setName("txtbizDepartStr");
        this.txtsubBizDepartStr.setName("txtsubBizDepartStr");
        this.txtrelateBizNo.setName("txtrelateBizNo");
        this.pkreceDate.setName("pkreceDate");
        this.continvType.setName("continvType");
        this.contaddress.setName("contaddress");
        this.conttaxCoding.setName("conttaxCoding");
        this.contopenBank.setName("contopenBank");
        this.contcardBank.setName("contcardBank");
        this.conttelephone.setName("conttelephone");
        this.conttaxerTyper.setName("conttaxerTyper");
        this.contdepart.setName("contdepart");
        this.chkisElectronicInvoice.setName("chkisElectronicInvoice");
        this.contdept.setName("contdept");
        this.conttenBizType.setName("conttenBizType");
        this.invType.setName("invType");
        this.txtaddress.setName("txtaddress");
        this.txttaxCoding.setName("txttaxCoding");
        this.txtopenBank.setName("txtopenBank");
        this.txtcardBank.setName("txtcardBank");
        this.txttelephone.setName("txttelephone");
        this.taxerTyper.setName("taxerTyper");
        this.prmtdepart.setName("prmtdepart");
        this.prmtdept.setName("prmtdept");
        this.prmttenBizType.setName("prmttenBizType");
        this.txtDescription.setName("txtDescription");
        this.txtexportRate.setName("txtexportRate");
        this.prmtsupplier.setName("prmtsupplier");
        this.exportData.setName("exportData");
        this.newExport.setName("newExport");
        this.newImport.setName("newImport");
        this.btnBillEdit.setName("btnBillEdit");
        this.kDCalculateIncome.setName("kDCalculateIncome");
        this.btnRentChange.setName("btnRentChange");
        // CoreUI		
        this.setBorder(null);		
        this.setVisible(false);		
        this.btnAddNew.setVisible(false);		
        this.btnSubmit.setVisible(false);		
        this.btnCopy.setVisible(false);		
        this.btnRemove.setVisible(false);		
        this.btnFirst.setVisible(false);		
        this.btnPre.setVisible(false);		
        this.btnNext.setVisible(false);		
        this.btnLast.setVisible(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemAddNew.setVisible(false);		
        this.menuItemSubmit.setVisible(false);		
        this.menuItemCopy.setVisible(false);		
        this.btnAttachment.setVisible(false);		
        this.menuItemEdit.setVisible(false);		
        this.menuItemRemove.setVisible(false);		
        this.menuSubmitOption.setVisible(false);		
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
        this.contCreator.setBoundLabelAlignment(7);		
        this.contCreator.setVisible(false);		
        this.contCreator.setForeground(new java.awt.Color(0,0,0));
        // contCreateTime		
        this.contCreateTime.setBoundLabelText(resHelper.getString("contCreateTime.boundLabelText"));		
        this.contCreateTime.setBoundLabelLength(100);		
        this.contCreateTime.setBoundLabelUnderline(true);		
        this.contCreateTime.setEnabled(false);		
        this.contCreateTime.setBoundLabelAlignment(7);		
        this.contCreateTime.setVisible(false);		
        this.contCreateTime.setForeground(new java.awt.Color(0,0,0));
        // contLastUpdateUser		
        this.contLastUpdateUser.setBoundLabelText(resHelper.getString("contLastUpdateUser.boundLabelText"));		
        this.contLastUpdateUser.setBoundLabelLength(100);		
        this.contLastUpdateUser.setBoundLabelUnderline(true);		
        this.contLastUpdateUser.setEnabled(false);		
        this.contLastUpdateUser.setVisible(false);		
        this.contLastUpdateUser.setBoundLabelAlignment(7);		
        this.contLastUpdateUser.setForeground(new java.awt.Color(0,0,0));
        // contLastUpdateTime		
        this.contLastUpdateTime.setBoundLabelText(resHelper.getString("contLastUpdateTime.boundLabelText"));		
        this.contLastUpdateTime.setBoundLabelLength(100);		
        this.contLastUpdateTime.setBoundLabelUnderline(true);		
        this.contLastUpdateTime.setEnabled(false);		
        this.contLastUpdateTime.setVisible(false);		
        this.contLastUpdateTime.setBoundLabelAlignment(7);		
        this.contLastUpdateTime.setForeground(new java.awt.Color(0,0,0));
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);		
        this.contAuditor.setBoundLabelAlignment(7);		
        this.contAuditor.setVisible(false);		
        this.contAuditor.setForeground(new java.awt.Color(0,0,0));
        // panelEntrys		
        this.panelEntrys.setVisible(true);
        // tabPanelMain
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);		
        this.contDescription.setBoundLabelAlignment(7);		
        this.contDescription.setVisible(false);		
        this.contDescription.setForeground(new java.awt.Color(0,0,0));
        // contexportRate		
        this.contexportRate.setBoundLabelText(resHelper.getString("contexportRate.boundLabelText"));		
        this.contexportRate.setBoundLabelLength(100);		
        this.contexportRate.setBoundLabelUnderline(true);		
        this.contexportRate.setVisible(false);
        // contsupplier		
        this.contsupplier.setBoundLabelText(resHelper.getString("contsupplier.boundLabelText"));		
        this.contsupplier.setBoundLabelLength(100);		
        this.contsupplier.setBoundLabelUnderline(true);		
        this.contsupplier.setVisible(false);
        // prmtCreator		
        this.prmtCreator.setEnabled(false);		
        this.prmtCreator.setRequired(false);		
        this.prmtCreator.setForeground(new java.awt.Color(0,0,0));
        // kDDateCreateTime		
        this.kDDateCreateTime.setTimeEnabled(true);		
        this.kDDateCreateTime.setEnabled(false);		
        this.kDDateCreateTime.setRequired(false);		
        this.kDDateCreateTime.setForeground(new java.awt.Color(0,0,0));
        // prmtLastUpdateUser		
        this.prmtLastUpdateUser.setEnabled(false);		
        this.prmtLastUpdateUser.setVisible(false);		
        this.prmtLastUpdateUser.setRequired(false);		
        this.prmtLastUpdateUser.setForeground(new java.awt.Color(0,0,0));
        // kDDateLastUpdateTime		
        this.kDDateLastUpdateTime.setTimeEnabled(true);		
        this.kDDateLastUpdateTime.setEnabled(false);		
        this.kDDateLastUpdateTime.setVisible(false);		
        this.kDDateLastUpdateTime.setRequired(false);		
        this.kDDateLastUpdateTime.setForeground(new java.awt.Color(0,0,0));
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);		
        this.prmtAuditor.setRequired(false);		
        this.prmtAuditor.setForeground(new java.awt.Color(0,0,0));
        // rentTab		
        this.rentTab.setVisible(false);
        // revTab		
        this.revTab.setVisible(true);
        // revCalTab
        // cashTab
        // RentChangeTab		
        this.RentChangeTab.setVisible(false);		
        this.RentChangeTab.setOpaque(false);
        // kdtRentEntry
		String kdtRentEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol1\"><c:Protection locked=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol2\"><c:Protection locked=\"true\" /><c:NumberFormat>#,##0</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol3\"><c:Protection locked=\"true\" hidden=\"true\" /></c:Style><c:Style id=\"sCol4\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol5\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol6\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol7\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol8\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol9\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol10\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol11\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol12\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol13\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol14\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol15\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol16\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol17\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol18\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol19\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol20\"><c:Protection hidden=\"true\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"issue\" t:width=\"40\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"1\" t:styleID=\"sCol1\" /><t:Column t:key=\"taxRateStr\" t:width=\"50\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"3\" t:styleID=\"sCol2\" /><t:Column t:key=\"taxRate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"4\" t:styleID=\"sCol3\" /><t:Column t:key=\"appDate\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"5\" t:styleID=\"sCol4\" /><t:Column t:key=\"appRent\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"6\" t:styleID=\"sCol5\" /><t:Column t:key=\"appPrincipal\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"7\" t:styleID=\"sCol6\" /><t:Column t:key=\"appInterest\" t:width=\"90\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"8\" t:styleID=\"sCol7\" /><t:Column t:key=\"noTaxInterest\" t:width=\"90\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"9\" t:styleID=\"sCol8\" /><t:Column t:key=\"revDate\" t:width=\"90\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"10\" t:styleID=\"sCol9\" /><t:Column t:key=\"revRent\" t:width=\"105\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"11\" t:styleID=\"sCol10\" /><t:Column t:key=\"revPrincipal\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"12\" t:styleID=\"sCol11\" /><t:Column t:key=\"revInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"13\" t:styleID=\"sCol12\" /><t:Column t:key=\"revBalance\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"13\" t:styleID=\"sCol13\" /><t:Column t:key=\"notRent\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"14\" t:styleID=\"sCol14\" /><t:Column t:key=\"revPunish\" t:width=\"85\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"15\" t:styleID=\"sCol15\" /><t:Column t:key=\"eleasingId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"16\" t:styleID=\"sCol16\" /><t:Column t:key=\"taxInfo\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol17\" /><t:Column t:key=\"amountAdj\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol18\" /><t:Column t:key=\"ratioAdj\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol19\" /><t:Column t:key=\"eBankNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol20\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{taxRateStr}</t:Cell><t:Cell>$Resource{taxRate}</t:Cell><t:Cell>$Resource{appDate}</t:Cell><t:Cell>$Resource{appRent}</t:Cell><t:Cell>$Resource{appPrincipal}</t:Cell><t:Cell>$Resource{appInterest}</t:Cell><t:Cell>$Resource{noTaxInterest}</t:Cell><t:Cell>$Resource{revDate}</t:Cell><t:Cell>$Resource{revRent}</t:Cell><t:Cell>$Resource{revPrincipal}</t:Cell><t:Cell>$Resource{revInterest}</t:Cell><t:Cell>$Resource{revBalance}</t:Cell><t:Cell>$Resource{notRent}</t:Cell><t:Cell>$Resource{revPunish}</t:Cell><t:Cell>$Resource{eleasingId}</t:Cell><t:Cell>$Resource{taxInfo}</t:Cell><t:Cell>$Resource{amountAdj}</t:Cell><t:Cell>$Resource{ratioAdj}</t:Cell><t:Cell>$Resource{eBankNumber}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtRentEntry.setFormatXml(resHelper.translateString("kdtRentEntry",kdtRentEntryStrXML));
        this.kdtRentEntry.addKDTMouseListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTMouseListener() {
            public void tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) {
                try {
                    kdtRentEntry_tableClicked(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        this.kdtRentEntry.addKDTSelectListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTSelectListener() {
            public void tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) {
                try {
                    kdtRentEntry_tableSelectChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        this.kdtRentEntry.addKDTEditListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTEditAdapter() {
            public void editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) {
                try {
                    kdtRentEntry_editStopped(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });

                this.kdtRentEntry.putBindContents("editData",new String[] {"id","issue","taxRateStr","taxRate","appDate","appRent","appPrincipal","appInterest","noTaxInterest","revDate","revRent","revPrincipal","revInterest","revBalance","notRent","revPunish","eleasingId","taxInfo","amountAdj","ratioAdj","eBankNumber"});


        this.kdtRentEntry.checkParsed();
        KDTextField kdtRentEntry_issue_TextField = new KDTextField();
        kdtRentEntry_issue_TextField.setName("kdtRentEntry_issue_TextField");
        kdtRentEntry_issue_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRentEntry_issue_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_issue_TextField);
        this.kdtRentEntry.getColumn("issue").setEditor(kdtRentEntry_issue_CellEditor);
        KDFormattedTextField kdtRentEntry_taxRateStr_TextField = new KDFormattedTextField();
        kdtRentEntry_taxRateStr_TextField.setName("kdtRentEntry_taxRateStr_TextField");
        kdtRentEntry_taxRateStr_TextField.setVisible(true);
        kdtRentEntry_taxRateStr_TextField.setEditable(true);
        kdtRentEntry_taxRateStr_TextField.setHorizontalAlignment(2);
        kdtRentEntry_taxRateStr_TextField.setDataType(1);
        	kdtRentEntry_taxRateStr_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRentEntry_taxRateStr_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRentEntry_taxRateStr_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRentEntry_taxRateStr_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_taxRateStr_TextField);
        this.kdtRentEntry.getColumn("taxRateStr").setEditor(kdtRentEntry_taxRateStr_CellEditor);
        final KDBizPromptBox kdtRentEntry_taxRate_PromptBox = new KDBizPromptBox();
        kdtRentEntry_taxRate_PromptBox.setQueryInfo("com.kingdee.eas.custom.bills.app.TaxRateQuery");
        kdtRentEntry_taxRate_PromptBox.setVisible(true);
        kdtRentEntry_taxRate_PromptBox.setEditable(true);
        kdtRentEntry_taxRate_PromptBox.setDisplayFormat("$number$");
        kdtRentEntry_taxRate_PromptBox.setEditFormat("$number$");
        kdtRentEntry_taxRate_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRentEntry_taxRate_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_taxRate_PromptBox);
        this.kdtRentEntry.getColumn("taxRate").setEditor(kdtRentEntry_taxRate_CellEditor);
        ObjectValueRender kdtRentEntry_taxRate_OVR = new ObjectValueRender();
        kdtRentEntry_taxRate_OVR.setFormat(new BizDataFormat("$tax$"));
        this.kdtRentEntry.getColumn("taxRate").setRenderer(kdtRentEntry_taxRate_OVR);
        KDDatePicker kdtRentEntry_appDate_DatePicker = new KDDatePicker();
        kdtRentEntry_appDate_DatePicker.setName("kdtRentEntry_appDate_DatePicker");
        kdtRentEntry_appDate_DatePicker.setVisible(true);
        kdtRentEntry_appDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtRentEntry_appDate_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_appDate_DatePicker);
        this.kdtRentEntry.getColumn("appDate").setEditor(kdtRentEntry_appDate_CellEditor);
        KDFormattedTextField kdtRentEntry_appRent_TextField = new KDFormattedTextField();
        kdtRentEntry_appRent_TextField.setName("kdtRentEntry_appRent_TextField");
        kdtRentEntry_appRent_TextField.setVisible(true);
        kdtRentEntry_appRent_TextField.setEditable(true);
        kdtRentEntry_appRent_TextField.setHorizontalAlignment(2);
        kdtRentEntry_appRent_TextField.setDataType(1);
        	kdtRentEntry_appRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_appRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_appRent_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_appRent_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_appRent_TextField);
        this.kdtRentEntry.getColumn("appRent").setEditor(kdtRentEntry_appRent_CellEditor);
        KDFormattedTextField kdtRentEntry_appPrincipal_TextField = new KDFormattedTextField();
        kdtRentEntry_appPrincipal_TextField.setName("kdtRentEntry_appPrincipal_TextField");
        kdtRentEntry_appPrincipal_TextField.setVisible(true);
        kdtRentEntry_appPrincipal_TextField.setEditable(true);
        kdtRentEntry_appPrincipal_TextField.setHorizontalAlignment(2);
        kdtRentEntry_appPrincipal_TextField.setDataType(1);
        	kdtRentEntry_appPrincipal_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_appPrincipal_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_appPrincipal_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_appPrincipal_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_appPrincipal_TextField);
        this.kdtRentEntry.getColumn("appPrincipal").setEditor(kdtRentEntry_appPrincipal_CellEditor);
        KDFormattedTextField kdtRentEntry_appInterest_TextField = new KDFormattedTextField();
        kdtRentEntry_appInterest_TextField.setName("kdtRentEntry_appInterest_TextField");
        kdtRentEntry_appInterest_TextField.setVisible(true);
        kdtRentEntry_appInterest_TextField.setEditable(true);
        kdtRentEntry_appInterest_TextField.setHorizontalAlignment(2);
        kdtRentEntry_appInterest_TextField.setDataType(1);
        	kdtRentEntry_appInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_appInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_appInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_appInterest_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_appInterest_TextField);
        this.kdtRentEntry.getColumn("appInterest").setEditor(kdtRentEntry_appInterest_CellEditor);
        KDFormattedTextField kdtRentEntry_noTaxInterest_TextField = new KDFormattedTextField();
        kdtRentEntry_noTaxInterest_TextField.setName("kdtRentEntry_noTaxInterest_TextField");
        kdtRentEntry_noTaxInterest_TextField.setVisible(true);
        kdtRentEntry_noTaxInterest_TextField.setEditable(true);
        kdtRentEntry_noTaxInterest_TextField.setHorizontalAlignment(2);
        kdtRentEntry_noTaxInterest_TextField.setDataType(1);
        	kdtRentEntry_noTaxInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_noTaxInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_noTaxInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_noTaxInterest_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_noTaxInterest_TextField);
        this.kdtRentEntry.getColumn("noTaxInterest").setEditor(kdtRentEntry_noTaxInterest_CellEditor);
        KDDatePicker kdtRentEntry_revDate_DatePicker = new KDDatePicker();
        kdtRentEntry_revDate_DatePicker.setName("kdtRentEntry_revDate_DatePicker");
        kdtRentEntry_revDate_DatePicker.setVisible(true);
        kdtRentEntry_revDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtRentEntry_revDate_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revDate_DatePicker);
        this.kdtRentEntry.getColumn("revDate").setEditor(kdtRentEntry_revDate_CellEditor);
        KDFormattedTextField kdtRentEntry_revRent_TextField = new KDFormattedTextField();
        kdtRentEntry_revRent_TextField.setName("kdtRentEntry_revRent_TextField");
        kdtRentEntry_revRent_TextField.setVisible(true);
        kdtRentEntry_revRent_TextField.setEditable(true);
        kdtRentEntry_revRent_TextField.setHorizontalAlignment(2);
        kdtRentEntry_revRent_TextField.setDataType(1);
        	kdtRentEntry_revRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_revRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_revRent_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_revRent_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revRent_TextField);
        this.kdtRentEntry.getColumn("revRent").setEditor(kdtRentEntry_revRent_CellEditor);
        KDFormattedTextField kdtRentEntry_revPrincipal_TextField = new KDFormattedTextField();
        kdtRentEntry_revPrincipal_TextField.setName("kdtRentEntry_revPrincipal_TextField");
        kdtRentEntry_revPrincipal_TextField.setVisible(true);
        kdtRentEntry_revPrincipal_TextField.setEditable(true);
        kdtRentEntry_revPrincipal_TextField.setHorizontalAlignment(2);
        kdtRentEntry_revPrincipal_TextField.setDataType(1);
        	kdtRentEntry_revPrincipal_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_revPrincipal_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_revPrincipal_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_revPrincipal_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revPrincipal_TextField);
        this.kdtRentEntry.getColumn("revPrincipal").setEditor(kdtRentEntry_revPrincipal_CellEditor);
        KDFormattedTextField kdtRentEntry_revInterest_TextField = new KDFormattedTextField();
        kdtRentEntry_revInterest_TextField.setName("kdtRentEntry_revInterest_TextField");
        kdtRentEntry_revInterest_TextField.setVisible(true);
        kdtRentEntry_revInterest_TextField.setEditable(true);
        kdtRentEntry_revInterest_TextField.setHorizontalAlignment(2);
        kdtRentEntry_revInterest_TextField.setDataType(1);
        	kdtRentEntry_revInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_revInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_revInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_revInterest_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revInterest_TextField);
        this.kdtRentEntry.getColumn("revInterest").setEditor(kdtRentEntry_revInterest_CellEditor);
        KDFormattedTextField kdtRentEntry_revBalance_TextField = new KDFormattedTextField();
        kdtRentEntry_revBalance_TextField.setName("kdtRentEntry_revBalance_TextField");
        kdtRentEntry_revBalance_TextField.setVisible(true);
        kdtRentEntry_revBalance_TextField.setEditable(true);
        kdtRentEntry_revBalance_TextField.setHorizontalAlignment(2);
        kdtRentEntry_revBalance_TextField.setDataType(1);
        	kdtRentEntry_revBalance_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_revBalance_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_revBalance_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_revBalance_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revBalance_TextField);
        this.kdtRentEntry.getColumn("revBalance").setEditor(kdtRentEntry_revBalance_CellEditor);
        KDFormattedTextField kdtRentEntry_notRent_TextField = new KDFormattedTextField();
        kdtRentEntry_notRent_TextField.setName("kdtRentEntry_notRent_TextField");
        kdtRentEntry_notRent_TextField.setVisible(true);
        kdtRentEntry_notRent_TextField.setEditable(true);
        kdtRentEntry_notRent_TextField.setHorizontalAlignment(2);
        kdtRentEntry_notRent_TextField.setDataType(1);
        	kdtRentEntry_notRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_notRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_notRent_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_notRent_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_notRent_TextField);
        this.kdtRentEntry.getColumn("notRent").setEditor(kdtRentEntry_notRent_CellEditor);
        KDFormattedTextField kdtRentEntry_revPunish_TextField = new KDFormattedTextField();
        kdtRentEntry_revPunish_TextField.setName("kdtRentEntry_revPunish_TextField");
        kdtRentEntry_revPunish_TextField.setVisible(true);
        kdtRentEntry_revPunish_TextField.setEditable(true);
        kdtRentEntry_revPunish_TextField.setHorizontalAlignment(2);
        kdtRentEntry_revPunish_TextField.setDataType(1);
        	kdtRentEntry_revPunish_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRentEntry_revPunish_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRentEntry_revPunish_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRentEntry_revPunish_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_revPunish_TextField);
        this.kdtRentEntry.getColumn("revPunish").setEditor(kdtRentEntry_revPunish_CellEditor);
        KDTextField kdtRentEntry_eleasingId_TextField = new KDTextField();
        kdtRentEntry_eleasingId_TextField.setName("kdtRentEntry_eleasingId_TextField");
        kdtRentEntry_eleasingId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRentEntry_eleasingId_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_eleasingId_TextField);
        this.kdtRentEntry.getColumn("eleasingId").setEditor(kdtRentEntry_eleasingId_CellEditor);
        KDTextField kdtRentEntry_taxInfo_TextField = new KDTextField();
        kdtRentEntry_taxInfo_TextField.setName("kdtRentEntry_taxInfo_TextField");
        kdtRentEntry_taxInfo_TextField.setMaxLength(200);
        KDTDefaultCellEditor kdtRentEntry_taxInfo_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_taxInfo_TextField);
        this.kdtRentEntry.getColumn("taxInfo").setEditor(kdtRentEntry_taxInfo_CellEditor);
        KDFormattedTextField kdtRentEntry_amountAdj_TextField = new KDFormattedTextField();
        kdtRentEntry_amountAdj_TextField.setName("kdtRentEntry_amountAdj_TextField");
        kdtRentEntry_amountAdj_TextField.setVisible(true);
        kdtRentEntry_amountAdj_TextField.setEditable(true);
        kdtRentEntry_amountAdj_TextField.setHorizontalAlignment(2);
        kdtRentEntry_amountAdj_TextField.setDataType(1);
        	kdtRentEntry_amountAdj_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E22"));
        	kdtRentEntry_amountAdj_TextField.setMaximumValue(new java.math.BigDecimal("1.0E22"));
        kdtRentEntry_amountAdj_TextField.setPrecision(6);
        KDTDefaultCellEditor kdtRentEntry_amountAdj_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_amountAdj_TextField);
        this.kdtRentEntry.getColumn("amountAdj").setEditor(kdtRentEntry_amountAdj_CellEditor);
        KDFormattedTextField kdtRentEntry_ratioAdj_TextField = new KDFormattedTextField();
        kdtRentEntry_ratioAdj_TextField.setName("kdtRentEntry_ratioAdj_TextField");
        kdtRentEntry_ratioAdj_TextField.setVisible(true);
        kdtRentEntry_ratioAdj_TextField.setEditable(true);
        kdtRentEntry_ratioAdj_TextField.setHorizontalAlignment(2);
        kdtRentEntry_ratioAdj_TextField.setDataType(1);
        	kdtRentEntry_ratioAdj_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E22"));
        	kdtRentEntry_ratioAdj_TextField.setMaximumValue(new java.math.BigDecimal("1.0E22"));
        kdtRentEntry_ratioAdj_TextField.setPrecision(6);
        KDTDefaultCellEditor kdtRentEntry_ratioAdj_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_ratioAdj_TextField);
        this.kdtRentEntry.getColumn("ratioAdj").setEditor(kdtRentEntry_ratioAdj_CellEditor);
        KDTextField kdtRentEntry_eBankNumber_TextField = new KDTextField();
        kdtRentEntry_eBankNumber_TextField.setName("kdtRentEntry_eBankNumber_TextField");
        kdtRentEntry_eBankNumber_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtRentEntry_eBankNumber_CellEditor = new KDTDefaultCellEditor(kdtRentEntry_eBankNumber_TextField);
        this.kdtRentEntry.getColumn("eBankNumber").setEditor(kdtRentEntry_eBankNumber_CellEditor);
        // kdtRevEntry
		String kdtRevEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol1\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol4\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol5\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol6\"><c:Protection locked=\"true\" /><c:NumberFormat>#,##0</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol7\"><c:Protection locked=\"true\" hidden=\"true\" /></c:Style><c:Style id=\"sCol8\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol9\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol10\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol11\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol12\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol13\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol14\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol15\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol16\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol17\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol18\"><c:Protection hidden=\"true\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"costType\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"payWay\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"beginEnd\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"revObject\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"planDate\" t:width=\"90\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"taxRateStr\" t:width=\"50\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"taxRate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"taxAmount\" t:width=\"105\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"actualDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"actualAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"revAccount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"eleasingId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /><t:Column t:key=\"cancelAmount\" t:width=\"105\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol13\" /><t:Column t:key=\"notCancelAmount\" t:width=\"105\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol14\" /><t:Column t:key=\"ebankNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol15\" /><t:Column t:key=\"bankDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol16\" /><t:Column t:key=\"taxInfo\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol17\" /><t:Column t:key=\"superId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol18\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{costType}</t:Cell><t:Cell>$Resource{payWay}</t:Cell><t:Cell>$Resource{beginEnd}</t:Cell><t:Cell>$Resource{revObject}</t:Cell><t:Cell>$Resource{planDate}</t:Cell><t:Cell>$Resource{taxRateStr}</t:Cell><t:Cell>$Resource{taxRate}</t:Cell><t:Cell>$Resource{taxAmount}</t:Cell><t:Cell>$Resource{actualDate}</t:Cell><t:Cell>$Resource{actualAmount}</t:Cell><t:Cell>$Resource{revAccount}</t:Cell><t:Cell>$Resource{eleasingId}</t:Cell><t:Cell>$Resource{cancelAmount}</t:Cell><t:Cell>$Resource{notCancelAmount}</t:Cell><t:Cell>$Resource{ebankNumber}</t:Cell><t:Cell>$Resource{bankDate}</t:Cell><t:Cell>$Resource{taxInfo}</t:Cell><t:Cell>$Resource{superId}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtRevEntry.setFormatXml(resHelper.translateString("kdtRevEntry",kdtRevEntryStrXML));
        this.kdtRevEntry.addKDTMouseListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTMouseListener() {
            public void tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) {
                try {
                    kdtRevEntry_tableClicked(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        this.kdtRevEntry.addKDTSelectListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTSelectListener() {
            public void tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) {
                try {
                    kdtRevEntry_tableSelectChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        this.kdtRevEntry.addKDTEditListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTEditAdapter() {
            public void editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) {
                try {
                    kdtRevEntry_editStopped(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });

                this.kdtRevEntry.putBindContents("editData",new String[] {"id","costType","payWay","beginEnd","revObject","planDate","taxRateStr","taxRate","taxAmount","actualDate","actualAmount","revAccount","eleasingId","cancelAmount","notCancelAmount","ebankNumber","bankDate","taxInfo","superId"});


        this.kdtRevEntry.checkParsed();
        final KDBizPromptBox kdtRevEntry_costType_PromptBox = new KDBizPromptBox();
        kdtRevEntry_costType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtRevEntry_costType_PromptBox.setVisible(true);
        kdtRevEntry_costType_PromptBox.setEditable(true);
        kdtRevEntry_costType_PromptBox.setDisplayFormat("$number$");
        kdtRevEntry_costType_PromptBox.setEditFormat("$number$");
        kdtRevEntry_costType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRevEntry_costType_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_costType_PromptBox);
        this.kdtRevEntry.getColumn("costType").setEditor(kdtRevEntry_costType_CellEditor);
        ObjectValueRender kdtRevEntry_costType_OVR = new ObjectValueRender();
        kdtRevEntry_costType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtRevEntry.getColumn("costType").setRenderer(kdtRevEntry_costType_OVR);
        KDComboBox kdtRevEntry_payWay_ComboBox = new KDComboBox();
        kdtRevEntry_payWay_ComboBox.setName("kdtRevEntry_payWay_ComboBox");
        kdtRevEntry_payWay_ComboBox.setVisible(true);
        kdtRevEntry_payWay_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.RevDirectionEnum").toArray());
        KDTDefaultCellEditor kdtRevEntry_payWay_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_payWay_ComboBox);
        this.kdtRevEntry.getColumn("payWay").setEditor(kdtRevEntry_payWay_CellEditor);
        KDComboBox kdtRevEntry_beginEnd_ComboBox = new KDComboBox();
        kdtRevEntry_beginEnd_ComboBox.setName("kdtRevEntry_beginEnd_ComboBox");
        kdtRevEntry_beginEnd_ComboBox.setVisible(true);
        kdtRevEntry_beginEnd_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.beforeOrAfterEnum").toArray());
        KDTDefaultCellEditor kdtRevEntry_beginEnd_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_beginEnd_ComboBox);
        this.kdtRevEntry.getColumn("beginEnd").setEditor(kdtRevEntry_beginEnd_CellEditor);
        final KDBizPromptBox kdtRevEntry_revObject_PromptBox = new KDBizPromptBox();
        kdtRevEntry_revObject_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierDefaultQuery");
        kdtRevEntry_revObject_PromptBox.setVisible(true);
        kdtRevEntry_revObject_PromptBox.setEditable(true);
        kdtRevEntry_revObject_PromptBox.setDisplayFormat("$number$");
        kdtRevEntry_revObject_PromptBox.setEditFormat("$number$");
        kdtRevEntry_revObject_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRevEntry_revObject_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_revObject_PromptBox);
        this.kdtRevEntry.getColumn("revObject").setEditor(kdtRevEntry_revObject_CellEditor);
        ObjectValueRender kdtRevEntry_revObject_OVR = new ObjectValueRender();
        kdtRevEntry_revObject_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtRevEntry.getColumn("revObject").setRenderer(kdtRevEntry_revObject_OVR);
        KDDatePicker kdtRevEntry_planDate_DatePicker = new KDDatePicker();
        kdtRevEntry_planDate_DatePicker.setName("kdtRevEntry_planDate_DatePicker");
        kdtRevEntry_planDate_DatePicker.setVisible(true);
        kdtRevEntry_planDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtRevEntry_planDate_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_planDate_DatePicker);
        this.kdtRevEntry.getColumn("planDate").setEditor(kdtRevEntry_planDate_CellEditor);
        KDFormattedTextField kdtRevEntry_taxRateStr_TextField = new KDFormattedTextField();
        kdtRevEntry_taxRateStr_TextField.setName("kdtRevEntry_taxRateStr_TextField");
        kdtRevEntry_taxRateStr_TextField.setVisible(true);
        kdtRevEntry_taxRateStr_TextField.setEditable(true);
        kdtRevEntry_taxRateStr_TextField.setHorizontalAlignment(2);
        kdtRevEntry_taxRateStr_TextField.setDataType(1);
        	kdtRevEntry_taxRateStr_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRevEntry_taxRateStr_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRevEntry_taxRateStr_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRevEntry_taxRateStr_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_taxRateStr_TextField);
        this.kdtRevEntry.getColumn("taxRateStr").setEditor(kdtRevEntry_taxRateStr_CellEditor);
        final KDBizPromptBox kdtRevEntry_taxRate_PromptBox = new KDBizPromptBox();
        kdtRevEntry_taxRate_PromptBox.setQueryInfo("com.kingdee.eas.custom.bills.app.TaxRateQuery");
        kdtRevEntry_taxRate_PromptBox.setVisible(true);
        kdtRevEntry_taxRate_PromptBox.setEditable(true);
        kdtRevEntry_taxRate_PromptBox.setDisplayFormat("$number$");
        kdtRevEntry_taxRate_PromptBox.setEditFormat("$number$");
        kdtRevEntry_taxRate_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRevEntry_taxRate_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_taxRate_PromptBox);
        this.kdtRevEntry.getColumn("taxRate").setEditor(kdtRevEntry_taxRate_CellEditor);
        ObjectValueRender kdtRevEntry_taxRate_OVR = new ObjectValueRender();
        kdtRevEntry_taxRate_OVR.setFormat(new BizDataFormat("$tax$"));
        this.kdtRevEntry.getColumn("taxRate").setRenderer(kdtRevEntry_taxRate_OVR);
        KDFormattedTextField kdtRevEntry_taxAmount_TextField = new KDFormattedTextField();
        kdtRevEntry_taxAmount_TextField.setName("kdtRevEntry_taxAmount_TextField");
        kdtRevEntry_taxAmount_TextField.setVisible(true);
        kdtRevEntry_taxAmount_TextField.setEditable(true);
        kdtRevEntry_taxAmount_TextField.setHorizontalAlignment(2);
        kdtRevEntry_taxAmount_TextField.setDataType(1);
        	kdtRevEntry_taxAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevEntry_taxAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevEntry_taxAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevEntry_taxAmount_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_taxAmount_TextField);
        this.kdtRevEntry.getColumn("taxAmount").setEditor(kdtRevEntry_taxAmount_CellEditor);
        KDDatePicker kdtRevEntry_actualDate_DatePicker = new KDDatePicker();
        kdtRevEntry_actualDate_DatePicker.setName("kdtRevEntry_actualDate_DatePicker");
        kdtRevEntry_actualDate_DatePicker.setVisible(true);
        kdtRevEntry_actualDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtRevEntry_actualDate_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_actualDate_DatePicker);
        this.kdtRevEntry.getColumn("actualDate").setEditor(kdtRevEntry_actualDate_CellEditor);
        KDFormattedTextField kdtRevEntry_actualAmount_TextField = new KDFormattedTextField();
        kdtRevEntry_actualAmount_TextField.setName("kdtRevEntry_actualAmount_TextField");
        kdtRevEntry_actualAmount_TextField.setVisible(true);
        kdtRevEntry_actualAmount_TextField.setEditable(true);
        kdtRevEntry_actualAmount_TextField.setHorizontalAlignment(2);
        kdtRevEntry_actualAmount_TextField.setDataType(1);
        	kdtRevEntry_actualAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevEntry_actualAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevEntry_actualAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevEntry_actualAmount_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_actualAmount_TextField);
        this.kdtRevEntry.getColumn("actualAmount").setEditor(kdtRevEntry_actualAmount_CellEditor);
        KDTextField kdtRevEntry_revAccount_TextField = new KDTextField();
        kdtRevEntry_revAccount_TextField.setName("kdtRevEntry_revAccount_TextField");
        kdtRevEntry_revAccount_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRevEntry_revAccount_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_revAccount_TextField);
        this.kdtRevEntry.getColumn("revAccount").setEditor(kdtRevEntry_revAccount_CellEditor);
        KDTextField kdtRevEntry_eleasingId_TextField = new KDTextField();
        kdtRevEntry_eleasingId_TextField.setName("kdtRevEntry_eleasingId_TextField");
        kdtRevEntry_eleasingId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRevEntry_eleasingId_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_eleasingId_TextField);
        this.kdtRevEntry.getColumn("eleasingId").setEditor(kdtRevEntry_eleasingId_CellEditor);
        KDFormattedTextField kdtRevEntry_cancelAmount_TextField = new KDFormattedTextField();
        kdtRevEntry_cancelAmount_TextField.setName("kdtRevEntry_cancelAmount_TextField");
        kdtRevEntry_cancelAmount_TextField.setVisible(true);
        kdtRevEntry_cancelAmount_TextField.setEditable(true);
        kdtRevEntry_cancelAmount_TextField.setHorizontalAlignment(2);
        kdtRevEntry_cancelAmount_TextField.setDataType(1);
        	kdtRevEntry_cancelAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevEntry_cancelAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevEntry_cancelAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevEntry_cancelAmount_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_cancelAmount_TextField);
        this.kdtRevEntry.getColumn("cancelAmount").setEditor(kdtRevEntry_cancelAmount_CellEditor);
        KDFormattedTextField kdtRevEntry_notCancelAmount_TextField = new KDFormattedTextField();
        kdtRevEntry_notCancelAmount_TextField.setName("kdtRevEntry_notCancelAmount_TextField");
        kdtRevEntry_notCancelAmount_TextField.setVisible(true);
        kdtRevEntry_notCancelAmount_TextField.setEditable(true);
        kdtRevEntry_notCancelAmount_TextField.setHorizontalAlignment(2);
        kdtRevEntry_notCancelAmount_TextField.setDataType(1);
        	kdtRevEntry_notCancelAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevEntry_notCancelAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevEntry_notCancelAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevEntry_notCancelAmount_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_notCancelAmount_TextField);
        this.kdtRevEntry.getColumn("notCancelAmount").setEditor(kdtRevEntry_notCancelAmount_CellEditor);
        KDTextField kdtRevEntry_ebankNumber_TextField = new KDTextField();
        kdtRevEntry_ebankNumber_TextField.setName("kdtRevEntry_ebankNumber_TextField");
        kdtRevEntry_ebankNumber_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRevEntry_ebankNumber_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_ebankNumber_TextField);
        this.kdtRevEntry.getColumn("ebankNumber").setEditor(kdtRevEntry_ebankNumber_CellEditor);
        KDDatePicker kdtRevEntry_bankDate_DatePicker = new KDDatePicker();
        kdtRevEntry_bankDate_DatePicker.setName("kdtRevEntry_bankDate_DatePicker");
        kdtRevEntry_bankDate_DatePicker.setVisible(true);
        kdtRevEntry_bankDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtRevEntry_bankDate_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_bankDate_DatePicker);
        this.kdtRevEntry.getColumn("bankDate").setEditor(kdtRevEntry_bankDate_CellEditor);
        KDTextField kdtRevEntry_taxInfo_TextField = new KDTextField();
        kdtRevEntry_taxInfo_TextField.setName("kdtRevEntry_taxInfo_TextField");
        kdtRevEntry_taxInfo_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRevEntry_taxInfo_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_taxInfo_TextField);
        this.kdtRevEntry.getColumn("taxInfo").setEditor(kdtRevEntry_taxInfo_CellEditor);
        KDTextField kdtRevEntry_superId_TextField = new KDTextField();
        kdtRevEntry_superId_TextField.setName("kdtRevEntry_superId_TextField");
        kdtRevEntry_superId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtRevEntry_superId_CellEditor = new KDTDefaultCellEditor(kdtRevEntry_superId_TextField);
        this.kdtRevEntry.getColumn("superId").setEditor(kdtRevEntry_superId_CellEditor);
        // aboutEBank		
        this.aboutEBank.setText(resHelper.getString("aboutEBank.text"));
        this.aboutEBank.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    aboutEBank_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        this.aboutEBank.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                try {
                    aboutEBank_mouseClicked(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });
        // kdtRevCalEntry
		String kdtRevCalEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol1\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol7\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol8\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol9\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol10\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol11\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol12\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol13\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol14\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol15\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol16\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol17\"><c:NumberFormat>&amp;double</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol18\"><c:NumberFormat>&amp;double</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"period\" t:width=\"60\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"month\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"interest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"noConsultInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"serviceInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"noTaxInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"interestTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"noConsultNoTaxInterst\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"noConsultInterestTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"serviceNoTaxInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"serviceInterestTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"noTaxHandFee\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /><t:Column t:key=\"noTaxConsultFee\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol13\" /><t:Column t:key=\"noTaxAccrualBud\" t:width=\"130\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol14\" /><t:Column t:key=\"rebateAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol15\" /><t:Column t:key=\"taxRate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol16\" /><t:Column t:key=\"noTaxHandFeeBud\" t:width=\"130\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol17\" /><t:Column t:key=\"noTaxConsultFeeBud\" t:width=\"130\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol18\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{period}</t:Cell><t:Cell>$Resource{month}</t:Cell><t:Cell>$Resource{interest}</t:Cell><t:Cell>$Resource{noConsultInterest}</t:Cell><t:Cell>$Resource{serviceInterest}</t:Cell><t:Cell>$Resource{noTaxInterest}</t:Cell><t:Cell>$Resource{interestTax}</t:Cell><t:Cell>$Resource{noConsultNoTaxInterst}</t:Cell><t:Cell>$Resource{noConsultInterestTax}</t:Cell><t:Cell>$Resource{serviceNoTaxInterest}</t:Cell><t:Cell>$Resource{serviceInterestTax}</t:Cell><t:Cell>$Resource{noTaxHandFee}</t:Cell><t:Cell>$Resource{noTaxConsultFee}</t:Cell><t:Cell>$Resource{noTaxAccrualBud}</t:Cell><t:Cell>$Resource{rebateAmount}</t:Cell><t:Cell>$Resource{taxRate}</t:Cell><t:Cell>$Resource{noTaxHandFeeBud}</t:Cell><t:Cell>$Resource{noTaxConsultFeeBud}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtRevCalEntry.setFormatXml(resHelper.translateString("kdtRevCalEntry",kdtRevCalEntryStrXML));

                this.kdtRevCalEntry.putBindContents("editData",new String[] {"seq","period","month","interest","noConsultInterest","serviceInterest","noTaxInterest","interestTax","noConsultNoTaxInterst","noConsultInterestTax","serviceNoTaxInterest","serviceInterestTax","noTaxHandFee","noTaxConsultFee","noTaxAccrualBud","rebateAmount","taxRate","noTaxHandFeeBud","noTaxConsultFeeBud"});


        this.kdtRevCalEntry.checkParsed();
        KDFormattedTextField kdtRevCalEntry_seq_TextField = new KDFormattedTextField();
        kdtRevCalEntry_seq_TextField.setName("kdtRevCalEntry_seq_TextField");
        kdtRevCalEntry_seq_TextField.setVisible(true);
        kdtRevCalEntry_seq_TextField.setEditable(true);
        kdtRevCalEntry_seq_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_seq_TextField.setDataType(0);
        KDTDefaultCellEditor kdtRevCalEntry_seq_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_seq_TextField);
        this.kdtRevCalEntry.getColumn("seq").setEditor(kdtRevCalEntry_seq_CellEditor);
        KDTextField kdtRevCalEntry_period_TextField = new KDTextField();
        kdtRevCalEntry_period_TextField.setName("kdtRevCalEntry_period_TextField");
        kdtRevCalEntry_period_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRevCalEntry_period_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_period_TextField);
        this.kdtRevCalEntry.getColumn("period").setEditor(kdtRevCalEntry_period_CellEditor);
        KDTextField kdtRevCalEntry_month_TextField = new KDTextField();
        kdtRevCalEntry_month_TextField.setName("kdtRevCalEntry_month_TextField");
        kdtRevCalEntry_month_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRevCalEntry_month_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_month_TextField);
        this.kdtRevCalEntry.getColumn("month").setEditor(kdtRevCalEntry_month_CellEditor);
        KDFormattedTextField kdtRevCalEntry_interest_TextField = new KDFormattedTextField();
        kdtRevCalEntry_interest_TextField.setName("kdtRevCalEntry_interest_TextField");
        kdtRevCalEntry_interest_TextField.setVisible(true);
        kdtRevCalEntry_interest_TextField.setEditable(true);
        kdtRevCalEntry_interest_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_interest_TextField.setDataType(1);
        	kdtRevCalEntry_interest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_interest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_interest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_interest_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_interest_TextField);
        this.kdtRevCalEntry.getColumn("interest").setEditor(kdtRevCalEntry_interest_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noConsultInterest_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noConsultInterest_TextField.setName("kdtRevCalEntry_noConsultInterest_TextField");
        kdtRevCalEntry_noConsultInterest_TextField.setVisible(true);
        kdtRevCalEntry_noConsultInterest_TextField.setEditable(true);
        kdtRevCalEntry_noConsultInterest_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noConsultInterest_TextField.setDataType(1);
        	kdtRevCalEntry_noConsultInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_noConsultInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_noConsultInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_noConsultInterest_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noConsultInterest_TextField);
        this.kdtRevCalEntry.getColumn("noConsultInterest").setEditor(kdtRevCalEntry_noConsultInterest_CellEditor);
        KDFormattedTextField kdtRevCalEntry_serviceInterest_TextField = new KDFormattedTextField();
        kdtRevCalEntry_serviceInterest_TextField.setName("kdtRevCalEntry_serviceInterest_TextField");
        kdtRevCalEntry_serviceInterest_TextField.setVisible(true);
        kdtRevCalEntry_serviceInterest_TextField.setEditable(true);
        kdtRevCalEntry_serviceInterest_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_serviceInterest_TextField.setDataType(1);
        	kdtRevCalEntry_serviceInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_serviceInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_serviceInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_serviceInterest_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_serviceInterest_TextField);
        this.kdtRevCalEntry.getColumn("serviceInterest").setEditor(kdtRevCalEntry_serviceInterest_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noTaxInterest_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxInterest_TextField.setName("kdtRevCalEntry_noTaxInterest_TextField");
        kdtRevCalEntry_noTaxInterest_TextField.setVisible(true);
        kdtRevCalEntry_noTaxInterest_TextField.setEditable(true);
        kdtRevCalEntry_noTaxInterest_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxInterest_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_noTaxInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_noTaxInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxInterest_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxInterest_TextField);
        this.kdtRevCalEntry.getColumn("noTaxInterest").setEditor(kdtRevCalEntry_noTaxInterest_CellEditor);
        KDFormattedTextField kdtRevCalEntry_interestTax_TextField = new KDFormattedTextField();
        kdtRevCalEntry_interestTax_TextField.setName("kdtRevCalEntry_interestTax_TextField");
        kdtRevCalEntry_interestTax_TextField.setVisible(true);
        kdtRevCalEntry_interestTax_TextField.setEditable(true);
        kdtRevCalEntry_interestTax_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_interestTax_TextField.setDataType(1);
        	kdtRevCalEntry_interestTax_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_interestTax_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_interestTax_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_interestTax_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_interestTax_TextField);
        this.kdtRevCalEntry.getColumn("interestTax").setEditor(kdtRevCalEntry_interestTax_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noConsultNoTaxInterst_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noConsultNoTaxInterst_TextField.setName("kdtRevCalEntry_noConsultNoTaxInterst_TextField");
        kdtRevCalEntry_noConsultNoTaxInterst_TextField.setVisible(true);
        kdtRevCalEntry_noConsultNoTaxInterst_TextField.setEditable(true);
        kdtRevCalEntry_noConsultNoTaxInterst_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noConsultNoTaxInterst_TextField.setDataType(1);
        	kdtRevCalEntry_noConsultNoTaxInterst_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_noConsultNoTaxInterst_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_noConsultNoTaxInterst_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_noConsultNoTaxInterst_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noConsultNoTaxInterst_TextField);
        this.kdtRevCalEntry.getColumn("noConsultNoTaxInterst").setEditor(kdtRevCalEntry_noConsultNoTaxInterst_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noConsultInterestTax_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noConsultInterestTax_TextField.setName("kdtRevCalEntry_noConsultInterestTax_TextField");
        kdtRevCalEntry_noConsultInterestTax_TextField.setVisible(true);
        kdtRevCalEntry_noConsultInterestTax_TextField.setEditable(true);
        kdtRevCalEntry_noConsultInterestTax_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noConsultInterestTax_TextField.setDataType(1);
        	kdtRevCalEntry_noConsultInterestTax_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_noConsultInterestTax_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_noConsultInterestTax_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_noConsultInterestTax_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noConsultInterestTax_TextField);
        this.kdtRevCalEntry.getColumn("noConsultInterestTax").setEditor(kdtRevCalEntry_noConsultInterestTax_CellEditor);
        KDFormattedTextField kdtRevCalEntry_serviceNoTaxInterest_TextField = new KDFormattedTextField();
        kdtRevCalEntry_serviceNoTaxInterest_TextField.setName("kdtRevCalEntry_serviceNoTaxInterest_TextField");
        kdtRevCalEntry_serviceNoTaxInterest_TextField.setVisible(true);
        kdtRevCalEntry_serviceNoTaxInterest_TextField.setEditable(true);
        kdtRevCalEntry_serviceNoTaxInterest_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_serviceNoTaxInterest_TextField.setDataType(1);
        	kdtRevCalEntry_serviceNoTaxInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_serviceNoTaxInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_serviceNoTaxInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_serviceNoTaxInterest_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_serviceNoTaxInterest_TextField);
        this.kdtRevCalEntry.getColumn("serviceNoTaxInterest").setEditor(kdtRevCalEntry_serviceNoTaxInterest_CellEditor);
        KDFormattedTextField kdtRevCalEntry_serviceInterestTax_TextField = new KDFormattedTextField();
        kdtRevCalEntry_serviceInterestTax_TextField.setName("kdtRevCalEntry_serviceInterestTax_TextField");
        kdtRevCalEntry_serviceInterestTax_TextField.setVisible(true);
        kdtRevCalEntry_serviceInterestTax_TextField.setEditable(true);
        kdtRevCalEntry_serviceInterestTax_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_serviceInterestTax_TextField.setDataType(1);
        	kdtRevCalEntry_serviceInterestTax_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_serviceInterestTax_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_serviceInterestTax_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_serviceInterestTax_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_serviceInterestTax_TextField);
        this.kdtRevCalEntry.getColumn("serviceInterestTax").setEditor(kdtRevCalEntry_serviceInterestTax_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noTaxHandFee_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxHandFee_TextField.setName("kdtRevCalEntry_noTaxHandFee_TextField");
        kdtRevCalEntry_noTaxHandFee_TextField.setVisible(true);
        kdtRevCalEntry_noTaxHandFee_TextField.setEditable(true);
        kdtRevCalEntry_noTaxHandFee_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxHandFee_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxHandFee_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_noTaxHandFee_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_noTaxHandFee_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxHandFee_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxHandFee_TextField);
        this.kdtRevCalEntry.getColumn("noTaxHandFee").setEditor(kdtRevCalEntry_noTaxHandFee_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noTaxConsultFee_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxConsultFee_TextField.setName("kdtRevCalEntry_noTaxConsultFee_TextField");
        kdtRevCalEntry_noTaxConsultFee_TextField.setVisible(true);
        kdtRevCalEntry_noTaxConsultFee_TextField.setEditable(true);
        kdtRevCalEntry_noTaxConsultFee_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxConsultFee_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxConsultFee_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_noTaxConsultFee_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_noTaxConsultFee_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxConsultFee_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxConsultFee_TextField);
        this.kdtRevCalEntry.getColumn("noTaxConsultFee").setEditor(kdtRevCalEntry_noTaxConsultFee_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noTaxAccrualBud_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxAccrualBud_TextField.setName("kdtRevCalEntry_noTaxAccrualBud_TextField");
        kdtRevCalEntry_noTaxAccrualBud_TextField.setVisible(true);
        kdtRevCalEntry_noTaxAccrualBud_TextField.setEditable(true);
        kdtRevCalEntry_noTaxAccrualBud_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxAccrualBud_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxAccrualBud_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtRevCalEntry_noTaxAccrualBud_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtRevCalEntry_noTaxAccrualBud_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxAccrualBud_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxAccrualBud_TextField);
        this.kdtRevCalEntry.getColumn("noTaxAccrualBud").setEditor(kdtRevCalEntry_noTaxAccrualBud_CellEditor);
        KDFormattedTextField kdtRevCalEntry_rebateAmount_TextField = new KDFormattedTextField();
        kdtRevCalEntry_rebateAmount_TextField.setName("kdtRevCalEntry_rebateAmount_TextField");
        kdtRevCalEntry_rebateAmount_TextField.setVisible(true);
        kdtRevCalEntry_rebateAmount_TextField.setEditable(true);
        kdtRevCalEntry_rebateAmount_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_rebateAmount_TextField.setDataType(1);
        	kdtRevCalEntry_rebateAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRevCalEntry_rebateAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRevCalEntry_rebateAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRevCalEntry_rebateAmount_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_rebateAmount_TextField);
        this.kdtRevCalEntry.getColumn("rebateAmount").setEditor(kdtRevCalEntry_rebateAmount_CellEditor);
        final KDBizPromptBox kdtRevCalEntry_taxRate_PromptBox = new KDBizPromptBox();
        kdtRevCalEntry_taxRate_PromptBox.setQueryInfo("com.kingdee.eas.custom.bills.app.TaxRateQuery");
        kdtRevCalEntry_taxRate_PromptBox.setVisible(true);
        kdtRevCalEntry_taxRate_PromptBox.setEditable(true);
        kdtRevCalEntry_taxRate_PromptBox.setDisplayFormat("$number$");
        kdtRevCalEntry_taxRate_PromptBox.setEditFormat("$number$");
        kdtRevCalEntry_taxRate_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRevCalEntry_taxRate_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_taxRate_PromptBox);
        this.kdtRevCalEntry.getColumn("taxRate").setEditor(kdtRevCalEntry_taxRate_CellEditor);
        ObjectValueRender kdtRevCalEntry_taxRate_OVR = new ObjectValueRender();
        kdtRevCalEntry_taxRate_OVR.setFormat(new BizDataFormat("$tax$"));
        this.kdtRevCalEntry.getColumn("taxRate").setRenderer(kdtRevCalEntry_taxRate_OVR);
        KDFormattedTextField kdtRevCalEntry_noTaxHandFeeBud_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxHandFeeBud_TextField.setName("kdtRevCalEntry_noTaxHandFeeBud_TextField");
        kdtRevCalEntry_noTaxHandFeeBud_TextField.setVisible(true);
        kdtRevCalEntry_noTaxHandFeeBud_TextField.setEditable(true);
        kdtRevCalEntry_noTaxHandFeeBud_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxHandFeeBud_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxHandFeeBud_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRevCalEntry_noTaxHandFeeBud_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRevCalEntry_noTaxHandFeeBud_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxHandFeeBud_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxHandFeeBud_TextField);
        this.kdtRevCalEntry.getColumn("noTaxHandFeeBud").setEditor(kdtRevCalEntry_noTaxHandFeeBud_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noTaxConsultFeeBud_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxConsultFeeBud_TextField.setName("kdtRevCalEntry_noTaxConsultFeeBud_TextField");
        kdtRevCalEntry_noTaxConsultFeeBud_TextField.setVisible(true);
        kdtRevCalEntry_noTaxConsultFeeBud_TextField.setEditable(true);
        kdtRevCalEntry_noTaxConsultFeeBud_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxConsultFeeBud_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxConsultFeeBud_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRevCalEntry_noTaxConsultFeeBud_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRevCalEntry_noTaxConsultFeeBud_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxConsultFeeBud_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxConsultFeeBud_TextField);
        this.kdtRevCalEntry.getColumn("noTaxConsultFeeBud").setEditor(kdtRevCalEntry_noTaxConsultFeeBud_CellEditor);
        // kdtCashEntry
		String kdtCashEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol1\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol2\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol5\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol7\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol8\"><c:Protection locked=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol9\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol10\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol11\"><c:Protection hidden=\"true\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"inCash\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"inCashDetail\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"outCash\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"outCashDetail\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"cash\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"fundType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"costType\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"issue\" t:width=\"50\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"planDate\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"amount\" t:width=\"105\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"planid\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{inCash}</t:Cell><t:Cell>$Resource{inCashDetail}</t:Cell><t:Cell>$Resource{outCash}</t:Cell><t:Cell>$Resource{outCashDetail}</t:Cell><t:Cell>$Resource{cash}</t:Cell><t:Cell>$Resource{fundType}</t:Cell><t:Cell>$Resource{costType}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{planDate}</t:Cell><t:Cell>$Resource{amount}</t:Cell><t:Cell>$Resource{planid}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtCashEntry.setFormatXml(resHelper.translateString("kdtCashEntry",kdtCashEntryStrXML));

                this.kdtCashEntry.putBindContents("editData",new String[] {"seq","inCash","inCashDetail","outCash","outCashDetail","cash","fundType","costType","issue","planDate","amount","planid"});


        this.kdtCashEntry.checkParsed();
        KDFormattedTextField kdtCashEntry_seq_TextField = new KDFormattedTextField();
        kdtCashEntry_seq_TextField.setName("kdtCashEntry_seq_TextField");
        kdtCashEntry_seq_TextField.setVisible(true);
        kdtCashEntry_seq_TextField.setEditable(true);
        kdtCashEntry_seq_TextField.setHorizontalAlignment(2);
        kdtCashEntry_seq_TextField.setDataType(0);
        KDTDefaultCellEditor kdtCashEntry_seq_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_seq_TextField);
        this.kdtCashEntry.getColumn("seq").setEditor(kdtCashEntry_seq_CellEditor);
        KDFormattedTextField kdtCashEntry_inCash_TextField = new KDFormattedTextField();
        kdtCashEntry_inCash_TextField.setName("kdtCashEntry_inCash_TextField");
        kdtCashEntry_inCash_TextField.setVisible(true);
        kdtCashEntry_inCash_TextField.setEditable(true);
        kdtCashEntry_inCash_TextField.setHorizontalAlignment(2);
        kdtCashEntry_inCash_TextField.setDataType(1);
        	kdtCashEntry_inCash_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtCashEntry_inCash_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtCashEntry_inCash_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtCashEntry_inCash_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_inCash_TextField);
        this.kdtCashEntry.getColumn("inCash").setEditor(kdtCashEntry_inCash_CellEditor);
        KDTextField kdtCashEntry_inCashDetail_TextField = new KDTextField();
        kdtCashEntry_inCashDetail_TextField.setName("kdtCashEntry_inCashDetail_TextField");
        kdtCashEntry_inCashDetail_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtCashEntry_inCashDetail_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_inCashDetail_TextField);
        this.kdtCashEntry.getColumn("inCashDetail").setEditor(kdtCashEntry_inCashDetail_CellEditor);
        KDFormattedTextField kdtCashEntry_outCash_TextField = new KDFormattedTextField();
        kdtCashEntry_outCash_TextField.setName("kdtCashEntry_outCash_TextField");
        kdtCashEntry_outCash_TextField.setVisible(true);
        kdtCashEntry_outCash_TextField.setEditable(true);
        kdtCashEntry_outCash_TextField.setHorizontalAlignment(2);
        kdtCashEntry_outCash_TextField.setDataType(1);
        	kdtCashEntry_outCash_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtCashEntry_outCash_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtCashEntry_outCash_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtCashEntry_outCash_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_outCash_TextField);
        this.kdtCashEntry.getColumn("outCash").setEditor(kdtCashEntry_outCash_CellEditor);
        KDTextField kdtCashEntry_outCashDetail_TextField = new KDTextField();
        kdtCashEntry_outCashDetail_TextField.setName("kdtCashEntry_outCashDetail_TextField");
        kdtCashEntry_outCashDetail_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtCashEntry_outCashDetail_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_outCashDetail_TextField);
        this.kdtCashEntry.getColumn("outCashDetail").setEditor(kdtCashEntry_outCashDetail_CellEditor);
        KDFormattedTextField kdtCashEntry_cash_TextField = new KDFormattedTextField();
        kdtCashEntry_cash_TextField.setName("kdtCashEntry_cash_TextField");
        kdtCashEntry_cash_TextField.setVisible(true);
        kdtCashEntry_cash_TextField.setEditable(true);
        kdtCashEntry_cash_TextField.setHorizontalAlignment(2);
        kdtCashEntry_cash_TextField.setDataType(1);
        	kdtCashEntry_cash_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtCashEntry_cash_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtCashEntry_cash_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtCashEntry_cash_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_cash_TextField);
        this.kdtCashEntry.getColumn("cash").setEditor(kdtCashEntry_cash_CellEditor);
        KDComboBox kdtCashEntry_fundType_ComboBox = new KDComboBox();
        kdtCashEntry_fundType_ComboBox.setName("kdtCashEntry_fundType_ComboBox");
        kdtCashEntry_fundType_ComboBox.setVisible(true);
        kdtCashEntry_fundType_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.PaymentTypeEnum").toArray());
        KDTDefaultCellEditor kdtCashEntry_fundType_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_fundType_ComboBox);
        this.kdtCashEntry.getColumn("fundType").setEditor(kdtCashEntry_fundType_CellEditor);
        final KDBizPromptBox kdtCashEntry_costType_PromptBox = new KDBizPromptBox();
        kdtCashEntry_costType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtCashEntry_costType_PromptBox.setVisible(true);
        kdtCashEntry_costType_PromptBox.setEditable(true);
        kdtCashEntry_costType_PromptBox.setDisplayFormat("$number$");
        kdtCashEntry_costType_PromptBox.setEditFormat("$number$");
        kdtCashEntry_costType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtCashEntry_costType_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_costType_PromptBox);
        this.kdtCashEntry.getColumn("costType").setEditor(kdtCashEntry_costType_CellEditor);
        ObjectValueRender kdtCashEntry_costType_OVR = new ObjectValueRender();
        kdtCashEntry_costType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtCashEntry.getColumn("costType").setRenderer(kdtCashEntry_costType_OVR);
        KDTextField kdtCashEntry_issue_TextField = new KDTextField();
        kdtCashEntry_issue_TextField.setName("kdtCashEntry_issue_TextField");
        kdtCashEntry_issue_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtCashEntry_issue_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_issue_TextField);
        this.kdtCashEntry.getColumn("issue").setEditor(kdtCashEntry_issue_CellEditor);
        KDDatePicker kdtCashEntry_planDate_DatePicker = new KDDatePicker();
        kdtCashEntry_planDate_DatePicker.setName("kdtCashEntry_planDate_DatePicker");
        kdtCashEntry_planDate_DatePicker.setVisible(true);
        kdtCashEntry_planDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtCashEntry_planDate_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_planDate_DatePicker);
        this.kdtCashEntry.getColumn("planDate").setEditor(kdtCashEntry_planDate_CellEditor);
        KDFormattedTextField kdtCashEntry_amount_TextField = new KDFormattedTextField();
        kdtCashEntry_amount_TextField.setName("kdtCashEntry_amount_TextField");
        kdtCashEntry_amount_TextField.setVisible(true);
        kdtCashEntry_amount_TextField.setEditable(true);
        kdtCashEntry_amount_TextField.setHorizontalAlignment(2);
        kdtCashEntry_amount_TextField.setDataType(1);
        	kdtCashEntry_amount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtCashEntry_amount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtCashEntry_amount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtCashEntry_amount_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_amount_TextField);
        this.kdtCashEntry.getColumn("amount").setEditor(kdtCashEntry_amount_CellEditor);
        KDTextField kdtCashEntry_planid_TextField = new KDTextField();
        kdtCashEntry_planid_TextField.setName("kdtCashEntry_planid_TextField");
        kdtCashEntry_planid_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtCashEntry_planid_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_planid_TextField);
        this.kdtCashEntry.getColumn("planid").setEditor(kdtCashEntry_planid_CellEditor);
        // kdtOtherEntrys
		String kdtOtherEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol1\"><c:Protection locked=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol2\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol3\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol4\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol5\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol6\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol7\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol8\"><c:Protection locked=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol9\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol10\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol11\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol12\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"issueAfter\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"rentDateAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"rentAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"principalAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"4\" t:styleID=\"sCol4\" /><t:Column t:key=\"interestAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"5\" t:styleID=\"sCol5\" /><t:Column t:key=\"changeType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"changeDate\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"issueBefore\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"rentDateBefore\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"rentBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"principalBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"interestBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{issueAfter}</t:Cell><t:Cell>$Resource{rentDateAfter}</t:Cell><t:Cell>$Resource{rentAfter}</t:Cell><t:Cell>$Resource{principalAfter}</t:Cell><t:Cell>$Resource{interestAfter}</t:Cell><t:Cell>$Resource{changeType}</t:Cell><t:Cell>$Resource{changeDate}</t:Cell><t:Cell>$Resource{issueBefore}</t:Cell><t:Cell>$Resource{rentDateBefore}</t:Cell><t:Cell>$Resource{rentBefore}</t:Cell><t:Cell>$Resource{principalBefore}</t:Cell><t:Cell>$Resource{interestBefore}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtOtherEntrys.setFormatXml(resHelper.translateString("kdtOtherEntrys",kdtOtherEntrysStrXML));

                this.kdtOtherEntrys.putBindContents("editData",new String[] {"id","issueAfter","rentDateAfter","rentAfter","principalAfter","interestAfter","changeType","changeDate","issueBefore","rentDateBefore","rentBefore","principalBefore","interestBefore"});


        this.kdtOtherEntrys.checkParsed();
        KDTextField kdtOtherEntrys_issueAfter_TextField = new KDTextField();
        kdtOtherEntrys_issueAfter_TextField.setName("kdtOtherEntrys_issueAfter_TextField");
        kdtOtherEntrys_issueAfter_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtOtherEntrys_issueAfter_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_issueAfter_TextField);
        this.kdtOtherEntrys.getColumn("issueAfter").setEditor(kdtOtherEntrys_issueAfter_CellEditor);
        KDDatePicker kdtOtherEntrys_rentDateAfter_DatePicker = new KDDatePicker();
        kdtOtherEntrys_rentDateAfter_DatePicker.setName("kdtOtherEntrys_rentDateAfter_DatePicker");
        kdtOtherEntrys_rentDateAfter_DatePicker.setVisible(true);
        kdtOtherEntrys_rentDateAfter_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtOtherEntrys_rentDateAfter_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_rentDateAfter_DatePicker);
        this.kdtOtherEntrys.getColumn("rentDateAfter").setEditor(kdtOtherEntrys_rentDateAfter_CellEditor);
        KDFormattedTextField kdtOtherEntrys_rentAfter_TextField = new KDFormattedTextField();
        kdtOtherEntrys_rentAfter_TextField.setName("kdtOtherEntrys_rentAfter_TextField");
        kdtOtherEntrys_rentAfter_TextField.setVisible(true);
        kdtOtherEntrys_rentAfter_TextField.setEditable(true);
        kdtOtherEntrys_rentAfter_TextField.setHorizontalAlignment(2);
        kdtOtherEntrys_rentAfter_TextField.setDataType(1);
        	kdtOtherEntrys_rentAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtOtherEntrys_rentAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtOtherEntrys_rentAfter_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtOtherEntrys_rentAfter_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_rentAfter_TextField);
        this.kdtOtherEntrys.getColumn("rentAfter").setEditor(kdtOtherEntrys_rentAfter_CellEditor);
        KDFormattedTextField kdtOtherEntrys_principalAfter_TextField = new KDFormattedTextField();
        kdtOtherEntrys_principalAfter_TextField.setName("kdtOtherEntrys_principalAfter_TextField");
        kdtOtherEntrys_principalAfter_TextField.setVisible(true);
        kdtOtherEntrys_principalAfter_TextField.setEditable(true);
        kdtOtherEntrys_principalAfter_TextField.setHorizontalAlignment(2);
        kdtOtherEntrys_principalAfter_TextField.setDataType(1);
        	kdtOtherEntrys_principalAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtOtherEntrys_principalAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtOtherEntrys_principalAfter_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtOtherEntrys_principalAfter_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_principalAfter_TextField);
        this.kdtOtherEntrys.getColumn("principalAfter").setEditor(kdtOtherEntrys_principalAfter_CellEditor);
        KDFormattedTextField kdtOtherEntrys_interestAfter_TextField = new KDFormattedTextField();
        kdtOtherEntrys_interestAfter_TextField.setName("kdtOtherEntrys_interestAfter_TextField");
        kdtOtherEntrys_interestAfter_TextField.setVisible(true);
        kdtOtherEntrys_interestAfter_TextField.setEditable(true);
        kdtOtherEntrys_interestAfter_TextField.setHorizontalAlignment(2);
        kdtOtherEntrys_interestAfter_TextField.setDataType(1);
        	kdtOtherEntrys_interestAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtOtherEntrys_interestAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtOtherEntrys_interestAfter_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtOtherEntrys_interestAfter_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_interestAfter_TextField);
        this.kdtOtherEntrys.getColumn("interestAfter").setEditor(kdtOtherEntrys_interestAfter_CellEditor);
        KDComboBox kdtOtherEntrys_changeType_ComboBox = new KDComboBox();
        kdtOtherEntrys_changeType_ComboBox.setName("kdtOtherEntrys_changeType_ComboBox");
        kdtOtherEntrys_changeType_ComboBox.setVisible(true);
        kdtOtherEntrys_changeType_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.changeType").toArray());
        KDTDefaultCellEditor kdtOtherEntrys_changeType_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_changeType_ComboBox);
        this.kdtOtherEntrys.getColumn("changeType").setEditor(kdtOtherEntrys_changeType_CellEditor);
        KDDatePicker kdtOtherEntrys_changeDate_DatePicker = new KDDatePicker();
        kdtOtherEntrys_changeDate_DatePicker.setName("kdtOtherEntrys_changeDate_DatePicker");
        kdtOtherEntrys_changeDate_DatePicker.setVisible(true);
        kdtOtherEntrys_changeDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtOtherEntrys_changeDate_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_changeDate_DatePicker);
        this.kdtOtherEntrys.getColumn("changeDate").setEditor(kdtOtherEntrys_changeDate_CellEditor);
        KDTextField kdtOtherEntrys_issueBefore_TextField = new KDTextField();
        kdtOtherEntrys_issueBefore_TextField.setName("kdtOtherEntrys_issueBefore_TextField");
        kdtOtherEntrys_issueBefore_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtOtherEntrys_issueBefore_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_issueBefore_TextField);
        this.kdtOtherEntrys.getColumn("issueBefore").setEditor(kdtOtherEntrys_issueBefore_CellEditor);
        KDDatePicker kdtOtherEntrys_rentDateBefore_DatePicker = new KDDatePicker();
        kdtOtherEntrys_rentDateBefore_DatePicker.setName("kdtOtherEntrys_rentDateBefore_DatePicker");
        kdtOtherEntrys_rentDateBefore_DatePicker.setVisible(true);
        kdtOtherEntrys_rentDateBefore_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtOtherEntrys_rentDateBefore_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_rentDateBefore_DatePicker);
        this.kdtOtherEntrys.getColumn("rentDateBefore").setEditor(kdtOtherEntrys_rentDateBefore_CellEditor);
        KDFormattedTextField kdtOtherEntrys_rentBefore_TextField = new KDFormattedTextField();
        kdtOtherEntrys_rentBefore_TextField.setName("kdtOtherEntrys_rentBefore_TextField");
        kdtOtherEntrys_rentBefore_TextField.setVisible(true);
        kdtOtherEntrys_rentBefore_TextField.setEditable(true);
        kdtOtherEntrys_rentBefore_TextField.setHorizontalAlignment(2);
        kdtOtherEntrys_rentBefore_TextField.setDataType(1);
        	kdtOtherEntrys_rentBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtOtherEntrys_rentBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtOtherEntrys_rentBefore_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtOtherEntrys_rentBefore_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_rentBefore_TextField);
        this.kdtOtherEntrys.getColumn("rentBefore").setEditor(kdtOtherEntrys_rentBefore_CellEditor);
        KDFormattedTextField kdtOtherEntrys_principalBefore_TextField = new KDFormattedTextField();
        kdtOtherEntrys_principalBefore_TextField.setName("kdtOtherEntrys_principalBefore_TextField");
        kdtOtherEntrys_principalBefore_TextField.setVisible(true);
        kdtOtherEntrys_principalBefore_TextField.setEditable(true);
        kdtOtherEntrys_principalBefore_TextField.setHorizontalAlignment(2);
        kdtOtherEntrys_principalBefore_TextField.setDataType(1);
        	kdtOtherEntrys_principalBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtOtherEntrys_principalBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtOtherEntrys_principalBefore_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtOtherEntrys_principalBefore_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_principalBefore_TextField);
        this.kdtOtherEntrys.getColumn("principalBefore").setEditor(kdtOtherEntrys_principalBefore_CellEditor);
        KDFormattedTextField kdtOtherEntrys_interestBefore_TextField = new KDFormattedTextField();
        kdtOtherEntrys_interestBefore_TextField.setName("kdtOtherEntrys_interestBefore_TextField");
        kdtOtherEntrys_interestBefore_TextField.setVisible(true);
        kdtOtherEntrys_interestBefore_TextField.setEditable(true);
        kdtOtherEntrys_interestBefore_TextField.setHorizontalAlignment(2);
        kdtOtherEntrys_interestBefore_TextField.setDataType(1);
        	kdtOtherEntrys_interestBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtOtherEntrys_interestBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtOtherEntrys_interestBefore_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtOtherEntrys_interestBefore_CellEditor = new KDTDefaultCellEditor(kdtOtherEntrys_interestBefore_TextField);
        this.kdtOtherEntrys.getColumn("interestBefore").setEditor(kdtOtherEntrys_interestBefore_CellEditor);
        // panelBase		
        this.panelBase.setVisible(false);
        // panelSub
        // invDateils
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(65);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);		
        this.contcompany.setEnabled(false);
        // contNumber		
        this.contNumber.setBoundLabelText(resHelper.getString("contNumber.boundLabelText"));		
        this.contNumber.setBoundLabelLength(100);		
        this.contNumber.setBoundLabelUnderline(true);		
        this.contNumber.setBoundLabelAlignment(7);		
        this.contNumber.setVisible(true);		
        this.contNumber.setForeground(new java.awt.Color(0,0,0));
        // contBizDate		
        this.contBizDate.setBoundLabelText(resHelper.getString("contBizDate.boundLabelText"));		
        this.contBizDate.setBoundLabelLength(100);		
        this.contBizDate.setBoundLabelUnderline(true);		
        this.contBizDate.setBoundLabelAlignment(7);		
        this.contBizDate.setVisible(false);		
        this.contBizDate.setForeground(new java.awt.Color(0,0,0));
        // contotherAmount		
        this.contotherAmount.setBoundLabelText(resHelper.getString("contotherAmount.boundLabelText"));		
        this.contotherAmount.setBoundLabelLength(65);		
        this.contotherAmount.setBoundLabelUnderline(true);		
        this.contotherAmount.setVisible(true);
        // conttotalRent		
        this.conttotalRent.setBoundLabelText(resHelper.getString("conttotalRent.boundLabelText"));		
        this.conttotalRent.setBoundLabelLength(65);		
        this.conttotalRent.setBoundLabelUnderline(true);		
        this.conttotalRent.setVisible(true);
        // conttotalInterest		
        this.conttotalInterest.setBoundLabelText(resHelper.getString("conttotalInterest.boundLabelText"));		
        this.conttotalInterest.setBoundLabelLength(100);		
        this.conttotalInterest.setBoundLabelUnderline(true);		
        this.conttotalInterest.setVisible(true);
        // conttotalInterestNoTax		
        this.conttotalInterestNoTax.setBoundLabelText(resHelper.getString("conttotalInterestNoTax.boundLabelText"));		
        this.conttotalInterestNoTax.setBoundLabelLength(65);		
        this.conttotalInterestNoTax.setBoundLabelUnderline(true);		
        this.conttotalInterestNoTax.setVisible(true);
        // conttenant		
        this.conttenant.setBoundLabelText(resHelper.getString("conttenant.boundLabelText"));		
        this.conttenant.setBoundLabelLength(65);		
        this.conttenant.setBoundLabelUnderline(true);		
        this.conttenant.setVisible(false);
        // contnetfinancing		
        this.contnetfinancing.setBoundLabelText(resHelper.getString("contnetfinancing.boundLabelText"));		
        this.contnetfinancing.setBoundLabelLength(65);		
        this.contnetfinancing.setBoundLabelUnderline(true);		
        this.contnetfinancing.setVisible(true);
        // contrebate		
        this.contrebate.setBoundLabelText(resHelper.getString("contrebate.boundLabelText"));		
        this.contrebate.setBoundLabelLength(65);		
        this.contrebate.setBoundLabelUnderline(true);		
        this.contrebate.setVisible(true);
        // contcharge		
        this.contcharge.setBoundLabelText(resHelper.getString("contcharge.boundLabelText"));		
        this.contcharge.setBoundLabelLength(100);		
        this.contcharge.setBoundLabelUnderline(true);		
        this.contcharge.setVisible(true);
        // contconsult		
        this.contconsult.setBoundLabelText(resHelper.getString("contconsult.boundLabelText"));		
        this.contconsult.setBoundLabelLength(100);		
        this.contconsult.setBoundLabelUnderline(true);		
        this.contconsult.setVisible(true);
        // conthirePurchase		
        this.conthirePurchase.setBoundLabelText(resHelper.getString("conthirePurchase.boundLabelText"));		
        this.conthirePurchase.setBoundLabelLength(100);		
        this.conthirePurchase.setBoundLabelUnderline(true);		
        this.conthirePurchase.setVisible(true);
        // continitialPayment		
        this.continitialPayment.setBoundLabelText(resHelper.getString("continitialPayment.boundLabelText"));		
        this.continitialPayment.setBoundLabelLength(65);		
        this.continitialPayment.setBoundLabelUnderline(true);		
        this.continitialPayment.setVisible(true);
        // contdeposit		
        this.contdeposit.setBoundLabelText(resHelper.getString("contdeposit.boundLabelText"));		
        this.contdeposit.setBoundLabelLength(100);		
        this.contdeposit.setBoundLabelUnderline(true);		
        this.contdeposit.setVisible(true);
        // conteuipment		
        this.conteuipment.setBoundLabelText(resHelper.getString("conteuipment.boundLabelText"));		
        this.conteuipment.setBoundLabelLength(100);		
        this.conteuipment.setBoundLabelUnderline(true);		
        this.conteuipment.setVisible(true);
        // contendDate		
        this.contendDate.setBoundLabelText(resHelper.getString("contendDate.boundLabelText"));		
        this.contendDate.setBoundLabelLength(65);		
        this.contendDate.setBoundLabelUnderline(true);		
        this.contendDate.setVisible(true);
        // contstartDate		
        this.contstartDate.setBoundLabelText(resHelper.getString("contstartDate.boundLabelText"));		
        this.contstartDate.setBoundLabelLength(100);		
        this.contstartDate.setBoundLabelUnderline(true);		
        this.contstartDate.setVisible(true);
        // contexportDate		
        this.contexportDate.setBoundLabelText(resHelper.getString("contexportDate.boundLabelText"));		
        this.contexportDate.setBoundLabelLength(65);		
        this.contexportDate.setBoundLabelUnderline(true);		
        this.contexportDate.setVisible(true);
        // contpublishDate		
        this.contpublishDate.setBoundLabelText(resHelper.getString("contpublishDate.boundLabelText"));		
        this.contpublishDate.setBoundLabelLength(100);		
        this.contpublishDate.setBoundLabelUnderline(true);		
        this.contpublishDate.setVisible(true);		
        this.contpublishDate.setEnabled(false);
        // contpackageDate		
        this.contpackageDate.setBoundLabelText(resHelper.getString("contpackageDate.boundLabelText"));		
        this.contpackageDate.setBoundLabelLength(65);		
        this.contpackageDate.setBoundLabelUnderline(true);		
        this.contpackageDate.setVisible(true);
        // contpackage		
        this.contpackage.setBoundLabelText(resHelper.getString("contpackage.boundLabelText"));		
        this.contpackage.setBoundLabelLength(100);		
        this.contpackage.setBoundLabelUnderline(true);		
        this.contpackage.setVisible(true);		
        this.contpackage.setEnabled(false);
        // continterestState		
        this.continterestState.setBoundLabelText(resHelper.getString("continterestState.boundLabelText"));		
        this.continterestState.setBoundLabelLength(65);		
        this.continterestState.setBoundLabelUnderline(true);		
        this.continterestState.setVisible(true);
        // conteleasingId		
        this.conteleasingId.setBoundLabelText(resHelper.getString("conteleasingId.boundLabelText"));		
        this.conteleasingId.setBoundLabelLength(100);		
        this.conteleasingId.setBoundLabelUnderline(true);		
        this.conteleasingId.setVisible(false);
        // contpremiumIn		
        this.contpremiumIn.setBoundLabelText(resHelper.getString("contpremiumIn.boundLabelText"));		
        this.contpremiumIn.setBoundLabelLength(100);		
        this.contpremiumIn.setBoundLabelUnderline(true);		
        this.contpremiumIn.setVisible(true);
        // contpremiumOut		
        this.contpremiumOut.setBoundLabelText(resHelper.getString("contpremiumOut.boundLabelText"));		
        this.contpremiumOut.setBoundLabelLength(65);		
        this.contpremiumOut.setBoundLabelUnderline(true);		
        this.contpremiumOut.setVisible(true);
        // contadjustInterestWay		
        this.contadjustInterestWay.setBoundLabelText(resHelper.getString("contadjustInterestWay.boundLabelText"));		
        this.contadjustInterestWay.setBoundLabelLength(100);		
        this.contadjustInterestWay.setBoundLabelUnderline(true);		
        this.contadjustInterestWay.setVisible(true);
        // contadjustInterestTime		
        this.contadjustInterestTime.setBoundLabelText(resHelper.getString("contadjustInterestTime.boundLabelText"));		
        this.contadjustInterestTime.setBoundLabelLength(65);		
        this.contadjustInterestTime.setBoundLabelUnderline(true);		
        this.contadjustInterestTime.setVisible(true);
        // contIRR		
        this.contIRR.setBoundLabelText(resHelper.getString("contIRR.boundLabelText"));		
        this.contIRR.setBoundLabelLength(65);		
        this.contIRR.setBoundLabelUnderline(true);		
        this.contIRR.setVisible(true);
        // contXIRR		
        this.contXIRR.setBoundLabelText(resHelper.getString("contXIRR.boundLabelText"));		
        this.contXIRR.setBoundLabelLength(100);		
        this.contXIRR.setBoundLabelUnderline(true);		
        this.contXIRR.setVisible(true);
        // continterestRate		
        this.continterestRate.setBoundLabelText(resHelper.getString("continterestRate.boundLabelText"));		
        this.continterestRate.setBoundLabelLength(65);		
        this.continterestRate.setBoundLabelUnderline(true);		
        this.continterestRate.setVisible(true);
        // contotherOut		
        this.contotherOut.setBoundLabelText(resHelper.getString("contotherOut.boundLabelText"));		
        this.contotherOut.setBoundLabelLength(65);		
        this.contotherOut.setBoundLabelUnderline(true);		
        this.contotherOut.setVisible(true);
        // contimportDate		
        this.contimportDate.setBoundLabelText(resHelper.getString("contimportDate.boundLabelText"));		
        this.contimportDate.setBoundLabelLength(65);		
        this.contimportDate.setBoundLabelUnderline(true);		
        this.contimportDate.setVisible(true);
        // chkisNotShare		
        this.chkisNotShare.setText(resHelper.getString("chkisNotShare.text"));		
        this.chkisNotShare.setVisible(false);		
        this.chkisNotShare.setHorizontalAlignment(2);		
        this.chkisNotShare.setEnabled(false);
        // contsysSource		
        this.contsysSource.setBoundLabelText(resHelper.getString("contsysSource.boundLabelText"));		
        this.contsysSource.setBoundLabelLength(100);		
        this.contsysSource.setBoundLabelUnderline(true);		
        this.contsysSource.setVisible(false);
        // contstatus		
        this.contstatus.setBoundLabelText(resHelper.getString("contstatus.boundLabelText"));		
        this.contstatus.setBoundLabelLength(65);		
        this.contstatus.setBoundLabelUnderline(true);		
        this.contstatus.setVisible(true);
        // contsuppliers		
        this.contsuppliers.setBoundLabelText(resHelper.getString("contsuppliers.boundLabelText"));		
        this.contsuppliers.setBoundLabelLength(100);		
        this.contsuppliers.setBoundLabelUnderline(true);		
        this.contsuppliers.setVisible(true);
        // contdepartStr		
        this.contdepartStr.setBoundLabelText(resHelper.getString("contdepartStr.boundLabelText"));		
        this.contdepartStr.setBoundLabelLength(65);		
        this.contdepartStr.setBoundLabelUnderline(true);		
        this.contdepartStr.setVisible(true);
        // contbizTypeDisplay		
        this.contbizTypeDisplay.setBoundLabelText(resHelper.getString("contbizTypeDisplay.boundLabelText"));		
        this.contbizTypeDisplay.setBoundLabelLength(100);		
        this.contbizTypeDisplay.setBoundLabelUnderline(true);		
        this.contbizTypeDisplay.setVisible(true);
        // contchangeDate		
        this.contchangeDate.setBoundLabelText(resHelper.getString("contchangeDate.boundLabelText"));		
        this.contchangeDate.setBoundLabelLength(65);		
        this.contchangeDate.setBoundLabelUnderline(true);		
        this.contchangeDate.setVisible(false);
        // contproject		
        this.contproject.setBoundLabelText(resHelper.getString("contproject.boundLabelText"));		
        this.contproject.setBoundLabelLength(100);		
        this.contproject.setBoundLabelUnderline(true);
        // conttenantStr		
        this.conttenantStr.setBoundLabelText(resHelper.getString("conttenantStr.boundLabelText"));		
        this.conttenantStr.setBoundLabelLength(65);		
        this.conttenantStr.setBoundLabelUnderline(true);		
        this.conttenantStr.setVisible(true);
        // contprovince		
        this.contprovince.setBoundLabelText(resHelper.getString("contprovince.boundLabelText"));		
        this.contprovince.setBoundLabelLength(65);		
        this.contprovince.setBoundLabelUnderline(true);		
        this.contprovince.setVisible(true);
        // contrefFeeType		
        this.contrefFeeType.setBoundLabelText(resHelper.getString("contrefFeeType.boundLabelText"));		
        this.contrefFeeType.setBoundLabelLength(100);		
        this.contrefFeeType.setBoundLabelUnderline(true);		
        this.contrefFeeType.setVisible(true);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setDisplayFormat("$number$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(true);
        // txtNumber		
        this.txtNumber.setMaxLength(80);		
        this.txtNumber.setHorizontalAlignment(2);		
        this.txtNumber.setRequired(true);		
        this.txtNumber.setForeground(new java.awt.Color(0,0,0));		
        this.txtNumber.setEditable(false);
        // pkBizDate		
        this.pkBizDate.setEnabled(false);		
        this.pkBizDate.setRequired(false);		
        this.pkBizDate.setForeground(new java.awt.Color(0,0,0));
        // txtotherAmount		
        this.txtotherAmount.setDataType(1);		
        this.txtotherAmount.setSupportedEmpty(true);		
        this.txtotherAmount.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherAmount.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherAmount.setPrecision(2);		
        this.txtotherAmount.setRequired(false);		
        this.txtotherAmount.setEditable(false);
        this.txtotherAmount.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtotherAmount_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txttotalRent		
        this.txttotalRent.setDataType(1);		
        this.txttotalRent.setSupportedEmpty(true);		
        this.txttotalRent.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalRent.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalRent.setPrecision(2);		
        this.txttotalRent.setRequired(false);		
        this.txttotalRent.setEditable(false);
        this.txttotalRent.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txttotalRent_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txttotalInterest		
        this.txttotalInterest.setDataType(1);		
        this.txttotalInterest.setSupportedEmpty(true);		
        this.txttotalInterest.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalInterest.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalInterest.setPrecision(2);		
        this.txttotalInterest.setRequired(false);		
        this.txttotalInterest.setEditable(false);
        this.txttotalInterest.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txttotalInterest_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txttotalInterestNoTax		
        this.txttotalInterestNoTax.setDataType(1);		
        this.txttotalInterestNoTax.setSupportedEmpty(true);		
        this.txttotalInterestNoTax.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalInterestNoTax.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalInterestNoTax.setPrecision(2);		
        this.txttotalInterestNoTax.setRequired(false);		
        this.txttotalInterestNoTax.setEditable(false);
        // prmttenant		
        this.prmttenant.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");		
        this.prmttenant.setDisplayFormat("$name$");		
        this.prmttenant.setEditFormat("$number$");		
        this.prmttenant.setCommitFormat("$number$");		
        this.prmttenant.setRequired(true);
        // txtnetfinancing		
        this.txtnetfinancing.setDataType(1);		
        this.txtnetfinancing.setSupportedEmpty(true);		
        this.txtnetfinancing.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtnetfinancing.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtnetfinancing.setPrecision(2);		
        this.txtnetfinancing.setRequired(false);		
        this.txtnetfinancing.setEditable(false);
        this.txtnetfinancing.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtnetfinancing_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txtrebate		
        this.txtrebate.setDataType(1);		
        this.txtrebate.setSupportedEmpty(true);		
        this.txtrebate.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtrebate.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtrebate.setPrecision(2);		
        this.txtrebate.setRequired(false);		
        this.txtrebate.setEditable(false);
        this.txtrebate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    txtrebate_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        this.txtrebate.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtrebate_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txtcharge		
        this.txtcharge.setDataType(1);		
        this.txtcharge.setSupportedEmpty(true);		
        this.txtcharge.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtcharge.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtcharge.setPrecision(2);		
        this.txtcharge.setRequired(false);		
        this.txtcharge.setEditable(false);
        this.txtcharge.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtcharge_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txtconsult		
        this.txtconsult.setDataType(1);		
        this.txtconsult.setSupportedEmpty(true);		
        this.txtconsult.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtconsult.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtconsult.setPrecision(2);		
        this.txtconsult.setRequired(false);		
        this.txtconsult.setEditable(false);
        this.txtconsult.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtconsult_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txthirePurchase		
        this.txthirePurchase.setDataType(1);		
        this.txthirePurchase.setSupportedEmpty(true);		
        this.txthirePurchase.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txthirePurchase.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txthirePurchase.setPrecision(2);		
        this.txthirePurchase.setRequired(false);		
        this.txthirePurchase.setEditable(false);
        this.txthirePurchase.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txthirePurchase_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txtinitialPayment		
        this.txtinitialPayment.setDataType(1);		
        this.txtinitialPayment.setSupportedEmpty(true);		
        this.txtinitialPayment.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinitialPayment.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinitialPayment.setPrecision(2);		
        this.txtinitialPayment.setRequired(false);		
        this.txtinitialPayment.setEditable(false);
        this.txtinitialPayment.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtinitialPayment_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txtdeposit		
        this.txtdeposit.setDataType(1);		
        this.txtdeposit.setSupportedEmpty(true);		
        this.txtdeposit.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtdeposit.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtdeposit.setPrecision(2);		
        this.txtdeposit.setRequired(false);		
        this.txtdeposit.setEditable(false);
        this.txtdeposit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    txtdeposit_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        this.txtdeposit.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtdeposit_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txteuipment		
        this.txteuipment.setDataType(1);		
        this.txteuipment.setSupportedEmpty(true);		
        this.txteuipment.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txteuipment.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txteuipment.setPrecision(2);		
        this.txteuipment.setRequired(false);		
        this.txteuipment.setEditable(false);
        this.txteuipment.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txteuipment_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        this.txteuipment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    txteuipment_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // pkendDate		
        this.pkendDate.setRequired(false);		
        this.pkendDate.setEditable(false);
        // pkstartDate		
        this.pkstartDate.setRequired(true);		
        this.pkstartDate.setEditable(false);
        // pkexportDate		
        this.pkexportDate.setRequired(false);		
        this.pkexportDate.setEditable(false);
        // pkpublishDate		
        this.pkpublishDate.setRequired(false);		
        this.pkpublishDate.setEditable(false);
        // pkpackageDate		
        this.pkpackageDate.setRequired(false);		
        this.pkpackageDate.setEditable(false);
        // txtpackage		
        this.txtpackage.setHorizontalAlignment(2);		
        this.txtpackage.setMaxLength(100);		
        this.txtpackage.setRequired(false);		
        this.txtpackage.setEditable(false);
        // interestState		
        this.interestState.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.interestState").toArray());		
        this.interestState.setRequired(false);
        // txteleasingId		
        this.txteleasingId.setVisible(false);		
        this.txteleasingId.setHorizontalAlignment(2);		
        this.txteleasingId.setMaxLength(100);		
        this.txteleasingId.setRequired(false);
        // txtpremiumIn		
        this.txtpremiumIn.setDataType(1);		
        this.txtpremiumIn.setSupportedEmpty(true);		
        this.txtpremiumIn.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtpremiumIn.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtpremiumIn.setPrecision(2);		
        this.txtpremiumIn.setRequired(false);		
        this.txtpremiumIn.setEditable(false);
        this.txtpremiumIn.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtpremiumIn_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txtpremiumOut		
        this.txtpremiumOut.setDataType(1);		
        this.txtpremiumOut.setSupportedEmpty(true);		
        this.txtpremiumOut.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtpremiumOut.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtpremiumOut.setPrecision(2);		
        this.txtpremiumOut.setRequired(false);		
        this.txtpremiumOut.setEditable(false);
        this.txtpremiumOut.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtpremiumOut_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txtadjustInterestWay		
        this.txtadjustInterestWay.setHorizontalAlignment(2);		
        this.txtadjustInterestWay.setMaxLength(100);		
        this.txtadjustInterestWay.setRequired(false);
        // txtadjustInterestTime		
        this.txtadjustInterestTime.setHorizontalAlignment(2);		
        this.txtadjustInterestTime.setMaxLength(100);		
        this.txtadjustInterestTime.setRequired(false);
        this.txtadjustInterestTime.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    txtadjustInterestTime_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // txtIRR		
        this.txtIRR.setHorizontalAlignment(2);		
        this.txtIRR.setDataType(1);		
        this.txtIRR.setSupportedEmpty(true);		
        this.txtIRR.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtIRR.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtIRR.setPrecision(2);		
        this.txtIRR.setRequired(false);
        // txtXIRR		
        this.txtXIRR.setHorizontalAlignment(2);		
        this.txtXIRR.setDataType(1);		
        this.txtXIRR.setSupportedEmpty(true);		
        this.txtXIRR.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtXIRR.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtXIRR.setPrecision(2);		
        this.txtXIRR.setRequired(false);
        // txtinterestRate		
        this.txtinterestRate.setHorizontalAlignment(2);		
        this.txtinterestRate.setDataType(1);		
        this.txtinterestRate.setSupportedEmpty(true);		
        this.txtinterestRate.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtinterestRate.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtinterestRate.setPrecision(2);		
        this.txtinterestRate.setRequired(false);
        this.txtinterestRate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    txtinterestRate_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // txtotherOut		
        this.txtotherOut.setDataType(1);		
        this.txtotherOut.setSupportedEmpty(true);		
        this.txtotherOut.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtotherOut.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtotherOut.setPrecision(2);		
        this.txtotherOut.setRequired(false);		
        this.txtotherOut.setEditable(false);
        this.txtotherOut.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    txtotherOut_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // pkimportDate		
        this.pkimportDate.setRequired(false);		
        this.pkimportDate.setEditable(false);
        // txtsysSource		
        this.txtsysSource.setVisible(false);		
        this.txtsysSource.setHorizontalAlignment(2);		
        this.txtsysSource.setMaxLength(100);		
        this.txtsysSource.setRequired(false);
        // status		
        this.status.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.tenantStatus").toArray());		
        this.status.setRequired(false);
        // txtsuppliers		
        this.txtsuppliers.setHorizontalAlignment(2);		
        this.txtsuppliers.setMaxLength(255);		
        this.txtsuppliers.setRequired(false);		
        this.txtsuppliers.setEditable(false);
        // txtdepartStr		
        this.txtdepartStr.setHorizontalAlignment(2);		
        this.txtdepartStr.setMaxLength(100);		
        this.txtdepartStr.setRequired(false);
        // prmtbizTypeDisplay		
        this.prmtbizTypeDisplay.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");		
        this.prmtbizTypeDisplay.setEditable(true);		
        this.prmtbizTypeDisplay.setDisplayFormat("$name$");		
        this.prmtbizTypeDisplay.setEditFormat("$number$");		
        this.prmtbizTypeDisplay.setCommitFormat("$number$");		
        this.prmtbizTypeDisplay.setRequired(false);
        // pkchangeDate		
        this.pkchangeDate.setRequired(false);
        // prmtproject		
        this.prmtproject.setQueryInfo("com.kingdee.eas.basedata.master.auxacct.app.GeneralAsstActTypeQuery");		
        this.prmtproject.setEditable(true);		
        this.prmtproject.setDisplayFormat("$name$");		
        this.prmtproject.setEditFormat("$number$");		
        this.prmtproject.setCommitFormat("$number$");		
        this.prmtproject.setRequired(false);
        this.prmtproject.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    prmtproject_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txttenantStr		
        this.txttenantStr.setVisible(true);		
        this.txttenantStr.setHorizontalAlignment(2);		
        this.txttenantStr.setMaxLength(255);		
        this.txttenantStr.setRequired(false);
        // txtprovince		
        this.txtprovince.setVisible(true);		
        this.txtprovince.setHorizontalAlignment(2);		
        this.txtprovince.setMaxLength(100);		
        this.txtprovince.setRequired(false);
        // txtrefFeeType		
        this.txtrefFeeType.setVisible(true);		
        this.txtrefFeeType.setHorizontalAlignment(2);		
        this.txtrefFeeType.setMaxLength(100);		
        this.txtrefFeeType.setRequired(false);
        // contname		
        this.contname.setBoundLabelText(resHelper.getString("contname.boundLabelText"));		
        this.contname.setBoundLabelLength(100);		
        this.contname.setBoundLabelUnderline(true);		
        this.contname.setVisible(false);
        // contprojectNum		
        this.contprojectNum.setBoundLabelText(resHelper.getString("contprojectNum.boundLabelText"));		
        this.contprojectNum.setBoundLabelLength(100);		
        this.contprojectNum.setBoundLabelUnderline(true);		
        this.contprojectNum.setVisible(false);
        // chkisImport		
        this.chkisImport.setText(resHelper.getString("chkisImport.text"));		
        this.chkisImport.setHorizontalAlignment(2);		
        this.chkisImport.setEnabled(false);
        // contdepartment		
        this.contdepartment.setBoundLabelText(resHelper.getString("contdepartment.boundLabelText"));		
        this.contdepartment.setBoundLabelLength(100);		
        this.contdepartment.setBoundLabelUnderline(true);		
        this.contdepartment.setVisible(false);
        // contsubDepartment		
        this.contsubDepartment.setBoundLabelText(resHelper.getString("contsubDepartment.boundLabelText"));		
        this.contsubDepartment.setBoundLabelLength(100);		
        this.contsubDepartment.setBoundLabelUnderline(true);		
        this.contsubDepartment.setVisible(false);
        // contInvestment		
        this.contInvestment.setBoundLabelText(resHelper.getString("contInvestment.boundLabelText"));		
        this.contInvestment.setBoundLabelLength(100);		
        this.contInvestment.setBoundLabelUnderline(true);		
        this.contInvestment.setVisible(false);
        // contindustryG1		
        this.contindustryG1.setBoundLabelText(resHelper.getString("contindustryG1.boundLabelText"));		
        this.contindustryG1.setBoundLabelLength(100);		
        this.contindustryG1.setBoundLabelUnderline(true);		
        this.contindustryG1.setVisible(true);
        // contindustryG2		
        this.contindustryG2.setBoundLabelText(resHelper.getString("contindustryG2.boundLabelText"));		
        this.contindustryG2.setBoundLabelLength(100);		
        this.contindustryG2.setBoundLabelUnderline(true);		
        this.contindustryG2.setVisible(true);
        // contindustryG3		
        this.contindustryG3.setBoundLabelText(resHelper.getString("contindustryG3.boundLabelText"));		
        this.contindustryG3.setBoundLabelLength(100);		
        this.contindustryG3.setBoundLabelUnderline(true);		
        this.contindustryG3.setVisible(true);
        // chkisLast		
        this.chkisLast.setText(resHelper.getString("chkisLast.text"));		
        this.chkisLast.setHorizontalAlignment(2);		
        this.chkisLast.setEnabled(false);
        // chkisCheck		
        this.chkisCheck.setText(resHelper.getString("chkisCheck.text"));		
        this.chkisCheck.setHorizontalAlignment(2);		
        this.chkisCheck.setEnabled(false);
        // contpayType		
        this.contpayType.setBoundLabelText(resHelper.getString("contpayType.boundLabelText"));		
        this.contpayType.setBoundLabelLength(100);		
        this.contpayType.setBoundLabelUnderline(true);		
        this.contpayType.setVisible(true);
        // contversion		
        this.contversion.setBoundLabelText(resHelper.getString("contversion.boundLabelText"));		
        this.contversion.setBoundLabelLength(100);		
        this.contversion.setBoundLabelUnderline(true);		
        this.contversion.setVisible(true);
        // contsourceSys		
        this.contsourceSys.setBoundLabelText(resHelper.getString("contsourceSys.boundLabelText"));		
        this.contsourceSys.setBoundLabelLength(100);		
        this.contsourceSys.setBoundLabelUnderline(true);		
        this.contsourceSys.setVisible(false);
        // contalsoRentInt		
        this.contalsoRentInt.setBoundLabelText(resHelper.getString("contalsoRentInt.boundLabelText"));		
        this.contalsoRentInt.setBoundLabelLength(100);		
        this.contalsoRentInt.setBoundLabelUnderline(true);		
        this.contalsoRentInt.setVisible(true);
        // contprojectName		
        this.contprojectName.setBoundLabelText(resHelper.getString("contprojectName.boundLabelText"));		
        this.contprojectName.setBoundLabelLength(100);		
        this.contprojectName.setBoundLabelUnderline(true);		
        this.contprojectName.setVisible(true);
        // contprojectNumber		
        this.contprojectNumber.setBoundLabelText(resHelper.getString("contprojectNumber.boundLabelText"));		
        this.contprojectNumber.setBoundLabelLength(100);		
        this.contprojectNumber.setBoundLabelUnderline(true);		
        this.contprojectNumber.setVisible(true);
        // contIRR_ele		
        this.contIRR_ele.setBoundLabelText(resHelper.getString("contIRR_ele.boundLabelText"));		
        this.contIRR_ele.setBoundLabelLength(100);		
        this.contIRR_ele.setBoundLabelUnderline(true);		
        this.contIRR_ele.setVisible(false);
        // contXIRR_ele		
        this.contXIRR_ele.setBoundLabelText(resHelper.getString("contXIRR_ele.boundLabelText"));		
        this.contXIRR_ele.setBoundLabelLength(100);		
        this.contXIRR_ele.setBoundLabelUnderline(true);		
        this.contXIRR_ele.setVisible(false);
        // continterestRate_ele		
        this.continterestRate_ele.setBoundLabelText(resHelper.getString("continterestRate_ele.boundLabelText"));		
        this.continterestRate_ele.setBoundLabelLength(100);		
        this.continterestRate_ele.setBoundLabelUnderline(true);		
        this.continterestRate_ele.setVisible(false);
        // contadjustInterestWay_ele		
        this.contadjustInterestWay_ele.setBoundLabelText(resHelper.getString("contadjustInterestWay_ele.boundLabelText"));		
        this.contadjustInterestWay_ele.setBoundLabelLength(100);		
        this.contadjustInterestWay_ele.setBoundLabelUnderline(true);		
        this.contadjustInterestWay_ele.setVisible(false);
        // contadjustInterestTime_ele		
        this.contadjustInterestTime_ele.setBoundLabelText(resHelper.getString("contadjustInterestTime_ele.boundLabelText"));		
        this.contadjustInterestTime_ele.setBoundLabelLength(100);		
        this.contadjustInterestTime_ele.setBoundLabelUnderline(true);		
        this.contadjustInterestTime_ele.setVisible(false);
        // chkeasClose		
        this.chkeasClose.setText(resHelper.getString("chkeasClose.text"));		
        this.chkeasClose.setVisible(false);		
        this.chkeasClose.setHorizontalAlignment(2);
        // contbizDepartStr		
        this.contbizDepartStr.setBoundLabelText(resHelper.getString("contbizDepartStr.boundLabelText"));		
        this.contbizDepartStr.setBoundLabelLength(100);		
        this.contbizDepartStr.setBoundLabelUnderline(true);		
        this.contbizDepartStr.setVisible(true);
        // contsubBizDepartStr		
        this.contsubBizDepartStr.setBoundLabelText(resHelper.getString("contsubBizDepartStr.boundLabelText"));		
        this.contsubBizDepartStr.setBoundLabelLength(100);		
        this.contsubBizDepartStr.setBoundLabelUnderline(true);		
        this.contsubBizDepartStr.setVisible(true);
        // contrelateBizNo		
        this.contrelateBizNo.setBoundLabelText(resHelper.getString("contrelateBizNo.boundLabelText"));		
        this.contrelateBizNo.setBoundLabelLength(100);		
        this.contrelateBizNo.setBoundLabelUnderline(true);		
        this.contrelateBizNo.setVisible(false);		
        this.contrelateBizNo.setEnabled(false);
        // contreceDate		
        this.contreceDate.setBoundLabelText(resHelper.getString("contreceDate.boundLabelText"));		
        this.contreceDate.setBoundLabelLength(100);		
        this.contreceDate.setBoundLabelUnderline(true);		
        this.contreceDate.setVisible(true);
        // txtname		
        this.txtname.setHorizontalAlignment(2);		
        this.txtname.setMaxLength(100);		
        this.txtname.setRequired(false);		
        this.txtname.setVisible(false);
        // txtprojectNum		
        this.txtprojectNum.setHorizontalAlignment(2);		
        this.txtprojectNum.setMaxLength(100);		
        this.txtprojectNum.setRequired(false);		
        this.txtprojectNum.setVisible(false);
        // prmtdepartment		
        this.prmtdepartment.setQueryInfo("com.kingdee.eas.basedata.org.app.AdminItemQuery");		
        this.prmtdepartment.setDisplayFormat("$name$");		
        this.prmtdepartment.setEditFormat("$number$");		
        this.prmtdepartment.setCommitFormat("$number$");		
        this.prmtdepartment.setRequired(false);		
        this.prmtdepartment.setVisible(false);
        // prmtsubDepartment		
        this.prmtsubDepartment.setQueryInfo("com.kingdee.eas.basedata.org.app.AdminItemQuery");		
        this.prmtsubDepartment.setDisplayFormat("$name$");		
        this.prmtsubDepartment.setEditFormat("$number$");		
        this.prmtsubDepartment.setCommitFormat("$number$");		
        this.prmtsubDepartment.setRequired(false);		
        this.prmtsubDepartment.setVisible(false);
        // txtInvestment		
        this.txtInvestment.setHorizontalAlignment(2);		
        this.txtInvestment.setDataType(1);		
        this.txtInvestment.setSupportedEmpty(true);		
        this.txtInvestment.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtInvestment.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtInvestment.setPrecision(2);		
        this.txtInvestment.setRequired(false);		
        this.txtInvestment.setEnabled(false);
        // txtindustryG1		
        this.txtindustryG1.setHorizontalAlignment(2);		
        this.txtindustryG1.setMaxLength(100);		
        this.txtindustryG1.setRequired(false);
        // txtindustryG2		
        this.txtindustryG2.setHorizontalAlignment(2);		
        this.txtindustryG2.setMaxLength(100);		
        this.txtindustryG2.setRequired(false);
        // txtindustryG3		
        this.txtindustryG3.setHorizontalAlignment(2);		
        this.txtindustryG3.setMaxLength(100);		
        this.txtindustryG3.setRequired(false);
        // txtpayType		
        this.txtpayType.setHorizontalAlignment(2);		
        this.txtpayType.setMaxLength(100);		
        this.txtpayType.setRequired(false);		
        this.txtpayType.setEditable(false);
        // txtversion		
        this.txtversion.setHorizontalAlignment(2);		
        this.txtversion.setDataType(1);		
        this.txtversion.setSupportedEmpty(true);		
        this.txtversion.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtversion.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtversion.setPrecision(10);		
        this.txtversion.setRequired(false);		
        this.txtversion.setEditable(false);
        // txtsourceSys		
        this.txtsourceSys.setVisible(false);		
        this.txtsourceSys.setHorizontalAlignment(2);		
        this.txtsourceSys.setMaxLength(100);		
        this.txtsourceSys.setRequired(false);
        // txtalsoRentInt		
        this.txtalsoRentInt.setHorizontalAlignment(2);		
        this.txtalsoRentInt.setMaxLength(100);		
        this.txtalsoRentInt.setRequired(false);		
        this.txtalsoRentInt.setEditable(false);
        // txtprojectName		
        this.txtprojectName.setHorizontalAlignment(2);		
        this.txtprojectName.setMaxLength(100);		
        this.txtprojectName.setRequired(false);		
        this.txtprojectName.setEditable(false);
        // txtprojectNumber		
        this.txtprojectNumber.setHorizontalAlignment(2);		
        this.txtprojectNumber.setMaxLength(100);		
        this.txtprojectNumber.setRequired(false);		
        this.txtprojectNumber.setEditable(false);
        // txtIRR_ele		
        this.txtIRR_ele.setVisible(false);		
        this.txtIRR_ele.setHorizontalAlignment(2);		
        this.txtIRR_ele.setDataType(1);		
        this.txtIRR_ele.setSupportedEmpty(true);		
        this.txtIRR_ele.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtIRR_ele.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtIRR_ele.setPrecision(6);		
        this.txtIRR_ele.setRequired(false);
        // txtXIRR_ele		
        this.txtXIRR_ele.setVisible(false);		
        this.txtXIRR_ele.setHorizontalAlignment(2);		
        this.txtXIRR_ele.setDataType(1);		
        this.txtXIRR_ele.setSupportedEmpty(true);		
        this.txtXIRR_ele.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtXIRR_ele.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtXIRR_ele.setPrecision(6);		
        this.txtXIRR_ele.setRequired(false);
        // txtinterestRate_ele		
        this.txtinterestRate_ele.setVisible(false);		
        this.txtinterestRate_ele.setHorizontalAlignment(2);		
        this.txtinterestRate_ele.setDataType(1);		
        this.txtinterestRate_ele.setSupportedEmpty(true);		
        this.txtinterestRate_ele.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtinterestRate_ele.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtinterestRate_ele.setPrecision(6);		
        this.txtinterestRate_ele.setRequired(false);
        // txtadjustInterestWay_ele		
        this.txtadjustInterestWay_ele.setVisible(false);		
        this.txtadjustInterestWay_ele.setHorizontalAlignment(2);		
        this.txtadjustInterestWay_ele.setMaxLength(100);		
        this.txtadjustInterestWay_ele.setRequired(false);
        // txtadjustInterestTime_ele		
        this.txtadjustInterestTime_ele.setVisible(false);		
        this.txtadjustInterestTime_ele.setHorizontalAlignment(2);		
        this.txtadjustInterestTime_ele.setMaxLength(100);		
        this.txtadjustInterestTime_ele.setRequired(false);
        // txtbizDepartStr		
        this.txtbizDepartStr.setHorizontalAlignment(2);		
        this.txtbizDepartStr.setMaxLength(100);		
        this.txtbizDepartStr.setRequired(false);
        // txtsubBizDepartStr		
        this.txtsubBizDepartStr.setHorizontalAlignment(2);		
        this.txtsubBizDepartStr.setMaxLength(100);		
        this.txtsubBizDepartStr.setRequired(false);
        // txtrelateBizNo		
        this.txtrelateBizNo.setHorizontalAlignment(2);		
        this.txtrelateBizNo.setMaxLength(255);		
        this.txtrelateBizNo.setRequired(false);		
        this.txtrelateBizNo.setEditable(false);
        // pkreceDate		
        this.pkreceDate.setVisible(true);		
        this.pkreceDate.setRequired(false);		
        this.pkreceDate.setEnabled(false);
        // continvType		
        this.continvType.setBoundLabelText(resHelper.getString("continvType.boundLabelText"));		
        this.continvType.setBoundLabelLength(100);		
        this.continvType.setBoundLabelUnderline(true);		
        this.continvType.setVisible(true);
        // contaddress		
        this.contaddress.setBoundLabelText(resHelper.getString("contaddress.boundLabelText"));		
        this.contaddress.setBoundLabelLength(100);		
        this.contaddress.setBoundLabelUnderline(true);		
        this.contaddress.setVisible(true);
        // conttaxCoding		
        this.conttaxCoding.setBoundLabelText(resHelper.getString("conttaxCoding.boundLabelText"));		
        this.conttaxCoding.setBoundLabelLength(100);		
        this.conttaxCoding.setBoundLabelUnderline(true);		
        this.conttaxCoding.setVisible(true);
        // contopenBank		
        this.contopenBank.setBoundLabelText(resHelper.getString("contopenBank.boundLabelText"));		
        this.contopenBank.setBoundLabelLength(100);		
        this.contopenBank.setBoundLabelUnderline(true);		
        this.contopenBank.setVisible(true);
        // contcardBank		
        this.contcardBank.setBoundLabelText(resHelper.getString("contcardBank.boundLabelText"));		
        this.contcardBank.setBoundLabelLength(100);		
        this.contcardBank.setBoundLabelUnderline(true);		
        this.contcardBank.setVisible(true);
        // conttelephone		
        this.conttelephone.setBoundLabelText(resHelper.getString("conttelephone.boundLabelText"));		
        this.conttelephone.setBoundLabelLength(100);		
        this.conttelephone.setBoundLabelUnderline(true);		
        this.conttelephone.setVisible(true);
        // conttaxerTyper		
        this.conttaxerTyper.setBoundLabelText(resHelper.getString("conttaxerTyper.boundLabelText"));		
        this.conttaxerTyper.setBoundLabelLength(100);		
        this.conttaxerTyper.setBoundLabelUnderline(true);		
        this.conttaxerTyper.setVisible(true);
        // contdepart		
        this.contdepart.setBoundLabelText(resHelper.getString("contdepart.boundLabelText"));		
        this.contdepart.setBoundLabelLength(100);		
        this.contdepart.setBoundLabelUnderline(true);		
        this.contdepart.setVisible(false);
        // chkisElectronicInvoice		
        this.chkisElectronicInvoice.setText(resHelper.getString("chkisElectronicInvoice.text"));		
        this.chkisElectronicInvoice.setHorizontalAlignment(2);		
        this.chkisElectronicInvoice.setEnabled(false);
        // contdept		
        this.contdept.setBoundLabelText(resHelper.getString("contdept.boundLabelText"));		
        this.contdept.setBoundLabelLength(65);		
        this.contdept.setBoundLabelUnderline(true);		
        this.contdept.setVisible(false);
        // conttenBizType		
        this.conttenBizType.setBoundLabelText(resHelper.getString("conttenBizType.boundLabelText"));		
        this.conttenBizType.setBoundLabelLength(100);		
        this.conttenBizType.setBoundLabelUnderline(true);		
        this.conttenBizType.setVisible(false);
        // invType		
        this.invType.addItems(EnumUtils.getEnumList("com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum").toArray());		
        this.invType.setRequired(false);
        // txtaddress		
        this.txtaddress.setHorizontalAlignment(2);		
        this.txtaddress.setMaxLength(100);		
        this.txtaddress.setRequired(false);		
        this.txtaddress.setEditable(false);
        // txttaxCoding		
        this.txttaxCoding.setHorizontalAlignment(2);		
        this.txttaxCoding.setMaxLength(100);		
        this.txttaxCoding.setRequired(false);		
        this.txttaxCoding.setEditable(false);
        // txtopenBank		
        this.txtopenBank.setHorizontalAlignment(2);		
        this.txtopenBank.setMaxLength(100);		
        this.txtopenBank.setRequired(false);		
        this.txtopenBank.setEditable(false);
        // txtcardBank		
        this.txtcardBank.setHorizontalAlignment(2);		
        this.txtcardBank.setMaxLength(100);		
        this.txtcardBank.setRequired(false);		
        this.txtcardBank.setEditable(false);
        // txttelephone		
        this.txttelephone.setHorizontalAlignment(2);		
        this.txttelephone.setMaxLength(100);		
        this.txttelephone.setRequired(false);		
        this.txttelephone.setEditable(false);
        this.txttelephone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    txttelephone_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // taxerTyper		
        this.taxerTyper.addItems(EnumUtils.getEnumList("com.kingdee.eas.tm.im.TaxpayerTypeEnum").toArray());		
        this.taxerTyper.setRequired(false);
        // prmtdepart		
        this.prmtdepart.setQueryInfo("com.kingdee.eas.basedata.org.app.AdminItemQuery");		
        this.prmtdepart.setEditable(true);		
        this.prmtdepart.setDisplayFormat("$name$");		
        this.prmtdepart.setEditFormat("$number$");		
        this.prmtdepart.setCommitFormat("$number$");		
        this.prmtdepart.setRequired(false);		
        this.prmtdepart.setEnabled(false);		
        this.prmtdepart.setVisible(false);
        // prmtdept		
        this.prmtdept.setQueryInfo("com.kingdee.eas.custom.basedata.app.DepartmentQuery");		
        this.prmtdept.setDisplayFormat("$name$");		
        this.prmtdept.setEditFormat("$number$");		
        this.prmtdept.setCommitFormat("$number$");		
        this.prmtdept.setRequired(true);		
        this.prmtdept.setVisible(false);
        // prmttenBizType		
        this.prmttenBizType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");		
        this.prmttenBizType.setEditable(true);		
        this.prmttenBizType.setDisplayFormat("$name$");		
        this.prmttenBizType.setEditFormat("$number$");		
        this.prmttenBizType.setCommitFormat("$number$");		
        this.prmttenBizType.setRequired(true);		
        this.prmttenBizType.setVisible(false);
        // txtDescription		
        this.txtDescription.setMaxLength(80);		
        this.txtDescription.setEnabled(true);		
        this.txtDescription.setHorizontalAlignment(2);		
        this.txtDescription.setRequired(false);		
        this.txtDescription.setForeground(new java.awt.Color(0,0,0));
        // txtexportRate		
        this.txtexportRate.setHorizontalAlignment(2);		
        this.txtexportRate.setMaxLength(100);		
        this.txtexportRate.setRequired(false);		
        this.txtexportRate.setVisible(false);
        // prmtsupplier		
        this.prmtsupplier.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.PSupplierQuery");		
        this.prmtsupplier.setEditable(true);		
        this.prmtsupplier.setDisplayFormat("$name$");		
        this.prmtsupplier.setEditFormat("$number$");		
        this.prmtsupplier.setCommitFormat("$number$");		
        this.prmtsupplier.setRequired(false);		
        this.prmtsupplier.setVisible(false);
        // exportData
        this.exportData.setAction((IItemAction)ActionProxyFactory.getProxy(actionExportData, new Class[] { IItemAction.class }, getServiceContext()));		
        this.exportData.setText(resHelper.getString("exportData.text"));		
        this.exportData.setVisible(false);
        this.exportData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    exportData_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // newExport
        this.newExport.setAction((IItemAction)ActionProxyFactory.getProxy(actionNewExport, new Class[] { IItemAction.class }, getServiceContext()));		
        this.newExport.setText(resHelper.getString("newExport.text"));		
        this.newExport.setVisible(false);
        this.newExport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    newExport_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // newImport
        this.newImport.setAction((IItemAction)ActionProxyFactory.getProxy(actionNewImport, new Class[] { IItemAction.class }, getServiceContext()));		
        this.newImport.setText(resHelper.getString("newImport.text"));		
        this.newImport.setVisible(false);
        this.newImport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    newImport_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // btnBillEdit
        this.btnBillEdit.setAction((IItemAction)ActionProxyFactory.getProxy(actionBillEdit, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnBillEdit.setText(resHelper.getString("btnBillEdit.text"));
        // kDCalculateIncome
        this.kDCalculateIncome.setAction((IItemAction)ActionProxyFactory.getProxy(actionIncDisCal, new Class[] { IItemAction.class }, getServiceContext()));		
        this.kDCalculateIncome.setText(resHelper.getString("kDCalculateIncome.text"));		
        this.kDCalculateIncome.setEnabled(false);
        this.kDCalculateIncome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDCalculateIncome_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // btnRentChange
        this.btnRentChange.setAction((IItemAction)ActionProxyFactory.getProxy(actionRentChange, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnRentChange.setText(resHelper.getString("btnRentChange.text"));
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtNumber,prmttenant,prmtcompany,txtdepartStr,prmtbizTypeDisplay,txtrelateBizNo,interestState,pkstartDate,pkendDate,txtadjustInterestWay,txtadjustInterestTime,txteuipment,txtdeposit,txtinitialPayment,txthirePurchase,txtnetfinancing,txtotherOut,txtconsult,txtrebate,txtpremiumIn,txtpremiumOut,txtotherAmount,txtcharge,txtIRR,txtXIRR,txtinterestRate,txtname,txtadjustInterestTime_ele,txtprojectNum,prmtdepartment,prmtsubDepartment,txteleasingId,txtsourceSys,prmttenBizType,chkisNotShare,txtsysSource,txtIRR_ele,txtadjustInterestWay_ele,chkeasClose,txtexportRate,prmtsupplier,txtXIRR_ele,txtinterestRate_ele,prmtdepart,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txttotalRent,txttotalInterest,txttotalInterestNoTax,txtpackage,pkpackageDate,pkpublishDate,pkexportDate,status,chkisImport,txtInvestment,txtversion,chkisLast,chkisCheck,pkimportDate,txtsuppliers,chkisElectronicInvoice,pkchangeDate,kDDateLastUpdateTime,prmtLastUpdateUser,invType,taxerTyper,txttaxCoding,txttelephone,txtcardBank,txtopenBank,txtaddress,txtprojectName,txtprojectNumber,txtbizDepartStr,txtsubBizDepartStr,prmtdept,prmtproject,txtpayType,txtalsoRentInt,txtindustryG1,txtindustryG2,txtindustryG3,kdtOtherEntrys,kdtRevEntry,kdtRentEntry,kdtRevCalEntry,kdtCashEntry,txttenantStr,pkreceDate,txtprovince,txtrefFeeType}));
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
        this.setBounds(new Rectangle(0, 0, 1265, 629));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1265, 629));
        contCreator.setBounds(new Rectangle(351, 583, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(351, 583, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contCreateTime.setBounds(new Rectangle(729, 582, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(729, 582, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateUser.setBounds(new Rectangle(351, 605, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(351, 605, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateTime.setBounds(new Rectangle(729, 605, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(729, 605, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contAuditor.setBounds(new Rectangle(13, 601, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(13, 601, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        panelEntrys.setBounds(new Rectangle(16, 260, 1235, 366));
        this.add(panelEntrys, new KDLayout.Constraints(16, 260, 1235, 366, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        tabPanelMain.setBounds(new Rectangle(16, 8, 1234, 246));
        this.add(tabPanelMain, new KDLayout.Constraints(16, 8, 1234, 246, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        contDescription.setBounds(new Rectangle(597, 13, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(597, 13, 270, 19, 0));
        contexportRate.setBounds(new Rectangle(906, 10, 270, 19));
        this.add(contexportRate, new KDLayout.Constraints(906, 10, 270, 19, 0));
        contsupplier.setBounds(new Rectangle(276, 5, 270, 19));
        this.add(contsupplier, new KDLayout.Constraints(276, 5, 270, 19, 0));
        //contCreator
        contCreator.setBoundEditor(prmtCreator);
        //contCreateTime
        contCreateTime.setBoundEditor(kDDateCreateTime);
        //contLastUpdateUser
        contLastUpdateUser.setBoundEditor(prmtLastUpdateUser);
        //contLastUpdateTime
        contLastUpdateTime.setBoundEditor(kDDateLastUpdateTime);
        //contAuditor
        contAuditor.setBoundEditor(prmtAuditor);
        //panelEntrys
        panelEntrys.add(rentTab, resHelper.getString("rentTab.constraints"));
        panelEntrys.add(revTab, resHelper.getString("revTab.constraints"));
        panelEntrys.add(revCalTab, resHelper.getString("revCalTab.constraints"));
        panelEntrys.add(cashTab, resHelper.getString("cashTab.constraints"));
        panelEntrys.add(RentChangeTab, resHelper.getString("RentChangeTab.constraints"));
        //rentTab
        rentTab.setLayout(new KDLayout());
        rentTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1234, 333));        kdtRentEntry.setBounds(new Rectangle(6, 6, 1218, 326));
        kdtRentEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtRentEntry,new com.kingdee.eas.custom.businessbills.TenantContractEntryInfo(),null,false);
        rentTab.add(kdtRentEntry_detailPanel, new KDLayout.Constraints(6, 6, 1218, 326, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        //revTab
        revTab.setLayout(new KDLayout());
        revTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1234, 333));        kdtRevEntry.setBounds(new Rectangle(5, 19, 1217, 314));
        kdtRevEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtRevEntry,new com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo(),null,false);
        revTab.add(kdtRevEntry_detailPanel, new KDLayout.Constraints(5, 19, 1217, 314, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtRevEntry_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("payWay","1");
vo.put("beginEnd","0");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        aboutEBank.setBounds(new Rectangle(1130, 2, 86, 19));
        revTab.add(aboutEBank, new KDLayout.Constraints(1130, 2, 86, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //revCalTab
        revCalTab.setLayout(new KDLayout());
        revCalTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1234, 333));        kdtRevCalEntry.setBounds(new Rectangle(6, 7, 1216, 327));
        kdtRevCalEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtRevCalEntry,new com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo(),null,false);
        revCalTab.add(kdtRevCalEntry_detailPanel, new KDLayout.Constraints(6, 7, 1216, 327, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        //cashTab
        cashTab.setLayout(new KDLayout());
        cashTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1234, 333));        kdtCashEntry.setBounds(new Rectangle(6, 7, 1216, 325));
        kdtCashEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtCashEntry,new com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo(),null,false);
        cashTab.add(kdtCashEntry_detailPanel, new KDLayout.Constraints(6, 7, 1216, 325, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtCashEntry_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("fundType","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        //RentChangeTab
        RentChangeTab.setLayout(new KDLayout());
        RentChangeTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1234, 333));        kdtOtherEntrys.setBounds(new Rectangle(6, 7, 1216, 327));
        kdtOtherEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtOtherEntrys,new com.kingdee.eas.custom.businessbills.TenantContractOtherEntryInfo(),null,false);
        RentChangeTab.add(kdtOtherEntrys_detailPanel, new KDLayout.Constraints(6, 7, 1216, 327, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtOtherEntrys_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("changeType","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        //tabPanelMain
        tabPanelMain.add(panelBase, resHelper.getString("panelBase.constraints"));
        tabPanelMain.add(panelSub, resHelper.getString("panelSub.constraints"));
        tabPanelMain.add(invDateils, resHelper.getString("invDateils.constraints"));
        //panelBase
        panelBase.setLayout(new KDLayout());
        panelBase.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1233, 213));        contcompany.setBounds(new Rectangle(774, 5, 203, 19));
        panelBase.add(contcompany, new KDLayout.Constraints(774, 5, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contNumber.setBounds(new Rectangle(23, 5, 227, 19));
        panelBase.add(contNumber, new KDLayout.Constraints(23, 5, 227, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(1010, 77, 203, 19));
        panelBase.add(contBizDate, new KDLayout.Constraints(1010, 77, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contotherAmount.setBounds(new Rectangle(1010, 125, 203, 19));
        panelBase.add(contotherAmount, new KDLayout.Constraints(1010, 125, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttotalRent.setBounds(new Rectangle(282, 77, 225, 19));
        panelBase.add(conttotalRent, new KDLayout.Constraints(282, 77, 225, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalInterest.setBounds(new Rectangle(539, 77, 203, 19));
        panelBase.add(conttotalInterest, new KDLayout.Constraints(539, 77, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalInterestNoTax.setBounds(new Rectangle(774, 77, 203, 19));
        panelBase.add(conttotalInterestNoTax, new KDLayout.Constraints(774, 77, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttenant.setBounds(new Rectangle(277, 199, 225, 19));
        panelBase.add(conttenant, new KDLayout.Constraints(277, 199, 225, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contnetfinancing.setBounds(new Rectangle(774, 101, 203, 19));
        panelBase.add(contnetfinancing, new KDLayout.Constraints(774, 101, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrebate.setBounds(new Rectangle(282, 125, 225, 19));
        panelBase.add(contrebate, new KDLayout.Constraints(282, 125, 225, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcharge.setBounds(new Rectangle(23, 149, 227, 19));
        panelBase.add(contcharge, new KDLayout.Constraints(23, 149, 227, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contconsult.setBounds(new Rectangle(23, 125, 227, 19));
        panelBase.add(contconsult, new KDLayout.Constraints(23, 125, 227, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conthirePurchase.setBounds(new Rectangle(539, 101, 203, 19));
        panelBase.add(conthirePurchase, new KDLayout.Constraints(539, 101, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continitialPayment.setBounds(new Rectangle(282, 101, 225, 19));
        panelBase.add(continitialPayment, new KDLayout.Constraints(282, 101, 225, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdeposit.setBounds(new Rectangle(23, 101, 227, 19));
        panelBase.add(contdeposit, new KDLayout.Constraints(23, 101, 227, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conteuipment.setBounds(new Rectangle(23, 77, 227, 19));
        panelBase.add(conteuipment, new KDLayout.Constraints(23, 77, 227, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contendDate.setBounds(new Rectangle(282, 53, 225, 19));
        panelBase.add(contendDate, new KDLayout.Constraints(282, 53, 225, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDate.setBounds(new Rectangle(23, 53, 227, 19));
        panelBase.add(contstartDate, new KDLayout.Constraints(23, 53, 227, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contexportDate.setBounds(new Rectangle(774, 175, 203, 19));
        panelBase.add(contexportDate, new KDLayout.Constraints(774, 175, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpublishDate.setBounds(new Rectangle(539, 175, 203, 19));
        panelBase.add(contpublishDate, new KDLayout.Constraints(539, 175, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpackageDate.setBounds(new Rectangle(282, 175, 225, 19));
        panelBase.add(contpackageDate, new KDLayout.Constraints(282, 175, 225, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpackage.setBounds(new Rectangle(23, 175, 227, 19));
        panelBase.add(contpackage, new KDLayout.Constraints(23, 175, 227, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continterestState.setBounds(new Rectangle(774, 29, 203, 19));
        panelBase.add(continterestState, new KDLayout.Constraints(774, 29, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conteleasingId.setBounds(new Rectangle(536, 201, 203, 19));
        panelBase.add(conteleasingId, new KDLayout.Constraints(536, 201, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contpremiumIn.setBounds(new Rectangle(539, 125, 203, 19));
        panelBase.add(contpremiumIn, new KDLayout.Constraints(539, 125, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpremiumOut.setBounds(new Rectangle(774, 125, 203, 19));
        panelBase.add(contpremiumOut, new KDLayout.Constraints(774, 125, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustInterestWay.setBounds(new Rectangle(539, 53, 203, 19));
        panelBase.add(contadjustInterestWay, new KDLayout.Constraints(539, 53, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustInterestTime.setBounds(new Rectangle(774, 53, 203, 19));
        panelBase.add(contadjustInterestTime, new KDLayout.Constraints(774, 53, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contIRR.setBounds(new Rectangle(282, 149, 225, 19));
        panelBase.add(contIRR, new KDLayout.Constraints(282, 149, 225, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contXIRR.setBounds(new Rectangle(539, 149, 203, 19));
        panelBase.add(contXIRR, new KDLayout.Constraints(539, 149, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continterestRate.setBounds(new Rectangle(774, 149, 203, 19));
        panelBase.add(continterestRate, new KDLayout.Constraints(774, 149, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherOut.setBounds(new Rectangle(1010, 101, 203, 19));
        panelBase.add(contotherOut, new KDLayout.Constraints(1010, 101, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contimportDate.setBounds(new Rectangle(1010, 175, 203, 19));
        panelBase.add(contimportDate, new KDLayout.Constraints(1010, 175, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        chkisNotShare.setBounds(new Rectangle(774, 200, 74, 19));
        panelBase.add(chkisNotShare, new KDLayout.Constraints(774, 200, 74, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsysSource.setBounds(new Rectangle(1011, 197, 203, 19));
        panelBase.add(contsysSource, new KDLayout.Constraints(1011, 197, 203, 19, 0));
        contstatus.setBounds(new Rectangle(282, 29, 225, 19));
        panelBase.add(contstatus, new KDLayout.Constraints(282, 29, 225, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsuppliers.setBounds(new Rectangle(539, 5, 203, 19));
        panelBase.add(contsuppliers, new KDLayout.Constraints(539, 5, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepartStr.setBounds(new Rectangle(1010, 5, 203, 19));
        panelBase.add(contdepartStr, new KDLayout.Constraints(1010, 5, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contbizTypeDisplay.setBounds(new Rectangle(23, 29, 227, 19));
        panelBase.add(contbizTypeDisplay, new KDLayout.Constraints(23, 29, 227, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contchangeDate.setBounds(new Rectangle(1010, 149, 203, 19));
        panelBase.add(contchangeDate, new KDLayout.Constraints(1010, 149, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contproject.setBounds(new Rectangle(539, 29, 203, 19));
        panelBase.add(contproject, new KDLayout.Constraints(539, 29, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttenantStr.setBounds(new Rectangle(282, 5, 225, 19));
        panelBase.add(conttenantStr, new KDLayout.Constraints(282, 5, 225, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contprovince.setBounds(new Rectangle(1010, 29, 203, 19));
        panelBase.add(contprovince, new KDLayout.Constraints(1010, 29, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contrefFeeType.setBounds(new Rectangle(1009, 53, 204, 19));
        panelBase.add(contrefFeeType, new KDLayout.Constraints(1009, 53, 204, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contNumber
        contNumber.setBoundEditor(txtNumber);
        //contBizDate
        contBizDate.setBoundEditor(pkBizDate);
        //contotherAmount
        contotherAmount.setBoundEditor(txtotherAmount);
        //conttotalRent
        conttotalRent.setBoundEditor(txttotalRent);
        //conttotalInterest
        conttotalInterest.setBoundEditor(txttotalInterest);
        //conttotalInterestNoTax
        conttotalInterestNoTax.setBoundEditor(txttotalInterestNoTax);
        //conttenant
        conttenant.setBoundEditor(prmttenant);
        //contnetfinancing
        contnetfinancing.setBoundEditor(txtnetfinancing);
        //contrebate
        contrebate.setBoundEditor(txtrebate);
        //contcharge
        contcharge.setBoundEditor(txtcharge);
        //contconsult
        contconsult.setBoundEditor(txtconsult);
        //conthirePurchase
        conthirePurchase.setBoundEditor(txthirePurchase);
        //continitialPayment
        continitialPayment.setBoundEditor(txtinitialPayment);
        //contdeposit
        contdeposit.setBoundEditor(txtdeposit);
        //conteuipment
        conteuipment.setBoundEditor(txteuipment);
        //contendDate
        contendDate.setBoundEditor(pkendDate);
        //contstartDate
        contstartDate.setBoundEditor(pkstartDate);
        //contexportDate
        contexportDate.setBoundEditor(pkexportDate);
        //contpublishDate
        contpublishDate.setBoundEditor(pkpublishDate);
        //contpackageDate
        contpackageDate.setBoundEditor(pkpackageDate);
        //contpackage
        contpackage.setBoundEditor(txtpackage);
        //continterestState
        continterestState.setBoundEditor(interestState);
        //conteleasingId
        conteleasingId.setBoundEditor(txteleasingId);
        //contpremiumIn
        contpremiumIn.setBoundEditor(txtpremiumIn);
        //contpremiumOut
        contpremiumOut.setBoundEditor(txtpremiumOut);
        //contadjustInterestWay
        contadjustInterestWay.setBoundEditor(txtadjustInterestWay);
        //contadjustInterestTime
        contadjustInterestTime.setBoundEditor(txtadjustInterestTime);
        //contIRR
        contIRR.setBoundEditor(txtIRR);
        //contXIRR
        contXIRR.setBoundEditor(txtXIRR);
        //continterestRate
        continterestRate.setBoundEditor(txtinterestRate);
        //contotherOut
        contotherOut.setBoundEditor(txtotherOut);
        //contimportDate
        contimportDate.setBoundEditor(pkimportDate);
        //contsysSource
        contsysSource.setBoundEditor(txtsysSource);
        //contstatus
        contstatus.setBoundEditor(status);
        //contsuppliers
        contsuppliers.setBoundEditor(txtsuppliers);
        //contdepartStr
        contdepartStr.setBoundEditor(txtdepartStr);
        //contbizTypeDisplay
        contbizTypeDisplay.setBoundEditor(prmtbizTypeDisplay);
        //contchangeDate
        contchangeDate.setBoundEditor(pkchangeDate);
        //contproject
        contproject.setBoundEditor(prmtproject);
        //conttenantStr
        conttenantStr.setBoundEditor(txttenantStr);
        //contprovince
        contprovince.setBoundEditor(txtprovince);
        //contrefFeeType
        contrefFeeType.setBoundEditor(txtrefFeeType);
        //panelSub
        panelSub.setLayout(new KDLayout());
        panelSub.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1233, 213));        contname.setBounds(new Rectangle(30, 166, 270, 19));
        panelSub.add(contname, new KDLayout.Constraints(30, 166, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contprojectNum.setBounds(new Rectangle(719, 140, 270, 19));
        panelSub.add(contprojectNum, new KDLayout.Constraints(719, 140, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisImport.setBounds(new Rectangle(632, 8, 270, 19));
        panelSub.add(chkisImport, new KDLayout.Constraints(632, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepartment.setBounds(new Rectangle(939, 35, 270, 19));
        panelSub.add(contdepartment, new KDLayout.Constraints(939, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contsubDepartment.setBounds(new Rectangle(939, 62, 270, 19));
        panelSub.add(contsubDepartment, new KDLayout.Constraints(939, 62, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contInvestment.setBounds(new Rectangle(632, 62, 270, 19));
        panelSub.add(contInvestment, new KDLayout.Constraints(632, 62, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contindustryG1.setBounds(new Rectangle(24, 89, 270, 19));
        panelSub.add(contindustryG1, new KDLayout.Constraints(24, 89, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contindustryG2.setBounds(new Rectangle(328, 89, 270, 19));
        panelSub.add(contindustryG2, new KDLayout.Constraints(328, 89, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contindustryG3.setBounds(new Rectangle(632, 89, 270, 19));
        panelSub.add(contindustryG3, new KDLayout.Constraints(632, 89, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisLast.setBounds(new Rectangle(24, 116, 270, 19));
        panelSub.add(chkisLast, new KDLayout.Constraints(24, 116, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisCheck.setBounds(new Rectangle(632, 116, 270, 19));
        panelSub.add(chkisCheck, new KDLayout.Constraints(632, 116, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpayType.setBounds(new Rectangle(24, 62, 270, 19));
        panelSub.add(contpayType, new KDLayout.Constraints(24, 62, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contversion.setBounds(new Rectangle(328, 116, 270, 19));
        panelSub.add(contversion, new KDLayout.Constraints(328, 116, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsourceSys.setBounds(new Rectangle(627, 207, 270, 19));
        panelSub.add(contsourceSys, new KDLayout.Constraints(627, 207, 270, 19, 0));
        contalsoRentInt.setBounds(new Rectangle(328, 62, 270, 19));
        panelSub.add(contalsoRentInt, new KDLayout.Constraints(328, 62, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contprojectName.setBounds(new Rectangle(24, 8, 270, 19));
        panelSub.add(contprojectName, new KDLayout.Constraints(24, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contprojectNumber.setBounds(new Rectangle(328, 8, 270, 19));
        panelSub.add(contprojectNumber, new KDLayout.Constraints(328, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contIRR_ele.setBounds(new Rectangle(28, 250, 270, 19));
        panelSub.add(contIRR_ele, new KDLayout.Constraints(28, 250, 270, 19, 0));
        contXIRR_ele.setBounds(new Rectangle(331, 249, 270, 19));
        panelSub.add(contXIRR_ele, new KDLayout.Constraints(331, 249, 270, 19, 0));
        continterestRate_ele.setBounds(new Rectangle(638, 247, 270, 19));
        panelSub.add(continterestRate_ele, new KDLayout.Constraints(638, 247, 270, 19, 0));
        contadjustInterestWay_ele.setBounds(new Rectangle(28, 207, 270, 19));
        panelSub.add(contadjustInterestWay_ele, new KDLayout.Constraints(28, 207, 270, 19, 0));
        contadjustInterestTime_ele.setBounds(new Rectangle(331, 207, 270, 19));
        panelSub.add(contadjustInterestTime_ele, new KDLayout.Constraints(331, 207, 270, 19, 0));
        chkeasClose.setBounds(new Rectangle(679, 169, 270, 19));
        panelSub.add(chkeasClose, new KDLayout.Constraints(679, 169, 270, 19, 0));
        contbizDepartStr.setBounds(new Rectangle(24, 35, 270, 19));
        panelSub.add(contbizDepartStr, new KDLayout.Constraints(24, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsubBizDepartStr.setBounds(new Rectangle(328, 35, 270, 19));
        panelSub.add(contsubBizDepartStr, new KDLayout.Constraints(328, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrelateBizNo.setBounds(new Rectangle(629, 37, 203, 19));
        panelSub.add(contrelateBizNo, new KDLayout.Constraints(629, 37, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contreceDate.setBounds(new Rectangle(939, 89, 270, 19));
        panelSub.add(contreceDate, new KDLayout.Constraints(939, 89, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //contname
        contname.setBoundEditor(txtname);
        //contprojectNum
        contprojectNum.setBoundEditor(txtprojectNum);
        //contdepartment
        contdepartment.setBoundEditor(prmtdepartment);
        //contsubDepartment
        contsubDepartment.setBoundEditor(prmtsubDepartment);
        //contInvestment
        contInvestment.setBoundEditor(txtInvestment);
        //contindustryG1
        contindustryG1.setBoundEditor(txtindustryG1);
        //contindustryG2
        contindustryG2.setBoundEditor(txtindustryG2);
        //contindustryG3
        contindustryG3.setBoundEditor(txtindustryG3);
        //contpayType
        contpayType.setBoundEditor(txtpayType);
        //contversion
        contversion.setBoundEditor(txtversion);
        //contsourceSys
        contsourceSys.setBoundEditor(txtsourceSys);
        //contalsoRentInt
        contalsoRentInt.setBoundEditor(txtalsoRentInt);
        //contprojectName
        contprojectName.setBoundEditor(txtprojectName);
        //contprojectNumber
        contprojectNumber.setBoundEditor(txtprojectNumber);
        //contIRR_ele
        contIRR_ele.setBoundEditor(txtIRR_ele);
        //contXIRR_ele
        contXIRR_ele.setBoundEditor(txtXIRR_ele);
        //continterestRate_ele
        continterestRate_ele.setBoundEditor(txtinterestRate_ele);
        //contadjustInterestWay_ele
        contadjustInterestWay_ele.setBoundEditor(txtadjustInterestWay_ele);
        //contadjustInterestTime_ele
        contadjustInterestTime_ele.setBoundEditor(txtadjustInterestTime_ele);
        //contbizDepartStr
        contbizDepartStr.setBoundEditor(txtbizDepartStr);
        //contsubBizDepartStr
        contsubBizDepartStr.setBoundEditor(txtsubBizDepartStr);
        //contrelateBizNo
        contrelateBizNo.setBoundEditor(txtrelateBizNo);
        //contreceDate
        contreceDate.setBoundEditor(pkreceDate);
        //invDateils
        invDateils.setLayout(new KDLayout());
        invDateils.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1233, 213));        continvType.setBounds(new Rectangle(18, 18, 270, 19));
        invDateils.add(continvType, new KDLayout.Constraints(18, 18, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contaddress.setBounds(new Rectangle(645, 90, 270, 19));
        invDateils.add(contaddress, new KDLayout.Constraints(645, 90, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttaxCoding.setBounds(new Rectangle(331, 54, 270, 19));
        invDateils.add(conttaxCoding, new KDLayout.Constraints(331, 54, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contopenBank.setBounds(new Rectangle(331, 90, 270, 19));
        invDateils.add(contopenBank, new KDLayout.Constraints(331, 90, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcardBank.setBounds(new Rectangle(18, 90, 270, 19));
        invDateils.add(contcardBank, new KDLayout.Constraints(18, 90, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttelephone.setBounds(new Rectangle(645, 54, 270, 19));
        invDateils.add(conttelephone, new KDLayout.Constraints(645, 54, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttaxerTyper.setBounds(new Rectangle(18, 54, 270, 19));
        invDateils.add(conttaxerTyper, new KDLayout.Constraints(18, 54, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepart.setBounds(new Rectangle(645, 18, 270, 19));
        invDateils.add(contdepart, new KDLayout.Constraints(645, 18, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisElectronicInvoice.setBounds(new Rectangle(331, 18, 270, 19));
        invDateils.add(chkisElectronicInvoice, new KDLayout.Constraints(331, 18, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdept.setBounds(new Rectangle(952, 18, 203, 19));
        invDateils.add(contdept, new KDLayout.Constraints(952, 18, 203, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttenBizType.setBounds(new Rectangle(943, 54, 227, 19));
        invDateils.add(conttenBizType, new KDLayout.Constraints(943, 54, 227, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //continvType
        continvType.setBoundEditor(invType);
        //contaddress
        contaddress.setBoundEditor(txtaddress);
        //conttaxCoding
        conttaxCoding.setBoundEditor(txttaxCoding);
        //contopenBank
        contopenBank.setBoundEditor(txtopenBank);
        //contcardBank
        contcardBank.setBoundEditor(txtcardBank);
        //conttelephone
        conttelephone.setBoundEditor(txttelephone);
        //conttaxerTyper
        conttaxerTyper.setBoundEditor(taxerTyper);
        //contdepart
        contdepart.setBoundEditor(prmtdepart);
        //contdept
        contdept.setBoundEditor(prmtdept);
        //conttenBizType
        conttenBizType.setBoundEditor(prmttenBizType);
        //contDescription
        contDescription.setBoundEditor(txtDescription);
        //contexportRate
        contexportRate.setBoundEditor(txtexportRate);
        //contsupplier
        contsupplier.setBoundEditor(prmtsupplier);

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
        this.toolBar.add(exportData);
        this.toolBar.add(newExport);
        this.toolBar.add(newImport);
        this.toolBar.add(btnBillEdit);
        this.toolBar.add(kDCalculateIncome);
        this.toolBar.add(btnRentChange);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtRentEntry, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.businessbills.TenantContractEntryInfo.class, this.kdtRentEntry, "userObject");
		dataBinder.registerBinding("entrys.appDate", java.util.Date.class, this.kdtRentEntry, "appDate.text");
		dataBinder.registerBinding("entrys.appRent", java.math.BigDecimal.class, this.kdtRentEntry, "appRent.text");
		dataBinder.registerBinding("entrys.appPrincipal", java.math.BigDecimal.class, this.kdtRentEntry, "appPrincipal.text");
		dataBinder.registerBinding("entrys.appInterest", java.math.BigDecimal.class, this.kdtRentEntry, "appInterest.text");
		dataBinder.registerBinding("entrys.noTaxInterest", java.math.BigDecimal.class, this.kdtRentEntry, "noTaxInterest.text");
		dataBinder.registerBinding("entrys.revDate", java.util.Date.class, this.kdtRentEntry, "revDate.text");
		dataBinder.registerBinding("entrys.revRent", java.math.BigDecimal.class, this.kdtRentEntry, "revRent.text");
		dataBinder.registerBinding("entrys.revPrincipal", java.math.BigDecimal.class, this.kdtRentEntry, "revPrincipal.text");
		dataBinder.registerBinding("entrys.revInterest", java.math.BigDecimal.class, this.kdtRentEntry, "revInterest.text");
		dataBinder.registerBinding("entrys.revBalance", java.math.BigDecimal.class, this.kdtRentEntry, "revBalance.text");
		dataBinder.registerBinding("entrys.revPunish", java.math.BigDecimal.class, this.kdtRentEntry, "revPunish.text");
		dataBinder.registerBinding("entrys.issue", String.class, this.kdtRentEntry, "issue.text");
		dataBinder.registerBinding("entrys.eleasingId", String.class, this.kdtRentEntry, "eleasingId.text");
		dataBinder.registerBinding("entrys.taxInfo", String.class, this.kdtRentEntry, "taxInfo.text");
		dataBinder.registerBinding("entrys.notRent", java.math.BigDecimal.class, this.kdtRentEntry, "notRent.text");
		dataBinder.registerBinding("entrys.amountAdj", java.math.BigDecimal.class, this.kdtRentEntry, "amountAdj.text");
		dataBinder.registerBinding("entrys.ratioAdj", java.math.BigDecimal.class, this.kdtRentEntry, "ratioAdj.text");
		dataBinder.registerBinding("entrys.taxRate", java.lang.Object.class, this.kdtRentEntry, "taxRate.text");
		dataBinder.registerBinding("entrys.eBankNumber", String.class, this.kdtRentEntry, "eBankNumber.text");
		dataBinder.registerBinding("entrys.taxRateStr", java.math.BigDecimal.class, this.kdtRentEntry, "taxRateStr.text");
		dataBinder.registerBinding("AssEntrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtRevEntry, "id.text");
		dataBinder.registerBinding("AssEntrys", com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo.class, this.kdtRevEntry, "userObject");
		dataBinder.registerBinding("AssEntrys.payWay", com.kingdee.util.enums.Enum.class, this.kdtRevEntry, "payWay.text");
		dataBinder.registerBinding("AssEntrys.revObject", java.lang.Object.class, this.kdtRevEntry, "revObject.text");
		dataBinder.registerBinding("AssEntrys.planDate", java.util.Date.class, this.kdtRevEntry, "planDate.text");
		dataBinder.registerBinding("AssEntrys.taxAmount", java.math.BigDecimal.class, this.kdtRevEntry, "taxAmount.text");
		dataBinder.registerBinding("AssEntrys.actualDate", java.util.Date.class, this.kdtRevEntry, "actualDate.text");
		dataBinder.registerBinding("AssEntrys.actualAmount", java.math.BigDecimal.class, this.kdtRevEntry, "actualAmount.text");
		dataBinder.registerBinding("AssEntrys.revAccount", String.class, this.kdtRevEntry, "revAccount.text");
		dataBinder.registerBinding("AssEntrys.eleasingId", String.class, this.kdtRevEntry, "eleasingId.text");
		dataBinder.registerBinding("AssEntrys.cancelAmount", java.math.BigDecimal.class, this.kdtRevEntry, "cancelAmount.text");
		dataBinder.registerBinding("AssEntrys.notCancelAmount", java.math.BigDecimal.class, this.kdtRevEntry, "notCancelAmount.text");
		dataBinder.registerBinding("AssEntrys.ebankNumber", String.class, this.kdtRevEntry, "ebankNumber.text");
		dataBinder.registerBinding("AssEntrys.bankDate", java.util.Date.class, this.kdtRevEntry, "bankDate.text");
		dataBinder.registerBinding("AssEntrys.taxInfo", String.class, this.kdtRevEntry, "taxInfo.text");
		dataBinder.registerBinding("AssEntrys.costType", java.lang.Object.class, this.kdtRevEntry, "costType.text");
		dataBinder.registerBinding("AssEntrys.taxRate", java.lang.Object.class, this.kdtRevEntry, "taxRate.text");
		dataBinder.registerBinding("AssEntrys.superId", String.class, this.kdtRevEntry, "superId.text");
		dataBinder.registerBinding("AssEntrys.taxRateStr", java.math.BigDecimal.class, this.kdtRevEntry, "taxRateStr.text");
		dataBinder.registerBinding("AssEntrys.beginEnd", com.kingdee.util.enums.Enum.class, this.kdtRevEntry, "beginEnd.text");
		dataBinder.registerBinding("RevCalEntry.seq", int.class, this.kdtRevCalEntry, "seq.text");
		dataBinder.registerBinding("RevCalEntry", com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo.class, this.kdtRevCalEntry, "userObject");
		dataBinder.registerBinding("RevCalEntry.month", String.class, this.kdtRevCalEntry, "month.text");
		dataBinder.registerBinding("RevCalEntry.interest", java.math.BigDecimal.class, this.kdtRevCalEntry, "interest.text");
		dataBinder.registerBinding("RevCalEntry.noConsultInterest", java.math.BigDecimal.class, this.kdtRevCalEntry, "noConsultInterest.text");
		dataBinder.registerBinding("RevCalEntry.serviceInterest", java.math.BigDecimal.class, this.kdtRevCalEntry, "serviceInterest.text");
		dataBinder.registerBinding("RevCalEntry.noTaxInterest", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxInterest.text");
		dataBinder.registerBinding("RevCalEntry.interestTax", java.math.BigDecimal.class, this.kdtRevCalEntry, "interestTax.text");
		dataBinder.registerBinding("RevCalEntry.noConsultNoTaxInterst", java.math.BigDecimal.class, this.kdtRevCalEntry, "noConsultNoTaxInterst.text");
		dataBinder.registerBinding("RevCalEntry.noConsultInterestTax", java.math.BigDecimal.class, this.kdtRevCalEntry, "noConsultInterestTax.text");
		dataBinder.registerBinding("RevCalEntry.serviceNoTaxInterest", java.math.BigDecimal.class, this.kdtRevCalEntry, "serviceNoTaxInterest.text");
		dataBinder.registerBinding("RevCalEntry.serviceInterestTax", java.math.BigDecimal.class, this.kdtRevCalEntry, "serviceInterestTax.text");
		dataBinder.registerBinding("RevCalEntry.period", String.class, this.kdtRevCalEntry, "period.text");
		dataBinder.registerBinding("RevCalEntry.noTaxHandFee", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxHandFee.text");
		dataBinder.registerBinding("RevCalEntry.noTaxConsultFee", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxConsultFee.text");
		dataBinder.registerBinding("RevCalEntry.noTaxAccrualBud", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxAccrualBud.text");
		dataBinder.registerBinding("RevCalEntry.rebateAmount", java.math.BigDecimal.class, this.kdtRevCalEntry, "rebateAmount.text");
		dataBinder.registerBinding("RevCalEntry.taxRate", java.lang.Object.class, this.kdtRevCalEntry, "taxRate.text");
		dataBinder.registerBinding("RevCalEntry.noTaxConsultFeeBud", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxConsultFeeBud.text");
		dataBinder.registerBinding("RevCalEntry.noTaxHandFeeBud", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxHandFeeBud.text");
		dataBinder.registerBinding("CashEntry.seq", int.class, this.kdtCashEntry, "seq.text");
		dataBinder.registerBinding("CashEntry", com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo.class, this.kdtCashEntry, "userObject");
		dataBinder.registerBinding("CashEntry.planDate", java.util.Date.class, this.kdtCashEntry, "planDate.text");
		dataBinder.registerBinding("CashEntry.inCash", java.math.BigDecimal.class, this.kdtCashEntry, "inCash.text");
		dataBinder.registerBinding("CashEntry.inCashDetail", String.class, this.kdtCashEntry, "inCashDetail.text");
		dataBinder.registerBinding("CashEntry.outCash", java.math.BigDecimal.class, this.kdtCashEntry, "outCash.text");
		dataBinder.registerBinding("CashEntry.outCashDetail", String.class, this.kdtCashEntry, "outCashDetail.text");
		dataBinder.registerBinding("CashEntry.cash", java.math.BigDecimal.class, this.kdtCashEntry, "cash.text");
		dataBinder.registerBinding("CashEntry.fundType", com.kingdee.util.enums.Enum.class, this.kdtCashEntry, "fundType.text");
		dataBinder.registerBinding("CashEntry.issue", String.class, this.kdtCashEntry, "issue.text");
		dataBinder.registerBinding("CashEntry.amount", java.math.BigDecimal.class, this.kdtCashEntry, "amount.text");
		dataBinder.registerBinding("CashEntry.costType", java.lang.Object.class, this.kdtCashEntry, "costType.text");
		dataBinder.registerBinding("CashEntry.planid", String.class, this.kdtCashEntry, "planid.text");
		dataBinder.registerBinding("OtherEntrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtOtherEntrys, "id.text");
		dataBinder.registerBinding("OtherEntrys", com.kingdee.eas.custom.businessbills.TenantContractOtherEntryInfo.class, this.kdtOtherEntrys, "userObject");
		dataBinder.registerBinding("OtherEntrys.rentDateAfter", java.util.Date.class, this.kdtOtherEntrys, "rentDateAfter.text");
		dataBinder.registerBinding("OtherEntrys.rentAfter", java.math.BigDecimal.class, this.kdtOtherEntrys, "rentAfter.text");
		dataBinder.registerBinding("OtherEntrys.interestAfter", java.math.BigDecimal.class, this.kdtOtherEntrys, "interestAfter.text");
		dataBinder.registerBinding("OtherEntrys.principalAfter", java.math.BigDecimal.class, this.kdtOtherEntrys, "principalAfter.text");
		dataBinder.registerBinding("OtherEntrys.rentDateBefore", java.util.Date.class, this.kdtOtherEntrys, "rentDateBefore.text");
		dataBinder.registerBinding("OtherEntrys.rentBefore", java.math.BigDecimal.class, this.kdtOtherEntrys, "rentBefore.text");
		dataBinder.registerBinding("OtherEntrys.principalBefore", java.math.BigDecimal.class, this.kdtOtherEntrys, "principalBefore.text");
		dataBinder.registerBinding("OtherEntrys.interestBefore", java.math.BigDecimal.class, this.kdtOtherEntrys, "interestBefore.text");
		dataBinder.registerBinding("OtherEntrys.issueBefore", String.class, this.kdtOtherEntrys, "issueBefore.text");
		dataBinder.registerBinding("OtherEntrys.issueAfter", String.class, this.kdtOtherEntrys, "issueAfter.text");
		dataBinder.registerBinding("OtherEntrys.changeDate", java.util.Date.class, this.kdtOtherEntrys, "changeDate.text");
		dataBinder.registerBinding("OtherEntrys.changeType", com.kingdee.util.enums.Enum.class, this.kdtOtherEntrys, "changeType.text");
		dataBinder.registerBinding("isNotShare", boolean.class, this.chkisNotShare, "selected");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("otherAmount", java.math.BigDecimal.class, this.txtotherAmount, "value");
		dataBinder.registerBinding("totalRent", java.math.BigDecimal.class, this.txttotalRent, "value");
		dataBinder.registerBinding("totalInterest", java.math.BigDecimal.class, this.txttotalInterest, "value");
		dataBinder.registerBinding("totalInterestNoTax", java.math.BigDecimal.class, this.txttotalInterestNoTax, "value");
		dataBinder.registerBinding("tenant", com.kingdee.eas.basedata.master.cssp.CustomerInfo.class, this.prmttenant, "data");
		dataBinder.registerBinding("netfinancing", java.math.BigDecimal.class, this.txtnetfinancing, "value");
		dataBinder.registerBinding("rebate", java.math.BigDecimal.class, this.txtrebate, "value");
		dataBinder.registerBinding("charge", java.math.BigDecimal.class, this.txtcharge, "value");
		dataBinder.registerBinding("consult", java.math.BigDecimal.class, this.txtconsult, "value");
		dataBinder.registerBinding("hirePurchase", java.math.BigDecimal.class, this.txthirePurchase, "value");
		dataBinder.registerBinding("initialPayment", java.math.BigDecimal.class, this.txtinitialPayment, "value");
		dataBinder.registerBinding("deposit", java.math.BigDecimal.class, this.txtdeposit, "value");
		dataBinder.registerBinding("euipment", java.math.BigDecimal.class, this.txteuipment, "value");
		dataBinder.registerBinding("endDate", java.util.Date.class, this.pkendDate, "value");
		dataBinder.registerBinding("startDate", java.util.Date.class, this.pkstartDate, "value");
		dataBinder.registerBinding("exportDate", java.util.Date.class, this.pkexportDate, "value");
		dataBinder.registerBinding("publishDate", java.util.Date.class, this.pkpublishDate, "value");
		dataBinder.registerBinding("packageDate", java.util.Date.class, this.pkpackageDate, "value");
		dataBinder.registerBinding("packageName", String.class, this.txtpackage, "text");
		dataBinder.registerBinding("interestState", com.kingdee.eas.custom.businessbills.interestState.class, this.interestState, "selectedItem");
		dataBinder.registerBinding("eleasingId", String.class, this.txteleasingId, "text");
		dataBinder.registerBinding("premiumIn", java.math.BigDecimal.class, this.txtpremiumIn, "value");
		dataBinder.registerBinding("premiumOut", java.math.BigDecimal.class, this.txtpremiumOut, "value");
		dataBinder.registerBinding("adjustInterestWay", String.class, this.txtadjustInterestWay, "text");
		dataBinder.registerBinding("adjustInterestTime", String.class, this.txtadjustInterestTime, "text");
		dataBinder.registerBinding("IRR", java.math.BigDecimal.class, this.txtIRR, "value");
		dataBinder.registerBinding("XIRR", java.math.BigDecimal.class, this.txtXIRR, "value");
		dataBinder.registerBinding("interestRate", java.math.BigDecimal.class, this.txtinterestRate, "value");
		dataBinder.registerBinding("otherOut", java.math.BigDecimal.class, this.txtotherOut, "value");
		dataBinder.registerBinding("importDate", java.util.Date.class, this.pkimportDate, "value");
		dataBinder.registerBinding("sysSource", String.class, this.txtsysSource, "text");
		dataBinder.registerBinding("status", com.kingdee.eas.custom.businessbills.tenantStatus.class, this.status, "selectedItem");
		dataBinder.registerBinding("suppliers", String.class, this.txtsuppliers, "text");
		dataBinder.registerBinding("departStr", String.class, this.txtdepartStr, "text");
		dataBinder.registerBinding("bizTypeDisplay", com.kingdee.eas.custom.basedata.TenBizTypeInfo.class, this.prmtbizTypeDisplay, "data");
		dataBinder.registerBinding("changeDate", java.util.Date.class, this.pkchangeDate, "value");
		dataBinder.registerBinding("project", com.kingdee.eas.basedata.master.account.AccountViewInfo.class, this.prmtproject, "data");
		dataBinder.registerBinding("tenantStr", String.class, this.txttenantStr, "text");
		dataBinder.registerBinding("province", String.class, this.txtprovince, "text");
		dataBinder.registerBinding("refFeeType", String.class, this.txtrefFeeType, "text");
		dataBinder.registerBinding("isImport", boolean.class, this.chkisImport, "selected");
		dataBinder.registerBinding("isLast", boolean.class, this.chkisLast, "selected");
		dataBinder.registerBinding("isCheck", boolean.class, this.chkisCheck, "selected");
		dataBinder.registerBinding("easClose", boolean.class, this.chkeasClose, "selected");
		dataBinder.registerBinding("name", String.class, this.txtname, "text");
		dataBinder.registerBinding("projectNum", String.class, this.txtprojectNum, "text");
		dataBinder.registerBinding("department", com.kingdee.eas.basedata.org.AdminOrgUnitInfo.class, this.prmtdepartment, "data");
		dataBinder.registerBinding("subDepartment", com.kingdee.eas.basedata.org.AdminOrgUnitInfo.class, this.prmtsubDepartment, "data");
		dataBinder.registerBinding("Investment", java.math.BigDecimal.class, this.txtInvestment, "value");
		dataBinder.registerBinding("industryG1", String.class, this.txtindustryG1, "text");
		dataBinder.registerBinding("industryG2", String.class, this.txtindustryG2, "text");
		dataBinder.registerBinding("industryG3", String.class, this.txtindustryG3, "text");
		dataBinder.registerBinding("payType", String.class, this.txtpayType, "text");
		dataBinder.registerBinding("version", java.math.BigDecimal.class, this.txtversion, "value");
		dataBinder.registerBinding("sourceSys", String.class, this.txtsourceSys, "text");
		dataBinder.registerBinding("alsoRentInt", String.class, this.txtalsoRentInt, "text");
		dataBinder.registerBinding("projectName", String.class, this.txtprojectName, "text");
		dataBinder.registerBinding("projectNumber", String.class, this.txtprojectNumber, "text");
		dataBinder.registerBinding("IRR_ele", java.math.BigDecimal.class, this.txtIRR_ele, "value");
		dataBinder.registerBinding("XIRR_ele", java.math.BigDecimal.class, this.txtXIRR_ele, "value");
		dataBinder.registerBinding("interestRate_ele", java.math.BigDecimal.class, this.txtinterestRate_ele, "value");
		dataBinder.registerBinding("adjustInterestWay_ele", String.class, this.txtadjustInterestWay_ele, "text");
		dataBinder.registerBinding("adjustInterestTime_ele", String.class, this.txtadjustInterestTime_ele, "text");
		dataBinder.registerBinding("bizDepartStr", String.class, this.txtbizDepartStr, "text");
		dataBinder.registerBinding("subBizDepartStr", String.class, this.txtsubBizDepartStr, "text");
		dataBinder.registerBinding("relateBizNo", String.class, this.txtrelateBizNo, "text");
		dataBinder.registerBinding("receDate", java.util.Date.class, this.pkreceDate, "value");
		dataBinder.registerBinding("isElectronicInvoice", boolean.class, this.chkisElectronicInvoice, "selected");
		dataBinder.registerBinding("invType", com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum.class, this.invType, "selectedItem");
		dataBinder.registerBinding("address", String.class, this.txtaddress, "text");
		dataBinder.registerBinding("taxCoding", String.class, this.txttaxCoding, "text");
		dataBinder.registerBinding("openBank", String.class, this.txtopenBank, "text");
		dataBinder.registerBinding("cardBank", String.class, this.txtcardBank, "text");
		dataBinder.registerBinding("telephone", String.class, this.txttelephone, "text");
		dataBinder.registerBinding("taxerTyper", com.kingdee.eas.tm.im.TaxpayerTypeEnum.class, this.taxerTyper, "selectedItem");
		dataBinder.registerBinding("depart", com.kingdee.eas.basedata.org.AdminOrgUnitInfo.class, this.prmtdepart, "data");
		dataBinder.registerBinding("dept", com.kingdee.eas.custom.basedata.DepartmentInfo.class, this.prmtdept, "data");
		dataBinder.registerBinding("tenBizType", com.kingdee.eas.custom.basedata.TenBizTypeInfo.class, this.prmttenBizType, "data");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("exportRate", String.class, this.txtexportRate, "text");
		dataBinder.registerBinding("supplier", com.kingdee.eas.basedata.master.cssp.SupplierInfo.class, this.prmtsupplier, "data");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.TenantContractEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.businessbills.TenantContractInfo)ov;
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
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appPrincipal", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.noTaxInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revPrincipal", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revBalance", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revPunish", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.eleasingId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.taxInfo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.notRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.amountAdj", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.ratioAdj", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.taxRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.eBankNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.taxRateStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.payWay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.revObject", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.planDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.taxAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.actualDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.actualAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.revAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.eleasingId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.cancelAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.notCancelAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.ebankNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.bankDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.taxInfo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.taxRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.superId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.taxRateStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.beginEnd", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.month", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.interest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noConsultInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.serviceInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.interestTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noConsultNoTaxInterst", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noConsultInterestTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.serviceNoTaxInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.serviceInterestTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxHandFee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxConsultFee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxAccrualBud", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.rebateAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.taxRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxConsultFeeBud", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxHandFeeBud", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.planDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.inCash", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.inCashDetail", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.outCash", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.outCashDetail", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.cash", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.fundType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.amount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("CashEntry.planid", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.rentDateAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.rentAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.interestAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.principalAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.rentDateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.rentBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.principalBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.interestBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.issueBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.issueAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.changeDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.changeType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isNotShare", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalInterestNoTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenant", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("netfinancing", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rebate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("charge", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("consult", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("hirePurchase", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("initialPayment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("deposit", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("euipment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("exportDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("publishDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("packageDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("packageName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interestState", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("eleasingId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("premiumIn", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("premiumOut", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestWay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("IRR", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("XIRR", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interestRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherOut", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("importDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sysSource", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("status", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("suppliers", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("departStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizTypeDisplay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("changeDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("project", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenantStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("province", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("refFeeType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isImport", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isLast", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isCheck", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("easClose", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("name", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("projectNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("department", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("subDepartment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Investment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryG1", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryG2", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryG3", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("payType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("version", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sourceSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("alsoRentInt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("projectName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("projectNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("IRR_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("XIRR_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interestRate_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestWay_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestTime_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDepartStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("subBizDepartStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("relateBizNo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("receDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isElectronicInvoice", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("invType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("address", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("taxCoding", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("openBank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("cardBank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("telephone", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("taxerTyper", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("depart", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("dept", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenBizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("exportRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("supplier", ValidateHelper.ON_SAVE);    		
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
     * output kdtRentEntry_tableClicked method
     */
    protected void kdtRentEntry_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
    }

    /**
     * output kdtRentEntry_editStopped method
     */
    protected void kdtRentEntry_editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
    {
    }

    /**
     * output kdtRentEntry_tableSelectChanged method
     */
    protected void kdtRentEntry_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
    {
    }

    /**
     * output kdtRevEntry_editStopped method
     */
    protected void kdtRevEntry_editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
    {
    }

    /**
     * output kdtRevEntry_tableClicked method
     */
    protected void kdtRevEntry_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
    }

    /**
     * output kdtRevEntry_tableSelectChanged method
     */
    protected void kdtRevEntry_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
    {
    }

    /**
     * output aboutEBank_mouseClicked method
     */
    protected void aboutEBank_mouseClicked(java.awt.event.MouseEvent e) throws Exception
    {
    }

    /**
     * output aboutEBank_actionPerformed method
     */
    protected void aboutEBank_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output txtotherAmount_dataChanged method
     */
    protected void txtotherAmount_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txttotalRent_dataChanged method
     */
    protected void txttotalRent_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txttotalInterest_dataChanged method
     */
    protected void txttotalInterest_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txtnetfinancing_dataChanged method
     */
    protected void txtnetfinancing_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txtrebate_actionPerformed method
     */
    protected void txtrebate_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output txtrebate_dataChanged method
     */
    protected void txtrebate_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txtcharge_dataChanged method
     */
    protected void txtcharge_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txtconsult_dataChanged method
     */
    protected void txtconsult_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txthirePurchase_dataChanged method
     */
    protected void txthirePurchase_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txtinitialPayment_dataChanged method
     */
    protected void txtinitialPayment_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txtdeposit_actionPerformed method
     */
    protected void txtdeposit_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output txtdeposit_dataChanged method
     */
    protected void txtdeposit_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txteuipment_dataChanged method
     */
    protected void txteuipment_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txteuipment_actionPerformed method
     */
    protected void txteuipment_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output txtpremiumIn_dataChanged method
     */
    protected void txtpremiumIn_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txtpremiumOut_dataChanged method
     */
    protected void txtpremiumOut_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txtadjustInterestTime_actionPerformed method
     */
    protected void txtadjustInterestTime_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output txtinterestRate_actionPerformed method
     */
    protected void txtinterestRate_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output txtotherOut_dataChanged method
     */
    protected void txtotherOut_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output prmtproject_dataChanged method
     */
    protected void prmtproject_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output txttelephone_actionPerformed method
     */
    protected void txttelephone_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output exportData_actionPerformed method
     */
    protected void exportData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output newExport_actionPerformed method
     */
    protected void newExport_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output newImport_actionPerformed method
     */
    protected void newImport_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDCalculateIncome_actionPerformed method
     */
    protected void kDCalculateIncome_actionPerformed(java.awt.event.ActionEvent e) throws Exception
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("auditor.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("auditor.id"));
        	sic.add(new SelectorItemInfo("auditor.number"));
        	sic.add(new SelectorItemInfo("auditor.name"));
		}
    	sic.add(new SelectorItemInfo("entrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("entrys.appDate"));
    	sic.add(new SelectorItemInfo("entrys.appRent"));
    	sic.add(new SelectorItemInfo("entrys.appPrincipal"));
    	sic.add(new SelectorItemInfo("entrys.appInterest"));
    	sic.add(new SelectorItemInfo("entrys.noTaxInterest"));
    	sic.add(new SelectorItemInfo("entrys.revDate"));
    	sic.add(new SelectorItemInfo("entrys.revRent"));
    	sic.add(new SelectorItemInfo("entrys.revPrincipal"));
    	sic.add(new SelectorItemInfo("entrys.revInterest"));
    	sic.add(new SelectorItemInfo("entrys.revBalance"));
    	sic.add(new SelectorItemInfo("entrys.revPunish"));
    	sic.add(new SelectorItemInfo("entrys.issue"));
    	sic.add(new SelectorItemInfo("entrys.eleasingId"));
    	sic.add(new SelectorItemInfo("entrys.taxInfo"));
    	sic.add(new SelectorItemInfo("entrys.notRent"));
    	sic.add(new SelectorItemInfo("entrys.amountAdj"));
    	sic.add(new SelectorItemInfo("entrys.ratioAdj"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.taxRate.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.taxRate.id"));
			sic.add(new SelectorItemInfo("entrys.taxRate.tax"));
			sic.add(new SelectorItemInfo("entrys.taxRate.name"));
        	sic.add(new SelectorItemInfo("entrys.taxRate.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.eBankNumber"));
    	sic.add(new SelectorItemInfo("entrys.taxRateStr"));
    	sic.add(new SelectorItemInfo("AssEntrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("AssEntrys.payWay"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.revObject.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("AssEntrys.revObject.id"));
			sic.add(new SelectorItemInfo("AssEntrys.revObject.name"));
        	sic.add(new SelectorItemInfo("AssEntrys.revObject.number"));
		}
    	sic.add(new SelectorItemInfo("AssEntrys.planDate"));
    	sic.add(new SelectorItemInfo("AssEntrys.taxAmount"));
    	sic.add(new SelectorItemInfo("AssEntrys.actualDate"));
    	sic.add(new SelectorItemInfo("AssEntrys.actualAmount"));
    	sic.add(new SelectorItemInfo("AssEntrys.revAccount"));
    	sic.add(new SelectorItemInfo("AssEntrys.eleasingId"));
    	sic.add(new SelectorItemInfo("AssEntrys.cancelAmount"));
    	sic.add(new SelectorItemInfo("AssEntrys.notCancelAmount"));
    	sic.add(new SelectorItemInfo("AssEntrys.ebankNumber"));
    	sic.add(new SelectorItemInfo("AssEntrys.bankDate"));
    	sic.add(new SelectorItemInfo("AssEntrys.taxInfo"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.costType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("AssEntrys.costType.id"));
			sic.add(new SelectorItemInfo("AssEntrys.costType.name"));
        	sic.add(new SelectorItemInfo("AssEntrys.costType.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.taxRate.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("AssEntrys.taxRate.id"));
			sic.add(new SelectorItemInfo("AssEntrys.taxRate.tax"));
			sic.add(new SelectorItemInfo("AssEntrys.taxRate.name"));
        	sic.add(new SelectorItemInfo("AssEntrys.taxRate.number"));
		}
    	sic.add(new SelectorItemInfo("AssEntrys.superId"));
    	sic.add(new SelectorItemInfo("AssEntrys.taxRateStr"));
    	sic.add(new SelectorItemInfo("AssEntrys.beginEnd"));
    	sic.add(new SelectorItemInfo("RevCalEntry.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RevCalEntry.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("RevCalEntry.month"));
    	sic.add(new SelectorItemInfo("RevCalEntry.interest"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noConsultInterest"));
    	sic.add(new SelectorItemInfo("RevCalEntry.serviceInterest"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxInterest"));
    	sic.add(new SelectorItemInfo("RevCalEntry.interestTax"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noConsultNoTaxInterst"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noConsultInterestTax"));
    	sic.add(new SelectorItemInfo("RevCalEntry.serviceNoTaxInterest"));
    	sic.add(new SelectorItemInfo("RevCalEntry.serviceInterestTax"));
    	sic.add(new SelectorItemInfo("RevCalEntry.period"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxHandFee"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxConsultFee"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxAccrualBud"));
    	sic.add(new SelectorItemInfo("RevCalEntry.rebateAmount"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RevCalEntry.taxRate.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("RevCalEntry.taxRate.id"));
			sic.add(new SelectorItemInfo("RevCalEntry.taxRate.tax"));
			sic.add(new SelectorItemInfo("RevCalEntry.taxRate.name"));
        	sic.add(new SelectorItemInfo("RevCalEntry.taxRate.number"));
		}
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxConsultFeeBud"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxHandFeeBud"));
    	sic.add(new SelectorItemInfo("CashEntry.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("CashEntry.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("CashEntry.planDate"));
    	sic.add(new SelectorItemInfo("CashEntry.inCash"));
    	sic.add(new SelectorItemInfo("CashEntry.inCashDetail"));
    	sic.add(new SelectorItemInfo("CashEntry.outCash"));
    	sic.add(new SelectorItemInfo("CashEntry.outCashDetail"));
    	sic.add(new SelectorItemInfo("CashEntry.cash"));
    	sic.add(new SelectorItemInfo("CashEntry.fundType"));
    	sic.add(new SelectorItemInfo("CashEntry.issue"));
    	sic.add(new SelectorItemInfo("CashEntry.amount"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("CashEntry.costType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("CashEntry.costType.id"));
			sic.add(new SelectorItemInfo("CashEntry.costType.name"));
        	sic.add(new SelectorItemInfo("CashEntry.costType.number"));
		}
    	sic.add(new SelectorItemInfo("CashEntry.planid"));
    	sic.add(new SelectorItemInfo("OtherEntrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("OtherEntrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("OtherEntrys.rentDateAfter"));
    	sic.add(new SelectorItemInfo("OtherEntrys.rentAfter"));
    	sic.add(new SelectorItemInfo("OtherEntrys.interestAfter"));
    	sic.add(new SelectorItemInfo("OtherEntrys.principalAfter"));
    	sic.add(new SelectorItemInfo("OtherEntrys.rentDateBefore"));
    	sic.add(new SelectorItemInfo("OtherEntrys.rentBefore"));
    	sic.add(new SelectorItemInfo("OtherEntrys.principalBefore"));
    	sic.add(new SelectorItemInfo("OtherEntrys.interestBefore"));
    	sic.add(new SelectorItemInfo("OtherEntrys.issueBefore"));
    	sic.add(new SelectorItemInfo("OtherEntrys.issueAfter"));
    	sic.add(new SelectorItemInfo("OtherEntrys.changeDate"));
    	sic.add(new SelectorItemInfo("OtherEntrys.changeType"));
        sic.add(new SelectorItemInfo("isNotShare"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("company.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("company.id"));
        	sic.add(new SelectorItemInfo("company.number"));
        	sic.add(new SelectorItemInfo("company.name"));
		}
        sic.add(new SelectorItemInfo("number"));
        sic.add(new SelectorItemInfo("bizDate"));
        sic.add(new SelectorItemInfo("otherAmount"));
        sic.add(new SelectorItemInfo("totalRent"));
        sic.add(new SelectorItemInfo("totalInterest"));
        sic.add(new SelectorItemInfo("totalInterestNoTax"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("tenant.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("tenant.id"));
        	sic.add(new SelectorItemInfo("tenant.number"));
        	sic.add(new SelectorItemInfo("tenant.name"));
		}
        sic.add(new SelectorItemInfo("netfinancing"));
        sic.add(new SelectorItemInfo("rebate"));
        sic.add(new SelectorItemInfo("charge"));
        sic.add(new SelectorItemInfo("consult"));
        sic.add(new SelectorItemInfo("hirePurchase"));
        sic.add(new SelectorItemInfo("initialPayment"));
        sic.add(new SelectorItemInfo("deposit"));
        sic.add(new SelectorItemInfo("euipment"));
        sic.add(new SelectorItemInfo("endDate"));
        sic.add(new SelectorItemInfo("startDate"));
        sic.add(new SelectorItemInfo("exportDate"));
        sic.add(new SelectorItemInfo("publishDate"));
        sic.add(new SelectorItemInfo("packageDate"));
        sic.add(new SelectorItemInfo("packageName"));
        sic.add(new SelectorItemInfo("interestState"));
        sic.add(new SelectorItemInfo("eleasingId"));
        sic.add(new SelectorItemInfo("premiumIn"));
        sic.add(new SelectorItemInfo("premiumOut"));
        sic.add(new SelectorItemInfo("adjustInterestWay"));
        sic.add(new SelectorItemInfo("adjustInterestTime"));
        sic.add(new SelectorItemInfo("IRR"));
        sic.add(new SelectorItemInfo("XIRR"));
        sic.add(new SelectorItemInfo("interestRate"));
        sic.add(new SelectorItemInfo("otherOut"));
        sic.add(new SelectorItemInfo("importDate"));
        sic.add(new SelectorItemInfo("sysSource"));
        sic.add(new SelectorItemInfo("status"));
        sic.add(new SelectorItemInfo("suppliers"));
        sic.add(new SelectorItemInfo("departStr"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizTypeDisplay.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizTypeDisplay.id"));
        	sic.add(new SelectorItemInfo("bizTypeDisplay.number"));
        	sic.add(new SelectorItemInfo("bizTypeDisplay.name"));
		}
        sic.add(new SelectorItemInfo("changeDate"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("project.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("project.id"));
        	sic.add(new SelectorItemInfo("project.number"));
        	sic.add(new SelectorItemInfo("project.name"));
		}
        sic.add(new SelectorItemInfo("tenantStr"));
        sic.add(new SelectorItemInfo("province"));
        sic.add(new SelectorItemInfo("refFeeType"));
        sic.add(new SelectorItemInfo("isImport"));
        sic.add(new SelectorItemInfo("isLast"));
        sic.add(new SelectorItemInfo("isCheck"));
        sic.add(new SelectorItemInfo("easClose"));
        sic.add(new SelectorItemInfo("name"));
        sic.add(new SelectorItemInfo("projectNum"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("department.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("department.id"));
        	sic.add(new SelectorItemInfo("department.number"));
        	sic.add(new SelectorItemInfo("department.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("subDepartment.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("subDepartment.id"));
        	sic.add(new SelectorItemInfo("subDepartment.number"));
        	sic.add(new SelectorItemInfo("subDepartment.name"));
		}
        sic.add(new SelectorItemInfo("Investment"));
        sic.add(new SelectorItemInfo("industryG1"));
        sic.add(new SelectorItemInfo("industryG2"));
        sic.add(new SelectorItemInfo("industryG3"));
        sic.add(new SelectorItemInfo("payType"));
        sic.add(new SelectorItemInfo("version"));
        sic.add(new SelectorItemInfo("sourceSys"));
        sic.add(new SelectorItemInfo("alsoRentInt"));
        sic.add(new SelectorItemInfo("projectName"));
        sic.add(new SelectorItemInfo("projectNumber"));
        sic.add(new SelectorItemInfo("IRR_ele"));
        sic.add(new SelectorItemInfo("XIRR_ele"));
        sic.add(new SelectorItemInfo("interestRate_ele"));
        sic.add(new SelectorItemInfo("adjustInterestWay_ele"));
        sic.add(new SelectorItemInfo("adjustInterestTime_ele"));
        sic.add(new SelectorItemInfo("bizDepartStr"));
        sic.add(new SelectorItemInfo("subBizDepartStr"));
        sic.add(new SelectorItemInfo("relateBizNo"));
        sic.add(new SelectorItemInfo("receDate"));
        sic.add(new SelectorItemInfo("isElectronicInvoice"));
        sic.add(new SelectorItemInfo("invType"));
        sic.add(new SelectorItemInfo("address"));
        sic.add(new SelectorItemInfo("taxCoding"));
        sic.add(new SelectorItemInfo("openBank"));
        sic.add(new SelectorItemInfo("cardBank"));
        sic.add(new SelectorItemInfo("telephone"));
        sic.add(new SelectorItemInfo("taxerTyper"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("depart.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("depart.id"));
        	sic.add(new SelectorItemInfo("depart.number"));
        	sic.add(new SelectorItemInfo("depart.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("dept.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("dept.id"));
        	sic.add(new SelectorItemInfo("dept.number"));
        	sic.add(new SelectorItemInfo("dept.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("tenBizType.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("tenBizType.id"));
        	sic.add(new SelectorItemInfo("tenBizType.number"));
        	sic.add(new SelectorItemInfo("tenBizType.name"));
		}
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("exportRate"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("supplier.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("supplier.id"));
        	sic.add(new SelectorItemInfo("supplier.number"));
        	sic.add(new SelectorItemInfo("supplier.name"));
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
     * output actionBillEdit_actionPerformed method
     */
    public void actionBillEdit_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionIncDisCal_actionPerformed method
     */
    public void actionIncDisCal_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionRentChange_actionPerformed method
     */
    public void actionRentChange_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionGenerateChangeManage_actionPerformed method
     */
    public void actionGenerateChangeManage_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionGenerateRentCreat_actionPerformed method
     */
    public void actionGenerateRentCreat_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionExportData_actionPerformed method
     */
    public void actionExportData_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionNewExport_actionPerformed method
     */
    public void actionNewExport_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionNewImport_actionPerformed method
     */
    public void actionNewImport_actionPerformed(ActionEvent e) throws Exception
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
	public RequestContext prepareActionBillEdit(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionBillEdit() {
    	return false;
    }
	public RequestContext prepareActionIncDisCal(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionIncDisCal() {
    	return false;
    }
	public RequestContext prepareActionRentChange(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionRentChange() {
    	return false;
    }
	public RequestContext prepareActionGenerateChangeManage(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionGenerateChangeManage() {
    	return false;
    }
	public RequestContext prepareActionGenerateRentCreat(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionGenerateRentCreat() {
    	return false;
    }
	public RequestContext prepareActionExportData(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionExportData() {
    	return false;
    }
	public RequestContext prepareActionNewExport(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionNewExport() {
    	return false;
    }
	public RequestContext prepareActionNewImport(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionNewImport() {
    	return false;
    }

    /**
     * output ActionBillEdit class
     */     
    protected class ActionBillEdit extends ItemAction {     
    
        public ActionBillEdit()
        {
            this(null);
        }

        public ActionBillEdit(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionBillEdit.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBillEdit.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBillEdit.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractEditUI.this, "ActionBillEdit", "actionBillEdit_actionPerformed", e);
        }
    }

    /**
     * output ActionIncDisCal class
     */     
    protected class ActionIncDisCal extends ItemAction {     
    
        public ActionIncDisCal()
        {
            this(null);
        }

        public ActionIncDisCal(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            _tempStr = resHelper.getString("ActionIncDisCal.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionIncDisCal.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionIncDisCal.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractEditUI.this, "ActionIncDisCal", "actionIncDisCal_actionPerformed", e);
        }
    }

    /**
     * output ActionRentChange class
     */     
    protected class ActionRentChange extends ItemAction {     
    
        public ActionRentChange()
        {
            this(null);
        }

        public ActionRentChange(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionRentChange.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionRentChange.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionRentChange.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractEditUI.this, "ActionRentChange", "actionRentChange_actionPerformed", e);
        }
    }

    /**
     * output ActionGenerateChangeManage class
     */     
    protected class ActionGenerateChangeManage extends ItemAction {     
    
        public ActionGenerateChangeManage()
        {
            this(null);
        }

        public ActionGenerateChangeManage(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionGenerateChangeManage.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionGenerateChangeManage.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionGenerateChangeManage.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractEditUI.this, "ActionGenerateChangeManage", "actionGenerateChangeManage_actionPerformed", e);
        }
    }

    /**
     * output ActionGenerateRentCreat class
     */     
    protected class ActionGenerateRentCreat extends ItemAction {     
    
        public ActionGenerateRentCreat()
        {
            this(null);
        }

        public ActionGenerateRentCreat(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionGenerateRentCreat.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionGenerateRentCreat.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionGenerateRentCreat.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractEditUI.this, "ActionGenerateRentCreat", "actionGenerateRentCreat_actionPerformed", e);
        }
    }

    /**
     * output ActionExportData class
     */     
    protected class ActionExportData extends ItemAction {     
    
        public ActionExportData()
        {
            this(null);
        }

        public ActionExportData(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionExportData.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionExportData.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionExportData.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractEditUI.this, "ActionExportData", "actionExportData_actionPerformed", e);
        }
    }

    /**
     * output ActionNewExport class
     */     
    protected class ActionNewExport extends ItemAction {     
    
        public ActionNewExport()
        {
            this(null);
        }

        public ActionNewExport(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionNewExport.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionNewExport.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionNewExport.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractEditUI.this, "ActionNewExport", "actionNewExport_actionPerformed", e);
        }
    }

    /**
     * output ActionNewImport class
     */     
    protected class ActionNewImport extends ItemAction {     
    
        public ActionNewImport()
        {
            this(null);
        }

        public ActionNewImport(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionNewImport.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionNewImport.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionNewImport.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractEditUI.this, "ActionNewImport", "actionNewImport_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "TenantContractEditUI");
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
        return com.kingdee.eas.custom.businessbills.client.TenantContractEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.TenantContractFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.TenantContractInfo objectValue = new com.kingdee.eas.custom.businessbills.TenantContractInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/TenantContract";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");
	}
    

    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {
        return kdtRentEntry;
	}
    /**
     * output applyDefaultValue method
     */
    protected void applyDefaultValue(IObjectValue vo) {        
		vo.put("interestState","1");
vo.put("status","1");
vo.put("invType",new Integer(0));
vo.put("taxerTyper",new Integer(-1));
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}