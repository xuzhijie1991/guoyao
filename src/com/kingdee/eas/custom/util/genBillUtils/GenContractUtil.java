package com.kingdee.eas.custom.util.genBillUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum;
import com.kingdee.eas.custom.basedata.MoneyTypeInfo;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.RefFeeTypeUtil;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.interestState;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.MyMsg;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;
import com.kingdee.eas.tm.im.TaxpayerTypeEnum;
import com.kingdee.util.StringUtils;

public class GenContractUtil extends GenBillBaseUtil {
	

	
	//合同信息封装及保存主程序
	public static  Map<String,String> genBill(Context ctx,EleasingFacadeParm p, TenantContractInfo _oldData,boolean isChange) throws BaseDataNoFoundException, Exception {
		MyLogUtil.write("开始封装合同",p.getLogEntityId());	
		Map<String,String> map=p.getObj();
		TenantContractInfo tinfo = new TenantContractInfo();
		if (_oldData != null) { // 任何变更直接更改原单，资产变更需要另存历史单据留档（留到合同save里处理）
			tinfo = _oldData;
		}
		// TenantContractInfo otinfo=toSaveOtinfo;
		Object[] rentSeqObject = null;
		Object[] revPlanObject = null;
		try {
			JSONArray rentSeqJson = JSONArray.fromObject(map.get("rentSeq"));
			rentSeqObject = rentSeqJson.toArray();
		} catch (Exception e) {
			throw new Exception("租金序列解析出错");
		}
		try {
			JSONArray revPlanJson = JSONArray.fromObject(map.get("revPlan"));
			revPlanObject = revPlanJson.toArray();
		} catch (Exception e) {
			throw new Exception("收付计划解析出错");
		}
		tinfo.setIsLast(true);
		if (!isChange) { // 默认计息
			tinfo.setInterestState(interestState.start);
		}
		if (_oldData == null) {
			tinfo.setVersion(BigDecimal.ONE);
		}
		String tenantNumber = format(ctx, map, "tenantId");
		String tenantName = format(ctx, map, "tenantName");
		// String supplierNumber=format(ctx,map,"supplierId",0,false,null);
		// String supplierName=format(ctx,map,"supplierName",0,false,null);
		String projectNumber = format(ctx, map, "projectId");
		String projectName = format(ctx, map, "projectName");
		String contractNumber = format(ctx, map, "contractNumber");
		tinfo.setNumber(contractNumber);
		p.addContractNoToMap(contractNumber);
		tinfo.setProjectNumber(projectNumber);
		tinfo.setProjectName(projectName);
		String changeType = format(ctx, map, "changeType");
//		String sourceSys = format(ctx, map, "sourceSys");
		String sourceSys = p.getBizSysNo();
		tinfo.setSourceSys(sourceSys);
		boolean isXW = false;
		String isXWStr = format(ctx, map, "isXW", 0, false, null);
		if (isXWStr != null && isXWStr.equals("1")) {
			isXW = true;
		}
		tinfo.setIsXW(isXW);
		tinfo.setReceDate(p.getRevDate());
		CustomerInfo ci = (CustomerInfo) EleasingFacadeUtil.sysBasedata(ctx, tenantNumber,tenantName, 0, false,p.getLogEntityId());
		EleasingFacadeUtil.sysBasedata(ctx, tenantNumber, tenantName, 1, false,p.getLogEntityId());// 同时也同步到供应商
		MyLogUtil.write("表头客商同步完成",p.getLogEntityId());
		tinfo.setTenant(ci);
		tinfo.setTenantStr(tenantName);
		// eleasing提供的projectID是业务上的项目，EAS所需的项目是自定义核算项，取自于业务合同号
		GeneralAsstActTypeInfo gi = (GeneralAsstActTypeInfo) EleasingFacadeUtil.sysBasedata(ctx,contractNumber, contractNumber, 2, true,p.getLogEntityId());
		tinfo.setProject(gi);
		// 其他字段
		// tinfo.setCompany(null);
		// tinfo.setCU(null);
		String companyNumber = format(ctx, map, "companyNumber");
		CompanyOrgUnitCollection coc = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection("where number='" + companyNumber + "'");
		if (coc.size() > 0) {
			tinfo.setCompany(coc.get(0));
			tinfo.setCU( EleasingFacadeUtil.checkCU(ctx, companyNumber));
		} else {
			throw new Exception("无法识别的公司编码" + companyNumber);
		}
		String bizDepartId = format(ctx, map, "bizDepartName", 0, false, null);
		tinfo.setBizDepartStr(bizDepartId);
		String subBizDepartId = format(ctx, map, "subBizDepartName", 0, false,null);
		tinfo.setSubBizDepartStr(subBizDepartId);
		tinfo.setDepartStr(bizDepartId);
		EleasingFacadeUtil.sysDepart(ctx,bizDepartId);
		String startDateStr = format(ctx, map, "startDate");
		Date startDate = new Date();
		try {
			startDate = new SimpleDateFormat("yyyy-MM-dd").parse(startDateStr);
			tinfo.setStartDate(startDate);
		} catch (Exception e) {
			throw new Exception("起租日格式有误" + startDateStr);
		}
		String changeDateStr = format(ctx, map, "changeDate", 0, false, "");
		if (changeDateStr != null && !changeDateStr.equals("")) {
			Date changeDate =p.getRevDate();
			try {
				changeDate = new SimpleDateFormat("yyyy-MM-dd").parse(changeDateStr);
				tinfo.setChangeDate(changeDate);
			} catch (Exception e) {
				throw new Exception("变更日格式有误" + changeDateStr);
			}
		}
		String endDateStr = format(ctx, map, "endDate", 0, false, null);
		if (endDateStr != null && !endDateStr.equals("")) {
			Date endDate =p.getRevDate();
			try {
				endDate = new SimpleDateFormat("yyyy-MM-dd").parse(endDateStr);
				tinfo.setEndDate(endDate);
			} catch (Exception e) {
				throw new Exception("到期日格式有误" + startDateStr);
			}
		}
		String contractStatus = format(ctx, map, "contractStatus");
		if (contractStatus.equals("21")) {
			tinfo.setStatus(tenantStatus.sign);
		} else if (contractStatus.equals("31")) {
			tinfo.setStatus(tenantStatus.start);
		} else {
			// yzh:判断状态为15，又是小微合同
			if (isXW && "15".equals(contractStatus)) {
				tinfo.setStatus(tenantStatus.sign);
			}
			// throw new Exception("合同状态有误"+contractStatus);
			if (tinfo.getStatus() == null) {
				throw new Exception("合同状态有误" + contractStatus);
			}
		}
		tinfo.setIsImport(true);
		BigDecimal equipment = new BigDecimal(format(ctx, map, "equipment", 1,false, "0"));
		tinfo.setEuipment(equipment);
		BigDecimal deposit = new BigDecimal(format(ctx, map, "deposit", 1,false, "0"));
		tinfo.setDeposit(deposit);
		BigDecimal initialPayment = new BigDecimal(format(ctx, map,"initialPayment", 1, false, "0"));
		tinfo.setInitialPayment(initialPayment);
		BigDecimal hirePurchase = new BigDecimal(format(ctx, map,"hirePurchase", 1, false, "0"));
		tinfo.setHirePurchase(hirePurchase);
		BigDecimal netfinancing = new BigDecimal(format(ctx, map,"netfinancing", 1, false, "0"));
		tinfo.setNetfinancing(netfinancing);
		BigDecimal charge = new BigDecimal(format(ctx, map, "charge", 1, false,"0"));
		tinfo.setCharge(charge);
		BigDecimal consult = new BigDecimal(format(ctx, map, "consult", 1,false, "0"));
		tinfo.setConsult(consult);
		BigDecimal insuranceLessee = new BigDecimal(format(ctx, map,"insuranceLessee", 1, false, "0"));
		tinfo.setPremiumIn(insuranceLessee);
		BigDecimal insuranceLessor = new BigDecimal(format(ctx, map,"insuranceLessor", 1, false, "0"));
		tinfo.setPremiumOut(insuranceLessor);
		BigDecimal rebate = new BigDecimal(format(ctx, map, "rebate", 1, false,"0"));
		tinfo.setRebate(rebate);
		BigDecimal XIRR = new BigDecimal(format(ctx, map, "XIRR", 1, false, "0"));
		BigDecimal IRR = new BigDecimal(format(ctx, map, "IRR", 1, false, "0"));
		BigDecimal interestRate = new BigDecimal(format(ctx, map,"interestRate", 1, false, "0"));
		String adjustInterestTime = format(ctx, map, "adjustInterestTime", 0,false, null);
		String adjustInterestWay = format(ctx, map, "adjustInterestWay", 0,	false, null);
		if (!isChange) {
			if (_oldData == null) { // 初次录入，两种字段都赋值
				tinfo.setXIRR(XIRR);
				tinfo.setXIRR_ele(XIRR);
				tinfo.setIRR(IRR);
				tinfo.setIRR_ele(IRR);
				tinfo.setInterestRate(interestRate);
				tinfo.setInterestRate_ele(interestRate);
				tinfo.setAdjustInterestTime(adjustInterestTime);
				tinfo.setAdjustInterestWay_ele(adjustInterestTime);
				tinfo.setAdjustInterestWay(adjustInterestWay);
				tinfo.setAdjustInterestWay_ele(adjustInterestWay);
			} else { // 起租或者覆盖更新，只修改ele字段  //2020-02-28 调整为均更新
				tinfo.setXIRR_ele(XIRR);
				tinfo.setIRR_ele(IRR);
				tinfo.setInterestRate_ele(interestRate);
				tinfo.setAdjustInterestWay_ele(adjustInterestTime);
				tinfo.setAdjustInterestWay_ele(adjustInterestWay);
				//2020-02-28
				tinfo.setXIRR(XIRR);
				tinfo.setIRR(IRR);
				tinfo.setInterestRate(interestRate);
				tinfo.setAdjustInterestWay(adjustInterestTime);
				tinfo.setAdjustInterestWay(adjustInterestWay);	
			}
		} else { // 变更
			if (_oldData == null){// 不该有的情况
				tinfo.setXIRR(XIRR);
				tinfo.setXIRR_ele(XIRR);
				tinfo.setIRR(IRR);
				tinfo.setIRR_ele(IRR);
				tinfo.setInterestRate(interestRate);
				tinfo.setInterestRate_ele(interestRate);
				tinfo.setAdjustInterestTime(adjustInterestTime);
				tinfo.setAdjustInterestWay_ele(adjustInterestTime);
				tinfo.setAdjustInterestWay(adjustInterestWay);
				tinfo.setAdjustInterestWay_ele(adjustInterestWay);
			} else {// 变更，前台值需维持旧单据
				// tinfo.setXIRR(otinfo.getXIRR());
				tinfo.setXIRR_ele(XIRR);
				// tinfo.setIRR(otinfo.getIRR());
				tinfo.setIRR_ele(IRR);
				// tinfo.setInterestRate(otinfo.getInterestRate());
				tinfo.setInterestRate_ele(interestRate);
				// tinfo.setAdjustInterestTime(otinfo.getAdjustInterestTime());
				tinfo.setAdjustInterestWay_ele(adjustInterestTime);
				// tinfo.setAdjustInterestWay(otinfo.getAdjustInterestWay());
				tinfo.setAdjustInterestWay_ele(adjustInterestWay);
			}
		}
		BigDecimal otherAmount = new BigDecimal(format(ctx, map, "otherAmount",1, false, "0"));
		tinfo.setOtherAmount(otherAmount);
		BigDecimal otherOut = new BigDecimal(format(ctx, map, "otherOut", 1,false, "0"));
		tinfo.setOtherOut(otherOut);
		String manager = format(ctx, map, "managerId", 0, false, null);
		BigDecimal investment = new BigDecimal(format(ctx, map, "investment",1, false, "0"));
		tinfo.setInvestment(investment);
		String periodType = format(ctx, map, "periodType", 0, false, null);
		tinfo.setPayType(periodType);
		String alsoRentInt = format(ctx, map, "alsoRentInt", 0, false, null);
		// BigDecimal alsoRentInt=new
		// BigDecimal(format(map,"alsoRentInt",1,false,"0"));
		tinfo.setAlsoRentInt(alsoRentInt);
		String bizTypeStr = format(ctx, map, "bizType");
		TenBizTypeInfo bizType = null;
		bizType = EleasingFacadeUtil.getTenBizType(ctx, bizTypeStr);
		tinfo.setTenBizType(bizType);
		if(map.containsKey("province")){
			String province = format(ctx, map, "province",0,false,null);
			tinfo.setProvince(province);
		}
		// 开票信息
		// TODO 未来应该是必填项 slc
		String invType = format(ctx, map, "invType");
		if (invType != null) {
			if (invType.equals("invoicetype1")) {
				tinfo.setInvType(InvoiceTypeEnum.VALUEADDEDTAX);
			} else if (invType.equals("invoicetype2")) {
				tinfo.setInvType(InvoiceTypeEnum.GENERAL);
			}
			// else{
			// throw new Exception("无法识别的发票类型:"+invType);
			// }
		}
		String taxPayerType = format(ctx, map, "taxPayerType", 0, false, null);
		if (taxPayerType != null) {
			if (taxPayerType.equals("tax_level_name.1")) {
				tinfo.setTaxerTyper(TaxpayerTypeEnum.COMMONTAXPAYER);
			} else if (taxPayerType.equals("tax_level_name.2")) {
				tinfo.setTaxerTyper(TaxpayerTypeEnum.SMTAXPAYER);
			} else {
				// slc
				// throw new Exception("无法识别的纳税人类型:"+taxPayerType);
				tinfo.setTaxerTyper(null);
			}
		}
		String isElectronicInvoice = format(ctx, map, "isElectronicInvoice", 0,false, null);
		if (isElectronicInvoice != null && isElectronicInvoice.equals("1")) {
			tinfo.setIsElectronicInvoice(true);
		} else {
			tinfo.setIsElectronicInvoice(false);
		}
		String address = format(ctx, map, "address", 0, false, null);
		tinfo.setAddress(address);
		String taxCoding = format(ctx, map, "taxCoding", 0, false, null);
		tinfo.setTaxCoding(taxCoding);
		String openBank = format(ctx, map, "openBank", 0, false, null);
		tinfo.setOpenBank(openBank);
		String cardBank = format(ctx, map, "cardBank", 0, false, null);
		tinfo.setCardBank(cardBank);
		String telephone = format(ctx, map, "telephone", 0, false, null);
		tinfo.setTelephone(telephone);
		MyLogUtil.write("表头字段封装完成",p.getLogEntityId());
		if (_oldData == null) {
			String contractId = format(ctx, map, "contractId");
			tinfo.setEleasingId(contractId);
		}
		int finishCount = 0;
		TenantContractEntryCollection newEntrys = new TenantContractEntryCollection();
		try {
			// tinfo.getEntrys().clear();
			for (int i = 0; i < rentSeqObject.length; i++) {
				TenantContractEntryInfo tei = new TenantContractEntryInfo();
				String rentSeqEntry = rentSeqObject[i].toString();
				Map<String, String> entryMap = JSONObject.fromObject(rentSeqEntry);
				boolean find = false;
				String planId = format(ctx, entryMap, "planId");
				String issue = format(ctx, entryMap, "issue");
				// 按照planId匹配，找不到直接跳过
				for (int j = 0; j < tinfo.getEntrys().size(); j++) {
					String key = tinfo.getEntrys().get(j).getEleasingId();
					String key2 = tinfo.getEntrys().get(j).getIssue();
					if ((key != null && key.equals(planId))|| (key2 != null && key2.equals(issue))) {
						tei = tinfo.getEntrys().get(j);
						find = true;
						break;
					}
				}
				MyLogUtil.write("租金序列第"+(i+1)+"条，匹配变更前数据完成",p.getLogEntityId());
				tei.setEleasingId(planId);
				// String issue=format(entryMap,"issue");
				tei.setIssue(issue);
				String appDateStr = format(ctx, entryMap, "appDate");
				Date appDate =p.getRevDate();
				try {
					appDate = new SimpleDateFormat("yyyy-MM-dd").parse(appDateStr);
					tei.setAppDate(appDate);
				} catch (Exception e) {
					throw new Exception("应收日期格式有误" + appDateStr);
				}
				BigDecimal appRent = new BigDecimal(format(ctx, entryMap,"appRent", 1, true, "0"));
				tei.setAppRent(appRent);
				BigDecimal appPrincipal = new BigDecimal(format(ctx, entryMap,"appPrincipal", 1, true, "0"));
				tei.setAppPrincipal(appPrincipal);
				BigDecimal appInterest = new BigDecimal(format(ctx, entryMap,"appInterest", 1, true, "0"));
				tei.setAppInterest(appInterest);
				BigDecimal amountAdj = new BigDecimal(format(ctx, entryMap,"amountAdj", 1, false, "0"));
				BigDecimal ratioAdj = new BigDecimal(format(ctx, entryMap,"ratioAdj", 1, false, "0"));
				tei.setAmountAdj(amountAdj);
				tei.setRatioAdj(ratioAdj);
				// if(!find){
				// tinfo.getEntrys().add(tei);
				// }
				newEntrys.add(tei);
				finishCount++;
				MyLogUtil.write("租金序列第"+(i+1)+"条，封装完成",p.getLogEntityId());
			}
		} catch (Exception e) {
			throw new Exception("租金序列第" + (finishCount + 1) + "行明细出错："+ e.getMessage());

		}
		tinfo.getEntrys().clear();
		tinfo.getEntrys().addCollection(newEntrys);
		MyLogUtil.write("封装租金序列完成",p.getLogEntityId());
		finishCount = 0;
		TenantContractAssEntryCollection newAssEntrys = new TenantContractAssEntryCollection();
		try {
			// tinfo.getAssEntrys().clear();
			for (int i = 0; i < revPlanObject.length; i++) {
				TenantContractAssEntryInfo taei = new TenantContractAssEntryInfo();
				String revPlanEntry = revPlanObject[i].toString();
				Map<String, String> entryMap = JSONObject.fromObject(revPlanEntry);
				String planId = format(ctx, entryMap, "planId");
				boolean find = false;
				// 按照planId匹配，找不到直接跳过
				for (int j = 0; j < tinfo.getAssEntrys().size(); j++) {
					String key = tinfo.getAssEntrys().get(j).getEleasingId();
					if (key != null && key.equals(planId)) {
						taei = tinfo.getAssEntrys().get(j);
						find = true;
						break;
					}
				}
				taei.setEleasingId(planId);
				String feeType = format(ctx, entryMap, "feeType");
				if(RefFeeTypeUtil.isEnableRefFeeType(ctx)) {
					String refFeeTypeName = RefFeeTypeUtil.getFeeTypeNameByNumber(ctx, feeType);
					if(refFeeTypeName != null) {
                        tinfo.setRefFeeType(refFeeTypeName);
					}
				}
				String payTypeStr = "";
				String payType = format(ctx, entryMap, "payType");
				if (payType.equals("pay_type_in")) {
					payTypeStr = "收款";
					// taei.setPayWay(RevDirectionEnum.PROCEEDS);
				} else if (payType.equals("pay_type_out")) {
					payTypeStr = "付款";
					// taei.setPayWay(RevDirectionEnum.PAYMENT);
				} else {
					throw new Exception(MyMsg.payWay_find_error(payType));
				}
				MoneyTypeInfo mi =  EleasingFacadeUtil.getCostType(ctx, feeType, payTypeStr, true);
				taei.setCostType(mi.getCostType());
				taei.setBeginEnd(mi.getBeforeOrAfter());
				taei.setPayWay(mi.getPayWay());
				MyLogUtil.write("资金序列第"+(i+1)+"条，基本字段赋值结束",p.getLogEntityId());
				String revObjectId = format(ctx, entryMap, "revObjectId", 0,false, null);
				String revObjectName = format(ctx, entryMap, "revObjectName",0, false, null);
				if (revObjectId != null && !revObjectId.equals("")) {
					SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx,revObjectId, revObjectName, 1, false,p.getLogEntityId());
					EleasingFacadeUtil.sysBasedata(ctx, revObjectId, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
					taei.setRevObject(si);
				}
				MyLogUtil.write("资金序列第"+(i+1)+"条，客商同步完成",p.getLogEntityId());
				String planDateStr = format(ctx, entryMap, "planDate");
				Date planDate =p.getRevDate();
				try {
					planDate = new SimpleDateFormat("yyyy-MM-dd").parse(planDateStr);
					taei.setPlanDate(planDate);
				} catch (Exception e) {
					throw new Exception("计划日期格式有误" + planDateStr);
				}
				BigDecimal amount = new BigDecimal(format(ctx, entryMap,"amount", 1, true, "0"));
				taei.setTaxAmount(amount);
				// if(!find){
				// tinfo.getAssEntrys().add(taei);
				// }
				newAssEntrys.add(taei);
				finishCount++;
			}
		} catch (Exception e) {
			if (e instanceof BaseDataNoFoundException) {
				throw new BaseDataNoFoundException("资金计划第" + (finishCount + 1)+ "行明细出错：" + e.getMessage());
			} else {
				throw new Exception("资金计划第" + (finishCount + 1) + "行明细出错："+ e.getMessage());
			}
		}
		tinfo.getAssEntrys().clear();
		tinfo.getAssEntrys().addCollection(newAssEntrys);
		MyLogUtil.write("封装资金序列完成",p.getLogEntityId());
		// 封装结束
		//补充，判定isChange与isStart，很重要，会影响save的逻辑
		String detailInfo="未判断合同详情";
		boolean isStart=false;
		if (_oldData != null) {
			if (isChange) {
				//tinfo.put("isChange", true);
				detailInfo=MyMsg.contract_old_change;
			} else if (changeType.equals("1")) {
				//tinfo.put("isStart", true);
				isStart=true;
				detailInfo=MyMsg.contract_old_start;
			}else{
				// 其他情况是覆盖新增，直接调用save处理可以
				detailInfo=MyMsg.contract_old_update;
			}
		}else {
			// isStart即为起租
			// 变更管理里会自行判断是新增起租还是现有单据起租，tinfoid为空的情况下是新增起租，接口中理论上不会出现，但是还是保险处理一下
			// 已经确认这种情况会出现
			if (tinfo.getStatus().equals(tenantStatus.start)) {
				//tinfo.put("isStart", true);
				isStart=true;
				detailInfo=MyMsg.contract_new_start;
			}else{
				detailInfo=MyMsg.contract_new_sign;
			}
		}
		try {
			tinfo.getAssEntrys().sort("costType");
			MyLogUtil.write("开始调用合同方法，isChange:"+isChange+"|isStart:"+isStart,p.getLogEntityId());
			IObjectPK pk =null;
			if(isStart){  //起租
		     pk = TenantContractFactory.getLocalInstance(ctx).start(tinfo,p.getLogEntityId());
			}
			else if(isChange){  //变更
				 pk = TenantContractFactory.getLocalInstance(ctx).change(tinfo,ContractChangeTypeEnum.change,p.getLogEntityId());	
			}
			else {  //新增同步
				 pk = TenantContractFactory.getLocalInstance(ctx).sysContract(tinfo,p.getLogEntityId());	
			}
			//save有逻辑，如果是起租或者变更，pk返回值是变更单ID		
			
			if(!isChange&&!isStart&&pk==null){
				throw new Exception("保存失败，该合同既不是起租也是不是变更，但是无法获取保存的ID");
			}
			Map<String,String> rs=new HashMap<String,String>();
			rs.put("id",pk.toString());
			rs.put("eid", tinfo.getEleasingId());
			rs.put("detail",detailInfo);
			return rs;
		} catch (Exception e) {
			throw new Exception("生成租赁合同失败:" + e.getMessage());
		}

	}

	
	
	//合同状态变更逻辑处理
	public static  String dealContractState(Context ctx,Map<String, String> map)throws Exception{
		String id="";
		String eleasingId = format(ctx, map, "contractId");
		String contractNumber = format(ctx, map, "contractNumber", 0,false, null);
		String bizDate = format(ctx, map, "bizDate");
		String contractStatus = format(ctx, map, "contractStatus");
		String handlerId = format(ctx, map, "handlerId", 0, false, null);
		String handlerName = format(ctx, map, "handlerName", 0, false, null);
		String remark = format(ctx, map, "remark");
		String sourceSys = format(ctx, map, "sourceSys");
		String oql = "where isLast=1 and eleasingId='" + eleasingId+ "' and sourceSys = '" + sourceSys + "'";
		TenantContractCollection tc = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection(oql);
		if (tc.size() <= 0) {
			throw new Exception("找不到来源" + sourceSys + "的eleasingID为" + eleasingId + "的租赁合同");
		} else {
			TenantContractInfo tinfo = tc.get(0);
			id=tinfo.getId().toString();
			// yzh判断合同是否已结束(20191115)
			if (tenantStatus.end.equals(tc.get(0).getStatus())) {
				throw new Exception("该合同已经结束，不能在进行合同状态变更!");
			}
			if (contractStatus.equals("102")) {
				tinfo.setStatus(tenantStatus.stop);
			} else if (contractStatus.equals("103")) {
				tinfo.setStatus(tenantStatus.end);
			} else {
				// throw new Exception ("无法识别的合同变更状态:"+contractStatus);
			}
			SelectorItemCollection sc = new SelectorItemCollection();
			sc.add("status");
			TenantContractFactory.getLocalInstance(ctx).updatePartial(tinfo, sc);
			return id;
		}
	}
}
