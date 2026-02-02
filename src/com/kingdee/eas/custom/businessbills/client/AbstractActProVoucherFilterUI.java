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
public abstract class AbstractActProVoucherFilterUI extends com.kingdee.eas.scm.common.client.SCMBillFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractActProVoucherFilterUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer voucherDateStart;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer voucherDateEnd;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer event;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer companySimpleName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer status;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bizNumber;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox orderByDateDesc;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox isNotCurrentPeriod;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox showDtail;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bizTypeLabel;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bizSubTypeLabel;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker dpVoucherDateStart;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker dpVoucherDateEnd;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtEvent;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox pmtSimpleCompanyName;
    protected com.kingdee.bos.ctrl.swing.KDComboBox comStatus;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtContractNumber;
    protected com.kingdee.bos.ctrl.swing.KDRadioButton radioShowCase1;
    protected com.kingdee.bos.ctrl.swing.KDRadioButton radioShowCase2;
    protected com.kingdee.bos.ctrl.swing.KDRadioButton radioShowCase3;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDBpAccountView;
    protected com.kingdee.bos.ctrl.swing.KDComboBox bizType;
    protected com.kingdee.bos.ctrl.swing.KDComboBox bizSubType;
    /**
     * output class constructor
     */
    public AbstractActProVoucherFilterUI() throws Exception
    {
        super();
        jbInit();
        
        initUIP();
    }

    /**
     * output jbInit method
     */
    private void jbInit() throws Exception
    {
        this.resHelper = new ResourceBundleHelper(AbstractActProVoucherFilterUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.voucherDateStart = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.voucherDateEnd = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.event = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.companySimpleName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.status = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.bizNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.orderByDateDesc = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.isNotCurrentPeriod = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.kDPanel1 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.showDtail = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.bizTypeLabel = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.bizSubTypeLabel = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.dpVoucherDateStart = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.dpVoucherDateEnd = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.txtEvent = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.pmtSimpleCompanyName = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.comStatus = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.txtContractNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.radioShowCase1 = new com.kingdee.bos.ctrl.swing.KDRadioButton();
        this.radioShowCase2 = new com.kingdee.bos.ctrl.swing.KDRadioButton();
        this.radioShowCase3 = new com.kingdee.bos.ctrl.swing.KDRadioButton();
        this.kDBpAccountView = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.bizType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.bizSubType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.voucherDateStart.setName("voucherDateStart");
        this.voucherDateEnd.setName("voucherDateEnd");
        this.event.setName("event");
        this.companySimpleName.setName("companySimpleName");
        this.status.setName("status");
        this.bizNumber.setName("bizNumber");
        this.orderByDateDesc.setName("orderByDateDesc");
        this.isNotCurrentPeriod.setName("isNotCurrentPeriod");
        this.kDPanel1.setName("kDPanel1");
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.showDtail.setName("showDtail");
        this.bizTypeLabel.setName("bizTypeLabel");
        this.bizSubTypeLabel.setName("bizSubTypeLabel");
        this.dpVoucherDateStart.setName("dpVoucherDateStart");
        this.dpVoucherDateEnd.setName("dpVoucherDateEnd");
        this.txtEvent.setName("txtEvent");
        this.pmtSimpleCompanyName.setName("pmtSimpleCompanyName");
        this.comStatus.setName("comStatus");
        this.txtContractNumber.setName("txtContractNumber");
        this.radioShowCase1.setName("radioShowCase1");
        this.radioShowCase2.setName("radioShowCase2");
        this.radioShowCase3.setName("radioShowCase3");
        this.kDBpAccountView.setName("kDBpAccountView");
        this.bizType.setName("bizType");
        this.bizSubType.setName("bizSubType");
        // CustomerQueryPanel
        // voucherDateStart		
        this.voucherDateStart.setBoundLabelText(resHelper.getString("voucherDateStart.boundLabelText"));		
        this.voucherDateStart.setBoundLabelLength(100);		
        this.voucherDateStart.setBoundLabelUnderline(true);
        // voucherDateEnd		
        this.voucherDateEnd.setBoundLabelText(resHelper.getString("voucherDateEnd.boundLabelText"));		
        this.voucherDateEnd.setBoundLabelLength(100);		
        this.voucherDateEnd.setBoundLabelUnderline(true);
        // event		
        this.event.setBoundLabelText(resHelper.getString("event.boundLabelText"));		
        this.event.setBoundLabelLength(100);		
        this.event.setBoundLabelUnderline(true);		
        this.event.setToolTipText(resHelper.getString("event.toolTipText"));
        // companySimpleName		
        this.companySimpleName.setBoundLabelText(resHelper.getString("companySimpleName.boundLabelText"));		
        this.companySimpleName.setBoundLabelLength(100);		
        this.companySimpleName.setBoundLabelUnderline(true);
        // status		
        this.status.setBoundLabelText(resHelper.getString("status.boundLabelText"));		
        this.status.setBoundLabelLength(100);		
        this.status.setBoundLabelUnderline(true);
        // bizNumber		
        this.bizNumber.setBoundLabelText(resHelper.getString("bizNumber.boundLabelText"));		
        this.bizNumber.setBoundLabelLength(100);		
        this.bizNumber.setBoundLabelUnderline(true);		
        this.bizNumber.setToolTipText(resHelper.getString("bizNumber.toolTipText"));
        // orderByDateDesc		
        this.orderByDateDesc.setText(resHelper.getString("orderByDateDesc.text"));
        this.orderByDateDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    orderByDateDesc_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // isNotCurrentPeriod		
        this.isNotCurrentPeriod.setText(resHelper.getString("isNotCurrentPeriod.text"));
        this.isNotCurrentPeriod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    isNotCurrentPeriod_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDPanel1		
        this.kDPanel1.setBorder(BorderFactory.createLineBorder(Color.black));		
        this.kDPanel1.setEnabled(false);		
        this.kDPanel1.setVisible(false);
        // kDLabelContainer1		
        this.kDLabelContainer1.setBoundLabelText(resHelper.getString("kDLabelContainer1.boundLabelText"));		
        this.kDLabelContainer1.setBoundLabelLength(100);		
        this.kDLabelContainer1.setBoundLabelUnderline(true);
        // showDtail		
        this.showDtail.setText(resHelper.getString("showDtail.text"));
        // bizTypeLabel		
        this.bizTypeLabel.setBoundLabelText(resHelper.getString("bizTypeLabel.boundLabelText"));		
        this.bizTypeLabel.setBoundLabelLength(100);
        // bizSubTypeLabel		
        this.bizSubTypeLabel.setBoundLabelText(resHelper.getString("bizSubTypeLabel.boundLabelText"));		
        this.bizSubTypeLabel.setBoundLabelLength(100);
        // dpVoucherDateStart
        // dpVoucherDateEnd
        // txtEvent		
        this.txtEvent.setToolTipText(resHelper.getString("txtEvent.toolTipText"));
        // pmtSimpleCompanyName		
        this.pmtSimpleCompanyName.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.pmtSimpleCompanyName.setCommitFormat("$number$");		
        this.pmtSimpleCompanyName.setDisplayFormat("$number$");		
        this.pmtSimpleCompanyName.setEditFormat("$number$");
        // comStatus		
        this.comStatus.setToolTipText(resHelper.getString("comStatus.toolTipText"));		
        this.comStatus.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.voucherState").toArray());		
        this.comStatus.setSelectedIndex(1);
        // txtContractNumber		
        this.txtContractNumber.setToolTipText(resHelper.getString("txtContractNumber.toolTipText"));
        // radioShowCase1		
        this.radioShowCase1.setText(resHelper.getString("radioShowCase1.text"));		
        this.radioShowCase1.setSelected(true);
        // radioShowCase2		
        this.radioShowCase2.setText(resHelper.getString("radioShowCase2.text"));
        // radioShowCase3		
        this.radioShowCase3.setText(resHelper.getString("radioShowCase3.text"));
        // kDBpAccountView		
        this.kDBpAccountView.setQueryInfo("com.kingdee.eas.basedata.master.account.app.AccountViewQuery");		
        this.kDBpAccountView.setCommitFormat("$number$");		
        this.kDBpAccountView.setDisplayFormat("$number$");		
        this.kDBpAccountView.setEditFormat("$number$");
        // bizType
        // bizSubType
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
        this.setBounds(new Rectangle(10, 10, 600, 210));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(10, 10, 600, 210));
        voucherDateStart.setBounds(new Rectangle(15, 68, 270, 19));
        this.add(voucherDateStart, new KDLayout.Constraints(15, 68, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        voucherDateEnd.setBounds(new Rectangle(313, 68, 270, 19));
        this.add(voucherDateEnd, new KDLayout.Constraints(313, 68, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        event.setBounds(new Rectangle(15, 14, 270, 19));
        this.add(event, new KDLayout.Constraints(15, 14, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        companySimpleName.setBounds(new Rectangle(15, 41, 270, 19));
        this.add(companySimpleName, new KDLayout.Constraints(15, 41, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        status.setBounds(new Rectangle(313, 41, 270, 19));
        this.add(status, new KDLayout.Constraints(313, 41, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        bizNumber.setBounds(new Rectangle(313, 14, 270, 19));
        this.add(bizNumber, new KDLayout.Constraints(313, 14, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        orderByDateDesc.setBounds(new Rectangle(443, 96, 270, 19));
        this.add(orderByDateDesc, new KDLayout.Constraints(443, 96, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        isNotCurrentPeriod.setBounds(new Rectangle(15, 126, 151, 19));
        this.add(isNotCurrentPeriod, new KDLayout.Constraints(15, 126, 151, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDPanel1.setBounds(new Rectangle(315, 129, 271, 81));
        this.add(kDPanel1, new KDLayout.Constraints(315, 129, 271, 81, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer1.setBounds(new Rectangle(15, 96, 270, 19));
        this.add(kDLabelContainer1, new KDLayout.Constraints(15, 96, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        showDtail.setBounds(new Rectangle(313, 96, 140, 19));
        this.add(showDtail, new KDLayout.Constraints(313, 96, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        bizTypeLabel.setBounds(new Rectangle(13, 149, 270, 19));
        this.add(bizTypeLabel, new KDLayout.Constraints(13, 149, 270, 19, 0));
        bizSubTypeLabel.setBounds(new Rectangle(14, 178, 270, 19));
        this.add(bizSubTypeLabel, new KDLayout.Constraints(14, 178, 270, 19, 0));
        //voucherDateStart
        voucherDateStart.setBoundEditor(dpVoucherDateStart);
        //voucherDateEnd
        voucherDateEnd.setBoundEditor(dpVoucherDateEnd);
        //event
        event.setBoundEditor(txtEvent);
        //companySimpleName
        companySimpleName.setBoundEditor(pmtSimpleCompanyName);
        //status
        status.setBoundEditor(comStatus);
        //bizNumber
        bizNumber.setBoundEditor(txtContractNumber);
        //kDPanel1
        kDPanel1.setLayout(new KDLayout());
        kDPanel1.putClientProperty("OriginalBounds", new Rectangle(315, 129, 271, 81));        radioShowCase1.setBounds(new Rectangle(7, 8, 249, 19));
        kDPanel1.add(radioShowCase1, new KDLayout.Constraints(7, 8, 249, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        radioShowCase2.setBounds(new Rectangle(7, 32, 259, 19));
        kDPanel1.add(radioShowCase2, new KDLayout.Constraints(7, 32, 259, 19, 0));
        radioShowCase3.setBounds(new Rectangle(7, 56, 261, 19));
        kDPanel1.add(radioShowCase3, new KDLayout.Constraints(7, 56, 261, 19, 0));
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(kDBpAccountView);
        //bizTypeLabel
        bizTypeLabel.setBoundEditor(bizType);
        //bizSubTypeLabel
        bizSubTypeLabel.setBoundEditor(bizSubType);

    }


    /**
     * output initUIMenuBarLayout method
     */
    public void initUIMenuBarLayout()
    {

    }

    /**
     * output initUIToolBarLayout method
     */
    public void initUIToolBarLayout()
    {


    }

	//Regiester control's property binding.
	private void registerBindings(){		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.ActProVoucherFilterUIHandler";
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
    }

    /**
     * output loadFields method
     */
    public void loadFields()
    {
        dataBinder.loadFields();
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
	}



    /**
     * output setOprtState method
     */
    public void setOprtState(String oprtType)
    {
        super.setOprtState(oprtType);
    }

    /**
     * output orderByDateDesc_actionPerformed method
     */
    protected void orderByDateDesc_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output isNotCurrentPeriod_actionPerformed method
     */
    protected void isNotCurrentPeriod_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }


    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "ActProVoucherFilterUI");
    }




}