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
public abstract class AbstractRentTaxChangeEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractRentTaxChangeEditUI.class);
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
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contchangeCount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contupdateDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtchangeCount;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkupdateDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDUpdate;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDUpdateBasis;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDCreateVoucher;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDTemplate;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton KDImport;
    protected com.kingdee.eas.custom.bills.RentTaxChangeInfo editData = null;
    protected ActionUpdateBasis actionUpdateBasis = null;
    protected ActionCreateVoucher actionCreateVoucher = null;
    protected ActionTemplate actionTemplate = null;
    protected ActionImport actionImport = null;
    protected ActionUpdateDtata actionUpdateDtata = null;
    /**
     * output class constructor
     */
    public AbstractRentTaxChangeEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractRentTaxChangeEditUI.class.getName());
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
        //actionUpdateBasis
        this.actionUpdateBasis = new ActionUpdateBasis(this);
        getActionManager().registerAction("actionUpdateBasis", actionUpdateBasis);
         this.actionUpdateBasis.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionCreateVoucher
        this.actionCreateVoucher = new ActionCreateVoucher(this);
        getActionManager().registerAction("actionCreateVoucher", actionCreateVoucher);
         this.actionCreateVoucher.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionTemplate
        this.actionTemplate = new ActionTemplate(this);
        getActionManager().registerAction("actionTemplate", actionTemplate);
         this.actionTemplate.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionImport
        this.actionImport = new ActionImport(this);
        getActionManager().registerAction("actionImport", actionImport);
         this.actionImport.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionUpdateDtata
        this.actionUpdateDtata = new ActionUpdateDtata(this);
        getActionManager().registerAction("actionUpdateDtata", actionUpdateDtata);
         this.actionUpdateDtata.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.contCreator = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCreateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateUser = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.contchangeCount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contupdateDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtchangeCount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.pkupdateDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDUpdate = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDUpdateBasis = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDCreateVoucher = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDTemplate = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.KDImport = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.kdtEntrys.setName("kdtEntrys");
        this.contchangeCount.setName("contchangeCount");
        this.contupdateDate.setName("contupdateDate");
        this.conterrorMsg4Voucher.setName("conterrorMsg4Voucher");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.txtchangeCount.setName("txtchangeCount");
        this.pkupdateDate.setName("pkupdateDate");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
        this.kDUpdate.setName("kDUpdate");
        this.kDUpdateBasis.setName("kDUpdateBasis");
        this.kDCreateVoucher.setName("kDCreateVoucher");
        this.kDTemplate.setName("kDTemplate");
        this.KDImport.setName("KDImport");
        // CoreUI		
        this.btnAddNew.setVisible(false);		
        this.btnEdit.setVisible(false);		
        this.btnSave.setVisible(false);		
        this.btnSubmit.setVisible(false);		
        this.btnCopy.setVisible(false);		
        this.btnRemove.setVisible(false);		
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
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol4\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol8\"><c:Protection locked=\"true\" hidden=\"true\" /></c:Style><c:Style id=\"sCol9\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol10\"><c:Protection locked=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol11\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol12\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol13\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol14\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol15\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol16\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol17\"><c:Protection locked=\"true\" /><c:NumberFormat>#,###.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol18\"><c:Protection hidden=\"true\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"contractNo\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" /><t:Column t:key=\"lessee\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"TenBizType\" t:width=\"55\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"packetDate\" t:width=\"75\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"issue\" t:width=\"40\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" /><t:Column t:key=\"befTaxRate\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"aftTaxRate\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" t:styleID=\"sCol7\" /><t:Column t:key=\"befTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol8\" /><t:Column t:key=\"aftTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"true\" t:index=\"-1\" t:styleID=\"sCol9\" /><t:Column t:key=\"appDate\" t:width=\"75\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol10\" /><t:Column t:key=\"appRent\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol11\" /><t:Column t:key=\"appPrincipal\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol12\" /><t:Column t:key=\"appInterest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol13\" /><t:Column t:key=\"befPriNotOpenTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol14\" /><t:Column t:key=\"befIntNotOpenTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol15\" /><t:Column t:key=\"changePriTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol16\" /><t:Column t:key=\"changeIntTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol17\" /><t:Column t:key=\"superId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol18\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{contractNo}</t:Cell><t:Cell>$Resource{lessee}</t:Cell><t:Cell>$Resource{TenBizType}</t:Cell><t:Cell>$Resource{packetDate}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{befTaxRate}</t:Cell><t:Cell>$Resource{aftTaxRate}</t:Cell><t:Cell>$Resource{befTax}</t:Cell><t:Cell>$Resource{aftTax}</t:Cell><t:Cell>$Resource{appDate}</t:Cell><t:Cell>$Resource{appRent}</t:Cell><t:Cell>$Resource{appPrincipal}</t:Cell><t:Cell>$Resource{appInterest}</t:Cell><t:Cell>$Resource{befPriNotOpenTax}</t:Cell><t:Cell>$Resource{befIntNotOpenTax}</t:Cell><t:Cell>$Resource{changePriTax}</t:Cell><t:Cell>$Resource{changeIntTax}</t:Cell><t:Cell>$Resource{superId}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));
        this.kdtEntrys.addKDTEditListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTEditAdapter() {
            public void editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) {
                try {
                    kdtEntrys_editStopped(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });

                this.kdtEntrys.putBindContents("editData",new String[] {"id","contractNo","lessee","TenBizType","packetDate","issue","befTaxRate","aftTaxRate","befTax","aftTax","appDate","appRent","appPrincipal","appInterest","befPriNotOpenTax","befIntNotOpenTax","changePriTax","changeIntTax","superId"});


        this.kdtEntrys.checkParsed();
        final KDBizPromptBox kdtEntrys_contractNo_PromptBox = new KDBizPromptBox();
        kdtEntrys_contractNo_PromptBox.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");
        kdtEntrys_contractNo_PromptBox.setVisible(true);
        kdtEntrys_contractNo_PromptBox.setEditable(true);
        kdtEntrys_contractNo_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_contractNo_PromptBox.setEditFormat("$number$");
        kdtEntrys_contractNo_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_contractNo_CellEditor = new KDTDefaultCellEditor(kdtEntrys_contractNo_PromptBox);
        this.kdtEntrys.getColumn("contractNo").setEditor(kdtEntrys_contractNo_CellEditor);
        ObjectValueRender kdtEntrys_contractNo_OVR = new ObjectValueRender();
        kdtEntrys_contractNo_OVR.setFormat(new BizDataFormat("$number$"));
        this.kdtEntrys.getColumn("contractNo").setRenderer(kdtEntrys_contractNo_OVR);
        final KDBizPromptBox kdtEntrys_lessee_PromptBox = new KDBizPromptBox();
        kdtEntrys_lessee_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");
        kdtEntrys_lessee_PromptBox.setVisible(true);
        kdtEntrys_lessee_PromptBox.setEditable(true);
        kdtEntrys_lessee_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_lessee_PromptBox.setEditFormat("$number$");
        kdtEntrys_lessee_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_lessee_CellEditor = new KDTDefaultCellEditor(kdtEntrys_lessee_PromptBox);
        this.kdtEntrys.getColumn("lessee").setEditor(kdtEntrys_lessee_CellEditor);
        ObjectValueRender kdtEntrys_lessee_OVR = new ObjectValueRender();
        kdtEntrys_lessee_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("lessee").setRenderer(kdtEntrys_lessee_OVR);
        final KDBizPromptBox kdtEntrys_TenBizType_PromptBox = new KDBizPromptBox();
        kdtEntrys_TenBizType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");
        kdtEntrys_TenBizType_PromptBox.setVisible(true);
        kdtEntrys_TenBizType_PromptBox.setEditable(true);
        kdtEntrys_TenBizType_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_TenBizType_PromptBox.setEditFormat("$number$");
        kdtEntrys_TenBizType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_TenBizType_CellEditor = new KDTDefaultCellEditor(kdtEntrys_TenBizType_PromptBox);
        this.kdtEntrys.getColumn("TenBizType").setEditor(kdtEntrys_TenBizType_CellEditor);
        ObjectValueRender kdtEntrys_TenBizType_OVR = new ObjectValueRender();
        kdtEntrys_TenBizType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntrys.getColumn("TenBizType").setRenderer(kdtEntrys_TenBizType_OVR);
        KDDatePicker kdtEntrys_packetDate_DatePicker = new KDDatePicker();
        kdtEntrys_packetDate_DatePicker.setName("kdtEntrys_packetDate_DatePicker");
        kdtEntrys_packetDate_DatePicker.setVisible(true);
        kdtEntrys_packetDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_packetDate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_packetDate_DatePicker);
        this.kdtEntrys.getColumn("packetDate").setEditor(kdtEntrys_packetDate_CellEditor);
        KDTextField kdtEntrys_issue_TextField = new KDTextField();
        kdtEntrys_issue_TextField.setName("kdtEntrys_issue_TextField");
        kdtEntrys_issue_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_issue_CellEditor = new KDTDefaultCellEditor(kdtEntrys_issue_TextField);
        this.kdtEntrys.getColumn("issue").setEditor(kdtEntrys_issue_CellEditor);
        KDFormattedTextField kdtEntrys_befTaxRate_TextField = new KDFormattedTextField();
        kdtEntrys_befTaxRate_TextField.setName("kdtEntrys_befTaxRate_TextField");
        kdtEntrys_befTaxRate_TextField.setVisible(true);
        kdtEntrys_befTaxRate_TextField.setEditable(true);
        kdtEntrys_befTaxRate_TextField.setHorizontalAlignment(2);
        kdtEntrys_befTaxRate_TextField.setDataType(1);
        	kdtEntrys_befTaxRate_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_befTaxRate_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_befTaxRate_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_befTaxRate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_befTaxRate_TextField);
        this.kdtEntrys.getColumn("befTaxRate").setEditor(kdtEntrys_befTaxRate_CellEditor);
        KDFormattedTextField kdtEntrys_aftTaxRate_TextField = new KDFormattedTextField();
        kdtEntrys_aftTaxRate_TextField.setName("kdtEntrys_aftTaxRate_TextField");
        kdtEntrys_aftTaxRate_TextField.setVisible(true);
        kdtEntrys_aftTaxRate_TextField.setEditable(true);
        kdtEntrys_aftTaxRate_TextField.setHorizontalAlignment(2);
        kdtEntrys_aftTaxRate_TextField.setDataType(1);
        	kdtEntrys_aftTaxRate_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_aftTaxRate_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_aftTaxRate_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_aftTaxRate_CellEditor = new KDTDefaultCellEditor(kdtEntrys_aftTaxRate_TextField);
        this.kdtEntrys.getColumn("aftTaxRate").setEditor(kdtEntrys_aftTaxRate_CellEditor);
        final KDBizPromptBox kdtEntrys_befTax_PromptBox = new KDBizPromptBox();
        kdtEntrys_befTax_PromptBox.setQueryInfo("com.kingdee.eas.custom.bills.app.TaxRateQuery");
        kdtEntrys_befTax_PromptBox.setVisible(true);
        kdtEntrys_befTax_PromptBox.setEditable(true);
        kdtEntrys_befTax_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_befTax_PromptBox.setEditFormat("$number$");
        kdtEntrys_befTax_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_befTax_CellEditor = new KDTDefaultCellEditor(kdtEntrys_befTax_PromptBox);
        this.kdtEntrys.getColumn("befTax").setEditor(kdtEntrys_befTax_CellEditor);
        ObjectValueRender kdtEntrys_befTax_OVR = new ObjectValueRender();
        kdtEntrys_befTax_OVR.setFormat(new BizDataFormat("$tax$"));
        this.kdtEntrys.getColumn("befTax").setRenderer(kdtEntrys_befTax_OVR);
        final KDBizPromptBox kdtEntrys_aftTax_PromptBox = new KDBizPromptBox();
        kdtEntrys_aftTax_PromptBox.setQueryInfo("com.kingdee.eas.custom.bills.app.TaxRateQuery");
        kdtEntrys_aftTax_PromptBox.setVisible(true);
        kdtEntrys_aftTax_PromptBox.setEditable(true);
        kdtEntrys_aftTax_PromptBox.setDisplayFormat("$number$");
        kdtEntrys_aftTax_PromptBox.setEditFormat("$number$");
        kdtEntrys_aftTax_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntrys_aftTax_CellEditor = new KDTDefaultCellEditor(kdtEntrys_aftTax_PromptBox);
        this.kdtEntrys.getColumn("aftTax").setEditor(kdtEntrys_aftTax_CellEditor);
        ObjectValueRender kdtEntrys_aftTax_OVR = new ObjectValueRender();
        kdtEntrys_aftTax_OVR.setFormat(new BizDataFormat("$tax$"));
        this.kdtEntrys.getColumn("aftTax").setRenderer(kdtEntrys_aftTax_OVR);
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
        	kdtEntrys_appRent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_appRent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_appRent_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_appRent_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appRent_TextField);
        this.kdtEntrys.getColumn("appRent").setEditor(kdtEntrys_appRent_CellEditor);
        KDFormattedTextField kdtEntrys_appPrincipal_TextField = new KDFormattedTextField();
        kdtEntrys_appPrincipal_TextField.setName("kdtEntrys_appPrincipal_TextField");
        kdtEntrys_appPrincipal_TextField.setVisible(true);
        kdtEntrys_appPrincipal_TextField.setEditable(true);
        kdtEntrys_appPrincipal_TextField.setHorizontalAlignment(2);
        kdtEntrys_appPrincipal_TextField.setDataType(1);
        	kdtEntrys_appPrincipal_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_appPrincipal_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_appPrincipal_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_appPrincipal_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appPrincipal_TextField);
        this.kdtEntrys.getColumn("appPrincipal").setEditor(kdtEntrys_appPrincipal_CellEditor);
        KDFormattedTextField kdtEntrys_appInterest_TextField = new KDFormattedTextField();
        kdtEntrys_appInterest_TextField.setName("kdtEntrys_appInterest_TextField");
        kdtEntrys_appInterest_TextField.setVisible(true);
        kdtEntrys_appInterest_TextField.setEditable(true);
        kdtEntrys_appInterest_TextField.setHorizontalAlignment(2);
        kdtEntrys_appInterest_TextField.setDataType(1);
        	kdtEntrys_appInterest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_appInterest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_appInterest_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_appInterest_CellEditor = new KDTDefaultCellEditor(kdtEntrys_appInterest_TextField);
        this.kdtEntrys.getColumn("appInterest").setEditor(kdtEntrys_appInterest_CellEditor);
        KDFormattedTextField kdtEntrys_befPriNotOpenTax_TextField = new KDFormattedTextField();
        kdtEntrys_befPriNotOpenTax_TextField.setName("kdtEntrys_befPriNotOpenTax_TextField");
        kdtEntrys_befPriNotOpenTax_TextField.setVisible(true);
        kdtEntrys_befPriNotOpenTax_TextField.setEditable(true);
        kdtEntrys_befPriNotOpenTax_TextField.setHorizontalAlignment(2);
        kdtEntrys_befPriNotOpenTax_TextField.setDataType(1);
        	kdtEntrys_befPriNotOpenTax_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_befPriNotOpenTax_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_befPriNotOpenTax_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_befPriNotOpenTax_CellEditor = new KDTDefaultCellEditor(kdtEntrys_befPriNotOpenTax_TextField);
        this.kdtEntrys.getColumn("befPriNotOpenTax").setEditor(kdtEntrys_befPriNotOpenTax_CellEditor);
        KDFormattedTextField kdtEntrys_befIntNotOpenTax_TextField = new KDFormattedTextField();
        kdtEntrys_befIntNotOpenTax_TextField.setName("kdtEntrys_befIntNotOpenTax_TextField");
        kdtEntrys_befIntNotOpenTax_TextField.setVisible(true);
        kdtEntrys_befIntNotOpenTax_TextField.setEditable(true);
        kdtEntrys_befIntNotOpenTax_TextField.setHorizontalAlignment(2);
        kdtEntrys_befIntNotOpenTax_TextField.setDataType(1);
        	kdtEntrys_befIntNotOpenTax_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_befIntNotOpenTax_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_befIntNotOpenTax_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_befIntNotOpenTax_CellEditor = new KDTDefaultCellEditor(kdtEntrys_befIntNotOpenTax_TextField);
        this.kdtEntrys.getColumn("befIntNotOpenTax").setEditor(kdtEntrys_befIntNotOpenTax_CellEditor);
        KDFormattedTextField kdtEntrys_changePriTax_TextField = new KDFormattedTextField();
        kdtEntrys_changePriTax_TextField.setName("kdtEntrys_changePriTax_TextField");
        kdtEntrys_changePriTax_TextField.setVisible(true);
        kdtEntrys_changePriTax_TextField.setEditable(true);
        kdtEntrys_changePriTax_TextField.setHorizontalAlignment(2);
        kdtEntrys_changePriTax_TextField.setDataType(1);
        	kdtEntrys_changePriTax_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_changePriTax_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_changePriTax_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_changePriTax_CellEditor = new KDTDefaultCellEditor(kdtEntrys_changePriTax_TextField);
        this.kdtEntrys.getColumn("changePriTax").setEditor(kdtEntrys_changePriTax_CellEditor);
        KDFormattedTextField kdtEntrys_changeIntTax_TextField = new KDFormattedTextField();
        kdtEntrys_changeIntTax_TextField.setName("kdtEntrys_changeIntTax_TextField");
        kdtEntrys_changeIntTax_TextField.setVisible(true);
        kdtEntrys_changeIntTax_TextField.setEditable(true);
        kdtEntrys_changeIntTax_TextField.setHorizontalAlignment(2);
        kdtEntrys_changeIntTax_TextField.setDataType(1);
        	kdtEntrys_changeIntTax_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E24"));
        	kdtEntrys_changeIntTax_TextField.setMaximumValue(new java.math.BigDecimal("1.0E24"));
        kdtEntrys_changeIntTax_TextField.setPrecision(4);
        KDTDefaultCellEditor kdtEntrys_changeIntTax_CellEditor = new KDTDefaultCellEditor(kdtEntrys_changeIntTax_TextField);
        this.kdtEntrys.getColumn("changeIntTax").setEditor(kdtEntrys_changeIntTax_CellEditor);
        KDTextField kdtEntrys_superId_TextField = new KDTextField();
        kdtEntrys_superId_TextField.setName("kdtEntrys_superId_TextField");
        kdtEntrys_superId_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_superId_CellEditor = new KDTDefaultCellEditor(kdtEntrys_superId_TextField);
        this.kdtEntrys.getColumn("superId").setEditor(kdtEntrys_superId_CellEditor);
        // contchangeCount		
        this.contchangeCount.setBoundLabelText(resHelper.getString("contchangeCount.boundLabelText"));		
        this.contchangeCount.setBoundLabelLength(100);		
        this.contchangeCount.setBoundLabelUnderline(true);		
        this.contchangeCount.setVisible(false);
        // contupdateDate		
        this.contupdateDate.setBoundLabelText(resHelper.getString("contupdateDate.boundLabelText"));		
        this.contupdateDate.setBoundLabelLength(100);		
        this.contupdateDate.setBoundLabelUnderline(true);		
        this.contupdateDate.setVisible(false);
        // conterrorMsg4Voucher		
        this.conterrorMsg4Voucher.setBoundLabelText(resHelper.getString("conterrorMsg4Voucher.boundLabelText"));		
        this.conterrorMsg4Voucher.setBoundLabelLength(100);		
        this.conterrorMsg4Voucher.setBoundLabelUnderline(true);		
        this.conterrorMsg4Voucher.setVisible(true);
        // prmtCreator		
        this.prmtCreator.setEnabled(false);		
        this.prmtCreator.setVisible(false);
        // kDDateCreateTime		
        this.kDDateCreateTime.setTimeEnabled(true);		
        this.kDDateCreateTime.setEnabled(false);
        // prmtLastUpdateUser		
        this.prmtLastUpdateUser.setEnabled(false);		
        this.prmtLastUpdateUser.setVisible(false);
        // kDDateLastUpdateTime		
        this.kDDateLastUpdateTime.setTimeEnabled(true);		
        this.kDDateLastUpdateTime.setEnabled(false);		
        this.kDDateLastUpdateTime.setVisible(false);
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
        this.prmtAuditor.setVisible(false);
        // txtchangeCount		
        this.txtchangeCount.setVisible(false);		
        this.txtchangeCount.setHorizontalAlignment(2);		
        this.txtchangeCount.setDataType(0);		
        this.txtchangeCount.setSupportedEmpty(true);		
        this.txtchangeCount.setRequired(false);
        // pkupdateDate		
        this.pkupdateDate.setRequired(false);
        // txterrorMsg4Voucher		
        this.txterrorMsg4Voucher.setVisible(false);		
        this.txterrorMsg4Voucher.setHorizontalAlignment(2);		
        this.txterrorMsg4Voucher.setMaxLength(200);		
        this.txterrorMsg4Voucher.setRequired(false);
        // kDUpdate
        this.kDUpdate.setAction((IItemAction)ActionProxyFactory.getProxy(actionUpdateDtata, new Class[] { IItemAction.class }, getServiceContext()));		
        this.kDUpdate.setText(resHelper.getString("kDUpdate.text"));
        this.kDUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDUpdate_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDUpdateBasis
        this.kDUpdateBasis.setAction((IItemAction)ActionProxyFactory.getProxy(actionUpdateBasis, new Class[] { IItemAction.class }, getServiceContext()));		
        this.kDUpdateBasis.setText(resHelper.getString("kDUpdateBasis.text"));
        this.kDUpdateBasis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDUpdateBasis_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDCreateVoucher
        this.kDCreateVoucher.setAction((IItemAction)ActionProxyFactory.getProxy(actionCreateVoucher, new Class[] { IItemAction.class }, getServiceContext()));		
        this.kDCreateVoucher.setText(resHelper.getString("kDCreateVoucher.text"));
        // kDTemplate
        this.kDTemplate.setAction((IItemAction)ActionProxyFactory.getProxy(actionTemplate, new Class[] { IItemAction.class }, getServiceContext()));		
        this.kDTemplate.setText(resHelper.getString("kDTemplate.text"));
        this.kDTemplate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDTemplate_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // KDImport
        this.KDImport.setAction((IItemAction)ActionProxyFactory.getProxy(actionImport, new Class[] { IItemAction.class }, getServiceContext()));		
        this.KDImport.setText(resHelper.getString("KDImport.text"));
        this.KDImport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    KDImport_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txtNumber,txtchangeCount,pkupdateDate,txterrorMsg4Voucher,kdtEntrys}));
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
        contCreator.setBounds(new Rectangle(9, 575, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(9, 575, 270, 19, 0));
        contCreateTime.setBounds(new Rectangle(560, 593, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(560, 593, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(559, 552, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(559, 552, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contLastUpdateTime.setBounds(new Rectangle(7, 553, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(7, 553, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contNumber.setBounds(new Rectangle(289, 594, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(289, 594, 270, 19, 0));
        contBizDate.setBounds(new Rectangle(561, 572, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(561, 572, 270, 19, 0));
        contDescription.setBounds(new Rectangle(289, 572, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(289, 572, 270, 19, 0));
        contAuditor.setBounds(new Rectangle(15, 595, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(15, 595, 270, 19, 0));
        kdtEntrys.setBounds(new Rectangle(5, 7, 1008, 615));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.bills.RentTaxChangeEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, new KDLayout.Constraints(5, 7, 1008, 615, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        contchangeCount.setBounds(new Rectangle(284, 553, 270, 19));
        this.add(contchangeCount, new KDLayout.Constraints(284, 553, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contupdateDate.setBounds(new Rectangle(557, 531, 270, 19));
        this.add(contupdateDate, new KDLayout.Constraints(557, 531, 270, 19, 0));
        conterrorMsg4Voucher.setBounds(new Rectangle(0, 0, 270, 19));
        this.add(conterrorMsg4Voucher, new KDLayout.Constraints(0, 0, 270, 19, 0));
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
        //contchangeCount
        contchangeCount.setBoundEditor(txtchangeCount);
        //contupdateDate
        contupdateDate.setBoundEditor(pkupdateDate);
        //conterrorMsg4Voucher
        conterrorMsg4Voucher.setBoundEditor(txterrorMsg4Voucher);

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
        this.toolBar.add(kDUpdate);
        this.toolBar.add(kDUpdateBasis);
        this.toolBar.add(kDCreateVoucher);
        this.toolBar.add(kDTemplate);
        this.toolBar.add(KDImport);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtEntrys, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.bills.RentTaxChangeEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.issue", String.class, this.kdtEntrys, "issue.text");
		dataBinder.registerBinding("entrys.appDate", java.util.Date.class, this.kdtEntrys, "appDate.text");
		dataBinder.registerBinding("entrys.appRent", java.math.BigDecimal.class, this.kdtEntrys, "appRent.text");
		dataBinder.registerBinding("entrys.appPrincipal", java.math.BigDecimal.class, this.kdtEntrys, "appPrincipal.text");
		dataBinder.registerBinding("entrys.appInterest", java.math.BigDecimal.class, this.kdtEntrys, "appInterest.text");
		dataBinder.registerBinding("entrys.befPriNotOpenTax", java.math.BigDecimal.class, this.kdtEntrys, "befPriNotOpenTax.text");
		dataBinder.registerBinding("entrys.befIntNotOpenTax", java.math.BigDecimal.class, this.kdtEntrys, "befIntNotOpenTax.text");
		dataBinder.registerBinding("entrys.changePriTax", java.math.BigDecimal.class, this.kdtEntrys, "changePriTax.text");
		dataBinder.registerBinding("entrys.changeIntTax", java.math.BigDecimal.class, this.kdtEntrys, "changeIntTax.text");
		dataBinder.registerBinding("entrys.contractNo", java.lang.Object.class, this.kdtEntrys, "contractNo.text");
		dataBinder.registerBinding("entrys.lessee", java.lang.Object.class, this.kdtEntrys, "lessee.text");
		dataBinder.registerBinding("entrys.packetDate", java.util.Date.class, this.kdtEntrys, "packetDate.text");
		dataBinder.registerBinding("entrys.TenBizType", java.lang.Object.class, this.kdtEntrys, "TenBizType.text");
		dataBinder.registerBinding("entrys.befTax", java.lang.Object.class, this.kdtEntrys, "befTax.text");
		dataBinder.registerBinding("entrys.aftTax", java.lang.Object.class, this.kdtEntrys, "aftTax.text");
		dataBinder.registerBinding("entrys.superId", String.class, this.kdtEntrys, "superId.text");
		dataBinder.registerBinding("entrys.befTaxRate", java.math.BigDecimal.class, this.kdtEntrys, "befTaxRate.text");
		dataBinder.registerBinding("entrys.aftTaxRate", java.math.BigDecimal.class, this.kdtEntrys, "aftTaxRate.text");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("changeCount", int.class, this.txtchangeCount, "value");
		dataBinder.registerBinding("updateDate", java.util.Date.class, this.pkupdateDate, "value");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.RentTaxChangeEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.bills.RentTaxChangeInfo)ov;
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
		getValidateHelper().registerBindProperty("entrys.issue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appPrincipal", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.appInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.befPriNotOpenTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.befIntNotOpenTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.changePriTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.changeIntTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.contractNo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.lessee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.packetDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.TenBizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.befTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.aftTax", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.superId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.befTaxRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.aftTaxRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("changeCount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("updateDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("errorMsg4Voucher", ValidateHelper.ON_SAVE);    		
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
     * output kdtEntrys_editStopped method
     */
    protected void kdtEntrys_editStopped(com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent e) throws Exception
    {
    }

    /**
     * output kDUpdate_actionPerformed method
     */
    protected void kDUpdate_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDUpdateBasis_actionPerformed method
     */
    protected void kDUpdateBasis_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDTemplate_actionPerformed method
     */
    protected void kDTemplate_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output KDImport_actionPerformed method
     */
    protected void KDImport_actionPerformed(java.awt.event.ActionEvent e) throws Exception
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
    	sic.add(new SelectorItemInfo("entrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("entrys.issue"));
    	sic.add(new SelectorItemInfo("entrys.appDate"));
    	sic.add(new SelectorItemInfo("entrys.appRent"));
    	sic.add(new SelectorItemInfo("entrys.appPrincipal"));
    	sic.add(new SelectorItemInfo("entrys.appInterest"));
    	sic.add(new SelectorItemInfo("entrys.befPriNotOpenTax"));
    	sic.add(new SelectorItemInfo("entrys.befIntNotOpenTax"));
    	sic.add(new SelectorItemInfo("entrys.changePriTax"));
    	sic.add(new SelectorItemInfo("entrys.changeIntTax"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.contractNo.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.contractNo.id"));
			sic.add(new SelectorItemInfo("entrys.contractNo.number"));
			sic.add(new SelectorItemInfo("entrys.contractNo.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.lessee.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.lessee.id"));
			sic.add(new SelectorItemInfo("entrys.lessee.name"));
        	sic.add(new SelectorItemInfo("entrys.lessee.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.packetDate"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.TenBizType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.TenBizType.id"));
			sic.add(new SelectorItemInfo("entrys.TenBizType.name"));
        	sic.add(new SelectorItemInfo("entrys.TenBizType.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.befTax.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.befTax.id"));
			sic.add(new SelectorItemInfo("entrys.befTax.tax"));
			sic.add(new SelectorItemInfo("entrys.befTax.name"));
        	sic.add(new SelectorItemInfo("entrys.befTax.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.aftTax.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("entrys.aftTax.id"));
			sic.add(new SelectorItemInfo("entrys.aftTax.tax"));
			sic.add(new SelectorItemInfo("entrys.aftTax.name"));
        	sic.add(new SelectorItemInfo("entrys.aftTax.number"));
		}
    	sic.add(new SelectorItemInfo("entrys.superId"));
    	sic.add(new SelectorItemInfo("entrys.befTaxRate"));
    	sic.add(new SelectorItemInfo("entrys.aftTaxRate"));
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
        sic.add(new SelectorItemInfo("changeCount"));
        sic.add(new SelectorItemInfo("updateDate"));
        sic.add(new SelectorItemInfo("errorMsg4Voucher"));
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
     * output actionUpdateBasis_actionPerformed method
     */
    public void actionUpdateBasis_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionCreateVoucher_actionPerformed method
     */
    public void actionCreateVoucher_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionTemplate_actionPerformed method
     */
    public void actionTemplate_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionImport_actionPerformed method
     */
    public void actionImport_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionUpdateDtata_actionPerformed method
     */
    public void actionUpdateDtata_actionPerformed(ActionEvent e) throws Exception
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
	public RequestContext prepareActionUpdateBasis(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionUpdateBasis() {
    	return false;
    }
	public RequestContext prepareActionCreateVoucher(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionCreateVoucher() {
    	return false;
    }
	public RequestContext prepareActionTemplate(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionTemplate() {
    	return false;
    }
	public RequestContext prepareActionImport(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionImport() {
    	return false;
    }
	public RequestContext prepareActionUpdateDtata(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionUpdateDtata() {
    	return false;
    }

    /**
     * output ActionUpdateBasis class
     */     
    protected class ActionUpdateBasis extends ItemAction {     
    
        public ActionUpdateBasis()
        {
            this(null);
        }

        public ActionUpdateBasis(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionUpdateBasis.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionUpdateBasis.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionUpdateBasis.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractRentTaxChangeEditUI.this, "ActionUpdateBasis", "actionUpdateBasis_actionPerformed", e);
        }
    }

    /**
     * output ActionCreateVoucher class
     */     
    protected class ActionCreateVoucher extends ItemAction {     
    
        public ActionCreateVoucher()
        {
            this(null);
        }

        public ActionCreateVoucher(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionCreateVoucher.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionCreateVoucher.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionCreateVoucher.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractRentTaxChangeEditUI.this, "ActionCreateVoucher", "actionCreateVoucher_actionPerformed", e);
        }
    }

    /**
     * output ActionTemplate class
     */     
    protected class ActionTemplate extends ItemAction {     
    
        public ActionTemplate()
        {
            this(null);
        }

        public ActionTemplate(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionTemplate.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionTemplate.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionTemplate.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractRentTaxChangeEditUI.this, "ActionTemplate", "actionTemplate_actionPerformed", e);
        }
    }

    /**
     * output ActionImport class
     */     
    protected class ActionImport extends ItemAction {     
    
        public ActionImport()
        {
            this(null);
        }

        public ActionImport(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionImport.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImport.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImport.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractRentTaxChangeEditUI.this, "ActionImport", "actionImport_actionPerformed", e);
        }
    }

    /**
     * output ActionUpdateDtata class
     */     
    protected class ActionUpdateDtata extends ItemAction {     
    
        public ActionUpdateDtata()
        {
            this(null);
        }

        public ActionUpdateDtata(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionUpdateDtata.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionUpdateDtata.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionUpdateDtata.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractRentTaxChangeEditUI.this, "ActionUpdateDtata", "actionUpdateDtata_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "RentTaxChangeEditUI");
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
        return com.kingdee.eas.custom.bills.client.RentTaxChangeEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.RentTaxChangeFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.RentTaxChangeInfo objectValue = new com.kingdee.eas.custom.bills.RentTaxChangeInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/bills/RentTaxChange";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.bills.app.RentTaxChangeQuery");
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
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}