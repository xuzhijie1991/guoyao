/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.client;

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
public abstract class AbstractAccruedInterestEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractAccruedInterestEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contisSameIndustry;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contisPledge;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contisBail;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contmonth;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrency;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contlendingRate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contleftCapital;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdays;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsectionRate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsectionCapital;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsectionTax;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrateAdjust;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcapitalAdjust;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttaxAdjust;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contisAccrue;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiod;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiodDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contloanType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdataSouce;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contlendingLimit;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contloanKind;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcontractNum;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isSameIndustry;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isPledge;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isBail;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtmonth;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbank;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcurrency;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtlendingRate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtleftCapital;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkendDate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtdays;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtsectionRate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtsectionCapital;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtsectionTax;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrateAdjust;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcapitalAdjust;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttaxAdjust;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isAccrue;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtperiod;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkperiodDate;
    protected com.kingdee.bos.ctrl.swing.KDComboBox loanType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDComboBox dataSouce;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtlendingLimit;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtloanKind;
    protected com.kingdee.eas.custom.gl.cf.AccruedInterestInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractAccruedInterestEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractAccruedInterestEditUI.class.getName());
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
        this.contcontractNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contisSameIndustry = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contisPledge = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contisBail = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contmonth = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcurrency = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contlendingRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contleftCapital = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdays = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsectionRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsectionCapital = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsectionTax = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrateAdjust = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcapitalAdjust = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttaxAdjust = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contisAccrue = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiod = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiodDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contloanType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdataSouce = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contlendingLimit = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contloanKind = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtcontractNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.isSameIndustry = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.isPledge = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.isBail = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtmonth = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtbank = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcurrency = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtlendingRate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtleftCapital = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.pkstartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkendDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtdays = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtsectionRate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtsectionCapital = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtsectionTax = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrateAdjust = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtcapitalAdjust = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttaxAdjust = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.isAccrue = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.prmtperiod = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkperiodDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.loanType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.dataSouce = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtlendingLimit = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtloanKind = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.contcontractNum.setName("contcontractNum");
        this.contisSameIndustry.setName("contisSameIndustry");
        this.contisPledge.setName("contisPledge");
        this.contisBail.setName("contisBail");
        this.contmonth.setName("contmonth");
        this.contbank.setName("contbank");
        this.contcurrency.setName("contcurrency");
        this.contlendingRate.setName("contlendingRate");
        this.contleftCapital.setName("contleftCapital");
        this.contstartDate.setName("contstartDate");
        this.contendDate.setName("contendDate");
        this.contdays.setName("contdays");
        this.contrate.setName("contrate");
        this.contsectionRate.setName("contsectionRate");
        this.contsectionCapital.setName("contsectionCapital");
        this.contsectionTax.setName("contsectionTax");
        this.contrateAdjust.setName("contrateAdjust");
        this.contcapitalAdjust.setName("contcapitalAdjust");
        this.conttaxAdjust.setName("conttaxAdjust");
        this.contisAccrue.setName("contisAccrue");
        this.contperiod.setName("contperiod");
        this.contcompany.setName("contcompany");
        this.contperiodDate.setName("contperiodDate");
        this.contloanType.setName("contloanType");
        this.conterrorMsg4Voucher.setName("conterrorMsg4Voucher");
        this.contdataSouce.setName("contdataSouce");
        this.contlendingLimit.setName("contlendingLimit");
        this.contloanKind.setName("contloanKind");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.txtcontractNum.setName("txtcontractNum");
        this.isSameIndustry.setName("isSameIndustry");
        this.isPledge.setName("isPledge");
        this.isBail.setName("isBail");
        this.txtmonth.setName("txtmonth");
        this.prmtbank.setName("prmtbank");
        this.prmtcurrency.setName("prmtcurrency");
        this.txtlendingRate.setName("txtlendingRate");
        this.txtleftCapital.setName("txtleftCapital");
        this.pkstartDate.setName("pkstartDate");
        this.pkendDate.setName("pkendDate");
        this.txtdays.setName("txtdays");
        this.txtrate.setName("txtrate");
        this.txtsectionRate.setName("txtsectionRate");
        this.txtsectionCapital.setName("txtsectionCapital");
        this.txtsectionTax.setName("txtsectionTax");
        this.txtrateAdjust.setName("txtrateAdjust");
        this.txtcapitalAdjust.setName("txtcapitalAdjust");
        this.txttaxAdjust.setName("txttaxAdjust");
        this.isAccrue.setName("isAccrue");
        this.prmtperiod.setName("prmtperiod");
        this.prmtcompany.setName("prmtcompany");
        this.pkperiodDate.setName("pkperiodDate");
        this.loanType.setName("loanType");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
        this.dataSouce.setName("dataSouce");
        this.txtlendingLimit.setName("txtlendingLimit");
        this.txtloanKind.setName("txtloanKind");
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
        // contCreateTime		
        this.contCreateTime.setBoundLabelText(resHelper.getString("contCreateTime.boundLabelText"));		
        this.contCreateTime.setBoundLabelLength(100);		
        this.contCreateTime.setBoundLabelUnderline(true);		
        this.contCreateTime.setEnabled(false);
        // contLastUpdateUser		
        this.contLastUpdateUser.setBoundLabelText(resHelper.getString("contLastUpdateUser.boundLabelText"));		
        this.contLastUpdateUser.setBoundLabelLength(100);		
        this.contLastUpdateUser.setBoundLabelUnderline(true);		
        this.contLastUpdateUser.setEnabled(false);
        // contLastUpdateTime		
        this.contLastUpdateTime.setBoundLabelText(resHelper.getString("contLastUpdateTime.boundLabelText"));		
        this.contLastUpdateTime.setBoundLabelLength(100);		
        this.contLastUpdateTime.setBoundLabelUnderline(true);		
        this.contLastUpdateTime.setEnabled(false);
        // contNumber		
        this.contNumber.setBoundLabelText(resHelper.getString("contNumber.boundLabelText"));		
        this.contNumber.setBoundLabelLength(100);		
        this.contNumber.setBoundLabelUnderline(true);
        // contBizDate		
        this.contBizDate.setBoundLabelText(resHelper.getString("contBizDate.boundLabelText"));		
        this.contBizDate.setBoundLabelLength(100);		
        this.contBizDate.setBoundLabelUnderline(true);		
        this.contBizDate.setBoundLabelAlignment(7);		
        this.contBizDate.setVisible(true);
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);
        // contcontractNum		
        this.contcontractNum.setBoundLabelText(resHelper.getString("contcontractNum.boundLabelText"));		
        this.contcontractNum.setBoundLabelLength(100);		
        this.contcontractNum.setBoundLabelUnderline(true);		
        this.contcontractNum.setVisible(true);
        // contisSameIndustry		
        this.contisSameIndustry.setBoundLabelText(resHelper.getString("contisSameIndustry.boundLabelText"));		
        this.contisSameIndustry.setBoundLabelLength(100);		
        this.contisSameIndustry.setBoundLabelUnderline(true);		
        this.contisSameIndustry.setVisible(true);
        // contisPledge		
        this.contisPledge.setBoundLabelText(resHelper.getString("contisPledge.boundLabelText"));		
        this.contisPledge.setBoundLabelLength(100);		
        this.contisPledge.setBoundLabelUnderline(true);		
        this.contisPledge.setVisible(true);
        // contisBail		
        this.contisBail.setBoundLabelText(resHelper.getString("contisBail.boundLabelText"));		
        this.contisBail.setBoundLabelLength(100);		
        this.contisBail.setBoundLabelUnderline(true);		
        this.contisBail.setVisible(true);
        // contmonth		
        this.contmonth.setBoundLabelText(resHelper.getString("contmonth.boundLabelText"));		
        this.contmonth.setBoundLabelLength(100);		
        this.contmonth.setBoundLabelUnderline(true);		
        this.contmonth.setVisible(true);
        // contbank		
        this.contbank.setBoundLabelText(resHelper.getString("contbank.boundLabelText"));		
        this.contbank.setBoundLabelLength(100);		
        this.contbank.setBoundLabelUnderline(true);		
        this.contbank.setVisible(true);
        // contcurrency		
        this.contcurrency.setBoundLabelText(resHelper.getString("contcurrency.boundLabelText"));		
        this.contcurrency.setBoundLabelLength(100);		
        this.contcurrency.setBoundLabelUnderline(true);		
        this.contcurrency.setVisible(true);
        // contlendingRate		
        this.contlendingRate.setBoundLabelText(resHelper.getString("contlendingRate.boundLabelText"));		
        this.contlendingRate.setBoundLabelLength(100);		
        this.contlendingRate.setBoundLabelUnderline(true);		
        this.contlendingRate.setVisible(true);
        // contleftCapital		
        this.contleftCapital.setBoundLabelText(resHelper.getString("contleftCapital.boundLabelText"));		
        this.contleftCapital.setBoundLabelLength(100);		
        this.contleftCapital.setBoundLabelUnderline(true);		
        this.contleftCapital.setVisible(true);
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
        // contdays		
        this.contdays.setBoundLabelText(resHelper.getString("contdays.boundLabelText"));		
        this.contdays.setBoundLabelLength(100);		
        this.contdays.setBoundLabelUnderline(true);		
        this.contdays.setVisible(true);
        // contrate		
        this.contrate.setBoundLabelText(resHelper.getString("contrate.boundLabelText"));		
        this.contrate.setBoundLabelLength(100);		
        this.contrate.setBoundLabelUnderline(true);		
        this.contrate.setVisible(true);
        // contsectionRate		
        this.contsectionRate.setBoundLabelText(resHelper.getString("contsectionRate.boundLabelText"));		
        this.contsectionRate.setBoundLabelLength(100);		
        this.contsectionRate.setBoundLabelUnderline(true);		
        this.contsectionRate.setVisible(true);
        // contsectionCapital		
        this.contsectionCapital.setBoundLabelText(resHelper.getString("contsectionCapital.boundLabelText"));		
        this.contsectionCapital.setBoundLabelLength(100);		
        this.contsectionCapital.setBoundLabelUnderline(true);		
        this.contsectionCapital.setVisible(true);
        // contsectionTax		
        this.contsectionTax.setBoundLabelText(resHelper.getString("contsectionTax.boundLabelText"));		
        this.contsectionTax.setBoundLabelLength(100);		
        this.contsectionTax.setBoundLabelUnderline(true);		
        this.contsectionTax.setVisible(true);
        // contrateAdjust		
        this.contrateAdjust.setBoundLabelText(resHelper.getString("contrateAdjust.boundLabelText"));		
        this.contrateAdjust.setBoundLabelLength(100);		
        this.contrateAdjust.setBoundLabelUnderline(true);		
        this.contrateAdjust.setVisible(true);
        // contcapitalAdjust		
        this.contcapitalAdjust.setBoundLabelText(resHelper.getString("contcapitalAdjust.boundLabelText"));		
        this.contcapitalAdjust.setBoundLabelLength(100);		
        this.contcapitalAdjust.setBoundLabelUnderline(true);		
        this.contcapitalAdjust.setVisible(true);
        // conttaxAdjust		
        this.conttaxAdjust.setBoundLabelText(resHelper.getString("conttaxAdjust.boundLabelText"));		
        this.conttaxAdjust.setBoundLabelLength(100);		
        this.conttaxAdjust.setBoundLabelUnderline(true);		
        this.conttaxAdjust.setVisible(true);
        // contisAccrue		
        this.contisAccrue.setBoundLabelText(resHelper.getString("contisAccrue.boundLabelText"));		
        this.contisAccrue.setBoundLabelLength(100);		
        this.contisAccrue.setBoundLabelUnderline(true);		
        this.contisAccrue.setVisible(true);
        // contperiod		
        this.contperiod.setBoundLabelText(resHelper.getString("contperiod.boundLabelText"));		
        this.contperiod.setBoundLabelLength(100);		
        this.contperiod.setBoundLabelUnderline(true);		
        this.contperiod.setVisible(true);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contperiodDate		
        this.contperiodDate.setBoundLabelText(resHelper.getString("contperiodDate.boundLabelText"));		
        this.contperiodDate.setBoundLabelLength(100);		
        this.contperiodDate.setBoundLabelUnderline(true);		
        this.contperiodDate.setVisible(true);
        // contloanType		
        this.contloanType.setBoundLabelText(resHelper.getString("contloanType.boundLabelText"));		
        this.contloanType.setBoundLabelLength(100);		
        this.contloanType.setBoundLabelUnderline(true);		
        this.contloanType.setVisible(true);
        // conterrorMsg4Voucher		
        this.conterrorMsg4Voucher.setBoundLabelText(resHelper.getString("conterrorMsg4Voucher.boundLabelText"));		
        this.conterrorMsg4Voucher.setBoundLabelLength(100);		
        this.conterrorMsg4Voucher.setBoundLabelUnderline(true);		
        this.conterrorMsg4Voucher.setVisible(true);
        // contdataSouce		
        this.contdataSouce.setBoundLabelText(resHelper.getString("contdataSouce.boundLabelText"));		
        this.contdataSouce.setBoundLabelLength(100);		
        this.contdataSouce.setBoundLabelUnderline(true);		
        this.contdataSouce.setVisible(true);
        // contlendingLimit		
        this.contlendingLimit.setBoundLabelText(resHelper.getString("contlendingLimit.boundLabelText"));		
        this.contlendingLimit.setBoundLabelLength(100);		
        this.contlendingLimit.setBoundLabelUnderline(true);		
        this.contlendingLimit.setVisible(true);
        // contloanKind		
        this.contloanKind.setBoundLabelText(resHelper.getString("contloanKind.boundLabelText"));		
        this.contloanKind.setBoundLabelLength(100);		
        this.contloanKind.setBoundLabelUnderline(true);		
        this.contloanKind.setVisible(true);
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
        this.txtNumber.setEnabled(false);
        // pkBizDate		
        this.pkBizDate.setVisible(true);		
        this.pkBizDate.setEnabled(true);
        // txtDescription		
        this.txtDescription.setMaxLength(80);
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);
        // txtcontractNum		
        this.txtcontractNum.setVisible(true);		
        this.txtcontractNum.setHorizontalAlignment(2);		
        this.txtcontractNum.setMaxLength(100);		
        this.txtcontractNum.setRequired(false);
        // isSameIndustry		
        this.isSameIndustry.setVisible(true);		
        this.isSameIndustry.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());		
        this.isSameIndustry.setRequired(false);
        // isPledge		
        this.isPledge.setVisible(true);		
        this.isPledge.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());		
        this.isPledge.setRequired(false);
        // isBail		
        this.isBail.setVisible(true);		
        this.isBail.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());		
        this.isBail.setRequired(false);
        // txtmonth		
        this.txtmonth.setVisible(true);		
        this.txtmonth.setHorizontalAlignment(2);		
        this.txtmonth.setMaxLength(100);		
        this.txtmonth.setRequired(false);
        // prmtbank		
        this.prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.BankQuery");		
        this.prmtbank.setVisible(true);		
        this.prmtbank.setEditable(true);		
        this.prmtbank.setDisplayFormat("$name$");		
        this.prmtbank.setEditFormat("$number$");		
        this.prmtbank.setCommitFormat("$number$");		
        this.prmtbank.setRequired(false);
        // prmtcurrency		
        this.prmtcurrency.setQueryInfo("com.kingdee.eas.basedata.assistant.app.CurrencyQuery");		
        this.prmtcurrency.setVisible(true);		
        this.prmtcurrency.setEditable(true);		
        this.prmtcurrency.setDisplayFormat("$name$");		
        this.prmtcurrency.setEditFormat("$number$");		
        this.prmtcurrency.setCommitFormat("$number$");		
        this.prmtcurrency.setRequired(false);
        // txtlendingRate		
        this.txtlendingRate.setVisible(true);		
        this.txtlendingRate.setHorizontalAlignment(2);		
        this.txtlendingRate.setDataType(1);		
        this.txtlendingRate.setSupportedEmpty(true);		
        this.txtlendingRate.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtlendingRate.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtlendingRate.setPrecision(10);		
        this.txtlendingRate.setRequired(false);
        // txtleftCapital		
        this.txtleftCapital.setVisible(true);		
        this.txtleftCapital.setHorizontalAlignment(2);		
        this.txtleftCapital.setDataType(1);		
        this.txtleftCapital.setSupportedEmpty(true);		
        this.txtleftCapital.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtleftCapital.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtleftCapital.setPrecision(2);		
        this.txtleftCapital.setRequired(false);
        // pkstartDate		
        this.pkstartDate.setVisible(true);		
        this.pkstartDate.setRequired(false);
        // pkendDate		
        this.pkendDate.setVisible(true);		
        this.pkendDate.setRequired(false);
        // txtdays		
        this.txtdays.setVisible(true);		
        this.txtdays.setHorizontalAlignment(2);		
        this.txtdays.setDataType(1);		
        this.txtdays.setSupportedEmpty(true);		
        this.txtdays.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtdays.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtdays.setPrecision(10);		
        this.txtdays.setRequired(false);
        // txtrate		
        this.txtrate.setVisible(true);		
        this.txtrate.setHorizontalAlignment(2);		
        this.txtrate.setDataType(1);		
        this.txtrate.setSupportedEmpty(true);		
        this.txtrate.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtrate.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtrate.setPrecision(10);		
        this.txtrate.setRequired(false);
        // txtsectionRate		
        this.txtsectionRate.setVisible(true);		
        this.txtsectionRate.setHorizontalAlignment(2);		
        this.txtsectionRate.setDataType(1);		
        this.txtsectionRate.setSupportedEmpty(true);		
        this.txtsectionRate.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtsectionRate.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtsectionRate.setPrecision(2);		
        this.txtsectionRate.setRequired(false);
        // txtsectionCapital		
        this.txtsectionCapital.setVisible(true);		
        this.txtsectionCapital.setHorizontalAlignment(2);		
        this.txtsectionCapital.setDataType(1);		
        this.txtsectionCapital.setSupportedEmpty(true);		
        this.txtsectionCapital.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtsectionCapital.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtsectionCapital.setPrecision(2);		
        this.txtsectionCapital.setRequired(false);
        // txtsectionTax		
        this.txtsectionTax.setVisible(true);		
        this.txtsectionTax.setHorizontalAlignment(2);		
        this.txtsectionTax.setDataType(1);		
        this.txtsectionTax.setSupportedEmpty(true);		
        this.txtsectionTax.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtsectionTax.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtsectionTax.setPrecision(2);		
        this.txtsectionTax.setRequired(false);
        // txtrateAdjust		
        this.txtrateAdjust.setVisible(true);		
        this.txtrateAdjust.setHorizontalAlignment(2);		
        this.txtrateAdjust.setDataType(1);		
        this.txtrateAdjust.setSupportedEmpty(true);		
        this.txtrateAdjust.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtrateAdjust.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtrateAdjust.setPrecision(2);		
        this.txtrateAdjust.setRequired(false);
        // txtcapitalAdjust		
        this.txtcapitalAdjust.setVisible(true);		
        this.txtcapitalAdjust.setHorizontalAlignment(2);		
        this.txtcapitalAdjust.setDataType(1);		
        this.txtcapitalAdjust.setSupportedEmpty(true);		
        this.txtcapitalAdjust.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtcapitalAdjust.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtcapitalAdjust.setPrecision(2);		
        this.txtcapitalAdjust.setRequired(false);
        // txttaxAdjust		
        this.txttaxAdjust.setVisible(true);		
        this.txttaxAdjust.setHorizontalAlignment(2);		
        this.txttaxAdjust.setDataType(1);		
        this.txttaxAdjust.setSupportedEmpty(true);		
        this.txttaxAdjust.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttaxAdjust.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttaxAdjust.setPrecision(2);		
        this.txttaxAdjust.setRequired(false);
        // isAccrue		
        this.isAccrue.setVisible(true);		
        this.isAccrue.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());		
        this.isAccrue.setRequired(false);
        // prmtperiod		
        this.prmtperiod.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7PeriodQuery");		
        this.prmtperiod.setVisible(true);		
        this.prmtperiod.setEditable(true);		
        this.prmtperiod.setDisplayFormat("$number$");		
        this.prmtperiod.setEditFormat("$number$");		
        this.prmtperiod.setCommitFormat("$number$");		
        this.prmtperiod.setRequired(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setVisible(true);		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$name$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // pkperiodDate		
        this.pkperiodDate.setVisible(true);		
        this.pkperiodDate.setRequired(false);
        // loanType		
        this.loanType.setVisible(true);		
        this.loanType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.LoanTypeEnum").toArray());		
        this.loanType.setRequired(false);
        // txterrorMsg4Voucher		
        this.txterrorMsg4Voucher.setVisible(true);		
        this.txterrorMsg4Voucher.setHorizontalAlignment(2);		
        this.txterrorMsg4Voucher.setMaxLength(255);		
        this.txterrorMsg4Voucher.setRequired(false);
        // dataSouce		
        this.dataSouce.setVisible(true);		
        this.dataSouce.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.DataSouceEnum").toArray());		
        this.dataSouce.setRequired(false);		
        this.dataSouce.setEnabled(false);
        // txtlendingLimit		
        this.txtlendingLimit.setVisible(true);		
        this.txtlendingLimit.setHorizontalAlignment(2);		
        this.txtlendingLimit.setDataType(1);		
        this.txtlendingLimit.setSupportedEmpty(true);		
        this.txtlendingLimit.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtlendingLimit.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtlendingLimit.setPrecision(10);		
        this.txtlendingLimit.setRequired(false);
        // txtloanKind		
        this.txtloanKind.setVisible(true);		
        this.txtloanKind.setHorizontalAlignment(2);		
        this.txtloanKind.setMaxLength(100);		
        this.txtloanKind.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtcontractNum,isSameIndustry,isPledge,isBail,txtmonth,prmtbank,prmtcurrency,txtlendingRate,txtleftCapital,pkstartDate,pkendDate,txtdays,txtrate,txtsectionRate,txtsectionCapital,txtsectionTax,txtrateAdjust,txtcapitalAdjust,txttaxAdjust,isAccrue,prmtperiod,prmtcompany,pkperiodDate,loanType,txterrorMsg4Voucher,dataSouce,txtlendingLimit,txtloanKind}));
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
        this.setBounds(new Rectangle(0, 0, 963, 629));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 963, 629));
        contCreator.setBounds(new Rectangle(11, 255, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(11, 255, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contCreateTime.setBounds(new Rectangle(11, 277, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(11, 277, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateUser.setBounds(new Rectangle(350, 233, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(350, 233, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateTime.setBounds(new Rectangle(350, 255, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(350, 255, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contNumber.setBounds(new Rectangle(11, 233, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(11, 233, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(350, 211, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(350, 211, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(682, 211, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(682, 211, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contAuditor.setBounds(new Rectangle(682, 233, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(682, 233, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcontractNum.setBounds(new Rectangle(11, 13, 270, 19));
        this.add(contcontractNum, new KDLayout.Constraints(11, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisSameIndustry.setBounds(new Rectangle(350, 13, 270, 19));
        this.add(contisSameIndustry, new KDLayout.Constraints(350, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisPledge.setBounds(new Rectangle(682, 13, 270, 19));
        this.add(contisPledge, new KDLayout.Constraints(682, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contisBail.setBounds(new Rectangle(11, 35, 270, 19));
        this.add(contisBail, new KDLayout.Constraints(11, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contmonth.setBounds(new Rectangle(350, 35, 270, 19));
        this.add(contmonth, new KDLayout.Constraints(350, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbank.setBounds(new Rectangle(682, 35, 270, 19));
        this.add(contbank, new KDLayout.Constraints(682, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcurrency.setBounds(new Rectangle(11, 57, 270, 19));
        this.add(contcurrency, new KDLayout.Constraints(11, 57, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contlendingRate.setBounds(new Rectangle(350, 57, 270, 19));
        this.add(contlendingRate, new KDLayout.Constraints(350, 57, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contleftCapital.setBounds(new Rectangle(11, 79, 270, 19));
        this.add(contleftCapital, new KDLayout.Constraints(11, 79, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDate.setBounds(new Rectangle(350, 79, 270, 19));
        this.add(contstartDate, new KDLayout.Constraints(350, 79, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contendDate.setBounds(new Rectangle(682, 79, 270, 19));
        this.add(contendDate, new KDLayout.Constraints(682, 79, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contdays.setBounds(new Rectangle(11, 101, 270, 19));
        this.add(contdays, new KDLayout.Constraints(11, 101, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrate.setBounds(new Rectangle(350, 101, 270, 19));
        this.add(contrate, new KDLayout.Constraints(350, 101, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsectionRate.setBounds(new Rectangle(682, 101, 270, 19));
        this.add(contsectionRate, new KDLayout.Constraints(682, 101, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contsectionCapital.setBounds(new Rectangle(11, 123, 270, 19));
        this.add(contsectionCapital, new KDLayout.Constraints(11, 123, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsectionTax.setBounds(new Rectangle(350, 123, 270, 19));
        this.add(contsectionTax, new KDLayout.Constraints(350, 123, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrateAdjust.setBounds(new Rectangle(682, 123, 270, 19));
        this.add(contrateAdjust, new KDLayout.Constraints(682, 123, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcapitalAdjust.setBounds(new Rectangle(11, 145, 270, 19));
        this.add(contcapitalAdjust, new KDLayout.Constraints(11, 145, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttaxAdjust.setBounds(new Rectangle(350, 145, 270, 19));
        this.add(conttaxAdjust, new KDLayout.Constraints(350, 145, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisAccrue.setBounds(new Rectangle(682, 145, 270, 19));
        this.add(contisAccrue, new KDLayout.Constraints(682, 145, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contperiod.setBounds(new Rectangle(350, 167, 270, 19));
        this.add(contperiod, new KDLayout.Constraints(350, 167, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcompany.setBounds(new Rectangle(11, 167, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(11, 167, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contperiodDate.setBounds(new Rectangle(682, 167, 270, 19));
        this.add(contperiodDate, new KDLayout.Constraints(682, 167, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contloanType.setBounds(new Rectangle(11, 189, 270, 19));
        this.add(contloanType, new KDLayout.Constraints(11, 189, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conterrorMsg4Voucher.setBounds(new Rectangle(350, 189, 270, 19));
        this.add(conterrorMsg4Voucher, new KDLayout.Constraints(350, 189, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdataSouce.setBounds(new Rectangle(682, 189, 270, 19));
        this.add(contdataSouce, new KDLayout.Constraints(682, 189, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contlendingLimit.setBounds(new Rectangle(682, 57, 270, 19));
        this.add(contlendingLimit, new KDLayout.Constraints(682, 57, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contloanKind.setBounds(new Rectangle(11, 211, 270, 19));
        this.add(contloanKind, new KDLayout.Constraints(11, 211, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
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
        //contcontractNum
        contcontractNum.setBoundEditor(txtcontractNum);
        //contisSameIndustry
        contisSameIndustry.setBoundEditor(isSameIndustry);
        //contisPledge
        contisPledge.setBoundEditor(isPledge);
        //contisBail
        contisBail.setBoundEditor(isBail);
        //contmonth
        contmonth.setBoundEditor(txtmonth);
        //contbank
        contbank.setBoundEditor(prmtbank);
        //contcurrency
        contcurrency.setBoundEditor(prmtcurrency);
        //contlendingRate
        contlendingRate.setBoundEditor(txtlendingRate);
        //contleftCapital
        contleftCapital.setBoundEditor(txtleftCapital);
        //contstartDate
        contstartDate.setBoundEditor(pkstartDate);
        //contendDate
        contendDate.setBoundEditor(pkendDate);
        //contdays
        contdays.setBoundEditor(txtdays);
        //contrate
        contrate.setBoundEditor(txtrate);
        //contsectionRate
        contsectionRate.setBoundEditor(txtsectionRate);
        //contsectionCapital
        contsectionCapital.setBoundEditor(txtsectionCapital);
        //contsectionTax
        contsectionTax.setBoundEditor(txtsectionTax);
        //contrateAdjust
        contrateAdjust.setBoundEditor(txtrateAdjust);
        //contcapitalAdjust
        contcapitalAdjust.setBoundEditor(txtcapitalAdjust);
        //conttaxAdjust
        conttaxAdjust.setBoundEditor(txttaxAdjust);
        //contisAccrue
        contisAccrue.setBoundEditor(isAccrue);
        //contperiod
        contperiod.setBoundEditor(prmtperiod);
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contperiodDate
        contperiodDate.setBoundEditor(pkperiodDate);
        //contloanType
        contloanType.setBoundEditor(loanType);
        //conterrorMsg4Voucher
        conterrorMsg4Voucher.setBoundEditor(txterrorMsg4Voucher);
        //contdataSouce
        contdataSouce.setBoundEditor(dataSouce);
        //contlendingLimit
        contlendingLimit.setBoundEditor(txtlendingLimit);
        //contloanKind
        contloanKind.setBoundEditor(txtloanKind);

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
		dataBinder.registerBinding("contractNum", String.class, this.txtcontractNum, "text");
		dataBinder.registerBinding("isSameIndustry", com.kingdee.eas.custom.gl.cf.YesOrNoEnum.class, this.isSameIndustry, "selectedItem");
		dataBinder.registerBinding("isPledge", com.kingdee.eas.custom.gl.cf.YesOrNoEnum.class, this.isPledge, "selectedItem");
		dataBinder.registerBinding("isBail", com.kingdee.eas.custom.gl.cf.YesOrNoEnum.class, this.isBail, "selectedItem");
		dataBinder.registerBinding("month", String.class, this.txtmonth, "text");
		dataBinder.registerBinding("bank", com.kingdee.eas.basedata.assistant.BankInfo.class, this.prmtbank, "data");
		dataBinder.registerBinding("currency", com.kingdee.eas.basedata.assistant.CurrencyInfo.class, this.prmtcurrency, "data");
		dataBinder.registerBinding("lendingRate", java.math.BigDecimal.class, this.txtlendingRate, "value");
		dataBinder.registerBinding("leftCapital", java.math.BigDecimal.class, this.txtleftCapital, "value");
		dataBinder.registerBinding("startDate", java.util.Date.class, this.pkstartDate, "value");
		dataBinder.registerBinding("endDate", java.util.Date.class, this.pkendDate, "value");
		dataBinder.registerBinding("days", java.math.BigDecimal.class, this.txtdays, "value");
		dataBinder.registerBinding("rate", java.math.BigDecimal.class, this.txtrate, "value");
		dataBinder.registerBinding("sectionRate", java.math.BigDecimal.class, this.txtsectionRate, "value");
		dataBinder.registerBinding("sectionCapital", java.math.BigDecimal.class, this.txtsectionCapital, "value");
		dataBinder.registerBinding("sectionTax", java.math.BigDecimal.class, this.txtsectionTax, "value");
		dataBinder.registerBinding("rateAdjust", java.math.BigDecimal.class, this.txtrateAdjust, "value");
		dataBinder.registerBinding("capitalAdjust", java.math.BigDecimal.class, this.txtcapitalAdjust, "value");
		dataBinder.registerBinding("taxAdjust", java.math.BigDecimal.class, this.txttaxAdjust, "value");
		dataBinder.registerBinding("isAccrue", com.kingdee.eas.custom.gl.cf.YesOrNoEnum.class, this.isAccrue, "selectedItem");
		dataBinder.registerBinding("period", com.kingdee.eas.basedata.assistant.PeriodInfo.class, this.prmtperiod, "data");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("periodDate", java.util.Date.class, this.pkperiodDate, "value");
		dataBinder.registerBinding("loanType", com.kingdee.eas.custom.gl.cf.LoanTypeEnum.class, this.loanType, "selectedItem");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");
		dataBinder.registerBinding("dataSouce", com.kingdee.eas.custom.gl.cf.DataSouceEnum.class, this.dataSouce, "selectedItem");
		dataBinder.registerBinding("lendingLimit", java.math.BigDecimal.class, this.txtlendingLimit, "value");
		dataBinder.registerBinding("loanKind", String.class, this.txtloanKind, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.gl.cf.app.AccruedInterestEditUIHandler";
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
        this.txtcontractNum.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.gl.cf.AccruedInterestInfo)ov;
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
		getValidateHelper().registerBindProperty("contractNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isSameIndustry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isPledge", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isBail", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("month", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currency", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lendingRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("leftCapital", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("days", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sectionRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sectionCapital", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sectionTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rateAdjust", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("capitalAdjust", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("taxAdjust", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isAccrue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("periodDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("loanType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("errorMsg4Voucher", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("dataSouce", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lendingLimit", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("loanKind", ValidateHelper.ON_SAVE);    		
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
        sic.add(new SelectorItemInfo("contractNum"));
        sic.add(new SelectorItemInfo("isSameIndustry"));
        sic.add(new SelectorItemInfo("isPledge"));
        sic.add(new SelectorItemInfo("isBail"));
        sic.add(new SelectorItemInfo("month"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bank.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bank.id"));
        	sic.add(new SelectorItemInfo("bank.number"));
        	sic.add(new SelectorItemInfo("bank.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("currency.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("currency.id"));
        	sic.add(new SelectorItemInfo("currency.number"));
        	sic.add(new SelectorItemInfo("currency.name"));
		}
        sic.add(new SelectorItemInfo("lendingRate"));
        sic.add(new SelectorItemInfo("leftCapital"));
        sic.add(new SelectorItemInfo("startDate"));
        sic.add(new SelectorItemInfo("endDate"));
        sic.add(new SelectorItemInfo("days"));
        sic.add(new SelectorItemInfo("rate"));
        sic.add(new SelectorItemInfo("sectionRate"));
        sic.add(new SelectorItemInfo("sectionCapital"));
        sic.add(new SelectorItemInfo("sectionTax"));
        sic.add(new SelectorItemInfo("rateAdjust"));
        sic.add(new SelectorItemInfo("capitalAdjust"));
        sic.add(new SelectorItemInfo("taxAdjust"));
        sic.add(new SelectorItemInfo("isAccrue"));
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
			sic.add(new SelectorItemInfo("company.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("company.id"));
        	sic.add(new SelectorItemInfo("company.number"));
        	sic.add(new SelectorItemInfo("company.name"));
		}
        sic.add(new SelectorItemInfo("periodDate"));
        sic.add(new SelectorItemInfo("loanType"));
        sic.add(new SelectorItemInfo("errorMsg4Voucher"));
        sic.add(new SelectorItemInfo("dataSouce"));
        sic.add(new SelectorItemInfo("lendingLimit"));
        sic.add(new SelectorItemInfo("loanKind"));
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
        return new MetaDataPK("com.kingdee.eas.custom.gl.cf.client", "AccruedInterestEditUI");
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
        return com.kingdee.eas.custom.gl.cf.client.AccruedInterestEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.AccruedInterestFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.AccruedInterestInfo objectValue = new com.kingdee.eas.custom.gl.cf.AccruedInterestInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/gl/cf/AccruedInterest";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.gl.cf.app.AccruedInterestQuery");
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
		vo.put("isSameIndustry","0");
vo.put("isPledge","0");
vo.put("isBail","0");
vo.put("isAccrue","0");
vo.put("loanType","0");
vo.put("dataSouce","0");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}