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
import com.kingdee.eas.custom.bills.AdvanceManagementEntryCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryFactory;
import com.kingdee.eas.custom.bills.PaymentManagementCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.PaymentManagementFactory;
import com.kingdee.eas.custom.bills.PaymentManagementInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;

public class GenBankRefundUtil extends GenBillBaseUtil {
	public static void genBill(Context ctx,EleasingFacadeParm p,String key,List<Map<String, String>> list,HashMap<String,String> errorLineMap)throws BaseDataNoFoundException,Exception{
		int finishCount=0;
		BusinessScenariosEnum type=BusinessScenariosEnum.bankRefund;
		boolean isSuccess=false;
		String reason="";
		String errorType="正常";
		
		p.setBillType( "网银退还付款单");
		// 必定是生成款项类型为退款的付款单 //全额退款，可能会把预收的收款一并传入，此时要先生成收款单
		ReceiptManagementInfo ri = new ReceiptManagementInfo();
		ri.setId(BOSUuid.create(ri.getBOSType()));
		PaymentManagementInfo pi = new PaymentManagementInfo();
		pi.setId(BOSUuid.create(pi.getBOSType()));
		// 网银退还必须，每条网银只有条分录，如果有多，踢回去
		if (list.size() > 1) {
			Map<String, String> entryMap = list.get(0);
			String bankCash = format(ctx, entryMap, "bankCash");// 网银编码
			errorType = "接口异常";
			throw new Exception("网银退还同一个网银编码只能有一条明细，编码为" + bankCash+ "的退还有" + list.size() + "条明细，请检查");
		}
		Boolean needSaveRev = false;
		Map<String, String> entryMap = list.get(0);
		PaymentManagementEntryInfo pei = new PaymentManagementEntryInfo();
		pei.setId(BOSUuid.create(pei.getBOSType()));
		ReceiptManagementEntryInfo rei = new ReceiptManagementEntryInfo();
		rei.setId(BOSUuid.create(rei.getBOSType()));
		String revId = "未获取ID";
		try {
			// 获取数据
			revId = format(ctx, entryMap, "revId");
			String invalid = format(ctx, entryMap, "invalid");
			if (invalid.equals("1")) {
				finishCount++;
			} else {
				// 文本
				// String planId=format(entryMap,"planId",0,false,null);
				String preId = format(ctx, entryMap, "preId", 0, false,null);
				// String issue=format(entryMap,"issue");
				// String isRed=format(entryMap,"isRed");
				// String
				// relativeRevId=format(entryMap,"relativeRevId",0
				// ,isRed.equals("1"),null);
				String companyNumber = null;
				String bankCash = format(ctx, entryMap, "bankCash");// 网银编码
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
				companyNumber = myBankInfo.getCompany().getNumber();
				CtrlUnitInfo cu = checkCU(ctx, companyNumber);
				// 数值
				// BigDecimal amount=new
				// BigDecimal(format(entryMap,"amount",1,true,"0"));
				BigDecimal totalAmount = new BigDecimal(format(ctx,entryMap, "totalAmount", 1, true, "0"));
				// 退款金额 重要
				BigDecimal refundAmount = new BigDecimal(format(ctx,entryMap, "refundAmount", 1, true, "0"));
				// 日期
				Date revDate = p.getRevDate();
				String revDateStr = format(ctx, entryMap, "revDate");
				try {
					revDate = new SimpleDateFormat("yyyy-MM-dd").parse(revDateStr);
				} catch (Exception e) {
					throw new Exception("网银日期格式有误：" + revDateStr);
				}
				// 基础资料
				// 租赁合同，网银退款，合同非必填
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
				// String feeType=format(entryMap,"feeType");
				CostTypeInfo ci = null;
				// 强行指定款项类型为退款
				CostTypeCollection cc = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number='KXLX_16'");
				if (cc.size() > 0) {
					ci = cc.get(0);
				} else {
					throw new Exception("找不到退款的费用类型");
				}
				// 付款类型
				PayFundInfo pfi = null;
				pfi =  EleasingFacadeUtil.getPayFund(ctx, payFund);
				// 收付对象
				String revObjectName = format(ctx, entryMap,"revObjectName");
				SupplierInfo revObj = null;
				SupplierCollection sc = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where name='" + revObjectName + "'");
				if (sc.size() <= 0) {
					MyLogUtil.write("网银退还准备同步供应商",p.getLogEntityId());
					SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx,null, revObjectName, 1, false,p.getLogEntityId());
					EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
					revObj = si;
					// throw new Exception("无法识别的收付对象ID："+revObjectId);
				} else {
					revObj = sc.get(0);
				}
				// 做一些校验
				BigDecimal needSaveRevAmount = BigDecimal.ZERO;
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
				BigDecimal preAmount = BigDecimal.ZERO;// 剩余预收金额
				AdvanceManagementEntryCollection ac = AdvanceManagementEntryFactory
					.getLocalInstance(ctx)
					.getAdvanceManagementEntryCollection(
						"where eBankNumber='" + bankCash + "'");
				for (int i = 0; i < ac.size(); i++) {
					preAmount = preAmount
					.add(ac.get(i).getAmount() == null ? BigDecimal.ZERO
							: ac.get(i).getAmount());
				}
				if (noclaimAmount == null) {//没有在收款单中找到记录，说明网银首次出现，一定可退，
					// 补上收款即可
					needSaveRev = true;
					needSaveRevAmount = refundAmount;
				} else {
					//朱瑞逻辑，根据网银编号重新计算
					BigDecimal[] returnAmountArr = FactoringUtil.caculateReturnAmount(ctx, bankCash);
                    if(returnAmountArr == null || returnAmountArr[5].compareTo(refundAmount) >= 0) {
                            // 可退
                            needSaveRev = false;
                    } else {
                            // 不可退
                            errorType = "接口异常";
                            throw new Exception("网银编码" + bankCash + "的退款金额"
                                            + refundAmount + "大于可退金额"
                                            + returnAmountArr[5]
                                            + "(C:"+returnAmountArr[0]+"|D:"+returnAmountArr[1]+"|F:"+returnAmountArr[2]+"|G:"+returnAmountArr[3]+"|H:"+returnAmountArr[4]+")，不能退款，请检查");
                    }
					
					//旧逻辑，直接拿表单的金额数据进行比较
//					if (noclaimAmount.add(preAmount).compareTo(
//							refundAmount) >= 0) {// 可退
//						if (preAmount.compareTo(refundAmount) >= 0) {// 预收够退
//							needSaveRev = false;
//						} else {
//							needSaveRev = true;
//							needSaveRevAmount = refundAmount.subtract(preAmount);
//						}
//					} else { // 不可退
//						errorType = "接口异常";
//						throw new Exception("网银编码" + bankCash + "的退款金额"
//								+ refundAmount + "大于可退金额"
//								+ noclaimAmount.add(preAmount)
//								+ "(未核销：" + noclaimAmount + "，剩余预收："
//								+ preAmount + ")，不能退款，请检查");
////						封装网银退还单据失败，第1行明细：网银编码YHLS202502100466的退款金额24500大于可退金额7834.00(未核销：0.00，剩余预收：7834.00)，不能退款，请检查
//					}
				}
				if (needSaveRev) {
					// 封装表头字段
					ri.setBusinessScenarios(type);
					ri.setNumber(bankCash);
					ri.setCU(cu);
					// 开始封装分录
					rei.setCostType(ci);
					rei.setReceDate(p.getRevDate());
					rei.setParent(ri);
					rei.setBizNumber(ti);
					rei.setPayFund(pfi);
					rei.setBankDate(revDate);
					rei.setEBankNumber(bankCash);
					rei.setClaimAmount(needSaveRevAmount);
					rei.setReceiptAmount(totalAmount);
					rei.setBankAccount(myBank);
					rei.setBankAccountName(myBankInfo);
					rei.setExportDate(exportDate);
					rei.setStartDate(startDate);
					rei.setRevObject(revObj);
					rei.setRevId(revId);
					// rei.setPlanId(planId);
					// rei.setIsRed(isRed.equals("1"));
					// rei.setpreId(preId);
					// rei.setRelativeRevId(relativeRevId);
					rei.setSourceSys(sourceSys);
					rei.setVerPeriod(getNowPeriod(ctx, companyNumber));
					ri.getEntrys().add(rei);
				}
				// 封装退款付款单
				// 封装表头字段
				if (pi.getEntrys().size() == 0) {
					pi.setLogId(p.getLogEntityId());
					pi.setCU(cu);
					pi.setBusinessScenarios(type);
					pi.setNumber(bankCash);
				}
				// 开始封装分录
				pei.setCostType(ci);
				pei.setReceDate(p.getRevDate());
				pei.setParent(pi);
				pei.setBizNumber(ti);
				pei.setPayFund(pfi);
				pei.setBankDate(revDate);
				// pei.setEBankNumber(bankCash);
				pei.setPayAmount(refundAmount);
				pei.setBankAccount(myBank);
				pei.setBankAccountName(myBankInfo);
				pei.setExportDate(exportDate);
				pei.setStartDate(startDate);
				pei.setRevObject(revObj);
				pei.setRecEbankNumber(bankCash);
				pei.setRevId(revId);
				// pei.setPlanId(planId);
				// pei.setIsRed(isRed.equals("1"));
				// rei.setpreId(preId);
				// pei.setRelativeRevId(relativeRevId);
				pei.setSourceSys(sourceSys);
				pei.setVerPeriod(getNowPeriod(ctx, companyNumber));
				pi.getEntrys().add(pei);
				finishCount++;
			}
		} catch (Exception e) {
			errorType = "接口异常";
			String errorReason="封装网银退还单据失败，第" + (finishCount + 1)+ "行明细：" + e.getMessage();
			if (e instanceof BaseDataNoFoundException) {
				errorType = "对照信息缺失";
				throw new  BaseDataNoFoundException(errorReason); 
			}
			else{
				throw new Exception(errorReason);
			}
		}
		MyLogUtil.write("单据封装完成，准备保存",p.getLogEntityId());
		// 如果有预收就先生成预收，和生成付款不矛盾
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
				reason = "生成网银退还预收单成功";
			} catch (Exception e) {
				isSuccess = true;
				errorType = "接口异常";
				reason = "生成网银退还预收单失败" + e.getMessage();
			}
		} else {
			isSuccess =true;
		}
		if (isSuccess) {
			if (pi.getEntrys().size() > 0) {
				try {
					PaymentManagementCollection pc = PaymentManagementFactory
						.getLocalInstance(ctx)
						.getPaymentManagementCollection(
							"where number='" + pi.getNumber()
							+ "'");
					if (pc.size() == 0 || pi.getNumber() == null
							|| pi.getNumber().equals("")) {
						MyLogUtil.write("保存付款管理单，ID为"+pi.getId(),p.getLogEntityId());
						PaymentManagementFactory.getLocalInstance(ctx).save(pi);
					} else {
						PaymentManagementInfo opi = pc.get(0);
						opi.getEntrys().addCollection(pi.getEntrys());
						MyLogUtil.write("保存付款管理单，ID为"+opi.getId()+"原始logId为"+opi.getLogId(),p.getLogEntityId());
						PaymentManagementFactory.getLocalInstance(ctx).save(opi);
					}
					isSuccess = true;
					reason = "生成网银退还单据成功";
				} catch (Exception e) {
					isSuccess =true;
					errorType = "接口异常";
					reason = "生成网银退还单据失败" + e.getMessage();
				}
			} else {
				errorType = "正常";
				isSuccess = true;
				reason = "没有需要保存的网银退还单据";
			}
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