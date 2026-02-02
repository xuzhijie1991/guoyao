package com.kingdee.eas.custom.util.genBillUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeInfo;
import com.kingdee.eas.custom.bizinterface.util.BillNumberUtil;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterEntryInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterFactory;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterFundEntryInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.lpr.AdjustStatusEnum;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryInfo;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus;
import com.kingdee.eas.custom.businessbills.lpr.util.LPRUtils;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.JSONResultUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.MyMsg;
import com.kingdee.eas.custom.util.UtilClass;

public class GenAdjustInterestUtil extends GenBillBaseUtil {
	public static  void  genBill(Context ctx,EleasingFacadeParm p) throws Exception {
			//调息执行情况对象承载
			ImplementationLPRInfo ili = new ImplementationLPRInfo();
			//调息明细对象承载
			DetialLPRInfo dli = new DetialLPRInfo();
			//报文接收时间，调息处理开始时间后置于后台事务
			ili.setMessageReceiptStartDate(new Date());
			//ili.setAdjustStartDate(adjustStartDate);//此处调息处理开始时间，不在此处处理，在确认调息之后，后台事务调息过程中进行状态更新 Add By weishengli @2021-01-02
			//开始时：状态为未执行
			ili.setAdjustStatus(adjustRunStatus.UN_RUN);
			/*
			 * 调息主体
			 */
			//调息的json是array，但是在明细调用里array里只有一个对象
			JSONArray adjustJson = JSONArray.fromObject(p.getJson());
			Object[] adjustObjects = adjustJson.toArray();
			
 			String contractId = "未获取ID";
			boolean  isSuccess = false;
			String reason="";
			Map<String, String> rsMap = new HashMap<String, String>();
			String adjustObjStr = adjustObjects[0].toString();
			Map<String, String> billMap = JSONObject.fromObject(adjustObjStr);
			AdjustInterestMatterInfo ai = null;
			int finishRowCount = -1;
			try {
				
 				ai = new AdjustInterestMatterInfo();
				Boolean isRollBack = false;
				// 封装表头
				contractId = format(ctx, billMap, "contractId");
				String adjustMethod = format(ctx, billMap, "adjustMethod", 0,false, null);
				String isRollbackStr = format(ctx, billMap, "isRollback");
				BigDecimal rentDiff = BigDecimal.ZERO;
				BigDecimal interestDiff = BigDecimal.ZERO;
				BigDecimal taxDiff = BigDecimal.ZERO;
				if (isRollbackStr.equals("1")) {
					isRollBack = true;
				} else {
					isRollBack = false;
				}
//				String sourceSys = format(ctx, billMap, "sourceSys");
				String sourceSys = p.getBizSysNo();
				Object[] adjustEntryObjects = null;
				Object[] adjustEntryFundObjects = null;// yzh:存放资金明细
				
				try {
					JSONArray adjustEntryJson = JSONArray.fromObject(billMap.get("entries"));
					adjustEntryObjects = adjustEntryJson.toArray();
					// yzh
					JSONArray adjustEntryFundJson = JSONArray.fromObject(billMap.get("revPlan"));
					adjustEntryFundObjects = adjustEntryFundJson.toArray();
				} catch (Exception e) {
					throw new Exception("调息明细解析出错");
				}
				String companyNumber = null;
				Date startDate = p.getRevDate();
				TenantContractInfo ti = null;
				String oql = "select *,company.* where isLast=1 and  eleasingId='"+ contractId + "' and sourceSys = '" + sourceSys + "'";
				TenantContractCollection tc = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection(oql);
				if (tc.size() > 0) {
				p.addContractNoToMap(tc.get(0).getNumber());
					companyNumber = tc.get(0).getNumber();
					startDate = tc.get(0).getStartDate();
					ti = tc.get(0);
				} else {
					throw new Exception("找不到eleasingId为" + contractId + "的租赁合同");
				}
				ai.setContractNo(ti);
				//加锁
				/*final String contractIdStr = ti.getId().toString();
				if(!UtilClass.getBillDataLockStatus(contractIdStr,ctx)){
					UtilClass.addBillDataLock(ti.getId().toString(),ctx);
				}else{
					*//**
					 * 判断当前数据已加锁，挂起当前线程，执行完毕后重新执行
					 * 		注意：此处极易死循环，判断当前线程是否休眠
					 * NOTICE 此处为非真正意义的处理，不进行数据锁的操作
					 *//*
					while (UtilClass.getBillDataLockStatus(contractIdStr,ctx)) {
						LPRUtils.checkLock(contractIdStr);
					}
				}*/
				String logId=p.getLogEntityId();
				ai.setLogId(logId);
				ai.setReceDate(p.getRevDate());
				ai.setSourceSys(sourceSys);
				ai.setCompanyName(ti.getCompany());
				CtrlUnitInfo cu = checkCU(ctx, ti.getCompany().getNumber());
				ai.setCU(cu);
				ai.setStartDate(ti.getStartDate());
				ai.setCustomer(ti.getTenant());
				ai.setBizType(ti.getBizTypeDisplay());
				ai.setAdjBreathWay(adjustMethod);
				ai.setIsRollBack(isRollBack);
				finishRowCount = 0;
				//slc 2019.12.12
				ai.setContractPackage(ti.getPackageName());//资产包
				ai.setInterestRate(ti.getInterestRate());//年利率
				ai.setAdjustInterestTime(ti.getAdjustInterestTime());//调息时点
				/*
				 * 调息事项自动确认，不再进行手动确认
				 * @date 2021-02-26
				 */
				ai.setContractNum("已确认");
				/*
				 * 调息明细表头赋值&调息执行情况表头赋值
				 * @author chengjian
				 * @date 2020-12-30
				 */
				//调息流程流水号
				String flowUnid =billMap.get("flowUnid");
				ili.setFlowUnid(flowUnid);
				dli.setFlowUnid(flowUnid);
				//本批次号
				int currentBatch =Integer.parseInt(billMap.get("currentBatch"));
				ili.setCurrentBatch(currentBatch);
				dli.setCurrentBatch(currentBatch);
				//业务合同编号
				dli.setContractNumber(ti);
				ili.setContractNumber(ti);
 				//项目名称
 				dli.setContractProjectName(ti.getProjectName());
				//客户名称
				dli.setContractCustomeName(ti.getTenantStr());
				//总批次
				dli.setTotalBatch(billMap.get("allBatch"));
 				// 封装分录
				BigDecimal adjustRent = new BigDecimal("0");
				for (int j = 0; j < adjustEntryObjects.length; j++) {
					//调息明细分录
					DetialLPREntryInfo dlei = new DetialLPREntryInfo();
					String adjustEntryObjStr = adjustEntryObjects[j].toString();
					Map<String, String> entryMap = JSONObject.fromObject(adjustEntryObjStr);
					AdjustInterestMatterEntryInfo aei = new AdjustInterestMatterEntryInfo();
					String issue = format(ctx, entryMap, "issue");
					BigDecimal appRent = new BigDecimal(format(ctx, entryMap,"appRent", 1, true, "0"));
					BigDecimal appPrincipal = new BigDecimal(format(ctx,entryMap, "appPrincipal", 1, true, "0"));
					BigDecimal appInterest = new BigDecimal(format(ctx,entryMap, "appInterest", 1, true, "0"));
					BigDecimal interestRate = new BigDecimal(format(ctx,entryMap, "interestRate", 1, false, "0"));
					Date appDate = p.getRevDate();
					String appDateStr = format(ctx, entryMap, "appDate");
					try {
						appDate = new SimpleDateFormat("yyyy-MM-dd").parse(appDateStr);
					} catch (Exception e) {
						dlei.setAdjustStatus(AdjustStatusEnum.FAIL);
						dlei.setDescription("应收日期格式有误"+ appDateStr);
						//解锁-此处为非真正意义的处理，不进行数据锁的操作
						/*UtilClass.removeBillDataLock(ti.getId().toString(),ctx);
						throw new Exception("应收日期格式有误：" + appDateStr);*/
					}
					TenantContractEntryInfo tei = null;
					TenantContractEntryCollection tec = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection(	"where issue='" + issue + "' and parent.id='" + ti.getId() + "'");
					if (tec.size() <= 0) {
						dlei.setAdjustStatus(AdjustStatusEnum.FAIL);
						dlei.setDescription("找不到租金序列，期次"+ issue);
						//解锁-此处为非真正意义的处理，不进行数据锁的操作
						/*UtilClass.removeBillDataLock(ti.getId().toString(),ctx);
						throw new Exception("找不到租金序列，期次：" + issue);*/
					} else {
						tei = tec.get(0);
					}
					BigDecimal taxRate = tei.getTaxRateStr();
					String issueStr = "";
					if (issue.length() == 1) {
						issueStr = "  " + issue;
					} else if (issue.length() == 2) {
						issueStr = " " + issue;
					} else {
						issueStr = issue;
					}
					aei.setBefIssue(issueStr);
					//slc 2019.12.12
					//hxh 2019.12.12 本金前后颠倒，调整
					aei.setBefCapital(tei.getAppPrincipal() == null ? BigDecimal.ZERO : tei.getAppPrincipal());//调息前本金
					aei.setAfterCapital(appPrincipal == null ? BigDecimal.ZERO : appPrincipal);//调息后本金
					aei.setAmountAdj(tei.getAmountAdj() == null ? BigDecimal.ZERO : tei.getAmountAdj());//按金额调整
					aei.setRatioAdj(tei.getRatioAdj() == null ? BigDecimal.ZERO : tei.getRatioAdj());//按比例调整
					aei.setAfterRentAmt(appRent == null ? BigDecimal.ZERO: appRent);
					aei.setAfterIntAmt(appInterest == null ? BigDecimal.ZERO: appInterest);
					aei.setBeforeIntAmt(tei.getAppInterest() == null ? BigDecimal.ZERO: tei.getAppInterest());
					aei.setForeRentAmt(tei.getAppRent() == null ? BigDecimal.ZERO: tei.getAppRent());
					aei.setRentDifferences(aei.getAfterRentAmt().subtract(aei.getForeRentAmt()));
					aei.setIntDifferences(aei.getAfterIntAmt().subtract(aei.getBeforeIntAmt()));
					aei.setBeforeTaxAmt((tei.getAppInterest() == null ? BigDecimal.ZERO: tei.getAppInterest()).subtract(tei.getNoTaxInterest() == null ? BigDecimal.ZERO: tei.getNoTaxInterest()));
					aei.setAfterTaxAmt(aei.getAfterIntAmt().multiply(taxRate == null ? BigDecimal.ZERO: taxRate).divide(new BigDecimal(100).add(taxRate == null ? BigDecimal.ZERO: taxRate), 2,RoundingMode.HALF_EVEN));
					aei.setTaxDifferences(aei.getAfterTaxAmt().subtract(aei.getBeforeTaxAmt()));
					rentDiff = rentDiff.add(aei.getRentDifferences());
					interestDiff = interestDiff.add(aei.getIntDifferences());
					taxDiff = taxDiff.add(aei.getTaxDifferences());
					ai.getEntrys().add(aei);
					/*
					 * 调息明细分录赋值
					 */
					dlei.setAfterRent(appRent == null ? BigDecimal.ZERO: appRent);
					dlei.setBeforeRent(tei.getAppRent() == null ? BigDecimal.ZERO: tei.getAppRent());
					dlei.setAfterInterest(appInterest == null ? BigDecimal.ZERO: appInterest);
					dlei.setBeforeInterest(tei.getAppInterest() == null ? BigDecimal.ZERO: tei.getAppInterest());
					dlei.setPeriod(Integer.parseInt(issue));
					//dlei.setAdjustStatus(AdjustStatusEnum.SUCCESS);//此处调息处理状态未知，不在此处处理，在确认调息之后，后台事务调息过程中进行状态更新 Add By weishengli @2021-01-02
					//dlei.setDescription("");//此处调息处理备注，不在此处处理，在确认调息之后，后台事务调息过程中进行状态更新 Add By weishengli @2021-01-02
					dli.getEntry().add(dlei);
					finishRowCount++;
					adjustRent = adjustRent.add(appRent);
				}
				// 保存资金明细分录
				for (int k = 0; k < adjustEntryFundObjects.length; k++) {
					String adjustEntryFundObjStr = adjustEntryFundObjects[k].toString();
					Map<String, String> entryFundMap = JSONObject.fromObject(adjustEntryFundObjStr);
					AdjustInterestMatterFundEntryInfo aeiFund = new AdjustInterestMatterFundEntryInfo();
					String planId = format(ctx, entryFundMap, "planId");
					String feeType = format(ctx, entryFundMap, "feeType");
					String revObjectId = format(ctx, entryFundMap,"revObjectId", 0, false, "");
					String revObjectName = format(ctx, entryFundMap,"revObjectName", 0, false, "");
					BigDecimal amount = new BigDecimal(format(ctx,entryFundMap, "amount", 1, true, "0"));
					Date planDate = p.getRevDate();
					String appDateStr = format(ctx, entryFundMap, "planDate");
					try {
						planDate = new SimpleDateFormat("yyyy-MM-dd").parse(appDateStr);
					} catch (Exception e) {
						//解锁-此处为非真正意义的处理，不进行数据锁的操作
						/*UtilClass.removeBillDataLock(ti.getId().toString(),ctx);
						throw new Exception("应收日期格式有误：" + appDateStr);*/
					}
					TenantContractAssEntryInfo tai = null;
					TenantContractAssEntryCollection taec = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("where eleasingId = '" + planId+ "' and parent.id = '"+ ti.getId() + "'");
					if (taec.size() <= 0) {
						tai = new TenantContractAssEntryInfo();
					} else {
						tai = taec.get(0);
					}
					BigDecimal taxAmount = tai.getTaxAmount();
					Date beforeDate = tai.getPlanDate();
					aeiFund.setPlanId(planId);
					String payTypeStr = "";
					String payType = format(ctx, entryFundMap, "payType");
					if (payType.equals("pay_type_in")) {
						payTypeStr = "收款";
						// taei.setPayWay(RevDirectionEnum.PROCEEDS);
					} else if (payType.equals("pay_type_out")) {
						payTypeStr = "付款";
						// taei.setPayWay(RevDirectionEnum.PAYMENT);
					} else {
						//解锁
						UtilClass.removeBillDataLock(ti.getId().toString(),ctx);
						throw new Exception(MyMsg.payWay_find_error(payType));
					}
					MoneyTypeInfo mi =  EleasingFacadeUtil.getCostType(ctx, feeType, payTypeStr, true);
					aeiFund.setFeeType(mi.getCostType());
					aeiFund.setPayType(mi.getPayWay());
					SupplierInfo supplierInfo = null;
					if (!"".equals(revObjectId)) {
						SupplierCollection sc = SupplierFactory	.getLocalInstance(ctx).getSupplierCollection("where number = '" + revObjectId + "'");
						if (sc.size() > 0) {
							supplierInfo = sc.get(0);
						}
						aeiFund.setRevObjectId(revObjectId);
						aeiFund.setRevObjectName(supplierInfo);
					}
					aeiFund.setForeFundAmt(taxAmount);
					aeiFund.setAfterAmt(amount);
					aeiFund.setBeforeDate(beforeDate);
					aeiFund.setAfterDate(planDate);
					ai.getFundEntrys().add(aeiFund);
				}
				ai.setRentTotalDifferences(rentDiff);
				ai.setIntTotalDifferences(interestDiff);
				ai.setTaxTotalDifferences(taxDiff);
				ai.setIschange(false);
				MyLogUtil.write("单据封装完成，准备保存",p.getLogEntityId());
				// 开始保存
				try {
					ai.getEntrys().sort("befissue");
					for (int j = 0; j < ai.getEntrys().size(); j++) {
						ai.getEntrys().get(j).setBefIssue(ai.getEntrys().get(j).getBefIssue().trim());
					}
					//添加编码 Add by weishengli @2021-01-05
					ai.setNumber(BillNumberUtil.getNewNumber(ctx, ai));
					AdjustInterestMatterFactory.getLocalInstance(ctx).save(ai);
				} catch (Exception e) {
					//解锁-此处为非真正意义的处理，不进行数据锁的操作
					/*UtilClass.removeBillDataLock(ti.getId().toString(),ctx);
					throw new Exception("调息事项单据保存失败：" + e.getMessage());*/
				}
				isSuccess =true;
				reason="调息单保存成功";
				//rsMap =JSONResultUtil. getResultMap(isSuccess, contractId, "调息单保存成功",logId, true);
				/*
				 * LPR调息明细
				 */
				//调息单
				dli.setAdjustBill(ai);
				//保存
				LPRUtils.saveDetialLPRInfo(ctx, dli);
				/*
				 * LPR执行情况
				 */
			    //调息单
			    ili.setAdjustBill(ai);
			    //报文接收结束时间
			    ili.setMessageReceiptEndDate(new Date());
			    //调息租金数
			    ili.setAdjustRent(adjustRent);
			    /*
			     * @param：调息状态、调息异常信息、调息处理开始时间、调息处理结束时间
			     * @note：不在此处处理，在确认调息之后，后台事务调息过程中进行状态更新 Add By weishengli @2021-01-02
			     */
			    //ili.setAdjustStatus(adjustRunStatus.SUCCESS_RUN);//此处调息处理状态未知，不在此处处理，在确认调息之后，后台事务调息过程中进行状态更新 Add By weishengli @2021-01-02
			    //ili.setAdjustWrongMsg("");//此处调息异常信息，不在此处处理，在确认调息之后，后台事务调息过程中进行状态更新 Add By weishengli @2021-01-02
			    //ili.setAdjustEndDate(new Date());//此处调息处理结束时间，不在此处处理，在确认调息之后，后台事务调息过程中进行状态更新 Add By weishengli @2021-01-02
	    		//保存
				LPRUtils.saveImplementationLPRInfo(ctx,ili);
				//解锁-此处为非真正意义的处理，不进行数据锁的操作
				/*UtilClass.removeBillDataLock(ti.getId().toString(),ctx);*/
			} catch (Exception e) {
				 reason = "调息记录，"+ (finishRowCount >= 0 ? "第" + (finishRowCount + 1)+ "条明细，" : "") + e.getMessage();
				isSuccess =false;
				//rsMap = JSONResultUtil.getResultMap(isSuccess, contractId, reason, p.getLogEntityId(),true);
				/*
				 * LPR执行情况
				 */
				 //调息单
			    ili.setAdjustBill(ai);
				//调息租金数
			    ili.setAdjustRent(new BigDecimal("0"));
			    //调息状态
			    ili.setAdjustStatus(adjustRunStatus.FAIL_RUN);
 			    //调息异常信息
			    ili.setAdjustWrongMsg(reason);
			    //调息结束时间
			    ili.setAdjustEndDate(new Date());
	    		//封装执行情况
				LPRUtils.saveImplementationLPRInfo(ctx,ili);
			}
			
			if(p.getMainLogId()==null)//主日志执行结果
			{
				 p.setIsSuccess(isSuccess);
				   p.setIsPartSuccess(isSuccess);
			}
			else{
				p.setIsPartSuccess(isSuccess);		
			}
			p.setBizBillId(contractId);
			p.setErrorType (isSuccess ? "正常": "接口异常");
			p.setReason(reason);
	}
}
