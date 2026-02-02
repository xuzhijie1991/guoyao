package com.kingdee.eas.custom.util.genBillUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;

public class GenBankAdvanceUtil extends GenBillBaseUtil {
	public static void genBill(Context ctx,EleasingFacadeParm p,String key,List<Map<String, String>> list,HashMap<String,String> errorLineMap)throws BaseDataNoFoundException,Exception{
		int finishCount=0;
		BusinessScenariosEnum type=BusinessScenariosEnum.bankAdvance;
		boolean isSuccess=false;
		String reason="";
		String errorType="正常";
		
		p.setBillType( "网银预收收款单");
		// 必定是生成款项类型为预收的收款单
		ReceiptManagementInfo ri = new ReceiptManagementInfo();
		ri.setId(BOSUuid.create(ri.getBOSType()));
		for (int i = 0; i < list.size(); i++) {
			Map<String, String> entryMap = list.get(i);
			ReceiptManagementEntryInfo rei = new ReceiptManagementEntryInfo();
			rei.setId(BOSUuid.create(rei.getBOSType()));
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
				// String planId=format(entryMap,"planId");
				String preId = format(ctx, entryMap, "preId", 0, false,null);
				// String issue=format(entryMap,"issue");

				// 网银预收不能红冲
				// String isRed=format(entryMap,"isRed");
				// String
				// relativeRevId=format(entryMap,"relativeRevId",0
				// ,isRed.equals("1"),null);
				String bankCash = format(ctx, entryMap, "bankCash");// 网银编码
				// ，
				// 租金核销中必填
				// ，
				// 很重要
//				String sourceSys = format(ctx, entryMap, "sourceSys");
				String sourceSys = p.getBizSysNo();
				String revBank = format(ctx, entryMap, "revBank");
				String revAccount = format(ctx, entryMap, "revAccount");
				String revAccountNumber = format(ctx, entryMap,"revAccountNumber");
				String businessScenarios = format(ctx, entryMap,"businessScenarios");
				// String payFund=format(entryMap,"payFund");
				String payFund = "payfund6"; // 固定电汇
				BankAccountInfo myBankInfo =  EleasingFacadeUtil.getMyBankInfo(ctx,revBank, revAccount, revAccountNumber, payFund,true);
				String myBank = myBankInfo.getBankSimpleName();
				String companyNumber = null;
				companyNumber = myBankInfo.getCompany().getNumber();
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
				// 基础资料
				// 租赁合同
				String contractNumber = format(ctx, entryMap,"contractNumber", 0, false, null);
				Date startDate = null;
				Date exportDate = null;
				TenantContractInfo ti = null;
				if (contractNumber != null&& !contractNumber.equals("")) {
					p.addContractNoToMap(contractNumber);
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
				}
				// 款项类型：限定预收
				CostTypeInfo ci = null;
				CostTypeCollection cc = CostTypeFactory
				.	getLocalInstance(ctx).getCostTypeCollection(
						"where number='KXLX_15'");
				if (cc.size() > 0) {
					ci = cc.get(0);
				} else {
					throw new Exception("找不到预收的费用类型");
				}
				// 付款类型
				PayFundInfo pi = null;
				pi =  EleasingFacadeUtil.getPayFund(ctx, payFund);
				// 收付对象
				String revObjectName = format(ctx, entryMap,"revObjectName");
				SupplierInfo revObj = null;
				SupplierCollection sc = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where name='" + revObjectName + "'");
				if (sc.size() <= 0) {
					MyLogUtil.write("网银预收明细第"+(i+1)+"条准备同步供应商",p.getLogEntityId());
					SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx,null, revObjectName, 1, false,p.getLogEntityId());
					EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
					revObj = si;
					// throw new Exception("无法识别的收付对象ID："+revObjectId);
				} else {
					revObj = sc.get(0);
				}
				BigDecimal noclaimAmount = null;// 未核销金额
				ReceiptManagementEntryCollection rc = ReceiptManagementEntryFactory
					.getLocalInstance(ctx)
					.getReceiptManagementEntryCollection(
						"where eBankNumber='" + bankCash + "'");
				if (rc.size() > 0) {
					if (noclaimAmount == null) {
						noclaimAmount = rc.get(0).getENoClaimAmount() == null ? BigDecimal.ZERO: rc.get(0).getENoClaimAmount();
					}
				}
				if (noclaimAmount != null&& amount.compareTo(noclaimAmount) != 0) {
					System.out.println("eleasing传入预收金额与未核销金额不一致");
					amount = noclaimAmount;
				}
				// 封装收款单
				// 封装表头字段，以第一行为准
				if (ri.getEntrys().size() == 0) {
					ri.setCU(cu);
					ri.setBusinessScenarios(type);
					ri.setNumber(bankCash);
				}
				// 开始封装分录
				rei.setCostType(ci);
				rei.setReceDate(p.getRevDate());
				rei.setParent(ri);
				rei.setBizNumber(ti);
				// rei.setIssue(issue);
				rei.setPayFund(pi);
				rei.setBankDate(revDate);
				rei.setEBankNumber(bankCash);
				rei.setClaimAmount(amount);
				rei.setBankAccount(myBank);
				rei.setBankAccountName(myBankInfo);
				rei.setExportDate(exportDate);
				rei.setStartDate(startDate);
				rei.setRevObject(revObj);
				rei.setReceiptAmount(totalAmount);// 收款金额
				rei.setENoClaimAmount(totalAmount.subtract(amount));
				rei.setRevId(revId);
				// rei.setRentPlanId(planId);
				rei.setIsRed(false);
				rei.setRelativeRevId(null);
				// rei.setpreId(preId);
				// rei.setIsRed(isRed.equals("1"));
				// rei.setRelativeRevId(relativeRevId);
				rei.setSourceSys(sourceSys);
				rei.setVerPeriod(getNowPeriod(ctx, companyNumber));
				ri.getEntrys().add(rei);
				finishCount++;
			} catch (Exception e) {
				errorType = "接口异常";
				String errorReason="封装网银收款单据失败，第" + (finishCount + 1)+ "行明细：" + e.getMessage();
				if (e instanceof BaseDataNoFoundException) {
					errorType = "对照信息缺失";
					throw new  BaseDataNoFoundException(errorReason); 
				}else{
					throw new Exception(errorReason);
				}
			}
		}// 循环结束
		MyLogUtil.write("单据封装完成，准备保存",p.getLogEntityId());
		if (ri.getEntrys().size() > 0) {
			try {
				ReceiptManagementCollection rc = ReceiptManagementFactory
					.getLocalInstance(ctx)
					.getReceiptManagementCollection(
						"where number='" + ri.getNumber() + "'");
				if (rc.size() == 0 || ri.getNumber() == null
						|| ri.getNumber().equals("")) {
					MyLogUtil.write("保存收款管理单，ID为"+ri.getId(),p.getLogEntityId());
					ReceiptManagementFactory.getLocalInstance(ctx).save(ri);
				} else {
					ReceiptManagementInfo ori = rc.get(0);
					ori.getEntrys().addCollection(ri.getEntrys());
					MyLogUtil.write("保存收款管理单，ID为"+ori.getId(),p.getLogEntityId());
					ReceiptManagementFactory.getLocalInstance(ctx).save(ori);
				}
				isSuccess = true;
				reason = "生成网银收款单据成功";
			} catch (Exception e) {
				isSuccess = false;
				errorType = "接口异常";
				reason = "生成网银收款单据失败" + e.getMessage();
			}
		} else {
			isSuccess =true;
			reason = "没有需要保存的网银收款单据";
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
