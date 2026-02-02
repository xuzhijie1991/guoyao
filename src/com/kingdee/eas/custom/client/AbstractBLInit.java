/**
 * output package name
 */
package com.kingdee.eas.custom.client;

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
public abstract class AbstractBLInit extends com.kingdee.eas.framework.client.CoreUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractBLInit.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.swing.KDButton btnSelectHead;
    protected com.kingdee.bos.ctrl.swing.KDButton btnImpHead;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer3;
    protected com.kingdee.bos.ctrl.swing.KDButton btnSelectEntry;
    protected com.kingdee.bos.ctrl.swing.KDButton btnSelectAssEntry;
    protected com.kingdee.bos.ctrl.swing.KDButton btnImpEntry;
    protected com.kingdee.bos.ctrl.swing.KDButton btnImpAssEntry;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer4;
    protected com.kingdee.bos.ctrl.swing.KDButton btnSelectHead2;
    protected com.kingdee.bos.ctrl.swing.KDButton btnCalculateTax;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer5;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtHead;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtEntry;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtAssEntry;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtHead2;
    protected ActionSelectHead actionSelectHead = null;
    protected ActionSelectEntry actionSelectEntry = null;
    protected ActionSelectAssEntry actionSelectAssEntry = null;
    protected ActionImpHead actionImpHead = null;
    protected ActionImpEntry actionImpEntry = null;
    protected ActionImpAssEntry actionImpAssEntry = null;
    protected ActionSelectHead2 actionSelectHead2 = null;
    protected ActionImpTax actionImpTax = null;
    /**
     * output class constructor
     */
    public AbstractBLInit() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractBLInit.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        //actionSelectHead
        this.actionSelectHead = new ActionSelectHead(this);
        getActionManager().registerAction("actionSelectHead", actionSelectHead);
         this.actionSelectHead.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionSelectEntry
        this.actionSelectEntry = new ActionSelectEntry(this);
        getActionManager().registerAction("actionSelectEntry", actionSelectEntry);
         this.actionSelectEntry.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionSelectAssEntry
        this.actionSelectAssEntry = new ActionSelectAssEntry(this);
        getActionManager().registerAction("actionSelectAssEntry", actionSelectAssEntry);
         this.actionSelectAssEntry.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionImpHead
        this.actionImpHead = new ActionImpHead(this);
        getActionManager().registerAction("actionImpHead", actionImpHead);
         this.actionImpHead.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionImpEntry
        this.actionImpEntry = new ActionImpEntry(this);
        getActionManager().registerAction("actionImpEntry", actionImpEntry);
         this.actionImpEntry.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionImpAssEntry
        this.actionImpAssEntry = new ActionImpAssEntry(this);
        getActionManager().registerAction("actionImpAssEntry", actionImpAssEntry);
         this.actionImpAssEntry.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionSelectHead2
        this.actionSelectHead2 = new ActionSelectHead2(this);
        getActionManager().registerAction("actionSelectHead2", actionSelectHead2);
         this.actionSelectHead2.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionImpTax
        this.actionImpTax = new ActionImpTax(this);
        getActionManager().registerAction("actionImpTax", actionImpTax);
         this.actionImpTax.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.btnSelectHead = new com.kingdee.bos.ctrl.swing.KDButton();
        this.btnImpHead = new com.kingdee.bos.ctrl.swing.KDButton();
        this.kDLabelContainer2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.btnSelectEntry = new com.kingdee.bos.ctrl.swing.KDButton();
        this.btnSelectAssEntry = new com.kingdee.bos.ctrl.swing.KDButton();
        this.btnImpEntry = new com.kingdee.bos.ctrl.swing.KDButton();
        this.btnImpAssEntry = new com.kingdee.bos.ctrl.swing.KDButton();
        this.kDLabelContainer4 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.btnSelectHead2 = new com.kingdee.bos.ctrl.swing.KDButton();
        this.btnCalculateTax = new com.kingdee.bos.ctrl.swing.KDButton();
        this.kDLabelContainer5 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.txtHead = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtEntry = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtAssEntry = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtHead2 = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.btnSelectHead.setName("btnSelectHead");
        this.btnImpHead.setName("btnImpHead");
        this.kDLabelContainer2.setName("kDLabelContainer2");
        this.kDLabelContainer3.setName("kDLabelContainer3");
        this.btnSelectEntry.setName("btnSelectEntry");
        this.btnSelectAssEntry.setName("btnSelectAssEntry");
        this.btnImpEntry.setName("btnImpEntry");
        this.btnImpAssEntry.setName("btnImpAssEntry");
        this.kDLabelContainer4.setName("kDLabelContainer4");
        this.btnSelectHead2.setName("btnSelectHead2");
        this.btnCalculateTax.setName("btnCalculateTax");
        this.kDLabelContainer5.setName("kDLabelContainer5");
        this.txtHead.setName("txtHead");
        this.txtEntry.setName("txtEntry");
        this.txtAssEntry.setName("txtAssEntry");
        this.txtHead2.setName("txtHead2");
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
        // kDLabelContainer1		
        this.kDLabelContainer1.setBoundLabelText(resHelper.getString("kDLabelContainer1.boundLabelText"));		
        this.kDLabelContainer1.setBoundLabelLength(100);
        // btnSelectHead
        this.btnSelectHead.setAction((IItemAction)ActionProxyFactory.getProxy(actionSelectHead, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnSelectHead.setText(resHelper.getString("btnSelectHead.text"));
        // btnImpHead
        this.btnImpHead.setAction((IItemAction)ActionProxyFactory.getProxy(actionImpHead, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnImpHead.setText(resHelper.getString("btnImpHead.text"));
        // kDLabelContainer2		
        this.kDLabelContainer2.setBoundLabelText(resHelper.getString("kDLabelContainer2.boundLabelText"));		
        this.kDLabelContainer2.setBoundLabelLength(100);
        // kDLabelContainer3		
        this.kDLabelContainer3.setBoundLabelText(resHelper.getString("kDLabelContainer3.boundLabelText"));		
        this.kDLabelContainer3.setBoundLabelLength(100);
        // btnSelectEntry
        this.btnSelectEntry.setAction((IItemAction)ActionProxyFactory.getProxy(actionSelectEntry, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnSelectEntry.setText(resHelper.getString("btnSelectEntry.text"));
        // btnSelectAssEntry
        this.btnSelectAssEntry.setAction((IItemAction)ActionProxyFactory.getProxy(actionSelectAssEntry, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnSelectAssEntry.setText(resHelper.getString("btnSelectAssEntry.text"));
        // btnImpEntry
        this.btnImpEntry.setAction((IItemAction)ActionProxyFactory.getProxy(actionImpEntry, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnImpEntry.setText(resHelper.getString("btnImpEntry.text"));
        // btnImpAssEntry
        this.btnImpAssEntry.setAction((IItemAction)ActionProxyFactory.getProxy(actionImpAssEntry, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnImpAssEntry.setText(resHelper.getString("btnImpAssEntry.text"));
        // kDLabelContainer4		
        this.kDLabelContainer4.setBoundLabelText(resHelper.getString("kDLabelContainer4.boundLabelText"));		
        this.kDLabelContainer4.setBoundLabelLength(100);
        // btnSelectHead2
        this.btnSelectHead2.setAction((IItemAction)ActionProxyFactory.getProxy(actionSelectHead2, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnSelectHead2.setText(resHelper.getString("btnSelectHead2.text"));
        // btnCalculateTax
        this.btnCalculateTax.setAction((IItemAction)ActionProxyFactory.getProxy(actionImpTax, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnCalculateTax.setText(resHelper.getString("btnCalculateTax.text"));
        // kDLabelContainer5		
        this.kDLabelContainer5.setBoundLabelText(resHelper.getString("kDLabelContainer5.boundLabelText"));
        // txtHead
        // txtEntry
        // txtAssEntry
        // txtHead2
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
        this.setBounds(new Rectangle(10, 10, 1013, 629));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(10, 10, 1013, 629));
        kDLabelContainer1.setBounds(new Rectangle(22, 46, 564, 19));
        this.add(kDLabelContainer1, new KDLayout.Constraints(22, 46, 564, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnSelectHead.setBounds(new Rectangle(633, 46, 150, 21));
        this.add(btnSelectHead, new KDLayout.Constraints(633, 46, 150, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnImpHead.setBounds(new Rectangle(825, 46, 150, 21));
        this.add(btnImpHead, new KDLayout.Constraints(825, 46, 150, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer2.setBounds(new Rectangle(22, 85, 564, 19));
        this.add(kDLabelContainer2, new KDLayout.Constraints(22, 85, 564, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer3.setBounds(new Rectangle(22, 124, 567, 19));
        this.add(kDLabelContainer3, new KDLayout.Constraints(22, 124, 567, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnSelectEntry.setBounds(new Rectangle(633, 85, 150, 21));
        this.add(btnSelectEntry, new KDLayout.Constraints(633, 85, 150, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnSelectAssEntry.setBounds(new Rectangle(633, 124, 150, 21));
        this.add(btnSelectAssEntry, new KDLayout.Constraints(633, 124, 150, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnImpEntry.setBounds(new Rectangle(825, 85, 150, 21));
        this.add(btnImpEntry, new KDLayout.Constraints(825, 85, 150, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        btnImpAssEntry.setBounds(new Rectangle(825, 124, 150, 21));
        this.add(btnImpAssEntry, new KDLayout.Constraints(825, 124, 150, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer4.setBounds(new Rectangle(21, 168, 569, 19));
        this.add(kDLabelContainer4, new KDLayout.Constraints(21, 168, 569, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnSelectHead2.setBounds(new Rectangle(633, 165, 149, 21));
        this.add(btnSelectHead2, new KDLayout.Constraints(633, 165, 149, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnCalculateTax.setBounds(new Rectangle(826, 165, 145, 21));
        this.add(btnCalculateTax, new KDLayout.Constraints(826, 165, 145, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer5.setBounds(new Rectangle(25, 13, 563, 19));
        this.add(kDLabelContainer5, new KDLayout.Constraints(25, 13, 563, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(txtHead);
        //kDLabelContainer2
        kDLabelContainer2.setBoundEditor(txtEntry);
        //kDLabelContainer3
        kDLabelContainer3.setBoundEditor(txtAssEntry);
        //kDLabelContainer4
        kDLabelContainer4.setBoundEditor(txtHead2);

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
	    return "com.kingdee.eas.custom.app.BLInitHandler";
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
     * output actionSelectHead_actionPerformed method
     */
    public void actionSelectHead_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionSelectEntry_actionPerformed method
     */
    public void actionSelectEntry_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionSelectAssEntry_actionPerformed method
     */
    public void actionSelectAssEntry_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionImpHead_actionPerformed method
     */
    public void actionImpHead_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionImpEntry_actionPerformed method
     */
    public void actionImpEntry_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionImpAssEntry_actionPerformed method
     */
    public void actionImpAssEntry_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionSelectHead2_actionPerformed method
     */
    public void actionSelectHead2_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionImpTax_actionPerformed method
     */
    public void actionImpTax_actionPerformed(ActionEvent e) throws Exception
    {
    }
	public RequestContext prepareActionSelectHead(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionSelectHead() {
    	return false;
    }
	public RequestContext prepareActionSelectEntry(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionSelectEntry() {
    	return false;
    }
	public RequestContext prepareActionSelectAssEntry(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionSelectAssEntry() {
    	return false;
    }
	public RequestContext prepareActionImpHead(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionImpHead() {
    	return false;
    }
	public RequestContext prepareActionImpEntry(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionImpEntry() {
    	return false;
    }
	public RequestContext prepareActionImpAssEntry(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionImpAssEntry() {
    	return false;
    }
	public RequestContext prepareActionSelectHead2(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionSelectHead2() {
    	return false;
    }
	public RequestContext prepareActionImpTax(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionImpTax() {
    	return false;
    }

    /**
     * output ActionSelectHead class
     */     
    protected class ActionSelectHead extends ItemAction {     
    
        public ActionSelectHead()
        {
            this(null);
        }

        public ActionSelectHead(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionSelectHead.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSelectHead.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSelectHead.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractBLInit.this, "ActionSelectHead", "actionSelectHead_actionPerformed", e);
        }
    }

    /**
     * output ActionSelectEntry class
     */     
    protected class ActionSelectEntry extends ItemAction {     
    
        public ActionSelectEntry()
        {
            this(null);
        }

        public ActionSelectEntry(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionSelectEntry.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSelectEntry.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSelectEntry.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractBLInit.this, "ActionSelectEntry", "actionSelectEntry_actionPerformed", e);
        }
    }

    /**
     * output ActionSelectAssEntry class
     */     
    protected class ActionSelectAssEntry extends ItemAction {     
    
        public ActionSelectAssEntry()
        {
            this(null);
        }

        public ActionSelectAssEntry(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionSelectAssEntry.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSelectAssEntry.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSelectAssEntry.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractBLInit.this, "ActionSelectAssEntry", "actionSelectAssEntry_actionPerformed", e);
        }
    }

    /**
     * output ActionImpHead class
     */     
    protected class ActionImpHead extends ItemAction {     
    
        public ActionImpHead()
        {
            this(null);
        }

        public ActionImpHead(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionImpHead.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImpHead.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImpHead.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractBLInit.this, "ActionImpHead", "actionImpHead_actionPerformed", e);
        }
    }

    /**
     * output ActionImpEntry class
     */     
    protected class ActionImpEntry extends ItemAction {     
    
        public ActionImpEntry()
        {
            this(null);
        }

        public ActionImpEntry(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionImpEntry.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImpEntry.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImpEntry.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractBLInit.this, "ActionImpEntry", "actionImpEntry_actionPerformed", e);
        }
    }

    /**
     * output ActionImpAssEntry class
     */     
    protected class ActionImpAssEntry extends ItemAction {     
    
        public ActionImpAssEntry()
        {
            this(null);
        }

        public ActionImpAssEntry(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionImpAssEntry.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImpAssEntry.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImpAssEntry.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractBLInit.this, "ActionImpAssEntry", "actionImpAssEntry_actionPerformed", e);
        }
    }

    /**
     * output ActionSelectHead2 class
     */     
    protected class ActionSelectHead2 extends ItemAction {     
    
        public ActionSelectHead2()
        {
            this(null);
        }

        public ActionSelectHead2(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionSelectHead2.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSelectHead2.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSelectHead2.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractBLInit.this, "ActionSelectHead2", "actionSelectHead2_actionPerformed", e);
        }
    }

    /**
     * output ActionImpTax class
     */     
    protected class ActionImpTax extends ItemAction {     
    
        public ActionImpTax()
        {
            this(null);
        }

        public ActionImpTax(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionImpTax.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImpTax.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImpTax.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractBLInit.this, "ActionImpTax", "actionImpTax_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.client", "BLInit");
    }




}