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
public abstract class AbstractAdjustInterestMatterEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractAdjustInterestMatterEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompanyName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttakeEffectDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttakeEffectPeriod;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbusinessType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcustomer;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnextAdjBreathDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjBreathWay;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continternalRate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpreVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contoffVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrentTotalDifferences;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contintTotalDifferences;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttaxTotalDifferences;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNo;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsourceSys;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisRollBack;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreceDate;
    protected com.kingdee.bos.ctrl.swing.KDTabbedPane kDTabbedPane1;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkischange;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractPackage;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterestRate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contadjustInterestTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contflowBatch;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contflowUnid;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompanyName;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pktakeEffectDate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmttakeEffectPeriod;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcontractNum;
    protected com.kingdee.bos.ctrl.swing.KDComboBox businessType;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcustomer;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pknextAdjBreathDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjBreathWay;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinternalRate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtpreVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtoffVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrentTotalDifferences;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtintTotalDifferences;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttaxTotalDifferences;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontractNo;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsourceSys;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizType;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkreceDate;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel1;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel2;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtFundEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtFundEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcontractPackage;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinterestRate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtadjustInterestTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtflowBatch;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtflowUnid;
    protected com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractAdjustInterestMatterEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractAdjustInterestMatterEditUI.class.getName());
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
        this.contcompanyName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttakeEffectDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttakeEffectPeriod = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbusinessType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcustomer = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnextAdjBreathDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjBreathWay = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continternalRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpreVoucherNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contoffVoucherNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrentTotalDifferences = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contintTotalDifferences = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttaxTotalDifferences = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNo = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsourceSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisRollBack = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contbizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contreceDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDTabbedPane1 = new com.kingdee.bos.ctrl.swing.KDTabbedPane();
        this.chkischange = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contcontractPackage = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continterestRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contadjustInterestTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contflowBatch = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contflowUnid = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcompanyName = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pktakeEffectDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmttakeEffectPeriod = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtcontractNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.businessType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.pkstartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtcustomer = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pknextAdjBreathDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtadjBreathWay = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtinternalRate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtpreVoucherNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtoffVoucherNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtrentTotalDifferences = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtintTotalDifferences = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttaxTotalDifferences = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtcontractNo = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtsourceSys = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtbizType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkreceDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.kDPanel1 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kDPanel2 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtFundEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.txtcontractPackage = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtinterestRate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtadjustInterestTime = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtflowBatch = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtflowUnid = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.contcompanyName.setName("contcompanyName");
        this.conttakeEffectDate.setName("conttakeEffectDate");
        this.conttakeEffectPeriod.setName("conttakeEffectPeriod");
        this.contcontractNum.setName("contcontractNum");
        this.contbusinessType.setName("contbusinessType");
        this.contstartDate.setName("contstartDate");
        this.contcustomer.setName("contcustomer");
        this.contnextAdjBreathDate.setName("contnextAdjBreathDate");
        this.contadjBreathWay.setName("contadjBreathWay");
        this.continternalRate.setName("continternalRate");
        this.contpreVoucherNum.setName("contpreVoucherNum");
        this.contoffVoucherNum.setName("contoffVoucherNum");
        this.contrentTotalDifferences.setName("contrentTotalDifferences");
        this.contintTotalDifferences.setName("contintTotalDifferences");
        this.conttaxTotalDifferences.setName("conttaxTotalDifferences");
        this.contcontractNo.setName("contcontractNo");
        this.contsourceSys.setName("contsourceSys");
        this.chkisRollBack.setName("chkisRollBack");
        this.contbizType.setName("contbizType");
        this.contreceDate.setName("contreceDate");
        this.kDTabbedPane1.setName("kDTabbedPane1");
        this.chkischange.setName("chkischange");
        this.contcontractPackage.setName("contcontractPackage");
        this.continterestRate.setName("continterestRate");
        this.contadjustInterestTime.setName("contadjustInterestTime");
        this.conterrorMsg4Voucher.setName("conterrorMsg4Voucher");
        this.contflowBatch.setName("contflowBatch");
        this.contflowUnid.setName("contflowUnid");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.prmtcompanyName.setName("prmtcompanyName");
        this.pktakeEffectDate.setName("pktakeEffectDate");
        this.prmttakeEffectPeriod.setName("prmttakeEffectPeriod");
        this.txtcontractNum.setName("txtcontractNum");
        this.businessType.setName("businessType");
        this.pkstartDate.setName("pkstartDate");
        this.prmtcustomer.setName("prmtcustomer");
        this.pknextAdjBreathDate.setName("pknextAdjBreathDate");
        this.txtadjBreathWay.setName("txtadjBreathWay");
        this.txtinternalRate.setName("txtinternalRate");
        this.txtpreVoucherNum.setName("txtpreVoucherNum");
        this.txtoffVoucherNum.setName("txtoffVoucherNum");
        this.txtrentTotalDifferences.setName("txtrentTotalDifferences");
        this.txtintTotalDifferences.setName("txtintTotalDifferences");
        this.txttaxTotalDifferences.setName("txttaxTotalDifferences");
        this.prmtcontractNo.setName("prmtcontractNo");
        this.txtsourceSys.setName("txtsourceSys");
        this.prmtbizType.setName("prmtbizType");
        this.pkreceDate.setName("pkreceDate");
        this.kDPanel1.setName("kDPanel1");
        this.kDPanel2.setName("kDPanel2");
        this.kdtEntrys.setName("kdtEntrys");
        this.kdtFundEntrys.setName("kdtFundEntrys");
        this.txtcontractPackage.setName("txtcontractPackage");
        this.txtinterestRate.setName("txtinterestRate");
        this.txtadjustInterestTime.setName("txtadjustInterestTime");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
        this.txtflowBatch.setName("txtflowBatch");
        this.txtflowUnid.setName("txtflowUnid");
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
        // contcompanyName		
        this.contcompanyName.setBoundLabelText(resHelper.getString("contcompanyName.boundLabelText"));		
        this.contcompanyName.setBoundLabelLength(100);		
        this.contcompanyName.setBoundLabelUnderline(true);		
        this.contcompanyName.setVisible(true);
        // conttakeEffectDate		
        this.conttakeEffectDate.setBoundLabelText(resHelper.getString("conttakeEffectDate.boundLabelText"));		
        this.conttakeEffectDate.setBoundLabelLength(100);		
        this.conttakeEffectDate.setBoundLabelUnderline(true);		
        this.conttakeEffectDate.setVisible(false);
        // conttakeEffectPeriod		
        this.conttakeEffectPeriod.setBoundLabelText(resHelper.getString("conttakeEffectPeriod.boundLabelText"));		
        this.conttakeEffectPeriod.setBoundLabelLength(100);		
        this.conttakeEffectPeriod.setBoundLabelUnderline(true);		
        this.conttakeEffectPeriod.setVisible(false);
        // contcontractNum		
        this.contcontractNum.setBoundLabelText(resHelper.getString("contcontractNum.boundLabelText"));		
        this.contcontractNum.setBoundLabelLength(100);		
        this.contcontractNum.setBoundLabelUnderline(true);		
        this.contcontractNum.setVisible(false);
        // contbusinessType		
        this.contbusinessType.setBoundLabelText(resHelper.getString("contbusinessType.boundLabelText"));		
        this.contbusinessType.setBoundLabelLength(100);		
        this.contbusinessType.setBoundLabelUnderline(true);		
        this.contbusinessType.setVisible(false);		
        this.contbusinessType.setEnabled(false);
        // contstartDate		
        this.contstartDate.setBoundLabelText(resHelper.getString("contstartDate.boundLabelText"));		
        this.contstartDate.setBoundLabelLength(100);		
        this.contstartDate.setBoundLabelUnderline(true);		
        this.contstartDate.setVisible(true);
        // contcustomer		
        this.contcustomer.setBoundLabelText(resHelper.getString("contcustomer.boundLabelText"));		
        this.contcustomer.setBoundLabelLength(100);		
        this.contcustomer.setBoundLabelUnderline(true);		
        this.contcustomer.setVisible(true);
        // contnextAdjBreathDate		
        this.contnextAdjBreathDate.setBoundLabelText(resHelper.getString("contnextAdjBreathDate.boundLabelText"));		
        this.contnextAdjBreathDate.setBoundLabelLength(100);		
        this.contnextAdjBreathDate.setBoundLabelUnderline(true);		
        this.contnextAdjBreathDate.setVisible(false);
        // contadjBreathWay		
        this.contadjBreathWay.setBoundLabelText(resHelper.getString("contadjBreathWay.boundLabelText"));		
        this.contadjBreathWay.setBoundLabelLength(100);		
        this.contadjBreathWay.setBoundLabelUnderline(true);		
        this.contadjBreathWay.setVisible(true);
        // continternalRate		
        this.continternalRate.setBoundLabelText(resHelper.getString("continternalRate.boundLabelText"));		
        this.continternalRate.setBoundLabelLength(100);		
        this.continternalRate.setBoundLabelUnderline(true);		
        this.continternalRate.setVisible(false);		
        this.continternalRate.setEnabled(false);
        // contpreVoucherNum		
        this.contpreVoucherNum.setBoundLabelText(resHelper.getString("contpreVoucherNum.boundLabelText"));		
        this.contpreVoucherNum.setBoundLabelLength(100);		
        this.contpreVoucherNum.setBoundLabelUnderline(true);		
        this.contpreVoucherNum.setVisible(false);
        // contoffVoucherNum		
        this.contoffVoucherNum.setBoundLabelText(resHelper.getString("contoffVoucherNum.boundLabelText"));		
        this.contoffVoucherNum.setBoundLabelLength(100);		
        this.contoffVoucherNum.setBoundLabelUnderline(true);		
        this.contoffVoucherNum.setVisible(false);
        // contrentTotalDifferences		
        this.contrentTotalDifferences.setBoundLabelText(resHelper.getString("contrentTotalDifferences.boundLabelText"));		
        this.contrentTotalDifferences.setBoundLabelLength(100);		
        this.contrentTotalDifferences.setBoundLabelUnderline(true);		
        this.contrentTotalDifferences.setVisible(true);
        // contintTotalDifferences		
        this.contintTotalDifferences.setBoundLabelText(resHelper.getString("contintTotalDifferences.boundLabelText"));		
        this.contintTotalDifferences.setBoundLabelLength(100);		
        this.contintTotalDifferences.setBoundLabelUnderline(true);		
        this.contintTotalDifferences.setVisible(true);
        // conttaxTotalDifferences		
        this.conttaxTotalDifferences.setBoundLabelText(resHelper.getString("conttaxTotalDifferences.boundLabelText"));		
        this.conttaxTotalDifferences.setBoundLabelLength(100);		
        this.conttaxTotalDifferences.setBoundLabelUnderline(true);		
        this.conttaxTotalDifferences.setVisible(true);
        // contcontractNo		
        this.contcontractNo.setBoundLabelText(resHelper.getString("contcontractNo.boundLabelText"));		
        this.contcontractNo.setBoundLabelLength(100);		
        this.contcontractNo.setBoundLabelUnderline(true);		
        this.contcontractNo.setVisible(true);
        // contsourceSys		
        this.contsourceSys.setBoundLabelText(resHelper.getString("contsourceSys.boundLabelText"));		
        this.contsourceSys.setBoundLabelLength(100);		
        this.contsourceSys.setBoundLabelUnderline(true);		
        this.contsourceSys.setVisible(false);		
        this.contsourceSys.setEnabled(false);
        // chkisRollBack		
        this.chkisRollBack.setText(resHelper.getString("chkisRollBack.text"));		
        this.chkisRollBack.setHorizontalAlignment(2);
        // contbizType		
        this.contbizType.setBoundLabelText(resHelper.getString("contbizType.boundLabelText"));		
        this.contbizType.setBoundLabelLength(100);		
        this.contbizType.setBoundLabelUnderline(true);		
        this.contbizType.setVisible(true);
        // contreceDate		
        this.contreceDate.setBoundLabelText(resHelper.getString("contreceDate.boundLabelText"));		
        this.contreceDate.setBoundLabelLength(100);		
        this.contreceDate.setBoundLabelUnderline(true);		
        this.contreceDate.setVisible(true);
        // kDTabbedPane1
        // chkischange		
        this.chkischange.setText(resHelper.getString("chkischange.text"));		
        this.chkischange.setHorizontalAlignment(2);
        // contcontractPackage		
        this.contcontractPackage.setBoundLabelText(resHelper.getString("contcontractPackage.boundLabelText"));		
        this.contcontractPackage.setBoundLabelLength(100);		
        this.contcontractPackage.setBoundLabelUnderline(true);		
        this.contcontractPackage.setVisible(true);
        // continterestRate		
        this.continterestRate.setBoundLabelText(resHelper.getString("continterestRate.boundLabelText"));		
        this.continterestRate.setBoundLabelLength(100);		
        this.continterestRate.setBoundLabelUnderline(true);		
        this.continterestRate.setVisible(true);
        // contadjustInterestTime		
        this.contadjustInterestTime.setBoundLabelText(resHelper.getString("contadjustInterestTime.boundLabelText"));		
        this.contadjustInterestTime.setBoundLabelLength(100);		
        this.contadjustInterestTime.setBoundLabelUnderline(true);		
        this.contadjustInterestTime.setVisible(true);
        // conterrorMsg4Voucher		
        this.conterrorMsg4Voucher.setBoundLabelText(resHelper.getString("conterrorMsg4Voucher.boundLabelText"));		
        this.conterrorMsg4Voucher.setBoundLabelLength(100);		
        this.conterrorMsg4Voucher.setBoundLabelUnderline(true);		
        this.conterrorMsg4Voucher.setVisible(true);
        // contflowBatch		
        this.contflowBatch.setBoundLabelText(resHelper.getString("contflowBatch.boundLabelText"));		
        this.contflowBatch.setBoundLabelLength(100);		
        this.contflowBatch.setBoundLabelUnderline(true);		
        this.contflowBatch.setVisible(true);
        // contflowUnid		
        this.contflowUnid.setBoundLabelText(resHelper.getString("contflowUnid.boundLabelText"));		
        this.contflowUnid.setBoundLabelLength(100);		
        this.contflowUnid.setBoundLabelUnderline(true);		
        this.contflowUnid.setVisible(true);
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
        this.txtNumber.setVisible(false);
        // pkBizDate		
        this.pkBizDate.setVisible(false);		
        this.pkBizDate.setEnabled(true);
        // txtDescription		
        this.txtDescription.setMaxLength(80);		
        this.txtDescription.setVisible(false);
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);
        // prmtcompanyName		
        this.prmtcompanyName.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompanyName.setEditable(true);		
        this.prmtcompanyName.setDisplayFormat("$number$");		
        this.prmtcompanyName.setEditFormat("$number$");		
        this.prmtcompanyName.setCommitFormat("$number$");		
        this.prmtcompanyName.setRequired(false);
        // pktakeEffectDate		
        this.pktakeEffectDate.setRequired(false);
        // prmttakeEffectPeriod		
        this.prmttakeEffectPeriod.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7PeriodQuery");		
        this.prmttakeEffectPeriod.setEditable(true);		
        this.prmttakeEffectPeriod.setDisplayFormat("$number$");		
        this.prmttakeEffectPeriod.setEditFormat("$number$");		
        this.prmttakeEffectPeriod.setCommitFormat("$number$");		
        this.prmttakeEffectPeriod.setRequired(false);
        // txtcontractNum		
        this.txtcontractNum.setHorizontalAlignment(2);		
        this.txtcontractNum.setMaxLength(100);		
        this.txtcontractNum.setRequired(false);
        // businessType		
        this.businessType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.businessType").toArray());		
        this.businessType.setRequired(false);		
        this.businessType.setVisible(false);
        // pkstartDate		
        this.pkstartDate.setRequired(false);
        // prmtcustomer		
        this.prmtcustomer.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");		
        this.prmtcustomer.setEditable(true);		
        this.prmtcustomer.setDisplayFormat("$name$");		
        this.prmtcustomer.setEditFormat("$number$");		
        this.prmtcustomer.setCommitFormat("$number$");		
        this.prmtcustomer.setRequired(false);
        // pknextAdjBreathDate		
        this.pknextAdjBreathDate.setRequired(false);
        // txtadjBreathWay		
        this.txtadjBreathWay.setHorizontalAlignment(2);		
        this.txtadjBreathWay.setMaxLength(100);		
        this.txtadjBreathWay.setRequired(false);
        // txtinternalRate		
        this.txtinternalRate.setHorizontalAlignment(2);		
        this.txtinternalRate.setDataType(1);		
        this.txtinternalRate.setSupportedEmpty(true);		
        this.txtinternalRate.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtinternalRate.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtinternalRate.setPrecision(2);		
        this.txtinternalRate.setRequired(false);		
        this.txtinternalRate.setVisible(false);
        // txtpreVoucherNum		
        this.txtpreVoucherNum.setHorizontalAlignment(2);		
        this.txtpreVoucherNum.setMaxLength(100);		
        this.txtpreVoucherNum.setRequired(false);
        // txtoffVoucherNum		
        this.txtoffVoucherNum.setHorizontalAlignment(2);		
        this.txtoffVoucherNum.setMaxLength(100);		
        this.txtoffVoucherNum.setRequired(false);
        // txtrentTotalDifferences		
        this.txtrentTotalDifferences.setHorizontalAlignment(2);		
        this.txtrentTotalDifferences.setDataType(1);		
        this.txtrentTotalDifferences.setSupportedEmpty(true);		
        this.txtrentTotalDifferences.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtrentTotalDifferences.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtrentTotalDifferences.setPrecision(2);		
        this.txtrentTotalDifferences.setRequired(false);
        // txtintTotalDifferences		
        this.txtintTotalDifferences.setHorizontalAlignment(2);		
        this.txtintTotalDifferences.setDataType(1);		
        this.txtintTotalDifferences.setSupportedEmpty(true);		
        this.txtintTotalDifferences.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtintTotalDifferences.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtintTotalDifferences.setPrecision(2);		
        this.txtintTotalDifferences.setRequired(false);
        // txttaxTotalDifferences		
        this.txttaxTotalDifferences.setHorizontalAlignment(2);		
        this.txttaxTotalDifferences.setDataType(1);		
        this.txttaxTotalDifferences.setSupportedEmpty(true);		
        this.txttaxTotalDifferences.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txttaxTotalDifferences.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txttaxTotalDifferences.setPrecision(2);		
        this.txttaxTotalDifferences.setRequired(false);
        // prmtcontractNo		
        this.prmtcontractNo.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtcontractNo.setEditable(true);		
        this.prmtcontractNo.setDisplayFormat("$number$");		
        this.prmtcontractNo.setEditFormat("$number$");		
        this.prmtcontractNo.setCommitFormat("$number$");		
        this.prmtcontractNo.setRequired(false);
        prmtcontractNo.addDataChangeListener(new DataChangeListener() {
		public void dataChanged(DataChangeEvent e) {
			try {
				prmtcontractNo_Changed();
			}
			catch (Exception exc) {
				handUIException(exc);
			}
		}
	});

        // txtsourceSys		
        this.txtsourceSys.setVisible(false);		
        this.txtsourceSys.setHorizontalAlignment(2);		
        this.txtsourceSys.setMaxLength(100);		
        this.txtsourceSys.setRequired(false);
        // prmtbizType		
        this.prmtbizType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");		
        this.prmtbizType.setEditable(true);		
        this.prmtbizType.setDisplayFormat("$name$");		
        this.prmtbizType.setEditFormat("$number$");		
        this.prmtbizType.setCommitFormat("$number$");		
        this.prmtbizType.setRequired(false);
        // pkreceDate		
        this.pkreceDate.setRequired(false);		
        this.pkreceDate.setEnabled(false);
        // kDPanel1
        // kDPanel2		
        this.kDPanel2.setEnabled(false);		
        this.kDPanel2.setVisible(false);
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol8\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol10\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol11\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol12\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol13\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol14\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol15\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"versionBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"befIssue\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"befCapital\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"foreRentAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"beforeIntAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"beforeTaxAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"afterCapital\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"afterRentAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"afterIntAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"afterTaxAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"rentDifferences\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"intDifferences\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /><t:Column t:key=\"taxDifferences\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol13\" /><t:Column t:key=\"amountAdj\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol14\" /><t:Column t:key=\"ratioAdj\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol15\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{versionBefore}</t:Cell><t:Cell>$Resource{befIssue}</t:Cell><t:Cell>$Resource{befCapital}</t:Cell><t:Cell>$Resource{foreRentAmt}</t:Cell><t:Cell>$Resource{beforeIntAmt}</t:Cell><t:Cell>$Resource{beforeTaxAmt}</t:Cell><t:Cell>$Resource{afterCapital}</t:Cell><t:Cell>$Resource{afterRentAmt}</t:Cell><t:Cell>$Resource{afterIntAmt}</t:Cell><t:Cell>$Resource{afterTaxAmt}</t:Cell><t:Cell>$Resource{rentDifferences}</t:Cell><t:Cell>$Resource{intDifferences}</t:Cell><t:Cell>$Resource{taxDifferences}</t:Cell><t:Cell>$Resource{amountAdj}</t:Cell><t:Cell>$Resource{ratioAdj}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));

                this.kdtEntrys.putBindContents("editData",new String[] {"id","versionBefore","befIssue","befCapital","foreRentAmt","beforeIntAmt","beforeTaxAmt","afterCapital","afterRentAmt","afterIntAmt","afterTaxAmt","rentDifferences","intDifferences","taxDifferences","amountAdj","ratioAdj"});


        this.kdtEntrys.checkParsed();
        KDTextField kdtEntrys_versionBefore_TextField = new KDTextField();
        kdtEntrys_versionBefore_TextField.setName("kdtEntrys_versionBefore_TextField");
        kdtEntrys_versionBefore_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_versionBefore_CellEditor = new KDTDefaultCellEditor(kdtEntrys_versionBefore_TextField);
        this.kdtEntrys.getColumn("versionBefore").setEditor(kdtEntrys_versionBefore_CellEditor);
        KDTextField kdtEntrys_befIssue_TextField = new KDTextField();
        kdtEntrys_befIssue_TextField.setName("kdtEntrys_befIssue_TextField");
        kdtEntrys_befIssue_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_befIssue_CellEditor = new KDTDefaultCellEditor(kdtEntrys_befIssue_TextField);
        this.kdtEntrys.getColumn("befIssue").setEditor(kdtEntrys_befIssue_CellEditor);
        KDFormattedTextField kdtEntrys_befCapital_TextField = new KDFormattedTextField();
        kdtEntrys_befCapital_TextField.setName("kdtEntrys_befCapital_TextField");
        kdtEntrys_befCapital_TextField.setVisible(true);
        kdtEntrys_befCapital_TextField.setEditable(true);
        kdtEntrys_befCapital_TextField.setHorizontalAlignment(2);
        kdtEntrys_befCapital_TextField.setDataType(1);
        	kdtEntrys_befCapital_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_befCapital_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_befCapital_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_befCapital_CellEditor = new KDTDefaultCellEditor(kdtEntrys_befCapital_TextField);
        this.kdtEntrys.getColumn("befCapital").setEditor(kdtEntrys_befCapital_CellEditor);
        KDFormattedTextField kdtEntrys_foreRentAmt_TextField = new KDFormattedTextField();
        kdtEntrys_foreRentAmt_TextField.setName("kdtEntrys_foreRentAmt_TextField");
        kdtEntrys_foreRentAmt_TextField.setVisible(true);
        kdtEntrys_foreRentAmt_TextField.setEditable(true);
        kdtEntrys_foreRentAmt_TextField.setHorizontalAlignment(2);
        kdtEntrys_foreRentAmt_TextField.setDataType(1);
        	kdtEntrys_foreRentAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_foreRentAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_foreRentAmt_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_foreRentAmt_CellEditor = new KDTDefaultCellEditor(kdtEntrys_foreRentAmt_TextField);
        this.kdtEntrys.getColumn("foreRentAmt").setEditor(kdtEntrys_foreRentAmt_CellEditor);
        KDFormattedTextField kdtEntrys_beforeIntAmt_TextField = new KDFormattedTextField();
        kdtEntrys_beforeIntAmt_TextField.setName("kdtEntrys_beforeIntAmt_TextField");
        kdtEntrys_beforeIntAmt_TextField.setVisible(true);
        kdtEntrys_beforeIntAmt_TextField.setEditable(true);
        kdtEntrys_beforeIntAmt_TextField.setHorizontalAlignment(2);
        kdtEntrys_beforeIntAmt_TextField.setDataType(1);
        	kdtEntrys_beforeIntAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_beforeIntAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_beforeIntAmt_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_beforeIntAmt_CellEditor = new KDTDefaultCellEditor(kdtEntrys_beforeIntAmt_TextField);
        this.kdtEntrys.getColumn("beforeIntAmt").setEditor(kdtEntrys_beforeIntAmt_CellEditor);
        KDFormattedTextField kdtEntrys_beforeTaxAmt_TextField = new KDFormattedTextField();
        kdtEntrys_beforeTaxAmt_TextField.setName("kdtEntrys_beforeTaxAmt_TextField");
        kdtEntrys_beforeTaxAmt_TextField.setVisible(true);
        kdtEntrys_beforeTaxAmt_TextField.setEditable(true);
        kdtEntrys_beforeTaxAmt_TextField.setHorizontalAlignment(2);
        kdtEntrys_beforeTaxAmt_TextField.setDataType(1);
        	kdtEntrys_beforeTaxAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_beforeTaxAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_beforeTaxAmt_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_beforeTaxAmt_CellEditor = new KDTDefaultCellEditor(kdtEntrys_beforeTaxAmt_TextField);
        this.kdtEntrys.getColumn("beforeTaxAmt").setEditor(kdtEntrys_beforeTaxAmt_CellEditor);
        KDFormattedTextField kdtEntrys_afterCapital_TextField = new KDFormattedTextField();
        kdtEntrys_afterCapital_TextField.setName("kdtEntrys_afterCapital_TextField");
        kdtEntrys_afterCapital_TextField.setVisible(true);
        kdtEntrys_afterCapital_TextField.setEditable(true);
        kdtEntrys_afterCapital_TextField.setHorizontalAlignment(2);
        kdtEntrys_afterCapital_TextField.setDataType(1);
        	kdtEntrys_afterCapital_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_afterCapital_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_afterCapital_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_afterCapital_CellEditor = new KDTDefaultCellEditor(kdtEntrys_afterCapital_TextField);
        this.kdtEntrys.getColumn("afterCapital").setEditor(kdtEntrys_afterCapital_CellEditor);
        KDFormattedTextField kdtEntrys_afterRentAmt_TextField = new KDFormattedTextField();
        kdtEntrys_afterRentAmt_TextField.setName("kdtEntrys_afterRentAmt_TextField");
        kdtEntrys_afterRentAmt_TextField.setVisible(true);
        kdtEntrys_afterRentAmt_TextField.setEditable(true);
        kdtEntrys_afterRentAmt_TextField.setHorizontalAlignment(2);
        kdtEntrys_afterRentAmt_TextField.setDataType(1);
        	kdtEntrys_afterRentAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_afterRentAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_afterRentAmt_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_afterRentAmt_CellEditor = new KDTDefaultCellEditor(kdtEntrys_afterRentAmt_TextField);
        this.kdtEntrys.getColumn("afterRentAmt").setEditor(kdtEntrys_afterRentAmt_CellEditor);
        KDFormattedTextField kdtEntrys_afterIntAmt_TextField = new KDFormattedTextField();
        kdtEntrys_afterIntAmt_TextField.setName("kdtEntrys_afterIntAmt_TextField");
        kdtEntrys_afterIntAmt_TextField.setVisible(true);
        kdtEntrys_afterIntAmt_TextField.setEditable(true);
        kdtEntrys_afterIntAmt_TextField.setHorizontalAlignment(2);
        kdtEntrys_afterIntAmt_TextField.setDataType(1);
        	kdtEntrys_afterIntAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_afterIntAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_afterIntAmt_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_afterIntAmt_CellEditor = new KDTDefaultCellEditor(kdtEntrys_afterIntAmt_TextField);
        this.kdtEntrys.getColumn("afterIntAmt").setEditor(kdtEntrys_afterIntAmt_CellEditor);
        KDFormattedTextField kdtEntrys_afterTaxAmt_TextField = new KDFormattedTextField();
        kdtEntrys_afterTaxAmt_TextField.setName("kdtEntrys_afterTaxAmt_TextField");
        kdtEntrys_afterTaxAmt_TextField.setVisible(true);
        kdtEntrys_afterTaxAmt_TextField.setEditable(true);
        kdtEntrys_afterTaxAmt_TextField.setHorizontalAlignment(2);
        kdtEntrys_afterTaxAmt_TextField.setDataType(1);
        	kdtEntrys_afterTaxAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_afterTaxAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_afterTaxAmt_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_afterTaxAmt_CellEditor = new KDTDefaultCellEditor(kdtEntrys_afterTaxAmt_TextField);
        this.kdtEntrys.getColumn("afterTaxAmt").setEditor(kdtEntrys_afterTaxAmt_CellEditor);
        KDFormattedTextField kdtEntrys_rentDifferences_TextField = new KDFormattedTextField();
        kdtEntrys_rentDifferences_TextField.setName("kdtEntrys_rentDifferences_TextField");
        kdtEntrys_rentDifferences_TextField.setVisible(true);
        kdtEntrys_rentDifferences_TextField.setEditable(true);
        kdtEntrys_rentDifferences_TextField.setHorizontalAlignment(2);
        kdtEntrys_rentDifferences_TextField.setDataType(1);
        	kdtEntrys_rentDifferences_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_rentDifferences_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_rentDifferences_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_rentDifferences_CellEditor = new KDTDefaultCellEditor(kdtEntrys_rentDifferences_TextField);
        this.kdtEntrys.getColumn("rentDifferences").setEditor(kdtEntrys_rentDifferences_CellEditor);
        KDFormattedTextField kdtEntrys_intDifferences_TextField = new KDFormattedTextField();
        kdtEntrys_intDifferences_TextField.setName("kdtEntrys_intDifferences_TextField");
        kdtEntrys_intDifferences_TextField.setVisible(true);
        kdtEntrys_intDifferences_TextField.setEditable(true);
        kdtEntrys_intDifferences_TextField.setHorizontalAlignment(2);
        kdtEntrys_intDifferences_TextField.setDataType(1);
        	kdtEntrys_intDifferences_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_intDifferences_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_intDifferences_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_intDifferences_CellEditor = new KDTDefaultCellEditor(kdtEntrys_intDifferences_TextField);
        this.kdtEntrys.getColumn("intDifferences").setEditor(kdtEntrys_intDifferences_CellEditor);
        KDFormattedTextField kdtEntrys_taxDifferences_TextField = new KDFormattedTextField();
        kdtEntrys_taxDifferences_TextField.setName("kdtEntrys_taxDifferences_TextField");
        kdtEntrys_taxDifferences_TextField.setVisible(true);
        kdtEntrys_taxDifferences_TextField.setEditable(true);
        kdtEntrys_taxDifferences_TextField.setHorizontalAlignment(2);
        kdtEntrys_taxDifferences_TextField.setDataType(1);
        	kdtEntrys_taxDifferences_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_taxDifferences_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_taxDifferences_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_taxDifferences_CellEditor = new KDTDefaultCellEditor(kdtEntrys_taxDifferences_TextField);
        this.kdtEntrys.getColumn("taxDifferences").setEditor(kdtEntrys_taxDifferences_CellEditor);
        KDFormattedTextField kdtEntrys_amountAdj_TextField = new KDFormattedTextField();
        kdtEntrys_amountAdj_TextField.setName("kdtEntrys_amountAdj_TextField");
        kdtEntrys_amountAdj_TextField.setVisible(true);
        kdtEntrys_amountAdj_TextField.setEditable(true);
        kdtEntrys_amountAdj_TextField.setHorizontalAlignment(2);
        kdtEntrys_amountAdj_TextField.setDataType(1);
        	kdtEntrys_amountAdj_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_amountAdj_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_amountAdj_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_amountAdj_CellEditor = new KDTDefaultCellEditor(kdtEntrys_amountAdj_TextField);
        this.kdtEntrys.getColumn("amountAdj").setEditor(kdtEntrys_amountAdj_CellEditor);
        KDFormattedTextField kdtEntrys_ratioAdj_TextField = new KDFormattedTextField();
        kdtEntrys_ratioAdj_TextField.setName("kdtEntrys_ratioAdj_TextField");
        kdtEntrys_ratioAdj_TextField.setVisible(true);
        kdtEntrys_ratioAdj_TextField.setEditable(true);
        kdtEntrys_ratioAdj_TextField.setHorizontalAlignment(2);
        kdtEntrys_ratioAdj_TextField.setDataType(1);
        	kdtEntrys_ratioAdj_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_ratioAdj_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_ratioAdj_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_ratioAdj_CellEditor = new KDTDefaultCellEditor(kdtEntrys_ratioAdj_TextField);
        this.kdtEntrys.getColumn("ratioAdj").setEditor(kdtEntrys_ratioAdj_CellEditor);
        // kdtFundEntrys
		String kdtFundEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol8\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"versionBefore\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"planId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"feeType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"payType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"revObjectId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"foreFundAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"beforeDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"afterDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"afterAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"revObjectName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{versionBefore}</t:Cell><t:Cell>$Resource{planId}</t:Cell><t:Cell>$Resource{feeType}</t:Cell><t:Cell>$Resource{payType}</t:Cell><t:Cell>$Resource{revObjectId}</t:Cell><t:Cell>$Resource{foreFundAmt}</t:Cell><t:Cell>$Resource{beforeDate}</t:Cell><t:Cell>$Resource{afterDate}</t:Cell><t:Cell>$Resource{afterAmt}</t:Cell><t:Cell>$Resource{revObjectName}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtFundEntrys.setFormatXml(resHelper.translateString("kdtFundEntrys",kdtFundEntrysStrXML));

                this.kdtFundEntrys.putBindContents("editData",new String[] {"seq","versionBefore","planId","feeType","payType","revObjectId","foreFundAmt","beforeDate","afterDate","afterAmt","revObjectName"});


        this.kdtFundEntrys.checkParsed();
        KDFormattedTextField kdtFundEntrys_seq_TextField = new KDFormattedTextField();
        kdtFundEntrys_seq_TextField.setName("kdtFundEntrys_seq_TextField");
        kdtFundEntrys_seq_TextField.setVisible(true);
        kdtFundEntrys_seq_TextField.setEditable(true);
        kdtFundEntrys_seq_TextField.setHorizontalAlignment(2);
        kdtFundEntrys_seq_TextField.setDataType(0);
        KDTDefaultCellEditor kdtFundEntrys_seq_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_seq_TextField);
        this.kdtFundEntrys.getColumn("seq").setEditor(kdtFundEntrys_seq_CellEditor);
        KDTextField kdtFundEntrys_versionBefore_TextField = new KDTextField();
        kdtFundEntrys_versionBefore_TextField.setName("kdtFundEntrys_versionBefore_TextField");
        kdtFundEntrys_versionBefore_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtFundEntrys_versionBefore_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_versionBefore_TextField);
        this.kdtFundEntrys.getColumn("versionBefore").setEditor(kdtFundEntrys_versionBefore_CellEditor);
        KDTextField kdtFundEntrys_planId_TextField = new KDTextField();
        kdtFundEntrys_planId_TextField.setName("kdtFundEntrys_planId_TextField");
        kdtFundEntrys_planId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtFundEntrys_planId_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_planId_TextField);
        this.kdtFundEntrys.getColumn("planId").setEditor(kdtFundEntrys_planId_CellEditor);
        final KDBizPromptBox kdtFundEntrys_feeType_PromptBox = new KDBizPromptBox();
        kdtFundEntrys_feeType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtFundEntrys_feeType_PromptBox.setVisible(true);
        kdtFundEntrys_feeType_PromptBox.setEditable(true);
        kdtFundEntrys_feeType_PromptBox.setDisplayFormat("$number$");
        kdtFundEntrys_feeType_PromptBox.setEditFormat("$number$");
        kdtFundEntrys_feeType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtFundEntrys_feeType_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_feeType_PromptBox);
        this.kdtFundEntrys.getColumn("feeType").setEditor(kdtFundEntrys_feeType_CellEditor);
        ObjectValueRender kdtFundEntrys_feeType_OVR = new ObjectValueRender();
        kdtFundEntrys_feeType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtFundEntrys.getColumn("feeType").setRenderer(kdtFundEntrys_feeType_OVR);
        KDComboBox kdtFundEntrys_payType_ComboBox = new KDComboBox();
        kdtFundEntrys_payType_ComboBox.setName("kdtFundEntrys_payType_ComboBox");
        kdtFundEntrys_payType_ComboBox.setVisible(true);
        kdtFundEntrys_payType_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.RevDirectionEnum").toArray());
        KDTDefaultCellEditor kdtFundEntrys_payType_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_payType_ComboBox);
        this.kdtFundEntrys.getColumn("payType").setEditor(kdtFundEntrys_payType_CellEditor);
        KDTextField kdtFundEntrys_revObjectId_TextField = new KDTextField();
        kdtFundEntrys_revObjectId_TextField.setName("kdtFundEntrys_revObjectId_TextField");
        kdtFundEntrys_revObjectId_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtFundEntrys_revObjectId_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_revObjectId_TextField);
        this.kdtFundEntrys.getColumn("revObjectId").setEditor(kdtFundEntrys_revObjectId_CellEditor);
        KDFormattedTextField kdtFundEntrys_foreFundAmt_TextField = new KDFormattedTextField();
        kdtFundEntrys_foreFundAmt_TextField.setName("kdtFundEntrys_foreFundAmt_TextField");
        kdtFundEntrys_foreFundAmt_TextField.setVisible(true);
        kdtFundEntrys_foreFundAmt_TextField.setEditable(true);
        kdtFundEntrys_foreFundAmt_TextField.setHorizontalAlignment(2);
        kdtFundEntrys_foreFundAmt_TextField.setDataType(1);
        	kdtFundEntrys_foreFundAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtFundEntrys_foreFundAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtFundEntrys_foreFundAmt_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtFundEntrys_foreFundAmt_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_foreFundAmt_TextField);
        this.kdtFundEntrys.getColumn("foreFundAmt").setEditor(kdtFundEntrys_foreFundAmt_CellEditor);
        KDDatePicker kdtFundEntrys_beforeDate_DatePicker = new KDDatePicker();
        kdtFundEntrys_beforeDate_DatePicker.setName("kdtFundEntrys_beforeDate_DatePicker");
        kdtFundEntrys_beforeDate_DatePicker.setVisible(true);
        kdtFundEntrys_beforeDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtFundEntrys_beforeDate_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_beforeDate_DatePicker);
        this.kdtFundEntrys.getColumn("beforeDate").setEditor(kdtFundEntrys_beforeDate_CellEditor);
        KDDatePicker kdtFundEntrys_afterDate_DatePicker = new KDDatePicker();
        kdtFundEntrys_afterDate_DatePicker.setName("kdtFundEntrys_afterDate_DatePicker");
        kdtFundEntrys_afterDate_DatePicker.setVisible(true);
        kdtFundEntrys_afterDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtFundEntrys_afterDate_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_afterDate_DatePicker);
        this.kdtFundEntrys.getColumn("afterDate").setEditor(kdtFundEntrys_afterDate_CellEditor);
        KDFormattedTextField kdtFundEntrys_afterAmt_TextField = new KDFormattedTextField();
        kdtFundEntrys_afterAmt_TextField.setName("kdtFundEntrys_afterAmt_TextField");
        kdtFundEntrys_afterAmt_TextField.setVisible(true);
        kdtFundEntrys_afterAmt_TextField.setEditable(true);
        kdtFundEntrys_afterAmt_TextField.setHorizontalAlignment(2);
        kdtFundEntrys_afterAmt_TextField.setDataType(1);
        	kdtFundEntrys_afterAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtFundEntrys_afterAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtFundEntrys_afterAmt_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtFundEntrys_afterAmt_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_afterAmt_TextField);
        this.kdtFundEntrys.getColumn("afterAmt").setEditor(kdtFundEntrys_afterAmt_CellEditor);
        final KDBizPromptBox kdtFundEntrys_revObjectName_PromptBox = new KDBizPromptBox();
        kdtFundEntrys_revObjectName_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.F7SupplierDefaultQuery");
        kdtFundEntrys_revObjectName_PromptBox.setVisible(true);
        kdtFundEntrys_revObjectName_PromptBox.setEditable(true);
        kdtFundEntrys_revObjectName_PromptBox.setDisplayFormat("$number$");
        kdtFundEntrys_revObjectName_PromptBox.setEditFormat("$number$");
        kdtFundEntrys_revObjectName_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtFundEntrys_revObjectName_CellEditor = new KDTDefaultCellEditor(kdtFundEntrys_revObjectName_PromptBox);
        this.kdtFundEntrys.getColumn("revObjectName").setEditor(kdtFundEntrys_revObjectName_CellEditor);
        ObjectValueRender kdtFundEntrys_revObjectName_OVR = new ObjectValueRender();
        kdtFundEntrys_revObjectName_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtFundEntrys.getColumn("revObjectName").setRenderer(kdtFundEntrys_revObjectName_OVR);
        // txtcontractPackage		
        this.txtcontractPackage.setHorizontalAlignment(2);		
        this.txtcontractPackage.setMaxLength(80);		
        this.txtcontractPackage.setRequired(false);
        // txtinterestRate		
        this.txtinterestRate.setHorizontalAlignment(2);		
        this.txtinterestRate.setDataType(1);		
        this.txtinterestRate.setSupportedEmpty(true);		
        this.txtinterestRate.setMinimumValue( new java.math.BigDecimal("-1.0E22"));		
        this.txtinterestRate.setMaximumValue( new java.math.BigDecimal("1.0E22"));		
        this.txtinterestRate.setPrecision(6);		
        this.txtinterestRate.setRequired(false);
        // txtadjustInterestTime		
        this.txtadjustInterestTime.setHorizontalAlignment(2);		
        this.txtadjustInterestTime.setMaxLength(255);		
        this.txtadjustInterestTime.setRequired(false);
        // txterrorMsg4Voucher		
        this.txterrorMsg4Voucher.setVisible(false);		
        this.txterrorMsg4Voucher.setHorizontalAlignment(2);		
        this.txterrorMsg4Voucher.setMaxLength(200);		
        this.txterrorMsg4Voucher.setRequired(false);
        // txtflowBatch		
        this.txtflowBatch.setVisible(true);		
        this.txtflowBatch.setHorizontalAlignment(2);		
        this.txtflowBatch.setMaxLength(100);		
        this.txtflowBatch.setRequired(false);
        // txtflowUnid		
        this.txtflowUnid.setVisible(true);		
        this.txtflowUnid.setHorizontalAlignment(2);		
        this.txtflowUnid.setMaxLength(200);		
        this.txtflowUnid.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {prmtcompanyName,pktakeEffectDate,prmttakeEffectPeriod,txtcontractNum,businessType,prmtbizType,pkstartDate,prmtcustomer,pknextAdjBreathDate,txtadjBreathWay,txtinternalRate,txtpreVoucherNum,txtoffVoucherNum,kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txtNumber,txtrentTotalDifferences,txtintTotalDifferences,txttaxTotalDifferences,prmtcontractNo,txtsourceSys,chkisRollBack,pkreceDate,chkischange,txtcontractPackage,txtinterestRate,txtadjustInterestTime,txterrorMsg4Voucher,kdtEntrys,kdtFundEntrys,txtflowUnid,txtflowBatch}));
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
        contCreator.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contCreateTime.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateUser.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateTime.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contNumber.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contAuditor.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcompanyName.setBounds(new Rectangle(26, 15, 270, 19));
        this.add(contcompanyName, new KDLayout.Constraints(26, 15, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttakeEffectDate.setBounds(new Rectangle(17, 565, 270, 19));
        this.add(conttakeEffectDate, new KDLayout.Constraints(17, 565, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttakeEffectPeriod.setBounds(new Rectangle(393, 606, 270, 19));
        this.add(conttakeEffectPeriod, new KDLayout.Constraints(393, 606, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcontractNum.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contcontractNum, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbusinessType.setBounds(new Rectangle(16, 606, 270, 19));
        this.add(contbusinessType, new KDLayout.Constraints(16, 606, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstartDate.setBounds(new Rectangle(355, 41, 270, 19));
        this.add(contstartDate, new KDLayout.Constraints(355, 41, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcustomer.setBounds(new Rectangle(684, 15, 270, 19));
        this.add(contcustomer, new KDLayout.Constraints(684, 15, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contnextAdjBreathDate.setBounds(new Rectangle(770, 586, 270, 19));
        this.add(contnextAdjBreathDate, new KDLayout.Constraints(770, 586, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contadjBreathWay.setBounds(new Rectangle(26, 94, 270, 19));
        this.add(contadjBreathWay, new KDLayout.Constraints(26, 94, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continternalRate.setBounds(new Rectangle(770, 604, 270, 19));
        this.add(continternalRate, new KDLayout.Constraints(770, 604, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpreVoucherNum.setBounds(new Rectangle(393, 586, 270, 19));
        this.add(contpreVoucherNum, new KDLayout.Constraints(393, 586, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contoffVoucherNum.setBounds(new Rectangle(16, 586, 270, 19));
        this.add(contoffVoucherNum, new KDLayout.Constraints(16, 586, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contrentTotalDifferences.setBounds(new Rectangle(355, 67, 270, 19));
        this.add(contrentTotalDifferences, new KDLayout.Constraints(355, 67, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contintTotalDifferences.setBounds(new Rectangle(684, 67, 270, 19));
        this.add(contintTotalDifferences, new KDLayout.Constraints(684, 67, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttaxTotalDifferences.setBounds(new Rectangle(26, 67, 270, 19));
        this.add(conttaxTotalDifferences, new KDLayout.Constraints(26, 67, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontractNo.setBounds(new Rectangle(355, 15, 270, 19));
        this.add(contcontractNo, new KDLayout.Constraints(355, 15, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsourceSys.setBounds(new Rectangle(391, 567, 270, 19));
        this.add(contsourceSys, new KDLayout.Constraints(391, 567, 270, 19, 0));
        chkisRollBack.setBounds(new Rectangle(355, 120, 77, 19));
        this.add(chkisRollBack, new KDLayout.Constraints(355, 120, 77, 19, KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizType.setBounds(new Rectangle(26, 41, 270, 19));
        this.add(contbizType, new KDLayout.Constraints(26, 41, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contreceDate.setBounds(new Rectangle(684, 120, 270, 19));
        this.add(contreceDate, new KDLayout.Constraints(684, 120, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDTabbedPane1.setBounds(new Rectangle(26, 146, 985, 418));
        this.add(kDTabbedPane1, new KDLayout.Constraints(26, 146, 985, 418, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        chkischange.setBounds(new Rectangle(26, 120, 100, 19));
        this.add(chkischange, new KDLayout.Constraints(26, 120, 100, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontractPackage.setBounds(new Rectangle(684, 94, 270, 19));
        this.add(contcontractPackage, new KDLayout.Constraints(684, 94, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continterestRate.setBounds(new Rectangle(684, 41, 270, 19));
        this.add(continterestRate, new KDLayout.Constraints(684, 41, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contadjustInterestTime.setBounds(new Rectangle(355, 94, 270, 19));
        this.add(contadjustInterestTime, new KDLayout.Constraints(355, 94, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conterrorMsg4Voucher.setBounds(new Rectangle(735, 568, 270, 19));
        this.add(conterrorMsg4Voucher, new KDLayout.Constraints(735, 568, 270, 19, 0));
        contflowBatch.setBounds(new Rectangle(439, 118, 186, 19));
        this.add(contflowBatch, new KDLayout.Constraints(439, 118, 186, 19, 0));
        contflowUnid.setBounds(new Rectangle(130, 117, 165, 19));
        this.add(contflowUnid, new KDLayout.Constraints(130, 117, 165, 19, 0));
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
        //contcompanyName
        contcompanyName.setBoundEditor(prmtcompanyName);
        //conttakeEffectDate
        conttakeEffectDate.setBoundEditor(pktakeEffectDate);
        //conttakeEffectPeriod
        conttakeEffectPeriod.setBoundEditor(prmttakeEffectPeriod);
        //contcontractNum
        contcontractNum.setBoundEditor(txtcontractNum);
        //contbusinessType
        contbusinessType.setBoundEditor(businessType);
        //contstartDate
        contstartDate.setBoundEditor(pkstartDate);
        //contcustomer
        contcustomer.setBoundEditor(prmtcustomer);
        //contnextAdjBreathDate
        contnextAdjBreathDate.setBoundEditor(pknextAdjBreathDate);
        //contadjBreathWay
        contadjBreathWay.setBoundEditor(txtadjBreathWay);
        //continternalRate
        continternalRate.setBoundEditor(txtinternalRate);
        //contpreVoucherNum
        contpreVoucherNum.setBoundEditor(txtpreVoucherNum);
        //contoffVoucherNum
        contoffVoucherNum.setBoundEditor(txtoffVoucherNum);
        //contrentTotalDifferences
        contrentTotalDifferences.setBoundEditor(txtrentTotalDifferences);
        //contintTotalDifferences
        contintTotalDifferences.setBoundEditor(txtintTotalDifferences);
        //conttaxTotalDifferences
        conttaxTotalDifferences.setBoundEditor(txttaxTotalDifferences);
        //contcontractNo
        contcontractNo.setBoundEditor(prmtcontractNo);
        //contsourceSys
        contsourceSys.setBoundEditor(txtsourceSys);
        //contbizType
        contbizType.setBoundEditor(prmtbizType);
        //contreceDate
        contreceDate.setBoundEditor(pkreceDate);
        //kDTabbedPane1
        kDTabbedPane1.add(kDPanel1, resHelper.getString("kDPanel1.constraints"));
        kDTabbedPane1.add(kDPanel2, resHelper.getString("kDPanel2.constraints"));
        //kDPanel1
        kDPanel1.setLayout(new KDLayout());
        kDPanel1.putClientProperty("OriginalBounds", new Rectangle(0, 0, 984, 385));        kdtEntrys.setBounds(new Rectangle(1, 2, 976, 381));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.businessbills.AdjustInterestMatterEntryInfo(),null,false);
        kDPanel1.add(kdtEntrys_detailPanel, new KDLayout.Constraints(1, 2, 976, 381, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        //kDPanel2
        kDPanel2.setLayout(null);        kdtFundEntrys.setBounds(new Rectangle(4, 3, 975, 382));
        kdtFundEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtFundEntrys,new com.kingdee.eas.custom.businessbills.AdjustInterestMatterFundEntryInfo(),null,false);
        kDPanel2.add(kdtFundEntrys_detailPanel, null);
		kdtFundEntrys_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("payType","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        //contcontractPackage
        contcontractPackage.setBoundEditor(txtcontractPackage);
        //continterestRate
        continterestRate.setBoundEditor(txtinterestRate);
        //contadjustInterestTime
        contadjustInterestTime.setBoundEditor(txtadjustInterestTime);
        //conterrorMsg4Voucher
        conterrorMsg4Voucher.setBoundEditor(txterrorMsg4Voucher);
        //contflowBatch
        contflowBatch.setBoundEditor(txtflowBatch);
        //contflowUnid
        contflowUnid.setBoundEditor(txtflowUnid);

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
		dataBinder.registerBinding("isRollBack", boolean.class, this.chkisRollBack, "selected");
		dataBinder.registerBinding("ischange", boolean.class, this.chkischange, "selected");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("companyName", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompanyName, "data");
		dataBinder.registerBinding("takeEffectDate", java.util.Date.class, this.pktakeEffectDate, "value");
		dataBinder.registerBinding("takeEffectPeriod", com.kingdee.eas.basedata.assistant.PeriodInfo.class, this.prmttakeEffectPeriod, "data");
		dataBinder.registerBinding("contractNum", String.class, this.txtcontractNum, "text");
		dataBinder.registerBinding("businessType", com.kingdee.eas.custom.businessbills.businessType.class, this.businessType, "selectedItem");
		dataBinder.registerBinding("startDate", java.util.Date.class, this.pkstartDate, "value");
		dataBinder.registerBinding("customer", com.kingdee.eas.basedata.master.cssp.CustomerInfo.class, this.prmtcustomer, "data");
		dataBinder.registerBinding("nextAdjBreathDate", java.util.Date.class, this.pknextAdjBreathDate, "value");
		dataBinder.registerBinding("adjBreathWay", String.class, this.txtadjBreathWay, "text");
		dataBinder.registerBinding("internalRate", java.math.BigDecimal.class, this.txtinternalRate, "value");
		dataBinder.registerBinding("preVoucherNum", String.class, this.txtpreVoucherNum, "text");
		dataBinder.registerBinding("offVoucherNum", String.class, this.txtoffVoucherNum, "text");
		dataBinder.registerBinding("rentTotalDifferences", java.math.BigDecimal.class, this.txtrentTotalDifferences, "value");
		dataBinder.registerBinding("intTotalDifferences", java.math.BigDecimal.class, this.txtintTotalDifferences, "value");
		dataBinder.registerBinding("taxTotalDifferences", java.math.BigDecimal.class, this.txttaxTotalDifferences, "value");
		dataBinder.registerBinding("contractNo", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontractNo, "data");
		dataBinder.registerBinding("sourceSys", String.class, this.txtsourceSys, "text");
		dataBinder.registerBinding("bizType", com.kingdee.eas.custom.basedata.TenBizTypeInfo.class, this.prmtbizType, "data");
		dataBinder.registerBinding("receDate", java.util.Date.class, this.pkreceDate, "value");
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtEntrys, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.businessbills.AdjustInterestMatterEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.befIssue", String.class, this.kdtEntrys, "befIssue.text");
		dataBinder.registerBinding("entrys.befCapital", java.math.BigDecimal.class, this.kdtEntrys, "befCapital.text");
		dataBinder.registerBinding("entrys.foreRentAmt", java.math.BigDecimal.class, this.kdtEntrys, "foreRentAmt.text");
		dataBinder.registerBinding("entrys.beforeIntAmt", java.math.BigDecimal.class, this.kdtEntrys, "beforeIntAmt.text");
		dataBinder.registerBinding("entrys.beforeTaxAmt", java.math.BigDecimal.class, this.kdtEntrys, "beforeTaxAmt.text");
		dataBinder.registerBinding("entrys.afterRentAmt", java.math.BigDecimal.class, this.kdtEntrys, "afterRentAmt.text");
		dataBinder.registerBinding("entrys.afterIntAmt", java.math.BigDecimal.class, this.kdtEntrys, "afterIntAmt.text");
		dataBinder.registerBinding("entrys.afterTaxAmt", java.math.BigDecimal.class, this.kdtEntrys, "afterTaxAmt.text");
		dataBinder.registerBinding("entrys.rentDifferences", java.math.BigDecimal.class, this.kdtEntrys, "rentDifferences.text");
		dataBinder.registerBinding("entrys.intDifferences", java.math.BigDecimal.class, this.kdtEntrys, "intDifferences.text");
		dataBinder.registerBinding("entrys.taxDifferences", java.math.BigDecimal.class, this.kdtEntrys, "taxDifferences.text");
		dataBinder.registerBinding("entrys.versionBefore", String.class, this.kdtEntrys, "versionBefore.text");
		dataBinder.registerBinding("entrys.amountAdj", java.math.BigDecimal.class, this.kdtEntrys, "amountAdj.text");
		dataBinder.registerBinding("entrys.ratioAdj", java.math.BigDecimal.class, this.kdtEntrys, "ratioAdj.text");
		dataBinder.registerBinding("entrys.afterCapital", java.math.BigDecimal.class, this.kdtEntrys, "afterCapital.text");
		dataBinder.registerBinding("FundEntrys.seq", int.class, this.kdtFundEntrys, "seq.text");
		dataBinder.registerBinding("FundEntrys", com.kingdee.eas.custom.businessbills.AdjustInterestMatterFundEntryInfo.class, this.kdtFundEntrys, "userObject");
		dataBinder.registerBinding("FundEntrys.versionBefore", String.class, this.kdtFundEntrys, "versionBefore.text");
		dataBinder.registerBinding("FundEntrys.planId", String.class, this.kdtFundEntrys, "planId.text");
		dataBinder.registerBinding("FundEntrys.feeType", java.lang.Object.class, this.kdtFundEntrys, "feeType.text");
		dataBinder.registerBinding("FundEntrys.payType", com.kingdee.util.enums.Enum.class, this.kdtFundEntrys, "payType.text");
		dataBinder.registerBinding("FundEntrys.revObjectId", String.class, this.kdtFundEntrys, "revObjectId.text");
		dataBinder.registerBinding("FundEntrys.foreFundAmt", java.math.BigDecimal.class, this.kdtFundEntrys, "foreFundAmt.text");
		dataBinder.registerBinding("FundEntrys.beforeDate", java.util.Date.class, this.kdtFundEntrys, "beforeDate.text");
		dataBinder.registerBinding("FundEntrys.afterDate", java.util.Date.class, this.kdtFundEntrys, "afterDate.text");
		dataBinder.registerBinding("FundEntrys.afterAmt", java.math.BigDecimal.class, this.kdtFundEntrys, "afterAmt.text");
		dataBinder.registerBinding("FundEntrys.revObjectName", java.lang.Object.class, this.kdtFundEntrys, "revObjectName.text");
		dataBinder.registerBinding("contractPackage", String.class, this.txtcontractPackage, "text");
		dataBinder.registerBinding("interestRate", java.math.BigDecimal.class, this.txtinterestRate, "value");
		dataBinder.registerBinding("adjustInterestTime", String.class, this.txtadjustInterestTime, "text");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");
		dataBinder.registerBinding("flowBatch", String.class, this.txtflowBatch, "text");
		dataBinder.registerBinding("flowUnid", String.class, this.txtflowUnid, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.AdjustInterestMatterEditUIHandler";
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
        this.prmtcompanyName.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo)ov;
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
		getValidateHelper().registerBindProperty("isRollBack", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ischange", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("companyName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("takeEffectDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("takeEffectPeriod", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("businessType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("customer", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("nextAdjBreathDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjBreathWay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("internalRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("preVoucherNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("offVoucherNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rentTotalDifferences", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("intTotalDifferences", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("taxTotalDifferences", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sourceSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("receDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.befIssue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.befCapital", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.foreRentAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.beforeIntAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.beforeTaxAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.afterRentAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.afterIntAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.afterTaxAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.rentDifferences", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.intDifferences", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.taxDifferences", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.versionBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.amountAdj", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.ratioAdj", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.afterCapital", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.versionBefore", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.planId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.feeType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.payType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.revObjectId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.foreFundAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.beforeDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.afterDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.afterAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("FundEntrys.revObjectName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractPackage", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interestRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("adjustInterestTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("errorMsg4Voucher", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("flowBatch", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("flowUnid", ValidateHelper.ON_SAVE);    		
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
     * output prmtcontractNo_Changed() method
     */
    public void prmtcontractNo_Changed() throws Exception
    {
        System.out.println("prmtcontractNo_Changed() Function is executed!");
            txtcontractPackage.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNo.getData(),"packageName")));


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
        sic.add(new SelectorItemInfo("isRollBack"));
        sic.add(new SelectorItemInfo("ischange"));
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("companyName.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("companyName.id"));
        	sic.add(new SelectorItemInfo("companyName.number"));
        	sic.add(new SelectorItemInfo("companyName.name"));
		}
        sic.add(new SelectorItemInfo("takeEffectDate"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("takeEffectPeriod.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("takeEffectPeriod.id"));
        	sic.add(new SelectorItemInfo("takeEffectPeriod.number"));
		}
        sic.add(new SelectorItemInfo("contractNum"));
        sic.add(new SelectorItemInfo("businessType"));
        sic.add(new SelectorItemInfo("startDate"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("customer.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("customer.id"));
        	sic.add(new SelectorItemInfo("customer.number"));
        	sic.add(new SelectorItemInfo("customer.name"));
		}
        sic.add(new SelectorItemInfo("nextAdjBreathDate"));
        sic.add(new SelectorItemInfo("adjBreathWay"));
        sic.add(new SelectorItemInfo("internalRate"));
        sic.add(new SelectorItemInfo("preVoucherNum"));
        sic.add(new SelectorItemInfo("offVoucherNum"));
        sic.add(new SelectorItemInfo("rentTotalDifferences"));
        sic.add(new SelectorItemInfo("intTotalDifferences"));
        sic.add(new SelectorItemInfo("taxTotalDifferences"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("contractNo.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("contractNo.id"));
        	sic.add(new SelectorItemInfo("contractNo.number"));
        	sic.add(new SelectorItemInfo("contractNo.name"));
		}
        sic.add(new SelectorItemInfo("sourceSys"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizType.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizType.id"));
        	sic.add(new SelectorItemInfo("bizType.number"));
        	sic.add(new SelectorItemInfo("bizType.name"));
		}
        sic.add(new SelectorItemInfo("receDate"));
    	sic.add(new SelectorItemInfo("entrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("entrys.befIssue"));
    	sic.add(new SelectorItemInfo("entrys.befCapital"));
    	sic.add(new SelectorItemInfo("entrys.foreRentAmt"));
    	sic.add(new SelectorItemInfo("entrys.beforeIntAmt"));
    	sic.add(new SelectorItemInfo("entrys.beforeTaxAmt"));
    	sic.add(new SelectorItemInfo("entrys.afterRentAmt"));
    	sic.add(new SelectorItemInfo("entrys.afterIntAmt"));
    	sic.add(new SelectorItemInfo("entrys.afterTaxAmt"));
    	sic.add(new SelectorItemInfo("entrys.rentDifferences"));
    	sic.add(new SelectorItemInfo("entrys.intDifferences"));
    	sic.add(new SelectorItemInfo("entrys.taxDifferences"));
    	sic.add(new SelectorItemInfo("entrys.versionBefore"));
    	sic.add(new SelectorItemInfo("entrys.amountAdj"));
    	sic.add(new SelectorItemInfo("entrys.ratioAdj"));
    	sic.add(new SelectorItemInfo("entrys.afterCapital"));
    	sic.add(new SelectorItemInfo("FundEntrys.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("FundEntrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("FundEntrys.versionBefore"));
    	sic.add(new SelectorItemInfo("FundEntrys.planId"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("FundEntrys.feeType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("FundEntrys.feeType.id"));
			sic.add(new SelectorItemInfo("FundEntrys.feeType.name"));
        	sic.add(new SelectorItemInfo("FundEntrys.feeType.number"));
		}
    	sic.add(new SelectorItemInfo("FundEntrys.payType"));
    	sic.add(new SelectorItemInfo("FundEntrys.revObjectId"));
    	sic.add(new SelectorItemInfo("FundEntrys.foreFundAmt"));
    	sic.add(new SelectorItemInfo("FundEntrys.beforeDate"));
    	sic.add(new SelectorItemInfo("FundEntrys.afterDate"));
    	sic.add(new SelectorItemInfo("FundEntrys.afterAmt"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("FundEntrys.revObjectName.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("FundEntrys.revObjectName.id"));
			sic.add(new SelectorItemInfo("FundEntrys.revObjectName.name"));
        	sic.add(new SelectorItemInfo("FundEntrys.revObjectName.number"));
		}
        sic.add(new SelectorItemInfo("contractPackage"));
        sic.add(new SelectorItemInfo("interestRate"));
        sic.add(new SelectorItemInfo("adjustInterestTime"));
        sic.add(new SelectorItemInfo("errorMsg4Voucher"));
        sic.add(new SelectorItemInfo("flowBatch"));
        sic.add(new SelectorItemInfo("flowUnid"));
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
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "AdjustInterestMatterEditUI");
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
        return com.kingdee.eas.custom.businessbills.client.AdjustInterestMatterEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.AdjustInterestMatterFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo objectValue = new com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/AdjustInterestMatter";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.AdjustInterestMatterQuery");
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
		vo.put("businessType","1");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}