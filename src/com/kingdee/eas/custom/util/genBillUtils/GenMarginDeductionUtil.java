package com.kingdee.eas.custom.util.genBillUtils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.MarginDeductionEntryInfo;
import com.kingdee.eas.custom.bills.MarginDeductionFactory;
import com.kingdee.eas.custom.bills.MarginDeductionInfo;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;

public class GenMarginDeductionUtil extends GenBillBaseUtil{
     

	
	public static void genBill(Context ctx,EleasingFacadeParm p,String key,List<Map<String, String>> list,HashMap<String,String> errorLineMap)throws BaseDataNoFoundException,Exception{
    	  
		int finishCount=0;
		BusinessScenariosEnum type=BusinessScenariosEnum.marginDeduction;
		boolean isSuccess=false;
		String reason="";
		String errorType="正常";
		boolean isRev = true; // 默认是收款行
			
			p.addContractNoToMap(key);
			p.setBillType( "保证金抵扣");
			MarginDeductionInfo mi = new MarginDeductionInfo();
			for (int i = 0; i < list.size(); i++) {
				Map<String, String> entryMap = list.get(i);
				MarginDeductionEntryInfo mei = new MarginDeductionEntryInfo();
				String revId = "未获取ID";
				try {
					// 获取数据
					revId = format(ctx, entryMap, "revId");
					String invalid = format(ctx, entryMap, "invalid");
					if (invalid.equals("1")) {
						finishCount++;
						continue;
					}
					String payType = format(ctx, entryMap, "payType", 0,false, null);
					if (payType != null && payType.equals("pay_type_out")) {
						isRev = false; // 付款行
					} else {
						isRev = true;
					}
					// 文本
					String planId = format(ctx, entryMap, "planId");
					String issue = format(ctx, entryMap, "issue", 0, false,null);
					// String isRed=format(entryMap,"isRed",0,false,null);
					String relativeRevId = format(ctx, entryMap,"relativeRevId", 0, false, null);
					String bankCash = format(ctx, entryMap, "bankCash", 0,false, null);// 网银编码，保证金抵扣不必填
//					String sourceSys = format(ctx, entryMap, "sourceSys");
					String sourceSys = p.getBizSysNo();
					String revBank = format(ctx, entryMap, "revBank", 0,false, null);
					String revAccount = format(ctx, entryMap, "revAccount",0, false, null);
					String revAccountNumber = format(ctx, entryMap,"revAccountNumber", 0, false, null);
					String businessScenarios = format(ctx, entryMap,"businessScenarios");
					String payFund = format(ctx, entryMap, "payFund");
					String myBank = null;
					BankAccountInfo myBankInfo = null;
					if (revBank != null && !revBank.equals("")
							&& revAccount != null && !revAccount.equals("")
							&& revAccountNumber != null
							&& !revAccountNumber.equals("")
							&& payFund != null && !payFund.equals("")) {
						myBankInfo =  EleasingFacadeUtil.getMyBankInfo(ctx, revBank,revAccount, revAccountNumber, payFund, true);
						myBank = myBankInfo.getBankSimpleName();
					}
					// 数值
					BigDecimal revRent = new BigDecimal(format(ctx,entryMap, "revRent", 1, true, "0"));
					BigDecimal totalAmount = new BigDecimal(format(ctx,entryMap, "totalAmount", 1, false, "0"));
					// 日期
					Date revDate =p.getRevDate();;
					//String revDateStr = format(ctx, entryMap, "revDate");
					//slc 2019.11.28  保证金抵扣 银行日期 默认为当前日期（杨雯静要求，刘源说OK）
					//checkDate(revDateStr);// yzh：验证业务日期不能小于2019-09-01
					//try {
					//	revDate = new SimpleDateFormat("yyyy-MM-dd").parse(revDateStr);
					//} catch (Exception e) {
					//	throw new Exception("网银日期格式有误：" + revDateStr);
					//}
					/**
					 *  基础资料
					 */
					// 租赁合同
					String contractNumber = format(ctx, entryMap,"contractNumber");
					String companyNumber = null;
					Date startDate = null;
					Date exportDate = null;
					TenantContractInfo ti = null;
					TenantContractCollection tc = TenantContractFactory
						.getLocalInstance(ctx)
						.getTenantContractCollection("select *,company.* where isLast=1 and  number='"+ contractNumber + "'");
					CtrlUnitInfo cu = null;
					if (tc.size() > 0) {
						companyNumber = tc.get(0).getCompany().getNumber();
						exportDate = tc.get(0).getExportDate();
						startDate = tc.get(0).getStartDate();
						ti = tc.get(0);
						cu = checkCU(ctx, companyNumber);
					} else {
						throw new Exception("找不到编号为" + contractNumber+ "的租赁合同");
					}
					// 款项类型：feeType
					String feeType = format(ctx, entryMap, "feeType", 0,false, null);
					// String
					// payType=format(entryMap,"payType",0,false,null);
					// if(payType.equals("pay_type_out")){
					// 说明是付款行 //是反向的抵扣行，不作处理
					// continue;
					// }
					// 款项类型：限定租金
					CostTypeInfo ci = null;
					if (isRev) {
						CostTypeCollection cc = CostTypeFactory
						.getLocalInstance(ctx)
						.getCostTypeCollection("where number='KXLX_13'");
						if (cc.size() > 0) {
							ci = cc.get(0);
						} else {
							throw new Exception("找不到租金的费用类型");
						}
					} else {
						ci =  EleasingFacadeUtil.getCostType(ctx, feeType, "付款", true).getCostType();
					}
					// 付款类型
					PayFundInfo pfi = null;
					pfi =  EleasingFacadeUtil.getPayFund(ctx, payFund);
					// 封装保证金抵扣单
					// 封装表头字段，以第一行为准
					if (mi.getEntrys().size() == 0) {
						mi.setReceDate(p.getRevDate());
						mi.setLogId(p.getLogEntityId());
						mi.setCU(cu);
						mi.setBusinessScenarios(type);
						mi.setBizNUmber(ti);
						mi.setBizDate(revDate);
					}
					// 开始封装分录
					mei.setCostType(ci);
					// mei.setParent(mi);
					// mei.setBizNumber(ti);
					// mei.setCostType(cc.get(0));
					mei.setBankDate(revDate);
					mei.setIssue(issue);
					mei.setEBankNumber(bankCash);
					mei.setRentAmount(revRent);
					mei.setCancelAmount(revRent);
					mei.setRelativeRevId(relativeRevId);
					// pei.setPayAmount(amount);
					// pei.setBankAccount(myBank);
					mei.setBankAccount(myBankInfo);
					mei.setExportDate(exportDate);
					mei.setStartDate(startDate);
					mei.setPayfun(pfi);
					// 这两个字段需要添加
					// slc 添加revid校验数据唯一性
					mei.setRevId(revId);
					mei.setPlanId(planId);
					// pei.setIsRed(isRed.equals("1"));
					// rei.setpreId(preId);
					// mei.setRelativeRevId(relativeRevId);
					mei.setSourceSys(sourceSys);
					BigDecimal dkPrincipal = new BigDecimal(format(ctx, entryMap, "dkPrincipal", 1, true, "0"));
					BigDecimal dkInterest = new BigDecimal(format(ctx, entryMap, "dkInterest", 1, true, "0"));
					mei.setDkPrincipal(dkPrincipal);
					mei.setDkInterest(dkInterest);
					mi.getEntrys().add(mei);
					finishCount++;
				} catch (Exception e) {
					// 待抛出错误
					errorType = "接口异常";
					String errorReason="封装保证金抵扣单失败，第" + (finishCount + 1)+ "行明细：" + e.getMessage();
					if (e instanceof BaseDataNoFoundException) {
						errorType = "对照信息缺失";
						throw new  BaseDataNoFoundException(errorReason); 
					}else{
						throw new Exception(errorReason);
					}
				}
			}// 循环结束
			MyLogUtil.write("单据封装完成，准备保存",p.getLogEntityId());
			if (mi.getEntrys().size() > 0) {
				try {
					mi.getEntrys().sort("costType");
					MarginDeductionFactory.getLocalInstance(ctx).save(mi);
					isSuccess = true;
					reason = "生成保证金抵扣单据成功";
				} catch (Exception e) {
					isSuccess =false;
					errorType = "接口异常";
					reason = "生成保证金抵扣单据失败" + e.getMessage();
				}
			} else {
				isSuccess =true;
				reason = "没有需要保存的保证金抵扣单据";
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
