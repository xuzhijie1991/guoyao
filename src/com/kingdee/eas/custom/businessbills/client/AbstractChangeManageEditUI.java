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
public abstract class AbstractChangeManageEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractChangeManageEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDTabbedPane panelDetail;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDPanel baseTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel subTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel rentTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel fundTab;
    protected com.kingdee.bos.ctrl.swing.KDPanel incomeTab;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontract;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizTypeBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendDateBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDateBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnoTaxTotalRentBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalInterestBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalRentBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contequipmentBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepositBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continitialPaymentBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conthirePurchaseBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contchargeBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contconsultBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLesseeBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLessorBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrebateBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherAmountBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherOutBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizTypeAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDateAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendDateAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contequipmentAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalRentAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalInterestAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnoTaxTotalInterestAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepositAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continitialPaymentAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conthirePurchaseAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contchargeAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contconsultAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrebateAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherAmountAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherOutAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLesseeAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLessorAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contequipment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalRent;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalInterest;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnoTaxTotalInterest;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdeposit;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continitialPayment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conthirePurchase;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcharge;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contconsult;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrebate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherOut;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLessee;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLessor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contversionBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contversionAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenantStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreceDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontract;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtbizTypeBefore;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkendDateBefore;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDateBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnoTaxTotalRentBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalInterestBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalRentBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtequipmentBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtdepositBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinitialPaymentBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txthirePurchaseBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtchargeBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtconsultBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLesseeBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLessorBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrebateBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherAmountBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherOutBefore;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizTypeAfter;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDateAfter;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkendDateAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtequipmentAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalRentAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalInterestAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnoTaxTotalInterestAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtdepositAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinitialPaymentAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txthirePurchaseAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtchargeAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtconsultAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrebateAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherAmountAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherOutAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLesseeAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLessorAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtequipment;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalRent;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalInterest;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnoTaxTotalInterest;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtdeposit;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinitialPayment;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txthirePurchase;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcharge;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtconsult;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrebate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherAmount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherOut;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLessee;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLessor;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtversionBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtversionAfter;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttenantStr;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkreceDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepart;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenant;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestWay;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizDepart;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsubBizDepart;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsourceSys;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprojectName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiodType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contalsoRentInt;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continvType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contaddress;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttaxPayerType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttaxCoding;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contopenBank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcardBank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttelephone;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contIRR;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contXIRR;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterestRate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contIRR_ele;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contXIRR_ele;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestWay_ele;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestTime_ele;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterestRate_ele;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contoldId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnewId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnetfinancing;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkneedCalIncome;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisStart;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizDepartStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepartStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsubBizDepartStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjInterestId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjTaxId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryG1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryG2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryG3;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisShare;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisIncomeEdited;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteleasingId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprojectNumber;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisElectronicInvoice;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisImport;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contproject;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterestState;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprovince;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtdepart;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmttenant;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestWay;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizDepart;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtsubBizDepart;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsourceSys;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprojectName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtperiodType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtalsoRentInt;
    protected com.kingdee.bos.ctrl.swing.KDComboBox invType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtaddress;
    protected com.kingdee.bos.ctrl.swing.KDComboBox taxPayerType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttaxCoding;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtopenBank;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcardBank;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttelephone;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtIRR;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtXIRR;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinterestRate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtIRR_ele;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtXIRR_ele;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestWay_ele;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestTime_ele;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinterestRate_ele;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtoldId;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtnewId;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnetfinancing;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtbizDepartStr;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtdepartStr;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsubBizDepartStr;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjInterestId;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjTaxId;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryG1;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryG2;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryG3;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteleasingId;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprojectNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtproject;
    protected com.kingdee.bos.ctrl.swing.KDComboBox interestState;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprovince;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtAssEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtAssEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtIncomeEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtIncomeEntrys_detailPanel = null;
    protected com.kingdee.eas.custom.businessbills.ChangeManageInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractChangeManageEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractChangeManageEditUI.class.getName());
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
        this.contNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.panelDetail = new com.kingdee.bos.ctrl.swing.KDTabbedPane();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.baseTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.subTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.rentTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.fundTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.incomeTab = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.contcontract = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbizTypeBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendDateBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDateBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnoTaxTotalRentBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalInterestBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalRentBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contequipmentBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepositBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continitialPaymentBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conthirePurchaseBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contchargeBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contconsultBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLesseeBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLessorBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrebateBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherAmountBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherOutBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbizTypeAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDateAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendDateAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contequipmentAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalRentAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalInterestAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnoTaxTotalInterestAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepositAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continitialPaymentAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conthirePurchaseAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contchargeAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contconsultAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrebateAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherAmountAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherOutAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLesseeAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLessorAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contequipment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalRent = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalInterest = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnoTaxTotalInterest = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdeposit = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continitialPayment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conthirePurchase = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcharge = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contconsult = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrebate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherOut = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLessee = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLessor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contversionBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contversionAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCreator = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCreateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateUser = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenantStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contreceDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtcontract = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtbizTypeBefore = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkendDateBefore = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkstartDateBefore = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtnoTaxTotalRentBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalInterestBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalRentBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtequipmentBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdepositBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinitialPaymentBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txthirePurchaseBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtchargeBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtconsultBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLesseeBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLessorBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrebateBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherAmountBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherOutBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtbizTypeAfter = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkstartDateAfter = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkendDateAfter = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtequipmentAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalRentAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalInterestAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtnoTaxTotalInterestAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdepositAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinitialPaymentAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txthirePurchaseAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtchargeAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtconsultAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrebateAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherAmountAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherOutAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLesseeAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLessorAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtequipment = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalRent = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalInterest = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtnoTaxTotalInterest = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdeposit = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinitialPayment = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txthirePurchase = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtcharge = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtconsult = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrebate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherOut = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLessee = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLessor = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtversionBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtversionAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txttenantStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkreceDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepart = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenant = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestWay = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbizDepart = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsubBizDepart = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsourceSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprojectName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiodType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contalsoRentInt = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continvType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contaddress = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttaxPayerType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttaxCoding = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contopenBank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcardBank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttelephone = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contIRR = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contXIRR = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continterestRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contIRR_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contXIRR_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestWay_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestTime_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continterestRate_ele = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contoldId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnewId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnetfinancing = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkneedCalIncome = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisStart = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contbizDepartStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepartStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsubBizDepartStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjInterestId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjTaxId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryG1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryG2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryG3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisShare = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisIncomeEdited = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.conteleasingId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprojectNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisElectronicInvoice = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisImport = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contproject = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continterestState = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprovince = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtdepart = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmttenant = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtadjustInterestWay = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtadjustInterestTime = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtbizDepart = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtsubBizDepart = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtsourceSys = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtprojectName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtperiodType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtalsoRentInt = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.invType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtaddress = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.taxPayerType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txttaxCoding = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtopenBank = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtcardBank = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttelephone = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtIRR = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtXIRR = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinterestRate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtIRR_ele = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtXIRR_ele = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtadjustInterestWay_ele = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtadjustInterestTime_ele = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtinterestRate_ele = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtoldId = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtnewId = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtnetfinancing = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtbizDepartStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtdepartStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtsubBizDepartStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtadjInterestId = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtadjTaxId = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryG1 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryG2 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryG3 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txteleasingId = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtprojectNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtproject = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.interestState = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtprovince = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtAssEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtIncomeEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.panelDetail.setName("panelDetail");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.baseTab.setName("baseTab");
        this.subTab.setName("subTab");
        this.rentTab.setName("rentTab");
        this.fundTab.setName("fundTab");
        this.incomeTab.setName("incomeTab");
        this.contcontract.setName("contcontract");
        this.contbizTypeBefore.setName("contbizTypeBefore");
        this.contendDateBefore.setName("contendDateBefore");
        this.contstartDateBefore.setName("contstartDateBefore");
        this.contnoTaxTotalRentBefore.setName("contnoTaxTotalRentBefore");
        this.conttotalInterestBefore.setName("conttotalInterestBefore");
        this.conttotalRentBefore.setName("conttotalRentBefore");
        this.contequipmentBefore.setName("contequipmentBefore");
        this.contdepositBefore.setName("contdepositBefore");
        this.continitialPaymentBefore.setName("continitialPaymentBefore");
        this.conthirePurchaseBefore.setName("conthirePurchaseBefore");
        this.contchargeBefore.setName("contchargeBefore");
        this.contconsultBefore.setName("contconsultBefore");
        this.continsuranceLesseeBefore.setName("continsuranceLesseeBefore");
        this.continsuranceLessorBefore.setName("continsuranceLessorBefore");
        this.contrebateBefore.setName("contrebateBefore");
        this.contotherAmountBefore.setName("contotherAmountBefore");
        this.contotherOutBefore.setName("contotherOutBefore");
        this.contbizTypeAfter.setName("contbizTypeAfter");
        this.contstartDateAfter.setName("contstartDateAfter");
        this.contendDateAfter.setName("contendDateAfter");
        this.contequipmentAfter.setName("contequipmentAfter");
        this.conttotalRentAfter.setName("conttotalRentAfter");
        this.conttotalInterestAfter.setName("conttotalInterestAfter");
        this.contnoTaxTotalInterestAfter.setName("contnoTaxTotalInterestAfter");
        this.contdepositAfter.setName("contdepositAfter");
        this.continitialPaymentAfter.setName("continitialPaymentAfter");
        this.conthirePurchaseAfter.setName("conthirePurchaseAfter");
        this.contchargeAfter.setName("contchargeAfter");
        this.contconsultAfter.setName("contconsultAfter");
        this.contrebateAfter.setName("contrebateAfter");
        this.contotherAmountAfter.setName("contotherAmountAfter");
        this.contotherOutAfter.setName("contotherOutAfter");
        this.continsuranceLesseeAfter.setName("continsuranceLesseeAfter");
        this.continsuranceLessorAfter.setName("continsuranceLessorAfter");
        this.contequipment.setName("contequipment");
        this.conttotalRent.setName("conttotalRent");
        this.conttotalInterest.setName("conttotalInterest");
        this.contnoTaxTotalInterest.setName("contnoTaxTotalInterest");
        this.contdeposit.setName("contdeposit");
        this.continitialPayment.setName("continitialPayment");
        this.conthirePurchase.setName("conthirePurchase");
        this.contcharge.setName("contcharge");
        this.contconsult.setName("contconsult");
        this.contrebate.setName("contrebate");
        this.contotherAmount.setName("contotherAmount");
        this.contotherOut.setName("contotherOut");
        this.continsuranceLessee.setName("continsuranceLessee");
        this.continsuranceLessor.setName("continsuranceLessor");
        this.contversionBefore.setName("contversionBefore");
        this.contversionAfter.setName("contversionAfter");
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contAuditor.setName("contAuditor");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.conttenantStr.setName("conttenantStr");
        this.contreceDate.setName("contreceDate");
        this.conterrorMsg4Voucher.setName("conterrorMsg4Voucher");
        this.prmtcontract.setName("prmtcontract");
        this.txtbizTypeBefore.setName("txtbizTypeBefore");
        this.pkendDateBefore.setName("pkendDateBefore");
        this.pkstartDateBefore.setName("pkstartDateBefore");
        this.txtnoTaxTotalRentBefore.setName("txtnoTaxTotalRentBefore");
        this.txttotalInterestBefore.setName("txttotalInterestBefore");
        this.txttotalRentBefore.setName("txttotalRentBefore");
        this.txtequipmentBefore.setName("txtequipmentBefore");
        this.txtdepositBefore.setName("txtdepositBefore");
        this.txtinitialPaymentBefore.setName("txtinitialPaymentBefore");
        this.txthirePurchaseBefore.setName("txthirePurchaseBefore");
        this.txtchargeBefore.setName("txtchargeBefore");
        this.txtconsultBefore.setName("txtconsultBefore");
        this.txtinsuranceLesseeBefore.setName("txtinsuranceLesseeBefore");
        this.txtinsuranceLessorBefore.setName("txtinsuranceLessorBefore");
        this.txtrebateBefore.setName("txtrebateBefore");
        this.txtotherAmountBefore.setName("txtotherAmountBefore");
        this.txtotherOutBefore.setName("txtotherOutBefore");
        this.prmtbizTypeAfter.setName("prmtbizTypeAfter");
        this.pkstartDateAfter.setName("pkstartDateAfter");
        this.pkendDateAfter.setName("pkendDateAfter");
        this.txtequipmentAfter.setName("txtequipmentAfter");
        this.txttotalRentAfter.setName("txttotalRentAfter");
        this.txttotalInterestAfter.setName("txttotalInterestAfter");
        this.txtnoTaxTotalInterestAfter.setName("txtnoTaxTotalInterestAfter");
        this.txtdepositAfter.setName("txtdepositAfter");
        this.txtinitialPaymentAfter.setName("txtinitialPaymentAfter");
        this.txthirePurchaseAfter.setName("txthirePurchaseAfter");
        this.txtchargeAfter.setName("txtchargeAfter");
        this.txtconsultAfter.setName("txtconsultAfter");
        this.txtrebateAfter.setName("txtrebateAfter");
        this.txtotherAmountAfter.setName("txtotherAmountAfter");
        this.txtotherOutAfter.setName("txtotherOutAfter");
        this.txtinsuranceLesseeAfter.setName("txtinsuranceLesseeAfter");
        this.txtinsuranceLessorAfter.setName("txtinsuranceLessorAfter");
        this.txtequipment.setName("txtequipment");
        this.txttotalRent.setName("txttotalRent");
        this.txttotalInterest.setName("txttotalInterest");
        this.txtnoTaxTotalInterest.setName("txtnoTaxTotalInterest");
        this.txtdeposit.setName("txtdeposit");
        this.txtinitialPayment.setName("txtinitialPayment");
        this.txthirePurchase.setName("txthirePurchase");
        this.txtcharge.setName("txtcharge");
        this.txtconsult.setName("txtconsult");
        this.txtrebate.setName("txtrebate");
        this.txtotherAmount.setName("txtotherAmount");
        this.txtotherOut.setName("txtotherOut");
        this.txtinsuranceLessee.setName("txtinsuranceLessee");
        this.txtinsuranceLessor.setName("txtinsuranceLessor");
        this.txtversionBefore.setName("txtversionBefore");
        this.txtversionAfter.setName("txtversionAfter");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtAuditor.setName("prmtAuditor");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txttenantStr.setName("txttenantStr");
        this.pkreceDate.setName("pkreceDate");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
        this.contcompany.setName("contcompany");
        this.contdepart.setName("contdepart");
        this.conttenant.setName("conttenant");
        this.contadjustInterestWay.setName("contadjustInterestWay");
        this.contadjustInterestTime.setName("contadjustInterestTime");
        this.contbizDepart.setName("contbizDepart");
        this.contsubBizDepart.setName("contsubBizDepart");
        this.contsourceSys.setName("contsourceSys");
        this.contprojectName.setName("contprojectName");
        this.contperiodType.setName("contperiodType");
        this.contalsoRentInt.setName("contalsoRentInt");
        this.continvType.setName("continvType");
        this.contaddress.setName("contaddress");
        this.conttaxPayerType.setName("conttaxPayerType");
        this.conttaxCoding.setName("conttaxCoding");
        this.contopenBank.setName("contopenBank");
        this.contcardBank.setName("contcardBank");
        this.conttelephone.setName("conttelephone");
        this.contIRR.setName("contIRR");
        this.contXIRR.setName("contXIRR");
        this.continterestRate.setName("continterestRate");
        this.contIRR_ele.setName("contIRR_ele");
        this.contXIRR_ele.setName("contXIRR_ele");
        this.contadjustInterestWay_ele.setName("contadjustInterestWay_ele");
        this.contadjustInterestTime_ele.setName("contadjustInterestTime_ele");
        this.continterestRate_ele.setName("continterestRate_ele");
        this.contoldId.setName("contoldId");
        this.contnewId.setName("contnewId");
        this.contnetfinancing.setName("contnetfinancing");
        this.chkneedCalIncome.setName("chkneedCalIncome");
        this.chkisStart.setName("chkisStart");
        this.contbizDepartStr.setName("contbizDepartStr");
        this.contdepartStr.setName("contdepartStr");
        this.contsubBizDepartStr.setName("contsubBizDepartStr");
        this.contadjInterestId.setName("contadjInterestId");
        this.contadjTaxId.setName("contadjTaxId");
        this.contindustryG1.setName("contindustryG1");
        this.contindustryG2.setName("contindustryG2");
        this.contindustryG3.setName("contindustryG3");
        this.chkisShare.setName("chkisShare");
        this.chkisIncomeEdited.setName("chkisIncomeEdited");
        this.conteleasingId.setName("conteleasingId");
        this.contprojectNumber.setName("contprojectNumber");
        this.chkisElectronicInvoice.setName("chkisElectronicInvoice");
        this.chkisImport.setName("chkisImport");
        this.contproject.setName("contproject");
        this.continterestState.setName("continterestState");
        this.contprovince.setName("contprovince");
        this.prmtcompany.setName("prmtcompany");
        this.prmtdepart.setName("prmtdepart");
        this.prmttenant.setName("prmttenant");
        this.txtadjustInterestWay.setName("txtadjustInterestWay");
        this.txtadjustInterestTime.setName("txtadjustInterestTime");
        this.prmtbizDepart.setName("prmtbizDepart");
        this.prmtsubBizDepart.setName("prmtsubBizDepart");
        this.txtsourceSys.setName("txtsourceSys");
        this.txtprojectName.setName("txtprojectName");
        this.txtperiodType.setName("txtperiodType");
        this.txtalsoRentInt.setName("txtalsoRentInt");
        this.invType.setName("invType");
        this.txtaddress.setName("txtaddress");
        this.taxPayerType.setName("taxPayerType");
        this.txttaxCoding.setName("txttaxCoding");
        this.txtopenBank.setName("txtopenBank");
        this.txtcardBank.setName("txtcardBank");
        this.txttelephone.setName("txttelephone");
        this.txtIRR.setName("txtIRR");
        this.txtXIRR.setName("txtXIRR");
        this.txtinterestRate.setName("txtinterestRate");
        this.txtIRR_ele.setName("txtIRR_ele");
        this.txtXIRR_ele.setName("txtXIRR_ele");
        this.txtadjustInterestWay_ele.setName("txtadjustInterestWay_ele");
        this.txtadjustInterestTime_ele.setName("txtadjustInterestTime_ele");
        this.txtinterestRate_ele.setName("txtinterestRate_ele");
        this.txtoldId.setName("txtoldId");
        this.txtnewId.setName("txtnewId");
        this.txtnetfinancing.setName("txtnetfinancing");
        this.txtbizDepartStr.setName("txtbizDepartStr");
        this.txtdepartStr.setName("txtdepartStr");
        this.txtsubBizDepartStr.setName("txtsubBizDepartStr");
        this.txtadjInterestId.setName("txtadjInterestId");
        this.txtadjTaxId.setName("txtadjTaxId");
        this.txtindustryG1.setName("txtindustryG1");
        this.txtindustryG2.setName("txtindustryG2");
        this.txtindustryG3.setName("txtindustryG3");
        this.txteleasingId.setName("txteleasingId");
        this.txtprojectNumber.setName("txtprojectNumber");
        this.prmtproject.setName("prmtproject");
        this.interestState.setName("interestState");
        this.txtprovince.setName("txtprovince");
        this.kdtEntrys.setName("kdtEntrys");
        this.kdtAssEntrys.setName("kdtAssEntrys");
        this.kdtIncomeEntrys.setName("kdtIncomeEntrys");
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
        this.contBizDate.setVisible(true);		
        this.contBizDate.setForeground(new java.awt.Color(0,0,0));
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);		
        this.contDescription.setBoundLabelAlignment(7);		
        this.contDescription.setVisible(true);		
        this.contDescription.setForeground(new java.awt.Color(0,0,0));
        // panelDetail		
        this.panelDetail.setVisible(true);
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
        // txtDescription		
        this.txtDescription.setMaxLength(80);		
        this.txtDescription.setEnabled(true);		
        this.txtDescription.setHorizontalAlignment(2);		
        this.txtDescription.setRequired(false);		
        this.txtDescription.setForeground(new java.awt.Color(0,0,0));
        // baseTab
        // subTab
        // rentTab		
        this.rentTab.setVisible(true);
        // fundTab		
        this.fundTab.setVisible(true);
        // incomeTab		
        this.incomeTab.setVisible(true);
        // contcontract		
        this.contcontract.setBoundLabelText(resHelper.getString("contcontract.boundLabelText"));		
        this.contcontract.setBoundLabelLength(100);		
        this.contcontract.setBoundLabelUnderline(true);		
        this.contcontract.setVisible(true);
        // contbizTypeBefore		
        this.contbizTypeBefore.setBoundLabelText(resHelper.getString("contbizTypeBefore.boundLabelText"));		
        this.contbizTypeBefore.setBoundLabelLength(100);		
        this.contbizTypeBefore.setBoundLabelUnderline(true);		
        this.contbizTypeBefore.setVisible(true);
        // contendDateBefore		
        this.contendDateBefore.setBoundLabelText(resHelper.getString("contendDateBefore.boundLabelText"));		
        this.contendDateBefore.setBoundLabelLength(100);		
        this.contendDateBefore.setBoundLabelUnderline(true);		
        this.contendDateBefore.setVisible(true);
        // contstartDateBefore		
        this.contstartDateBefore.setBoundLabelText(resHelper.getString("contstartDateBefore.boundLabelText"));		
        this.contstartDateBefore.setBoundLabelLength(100);		
        this.contstartDateBefore.setBoundLabelUnderline(true);		
        this.contstartDateBefore.setVisible(true);
        // contnoTaxTotalRentBefore		
        this.contnoTaxTotalRentBefore.setBoundLabelText(resHelper.getString("contnoTaxTotalRentBefore.boundLabelText"));		
        this.contnoTaxTotalRentBefore.setBoundLabelLength(100);		
        this.contnoTaxTotalRentBefore.setBoundLabelUnderline(true);		
        this.contnoTaxTotalRentBefore.setVisible(true);
        // conttotalInterestBefore		
        this.conttotalInterestBefore.setBoundLabelText(resHelper.getString("conttotalInterestBefore.boundLabelText"));		
        this.conttotalInterestBefore.setBoundLabelLength(100);		
        this.conttotalInterestBefore.setBoundLabelUnderline(true);		
        this.conttotalInterestBefore.setVisible(true);
        // conttotalRentBefore		
        this.conttotalRentBefore.setBoundLabelText(resHelper.getString("conttotalRentBefore.boundLabelText"));		
        this.conttotalRentBefore.setBoundLabelLength(100);		
        this.conttotalRentBefore.setBoundLabelUnderline(true);		
        this.conttotalRentBefore.setVisible(true);
        // contequipmentBefore		
        this.contequipmentBefore.setBoundLabelText(resHelper.getString("contequipmentBefore.boundLabelText"));		
        this.contequipmentBefore.setBoundLabelLength(100);		
        this.contequipmentBefore.setBoundLabelUnderline(true);		
        this.contequipmentBefore.setVisible(true);
        // contdepositBefore		
        this.contdepositBefore.setBoundLabelText(resHelper.getString("contdepositBefore.boundLabelText"));		
        this.contdepositBefore.setBoundLabelLength(100);		
        this.contdepositBefore.setBoundLabelUnderline(true);		
        this.contdepositBefore.setVisible(true);
        // continitialPaymentBefore		
        this.continitialPaymentBefore.setBoundLabelText(resHelper.getString("continitialPaymentBefore.boundLabelText"));		
        this.continitialPaymentBefore.setBoundLabelLength(100);		
        this.continitialPaymentBefore.setBoundLabelUnderline(true);		
        this.continitialPaymentBefore.setVisible(true);
        // conthirePurchaseBefore		
        this.conthirePurchaseBefore.setBoundLabelText(resHelper.getString("conthirePurchaseBefore.boundLabelText"));		
        this.conthirePurchaseBefore.setBoundLabelLength(100);		
        this.conthirePurchaseBefore.setBoundLabelUnderline(true);		
        this.conthirePurchaseBefore.setVisible(true);
        // contchargeBefore		
        this.contchargeBefore.setBoundLabelText(resHelper.getString("contchargeBefore.boundLabelText"));		
        this.contchargeBefore.setBoundLabelLength(100);		
        this.contchargeBefore.setBoundLabelUnderline(true);		
        this.contchargeBefore.setVisible(true);
        // contconsultBefore		
        this.contconsultBefore.setBoundLabelText(resHelper.getString("contconsultBefore.boundLabelText"));		
        this.contconsultBefore.setBoundLabelLength(100);		
        this.contconsultBefore.setBoundLabelUnderline(true);		
        this.contconsultBefore.setVisible(true);
        // continsuranceLesseeBefore		
        this.continsuranceLesseeBefore.setBoundLabelText(resHelper.getString("continsuranceLesseeBefore.boundLabelText"));		
        this.continsuranceLesseeBefore.setBoundLabelLength(100);		
        this.continsuranceLesseeBefore.setBoundLabelUnderline(true);		
        this.continsuranceLesseeBefore.setVisible(true);
        // continsuranceLessorBefore		
        this.continsuranceLessorBefore.setBoundLabelText(resHelper.getString("continsuranceLessorBefore.boundLabelText"));		
        this.continsuranceLessorBefore.setBoundLabelLength(100);		
        this.continsuranceLessorBefore.setBoundLabelUnderline(true);		
        this.continsuranceLessorBefore.setVisible(true);
        // contrebateBefore		
        this.contrebateBefore.setBoundLabelText(resHelper.getString("contrebateBefore.boundLabelText"));		
        this.contrebateBefore.setBoundLabelLength(100);		
        this.contrebateBefore.setBoundLabelUnderline(true);		
        this.contrebateBefore.setVisible(true);
        // contotherAmountBefore		
        this.contotherAmountBefore.setBoundLabelText(resHelper.getString("contotherAmountBefore.boundLabelText"));		
        this.contotherAmountBefore.setBoundLabelLength(100);		
        this.contotherAmountBefore.setBoundLabelUnderline(true);		
        this.contotherAmountBefore.setVisible(true);
        // contotherOutBefore		
        this.contotherOutBefore.setBoundLabelText(resHelper.getString("contotherOutBefore.boundLabelText"));		
        this.contotherOutBefore.setBoundLabelLength(100);		
        this.contotherOutBefore.setBoundLabelUnderline(true);		
        this.contotherOutBefore.setVisible(true);
        // contbizTypeAfter		
        this.contbizTypeAfter.setBoundLabelText(resHelper.getString("contbizTypeAfter.boundLabelText"));		
        this.contbizTypeAfter.setBoundLabelLength(100);		
        this.contbizTypeAfter.setBoundLabelUnderline(true);		
        this.contbizTypeAfter.setVisible(true);
        // contstartDateAfter		
        this.contstartDateAfter.setBoundLabelText(resHelper.getString("contstartDateAfter.boundLabelText"));		
        this.contstartDateAfter.setBoundLabelLength(100);		
        this.contstartDateAfter.setBoundLabelUnderline(true);		
        this.contstartDateAfter.setVisible(true);
        // contendDateAfter		
        this.contendDateAfter.setBoundLabelText(resHelper.getString("contendDateAfter.boundLabelText"));		
        this.contendDateAfter.setBoundLabelLength(100);		
        this.contendDateAfter.setBoundLabelUnderline(true);		
        this.contendDateAfter.setVisible(true);
        // contequipmentAfter		
        this.contequipmentAfter.setBoundLabelText(resHelper.getString("contequipmentAfter.boundLabelText"));		
        this.contequipmentAfter.setBoundLabelLength(100);		
        this.contequipmentAfter.setBoundLabelUnderline(true);		
        this.contequipmentAfter.setVisible(true);
        // conttotalRentAfter		
        this.conttotalRentAfter.setBoundLabelText(resHelper.getString("conttotalRentAfter.boundLabelText"));		
        this.conttotalRentAfter.setBoundLabelLength(100);		
        this.conttotalRentAfter.setBoundLabelUnderline(true);		
        this.conttotalRentAfter.setVisible(true);
        // conttotalInterestAfter		
        this.conttotalInterestAfter.setBoundLabelText(resHelper.getString("conttotalInterestAfter.boundLabelText"));		
        this.conttotalInterestAfter.setBoundLabelLength(100);		
        this.conttotalInterestAfter.setBoundLabelUnderline(true);		
        this.conttotalInterestAfter.setVisible(true);
        // contnoTaxTotalInterestAfter		
        this.contnoTaxTotalInterestAfter.setBoundLabelText(resHelper.getString("contnoTaxTotalInterestAfter.boundLabelText"));		
        this.contnoTaxTotalInterestAfter.setBoundLabelLength(100);		
        this.contnoTaxTotalInterestAfter.setBoundLabelUnderline(true);		
        this.contnoTaxTotalInterestAfter.setVisible(true);
        // contdepositAfter		
        this.contdepositAfter.setBoundLabelText(resHelper.getString("contdepositAfter.boundLabelText"));		
        this.contdepositAfter.setBoundLabelLength(100);		
        this.contdepositAfter.setBoundLabelUnderline(true);		
        this.contdepositAfter.setVisible(true);
        // continitialPaymentAfter		
        this.continitialPaymentAfter.setBoundLabelText(resHelper.getString("continitialPaymentAfter.boundLabelText"));		
        this.continitialPaymentAfter.setBoundLabelLength(100);		
        this.continitialPaymentAfter.setBoundLabelUnderline(true);		
        this.continitialPaymentAfter.setVisible(true);
        // conthirePurchaseAfter		
        this.conthirePurchaseAfter.setBoundLabelText(resHelper.getString("conthirePurchaseAfter.boundLabelText"));		
        this.conthirePurchaseAfter.setBoundLabelLength(100);		
        this.conthirePurchaseAfter.setBoundLabelUnderline(true);		
        this.conthirePurchaseAfter.setVisible(true);
        // contchargeAfter		
        this.contchargeAfter.setBoundLabelText(resHelper.getString("contchargeAfter.boundLabelText"));		
        this.contchargeAfter.setBoundLabelLength(100);		
        this.contchargeAfter.setBoundLabelUnderline(true);		
        this.contchargeAfter.setVisible(true);
        // contconsultAfter		
        this.contconsultAfter.setBoundLabelText(resHelper.getString("contconsultAfter.boundLabelText"));		
        this.contconsultAfter.setBoundLabelLength(100);		
        this.contconsultAfter.setBoundLabelUnderline(true);		
        this.contconsultAfter.setVisible(true);
        // contrebateAfter		
        this.contrebateAfter.setBoundLabelText(resHelper.getString("contrebateAfter.boundLabelText"));		
        this.contrebateAfter.setBoundLabelLength(100);		
        this.contrebateAfter.setBoundLabelUnderline(true);		
        this.contrebateAfter.setVisible(true);
        // contotherAmountAfter		
        this.contotherAmountAfter.setBoundLabelText(resHelper.getString("contotherAmountAfter.boundLabelText"));		
        this.contotherAmountAfter.setBoundLabelLength(100);		
        this.contotherAmountAfter.setBoundLabelUnderline(true);		
        this.contotherAmountAfter.setVisible(true);
        // contotherOutAfter		
        this.contotherOutAfter.setBoundLabelText(resHelper.getString("contotherOutAfter.boundLabelText"));		
        this.contotherOutAfter.setBoundLabelLength(100);		
        this.contotherOutAfter.setBoundLabelUnderline(true);		
        this.contotherOutAfter.setVisible(true);
        // continsuranceLesseeAfter		
        this.continsuranceLesseeAfter.setBoundLabelText(resHelper.getString("continsuranceLesseeAfter.boundLabelText"));		
        this.continsuranceLesseeAfter.setBoundLabelLength(100);		
        this.continsuranceLesseeAfter.setBoundLabelUnderline(true);		
        this.continsuranceLesseeAfter.setVisible(true);
        // continsuranceLessorAfter		
        this.continsuranceLessorAfter.setBoundLabelText(resHelper.getString("continsuranceLessorAfter.boundLabelText"));		
        this.continsuranceLessorAfter.setBoundLabelLength(100);		
        this.continsuranceLessorAfter.setBoundLabelUnderline(true);		
        this.continsuranceLessorAfter.setVisible(true);
        // contequipment		
        this.contequipment.setBoundLabelText(resHelper.getString("contequipment.boundLabelText"));		
        this.contequipment.setBoundLabelLength(100);		
        this.contequipment.setBoundLabelUnderline(true);		
        this.contequipment.setVisible(true);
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
        // contnoTaxTotalInterest		
        this.contnoTaxTotalInterest.setBoundLabelText(resHelper.getString("contnoTaxTotalInterest.boundLabelText"));		
        this.contnoTaxTotalInterest.setBoundLabelLength(100);		
        this.contnoTaxTotalInterest.setBoundLabelUnderline(true);		
        this.contnoTaxTotalInterest.setVisible(true);
        // contdeposit		
        this.contdeposit.setBoundLabelText(resHelper.getString("contdeposit.boundLabelText"));		
        this.contdeposit.setBoundLabelLength(100);		
        this.contdeposit.setBoundLabelUnderline(true);		
        this.contdeposit.setVisible(true);
        // continitialPayment		
        this.continitialPayment.setBoundLabelText(resHelper.getString("continitialPayment.boundLabelText"));		
        this.continitialPayment.setBoundLabelLength(100);		
        this.continitialPayment.setBoundLabelUnderline(true);		
        this.continitialPayment.setVisible(true);
        // conthirePurchase		
        this.conthirePurchase.setBoundLabelText(resHelper.getString("conthirePurchase.boundLabelText"));		
        this.conthirePurchase.setBoundLabelLength(100);		
        this.conthirePurchase.setBoundLabelUnderline(true);		
        this.conthirePurchase.setVisible(true);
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
        // contrebate		
        this.contrebate.setBoundLabelText(resHelper.getString("contrebate.boundLabelText"));		
        this.contrebate.setBoundLabelLength(100);		
        this.contrebate.setBoundLabelUnderline(true);		
        this.contrebate.setVisible(true);
        // contotherAmount		
        this.contotherAmount.setBoundLabelText(resHelper.getString("contotherAmount.boundLabelText"));		
        this.contotherAmount.setBoundLabelLength(100);		
        this.contotherAmount.setBoundLabelUnderline(true);		
        this.contotherAmount.setVisible(true);
        // contotherOut		
        this.contotherOut.setBoundLabelText(resHelper.getString("contotherOut.boundLabelText"));		
        this.contotherOut.setBoundLabelLength(100);		
        this.contotherOut.setBoundLabelUnderline(true);		
        this.contotherOut.setVisible(true);
        // continsuranceLessee		
        this.continsuranceLessee.setBoundLabelText(resHelper.getString("continsuranceLessee.boundLabelText"));		
        this.continsuranceLessee.setBoundLabelLength(100);		
        this.continsuranceLessee.setBoundLabelUnderline(true);		
        this.continsuranceLessee.setVisible(true);
        // continsuranceLessor		
        this.continsuranceLessor.setBoundLabelText(resHelper.getString("continsuranceLessor.boundLabelText"));		
        this.continsuranceLessor.setBoundLabelLength(100);		
        this.continsuranceLessor.setBoundLabelUnderline(true);		
        this.continsuranceLessor.setVisible(true);
        // contversionBefore		
        this.contversionBefore.setBoundLabelText(resHelper.getString("contversionBefore.boundLabelText"));		
        this.contversionBefore.setBoundLabelLength(100);		
        this.contversionBefore.setBoundLabelUnderline(true);		
        this.contversionBefore.setVisible(true);
        // contversionAfter		
        this.contversionAfter.setBoundLabelText(resHelper.getString("contversionAfter.boundLabelText"));		
        this.contversionAfter.setBoundLabelLength(100);		
        this.contversionAfter.setBoundLabelUnderline(true);		
        this.contversionAfter.setVisible(true);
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
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);		
        this.contAuditor.setBoundLabelAlignment(7);		
        this.contAuditor.setVisible(false);		
        this.contAuditor.setForeground(new java.awt.Color(0,0,0));		
        this.contAuditor.setEnabled(false);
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
        // conttenantStr		
        this.conttenantStr.setBoundLabelText(resHelper.getString("conttenantStr.boundLabelText"));		
        this.conttenantStr.setBoundLabelLength(100);		
        this.conttenantStr.setBoundLabelUnderline(true);		
        this.conttenantStr.setVisible(true);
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

        // txtbizTypeBefore		
        this.txtbizTypeBefore.setHorizontalAlignment(2);		
        this.txtbizTypeBefore.setMaxLength(80);		
        this.txtbizTypeBefore.setRequired(false);
        // pkendDateBefore		
        this.pkendDateBefore.setRequired(false);
        // pkstartDateBefore		
        this.pkstartDateBefore.setRequired(false);
        // txtnoTaxTotalRentBefore		
        this.txtnoTaxTotalRentBefore.setHorizontalAlignment(2);		
        this.txtnoTaxTotalRentBefore.setDataType(1);		
        this.txtnoTaxTotalRentBefore.setSupportedEmpty(true);		
        this.txtnoTaxTotalRentBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtnoTaxTotalRentBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtnoTaxTotalRentBefore.setPrecision(10);		
        this.txtnoTaxTotalRentBefore.setRequired(false);
        // txttotalInterestBefore		
        this.txttotalInterestBefore.setHorizontalAlignment(2);		
        this.txttotalInterestBefore.setDataType(1);		
        this.txttotalInterestBefore.setSupportedEmpty(true);		
        this.txttotalInterestBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txttotalInterestBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txttotalInterestBefore.setPrecision(10);		
        this.txttotalInterestBefore.setRequired(false);
        // txttotalRentBefore		
        this.txttotalRentBefore.setHorizontalAlignment(2);		
        this.txttotalRentBefore.setDataType(1);		
        this.txttotalRentBefore.setSupportedEmpty(true);		
        this.txttotalRentBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txttotalRentBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txttotalRentBefore.setPrecision(10);		
        this.txttotalRentBefore.setRequired(false);
        // txtequipmentBefore		
        this.txtequipmentBefore.setHorizontalAlignment(2);		
        this.txtequipmentBefore.setDataType(1);		
        this.txtequipmentBefore.setSupportedEmpty(true);		
        this.txtequipmentBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtequipmentBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtequipmentBefore.setPrecision(10);		
        this.txtequipmentBefore.setRequired(false);
        // txtdepositBefore		
        this.txtdepositBefore.setHorizontalAlignment(2);		
        this.txtdepositBefore.setDataType(1);		
        this.txtdepositBefore.setSupportedEmpty(true);		
        this.txtdepositBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtdepositBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtdepositBefore.setPrecision(10);		
        this.txtdepositBefore.setRequired(false);
        // txtinitialPaymentBefore		
        this.txtinitialPaymentBefore.setHorizontalAlignment(2);		
        this.txtinitialPaymentBefore.setDataType(1);		
        this.txtinitialPaymentBefore.setSupportedEmpty(true);		
        this.txtinitialPaymentBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtinitialPaymentBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtinitialPaymentBefore.setPrecision(10);		
        this.txtinitialPaymentBefore.setRequired(false);
        // txthirePurchaseBefore		
        this.txthirePurchaseBefore.setHorizontalAlignment(2);		
        this.txthirePurchaseBefore.setDataType(1);		
        this.txthirePurchaseBefore.setSupportedEmpty(true);		
        this.txthirePurchaseBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txthirePurchaseBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txthirePurchaseBefore.setPrecision(10);		
        this.txthirePurchaseBefore.setRequired(false);
        // txtchargeBefore		
        this.txtchargeBefore.setHorizontalAlignment(2);		
        this.txtchargeBefore.setDataType(1);		
        this.txtchargeBefore.setSupportedEmpty(true);		
        this.txtchargeBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtchargeBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtchargeBefore.setPrecision(10);		
        this.txtchargeBefore.setRequired(false);
        // txtconsultBefore		
        this.txtconsultBefore.setHorizontalAlignment(2);		
        this.txtconsultBefore.setDataType(1);		
        this.txtconsultBefore.setSupportedEmpty(true);		
        this.txtconsultBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtconsultBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtconsultBefore.setPrecision(10);		
        this.txtconsultBefore.setRequired(false);
        // txtinsuranceLesseeBefore		
        this.txtinsuranceLesseeBefore.setHorizontalAlignment(2);		
        this.txtinsuranceLesseeBefore.setDataType(1);		
        this.txtinsuranceLesseeBefore.setSupportedEmpty(true);		
        this.txtinsuranceLesseeBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtinsuranceLesseeBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtinsuranceLesseeBefore.setPrecision(10);		
        this.txtinsuranceLesseeBefore.setRequired(false);
        // txtinsuranceLessorBefore		
        this.txtinsuranceLessorBefore.setHorizontalAlignment(2);		
        this.txtinsuranceLessorBefore.setDataType(1);		
        this.txtinsuranceLessorBefore.setSupportedEmpty(true);		
        this.txtinsuranceLessorBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtinsuranceLessorBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtinsuranceLessorBefore.setPrecision(10);		
        this.txtinsuranceLessorBefore.setRequired(false);
        // txtrebateBefore		
        this.txtrebateBefore.setHorizontalAlignment(2);		
        this.txtrebateBefore.setDataType(1);		
        this.txtrebateBefore.setSupportedEmpty(true);		
        this.txtrebateBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtrebateBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtrebateBefore.setPrecision(10);		
        this.txtrebateBefore.setRequired(false);
        // txtotherAmountBefore		
        this.txtotherAmountBefore.setHorizontalAlignment(2);		
        this.txtotherAmountBefore.setDataType(1);		
        this.txtotherAmountBefore.setSupportedEmpty(true);		
        this.txtotherAmountBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtotherAmountBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtotherAmountBefore.setPrecision(10);		
        this.txtotherAmountBefore.setRequired(false);
        // txtotherOutBefore		
        this.txtotherOutBefore.setHorizontalAlignment(2);		
        this.txtotherOutBefore.setDataType(1);		
        this.txtotherOutBefore.setSupportedEmpty(true);		
        this.txtotherOutBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtotherOutBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtotherOutBefore.setPrecision(10);		
        this.txtotherOutBefore.setRequired(false);
        // prmtbizTypeAfter		
        this.prmtbizTypeAfter.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");		
        this.prmtbizTypeAfter.setEditable(true);		
        this.prmtbizTypeAfter.setDisplayFormat("$name$");		
        this.prmtbizTypeAfter.setEditFormat("$number$");		
        this.prmtbizTypeAfter.setCommitFormat("$number$");		
        this.prmtbizTypeAfter.setRequired(false);
        // pkstartDateAfter		
        this.pkstartDateAfter.setRequired(false);
        // pkendDateAfter		
        this.pkendDateAfter.setRequired(false);
        // txtequipmentAfter		
        this.txtequipmentAfter.setHorizontalAlignment(2);		
        this.txtequipmentAfter.setDataType(1);		
        this.txtequipmentAfter.setSupportedEmpty(true);		
        this.txtequipmentAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtequipmentAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtequipmentAfter.setPrecision(2);		
        this.txtequipmentAfter.setRequired(false);
        // txttotalRentAfter		
        this.txttotalRentAfter.setHorizontalAlignment(2);		
        this.txttotalRentAfter.setDataType(1);		
        this.txttotalRentAfter.setSupportedEmpty(true);		
        this.txttotalRentAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalRentAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalRentAfter.setPrecision(2);		
        this.txttotalRentAfter.setRequired(false);
        // txttotalInterestAfter		
        this.txttotalInterestAfter.setHorizontalAlignment(2);		
        this.txttotalInterestAfter.setDataType(1);		
        this.txttotalInterestAfter.setSupportedEmpty(true);		
        this.txttotalInterestAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalInterestAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalInterestAfter.setPrecision(2);		
        this.txttotalInterestAfter.setRequired(false);
        // txtnoTaxTotalInterestAfter		
        this.txtnoTaxTotalInterestAfter.setHorizontalAlignment(2);		
        this.txtnoTaxTotalInterestAfter.setDataType(1);		
        this.txtnoTaxTotalInterestAfter.setSupportedEmpty(true);		
        this.txtnoTaxTotalInterestAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtnoTaxTotalInterestAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtnoTaxTotalInterestAfter.setPrecision(2);		
        this.txtnoTaxTotalInterestAfter.setRequired(false);
        // txtdepositAfter		
        this.txtdepositAfter.setHorizontalAlignment(2);		
        this.txtdepositAfter.setDataType(1);		
        this.txtdepositAfter.setSupportedEmpty(true);		
        this.txtdepositAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtdepositAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtdepositAfter.setPrecision(2);		
        this.txtdepositAfter.setRequired(false);
        // txtinitialPaymentAfter		
        this.txtinitialPaymentAfter.setHorizontalAlignment(2);		
        this.txtinitialPaymentAfter.setDataType(1);		
        this.txtinitialPaymentAfter.setSupportedEmpty(true);		
        this.txtinitialPaymentAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinitialPaymentAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinitialPaymentAfter.setPrecision(2);		
        this.txtinitialPaymentAfter.setRequired(false);
        // txthirePurchaseAfter		
        this.txthirePurchaseAfter.setHorizontalAlignment(2);		
        this.txthirePurchaseAfter.setDataType(1);		
        this.txthirePurchaseAfter.setSupportedEmpty(true);		
        this.txthirePurchaseAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txthirePurchaseAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txthirePurchaseAfter.setPrecision(2);		
        this.txthirePurchaseAfter.setRequired(false);
        // txtchargeAfter		
        this.txtchargeAfter.setHorizontalAlignment(2);		
        this.txtchargeAfter.setDataType(1);		
        this.txtchargeAfter.setSupportedEmpty(true);		
        this.txtchargeAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtchargeAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtchargeAfter.setPrecision(2);		
        this.txtchargeAfter.setRequired(false);
        // txtconsultAfter		
        this.txtconsultAfter.setHorizontalAlignment(2);		
        this.txtconsultAfter.setDataType(1);		
        this.txtconsultAfter.setSupportedEmpty(true);		
        this.txtconsultAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtconsultAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtconsultAfter.setPrecision(2);		
        this.txtconsultAfter.setRequired(false);
        // txtrebateAfter		
        this.txtrebateAfter.setHorizontalAlignment(2);		
        this.txtrebateAfter.setDataType(1);		
        this.txtrebateAfter.setSupportedEmpty(true);		
        this.txtrebateAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtrebateAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtrebateAfter.setPrecision(2);		
        this.txtrebateAfter.setRequired(false);
        // txtotherAmountAfter		
        this.txtotherAmountAfter.setHorizontalAlignment(2);		
        this.txtotherAmountAfter.setDataType(1);		
        this.txtotherAmountAfter.setSupportedEmpty(true);		
        this.txtotherAmountAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherAmountAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherAmountAfter.setPrecision(2);		
        this.txtotherAmountAfter.setRequired(false);
        // txtotherOutAfter		
        this.txtotherOutAfter.setHorizontalAlignment(2);		
        this.txtotherOutAfter.setDataType(1);		
        this.txtotherOutAfter.setSupportedEmpty(true);		
        this.txtotherOutAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherOutAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherOutAfter.setPrecision(2);		
        this.txtotherOutAfter.setRequired(false);
        // txtinsuranceLesseeAfter		
        this.txtinsuranceLesseeAfter.setHorizontalAlignment(2);		
        this.txtinsuranceLesseeAfter.setDataType(1);		
        this.txtinsuranceLesseeAfter.setSupportedEmpty(true);		
        this.txtinsuranceLesseeAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLesseeAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLesseeAfter.setPrecision(2);		
        this.txtinsuranceLesseeAfter.setRequired(false);
        // txtinsuranceLessorAfter		
        this.txtinsuranceLessorAfter.setHorizontalAlignment(2);		
        this.txtinsuranceLessorAfter.setDataType(1);		
        this.txtinsuranceLessorAfter.setSupportedEmpty(true);		
        this.txtinsuranceLessorAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLessorAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLessorAfter.setPrecision(2);		
        this.txtinsuranceLessorAfter.setRequired(false);
        // txtequipment		
        this.txtequipment.setHorizontalAlignment(2);		
        this.txtequipment.setDataType(1);		
        this.txtequipment.setSupportedEmpty(true);		
        this.txtequipment.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtequipment.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtequipment.setPrecision(2);		
        this.txtequipment.setRequired(false);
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
        // txtnoTaxTotalInterest		
        this.txtnoTaxTotalInterest.setHorizontalAlignment(2);		
        this.txtnoTaxTotalInterest.setDataType(1);		
        this.txtnoTaxTotalInterest.setSupportedEmpty(true);		
        this.txtnoTaxTotalInterest.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtnoTaxTotalInterest.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtnoTaxTotalInterest.setPrecision(2);		
        this.txtnoTaxTotalInterest.setRequired(false);
        // txtdeposit		
        this.txtdeposit.setHorizontalAlignment(2);		
        this.txtdeposit.setDataType(1);		
        this.txtdeposit.setSupportedEmpty(true);		
        this.txtdeposit.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtdeposit.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtdeposit.setPrecision(2);		
        this.txtdeposit.setRequired(false);
        // txtinitialPayment		
        this.txtinitialPayment.setHorizontalAlignment(2);		
        this.txtinitialPayment.setDataType(1);		
        this.txtinitialPayment.setSupportedEmpty(true);		
        this.txtinitialPayment.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinitialPayment.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinitialPayment.setPrecision(2);		
        this.txtinitialPayment.setRequired(false);
        // txthirePurchase		
        this.txthirePurchase.setHorizontalAlignment(2);		
        this.txthirePurchase.setDataType(1);		
        this.txthirePurchase.setSupportedEmpty(true);		
        this.txthirePurchase.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txthirePurchase.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txthirePurchase.setPrecision(2);		
        this.txthirePurchase.setRequired(false);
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
        // txtrebate		
        this.txtrebate.setHorizontalAlignment(2);		
        this.txtrebate.setDataType(1);		
        this.txtrebate.setSupportedEmpty(true);		
        this.txtrebate.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtrebate.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtrebate.setPrecision(2);		
        this.txtrebate.setRequired(false);
        // txtotherAmount		
        this.txtotherAmount.setHorizontalAlignment(2);		
        this.txtotherAmount.setDataType(1);		
        this.txtotherAmount.setSupportedEmpty(true);		
        this.txtotherAmount.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherAmount.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherAmount.setPrecision(2);		
        this.txtotherAmount.setRequired(false);
        // txtotherOut		
        this.txtotherOut.setHorizontalAlignment(2);		
        this.txtotherOut.setDataType(1);		
        this.txtotherOut.setSupportedEmpty(true);		
        this.txtotherOut.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherOut.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherOut.setPrecision(2);		
        this.txtotherOut.setRequired(false);
        // txtinsuranceLessee		
        this.txtinsuranceLessee.setHorizontalAlignment(2);		
        this.txtinsuranceLessee.setDataType(1);		
        this.txtinsuranceLessee.setSupportedEmpty(true);		
        this.txtinsuranceLessee.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLessee.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLessee.setPrecision(2);		
        this.txtinsuranceLessee.setRequired(false);
        // txtinsuranceLessor		
        this.txtinsuranceLessor.setHorizontalAlignment(2);		
        this.txtinsuranceLessor.setDataType(1);		
        this.txtinsuranceLessor.setSupportedEmpty(true);		
        this.txtinsuranceLessor.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLessor.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLessor.setPrecision(2);		
        this.txtinsuranceLessor.setRequired(false);
        // txtversionBefore		
        this.txtversionBefore.setHorizontalAlignment(2);		
        this.txtversionBefore.setDataType(1);		
        this.txtversionBefore.setSupportedEmpty(true);		
        this.txtversionBefore.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtversionBefore.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtversionBefore.setPrecision(10);		
        this.txtversionBefore.setRequired(false);
        // txtversionAfter		
        this.txtversionAfter.setHorizontalAlignment(2);		
        this.txtversionAfter.setDataType(1);		
        this.txtversionAfter.setSupportedEmpty(true);		
        this.txtversionAfter.setMinimumValue( new java.math.BigDecimal("-1.0E27"));		
        this.txtversionAfter.setMaximumValue( new java.math.BigDecimal("1.0E27"));		
        this.txtversionAfter.setPrecision(1);		
        this.txtversionAfter.setRequired(false);
        // prmtCreator		
        this.prmtCreator.setEnabled(false);		
        this.prmtCreator.setVisible(false);		
        this.prmtCreator.setRequired(false);		
        this.prmtCreator.setForeground(new java.awt.Color(0,0,0));
        // kDDateCreateTime		
        this.kDDateCreateTime.setTimeEnabled(true);		
        this.kDDateCreateTime.setEnabled(false);		
        this.kDDateCreateTime.setVisible(false);		
        this.kDDateCreateTime.setRequired(false);		
        this.kDDateCreateTime.setForeground(new java.awt.Color(0,0,0));
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);		
        this.prmtAuditor.setVisible(false);		
        this.prmtAuditor.setRequired(false);		
        this.prmtAuditor.setForeground(new java.awt.Color(0,0,0));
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
        // txttenantStr		
        this.txttenantStr.setHorizontalAlignment(2);		
        this.txttenantStr.setMaxLength(255);		
        this.txttenantStr.setRequired(false);
        // pkreceDate		
        this.pkreceDate.setRequired(false);		
        this.pkreceDate.setEnabled(false);
        // txterrorMsg4Voucher		
        this.txterrorMsg4Voucher.setVisible(false);		
        this.txterrorMsg4Voucher.setHorizontalAlignment(2);		
        this.txterrorMsg4Voucher.setMaxLength(200);		
        this.txterrorMsg4Voucher.setRequired(false);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contdepart		
        this.contdepart.setBoundLabelText(resHelper.getString("contdepart.boundLabelText"));		
        this.contdepart.setBoundLabelLength(100);		
        this.contdepart.setBoundLabelUnderline(true);		
        this.contdepart.setVisible(true);
        // conttenant		
        this.conttenant.setBoundLabelText(resHelper.getString("conttenant.boundLabelText"));		
        this.conttenant.setBoundLabelLength(100);		
        this.conttenant.setBoundLabelUnderline(true);		
        this.conttenant.setVisible(true);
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
        // contbizDepart		
        this.contbizDepart.setBoundLabelText(resHelper.getString("contbizDepart.boundLabelText"));		
        this.contbizDepart.setBoundLabelLength(100);		
        this.contbizDepart.setBoundLabelUnderline(true);		
        this.contbizDepart.setVisible(true);
        // contsubBizDepart		
        this.contsubBizDepart.setBoundLabelText(resHelper.getString("contsubBizDepart.boundLabelText"));		
        this.contsubBizDepart.setBoundLabelLength(100);		
        this.contsubBizDepart.setBoundLabelUnderline(true);		
        this.contsubBizDepart.setVisible(true);
        // contsourceSys		
        this.contsourceSys.setBoundLabelText(resHelper.getString("contsourceSys.boundLabelText"));		
        this.contsourceSys.setBoundLabelLength(100);		
        this.contsourceSys.setBoundLabelUnderline(true);		
        this.contsourceSys.setVisible(true);
        // contprojectName		
        this.contprojectName.setBoundLabelText(resHelper.getString("contprojectName.boundLabelText"));		
        this.contprojectName.setBoundLabelLength(100);		
        this.contprojectName.setBoundLabelUnderline(true);		
        this.contprojectName.setVisible(true);
        // contperiodType		
        this.contperiodType.setBoundLabelText(resHelper.getString("contperiodType.boundLabelText"));		
        this.contperiodType.setBoundLabelLength(100);		
        this.contperiodType.setBoundLabelUnderline(true);		
        this.contperiodType.setVisible(true);
        // contalsoRentInt		
        this.contalsoRentInt.setBoundLabelText(resHelper.getString("contalsoRentInt.boundLabelText"));		
        this.contalsoRentInt.setBoundLabelLength(100);		
        this.contalsoRentInt.setBoundLabelUnderline(true);		
        this.contalsoRentInt.setVisible(true);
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
        // conttaxPayerType		
        this.conttaxPayerType.setBoundLabelText(resHelper.getString("conttaxPayerType.boundLabelText"));		
        this.conttaxPayerType.setBoundLabelLength(100);		
        this.conttaxPayerType.setBoundLabelUnderline(true);		
        this.conttaxPayerType.setVisible(true);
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
        // contIRR_ele		
        this.contIRR_ele.setBoundLabelText(resHelper.getString("contIRR_ele.boundLabelText"));		
        this.contIRR_ele.setBoundLabelLength(100);		
        this.contIRR_ele.setBoundLabelUnderline(true);		
        this.contIRR_ele.setVisible(true);
        // contXIRR_ele		
        this.contXIRR_ele.setBoundLabelText(resHelper.getString("contXIRR_ele.boundLabelText"));		
        this.contXIRR_ele.setBoundLabelLength(100);		
        this.contXIRR_ele.setBoundLabelUnderline(true);		
        this.contXIRR_ele.setVisible(true);
        // contadjustInterestWay_ele		
        this.contadjustInterestWay_ele.setBoundLabelText(resHelper.getString("contadjustInterestWay_ele.boundLabelText"));		
        this.contadjustInterestWay_ele.setBoundLabelLength(100);		
        this.contadjustInterestWay_ele.setBoundLabelUnderline(true);		
        this.contadjustInterestWay_ele.setVisible(true);
        // contadjustInterestTime_ele		
        this.contadjustInterestTime_ele.setBoundLabelText(resHelper.getString("contadjustInterestTime_ele.boundLabelText"));		
        this.contadjustInterestTime_ele.setBoundLabelLength(100);		
        this.contadjustInterestTime_ele.setBoundLabelUnderline(true);		
        this.contadjustInterestTime_ele.setVisible(true);
        // continterestRate_ele		
        this.continterestRate_ele.setBoundLabelText(resHelper.getString("continterestRate_ele.boundLabelText"));		
        this.continterestRate_ele.setBoundLabelLength(100);		
        this.continterestRate_ele.setBoundLabelUnderline(true);		
        this.continterestRate_ele.setVisible(true);
        // contoldId		
        this.contoldId.setBoundLabelText(resHelper.getString("contoldId.boundLabelText"));		
        this.contoldId.setBoundLabelLength(100);		
        this.contoldId.setBoundLabelUnderline(true);		
        this.contoldId.setVisible(true);
        // contnewId		
        this.contnewId.setBoundLabelText(resHelper.getString("contnewId.boundLabelText"));		
        this.contnewId.setBoundLabelLength(100);		
        this.contnewId.setBoundLabelUnderline(true);		
        this.contnewId.setVisible(true);
        // contnetfinancing		
        this.contnetfinancing.setBoundLabelText(resHelper.getString("contnetfinancing.boundLabelText"));		
        this.contnetfinancing.setBoundLabelLength(100);		
        this.contnetfinancing.setBoundLabelUnderline(true);		
        this.contnetfinancing.setVisible(true);
        // chkneedCalIncome		
        this.chkneedCalIncome.setText(resHelper.getString("chkneedCalIncome.text"));		
        this.chkneedCalIncome.setHorizontalAlignment(2);
        // chkisStart		
        this.chkisStart.setText(resHelper.getString("chkisStart.text"));		
        this.chkisStart.setHorizontalAlignment(2);
        // contbizDepartStr		
        this.contbizDepartStr.setBoundLabelText(resHelper.getString("contbizDepartStr.boundLabelText"));		
        this.contbizDepartStr.setBoundLabelLength(100);		
        this.contbizDepartStr.setBoundLabelUnderline(true);		
        this.contbizDepartStr.setVisible(true);
        // contdepartStr		
        this.contdepartStr.setBoundLabelText(resHelper.getString("contdepartStr.boundLabelText"));		
        this.contdepartStr.setBoundLabelLength(100);		
        this.contdepartStr.setBoundLabelUnderline(true);		
        this.contdepartStr.setVisible(true);
        // contsubBizDepartStr		
        this.contsubBizDepartStr.setBoundLabelText(resHelper.getString("contsubBizDepartStr.boundLabelText"));		
        this.contsubBizDepartStr.setBoundLabelLength(100);		
        this.contsubBizDepartStr.setBoundLabelUnderline(true);		
        this.contsubBizDepartStr.setVisible(true);
        // contadjInterestId		
        this.contadjInterestId.setBoundLabelText(resHelper.getString("contadjInterestId.boundLabelText"));		
        this.contadjInterestId.setBoundLabelLength(100);		
        this.contadjInterestId.setBoundLabelUnderline(true);		
        this.contadjInterestId.setVisible(true);
        // contadjTaxId		
        this.contadjTaxId.setBoundLabelText(resHelper.getString("contadjTaxId.boundLabelText"));		
        this.contadjTaxId.setBoundLabelLength(100);		
        this.contadjTaxId.setBoundLabelUnderline(true);		
        this.contadjTaxId.setVisible(true);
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
        // chkisShare		
        this.chkisShare.setText(resHelper.getString("chkisShare.text"));		
        this.chkisShare.setHorizontalAlignment(2);
        // chkisIncomeEdited		
        this.chkisIncomeEdited.setText(resHelper.getString("chkisIncomeEdited.text"));		
        this.chkisIncomeEdited.setHorizontalAlignment(2);
        // conteleasingId		
        this.conteleasingId.setBoundLabelText(resHelper.getString("conteleasingId.boundLabelText"));		
        this.conteleasingId.setBoundLabelLength(100);		
        this.conteleasingId.setBoundLabelUnderline(true);		
        this.conteleasingId.setVisible(true);
        // contprojectNumber		
        this.contprojectNumber.setBoundLabelText(resHelper.getString("contprojectNumber.boundLabelText"));		
        this.contprojectNumber.setBoundLabelLength(100);		
        this.contprojectNumber.setBoundLabelUnderline(true);		
        this.contprojectNumber.setVisible(true);
        // chkisElectronicInvoice		
        this.chkisElectronicInvoice.setText(resHelper.getString("chkisElectronicInvoice.text"));		
        this.chkisElectronicInvoice.setHorizontalAlignment(2);
        // chkisImport		
        this.chkisImport.setText(resHelper.getString("chkisImport.text"));		
        this.chkisImport.setHorizontalAlignment(2);
        // contproject		
        this.contproject.setBoundLabelText(resHelper.getString("contproject.boundLabelText"));		
        this.contproject.setBoundLabelLength(100);		
        this.contproject.setBoundLabelUnderline(true);		
        this.contproject.setVisible(true);
        // continterestState		
        this.continterestState.setBoundLabelText(resHelper.getString("continterestState.boundLabelText"));		
        this.continterestState.setBoundLabelLength(100);		
        this.continterestState.setBoundLabelUnderline(true);		
        this.continterestState.setVisible(true);
        // contprovince		
        this.contprovince.setBoundLabelText(resHelper.getString("contprovince.boundLabelText"));		
        this.contprovince.setBoundLabelLength(100);		
        this.contprovince.setBoundLabelUnderline(true);		
        this.contprovince.setVisible(true);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$number$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // prmtdepart		
        this.prmtdepart.setQueryInfo("com.kingdee.eas.custom.basedata.app.DepartmentQuery");		
        this.prmtdepart.setEditable(true);		
        this.prmtdepart.setDisplayFormat("$name$");		
        this.prmtdepart.setEditFormat("$number$");		
        this.prmtdepart.setCommitFormat("$number$");		
        this.prmtdepart.setRequired(false);
        // prmttenant		
        this.prmttenant.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");		
        this.prmttenant.setEditable(true);		
        this.prmttenant.setDisplayFormat("$name$");		
        this.prmttenant.setEditFormat("$number$");		
        this.prmttenant.setCommitFormat("$number$");		
        this.prmttenant.setRequired(false);
        // txtadjustInterestWay		
        this.txtadjustInterestWay.setHorizontalAlignment(2);		
        this.txtadjustInterestWay.setMaxLength(100);		
        this.txtadjustInterestWay.setRequired(false);
        // txtadjustInterestTime		
        this.txtadjustInterestTime.setHorizontalAlignment(2);		
        this.txtadjustInterestTime.setMaxLength(100);		
        this.txtadjustInterestTime.setRequired(false);
        // prmtbizDepart		
        this.prmtbizDepart.setQueryInfo("com.kingdee.eas.basedata.org.app.AdminItemQuery");		
        this.prmtbizDepart.setEditable(true);		
        this.prmtbizDepart.setDisplayFormat("$name$");		
        this.prmtbizDepart.setEditFormat("$number$");		
        this.prmtbizDepart.setCommitFormat("$number$");		
        this.prmtbizDepart.setRequired(false);
        // prmtsubBizDepart		
        this.prmtsubBizDepart.setQueryInfo("com.kingdee.eas.basedata.org.app.AdminItemQuery");		
        this.prmtsubBizDepart.setEditable(true);		
        this.prmtsubBizDepart.setDisplayFormat("$name$");		
        this.prmtsubBizDepart.setEditFormat("$number$");		
        this.prmtsubBizDepart.setCommitFormat("$number$");		
        this.prmtsubBizDepart.setRequired(false);
        // txtsourceSys		
        this.txtsourceSys.setHorizontalAlignment(2);		
        this.txtsourceSys.setMaxLength(100);		
        this.txtsourceSys.setRequired(false);
        // txtprojectName		
        this.txtprojectName.setHorizontalAlignment(2);		
        this.txtprojectName.setMaxLength(100);		
        this.txtprojectName.setRequired(false);
        // txtperiodType		
        this.txtperiodType.setHorizontalAlignment(2);		
        this.txtperiodType.setMaxLength(100);		
        this.txtperiodType.setRequired(false);
        // txtalsoRentInt		
        this.txtalsoRentInt.setHorizontalAlignment(2);		
        this.txtalsoRentInt.setMaxLength(100);		
        this.txtalsoRentInt.setRequired(false);
        // invType		
        this.invType.addItems(EnumUtils.getEnumList("com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum").toArray());		
        this.invType.setRequired(false);
        // txtaddress		
        this.txtaddress.setHorizontalAlignment(2);		
        this.txtaddress.setMaxLength(100);		
        this.txtaddress.setRequired(false);
        // taxPayerType		
        this.taxPayerType.addItems(EnumUtils.getEnumList("com.kingdee.eas.tm.im.TaxpayerTypeEnum").toArray());		
        this.taxPayerType.setRequired(false);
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
        // txtIRR		
        this.txtIRR.setHorizontalAlignment(2);		
        this.txtIRR.setDataType(1);		
        this.txtIRR.setSupportedEmpty(true);		
        this.txtIRR.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtIRR.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtIRR.setPrecision(2);		
        this.txtIRR.setRequired(false);
        // txtXIRR		
        this.txtXIRR.setHorizontalAlignment(2);		
        this.txtXIRR.setDataType(1);		
        this.txtXIRR.setSupportedEmpty(true);		
        this.txtXIRR.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtXIRR.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtXIRR.setPrecision(2);		
        this.txtXIRR.setRequired(false);
        // txtinterestRate		
        this.txtinterestRate.setHorizontalAlignment(2);		
        this.txtinterestRate.setDataType(1);		
        this.txtinterestRate.setSupportedEmpty(true);		
        this.txtinterestRate.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtinterestRate.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtinterestRate.setPrecision(2);		
        this.txtinterestRate.setRequired(false);
        // txtIRR_ele		
        this.txtIRR_ele.setHorizontalAlignment(2);		
        this.txtIRR_ele.setDataType(1);		
        this.txtIRR_ele.setSupportedEmpty(true);		
        this.txtIRR_ele.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtIRR_ele.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtIRR_ele.setPrecision(2);		
        this.txtIRR_ele.setRequired(false);
        // txtXIRR_ele		
        this.txtXIRR_ele.setHorizontalAlignment(2);		
        this.txtXIRR_ele.setDataType(1);		
        this.txtXIRR_ele.setSupportedEmpty(true);		
        this.txtXIRR_ele.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtXIRR_ele.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtXIRR_ele.setPrecision(2);		
        this.txtXIRR_ele.setRequired(false);
        // txtadjustInterestWay_ele		
        this.txtadjustInterestWay_ele.setHorizontalAlignment(2);		
        this.txtadjustInterestWay_ele.setMaxLength(100);		
        this.txtadjustInterestWay_ele.setRequired(false);
        // txtadjustInterestTime_ele		
        this.txtadjustInterestTime_ele.setHorizontalAlignment(2);		
        this.txtadjustInterestTime_ele.setMaxLength(100);		
        this.txtadjustInterestTime_ele.setRequired(false);
        // txtinterestRate_ele		
        this.txtinterestRate_ele.setHorizontalAlignment(2);		
        this.txtinterestRate_ele.setDataType(1);		
        this.txtinterestRate_ele.setSupportedEmpty(true);		
        this.txtinterestRate_ele.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtinterestRate_ele.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtinterestRate_ele.setPrecision(2);		
        this.txtinterestRate_ele.setRequired(false);
        // txtoldId		
        this.txtoldId.setHorizontalAlignment(2);		
        this.txtoldId.setMaxLength(100);		
        this.txtoldId.setRequired(false);
        // txtnewId		
        this.txtnewId.setHorizontalAlignment(2);		
        this.txtnewId.setMaxLength(100);		
        this.txtnewId.setRequired(false);
        // txtnetfinancing		
        this.txtnetfinancing.setHorizontalAlignment(2);		
        this.txtnetfinancing.setDataType(1);		
        this.txtnetfinancing.setSupportedEmpty(true);		
        this.txtnetfinancing.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtnetfinancing.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtnetfinancing.setPrecision(2);		
        this.txtnetfinancing.setRequired(false);
        // txtbizDepartStr		
        this.txtbizDepartStr.setHorizontalAlignment(2);		
        this.txtbizDepartStr.setMaxLength(100);		
        this.txtbizDepartStr.setRequired(false);
        // txtdepartStr		
        this.txtdepartStr.setHorizontalAlignment(2);		
        this.txtdepartStr.setMaxLength(100);		
        this.txtdepartStr.setRequired(false);
        // txtsubBizDepartStr		
        this.txtsubBizDepartStr.setHorizontalAlignment(2);		
        this.txtsubBizDepartStr.setMaxLength(100);		
        this.txtsubBizDepartStr.setRequired(false);
        // txtadjInterestId		
        this.txtadjInterestId.setHorizontalAlignment(2);		
        this.txtadjInterestId.setMaxLength(100);		
        this.txtadjInterestId.setRequired(false);
        // txtadjTaxId		
        this.txtadjTaxId.setHorizontalAlignment(2);		
        this.txtadjTaxId.setMaxLength(100);		
        this.txtadjTaxId.setRequired(false);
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
        // txteleasingId		
        this.txteleasingId.setHorizontalAlignment(2);		
        this.txteleasingId.setMaxLength(100);		
        this.txteleasingId.setRequired(false);
        // txtprojectNumber		
        this.txtprojectNumber.setHorizontalAlignment(2);		
        this.txtprojectNumber.setMaxLength(100);		
        this.txtprojectNumber.setRequired(false);
        // prmtproject		
        this.prmtproject.setQueryInfo("com.kingdee.eas.basedata.master.auxacct.app.GeneralAsstActTypeQuery");		
        this.prmtproject.setEditable(true);		
        this.prmtproject.setDisplayFormat("$name$");		
        this.prmtproject.setEditFormat("$number$");		
        this.prmtproject.setCommitFormat("$number$");		
        this.prmtproject.setRequired(false);
        // interestState		
        this.interestState.setVisible(true);		
        this.interestState.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.interestState").toArray());		
        this.interestState.setRequired(false);
        // txtprovince		
        this.txtprovince.setVisible(true);		
        this.txtprovince.setHorizontalAlignment(2);		
        this.txtprovince.setMaxLength(100);		
        this.txtprovince.setRequired(false);
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol8\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol10\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol11\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol12\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol13\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol14\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol15\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol16\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol17\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol21\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol22\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol23\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol24\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"issueBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"rentDateBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"rentBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"principalBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"interestBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"issueAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"rentDateAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"rentAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"principalAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"interestAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"taxRate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"noTaxInterestBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /><t:Column t:key=\"noTaxInterestAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol13\" /><t:Column t:key=\"amountAdjBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol14\" /><t:Column t:key=\"amountAdjAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol15\" /><t:Column t:key=\"ratioAdjBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol16\" /><t:Column t:key=\"ratioAdjAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol17\" /><t:Column t:key=\"planIdBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"planIdAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"taxRateInfo\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"taxRateAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol21\" /><t:Column t:key=\"revAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"22\" t:styleID=\"sCol22\" /><t:Column t:key=\"marginAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"23\" t:styleID=\"sCol23\" /><t:Column t:key=\"putPayAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"24\" t:styleID=\"sCol24\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{issueBefore}</t:Cell><t:Cell>$Resource{rentDateBefore}</t:Cell><t:Cell>$Resource{rentBefore}</t:Cell><t:Cell>$Resource{principalBefore}</t:Cell><t:Cell>$Resource{interestBefore}</t:Cell><t:Cell>$Resource{issueAfter}</t:Cell><t:Cell>$Resource{rentDateAfter}</t:Cell><t:Cell>$Resource{rentAfter}</t:Cell><t:Cell>$Resource{principalAfter}</t:Cell><t:Cell>$Resource{interestAfter}</t:Cell><t:Cell>$Resource{taxRate}</t:Cell><t:Cell>$Resource{noTaxInterestBefore}</t:Cell><t:Cell>$Resource{noTaxInterestAfter}</t:Cell><t:Cell>$Resource{amountAdjBefore}</t:Cell><t:Cell>$Resource{amountAdjAfter}</t:Cell><t:Cell>$Resource{ratioAdjBefore}</t:Cell><t:Cell>$Resource{ratioAdjAfter}</t:Cell><t:Cell>$Resource{planIdBefore}</t:Cell><t:Cell>$Resource{planIdAfter}</t:Cell><t:Cell>$Resource{taxRateInfo}</t:Cell><t:Cell>$Resource{taxRateAfter}</t:Cell><t:Cell>$Resource{revAmount}</t:Cell><t:Cell>$Resource{marginAmount}</t:Cell><t:Cell>$Resource{putPayAmount}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));

                this.kdtEntrys.putBindContents("editData",new String[] {"id","issueBefore","rentDateBefore","rentBefore","principalBefore","interestBefore","issueAfter","rentDateAfter","rentAfter","principalAfter","interestAfter","taxRate","noTaxInterestBefore","noTaxInterestAfter","amountAdjBefore","amountAdjAfter","ratioAdjBefore","ratioAdjAfter","planIdBefore","planIdAfter","taxRateInfo","taxRateAfter","revAmount","marginAmount","putPayAmount"});


        this.kdtEntrys.checkParsed();
        KDTextField kdtEntrys_issueBefore_TextField = new KDTextField();
        kdtEntrys_issueBefore_TextField.setName("kdtEntrys_issueBefore_TextField");
        kdtEntrys_issueBefore_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_issueBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_issueBefore_TextField);
        this.kdtEntrys.getColumn("issueBefore").setEditor(kdtEntrys_issueBefore_CellEditor);
        KDDatePicker kdtEntrys_rentDateBefore_DatePicker = new KDDatePicker();
        kdtEntrys_rentDateBefore_DatePicker.setName("kdtEntrys_rentDateBefore_DatePicker");
        kdtEntrys_rentDateBefore_DatePicker.setVisible(true);
        kdtEntrys_rentDateBefore_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_rentDateBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_rentDateBefore_DatePicker);
        this.kdtEntrys.getColumn("rentDateBefore").setEditor(kdtEntrys_rentDateBefore_CellEditor);
        KDFormattedTextField kdtEntrys_rentBefore_TextField = new KDFormattedTextField();
        kdtEntrys_rentBefore_TextField.setName("kdtEntrys_rentBefore_TextField");
        kdtEntrys_rentBefore_TextField.setVisible(true);
        kdtEntrys_rentBefore_TextField.setEditable(true);
        kdtEntrys_rentBefore_TextField.setHorizontalAlignment(2);
        kdtEntrys_rentBefore_TextField.setDataType(1);
        	kdtEntrys_rentBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_rentBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_rentBefore_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_rentBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_rentBefore_TextField);
        this.kdtEntrys.getColumn("rentBefore").setEditor(kdtEntrys_rentBefore_CellEditor);
        KDFormattedTextField kdtEntrys_principalBefore_TextField = new KDFormattedTextField();
        kdtEntrys_principalBefore_TextField.setName("kdtEntrys_principalBefore_TextField");
        kdtEntrys_principalBefore_TextField.setVisible(true);
        kdtEntrys_principalBefore_TextField.setEditable(true);
        kdtEntrys_principalBefore_TextField.setHorizontalAlignment(2);
        kdtEntrys_principalBefore_TextField.setDataType(1);
        	kdtEntrys_principalBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_principalBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_principalBefore_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_principalBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_principalBefore_TextField);
        this.kdtEntrys.getColumn("principalBefore").setEditor(kdtEntrys_principalBefore_CellEditor);
        KDFormattedTextField kdtEntrys_interestBefore_TextField = new KDFormattedTextField();
        kdtEntrys_interestBefore_TextField.setName("kdtEntrys_interestBefore_TextField");
        kdtEntrys_interestBefore_TextField.setVisible(true);
        kdtEntrys_interestBefore_TextField.setEditable(true);
        kdtEntrys_interestBefore_TextField.setHorizontalAlignment(2);
        kdtEntrys_interestBefore_TextField.setDataType(1);
        	kdtEntrys_interestBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_interestBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_interestBefore_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_interestBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_interestBefore_TextField);
        this.kdtEntrys.getColumn("interestBefore").setEditor(kdtEntrys_interestBefore_CellEditor);
        KDTextField kdtEntrys_issueAfter_TextField = new KDTextField();
        kdtEntrys_issueAfter_TextField.setName("kdtEntrys_issueAfter_TextField");
        kdtEntrys_issueAfter_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_issueAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_issueAfter_TextField);
        this.kdtEntrys.getColumn("issueAfter").setEditor(kdtEntrys_issueAfter_CellEditor);
        KDDatePicker kdtEntrys_rentDateAfter_DatePicker = new KDDatePicker();
        kdtEntrys_rentDateAfter_DatePicker.setName("kdtEntrys_rentDateAfter_DatePicker");
        kdtEntrys_rentDateAfter_DatePicker.setVisible(true);
        kdtEntrys_rentDateAfter_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_rentDateAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_rentDateAfter_DatePicker);
        this.kdtEntrys.getColumn("rentDateAfter").setEditor(kdtEntrys_rentDateAfter_CellEditor);
        KDFormattedTextField kdtEntrys_rentAfter_TextField = new KDFormattedTextField();
        kdtEntrys_rentAfter_TextField.setName("kdtEntrys_rentAfter_TextField");
        kdtEntrys_rentAfter_TextField.setVisible(true);
        kdtEntrys_rentAfter_TextField.setEditable(true);
        kdtEntrys_rentAfter_TextField.setHorizontalAlignment(2);
        kdtEntrys_rentAfter_TextField.setDataType(1);
        	kdtEntrys_rentAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_rentAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_rentAfter_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_rentAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_rentAfter_TextField);
        this.kdtEntrys.getColumn("rentAfter").setEditor(kdtEntrys_rentAfter_CellEditor);
        KDFormattedTextField kdtEntrys_principalAfter_TextField = new KDFormattedTextField();
        kdtEntrys_principalAfter_TextField.setName("kdtEntrys_principalAfter_TextField");
        kdtEntrys_principalAfter_TextField.setVisible(true);
        kdtEntrys_principalAfter_TextField.setEditable(true);
        kdtEntrys_principalAfter_TextField.setHorizontalAlignment(2);
        kdtEntrys_principalAfter_TextField.setDataType(1);
        	kdtEntrys_principalAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_principalAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_principalAfter_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_principalAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_principalAfter_TextField);
        this.kdtEntrys.getColumn("principalAfter").setEditor(kdtEntrys_principalAfter_CellEditor);
        KDFormattedTextField kdtEntrys_interestAfter_TextField = new KDFormattedTextField();
        kdtEntrys_interestAfter_TextField.setName("kdtEntrys_interestAfter_TextField");
        kdtEntrys_interestAfter_TextField.setVisible(true);
        kdtEntrys_interestAfter_TextField.setEditable(true);
        kdtEntrys_interestAfter_TextField.setHorizontalAlignment(2);
        kdtEntrys_interestAfter_TextField.setDataType(1);
        	kdtEntrys_interestAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_interestAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_interestAfter_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_interestAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_interestAfter_TextField);
        this.kdtEntrys.getColumn("interestAfter").setEditor(kdtEntrys_interestAfter_CellEditor);
        KDFormattedTextField kdtEntrys_taxRate_TextField = new KDFormattedTextField();
        kdtEntrys_taxRate_TextField.setName("kdtEntrys_taxRate_TextField");
        kdtEntrys_taxRate_TextField.setVisible(true);
        kdtEntrys_taxRate_TextField.setEditable(true);
        kdtEntrys_taxRate_TextField.setHorizontalAlignment(2);
        kdtEntrys_taxRate_TextField.setDataType(1);
        	kdtEntrys_taxRate_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_taxRate_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_taxRate_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_taxRate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_taxRate_TextField);
        this.kdtEntrys.getColumn("taxRate").setEditor(kdtEntrys_taxRate_CellEditor);
        KDFormattedTextField kdtEntrys_noTaxInterestBefore_TextField = new KDFormattedTextField();
        kdtEntrys_noTaxInterestBefore_TextField.setName("kdtEntrys_noTaxInterestBefore_TextField");
        kdtEntrys_noTaxInterestBefore_TextField.setVisible(true);
        kdtEntrys_noTaxInterestBefore_TextField.setEditable(true);
        kdtEntrys_noTaxInterestBefore_TextField.setHorizontalAlignment(2);
        kdtEntrys_noTaxInterestBefore_TextField.setDataType(1);
        	kdtEntrys_noTaxInterestBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_noTaxInterestBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_noTaxInterestBefore_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_noTaxInterestBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_noTaxInterestBefore_TextField);
        this.kdtEntrys.getColumn("noTaxInterestBefore").setEditor(kdtEntrys_noTaxInterestBefore_CellEditor);
        KDFormattedTextField kdtEntrys_noTaxInterestAfter_TextField = new KDFormattedTextField();
        kdtEntrys_noTaxInterestAfter_TextField.setName("kdtEntrys_noTaxInterestAfter_TextField");
        kdtEntrys_noTaxInterestAfter_TextField.setVisible(true);
        kdtEntrys_noTaxInterestAfter_TextField.setEditable(true);
        kdtEntrys_noTaxInterestAfter_TextField.setHorizontalAlignment(2);
        kdtEntrys_noTaxInterestAfter_TextField.setDataType(1);
        	kdtEntrys_noTaxInterestAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_noTaxInterestAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_noTaxInterestAfter_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_noTaxInterestAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_noTaxInterestAfter_TextField);
        this.kdtEntrys.getColumn("noTaxInterestAfter").setEditor(kdtEntrys_noTaxInterestAfter_CellEditor);
        KDFormattedTextField kdtEntrys_amountAdjBefore_TextField = new KDFormattedTextField();
        kdtEntrys_amountAdjBefore_TextField.setName("kdtEntrys_amountAdjBefore_TextField");
        kdtEntrys_amountAdjBefore_TextField.setVisible(true);
        kdtEntrys_amountAdjBefore_TextField.setEditable(true);
        kdtEntrys_amountAdjBefore_TextField.setHorizontalAlignment(2);
        kdtEntrys_amountAdjBefore_TextField.setDataType(1);
        	kdtEntrys_amountAdjBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_amountAdjBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_amountAdjBefore_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_amountAdjBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_amountAdjBefore_TextField);
        this.kdtEntrys.getColumn("amountAdjBefore").setEditor(kdtEntrys_amountAdjBefore_CellEditor);
        KDFormattedTextField kdtEntrys_amountAdjAfter_TextField = new KDFormattedTextField();
        kdtEntrys_amountAdjAfter_TextField.setName("kdtEntrys_amountAdjAfter_TextField");
        kdtEntrys_amountAdjAfter_TextField.setVisible(true);
        kdtEntrys_amountAdjAfter_TextField.setEditable(true);
        kdtEntrys_amountAdjAfter_TextField.setHorizontalAlignment(2);
        kdtEntrys_amountAdjAfter_TextField.setDataType(1);
        	kdtEntrys_amountAdjAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_amountAdjAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_amountAdjAfter_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_amountAdjAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_amountAdjAfter_TextField);
        this.kdtEntrys.getColumn("amountAdjAfter").setEditor(kdtEntrys_amountAdjAfter_CellEditor);
        KDFormattedTextField kdtEntrys_ratioAdjBefore_TextField = new KDFormattedTextField();
        kdtEntrys_ratioAdjBefore_TextField.setName("kdtEntrys_ratioAdjBefore_TextField");
        kdtEntrys_ratioAdjBefore_TextField.setVisible(true);
        kdtEntrys_ratioAdjBefore_TextField.setEditable(true);
        kdtEntrys_ratioAdjBefore_TextField.setHorizontalAlignment(2);
        kdtEntrys_ratioAdjBefore_TextField.setDataType(1);
        	kdtEntrys_ratioAdjBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_ratioAdjBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_ratioAdjBefore_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_ratioAdjBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_ratioAdjBefore_TextField);
        this.kdtEntrys.getColumn("ratioAdjBefore").setEditor(kdtEntrys_ratioAdjBefore_CellEditor);
        KDFormattedTextField kdtEntrys_ratioAdjAfter_TextField = new KDFormattedTextField();
        kdtEntrys_ratioAdjAfter_TextField.setName("kdtEntrys_ratioAdjAfter_TextField");
        kdtEntrys_ratioAdjAfter_TextField.setVisible(true);
        kdtEntrys_ratioAdjAfter_TextField.setEditable(true);
        kdtEntrys_ratioAdjAfter_TextField.setHorizontalAlignment(2);
        kdtEntrys_ratioAdjAfter_TextField.setDataType(1);
        	kdtEntrys_ratioAdjAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_ratioAdjAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_ratioAdjAfter_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_ratioAdjAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_ratioAdjAfter_TextField);
        this.kdtEntrys.getColumn("ratioAdjAfter").setEditor(kdtEntrys_ratioAdjAfter_CellEditor);
        KDTextField kdtEntrys_planIdBefore_TextField = new KDTextField();
        kdtEntrys_planIdBefore_TextField.setName("kdtEntrys_planIdBefore_TextField");
        kdtEntrys_planIdBefore_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_planIdBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_planIdBefore_TextField);
        this.kdtEntrys.getColumn("planIdBefore").setEditor(kdtEntrys_planIdBefore_CellEditor);
        KDTextField kdtEntrys_planIdAfter_TextField = new KDTextField();
        kdtEntrys_planIdAfter_TextField.setName("kdtEntrys_planIdAfter_TextField");
        kdtEntrys_planIdAfter_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_planIdAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_planIdAfter_TextField);
        this.kdtEntrys.getColumn("planIdAfter").setEditor(kdtEntrys_planIdAfter_CellEditor);
        final KDBizPromptBox kdtEntrys_taxRateInfo_PromptBox = new KDBizPromptBox();
        kdtEntrys_taxRateInfo_PromptBox.setQueryInfo("com.kingdee.eas.custom.bills.app.TaxRateQuery");
        kdtEntrys_taxRateInfo_PromptBox.setVisible(true);
        kdtEntrys_taxRateInfo_PromptBox.setEditable(true);
        kdtEntrys_taxRateInfo_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_taxRateInfo_PromptBox.setEditFormat("$number$");
        kdtEntrys_taxRateInfo_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_taxRateInfo_CellEditor = new KDTDefaultCellEditor(kdtEntrys_taxRateInfo_PromptBox);
        this.kdtEntrys.getColumn("taxRateInfo").setEditor(kdtEntrys_taxRateInfo_CellEditor);
        ObjectValueRender kdtEntrys_taxRateInfo_OVR = new ObjectValueRender();
        kdtEntrys_taxRateInfo_OVR.setFormat(new BizDataFormat("$tax$"));
        this.kdtEntrys.getColumn("taxRateInfo").setRenderer(kdtEntrys_taxRateInfo_OVR);
        KDFormattedTextField kdtEntrys_taxRateAfter_TextField = new KDFormattedTextField();
        kdtEntrys_taxRateAfter_TextField.setName("kdtEntrys_taxRateAfter_TextField");
        kdtEntrys_taxRateAfter_TextField.setVisible(true);
        kdtEntrys_taxRateAfter_TextField.setEditable(true);
        kdtEntrys_taxRateAfter_TextField.setHorizontalAlignment(2);
        kdtEntrys_taxRateAfter_TextField.setDataType(1);
        	kdtEntrys_taxRateAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_taxRateAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_taxRateAfter_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_taxRateAfter_CellEditor = new KDTDefaultCellEditor(kdtEntrys_taxRateAfter_TextField);
        this.kdtEntrys.getColumn("taxRateAfter").setEditor(kdtEntrys_taxRateAfter_CellEditor);
        KDFormattedTextField kdtEntrys_revAmount_TextField = new KDFormattedTextField();
        kdtEntrys_revAmount_TextField.setName("kdtEntrys_revAmount_TextField");
        kdtEntrys_revAmount_TextField.setVisible(true);
        kdtEntrys_revAmount_TextField.setEditable(true);
        kdtEntrys_revAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_revAmount_TextField.setDataType(1);
        	kdtEntrys_revAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_revAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_revAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_revAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_revAmount_TextField);
        this.kdtEntrys.getColumn("revAmount").setEditor(kdtEntrys_revAmount_CellEditor);
        KDFormattedTextField kdtEntrys_marginAmount_TextField = new KDFormattedTextField();
        kdtEntrys_marginAmount_TextField.setName("kdtEntrys_marginAmount_TextField");
        kdtEntrys_marginAmount_TextField.setVisible(true);
        kdtEntrys_marginAmount_TextField.setEditable(true);
        kdtEntrys_marginAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_marginAmount_TextField.setDataType(1);
        	kdtEntrys_marginAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_marginAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_marginAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_marginAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_marginAmount_TextField);
        this.kdtEntrys.getColumn("marginAmount").setEditor(kdtEntrys_marginAmount_CellEditor);
        KDFormattedTextField kdtEntrys_putPayAmount_TextField = new KDFormattedTextField();
        kdtEntrys_putPayAmount_TextField.setName("kdtEntrys_putPayAmount_TextField");
        kdtEntrys_putPayAmount_TextField.setVisible(true);
        kdtEntrys_putPayAmount_TextField.setEditable(true);
        kdtEntrys_putPayAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_putPayAmount_TextField.setDataType(1);
        	kdtEntrys_putPayAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_putPayAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_putPayAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_putPayAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_putPayAmount_TextField);
        this.kdtEntrys.getColumn("putPayAmount").setEditor(kdtEntrys_putPayAmount_CellEditor);
        // kdtAssEntrys
		String kdtAssEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol11\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol12\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol13\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol24\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol25\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol26\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"costTypeBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"payWayBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"revObjectBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"planDateBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"taxRateBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"amountBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"revAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"costTypeAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"payWayAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"revObjectAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"planDateAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"taxRateAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /><t:Column t:key=\"amountAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol13\" /><t:Column t:key=\"planIdBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"planIdAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"taxRateInfoBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"16\" /><t:Column t:key=\"taxRateInfoAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"17\" /><t:Column t:key=\"appIdBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"appIdAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"superIdBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"superIdAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"beginEndBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"beginEndAfter\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"marginAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol24\" /><t:Column t:key=\"putPayAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol25\" /><t:Column t:key=\"revDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol26\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{costTypeBefore}</t:Cell><t:Cell>$Resource{payWayBefore}</t:Cell><t:Cell>$Resource{revObjectBefore}</t:Cell><t:Cell>$Resource{planDateBefore}</t:Cell><t:Cell>$Resource{taxRateBefore}</t:Cell><t:Cell>$Resource{amountBefore}</t:Cell><t:Cell>$Resource{revAmount}</t:Cell><t:Cell>$Resource{costTypeAfter}</t:Cell><t:Cell>$Resource{payWayAfter}</t:Cell><t:Cell>$Resource{revObjectAfter}</t:Cell><t:Cell>$Resource{planDateAfter}</t:Cell><t:Cell>$Resource{taxRateAfter}</t:Cell><t:Cell>$Resource{amountAfter}</t:Cell><t:Cell>$Resource{planIdBefore}</t:Cell><t:Cell>$Resource{planIdAfter}</t:Cell><t:Cell>$Resource{taxRateInfoBefore}</t:Cell><t:Cell>$Resource{taxRateInfoAfter}</t:Cell><t:Cell>$Resource{appIdBefore}</t:Cell><t:Cell>$Resource{appIdAfter}</t:Cell><t:Cell>$Resource{superIdBefore}</t:Cell><t:Cell>$Resource{superIdAfter}</t:Cell><t:Cell>$Resource{beginEndBefore}</t:Cell><t:Cell>$Resource{beginEndAfter}</t:Cell><t:Cell>$Resource{marginAmount}</t:Cell><t:Cell>$Resource{putPayAmount}</t:Cell><t:Cell>$Resource{revDate}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtAssEntrys.setFormatXml(resHelper.translateString("kdtAssEntrys",kdtAssEntrysStrXML));

                this.kdtAssEntrys.putBindContents("editData",new String[] {"id","costTypeBefore","payWayBefore","revObjectBefore","planDateBefore","taxRateBefore","amountBefore","revAmount","costTypeAfter","payWayAfter","revObjectAfter","planDateAfter","taxRateAfter","amountAfter","planIdBefore","planIdAfter","taxRateInfoBefore","taxRateInfoAfter","appIdBefore","appIdAfter","superIdBefore","superIdAfter","beginEndBefore","beginEndAfter","marginAmount","putPayAmount","revDate"});


        this.kdtAssEntrys.checkParsed();
        final KDBizPromptBox kdtAssEntrys_costTypeBefore_PromptBox = new KDBizPromptBox();
        kdtAssEntrys_costTypeBefore_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtAssEntrys_costTypeBefore_PromptBox.setVisible(true);
        kdtAssEntrys_costTypeBefore_PromptBox.setEditable(true);
        kdtAssEntrys_costTypeBefore_PromptBox.setDisplayFormat("$number$");
        kdtAssEntrys_costTypeBefore_PromptBox.setEditFormat("$number$");
        kdtAssEntrys_costTypeBefore_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtAssEntrys_costTypeBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_costTypeBefore_PromptBox);
        this.kdtAssEntrys.getColumn("costTypeBefore").setEditor(kdtAssEntrys_costTypeBefore_CellEditor);
        ObjectValueRender kdtAssEntrys_costTypeBefore_OVR = new ObjectValueRender();
        kdtAssEntrys_costTypeBefore_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtAssEntrys.getColumn("costTypeBefore").setRenderer(kdtAssEntrys_costTypeBefore_OVR);
        KDComboBox kdtAssEntrys_payWayBefore_ComboBox = new KDComboBox();
        kdtAssEntrys_payWayBefore_ComboBox.setName("kdtAssEntrys_payWayBefore_ComboBox");
        kdtAssEntrys_payWayBefore_ComboBox.setVisible(true);
        kdtAssEntrys_payWayBefore_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.RevDirectionEnum").toArray());
        KDTDefaultCellEditor kdtAssEntrys_payWayBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_payWayBefore_ComboBox);
        this.kdtAssEntrys.getColumn("payWayBefore").setEditor(kdtAssEntrys_payWayBefore_CellEditor);
        final KDBizPromptBox kdtAssEntrys_revObjectBefore_PromptBox = new KDBizPromptBox();
        kdtAssEntrys_revObjectBefore_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierDefaultQuery");
        kdtAssEntrys_revObjectBefore_PromptBox.setVisible(true);
        kdtAssEntrys_revObjectBefore_PromptBox.setEditable(true);
        kdtAssEntrys_revObjectBefore_PromptBox.setDisplayFormat("$number$");
        kdtAssEntrys_revObjectBefore_PromptBox.setEditFormat("$number$");
        kdtAssEntrys_revObjectBefore_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtAssEntrys_revObjectBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_revObjectBefore_PromptBox);
        this.kdtAssEntrys.getColumn("revObjectBefore").setEditor(kdtAssEntrys_revObjectBefore_CellEditor);
        ObjectValueRender kdtAssEntrys_revObjectBefore_OVR = new ObjectValueRender();
        kdtAssEntrys_revObjectBefore_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtAssEntrys.getColumn("revObjectBefore").setRenderer(kdtAssEntrys_revObjectBefore_OVR);
        KDDatePicker kdtAssEntrys_planDateBefore_DatePicker = new KDDatePicker();
        kdtAssEntrys_planDateBefore_DatePicker.setName("kdtAssEntrys_planDateBefore_DatePicker");
        kdtAssEntrys_planDateBefore_DatePicker.setVisible(true);
        kdtAssEntrys_planDateBefore_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtAssEntrys_planDateBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_planDateBefore_DatePicker);
        this.kdtAssEntrys.getColumn("planDateBefore").setEditor(kdtAssEntrys_planDateBefore_CellEditor);
        KDFormattedTextField kdtAssEntrys_taxRateBefore_TextField = new KDFormattedTextField();
        kdtAssEntrys_taxRateBefore_TextField.setName("kdtAssEntrys_taxRateBefore_TextField");
        kdtAssEntrys_taxRateBefore_TextField.setVisible(true);
        kdtAssEntrys_taxRateBefore_TextField.setEditable(true);
        kdtAssEntrys_taxRateBefore_TextField.setHorizontalAlignment(2);
        kdtAssEntrys_taxRateBefore_TextField.setDataType(1);
        	kdtAssEntrys_taxRateBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtAssEntrys_taxRateBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtAssEntrys_taxRateBefore_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtAssEntrys_taxRateBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_taxRateBefore_TextField);
        this.kdtAssEntrys.getColumn("taxRateBefore").setEditor(kdtAssEntrys_taxRateBefore_CellEditor);
        KDFormattedTextField kdtAssEntrys_amountBefore_TextField = new KDFormattedTextField();
        kdtAssEntrys_amountBefore_TextField.setName("kdtAssEntrys_amountBefore_TextField");
        kdtAssEntrys_amountBefore_TextField.setVisible(true);
        kdtAssEntrys_amountBefore_TextField.setEditable(true);
        kdtAssEntrys_amountBefore_TextField.setHorizontalAlignment(2);
        kdtAssEntrys_amountBefore_TextField.setDataType(1);
        	kdtAssEntrys_amountBefore_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtAssEntrys_amountBefore_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtAssEntrys_amountBefore_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtAssEntrys_amountBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_amountBefore_TextField);
        this.kdtAssEntrys.getColumn("amountBefore").setEditor(kdtAssEntrys_amountBefore_CellEditor);
        KDFormattedTextField kdtAssEntrys_revAmount_TextField = new KDFormattedTextField();
        kdtAssEntrys_revAmount_TextField.setName("kdtAssEntrys_revAmount_TextField");
        kdtAssEntrys_revAmount_TextField.setVisible(true);
        kdtAssEntrys_revAmount_TextField.setEditable(true);
        kdtAssEntrys_revAmount_TextField.setHorizontalAlignment(2);
        kdtAssEntrys_revAmount_TextField.setDataType(1);
        	kdtAssEntrys_revAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtAssEntrys_revAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtAssEntrys_revAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtAssEntrys_revAmount_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_revAmount_TextField);
        this.kdtAssEntrys.getColumn("revAmount").setEditor(kdtAssEntrys_revAmount_CellEditor);
        final KDBizPromptBox kdtAssEntrys_costTypeAfter_PromptBox = new KDBizPromptBox();
        kdtAssEntrys_costTypeAfter_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtAssEntrys_costTypeAfter_PromptBox.setVisible(true);
        kdtAssEntrys_costTypeAfter_PromptBox.setEditable(true);
        kdtAssEntrys_costTypeAfter_PromptBox.setDisplayFormat("$number$");
        kdtAssEntrys_costTypeAfter_PromptBox.setEditFormat("$number$");
        kdtAssEntrys_costTypeAfter_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtAssEntrys_costTypeAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_costTypeAfter_PromptBox);
        this.kdtAssEntrys.getColumn("costTypeAfter").setEditor(kdtAssEntrys_costTypeAfter_CellEditor);
        ObjectValueRender kdtAssEntrys_costTypeAfter_OVR = new ObjectValueRender();
        kdtAssEntrys_costTypeAfter_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtAssEntrys.getColumn("costTypeAfter").setRenderer(kdtAssEntrys_costTypeAfter_OVR);
        KDComboBox kdtAssEntrys_payWayAfter_ComboBox = new KDComboBox();
        kdtAssEntrys_payWayAfter_ComboBox.setName("kdtAssEntrys_payWayAfter_ComboBox");
        kdtAssEntrys_payWayAfter_ComboBox.setVisible(true);
        kdtAssEntrys_payWayAfter_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.RevDirectionEnum").toArray());
        KDTDefaultCellEditor kdtAssEntrys_payWayAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_payWayAfter_ComboBox);
        this.kdtAssEntrys.getColumn("payWayAfter").setEditor(kdtAssEntrys_payWayAfter_CellEditor);
        final KDBizPromptBox kdtAssEntrys_revObjectAfter_PromptBox = new KDBizPromptBox();
        kdtAssEntrys_revObjectAfter_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierDefaultQuery");
        kdtAssEntrys_revObjectAfter_PromptBox.setVisible(true);
        kdtAssEntrys_revObjectAfter_PromptBox.setEditable(true);
        kdtAssEntrys_revObjectAfter_PromptBox.setDisplayFormat("$number$");
        kdtAssEntrys_revObjectAfter_PromptBox.setEditFormat("$number$");
        kdtAssEntrys_revObjectAfter_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtAssEntrys_revObjectAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_revObjectAfter_PromptBox);
        this.kdtAssEntrys.getColumn("revObjectAfter").setEditor(kdtAssEntrys_revObjectAfter_CellEditor);
        ObjectValueRender kdtAssEntrys_revObjectAfter_OVR = new ObjectValueRender();
        kdtAssEntrys_revObjectAfter_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtAssEntrys.getColumn("revObjectAfter").setRenderer(kdtAssEntrys_revObjectAfter_OVR);
        KDDatePicker kdtAssEntrys_planDateAfter_DatePicker = new KDDatePicker();
        kdtAssEntrys_planDateAfter_DatePicker.setName("kdtAssEntrys_planDateAfter_DatePicker");
        kdtAssEntrys_planDateAfter_DatePicker.setVisible(true);
        kdtAssEntrys_planDateAfter_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtAssEntrys_planDateAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_planDateAfter_DatePicker);
        this.kdtAssEntrys.getColumn("planDateAfter").setEditor(kdtAssEntrys_planDateAfter_CellEditor);
        KDFormattedTextField kdtAssEntrys_taxRateAfter_TextField = new KDFormattedTextField();
        kdtAssEntrys_taxRateAfter_TextField.setName("kdtAssEntrys_taxRateAfter_TextField");
        kdtAssEntrys_taxRateAfter_TextField.setVisible(true);
        kdtAssEntrys_taxRateAfter_TextField.setEditable(true);
        kdtAssEntrys_taxRateAfter_TextField.setHorizontalAlignment(2);
        kdtAssEntrys_taxRateAfter_TextField.setDataType(1);
        	kdtAssEntrys_taxRateAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtAssEntrys_taxRateAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtAssEntrys_taxRateAfter_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtAssEntrys_taxRateAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_taxRateAfter_TextField);
        this.kdtAssEntrys.getColumn("taxRateAfter").setEditor(kdtAssEntrys_taxRateAfter_CellEditor);
        KDFormattedTextField kdtAssEntrys_amountAfter_TextField = new KDFormattedTextField();
        kdtAssEntrys_amountAfter_TextField.setName("kdtAssEntrys_amountAfter_TextField");
        kdtAssEntrys_amountAfter_TextField.setVisible(true);
        kdtAssEntrys_amountAfter_TextField.setEditable(true);
        kdtAssEntrys_amountAfter_TextField.setHorizontalAlignment(2);
        kdtAssEntrys_amountAfter_TextField.setDataType(1);
        	kdtAssEntrys_amountAfter_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtAssEntrys_amountAfter_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtAssEntrys_amountAfter_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtAssEntrys_amountAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_amountAfter_TextField);
        this.kdtAssEntrys.getColumn("amountAfter").setEditor(kdtAssEntrys_amountAfter_CellEditor);
        KDTextField kdtAssEntrys_planIdBefore_TextField = new KDTextField();
        kdtAssEntrys_planIdBefore_TextField.setName("kdtAssEntrys_planIdBefore_TextField");
        kdtAssEntrys_planIdBefore_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtAssEntrys_planIdBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_planIdBefore_TextField);
        this.kdtAssEntrys.getColumn("planIdBefore").setEditor(kdtAssEntrys_planIdBefore_CellEditor);
        KDTextField kdtAssEntrys_planIdAfter_TextField = new KDTextField();
        kdtAssEntrys_planIdAfter_TextField.setName("kdtAssEntrys_planIdAfter_TextField");
        kdtAssEntrys_planIdAfter_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtAssEntrys_planIdAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_planIdAfter_TextField);
        this.kdtAssEntrys.getColumn("planIdAfter").setEditor(kdtAssEntrys_planIdAfter_CellEditor);
        final KDBizPromptBox kdtAssEntrys_taxRateInfoBefore_PromptBox = new KDBizPromptBox();
        kdtAssEntrys_taxRateInfoBefore_PromptBox.setQueryInfo("com.kingdee.eas.custom.bills.app.TaxRateQuery");
        kdtAssEntrys_taxRateInfoBefore_PromptBox.setVisible(true);
        kdtAssEntrys_taxRateInfoBefore_PromptBox.setEditable(true);
        kdtAssEntrys_taxRateInfoBefore_PromptBox.setDisplayFormat("$number$");
        kdtAssEntrys_taxRateInfoBefore_PromptBox.setEditFormat("$number$");
        kdtAssEntrys_taxRateInfoBefore_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtAssEntrys_taxRateInfoBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_taxRateInfoBefore_PromptBox);
        this.kdtAssEntrys.getColumn("taxRateInfoBefore").setEditor(kdtAssEntrys_taxRateInfoBefore_CellEditor);
        ObjectValueRender kdtAssEntrys_taxRateInfoBefore_OVR = new ObjectValueRender();
        kdtAssEntrys_taxRateInfoBefore_OVR.setFormat(new BizDataFormat("$tax$"));
        this.kdtAssEntrys.getColumn("taxRateInfoBefore").setRenderer(kdtAssEntrys_taxRateInfoBefore_OVR);
        final KDBizPromptBox kdtAssEntrys_taxRateInfoAfter_PromptBox = new KDBizPromptBox();
        kdtAssEntrys_taxRateInfoAfter_PromptBox.setQueryInfo("com.kingdee.eas.custom.bills.app.TaxRateQuery");
        kdtAssEntrys_taxRateInfoAfter_PromptBox.setVisible(true);
        kdtAssEntrys_taxRateInfoAfter_PromptBox.setEditable(true);
        kdtAssEntrys_taxRateInfoAfter_PromptBox.setDisplayFormat("$number$");
        kdtAssEntrys_taxRateInfoAfter_PromptBox.setEditFormat("$number$");
        kdtAssEntrys_taxRateInfoAfter_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtAssEntrys_taxRateInfoAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_taxRateInfoAfter_PromptBox);
        this.kdtAssEntrys.getColumn("taxRateInfoAfter").setEditor(kdtAssEntrys_taxRateInfoAfter_CellEditor);
        ObjectValueRender kdtAssEntrys_taxRateInfoAfter_OVR = new ObjectValueRender();
        kdtAssEntrys_taxRateInfoAfter_OVR.setFormat(new BizDataFormat("$tax$"));
        this.kdtAssEntrys.getColumn("taxRateInfoAfter").setRenderer(kdtAssEntrys_taxRateInfoAfter_OVR);
        KDTextField kdtAssEntrys_appIdBefore_TextField = new KDTextField();
        kdtAssEntrys_appIdBefore_TextField.setName("kdtAssEntrys_appIdBefore_TextField");
        kdtAssEntrys_appIdBefore_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtAssEntrys_appIdBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_appIdBefore_TextField);
        this.kdtAssEntrys.getColumn("appIdBefore").setEditor(kdtAssEntrys_appIdBefore_CellEditor);
        KDTextField kdtAssEntrys_appIdAfter_TextField = new KDTextField();
        kdtAssEntrys_appIdAfter_TextField.setName("kdtAssEntrys_appIdAfter_TextField");
        kdtAssEntrys_appIdAfter_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtAssEntrys_appIdAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_appIdAfter_TextField);
        this.kdtAssEntrys.getColumn("appIdAfter").setEditor(kdtAssEntrys_appIdAfter_CellEditor);
        KDTextField kdtAssEntrys_superIdBefore_TextField = new KDTextField();
        kdtAssEntrys_superIdBefore_TextField.setName("kdtAssEntrys_superIdBefore_TextField");
        kdtAssEntrys_superIdBefore_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtAssEntrys_superIdBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_superIdBefore_TextField);
        this.kdtAssEntrys.getColumn("superIdBefore").setEditor(kdtAssEntrys_superIdBefore_CellEditor);
        KDTextField kdtAssEntrys_superIdAfter_TextField = new KDTextField();
        kdtAssEntrys_superIdAfter_TextField.setName("kdtAssEntrys_superIdAfter_TextField");
        kdtAssEntrys_superIdAfter_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtAssEntrys_superIdAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_superIdAfter_TextField);
        this.kdtAssEntrys.getColumn("superIdAfter").setEditor(kdtAssEntrys_superIdAfter_CellEditor);
        KDComboBox kdtAssEntrys_beginEndBefore_ComboBox = new KDComboBox();
        kdtAssEntrys_beginEndBefore_ComboBox.setName("kdtAssEntrys_beginEndBefore_ComboBox");
        kdtAssEntrys_beginEndBefore_ComboBox.setVisible(true);
        kdtAssEntrys_beginEndBefore_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.beforeOrAfterEnum").toArray());
        KDTDefaultCellEditor kdtAssEntrys_beginEndBefore_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_beginEndBefore_ComboBox);
        this.kdtAssEntrys.getColumn("beginEndBefore").setEditor(kdtAssEntrys_beginEndBefore_CellEditor);
        KDComboBox kdtAssEntrys_beginEndAfter_ComboBox = new KDComboBox();
        kdtAssEntrys_beginEndAfter_ComboBox.setName("kdtAssEntrys_beginEndAfter_ComboBox");
        kdtAssEntrys_beginEndAfter_ComboBox.setVisible(true);
        kdtAssEntrys_beginEndAfter_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.beforeOrAfterEnum").toArray());
        KDTDefaultCellEditor kdtAssEntrys_beginEndAfter_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_beginEndAfter_ComboBox);
        this.kdtAssEntrys.getColumn("beginEndAfter").setEditor(kdtAssEntrys_beginEndAfter_CellEditor);
        KDFormattedTextField kdtAssEntrys_marginAmount_TextField = new KDFormattedTextField();
        kdtAssEntrys_marginAmount_TextField.setName("kdtAssEntrys_marginAmount_TextField");
        kdtAssEntrys_marginAmount_TextField.setVisible(true);
        kdtAssEntrys_marginAmount_TextField.setEditable(true);
        kdtAssEntrys_marginAmount_TextField.setHorizontalAlignment(2);
        kdtAssEntrys_marginAmount_TextField.setDataType(1);
        	kdtAssEntrys_marginAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtAssEntrys_marginAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtAssEntrys_marginAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtAssEntrys_marginAmount_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_marginAmount_TextField);
        this.kdtAssEntrys.getColumn("marginAmount").setEditor(kdtAssEntrys_marginAmount_CellEditor);
        KDFormattedTextField kdtAssEntrys_putPayAmount_TextField = new KDFormattedTextField();
        kdtAssEntrys_putPayAmount_TextField.setName("kdtAssEntrys_putPayAmount_TextField");
        kdtAssEntrys_putPayAmount_TextField.setVisible(true);
        kdtAssEntrys_putPayAmount_TextField.setEditable(true);
        kdtAssEntrys_putPayAmount_TextField.setHorizontalAlignment(2);
        kdtAssEntrys_putPayAmount_TextField.setDataType(1);
        	kdtAssEntrys_putPayAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtAssEntrys_putPayAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtAssEntrys_putPayAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtAssEntrys_putPayAmount_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_putPayAmount_TextField);
        this.kdtAssEntrys.getColumn("putPayAmount").setEditor(kdtAssEntrys_putPayAmount_CellEditor);
        KDDatePicker kdtAssEntrys_revDate_DatePicker = new KDDatePicker();
        kdtAssEntrys_revDate_DatePicker.setName("kdtAssEntrys_revDate_DatePicker");
        kdtAssEntrys_revDate_DatePicker.setVisible(true);
        kdtAssEntrys_revDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtAssEntrys_revDate_CellEditor = new KDTDefaultCellEditor(kdtAssEntrys_revDate_DatePicker);
        this.kdtAssEntrys.getColumn("revDate").setEditor(kdtAssEntrys_revDate_CellEditor);
        // kdtIncomeEntrys
		String kdtIncomeEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"period\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"noTaxInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"noTaxCharge\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"noTaxConsult\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"noTaxInterestPlan\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"noTaxChargePlan\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"noTaxConsultPlan\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{period}</t:Cell><t:Cell>$Resource{noTaxInterest}</t:Cell><t:Cell>$Resource{noTaxCharge}</t:Cell><t:Cell>$Resource{noTaxConsult}</t:Cell><t:Cell>$Resource{noTaxInterestPlan}</t:Cell><t:Cell>$Resource{noTaxChargePlan}</t:Cell><t:Cell>$Resource{noTaxConsultPlan}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtIncomeEntrys.setFormatXml(resHelper.translateString("kdtIncomeEntrys",kdtIncomeEntrysStrXML));

                this.kdtIncomeEntrys.putBindContents("editData",new String[] {"id","period","noTaxInterest","noTaxCharge","noTaxConsult","noTaxInterestPlan","noTaxChargePlan","noTaxConsultPlan"});


        this.kdtIncomeEntrys.checkParsed();
        KDTextField kdtIncomeEntrys_period_TextField = new KDTextField();
        kdtIncomeEntrys_period_TextField.setName("kdtIncomeEntrys_period_TextField");
        kdtIncomeEntrys_period_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtIncomeEntrys_period_CellEditor = new KDTDefaultCellEditor(kdtIncomeEntrys_period_TextField);
        this.kdtIncomeEntrys.getColumn("period").setEditor(kdtIncomeEntrys_period_CellEditor);
        KDFormattedTextField kdtIncomeEntrys_noTaxInterest_TextField = new KDFormattedTextField();
        kdtIncomeEntrys_noTaxInterest_TextField.setName("kdtIncomeEntrys_noTaxInterest_TextField");
        kdtIncomeEntrys_noTaxInterest_TextField.setVisible(true);
        kdtIncomeEntrys_noTaxInterest_TextField.setEditable(true);
        kdtIncomeEntrys_noTaxInterest_TextField.setHorizontalAlignment(2);
        kdtIncomeEntrys_noTaxInterest_TextField.setDataType(1);
        	kdtIncomeEntrys_noTaxInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtIncomeEntrys_noTaxInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtIncomeEntrys_noTaxInterest_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtIncomeEntrys_noTaxInterest_CellEditor = new KDTDefaultCellEditor(kdtIncomeEntrys_noTaxInterest_TextField);
        this.kdtIncomeEntrys.getColumn("noTaxInterest").setEditor(kdtIncomeEntrys_noTaxInterest_CellEditor);
        KDFormattedTextField kdtIncomeEntrys_noTaxCharge_TextField = new KDFormattedTextField();
        kdtIncomeEntrys_noTaxCharge_TextField.setName("kdtIncomeEntrys_noTaxCharge_TextField");
        kdtIncomeEntrys_noTaxCharge_TextField.setVisible(true);
        kdtIncomeEntrys_noTaxCharge_TextField.setEditable(true);
        kdtIncomeEntrys_noTaxCharge_TextField.setHorizontalAlignment(2);
        kdtIncomeEntrys_noTaxCharge_TextField.setDataType(1);
        	kdtIncomeEntrys_noTaxCharge_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtIncomeEntrys_noTaxCharge_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtIncomeEntrys_noTaxCharge_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtIncomeEntrys_noTaxCharge_CellEditor = new KDTDefaultCellEditor(kdtIncomeEntrys_noTaxCharge_TextField);
        this.kdtIncomeEntrys.getColumn("noTaxCharge").setEditor(kdtIncomeEntrys_noTaxCharge_CellEditor);
        KDFormattedTextField kdtIncomeEntrys_noTaxConsult_TextField = new KDFormattedTextField();
        kdtIncomeEntrys_noTaxConsult_TextField.setName("kdtIncomeEntrys_noTaxConsult_TextField");
        kdtIncomeEntrys_noTaxConsult_TextField.setVisible(true);
        kdtIncomeEntrys_noTaxConsult_TextField.setEditable(true);
        kdtIncomeEntrys_noTaxConsult_TextField.setHorizontalAlignment(2);
        kdtIncomeEntrys_noTaxConsult_TextField.setDataType(1);
        	kdtIncomeEntrys_noTaxConsult_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtIncomeEntrys_noTaxConsult_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtIncomeEntrys_noTaxConsult_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtIncomeEntrys_noTaxConsult_CellEditor = new KDTDefaultCellEditor(kdtIncomeEntrys_noTaxConsult_TextField);
        this.kdtIncomeEntrys.getColumn("noTaxConsult").setEditor(kdtIncomeEntrys_noTaxConsult_CellEditor);
        KDFormattedTextField kdtIncomeEntrys_noTaxInterestPlan_TextField = new KDFormattedTextField();
        kdtIncomeEntrys_noTaxInterestPlan_TextField.setName("kdtIncomeEntrys_noTaxInterestPlan_TextField");
        kdtIncomeEntrys_noTaxInterestPlan_TextField.setVisible(true);
        kdtIncomeEntrys_noTaxInterestPlan_TextField.setEditable(true);
        kdtIncomeEntrys_noTaxInterestPlan_TextField.setHorizontalAlignment(2);
        kdtIncomeEntrys_noTaxInterestPlan_TextField.setDataType(1);
        	kdtIncomeEntrys_noTaxInterestPlan_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtIncomeEntrys_noTaxInterestPlan_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtIncomeEntrys_noTaxInterestPlan_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtIncomeEntrys_noTaxInterestPlan_CellEditor = new KDTDefaultCellEditor(kdtIncomeEntrys_noTaxInterestPlan_TextField);
        this.kdtIncomeEntrys.getColumn("noTaxInterestPlan").setEditor(kdtIncomeEntrys_noTaxInterestPlan_CellEditor);
        KDFormattedTextField kdtIncomeEntrys_noTaxChargePlan_TextField = new KDFormattedTextField();
        kdtIncomeEntrys_noTaxChargePlan_TextField.setName("kdtIncomeEntrys_noTaxChargePlan_TextField");
        kdtIncomeEntrys_noTaxChargePlan_TextField.setVisible(true);
        kdtIncomeEntrys_noTaxChargePlan_TextField.setEditable(true);
        kdtIncomeEntrys_noTaxChargePlan_TextField.setHorizontalAlignment(2);
        kdtIncomeEntrys_noTaxChargePlan_TextField.setDataType(1);
        	kdtIncomeEntrys_noTaxChargePlan_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtIncomeEntrys_noTaxChargePlan_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtIncomeEntrys_noTaxChargePlan_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtIncomeEntrys_noTaxChargePlan_CellEditor = new KDTDefaultCellEditor(kdtIncomeEntrys_noTaxChargePlan_TextField);
        this.kdtIncomeEntrys.getColumn("noTaxChargePlan").setEditor(kdtIncomeEntrys_noTaxChargePlan_CellEditor);
        KDFormattedTextField kdtIncomeEntrys_noTaxConsultPlan_TextField = new KDFormattedTextField();
        kdtIncomeEntrys_noTaxConsultPlan_TextField.setName("kdtIncomeEntrys_noTaxConsultPlan_TextField");
        kdtIncomeEntrys_noTaxConsultPlan_TextField.setVisible(true);
        kdtIncomeEntrys_noTaxConsultPlan_TextField.setEditable(true);
        kdtIncomeEntrys_noTaxConsultPlan_TextField.setHorizontalAlignment(2);
        kdtIncomeEntrys_noTaxConsultPlan_TextField.setDataType(1);
        	kdtIncomeEntrys_noTaxConsultPlan_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtIncomeEntrys_noTaxConsultPlan_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtIncomeEntrys_noTaxConsultPlan_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtIncomeEntrys_noTaxConsultPlan_CellEditor = new KDTDefaultCellEditor(kdtIncomeEntrys_noTaxConsultPlan_TextField);
        this.kdtIncomeEntrys.getColumn("noTaxConsultPlan").setEditor(kdtIncomeEntrys_noTaxConsultPlan_CellEditor);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtNumber,pkBizDate,txtDescription,prmtcontract,txtbizTypeBefore,pkstartDateBefore,pkendDateBefore,txtequipmentBefore,txttotalRentBefore,txttotalInterestBefore,txtnoTaxTotalRentBefore,txtdepositBefore,txtinitialPaymentBefore,txthirePurchaseBefore,txtchargeBefore,txtconsultBefore,txtinsuranceLesseeBefore,txtinsuranceLessorBefore,txtrebateBefore,txtotherAmountBefore,txtotherOutBefore,prmtbizTypeAfter,pkstartDateAfter,pkendDateAfter,txtequipmentAfter,txttotalRentAfter,txttotalInterestAfter,txtnoTaxTotalInterestAfter,txtdepositAfter,txtinitialPaymentAfter,txthirePurchaseAfter,kdtIncomeEntrys,txtchargeAfter,txtconsultAfter,txtrebateAfter,txtotherAmountAfter,txtotherOutAfter,kdtAssEntrys,txtinsuranceLesseeAfter,txtinsuranceLessorAfter,txtequipment,txttotalRent,txttotalInterest,txtnoTaxTotalInterest,txtdeposit,txtinitialPayment,txthirePurchase,txtcharge,txtconsult,txtrebate,kdtEntrys,txtotherAmount,txtotherOut,txtinsuranceLessee,txtinsuranceLessor,txtversionBefore,txtversionAfter,prmtcompany,prmtdepart,prmttenant,txtadjustInterestWay,txtadjustInterestTime,prmtbizDepart,prmtsubBizDepart,txtsourceSys,txtprojectName,txtperiodType,txtalsoRentInt,invType,txtaddress,taxPayerType,txttaxCoding,txtopenBank,txtcardBank,txttelephone,txtXIRR,txtIRR,txtinterestRate,txtIRR_ele,txtXIRR_ele,txtoldId,txtnewId,txtnetfinancing,chkneedCalIncome,txtinterestRate_ele,txtadjustInterestTime_ele,txtadjustInterestWay_ele,chkisStart,txtdepartStr,txtbizDepartStr,txtsubBizDepartStr,txtadjInterestId,txtadjTaxId,txtindustryG1,txtindustryG2,txtindustryG3,chkisShare,chkisIncomeEdited,txteleasingId,txtprojectNumber,chkisElectronicInvoice,chkisImport,prmtproject,txttenantStr,pkreceDate,txterrorMsg4Voucher,interestState,txtprovince}));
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
        this.setBounds(new Rectangle(0, 0, 1013, 700));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1013, 700));
        contNumber.setBounds(new Rectangle(33, 18, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(33, 18, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(357, 18, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(357, 18, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(682, 18, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(682, 18, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        panelDetail.setBounds(new Rectangle(9, 45, 993, 645));
        this.add(panelDetail, new KDLayout.Constraints(9, 45, 993, 645, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        //contNumber
        contNumber.setBoundEditor(txtNumber);
        //contBizDate
        contBizDate.setBoundEditor(pkBizDate);
        //contDescription
        contDescription.setBoundEditor(txtDescription);
        //panelDetail
        panelDetail.add(baseTab, resHelper.getString("baseTab.constraints"));
        panelDetail.add(subTab, resHelper.getString("subTab.constraints"));
        panelDetail.add(rentTab, resHelper.getString("rentTab.constraints"));
        panelDetail.add(fundTab, resHelper.getString("fundTab.constraints"));
        panelDetail.add(incomeTab, resHelper.getString("incomeTab.constraints"));
        //baseTab
        baseTab.setLayout(new KDLayout());
        baseTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 992, 612));        contcontract.setBounds(new Rectangle(22, 16, 270, 19));
        baseTab.add(contcontract, new KDLayout.Constraints(22, 16, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizTypeBefore.setBounds(new Rectangle(22, 47, 270, 19));
        baseTab.add(contbizTypeBefore, new KDLayout.Constraints(22, 47, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contendDateBefore.setBounds(new Rectangle(22, 109, 270, 19));
        baseTab.add(contendDateBefore, new KDLayout.Constraints(22, 109, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDateBefore.setBounds(new Rectangle(22, 78, 270, 19));
        baseTab.add(contstartDateBefore, new KDLayout.Constraints(22, 78, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contnoTaxTotalRentBefore.setBounds(new Rectangle(22, 233, 270, 19));
        baseTab.add(contnoTaxTotalRentBefore, new KDLayout.Constraints(22, 233, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalInterestBefore.setBounds(new Rectangle(22, 202, 270, 19));
        baseTab.add(conttotalInterestBefore, new KDLayout.Constraints(22, 202, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalRentBefore.setBounds(new Rectangle(22, 171, 270, 19));
        baseTab.add(conttotalRentBefore, new KDLayout.Constraints(22, 171, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contequipmentBefore.setBounds(new Rectangle(22, 140, 270, 19));
        baseTab.add(contequipmentBefore, new KDLayout.Constraints(22, 140, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepositBefore.setBounds(new Rectangle(22, 264, 270, 19));
        baseTab.add(contdepositBefore, new KDLayout.Constraints(22, 264, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continitialPaymentBefore.setBounds(new Rectangle(22, 295, 270, 19));
        baseTab.add(continitialPaymentBefore, new KDLayout.Constraints(22, 295, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conthirePurchaseBefore.setBounds(new Rectangle(22, 326, 270, 19));
        baseTab.add(conthirePurchaseBefore, new KDLayout.Constraints(22, 326, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contchargeBefore.setBounds(new Rectangle(22, 357, 270, 19));
        baseTab.add(contchargeBefore, new KDLayout.Constraints(22, 357, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contconsultBefore.setBounds(new Rectangle(22, 388, 270, 19));
        baseTab.add(contconsultBefore, new KDLayout.Constraints(22, 388, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continsuranceLesseeBefore.setBounds(new Rectangle(22, 512, 270, 19));
        baseTab.add(continsuranceLesseeBefore, new KDLayout.Constraints(22, 512, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continsuranceLessorBefore.setBounds(new Rectangle(22, 548, 270, 19));
        baseTab.add(continsuranceLessorBefore, new KDLayout.Constraints(22, 548, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrebateBefore.setBounds(new Rectangle(22, 419, 270, 19));
        baseTab.add(contrebateBefore, new KDLayout.Constraints(22, 419, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherAmountBefore.setBounds(new Rectangle(22, 450, 270, 19));
        baseTab.add(contotherAmountBefore, new KDLayout.Constraints(22, 450, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherOutBefore.setBounds(new Rectangle(22, 481, 270, 19));
        baseTab.add(contotherOutBefore, new KDLayout.Constraints(22, 481, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizTypeAfter.setBounds(new Rectangle(344, 47, 270, 19));
        baseTab.add(contbizTypeAfter, new KDLayout.Constraints(344, 47, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDateAfter.setBounds(new Rectangle(344, 78, 270, 19));
        baseTab.add(contstartDateAfter, new KDLayout.Constraints(344, 78, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contendDateAfter.setBounds(new Rectangle(344, 109, 270, 19));
        baseTab.add(contendDateAfter, new KDLayout.Constraints(344, 109, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contequipmentAfter.setBounds(new Rectangle(344, 140, 270, 19));
        baseTab.add(contequipmentAfter, new KDLayout.Constraints(344, 140, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalRentAfter.setBounds(new Rectangle(344, 171, 270, 19));
        baseTab.add(conttotalRentAfter, new KDLayout.Constraints(344, 171, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalInterestAfter.setBounds(new Rectangle(344, 202, 270, 19));
        baseTab.add(conttotalInterestAfter, new KDLayout.Constraints(344, 202, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contnoTaxTotalInterestAfter.setBounds(new Rectangle(344, 233, 270, 19));
        baseTab.add(contnoTaxTotalInterestAfter, new KDLayout.Constraints(344, 233, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepositAfter.setBounds(new Rectangle(344, 264, 270, 19));
        baseTab.add(contdepositAfter, new KDLayout.Constraints(344, 264, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continitialPaymentAfter.setBounds(new Rectangle(344, 295, 270, 19));
        baseTab.add(continitialPaymentAfter, new KDLayout.Constraints(344, 295, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conthirePurchaseAfter.setBounds(new Rectangle(344, 326, 270, 19));
        baseTab.add(conthirePurchaseAfter, new KDLayout.Constraints(344, 326, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contchargeAfter.setBounds(new Rectangle(344, 357, 270, 19));
        baseTab.add(contchargeAfter, new KDLayout.Constraints(344, 357, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contconsultAfter.setBounds(new Rectangle(344, 388, 270, 19));
        baseTab.add(contconsultAfter, new KDLayout.Constraints(344, 388, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrebateAfter.setBounds(new Rectangle(344, 419, 270, 19));
        baseTab.add(contrebateAfter, new KDLayout.Constraints(344, 419, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherAmountAfter.setBounds(new Rectangle(344, 450, 270, 19));
        baseTab.add(contotherAmountAfter, new KDLayout.Constraints(344, 450, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherOutAfter.setBounds(new Rectangle(344, 481, 270, 19));
        baseTab.add(contotherOutAfter, new KDLayout.Constraints(344, 481, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continsuranceLesseeAfter.setBounds(new Rectangle(344, 512, 270, 19));
        baseTab.add(continsuranceLesseeAfter, new KDLayout.Constraints(344, 512, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continsuranceLessorAfter.setBounds(new Rectangle(344, 548, 270, 19));
        baseTab.add(continsuranceLessorAfter, new KDLayout.Constraints(344, 548, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contequipment.setBounds(new Rectangle(669, 140, 270, 19));
        baseTab.add(contequipment, new KDLayout.Constraints(669, 140, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttotalRent.setBounds(new Rectangle(669, 171, 270, 19));
        baseTab.add(conttotalRent, new KDLayout.Constraints(669, 171, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttotalInterest.setBounds(new Rectangle(669, 202, 270, 19));
        baseTab.add(conttotalInterest, new KDLayout.Constraints(669, 202, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contnoTaxTotalInterest.setBounds(new Rectangle(669, 233, 270, 19));
        baseTab.add(contnoTaxTotalInterest, new KDLayout.Constraints(669, 233, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contdeposit.setBounds(new Rectangle(669, 264, 270, 19));
        baseTab.add(contdeposit, new KDLayout.Constraints(669, 264, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continitialPayment.setBounds(new Rectangle(669, 295, 270, 19));
        baseTab.add(continitialPayment, new KDLayout.Constraints(669, 295, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conthirePurchase.setBounds(new Rectangle(669, 326, 270, 19));
        baseTab.add(conthirePurchase, new KDLayout.Constraints(669, 326, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcharge.setBounds(new Rectangle(669, 357, 270, 19));
        baseTab.add(contcharge, new KDLayout.Constraints(669, 357, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contconsult.setBounds(new Rectangle(669, 388, 270, 19));
        baseTab.add(contconsult, new KDLayout.Constraints(669, 388, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contrebate.setBounds(new Rectangle(669, 419, 270, 19));
        baseTab.add(contrebate, new KDLayout.Constraints(669, 419, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contotherAmount.setBounds(new Rectangle(669, 450, 270, 19));
        baseTab.add(contotherAmount, new KDLayout.Constraints(669, 450, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contotherOut.setBounds(new Rectangle(669, 481, 270, 19));
        baseTab.add(contotherOut, new KDLayout.Constraints(669, 481, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continsuranceLessee.setBounds(new Rectangle(669, 512, 270, 19));
        baseTab.add(continsuranceLessee, new KDLayout.Constraints(669, 512, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continsuranceLessor.setBounds(new Rectangle(669, 548, 270, 19));
        baseTab.add(continsuranceLessor, new KDLayout.Constraints(669, 548, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contversionBefore.setBounds(new Rectangle(346, 16, 270, 19));
        baseTab.add(contversionBefore, new KDLayout.Constraints(346, 16, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contversionAfter.setBounds(new Rectangle(669, 16, 270, 19));
        baseTab.add(contversionAfter, new KDLayout.Constraints(669, 16, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contCreator.setBounds(new Rectangle(666, 38, 270, 19));
        baseTab.add(contCreator, new KDLayout.Constraints(666, 38, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contCreateTime.setBounds(new Rectangle(667, 58, 270, 19));
        baseTab.add(contCreateTime, new KDLayout.Constraints(667, 58, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contAuditor.setBounds(new Rectangle(668, 80, 270, 19));
        baseTab.add(contAuditor, new KDLayout.Constraints(668, 80, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(669, 101, 270, 19));
        baseTab.add(contLastUpdateUser, new KDLayout.Constraints(669, 101, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(669, 121, 270, 19));
        baseTab.add(contLastUpdateTime, new KDLayout.Constraints(669, 121, 270, 19, 0));
        conttenantStr.setBounds(new Rectangle(22, 584, 270, 19));
        baseTab.add(conttenantStr, new KDLayout.Constraints(22, 584, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contreceDate.setBounds(new Rectangle(344, 584, 270, 19));
        baseTab.add(contreceDate, new KDLayout.Constraints(344, 584, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conterrorMsg4Voucher.setBounds(new Rectangle(669, 584, 270, 19));
        baseTab.add(conterrorMsg4Voucher, new KDLayout.Constraints(669, 584, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //contcontract
        contcontract.setBoundEditor(prmtcontract);
        //contbizTypeBefore
        contbizTypeBefore.setBoundEditor(txtbizTypeBefore);
        //contendDateBefore
        contendDateBefore.setBoundEditor(pkendDateBefore);
        //contstartDateBefore
        contstartDateBefore.setBoundEditor(pkstartDateBefore);
        //contnoTaxTotalRentBefore
        contnoTaxTotalRentBefore.setBoundEditor(txtnoTaxTotalRentBefore);
        //conttotalInterestBefore
        conttotalInterestBefore.setBoundEditor(txttotalInterestBefore);
        //conttotalRentBefore
        conttotalRentBefore.setBoundEditor(txttotalRentBefore);
        //contequipmentBefore
        contequipmentBefore.setBoundEditor(txtequipmentBefore);
        //contdepositBefore
        contdepositBefore.setBoundEditor(txtdepositBefore);
        //continitialPaymentBefore
        continitialPaymentBefore.setBoundEditor(txtinitialPaymentBefore);
        //conthirePurchaseBefore
        conthirePurchaseBefore.setBoundEditor(txthirePurchaseBefore);
        //contchargeBefore
        contchargeBefore.setBoundEditor(txtchargeBefore);
        //contconsultBefore
        contconsultBefore.setBoundEditor(txtconsultBefore);
        //continsuranceLesseeBefore
        continsuranceLesseeBefore.setBoundEditor(txtinsuranceLesseeBefore);
        //continsuranceLessorBefore
        continsuranceLessorBefore.setBoundEditor(txtinsuranceLessorBefore);
        //contrebateBefore
        contrebateBefore.setBoundEditor(txtrebateBefore);
        //contotherAmountBefore
        contotherAmountBefore.setBoundEditor(txtotherAmountBefore);
        //contotherOutBefore
        contotherOutBefore.setBoundEditor(txtotherOutBefore);
        //contbizTypeAfter
        contbizTypeAfter.setBoundEditor(prmtbizTypeAfter);
        //contstartDateAfter
        contstartDateAfter.setBoundEditor(pkstartDateAfter);
        //contendDateAfter
        contendDateAfter.setBoundEditor(pkendDateAfter);
        //contequipmentAfter
        contequipmentAfter.setBoundEditor(txtequipmentAfter);
        //conttotalRentAfter
        conttotalRentAfter.setBoundEditor(txttotalRentAfter);
        //conttotalInterestAfter
        conttotalInterestAfter.setBoundEditor(txttotalInterestAfter);
        //contnoTaxTotalInterestAfter
        contnoTaxTotalInterestAfter.setBoundEditor(txtnoTaxTotalInterestAfter);
        //contdepositAfter
        contdepositAfter.setBoundEditor(txtdepositAfter);
        //continitialPaymentAfter
        continitialPaymentAfter.setBoundEditor(txtinitialPaymentAfter);
        //conthirePurchaseAfter
        conthirePurchaseAfter.setBoundEditor(txthirePurchaseAfter);
        //contchargeAfter
        contchargeAfter.setBoundEditor(txtchargeAfter);
        //contconsultAfter
        contconsultAfter.setBoundEditor(txtconsultAfter);
        //contrebateAfter
        contrebateAfter.setBoundEditor(txtrebateAfter);
        //contotherAmountAfter
        contotherAmountAfter.setBoundEditor(txtotherAmountAfter);
        //contotherOutAfter
        contotherOutAfter.setBoundEditor(txtotherOutAfter);
        //continsuranceLesseeAfter
        continsuranceLesseeAfter.setBoundEditor(txtinsuranceLesseeAfter);
        //continsuranceLessorAfter
        continsuranceLessorAfter.setBoundEditor(txtinsuranceLessorAfter);
        //contequipment
        contequipment.setBoundEditor(txtequipment);
        //conttotalRent
        conttotalRent.setBoundEditor(txttotalRent);
        //conttotalInterest
        conttotalInterest.setBoundEditor(txttotalInterest);
        //contnoTaxTotalInterest
        contnoTaxTotalInterest.setBoundEditor(txtnoTaxTotalInterest);
        //contdeposit
        contdeposit.setBoundEditor(txtdeposit);
        //continitialPayment
        continitialPayment.setBoundEditor(txtinitialPayment);
        //conthirePurchase
        conthirePurchase.setBoundEditor(txthirePurchase);
        //contcharge
        contcharge.setBoundEditor(txtcharge);
        //contconsult
        contconsult.setBoundEditor(txtconsult);
        //contrebate
        contrebate.setBoundEditor(txtrebate);
        //contotherAmount
        contotherAmount.setBoundEditor(txtotherAmount);
        //contotherOut
        contotherOut.setBoundEditor(txtotherOut);
        //continsuranceLessee
        continsuranceLessee.setBoundEditor(txtinsuranceLessee);
        //continsuranceLessor
        continsuranceLessor.setBoundEditor(txtinsuranceLessor);
        //contversionBefore
        contversionBefore.setBoundEditor(txtversionBefore);
        //contversionAfter
        contversionAfter.setBoundEditor(txtversionAfter);
        //contCreator
        contCreator.setBoundEditor(prmtCreator);
        //contCreateTime
        contCreateTime.setBoundEditor(kDDateCreateTime);
        //contAuditor
        contAuditor.setBoundEditor(prmtAuditor);
        //contLastUpdateUser
        contLastUpdateUser.setBoundEditor(prmtLastUpdateUser);
        //contLastUpdateTime
        contLastUpdateTime.setBoundEditor(kDDateLastUpdateTime);
        //conttenantStr
        conttenantStr.setBoundEditor(txttenantStr);
        //contreceDate
        contreceDate.setBoundEditor(pkreceDate);
        //conterrorMsg4Voucher
        conterrorMsg4Voucher.setBoundEditor(txterrorMsg4Voucher);
        //subTab
        subTab.setLayout(new KDLayout());
        subTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 992, 612));        contcompany.setBounds(new Rectangle(21, 27, 270, 19));
        subTab.add(contcompany, new KDLayout.Constraints(21, 27, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepart.setBounds(new Rectangle(21, 65, 270, 19));
        subTab.add(contdepart, new KDLayout.Constraints(21, 65, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttenant.setBounds(new Rectangle(21, 103, 270, 19));
        subTab.add(conttenant, new KDLayout.Constraints(21, 103, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustInterestWay.setBounds(new Rectangle(21, 331, 270, 19));
        subTab.add(contadjustInterestWay, new KDLayout.Constraints(21, 331, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustInterestTime.setBounds(new Rectangle(21, 369, 270, 19));
        subTab.add(contadjustInterestTime, new KDLayout.Constraints(21, 369, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizDepart.setBounds(new Rectangle(345, 27, 270, 19));
        subTab.add(contbizDepart, new KDLayout.Constraints(345, 27, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsubBizDepart.setBounds(new Rectangle(345, 65, 270, 19));
        subTab.add(contsubBizDepart, new KDLayout.Constraints(345, 65, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsourceSys.setBounds(new Rectangle(671, 293, 270, 19));
        subTab.add(contsourceSys, new KDLayout.Constraints(671, 293, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contprojectName.setBounds(new Rectangle(345, 525, 270, 19));
        subTab.add(contprojectName, new KDLayout.Constraints(345, 525, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contperiodType.setBounds(new Rectangle(345, 141, 270, 19));
        subTab.add(contperiodType, new KDLayout.Constraints(345, 141, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contalsoRentInt.setBounds(new Rectangle(345, 179, 270, 19));
        subTab.add(contalsoRentInt, new KDLayout.Constraints(345, 179, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continvType.setBounds(new Rectangle(671, 27, 270, 19));
        subTab.add(continvType, new KDLayout.Constraints(671, 27, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contaddress.setBounds(new Rectangle(671, 65, 270, 19));
        subTab.add(contaddress, new KDLayout.Constraints(671, 65, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttaxPayerType.setBounds(new Rectangle(671, 103, 270, 19));
        subTab.add(conttaxPayerType, new KDLayout.Constraints(671, 103, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttaxCoding.setBounds(new Rectangle(671, 141, 270, 19));
        subTab.add(conttaxCoding, new KDLayout.Constraints(671, 141, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contopenBank.setBounds(new Rectangle(671, 217, 270, 19));
        subTab.add(contopenBank, new KDLayout.Constraints(671, 217, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcardBank.setBounds(new Rectangle(671, 179, 270, 19));
        subTab.add(contcardBank, new KDLayout.Constraints(671, 179, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttelephone.setBounds(new Rectangle(671, 255, 270, 19));
        subTab.add(conttelephone, new KDLayout.Constraints(671, 255, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contIRR.setBounds(new Rectangle(21, 255, 270, 19));
        subTab.add(contIRR, new KDLayout.Constraints(21, 255, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contXIRR.setBounds(new Rectangle(21, 293, 270, 19));
        subTab.add(contXIRR, new KDLayout.Constraints(21, 293, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continterestRate.setBounds(new Rectangle(21, 217, 270, 19));
        subTab.add(continterestRate, new KDLayout.Constraints(21, 217, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contIRR_ele.setBounds(new Rectangle(345, 255, 270, 19));
        subTab.add(contIRR_ele, new KDLayout.Constraints(345, 255, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contXIRR_ele.setBounds(new Rectangle(345, 293, 270, 19));
        subTab.add(contXIRR_ele, new KDLayout.Constraints(345, 293, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustInterestWay_ele.setBounds(new Rectangle(345, 331, 270, 19));
        subTab.add(contadjustInterestWay_ele, new KDLayout.Constraints(345, 331, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjustInterestTime_ele.setBounds(new Rectangle(345, 369, 270, 19));
        subTab.add(contadjustInterestTime_ele, new KDLayout.Constraints(345, 369, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continterestRate_ele.setBounds(new Rectangle(345, 217, 270, 19));
        subTab.add(continterestRate_ele, new KDLayout.Constraints(345, 217, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contoldId.setBounds(new Rectangle(671, 331, 270, 19));
        subTab.add(contoldId, new KDLayout.Constraints(671, 331, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contnewId.setBounds(new Rectangle(671, 369, 270, 19));
        subTab.add(contnewId, new KDLayout.Constraints(671, 369, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contnetfinancing.setBounds(new Rectangle(21, 141, 270, 19));
        subTab.add(contnetfinancing, new KDLayout.Constraints(21, 141, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkneedCalIncome.setBounds(new Rectangle(21, 179, 270, 19));
        subTab.add(chkneedCalIncome, new KDLayout.Constraints(21, 179, 270, 19, 0));
        chkisStart.setBounds(new Rectangle(21, 445, 270, 19));
        subTab.add(chkisStart, new KDLayout.Constraints(21, 445, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizDepartStr.setBounds(new Rectangle(345, 407, 270, 19));
        subTab.add(contbizDepartStr, new KDLayout.Constraints(345, 407, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepartStr.setBounds(new Rectangle(21, 407, 270, 19));
        subTab.add(contdepartStr, new KDLayout.Constraints(21, 407, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsubBizDepartStr.setBounds(new Rectangle(345, 445, 270, 19));
        subTab.add(contsubBizDepartStr, new KDLayout.Constraints(345, 445, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contadjInterestId.setBounds(new Rectangle(671, 407, 270, 19));
        subTab.add(contadjInterestId, new KDLayout.Constraints(671, 407, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contadjTaxId.setBounds(new Rectangle(671, 445, 270, 19));
        subTab.add(contadjTaxId, new KDLayout.Constraints(671, 445, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contindustryG1.setBounds(new Rectangle(21, 483, 270, 19));
        subTab.add(contindustryG1, new KDLayout.Constraints(21, 483, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contindustryG2.setBounds(new Rectangle(345, 483, 270, 19));
        subTab.add(contindustryG2, new KDLayout.Constraints(345, 483, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contindustryG3.setBounds(new Rectangle(671, 483, 270, 19));
        subTab.add(contindustryG3, new KDLayout.Constraints(671, 483, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        chkisShare.setBounds(new Rectangle(21, 569, 151, 19));
        subTab.add(chkisShare, new KDLayout.Constraints(21, 569, 151, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisIncomeEdited.setBounds(new Rectangle(21, 591, 158, 19));
        subTab.add(chkisIncomeEdited, new KDLayout.Constraints(21, 591, 158, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conteleasingId.setBounds(new Rectangle(345, 103, 270, 19));
        subTab.add(conteleasingId, new KDLayout.Constraints(345, 103, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contprojectNumber.setBounds(new Rectangle(21, 527, 270, 19));
        subTab.add(contprojectNumber, new KDLayout.Constraints(21, 527, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisElectronicInvoice.setBounds(new Rectangle(192, 591, 96, 19));
        subTab.add(chkisElectronicInvoice, new KDLayout.Constraints(192, 591, 96, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisImport.setBounds(new Rectangle(192, 569, 98, 19));
        subTab.add(chkisImport, new KDLayout.Constraints(192, 569, 98, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contproject.setBounds(new Rectangle(671, 525, 270, 19));
        subTab.add(contproject, new KDLayout.Constraints(671, 525, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continterestState.setBounds(new Rectangle(671, 562, 270, 19));
        subTab.add(continterestState, new KDLayout.Constraints(671, 562, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contprovince.setBounds(new Rectangle(345, 562, 270, 19));
        subTab.add(contprovince, new KDLayout.Constraints(345, 562, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contdepart
        contdepart.setBoundEditor(prmtdepart);
        //conttenant
        conttenant.setBoundEditor(prmttenant);
        //contadjustInterestWay
        contadjustInterestWay.setBoundEditor(txtadjustInterestWay);
        //contadjustInterestTime
        contadjustInterestTime.setBoundEditor(txtadjustInterestTime);
        //contbizDepart
        contbizDepart.setBoundEditor(prmtbizDepart);
        //contsubBizDepart
        contsubBizDepart.setBoundEditor(prmtsubBizDepart);
        //contsourceSys
        contsourceSys.setBoundEditor(txtsourceSys);
        //contprojectName
        contprojectName.setBoundEditor(txtprojectName);
        //contperiodType
        contperiodType.setBoundEditor(txtperiodType);
        //contalsoRentInt
        contalsoRentInt.setBoundEditor(txtalsoRentInt);
        //continvType
        continvType.setBoundEditor(invType);
        //contaddress
        contaddress.setBoundEditor(txtaddress);
        //conttaxPayerType
        conttaxPayerType.setBoundEditor(taxPayerType);
        //conttaxCoding
        conttaxCoding.setBoundEditor(txttaxCoding);
        //contopenBank
        contopenBank.setBoundEditor(txtopenBank);
        //contcardBank
        contcardBank.setBoundEditor(txtcardBank);
        //conttelephone
        conttelephone.setBoundEditor(txttelephone);
        //contIRR
        contIRR.setBoundEditor(txtIRR);
        //contXIRR
        contXIRR.setBoundEditor(txtXIRR);
        //continterestRate
        continterestRate.setBoundEditor(txtinterestRate);
        //contIRR_ele
        contIRR_ele.setBoundEditor(txtIRR_ele);
        //contXIRR_ele
        contXIRR_ele.setBoundEditor(txtXIRR_ele);
        //contadjustInterestWay_ele
        contadjustInterestWay_ele.setBoundEditor(txtadjustInterestWay_ele);
        //contadjustInterestTime_ele
        contadjustInterestTime_ele.setBoundEditor(txtadjustInterestTime_ele);
        //continterestRate_ele
        continterestRate_ele.setBoundEditor(txtinterestRate_ele);
        //contoldId
        contoldId.setBoundEditor(txtoldId);
        //contnewId
        contnewId.setBoundEditor(txtnewId);
        //contnetfinancing
        contnetfinancing.setBoundEditor(txtnetfinancing);
        //contbizDepartStr
        contbizDepartStr.setBoundEditor(txtbizDepartStr);
        //contdepartStr
        contdepartStr.setBoundEditor(txtdepartStr);
        //contsubBizDepartStr
        contsubBizDepartStr.setBoundEditor(txtsubBizDepartStr);
        //contadjInterestId
        contadjInterestId.setBoundEditor(txtadjInterestId);
        //contadjTaxId
        contadjTaxId.setBoundEditor(txtadjTaxId);
        //contindustryG1
        contindustryG1.setBoundEditor(txtindustryG1);
        //contindustryG2
        contindustryG2.setBoundEditor(txtindustryG2);
        //contindustryG3
        contindustryG3.setBoundEditor(txtindustryG3);
        //conteleasingId
        conteleasingId.setBoundEditor(txteleasingId);
        //contprojectNumber
        contprojectNumber.setBoundEditor(txtprojectNumber);
        //contproject
        contproject.setBoundEditor(prmtproject);
        //continterestState
        continterestState.setBoundEditor(interestState);
        //contprovince
        contprovince.setBoundEditor(txtprovince);
        //rentTab
        rentTab.setLayout(new KDLayout());
        rentTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 992, 612));        kdtEntrys.setBounds(new Rectangle(6, 6, 975, 599));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.businessbills.ChangeManageEntryInfo(),null,false);
        rentTab.add(kdtEntrys_detailPanel, new KDLayout.Constraints(6, 6, 975, 599, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        //fundTab
        fundTab.setLayout(new KDLayout());
        fundTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 992, 612));        kdtAssEntrys.setBounds(new Rectangle(5, 5, 979, 602));
        kdtAssEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtAssEntrys,new com.kingdee.eas.custom.businessbills.ChangeManageAssEntryInfo(),null,false);
        fundTab.add(kdtAssEntrys_detailPanel, new KDLayout.Constraints(5, 5, 979, 602, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtAssEntrys_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("payWayBefore","1");
vo.put("payWayAfter","1");
vo.put("beginEndBefore","0");
vo.put("beginEndAfter","0");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        //incomeTab
        incomeTab.setLayout(new KDLayout());
        incomeTab.putClientProperty("OriginalBounds", new Rectangle(0, 0, 992, 612));        kdtIncomeEntrys.setBounds(new Rectangle(6, 7, 977, 598));
        kdtIncomeEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtIncomeEntrys,new com.kingdee.eas.custom.businessbills.ChangeManageOtherEntryInfo(),null,false);
        incomeTab.add(kdtIncomeEntrys_detailPanel, new KDLayout.Constraints(6, 7, 977, 598, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));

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
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("contract", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontract, "data");
		dataBinder.registerBinding("bizTypeBefore", String.class, this.txtbizTypeBefore, "text");
		dataBinder.registerBinding("endDateBefore", java.util.Date.class, this.pkendDateBefore, "value");
		dataBinder.registerBinding("startDateBefore", java.util.Date.class, this.pkstartDateBefore, "value");
		dataBinder.registerBinding("noTaxTotalRentBefore", java.math.BigDecimal.class, this.txtnoTaxTotalRentBefore, "value");
		dataBinder.registerBinding("totalInterestBefore", java.math.BigDecimal.class, this.txttotalInterestBefore, "value");
		dataBinder.registerBinding("totalRentBefore", java.math.BigDecimal.class, this.txttotalRentBefore, "value");
		dataBinder.registerBinding("equipmentBefore", java.math.BigDecimal.class, this.txtequipmentBefore, "value");
		dataBinder.registerBinding("depositBefore", java.math.BigDecimal.class, this.txtdepositBefore, "value");
		dataBinder.registerBinding("initialPaymentBefore", java.math.BigDecimal.class, this.txtinitialPaymentBefore, "value");
		dataBinder.registerBinding("hirePurchaseBefore", java.math.BigDecimal.class, this.txthirePurchaseBefore, "value");
		dataBinder.registerBinding("chargeBefore", java.math.BigDecimal.class, this.txtchargeBefore, "value");
		dataBinder.registerBinding("consultBefore", java.math.BigDecimal.class, this.txtconsultBefore, "value");
		dataBinder.registerBinding("insuranceLesseeBefore", java.math.BigDecimal.class, this.txtinsuranceLesseeBefore, "value");
		dataBinder.registerBinding("insuranceLessorBefore", java.math.BigDecimal.class, this.txtinsuranceLessorBefore, "value");
		dataBinder.registerBinding("rebateBefore", java.math.BigDecimal.class, this.txtrebateBefore, "value");
		dataBinder.registerBinding("otherAmountBefore", java.math.BigDecimal.class, this.txtotherAmountBefore, "value");
		dataBinder.registerBinding("otherOutBefore", java.math.BigDecimal.class, this.txtotherOutBefore, "value");
		dataBinder.registerBinding("bizTypeAfter", com.kingdee.eas.custom.basedata.TenBizTypeInfo.class, this.prmtbizTypeAfter, "data");
		dataBinder.registerBinding("startDateAfter", java.util.Date.class, this.pkstartDateAfter, "value");
		dataBinder.registerBinding("endDateAfter", java.util.Date.class, this.pkendDateAfter, "value");
		dataBinder.registerBinding("equipmentAfter", java.math.BigDecimal.class, this.txtequipmentAfter, "value");
		dataBinder.registerBinding("totalRentAfter", java.math.BigDecimal.class, this.txttotalRentAfter, "value");
		dataBinder.registerBinding("totalInterestAfter", java.math.BigDecimal.class, this.txttotalInterestAfter, "value");
		dataBinder.registerBinding("noTaxTotalInterestAfter", java.math.BigDecimal.class, this.txtnoTaxTotalInterestAfter, "value");
		dataBinder.registerBinding("depositAfter", java.math.BigDecimal.class, this.txtdepositAfter, "value");
		dataBinder.registerBinding("initialPaymentAfter", java.math.BigDecimal.class, this.txtinitialPaymentAfter, "value");
		dataBinder.registerBinding("hirePurchaseAfter", java.math.BigDecimal.class, this.txthirePurchaseAfter, "value");
		dataBinder.registerBinding("chargeAfter", java.math.BigDecimal.class, this.txtchargeAfter, "value");
		dataBinder.registerBinding("consultAfter", java.math.BigDecimal.class, this.txtconsultAfter, "value");
		dataBinder.registerBinding("rebateAfter", java.math.BigDecimal.class, this.txtrebateAfter, "value");
		dataBinder.registerBinding("otherAmountAfter", java.math.BigDecimal.class, this.txtotherAmountAfter, "value");
		dataBinder.registerBinding("otherOutAfter", java.math.BigDecimal.class, this.txtotherOutAfter, "value");
		dataBinder.registerBinding("insuranceLesseeAfter", java.math.BigDecimal.class, this.txtinsuranceLesseeAfter, "value");
		dataBinder.registerBinding("insuranceLessorAfter", java.math.BigDecimal.class, this.txtinsuranceLessorAfter, "value");
		dataBinder.registerBinding("equipment", java.math.BigDecimal.class, this.txtequipment, "value");
		dataBinder.registerBinding("totalRent", java.math.BigDecimal.class, this.txttotalRent, "value");
		dataBinder.registerBinding("totalInterest", java.math.BigDecimal.class, this.txttotalInterest, "value");
		dataBinder.registerBinding("noTaxTotalInterest", java.math.BigDecimal.class, this.txtnoTaxTotalInterest, "value");
		dataBinder.registerBinding("deposit", java.math.BigDecimal.class, this.txtdeposit, "value");
		dataBinder.registerBinding("initialPayment", java.math.BigDecimal.class, this.txtinitialPayment, "value");
		dataBinder.registerBinding("hirePurchase", java.math.BigDecimal.class, this.txthirePurchase, "value");
		dataBinder.registerBinding("charge", java.math.BigDecimal.class, this.txtcharge, "value");
		dataBinder.registerBinding("consult", java.math.BigDecimal.class, this.txtconsult, "value");
		dataBinder.registerBinding("rebate", java.math.BigDecimal.class, this.txtrebate, "value");
		dataBinder.registerBinding("otherAmount", java.math.BigDecimal.class, this.txtotherAmount, "value");
		dataBinder.registerBinding("otherOut", java.math.BigDecimal.class, this.txtotherOut, "value");
		dataBinder.registerBinding("insuranceLessee", java.math.BigDecimal.class, this.txtinsuranceLessee, "value");
		dataBinder.registerBinding("insuranceLessor", java.math.BigDecimal.class, this.txtinsuranceLessor, "value");
		dataBinder.registerBinding("versionBefore", java.math.BigDecimal.class, this.txtversionBefore, "value");
		dataBinder.registerBinding("versionAfter", java.math.BigDecimal.class, this.txtversionAfter, "value");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("tenantStr", String.class, this.txttenantStr, "text");
		dataBinder.registerBinding("receDate", java.util.Date.class, this.pkreceDate, "value");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");
		dataBinder.registerBinding("needCalIncome", boolean.class, this.chkneedCalIncome, "selected");
		dataBinder.registerBinding("isStart", boolean.class, this.chkisStart, "selected");
		dataBinder.registerBinding("isShare", boolean.class, this.chkisShare, "selected");
		dataBinder.registerBinding("isIncomeEdited", boolean.class, this.chkisIncomeEdited, "selected");
		dataBinder.registerBinding("isElectronicInvoice", boolean.class, this.chkisElectronicInvoice, "selected");
		dataBinder.registerBinding("isImport", boolean.class, this.chkisImport, "selected");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("depart", com.kingdee.eas.custom.basedata.DepartmentInfo.class, this.prmtdepart, "data");
		dataBinder.registerBinding("tenant", com.kingdee.eas.basedata.master.cssp.CustomerInfo.class, this.prmttenant, "data");
		dataBinder.registerBinding("adjustInterestWay", String.class, this.txtadjustInterestWay, "text");
		dataBinder.registerBinding("adjustInterestTime", String.class, this.txtadjustInterestTime, "text");
		dataBinder.registerBinding("bizDepart", com.kingdee.eas.basedata.org.AdminOrgUnitInfo.class, this.prmtbizDepart, "data");
		dataBinder.registerBinding("subBizDepart", com.kingdee.eas.basedata.org.AdminOrgUnitInfo.class, this.prmtsubBizDepart, "data");
		dataBinder.registerBinding("sourceSys", String.class, this.txtsourceSys, "text");
		dataBinder.registerBinding("projectName", String.class, this.txtprojectName, "text");
		dataBinder.registerBinding("periodType", String.class, this.txtperiodType, "text");
		dataBinder.registerBinding("alsoRentInt", String.class, this.txtalsoRentInt, "text");
		dataBinder.registerBinding("invType", com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum.class, this.invType, "selectedItem");
		dataBinder.registerBinding("address", String.class, this.txtaddress, "text");
		dataBinder.registerBinding("taxPayerType", com.kingdee.eas.tm.im.TaxpayerTypeEnum.class, this.taxPayerType, "selectedItem");
		dataBinder.registerBinding("taxCoding", String.class, this.txttaxCoding, "text");
		dataBinder.registerBinding("openBank", String.class, this.txtopenBank, "text");
		dataBinder.registerBinding("cardBank", String.class, this.txtcardBank, "text");
		dataBinder.registerBinding("telephone", String.class, this.txttelephone, "text");
		dataBinder.registerBinding("IRR", java.math.BigDecimal.class, this.txtIRR, "value");
		dataBinder.registerBinding("XIRR", java.math.BigDecimal.class, this.txtXIRR, "value");
		dataBinder.registerBinding("interestRate", java.math.BigDecimal.class, this.txtinterestRate, "value");
		dataBinder.registerBinding("IRR_ele", java.math.BigDecimal.class, this.txtIRR_ele, "value");
		dataBinder.registerBinding("XIRR_ele", java.math.BigDecimal.class, this.txtXIRR_ele, "value");
		dataBinder.registerBinding("adjustInterestWay_ele", String.class, this.txtadjustInterestWay_ele, "text");
		dataBinder.registerBinding("adjustInterestTime_ele", String.class, this.txtadjustInterestTime_ele, "text");
		dataBinder.registerBinding("interestRate_ele", java.math.BigDecimal.class, this.txtinterestRate_ele, "value");
		dataBinder.registerBinding("oldId", String.class, this.txtoldId, "text");
		dataBinder.registerBinding("newId", String.class, this.txtnewId, "text");
		dataBinder.registerBinding("netfinancing", java.math.BigDecimal.class, this.txtnetfinancing, "value");
		dataBinder.registerBinding("bizDepartStr", String.class, this.txtbizDepartStr, "text");
		dataBinder.registerBinding("departStr", String.class, this.txtdepartStr, "text");
		dataBinder.registerBinding("subBizDepartStr", String.class, this.txtsubBizDepartStr, "text");
		dataBinder.registerBinding("adjInterestId", String.class, this.txtadjInterestId, "text");
		dataBinder.registerBinding("adjTaxId", String.class, this.txtadjTaxId, "text");
		dataBinder.registerBinding("industryG1", String.class, this.txtindustryG1, "text");
		dataBinder.registerBinding("industryG2", String.class, this.txtindustryG2, "text");
		dataBinder.registerBinding("industryG3", String.class, this.txtindustryG3, "text");
		dataBinder.registerBinding("eleasingId", String.class, this.txteleasingId, "text");
		dataBinder.registerBinding("projectNumber", String.class, this.txtprojectNumber, "text");
		dataBinder.registerBinding("project", com.kingdee.eas.basedata.master.account.AccountViewInfo.class, this.prmtproject, "data");
		dataBinder.registerBinding("interestState", com.kingdee.eas.custom.businessbills.interestState.class, this.interestState, "selectedItem");
		dataBinder.registerBinding("province", String.class, this.txtprovince, "text");
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtEntrys, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.businessbills.ChangeManageEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.issueBefore", String.class, this.kdtEntrys, "issueBefore.text");
		dataBinder.registerBinding("entrys.rentDateBefore", java.util.Date.class, this.kdtEntrys, "rentDateBefore.text");
		dataBinder.registerBinding("entrys.rentBefore", java.math.BigDecimal.class, this.kdtEntrys, "rentBefore.text");
		dataBinder.registerBinding("entrys.principalBefore", java.math.BigDecimal.class, this.kdtEntrys, "principalBefore.text");
		dataBinder.registerBinding("entrys.interestBefore", java.math.BigDecimal.class, this.kdtEntrys, "interestBefore.text");
		dataBinder.registerBinding("entrys.issueAfter", String.class, this.kdtEntrys, "issueAfter.text");
		dataBinder.registerBinding("entrys.rentDateAfter", java.util.Date.class, this.kdtEntrys, "rentDateAfter.text");
		dataBinder.registerBinding("entrys.rentAfter", java.math.BigDecimal.class, this.kdtEntrys, "rentAfter.text");
		dataBinder.registerBinding("entrys.principalAfter", java.math.BigDecimal.class, this.kdtEntrys, "principalAfter.text");
		dataBinder.registerBinding("entrys.interestAfter", java.math.BigDecimal.class, this.kdtEntrys, "interestAfter.text");
		dataBinder.registerBinding("entrys.taxRate", java.math.BigDecimal.class, this.kdtEntrys, "taxRate.text");
		dataBinder.registerBinding("entrys.noTaxInterestBefore", java.math.BigDecimal.class, this.kdtEntrys, "noTaxInterestBefore.text");
		dataBinder.registerBinding("entrys.noTaxInterestAfter", java.math.BigDecimal.class, this.kdtEntrys, "noTaxInterestAfter.text");
		dataBinder.registerBinding("entrys.amountAdjBefore", java.math.BigDecimal.class, this.kdtEntrys, "amountAdjBefore.text");
		dataBinder.registerBinding("entrys.amountAdjAfter", java.math.BigDecimal.class, this.kdtEntrys, "amountAdjAfter.text");
		dataBinder.registerBinding("entrys.ratioAdjBefore", java.math.BigDecimal.class, this.kdtEntrys, "ratioAdjBefore.text");
		dataBinder.registerBinding("entrys.ratioAdjAfter", java.math.BigDecimal.class, this.kdtEntrys, "ratioAdjAfter.text");
		dataBinder.registerBinding("entrys.planIdBefore", String.class, this.kdtEntrys, "planIdBefore.text");
		dataBinder.registerBinding("entrys.planIdAfter", String.class, this.kdtEntrys, "planIdAfter.text");
		dataBinder.registerBinding("entrys.taxRateInfo", java.lang.Object.class, this.kdtEntrys, "taxRateInfo.text");
		dataBinder.registerBinding("entrys.taxRateAfter", java.math.BigDecimal.class, this.kdtEntrys, "taxRateAfter.text");
		dataBinder.registerBinding("entrys.revAmount", java.math.BigDecimal.class, this.kdtEntrys, "revAmount.text");
		dataBinder.registerBinding("entrys.putPayAmount", java.math.BigDecimal.class, this.kdtEntrys, "putPayAmount.text");
		dataBinder.registerBinding("entrys.marginAmount", java.math.BigDecimal.class, this.kdtEntrys, "marginAmount.text");
		dataBinder.registerBinding("AssEntrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtAssEntrys, "id.text");
		dataBinder.registerBinding("AssEntrys", com.kingdee.eas.custom.businessbills.ChangeManageAssEntryInfo.class, this.kdtAssEntrys, "userObject");
		dataBinder.registerBinding("AssEntrys.costTypeBefore", java.lang.Object.class, this.kdtAssEntrys, "costTypeBefore.text");
		dataBinder.registerBinding("AssEntrys.payWayBefore", com.kingdee.util.enums.Enum.class, this.kdtAssEntrys, "payWayBefore.text");
		dataBinder.registerBinding("AssEntrys.revObjectBefore", java.lang.Object.class, this.kdtAssEntrys, "revObjectBefore.text");
		dataBinder.registerBinding("AssEntrys.planDateBefore", java.util.Date.class, this.kdtAssEntrys, "planDateBefore.text");
		dataBinder.registerBinding("AssEntrys.taxRateBefore", java.math.BigDecimal.class, this.kdtAssEntrys, "taxRateBefore.text");
		dataBinder.registerBinding("AssEntrys.amountBefore", java.math.BigDecimal.class, this.kdtAssEntrys, "amountBefore.text");
		dataBinder.registerBinding("AssEntrys.revAmount", java.math.BigDecimal.class, this.kdtAssEntrys, "revAmount.text");
		dataBinder.registerBinding("AssEntrys.costTypeAfter", java.lang.Object.class, this.kdtAssEntrys, "costTypeAfter.text");
		dataBinder.registerBinding("AssEntrys.payWayAfter", com.kingdee.util.enums.Enum.class, this.kdtAssEntrys, "payWayAfter.text");
		dataBinder.registerBinding("AssEntrys.revObjectAfter", java.lang.Object.class, this.kdtAssEntrys, "revObjectAfter.text");
		dataBinder.registerBinding("AssEntrys.planDateAfter", java.util.Date.class, this.kdtAssEntrys, "planDateAfter.text");
		dataBinder.registerBinding("AssEntrys.taxRateAfter", java.math.BigDecimal.class, this.kdtAssEntrys, "taxRateAfter.text");
		dataBinder.registerBinding("AssEntrys.amountAfter", java.math.BigDecimal.class, this.kdtAssEntrys, "amountAfter.text");
		dataBinder.registerBinding("AssEntrys.planIdBefore", String.class, this.kdtAssEntrys, "planIdBefore.text");
		dataBinder.registerBinding("AssEntrys.planIdAfter", String.class, this.kdtAssEntrys, "planIdAfter.text");
		dataBinder.registerBinding("AssEntrys.taxRateInfoAfter", java.lang.Object.class, this.kdtAssEntrys, "taxRateInfoAfter.text");
		dataBinder.registerBinding("AssEntrys.taxRateInfoBefore", java.lang.Object.class, this.kdtAssEntrys, "taxRateInfoBefore.text");
		dataBinder.registerBinding("AssEntrys.appIdBefore", String.class, this.kdtAssEntrys, "appIdBefore.text");
		dataBinder.registerBinding("AssEntrys.appIdAfter", String.class, this.kdtAssEntrys, "appIdAfter.text");
		dataBinder.registerBinding("AssEntrys.superIdAfter", String.class, this.kdtAssEntrys, "superIdAfter.text");
		dataBinder.registerBinding("AssEntrys.superIdBefore", String.class, this.kdtAssEntrys, "superIdBefore.text");
		dataBinder.registerBinding("AssEntrys.beginEndBefore", com.kingdee.util.enums.Enum.class, this.kdtAssEntrys, "beginEndBefore.text");
		dataBinder.registerBinding("AssEntrys.beginEndAfter", com.kingdee.util.enums.Enum.class, this.kdtAssEntrys, "beginEndAfter.text");
		dataBinder.registerBinding("AssEntrys.marginAmount", java.math.BigDecimal.class, this.kdtAssEntrys, "marginAmount.text");
		dataBinder.registerBinding("AssEntrys.putPayAmount", java.math.BigDecimal.class, this.kdtAssEntrys, "putPayAmount.text");
		dataBinder.registerBinding("AssEntrys.revDate", java.util.Date.class, this.kdtAssEntrys, "revDate.text");
		dataBinder.registerBinding("OtherEntrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtIncomeEntrys, "id.text");
		dataBinder.registerBinding("OtherEntrys", com.kingdee.eas.custom.businessbills.ChangeManageOtherEntryInfo.class, this.kdtIncomeEntrys, "userObject");
		dataBinder.registerBinding("OtherEntrys.period", String.class, this.kdtIncomeEntrys, "period.text");
		dataBinder.registerBinding("OtherEntrys.noTaxInterest", java.math.BigDecimal.class, this.kdtIncomeEntrys, "noTaxInterest.text");
		dataBinder.registerBinding("OtherEntrys.noTaxCharge", java.math.BigDecimal.class, this.kdtIncomeEntrys, "noTaxCharge.text");
		dataBinder.registerBinding("OtherEntrys.noTaxConsult", java.math.BigDecimal.class, this.kdtIncomeEntrys, "noTaxConsult.text");
		dataBinder.registerBinding("OtherEntrys.noTaxInterestPlan", java.math.BigDecimal.class, this.kdtIncomeEntrys, "noTaxInterestPlan.text");
		dataBinder.registerBinding("OtherEntrys.noTaxChargePlan", java.math.BigDecimal.class, this.kdtIncomeEntrys, "noTaxChargePlan.text");
		dataBinder.registerBinding("OtherEntrys.noTaxConsultPlan", java.math.BigDecimal.class, this.kdtIncomeEntrys, "noTaxConsultPlan.text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.ChangeManageEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.businessbills.ChangeManageInfo)ov;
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
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contract", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizTypeBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endDateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("noTaxTotalRentBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalInterestBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalRentBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("equipmentBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("depositBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("initialPaymentBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("hirePurchaseBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("chargeBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("consultBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLesseeBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLessorBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rebateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherAmountBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherOutBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizTypeAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDateAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endDateAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("equipmentAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalRentAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalInterestAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("noTaxTotalInterestAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("depositAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("initialPaymentAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("hirePurchaseAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("chargeAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("consultAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rebateAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherAmountAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherOutAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLesseeAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLessorAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("equipment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("noTaxTotalInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("deposit", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("initialPayment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("hirePurchase", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("charge", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("consult", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rebate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherOut", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLessee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLessor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("versionBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("versionAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenantStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("receDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("errorMsg4Voucher", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("needCalIncome", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isStart", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isShare", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isIncomeEdited", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isElectronicInvoice", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isImport", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("depart", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenant", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestWay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDepart", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("subBizDepart", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sourceSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("projectName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("periodType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("alsoRentInt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("invType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("address", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("taxPayerType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("taxCoding", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("openBank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("cardBank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("telephone", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("IRR", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("XIRR", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interestRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("IRR_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("XIRR_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestWay_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestTime_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interestRate_ele", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("oldId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("newId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("netfinancing", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDepartStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("departStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("subBizDepartStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjInterestId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjTaxId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryG1", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryG2", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryG3", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("eleasingId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("projectNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("project", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interestState", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("province", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.issueBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.rentDateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.rentBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.principalBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.interestBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.issueAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.rentDateAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.rentAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.principalAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.interestAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.taxRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.noTaxInterestBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.noTaxInterestAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.amountAdjBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.amountAdjAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.ratioAdjBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.ratioAdjAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.planIdBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.planIdAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.taxRateInfo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.taxRateAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.revAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.putPayAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.marginAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.costTypeBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.payWayBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.revObjectBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.planDateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.taxRateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.amountBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.revAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.costTypeAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.payWayAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.revObjectAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.planDateAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.taxRateAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.amountAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.planIdBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.planIdAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.taxRateInfoAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.taxRateInfoBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.appIdBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.appIdAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.superIdAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.superIdBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.beginEndBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.beginEndAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.marginAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.putPayAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("AssEntrys.revDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.noTaxInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.noTaxCharge", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.noTaxConsult", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.noTaxInterestPlan", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.noTaxChargePlan", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("OtherEntrys.noTaxConsultPlan", ValidateHelper.ON_SAVE);    		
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
            txtbizTypeBefore.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"tenBizType.name")));

    pkstartDateBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getDateValue(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"startDate")));

    pkendDateBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getDateValue(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"endDate")));

    txtequipmentBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"euipment")));

    txttotalRentBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"totalRent")));

    txttotalInterestBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"totalInterest")));

    txtnoTaxTotalRentBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"totalInterestNoTax")));

    txtdepositBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"deposit")));

    txtinitialPaymentBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"initialPayment")));

    txthirePurchaseBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"hirePurchase")));

    txtchargeBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"charge")));

    txtconsultBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"consult")));

    txtinsuranceLesseeBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"premiumIn")));

    txtinsuranceLessorBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"premiumOut")));

    txtrebateBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"rebate")));

    txtotherAmountBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"otherAmount")));

    txtotherOutBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"otherOut")));

    txtversionBefore.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontract.getData(),"version")));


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
        sic.add(new SelectorItemInfo("number"));
        sic.add(new SelectorItemInfo("bizDate"));
        sic.add(new SelectorItemInfo("description"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("contract.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("contract.id"));
        	sic.add(new SelectorItemInfo("contract.number"));
        	sic.add(new SelectorItemInfo("contract.name"));
		}
        sic.add(new SelectorItemInfo("bizTypeBefore"));
        sic.add(new SelectorItemInfo("endDateBefore"));
        sic.add(new SelectorItemInfo("startDateBefore"));
        sic.add(new SelectorItemInfo("noTaxTotalRentBefore"));
        sic.add(new SelectorItemInfo("totalInterestBefore"));
        sic.add(new SelectorItemInfo("totalRentBefore"));
        sic.add(new SelectorItemInfo("equipmentBefore"));
        sic.add(new SelectorItemInfo("depositBefore"));
        sic.add(new SelectorItemInfo("initialPaymentBefore"));
        sic.add(new SelectorItemInfo("hirePurchaseBefore"));
        sic.add(new SelectorItemInfo("chargeBefore"));
        sic.add(new SelectorItemInfo("consultBefore"));
        sic.add(new SelectorItemInfo("insuranceLesseeBefore"));
        sic.add(new SelectorItemInfo("insuranceLessorBefore"));
        sic.add(new SelectorItemInfo("rebateBefore"));
        sic.add(new SelectorItemInfo("otherAmountBefore"));
        sic.add(new SelectorItemInfo("otherOutBefore"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizTypeAfter.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizTypeAfter.id"));
        	sic.add(new SelectorItemInfo("bizTypeAfter.number"));
        	sic.add(new SelectorItemInfo("bizTypeAfter.name"));
		}
        sic.add(new SelectorItemInfo("startDateAfter"));
        sic.add(new SelectorItemInfo("endDateAfter"));
        sic.add(new SelectorItemInfo("equipmentAfter"));
        sic.add(new SelectorItemInfo("totalRentAfter"));
        sic.add(new SelectorItemInfo("totalInterestAfter"));
        sic.add(new SelectorItemInfo("noTaxTotalInterestAfter"));
        sic.add(new SelectorItemInfo("depositAfter"));
        sic.add(new SelectorItemInfo("initialPaymentAfter"));
        sic.add(new SelectorItemInfo("hirePurchaseAfter"));
        sic.add(new SelectorItemInfo("chargeAfter"));
        sic.add(new SelectorItemInfo("consultAfter"));
        sic.add(new SelectorItemInfo("rebateAfter"));
        sic.add(new SelectorItemInfo("otherAmountAfter"));
        sic.add(new SelectorItemInfo("otherOutAfter"));
        sic.add(new SelectorItemInfo("insuranceLesseeAfter"));
        sic.add(new SelectorItemInfo("insuranceLessorAfter"));
        sic.add(new SelectorItemInfo("equipment"));
        sic.add(new SelectorItemInfo("totalRent"));
        sic.add(new SelectorItemInfo("totalInterest"));
        sic.add(new SelectorItemInfo("noTaxTotalInterest"));
        sic.add(new SelectorItemInfo("deposit"));
        sic.add(new SelectorItemInfo("initialPayment"));
        sic.add(new SelectorItemInfo("hirePurchase"));
        sic.add(new SelectorItemInfo("charge"));
        sic.add(new SelectorItemInfo("consult"));
        sic.add(new SelectorItemInfo("rebate"));
        sic.add(new SelectorItemInfo("otherAmount"));
        sic.add(new SelectorItemInfo("otherOut"));
        sic.add(new SelectorItemInfo("insuranceLessee"));
        sic.add(new SelectorItemInfo("insuranceLessor"));
        sic.add(new SelectorItemInfo("versionBefore"));
        sic.add(new SelectorItemInfo("versionAfter"));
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
			sic.add(new SelectorItemInfo("auditor.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("auditor.id"));
        	sic.add(new SelectorItemInfo("auditor.number"));
        	sic.add(new SelectorItemInfo("auditor.name"));
		}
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
        sic.add(new SelectorItemInfo("tenantStr"));
        sic.add(new SelectorItemInfo("receDate"));
        sic.add(new SelectorItemInfo("errorMsg4Voucher"));
        sic.add(new SelectorItemInfo("needCalIncome"));
        sic.add(new SelectorItemInfo("isStart"));
        sic.add(new SelectorItemInfo("isShare"));
        sic.add(new SelectorItemInfo("isIncomeEdited"));
        sic.add(new SelectorItemInfo("isElectronicInvoice"));
        sic.add(new SelectorItemInfo("isImport"));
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
			sic.add(new SelectorItemInfo("depart.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("depart.id"));
        	sic.add(new SelectorItemInfo("depart.number"));
        	sic.add(new SelectorItemInfo("depart.name"));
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
        sic.add(new SelectorItemInfo("adjustInterestWay"));
        sic.add(new SelectorItemInfo("adjustInterestTime"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizDepart.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizDepart.id"));
        	sic.add(new SelectorItemInfo("bizDepart.number"));
        	sic.add(new SelectorItemInfo("bizDepart.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("subBizDepart.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("subBizDepart.id"));
        	sic.add(new SelectorItemInfo("subBizDepart.number"));
        	sic.add(new SelectorItemInfo("subBizDepart.name"));
		}
        sic.add(new SelectorItemInfo("sourceSys"));
        sic.add(new SelectorItemInfo("projectName"));
        sic.add(new SelectorItemInfo("periodType"));
        sic.add(new SelectorItemInfo("alsoRentInt"));
        sic.add(new SelectorItemInfo("invType"));
        sic.add(new SelectorItemInfo("address"));
        sic.add(new SelectorItemInfo("taxPayerType"));
        sic.add(new SelectorItemInfo("taxCoding"));
        sic.add(new SelectorItemInfo("openBank"));
        sic.add(new SelectorItemInfo("cardBank"));
        sic.add(new SelectorItemInfo("telephone"));
        sic.add(new SelectorItemInfo("IRR"));
        sic.add(new SelectorItemInfo("XIRR"));
        sic.add(new SelectorItemInfo("interestRate"));
        sic.add(new SelectorItemInfo("IRR_ele"));
        sic.add(new SelectorItemInfo("XIRR_ele"));
        sic.add(new SelectorItemInfo("adjustInterestWay_ele"));
        sic.add(new SelectorItemInfo("adjustInterestTime_ele"));
        sic.add(new SelectorItemInfo("interestRate_ele"));
        sic.add(new SelectorItemInfo("oldId"));
        sic.add(new SelectorItemInfo("newId"));
        sic.add(new SelectorItemInfo("netfinancing"));
        sic.add(new SelectorItemInfo("bizDepartStr"));
        sic.add(new SelectorItemInfo("departStr"));
        sic.add(new SelectorItemInfo("subBizDepartStr"));
        sic.add(new SelectorItemInfo("adjInterestId"));
        sic.add(new SelectorItemInfo("adjTaxId"));
        sic.add(new SelectorItemInfo("industryG1"));
        sic.add(new SelectorItemInfo("industryG2"));
        sic.add(new SelectorItemInfo("industryG3"));
        sic.add(new SelectorItemInfo("eleasingId"));
        sic.add(new SelectorItemInfo("projectNumber"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("project.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("project.id"));
        	sic.add(new SelectorItemInfo("project.number"));
        	sic.add(new SelectorItemInfo("project.name"));
		}
        sic.add(new SelectorItemInfo("interestState"));
        sic.add(new SelectorItemInfo("province"));
    	sic.add(new SelectorItemInfo("entrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("entrys.issueBefore"));
    	sic.add(new SelectorItemInfo("entrys.rentDateBefore"));
    	sic.add(new SelectorItemInfo("entrys.rentBefore"));
    	sic.add(new SelectorItemInfo("entrys.principalBefore"));
    	sic.add(new SelectorItemInfo("entrys.interestBefore"));
    	sic.add(new SelectorItemInfo("entrys.issueAfter"));
    	sic.add(new SelectorItemInfo("entrys.rentDateAfter"));
    	sic.add(new SelectorItemInfo("entrys.rentAfter"));
    	sic.add(new SelectorItemInfo("entrys.principalAfter"));
    	sic.add(new SelectorItemInfo("entrys.interestAfter"));
    	sic.add(new SelectorItemInfo("entrys.taxRate"));
    	sic.add(new SelectorItemInfo("entrys.noTaxInterestBefore"));
    	sic.add(new SelectorItemInfo("entrys.noTaxInterestAfter"));
    	sic.add(new SelectorItemInfo("entrys.amountAdjBefore"));
    	sic.add(new SelectorItemInfo("entrys.amountAdjAfter"));
    	sic.add(new SelectorItemInfo("entrys.ratioAdjBefore"));
    	sic.add(new SelectorItemInfo("entrys.ratioAdjAfter"));
    	sic.add(new SelectorItemInfo("entrys.planIdBefore"));
    	sic.add(new SelectorItemInfo("entrys.planIdAfter"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.taxRateInfo.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.taxRateInfo.id"));
			sic.add(new SelectorItemInfo("entrys.taxRateInfo.tax"));
			sic.add(new SelectorItemInfo("entrys.taxRateInfo.name"));
        	sic.add(new SelectorItemInfo("entrys.taxRateInfo.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.taxRateAfter"));
    	sic.add(new SelectorItemInfo("entrys.revAmount"));
    	sic.add(new SelectorItemInfo("entrys.putPayAmount"));
    	sic.add(new SelectorItemInfo("entrys.marginAmount"));
    	sic.add(new SelectorItemInfo("AssEntrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.*"));
		}
		else{
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.costTypeBefore.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("AssEntrys.costTypeBefore.id"));
			sic.add(new SelectorItemInfo("AssEntrys.costTypeBefore.name"));
        	sic.add(new SelectorItemInfo("AssEntrys.costTypeBefore.number"));
		}
    	sic.add(new SelectorItemInfo("AssEntrys.payWayBefore"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.revObjectBefore.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("AssEntrys.revObjectBefore.id"));
			sic.add(new SelectorItemInfo("AssEntrys.revObjectBefore.name"));
        	sic.add(new SelectorItemInfo("AssEntrys.revObjectBefore.number"));
		}
    	sic.add(new SelectorItemInfo("AssEntrys.planDateBefore"));
    	sic.add(new SelectorItemInfo("AssEntrys.taxRateBefore"));
    	sic.add(new SelectorItemInfo("AssEntrys.amountBefore"));
    	sic.add(new SelectorItemInfo("AssEntrys.revAmount"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.costTypeAfter.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("AssEntrys.costTypeAfter.id"));
			sic.add(new SelectorItemInfo("AssEntrys.costTypeAfter.name"));
        	sic.add(new SelectorItemInfo("AssEntrys.costTypeAfter.number"));
		}
    	sic.add(new SelectorItemInfo("AssEntrys.payWayAfter"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.revObjectAfter.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("AssEntrys.revObjectAfter.id"));
			sic.add(new SelectorItemInfo("AssEntrys.revObjectAfter.name"));
        	sic.add(new SelectorItemInfo("AssEntrys.revObjectAfter.number"));
		}
    	sic.add(new SelectorItemInfo("AssEntrys.planDateAfter"));
    	sic.add(new SelectorItemInfo("AssEntrys.taxRateAfter"));
    	sic.add(new SelectorItemInfo("AssEntrys.amountAfter"));
    	sic.add(new SelectorItemInfo("AssEntrys.planIdBefore"));
    	sic.add(new SelectorItemInfo("AssEntrys.planIdAfter"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoAfter.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoAfter.id"));
			sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoAfter.tax"));
			sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoAfter.name"));
        	sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoAfter.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoBefore.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoBefore.id"));
			sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoBefore.tax"));
			sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoBefore.name"));
        	sic.add(new SelectorItemInfo("AssEntrys.taxRateInfoBefore.number"));
		}
    	sic.add(new SelectorItemInfo("AssEntrys.appIdBefore"));
    	sic.add(new SelectorItemInfo("AssEntrys.appIdAfter"));
    	sic.add(new SelectorItemInfo("AssEntrys.superIdAfter"));
    	sic.add(new SelectorItemInfo("AssEntrys.superIdBefore"));
    	sic.add(new SelectorItemInfo("AssEntrys.beginEndBefore"));
    	sic.add(new SelectorItemInfo("AssEntrys.beginEndAfter"));
    	sic.add(new SelectorItemInfo("AssEntrys.marginAmount"));
    	sic.add(new SelectorItemInfo("AssEntrys.putPayAmount"));
    	sic.add(new SelectorItemInfo("AssEntrys.revDate"));
    	sic.add(new SelectorItemInfo("OtherEntrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("OtherEntrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("OtherEntrys.period"));
    	sic.add(new SelectorItemInfo("OtherEntrys.noTaxInterest"));
    	sic.add(new SelectorItemInfo("OtherEntrys.noTaxCharge"));
    	sic.add(new SelectorItemInfo("OtherEntrys.noTaxConsult"));
    	sic.add(new SelectorItemInfo("OtherEntrys.noTaxInterestPlan"));
    	sic.add(new SelectorItemInfo("OtherEntrys.noTaxChargePlan"));
    	sic.add(new SelectorItemInfo("OtherEntrys.noTaxConsultPlan"));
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
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "ChangeManageEditUI");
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
        return com.kingdee.eas.custom.businessbills.client.ChangeManageEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.ChangeManageFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.ChangeManageInfo objectValue = new com.kingdee.eas.custom.businessbills.ChangeManageInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/ChangeManage";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.ChangeManageQuery");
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
		vo.put("invType",new Integer(0));
vo.put("taxPayerType",new Integer(-1));
vo.put("interestState","0");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}