/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

import org.apache.log4j.Logger;

import com.kingdee.bos.ctrl.kdf.table.KDTSelectManager;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.DateUtil;
import com.kingdee.eas.custom.bills.ContractPackageCollection;
import com.kingdee.eas.custom.bills.ContractPackageFactory;
import com.kingdee.eas.custom.bills.ContractPackageInfo;
import com.kingdee.eas.custom.client.DateSelectDialog;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.scm.im.inv.client.InvClientUtils;
import com.kingdee.eas.tools.datatask.DatataskParameter;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class ContractPackageListUI extends AbstractContractPackageListUI
{
	private static final Logger logger = CoreUIObject.getLogger(ContractPackageListUI.class);
	KDWorkButton btnReturnTable = new KDWorkButton();

	/**
	 * output class constructor
	 */
	public ContractPackageListUI() throws Exception
	{
		super();
	}

	@Override
	protected String getEditUIModal() {
		return "com.kingdee.eas.base.uiframe.client.UINewTabFactory";
	}

	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		//    	this.menuBar.setVisible(false);
		this.actionAttachment.setVisible(false);
		this.actionAuditResult.setVisible(false);
		this.tblMain.getGroupManager().setGroup(false);
		//    	this.menuItemImportData.setVisible(true);
		//this.actionRemove.setVisible(true);
		
		btnReturnTable.setVisible(true);
		btnReturnTable.setEnabled(true);
		btnReturnTable.setName("btnReturnTable");
		btnReturnTable.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		btnReturnTable.setText("回表");
		btnReturnTable.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				returnTable();
			}
		});
	}
	
	@Override
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnReturnTable);
	}
	
	private ContractPackageInfo getContractPackageInfoById(String id) throws Exception {
    	EntityViewInfo evInfo = new EntityViewInfo();
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(new FilterItemInfo("id", id));
		evInfo.setFilter(filter);
		evInfo.getSelector().add(new SelectorItemInfo("*"));
		ContractPackageCollection coll = ContractPackageFactory.getRemoteInstance().getContractPackageCollection(evInfo);
		if (coll.size() < 1)
			return null;
		return coll.get(0);
    }
	
	private void returnTable() {
		try {
			this.tblMain.getSelectManager().setSelectMode(KDTSelectManager.ROW_SELECT);
	    	int idx = this.tblMain.getSelectManager().getActiveRowIndex();
	    	String id = (String) this.tblMain.getCell(idx, "id").getValue();
	    	ContractPackageInfo info = this.getContractPackageInfoById(id);
	    	if(info == null) {
	    		MsgBox.showError("数据库中不存在该条数据,请确认！");
				return;
	    	}
	    	if(info.getBackDate() != null) {
	    		MsgBox.showError("回表日不为空，不能操作本条数据！");
				return;
	    	}
			//
			IUIWindow uiWindow = UIFactory.createUIFactory(
	    			UIFactoryName.MODEL).create(
	    					"com.kingdee.eas.custom.client.DateSelectDialog",new HashMap());
	    	DateSelectDialog dialog = (DateSelectDialog)uiWindow.getUIObject();
	    	uiWindow.show();
	    	//
	    	Date chooseDate = (Date) dialog.getPageData().get("chooseDate");
	    	if(chooseDate == null) return;
	    	String msg = "";
	    	String todayMonth = DateUtil.convert2String(new Date(), "yyyyMM");
	    	String chooseMonth = DateUtil.convert2String(chooseDate, "yyyyMM");
	    	msg += "回表日期：" + DateUtil.convert2String(chooseDate, "yyyy-MM-dd");
	    	msg += "单据更新日期从：" + DateUtil.convert2String(chooseDate, "yyyy-MM")+"-01\n \n";
	    	if(todayMonth.compareTo(chooseMonth) > 0) {
	    		msg += "【警告：您选择了以往的月份，会从您选择的月份更新单据的出表状态】\n \n";
	    	}
	    	msg += "1、该操作将设置本资产包内所有合同的回表日期，并清除出表日期字段；\n" +
			"2、该操作将设置本资产包内所有合同**所选月份至今**所发生的收款核销单、收款核销红冲单、预收核销单、预收核销红冲单、开票单中是否出表状态为“否”。\n \n";
	    	if(MsgBox.OK != MsgBox.showConfirm2(msg)) {
	    		return;
	    	}
	    	//
	    	String chooseFrom = chooseMonth + "01";
	    	Date chooseFromDate = DateUtil.convert2Date(chooseFrom, "yyyyMMdd");
	    	FMIsqlFacadeFactory.getRemoteInstance().executeSql("{call cp_ReturnTable(?,?,?)}", new Object[]{
	    			info.getId().toString(), 
	    			new java.sql.Date(chooseDate.getTime()), 
	    			new java.sql.Date(chooseFromDate.getTime())
	    	});
	    	MsgBox.showInfo("回表操作成功");
	    	this.refreshList();
	    	
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
	}

	@Override
	protected void beforeExcutQuery(EntityViewInfo ev) {
		SorterItemCollection sortCol = new SorterItemCollection();
		SorterItemInfo sort1 = new SorterItemInfo("packetDate");		
		sort1.setSortType(SortType.DESCEND);
		sortCol.add(sort1);
		ev.setSorter(sortCol);
		ev.getSorter().add(new SorterItemInfo("packetDate"));
		super.beforeExcutQuery(ev);
	}

	/**
	 * output tblMain_tableClicked method
	 */
	protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
	{
		super.tblMain_tableClicked(e);
	}

	@Override
	public void actionExportData_actionPerformed(ActionEvent e)
	throws Exception {
		super.actionExportData_actionPerformed(e);
	}

	@Override
	public void actionImportData_actionPerformed(ActionEvent e)
	throws Exception {
		super.actionImportData_actionPerformed(e);
	}
    

	@Override
	protected ArrayList getImportParam() {
		DatataskParameter param = new DatataskParameter();
		param.solutionName = "eas.cus.contractPackage";
		param.alias = InvClientUtils.getResource("合同封包");
		ArrayList paramList = new ArrayList();
		paramList.add(param);
		return paramList;
	}
	
    @Override
    protected FilterInfo getDefaultFilterForQuery() {
    	FilterInfo filter = new FilterInfo();
    	CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
    	String id=companyFI.getId().toString();
    	String longName = companyFI.getLongNumber().toString()+"%";
    	//是否是虚体 
    	//是：true 否：false 
    	if(!companyFI.isIsBizUnit()){
    		filter.getFilterItems().add(new FilterItemInfo("CU.longNumber" ,longName , CompareType.LIKE));
    	}else{
    		filter.getFilterItems().add(new FilterItemInfo("CU.id" ,id , CompareType.EQUALS));
    	}
    	return filter;
//    	return super.getDefaultFilterForQuery();
    }
	
	/**
	 * output tblMain_tableSelectChanged method
	 */
	protected void tblMain_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
	{
		super.tblMain_tableSelectChanged(e);
	}


	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.bills.ContractPackageFactory.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.bills.ContractPackageInfo objectValue = new com.kingdee.eas.custom.bills.ContractPackageInfo();

		return objectValue;
	}

}