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
public abstract class AbstractAdvanceFilterUI extends com.kingdee.eas.scm.common.client.SCMBillFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractAdvanceFilterUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bizNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDEBankNumber;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox kDTk;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox kDIsbalance;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contSupplier;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBank;
    protected com.kingdee.bos.ctrl.swing.KDTextField kDBizNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField KDENumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtSupplier;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtBank;
    /**
     * output class constructor
     */
    public AbstractAdvanceFilterUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractAdvanceFilterUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.bizNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDEBankNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDTk = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.kDIsbalance = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contSupplier = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDBizNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.KDENumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtSupplier = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtBank = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.bizNumber.setName("bizNumber");
        this.kDEBankNumber.setName("kDEBankNumber");
        this.kDTk.setName("kDTk");
        this.kDIsbalance.setName("kDIsbalance");
        this.contSupplier.setName("contSupplier");
        this.contBank.setName("contBank");
        this.kDBizNumber.setName("kDBizNumber");
        this.KDENumber.setName("KDENumber");
        this.txtSupplier.setName("txtSupplier");
        this.prmtBank.setName("prmtBank");
        // CustomerQueryPanel
        // bizNumber		
        this.bizNumber.setBoundLabelText(resHelper.getString("bizNumber.boundLabelText"));		
        this.bizNumber.setBoundLabelLength(100);		
        this.bizNumber.setBoundLabelUnderline(true);
        // kDEBankNumber		
        this.kDEBankNumber.setBoundLabelText(resHelper.getString("kDEBankNumber.boundLabelText"));		
        this.kDEBankNumber.setBoundLabelLength(100);		
        this.kDEBankNumber.setBoundLabelUnderline(true);
        // kDTk		
        this.kDTk.setText(resHelper.getString("kDTk.text"));
        // kDIsbalance		
        this.kDIsbalance.setText(resHelper.getString("kDIsbalance.text"));
        this.kDIsbalance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDIsbalance_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // contSupplier		
        this.contSupplier.setBoundLabelText(resHelper.getString("contSupplier.boundLabelText"));		
        this.contSupplier.setBoundLabelLength(100);		
        this.contSupplier.setBoundLabelUnderline(true);
        // contBank		
        this.contBank.setBoundLabelText(resHelper.getString("contBank.boundLabelText"));		
        this.contBank.setBoundLabelUnderline(true);		
        this.contBank.setBoundLabelLength(100);
        // kDBizNumber
        // KDENumber
        // txtSupplier
        // prmtBank		
        this.prmtBank.setQueryInfo("com.kingdee.eas.custom.basedata.app.BankAccountQuery");		
        this.prmtBank.setCommitFormat("$bankSimpleName$");		
        this.prmtBank.setEditFormat("$bankSimpleName$");		
        this.prmtBank.setDisplayFormat("$bankSimpleName$");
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
        bizNumber.setBounds(new Rectangle(14, 10, 147, 19));
        this.add(bizNumber, new KDLayout.Constraints(14, 10, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDEBankNumber.setBounds(new Rectangle(174, 10, 147, 19));
        this.add(kDEBankNumber, new KDLayout.Constraints(174, 10, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDTk.setBounds(new Rectangle(14, 58, 140, 19));
        this.add(kDTk, new KDLayout.Constraints(14, 58, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDIsbalance.setBounds(new Rectangle(174, 58, 140, 19));
        this.add(kDIsbalance, new KDLayout.Constraints(174, 58, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contSupplier.setBounds(new Rectangle(14, 34, 147, 19));
        this.add(contSupplier, new KDLayout.Constraints(14, 34, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBank.setBounds(new Rectangle(174, 34, 147, 19));
        this.add(contBank, new KDLayout.Constraints(174, 34, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //bizNumber
        bizNumber.setBoundEditor(kDBizNumber);
        //kDEBankNumber
        kDEBankNumber.setBoundEditor(KDENumber);
        //contSupplier
        contSupplier.setBoundEditor(txtSupplier);
        //contBank
        contBank.setBoundEditor(prmtBank);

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
	    return "com.kingdee.eas.custom.bills.app.AdvanceFilterUIHandler";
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
     * output kDIsbalance_actionPerformed method
     */
    protected void kDIsbalance_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }


    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "AdvanceFilterUI");
    }




}