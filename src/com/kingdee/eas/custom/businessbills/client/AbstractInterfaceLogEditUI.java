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
public abstract class AbstractInterfaceLogEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractInterfaceLogEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbillType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorType;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisSuccess;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisPartSuccess;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contjson;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorReason;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisTest;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisRedo;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizTypeEnum;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrevDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteleasingCode;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contmainNumber;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisSub;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizSys;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtbizType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtbillType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorType;
    protected com.kingdee.bos.ctrl.swing.KDScrollPane scrollPanejson;
    protected com.kingdee.bos.ctrl.swing.KDTextArea txtjson;
    protected com.kingdee.bos.ctrl.swing.KDScrollPane scrollPaneerrorReason;
    protected com.kingdee.bos.ctrl.swing.KDTextArea txterrorReason;
    protected com.kingdee.bos.ctrl.swing.KDComboBox bizTypeEnum;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkrevDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteleasingCode;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtmainNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizSys;
    protected com.kingdee.eas.custom.businessbills.InterfaceLogInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractInterfaceLogEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractInterfaceLogEditUI.class.getName());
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
        this.contbizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbillType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisSuccess = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisPartSuccess = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contjson = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorReason = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisTest = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisRedo = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contbizTypeEnum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdtEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.contrevDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteleasingCode = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contmainNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisSub = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contbizSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtbizType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtbillType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txterrorType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.scrollPanejson = new com.kingdee.bos.ctrl.swing.KDScrollPane();
        this.txtjson = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.scrollPaneerrorReason = new com.kingdee.bos.ctrl.swing.KDScrollPane();
        this.txterrorReason = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.bizTypeEnum = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.pkrevDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txteleasingCode = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtmainNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtbizSys = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.contbizType.setName("contbizType");
        this.contbillType.setName("contbillType");
        this.conterrorType.setName("conterrorType");
        this.chkisSuccess.setName("chkisSuccess");
        this.chkisPartSuccess.setName("chkisPartSuccess");
        this.contjson.setName("contjson");
        this.conterrorReason.setName("conterrorReason");
        this.chkisTest.setName("chkisTest");
        this.chkisRedo.setName("chkisRedo");
        this.contbizTypeEnum.setName("contbizTypeEnum");
        this.kdtEntry.setName("kdtEntry");
        this.contrevDate.setName("contrevDate");
        this.conteleasingCode.setName("conteleasingCode");
        this.contmainNumber.setName("contmainNumber");
        this.chkisSub.setName("chkisSub");
        this.contbizSys.setName("contbizSys");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.txtbizType.setName("txtbizType");
        this.txtbillType.setName("txtbillType");
        this.txterrorType.setName("txterrorType");
        this.scrollPanejson.setName("scrollPanejson");
        this.txtjson.setName("txtjson");
        this.scrollPaneerrorReason.setName("scrollPaneerrorReason");
        this.txterrorReason.setName("txterrorReason");
        this.bizTypeEnum.setName("bizTypeEnum");
        this.pkrevDate.setName("pkrevDate");
        this.txteleasingCode.setName("txteleasingCode");
        this.txtmainNumber.setName("txtmainNumber");
        this.prmtbizSys.setName("prmtbizSys");
        // CoreUI		
        this.menuBar.setEnabled(false);		
        this.btnPageSetup.setEnabled(false);		
        this.btnCloud.setEnabled(false);		
        this.btnXunTong.setEnabled(false);		
        this.btnAddNew.setEnabled(false);		
        this.btnAddNew.setVisible(false);		
        this.btnSubmit.setText(resHelper.getString("btnSubmit.text"));		
        this.btnCopy.setEnabled(false);		
        this.btnCopy.setVisible(false);		
        this.btnPrint.setEnabled(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setEnabled(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemSubmit.setToolTipText(resHelper.getString("menuItemSubmit.toolTipText"));		
        this.menuItemPrint.setVisible(false);		
        this.menuItemPrint.setEnabled(false);		
        this.menuItemPrintPreview.setVisible(false);		
        this.menuItemPrintPreview.setEnabled(false);		
        this.btnAttachment.setEnabled(false);		
        this.btnAttachment.setVisible(false);		
        this.MenuItemAttachment.setEnabled(false);		
        this.MenuItemAttachment.setVisible(false);		
        this.btnTraceUp.setVisible(false);		
        this.btnTraceUp.setEnabled(false);		
        this.btnTraceDown.setVisible(false);		
        this.btnTraceDown.setEnabled(false);		
        this.btnWorkFlowG.setEnabled(false);		
        this.btnWorkFlowG.setVisible(false);		
        this.btnCreateFrom.setEnabled(false);		
        this.btnCreateFrom.setVisible(false);		
        this.btnCreateTo.setEnabled(false);		
        this.btnAddLine.setVisible(false);		
        this.btnAddLine.setEnabled(false);		
        this.btnCopyLine.setVisible(false);		
        this.btnCopyLine.setEnabled(false);		
        this.btnInsertLine.setVisible(false);		
        this.btnInsertLine.setEnabled(false);		
        this.btnRemoveLine.setVisible(false);		
        this.btnVoucher.setEnabled(false);		
        this.btnDelVoucher.setEnabled(false);		
        this.btnAuditResult.setVisible(false);		
        this.btnAuditResult.setEnabled(false);		
        this.btnMultiapprove.setEnabled(false);		
        this.btnMultiapprove.setVisible(false);		
        this.btnNextPerson.setEnabled(false);		
        this.btnNextPerson.setVisible(false);		
        this.separator1.setVisible(false);		
        this.menuItemCreateFrom.setEnabled(false);		
        this.menuItemCreateFrom.setVisible(false);		
        this.menuItemCreateTo.setEnabled(false);		
        this.menuItemCopyFrom.setEnabled(false);		
        this.menuItemCopyFrom.setVisible(false);		
        this.separator3.setVisible(false);		
        this.menuItemTraceUp.setVisible(false);		
        this.menuItemTraceDown.setVisible(false);		
        this.MenuItemVoucher.setEnabled(false);		
        this.menuTable1.setVisible(false);		
        this.menuTable1.setEnabled(false);		
        this.menuItemAddLine.setVisible(false);		
        this.menuItemCopyLine.setVisible(false);		
        this.menuItemInsertLine.setVisible(false);		
        this.menuItemRemoveLine.setVisible(false);		
        this.menuWorkflow.setEnabled(false);		
        this.menuWorkflow.setVisible(false);		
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
        this.contBizDate.setVisible(true);
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);		
        this.contAuditor.setVisible(false);
        // contbizType		
        this.contbizType.setBoundLabelText(resHelper.getString("contbizType.boundLabelText"));		
        this.contbizType.setBoundLabelLength(100);		
        this.contbizType.setBoundLabelUnderline(true);		
        this.contbizType.setVisible(false);		
        this.contbizType.setEnabled(false);
        // contbillType		
        this.contbillType.setBoundLabelText(resHelper.getString("contbillType.boundLabelText"));		
        this.contbillType.setBoundLabelLength(100);		
        this.contbillType.setBoundLabelUnderline(true);		
        this.contbillType.setVisible(true);
        // conterrorType		
        this.conterrorType.setBoundLabelText(resHelper.getString("conterrorType.boundLabelText"));		
        this.conterrorType.setBoundLabelLength(100);		
        this.conterrorType.setBoundLabelUnderline(true);		
        this.conterrorType.setVisible(true);
        // chkisSuccess		
        this.chkisSuccess.setText(resHelper.getString("chkisSuccess.text"));		
        this.chkisSuccess.setHorizontalAlignment(2);
        // chkisPartSuccess		
        this.chkisPartSuccess.setText(resHelper.getString("chkisPartSuccess.text"));		
        this.chkisPartSuccess.setHorizontalAlignment(2);
        // contjson		
        this.contjson.setBoundLabelText(resHelper.getString("contjson.boundLabelText"));		
        this.contjson.setBoundLabelLength(100);		
        this.contjson.setBoundLabelUnderline(true);		
        this.contjson.setVisible(true);
        // conterrorReason		
        this.conterrorReason.setBoundLabelText(resHelper.getString("conterrorReason.boundLabelText"));		
        this.conterrorReason.setBoundLabelLength(100);		
        this.conterrorReason.setBoundLabelUnderline(true);		
        this.conterrorReason.setVisible(true);
        // chkisTest		
        this.chkisTest.setText(resHelper.getString("chkisTest.text"));		
        this.chkisTest.setHorizontalAlignment(2);
        // chkisRedo		
        this.chkisRedo.setText(resHelper.getString("chkisRedo.text"));		
        this.chkisRedo.setHorizontalAlignment(2);
        // contbizTypeEnum		
        this.contbizTypeEnum.setBoundLabelText(resHelper.getString("contbizTypeEnum.boundLabelText"));		
        this.contbizTypeEnum.setBoundLabelLength(100);		
        this.contbizTypeEnum.setBoundLabelUnderline(true);		
        this.contbizTypeEnum.setVisible(true);
        // kdtEntry
		String kdtEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol1\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"date\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"bizEvent\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"fiEvent\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"contractNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"customer\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"costType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"amount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"remark\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"spare1\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"businessScenario\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"interfaceType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"bankCash\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{date}</t:Cell><t:Cell>$Resource{bizEvent}</t:Cell><t:Cell>$Resource{fiEvent}</t:Cell><t:Cell>$Resource{contractNumber}</t:Cell><t:Cell>$Resource{customer}</t:Cell><t:Cell>$Resource{costType}</t:Cell><t:Cell>$Resource{amount}</t:Cell><t:Cell>$Resource{remark}</t:Cell><t:Cell>$Resource{spare1}</t:Cell><t:Cell>$Resource{businessScenario}</t:Cell><t:Cell>$Resource{interfaceType}</t:Cell><t:Cell>$Resource{bankCash}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntry.setFormatXml(resHelper.translateString("kdtEntry",kdtEntryStrXML));

                this.kdtEntry.putBindContents("editData",new String[] {"seq","date","bizEvent","fiEvent","contractNumber","customer","costType","amount","remark","spare1","businessScenario","interfaceType","bankCash"});


        this.kdtEntry.checkParsed();
        KDDatePicker kdtEntry_date_DatePicker = new KDDatePicker();
        kdtEntry_date_DatePicker.setName("kdtEntry_date_DatePicker");
        kdtEntry_date_DatePicker.setVisible(true);
        kdtEntry_date_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntry_date_CellEditor = new KDTDefaultCellEditor(kdtEntry_date_DatePicker);
        this.kdtEntry.getColumn("date").setEditor(kdtEntry_date_CellEditor);
        KDTextField kdtEntry_bizEvent_TextField = new KDTextField();
        kdtEntry_bizEvent_TextField.setName("kdtEntry_bizEvent_TextField");
        kdtEntry_bizEvent_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry_bizEvent_CellEditor = new KDTDefaultCellEditor(kdtEntry_bizEvent_TextField);
        this.kdtEntry.getColumn("bizEvent").setEditor(kdtEntry_bizEvent_CellEditor);
        KDTextField kdtEntry_fiEvent_TextField = new KDTextField();
        kdtEntry_fiEvent_TextField.setName("kdtEntry_fiEvent_TextField");
        kdtEntry_fiEvent_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry_fiEvent_CellEditor = new KDTDefaultCellEditor(kdtEntry_fiEvent_TextField);
        this.kdtEntry.getColumn("fiEvent").setEditor(kdtEntry_fiEvent_CellEditor);
        KDTextField kdtEntry_contractNumber_TextField = new KDTextField();
        kdtEntry_contractNumber_TextField.setName("kdtEntry_contractNumber_TextField");
        kdtEntry_contractNumber_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry_contractNumber_CellEditor = new KDTDefaultCellEditor(kdtEntry_contractNumber_TextField);
        this.kdtEntry.getColumn("contractNumber").setEditor(kdtEntry_contractNumber_CellEditor);
        KDTextField kdtEntry_customer_TextField = new KDTextField();
        kdtEntry_customer_TextField.setName("kdtEntry_customer_TextField");
        kdtEntry_customer_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry_customer_CellEditor = new KDTDefaultCellEditor(kdtEntry_customer_TextField);
        this.kdtEntry.getColumn("customer").setEditor(kdtEntry_customer_CellEditor);
        KDTextField kdtEntry_costType_TextField = new KDTextField();
        kdtEntry_costType_TextField.setName("kdtEntry_costType_TextField");
        kdtEntry_costType_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry_costType_CellEditor = new KDTDefaultCellEditor(kdtEntry_costType_TextField);
        this.kdtEntry.getColumn("costType").setEditor(kdtEntry_costType_CellEditor);
        KDFormattedTextField kdtEntry_amount_TextField = new KDFormattedTextField();
        kdtEntry_amount_TextField.setName("kdtEntry_amount_TextField");
        kdtEntry_amount_TextField.setVisible(true);
        kdtEntry_amount_TextField.setEditable(true);
        kdtEntry_amount_TextField.setHorizontalAlignment(2);
        kdtEntry_amount_TextField.setDataType(1);
        	kdtEntry_amount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntry_amount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntry_amount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntry_amount_CellEditor = new KDTDefaultCellEditor(kdtEntry_amount_TextField);
        this.kdtEntry.getColumn("amount").setEditor(kdtEntry_amount_CellEditor);
        KDTextField kdtEntry_remark_TextField = new KDTextField();
        kdtEntry_remark_TextField.setName("kdtEntry_remark_TextField");
        kdtEntry_remark_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry_remark_CellEditor = new KDTDefaultCellEditor(kdtEntry_remark_TextField);
        this.kdtEntry.getColumn("remark").setEditor(kdtEntry_remark_CellEditor);
        KDTextField kdtEntry_spare1_TextField = new KDTextField();
        kdtEntry_spare1_TextField.setName("kdtEntry_spare1_TextField");
        kdtEntry_spare1_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry_spare1_CellEditor = new KDTDefaultCellEditor(kdtEntry_spare1_TextField);
        this.kdtEntry.getColumn("spare1").setEditor(kdtEntry_spare1_CellEditor);
        KDComboBox kdtEntry_businessScenario_ComboBox = new KDComboBox();
        kdtEntry_businessScenario_ComboBox.setName("kdtEntry_businessScenario_ComboBox");
        kdtEntry_businessScenario_ComboBox.setVisible(true);
        kdtEntry_businessScenario_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.BusinessScenariosEnum").toArray());
        KDTDefaultCellEditor kdtEntry_businessScenario_CellEditor = new KDTDefaultCellEditor(kdtEntry_businessScenario_ComboBox);
        this.kdtEntry.getColumn("businessScenario").setEditor(kdtEntry_businessScenario_CellEditor);
        KDComboBox kdtEntry_interfaceType_ComboBox = new KDComboBox();
        kdtEntry_interfaceType_ComboBox.setName("kdtEntry_interfaceType_ComboBox");
        kdtEntry_interfaceType_ComboBox.setVisible(true);
        kdtEntry_interfaceType_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.interfaceType").toArray());
        KDTDefaultCellEditor kdtEntry_interfaceType_CellEditor = new KDTDefaultCellEditor(kdtEntry_interfaceType_ComboBox);
        this.kdtEntry.getColumn("interfaceType").setEditor(kdtEntry_interfaceType_CellEditor);
        KDTextField kdtEntry_bankCash_TextField = new KDTextField();
        kdtEntry_bankCash_TextField.setName("kdtEntry_bankCash_TextField");
        kdtEntry_bankCash_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry_bankCash_CellEditor = new KDTDefaultCellEditor(kdtEntry_bankCash_TextField);
        this.kdtEntry.getColumn("bankCash").setEditor(kdtEntry_bankCash_CellEditor);
        // contrevDate		
        this.contrevDate.setBoundLabelText(resHelper.getString("contrevDate.boundLabelText"));		
        this.contrevDate.setBoundLabelLength(100);		
        this.contrevDate.setBoundLabelUnderline(true);		
        this.contrevDate.setVisible(true);
        // conteleasingCode		
        this.conteleasingCode.setBoundLabelText(resHelper.getString("conteleasingCode.boundLabelText"));		
        this.conteleasingCode.setBoundLabelLength(100);		
        this.conteleasingCode.setBoundLabelUnderline(true);		
        this.conteleasingCode.setVisible(true);
        // contmainNumber		
        this.contmainNumber.setBoundLabelText(resHelper.getString("contmainNumber.boundLabelText"));		
        this.contmainNumber.setBoundLabelLength(100);		
        this.contmainNumber.setBoundLabelUnderline(true);		
        this.contmainNumber.setVisible(true);
        // chkisSub		
        this.chkisSub.setText(resHelper.getString("chkisSub.text"));		
        this.chkisSub.setVisible(true);		
        this.chkisSub.setHorizontalAlignment(2);		
        this.chkisSub.setEnabled(false);
        // contbizSys		
        this.contbizSys.setBoundLabelText(resHelper.getString("contbizSys.boundLabelText"));		
        this.contbizSys.setBoundLabelLength(100);		
        this.contbizSys.setBoundLabelUnderline(true);		
        this.contbizSys.setVisible(true);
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
        this.pkBizDate.setEnabled(true);
        // txtDescription		
        this.txtDescription.setMaxLength(80);
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);		
        this.prmtAuditor.setVisible(false);
        // txtbizType		
        this.txtbizType.setHorizontalAlignment(2);		
        this.txtbizType.setMaxLength(100);		
        this.txtbizType.setRequired(false);		
        this.txtbizType.setVisible(false);		
        this.txtbizType.setEnabled(false);
        // txtbillType		
        this.txtbillType.setHorizontalAlignment(2);		
        this.txtbillType.setMaxLength(100);		
        this.txtbillType.setRequired(false);
        // txterrorType		
        this.txterrorType.setHorizontalAlignment(2);		
        this.txterrorType.setMaxLength(100);		
        this.txterrorType.setRequired(false);
        // scrollPanejson
        // txtjson		
        this.txtjson.setRequired(false);		
        this.txtjson.setMaxLength(20000);
        // scrollPaneerrorReason
        // txterrorReason		
        this.txterrorReason.setRequired(false);		
        this.txterrorReason.setMaxLength(8000);
        // bizTypeEnum		
        this.bizTypeEnum.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.interfaceType").toArray());		
        this.bizTypeEnum.setRequired(false);
        // pkrevDate		
        this.pkrevDate.setVisible(true);		
        this.pkrevDate.setRequired(false);		
        this.pkrevDate.setEnabled(false);
        // txteleasingCode		
        this.txteleasingCode.setVisible(true);		
        this.txteleasingCode.setHorizontalAlignment(2);		
        this.txteleasingCode.setMaxLength(100);		
        this.txteleasingCode.setRequired(false);
        // txtmainNumber		
        this.txtmainNumber.setVisible(true);		
        this.txtmainNumber.setHorizontalAlignment(2);		
        this.txtmainNumber.setMaxLength(100);		
        this.txtmainNumber.setRequired(false);		
        this.txtmainNumber.setEnabled(false);
        // prmtbizSys		
        this.prmtbizSys.setQueryInfo("com.kingdee.eas.custom.gl.bizupdate.basedata.app.SourceSysQuery");		
        this.prmtbizSys.setVisible(true);		
        this.prmtbizSys.setEditable(true);		
        this.prmtbizSys.setDisplayFormat("$name$");		
        this.prmtbizSys.setEditFormat("$number$");		
        this.prmtbizSys.setCommitFormat("$number$");		
        this.prmtbizSys.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {chkisTest,txtNumber,pkBizDate,txtDescription,prmtAuditor,prmtCreator,kDDateCreateTime,prmtLastUpdateUser,kDDateLastUpdateTime,txtbillType,txtbizType,txterrorReason,bizTypeEnum,txterrorType,chkisSuccess,chkisPartSuccess,txtjson,chkisRedo,pkrevDate,txteleasingCode,txtmainNumber,chkisSub,prmtbizSys}));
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
        this.setBounds(new Rectangle(0, 0, 1013, 500));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1013, 500));
        contCreator.setBounds(new Rectangle(331, 527, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(331, 527, 270, 19, 0));
        contCreateTime.setBounds(new Rectangle(730, 524, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(730, 524, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(322, 559, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(322, 559, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(730, 555, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(730, 555, 270, 19, 0));
        contNumber.setBounds(new Rectangle(20, 23, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(20, 23, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizDate.setBounds(new Rectangle(359, 84, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(359, 84, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(359, 23, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(359, 23, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contAuditor.setBounds(new Rectangle(15, 528, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(15, 528, 270, 19, 0));
        contbizType.setBounds(new Rectangle(793, 5, 270, 19));
        this.add(contbizType, new KDLayout.Constraints(793, 5, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbillType.setBounds(new Rectangle(359, 52, 270, 19));
        this.add(contbillType, new KDLayout.Constraints(359, 52, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conterrorType.setBounds(new Rectangle(20, 84, 270, 19));
        this.add(conterrorType, new KDLayout.Constraints(20, 84, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisSuccess.setBounds(new Rectangle(688, 23, 126, 19));
        this.add(chkisSuccess, new KDLayout.Constraints(688, 23, 126, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisPartSuccess.setBounds(new Rectangle(824, 23, 126, 19));
        this.add(chkisPartSuccess, new KDLayout.Constraints(824, 23, 126, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contjson.setBounds(new Rectangle(20, 185, 947, 169));
        this.add(contjson, new KDLayout.Constraints(20, 185, 947, 169, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM_SCALE | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        conterrorReason.setBounds(new Rectangle(20, 368, 948, 116));
        this.add(conterrorReason, new KDLayout.Constraints(20, 368, 948, 116, KDLayout.Constraints.ANCHOR_TOP_SCALE | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        chkisTest.setBounds(new Rectangle(688, 52, 125, 19));
        this.add(chkisTest, new KDLayout.Constraints(688, 52, 125, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisRedo.setBounds(new Rectangle(824, 52, 145, 19));
        this.add(chkisRedo, new KDLayout.Constraints(824, 52, 145, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contbizTypeEnum.setBounds(new Rectangle(20, 52, 270, 19));
        this.add(contbizTypeEnum, new KDLayout.Constraints(20, 52, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kdtEntry.setBounds(new Rectangle(19, 605, 975, 170));
        kdtEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntry,new com.kingdee.eas.custom.businessbills.InterfaceLogEntryInfo(),null,false);
        this.add(kdtEntry_detailPanel, new KDLayout.Constraints(19, 605, 975, 170, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
		kdtEntry_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("businessScenario","1");
vo.put("interfaceType","contractBase");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        contrevDate.setBounds(new Rectangle(688, 84, 270, 19));
        this.add(contrevDate, new KDLayout.Constraints(688, 84, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conteleasingCode.setBounds(new Rectangle(20, 119, 270, 19));
        this.add(conteleasingCode, new KDLayout.Constraints(20, 119, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contmainNumber.setBounds(new Rectangle(359, 119, 270, 19));
        this.add(contmainNumber, new KDLayout.Constraints(359, 119, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisSub.setBounds(new Rectangle(688, 119, 270, 19));
        this.add(chkisSub, new KDLayout.Constraints(688, 119, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contbizSys.setBounds(new Rectangle(20, 153, 270, 19));
        this.add(contbizSys, new KDLayout.Constraints(20, 153, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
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
        //contbizType
        contbizType.setBoundEditor(txtbizType);
        //contbillType
        contbillType.setBoundEditor(txtbillType);
        //conterrorType
        conterrorType.setBoundEditor(txterrorType);
        //contjson
        contjson.setBoundEditor(scrollPanejson);
        //scrollPanejson
        scrollPanejson.getViewport().add(txtjson, null);
        //conterrorReason
        conterrorReason.setBoundEditor(scrollPaneerrorReason);
        //scrollPaneerrorReason
        scrollPaneerrorReason.getViewport().add(txterrorReason, null);
        //contbizTypeEnum
        contbizTypeEnum.setBoundEditor(bizTypeEnum);
        //contrevDate
        contrevDate.setBoundEditor(pkrevDate);
        //conteleasingCode
        conteleasingCode.setBoundEditor(txteleasingCode);
        //contmainNumber
        contmainNumber.setBoundEditor(txtmainNumber);
        //contbizSys
        contbizSys.setBoundEditor(prmtbizSys);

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
		dataBinder.registerBinding("isSuccess", boolean.class, this.chkisSuccess, "selected");
		dataBinder.registerBinding("isPartSuccess", boolean.class, this.chkisPartSuccess, "selected");
		dataBinder.registerBinding("isTest", boolean.class, this.chkisTest, "selected");
		dataBinder.registerBinding("isRedo", boolean.class, this.chkisRedo, "selected");
		dataBinder.registerBinding("Entry.seq", int.class, this.kdtEntry, "seq.text");
		dataBinder.registerBinding("Entry", com.kingdee.eas.custom.businessbills.InterfaceLogEntryInfo.class, this.kdtEntry, "userObject");
		dataBinder.registerBinding("Entry.date", java.util.Date.class, this.kdtEntry, "date.text");
		dataBinder.registerBinding("Entry.bizEvent", String.class, this.kdtEntry, "bizEvent.text");
		dataBinder.registerBinding("Entry.fiEvent", String.class, this.kdtEntry, "fiEvent.text");
		dataBinder.registerBinding("Entry.contractNumber", String.class, this.kdtEntry, "contractNumber.text");
		dataBinder.registerBinding("Entry.customer", String.class, this.kdtEntry, "customer.text");
		dataBinder.registerBinding("Entry.costType", String.class, this.kdtEntry, "costType.text");
		dataBinder.registerBinding("Entry.amount", java.math.BigDecimal.class, this.kdtEntry, "amount.text");
		dataBinder.registerBinding("Entry.remark", String.class, this.kdtEntry, "remark.text");
		dataBinder.registerBinding("Entry.spare1", String.class, this.kdtEntry, "spare1.text");
		dataBinder.registerBinding("Entry.businessScenario", com.kingdee.util.enums.Enum.class, this.kdtEntry, "businessScenario.text");
		dataBinder.registerBinding("Entry.interfaceType", com.kingdee.util.enums.Enum.class, this.kdtEntry, "interfaceType.text");
		dataBinder.registerBinding("Entry.bankCash", String.class, this.kdtEntry, "bankCash.text");
		dataBinder.registerBinding("isSub", boolean.class, this.chkisSub, "selected");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("bizType", String.class, this.txtbizType, "text");
		dataBinder.registerBinding("billType", String.class, this.txtbillType, "text");
		dataBinder.registerBinding("errorType", String.class, this.txterrorType, "text");
		dataBinder.registerBinding("json", String.class, this.txtjson, "text");
		dataBinder.registerBinding("bizTypeEnum", com.kingdee.eas.custom.businessbills.interfaceType.class, this.bizTypeEnum, "selectedItem");
		dataBinder.registerBinding("revDate", java.util.Date.class, this.pkrevDate, "value");
		dataBinder.registerBinding("eleasingCode", String.class, this.txteleasingCode, "text");
		dataBinder.registerBinding("mainNumber", String.class, this.txtmainNumber, "text");
		dataBinder.registerBinding("bizSys", com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo.class, this.prmtbizSys, "data");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.InterfaceLogEditUIHandler";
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
        this.chkisTest.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.businessbills.InterfaceLogInfo)ov;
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
		getValidateHelper().registerBindProperty("isSuccess", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isPartSuccess", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isTest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isRedo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.date", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.bizEvent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.fiEvent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.contractNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.customer", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.amount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.remark", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.spare1", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.businessScenario", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.interfaceType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.bankCash", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isSub", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("billType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("errorType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("json", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizTypeEnum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("revDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("eleasingCode", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("mainNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizSys", ValidateHelper.ON_SAVE);    		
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
        sic.add(new SelectorItemInfo("isSuccess"));
        sic.add(new SelectorItemInfo("isPartSuccess"));
        sic.add(new SelectorItemInfo("isTest"));
        sic.add(new SelectorItemInfo("isRedo"));
    	sic.add(new SelectorItemInfo("Entry.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entry.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("Entry.date"));
    	sic.add(new SelectorItemInfo("Entry.bizEvent"));
    	sic.add(new SelectorItemInfo("Entry.fiEvent"));
    	sic.add(new SelectorItemInfo("Entry.contractNumber"));
    	sic.add(new SelectorItemInfo("Entry.customer"));
    	sic.add(new SelectorItemInfo("Entry.costType"));
    	sic.add(new SelectorItemInfo("Entry.amount"));
    	sic.add(new SelectorItemInfo("Entry.remark"));
    	sic.add(new SelectorItemInfo("Entry.spare1"));
    	sic.add(new SelectorItemInfo("Entry.businessScenario"));
    	sic.add(new SelectorItemInfo("Entry.interfaceType"));
    	sic.add(new SelectorItemInfo("Entry.bankCash"));
        sic.add(new SelectorItemInfo("isSub"));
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
        sic.add(new SelectorItemInfo("bizType"));
        sic.add(new SelectorItemInfo("billType"));
        sic.add(new SelectorItemInfo("errorType"));
        sic.add(new SelectorItemInfo("json"));
        sic.add(new SelectorItemInfo("bizTypeEnum"));
        sic.add(new SelectorItemInfo("revDate"));
        sic.add(new SelectorItemInfo("eleasingCode"));
        sic.add(new SelectorItemInfo("mainNumber"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizSys.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizSys.id"));
        	sic.add(new SelectorItemInfo("bizSys.number"));
        	sic.add(new SelectorItemInfo("bizSys.name"));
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
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "InterfaceLogEditUI");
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
        return com.kingdee.eas.custom.businessbills.client.InterfaceLogEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.InterfaceLogFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.InterfaceLogInfo objectValue = new com.kingdee.eas.custom.businessbills.InterfaceLogInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/InterfaceLog";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.InterfaceLogQuery");
	}
    

    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {
        return kdtEntry;
	}
    /**
     * output applyDefaultValue method
     */
    protected void applyDefaultValue(IObjectValue vo) {        
		vo.put("bizTypeEnum","contractBase");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}