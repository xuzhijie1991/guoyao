/**
 * output package name
 */
package com.kingdee.eas.custom.basedata.client;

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
public abstract class AbstractPrefabricatedCertMappingEditUI extends com.kingdee.eas.framework.client.EditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractPrefabricatedCertMappingEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer4;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtRoleDetials;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtRoleDetials_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttemplateName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contnumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttemplateView;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkIsUseSql;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsqlCode;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttemplateName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtnumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttemplateView;
    protected com.kingdee.bos.ctrl.swing.KDScrollPane kDScrollPane1;
    protected com.kingdee.bos.ctrl.swing.KDTextArea txtSqlCode;
    protected com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractPrefabricatedCertMappingEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractPrefabricatedCertMappingEditUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.kDLabelContainer4 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdtRoleDetials = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.conttemplateName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contnumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttemplateView = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkIsUseSql = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contsqlCode = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtDescription = new com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox();
        this.txttemplateName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtnumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttemplateView = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDScrollPane1 = new com.kingdee.bos.ctrl.swing.KDScrollPane();
        this.txtSqlCode = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.kDLabelContainer4.setName("kDLabelContainer4");
        this.kdtRoleDetials.setName("kdtRoleDetials");
        this.conttemplateName.setName("conttemplateName");
        this.contnumber.setName("contnumber");
        this.conttemplateView.setName("conttemplateView");
        this.chkIsUseSql.setName("chkIsUseSql");
        this.contsqlCode.setName("contsqlCode");
        this.txtDescription.setName("txtDescription");
        this.txttemplateName.setName("txttemplateName");
        this.txtnumber.setName("txtnumber");
        this.txttemplateView.setName("txttemplateView");
        this.kDScrollPane1.setName("kDScrollPane1");
        this.txtSqlCode.setName("txtSqlCode");
        // CoreUI		
        this.btnAddNew.setEnabled(false);		
        this.btnAddNew.setVisible(false);		
        this.btnCancelCancel.setEnabled(false);		
        this.btnCancelCancel.setVisible(false);		
        this.btnCancel.setEnabled(false);		
        this.btnCancel.setVisible(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemAddNew.setEnabled(false);		
        this.menuItemAddNew.setVisible(false);		
        this.menuItemPrint.setVisible(false);		
        this.menuItemPrintPreview.setVisible(false);		
        this.menuBiz.setEnabled(false);		
        this.menuBiz.setVisible(false);		
        this.menuItemCancelCancel.setEnabled(false);		
        this.menuItemCancelCancel.setVisible(false);		
        this.menuItemCancel.setEnabled(false);		
        this.menuItemCancel.setVisible(false);
        // kDLabelContainer4		
        this.kDLabelContainer4.setBoundLabelText(resHelper.getString("kDLabelContainer4.boundLabelText"));		
        this.kDLabelContainer4.setBoundLabelLength(100);		
        this.kDLabelContainer4.setBoundLabelUnderline(true);		
        this.kDLabelContainer4.setBoundLabelAlignment(7);		
        this.kDLabelContainer4.setVisible(true);
        // kdtRoleDetials
		String kdtRoleDetialsStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol7\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol8\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol9\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol10\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol11\"><c:Protection hidden=\"true\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"filedName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"1\" /><t:Column t:key=\"filedNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"2\" /><t:Column t:key=\"isHeader\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"3\" /><t:Column t:key=\"debitEntry\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"4\" /><t:Column t:key=\"lendingEntry\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"5\" /><t:Column t:key=\"conditions\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"6\" t:styleID=\"sCol6\" /><t:Column t:key=\"billStatus\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"7\" t:styleID=\"sCol7\" /><t:Column t:key=\"lendingPro1GetDataSql\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"8\" t:styleID=\"sCol8\" /><t:Column t:key=\"lendingPro2GetDataSql\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"9\" t:styleID=\"sCol9\" /><t:Column t:key=\"reserved1\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"10\" t:styleID=\"sCol10\" /><t:Column t:key=\"reserved2\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"11\" t:styleID=\"sCol11\" /><t:Column t:key=\"isDefaultSupplier\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"12\" /><t:Column t:key=\"isRentend\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"13\" /><t:Column t:key=\"isOutTable\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"14\" /><t:Column t:key=\"isReady\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"15\" /><t:Column t:key=\"tenBizType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"16\" /><t:Column t:key=\"chargeType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"17\" /><t:Column t:key=\"payWay\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"18\" /><t:Column t:key=\"debitPro1GetDataSql\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"19\" /><t:Column t:key=\"debitPro2GetDataSql\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"20\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{filedName}</t:Cell><t:Cell>$Resource{filedNumber}</t:Cell><t:Cell>$Resource{isHeader}</t:Cell><t:Cell>$Resource{debitEntry}</t:Cell><t:Cell>$Resource{lendingEntry}</t:Cell><t:Cell>$Resource{conditions}</t:Cell><t:Cell>$Resource{billStatus}</t:Cell><t:Cell>$Resource{lendingPro1GetDataSql}</t:Cell><t:Cell>$Resource{lendingPro2GetDataSql}</t:Cell><t:Cell>$Resource{reserved1}</t:Cell><t:Cell>$Resource{reserved2}</t:Cell><t:Cell>$Resource{isDefaultSupplier}</t:Cell><t:Cell>$Resource{isRentend}</t:Cell><t:Cell>$Resource{isOutTable}</t:Cell><t:Cell>$Resource{isReady}</t:Cell><t:Cell>$Resource{tenBizType}</t:Cell><t:Cell>$Resource{chargeType}</t:Cell><t:Cell>$Resource{payWay}</t:Cell><t:Cell>$Resource{debitPro1GetDataSql}</t:Cell><t:Cell>$Resource{debitPro2GetDataSql}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtRoleDetials.setFormatXml(resHelper.translateString("kdtRoleDetials",kdtRoleDetialsStrXML));

                this.kdtRoleDetials.putBindContents("editData",new String[] {"seq","filedName","filedNumber","isHeader","debitEntry","lendingEntry","conditions","billStatus","lendingPro1GetDataSql","lendingPro2GetDataSql","reserved1","reserved2","isDefaultSupplier","isRentend","isOutTable","isReady","tenBizType","chargeType","payWay","debitPro1GetDataSql","debitPro2GetDataSql"});


        this.kdtRoleDetials.checkParsed();
        KDTextField kdtRoleDetials_filedName_TextField = new KDTextField();
        kdtRoleDetials_filedName_TextField.setName("kdtRoleDetials_filedName_TextField");
        kdtRoleDetials_filedName_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRoleDetials_filedName_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_filedName_TextField);
        this.kdtRoleDetials.getColumn("filedName").setEditor(kdtRoleDetials_filedName_CellEditor);
        KDTextField kdtRoleDetials_filedNumber_TextField = new KDTextField();
        kdtRoleDetials_filedNumber_TextField.setName("kdtRoleDetials_filedNumber_TextField");
        kdtRoleDetials_filedNumber_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtRoleDetials_filedNumber_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_filedNumber_TextField);
        this.kdtRoleDetials.getColumn("filedNumber").setEditor(kdtRoleDetials_filedNumber_CellEditor);
        KDCheckBox kdtRoleDetials_isHeader_CheckBox = new KDCheckBox();
        kdtRoleDetials_isHeader_CheckBox.setName("kdtRoleDetials_isHeader_CheckBox");
        KDTDefaultCellEditor kdtRoleDetials_isHeader_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_isHeader_CheckBox);
        this.kdtRoleDetials.getColumn("isHeader").setEditor(kdtRoleDetials_isHeader_CellEditor);
        final KDBizPromptBox kdtRoleDetials_debitEntry_PromptBox = new KDBizPromptBox();
        kdtRoleDetials_debitEntry_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
        kdtRoleDetials_debitEntry_PromptBox.setVisible(true);
        kdtRoleDetials_debitEntry_PromptBox.setEditable(true);
        kdtRoleDetials_debitEntry_PromptBox.setDisplayFormat("$number$");
        kdtRoleDetials_debitEntry_PromptBox.setEditFormat("$number$");
        kdtRoleDetials_debitEntry_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRoleDetials_debitEntry_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_debitEntry_PromptBox);
        this.kdtRoleDetials.getColumn("debitEntry").setEditor(kdtRoleDetials_debitEntry_CellEditor);
        ObjectValueRender kdtRoleDetials_debitEntry_OVR = new ObjectValueRender();
        kdtRoleDetials_debitEntry_OVR.setFormat(new BizDataFormat("$longName$"));
        this.kdtRoleDetials.getColumn("debitEntry").setRenderer(kdtRoleDetials_debitEntry_OVR);
        final KDBizPromptBox kdtRoleDetials_lendingEntry_PromptBox = new KDBizPromptBox();
        kdtRoleDetials_lendingEntry_PromptBox.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
        kdtRoleDetials_lendingEntry_PromptBox.setVisible(true);
        kdtRoleDetials_lendingEntry_PromptBox.setEditable(true);
        kdtRoleDetials_lendingEntry_PromptBox.setDisplayFormat("$number$");
        kdtRoleDetials_lendingEntry_PromptBox.setEditFormat("$number$");
        kdtRoleDetials_lendingEntry_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRoleDetials_lendingEntry_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_lendingEntry_PromptBox);
        this.kdtRoleDetials.getColumn("lendingEntry").setEditor(kdtRoleDetials_lendingEntry_CellEditor);
        ObjectValueRender kdtRoleDetials_lendingEntry_OVR = new ObjectValueRender();
        kdtRoleDetials_lendingEntry_OVR.setFormat(new BizDataFormat("$longName$"));
        this.kdtRoleDetials.getColumn("lendingEntry").setRenderer(kdtRoleDetials_lendingEntry_OVR);
        final KDBizPromptBox kdtRoleDetials_conditions_PromptBox = new KDBizPromptBox();
        kdtRoleDetials_conditions_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.VoucherTempConditionQuery");
        kdtRoleDetials_conditions_PromptBox.setVisible(true);
        kdtRoleDetials_conditions_PromptBox.setEditable(true);
        kdtRoleDetials_conditions_PromptBox.setDisplayFormat("$number$");
        kdtRoleDetials_conditions_PromptBox.setEditFormat("$number$");
        kdtRoleDetials_conditions_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRoleDetials_conditions_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_conditions_PromptBox);
        this.kdtRoleDetials.getColumn("conditions").setEditor(kdtRoleDetials_conditions_CellEditor);
        ObjectValueRender kdtRoleDetials_conditions_OVR = new ObjectValueRender();
        kdtRoleDetials_conditions_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtRoleDetials.getColumn("conditions").setRenderer(kdtRoleDetials_conditions_OVR);
        KDComboBox kdtRoleDetials_billStatus_ComboBox = new KDComboBox();
        kdtRoleDetials_billStatus_ComboBox.setName("kdtRoleDetials_billStatus_ComboBox");
        kdtRoleDetials_billStatus_ComboBox.setVisible(true);
        kdtRoleDetials_billStatus_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.tenantStatus").toArray());
        KDTDefaultCellEditor kdtRoleDetials_billStatus_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_billStatus_ComboBox);
        this.kdtRoleDetials.getColumn("billStatus").setEditor(kdtRoleDetials_billStatus_CellEditor);
        KDTextField kdtRoleDetials_lendingPro1GetDataSql_TextField = new KDTextField();
        kdtRoleDetials_lendingPro1GetDataSql_TextField.setName("kdtRoleDetials_lendingPro1GetDataSql_TextField");
        kdtRoleDetials_lendingPro1GetDataSql_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtRoleDetials_lendingPro1GetDataSql_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_lendingPro1GetDataSql_TextField);
        this.kdtRoleDetials.getColumn("lendingPro1GetDataSql").setEditor(kdtRoleDetials_lendingPro1GetDataSql_CellEditor);
        KDTextField kdtRoleDetials_lendingPro2GetDataSql_TextField = new KDTextField();
        kdtRoleDetials_lendingPro2GetDataSql_TextField.setName("kdtRoleDetials_lendingPro2GetDataSql_TextField");
        kdtRoleDetials_lendingPro2GetDataSql_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtRoleDetials_lendingPro2GetDataSql_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_lendingPro2GetDataSql_TextField);
        this.kdtRoleDetials.getColumn("lendingPro2GetDataSql").setEditor(kdtRoleDetials_lendingPro2GetDataSql_CellEditor);
        KDTextField kdtRoleDetials_reserved1_TextField = new KDTextField();
        kdtRoleDetials_reserved1_TextField.setName("kdtRoleDetials_reserved1_TextField");
        kdtRoleDetials_reserved1_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtRoleDetials_reserved1_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_reserved1_TextField);
        this.kdtRoleDetials.getColumn("reserved1").setEditor(kdtRoleDetials_reserved1_CellEditor);
        KDTextField kdtRoleDetials_reserved2_TextField = new KDTextField();
        kdtRoleDetials_reserved2_TextField.setName("kdtRoleDetials_reserved2_TextField");
        kdtRoleDetials_reserved2_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtRoleDetials_reserved2_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_reserved2_TextField);
        this.kdtRoleDetials.getColumn("reserved2").setEditor(kdtRoleDetials_reserved2_CellEditor);
        KDCheckBox kdtRoleDetials_isDefaultSupplier_CheckBox = new KDCheckBox();
        kdtRoleDetials_isDefaultSupplier_CheckBox.setName("kdtRoleDetials_isDefaultSupplier_CheckBox");
        KDTDefaultCellEditor kdtRoleDetials_isDefaultSupplier_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_isDefaultSupplier_CheckBox);
        this.kdtRoleDetials.getColumn("isDefaultSupplier").setEditor(kdtRoleDetials_isDefaultSupplier_CellEditor);
        KDCheckBox kdtRoleDetials_isRentend_CheckBox = new KDCheckBox();
        kdtRoleDetials_isRentend_CheckBox.setName("kdtRoleDetials_isRentend_CheckBox");
        KDTDefaultCellEditor kdtRoleDetials_isRentend_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_isRentend_CheckBox);
        this.kdtRoleDetials.getColumn("isRentend").setEditor(kdtRoleDetials_isRentend_CellEditor);
        KDCheckBox kdtRoleDetials_isOutTable_CheckBox = new KDCheckBox();
        kdtRoleDetials_isOutTable_CheckBox.setName("kdtRoleDetials_isOutTable_CheckBox");
        KDTDefaultCellEditor kdtRoleDetials_isOutTable_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_isOutTable_CheckBox);
        this.kdtRoleDetials.getColumn("isOutTable").setEditor(kdtRoleDetials_isOutTable_CellEditor);
        KDCheckBox kdtRoleDetials_isReady_CheckBox = new KDCheckBox();
        kdtRoleDetials_isReady_CheckBox.setName("kdtRoleDetials_isReady_CheckBox");
        KDTDefaultCellEditor kdtRoleDetials_isReady_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_isReady_CheckBox);
        this.kdtRoleDetials.getColumn("isReady").setEditor(kdtRoleDetials_isReady_CellEditor);
        final KDBizPromptBox kdtRoleDetials_tenBizType_PromptBox = new KDBizPromptBox();
        kdtRoleDetials_tenBizType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");
        kdtRoleDetials_tenBizType_PromptBox.setVisible(true);
        kdtRoleDetials_tenBizType_PromptBox.setEditable(true);
        kdtRoleDetials_tenBizType_PromptBox.setDisplayFormat("$number$");
        kdtRoleDetials_tenBizType_PromptBox.setEditFormat("$number$");
        kdtRoleDetials_tenBizType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRoleDetials_tenBizType_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_tenBizType_PromptBox);
        this.kdtRoleDetials.getColumn("tenBizType").setEditor(kdtRoleDetials_tenBizType_CellEditor);
        ObjectValueRender kdtRoleDetials_tenBizType_OVR = new ObjectValueRender();
        kdtRoleDetials_tenBizType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtRoleDetials.getColumn("tenBizType").setRenderer(kdtRoleDetials_tenBizType_OVR);
        final KDBizPromptBox kdtRoleDetials_chargeType_PromptBox = new KDBizPromptBox();
        kdtRoleDetials_chargeType_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        kdtRoleDetials_chargeType_PromptBox.setVisible(true);
        kdtRoleDetials_chargeType_PromptBox.setEditable(true);
        kdtRoleDetials_chargeType_PromptBox.setDisplayFormat("$number$");
        kdtRoleDetials_chargeType_PromptBox.setEditFormat("$number$");
        kdtRoleDetials_chargeType_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRoleDetials_chargeType_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_chargeType_PromptBox);
        this.kdtRoleDetials.getColumn("chargeType").setEditor(kdtRoleDetials_chargeType_CellEditor);
        ObjectValueRender kdtRoleDetials_chargeType_OVR = new ObjectValueRender();
        kdtRoleDetials_chargeType_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtRoleDetials.getColumn("chargeType").setRenderer(kdtRoleDetials_chargeType_OVR);
        final KDBizPromptBox kdtRoleDetials_payWay_PromptBox = new KDBizPromptBox();
        kdtRoleDetials_payWay_PromptBox.setQueryInfo("com.kingdee.eas.custom.basedata.app.PayFundQuery");
        kdtRoleDetials_payWay_PromptBox.setVisible(true);
        kdtRoleDetials_payWay_PromptBox.setEditable(true);
        kdtRoleDetials_payWay_PromptBox.setDisplayFormat("$number$");
        kdtRoleDetials_payWay_PromptBox.setEditFormat("$number$");
        kdtRoleDetials_payWay_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtRoleDetials_payWay_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_payWay_PromptBox);
        this.kdtRoleDetials.getColumn("payWay").setEditor(kdtRoleDetials_payWay_CellEditor);
        ObjectValueRender kdtRoleDetials_payWay_OVR = new ObjectValueRender();
        kdtRoleDetials_payWay_OVR.setFormat(new BizDataFormat("$name$"));
        this.kdtRoleDetials.getColumn("payWay").setRenderer(kdtRoleDetials_payWay_OVR);
        KDTextField kdtRoleDetials_debitPro1GetDataSql_TextField = new KDTextField();
        kdtRoleDetials_debitPro1GetDataSql_TextField.setName("kdtRoleDetials_debitPro1GetDataSql_TextField");
        kdtRoleDetials_debitPro1GetDataSql_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtRoleDetials_debitPro1GetDataSql_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_debitPro1GetDataSql_TextField);
        this.kdtRoleDetials.getColumn("debitPro1GetDataSql").setEditor(kdtRoleDetials_debitPro1GetDataSql_CellEditor);
        KDTextField kdtRoleDetials_debitPro2GetDataSql_TextField = new KDTextField();
        kdtRoleDetials_debitPro2GetDataSql_TextField.setName("kdtRoleDetials_debitPro2GetDataSql_TextField");
        kdtRoleDetials_debitPro2GetDataSql_TextField.setMaxLength(255);
        KDTDefaultCellEditor kdtRoleDetials_debitPro2GetDataSql_CellEditor = new KDTDefaultCellEditor(kdtRoleDetials_debitPro2GetDataSql_TextField);
        this.kdtRoleDetials.getColumn("debitPro2GetDataSql").setEditor(kdtRoleDetials_debitPro2GetDataSql_CellEditor);
        // conttemplateName		
        this.conttemplateName.setBoundLabelText(resHelper.getString("conttemplateName.boundLabelText"));		
        this.conttemplateName.setBoundLabelLength(100);		
        this.conttemplateName.setBoundLabelUnderline(true);		
        this.conttemplateName.setVisible(true);
        // contnumber		
        this.contnumber.setBoundLabelText(resHelper.getString("contnumber.boundLabelText"));		
        this.contnumber.setBoundLabelLength(100);		
        this.contnumber.setBoundLabelUnderline(true);		
        this.contnumber.setVisible(true);
        // conttemplateView		
        this.conttemplateView.setBoundLabelText(resHelper.getString("conttemplateView.boundLabelText"));		
        this.conttemplateView.setBoundLabelLength(100);		
        this.conttemplateView.setBoundLabelUnderline(true);		
        this.conttemplateView.setVisible(true);
        // chkIsUseSql		
        this.chkIsUseSql.setText(resHelper.getString("chkIsUseSql.text"));		
        this.chkIsUseSql.setVisible(true);		
        this.chkIsUseSql.setHorizontalAlignment(2);
        // contsqlCode		
        this.contsqlCode.setBoundLabelText(resHelper.getString("contsqlCode.boundLabelText"));		
        this.contsqlCode.setBoundLabelLength(100);		
        this.contsqlCode.setBoundLabelUnderline(true);		
        this.contsqlCode.setVisible(true);
        // txtDescription
        // txttemplateName		
        this.txttemplateName.setVisible(true);		
        this.txttemplateName.setHorizontalAlignment(2);		
        this.txttemplateName.setMaxLength(100);		
        this.txttemplateName.setRequired(false);
        // txtnumber		
        this.txtnumber.setVisible(true);		
        this.txtnumber.setHorizontalAlignment(2);		
        this.txtnumber.setMaxLength(80);		
        this.txtnumber.setRequired(false);
        // txttemplateView		
        this.txttemplateView.setVisible(true);		
        this.txttemplateView.setHorizontalAlignment(2);		
        this.txttemplateView.setMaxLength(255);		
        this.txttemplateView.setRequired(false);
        // kDScrollPane1
        // txtSqlCode
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txttemplateName,txttemplateView,txtDescription,txtnumber,kdtRoleDetials,chkIsUseSql}));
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
        this.setBounds(new Rectangle(0, 0, 818, 500));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(0, 0, 818, 500));
        kDLabelContainer4.setBounds(new Rectangle(437, 38, 345, 19));
        this.add(kDLabelContainer4, new KDLayout.Constraints(437, 38, 345, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kdtRoleDetials.setBounds(new Rectangle(23, 128, 765, 349));
        kdtRoleDetials_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtRoleDetials,new com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialInfo(),null,false);
        this.add(kdtRoleDetials_detailPanel, new KDLayout.Constraints(23, 128, 765, 349, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM_SCALE | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
		kdtRoleDetials_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("billStatus","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        conttemplateName.setBounds(new Rectangle(21, 12, 330, 19));
        this.add(conttemplateName, new KDLayout.Constraints(21, 12, 330, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contnumber.setBounds(new Rectangle(437, 12, 347, 19));
        this.add(contnumber, new KDLayout.Constraints(437, 12, 347, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        conttemplateView.setBounds(new Rectangle(21, 38, 329, 19));
        this.add(conttemplateView, new KDLayout.Constraints(21, 38, 329, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        chkIsUseSql.setBounds(new Rectangle(21, 64, 130, 19));
        this.add(chkIsUseSql, new KDLayout.Constraints(21, 64, 130, 19, 0));
        contsqlCode.setBounds(new Rectangle(437, 66, 345, 49));
        this.add(contsqlCode, new KDLayout.Constraints(437, 66, 345, 49, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //kDLabelContainer4
        kDLabelContainer4.setBoundEditor(txtDescription);
        //conttemplateName
        conttemplateName.setBoundEditor(txttemplateName);
        //contnumber
        contnumber.setBoundEditor(txtnumber);
        //conttemplateView
        conttemplateView.setBoundEditor(txttemplateView);
        //contsqlCode
        contsqlCode.setBoundEditor(kDScrollPane1);
        //kDScrollPane1
        kDScrollPane1.getViewport().add(txtSqlCode, null);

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
		dataBinder.registerBinding("RoleDetials.seq", int.class, this.kdtRoleDetials, "seq.text");
		dataBinder.registerBinding("RoleDetials", com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialInfo.class, this.kdtRoleDetials, "userObject");
		dataBinder.registerBinding("RoleDetials.debitEntry", java.lang.Object.class, this.kdtRoleDetials, "debitEntry.text");
		dataBinder.registerBinding("RoleDetials.lendingEntry", java.lang.Object.class, this.kdtRoleDetials, "lendingEntry.text");
		dataBinder.registerBinding("RoleDetials.debitPro1GetDataSql", String.class, this.kdtRoleDetials, "debitPro1GetDataSql.text");
		dataBinder.registerBinding("RoleDetials.debitPro2GetDataSql", String.class, this.kdtRoleDetials, "debitPro2GetDataSql.text");
		dataBinder.registerBinding("RoleDetials.lendingPro1GetDataSql", String.class, this.kdtRoleDetials, "lendingPro1GetDataSql.text");
		dataBinder.registerBinding("RoleDetials.lendingPro2GetDataSql", String.class, this.kdtRoleDetials, "lendingPro2GetDataSql.text");
		dataBinder.registerBinding("RoleDetials.billStatus", com.kingdee.util.enums.Enum.class, this.kdtRoleDetials, "billStatus.text");
		dataBinder.registerBinding("RoleDetials.reserved1", String.class, this.kdtRoleDetials, "reserved1.text");
		dataBinder.registerBinding("RoleDetials.reserved2", String.class, this.kdtRoleDetials, "reserved2.text");
		dataBinder.registerBinding("RoleDetials.filedName", String.class, this.kdtRoleDetials, "filedName.text");
		dataBinder.registerBinding("RoleDetials.filedNumber", String.class, this.kdtRoleDetials, "filedNumber.text");
		dataBinder.registerBinding("RoleDetials.isHeader", boolean.class, this.kdtRoleDetials, "isHeader.text");
		dataBinder.registerBinding("RoleDetials.conditions", java.lang.Object.class, this.kdtRoleDetials, "conditions.text");
		dataBinder.registerBinding("RoleDetials.isDefaultSupplier", boolean.class, this.kdtRoleDetials, "isDefaultSupplier.text");
		dataBinder.registerBinding("RoleDetials.isRentend", boolean.class, this.kdtRoleDetials, "isRentend.text");
		dataBinder.registerBinding("RoleDetials.isOutTable", boolean.class, this.kdtRoleDetials, "isOutTable.text");
		dataBinder.registerBinding("RoleDetials.isReady", boolean.class, this.kdtRoleDetials, "isReady.text");
		dataBinder.registerBinding("RoleDetials.tenBizType", java.lang.Object.class, this.kdtRoleDetials, "tenBizType.text");
		dataBinder.registerBinding("RoleDetials.chargeType", java.lang.Object.class, this.kdtRoleDetials, "chargeType.text");
		dataBinder.registerBinding("RoleDetials.payWay", java.lang.Object.class, this.kdtRoleDetials, "payWay.text");
		dataBinder.registerBinding("IsUseSql", boolean.class, this.chkIsUseSql, "selected");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "_multiLangItem");
		dataBinder.registerBinding("templateName", String.class, this.txttemplateName, "text");
		dataBinder.registerBinding("number", String.class, this.txtnumber, "text");
		dataBinder.registerBinding("templateView", String.class, this.txttemplateView, "text");
		dataBinder.registerBinding("sqlCode", String.class, this.txtSqlCode, "text");		
	}
	//Regiester UI State
	private void registerUIState(){
	        getActionManager().registerUIState(STATUS_ADDNEW, this.txtDescription, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_EDIT, this.txtDescription, ActionStateConst.ENABLED);					 	        		
	        getActionManager().registerUIState(STATUS_VIEW, this.txtDescription, ActionStateConst.DISABLED);		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.basedata.app.PrefabricatedCertMappingEditUIHandler";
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
        this.txttemplateName.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo)ov;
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
		getValidateHelper().registerBindProperty("RoleDetials.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.debitEntry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.lendingEntry", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.debitPro1GetDataSql", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.debitPro2GetDataSql", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.lendingPro1GetDataSql", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.lendingPro2GetDataSql", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.billStatus", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.reserved1", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.reserved2", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.filedName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.filedNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.isHeader", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.conditions", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.isDefaultSupplier", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.isRentend", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.isOutTable", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.isReady", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.tenBizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.chargeType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("RoleDetials.payWay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("IsUseSql", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("templateName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("templateView", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("sqlCode", ValidateHelper.ON_SAVE);    		
	}



    /**
     * output setOprtState method
     */
    public void setOprtState(String oprtType)
    {
        super.setOprtState(oprtType);
        if (STATUS_ADDNEW.equals(this.oprtState)) {
		            this.txtDescription.setEnabled(true);
        } else if (STATUS_EDIT.equals(this.oprtState)) {
		            this.txtDescription.setEnabled(true);
        } else if (STATUS_VIEW.equals(this.oprtState)) {
		            this.txtDescription.setEnabled(false);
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
    	sic.add(new SelectorItemInfo("RoleDetials.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RoleDetials.*"));
		}
		else{
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RoleDetials.debitEntry.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("RoleDetials.debitEntry.id"));
			sic.add(new SelectorItemInfo("RoleDetials.debitEntry.longName"));
			sic.add(new SelectorItemInfo("RoleDetials.debitEntry.name"));
        	sic.add(new SelectorItemInfo("RoleDetials.debitEntry.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RoleDetials.lendingEntry.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("RoleDetials.lendingEntry.id"));
			sic.add(new SelectorItemInfo("RoleDetials.lendingEntry.longName"));
			sic.add(new SelectorItemInfo("RoleDetials.lendingEntry.name"));
        	sic.add(new SelectorItemInfo("RoleDetials.lendingEntry.number"));
		}
    	sic.add(new SelectorItemInfo("RoleDetials.debitPro1GetDataSql"));
    	sic.add(new SelectorItemInfo("RoleDetials.debitPro2GetDataSql"));
    	sic.add(new SelectorItemInfo("RoleDetials.lendingPro1GetDataSql"));
    	sic.add(new SelectorItemInfo("RoleDetials.lendingPro2GetDataSql"));
    	sic.add(new SelectorItemInfo("RoleDetials.billStatus"));
    	sic.add(new SelectorItemInfo("RoleDetials.reserved1"));
    	sic.add(new SelectorItemInfo("RoleDetials.reserved2"));
    	sic.add(new SelectorItemInfo("RoleDetials.filedName"));
    	sic.add(new SelectorItemInfo("RoleDetials.filedNumber"));
    	sic.add(new SelectorItemInfo("RoleDetials.isHeader"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RoleDetials.conditions.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("RoleDetials.conditions.id"));
			sic.add(new SelectorItemInfo("RoleDetials.conditions.name"));
        	sic.add(new SelectorItemInfo("RoleDetials.conditions.number"));
		}
    	sic.add(new SelectorItemInfo("RoleDetials.isDefaultSupplier"));
    	sic.add(new SelectorItemInfo("RoleDetials.isRentend"));
    	sic.add(new SelectorItemInfo("RoleDetials.isOutTable"));
    	sic.add(new SelectorItemInfo("RoleDetials.isReady"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RoleDetials.tenBizType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("RoleDetials.tenBizType.id"));
			sic.add(new SelectorItemInfo("RoleDetials.tenBizType.name"));
        	sic.add(new SelectorItemInfo("RoleDetials.tenBizType.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RoleDetials.chargeType.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("RoleDetials.chargeType.id"));
			sic.add(new SelectorItemInfo("RoleDetials.chargeType.name"));
        	sic.add(new SelectorItemInfo("RoleDetials.chargeType.number"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("RoleDetials.payWay.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("RoleDetials.payWay.id"));
			sic.add(new SelectorItemInfo("RoleDetials.payWay.name"));
        	sic.add(new SelectorItemInfo("RoleDetials.payWay.number"));
		}
        sic.add(new SelectorItemInfo("IsUseSql"));
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("templateName"));
        sic.add(new SelectorItemInfo("number"));
        sic.add(new SelectorItemInfo("templateView"));
        sic.add(new SelectorItemInfo("sqlCode"));
        return sic;
    }        

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.basedata.client", "PrefabricatedCertMappingEditUI");
    }

    /**
     * output getEditUIName method
     */
    protected String getEditUIName()
    {
        return com.kingdee.eas.custom.basedata.client.PrefabricatedCertMappingEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.basedata.PrefabricatedCertMappingFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo objectValue = new com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }



    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {
        return kdtRoleDetials;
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