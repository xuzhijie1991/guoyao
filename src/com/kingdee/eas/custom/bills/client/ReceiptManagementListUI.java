/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.util.ArrayList;

import javax.swing.JLabel;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.query.IQueryExecutor;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.base.commonquery.client.CommonQueryDialog;
import com.kingdee.eas.base.commonquery.client.CustomerQueryPanel;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.bills.ReceiptManagementCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.util.BizNumberF7Util;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.scm.common.client.SCMPromptBoxFactory;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class ReceiptManagementListUI extends AbstractReceiptManagementListUI
{
    private static final Logger logger = CoreUIObject.getLogger(ReceiptManagementListUI.class);
    KDWorkButton btnCalculateENoClaimAmount = new KDWorkButton();
    KDWorkButton btnCalculateReturnAmount = new KDWorkButton();
    
    private void btnCalculateENoClaimAmount_action() throws Exception {
    	checkSelected();
		ArrayList<?> selectedIdValues = getSelectedIdValues();
		if(selectedIdValues.size() == 0) {
			MsgBox.showError("至少选择一条数据");
			SysUtil.abort();
		} else if (selectedIdValues.size() > 1) {
			MsgBox.showError("只能选择一条数据");
			SysUtil.abort();
		}
		//
		ReceiptManagementCollection coll = ReceiptManagementFactory.getRemoteInstance().getReceiptManagementCollection("where id='"+selectedIdValues.get(0)+"'");
		ReceiptManagementInfo info = coll.get(0);
		if(info == null || info.getEntrys().size() == 0) {
			MsgBox.showError("后台查不到选中数据，请刷新列表");
			SysUtil.abort();
		}
		ReceiptManagementEntryInfo entryInfo = info.getEntrys().get(0);
		//
		BigDecimal ENoClaimAmount = FactoringUtil.caculateENoClaimAmount(null, entryInfo.getEBankNumber());
		MsgBox.showInfo(ENoClaimAmount == null ? "NULL" : ENoClaimAmount.toString());
    }
    
    private void btnCalculateReturnAmount_action() throws Exception {
    	checkSelected();
		ArrayList<?> selectedIdValues = getSelectedIdValues();
		if(selectedIdValues.size() == 0) {
			MsgBox.showError("至少选择一条数据");
			SysUtil.abort();
		} else if (selectedIdValues.size() > 1) {
			MsgBox.showError("只能选择一条数据");
			SysUtil.abort();
		}
		//
		ReceiptManagementCollection coll = ReceiptManagementFactory.getRemoteInstance().getReceiptManagementCollection("where id='"+selectedIdValues.get(0)+"'");
		ReceiptManagementInfo info = coll.get(0);
		if(info == null || info.getEntrys().size() == 0) {
			MsgBox.showError("后台查不到选中数据，请刷新列表");
			SysUtil.abort();
		}
		ReceiptManagementEntryInfo entryInfo = info.getEntrys().get(0);
		//
		BigDecimal[] amountArr = FactoringUtil.caculateReturnAmount(null, entryInfo.getEBankNumber());
		MsgBox.showInfo(amountArr == null ? "NULL" : 
			"C：" + amountArr[0].toString() + "|" 
			+ "D：" + amountArr[1].toString() + "|"
			+ "F：" + amountArr[2].toString() + "|"
			+ "G：" + amountArr[3].toString() + "|"
			+ "H：" + amountArr[4].toString() + "|"
			+ "RETURN：" + amountArr[5].toString());
		
    }
    
    /**
     * output class constructor
     */
    public ReceiptManagementListUI() throws Exception
    {
        super();
        
        btnCalculateENoClaimAmount.setVisible(true);
        btnCalculateENoClaimAmount.setEnabled(true);
        btnCalculateENoClaimAmount.setName("btnCalculateENoClaimAmount");
        btnCalculateENoClaimAmount.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        btnCalculateENoClaimAmount.setText("试算网银未认领金额");
        btnCalculateENoClaimAmount.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					btnCalculateENoClaimAmount_action();
				} catch (Exception ex) {
					MsgBox.showError(ex.getMessage());
					SysUtil.abort();
				}
			}
        });
        
        btnCalculateReturnAmount.setVisible(true);
        btnCalculateReturnAmount.setEnabled(true);
        btnCalculateReturnAmount.setName("btnCalculateReturnAmount");
        btnCalculateReturnAmount.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
        btnCalculateReturnAmount.setText("试算可退款金额");
        btnCalculateReturnAmount.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					btnCalculateReturnAmount_action();
				} catch (Exception ex) {
					MsgBox.showError(ex.getMessage());
					SysUtil.abort();
				}
			}
        });
        
        
        //收款管理中生成预制证按钮禁用、启用：线下合同2019.10.25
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
							ReceiptManagementInfo info = ReceiptManagementFactory.getRemoteInstance().getReceiptManagementInfo("select *,entrys.* where id ='"+ID+"'");
							ReceiptManagementEntryInfo entryInfo = info.getEntrys().get(0);
							//配置不生成预制证
							if (info.isIsActPro() ||  entryInfo.isNoToVoucher()) {
								errorMsg.append("所选单据无需生成预制证。\n注：（已配合其他单据生成预制证或配置不生成预制证）! \n");
							}else{
								String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(selectedIdValues.get(i).toString(),"Eleasing_XXSK",null);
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
	public void initUIToolBarLayout() {
		super.initUIToolBarLayout();
		this.toolBar.add(btnCalculateENoClaimAmount);
		this.toolBar.add(btnCalculateReturnAmount);
    }
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.tblMain.getGroupManager().setGroup(false);
    	//生成预制证按钮禁用
    	this.actProVoucher.setVisible(true);
    	this.actProVoucher.setEnabled(true);
    	this.actProVoucher.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
    	this.actionAttachment.setVisible(false);
    	this.actionAuditResult.setVisible(false);
    	this.tblMain.addHeadRow(0);
    	this.tblMain.getHeadRow(0).getCell(16).setValue("收款情况");
    	this.tblMain.getHeadRow(0).getCell(20).setValue("认领情况");
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 16, 0, 19); 
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 20, 0, 24);
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 25, 1, 25);
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 26, 1, 26);
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 27, 1, 27);
    	this.tblMain.getHeadMergeManager().mergeBlock(0, 28, 1, 28);
    	
    	this.tHelper.setCanMoveColumn(false);
       	tblMain.refresh();
        
    }
    
    @Override
    public void loadFields() {
    	super.loadFields();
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
    	SorterItemInfo sort1 = new SorterItemInfo("lastUpdateTime");		
    	sort1.setSortType(SortType.DESCEND);
    	sortCol.add(sort1);
    	ev.setSorter(sortCol);
    	ev.getSorter().add(new SorterItemInfo("lastUpdateTime"));
    	super.beforeExcutQuery(ev);
    }
    /**
     * 界面过滤，只显示手工合同
     */
    @Override
    protected IQueryExecutor getQueryExecutor(IMetaDataPK queryPK,
    		EntityViewInfo viewInfo) {
    	FilterInfo oldFilter = viewInfo.getFilter();
    	FilterInfo filter = new FilterInfo(); //设置过滤条件
    	//TODO 测试注释掉了代码
		filter.getFilterItems().add(new FilterItemInfo("entrys.sourceSys" ,"初始化",CompareType.NOTEQUALS));
		viewInfo.setFilter(filter);
    	try {
    		filter.mergeFilter(oldFilter, "AND");
    	} catch (BOSException e) {
    		// TODO Auto-generated catch block
    		e.printStackTrace();
    	}
    	return super.getQueryExecutor(queryPK, viewInfo);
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
     * 获取自定义查询框
     * @return
     * @throws Exception
     */
    private CustomerQueryPanel getFilerUI()throws Exception {
    	ReceFilterUI filterUI = new ReceFilterUI();
    	return filterUI;
    }
    
    /**
     * 列表界面打开是否打开过滤
     */
    @Override
    protected boolean initDefaultFilter() {
    	return true;
    }
    
    /**
     * 获取自定义查询界面
     */
    @Override
    protected CommonQueryDialog initCommonQueryDialog() {
    	CommonQueryDialog abc = super.initCommonQueryDialog();
    	abc.setProcessor(new BizNumberF7Util(this));
    	abc.setWidth(500);
    	abc.setHeight(400);
    	try {
    		SCMPromptBoxFactory scmF7Factory =
    			new SCMPromptBoxFactory(getFilerUI(), getMainBizOrgType());
    		abc.setPromptBoxFactory(scmF7Factory);
    		abc.addUserPanel(getFilerUI());
    	} catch (Exception e) {
    		e.printStackTrace();
    	}
    	return abc;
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
    	
  
    	if(this.getSelectedIdValues().size()>0){
    		
    		String id = this.getSelectedIdValues().get(0).toString();
    		ReceiptManagementInfo info=ReceiptManagementFactory.getRemoteInstance().getReceiptManagementInfo("select *,entrys.* where id='"+id+"'");
    		boolean isClose=false;
    		if(info.getEntrys().size()>0&&info.getEntrys().get(0).getCloPeriod()!=null&&!info.getEntrys().get(0).getCloPeriod().equals("")){
    			isClose=true;
    		}
    		
    		if(isClose){
    			actionEdit.setEnabled(false);
    		}
    		else{
    			actionEdit.setEnabled(true);
    		}
//    		//沈灵超  根据网银未认领金额等于0不可修改
//    		Object data = tblMain.getRow(tblMain.getSelectManager().getActiveRowIndex()).getCell("entrys.eNoClaimAmount").getValue();
//    		if(data!=null){
//    			this.actionEdit.setEnabled(true);
//    		}else{
//    			this.actionEdit.setEnabled(false);
//    		}
    	}
    	
        
        
        
        super.tblMain_tableSelectChanged(e);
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
        tblMain.getColumns();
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
        return com.kingdee.eas.custom.bills.ReceiptManagementFactory.getRemoteInstance();
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
        com.kingdee.eas.custom.bills.ReceiptManagementInfo objectValue = new com.kingdee.eas.custom.bills.ReceiptManagementInfo();
		
        return objectValue;
    }

}