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
public abstract class AbstractMoneyTypeEditUI extends com.kingdee.eas.framework.client.EditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractMoneyTypeEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer3;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer4;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbeforeOrAfter;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpayWay;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcostType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteasNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteasName;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisContract;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisRev;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisPay;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisPre;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpayWayStr;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrevCash;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox txtName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtSimpleName;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDComboBox beforeOrAfter;
    protected com.kingdee.bos.ctrl.swing.KDComboBox payWay;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcostType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteasNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteasName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtpayWayStr;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtrevCash;
    protected com.kingdee.eas.custom.basedata.MoneyTypeInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractMoneyTypeEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractMoneyTypeEditUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer4 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbeforeOrAfter = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpayWay = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcostType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteasNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteasName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.chkisContract = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisRev = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisPay = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.chkisPre = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contpayWayStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrevCash = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtName = new com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox();
        this.txtSimpleName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtDescription = new com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox();
        this.beforeOrAfter = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.payWay = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.prmtcostType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txteasNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txteasName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtpayWayStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtrevCash = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.kDLabelContainer2.setName("kDLabelContainer2");
        this.kDLabelContainer3.setName("kDLabelContainer3");
        this.kDLabelContainer4.setName("kDLabelContainer4");
        this.contbeforeOrAfter.setName("contbeforeOrAfter");
        this.contpayWay.setName("contpayWay");
        this.contcostType.setName("contcostType");
        this.conteasNumber.setName("conteasNumber");
        this.conteasName.setName("conteasName");
        this.chkisContract.setName("chkisContract");
        this.chkisRev.setName("chkisRev");
        this.chkisPay.setName("chkisPay");
        this.chkisPre.setName("chkisPre");
        this.contpayWayStr.setName("contpayWayStr");
        this.contrevCash.setName("contrevCash");
        this.txtNumber.setName("txtNumber");
        this.txtName.setName("txtName");
        this.txtSimpleName.setName("txtSimpleName");
        this.txtDescription.setName("txtDescription");
        this.beforeOrAfter.setName("beforeOrAfter");
        this.payWay.setName("payWay");
        this.prmtcostType.setName("prmtcostType");
        this.txteasNumber.setName("txteasNumber");
        this.txteasName.setName("txteasName");
        this.txtpayWayStr.setName("txtpayWayStr");
        this.txtrevCash.setName("txtrevCash");
        // CoreUI		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemPrint.setVisible(false);		
        this.menuItemPrintPreview.setVisible(false);
        // kDLabelContainer1		
        this.kDLabelContainer1.setBoundLabelText(resHelper.getString("kDLabelContainer1.boundLabelText"));		
        this.kDLabelContainer1.setBoundLabelLength(100);		
        this.kDLabelContainer1.setBoundLabelUnderline(true);
        // kDLabelContainer2		
        this.kDLabelContainer2.setBoundLabelText(resHelper.getString("kDLabelContainer2.boundLabelText"));		
        this.kDLabelContainer2.setBoundLabelLength(100);		
        this.kDLabelContainer2.setBoundLabelUnderline(true);
        // kDLabelContainer3		
        this.kDLabelContainer3.setBoundLabelText(resHelper.getString("kDLabelContainer3.boundLabelText"));		
        this.kDLabelContainer3.setBoundLabelLength(100);		
        this.kDLabelContainer3.setBoundLabelUnderline(true);		
        this.kDLabelContainer3.setVisible(false);
        // kDLabelContainer4		
        this.kDLabelContainer4.setBoundLabelText(resHelper.getString("kDLabelContainer4.boundLabelText"));		
        this.kDLabelContainer4.setBoundLabelLength(100);		
        this.kDLabelContainer4.setBoundLabelUnderline(true);		
        this.kDLabelContainer4.setBoundLabelAlignment(7);		
        this.kDLabelContainer4.setVisible(false);
        // contbeforeOrAfter		
        this.contbeforeOrAfter.setBoundLabelText(resHelper.getString("contbeforeOrAfter.boundLabelText"));		
        this.contbeforeOrAfter.setBoundLabelLength(100);		
        this.contbeforeOrAfter.setBoundLabelUnderline(true);
        // contpayWay		
        this.contpayWay.setBoundLabelText(resHelper.getString("contpayWay.boundLabelText"));		
        this.contpayWay.setBoundLabelLength(100);		
        this.contpayWay.setBoundLabelUnderline(true);
        // contcostType		
        this.contcostType.setBoundLabelText(resHelper.getString("contcostType.boundLabelText"));		
        this.contcostType.setBoundLabelLength(100);		
        this.contcostType.setBoundLabelUnderline(true);		
        this.contcostType.setVisible(true);
        // conteasNumber		
        this.conteasNumber.setBoundLabelText(resHelper.getString("conteasNumber.boundLabelText"));		
        this.conteasNumber.setBoundLabelLength(100);		
        this.conteasNumber.setBoundLabelUnderline(true);		
        this.conteasNumber.setVisible(true);
        // conteasName		
        this.conteasName.setBoundLabelText(resHelper.getString("conteasName.boundLabelText"));		
        this.conteasName.setBoundLabelLength(100);		
        this.conteasName.setBoundLabelUnderline(true);		
        this.conteasName.setVisible(true);
        // chkisContract		
        this.chkisContract.setText(resHelper.getString("chkisContract.text"));		
        this.chkisContract.setHorizontalAlignment(2);
        // chkisRev		
        this.chkisRev.setText(resHelper.getString("chkisRev.text"));		
        this.chkisRev.setHorizontalAlignment(2);
        // chkisPay		
        this.chkisPay.setText(resHelper.getString("chkisPay.text"));		
        this.chkisPay.setHorizontalAlignment(2);
        // chkisPre		
        this.chkisPre.setText(resHelper.getString("chkisPre.text"));		
        this.chkisPre.setHorizontalAlignment(2);
        // contpayWayStr		
        this.contpayWayStr.setBoundLabelText(resHelper.getString("contpayWayStr.boundLabelText"));		
        this.contpayWayStr.setBoundLabelLength(100);		
        this.contpayWayStr.setBoundLabelUnderline(true);		
        this.contpayWayStr.setVisible(true);
        // contrevCash		
        this.contrevCash.setBoundLabelText(resHelper.getString("contrevCash.boundLabelText"));		
        this.contrevCash.setBoundLabelLength(100);		
        this.contrevCash.setBoundLabelUnderline(true);		
        this.contrevCash.setVisible(false);		
        this.contrevCash.setEnabled(false);
        // txtNumber		
        this.txtNumber.setMaxLength(80);		
        this.txtNumber.setRequired(true);
        // txtName		
        this.txtName.setRequired(true);
        // txtSimpleName		
        this.txtSimpleName.setMaxLength(80);		
        this.txtSimpleName.setVisible(false);
        // txtDescription		
        this.txtDescription.setVisible(false);
        // beforeOrAfter		
        this.beforeOrAfter.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.beforeOrAfterEnum").toArray());		
        this.beforeOrAfter.setRequired(false);
        // payWay		
        this.payWay.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.RevDirectionEnum").toArray());		
        this.payWay.setRequired(false);
        // prmtcostType		
        this.prmtcostType.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");		
        this.prmtcostType.setEditable(true);		
        this.prmtcostType.setDisplayFormat("$name$");		
        this.prmtcostType.setEditFormat("$number$");		
        this.prmtcostType.setCommitFormat("$number$");		
        this.prmtcostType.setRequired(false);
        this.prmtcostType.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    prmtcostType_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // txteasNumber		
        this.txteasNumber.setHorizontalAlignment(2);		
        this.txteasNumber.setMaxLength(100);		
        this.txteasNumber.setRequired(false);
        // txteasName		
        this.txteasName.setHorizontalAlignment(2);		
        this.txteasName.setMaxLength(100);		
        this.txteasName.setRequired(false);
        // txtpayWayStr		
        this.txtpayWayStr.setHorizontalAlignment(2);		
        this.txtpayWayStr.setMaxLength(100);		
        this.txtpayWayStr.setRequired(true);
        // txtrevCash		
        this.txtrevCash.setHorizontalAlignment(2);		
        this.txtrevCash.setMaxLength(100);		
        this.txtrevCash.setRequired(false);		
        this.txtrevCash.setEnabled(false);		
        this.txtrevCash.setVisible(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtName,txtNumber,txtpayWayStr,prmtcostType,txteasNumber,txteasName,payWay,beforeOrAfter,txtrevCash,chkisContract,chkisRev,chkisPay,chkisPre,txtDescription,txtSimpleName}));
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
        this.setBounds(new Rectangle(0, 0, 641, 352));
        this.setLayout(null);
        kDLabelContainer1.setBounds(new Rectangle(32, 25, 270, 19));
        this.add(kDLabelContainer1, null);
        kDLabelContainer2.setBounds(new Rectangle(331, 25, 270, 19));
        this.add(kDLabelContainer2, null);
        kDLabelContainer3.setBounds(new Rectangle(325, 252, 270, 19));
        this.add(kDLabelContainer3, null);
        kDLabelContainer4.setBounds(new Rectangle(325, 295, 270, 19));
        this.add(kDLabelContainer4, null);
        contbeforeOrAfter.setBounds(new Rectangle(331, 130, 270, 19));
        this.add(contbeforeOrAfter, null);
        contpayWay.setBounds(new Rectangle(32, 130, 270, 19));
        this.add(contpayWay, null);
        contcostType.setBounds(new Rectangle(331, 60, 270, 19));
        this.add(contcostType, null);
        conteasNumber.setBounds(new Rectangle(32, 95, 270, 19));
        this.add(conteasNumber, null);
        conteasName.setBounds(new Rectangle(331, 95, 270, 19));
        this.add(conteasName, null);
        chkisContract.setBounds(new Rectangle(32, 200, 270, 19));
        this.add(chkisContract, null);
        chkisRev.setBounds(new Rectangle(330, 200, 270, 19));
        this.add(chkisRev, null);
        chkisPay.setBounds(new Rectangle(32, 237, 270, 19));
        this.add(chkisPay, null);
        chkisPre.setBounds(new Rectangle(328, 237, 270, 19));
        this.add(chkisPre, null);
        contpayWayStr.setBounds(new Rectangle(32, 60, 270, 19));
        this.add(contpayWayStr, null);
        contrevCash.setBounds(new Rectangle(32, 165, 270, 19));
        this.add(contrevCash, null);
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(txtNumber);
        //kDLabelContainer2
        kDLabelContainer2.setBoundEditor(txtName);
        //kDLabelContainer3
        kDLabelContainer3.setBoundEditor(txtSimpleName);
        //kDLabelContainer4
        kDLabelContainer4.setBoundEditor(txtDescription);
        //contbeforeOrAfter
        contbeforeOrAfter.setBoundEditor(beforeOrAfter);
        //contpayWay
        contpayWay.setBoundEditor(payWay);
        //contcostType
        contcostType.setBoundEditor(prmtcostType);
        //conteasNumber
        conteasNumber.setBoundEditor(txteasNumber);
        //conteasName
        conteasName.setBoundEditor(txteasName);
        //contpayWayStr
        contpayWayStr.setBoundEditor(txtpayWayStr);
        //contrevCash
        contrevCash.setBoundEditor(txtrevCash);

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
		dataBinder.registerBinding("isContract", boolean.class, this.chkisContract, "selected");
		dataBinder.registerBinding("isRev", boolean.class, this.chkisRev, "selected");
		dataBinder.registerBinding("isPay", boolean.class, this.chkisPay, "selected");
		dataBinder.registerBinding("isPre", boolean.class, this.chkisPre, "selected");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("name", String.class, this.txtName, "_multiLangItem");
		dataBinder.registerBinding("simpleName", String.class, this.txtSimpleName, "text");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "_multiLangItem");
		dataBinder.registerBinding("beforeOrAfter", com.kingdee.eas.custom.businessbills.beforeOrAfterEnum.class, this.beforeOrAfter, "selectedItem");
		dataBinder.registerBinding("payWay", com.kingdee.eas.custom.businessbills.RevDirectionEnum.class, this.payWay, "selectedItem");
		dataBinder.registerBinding("costType", com.kingdee.eas.custom.basedata.CostTypeInfo.class, this.prmtcostType, "data");
		dataBinder.registerBinding("easNumber", String.class, this.txteasNumber, "text");
		dataBinder.registerBinding("easName", String.class, this.txteasName, "text");
		dataBinder.registerBinding("payWayStr", String.class, this.txtpayWayStr, "text");
		dataBinder.registerBinding("revCash", String.class, this.txtrevCash, "text");		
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
	    return "com.kingdee.eas.custom.basedata.app.MoneyTypeEditUIHandler";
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
        this.editData = (com.kingdee.eas.custom.basedata.MoneyTypeInfo)ov;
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
	 * ????????У??
	 */
	protected void registerValidator() {
    	getValidateHelper().setCustomValidator( getValidator() );
		getValidateHelper().registerBindProperty("isContract", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isRev", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isPay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isPre", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("name", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("simpleName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("beforeOrAfter", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("payWay", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("costType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("easNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("easName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("payWayStr", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("revCash", ValidateHelper.ON_SAVE);    		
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
     * output prmtcostType_dataChanged method
     */
    protected void prmtcostType_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
        //write your code here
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
        sic.add(new SelectorItemInfo("isContract"));
        sic.add(new SelectorItemInfo("isRev"));
        sic.add(new SelectorItemInfo("isPay"));
        sic.add(new SelectorItemInfo("isPre"));
        sic.add(new SelectorItemInfo("number"));
        sic.add(new SelectorItemInfo("name"));
        sic.add(new SelectorItemInfo("simpleName"));
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("beforeOrAfter"));
        sic.add(new SelectorItemInfo("payWay"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("costType.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("costType.id"));
        	sic.add(new SelectorItemInfo("costType.number"));
        	sic.add(new SelectorItemInfo("costType.name"));
		}
        sic.add(new SelectorItemInfo("easNumber"));
        sic.add(new SelectorItemInfo("easName"));
        sic.add(new SelectorItemInfo("payWayStr"));
        sic.add(new SelectorItemInfo("revCash"));
        return sic;
    }        

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.basedata.client", "MoneyTypeEditUI");
    }

    /**
     * output getEditUIName method
     */
    protected String getEditUIName()
    {
        return com.kingdee.eas.custom.basedata.client.MoneyTypeEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.basedata.MoneyTypeFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.basedata.MoneyTypeInfo objectValue = new com.kingdee.eas.custom.basedata.MoneyTypeInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


        
					protected void beforeStoreFields(ActionEvent arg0) throws Exception {
		if (com.kingdee.bos.ui.face.UIRuleUtil.isNull(txtNumber.getText())) {
			throw new com.kingdee.eas.common.EASBizException(com.kingdee.eas.common.EASBizException.CHECKBLANK,new Object[] {"编码"});
		}
		if (com.kingdee.bos.ui.face.UIRuleUtil.isNull(txtName.getItemDataByLang(new LanguageInfo(com.kingdee.eas.common.client.SysContext.getSysContext().getLocale())))) {
			throw new com.kingdee.eas.common.EASBizException(com.kingdee.eas.common.EASBizException.CHECKBLANK,new Object[] {"名称"});
		}
		if (com.kingdee.bos.ui.face.UIRuleUtil.isNull(txtpayWayStr.getText())) {
			throw new com.kingdee.eas.common.EASBizException(com.kingdee.eas.common.EASBizException.CHECKBLANK,new Object[] {"收付方向"});
		}
			super.beforeStoreFields(arg0);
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
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}