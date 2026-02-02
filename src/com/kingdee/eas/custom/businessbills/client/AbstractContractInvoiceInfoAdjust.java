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
public abstract class AbstractContractInvoiceInfoAdjust extends com.kingdee.eas.framework.client.CoreUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractContractInvoiceInfoAdjust.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contContractNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contAddressAndPhone;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contTaxNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBankAccount;
    protected com.kingdee.bos.ctrl.swing.KDButton btnOK;
    protected com.kingdee.bos.ctrl.swing.KDButton btnCancel;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtContractNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtAddressAndPhone;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtTaxNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtBankAccount;
    /**
     * output class constructor
     */
    public AbstractContractInvoiceInfoAdjust() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractContractInvoiceInfoAdjust.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.contContractNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contAddressAndPhone = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contTaxNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBankAccount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.btnOK = new com.kingdee.bos.ctrl.swing.KDButton();
        this.btnCancel = new com.kingdee.bos.ctrl.swing.KDButton();
        this.txtContractNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtAddressAndPhone = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtTaxNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtBankAccount = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contContractNumber.setName("contContractNumber");
        this.contAddressAndPhone.setName("contAddressAndPhone");
        this.contTaxNumber.setName("contTaxNumber");
        this.contBankAccount.setName("contBankAccount");
        this.btnOK.setName("btnOK");
        this.btnCancel.setName("btnCancel");
        this.txtContractNumber.setName("txtContractNumber");
        this.txtAddressAndPhone.setName("txtAddressAndPhone");
        this.txtTaxNumber.setName("txtTaxNumber");
        this.txtBankAccount.setName("txtBankAccount");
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
        // contContractNumber		
        this.contContractNumber.setBoundLabelText(resHelper.getString("contContractNumber.boundLabelText"));		
        this.contContractNumber.setBoundLabelLength(100);		
        this.contContractNumber.setBoundLabelUnderline(true);		
        this.contContractNumber.setEnabled(false);
        // contAddressAndPhone		
        this.contAddressAndPhone.setBoundLabelText(resHelper.getString("contAddressAndPhone.boundLabelText"));		
        this.contAddressAndPhone.setBoundLabelLength(100);		
        this.contAddressAndPhone.setBoundLabelUnderline(true);
        // contTaxNumber		
        this.contTaxNumber.setBoundLabelText(resHelper.getString("contTaxNumber.boundLabelText"));		
        this.contTaxNumber.setBoundLabelUnderline(true);		
        this.contTaxNumber.setBoundLabelLength(100);
        // contBankAccount		
        this.contBankAccount.setBoundLabelText(resHelper.getString("contBankAccount.boundLabelText"));		
        this.contBankAccount.setBoundLabelUnderline(true);		
        this.contBankAccount.setBoundLabelLength(100);
        // btnOK		
        this.btnOK.setText(resHelper.getString("btnOK.text"));
        this.btnOK.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                try {
                    btnOK_mouseClicked(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });
        // btnCancel		
        this.btnCancel.setText(resHelper.getString("btnCancel.text"));
        this.btnCancel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                try {
                    btnCancel_mouseClicked(e);
                } catch(Exception exc) {
                    handUIException(exc);
                }
            }
        });
        // txtContractNumber		
        this.txtContractNumber.setEnabled(false);
        // txtAddressAndPhone
        // txtTaxNumber
        // txtBankAccount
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
        this.setBounds(new Rectangle(10, 10, 600, 120));
        this.setLayout(null);
        contContractNumber.setBounds(new Rectangle(10, 10, 270, 19));
        this.add(contContractNumber, null);
        contAddressAndPhone.setBounds(new Rectangle(317, 10, 270, 19));
        this.add(contAddressAndPhone, null);
        contTaxNumber.setBounds(new Rectangle(10, 36, 270, 19));
        this.add(contTaxNumber, null);
        contBankAccount.setBounds(new Rectangle(317, 36, 270, 19));
        this.add(contBankAccount, null);
        btnOK.setBounds(new Rectangle(348, 76, 73, 21));
        this.add(btnOK, null);
        btnCancel.setBounds(new Rectangle(466, 76, 73, 21));
        this.add(btnCancel, null);
        //contContractNumber
        contContractNumber.setBoundEditor(txtContractNumber);
        //contAddressAndPhone
        contAddressAndPhone.setBoundEditor(txtAddressAndPhone);
        //contTaxNumber
        contTaxNumber.setBoundEditor(txtTaxNumber);
        //contBankAccount
        contBankAccount.setBoundEditor(txtBankAccount);

    }


    /**
     * output initUIMenuBarLayout method
     */
    public void initUIMenuBarLayout()
    {
        this.menuBar.add(menuFile);
        this.menuBar.add(menuTool);
        this.menuBar.add(MenuService);
        this.menuBar.add(menuHelp);
        //menuFile
        menuFile.add(menuItemPageSetup);
        menuFile.add(kDSeparator1);
        menuFile.add(menuItemCloudFeed);
        menuFile.add(menuItemCloudScreen);
        menuFile.add(menuItemCloudShare);
        menuFile.add(kdSeparatorFWFile1);
        menuFile.add(menuItemExitCurrent);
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
        this.toolBar.add(btnXunTong);
        this.toolBar.add(kDSeparatorCloud);


    }

	//Regiester control's property binding.
	private void registerBindings(){		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.ContractInvoiceInfoAdjustHandler";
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
     * output btnOK_mouseClicked method
     */
    protected void btnOK_mouseClicked(java.awt.event.MouseEvent e) throws Exception
    {
        //write your code here
    }

    /**
     * output btnCancel_mouseClicked method
     */
    protected void btnCancel_mouseClicked(java.awt.event.MouseEvent e) throws Exception
    {
        //write your code here
    }


    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "ContractInvoiceInfoAdjust");
    }




}