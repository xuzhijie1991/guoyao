/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf.client;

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
public abstract class AbstractArcVoucherMgPlatformFilterUI extends com.kingdee.eas.framework.report.client.CommRptBaseConditionUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractArcVoucherMgPlatformFilterUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsBillType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsContractNum;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsIsPledge;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsIsSameIndustry;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsIsBail;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox isGenVoucher;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsLoanType;
    protected com.kingdee.bos.ctrl.swing.KDButton btnReset;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox isGD;
    protected com.kingdee.bos.ctrl.swing.KDComboBox billType;
    protected com.kingdee.bos.ctrl.swing.KDTextField number;
    protected com.kingdee.bos.ctrl.swing.KDTextField contractNum;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isPledge;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isSameIndustry;
    protected com.kingdee.bos.ctrl.swing.KDComboBox isBail;
    protected com.kingdee.bos.ctrl.swing.KDComboBox loanType;
    protected com.kingdee.bos.ctrl.swing.KDComboBox cbDataSource;
    /**
     * output class constructor
     */
    public AbstractArcVoucherMgPlatformFilterUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractArcVoucherMgPlatformFilterUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.contsBillType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsContractNum = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsIsPledge = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsIsSameIndustry = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsIsBail = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.isGenVoucher = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contsLoanType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.btnReset = new com.kingdee.bos.ctrl.swing.KDButton();
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.isGD = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.billType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.number = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.contractNum = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.isPledge = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.isSameIndustry = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.isBail = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.loanType = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.cbDataSource = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.contsBillType.setName("contsBillType");
        this.contsNumber.setName("contsNumber");
        this.contsContractNum.setName("contsContractNum");
        this.contsIsPledge.setName("contsIsPledge");
        this.contsIsSameIndustry.setName("contsIsSameIndustry");
        this.contsIsBail.setName("contsIsBail");
        this.isGenVoucher.setName("isGenVoucher");
        this.contsLoanType.setName("contsLoanType");
        this.btnReset.setName("btnReset");
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.isGD.setName("isGD");
        this.billType.setName("billType");
        this.number.setName("number");
        this.contractNum.setName("contractNum");
        this.isPledge.setName("isPledge");
        this.isSameIndustry.setName("isSameIndustry");
        this.isBail.setName("isBail");
        this.loanType.setName("loanType");
        this.cbDataSource.setName("cbDataSource");
        // CustomerQueryPanel
        // contsBillType		
        this.contsBillType.setBoundLabelText(resHelper.getString("contsBillType.boundLabelText"));		
        this.contsBillType.setBoundLabelLength(100);		
        this.contsBillType.setBoundLabelUnderline(true);
        // contsNumber		
        this.contsNumber.setBoundLabelText(resHelper.getString("contsNumber.boundLabelText"));		
        this.contsNumber.setBoundLabelLength(100);		
        this.contsNumber.setBoundLabelUnderline(true);
        // contsContractNum		
        this.contsContractNum.setBoundLabelText(resHelper.getString("contsContractNum.boundLabelText"));		
        this.contsContractNum.setBoundLabelLength(100);		
        this.contsContractNum.setBoundLabelUnderline(true);
        // contsIsPledge		
        this.contsIsPledge.setBoundLabelText(resHelper.getString("contsIsPledge.boundLabelText"));		
        this.contsIsPledge.setBoundLabelLength(100);		
        this.contsIsPledge.setBoundLabelUnderline(true);
        // contsIsSameIndustry		
        this.contsIsSameIndustry.setBoundLabelText(resHelper.getString("contsIsSameIndustry.boundLabelText"));		
        this.contsIsSameIndustry.setBoundLabelLength(100);		
        this.contsIsSameIndustry.setBoundLabelUnderline(true);
        // contsIsBail		
        this.contsIsBail.setBoundLabelText(resHelper.getString("contsIsBail.boundLabelText"));		
        this.contsIsBail.setBoundLabelLength(100);		
        this.contsIsBail.setBoundLabelUnderline(true);
        // isGenVoucher		
        this.isGenVoucher.setText(resHelper.getString("isGenVoucher.text"));
        // contsLoanType		
        this.contsLoanType.setBoundLabelText(resHelper.getString("contsLoanType.boundLabelText"));		
        this.contsLoanType.setBoundLabelLength(100);		
        this.contsLoanType.setBoundLabelUnderline(true);
        // btnReset		
        this.btnReset.setText(resHelper.getString("btnReset.text"));
        // kDLabelContainer1		
        this.kDLabelContainer1.setBoundLabelText(resHelper.getString("kDLabelContainer1.boundLabelText"));		
        this.kDLabelContainer1.setBoundLabelLength(100);		
        this.kDLabelContainer1.setBoundLabelUnderline(true);
        // isGD		
        this.isGD.setText(resHelper.getString("isGD.text"));
        // billType		
        this.billType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.BillTypeEnum").toArray());
        // number
        // contractNum
        // isPledge		
        this.isPledge.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());
        // isSameIndustry		
        this.isSameIndustry.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());
        // isBail		
        this.isBail.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.YesOrNoEnum").toArray());
        // loanType		
        this.loanType.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.LoanTypeEnum").toArray());
        // cbDataSource		
        this.cbDataSource.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.gl.cf.DataSouceEnum").toArray());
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
        this.setBounds(new Rectangle(10, 10, 840, 350));
        this.setLayout(null);
        contsBillType.setBounds(new Rectangle(5, 6, 270, 19));
        this.add(contsBillType, null);
        contsNumber.setBounds(new Rectangle(285, 6, 270, 19));
        this.add(contsNumber, null);
        contsContractNum.setBounds(new Rectangle(564, 6, 270, 19));
        this.add(contsContractNum, null);
        contsIsPledge.setBounds(new Rectangle(285, 28, 270, 19));
        this.add(contsIsPledge, null);
        contsIsSameIndustry.setBounds(new Rectangle(5, 28, 270, 19));
        this.add(contsIsSameIndustry, null);
        contsIsBail.setBounds(new Rectangle(564, 28, 270, 19));
        this.add(contsIsBail, null);
        isGenVoucher.setBounds(new Rectangle(7, 72, 270, 19));
        this.add(isGenVoucher, null);
        contsLoanType.setBounds(new Rectangle(5, 50, 270, 19));
        this.add(contsLoanType, null);
        btnReset.setBounds(new Rectangle(8, 130, 100, 21));
        this.add(btnReset, null);
        kDLabelContainer1.setBounds(new Rectangle(285, 50, 270, 19));
        this.add(kDLabelContainer1, null);
        isGD.setBounds(new Rectangle(285, 72, 140, 19));
        this.add(isGD, null);
        //contsBillType
        contsBillType.setBoundEditor(billType);
        //contsNumber
        contsNumber.setBoundEditor(number);
        //contsContractNum
        contsContractNum.setBoundEditor(contractNum);
        //contsIsPledge
        contsIsPledge.setBoundEditor(isPledge);
        //contsIsSameIndustry
        contsIsSameIndustry.setBoundEditor(isSameIndustry);
        //contsIsBail
        contsIsBail.setBoundEditor(isBail);
        //contsLoanType
        contsLoanType.setBoundEditor(loanType);
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(cbDataSource);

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
	    return "com.kingdee.eas.custom.gl.cf.app.ArcVoucherMgPlatformFilterUIHandler";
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
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.gl.cf.client", "ArcVoucherMgPlatformFilterUI");
    }




}