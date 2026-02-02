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
public abstract class AbstractReceiptPrintingBillEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractReceiptPrintingBillEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreceiptDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcostType;
    protected com.kingdee.bos.ctrl.swing.KDPanel printDetial;
    protected com.kingdee.bos.ctrl.swing.KDLabel labPrintBill;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisCancle;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contlessee;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreceiptType;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkreceiptDate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcostType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompanyID;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contInvoiceDescripiton;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpayType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiodNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contamount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisPrint;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprintNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenantStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdownUrl;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contaccViewUrl;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcosViewUrl;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompanyID;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtInvoiceDescripiton;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtpayType;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtperiodNumber;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtamount;
    protected com.kingdee.bos.ctrl.swing.KDTextArea kDDescription;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtprintNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttenantStr;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtdownUrl;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtaccViewUrl;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcosViewUrl;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtnumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtlessee;
    protected com.kingdee.bos.ctrl.swing.KDComboBox receiptType;
    protected com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractReceiptPrintingBillEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractReceiptPrintingBillEditUI.class.getName());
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
        this.contcontractNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contreceiptDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcostType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.printDetial = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.labPrintBill = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.chkisCancle = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contnumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contlessee = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contreceiptType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtcontractNumber = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkreceiptDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtcostType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.contcompanyID = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contInvoiceDescripiton = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpayType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiodNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contamount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisPrint = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contprintNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenantStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdownUrl = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contaccViewUrl = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcosViewUrl = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtcompanyID = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtInvoiceDescripiton = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtpayType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtperiodNumber = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtamount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.kDDescription = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.txtprintNumber = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttenantStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtdownUrl = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtaccViewUrl = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtcosViewUrl = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtnumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtlessee = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.receiptType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.contcontractNumber.setName("contcontractNumber");
        this.contreceiptDate.setName("contreceiptDate");
        this.contcostType.setName("contcostType");
        this.printDetial.setName("printDetial");
        this.labPrintBill.setName("labPrintBill");
        this.chkisCancle.setName("chkisCancle");
        this.contnumber.setName("contnumber");
        this.contlessee.setName("contlessee");
        this.contreceiptType.setName("contreceiptType");
        this.prmtcontractNumber.setName("prmtcontractNumber");
        this.pkreceiptDate.setName("pkreceiptDate");
        this.prmtcostType.setName("prmtcostType");
        this.contcompanyID.setName("contcompanyID");
        this.contInvoiceDescripiton.setName("contInvoiceDescripiton");
        this.contpayType.setName("contpayType");
        this.contperiodNumber.setName("contperiodNumber");
        this.contamount.setName("contamount");
        this.contDescription.setName("contDescription");
        this.chkisPrint.setName("chkisPrint");
        this.contprintNumber.setName("contprintNumber");
        this.conttenantStr.setName("conttenantStr");
        this.contdownUrl.setName("contdownUrl");
        this.contBizDate.setName("contBizDate");
        this.contaccViewUrl.setName("contaccViewUrl");
        this.contcosViewUrl.setName("contcosViewUrl");
        this.prmtcompanyID.setName("prmtcompanyID");
        this.txtInvoiceDescripiton.setName("txtInvoiceDescripiton");
        this.txtpayType.setName("txtpayType");
        this.txtperiodNumber.setName("txtperiodNumber");
        this.txtamount.setName("txtamount");
        this.kDDescription.setName("kDDescription");
        this.txtprintNumber.setName("txtprintNumber");
        this.txttenantStr.setName("txttenantStr");
        this.txtdownUrl.setName("txtdownUrl");
        this.pkBizDate.setName("pkBizDate");
        this.txtaccViewUrl.setName("txtaccViewUrl");
        this.txtcosViewUrl.setName("txtcosViewUrl");
        this.txtnumber.setName("txtnumber");
        this.prmtlessee.setName("prmtlessee");
        this.receiptType.setName("receiptType");
        // CoreUI		
        this.btnSubmit.setEnabled(false);		
        this.btnSubmit.setVisible(false);		
        this.btnFirst.setEnabled(false);		
        this.btnFirst.setVisible(false);		
        this.btnPre.setEnabled(false);		
        this.btnPre.setVisible(false);		
        this.btnNext.setEnabled(false);		
        this.btnNext.setVisible(false);		
        this.btnLast.setEnabled(false);		
        this.btnLast.setVisible(false);		
        this.menuItemFirst.setEnabled(false);		
        this.menuItemFirst.setVisible(false);		
        this.menuItemPre.setEnabled(false);		
        this.menuItemPre.setVisible(false);		
        this.menuItemNext.setEnabled(false);		
        this.menuItemNext.setVisible(false);		
        this.menuItemLast.setEnabled(false);		
        this.menuItemLast.setVisible(false);		
        this.btnAttachment.setEnabled(false);		
        this.btnAttachment.setVisible(false);		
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
        this.btnCopyLine.setVisible(false);		
        this.btnInsertLine.setVisible(false);		
        this.btnRemoveLine.setVisible(false);		
        this.btnAuditResult.setVisible(false);		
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
        this.menuItemTraceUp.setEnabled(false);		
        this.menuItemTraceDown.setVisible(false);		
        this.menuItemTraceDown.setEnabled(false);		
        this.menuTable1.setVisible(false);		
        this.menuItemAddLine.setVisible(false);		
        this.menuItemCopyLine.setVisible(false);		
        this.menuItemInsertLine.setVisible(false);		
        this.menuItemRemoveLine.setVisible(false);		
        this.menuItemViewSubmitProccess.setVisible(false);		
        this.menuItemViewDoProccess.setVisible(false);		
        this.MenuItemWFG.setVisible(false);		
        this.MenuItemWFG.setEnabled(false);		
        this.menuItemWorkFlowList.setEnabled(false);		
        this.menuItemWorkFlowList.setVisible(false);		
        this.menuItemMultiapprove.setEnabled(false);		
        this.menuItemMultiapprove.setVisible(false);		
        this.menuItemNextPerson.setEnabled(false);		
        this.menuItemNextPerson.setVisible(false);		
        this.menuItemAuditResult.setVisible(false);
        // contcontractNumber		
        this.contcontractNumber.setBoundLabelText(resHelper.getString("contcontractNumber.boundLabelText"));		
        this.contcontractNumber.setBoundLabelLength(100);		
        this.contcontractNumber.setBoundLabelUnderline(true);		
        this.contcontractNumber.setVisible(true);
        // contreceiptDate		
        this.contreceiptDate.setBoundLabelText(resHelper.getString("contreceiptDate.boundLabelText"));		
        this.contreceiptDate.setBoundLabelLength(100);		
        this.contreceiptDate.setBoundLabelUnderline(true);		
        this.contreceiptDate.setVisible(true);
        // contcostType		
        this.contcostType.setBoundLabelText(resHelper.getString("contcostType.boundLabelText"));		
        this.contcostType.setBoundLabelLength(100);		
        this.contcostType.setBoundLabelUnderline(true);		
        this.contcostType.setVisible(true);
        // printDetial		
        this.printDetial.setBorder(BorderFactory.createLineBorder(Color.black));
        // labPrintBill		
        this.labPrintBill.setText(resHelper.getString("labPrintBill.text"));		
        this.labPrintBill.setFont(resHelper.getFont("labPrintBill.font"));
        // chkisCancle		
        this.chkisCancle.setText(resHelper.getString("chkisCancle.text"));		
        this.chkisCancle.setVisible(true);		
        this.chkisCancle.setHorizontalAlignment(2);
        // contnumber		
        this.contnumber.setBoundLabelLength(100);		
        this.contnumber.setBoundLabelUnderline(true);		
        this.contnumber.setVisible(true);
        // contlessee		
        this.contlessee.setBoundLabelText(resHelper.getString("contlessee.boundLabelText"));		
        this.contlessee.setBoundLabelLength(100);		
        this.contlessee.setBoundLabelUnderline(true);		
        this.contlessee.setVisible(true);
        // contreceiptType		
        this.contreceiptType.setBoundLabelText(resHelper.getString("contreceiptType.boundLabelText"));		
        this.contreceiptType.setBoundLabelLength(100);		
        this.contreceiptType.setBoundLabelUnderline(true);		
        this.contreceiptType.setVisible(true);
        // prmtcontractNumber		
        this.prmtcontractNumber.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtcontractNumber.setEditable(true);		
        this.prmtcontractNumber.setDisplayFormat("$number$");		
        this.prmtcontractNumber.setEditFormat("$number$");		
        this.prmtcontractNumber.setCommitFormat("$number$");		
        this.prmtcontractNumber.setRequired(false);
        // pkreceiptDate		
        this.pkreceiptDate.setRequired(false);
        // prmtcostType		
        this.prmtcostType.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");		
        this.prmtcostType.setEditable(true);		
        this.prmtcostType.setDisplayFormat("$name$");		
        this.prmtcostType.setEditFormat("$number$");		
        this.prmtcostType.setCommitFormat("$number$");		
        this.prmtcostType.setRequired(false);
        // contcompanyID		
        this.contcompanyID.setBoundLabelText(resHelper.getString("contcompanyID.boundLabelText"));		
        this.contcompanyID.setBoundLabelLength(100);		
        this.contcompanyID.setBoundLabelUnderline(true);		
        this.contcompanyID.setVisible(true);
        // contInvoiceDescripiton		
        this.contInvoiceDescripiton.setBoundLabelText(resHelper.getString("contInvoiceDescripiton.boundLabelText"));		
        this.contInvoiceDescripiton.setBoundLabelLength(100);		
        this.contInvoiceDescripiton.setBoundLabelUnderline(true);		
        this.contInvoiceDescripiton.setVisible(true);
        // contpayType		
        this.contpayType.setBoundLabelText(resHelper.getString("contpayType.boundLabelText"));		
        this.contpayType.setBoundLabelLength(100);		
        this.contpayType.setBoundLabelUnderline(true);		
        this.contpayType.setVisible(true);
        // contperiodNumber		
        this.contperiodNumber.setBoundLabelText(resHelper.getString("contperiodNumber.boundLabelText"));		
        this.contperiodNumber.setBoundLabelLength(100);		
        this.contperiodNumber.setBoundLabelUnderline(true);		
        this.contperiodNumber.setVisible(true);
        // contamount		
        this.contamount.setBoundLabelText(resHelper.getString("contamount.boundLabelText"));		
        this.contamount.setBoundLabelLength(100);		
        this.contamount.setBoundLabelUnderline(true);		
        this.contamount.setVisible(true);
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);
        // chkisPrint		
        this.chkisPrint.setText(resHelper.getString("chkisPrint.text"));		
        this.chkisPrint.setVisible(true);		
        this.chkisPrint.setHorizontalAlignment(2);		
        this.chkisPrint.setEnabled(false);
        // contprintNumber		
        this.contprintNumber.setBoundLabelText(resHelper.getString("contprintNumber.boundLabelText"));		
        this.contprintNumber.setBoundLabelLength(100);		
        this.contprintNumber.setBoundLabelUnderline(true);
        // conttenantStr		
        this.conttenantStr.setBoundLabelText(resHelper.getString("conttenantStr.boundLabelText"));		
        this.conttenantStr.setBoundLabelLength(100);		
        this.conttenantStr.setBoundLabelUnderline(true);		
        this.conttenantStr.setVisible(true);
        // contdownUrl		
        this.contdownUrl.setBoundLabelText(resHelper.getString("contdownUrl.boundLabelText"));		
        this.contdownUrl.setBoundLabelLength(100);		
        this.contdownUrl.setBoundLabelUnderline(true);
        // contBizDate		
        this.contBizDate.setBoundLabelText(resHelper.getString("contBizDate.boundLabelText"));		
        this.contBizDate.setBoundLabelLength(100);		
        this.contBizDate.setBoundLabelUnderline(true);		
        this.contBizDate.setBoundLabelAlignment(7);		
        this.contBizDate.setVisible(true);
        // contaccViewUrl		
        this.contaccViewUrl.setBoundLabelText(resHelper.getString("contaccViewUrl.boundLabelText"));		
        this.contaccViewUrl.setBoundLabelLength(100);		
        this.contaccViewUrl.setBoundLabelUnderline(true);		
        this.contaccViewUrl.setVisible(true);
        // contcosViewUrl		
        this.contcosViewUrl.setBoundLabelText(resHelper.getString("contcosViewUrl.boundLabelText"));		
        this.contcosViewUrl.setBoundLabelLength(100);		
        this.contcosViewUrl.setBoundLabelUnderline(true);		
        this.contcosViewUrl.setVisible(true);
        // prmtcompanyID		
        this.prmtcompanyID.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompanyID.setEditable(true);		
        this.prmtcompanyID.setDisplayFormat("$name$");		
        this.prmtcompanyID.setEditFormat("$number$");		
        this.prmtcompanyID.setCommitFormat("$number$");		
        this.prmtcompanyID.setRequired(false);
        // txtInvoiceDescripiton		
        this.txtInvoiceDescripiton.setVisible(true);		
        this.txtInvoiceDescripiton.setHorizontalAlignment(2);		
        this.txtInvoiceDescripiton.setMaxLength(200);		
        this.txtInvoiceDescripiton.setRequired(false);
        // txtpayType		
        this.txtpayType.setVisible(true);		
        this.txtpayType.setHorizontalAlignment(2);		
        this.txtpayType.setMaxLength(100);		
        this.txtpayType.setRequired(false);
        // txtperiodNumber		
        this.txtperiodNumber.setHorizontalAlignment(2);		
        this.txtperiodNumber.setDataType(0);		
        this.txtperiodNumber.setSupportedEmpty(true);		
        this.txtperiodNumber.setRequired(false);
        // txtamount		
        this.txtamount.setHorizontalAlignment(2);		
        this.txtamount.setDataType(1);		
        this.txtamount.setSupportedEmpty(true);		
        this.txtamount.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtamount.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtamount.setPrecision(2);		
        this.txtamount.setRequired(false);
        // kDDescription
        // txtprintNumber		
        this.txtprintNumber.setVisible(true);		
        this.txtprintNumber.setHorizontalAlignment(2);		
        this.txtprintNumber.setDataType(0);		
        this.txtprintNumber.setSupportedEmpty(true);		
        this.txtprintNumber.setRequired(false);
        // txttenantStr		
        this.txttenantStr.setVisible(true);		
        this.txttenantStr.setHorizontalAlignment(2);		
        this.txttenantStr.setMaxLength(255);		
        this.txttenantStr.setRequired(false);
        // txtdownUrl		
        this.txtdownUrl.setVisible(true);		
        this.txtdownUrl.setHorizontalAlignment(2);		
        this.txtdownUrl.setMaxLength(250);		
        this.txtdownUrl.setRequired(false);		
        this.txtdownUrl.setEditable(false);
        // pkBizDate		
        this.pkBizDate.setEnabled(true);
        // txtaccViewUrl		
        this.txtaccViewUrl.setVisible(true);		
        this.txtaccViewUrl.setHorizontalAlignment(2);		
        this.txtaccViewUrl.setMaxLength(200);		
        this.txtaccViewUrl.setRequired(false);		
        this.txtaccViewUrl.setEditable(false);
        // txtcosViewUrl		
        this.txtcosViewUrl.setVisible(true);		
        this.txtcosViewUrl.setHorizontalAlignment(2);		
        this.txtcosViewUrl.setMaxLength(250);		
        this.txtcosViewUrl.setRequired(false);		
        this.txtcosViewUrl.setEditable(false);
        // txtnumber		
        this.txtnumber.setVisible(true);		
        this.txtnumber.setHorizontalAlignment(2);		
        this.txtnumber.setMaxLength(80);		
        this.txtnumber.setRequired(false);
        // prmtlessee		
        this.prmtlessee.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");		
        this.prmtlessee.setEditable(true);		
        this.prmtlessee.setDisplayFormat("$name$");		
        this.prmtlessee.setEditFormat("$number$");		
        this.prmtlessee.setCommitFormat("$number$");		
        this.prmtlessee.setRequired(false);
        // receiptType		
        this.receiptType.setVisible(true);		
        this.receiptType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.ReceiptTypeEnum").toArray());		
        this.receiptType.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {pkBizDate,kDDescription,prmtcontractNumber,prmtlessee,pkreceiptDate,txtamount,prmtcostType,txtperiodNumber,prmtcompanyID,txtInvoiceDescripiton,txtpayType,chkisPrint,txtprintNumber,chkisCancle,txttenantStr,txtdownUrl,txtnumber,receiptType,txtaccViewUrl,txtcosViewUrl}));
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
        this.setBounds(new Rectangle(0, 0, 668, 352));
        this.setLayout(null);
        contcontractNumber.setBounds(new Rectangle(41, 44, 270, 19));
        this.add(contcontractNumber, null);
        contreceiptDate.setBounds(new Rectangle(41, 72, 270, 19));
        this.add(contreceiptDate, null);
        contcostType.setBounds(new Rectangle(41, 101, 270, 19));
        this.add(contcostType, null);
        printDetial.setBounds(new Rectangle(24, 31, 633, 315));
        this.add(printDetial, null);
        labPrintBill.setBounds(new Rectangle(38, 3, 122, 30));
        this.add(labPrintBill, null);
        chkisCancle.setBounds(new Rectangle(559, 10, 82, 19));
        this.add(chkisCancle, null);
        contnumber.setBounds(new Rectangle(40, 8, 272, 19));
        this.add(contnumber, null);
        contlessee.setBounds(new Rectangle(347, 43, 270, 19));
        this.add(contlessee, null);
        contreceiptType.setBounds(new Rectangle(330, 8, 223, 19));
        this.add(contreceiptType, null);
        //contcontractNumber
        contcontractNumber.setBoundEditor(prmtcontractNumber);
        //contreceiptDate
        contreceiptDate.setBoundEditor(pkreceiptDate);
        //contcostType
        contcostType.setBoundEditor(prmtcostType);
        //printDetial
        printDetial.setLayout(null);        contcompanyID.setBounds(new Rectangle(16, 130, 270, 19));
        printDetial.add(contcompanyID, null);
        contInvoiceDescripiton.setBounds(new Rectangle(16, 196, 577, 19));
        printDetial.add(contInvoiceDescripiton, null);
        contpayType.setBounds(new Rectangle(323, 69, 270, 19));
        printDetial.add(contpayType, null);
        contperiodNumber.setBounds(new Rectangle(323, 100, 270, 19));
        printDetial.add(contperiodNumber, null);
        contamount.setBounds(new Rectangle(16, 100, 270, 19));
        printDetial.add(contamount, null);
        contDescription.setBounds(new Rectangle(16, 161, 576, 21));
        printDetial.add(contDescription, null);
        chkisPrint.setBounds(new Rectangle(323, 133, 109, 19));
        printDetial.add(chkisPrint, null);
        contprintNumber.setBounds(new Rectangle(415, 130, 178, 19));
        printDetial.add(contprintNumber, null);
        conttenantStr.setBounds(new Rectangle(322, 11, 270, 19));
        printDetial.add(conttenantStr, null);
        contdownUrl.setBounds(new Rectangle(16, 282, 578, 19));
        printDetial.add(contdownUrl, null);
        contBizDate.setBounds(new Rectangle(322, 41, 270, 19));
        printDetial.add(contBizDate, null);
        contaccViewUrl.setBounds(new Rectangle(16, 253, 580, 19));
        printDetial.add(contaccViewUrl, null);
        contcosViewUrl.setBounds(new Rectangle(16, 224, 580, 19));
        printDetial.add(contcosViewUrl, null);
        //contcompanyID
        contcompanyID.setBoundEditor(prmtcompanyID);
        //contInvoiceDescripiton
        contInvoiceDescripiton.setBoundEditor(txtInvoiceDescripiton);
        //contpayType
        contpayType.setBoundEditor(txtpayType);
        //contperiodNumber
        contperiodNumber.setBoundEditor(txtperiodNumber);
        //contamount
        contamount.setBoundEditor(txtamount);
        //contDescription
        contDescription.setBoundEditor(kDDescription);
        //contprintNumber
        contprintNumber.setBoundEditor(txtprintNumber);
        //conttenantStr
        conttenantStr.setBoundEditor(txttenantStr);
        //contdownUrl
        contdownUrl.setBoundEditor(txtdownUrl);
        //contBizDate
        contBizDate.setBoundEditor(pkBizDate);
        //contaccViewUrl
        contaccViewUrl.setBoundEditor(txtaccViewUrl);
        //contcosViewUrl
        contcosViewUrl.setBoundEditor(txtcosViewUrl);
        //contnumber
        contnumber.setBoundEditor(txtnumber);
        //contlessee
        contlessee.setBoundEditor(prmtlessee);
        //contreceiptType
        contreceiptType.setBoundEditor(receiptType);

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
		dataBinder.registerBinding("isCancle", boolean.class, this.chkisCancle, "selected");
		dataBinder.registerBinding("contractNumber", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontractNumber, "data");
		dataBinder.registerBinding("receiptDate", java.util.Date.class, this.pkreceiptDate, "value");
		dataBinder.registerBinding("costType", com.kingdee.eas.custom.basedata.CostTypeInfo.class, this.prmtcostType, "data");
		dataBinder.registerBinding("isPrint", boolean.class, this.chkisPrint, "selected");
		dataBinder.registerBinding("companyID", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompanyID, "data");
		dataBinder.registerBinding("InvoiceDescripiton", String.class, this.txtInvoiceDescripiton, "text");
		dataBinder.registerBinding("payType", String.class, this.txtpayType, "text");
		dataBinder.registerBinding("periodNumber", int.class, this.txtperiodNumber, "value");
		dataBinder.registerBinding("amount", java.math.BigDecimal.class, this.txtamount, "value");
		dataBinder.registerBinding("description", String.class, this.kDDescription, "text");
		dataBinder.registerBinding("printNumber", int.class, this.txtprintNumber, "value");
		dataBinder.registerBinding("tenantStr", String.class, this.txttenantStr, "text");
		dataBinder.registerBinding("downUrl", String.class, this.txtdownUrl, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("accViewUrl", String.class, this.txtaccViewUrl, "text");
		dataBinder.registerBinding("cosViewUrl", String.class, this.txtcosViewUrl, "text");
		dataBinder.registerBinding("number", String.class, this.txtnumber, "text");
		dataBinder.registerBinding("lessee", com.kingdee.eas.basedata.master.cssp.CustomerInfo.class, this.prmtlessee, "data");
		dataBinder.registerBinding("receiptType", com.kingdee.eas.custom.businessbills.ReceiptTypeEnum.class, this.receiptType, "selectedItem");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.ReceiptPrintingBillEditUIHandler";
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
        this.pkBizDate.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo)ov;
    }

    /**
     * output loadFields method
     */
    public void loadFields()
    {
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
		getValidateHelper().registerBindProperty("isCancle", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("receiptDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isPrint", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("companyID", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("InvoiceDescripiton", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("payType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("periodNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("amount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("printNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenantStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("downUrl", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("accViewUrl", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("cosViewUrl", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lessee", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("receiptType", ValidateHelper.ON_SAVE);    		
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
        sic.add(new SelectorItemInfo("isCancle"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("contractNumber.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("contractNumber.id"));
        	sic.add(new SelectorItemInfo("contractNumber.number"));
        	sic.add(new SelectorItemInfo("contractNumber.name"));
		}
        sic.add(new SelectorItemInfo("receiptDate"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("costType.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("costType.id"));
        	sic.add(new SelectorItemInfo("costType.number"));
        	sic.add(new SelectorItemInfo("costType.name"));
		}
        sic.add(new SelectorItemInfo("isPrint"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("companyID.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("companyID.id"));
        	sic.add(new SelectorItemInfo("companyID.number"));
        	sic.add(new SelectorItemInfo("companyID.name"));
		}
        sic.add(new SelectorItemInfo("InvoiceDescripiton"));
        sic.add(new SelectorItemInfo("payType"));
        sic.add(new SelectorItemInfo("periodNumber"));
        sic.add(new SelectorItemInfo("amount"));
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("printNumber"));
        sic.add(new SelectorItemInfo("tenantStr"));
        sic.add(new SelectorItemInfo("downUrl"));
        sic.add(new SelectorItemInfo("bizDate"));
        sic.add(new SelectorItemInfo("accViewUrl"));
        sic.add(new SelectorItemInfo("cosViewUrl"));
        sic.add(new SelectorItemInfo("number"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("lessee.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("lessee.id"));
        	sic.add(new SelectorItemInfo("lessee.number"));
        	sic.add(new SelectorItemInfo("lessee.name"));
		}
        sic.add(new SelectorItemInfo("receiptType"));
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
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "ReceiptPrintingBillEditUI");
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
        return com.kingdee.eas.custom.businessbills.client.ReceiptPrintingBillEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo objectValue = new com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/ReceiptPrintingBill";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.ReceiptPrintingBillQuery");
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
		vo.put("receiptType","0");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}