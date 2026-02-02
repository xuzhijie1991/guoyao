package com.kingdee.eas.custom.util.genBillUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.PaymentManagementCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryFactory;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.PaymentManagementFactory;
import com.kingdee.eas.custom.bills.PaymentManagementInfo;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;

public class GenFundPayUtil extends GenBillBaseUtil {
	public static void genBill(Context ctx,EleasingFacadeParm p,String key,List<Map<String, String>> list,HashMap<String,String> errorLineMap)throws BaseDataNoFoundException,Exception{
		int finishCount=0;
		BusinessScenariosEnum type=BusinessScenariosEnum.fundPay;
		boolean isSuccess=false;
		String reason="";
		String errorType="正常";
		
		p.setBillType( "资金付款单");
		// 必定是生成款项类型为退款的付款单
		PaymentManagementInfo pi = new PaymentManagementInfo();
		for (int i = 0; i < list.size(); i++) {
			Map<String, String> entryMap = list.get(i);
			PaymentManagementEntryInfo pei = new PaymentManagementEntryInfo();
			String revId = "未获取ID";
			try {
				// 获取数据
				revId = format(ctx, entryMap, "revId");
				String invalid = format(ctx, entryMap, "invalid");
				if (invalid.equals("1")) {
					finishCount++;
					continue;
				}
				// 文本
				String planId = format(ctx, entryMap, "planId");
				// String issue=format(entryMap,"issue");
				String isRed = format(ctx, entryMap, "isRed");
				String relativeRevId = format(ctx, entryMap,"relativeRevId", 0, isRed.equals("1"), null);
				PaymentManagementEntryInfo redSourceEntry = null;
				// 做重复校验以及红冲是否存在原单校验
				int s = PaymentManagementEntryFactory.getLocalInstance(ctx).getPaymentManagementEntryCollection("where revId='" + revId + "'").size();
				if (s > 0) {
					throw new Exception("资金付款ID:" + revId+ "已存在，请勿重复传入");
				}
				if (isRed.equals("1")) {
					if (relativeRevId != null
							&& !relativeRevId.equals("")) {
						PaymentManagementEntryCollection pec = PaymentManagementEntryFactory
							.getLocalInstance(ctx)
							.getPaymentManagementEntryCollection(
								"select *,payFund.*,bankAccountName.*,bankAccountName.company.* where revId='"
								+ relativeRevId + "'");
						if (pec.size() != 1) {
							throw new Exception("资金红冲单据，"
									+ (pec.size() == 0 ? "不存在" : "")
									+ "revId为" + relativeRevId + "的付款单"
									+ (pec.size() == 0 ? "" : "不唯一"));
						} else {
							redSourceEntry = pec.get(0);
						}
					} else {
						throw new Exception("资金红冲单据，relativeRevId不能为空");
					}
				}
				// String bankCash=format(entryMap,"bankCash");//付款没有网银
//				String sourceSys = format(ctx, entryMap, "sourceSys");
				String sourceSys = p.getBizSysNo();
				// 基础资料
				String revBank = format(ctx, entryMap, "revBank");
				String revAccount = format(ctx, entryMap, "revAccount");
				String revAccountNumber = format(ctx, entryMap,
				"revAccountNumber");
				String payFund = format(ctx, entryMap, "payFund");
				// 付款类型
				PayFundInfo pfi = null;
				pfi =  EleasingFacadeUtil.getPayFund(ctx, payFund);
				// 银行科目
				BankAccountInfo myBankInfo = null;
				if (isRed.equals("1")) {
					myBankInfo = redSourceEntry.getBankAccountName();
				} else {
					myBankInfo =  EleasingFacadeUtil.getMyBankInfo(ctx, revBank,revAccount, revAccountNumber, payFund, true);
				}
				String myBank = myBankInfo.getBankSimpleName();
				String companyNumber = myBankInfo.getCompany().getNumber();
				CtrlUnitInfo cu = checkCU(ctx, companyNumber);
				// 数值
				BigDecimal amount = new BigDecimal(format(ctx,entryMap, "amount", 1, true, "0"));
				BigDecimal totalAmount = new BigDecimal(format(ctx,entryMap, "totalAmount", 1, true, "0"));
				// 日期
				Date revDate = p.getRevDate();
				String revDateStr = format(ctx, entryMap, "revDate");
				try {
					revDate = new SimpleDateFormat("yyyy-MM-dd").parse(revDateStr);
				} catch (Exception e) {
					throw new Exception("网银日期格式有误：" + revDateStr);
				}
				// 租赁合同
				String contractNumber = format(ctx, entryMap,
				"contractNumber");
				p.addContractNoToMap(contractNumber);
				Date startDate = null;
				Date exportDate = null;
				TenantContractInfo ti = null;
				TenantContractCollection tc = TenantContractFactory
					.getLocalInstance(ctx)
					.getTenantContractCollection(
						"select *,company.* where isLast=1 and  number='"
						+ contractNumber + "'");
				if (tc.size() > 0) {
					// companyNumber=tc.get(0).getNumber();
					exportDate = tc.get(0).getExportDate();
					startDate = tc.get(0).getStartDate();
					ti = tc.get(0);
				} else {
					throw new Exception("找不到编号为" + contractNumber+ "的租赁合同");
				}
				// 款项类型：feeType
				String feeType = format(ctx, entryMap, "feeType");
				CostTypeInfo ci = null;
				ci =  EleasingFacadeUtil.getCostType(ctx, feeType, "付款", false).getCostType();
				SupplierInfo revObj = null;
				String revObjectName = format(ctx, entryMap,"revObjectName");
				SupplierCollection sc = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where name='" + revObjectName + "'");
				if (sc.size() <= 0) {
					MyLogUtil.write("资金付款明细第"+(i+1)+"条准备同步供应商",p.getLogEntityId());
					SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx,null, revObjectName, 1, false,p.getLogEntityId());
					EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
					revObj = si;
					// throw new Exception("无法识别的收付对象ID："+revObjectId);
				} else {
					revObj = sc.get(0);
				}
				// 封装付款单
				// 封装表头字段，以第一行为准
				if (pi.getEntrys().size() == 0) {
					pi.setLogId(p.getLogEntityId());
					pi.setCU(cu);
					pi.setBusinessScenarios(type);
					// pi.setNumber(bankCash);
				}
				// 开始封装分录
				pei.setCostType(ci);
				pei.setReceDate(p.getRevDate());
				pei.setParent(pi);
				pei.setBizNumber(ti);
				pei.setRevObject(revObj);
				pei.setBankDate(revDate);
				// pei.setEBankNumber(bankCash);
				pei.setPayAmount(amount);
				pei.setBankAccount(myBank);
				pei.setBankAccountName(myBankInfo);
				pei.setExportDate(exportDate);
				pei.setStartDate(startDate);
				pei.setPayFund(pfi);
				pei.setRevId(revId);
				pei.setPlanId(planId);
				pei.setIsRed(isRed.equals("1"));
				// rei.setpreId(preId);
				pei.setRelativeRevId(relativeRevId);
				pei.setSourceSys(sourceSys);
				pei.setVerPeriod(getNowPeriod(ctx, companyNumber));
				pi.getEntrys().add(pei);
				finishCount++;
			} catch (Exception e) {
				errorType = "接口异常";
				String errorReason="封装资金付款单据失败，第" + (finishCount + 1)+ "行明细：" + e.getMessage();
				if (e instanceof BaseDataNoFoundException) {
					errorType = "对照信息缺失";
					throw new  BaseDataNoFoundException(errorReason); 
				}else{
					throw new Exception(errorReason);
				}
			}
		}// 循环结束
		MyLogUtil.write("单据封装完成，准备保存",p.getLogEntityId());
		if (pi.getEntrys().size() > 0) {
			try {
				PaymentManagementCollection pc = PaymentManagementFactory
					.getLocalInstance(ctx)
					.getPaymentManagementCollection(
						"where number='" + pi.getNumber() + "'");
				if (pc.size() == 0 || pi.getNumber() == null|| pi.getNumber().equals("")) {
					pi.getEntrys().sort("costType");
					PaymentManagementFactory.getLocalInstance(ctx).save(pi);
				} else {
					PaymentManagementInfo opi = pc.get(0);
					opi.getEntrys().addCollection(pi.getEntrys());
					opi.getEntrys().sort("costType");
					PaymentManagementFactory.getLocalInstance(ctx).save(opi);
				}
				isSuccess = true;
				reason = "生成资金付款单据成功";
			} catch (Exception e) {
				isSuccess = false;
				errorType = "接口异常";
				reason = "生成资金付款单据失败" + e.getMessage();
			}
		} else {
			isSuccess = true;
			reason = "没有需要保存的资金付款单据";
		}
		
 	   if(p.getMainLogId()==null){
		   p.setIsSuccess(isSuccess);  
		   p.setIsPartSuccess(isSuccess);
	   }
	   else{
		  p.setIsPartSuccess(isSuccess);
	   }
	   p.setErrorType(errorType);
	   p.setReason(reason);
	}
}
