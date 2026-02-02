/**
 * output package name
 */
package com.kingdee.eas.custom.simplytools.vouchercheck.client;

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
public abstract class AbstractConfigs extends CoreUIObject
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractConfigs.class);
    protected ResourceBundleHelper resHelper = null;
    protected com.kingdee.bos.ctrl.swing.KDToolBar Configs_toolbar;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer labelCompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer labelPeriod;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer labelStatus;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox save;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox submit;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox audit;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox post;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnOK;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer3;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox company;
    protected com.kingdee.bos.ctrl.swing.KDTextField period;
    protected com.kingdee.bos.ctrl.swing.KDTextArea dbSrc;
    protected com.kingdee.bos.ctrl.swing.KDTextArea dbDest;
    protected com.kingdee.bos.ctrl.swing.KDTextArea result;
    /**
     * output class constructor
     */
    public AbstractConfigs() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractConfigs.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.toolBar = new com.kingdee.bos.ctrl.swing.KDToolBar();
        this.menuBar = new com.kingdee.bos.ctrl.swing.KDMenuBar();
        this.labelCompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.labelPeriod = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.labelStatus = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.save = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.submit = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.audit = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.post = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.btnOK = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.company = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.period = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.dbSrc = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.dbDest = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.result = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.setName("Configs");
        this.toolBar.setName("Configs_toolbar");
        this.menuBar.setName("Configs_menubar");
        this.labelCompany.setName("labelCompany");
        this.labelPeriod.setName("labelPeriod");
        this.labelStatus.setName("labelStatus");
        this.save.setName("save");
        this.submit.setName("submit");
        this.audit.setName("audit");
        this.post.setName("post");
        this.btnOK.setName("btnOK");
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.kDLabelContainer2.setName("kDLabelContainer2");
        this.kDLabelContainer3.setName("kDLabelContainer3");
        this.company.setName("company");
        this.period.setName("period");
        this.dbSrc.setName("dbSrc");
        this.dbDest.setName("dbDest");
        this.result.setName("result");
        // Configs
        // Configs_toolbar
        // Configs_menubar
        // labelCompany		
        this.labelCompany.setBoundLabelText(resHelper.getString("labelCompany.boundLabelText"));		
        this.labelCompany.setBoundLabelLength(100);		
        this.labelCompany.setBoundLabelUnderline(true);
        // labelPeriod		
        this.labelPeriod.setBoundLabelText(resHelper.getString("labelPeriod.boundLabelText"));		
        this.labelPeriod.setBoundLabelLength(100);		
        this.labelPeriod.setBoundLabelUnderline(true);
        // labelStatus		
        this.labelStatus.setBoundLabelText(resHelper.getString("labelStatus.boundLabelText"));		
        this.labelStatus.setBoundLabelLength(100);		
        this.labelStatus.setBoundLabelUnderline(true);
        // save		
        this.save.setText(resHelper.getString("save.text"));
        // submit		
        this.submit.setText(resHelper.getString("submit.text"));
        // audit		
        this.audit.setText(resHelper.getString("audit.text"));		
        this.audit.setToolTipText(resHelper.getString("audit.toolTipText"));
        // post		
        this.post.setText(resHelper.getString("post.text"));
        // btnOK		
        this.btnOK.setText(resHelper.getString("btnOK.text"));
        // kDLabelContainer1		
        this.kDLabelContainer1.setBoundLabelText(resHelper.getString("kDLabelContainer1.boundLabelText"));		
        this.kDLabelContainer1.setBoundLabelLength(100);		
        this.kDLabelContainer1.setBoundLabelUnderline(true);
        // kDLabelContainer2		
        this.kDLabelContainer2.setBoundLabelText(resHelper.getString("kDLabelContainer2.boundLabelText"));		
        this.kDLabelContainer2.setBoundLabelLength(100);		
        this.kDLabelContainer2.setBoundLabelUnderline(true);
        // kDLabelContainer3		
        this.kDLabelContainer3.setBoundLabelText(resHelper.getString("kDLabelContainer3.boundLabelText"));		
        this.kDLabelContainer3.setBoundLabelLength(100);		
        this.kDLabelContainer3.setBoundLabelUnderline(true);
        // company
        // period
        // dbSrc
        // dbDest
        // result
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
        this.setBounds(new Rectangle(10, 10, 1016, 600));
        this.setLayout(null);
        labelCompany.setBounds(new Rectangle(16, 10, 270, 19));
        this.add(labelCompany, null);
        labelPeriod.setBounds(new Rectangle(334, 10, 270, 19));
        this.add(labelPeriod, null);
        labelStatus.setBounds(new Rectangle(16, 32, 100, 19));
        this.add(labelStatus, null);
        save.setBounds(new Rectangle(116, 32, 80, 19));
        this.add(save, null);
        submit.setBounds(new Rectangle(211, 32, 80, 19));
        this.add(submit, null);
        audit.setBounds(new Rectangle(318, 32, 80, 19));
        this.add(audit, null);
        post.setBounds(new Rectangle(443, 32, 80, 19));
        this.add(post, null);
        btnOK.setBounds(new Rectangle(14, 201, 120, 19));
        this.add(btnOK, null);
        kDLabelContainer1.setBounds(new Rectangle(15, 54, 270, 140));
        this.add(kDLabelContainer1, null);
        kDLabelContainer2.setBounds(new Rectangle(318, 54, 270, 140));
        this.add(kDLabelContainer2, null);
        kDLabelContainer3.setBounds(new Rectangle(15, 236, 577, 301));
        this.add(kDLabelContainer3, null);
        //labelCompany
        labelCompany.setBoundEditor(company);
        //labelPeriod
        labelPeriod.setBoundEditor(period);
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(dbSrc);
        //kDLabelContainer2
        kDLabelContainer2.setBoundEditor(dbDest);
        //kDLabelContainer3
        kDLabelContainer3.setBoundEditor(result);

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
	    return "com.kingdee.eas.custom.simplytools.vouchercheck.app.ConfigsHandler";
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
        return new MetaDataPK("com.kingdee.eas.custom.simplytools.vouchercheck.client", "Configs");
    }




}