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
public abstract class AbstractActProVoucherEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractActProVoucherEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contevent;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contvoucherDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contvoucherState;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprefabricatedCertMapping;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcreatVoucherUserName;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizType;
    protected com.kingdee.bos.ctrl.swing.KDTextArea txtevent;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkvoucherDate;
    protected com.kingdee.bos.ctrl.swing.KDComboBox voucherState;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtprefabricatedCertMapping;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcreatVoucherUserName;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnToVoid;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnReduction;
    protected com.kingdee.bos.ctrl.swing.KDMenuItem menuToVoid;
    protected com.kingdee.bos.ctrl.swing.KDMenuItem menuReduction;
    protected com.kingdee.eas.custom.businessbills.ActProVoucherInfo editData = null;
    protected ActionToVoid actionToVoid = null;
    protected ActionReduction actionReduction = null;
    /**
     * output class constructor
     */
    public AbstractActProVoucherEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractActProVoucherEditUI.class.getName());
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
        //actionToVoid
        this.actionToVoid = new ActionToVoid(this);
        getActionManager().registerAction("actionToVoid", actionToVoid);
         this.actionToVoid.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionReduction
        this.actionReduction = new ActionReduction(this);
        getActionManager().registerAction("actionReduction", actionReduction);
         this.actionReduction.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.contCreator = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCreateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateUser = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contevent = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contvoucherDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contvoucherState = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprefabricatedCertMapping = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcreatVoucherUserName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtbizType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtevent = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.pkvoucherDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.voucherState = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.prmtprefabricatedCertMapping = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtcreatVoucherUserName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.btnToVoid = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnReduction = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.menuToVoid = new com.kingdee.bos.ctrl.swing.KDMenuItem();
        this.menuReduction = new com.kingdee.bos.ctrl.swing.KDMenuItem();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.kdtEntrys.setName("kdtEntrys");
        this.contcompany.setName("contcompany");
        this.contbizType.setName("contbizType");
        this.contevent.setName("contevent");
        this.contvoucherDate.setName("contvoucherDate");
        this.contvoucherState.setName("contvoucherState");
        this.contprefabricatedCertMapping.setName("contprefabricatedCertMapping");
        this.contcreatVoucherUserName.setName("contcreatVoucherUserName");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.prmtcompany.setName("prmtcompany");
        this.prmtbizType.setName("prmtbizType");
        this.txtevent.setName("txtevent");
        this.pkvoucherDate.setName("pkvoucherDate");
        this.voucherState.setName("voucherState");
        this.prmtprefabricatedCertMapping.setName("prmtprefabricatedCertMapping");
        this.txtcreatVoucherUserName.setName("txtcreatVoucherUserName");
        this.btnToVoid.setName("btnToVoid");
        this.btnReduction.setName("btnReduction");
        this.menuToVoid.setName("menuToVoid");
        this.menuReduction.setName("menuReduction");
        // CoreUI		
        this.btnAddNew.setEnabled(false);		
        this.btnAddNew.setVisible(false);		
        this.btnSubmit.setVisible(false);		
        this.btnSubmit.setEnabled(false);		
        this.btnCopy.setVisible(false);		
        this.btnCopy.setEnabled(false);		
        this.btnRemove.setText(resHelper.getString("btnRemove.text"));		
        this.btnFirst.setEnabled(false);		
        this.btnFirst.setVisible(false);		
        this.btnPre.setEnabled(false);		
        this.btnPre.setVisible(false);		
        this.btnNext.setVisible(false);		
        this.btnNext.setEnabled(false);		
        this.btnLast.setVisible(false);		
        this.btnLast.setEnabled(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrint.setEnabled(false);		
        this.btnPrintPreview.setVisible(false);		
        this.btnPrintPreview.setEnabled(false);		
        this.menuItemAddNew.setEnabled(false);		
        this.menuItemAddNew.setVisible(false);		
        this.menuItemSave.setVisible(false);		
        this.menuItemSave.setEnabled(false);		
        this.menuItemCopy.setEnabled(false);		
        this.menuItemCopy.setVisible(false);		
        this.btnAttachment.setVisible(false);		
        this.btnAttachment.setEnabled(false);		
        this.menuItemEdit.setEnabled(false);		
        this.menuItemEdit.setVisible(false);		
        this.btnWorkFlowG.setVisible(false);		
        this.btnCreateFrom.setVisible(false);		
        this.btnCreateFrom.setEnabled(false);		
        this.btnCreateTo.setEnabled(false);		
        this.btnAddLine.setVisible(false);		
        this.btnCopyLine.setVisible(false);		
        this.btnInsertLine.setVisible(false);		
        this.btnRemoveLine.setVisible(false);		
        this.btnVoucher.setVisible(true);		
        this.btnDelVoucher.setVisible(true);		
        this.btnAuditResult.setVisible(false);		
        this.btnMultiapprove.setVisible(false);		
        this.btnNextPerson.setVisible(false);		
        this.btnNextPerson.setEnabled(false);		
        this.separator1.setVisible(false);		
        this.separator1.setEnabled(false);		
        this.menuItemCreateFrom.setVisible(false);		
        this.menuItemCreateFrom.setEnabled(false);		
        this.menuItemCreateTo.setEnabled(false);		
        this.menuItemCopyFrom.setEnabled(false);		
        this.menuItemCopyFrom.setVisible(false);		
        this.separator3.setVisible(false);		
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
        this.contBizDate.setEnabled(false);
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol1\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol5\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol9\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol12\"><c:Protection hidden=\"true\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"accountNumber\" t:width=\"170\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"1\" t:styleID=\"sCol1\" /><t:Column t:key=\"account\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"2\" /><t:Column t:key=\"debit\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"3\" t:styleID=\"sCol3\" /><t:Column t:key=\"credit\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"4\" t:styleID=\"sCol4\" /><t:Column t:key=\"cashFlowItem\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"5\" t:styleID=\"sCol5\" /><t:Column t:key=\"remark\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"6\" /><t:Column t:key=\"asstAccount1\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"7\" /><t:Column t:key=\"asstActTypeID1\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"8\" /><t:Column t:key=\"asstActTypeName1\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"9\" t:styleID=\"sCol9\" /><t:Column t:key=\"asstAccount2\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"10\" /><t:Column t:key=\"asstActTypeID2\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"11\" /><t:Column t:key=\"asstActTypeName2\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"12\" t:styleID=\"sCol12\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{accountNumber}</t:Cell><t:Cell>$Resource{account}</t:Cell><t:Cell>$Resource{debit}</t:Cell><t:Cell>$Resource{credit}</t:Cell><t:Cell>$Resource{cashFlowItem}</t:Cell><t:Cell>$Resource{remark}</t:Cell><t:Cell>$Resource{asstAccount1}</t:Cell><t:Cell>$Resource{asstActTypeID1}</t:Cell><t:Cell>$Resource{asstActTypeName1}</t:Cell><t:Cell>$Resource{asstAccount2}</t:Cell><t:Cell>$Resource{asstActTypeID2}</t:Cell><t:Cell>$Resource{asstActTypeName2}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));
        kdtEntrys.addKDTEditListener(new KDTEditAdapter() {
		public void editStopped(KDTEditEvent e) {
			try {
				kdtEntrys_Changed(e.getRowIndex(),e.getColIndex());
			}
			catch (Exception exc) {
				handUIException(exc);
			}
		}
	});


                this.kdtEntrys.putBindContents("editData",new String[] {"id","accountNumber","account","debit","credit","cashFlowItem","remark","asstAccount1","asstActTypeID1","asstActTypeName1","asstAccount2","asstActTypeID2","asstActTypeName2"});


        this.kdtEntrys.checkParsed();
        KDTextField kdtEntrys_accountNumber_TextField = new KDTextField();
        kdtEntrys_accountNumber_TextField.setName("kdtEntrys_accountNumber_TextField");
        kdtEntrys_accountNumber_TextField.setMaxLength(80);
        KDTDefaultCellEditor kdtEntrys_accountNumber_CellEditor = new KDTDefaultCellEditor(kdtEntrys_accountNumber_TextField);
        this.kdtEntrys.getColumn("accountNumber").setEditor(kdtEntrys_accountNumber_CellEditor);
        final KDBizPromptBox kdtEntrys_account_PromptBox = new KDBizPromptBox();
        kdtEntrys_account_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
        kdtEntrys_account_PromptBox.setVisible(true);
        kdtEntrys_account_PromptBox.setEditable(true);
        kdtEntrys_account_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_account_PromptBox.setEditFormat("$number$");
        kdtEntrys_account_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_account_CellEditor = new KDTDefaultCellEditor(kdtEntrys_account_PromptBox);
        this.kdtEntrys.getColumn("account").setEditor(kdtEntrys_account_CellEditor);
        ObjectValueRender kdtEntrys_account_OVR = new ObjectValueRender();
        kdtEntrys_account_OVR.setFormat(new BizDataFormat("$longName$$longNumber$"));
        this.kdtEntrys.getColumn("account").setRenderer(kdtEntrys_account_OVR);
        KDTextField kdtEntrys_debit_TextField = new KDTextField();
        kdtEntrys_debit_TextField.setName("kdtEntrys_debit_TextField");
        kdtEntrys_debit_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_debit_CellEditor = new KDTDefaultCellEditor(kdtEntrys_debit_TextField);
        this.kdtEntrys.getColumn("debit").setEditor(kdtEntrys_debit_CellEditor);
        KDTextField kdtEntrys_credit_TextField = new KDTextField();
        kdtEntrys_credit_TextField.setName("kdtEntrys_credit_TextField");
        kdtEntrys_credit_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_credit_CellEditor = new KDTDefaultCellEditor(kdtEntrys_credit_TextField);
        this.kdtEntrys.getColumn("credit").setEditor(kdtEntrys_credit_CellEditor);
        final KDBizPromptBox kdtEntrys_cashFlowItem_PromptBox = new KDBizPromptBox();
        kdtEntrys_cashFlowItem_PromptBox.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7CashFlowQuery");
        kdtEntrys_cashFlowItem_PromptBox.setVisible(true);
        kdtEntrys_cashFlowItem_PromptBox.setEditable(true);
        kdtEntrys_cashFlowItem_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_cashFlowItem_PromptBox.setEditFormat("$number$");
        kdtEntrys_cashFlowItem_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_cashFlowItem_CellEditor = new KDTDefaultCellEditor(kdtEntrys_cashFlowItem_PromptBox);
        this.kdtEntrys.getColumn("cashFlowItem").setEditor(kdtEntrys_cashFlowItem_CellEditor);
        ObjectValueRender kdtEntrys_cashFlowItem_OVR = new ObjectValueRender();
        kdtEntrys_cashFlowItem_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("cashFlowItem").setRenderer(kdtEntrys_cashFlowItem_OVR);
        KDTextField kdtEntrys_remark_TextField = new KDTextField();
        kdtEntrys_remark_TextField.setName("kdtEntrys_remark_TextField");
        kdtEntrys_remark_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_remark_CellEditor = new KDTDefaultCellEditor(kdtEntrys_remark_TextField);
        this.kdtEntrys.getColumn("remark").setEditor(kdtEntrys_remark_CellEditor);
        final KDBizPromptBox kdtEntrys_asstAccount1_PromptBox = new KDBizPromptBox();
        kdtEntrys_asstAccount1_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.auxacct.app.F7AsstActTypeQuery");
        kdtEntrys_asstAccount1_PromptBox.setVisible(true);
        kdtEntrys_asstAccount1_PromptBox.setEditable(true);
        kdtEntrys_asstAccount1_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_asstAccount1_PromptBox.setEditFormat("$number$");
        kdtEntrys_asstAccount1_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_asstAccount1_CellEditor = new KDTDefaultCellEditor(kdtEntrys_asstAccount1_PromptBox);
        this.kdtEntrys.getColumn("asstAccount1").setEditor(kdtEntrys_asstAccount1_CellEditor);
        ObjectValueRender kdtEntrys_asstAccount1_OVR = new ObjectValueRender();
        kdtEntrys_asstAccount1_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("asstAccount1").setRenderer(kdtEntrys_asstAccount1_OVR);
        KDTextField kdtEntrys_asstActTypeID1_TextField = new KDTextField();
        kdtEntrys_asstActTypeID1_TextField.setName("kdtEntrys_asstActTypeID1_TextField");
        kdtEntrys_asstActTypeID1_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_asstActTypeID1_CellEditor = new KDTDefaultCellEditor(kdtEntrys_asstActTypeID1_TextField);
        this.kdtEntrys.getColumn("asstActTypeID1").setEditor(kdtEntrys_asstActTypeID1_CellEditor);
        KDTextField kdtEntrys_asstActTypeName1_TextField = new KDTextField();
        kdtEntrys_asstActTypeName1_TextField.setName("kdtEntrys_asstActTypeName1_TextField");
        kdtEntrys_asstActTypeName1_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_asstActTypeName1_CellEditor = new KDTDefaultCellEditor(kdtEntrys_asstActTypeName1_TextField);
        this.kdtEntrys.getColumn("asstActTypeName1").setEditor(kdtEntrys_asstActTypeName1_CellEditor);
        final KDBizPromptBox kdtEntrys_asstAccount2_PromptBox = new KDBizPromptBox();
        kdtEntrys_asstAccount2_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.auxacct.app.F7AsstActTypeQuery");
        kdtEntrys_asstAccount2_PromptBox.setVisible(true);
        kdtEntrys_asstAccount2_PromptBox.setEditable(true);
        kdtEntrys_asstAccount2_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_asstAccount2_PromptBox.setEditFormat("$number$");
        kdtEntrys_asstAccount2_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_asstAccount2_CellEditor = new KDTDefaultCellEditor(kdtEntrys_asstAccount2_PromptBox);
        this.kdtEntrys.getColumn("asstAccount2").setEditor(kdtEntrys_asstAccount2_CellEditor);
        ObjectValueRender kdtEntrys_asstAccount2_OVR = new ObjectValueRender();
        kdtEntrys_asstAccount2_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("asstAccount2").setRenderer(kdtEntrys_asstAccount2_OVR);
        KDTextField kdtEntrys_asstActTypeID2_TextField = new KDTextField();
        kdtEntrys_asstActTypeID2_TextField.setName("kdtEntrys_asstActTypeID2_TextField");
        kdtEntrys_asstActTypeID2_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_asstActTypeID2_CellEditor = new KDTDefaultCellEditor(kdtEntrys_asstActTypeID2_TextField);
        this.kdtEntrys.getColumn("asstActTypeID2").setEditor(kdtEntrys_asstActTypeID2_CellEditor);
        KDTextField kdtEntrys_asstActTypeName2_TextField = new KDTextField();
        kdtEntrys_asstActTypeName2_TextField.setName("kdtEntrys_asstActTypeName2_TextField");
        kdtEntrys_asstActTypeName2_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_asstActTypeName2_CellEditor = new KDTDefaultCellEditor(kdtEntrys_asstActTypeName2_TextField);
        this.kdtEntrys.getColumn("asstActTypeName2").setEditor(kdtEntrys_asstActTypeName2_CellEditor);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contbizType		
        this.contbizType.setBoundLabelText(resHelper.getString("contbizType.boundLabelText"));		
        this.contbizType.setBoundLabelLength(100);		
        this.contbizType.setBoundLabelUnderline(true);		
        this.contbizType.setVisible(false);
        // contevent		
        this.contevent.setBoundLabelText(resHelper.getString("contevent.boundLabelText"));		
        this.contevent.setBoundLabelLength(100);		
        this.contevent.setBoundLabelUnderline(true);		
        this.contevent.setVisible(true);
        // contvoucherDate		
        this.contvoucherDate.setBoundLabelText(resHelper.getString("contvoucherDate.boundLabelText"));		
        this.contvoucherDate.setBoundLabelLength(100);		
        this.contvoucherDate.setBoundLabelUnderline(true);		
        this.contvoucherDate.setVisible(true);
        // contvoucherState		
        this.contvoucherState.setBoundLabelText(resHelper.getString("contvoucherState.boundLabelText"));		
        this.contvoucherState.setBoundLabelLength(100);		
        this.contvoucherState.setBoundLabelUnderline(true);		
        this.contvoucherState.setVisible(true);
        // contprefabricatedCertMapping		
        this.contprefabricatedCertMapping.setBoundLabelText(resHelper.getString("contprefabricatedCertMapping.boundLabelText"));		
        this.contprefabricatedCertMapping.setBoundLabelLength(100);		
        this.contprefabricatedCertMapping.setBoundLabelUnderline(true);		
        this.contprefabricatedCertMapping.setVisible(true);
        // contcreatVoucherUserName		
        this.contcreatVoucherUserName.setBoundLabelText(resHelper.getString("contcreatVoucherUserName.boundLabelText"));		
        this.contcreatVoucherUserName.setBoundLabelLength(100);		
        this.contcreatVoucherUserName.setBoundLabelUnderline(true);		
        this.contcreatVoucherUserName.setVisible(true);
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
        // pkBizDate		
        this.pkBizDate.setVisible(true);		
        this.pkBizDate.setEnabled(true);
        // txtDescription		
        this.txtDescription.setMaxLength(80);
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setVisible(true);		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$name$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // prmtbizType		
        this.prmtbizType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenantBizTypeQuery");		
        this.prmtbizType.setVisible(true);		
        this.prmtbizType.setEditable(true);		
        this.prmtbizType.setDisplayFormat("$name$");		
        this.prmtbizType.setEditFormat("$number$");		
        this.prmtbizType.setCommitFormat("$number$");		
        this.prmtbizType.setRequired(false);
        // txtevent
        // pkvoucherDate		
        this.pkvoucherDate.setVisible(true);		
        this.pkvoucherDate.setRequired(false);
        // voucherState		
        this.voucherState.setVisible(true);		
        this.voucherState.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.voucherState").toArray());		
        this.voucherState.setRequired(false);
        // prmtprefabricatedCertMapping		
        this.prmtprefabricatedCertMapping.setQueryInfo("com.kingdee.eas.custom.basedata.app.PrefabricatedCertMappingQuery");		
        this.prmtprefabricatedCertMapping.setVisible(true);		
        this.prmtprefabricatedCertMapping.setEditable(true);		
        this.prmtprefabricatedCertMapping.setDisplayFormat("$templateName$");		
        this.prmtprefabricatedCertMapping.setEditFormat("$number$");		
        this.prmtprefabricatedCertMapping.setCommitFormat("$number$");		
        this.prmtprefabricatedCertMapping.setRequired(false);
        // txtcreatVoucherUserName		
        this.txtcreatVoucherUserName.setVisible(true);		
        this.txtcreatVoucherUserName.setHorizontalAlignment(2);		
        this.txtcreatVoucherUserName.setMaxLength(100);		
        this.txtcreatVoucherUserName.setRequired(false);
        // btnToVoid
        this.btnToVoid.setAction((IItemAction)ActionProxyFactory.getProxy(actionToVoid, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnToVoid.setText(resHelper.getString("btnToVoid.text"));		
        this.btnToVoid.setIcon(com.kingdee.eas.util.client.EASResource.getIcon("imgTbtn_delete"));
        // btnReduction
        this.btnReduction.setAction((IItemAction)ActionProxyFactory.getProxy(actionReduction, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnReduction.setText(resHelper.getString("btnReduction.text"));		
        this.btnReduction.setIcon(com.kingdee.eas.util.client.EASResource.getIcon("imgTable_success"));
        // menuToVoid
        this.menuToVoid.setAction((IItemAction)ActionProxyFactory.getProxy(actionToVoid, new Class[] { IItemAction.class }, getServiceContext()));		
        this.menuToVoid.setText(resHelper.getString("menuToVoid.text"));		
        this.menuToVoid.setIcon(com.kingdee.eas.util.client.EASResource.getIcon("imgTbtn_delete"));
        // menuReduction
        this.menuReduction.setAction((IItemAction)ActionProxyFactory.getProxy(actionReduction, new Class[] { IItemAction.class }, getServiceContext()));		
        this.menuReduction.setText(resHelper.getString("menuReduction.text"));		
        this.menuReduction.setIcon(com.kingdee.eas.util.client.EASResource.getIcon("imgTable_success"));
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {prmtcompany,prmtbizType,pkvoucherDate,voucherState,kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txtNumber,kdtEntrys,prmtprefabricatedCertMapping,txtcreatVoucherUserName}));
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
        contCreator.setBounds(new Rectangle(372, 585, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(372, 585, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contCreateTime.setBounds(new Rectangle(716, 585, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(716, 585, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contLastUpdateUser.setBounds(new Rectangle(372, 607, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(372, 607, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(716, 607, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(716, 607, 270, 19, 0));
        contNumber.setBounds(new Rectangle(716, 13, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(716, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contBizDate.setBounds(new Rectangle(667, 63, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(667, 63, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contDescription.setBounds(new Rectangle(716, 38, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(716, 38, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contAuditor.setBounds(new Rectangle(29, 585, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(29, 585, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kdtEntrys.setBounds(new Rectangle(29, 88, 959, 484));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, new KDLayout.Constraints(29, 88, 959, 484, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM_SCALE | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcompany.setBounds(new Rectangle(29, 13, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(29, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizType.setBounds(new Rectangle(716, 63, 270, 19));
        this.add(contbizType, new KDLayout.Constraints(716, 63, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contevent.setBounds(new Rectangle(29, 38, 270, 19));
        this.add(contevent, new KDLayout.Constraints(29, 38, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contvoucherDate.setBounds(new Rectangle(372, 13, 270, 19));
        this.add(contvoucherDate, new KDLayout.Constraints(372, 13, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contvoucherState.setBounds(new Rectangle(372, 38, 270, 19));
        this.add(contvoucherState, new KDLayout.Constraints(372, 38, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contprefabricatedCertMapping.setBounds(new Rectangle(29, 63, 270, 19));
        this.add(contprefabricatedCertMapping, new KDLayout.Constraints(29, 63, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcreatVoucherUserName.setBounds(new Rectangle(372, 63, 270, 19));
        this.add(contcreatVoucherUserName, new KDLayout.Constraints(372, 63, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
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
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contbizType
        contbizType.setBoundEditor(prmtbizType);
        //contevent
        contevent.setBoundEditor(txtevent);
        //contvoucherDate
        contvoucherDate.setBoundEditor(pkvoucherDate);
        //contvoucherState
        contvoucherState.setBoundEditor(voucherState);
        //contprefabricatedCertMapping
        contprefabricatedCertMapping.setBoundEditor(prmtprefabricatedCertMapping);
        //contcreatVoucherUserName
        contcreatVoucherUserName.setBoundEditor(txtcreatVoucherUserName);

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
        menuEdit.add(menuToVoid);
        menuEdit.add(menuReduction);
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
        this.toolBar.add(btnToVoid);
        this.toolBar.add(btnReduction);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtEntrys, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.debit", java.math.BigDecimal.class, this.kdtEntrys, "debit.text");
		dataBinder.registerBinding("entrys.credit", java.math.BigDecimal.class, this.kdtEntrys, "credit.text");
		dataBinder.registerBinding("entrys.remark", String.class, this.kdtEntrys, "remark.text");
		dataBinder.registerBinding("entrys.asstAccount1", java.lang.Object.class, this.kdtEntrys, "asstAccount1.text");
		dataBinder.registerBinding("entrys.asstAccount2", java.lang.Object.class, this.kdtEntrys, "asstAccount2.text");
		dataBinder.registerBinding("entrys.asstActTypeName1", String.class, this.kdtEntrys, "asstActTypeName1.text");
		dataBinder.registerBinding("entrys.asstActTypeName2", String.class, this.kdtEntrys, "asstActTypeName2.text");
		dataBinder.registerBinding("entrys.cashFlowItem", java.lang.Object.class, this.kdtEntrys, "cashFlowItem.text");
		dataBinder.registerBinding("entrys.asstActTypeID2", String.class, this.kdtEntrys, "asstActTypeID2.text");
		dataBinder.registerBinding("entrys.asstActTypeID1", String.class, this.kdtEntrys, "asstActTypeID1.text");
		dataBinder.registerBinding("entrys.account", java.lang.Object.class, this.kdtEntrys, "account.text");
		dataBinder.registerBinding("entrys.accountNumber", String.class, this.kdtEntrys, "accountNumber.text");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("bizType", com.kingdee.eas.custom.basedata.TenantBizTypeInfo.class, this.prmtbizType, "data");
		dataBinder.registerBinding("event", String.class, this.txtevent, "text");
		dataBinder.registerBinding("voucherDate", java.util.Date.class, this.pkvoucherDate, "value");
		dataBinder.registerBinding("voucherState", com.kingdee.eas.custom.businessbills.voucherState.class, this.voucherState, "selectedItem");
		dataBinder.registerBinding("prefabricatedCertMapping", com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo.class, this.prmtprefabricatedCertMapping, "data");
		dataBinder.registerBinding("creatVoucherUserName", String.class, this.txtcreatVoucherUserName, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.ActProVoucherEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.businessbills.ActProVoucherInfo)ov;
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
		getValidateHelper().registerBindProperty("entrys.id", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.debit", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.credit", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.remark", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.asstAccount1", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.asstAccount2", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.asstActTypeName1", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.asstActTypeName2", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.cashFlowItem", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.asstActTypeID2", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.asstActTypeID1", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.account", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.accountNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("event", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("voucherDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("voucherState", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("prefabricatedCertMapping", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creatVoucherUserName", ValidateHelper.ON_SAVE);    		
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
     * output kdtEntrys_Changed(int rowIndex,int colIndex) method
     */
    public void kdtEntrys_Changed(int rowIndex,int colIndex) throws Exception
    {
            if ("account".equalsIgnoreCase(kdtEntrys.getColumn(colIndex).getKey())) {
kdtEntrys.getCell(rowIndex,"accountNumber").setValue(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)kdtEntrys.getCell(rowIndex,"account").getValue(),"number")));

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
    	sic.add(new SelectorItemInfo("entrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("entrys.debit"));
    	sic.add(new SelectorItemInfo("entrys.credit"));
    	sic.add(new SelectorItemInfo("entrys.remark"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.asstAccount1.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.asstAccount1.id"));
			sic.add(new SelectorItemInfo("entrys.asstAccount1.name"));
        	sic.add(new SelectorItemInfo("entrys.asstAccount1.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.asstAccount2.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.asstAccount2.id"));
			sic.add(new SelectorItemInfo("entrys.asstAccount2.name"));
        	sic.add(new SelectorItemInfo("entrys.asstAccount2.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.asstActTypeName1"));
    	sic.add(new SelectorItemInfo("entrys.asstActTypeName2"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.cashFlowItem.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.cashFlowItem.id"));
			sic.add(new SelectorItemInfo("entrys.cashFlowItem.name"));
        	sic.add(new SelectorItemInfo("entrys.cashFlowItem.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.asstActTypeID2"));
    	sic.add(new SelectorItemInfo("entrys.asstActTypeID1"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.account.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.account.id"));
			sic.add(new SelectorItemInfo("entrys.account.longName"));
			sic.add(new SelectorItemInfo("entrys.account.longNumber"));
			sic.add(new SelectorItemInfo("entrys.account.name"));
        	sic.add(new SelectorItemInfo("entrys.account.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.accountNumber"));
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
			sic.add(new SelectorItemInfo("company.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("company.id"));
        	sic.add(new SelectorItemInfo("company.number"));
        	sic.add(new SelectorItemInfo("company.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizType.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizType.id"));
        	sic.add(new SelectorItemInfo("bizType.number"));
        	sic.add(new SelectorItemInfo("bizType.name"));
		}
        sic.add(new SelectorItemInfo("event"));
        sic.add(new SelectorItemInfo("voucherDate"));
        sic.add(new SelectorItemInfo("voucherState"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("prefabricatedCertMapping.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("prefabricatedCertMapping.id"));
        	sic.add(new SelectorItemInfo("prefabricatedCertMapping.number"));
        	sic.add(new SelectorItemInfo("prefabricatedCertMapping.name"));
        	sic.add(new SelectorItemInfo("prefabricatedCertMapping.templateName"));
		}
        sic.add(new SelectorItemInfo("creatVoucherUserName"));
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
     * output actionToVoid_actionPerformed method
     */
    public void actionToVoid_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionReduction_actionPerformed method
     */
    public void actionReduction_actionPerformed(ActionEvent e) throws Exception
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
	public RequestContext prepareActionToVoid(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionToVoid() {
    	return false;
    }
	public RequestContext prepareActionReduction(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionReduction() {
    	return false;
    }

    /**
     * output ActionToVoid class
     */     
    protected class ActionToVoid extends ItemAction {     
    
        public ActionToVoid()
        {
            this(null);
        }

        public ActionToVoid(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionToVoid.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionToVoid.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionToVoid.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractActProVoucherEditUI.this, "ActionToVoid", "actionToVoid_actionPerformed", e);
        }
    }

    /**
     * output ActionReduction class
     */     
    protected class ActionReduction extends ItemAction {     
    
        public ActionReduction()
        {
            this(null);
        }

        public ActionReduction(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionReduction.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionReduction.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionReduction.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractActProVoucherEditUI.this, "ActionReduction", "actionReduction_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "ActProVoucherEditUI");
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
        return com.kingdee.eas.custom.businessbills.client.ActProVoucherEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.ActProVoucherFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.ActProVoucherInfo objectValue = new com.kingdee.eas.custom.businessbills.ActProVoucherInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/ActProVoucher";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.ActProVoucherQuery");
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
		vo.put("voucherState","1");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}