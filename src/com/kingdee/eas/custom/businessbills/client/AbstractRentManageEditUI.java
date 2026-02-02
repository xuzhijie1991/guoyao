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
public abstract class AbstractRentManageEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractRentManageEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpreVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contoffVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractMoney;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrentalAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contserviceFee;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contconsultFee;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continsuranceFee;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continitialPayment;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcashDeposit;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbeginDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpaperAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttargetAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contlessee;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiod;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontract;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsourceSys;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtpreVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtoffVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcontractNum;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcontractMoney;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrentalAmount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtserviceFee;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtconsultFee;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinsuranceFee;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinitialPayment;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcashDeposit;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkbeginDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkendDate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtpaperAmount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttargetAmount;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtlessee;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtperiod;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontract;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsourceSys;
    protected com.kingdee.eas.custom.businessbills.RentManageInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractRentManageEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractRentManageEditUI.class.getName());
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
        this.contpreVoucherNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contoffVoucherNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractMoney = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrentalAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contserviceFee = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contconsultFee = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continsuranceFee = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continitialPayment = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcashDeposit = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbeginDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpaperAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttargetAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contlessee = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiod = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontract = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsourceSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtpreVoucherNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtoffVoucherNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtcontractNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkstartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtcontractMoney = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrentalAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtserviceFee = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtconsultFee = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinsuranceFee = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtinitialPayment = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtcashDeposit = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.pkbeginDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkendDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtpaperAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttargetAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtlessee = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtperiod = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcontract = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtsourceSys = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.contpreVoucherNum.setName("contpreVoucherNum");
        this.contoffVoucherNum.setName("contoffVoucherNum");
        this.contcontractNum.setName("contcontractNum");
        this.contstartDate.setName("contstartDate");
        this.contcontractMoney.setName("contcontractMoney");
        this.contrentalAmount.setName("contrentalAmount");
        this.contserviceFee.setName("contserviceFee");
        this.contconsultFee.setName("contconsultFee");
        this.continsuranceFee.setName("continsuranceFee");
        this.continitialPayment.setName("continitialPayment");
        this.contcashDeposit.setName("contcashDeposit");
        this.contbeginDate.setName("contbeginDate");
        this.contendDate.setName("contendDate");
        this.contpaperAmount.setName("contpaperAmount");
        this.conttargetAmount.setName("conttargetAmount");
        this.contlessee.setName("contlessee");
        this.contcompany.setName("contcompany");
        this.contperiod.setName("contperiod");
        this.contcontract.setName("contcontract");
        this.contsourceSys.setName("contsourceSys");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.txtpreVoucherNum.setName("txtpreVoucherNum");
        this.txtoffVoucherNum.setName("txtoffVoucherNum");
        this.txtcontractNum.setName("txtcontractNum");
        this.pkstartDate.setName("pkstartDate");
        this.txtcontractMoney.setName("txtcontractMoney");
        this.txtrentalAmount.setName("txtrentalAmount");
        this.txtserviceFee.setName("txtserviceFee");
        this.txtconsultFee.setName("txtconsultFee");
        this.txtinsuranceFee.setName("txtinsuranceFee");
        this.txtinitialPayment.setName("txtinitialPayment");
        this.txtcashDeposit.setName("txtcashDeposit");
        this.pkbeginDate.setName("pkbeginDate");
        this.pkendDate.setName("pkendDate");
        this.txtpaperAmount.setName("txtpaperAmount");
        this.txttargetAmount.setName("txttargetAmount");
        this.prmtlessee.setName("prmtlessee");
        this.prmtcompany.setName("prmtcompany");
        this.prmtperiod.setName("prmtperiod");
        this.prmtcontract.setName("prmtcontract");
        this.txtsourceSys.setName("txtsourceSys");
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
        // contcontractNum		
        this.contcontractNum.setBoundLabelText(resHelper.getString("contcontractNum.boundLabelText"));		
        this.contcontractNum.setBoundLabelLength(100);		
        this.contcontractNum.setBoundLabelUnderline(true);		
        this.contcontractNum.setVisible(false);
        // contstartDate		
        this.contstartDate.setBoundLabelText(resHelper.getString("contstartDate.boundLabelText"));		
        this.contstartDate.setBoundLabelLength(100);		
        this.contstartDate.setBoundLabelUnderline(true);		
        this.contstartDate.setVisible(true);
        // contcontractMoney		
        this.contcontractMoney.setBoundLabelText(resHelper.getString("contcontractMoney.boundLabelText"));		
        this.contcontractMoney.setBoundLabelLength(100);		
        this.contcontractMoney.setBoundLabelUnderline(true);		
        this.contcontractMoney.setVisible(true);
        // contrentalAmount		
        this.contrentalAmount.setBoundLabelText(resHelper.getString("contrentalAmount.boundLabelText"));		
        this.contrentalAmount.setBoundLabelLength(100);		
        this.contrentalAmount.setBoundLabelUnderline(true);		
        this.contrentalAmount.setVisible(true);
        // contserviceFee		
        this.contserviceFee.setBoundLabelText(resHelper.getString("contserviceFee.boundLabelText"));		
        this.contserviceFee.setBoundLabelLength(100);		
        this.contserviceFee.setBoundLabelUnderline(true);		
        this.contserviceFee.setVisible(true);
        // contconsultFee		
        this.contconsultFee.setBoundLabelText(resHelper.getString("contconsultFee.boundLabelText"));		
        this.contconsultFee.setBoundLabelLength(100);		
        this.contconsultFee.setBoundLabelUnderline(true);		
        this.contconsultFee.setVisible(true);
        // continsuranceFee		
        this.continsuranceFee.setBoundLabelText(resHelper.getString("continsuranceFee.boundLabelText"));		
        this.continsuranceFee.setBoundLabelLength(100);		
        this.continsuranceFee.setBoundLabelUnderline(true);		
        this.continsuranceFee.setVisible(true);
        // continitialPayment		
        this.continitialPayment.setBoundLabelText(resHelper.getString("continitialPayment.boundLabelText"));		
        this.continitialPayment.setBoundLabelLength(100);		
        this.continitialPayment.setBoundLabelUnderline(true);		
        this.continitialPayment.setVisible(true);
        // contcashDeposit		
        this.contcashDeposit.setBoundLabelText(resHelper.getString("contcashDeposit.boundLabelText"));		
        this.contcashDeposit.setBoundLabelLength(100);		
        this.contcashDeposit.setBoundLabelUnderline(true);		
        this.contcashDeposit.setVisible(true);
        // contbeginDate		
        this.contbeginDate.setBoundLabelText(resHelper.getString("contbeginDate.boundLabelText"));		
        this.contbeginDate.setBoundLabelLength(100);		
        this.contbeginDate.setBoundLabelUnderline(true);		
        this.contbeginDate.setVisible(false);
        // contendDate		
        this.contendDate.setBoundLabelText(resHelper.getString("contendDate.boundLabelText"));		
        this.contendDate.setBoundLabelLength(100);		
        this.contendDate.setBoundLabelUnderline(true);		
        this.contendDate.setVisible(true);
        // contpaperAmount		
        this.contpaperAmount.setBoundLabelText(resHelper.getString("contpaperAmount.boundLabelText"));		
        this.contpaperAmount.setBoundLabelLength(100);		
        this.contpaperAmount.setBoundLabelUnderline(true);		
        this.contpaperAmount.setVisible(true);
        // conttargetAmount		
        this.conttargetAmount.setBoundLabelText(resHelper.getString("conttargetAmount.boundLabelText"));		
        this.conttargetAmount.setBoundLabelLength(100);		
        this.conttargetAmount.setBoundLabelUnderline(true);		
        this.conttargetAmount.setVisible(true);
        // contlessee		
        this.contlessee.setBoundLabelText(resHelper.getString("contlessee.boundLabelText"));		
        this.contlessee.setBoundLabelLength(100);		
        this.contlessee.setBoundLabelUnderline(true);		
        this.contlessee.setVisible(true);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contperiod		
        this.contperiod.setBoundLabelText(resHelper.getString("contperiod.boundLabelText"));		
        this.contperiod.setBoundLabelLength(100);		
        this.contperiod.setBoundLabelUnderline(true);		
        this.contperiod.setVisible(true);
        // contcontract		
        this.contcontract.setBoundLabelText(resHelper.getString("contcontract.boundLabelText"));		
        this.contcontract.setBoundLabelLength(100);		
        this.contcontract.setBoundLabelUnderline(true);		
        this.contcontract.setVisible(true);
        // contsourceSys		
        this.contsourceSys.setBoundLabelText(resHelper.getString("contsourceSys.boundLabelText"));		
        this.contsourceSys.setBoundLabelLength(100);		
        this.contsourceSys.setBoundLabelUnderline(true);		
        this.contsourceSys.setVisible(true);
        // prmtCreator		
        this.prmtCreator.setEnabled(false);		
        this.prmtCreator.setVisible(false);
        // kDDateCreateTime		
        this.kDDateCreateTime.setTimeEnabled(true);		
        this.kDDateCreateTime.setEnabled(false);		
        this.kDDateCreateTime.setVisible(false);
        // prmtLastUpdateUser		
        this.prmtLastUpdateUser.setEnabled(false);		
        this.prmtLastUpdateUser.setVisible(false);
        // kDDateLastUpdateTime		
        this.kDDateLastUpdateTime.setTimeEnabled(true);		
        this.kDDateLastUpdateTime.setEnabled(false);		
        this.kDDateLastUpdateTime.setVisible(false);
        // txtNumber		
        this.txtNumber.setMaxLength(80);
        // pkBizDate		
        this.pkBizDate.setVisible(false);		
        this.pkBizDate.setEnabled(true);
        // txtDescription		
        this.txtDescription.setMaxLength(80);		
        this.txtDescription.setVisible(false);
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);		
        this.prmtAuditor.setVisible(false);
        // txtpreVoucherNum		
        this.txtpreVoucherNum.setHorizontalAlignment(2);		
        this.txtpreVoucherNum.setMaxLength(100);		
        this.txtpreVoucherNum.setRequired(false);
        // txtoffVoucherNum		
        this.txtoffVoucherNum.setHorizontalAlignment(2);		
        this.txtoffVoucherNum.setMaxLength(100);		
        this.txtoffVoucherNum.setRequired(false);
        // txtcontractNum		
        this.txtcontractNum.setHorizontalAlignment(2);		
        this.txtcontractNum.setMaxLength(100);		
        this.txtcontractNum.setRequired(false);		
        this.txtcontractNum.setVisible(false);
        // pkstartDate		
        this.pkstartDate.setRequired(false);
        // txtcontractMoney		
        this.txtcontractMoney.setHorizontalAlignment(2);		
        this.txtcontractMoney.setDataType(1);		
        this.txtcontractMoney.setSupportedEmpty(true);		
        this.txtcontractMoney.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtcontractMoney.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtcontractMoney.setPrecision(2);		
        this.txtcontractMoney.setRequired(false);
        // txtrentalAmount		
        this.txtrentalAmount.setHorizontalAlignment(2);		
        this.txtrentalAmount.setDataType(1);		
        this.txtrentalAmount.setSupportedEmpty(true);		
        this.txtrentalAmount.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtrentalAmount.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtrentalAmount.setPrecision(2);		
        this.txtrentalAmount.setRequired(false);
        // txtserviceFee		
        this.txtserviceFee.setHorizontalAlignment(2);		
        this.txtserviceFee.setDataType(1);		
        this.txtserviceFee.setSupportedEmpty(true);		
        this.txtserviceFee.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtserviceFee.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtserviceFee.setPrecision(2);		
        this.txtserviceFee.setRequired(false);
        // txtconsultFee		
        this.txtconsultFee.setHorizontalAlignment(2);		
        this.txtconsultFee.setDataType(1);		
        this.txtconsultFee.setSupportedEmpty(true);		
        this.txtconsultFee.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtconsultFee.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtconsultFee.setPrecision(2);		
        this.txtconsultFee.setRequired(false);
        // txtinsuranceFee		
        this.txtinsuranceFee.setHorizontalAlignment(2);		
        this.txtinsuranceFee.setDataType(1);		
        this.txtinsuranceFee.setSupportedEmpty(true);		
        this.txtinsuranceFee.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtinsuranceFee.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtinsuranceFee.setPrecision(2);		
        this.txtinsuranceFee.setRequired(false);
        // txtinitialPayment		
        this.txtinitialPayment.setHorizontalAlignment(2);		
        this.txtinitialPayment.setDataType(1);		
        this.txtinitialPayment.setSupportedEmpty(true);		
        this.txtinitialPayment.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtinitialPayment.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtinitialPayment.setPrecision(2);		
        this.txtinitialPayment.setRequired(false);
        // txtcashDeposit		
        this.txtcashDeposit.setHorizontalAlignment(2);		
        this.txtcashDeposit.setDataType(1);		
        this.txtcashDeposit.setSupportedEmpty(true);		
        this.txtcashDeposit.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtcashDeposit.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtcashDeposit.setPrecision(2);		
        this.txtcashDeposit.setRequired(false);
        // pkbeginDate		
        this.pkbeginDate.setRequired(false);		
        this.pkbeginDate.setVisible(false);
        // pkendDate		
        this.pkendDate.setRequired(false);
        // txtpaperAmount		
        this.txtpaperAmount.setHorizontalAlignment(2);		
        this.txtpaperAmount.setDataType(1);		
        this.txtpaperAmount.setSupportedEmpty(true);		
        this.txtpaperAmount.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtpaperAmount.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtpaperAmount.setPrecision(2);		
        this.txtpaperAmount.setRequired(false);
        // txttargetAmount		
        this.txttargetAmount.setHorizontalAlignment(2);		
        this.txttargetAmount.setDataType(1);		
        this.txttargetAmount.setSupportedEmpty(true);		
        this.txttargetAmount.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txttargetAmount.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txttargetAmount.setPrecision(2);		
        this.txttargetAmount.setRequired(false);
        // prmtlessee		
        this.prmtlessee.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");		
        this.prmtlessee.setEditable(true);		
        this.prmtlessee.setDisplayFormat("$name$");		
        this.prmtlessee.setEditFormat("$number$");		
        this.prmtlessee.setCommitFormat("$number$");		
        this.prmtlessee.setRequired(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$name$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // prmtperiod		
        this.prmtperiod.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7PeriodQuery");		
        this.prmtperiod.setEditable(true);		
        this.prmtperiod.setDisplayFormat("$number$");		
        this.prmtperiod.setEditFormat("$number$");		
        this.prmtperiod.setCommitFormat("$number$");		
        this.prmtperiod.setRequired(false);
        // prmtcontract		
        this.prmtcontract.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtcontract.setEditable(true);		
        this.prmtcontract.setDisplayFormat("$number$");		
        this.prmtcontract.setEditFormat("$number$");		
        this.prmtcontract.setCommitFormat("$number$");		
        this.prmtcontract.setRequired(false);
        // txtsourceSys		
        this.txtsourceSys.setVisible(false);		
        this.txtsourceSys.setHorizontalAlignment(2);		
        this.txtsourceSys.setMaxLength(100);		
        this.txtsourceSys.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {prmtcompany,txtcontractNum,prmtcontract,pkbeginDate,prmtperiod,prmtlessee,txtrentalAmount,txtserviceFee,txtinsuranceFee,txtconsultFee,txtcashDeposit,txtinitialPayment,txtpreVoucherNum,txtoffVoucherNum,txtNumber,pkBizDate,txtDescription,prmtAuditor,prmtCreator,kDDateCreateTime,prmtLastUpdateUser,kDDateLastUpdateTime,pkstartDate,txtcontractMoney,pkendDate,txtpaperAmount,txttargetAmount,txtsourceSys}));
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
        this.add(contCreator, new KDLayout.Constraints(440, 524, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contCreateTime.setBounds(new Rectangle(730, 524, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(730, 524, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contLastUpdateUser.setBounds(new Rectangle(440, 555, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(440, 555, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateTime.setBounds(new Rectangle(730, 555, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(730, 555, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contNumber.setBounds(new Rectangle(58, 26, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(58, 26, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(78, 555, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(78, 555, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(78, 596, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(78, 596, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contAuditor.setBounds(new Rectangle(78, 524, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(78, 524, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpreVoucherNum.setBounds(new Rectangle(58, 146, 270, 19));
        this.add(contpreVoucherNum, new KDLayout.Constraints(58, 146, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contoffVoucherNum.setBounds(new Rectangle(382, 146, 270, 19));
        this.add(contoffVoucherNum, new KDLayout.Constraints(382, 146, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontractNum.setBounds(new Rectangle(382, 173, 270, 19));
        this.add(contcontractNum, new KDLayout.Constraints(382, 173, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDate.setBounds(new Rectangle(58, 122, 270, 19));
        this.add(contstartDate, new KDLayout.Constraints(58, 122, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontractMoney.setBounds(new Rectangle(382, 50, 270, 19));
        this.add(contcontractMoney, new KDLayout.Constraints(382, 50, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrentalAmount.setBounds(new Rectangle(58, 74, 270, 19));
        this.add(contrentalAmount, new KDLayout.Constraints(58, 74, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contserviceFee.setBounds(new Rectangle(382, 74, 270, 19));
        this.add(contserviceFee, new KDLayout.Constraints(382, 74, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contconsultFee.setBounds(new Rectangle(707, 74, 270, 19));
        this.add(contconsultFee, new KDLayout.Constraints(707, 74, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continsuranceFee.setBounds(new Rectangle(58, 98, 270, 19));
        this.add(continsuranceFee, new KDLayout.Constraints(58, 98, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continitialPayment.setBounds(new Rectangle(382, 98, 270, 19));
        this.add(continitialPayment, new KDLayout.Constraints(382, 98, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcashDeposit.setBounds(new Rectangle(707, 98, 270, 19));
        this.add(contcashDeposit, new KDLayout.Constraints(707, 98, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contbeginDate.setBounds(new Rectangle(58, 173, 270, 19));
        this.add(contbeginDate, new KDLayout.Constraints(58, 173, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contendDate.setBounds(new Rectangle(382, 122, 270, 19));
        this.add(contendDate, new KDLayout.Constraints(382, 122, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpaperAmount.setBounds(new Rectangle(707, 122, 270, 19));
        this.add(contpaperAmount, new KDLayout.Constraints(707, 122, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttargetAmount.setBounds(new Rectangle(707, 146, 270, 19));
        this.add(conttargetAmount, new KDLayout.Constraints(707, 146, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contlessee.setBounds(new Rectangle(707, 26, 270, 19));
        this.add(contlessee, new KDLayout.Constraints(707, 26, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcompany.setBounds(new Rectangle(707, 50, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(707, 50, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contperiod.setBounds(new Rectangle(58, 50, 270, 19));
        this.add(contperiod, new KDLayout.Constraints(58, 50, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontract.setBounds(new Rectangle(382, 26, 270, 19));
        this.add(contcontract, new KDLayout.Constraints(382, 26, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsourceSys.setBounds(new Rectangle(707, 173, 270, 19));
        this.add(contsourceSys, new KDLayout.Constraints(707, 173, 270, 19, 0));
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
        //contpreVoucherNum
        contpreVoucherNum.setBoundEditor(txtpreVoucherNum);
        //contoffVoucherNum
        contoffVoucherNum.setBoundEditor(txtoffVoucherNum);
        //contcontractNum
        contcontractNum.setBoundEditor(txtcontractNum);
        //contstartDate
        contstartDate.setBoundEditor(pkstartDate);
        //contcontractMoney
        contcontractMoney.setBoundEditor(txtcontractMoney);
        //contrentalAmount
        contrentalAmount.setBoundEditor(txtrentalAmount);
        //contserviceFee
        contserviceFee.setBoundEditor(txtserviceFee);
        //contconsultFee
        contconsultFee.setBoundEditor(txtconsultFee);
        //continsuranceFee
        continsuranceFee.setBoundEditor(txtinsuranceFee);
        //continitialPayment
        continitialPayment.setBoundEditor(txtinitialPayment);
        //contcashDeposit
        contcashDeposit.setBoundEditor(txtcashDeposit);
        //contbeginDate
        contbeginDate.setBoundEditor(pkbeginDate);
        //contendDate
        contendDate.setBoundEditor(pkendDate);
        //contpaperAmount
        contpaperAmount.setBoundEditor(txtpaperAmount);
        //conttargetAmount
        conttargetAmount.setBoundEditor(txttargetAmount);
        //contlessee
        contlessee.setBoundEditor(prmtlessee);
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contperiod
        contperiod.setBoundEditor(prmtperiod);
        //contcontract
        contcontract.setBoundEditor(prmtcontract);
        //contsourceSys
        contsourceSys.setBoundEditor(txtsourceSys);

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
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("preVoucherNum", String.class, this.txtpreVoucherNum, "text");
		dataBinder.registerBinding("offVoucherNum", String.class, this.txtoffVoucherNum, "text");
		dataBinder.registerBinding("contractNum", String.class, this.txtcontractNum, "text");
		dataBinder.registerBinding("startDate", java.util.Date.class, this.pkstartDate, "value");
		dataBinder.registerBinding("contractMoney", java.math.BigDecimal.class, this.txtcontractMoney, "value");
		dataBinder.registerBinding("rentalAmount", java.math.BigDecimal.class, this.txtrentalAmount, "value");
		dataBinder.registerBinding("serviceFee", java.math.BigDecimal.class, this.txtserviceFee, "value");
		dataBinder.registerBinding("consultFee", java.math.BigDecimal.class, this.txtconsultFee, "value");
		dataBinder.registerBinding("insuranceFee", java.math.BigDecimal.class, this.txtinsuranceFee, "value");
		dataBinder.registerBinding("initialPayment", java.math.BigDecimal.class, this.txtinitialPayment, "value");
		dataBinder.registerBinding("cashDeposit", java.math.BigDecimal.class, this.txtcashDeposit, "value");
		dataBinder.registerBinding("beginDate", java.util.Date.class, this.pkbeginDate, "value");
		dataBinder.registerBinding("endDate", java.util.Date.class, this.pkendDate, "value");
		dataBinder.registerBinding("paperAmount", java.math.BigDecimal.class, this.txtpaperAmount, "value");
		dataBinder.registerBinding("targetAmount", java.math.BigDecimal.class, this.txttargetAmount, "value");
		dataBinder.registerBinding("lessee", com.kingdee.eas.basedata.master.cssp.CustomerInfo.class, this.prmtlessee, "data");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("period", com.kingdee.eas.basedata.assistant.PeriodInfo.class, this.prmtperiod, "data");
		dataBinder.registerBinding("contract", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontract, "data");
		dataBinder.registerBinding("sourceSys", String.class, this.txtsourceSys, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.RentManageEditUIHandler";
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
        this.prmtcompany.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.businessbills.RentManageInfo)ov;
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
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("preVoucherNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("offVoucherNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractMoney", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rentalAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("serviceFee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("consultFee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("insuranceFee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("initialPayment", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("cashDeposit", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("beginDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("paperAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("targetAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lessee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contract", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sourceSys", ValidateHelper.ON_SAVE);    		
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
        sic.add(new SelectorItemInfo("preVoucherNum"));
        sic.add(new SelectorItemInfo("offVoucherNum"));
        sic.add(new SelectorItemInfo("contractNum"));
        sic.add(new SelectorItemInfo("startDate"));
        sic.add(new SelectorItemInfo("contractMoney"));
        sic.add(new SelectorItemInfo("rentalAmount"));
        sic.add(new SelectorItemInfo("serviceFee"));
        sic.add(new SelectorItemInfo("consultFee"));
        sic.add(new SelectorItemInfo("insuranceFee"));
        sic.add(new SelectorItemInfo("initialPayment"));
        sic.add(new SelectorItemInfo("cashDeposit"));
        sic.add(new SelectorItemInfo("beginDate"));
        sic.add(new SelectorItemInfo("endDate"));
        sic.add(new SelectorItemInfo("paperAmount"));
        sic.add(new SelectorItemInfo("targetAmount"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("lessee.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("lessee.id"));
        	sic.add(new SelectorItemInfo("lessee.number"));
        	sic.add(new SelectorItemInfo("lessee.name"));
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
			sic.add(new SelectorItemInfo("period.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("period.id"));
        	sic.add(new SelectorItemInfo("period.number"));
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
        sic.add(new SelectorItemInfo("sourceSys"));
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
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "RentManageEditUI");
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
        return com.kingdee.eas.custom.businessbills.client.RentManageEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.RentManageFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.RentManageInfo objectValue = new com.kingdee.eas.custom.businessbills.RentManageInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/RentManage";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.RentManageQuery");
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