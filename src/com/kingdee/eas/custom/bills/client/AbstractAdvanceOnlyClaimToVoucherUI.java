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
public abstract class AbstractAdvanceOnlyClaimToVoucherUI extends CoreUIObject
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractAdvanceOnlyClaimToVoucherUI.class);
    protected ResourceBundleHelper resHelper = null;
    protected com.kingdee.bos.ctrl.swing.KDToolBar AdvanceOnlyClaimToVoucherUI_toolbar;
    protected com.kingdee.bos.ctrl.swing.KDLabel labCredit;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDCredit;
    protected com.kingdee.bos.ctrl.swing.KDLabel kDLabel1;
    protected com.kingdee.bos.ctrl.swing.KDLabel kDLabelDescription;
    protected com.kingdee.bos.ctrl.swing.KDButton creatPreVoucher;
    protected com.kingdee.bos.ctrl.swing.KDSeparator kDSeparator1;
    protected com.kingdee.bos.ctrl.swing.KDLabel kDLabelAllTitle;
    protected com.kingdee.bos.ctrl.swing.KDLabel kDLabelAuxiliary1;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDAuxiliary1;
    protected com.kingdee.bos.ctrl.swing.KDLabel kDLabelAuxiliary2;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDAuxiliary2;
    protected com.kingdee.bos.ctrl.swing.KDTextArea kDTextArea1;
    protected com.kingdee.bos.ctrl.swing.KDLabel lableAmount;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtReceiptAmount;
    protected com.kingdee.bos.ctrl.swing.KDCheckBox isAllReceipt;
    protected ActionCreatPreVoucher actionCreatPreVoucher = null;
    /**
     * output class constructor
     */
    public AbstractAdvanceOnlyClaimToVoucherUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractAdvanceOnlyClaimToVoucherUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        //actionCreatPreVoucher
        this.actionCreatPreVoucher = new ActionCreatPreVoucher(this);
        getActionManager().registerAction("actionCreatPreVoucher", actionCreatPreVoucher);
         this.actionCreatPreVoucher.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.toolBar = new com.kingdee.bos.ctrl.swing.KDToolBar();
        this.menuBar = new com.kingdee.bos.ctrl.swing.KDMenuBar();
        this.labCredit = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.kDCredit = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDLabel1 = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.kDLabelDescription = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.creatPreVoucher = new com.kingdee.bos.ctrl.swing.KDButton();
        this.kDSeparator1 = new com.kingdee.bos.ctrl.swing.KDSeparator();
        this.kDLabelAllTitle = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.kDLabelAuxiliary1 = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.kDAuxiliary1 = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDLabelAuxiliary2 = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.kDAuxiliary2 = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDTextArea1 = new com.kingdee.bos.ctrl.swing.KDTextArea();
        this.lableAmount = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.txtReceiptAmount = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.isAllReceipt = new com.kingdee.bos.ctrl.swing.KDCheckBox();
        this.setName("AdvanceOnlyClaimToVoucherUI");
        this.toolBar.setName("AdvanceOnlyClaimToVoucherUI_toolbar");
        this.menuBar.setName("AdvanceOnlyClaimToVoucherUI_menubar");
        this.labCredit.setName("labCredit");
        this.kDCredit.setName("kDCredit");
        this.kDLabel1.setName("kDLabel1");
        this.kDLabelDescription.setName("kDLabelDescription");
        this.creatPreVoucher.setName("creatPreVoucher");
        this.kDSeparator1.setName("kDSeparator1");
        this.kDLabelAllTitle.setName("kDLabelAllTitle");
        this.kDLabelAuxiliary1.setName("kDLabelAuxiliary1");
        this.kDAuxiliary1.setName("kDAuxiliary1");
        this.kDLabelAuxiliary2.setName("kDLabelAuxiliary2");
        this.kDAuxiliary2.setName("kDAuxiliary2");
        this.kDTextArea1.setName("kDTextArea1");
        this.lableAmount.setName("lableAmount");
        this.txtReceiptAmount.setName("txtReceiptAmount");
        this.isAllReceipt.setName("isAllReceipt");
        // AdvanceOnlyClaimToVoucherUI
        // AdvanceOnlyClaimToVoucherUI_toolbar
        // AdvanceOnlyClaimToVoucherUI_menubar
        // labCredit		
        this.labCredit.setText(resHelper.getString("labCredit.text"));
        // kDCredit
        // kDLabel1		
        this.kDLabel1.setText(resHelper.getString("kDLabel1.text"));
        // kDLabelDescription		
        this.kDLabelDescription.setText(resHelper.getString("kDLabelDescription.text"));
        // creatPreVoucher
        this.creatPreVoucher.setAction((IItemAction)ActionProxyFactory.getProxy(actionCreatPreVoucher, new Class[] { IItemAction.class }, getServiceContext()));		
        this.creatPreVoucher.setText(resHelper.getString("creatPreVoucher.text"));
        // kDSeparator1
        // kDLabelAllTitle		
        this.kDLabelAllTitle.setText(resHelper.getString("kDLabelAllTitle.text"));
        // kDLabelAuxiliary1		
        this.kDLabelAuxiliary1.setText(resHelper.getString("kDLabelAuxiliary1.text"));
        // kDAuxiliary1
        // kDLabelAuxiliary2		
        this.kDLabelAuxiliary2.setText(resHelper.getString("kDLabelAuxiliary2.text"));
        // kDAuxiliary2
        // kDTextArea1
        // lableAmount		
        this.lableAmount.setText(resHelper.getString("lableAmount.text"));
        // txtReceiptAmount
        // isAllReceipt		
        this.isAllReceipt.setText(resHelper.getString("isAllReceipt.text"));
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
        this.setBounds(new Rectangle(10, 10, 400, 300));
        this.setLayout(null);
        labCredit.setBounds(new Rectangle(32, 110, 100, 19));
        this.add(labCredit, null);
        kDCredit.setBounds(new Rectangle(92, 110, 262, 19));
        this.add(kDCredit, null);
        kDLabel1.setBounds(new Rectangle(32, 78, 233, 19));
        this.add(kDLabel1, null);
        kDLabelDescription.setBounds(new Rectangle(32, 220, 100, 19));
        this.add(kDLabelDescription, null);
        creatPreVoucher.setBounds(new Rectangle(136, 274, 128, 21));
        this.add(creatPreVoucher, null);
        kDSeparator1.setBounds(new Rectangle(1, 42, 399, 10));
        this.add(kDSeparator1, null);
        kDLabelAllTitle.setBounds(new Rectangle(7, 11, 192, 25));
        this.add(kDLabelAllTitle, null);
        kDLabelAuxiliary1.setBounds(new Rectangle(32, 142, 100, 19));
        this.add(kDLabelAuxiliary1, null);
        kDAuxiliary1.setBounds(new Rectangle(92, 142, 262, 19));
        this.add(kDAuxiliary1, null);
        kDLabelAuxiliary2.setBounds(new Rectangle(32, 174, 100, 19));
        this.add(kDLabelAuxiliary2, null);
        kDAuxiliary2.setBounds(new Rectangle(92, 174, 262, 19));
        this.add(kDAuxiliary2, null);
        kDTextArea1.setBounds(new Rectangle(92, 206, 262, 47));
        this.add(kDTextArea1, null);
        lableAmount.setBounds(new Rectangle(32, 51, 100, 19));
        this.add(lableAmount, null);
        txtReceiptAmount.setBounds(new Rectangle(94, 51, 168, 19));
        this.add(txtReceiptAmount, null);
        isAllReceipt.setBounds(new Rectangle(271, 53, 153, 19));
        this.add(isAllReceipt, null);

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
	    return "com.kingdee.eas.custom.bills.app.AdvanceOnlyClaimToVoucherUIHandler";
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
     * output actionCreatPreVoucher_actionPerformed method
     */
    public void actionCreatPreVoucher_actionPerformed(ActionEvent e) throws Exception
    {
    }
	public RequestContext prepareActionCreatPreVoucher(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionCreatPreVoucher() {
    	return false;
    }

    /**
     * output ActionCreatPreVoucher class
     */     
    protected class ActionCreatPreVoucher extends ItemAction {     
    
        public ActionCreatPreVoucher()
        {
            this(null);
        }

        public ActionCreatPreVoucher(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionCreatPreVoucher.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionCreatPreVoucher.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionCreatPreVoucher.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractAdvanceOnlyClaimToVoucherUI.this, "ActionCreatPreVoucher", "actionCreatPreVoucher_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "AdvanceOnlyClaimToVoucherUI");
    }




}