/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JFileChooser;

import org.apache.log4j.Logger;
import org.apache.poi4cp.hssf.usermodel.HSSFCellStyle;
import org.apache.poi4cp.hssf.usermodel.HSSFDataFormat;
import org.apache.poi4cp.hssf.usermodel.HSSFFont;
import org.apache.poi4cp.hssf.usermodel.HSSFRow;
import org.apache.poi4cp.hssf.usermodel.HSSFSheet;
import org.apache.poi4cp.hssf.usermodel.HSSFWorkbook;
import org.apache.poi4cp.hssf.util.CellRangeAddress;
import org.apache.poi4cp.hssf.util.HSSFColor;
import org.apache.poi4cp.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi4cp.ss.usermodel.Cell;
import org.apache.poi4cp.ss.usermodel.CellStyle;
import org.apache.poi4cp.ss.usermodel.DataFormat;
import org.apache.poi4cp.ss.usermodel.DataFormatter;
import org.apache.poi4cp.ss.usermodel.DateUtil;
import org.apache.poi4cp.ss.usermodel.Row;
import org.apache.poi4cp.ss.usermodel.Sheet;
import org.apache.poi4cp.ss.usermodel.Workbook;
import org.apache.poi4cp.ss.usermodel.WorkbookFactory;
import org.apache.poi4cp.ss.util.RegionUtil;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.ctrl.kdf.table.ICell;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.ctrl.kdf.table.event.KDTMouseEvent;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionInfo;
import com.kingdee.eas.custom.bills.IncomeSummaryCollection;
import com.kingdee.eas.custom.bills.IncomeSummaryFactory;
import com.kingdee.eas.custom.bills.PaymentManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.custom.businessbills.interestState;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogEntryInfo;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogInfo;
import com.kingdee.eas.custom.gl.stopstartofinterest.utils.StopStartInterestUtil;
import com.kingdee.eas.custom.util.excelUtil;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class IncomeSummaryUpdateUI extends AbstractIncomeSummaryUpdateUI
{
	private static final Logger logger = CoreUIObject.getLogger(IncomeSummaryUpdateUI.class);
	protected com.kingdee.bos.ctrl.swing.KDScrollPane scrollPaneType;
	
	private boolean isDone = true;

	/**
	 * output class constructor
	 */
	public IncomeSummaryUpdateUI() throws Exception
	{
		super();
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
		buttonEve();
		bizStyle();
		/*KDBizPromptBox f7Box = new KDBizPromptBox();
	      f7Box.setQueryInfo("com.kingdee.eas.custom.businessbills.app.TenantContractQuery");
	      f7Box.setDisplayFormat("$number$");
	      //f7Box.set
	      f7Box.setEditFormat("$number$");
	      f7Box.setCommitFormat("$number$");
	      KDTDefaultCellEditor f7Editor = new KDTDefaultCellEditor(f7Box);
	      kDTable1.getColumn("bizNumber").setEditor(f7Editor);
		KDComboBox cs=new KDComboBox();
	    cs.addItems(EnumUtils.getEnumList("com.kingdee.eas.custom.businessbills.incomeType").toArray());    
	    cs.setVisible(true);    
	    cs.setRequired(false);
	    KDTDefaultCellEditor f7EditorEnum = new KDTDefaultCellEditor(cs);
	    kDTable1.getColumn("incomeType").setEditor(f7EditorEnum);*/
//		kDTable1.setScrollStateHorizon(KDTStyleConstants.SCROLL_STATE_SHOW);
	}

	/**
	 * 收入分布修改按钮逻辑
	 */
	@Override
	protected void kDDisUpdate_actionPerformed(ActionEvent e) throws Exception {
		kDTable1.getEditManager().stopEditing();
		int count = kDTable1.getRowCount();
		Map<String, TenantContractInfo> map = new HashMap<String, TenantContractInfo>();
		String isExsit = "";
		String number= "";
		String resultMsg = "";
		//获取当前会计期间
		PeriodInfo nowPeriod = getPeriod();
		int currPeriod  = 0;
		if(nowPeriod!=null){
			currPeriod = nowPeriod.getNumber();
		}else{
			throw new EASBizException(new NumericExceptionSubItem("","您当前在虚体组织,请切换到实体组织下操作!"));
		}
		if(count>0){
			for (int i = 0; i < count; i++) {
				BigDecimal difference = new BigDecimal(0.00);
				//循环获取业务单据字段数据
				Object bizNumber = kDTable1.getRow(i).getCell("bizNumber").getValue();
				number = bizNumber==null?"":bizNumber.toString();
				isExsit = isExsit + number;
				Object periodObj  = kDTable1.getRow(i).getCell("period").getValue();
				String period = "";
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM");
				if(periodObj instanceof Date){
					period = simpleDateFormat.format(periodObj);
				}else if(periodObj!=null&&isNumeric(periodObj.toString())){
					period = periodObj.toString();
				}else if(periodObj!=null&&!isNumeric(periodObj.toString())&&!(periodObj instanceof Date)){
					throw new EASBizException(new NumericExceptionSubItem("","期间数据有误"));
				}
				Object disObj  = kDTable1.getRow(i).getCell("distribute").getValue(); 
				String distribute = disObj == null?"":disObj.toString();
				Object  inTypeObj  = kDTable1.getRow(i).getCell("incomeType").getValue();
				String incomeType = inTypeObj == null?"":inTypeObj.toString();
				if(inTypeObj!=null&&bizNumber!=null&&disObj!=null&&periodObj!=null){
					if(checkPeriod(period.trim())&&Integer.valueOf(period.trim())>=currPeriod){
						//通过业务编号查找对应的数据
						if(!number.trim().equals("")){
							IncomeDistributionCollection info = IncomeDistributionFactory.getRemoteInstance().getIncomeDistributionCollection("select *,bizNumber.*,entrys.*,RevCalEntry.*  where bizNumber.number = '"+number+"'");
							TenantContractInfo contractInfo = null;
							TenantContractRevCalEntryCollection calEntryCollection = null;
							if(info.size()>0){
								if(!map.containsKey(number)){
									TenantContractCollection contractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+number+"' and isLast = 1");
									contractInfo = contractCollection.get(0);
									calEntryCollection = contractInfo.getRevCalEntry();	
								}else{
									contractInfo  = map.get(number);
									calEntryCollection = contractInfo.getRevCalEntry();	
								}
								TenantContractRevCalEntryInfo revCalEntryInfo = null;
								for (int j = 0; j < calEntryCollection.size(); j++) {
									if(period.trim().equals(calEntryCollection.get(j).getPeriod())){
										revCalEntryInfo = calEntryCollection.get(j);
									}
								}
								IncomeDistributionEntryCollection collection = IncomeDistributionEntryFactory.getRemoteInstance().getIncomeDistributionEntryCollection("where parent = '"+info.get(0).getId()+"' and period = '"+period+"'");
								if(collection.size()>0){
									int disCount = 0;
									for (int j = 0; j < collection.size(); j++) {
										IncomeDistributionEntryInfo entryInfo = collection.get(j);
										BigDecimal oldDistribute = entryInfo.getDistributionSum();
										String perNumber = entryInfo.getPeriod();
										if(period.trim().equals(perNumber)&&!"".equals(distribute.trim())&&incomeType.trim().equals(entryInfo.getIncomeType().toString())){
											BigDecimal newDistribute = BigDecimal.ZERO;
											disCount++;
											try {
												newDistribute =  new BigDecimal(distribute.trim());
											} catch (Exception e2) {
												throw new EASBizException(new NumericExceptionSubItem("","第"+(i+1)+"行金额字段数据错误"));
											}
											if(entryInfo.getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.CONSULTINGFEES_VALUE)){
												revCalEntryInfo.setNoTaxConsultFee(newDistribute);
												revCalEntryInfo.setNoTaxConsultFeeBud(newDistribute);
											}else if(entryInfo.getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.INTERESTINCOME_VALUE)){
												revCalEntryInfo.setNoTaxInterest(newDistribute);
												revCalEntryInfo.setNoTaxAccrualBud(newDistribute);
											}else if(entryInfo.getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.POUNDAGE_VALUE)){
												revCalEntryInfo.setNoTaxHandFee(newDistribute);
												revCalEntryInfo.setNoTaxHandFeeBud(newDistribute);
											}
											entryInfo.setDistributionSum(newDistribute);
											difference = difference.add(newDistribute.subtract(oldDistribute));
											IncomeDistributionEntryFactory.getRemoteInstance().update(new ObjectUuidPK(entryInfo.getId()),entryInfo);
										}else if(j == collection.size()-1&&disCount == 0){
											resultMsg = resultMsg +"合同："+number+"未找到收入类型为："+incomeType+",期间为："+period+"的收入数据";
										}
									}
									//IncomeDistributionFactory.getRemoteInstance().update(new ObjectUuidPK(info.get(0).getId()),info.get(0));
									//TenantContractRevCalEntryFactory.getRemoteInstance().update(new ObjectUuidPK(calEntryCollection.get(0).getId()),calEntryCollection.get(0));
									contractInfo.put("needCalIncome", false);
									map.put(contractInfo.getNumber(), contractInfo);
									//ChangeManageFactory.getRemoteInstance().genChangeMange(contractCollection.get(0));
								}else if(!"".equals(period.trim())){
									resultMsg =resultMsg +  "合同："+number+"不存在期间为："+period.trim()+"收入分布数据/";
								}
							}else{
								resultMsg =resultMsg +  "合同："+number+"不存在收入数据/";
							}
							IncomeSummaryCollection sumCollection = IncomeSummaryFactory.getRemoteInstance().getIncomeSummaryCollection(" select *,bizNumber.*,incomeType.* where bizNumber.number = '"+number+"'");
							for (int j = 0; j < sumCollection.size(); j++) {
								if(incomeType.trim().equals(sumCollection.get(j).getIncomeType().toString())){
									BigDecimal oldDistributionSum = sumCollection.get(j).getDistributionSum();
									sumCollection.get(j).setDifference((oldDistributionSum.add(difference)).subtract(sumCollection.get(j).getAdjustAmount().add(sumCollection.get(j).getNoTaxAmount())));
									sumCollection.get(j).setDistributionSum(oldDistributionSum.add(difference));
								}
								IncomeSummaryFactory.getRemoteInstance().update(new ObjectUuidPK(sumCollection.get(j).getId()), sumCollection.get(j));
							}
						}
					}else if(!checkPeriod(period.trim())){
						resultMsg = resultMsg+"第"+(i+1)+"行，期间数据有误/";
					}else if(Integer.valueOf(period.trim())<currPeriod){
						resultMsg = resultMsg+"第"+(i+1)+"行，非未来期间数据/";
					}
				}else if(inTypeObj==null&&bizNumber!=null&&disObj!=null&&periodObj!=null){
					resultMsg = resultMsg+"第"+(i+1)+"行，收入类型为空/";
				}else if(inTypeObj!=null&&bizNumber==null&&disObj!=null&&periodObj!=null){
					resultMsg = resultMsg+"第"+(i+1)+"行，业务编号为空/";
				}else if(inTypeObj!=null&&bizNumber!=null&&disObj==null&&periodObj!=null){
					resultMsg = resultMsg+"第"+(i+1)+"行，收入分布为空/";
				}else if(inTypeObj!=null&&bizNumber!=null&&disObj!=null&&periodObj==null){
					resultMsg = resultMsg+"第"+(i+1)+"行，期间为空/";
				}else if(inTypeObj!=null||bizNumber!=null||disObj!=null||periodObj!=null){
					resultMsg = resultMsg+"第"+(i+1)+"行，数据不完整/";
				}
			}
			for (String key : map.keySet()) {
				TenantContractInfo info = map.get(key);
				//info.setIsCalculateIn(true);
				ChangeManageFactory.getRemoteInstance().genChangeMange(info,ContractChangeTypeEnum.change,null,null,false);
			}
			if(!"".equals(resultMsg)){
				MsgBox.showConfirm2(resultMsg);
			}else if(!"".equals(isExsit.trim())){
				int i = MsgBox.showConfirm2("数据修改成功");
				//判断点击按钮，如果点击确认，则关闭当前窗口
				if(i ==0){
					uiWindow.close();
					IncomeDistributionListUI listUI = (IncomeDistributionListUI) this.getUIContext().get("Owner");
					listUI.refreshList();
				}
			}
		}else{
			MsgBox.showConfirm2("请至少录入一条修改数据");
		}
		super.kDDisUpdate_actionPerformed(e);
	}

	/**
	 * 收入汇总修改按钮逻辑
	 */
	@Override
	protected void kDSumUpdate_actionPerformed(ActionEvent e) throws Exception {
		kDTable1.getEditManager().stopEditing();
		//获取数据总条数
		int count = kDTable1.getRowCount();
		String bizNo = "";
		String resultMsg = "";
		if(count>0){
			for (int i = 0; i < count; i++) {
				//循环获取业务单据字段
				Object bizNumber = kDTable1.getRow(i).getCell("bizNumber").getValue();
				String number = bizNumber==null?"":bizNumber.toString();
				Object amountObj = kDTable1.getRow(i).getCell("amount").getValue();
				String amount = amountObj == null?"0":amountObj.toString();
				Object incTypeObj = kDTable1.getRow(i).getCell("incomeType").getValue();
				String incomeType = incTypeObj == null?"0":incTypeObj.toString();
				Object remark = kDTable1.getRow(i).getCell("remark").getValue();
				String remarkStr = remark == null?"":remark.toString();
				if(bizNumber!=null&&amountObj!=null&&incTypeObj!=null){
					bizNo = bizNo + bizNumber;
					IncomeSummaryCollection collection = IncomeSummaryFactory.getRemoteInstance().getIncomeSummaryCollection(" select *,bizNumber.* where bizNumber.number = '"+number+"'");
					if(collection.size()>0){
						for (int j = 0; j < collection.size(); j++) {
							if(collection.get(j).getIncomeType().toString().equals(incomeType)){
								try {
									collection.get(j).setAdjustAmount(new BigDecimal(amount));
									collection.get(j).setRemark(remarkStr);
								} catch (Exception e2) {
									throw new EASBizException(new NumericExceptionSubItem("","第"+(i+1)+"行金额字段数据错误"));
								}
								if(collection.get(j).getStatus().equals(interestState.start)){
									collection.get(j).setDifference(collection.get(j).getDistributionSum().subtract(new BigDecimal(amount).add(collection.get(j).getNoTaxAmount())));
								}
							}
							IncomeSummaryFactory.getRemoteInstance().update(new ObjectUuidPK(collection.get(j).getId()),collection.get(j));
						}
					}else{
						resultMsg = resultMsg+"合同："+number+"不存在收入数据/";
					}
				}else if(bizNumber!=null&&amountObj!=null&&incTypeObj==null){
					resultMsg = resultMsg+"第"+(i+1)+"行，收入类型为空/";
				}else if(bizNumber ==null&&amountObj!=null&&incTypeObj!=null){
					resultMsg = resultMsg+"第"+(i+1)+"行，业务编号为空/";
				}else if(bizNumber!=null&&amountObj==null&&incTypeObj!=null){
					resultMsg = resultMsg+"第"+(i+1)+"行，调整金额为空/";
				}else if(bizNumber!=null||amountObj!=null||incTypeObj!=null){
					resultMsg = resultMsg+"第"+(i+1)+"行，数据不完整/";
				}
			}
			if(!"".equals(resultMsg)){
				MsgBox.showConfirm2(resultMsg);
			}else if(!"".equals(bizNo.trim())){
				int i = MsgBox.showConfirm2("数据修改成功");
				//判断点击按钮，如果点击确认，则关闭当前窗口
				if(i ==0){
					uiWindow.close();
					IncomeSummaryListUI listUI = (IncomeSummaryListUI) this.getUIContext().get("Owner");
					listUI.refreshList();
				}
			}
		}else{
			MsgBox.showConfirm2("请至少录入一条数据");
		}
		super.kDSumUpdate_actionPerformed(e);
	}

	private void singleStartInterest() throws Exception{
		InterestCalLogInfo logInfo = initInterestCalLogInfo();
		logInfo.setOpera(interestState.start);
		//获取数据总条数
		int count = kDTable1.getRowCount();
		String bizNumber = "";
		String incType = "";
		String resultMsg = "";
		int isExist = 0;
		//获取当前会计期间
		PeriodInfo nowPeriod = getPeriod();
		int currPeriod  = 0;
		if(nowPeriod!=null){
			currPeriod = nowPeriod.getNumber();
		}else{
			logInfo.setDescription("获取当前期间失败");
			StopStartInterestUtil.addLog(null, logInfo);
			throw new EASBizException(new NumericExceptionSubItem("","获取当前期间失败"));
		}
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM");
		String today = simpleDateFormat.format(new Date());
		boolean isSuccess = false;
		if(count>0){
			isDone = false;
			BigDecimal sumInt = new BigDecimal(0.0000);
			BigDecimal sumCon = new BigDecimal(0.0000);
			BigDecimal sumCha = new BigDecimal(0.0000);
			Object number = this.getUIContext().get("number");
			bizNumber = number == null?"":number.toString();
			if(!"".equals(bizNumber.trim())){
				//根据合同编号查找对应的收入汇总
				IncomeSummaryCollection collection = IncomeSummaryFactory.getRemoteInstance().getIncomeSummaryCollection(" select *,bizNumber.*,entrys.* where bizNumber.number = '"+bizNumber+"'");
				TenantContractRevCalEntryCollection calEntryCollection = null;
				//根据合同编号查找对应合同数据
				TenantContractCollection contractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+number+"' and isLast = 1");
				if(!contractCollection.get(0).getInterestState().equals(interestState.start)){
					//将对应的合同计息状态更改为起息
					if(contractCollection.size()>0){
						contractCollection.get(0).setInterestState(interestState.start);
						calEntryCollection = contractCollection.get(0).getRevCalEntry();
					}else{
						resultMsg = resultMsg +"未找到编号为："+number+"的合同/";
					}
					//根据合同编号查找对应的收入分布
					IncomeDistributionCollection disCollection = IncomeDistributionFactory.getRemoteInstance().getIncomeDistributionCollection("select *,bizNumber.*,entrys.* where bizNumber.number = '"+bizNumber+"'");
					IncomeDistributionInfo disInfo = disCollection.get(0);
					for (int i = 0; i < count; i++) {
						//获取起息界面的期间和收入分布数据
						Object objPer = kDTable1.getRow(i).getCell("period").getValue();
						Object objInc = kDTable1.getRow(i).getCell("distribute").getValue();
						Object objIncType = kDTable1.getRow(i).getCell("incomeType").getValue();
						String period = objPer==null?"":objPer.toString();
						String distribute = objInc == null?"":objInc.toString();
						String incomeType = objIncType == null?"":objIncType.toString();
						if(objPer!=null&&objInc!=null&&objIncType!=null){
							BigDecimal income = BigDecimal.ZERO;
							try {
								//将收入分布数据转换为金额类型
								income = new BigDecimal(objInc == null?"0":objInc.toString());
							} catch (Exception e2) {
								throw new EASBizException(new NumericExceptionSubItem("","第"+(i+1)+"行收入分布数据错误"));
							}
							TenantContractRevCalEntryInfo entryInfo = null;
							for (int j = 0; j < calEntryCollection.size(); j++) {
								if(period.trim().equals(calEntryCollection.get(j).getPeriod())){
									entryInfo = calEntryCollection.get(j);
								}
							}
							if(checkPeriod(period)&&Integer.valueOf(period)>=currPeriod){
								IncomeDistributionEntryCollection entryCollection = IncomeDistributionEntryFactory.getRemoteInstance().getIncomeDistributionEntryCollection("where parent = '"+disInfo.getId()+"'");
								if(entryCollection.size()>0){
									for (int j = 0; j < entryCollection.size(); j++) {
										incType = incType+incomeType;
										entryCollection.get(j).setStartMonth(today);
										if(incomeType.trim().equals(entryCollection.get(j).getIncomeType().toString())&&entryCollection.get(j).getPeriod().equals(period.trim())){
											entryCollection.get(j).setDistributionSum(new BigDecimal(distribute));
											if(entryCollection.get(j).getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.CONSULTINGFEES_VALUE)){
												sumCon  = sumCon.add(new BigDecimal(distribute));
												entryInfo.setNoTaxConsultFee(new BigDecimal(distribute));
												entryInfo.setNoTaxConsultFeeBud(new BigDecimal(distribute));
											}else if(entryCollection.get(j).getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.INTERESTINCOME_VALUE)){
												sumInt = sumInt.add(new BigDecimal(distribute));
												entryInfo.setNoTaxInterest(new BigDecimal(distribute));
												entryInfo.setNoTaxAccrualBud(new BigDecimal(distribute));
											}else if(entryCollection.get(j).getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.POUNDAGE_VALUE)){
												sumCha = sumCha.add(new BigDecimal(distribute));
												entryInfo.setNoTaxHandFee(new BigDecimal(distribute));
												entryInfo.setNoTaxHandFeeBud(new BigDecimal(distribute));
											}
											isExist++;
										}
//										else{
//											if(entryCollection.get(j).getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.CONSULTINGFEES_VALUE)){
//												sumCon  = sumCon.add(entryCollection.get(j).getDistributionSum());
//											}else if(entryCollection.get(j).getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.INTERESTINCOME_VALUE)){
//												sumInt = sumInt.add(entryCollection.get(j).getDistributionSum());
//											}else if(entryCollection.get(j).getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.POUNDAGE_VALUE)){
//												sumCha = sumCha.add(entryCollection.get(j).getDistributionSum());
//											}
//										}
										IncomeDistributionEntryFactory.getRemoteInstance().update(new ObjectUuidPK(entryCollection.get(j).getId()),entryCollection.get(j));
									}
								}else{
									resultMsg = resultMsg + "合同："+number+"不存在期间为："+period+"的收入数据/";
								}
							}else if(!checkPeriod(period)){
								resultMsg = resultMsg+"第"+(i+1)+"行期间数据有误/";
							}else if(Integer.valueOf(period)<currPeriod){
								resultMsg = resultMsg+"第"+(i+1)+"行期间数据非未来期间/";
							}
						}else if(objPer==null&&objInc!=null&&objIncType!=null){
							resultMsg = resultMsg+"第"+(i+1)+"行期间数据不存在/";
						}else if(objPer!=null&&objInc==null&&objIncType!=null){
							resultMsg = resultMsg+"第"+(i+1)+"行收入分布数据不存在/";
						}else if(objPer!=null&&objInc!=null&&objIncType==null){
							resultMsg = resultMsg+"第"+(i+1)+"行收入类型数据不存在/";
						}else if(objPer!=null||objInc!=null||objIncType!=null){
							resultMsg = resultMsg+"第"+(i+1)+"行数据不完整/";
						}
					}
					if(isExist>0){
						//TenantContractFactory.getRemoteInstance().update(new ObjectUuidPK(contractCollection.get(0).getId()), contractCollection.get(0));
						for (int i = 0; i < collection.size(); i++) {
							collection.get(i).setStatus(interestState.start);
							collection.get(i).setStartMonth(today);
							if(collection.get(i).getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.CONSULTINGFEES_VALUE)){
								collection.get(i).setDistributionSum(sumCon);
								BigDecimal noTaxAmonut = collection.get(i).getNoTaxAmount();
								BigDecimal adjAmount = collection.get(i).getAdjustAmount();
								if(noTaxAmonut!=null&&adjAmount!=null){
									collection.get(i).setDifference(sumCon.subtract(noTaxAmonut.add(adjAmount)));
								}else if(noTaxAmonut!=null&&adjAmount==null){
									collection.get(i).setDifference(sumCon.subtract(noTaxAmonut.add(BigDecimal.ZERO)));
								}else if(noTaxAmonut==null&&adjAmount!=null){
									collection.get(i).setDifference(sumCon.subtract(BigDecimal.ZERO.add(adjAmount)));
								}
							}else if(collection.get(i).getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.POUNDAGE_VALUE)){
								collection.get(i).setDistributionSum(sumCha);
								BigDecimal noTaxAmonut = collection.get(i).getNoTaxAmount();
								BigDecimal adjAmount = collection.get(i).getAdjustAmount();
								if(noTaxAmonut!=null&&adjAmount!=null){
									collection.get(i).setDifference(sumCha.subtract(noTaxAmonut.add(adjAmount)));
								}else if(noTaxAmonut!=null&&adjAmount==null){
									collection.get(i).setDifference(sumCha.subtract(noTaxAmonut.add(BigDecimal.ZERO)));
								}else if(noTaxAmonut==null&&adjAmount!=null){
									collection.get(i).setDifference(sumCha.subtract(BigDecimal.ZERO.add(adjAmount)));
								}
							}else if(collection.get(i).getIncomeType().getValue().equals(com.kingdee.eas.custom.businessbills.incomeType.INTERESTINCOME_VALUE)){
								collection.get(i).setDistributionSum(sumInt);
								BigDecimal noTaxAmonut = collection.get(i).getNoTaxAmount();
								BigDecimal adjAmount = collection.get(i).getAdjustAmount();
								if(noTaxAmonut!=null&&adjAmount!=null){
									collection.get(i).setDifference(sumInt.subtract(noTaxAmonut.add(adjAmount)));
								}else if(noTaxAmonut!=null&&adjAmount==null){
									collection.get(i).setDifference(sumInt.subtract(noTaxAmonut.add(BigDecimal.ZERO)));
								}else if(noTaxAmonut==null&&adjAmount!=null){
									collection.get(i).setDifference(sumInt.subtract(BigDecimal.ZERO.add(adjAmount)));
								}
							}

							IncomeSummaryFactory.getRemoteInstance().update(new ObjectUuidPK(collection.get(i).getId()),collection.get(i));
						}
						if(contractCollection.size()>0){
							//TenantContractFactory.getRemoteInstance().update(new ObjectUuidPK(contractCollection.get(0).getId()),contractCollection.get(0));
							//TenantContractRevCalEntryFactory.getRemoteInstance().update(new ObjectUuidPK(entryInfo.get(0).getId()),entryInfo.get(0));
							contractCollection.get(0).put("needCalIncome", false);
							contractCollection.get(0).setIsCalculateIn(false);
							ChangeManageFactory.getRemoteInstance().genChangeMange(contractCollection.get(0),ContractChangeTypeEnum.change,null,null,false);
						}
						isSuccess = true;
					}
				}else{
					resultMsg  = resultMsg + "合同："+bizNumber+"已经起息 ";
				}
			}
		}
		InterestCalLogEntryInfo entryInfo = new InterestCalLogEntryInfo();
		JSONArray jsonArr = new JSONArray();
		for (int i = 0; i < count; i++) {
			//循环获取业务单据字段
			Object objPer = kDTable1.getRow(i).getCell("period").getValue();
			Object objInc = kDTable1.getRow(i).getCell("distribute").getValue();
			Object objIncType = kDTable1.getRow(i).getCell("incomeType").getValue();
			String period = objPer==null?"":objPer.toString();
			String distribute = objInc == null?"":objInc.toString();
			String incomeType = objIncType == null?"":objIncType.toString();
			JSONObject json1 = new JSONObject();
			json1.put("period", period);
			json1.put("distribute", distribute);
			json1.put("incomeType", incomeType);
			jsonArr.add(json1);
		}
		
		logInfo.setDescription(resultMsg);
		entryInfo.setCtNum((String)this.getUIContext().get("number"));
		entryInfo.setSuccess(isSuccess);
		entryInfo.setRemark(jsonArr.toJSONString());
		logInfo.getEntry().add(entryInfo);
		StopStartInterestUtil.addLog(null, logInfo);
		isDone = true;
		if(!"".equals(resultMsg)){
			MsgBox.showConfirm2(resultMsg);
		}else if(!"".equals(incType)&&isExist>0){
			int i = MsgBox.showConfirm2("数据修改成功");
			if(i ==0){
				uiWindow.close();
				IncomeSummaryListUI listUI = (IncomeSummaryListUI) this.getUIContext().get("Owner");
				listUI.refreshList();
			}
		}
	}
	
	private void stopInterest() throws Exception{
		kDTable1.getEditManager().stopEditing();
		InterestCalLogInfo logInfo = initInterestCalLogInfo();
		logInfo.setOpera(interestState.stop);
		//获取当前会计期间
		PeriodInfo nowPeriod = getPeriod();
		int currPeriod  = 0;
		if(nowPeriod!=null){
			currPeriod = nowPeriod.getNumber();
		}else{
			logInfo.setDescription("您当前在虚体组织,请切换到实体组织下操作!");
			StopStartInterestUtil.addLog(null, logInfo);
			throw new EASBizException(new NumericExceptionSubItem("","您当前在虚体组织,请切换到实体组织下操作!"));
		}
		//获取当前日期
		//SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM");
		//String today = simpleDateFormat.format(new Date());
		//获取数据总条数
		int count = kDTable1.getRowCount();
		BigDecimal sumCon = new BigDecimal(0.00);
		BigDecimal sumCha = new BigDecimal(0.00);
		BigDecimal sumInt = new BigDecimal(0.00);
		String bizNo = "";
		String resultMsg = "";
		Set<String> bizSet = new HashSet<String>();
		isDone = false;
		for (int i = 0; i < count; i++) {
			//循环获取业务单据字段
			Object number = kDTable1.getRow(i).getCell("bizNumber").getValue();
			ICell remark = kDTable1.getRow(i).getCell("remark");
			String bizNumber = number==null?"":number.toString();
			if (bizSet.contains(bizNumber)) {
				remark.setValue("本次已处理该合同，跳过");
				continue;
			}
			if(number!=null){
				if(!"".equals(bizNumber.trim())){
					remark.setValue("(1/2)处理中");
					bizNo = bizNo+bizNumber;
					//通过业务编号查找对应的收入汇总
					IncomeSummaryCollection collection = IncomeSummaryFactory.getRemoteInstance().getIncomeSummaryCollection(" select *,bizNumber.*,entrys.* where bizNumber.number = '"+number+"'");
					//根据合同编号查找对应合同数据
					TenantContractCollection contractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+number+"' and isLast = 1");
					if (contractCollection == null || contractCollection.isEmpty()){
						remark.setValue("未找到对应的合同");
						continue;
					}
					TenantContractInfo contractInfo = contractCollection.get(0);
					if(contractInfo.getInterestState().equals(interestState.stop)){
						remark.setValue("该合同已停息");
						continue;
					}
//					if (contractInfo.getEndDate().compareTo(new Date()) < 0) {
//						remark.setValue("该合同已到期");
//						continue;
//					}
					
					TenantContractRevCalEntryCollection revCalEntryCollection = null;
						//将对应的合同计息状态更改为停息
					contractInfo.setInterestState(interestState.stop);
					revCalEntryCollection = contractInfo.getRevCalEntry();
					for (int j = 0; j < revCalEntryCollection.size(); j++) {
						try {	
							if(Integer.valueOf(revCalEntryCollection.get(j).getPeriod().trim())>=currPeriod){
								revCalEntryCollection.get(j).setNoTaxInterest(BigDecimal.ZERO);
								revCalEntryCollection.get(j).setNoTaxHandFee(BigDecimal.ZERO);
								revCalEntryCollection.get(j).setNoTaxConsultFee(BigDecimal.ZERO);
								revCalEntryCollection.get(j).setNoTaxAccrualBud(BigDecimal.ZERO);
							}
						} catch (Exception e2) {
							remark.setValue("期间转换失败");
							throw new EASBizException(new NumericExceptionSubItem("","期间转换失败"));
						}
					}
					//通过合同编号查找对应收入分布数据
					IncomeDistributionCollection disCollection = IncomeDistributionFactory.getRemoteInstance().getIncomeDistributionCollection("select *,bizNumber.*,entrys.* where bizNumber.number = '"+number+"'");
					if(disCollection.size()>0){
						//获取收入分布分录数据
						IncomeDistributionEntryCollection entryCollection = disCollection.get(0).getEntrys();
						for (int j = 0; j < entryCollection.size(); j++) {
							IncomeDistributionEntryInfo entryInfo = entryCollection.get(j);
							//循环设置收入分布分录数据的停息日
							entryInfo.setEndMonth(String.valueOf(currPeriod));
							//获取对应会计期间的编码
							int perNumber = Integer.valueOf(entryInfo.getPeriod());
							//将收入分布分录数据中的当前期间以及未来期间的收入分布金额数据清零
							if(perNumber>=currPeriod){
								entryCollection.get(j).setDistributionSum(BigDecimal.ZERO);
								if(entryCollection.get(j).getIncomeType().getValue().equals(incomeType.CONSULTINGFEES_VALUE)){	
									sumCon = sumCon.add(BigDecimal.ZERO);
								}else if(entryCollection.get(j).getIncomeType().getValue().equals(incomeType.INTERESTINCOME_VALUE)){
									sumInt = sumInt.add(BigDecimal.ZERO);
								}else if(entryCollection.get(j).getIncomeType().getValue().equals(incomeType.POUNDAGE_VALUE)){
									sumCha = sumCha.add(BigDecimal.ZERO);
								}
							}else{
								if(entryCollection.get(j).getIncomeType().getValue().equals(incomeType.CONSULTINGFEES_VALUE)){	
									sumCon = sumCon.add(entryCollection.get(j).getDistributionSum());
								}else if(entryCollection.get(j).getIncomeType().getValue().equals(incomeType.INTERESTINCOME_VALUE)){
									sumInt = sumInt.add(entryCollection.get(j).getDistributionSum());
								}else if(entryCollection.get(j).getIncomeType().getValue().equals(incomeType.POUNDAGE_VALUE)){
									sumCha = sumCha.add(entryCollection.get(j).getDistributionSum());
								}
							}
						}
						IncomeDistributionFactory.getRemoteInstance().update(new ObjectUuidPK(disCollection.get(0).getId()),disCollection.get(0));
					}else{
						resultMsg = resultMsg + "合同："+bizNumber+"收入分布数据不存在/";
					}
					if(collection.size()>0){
						for (int j = 0; j < collection.size(); j++) {
							//将对应的收入汇总状态设置为停息
							collection.get(j).setStatus(interestState.stop);
							collection.get(j).setEndMonth(String.valueOf(currPeriod));
							//将对应的收入汇总差异置为零
							collection.get(j).setDifference(BigDecimal.ZERO);
//							if(collection.get(j).getIncomeType().getValue().equals(incomeType.CONSULTINGFEES_VALUE)){
//								collection.get(j).setDistributionSum(sumCon);
//							}else if(collection.get(j).getIncomeType().getValue().equals(incomeType.INTERESTINCOME_VALUE)){
//								collection.get(j).setDistributionSum(sumInt);
//							}else if(collection.get(j).getIncomeType().getValue().equals(incomeType.POUNDAGE_VALUE)){
//								collection.get(j).setDistributionSum(sumCha);
//							}
							IncomeSummaryFactory.getRemoteInstance().update(new ObjectUuidPK(collection.get(j).getId()),collection.get(j));
						}
					}else{
						resultMsg = resultMsg + "合同："+bizNumber+"不存在收入汇总数据/";
					}
					contractInfo.setIsCalculateIn(true);
					remark.setValue("(2/2)构造变更单");
					ChangeManageFactory.getRemoteInstance().genChangeMange(contractInfo,ContractChangeTypeEnum.change,null,null,false);
					remark.setValue("√");
					bizSet.add(bizNumber);
				}
			}
		}
		for (int i = 0; i < count; i++) {
			//循环获取业务单据字段
			Object number = kDTable1.getRow(i).getCell("bizNumber").getValue();
			Object remark = kDTable1.getRow(i).getCell("remark").getValue();;
			String bizNumber = number==null ? "":number.toString().trim();
			String remarkStr = remark == null ? "" : remark.toString().trim();
			boolean isSuccess = remarkStr.equals("√");
			if(number!=null){
				if(!"".equals(bizNumber.trim())){
					InterestCalLogEntryInfo entryInfo = new InterestCalLogEntryInfo();
					entryInfo.setCtNum(bizNumber);
					entryInfo.setRemark(remarkStr);
					entryInfo.setSuccess(isSuccess);
					entryInfo.setSeq(i + 1);
					logInfo.getEntry().add(entryInfo);
				}
			}
		}
		logInfo.setDescription(resultMsg);
		StopStartInterestUtil.addLog(null, logInfo);
		isDone = true;
		if(!"".equals(resultMsg)){
			MsgBox.showConfirm2(resultMsg);
		}else if(!"".equals(bizNo)){
			int i = MsgBox.showConfirm2("数据修改成功");
			//判断点击按钮，如果点击确认，则关闭当前窗口
			if(i ==0){
				uiWindow.close();
				IncomeSummaryListUI listUI = (IncomeSummaryListUI) this.getUIContext().get("Owner");
				listUI.refreshList();
			}
		}
	}
	
	@Override
	protected boolean checkBeforeWindowClosing() {
		if (!isDone) {
			//还在执行收入分布汇总
			MsgBox.showInfo("等所有的合同执行完再关闭窗口。");
		}
		return isDone;
	}
	
	private void mulStartInterest() throws Exception {
		InterestCalLogInfo logInfo = initInterestCalLogInfo();
		logInfo.setOpera(interestState.start);
		// TODO Auto-generated method stub
		//获取当前会计期间
		PeriodInfo nowPeriod = getPeriod();
		int currPeriod  = 0;
		if(nowPeriod!=null){
			currPeriod = nowPeriod.getNumber();
		}else{
			logInfo.setDescription("操作失败，您当前在虚体组织,请切换到实体组织下操作");
			StopStartInterestUtil.addLog(null, logInfo);
			throw new EASBizException(new NumericExceptionSubItem("","您当前在虚体组织,请切换到实体组织下操作!"));
		}
		//获取当前日期
		//SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM");
		//String today = simpleDateFormat.format(new Date());
		//获取数据总条数
		int count = kDTable1.getRowCount();
		String bizNo = "";
		String resultMsg = "";
		Set<String> bizSet = new HashSet<String>();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
		isDone = false;
		for (int i = 0; i < count; i++) {
			//循环获取业务单据字段
			Object number = kDTable1.getRow(i).getCell("bizNumber").getValue();
			ICell remark = kDTable1.getRow(i).getCell("remark");
			String bizNumber = number==null?"":number.toString().trim();
			if(number!=null){
				if(!"".equals(bizNumber.trim())){
					if (bizSet.contains(bizNumber)) {
						remark.setValue("本次已处理该合同，跳过");
						continue;
					}
					remark.setValue("(1/3)处理中");
					String endMonth = "";
					bizNo = bizNo+bizNumber;
					//通过业务编号查找对应的收入汇总
					IncomeSummaryCollection collection = IncomeSummaryFactory.getRemoteInstance().getIncomeSummaryCollection(" select *,bizNumber.*,entrys.* where bizNumber.number = '"+number+"'");
					//根据合同编号查找对应合同数据
					//select的字段必须有，否则后续更新合同会出问题，匹配不到分录的基础资料字段 他么的吃了一次亏，手贱删了select的字段查询
					TenantContractCollection contractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.*  where number = '"+number+"' and isLast = 1");
						//将对应的合同计息状态更改为停息
					if (contractCollection == null || contractCollection.isEmpty()){
						remark.setValue("未找到对应的合同");
						continue;
					}
					TenantContractInfo contractInfo = contractCollection.get(0);
					if(contractInfo.getInterestState().equals(interestState.start)){
						remark.setValue("该合同已计息");
						continue;
					}
					contractInfo.setInterestState(interestState.start);
					//通过合同编号查找对应收入分布数据
					IncomeDistributionCollection disCollection = IncomeDistributionFactory.getRemoteInstance().getIncomeDistributionCollection("select *,bizNumber.*,entrys.* where bizNumber.number = '"+number+"'");
					if(disCollection.size()>0){
						//获取收入分布分录数据
						IncomeDistributionEntryCollection entryCollection = disCollection.get(0).getEntrys();
						for (int j = 0; j < entryCollection.size(); j++) {
							IncomeDistributionEntryInfo entryInfo = entryCollection.get(j);
							//循环设置收入分布分录数据的起息日
							entryInfo.setStartMonth(String.valueOf(currPeriod));
						}
						IncomeDistributionFactory.getRemoteInstance().update(new ObjectUuidPK(disCollection.get(0).getId()),disCollection.get(0));
					}else{
						resultMsg = resultMsg + "合同："+bizNumber+"收入分布数据不存在/";
					}
					if(collection.size()>0){
						for (int j = 0; j < collection.size(); j++) {
							//将对应的收入汇总状态设置为停息
							collection.get(j).setStatus(interestState.start);
							collection.get(j).setStartMonth(String.valueOf(currPeriod));
							endMonth = collection.get(j).getEndMonth();
							IncomeSummaryFactory.getRemoteInstance().update(new ObjectUuidPK(collection.get(j).getId()),collection.get(j));
						}
					}else{
						resultMsg = resultMsg + "合同："+bizNumber+"不存在收入汇总数据/";
					}
					remark.setValue("(2/3)构造变更单");
//					contractInfo.setIsCalculateIn(true);
//					contractInfo.put("culateIncome", true);
//					contractInfo.
					ChangeManageFactory.getRemoteInstance().genChangeMange(contractInfo,ContractChangeTypeEnum.change,null,null, false);
					bizSet.add(bizNumber);
					//记录合同起息记录表
					StopStartInterestUtil.addizStartInterest(null, String.valueOf(currPeriod), endMonth, bizNumber);
					try {
						remark.setValue("(3/3)测算收入分布");
						contractInfo.put("culateIncome", true);
						TenantContractFactory.getRemoteInstance().submit(contractInfo);
					} catch (Exception e2) {
						resultMsg = resultMsg + "合同："+bizNumber+"测算收入分布失败/";
					}
					remark.setValue("√");
				}
			}
		}
		for (int i = 0; i < count; i++) {
			//循环获取业务单据字段
			Object number = kDTable1.getRow(i).getCell("bizNumber").getValue();
			Object remark = kDTable1.getRow(i).getCell("remark").getValue();;
			String bizNumber = number==null?"":number.toString().trim();
			String remarkStr = remark == null ? "" : remark.toString().trim();
			boolean isSuccess = remarkStr.equals("√");
			if(number!=null){
				if(!"".equals(bizNumber.trim())){
					InterestCalLogEntryInfo entryInfo = new InterestCalLogEntryInfo();
					entryInfo.setCtNum(bizNumber);
					entryInfo.setRemark(remarkStr);
					entryInfo.setSuccess(isSuccess);
					entryInfo.setSeq(i + 1);
					logInfo.getEntry().add(entryInfo);
				}
			}
		}
		logInfo.setDescription(resultMsg);
		StopStartInterestUtil.addLog(null, logInfo);
		isDone = true;
		if(!"".equals(resultMsg)){
			MsgBox.showConfirm2(resultMsg);
		}else if(!"".equals(bizNo)){
			int i = MsgBox.showConfirm2("数据修改成功");
			//判断点击按钮，如果点击确认，则关闭当前窗口
			if(i ==0){
				uiWindow.close();
				IncomeSummaryListUI listUI = (IncomeSummaryListUI) this.getUIContext().get("Owner");
				listUI.refreshList();
			}
		}
	}
	

	private InterestCalLogInfo initInterestCalLogInfo() {
		InterestCalLogInfo info = new InterestCalLogInfo();
		info.setUser(SysContext.getSysContext().getCurrentUserInfo());
		info.setIp(SysContext.getSysContext().getClientIP());
		info.setDate(new Date());
		return info;
	}

	/**
	 * 收入汇总起息按钮
	 */
	@Override
	protected void kDStartInterest_actionPerformed(ActionEvent e)
	throws Exception {
		kDTable1.getEditManager().stopEditing();
		Object param = this.getUIContext().get("bizParam");
		if(param!=null&&"mulStart".equals(param.toString())){
			//批量起息
			new Thread(){
				@Override
				public void run() {
					try {
						mulStartInterest();
					} catch (Exception e) {
						MsgBox.showError(e.getMessage());
					}
				}
				
			}.start();
		} else {
			singleStartInterest();
		}
		super.kDStartInterest_actionPerformed(e);
	}

	/**
	 * 收入汇总停息按钮逻辑
	 */
	@Override
	protected void kDEndInterest_actionPerformed(ActionEvent e)
	throws Exception {
		new Thread(){
			@Override
			public void run() {
				try {
					stopInterest();
				} catch (Exception e) {
					MsgBox.showError(e.getMessage());
				}
			}
			
		}.start();
		
		super.kDEndInterest_actionPerformed(e);
	}

	/**
	 *黄学恒：收入分布修改导入按钮
	 */
	@Override
	protected void kDImport_actionPerformed(ActionEvent e) throws Exception {
		try {
			//获取解析excel后得到的数据
			List<Map<String, Object>> list = setExcelImport();
			if(list!=null){
				if(list.size()>0){
					for (int i = 0; i < list.size(); i++) {
						int rowCount =  kDTable1.getRowCount();
						Map<String, Object> map =  list.get(i);
						if(i<rowCount){
							IRow row = kDTable1.getRow(i);
							if(map.get("bizNumber")!=null){
								row.getCell("bizNumber").setValue(map.get("bizNumber"));
							}
							if(map.get("period")!=null){
								if(map.get("period") instanceof Date){
									row.getCell("period").setValue(map.get("period"));
								}else{
									if(isNumeric(map.get("period").toString())){
										Long number =Math.round(new Double(map.get("period").toString()));
										row.getCell("period").setValue(number.toString());
									}
								}
							}
							if(map.get("distribute")!=null){
								BigDecimal distribute = stringToBigdec(map, "distribute");
								row.getCell("distribute").setValue(distribute);
							}
							if(map.get("incomeType")!=null){
								boolean exist  = false;
								List<incomeType> listEnum = incomeType.getEnumList();
								for (int j = 0; j < listEnum.size(); j++) {
									if(listEnum.get(j).toString().equals(map.get("incomeType").toString().trim())){
										exist = true;
										break;
									}
								}
								//exist = maps.values().toString().contains(map.get("incomeType").toString());
								if(!exist){
									kDTable1.removeRows();
									kDTable1.addRows(30);
									throw new EASBizException(new NumericExceptionSubItem("","收入类型有误"));
								}
								row.getCell("incomeType").setValue(map.get("incomeType"));
							}
						}else{
							IRow row = kDTable1.addRow();
							if(map.get("bizNumber")!=null){
								row.getCell("bizNumber").setValue(map.get("bizNumber"));
							}
							if(map.get("period")!=null){
								if(map.get("period") instanceof Date){
									row.getCell("period").setValue(map.get("period"));
								}else{
									if(isNumeric(map.get("period").toString())){
										Long number =Math.round(new Double(map.get("period").toString()));
										row.getCell("period").setValue(number.toString());
									}
								}
							}
							if(map.get("distribute")!=null){
								row.getCell("distribute").setValue(map.get("distribute"));
							}
							if(map.get("incomeType")!=null){
								boolean exist  = false;
								List<incomeType> listEnum = incomeType.getEnumList();
								for (int j = 0; j < listEnum.size(); j++) {
									if(listEnum.get(j).toString().equals(map.get("incomeType").toString().trim())){
										exist = true;
										break;
									}
								}
								//exist = maps.values().toString().contains(map.get("incomeType").toString());
								if(!exist){
									kDTable1.removeRows();
									kDTable1.addRows(30);
									throw new EASBizException(new NumericExceptionSubItem("","收入类型有误"));
								}
								row.getCell("incomeType").setValue(map.get("incomeType"));
							}
						}
					}
				}
				MsgBox.showConfirm2("数据导入成功！");
			}
		} catch (Exception e2) {
			kDTable1.removeRows();
			kDTable1.addRows(30);
			MsgBox.showConfirm2("数据导入失败，失败原因："+e2.getMessage());
			e2.printStackTrace();
		}

		super.kDImport_actionPerformed(e);
	}

	/**
	 * 黄学恒：收入分布修改模板导出
	 */
	@Override
	protected void exprotModel_actionPerformed(ActionEvent e) throws Exception {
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
				File file = new File(url+"\\收入分布修改模板.xls");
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
				HSSFSheet sheet = workBook.createSheet("收入分布修改");       //创建工作表（Excel页签）
				sheet.setDefaultRowHeightInPoints(10);                //设置行高
				HSSFRow row = sheet.createRow(0); //创建Excel的第一行
				row.createCell(0).setCellValue("收入分布");        //给第一行的单元格赋值    
				row.getCell(0).setCellStyle(cellStyle);
				row.getCell(0).getCellStyle().setFont(font);         //设置字体格式   (注意：字体样式写在单元格样式后)
				//row1.setRowStyle(cellStyle);                       //将样式应用到行，但有些样式只对单元格起作用
				//合并单元格          构造参数依次为起始行，截至行，起始列， 截至列
				CellRangeAddress cellRangeAddress = new CellRangeAddress(0,0,0,3);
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
				//设置期间为日期格式
				 //cell.setCellValue(new Date(2008,5,5));
		         HSSFCellStyle style = workBook.createCellStyle();
		         HSSFDataFormat dataFormat= workBook.createDataFormat();
		         style.setDataFormat(dataFormat.getFormat("yyyy/m/d"));
		         //cell.setCellStyle(cellStyle);
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中 
				style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中
				sheet.setDefaultColumnStyle(0, style1);//设置整列单元格数据格式为文本
				sheet.setDefaultColumnStyle(1, style1);//设置整列单元格数据格式为文本
				sheet.setDefaultColumnStyle(2, style1);//设置整列单元格数据格式为文本
				sheet.setDefaultColumnStyle(3, style1);//设置整列单元格数据格式为文本
				sheet.setColumnWidth(0, 30*256);
				sheet.setColumnWidth(1, 30*256);
				sheet.setColumnWidth(2, 30*256);
				sheet.setColumnWidth(3, 30*256);
				row0.createCell(0).setCellValue("业务编号");
				row0.createCell(1).setCellValue("收入类型");
				row0.createCell(2).setCellValue("期间");
				row0.createCell(3).setCellValue("收入分布");
				row0.getCell(0).setCellStyle(style1);
				row0.getCell(1).setCellStyle(style1);
				row0.getCell(2).setCellStyle(style1);
				row0.getCell(3).setCellStyle(style1);
				HSSFRow row1 = sheet.createRow(2);
				CellStyle style2 = workBook.createCellStyle();
				style2.setAlignment(HSSFCellStyle.ALIGN_CENTER); // 水平居中 
				style2.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // 上下居中
				row1.createCell(0).setCellValue("bizNumber");
				row1.createCell(1).setCellValue("incomeType");
				row1.createCell(2).setCellValue("period");
				row1.createCell(3).setCellValue("distribute");
				row1.getCell(0).setCellStyle(style2);
				row1.getCell(1).setCellStyle(style2);
				row1.getCell(2).setCellStyle(style2);
				row1.getCell(3).setCellStyle(style2);
				sheet.setDefaultColumnStyle(2, style);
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
				MsgBox.showConfirm2("收入分布修改模板导出成功！");
			}
		} catch (Exception e2) {
			// TODO: handle exception
			e2.printStackTrace();
			throw new  EASBizException(new NumericExceptionSubItem("","模板导出失败，失败原因："+e2.getMessage()));
		}
		super.exprotModel_actionPerformed(e);
	}

	//按钮添加监听
	private void buttonEve() {
		this.kDAddRow.addActionListener(new ActionListener(){
			public void actionPerformed(java.awt.event.ActionEvent e)
			{
				addLine();
			}
		});
		this.kDDelRow.addActionListener(new ActionListener(){
			public void actionPerformed(java.awt.event.ActionEvent e)
			{
				delLine();
			}
		});
	}

	//新增行
	private void addLine(){
		this.kDTable1.addRow();
	}
	//删除行
	private void delLine(){
		//获取界面选择行
		int select = kDTable1.getSelectManager().getActiveRowIndex();
		//如果未进行选择，则弹出对应提示，并打断当前动作
		if(select ==-1){
			MsgBox.showInfo("请至少选择一行");
			SysUtil.abort();
		}else{
			this.kDTable1.removeRow(select);
		}	
	}

	//根据父界面传递过来的参数对单据展示样式进行调整
	@SuppressWarnings("unchecked")
	private void bizStyle(){
		kDTable1.checkParsed();
		Object param = this.getUIContext().get("bizParam");
		//收入汇总修改按钮进入
		if(param!=null&&"SUMEdit".equals(param.toString())){
			//隐藏期间、收入分布、差异金额字段
			kDTable1.getColumn("period").getStyleAttributes().setHided(true);
			kDTable1.getColumn("distribute").getStyleAttributes().setHided(true);
			kDTable1.getColumn("difference").getStyleAttributes().setHided(true);
			//开放备注字段
			kDTable1.getColumn("remark").getStyleAttributes().setHided(false);
			//开放收入类型字段
			kDTable1.getColumn("incomeType").getStyleAttributes().setHided(false);
			//隐藏起息按钮
			this.kDStartInterest.setVisible(false);
			//隐藏收入分布修改按钮
			this.kDDisUpdate.setVisible(false);
			//开放收入汇总修改按钮
			this.kDSumUpdate.setVisible(true);
			//开放收入汇总导入按钮
			this.kDSummaryImport.setVisible(true);
			//开放收入汇总模板导出按钮
			this.kDSummaryExportModel.setVisible(true);
			kDTable1.addRows(30);
			//收入汇总起息按钮进入
		}else if(param!=null&&"start".equals(param.toString())){
			//隐藏调整金额、业务编号字段
			kDTable1.getColumn("bizNumber").getStyleAttributes().setHided(true);
			kDTable1.getColumn("amount").getStyleAttributes().setHided(true);
			//开放收入类型字段
			kDTable1.getColumn("incomeType").getStyleAttributes().setHided(false);
			//隐藏确认修改按钮
			this.kDDisUpdate.setVisible(false);
			Object objnoTaxAmount = this.getUIContext().get("noTaxAmount"); 
			Object objadjustAmount = this.getUIContext().get("adjustAmount");
			Object objdistributionSum = this.getUIContext().get("distributionSum");
			String amount = "";
			amount = objnoTaxAmount == null?"0":objnoTaxAmount.toString();;
			BigDecimal noTaxAmount = new BigDecimal(amount);
			amount = objadjustAmount == null?"0":objadjustAmount.toString();;
			BigDecimal adjustAmount = new BigDecimal(amount);
			amount = objdistributionSum == null?"0":objdistributionSum.toString();;
			BigDecimal distributionSum = new BigDecimal(amount);
			kDTable1.addRows(30);
			kDTable1.getRow(0).getCell("difference").setValue(distributionSum.subtract(adjustAmount.add(noTaxAmount)));
			//收入分布批量起息按钮进入
		} else if(param!=null&&"mulStart".equals(param.toString())){
			//隐藏调整金额字段
			kDTable1.getColumn("amount").getStyleAttributes().setHided(true);
			kDTable1.getColumn("remark").getStyleAttributes().setHided(false);
			kDTable1.getColumn("remark").setWidth(200);
			
			//隐藏期间、收入分布、差异金额字段
			kDTable1.getColumn("period").getStyleAttributes().setHided(true);
			kDTable1.getColumn("distribute").getStyleAttributes().setHided(true);
			kDTable1.getColumn("difference").getStyleAttributes().setHided(true);
			//隐藏确认修改按钮
			this.kDDisUpdate.setVisible(false);
			//开放确认停息按钮
			this.kDEndInterest.setVisible(false);
			//隐藏确认起息按钮
			this.kDStartInterest.setVisible(true);
			kDTable1.addRows(30);
			//收入分布修改按钮进入
		} else if(param!=null&&"DISEdit".equals(param.toString())){
			//隐藏调整金额、差异金额字段
			kDTable1.getColumn("amount").getStyleAttributes().setHided(true);
			kDTable1.getColumn("difference").getStyleAttributes().setHided(true);
			//开放收入类型字段
			kDTable1.getColumn("incomeType").getStyleAttributes().setHided(false);
			//隐藏起息按钮
			this.kDStartInterest.setVisible(false);
			//导出模板按钮开放
			this.exprotModel.setVisible(true);
			//导入修改数据按钮开放
			this.kDImport.setVisible(true);
			kDTable1.addRows(30);
			//收入汇总停息按钮进入
		}else if(param!=null&&"stop".equals(param.toString())){
			//隐藏调整金额字段
			kDTable1.getColumn("amount").getStyleAttributes().setHided(true);
			//隐藏期间、收入分布、差异金额字段
			kDTable1.getColumn("period").getStyleAttributes().setHided(true);
			kDTable1.getColumn("distribute").getStyleAttributes().setHided(true);
			kDTable1.getColumn("difference").getStyleAttributes().setHided(true);
			//隐藏确认修改按钮
			this.kDDisUpdate.setVisible(false);
			//开放确认停息按钮
			this.kDEndInterest.setVisible(true);
			//隐藏确认起息按钮
			this.kDStartInterest.setVisible(false);
			kDTable1.addRows(30);
			kDTable1.getColumn("remark").getStyleAttributes().setHided(false);
			kDTable1.getColumn("remark").setWidth(200);
		}else if(param!=null&&"ABOUTEBANK".equals(param.toString())){
			setHideComm();
			//显示网银关联字段
			kDTable1.getColumn("revAmount").getStyleAttributes().setHided(false);
			kDTable1.getColumn("margin").getStyleAttributes().setHided(false);
			kDTable1.getColumn("eBankNumber").getStyleAttributes().setHided(false);
			kDTable1.getColumn("bankDate").getStyleAttributes().setHided(false);
			kDTable1.getColumn("totalamount").getStyleAttributes().setHided(false);
			kDTable1.getColumn("bankNumber").getStyleAttributes().setHided(false);

			aboutEBank();

		}else if(param!=null&&"APPAMOUNT".equals(param.toString())){
			setHideComm();
			kDTable1.getColumn("costType").getStyleAttributes().setHided(false);
			kDTable1.getColumn("issue").getStyleAttributes().setHided(false);
			kDTable1.getColumn("planDate").getStyleAttributes().setHided(false);
			kDTable1.getColumn("appAmount").getStyleAttributes().setHided(false);
			kDTable1.getColumn("nocancelAmount").getStyleAttributes().setHided(false);

			if(!this.getUIContext().containsKey("contractId"))
			{

				TenantContractInfo teninfo = (TenantContractInfo) this.getUIContext().get("info");
				int rentIndex = teninfo.getEntrys().size();
				int assIndex = teninfo.getAssEntrys().size();
					for (int i = 0; i < rentIndex; i++) {
						TenantContractEntryInfo rentinfo = teninfo.getEntrys().get(i);
						TenantContractEntryInfo ti = null;
						try {
							ti = TenantContractEntryFactory.getRemoteInstance().getTenantContractEntryInfo(new ObjectUuidPK(rentinfo.getId().toString()));
						
						if(ti.getNotRent().compareTo(BigDecimal.ZERO)==0){
							continue;
						}
						IRow row = kDTable1.addRow();
						row.getCell("costType").setValue("租金");//款项类型
						row.getCell("issue").setValue(ti.getIssue());//期次
						row.getCell("planDate").setValue(ti.getAppDate());//计划日期
						BigDecimal rent = ti.getAppRent().setScale(2,BigDecimal.ROUND_HALF_EVEN);
						row.getCell("appAmount").setValue(rent);//金额
						row.getCell("nocancelAmount").setValue(ti.getNotRent());
						row.setUserObject(ti);
						} catch (EASBizException e) {
							e.printStackTrace();
						} catch (BOSException e) {
							e.printStackTrace();
						}
					}
					for (int i = 0; i < assIndex; i++) {
						TenantContractAssEntryInfo	assinfo = teninfo.getAssEntrys().get(i) ;
						TenantContractAssEntryInfo ta = null;
						try {
							ta = TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryInfo(new ObjectUuidPK(assinfo.getId().toString()));
						
						if(ta.getNotCancelAmount().compareTo(BigDecimal.ZERO)==0){
							continue;
						}
						if(RevDirectionEnum.PROCEEDS.equals(ta.getPayWay())){

							String id = ta.getCostType().getId().toString();
							String name = null ; 
							CostTypeInfo costType = null;
							try {
								costType = CostTypeFactory.getRemoteInstance().getCostTypeInfo(new ObjectUuidPK(id));
								name = costType.getName();
							} catch (EASBizException e) {
								e.printStackTrace();
							} catch (BOSException e) {
								e.printStackTrace();
							}
								IRow row = kDTable1.addRow();
								row.getCell("costType").setValue(name);//款项类型
								row.getCell("planDate").setValue(ta.getPlanDate());//计划日期
								BigDecimal taxAmount = ta.getTaxAmount().setScale(2,BigDecimal.ROUND_HALF_EVEN);
								row.getCell("appAmount").setValue(taxAmount);//金额	
								row.getCell("nocancelAmount").setValue(ta.getNotCancelAmount());
								row.setUserObject(ta);
						}
					} catch (EASBizException e1) {
						e1.printStackTrace();
					} catch (BOSException e1) {
						e1.printStackTrace();
					}
				}
			}


			//方文滔： 付款单传入逻辑
			else
			{
				kDTable1.getColumn("issue").getStyleAttributes().setHided(true);
				String id=this.getUIContext().get("contractId").toString();
				try{

					TenantContractAssEntryCollection tc=TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryCollection("select *,costType.* where payWay='2' and parent.id='"+id+"'");

					for(int i=0;i<tc.size();i++){
						if(tc.get(i).getNotCancelAmount().compareTo(BigDecimal.ZERO)==0){
							continue;
						}
						IRow row = kDTable1.addRow();

						row.getCell("costType").setValue(tc.get(i).getCostType().getName());//款项类型
						row.getCell("planDate").setValue(tc.get(i).getPlanDate());//计划日期
						BigDecimal a = tc.get(i).getTaxAmount().setScale(2,BigDecimal.ROUND_HALF_EVEN);
						row.getCell("appAmount").setValue(a);//金额
						row.setUserObject(tc.get(i));
					}

				}catch(Exception e){}

			}
		}else if(param!=null&&"CHANGETAX".equals(param.toString())){
			setHideComm();
			kDTable1.getColumn("costType").getStyleAttributes().setHided(false);
			//kDTable1.getColumn("issue").getStyleAttributes().setHided(false);
			kDTable1.getColumn("planDate").getStyleAttributes().setHided(false);
			kDTable1.getColumn("appAmount").getStyleAttributes().setHided(false);
			kDTable1.getColumn("tax").getStyleAttributes().setHided(false);
			if(this.getUIContext().containsKey("contractId"))
			{
				TenantContractInfo teninfo = (TenantContractInfo) this.getUIContext().get("info");
				TenantContractAssEntryCollection collection = null;
				try {
					collection = TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryCollection("select *,costType.*  where parent ='"+teninfo.getId()+"'");
				} catch (BOSException e2) {
					e2.printStackTrace();
				}
				//int assIndex = teninfo.getAssEntrys().size();
					for (int i = 0; i < collection.size(); i++) {
						TenantContractAssEntryInfo	assinfo = collection.get(i);
						TenantContractAssEntryInfo ta = null;
						try {
							ta = TenantContractAssEntryFactory.getRemoteInstance().getTenantContractAssEntryInfo(new ObjectUuidPK(assinfo.getId().toString()));
							String id = ta.getCostType().getId().toString();
							String name = null ; 
							CostTypeInfo costType = null;
							try {
								costType = CostTypeFactory.getRemoteInstance().getCostTypeInfo(new ObjectUuidPK(id));
								name = costType.getName();
							} catch (EASBizException e) {
								e.printStackTrace();
							} catch (BOSException e) {
								e.printStackTrace();
							}
							IRow row = kDTable1.addRow();
							row.getCell("costType").setValue(name);//款项类型
							row.getCell("planDate").setValue(ta.getPlanDate());//计划日期
							BigDecimal taxAmount = ta.getTaxAmount().setScale(2,BigDecimal.ROUND_HALF_EVEN);
							row.getCell("appAmount").setValue(taxAmount);//金额	
							//row.getCell("nocancelAmount").setValue(ta.getNotCancelAmount());
							row.getCell("tax").setValue(ta.getTaxRateStr());
							//row.getCell("superId").setValue(ta.getId());
							row.setUserObject(ta);
					} catch (EASBizException e1) {
						e1.printStackTrace();
					} catch (BOSException e1) {
						e1.printStackTrace();
					}
					}
			}
		}
	}

	@Override
	protected void kDTable1_tableClicked(KDTMouseEvent e) throws Exception {
		Object param = this.getUIContext().get("bizParam");
		//收入汇总修改按钮进入

		if(e.getClickCount()==2){//行双击事件
			kDTable1.checkParsed();
			//方文滔： 付款单传入逻辑
			if(this.getUIContext().containsKey("contractId"))
			{
				if(kDTable1.getRow(e.getRowIndex()).getUserObject()!=null)
				{
					TenantContractAssEntryInfo selectInfo=(TenantContractAssEntryInfo)kDTable1.getRow(e.getRowIndex()).getUserObject();
					System.out.println(selectInfo.getCostType().getName());
					this.getUIContext().put("rsAppId", selectInfo.getId().toString());
					this.uiWindow.close();
				}

			}
			else{
				if(param!=null&&"APPAMOUNT".equals(param.toString())){
					if(kDTable1.getRow(e.getRowIndex()).getUserObject()!=null){
						Object obj=kDTable1.getRow(e.getRowIndex()).getUserObject();
						if(obj instanceof TenantContractEntryInfo){
							TenantContractEntryInfo selectInfo=(TenantContractEntryInfo)kDTable1.getRow(e.getRowIndex()).getUserObject();
							this.getUIContext().put("easid", selectInfo.getId().toString());
							this.getUIContext().put("type", "1");
							this.uiWindow.close();
						}else{
							TenantContractAssEntryInfo selectInfo=(TenantContractAssEntryInfo)kDTable1.getRow(e.getRowIndex()).getUserObject();
							this.getUIContext().put("easid", selectInfo.getId().toString());
							this.getUIContext().put("type", "2");
							this.uiWindow.close();
						}
					}
				}
			}

		}



		super.kDTable1_tableClicked(e);
	}

	/**
	 * 隐藏老黄单据原本字段和按钮
	 */
	private void setHideComm() {
		kDTable1.getColumn("bizNumber").getStyleAttributes().setHided(true);
		kDTable1.getColumn("amount").getStyleAttributes().setHided(true);
		kDTable1.getColumn("period").getStyleAttributes().setHided(true);
		kDTable1.getColumn("distribute").getStyleAttributes().setHided(true);
		kDTable1.getColumn("difference").getStyleAttributes().setHided(true);
		this.kDStartInterest.setVisible(false);
		this.kDAddRow.setVisible(false);
		this.kDDisUpdate.setVisible(false);
	}

	/**
	 * 关联网银相关逻辑
	 */
	private void aboutEBank() {
		String type = (String) this.getUIContext().get("type");
		if("pay".equals(type)){
			List<Object> list = (List<Object>) this.getUIContext().get("list");
			for (int i = 0; i < list.size(); i++) {
				PaymentManagementEntryCollection payCollect =(PaymentManagementEntryCollection) list.get(i);
				for (int j = 0; j < payCollect.size(); j++) {
					IRow row = kDTable1.addRow();
					row.getCell("eBankNumber").setValue(payCollect.get(j).getEBankNumber());
					row.getCell("bankDate").setValue(payCollect.get(j).getBankDate());
					row.getCell("totalamount").setValue(payCollect.get(j).getPayAmount());
					row.getCell("bankNumber").setValue(payCollect.get(j).getBankAccountName());
					String id = payCollect.get(j).getCostType().getId().toString();
					String name = null ; 
					CostTypeInfo costType = null;
					try {
						costType = CostTypeFactory.getRemoteInstance().getCostTypeInfo(new ObjectUuidPK(id));
						name = costType.getName();
					} catch (EASBizException e) {
						e.printStackTrace();
					} catch (BOSException e) {
						e.printStackTrace();
					}
					if(name.contains("保证金抵扣")){
						row.getCell("margin").setValue(payCollect.get(j).getPayAmount());
						row.getCell("revAmount").setValue(BigDecimal.ZERO);
					}else{
						row.getCell("revAmount").setValue(payCollect.get(j).getPayAmount());
						row.getCell("margin").setValue(BigDecimal.ZERO);
					}
				}
			}
		}else if("rec".equals(type)){
			List<Object> list = (List<Object>) this.getUIContext().get("list");
			for (int i = 0; i < list.size(); i++) {
				ReceiptManagementEntryCollection recCollect =(ReceiptManagementEntryCollection) list.get(i);
				for (int j = 0; j < recCollect.size(); j++) {
					IRow row = kDTable1.addRow();
					row.getCell("revAmount").setValue(recCollect.get(j).getClaimAmount());
					row.getCell("margin").setValue("0");
					row.getCell("eBankNumber").setValue(recCollect.get(j).getEBankNumber());
					row.getCell("bankDate").setValue(recCollect.get(j).getBankDate());
					row.getCell("totalamount").setValue(recCollect.get(j).getReceiptAmount());
					row.getCell("bankNumber").setValue(recCollect.get(j).getBankAccount());
				}
			}
		}
	}

	/**
	 * 导入逻辑代码
	 * @param tblMain
	 * @return
	 * @throws Exception
	 */
	protected static List<Map<String, Object>> setExcelImport() throws Exception {
		Date date = new Date();
		//注意日期格式是HH-mm-SS，不是HH:mm:SS   Excel文件名不允许有":"
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm-SS");  
		String now = sdf.format(date);
		//获取用户选择的导入的文件
		String url = null ;
		String dec = null ;
		JFileChooser chooser = new JFileChooser();
		chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);//设置只能选择文件
		int returnVal = chooser.showOpenDialog(null);
		if(returnVal == JFileChooser.APPROVE_OPTION) {
			url =chooser.getSelectedFile().getPath() ;
		File fileParent = new File(url);
		InputStream inputStream = new FileInputStream(fileParent);
		String fileName  = fileParent.getName();
		String fileType  = fileName.substring(fileName.lastIndexOf("."));
		if (!fileType.toUpperCase().equals(".XLS")&&!fileType.toUpperCase().equals(".XLSX")) {
			throw new EASBizException(new NumericExceptionSubItem("","文件类型错误"));
		}
		return readeExcelData(inputStream,0,2,3);
		}else{
			return null;
		}
	}

	/**
	 * 导入逻辑代码
	 * @param excelInputSteam 输入流
	 * @param sheetNumber  sheet页号
	 * @param headerNumber 头部行号
	 * @param rowStart  数据开始行
	 * @return
	 * @throws IOException
	 * @throws InvalidFormatException
	 * @throws EASBizException
	 */
	public static List<Map<String, Object>> readeExcelData(InputStream excelInputSteam,
			int sheetNumber,
			int headerNumber,
			int rowStart) throws IOException, InvalidFormatException, EASBizException {
		try {
			//需要的变量以及要返回的数据
			List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
			List<String> headers = new ArrayList<String>();
			//生成工作表
			Workbook workbook = WorkbookFactory.create(excelInputSteam);
			Sheet sheet = workbook.getSheetAt(sheetNumber);
			Row header = sheet.getRow(headerNumber);
			//最后一行数据
			int rowEnd = sheet.getLastRowNum();
			DataFormatter dataFormatter = new DataFormatter();
			//获取标题信息
			for (int i = 0; i < header.getLastCellNum(); ++i) {
				Cell cell = header.getCell(i);
				headers.add(dataFormatter.formatCellValue(cell));
			}
			//获取内容信息
			for (int i = rowStart; i <= rowEnd; ++i) {
				Row currentRow = sheet.getRow(i);
				if (currentRow == null) {
					continue;
				}
				Map<String, Object> dataMap = new HashMap<String, Object>();
				for (int j = 0; j < currentRow.getLastCellNum(); ++j) {
					//将null转化为Blank
					Cell data = currentRow.getCell(j, Row.CREATE_NULL_AS_BLANK);
					if (data == null) {     //感觉这个if有点多余
						dataMap.put(headers.get(j), null);
					} else {
						switch (data.getCellType()) {   //不同的类型分别进行存储
						case Cell.CELL_TYPE_STRING:
							dataMap.put(headers.get(j), data.getRichStringCellValue().getString());
							break;
						case Cell.CELL_TYPE_NUMERIC:
							/*if(!headers.get(j).equals("period")){*/
								if (DateUtil.isCellDateFormatted(data)) {
									dataMap.put(headers.get(j), data.getDateCellValue());
								} else {
									dataMap.put(headers.get(j), data.getNumericCellValue());
								}
							/*}else{
								data.setCellType(Cell.CELL_TYPE_STRING);
								dataMap.put(headers.get(j), data.getStringCellValue());
							}*/
							break;
						case Cell.CELL_TYPE_FORMULA:
							dataMap.put(headers.get(j), data.getCellFormula());
							break;
						case Cell.CELL_TYPE_BOOLEAN:
							dataMap.put(headers.get(j), data.getBooleanCellValue());
							break;
						default:
							dataMap.put(headers.get(j), null);
						}
					}
				}
				result.add(dataMap);
			}
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			throw new EASBizException(new NumericExceptionSubItem("","数据导入异常，失败原因为："+e.getMessage()));
		}finally{
			try {
				excelInputSteam.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}



	public static boolean checkPeriod(String period)
	{
		Pattern pattern = Pattern.compile("[0-9]{6}");
		Matcher matcher = pattern.matcher(period);
		if (matcher.matches())
		{
			return true;
		}
		return false;
	}
	
	/**
	 * 收入汇总导入
	 */
	@Override
	protected void kDSummaryImport_actionPerformed(ActionEvent e)
			throws Exception {
		try {
			List<Map<String, Object>> list = excelUtil.setExcelImport(3);
			if(list!=null){
				if(list.size()>0){
					for (int i = 0; i < list.size(); i++) {
						int rowCount =  kDTable1.getRowCount();
						Map<String, Object> map =  list.get(i);
						if(i<rowCount){
							IRow row = kDTable1.getRow(i);
							if(map.get("bizNumber")!=null){
								row.getCell("bizNumber").setValue(map.get("bizNumber"));
							}
							if(map.get("remark")!=null){
								row.getCell("remark").setValue(map.get("remark"));
							}
							if(map.get("adjAmount")!=null){
								BigDecimal	amount = stringToBigdec(map, "adjAmount");
								row.getCell("amount").setValue(amount); 
							}
							if(map.get("incomeType")!=null){
								boolean exist  = false;
								List<incomeType> listEnum = incomeType.getEnumList();
								for (int j = 0; j < listEnum.size(); j++) {
									if(listEnum.get(j).toString().equals(map.get("incomeType").toString().trim())){
										exist = true;
										break;
									}
								}
								//exist = maps.values().toString().contains(map.get("incomeType").toString());
								if(!exist){
									kDTable1.removeRows();
									kDTable1.addRows(30);
									throw new EASBizException(new NumericExceptionSubItem("","收入类型有误"));
								}
								//if(map.get("incomeType").toString()){}
								row.getCell("incomeType").setValue(map.get("incomeType"));
							}
						}else{
							IRow row = kDTable1.addRow();
							if(map.get("bizNumber")!=null){
								row.getCell("bizNumber").setValue(map.get("bizNumber"));
							}
							if(map.get("remark")!=null){
								row.getCell("remark").setValue(map.get("remark"));
							}
							if(map.get("adjAmount")!=null){
								BigDecimal	amount = stringToBigdec(map, "adjAmount");
								row.getCell("amount").setValue(amount); 
							}
							if(map.get("incomeType")!=null){
								boolean exist  = false;
								List<incomeType> listEnum = incomeType.getEnumList();
								for (int j = 0; j < listEnum.size(); j++) {
									if(listEnum.get(j).toString().equals(map.get("incomeType").toString().trim())){
										exist = true;
										break;
									}
								}
								//exist = maps.values().toString().contains(map.get("incomeType").toString());
								if(!exist){
									kDTable1.removeRows();
									kDTable1.addRows(30);
									throw new EASBizException(new NumericExceptionSubItem("","收入类型有误"));
								}
								row.getCell("incomeType").setValue(map.get("incomeType"));
							}
						}
					}
				}
				MsgBox.showConfirm2("数据导入成功！");
			}
		} catch (Exception e2) {
			kDTable1.removeRows();
			kDTable1.addRows(30);
			MsgBox.showConfirm2("数据导入失败，失败原因："+e2.getMessage());
			e2.printStackTrace();
		}
		
		super.kDSummaryImport_actionPerformed(e);
	}
	
	/**
	 * 收入汇总模板导出
	 */
	@Override
	protected void kDSummaryExportModel_actionPerformed(ActionEvent e)
			throws Exception {
		String[] value = {"业务合同编号","收入类型","调整金额","备注"};
		String[] key = {"bizNumber","incomeType","adjAmount","remark"};
		excelUtil.Template(key, value, "收入汇总");
		super.kDSummaryExportModel_actionPerformed(e);
	}
	
	/**
	 * 校验金额字段是否正确
	 * @param map
	 * @param text
	 * @return
	 * @throws EASBizException
	 */
	private BigDecimal stringToBigdec(Map<String, Object> map,String text) throws EASBizException {
		try {
			String abc = "";
			if(map.get(text) instanceof String){	
				abc = (String) map.get(text);
			}else{
				abc =  map.get(text).toString();
			}
			if(isNumeric(new BigDecimal(map.get(text).toString()).toPlainString())){
				double a = Double.parseDouble(abc);
				System.out.println(a);
				BigDecimal bigDecimal = BigDecimal.ZERO;
				bigDecimal = new BigDecimal(a);
				bigDecimal = bigDecimal.setScale(2,BigDecimal.ROUND_HALF_EVEN);
				return bigDecimal;
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","请确认金额字段的数据格式"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new EASBizException(new NumericExceptionSubItem("","金额类型转换失败，失败原因："+e.getLocalizedMessage()));
		}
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
	 * 获取当前会计期间
	 * @return 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	public static PeriodInfo getPeriod() throws BOSException, EASBizException{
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
}