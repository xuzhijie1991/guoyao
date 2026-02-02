/**
 * output package name
 */
package com.kingdee.eas.custom.dataacquist.bill.client;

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
public abstract class AbstractBudgetAndExecuteEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractBudgetAndExecuteEditUI.class);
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
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kdtExcuteEntrys;
	protected com.kingdee.eas.framework.client.multiDetail.DetailPanel kdtExcuteEntrys_detailPanel = null;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprojectNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprojectName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contprojectType;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkBizDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtDescription;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprojectNum;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtprojectName;
    protected com.kingdee.bos.ctrl.swing.KDComboBox projectType;
    protected com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractBudgetAndExecuteEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractBudgetAndExecuteEditUI.class.getName());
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
        this.contCreator = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCreateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateUser = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contDescription = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdtEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kdtExcuteEntrys = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprojectNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprojectName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contprojectType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pkBizDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtDescription = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtprojectNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtprojectName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.projectType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contNumber.setName("contNumber");
        this.contBizDate.setName("contBizDate");
        this.contDescription.setName("contDescription");
        this.contAuditor.setName("contAuditor");
        this.kdtEntrys.setName("kdtEntrys");
        this.kdtExcuteEntrys.setName("kdtExcuteEntrys");
        this.contcompany.setName("contcompany");
        this.contprojectNum.setName("contprojectNum");
        this.contprojectName.setName("contprojectName");
        this.contprojectType.setName("contprojectType");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.txtNumber.setName("txtNumber");
        this.pkBizDate.setName("pkBizDate");
        this.txtDescription.setName("txtDescription");
        this.prmtAuditor.setName("prmtAuditor");
        this.prmtcompany.setName("prmtcompany");
        this.txtprojectNum.setName("txtprojectNum");
        this.txtprojectName.setName("txtprojectName");
        this.projectType.setName("projectType");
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
        // contCreator		
        this.contCreator.setBoundLabelText(resHelper.getString("contCreator.boundLabelText"));		
        this.contCreator.setBoundLabelLength(100);		
        this.contCreator.setBoundLabelUnderline(true);		
        this.contCreator.setEnabled(false);
        // contCreateTime		
        this.contCreateTime.setBoundLabelText(resHelper.getString("contCreateTime.boundLabelText"));		
        this.contCreateTime.setBoundLabelLength(100);		
        this.contCreateTime.setBoundLabelUnderline(true);		
        this.contCreateTime.setEnabled(false);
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
        // contBizDate		
        this.contBizDate.setBoundLabelText(resHelper.getString("contBizDate.boundLabelText"));		
        this.contBizDate.setBoundLabelLength(100);		
        this.contBizDate.setBoundLabelUnderline(true);		
        this.contBizDate.setBoundLabelAlignment(7);		
        this.contBizDate.setVisible(true);
        // contDescription		
        this.contDescription.setBoundLabelText(resHelper.getString("contDescription.boundLabelText"));		
        this.contDescription.setBoundLabelLength(100);		
        this.contDescription.setBoundLabelUnderline(true);
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);
        // kdtEntrys
		String kdtEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol2\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"budgetYear\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"beginYearBudget\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol2\" /><t:Column t:key=\"budgetYearAdjust\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"beginYearBudgetAdjust\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"adjustDiffAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"date\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{budgetYear}</t:Cell><t:Cell>$Resource{beginYearBudget}</t:Cell><t:Cell>$Resource{budgetYearAdjust}</t:Cell><t:Cell>$Resource{beginYearBudgetAdjust}</t:Cell><t:Cell>$Resource{adjustDiffAmt}</t:Cell><t:Cell>$Resource{date}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtEntrys.setFormatXml(resHelper.translateString("kdtEntrys",kdtEntrysStrXML));

                this.kdtEntrys.putBindContents("editData",new String[] {"id","budgetYear","beginYearBudget","budgetYearAdjust","beginYearBudgetAdjust","adjustDiffAmt","date"});


        this.kdtEntrys.checkParsed();
        KDTextField kdtEntrys_budgetYear_TextField = new KDTextField();
        kdtEntrys_budgetYear_TextField.setName("kdtEntrys_budgetYear_TextField");
        kdtEntrys_budgetYear_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_budgetYear_CellEditor = new KDTDefaultCellEditor(kdtEntrys_budgetYear_TextField);
        this.kdtEntrys.getColumn("budgetYear").setEditor(kdtEntrys_budgetYear_CellEditor);
        KDFormattedTextField kdtEntrys_beginYearBudget_TextField = new KDFormattedTextField();
        kdtEntrys_beginYearBudget_TextField.setName("kdtEntrys_beginYearBudget_TextField");
        kdtEntrys_beginYearBudget_TextField.setVisible(true);
        kdtEntrys_beginYearBudget_TextField.setEditable(true);
        kdtEntrys_beginYearBudget_TextField.setHorizontalAlignment(2);
        kdtEntrys_beginYearBudget_TextField.setDataType(1);
        	kdtEntrys_beginYearBudget_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_beginYearBudget_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_beginYearBudget_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_beginYearBudget_CellEditor = new KDTDefaultCellEditor(kdtEntrys_beginYearBudget_TextField);
        this.kdtEntrys.getColumn("beginYearBudget").setEditor(kdtEntrys_beginYearBudget_CellEditor);
        KDTextField kdtEntrys_budgetYearAdjust_TextField = new KDTextField();
        kdtEntrys_budgetYearAdjust_TextField.setName("kdtEntrys_budgetYearAdjust_TextField");
        kdtEntrys_budgetYearAdjust_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtEntrys_budgetYearAdjust_CellEditor = new KDTDefaultCellEditor(kdtEntrys_budgetYearAdjust_TextField);
        this.kdtEntrys.getColumn("budgetYearAdjust").setEditor(kdtEntrys_budgetYearAdjust_CellEditor);
        KDFormattedTextField kdtEntrys_beginYearBudgetAdjust_TextField = new KDFormattedTextField();
        kdtEntrys_beginYearBudgetAdjust_TextField.setName("kdtEntrys_beginYearBudgetAdjust_TextField");
        kdtEntrys_beginYearBudgetAdjust_TextField.setVisible(true);
        kdtEntrys_beginYearBudgetAdjust_TextField.setEditable(true);
        kdtEntrys_beginYearBudgetAdjust_TextField.setHorizontalAlignment(2);
        kdtEntrys_beginYearBudgetAdjust_TextField.setDataType(1);
        	kdtEntrys_beginYearBudgetAdjust_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_beginYearBudgetAdjust_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_beginYearBudgetAdjust_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_beginYearBudgetAdjust_CellEditor = new KDTDefaultCellEditor(kdtEntrys_beginYearBudgetAdjust_TextField);
        this.kdtEntrys.getColumn("beginYearBudgetAdjust").setEditor(kdtEntrys_beginYearBudgetAdjust_CellEditor);
        KDFormattedTextField kdtEntrys_adjustDiffAmt_TextField = new KDFormattedTextField();
        kdtEntrys_adjustDiffAmt_TextField.setName("kdtEntrys_adjustDiffAmt_TextField");
        kdtEntrys_adjustDiffAmt_TextField.setVisible(true);
        kdtEntrys_adjustDiffAmt_TextField.setEditable(true);
        kdtEntrys_adjustDiffAmt_TextField.setHorizontalAlignment(2);
        kdtEntrys_adjustDiffAmt_TextField.setDataType(1);
        	kdtEntrys_adjustDiffAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtEntrys_adjustDiffAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtEntrys_adjustDiffAmt_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtEntrys_adjustDiffAmt_CellEditor = new KDTDefaultCellEditor(kdtEntrys_adjustDiffAmt_TextField);
        this.kdtEntrys.getColumn("adjustDiffAmt").setEditor(kdtEntrys_adjustDiffAmt_CellEditor);
        KDDatePicker kdtEntrys_date_DatePicker = new KDDatePicker();
        kdtEntrys_date_DatePicker.setName("kdtEntrys_date_DatePicker");
        kdtEntrys_date_DatePicker.setVisible(true);
        kdtEntrys_date_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtEntrys_date_CellEditor = new KDTDefaultCellEditor(kdtEntrys_date_DatePicker);
        this.kdtEntrys.getColumn("date").setEditor(kdtEntrys_date_CellEditor);
        // kdtExcuteEntrys
		String kdtExcuteEntrysStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:NumberFormat>&amp;int</c:NumberFormat></c:Style><c:Style id=\"sCol3\"><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol5\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol6\"><c:NumberFormat>&amp;double</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"seq\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol0\" /><t:Column t:key=\"period\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"finalAccount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"finalAccountDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol3\" /><t:Column t:key=\"finalAccountAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol4\" /><t:Column t:key=\"ctAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol5\" /><t:Column t:key=\"payAmt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"periodInfo\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{seq}</t:Cell><t:Cell>$Resource{period}</t:Cell><t:Cell>$Resource{finalAccount}</t:Cell><t:Cell>$Resource{finalAccountDate}</t:Cell><t:Cell>$Resource{finalAccountAmt}</t:Cell><t:Cell>$Resource{ctAmt}</t:Cell><t:Cell>$Resource{payAmt}</t:Cell><t:Cell>$Resource{periodInfo}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kdtExcuteEntrys.setFormatXml(resHelper.translateString("kdtExcuteEntrys",kdtExcuteEntrysStrXML));

                this.kdtExcuteEntrys.putBindContents("editData",new String[] {"seq","period","finalAccount","finalAccountDate","finalAccountAmt","ctAmt","payAmt","periodInfo"});


        this.kdtExcuteEntrys.checkParsed();
        KDFormattedTextField kdtExcuteEntrys_seq_TextField = new KDFormattedTextField();
        kdtExcuteEntrys_seq_TextField.setName("kdtExcuteEntrys_seq_TextField");
        kdtExcuteEntrys_seq_TextField.setVisible(true);
        kdtExcuteEntrys_seq_TextField.setEditable(true);
        kdtExcuteEntrys_seq_TextField.setHorizontalAlignment(2);
        kdtExcuteEntrys_seq_TextField.setDataType(0);
        KDTDefaultCellEditor kdtExcuteEntrys_seq_CellEditor = new KDTDefaultCellEditor(kdtExcuteEntrys_seq_TextField);
        this.kdtExcuteEntrys.getColumn("seq").setEditor(kdtExcuteEntrys_seq_CellEditor);
        KDTextField kdtExcuteEntrys_period_TextField = new KDTextField();
        kdtExcuteEntrys_period_TextField.setName("kdtExcuteEntrys_period_TextField");
        kdtExcuteEntrys_period_TextField.setMaxLength(100);
        KDTDefaultCellEditor kdtExcuteEntrys_period_CellEditor = new KDTDefaultCellEditor(kdtExcuteEntrys_period_TextField);
        this.kdtExcuteEntrys.getColumn("period").setEditor(kdtExcuteEntrys_period_CellEditor);
        KDCheckBox kdtExcuteEntrys_finalAccount_CheckBox = new KDCheckBox();
        kdtExcuteEntrys_finalAccount_CheckBox.setName("kdtExcuteEntrys_finalAccount_CheckBox");
        KDTDefaultCellEditor kdtExcuteEntrys_finalAccount_CellEditor = new KDTDefaultCellEditor(kdtExcuteEntrys_finalAccount_CheckBox);
        this.kdtExcuteEntrys.getColumn("finalAccount").setEditor(kdtExcuteEntrys_finalAccount_CellEditor);
        KDDatePicker kdtExcuteEntrys_finalAccountDate_DatePicker = new KDDatePicker();
        kdtExcuteEntrys_finalAccountDate_DatePicker.setName("kdtExcuteEntrys_finalAccountDate_DatePicker");
        kdtExcuteEntrys_finalAccountDate_DatePicker.setVisible(true);
        kdtExcuteEntrys_finalAccountDate_DatePicker.setEditable(true);
        KDTDefaultCellEditor kdtExcuteEntrys_finalAccountDate_CellEditor = new KDTDefaultCellEditor(kdtExcuteEntrys_finalAccountDate_DatePicker);
        this.kdtExcuteEntrys.getColumn("finalAccountDate").setEditor(kdtExcuteEntrys_finalAccountDate_CellEditor);
        KDFormattedTextField kdtExcuteEntrys_finalAccountAmt_TextField = new KDFormattedTextField();
        kdtExcuteEntrys_finalAccountAmt_TextField.setName("kdtExcuteEntrys_finalAccountAmt_TextField");
        kdtExcuteEntrys_finalAccountAmt_TextField.setVisible(true);
        kdtExcuteEntrys_finalAccountAmt_TextField.setEditable(true);
        kdtExcuteEntrys_finalAccountAmt_TextField.setHorizontalAlignment(2);
        kdtExcuteEntrys_finalAccountAmt_TextField.setDataType(1);
        	kdtExcuteEntrys_finalAccountAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtExcuteEntrys_finalAccountAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtExcuteEntrys_finalAccountAmt_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtExcuteEntrys_finalAccountAmt_CellEditor = new KDTDefaultCellEditor(kdtExcuteEntrys_finalAccountAmt_TextField);
        this.kdtExcuteEntrys.getColumn("finalAccountAmt").setEditor(kdtExcuteEntrys_finalAccountAmt_CellEditor);
        KDFormattedTextField kdtExcuteEntrys_ctAmt_TextField = new KDFormattedTextField();
        kdtExcuteEntrys_ctAmt_TextField.setName("kdtExcuteEntrys_ctAmt_TextField");
        kdtExcuteEntrys_ctAmt_TextField.setVisible(true);
        kdtExcuteEntrys_ctAmt_TextField.setEditable(true);
        kdtExcuteEntrys_ctAmt_TextField.setHorizontalAlignment(2);
        kdtExcuteEntrys_ctAmt_TextField.setDataType(1);
        	kdtExcuteEntrys_ctAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtExcuteEntrys_ctAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtExcuteEntrys_ctAmt_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtExcuteEntrys_ctAmt_CellEditor = new KDTDefaultCellEditor(kdtExcuteEntrys_ctAmt_TextField);
        this.kdtExcuteEntrys.getColumn("ctAmt").setEditor(kdtExcuteEntrys_ctAmt_CellEditor);
        KDFormattedTextField kdtExcuteEntrys_payAmt_TextField = new KDFormattedTextField();
        kdtExcuteEntrys_payAmt_TextField.setName("kdtExcuteEntrys_payAmt_TextField");
        kdtExcuteEntrys_payAmt_TextField.setVisible(true);
        kdtExcuteEntrys_payAmt_TextField.setEditable(true);
        kdtExcuteEntrys_payAmt_TextField.setHorizontalAlignment(2);
        kdtExcuteEntrys_payAmt_TextField.setDataType(1);
        	kdtExcuteEntrys_payAmt_TextField.setMinimumValue(new java.math.BigDecimal("-1.0E18"));
        	kdtExcuteEntrys_payAmt_TextField.setMaximumValue(new java.math.BigDecimal("1.0E18"));
        kdtExcuteEntrys_payAmt_TextField.setPrecision(10);
        KDTDefaultCellEditor kdtExcuteEntrys_payAmt_CellEditor = new KDTDefaultCellEditor(kdtExcuteEntrys_payAmt_TextField);
        this.kdtExcuteEntrys.getColumn("payAmt").setEditor(kdtExcuteEntrys_payAmt_CellEditor);
        final KDBizPromptBox kdtExcuteEntrys_periodInfo_PromptBox = new KDBizPromptBox();
        kdtExcuteEntrys_periodInfo_PromptBox.setQueryInfo("com.kingdee.eas.basedata.assistant.app.F7PeriodQuery");
        kdtExcuteEntrys_periodInfo_PromptBox.setVisible(true);
        kdtExcuteEntrys_periodInfo_PromptBox.setEditable(true);
        kdtExcuteEntrys_periodInfo_PromptBox.setDisplayFormat("$number$");
        kdtExcuteEntrys_periodInfo_PromptBox.setEditFormat("$number$");
        kdtExcuteEntrys_periodInfo_PromptBox.setCommitFormat("$number$");
        KDTDefaultCellEditor kdtExcuteEntrys_periodInfo_CellEditor = new KDTDefaultCellEditor(kdtExcuteEntrys_periodInfo_PromptBox);
        this.kdtExcuteEntrys.getColumn("periodInfo").setEditor(kdtExcuteEntrys_periodInfo_CellEditor);
        ObjectValueRender kdtExcuteEntrys_periodInfo_OVR = new ObjectValueRender();
        kdtExcuteEntrys_periodInfo_OVR.setFormat(new BizDataFormat("$number$"));
        this.kdtExcuteEntrys.getColumn("periodInfo").setRenderer(kdtExcuteEntrys_periodInfo_OVR);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contprojectNum		
        this.contprojectNum.setBoundLabelText(resHelper.getString("contprojectNum.boundLabelText"));		
        this.contprojectNum.setBoundLabelLength(100);		
        this.contprojectNum.setBoundLabelUnderline(true);		
        this.contprojectNum.setVisible(true);
        // contprojectName		
        this.contprojectName.setBoundLabelText(resHelper.getString("contprojectName.boundLabelText"));		
        this.contprojectName.setBoundLabelLength(100);		
        this.contprojectName.setBoundLabelUnderline(true);		
        this.contprojectName.setVisible(true);
        // contprojectType		
        this.contprojectType.setBoundLabelText(resHelper.getString("contprojectType.boundLabelText"));		
        this.contprojectType.setBoundLabelLength(100);		
        this.contprojectType.setBoundLabelUnderline(true);		
        this.contprojectType.setVisible(true);
        // prmtCreator		
        this.prmtCreator.setEnabled(false);
        // kDDateCreateTime		
        this.kDDateCreateTime.setTimeEnabled(true);		
        this.kDDateCreateTime.setEnabled(false);
        // prmtLastUpdateUser		
        this.prmtLastUpdateUser.setEnabled(false);
        // kDDateLastUpdateTime		
        this.kDDateLastUpdateTime.setTimeEnabled(true);		
        this.kDDateLastUpdateTime.setEnabled(false);
        // txtNumber		
        this.txtNumber.setMaxLength(80);
        // pkBizDate		
        this.pkBizDate.setVisible(true);		
        this.pkBizDate.setEnabled(true);
        // txtDescription		
        this.txtDescription.setMaxLength(80);
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setVisible(true);		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$name$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);
        // txtprojectNum		
        this.txtprojectNum.setVisible(true);		
        this.txtprojectNum.setHorizontalAlignment(2);		
        this.txtprojectNum.setMaxLength(100);		
        this.txtprojectNum.setRequired(false);
        // txtprojectName		
        this.txtprojectName.setVisible(true);		
        this.txtprojectName.setHorizontalAlignment(2);		
        this.txtprojectName.setMaxLength(255);		
        this.txtprojectName.setRequired(false);
        // projectType		
        this.projectType.setVisible(true);		
        this.projectType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.dataacquist.bill.app.ProjectTypeEnum").toArray());		
        this.projectType.setRequired(false);
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {prmtcompany,txtprojectNum,txtprojectName,kdtExcuteEntrys,kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtDescription,pkBizDate,txtNumber,kdtEntrys,projectType}));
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
        this.setBounds(new Rectangle(0, 0, 1013, 1044));
        this.setLayout(null);
        contCreator.setBounds(new Rectangle(382, 969, 270, 19));
        this.add(contCreator, null);
        contCreateTime.setBounds(new Rectangle(726, 968, 270, 19));
        this.add(contCreateTime, null);
        contLastUpdateUser.setBounds(new Rectangle(382, 1000, 270, 19));
        this.add(contLastUpdateUser, null);
        contLastUpdateTime.setBounds(new Rectangle(726, 999, 270, 19));
        this.add(contLastUpdateTime, null);
        contNumber.setBounds(new Rectangle(16, 12, 270, 19));
        this.add(contNumber, null);
        contBizDate.setBounds(new Rectangle(658, 41, 270, 19));
        this.add(contBizDate, null);
        contDescription.setBounds(new Rectangle(14, 68, 270, 19));
        this.add(contDescription, null);
        contAuditor.setBounds(new Rectangle(11, 972, 270, 19));
        this.add(contAuditor, null);
        kdtEntrys.setBounds(new Rectangle(12, 99, 991, 413));
        kdtEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtEntrys,new com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryInfo(),null,false);
        this.add(kdtEntrys_detailPanel, null);
        kdtExcuteEntrys.setBounds(new Rectangle(11, 538, 989, 388));
        kdtExcuteEntrys_detailPanel = (com.kingdee.eas.framework.client.multiDetail.DetailPanel)com.kingdee.eas.framework.client.multiDetail.HMDUtils.buildDetail(this,dataBinder,kdtExcuteEntrys,new com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteExcuteEntryInfo(),null,false);
        this.add(kdtExcuteEntrys_detailPanel, null);
        contcompany.setBounds(new Rectangle(326, 11, 270, 19));
        this.add(contcompany, null);
        contprojectNum.setBounds(new Rectangle(15, 40, 270, 19));
        this.add(contprojectNum, null);
        contprojectName.setBounds(new Rectangle(328, 39, 270, 19));
        this.add(contprojectName, null);
        contprojectType.setBounds(new Rectangle(654, 12, 270, 19));
        this.add(contprojectType, null);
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
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contprojectNum
        contprojectNum.setBoundEditor(txtprojectNum);
        //contprojectName
        contprojectName.setBoundEditor(txtprojectName);
        //contprojectType
        contprojectType.setBoundEditor(projectType);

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
		dataBinder.registerBinding("entrys", com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryInfo.class, this.kdtEntrys, "userObject");
		dataBinder.registerBinding("entrys.budgetYear", String.class, this.kdtEntrys, "budgetYear.text");
		dataBinder.registerBinding("entrys.beginYearBudget", java.math.BigDecimal.class, this.kdtEntrys, "beginYearBudget.text");
		dataBinder.registerBinding("entrys.budgetYearAdjust", String.class, this.kdtEntrys, "budgetYearAdjust.text");
		dataBinder.registerBinding("entrys.beginYearBudgetAdjust", java.math.BigDecimal.class, this.kdtEntrys, "beginYearBudgetAdjust.text");
		dataBinder.registerBinding("entrys.adjustDiffAmt", java.math.BigDecimal.class, this.kdtEntrys, "adjustDiffAmt.text");
		dataBinder.registerBinding("entrys.date", java.util.Date.class, this.kdtEntrys, "date.text");
		dataBinder.registerBinding("ExcuteEntrys.seq", int.class, this.kdtExcuteEntrys, "seq.text");
		dataBinder.registerBinding("ExcuteEntrys", com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteExcuteEntryInfo.class, this.kdtExcuteEntrys, "userObject");
		dataBinder.registerBinding("ExcuteEntrys.period", String.class, this.kdtExcuteEntrys, "period.text");
		dataBinder.registerBinding("ExcuteEntrys.finalAccount", boolean.class, this.kdtExcuteEntrys, "finalAccount.text");
		dataBinder.registerBinding("ExcuteEntrys.finalAccountDate", java.util.Date.class, this.kdtExcuteEntrys, "finalAccountDate.text");
		dataBinder.registerBinding("ExcuteEntrys.finalAccountAmt", java.math.BigDecimal.class, this.kdtExcuteEntrys, "finalAccountAmt.text");
		dataBinder.registerBinding("ExcuteEntrys.ctAmt", java.math.BigDecimal.class, this.kdtExcuteEntrys, "ctAmt.text");
		dataBinder.registerBinding("ExcuteEntrys.payAmt", java.math.BigDecimal.class, this.kdtExcuteEntrys, "payAmt.text");
		dataBinder.registerBinding("ExcuteEntrys.periodInfo", java.lang.Object.class, this.kdtExcuteEntrys, "periodInfo.text");
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("bizDate", java.util.Date.class, this.pkBizDate, "value");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "text");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("projectNum", String.class, this.txtprojectNum, "text");
		dataBinder.registerBinding("projectName", String.class, this.txtprojectName, "text");
		dataBinder.registerBinding("projectType", com.kingdee.eas.custom.dataacquist.bill.app.ProjectTypeEnum.class, this.projectType, "selectedItem");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.dataacquist.bill.app.BudgetAndExecuteEditUIHandler";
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
        this.prmtcompany.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo)ov;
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
		getValidateHelper().registerBindProperty("entrys.budgetYear", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.beginYearBudget", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.budgetYearAdjust", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.beginYearBudgetAdjust", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.adjustDiffAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("entrys.date", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ExcuteEntrys.seq", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ExcuteEntrys", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ExcuteEntrys.period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ExcuteEntrys.finalAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ExcuteEntrys.finalAccountDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ExcuteEntrys.finalAccountAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ExcuteEntrys.ctAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ExcuteEntrys.payAmt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("ExcuteEntrys.periodInfo", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bizDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("projectNum", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("projectName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("projectType", ValidateHelper.ON_SAVE);    		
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
    	sic.add(new SelectorItemInfo("entrys.budgetYear"));
    	sic.add(new SelectorItemInfo("entrys.beginYearBudget"));
    	sic.add(new SelectorItemInfo("entrys.budgetYearAdjust"));
    	sic.add(new SelectorItemInfo("entrys.beginYearBudgetAdjust"));
    	sic.add(new SelectorItemInfo("entrys.adjustDiffAmt"));
    	sic.add(new SelectorItemInfo("entrys.date"));
    	sic.add(new SelectorItemInfo("ExcuteEntrys.seq"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("ExcuteEntrys.*"));
		}
		else{
		}
    	sic.add(new SelectorItemInfo("ExcuteEntrys.period"));
    	sic.add(new SelectorItemInfo("ExcuteEntrys.finalAccount"));
    	sic.add(new SelectorItemInfo("ExcuteEntrys.finalAccountDate"));
    	sic.add(new SelectorItemInfo("ExcuteEntrys.finalAccountAmt"));
    	sic.add(new SelectorItemInfo("ExcuteEntrys.ctAmt"));
    	sic.add(new SelectorItemInfo("ExcuteEntrys.payAmt"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("ExcuteEntrys.periodInfo.*"));
		}
		else{
	    	sic.add(new SelectorItemInfo("ExcuteEntrys.periodInfo.id"));
			sic.add(new SelectorItemInfo("ExcuteEntrys.periodInfo.number"));
		}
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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("company.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("company.id"));
        	sic.add(new SelectorItemInfo("company.number"));
        	sic.add(new SelectorItemInfo("company.name"));
		}
        sic.add(new SelectorItemInfo("projectNum"));
        sic.add(new SelectorItemInfo("projectName"));
        sic.add(new SelectorItemInfo("projectType"));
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
        return new MetaDataPK("com.kingdee.eas.custom.dataacquist.bill.client", "BudgetAndExecuteEditUI");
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
        return com.kingdee.eas.custom.dataacquist.bill.client.BudgetAndExecuteEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo objectValue = new com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/dataacquist/bill/BudgetAndExecute";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.dataacquist.bill.app.BudgetAndExecuteQuery");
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
		vo.put("projectType","01");
        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}