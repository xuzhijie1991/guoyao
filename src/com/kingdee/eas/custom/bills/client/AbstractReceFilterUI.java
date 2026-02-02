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
public abstract class AbstractReceFilterUI extends com.kingdee.eas.scm.common.client.SCMBillFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractReceFilterUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer supplier;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bankAccount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer payAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer payDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer payType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer costType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bizNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDEBankNumber;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDZj;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDFx;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDLgj;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDBzj;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDSfk;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDZxf;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDSxf;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDFlsr;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDTk;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox KDYs;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer KDtenant;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox kDEBank;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox isContingent;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDSupplier;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDBankAccount;
    protected com.kingdee.bos.ctrl.swing.KDNumberTextField kDPayAmount;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDPayDate;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDPayType;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDCostType;
    protected com.kingdee.bos.ctrl.swing.KDTextField kDBizNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField kDENumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField kDTenantStr;
    /**
     * output class constructor
     */
    public AbstractReceFilterUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractReceFilterUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.supplier = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.bankAccount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.payAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.payDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.payType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.costType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.bizNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDEBankNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.KDZj = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDFx = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDLgj = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDBzj = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDSfk = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDZxf = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDSxf = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDFlsr = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDTk = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDYs = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.KDtenant = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDEBank = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.isContingent = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.kDSupplier = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDBankAccount = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDPayAmount = new com.kingdee.bos.ctrl.swing.KDNumberTextField();
        this.kDPayDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.kDPayType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDCostType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDBizNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDENumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDTenantStr = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.supplier.setName("supplier");
        this.bankAccount.setName("bankAccount");
        this.payAmount.setName("payAmount");
        this.payDate.setName("payDate");
        this.payType.setName("payType");
        this.costType.setName("costType");
        this.bizNumber.setName("bizNumber");
        this.kDEBankNumber.setName("kDEBankNumber");
        this.KDZj.setName("KDZj");
        this.KDFx.setName("KDFx");
        this.KDLgj.setName("KDLgj");
        this.KDBzj.setName("KDBzj");
        this.KDSfk.setName("KDSfk");
        this.KDZxf.setName("KDZxf");
        this.KDSxf.setName("KDSxf");
        this.KDFlsr.setName("KDFlsr");
        this.KDTk.setName("KDTk");
        this.KDYs.setName("KDYs");
        this.KDtenant.setName("KDtenant");
        this.kDEBank.setName("kDEBank");
        this.isContingent.setName("isContingent");
        this.kDSupplier.setName("kDSupplier");
        this.kDBankAccount.setName("kDBankAccount");
        this.kDPayAmount.setName("kDPayAmount");
        this.kDPayDate.setName("kDPayDate");
        this.kDPayType.setName("kDPayType");
        this.kDCostType.setName("kDCostType");
        this.kDBizNumber.setName("kDBizNumber");
        this.kDENumber.setName("kDENumber");
        this.kDTenantStr.setName("kDTenantStr");
        // CustomerQueryPanel
        // supplier		
        this.supplier.setBoundLabelText(resHelper.getString("supplier.boundLabelText"));		
        this.supplier.setBoundLabelLength(100);		
        this.supplier.setBoundLabelUnderline(true);
        // bankAccount		
        this.bankAccount.setBoundLabelText(resHelper.getString("bankAccount.boundLabelText"));		
        this.bankAccount.setBoundLabelLength(100);		
        this.bankAccount.setBoundLabelUnderline(true);
        // payAmount		
        this.payAmount.setBoundLabelText(resHelper.getString("payAmount.boundLabelText"));		
        this.payAmount.setBoundLabelLength(100);		
        this.payAmount.setBoundLabelUnderline(true);
        // payDate		
        this.payDate.setBoundLabelText(resHelper.getString("payDate.boundLabelText"));		
        this.payDate.setBoundLabelLength(100);		
        this.payDate.setBoundLabelUnderline(true);
        // payType		
        this.payType.setBoundLabelText(resHelper.getString("payType.boundLabelText"));		
        this.payType.setBoundLabelLength(100);		
        this.payType.setBoundLabelUnderline(true);
        // costType		
        this.costType.setBoundLabelText(resHelper.getString("costType.boundLabelText"));		
        this.costType.setBoundLabelLength(100);		
        this.costType.setBoundLabelUnderline(true);		
        this.costType.setVisible(false);
        // bizNumber		
        this.bizNumber.setBoundLabelText(resHelper.getString("bizNumber.boundLabelText"));		
        this.bizNumber.setBoundLabelLength(100);		
        this.bizNumber.setBoundLabelUnderline(true);
        // kDEBankNumber		
        this.kDEBankNumber.setBoundLabelText(resHelper.getString("kDEBankNumber.boundLabelText"));		
        this.kDEBankNumber.setBoundLabelLength(100);		
        this.kDEBankNumber.setBoundLabelUnderline(true);
        // KDZj		
        this.KDZj.setText(resHelper.getString("KDZj.text"));
        // KDFx		
        this.KDFx.setText(resHelper.getString("KDFx.text"));
        // KDLgj		
        this.KDLgj.setText(resHelper.getString("KDLgj.text"));
        // KDBzj		
        this.KDBzj.setText(resHelper.getString("KDBzj.text"));
        // KDSfk		
        this.KDSfk.setText(resHelper.getString("KDSfk.text"));
        // KDZxf		
        this.KDZxf.setText(resHelper.getString("KDZxf.text"));
        // KDSxf		
        this.KDSxf.setText(resHelper.getString("KDSxf.text"));
        // KDFlsr		
        this.KDFlsr.setText(resHelper.getString("KDFlsr.text"));
        // KDTk		
        this.KDTk.setText(resHelper.getString("KDTk.text"));		
        this.KDTk.setVisible(false);
        // KDYs		
        this.KDYs.setText(resHelper.getString("KDYs.text"));
        // KDtenant		
        this.KDtenant.setBoundLabelText(resHelper.getString("KDtenant.boundLabelText"));		
        this.KDtenant.setBoundLabelLength(100);		
        this.KDtenant.setBoundLabelUnderline(true);
        // kDEBank		
        this.kDEBank.setText(resHelper.getString("kDEBank.text"));
        // isContingent		
        this.isContingent.setText(resHelper.getString("isContingent.text"));
        // kDSupplier		
        this.kDSupplier.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.PSupplierQuery");		
        this.kDSupplier.setDisplayFormat("$name$");		
        this.kDSupplier.setEditFormat("$name$");		
        this.kDSupplier.setCommitFormat("$name$");
        // kDBankAccount		
        this.kDBankAccount.setQueryInfo("com.kingdee.eas.custom.basedata.app.BankAccountQuery");		
        this.kDBankAccount.setDisplayFormat("$bankSimpleName$");		
        this.kDBankAccount.setEditFormat("$bankSimpleName$");		
        this.kDBankAccount.setCommitFormat("$bankSimpleName$");
        // kDPayAmount		
        this.kDPayAmount.setDataType(6);		
        this.kDPayAmount.setPrecision(2);		
        this.kDPayAmount.setSupportedEmpty(true);
        this.kDPayAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDPayAmount_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDPayDate
        // kDPayType		
        this.kDPayType.setQueryInfo("com.kingdee.eas.custom.basedata.app.PayFundQuery");		
        this.kDPayType.setDisplayFormat("$name$");		
        this.kDPayType.setEditFormat("$name$");		
        this.kDPayType.setCommitFormat("$name$");
        // kDCostType		
        this.kDCostType.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");		
        this.kDCostType.setDisplayFormat("$name$");		
        this.kDCostType.setEditFormat("$name$");		
        this.kDCostType.setCommitFormat("$name$");
        // kDBizNumber
        // kDENumber
        // kDTenantStr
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
        supplier.setBounds(new Rectangle(14, 74, 147, 19));
        this.add(supplier, new KDLayout.Constraints(14, 74, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        bankAccount.setBounds(new Rectangle(174, 52, 147, 19));
        this.add(bankAccount, new KDLayout.Constraints(174, 52, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        payAmount.setBounds(new Rectangle(14, 52, 147, 19));
        this.add(payAmount, new KDLayout.Constraints(14, 52, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        payDate.setBounds(new Rectangle(174, 31, 147, 19));
        this.add(payDate, new KDLayout.Constraints(174, 31, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        payType.setBounds(new Rectangle(14, 31, 147, 19));
        this.add(payType, new KDLayout.Constraints(14, 31, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        costType.setBounds(new Rectangle(170, 238, 147, 19));
        this.add(costType, new KDLayout.Constraints(170, 238, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        bizNumber.setBounds(new Rectangle(14, 10, 147, 19));
        this.add(bizNumber, new KDLayout.Constraints(14, 10, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDEBankNumber.setBounds(new Rectangle(174, 10, 147, 19));
        this.add(kDEBankNumber, new KDLayout.Constraints(174, 10, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        KDZj.setBounds(new Rectangle(14, 101, 60, 19));
        this.add(KDZj, new KDLayout.Constraints(14, 101, 60, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        KDFx.setBounds(new Rectangle(261, 101, 57, 19));
        this.add(KDFx, new KDLayout.Constraints(261, 101, 57, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        KDLgj.setBounds(new Rectangle(261, 127, 78, 19));
        this.add(KDLgj, new KDLayout.Constraints(261, 127, 78, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        KDBzj.setBounds(new Rectangle(14, 127, 55, 19));
        this.add(KDBzj, new KDLayout.Constraints(14, 127, 55, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        KDSfk.setBounds(new Rectangle(173, 127, 80, 19));
        this.add(KDSfk, new KDLayout.Constraints(173, 127, 80, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        KDZxf.setBounds(new Rectangle(88, 101, 69, 19));
        this.add(KDZxf, new KDLayout.Constraints(88, 101, 69, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        KDSxf.setBounds(new Rectangle(88, 127, 70, 19));
        this.add(KDSxf, new KDLayout.Constraints(88, 127, 70, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        KDFlsr.setBounds(new Rectangle(14, 154, 75, 19));
        this.add(KDFlsr, new KDLayout.Constraints(14, 154, 75, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        KDTk.setBounds(new Rectangle(243, 188, 57, 19));
        this.add(KDTk, new KDLayout.Constraints(243, 188, 57, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        KDYs.setBounds(new Rectangle(173, 101, 54, 19));
        this.add(KDYs, new KDLayout.Constraints(173, 101, 54, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        KDtenant.setBounds(new Rectangle(174, 74, 147, 19));
        this.add(KDtenant, new KDLayout.Constraints(174, 74, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDEBank.setBounds(new Rectangle(88, 154, 70, 19));
        this.add(kDEBank, new KDLayout.Constraints(88, 154, 70, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        isContingent.setBounds(new Rectangle(173, 154, 140, 19));
        this.add(isContingent, new KDLayout.Constraints(173, 154, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //supplier
        supplier.setBoundEditor(kDSupplier);
        //bankAccount
        bankAccount.setBoundEditor(kDBankAccount);
        //payAmount
        payAmount.setBoundEditor(kDPayAmount);
        //payDate
        payDate.setBoundEditor(kDPayDate);
        //payType
        payType.setBoundEditor(kDPayType);
        //costType
        costType.setBoundEditor(kDCostType);
        //bizNumber
        bizNumber.setBoundEditor(kDBizNumber);
        //kDEBankNumber
        kDEBankNumber.setBoundEditor(kDENumber);
        //KDtenant
        KDtenant.setBoundEditor(kDTenantStr);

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
	    return "com.kingdee.eas.custom.bills.app.ReceFilterUIHandler";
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
     * output kDPayAmount_actionPerformed method
     */
    protected void kDPayAmount_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }


    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "ReceFilterUI");
    }




}