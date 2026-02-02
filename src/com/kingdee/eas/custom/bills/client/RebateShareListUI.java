/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.HashSet;

import org.apache.log4j.Logger;

import com.kingdee.bos.ctrl.kdf.table.util.KDTableUtil;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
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
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.RebateShareCollection;
import com.kingdee.eas.custom.bills.RebateShareFactory;
import com.kingdee.eas.custom.bills.RebateShareInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryFactory;
import com.kingdee.eas.custom.bills.TaxRateCollection;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryInfo;
import com.kingdee.eas.custom.businessbills.RefFeeTypeUtil;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.util.RefreshVoucherUtil;
import com.kingdee.eas.scm.common.client.SCMPromptBoxFactory;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class RebateShareListUI extends AbstractRebateShareListUI
{

	SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
	private static final Logger logger = CoreUIObject.getLogger(RebateShareListUI.class);

	CustomerQueryPanel filterUI;
	/**
	 * output class constructor
	 */
	public RebateShareListUI() throws Exception
	{
		super();
		this.kDVerifyShare.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
		this.KDCancelShare.setIcon(EASResource.getIcon("imgTbtn_assistantgeneralledger"));
	}

	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
	}

	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		this.actionAuditResult.setVisible(false);
		this.actionAttachment.setVisible(false);
		this.actionRefVoucher.setEnabled(true);
		this.kDVerifyShare.setEnabled(true);
		this.tblMain.getGroupManager().setGroup(false);
		//mainQueryPK = new MetaDataPK("com.kingdee.eas.custom.bills.app", "ContractRebate");
	}
	@Override
	protected IQueryExecutor getQueryExecutor(IMetaDataPK dataPK,
			EntityViewInfo viewInfo) {
		return super.getQueryExecutor(dataPK, viewInfo);
	}


	@Override
	protected void beforeExcutQuery(EntityViewInfo ev) {
		SorterItemCollection sortCol = new SorterItemCollection();
		SorterItemInfo sort1 = new SorterItemInfo("startDate");		
		sort1.setSortType(SortType.DESCEND);
		sortCol.add(sort1);
		ev.setSorter(sortCol);
		ev.getSorter().add(new SorterItemInfo("startDate"));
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
		//	    	return super.getDefaultFilterForQuery();
	}

	@Override
	protected void kDVerifyShare_actionPerformed(ActionEvent e)
	throws Exception {
		//获取列表选择条数
		int[] rows = KDTableUtil.getSelectedRows(tblMain);
		if(rows.length>0){
			for(int i = 0; i <rows.length;i++){
				RebateShareInfo shareInfo = new RebateShareInfo();
				shareInfo.setIsRefVoucher(false);
				//循环获取列表
				Object  object = tblMain.getRow(rows[i]).getCell("contractNo.number").getValue();
				String number = (object==null)?"":object.toString();
				Boolean isNotShare = false;
				Object  isNotShareObj = tblMain.getRow(rows[i]).getCell("isNotShare").getValue();
				if(isNotShareObj instanceof Boolean){
					isNotShare = (Boolean) isNotShareObj;
				}
				if(isNotShare){
					MsgBox.showError("合同："+number+"的返利收入已经进行过分摊，请确认后重新执行。");
					abort();
				}
				//通过合同编号查找对应合同
				TenantContractCollection info =  TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+number+"' and isLast = 1");
				if(info.size()>0){
					if(info.get(0).getStatus().equals(tenantStatus.sign)){
						MsgBox.showError("合同："+number+"的状态为签约，不能执行返利分摊。");
						abort();

					}
					int msgRs=2;
					try {
						shareInfo.setContractNo(info.get(0));
						shareInfo.put("share", true);
						RebateShareFactory.getRemoteInstance().save(shareInfo);
						msgRs=MsgBox.showConfirm2(info.get(0).getNumber()+"返利分摊成功，是否立刻刷新相关凭证？");




					} catch (Exception e2) {
						throw new EASBizException(new NumericExceptionSubItem("","返利分摊失败，失败原因："+e2.getMessage()+",请确认后重新执行"));
					}


					try{
						//刷新凭证
						if(msgRs==0){
							refVoucher(info.get(0));
						}
						else{

						}
					}catch(Exception ee){
						MsgBox.showError("刷新相关凭证失败："+ee.getMessage()+",请检查凭证是否已过账");
					}



				}else{
					MsgBox.showConfirm2("编号为："+number+"的合同未找到，请确认后重新执行操作");
				}
				Thread.sleep(2000);
			}
			tblMain.refresh();
		}else{
			MsgBox.showConfirm2("请至少选择一条记录");
		}
		super.kDVerifyShare_actionPerformed(e);
	}


	private void refVoucher(TenantContractInfo ti)throws Exception{


		RebateShareCollection sc = RebateShareFactory.getRemoteInstance().getRebateShareCollection("where contractNo.id='"+ti.getId()+"'");

		if(sc.size()<=0){
			MsgBox.showError("合同："+ti.getNumber()+"的状态找不到返利分摊记录，请确认数据是否有误。");
			abort();	
		}
		RebateShareFactory.getRemoteInstance().refVoucher(sc.get(0).getId().toString());
		MsgBox.showConfirm2(ti.getNumber()+"返利分摊刷新相关凭证成功");
	}


	@Override
	public void actionRefVoucher_actionPerformed(ActionEvent e)
	throws Exception {
		// TODO Auto-generated method stub
		int[] rows = KDTableUtil.getSelectedRows(tblMain);
		if(rows.length>0){
			for(int i = 0; i <rows.length;i++){

				//循环获取列表
				Object  object = tblMain.getRow(rows[i]).getCell("contractNo.number").getValue();
				String number = (object==null)?"":object.toString();
				Boolean isNotShare = false;
				Boolean isRefVoucher=false;
				Object  isNotShareObj = tblMain.getRow(rows[i]).getCell("isNotShare").getValue();
				Object  isRefVoucherObj = tblMain.getRow(rows[i]).getCell("isRefVoucher").getValue();

				if(isNotShareObj instanceof Boolean){
					isNotShare = (Boolean) isNotShareObj;
				}
				if(isRefVoucherObj instanceof Boolean){
					isRefVoucher = (Boolean) isRefVoucherObj;
				}

				if(!isNotShare){
					MsgBox.showError("合同："+number+"的返利收入未进行过分摊，请确认分摊后再刷新相关凭证。");
					abort();
				}

				if(isRefVoucher){
					MsgBox.showError("合同："+number+"的返利收入已经刷新相关凭证，请勿重复执行。");
					abort();
				}


				//通过合同编号查找对应合同
				TenantContractCollection info =  TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+number+"' and isLast = 1");
				if(info.size()>0){
					if(info.get(0).getStatus().equals(tenantStatus.sign)){
						MsgBox.showError("合同："+number+"的状态为签约，请确认数据是否有误。");
						abort();

					}

					try {
						refVoucher(info.get(0));		
						tblMain.refresh();
					} catch (Exception e2) {
						throw new EASBizException(new NumericExceptionSubItem("","返利分摊刷新凭证失败，失败原因："+e2.getMessage()+",请确认后重新执行"));
					}
				}else{
					MsgBox.showConfirm2("编号为："+number+"的合同未找到，请确认后重新执行操作");
				}
			}
		}else{
			MsgBox.showConfirm2("请至少选择一条记录");
		}




		super.actionRefVoucher_actionPerformed(e);
	}

	/*@Override
	protected void kDDeleteVoucher_actionPerformed(ActionEvent e)
			throws Exception {
		//获取列表选择条数
		int[] rows = KDTableUtil.getSelectedRows(tblMain);
		if(rows.length>0){
			for(int i = 0; i <rows.length;i++){
				RebateShareInfo shareInfo = new RebateShareInfo();
				//循环获取列表
				Object  object = tblMain.getRow(rows[i]).getCell("contractNo.number").getValue();
				String number = (object==null)?"":object.toString();
				Boolean isNotShare = false;
				Object  isNotShareObj = tblMain.getRow(rows[i]).getCell("isNotShare").getValue();
				if(isNotShareObj instanceof Boolean){
					isNotShare = (Boolean) isNotShareObj;
				}
				//通过合同编号查找对应合同
				TenantContractCollection info =  TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+number+"' and isLast = 1");
				if(info.size()>0){
					try {
						shareInfo.setContractNo(info.get(0));
						shareInfo.put("deleteVoucher", true);
						RebateShareFactory.getRemoteInstance().save(shareInfo);
						MsgBox.showConfirm2("删除凭证成功");
					} catch (Exception e2) {
						throw new EASBizException(new NumericExceptionSubItem("","删除凭证成功失败，失败原因："+e2.getMessage()+",请确认后重新执行"));
					}
				}else{
					MsgBox.showConfirm2("编号为："+number+"的合同未找到，请确认后重新执行操作");
				}
			}
		}else{
			MsgBox.showConfirm2("请至少选择一条记录");
		}
		super.kDDeleteVoucher_actionPerformed(e);
	}
	 */
	/**
	 * 取消分摊按钮逻辑
	 */
	@Override
	protected void KDCancelShare_actionPerformed(ActionEvent e)
	throws Exception {
		//获取列表选择条数
		int[] rows = KDTableUtil.getSelectedRows(tblMain);
		if(rows.length>0){
			for(int i = 0; i <rows.length;i++){
				//循环获取列表
				Boolean isNotShare = true;
				Object  object = tblMain.getRow(rows[i]).getCell("contractNo.number").getValue();
				String number = object==null?"":object.toString();
				Object  isNotShareObj = tblMain.getRow(rows[i]).getCell("isNotShare").getValue();
				if(isNotShareObj instanceof Boolean){
					isNotShare = (Boolean) isNotShareObj;
				}
				if(!isNotShare){
					MsgBox.showError("合同："+number+"的返利收入未进行分摊，请确认后重新执行。");
					abort();
				}
				//通过合同编号去查找对应的返利分摊数据
				RebateShareCollection shareCollection = RebateShareFactory.getRemoteInstance().getRebateShareCollection("select *,contractNo.* where contractNo.number = '"+number+"'");
				if(shareCollection.size()>0){
					TenantContractInfo contractInfo = shareCollection.get(0).getContractNo();
					if(shareCollection.get(0).getRebateAmount()!=null){
						contractInfo.setRebate(shareCollection.get(0).getRebateAmount());
						BigDecimal consult = contractInfo.getConsult()==null?BigDecimal.ZERO:contractInfo.getConsult();
						contractInfo.setConsult(consult.subtract(shareCollection.get(0).getRebateAmount()));
						contractInfo.setIsNotShare(false);
					}
					TenantContractFactory.getRemoteInstance().update(new ObjectUuidPK(contractInfo.getId()), contractInfo);
					TenantContractAssEntryCollection assEntryCollection = TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryCollection("where id = '"+shareCollection.get(0).getNumber()+"'");
					if(assEntryCollection.size()>0){
						TenantContractAssEntryInfo ai = assEntryCollection.get(0);
						CostTypeCollection costTypeCollection = CostTypeFactory.getRemoteInstance().getCostTypeCollection("where number = 'KXLX_8'");
						CostTypeInfo rebateCostType = costTypeCollection.get(0);
						TaxRateCollection rateCollection = TaxRateFactory.getRemoteInstance().getTaxRateCollection("select bizType.*,costType.* where bizType.number = '"+contractInfo.getTenBizType().getNumber()+"' and costType.number = 'KXLX_8'");
						if(costTypeCollection.size()>0){	
							ai.setCostType(rebateCostType);
						}
						BigDecimal rebateTaxRateStr=null;
						if(rateCollection.size()>0){
							rebateTaxRateStr=rateCollection.get(0).getTax();
							ai.setTaxRateStr(rebateTaxRateStr);
							// Richard-2023-Start
							if(RefFeeTypeUtil.isEnableRefFeeType(null)) {
								if(contractInfo.getRefFeeType() != null) {
									BigDecimal refRate = RefFeeTypeUtil.getRateByFeeTypeName(null, contractInfo.getRefFeeType());
									ai.setTaxRateStr(refRate);	
								}
							}
							// Richard-2023-End
						}
						TenantContractAssEntryFactory.getRemoteInstance().update(new ObjectUuidPK(assEntryCollection.get(0).getId()), assEntryCollection.get(0));

						ChangeManageAssEntryCollection cmaec=ChangeManageAssEntryFactory.getRemoteInstance().getChangeManageAssEntryCollection("select *,parent.* where appIdAfter='"+assEntryCollection.get(0).getId()+"' and parent.description = '合同起租' ");
						if(cmaec.size()>0){

							ChangeManageAssEntryInfo cmaei = cmaec.get(0);
							cmaei.setCostTypeBefore(rebateCostType);
							cmaei.setCostTypeAfter(rebateCostType);
							cmaei.setTaxRateAfter(rebateTaxRateStr);
							cmaei.setTaxRateBefore(rebateTaxRateStr);
							ChangeManageAssEntryFactory.getRemoteInstance().update(new ObjectUuidPK(cmaei.getId()),cmaei);
						}


						ReceiptManagementEntryCollection collection=null;
						RevVerifyEntryCollection revVerifyEntryCollection=null;
						if(ai.getEleasingId()!=null){
							//返利收入对应的收款单对象
							collection = ReceiptManagementEntryFactory.getRemoteInstance().getReceiptManagementEntryCollection("where planId = '"+ai.getEleasingId()+"' or appId = '"+ai.getId()+"'");
							//返利收入对应的收款核销对象
							revVerifyEntryCollection = RevVerifyEntryFactory.getRemoteInstance().getRevVerifyEntryCollection("where planId = '"+ai.getEleasingId()+"'");
						}else{
							//返利收入对应的收款单对象
							collection = ReceiptManagementEntryFactory.getRemoteInstance().getReceiptManagementEntryCollection("where appId = '"+ai.getId()+"'");
							//返利收入对应的收款核销对象
							//TODO 这个地方可能有问题
							//revVerifyEntryCollection = RevVerifyEntryFactory.getRemoteInstance().getRevVerifyEntryCollection("select *,bizNumber.*,costTyoe.* where bizNumber.id = '"+ai.getParent().getId()+"' and costTyoe.number = 'KXLX_9'");
						}

						//更新收款单
						for (int j = 0; j < collection.size(); j++) {
							collection.get(j).setCostType(rebateCostType);
							ReceiptManagementEntryFactory.getRemoteInstance().update(new ObjectUuidPK(collection.get(j).getId()),collection.get(j));

						}

						//更新收款核销单
						if(revVerifyEntryCollection.size()>0){
							for (int j = 0; j < revVerifyEntryCollection.size(); j++) {
								revVerifyEntryCollection.get(j).setCostTyoe(rebateCostType);
								RevVerifyEntryFactory.getRemoteInstance().update(new ObjectUuidPK(revVerifyEntryCollection.get(j).getId()),revVerifyEntryCollection.get(j));
							}

						}


					}else{
						MsgBox.showError("合同："+number+"收付情况分录未找到对应的原返利收入数据，请确认后重新执行。");
						abort();
					}
				}else{
					MsgBox.showError("合同："+number+"未找到对应的返利分摊数据，请确认后重新执行");
					abort();
				}
				RebateShareFactory.getRemoteInstance().delete(new ObjectUuidPK(shareCollection.get(0).getId()));
				MsgBox.showConfirm2("取消返利分摊成功");

			}
			tblMain.refresh();
		}else{
			MsgBox.showError("请至少选择一条数据");
			abort();
		}
		super.KDCancelShare_actionPerformed(e);
	}

	/**
	 * 获取自定义查询框
	 * @return
	 * @throws Exception
	 */
	private CustomerQueryPanel getFilerUI()throws Exception {
		filterUI = new RebateFilterUI();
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
		abc.setWidth(500);
		abc.setHeight(400);
		try {
			SCMPromptBoxFactory scmF7Factory =
				new SCMPromptBoxFactory(getFilerUI(), getMainBizOrgType());
			abc.setPromptBoxFactory(scmF7Factory);
			abc.addUserPanel(getFilerUI());
		} catch (Exception e) {
		}
		return abc;
	}

	protected void tblMain_tableClicked(com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent e) throws Exception
	{
		if(e.getClickCount()>=2){
			return;
		}
		super.tblMain_tableClicked(e);
	}

	/**
	 * output tblMain_tableSelectChanged method
	 */
	protected void tblMain_tableSelectChanged(com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent e) throws Exception
	{
		/*//获取列表选择条数
		int[] rows = KDTableUtil.getSelectedRows(tblMain);
		boolean isNotShare = false;
		if(rows.length>0){
			for(int i = 0; i <rows.length;i++){
				Object  object = tblMain.getRow(rows[i]).getCell("isNotShare").getValue();
				if(object instanceof Boolean){
					isNotShare = (Boolean) object;
				}
				if(isNotShare){
					this.kDVerifyShare.setEnabled(false);
					this.KDCancelShare.setEnabled(true);
				}else{
					this.kDVerifyShare.setEnabled(true);
					this.KDCancelShare.setEnabled(false);
				}
			}
		}*/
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
		return com.kingdee.eas.custom.bills.RebateShareFactory.getRemoteInstance();
	}

	/**
	 * output createNewData method
	 */
	protected com.kingdee.bos.dao.IObjectValue createNewData()
	{
		com.kingdee.eas.custom.bills.RebateShareInfo objectValue = new com.kingdee.eas.custom.bills.RebateShareInfo();

		return objectValue;
	}

}