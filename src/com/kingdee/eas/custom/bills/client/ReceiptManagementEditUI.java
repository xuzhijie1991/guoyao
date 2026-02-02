/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTSelectManager;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent;
import com.kingdee.bos.ctrl.kdf.table.event.KDTSelectEvent;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIException;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleInfo;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRule;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundCollection;
import com.kingdee.eas.custom.basedata.PayFundFactory;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent;
import com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class ReceiptManagementEditUI extends AbstractReceiptManagementEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(ReceiptManagementEditUI.class);
    
    /**
     * output class constructor
     */
    public ReceiptManagementEditUI() throws Exception
    {
    	
    	
    	
        super();
    }
    
    @Override
    protected void verifyInput(ActionEvent e) throws Exception {
    	for (Iterator iterator = editData.getEntrys().iterator(); iterator.hasNext();) {
    		ReceiptManagementEntryInfo entry = (ReceiptManagementEntryInfo) iterator.next();
		    if(entry.getEBankNumber()==null){
		        MsgBox.showWarning(this, "网银编码不能为空！");
		        SysUtil.abort();
		    }
		    if(entry.getBankDate()==null){
		    	 MsgBox.showWarning(this, "银行日期不能为空！");
		    	 SysUtil.abort();
		    }
		    if(entry.getReceiptAmount()==null){
		    	 MsgBox.showWarning(this, "收款金额不能为空！");
		    	 SysUtil.abort();
		    }
		    if(entry.getBankAccountName()==null){
		    	 MsgBox.showWarning(this, "银行账户不能为空！");
		    	 SysUtil.abort();
		    }
		    if(entry.getCostType()==null){
		    	 MsgBox.showWarning(this, "款项类型不能为空！");
		    	 SysUtil.abort();
		    }
		    if(entry.getPayFund()==null){
		    	 MsgBox.showWarning(this, "结算方式不能为空！");
		    	 SysUtil.abort();
		    }
		    if(entry.getBizNumber()==null&& !"预收".equals(entry.getCostType().toString())&&!"退款".equals(entry.getCostType().toString())){
		    	 MsgBox.showWarning(this, "业务合同编号不能为空！");
		    	 SysUtil.abort();
		    }
		    if(entry.getClaimAmount()==null){
		    	 MsgBox.showWarning(this, "认领金额不能为空！");
		    	 SysUtil.abort();
		    }
//		    if(entry.getRevObject()==null && "预收".equals(entry.getCostType().toString())){
//		    	 MsgBox.showWarning(this, "款项类型为预收，供应商不能为空");
//		    	 SysUtil.abort();
//		    }
		}	
    	super.verifyInput(e);
    }
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	this.kdtEntrys.getGroupManager().setGroup(false);
    	setContractFilter();
    	kdtEntrys.addHeadRow(0);  
    	kdtEntrys.getHeadRow(0).getCell(1).setValue("收款情况");
    	kdtEntrys.getHeadRow(0).getCell(5).setValue("认领情况");
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 1, 0, 4);  
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 5, 0, 9); 
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 10, 1, 10); 
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 11, 1, 11);
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 12, 1, 12);
    	kdtEntrys.getColumn("revObject").getStyleAttributes().setLocked(false);
    	this.toolBar.setVisible(false);
    	this.menuBar.setVisible(false);
    	this.actionSave.setEnabled(true); //即使save不可见，enable必须设置true，否则关闭窗口检查变更保存调用不到save了
//    	BOSUuid number = SysContext.getSysContext().getCurrentCtrlUnit().getId();
//    	KDBizPromptBox costType =   (KDBizPromptBox) this.kdtEntrys.getColumn("costType").getEditor().getComponent();
//    	FilterUtil.addFilter(number, "FKGL", costType);
    	addKdtEntryDetailPanelListener();
    	
    	kdtEntrys.getSelectManager().setSelectMode(KDTSelectManager.CELL_SELECT);
    	
    	for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
    		IRow row = kdtEntrys.getRow(i);
    		//该行已核销
			if(row.getCell("isVerification")!=null){
				//该行锁定，   列表：网银编码、银行日期、收款金额、银行账户锁定
				row.getStyleAttributes().setLocked(true);
				kdtEntrys.getColumn("eBankNumber").getStyleAttributes().setLocked(true);
				kdtEntrys.getColumn("bankDate").getStyleAttributes().setLocked(true);
				kdtEntrys.getColumn("receiptAmount").getStyleAttributes().setLocked(true);
				kdtEntrys.getColumn("bankAccountName").getStyleAttributes().setLocked(true);
				
			}
		}
    }
    
    @Override
    protected void kdtEntrys_tableClicked(KDTMouseEvent e) throws Exception {
    	super.kdtEntrys_tableClicked(e);
    }
    
    @Override
    protected void kdtEntrys_tableSelectChanged(KDTSelectEvent e)
    		throws Exception {
    	super.kdtEntrys_tableSelectChanged(e);
        Object data = kdtEntrys.getRow(kdtEntrys.getSelectManager().getActiveRowIndex()).getCell("isVerification").getValue();
        if(data!=null &&"true".equals(data.toString())){
        	this.kdtEntrys_detailPanel.getRemoveLinesButton().setVisible(false);
        }else{
        	this.kdtEntrys_detailPanel.getRemoveLinesButton().setVisible(true);
        }	
    }
    
    /**
     * 添加分录监听事件，实现分录表格默认值
     * 该方法被onLoad()调用
     */
    private void addKdtEntryDetailPanelListener() {
    	
    	IDetailPanelListener listener = new DetailPanelAdapter() {
    		public void beforeEvent(DetailPanelEvent e) throws Exception {
    			setLineValue(e); //设置分录表格的默认值
    		}
    	};
    	
    	kdtEntrys_detailPanel.addAddListener(listener);
    	kdtEntrys_detailPanel.addInsertListener(listener);
    	
    }
    

    /**
     * 实现IDetailPanelListener接口
     */
    private static abstract class DetailPanelAdapter implements IDetailPanelListener {
    	
    	public DetailPanelAdapter() {}
    	public void beforeEvent(DetailPanelEvent e) throws Exception {}
    	public void afterEvent(DetailPanelEvent e) throws Exception {}
    	
    }

    
    /**
     * 新增一行的时候，设置默认值
     */
    private void setLineValue(DetailPanelEvent e) {
    	
    	ReceiptManagementEntryInfo objectValue = (ReceiptManagementEntryInfo) e.getObjectValue(); //获取分录对象
    	Date bankDate = null;
    	BigDecimal receiptAmount =BigDecimal.ZERO;
    	BigDecimal eNoClaimAmount =null;
    	BankAccountInfo bankAccountName = null;
    	String eBankNumber = null;
    	String bizNumber = this.txtNumber.getStringValue();
    	for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
			Object data = kdtEntrys.getRow(i).getCell("eBankNumber").getValue();
			if(data!=null){
				eBankNumber = (String) kdtEntrys.getRow(i).getCell("eBankNumber").getValue();
				break;
			}
		}
    	objectValue.setEBankNumber(bizNumber);
    	for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
			Object data = kdtEntrys.getRow(i).getCell("bankDate").getValue();
			if(data!=null){
				bankDate = (Date) kdtEntrys.getRow(i).getCell("bankDate").getValue();
				break;
			}
		}
    	
    	objectValue.setBankDate(bankDate);
    	for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
			Object data = kdtEntrys.getRow(i).getCell("receiptAmount").getValue();
			if(data!=null){
				receiptAmount = (BigDecimal) kdtEntrys.getRow(i).getCell("receiptAmount").getValue();
				break;
			}
		}
    	objectValue.setReceiptAmount(receiptAmount);
    	for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
			Object data = kdtEntrys.getRow(i).getCell("bankAccountName").getValue();
			if(data!=null){
				bankAccountName = (BankAccountInfo) kdtEntrys.getRow(i).getCell("bankAccountName").getValue();
				break;
			}
		}
    	objectValue.setBankAccountName(bankAccountName);
    	for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
			Object data = kdtEntrys.getRow(i).getCell("eNoClaimAmount").getValue();
			if(data!=null){
				eNoClaimAmount = (BigDecimal) kdtEntrys.getRow(i).getCell("eNoClaimAmount").getValue();
				break;
			}
		}
    	objectValue.setENoClaimAmount(eNoClaimAmount);
    	
    	PayFundCollection pc;
		try {
			pc = PayFundFactory.getRemoteInstance().getPayFundCollection("where number = 'JSFS_1'");
			objectValue.setPayFund(pc.get(0));
		} catch (BOSException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    

    /**
     * 过滤分录业务合同编号
     */
	private void setContractFilter() {
		String cuId=SysContext.getSysContext().getCurrentCtrlUnit().getId().toString();
		KDBizPromptBox bizNumberF7 = (KDBizPromptBox)this.kdtEntrys.getColumn("bizNumber").getEditor().getComponent();
		EntityViewInfo entity = new EntityViewInfo(); 
		bizNumberF7.getEntityViewInfo();
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(new FilterItemInfo("isLast",true,CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("cu.id",cuId,CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("status","1",CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("status","2",CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("status","5",CompareType.EQUALS));
		filter.setMaskString("#0 and #1 and (#2 or #3 or #4)");	
		entity.setFilter(filter); 
		bizNumberF7.setEntityViewInfo(entity);
	}
	
    @Override
    protected void kdtEntrys_editStopped(KDTEditEvent e) throws Exception {
    	super.kdtEntrys_editStopped(e);
    	
    	IRow row = kdtEntrys.getRow(e.getRowIndex());
    	//选中列 认领金额或者收款金额
    	if(e.getColIndex()==kdtEntrys.getColumnIndex("claimAmount")|| e.getColIndex()==kdtEntrys.getColumnIndex("receiptAmount")){
    		changENoCancel(e, row);
    	}
		//如果业务合同编号为空，则期次也置为空
    	if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals("bizNumber")){
    		if(row.getCell("bizNumber").getValue()!=null && (row.getCell("receiptAmount").getValue()==null||BigDecimal.ZERO.equals(row.getCell("receiptAmount").getValue()))){
    			row.getCell("bizNumber").setValue(null);
    			MsgBox.showConfirm2("请先填写收款金额");
    			SysUtil.abort();
    		}
    		if(e.getValue()!=null){
    			showRentOrAss(row,e);
    			changENoCancel(e, row);
    		}else{
    			row.getCell("issue").setValue(null);
    			row.getCell("costType").setValue(null);
    			row.getCell("claimAmount").setValue(BigDecimal.ZERO);
    			row.getCell("notCancelAmount").setValue(null);
    			row.getCell("exportDate").setValue(null);
				row.getCell("startDate").setValue(null);
    			changENoCancel(e, row);
    		}
    	}
    	String hpNumber = "";
    	if(e.getColIndex() == kdtEntrys.getColumnIndex("bankDate")||e.getColIndex() == kdtEntrys.getColumnIndex("payFund")){
    		if(row.getCell("bankDate").getValue()!=null){
    			Date object = (Date) row.getCell("bankDate").getValue();
    			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
    			String bankDate = simpleDateFormat.format(object);
    			String[] str =  txtInterNumber.getStringValue().split("-");
    			String bizNumber = "";
    			PayFundInfo fundInfo = null;
    			if(row.getCell("payFund").getValue()!=null){
    				fundInfo = (PayFundInfo) row.getCell("payFund").getValue();
    			}
    			for (int i = 0; i < str.length; i++) {
    				if(i == 0){
						hpNumber = "HP"+bankDate;
    					bizNumber = str[i]+bankDate;
    				}else{
    					bizNumber = bizNumber + str[i];
    					hpNumber = hpNumber + str[i];
    				}
    			}
    			if(fundInfo!=null&&("JSFS_2".equals(fundInfo.getNumber())||"JSFS_3".equals(fundInfo.getNumber()))){	
    				row.getCell("eBankNumber").setValue(hpNumber);
    			}else{
    				row.getCell("eBankNumber").setValue(bizNumber);
    			}
    			this.txtNumber.setStringValue(bizNumber);	
    		}
    	}
    	setEntryCol(e, row ,"bankDate",hpNumber);//将当前所有银行日期刷成一个
    	setEntryCol(e, row ,"receiptAmount",hpNumber);//将当前所有收款金额刷成一个
    	setEntryCol(e, row ,"bankAccountName",hpNumber);//将当前所有银行账户刷成一个
    	
    	
//		//款项类型为 预收款时，供应商可填写
//		if(e.getColIndex()==kdtEntrys.getColumnIndex("costType")){
//			if(row.getCell("costType").getValue()!=null&&("预收".equals(row.getCell("costType").getValue().toString())||"退款".equals(row.getCell("costType").getValue().toString()))){
////				row.getCell("supplier").getStyleAttributes().setLocked(false);
//				row.getCell("bizNumber").setValue(null);
//				row.getCell("notCancelAmount").setValue(null);
//			}else{
////				row.getCell("supplier").getStyleAttributes().setLocked(true);
//			}
//		}
  	  if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals("costType"))	
      {
		  if(row.getCell("costType").getValue()!=null&&"罚息".equals(row.getCell("costType").getValue().toString())){
			row.getCell("issue").getStyleAttributes().setLocked(false);
		}else{
			row.getCell("issue").getStyleAttributes().setLocked(true);
		}
      }
		super.kdtEntrys_editStopped(e);
    }

    /**
     * 根据某列中的某行值改变当前列所有值
     * @param e
     * @param row
     * @param value
     */
	private void setEntryCol(KDTEditEvent e, IRow row,String value,String number) {
		if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals(value)){
    		row = kdtEntrys.getRow(e.getRowIndex());
    		if(e.getValue()!=null){
    			for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
    				IRow row2 =  kdtEntrys.getRow(i);
    				kdtEntrys.getRow(i).getCell(value).setValue(e.getValue());
    				String payFundNumber = "";
    				if(row2.getCell("payFund").getValue()!=null){
    					PayFundInfo fundInfo = (PayFundInfo) row2.getCell("payFund").getValue();
    					payFundNumber = fundInfo == null?"":fundInfo.getNumber();
    				}
    				if("bankDate".equals(value)&&("JSFS_2".equals(payFundNumber)||"JSFS_3".equals(payFundNumber))){
    					kdtEntrys.getRow(i).getCell("eBankNumber").setValue(number);
    				}else{
    					kdtEntrys.getRow(i).getCell("eBankNumber").setValue(this.txtNumber.getStringValue());
    				}
				}
    		}else{
    			row.getCell(value).setValue(null);
    		}
    	}
	}

    /**
     * 计算网银未认领金额
     * @param e
     * @param amount
     * @param claimAmount
     * @param row
     */
	private void changENoCancel(KDTEditEvent e, IRow row) {
		Object rowClaimAmount = row.getCell("claimAmount").getValue();//认领金额
		Object rowReceiptAmount = row.getCell("receiptAmount").getValue();//收款金额
		Object rowNotCancelAmount = row.getCell("notCancelAmount").getValue();//未核销金额
		//认领金额或者收款金额非空
		if (rowClaimAmount!=null &&rowReceiptAmount!=null) {
			//收款金额
			BigDecimal receiptAmount=new BigDecimal(rowReceiptAmount.toString());
			//选中行 认领金额
			BigDecimal claimAmount=new BigDecimal(rowClaimAmount.toString());
			//网银未认领金额 = 收款金额 - 合计认领金额
			BigDecimal actualCost=receiptAmount.subtract(sumClaimAmount());
			
			//网银未认领金额 <0 （提示报错 ：认领金额大于网银未认领金额）
			if(actualCost.compareTo(BigDecimal.ZERO)==-1){
				//当前行认领金额不对，为0 ,再重新计算认领金额
				kdtEntrys.getRow(e.getRowIndex()).getCell("claimAmount").setValue(BigDecimal.ZERO);
				//收款金额 - 认领金额
 				BigDecimal actualCost2=receiptAmount.subtract(sumClaimAmount());
				setAmount(actualCost2);
				MsgBox.showError("认领金额大于网银未认领金额");
				SysUtil.abort() ;
			}
			
			//未核销金额不等于空
			if(rowNotCancelAmount!=null ||"".equals(rowNotCancelAmount)){
				//选中行 未核销金额
				BigDecimal notCancelAmount=new BigDecimal(rowNotCancelAmount.toString());
				//未核销金额 - 认领金额 <0 （报错：认领金额大于对应租金序列或者收付情况的未核销金额）
				BigDecimal compareAmount = notCancelAmount.subtract(claimAmount);
				if(compareAmount.compareTo(BigDecimal.ZERO)==-1){
					kdtEntrys.getRow(e.getRowIndex()).getCell("claimAmount").setValue(BigDecimal.ZERO);

					//收款金额 - 合计认领金额
					BigDecimal actualCost1=receiptAmount.subtract(sumClaimAmount());
					setAmount(actualCost1);
					MsgBox.showError("认领金额大于对应租金序列或者收付情况的未核销金额");
					SysUtil.abort() ;
				}
			}
			setAmount(actualCost);
		}
	}

	/**
	 * 合计认领金额
	 * @return
	 */
	private BigDecimal sumClaimAmount(){
		BigDecimal claimAmount = BigDecimal.ZERO ;
		BigDecimal amount =BigDecimal.ZERO;
		for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
			IRow selectRow = kdtEntrys.getRow(i);
			Object claimAmountValue = selectRow.getCell("claimAmount").getValue();
				if(claimAmountValue != null){
					//认领金额 
					claimAmount = (BigDecimal) claimAmountValue;
					//认领金额合计
					amount = amount.add(claimAmount);
				}
		}
		return amount;
	}
    /**
     * 根据网银未认领金额赋值
     * @param rowEBankNumber
     * @param actualCost
     */
	private void setAmount( BigDecimal actualCost) {
		for (int i = 0; i < kdtEntrys.getRowCount(); i++) {
			IRow rowindex = kdtEntrys.getRow(i);
			rowindex.getCell("eNoClaimAmount").setValue(actualCost);
			//手动修改的单据，将所有的来源系统置空
			rowindex.getCell("sourceSys").setValue(null);
		}
	}

    /**
     * 展示租金计划和收付情况的数据
     * @param row
     * @param e
     * @throws BOSException
     * @throws EASBizException
     * @throws UIException
     */
	private void showRentOrAss(IRow row, KDTEditEvent e) throws BOSException, EASBizException,
			UIException {
		UIContext context = new UIContext(this);
		TenantContractInfo teninfo = (TenantContractInfo) row.getCell("bizNumber").getValue();
		
		CostTypeInfo costTypeinfo = CostTypeFactory.getRemoteInstance().getCostTypeInfo("where name ='租金'");
		context.put("info", teninfo);
		context.put("bizParam", "APPAMOUNT");//关联应收
		IUIWindow window = UIFactory.createUIFactory(UIFactoryName.MODEL)  
		.create("com.kingdee.eas.custom.bills.client.IncomeSummaryUpdateUI",  
				context, null, OprtState.VIEW);
		if(window!=null){
			window.getUIObject().setUITitle("请选择对应的租金或付款计划");
			window.show();
		}
		
		Map rsMap=window.getUIObject().getUIContext();
		if(rsMap.keySet().contains("easid")){
			String rsAppId=rsMap.get("easid").toString();
			String type = rsMap.get("type").toString();
			if("1".equals(type)){
				TenantContractEntryInfo entry = TenantContractEntryFactory.getRemoteInstance().getTenantContractEntryInfo("select *,costType.*,revObject.* where id='"+rsAppId+"'");
				row.getCell("issue").setValue(entry.getIssue());
				row.getCell("costType").setValue(costTypeinfo);		
				row.getCell("notCancelAmount").setValue(entry.getNotRent());
				BigDecimal receiptAmount = (BigDecimal) row.getCell("receiptAmount").getValue();
				//收款金额小于未收金额
				if(receiptAmount.compareTo(entry.getNotRent())==-1){
					row.getCell("claimAmount").setValue(receiptAmount);
				}else{
					row.getCell("claimAmount").setValue(entry.getNotRent());
				}
				row.getCell("exportDate").setValue(teninfo.getExportDate());
				row.getCell("startDate").setValue(teninfo.getStartDate());
				
				ReceiptManagementEntryInfo reEntry= (ReceiptManagementEntryInfo)row.getUserObject()	;
				reEntry.setRentAppId(rsAppId);
			}else if ("2".equals(type)){
				TenantContractAssEntryInfo entry = TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryInfo("select *,costType.*,revObject.* where id='"+rsAppId+"'");
				row.getCell("costType").setValue(entry.getCostType());		   
				row.getCell("revObject").setValue(entry.getRevObject());
				row.getCell("issue").setValue(null);
				row.getCell("notCancelAmount").setValue(entry.getNotCancelAmount());
				BigDecimal receiptAmount = (BigDecimal) row.getCell("receiptAmount").getValue();
				//收款金额小于未收金额
				if(receiptAmount.compareTo(entry.getNotCancelAmount())==-1){
					row.getCell("claimAmount").setValue(receiptAmount);
				}else{
					row.getCell("claimAmount").setValue(entry.getNotCancelAmount());
				}
				
				row.getCell("exportDate").setValue(teninfo.getExportDate());
				row.getCell("startDate").setValue(teninfo.getStartDate());
				
				ReceiptManagementEntryInfo payEntry= (ReceiptManagementEntryInfo)row.getUserObject();
				payEntry.setAppId(rsAppId);
			}
		}
	}
	/**
     * 保存按钮提示
     */
    public void actionSave_actionPerformed(ActionEvent e) throws Exception
    {
    	verifyInput(e);
    	super.actionSave_actionPerformed(e);
    	int showConfirm2 = MsgBox.showConfirm2("已保存，是否生成对应预制证？");
    	if(showConfirm2 == 0){
    		String ID = this.getEditData().getId().toString();
    		ReceiptManagementInfo info = ReceiptManagementFactory.getRemoteInstance().getReceiptManagementInfo("select *,entrys.* where id ='"+ID+"'");
    		ReceiptManagementEntryInfo entryInfo = info.getEntrys().get(0);
    		//配置不生成预制证
    		if (info.isIsActPro() ||  entryInfo.isNoToVoucher()) {
    			MsgBox.showInfo("所选单据无需生成预制证。\n注：（已配合其他单据生成预制证或配置不生成预制证）! \n");
    		}else{
    			String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(ID,"Eleasing_XXSK",null);
    			if (generateVoucherTemp.length() > 0) {
    				MsgBox.showInfo(generateVoucherTemp);
    			}else{
    				MsgBox.showInfo("生成预制证成功！");
    			}
    		}
    	}
    }
    
    
    /**
     * output loadFields method
     */
    public void loadFields()
    {
        super.loadFields();
    }

    protected KDTable getDetailTable() {
        return this.kdtEntrys;
      }
    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.ReceiptManagementFactory.getRemoteInstance();
    }

    /**
     * output createNewDetailData method
     */
    protected IObjectValue createNewDetailData(KDTable table)
    {
		
        return null;
    }

    /**
     * output createNewData method
     */
    protected com.kingdee.bos.dao.IObjectValue createNewData()
    {
    	com.kingdee.eas.custom.bills.ReceiptManagementInfo objectValue = new com.kingdee.eas.custom.bills.ReceiptManagementInfo();
    	objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));

    	//新增单据创建网银编码
    	try {
    		ICodingRule codingRule;
    		codingRule = CodingRuleFactory.getRemoteInstance();
    		ICodingRuleManager codingRuleManager = CodingRuleManagerFactory.getRemoteInstance();
    		CodingRuleInfo codingInfo = codingRule.getCodingRuleInfo("where number='SLCCR-00000046'");//编码规则id
    		String codeRuleMgr = codingRuleManager.getNumber(objectValue,codingInfo);
    		//objectValue.setNumber(codeRuleMgr);
    		String[] strs = codeRuleMgr.split("-");
    		String interNumber = "";
    		for (int i = 0; i < strs.length; i++) {
				if(i == 0||i == strs.length-1){
					if("".equals(interNumber)){
						interNumber = interNumber+strs[i];
					}else{
						interNumber = interNumber + "-"+strs[i];
					}
				}
			}
    		//objectValue.setNumber(interNumber);
    		objectValue.setInterNumber(interNumber);
    	} catch (BOSException e) {
    		e.printStackTrace();
    	} catch (EASBizException e) {
    		e.printStackTrace();
    	}
    	return objectValue;
    }

}