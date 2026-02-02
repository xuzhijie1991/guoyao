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
public abstract class AbstractPayFilterUI extends CoreUIObject
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractPayFilterUI.class);
    protected ResourceBundleHelper resHelper = null;
    protected com.kingdee.bos.ctrl.swing.KDToolBar PayFilterUI_toolbar;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bizNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer costType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer payType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer payDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer payAmount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bankAccount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer supplier;
    protected com.kingdee.bos.ctrl.swing.KDTextField kDbizNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDCostType;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDPayType;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker kDPayDate;
    protected com.kingdee.bos.ctrl.swing.KDNumberTextField kDPayAmount;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDBankAccount;
    protected com.kingdee.bos.ctrl.swing.KDTextField kDSupplier;
    /**
     * output class constructor
     */
    public AbstractPayFilterUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractPayFilterUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.toolBar = new com.kingdee.bos.ctrl.swing.KDToolBar();
        this.menuBar = new com.kingdee.bos.ctrl.swing.KDMenuBar();
        this.bizNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.costType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.payType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.payDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.payAmount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.bankAccount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.supplier = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDbizNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDCostType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDPayType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDPayDate = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.kDPayAmount = new com.kingdee.bos.ctrl.swing.KDNumberTextField();
        this.kDBankAccount = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDSupplier = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.setName("PayFilterUI");
        this.toolBar.setName("PayFilterUI_toolbar");
        this.menuBar.setName("PayFilterUI_menubar");
        this.bizNumber.setName("bizNumber");
        this.costType.setName("costType");
        this.payType.setName("payType");
        this.payDate.setName("payDate");
        this.payAmount.setName("payAmount");
        this.bankAccount.setName("bankAccount");
        this.supplier.setName("supplier");
        this.kDbizNumber.setName("kDbizNumber");
        this.kDCostType.setName("kDCostType");
        this.kDPayType.setName("kDPayType");
        this.kDPayDate.setName("kDPayDate");
        this.kDPayAmount.setName("kDPayAmount");
        this.kDBankAccount.setName("kDBankAccount");
        this.kDSupplier.setName("kDSupplier");
        // PayFilterUI
        // PayFilterUI_toolbar
        // PayFilterUI_menubar
        // bizNumber		
        this.bizNumber.setBoundLabelText(resHelper.getString("bizNumber.boundLabelText"));		
        this.bizNumber.setBoundLabelLength(100);
        // costType		
        this.costType.setBoundLabelText(resHelper.getString("costType.boundLabelText"));		
        this.costType.setBoundLabelLength(100);
        // payType		
        this.payType.setBoundLabelText(resHelper.getString("payType.boundLabelText"));		
        this.payType.setBoundLabelLength(100);
        // payDate		
        this.payDate.setBoundLabelText(resHelper.getString("payDate.boundLabelText"));		
        this.payDate.setBoundLabelLength(100);
        // payAmount		
        this.payAmount.setBoundLabelText(resHelper.getString("payAmount.boundLabelText"));		
        this.payAmount.setBoundLabelLength(100);
        // bankAccount		
        this.bankAccount.setBoundLabelText(resHelper.getString("bankAccount.boundLabelText"));		
        this.bankAccount.setBoundLabelLength(100);
        // supplier		
        this.supplier.setBoundLabelText(resHelper.getString("supplier.boundLabelText"));		
        this.supplier.setBoundLabelLength(100);
        // kDbizNumber
        // kDCostType		
        this.kDCostType.setQueryInfo("com.kingdee.eas.custom.basedata.app.CostTypeQuery");
        // kDPayType		
        this.kDPayType.setQueryInfo("com.kingdee.eas.custom.basedata.app.PayFundQuery");
        // kDPayDate
        // kDPayAmount
        // kDBankAccount		
        this.kDBankAccount.setQueryInfo("com.kingdee.eas.custom.basedata.app.BankAccountQuery");
        // kDSupplier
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
		list.add(this.toolBar);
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
        bizNumber.setBounds(new Rectangle(9, 12, 146, 19));
        this.add(bizNumber, new KDLayout.Constraints(9, 12, 146, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        costType.setBounds(new Rectangle(179, 12, 147, 19));
        this.add(costType, new KDLayout.Constraints(179, 12, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        payType.setBounds(new Rectangle(9, 40, 146, 19));
        this.add(payType, new KDLayout.Constraints(9, 40, 146, 19, 0));
        payDate.setBounds(new Rectangle(179, 40, 147, 19));
        this.add(payDate, new KDLayout.Constraints(179, 40, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        payAmount.setBounds(new Rectangle(9, 68, 146, 19));
        this.add(payAmount, new KDLayout.Constraints(9, 68, 146, 19, 0));
        bankAccount.setBounds(new Rectangle(179, 68, 147, 19));
        this.add(bankAccount, new KDLayout.Constraints(179, 68, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        supplier.setBounds(new Rectangle(8, 98, 146, 19));
        this.add(supplier, new KDLayout.Constraints(8, 98, 146, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //bizNumber
        bizNumber.setBoundEditor(kDbizNumber);
        //costType
        costType.setBoundEditor(kDCostType);
        //payType
        payType.setBoundEditor(kDPayType);
        //payDate
        payDate.setBoundEditor(kDPayDate);
        //payAmount
        payAmount.setBoundEditor(kDPayAmount);
        //bankAccount
        bankAccount.setBoundEditor(kDBankAccount);
        //supplier
        supplier.setBoundEditor(kDSupplier);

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
	    return "com.kingdee.eas.custom.bills.app.PayFilterUIHandler";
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
     * output getSelectors method
     */
    public SelectorItemCollection getSelectors()
    {
        SelectorItemCollection sic = new SelectorItemCollection();
        return sic;
    }        

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "PayFilterUI");
    }




}