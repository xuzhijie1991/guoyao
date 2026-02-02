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
public abstract class AbstractIncomeSummaryUpdateUI extends CoreUIObject
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractIncomeSummaryUpdateUI.class);
    protected ResourceBundleHelper resHelper = null;
    protected com.kingdee.bos.ctrl.swing.KDToolBar IncomeSummaryUpdateUI_toolbar;
    protected com.kingdee.bos.ctrl.kdf.table.KDTable kDTable1;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDAddRow;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDDelRow;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDDisUpdate;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDStartInterest;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDImport;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton exprotModel;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDSumUpdate;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDEndInterest;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDSummaryImport;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton kDSummaryExportModel;
    /**
     * output class constructor
     */
    public AbstractIncomeSummaryUpdateUI() throws Exception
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
        this.resHelper = new ResourceBundleHelper(AbstractIncomeSummaryUpdateUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        this.toolBar = new com.kingdee.bos.ctrl.swing.KDToolBar();
        this.menuBar = new com.kingdee.bos.ctrl.swing.KDMenuBar();
        this.kDTable1 = new com.kingdee.bos.ctrl.kdf.table.KDTable();
        this.kDAddRow = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDDelRow = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDDisUpdate = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDStartInterest = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDImport = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.exprotModel = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDSumUpdate = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDEndInterest = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDSummaryImport = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.kDSummaryExportModel = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.setName("IncomeSummaryUpdateUI");
        this.toolBar.setName("IncomeSummaryUpdateUI_toolbar");
        this.menuBar.setName("IncomeSummaryUpdateUI_menubar");
        this.kDTable1.setName("kDTable1");
        this.kDAddRow.setName("kDAddRow");
        this.kDDelRow.setName("kDDelRow");
        this.kDDisUpdate.setName("kDDisUpdate");
        this.kDStartInterest.setName("kDStartInterest");
        this.kDImport.setName("kDImport");
        this.exprotModel.setName("exprotModel");
        this.kDSumUpdate.setName("kDSumUpdate");
        this.kDEndInterest.setName("kDEndInterest");
        this.kDSummaryImport.setName("kDSummaryImport");
        this.kDSummaryExportModel.setName("kDSummaryExportModel");
        // IncomeSummaryUpdateUI		
        this.setAutoscrolls(true);
        // IncomeSummaryUpdateUI_toolbar
        // IncomeSummaryUpdateUI_menubar
        // kDTable1
		String kDTable1StrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol1\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol6\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol7\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol8\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol9\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol10\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol11\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol12\"><c:Protection locked=\"true\" hidden=\"true\" /></c:Style><c:Style id=\"sCol13\"><c:Protection locked=\"true\" hidden=\"true\" /></c:Style><c:Style id=\"sCol14\"><c:Protection locked=\"true\" hidden=\"true\" /></c:Style><c:Style id=\"sCol15\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol16\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol17\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol18\"><c:Protection hidden=\"true\" /></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"bizNumber\" t:width=\"200\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"0\" /><t:Column t:key=\"incomeType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"1\" t:styleID=\"sCol1\" /><t:Column t:key=\"amount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"2\" /><t:Column t:key=\"period\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"3\" /><t:Column t:key=\"distribute\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"4\" /><t:Column t:key=\"difference\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"5\" /><t:Column t:key=\"revAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"6\" t:styleID=\"sCol6\" /><t:Column t:key=\"margin\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"7\" t:styleID=\"sCol7\" /><t:Column t:key=\"eBankNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"8\" t:styleID=\"sCol8\" /><t:Column t:key=\"bankDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"9\" t:styleID=\"sCol9\" /><t:Column t:key=\"totalamount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"10\" t:styleID=\"sCol10\" /><t:Column t:key=\"bankNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"11\" t:styleID=\"sCol11\" /><t:Column t:key=\"costType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"12\" t:styleID=\"sCol12\" /><t:Column t:key=\"issue\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"13\" t:styleID=\"sCol13\" /><t:Column t:key=\"planDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"14\" t:styleID=\"sCol14\" /><t:Column t:key=\"tax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"15\" t:styleID=\"sCol15\" /><t:Column t:key=\"appAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"16\" t:styleID=\"sCol16\" /><t:Column t:key=\"nocancelAmount\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"17\" t:styleID=\"sCol17\" /><t:Column t:key=\"remark\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"18\" t:styleID=\"sCol18\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header1\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{bizNumber}</t:Cell><t:Cell>$Resource{incomeType}</t:Cell><t:Cell>$Resource{amount}</t:Cell><t:Cell>$Resource{period}</t:Cell><t:Cell>$Resource{distribute}</t:Cell><t:Cell>$Resource{difference}</t:Cell><t:Cell>$Resource{revAmount}</t:Cell><t:Cell>$Resource{margin}</t:Cell><t:Cell>$Resource{eBankNumber}</t:Cell><t:Cell>$Resource{bankDate}</t:Cell><t:Cell>$Resource{totalamount}</t:Cell><t:Cell>$Resource{bankNumber}</t:Cell><t:Cell>$Resource{costType}</t:Cell><t:Cell>$Resource{issue}</t:Cell><t:Cell>$Resource{planDate}</t:Cell><t:Cell>$Resource{tax}</t:Cell><t:Cell>$Resource{appAmount}</t:Cell><t:Cell>$Resource{nocancelAmount}</t:Cell><t:Cell>$Resource{remark}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.kDTable1.setFormatXml(resHelper.translateString("kDTable1",kDTable1StrXML));
        this.kDTable1.addKDTMouseListener(new com.kingdee.bos.ctrl.kdf.table.event.KDTMouseListener() {
            public void tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) {
                try {
                    kDTable1_tableClicked(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                }
            }
        });

        

        // kDAddRow		
        this.kDAddRow.setText(resHelper.getString("kDAddRow.text"));
        this.kDAddRow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDAddRow_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDDelRow		
        this.kDDelRow.setText(resHelper.getString("kDDelRow.text"));		
        this.kDDelRow.setVisible(false);
        // kDDisUpdate		
        this.kDDisUpdate.setText(resHelper.getString("kDDisUpdate.text"));
        this.kDDisUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDDisUpdate_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDStartInterest		
        this.kDStartInterest.setText(resHelper.getString("kDStartInterest.text"));
        this.kDStartInterest.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDStartInterest_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDImport		
        this.kDImport.setText(resHelper.getString("kDImport.text"));		
        this.kDImport.setVisible(false);
        this.kDImport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDImport_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // exprotModel		
        this.exprotModel.setText(resHelper.getString("exprotModel.text"));		
        this.exprotModel.setVisible(false);
        this.exprotModel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    exprotModel_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDSumUpdate		
        this.kDSumUpdate.setText(resHelper.getString("kDSumUpdate.text"));		
        this.kDSumUpdate.setVisible(false);
        this.kDSumUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDSumUpdate_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDEndInterest		
        this.kDEndInterest.setText(resHelper.getString("kDEndInterest.text"));		
        this.kDEndInterest.setVisible(false);
        this.kDEndInterest.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDEndInterest_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDSummaryImport		
        this.kDSummaryImport.setText(resHelper.getString("kDSummaryImport.text"));		
        this.kDSummaryImport.setVisible(false);
        this.kDSummaryImport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDSummaryImport_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // kDSummaryExportModel		
        this.kDSummaryExportModel.setText(resHelper.getString("kDSummaryExportModel.text"));		
        this.kDSummaryExportModel.setVisible(false);
        this.kDSummaryExportModel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    kDSummaryExportModel_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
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
        this.setBounds(new Rectangle(4, 4, 780, 592));
        this.setLayout(new KDLayout());
        this.putClientProperty("OriginalBounds", new Rectangle(4, 4, 780, 592));
        kDTable1.setBounds(new Rectangle(4, 4, 779, 592));
        this.add(kDTable1, new KDLayout.Constraints(4, 4, 779, 592, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT_SCALE));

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
        this.toolBar.add(kDAddRow);
        this.toolBar.add(kDDelRow);
        this.toolBar.add(kDDisUpdate);
        this.toolBar.add(kDStartInterest);
        this.toolBar.add(kDImport);
        this.toolBar.add(exprotModel);
        this.toolBar.add(kDSumUpdate);
        this.toolBar.add(kDEndInterest);
        this.toolBar.add(kDSummaryImport);
        this.toolBar.add(kDSummaryExportModel);


    }

	//Regiester control's property binding.
	private void registerBindings(){		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.bills.app.IncomeSummaryUpdateUIHandler";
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
     * output kDTable1_tableClicked method
     */
    protected void kDTable1_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
    {
    }

    /**
     * output kDAddRow_actionPerformed method
     */
    protected void kDAddRow_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDDisUpdate_actionPerformed method
     */
    protected void kDDisUpdate_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDStartInterest_actionPerformed method
     */
    protected void kDStartInterest_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDImport_actionPerformed method
     */
    protected void kDImport_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output exprotModel_actionPerformed method
     */
    protected void exprotModel_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDSumUpdate_actionPerformed method
     */
    protected void kDSumUpdate_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDEndInterest_actionPerformed method
     */
    protected void kDEndInterest_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDSummaryImport_actionPerformed method
     */
    protected void kDSummaryImport_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output kDSummaryExportModel_actionPerformed method
     */
    protected void kDSummaryExportModel_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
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
        return new MetaDataPK("com.kingdee.eas.custom.bills.client", "IncomeSummaryUpdateUI");
    }




}