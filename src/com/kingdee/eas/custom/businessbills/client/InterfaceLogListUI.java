/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.client;

import java.awt.Container;
import java.awt.Frame;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.actions.ActionDelete;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.IQueryExecutor;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import com.kingdee.eas.framework.*;

/**
 * output class name
 */
public class InterfaceLogListUI extends AbstractInterfaceLogListUI
{
	private static final Logger logger = CoreUIObject.getLogger(InterfaceLogListUI.class);

	/**
	 * output class constructor
	 */
	public InterfaceLogListUI() throws Exception
	{
		super();
	}
	@Override
	protected String getEditUIModal() {
		// TODO Auto-generated method stub
		return "com.kingdee.eas.base.uiframe.client.UINewTabFactory";
	}
	/**
	 * output storeFields method
	 */

	public void onLoad() throws Exception {

		super.onLoad();
		actionRedo.setEnabled(true);
		actionAuditResult.setVisible(false);
		actionPrint.setVisible(false);
		actionAttachment.setVisible(false);
		Object obj = getUIContext().get("UIClassParam") ;

		if(obj!=null&&"test".equals(obj.toString())){
			actionAddNew.setEnabled(true);
			actionRemove.setEnabled(true);
			actionEdit.setEnabled(true);
			
			tblMain.getColumn("createTime").getStyleAttributes().setHided(false);
		}
		else{
			actionAddNew.setVisible(false);
			actionRemove.setVisible(false);
			actionEdit.setVisible(false);
			tblMain.getColumn("isTest").getStyleAttributes().setHided(true);
			tblMain.getColumn("isPartSuccess").getStyleAttributes().setHided(true); 
			tblMain.getColumn("description").getStyleAttributes().setHided(true); 
		}

		tblMain.getColumn("revDate").getStyleAttributes().setHided(false); 
		this.menuEdit.setVisible(false);
		
		KDWorkButton btnExportBySelect = new KDWorkButton();
		btnExportBySelect.setText("按条件导出");
		btnExportBySelect.setIcon(com.kingdee.eas.util.client.EASResource.getIcon("imgTbtn_output"));
        toolBar.add(btnExportBySelect, 6);
        btnExportBySelect.setVisible(true);//设置可见
        btnExportBySelect.setEnabled(true);
        btnExportBySelect.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				String  uiName = "com.kingdee.eas.custom.businessbills.client.InterfaceLogExportUI";
				IUIWindow uiWindow;
				try {
					uiWindow = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
							uiName, new HashMap(), null, oprtState);
					uiWindow.show();
				} catch (UIException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
//				DrugFormSelectUI selectUI = (DrugFormSelectUI) uiWindow;
				
				
			}});
      //获取排序器
        SorterItemCollection sort = new SorterItemCollection();
        SorterItemInfo sort1 = new SorterItemInfo("revDate");
		sort1.setSortType(SortType.DESCEND);
		sort.add(sort1);
		getMainQuery().setSorter(sort);
	};

	@Override
	protected FilterInfo getDefaultFilterForQuery() {
		FilterInfo filter = new FilterInfo();
		CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
		String id=companyFI.getId().toString();
		String longName = companyFI.getLongNumber().toString()+"%";
		//日志在任何组织下，都能查看到全部
		filter.getFilterItems().add(new FilterItemInfo("CU.longNumber" ,null , CompareType.NOTEQUALS));
		return filter;
		//     	return super.getDefaultFilterForQuery();
	}

	public void storeFields()
	{
		super.storeFields();
	}
	@Override
	protected IQueryExecutor getQueryExecutor(IMetaDataPK arg0,
			EntityViewInfo arg1) {



		Object obj = getUIContext().get("UIClassParam");

		if(obj!=null&&"test".equals(obj.toString())){	//IT入口显示全部

//			SorterItemCollection sc=new SorterItemCollection();
//
//			SorterItemInfo dateSort=new SorterItemInfo("bizDate");
//			dateSort.setSortType(SortType.DESCEND);
//			sc.add(dateSort);
//			sc.add(new SorterItemInfo("number"));
//			sc.add(new SorterItemInfo("isTest"));
//			arg1.setSorter(sc);
		}
		else{ 

			//非IT入口显示一部分
			//SorterItemCollection sc=new SorterItemCollection();
			//	sc.add(new SorterItemInfo("number"));
			//	arg1.setSorter(sc);
			FilterInfo filter = new FilterInfo();
			//filter.getFilterItems().add(new FilterItemInfo("errorType","正常",CompareType.EQUALS));
			filter.getFilterItems().add(new FilterItemInfo("isShowError",true,CompareType.EQUALS));
			try{
				arg1.getFilter().mergeFilter(filter, "AND");

			}catch(Exception e){

			}
		}

		// TODO Auto-generated method stub
		return super.getQueryExecutor(arg0, arg1);
	}

	@Override
	protected void prepareUIContext(UIContext uiContext, ActionEvent e) {
		// TODO Auto-generated method stub
		if(getUIContext().containsKey("UIClassParam")&&getUIContext().get("UIClassParam")!=null)
		{uiContext.put("UIClassParam", getUIContext().get("UIClassParam"));}
		super.prepareUIContext(uiContext, e);
	}

	@Override
	public void actionRedo_actionPerformed(ActionEvent e) throws Exception {
		// TODO Auto-generated method stub

		if(this.getSelectedIdValues().size()<=0){
			com.kingdee.eas.rptclient.newrpt.util.MsgBox.showWarning("请先选择行");
			this.abort();
		}
		else{


			final ArrayList idlist=this.getSelectedIdValues();
			LongTimeDialog  myDialog = new LongTimeDialog(new Frame());
			myDialog.setTitle("接口日志");


			((JLabel)myDialog.getContentPane().getComponent(1)).setText("正在重新执行报文......");
			myDialog.setLongTimeTask(new ILongTimeTask() {
				public Object exec() throws Exception {
                    int skipCount=0;
					int count=0;
					StringBuffer sb = new StringBuffer();
					try{
						InterfaceLogCollection ic=new InterfaceLogCollection();
						for(int i=0;i<idlist.size();i++)
						{
							Object obj=idlist.get(i);
							InterfaceLogInfo ii=InterfaceLogFactory.getRemoteInstance().getInterfaceLogInfo("where id='"+obj+"'");
							ic.add(ii);

						}
						ic.sort("createTime");
						for(int i=0;i<ic.size();i++){
							InterfaceLogInfo ii=ic.get(i);
							if(ii.isIsTest()||ii.isIsSuccess()||ii.isIsPartSuccess()||ii.isIsSub()){
								count++;
								skipCount++;
								continue;
							}
							InterfaceLogFactory.getRemoteInstance().redo(ii);
							count++;
						}
					}catch(Exception ee){
						sb.append("第"+(count)+"条重新执行报文失败：").append(ee.getMessage());
						return false;
					}
					sb.append("重新调用完成，共"+count+"条"+(skipCount>0?"，其中"+skipCount+"条不满足调用条件，已跳过":""));
					return true;
				}

				//				@Override
				public void afterExec(Object arg0) throws Exception {
					// TODOStringBuffer resultMsg = (StringBuffer) obj;

				}});
			myDialog.show();
		}

		super.actionRedo_actionPerformed(e);
		this.refresh(e);

	}

	/**
	 * output tblMain_tableClicked method
	 */
	protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
	{
		super.tblMain_tableClicked(e);
	}

	/**
	 * output tblMain_tableSelectChanged method
	 */
	protected void tblMain_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
	{
		super.tblMain_tableSelectChanged(e);
	}

	/**
	 * output menuItemImportData_actionPerformed method
	 */
	protected void menuItemImportData_actionPerformed(java.awt.event.ActionEvent e) throws Exception
	{
		super.menuItemImportData_actionPerformed(e);
	}

	/**
	 * output actionPageSetup_actionPerformed
	 */
	public void actionPageSetup_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPageSetup_actionPerformed(e);
	}

	/**
	 * output actionExitCurrent_actionPerformed
	 */
	public void actionExitCurrent_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExitCurrent_actionPerformed(e);
	}

	/**
	 * output actionHelp_actionPerformed
	 */
	public void actionHelp_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionHelp_actionPerformed(e);
	}

	/**
	 * output actionAbout_actionPerformed
	 */
	public void actionAbout_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAbout_actionPerformed(e);
	}

	/**
	 * output actionOnLoad_actionPerformed
	 */
	public void actionOnLoad_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionOnLoad_actionPerformed(e);
	}

	/**
	 * output actionSendMessage_actionPerformed
	 */
	public void actionSendMessage_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionSendMessage_actionPerformed(e);
	}

	/**
	 * output actionCalculator_actionPerformed
	 */
	public void actionCalculator_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCalculator_actionPerformed(e);
	}

	/**
	 * output actionExport_actionPerformed
	 */
	public void actionExport_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExport_actionPerformed(e);
	}

	/**
	 * output actionExportSelected_actionPerformed
	 */
	public void actionExportSelected_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExportSelected_actionPerformed(e);
	}

	/**
	 * output actionRegProduct_actionPerformed
	 */
	public void actionRegProduct_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionRegProduct_actionPerformed(e);
	}

	/**
	 * output actionPersonalSite_actionPerformed
	 */
	public void actionPersonalSite_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPersonalSite_actionPerformed(e);
	}

	/**
	 * output actionProcductVal_actionPerformed
	 */
	public void actionProcductVal_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionProcductVal_actionPerformed(e);
	}

	/**
	 * output actionExportSave_actionPerformed
	 */
	public void actionExportSave_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExportSave_actionPerformed(e);
	}

	/**
	 * output actionExportSelectedSave_actionPerformed
	 */
	public void actionExportSelectedSave_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExportSelectedSave_actionPerformed(e);
	}

	/**
	 * output actionKnowStore_actionPerformed
	 */
	public void actionKnowStore_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionKnowStore_actionPerformed(e);
	}

	/**
	 * output actionAnswer_actionPerformed
	 */
	public void actionAnswer_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAnswer_actionPerformed(e);
	}

	/**
	 * output actionRemoteAssist_actionPerformed
	 */
	public void actionRemoteAssist_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionRemoteAssist_actionPerformed(e);
	}

	/**
	 * output actionPopupCopy_actionPerformed
	 */
	public void actionPopupCopy_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPopupCopy_actionPerformed(e);
	}

	/**
	 * output actionHTMLForMail_actionPerformed
	 */
	public void actionHTMLForMail_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionHTMLForMail_actionPerformed(e);
	}

	/**
	 * output actionExcelForMail_actionPerformed
	 */
	public void actionExcelForMail_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExcelForMail_actionPerformed(e);
	}

	/**
	 * output actionHTMLForRpt_actionPerformed
	 */
	public void actionHTMLForRpt_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionHTMLForRpt_actionPerformed(e);
	}

	/**
	 * output actionExcelForRpt_actionPerformed
	 */
	public void actionExcelForRpt_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExcelForRpt_actionPerformed(e);
	}

	/**
	 * output actionLinkForRpt_actionPerformed
	 */
	public void actionLinkForRpt_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionLinkForRpt_actionPerformed(e);
	}

	/**
	 * output actionPopupPaste_actionPerformed
	 */
	public void actionPopupPaste_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPopupPaste_actionPerformed(e);
	}

	/**
	 * output actionToolBarCustom_actionPerformed
	 */
	public void actionToolBarCustom_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionToolBarCustom_actionPerformed(e);
	}

	/**
	 * output actionCloudFeed_actionPerformed
	 */
	public void actionCloudFeed_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCloudFeed_actionPerformed(e);
	}

	/**
	 * output actionCloudShare_actionPerformed
	 */
	public void actionCloudShare_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCloudShare_actionPerformed(e);
	}

	/**
	 * output actionCloudScreen_actionPerformed
	 */
	public void actionCloudScreen_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCloudScreen_actionPerformed(e);
	}

	/**
	 * output actionXunTongFeed_actionPerformed
	 */
	public void actionXunTongFeed_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionXunTongFeed_actionPerformed(e);
	}

	/**
	 * output actionAddNew_actionPerformed
	 */
	public void actionAddNew_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAddNew_actionPerformed(e);
	}

	/**
	 * output actionView_actionPerformed
	 */
	public void actionView_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionView_actionPerformed(e);
	}

	/**
	 * output actionEdit_actionPerformed
	 */
	public void actionEdit_actionPerformed(ActionEvent e) throws Exception
	{
		if(tblMain.getSelectManager().getActiveRowIndex()>=0){
			Object obj=tblMain.getRow(tblMain.getSelectManager().getActiveRowIndex()).getCell("isTest").getValue();
			if(obj instanceof Boolean){
				if(!(Boolean)obj)
				{
					com.kingdee.eas.rptclient.newrpt.util.MsgBox.showWarning("非IT新增数据不可修改");
					this.abort();
				}
			}
		}
		super.actionEdit_actionPerformed(e);
	}

	/**
	 * output actionRemove_actionPerformed
	 */
	public void actionRemove_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionRemove_actionPerformed(e);
	}

	/**
	 * output actionRefresh_actionPerformed
	 */
	public void actionRefresh_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionRefresh_actionPerformed(e);
	}

	/**
	 * output actionPrint_actionPerformed
	 */
	public void actionPrint_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPrint_actionPerformed(e);
	}

	/**
	 * output actionPrintPreview_actionPerformed
	 */
	public void actionPrintPreview_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPrintPreview_actionPerformed(e);
	}

	/**
	 * output actionLocate_actionPerformed
	 */
	public void actionLocate_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionLocate_actionPerformed(e);
	}

	/**
	 * output actionQuery_actionPerformed
	 */
	public void actionQuery_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionQuery_actionPerformed(e);
	}

	/**
	 * output actionImportData_actionPerformed
	 */
	public void actionImportData_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionImportData_actionPerformed(e);
	}

	/**
	 * output actionAttachment_actionPerformed
	 */
	public void actionAttachment_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAttachment_actionPerformed(e);
	}

	/**
	 * output actionExportData_actionPerformed
	 */
	public void actionExportData_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionExportData_actionPerformed(e);
	}

	/**
	 * output actionToExcel_actionPerformed
	 */
	public void actionToExcel_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionToExcel_actionPerformed(e);
	}

	/**
	 * output actionStartWorkFlow_actionPerformed
	 */
	public void actionStartWorkFlow_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionStartWorkFlow_actionPerformed(e);
	}

	/**
	 * output actionPublishReport_actionPerformed
	 */
	public void actionPublishReport_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionPublishReport_actionPerformed(e);
	}

	/**
	 * output actionCancel_actionPerformed
	 */
	public void actionCancel_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCancel_actionPerformed(e);
	}

	/**
	 * output actionCancelCancel_actionPerformed
	 */
	public void actionCancelCancel_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCancelCancel_actionPerformed(e);
	}

	/**
	 * output actionQueryScheme_actionPerformed
	 */
	public void actionQueryScheme_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionQueryScheme_actionPerformed(e);
	}

	/**
	 * output actionCreateTo_actionPerformed
	 */
	public void actionCreateTo_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCreateTo_actionPerformed(e);
	}

	/**
	 * output actionCopyTo_actionPerformed
	 */
	public void actionCopyTo_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionCopyTo_actionPerformed(e);
	}

	/**
	 * output actionTraceUp_actionPerformed
	 */
	public void actionTraceUp_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionTraceUp_actionPerformed(e);
	}

	/**
	 * output actionTraceDown_actionPerformed
	 */
	public void actionTraceDown_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionTraceDown_actionPerformed(e);
	}

	/**
	 * output actionVoucher_actionPerformed
	 */
	public void actionVoucher_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionVoucher_actionPerformed(e);
	}

	/**
	 * output actionDelVoucher_actionPerformed
	 */
	public void actionDelVoucher_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionDelVoucher_actionPerformed(e);
	}

	/**
	 * output actionAuditResult_actionPerformed
	 */
	public void actionAuditResult_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionAuditResult_actionPerformed(e);
	}

	/**
	 * output actionViewDoProccess_actionPerformed
	 */
	public void actionViewDoProccess_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionViewDoProccess_actionPerformed(e);
	}

	/**
	 * output actionMultiapprove_actionPerformed
	 */
	public void actionMultiapprove_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionMultiapprove_actionPerformed(e);
	}

	/**
	 * output actionNextPerson_actionPerformed
	 */
	public void actionNextPerson_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionNextPerson_actionPerformed(e);
	}

	/**
	 * output actionWorkFlowG_actionPerformed
	 */
	public void actionWorkFlowG_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionWorkFlowG_actionPerformed(e);
	}

	/**
	 * output actionSendSmsMessage_actionPerformed
	 */
	public void actionSendSmsMessage_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionSendSmsMessage_actionPerformed(e);
	}

	/**
	 * output actionSignature_actionPerformed
	 */
	public void actionSignature_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionSignature_actionPerformed(e);
	}

	/**
	 * output actionWorkflowList_actionPerformed
	 */
	public void actionWorkflowList_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionWorkflowList_actionPerformed(e);
	}

	/**
	 * output actoinViewSignature_actionPerformed
	 */
	public void actoinViewSignature_actionPerformed(ActionEvent e) throws Exception
	{
		super.actoinViewSignature_actionPerformed(e);
	}

	/**
	 * output actionNumberSign_actionPerformed
	 */
	public void actionNumberSign_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionNumberSign_actionPerformed(e);
	}

	/**
	 * output actionTDPrint_actionPerformed
	 */
	public void actionTDPrint_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionTDPrint_actionPerformed(e);
	}

	/**
	 * output actionTDPrintPreview_actionPerformed
	 */
	public void actionTDPrintPreview_actionPerformed(ActionEvent e) throws Exception
	{
		super.actionTDPrintPreview_actionPerformed(e);
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.businessbills.InterfaceLogFactory.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.businessbills.InterfaceLogInfo objectValue = new com.kingdee.eas.custom.businessbills.InterfaceLogInfo();

		return objectValue;
	}

}