/**
 * output package name
 */
package com.kingdee.eas.custom.basedata.client;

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
public abstract class AbstractPrefabricatedCertMappingFilterUI extends com.kingdee.eas.scm.common.client.SCMBillFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractPrefabricatedCertMappingFilterUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer tempName;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer bizTypeStr;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtEvent;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtContractNumber;
    /**
     * output class constructor
     */
    public AbstractPrefabricatedCertMappingFilterUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractPrefabricatedCertMappingFilterUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.tempName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.bizTypeStr = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtEvent = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtContractNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.tempName.setName("tempName");
        this.bizTypeStr.setName("bizTypeStr");
        this.txtEvent.setName("txtEvent");
        this.txtContractNumber.setName("txtContractNumber");
        // CustomerQueryPanel
        // tempName		
        this.tempName.setBoundLabelText(resHelper.getString("tempName.boundLabelText"));		
        this.tempName.setBoundLabelLength(100);		
        this.tempName.setBoundLabelUnderline(true);		
        this.tempName.setToolTipText(resHelper.getString("tempName.toolTipText"));
        // bizTypeStr		
        this.bizTypeStr.setBoundLabelText(resHelper.getString("bizTypeStr.boundLabelText"));		
        this.bizTypeStr.setBoundLabelLength(100);		
        this.bizTypeStr.setBoundLabelUnderline(true);		
        this.bizTypeStr.setToolTipText(resHelper.getString("bizTypeStr.toolTipText"));
        // txtEvent		
        this.txtEvent.setToolTipText(resHelper.getString("txtEvent.toolTipText"));
        // txtContractNumber		
        this.txtContractNumber.setToolTipText(resHelper.getString("txtContractNumber.toolTipText"));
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
        tempName.setBounds(new Rectangle(15, 14, 270, 19));
        this.add(tempName, new KDLayout.Constraints(15, 14, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        bizTypeStr.setBounds(new Rectangle(313, 14, 270, 19));
        this.add(bizTypeStr, new KDLayout.Constraints(313, 14, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        //tempName
        tempName.setBoundEditor(txtEvent);
        //bizTypeStr
        bizTypeStr.setBoundEditor(txtContractNumber);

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
	    return "com.kingdee.eas.custom.basedata.app.PrefabricatedCertMappingFilterUIHandler";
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
        return new MetaDataPK("com.kingdee.eas.custom.basedata.client", "PrefabricatedCertMappingFilterUI");
    }




}