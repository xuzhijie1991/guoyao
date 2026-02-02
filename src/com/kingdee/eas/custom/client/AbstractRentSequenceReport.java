/**
 * output package name
 */
package com.kingdee.eas.custom.client;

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
public abstract class AbstractRentSequenceReport extends com.kingdee.eas.framework.client.TableEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractRentSequenceReport.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer3;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer6;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer7;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer9;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer10;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer8;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer11;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer12;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer13;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer14;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer4;
    protected com.kingdee.bos.ctrl.swing.KDButton btuSearch;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox lease;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox packet;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox onTable;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox noOnTable;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer5;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox noRentAmt;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox noDKAmt;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox noCancelCont;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox company;
    protected com.kingdee.bos.ctrl.swing.KDTextField tenantContract;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox tenant;
    protected com.kingdee.bos.ctrl.swing.KDNumberTextField realRentReceivable;
    protected com.kingdee.bos.ctrl.swing.KDNumberTextField punish;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker rentStart;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker rentEnd;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker dueDataStast;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker dueDataEnd;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker realDataStart;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker realDataEnd;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox period;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox bizType;
    protected com.kingdee.bos.ctrl.swing.KDNumberTextField rentReceivable;
    protected com.kingdee.eas.framework.CoreBaseInfo coreBase = null;
    protected ActionBtn actionBtn = null;
    /**
     * output class constructor
     */
    public AbstractRentSequenceReport() throws Exception
    {
        super();
        this.defaultObjectName = "coreBase";
        jbInit();
        
        initUIP();
    }

    /**
     * output jbInit method
     */
    private void jbInit() throws Exception
    {
        this.resHelper = new ResourceBundleHelper(AbstractRentSequenceReport.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        //actionBtn
        this.actionBtn = new ActionBtn(this);
        getActionManager().registerAction("actionBtn", actionBtn);
         this.actionBtn.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer6 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer7 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer9 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer10 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer8 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer11 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer12 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer13 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer14 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer4 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.btuSearch = new com.kingdee.bos.ctrl.swing.KDButton();
        this.lease = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.packet = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.onTable = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.noOnTable = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.kDLabelContainer5 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.noRentAmt = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.noDKAmt = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.noCancelCont = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.company = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.tenantContract = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.tenant = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.realRentReceivable = new com.kingdee.bos.ctrl.swing.KDNumberTextField();
        this.punish = new com.kingdee.bos.ctrl.swing.KDNumberTextField();
        this.rentStart = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.rentEnd = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.dueDataStast = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.dueDataEnd = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.realDataStart = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.realDataEnd = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.period = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.bizType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.rentReceivable = new com.kingdee.bos.ctrl.swing.KDNumberTextField();
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.kDLabelContainer2.setName("kDLabelContainer2");
        this.kDLabelContainer3.setName("kDLabelContainer3");
        this.kDLabelContainer6.setName("kDLabelContainer6");
        this.kDLabelContainer7.setName("kDLabelContainer7");
        this.kDLabelContainer9.setName("kDLabelContainer9");
        this.kDLabelContainer10.setName("kDLabelContainer10");
        this.kDLabelContainer8.setName("kDLabelContainer8");
        this.kDLabelContainer11.setName("kDLabelContainer11");
        this.kDLabelContainer12.setName("kDLabelContainer12");
        this.kDLabelContainer13.setName("kDLabelContainer13");
        this.kDLabelContainer14.setName("kDLabelContainer14");
        this.kDLabelContainer4.setName("kDLabelContainer4");
        this.btuSearch.setName("btuSearch");
        this.lease.setName("lease");
        this.packet.setName("packet");
        this.onTable.setName("onTable");
        this.noOnTable.setName("noOnTable");
        this.kDLabelContainer5.setName("kDLabelContainer5");
        this.noRentAmt.setName("noRentAmt");
        this.noDKAmt.setName("noDKAmt");
        this.noCancelCont.setName("noCancelCont");
        this.company.setName("company");
        this.tenantContract.setName("tenantContract");
        this.tenant.setName("tenant");
        this.realRentReceivable.setName("realRentReceivable");
        this.punish.setName("punish");
        this.rentStart.setName("rentStart");
        this.rentEnd.setName("rentEnd");
        this.dueDataStast.setName("dueDataStast");
        this.dueDataEnd.setName("dueDataEnd");
        this.realDataStart.setName("realDataStart");
        this.realDataEnd.setName("realDataEnd");
        this.period.setName("period");
        this.bizType.setName("bizType");
        this.rentReceivable.setName("rentReceivable");
        // CoreUI		
        this.btnPageSetup.setVisible(false);		
        this.btnCloud.setVisible(false);		
        this.btnXunTong.setVisible(false);		
        this.kDSeparatorCloud.setVisible(false);		
        this.menuItemPageSetup.setVisible(false);		
        this.menuItemCloudFeed.setVisible(false);		
        this.menuItemCloudScreen.setEnabled(false);		
        this.menuItemCloudScreen.setVisible(false);		
        this.menuItemCloudShare.setVisible(false);		
        this.kdSeparatorFWFile1.setVisible(false);

        

        // kDLabelContainer1		
        this.kDLabelContainer1.setBoundLabelText(resHelper.getString("kDLabelContainer1.boundLabelText"));		
        this.kDLabelContainer1.setBoundLabelLength(100);
        // kDLabelContainer2		
        this.kDLabelContainer2.setBoundLabelText(resHelper.getString("kDLabelContainer2.boundLabelText"));		
        this.kDLabelContainer2.setBoundLabelLength(100);
        // kDLabelContainer3		
        this.kDLabelContainer3.setBoundLabelText(resHelper.getString("kDLabelContainer3.boundLabelText"));		
        this.kDLabelContainer3.setBoundLabelLength(100);
        // kDLabelContainer6		
        this.kDLabelContainer6.setBoundLabelText(resHelper.getString("kDLabelContainer6.boundLabelText"));		
        this.kDLabelContainer6.setBoundLabelLength(100);
        // kDLabelContainer7		
        this.kDLabelContainer7.setBoundLabelText(resHelper.getString("kDLabelContainer7.boundLabelText"));		
        this.kDLabelContainer7.setBoundLabelLength(100);
        // kDLabelContainer9		
        this.kDLabelContainer9.setBoundLabelText(resHelper.getString("kDLabelContainer9.boundLabelText"));		
        this.kDLabelContainer9.setBoundLabelLength(100);
        // kDLabelContainer10		
        this.kDLabelContainer10.setBoundLabelText(resHelper.getString("kDLabelContainer10.boundLabelText"));		
        this.kDLabelContainer10.setBoundLabelLength(100);
        // kDLabelContainer8		
        this.kDLabelContainer8.setBoundLabelText(resHelper.getString("kDLabelContainer8.boundLabelText"));		
        this.kDLabelContainer8.setBoundLabelLength(110);
        // kDLabelContainer11		
        this.kDLabelContainer11.setBoundLabelText(resHelper.getString("kDLabelContainer11.boundLabelText"));		
        this.kDLabelContainer11.setBoundLabelLength(110);
        // kDLabelContainer12		
        this.kDLabelContainer12.setBoundLabelText(resHelper.getString("kDLabelContainer12.boundLabelText"));		
        this.kDLabelContainer12.setBoundLabelLength(110);
        // kDLabelContainer13		
        this.kDLabelContainer13.setBoundLabelText(resHelper.getString("kDLabelContainer13.boundLabelText"));		
        this.kDLabelContainer13.setBoundLabelLength(110);
        // kDLabelContainer14		
        this.kDLabelContainer14.setBoundLabelText(resHelper.getString("kDLabelContainer14.boundLabelText"));		
        this.kDLabelContainer14.setBoundLabelLength(100);
        // kDLabelContainer4		
        this.kDLabelContainer4.setBoundLabelText(resHelper.getString("kDLabelContainer4.boundLabelText"));		
        this.kDLabelContainer4.setBoundLabelLength(100);
        // btuSearch
        this.btuSearch.setAction((IItemAction)ActionProxyFactory.getProxy(actionBtn, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btuSearch.setText(resHelper.getString("btuSearch.text"));
        // lease		
        this.lease.setText(resHelper.getString("lease.text"));
        this.lease.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    lease_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // packet		
        this.packet.setText(resHelper.getString("packet.text"));
        // onTable		
        this.onTable.setText(resHelper.getString("onTable.text"));
        // noOnTable		
        this.noOnTable.setText(resHelper.getString("noOnTable.text"));
        // kDLabelContainer5		
        this.kDLabelContainer5.setBoundLabelText(resHelper.getString("kDLabelContainer5.boundLabelText"));		
        this.kDLabelContainer5.setBoundLabelLength(100);
        // noRentAmt		
        this.noRentAmt.setText(resHelper.getString("noRentAmt.text"));
        // noDKAmt		
        this.noDKAmt.setText(resHelper.getString("noDKAmt.text"));
        // noCancelCont		
        this.noCancelCont.setText(resHelper.getString("noCancelCont.text"));
        // company		
        this.company.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");
        // tenantContract
        // tenant		
        this.tenant.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");
        // realRentReceivable		
        this.realRentReceivable.setDataType(6);		
        this.realRentReceivable.setPrecision(2);
        // punish		
        this.punish.setDataType(6);		
        this.punish.setPrecision(2);
        // rentStart
        // rentEnd
        // dueDataStast
        // dueDataEnd
        // realDataStart
        // realDataEnd
        // period		
        this.period.setQueryInfo("com.kingdee.eas.basedata.assistant.app.PeriodQuery");
        // bizType		
        this.bizType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");
        // rentReceivable		
        this.rentReceivable.setDataType(6);		
        this.rentReceivable.setPrecision(2);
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
        this.setBounds(new Rectangle(10, 10, 1013, 629));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(10, 10, 1013, 629));
        tblMain.setBounds(new Rectangle(10, 192, 993, 424));
        this.add(tblMain, new KDLayout.Constraints(10, 192, 993, 424, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer1.setBounds(new Rectangle(16, 10, 270, 19));
        this.add(kDLabelContainer1, new KDLayout.Constraints(16, 10, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer2.setBounds(new Rectangle(361, 10, 270, 19));
        this.add(kDLabelContainer2, new KDLayout.Constraints(361, 10, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer3.setBounds(new Rectangle(706, 10, 270, 19));
        this.add(kDLabelContainer3, new KDLayout.Constraints(706, 10, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer6.setBounds(new Rectangle(706, 35, 270, 19));
        this.add(kDLabelContainer6, new KDLayout.Constraints(706, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer7.setBounds(new Rectangle(706, 60, 270, 19));
        this.add(kDLabelContainer7, new KDLayout.Constraints(706, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer9.setBounds(new Rectangle(16, 60, 270, 19));
        this.add(kDLabelContainer9, new KDLayout.Constraints(16, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer10.setBounds(new Rectangle(361, 60, 270, 19));
        this.add(kDLabelContainer10, new KDLayout.Constraints(361, 60, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer8.setBounds(new Rectangle(16, 88, 270, 19));
        this.add(kDLabelContainer8, new KDLayout.Constraints(16, 88, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer11.setBounds(new Rectangle(361, 88, 270, 19));
        this.add(kDLabelContainer11, new KDLayout.Constraints(361, 88, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer12.setBounds(new Rectangle(16, 114, 270, 19));
        this.add(kDLabelContainer12, new KDLayout.Constraints(16, 114, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer13.setBounds(new Rectangle(361, 114, 270, 19));
        this.add(kDLabelContainer13, new KDLayout.Constraints(361, 114, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer14.setBounds(new Rectangle(16, 138, 270, 19));
        this.add(kDLabelContainer14, new KDLayout.Constraints(16, 138, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer4.setBounds(new Rectangle(16, 35, 270, 19));
        this.add(kDLabelContainer4, new KDLayout.Constraints(16, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btuSearch.setBounds(new Rectangle(898, 161, 103, 21));
        this.add(btuSearch, new KDLayout.Constraints(898, 161, 103, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        lease.setBounds(new Rectangle(706, 88, 140, 19));
        this.add(lease, new KDLayout.Constraints(706, 88, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        packet.setBounds(new Rectangle(706, 114, 140, 19));
        this.add(packet, new KDLayout.Constraints(706, 114, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        onTable.setBounds(new Rectangle(361, 138, 140, 19));
        this.add(onTable, new KDLayout.Constraints(361, 138, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        noOnTable.setBounds(new Rectangle(706, 138, 140, 19));
        this.add(noOnTable, new KDLayout.Constraints(706, 138, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer5.setBounds(new Rectangle(361, 35, 270, 19));
        this.add(kDLabelContainer5, new KDLayout.Constraints(361, 35, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        noRentAmt.setBounds(new Rectangle(13, 163, 270, 19));
        this.add(noRentAmt, new KDLayout.Constraints(13, 163, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        noDKAmt.setBounds(new Rectangle(360, 163, 221, 19));
        this.add(noDKAmt, new KDLayout.Constraints(360, 163, 221, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        noCancelCont.setBounds(new Rectangle(707, 163, 140, 19));
        this.add(noCancelCont, new KDLayout.Constraints(707, 163, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(company);
        //kDLabelContainer2
        kDLabelContainer2.setBoundEditor(tenantContract);
        //kDLabelContainer3
        kDLabelContainer3.setBoundEditor(tenant);
        //kDLabelContainer6
        kDLabelContainer6.setBoundEditor(realRentReceivable);
        //kDLabelContainer7
        kDLabelContainer7.setBoundEditor(punish);
        //kDLabelContainer9
        kDLabelContainer9.setBoundEditor(rentStart);
        //kDLabelContainer10
        kDLabelContainer10.setBoundEditor(rentEnd);
        //kDLabelContainer8
        kDLabelContainer8.setBoundEditor(dueDataStast);
        //kDLabelContainer11
        kDLabelContainer11.setBoundEditor(dueDataEnd);
        //kDLabelContainer12
        kDLabelContainer12.setBoundEditor(realDataStart);
        //kDLabelContainer13
        kDLabelContainer13.setBoundEditor(realDataEnd);
        //kDLabelContainer14
        kDLabelContainer14.setBoundEditor(period);
        //kDLabelContainer4
        kDLabelContainer4.setBoundEditor(bizType);
        //kDLabelContainer5
        kDLabelContainer5.setBoundEditor(rentReceivable);

    }


    /**
     * output initUIMenuBarLayout method
     */
    public void initUIMenuBarLayout()
    {
        this.menuBar.add(menuFile);
        this.menuBar.add(menuTable);
        this.menuBar.add(menuTool);
        this.menuBar.add(MenuService);
        this.menuBar.add(menuHelp);
        //menuFile
        menuFile.add(menuItemSave);
        menuFile.add(menuItemSubmit);
        menuFile.add(menuItemPageSetup);
        menuFile.add(menuItemCloudFeed);
        menuFile.add(kDSeparator1);
        menuFile.add(menuItemCloudScreen);
        menuFile.add(menuItemCloudShare);
        menuFile.add(menuItemExitCurrent);
        menuFile.add(kdSeparatorFWFile1);
        //menuTable
        menuTable.add(menuItemAddLine);
        menuTable.add(menuItemInsertLine);
        menuTable.add(menuItemRemoveLine);
        //menuTool
        menuTool.add(menuItemSendMessage);
        menuTool.add(menuItemCalculator);
        menuTool.add(menuItemToolBarCustom);
        //MenuService
        MenuService.add(MenuItemKnowStore);
        MenuService.add(MenuItemAnwser);
        MenuService.add(SepratorService);
        MenuService.add(MenuItemRemoteAssist);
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
        this.toolBar.add(btnPageSetup);
        this.toolBar.add(btnCloud);
        this.toolBar.add(btnSave);
        this.toolBar.add(btnXunTong);
        this.toolBar.add(btnSubmit);
        this.toolBar.add(kDSeparatorCloud);
        this.toolBar.add(btnAddLine);
        this.toolBar.add(btnInsertLine);
        this.toolBar.add(btnRemoveLine);


    }

	//Regiester control's property binding.
	private void registerBindings(){		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.app.RentSequenceReportHandler";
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
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.coreBase = (com.kingdee.eas.framework.CoreBaseInfo)ov;
    }

    /**
     * output loadFields method
     */
    public void loadCollectionFields()
    {
        dataBinder.loadCollectionFields();
    }
    /**
     * output storeFields method
     */
    public void storeCollectionFields()
    {
		dataBinder.storeCollectionFields();
    }

	/**
	 * ????????§µ??
	 */
	protected void registerValidator() {
    	getValidateHelper().setCustomValidator( getValidator() );		
	}



    /**
     * output setOprtState method
     */
    public void setOprtState(String oprtType)
    {
        super.setOprtState(oprtType);
    }

    /**
     * output lease_actionPerformed method
     */
    protected void lease_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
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
        return sic;
    }        
    	

    /**
     * output actionBtn_actionPerformed method
     */
    public void actionBtn_actionPerformed(ActionEvent e) throws Exception
    {
    }
	public RequestContext prepareActionBtn(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionBtn() {
    	return false;
    }

    /**
     * output ActionBtn class
     */     
    protected class ActionBtn extends ItemAction {     
    
        public ActionBtn()
        {
            this(null);
        }

        public ActionBtn(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionBtn.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBtn.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBtn.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractRentSequenceReport.this, "ActionBtn", "actionBtn_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.client", "RentSequenceReport");
    }




}