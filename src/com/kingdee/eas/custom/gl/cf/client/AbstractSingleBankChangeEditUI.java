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
public abstract class AbstractSingleBankChangeEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractSingleBankChangeEditUI.class);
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
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contamount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrency;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contloanType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contloanKind;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contaccount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contaccountNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contisAccrue;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contloanAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiod;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiodDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contloanNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdataSouce;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contisSameIndustryOld;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contisPledgeOld;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contisBailOld;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contloanTypeOld;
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
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbank;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtamount;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcurrency;
    protected com.kingdee.bos.ctrl.swing.KDComboBox loanType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtloanKind;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtaccount;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtaccountNum;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isAccrue;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtloanAmount;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtperiod;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkperiodDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtloanNum;
    protected com.kingdee.bos.ctrl.swing.KDComboBox dataSouce;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isSameIndustryOld;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isPledgeOld;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isBailOld;
    protected com.kingdee.bos.ctrl.swing.KDComboBox loanTypeOld;
    protected com.kingdee.eas.custom.gl.cf.SingleBankChangeInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractSingleBankChangeEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractSingleBankChangeEditUI.class.getName());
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
        this.contbank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contamount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcurrency = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contloanType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contloanKind = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contaccount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contaccountNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contisAccrue = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contloanAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiod = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiodDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contloanNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdataSouce = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contisSameIndustryOld = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contisPledgeOld = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contisBailOld = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contloanTypeOld = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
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
        this.prmtbank = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtamount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtcurrency = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.loanType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtloanKind = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtaccount = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtaccountNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.isAccrue = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtloanAmount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtperiod = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkperiodDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtloanNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.dataSouce = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.isSameIndustryOld = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.isPledgeOld = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.isBailOld = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.loanTypeOld = new com.kingdee.bos.ctrl.swing.KDComboBox();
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
        this.contbank.setName("contbank");
        this.contamount.setName("contamount");
        this.contcurrency.setName("contcurrency");
        this.contloanType.setName("contloanType");
        this.contloanKind.setName("contloanKind");
        this.contaccount.setName("contaccount");
        this.contaccountNum.setName("contaccountNum");
        this.contisAccrue.setName("contisAccrue");
        this.contloanAmount.setName("contloanAmount");
        this.contcompany.setName("contcompany");
        this.contperiod.setName("contperiod");
        this.contperiodDate.setName("contperiodDate");
        this.conterrorMsg4Voucher.setName("conterrorMsg4Voucher");
        this.contloanNum.setName("contloanNum");
        this.contdataSouce.setName("contdataSouce");
        this.contisSameIndustryOld.setName("contisSameIndustryOld");
        this.contisPledgeOld.setName("contisPledgeOld");
        this.contisBailOld.setName("contisBailOld");
        this.contloanTypeOld.setName("contloanTypeOld");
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
        this.prmtbank.setName("prmtbank");
        this.txtamount.setName("txtamount");
        this.prmtcurrency.setName("prmtcurrency");
        this.loanType.setName("loanType");
        this.txtloanKind.setName("txtloanKind");
        this.prmtaccount.setName("prmtaccount");
        this.txtaccountNum.setName("txtaccountNum");
        this.isAccrue.setName("isAccrue");
        this.txtloanAmount.setName("txtloanAmount");
        this.prmtcompany.setName("prmtcompany");
        this.prmtperiod.setName("prmtperiod");
        this.pkperiodDate.setName("pkperiodDate");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
        this.txtloanNum.setName("txtloanNum");
        this.dataSouce.setName("dataSouce");
        this.isSameIndustryOld.setName("isSameIndustryOld");
        this.isPledgeOld.setName("isPledgeOld");
        this.isBailOld.setName("isBailOld");
        this.loanTypeOld.setName("loanTypeOld");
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
        // contbank		
        this.contbank.setBoundLabelText(resHelper.getString("contbank.boundLabelText"));		
        this.contbank.setBoundLabelLength(100);		
        this.contbank.setBoundLabelUnderline(true);		
        this.contbank.setVisible(true);
        // contamount		
        this.contamount.setBoundLabelText(resHelper.getString("contamount.boundLabelText"));		
        this.contamount.setBoundLabelLength(100);		
        this.contamount.setBoundLabelUnderline(true);		
        this.contamount.setVisible(true);
        // contcurrency		
        this.contcurrency.setBoundLabelText(resHelper.getString("contcurrency.boundLabelText"));		
        this.contcurrency.setBoundLabelLength(100);		
        this.contcurrency.setBoundLabelUnderline(true);		
        this.contcurrency.setVisible(true);
        // contloanType		
        this.contloanType.setBoundLabelText(resHelper.getString("contloanType.boundLabelText"));		
        this.contloanType.setBoundLabelLength(100);		
        this.contloanType.setBoundLabelUnderline(true);		
        this.contloanType.setVisible(true);
        // contloanKind		
        this.contloanKind.setBoundLabelText(resHelper.getString("contloanKind.boundLabelText"));		
        this.contloanKind.setBoundLabelLength(100);		
        this.contloanKind.setBoundLabelUnderline(true);		
        this.contloanKind.setVisible(true);
        // contaccount		
        this.contaccount.setBoundLabelText(resHelper.getString("contaccount.boundLabelText"));		
        this.contaccount.setBoundLabelLength(100);		
        this.contaccount.setBoundLabelUnderline(true);		
        this.contaccount.setVisible(true);
        // contaccountNum		
        this.contaccountNum.setBoundLabelText(resHelper.getString("contaccountNum.boundLabelText"));		
        this.contaccountNum.setBoundLabelLength(100);		
        this.contaccountNum.setBoundLabelUnderline(true);		
        this.contaccountNum.setVisible(true);
        // contisAccrue		
        this.contisAccrue.setBoundLabelText(resHelper.getString("contisAccrue.boundLabelText"));		
        this.contisAccrue.setBoundLabelLength(100);		
        this.contisAccrue.setBoundLabelUnderline(true);		
        this.contisAccrue.setVisible(true);
        // contloanAmount		
        this.contloanAmount.setBoundLabelText(resHelper.getString("contloanAmount.boundLabelText"));		
        this.contloanAmount.setBoundLabelLength(100);		
        this.contloanAmount.setBoundLabelUnderline(true);		
        this.contloanAmount.setVisible(true);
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
        // contperiodDate		
        this.contperiodDate.setBoundLabelText(resHelper.getString("contperiodDate.boundLabelText"));		
        this.contperiodDate.setBoundLabelLength(100);		
        this.contperiodDate.setBoundLabelUnderline(true);		
        this.contperiodDate.setVisible(true);
        // conterrorMsg4Voucher		
        this.conterrorMsg4Voucher.setBoundLabelText(resHelper.getString("conterrorMsg4Voucher.boundLabelText"));		
        this.conterrorMsg4Voucher.setBoundLabelLength(100);		
        this.conterrorMsg4Voucher.setBoundLabelUnderline(true);		
        this.conterrorMsg4Voucher.setVisible(true);
        // contloanNum		
        this.contloanNum.setBoundLabelText(resHelper.getString("contloanNum.boundLabelText"));		
        this.contloanNum.setBoundLabelLength(100);		
        this.contloanNum.setBoundLabelUnderline(true);		
        this.contloanNum.setVisible(true);
        // contdataSouce		
        this.contdataSouce.setBoundLabelText(resHelper.getString("contdataSouce.boundLabelText"));		
        this.contdataSouce.setBoundLabelLength(100);		
        this.contdataSouce.setBoundLabelUnderline(true);		
        this.contdataSouce.setVisible(true);
        // contisSameIndustryOld		
        this.contisSameIndustryOld.setBoundLabelText(resHelper.getString("contisSameIndustryOld.boundLabelText"));		
        this.contisSameIndustryOld.setBoundLabelLength(100);		
        this.contisSameIndustryOld.setBoundLabelUnderline(true);		
        this.contisSameIndustryOld.setVisible(true);
        // contisPledgeOld		
        this.contisPledgeOld.setBoundLabelText(resHelper.getString("contisPledgeOld.boundLabelText"));		
        this.contisPledgeOld.setBoundLabelLength(100);		
        this.contisPledgeOld.setBoundLabelUnderline(true);		
        this.contisPledgeOld.setVisible(true);
        // contisBailOld		
        this.contisBailOld.setBoundLabelText(resHelper.getString("contisBailOld.boundLabelText"));		
        this.contisBailOld.setBoundLabelLength(100);		
        this.contisBailOld.setBoundLabelUnderline(true);		
        this.contisBailOld.setVisible(true);
        // contloanTypeOld		
        this.contloanTypeOld.setBoundLabelText(resHelper.getString("contloanTypeOld.boundLabelText"));		
        this.contloanTypeOld.setBoundLabelLength(100);		
        this.contloanTypeOld.setBoundLabelUnderline(true);		
        this.contloanTypeOld.setVisible(true);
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
        // prmtbank		
        this.prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.BankQuery");		
        this.prmtbank.setVisible(true);		
        this.prmtbank.setEditable(true);		
        this.prmtbank.setDisplayFormat("$name$");		
        this.prmtbank.setEditFormat("$number$");		
        this.prmtbank.setCommitFormat("$number$");		
        this.prmtbank.setRequired(false);
        // txtamount		
        this.txtamount.setVisible(true);		
        this.txtamount.setHorizontalAlignment(2);		
        this.txtamount.setDataType(1);		
        this.txtamount.setSupportedEmpty(true);		
        this.txtamount.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtamount.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtamount.setPrecision(2);		
        this.txtamount.setRequired(false);
        // prmtcurrency		
        this.prmtcurrency.setQueryInfo("com.kingdee.eas.basedata.assistant.app.CurrencyQuery");		
        this.prmtcurrency.setVisible(true);		
        this.prmtcurrency.setEditable(true);		
        this.prmtcurrency.setDisplayFormat("$name$");		
        this.prmtcurrency.setEditFormat("$number$");		
        this.prmtcurrency.setCommitFormat("$number$");		
        this.prmtcurrency.setRequired(false);
        // loanType		
        this.loanType.setVisible(true);		
        this.loanType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.LoanTypeEnum").toArray());		
        this.loanType.setRequired(false);
        // txtloanKind		
        this.txtloanKind.setVisible(true);		
        this.txtloanKind.setHorizontalAlignment(2);		
        this.txtloanKind.setMaxLength(100);		
        this.txtloanKind.setRequired(false);
        // prmtaccount		
        this.prmtaccount.setQueryInfo("com.kingdee.eas.basedata.assistant.app.AccountBankQuery");		
        this.prmtaccount.setVisible(true);		
        this.prmtaccount.setEditable(true);		
        this.prmtaccount.setDisplayFormat("$name$");		
        this.prmtaccount.setEditFormat("$number$");		
        this.prmtaccount.setCommitFormat("$number$");		
        this.prmtaccount.setRequired(false);
        // txtaccountNum		
        this.txtaccountNum.setVisible(true);		
        this.txtaccountNum.setHorizontalAlignment(2);		
        this.txtaccountNum.setMaxLength(100);		
        this.txtaccountNum.setRequired(false);
        // isAccrue		
        this.isAccrue.setVisible(true);		
        this.isAccrue.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());		
        this.isAccrue.setRequired(false);
        // txtloanAmount		
        this.txtloanAmount.setVisible(true);		
        this.txtloanAmount.setHorizontalAlignment(2);		
        this.txtloanAmount.setDataType(1);		
        this.txtloanAmount.setSupportedEmpty(true);		
        this.txtloanAmount.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtloanAmount.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtloanAmount.setPrecision(2);		
        this.txtloanAmount.setRequired(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setVisible(true);		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$name$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // prmtperiod		
        this.prmtperiod.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7PeriodQuery");		
        this.prmtperiod.setVisible(true);		
        this.prmtperiod.setEditable(true);		
        this.prmtperiod.setDisplayFormat("$number$");		
        this.prmtperiod.setEditFormat("$number$");		
        this.prmtperiod.setCommitFormat("$number$");		
        this.prmtperiod.setRequired(false);
        // pkperiodDate		
        this.pkperiodDate.setVisible(true);		
        this.pkperiodDate.setRequired(false);
        // txterrorMsg4Voucher		
        this.txterrorMsg4Voucher.setVisible(true);		
        this.txterrorMsg4Voucher.setHorizontalAlignment(2);		
        this.txterrorMsg4Voucher.setMaxLength(255);		
        this.txterrorMsg4Voucher.setRequired(false);
        // txtloanNum		
        this.txtloanNum.setVisible(true);		
        this.txtloanNum.setHorizontalAlignment(2);		
        this.txtloanNum.setMaxLength(100);		
        this.txtloanNum.setRequired(false);
        // dataSouce		
        this.dataSouce.setVisible(true);		
        this.dataSouce.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.DataSouceEnum").toArray());		
        this.dataSouce.setRequired(false);		
        this.dataSouce.setEnabled(false);
        // isSameIndustryOld		
        this.isSameIndustryOld.setVisible(true);		
        this.isSameIndustryOld.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());		
        this.isSameIndustryOld.setRequired(false);
        // isPledgeOld		
        this.isPledgeOld.setVisible(true);		
        this.isPledgeOld.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());		
        this.isPledgeOld.setRequired(false);
        // isBailOld		
        this.isBailOld.setVisible(true);		
        this.isBailOld.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());		
        this.isBailOld.setRequired(false);
        // loanTypeOld		
        this.loanTypeOld.setVisible(true);		
        this.loanTypeOld.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.LoanTypeEnum").toArray());		
        this.loanTypeOld.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtcontractNum,isSameIndustry,isPledge,isBail,prmtbank,txtamount,prmtcurrency,loanType,txtloanKind,prmtaccount,txtaccountNum,isAccrue,txtloanAmount,prmtcompany,prmtperiod,pkperiodDate,txterrorMsg4Voucher,txtloanNum,dataSouce,isSameIndustryOld,isPledgeOld,isBailOld,loanTypeOld}));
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
        this.setBounds(new Rectangle(0, 0, 946, 629));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 946, 629));
        contCreator.setBounds(new Rectangle(9, 210, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(9, 210, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contCreateTime.setBounds(new Rectangle(9, 232, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(9, 232, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateUser.setBounds(new Rectangle(335, 210, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(335, 210, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateTime.setBounds(new Rectangle(335, 232, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(335, 232, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contNumber.setBounds(new Rectangle(9, 188, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(9, 188, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(335, 188, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(335, 188, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(668, 188, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(668, 188, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contAuditor.setBounds(new Rectangle(668, 210, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(668, 210, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcontractNum.setBounds(new Rectangle(9, 12, 270, 19));
        this.add(contcontractNum, new KDLayout.Constraints(9, 12, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisSameIndustry.setBounds(new Rectangle(335, 12, 270, 19));
        this.add(contisSameIndustry, new KDLayout.Constraints(335, 12, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisPledge.setBounds(new Rectangle(668, 12, 270, 19));
        this.add(contisPledge, new KDLayout.Constraints(668, 12, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contisBail.setBounds(new Rectangle(9, 34, 270, 19));
        this.add(contisBail, new KDLayout.Constraints(9, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbank.setBounds(new Rectangle(335, 34, 270, 19));
        this.add(contbank, new KDLayout.Constraints(335, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contamount.setBounds(new Rectangle(668, 34, 270, 19));
        this.add(contamount, new KDLayout.Constraints(668, 34, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcurrency.setBounds(new Rectangle(10, 56, 270, 19));
        this.add(contcurrency, new KDLayout.Constraints(10, 56, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contloanType.setBounds(new Rectangle(335, 56, 270, 19));
        this.add(contloanType, new KDLayout.Constraints(335, 56, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contloanKind.setBounds(new Rectangle(668, 56, 270, 19));
        this.add(contloanKind, new KDLayout.Constraints(668, 56, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contaccount.setBounds(new Rectangle(9, 78, 270, 19));
        this.add(contaccount, new KDLayout.Constraints(9, 78, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contaccountNum.setBounds(new Rectangle(335, 78, 270, 19));
        this.add(contaccountNum, new KDLayout.Constraints(335, 78, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisAccrue.setBounds(new Rectangle(668, 78, 270, 19));
        this.add(contisAccrue, new KDLayout.Constraints(668, 78, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contloanAmount.setBounds(new Rectangle(9, 100, 270, 19));
        this.add(contloanAmount, new KDLayout.Constraints(9, 100, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcompany.setBounds(new Rectangle(335, 100, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(335, 100, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contperiod.setBounds(new Rectangle(668, 100, 270, 19));
        this.add(contperiod, new KDLayout.Constraints(668, 100, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contperiodDate.setBounds(new Rectangle(9, 122, 270, 19));
        this.add(contperiodDate, new KDLayout.Constraints(9, 122, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conterrorMsg4Voucher.setBounds(new Rectangle(668, 122, 270, 19));
        this.add(conterrorMsg4Voucher, new KDLayout.Constraints(668, 122, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contloanNum.setBounds(new Rectangle(335, 122, 270, 19));
        this.add(contloanNum, new KDLayout.Constraints(335, 122, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdataSouce.setBounds(new Rectangle(9, 144, 270, 19));
        this.add(contdataSouce, new KDLayout.Constraints(9, 144, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisSameIndustryOld.setBounds(new Rectangle(335, 144, 270, 19));
        this.add(contisSameIndustryOld, new KDLayout.Constraints(335, 144, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisPledgeOld.setBounds(new Rectangle(668, 144, 270, 19));
        this.add(contisPledgeOld, new KDLayout.Constraints(668, 144, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contisBailOld.setBounds(new Rectangle(9, 166, 270, 19));
        this.add(contisBailOld, new KDLayout.Constraints(9, 166, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contloanTypeOld.setBounds(new Rectangle(335, 166, 270, 19));
        this.add(contloanTypeOld, new KDLayout.Constraints(335, 166, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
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
        //contbank
        contbank.setBoundEditor(prmtbank);
        //contamount
        contamount.setBoundEditor(txtamount);
        //contcurrency
        contcurrency.setBoundEditor(prmtcurrency);
        //contloanType
        contloanType.setBoundEditor(loanType);
        //contloanKind
        contloanKind.setBoundEditor(txtloanKind);
        //contaccount
        contaccount.setBoundEditor(prmtaccount);
        //contaccountNum
        contaccountNum.setBoundEditor(txtaccountNum);
        //contisAccrue
        contisAccrue.setBoundEditor(isAccrue);
        //contloanAmount
        contloanAmount.setBoundEditor(txtloanAmount);
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contperiod
        contperiod.setBoundEditor(prmtperiod);
        //contperiodDate
        contperiodDate.setBoundEditor(pkperiodDate);
        //conterrorMsg4Voucher
        conterrorMsg4Voucher.setBoundEditor(txterrorMsg4Voucher);
        //contloanNum
        contloanNum.setBoundEditor(txtloanNum);
        //contdataSouce
        contdataSouce.setBoundEditor(dataSouce);
        //contisSameIndustryOld
        contisSameIndustryOld.setBoundEditor(isSameIndustryOld);
        //contisPledgeOld
        contisPledgeOld.setBoundEditor(isPledgeOld);
        //contisBailOld
        contisBailOld.setBoundEditor(isBailOld);
        //contloanTypeOld
        contloanTypeOld.setBoundEditor(loanTypeOld);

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
		dataBinder.registerBinding("bank", com.kingdee.eas.basedata.assistant.BankInfo.class, this.prmtbank, "data");
		dataBinder.registerBinding("amount", java.math.BigDecimal.class, this.txtamount, "value");
		dataBinder.registerBinding("currency", com.kingdee.eas.basedata.assistant.CurrencyInfo.class, this.prmtcurrency, "data");
		dataBinder.registerBinding("loanType", com.kingdee.eas.custom.gl.cf.LoanTypeEnum.class, this.loanType, "selectedItem");
		dataBinder.registerBinding("loanKind", String.class, this.txtloanKind, "text");
		dataBinder.registerBinding("account", com.kingdee.eas.basedata.assistant.AccountBankInfo.class, this.prmtaccount, "data");
		dataBinder.registerBinding("accountNum", String.class, this.txtaccountNum, "text");
		dataBinder.registerBinding("isAccrue", com.kingdee.eas.custom.gl.cf.YesOrNoEnum.class, this.isAccrue, "selectedItem");
		dataBinder.registerBinding("loanAmount", java.math.BigDecimal.class, this.txtloanAmount, "value");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("period", com.kingdee.eas.basedata.assistant.PeriodInfo.class, this.prmtperiod, "data");
		dataBinder.registerBinding("periodDate", java.util.Date.class, this.pkperiodDate, "value");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");
		dataBinder.registerBinding("loanNum", String.class, this.txtloanNum, "text");
		dataBinder.registerBinding("dataSouce", com.kingdee.eas.custom.gl.cf.DataSouceEnum.class, this.dataSouce, "selectedItem");
		dataBinder.registerBinding("isSameIndustryOld", com.kingdee.eas.custom.gl.cf.YesOrNoEnum.class, this.isSameIndustryOld, "selectedItem");
		dataBinder.registerBinding("isPledgeOld", com.kingdee.eas.custom.gl.cf.YesOrNoEnum.class, this.isPledgeOld, "selectedItem");
		dataBinder.registerBinding("isBailOld", com.kingdee.eas.custom.gl.cf.YesOrNoEnum.class, this.isBailOld, "selectedItem");
		dataBinder.registerBinding("loanTypeOld", com.kingdee.eas.custom.gl.cf.LoanTypeEnum.class, this.loanTypeOld, "selectedItem");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.gl.cf.app.SingleBankChangeEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.gl.cf.SingleBankChangeInfo)ov;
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
		getValidateHelper().registerBindProperty("bank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("amount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currency", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("loanType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("loanKind", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("account", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("accountNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isAccrue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("loanAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("periodDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("errorMsg4Voucher", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("loanNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("dataSouce", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isSameIndustryOld", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isPledgeOld", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isBailOld", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("loanTypeOld", ValidateHelper.ON_SAVE);    		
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bank.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bank.id"));
        	sic.add(new SelectorItemInfo("bank.number"));
        	sic.add(new SelectorItemInfo("bank.name"));
		}
        sic.add(new SelectorItemInfo("amount"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("currency.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("currency.id"));
        	sic.add(new SelectorItemInfo("currency.number"));
        	sic.add(new SelectorItemInfo("currency.name"));
		}
        sic.add(new SelectorItemInfo("loanType"));
        sic.add(new SelectorItemInfo("loanKind"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("account.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("account.id"));
        	sic.add(new SelectorItemInfo("account.number"));
        	sic.add(new SelectorItemInfo("account.name"));
		}
        sic.add(new SelectorItemInfo("accountNum"));
        sic.add(new SelectorItemInfo("isAccrue"));
        sic.add(new SelectorItemInfo("loanAmount"));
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
        sic.add(new SelectorItemInfo("periodDate"));
        sic.add(new SelectorItemInfo("errorMsg4Voucher"));
        sic.add(new SelectorItemInfo("loanNum"));
        sic.add(new SelectorItemInfo("dataSouce"));
        sic.add(new SelectorItemInfo("isSameIndustryOld"));
        sic.add(new SelectorItemInfo("isPledgeOld"));
        sic.add(new SelectorItemInfo("isBailOld"));
        sic.add(new SelectorItemInfo("loanTypeOld"));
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
        return new MetaDataPK("com.kingdee.eas.custom.gl.cf.client", "SingleBankChangeEditUI");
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
        return com.kingdee.eas.custom.gl.cf.client.SingleBankChangeEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.SingleBankChangeFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.SingleBankChangeInfo objectValue = new com.kingdee.eas.custom.gl.cf.SingleBankChangeInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/gl/cf/SingleBankChange";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.gl.cf.app.SingleBankChangeQuery");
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
vo.put("loanType","0");
vo.put("isAccrue","0");
vo.put("dataSouce","0");
vo.put("isSameIndustryOld","-1");
vo.put("isPledgeOld","-1");
vo.put("isBailOld","-1");
vo.put("loanTypeOld","-1");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}