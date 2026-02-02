package com.kingdee.eas.custom.gl.cf.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.AccountBankInfo;
import com.kingdee.eas.basedata.assistant.BankInfo;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.DataSouceEnum;
import com.kingdee.eas.custom.gl.cf.LoanTypeEnum;
import com.kingdee.eas.custom.gl.cf.QuotaLimitInfo;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindInfo;
import com.kingdee.eas.custom.gl.cf.utils.WebServiceBaseHelper;

public class InterfaceHelper4QuotaLimitBase extends WebServiceBaseHelper{
	
	protected QuotaLimitInfo genBill(Context ctx, JSONObject jsonObj) throws EASBizException, BOSException{
		checkContractNum(ctx, jsonObj);
		checkSupplier4TK(ctx, jsonObj);
		QuotaLimitInfo info = new QuotaLimitInfo();
		info.setContractNum(jsonObj.getString("contractNum"));
		
		info.setIsSameIndustry(getYesOrNoEnum(ctx, jsonObj.getString("isSameIndustry")));
		info.setIsPledge(getYesOrNoEnum(ctx, jsonObj.getString("isPledge")));
		info.setIsBail(getYesOrNoEnum(ctx, jsonObj.getString("isBail")));
		
		String loanType = jsonObj.getString("loanType");
		LoanTypeEnum loanTypeEnums = (LoanTypeEnum) getStringEnum(LoanTypeEnum.class, loanType);
		info.setLoanType(loanTypeEnums);
		
		String loanKindNum = jsonObj.getString("loanKind");
		LoanKindInfo loanKind = new LoanKindInfo();
		loanKind = (LoanKindInfo) getOnlyObjectByNumber(ctx, loanKindNum, loanKind.getBOSType());
		info.setLoanKind(loanKind.getName());
		
		BankInfo bankInfo = new BankInfo();
		bankInfo = (BankInfo) getOnlyObjectByName(ctx, jsonObj.getString("bank"), bankInfo.getBOSType());
		info.setBank(bankInfo);
		
		info.setPlanedPayDate(getDateValueByData(ctx, jsonObj.getString("planedPayDate")));
		
		String accountNumRI = jsonObj.getString("accountNumRI");
		AccountBankInfo accountRIInfo = new AccountBankInfo();
//		accountRIInfo = (AccountBankInfo) getOnlyObjectByCustomField(ctx, "bankAccountNumber", accountNumRI, accountRIInfo.getBOSType());
//		info.setAccountRI(accountRIInfo);
		
		IObjectCollection objectCollection1 = getCollectionByCustomerField(ctx, "bankAccountNumber", accountNumRI, accountRIInfo.getBOSType());
		if (objectCollection1 != null && objectCollection1.size() > 0) {
			accountRIInfo = (AccountBankInfo) objectCollection1.getObject(0);
			info.setAccountRI(accountRIInfo);
		}
		
		info.setAccountNumRI(accountNumRI);
		
		BankInfo bankRIInfo = new BankInfo();
//		bankRIInfo = (BankInfo) getOnlyObjectByName(ctx, jsonObj.getString("bankRI"), bankRIInfo.getBOSType());
		String bankRITxt = jsonObj.getString("bankRI");
		info.setBankRITxt(bankRITxt);
		IObjectCollection objectCollection = getCollectionByName(ctx, bankRITxt, bankRIInfo.getBOSType());
		if (objectCollection != null && objectCollection.size() > 0) {
			bankRIInfo = (BankInfo) objectCollection.getObject(0);
			info.setBankRI(bankRIInfo);
		}
		
		
		
		info.setActPayDate(getDateValueByData(ctx, jsonObj.getString("actPayDate")));
		info.setActAmountRI(getBigDecimalValueByData(ctx, jsonObj.getString("actAmountRI")));
		info.setTaxLimit(getBigDecimalValueByData(ctx, jsonObj.getString("taxLimit")));
		info.setRate(getBigDecimalValueByData(ctx, jsonObj.getString("rate")));
		
		info.setBizDate(getDateValueByData(ctx, jsonObj.getString("bizDate")));
		
		info.setIsAccrue(getYesOrNoEnum(ctx, jsonObj.getString("isAccrue")));
		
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
		info.put("prefix", "KEB");
//		info.setNumber("KEB" + getCurrentTimeStamp(ctx));
		info.setDataSouce(DataSouceEnum.INTERFACE);
		info.setId(BOSUuid.create(info.getBOSType()));
		return info;
	}
	
	@Override
	public Map<String, String> getRequiredFieldMap() {
		// TODO Auto-generated method stub
		Map<String, String> requiredFieldMap = new HashMap<String, String>();
		requiredFieldMap = new HashMap<String, String>();
		requiredFieldMap.put("contractNum", "贷款合同编号");
		requiredFieldMap.put("isSameIndustry", "是否同业");
		requiredFieldMap.put("isPledge", "是否质押");
		requiredFieldMap.put("isBail", "是否担保");
		requiredFieldMap.put("bank", "资金合作方");
		requiredFieldMap.put("planedPayDate", "计划还款日期");
		requiredFieldMap.put("accountRI", "付息账户");
		requiredFieldMap.put("accountNumRI", "付息账号");
		requiredFieldMap.put("bankRI", "付息银行");
		requiredFieldMap.put("actPayDate", "实际还款日期");
		requiredFieldMap.put("actAmountRI", "实际付息金额");
		requiredFieldMap.put("taxLimit", "应扣税额");
		requiredFieldMap.put("rate", "税率");
		requiredFieldMap.put("bizDate", "账期");
		requiredFieldMap.put("isAccrue", "是否计提");
		requiredFieldMap.put("sourceBillID", "资金系统单据ID");
		requiredFieldMap.put("company", "公司");
		requiredFieldMap.put("period", "期间");
		requiredFieldMap.put("loanType", "借款类型");
		requiredFieldMap.put("loanKind", "借款品种");
		return requiredFieldMap;
	}

}
