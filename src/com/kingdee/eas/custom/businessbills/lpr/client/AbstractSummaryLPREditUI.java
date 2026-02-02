/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.lpr.client;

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
public abstract class AbstractSummaryLPREditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractSummaryLPREditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contDescription;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contflowUnid;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contreceiveTime;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel1;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel2;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtflowUnid;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkreceiveTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contallCorpus;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contallInterest;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contallRent;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contallContractCount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contallBatch;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtallCorpus;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtallInterest;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtallRent;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtallContractCount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtallBatch;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrentCorpus;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrentRent;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrentInterest;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrentContractCount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcurrentBatch;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcurrentCorpus;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcurrentRent;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcurrentInterest;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcurrentContractCount;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtcurrentBatch;
    protected com.kingdee.eas.custom.businessbills.lpr.SummaryLPRInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractSummaryLPREditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractSummaryLPREditUI.class.getName());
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
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contflowUnid = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contreceiveTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDPanel1 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kDPanel2 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtflowUnid = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkreceiveTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.contallCorpus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contallInterest = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contallRent = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contallContractCount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contallBatch = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtallCorpus = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtallInterest = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtallRent = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtallContractCount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtallBatch = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.contcurrentCorpus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcurrentRent = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcurrentInterest = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcurrentContractCount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcurrentBatch = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtcurrentCorpus = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtcurrentRent = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtcurrentInterest = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtcurrentContractCount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtcurrentBatch = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.contDescription.setName("contDescription");
        this.contflowUnid.setName("contflowUnid");
        this.contreceiveTime.setName("contreceiveTime");
        this.kDPanel1.setName("kDPanel1");
        this.kDPanel2.setName("kDPanel2");
        this.txtDescription.setName("txtDescription");
        this.txtflowUnid.setName("txtflowUnid");
        this.pkreceiveTime.setName("pkreceiveTime");
        this.contallCorpus.setName("contallCorpus");
        this.contallInterest.setName("contallInterest");
        this.contallRent.setName("contallRent");
        this.contallContractCount.setName("contallContractCount");
        this.contallBatch.setName("contallBatch");
        this.txtallCorpus.setName("txtallCorpus");
        this.txtallInterest.setName("txtallInterest");
        this.txtallRent.setName("txtallRent");
        this.txtallContractCount.setName("txtallContractCount");
        this.txtallBatch.setName("txtallBatch");
        this.contcurrentCorpus.setName("contcurrentCorpus");
        this.contcurrentRent.setName("contcurrentRent");
        this.contcurrentInterest.setName("contcurrentInterest");
        this.contcurrentContractCount.setName("contcurrentContractCount");
        this.contcurrentBatch.setName("contcurrentBatch");
        this.txtcurrentCorpus.setName("txtcurrentCorpus");
        this.txtcurrentRent.setName("txtcurrentRent");
        this.txtcurrentInterest.setName("txtcurrentInterest");
        this.txtcurrentContractCount.setName("txtcurrentContractCount");
        this.txtcurrentBatch.setName("txtcurrentBatch");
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
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);
        // contflowUnid		
        this.contflowUnid.setBoundLabelText(resHelper.getString("contflowUnid.boundLabelText"));		
        this.contflowUnid.setBoundLabelLength(100);		
        this.contflowUnid.setBoundLabelUnderline(true);		
        this.contflowUnid.setVisible(true);
        // contreceiveTime		
        this.contreceiveTime.setBoundLabelText(resHelper.getString("contreceiveTime.boundLabelText"));		
        this.contreceiveTime.setBoundLabelLength(100);		
        this.contreceiveTime.setBoundLabelUnderline(true);		
        this.contreceiveTime.setVisible(true);
        // kDPanel1		
        this.kDPanel1.setBorder(BorderFactory.createLineBorder(Color.black));
        // kDPanel2		
        this.kDPanel2.setBorder(BorderFactory.createLineBorder(Color.black));
        // txtDescription		
        this.txtDescription.setMaxLength(80);
        // txtflowUnid		
        this.txtflowUnid.setVisible(true);		
        this.txtflowUnid.setHorizontalAlignment(2);		
        this.txtflowUnid.setMaxLength(255);		
        this.txtflowUnid.setRequired(false);
        // pkreceiveTime		
        this.pkreceiveTime.setVisible(true);		
        this.pkreceiveTime.setRequired(false);
        // contallCorpus		
        this.contallCorpus.setBoundLabelText(resHelper.getString("contallCorpus.boundLabelText"));		
        this.contallCorpus.setBoundLabelLength(100);		
        this.contallCorpus.setBoundLabelUnderline(true);		
        this.contallCorpus.setVisible(true);
        // contallInterest		
        this.contallInterest.setBoundLabelText(resHelper.getString("contallInterest.boundLabelText"));		
        this.contallInterest.setBoundLabelLength(100);		
        this.contallInterest.setBoundLabelUnderline(true);		
        this.contallInterest.setVisible(true);
        // contallRent		
        this.contallRent.setBoundLabelText(resHelper.getString("contallRent.boundLabelText"));		
        this.contallRent.setBoundLabelLength(100);		
        this.contallRent.setBoundLabelUnderline(true);		
        this.contallRent.setVisible(true);
        // contallContractCount		
        this.contallContractCount.setBoundLabelText(resHelper.getString("contallContractCount.boundLabelText"));		
        this.contallContractCount.setBoundLabelLength(100);		
        this.contallContractCount.setBoundLabelUnderline(true);		
        this.contallContractCount.setVisible(true);
        // contallBatch		
        this.contallBatch.setBoundLabelText(resHelper.getString("contallBatch.boundLabelText"));		
        this.contallBatch.setBoundLabelLength(100);		
        this.contallBatch.setBoundLabelUnderline(true);		
        this.contallBatch.setVisible(true);
        // txtallCorpus		
        this.txtallCorpus.setVisible(true);		
        this.txtallCorpus.setHorizontalAlignment(2);		
        this.txtallCorpus.setDataType(1);		
        this.txtallCorpus.setSupportedEmpty(true);		
        this.txtallCorpus.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtallCorpus.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtallCorpus.setPrecision(2);		
        this.txtallCorpus.setRequired(false);
        // txtallInterest		
        this.txtallInterest.setVisible(true);		
        this.txtallInterest.setHorizontalAlignment(2);		
        this.txtallInterest.setDataType(1);		
        this.txtallInterest.setSupportedEmpty(true);		
        this.txtallInterest.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtallInterest.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtallInterest.setPrecision(2);		
        this.txtallInterest.setRequired(false);
        // txtallRent		
        this.txtallRent.setVisible(true);		
        this.txtallRent.setHorizontalAlignment(2);		
        this.txtallRent.setDataType(1);		
        this.txtallRent.setSupportedEmpty(true);		
        this.txtallRent.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtallRent.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtallRent.setPrecision(2);		
        this.txtallRent.setRequired(false);
        // txtallContractCount		
        this.txtallContractCount.setVisible(true);		
        this.txtallContractCount.setHorizontalAlignment(2);		
        this.txtallContractCount.setDataType(0);		
        this.txtallContractCount.setSupportedEmpty(true);		
        this.txtallContractCount.setRequired(false);
        // txtallBatch		
        this.txtallBatch.setVisible(true);		
        this.txtallBatch.setHorizontalAlignment(2);		
        this.txtallBatch.setDataType(0);		
        this.txtallBatch.setSupportedEmpty(true);		
        this.txtallBatch.setRequired(false);
        // contcurrentCorpus		
        this.contcurrentCorpus.setBoundLabelText(resHelper.getString("contcurrentCorpus.boundLabelText"));		
        this.contcurrentCorpus.setBoundLabelLength(100);		
        this.contcurrentCorpus.setBoundLabelUnderline(true);		
        this.contcurrentCorpus.setVisible(true);
        // contcurrentRent		
        this.contcurrentRent.setBoundLabelText(resHelper.getString("contcurrentRent.boundLabelText"));		
        this.contcurrentRent.setBoundLabelLength(100);		
        this.contcurrentRent.setBoundLabelUnderline(true);		
        this.contcurrentRent.setVisible(true);
        // contcurrentInterest		
        this.contcurrentInterest.setBoundLabelText(resHelper.getString("contcurrentInterest.boundLabelText"));		
        this.contcurrentInterest.setBoundLabelLength(100);		
        this.contcurrentInterest.setBoundLabelUnderline(true);		
        this.contcurrentInterest.setVisible(true);
        // contcurrentContractCount		
        this.contcurrentContractCount.setBoundLabelText(resHelper.getString("contcurrentContractCount.boundLabelText"));		
        this.contcurrentContractCount.setBoundLabelLength(100);		
        this.contcurrentContractCount.setBoundLabelUnderline(true);		
        this.contcurrentContractCount.setVisible(true);
        // contcurrentBatch		
        this.contcurrentBatch.setBoundLabelText(resHelper.getString("contcurrentBatch.boundLabelText"));		
        this.contcurrentBatch.setBoundLabelLength(100);		
        this.contcurrentBatch.setBoundLabelUnderline(true);		
        this.contcurrentBatch.setVisible(true);
        // txtcurrentCorpus		
        this.txtcurrentCorpus.setVisible(true);		
        this.txtcurrentCorpus.setHorizontalAlignment(2);		
        this.txtcurrentCorpus.setDataType(1);		
        this.txtcurrentCorpus.setSupportedEmpty(true);		
        this.txtcurrentCorpus.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtcurrentCorpus.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtcurrentCorpus.setPrecision(10);		
        this.txtcurrentCorpus.setRequired(false);
        // txtcurrentRent		
        this.txtcurrentRent.setVisible(true);		
        this.txtcurrentRent.setHorizontalAlignment(2);		
        this.txtcurrentRent.setDataType(1);		
        this.txtcurrentRent.setSupportedEmpty(true);		
        this.txtcurrentRent.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtcurrentRent.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtcurrentRent.setPrecision(2);		
        this.txtcurrentRent.setRequired(false);
        // txtcurrentInterest		
        this.txtcurrentInterest.setVisible(true);		
        this.txtcurrentInterest.setHorizontalAlignment(2);		
        this.txtcurrentInterest.setDataType(1);		
        this.txtcurrentInterest.setSupportedEmpty(true);		
        this.txtcurrentInterest.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtcurrentInterest.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtcurrentInterest.setPrecision(2);		
        this.txtcurrentInterest.setRequired(false);
        // txtcurrentContractCount		
        this.txtcurrentContractCount.setVisible(true);		
        this.txtcurrentContractCount.setHorizontalAlignment(2);		
        this.txtcurrentContractCount.setDataType(0);		
        this.txtcurrentContractCount.setSupportedEmpty(true);		
        this.txtcurrentContractCount.setRequired(false);
        // txtcurrentBatch		
        this.txtcurrentBatch.setVisible(true);		
        this.txtcurrentBatch.setHorizontalAlignment(2);		
        this.txtcurrentBatch.setDataType(0);		
        this.txtcurrentBatch.setSupportedEmpty(true);		
        this.txtcurrentBatch.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtflowUnid,txtallBatch,txtcurrentBatch,txtallContractCount,txtallCorpus,txtallInterest,txtallRent,txtcurrentContractCount,txtcurrentInterest,txtcurrentRent,pkreceiveTime}));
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
        this.setBounds(new Rectangle(0, 0, 662, 266));
        this.setLayout(null);
        contDescription.setBounds(new Rectangle(17, 35, 620, 19));
        this.add(contDescription, null);
        contflowUnid.setBounds(new Rectangle(17, 10, 270, 19));
        this.add(contflowUnid, null);
        contreceiveTime.setBounds(new Rectangle(347, 10, 270, 19));
        this.add(contreceiveTime, null);
        kDPanel1.setBounds(new Rectangle(8, 62, 300, 183));
        this.add(kDPanel1, null);
        kDPanel2.setBounds(new Rectangle(332, 62, 307, 184));
        this.add(kDPanel2, null);
        //contDescription
        contDescription.setBoundEditor(txtDescription);
        //contflowUnid
        contflowUnid.setBoundEditor(txtflowUnid);
        //contreceiveTime
        contreceiveTime.setBoundEditor(pkreceiveTime);
        //kDPanel1
        kDPanel1.setLayout(null);        contallCorpus.setBounds(new Rectangle(13, 79, 270, 19));
        kDPanel1.add(contallCorpus, null);
        contallInterest.setBounds(new Rectangle(13, 108, 270, 19));
        kDPanel1.add(contallInterest, null);
        contallRent.setBounds(new Rectangle(13, 139, 270, 19));
        kDPanel1.add(contallRent, null);
        contallContractCount.setBounds(new Rectangle(13, 50, 270, 19));
        kDPanel1.add(contallContractCount, null);
        contallBatch.setBounds(new Rectangle(13, 21, 270, 19));
        kDPanel1.add(contallBatch, null);
        //contallCorpus
        contallCorpus.setBoundEditor(txtallCorpus);
        //contallInterest
        contallInterest.setBoundEditor(txtallInterest);
        //contallRent
        contallRent.setBoundEditor(txtallRent);
        //contallContractCount
        contallContractCount.setBoundEditor(txtallContractCount);
        //contallBatch
        contallBatch.setBoundEditor(txtallBatch);
        //kDPanel2
        kDPanel2.setLayout(null);        contcurrentCorpus.setBounds(new Rectangle(15, 81, 270, 19));
        kDPanel2.add(contcurrentCorpus, null);
        contcurrentRent.setBounds(new Rectangle(15, 141, 270, 19));
        kDPanel2.add(contcurrentRent, null);
        contcurrentInterest.setBounds(new Rectangle(15, 110, 270, 19));
        kDPanel2.add(contcurrentInterest, null);
        contcurrentContractCount.setBounds(new Rectangle(15, 52, 270, 19));
        kDPanel2.add(contcurrentContractCount, null);
        contcurrentBatch.setBounds(new Rectangle(15, 23, 270, 19));
        kDPanel2.add(contcurrentBatch, null);
        //contcurrentCorpus
        contcurrentCorpus.setBoundEditor(txtcurrentCorpus);
        //contcurrentRent
        contcurrentRent.setBoundEditor(txtcurrentRent);
        //contcurrentInterest
        contcurrentInterest.setBoundEditor(txtcurrentInterest);
        //contcurrentContractCount
        contcurrentContractCount.setBoundEditor(txtcurrentContractCount);
        //contcurrentBatch
        contcurrentBatch.setBoundEditor(txtcurrentBatch);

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
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("flowUnid", String.class, this.txtflowUnid, "text");
		dataBinder.registerBinding("receiveTime", java.util.Date.class, this.pkreceiveTime, "value");
		dataBinder.registerBinding("allCorpus", java.math.BigDecimal.class, this.txtallCorpus, "value");
		dataBinder.registerBinding("allInterest", java.math.BigDecimal.class, this.txtallInterest, "value");
		dataBinder.registerBinding("allRent", java.math.BigDecimal.class, this.txtallRent, "value");
		dataBinder.registerBinding("allContractCount", int.class, this.txtallContractCount, "value");
		dataBinder.registerBinding("allBatch", int.class, this.txtallBatch, "value");
		dataBinder.registerBinding("currentCorpus", java.math.BigDecimal.class, this.txtcurrentCorpus, "value");
		dataBinder.registerBinding("currentRent", java.math.BigDecimal.class, this.txtcurrentRent, "value");
		dataBinder.registerBinding("currentInterest", java.math.BigDecimal.class, this.txtcurrentInterest, "value");
		dataBinder.registerBinding("currentContractCount", int.class, this.txtcurrentContractCount, "value");
		dataBinder.registerBinding("currentBatch", int.class, this.txtcurrentBatch, "value");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.lpr.app.SummaryLPREditUIHandler";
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
        this.txtflowUnid.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.businessbills.lpr.SummaryLPRInfo)ov;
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
		getValidateHelper().registerBindProperty("flowUnid", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("receiveTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("allCorpus", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("allInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("allRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("allContractCount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("allBatch", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currentCorpus", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currentRent", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currentInterest", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currentContractCount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("currentBatch", ValidateHelper.ON_SAVE);    		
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
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("flowUnid"));
        sic.add(new SelectorItemInfo("receiveTime"));
        sic.add(new SelectorItemInfo("allCorpus"));
        sic.add(new SelectorItemInfo("allInterest"));
        sic.add(new SelectorItemInfo("allRent"));
        sic.add(new SelectorItemInfo("allContractCount"));
        sic.add(new SelectorItemInfo("allBatch"));
        sic.add(new SelectorItemInfo("currentCorpus"));
        sic.add(new SelectorItemInfo("currentRent"));
        sic.add(new SelectorItemInfo("currentInterest"));
        sic.add(new SelectorItemInfo("currentContractCount"));
        sic.add(new SelectorItemInfo("currentBatch"));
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
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.lpr.client", "SummaryLPREditUI");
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
        return com.kingdee.eas.custom.businessbills.lpr.client.SummaryLPREditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.lpr.SummaryLPRFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.lpr.SummaryLPRInfo objectValue = new com.kingdee.eas.custom.businessbills.lpr.SummaryLPRInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/businessbills/lpr/SummaryLPR";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.lpr.app.SummaryLPRQuery");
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