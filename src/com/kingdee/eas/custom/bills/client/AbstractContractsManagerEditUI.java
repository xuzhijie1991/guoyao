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
public abstract class AbstractContractsManagerEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractContractsManagerEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTabbedPane panelEntrys;
    protected com.kingdee.bos.ctrl.swing.KDTabbedPane tabPanelMain;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contexportRate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDPanel RentChangeTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel cashTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel rentTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel basicAssets;
    protected com.kingdee.bos.ctrl.swing.KDPanel revCalTab;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtOtherEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtOtherEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtCashEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtCashEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtBasicEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtBasicEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtRevCalEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtRevCalEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDPanel panelBase;
    protected com.kingdee.bos.ctrl.swing.KDPanel panelSub;
    protected com.kingdee.bos.ctrl.swing.KDPanel invDateils;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsupplier;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepart;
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
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstatus;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteleasingId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpremiumIn;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpremiumOut;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestWay;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contIRR;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contXIRR;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterestRate;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisNotShare;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtsupplier;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtdepart;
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
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizType;
    protected com.kingdee.bos.ctrl.swing.KDComboBox status;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteleasingId;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtpremiumIn;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtpremiumOut;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestWay;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestTime;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtIRR;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtXIRR;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinterestRate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contname;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprojectNum;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisImport;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepartment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsubDepartment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contalsoRentInt;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contInvestment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryG1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryG2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryG3;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisLast;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisCheck;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpayType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contversion;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contproject;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsourceSys;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtname;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprojectNum;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtdepartment;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtsubDepartment;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtalsoRentInt;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtInvestment;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryG1;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryG2;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryG3;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtpayType;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtversion;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtproject;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsourceSys;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continvType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contaddress;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttaxCoding;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contopenBank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcardBank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttelephone;
    protected com.kingdee.bos.ctrl.swing.KDComboBox invType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtaddress;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttaxCoding;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtopenBank;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcardBank;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttelephone;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtexportRate;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDIncomeCount;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDRentChange;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDCreateVoucher;
    protected com.kingdee.eas.custom.bills.ContractsManagerInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractContractsManagerEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractContractsManagerEditUI.class.getName());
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
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.panelEntrys = new com.kingdee.bos.ctrl.swing.KDTabbedPane();
        this.tabPanelMain = new com.kingdee.bos.ctrl.swing.KDTabbedPane();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contexportRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.RentChangeTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.cashTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.rentTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.basicAssets = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.revCalTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kdtOtherEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtCashEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtBasicEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtRevCalEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.panelBase = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.panelSub = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.invDateils = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsupplier = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepart = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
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
        this.contbizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstatus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteleasingId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpremiumIn = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpremiumOut = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestWay = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contIRR = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contXIRR = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continterestRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisNotShare = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtsupplier = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtdepart = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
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
        this.prmtbizType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.status = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txteleasingId = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtpremiumIn = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtpremiumOut = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtadjustInterestWay = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtadjustInterestTime = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtIRR = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtXIRR = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinterestRate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.contname = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprojectNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisImport = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contdepartment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsubDepartment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contalsoRentInt = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contInvestment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryG1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryG2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryG3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisLast = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisCheck = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contpayType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contversion = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contproject = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsourceSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtname = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtprojectNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtdepartment = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtsubDepartment = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtalsoRentInt = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtInvestment = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtindustryG1 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryG2 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryG3 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtpayType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtversion = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtproject = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtsourceSys = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.continvType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contaddress = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttaxCoding = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contopenBank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcardBank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttelephone = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.invType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtaddress = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttaxCoding = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtopenBank = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtcardBank = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttelephone = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtexportRate = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDIncomeCount = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDRentChange = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDCreateVoucher = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contAuditor.setName("contAuditor");
        this.panelEntrys.setName("panelEntrys");
        this.tabPanelMain.setName("tabPanelMain");
        this.contDescription.setName("contDescription");
        this.contexportRate.setName("contexportRate");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.prmtAuditor.setName("prmtAuditor");
        this.RentChangeTab.setName("RentChangeTab");
        this.cashTab.setName("cashTab");
        this.rentTab.setName("rentTab");
        this.basicAssets.setName("basicAssets");
        this.revCalTab.setName("revCalTab");
        this.kdtOtherEntrys.setName("kdtOtherEntrys");
        this.kdtCashEntry.setName("kdtCashEntry");
        this.kdtEntrys.setName("kdtEntrys");
        this.kdtBasicEntry.setName("kdtBasicEntry");
        this.kdtRevCalEntry.setName("kdtRevCalEntry");
        this.panelBase.setName("panelBase");
        this.panelSub.setName("panelSub");
        this.invDateils.setName("invDateils");
        this.contcompany.setName("contcompany");
        this.contsupplier.setName("contsupplier");
        this.contdepart.setName("contdepart");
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
        this.contbizType.setName("contbizType");
        this.contstatus.setName("contstatus");
        this.conteleasingId.setName("conteleasingId");
        this.contpremiumIn.setName("contpremiumIn");
        this.contpremiumOut.setName("contpremiumOut");
        this.contadjustInterestWay.setName("contadjustInterestWay");
        this.contadjustInterestTime.setName("contadjustInterestTime");
        this.contIRR.setName("contIRR");
        this.contXIRR.setName("contXIRR");
        this.continterestRate.setName("continterestRate");
        this.chkisNotShare.setName("chkisNotShare");
        this.prmtcompany.setName("prmtcompany");
        this.prmtsupplier.setName("prmtsupplier");
        this.prmtdepart.setName("prmtdepart");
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
        this.prmtbizType.setName("prmtbizType");
        this.status.setName("status");
        this.txteleasingId.setName("txteleasingId");
        this.txtpremiumIn.setName("txtpremiumIn");
        this.txtpremiumOut.setName("txtpremiumOut");
        this.txtadjustInterestWay.setName("txtadjustInterestWay");
        this.txtadjustInterestTime.setName("txtadjustInterestTime");
        this.txtIRR.setName("txtIRR");
        this.txtXIRR.setName("txtXIRR");
        this.txtinterestRate.setName("txtinterestRate");
        this.contname.setName("contname");
        this.contprojectNum.setName("contprojectNum");
        this.chkisImport.setName("chkisImport");
        this.contdepartment.setName("contdepartment");
        this.contsubDepartment.setName("contsubDepartment");
        this.contalsoRentInt.setName("contalsoRentInt");
        this.contInvestment.setName("contInvestment");
        this.contindustryG1.setName("contindustryG1");
        this.contindustryG2.setName("contindustryG2");
        this.contindustryG3.setName("contindustryG3");
        this.chkisLast.setName("chkisLast");
        this.chkisCheck.setName("chkisCheck");
        this.contpayType.setName("contpayType");
        this.contversion.setName("contversion");
        this.contproject.setName("contproject");
        this.contsourceSys.setName("contsourceSys");
        this.txtname.setName("txtname");
        this.txtprojectNum.setName("txtprojectNum");
        this.prmtdepartment.setName("prmtdepartment");
        this.prmtsubDepartment.setName("prmtsubDepartment");
        this.txtalsoRentInt.setName("txtalsoRentInt");
        this.txtInvestment.setName("txtInvestment");
        this.txtindustryG1.setName("txtindustryG1");
        this.txtindustryG2.setName("txtindustryG2");
        this.txtindustryG3.setName("txtindustryG3");
        this.txtpayType.setName("txtpayType");
        this.txtversion.setName("txtversion");
        this.prmtproject.setName("prmtproject");
        this.txtsourceSys.setName("txtsourceSys");
        this.continvType.setName("continvType");
        this.contaddress.setName("contaddress");
        this.conttaxCoding.setName("conttaxCoding");
        this.contopenBank.setName("contopenBank");
        this.contcardBank.setName("contcardBank");
        this.conttelephone.setName("conttelephone");
        this.invType.setName("invType");
        this.txtaddress.setName("txtaddress");
        this.txttaxCoding.setName("txttaxCoding");
        this.txtopenBank.setName("txtopenBank");
        this.txtcardBank.setName("txtcardBank");
        this.txttelephone.setName("txttelephone");
        this.txtDescription.setName("txtDescription");
        this.txtexportRate.setName("txtexportRate");
        this.kDIncomeCount.setName("kDIncomeCount");
        this.kDRentChange.setName("kDRentChange");
        this.kDCreateVoucher.setName("kDCreateVoucher");
        // CoreUI		
        this.setBorder(null);		
        this.setVisible(false);		
        this.btnSubmit.setVisible(false);		
        this.btnCopy.setVisible(false);		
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
        this.contCreator.setBoundLabelAlignment(7);		
        this.contCreator.setVisible(true);		
        this.contCreator.setForeground(new java.awt.Color(0,0,0));
        // contCreateTime		
        this.contCreateTime.setBoundLabelText(resHelper.getString("contCreateTime.boundLabelText"));		
        this.contCreateTime.setBoundLabelLength(100);		
        this.contCreateTime.setBoundLabelUnderline(true);		
        this.contCreateTime.setEnabled(false);		
        this.contCreateTime.setBoundLabelAlignment(7);		
        this.contCreateTime.setVisible(true);		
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
        this.contAuditor.setVisible(true);		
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
        // RentChangeTab		
        this.RentChangeTab.setVisible(false);		
        this.RentChangeTab.setOpaque(false);
        // cashTab
        // rentTab
        // basicAssets
        // revCalTab
        // kdtOtherEntrys
		String kdtOtherEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol10\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol11\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol12\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"issueAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"rentDateAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"rentAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"interestAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"principalAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"changeType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"changeDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"issueBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"rentDateBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"rentBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"principalBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"interestBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{issueAfter}</t:Cell><t:Cell>$Resource{rentDateAfter}</t:Cell><t:Cell>$Resource{rentAfter}</t:Cell><t:Cell>$Resource{interestAfter}</t:Cell><t:Cell>$Resource{principalAfter}</t:Cell><t:Cell>$Resource{changeType}</t:Cell><t:Cell>$Resource{changeDate}</t:Cell><t:Cell>$Resource{issueBefore}</t:Cell><t:Cell>$Resource{rentDateBefore}</t:Cell><t:Cell>$Resource{rentBefore}</t:Cell><t:Cell>$Resource{principalBefore}</t:Cell><t:Cell>$Resource{interestBefore}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtOtherEntrys.setFormatXml(resHelper.translateString("kdtOtherEntrys",kdtOtherEntrysStrXML));

                this.kdtOtherEntrys.putBindContents("editData",new String[] {"id","issueAfter","rentDateAfter","rentAfter","interestAfter","principalAfter","changeType","changeDate","issueBefore","rentDateBefore","rentBefore","principalBefore","interestBefore"});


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
        // kdtCashEntry
		String kdtCashEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol1\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"planDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"inCash\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"inCashDetail\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"outCash\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"outCashDetail\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"cash\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"fundType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"issue\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"amount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{planDate}</t:Cell><t:Cell>$Resource{inCash}</t:Cell><t:Cell>$Resource{inCashDetail}</t:Cell><t:Cell>$Resource{outCash}</t:Cell><t:Cell>$Resource{outCashDetail}</t:Cell><t:Cell>$Resource{cash}</t:Cell><t:Cell>$Resource{fundType}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{amount}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtCashEntry.setFormatXml(resHelper.translateString("kdtCashEntry",kdtCashEntryStrXML));

                this.kdtCashEntry.putBindContents("editData",new String[] {"seq","planDate","inCash","inCashDetail","outCash","outCashDetail","cash","fundType","issue","amount"});


        this.kdtCashEntry.checkParsed();
        KDDatePicker kdtCashEntry_planDate_DatePicker = new KDDatePicker();
        kdtCashEntry_planDate_DatePicker.setName("kdtCashEntry_planDate_DatePicker");
        kdtCashEntry_planDate_DatePicker.setVisible(true);
        kdtCashEntry_planDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtCashEntry_planDate_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_planDate_DatePicker);
        this.kdtCashEntry.getColumn("planDate").setEditor(kdtCashEntry_planDate_CellEditor);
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
        KDTextField kdtCashEntry_issue_TextField = new KDTextField();
        kdtCashEntry_issue_TextField.setName("kdtCashEntry_issue_TextField");
        kdtCashEntry_issue_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtCashEntry_issue_CellEditor = new KDTDefaultCellEditor(kdtCashEntry_issue_TextField);
        this.kdtCashEntry.getColumn("issue").setEditor(kdtCashEntry_issue_CellEditor);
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
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol10\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol11\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"issue\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"taxRate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"appDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"appRent\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"appPrincipal\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"appInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"adjustInterestWay\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"adjustInterestTime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"interestRate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"amountAdj\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"ratioAdj\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{taxRate}</t:Cell><t:Cell>$Resource{appDate}</t:Cell><t:Cell>$Resource{appRent}</t:Cell><t:Cell>$Resource{appPrincipal}</t:Cell><t:Cell>$Resource{appInterest}</t:Cell><t:Cell>$Resource{adjustInterestWay}</t:Cell><t:Cell>$Resource{adjustInterestTime}</t:Cell><t:Cell>$Resource{interestRate}</t:Cell><t:Cell>$Resource{amountAdj}</t:Cell><t:Cell>$Resource{ratioAdj}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));

                this.kdtEntrys.putBindContents("editData",new String[] {"seq","issue","taxRate","appDate","appRent","appPrincipal","appInterest","adjustInterestWay","adjustInterestTime","interestRate","amountAdj","ratioAdj"});


        this.kdtEntrys.checkParsed();
        KDTextField kdtEntrys_issue_TextField = new KDTextField();
        kdtEntrys_issue_TextField.setName("kdtEntrys_issue_TextField");
        kdtEntrys_issue_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_issue_CellEditor = new KDTDefaultCellEditor(kdtEntrys_issue_TextField);
        this.kdtEntrys.getColumn("issue").setEditor(kdtEntrys_issue_CellEditor);
        KDFormattedTextField kdtEntrys_taxRate_TextField = new KDFormattedTextField();
        kdtEntrys_taxRate_TextField.setName("kdtEntrys_taxRate_TextField");
        kdtEntrys_taxRate_TextField.setVisible(true);
        kdtEntrys_taxRate_TextField.setEditable(true);
        kdtEntrys_taxRate_TextField.setHorizontalAlignment(2);
        kdtEntrys_taxRate_TextField.setDataType(1);
        	kdtEntrys_taxRate_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_taxRate_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_taxRate_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_taxRate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_taxRate_TextField);
        this.kdtEntrys.getColumn("taxRate").setEditor(kdtEntrys_taxRate_CellEditor);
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
        	kdtEntrys_appRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_appRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_appRent_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_appRent_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appRent_TextField);
        this.kdtEntrys.getColumn("appRent").setEditor(kdtEntrys_appRent_CellEditor);
        KDFormattedTextField kdtEntrys_appPrincipal_TextField = new KDFormattedTextField();
        kdtEntrys_appPrincipal_TextField.setName("kdtEntrys_appPrincipal_TextField");
        kdtEntrys_appPrincipal_TextField.setVisible(true);
        kdtEntrys_appPrincipal_TextField.setEditable(true);
        kdtEntrys_appPrincipal_TextField.setHorizontalAlignment(2);
        kdtEntrys_appPrincipal_TextField.setDataType(1);
        	kdtEntrys_appPrincipal_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_appPrincipal_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_appPrincipal_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_appPrincipal_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appPrincipal_TextField);
        this.kdtEntrys.getColumn("appPrincipal").setEditor(kdtEntrys_appPrincipal_CellEditor);
        KDFormattedTextField kdtEntrys_appInterest_TextField = new KDFormattedTextField();
        kdtEntrys_appInterest_TextField.setName("kdtEntrys_appInterest_TextField");
        kdtEntrys_appInterest_TextField.setVisible(true);
        kdtEntrys_appInterest_TextField.setEditable(true);
        kdtEntrys_appInterest_TextField.setHorizontalAlignment(2);
        kdtEntrys_appInterest_TextField.setDataType(1);
        	kdtEntrys_appInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_appInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_appInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_appInterest_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appInterest_TextField);
        this.kdtEntrys.getColumn("appInterest").setEditor(kdtEntrys_appInterest_CellEditor);
        KDTextField kdtEntrys_adjustInterestWay_TextField = new KDTextField();
        kdtEntrys_adjustInterestWay_TextField.setName("kdtEntrys_adjustInterestWay_TextField");
        kdtEntrys_adjustInterestWay_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_adjustInterestWay_CellEditor = new KDTDefaultCellEditor(kdtEntrys_adjustInterestWay_TextField);
        this.kdtEntrys.getColumn("adjustInterestWay").setEditor(kdtEntrys_adjustInterestWay_CellEditor);
        KDTextField kdtEntrys_adjustInterestTime_TextField = new KDTextField();
        kdtEntrys_adjustInterestTime_TextField.setName("kdtEntrys_adjustInterestTime_TextField");
        kdtEntrys_adjustInterestTime_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_adjustInterestTime_CellEditor = new KDTDefaultCellEditor(kdtEntrys_adjustInterestTime_TextField);
        this.kdtEntrys.getColumn("adjustInterestTime").setEditor(kdtEntrys_adjustInterestTime_CellEditor);
        KDFormattedTextField kdtEntrys_interestRate_TextField = new KDFormattedTextField();
        kdtEntrys_interestRate_TextField.setName("kdtEntrys_interestRate_TextField");
        kdtEntrys_interestRate_TextField.setVisible(true);
        kdtEntrys_interestRate_TextField.setEditable(true);
        kdtEntrys_interestRate_TextField.setHorizontalAlignment(2);
        kdtEntrys_interestRate_TextField.setDataType(1);
        	kdtEntrys_interestRate_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E22"));
        	kdtEntrys_interestRate_TextField.setMaximumValue(new java.math.BigDecimal("1.0E22"));
        kdtEntrys_interestRate_TextField.setPrecision(6);
        KDTDefaultCellEditor kdtEntrys_interestRate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_interestRate_TextField);
        this.kdtEntrys.getColumn("interestRate").setEditor(kdtEntrys_interestRate_CellEditor);
        KDFormattedTextField kdtEntrys_amountAdj_TextField = new KDFormattedTextField();
        kdtEntrys_amountAdj_TextField.setName("kdtEntrys_amountAdj_TextField");
        kdtEntrys_amountAdj_TextField.setVisible(true);
        kdtEntrys_amountAdj_TextField.setEditable(true);
        kdtEntrys_amountAdj_TextField.setHorizontalAlignment(2);
        kdtEntrys_amountAdj_TextField.setDataType(1);
        	kdtEntrys_amountAdj_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E22"));
        	kdtEntrys_amountAdj_TextField.setMaximumValue(new java.math.BigDecimal("1.0E22"));
        kdtEntrys_amountAdj_TextField.setPrecision(6);
        KDTDefaultCellEditor kdtEntrys_amountAdj_CellEditor = new KDTDefaultCellEditor(kdtEntrys_amountAdj_TextField);
        this.kdtEntrys.getColumn("amountAdj").setEditor(kdtEntrys_amountAdj_CellEditor);
        KDFormattedTextField kdtEntrys_ratioAdj_TextField = new KDFormattedTextField();
        kdtEntrys_ratioAdj_TextField.setName("kdtEntrys_ratioAdj_TextField");
        kdtEntrys_ratioAdj_TextField.setVisible(true);
        kdtEntrys_ratioAdj_TextField.setEditable(true);
        kdtEntrys_ratioAdj_TextField.setHorizontalAlignment(2);
        kdtEntrys_ratioAdj_TextField.setDataType(1);
        	kdtEntrys_ratioAdj_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E22"));
        	kdtEntrys_ratioAdj_TextField.setMaximumValue(new java.math.BigDecimal("1.0E22"));
        kdtEntrys_ratioAdj_TextField.setPrecision(6);
        KDTDefaultCellEditor kdtEntrys_ratioAdj_CellEditor = new KDTDefaultCellEditor(kdtEntrys_ratioAdj_TextField);
        this.kdtEntrys.getColumn("ratioAdj").setEditor(kdtEntrys_ratioAdj_CellEditor);
        // kdtBasicEntry
		String kdtBasicEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"recPay\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"costType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"revObject\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"taxRate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"planDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"planAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{recPay}</t:Cell><t:Cell>$Resource{costType}</t:Cell><t:Cell>$Resource{revObject}</t:Cell><t:Cell>$Resource{taxRate}</t:Cell><t:Cell>$Resource{planDate}</t:Cell><t:Cell>$Resource{planAmount}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtBasicEntry.setFormatXml(resHelper.translateString("kdtBasicEntry",kdtBasicEntryStrXML));

                this.kdtBasicEntry.putBindContents("editData",new String[] {"seq","recPay","costType","revObject","taxRate","planDate","planAmount"});


        this.kdtBasicEntry.checkParsed();
        KDComboBox kdtBasicEntry_recPay_ComboBox = new KDComboBox();
        kdtBasicEntry_recPay_ComboBox.setName("kdtBasicEntry_recPay_ComboBox");
        kdtBasicEntry_recPay_ComboBox.setVisible(true);
        kdtBasicEntry_recPay_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.RevDirectionEnum").toArray());
        KDTDefaultCellEditor kdtBasicEntry_recPay_CellEditor = new KDTDefaultCellEditor(kdtBasicEntry_recPay_ComboBox);
        this.kdtBasicEntry.getColumn("recPay").setEditor(kdtBasicEntry_recPay_CellEditor);
        KDComboBox kdtBasicEntry_costType_ComboBox = new KDComboBox();
        kdtBasicEntry_costType_ComboBox.setName("kdtBasicEntry_costType_ComboBox");
        kdtBasicEntry_costType_ComboBox.setVisible(true);
        kdtBasicEntry_costType_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.PaymentTypeEnum").toArray());
        KDTDefaultCellEditor kdtBasicEntry_costType_CellEditor = new KDTDefaultCellEditor(kdtBasicEntry_costType_ComboBox);
        this.kdtBasicEntry.getColumn("costType").setEditor(kdtBasicEntry_costType_CellEditor);
        final KDBizPromptBox kdtBasicEntry_revObject_PromptBox = new KDBizPromptBox();
        kdtBasicEntry_revObject_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierDefaultQuery");
        kdtBasicEntry_revObject_PromptBox.setVisible(true);
        kdtBasicEntry_revObject_PromptBox.setEditable(true);
        kdtBasicEntry_revObject_PromptBox.setDisplayFormat("$number$");
        kdtBasicEntry_revObject_PromptBox.setEditFormat("$number$");
        kdtBasicEntry_revObject_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtBasicEntry_revObject_CellEditor = new KDTDefaultCellEditor(kdtBasicEntry_revObject_PromptBox);
        this.kdtBasicEntry.getColumn("revObject").setEditor(kdtBasicEntry_revObject_CellEditor);
        ObjectValueRender kdtBasicEntry_revObject_OVR = new ObjectValueRender();
        kdtBasicEntry_revObject_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtBasicEntry.getColumn("revObject").setRenderer(kdtBasicEntry_revObject_OVR);
        KDFormattedTextField kdtBasicEntry_taxRate_TextField = new KDFormattedTextField();
        kdtBasicEntry_taxRate_TextField.setName("kdtBasicEntry_taxRate_TextField");
        kdtBasicEntry_taxRate_TextField.setVisible(true);
        kdtBasicEntry_taxRate_TextField.setEditable(true);
        kdtBasicEntry_taxRate_TextField.setHorizontalAlignment(2);
        kdtBasicEntry_taxRate_TextField.setDataType(1);
        	kdtBasicEntry_taxRate_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtBasicEntry_taxRate_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtBasicEntry_taxRate_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtBasicEntry_taxRate_CellEditor = new KDTDefaultCellEditor(kdtBasicEntry_taxRate_TextField);
        this.kdtBasicEntry.getColumn("taxRate").setEditor(kdtBasicEntry_taxRate_CellEditor);
        KDDatePicker kdtBasicEntry_planDate_DatePicker = new KDDatePicker();
        kdtBasicEntry_planDate_DatePicker.setName("kdtBasicEntry_planDate_DatePicker");
        kdtBasicEntry_planDate_DatePicker.setVisible(true);
        kdtBasicEntry_planDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtBasicEntry_planDate_CellEditor = new KDTDefaultCellEditor(kdtBasicEntry_planDate_DatePicker);
        this.kdtBasicEntry.getColumn("planDate").setEditor(kdtBasicEntry_planDate_CellEditor);
        KDFormattedTextField kdtBasicEntry_planAmount_TextField = new KDFormattedTextField();
        kdtBasicEntry_planAmount_TextField.setName("kdtBasicEntry_planAmount_TextField");
        kdtBasicEntry_planAmount_TextField.setVisible(true);
        kdtBasicEntry_planAmount_TextField.setEditable(true);
        kdtBasicEntry_planAmount_TextField.setHorizontalAlignment(2);
        kdtBasicEntry_planAmount_TextField.setDataType(1);
        	kdtBasicEntry_planAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtBasicEntry_planAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtBasicEntry_planAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtBasicEntry_planAmount_CellEditor = new KDTDefaultCellEditor(kdtBasicEntry_planAmount_TextField);
        this.kdtBasicEntry.getColumn("planAmount").setEditor(kdtBasicEntry_planAmount_CellEditor);
        // kdtRevCalEntry
		String kdtRevCalEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"period\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"noTaxInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"noTaxHandFee\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"noTaxConsultFee\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"noTaxAccrualBud\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{period}</t:Cell><t:Cell>$Resource{noTaxInterest}</t:Cell><t:Cell>$Resource{noTaxHandFee}</t:Cell><t:Cell>$Resource{noTaxConsultFee}</t:Cell><t:Cell>$Resource{noTaxAccrualBud}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtRevCalEntry.setFormatXml(resHelper.translateString("kdtRevCalEntry",kdtRevCalEntryStrXML));

                this.kdtRevCalEntry.putBindContents("editData",new String[] {"seq","period","noTaxInterest","noTaxHandFee","noTaxConsultFee","noTaxAccrualBud"});


        this.kdtRevCalEntry.checkParsed();
        final KDBizPromptBox kdtRevCalEntry_period_PromptBox = new KDBizPromptBox();
        kdtRevCalEntry_period_PromptBox.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7PeriodQuery");
        kdtRevCalEntry_period_PromptBox.setVisible(true);
        kdtRevCalEntry_period_PromptBox.setEditable(true);
        kdtRevCalEntry_period_PromptBox.setDisplayFormat("$number$");
        kdtRevCalEntry_period_PromptBox.setEditFormat("$number$");
        kdtRevCalEntry_period_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRevCalEntry_period_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_period_PromptBox);
        this.kdtRevCalEntry.getColumn("period").setEditor(kdtRevCalEntry_period_CellEditor);
        ObjectValueRender kdtRevCalEntry_period_OVR = new ObjectValueRender();
        kdtRevCalEntry_period_OVR.setFormat(new BizDataFormat("$periodNumber$"));
        this.kdtRevCalEntry.getColumn("period").setRenderer(kdtRevCalEntry_period_OVR);
        KDFormattedTextField kdtRevCalEntry_noTaxInterest_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxInterest_TextField.setName("kdtRevCalEntry_noTaxInterest_TextField");
        kdtRevCalEntry_noTaxInterest_TextField.setVisible(true);
        kdtRevCalEntry_noTaxInterest_TextField.setEditable(true);
        kdtRevCalEntry_noTaxInterest_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxInterest_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRevCalEntry_noTaxInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRevCalEntry_noTaxInterest_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxInterest_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxInterest_TextField);
        this.kdtRevCalEntry.getColumn("noTaxInterest").setEditor(kdtRevCalEntry_noTaxInterest_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noTaxHandFee_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxHandFee_TextField.setName("kdtRevCalEntry_noTaxHandFee_TextField");
        kdtRevCalEntry_noTaxHandFee_TextField.setVisible(true);
        kdtRevCalEntry_noTaxHandFee_TextField.setEditable(true);
        kdtRevCalEntry_noTaxHandFee_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxHandFee_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxHandFee_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRevCalEntry_noTaxHandFee_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRevCalEntry_noTaxHandFee_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxHandFee_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxHandFee_TextField);
        this.kdtRevCalEntry.getColumn("noTaxHandFee").setEditor(kdtRevCalEntry_noTaxHandFee_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noTaxConsultFee_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxConsultFee_TextField.setName("kdtRevCalEntry_noTaxConsultFee_TextField");
        kdtRevCalEntry_noTaxConsultFee_TextField.setVisible(true);
        kdtRevCalEntry_noTaxConsultFee_TextField.setEditable(true);
        kdtRevCalEntry_noTaxConsultFee_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxConsultFee_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxConsultFee_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRevCalEntry_noTaxConsultFee_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRevCalEntry_noTaxConsultFee_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxConsultFee_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxConsultFee_TextField);
        this.kdtRevCalEntry.getColumn("noTaxConsultFee").setEditor(kdtRevCalEntry_noTaxConsultFee_CellEditor);
        KDFormattedTextField kdtRevCalEntry_noTaxAccrualBud_TextField = new KDFormattedTextField();
        kdtRevCalEntry_noTaxAccrualBud_TextField.setName("kdtRevCalEntry_noTaxAccrualBud_TextField");
        kdtRevCalEntry_noTaxAccrualBud_TextField.setVisible(true);
        kdtRevCalEntry_noTaxAccrualBud_TextField.setEditable(true);
        kdtRevCalEntry_noTaxAccrualBud_TextField.setHorizontalAlignment(2);
        kdtRevCalEntry_noTaxAccrualBud_TextField.setDataType(1);
        	kdtRevCalEntry_noTaxAccrualBud_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtRevCalEntry_noTaxAccrualBud_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtRevCalEntry_noTaxAccrualBud_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtRevCalEntry_noTaxAccrualBud_CellEditor = new KDTDefaultCellEditor(kdtRevCalEntry_noTaxAccrualBud_TextField);
        this.kdtRevCalEntry.getColumn("noTaxAccrualBud").setEditor(kdtRevCalEntry_noTaxAccrualBud_CellEditor);
        // panelBase
        // panelSub
        // invDateils
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contsupplier		
        this.contsupplier.setBoundLabelText(resHelper.getString("contsupplier.boundLabelText"));		
        this.contsupplier.setBoundLabelLength(100);		
        this.contsupplier.setBoundLabelUnderline(true);		
        this.contsupplier.setVisible(true);
        // contdepart		
        this.contdepart.setBoundLabelText(resHelper.getString("contdepart.boundLabelText"));		
        this.contdepart.setBoundLabelLength(100);		
        this.contdepart.setBoundLabelUnderline(true);		
        this.contdepart.setVisible(true);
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
        this.contotherAmount.setBoundLabelLength(100);		
        this.contotherAmount.setBoundLabelUnderline(true);		
        this.contotherAmount.setVisible(true);
        // conttotalRent		
        this.conttotalRent.setBoundLabelText(resHelper.getString("conttotalRent.boundLabelText"));		
        this.conttotalRent.setBoundLabelLength(100);		
        this.conttotalRent.setBoundLabelUnderline(true);		
        this.conttotalRent.setVisible(true);
        // conttotalInterest		
        this.conttotalInterest.setBoundLabelText(resHelper.getString("conttotalInterest.boundLabelText"));		
        this.conttotalInterest.setBoundLabelLength(100);		
        this.conttotalInterest.setBoundLabelUnderline(true);		
        this.conttotalInterest.setVisible(true);
        // conttotalInterestNoTax		
        this.conttotalInterestNoTax.setBoundLabelText(resHelper.getString("conttotalInterestNoTax.boundLabelText"));		
        this.conttotalInterestNoTax.setBoundLabelLength(100);		
        this.conttotalInterestNoTax.setBoundLabelUnderline(true);		
        this.conttotalInterestNoTax.setVisible(true);
        // conttenant		
        this.conttenant.setBoundLabelText(resHelper.getString("conttenant.boundLabelText"));		
        this.conttenant.setBoundLabelLength(100);		
        this.conttenant.setBoundLabelUnderline(true);		
        this.conttenant.setVisible(true);
        // contnetfinancing		
        this.contnetfinancing.setBoundLabelText(resHelper.getString("contnetfinancing.boundLabelText"));		
        this.contnetfinancing.setBoundLabelLength(100);		
        this.contnetfinancing.setBoundLabelUnderline(true);		
        this.contnetfinancing.setVisible(true);
        // contrebate		
        this.contrebate.setBoundLabelText(resHelper.getString("contrebate.boundLabelText"));		
        this.contrebate.setBoundLabelLength(100);		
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
        this.continitialPayment.setBoundLabelLength(100);		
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
        this.contendDate.setBoundLabelLength(100);		
        this.contendDate.setBoundLabelUnderline(true);		
        this.contendDate.setVisible(true);
        // contstartDate		
        this.contstartDate.setBoundLabelText(resHelper.getString("contstartDate.boundLabelText"));		
        this.contstartDate.setBoundLabelLength(100);		
        this.contstartDate.setBoundLabelUnderline(true);		
        this.contstartDate.setVisible(true);
        // contexportDate		
        this.contexportDate.setBoundLabelText(resHelper.getString("contexportDate.boundLabelText"));		
        this.contexportDate.setBoundLabelLength(100);		
        this.contexportDate.setBoundLabelUnderline(true);		
        this.contexportDate.setVisible(true);
        // contpublishDate		
        this.contpublishDate.setBoundLabelText(resHelper.getString("contpublishDate.boundLabelText"));		
        this.contpublishDate.setBoundLabelLength(100);		
        this.contpublishDate.setBoundLabelUnderline(true);		
        this.contpublishDate.setVisible(true);
        // contpackageDate		
        this.contpackageDate.setBoundLabelText(resHelper.getString("contpackageDate.boundLabelText"));		
        this.contpackageDate.setBoundLabelLength(100);		
        this.contpackageDate.setBoundLabelUnderline(true);		
        this.contpackageDate.setVisible(true);
        // contpackage		
        this.contpackage.setBoundLabelText(resHelper.getString("contpackage.boundLabelText"));		
        this.contpackage.setBoundLabelLength(100);		
        this.contpackage.setBoundLabelUnderline(true);		
        this.contpackage.setVisible(true);
        // continterestState		
        this.continterestState.setBoundLabelText(resHelper.getString("continterestState.boundLabelText"));		
        this.continterestState.setBoundLabelLength(100);		
        this.continterestState.setBoundLabelUnderline(true);		
        this.continterestState.setVisible(true);
        // contbizType		
        this.contbizType.setBoundLabelText(resHelper.getString("contbizType.boundLabelText"));		
        this.contbizType.setBoundLabelLength(100);		
        this.contbizType.setBoundLabelUnderline(true);		
        this.contbizType.setVisible(true);
        // contstatus		
        this.contstatus.setBoundLabelText(resHelper.getString("contstatus.boundLabelText"));		
        this.contstatus.setBoundLabelLength(100);		
        this.contstatus.setBoundLabelUnderline(true);		
        this.contstatus.setVisible(true);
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
        this.contpremiumOut.setBoundLabelLength(100);		
        this.contpremiumOut.setBoundLabelUnderline(true);		
        this.contpremiumOut.setVisible(true);
        // contadjustInterestWay		
        this.contadjustInterestWay.setBoundLabelText(resHelper.getString("contadjustInterestWay.boundLabelText"));		
        this.contadjustInterestWay.setBoundLabelLength(100);		
        this.contadjustInterestWay.setBoundLabelUnderline(true);		
        this.contadjustInterestWay.setVisible(true);
        // contadjustInterestTime		
        this.contadjustInterestTime.setBoundLabelText(resHelper.getString("contadjustInterestTime.boundLabelText"));		
        this.contadjustInterestTime.setBoundLabelLength(100);		
        this.contadjustInterestTime.setBoundLabelUnderline(true);		
        this.contadjustInterestTime.setVisible(true);
        // contIRR		
        this.contIRR.setBoundLabelText(resHelper.getString("contIRR.boundLabelText"));		
        this.contIRR.setBoundLabelLength(100);		
        this.contIRR.setBoundLabelUnderline(true);		
        this.contIRR.setVisible(true);
        // contXIRR		
        this.contXIRR.setBoundLabelText(resHelper.getString("contXIRR.boundLabelText"));		
        this.contXIRR.setBoundLabelLength(100);		
        this.contXIRR.setBoundLabelUnderline(true);		
        this.contXIRR.setVisible(true);
        // continterestRate		
        this.continterestRate.setBoundLabelText(resHelper.getString("continterestRate.boundLabelText"));		
        this.continterestRate.setBoundLabelLength(100);		
        this.continterestRate.setBoundLabelUnderline(true);		
        this.continterestRate.setVisible(true);
        // chkisNotShare		
        this.chkisNotShare.setText(resHelper.getString("chkisNotShare.text"));		
        this.chkisNotShare.setVisible(false);		
        this.chkisNotShare.setHorizontalAlignment(2);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$number$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // prmtsupplier		
        this.prmtsupplier.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.PSupplierQuery");		
        this.prmtsupplier.setEditable(true);		
        this.prmtsupplier.setDisplayFormat("$name$");		
        this.prmtsupplier.setEditFormat("$number$");		
        this.prmtsupplier.setCommitFormat("$number$");		
        this.prmtsupplier.setRequired(false);
        // prmtdepart		
        this.prmtdepart.setQueryInfo("com.kingdee.eas.basedata.org.app.AdminItemQuery");		
        this.prmtdepart.setEditable(true);		
        this.prmtdepart.setDisplayFormat("$name$");		
        this.prmtdepart.setEditFormat("$number$");		
        this.prmtdepart.setCommitFormat("$number$");		
        this.prmtdepart.setRequired(false);
        // txtNumber		
        this.txtNumber.setMaxLength(80);		
        this.txtNumber.setEnabled(true);		
        this.txtNumber.setHorizontalAlignment(2);		
        this.txtNumber.setRequired(false);		
        this.txtNumber.setForeground(new java.awt.Color(0,0,0));
        // pkBizDate		
        this.pkBizDate.setEnabled(true);		
        this.pkBizDate.setRequired(false);		
        this.pkBizDate.setForeground(new java.awt.Color(0,0,0));
        // txtotherAmount		
        this.txtotherAmount.setHorizontalAlignment(2);		
        this.txtotherAmount.setDataType(1);		
        this.txtotherAmount.setSupportedEmpty(true);		
        this.txtotherAmount.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherAmount.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherAmount.setPrecision(2);		
        this.txtotherAmount.setRequired(false);
        // txttotalRent		
        this.txttotalRent.setHorizontalAlignment(2);		
        this.txttotalRent.setDataType(1);		
        this.txttotalRent.setSupportedEmpty(true);		
        this.txttotalRent.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalRent.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalRent.setPrecision(2);		
        this.txttotalRent.setRequired(false);
        // txttotalInterest		
        this.txttotalInterest.setHorizontalAlignment(2);		
        this.txttotalInterest.setDataType(1);		
        this.txttotalInterest.setSupportedEmpty(true);		
        this.txttotalInterest.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalInterest.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalInterest.setPrecision(2);		
        this.txttotalInterest.setRequired(false);
        // txttotalInterestNoTax		
        this.txttotalInterestNoTax.setHorizontalAlignment(2);		
        this.txttotalInterestNoTax.setDataType(1);		
        this.txttotalInterestNoTax.setSupportedEmpty(true);		
        this.txttotalInterestNoTax.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalInterestNoTax.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalInterestNoTax.setPrecision(2);		
        this.txttotalInterestNoTax.setRequired(false);
        // prmttenant		
        this.prmttenant.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");		
        this.prmttenant.setEditable(true);		
        this.prmttenant.setDisplayFormat("$name$");		
        this.prmttenant.setEditFormat("$number$");		
        this.prmttenant.setCommitFormat("$number$");		
        this.prmttenant.setRequired(false);
        // txtnetfinancing		
        this.txtnetfinancing.setHorizontalAlignment(2);		
        this.txtnetfinancing.setDataType(1);		
        this.txtnetfinancing.setSupportedEmpty(true);		
        this.txtnetfinancing.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtnetfinancing.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtnetfinancing.setPrecision(2);		
        this.txtnetfinancing.setRequired(false);
        // txtrebate		
        this.txtrebate.setHorizontalAlignment(2);		
        this.txtrebate.setDataType(1);		
        this.txtrebate.setSupportedEmpty(true);		
        this.txtrebate.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtrebate.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtrebate.setPrecision(2);		
        this.txtrebate.setRequired(false);
        // txtcharge		
        this.txtcharge.setHorizontalAlignment(2);		
        this.txtcharge.setDataType(1);		
        this.txtcharge.setSupportedEmpty(true);		
        this.txtcharge.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtcharge.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtcharge.setPrecision(2);		
        this.txtcharge.setRequired(false);
        // txtconsult		
        this.txtconsult.setHorizontalAlignment(2);		
        this.txtconsult.setDataType(1);		
        this.txtconsult.setSupportedEmpty(true);		
        this.txtconsult.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtconsult.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtconsult.setPrecision(2);		
        this.txtconsult.setRequired(false);
        // txthirePurchase		
        this.txthirePurchase.setHorizontalAlignment(2);		
        this.txthirePurchase.setDataType(1);		
        this.txthirePurchase.setSupportedEmpty(true);		
        this.txthirePurchase.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txthirePurchase.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txthirePurchase.setPrecision(2);		
        this.txthirePurchase.setRequired(false);
        // txtinitialPayment		
        this.txtinitialPayment.setHorizontalAlignment(2);		
        this.txtinitialPayment.setDataType(1);		
        this.txtinitialPayment.setSupportedEmpty(true);		
        this.txtinitialPayment.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinitialPayment.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinitialPayment.setPrecision(2);		
        this.txtinitialPayment.setRequired(false);
        // txtdeposit		
        this.txtdeposit.setHorizontalAlignment(2);		
        this.txtdeposit.setDataType(1);		
        this.txtdeposit.setSupportedEmpty(true);		
        this.txtdeposit.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtdeposit.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtdeposit.setPrecision(2);		
        this.txtdeposit.setRequired(false);
        // txteuipment		
        this.txteuipment.setHorizontalAlignment(2);		
        this.txteuipment.setDataType(1);		
        this.txteuipment.setSupportedEmpty(true);		
        this.txteuipment.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txteuipment.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txteuipment.setPrecision(2);		
        this.txteuipment.setRequired(false);
        // pkendDate		
        this.pkendDate.setRequired(false);
        // pkstartDate		
        this.pkstartDate.setRequired(false);
        // pkexportDate		
        this.pkexportDate.setRequired(false);
        // pkpublishDate		
        this.pkpublishDate.setRequired(false);
        // pkpackageDate		
        this.pkpackageDate.setRequired(false);
        // txtpackage		
        this.txtpackage.setHorizontalAlignment(2);		
        this.txtpackage.setMaxLength(100);		
        this.txtpackage.setRequired(false);
        // interestState		
        this.interestState.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.interestState").toArray());		
        this.interestState.setRequired(false);
        // prmtbizType		
        this.prmtbizType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenantBizTypeQuery");		
        this.prmtbizType.setEditable(true);		
        this.prmtbizType.setDisplayFormat("$name$");		
        this.prmtbizType.setEditFormat("$number$");		
        this.prmtbizType.setCommitFormat("$number$");		
        this.prmtbizType.setRequired(false);
        // status		
        this.status.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.tenantStatus").toArray());		
        this.status.setRequired(false);
        // txteleasingId		
        this.txteleasingId.setVisible(false);		
        this.txteleasingId.setHorizontalAlignment(2);		
        this.txteleasingId.setMaxLength(100);		
        this.txteleasingId.setRequired(false);
        // txtpremiumIn		
        this.txtpremiumIn.setHorizontalAlignment(2);		
        this.txtpremiumIn.setDataType(1);		
        this.txtpremiumIn.setSupportedEmpty(true);		
        this.txtpremiumIn.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtpremiumIn.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtpremiumIn.setPrecision(2);		
        this.txtpremiumIn.setRequired(false);
        // txtpremiumOut		
        this.txtpremiumOut.setHorizontalAlignment(2);		
        this.txtpremiumOut.setDataType(1);		
        this.txtpremiumOut.setSupportedEmpty(true);		
        this.txtpremiumOut.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtpremiumOut.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtpremiumOut.setPrecision(2);		
        this.txtpremiumOut.setRequired(false);
        // txtadjustInterestWay		
        this.txtadjustInterestWay.setVisible(true);		
        this.txtadjustInterestWay.setHorizontalAlignment(2);		
        this.txtadjustInterestWay.setMaxLength(100);		
        this.txtadjustInterestWay.setRequired(false);
        // txtadjustInterestTime		
        this.txtadjustInterestTime.setVisible(true);		
        this.txtadjustInterestTime.setHorizontalAlignment(2);		
        this.txtadjustInterestTime.setMaxLength(100);		
        this.txtadjustInterestTime.setRequired(false);
        // txtIRR		
        this.txtIRR.setVisible(true);		
        this.txtIRR.setHorizontalAlignment(2);		
        this.txtIRR.setDataType(1);		
        this.txtIRR.setSupportedEmpty(true);		
        this.txtIRR.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtIRR.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtIRR.setPrecision(6);		
        this.txtIRR.setRequired(false);
        // txtXIRR		
        this.txtXIRR.setVisible(true);		
        this.txtXIRR.setHorizontalAlignment(2);		
        this.txtXIRR.setDataType(1);		
        this.txtXIRR.setSupportedEmpty(true);		
        this.txtXIRR.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtXIRR.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtXIRR.setPrecision(6);		
        this.txtXIRR.setRequired(false);
        // txtinterestRate		
        this.txtinterestRate.setVisible(true);		
        this.txtinterestRate.setHorizontalAlignment(2);		
        this.txtinterestRate.setDataType(1);		
        this.txtinterestRate.setSupportedEmpty(true);		
        this.txtinterestRate.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtinterestRate.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtinterestRate.setPrecision(6);		
        this.txtinterestRate.setRequired(false);
        // contname		
        this.contname.setBoundLabelText(resHelper.getString("contname.boundLabelText"));		
        this.contname.setBoundLabelLength(100);		
        this.contname.setBoundLabelUnderline(true);		
        this.contname.setVisible(true);
        // contprojectNum		
        this.contprojectNum.setBoundLabelText(resHelper.getString("contprojectNum.boundLabelText"));		
        this.contprojectNum.setBoundLabelLength(100);		
        this.contprojectNum.setBoundLabelUnderline(true);		
        this.contprojectNum.setVisible(false);
        // chkisImport		
        this.chkisImport.setText(resHelper.getString("chkisImport.text"));		
        this.chkisImport.setHorizontalAlignment(2);
        // contdepartment		
        this.contdepartment.setBoundLabelText(resHelper.getString("contdepartment.boundLabelText"));		
        this.contdepartment.setBoundLabelLength(100);		
        this.contdepartment.setBoundLabelUnderline(true);		
        this.contdepartment.setVisible(true);
        // contsubDepartment		
        this.contsubDepartment.setBoundLabelText(resHelper.getString("contsubDepartment.boundLabelText"));		
        this.contsubDepartment.setBoundLabelLength(100);		
        this.contsubDepartment.setBoundLabelUnderline(true);		
        this.contsubDepartment.setVisible(true);
        // contalsoRentInt		
        this.contalsoRentInt.setBoundLabelText(resHelper.getString("contalsoRentInt.boundLabelText"));		
        this.contalsoRentInt.setBoundLabelLength(100);		
        this.contalsoRentInt.setBoundLabelUnderline(true);		
        this.contalsoRentInt.setVisible(true);
        // contInvestment		
        this.contInvestment.setBoundLabelText(resHelper.getString("contInvestment.boundLabelText"));		
        this.contInvestment.setBoundLabelLength(100);		
        this.contInvestment.setBoundLabelUnderline(true);		
        this.contInvestment.setVisible(true);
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
        // chkisCheck		
        this.chkisCheck.setText(resHelper.getString("chkisCheck.text"));		
        this.chkisCheck.setHorizontalAlignment(2);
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
        // contproject		
        this.contproject.setBoundLabelText(resHelper.getString("contproject.boundLabelText"));		
        this.contproject.setBoundLabelLength(100);		
        this.contproject.setBoundLabelUnderline(true);		
        this.contproject.setVisible(true);
        // contsourceSys		
        this.contsourceSys.setBoundLabelText(resHelper.getString("contsourceSys.boundLabelText"));		
        this.contsourceSys.setBoundLabelLength(100);		
        this.contsourceSys.setBoundLabelUnderline(true);		
        this.contsourceSys.setVisible(false);
        // txtname		
        this.txtname.setHorizontalAlignment(2);		
        this.txtname.setMaxLength(100);		
        this.txtname.setRequired(false);
        // txtprojectNum		
        this.txtprojectNum.setHorizontalAlignment(2);		
        this.txtprojectNum.setMaxLength(100);		
        this.txtprojectNum.setRequired(false);		
        this.txtprojectNum.setVisible(false);
        // prmtdepartment		
        this.prmtdepartment.setQueryInfo("com.kingdee.eas.basedata.org.app.AdminItemQuery");		
        this.prmtdepartment.setEditable(true);		
        this.prmtdepartment.setDisplayFormat("$name$");		
        this.prmtdepartment.setEditFormat("$number$");		
        this.prmtdepartment.setCommitFormat("$number$");		
        this.prmtdepartment.setRequired(false);
        // prmtsubDepartment		
        this.prmtsubDepartment.setQueryInfo("com.kingdee.eas.basedata.org.app.AdminItemQuery");		
        this.prmtsubDepartment.setEditable(true);		
        this.prmtsubDepartment.setDisplayFormat("$name$");		
        this.prmtsubDepartment.setEditFormat("$number$");		
        this.prmtsubDepartment.setCommitFormat("$number$");		
        this.prmtsubDepartment.setRequired(false);
        // txtalsoRentInt		
        this.txtalsoRentInt.setHorizontalAlignment(2);		
        this.txtalsoRentInt.setDataType(1);		
        this.txtalsoRentInt.setSupportedEmpty(true);		
        this.txtalsoRentInt.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtalsoRentInt.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtalsoRentInt.setPrecision(10);		
        this.txtalsoRentInt.setRequired(false);
        // txtInvestment		
        this.txtInvestment.setHorizontalAlignment(2);		
        this.txtInvestment.setDataType(1);		
        this.txtInvestment.setSupportedEmpty(true);		
        this.txtInvestment.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtInvestment.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtInvestment.setPrecision(2);		
        this.txtInvestment.setRequired(false);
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
        // txtversion		
        this.txtversion.setHorizontalAlignment(2);		
        this.txtversion.setDataType(1);		
        this.txtversion.setSupportedEmpty(true);		
        this.txtversion.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtversion.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtversion.setPrecision(10);		
        this.txtversion.setRequired(false);
        // prmtproject		
        this.prmtproject.setQueryInfo("com.kingdee.eas.basedata.master.auxacct.app.GeneralAsstActTypeQuery");		
        this.prmtproject.setEditable(true);		
        this.prmtproject.setDisplayFormat("$name$");		
        this.prmtproject.setEditFormat("$number$");		
        this.prmtproject.setCommitFormat("$number$");		
        this.prmtproject.setRequired(false);
        // txtsourceSys		
        this.txtsourceSys.setVisible(false);		
        this.txtsourceSys.setHorizontalAlignment(2);		
        this.txtsourceSys.setMaxLength(100);		
        this.txtsourceSys.setRequired(false);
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
        // invType		
        this.invType.addItems(EnumUtils.getEnumList("com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum").toArray());		
        this.invType.setRequired(false);
        // txtaddress		
        this.txtaddress.setHorizontalAlignment(2);		
        this.txtaddress.setMaxLength(100);		
        this.txtaddress.setRequired(false);
        // txttaxCoding		
        this.txttaxCoding.setHorizontalAlignment(2);		
        this.txttaxCoding.setMaxLength(100);		
        this.txttaxCoding.setRequired(false);
        // txtopenBank		
        this.txtopenBank.setHorizontalAlignment(2);		
        this.txtopenBank.setMaxLength(100);		
        this.txtopenBank.setRequired(false);
        // txtcardBank		
        this.txtcardBank.setHorizontalAlignment(2);		
        this.txtcardBank.setMaxLength(100);		
        this.txtcardBank.setRequired(false);
        // txttelephone		
        this.txttelephone.setHorizontalAlignment(2);		
        this.txttelephone.setMaxLength(100);		
        this.txttelephone.setRequired(false);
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
        // kDIncomeCount		
        this.kDIncomeCount.setText(resHelper.getString("kDIncomeCount.text"));
        // kDRentChange		
        this.kDRentChange.setText(resHelper.getString("kDRentChange.text"));
        // kDCreateVoucher		
        this.kDCreateVoucher.setText(resHelper.getString("kDCreateVoucher.text"));
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtpremiumIn,txtpremiumOut,kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txtNumber,prmtcompany,prmtdepart,prmttenant,prmtsupplier,pkstartDate,pkendDate,txteuipment,txtdeposit,txtinitialPayment,txthirePurchase,txtnetfinancing,txtcharge,txtconsult,txtrebate,txtotherAmount,txttotalRent,txttotalInterest,txttotalInterestNoTax,txtpackage,pkpackageDate,pkpublishDate,pkexportDate,txtexportRate,interestState,prmtbizType,status,txtname,txtprojectNum,prmtproject,chkisImport,prmtdepartment,prmtsubDepartment,txtalsoRentInt,txtInvestment,txtindustryG1,txtversion,chkisLast,chkisCheck,txtindustryG3,txtindustryG2,txtpayType,txteleasingId,txtsourceSys,invType,txtopenBank,txtaddress,txttaxCoding,txtcardBank,txttelephone,kdtOtherEntrys,kdtCashEntry,txtadjustInterestWay,txtadjustInterestTime,txtIRR,txtXIRR,txtinterestRate,chkisNotShare}));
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
        contCreator.setBounds(new Rectangle(351, 562, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(351, 562, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contCreateTime.setBounds(new Rectangle(729, 562, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(729, 562, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateUser.setBounds(new Rectangle(351, 593, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(351, 593, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateTime.setBounds(new Rectangle(729, 593, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(729, 593, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contAuditor.setBounds(new Rectangle(13, 562, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(13, 562, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        panelEntrys.setBounds(new Rectangle(16, 320, 1235, 226));
        this.add(panelEntrys, new KDLayout.Constraints(16, 320, 1235, 226, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        tabPanelMain.setBounds(new Rectangle(16, 17, 1234, 287));
        this.add(tabPanelMain, new KDLayout.Constraints(16, 17, 1234, 287, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        contDescription.setBounds(new Rectangle(597, 13, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(597, 13, 270, 19, 0));
        contexportRate.setBounds(new Rectangle(906, 10, 270, 19));
        this.add(contexportRate, new KDLayout.Constraints(906, 10, 270, 19, 0));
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
        panelEntrys.add(RentChangeTab, resHelper.getString("RentChangeTab.constraints"));
        panelEntrys.add(cashTab, resHelper.getString("cashTab.constraints"));
        panelEntrys.add(rentTab, resHelper.getString("rentTab.constraints"));
        panelEntrys.add(basicAssets, resHelper.getString("basicAssets.constraints"));
        panelEntrys.add(revCalTab, resHelper.getString("revCalTab.constraints"));
        //RentChangeTab
        RentChangeTab.setLayout(new KDLayout());
        RentChangeTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1234, 193));        kdtOtherEntrys.setBounds(new Rectangle(6, 7, 1216, 183));
        kdtOtherEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtOtherEntrys,new com.kingdee.eas.custom.bills.ContractsManagerOtherEntryInfo(),null,false);
        RentChangeTab.add(kdtOtherEntrys_detailPanel, new KDLayout.Constraints(6, 7, 1216, 183, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtOtherEntrys_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("changeType","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        //cashTab
        cashTab.setLayout(new KDLayout());
        cashTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1234, 193));        kdtCashEntry.setBounds(new Rectangle(6, 7, 1216, 182));
        kdtCashEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtCashEntry,new com.kingdee.eas.custom.bills.ContractsManagerCashEntryInfo(),null,false);
        cashTab.add(kdtCashEntry_detailPanel, new KDLayout.Constraints(6, 7, 1216, 182, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtCashEntry_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("fundType","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        //rentTab
        rentTab.setLayout(new KDLayout());
        rentTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1234, 193));        kdtEntrys.setBounds(new Rectangle(0, 4, 1227, 186));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.bills.ContractsManagerEntryInfo(),null,false);
        rentTab.add(kdtEntrys_detailPanel, new KDLayout.Constraints(0, 4, 1227, 186, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        //basicAssets
        basicAssets.setLayout(new KDLayout());
        basicAssets.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1234, 193));        kdtBasicEntry.setBounds(new Rectangle(2, 2, 1224, 187));
        kdtBasicEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtBasicEntry,new com.kingdee.eas.custom.bills.ContractsManagerBasicEntryInfo(),null,false);
        basicAssets.add(kdtBasicEntry_detailPanel, new KDLayout.Constraints(2, 2, 1224, 187, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtBasicEntry_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("recPay","1");
vo.put("costType","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        //revCalTab
        revCalTab.setLayout(null);        kdtRevCalEntry.setBounds(new Rectangle(1, 1, 1226, 191));
        kdtRevCalEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtRevCalEntry,new com.kingdee.eas.custom.bills.ContractsManagerRevCalEntryInfo(),null,false);
        revCalTab.add(kdtRevCalEntry_detailPanel, null);
        //tabPanelMain
        tabPanelMain.add(panelBase, resHelper.getString("panelBase.constraints"));
        tabPanelMain.add(panelSub, resHelper.getString("panelSub.constraints"));
        tabPanelMain.add(invDateils, resHelper.getString("invDateils.constraints"));
        //panelBase
        panelBase.setLayout(new KDLayout());
        panelBase.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1233, 254));        contcompany.setBounds(new Rectangle(26, 8, 270, 19));
        panelBase.add(contcompany, new KDLayout.Constraints(26, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsupplier.setBounds(new Rectangle(935, 34, 270, 19));
        panelBase.add(contsupplier, new KDLayout.Constraints(935, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contdepart.setBounds(new Rectangle(329, 8, 270, 19));
        panelBase.add(contdepart, new KDLayout.Constraints(329, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contNumber.setBounds(new Rectangle(329, 34, 270, 19));
        panelBase.add(contNumber, new KDLayout.Constraints(329, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(632, 190, 270, 19));
        panelBase.add(contBizDate, new KDLayout.Constraints(632, 190, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherAmount.setBounds(new Rectangle(935, 164, 270, 19));
        panelBase.add(contotherAmount, new KDLayout.Constraints(935, 164, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttotalRent.setBounds(new Rectangle(329, 86, 270, 19));
        panelBase.add(conttotalRent, new KDLayout.Constraints(329, 86, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalInterest.setBounds(new Rectangle(632, 86, 270, 19));
        panelBase.add(conttotalInterest, new KDLayout.Constraints(632, 86, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalInterestNoTax.setBounds(new Rectangle(935, 86, 270, 19));
        panelBase.add(conttotalInterestNoTax, new KDLayout.Constraints(935, 86, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttenant.setBounds(new Rectangle(632, 34, 270, 19));
        panelBase.add(conttenant, new KDLayout.Constraints(632, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contnetfinancing.setBounds(new Rectangle(935, 112, 270, 19));
        panelBase.add(contnetfinancing, new KDLayout.Constraints(935, 112, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contrebate.setBounds(new Rectangle(935, 138, 270, 19));
        panelBase.add(contrebate, new KDLayout.Constraints(935, 138, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcharge.setBounds(new Rectangle(26, 138, 270, 19));
        panelBase.add(contcharge, new KDLayout.Constraints(26, 138, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contconsult.setBounds(new Rectangle(329, 138, 270, 19));
        panelBase.add(contconsult, new KDLayout.Constraints(329, 138, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conthirePurchase.setBounds(new Rectangle(632, 112, 270, 19));
        panelBase.add(conthirePurchase, new KDLayout.Constraints(632, 112, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continitialPayment.setBounds(new Rectangle(329, 112, 270, 19));
        panelBase.add(continitialPayment, new KDLayout.Constraints(329, 112, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdeposit.setBounds(new Rectangle(26, 112, 270, 19));
        panelBase.add(contdeposit, new KDLayout.Constraints(26, 112, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conteuipment.setBounds(new Rectangle(26, 86, 270, 19));
        panelBase.add(conteuipment, new KDLayout.Constraints(26, 86, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contendDate.setBounds(new Rectangle(632, 60, 270, 19));
        panelBase.add(contendDate, new KDLayout.Constraints(632, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDate.setBounds(new Rectangle(329, 60, 270, 19));
        panelBase.add(contstartDate, new KDLayout.Constraints(329, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contexportDate.setBounds(new Rectangle(632, 217, 270, 19));
        panelBase.add(contexportDate, new KDLayout.Constraints(632, 217, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpublishDate.setBounds(new Rectangle(329, 217, 270, 19));
        panelBase.add(contpublishDate, new KDLayout.Constraints(329, 217, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpackageDate.setBounds(new Rectangle(26, 217, 270, 19));
        panelBase.add(contpackageDate, new KDLayout.Constraints(26, 217, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpackage.setBounds(new Rectangle(26, 190, 270, 19));
        panelBase.add(contpackage, new KDLayout.Constraints(26, 190, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continterestState.setBounds(new Rectangle(935, 60, 270, 19));
        panelBase.add(continterestState, new KDLayout.Constraints(935, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contbizType.setBounds(new Rectangle(26, 34, 270, 19));
        panelBase.add(contbizType, new KDLayout.Constraints(26, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstatus.setBounds(new Rectangle(26, 60, 270, 19));
        panelBase.add(contstatus, new KDLayout.Constraints(26, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conteleasingId.setBounds(new Rectangle(329, 190, 270, 19));
        panelBase.add(conteleasingId, new KDLayout.Constraints(329, 190, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpremiumIn.setBounds(new Rectangle(632, 139, 270, 19));
        panelBase.add(contpremiumIn, new KDLayout.Constraints(632, 139, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpremiumOut.setBounds(new Rectangle(632, 9, 270, 19));
        panelBase.add(contpremiumOut, new KDLayout.Constraints(632, 9, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustInterestWay.setBounds(new Rectangle(935, 190, 270, 19));
        panelBase.add(contadjustInterestWay, new KDLayout.Constraints(935, 190, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contadjustInterestTime.setBounds(new Rectangle(935, 217, 270, 19));
        panelBase.add(contadjustInterestTime, new KDLayout.Constraints(935, 217, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contIRR.setBounds(new Rectangle(26, 165, 270, 19));
        panelBase.add(contIRR, new KDLayout.Constraints(26, 165, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contXIRR.setBounds(new Rectangle(329, 165, 270, 19));
        panelBase.add(contXIRR, new KDLayout.Constraints(329, 165, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continterestRate.setBounds(new Rectangle(632, 165, 270, 19));
        panelBase.add(continterestRate, new KDLayout.Constraints(632, 165, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisNotShare.setBounds(new Rectangle(935, 9, 270, 19));
        panelBase.add(chkisNotShare, new KDLayout.Constraints(935, 9, 270, 19, 0));
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contsupplier
        contsupplier.setBoundEditor(prmtsupplier);
        //contdepart
        contdepart.setBoundEditor(prmtdepart);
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
        //contbizType
        contbizType.setBoundEditor(prmtbizType);
        //contstatus
        contstatus.setBoundEditor(status);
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
        //panelSub
        panelSub.setLayout(new KDLayout());
        panelSub.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1233, 254));        contname.setBounds(new Rectangle(26, 8, 270, 19));
        panelSub.add(contname, new KDLayout.Constraints(26, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contprojectNum.setBounds(new Rectangle(632, 34, 270, 19));
        panelSub.add(contprojectNum, new KDLayout.Constraints(632, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        chkisImport.setBounds(new Rectangle(632, 8, 270, 19));
        panelSub.add(chkisImport, new KDLayout.Constraints(632, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepartment.setBounds(new Rectangle(26, 34, 270, 19));
        panelSub.add(contdepartment, new KDLayout.Constraints(26, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsubDepartment.setBounds(new Rectangle(329, 34, 270, 19));
        panelSub.add(contsubDepartment, new KDLayout.Constraints(329, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contalsoRentInt.setBounds(new Rectangle(329, 86, 270, 19));
        panelSub.add(contalsoRentInt, new KDLayout.Constraints(329, 86, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contInvestment.setBounds(new Rectangle(632, 86, 270, 19));
        panelSub.add(contInvestment, new KDLayout.Constraints(632, 86, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contindustryG1.setBounds(new Rectangle(26, 60, 270, 19));
        panelSub.add(contindustryG1, new KDLayout.Constraints(26, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contindustryG2.setBounds(new Rectangle(329, 60, 270, 19));
        panelSub.add(contindustryG2, new KDLayout.Constraints(329, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contindustryG3.setBounds(new Rectangle(632, 60, 270, 19));
        panelSub.add(contindustryG3, new KDLayout.Constraints(632, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisLast.setBounds(new Rectangle(329, 112, 270, 19));
        panelSub.add(chkisLast, new KDLayout.Constraints(329, 112, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisCheck.setBounds(new Rectangle(632, 112, 270, 19));
        panelSub.add(chkisCheck, new KDLayout.Constraints(632, 112, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpayType.setBounds(new Rectangle(26, 86, 270, 19));
        panelSub.add(contpayType, new KDLayout.Constraints(26, 86, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contversion.setBounds(new Rectangle(26, 112, 270, 19));
        panelSub.add(contversion, new KDLayout.Constraints(26, 112, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contproject.setBounds(new Rectangle(329, 8, 270, 19));
        panelSub.add(contproject, new KDLayout.Constraints(329, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsourceSys.setBounds(new Rectangle(26, 140, 270, 19));
        panelSub.add(contsourceSys, new KDLayout.Constraints(26, 140, 270, 19, 0));
        //contname
        contname.setBoundEditor(txtname);
        //contprojectNum
        contprojectNum.setBoundEditor(txtprojectNum);
        //contdepartment
        contdepartment.setBoundEditor(prmtdepartment);
        //contsubDepartment
        contsubDepartment.setBoundEditor(prmtsubDepartment);
        //contalsoRentInt
        contalsoRentInt.setBoundEditor(txtalsoRentInt);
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
        //contproject
        contproject.setBoundEditor(prmtproject);
        //contsourceSys
        contsourceSys.setBoundEditor(txtsourceSys);
        //invDateils
        invDateils.setLayout(new KDLayout());
        invDateils.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1233, 254));        continvType.setBounds(new Rectangle(10, 18, 270, 19));
        invDateils.add(continvType, new KDLayout.Constraints(10, 18, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contaddress.setBounds(new Rectangle(10, 77, 270, 19));
        invDateils.add(contaddress, new KDLayout.Constraints(10, 77, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttaxCoding.setBounds(new Rectangle(354, 18, 270, 19));
        invDateils.add(conttaxCoding, new KDLayout.Constraints(354, 18, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contopenBank.setBounds(new Rectangle(10, 47, 270, 19));
        invDateils.add(contopenBank, new KDLayout.Constraints(10, 47, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcardBank.setBounds(new Rectangle(354, 47, 270, 19));
        invDateils.add(contcardBank, new KDLayout.Constraints(354, 47, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttelephone.setBounds(new Rectangle(354, 77, 270, 19));
        invDateils.add(conttelephone, new KDLayout.Constraints(354, 77, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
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
        //contDescription
        contDescription.setBoundEditor(txtDescription);
        //contexportRate
        contexportRate.setBoundEditor(txtexportRate);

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
        this.toolBar.add(kDIncomeCount);
        this.toolBar.add(kDRentChange);
        this.toolBar.add(kDCreateVoucher);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("OtherEntrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtOtherEntrys, "id.text");
		dataBinder.registerBinding("OtherEntrys", com.kingdee.eas.custom.bills.ContractsManagerOtherEntryInfo.class, this.kdtOtherEntrys, "userObject");
		dataBinder.registerBinding("OtherEntrys.changeType", com.kingdee.util.enums.Enum.class, this.kdtOtherEntrys, "changeType.text");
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
		dataBinder.registerBinding("CashEntry.seq", int.class, this.kdtCashEntry, "seq.text");
		dataBinder.registerBinding("CashEntry", com.kingdee.eas.custom.bills.ContractsManagerCashEntryInfo.class, this.kdtCashEntry, "userObject");
		dataBinder.registerBinding("CashEntry.planDate", java.util.Date.class, this.kdtCashEntry, "planDate.text");
		dataBinder.registerBinding("CashEntry.inCash", java.math.BigDecimal.class, this.kdtCashEntry, "inCash.text");
		dataBinder.registerBinding("CashEntry.inCashDetail", String.class, this.kdtCashEntry, "inCashDetail.text");
		dataBinder.registerBinding("CashEntry.outCash", java.math.BigDecimal.class, this.kdtCashEntry, "outCash.text");
		dataBinder.registerBinding("CashEntry.outCashDetail", String.class, this.kdtCashEntry, "outCashDetail.text");
		dataBinder.registerBinding("CashEntry.cash", java.math.BigDecimal.class, this.kdtCashEntry, "cash.text");
		dataBinder.registerBinding("CashEntry.fundType", com.kingdee.util.enums.Enum.class, this.kdtCashEntry, "fundType.text");
		dataBinder.registerBinding("CashEntry.issue", String.class, this.kdtCashEntry, "issue.text");
		dataBinder.registerBinding("CashEntry.amount", java.math.BigDecimal.class, this.kdtCashEntry, "amount.text");
		dataBinder.registerBinding("Entrys.seq", int.class, this.kdtEntrys, "seq.text");
		dataBinder.registerBinding("Entrys", com.kingdee.eas.custom.bills.ContractsManagerEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("Entrys.issue", String.class, this.kdtEntrys, "issue.text");
		dataBinder.registerBinding("Entrys.taxRate", java.math.BigDecimal.class, this.kdtEntrys, "taxRate.text");
		dataBinder.registerBinding("Entrys.appDate", java.util.Date.class, this.kdtEntrys, "appDate.text");
		dataBinder.registerBinding("Entrys.appRent", java.math.BigDecimal.class, this.kdtEntrys, "appRent.text");
		dataBinder.registerBinding("Entrys.appPrincipal", java.math.BigDecimal.class, this.kdtEntrys, "appPrincipal.text");
		dataBinder.registerBinding("Entrys.appInterest", java.math.BigDecimal.class, this.kdtEntrys, "appInterest.text");
		dataBinder.registerBinding("Entrys.adjustInterestWay", String.class, this.kdtEntrys, "adjustInterestWay.text");
		dataBinder.registerBinding("Entrys.adjustInterestTime", String.class, this.kdtEntrys, "adjustInterestTime.text");
		dataBinder.registerBinding("Entrys.interestRate", java.math.BigDecimal.class, this.kdtEntrys, "interestRate.text");
		dataBinder.registerBinding("Entrys.amountAdj", java.math.BigDecimal.class, this.kdtEntrys, "amountAdj.text");
		dataBinder.registerBinding("Entrys.ratioAdj", java.math.BigDecimal.class, this.kdtEntrys, "ratioAdj.text");
		dataBinder.registerBinding("BasicEntry.seq", int.class, this.kdtBasicEntry, "seq.text");
		dataBinder.registerBinding("BasicEntry", com.kingdee.eas.custom.bills.ContractsManagerBasicEntryInfo.class, this.kdtBasicEntry, "userObject");
		dataBinder.registerBinding("BasicEntry.recPay", com.kingdee.util.enums.Enum.class, this.kdtBasicEntry, "recPay.text");
		dataBinder.registerBinding("BasicEntry.costType", com.kingdee.util.enums.Enum.class, this.kdtBasicEntry, "costType.text");
		dataBinder.registerBinding("BasicEntry.revObject", java.lang.Object.class, this.kdtBasicEntry, "revObject.text");
		dataBinder.registerBinding("BasicEntry.taxRate", java.math.BigDecimal.class, this.kdtBasicEntry, "taxRate.text");
		dataBinder.registerBinding("BasicEntry.planDate", java.util.Date.class, this.kdtBasicEntry, "planDate.text");
		dataBinder.registerBinding("BasicEntry.planAmount", java.math.BigDecimal.class, this.kdtBasicEntry, "planAmount.text");
		dataBinder.registerBinding("RevCalEntry.seq", int.class, this.kdtRevCalEntry, "seq.text");
		dataBinder.registerBinding("RevCalEntry", com.kingdee.eas.custom.bills.ContractsManagerRevCalEntryInfo.class, this.kdtRevCalEntry, "userObject");
		dataBinder.registerBinding("RevCalEntry.period", java.lang.Object.class, this.kdtRevCalEntry, "period.text");
		dataBinder.registerBinding("RevCalEntry.noTaxInterest", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxInterest.text");
		dataBinder.registerBinding("RevCalEntry.noTaxHandFee", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxHandFee.text");
		dataBinder.registerBinding("RevCalEntry.noTaxConsultFee", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxConsultFee.text");
		dataBinder.registerBinding("RevCalEntry.noTaxAccrualBud", java.math.BigDecimal.class, this.kdtRevCalEntry, "noTaxAccrualBud.text");
		dataBinder.registerBinding("isNotShare", boolean.class, this.chkisNotShare, "selected");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("supplier", com.kingdee.eas.basedata.master.cssp.SupplierInfo.class, this.prmtsupplier, "data");
		dataBinder.registerBinding("depart", com.kingdee.eas.basedata.org.AdminOrgUnitInfo.class, this.prmtdepart, "data");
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
		dataBinder.registerBinding("bizType", com.kingdee.eas.custom.basedata.TenantBizTypeInfo.class, this.prmtbizType, "data");
		dataBinder.registerBinding("status", com.kingdee.eas.custom.businessbills.tenantStatus.class, this.status, "selectedItem");
		dataBinder.registerBinding("eleasingId", String.class, this.txteleasingId, "text");
		dataBinder.registerBinding("premiumIn", java.math.BigDecimal.class, this.txtpremiumIn, "value");
		dataBinder.registerBinding("premiumOut", java.math.BigDecimal.class, this.txtpremiumOut, "value");
		dataBinder.registerBinding("adjustInterestWay", String.class, this.txtadjustInterestWay, "text");
		dataBinder.registerBinding("adjustInterestTime", String.class, this.txtadjustInterestTime, "text");
		dataBinder.registerBinding("IRR", java.math.BigDecimal.class, this.txtIRR, "value");
		dataBinder.registerBinding("XIRR", java.math.BigDecimal.class, this.txtXIRR, "value");
		dataBinder.registerBinding("interestRate", java.math.BigDecimal.class, this.txtinterestRate, "value");
		dataBinder.registerBinding("isImport", boolean.class, this.chkisImport, "selected");
		dataBinder.registerBinding("isLast", boolean.class, this.chkisLast, "selected");
		dataBinder.registerBinding("isCheck", boolean.class, this.chkisCheck, "selected");
		dataBinder.registerBinding("name", String.class, this.txtname, "text");
		dataBinder.registerBinding("projectNum", String.class, this.txtprojectNum, "text");
		dataBinder.registerBinding("department", com.kingdee.eas.basedata.org.AdminOrgUnitInfo.class, this.prmtdepartment, "data");
		dataBinder.registerBinding("subDepartment", com.kingdee.eas.basedata.org.AdminOrgUnitInfo.class, this.prmtsubDepartment, "data");
		dataBinder.registerBinding("alsoRentInt", java.math.BigDecimal.class, this.txtalsoRentInt, "value");
		dataBinder.registerBinding("Investment", java.math.BigDecimal.class, this.txtInvestment, "value");
		dataBinder.registerBinding("industryG1", String.class, this.txtindustryG1, "text");
		dataBinder.registerBinding("industryG2", String.class, this.txtindustryG2, "text");
		dataBinder.registerBinding("industryG3", String.class, this.txtindustryG3, "text");
		dataBinder.registerBinding("payType", String.class, this.txtpayType, "text");
		dataBinder.registerBinding("version", java.math.BigDecimal.class, this.txtversion, "value");
		dataBinder.registerBinding("project", com.kingdee.eas.basedata.master.account.AccountViewInfo.class, this.prmtproject, "data");
		dataBinder.registerBinding("sourceSys", String.class, this.txtsourceSys, "text");
		dataBinder.registerBinding("invType", com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum.class, this.invType, "selectedItem");
		dataBinder.registerBinding("address", String.class, this.txtaddress, "text");
		dataBinder.registerBinding("taxCoding", String.class, this.txttaxCoding, "text");
		dataBinder.registerBinding("openBank", String.class, this.txtopenBank, "text");
		dataBinder.registerBinding("cardBank", String.class, this.txtcardBank, "text");
		dataBinder.registerBinding("telephone", String.class, this.txttelephone, "text");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("exportRate", String.class, this.txtexportRate, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.ContractsManagerEditUIHandler";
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
        this.txtpremiumIn.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.bills.ContractsManagerInfo)ov;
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
		getValidateHelper().registerBindProperty("OtherEntrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.changeType", ValidateHelper.ON_SAVE);    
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
		getValidateHelper().registerBindProperty("Entrys.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.taxRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.appDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.appRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.appPrincipal", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.appInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.adjustInterestWay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.adjustInterestTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.interestRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.amountAdj", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.ratioAdj", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("BasicEntry.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("BasicEntry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("BasicEntry.recPay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("BasicEntry.costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("BasicEntry.revObject", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("BasicEntry.taxRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("BasicEntry.planDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("BasicEntry.planAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxHandFee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxConsultFee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RevCalEntry.noTaxAccrualBud", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isNotShare", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("supplier", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("depart", ValidateHelper.ON_SAVE);    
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
		getValidateHelper().registerBindProperty("bizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("status", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("eleasingId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("premiumIn", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("premiumOut", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestWay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("IRR", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("XIRR", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interestRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isImport", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isLast", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isCheck", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("name", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("projectNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("department", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("subDepartment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("alsoRentInt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Investment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryG1", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryG2", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryG3", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("payType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("version", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("project", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sourceSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("invType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("address", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("taxCoding", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("openBank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("cardBank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("telephone", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("exportRate", ValidateHelper.ON_SAVE);    		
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
     * output txttelephone_actionPerformed method
     */
    protected void txttelephone_actionPerformed(java.awt.event.ActionEvent e) throws Exception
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
    	sic.add(new SelectorItemInfo("OtherEntrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("OtherEntrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("OtherEntrys.changeType"));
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
    	sic.add(new SelectorItemInfo("Entrys.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("Entrys.issue"));
    	sic.add(new SelectorItemInfo("Entrys.taxRate"));
    	sic.add(new SelectorItemInfo("Entrys.appDate"));
    	sic.add(new SelectorItemInfo("Entrys.appRent"));
    	sic.add(new SelectorItemInfo("Entrys.appPrincipal"));
    	sic.add(new SelectorItemInfo("Entrys.appInterest"));
    	sic.add(new SelectorItemInfo("Entrys.adjustInterestWay"));
    	sic.add(new SelectorItemInfo("Entrys.adjustInterestTime"));
    	sic.add(new SelectorItemInfo("Entrys.interestRate"));
    	sic.add(new SelectorItemInfo("Entrys.amountAdj"));
    	sic.add(new SelectorItemInfo("Entrys.ratioAdj"));
    	sic.add(new SelectorItemInfo("BasicEntry.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("BasicEntry.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("BasicEntry.recPay"));
    	sic.add(new SelectorItemInfo("BasicEntry.costType"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("BasicEntry.revObject.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("BasicEntry.revObject.id"));
			sic.add(new SelectorItemInfo("BasicEntry.revObject.name"));
        	sic.add(new SelectorItemInfo("BasicEntry.revObject.number"));
		}
    	sic.add(new SelectorItemInfo("BasicEntry.taxRate"));
    	sic.add(new SelectorItemInfo("BasicEntry.planDate"));
    	sic.add(new SelectorItemInfo("BasicEntry.planAmount"));
    	sic.add(new SelectorItemInfo("RevCalEntry.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RevCalEntry.*"));
		}
		else{
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RevCalEntry.period.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("RevCalEntry.period.id"));
			sic.add(new SelectorItemInfo("RevCalEntry.period.periodNumber"));
        	sic.add(new SelectorItemInfo("RevCalEntry.period.number"));
		}
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxInterest"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxHandFee"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxConsultFee"));
    	sic.add(new SelectorItemInfo("RevCalEntry.noTaxAccrualBud"));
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("supplier.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("supplier.id"));
        	sic.add(new SelectorItemInfo("supplier.number"));
        	sic.add(new SelectorItemInfo("supplier.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("depart.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("depart.id"));
        	sic.add(new SelectorItemInfo("depart.number"));
        	sic.add(new SelectorItemInfo("depart.name"));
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizType.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizType.id"));
        	sic.add(new SelectorItemInfo("bizType.number"));
        	sic.add(new SelectorItemInfo("bizType.name"));
		}
        sic.add(new SelectorItemInfo("status"));
        sic.add(new SelectorItemInfo("eleasingId"));
        sic.add(new SelectorItemInfo("premiumIn"));
        sic.add(new SelectorItemInfo("premiumOut"));
        sic.add(new SelectorItemInfo("adjustInterestWay"));
        sic.add(new SelectorItemInfo("adjustInterestTime"));
        sic.add(new SelectorItemInfo("IRR"));
        sic.add(new SelectorItemInfo("XIRR"));
        sic.add(new SelectorItemInfo("interestRate"));
        sic.add(new SelectorItemInfo("isImport"));
        sic.add(new SelectorItemInfo("isLast"));
        sic.add(new SelectorItemInfo("isCheck"));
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
        sic.add(new SelectorItemInfo("alsoRentInt"));
        sic.add(new SelectorItemInfo("Investment"));
        sic.add(new SelectorItemInfo("industryG1"));
        sic.add(new SelectorItemInfo("industryG2"));
        sic.add(new SelectorItemInfo("industryG3"));
        sic.add(new SelectorItemInfo("payType"));
        sic.add(new SelectorItemInfo("version"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("project.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("project.id"));
        	sic.add(new SelectorItemInfo("project.number"));
        	sic.add(new SelectorItemInfo("project.name"));
		}
        sic.add(new SelectorItemInfo("sourceSys"));
        sic.add(new SelectorItemInfo("invType"));
        sic.add(new SelectorItemInfo("address"));
        sic.add(new SelectorItemInfo("taxCoding"));
        sic.add(new SelectorItemInfo("openBank"));
        sic.add(new SelectorItemInfo("cardBank"));
        sic.add(new SelectorItemInfo("telephone"));
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("exportRate"));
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
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "ContractsManagerEditUI");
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
        return com.kingdee.eas.custom.bills.client.ContractsManagerEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.ContractsManagerFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.ContractsManagerInfo objectValue = new com.kingdee.eas.custom.bills.ContractsManagerInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/bills/ContractsManager";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.bills.app.ContractsManagerQuery");
	}
    

    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {
        return kdtOtherEntrys;
	}
    /**
     * output applyDefaultValue method
     */
    protected void applyDefaultValue(IObjectValue vo) {        
		vo.put("interestState","0");
vo.put("status","1");
vo.put("invType",new Integer(0));
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}