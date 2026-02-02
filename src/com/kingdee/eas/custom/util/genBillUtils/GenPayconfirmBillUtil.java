package com.kingdee.eas.custom.util.genBillUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.master.cssp.CustomerCollection;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.PayComfirmEntryCollection;
import com.kingdee.eas.custom.bills.PayComfirmEntryFactory;
import com.kingdee.eas.custom.bills.PayComfirmEntryInfo;
import com.kingdee.eas.custom.bills.PayComfirmFactory;
import com.kingdee.eas.custom.bills.PayComfirmInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.NoDataToSaveException;

public class GenPayconfirmBillUtil extends GenBillBaseUtil {
	public static String genBill(Context ctx,EleasingFacadeParm p)throws NoDataToSaveException,Exception{
		Map<String,String> map=p.getObj();
		Object[] advanceObjects = null;
		try {
			JSONArray advanceJson = JSONArray.fromObject(map.get("details"));
			advanceObjects = advanceJson.toArray();
		} catch (Exception e) {
			throw new Exception("应付单明细解析出错");
		}
		int finishCount = 0;
		PayComfirmInfo pci = new PayComfirmInfo();
		pci.getEntrys().clear();
		try {
			BigDecimal totalAmount = BigDecimal.ZERO;
			for (int i = 0; i < advanceObjects.length; i++) {
				String payId = "未接收ID";
				String advanceObjStr = advanceObjects[i].toString();
				Map<String, String> entryMap = JSONObject.fromObject(advanceObjStr);
				PayComfirmEntryInfo pcei = new PayComfirmEntryInfo();
				payId = format(ctx, entryMap, "payId");
				PayComfirmEntryCollection pc = PayComfirmEntryFactory.getLocalInstance(ctx).getPayComfirmEntryCollection("where payId='" + payId + "'");
				if (pc.size() > 0) {
					throw new Exception("payId：" + payId + "已生成投放审批，请勿重复传入");
				}
				pcei.setPayId(payId);
				String revDateStr = format(ctx, entryMap, "revDate");
				try {
					Date revDate = new SimpleDateFormat("yyyy-MM-dd").parse(revDateStr);
					pcei.setRevDate(revDate);
				} catch (Exception e) {
					throw new Exception("付款日期格式有误：" + revDateStr);
				}
				TenantContractInfo tinfo = null;
				String contractNumber = format(ctx, entryMap, "contractNumber",0, false, "");
				if (contractNumber != null && !contractNumber.equals("")) {
					p.addContractNoToMap(contractNumber);
					TenantContractCollection tc = TenantContractFactory
						.getLocalInstance(ctx).getTenantContractCollection(
							"select *,company.*,tenBizType.* where isLast=1 and number='"
							+ contractNumber + "'");
					if (tc.size() > 0) {
						// companyNumber=tc.get(0).getCompany().getNumber();
						tinfo = tc.get(0);
						pcei.setContractNumber(tc.get(0).getNumber());
					} else {
						throw new Exception("找不到编号为" + contractNumber + "的租赁合同");
					}
				}
				String feeType = format(ctx, entryMap, "feeType");
				pcei.setFeeType( EleasingFacadeUtil.getCostType(ctx, feeType, "付款", false).getCostType());
				// String companyNumber=null;
				String revObjectName = format(ctx, entryMap, "revObjectName");
				SupplierCollection sc = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where name='" + revObjectName + "'");
				if (sc.size() <= 0) {
					MyLogUtil.write("投放审批明细第"+(i+1)+"条准备同步供应商",p.getLogEntityId());
					SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx, null,revObjectName, 1, false,p.getLogEntityId());
					EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
					pcei.setRevObject(si);
					// throw new Exception("无法识别的收付对象ID："+revObjectId);
				} else {
					pcei.setRevObject(sc.get(0));
				}
				BigDecimal amount = new BigDecimal(format(ctx, entryMap,"amount", 1, true, "0"));
				pcei.setAmount(amount);
				totalAmount = totalAmount.add(amount == null ? BigDecimal.ZERO: amount);
				/*
				 * BigDecimal totalAmount=new
				 * BigDecimal(format(entryMap,"totalAmount",1,true,"0"));
				 * amei.setCashAmount(totalAmount);
				 * amei.setAdvanceAmount(totalAmount.subtract(amount));
				 */
				String revBank = format(ctx, entryMap, "revBank", 0, false,null);
				String revAccount = format(ctx, entryMap, "revAccount", 0,false, null);
				String revAccountNumber = format(ctx, entryMap,"revAccountNumber", 0, false, null);
				String payFund = format(ctx, entryMap, "payFund", 0, false,null);
				PayFundInfo pi = null;
				String cuId = null;// yzh
				if (revBank != null && !revBank.equals("")
						&& revAccount != null && !revAccount.equals("")
						&& revAccountNumber != null
						&& !revAccountNumber.equals("") && payFund != null
						&& !payFund.equals("")) {
					BankAccountInfo myBankInfo =  EleasingFacadeUtil.getMyBankInfo(ctx, revBank,revAccount, revAccountNumber, payFund, true);
					String myBank = myBankInfo.getBankSimpleName();
					pcei.setBankAccount(myBank);
					pcei.setBankAccountName(myBankInfo);
					CtrlUnitInfo cu = checkCU(ctx, myBankInfo.getCompany().getNumber());
					pci.setCU(cu);
					cuId = cu.getId().toString();// yzh
				} else {
					if (tinfo != null) {
						pci.setCU(tinfo.getCU());
						cuId = tinfo.getCU().getId().toString();// yzh
					}
				}
				// pi=getPayFund(ctx, payFund);
				pcei.setPayFund(pi);
//				String sourceSys = format(ctx, entryMap, "sourceSys");
				String sourceSys = p.getBizSysNo();
				pcei.setSourceSys(sourceSys);
				if (i == 0) { // 第一行数据携带至表头
					String isRed = format(ctx, entryMap, "isRed");
					pci.setReceDate(p.getRevDate());
					pci.setLogId(p.getLogEntityId());
					pci.setContract(tinfo);
					pci.setExportDate(tinfo.getExportDate());
					pci.setStartDate(tinfo.getStartDate());
					pci.setContractStatus(tinfo.getStatus());
					pci.setBizType(tinfo.getTenBizType() == null ? null : tinfo.getTenBizType().getName());
					pci.setIsRed(isRed.equals("1"));
					String tenantId = format(ctx, entryMap, "tenantId");
					String tenantName = format(ctx, entryMap, "tenantName");
					CustomerCollection custc = CustomerFactory.getLocalInstance(ctx).getCustomerCollection("where number='" + tenantId + "'");
					if (custc.size() <= 0) {
						MyLogUtil.write("投放审批准备同步表头客商",p.getLogEntityId());
						CustomerInfo ci = (CustomerInfo) EleasingFacadeUtil.sysBasedata(ctx,tenantId, tenantName, 0, false,p.getLogEntityId());
						EleasingFacadeUtil.sysBasedata(ctx, tenantId, tenantName, 1, false,p.getLogEntityId());// 同时也同步到供应商
						pci.setTenant(ci);
					} else {
						pci.setTenant(custc.get(0));
					}
					// 业务日期
					String bizDateStr = format(ctx, entryMap, "bizDate");
					try {
						Date bizDate = new SimpleDateFormat("yyyy-MM-dd").parse(bizDateStr);
						pci.setBizDate(bizDate);
					} catch (Exception e) {
						throw new Exception("业务日期格式有误：" + bizDateStr);
					}
					// yzh:验证业务日期是否在业务期间内
					// checkRevDate(ctx, cuId, bizDateStr);
				} // 表头字段处理完毕
				pci.getEntrys().add(pcei);
				finishCount++;
			}
			pci.setTotalAmount(totalAmount);
		} catch (Exception e) {
			//payHasError = true;
			throw new Exception("应付单第" + (finishCount + 1) + "条明细出错:"+ e.getMessage());
		}
		MyLogUtil.write("单据封装完成，准备保存",p.getLogEntityId());
		if (finishCount > 0) {
			try {
				PayComfirmFactory.getLocalInstance(ctx).save(pci);
				return pci.getId().toString();
			} catch (Exception e) {
				//payHasError = true;
				throw new Exception("生成应付款单失败" + e.getMessage());
			}
		} else {
			throw new NoDataToSaveException("没有需要生成的应付款单数据");
		}
	}
}
