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
public abstract class AbstractIncomeCertificationEditUI extends com.kingdee.eas.framework.client.EditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractIncomeCertificationEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer3;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer4;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompanyID;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreceiveDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continvoiceType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttaxComName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttaxComNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continvoiceTypeCode;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continvoiceNumber;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisStart;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisExport;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisPackage;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalAmount_H;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalTaxAmount_H;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcostType_H;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiodNumber_H;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdescripiton_H;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttotalAdValorem_H;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conterrorMsg4Voucher;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox txtName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtSimpleName;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontractNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompanyID;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkreceiveDate;
    protected com.kingdee.bos.ctrl.swing.KDComboBox invoiceType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttaxComName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttaxComNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtinvoiceTypeCode;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtinvoiceNumber;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalAmount_H;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalTaxAmount_H;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcostType_H;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtperiodNumber_H;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtdescripiton_H;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txttotalAdValorem_H;
    protected com.kingdee.bos.ctrl.swing.KDTextField txterrorMsg4Voucher;
    protected com.kingdee.eas.custom.businessbills.IncomeCertificationInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractIncomeCertificationEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractIncomeCertificationEditUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer4 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompanyID = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contreceiveDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continvoiceType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttaxComName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttaxComNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continvoiceTypeCode = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continvoiceNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisStart = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisExport = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisPackage = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.kdtEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.conttotalAmount_H = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalTaxAmount_H = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcostType_H = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiodNumber_H = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdescripiton_H = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttotalAdValorem_H = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtName = new com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox();
        this.txtSimpleName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtDescription = new com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox();
        this.prmtcontractNumber = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcompanyID = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkreceiveDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.invoiceType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txttaxComName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttaxComNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtinvoiceTypeCode = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtinvoiceNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttotalAmount_H = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txttotalTaxAmount_H = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.prmtcostType_H = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtperiodNumber_H = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdescripiton_H = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttotalAdValorem_H = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txterrorMsg4Voucher = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.kDLabelContainer2.setName("kDLabelContainer2");
        this.kDLabelContainer3.setName("kDLabelContainer3");
        this.kDLabelContainer4.setName("kDLabelContainer4");
        this.contcontractNumber.setName("contcontractNumber");
        this.contcompanyID.setName("contcompanyID");
        this.contreceiveDate.setName("contreceiveDate");
        this.continvoiceType.setName("continvoiceType");
        this.conttaxComName.setName("conttaxComName");
        this.conttaxComNumber.setName("conttaxComNumber");
        this.continvoiceTypeCode.setName("continvoiceTypeCode");
        this.continvoiceNumber.setName("continvoiceNumber");
        this.chkisStart.setName("chkisStart");
        this.chkisExport.setName("chkisExport");
        this.chkisPackage.setName("chkisPackage");
        this.kdtEntry.setName("kdtEntry");
        this.conttotalAmount_H.setName("conttotalAmount_H");
        this.conttotalTaxAmount_H.setName("conttotalTaxAmount_H");
        this.contcostType_H.setName("contcostType_H");
        this.contperiodNumber_H.setName("contperiodNumber_H");
        this.contdescripiton_H.setName("contdescripiton_H");
        this.conttotalAdValorem_H.setName("conttotalAdValorem_H");
        this.conterrorMsg4Voucher.setName("conterrorMsg4Voucher");
        this.txtNumber.setName("txtNumber");
        this.txtName.setName("txtName");
        this.txtSimpleName.setName("txtSimpleName");
        this.txtDescription.setName("txtDescription");
        this.prmtcontractNumber.setName("prmtcontractNumber");
        this.prmtcompanyID.setName("prmtcompanyID");
        this.pkreceiveDate.setName("pkreceiveDate");
        this.invoiceType.setName("invoiceType");
        this.txttaxComName.setName("txttaxComName");
        this.txttaxComNumber.setName("txttaxComNumber");
        this.txtinvoiceTypeCode.setName("txtinvoiceTypeCode");
        this.txtinvoiceNumber.setName("txtinvoiceNumber");
        this.txttotalAmount_H.setName("txttotalAmount_H");
        this.txttotalTaxAmount_H.setName("txttotalTaxAmount_H");
        this.prmtcostType_H.setName("prmtcostType_H");
        this.txtperiodNumber_H.setName("txtperiodNumber_H");
        this.txtdescripiton_H.setName("txtdescripiton_H");
        this.txttotalAdValorem_H.setName("txttotalAdValorem_H");
        this.txterrorMsg4Voucher.setName("txterrorMsg4Voucher");
        // CoreUI		
        this.btnPageSetup.setEnabled(false);		
        this.btnCloud.setEnabled(false);		
        this.btnXunTong.setEnabled(false);		
        this.btnSave.setEnabled(false);		
        this.btnSave.setVisible(false);		
        this.btnCancelCancel.setEnabled(false);		
        this.btnCancelCancel.setVisible(false);		
        this.btnCancel.setEnabled(false);		
        this.btnCancel.setVisible(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrint.setEnabled(false);		
        this.btnPrintPreview.setVisible(false);		
        this.btnPrintPreview.setEnabled(false);		
        this.menuItemSave.setEnabled(false);		
        this.menuItemSave.setVisible(false);		
        this.menuItemPrint.setVisible(false);		
        this.menuItemPrintPreview.setVisible(false);		
        this.btnAttachment.setEnabled(false);		
        this.btnAttachment.setVisible(false);		
        this.menuItemCancelCancel.setEnabled(false);		
        this.menuItemCancelCancel.setVisible(false);		
        this.menuItemCancel.setBorderPainted(false);		
        this.menuItemCancel.setEnabled(false);		
        this.menuItemCancel.setVisible(false);
        // kDLabelContainer1		
        this.kDLabelContainer1.setBoundLabelText(resHelper.getString("kDLabelContainer1.boundLabelText"));		
        this.kDLabelContainer1.setBoundLabelLength(100);		
        this.kDLabelContainer1.setBoundLabelUnderline(true);		
        this.kDLabelContainer1.setEnabled(false);		
        this.kDLabelContainer1.setVisible(false);
        // kDLabelContainer2		
        this.kDLabelContainer2.setBoundLabelText(resHelper.getString("kDLabelContainer2.boundLabelText"));		
        this.kDLabelContainer2.setBoundLabelLength(100);		
        this.kDLabelContainer2.setBoundLabelUnderline(true);		
        this.kDLabelContainer2.setEnabled(false);		
        this.kDLabelContainer2.setVisible(false);
        // kDLabelContainer3		
        this.kDLabelContainer3.setBoundLabelText(resHelper.getString("kDLabelContainer3.boundLabelText"));		
        this.kDLabelContainer3.setBoundLabelLength(100);		
        this.kDLabelContainer3.setBoundLabelUnderline(true);		
        this.kDLabelContainer3.setEnabled(false);		
        this.kDLabelContainer3.setVisible(false);
        // kDLabelContainer4		
        this.kDLabelContainer4.setBoundLabelText(resHelper.getString("kDLabelContainer4.boundLabelText"));		
        this.kDLabelContainer4.setBoundLabelLength(100);		
        this.kDLabelContainer4.setBoundLabelUnderline(true);		
        this.kDLabelContainer4.setBoundLabelAlignment(7);		
        this.kDLabelContainer4.setVisible(false);		
        this.kDLabelContainer4.setEnabled(false);
        // contcontractNumber		
        this.contcontractNumber.setBoundLabelText(resHelper.getString("contcontractNumber.boundLabelText"));		
        this.contcontractNumber.setBoundLabelLength(100);		
        this.contcontractNumber.setBoundLabelUnderline(true);		
        this.contcontractNumber.setVisible(true);
        // contcompanyID		
        this.contcompanyID.setBoundLabelText(resHelper.getString("contcompanyID.boundLabelText"));		
        this.contcompanyID.setBoundLabelLength(100);		
        this.contcompanyID.setBoundLabelUnderline(true);		
        this.contcompanyID.setVisible(true);
        // contreceiveDate		
        this.contreceiveDate.setBoundLabelText(resHelper.getString("contreceiveDate.boundLabelText"));		
        this.contreceiveDate.setBoundLabelLength(100);		
        this.contreceiveDate.setBoundLabelUnderline(true);		
        this.contreceiveDate.setVisible(true);
        // continvoiceType		
        this.continvoiceType.setBoundLabelText(resHelper.getString("continvoiceType.boundLabelText"));		
        this.continvoiceType.setBoundLabelLength(100);		
        this.continvoiceType.setBoundLabelUnderline(true);		
        this.continvoiceType.setVisible(true);
        // conttaxComName		
        this.conttaxComName.setBoundLabelText(resHelper.getString("conttaxComName.boundLabelText"));		
        this.conttaxComName.setBoundLabelLength(100);		
        this.conttaxComName.setBoundLabelUnderline(true);		
        this.conttaxComName.setVisible(true);
        // conttaxComNumber		
        this.conttaxComNumber.setBoundLabelText(resHelper.getString("conttaxComNumber.boundLabelText"));		
        this.conttaxComNumber.setBoundLabelLength(100);		
        this.conttaxComNumber.setBoundLabelUnderline(true);		
        this.conttaxComNumber.setVisible(true);
        // continvoiceTypeCode		
        this.continvoiceTypeCode.setBoundLabelText(resHelper.getString("continvoiceTypeCode.boundLabelText"));		
        this.continvoiceTypeCode.setBoundLabelLength(100);		
        this.continvoiceTypeCode.setBoundLabelUnderline(true);		
        this.continvoiceTypeCode.setVisible(true);
        // continvoiceNumber		
        this.continvoiceNumber.setBoundLabelText(resHelper.getString("continvoiceNumber.boundLabelText"));		
        this.continvoiceNumber.setBoundLabelLength(100);		
        this.continvoiceNumber.setBoundLabelUnderline(true);		
        this.continvoiceNumber.setVisible(true);
        // chkisStart		
        this.chkisStart.setText(resHelper.getString("chkisStart.text"));		
        this.chkisStart.setHorizontalAlignment(2);
        // chkisExport		
        this.chkisExport.setText(resHelper.getString("chkisExport.text"));		
        this.chkisExport.setHorizontalAlignment(2);
        // chkisPackage		
        this.chkisPackage.setText(resHelper.getString("chkisPackage.text"));		
        this.chkisPackage.setHorizontalAlignment(2);
        // kdtEntry
		String kdtEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol1\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"totalAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol1\" /><t:Column t:key=\"totalTaxAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"totalAdValorem\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"costType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"periodNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"descripiton\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{totalAmount}</t:Cell><t:Cell>$Resource{totalTaxAmount}</t:Cell><t:Cell>$Resource{totalAdValorem}</t:Cell><t:Cell>$Resource{costType}</t:Cell><t:Cell>$Resource{periodNumber}</t:Cell><t:Cell>$Resource{descripiton}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntry.setFormatXml(resHelper.translateString("kdtEntry",kdtEntryStrXML));		
        this.kdtEntry.setVisible(false);

                this.kdtEntry.putBindContents("editData",new String[] {"seq","totalAmount","totalTaxAmount","totalAdValorem","costType","periodNumber","descripiton"});


        this.kdtEntry.checkParsed();
        KDFormattedTextField kdtEntry_seq_TextField = new KDFormattedTextField();
        kdtEntry_seq_TextField.setName("kdtEntry_seq_TextField");
        kdtEntry_seq_TextField.setVisible(true);
        kdtEntry_seq_TextField.setEditable(true);
        kdtEntry_seq_TextField.setHorizontalAlignment(2);
        kdtEntry_seq_TextField.setDataType(0);
        KDTDefaultCellEditor kdtEntry_seq_CellEditor = new KDTDefaultCellEditor(kdtEntry_seq_TextField);
        this.kdtEntry.getColumn("seq").setEditor(kdtEntry_seq_CellEditor);
        KDFormattedTextField kdtEntry_totalAmount_TextField = new KDFormattedTextField();
        kdtEntry_totalAmount_TextField.setName("kdtEntry_totalAmount_TextField");
        kdtEntry_totalAmount_TextField.setVisible(true);
        kdtEntry_totalAmount_TextField.setEditable(true);
        kdtEntry_totalAmount_TextField.setHorizontalAlignment(2);
        kdtEntry_totalAmount_TextField.setDataType(1);
        	kdtEntry_totalAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntry_totalAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntry_totalAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntry_totalAmount_CellEditor = new KDTDefaultCellEditor(kdtEntry_totalAmount_TextField);
        this.kdtEntry.getColumn("totalAmount").setEditor(kdtEntry_totalAmount_CellEditor);
        KDFormattedTextField kdtEntry_totalTaxAmount_TextField = new KDFormattedTextField();
        kdtEntry_totalTaxAmount_TextField.setName("kdtEntry_totalTaxAmount_TextField");
        kdtEntry_totalTaxAmount_TextField.setVisible(true);
        kdtEntry_totalTaxAmount_TextField.setEditable(true);
        kdtEntry_totalTaxAmount_TextField.setHorizontalAlignment(2);
        kdtEntry_totalTaxAmount_TextField.setDataType(1);
        	kdtEntry_totalTaxAmount_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntry_totalTaxAmount_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntry_totalTaxAmount_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntry_totalTaxAmount_CellEditor = new KDTDefaultCellEditor(kdtEntry_totalTaxAmount_TextField);
        this.kdtEntry.getColumn("totalTaxAmount").setEditor(kdtEntry_totalTaxAmount_CellEditor);
        KDFormattedTextField kdtEntry_totalAdValorem_TextField = new KDFormattedTextField();
        kdtEntry_totalAdValorem_TextField.setName("kdtEntry_totalAdValorem_TextField");
        kdtEntry_totalAdValorem_TextField.setVisible(true);
        kdtEntry_totalAdValorem_TextField.setEditable(true);
        kdtEntry_totalAdValorem_TextField.setHorizontalAlignment(2);
        kdtEntry_totalAdValorem_TextField.setDataType(1);
        	kdtEntry_totalAdValorem_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntry_totalAdValorem_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntry_totalAdValorem_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntry_totalAdValorem_CellEditor = new KDTDefaultCellEditor(kdtEntry_totalAdValorem_TextField);
        this.kdtEntry.getColumn("totalAdValorem").setEditor(kdtEntry_totalAdValorem_CellEditor);
        final KDBizPromptBox kdtEntry_costType_PromptBox = new KDBizPromptBox();
        kdtEntry_costType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtEntry_costType_PromptBox.setVisible(true);
        kdtEntry_costType_PromptBox.setEditable(true);
        kdtEntry_costType_PromptBox.setDisplayFormat("$number$");
        kdtEntry_costType_PromptBox.setEditFormat("$number$");
        kdtEntry_costType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtEntry_costType_CellEditor = new KDTDefaultCellEditor(kdtEntry_costType_PromptBox);
        this.kdtEntry.getColumn("costType").setEditor(kdtEntry_costType_CellEditor);
        ObjectValueRender kdtEntry_costType_OVR = new ObjectValueRender();
        kdtEntry_costType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtEntry.getColumn("costType").setRenderer(kdtEntry_costType_OVR);
        KDTextField kdtEntry_periodNumber_TextField = new KDTextField();
        kdtEntry_periodNumber_TextField.setName("kdtEntry_periodNumber_TextField");
        kdtEntry_periodNumber_TextField.setMaxLength(10);
        KDTDefaultCellEditor kdtEntry_periodNumber_CellEditor = new KDTDefaultCellEditor(kdtEntry_periodNumber_TextField);
        this.kdtEntry.getColumn("periodNumber").setEditor(kdtEntry_periodNumber_CellEditor);
        KDTextField kdtEntry_descripiton_TextField = new KDTextField();
        kdtEntry_descripiton_TextField.setName("kdtEntry_descripiton_TextField");
        kdtEntry_descripiton_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtEntry_descripiton_CellEditor = new KDTDefaultCellEditor(kdtEntry_descripiton_TextField);
        this.kdtEntry.getColumn("descripiton").setEditor(kdtEntry_descripiton_CellEditor);
        // conttotalAmount_H		
        this.conttotalAmount_H.setBoundLabelText(resHelper.getString("conttotalAmount_H.boundLabelText"));		
        this.conttotalAmount_H.setBoundLabelLength(100);		
        this.conttotalAmount_H.setBoundLabelUnderline(true);		
        this.conttotalAmount_H.setVisible(true);
        // conttotalTaxAmount_H		
        this.conttotalTaxAmount_H.setBoundLabelText(resHelper.getString("conttotalTaxAmount_H.boundLabelText"));		
        this.conttotalTaxAmount_H.setBoundLabelLength(100);		
        this.conttotalTaxAmount_H.setBoundLabelUnderline(true);		
        this.conttotalTaxAmount_H.setVisible(true);
        // contcostType_H		
        this.contcostType_H.setBoundLabelText(resHelper.getString("contcostType_H.boundLabelText"));		
        this.contcostType_H.setBoundLabelLength(100);		
        this.contcostType_H.setBoundLabelUnderline(true);		
        this.contcostType_H.setVisible(true);
        // contperiodNumber_H		
        this.contperiodNumber_H.setBoundLabelText(resHelper.getString("contperiodNumber_H.boundLabelText"));		
        this.contperiodNumber_H.setBoundLabelLength(100);		
        this.contperiodNumber_H.setBoundLabelUnderline(true);		
        this.contperiodNumber_H.setVisible(true);
        // contdescripiton_H		
        this.contdescripiton_H.setBoundLabelText(resHelper.getString("contdescripiton_H.boundLabelText"));		
        this.contdescripiton_H.setBoundLabelLength(100);		
        this.contdescripiton_H.setBoundLabelUnderline(true);		
        this.contdescripiton_H.setVisible(true);
        // conttotalAdValorem_H		
        this.conttotalAdValorem_H.setBoundLabelText(resHelper.getString("conttotalAdValorem_H.boundLabelText"));		
        this.conttotalAdValorem_H.setBoundLabelLength(100);		
        this.conttotalAdValorem_H.setBoundLabelUnderline(true);		
        this.conttotalAdValorem_H.setVisible(true);
        // conterrorMsg4Voucher		
        this.conterrorMsg4Voucher.setBoundLabelText(resHelper.getString("conterrorMsg4Voucher.boundLabelText"));		
        this.conterrorMsg4Voucher.setBoundLabelLength(100);		
        this.conterrorMsg4Voucher.setBoundLabelUnderline(true);		
        this.conterrorMsg4Voucher.setVisible(true);
        // txtNumber		
        this.txtNumber.setMaxLength(80);
        // txtName
        // txtSimpleName		
        this.txtSimpleName.setMaxLength(80);
        // txtDescription
        // prmtcontractNumber		
        this.prmtcontractNumber.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtcontractNumber.setEditable(true);		
        this.prmtcontractNumber.setDisplayFormat("$number$");		
        this.prmtcontractNumber.setEditFormat("$number$");		
        this.prmtcontractNumber.setCommitFormat("$number$");		
        this.prmtcontractNumber.setRequired(false);
        // prmtcompanyID		
        this.prmtcompanyID.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompanyID.setEditable(true);		
        this.prmtcompanyID.setDisplayFormat("$name$");		
        this.prmtcompanyID.setEditFormat("$number$");		
        this.prmtcompanyID.setCommitFormat("$number$");		
        this.prmtcompanyID.setRequired(false);
        // pkreceiveDate		
        this.pkreceiveDate.setRequired(false);
        // invoiceType		
        this.invoiceType.addItems(EnumUtils.getEnumList("com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum").toArray());		
        this.invoiceType.setRequired(false);
        // txttaxComName		
        this.txttaxComName.setHorizontalAlignment(2);		
        this.txttaxComName.setMaxLength(100);		
        this.txttaxComName.setRequired(false);
        // txttaxComNumber		
        this.txttaxComNumber.setHorizontalAlignment(2);		
        this.txttaxComNumber.setMaxLength(100);		
        this.txttaxComNumber.setRequired(false);
        // txtinvoiceTypeCode		
        this.txtinvoiceTypeCode.setHorizontalAlignment(2);		
        this.txtinvoiceTypeCode.setMaxLength(100);		
        this.txtinvoiceTypeCode.setRequired(false);
        // txtinvoiceNumber		
        this.txtinvoiceNumber.setHorizontalAlignment(2);		
        this.txtinvoiceNumber.setMaxLength(100);		
        this.txtinvoiceNumber.setRequired(false);
        // txttotalAmount_H		
        this.txttotalAmount_H.setHorizontalAlignment(2);		
        this.txttotalAmount_H.setDataType(1);		
        this.txttotalAmount_H.setSupportedEmpty(true);		
        this.txttotalAmount_H.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalAmount_H.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalAmount_H.setPrecision(2);		
        this.txttotalAmount_H.setRequired(false);
        // txttotalTaxAmount_H		
        this.txttotalTaxAmount_H.setHorizontalAlignment(2);		
        this.txttotalTaxAmount_H.setDataType(1);		
        this.txttotalTaxAmount_H.setSupportedEmpty(true);		
        this.txttotalTaxAmount_H.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalTaxAmount_H.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalTaxAmount_H.setPrecision(2);		
        this.txttotalTaxAmount_H.setRequired(false);
        // prmtcostType_H		
        this.prmtcostType_H.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");		
        this.prmtcostType_H.setEditable(true);		
        this.prmtcostType_H.setDisplayFormat("$name$");		
        this.prmtcostType_H.setEditFormat("$number$");		
        this.prmtcostType_H.setCommitFormat("$number$");		
        this.prmtcostType_H.setRequired(false);
        // txtperiodNumber_H		
        this.txtperiodNumber_H.setHorizontalAlignment(2);		
        this.txtperiodNumber_H.setDataType(0);		
        this.txtperiodNumber_H.setSupportedEmpty(true);		
        this.txtperiodNumber_H.setRequired(false);
        // txtdescripiton_H		
        this.txtdescripiton_H.setHorizontalAlignment(2);		
        this.txtdescripiton_H.setMaxLength(255);		
        this.txtdescripiton_H.setRequired(false);
        // txttotalAdValorem_H		
        this.txttotalAdValorem_H.setHorizontalAlignment(2);		
        this.txttotalAdValorem_H.setDataType(1);		
        this.txttotalAdValorem_H.setSupportedEmpty(true);		
        this.txttotalAdValorem_H.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txttotalAdValorem_H.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txttotalAdValorem_H.setPrecision(2);		
        this.txttotalAdValorem_H.setRequired(false);
        // txterrorMsg4Voucher		
        this.txterrorMsg4Voucher.setVisible(false);		
        this.txterrorMsg4Voucher.setHorizontalAlignment(2);		
        this.txterrorMsg4Voucher.setMaxLength(200);		
        this.txterrorMsg4Voucher.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtName,txtNumber,txtDescription,txtSimpleName,prmtcontractNumber,prmtcompanyID,pkreceiveDate,invoiceType,txttaxComName,txttaxComNumber,txtinvoiceTypeCode,txtinvoiceNumber,chkisStart,chkisExport,chkisPackage,txttotalAmount_H,txttotalTaxAmount_H,prmtcostType_H,txtperiodNumber_H,txtdescripiton_H,txttotalAdValorem_H,txterrorMsg4Voucher,kdtEntry}));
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
        this.setBounds(new Rectangle(0, 0, 895, 160));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 895, 160));
        kDLabelContainer1.setBounds(new Rectangle(967, 359, 270, 19));
        this.add(kDLabelContainer1, new KDLayout.Constraints(967, 359, 270, 19, 0));
        kDLabelContainer2.setBounds(new Rectangle(967, 396, 270, 19));
        this.add(kDLabelContainer2, new KDLayout.Constraints(967, 396, 270, 19, 0));
        kDLabelContainer3.setBounds(new Rectangle(967, 433, 270, 19));
        this.add(kDLabelContainer3, new KDLayout.Constraints(967, 433, 270, 19, 0));
        kDLabelContainer4.setBounds(new Rectangle(967, 470, 270, 19));
        this.add(kDLabelContainer4, new KDLayout.Constraints(967, 470, 270, 19, 0));
        contcontractNumber.setBounds(new Rectangle(15, 17, 270, 19));
        this.add(contcontractNumber, new KDLayout.Constraints(15, 17, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcompanyID.setBounds(new Rectangle(310, 17, 270, 19));
        this.add(contcompanyID, new KDLayout.Constraints(310, 17, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contreceiveDate.setBounds(new Rectangle(606, 17, 270, 19));
        this.add(contreceiveDate, new KDLayout.Constraints(606, 17, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continvoiceType.setBounds(new Rectangle(15, 44, 270, 19));
        this.add(continvoiceType, new KDLayout.Constraints(15, 44, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttaxComName.setBounds(new Rectangle(310, 44, 270, 19));
        this.add(conttaxComName, new KDLayout.Constraints(310, 44, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttaxComNumber.setBounds(new Rectangle(606, 44, 270, 19));
        this.add(conttaxComNumber, new KDLayout.Constraints(606, 44, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        continvoiceTypeCode.setBounds(new Rectangle(15, 71, 270, 19));
        this.add(continvoiceTypeCode, new KDLayout.Constraints(15, 71, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        continvoiceNumber.setBounds(new Rectangle(310, 71, 270, 19));
        this.add(continvoiceNumber, new KDLayout.Constraints(310, 71, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisStart.setBounds(new Rectangle(606, 71, 77, 19));
        this.add(chkisStart, new KDLayout.Constraints(606, 71, 77, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisExport.setBounds(new Rectangle(699, 71, 77, 19));
        this.add(chkisExport, new KDLayout.Constraints(699, 71, 77, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkisPackage.setBounds(new Rectangle(793, 71, 80, 19));
        this.add(chkisPackage, new KDLayout.Constraints(793, 71, 80, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kdtEntry.setBounds(new Rectangle(15, 169, 859, 218));
        kdtEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntry,new com.kingdee.eas.custom.businessbills.IncomeCertificationEntryInfo(),null,false);
        this.add(kdtEntry_detailPanel, new KDLayout.Constraints(15, 169, 859, 218, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM_SCALE | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalAmount_H.setBounds(new Rectangle(15, 96, 270, 19));
        this.add(conttotalAmount_H, new KDLayout.Constraints(15, 96, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttotalTaxAmount_H.setBounds(new Rectangle(310, 96, 270, 19));
        this.add(conttotalTaxAmount_H, new KDLayout.Constraints(310, 96, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contcostType_H.setBounds(new Rectangle(15, 121, 270, 19));
        this.add(contcostType_H, new KDLayout.Constraints(15, 121, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contperiodNumber_H.setBounds(new Rectangle(310, 121, 270, 19));
        this.add(contperiodNumber_H, new KDLayout.Constraints(310, 121, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contdescripiton_H.setBounds(new Rectangle(606, 121, 270, 19));
        this.add(contdescripiton_H, new KDLayout.Constraints(606, 121, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttotalAdValorem_H.setBounds(new Rectangle(606, 96, 270, 19));
        this.add(conttotalAdValorem_H, new KDLayout.Constraints(606, 96, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conterrorMsg4Voucher.setBounds(new Rectangle(14, 143, 270, 19));
        this.add(conterrorMsg4Voucher, new KDLayout.Constraints(14, 143, 270, 19, 0));
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(txtNumber);
        //kDLabelContainer2
        kDLabelContainer2.setBoundEditor(txtName);
        //kDLabelContainer3
        kDLabelContainer3.setBoundEditor(txtSimpleName);
        //kDLabelContainer4
        kDLabelContainer4.setBoundEditor(txtDescription);
        //contcontractNumber
        contcontractNumber.setBoundEditor(prmtcontractNumber);
        //contcompanyID
        contcompanyID.setBoundEditor(prmtcompanyID);
        //contreceiveDate
        contreceiveDate.setBoundEditor(pkreceiveDate);
        //continvoiceType
        continvoiceType.setBoundEditor(invoiceType);
        //conttaxComName
        conttaxComName.setBoundEditor(txttaxComName);
        //conttaxComNumber
        conttaxComNumber.setBoundEditor(txttaxComNumber);
        //continvoiceTypeCode
        continvoiceTypeCode.setBoundEditor(txtinvoiceTypeCode);
        //continvoiceNumber
        continvoiceNumber.setBoundEditor(txtinvoiceNumber);
        //conttotalAmount_H
        conttotalAmount_H.setBoundEditor(txttotalAmount_H);
        //conttotalTaxAmount_H
        conttotalTaxAmount_H.setBoundEditor(txttotalTaxAmount_H);
        //contcostType_H
        contcostType_H.setBoundEditor(prmtcostType_H);
        //contperiodNumber_H
        contperiodNumber_H.setBoundEditor(txtperiodNumber_H);
        //contdescripiton_H
        contdescripiton_H.setBoundEditor(txtdescripiton_H);
        //conttotalAdValorem_H
        conttotalAdValorem_H.setBoundEditor(txttotalAdValorem_H);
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
        this.menuBar.add(menuTool);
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
        //menuBiz
        menuBiz.add(menuItemCancelCancel);
        menuBiz.add(menuItemCancel);
        //menuTool
        menuTool.add(menuItemMsgFormat);
        menuTool.add(menuItemSendMessage);
        menuTool.add(menuItemCalculator);
        menuTool.add(menuItemToolBarCustom);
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
        this.toolBar.add(btnReset);
        this.toolBar.add(kDSeparatorCloud);
        this.toolBar.add(btnSave);
        this.toolBar.add(btnSubmit);
        this.toolBar.add(btnCopy);
        this.toolBar.add(btnRemove);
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
        this.toolBar.add(btnCancelCancel);
        this.toolBar.add(btnCancel);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("isStart", boolean.class, this.chkisStart, "selected");
		dataBinder.registerBinding("isExport", boolean.class, this.chkisExport, "selected");
		dataBinder.registerBinding("isPackage", boolean.class, this.chkisPackage, "selected");
		dataBinder.registerBinding("Entry.seq", int.class, this.kdtEntry, "seq.text");
		dataBinder.registerBinding("Entry", com.kingdee.eas.custom.businessbills.IncomeCertificationEntryInfo.class, this.kdtEntry, "userObject");
		dataBinder.registerBinding("Entry.totalAmount", java.math.BigDecimal.class, this.kdtEntry, "totalAmount.text");
		dataBinder.registerBinding("Entry.totalTaxAmount", java.math.BigDecimal.class, this.kdtEntry, "totalTaxAmount.text");
		dataBinder.registerBinding("Entry.totalAdValorem", java.math.BigDecimal.class, this.kdtEntry, "totalAdValorem.text");
		dataBinder.registerBinding("Entry.costType", java.lang.Object.class, this.kdtEntry, "costType.text");
		dataBinder.registerBinding("Entry.periodNumber", String.class, this.kdtEntry, "periodNumber.text");
		dataBinder.registerBinding("Entry.descripiton", String.class, this.kdtEntry, "descripiton.text");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("name", String.class, this.txtName, "_multiLangItem");
		dataBinder.registerBinding("simpleName", String.class, this.txtSimpleName, "text");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "_multiLangItem");
		dataBinder.registerBinding("contractNumber", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontractNumber, "data");
		dataBinder.registerBinding("companyID", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompanyID, "data");
		dataBinder.registerBinding("receiveDate", java.util.Date.class, this.pkreceiveDate, "value");
		dataBinder.registerBinding("invoiceType", com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum.class, this.invoiceType, "selectedItem");
		dataBinder.registerBinding("taxComName", String.class, this.txttaxComName, "text");
		dataBinder.registerBinding("taxComNumber", String.class, this.txttaxComNumber, "text");
		dataBinder.registerBinding("invoiceTypeCode", String.class, this.txtinvoiceTypeCode, "text");
		dataBinder.registerBinding("invoiceNumber", String.class, this.txtinvoiceNumber, "text");
		dataBinder.registerBinding("totalAmount_H", java.math.BigDecimal.class, this.txttotalAmount_H, "value");
		dataBinder.registerBinding("totalTaxAmount_H", java.math.BigDecimal.class, this.txttotalTaxAmount_H, "value");
		dataBinder.registerBinding("costType_H", com.kingdee.eas.custom.basedata.CostTypeInfo.class, this.prmtcostType_H, "data");
		dataBinder.registerBinding("periodNumber_H", int.class, this.txtperiodNumber_H, "value");
		dataBinder.registerBinding("descripiton_H", String.class, this.txtdescripiton_H, "text");
		dataBinder.registerBinding("totalAdValorem_H", java.math.BigDecimal.class, this.txttotalAdValorem_H, "value");
		dataBinder.registerBinding("errorMsg4Voucher", String.class, this.txterrorMsg4Voucher, "text");		
	}
	//Regiester UI State
	private void registerUIState(){
	        getActionManager().registerUIState(STATUS_ADDNEW, this.txtName, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_ADDNEW, this.txtDescription, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_ADDNEW, this.txtNumber, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_ADDNEW, this.txtSimpleName, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_EDIT, this.txtName, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_EDIT, this.txtDescription, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_EDIT, this.txtNumber, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_EDIT, this.txtSimpleName, ActionStateConst.ENABLED);					 	        		
	        getActionManager().registerUIState(STATUS_VIEW, this.txtName, ActionStateConst.DISABLED);					 	        		
	        getActionManager().registerUIState(STATUS_VIEW, this.txtDescription, ActionStateConst.DISABLED);					 	        		
	        getActionManager().registerUIState(STATUS_VIEW, this.txtNumber, ActionStateConst.DISABLED);					 	        		
	        getActionManager().registerUIState(STATUS_VIEW, this.txtSimpleName, ActionStateConst.DISABLED);		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.IncomeCertificationEditUIHandler";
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
        this.txtName.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.businessbills.IncomeCertificationInfo)ov;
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
		getValidateHelper().registerBindProperty("isStart", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isExport", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isPackage", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.totalAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.totalTaxAmount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.totalAdValorem", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.periodNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry.descripiton", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("name", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("simpleName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("companyID", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("receiveDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("invoiceType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("taxComName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("taxComNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("invoiceTypeCode", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("invoiceNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalAmount_H", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalTaxAmount_H", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("costType_H", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("periodNumber_H", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("descripiton_H", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("totalAdValorem_H", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("errorMsg4Voucher", ValidateHelper.ON_SAVE);    		
	}



    /**
     * output setOprtState method
     */
    public void setOprtState(String oprtType)
    {
        super.setOprtState(oprtType);
        if (STATUS_ADDNEW.equals(this.oprtState)) {
		            this.txtName.setEnabled(true);
		            this.txtDescription.setEnabled(true);
		            this.txtNumber.setEnabled(true);
		            this.txtSimpleName.setEnabled(true);
        } else if (STATUS_EDIT.equals(this.oprtState)) {
		            this.txtName.setEnabled(true);
		            this.txtDescription.setEnabled(true);
		            this.txtNumber.setEnabled(true);
		            this.txtSimpleName.setEnabled(true);
        } else if (STATUS_VIEW.equals(this.oprtState)) {
		            this.txtName.setEnabled(false);
		            this.txtDescription.setEnabled(false);
		            this.txtNumber.setEnabled(false);
		            this.txtSimpleName.setEnabled(false);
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
        sic.add(new SelectorItemInfo("isStart"));
        sic.add(new SelectorItemInfo("isExport"));
        sic.add(new SelectorItemInfo("isPackage"));
    	sic.add(new SelectorItemInfo("Entry.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entry.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("Entry.totalAmount"));
    	sic.add(new SelectorItemInfo("Entry.totalTaxAmount"));
    	sic.add(new SelectorItemInfo("Entry.totalAdValorem"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entry.costType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("Entry.costType.id"));
			sic.add(new SelectorItemInfo("Entry.costType.name"));
        	sic.add(new SelectorItemInfo("Entry.costType.number"));
		}
    	sic.add(new SelectorItemInfo("Entry.periodNumber"));
    	sic.add(new SelectorItemInfo("Entry.descripiton"));
        sic.add(new SelectorItemInfo("number"));
        sic.add(new SelectorItemInfo("name"));
        sic.add(new SelectorItemInfo("simpleName"));
        sic.add(new SelectorItemInfo("description"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("contractNumber.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("contractNumber.id"));
        	sic.add(new SelectorItemInfo("contractNumber.number"));
        	sic.add(new SelectorItemInfo("contractNumber.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("companyID.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("companyID.id"));
        	sic.add(new SelectorItemInfo("companyID.number"));
        	sic.add(new SelectorItemInfo("companyID.name"));
		}
        sic.add(new SelectorItemInfo("receiveDate"));
        sic.add(new SelectorItemInfo("invoiceType"));
        sic.add(new SelectorItemInfo("taxComName"));
        sic.add(new SelectorItemInfo("taxComNumber"));
        sic.add(new SelectorItemInfo("invoiceTypeCode"));
        sic.add(new SelectorItemInfo("invoiceNumber"));
        sic.add(new SelectorItemInfo("totalAmount_H"));
        sic.add(new SelectorItemInfo("totalTaxAmount_H"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("costType_H.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("costType_H.id"));
        	sic.add(new SelectorItemInfo("costType_H.number"));
        	sic.add(new SelectorItemInfo("costType_H.name"));
		}
        sic.add(new SelectorItemInfo("periodNumber_H"));
        sic.add(new SelectorItemInfo("descripiton_H"));
        sic.add(new SelectorItemInfo("totalAdValorem_H"));
        sic.add(new SelectorItemInfo("errorMsg4Voucher"));
        return sic;
    }        

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "IncomeCertificationEditUI");
    }

    /**
     * output getEditUIName method
     */
    protected String getEditUIName()
    {
        return com.kingdee.eas.custom.businessbills.client.IncomeCertificationEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.IncomeCertificationFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.IncomeCertificationInfo objectValue = new com.kingdee.eas.custom.businessbills.IncomeCertificationInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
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
		vo.put("invoiceType","-1");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}