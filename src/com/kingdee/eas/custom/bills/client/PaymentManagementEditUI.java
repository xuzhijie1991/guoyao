/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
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
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleInfo;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRule;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent;
import com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class PaymentManagementEditUI extends AbstractPaymentManagementEditUI
{
    private static final Logger logger = CoreUIObject.getLogger(PaymentManagementEditUI.class);
    
    /**
     * output class constructor
     */
    public PaymentManagementEditUI() throws Exception
    {
        super();
    }
    /**
     * output loadFields method
     */
    
    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	setContractFilter();
    	this.kdtEntrys.getGroupManager().setGroup(false);
    	kdtEntrys.addHeadRow(0);  
    	kdtEntrys.getHeadRow(0).getCell(1).setValue("付款情况");
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 1, 0, 4);  
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 5, 1, 5); 
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 6, 1, 6); 
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 7, 1, 7); 
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 8, 1, 8); 
    	kdtEntrys.getHeadMergeManager().mergeBlock(0, 9, 1, 9); 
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
			if(row.getCell("isVerification")!=null){
				row.getStyleAttributes().setLocked(true);
			}
		}
    }
    
    /**
     * 添加分录监听事件，实现分录表格默认值
     * 该方法被onLoad()调用
     */
    private void addKdtEntryDetailPanelListener() {
    	
    	IDetailPanelListener listener = new DetailPanelAdapter() {
    		public void beforeEvent(DetailPanelEvent e) throws Exception {
    			if(kdtEntrys.getRowCount()>=1){
    				SysUtil.abort();
    			}else{
    				setLineValue(e); //设置分录表格的默认值
    			}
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
     * 新增一行的时候，设置默认值
     */
    private void setLineValue(DetailPanelEvent e) {
    	if(kdtEntrys.getRowCount()>=1){
    		return;
    	}
    	PaymentManagementEntryInfo objectValue = (PaymentManagementEntryInfo) e.getObjectValue(); //获取分录对象
    	if(objectValue.getBankDate()!=null){
    		objectValue.setEBankNumber(this.txtNumber.getStringValue());
    	}
    }
    
    /**
     * 业务合同过滤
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
	protected void verifyInput(ActionEvent e) throws Exception {
		for (Iterator iterator = editData.getEntrys().iterator(); iterator.hasNext();) {
			PaymentManagementEntryInfo entry = (PaymentManagementEntryInfo) iterator.next();
		    if(entry.getEBankNumber()==null){
		        MsgBox.showWarning(this, "网银编码不能为空！");
		        SysUtil.abort();
		    }
		    if(entry.getBankDate()==null){
		    	 MsgBox.showWarning(this, "银行日期不能为空！");
		    	 SysUtil.abort();
		    }
		    if(entry.getPayAmount()==null){
		    	 MsgBox.showWarning(this, "收付金额不能为空！");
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
		    if(entry.getBizNumber()==null&&!entry.getCostType().toString().equals("退款")){
		    	 MsgBox.showWarning(this, "业务合同编号不能为空！");
		    	 SysUtil.abort();
		    }
		    if(entry.getCostType().getName().equals("退款") && entry.getRecEbankNumber()==null){
		    	MsgBox.showWarning(this, "款项类型为退款,收款网银编码不能为空");
		    	SysUtil.abort();
		    }
		    if(entry.getRevObject()==null){
		    	 MsgBox.showWarning(this, "供应商不能为空！");
		    	 SysUtil.abort();
		    }
		}	
		super.verifyInput(e);
	}
	
//    @Override
//    protected void kdtEntrys_tableClicked(KDTMouseEvent e) throws Exception {
//    	super.kdtEntrys_tableClicked(e);
//    	int rowIndex= e.getRowIndex();
//    	ICodingRule codingRule;
//    	codingRule = CodingRuleFactory.getRemoteInstance();
//    	ICodingRuleManager codingRuleManager = CodingRuleManagerFactory.getRemoteInstance();
//    	String eBankNumber  = null;
//    	//点击次数   点击某列
//    	if(e.getClickCount() >= 2){
//    		IRow row = kdtEntrys.getRow(rowIndex);
//    		//网银编码不为空
//    		if(!(row.getCell("eBankNumber").getValue()==null)){
//    			eBankNumber = row.getCell("eBankNumber").getValue().toString();
//    		}
//    		//行数大于0 并且网银编码为空
//    		if(rowIndex>=0 && eBankNumber== null){
//    			try {
//    				CodingRuleInfo codingInfo = codingRule.getCodingRuleInfo("where name='付款网银编码'");//编码规则id
//    				String codeRuleMgr = codingRuleManager.getNumber(this.editData,codingInfo);
//    				row.getCell("eBankNumber").setValue(codeRuleMgr);
//    			} catch (Exception e1) {
//    				e1.printStackTrace();
//    			}
//    		}
//    	}
//    }
    
    @Override
    protected void kdtEntrys_editStopped(KDTEditEvent e) throws Exception {
    
    	IRow row=kdtEntrys.getRow(e.getRowIndex());
        if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals("bizNumber"))	
        {
        	if(e.getValue()!=null){

        		TenantContractInfo ti=(TenantContractInfo)e.getValue();

        		Map map = new UIContext(this);
        		map.put("contractId", ti.getId());
        		map.put("type", "ass");
        		map.put("bizParam", "APPAMOUNT");

        		IUIWindow uiWindow = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
        				"com.kingdee.eas.custom.bills.client.IncomeSummaryUpdateUI", map, null, null);
        		if(uiWindow!=null){
        			uiWindow.getUIObject().setUITitle("选择付款计划");
        			uiWindow.show();
        		}
        		Map rsMap=uiWindow.getUIObject().getUIContext();

        		if(rsMap.keySet().contains("rsAppId")){
        			String rsAppId=rsMap.get("rsAppId").toString();
        			//付款单拿到的一定是资金序列的id
        			TenantContractAssEntryCollection tc=TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryCollection("select *,costType.*,revObject.* where id='"+rsAppId+"'");
        			if(tc.size()>0)
        			{
        				TenantContractAssEntryInfo tei=tc.get(0);
        				row.getCell("costType").setValue(tei.getCostType());		   
        				row.getCell("revObject").setValue(tei.getRevObject());
        				row.getCell("recEbankNumber").setValue(null);
        				row.getCell("recEbankNumber").getStyleAttributes().setLocked(true);
        				
        				row.getCell("exportDate").setValue(ti.getExportDate());
        				row.getCell("startDate").setValue(ti.getStartDate());
        				
        				PaymentManagementEntryInfo entry= (PaymentManagementEntryInfo)row.getUserObject()	;
        				entry.setAppId(rsAppId);
        			}
        		}
        		else{
        			//清空本次选择
        			row.getCell(e.getColIndex()).setValue(null);
        		}
        	}
        	else{
        		row.getCell("exportDate").setValue(null);
				row.getCell("startDate").setValue(null);
        		row.getCell("costType").setValue(null);		   
        		row.getCell("revObject").setValue(null);
        	}
        	
        }
        if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals("recEbankNumber"))	
        {
        	Map map = new UIContext(this);
        	map.put("bizParam", "PAY");

        	IUIWindow uiWindow = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
        			"com.kingdee.eas.custom.bills.client.EBankNumber", map, null, null);
        	if(uiWindow!=null){
        		uiWindow.getUIObject().setUITitle("选择网银编码");
        		uiWindow.show();
        	}
        	
        	Map payMap=uiWindow.getUIObject().getUIContext();
        	if(payMap.keySet().contains("eBankNumber")){
        		String eBankNumber = payMap.get("eBankNumber").toString();
        		row.getCell("recEbankNumber").setValue(eBankNumber);
        	}
        	
        }
        if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals("costType"))	
        {
        	if(row.getCell("costType").getValue()!=null&&row.getCell("costType").getValue().toString().equals("退款")){
				row.getCell("recEbankNumber").getStyleAttributes().setLocked(false);
				row.getCell("bizNumber").setValue(null);
			}else{
				row.getCell("recEbankNumber").getStyleAttributes().setLocked(true);
				row.getCell("recEbankNumber").setValue(null);
			}
        }
        if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals("bankDate")||kdtEntrys.getColumn(e.getColIndex()).getKey().equals("payFund")){
        	if(this.editData.getInterNumber()!=null&&!"".equals(this.editData.getInterNumber())){
        		//this.editData.setInterNumber(this.editData.getNumber());
        		this.editData.setNumber(null);
        		row.getCell("eBankNumber").setValue(null);
        		String[] strs = this.editData.getInterNumber().split("-");
        		String number = "";
        		Date object = (Date) row.getCell("bankDate").getValue();
        		PayFundInfo fundInfo = null;
        		if(row.getCell("payFund").getValue()!=null){
        			fundInfo = (PayFundInfo) row.getCell("payFund").getValue();
        		}
    			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
    			if(object!=null){
    				String bankDate = simpleDateFormat.format(object);
    				for (int i = 0; i < strs.length; i++) {
    					if(i==0){
    						if(fundInfo!=null&&("JSFS_2".equals(fundInfo.getNumber())||"JSFS_3".equals(fundInfo.getNumber()))){
    							number = "HP"+bankDate;
    						}else{
    							number = strs[i]+bankDate;
    						}
    					}else{
    						number = number + strs[i];
    					}
    				}
    				if(!"".equals(number)){
    					row.getCell("eBankNumber").setValue(number);
    					this.txtNumber.setStringValue(number);
    				}
    			}
        	}
        }
    	super.kdtEntrys_editStopped(e);
    }
    
    
    public void loadFields()
    {
        super.loadFields();
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output btnAddLine_actionPerformed method
     */
    protected void btnAddLine_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.btnAddLine_actionPerformed(e);
    }

    /**
     * output menuItemEnterToNextRow_itemStateChanged method
     */
    protected void menuItemEnterToNextRow_itemStateChanged(java.awt.event.ItemEvent e) throws Exception
    {
        super.menuItemEnterToNextRow_itemStateChanged(e);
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
     * output actionSave_actionPerformed
     */
    public void actionSave_actionPerformed(ActionEvent e) throws Exception
    {
    	verifyInput(e);
        super.actionSave_actionPerformed(e);
    }

    /**
     * output actionSubmit_actionPerformed
     */
    public void actionSubmit_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSubmit_actionPerformed(e);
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
     * output actionFirst_actionPerformed
     */
    public void actionFirst_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionFirst_actionPerformed(e);
    }

    /**
     * output actionPre_actionPerformed
     */
    public void actionPre_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionPre_actionPerformed(e);
    }

    /**
     * output actionNext_actionPerformed
     */
    public void actionNext_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionNext_actionPerformed(e);
    }

    /**
     * output actionLast_actionPerformed
     */
    public void actionLast_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionLast_actionPerformed(e);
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
     * output actionCopy_actionPerformed
     */
    public void actionCopy_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCopy_actionPerformed(e);
    }

    /**
     * output actionAddNew_actionPerformed
     */
    public void actionAddNew_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAddNew_actionPerformed(e);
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
     * output actionAttachment_actionPerformed
     */
    public void actionAttachment_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAttachment_actionPerformed(e);
    }

    /**
     * output actionSubmitOption_actionPerformed
     */
    public void actionSubmitOption_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSubmitOption_actionPerformed(e);
    }

    /**
     * output actionReset_actionPerformed
     */
    public void actionReset_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionReset_actionPerformed(e);
    }

    /**
     * output actionMsgFormat_actionPerformed
     */
    public void actionMsgFormat_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionMsgFormat_actionPerformed(e);
    }

    /**
     * output actionAddLine_actionPerformed
     */
    public void actionAddLine_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAddLine_actionPerformed(e);
    }

    /**
     * output actionCopyLine_actionPerformed
     */
    public void actionCopyLine_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCopyLine_actionPerformed(e);
    }

    /**
     * output actionInsertLine_actionPerformed
     */
    public void actionInsertLine_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionInsertLine_actionPerformed(e);
    }

    /**
     * output actionRemoveLine_actionPerformed
     */
    public void actionRemoveLine_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionRemoveLine_actionPerformed(e);
    }

    /**
     * output actionCreateFrom_actionPerformed
     */
    public void actionCreateFrom_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCreateFrom_actionPerformed(e);
    }

    /**
     * output actionCopyFrom_actionPerformed
     */
    public void actionCopyFrom_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCopyFrom_actionPerformed(e);
    }

    /**
     * output actionAuditResult_actionPerformed
     */
    public void actionAuditResult_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionAuditResult_actionPerformed(e);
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
     * output actionViewSubmitProccess_actionPerformed
     */
    public void actionViewSubmitProccess_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionViewSubmitProccess_actionPerformed(e);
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
     * output actionStartWorkFlow_actionPerformed
     */
    public void actionStartWorkFlow_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionStartWorkFlow_actionPerformed(e);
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
     * output actionWorkFlowG_actionPerformed
     */
    public void actionWorkFlowG_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionWorkFlowG_actionPerformed(e);
    }

    /**
     * output actionCreateTo_actionPerformed
     */
    public void actionCreateTo_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionCreateTo_actionPerformed(e);
    }

    /**
     * output actionSendingMessage_actionPerformed
     */
    public void actionSendingMessage_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSendingMessage_actionPerformed(e);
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
     * output actionViewSignature_actionPerformed
     */
    public void actionViewSignature_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionViewSignature_actionPerformed(e);
    }

    /**
     * output actionSendMail_actionPerformed
     */
    public void actionSendMail_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionSendMail_actionPerformed(e);
    }

    /**
     * output actionLocate_actionPerformed
     */
    public void actionLocate_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionLocate_actionPerformed(e);
    }

    /**
     * output actionNumberSign_actionPerformed
     */
    public void actionNumberSign_actionPerformed(ActionEvent e) throws Exception
    {
        super.actionNumberSign_actionPerformed(e);
    }

    /**
     * output getBizInterface method
     */
    protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
    {
        return com.kingdee.eas.custom.bills.PaymentManagementFactory.getRemoteInstance();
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
        com.kingdee.eas.custom.bills.PaymentManagementInfo objectValue = new com.kingdee.eas.custom.bills.PaymentManagementInfo();
        objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));
		
      //新增单据创建网银编码
    	try {
    		ICodingRule codingRule;
    		codingRule = CodingRuleFactory.getRemoteInstance();
    		ICodingRuleManager codingRuleManager = CodingRuleManagerFactory.getRemoteInstance();
    		CodingRuleInfo codingInfo = codingRule.getCodingRuleInfo("where number='SLCCR-00000048'");//编码规则id
    		String codeRuleMgr = codingRuleManager.getNumber(objectValue,codingInfo);
    		//objectValue.setNumber(codeRuleMgr);
    		objectValue.setInterNumber(codeRuleMgr);
    	} catch (BOSException e) {
    		e.printStackTrace();
    	} catch (EASBizException e) {
    		e.printStackTrace();
    	}
    	
        return objectValue;
    }

}