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
public abstract class AbstractTaxRateChangeEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractTaxRateChangeEditUI.class);
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteffectiveDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbusinessType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conthireDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continternalRate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpreVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contoffVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcreateDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbeforeTaxTotalAmt;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contafterTaxTotalAmt;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrentTotalAmt;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalTaxDifferences;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcustomer;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteffectPeriod;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNo;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsourceSys;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkeffectiveDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDComboBox businessType;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkhireDate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtinternalRate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtpreVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtoffVoucherNum;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkcreateDate;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtbeforeTaxTotalAmt;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtafterTaxTotalAmt;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtrentTotalAmt;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalTaxDifferences;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcustomer;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmteffectPeriod;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontractNo;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsourceSys;
    protected com.kingdee.eas.custom.businessbills.TaxRateChangeInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractTaxRateChangeEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractTaxRateChangeEditUI.class.getName());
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
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.contCreator = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCreateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateUser = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteffectiveDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbusinessType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conthireDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continternalRate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpreVoucherNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contoffVoucherNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcreateDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbeforeTaxTotalAmt = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contafterTaxTotalAmt = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrentTotalAmt = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalTaxDifferences = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcustomer = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteffectPeriod = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNo = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsourceSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkeffectiveDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtcontractNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.businessType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.pkhireDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtinternalRate = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtpreVoucherNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtoffVoucherNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkcreateDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtbeforeTaxTotalAmt = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtafterTaxTotalAmt = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtrentTotalAmt = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalTaxDifferences = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtcustomer = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmteffectPeriod = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcontractNo = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtsourceSys = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kdtEntrys.setName("kdtEntrys");
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.conteffectiveDate.setName("conteffectiveDate");
        this.contcontractNumber.setName("contcontractNumber");
        this.contbusinessType.setName("contbusinessType");
        this.conthireDate.setName("conthireDate");
        this.continternalRate.setName("continternalRate");
        this.contpreVoucherNum.setName("contpreVoucherNum");
        this.contoffVoucherNum.setName("contoffVoucherNum");
        this.contcreateDate.setName("contcreateDate");
        this.contbeforeTaxTotalAmt.setName("contbeforeTaxTotalAmt");
        this.contafterTaxTotalAmt.setName("contafterTaxTotalAmt");
        this.contrentTotalAmt.setName("contrentTotalAmt");
        this.conttotalTaxDifferences.setName("conttotalTaxDifferences");
        this.contcustomer.setName("contcustomer");
        this.contcompany.setName("contcompany");
        this.conteffectPeriod.setName("conteffectPeriod");
        this.contcontractNo.setName("contcontractNo");
        this.contsourceSys.setName("contsourceSys");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.pkeffectiveDate.setName("pkeffectiveDate");
        this.txtcontractNumber.setName("txtcontractNumber");
        this.businessType.setName("businessType");
        this.pkhireDate.setName("pkhireDate");
        this.txtinternalRate.setName("txtinternalRate");
        this.txtpreVoucherNum.setName("txtpreVoucherNum");
        this.txtoffVoucherNum.setName("txtoffVoucherNum");
        this.pkcreateDate.setName("pkcreateDate");
        this.txtbeforeTaxTotalAmt.setName("txtbeforeTaxTotalAmt");
        this.txtafterTaxTotalAmt.setName("txtafterTaxTotalAmt");
        this.txtrentTotalAmt.setName("txtrentTotalAmt");
        this.txttotalTaxDifferences.setName("txttotalTaxDifferences");
        this.prmtcustomer.setName("prmtcustomer");
        this.prmtcompany.setName("prmtcompany");
        this.prmteffectPeriod.setName("prmteffectPeriod");
        this.prmtcontractNo.setName("prmtcontractNo");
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
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol7\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"term\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"principal\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"rent\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"interest\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"beforeTaxAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"afterTaxAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"taxDifferences\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol7\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{term}</t:Cell><t:Cell>$Resource{principal}</t:Cell><t:Cell>$Resource{rent}</t:Cell><t:Cell>$Resource{interest}</t:Cell><t:Cell>$Resource{beforeTaxAmount}</t:Cell><t:Cell>$Resource{afterTaxAmount}</t:Cell><t:Cell>$Resource{taxDifferences}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));

                this.kdtEntrys.putBindContents("editData",new String[] {"id","term","principal","rent","interest","beforeTaxAmount","afterTaxAmount","taxDifferences"});


        this.kdtEntrys.checkParsed();
        KDTextField kdtEntrys_term_TextField = new KDTextField();
        kdtEntrys_term_TextField.setName("kdtEntrys_term_TextField");
        kdtEntrys_term_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntrys_term_CellEditor = new KDTDefaultCellEditor(kdtEntrys_term_TextField);
        this.kdtEntrys.getColumn("term").setEditor(kdtEntrys_term_CellEditor);
        KDFormattedTextField kdtEntrys_principal_TextField = new KDFormattedTextField();
        kdtEntrys_principal_TextField.setName("kdtEntrys_principal_TextField");
        kdtEntrys_principal_TextField.setVisible(true);
        kdtEntrys_principal_TextField.setEditable(true);
        kdtEntrys_principal_TextField.setHorizontalAlignment(2);
        kdtEntrys_principal_TextField.setDataType(1);
        	kdtEntrys_principal_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_principal_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_principal_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_principal_CellEditor = new KDTDefaultCellEditor(kdtEntrys_principal_TextField);
        this.kdtEntrys.getColumn("principal").setEditor(kdtEntrys_principal_CellEditor);
        KDFormattedTextField kdtEntrys_rent_TextField = new KDFormattedTextField();
        kdtEntrys_rent_TextField.setName("kdtEntrys_rent_TextField");
        kdtEntrys_rent_TextField.setVisible(true);
        kdtEntrys_rent_TextField.setEditable(true);
        kdtEntrys_rent_TextField.setHorizontalAlignment(2);
        kdtEntrys_rent_TextField.setDataType(1);
        	kdtEntrys_rent_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_rent_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_rent_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_rent_CellEditor = new KDTDefaultCellEditor(kdtEntrys_rent_TextField);
        this.kdtEntrys.getColumn("rent").setEditor(kdtEntrys_rent_CellEditor);
        KDFormattedTextField kdtEntrys_interest_TextField = new KDFormattedTextField();
        kdtEntrys_interest_TextField.setName("kdtEntrys_interest_TextField");
        kdtEntrys_interest_TextField.setVisible(true);
        kdtEntrys_interest_TextField.setEditable(true);
        kdtEntrys_interest_TextField.setHorizontalAlignment(2);
        kdtEntrys_interest_TextField.setDataType(1);
        	kdtEntrys_interest_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_interest_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_interest_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_interest_CellEditor = new KDTDefaultCellEditor(kdtEntrys_interest_TextField);
        this.kdtEntrys.getColumn("interest").setEditor(kdtEntrys_interest_CellEditor);
        KDFormattedTextField kdtEntrys_beforeTaxAmount_TextField = new KDFormattedTextField();
        kdtEntrys_beforeTaxAmount_TextField.setName("kdtEntrys_beforeTaxAmount_TextField");
        kdtEntrys_beforeTaxAmount_TextField.setVisible(true);
        kdtEntrys_beforeTaxAmount_TextField.setEditable(true);
        kdtEntrys_beforeTaxAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_beforeTaxAmount_TextField.setDataType(1);
        	kdtEntrys_beforeTaxAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_beforeTaxAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_beforeTaxAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_beforeTaxAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_beforeTaxAmount_TextField);
        this.kdtEntrys.getColumn("beforeTaxAmount").setEditor(kdtEntrys_beforeTaxAmount_CellEditor);
        KDFormattedTextField kdtEntrys_afterTaxAmount_TextField = new KDFormattedTextField();
        kdtEntrys_afterTaxAmount_TextField.setName("kdtEntrys_afterTaxAmount_TextField");
        kdtEntrys_afterTaxAmount_TextField.setVisible(true);
        kdtEntrys_afterTaxAmount_TextField.setEditable(true);
        kdtEntrys_afterTaxAmount_TextField.setHorizontalAlignment(2);
        kdtEntrys_afterTaxAmount_TextField.setDataType(1);
        	kdtEntrys_afterTaxAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E26"));
        	kdtEntrys_afterTaxAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E26"));
        kdtEntrys_afterTaxAmount_TextField.setPrecision(2);
        KDTDefaultCellEditor kdtEntrys_afterTaxAmount_CellEditor = new KDTDefaultCellEditor(kdtEntrys_afterTaxAmount_TextField);
        this.kdtEntrys.getColumn("afterTaxAmount").setEditor(kdtEntrys_afterTaxAmount_CellEditor);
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
        // conteffectiveDate		
        this.conteffectiveDate.setBoundLabelText(resHelper.getString("conteffectiveDate.boundLabelText"));		
        this.conteffectiveDate.setBoundLabelLength(100);		
        this.conteffectiveDate.setBoundLabelUnderline(true);		
        this.conteffectiveDate.setVisible(true);
        // contcontractNumber		
        this.contcontractNumber.setBoundLabelText(resHelper.getString("contcontractNumber.boundLabelText"));		
        this.contcontractNumber.setBoundLabelLength(100);		
        this.contcontractNumber.setBoundLabelUnderline(true);		
        this.contcontractNumber.setVisible(true);
        // contbusinessType		
        this.contbusinessType.setBoundLabelText(resHelper.getString("contbusinessType.boundLabelText"));		
        this.contbusinessType.setBoundLabelLength(100);		
        this.contbusinessType.setBoundLabelUnderline(true);		
        this.contbusinessType.setVisible(true);
        // conthireDate		
        this.conthireDate.setBoundLabelText(resHelper.getString("conthireDate.boundLabelText"));		
        this.conthireDate.setBoundLabelLength(100);		
        this.conthireDate.setBoundLabelUnderline(true);		
        this.conthireDate.setVisible(true);
        // continternalRate		
        this.continternalRate.setBoundLabelText(resHelper.getString("continternalRate.boundLabelText"));		
        this.continternalRate.setBoundLabelLength(100);		
        this.continternalRate.setBoundLabelUnderline(true);		
        this.continternalRate.setVisible(false);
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
        // contcreateDate		
        this.contcreateDate.setBoundLabelText(resHelper.getString("contcreateDate.boundLabelText"));		
        this.contcreateDate.setBoundLabelLength(100);		
        this.contcreateDate.setBoundLabelUnderline(true);		
        this.contcreateDate.setVisible(false);
        // contbeforeTaxTotalAmt		
        this.contbeforeTaxTotalAmt.setBoundLabelText(resHelper.getString("contbeforeTaxTotalAmt.boundLabelText"));		
        this.contbeforeTaxTotalAmt.setBoundLabelLength(100);		
        this.contbeforeTaxTotalAmt.setBoundLabelUnderline(true);		
        this.contbeforeTaxTotalAmt.setVisible(true);
        // contafterTaxTotalAmt		
        this.contafterTaxTotalAmt.setBoundLabelText(resHelper.getString("contafterTaxTotalAmt.boundLabelText"));		
        this.contafterTaxTotalAmt.setBoundLabelLength(100);		
        this.contafterTaxTotalAmt.setBoundLabelUnderline(true);		
        this.contafterTaxTotalAmt.setVisible(true);
        // contrentTotalAmt		
        this.contrentTotalAmt.setBoundLabelText(resHelper.getString("contrentTotalAmt.boundLabelText"));		
        this.contrentTotalAmt.setBoundLabelLength(100);		
        this.contrentTotalAmt.setBoundLabelUnderline(true);		
        this.contrentTotalAmt.setVisible(true);
        // conttotalTaxDifferences		
        this.conttotalTaxDifferences.setBoundLabelText(resHelper.getString("conttotalTaxDifferences.boundLabelText"));		
        this.conttotalTaxDifferences.setBoundLabelLength(100);		
        this.conttotalTaxDifferences.setBoundLabelUnderline(true);		
        this.conttotalTaxDifferences.setVisible(true);
        // contcustomer		
        this.contcustomer.setBoundLabelText(resHelper.getString("contcustomer.boundLabelText"));		
        this.contcustomer.setBoundLabelLength(100);		
        this.contcustomer.setBoundLabelUnderline(true);		
        this.contcustomer.setVisible(true);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(false);
        // conteffectPeriod		
        this.conteffectPeriod.setBoundLabelText(resHelper.getString("conteffectPeriod.boundLabelText"));		
        this.conteffectPeriod.setBoundLabelLength(100);		
        this.conteffectPeriod.setBoundLabelUnderline(true);		
        this.conteffectPeriod.setVisible(true);
        // contcontractNo		
        this.contcontractNo.setBoundLabelText(resHelper.getString("contcontractNo.boundLabelText"));		
        this.contcontractNo.setBoundLabelLength(100);		
        this.contcontractNo.setBoundLabelUnderline(true);		
        this.contcontractNo.setVisible(true);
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
        this.kDDateCreateTime.setOpaque(true);		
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
        this.txtNumber.setVisible(false);
        // pkBizDate		
        this.pkBizDate.setEnabled(true);		
        this.pkBizDate.setVisible(false);
        // txtDescription		
        this.txtDescription.setMaxLength(80);		
        this.txtDescription.setVisible(false);
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);		
        this.prmtAuditor.setVisible(false);
        // pkeffectiveDate		
        this.pkeffectiveDate.setRequired(false);
        // txtcontractNumber		
        this.txtcontractNumber.setHorizontalAlignment(2);		
        this.txtcontractNumber.setMaxLength(255);		
        this.txtcontractNumber.setRequired(false);
        // businessType		
        this.businessType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.businessType").toArray());		
        this.businessType.setRequired(false);
        // pkhireDate		
        this.pkhireDate.setRequired(false);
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
        this.txtpreVoucherNum.setMaxLength(255);		
        this.txtpreVoucherNum.setRequired(false);
        // txtoffVoucherNum		
        this.txtoffVoucherNum.setHorizontalAlignment(2);		
        this.txtoffVoucherNum.setMaxLength(255);		
        this.txtoffVoucherNum.setRequired(false);
        // pkcreateDate		
        this.pkcreateDate.setRequired(false);		
        this.pkcreateDate.setVisible(false);
        // txtbeforeTaxTotalAmt		
        this.txtbeforeTaxTotalAmt.setHorizontalAlignment(2);		
        this.txtbeforeTaxTotalAmt.setDataType(1);		
        this.txtbeforeTaxTotalAmt.setSupportedEmpty(true);		
        this.txtbeforeTaxTotalAmt.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtbeforeTaxTotalAmt.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtbeforeTaxTotalAmt.setPrecision(2);		
        this.txtbeforeTaxTotalAmt.setRequired(false);
        // txtafterTaxTotalAmt		
        this.txtafterTaxTotalAmt.setHorizontalAlignment(2);		
        this.txtafterTaxTotalAmt.setDataType(1);		
        this.txtafterTaxTotalAmt.setSupportedEmpty(true);		
        this.txtafterTaxTotalAmt.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtafterTaxTotalAmt.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtafterTaxTotalAmt.setPrecision(2);		
        this.txtafterTaxTotalAmt.setRequired(false);
        // txtrentTotalAmt		
        this.txtrentTotalAmt.setHorizontalAlignment(2);		
        this.txtrentTotalAmt.setDataType(1);		
        this.txtrentTotalAmt.setSupportedEmpty(true);		
        this.txtrentTotalAmt.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txtrentTotalAmt.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txtrentTotalAmt.setPrecision(2);		
        this.txtrentTotalAmt.setRequired(false);
        // txttotalTaxDifferences		
        this.txttotalTaxDifferences.setHorizontalAlignment(2);		
        this.txttotalTaxDifferences.setDataType(1);		
        this.txttotalTaxDifferences.setSupportedEmpty(true);		
        this.txttotalTaxDifferences.setMinimumValue( new java.math.BigDecimal("-1.0E26"));		
        this.txttotalTaxDifferences.setMaximumValue( new java.math.BigDecimal("1.0E26"));		
        this.txttotalTaxDifferences.setPrecision(2);		
        this.txttotalTaxDifferences.setRequired(false);
        // prmtcustomer		
        this.prmtcustomer.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");		
        this.prmtcustomer.setEditable(true);		
        this.prmtcustomer.setDisplayFormat("$name$");		
        this.prmtcustomer.setEditFormat("$number$");		
        this.prmtcustomer.setCommitFormat("$number$");		
        this.prmtcustomer.setRequired(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$number$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // prmteffectPeriod		
        this.prmteffectPeriod.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7PeriodQuery");		
        this.prmteffectPeriod.setEditable(true);		
        this.prmteffectPeriod.setDisplayFormat("$number$");		
        this.prmteffectPeriod.setEditFormat("$number$");		
        this.prmteffectPeriod.setCommitFormat("$number$");		
        this.prmteffectPeriod.setRequired(false);
        // prmtcontractNo		
        this.prmtcontractNo.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtcontractNo.setEditable(true);		
        this.prmtcontractNo.setDisplayFormat("$number$");		
        this.prmtcontractNo.setEditFormat("$number$");		
        this.prmtcontractNo.setCommitFormat("$number$");		
        this.prmtcontractNo.setRequired(false);
        // txtsourceSys		
        this.txtsourceSys.setVisible(false);		
        this.txtsourceSys.setHorizontalAlignment(2);		
        this.txtsourceSys.setMaxLength(100);		
        this.txtsourceSys.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {pkeffectiveDate,txtcontractNumber,businessType,pkhireDate,txtinternalRate,txtpreVoucherNum,txtoffVoucherNum,kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txtNumber,pkcreateDate,txtbeforeTaxTotalAmt,txtafterTaxTotalAmt,txtrentTotalAmt,txttotalTaxDifferences,prmtcustomer,prmtcompany,prmteffectPeriod,prmtcontractNo,txtsourceSys,kdtEntrys}));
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
        kdtEntrys.setBounds(new Rectangle(12, 129, 991, 487));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.businessbills.TaxRateChangeEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, new KDLayout.Constraints(12, 129, 991, 487, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        contCreator.setBounds(new Rectangle(293, 810, 270, 19));
        this.add(contCreator, new KDLayout.Constraints(293, 810, 270, 19, 0));
        contCreateTime.setBounds(new Rectangle(583, 811, 270, 19));
        this.add(contCreateTime, new KDLayout.Constraints(583, 811, 270, 19, 0));
        contLastUpdateUser.setBounds(new Rectangle(10, 840, 270, 19));
        this.add(contLastUpdateUser, new KDLayout.Constraints(10, 840, 270, 19, 0));
        contLastUpdateTime.setBounds(new Rectangle(294, 842, 270, 19));
        this.add(contLastUpdateTime, new KDLayout.Constraints(294, 842, 270, 19, 0));
        contNumber.setBounds(new Rectangle(8, 776, 270, 19));
        this.add(contNumber, new KDLayout.Constraints(8, 776, 270, 19, 0));
        contBizDate.setBounds(new Rectangle(292, 777, 270, 19));
        this.add(contBizDate, new KDLayout.Constraints(292, 777, 270, 19, 0));
        contDescription.setBounds(new Rectangle(581, 779, 270, 19));
        this.add(contDescription, new KDLayout.Constraints(581, 779, 270, 19, 0));
        contAuditor.setBounds(new Rectangle(8, 809, 270, 19));
        this.add(contAuditor, new KDLayout.Constraints(8, 809, 270, 19, 0));
        conteffectiveDate.setBounds(new Rectangle(356, 6, 270, 19));
        this.add(conteffectiveDate, new KDLayout.Constraints(356, 6, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcontractNumber.setBounds(new Rectangle(10, 30, 270, 19));
        this.add(contcontractNumber, new KDLayout.Constraints(10, 30, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbusinessType.setBounds(new Rectangle(356, 30, 270, 19));
        this.add(contbusinessType, new KDLayout.Constraints(356, 30, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conthireDate.setBounds(new Rectangle(10, 54, 270, 19));
        this.add(conthireDate, new KDLayout.Constraints(10, 54, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continternalRate.setBounds(new Rectangle(701, 102, 270, 19));
        this.add(continternalRate, new KDLayout.Constraints(701, 102, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contpreVoucherNum.setBounds(new Rectangle(10, 102, 270, 19));
        this.add(contpreVoucherNum, new KDLayout.Constraints(10, 102, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contoffVoucherNum.setBounds(new Rectangle(356, 102, 270, 19));
        this.add(contoffVoucherNum, new KDLayout.Constraints(356, 102, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcreateDate.setBounds(new Rectangle(702, 30, 270, 19));
        this.add(contcreateDate, new KDLayout.Constraints(702, 30, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbeforeTaxTotalAmt.setBounds(new Rectangle(10, 78, 270, 19));
        this.add(contbeforeTaxTotalAmt, new KDLayout.Constraints(10, 78, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contafterTaxTotalAmt.setBounds(new Rectangle(356, 78, 270, 19));
        this.add(contafterTaxTotalAmt, new KDLayout.Constraints(356, 78, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrentTotalAmt.setBounds(new Rectangle(702, 54, 270, 19));
        this.add(contrentTotalAmt, new KDLayout.Constraints(702, 54, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttotalTaxDifferences.setBounds(new Rectangle(702, 78, 270, 19));
        this.add(conttotalTaxDifferences, new KDLayout.Constraints(702, 78, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcustomer.setBounds(new Rectangle(356, 54, 270, 19));
        this.add(contcustomer, new KDLayout.Constraints(356, 54, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcompany.setBounds(new Rectangle(853, 112, 270, 19));
        this.add(contcompany, new KDLayout.Constraints(853, 112, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conteffectPeriod.setBounds(new Rectangle(702, 6, 270, 19));
        this.add(conteffectPeriod, new KDLayout.Constraints(702, 6, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcontractNo.setBounds(new Rectangle(10, 6, 270, 19));
        this.add(contcontractNo, new KDLayout.Constraints(10, 6, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contsourceSys.setBounds(new Rectangle(0, 0, 270, 19));
        this.add(contsourceSys, new KDLayout.Constraints(0, 0, 270, 19, 0));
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
        //conteffectiveDate
        conteffectiveDate.setBoundEditor(pkeffectiveDate);
        //contcontractNumber
        contcontractNumber.setBoundEditor(txtcontractNumber);
        //contbusinessType
        contbusinessType.setBoundEditor(businessType);
        //conthireDate
        conthireDate.setBoundEditor(pkhireDate);
        //continternalRate
        continternalRate.setBoundEditor(txtinternalRate);
        //contpreVoucherNum
        contpreVoucherNum.setBoundEditor(txtpreVoucherNum);
        //contoffVoucherNum
        contoffVoucherNum.setBoundEditor(txtoffVoucherNum);
        //contcreateDate
        contcreateDate.setBoundEditor(pkcreateDate);
        //contbeforeTaxTotalAmt
        contbeforeTaxTotalAmt.setBoundEditor(txtbeforeTaxTotalAmt);
        //contafterTaxTotalAmt
        contafterTaxTotalAmt.setBoundEditor(txtafterTaxTotalAmt);
        //contrentTotalAmt
        contrentTotalAmt.setBoundEditor(txtrentTotalAmt);
        //conttotalTaxDifferences
        conttotalTaxDifferences.setBoundEditor(txttotalTaxDifferences);
        //contcustomer
        contcustomer.setBoundEditor(prmtcustomer);
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //conteffectPeriod
        conteffectPeriod.setBoundEditor(prmteffectPeriod);
        //contcontractNo
        contcontractNo.setBoundEditor(prmtcontractNo);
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
		dataBinder.registerBinding("entrys.id", com.kingdee.bos.util.BOSUuid.class, this.kdtEntrys, "id.text");
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.businessbills.TaxRateChangeEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.rent", java.math.BigDecimal.class, this.kdtEntrys, "rent.text");
		dataBinder.registerBinding("entrys.term", String.class, this.kdtEntrys, "term.text");
		dataBinder.registerBinding("entrys.principal", java.math.BigDecimal.class, this.kdtEntrys, "principal.text");
		dataBinder.registerBinding("entrys.interest", java.math.BigDecimal.class, this.kdtEntrys, "interest.text");
		dataBinder.registerBinding("entrys.beforeTaxAmount", java.math.BigDecimal.class, this.kdtEntrys, "beforeTaxAmount.text");
		dataBinder.registerBinding("entrys.afterTaxAmount", java.math.BigDecimal.class, this.kdtEntrys, "afterTaxAmount.text");
		dataBinder.registerBinding("entrys.taxDifferences", java.math.BigDecimal.class, this.kdtEntrys, "taxDifferences.text");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("effectiveDate", java.util.Date.class, this.pkeffectiveDate, "value");
		dataBinder.registerBinding("contractNumber", String.class, this.txtcontractNumber, "text");
		dataBinder.registerBinding("businessType", com.kingdee.eas.custom.businessbills.businessType.class, this.businessType, "selectedItem");
		dataBinder.registerBinding("hireDate", java.util.Date.class, this.pkhireDate, "value");
		dataBinder.registerBinding("internalRate", java.math.BigDecimal.class, this.txtinternalRate, "value");
		dataBinder.registerBinding("preVoucherNum", String.class, this.txtpreVoucherNum, "text");
		dataBinder.registerBinding("offVoucherNum", String.class, this.txtoffVoucherNum, "text");
		dataBinder.registerBinding("createDate", java.util.Date.class, this.pkcreateDate, "value");
		dataBinder.registerBinding("beforeTaxTotalAmt", java.math.BigDecimal.class, this.txtbeforeTaxTotalAmt, "value");
		dataBinder.registerBinding("afterTaxTotalAmt", java.math.BigDecimal.class, this.txtafterTaxTotalAmt, "value");
		dataBinder.registerBinding("rentTotalAmt", java.math.BigDecimal.class, this.txtrentTotalAmt, "value");
		dataBinder.registerBinding("totalTaxDifferences", java.math.BigDecimal.class, this.txttotalTaxDifferences, "value");
		dataBinder.registerBinding("customer", com.kingdee.eas.basedata.master.cssp.CustomerInfo.class, this.prmtcustomer, "data");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("effectPeriod", com.kingdee.eas.basedata.assistant.PeriodInfo.class, this.prmteffectPeriod, "data");
		dataBinder.registerBinding("contractNo", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontractNo, "data");
		dataBinder.registerBinding("sourceSys", String.class, this.txtsourceSys, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.TaxRateChangeEditUIHandler";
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
        this.pkeffectiveDate.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.businessbills.TaxRateChangeInfo)ov;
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
		getValidateHelper().registerBindProperty("entrys.rent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.term", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.principal", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.interest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.beforeTaxAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.afterTaxAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.taxDifferences", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("effectiveDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("businessType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("hireDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("internalRate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("preVoucherNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("offVoucherNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("beforeTaxTotalAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("afterTaxTotalAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("rentTotalAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalTaxDifferences", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("customer", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("effectPeriod", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNo", ValidateHelper.ON_SAVE);    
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
    	sic.add(new SelectorItemInfo("entrys.id"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("entrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("entrys.rent"));
    	sic.add(new SelectorItemInfo("entrys.term"));
    	sic.add(new SelectorItemInfo("entrys.principal"));
    	sic.add(new SelectorItemInfo("entrys.interest"));
    	sic.add(new SelectorItemInfo("entrys.beforeTaxAmount"));
    	sic.add(new SelectorItemInfo("entrys.afterTaxAmount"));
    	sic.add(new SelectorItemInfo("entrys.taxDifferences"));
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
        sic.add(new SelectorItemInfo("effectiveDate"));
        sic.add(new SelectorItemInfo("contractNumber"));
        sic.add(new SelectorItemInfo("businessType"));
        sic.add(new SelectorItemInfo("hireDate"));
        sic.add(new SelectorItemInfo("internalRate"));
        sic.add(new SelectorItemInfo("preVoucherNum"));
        sic.add(new SelectorItemInfo("offVoucherNum"));
        sic.add(new SelectorItemInfo("createDate"));
        sic.add(new SelectorItemInfo("beforeTaxTotalAmt"));
        sic.add(new SelectorItemInfo("afterTaxTotalAmt"));
        sic.add(new SelectorItemInfo("rentTotalAmt"));
        sic.add(new SelectorItemInfo("totalTaxDifferences"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("customer.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("customer.id"));
        	sic.add(new SelectorItemInfo("customer.number"));
        	sic.add(new SelectorItemInfo("customer.name"));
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
			sic.add(new SelectorItemInfo("effectPeriod.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("effectPeriod.id"));
        	sic.add(new SelectorItemInfo("effectPeriod.number"));
		}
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
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "TaxRateChangeEditUI");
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
        return com.kingdee.eas.custom.businessbills.client.TaxRateChangeEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.TaxRateChangeFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.TaxRateChangeInfo objectValue = new com.kingdee.eas.custom.businessbills.TaxRateChangeInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/TaxRateChange";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.TaxRateChangeQuery");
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