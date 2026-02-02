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
public abstract class AbstractBizInterfaceConfigEditUI extends com.kingdee.eas.framework.client.EditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractBizInterfaceConfigEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterfaceName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterfaceType;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkinterfaceStatus;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkinterfaceEncryption;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntry4Filter;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntry4Filter_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer4;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer continterfaceNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsavePath;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contmassageCode;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtEntry4UserFilter;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtEntry4UserFilter_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtinterfaceName;
    protected com.kingdee.bos.ctrl.swing.KDComboBox interfaceType;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contencryptRole;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisNewInvoice;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtencryptRole;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtinterfaceNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtsavePath;
    protected com.kingdee.bos.ctrl.swing.KDComboBox massageCode;
    protected com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractBizInterfaceConfigEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractBizInterfaceConfigEditUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.continterfaceName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.continterfaceType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkinterfaceStatus = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkinterfaceEncryption = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.kdtEntry4Filter = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kDLabelContainer4 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDPanel1 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.continterfaceNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsavePath = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contmassageCode = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdtEntry4UserFilter = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.txtinterfaceName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.interfaceType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtDescription = new com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox();
        this.contencryptRole = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisNewInvoice = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.txtencryptRole = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtinterfaceNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtsavePath = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.massageCode = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.continterfaceName.setName("continterfaceName");
        this.continterfaceType.setName("continterfaceType");
        this.chkinterfaceStatus.setName("chkinterfaceStatus");
        this.chkinterfaceEncryption.setName("chkinterfaceEncryption");
        this.kdtEntry4Filter.setName("kdtEntry4Filter");
        this.kDLabelContainer4.setName("kDLabelContainer4");
        this.kDPanel1.setName("kDPanel1");
        this.continterfaceNumber.setName("continterfaceNumber");
        this.contsavePath.setName("contsavePath");
        this.contmassageCode.setName("contmassageCode");
        this.kdtEntry4UserFilter.setName("kdtEntry4UserFilter");
        this.txtinterfaceName.setName("txtinterfaceName");
        this.interfaceType.setName("interfaceType");
        this.txtDescription.setName("txtDescription");
        this.contencryptRole.setName("contencryptRole");
        this.chkisNewInvoice.setName("chkisNewInvoice");
        this.txtencryptRole.setName("txtencryptRole");
        this.txtinterfaceNumber.setName("txtinterfaceNumber");
        this.txtsavePath.setName("txtsavePath");
        this.massageCode.setName("massageCode");
        // CoreUI		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemPrint.setVisible(false);		
        this.menuItemPrintPreview.setVisible(false);
        // continterfaceName		
        this.continterfaceName.setBoundLabelText(resHelper.getString("continterfaceName.boundLabelText"));		
        this.continterfaceName.setBoundLabelLength(100);		
        this.continterfaceName.setBoundLabelUnderline(true);		
        this.continterfaceName.setVisible(true);
        // continterfaceType		
        this.continterfaceType.setBoundLabelText(resHelper.getString("continterfaceType.boundLabelText"));		
        this.continterfaceType.setBoundLabelLength(100);		
        this.continterfaceType.setBoundLabelUnderline(true);		
        this.continterfaceType.setVisible(true);
        // chkinterfaceStatus		
        this.chkinterfaceStatus.setText(resHelper.getString("chkinterfaceStatus.text"));		
        this.chkinterfaceStatus.setVisible(true);		
        this.chkinterfaceStatus.setHorizontalAlignment(2);
        // chkinterfaceEncryption		
        this.chkinterfaceEncryption.setText(resHelper.getString("chkinterfaceEncryption.text"));		
        this.chkinterfaceEncryption.setVisible(true);		
        this.chkinterfaceEncryption.setHorizontalAlignment(2);
        // kdtEntry4Filter
		String kdtEntry4FilterStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;int</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"filterField\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"filterCondition\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"2\" /><t:Column t:key=\"filterValue\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"3\" /><t:Column t:key=\"filterRelation\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{filterField}</t:Cell><t:Cell>$Resource{filterCondition}</t:Cell><t:Cell>$Resource{filterValue}</t:Cell><t:Cell>$Resource{filterRelation}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntry4Filter.setFormatXml(resHelper.translateString("kdtEntry4Filter",kdtEntry4FilterStrXML));

                this.kdtEntry4Filter.putBindContents("editData",new String[] {"seq","filterField","filterCondition","filterValue","filterRelation"});


        this.kdtEntry4Filter.checkParsed();
        KDTextField kdtEntry4Filter_filterField_TextField = new KDTextField();
        kdtEntry4Filter_filterField_TextField.setName("kdtEntry4Filter_filterField_TextField");
        kdtEntry4Filter_filterField_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry4Filter_filterField_CellEditor = new KDTDefaultCellEditor(kdtEntry4Filter_filterField_TextField);
        this.kdtEntry4Filter.getColumn("filterField").setEditor(kdtEntry4Filter_filterField_CellEditor);
        KDComboBox kdtEntry4Filter_filterCondition_ComboBox = new KDComboBox();
        kdtEntry4Filter_filterCondition_ComboBox.setName("kdtEntry4Filter_filterCondition_ComboBox");
        kdtEntry4Filter_filterCondition_ComboBox.setVisible(true);
        kdtEntry4Filter_filterCondition_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.FilterConditionEnum").toArray());
        KDTDefaultCellEditor kdtEntry4Filter_filterCondition_CellEditor = new KDTDefaultCellEditor(kdtEntry4Filter_filterCondition_ComboBox);
        this.kdtEntry4Filter.getColumn("filterCondition").setEditor(kdtEntry4Filter_filterCondition_CellEditor);
        KDTextField kdtEntry4Filter_filterValue_TextField = new KDTextField();
        kdtEntry4Filter_filterValue_TextField.setName("kdtEntry4Filter_filterValue_TextField");
        kdtEntry4Filter_filterValue_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry4Filter_filterValue_CellEditor = new KDTDefaultCellEditor(kdtEntry4Filter_filterValue_TextField);
        this.kdtEntry4Filter.getColumn("filterValue").setEditor(kdtEntry4Filter_filterValue_CellEditor);
        KDComboBox kdtEntry4Filter_filterRelation_ComboBox = new KDComboBox();
        kdtEntry4Filter_filterRelation_ComboBox.setName("kdtEntry4Filter_filterRelation_ComboBox");
        kdtEntry4Filter_filterRelation_ComboBox.setVisible(true);
        kdtEntry4Filter_filterRelation_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.FilterRelationEnum").toArray());
        KDTDefaultCellEditor kdtEntry4Filter_filterRelation_CellEditor = new KDTDefaultCellEditor(kdtEntry4Filter_filterRelation_ComboBox);
        this.kdtEntry4Filter.getColumn("filterRelation").setEditor(kdtEntry4Filter_filterRelation_CellEditor);
        // kDLabelContainer4		
        this.kDLabelContainer4.setBoundLabelText(resHelper.getString("kDLabelContainer4.boundLabelText"));		
        this.kDLabelContainer4.setBoundLabelLength(100);		
        this.kDLabelContainer4.setBoundLabelUnderline(true);		
        this.kDLabelContainer4.setBoundLabelAlignment(7);		
        this.kDLabelContainer4.setVisible(true);
        // kDPanel1		
        this.kDPanel1.setBorder(new TitledBorder(""));
        // continterfaceNumber		
        this.continterfaceNumber.setBoundLabelText(resHelper.getString("continterfaceNumber.boundLabelText"));		
        this.continterfaceNumber.setBoundLabelLength(100);		
        this.continterfaceNumber.setBoundLabelUnderline(true);		
        this.continterfaceNumber.setVisible(true);
        // contsavePath		
        this.contsavePath.setBoundLabelText(resHelper.getString("contsavePath.boundLabelText"));		
        this.contsavePath.setBoundLabelLength(100);		
        this.contsavePath.setBoundLabelUnderline(true);		
        this.contsavePath.setVisible(true);
        // contmassageCode		
        this.contmassageCode.setBoundLabelText(resHelper.getString("contmassageCode.boundLabelText"));		
        this.contmassageCode.setBoundLabelLength(100);		
        this.contmassageCode.setBoundLabelUnderline(true);		
        this.contmassageCode.setVisible(true);
        // kdtEntry4UserFilter
		String kdtEntry4UserFilterStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;int</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"userName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"roleLevel\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{userName}</t:Cell><t:Cell>$Resource{roleLevel}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntry4UserFilter.setFormatXml(resHelper.translateString("kdtEntry4UserFilter",kdtEntry4UserFilterStrXML));

                this.kdtEntry4UserFilter.putBindContents("editData",new String[] {"seq","userName","roleLevel"});


        this.kdtEntry4UserFilter.checkParsed();
        KDTextField kdtEntry4UserFilter_userName_TextField = new KDTextField();
        kdtEntry4UserFilter_userName_TextField.setName("kdtEntry4UserFilter_userName_TextField");
        kdtEntry4UserFilter_userName_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntry4UserFilter_userName_CellEditor = new KDTDefaultCellEditor(kdtEntry4UserFilter_userName_TextField);
        this.kdtEntry4UserFilter.getColumn("userName").setEditor(kdtEntry4UserFilter_userName_CellEditor);
        KDComboBox kdtEntry4UserFilter_roleLevel_ComboBox = new KDComboBox();
        kdtEntry4UserFilter_roleLevel_ComboBox.setName("kdtEntry4UserFilter_roleLevel_ComboBox");
        kdtEntry4UserFilter_roleLevel_ComboBox.setVisible(true);
        kdtEntry4UserFilter_roleLevel_ComboBox.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.RoleLevelEnum").toArray());
        KDTDefaultCellEditor kdtEntry4UserFilter_roleLevel_CellEditor = new KDTDefaultCellEditor(kdtEntry4UserFilter_roleLevel_ComboBox);
        this.kdtEntry4UserFilter.getColumn("roleLevel").setEditor(kdtEntry4UserFilter_roleLevel_CellEditor);
        // txtinterfaceName		
        this.txtinterfaceName.setVisible(true);		
        this.txtinterfaceName.setHorizontalAlignment(2);		
        this.txtinterfaceName.setMaxLength(100);		
        this.txtinterfaceName.setRequired(false);
        // interfaceType		
        this.interfaceType.setVisible(true);		
        this.interfaceType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.InterfaceTypeEnum").toArray());		
        this.interfaceType.setRequired(false);
        // txtDescription
        // contencryptRole		
        this.contencryptRole.setBoundLabelText(resHelper.getString("contencryptRole.boundLabelText"));		
        this.contencryptRole.setBoundLabelLength(20);		
        this.contencryptRole.setBoundLabelUnderline(true);		
        this.contencryptRole.setVisible(true);		
        this.contencryptRole.setBoundLabelAlignment(1);
        // chkisNewInvoice		
        this.chkisNewInvoice.setText(resHelper.getString("chkisNewInvoice.text"));		
        this.chkisNewInvoice.setVisible(true);		
        this.chkisNewInvoice.setHorizontalAlignment(2);
        // txtencryptRole		
        this.txtencryptRole.setVisible(true);		
        this.txtencryptRole.setHorizontalAlignment(2);		
        this.txtencryptRole.setMaxLength(100);		
        this.txtencryptRole.setRequired(false);
        // txtinterfaceNumber		
        this.txtinterfaceNumber.setVisible(true);		
        this.txtinterfaceNumber.setHorizontalAlignment(2);		
        this.txtinterfaceNumber.setMaxLength(100);		
        this.txtinterfaceNumber.setRequired(false);
        // txtsavePath		
        this.txtsavePath.setVisible(true);		
        this.txtsavePath.setHorizontalAlignment(2);		
        this.txtsavePath.setMaxLength(100);		
        this.txtsavePath.setRequired(false);
        // massageCode		
        this.massageCode.setVisible(true);		
        this.massageCode.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.StringCodeEnum").toArray());		
        this.massageCode.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtinterfaceName,interfaceType,chkinterfaceStatus,chkinterfaceEncryption,txtinterfaceNumber,txtencryptRole,txtsavePath,massageCode,chkisNewInvoice}));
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
        this.setBounds(new Rectangle(0, 0, 728, 437));
        this.setLayout(null);
        continterfaceName.setBounds(new Rectangle(29, 17, 270, 19));
        this.add(continterfaceName, null);
        continterfaceType.setBounds(new Rectangle(420, 17, 270, 19));
        this.add(continterfaceType, null);
        chkinterfaceStatus.setBounds(new Rectangle(516, 157, 146, 19));
        this.add(chkinterfaceStatus, null);
        chkinterfaceEncryption.setBounds(new Rectangle(516, 183, 139, 19));
        this.add(chkinterfaceEncryption, null);
        kdtEntry4Filter.setBounds(new Rectangle(29, 114, 434, 142));
        kdtEntry4Filter_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntry4Filter,new com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4FilterInfo(),null,false);
        this.add(kdtEntry4Filter_detailPanel, null);
		kdtEntry4Filter_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("filterCondition","1");
vo.put("filterRelation","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        kDLabelContainer4.setBounds(new Rectangle(420, 47, 268, 19));
        this.add(kDLabelContainer4, null);
        kDPanel1.setBounds(new Rectangle(489, 134, 201, 183));
        this.add(kDPanel1, null);
        continterfaceNumber.setBounds(new Rectangle(29, 47, 270, 19));
        this.add(continterfaceNumber, null);
        contsavePath.setBounds(new Rectangle(29, 78, 270, 19));
        this.add(contsavePath, null);
        contmassageCode.setBounds(new Rectangle(420, 78, 270, 19));
        this.add(contmassageCode, null);
        kdtEntry4UserFilter.setBounds(new Rectangle(29, 269, 430, 154));
        kdtEntry4UserFilter_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntry4UserFilter,new com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4UserFilterInfo(),null,false);
        this.add(kdtEntry4UserFilter_detailPanel, null);
		kdtEntry4UserFilter_detailPanel.addAddListener(new com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener() {
			public void beforeEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
				IObjectValue vo = event.getObjectValue();
vo.put("roleLevel","1");
			}
			public void afterEvent(com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent event) throws Exception {
			}
		});
        //continterfaceName
        continterfaceName.setBoundEditor(txtinterfaceName);
        //continterfaceType
        continterfaceType.setBoundEditor(interfaceType);
        //kDLabelContainer4
        kDLabelContainer4.setBoundEditor(txtDescription);
        //kDPanel1
        kDPanel1.setLayout(null);        contencryptRole.setBounds(new Rectangle(16, 99, 165, 44));
        kDPanel1.add(contencryptRole, null);
        chkisNewInvoice.setBounds(new Rectangle(27, 74, 126, 19));
        kDPanel1.add(chkisNewInvoice, null);
        //contencryptRole
        contencryptRole.setBoundEditor(txtencryptRole);
        //continterfaceNumber
        continterfaceNumber.setBoundEditor(txtinterfaceNumber);
        //contsavePath
        contsavePath.setBoundEditor(txtsavePath);
        //contmassageCode
        contmassageCode.setBoundEditor(massageCode);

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
		dataBinder.registerBinding("interfaceStatus", boolean.class, this.chkinterfaceStatus, "selected");
		dataBinder.registerBinding("interfaceEncryption", boolean.class, this.chkinterfaceEncryption, "selected");
		dataBinder.registerBinding("Entry4Filter.seq", int.class, this.kdtEntry4Filter, "seq.text");
		dataBinder.registerBinding("Entry4Filter", com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4FilterInfo.class, this.kdtEntry4Filter, "userObject");
		dataBinder.registerBinding("Entry4Filter.filterField", String.class, this.kdtEntry4Filter, "filterField.text");
		dataBinder.registerBinding("Entry4Filter.filterValue", String.class, this.kdtEntry4Filter, "filterValue.text");
		dataBinder.registerBinding("Entry4Filter.filterCondition", com.kingdee.util.enums.Enum.class, this.kdtEntry4Filter, "filterCondition.text");
		dataBinder.registerBinding("Entry4Filter.filterRelation", com.kingdee.util.enums.Enum.class, this.kdtEntry4Filter, "filterRelation.text");
		dataBinder.registerBinding("Entry4UserFilter.seq", int.class, this.kdtEntry4UserFilter, "seq.text");
		dataBinder.registerBinding("Entry4UserFilter", com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4UserFilterInfo.class, this.kdtEntry4UserFilter, "userObject");
		dataBinder.registerBinding("Entry4UserFilter.userName", String.class, this.kdtEntry4UserFilter, "userName.text");
		dataBinder.registerBinding("Entry4UserFilter.roleLevel", com.kingdee.util.enums.Enum.class, this.kdtEntry4UserFilter, "roleLevel.text");
		dataBinder.registerBinding("interfaceName", String.class, this.txtinterfaceName, "text");
		dataBinder.registerBinding("interfaceType", com.kingdee.eas.custom.businessbills.InterfaceTypeEnum.class, this.interfaceType, "selectedItem");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "_multiLangItem");
		dataBinder.registerBinding("isNewInvoice", boolean.class, this.chkisNewInvoice, "selected");
		dataBinder.registerBinding("encryptRole", String.class, this.txtencryptRole, "text");
		dataBinder.registerBinding("interfaceNumber", String.class, this.txtinterfaceNumber, "text");
		dataBinder.registerBinding("savePath", String.class, this.txtsavePath, "text");
		dataBinder.registerBinding("massageCode", com.kingdee.eas.custom.businessbills.StringCodeEnum.class, this.massageCode, "selectedItem");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bizinterface.app.BizInterfaceConfigEditUIHandler";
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
        this.txtinterfaceName.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo)ov;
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
		getValidateHelper().registerBindProperty("interfaceStatus", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interfaceEncryption", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4Filter.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4Filter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4Filter.filterField", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4Filter.filterValue", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4Filter.filterCondition", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4Filter.filterRelation", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4UserFilter.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4UserFilter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4UserFilter.userName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Entry4UserFilter.roleLevel", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interfaceName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interfaceType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isNewInvoice", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("encryptRole", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("interfaceNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("savePath", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("massageCode", ValidateHelper.ON_SAVE);    		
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
        sic.add(new SelectorItemInfo("interfaceStatus"));
        sic.add(new SelectorItemInfo("interfaceEncryption"));
    	sic.add(new SelectorItemInfo("Entry4Filter.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entry4Filter.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("Entry4Filter.filterField"));
    	sic.add(new SelectorItemInfo("Entry4Filter.filterValue"));
    	sic.add(new SelectorItemInfo("Entry4Filter.filterCondition"));
    	sic.add(new SelectorItemInfo("Entry4Filter.filterRelation"));
    	sic.add(new SelectorItemInfo("Entry4UserFilter.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("Entry4UserFilter.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("Entry4UserFilter.userName"));
    	sic.add(new SelectorItemInfo("Entry4UserFilter.roleLevel"));
        sic.add(new SelectorItemInfo("interfaceName"));
        sic.add(new SelectorItemInfo("interfaceType"));
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("isNewInvoice"));
        sic.add(new SelectorItemInfo("encryptRole"));
        sic.add(new SelectorItemInfo("interfaceNumber"));
        sic.add(new SelectorItemInfo("savePath"));
        sic.add(new SelectorItemInfo("massageCode"));
        return sic;
    }        

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bizinterface.client", "BizInterfaceConfigEditUI");
    }

    /**
     * output getEditUIName method
     */
    protected String getEditUIName()
    {
        return com.kingdee.eas.custom.bizinterface.client.BizInterfaceConfigEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo objectValue = new com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }



    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {
        return kdtEntry4Filter;
	}
    /**
     * output applyDefaultValue method
     */
    protected void applyDefaultValue(IObjectValue vo) {        
		vo.put("interfaceType","1");
vo.put("massageCode","ISO-8859-1");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}