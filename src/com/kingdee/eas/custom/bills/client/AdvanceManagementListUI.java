/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIFactory;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.commonquery.client.CommonQueryDialog;
import com.kingdee.eas.base.commonquery.client.CustomerQueryPanel;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.util.BizNumberF7Util;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.scm.common.client.SCMPromptBoxFactory;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class AdvanceManagementListUI extends AbstractAdvanceManagementListUI
{
    private static final Logger logger = CoreUIObject.getLogger(AdvanceManagementListUI.class);
    CustomerQueryPanel filterUI;
    /**
     * output class constructor
     */
    public AdvanceManagementListUI() throws Exception
    {
        super();
        //20191114界面修改
        tblMain.getColumn("entrys.bankAccountName.bankSimpleName").setWidth(180);
        tblMain.getColumn("entrys.supplier.name").setWidth(180);
        actProVoucher.setEnabled(true);
        actProVoucher.setVisible(true);
        actProVoucher.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        actProVoucher.addActionListener(new ActionListener(){
//			@Override
			public void actionPerformed(ActionEvent e) {
				LongTimeDialog  dialog = new LongTimeDialog(new Frame());
				dialog.setTitle("生成预制证");
				((JLabel)dialog.getContentPane().getComponent(1)).setText("正在生成预制证......");
				dialog.setLongTimeTask(new ILongTimeTask() {
					public Object exec() throws Exception {
						//选择的单据元素
						checkSelected();
						ArrayList<?> selectedIdValues = getSelectedIdValues();
						StringBuffer errorMsg = new StringBuffer();
						for (int i = 0; i < selectedIdValues.size(); i++) {
							String ID = selectedIdValues.get(i).toString();
							AdvanceManagementInfo amInfo = AdvanceManagementFactory.getRemoteInstance().getAdvanceManagementInfo("select *,entrys.* where id ='"+ID+"'");
							AdvanceManagementEntryInfo entryInfo = amInfo.getEntrys().get(0);
							//配置为不生成预制证
							if (amInfo.isIsActPro() ||  entryInfo.isNoToVoucher()) {
								errorMsg.append("所选单据无需生成预制证。\n注：（已配合其他单据生成预制证或配置不生成预制证）! \n");
							}else{
								String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(selectedIdValues.get(i).toString(),"Eleasing_BizChage_AdvanceManagement4XX",null);
								if (generateVoucherTemp.length() > 0) {
									errorMsg.append(generateVoucherTemp);
								}
							}
						}
						return errorMsg;
					}
					public void afterExec(Object obj) throws Exception {
						//反馈信息
						StringBuffer isSuccess = (StringBuffer) obj;
						if (isSuccess.length() > 0) {
							MsgBox.showDetailAndOK(null, "部分单据生成预制证失败，请查看详细信息！", isSuccess.toString(), 5);
						}else{
							MsgBox.showInfo("生成预制证成功！");
						}
					}
				});
				dialog.show();
			}
		});
    }

    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.kDWorkButtonOnlyToVoucher.setEnabled(true);
    	this.tblMain.getGroupManager().setGroup(false);
    	this.actionEdit.setVisible(false);
    	setTable();
    	tblMain.refresh();
    }
    @Override
    protected IRow appendFootRow() {
//    	KDTFootManager footRowManager = this.tblMain.getFootManager();
//        if (footRowManager == null) {
//         String total = EASResource.getString("com.kingdee.eas.framework.FrameWorkResource.Msg_Total");
//         footRowManager = new KDTFootManager(this.tblMain);
//         footRowManager.addFootView();
//         this.tblMain.setFootManager(footRowManager);
//         this.tblMain.getIndexColumn().setWidthAdjustMode((short) 1);
//         this.tblMain.getIndexColumn().setWidth(30);
//         footRowManager.addIndexText(0, total);
//        }
//        if (!isFootVisible()) {
//         footRowManager.getFoot().removeRow(0);
//         return null;
//        }
//        IRow footRow = footRowManager.getFootRow(0);
//        if (footRow == null) {
//         footRow = footRowManager.addFootRow(0);
//        }
//        super.appendFootRow();
//        return footRow;
        return super.appendFootRow();
    }
    @Override
    public void loadFields() {
    	super.loadFields();
    }
    
    @Override
    protected void beforeExcutQuery(EntityViewInfo ev) {
    	SorterItemCollection sortCol = new SorterItemCollection();
    	SorterItemInfo sort1 = new SorterItemInfo("entrys.eBankNumber");		
    	sort1.setSortType(SortType.DESCEND);
    	SorterItemInfo sort2 = new SorterItemInfo("lastUpdateTime");		
    	sort1.setSortType(SortType.DESCEND);
    	sortCol.add(sort1);
    	sortCol.add(sort2);
    	ev.setSorter(sortCol);
    	super.beforeExcutQuery(ev);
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
    
	private void setTable() {
		this.actionAttachment.setVisible(false);
    	this.actionAuditResult.setVisible(false);
    	this.tblMain.addHeadRow(0);
    	this.tblMain.getHeadRow(0).getCell(20).setValue("预收核销");
    	this.tblMain.getHeadRow(0).getCell(24).setValue("预收来源");
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 20, 0, 23);
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 24, 0, 27); 
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 16, 1, 16);
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 17, 1, 17);
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 18, 1, 18);
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 19, 1, 19);
	}
	
//    @Override
//    protected CommonQueryDialog initCommonQueryDialog() {
//    	CommonQueryDialog dialog = super.initCommonQueryDialog();
//    	dialog.setProcessor(new BizNumberF7Util(this));
//    	
//    	return dialog;
//
//    }
    /**
     * 获取自定义查询界面
     */
    @Override
    protected CommonQueryDialog initCommonQueryDialog() {
    	CommonQueryDialog dialog = super.initCommonQueryDialog();
    	dialog.setWidth(500);
    	dialog.setHeight(400);
    	dialog.setProcessor(new BizNumberF7Util(this));
    	try {
    		SCMPromptBoxFactory scmF7Factory =
    			new SCMPromptBoxFactory(getFilerUI(), getMainBizOrgType());
    		dialog.setPromptBoxFactory(scmF7Factory);
    		dialog.addUserPanel(getFilerUI());
    	} catch (Exception e) {
    	}
    	return dialog;
    }
    
    /**
     * 获取自定义查询框
     * @return
     * @throws Exception
     */
    private CustomerQueryPanel getFilerUI()throws Exception {
    		filterUI = new AdvanceFilterUI();
    		return filterUI;
 	}
    
    /**
     * 列表界面打开是否打开过滤
     */
    @Override
    protected boolean initDefaultFilter() {
    	return true;
    }
    
    
    @Override
    protected boolean isFootVisible() {
    	return true;
    }
    
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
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

    @Override
    protected void prepareUIContext(UIContext uiContext, ActionEvent e) {
    	//点击新增按钮（认领）  传递选中行参数
    	 if(e.getActionCommand()!=null){
    		 if(e.getActionCommand().equals("com.kingdee.eas.framework.client.AbstractListUI$ActionAddNew"))
         	{
    			 if(this.getSelectedIdValues().size()>0 && this.getSelectedIdValues().size()<2){
    				 String id=	this.getSelectedIdValues().get(0).toString();
    				 uiContext.put("advInfo", id);
    			 }
    			 else{
    				 MsgBox.showWarning("请先选择认领行");
    				 this.abort();
    				 return;
    			 }
         	}
    	 }
    	super.prepareUIContext(uiContext, e);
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
        return com.kingdee.eas.custom.bills.AdvanceManagementFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.AdvanceManagementInfo objectValue = new com.kingdee.eas.custom.bills.AdvanceManagementInfo();
		
        return objectValue;
    }
    
    /**
     * 仅认领至凭证Action操作
     * @author weishengli
     * @date 2019.12.09
     * @description 点击按钮弹窗进行仅认领至凭证操作
     */
    public void actionOnlyCalmieVoucher_actionPerformed(ActionEvent e) throws Exception {
    	CompanyOrgUnitInfo companyFI = SysContext.getSysContext().getCurrentFIUnit();
		if(companyFI.isIsBizUnit()){
			//选择的单据元素
			checkSelected();
			ArrayList<?> selectedIdValues = getSelectedIdValues();
			if(selectedIdValues.size() > 1){
				MsgBox.showError("认领至凭证仅支持单条操作！");
			}else if(selectedIdValues.size() == 1){
				String ID = selectedIdValues.get(0).toString();
				AdvanceManagementInfo amInfo = AdvanceManagementFactory.getRemoteInstance().getAdvanceManagementInfo("select *,entrys.* where id ='"+ID+"'");
				//判断是否已生成预制证
				/*ActProVoucherCollection collection = ActProVoucherFactory.getRemoteInstance().getActProVoucherCollection("where sourceBillId = '"+ID+"'");
				if (collection.size() > 0) {
					MsgBox.showError("该预收已被认领至凭证，无需重复认领！");//TODO 部分认领？
				}else{*/
					//是否被认领完-单条分录
					if(amInfo.getEntrys().get(0).isIsBalance()){
						MsgBox.showError("该预收已被认领完，无需重复认领！");
					}else{
						UIContext uiContext = new UIContext(this);
						//传递预收单参数
						uiContext.put("advanceManagementId", ID);
				    	IUIFactory uiFactory = null;
				    	try {
				    		uiFactory = UIFactory.createUIFactory(UIFactoryName.MODEL);
				    		IUIWindow curDialog = uiFactory.create(AdvanceOnlyClaimToVoucherUI.class.getName(), uiContext);
				    		curDialog.show();
				    	} catch (UIException ex1) {
				    		handleException(ex1);
				    	}
					}
				/*}*/
			}
		}else{
			MsgBox.showError("认领至凭证不能在虚体下操作！");
		}
    }

}