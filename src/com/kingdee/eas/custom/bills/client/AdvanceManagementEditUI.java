/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.extendcontrols.BizDataFormat;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTDefaultCellEditor;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent;
import com.kingdee.bos.ctrl.kdf.util.render.ObjectValueRender;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupCollection;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupFactory;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupStandardCollection;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupStandardFactory;
import com.kingdee.eas.basedata.master.cssp.ICSSPGroup;
import com.kingdee.eas.basedata.master.cssp.ICSSPGroupStandard;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierGroupDetailInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.master.cssp.UsedStatusEnum;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.CtrlUnitCollection;
import com.kingdee.eas.basedata.org.CtrlUnitFactory;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.OprtState;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.basedata.BankAccountCollection;
import com.kingdee.eas.custom.basedata.BankAccountFactory;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementInfo;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.client.FilterUtil;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.framework.EffectedStatusEnum;
import com.kingdee.eas.framework.client.multiDetail.DetailPanelEvent;
import com.kingdee.eas.framework.client.multiDetail.IDetailPanelListener;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;

/**
 * output class name
 */
public class AdvanceManagementEditUI extends AbstractAdvanceManagementEditUI
{
	private static final Logger logger = CoreUIObject.getLogger(AdvanceManagementEditUI.class);
    SimpleDateFormat sdfmat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
	/**
	 * output class constructor
	 */
	public AdvanceManagementEditUI() throws Exception
	{
		super();
	}

	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		setTable();
		setContractFilter();
		setCostTypeFilter();
		addKdtEntryDetailPanelListener();
		if(this.getUIContext().containsKey("advInfo")){
			String id = (String)this.getUIContext().get("advInfo");
			AdvanceManagementEntryCollection info = AdvanceManagementEntryFactory.getRemoteInstance().getAdvanceManagementEntryCollection("select * ,bankAccountName.*,supplier.* where parent.id = '"+id+"'");
			IRow row = kdtEntrys.addRow();
			row.getCell("supplier").setValue(info.get(0).getSupplier());
			row.getCell("eBankNumber").setValue(info.get(0).getEBankNumber());
			row.getCell("bankDate").setValue(info.get(0).getBankDate());
			row.getCell("cashAmount").setValue(info.get(0).getCashAmount());
			row.getCell("bankAccountName").setValue(info.get(0).getBankAccountName());
//			AdvanceManagementEntry
		}
//		initF7();
//		BOSUuid number = SysContext.getSysContext().getCurrentCtrlUnit().getId();
//    	KDBizPromptBox costType =   (KDBizPromptBox) this.kdtEntrys.getColumn("costType").getEditor().getComponent();
//    	FilterUtil.addFilter(number, "YSGL", costType);
	}

    /**
     * 过滤分录款项类型
     */
	private void setCostTypeFilter() {
		KDBizPromptBox costTypeF7 = (KDBizPromptBox)this.kdtEntrys.getColumn("costType").getEditor().getComponent();
		EntityViewInfo entity = new EntityViewInfo(); 
		costTypeF7.getEntityViewInfo();
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(new FilterItemInfo("costType.name","预收",CompareType.NOTEQUALS));
		entity.setFilter(filter); 
		costTypeF7.setEntityViewInfo(entity);
	}
	
    /**
     * 添加分录监听事件，实现分录表格默认值
     * 该方法被onLoad()调用
     */
    private void addKdtEntryDetailPanelListener() {
    	
    	IDetailPanelListener listener = new DetailPanelAdapter() {
    		public void beforeEvent(DetailPanelEvent e) throws Exception {
//    			if(kdtEntrys.getRowCount()>=1){
//    				SysUtil.abort();
//    			}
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

	//合计
    @Override
    protected void setTableToSumField() {
    	super.setTableToSumField();
    	setTableToSumField(kdtEntrys, new String[] {"amount"});//数组中传入要统计的列
    }
    
	/**
	 * 表头样式---合并
	 */
	private void setTable() {
		kdtEntrys.addHeadRow(0);  
		kdtEntrys.getHeadRow(0).getCell(5).setValue("预收核销");
//		kdtEntrys.getHeadRow(0).getCell(10).setValue("预收来源");
		kdtEntrys.getHeadMergeManager().mergeBlock(0, 1, 1, 1);  
		kdtEntrys.getHeadMergeManager().mergeBlock(0, 2, 1, 2); 
		kdtEntrys.getHeadMergeManager().mergeBlock(0, 3, 1, 3); 
		kdtEntrys.getHeadMergeManager().mergeBlock(0, 4, 1, 4);
//		kdtEntrys.getHeadMergeManager().mergeBlock(0, 5, 1, 5);
		kdtEntrys.getHeadMergeManager().mergeBlock(0, 5, 0, 9);
//		kdtEntrys.getHeadMergeManager().mergeBlock(0, 10, 0, 13);
		//    	this.actionAttachment.setVisible(false);
		//    	this.actionAuditResult.setVisible(false);
		this.toolBar.setVisible(false);
		this.menuBar.setVisible(false);
	}

	/**
	 * output loadFields method
	 */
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

	@Override
	protected void kdtEntrys_editStopped(KDTEditEvent e) throws Exception {
		IRow row=kdtEntrys.getRow(e.getRowIndex());
//      if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals("eBankNumber"))	
//      {
//    	  if(e.getValue()==null){
//
//    		  Map map = new UIContext(this);
//    		  map.put("bizParam", "ADV");
//
//    		  IUIWindow uiWindow = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
//    				  "com.kingdee.eas.custom.bills.client.EBankNumber", map, null, null);
//    		  if(uiWindow!=null){
//    			  uiWindow.getUIObject().setUITitle("选择网银编码");
//    			  uiWindow.show();
//    		  }
//
//    		  Map advMap=uiWindow.getUIObject().getUIContext();
//    		  if(advMap.keySet().contains("eBankNumber")){
//    			  String eBankNumber = (String) advMap.get("eBankNumber");
//    			  ReceiptManagementEntryCollection rc = ReceiptManagementEntryFactory.getRemoteInstance().getReceiptManagementEntryCollection("select * , bankAccountName.* where eBankNumber = '"+eBankNumber+"'");
//    			  row.getCell("eBankNumber").setValue(eBankNumber);
//    			  row.getCell("bankDate").setValue(rc.get(0).getBankDate());
//    			  row.getCell("cashAmount").setValue(rc.get(0).getReceiptAmount()) ;
//    			  row.getCell("bankAccountName").setValue(rc.get(0).getBankAccountName()) ;
//    			  row.getCell("bankAccount").setValue(rc.get(0).getBankAccount());
//    		  }else{
//    			  //清空本次选择
//    			  row.getCell(e.getColIndex()).setValue(null);
//    			  row.getCell("bankDate").setValue(null);
//    			  row.getCell("cashAmount").setValue(null);
//    			  row.getCell("bankAccountName").setValue(null);
//    			  row.getCell("bankAccount").setValue(null);
//    		  }
//    	  }else{
//    		  row.getCell(e.getColIndex()).setValue(null);
//    	  }
//      }
      if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals("advanceAmount"))	
      {
    	  if(e.getValue()!=null){
    		  BigDecimal amount = ((BigDecimal) row.getCell("advanceAmount").getValue()).multiply(new BigDecimal(-1));
    		  row.getCell("amount").setValue(amount);
    	  }
    	  
      }
      if(kdtEntrys.getColumn(e.getColIndex())!=null&&kdtEntrys.getColumn(e.getColIndex()).getKey().equals("bizNumber"))	
      {
    	  if(e.getValue()!=null){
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

    					row.getCell("exportDate").setValue(teninfo.getExportDate());
    					row.getCell("startDate").setValue(teninfo.getStartDate());
    					
    					AdvanceManagementEntryInfo adEntry= (AdvanceManagementEntryInfo)row.getUserObject()	;
    					adEntry.setRentAppId(rsAppId);
    				}else if ("2".equals(type)){
    					TenantContractAssEntryInfo entry = TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryInfo("select *,costType.*,revObject.* where id='"+rsAppId+"'");
    					row.getCell("costType").setValue(entry.getCostType());		   
    					row.getCell("issue").setValue(null);
    					
    					row.getCell("exportDate").setValue(teninfo.getExportDate());
    					row.getCell("startDate").setValue(teninfo.getStartDate());
    					row.getCell("appId").setValue(rsAppId);
    					AdvanceManagementEntryInfo adEntry= (AdvanceManagementEntryInfo)row.getUserObject()	;
    					adEntry.setAppId(rsAppId);
    				}
    			}
    	  }else{
    		//清空本次选择
  			row.getCell(e.getColIndex()).setValue(null);
  			row.getCell("costType").setValue(null);
  			row.getCell("issue").setValue(null);
  			row.getCell("advanceAmount").setValue(null);
    	  }
      }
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
	

	/**
	 * 新增自定义核算项目
	 * @param name	
	 * @param row
	 */
	private void createGeneralAsstActType(String name, IRow row) {
		GeneralAsstActTypeGroupInfo groupInfo;
		CompanyOrgUnitInfo company;
		try {
			//TODO	自定义核算项目类别   暂时使用项目，待添加供应商自定义核算类别后更换
			groupInfo = GeneralAsstActTypeGroupFactory.getRemoteInstance().getGeneralAsstActTypeGroupInfo("where id = 'IBUAAAAAE5AF0s0M'");
			company = CompanyOrgUnitFactory.getRemoteInstance().getCompanyOrgUnitInfo("where number = 'GKZL'");
			GeneralAsstActTypeInfo typeInfo = new GeneralAsstActTypeInfo();
			typeInfo.setGroup(groupInfo);
			typeInfo.setIsEnabled(true);
			typeInfo.setIsLeaf(true);
			typeInfo.setLevel(1);
			typeInfo.setCreatorCompany(company);
			typeInfo.setName(name);
			typeInfo.setNumber(name);
			GeneralAsstActTypeFactory.getRemoteInstance().save(typeInfo);
			row.getCell("supplier").setValue(typeInfo);
		} catch (EASBizException e) {
			e.printStackTrace();
		} catch (BOSException e) {
			e.printStackTrace();
		}
	}

	/**
	 * 初始化分录供应商F7----自定义核算项目
	 */
	private void initF7() {
		BOSUuid number = SysContext.getSysContext().getCurrentCtrlUnit().getId();
		String id = number==null?"":number.toString();
		final KDBizPromptBox kdtEntrys_warehouse_PromptBox = new KDBizPromptBox();
		kdtEntrys_warehouse_PromptBox
		.setQueryInfo("com.kingdee.eas.basedata.master.auxacct.app.GeneralAsstActTypeQuery");
		kdtEntrys_warehouse_PromptBox.setVisible(true);
		kdtEntrys_warehouse_PromptBox.setEditable(true);
		kdtEntrys_warehouse_PromptBox.setDisplayFormat("$name$");
		kdtEntrys_warehouse_PromptBox.setEditFormat("$name$");
		kdtEntrys_warehouse_PromptBox.setCommitFormat("$name$");
		this.kdtEntrys.getColumn("supplier").setEditor(
				(new KDTDefaultCellEditor(kdtEntrys_warehouse_PromptBox)));
		EntityViewInfo entityView = new EntityViewInfo();
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(
				new FilterItemInfo("group.id", "IBUAAAAAE5AF0s0M"));
		filter.getFilterItems().add(
				new FilterItemInfo("cu.id",id));
		entityView.setFilter(filter);
		kdtEntrys_warehouse_PromptBox.setEntityViewInfo(entityView);
		KDTDefaultCellEditor kdtEntrys_warehouse_CellEditor = new KDTDefaultCellEditor(
				kdtEntrys_warehouse_PromptBox);
		this.kdtEntrys.getColumn("supplier").setEditor(
				kdtEntrys_warehouse_CellEditor);
		ObjectValueRender kdtEntrys_warehouse_OVR = new ObjectValueRender();  
		kdtEntrys_warehouse_OVR.setFormat(new BizDataFormat("$name$"));  
		this.kdtEntrys.getColumn("supplier").setRenderer(kdtEntrys_warehouse_OVR);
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
     * 保存按钮提示
     */
    public void actionSave_actionPerformed(ActionEvent e) throws Exception
    {
    	verifyInput(e);
    	super.actionSave_actionPerformed(e);
    	int showConfirm2 = MsgBox.showConfirm2("是否生成对应预制证？");
    	if(showConfirm2 == 0){
    		String ID = this.getEditData().getId().toString();
    		AdvanceManagementInfo amInfo = AdvanceManagementFactory.getRemoteInstance().getAdvanceManagementInfo("select *,entrys.* where id ='"+ID+"'");
			AdvanceManagementEntryInfo entryInfo = amInfo.getEntrys().get(0);
			//配置为不生成预制证
			if (amInfo.isIsActPro() ||  entryInfo.isNoToVoucher()) {
				MsgBox.showInfo("所选单据无需生成预制证。\n注：（已配合其他单据生成预制证或配置不生成预制证）! \n");
			}else{
				String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(ID,"Eleasing_BizChage_AdvanceManagement4XX",null);
				if (generateVoucherTemp.length() > 0) {
					MsgBox.showInfo(generateVoucherTemp);
				}else{
					MsgBox.showInfo("生成预制证成功！");
				}
			}
    	}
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
		return com.kingdee.eas.custom.bills.AdvanceManagementFactory.getRemoteInstance();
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
		com.kingdee.eas.custom.bills.AdvanceManagementInfo objectValue = new com.kingdee.eas.custom.bills.AdvanceManagementInfo();
		objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));

		return objectValue;
	}

}