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
public abstract class AbstractBankAccountEditUI extends com.kingdee.eas.framework.client.EditUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractBankAccountEditUI.class);
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer1;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer3;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer kDLabelContainer4;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteleAccount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteleNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteasBankAccount;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer conteasBankNumber;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbankSimpleName;
    protected com.kingdee.bos.ctrl.swing.KDLabel kDLabel1;
    protected com.kingdee.bos.ctrl.swing.KDLabel kDLabel2;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contBanktxt;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contcompany;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contaccountView;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contbank;
    protected com.kingdee.bos.ctrl.swing.KDLabelContainer contsettlement;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox kDBizPromptBox1;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel1;
    protected com.kingdee.bos.ctrl.swing.KDPanel kDPanel2;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox txtName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtSimpleName;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox txtDescription;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteleAccount;
    protected com.kingdee.bos.ctrl.swing.KDTextField txteleNumber;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmteasBankAccount;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmteasBankNumber;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtbankSimpleName;
    protected com.kingdee.bos.ctrl.swing.KDTextField txtBanktxt;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtcompany;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtaccountView;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtbank;
    protected com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox prmtsettlement;
    protected com.kingdee.eas.custom.basedata.BankAccountInfo editData = null;
    /**
     * output class constructor
     */
    public AbstractBankAccountEditUI() throws Exception
    {
        super();
        this.defaultObjectName = "editData";
        jbInit();
        
        initUIP();
    }

    /**
     * output jbInit method
     */
    private void jbInit() throws Exception
    {
        this.resHelper = new ResourceBundleHelper(AbstractBankAccountEditUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.kDLabelContainer1 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer2 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer3 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabelContainer4 = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteleAccount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteleNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteasBankAccount = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.conteasBankNumber = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbankSimpleName = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDLabel1 = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.kDLabel2 = new com.kingdee.bos.ctrl.swing.KDLabel();
        this.contBanktxt = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contcompany = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contaccountView = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contbank = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.contsettlement = new com.kingdee.bos.ctrl.swing.KDLabelContainer();
        this.kDBizPromptBox1 = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDPanel1 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.kDPanel2 = new com.kingdee.bos.ctrl.swing.KDPanel();
        this.txtNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtName = new com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox();
        this.txtSimpleName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtDescription = new com.kingdee.bos.ctrl.extendcontrols.KDBizMultiLangBox();
        this.txteleAccount = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txteleNumber = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmteasBankAccount = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmteasBankNumber = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.txtbankSimpleName = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.txtBanktxt = new com.kingdee.bos.ctrl.swing.KDTextField();
        this.prmtcompany = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtaccountView = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtbank = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.prmtsettlement = new com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox();
        this.kDLabelContainer1.setName("kDLabelContainer1");
        this.kDLabelContainer2.setName("kDLabelContainer2");
        this.kDLabelContainer3.setName("kDLabelContainer3");
        this.kDLabelContainer4.setName("kDLabelContainer4");
        this.conteleAccount.setName("conteleAccount");
        this.conteleNumber.setName("conteleNumber");
        this.conteasBankAccount.setName("conteasBankAccount");
        this.conteasBankNumber.setName("conteasBankNumber");
        this.contbankSimpleName.setName("contbankSimpleName");
        this.kDLabel1.setName("kDLabel1");
        this.kDLabel2.setName("kDLabel2");
        this.contBanktxt.setName("contBanktxt");
        this.contcompany.setName("contcompany");
        this.contaccountView.setName("contaccountView");
        this.contbank.setName("contbank");
        this.contsettlement.setName("contsettlement");
        this.kDBizPromptBox1.setName("kDBizPromptBox1");
        this.kDPanel1.setName("kDPanel1");
        this.kDPanel2.setName("kDPanel2");
        this.txtNumber.setName("txtNumber");
        this.txtName.setName("txtName");
        this.txtSimpleName.setName("txtSimpleName");
        this.txtDescription.setName("txtDescription");
        this.txteleAccount.setName("txteleAccount");
        this.txteleNumber.setName("txteleNumber");
        this.prmteasBankAccount.setName("prmteasBankAccount");
        this.prmteasBankNumber.setName("prmteasBankNumber");
        this.txtbankSimpleName.setName("txtbankSimpleName");
        this.txtBanktxt.setName("txtBanktxt");
        this.prmtcompany.setName("prmtcompany");
        this.prmtaccountView.setName("prmtaccountView");
        this.prmtbank.setName("prmtbank");
        this.prmtsettlement.setName("prmtsettlement");
        // CoreUI		
        this.btnSave.setVisible(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemPrint.setVisible(false);		
        this.menuItemPrintPreview.setVisible(false);
        // kDLabelContainer1		
        this.kDLabelContainer1.setBoundLabelText(resHelper.getString("kDLabelContainer1.boundLabelText"));		
        this.kDLabelContainer1.setBoundLabelLength(100);		
        this.kDLabelContainer1.setBoundLabelUnderline(true);		
        this.kDLabelContainer1.setVisible(false);
        // kDLabelContainer2		
        this.kDLabelContainer2.setBoundLabelText(resHelper.getString("kDLabelContainer2.boundLabelText"));		
        this.kDLabelContainer2.setBoundLabelLength(100);		
        this.kDLabelContainer2.setBoundLabelUnderline(true);		
        this.kDLabelContainer2.setVisible(false);
        // kDLabelContainer3		
        this.kDLabelContainer3.setBoundLabelText(resHelper.getString("kDLabelContainer3.boundLabelText"));		
        this.kDLabelContainer3.setBoundLabelLength(100);		
        this.kDLabelContainer3.setBoundLabelUnderline(true);		
        this.kDLabelContainer3.setVisible(false);
        // kDLabelContainer4		
        this.kDLabelContainer4.setBoundLabelText(resHelper.getString("kDLabelContainer4.boundLabelText"));		
        this.kDLabelContainer4.setBoundLabelLength(100);		
        this.kDLabelContainer4.setBoundLabelUnderline(true);		
        this.kDLabelContainer4.setBoundLabelAlignment(7);		
        this.kDLabelContainer4.setVisible(false);
        // conteleAccount		
        this.conteleAccount.setBoundLabelText(resHelper.getString("conteleAccount.boundLabelText"));		
        this.conteleAccount.setBoundLabelLength(100);		
        this.conteleAccount.setBoundLabelUnderline(true);		
        this.conteleAccount.setVisible(true);
        // conteleNumber		
        this.conteleNumber.setBoundLabelText(resHelper.getString("conteleNumber.boundLabelText"));		
        this.conteleNumber.setBoundLabelLength(100);		
        this.conteleNumber.setBoundLabelUnderline(true);		
        this.conteleNumber.setVisible(true);
        // conteasBankAccount		
        this.conteasBankAccount.setBoundLabelText(resHelper.getString("conteasBankAccount.boundLabelText"));		
        this.conteasBankAccount.setBoundLabelLength(100);		
        this.conteasBankAccount.setBoundLabelUnderline(true);		
        this.conteasBankAccount.setVisible(false);
        // conteasBankNumber		
        this.conteasBankNumber.setBoundLabelText(resHelper.getString("conteasBankNumber.boundLabelText"));		
        this.conteasBankNumber.setBoundLabelLength(100);		
        this.conteasBankNumber.setBoundLabelUnderline(true);		
        this.conteasBankNumber.setVisible(false);
        // contbankSimpleName		
        this.contbankSimpleName.setBoundLabelText(resHelper.getString("contbankSimpleName.boundLabelText"));		
        this.contbankSimpleName.setBoundLabelLength(100);		
        this.contbankSimpleName.setBoundLabelUnderline(true);		
        this.contbankSimpleName.setVisible(true);
        // kDLabel1		
        this.kDLabel1.setText(resHelper.getString("kDLabel1.text"));		
        this.kDLabel1.setFont(resHelper.getFont("kDLabel1.font"));
        // kDLabel2		
        this.kDLabel2.setText(resHelper.getString("kDLabel2.text"));		
        this.kDLabel2.setFont(resHelper.getFont("kDLabel2.font"));
        // contBanktxt		
        this.contBanktxt.setBoundLabelText(resHelper.getString("contBanktxt.boundLabelText"));		
        this.contBanktxt.setBoundLabelLength(100);		
        this.contBanktxt.setBoundLabelUnderline(true);		
        this.contBanktxt.setVisible(true);
        // contcompany		
        this.contcompany.setBoundLabelText(resHelper.getString("contcompany.boundLabelText"));		
        this.contcompany.setBoundLabelLength(100);		
        this.contcompany.setBoundLabelUnderline(true);		
        this.contcompany.setVisible(true);
        // contaccountView		
        this.contaccountView.setBoundLabelText(resHelper.getString("contaccountView.boundLabelText"));		
        this.contaccountView.setBoundLabelLength(100);		
        this.contaccountView.setBoundLabelUnderline(true);		
        this.contaccountView.setVisible(true);
        // contbank		
        this.contbank.setBoundLabelText(resHelper.getString("contbank.boundLabelText"));		
        this.contbank.setBoundLabelLength(100);		
        this.contbank.setBoundLabelUnderline(true);		
        this.contbank.setVisible(true);
        // contsettlement		
        this.contsettlement.setBoundLabelText(resHelper.getString("contsettlement.boundLabelText"));		
        this.contsettlement.setBoundLabelLength(100);		
        this.contsettlement.setBoundLabelUnderline(true);		
        this.contsettlement.setVisible(true);
        // kDBizPromptBox1		
        this.kDBizPromptBox1.setEnabled(false);		
        this.kDBizPromptBox1.setVisible(false);
        // kDPanel1		
        this.kDPanel1.setBorder(BorderFactory.createLineBorder(Color.black));
        // kDPanel2		
        this.kDPanel2.setBorder(BorderFactory.createLineBorder(Color.black));
        // txtNumber		
        this.txtNumber.setMaxLength(80);
        // txtName
        // txtSimpleName		
        this.txtSimpleName.setMaxLength(80);
        // txtDescription
        // txteleAccount		
        this.txteleAccount.setVisible(true);		
        this.txteleAccount.setHorizontalAlignment(2);		
        this.txteleAccount.setMaxLength(255);		
        this.txteleAccount.setRequired(false);		
        this.txteleAccount.setEnabled(false);
        // txteleNumber		
        this.txteleNumber.setVisible(true);		
        this.txteleNumber.setHorizontalAlignment(2);		
        this.txteleNumber.setMaxLength(255);		
        this.txteleNumber.setRequired(false);		
        this.txteleNumber.setEnabled(false);
        // prmteasBankAccount		
        this.prmteasBankAccount.setQueryInfo("com.kingdee.eas.basedata.assistant.app.AccountBankQuery");		
        this.prmteasBankAccount.setVisible(true);		
        this.prmteasBankAccount.setEditable(true);		
        this.prmteasBankAccount.setDisplayFormat("$name$");		
        this.prmteasBankAccount.setEditFormat("$number$");		
        this.prmteasBankAccount.setCommitFormat("$number$");		
        this.prmteasBankAccount.setRequired(false);
        // prmteasBankNumber		
        this.prmteasBankNumber.setQueryInfo("com.kingdee.eas.basedata.master.auxacct.app.F7GeneralAsstActTypeQuery");		
        this.prmteasBankNumber.setVisible(true);		
        this.prmteasBankNumber.setEditable(true);		
        this.prmteasBankNumber.setDisplayFormat("$name$");		
        this.prmteasBankNumber.setEditFormat("$number$");		
        this.prmteasBankNumber.setCommitFormat("$number$");		
        this.prmteasBankNumber.setRequired(false);
        // txtbankSimpleName		
        this.txtbankSimpleName.setVisible(true);		
        this.txtbankSimpleName.setHorizontalAlignment(2);		
        this.txtbankSimpleName.setMaxLength(255);		
        this.txtbankSimpleName.setRequired(false);
        // txtBanktxt		
        this.txtBanktxt.setVisible(true);		
        this.txtBanktxt.setHorizontalAlignment(2);		
        this.txtBanktxt.setMaxLength(255);		
        this.txtBanktxt.setRequired(false);		
        this.txtBanktxt.setEnabled(false);
        // prmtcompany		
        this.prmtcompany.setQueryInfo("com.kingdee.eas.basedata.org.app.CompanyOrgUnitQuery");		
        this.prmtcompany.setVisible(true);		
        this.prmtcompany.setEditable(true);		
        this.prmtcompany.setDisplayFormat("$number$");		
        this.prmtcompany.setEditFormat("$number$");		
        this.prmtcompany.setCommitFormat("$number$");		
        this.prmtcompany.setRequired(false);		
        this.prmtcompany.setEnabled(false);
        this.prmtcompany.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    prmtcompany_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // prmtaccountView		
        this.prmtaccountView.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");		
        this.prmtaccountView.setVisible(true);		
        this.prmtaccountView.setEditable(true);		
        this.prmtaccountView.setDisplayFormat("$name$");		
        this.prmtaccountView.setEditFormat("$number$");		
        this.prmtaccountView.setCommitFormat("$number$");		
        this.prmtaccountView.setRequired(false);
        this.prmtaccountView.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    prmtaccountView_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        // prmtbank		
        this.prmtbank.setQueryInfo("com.kingdee.eas.basedata.assistant.app.BankQuery");		
        this.prmtbank.setVisible(true);		
        this.prmtbank.setEditable(true);		
        this.prmtbank.setDisplayFormat("$name$");		
        this.prmtbank.setEditFormat("$number$");		
        this.prmtbank.setCommitFormat("$number$");		
        this.prmtbank.setRequired(false);
        // prmtsettlement		
        this.prmtsettlement.setQueryInfo("com.kingdee.eas.custom.basedata.app.PayFundQuery");		
        this.prmtsettlement.setVisible(true);		
        this.prmtsettlement.setEditable(true);		
        this.prmtsettlement.setDisplayFormat("$name$");		
        this.prmtsettlement.setEditFormat("$number$");		
        this.prmtsettlement.setCommitFormat("$number$");		
        this.prmtsettlement.setRequired(false);
        this.prmtsettlement.addDataChangeListener(new com.kingdee.bos.ctrl.swing.event.DataChangeListener() {
            public void dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) {
                try {
                    prmtsettlement_dataChanged(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });
        this.setFocusTraversalPolicy(new com.kingdee.bos.ui.UIFocusTraversalPolicy(new java.awt.Component[] {txteleAccount,txteleNumber,prmteasBankAccount,prmteasBankNumber,txtbankSimpleName,txtBanktxt,prmtcompany,prmtaccountView,prmtbank,prmtsettlement}));
        this.setFocusCycleRoot(true);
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
        this.setBounds(new Rectangle(0, 0, 935, 285));
        this.setLayout(null);
        kDLabelContainer1.setBounds(new Rectangle(99, 335, 270, 19));
        this.add(kDLabelContainer1, null);
        kDLabelContainer2.setBounds(new Rectangle(48, 247, 270, 19));
        this.add(kDLabelContainer2, null);
        kDLabelContainer3.setBounds(new Rectangle(100, 375, 270, 19));
        this.add(kDLabelContainer3, null);
        kDLabelContainer4.setBounds(new Rectangle(100, 412, 270, 19));
        this.add(kDLabelContainer4, null);
        conteleAccount.setBounds(new Rectangle(32, 94, 270, 19));
        this.add(conteleAccount, null);
        conteleNumber.setBounds(new Rectangle(337, 94, 270, 19));
        this.add(conteleNumber, null);
        conteasBankAccount.setBounds(new Rectangle(31, 214, 270, 19));
        this.add(conteasBankAccount, null);
        conteasBankNumber.setBounds(new Rectangle(336, 214, 270, 19));
        this.add(conteasBankNumber, null);
        contbankSimpleName.setBounds(new Rectangle(642, 180, 270, 19));
        this.add(contbankSimpleName, null);
        kDLabel1.setBounds(new Rectangle(27, 20, 100, 19));
        this.add(kDLabel1, null);
        kDLabel2.setBounds(new Rectangle(29, 139, 100, 19));
        this.add(kDLabel2, null);
        contBanktxt.setBounds(new Rectangle(337, 61, 270, 19));
        this.add(contBanktxt, null);
        contcompany.setBounds(new Rectangle(643, 61, 270, 19));
        this.add(contcompany, null);
        contaccountView.setBounds(new Rectangle(31, 180, 270, 19));
        this.add(contaccountView, null);
        contbank.setBounds(new Rectangle(336, 180, 270, 19));
        this.add(contbank, null);
        contsettlement.setBounds(new Rectangle(32, 61, 270, 19));
        this.add(contsettlement, null);
        kDBizPromptBox1.setBounds(new Rectangle(457, 237, 170, 19));
        this.add(kDBizPromptBox1, null);
        kDPanel1.setBounds(new Rectangle(27, 45, 890, 82));
        this.add(kDPanel1, null);
        kDPanel2.setBounds(new Rectangle(27, 166, 890, 82));
        this.add(kDPanel2, null);
        //kDLabelContainer1
        kDLabelContainer1.setBoundEditor(txtNumber);
        //kDLabelContainer2
        kDLabelContainer2.setBoundEditor(txtName);
        //kDLabelContainer3
        kDLabelContainer3.setBoundEditor(txtSimpleName);
        //kDLabelContainer4
        kDLabelContainer4.setBoundEditor(txtDescription);
        //conteleAccount
        conteleAccount.setBoundEditor(txteleAccount);
        //conteleNumber
        conteleNumber.setBoundEditor(txteleNumber);
        //conteasBankAccount
        conteasBankAccount.setBoundEditor(prmteasBankAccount);
        //conteasBankNumber
        conteasBankNumber.setBoundEditor(prmteasBankNumber);
        //contbankSimpleName
        contbankSimpleName.setBoundEditor(txtbankSimpleName);
        //contBanktxt
        contBanktxt.setBoundEditor(txtBanktxt);
        //contcompany
        contcompany.setBoundEditor(prmtcompany);
        //contaccountView
        contaccountView.setBoundEditor(prmtaccountView);
        //contbank
        contbank.setBoundEditor(prmtbank);
        //contsettlement
        contsettlement.setBoundEditor(prmtsettlement);
        kDPanel1.setLayout(null);        kDPanel2.setLayout(null);
    }


    /**
     * output initUIMenuBarLayout method
     */
    public void initUIMenuBarLayout()
    {
        this.menuBar.add(menuFile);
        this.menuBar.add(menuEdit);
        this.menuBar.add(MenuService);
        this.menuBar.add(menuView);
        this.menuBar.add(menuBiz);
        this.menuBar.add(menuTool);
        this.menuBar.add(menuHelp);
        //menuFile
        menuFile.add(menuItemAddNew);
        menuFile.add(kDSeparator1);
        menuFile.add(menuItemCloudFeed);
        menuFile.add(menuItemSave);
        menuFile.add(menuItemCloudScreen);
        menuFile.add(menuItemSubmit);
        menuFile.add(menuItemCloudShare);
        menuFile.add(menuSubmitOption);
        menuFile.add(kdSeparatorFWFile1);
        menuFile.add(rMenuItemSubmit);
        menuFile.add(rMenuItemSubmitAndAddNew);
        menuFile.add(rMenuItemSubmitAndPrint);
        menuFile.add(separatorFile1);
        menuFile.add(MenuItemAttachment);
        menuFile.add(kDSeparator2);
        menuFile.add(menuItemPageSetup);
        menuFile.add(menuItemPrint);
        menuFile.add(menuItemPrintPreview);
        menuFile.add(kDSeparator3);
        menuFile.add(menuItemExitCurrent);
        //menuSubmitOption
        menuSubmitOption.add(chkMenuItemSubmitAndAddNew);
        menuSubmitOption.add(chkMenuItemSubmitAndPrint);
        //menuEdit
        menuEdit.add(menuItemCopy);
        menuEdit.add(menuItemEdit);
        menuEdit.add(menuItemRemove);
        menuEdit.add(kDSeparator4);
        menuEdit.add(menuItemReset);
        //MenuService
        MenuService.add(MenuItemKnowStore);
        MenuService.add(MenuItemAnwser);
        MenuService.add(SepratorService);
        MenuService.add(MenuItemRemoteAssist);
        //menuView
        menuView.add(menuItemFirst);
        menuView.add(menuItemPre);
        menuView.add(menuItemNext);
        menuView.add(menuItemLast);
        //menuBiz
        menuBiz.add(menuItemCancelCancel);
        menuBiz.add(menuItemCancel);
        //menuTool
        menuTool.add(menuItemMsgFormat);
        menuTool.add(menuItemSendMessage);
        menuTool.add(menuItemCalculator);
        menuTool.add(menuItemToolBarCustom);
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
        this.toolBar.add(btnAddNew);
        this.toolBar.add(btnCloud);
        this.toolBar.add(btnEdit);
        this.toolBar.add(btnXunTong);
        this.toolBar.add(btnReset);
        this.toolBar.add(kDSeparatorCloud);
        this.toolBar.add(btnSave);
        this.toolBar.add(btnSubmit);
        this.toolBar.add(btnCopy);
        this.toolBar.add(btnRemove);
        this.toolBar.add(btnAttachment);
        this.toolBar.add(separatorFW1);
        this.toolBar.add(btnPageSetup);
        this.toolBar.add(btnPrint);
        this.toolBar.add(btnPrintPreview);
        this.toolBar.add(separatorFW2);
        this.toolBar.add(btnFirst);
        this.toolBar.add(btnPre);
        this.toolBar.add(btnNext);
        this.toolBar.add(btnLast);
        this.toolBar.add(separatorFW3);
        this.toolBar.add(btnCancelCancel);
        this.toolBar.add(btnCancel);


    }

	//Regiester control's property binding.
	private void registerBindings(){
		dataBinder.registerBinding("accountBank", com.kingdee.eas.basedata.assistant.AccountBankInfo.class, this.kDBizPromptBox1, "data");
		dataBinder.registerBinding("number", String.class, this.txtNumber, "text");
		dataBinder.registerBinding("name", String.class, this.txtName, "_multiLangItem");
		dataBinder.registerBinding("simpleName", String.class, this.txtSimpleName, "text");
		dataBinder.registerBinding("description", String.class, this.txtDescription, "_multiLangItem");
		dataBinder.registerBinding("eleAccount", String.class, this.txteleAccount, "text");
		dataBinder.registerBinding("eleNumber", String.class, this.txteleNumber, "text");
		dataBinder.registerBinding("easBankAccount", com.kingdee.eas.basedata.assistant.AccountBankInfo.class, this.prmteasBankAccount, "data");
		dataBinder.registerBinding("easBankNumber", com.kingdee.eas.basedata.master.cssp.CustomerInfo.class, this.prmteasBankNumber, "data");
		dataBinder.registerBinding("bankSimpleName", String.class, this.txtbankSimpleName, "text");
		dataBinder.registerBinding("Banktxt", String.class, this.txtBanktxt, "text");
		dataBinder.registerBinding("company", com.kingdee.eas.basedata.org.CompanyOrgUnitInfo.class, this.prmtcompany, "data");
		dataBinder.registerBinding("accountView", com.kingdee.eas.basedata.master.account.AccountViewInfo.class, this.prmtaccountView, "data");
		dataBinder.registerBinding("bank", com.kingdee.eas.basedata.assistant.BankInfo.class, this.prmtbank, "data");
		dataBinder.registerBinding("settlement", com.kingdee.eas.custom.basedata.PayFundInfo.class, this.prmtsettlement, "data");		
	}
	//Regiester UI State
	private void registerUIState(){
	        getActionManager().registerUIState(STATUS_ADDNEW, this.txtName, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_ADDNEW, this.txtDescription, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_ADDNEW, this.txtNumber, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_ADDNEW, this.txtSimpleName, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_EDIT, this.txtName, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_EDIT, this.txtDescription, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_EDIT, this.txtNumber, ActionStateConst.ENABLED);
	        getActionManager().registerUIState(STATUS_EDIT, this.txtSimpleName, ActionStateConst.ENABLED);					 	        		
	        getActionManager().registerUIState(STATUS_VIEW, this.txtName, ActionStateConst.DISABLED);					 	        		
	        getActionManager().registerUIState(STATUS_VIEW, this.txtDescription, ActionStateConst.DISABLED);					 	        		
	        getActionManager().registerUIState(STATUS_VIEW, this.txtNumber, ActionStateConst.DISABLED);					 	        		
	        getActionManager().registerUIState(STATUS_VIEW, this.txtSimpleName, ActionStateConst.DISABLED);		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.basedata.app.BankAccountEditUIHandler";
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
     * output onShow method
     */
    public void onShow() throws Exception
    {
        super.onShow();
        this.txteleAccount.requestFocusInWindow();
    }

	
	

    /**
     * output setDataObject method
     */
    public void setDataObject(IObjectValue dataObject)
    {
        IObjectValue ov = dataObject;        	    	
        super.setDataObject(ov);
        this.editData = (com.kingdee.eas.custom.basedata.BankAccountInfo)ov;
    }
    protected void removeByPK(IObjectPK pk) throws Exception {
    	IObjectValue editData = this.editData;
    	super.removeByPK(pk);
    	recycleNumberByOrg(editData,"NONE",editData.getString("number"));
    }
    
    protected void recycleNumberByOrg(IObjectValue editData,String orgType,String number) {
        if (!StringUtils.isEmpty(number))
        {
            try {
            	String companyID = null;            
            	com.kingdee.eas.base.codingrule.ICodingRuleManager iCodingRuleManager = com.kingdee.eas.base.codingrule.CodingRuleManagerFactory.getRemoteInstance();
				if(!com.kingdee.util.StringUtils.isEmpty(orgType) && !"NONE".equalsIgnoreCase(orgType) && com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit(com.kingdee.eas.basedata.org.OrgType.getEnum(orgType))!=null) {
					companyID =com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit(com.kingdee.eas.basedata.org.OrgType.getEnum(orgType)).getString("id");
				}
				else if (com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit() != null) {
					companyID = ((com.kingdee.eas.basedata.org.OrgUnitInfo)com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit()).getString("id");
            	}				
				if (!StringUtils.isEmpty(companyID) && iCodingRuleManager.isExist(editData, companyID) && iCodingRuleManager.isUseIntermitNumber(editData, companyID)) {
					iCodingRuleManager.recycleNumber(editData,companyID,number);					
				}
            }
            catch (Exception e)
            {
                handUIException(e);
            }
        }
    }
    protected void setAutoNumberByOrg(String orgType) {
    	if (editData == null) return;
		if (editData.getNumber() == null) {
            try {
            	String companyID = null;
				if(!com.kingdee.util.StringUtils.isEmpty(orgType) && !"NONE".equalsIgnoreCase(orgType) && com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit(com.kingdee.eas.basedata.org.OrgType.getEnum(orgType))!=null) {
					companyID = com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit(com.kingdee.eas.basedata.org.OrgType.getEnum(orgType)).getString("id");
				}
				else if (com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit() != null) {
					companyID = ((com.kingdee.eas.basedata.org.OrgUnitInfo)com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentOrgUnit()).getString("id");
            	}
				com.kingdee.eas.base.codingrule.ICodingRuleManager iCodingRuleManager = com.kingdee.eas.base.codingrule.CodingRuleManagerFactory.getRemoteInstance();
		        if (iCodingRuleManager.isExist(editData, companyID)) {
		            if (iCodingRuleManager.isAddView(editData, companyID)) {
		            	editData.setNumber(iCodingRuleManager.getNumber(editData,companyID));
		            }
	                txtNumber.setEnabled(false);
		        }
            }
            catch (Exception e) {
                handUIException(e);
                this.oldData = editData;
                com.kingdee.eas.util.SysUtil.abort();
            } 
        } 
        else {
            if (editData.getNumber().trim().length() > 0) {
                txtNumber.setText(editData.getNumber());
            }
        }
    }

    /**
     * output loadFields method
     */
    public void loadFields()
    {
        		setAutoNumberByOrg("NONE");
        dataBinder.loadFields();
    }
		protected void setOrgF7(KDBizPromptBox f7,com.kingdee.eas.basedata.org.OrgType orgType) throws Exception
		{
			com.kingdee.eas.basedata.org.client.f7.NewOrgUnitFilterInfoProducer oufip = new com.kingdee.eas.basedata.org.client.f7.NewOrgUnitFilterInfoProducer(orgType);
			oufip.getModel().setIsCUFilter(true);
			f7.setFilterInfoProducer(oufip);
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
		getValidateHelper().registerBindProperty("accountBank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("number", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("name", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("simpleName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("description", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("eleAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("eleNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("easBankAccount", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("easBankNumber", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bankSimpleName", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("Banktxt", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("company", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("accountView", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("bank", ValidateHelper.ON_SAVE);    
		getValidateHelper().registerBindProperty("settlement", ValidateHelper.ON_SAVE);    		
	}



    /**
     * output setOprtState method
     */
    public void setOprtState(String oprtType)
    {
        super.setOprtState(oprtType);
        if (STATUS_ADDNEW.equals(this.oprtState)) {
		            this.txtName.setEnabled(true);
		            this.txtDescription.setEnabled(true);
		            this.txtNumber.setEnabled(true);
		            this.txtSimpleName.setEnabled(true);
        } else if (STATUS_EDIT.equals(this.oprtState)) {
		            this.txtName.setEnabled(true);
		            this.txtDescription.setEnabled(true);
		            this.txtNumber.setEnabled(true);
		            this.txtSimpleName.setEnabled(true);
        } else if (STATUS_VIEW.equals(this.oprtState)) {
		            this.txtName.setEnabled(false);
		            this.txtDescription.setEnabled(false);
		            this.txtNumber.setEnabled(false);
		            this.txtSimpleName.setEnabled(false);
        }
    }

    /**
     * output prmtcompany_dataChanged method
     */
    protected void prmtcompany_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output prmtaccountView_dataChanged method
     */
    protected void prmtaccountView_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output prmtsettlement_dataChanged method
     */
    protected void prmtsettlement_dataChanged(com.kingdee.bos.ctrl.swing.event.DataChangeEvent e) throws Exception
    {
    }

    /**
     * output getSelectors method
     */
    public SelectorItemCollection getSelectors()
    {
        SelectorItemCollection sic = new SelectorItemCollection();
		String selectorAll = System.getProperty("selector.all");
		if(StringUtils.isEmpty(selectorAll)){
			selectorAll = "true";
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("accountBank.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("accountBank.id"));
        	sic.add(new SelectorItemInfo("accountBank.number"));
        	sic.add(new SelectorItemInfo("accountBank.name"));
		}
        sic.add(new SelectorItemInfo("number"));
        sic.add(new SelectorItemInfo("name"));
        sic.add(new SelectorItemInfo("simpleName"));
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("eleAccount"));
        sic.add(new SelectorItemInfo("eleNumber"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("easBankAccount.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("easBankAccount.id"));
        	sic.add(new SelectorItemInfo("easBankAccount.number"));
        	sic.add(new SelectorItemInfo("easBankAccount.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("easBankNumber.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("easBankNumber.id"));
        	sic.add(new SelectorItemInfo("easBankNumber.number"));
        	sic.add(new SelectorItemInfo("easBankNumber.name"));
		}
        sic.add(new SelectorItemInfo("bankSimpleName"));
        sic.add(new SelectorItemInfo("Banktxt"));
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("company.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("company.id"));
        	sic.add(new SelectorItemInfo("company.number"));
        	sic.add(new SelectorItemInfo("company.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("accountView.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("accountView.id"));
        	sic.add(new SelectorItemInfo("accountView.number"));
        	sic.add(new SelectorItemInfo("accountView.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("bank.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("bank.id"));
        	sic.add(new SelectorItemInfo("bank.number"));
        	sic.add(new SelectorItemInfo("bank.name"));
		}
		if(selectorAll.equalsIgnoreCase("true"))
		{
			sic.add(new SelectorItemInfo("settlement.*"));
		}
		else{
        	sic.add(new SelectorItemInfo("settlement.id"));
        	sic.add(new SelectorItemInfo("settlement.number"));
        	sic.add(new SelectorItemInfo("settlement.name"));
		}
        return sic;
    }        

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.basedata.client", "BankAccountEditUI");
    }

    /**
     * output getEditUIName method
     */
    protected String getEditUIName()
    {
        return com.kingdee.eas.custom.basedata.client.BankAccountEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.basedata.BankAccountFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.basedata.BankAccountInfo objectValue = new com.kingdee.eas.custom.basedata.BankAccountInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));		
        return objectValue;
    }



    /**
     * output getDetailTable method
     */
    protected KDTable getDetailTable() {        
        return null;
	}
    /**
     * output applyDefaultValue method
     */
    protected void applyDefaultValue(IObjectValue vo) {        
    }        
	protected void setFieldsNull(com.kingdee.bos.dao.AbstractObjectValue arg0) {
		super.setFieldsNull(arg0);
		arg0.put("number",null);
	}

}