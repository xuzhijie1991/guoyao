/**
 * output package name
 */
package com.kingdee.eas.custom.budgetmanaement.reporttable.client;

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
public abstract class AbstractIncomeReportTableEditUI extends com.kingdee.eas.framework.client.CoreBillEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractIncomeReportTableEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreator;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCreateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contLastUpdateTime;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAuditor;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contperiod;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contamount;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel1;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contincomeType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcontractNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCreator;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateCreateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtLastUpdateUser;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDDateLastUpdateTime;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtAuditor;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtperiod;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtamount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryLevel3;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryLevel2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contindustryLevel1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenantBizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conttenant;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contversion;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contdep;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtcompany;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryLevel3;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryLevel2;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtindustryLevel1;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttenantBizType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txttenant;
    protected com.kingdee.bos.ctrl.swing.KDFormattedTextField txtversion;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtdep;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contoutTableDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contissueDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contpackageDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contendDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contstartDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkoutTableDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkissueDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkpackageDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkendDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker pkstartDate;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtincomeType;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcontractNumber;
    protected com.kingdee.eas.custom.budgetmanaement.reporttable.IncomeReportTableInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractIncomeReportTableEditUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractIncomeReportTableEditUI.class.getName());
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
        this.contAuditor = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contperiod = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contamount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDPanel1 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kDPanel2 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.contincomeType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcontractNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.prmtCreator = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateCreateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtLastUpdateUser = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDDateLastUpdateTime = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtAuditor = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtperiod = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtamount = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryLevel3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryLevel2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contindustryLevel1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenantBizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conttenant = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contversion = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contdep = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtcompany = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryLevel3 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryLevel2 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtindustryLevel1 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttenantBizType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txttenant = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtversion = new com.kingdee.bos.ctrl.swing.KDFormattedTextField();
        this.txtdep = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contoutTableDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contissueDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contpackageDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contendDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contstartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.pkoutTableDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkissueDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkpackageDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkendDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.pkstartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtincomeType = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtcontractNumber = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.contCreator.setName("contCreator");
        this.contCreateTime.setName("contCreateTime");
        this.contLastUpdateUser.setName("contLastUpdateUser");
        this.contLastUpdateTime.setName("contLastUpdateTime");
        this.contAuditor.setName("contAuditor");
        this.contperiod.setName("contperiod");
        this.contamount.setName("contamount");
        this.kDPanel1.setName("kDPanel1");
        this.kDPanel2.setName("kDPanel2");
        this.contincomeType.setName("contincomeType");
        this.contcontractNumber.setName("contcontractNumber");
        this.prmtCreator.setName("prmtCreator");
        this.kDDateCreateTime.setName("kDDateCreateTime");
        this.prmtLastUpdateUser.setName("prmtLastUpdateUser");
        this.kDDateLastUpdateTime.setName("kDDateLastUpdateTime");
        this.prmtAuditor.setName("prmtAuditor");
        this.txtperiod.setName("txtperiod");
        this.txtamount.setName("txtamount");
        this.contcompany.setName("contcompany");
        this.contindustryLevel3.setName("contindustryLevel3");
        this.contindustryLevel2.setName("contindustryLevel2");
        this.contindustryLevel1.setName("contindustryLevel1");
        this.conttenantBizType.setName("conttenantBizType");
        this.conttenant.setName("conttenant");
        this.contversion.setName("contversion");
        this.contdep.setName("contdep");
        this.txtcompany.setName("txtcompany");
        this.txtindustryLevel3.setName("txtindustryLevel3");
        this.txtindustryLevel2.setName("txtindustryLevel2");
        this.txtindustryLevel1.setName("txtindustryLevel1");
        this.txttenantBizType.setName("txttenantBizType");
        this.txttenant.setName("txttenant");
        this.txtversion.setName("txtversion");
        this.txtdep.setName("txtdep");
        this.contoutTableDate.setName("contoutTableDate");
        this.contissueDate.setName("contissueDate");
        this.contpackageDate.setName("contpackageDate");
        this.contendDate.setName("contendDate");
        this.contstartDate.setName("contstartDate");
        this.pkoutTableDate.setName("pkoutTableDate");
        this.pkissueDate.setName("pkissueDate");
        this.pkpackageDate.setName("pkpackageDate");
        this.pkendDate.setName("pkendDate");
        this.pkstartDate.setName("pkstartDate");
        this.txtincomeType.setName("txtincomeType");
        this.prmtcontractNumber.setName("prmtcontractNumber");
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
        // contAuditor		
        this.contAuditor.setBoundLabelText(resHelper.getString("contAuditor.boundLabelText"));		
        this.contAuditor.setBoundLabelLength(100);		
        this.contAuditor.setBoundLabelUnderline(true);
        // contperiod		
        this.contperiod.setBoundLabelText(resHelper.getString("contperiod.boundLabelText"));		
        this.contperiod.setBoundLabelLength(100);		
        this.contperiod.setBoundLabelUnderline(true);		
        this.contperiod.setVisible(true);
        // contamount		
        this.contamount.setBoundLabelText(resHelper.getString("contamount.boundLabelText"));		
        this.contamount.setBoundLabelLength(100);		
        this.contamount.setBoundLabelUnderline(true);		
        this.contamount.setVisible(true);
        // kDPanel1		
        this.kDPanel1.setBorder(BorderFactory.createLineBorder(Color.black));
        // kDPanel2		
        this.kDPanel2.setBorder(BorderFactory.createLineBorder(Color.black));
        // contincomeType		
        this.contincomeType.setBoundLabelText(resHelper.getString("contincomeType.boundLabelText"));		
        this.contincomeType.setBoundLabelLength(100);		
        this.contincomeType.setBoundLabelUnderline(true);		
        this.contincomeType.setVisible(true);
        // contcontractNumber		
        this.contcontractNumber.setBoundLabelText(resHelper.getString("contcontractNumber.boundLabelText"));		
        this.contcontractNumber.setBoundLabelLength(100);		
        this.contcontractNumber.setBoundLabelUnderline(true);		
        this.contcontractNumber.setVisible(true);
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
        // prmtAuditor		
        this.prmtAuditor.setEnabled(false);
        // txtperiod		
        this.txtperiod.setVisible(true);		
        this.txtperiod.setHorizontalAlignment(2);		
        this.txtperiod.setMaxLength(100);		
        this.txtperiod.setRequired(false);
        // txtamount		
        this.txtamount.setVisible(true);		
        this.txtamount.setHorizontalAlignment(2);		
        this.txtamount.setDataType(1);		
        this.txtamount.setSupportedEmpty(true);		
        this.txtamount.setMinimumValue( new java.math.BigDecimal("-1.0E18"));		
        this.txtamount.setMaximumValue( new java.math.BigDecimal("1.0E18"));		
        this.txtamount.setPrecision(2);		
        this.txtamount.setRequired(false);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contindustryLevel3		
        this.contindustryLevel3.setBoundLabelText(resHelper.getString("contindustryLevel3.boundLabelText"));		
        this.contindustryLevel3.setBoundLabelLength(100);		
        this.contindustryLevel3.setBoundLabelUnderline(true);		
        this.contindustryLevel3.setVisible(true);
        // contindustryLevel2		
        this.contindustryLevel2.setBoundLabelText(resHelper.getString("contindustryLevel2.boundLabelText"));		
        this.contindustryLevel2.setBoundLabelLength(100);		
        this.contindustryLevel2.setBoundLabelUnderline(true);		
        this.contindustryLevel2.setVisible(true);
        // contindustryLevel1		
        this.contindustryLevel1.setBoundLabelText(resHelper.getString("contindustryLevel1.boundLabelText"));		
        this.contindustryLevel1.setBoundLabelLength(100);		
        this.contindustryLevel1.setBoundLabelUnderline(true);		
        this.contindustryLevel1.setVisible(true);
        // conttenantBizType		
        this.conttenantBizType.setBoundLabelText(resHelper.getString("conttenantBizType.boundLabelText"));		
        this.conttenantBizType.setBoundLabelLength(100);		
        this.conttenantBizType.setBoundLabelUnderline(true);		
        this.conttenantBizType.setVisible(true);
        // conttenant		
        this.conttenant.setBoundLabelText(resHelper.getString("conttenant.boundLabelText"));		
        this.conttenant.setBoundLabelLength(100);		
        this.conttenant.setBoundLabelUnderline(true);		
        this.conttenant.setVisible(true);
        // contversion		
        this.contversion.setBoundLabelText(resHelper.getString("contversion.boundLabelText"));		
        this.contversion.setBoundLabelLength(100);		
        this.contversion.setBoundLabelUnderline(true);		
        this.contversion.setVisible(true);
        // contdep		
        this.contdep.setBoundLabelText(resHelper.getString("contdep.boundLabelText"));		
        this.contdep.setBoundLabelLength(100);		
        this.contdep.setBoundLabelUnderline(true);		
        this.contdep.setVisible(true);
        // txtcompany		
        this.txtcompany.setVisible(true);		
        this.txtcompany.setHorizontalAlignment(2);		
        this.txtcompany.setMaxLength(80);		
        this.txtcompany.setRequired(false);
        // txtindustryLevel3		
        this.txtindustryLevel3.setVisible(true);		
        this.txtindustryLevel3.setHorizontalAlignment(2);		
        this.txtindustryLevel3.setMaxLength(80);		
        this.txtindustryLevel3.setRequired(false);
        // txtindustryLevel2		
        this.txtindustryLevel2.setVisible(true);		
        this.txtindustryLevel2.setHorizontalAlignment(2);		
        this.txtindustryLevel2.setMaxLength(80);		
        this.txtindustryLevel2.setRequired(false);
        // txtindustryLevel1		
        this.txtindustryLevel1.setVisible(true);		
        this.txtindustryLevel1.setHorizontalAlignment(2);		
        this.txtindustryLevel1.setMaxLength(80);		
        this.txtindustryLevel1.setRequired(false);
        // txttenantBizType		
        this.txttenantBizType.setVisible(true);		
        this.txttenantBizType.setHorizontalAlignment(2);		
        this.txttenantBizType.setMaxLength(80);		
        this.txttenantBizType.setRequired(false);
        // txttenant		
        this.txttenant.setVisible(true);		
        this.txttenant.setHorizontalAlignment(2);		
        this.txttenant.setMaxLength(80);		
        this.txttenant.setRequired(false);
        // txtversion		
        this.txtversion.setVisible(true);		
        this.txtversion.setHorizontalAlignment(2);		
        this.txtversion.setDataType(1);		
        this.txtversion.setSupportedEmpty(true);		
        this.txtversion.setMinimumValue( new java.math.BigDecimal("-3.4028234663852886E38"));		
        this.txtversion.setMaximumValue( new java.math.BigDecimal("3.4028234663852886E38"));		
        this.txtversion.setPrecision(10);		
        this.txtversion.setRequired(false);
        // txtdep		
        this.txtdep.setVisible(true);		
        this.txtdep.setHorizontalAlignment(2);		
        this.txtdep.setMaxLength(80);		
        this.txtdep.setRequired(false);
        // contoutTableDate		
        this.contoutTableDate.setBoundLabelText(resHelper.getString("contoutTableDate.boundLabelText"));		
        this.contoutTableDate.setBoundLabelLength(100);		
        this.contoutTableDate.setBoundLabelUnderline(true);		
        this.contoutTableDate.setVisible(true);
        // contissueDate		
        this.contissueDate.setBoundLabelText(resHelper.getString("contissueDate.boundLabelText"));		
        this.contissueDate.setBoundLabelLength(100);		
        this.contissueDate.setBoundLabelUnderline(true);		
        this.contissueDate.setVisible(true);
        // contpackageDate		
        this.contpackageDate.setBoundLabelText(resHelper.getString("contpackageDate.boundLabelText"));		
        this.contpackageDate.setBoundLabelLength(100);		
        this.contpackageDate.setBoundLabelUnderline(true);		
        this.contpackageDate.setVisible(true);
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
        // pkoutTableDate		
        this.pkoutTableDate.setVisible(true);		
        this.pkoutTableDate.setRequired(false);
        // pkissueDate		
        this.pkissueDate.setVisible(true);		
        this.pkissueDate.setRequired(false);
        // pkpackageDate		
        this.pkpackageDate.setVisible(true);		
        this.pkpackageDate.setRequired(false);
        // pkendDate		
        this.pkendDate.setVisible(true);		
        this.pkendDate.setRequired(false);
        // pkstartDate		
        this.pkstartDate.setVisible(true);		
        this.pkstartDate.setRequired(false);
        // txtincomeType		
        this.txtincomeType.setVisible(true);		
        this.txtincomeType.setHorizontalAlignment(2);		
        this.txtincomeType.setMaxLength(100);		
        this.txtincomeType.setRequired(false);
        // prmtcontractNumber		
        this.prmtcontractNumber.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");		
        this.prmtcontractNumber.setVisible(true);		
        this.prmtcontractNumber.setEditable(true);		
        this.prmtcontractNumber.setDisplayFormat("$number$");		
        this.prmtcontractNumber.setEditFormat("$number$");		
        this.prmtcontractNumber.setCommitFormat("$number$");		
        this.prmtcontractNumber.setRequired(false);
        prmtcontractNumber.addDataChangeListener(new DataChangeListener() {
		public void dataChanged(DataChangeEvent e) {
			try {
				prmtcontractNumber_Changed();
			}
			catch (Exception exc) {
				handUIException(exc);
			}
		}
	});

        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txtperiod,txtamount,txtincomeType,prmtcontractNumber,txtcompany,kDDateLastUpdateTime,prmtLastUpdateUser,kDDateCreateTime,prmtCreator,prmtAuditor,txtdep,txtversion,txttenant,txttenantBizType,txtindustryLevel1,txtindustryLevel2,txtindustryLevel3,pkstartDate,pkendDate,pkpackageDate,pkissueDate,pkoutTableDate}));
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
        this.setBounds(new Rectangle(0, 0, 686, 383));
        this.setLayout(null);
        contCreator.setBounds(new Rectangle(440, 524, 270, 19));
        this.add(contCreator, null);
        contCreateTime.setBounds(new Rectangle(730, 524, 270, 19));
        this.add(contCreateTime, null);
        contLastUpdateUser.setBounds(new Rectangle(440, 555, 270, 19));
        this.add(contLastUpdateUser, null);
        contLastUpdateTime.setBounds(new Rectangle(730, 555, 270, 19));
        this.add(contLastUpdateTime, null);
        contAuditor.setBounds(new Rectangle(15, 528, 270, 19));
        this.add(contAuditor, null);
        contperiod.setBounds(new Rectangle(41, 345, 270, 19));
        this.add(contperiod, null);
        contamount.setBounds(new Rectangle(352, 345, 270, 19));
        this.add(contamount, null);
        kDPanel1.setBounds(new Rectangle(23, 48, 641, 147));
        this.add(kDPanel1, null);
        kDPanel2.setBounds(new Rectangle(23, 223, 640, 111));
        this.add(kDPanel2, null);
        contincomeType.setBounds(new Rectangle(352, 18, 270, 19));
        this.add(contincomeType, null);
        contcontractNumber.setBounds(new Rectangle(41, 18, 270, 19));
        this.add(contcontractNumber, null);
        //contCreator
        contCreator.setBoundEditor(prmtCreator);
        //contCreateTime
        contCreateTime.setBoundEditor(kDDateCreateTime);
        //contLastUpdateUser
        contLastUpdateUser.setBoundEditor(prmtLastUpdateUser);
        //contLastUpdateTime
        contLastUpdateTime.setBoundEditor(kDDateLastUpdateTime);
        //contAuditor
        contAuditor.setBoundEditor(prmtAuditor);
        //contperiod
        contperiod.setBoundEditor(txtperiod);
        //contamount
        contamount.setBoundEditor(txtamount);
        //kDPanel1
        kDPanel1.setLayout(new KDLayout());
        kDPanel1.putClientProperty("OriginalBounds", new Rectangle(23, 48, 641, 147));        contcompany.setBounds(new Rectangle(16, 14, 270, 19));
        kDPanel1.add(contcompany, new KDLayout.Constraints(16, 14, 270, 19, 0));
        contindustryLevel3.setBounds(new Rectangle(16, 112, 270, 19));
        kDPanel1.add(contindustryLevel3, new KDLayout.Constraints(16, 112, 270, 19, 0));
        contindustryLevel2.setBounds(new Rectangle(326, 112, 270, 19));
        kDPanel1.add(contindustryLevel2, new KDLayout.Constraints(326, 112, 270, 19, 0));
        contindustryLevel1.setBounds(new Rectangle(326, 78, 270, 19));
        kDPanel1.add(contindustryLevel1, new KDLayout.Constraints(326, 78, 270, 19, 0));
        conttenantBizType.setBounds(new Rectangle(326, 14, 270, 19));
        kDPanel1.add(conttenantBizType, new KDLayout.Constraints(326, 14, 270, 19, 0));
        conttenant.setBounds(new Rectangle(16, 46, 270, 19));
        kDPanel1.add(conttenant, new KDLayout.Constraints(16, 46, 270, 19, 0));
        contversion.setBounds(new Rectangle(326, 46, 270, 19));
        kDPanel1.add(contversion, new KDLayout.Constraints(326, 46, 270, 19, 0));
        contdep.setBounds(new Rectangle(16, 78, 270, 19));
        kDPanel1.add(contdep, new KDLayout.Constraints(16, 78, 270, 19, 0));
        //contcompany
        contcompany.setBoundEditor(txtcompany);
        //contindustryLevel3
        contindustryLevel3.setBoundEditor(txtindustryLevel3);
        //contindustryLevel2
        contindustryLevel2.setBoundEditor(txtindustryLevel2);
        //contindustryLevel1
        contindustryLevel1.setBoundEditor(txtindustryLevel1);
        //conttenantBizType
        conttenantBizType.setBoundEditor(txttenantBizType);
        //conttenant
        conttenant.setBoundEditor(txttenant);
        //contversion
        contversion.setBoundEditor(txtversion);
        //contdep
        contdep.setBoundEditor(txtdep);
        //kDPanel2
        kDPanel2.setLayout(null);        contoutTableDate.setBounds(new Rectangle(16, 72, 270, 19));
        kDPanel2.add(contoutTableDate, null);
        contissueDate.setBounds(new Rectangle(327, 43, 270, 19));
        kDPanel2.add(contissueDate, null);
        contpackageDate.setBounds(new Rectangle(16, 43, 270, 19));
        kDPanel2.add(contpackageDate, null);
        contendDate.setBounds(new Rectangle(327, 14, 270, 19));
        kDPanel2.add(contendDate, null);
        contstartDate.setBounds(new Rectangle(16, 14, 270, 19));
        kDPanel2.add(contstartDate, null);
        //contoutTableDate
        contoutTableDate.setBoundEditor(pkoutTableDate);
        //contissueDate
        contissueDate.setBoundEditor(pkissueDate);
        //contpackageDate
        contpackageDate.setBoundEditor(pkpackageDate);
        //contendDate
        contendDate.setBoundEditor(pkendDate);
        //contstartDate
        contstartDate.setBoundEditor(pkstartDate);
        //contincomeType
        contincomeType.setBoundEditor(txtincomeType);
        //contcontractNumber
        contcontractNumber.setBoundEditor(prmtcontractNumber);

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
		dataBinder.registerBinding("creator", com.kingdee.eas.base.permission.UserInfo.class, this.prmtCreator, "data");
		dataBinder.registerBinding("createTime", java.sql.Timestamp.class, this.kDDateCreateTime, "value");
		dataBinder.registerBinding("lastUpdateUser", com.kingdee.eas.base.permission.UserInfo.class, this.prmtLastUpdateUser, "data");
		dataBinder.registerBinding("lastUpdateTime", java.sql.Timestamp.class, this.kDDateLastUpdateTime, "value");
		dataBinder.registerBinding("auditor", com.kingdee.eas.base.permission.UserInfo.class, this.prmtAuditor, "data");
		dataBinder.registerBinding("period", String.class, this.txtperiod, "text");
		dataBinder.registerBinding("amount", java.math.BigDecimal.class, this.txtamount, "value");
		dataBinder.registerBinding("company", String.class, this.txtcompany, "text");
		dataBinder.registerBinding("industryLevel3", String.class, this.txtindustryLevel3, "text");
		dataBinder.registerBinding("industryLevel2", String.class, this.txtindustryLevel2, "text");
		dataBinder.registerBinding("industryLevel1", String.class, this.txtindustryLevel1, "text");
		dataBinder.registerBinding("tenantBizType", String.class, this.txttenantBizType, "text");
		dataBinder.registerBinding("tenant", String.class, this.txttenant, "text");
		dataBinder.registerBinding("version", java.math.BigDecimal.class, this.txtversion, "value");
		dataBinder.registerBinding("dep", String.class, this.txtdep, "text");
		dataBinder.registerBinding("outTableDate", java.util.Date.class, this.pkoutTableDate, "value");
		dataBinder.registerBinding("issueDate", java.util.Date.class, this.pkissueDate, "value");
		dataBinder.registerBinding("packageDate", java.util.Date.class, this.pkpackageDate, "value");
		dataBinder.registerBinding("endDate", java.util.Date.class, this.pkendDate, "value");
		dataBinder.registerBinding("startDate", java.util.Date.class, this.pkstartDate, "value");
		dataBinder.registerBinding("incomeType", String.class, this.txtincomeType, "text");
		dataBinder.registerBinding("contractNumber", com.kingdee.eas.custom.businessbills.TenantContractInfo.class, this.prmtcontractNumber, "data");		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.budgetmanaement.reporttable.app.IncomeReportTableEditUIHandler";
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
        this.txtperiod.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.budgetmanaement.reporttable.IncomeReportTableInfo)ov;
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
		getValidateHelper().registerBindProperty("creator", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("createTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateUser", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("lastUpdateTime", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("auditor", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("period", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("amount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryLevel3", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryLevel2", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("industryLevel1", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenantBizType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("tenant", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("version", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("dep", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("outTableDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("issueDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("packageDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("endDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("startDate", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("incomeType", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("contractNumber", ValidateHelper.ON_SAVE);    		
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
     * output prmtcontractNumber_Changed() method
     */
    public void prmtcontractNumber_Changed() throws Exception
    {
        System.out.println("prmtcontractNumber_Changed() Function is executed!");
            txtcompany.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"company.name")));

    txtdep.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"depart.name")));

    txtversion.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getBigDecimal(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"version")));

    txttenant.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"tenant.name")));

    txttenantBizType.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"tenBizType.name")));

    txtindustryLevel1.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"industryG1")));

    txtindustryLevel2.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"industryG2")));

    txtindustryLevel3.setText(com.kingdee.bos.ui.face.UIRuleUtil.getString(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"industryG3")));

    pkstartDate.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getDateValue(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"startDate")));

    pkendDate.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getDateValue(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"endDate")));

    pkpackageDate.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getDateValue(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"packageDate")));

    pkissueDate.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getDateValue(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"publishDate")));

    pkoutTableDate.setValue(com.kingdee.bos.ui.face.UIRuleUtil.getDateValue(com.kingdee.bos.ui.face.UIRuleUtil.getProperty((com.kingdee.bos.dao.IObjectValue)prmtcontractNumber.getData(),"exportDate")));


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
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("auditor.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("auditor.id"));
        	sic.add(new SelectorItemInfo("auditor.number"));
        	sic.add(new SelectorItemInfo("auditor.name"));
		}
        sic.add(new SelectorItemInfo("period"));
        sic.add(new SelectorItemInfo("amount"));
        sic.add(new SelectorItemInfo("company"));
        sic.add(new SelectorItemInfo("industryLevel3"));
        sic.add(new SelectorItemInfo("industryLevel2"));
        sic.add(new SelectorItemInfo("industryLevel1"));
        sic.add(new SelectorItemInfo("tenantBizType"));
        sic.add(new SelectorItemInfo("tenant"));
        sic.add(new SelectorItemInfo("version"));
        sic.add(new SelectorItemInfo("dep"));
        sic.add(new SelectorItemInfo("outTableDate"));
        sic.add(new SelectorItemInfo("issueDate"));
        sic.add(new SelectorItemInfo("packageDate"));
        sic.add(new SelectorItemInfo("endDate"));
        sic.add(new SelectorItemInfo("startDate"));
        sic.add(new SelectorItemInfo("incomeType"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("contractNumber.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("contractNumber.id"));
        	sic.add(new SelectorItemInfo("contractNumber.number"));
        	sic.add(new SelectorItemInfo("contractNumber.name"));
		}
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
        return new MetaDataPK("com.kingdee.eas.custom.budgetmanaement.reporttable.client", "IncomeReportTableEditUI");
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
        return com.kingdee.eas.custom.budgetmanaement.reporttable.client.IncomeReportTableEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.budgetmanaement.reporttable.IncomeReportTableFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.budgetmanaement.reporttable.IncomeReportTableInfo objectValue = new com.kingdee.eas.custom.budgetmanaement.reporttable.IncomeReportTableInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }


    	protected String getTDFileName() {
    	return "/bim/custom/budgetmanaement/reporttable/IncomeReportTable";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.budgetmanaement.reporttable.app.IncomeReportTableQuery");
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