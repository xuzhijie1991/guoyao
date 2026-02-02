/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import icepdf.el;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JFileChooser;

import org.apache.log4j.Logger;
import org.apache.poi4cp.hssf.usermodel.HSSFCellStyle;
import org.apache.poi4cp.hssf.usermodel.HSSFFont;
import org.apache.poi4cp.hssf.usermodel.HSSFRow;
import org.apache.poi4cp.hssf.usermodel.HSSFSheet;
import org.apache.poi4cp.hssf.usermodel.HSSFWorkbook;
import org.apache.poi4cp.hssf.util.CellRangeAddress;
import org.apache.poi4cp.hssf.util.HSSFColor;
import org.apache.poi4cp.ss.usermodel.CellStyle;
import org.apache.poi4cp.ss.usermodel.DataFormat;
import org.apache.poi4cp.ss.util.RegionUtil;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.KDTable;
import com.kingdee.bos.ctrl.kdf.table.event.KDTEditEvent;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.ISQLExecutor;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.ui.face.IUIWindow;
import com.kingdee.bos.ui.face.UIFactory;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.common.client.UIContext;
import com.kingdee.eas.common.client.UIFactoryName;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.bills.BasAssChangeTaxEntryCollection;
import com.kingdee.eas.custom.bills.BasAssChangeTaxEntryInfo;
import com.kingdee.eas.custom.bills.BasAssChangeTaxInfo;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.RentTaxChangeEntryInfo;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.custom.bills.TaxRateInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.beforeOrAfterEnum;
import com.kingdee.eas.custom.util.excelUtil;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.sun.org.apache.bcel.internal.generic.NEW;

/**
 * output class name
 */
public class BasAssChangeTaxEditUI extends AbstractBasAssChangeTaxEditUI
{
	private static final Logger logger = CoreUIObject.getLogger(BasAssChangeTaxEditUI.class);

	/**
	 * output class constructor
	 */
	public BasAssChangeTaxEditUI() throws Exception
	{
		super();
	}
	/**
	 * output loadFields method
	 */
	public void loadFields()
	{
		super.loadFields();
	}

	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		
		//Dimension screenSize1 = Toolkit.getDefaultToolkit().getScreenSize();
		//Dimension screenSize = new Dimension();
		//screenSize.setSize(800, 200);
		//this.setPreferredSize(screenSize);
		
		//this.toolBar.setVisible(false);
		this.actionAttachment.setVisible(false);
		this.actionAuditResult.setVisible(false);
		//this.menuBar.setVisible(false);
		this.kdtEntrys.getColumn("lessee").getStyleAttributes().setLocked(true);
		this.kdtEntrys.getColumn("tenBizType").getStyleAttributes().setLocked(true);
		this.kdtEntrys.getColumn("revObject").getStyleAttributes().setLocked(true);
		this.kdtEntrys.getColumn("payWay").getStyleAttributes().setLocked(true);
		this.kdtEntrys.getColumn("befTaxRate").getStyleAttributes().setLocked(true);
		this.kdtEntrys.getColumn("adjustTax").getStyleAttributes().setLocked(true);
		this.kdtEntrys.getColumn("planAmount").getStyleAttributes().setLocked(true);
		this.kdtEntrys.getColumn("packetDate").getStyleAttributes().setLocked(true);
		this.kdtEntrys.getColumn("planDate").getStyleAttributes().setLocked(true);
		this.kdtEntrys.getColumn("costType").getStyleAttributes().setLocked(true);
		this.kDUpdate.setEnabled(true);
		this.kDUpdateBasis.setEnabled(true);
		this.kDTemplate.setEnabled(true);
		this.kDImport.setEnabled(true);
		this.kDCreateVoucher.setVisible(false);
		//this.kdtEntrys.getColumn("lessee").getStyleAttributes().setLocked(true);
		setTaxRateFilter();
		setContractFilter();
	}

	/**
	 * 税率过滤条件
	 */
	private void setTaxRateFilter(){
		EntityViewInfo entity = new EntityViewInfo(); 
		FilterInfo filter = new FilterInfo();
		//设置过滤条件 
		filter.getFilterItems().add(new FilterItemInfo("startUsing",1,CompareType.EQUALS));
		//filter.getFilterItems().add(new FilterItemInfo("costType.number","paymentType01",CompareType.EQUALS));
		filter.setMaskString("#0");
		entity.setFilter(filter);
		((KDBizPromptBox) kdtEntrys.getColumn("aftTax").getEditor().getComponent()).setEntityViewInfo(entity);
	}

	private void setContractFilter() {
		KDBizPromptBox bizNumberF7 = (KDBizPromptBox)this.kdtEntrys.getColumn("contractNo").getEditor().getComponent();
		EntityViewInfo entity = new EntityViewInfo(); 
		bizNumberF7.getEntityViewInfo();
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(new FilterItemInfo("isLast",true,CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("status","1",CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("status","2",CompareType.EQUALS));
		filter.getFilterItems().add(new FilterItemInfo("status","5",CompareType.EQUALS));
		filter.setMaskString("#0 and (#1 or #2 or #3)");	
		entity.setFilter(filter); 
		bizNumberF7.setEntityViewInfo(entity);
	}

	/**
	 * output storeFields method
	 */
	public void storeFields()
	{
		super.storeFields();
	}

	@Override
	protected void verifyInput(ActionEvent e) throws Exception {
		storeFields();
		BasAssChangeTaxEntryCollection collection = editData.getEntrys();
		for (int i = 0;i<collection.size();i++) {
			BasAssChangeTaxEntryInfo entry = collection.get(i);
			if(entry.getPlanDate()==null){
				MsgBox.showWarning(this, "计划日期不能为空！");
				SysUtil.abort();
			}
			if(entry.getContractNo()==null){
				MsgBox.showWarning(this, "业务合同编号不能为空！");
				SysUtil.abort();
			}
			if(entry.getAftTaxRate()==null){
				MsgBox.showWarning(this, "变更后税率不能为空！");
				SysUtil.abort();
			}
			if(entry.getAdjAmount()==null){
				MsgBox.showWarning(this, "调整金额不能为空！");
				SysUtil.abort();
			}
			if(entry.getPlanAmount()!=null){
				if(entry.getAdjAmount().compareTo(entry.getPlanAmount())==1){
					MsgBox.showWarning(this, "调整金额不能大于计划金额！");
					SysUtil.abort();
				}
			}
		}	
		super.verifyInput(e);
	}

	@Override
	protected void kDUpdate_actionPerformed(ActionEvent e) throws Exception {
		kdtEntrys.getEditManager().stopEditing();
		int count = kdtEntrys.getRowCount();
		//verifyInput(e);
		String msg = "";
		String bizNumber = "";
		List<BOSUuid> list = new ArrayList<BOSUuid>();;
		//获取分录中所有的合同编号
		for (int i = 0; i < count; i++) {
			IRow row = kdtEntrys.getRow(i);
			TenantContractInfo info = (TenantContractInfo) row.getCell("contractNo").getValue();
			CostTypeInfo  costInfo = (CostTypeInfo) row.getCell("costType").getValue();
			BOSUuid costTypeId = null;
			if(costInfo!=null){
				costTypeId = costInfo.getId();
			}
			Date date = (Date) row.getCell("planDate").getValue();
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
			String planDate = "";
			if(date!=null){
				planDate = simpleDateFormat.format(date);
			}
			if(row.getCell("superId").getValue()!=null){
				list.add(BOSUuid.read(row.getCell("superId").getValue().toString()));
			}//else{
				if(info!=null&&costInfo!=null&&date!=null){
					bizNumber = bizNumber + info.getNumber();
					//通过合同编号获取合同数据
					TenantContractInfo tenInfo = TenantContractFactory.getRemoteInstance().getTenantContractInfo("select *,Tenant.*,TenBizType.*,Entrys.*,AssEntrys.* where number = '"+info.getNumber()+"' and isLast = 1");
					//获取合同的收付情况分录
					TenantContractAssEntryCollection assEntryInfo = TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryCollection("where parent = '"+tenInfo.getId()+"' and superId is null");
					if(assEntryInfo.size()>0){
						int planCount = 0;
						//循环对分录进行赋值
						for (int j = 0; j < assEntryInfo.size(); j++) {
							TenantContractAssEntryInfo assInfo = assEntryInfo.get(j);
							if(assInfo.getSuperId()==null){
								row.getCell("contractNo").setValue(tenInfo);
								row.getCell("lessee").setValue(tenInfo.getTenant());
								row.getCell("tenBizType").setValue(tenInfo.getTenBizType());
								BigDecimal befTax = new BigDecimal(0.0000);
								BigDecimal aftTax = new BigDecimal(0.0000);
								if(assInfo.getPlanDate()!=null&&assInfo.getCostType()!=null){
									String assPlanDate = simpleDateFormat.format(assInfo.getPlanDate());
									CostTypeInfo costTypeInfo = CostTypeFactory.getRemoteInstance().getCostTypeInfo(new ObjectUuidPK(assInfo.getCostType().getId()));
									if(planDate.equals(assPlanDate)&&costTypeId.equals(costTypeInfo.getId())/*&&!list.contains(assInfo.getId())*/){
										if(planCount<1){
											planCount++;
											if(assInfo.getTaxRateStr()!=null){
												//TaxRateInfo taxRateInfo = TaxRateFactory.getRemoteInstance().getTaxRateInfo(new ObjectUuidPK(assInfo.getTaxRate().getId()));
												row.getCell("befTaxRate").setValue(assInfo.getTaxRateStr());
												befTax = assInfo.getTaxRateStr();
											}
											if(row.getCell("aftTaxRate").getValue()!=null){
												Object aftTaxStr = row.getCell("aftTaxRate").getValue();
												aftTax = new BigDecimal(aftTaxStr.toString());
											}
											Object adjAmount = row.getCell("adjAmount").getValue();
											BigDecimal decimal = adjTaxCount(befTax,aftTax,adjAmount);
											row.getCell("adjustTax").setValue(decimal);
											row.getCell("planDate").setValue(assInfo.getPlanDate());
											row.getCell("costType").setValue(costTypeInfo);
											row.getCell("planAmount").setValue(assInfo.getTaxAmount());
											row.getCell("payWay").setValue(assInfo.getPayWay());
											row.getCell("superId").setValue(assInfo.getId());
											list.add(assInfo.getId());
											if(assInfo.getRevObject()!=null){
												SupplierInfo supplierInfo = SupplierFactory.getRemoteInstance().getSupplierInfo("select * where id = '"+assInfo.getRevObject().getId()+"'");
												row.getCell("revObject").setValue(supplierInfo);
											}
										}else{
											IRow newRow =  kdtEntrys.addRow();
											newRow.getCell("contractNo").setValue(tenInfo);
											newRow.getCell("lessee").setValue(tenInfo.getTenant());
											newRow.getCell("tenBizType").setValue(tenInfo.getTenBizType());
											if(assInfo.getTaxRateStr()!=null){
												//TaxRateInfo taxRateInfo = TaxRateFactory.getRemoteInstance().getTaxRateInfo(new ObjectUuidPK(assInfo.getTaxRate().getId()));
												newRow.getCell("befTaxRate").setValue(assInfo.getTaxRateStr());
												befTax = assInfo.getTaxRateStr();
											}
											newRow.getCell("planDate").setValue(assInfo.getPlanDate());
											newRow.getCell("costType").setValue(costTypeInfo);
											newRow.getCell("planAmount").setValue(assInfo.getTaxAmount());
											newRow.getCell("payWay").setValue(assInfo.getPayWay());
											newRow.getCell("superId").setValue(assInfo.getId());
											list.add(assInfo.getId());
											if(assInfo.getRevObject()!=null){
												SupplierInfo supplierInfo = SupplierFactory.getRemoteInstance().getSupplierInfo(new ObjectUuidPK(assInfo.getRevObject().getId()));
												newRow.getCell("revObject").setValue(supplierInfo);
											}
										}
									}else if(planDate.equals(assPlanDate)&&costTypeId.equals(costTypeInfo.getId())/*&&list.contains(assInfo.getId())*/&&row.getCell("superId").getValue()==null){
										kdtEntrys.removeRow(row.getRowIndex());
										break ;
									}else{
										row.getCell("planDate").setValue(date);
										row.getCell("costType").setValue(costInfo);
										//int oldRowId = i;
										if(j==assEntryInfo.size()-1&&planCount==0){
											if("".equals(msg)){
												msg = msg +"第"+(i+1)+"行未找到款项类型为："+costInfo.getName()+",计划日期为："+planDate+"的收付计划";
											}else{
												msg = msg +"/第"+(i+1)+"行未找到款项类型为："+costInfo.getName()+",计划日期为："+planDate+"的收付计划";
											}
										}
									}
								}
							}
						}
					}else{
						msg = msg +"合同："+info.getNumber()+"收付数据不存在";
					}
				}else if(info == null&&costInfo!=null&&date!=null){
					if("".equals(msg)){
						msg = msg+"第"+(i+1)+"行，合同编号为空";
					}else{
						msg = msg+"/第"+(i+1)+"行，合同编号为空";
					}
				}else if(costInfo == null&&date!=null&&info!=null){
					if("".equals(msg)){
						msg = msg+"第"+(i+1)+"行，款项类型为空";
					}else{
						msg = msg+"/第"+(i+1)+"行，款项类型为空";
					}
				}else if(date == null&&costInfo!=null&&info!=null){
					if("".equals(msg)){
						msg = msg+"第"+(i+1)+"行，计划日期为空";
					}else{
						msg = msg+"/第"+(i+1)+"行，计划日期为空";
					}	
				}else{
					if("".equals(msg)){
						msg = msg+"第"+(i+1)+"行，数据不完整";
					}else{
						msg = msg+"/第"+(i+1)+"行，数据不完整";
					}
				}
			}
		//}	
		if(!msg.equals("")){
			MsgBox.showInfo(msg);
		}else if(!"".equals(bizNumber)){
			MsgBox.showInfo("数据更成功！");
		}
		super.kDUpdate_actionPerformed(e);
	}


	@Override
	protected void kDUpdateBasis_actionPerformed(ActionEvent e)
	throws Exception {
		try {
			verifyInput(e);
			BasAssChangeTaxInfo info = this.editData;
			info.put("updateBasAss", true);
			actionSave_actionPerformed(e);
			MsgBox.showConfirm2("基础资料税率刷新成功");
		} catch (Exception e2) {
			throw new EASBizException(new NumericExceptionSubItem("",e2.getMessage()));
		}
		
		super.kDUpdateBasis_actionPerformed(e);
	}

	@Override
	protected void kdtEntrys_editStopped(KDTEditEvent e) throws Exception {
		super.kdtEntrys_editStopped(e);
		int rowIndex = e.getRowIndex();
		IRow row = kdtEntrys.getRow(rowIndex);
		BigDecimal decimal = new BigDecimal(0.0000);
		//根据变更后的税率计算不含税金额
		if(e.getColIndex()==kdtEntrys.getColumnIndex("befTaxRate")||e.getColIndex()==kdtEntrys.getColumnIndex("aftTaxRate")||e.getColIndex()==kdtEntrys.getColumnIndex("adjAmount")){
			BigDecimal befTax = new  BigDecimal(0.00); 
			Object befTaxRate =   row.getCell("befTaxRate").getValue();
			befTax = befTaxRate == null?BigDecimal.ZERO:new BigDecimal(befTaxRate.toString());
			BigDecimal aftTax = new  BigDecimal(0.00); 
			Object aftTaxRate =  row.getCell("aftTaxRate").getValue();
			aftTax = aftTaxRate == null?BigDecimal.ZERO:new BigDecimal(aftTaxRate.toString());
			Object adjAmount = row.getCell("adjAmount").getValue();
			if(befTax!=null&&aftTax!=null){
				decimal = adjTaxCount(befTax,aftTax,adjAmount);
				row.getCell("adjustTax").setValue(decimal);
			}
		}
		if(e.getColIndex()==kdtEntrys.getColumnIndex("contractNo")){
			if(e.getValue()!=null){
				if(e.getOldValue()!=null&&!e.getOldValue().equals(e.getValue())){
					row.getCell("costType").setValue(null);		   
					row.getCell("revObject").setValue(null);
					row.getCell("lessee").setValue(null);
					row.getCell("tenBizType").setValue(null);
					row.getCell("packetDate").setValue(null);
					row.getCell("payWay").setValue(null);
					row.getCell("befTaxRate").setValue(null);
					row.getCell("planDate").setValue(null);
					row.getCell("planAmount").setValue(null);
					row.getCell("superId").setValue(null);
					row.getCell("aftTaxRate").setValue(null);
					row.getCell("adjAmount").setValue(null);
					row.getCell("adjustTax").setValue(null);
				}
        		TenantContractInfo ti=(TenantContractInfo)e.getValue();
        		Map map = new UIContext(this);
        		map.put("contractId", ti.getId());
        		map.put("type", "ass");
        		map.put("bizParam", "CHANGETAX");
        		map.put("info", ti);
        		IUIWindow uiWindow = UIFactory.createUIFactory(UIFactoryName.MODEL).create(
        				"com.kingdee.eas.custom.bills.client.IncomeSummaryUpdateUI", map, null, null);
        		if(uiWindow!=null){
        			uiWindow.getUIObject().setUITitle("选择付款计划");
        			uiWindow.show();
        		}
        		Map rsMap=uiWindow.getUIObject().getUIContext();
        		TenantContractInfo contractInfo = TenantContractFactory.getRemoteInstance().getTenantContractInfo("select *,tenant.*,bizTypeDisplay.* where id = '"+ti.getId()+"'");
        		if(rsMap.keySet().contains("rsAppId")){
        			String rsAppId=rsMap.get("rsAppId").toString();
        			TenantContractAssEntryCollection tc=TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryCollection("select *,costType.*,revObject.* where id='"+rsAppId+"'");
        			if(tc.size()>0)
        			{
        				TenantContractAssEntryInfo tei=tc.get(0);
        				row.getCell("costType").setValue(tei.getCostType());		   
        				row.getCell("revObject").setValue(tei.getRevObject());
        				row.getCell("lessee").setValue(contractInfo.getTenant());
        				row.getCell("tenBizType").setValue(contractInfo.getBizTypeDisplay());
        				row.getCell("packetDate").setValue(contractInfo.getExportDate());
        				row.getCell("payWay").setValue(tei.getPayWay());
        				row.getCell("befTaxRate").setValue(tei.getTaxRateStr());
        				row.getCell("planDate").setValue(tei.getPlanDate());
        				row.getCell("planAmount").setValue(tei.getTaxAmount());
        				row.getCell("superId").setValue(tei.getId());
        				BigDecimal befTax = new  BigDecimal(0.00); 
        				Object befTaxRate =   tei.getTaxRateStr();
        				befTax = befTaxRate == null?BigDecimal.ZERO:new BigDecimal(befTaxRate.toString());
        				BigDecimal aftTax = new  BigDecimal(0.00); 
        				Object aftTaxRate =  row.getCell("aftTaxRate").getValue();
        				aftTax = aftTaxRate == null?BigDecimal.ZERO:new BigDecimal(aftTaxRate.toString());
        				Object adjAmount = row.getCell("adjAmount").getValue();
        				if(befTax!=null&&aftTax!=null){
        					decimal = adjTaxCount(befTax,aftTax,adjAmount);
        					row.getCell("adjustTax").setValue(decimal);
        				}
        				//PaymentManagementEntryInfo entry= (PaymentManagementEntryInfo)row.getUserObject()	;
        				//entry.setAppId(rsAppId);
        			}
        		}
			}else{
				row.getCell("costType").setValue(null);		   
				row.getCell("revObject").setValue(null);
				row.getCell("lessee").setValue(null);
				row.getCell("tenBizType").setValue(null);
				row.getCell("packetDate").setValue(null);
				row.getCell("payWay").setValue(null);
				row.getCell("befTaxRate").setValue(null);
				row.getCell("planDate").setValue(null);
				row.getCell("planAmount").setValue(null);
				row.getCell("superId").setValue(null);
				row.getCell("aftTaxRate").setValue(null);
				row.getCell("adjAmount").setValue(null);
				row.getCell("adjustTax").setValue(null);
			}
		}
		if(e.getColIndex()==kdtEntrys.getColumnIndex("planDate")||e.getColIndex()==kdtEntrys.getColumnIndex("costType")){
			row.getCell("revObject").setValue(null);
			row.getCell("befTaxRate").setValue(null);
			row.getCell("planAmount").setValue(null);
			row.getCell("adjAmount").setValue(null);
			row.getCell("adjustTax").setValue(null);
		}
		//校验当前选择税率是否合法
		/*		if(e.getColIndex()==kdtEntrys.getColumnIndex("aftTax")||e.getColIndex()==kdtEntrys.getColumnIndex("costType")||e.getColIndex()==kdtEntrys.getColumnIndex("tenBizType")){
			TaxRateInfo aftTax = (TaxRateInfo) row.getCell("aftTax").getValue();
			CostTypeInfo costTypeInfo = (CostTypeInfo) row.getCell("costType").getValue();
			TenBizTypeInfo tenBizTypeInfo = (TenBizTypeInfo) row.getCell("tenBizType").getValue();
			if(aftTax!=null&&costTypeInfo!=null&&tenBizTypeInfo!=null){
				aftTax = TaxRateFactory.getRemoteInstance().getTaxRateInfo("where id = '"+aftTax.getId()+"' and startUsing = 1");
				if(!aftTax.getBizType().getId().equals(tenBizTypeInfo.getId())||!aftTax.getCostType().getId().equals(costTypeInfo.getId())){
					row.getCell("aftTax").setValue(null);
					throw new EASBizException(new NumericExceptionSubItem("","该税率不适用于当前业务类型或费用类型"));
				}
			}
		}*/
	}

	private BigDecimal adjTaxCount(Object berTax,Object aftTax,Object adjAmount){
		BigDecimal adjustTax = new BigDecimal(0.0000);
		if(berTax!=null&&aftTax!=null&&adjAmount!=null){
			BigDecimal decimalBerTax = (new BigDecimal(berTax.toString())).divide(BigDecimal.valueOf(100));
			BigDecimal decimalaftTax = (new BigDecimal(aftTax.toString())).divide(BigDecimal.valueOf(100));
			BigDecimal decimaladjAmount = new BigDecimal(adjAmount.toString());	

			if(decimalBerTax.compareTo(BigDecimal.ZERO)==1&&decimalaftTax.compareTo(BigDecimal.ZERO)==1){
				BigDecimal befAdj = (decimaladjAmount.divide(decimalBerTax.add(BigDecimal.ONE),2,BigDecimal.ROUND_HALF_UP)).multiply(decimalBerTax);
				BigDecimal aftAdj = (decimaladjAmount.divide(decimalaftTax.add(BigDecimal.ONE),2,BigDecimal.ROUND_HALF_UP)).multiply(decimalaftTax);
				adjustTax =  aftAdj.subtract(befAdj);
			}
		}
		return adjustTax;
	}

	/**
	 * 数据导入
	 */
	@Override
	protected void kDImport_actionPerformed(ActionEvent e) throws Exception {
		try {
			//获取解析excel后得到的数据
			List<Map<String, Object>> list = excelUtil.setExcelImport(3);
			if(list != null){
				for (int i = 0; i < list.size(); i++) {
					int rowCount =  kdtEntrys.getRowCount();
					Map<String, Object> map =  list.get(i);
					if(i<rowCount){
						IRow row = kdtEntrys.getRow(i);
						if(map.get("contractNo")!=null){
							TenantContractCollection tenantContractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number='"+map.get("contractNo")+"'");
							if(tenantContractCollection.size()>0){
								row.getCell("contractNo").setValue(tenantContractCollection.get(0));
							}else{
								kdtEntrys.removeRows();
								throw new Exception("没有找到对应的合同，合同编码为："+map.get("contractNo"));
							}
						}
						if(map.get("costType")!=null){
							CostTypeCollection costTypeCollection = CostTypeFactory.getRemoteInstance().getCostTypeCollection("where name='"+map.get("costType")+"'");
							if(costTypeCollection.size()>0){
								row.getCell("costType").setValue(costTypeCollection.get(0));
							}else{
								kdtEntrys.removeRows();
								throw new Exception("没有找到对应的款项类别，款项类别名称为："+map.get("costType"));
							}

						}
						if(map.get("planDate")!=null){
							if(isValidDate(map.get("planDate").toString())){
								SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
								Date date = format.parse(map.get("planDate").toString());
								row.getCell("planDate").setValue(date);
							}else{
								kdtEntrys.removeRows();
								throw new Exception("计划日期格式不对："+map.get("planDate"));
							}

						}
						if(map.get("taxRate")!=null){
							if(isNumeric(map.get("taxRate").toString())){
								Long number =Math.round(new Double(map.get("taxRate").toString()));
								row.getCell("aftTaxRate").setValue(number.toString());
							}else{
								kdtEntrys.removeRows();
								throw new Exception("税率格式不对："+map.get("taxRate"));
							}
						}
						if(map.get("adjAmount")!=null){
							if(isNumeric(map.get("adjAmount").toString())){
								Long number =Math.round(new Double(map.get("adjAmount").toString()));
								row.getCell("adjAmount").setValue(number.toString());
							}else{
								kdtEntrys.removeRows();
								throw new Exception("调整金额格式不对："+map.get("adjAmount"));
							}
						}
					}else{
						IRow row = kdtEntrys.addRow();
						if(map.get("contractNo")!=null){
							TenantContractCollection tenantContractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number='"+map.get("contractNo")+"'");
							if(tenantContractCollection.size()>0){
								row.getCell("contractNo").setValue(tenantContractCollection.get(0));
							}else{
								kdtEntrys.removeRows();
								throw new Exception("没有找到对应的合同，合同编码为："+map.get("contractNo"));
							}
						}
						if(map.get("costType")!=null){
							CostTypeCollection costTypeCollection = CostTypeFactory.getRemoteInstance().getCostTypeCollection("where number='"+map.get("costType")+"'");
							if(costTypeCollection.size()>0){
								row.getCell("costType").setValue(costTypeCollection.get(0));
							}else{
								kdtEntrys.removeRows();
								throw new Exception("没有找到对应的款项类别，款项类别编码为："+map.get("costType"));
							}

						}
						if(map.get("planDate")!=null){
							if(isValidDate(map.get("planDate").toString())){
								SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
								Date date = format.parse(map.get("planDate").toString());
								row.getCell("planDate").setValue(date);
							}else{
								kdtEntrys.removeRows();
								throw new Exception("计划日期格式不对："+map.get("planDate"));
							}

						}
						if(map.get("taxRate")!=null){
							if(isNumeric(map.get("taxRate").toString())){
								Long number =Math.round(new Double(map.get("taxRate").toString()));
								row.getCell("aftTaxRate").setValue(number.toString());
							}else{
								kdtEntrys.removeRows();
								throw new Exception("税率格式不对："+map.get("taxRate"));
							}
						}
						if(map.get("adjAmount")!=null){
							if(isNumeric(map.get("adjAmount").toString())){
								Long number =Math.round(new Double(map.get("adjAmount").toString()));
								row.getCell("adjAmount").setValue(number.toString());
							}else{
								kdtEntrys.removeRows();
								throw new Exception("调整金额格式不对："+map.get("adjAmount"));
							}
						}
					}
				}
				MsgBox.showConfirm2("数据导入成功！");
			}
		} catch (Exception e2) {
			kdtEntrys.removeRows();
			MsgBox.showConfirm2("数据导入失败，失败原因："+e2.getMessage());
			e2.printStackTrace();
		}
		//super.kDImport_actionPerformed(e);
	}
	/**
	 * 模板导出
	 */
	@Override
	protected void kDTemplate_actionPerformed(ActionEvent e) throws Exception {
		try {
			JFileChooser chooser = new JFileChooser();
			chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);//设置只能选择目录
			int returnVal = chooser.showOpenDialog(null);
			//获取用户选择的导出路径
			String url = null ;
			if(returnVal == JFileChooser.APPROVE_OPTION) {
				url =chooser.getSelectedFile().getPath() ;
			}
			if(returnVal == 0){
				File file = new File(url+"\\基础资产税率变更模板.xls");
				HSSFWorkbook workBook = new HSSFWorkbook();
				//设置字体样式
				HSSFFont font = workBook.createFont();
				font.setColor(HSSFColor.BLACK.index);                 // 颜色
				font.setFontHeightInPoints((short) 15);             // 字体大小
				font.setFontName("仿宋_GB2312");                     // 字体
				font.setBoldweight(HSSFFont.BOLDWEIGHT_NORMAL);     // 加粗
				//设置单元格样式
				HSSFCellStyle cellStyle = workBook.createCellStyle();
				cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); //下边框
				cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);   //左边框
				cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);    //上边框
				cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);  //右边框

				cellStyle.setAlignment(HSSFCellStyle.ALIGN_JUSTIFY);
				cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);   
				//cellStyle.setFillForegroundColor(HSSFColor.RED.index);           //设置前景色 
				cellStyle.setFillBackgroundColor(HSSFColor.LIGHT_YELLOW.index);    //设置背景颜色    
				cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中
				//设置日期格式  其他类型的字段，也在cellStyle下设置
				//cellStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat(“m/d/yy h:mm”));  
				cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中

				//建立新的sheet对象（excel的表单）
				HSSFSheet sheet = workBook.createSheet("基础资产税率变更");       //创建工作表（Excel页签）
				sheet.setDefaultRowHeightInPoints(10);                //设置行高
				HSSFRow row = sheet.createRow(0); //创建Excel的第一行
				row.createCell(0).setCellValue("基础资产税率");        //给第一行的单元格赋值    
				row.getCell(0).setCellStyle(cellStyle);
				row.getCell(0).getCellStyle().setFont(font);         //设置字体格式   (注意：字体样式写在单元格样式后)
				//row1.setRowStyle(cellStyle);                       //将样式应用到行，但有些样式只对单元格起作用
				//合并单元格          构造参数依次为起始行，截至行，起始列， 截至列
				CellRangeAddress cellRangeAddress = new CellRangeAddress(0,0,0,4);
				sheet.addMergedRegion(cellRangeAddress);
				//添加边框
				RegionUtil.setBorderTop(1, cellRangeAddress, sheet, workBook);
				RegionUtil.setBorderBottom(1, cellRangeAddress, sheet, workBook);
				RegionUtil.setBorderLeft(1, cellRangeAddress, sheet, workBook);
				RegionUtil.setBorderRight(1, cellRangeAddress, sheet, workBook);
				HSSFRow row0 = sheet.createRow(1);
				CellStyle style1 = workBook.createCellStyle();
				style1.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中 
				style1.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中
				// 设置为文本格式，防止变成科学计数法
				DataFormat format = workBook.createDataFormat();
				style1.setDataFormat(format.getFormat("@"));
				sheet.setDefaultColumnStyle(0, style1);//设置整列单元格数据格式为文本
				sheet.setDefaultColumnStyle(1, style1);//设置整列单元格数据格式为文本
				sheet.setDefaultColumnStyle(2, style1);//设置整列单元格数据格式为文本
				sheet.setDefaultColumnStyle(3, style1);//设置整列单元格数据格式为文本
				sheet.setDefaultColumnStyle(4, style1);//设置整列单元格数据格式为文本
				sheet.setColumnWidth(0, 30*256);
				sheet.setColumnWidth(1, 30*256);
				sheet.setColumnWidth(2, 30*256);
				sheet.setColumnWidth(3, 30*256);
				sheet.setColumnWidth(4, 30*256);
				row0.createCell(0).setCellValue("业务合同编号");
				row0.createCell(1).setCellValue("款项类别");
				row0.createCell(2).setCellValue("计划日期");
				row0.createCell(3).setCellValue("变更税率");
				row0.createCell(4).setCellValue("调整金额");
				row0.getCell(0).setCellStyle(style1);
				row0.getCell(1).setCellStyle(style1);
				row0.getCell(2).setCellStyle(style1);
				row0.getCell(3).setCellStyle(style1);
				row0.getCell(4).setCellStyle(style1);
				HSSFRow row1 = sheet.createRow(2);
				CellStyle style2 = workBook.createCellStyle();
				style2.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中 
				style2.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中
				row1.createCell(0).setCellValue("contractNo");
				row1.createCell(1).setCellValue("costType");
				row1.createCell(2).setCellValue("planDate");
				row1.createCell(3).setCellValue("taxRate");
				row1.createCell(4).setCellValue("adjAmount");
				row1.getCell(0).setCellStyle(style2);
				row1.getCell(1).setCellStyle(style2);
				row1.getCell(2).setCellStyle(style2);
				row1.getCell(3).setCellStyle(style2);
				row1.getCell(4).setCellStyle(style2);
				//File srcFile = new File(url);
				if(file.exists()){  //当文件已存在时，
					//处理方式二：
					//将Excel复制到指定地方在创建新的Excel。
					//cutFile(srcFile, decFile);

					//处理方式一：
					//删除原有 。导出时，最好关闭原有的Excel，并且打卡新导出的Excel时，最好刷新下当前文件夹，以为重复操作有时会存在缓存。
					file.delete();
				}
				OutputStream fileOut = new FileOutputStream(file);
				workBook.write(fileOut);
				fileOut.close();
				MsgBox.showConfirm2("基础资产税率变更模板导出成功！");
			}
		} catch (Exception e2) {
			// TODO: handle exception
			e2.printStackTrace();
			throw new  EASBizException(new NumericExceptionSubItem("","模板导出失败，失败原因："+e2.getMessage()));
		}
		//super.kDTemplate_actionPerformed(e);
	}

	/**
	 * 朱峻宵：判断字符串是否为合法日期
	 * @param strDate
	 * @return
	 */
	public static boolean isValidDate(String strDate) {
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		try {
			// 设置lenient为false. 否则SimpleDateFormat会比较宽松地验证日期，比如2018-02-29会被接受，并转换成2018-03-01 

			format.setLenient(false);
			Date date = format.parse(strDate);

			//判断传入的yyyy年-MM月-dd日 字符串是否为数字
			String[] sArray = strDate.split("-");
			for (String s : sArray) {
				boolean isNum = s.matches("[0-9]+");
				//+表示1个或多个（如"3"或"225"），*表示0个或多个（[0-9]*）（如""或"1"或"22"），?表示0个或1个([0-9]?)(如""或"7")
				if (!isNum) {
					return false;
				}
			}
		} catch (Exception e) {
			// e.printStackTrace();
			// 如果throw java.text.ParseException或者NullPointerException，就说明格式不对
			return false;
		}

		return true;
	}

	private static PeriodInfo getPeriod() throws EASBizException, BOSException{
		CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
		ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();
		String oql = " where company='"+companyInfo.getId()
		+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
		PeriodInfo currentPeriod = null;
		if (iSSC.exists(oql)) {
			SystemStatusCtrolInfo ssc = iSSC.getSystemStatusCtrolInfo(oql);
			if (ssc != null) {
				currentPeriod = ssc.getCurrentPeriod();
				if (currentPeriod != null) {
					currentPeriod = PeriodFactory.getRemoteInstance().getPeriodInfo(new ObjectUuidPK(currentPeriod.getId()));
					//MsgBox.showConfirm2("当前为：会计期间："+currentPeriod+",组织为："+companyInfo.getName()+"的收入确认");
				}
			}
		}
		return currentPeriod;
	} 
	
	/**
	 * 校验是否为数字
	 * @param str
	 * @return
	 */
	public boolean isNumeric(String str) {
		Pattern pattern = Pattern.compile("^(\\-|\\+)?\\d+(\\.\\d+)?$");
		Matcher isNum = pattern.matcher(str);
		if (!isNum.matches()) {
			return false;
		}
		Double qty = new Double(str);
		/*if (qty == 0) {
			return false;
		}*/
		return true;
	}

	/**
	 * output getBizInterface method
	 */
	protected com.kingdee.eas.framework.ICoreBase getBizInterface() throws Exception
	{
		return com.kingdee.eas.custom.bills.BasAssChangeTaxFactory.getRemoteInstance();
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
		com.kingdee.eas.custom.bills.BasAssChangeTaxInfo objectValue = new com.kingdee.eas.custom.bills.BasAssChangeTaxInfo();
		objectValue.setCreator((com.kingdee.eas.base.permission.UserInfo)(com.kingdee.eas.common.client.SysContext.getSysContext().getCurrentUser()));

		return objectValue;
	}

}