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
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.PutPaymentEntryCollection;
import com.kingdee.eas.custom.bills.PutPaymentEntryInfo;
import com.kingdee.eas.custom.bills.PutPaymentFactory;
import com.kingdee.eas.custom.bills.PutPaymentInfo;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;
import com.kingdee.eas.util.app.ContextUtil;

public class GenFirstDeliveryUtil extends GenBillBaseUtil {
	public static void genBill(Context ctx,EleasingFacadeParm p,String key,List<Map<String, String>> list,HashMap<String,String> errorLineMap)throws BaseDataNoFoundException,Exception{
		int finishCount=0;
		BusinessScenariosEnum type=BusinessScenariosEnum.firstDelivery;
		boolean isSuccess=false;
		String reason="";
		String errorType="正常";
		
		p.setBillType( "首次投放单");
		// 首次投放单
		PutPaymentInfo pi = new PutPaymentInfo();
		Date mainDate = null;
		for (int i = 0; i < list.size(); i++) {
			Map<String, String> entryMap = list.get(i);
			PutPaymentEntryInfo pei = new PutPaymentEntryInfo();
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
				String issue = format(ctx, entryMap, "issue", 0, false,null);
				String isRed = format(ctx, entryMap, "isRed", 0, false,null);
				String relativeRevId = format(ctx, entryMap,"relativeRevId", 0, false, null);
				// String
				// bankCash=format(entryMap,"bankCash");//网银编码，租金核销中必填
				// ，很重要
				boolean isXW = false;
				String isXWStr = format(ctx, entryMap, "isXW", 0,false, null);
				if (isXWStr != null && isXWStr.equals("1")) {
					isXW = true;
				}
//				String sourceSys = format(ctx, entryMap, "sourceSys");
				String sourceSys = p.getBizSysNo();
				String revBank = format(ctx, entryMap, "revBank", 0,false, null);
				String revAccount = format(ctx, entryMap, "revAccount",0, false, null);
				String revAccountNumber = format(ctx, entryMap,"revAccountNumber", 0, false, null);
				String payFund = format(ctx, entryMap, "payFund");
				String businessScenarios = format(ctx, entryMap,"businessScenarios");
				String myBank = null;
				BankAccountInfo myBankInfo = null;
				if (revBank != null && revAccount != null
						&& revAccountNumber != null
						&& !payFund.equals("payfund11")) {
					myBankInfo =  EleasingFacadeUtil.getMyBankInfo(ctx, revBank,revAccount, revAccountNumber, payFund, true);
					myBank = myBankInfo.getBankSimpleName();
				}
				// 数值
				BigDecimal amount = new BigDecimal(format(ctx,entryMap, "amount", 1, true, "0"));
				// BigDecimal totalAmount=new
				// BigDecimal(format(entryMap,
				// "totalAmount",1,false,"0"));
				// 日期
				Date revDate =p.getRevDate();
				String revDateStr = format(ctx, entryMap, "revDate", 0,false, null);
				EleasingFacadeUtil.checkDate(revDateStr);// yzh:验证业务日期是否小于2019-09-01
				if (revDateStr != null && !revDateStr.equals("")) {
					try {
						revDate = new SimpleDateFormat("yyyy-MM-dd").parse(revDateStr);
						if (!payFund.equals("payfund11")) {
							mainDate = revDate;
						}
					} catch (Exception e) {
						throw new Exception("网银日期格式有误：" + revDateStr);
					}
				}
				// 租赁合同
				String contractNumber = format(ctx, entryMap,"contractNumber");
				p.addContractNoToMap(contractNumber);
				String companyNumber = null;
				Date startDate = null;
				Date exportDate = null;
				TenantContractInfo ti = null;
				CtrlUnitInfo cu = ContextUtil.getCurrentCtrlUnit(ctx);
				TenantContractCollection tc = TenantContractFactory
					.getLocalInstance(ctx)
					.getTenantContractCollection(
						"select *,company.* where isLast=1 and  number='"
						+ contractNumber + "'");
				if (tc.size() > 0) {
					companyNumber = tc.get(0).getCompany().getNumber();
					exportDate = tc.get(0).getExportDate();
					startDate = tc.get(0).getStartDate();
					ti = tc.get(0);
					cu = checkCU(ctx, companyNumber);
				} else {
					throw new Exception("找不到编号为" + contractNumber+ "的租赁合同");
				}
				// yzh:验证业务日期是否在业务期间内
				// checkRevDate(ctx, cu.getId().toString(), revDateStr);
				String payTypeStr = "付款";
				String payType = format(ctx, entryMap, "payType", 0,false, null);
				if (payType == null || payType.equals("")) {
					payTypeStr = "收款"; // 没有paytype说明是租金坐扣，默认收款
				} else if (payType.equals("pay_type_in")) {
					payTypeStr = "收款";
					// taei.setPayWay(RevDirectionEnum.PROCEEDS);
				} else if (payType.equals("pay_type_out")) {
					payTypeStr = "付款";
					// taei.setPayWay(RevDirectionEnum.PAYMENT);
				}
				RevDirectionEnum payWay = RevDirectionEnum.PROCEEDS;
				// 款项类型：feeType
				String feeType = format(ctx, entryMap, "feeType", 0,false, null);
				CostTypeInfo ci = null;
				if (feeType != null && !feeType.equals("")) {
					MoneyTypeInfo mi =  EleasingFacadeUtil.getCostType(ctx, feeType,payTypeStr, false);
					ci = mi.getCostType();
					payWay = mi.getPayWay();
					// 付款类型
				} else {
					// 指定为租金
					CostTypeCollection cc = CostTypeFactory
						.getLocalInstance(ctx)
						.getCostTypeCollection(
							"where number='KXLX_13'");
					if (cc.size() > 0) {
						ci = cc.get(0);
					} else {
						throw new Exception("找不到租金的费用类型");
					}
				}
	            String number = ci.getNumber();
	            if ("KXLX_8".equals(number)) {
	                ci = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number = 'KXLX_9'").get(0); 
	            }
	            
				PayFundInfo pfi = null;
				pfi =  EleasingFacadeUtil.getPayFund(ctx, payFund);
				SupplierInfo revObj = null;
				String revObjectName = format(ctx, entryMap,"revObjectName", 0, false, null);
				if (revObjectName != null && !revObjectName.equals("")) {
					SupplierCollection sc = SupplierFactory
						.getLocalInstance(ctx)
						.getSupplierCollection(
							"where name='" + revObjectName
							+ "'");
					if (sc.size() <= 0) {
						MyLogUtil.write("投放付款明细第"+(i+1)+"条准备同步供应商",p.getLogEntityId());
						SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 1, false,p.getLogEntityId());
						EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
						revObj = si;
						// throw new
						// Exception("无法识别的收付对象ID："+revObjectId);
					} else {
						revObj = sc.get(0);
					}
				}
				// 封装投放付款单
				// 封装表头字段，以第一行为准
				if (pi.getEntrys().size() == 0) {
					pi.setLogId(p.getLogEntityId());
					pi.setReceDate(p.getRevDate());
					pi.setCU(cu);
					pi.setIsXW(isXW);
					pi.setBusinessScenarios(type);
					pi.setBizNumber(ti);
					pi.setBizDate(revDate);
					pi.setIsRed(isRed.equals("1"));
				}
				// 开始封装分录
				pei.setCostType(ci);
				pei.setParent(pi);
				pei.setIssue(issue);
				pei.setPayType(pfi);
				pei.setBankDate(revDate);
				// pei.setEBankNumber(bankCash);
				pei.setAmount(amount);
				pei.setRelativeRevId(relativeRevId);
				// pei.setPayAmount(amount);
				// pei.setBankAccount(myBank);
				pei.setBankAccount(myBankInfo);
				pei.setExportDate(exportDate);
				pei.setStartDate(startDate);
				pei.setPayWay(payWay);
				// pei.setPayFund(pfi);
				pei.setRevId(revId);
				pei.setPlanId(planId);
				// pei.setIsRed(isRed.equals("1"));
				// rei.setpreId(preId);
				// pei.setRelativeRevId(relativeRevId);
				pei.setSourceSys(sourceSys);
				pei.setSupplier(revObj);
				// pei.setVerPeriod(getNowPeriod(ctx,companyNumber));
				pi.getEntrys().add(pei);
				finishCount++;
			} catch (Exception e) {
				errorType = "接口异常";
				String errorReason="封装资金投放单据失败，第" + (finishCount + 1)
				+ "行明细：" + e.getMessage();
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
				pi.getEntrys().sort("costType");
				if (mainDate != null) {
					for (int i = 0; i < pi.getEntrys().size(); i++) {
						pi.getEntrys().get(i).setBankDate(mainDate);
					}
				} else {
					throw new Exception("资金投放单没有合法的网银日期");
				}
				if (pi.isIsXW()) {// 小薇资金投放单把设备款排序优先
					PutPaymentEntryCollection ec = new PutPaymentEntryCollection();// equipment
					// collection
					PutPaymentEntryCollection oc = new PutPaymentEntryCollection();// other
					// collecion
					for (int i = 0; i < pi.getEntrys().size(); i++) {
						if (pi.getEntrys().get(i).getCostType() != null
								&& pi.getEntrys().get(i).getCostType()
								.getNumber()
								.equals("feetype10")) {
							ec.add(pi.getEntrys().get(i));
						} else {
							oc.add(pi.getEntrys().get(i));
						}
					}
					pi.getEntrys().clear();
					pi.getEntrys().addCollection(ec);
					pi.getEntrys().addCollection(oc);
				}
				PutPaymentFactory.getLocalInstance(ctx).save(pi);
				isSuccess = true;;
				reason = "生成资金投放单据成功";
			} catch (Exception e) {
				isSuccess = false;
				errorType = "接口异常";
				reason = "生成资金投放单据失败" + e.getMessage();
			}
		} else {
			isSuccess = true;
			reason = "没有需要保存的资金投放单据";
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
