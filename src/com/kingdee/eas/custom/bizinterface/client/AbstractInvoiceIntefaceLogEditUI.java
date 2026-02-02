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
public abstract class AbstractInvoiceIntefaceLogEditUI extends com.kingdee.eas.framework.client.EditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractInvoiceIntefaceLogEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizId;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer4;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstatusInteface;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contlogTitle;
    protected com.kingdee.bos.ctrl.swing.KDPanel bizPanel;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contrunPerson;
    protected com.kingdee.bos.ctrl.swing.KDContainer interfaceContainer;
    protected com.kingdee.bos.ctrl.swing.KDTextArea invoiceIDs;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkendDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDate;
    protected com.kingdee.bos.ctrl.swing.KDComboBox statusInteface;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtlogTitle;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteleasingCode;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabel kDLabel1;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox chkisPersonalRun;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbizSys;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteleasingCode;
    protected com.kingdee.bos.ctrl.swing.KDTextArea contractNumbers;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbizSys;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkbizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtrunPerson;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdataParam;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreturnParam;
    protected com.kingdee.bos.ctrl.swing.KDTextArea kDTextArea1;
    protected com.kingdee.bos.ctrl.swing.KDTextArea kDTextArea2;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton reRun;
    protected com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo editData = null;
    protected ActionReRunInvoiceLog actionReRunInvoiceLog = null;
    /**
     * output class constructor
     */
    public AbstractInvoiceIntefaceLogEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractInvoiceIntefaceLogEditUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        //actionReRunInvoiceLog
        this.actionReRunInvoiceLog = new ActionReRunInvoiceLog(this);
        getActionManager().registerAction("actionReRunInvoiceLog", actionReRunInvoiceLog);
         this.actionReRunInvoiceLog.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.contbizId = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer4 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstatusInteface = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contlogTitle = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.bizPanel = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.contbizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contrunPerson = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.interfaceContainer = new com.kingdee.bos.ctrl.swing.KDContainer();
        this.invoiceIDs = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.txtDescription = new com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox();
        this.pkendDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkstartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.statusInteface = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtlogTitle = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.conteleasingCode = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabel1 = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.chkisPersonalRun = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contbizSys = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txteleasingCode = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contractNumbers = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.prmtbizSys = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.pkbizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtrunPerson = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contdataParam = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contreturnParam = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDTextArea1 = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.kDTextArea2 = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.reRun = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.contbizId.setName("contbizId");
        this.kDLabelContainer4.setName("kDLabelContainer4");
        this.contendDate.setName("contendDate");
        this.contstartDate.setName("contstartDate");
        this.contstatusInteface.setName("contstatusInteface");
        this.contlogTitle.setName("contlogTitle");
        this.bizPanel.setName("bizPanel");
        this.contbizDate.setName("contbizDate");
        this.contrunPerson.setName("contrunPerson");
        this.interfaceContainer.setName("interfaceContainer");
        this.invoiceIDs.setName("invoiceIDs");
        this.txtDescription.setName("txtDescription");
        this.pkendDate.setName("pkendDate");
        this.pkstartDate.setName("pkstartDate");
        this.statusInteface.setName("statusInteface");
        this.txtlogTitle.setName("txtlogTitle");
        this.conteleasingCode.setName("conteleasingCode");
        this.contcontractNumber.setName("contcontractNumber");
        this.kDLabel1.setName("kDLabel1");
        this.chkisPersonalRun.setName("chkisPersonalRun");
        this.contbizSys.setName("contbizSys");
        this.txteleasingCode.setName("txteleasingCode");
        this.contractNumbers.setName("contractNumbers");
        this.prmtbizSys.setName("prmtbizSys");
        this.pkbizDate.setName("pkbizDate");
        this.txtrunPerson.setName("txtrunPerson");
        this.contdataParam.setName("contdataParam");
        this.contreturnParam.setName("contreturnParam");
        this.kDTextArea1.setName("kDTextArea1");
        this.kDTextArea2.setName("kDTextArea2");
        this.reRun.setName("reRun");
        // CoreUI		
        this.btnSave.setEnabled(false);		
        this.btnSave.setVisible(false);		
        this.btnCancelCancel.setEnabled(false);		
        this.btnCancelCancel.setVisible(false);		
        this.btnCancel.setEnabled(false);		
        this.btnCancel.setVisible(false);		
        this.btnFirst.setEnabled(false);		
        this.btnFirst.setVisible(false);		
        this.btnPre.setEnabled(false);		
        this.btnPre.setVisible(false);		
        this.btnNext.setEnabled(false);		
        this.btnNext.setVisible(false);		
        this.btnLast.setEnabled(false);		
        this.btnLast.setVisible(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemPrint.setVisible(false);		
        this.menuItemPrintPreview.setVisible(false);
        // contbizId		
        this.contbizId.setBoundLabelText(resHelper.getString("contbizId.boundLabelText"));		
        this.contbizId.setBoundLabelLength(100);		
        this.contbizId.setBoundLabelUnderline(true);		
        this.contbizId.setVisible(true);
        // kDLabelContainer4		
        this.kDLabelContainer4.setBoundLabelText(resHelper.getString("kDLabelContainer4.boundLabelText"));		
        this.kDLabelContainer4.setBoundLabelLength(100);		
        this.kDLabelContainer4.setBoundLabelUnderline(true);		
        this.kDLabelContainer4.setBoundLabelAlignment(7);		
        this.kDLabelContainer4.setVisible(true);
        // contendDate		
        this.contendDate.setBoundLabelText(resHelper.getString("contendDate.boundLabelText"));		
        this.contendDate.setBoundLabelLength(100);		
        this.contendDate.setBoundLabelUnderline(true);		
        this.contendDate.setVisible(true);
        // contstartDate		
        this.contstartDate.setBoundLabelText(resHelper.getString("contstartDate.boundLabelText"));		
        this.contstartDate.setBoundLabelLength(100);		
        this.contstartDate.setBoundLabelUnderline(true);		
        this.contstartDate.setVisible(true);
        // contstatusInteface		
        this.contstatusInteface.setBoundLabelText(resHelper.getString("contstatusInteface.boundLabelText"));		
        this.contstatusInteface.setBoundLabelLength(100);		
        this.contstatusInteface.setBoundLabelUnderline(true);		
        this.contstatusInteface.setVisible(true);
        // contlogTitle		
        this.contlogTitle.setBoundLabelText(resHelper.getString("contlogTitle.boundLabelText"));		
        this.contlogTitle.setBoundLabelLength(100);		
        this.contlogTitle.setBoundLabelUnderline(true);		
        this.contlogTitle.setVisible(true);
        // bizPanel		
        this.bizPanel.setBorder(new TitledBorder(""));
        // contbizDate		
        this.contbizDate.setBoundLabelText(resHelper.getString("contbizDate.boundLabelText"));		
        this.contbizDate.setBoundLabelLength(100);		
        this.contbizDate.setBoundLabelUnderline(true);		
        this.contbizDate.setVisible(true);
        // contrunPerson		
        this.contrunPerson.setBoundLabelText(resHelper.getString("contrunPerson.boundLabelText"));		
        this.contrunPerson.setBoundLabelLength(100);		
        this.contrunPerson.setBoundLabelUnderline(true);		
        this.contrunPerson.setVisible(true);
        // interfaceContainer		
        this.interfaceContainer.setTitle(resHelper.getString("interfaceContainer.title"));
        // invoiceIDs
        // txtDescription
        // pkendDate		
        this.pkendDate.setVisible(true);		
        this.pkendDate.setRequired(false);
        // pkstartDate		
        this.pkstartDate.setVisible(true);		
        this.pkstartDate.setRequired(false);
        // statusInteface		
        this.statusInteface.setVisible(true);		
        this.statusInteface.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.IntefaceStatusEnum").toArray());		
        this.statusInteface.setRequired(false);
        // txtlogTitle		
        this.txtlogTitle.setVisible(true);		
        this.txtlogTitle.setHorizontalAlignment(2);		
        this.txtlogTitle.setMaxLength(100);		
        this.txtlogTitle.setRequired(false);
        // conteleasingCode		
        this.conteleasingCode.setBoundLabelText(resHelper.getString("conteleasingCode.boundLabelText"));		
        this.conteleasingCode.setBoundLabelLength(100);		
        this.conteleasingCode.setBoundLabelUnderline(true);		
        this.conteleasingCode.setVisible(true);
        // contcontractNumber		
        this.contcontractNumber.setBoundLabelText(resHelper.getString("contcontractNumber.boundLabelText"));		
        this.contcontractNumber.setBoundLabelLength(100);		
        this.contcontractNumber.setBoundLabelUnderline(true);		
        this.contcontractNumber.setVisible(true);
        // kDLabel1		
        this.kDLabel1.setText(resHelper.getString("kDLabel1.text"));
        // chkisPersonalRun		
        this.chkisPersonalRun.setText(resHelper.getString("chkisPersonalRun.text"));		
        this.chkisPersonalRun.setVisible(true);		
        this.chkisPersonalRun.setHorizontalAlignment(2);
        // contbizSys		
        this.contbizSys.setBoundLabelText(resHelper.getString("contbizSys.boundLabelText"));		
        this.contbizSys.setBoundLabelLength(100);		
        this.contbizSys.setBoundLabelUnderline(true);		
        this.contbizSys.setVisible(true);
        // txteleasingCode		
        this.txteleasingCode.setVisible(true);		
        this.txteleasingCode.setHorizontalAlignment(2);		
        this.txteleasingCode.setMaxLength(100);		
        this.txteleasingCode.setRequired(false);
        // contractNumbers
        // prmtbizSys		
        this.prmtbizSys.setQueryInfo("com.kingdee.eas.custom.gl.bizupdate.basedata.app.SourceSysQuery");		
        this.prmtbizSys.setVisible(true);		
        this.prmtbizSys.setEditable(true);		
        this.prmtbizSys.setDisplayFormat("$name$");		
        this.prmtbizSys.setEditFormat("$number$");		
        this.prmtbizSys.setCommitFormat("$number$");		
        this.prmtbizSys.setRequired(false);
        // pkbizDate		
        this.pkbizDate.setVisible(true);		
        this.pkbizDate.setRequired(false);
        // txtrunPerson		
        this.txtrunPerson.setVisible(true);		
        this.txtrunPerson.setHorizontalAlignment(2);		
        this.txtrunPerson.setMaxLength(100);		
        this.txtrunPerson.setRequired(false);
        // contdataParam		
        this.contdataParam.setBoundLabelText(resHelper.getString("contdataParam.boundLabelText"));		
        this.contdataParam.setBoundLabelLength(25);		
        this.contdataParam.setBoundLabelUnderline(true);		
        this.contdataParam.setVisible(true);		
        this.contdataParam.setBoundLabelAlignment(1);		
        this.contdataParam.setBackground(new java.awt.Color(0,255,64));		
        this.contdataParam.setAutoscrolls(true);
        // contreturnParam		
        this.contreturnParam.setBoundLabelText(resHelper.getString("contreturnParam.boundLabelText"));		
        this.contreturnParam.setBoundLabelLength(25);		
        this.contreturnParam.setVisible(true);		
        this.contreturnParam.setBoundLabelAlignment(1);		
        this.contreturnParam.setBackground(new java.awt.Color(0,128,255));		
        this.contreturnParam.setAutoscrolls(true);
        // kDTextArea1
        // kDTextArea2
        // reRun
        this.reRun.setAction((IItemAction)ActionProxyFactory.getProxy(actionReRunInvoiceLog, new Class[] { IItemAction.class }, getServiceContext()));		
        this.reRun.setText(resHelper.getString("reRun.text"));		
        this.reRun.setIcon(com.kingdee.eas.util.client.EASResource.getIcon("imgTbtn_submit"));
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtlogTitle,pkstartDate,pkendDate,statusInteface,pkbizDate,txtrunPerson,txteleasingCode,chkisPersonalRun,prmtbizSys}));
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
        contbizId.setBounds(new Rectangle(24, 116, 270, 19));
        this.add(contbizId, new KDLayout.Constraints(24, 116, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer4.setBounds(new Rectangle(373, 43, 618, 19));
        this.add(kDLabelContainer4, new KDLayout.Constraints(373, 43, 618, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contendDate.setBounds(new Rectangle(723, 16, 270, 19));
        this.add(contendDate, new KDLayout.Constraints(723, 16, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contstartDate.setBounds(new Rectangle(373, 16, 270, 19));
        this.add(contstartDate, new KDLayout.Constraints(373, 16, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contstatusInteface.setBounds(new Rectangle(24, 43, 270, 19));
        this.add(contstatusInteface, new KDLayout.Constraints(24, 43, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contlogTitle.setBounds(new Rectangle(24, 16, 270, 19));
        this.add(contlogTitle, new KDLayout.Constraints(24, 16, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        bizPanel.setBounds(new Rectangle(10, 73, 995, 80));
        this.add(bizPanel, new KDLayout.Constraints(10, 73, 995, 80, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contbizDate.setBounds(new Rectangle(25, 601, 270, 19));
        this.add(contbizDate, new KDLayout.Constraints(25, 601, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contrunPerson.setBounds(new Rectangle(720, 601, 270, 19));
        this.add(contrunPerson, new KDLayout.Constraints(720, 601, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        interfaceContainer.setBounds(new Rectangle(15, 171, 983, 424));
        this.add(interfaceContainer, new KDLayout.Constraints(15, 171, 983, 424, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //contbizId
        contbizId.setBoundEditor(invoiceIDs);
        //kDLabelContainer4
        kDLabelContainer4.setBoundEditor(txtDescription);
        //contendDate
        contendDate.setBoundEditor(pkendDate);
        //contstartDate
        contstartDate.setBoundEditor(pkstartDate);
        //contstatusInteface
        contstatusInteface.setBoundEditor(statusInteface);
        //contlogTitle
        contlogTitle.setBoundEditor(txtlogTitle);
        //bizPanel
        bizPanel.setLayout(new KDLayout());
        bizPanel.putClientProperty("OriginalBounds", new Rectangle(10, 73, 995, 80));        conteleasingCode.setBounds(new Rectangle(711, 11, 270, 19));
        bizPanel.add(conteleasingCode, new KDLayout.Constraints(711, 11, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contcontractNumber.setBounds(new Rectangle(365, 11, 270, 54));
        bizPanel.add(contcontractNumber, new KDLayout.Constraints(365, 11, 270, 54, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabel1.setBounds(new Rectangle(26, -17, 100, 19));
        bizPanel.add(kDLabel1, new KDLayout.Constraints(26, -17, 100, 19, 0));
        chkisPersonalRun.setBounds(new Rectangle(711, 46, 270, 19));
        bizPanel.add(chkisPersonalRun, new KDLayout.Constraints(711, 46, 270, 19, KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contbizSys.setBounds(new Rectangle(14, 11, 270, 19));
        bizPanel.add(contbizSys, new KDLayout.Constraints(14, 11, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //conteleasingCode
        conteleasingCode.setBoundEditor(txteleasingCode);
        //contcontractNumber
        contcontractNumber.setBoundEditor(contractNumbers);
        //contbizSys
        contbizSys.setBoundEditor(prmtbizSys);
        //contbizDate
        contbizDate.setBoundEditor(pkbizDate);
        //contrunPerson
        contrunPerson.setBoundEditor(txtrunPerson);
        //interfaceContainer
        interfaceContainer.getContentPane().setLayout(new KDLayout());
        interfaceContainer.getContentPane().putClientProperty("OriginalBounds", new Rectangle(15, 171, 983, 424));        contdataParam.setBounds(new Rectangle(3, 5, 479, 383));
        interfaceContainer.getContentPane().add(contdataParam, new KDLayout.Constraints(3, 5, 479, 383, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contreturnParam.setBounds(new Rectangle(502, 5, 480, 384));
        interfaceContainer.getContentPane().add(contreturnParam, new KDLayout.Constraints(502, 5, 480, 384, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //contdataParam
        contdataParam.setBoundEditor(kDTextArea1);
        //contreturnParam
        contreturnParam.setBoundEditor(kDTextArea2);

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
        this.toolBar.add(reRun);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("description", String.class, this.txtDescription, "_multiLangItem");
		dataBinder.registerBinding("endDate", java.util.Date.class, this.pkendDate, "value");
		dataBinder.registerBinding("startDate", java.util.Date.class, this.pkstartDate, "value");
		dataBinder.registerBinding("statusInteface", com.kingdee.eas.custom.businessbills.IntefaceStatusEnum.class, this.statusInteface, "selectedItem");
		dataBinder.registerBinding("logTitle", String.class, this.txtlogTitle, "text");
		dataBinder.registerBinding("isPersonalRun", boolean.class, this.chkisPersonalRun, "selected");
		dataBinder.registerBinding("eleasingCode", String.class, this.txteleasingCode, "text");
		dataBinder.registerBinding("bizSys", com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo.class, this.prmtbizSys, "data");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkbizDate, "value");
		dataBinder.registerBinding("runPerson", String.class, this.txtrunPerson, "text");
		dataBinder.registerBinding("dataParam", String.class, this.kDTextArea1, "text");
		dataBinder.registerBinding("returnParam", String.class, this.kDTextArea2, "text");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bizinterface.app.InvoiceIntefaceLogEditUIHandler";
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
        this.txtlogTitle.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo)ov;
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
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("statusInteface", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("logTitle", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("isPersonalRun", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("eleasingCode", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizSys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("runPerson", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("dataParam", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("returnParam", ValidateHelper.ON_SAVE);    		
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
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("endDate"));
        sic.add(new SelectorItemInfo("startDate"));
        sic.add(new SelectorItemInfo("statusInteface"));
        sic.add(new SelectorItemInfo("logTitle"));
        sic.add(new SelectorItemInfo("isPersonalRun"));
        sic.add(new SelectorItemInfo("eleasingCode"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bizSys.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bizSys.id"));
        	sic.add(new SelectorItemInfo("bizSys.number"));
        	sic.add(new SelectorItemInfo("bizSys.name"));
		}
        sic.add(new SelectorItemInfo("bizDate"));
        sic.add(new SelectorItemInfo("runPerson"));
        sic.add(new SelectorItemInfo("dataParam"));
        sic.add(new SelectorItemInfo("returnParam"));
        return sic;
    }        
    	

    /**
     * output actionReRunInvoiceLog_actionPerformed method
     */
    public void actionReRunInvoiceLog_actionPerformed(ActionEvent e) throws Exception
    {
    }
	public RequestContext prepareActionReRunInvoiceLog(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionReRunInvoiceLog() {
    	return false;
    }

    /**
     * output ActionReRunInvoiceLog class
     */     
    protected class ActionReRunInvoiceLog extends ItemAction {     
    
        public ActionReRunInvoiceLog()
        {
            this(null);
        }

        public ActionReRunInvoiceLog(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionReRunInvoiceLog.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionReRunInvoiceLog.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionReRunInvoiceLog.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractInvoiceIntefaceLogEditUI.this, "ActionReRunInvoiceLog", "actionReRunInvoiceLog_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bizinterface.client", "InvoiceIntefaceLogEditUI");
    }

    /**
     * output getEditUIName method
     */
    protected String getEditUIName()
    {
        return com.kingdee.eas.custom.bizinterface.client.InvoiceIntefaceLogEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo objectValue = new com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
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
		vo.put("statusInteface","2");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}