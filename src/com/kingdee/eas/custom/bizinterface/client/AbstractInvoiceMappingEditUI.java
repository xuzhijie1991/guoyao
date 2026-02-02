/**
 * output package name
 */
package com.kingdee.eas.custom.bizinterface.client;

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
public abstract class AbstractInvoiceMappingEditUI extends com.kingdee.eas.framework.client.EditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractInvoiceMappingEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDPanel titlePanel;
    protected com.kingdee.bos.ctrl.swing.KDLabel kDLabel1;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtMoreInvoiceEntry;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtMoreInvoiceEntry_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttransNo;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrentStatus;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contInvoiceType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contInvoiceTaskId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizSys;
    protected com.kingdee.bos.ctrl.swing.KDComboBox currentStatus;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtInvoiceType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtInvoiceTaskId;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizSys;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttransNo;
    protected com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractInvoiceMappingEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractInvoiceMappingEditUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.titlePanel = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kDLabel1 = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.kdtMoreInvoiceEntry = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.conttransNo = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcurrentStatus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contInvoiceType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contInvoiceTaskId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbizSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.currentStatus = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtInvoiceType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtInvoiceTaskId = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtbizSys = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txttransNo = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.titlePanel.setName("titlePanel");
        this.kDLabel1.setName("kDLabel1");
        this.kdtMoreInvoiceEntry.setName("kdtMoreInvoiceEntry");
        this.conttransNo.setName("conttransNo");
        this.contcurrentStatus.setName("contcurrentStatus");
        this.contInvoiceType.setName("contInvoiceType");
        this.contInvoiceTaskId.setName("contInvoiceTaskId");
        this.contbizSys.setName("contbizSys");
        this.currentStatus.setName("currentStatus");
        this.txtInvoiceType.setName("txtInvoiceType");
        this.txtInvoiceTaskId.setName("txtInvoiceTaskId");
        this.prmtbizSys.setName("prmtbizSys");
        this.txttransNo.setName("txttransNo");
        // CoreUI		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemPrint.setVisible(false);		
        this.menuItemPrintPreview.setVisible(false);
        // titlePanel		
        this.titlePanel.setBorder(new TitledBorder(""));
        // kDLabel1		
        this.kDLabel1.setText(resHelper.getString("kDLabel1.text"));
        // kdtMoreInvoiceEntry
		String kdtMoreInvoiceEntryStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol8\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"InvoiceReqID\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"InvoiceReqCreatTime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"2\" t:styleID=\"sCol2\" /><t:Column t:key=\"InvoiceID\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"3\" /><t:Column t:key=\"InvoiceCreatTime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"4\" t:styleID=\"sCol4\" /><t:Column t:key=\"InvoiceDone_Code\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"5\" /><t:Column t:key=\"InvoiceDone_Number\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"6\" /><t:Column t:key=\"InvoiceDownloadURL\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"7\" /><t:Column t:key=\"InvoiceDoneCreatTime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"8\" t:styleID=\"sCol8\" /><t:Column t:key=\"ReceiptPrintBillID\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"9\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{InvoiceReqID}</t:Cell><t:Cell>$Resource{InvoiceReqCreatTime}</t:Cell><t:Cell>$Resource{InvoiceID}</t:Cell><t:Cell>$Resource{InvoiceCreatTime}</t:Cell><t:Cell>$Resource{InvoiceDone_Code}</t:Cell><t:Cell>$Resource{InvoiceDone_Number}</t:Cell><t:Cell>$Resource{InvoiceDownloadURL}</t:Cell><t:Cell>$Resource{InvoiceDoneCreatTime}</t:Cell><t:Cell>$Resource{ReceiptPrintBillID}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtMoreInvoiceEntry.setFormatXml(resHelper.translateString("kdtMoreInvoiceEntry",kdtMoreInvoiceEntryStrXML));

                this.kdtMoreInvoiceEntry.putBindContents("editData",new String[] {"seq","InvoiceReqID","InvoiceReqCreatTime","InvoiceID","InvoiceCreatTime","InvoiceDone_Code","InvoiceDone_Number","InvoiceDownloadURL","InvoiceDoneCreatTime","ReceiptPrintBillID"});


        this.kdtMoreInvoiceEntry.checkParsed();
        KDFormattedTextField kdtMoreInvoiceEntry_seq_TextField = new KDFormattedTextField();
        kdtMoreInvoiceEntry_seq_TextField.setName("kdtMoreInvoiceEntry_seq_TextField");
        kdtMoreInvoiceEntry_seq_TextField.setVisible(true);
        kdtMoreInvoiceEntry_seq_TextField.setEditable(true);
        kdtMoreInvoiceEntry_seq_TextField.setHorizontalAlignment(2);
        kdtMoreInvoiceEntry_seq_TextField.setDataType(0);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_seq_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_seq_TextField);
        this.kdtMoreInvoiceEntry.getColumn("seq").setEditor(kdtMoreInvoiceEntry_seq_CellEditor);
        KDTextField kdtMoreInvoiceEntry_InvoiceReqID_TextField = new KDTextField();
        kdtMoreInvoiceEntry_InvoiceReqID_TextField.setName("kdtMoreInvoiceEntry_InvoiceReqID_TextField");
        kdtMoreInvoiceEntry_InvoiceReqID_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_InvoiceReqID_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_InvoiceReqID_TextField);
        this.kdtMoreInvoiceEntry.getColumn("InvoiceReqID").setEditor(kdtMoreInvoiceEntry_InvoiceReqID_CellEditor);
        KDDatePicker kdtMoreInvoiceEntry_InvoiceReqCreatTime_DatePicker = new KDDatePicker();
        kdtMoreInvoiceEntry_InvoiceReqCreatTime_DatePicker.setName("kdtMoreInvoiceEntry_InvoiceReqCreatTime_DatePicker");
        kdtMoreInvoiceEntry_InvoiceReqCreatTime_DatePicker.setVisible(true);
        kdtMoreInvoiceEntry_InvoiceReqCreatTime_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_InvoiceReqCreatTime_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_InvoiceReqCreatTime_DatePicker);
        this.kdtMoreInvoiceEntry.getColumn("InvoiceReqCreatTime").setEditor(kdtMoreInvoiceEntry_InvoiceReqCreatTime_CellEditor);
        KDTextField kdtMoreInvoiceEntry_InvoiceID_TextField = new KDTextField();
        kdtMoreInvoiceEntry_InvoiceID_TextField.setName("kdtMoreInvoiceEntry_InvoiceID_TextField");
        kdtMoreInvoiceEntry_InvoiceID_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_InvoiceID_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_InvoiceID_TextField);
        this.kdtMoreInvoiceEntry.getColumn("InvoiceID").setEditor(kdtMoreInvoiceEntry_InvoiceID_CellEditor);
        KDDatePicker kdtMoreInvoiceEntry_InvoiceCreatTime_DatePicker = new KDDatePicker();
        kdtMoreInvoiceEntry_InvoiceCreatTime_DatePicker.setName("kdtMoreInvoiceEntry_InvoiceCreatTime_DatePicker");
        kdtMoreInvoiceEntry_InvoiceCreatTime_DatePicker.setVisible(true);
        kdtMoreInvoiceEntry_InvoiceCreatTime_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_InvoiceCreatTime_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_InvoiceCreatTime_DatePicker);
        this.kdtMoreInvoiceEntry.getColumn("InvoiceCreatTime").setEditor(kdtMoreInvoiceEntry_InvoiceCreatTime_CellEditor);
        KDTextField kdtMoreInvoiceEntry_InvoiceDone_Code_TextField = new KDTextField();
        kdtMoreInvoiceEntry_InvoiceDone_Code_TextField.setName("kdtMoreInvoiceEntry_InvoiceDone_Code_TextField");
        kdtMoreInvoiceEntry_InvoiceDone_Code_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_InvoiceDone_Code_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_InvoiceDone_Code_TextField);
        this.kdtMoreInvoiceEntry.getColumn("InvoiceDone_Code").setEditor(kdtMoreInvoiceEntry_InvoiceDone_Code_CellEditor);
        KDTextField kdtMoreInvoiceEntry_InvoiceDone_Number_TextField = new KDTextField();
        kdtMoreInvoiceEntry_InvoiceDone_Number_TextField.setName("kdtMoreInvoiceEntry_InvoiceDone_Number_TextField");
        kdtMoreInvoiceEntry_InvoiceDone_Number_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_InvoiceDone_Number_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_InvoiceDone_Number_TextField);
        this.kdtMoreInvoiceEntry.getColumn("InvoiceDone_Number").setEditor(kdtMoreInvoiceEntry_InvoiceDone_Number_CellEditor);
        KDTextField kdtMoreInvoiceEntry_InvoiceDownloadURL_TextField = new KDTextField();
        kdtMoreInvoiceEntry_InvoiceDownloadURL_TextField.setName("kdtMoreInvoiceEntry_InvoiceDownloadURL_TextField");
        kdtMoreInvoiceEntry_InvoiceDownloadURL_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_InvoiceDownloadURL_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_InvoiceDownloadURL_TextField);
        this.kdtMoreInvoiceEntry.getColumn("InvoiceDownloadURL").setEditor(kdtMoreInvoiceEntry_InvoiceDownloadURL_CellEditor);
        KDDatePicker kdtMoreInvoiceEntry_InvoiceDoneCreatTime_DatePicker = new KDDatePicker();
        kdtMoreInvoiceEntry_InvoiceDoneCreatTime_DatePicker.setName("kdtMoreInvoiceEntry_InvoiceDoneCreatTime_DatePicker");
        kdtMoreInvoiceEntry_InvoiceDoneCreatTime_DatePicker.setVisible(true);
        kdtMoreInvoiceEntry_InvoiceDoneCreatTime_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_InvoiceDoneCreatTime_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_InvoiceDoneCreatTime_DatePicker);
        this.kdtMoreInvoiceEntry.getColumn("InvoiceDoneCreatTime").setEditor(kdtMoreInvoiceEntry_InvoiceDoneCreatTime_CellEditor);
        KDTextField kdtMoreInvoiceEntry_ReceiptPrintBillID_TextField = new KDTextField();
        kdtMoreInvoiceEntry_ReceiptPrintBillID_TextField.setName("kdtMoreInvoiceEntry_ReceiptPrintBillID_TextField");
        kdtMoreInvoiceEntry_ReceiptPrintBillID_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtMoreInvoiceEntry_ReceiptPrintBillID_CellEditor = new KDTDefaultCellEditor(kdtMoreInvoiceEntry_ReceiptPrintBillID_TextField);
        this.kdtMoreInvoiceEntry.getColumn("ReceiptPrintBillID").setEditor(kdtMoreInvoiceEntry_ReceiptPrintBillID_CellEditor);
        // conttransNo		
        this.conttransNo.setBoundLabelText(resHelper.getString("conttransNo.boundLabelText"));		
        this.conttransNo.setBoundLabelLength(100);		
        this.conttransNo.setBoundLabelUnderline(true);		
        this.conttransNo.setVisible(true);
        // contcurrentStatus		
        this.contcurrentStatus.setBoundLabelText(resHelper.getString("contcurrentStatus.boundLabelText"));		
        this.contcurrentStatus.setBoundLabelLength(100);		
        this.contcurrentStatus.setBoundLabelUnderline(true);		
        this.contcurrentStatus.setVisible(true);
        // contInvoiceType		
        this.contInvoiceType.setBoundLabelText(resHelper.getString("contInvoiceType.boundLabelText"));		
        this.contInvoiceType.setBoundLabelLength(100);		
        this.contInvoiceType.setBoundLabelUnderline(true);		
        this.contInvoiceType.setVisible(true);
        // contInvoiceTaskId		
        this.contInvoiceTaskId.setBoundLabelText(resHelper.getString("contInvoiceTaskId.boundLabelText"));		
        this.contInvoiceTaskId.setBoundLabelLength(100);		
        this.contInvoiceTaskId.setBoundLabelUnderline(true);		
        this.contInvoiceTaskId.setVisible(true);
        // contbizSys		
        this.contbizSys.setBoundLabelText(resHelper.getString("contbizSys.boundLabelText"));		
        this.contbizSys.setBoundLabelLength(100);		
        this.contbizSys.setBoundLabelUnderline(true);		
        this.contbizSys.setVisible(true);
        // currentStatus		
        this.currentStatus.setVisible(true);		
        this.currentStatus.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.InvoiceTypeEnum").toArray());		
        this.currentStatus.setRequired(false);
        // txtInvoiceType		
        this.txtInvoiceType.setVisible(true);		
        this.txtInvoiceType.setHorizontalAlignment(2);		
        this.txtInvoiceType.setMaxLength(100);		
        this.txtInvoiceType.setRequired(false);
        // txtInvoiceTaskId		
        this.txtInvoiceTaskId.setVisible(true);		
        this.txtInvoiceTaskId.setHorizontalAlignment(2);		
        this.txtInvoiceTaskId.setMaxLength(100);		
        this.txtInvoiceTaskId.setRequired(false);
        // prmtbizSys		
        this.prmtbizSys.setQueryInfo("com.kingdee.eas.custom.gl.bizupdate.basedata.app.SourceSysQuery");		
        this.prmtbizSys.setVisible(true);		
        this.prmtbizSys.setEditable(true);		
        this.prmtbizSys.setDisplayFormat("$name$");		
        this.prmtbizSys.setEditFormat("$number$");		
        this.prmtbizSys.setCommitFormat("$number$");		
        this.prmtbizSys.setRequired(false);
        // txttransNo		
        this.txttransNo.setVisible(true);		
        this.txttransNo.setHorizontalAlignment(2);		
        this.txttransNo.setMaxLength(100);		
        this.txttransNo.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtInvoiceTaskId,txtInvoiceType,currentStatus,prmtbizSys,txttransNo}));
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
        this.setBounds(new Rectangle(0, 0, 1122, 462));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 1122, 462));
        titlePanel.setBounds(new Rectangle(13, 34, 1097, 66));
        this.add(titlePanel, new KDLayout.Constraints(13, 34, 1097, 66, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabel1.setBounds(new Rectangle(16, 13, 171, 19));
        this.add(kDLabel1, new KDLayout.Constraints(16, 13, 171, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kdtMoreInvoiceEntry.setBounds(new Rectangle(14, 112, 1093, 317));
        kdtMoreInvoiceEntry_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtMoreInvoiceEntry,new com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo(),null,false);
        this.add(kdtMoreInvoiceEntry_detailPanel, new KDLayout.Constraints(14, 112, 1093, 317, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM_SCALE | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        conttransNo.setBounds(new Rectangle(14, 437, 270, 19));
        this.add(conttransNo, new KDLayout.Constraints(14, 437, 270, 19, 0));
        //titlePanel
        titlePanel.setLayout(new KDLayout());
        titlePanel.putClientProperty("OriginalBounds", new Rectangle(13, 34, 1097, 66));        contcurrentStatus.setBounds(new Rectangle(823, 22, 250, 19));
        titlePanel.add(contcurrentStatus, new KDLayout.Constraints(823, 22, 250, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contInvoiceType.setBounds(new Rectangle(283, 22, 250, 19));
        titlePanel.add(contInvoiceType, new KDLayout.Constraints(283, 22, 250, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contInvoiceTaskId.setBounds(new Rectangle(15, 22, 250, 19));
        titlePanel.add(contInvoiceTaskId, new KDLayout.Constraints(15, 22, 250, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizSys.setBounds(new Rectangle(552, 22, 250, 19));
        titlePanel.add(contbizSys, new KDLayout.Constraints(552, 22, 250, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //contcurrentStatus
        contcurrentStatus.setBoundEditor(currentStatus);
        //contInvoiceType
        contInvoiceType.setBoundEditor(txtInvoiceType);
        //contInvoiceTaskId
        contInvoiceTaskId.setBoundEditor(txtInvoiceTaskId);
        //contbizSys
        contbizSys.setBoundEditor(prmtbizSys);
        //conttransNo
        conttransNo.setBoundEditor(txttransNo);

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
		dataBinder.registerBinding("MoreInvoiceEntry.seq", int.class, this.kdtMoreInvoiceEntry, "seq.text");
		dataBinder.registerBinding("MoreInvoiceEntry", com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo.class, this.kdtMoreInvoiceEntry, "userObject");
		dataBinder.registerBinding("MoreInvoiceEntry.InvoiceReqID", String.class, this.kdtMoreInvoiceEntry, "InvoiceReqID.text");
		dataBinder.registerBinding("MoreInvoiceEntry.InvoiceID", String.class, this.kdtMoreInvoiceEntry, "InvoiceID.text");
		dataBinder.registerBinding("MoreInvoiceEntry.InvoiceDone_Code", String.class, this.kdtMoreInvoiceEntry, "InvoiceDone_Code.text");
		dataBinder.registerBinding("MoreInvoiceEntry.InvoiceDone_Number", String.class, this.kdtMoreInvoiceEntry, "InvoiceDone_Number.text");
		dataBinder.registerBinding("MoreInvoiceEntry.InvoiceDownloadURL", String.class, this.kdtMoreInvoiceEntry, "InvoiceDownloadURL.text");
		dataBinder.registerBinding("MoreInvoiceEntry.ReceiptPrintBillID", String.class, this.kdtMoreInvoiceEntry, "ReceiptPrintBillID.text");
		dataBinder.registerBinding("MoreInvoiceEntry.InvoiceReqCreatTime", java.util.Date.class, this.kdtMoreInvoiceEntry, "InvoiceReqCreatTime.text");
		dataBinder.registerBinding("MoreInvoiceEntry.InvoiceCreatTime", java.util.Date.class, this.kdtMoreInvoiceEntry, "InvoiceCreatTime.text");
		dataBinder.registerBinding("MoreInvoiceEntry.InvoiceDoneCreatTime", java.util.Date.class, this.kdtMoreInvoiceEntry, "InvoiceDoneCreatTime.text");
		dataBinder.registerBinding("currentStatus", com.kingdee.eas.custom.businessbills.InvoiceTypeEnum.class, this.currentStatus, "selectedItem");
		dataBinder.registerBinding("InvoiceType", String.class, this.txtInvoiceType, "text");
		dataBinder.registerBinding("InvoiceTaskId", String.class, this.txtInvoiceTaskId, "text");
		dataBinder.registerBinding("bizSys", com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo.class, this.prmtbizSys, "data");
		dataBinder.registerBinding("transNo", String.class, this.txttransNo, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bizinterface.app.InvoiceMappingEditUIHandler";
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
        this.txtInvoiceTaskId.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo)ov;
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
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.InvoiceReqID", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.InvoiceID", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.InvoiceDone_Code", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.InvoiceDone_Number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.InvoiceDownloadURL", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.ReceiptPrintBillID", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.InvoiceReqCreatTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.InvoiceCreatTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("MoreInvoiceEntry.InvoiceDoneCreatTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currentStatus", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("InvoiceType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("InvoiceTaskId", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("transNo", ValidateHelper.ON_SAVE);    		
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
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("MoreInvoiceEntry.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.InvoiceReqID"));
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.InvoiceID"));
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.InvoiceDone_Code"));
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.InvoiceDone_Number"));
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.InvoiceDownloadURL"));
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.ReceiptPrintBillID"));
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.InvoiceReqCreatTime"));
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.InvoiceCreatTime"));
    	sic.add(new SelectorItemInfo("MoreInvoiceEntry.InvoiceDoneCreatTime"));
        sic.add(new SelectorItemInfo("currentStatus"));
        sic.add(new SelectorItemInfo("InvoiceType"));
        sic.add(new SelectorItemInfo("InvoiceTaskId"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizSys.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizSys.id"));
        	sic.add(new SelectorItemInfo("bizSys.number"));
        	sic.add(new SelectorItemInfo("bizSys.name"));
		}
        sic.add(new SelectorItemInfo("transNo"));
        return sic;
    }        

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bizinterface.client", "InvoiceMappingEditUI");
    }

    /**
     * output getEditUIName method
     */
    protected String getEditUIName()
    {
        return com.kingdee.eas.custom.bizinterface.client.InvoiceMappingEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo objectValue = new com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }



    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {
        return kdtMoreInvoiceEntry;
	}
    /**
     * output applyDefaultValue method
     */
    protected void applyDefaultValue(IObjectValue vo) {        
		vo.put("currentStatus","0");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}