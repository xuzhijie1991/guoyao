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
public abstract class AbstractTenantContractListUI extends com.kingdee.eas.framework.client.CoreBillListUI
{
    private static final Logger logger = CoreUIObject.getLogger(AbstractTenantContractListUI.class);
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnAdjustInvoiceInfo;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton exportData;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton importData;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton newContractExport;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton newContractImport;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnBizClose;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnBizCancel;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnBizChange;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnBizStart;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnSpecialChange;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnRentChange;
    protected com.kingdee.bos.ctrl.swing.KDWorkButton btnBillEdit;
    protected ActionTDPrint actionTDPrint = null;
    protected ActionTDPrintPreview actionTDPrintPreview = null;
    protected ActionAdjustInvoiceInfo actionAdjustInvoiceInfo = null;
    protected ActionBizClose actionBizClose = null;
    protected ActionBizCancel actionBizCancel = null;
    protected ActionBizChange actionBizChange = null;
    protected ActionStart actionStart = null;
    protected ActionSpecialChange actionSpecialChange = null;
    protected ActionRentChange actionRentChange = null;
    protected ActionBillEdit actionBillEdit = null;
    protected ActionExportDate actionExportDate = null;
    protected ActionImportDataNew actionImportDataNew = null;
    public final static String STATUS_VIEW = "VIEW";
    /**
     * output class constructor
     */
    public AbstractTenantContractListUI() throws Exception
    {
        super();
        this.defaultObjectName = "mainQuery";
        jbInit();
        
        initUIP();
    }

    /**
     * output jbInit method
     */
    private void jbInit() throws Exception
    {
        this.resHelper = new ResourceBundleHelper(AbstractTenantContractListUI.class.getName());
        this.setUITitle(resHelper.getString("this.title"));
        mainQueryPK = new MetaDataPK("com.kingdee.eas.custom.businessbills.app", "TenantContractQuery");
        //actionRemove
        String _tempStr = null;
        actionRemove.setEnabled(true);
        actionRemove.setDaemonRun(false);

        actionRemove.putValue(ItemAction.ACCELERATOR_KEY, KeyStroke.getKeyStroke("ctrl D"));
        _tempStr = resHelper.getString("ActionRemove.SHORT_DESCRIPTION");
        actionRemove.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
        _tempStr = resHelper.getString("ActionRemove.LONG_DESCRIPTION");
        actionRemove.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
        _tempStr = resHelper.getString("ActionRemove.NAME");
        actionRemove.putValue(ItemAction.NAME, _tempStr);
        this.actionRemove.setBindWorkFlow(true);
         this.actionRemove.addService(new com.kingdee.eas.framework.client.service.PermissionService());
         this.actionRemove.addService(new com.kingdee.eas.framework.client.service.NetFunctionService());
         this.actionRemove.addService(new com.kingdee.eas.framework.client.service.UserMonitorService());
        //actionTDPrint
        this.actionTDPrint = new ActionTDPrint(this);
        getActionManager().registerAction("actionTDPrint", actionTDPrint);
         this.actionTDPrint.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionTDPrintPreview
        this.actionTDPrintPreview = new ActionTDPrintPreview(this);
        getActionManager().registerAction("actionTDPrintPreview", actionTDPrintPreview);
         this.actionTDPrintPreview.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionAdjustInvoiceInfo
        this.actionAdjustInvoiceInfo = new ActionAdjustInvoiceInfo(this);
        getActionManager().registerAction("actionAdjustInvoiceInfo", actionAdjustInvoiceInfo);
         this.actionAdjustInvoiceInfo.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionBizClose
        this.actionBizClose = new ActionBizClose(this);
        getActionManager().registerAction("actionBizClose", actionBizClose);
         this.actionBizClose.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionBizCancel
        this.actionBizCancel = new ActionBizCancel(this);
        getActionManager().registerAction("actionBizCancel", actionBizCancel);
         this.actionBizCancel.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionBizChange
        this.actionBizChange = new ActionBizChange(this);
        getActionManager().registerAction("actionBizChange", actionBizChange);
         this.actionBizChange.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionStart
        this.actionStart = new ActionStart(this);
        getActionManager().registerAction("actionStart", actionStart);
         this.actionStart.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionSpecialChange
        this.actionSpecialChange = new ActionSpecialChange(this);
        getActionManager().registerAction("actionSpecialChange", actionSpecialChange);
         this.actionSpecialChange.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionRentChange
        this.actionRentChange = new ActionRentChange(this);
        getActionManager().registerAction("actionRentChange", actionRentChange);
         this.actionRentChange.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionBillEdit
        this.actionBillEdit = new ActionBillEdit(this);
        getActionManager().registerAction("actionBillEdit", actionBillEdit);
         this.actionBillEdit.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionExportDate
        this.actionExportDate = new ActionExportDate(this);
        getActionManager().registerAction("actionExportDate", actionExportDate);
         this.actionExportDate.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        //actionImportDataNew
        this.actionImportDataNew = new ActionImportDataNew(this);
        getActionManager().registerAction("actionImportDataNew", actionImportDataNew);
         this.actionImportDataNew.addService(new com.kingdee.eas.framework.client.service.PermissionService());
        this.btnAdjustInvoiceInfo = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.exportData = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.importData = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.newContractExport = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.newContractImport = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnBizClose = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnBizCancel = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnBizChange = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnBizStart = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnSpecialChange = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnRentChange = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnBillEdit = new com.kingdee.bos.ctrl.swing.KDWorkButton();
        this.btnAdjustInvoiceInfo.setName("btnAdjustInvoiceInfo");
        this.exportData.setName("exportData");
        this.importData.setName("importData");
        this.newContractExport.setName("newContractExport");
        this.newContractImport.setName("newContractImport");
        this.btnBizClose.setName("btnBizClose");
        this.btnBizCancel.setName("btnBizCancel");
        this.btnBizChange.setName("btnBizChange");
        this.btnBizStart.setName("btnBizStart");
        this.btnSpecialChange.setName("btnSpecialChange");
        this.btnRentChange.setName("btnRentChange");
        this.btnBillEdit.setName("btnBillEdit");
        // CoreUI		
        this.btnPageSetup.setVisible(true);
		String tblMainStrXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><DocRoot xmlns:c=\"http://www.kingdee.com/Common\" xmlns:f=\"http://www.kingdee.com/Form\" xmlns:t=\"http://www.kingdee.com/Table\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.kingdee.com/KDF KDFSchema.xsd\" version=\"0.0\"><Styles><c:Style id=\"sCol0\"><c:Protection locked=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol1\"><c:Protection locked=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol2\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol3\"><c:Protection locked=\"true\" hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol4\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol5\"><c:Protection locked=\"true\" hidden=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol6\"><c:Protection locked=\"true\" /></c:Style><c:Style id=\"sCol7\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol8\"><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol9\"><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol11\"><c:NumberFormat>&amp;date</c:NumberFormat><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol12\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol13\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol14\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol15\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol16\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol17\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol18\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol19\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol20\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol21\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol22\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol23\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol24\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol26\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol28\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol30\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol31\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol32\"><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol33\"><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol34\"><c:Protection hidden=\"true\" /><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol35\"><c:NumberFormat>#,##0.00</c:NumberFormat><c:Alignment horizontal=\"right\" /></c:Style><c:Style id=\"sCol36\"><c:Protection hidden=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol37\"><c:Protection hidden=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol38\"><c:Protection hidden=\"true\" /><c:Alignment horizontal=\"center\" /></c:Style><c:Style id=\"sCol39\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol40\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol41\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol42\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol43\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol44\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol45\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol46\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol47\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol48\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol49\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol50\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol51\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol52\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol53\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol54\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol55\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol56\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol57\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol58\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol59\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol60\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol61\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol62\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol63\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol64\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol65\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol66\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol67\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol68\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol69\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol70\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol71\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol72\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol73\"><c:Protection hidden=\"true\" /><c:NumberFormat>#,##0.00</c:NumberFormat></c:Style><c:Style id=\"sCol74\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol75\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol76\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol77\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol78\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol79\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol80\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;double</c:NumberFormat></c:Style><c:Style id=\"sCol81\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol82\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol83\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol84\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol85\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol86\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol87\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style><c:Style id=\"sCol88\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol89\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol90\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol91\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol92\"><c:Protection hidden=\"true\" /></c:Style><c:Style id=\"sCol93\"><c:Protection hidden=\"true\" /><c:NumberFormat>&amp;date</c:NumberFormat></c:Style></Styles><Table id=\"KDTable\"><t:Sheet name=\"sheet1\"><t:Table t:selectMode=\"15\" t:mergeMode=\"0\" t:dataRequestMode=\"0\" t:pageRowCount=\"100\"><t:ColumnGroup><t:Column t:key=\"company.name\" t:width=\"50\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"0\" t:styleID=\"sCol0\" /><t:Column t:key=\"status\" t:width=\"40\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"1\" t:styleID=\"sCol1\" /><t:Column t:key=\"number\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"2\" t:styleID=\"sCol2\" /><t:Column t:key=\"version\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"3\" t:styleID=\"sCol3\" /><t:Column t:key=\"tenant.name\" t:width=\"160\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"4\" t:styleID=\"sCol4\" /><t:Column t:key=\"tenBizType.name\" t:width=\"40\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"5\" t:styleID=\"sCol5\" /><t:Column t:key=\"bizTypeDisplay.name\" t:width=\"40\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol6\" /><t:Column t:key=\"department.name\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"6\" t:styleID=\"sCol7\" /><t:Column t:key=\"startDate\" t:width=\"70\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"7\" t:styleID=\"sCol8\" /><t:Column t:key=\"endDate\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"8\" t:styleID=\"sCol9\" /><t:Column t:key=\"package\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"9\" /><t:Column t:key=\"packageDate\" t:width=\"80\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"10\" t:styleID=\"sCol11\" /><t:Column t:key=\"euipment\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"11\" t:styleID=\"sCol12\" /><t:Column t:key=\"initialPayment\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"12\" t:styleID=\"sCol13\" /><t:Column t:key=\"deposit\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"13\" t:styleID=\"sCol14\" /><t:Column t:key=\"consult\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"14\" t:styleID=\"sCol15\" /><t:Column t:key=\"charge\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"15\" t:styleID=\"sCol16\" /><t:Column t:key=\"rebate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"16\" t:styleID=\"sCol17\" /><t:Column t:key=\"totalRent\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"17\" t:styleID=\"sCol18\" /><t:Column t:key=\"totalInterest\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"18\" t:styleID=\"sCol19\" /><t:Column t:key=\"hirePurchase\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"19\" t:styleID=\"sCol20\" /><t:Column t:key=\"otherAmount\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"20\" t:styleID=\"sCol21\" /><t:Column t:key=\"premiumIn\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"21\" t:styleID=\"sCol22\" /><t:Column t:key=\"premiumOut\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"22\" t:styleID=\"sCol23\" /><t:Column t:key=\"otherOut\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"23\" t:styleID=\"sCol24\" /><t:Column t:key=\"suppliers\" t:width=\"110\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"24\" /><t:Column t:key=\"supplier.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"25\" t:styleID=\"sCol26\" /><t:Column t:key=\"province\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"dept.name\" t:width=\"100\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"26\" t:styleID=\"sCol28\" /><t:Column t:key=\"departStr\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /><t:Column t:key=\"bizDepartStr\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol30\" /><t:Column t:key=\"subBizDepartStr\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol31\" /><t:Column t:key=\"adjustInterestWay\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"27\" t:styleID=\"sCol32\" /><t:Column t:key=\"adjustInterestTime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"28\" t:styleID=\"sCol33\" /><t:Column t:key=\"interestRate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"29\" t:styleID=\"sCol34\" /><t:Column t:key=\"IRR\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"30\" t:styleID=\"sCol35\" /><t:Column t:key=\"industryG1\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"31\" t:styleID=\"sCol36\" /><t:Column t:key=\"industryG2\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"32\" t:styleID=\"sCol37\" /><t:Column t:key=\"industryG3\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"33\" t:styleID=\"sCol38\" /><t:Column t:key=\"id\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"34\" t:styleID=\"sCol39\" /><t:Column t:key=\"bizDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"35\" t:styleID=\"sCol40\" /><t:Column t:key=\"description\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"36\" t:styleID=\"sCol41\" /><t:Column t:key=\"createTime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"37\" t:styleID=\"sCol42\" /><t:Column t:key=\"lastUpdateTime\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"38\" t:styleID=\"sCol43\" /><t:Column t:key=\"auditor.number\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"39\" t:styleID=\"sCol44\" /><t:Column t:key=\"auditor.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"40\" t:styleID=\"sCol45\" /><t:Column t:key=\"creator.number\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"41\" t:styleID=\"sCol46\" /><t:Column t:key=\"creator.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"42\" t:styleID=\"sCol47\" /><t:Column t:key=\"lastUpdateUser.number\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"43\" t:styleID=\"sCol48\" /><t:Column t:key=\"lastUpdateUser.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"44\" t:styleID=\"sCol49\" /><t:Column t:key=\"handler.number\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"45\" t:styleID=\"sCol50\" /><t:Column t:key=\"handler.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"46\" t:styleID=\"sCol51\" /><t:Column t:key=\"netfinancing\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"47\" t:styleID=\"sCol52\" /><t:Column t:key=\"totalInterestNoTax\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"48\" t:styleID=\"sCol53\" /><t:Column t:key=\"publishDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"49\" t:styleID=\"sCol54\" /><t:Column t:key=\"exportDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"50\" t:styleID=\"sCol55\" /><t:Column t:key=\"exportRate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"51\" t:styleID=\"sCol56\" /><t:Column t:key=\"interestState\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"52\" t:styleID=\"sCol57\" /><t:Column t:key=\"name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"53\" t:styleID=\"sCol58\" /><t:Column t:key=\"subDepartment.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"58\" t:styleID=\"sCol59\" /><t:Column t:key=\"Investment\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"59\" t:styleID=\"sCol60\" /><t:Column t:key=\"isLast\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"60\" t:styleID=\"sCol61\" /><t:Column t:key=\"isCheck\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"61\" t:styleID=\"sCol62\" /><t:Column t:key=\"payType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"62\" t:styleID=\"sCol63\" /><t:Column t:key=\"depart.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"63\" t:styleID=\"sCol64\" /><t:Column t:key=\"eleasingId\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"64\" t:styleID=\"sCol65\" /><t:Column t:key=\"sourceSys\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"65\" t:styleID=\"sCol66\" /><t:Column t:key=\"invType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"66\" t:styleID=\"sCol67\" /><t:Column t:key=\"address\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"67\" t:styleID=\"sCol68\" /><t:Column t:key=\"taxCoding\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"68\" t:styleID=\"sCol69\" /><t:Column t:key=\"openBank\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"69\" t:styleID=\"sCol70\" /><t:Column t:key=\"cardBank\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"70\" t:styleID=\"sCol71\" /><t:Column t:key=\"telephone\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"71\" t:styleID=\"sCol72\" /><t:Column t:key=\"XIRR\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"72\" t:styleID=\"sCol73\" /><t:Column t:key=\"importDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"73\" t:styleID=\"sCol74\" /><t:Column t:key=\"relateBizNo\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"74\" t:styleID=\"sCol75\" /><t:Column t:key=\"isNotShare\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"75\" t:styleID=\"sCol76\" /><t:Column t:key=\"alsoRentInt\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"76\" t:styleID=\"sCol77\" /><t:Column t:key=\"IRR_ele\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"77\" t:styleID=\"sCol78\" /><t:Column t:key=\"XIRR_ele\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"78\" t:styleID=\"sCol79\" /><t:Column t:key=\"interestRate_ele\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"79\" t:styleID=\"sCol80\" /><t:Column t:key=\"adjustInterestWay_ele\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"80\" t:styleID=\"sCol81\" /><t:Column t:key=\"adjustInterestTime_ele\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"81\" t:styleID=\"sCol82\" /><t:Column t:key=\"taxerTyper\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"82\" t:styleID=\"sCol83\" /><t:Column t:key=\"isElectronicInvoice\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"83\" t:styleID=\"sCol84\" /><t:Column t:key=\"easClose\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"84\" t:styleID=\"sCol85\" /><t:Column t:key=\"isImport\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"85\" t:styleID=\"sCol86\" /><t:Column t:key=\"changeDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"86\" t:styleID=\"sCol87\" /><t:Column t:key=\"projectNum\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"87\" t:styleID=\"sCol88\" /><t:Column t:key=\"project.name\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"88\" t:styleID=\"sCol89\" /><t:Column t:key=\"projectName\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"89\" t:styleID=\"sCol90\" /><t:Column t:key=\"projectNumber\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"90\" t:styleID=\"sCol91\" /><t:Column t:key=\"tenantStr\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol92\" /><t:Column t:key=\"receDate\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" t:styleID=\"sCol93\" /><t:Column t:key=\"refFeeType\" t:width=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\" t:moveable=\"true\" t:group=\"false\" t:required=\"false\" t:index=\"-1\" /></t:ColumnGroup><t:Head><t:Row t:name=\"header\" t:height=\"-1\" t:mergeable=\"true\" t:resizeable=\"true\"><t:Cell>$Resource{company.name}</t:Cell><t:Cell>$Resource{status}</t:Cell><t:Cell>$Resource{number}</t:Cell><t:Cell>$Resource{version}</t:Cell><t:Cell>$Resource{tenant.name}</t:Cell><t:Cell>$Resource{tenBizType.name}</t:Cell><t:Cell>$Resource{bizTypeDisplay.name}</t:Cell><t:Cell>$Resource{department.name}</t:Cell><t:Cell>$Resource{startDate}</t:Cell><t:Cell>$Resource{endDate}</t:Cell><t:Cell>$Resource{package}</t:Cell><t:Cell>$Resource{packageDate}</t:Cell><t:Cell>$Resource{euipment}</t:Cell><t:Cell>$Resource{initialPayment}</t:Cell><t:Cell>$Resource{deposit}</t:Cell><t:Cell>$Resource{consult}</t:Cell><t:Cell>$Resource{charge}</t:Cell><t:Cell>$Resource{rebate}</t:Cell><t:Cell>$Resource{totalRent}</t:Cell><t:Cell>$Resource{totalInterest}</t:Cell><t:Cell>$Resource{hirePurchase}</t:Cell><t:Cell>$Resource{otherAmount}</t:Cell><t:Cell>$Resource{premiumIn}</t:Cell><t:Cell>$Resource{premiumOut}</t:Cell><t:Cell>$Resource{otherOut}</t:Cell><t:Cell>$Resource{suppliers}</t:Cell><t:Cell>$Resource{supplier.name}</t:Cell><t:Cell>$Resource{province}</t:Cell><t:Cell>$Resource{dept.name}</t:Cell><t:Cell>$Resource{departStr}</t:Cell><t:Cell>$Resource{bizDepartStr}</t:Cell><t:Cell>$Resource{subBizDepartStr}</t:Cell><t:Cell>$Resource{adjustInterestWay}</t:Cell><t:Cell>$Resource{adjustInterestTime}</t:Cell><t:Cell>$Resource{interestRate}</t:Cell><t:Cell>$Resource{IRR}</t:Cell><t:Cell>$Resource{industryG1}</t:Cell><t:Cell>$Resource{industryG2}</t:Cell><t:Cell>$Resource{industryG3}</t:Cell><t:Cell>$Resource{id}</t:Cell><t:Cell>$Resource{bizDate}</t:Cell><t:Cell>$Resource{description}</t:Cell><t:Cell>$Resource{createTime}</t:Cell><t:Cell>$Resource{lastUpdateTime}</t:Cell><t:Cell>$Resource{auditor.number}</t:Cell><t:Cell>$Resource{auditor.name}</t:Cell><t:Cell>$Resource{creator.number}</t:Cell><t:Cell>$Resource{creator.name}</t:Cell><t:Cell>$Resource{lastUpdateUser.number}</t:Cell><t:Cell>$Resource{lastUpdateUser.name}</t:Cell><t:Cell>$Resource{handler.number}</t:Cell><t:Cell>$Resource{handler.name}</t:Cell><t:Cell>$Resource{netfinancing}</t:Cell><t:Cell>$Resource{totalInterestNoTax}</t:Cell><t:Cell>$Resource{publishDate}</t:Cell><t:Cell>$Resource{exportDate}</t:Cell><t:Cell>$Resource{exportRate}</t:Cell><t:Cell>$Resource{interestState}</t:Cell><t:Cell>$Resource{name}</t:Cell><t:Cell>$Resource{subDepartment.name}</t:Cell><t:Cell>$Resource{Investment}</t:Cell><t:Cell>$Resource{isLast}</t:Cell><t:Cell>$Resource{isCheck}</t:Cell><t:Cell>$Resource{payType}</t:Cell><t:Cell>$Resource{depart.name}</t:Cell><t:Cell>$Resource{eleasingId}</t:Cell><t:Cell>$Resource{sourceSys}</t:Cell><t:Cell>$Resource{invType}</t:Cell><t:Cell>$Resource{address}</t:Cell><t:Cell>$Resource{taxCoding}</t:Cell><t:Cell>$Resource{openBank}</t:Cell><t:Cell>$Resource{cardBank}</t:Cell><t:Cell>$Resource{telephone}</t:Cell><t:Cell>$Resource{XIRR}</t:Cell><t:Cell>$Resource{importDate}</t:Cell><t:Cell>$Resource{relateBizNo}</t:Cell><t:Cell>$Resource{isNotShare}</t:Cell><t:Cell>$Resource{alsoRentInt}</t:Cell><t:Cell>$Resource{IRR_ele}</t:Cell><t:Cell>$Resource{XIRR_ele}</t:Cell><t:Cell>$Resource{interestRate_ele}</t:Cell><t:Cell>$Resource{adjustInterestWay_ele}</t:Cell><t:Cell>$Resource{adjustInterestTime_ele}</t:Cell><t:Cell>$Resource{taxerTyper}</t:Cell><t:Cell>$Resource{isElectronicInvoice}</t:Cell><t:Cell>$Resource{easClose}</t:Cell><t:Cell>$Resource{isImport}</t:Cell><t:Cell>$Resource{changeDate}</t:Cell><t:Cell>$Resource{projectNum}</t:Cell><t:Cell>$Resource{project.name}</t:Cell><t:Cell>$Resource{projectName}</t:Cell><t:Cell>$Resource{projectNumber}</t:Cell><t:Cell>$Resource{tenantStr}</t:Cell><t:Cell>$Resource{receDate}</t:Cell><t:Cell>$Resource{refFeeType}</t:Cell></t:Row></t:Head></t:Table><t:SheetOptions><t:MergeBlocks><t:Head /></t:MergeBlocks></t:SheetOptions></t:Sheet></Table></DocRoot>";
		
        this.tblMain.setFormatXml(resHelper.translateString("tblMain",tblMainStrXML));
                this.tblMain.putBindContents("mainQuery",new String[] {"company.number","status","number","version","tenant.name","tenBizType.name","bizTypeDisplay.name","department.name","startDate","endDate","package","packageDate","euipment","initialPayment","deposit","consult","charge","rebate","totalRent","totalInterest","hirePurchase","otherAmount","premiumIn","premiumOut","otherOut","suppliers","supplier.name","province","dept.name","departStr","bizDepartStr","subBizDepartStr","adjustInterestWay","adjustInterestTime","interestRate","IRR","industryG1","industryG2","industryG3","id","bizDate","description","createTime","lastUpdateTime","auditor.number","auditor.name","creator.number","creator.name","lastUpdateUser.number","lastUpdateUser.name","handler.number","handler.name","netfinancing","totalInterestNoTax","publishDate","exportDate","exportRate","interestState","name","subDepartment.name","Investment","isLast","isCheck","payType","depart.name","eleasingId","sourceSys","invType","address","taxCoding","openBank","cardBank","telephone","XIRR","importDate","relateBizNo","isNotShare","alsoRentInt","IRR_ele","XIRR_ele","interestRate_ele","adjustInterestWay_ele","adjustInterestTime_ele","taxerTyper","isElectronicInvoice","easClose","isImport","changeDate","projectNum","project.name","projectName","projectNumber","tenantStr","receDate","refFeeType"});


        this.tblMain.checkParsed();
        this.tblMain.getGroupManager().setGroup(true);		
        this.btnAddNew.setVisible(false);		
        this.btnRemove.setVisible(false);		
        this.btnLocate.setVisible(false);		
        this.btnPrint.setVisible(false);		
        this.btnPrintPreview.setVisible(false);		
        this.menuItemAddNew.setVisible(false);		
        this.menuItemEdit.setVisible(false);		
        this.menuItemRemove.setVisible(false);		
        this.btnAttachment.setVisible(false);		
        this.separatorFW2.setVisible(true);		
        this.btnCreateTo.setVisible(false);		
        this.btnTraceUp.setVisible(false);		
        this.btnTraceDown.setVisible(false);		
        this.btnWorkFlowG.setVisible(false);		
        this.btnVoucher.setVisible(false);		
        this.btnDelVoucher.setVisible(false);		
        this.btnAuditResult.setVisible(false);		
        this.menuItemCopyTo.setVisible(false);		
        this.kDSeparator4.setVisible(false);		
        this.kDSeparator6.setVisible(false);		
        this.menuItemViewDoProccess.setVisible(false);		
        this.menuItemAuditResult.setVisible(false);
        // btnAdjustInvoiceInfo
        this.btnAdjustInvoiceInfo.setAction((IItemAction)ActionProxyFactory.getProxy(actionAdjustInvoiceInfo, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnAdjustInvoiceInfo.setText(resHelper.getString("btnAdjustInvoiceInfo.text"));		
        this.btnAdjustInvoiceInfo.setVisible(false);
        // exportData
        this.exportData.setAction((IItemAction)ActionProxyFactory.getProxy(actionExportDate, new Class[] { IItemAction.class }, getServiceContext()));		
        this.exportData.setText(resHelper.getString("exportData.text"));		
        this.exportData.setVisible(false);		
        this.exportData.setEnabled(false);
        this.exportData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    exportData_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // importData
        this.importData.setAction((IItemAction)ActionProxyFactory.getProxy(actionImportDataNew, new Class[] { IItemAction.class }, getServiceContext()));		
        this.importData.setText(resHelper.getString("importData.text"));		
        this.importData.setVisible(false);		
        this.importData.setEnabled(false);
        this.importData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    importData_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // newContractExport		
        this.newContractExport.setText(resHelper.getString("newContractExport.text"));		
        this.newContractExport.setVisible(false);
        this.newContractExport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    newContractExport_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // newContractImport		
        this.newContractImport.setText(resHelper.getString("newContractImport.text"));		
        this.newContractImport.setVisible(false);
        this.newContractImport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                beforeActionPerformed(e);
                try {
                    newContractImport_actionPerformed(e);
                } catch (Exception exc) {
                    handUIException(exc);
                } finally {
                    afterActionPerformed(e);
                }
            }
        });
        // btnBizClose
        this.btnBizClose.setAction((IItemAction)ActionProxyFactory.getProxy(actionBizClose, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnBizClose.setText(resHelper.getString("btnBizClose.text"));
        // btnBizCancel
        this.btnBizCancel.setAction((IItemAction)ActionProxyFactory.getProxy(actionBizCancel, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnBizCancel.setText(resHelper.getString("btnBizCancel.text"));
        // btnBizChange
        this.btnBizChange.setAction((IItemAction)ActionProxyFactory.getProxy(actionBizChange, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnBizChange.setText(resHelper.getString("btnBizChange.text"));
        // btnBizStart
        this.btnBizStart.setAction((IItemAction)ActionProxyFactory.getProxy(actionStart, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnBizStart.setText(resHelper.getString("btnBizStart.text"));
        // btnSpecialChange
        this.btnSpecialChange.setAction((IItemAction)ActionProxyFactory.getProxy(actionSpecialChange, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnSpecialChange.setText(resHelper.getString("btnSpecialChange.text"));		
        this.btnSpecialChange.setVisible(false);
        // btnRentChange
        this.btnRentChange.setAction((IItemAction)ActionProxyFactory.getProxy(actionRentChange, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnRentChange.setText(resHelper.getString("btnRentChange.text"));
        // btnBillEdit
        this.btnBillEdit.setAction((IItemAction)ActionProxyFactory.getProxy(actionBillEdit, new Class[] { IItemAction.class }, getServiceContext()));		
        this.btnBillEdit.setText(resHelper.getString("btnBillEdit.text"));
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
        tblMain.setBounds(new Rectangle(10, 10, 996, 580));
        this.add(tblMain, new KDLayout.Constraints(10, 10, 996, 580, KDLayout.Constraints.ANCHOR_TOP | KDLayout.Constraints.ANCHOR_BOTTOM | KDLayout.Constraints.ANCHOR_LEFT | KDLayout.Constraints.ANCHOR_RIGHT));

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
        this.menuBar.add(menuWorkFlow);
        this.menuBar.add(menuTools);
        this.menuBar.add(menuHelp);
        //menuFile
        menuFile.add(menuItemAddNew);
        menuFile.add(menuItemImportData);
        menuFile.add(menuItemCloudFeed);
        menuFile.add(menuItemExportData);
        menuFile.add(menuItemCloudScreen);
        menuFile.add(separatorFile1);
        menuFile.add(menuItemCloudShare);
        menuFile.add(MenuItemAttachment);
        menuFile.add(kDSeparator1);
        menuFile.add(kdSeparatorFWFile1);
        menuFile.add(menuItemPageSetup);
        menuFile.add(menuItemPrint);
        menuFile.add(menuItemPrintPreview);
        menuFile.add(kDSeparator2);
        menuFile.add(menuItemExitCurrent);
        //menuEdit
        menuEdit.add(menuItemEdit);
        menuEdit.add(menuItemRemove);
        menuEdit.add(kDSeparator3);
        menuEdit.add(menuItemCreateTo);
        menuEdit.add(menuItemCopyTo);
        menuEdit.add(kDSeparator4);
        //MenuService
        MenuService.add(MenuItemKnowStore);
        MenuService.add(MenuItemAnwser);
        MenuService.add(SepratorService);
        MenuService.add(MenuItemRemoteAssist);
        //menuView
        menuView.add(menuItemView);
        menuView.add(menuItemLocate);
        menuView.add(kDSeparator5);
        menuView.add(menuItemQuery);
        menuView.add(menuItemRefresh);
        menuView.add(menuItemSwitchView);
        menuView.add(separatorView1);
        menuView.add(menuItemTraceUp);
        menuView.add(menuItemTraceDown);
        menuView.add(menuItemQueryScheme);
        menuView.add(kDSeparator6);
        //menuBiz
        menuBiz.add(menuItemCancelCancel);
        menuBiz.add(menuItemCancel);
        menuBiz.add(menuItemVoucher);
        menuBiz.add(menuItemDelVoucher);
        //menuTool
        menuTool.add(menuItemSendMessage);
        menuTool.add(menuItemCalculator);
        menuTool.add(menuItemToolBarCustom);
        //menuWorkFlow
        menuWorkFlow.add(menuItemViewDoProccess);
        menuWorkFlow.add(menuItemMultiapprove);
        menuWorkFlow.add(menuItemWorkFlowG);
        menuWorkFlow.add(menuItemWorkFlowList);
        menuWorkFlow.add(separatorWF1);
        menuWorkFlow.add(menuItemNextPerson);
        menuWorkFlow.add(menuItemAuditResult);
        menuWorkFlow.add(kDSeparator7);
        menuWorkFlow.add(menuItemSendSmsMessage);
        //menuTools
        menuTools.add(menuMail);
        menuTools.add(menuItemStartWorkFlow);
        menuTools.add(menuItemPublishReport);
        //menuMail
        menuMail.add(menuItemToHTML);
        menuMail.add(menuItemCopyScreen);
        menuMail.add(menuItemToExcel);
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
        this.toolBar.add(btnView);
        this.toolBar.add(btnXunTong);
        this.toolBar.add(btnEdit);
        this.toolBar.add(kDSeparatorCloud);
        this.toolBar.add(btnRemove);
        this.toolBar.add(btnRefresh);
        this.toolBar.add(btnQuery);
        this.toolBar.add(btnLocate);
        this.toolBar.add(btnAttachment);
        this.toolBar.add(separatorFW1);
        this.toolBar.add(btnPageSetup);
        this.toolBar.add(btnPrint);
        this.toolBar.add(btnPrintPreview);
        this.toolBar.add(separatorFW2);
        this.toolBar.add(btnCreateTo);
        this.toolBar.add(btnCopyTo);
        this.toolBar.add(btnQueryScheme);
        this.toolBar.add(separatorFW3);
        this.toolBar.add(btnTraceUp);
        this.toolBar.add(btnTraceDown);
        this.toolBar.add(btnWorkFlowG);
        this.toolBar.add(btnWorkFlowList);
        this.toolBar.add(btnSignature);
        this.toolBar.add(btnViewSignature);
        this.toolBar.add(separatorFW4);
        this.toolBar.add(btnNumberSign);
        this.toolBar.add(btnVoucher);
        this.toolBar.add(btnDelVoucher);
        this.toolBar.add(btnMultiapprove);
        this.toolBar.add(btnNextPerson);
        this.toolBar.add(btnAuditResult);
        this.toolBar.add(btnCancel);
        this.toolBar.add(btnCancelCancel);
        this.toolBar.add(btnWFViewdoProccess);
        this.toolBar.add(btnAdjustInvoiceInfo);
        this.toolBar.add(exportData);
        this.toolBar.add(importData);
        this.toolBar.add(newContractExport);
        this.toolBar.add(newContractImport);
        this.toolBar.add(btnBizClose);
        this.toolBar.add(btnBizCancel);
        this.toolBar.add(btnBizChange);
        this.toolBar.add(btnBizStart);
        this.toolBar.add(btnSpecialChange);
        this.toolBar.add(btnRentChange);
        this.toolBar.add(btnBillEdit);


    }

	//Regiester control's property binding.
	private void registerBindings(){		
	}
	//Regiester UI State
	private void registerUIState(){		
	}
	public String getUIHandlerClassName() {
	    return "com.kingdee.eas.custom.businessbills.app.TenantContractListUIHandler";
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
	protected void Remove() throws Exception {
    	IObjectValue editData = getBizInterface().getValue(new com.kingdee.bos.dao.ormapping.ObjectUuidPK(BOSUuid.read(getSelectedKeyValue())));
    	super.Remove();
    	recycleNumberByOrg(editData,"",editData.getString("number"));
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
     * output exportData_actionPerformed method
     */
    protected void exportData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output importData_actionPerformed method
     */
    protected void importData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output newContractExport_actionPerformed method
     */
    protected void newContractExport_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

    /**
     * output newContractImport_actionPerformed method
     */
    protected void newContractImport_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
    }

	public SelectorItemCollection getBOTPSelectors() {
			SelectorItemCollection sic = new SelectorItemCollection();
			return sic;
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
        sic.add(new SelectorItemInfo("id"));
        sic.add(new SelectorItemInfo("number"));
        sic.add(new SelectorItemInfo("bizDate"));
        sic.add(new SelectorItemInfo("version"));
        sic.add(new SelectorItemInfo("description"));
        sic.add(new SelectorItemInfo("createTime"));
        sic.add(new SelectorItemInfo("lastUpdateTime"));
        sic.add(new SelectorItemInfo("auditor.number"));
        sic.add(new SelectorItemInfo("auditor.name"));
        sic.add(new SelectorItemInfo("creator.number"));
        sic.add(new SelectorItemInfo("creator.name"));
        sic.add(new SelectorItemInfo("lastUpdateUser.number"));
        sic.add(new SelectorItemInfo("lastUpdateUser.name"));
        sic.add(new SelectorItemInfo("handler.number"));
        sic.add(new SelectorItemInfo("handler.name"));
        sic.add(new SelectorItemInfo("depart.name"));
        sic.add(new SelectorItemInfo("tenant.name"));
        sic.add(new SelectorItemInfo("supplier.name"));
        sic.add(new SelectorItemInfo("startDate"));
        sic.add(new SelectorItemInfo("endDate"));
        sic.add(new SelectorItemInfo("euipment"));
        sic.add(new SelectorItemInfo("deposit"));
        sic.add(new SelectorItemInfo("initialPayment"));
        sic.add(new SelectorItemInfo("hirePurchase"));
        sic.add(new SelectorItemInfo("netfinancing"));
        sic.add(new SelectorItemInfo("charge"));
        sic.add(new SelectorItemInfo("consult"));
        sic.add(new SelectorItemInfo("rebate"));
        sic.add(new SelectorItemInfo("otherAmount"));
        sic.add(new SelectorItemInfo("totalRent"));
        sic.add(new SelectorItemInfo("totalInterest"));
        sic.add(new SelectorItemInfo("totalInterestNoTax"));
        sic.add(new SelectorItemInfo("package"));
        sic.add(new SelectorItemInfo("packageDate"));
        sic.add(new SelectorItemInfo("publishDate"));
        sic.add(new SelectorItemInfo("exportDate"));
        sic.add(new SelectorItemInfo("exportRate"));
        sic.add(new SelectorItemInfo("interestState"));
        sic.add(new SelectorItemInfo("status"));
        sic.add(new SelectorItemInfo("name"));
        sic.add(new SelectorItemInfo("projectNum"));
        sic.add(new SelectorItemInfo("isImport"));
        sic.add(new SelectorItemInfo("department.name"));
        sic.add(new SelectorItemInfo("subDepartment.name"));
        sic.add(new SelectorItemInfo("Investment"));
        sic.add(new SelectorItemInfo("industryG1"));
        sic.add(new SelectorItemInfo("industryG2"));
        sic.add(new SelectorItemInfo("industryG3"));
        sic.add(new SelectorItemInfo("isLast"));
        sic.add(new SelectorItemInfo("isCheck"));
        sic.add(new SelectorItemInfo("payType"));
        sic.add(new SelectorItemInfo("company.number"));
        sic.add(new SelectorItemInfo("project.name"));
        sic.add(new SelectorItemInfo("eleasingId"));
        sic.add(new SelectorItemInfo("sourceSys"));
        sic.add(new SelectorItemInfo("premiumIn"));
        sic.add(new SelectorItemInfo("premiumOut"));
        sic.add(new SelectorItemInfo("invType"));
        sic.add(new SelectorItemInfo("address"));
        sic.add(new SelectorItemInfo("taxCoding"));
        sic.add(new SelectorItemInfo("openBank"));
        sic.add(new SelectorItemInfo("cardBank"));
        sic.add(new SelectorItemInfo("telephone"));
        sic.add(new SelectorItemInfo("adjustInterestWay"));
        sic.add(new SelectorItemInfo("adjustInterestTime"));
        sic.add(new SelectorItemInfo("IRR"));
        sic.add(new SelectorItemInfo("XIRR"));
        sic.add(new SelectorItemInfo("interestRate"));
        sic.add(new SelectorItemInfo("otherOut"));
        sic.add(new SelectorItemInfo("importDate"));
        sic.add(new SelectorItemInfo("relateBizNo"));
        sic.add(new SelectorItemInfo("tenBizType.name"));
        sic.add(new SelectorItemInfo("isNotShare"));
        sic.add(new SelectorItemInfo("sysSource"));
        sic.add(new SelectorItemInfo("alsoRentInt"));
        sic.add(new SelectorItemInfo("projectName"));
        sic.add(new SelectorItemInfo("projectNumber"));
        sic.add(new SelectorItemInfo("suppliers"));
        sic.add(new SelectorItemInfo("IRR_ele"));
        sic.add(new SelectorItemInfo("XIRR_ele"));
        sic.add(new SelectorItemInfo("interestRate_ele"));
        sic.add(new SelectorItemInfo("adjustInterestWay_ele"));
        sic.add(new SelectorItemInfo("adjustInterestTime_ele"));
        sic.add(new SelectorItemInfo("taxerTyper"));
        sic.add(new SelectorItemInfo("dept.name"));
        sic.add(new SelectorItemInfo("isElectronicInvoice"));
        sic.add(new SelectorItemInfo("easClose"));
        sic.add(new SelectorItemInfo("departStr"));
        sic.add(new SelectorItemInfo("bizDepartStr"));
        sic.add(new SelectorItemInfo("subBizDepartStr"));
        sic.add(new SelectorItemInfo("bizTypeDisplay.name"));
        sic.add(new SelectorItemInfo("changeDate"));
        sic.add(new SelectorItemInfo("tenantStr"));
        sic.add(new SelectorItemInfo("receDate"));
        sic.add(new SelectorItemInfo("province"));
        sic.add(new SelectorItemInfo("refFeeType"));
        return sic;
    }            protected java.util.List getQuerySorterFields() 
    { 
        java.util.List sorterFieldList = new ArrayList(); 
        sorterFieldList.add("number"); 
        sorterFieldList.add("company.name"); 
        sorterFieldList.add("bizDate"); 
        sorterFieldList.add("version"); 
        return sorterFieldList; 
    } 
    protected java.util.List getQueryPKFields() 
    { 
        java.util.List pkList = new ArrayList(); 
        pkList.add("id"); 
        return pkList;
    }
    	

    /**
     * output actionRemove_actionPerformed method
     */
    public void actionRemove_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRemove_actionPerformed(e);
    }
    	

    /**
     * output actionTDPrint_actionPerformed method
     */
    public void actionTDPrint_actionPerformed(ActionEvent e) throws Exception
    {
        checkSelected();        
    	ArrayList idList =super.getSelectedIdValues();
        if (idList == null || idList.size() == 0 || getTDQueryPK() == null || getTDFileName() == null)
            return;
        com.kingdee.bos.ctrl.reportone.r1.print.data.AbstractPrintDataProvider data = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.DefaultNoteDataProvider(idList,getTDQueryPK());
        com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper appHlp = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper();
        appHlp.print(getTDFileName(), data, javax.swing.SwingUtilities.getWindowAncestor(this));
    }
    	

    /**
     * output actionTDPrintPreview_actionPerformed method
     */
    public void actionTDPrintPreview_actionPerformed(ActionEvent e) throws Exception
    {
        checkSelected();
    	ArrayList idList =super.getSelectedIdValues();
        if (idList == null || idList.size() == 0 || getTDQueryPK() == null || getTDFileName() == null)
            return;
        com.kingdee.bos.ctrl.reportone.r1.print.data.AbstractPrintDataProvider data = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.DefaultNoteDataProvider(idList,getTDQueryPK());
        com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper appHlp = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper();
        appHlp.printPreview(getTDFileName(), data, javax.swing.SwingUtilities.getWindowAncestor(this));
    }
    	

    /**
     * output actionAdjustInvoiceInfo_actionPerformed method
     */
    public void actionAdjustInvoiceInfo_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionBizClose_actionPerformed method
     */
    public void actionBizClose_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionBizCancel_actionPerformed method
     */
    public void actionBizCancel_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionBizChange_actionPerformed method
     */
    public void actionBizChange_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionStart_actionPerformed method
     */
    public void actionStart_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionSpecialChange_actionPerformed method
     */
    public void actionSpecialChange_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionRentChange_actionPerformed method
     */
    public void actionRentChange_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionBillEdit_actionPerformed method
     */
    public void actionBillEdit_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionExportDate_actionPerformed method
     */
    public void actionExportDate_actionPerformed(ActionEvent e) throws Exception
    {
    }
    	

    /**
     * output actionImportDataNew_actionPerformed method
     */
    public void actionImportDataNew_actionPerformed(ActionEvent e) throws Exception
    {
    }
	public RequestContext prepareActionRemove(IItemAction itemAction) throws Exception {
			RequestContext request = super.prepareActionRemove(itemAction);		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionRemove() {
    	return false;
    }
	public RequestContext prepareActionTDPrint(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionTDPrint() {
    	return false;
    }
	public RequestContext prepareActionTDPrintPreview(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionTDPrintPreview() {
    	return false;
    }
	public RequestContext prepareActionAdjustInvoiceInfo(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionAdjustInvoiceInfo() {
    	return false;
    }
	public RequestContext prepareActionBizClose(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionBizClose() {
    	return false;
    }
	public RequestContext prepareActionBizCancel(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionBizCancel() {
    	return false;
    }
	public RequestContext prepareActionBizChange(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionBizChange() {
    	return false;
    }
	public RequestContext prepareActionStart(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionStart() {
    	return false;
    }
	public RequestContext prepareActionSpecialChange(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionSpecialChange() {
    	return false;
    }
	public RequestContext prepareActionRentChange(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionRentChange() {
    	return false;
    }
	public RequestContext prepareActionBillEdit(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionBillEdit() {
    	return false;
    }
	public RequestContext prepareActionExportDate(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionExportDate() {
    	return false;
    }
	public RequestContext prepareActionImportDataNew(IItemAction itemAction) throws Exception {
			RequestContext request = new RequestContext();		
		if (request != null) {
    		request.setClassName(getUIHandlerClassName());
		}
		return request;
    }
	
	public boolean isPrepareActionImportDataNew() {
    	return false;
    }

    /**
     * output ActionTDPrint class
     */     
    protected class ActionTDPrint extends ItemAction {     
    
        public ActionTDPrint()
        {
            this(null);
        }

        public ActionTDPrint(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            _tempStr = resHelper.getString("ActionTDPrint.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionTDPrint.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionTDPrint.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionTDPrint", "actionTDPrint_actionPerformed", e);
        }
    }

    /**
     * output ActionTDPrintPreview class
     */     
    protected class ActionTDPrintPreview extends ItemAction {     
    
        public ActionTDPrintPreview()
        {
            this(null);
        }

        public ActionTDPrintPreview(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            _tempStr = resHelper.getString("ActionTDPrintPreview.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionTDPrintPreview.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionTDPrintPreview.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionTDPrintPreview", "actionTDPrintPreview_actionPerformed", e);
        }
    }

    /**
     * output ActionAdjustInvoiceInfo class
     */     
    protected class ActionAdjustInvoiceInfo extends ItemAction {     
    
        public ActionAdjustInvoiceInfo()
        {
            this(null);
        }

        public ActionAdjustInvoiceInfo(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionAdjustInvoiceInfo.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionAdjustInvoiceInfo.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionAdjustInvoiceInfo.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionAdjustInvoiceInfo", "actionAdjustInvoiceInfo_actionPerformed", e);
        }
    }

    /**
     * output ActionBizClose class
     */     
    protected class ActionBizClose extends ItemAction {     
    
        public ActionBizClose()
        {
            this(null);
        }

        public ActionBizClose(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionBizClose.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBizClose.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBizClose.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionBizClose", "actionBizClose_actionPerformed", e);
        }
    }

    /**
     * output ActionBizCancel class
     */     
    protected class ActionBizCancel extends ItemAction {     
    
        public ActionBizCancel()
        {
            this(null);
        }

        public ActionBizCancel(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionBizCancel.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBizCancel.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBizCancel.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionBizCancel", "actionBizCancel_actionPerformed", e);
        }
    }

    /**
     * output ActionBizChange class
     */     
    protected class ActionBizChange extends ItemAction {     
    
        public ActionBizChange()
        {
            this(null);
        }

        public ActionBizChange(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionBizChange.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBizChange.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBizChange.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionBizChange", "actionBizChange_actionPerformed", e);
        }
    }

    /**
     * output ActionStart class
     */     
    protected class ActionStart extends ItemAction {     
    
        public ActionStart()
        {
            this(null);
        }

        public ActionStart(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionStart.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionStart.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionStart.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionStart", "actionStart_actionPerformed", e);
        }
    }

    /**
     * output ActionSpecialChange class
     */     
    protected class ActionSpecialChange extends ItemAction {     
    
        public ActionSpecialChange()
        {
            this(null);
        }

        public ActionSpecialChange(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionSpecialChange.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSpecialChange.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionSpecialChange.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionSpecialChange", "actionSpecialChange_actionPerformed", e);
        }
    }

    /**
     * output ActionRentChange class
     */     
    protected class ActionRentChange extends ItemAction {     
    
        public ActionRentChange()
        {
            this(null);
        }

        public ActionRentChange(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionRentChange.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionRentChange.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionRentChange.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionRentChange", "actionRentChange_actionPerformed", e);
        }
    }

    /**
     * output ActionBillEdit class
     */     
    protected class ActionBillEdit extends ItemAction {     
    
        public ActionBillEdit()
        {
            this(null);
        }

        public ActionBillEdit(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionBillEdit.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBillEdit.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionBillEdit.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionBillEdit", "actionBillEdit_actionPerformed", e);
        }
    }

    /**
     * output ActionExportDate class
     */     
    protected class ActionExportDate extends ItemAction {     
    
        public ActionExportDate()
        {
            this(null);
        }

        public ActionExportDate(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionExportDate.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionExportDate.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionExportDate.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionExportDate", "actionExportDate_actionPerformed", e);
        }
    }

    /**
     * output ActionImportDataNew class
     */     
    protected class ActionImportDataNew extends ItemAction {     
    
        public ActionImportDataNew()
        {
            this(null);
        }

        public ActionImportDataNew(IUIObject uiObject)
        {     
		super(uiObject);     
        
            String _tempStr = null;
            this.setEnabled(false);
            _tempStr = resHelper.getString("ActionImportDataNew.SHORT_DESCRIPTION");
            this.putValue(ItemAction.SHORT_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImportDataNew.LONG_DESCRIPTION");
            this.putValue(ItemAction.LONG_DESCRIPTION, _tempStr);
            _tempStr = resHelper.getString("ActionImportDataNew.NAME");
            this.putValue(ItemAction.NAME, _tempStr);
        }

        public void actionPerformed(ActionEvent e)
        {
        	getUIContext().put("ORG.PK", getOrgPK(this));
            innerActionPerformed("eas", AbstractTenantContractListUI.this, "ActionImportDataNew", "actionImportDataNew_actionPerformed", e);
        }
    }

    /**
     * output getMetaDataPK method
     */
    public IMetaDataPK getMetaDataPK()
    {
        return new MetaDataPK("com.kingdee.eas.custom.businessbills.client", "TenantContractListUI");
    }
    /**
     * output isBindWorkFlow method
     */
    public boolean isBindWorkFlow()
    {
        return true;
    }

    /**
     * output getEditUIName method
     */
    protected String getEditUIName()
    {
        return com.kingdee.eas.custom.businessbills.client.TenantContractEditUI.class.getName();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.businessbills.TenantContractFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected IObjectValue createNewData()
    {
        com.kingdee.eas.custom.businessbills.TenantContractInfo objectValue = new com.kingdee.eas.custom.businessbills.TenantContractInfo();		
        return objectValue;
    }

    /**
     * output getMergeColumnKeys method
     */
    public String[] getMergeColumnKeys()
    {
        return new String[] {"company.name","status","number","version","tenant.name","tenBizType.name","bizTypeDisplay.name","department.name","startDate","endDate","package","packageDate","euipment","initialPayment","deposit","consult","charge","rebate","totalRent","totalInterest","hirePurchase","otherAmount","premiumIn","premiumOut","otherOut","suppliers","supplier.name","province","dept.name","departStr","bizDepartStr","subBizDepartStr","adjustInterestWay","adjustInterestTime","interestRate","IRR","industryG1","industryG2","industryG3","id","bizDate","netfinancing","totalInterestNoTax","publishDate","exportDate","exportRate","interestState","name","subDepartment.name","Investment","isLast","isCheck","payType","depart.name","eleasingId","sourceSys","invType","address","taxCoding","openBank","cardBank","telephone","XIRR","importDate","relateBizNo","isNotShare","alsoRentInt","IRR_ele","XIRR_ele","interestRate_ele","adjustInterestWay_ele","adjustInterestTime_ele","taxerTyper","isElectronicInvoice","easClose","isImport","changeDate","projectNum","project.name","projectName","projectNumber","tenantStr","receDate","refFeeType"};
    }



	protected String getTDFileName() {
    	return "/bim/custom/businessbills/TenantContract";
	}
    protected IMetaDataPK getTDQueryPK() {
    	return new MetaDataPK("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");
	}

}