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
public abstract class AbstractIncomeBookInternalReport extends com.kingdee.eas.framework.client.CoreUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractIncomeBookInternalReport.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable tblMain;
    protected com.kingdee.bos.ctrl.swing.KDButton searchBtn;
    protected com.kingdee.bos.ctrl.swing.KDButtonGroup kDButtonGroup1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer3;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer4;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer5;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer6;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer7;
    protected com.kingdee.bos.ctrl.swing.KDButton btnPre;
    protected com.kingdee.bos.ctrl.swing.KDButton btnNext;
    protected com.kingdee.bos.ctrl.swing.KDTextField currentPageDisplay;
    protected com.kingdee.bos.ctrl.swing.KDButton btnExportAll;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox tenantType;
    protected com.kingdee.bos.ctrl.swing.KDComboBox income;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox tenant;
    protected com.kingdee.bos.ctrl.swing.KDTextField tenantContract;
    protected com.kingdee.bos.ctrl.swing.KDTextField department;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker rentStart;
    protected com.kingdee.bos.ctrl.swing.KDDatePicker rentEnd;
    protected ActionBtu actionBtu = null;
    protected ActionPrePage actionPrePage = null;
    protected ActionNextPage actionNextPage = null;
    protected ActionExportAll actionExportAll = null;
    /**
     * output class constructor
     */
    public AbstractIncomeBookInternalReport() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractIncomeBookInternalReport.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        //actionBtu
        this.actionBtu = new ActionBtu(this);
        getActionManager().registerAction("actionBtu", actionBtu);
         this.actionBtu.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionPrePage
        this.actionPrePage = new ActionPrePage(this);
        getActionManager().registerAction("actionPrePage", actionPrePage);
         this.actionPrePage.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionNextPage
        this.actionNextPage = new ActionNextPage(this);
        getActionManager().registerAction("actionNextPage", actionNextPage);
         this.actionNextPage.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionExportAll
        this.actionExportAll = new ActionExportAll(this);
        getActionManager().registerAction("actionExportAll", actionExportAll);
         this.actionExportAll.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.tblMain = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.searchBtn = new com.kingdee.bos.ctrl.swing.KDButton();
        this.kDButtonGroup1 = new com.kingdee.bos.ctrl.swing.KDButtonGroup();
        this.kDLabelContainer2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer4 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer5 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer6 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer7 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.btnPre = new com.kingdee.bos.ctrl.swing.KDButton();
        this.btnNext = new com.kingdee.bos.ctrl.swing.KDButton();
        this.currentPageDisplay = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.btnExportAll = new com.kingdee.bos.ctrl.swing.KDButton();
        this.tenantType = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.income = new com.kingdee.bos.ctrl.swing.KDComboBox();
        this.tenant = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.tenantContract = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.department = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.rentStart = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.rentEnd = new com.kingdee.bos.ctrl.swing.KDDatePicker();
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.tblMain.setName("tblMain");
        this.searchBtn.setName("searchBtn");
        this.kDLabelContainer2.setName("kDLabelContainer2");
        this.kDLabelContainer3.setName("kDLabelContainer3");
        this.kDLabelContainer4.setName("kDLabelContainer4");
        this.kDLabelContainer5.setName("kDLabelContainer5");
        this.kDLabelContainer6.setName("kDLabelContainer6");
        this.kDLabelContainer7.setName("kDLabelContainer7");
        this.btnPre.setName("btnPre");
        this.btnNext.setName("btnNext");
        this.currentPageDisplay.setName("currentPageDisplay");
        this.btnExportAll.setName("btnExportAll");
        this.tenantType.setName("tenantType");
        this.income.setName("income");
        this.tenant.setName("tenant");
        this.tenantContract.setName("tenantContract");
        this.department.setName("department");
        this.rentStart.setName("rentStart");
        this.rentEnd.setName("rentEnd");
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
        // tblMain

        

        // searchBtn
        this.searchBtn.setAction((IItemAction)ActionProxyFactory.getProxy(actionBtu, new Class[] { IItemAction.class }, getServiceContext()));		
        this.searchBtn.setText(resHelper.getString("searchBtn.text"));
        // kDButtonGroup1
        // kDLabelContainer2		
        this.kDLabelContainer2.setBoundLabelText(resHelper.getString("kDLabelContainer2.boundLabelText"));
        // kDLabelContainer3		
        this.kDLabelContainer3.setBoundLabelText(resHelper.getString("kDLabelContainer3.boundLabelText"));
        // kDLabelContainer4		
        this.kDLabelContainer4.setBoundLabelText(resHelper.getString("kDLabelContainer4.boundLabelText"));
        // kDLabelContainer5		
        this.kDLabelContainer5.setBoundLabelText(resHelper.getString("kDLabelContainer5.boundLabelText"));
        // kDLabelContainer6		
        this.kDLabelContainer6.setBoundLabelText(resHelper.getString("kDLabelContainer6.boundLabelText"));		
        this.kDLabelContainer6.setRequestFocusEnabled(false);
        // kDLabelContainer7		
        this.kDLabelContainer7.setBoundLabelText(resHelper.getString("kDLabelContainer7.boundLabelText"));
        // btnPre
        this.btnPre.setAction((IItemAction)ActionProxyFactory.getProxy(actionPrePage, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnPre.setText(resHelper.getString("btnPre.text"));
        // btnNext
        this.btnNext.setAction((IItemAction)ActionProxyFactory.getProxy(actionNextPage, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnNext.setText(resHelper.getString("btnNext.text"));
        // currentPageDisplay		
        this.currentPageDisplay.setEditable(false);
        // btnExportAll
        this.btnExportAll.setAction((IItemAction)ActionProxyFactory.getProxy(actionExportAll, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnExportAll.setText(resHelper.getString("btnExportAll.text"));
        // tenantType		
        this.tenantType.setQueryInfo("com.kingdee.eas.custom.basedata.app.TenBizTypeQuery");
        // income		
        this.income.addItems(resHelper.getArray("income.items"));
        this.income.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    income_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // tenant		
        this.tenant.setQueryInfo("com.kingdee.eas.basedata.master.cssp.app.CustomerInfoQuery");
        // tenantContract
        // department
        // rentStart
        // rentEnd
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
        kDLabelContainer1.setBounds(new Rectangle(23, 21, 270, 19));
        this.add(kDLabelContainer1, new KDLayout.Constraints(23, 21, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        tblMain.setBounds(new Rectangle(28, 131, 968, 488));
        this.add(tblMain, new KDLayout.Constraints(28, 131, 968, 488, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));
        searchBtn.setBounds(new Rectangle(360, 90, 94, 21));
        this.add(searchBtn, new KDLayout.Constraints(360, 90, 94, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer2.setBounds(new Rectangle(22, 57, 270, 19));
        this.add(kDLabelContainer2, new KDLayout.Constraints(22, 57, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer3.setBounds(new Rectangle(360, 21, 270, 19));
        this.add(kDLabelContainer3, new KDLayout.Constraints(360, 21, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer4.setBounds(new Rectangle(355, 55, 270, 19));
        this.add(kDLabelContainer4, new KDLayout.Constraints(355, 55, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        kDLabelContainer5.setBounds(new Rectangle(710, 19, 270, 19));
        this.add(kDLabelContainer5, new KDLayout.Constraints(710, 19, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer6.setBounds(new Rectangle(714, 52, 270, 19));
        this.add(kDLabelContainer6, new KDLayout.Constraints(714, 52, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        kDLabelContainer7.setBounds(new Rectangle(21, 92, 270, 19));
        this.add(kDLabelContainer7, new KDLayout.Constraints(21, 92, 270, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnPre.setBounds(new Rectangle(607, 93, 73, 21));
        this.add(btnPre, new KDLayout.Constraints(607, 93, 73, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnNext.setBounds(new Rectangle(906, 93, 73, 21));
        this.add(btnNext, new KDLayout.Constraints(906, 93, 73, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT));
        currentPageDisplay.setBounds(new Rectangle(708, 93, 170, 19));
        this.add(currentPageDisplay, new KDLayout.Constraints(708, 93, 170, 19, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        btnExportAll.setBounds(new Rectangle(474, 90, 102, 21));
        this.add(btnExportAll, new KDLayout.Constraints(474, 90, 102, 21, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT_SCALE | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(tenantType);
        //kDLabelContainer2
        kDLabelContainer2.setBoundEditor(income);
        //kDLabelContainer3
        kDLabelContainer3.setBoundEditor(tenant);
        //kDLabelContainer4
        kDLabelContainer4.setBoundEditor(tenantContract);
        //kDLabelContainer5
        kDLabelContainer5.setBoundEditor(department);
        //kDLabelContainer6
        kDLabelContainer6.setBoundEditor(rentStart);
        //kDLabelContainer7
        kDLabelContainer7.setBoundEditor(rentEnd);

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
	    return "com.kingdee.eas.custom.app.IncomeBookInternalReportHandler";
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
     * output income_actionPerformed method
     */
    protected void income_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    	

    /**
     * output actionBtu_actionPerformed method
     */
    public void actionBtu_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionPrePage_actionPerformed method
     */
    public void actionPrePage_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionNextPage_actionPerformed method
     */
    public void actionNextPage_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionExportAll_actionPerformed method
     */
    public void actionExportAll_actionPerformed(ActionEvent e) throws Exception
    {
    }
	public RequestContext prepareActionBtu(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionBtu() {
    	return false;
    }
	public RequestContext prepareActionPrePage(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionPrePage() {
    	return false;
    }
	public RequestContext prepareActionNextPage(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionNextPage() {
    	return false;
    }
	public RequestContext prepareActionExportAll(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionExportAll() {
    	return false;
    }

    /**
     * output ActionBtu class
     */     
    protected class ActionBtu extends ItemAction {     
    
        public ActionBtu()
        {
            this(null);
        }

        public ActionBtu(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionBtu.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBtu.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBtu.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractIncomeBookInternalReport.this, "ActionBtu", "actionBtu_actionPerformed", e);
        }
    }

    /**
     * output ActionPrePage class
     */     
    protected class ActionPrePage extends ItemAction {     
    
        public ActionPrePage()
        {
            this(null);
        }

        public ActionPrePage(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionPrePage.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionPrePage.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionPrePage.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractIncomeBookInternalReport.this, "ActionPrePage", "actionPrePage_actionPerformed", e);
        }
    }

    /**
     * output ActionNextPage class
     */     
    protected class ActionNextPage extends ItemAction {     
    
        public ActionNextPage()
        {
            this(null);
        }

        public ActionNextPage(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionNextPage.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionNextPage.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionNextPage.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractIncomeBookInternalReport.this, "ActionNextPage", "actionNextPage_actionPerformed", e);
        }
    }

    /**
     * output ActionExportAll class
     */     
    protected class ActionExportAll extends ItemAction {     
    
        public ActionExportAll()
        {
            this(null);
        }

        public ActionExportAll(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionExportAll.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionExportAll.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionExportAll.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractIncomeBookInternalReport.this, "ActionExportAll", "actionExportAll_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.client", "IncomeBookInternalReport");
    }




}