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
public abstract class AbstractPaymentRFEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractPaymentRFEditUI.class);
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
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiod;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiodDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contloanType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contexpenseKind;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdataSouce;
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
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtperiod;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkperiodDate;
    protected com.kingdee.bos.ctrl.swing.KDComboBox loanType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDComboBox expenseKind;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbank;
    protected com.kingdee.bos.ctrl.swing.KDComboBox dataSouce;
    protected com.kingdee.eas.custom.gl.cf.PaymentRFInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractPaymentRFEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractPaymentRFEditUI.class.getName());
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
        this.contperiod = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiodDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contloanType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contexpenseKind = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.contbank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdataSouce = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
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
        this.prmtperiod = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkperiodDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.loanType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.expenseKind = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.prmtbank = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.dataSouce = new com.kingdee.bos.ctrl.swing.KDComboBox();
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
        this.contperiod.setName("contperiod");
        this.contcompany.setName("contcompany");
        this.contperiodDate.setName("contperiodDate");
        this.contloanType.setName("contloanType");
        this.conterrorMsg4Voucher.setName("conterrorMsg4Voucher");
        this.contexpenseKind.setName("contexpenseKind");
        this.kdtEntrys.setName("kdtEntrys");
        this.contbank.setName("contbank");
        this.contdataSouce.setName("contdataSouce");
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
        this.prmtperiod.setName("prmtperiod");
        this.prmtcompany.setName("prmtcompany");
        this.pkperiodDate.setName("pkperiodDate");
        this.loanType.setName("loanType");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
        this.expenseKind.setName("expenseKind");
        this.prmtbank.setName("prmtbank");
        this.dataSouce.setName("dataSouce");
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
        // contexpenseKind		
        this.contexpenseKind.setBoundLabelText(resHelper.getString("contexpenseKind.boundLabelText"));		
        this.contexpenseKind.setBoundLabelLength(100);		
        this.contexpenseKind.setBoundLabelUnderline(true);		
        this.contexpenseKind.setVisible(true);
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"payNo\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"expenseType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"payObj\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"payDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"amount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"settlement\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"bankOur\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"accountOur\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"accountNumOur\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"bankOpposite\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"accountOpposite\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"accountNumOpposite\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"entryID\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"bankOurTxt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{payNo}</t:Cell><t:Cell>$Resource{expenseType}</t:Cell><t:Cell>$Resource{payObj}</t:Cell><t:Cell>$Resource{payDate}</t:Cell><t:Cell>$Resource{amount}</t:Cell><t:Cell>$Resource{settlement}</t:Cell><t:Cell>$Resource{bankOur}</t:Cell><t:Cell>$Resource{accountOur}</t:Cell><t:Cell>$Resource{accountNumOur}</t:Cell><t:Cell>$Resource{bankOpposite}</t:Cell><t:Cell>$Resource{accountOpposite}</t:Cell><t:Cell>$Resource{accountNumOpposite}</t:Cell><t:Cell>$Resource{entryID}</t:Cell><t:Cell>$Resource{bankOurTxt}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));

                this.kdtEntrys.putBindContents("editData",new String[] {"seq","payNo","expenseType","payObj","payDate","amount","settlement","bankOur","accountOur","accountNumOur","bankOpposite","accountOpposite","accountNumOpposite","entryID","bankOurTxt"});


        this.kdtEntrys.checkParsed();
        KDFormattedTextField kdtEntrys_seq_TextField = new KDFormattedTextField();
        kdtEntrys_seq_TextField.setName("kdtEntrys_seq_TextField");
        kdtEntrys_seq_TextField.setVisible(true);
        kdtEntrys_seq_TextField.setEditable(true);
        kdtEntrys_seq_TextField.setHorizontalAlignment(2);
        kdtEntrys_seq_TextField.setDataType(0);
        KDTDefaultCellEditor kdtEntrys_seq_CellEditor = new KDTDefaultCellEditor(kdtEntrys_seq_TextField);
        this.kdtEntrys.getColumn("seq").setEditor(kdtEntrys_seq_CellEditor);
        KDTextField kdtEntrys_payNo_TextField = new KDTextField();
        kdtEntrys_payNo_TextField.setName("kdtEntrys_payNo_TextField");
        kdtEntrys_payNo_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_payNo_CellEditor = new KDTDefaultCellEditor(kdtEntrys_payNo_TextField);
        this.kdtEntrys.getColumn("payNo").setEditor(kdtEntrys_payNo_CellEditor);
        KDTextField kdtEntrys_expenseType_TextField = new KDTextField();
        kdtEntrys_expenseType_TextField.setName("kdtEntrys_expenseType_TextField");
        kdtEntrys_expenseType_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_expenseType_CellEditor = new KDTDefaultCellEditor(kdtEntrys_expenseType_TextField);
        this.kdtEntrys.getColumn("expenseType").setEditor(kdtEntrys_expenseType_CellEditor);
        KDTextField kdtEntrys_payObj_TextField = new KDTextField();
        kdtEntrys_payObj_TextField.setName("kdtEntrys_payObj_TextField");
        kdtEntrys_payObj_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_payObj_CellEditor = new KDTDefaultCellEditor(kdtEntrys_payObj_TextField);
        this.kdtEntrys.getColumn("payObj").setEditor(kdtEntrys_payObj_CellEditor);
        KDDatePicker kdtEntrys_payDate_DatePicker = new KDDatePicker();
        kdtEntrys_payDate_DatePicker.setName("kdtEntrys_payDate_DatePicker");
        kdtEntrys_payDate_DatePicker.setVisible(true);
        kdtEntrys_payDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_payDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_payDate_DatePicker);
        this.kdtEntrys.getColumn("payDate").setEditor(kdtEntrys_payDate_CellEditor);
        KDFormattedTextField kdtEntrys_amount_TextField = new KDFormattedTextField();
        kdtEntrys_amount_TextField.setName("kdtEntrys_amount_TextField");
        kdtEntrys_amount_TextField.setVisible(true);
        kdtEntrys_amount_TextField.setEditable(true);
        kdtEntrys_amount_TextField.setHorizontalAlignment(2);
        kdtEntrys_amount_TextField.setDataType(1);
        	kdtEntrys_amount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_amount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_amount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_amount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_amount_TextField);
        this.kdtEntrys.getColumn("amount").setEditor(kdtEntrys_amount_CellEditor);
        KDTextField kdtEntrys_settlement_TextField = new KDTextField();
        kdtEntrys_settlement_TextField.setName("kdtEntrys_settlement_TextField");
        kdtEntrys_settlement_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_settlement_CellEditor = new KDTDefaultCellEditor(kdtEntrys_settlement_TextField);
        this.kdtEntrys.getColumn("settlement").setEditor(kdtEntrys_settlement_CellEditor);
        final KDBizPromptBox kdtEntrys_bankOur_PromptBox = new KDBizPromptBox();
        kdtEntrys_bankOur_PromptBox.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7BankQuery");
        kdtEntrys_bankOur_PromptBox.setVisible(true);
        kdtEntrys_bankOur_PromptBox.setEditable(true);
        kdtEntrys_bankOur_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_bankOur_PromptBox.setEditFormat("$number$");
        kdtEntrys_bankOur_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_bankOur_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bankOur_PromptBox);
        this.kdtEntrys.getColumn("bankOur").setEditor(kdtEntrys_bankOur_CellEditor);
        ObjectValueRender kdtEntrys_bankOur_OVR = new ObjectValueRender();
        kdtEntrys_bankOur_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("bankOur").setRenderer(kdtEntrys_bankOur_OVR);
        final KDBizPromptBox kdtEntrys_accountOur_PromptBox = new KDBizPromptBox();
        kdtEntrys_accountOur_PromptBox.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7AccountBankQuery");
        kdtEntrys_accountOur_PromptBox.setVisible(true);
        kdtEntrys_accountOur_PromptBox.setEditable(true);
        kdtEntrys_accountOur_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_accountOur_PromptBox.setEditFormat("$number$");
        kdtEntrys_accountOur_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_accountOur_CellEditor = new KDTDefaultCellEditor(kdtEntrys_accountOur_PromptBox);
        this.kdtEntrys.getColumn("accountOur").setEditor(kdtEntrys_accountOur_CellEditor);
        ObjectValueRender kdtEntrys_accountOur_OVR = new ObjectValueRender();
        kdtEntrys_accountOur_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("accountOur").setRenderer(kdtEntrys_accountOur_OVR);
        KDTextField kdtEntrys_accountNumOur_TextField = new KDTextField();
        kdtEntrys_accountNumOur_TextField.setName("kdtEntrys_accountNumOur_TextField");
        kdtEntrys_accountNumOur_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_accountNumOur_CellEditor = new KDTDefaultCellEditor(kdtEntrys_accountNumOur_TextField);
        this.kdtEntrys.getColumn("accountNumOur").setEditor(kdtEntrys_accountNumOur_CellEditor);
        final KDBizPromptBox kdtEntrys_bankOpposite_PromptBox = new KDBizPromptBox();
        kdtEntrys_bankOpposite_PromptBox.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7BankQuery");
        kdtEntrys_bankOpposite_PromptBox.setVisible(true);
        kdtEntrys_bankOpposite_PromptBox.setEditable(true);
        kdtEntrys_bankOpposite_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_bankOpposite_PromptBox.setEditFormat("$number$");
        kdtEntrys_bankOpposite_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_bankOpposite_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bankOpposite_PromptBox);
        this.kdtEntrys.getColumn("bankOpposite").setEditor(kdtEntrys_bankOpposite_CellEditor);
        ObjectValueRender kdtEntrys_bankOpposite_OVR = new ObjectValueRender();
        kdtEntrys_bankOpposite_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("bankOpposite").setRenderer(kdtEntrys_bankOpposite_OVR);
        final KDBizPromptBox kdtEntrys_accountOpposite_PromptBox = new KDBizPromptBox();
        kdtEntrys_accountOpposite_PromptBox.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7AccountBankQuery");
        kdtEntrys_accountOpposite_PromptBox.setVisible(true);
        kdtEntrys_accountOpposite_PromptBox.setEditable(true);
        kdtEntrys_accountOpposite_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_accountOpposite_PromptBox.setEditFormat("$number$");
        kdtEntrys_accountOpposite_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_accountOpposite_CellEditor = new KDTDefaultCellEditor(kdtEntrys_accountOpposite_PromptBox);
        this.kdtEntrys.getColumn("accountOpposite").setEditor(kdtEntrys_accountOpposite_CellEditor);
        ObjectValueRender kdtEntrys_accountOpposite_OVR = new ObjectValueRender();
        kdtEntrys_accountOpposite_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("accountOpposite").setRenderer(kdtEntrys_accountOpposite_OVR);
        KDTextField kdtEntrys_accountNumOpposite_TextField = new KDTextField();
        kdtEntrys_accountNumOpposite_TextField.setName("kdtEntrys_accountNumOpposite_TextField");
        kdtEntrys_accountNumOpposite_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_accountNumOpposite_CellEditor = new KDTDefaultCellEditor(kdtEntrys_accountNumOpposite_TextField);
        this.kdtEntrys.getColumn("accountNumOpposite").setEditor(kdtEntrys_accountNumOpposite_CellEditor);
        KDTextField kdtEntrys_entryID_TextField = new KDTextField();
        kdtEntrys_entryID_TextField.setName("kdtEntrys_entryID_TextField");
        kdtEntrys_entryID_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_entryID_CellEditor = new KDTDefaultCellEditor(kdtEntrys_entryID_TextField);
        this.kdtEntrys.getColumn("entryID").setEditor(kdtEntrys_entryID_CellEditor);
        KDTextField kdtEntrys_bankOurTxt_TextField = new KDTextField();
        kdtEntrys_bankOurTxt_TextField.setName("kdtEntrys_bankOurTxt_TextField");
        kdtEntrys_bankOurTxt_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_bankOurTxt_CellEditor = new KDTDefaultCellEditor(kdtEntrys_bankOurTxt_TextField);
        this.kdtEntrys.getColumn("bankOurTxt").setEditor(kdtEntrys_bankOurTxt_CellEditor);
        // contbank		
        this.contbank.setBoundLabelText(resHelper.getString("contbank.boundLabelText"));		
        this.contbank.setBoundLabelLength(100);		
        this.contbank.setBoundLabelUnderline(true);		
        this.contbank.setVisible(true);
        // contdataSouce		
        this.contdataSouce.setBoundLabelText(resHelper.getString("contdataSouce.boundLabelText"));		
        this.contdataSouce.setBoundLabelLength(100);		
        this.contdataSouce.setBoundLabelUnderline(true);		
        this.contdataSouce.setVisible(true);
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
        // expenseKind		
        this.expenseKind.setVisible(true);		
        this.expenseKind.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.ExpenseKindEnum").toArray());		
        this.expenseKind.setRequired(false);
        // prmtbank		
        this.prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.BankQuery");		
        this.prmtbank.setVisible(true);		
        this.prmtbank.setEditable(true);		
        this.prmtbank.setDisplayFormat("$name$");		
        this.prmtbank.setEditFormat("$number$");		
        this.prmtbank.setCommitFormat("$number$");		
        this.prmtbank.setRequired(false);
        // dataSouce		
        this.dataSouce.setVisible(true);		
        this.dataSouce.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.DataSouceEnum").toArray());		
        this.dataSouce.setRequired(false);		
        this.dataSouce.setEnabled(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtcontractNum,isSameIndustry,isPledge,isBail,prmtperiod,prmtcompany,pkperiodDate,loanType,txterrorMsg4Voucher,expenseKind,prmtbank,dataSouce}));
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
        contCreator.setBounds(new Rectangle(15, 123, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(15, 123, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contCreateTime.setBounds(new Rectangle(15, 145, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(15, 145, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateUser.setBounds(new Rectangle(354, 123, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(354, 123, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateTime.setBounds(new Rectangle(354, 145, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(354, 145, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contNumber.setBounds(new Rectangle(15, 101, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(15, 101, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(354, 101, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(354, 101, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(683, 101, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(683, 101, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contAuditor.setBounds(new Rectangle(683, 123, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(683, 123, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcontractNum.setBounds(new Rectangle(15, 13, 270, 19));
        this.add(contcontractNum, new KDLayout.Constraints(15, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisSameIndustry.setBounds(new Rectangle(354, 13, 270, 19));
        this.add(contisSameIndustry, new KDLayout.Constraints(354, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contisPledge.setBounds(new Rectangle(683, 13, 270, 19));
        this.add(contisPledge, new KDLayout.Constraints(683, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contisBail.setBounds(new Rectangle(15, 35, 270, 19));
        this.add(contisBail, new KDLayout.Constraints(15, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contperiod.setBounds(new Rectangle(683, 35, 270, 19));
        this.add(contperiod, new KDLayout.Constraints(683, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcompany.setBounds(new Rectangle(354, 35, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(354, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contperiodDate.setBounds(new Rectangle(15, 57, 270, 19));
        this.add(contperiodDate, new KDLayout.Constraints(15, 57, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contloanType.setBounds(new Rectangle(354, 57, 270, 19));
        this.add(contloanType, new KDLayout.Constraints(354, 57, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conterrorMsg4Voucher.setBounds(new Rectangle(683, 57, 270, 19));
        this.add(conterrorMsg4Voucher, new KDLayout.Constraints(683, 57, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contexpenseKind.setBounds(new Rectangle(15, 79, 270, 19));
        this.add(contexpenseKind, new KDLayout.Constraints(15, 79, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kdtEntrys.setBounds(new Rectangle(12, 167, 942, 170));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.gl.cf.PaymentRFEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, new KDLayout.Constraints(12, 167, 942, 170, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        contbank.setBounds(new Rectangle(354, 79, 270, 19));
        this.add(contbank, new KDLayout.Constraints(354, 79, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdataSouce.setBounds(new Rectangle(683, 79, 270, 19));
        this.add(contdataSouce, new KDLayout.Constraints(683, 79, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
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
        //contexpenseKind
        contexpenseKind.setBoundEditor(expenseKind);
        //contbank
        contbank.setBoundEditor(prmtbank);
        //contdataSouce
        contdataSouce.setBoundEditor(dataSouce);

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
		dataBinder.registerBinding("Entrys.seq", int.class, this.kdtEntrys, "seq.text");
		dataBinder.registerBinding("Entrys", com.kingdee.eas.custom.gl.cf.PaymentRFEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("Entrys.payNo", String.class, this.kdtEntrys, "payNo.text");
		dataBinder.registerBinding("Entrys.expenseType", String.class, this.kdtEntrys, "expenseType.text");
		dataBinder.registerBinding("Entrys.payObj", String.class, this.kdtEntrys, "payObj.text");
		dataBinder.registerBinding("Entrys.payDate", java.util.Date.class, this.kdtEntrys, "payDate.text");
		dataBinder.registerBinding("Entrys.amount", java.math.BigDecimal.class, this.kdtEntrys, "amount.text");
		dataBinder.registerBinding("Entrys.settlement", String.class, this.kdtEntrys, "settlement.text");
		dataBinder.registerBinding("Entrys.bankOur", java.lang.Object.class, this.kdtEntrys, "bankOur.text");
		dataBinder.registerBinding("Entrys.accountOur", java.lang.Object.class, this.kdtEntrys, "accountOur.text");
		dataBinder.registerBinding("Entrys.accountNumOur", String.class, this.kdtEntrys, "accountNumOur.text");
		dataBinder.registerBinding("Entrys.bankOpposite", java.lang.Object.class, this.kdtEntrys, "bankOpposite.text");
		dataBinder.registerBinding("Entrys.accountOpposite", java.lang.Object.class, this.kdtEntrys, "accountOpposite.text");
		dataBinder.registerBinding("Entrys.accountNumOpposite", String.class, this.kdtEntrys, "accountNumOpposite.text");
		dataBinder.registerBinding("Entrys.entryID", String.class, this.kdtEntrys, "entryID.text");
		dataBinder.registerBinding("Entrys.bankOurTxt", String.class, this.kdtEntrys, "bankOurTxt.text");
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
		dataBinder.registerBinding("period", com.kingdee.eas.basedata.assistant.PeriodInfo.class, this.prmtperiod, "data");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("periodDate", java.util.Date.class, this.pkperiodDate, "value");
		dataBinder.registerBinding("loanType", com.kingdee.eas.custom.gl.cf.LoanTypeEnum.class, this.loanType, "selectedItem");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");
		dataBinder.registerBinding("expenseKind", com.kingdee.eas.custom.gl.cf.ExpenseKindEnum.class, this.expenseKind, "selectedItem");
		dataBinder.registerBinding("bank", com.kingdee.eas.basedata.assistant.BankInfo.class, this.prmtbank, "data");
		dataBinder.registerBinding("dataSouce", com.kingdee.eas.custom.gl.cf.DataSouceEnum.class, this.dataSouce, "selectedItem");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.gl.cf.app.PaymentRFEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.gl.cf.PaymentRFInfo)ov;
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
		getValidateHelper().registerBindProperty("Entrys.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.payNo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.expenseType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.payObj", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.payDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.amount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.settlement", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.bankOur", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.accountOur", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.accountNumOur", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.bankOpposite", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.accountOpposite", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.accountNumOpposite", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.entryID", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entrys.bankOurTxt", ValidateHelper.ON_SAVE);    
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
		getValidateHelper().registerBindProperty("period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("periodDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("loanType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("errorMsg4Voucher", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("expenseKind", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("dataSouce", ValidateHelper.ON_SAVE);    		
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
    	sic.add(new SelectorItemInfo("Entrys.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("Entrys.payNo"));
    	sic.add(new SelectorItemInfo("Entrys.expenseType"));
    	sic.add(new SelectorItemInfo("Entrys.payObj"));
    	sic.add(new SelectorItemInfo("Entrys.payDate"));
    	sic.add(new SelectorItemInfo("Entrys.amount"));
    	sic.add(new SelectorItemInfo("Entrys.settlement"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entrys.bankOur.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("Entrys.bankOur.id"));
			sic.add(new SelectorItemInfo("Entrys.bankOur.name"));
        	sic.add(new SelectorItemInfo("Entrys.bankOur.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entrys.accountOur.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("Entrys.accountOur.id"));
			sic.add(new SelectorItemInfo("Entrys.accountOur.name"));
        	sic.add(new SelectorItemInfo("Entrys.accountOur.number"));
		}
    	sic.add(new SelectorItemInfo("Entrys.accountNumOur"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entrys.bankOpposite.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("Entrys.bankOpposite.id"));
			sic.add(new SelectorItemInfo("Entrys.bankOpposite.name"));
        	sic.add(new SelectorItemInfo("Entrys.bankOpposite.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entrys.accountOpposite.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("Entrys.accountOpposite.id"));
			sic.add(new SelectorItemInfo("Entrys.accountOpposite.name"));
        	sic.add(new SelectorItemInfo("Entrys.accountOpposite.number"));
		}
    	sic.add(new SelectorItemInfo("Entrys.accountNumOpposite"));
    	sic.add(new SelectorItemInfo("Entrys.entryID"));
    	sic.add(new SelectorItemInfo("Entrys.bankOurTxt"));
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
        sic.add(new SelectorItemInfo("expenseKind"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bank.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bank.id"));
        	sic.add(new SelectorItemInfo("bank.number"));
        	sic.add(new SelectorItemInfo("bank.name"));
		}
        sic.add(new SelectorItemInfo("dataSouce"));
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
        return new MetaDataPK("com.kingdee.eas.custom.gl.cf.client", "PaymentRFEditUI");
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
        return com.kingdee.eas.custom.gl.cf.client.PaymentRFEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.gl.cf.PaymentRFFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.gl.cf.PaymentRFInfo objectValue = new com.kingdee.eas.custom.gl.cf.PaymentRFInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/gl/cf/PaymentRF";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.gl.cf.app.PaymentRFQuery");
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
		vo.put("isSameIndustry","0");
vo.put("isPledge","0");
vo.put("isBail","0");
vo.put("loanType","0");
vo.put("expenseKind","0");
vo.put("dataSouce","0");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}