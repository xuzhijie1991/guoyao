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
public abstract class AbstractContractFilterUI extends com.kingdee.eas.scm.common.client.SCMBillFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractContractFilterUI.class);
    protected com.kingdee.bos.ctrl.swing.KDCheckBox stratcontract;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox contracting;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox stopcontract;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox endcontact;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contStartDate;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contCompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizType;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBizNumber;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox exportProject;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox isNoStart;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contractPacket;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer tenOrSup;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox NoExportProject;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.swing.KDSeparator kDSeparator1;
    protected com.kingdee.bos.ctrl.swing.KDSeparator kDSeparator2;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker dateStart;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtCompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtBizType;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtBizNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtContractPacket;
    protected com.kingdee.bos.ctrl.swing.KDTextField prmtTenOrSup;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker dateEnd;
    /**
     * output class constructor
     */
    public AbstractContractFilterUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractContractFilterUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.stratcontract = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contracting = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.stopcontract = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.endcontact = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contStartDate = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contCompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizType = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contBizNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.exportProject = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.isNoStart = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.contractPacket = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.tenOrSup = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.NoExportProject = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDSeparator1 = new com.kingdee.bos.ctrl.swing.KDSeparator();
        this.kDSeparator2 = new com.kingdee.bos.ctrl.swing.KDSeparator();
        this.dateStart = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.prmtCompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtBizType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtBizNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtContractPacket = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtTenOrSup = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.dateEnd = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.stratcontract.setName("stratcontract");
        this.contracting.setName("contracting");
        this.stopcontract.setName("stopcontract");
        this.endcontact.setName("endcontact");
        this.contStartDate.setName("contStartDate");
        this.contCompany.setName("contCompany");
        this.contBizType.setName("contBizType");
        this.contBizNumber.setName("contBizNumber");
        this.exportProject.setName("exportProject");
        this.isNoStart.setName("isNoStart");
        this.contractPacket.setName("contractPacket");
        this.tenOrSup.setName("tenOrSup");
        this.NoExportProject.setName("NoExportProject");
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.kDSeparator1.setName("kDSeparator1");
        this.kDSeparator2.setName("kDSeparator2");
        this.dateStart.setName("dateStart");
        this.prmtCompany.setName("prmtCompany");
        this.prmtBizType.setName("prmtBizType");
        this.txtBizNumber.setName("txtBizNumber");
        this.prmtContractPacket.setName("prmtContractPacket");
        this.prmtTenOrSup.setName("prmtTenOrSup");
        this.dateEnd.setName("dateEnd");
        // CustomerQueryPanel
        // stratcontract		
        this.stratcontract.setText(resHelper.getString("stratcontract.text"));
        // contracting		
        this.contracting.setText(resHelper.getString("contracting.text"));
        // stopcontract		
        this.stopcontract.setText(resHelper.getString("stopcontract.text"));
        // endcontact		
        this.endcontact.setText(resHelper.getString("endcontact.text"));
        this.endcontact.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    endcontact_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // contStartDate		
        this.contStartDate.setBoundLabelText(resHelper.getString("contStartDate.boundLabelText"));		
        this.contStartDate.setBoundLabelLength(100);		
        this.contStartDate.setBoundLabelUnderline(true);
        // contCompany		
        this.contCompany.setBoundLabelText(resHelper.getString("contCompany.boundLabelText"));		
        this.contCompany.setBoundLabelLength(100);		
        this.contCompany.setBoundLabelUnderline(true);
        // contBizType		
        this.contBizType.setBoundLabelText(resHelper.getString("contBizType.boundLabelText"));		
        this.contBizType.setBoundLabelLength(100);		
        this.contBizType.setBoundLabelUnderline(true);
        // contBizNumber		
        this.contBizNumber.setBoundLabelText(resHelper.getString("contBizNumber.boundLabelText"));		
        this.contBizNumber.setBoundLabelLength(100);		
        this.contBizNumber.setBoundLabelUnderline(true);
        // exportProject		
        this.exportProject.setText(resHelper.getString("exportProject.text"));
        // isNoStart		
        this.isNoStart.setText(resHelper.getString("isNoStart.text"));
        // contractPacket		
        this.contractPacket.setBoundLabelText(resHelper.getString("contractPacket.boundLabelText"));		
        this.contractPacket.setBoundLabelLength(100);		
        this.contractPacket.setBoundLabelUnderline(true);
        // tenOrSup		
        this.tenOrSup.setBoundLabelText(resHelper.getString("tenOrSup.boundLabelText"));		
        this.tenOrSup.setBoundLabelLength(100);		
        this.tenOrSup.setBoundLabelUnderline(true);
        // NoExportProject		
        this.NoExportProject.setText(resHelper.getString("NoExportProject.text"));
        // kDLabelContainer1		
        this.kDLabelContainer1.setBoundLabelText(resHelper.getString("kDLabelContainer1.boundLabelText"));		
        this.kDLabelContainer1.setBoundLabelLength(100);		
        this.kDLabelContainer1.setBoundLabelUnderline(true);
        // kDSeparator1
        // kDSeparator2
        // dateStart
        // prmtCompany		
        this.prmtCompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtCompany.setCommitFormat("$number$");		
        this.prmtCompany.setDisplayFormat("$number$");		
        this.prmtCompany.setEditFormat("$number$");
        // prmtBizType		
        this.prmtBizType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");		
        this.prmtBizType.setEditFormat("$number$");		
        this.prmtBizType.setCommitFormat("$number$");		
        this.prmtBizType.setDisplayFormat("$name$");
        // txtBizNumber
        // prmtContractPacket		
        this.prmtContractPacket.setQueryInfo("com.kingdee.eas.custom.bills.app.ContractPackageQuery");		
        this.prmtContractPacket.setEditFormat("$assetBundleName$");		
        this.prmtContractPacket.setDisplayFormat("$assetBundleName$");		
        this.prmtContractPacket.setCommitFormat("$assetBundleName$");
        // prmtTenOrSup
        // dateEnd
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
        stratcontract.setBounds(new Rectangle(24, 114, 135, 19));
        this.add(stratcontract, new KDLayout.Constraints(24, 114, 135, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contracting.setBounds(new Rectangle(186, 162, 122, 19));
        this.add(contracting, new KDLayout.Constraints(186, 162, 122, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        stopcontract.setBounds(new Rectangle(24, 162, 128, 19));
        this.add(stopcontract, new KDLayout.Constraints(24, 162, 128, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        endcontact.setBounds(new Rectangle(205, 231, 93, 19));
        this.add(endcontact, new KDLayout.Constraints(205, 231, 93, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contStartDate.setBounds(new Rectangle(24, 58, 147, 19));
        this.add(contStartDate, new KDLayout.Constraints(24, 58, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contCompany.setBounds(new Rectangle(24, 34, 147, 19));
        this.add(contCompany, new KDLayout.Constraints(24, 34, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        contBizType.setBounds(new Rectangle(186, 34, 147, 19));
        this.add(contBizType, new KDLayout.Constraints(186, 34, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contBizNumber.setBounds(new Rectangle(24, 10, 147, 19));
        this.add(contBizNumber, new KDLayout.Constraints(24, 10, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        exportProject.setBounds(new Rectangle(24, 137, 155, 19));
        this.add(exportProject, new KDLayout.Constraints(24, 137, 155, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        isNoStart.setBounds(new Rectangle(186, 114, 140, 19));
        this.add(isNoStart, new KDLayout.Constraints(186, 114, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        contractPacket.setBounds(new Rectangle(186, 11, 147, 19));
        this.add(contractPacket, new KDLayout.Constraints(186, 11, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        tenOrSup.setBounds(new Rectangle(24, 82, 147, 19));
        this.add(tenOrSup, new KDLayout.Constraints(24, 82, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        NoExportProject.setBounds(new Rectangle(186, 137, 140, 19));
        this.add(NoExportProject, new KDLayout.Constraints(186, 137, 140, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer1.setBounds(new Rectangle(186, 58, 147, 19));
        this.add(kDLabelContainer1, new KDLayout.Constraints(186, 58, 147, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDSeparator1.setBounds(new Rectangle(-4, 108, 358, 10));
        this.add(kDSeparator1, new KDLayout.Constraints(-4, 108, 358, 10, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDSeparator2.setBounds(new Rectangle(-5, 189, 358, 10));
        this.add(kDSeparator2, new KDLayout.Constraints(-5, 189, 358, 10, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //contStartDate
        contStartDate.setBoundEditor(dateStart);
        //contCompany
        contCompany.setBoundEditor(prmtCompany);
        //contBizType
        contBizType.setBoundEditor(prmtBizType);
        //contBizNumber
        contBizNumber.setBoundEditor(txtBizNumber);
        //contractPacket
        contractPacket.setBoundEditor(prmtContractPacket);
        //tenOrSup
        tenOrSup.setBoundEditor(prmtTenOrSup);
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(dateEnd);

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
	    return "com.kingdee.eas.custom.businessbills.app.ContractFilterUIHandler";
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
     * output endcontact_actionPerformed method
     */
    protected void endcontact_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }


    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "ContractFilterUI");
    }




}