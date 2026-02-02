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
public abstract class AbstractContractChangeEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractContractChangeEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contchangeType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteleasingId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contequipment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdeposit;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continitialPayment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conthirePurchase;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnetfinancing;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcharge;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contconsult;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLessor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLessee;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrebate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsourceSys;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalRent;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalInterest;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnoTaxInterest;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenBizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherOut;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contversionBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contversionAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDateBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendDateBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenBizTypeBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contequipmentBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdepositBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continitialPaymentBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conthirePurchaseBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contchargeBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contconsultBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLessorBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceLesseeBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrebateBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherAmountBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalRentBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalInterestBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnoTaxInterestBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contotherOutBefore;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contequipmentAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalRentAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalInterestAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnoTaxInterestAfter;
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
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtchangeType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteleasingId;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkendDate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtequipment;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtdeposit;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinitialPayment;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txthirePurchase;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnetfinancing;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcharge;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtconsult;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLessor;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLessee;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrebate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherAmount;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsourceSys;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalRent;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalInterest;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnoTaxInterest;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmttenBizType;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherOut;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtversionBefore;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtversionAfter;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDateBefore;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkendDateBefore;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmttenBizTypeBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtequipmentBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtdepositBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinitialPaymentBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txthirePurchaseBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtchargeBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtconsultBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLessorBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceLesseeBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrebateBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherAmountBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalRentBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalInterestBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnoTaxInterestBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtotherOutBefore;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtequipmentAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalRentAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalInterestAfter;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtnoTaxInterestAfter;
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
    protected com.kingdee.eas.custom.businessbills.ContractChangeInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractContractChangeEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractContractChangeEditUI.class.getName());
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
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contchangeType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteleasingId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contequipment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdeposit = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continitialPayment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conthirePurchase = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnetfinancing = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcharge = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contconsult = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLessor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLessee = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrebate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsourceSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalRent = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalInterest = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnoTaxInterest = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenBizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherOut = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contversionBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contversionAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDateBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendDateBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenBizTypeBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contequipmentBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdepositBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continitialPaymentBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conthirePurchaseBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contchargeBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contconsultBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLessorBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceLesseeBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrebateBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherAmountBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalRentBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalInterestBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnoTaxInterestBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contotherOutBefore = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contequipmentAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalRentAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalInterestAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnoTaxInterestAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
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
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtchangeType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txteleasingId = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtcontractNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkstartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkendDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtequipment = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdeposit = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinitialPayment = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txthirePurchase = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtnetfinancing = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtcharge = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtconsult = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLessor = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLessee = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrebate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtsourceSys = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttotalRent = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalInterest = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtnoTaxInterest = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmttenBizType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtotherOut = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtversionBefore = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtversionAfter = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkstartDateBefore = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkendDateBefore = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmttenBizTypeBefore = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtequipmentBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdepositBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinitialPaymentBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txthirePurchaseBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtchargeBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtconsultBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLessorBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceLesseeBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrebateBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherAmountBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalRentBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalInterestBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtnoTaxInterestBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtotherOutBefore = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtequipmentAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalRentAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalInterestAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtnoTaxInterestAfter = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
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
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contAuditor.setName("contAuditor");
        this.contchangeType.setName("contchangeType");
        this.conteleasingId.setName("conteleasingId");
        this.contcontractNumber.setName("contcontractNumber");
        this.contstartDate.setName("contstartDate");
        this.contendDate.setName("contendDate");
        this.contequipment.setName("contequipment");
        this.contdeposit.setName("contdeposit");
        this.continitialPayment.setName("continitialPayment");
        this.conthirePurchase.setName("conthirePurchase");
        this.contnetfinancing.setName("contnetfinancing");
        this.contcharge.setName("contcharge");
        this.contconsult.setName("contconsult");
        this.continsuranceLessor.setName("continsuranceLessor");
        this.continsuranceLessee.setName("continsuranceLessee");
        this.contrebate.setName("contrebate");
        this.contotherAmount.setName("contotherAmount");
        this.contsourceSys.setName("contsourceSys");
        this.conttotalRent.setName("conttotalRent");
        this.conttotalInterest.setName("conttotalInterest");
        this.contnoTaxInterest.setName("contnoTaxInterest");
        this.conttenBizType.setName("conttenBizType");
        this.contotherOut.setName("contotherOut");
        this.contversionBefore.setName("contversionBefore");
        this.contversionAfter.setName("contversionAfter");
        this.contstartDateBefore.setName("contstartDateBefore");
        this.contendDateBefore.setName("contendDateBefore");
        this.conttenBizTypeBefore.setName("conttenBizTypeBefore");
        this.contequipmentBefore.setName("contequipmentBefore");
        this.contdepositBefore.setName("contdepositBefore");
        this.continitialPaymentBefore.setName("continitialPaymentBefore");
        this.conthirePurchaseBefore.setName("conthirePurchaseBefore");
        this.contchargeBefore.setName("contchargeBefore");
        this.contconsultBefore.setName("contconsultBefore");
        this.continsuranceLessorBefore.setName("continsuranceLessorBefore");
        this.continsuranceLesseeBefore.setName("continsuranceLesseeBefore");
        this.contrebateBefore.setName("contrebateBefore");
        this.contotherAmountBefore.setName("contotherAmountBefore");
        this.conttotalRentBefore.setName("conttotalRentBefore");
        this.conttotalInterestBefore.setName("conttotalInterestBefore");
        this.contnoTaxInterestBefore.setName("contnoTaxInterestBefore");
        this.contotherOutBefore.setName("contotherOutBefore");
        this.contequipmentAfter.setName("contequipmentAfter");
        this.conttotalRentAfter.setName("conttotalRentAfter");
        this.conttotalInterestAfter.setName("conttotalInterestAfter");
        this.contnoTaxInterestAfter.setName("contnoTaxInterestAfter");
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
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.prmtAuditor.setName("prmtAuditor");
        this.txtchangeType.setName("txtchangeType");
        this.txteleasingId.setName("txteleasingId");
        this.txtcontractNumber.setName("txtcontractNumber");
        this.pkstartDate.setName("pkstartDate");
        this.pkendDate.setName("pkendDate");
        this.txtequipment.setName("txtequipment");
        this.txtdeposit.setName("txtdeposit");
        this.txtinitialPayment.setName("txtinitialPayment");
        this.txthirePurchase.setName("txthirePurchase");
        this.txtnetfinancing.setName("txtnetfinancing");
        this.txtcharge.setName("txtcharge");
        this.txtconsult.setName("txtconsult");
        this.txtinsuranceLessor.setName("txtinsuranceLessor");
        this.txtinsuranceLessee.setName("txtinsuranceLessee");
        this.txtrebate.setName("txtrebate");
        this.txtotherAmount.setName("txtotherAmount");
        this.txtsourceSys.setName("txtsourceSys");
        this.txttotalRent.setName("txttotalRent");
        this.txttotalInterest.setName("txttotalInterest");
        this.txtnoTaxInterest.setName("txtnoTaxInterest");
        this.prmttenBizType.setName("prmttenBizType");
        this.txtotherOut.setName("txtotherOut");
        this.txtversionBefore.setName("txtversionBefore");
        this.txtversionAfter.setName("txtversionAfter");
        this.pkstartDateBefore.setName("pkstartDateBefore");
        this.pkendDateBefore.setName("pkendDateBefore");
        this.prmttenBizTypeBefore.setName("prmttenBizTypeBefore");
        this.txtequipmentBefore.setName("txtequipmentBefore");
        this.txtdepositBefore.setName("txtdepositBefore");
        this.txtinitialPaymentBefore.setName("txtinitialPaymentBefore");
        this.txthirePurchaseBefore.setName("txthirePurchaseBefore");
        this.txtchargeBefore.setName("txtchargeBefore");
        this.txtconsultBefore.setName("txtconsultBefore");
        this.txtinsuranceLessorBefore.setName("txtinsuranceLessorBefore");
        this.txtinsuranceLesseeBefore.setName("txtinsuranceLesseeBefore");
        this.txtrebateBefore.setName("txtrebateBefore");
        this.txtotherAmountBefore.setName("txtotherAmountBefore");
        this.txttotalRentBefore.setName("txttotalRentBefore");
        this.txttotalInterestBefore.setName("txttotalInterestBefore");
        this.txtnoTaxInterestBefore.setName("txtnoTaxInterestBefore");
        this.txtotherOutBefore.setName("txtotherOutBefore");
        this.txtequipmentAfter.setName("txtequipmentAfter");
        this.txttotalRentAfter.setName("txttotalRentAfter");
        this.txttotalInterestAfter.setName("txttotalInterestAfter");
        this.txtnoTaxInterestAfter.setName("txtnoTaxInterestAfter");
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
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);		
        this.contAuditor.setBoundLabelAlignment(7);		
        this.contAuditor.setVisible(false);		
        this.contAuditor.setForeground(new java.awt.Color(0,0,0));
        // contchangeType		
        this.contchangeType.setBoundLabelText(resHelper.getString("contchangeType.boundLabelText"));		
        this.contchangeType.setBoundLabelLength(100);		
        this.contchangeType.setBoundLabelUnderline(true);		
        this.contchangeType.setVisible(true);
        // conteleasingId		
        this.conteleasingId.setBoundLabelText(resHelper.getString("conteleasingId.boundLabelText"));		
        this.conteleasingId.setBoundLabelLength(100);		
        this.conteleasingId.setBoundLabelUnderline(true);		
        this.conteleasingId.setVisible(true);
        // contcontractNumber		
        this.contcontractNumber.setBoundLabelText(resHelper.getString("contcontractNumber.boundLabelText"));		
        this.contcontractNumber.setBoundLabelLength(100);		
        this.contcontractNumber.setBoundLabelUnderline(true);		
        this.contcontractNumber.setVisible(true);
        // contstartDate		
        this.contstartDate.setBoundLabelText(resHelper.getString("contstartDate.boundLabelText"));		
        this.contstartDate.setBoundLabelLength(100);		
        this.contstartDate.setBoundLabelUnderline(true);		
        this.contstartDate.setVisible(true);
        // contendDate		
        this.contendDate.setBoundLabelText(resHelper.getString("contendDate.boundLabelText"));		
        this.contendDate.setBoundLabelLength(100);		
        this.contendDate.setBoundLabelUnderline(true);		
        this.contendDate.setVisible(true);
        // contequipment		
        this.contequipment.setBoundLabelText(resHelper.getString("contequipment.boundLabelText"));		
        this.contequipment.setBoundLabelLength(100);		
        this.contequipment.setBoundLabelUnderline(true);		
        this.contequipment.setVisible(true);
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
        // contnetfinancing		
        this.contnetfinancing.setBoundLabelText(resHelper.getString("contnetfinancing.boundLabelText"));		
        this.contnetfinancing.setBoundLabelLength(100);		
        this.contnetfinancing.setBoundLabelUnderline(true);		
        this.contnetfinancing.setVisible(false);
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
        // continsuranceLessor		
        this.continsuranceLessor.setBoundLabelText(resHelper.getString("continsuranceLessor.boundLabelText"));		
        this.continsuranceLessor.setBoundLabelLength(100);		
        this.continsuranceLessor.setBoundLabelUnderline(true);		
        this.continsuranceLessor.setVisible(true);
        // continsuranceLessee		
        this.continsuranceLessee.setBoundLabelText(resHelper.getString("continsuranceLessee.boundLabelText"));		
        this.continsuranceLessee.setBoundLabelLength(100);		
        this.continsuranceLessee.setBoundLabelUnderline(true);		
        this.continsuranceLessee.setVisible(true);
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
        // contsourceSys		
        this.contsourceSys.setBoundLabelText(resHelper.getString("contsourceSys.boundLabelText"));		
        this.contsourceSys.setBoundLabelLength(100);		
        this.contsourceSys.setBoundLabelUnderline(true);		
        this.contsourceSys.setVisible(false);		
        this.contsourceSys.setEnabled(false);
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
        // contnoTaxInterest		
        this.contnoTaxInterest.setBoundLabelText(resHelper.getString("contnoTaxInterest.boundLabelText"));		
        this.contnoTaxInterest.setBoundLabelLength(100);		
        this.contnoTaxInterest.setBoundLabelUnderline(true);		
        this.contnoTaxInterest.setVisible(true);
        // conttenBizType		
        this.conttenBizType.setBoundLabelText(resHelper.getString("conttenBizType.boundLabelText"));		
        this.conttenBizType.setBoundLabelLength(100);		
        this.conttenBizType.setBoundLabelUnderline(true);		
        this.conttenBizType.setVisible(true);
        // contotherOut		
        this.contotherOut.setBoundLabelText(resHelper.getString("contotherOut.boundLabelText"));		
        this.contotherOut.setBoundLabelLength(100);		
        this.contotherOut.setBoundLabelUnderline(true);		
        this.contotherOut.setVisible(true);
        // contversionBefore		
        this.contversionBefore.setBoundLabelText(resHelper.getString("contversionBefore.boundLabelText"));		
        this.contversionBefore.setBoundLabelLength(70);		
        this.contversionBefore.setBoundLabelUnderline(true);		
        this.contversionBefore.setVisible(true);
        // contversionAfter		
        this.contversionAfter.setBoundLabelText(resHelper.getString("contversionAfter.boundLabelText"));		
        this.contversionAfter.setBoundLabelLength(70);		
        this.contversionAfter.setBoundLabelUnderline(true);		
        this.contversionAfter.setVisible(true);
        // contstartDateBefore		
        this.contstartDateBefore.setBoundLabelText(resHelper.getString("contstartDateBefore.boundLabelText"));		
        this.contstartDateBefore.setBoundLabelLength(100);		
        this.contstartDateBefore.setBoundLabelUnderline(true);		
        this.contstartDateBefore.setVisible(true);
        // contendDateBefore		
        this.contendDateBefore.setBoundLabelText(resHelper.getString("contendDateBefore.boundLabelText"));		
        this.contendDateBefore.setBoundLabelLength(100);		
        this.contendDateBefore.setBoundLabelUnderline(true);		
        this.contendDateBefore.setVisible(true);
        // conttenBizTypeBefore		
        this.conttenBizTypeBefore.setBoundLabelText(resHelper.getString("conttenBizTypeBefore.boundLabelText"));		
        this.conttenBizTypeBefore.setBoundLabelLength(100);		
        this.conttenBizTypeBefore.setBoundLabelUnderline(true);		
        this.conttenBizTypeBefore.setVisible(true);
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
        // continsuranceLessorBefore		
        this.continsuranceLessorBefore.setBoundLabelText(resHelper.getString("continsuranceLessorBefore.boundLabelText"));		
        this.continsuranceLessorBefore.setBoundLabelLength(100);		
        this.continsuranceLessorBefore.setBoundLabelUnderline(true);		
        this.continsuranceLessorBefore.setVisible(true);
        // continsuranceLesseeBefore		
        this.continsuranceLesseeBefore.setBoundLabelText(resHelper.getString("continsuranceLesseeBefore.boundLabelText"));		
        this.continsuranceLesseeBefore.setBoundLabelLength(100);		
        this.continsuranceLesseeBefore.setBoundLabelUnderline(true);		
        this.continsuranceLesseeBefore.setVisible(true);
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
        // conttotalRentBefore		
        this.conttotalRentBefore.setBoundLabelText(resHelper.getString("conttotalRentBefore.boundLabelText"));		
        this.conttotalRentBefore.setBoundLabelLength(100);		
        this.conttotalRentBefore.setBoundLabelUnderline(true);		
        this.conttotalRentBefore.setVisible(true);
        // conttotalInterestBefore		
        this.conttotalInterestBefore.setBoundLabelText(resHelper.getString("conttotalInterestBefore.boundLabelText"));		
        this.conttotalInterestBefore.setBoundLabelLength(100);		
        this.conttotalInterestBefore.setBoundLabelUnderline(true);		
        this.conttotalInterestBefore.setVisible(true);
        // contnoTaxInterestBefore		
        this.contnoTaxInterestBefore.setBoundLabelText(resHelper.getString("contnoTaxInterestBefore.boundLabelText"));		
        this.contnoTaxInterestBefore.setBoundLabelLength(100);		
        this.contnoTaxInterestBefore.setBoundLabelUnderline(true);		
        this.contnoTaxInterestBefore.setVisible(true);
        // contotherOutBefore		
        this.contotherOutBefore.setBoundLabelText(resHelper.getString("contotherOutBefore.boundLabelText"));		
        this.contotherOutBefore.setBoundLabelLength(100);		
        this.contotherOutBefore.setBoundLabelUnderline(true);		
        this.contotherOutBefore.setVisible(true);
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
        // contnoTaxInterestAfter		
        this.contnoTaxInterestAfter.setBoundLabelText(resHelper.getString("contnoTaxInterestAfter.boundLabelText"));		
        this.contnoTaxInterestAfter.setBoundLabelLength(100);		
        this.contnoTaxInterestAfter.setBoundLabelUnderline(true);		
        this.contnoTaxInterestAfter.setVisible(true);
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
        // prmtCreator		
        this.prmtCreator.setEnabled(false);		
        this.prmtCreator.setRequired(false);		
        this.prmtCreator.setForeground(new java.awt.Color(0,0,0));		
        this.prmtCreator.setVisible(false);
        // kDDateCreateTime		
        this.kDDateCreateTime.setTimeEnabled(true);		
        this.kDDateCreateTime.setEnabled(false);		
        this.kDDateCreateTime.setRequired(false);		
        this.kDDateCreateTime.setForeground(new java.awt.Color(0,0,0));		
        this.kDDateCreateTime.setVisible(false);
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
        // txtNumber		
        this.txtNumber.setMaxLength(80);		
        this.txtNumber.setEnabled(false);		
        this.txtNumber.setHorizontalAlignment(2);		
        this.txtNumber.setRequired(false);		
        this.txtNumber.setForeground(new java.awt.Color(0,0,0));
        // pkBizDate		
        this.pkBizDate.setRequired(false);		
        this.pkBizDate.setForeground(new java.awt.Color(0,0,0));
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);		
        this.prmtAuditor.setRequired(false);		
        this.prmtAuditor.setForeground(new java.awt.Color(0,0,0));		
        this.prmtAuditor.setVisible(false);
        // txtchangeType		
        this.txtchangeType.setHorizontalAlignment(2);		
        this.txtchangeType.setMaxLength(200);		
        this.txtchangeType.setRequired(false);
        // txteleasingId		
        this.txteleasingId.setHorizontalAlignment(2);		
        this.txteleasingId.setMaxLength(100);		
        this.txteleasingId.setRequired(false);		
        this.txteleasingId.setVisible(false);
        // txtcontractNumber		
        this.txtcontractNumber.setHorizontalAlignment(2);		
        this.txtcontractNumber.setMaxLength(100);		
        this.txtcontractNumber.setRequired(false);
        // pkstartDate		
        this.pkstartDate.setRequired(false);
        // pkendDate		
        this.pkendDate.setRequired(false);
        // txtequipment		
        this.txtequipment.setHorizontalAlignment(2);		
        this.txtequipment.setDataType(1);		
        this.txtequipment.setSupportedEmpty(true);		
        this.txtequipment.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtequipment.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtequipment.setPrecision(2);		
        this.txtequipment.setRequired(false);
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
        // txtnetfinancing		
        this.txtnetfinancing.setHorizontalAlignment(2);		
        this.txtnetfinancing.setDataType(1);		
        this.txtnetfinancing.setSupportedEmpty(true);		
        this.txtnetfinancing.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtnetfinancing.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtnetfinancing.setPrecision(2);		
        this.txtnetfinancing.setRequired(false);		
        this.txtnetfinancing.setEnabled(false);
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
        // txtinsuranceLessor		
        this.txtinsuranceLessor.setHorizontalAlignment(2);		
        this.txtinsuranceLessor.setDataType(1);		
        this.txtinsuranceLessor.setSupportedEmpty(true);		
        this.txtinsuranceLessor.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLessor.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLessor.setPrecision(2);		
        this.txtinsuranceLessor.setRequired(false);
        // txtinsuranceLessee		
        this.txtinsuranceLessee.setHorizontalAlignment(2);		
        this.txtinsuranceLessee.setDataType(1);		
        this.txtinsuranceLessee.setSupportedEmpty(true);		
        this.txtinsuranceLessee.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLessee.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLessee.setPrecision(2);		
        this.txtinsuranceLessee.setRequired(false);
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
        // txtsourceSys		
        this.txtsourceSys.setVisible(false);		
        this.txtsourceSys.setHorizontalAlignment(2);		
        this.txtsourceSys.setMaxLength(100);		
        this.txtsourceSys.setRequired(false);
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
        // txtnoTaxInterest		
        this.txtnoTaxInterest.setHorizontalAlignment(2);		
        this.txtnoTaxInterest.setDataType(1);		
        this.txtnoTaxInterest.setSupportedEmpty(true);		
        this.txtnoTaxInterest.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtnoTaxInterest.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtnoTaxInterest.setPrecision(2);		
        this.txtnoTaxInterest.setRequired(false);
        // prmttenBizType		
        this.prmttenBizType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");		
        this.prmttenBizType.setEditable(true);		
        this.prmttenBizType.setDisplayFormat("$name$");		
        this.prmttenBizType.setEditFormat("$number$");		
        this.prmttenBizType.setCommitFormat("$number$");		
        this.prmttenBizType.setRequired(false);
        // txtotherOut		
        this.txtotherOut.setHorizontalAlignment(2);		
        this.txtotherOut.setDataType(1);		
        this.txtotherOut.setSupportedEmpty(true);		
        this.txtotherOut.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherOut.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherOut.setPrecision(2);		
        this.txtotherOut.setRequired(false);
        // txtversionBefore		
        this.txtversionBefore.setHorizontalAlignment(2);		
        this.txtversionBefore.setMaxLength(100);		
        this.txtversionBefore.setRequired(false);
        // txtversionAfter		
        this.txtversionAfter.setHorizontalAlignment(2);		
        this.txtversionAfter.setMaxLength(100);		
        this.txtversionAfter.setRequired(false);
        // pkstartDateBefore		
        this.pkstartDateBefore.setVisible(true);		
        this.pkstartDateBefore.setRequired(false);
        // pkendDateBefore		
        this.pkendDateBefore.setVisible(true);		
        this.pkendDateBefore.setRequired(false);
        // prmttenBizTypeBefore		
        this.prmttenBizTypeBefore.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");		
        this.prmttenBizTypeBefore.setVisible(true);		
        this.prmttenBizTypeBefore.setEditable(true);		
        this.prmttenBizTypeBefore.setDisplayFormat("$name$");		
        this.prmttenBizTypeBefore.setEditFormat("$number$");		
        this.prmttenBizTypeBefore.setCommitFormat("$number$");		
        this.prmttenBizTypeBefore.setRequired(false);
        // txtequipmentBefore		
        this.txtequipmentBefore.setVisible(true);		
        this.txtequipmentBefore.setHorizontalAlignment(2);		
        this.txtequipmentBefore.setDataType(1);		
        this.txtequipmentBefore.setSupportedEmpty(true);		
        this.txtequipmentBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtequipmentBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtequipmentBefore.setPrecision(10);		
        this.txtequipmentBefore.setRequired(false);
        // txtdepositBefore		
        this.txtdepositBefore.setVisible(true);		
        this.txtdepositBefore.setHorizontalAlignment(2);		
        this.txtdepositBefore.setDataType(1);		
        this.txtdepositBefore.setSupportedEmpty(true);		
        this.txtdepositBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtdepositBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtdepositBefore.setPrecision(10);		
        this.txtdepositBefore.setRequired(false);
        // txtinitialPaymentBefore		
        this.txtinitialPaymentBefore.setVisible(true);		
        this.txtinitialPaymentBefore.setHorizontalAlignment(2);		
        this.txtinitialPaymentBefore.setDataType(1);		
        this.txtinitialPaymentBefore.setSupportedEmpty(true);		
        this.txtinitialPaymentBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinitialPaymentBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinitialPaymentBefore.setPrecision(10);		
        this.txtinitialPaymentBefore.setRequired(false);
        // txthirePurchaseBefore		
        this.txthirePurchaseBefore.setVisible(true);		
        this.txthirePurchaseBefore.setHorizontalAlignment(2);		
        this.txthirePurchaseBefore.setDataType(1);		
        this.txthirePurchaseBefore.setSupportedEmpty(true);		
        this.txthirePurchaseBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txthirePurchaseBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txthirePurchaseBefore.setPrecision(10);		
        this.txthirePurchaseBefore.setRequired(false);
        // txtchargeBefore		
        this.txtchargeBefore.setVisible(true);		
        this.txtchargeBefore.setHorizontalAlignment(2);		
        this.txtchargeBefore.setDataType(1);		
        this.txtchargeBefore.setSupportedEmpty(true);		
        this.txtchargeBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtchargeBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtchargeBefore.setPrecision(10);		
        this.txtchargeBefore.setRequired(false);
        // txtconsultBefore		
        this.txtconsultBefore.setVisible(true);		
        this.txtconsultBefore.setHorizontalAlignment(2);		
        this.txtconsultBefore.setDataType(1);		
        this.txtconsultBefore.setSupportedEmpty(true);		
        this.txtconsultBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtconsultBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtconsultBefore.setPrecision(10);		
        this.txtconsultBefore.setRequired(false);
        // txtinsuranceLessorBefore		
        this.txtinsuranceLessorBefore.setVisible(true);		
        this.txtinsuranceLessorBefore.setHorizontalAlignment(2);		
        this.txtinsuranceLessorBefore.setDataType(1);		
        this.txtinsuranceLessorBefore.setSupportedEmpty(true);		
        this.txtinsuranceLessorBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLessorBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLessorBefore.setPrecision(10);		
        this.txtinsuranceLessorBefore.setRequired(false);
        // txtinsuranceLesseeBefore		
        this.txtinsuranceLesseeBefore.setVisible(true);		
        this.txtinsuranceLesseeBefore.setHorizontalAlignment(2);		
        this.txtinsuranceLesseeBefore.setDataType(1);		
        this.txtinsuranceLesseeBefore.setSupportedEmpty(true);		
        this.txtinsuranceLesseeBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLesseeBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLesseeBefore.setPrecision(10);		
        this.txtinsuranceLesseeBefore.setRequired(false);
        // txtrebateBefore		
        this.txtrebateBefore.setVisible(true);		
        this.txtrebateBefore.setHorizontalAlignment(2);		
        this.txtrebateBefore.setDataType(1);		
        this.txtrebateBefore.setSupportedEmpty(true);		
        this.txtrebateBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtrebateBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtrebateBefore.setPrecision(10);		
        this.txtrebateBefore.setRequired(false);
        // txtotherAmountBefore		
        this.txtotherAmountBefore.setVisible(true);		
        this.txtotherAmountBefore.setHorizontalAlignment(2);		
        this.txtotherAmountBefore.setDataType(1);		
        this.txtotherAmountBefore.setSupportedEmpty(true);		
        this.txtotherAmountBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherAmountBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherAmountBefore.setPrecision(10);		
        this.txtotherAmountBefore.setRequired(false);
        // txttotalRentBefore		
        this.txttotalRentBefore.setVisible(true);		
        this.txttotalRentBefore.setHorizontalAlignment(2);		
        this.txttotalRentBefore.setDataType(1);		
        this.txttotalRentBefore.setSupportedEmpty(true);		
        this.txttotalRentBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalRentBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalRentBefore.setPrecision(10);		
        this.txttotalRentBefore.setRequired(false);
        // txttotalInterestBefore		
        this.txttotalInterestBefore.setVisible(true);		
        this.txttotalInterestBefore.setHorizontalAlignment(2);		
        this.txttotalInterestBefore.setDataType(1);		
        this.txttotalInterestBefore.setSupportedEmpty(true);		
        this.txttotalInterestBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalInterestBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalInterestBefore.setPrecision(10);		
        this.txttotalInterestBefore.setRequired(false);
        // txtnoTaxInterestBefore		
        this.txtnoTaxInterestBefore.setVisible(true);		
        this.txtnoTaxInterestBefore.setHorizontalAlignment(2);		
        this.txtnoTaxInterestBefore.setDataType(1);		
        this.txtnoTaxInterestBefore.setSupportedEmpty(true);		
        this.txtnoTaxInterestBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtnoTaxInterestBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtnoTaxInterestBefore.setPrecision(10);		
        this.txtnoTaxInterestBefore.setRequired(false);
        // txtotherOutBefore		
        this.txtotherOutBefore.setVisible(true);		
        this.txtotherOutBefore.setHorizontalAlignment(2);		
        this.txtotherOutBefore.setDataType(1);		
        this.txtotherOutBefore.setSupportedEmpty(true);		
        this.txtotherOutBefore.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherOutBefore.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherOutBefore.setPrecision(10);		
        this.txtotherOutBefore.setRequired(false);
        // txtequipmentAfter		
        this.txtequipmentAfter.setVisible(true);		
        this.txtequipmentAfter.setHorizontalAlignment(2);		
        this.txtequipmentAfter.setDataType(1);		
        this.txtequipmentAfter.setSupportedEmpty(true);		
        this.txtequipmentAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtequipmentAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtequipmentAfter.setPrecision(10);		
        this.txtequipmentAfter.setRequired(false);
        // txttotalRentAfter		
        this.txttotalRentAfter.setVisible(true);		
        this.txttotalRentAfter.setHorizontalAlignment(2);		
        this.txttotalRentAfter.setDataType(1);		
        this.txttotalRentAfter.setSupportedEmpty(true);		
        this.txttotalRentAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalRentAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalRentAfter.setPrecision(10);		
        this.txttotalRentAfter.setRequired(false);
        // txttotalInterestAfter		
        this.txttotalInterestAfter.setVisible(true);		
        this.txttotalInterestAfter.setHorizontalAlignment(2);		
        this.txttotalInterestAfter.setDataType(1);		
        this.txttotalInterestAfter.setSupportedEmpty(true);		
        this.txttotalInterestAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalInterestAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalInterestAfter.setPrecision(10);		
        this.txttotalInterestAfter.setRequired(false);
        // txtnoTaxInterestAfter		
        this.txtnoTaxInterestAfter.setVisible(true);		
        this.txtnoTaxInterestAfter.setHorizontalAlignment(2);		
        this.txtnoTaxInterestAfter.setDataType(1);		
        this.txtnoTaxInterestAfter.setSupportedEmpty(true);		
        this.txtnoTaxInterestAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtnoTaxInterestAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtnoTaxInterestAfter.setPrecision(10);		
        this.txtnoTaxInterestAfter.setRequired(false);
        // txtdepositAfter		
        this.txtdepositAfter.setVisible(true);		
        this.txtdepositAfter.setHorizontalAlignment(2);		
        this.txtdepositAfter.setDataType(1);		
        this.txtdepositAfter.setSupportedEmpty(true);		
        this.txtdepositAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtdepositAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtdepositAfter.setPrecision(10);		
        this.txtdepositAfter.setRequired(false);
        // txtinitialPaymentAfter		
        this.txtinitialPaymentAfter.setVisible(true);		
        this.txtinitialPaymentAfter.setHorizontalAlignment(2);		
        this.txtinitialPaymentAfter.setDataType(1);		
        this.txtinitialPaymentAfter.setSupportedEmpty(true);		
        this.txtinitialPaymentAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinitialPaymentAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinitialPaymentAfter.setPrecision(10);		
        this.txtinitialPaymentAfter.setRequired(false);
        // txthirePurchaseAfter		
        this.txthirePurchaseAfter.setVisible(true);		
        this.txthirePurchaseAfter.setHorizontalAlignment(2);		
        this.txthirePurchaseAfter.setDataType(1);		
        this.txthirePurchaseAfter.setSupportedEmpty(true);		
        this.txthirePurchaseAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txthirePurchaseAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txthirePurchaseAfter.setPrecision(10);		
        this.txthirePurchaseAfter.setRequired(false);
        // txtchargeAfter		
        this.txtchargeAfter.setVisible(true);		
        this.txtchargeAfter.setHorizontalAlignment(2);		
        this.txtchargeAfter.setDataType(1);		
        this.txtchargeAfter.setSupportedEmpty(true);		
        this.txtchargeAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtchargeAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtchargeAfter.setPrecision(10);		
        this.txtchargeAfter.setRequired(false);
        // txtconsultAfter		
        this.txtconsultAfter.setVisible(true);		
        this.txtconsultAfter.setHorizontalAlignment(2);		
        this.txtconsultAfter.setDataType(1);		
        this.txtconsultAfter.setSupportedEmpty(true);		
        this.txtconsultAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtconsultAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtconsultAfter.setPrecision(10);		
        this.txtconsultAfter.setRequired(false);
        // txtrebateAfter		
        this.txtrebateAfter.setVisible(true);		
        this.txtrebateAfter.setHorizontalAlignment(2);		
        this.txtrebateAfter.setDataType(1);		
        this.txtrebateAfter.setSupportedEmpty(true);		
        this.txtrebateAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtrebateAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtrebateAfter.setPrecision(10);		
        this.txtrebateAfter.setRequired(false);
        // txtotherAmountAfter		
        this.txtotherAmountAfter.setVisible(true);		
        this.txtotherAmountAfter.setHorizontalAlignment(2);		
        this.txtotherAmountAfter.setDataType(1);		
        this.txtotherAmountAfter.setSupportedEmpty(true);		
        this.txtotherAmountAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherAmountAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherAmountAfter.setPrecision(10);		
        this.txtotherAmountAfter.setRequired(false);
        // txtotherOutAfter		
        this.txtotherOutAfter.setVisible(true);		
        this.txtotherOutAfter.setHorizontalAlignment(2);		
        this.txtotherOutAfter.setDataType(1);		
        this.txtotherOutAfter.setSupportedEmpty(true);		
        this.txtotherOutAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtotherOutAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtotherOutAfter.setPrecision(10);		
        this.txtotherOutAfter.setRequired(false);
        // txtinsuranceLesseeAfter		
        this.txtinsuranceLesseeAfter.setVisible(true);		
        this.txtinsuranceLesseeAfter.setHorizontalAlignment(2);		
        this.txtinsuranceLesseeAfter.setDataType(1);		
        this.txtinsuranceLesseeAfter.setSupportedEmpty(true);		
        this.txtinsuranceLesseeAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLesseeAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLesseeAfter.setPrecision(10);		
        this.txtinsuranceLesseeAfter.setRequired(false);
        // txtinsuranceLessorAfter		
        this.txtinsuranceLessorAfter.setVisible(true);		
        this.txtinsuranceLessorAfter.setHorizontalAlignment(2);		
        this.txtinsuranceLessorAfter.setDataType(1);		
        this.txtinsuranceLessorAfter.setSupportedEmpty(true);		
        this.txtinsuranceLessorAfter.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtinsuranceLessorAfter.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtinsuranceLessorAfter.setPrecision(10);		
        this.txtinsuranceLessorAfter.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtNumber,pkBizDate,txteleasingId,txtcontractNumber,prmttenBizType,txtchangeType,txtversionBefore,txtversionAfter,pkstartDate,pkendDate,txtequipment,txttotalRent,txttotalInterest,txtnoTaxInterest,txtdeposit,txtinitialPayment,txthirePurchase,txtcharge,txtconsult,txtinsuranceLessee,txtinsuranceLessor,txtrebate,txtotherAmount,txtotherOut,txtnetfinancing,txtsourceSys}));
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
        this.setBounds(new Rectangle(0, 0, 1000, 750));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1000, 750));
        contCreator.setBounds(new Rectangle(340, 694, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(340, 694, 270, 19, 0));
        contCreateTime.setBounds(new Rectangle(645, 700, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(645, 700, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(340, 725, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(340, 725, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(645, 728, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(645, 728, 270, 19, 0));
        contNumber.setBounds(new Rectangle(46, 8, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(46, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(666, 8, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(666, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contAuditor.setBounds(new Rectangle(48, 719, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(48, 719, 270, 19, 0));
        contchangeType.setBounds(new Rectangle(46, 606, 270, 19));
        this.add(contchangeType, new KDLayout.Constraints(46, 606, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conteleasingId.setBounds(new Rectangle(952, 727, 270, 19));
        this.add(conteleasingId, new KDLayout.Constraints(952, 727, 270, 19, 0));
        contcontractNumber.setBounds(new Rectangle(355, 8, 270, 19));
        this.add(contcontractNumber, new KDLayout.Constraints(355, 8, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDate.setBounds(new Rectangle(355, 41, 270, 19));
        this.add(contstartDate, new KDLayout.Constraints(355, 41, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contendDate.setBounds(new Rectangle(355, 74, 270, 19));
        this.add(contendDate, new KDLayout.Constraints(355, 74, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contequipment.setBounds(new Rectangle(666, 140, 270, 19));
        this.add(contequipment, new KDLayout.Constraints(666, 140, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contdeposit.setBounds(new Rectangle(666, 272, 270, 19));
        this.add(contdeposit, new KDLayout.Constraints(666, 272, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continitialPayment.setBounds(new Rectangle(666, 305, 270, 19));
        this.add(continitialPayment, new KDLayout.Constraints(666, 305, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conthirePurchase.setBounds(new Rectangle(666, 338, 270, 19));
        this.add(conthirePurchase, new KDLayout.Constraints(666, 338, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contnetfinancing.setBounds(new Rectangle(666, 606, 270, 19));
        this.add(contnetfinancing, new KDLayout.Constraints(666, 606, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcharge.setBounds(new Rectangle(666, 371, 270, 19));
        this.add(contcharge, new KDLayout.Constraints(666, 371, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contconsult.setBounds(new Rectangle(666, 404, 270, 19));
        this.add(contconsult, new KDLayout.Constraints(666, 404, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continsuranceLessor.setBounds(new Rectangle(666, 569, 270, 19));
        this.add(continsuranceLessor, new KDLayout.Constraints(666, 569, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continsuranceLessee.setBounds(new Rectangle(666, 536, 270, 19));
        this.add(continsuranceLessee, new KDLayout.Constraints(666, 536, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contrebate.setBounds(new Rectangle(666, 437, 270, 19));
        this.add(contrebate, new KDLayout.Constraints(666, 437, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contotherAmount.setBounds(new Rectangle(666, 470, 270, 19));
        this.add(contotherAmount, new KDLayout.Constraints(666, 470, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contsourceSys.setBounds(new Rectangle(948, 698, 270, 19));
        this.add(contsourceSys, new KDLayout.Constraints(948, 698, 270, 19, 0));
        conttotalRent.setBounds(new Rectangle(666, 173, 270, 19));
        this.add(conttotalRent, new KDLayout.Constraints(666, 173, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttotalInterest.setBounds(new Rectangle(666, 206, 270, 19));
        this.add(conttotalInterest, new KDLayout.Constraints(666, 206, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contnoTaxInterest.setBounds(new Rectangle(666, 239, 270, 19));
        this.add(contnoTaxInterest, new KDLayout.Constraints(666, 239, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttenBizType.setBounds(new Rectangle(355, 107, 270, 19));
        this.add(conttenBizType, new KDLayout.Constraints(355, 107, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherOut.setBounds(new Rectangle(666, 503, 270, 19));
        this.add(contotherOut, new KDLayout.Constraints(666, 503, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contversionBefore.setBounds(new Rectangle(355, 606, 130, 19));
        this.add(contversionBefore, new KDLayout.Constraints(355, 606, 130, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contversionAfter.setBounds(new Rectangle(495, 606, 130, 19));
        this.add(contversionAfter, new KDLayout.Constraints(495, 606, 130, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDateBefore.setBounds(new Rectangle(46, 41, 270, 19));
        this.add(contstartDateBefore, new KDLayout.Constraints(46, 41, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contendDateBefore.setBounds(new Rectangle(46, 74, 270, 19));
        this.add(contendDateBefore, new KDLayout.Constraints(46, 74, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttenBizTypeBefore.setBounds(new Rectangle(46, 107, 270, 19));
        this.add(conttenBizTypeBefore, new KDLayout.Constraints(46, 107, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contequipmentBefore.setBounds(new Rectangle(46, 140, 270, 19));
        this.add(contequipmentBefore, new KDLayout.Constraints(46, 140, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepositBefore.setBounds(new Rectangle(46, 272, 270, 19));
        this.add(contdepositBefore, new KDLayout.Constraints(46, 272, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continitialPaymentBefore.setBounds(new Rectangle(46, 305, 270, 19));
        this.add(continitialPaymentBefore, new KDLayout.Constraints(46, 305, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conthirePurchaseBefore.setBounds(new Rectangle(46, 338, 270, 19));
        this.add(conthirePurchaseBefore, new KDLayout.Constraints(46, 338, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contchargeBefore.setBounds(new Rectangle(46, 371, 270, 19));
        this.add(contchargeBefore, new KDLayout.Constraints(46, 371, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contconsultBefore.setBounds(new Rectangle(46, 404, 270, 19));
        this.add(contconsultBefore, new KDLayout.Constraints(46, 404, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continsuranceLessorBefore.setBounds(new Rectangle(46, 569, 270, 19));
        this.add(continsuranceLessorBefore, new KDLayout.Constraints(46, 569, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continsuranceLesseeBefore.setBounds(new Rectangle(46, 536, 270, 19));
        this.add(continsuranceLesseeBefore, new KDLayout.Constraints(46, 536, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrebateBefore.setBounds(new Rectangle(46, 437, 270, 19));
        this.add(contrebateBefore, new KDLayout.Constraints(46, 437, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherAmountBefore.setBounds(new Rectangle(46, 470, 270, 19));
        this.add(contotherAmountBefore, new KDLayout.Constraints(46, 470, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalRentBefore.setBounds(new Rectangle(46, 173, 270, 19));
        this.add(conttotalRentBefore, new KDLayout.Constraints(46, 173, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalInterestBefore.setBounds(new Rectangle(46, 206, 270, 19));
        this.add(conttotalInterestBefore, new KDLayout.Constraints(46, 206, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contnoTaxInterestBefore.setBounds(new Rectangle(46, 239, 270, 19));
        this.add(contnoTaxInterestBefore, new KDLayout.Constraints(46, 239, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherOutBefore.setBounds(new Rectangle(46, 503, 270, 19));
        this.add(contotherOutBefore, new KDLayout.Constraints(46, 503, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contequipmentAfter.setBounds(new Rectangle(355, 140, 270, 19));
        this.add(contequipmentAfter, new KDLayout.Constraints(355, 140, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalRentAfter.setBounds(new Rectangle(355, 173, 270, 19));
        this.add(conttotalRentAfter, new KDLayout.Constraints(355, 173, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalInterestAfter.setBounds(new Rectangle(355, 206, 270, 19));
        this.add(conttotalInterestAfter, new KDLayout.Constraints(355, 206, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contnoTaxInterestAfter.setBounds(new Rectangle(355, 239, 270, 19));
        this.add(contnoTaxInterestAfter, new KDLayout.Constraints(355, 239, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdepositAfter.setBounds(new Rectangle(355, 272, 270, 19));
        this.add(contdepositAfter, new KDLayout.Constraints(355, 272, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continitialPaymentAfter.setBounds(new Rectangle(355, 305, 270, 19));
        this.add(continitialPaymentAfter, new KDLayout.Constraints(355, 305, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conthirePurchaseAfter.setBounds(new Rectangle(355, 338, 270, 19));
        this.add(conthirePurchaseAfter, new KDLayout.Constraints(355, 338, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contchargeAfter.setBounds(new Rectangle(355, 371, 270, 19));
        this.add(contchargeAfter, new KDLayout.Constraints(355, 371, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contconsultAfter.setBounds(new Rectangle(355, 404, 270, 19));
        this.add(contconsultAfter, new KDLayout.Constraints(355, 404, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrebateAfter.setBounds(new Rectangle(355, 437, 270, 19));
        this.add(contrebateAfter, new KDLayout.Constraints(355, 437, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherAmountAfter.setBounds(new Rectangle(355, 470, 270, 19));
        this.add(contotherAmountAfter, new KDLayout.Constraints(355, 470, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contotherOutAfter.setBounds(new Rectangle(355, 503, 270, 19));
        this.add(contotherOutAfter, new KDLayout.Constraints(355, 503, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continsuranceLesseeAfter.setBounds(new Rectangle(355, 536, 270, 19));
        this.add(continsuranceLesseeAfter, new KDLayout.Constraints(355, 536, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continsuranceLessorAfter.setBounds(new Rectangle(355, 569, 270, 19));
        this.add(continsuranceLessorAfter, new KDLayout.Constraints(355, 569, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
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
        //contAuditor
        contAuditor.setBoundEditor(prmtAuditor);
        //contchangeType
        contchangeType.setBoundEditor(txtchangeType);
        //conteleasingId
        conteleasingId.setBoundEditor(txteleasingId);
        //contcontractNumber
        contcontractNumber.setBoundEditor(txtcontractNumber);
        //contstartDate
        contstartDate.setBoundEditor(pkstartDate);
        //contendDate
        contendDate.setBoundEditor(pkendDate);
        //contequipment
        contequipment.setBoundEditor(txtequipment);
        //contdeposit
        contdeposit.setBoundEditor(txtdeposit);
        //continitialPayment
        continitialPayment.setBoundEditor(txtinitialPayment);
        //conthirePurchase
        conthirePurchase.setBoundEditor(txthirePurchase);
        //contnetfinancing
        contnetfinancing.setBoundEditor(txtnetfinancing);
        //contcharge
        contcharge.setBoundEditor(txtcharge);
        //contconsult
        contconsult.setBoundEditor(txtconsult);
        //continsuranceLessor
        continsuranceLessor.setBoundEditor(txtinsuranceLessor);
        //continsuranceLessee
        continsuranceLessee.setBoundEditor(txtinsuranceLessee);
        //contrebate
        contrebate.setBoundEditor(txtrebate);
        //contotherAmount
        contotherAmount.setBoundEditor(txtotherAmount);
        //contsourceSys
        contsourceSys.setBoundEditor(txtsourceSys);
        //conttotalRent
        conttotalRent.setBoundEditor(txttotalRent);
        //conttotalInterest
        conttotalInterest.setBoundEditor(txttotalInterest);
        //contnoTaxInterest
        contnoTaxInterest.setBoundEditor(txtnoTaxInterest);
        //conttenBizType
        conttenBizType.setBoundEditor(prmttenBizType);
        //contotherOut
        contotherOut.setBoundEditor(txtotherOut);
        //contversionBefore
        contversionBefore.setBoundEditor(txtversionBefore);
        //contversionAfter
        contversionAfter.setBoundEditor(txtversionAfter);
        //contstartDateBefore
        contstartDateBefore.setBoundEditor(pkstartDateBefore);
        //contendDateBefore
        contendDateBefore.setBoundEditor(pkendDateBefore);
        //conttenBizTypeBefore
        conttenBizTypeBefore.setBoundEditor(prmttenBizTypeBefore);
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
        //continsuranceLessorBefore
        continsuranceLessorBefore.setBoundEditor(txtinsuranceLessorBefore);
        //continsuranceLesseeBefore
        continsuranceLesseeBefore.setBoundEditor(txtinsuranceLesseeBefore);
        //contrebateBefore
        contrebateBefore.setBoundEditor(txtrebateBefore);
        //contotherAmountBefore
        contotherAmountBefore.setBoundEditor(txtotherAmountBefore);
        //conttotalRentBefore
        conttotalRentBefore.setBoundEditor(txttotalRentBefore);
        //conttotalInterestBefore
        conttotalInterestBefore.setBoundEditor(txttotalInterestBefore);
        //contnoTaxInterestBefore
        contnoTaxInterestBefore.setBoundEditor(txtnoTaxInterestBefore);
        //contotherOutBefore
        contotherOutBefore.setBoundEditor(txtotherOutBefore);
        //contequipmentAfter
        contequipmentAfter.setBoundEditor(txtequipmentAfter);
        //conttotalRentAfter
        conttotalRentAfter.setBoundEditor(txttotalRentAfter);
        //conttotalInterestAfter
        conttotalInterestAfter.setBoundEditor(txttotalInterestAfter);
        //contnoTaxInterestAfter
        contnoTaxInterestAfter.setBoundEditor(txtnoTaxInterestAfter);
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
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("changeType", String.class, this.txtchangeType, "text");
		dataBinder.registerBinding("eleasingId", String.class, this.txteleasingId, "text");
		dataBinder.registerBinding("contractNumber", String.class, this.txtcontractNumber, "text");
		dataBinder.registerBinding("startDate", java.util.Date.class, this.pkstartDate, "value");
		dataBinder.registerBinding("endDate", java.util.Date.class, this.pkendDate, "value");
		dataBinder.registerBinding("equipment", java.math.BigDecimal.class, this.txtequipment, "value");
		dataBinder.registerBinding("deposit", java.math.BigDecimal.class, this.txtdeposit, "value");
		dataBinder.registerBinding("initialPayment", java.math.BigDecimal.class, this.txtinitialPayment, "value");
		dataBinder.registerBinding("hirePurchase", java.math.BigDecimal.class, this.txthirePurchase, "value");
		dataBinder.registerBinding("netfinancing", java.math.BigDecimal.class, this.txtnetfinancing, "value");
		dataBinder.registerBinding("charge", java.math.BigDecimal.class, this.txtcharge, "value");
		dataBinder.registerBinding("consult", java.math.BigDecimal.class, this.txtconsult, "value");
		dataBinder.registerBinding("insuranceLessor", java.math.BigDecimal.class, this.txtinsuranceLessor, "value");
		dataBinder.registerBinding("insuranceLessee", java.math.BigDecimal.class, this.txtinsuranceLessee, "value");
		dataBinder.registerBinding("rebate", java.math.BigDecimal.class, this.txtrebate, "value");
		dataBinder.registerBinding("otherAmount", java.math.BigDecimal.class, this.txtotherAmount, "value");
		dataBinder.registerBinding("sourceSys", String.class, this.txtsourceSys, "text");
		dataBinder.registerBinding("totalRent", java.math.BigDecimal.class, this.txttotalRent, "value");
		dataBinder.registerBinding("totalInterest", java.math.BigDecimal.class, this.txttotalInterest, "value");
		dataBinder.registerBinding("noTaxInterest", java.math.BigDecimal.class, this.txtnoTaxInterest, "value");
		dataBinder.registerBinding("tenBizType", com.kingdee.eas.custom.basedata.TenBizTypeInfo.class, this.prmttenBizType, "data");
		dataBinder.registerBinding("otherOut", java.math.BigDecimal.class, this.txtotherOut, "value");
		dataBinder.registerBinding("versionBefore", String.class, this.txtversionBefore, "text");
		dataBinder.registerBinding("versionAfter", String.class, this.txtversionAfter, "text");
		dataBinder.registerBinding("startDateBefore", java.util.Date.class, this.pkstartDateBefore, "value");
		dataBinder.registerBinding("endDateBefore", java.util.Date.class, this.pkendDateBefore, "value");
		dataBinder.registerBinding("tenBizTypeBefore", com.kingdee.eas.custom.basedata.TenBizTypeInfo.class, this.prmttenBizTypeBefore, "data");
		dataBinder.registerBinding("equipmentBefore", java.math.BigDecimal.class, this.txtequipmentBefore, "value");
		dataBinder.registerBinding("depositBefore", java.math.BigDecimal.class, this.txtdepositBefore, "value");
		dataBinder.registerBinding("initialPaymentBefore", java.math.BigDecimal.class, this.txtinitialPaymentBefore, "value");
		dataBinder.registerBinding("hirePurchaseBefore", java.math.BigDecimal.class, this.txthirePurchaseBefore, "value");
		dataBinder.registerBinding("chargeBefore", java.math.BigDecimal.class, this.txtchargeBefore, "value");
		dataBinder.registerBinding("consultBefore", java.math.BigDecimal.class, this.txtconsultBefore, "value");
		dataBinder.registerBinding("insuranceLessorBefore", java.math.BigDecimal.class, this.txtinsuranceLessorBefore, "value");
		dataBinder.registerBinding("insuranceLesseeBefore", java.math.BigDecimal.class, this.txtinsuranceLesseeBefore, "value");
		dataBinder.registerBinding("rebateBefore", java.math.BigDecimal.class, this.txtrebateBefore, "value");
		dataBinder.registerBinding("otherAmountBefore", java.math.BigDecimal.class, this.txtotherAmountBefore, "value");
		dataBinder.registerBinding("totalRentBefore", java.math.BigDecimal.class, this.txttotalRentBefore, "value");
		dataBinder.registerBinding("totalInterestBefore", java.math.BigDecimal.class, this.txttotalInterestBefore, "value");
		dataBinder.registerBinding("noTaxInterestBefore", java.math.BigDecimal.class, this.txtnoTaxInterestBefore, "value");
		dataBinder.registerBinding("otherOutBefore", java.math.BigDecimal.class, this.txtotherOutBefore, "value");
		dataBinder.registerBinding("equipmentAfter", java.math.BigDecimal.class, this.txtequipmentAfter, "value");
		dataBinder.registerBinding("totalRentAfter", java.math.BigDecimal.class, this.txttotalRentAfter, "value");
		dataBinder.registerBinding("totalInterestAfter", java.math.BigDecimal.class, this.txttotalInterestAfter, "value");
		dataBinder.registerBinding("noTaxInterestAfter", java.math.BigDecimal.class, this.txtnoTaxInterestAfter, "value");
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
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.ContractChangeEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.businessbills.ContractChangeInfo)ov;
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
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("changeType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("eleasingId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("equipment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("deposit", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("initialPayment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("hirePurchase", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("netfinancing", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("charge", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("consult", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLessor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLessee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rebate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sourceSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("noTaxInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenBizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherOut", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("versionBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("versionAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endDateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenBizTypeBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("equipmentBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("depositBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("initialPaymentBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("hirePurchaseBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("chargeBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("consultBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLessorBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceLesseeBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rebateBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherAmountBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalRentBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalInterestBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("noTaxInterestBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("otherOutBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("equipmentAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalRentAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalInterestAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("noTaxInterestAfter", ValidateHelper.ON_SAVE);    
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("auditor.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("auditor.id"));
        	sic.add(new SelectorItemInfo("auditor.number"));
        	sic.add(new SelectorItemInfo("auditor.name"));
		}
        sic.add(new SelectorItemInfo("changeType"));
        sic.add(new SelectorItemInfo("eleasingId"));
        sic.add(new SelectorItemInfo("contractNumber"));
        sic.add(new SelectorItemInfo("startDate"));
        sic.add(new SelectorItemInfo("endDate"));
        sic.add(new SelectorItemInfo("equipment"));
        sic.add(new SelectorItemInfo("deposit"));
        sic.add(new SelectorItemInfo("initialPayment"));
        sic.add(new SelectorItemInfo("hirePurchase"));
        sic.add(new SelectorItemInfo("netfinancing"));
        sic.add(new SelectorItemInfo("charge"));
        sic.add(new SelectorItemInfo("consult"));
        sic.add(new SelectorItemInfo("insuranceLessor"));
        sic.add(new SelectorItemInfo("insuranceLessee"));
        sic.add(new SelectorItemInfo("rebate"));
        sic.add(new SelectorItemInfo("otherAmount"));
        sic.add(new SelectorItemInfo("sourceSys"));
        sic.add(new SelectorItemInfo("totalRent"));
        sic.add(new SelectorItemInfo("totalInterest"));
        sic.add(new SelectorItemInfo("noTaxInterest"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("tenBizType.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("tenBizType.id"));
        	sic.add(new SelectorItemInfo("tenBizType.number"));
        	sic.add(new SelectorItemInfo("tenBizType.name"));
		}
        sic.add(new SelectorItemInfo("otherOut"));
        sic.add(new SelectorItemInfo("versionBefore"));
        sic.add(new SelectorItemInfo("versionAfter"));
        sic.add(new SelectorItemInfo("startDateBefore"));
        sic.add(new SelectorItemInfo("endDateBefore"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("tenBizTypeBefore.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("tenBizTypeBefore.id"));
        	sic.add(new SelectorItemInfo("tenBizTypeBefore.number"));
        	sic.add(new SelectorItemInfo("tenBizTypeBefore.name"));
		}
        sic.add(new SelectorItemInfo("equipmentBefore"));
        sic.add(new SelectorItemInfo("depositBefore"));
        sic.add(new SelectorItemInfo("initialPaymentBefore"));
        sic.add(new SelectorItemInfo("hirePurchaseBefore"));
        sic.add(new SelectorItemInfo("chargeBefore"));
        sic.add(new SelectorItemInfo("consultBefore"));
        sic.add(new SelectorItemInfo("insuranceLessorBefore"));
        sic.add(new SelectorItemInfo("insuranceLesseeBefore"));
        sic.add(new SelectorItemInfo("rebateBefore"));
        sic.add(new SelectorItemInfo("otherAmountBefore"));
        sic.add(new SelectorItemInfo("totalRentBefore"));
        sic.add(new SelectorItemInfo("totalInterestBefore"));
        sic.add(new SelectorItemInfo("noTaxInterestBefore"));
        sic.add(new SelectorItemInfo("otherOutBefore"));
        sic.add(new SelectorItemInfo("equipmentAfter"));
        sic.add(new SelectorItemInfo("totalRentAfter"));
        sic.add(new SelectorItemInfo("totalInterestAfter"));
        sic.add(new SelectorItemInfo("noTaxInterestAfter"));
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
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "ContractChangeEditUI");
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
        return com.kingdee.eas.custom.businessbills.client.ContractChangeEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.ContractChangeFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.ContractChangeInfo objectValue = new com.kingdee.eas.custom.businessbills.ContractChangeInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/ContractChange";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.ContractChangeQuery");
	}
    

    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {        
        return null;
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