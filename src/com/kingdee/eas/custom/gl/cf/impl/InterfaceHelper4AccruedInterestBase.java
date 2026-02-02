package com.kingdee.eas.custom.gl.cf.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.BankInfo;
import com.kingdee.eas.basedata.assistant.CurrencyInfo;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.AccruedInterestInfo;
import com.kingdee.eas.custom.gl.cf.DataSouceEnum;
import com.kingdee.eas.custom.gl.cf.LoanTypeEnum;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindInfo;
import com.kingdee.eas.custom.gl.cf.utils.WebServiceBaseHelper;

public class InterfaceHelper4AccruedInterestBase extends WebServiceBaseHelper {
	
	protected AccruedInterestInfo genBill(Context ctx, JSONObject jsonObj) throws EASBizException, BOSException{
		checkContractNum(ctx, jsonObj);
		checkSupplier4TK(ctx, jsonObj);
		AccruedInterestInfo info = new AccruedInterestInfo();
		info.setContractNum(jsonObj.getString("contractNum"));
		
		info.setIsSameIndustry(getYesOrNoEnum(ctx, jsonObj.getString("isSameIndustry")));
		info.setIsPledge(getYesOrNoEnum(ctx, jsonObj.getString("isPledge")));
		info.setIsBail(getYesOrNoEnum(ctx, jsonObj.getString("isBail")));
		info.setIsAccrue(getYesOrNoEnum(ctx, jsonObj.getString("isAccrue")));
		
		String loanType = jsonObj.getString("loanType");
		LoanTypeEnum loanTypeEnums = (LoanTypeEnum) getStringEnum(LoanTypeEnum.class, loanType);
		info.setLoanType(loanTypeEnums);
		
		String loanKindNum = jsonObj.getString("loanKind");
		LoanKindInfo loanKind = new LoanKindInfo();
		loanKind = (LoanKindInfo) getOnlyObjectByNumber(ctx, loanKindNum, loanKind.getBOSType());
		info.setLoanKind(loanKind.getName());
		
		info.setMonth(jsonObj.getString("month"));

		String bankStr = jsonObj.getString("bank");
		BankInfo bankInfo = new BankInfo();
		bankInfo = (BankInfo) getOnlyObjectByName(ctx, bankStr, bankInfo.getBOSType());
		info.setBank(bankInfo);
		String currencyStr = jsonObj.getString("currency");
		CurrencyInfo currencyInfo = new CurrencyInfo();
		currencyInfo = (CurrencyInfo) getOnlyObjectByName(ctx, currencyStr, currencyInfo.getBOSType());
		info.setCurrency(currencyInfo);
		
		info.setLendingRate(getBigDecimalValueByData(ctx, jsonObj.getString("lendingRate")));
		info.setLeftCapital(getBigDecimalValueByData(ctx, jsonObj.getString("leftCapital")));
		info.setDays(getBigDecimalValueByData(ctx, jsonObj.getString("days")));
		info.setRate(getBigDecimalValueByData(ctx, jsonObj.getString("rate")));
		info.setSectionRate(getBigDecimalValueByData(ctx, jsonObj.getString("sectionRate")));
		info.setSectionCapital(getBigDecimalValueByData(ctx, jsonObj.getString("sectionCapital")));
		info.setSectionTax(getBigDecimalValueByData(ctx, jsonObj.getString("sectionTax")));
		info.setRateAdjust(getBigDecimalValueByData(ctx, jsonObj.getString("rateAdjust")));
		info.setCapitalAdjust(getBigDecimalValueByData(ctx, jsonObj.getString("capitalAdjust")));
		info.setTaxAdjust(getBigDecimalValueByData(ctx, jsonObj.getString("taxAdjust")));

		info.setLendingLimit(getBigDecimalValueByData(ctx, jsonObj.getString("lendingLimit")));
		
		info.setStartDate(getDateValueByData(ctx, jsonObj.getString("startDate")));
		info.setEndDate(getDateValueByData(ctx, jsonObj.getString("endDate")));
		
		info.setSourceBillId(jsonObj.getString("sourceBillID"));
		
		String companyStr = jsonObj.getString("company");
		CompanyOrgUnitInfo companyInfo = new CompanyOrgUnitInfo();
		companyInfo = (CompanyOrgUnitInfo) getOnlyObjectByName(ctx, companyStr, companyInfo.getBOSType());
		info.setCompany(companyInfo);
		
		String periodStr = jsonObj.getString("period");
		Date periodDate = getDateValueByData(ctx, periodStr);
		info.setPeriodDate(periodDate);
		
		PeriodInfo periodInfo = parseObject2Period(ctx, periodStr);
		info.setPeriod(periodInfo);
		info.put("prefix", "YJKJ");
//		info.setNumber("YJKJ" + getCurrentTimeStamp(ctx));
		info.setDataSouce(DataSouceEnum.INTERFACE);
		info.setId(BOSUuid.create(info.getBOSType()));
		return info;
	}
	@Override
	public Map<String, String> getRequiredFieldMap() {
		// TODO Auto-generated method stub
		Map<String, String> requiredFieldMap = new HashMap<String, String>();
		requiredFieldMap.put("contractNum", "贷款合同编号");
		requiredFieldMap.put("isSameIndustry", "是否同业");
		requiredFieldMap.put("isPledge", "是否质押");
		requiredFieldMap.put("isBail", "是否担保");
		requiredFieldMap.put("sourceBillID", "资金系统单据ID");
		requiredFieldMap.put("month", "计息月份");
		requiredFieldMap.put("bank", "提款银行");
		requiredFieldMap.put("currency", "币种");
		requiredFieldMap.put("lendingRate", "贷款利率");
		requiredFieldMap.put("lendingLimit", "贷款期限");
		requiredFieldMap.put("leftCapital", "剩余本金");
		requiredFieldMap.put("startDate", "计息起始日");
		requiredFieldMap.put("endDate", "计息截止日");
		requiredFieldMap.put("days", "计息天数");
		requiredFieldMap.put("rate", "计息利率");
		requiredFieldMap.put("sectionRate", "分段会计利息");
		requiredFieldMap.put("sectionCapital", "分段成本");
		requiredFieldMap.put("sectionTax", "分段税额");
		requiredFieldMap.put("rateAdjust", "应计会计利息调整");
		requiredFieldMap.put("capitalAdjust", "成本调整");
		requiredFieldMap.put("taxAdjust", "税额调整");
		requiredFieldMap.put("isAccrue", "是否计提");
		requiredFieldMap.put("company", "公司");
		requiredFieldMap.put("period", "期间");
		requiredFieldMap.put("loanType", "借款类型");
		requiredFieldMap.put("loanKind", "借款品种");
		return requiredFieldMap;
	}

}
