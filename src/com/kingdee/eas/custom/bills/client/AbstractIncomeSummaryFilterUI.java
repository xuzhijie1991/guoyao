/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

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
public abstract class AbstractIncomeSummaryFilterUI extends com.kingdee.eas.scm.common.client.SCMBillFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractIncomeSummaryFilterUI.class);
    protected com.kingdee.bos.ctrl.swing.KDCheckBox isDifference;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox isEnd;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer company;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bizNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer incomeType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer startDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer endDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer period;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox kdCheckNumber0;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDCompany;
    protected com.kingdee.bos.ctrl.swing.KDTextField kDBizNumber;
    protected com.kingdee.bos.ctrl.swing.KDComboBox kDIncomeType;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDStartDate;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDEndDate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDBizType;
    protected com.kingdee.bos.ctrl.swing.KDTextField kDPeriod;
    /**
     * output class constructor
     */
    public AbstractIncomeSummaryFilterUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractIncomeSummaryFilterUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.isDifference = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.isEnd = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.company = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.bizNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.incomeType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.startDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.endDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.bizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.period = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kdCheckNumber0 = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.kDCompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDBizNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDIncomeType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.kDStartDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.kDEndDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.kDBizType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDPeriod = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.isDifference.setName("isDifference");
        this.isEnd.setName("isEnd");
        this.company.setName("company");
        this.bizNumber.setName("bizNumber");
        this.incomeType.setName("incomeType");
        this.startDate.setName("startDate");
        this.endDate.setName("endDate");
        this.bizType.setName("bizType");
        this.period.setName("period");
        this.kdCheckNumber0.setName("kdCheckNumber0");
        this.kDCompany.setName("kDCompany");
        this.kDBizNumber.setName("kDBizNumber");
        this.kDIncomeType.setName("kDIncomeType");
        this.kDStartDate.setName("kDStartDate");
        this.kDEndDate.setName("kDEndDate");
        this.kDBizType.setName("kDBizType");
        this.kDPeriod.setName("kDPeriod");
        // CustomerQueryPanel
        // isDifference		
        this.isDifference.setText(resHelper.getString("isDifference.text"));
        this.isDifference.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    isDifference_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // isEnd		
        this.isEnd.setText(resHelper.getString("isEnd.text"));
        this.isEnd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    isEnd_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // company		
        this.company.setBoundLabelText(resHelper.getString("company.boundLabelText"));		
        this.company.setBoundLabelLength(100);
        // bizNumber		
        this.bizNumber.setBoundLabelText(resHelper.getString("bizNumber.boundLabelText"));		
        this.bizNumber.setBoundLabelLength(100);
        // incomeType		
        this.incomeType.setBoundLabelText(resHelper.getString("incomeType.boundLabelText"));		
        this.incomeType.setBoundLabelLength(100);
        // startDate		
        this.startDate.setBoundLabelText(resHelper.getString("startDate.boundLabelText"));		
        this.startDate.setBoundLabelLength(100);
        // endDate		
        this.endDate.setBoundLabelText(resHelper.getString("endDate.boundLabelText"));		
        this.endDate.setBoundLabelLength(100);
        // bizType		
        this.bizType.setBoundLabelText(resHelper.getString("bizType.boundLabelText"));		
        this.bizType.setBoundLabelLength(100);
        // period		
        this.period.setBoundLabelText(resHelper.getString("period.boundLabelText"));		
        this.period.setBoundLabelLength(100);
        // kdCheckNumber0		
        this.kdCheckNumber0.setText(resHelper.getString("kdCheckNumber0.text"));
        // kDCompany		
        this.kDCompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.kDCompany.setDisplayFormat("$number$");		
        this.kDCompany.setEditFormat("$number$");		
        this.kDCompany.setCommitFormat("$number$");
        // kDBizNumber
        // kDIncomeType		
        this.kDIncomeType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.incomeType").toArray());
        // kDStartDate
        // kDEndDate
        // kDBizType		
        this.kDBizType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");		
        this.kDBizType.setDisplayFormat("$name$");		
        this.kDBizType.setEditFormat("$name$");		
        this.kDBizType.setCommitFormat("$name$");
        // kDPeriod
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
        this.setBounds(new Rectangle(10, 10, 350, 300));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(10, 10, 350, 300));
        isDifference.setBounds(new Rectangle(169, 101, 140, 19));
        this.add(isDifference, new KDLayout.Constraints(169, 101, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        isEnd.setBounds(new Rectangle(12, 101, 140, 19));
        this.add(isEnd, new KDLayout.Constraints(12, 101, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        company.setBounds(new Rectangle(12, 11, 147, 19));
        this.add(company, new KDLayout.Constraints(12, 11, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        bizNumber.setBounds(new Rectangle(169, 11, 147, 19));
        this.add(bizNumber, new KDLayout.Constraints(169, 11, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        incomeType.setBounds(new Rectangle(169, 33, 147, 19));
        this.add(incomeType, new KDLayout.Constraints(169, 33, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        startDate.setBounds(new Rectangle(12, 55, 147, 19));
        this.add(startDate, new KDLayout.Constraints(12, 55, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        endDate.setBounds(new Rectangle(169, 55, 147, 19));
        this.add(endDate, new KDLayout.Constraints(169, 55, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        bizType.setBounds(new Rectangle(12, 33, 147, 19));
        this.add(bizType, new KDLayout.Constraints(12, 33, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        period.setBounds(new Rectangle(12, 77, 147, 19));
        this.add(period, new KDLayout.Constraints(12, 77, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kdCheckNumber0.setBounds(new Rectangle(169, 77, 140, 19));
        this.add(kdCheckNumber0, new KDLayout.Constraints(169, 77, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //company
        company.setBoundEditor(kDCompany);
        //bizNumber
        bizNumber.setBoundEditor(kDBizNumber);
        //incomeType
        incomeType.setBoundEditor(kDIncomeType);
        //startDate
        startDate.setBoundEditor(kDStartDate);
        //endDate
        endDate.setBoundEditor(kDEndDate);
        //bizType
        bizType.setBoundEditor(kDBizType);
        //period
        period.setBoundEditor(kDPeriod);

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
	    return "com.kingdee.eas.custom.bills.app.IncomeSummaryFilterUIHandler";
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
     * output isDifference_actionPerformed method
     */
    protected void isDifference_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output isEnd_actionPerformed method
     */
    protected void isEnd_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }


    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "IncomeSummaryFilterUI");
    }




}