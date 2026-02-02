package com.kingdee.eas.custom.gl.cf.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.UserFactory;
import com.kingdee.eas.basedata.assistant.AccountBankInfo;
import com.kingdee.eas.basedata.assistant.BankInfo;
import com.kingdee.eas.basedata.assistant.CurrencyInfo;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.DataSouceEnum;
import com.kingdee.eas.custom.gl.cf.LoanTypeEnum;
import com.kingdee.eas.custom.gl.cf.SingleBankChangeFactory;
import com.kingdee.eas.custom.gl.cf.SingleBankChangeInfo;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindInfo;
import com.kingdee.eas.custom.gl.cf.utils.WebServiceBaseHelper;

/**
 * 单体银行提款申请单的接口处理类
 * @author Jer
 *
 */
public class InterfaceHelper4SingleBankChange extends WebServiceBaseHelper{

	
	public String singleBankChange(Context ctx, String eleasingCode,
			String jsonStr) {
		String msg = null;
		try {
			singleBankChangeEAS(ctx, eleasingCode, jsonStr);
		} catch (Exception e) {
			msg = e.getMessage();
			e.printStackTrace();
		}
		return msg;
	}

	private void singleBankChangeEAS(Context ctx, String eleasingCode,
			String jsonStr) throws EASBizException, BOSException {
		//初始化json报文
		JSONObject jsonObj = initJsonStr(ctx, eleasingCode, jsonStr);
		//落库
		SingleBankChangeInfo info = genBill(ctx, jsonObj);
		IObjectPK pk = SingleBankChangeFactory.getLocalInstance(ctx).addnew(info);
		bindEleasingCodeAndBizPk(ctx, eleasingCode, pk);
	}

	private SingleBankChangeInfo genBill(Context ctx, JSONObject jsonObj) throws EASBizException, BOSException{
//		checkSupplier4TK(ctx, jsonObj);
//		checkContractNum(ctx, jsonObj);
		SingleBankChangeInfo info = new SingleBankChangeInfo();
		info.setContractNum(jsonObj.getString("contractNum"));

		info.setAmount(getBigDecimalValueByData(ctx, jsonObj.get("amount")));
		
		info.setIsSameIndustry(getYesOrNoEnum(ctx, jsonObj.getString("isSameIndustry")));
		info.setIsPledge(getYesOrNoEnum(ctx, jsonObj.getString("isPledge")));
		info.setIsBail(getYesOrNoEnum(ctx, jsonObj.getString("isBail")));
		
		info.setIsSameIndustryOld(getYesOrNoEnum(ctx, jsonObj.getString("isSameIndustryOld")));
		info.setIsPledgeOld(getYesOrNoEnum(ctx, jsonObj.getString("isPledgeOld")));
		info.setIsBailOld(getYesOrNoEnum(ctx, jsonObj.getString("isBailOld")));
		
		YesOrNoEnum yesOrNoEnum = getYesOrNoEnum(ctx, jsonObj.getString("isAccrue"));
		info.setIsAccrue(yesOrNoEnum);
		
		String bankName = jsonObj.getString("bank");
		BankInfo bankInfo = new BankInfo();
		bankInfo = (BankInfo) getOnlyObjectByName(ctx, bankName, bankInfo.getBOSType());
		info.setBank(bankInfo);
		
		String currencyName = jsonObj.getString("currency");
		CurrencyInfo currencyInfo = new CurrencyInfo();
		currencyInfo = (CurrencyInfo) getOnlyObjectByName(ctx, currencyName, currencyInfo.getBOSType());
		info.setCurrency(currencyInfo);
		
		String loanType = jsonObj.getString("loanType");
		LoanTypeEnum loanTypeEnums = (LoanTypeEnum) getStringEnum(LoanTypeEnum.class, loanType);
		info.setLoanType(loanTypeEnums);
		loanType = jsonObj.getString("loanTypeOld");
		loanTypeEnums = (LoanTypeEnum) getStringEnum(LoanTypeEnum.class, loanType);
		info.setLoanTypeOld(loanTypeEnums);
		
		String loanKindNum = jsonObj.getString("loanKind");
		LoanKindInfo loanKind = new LoanKindInfo();
		loanKind = (LoanKindInfo) getOnlyObjectByNumber(ctx, loanKindNum, loanKind.getBOSType());
		info.setLoanKind(loanKind.getName());
		
		String accountNum = jsonObj.getString("accountNum");
		info.setAccountNum(accountNum);
		
		String accountName = jsonObj.getString("account");
		AccountBankInfo accountInfo = new AccountBankInfo();
		accountInfo = (AccountBankInfo) getOnlyObjectByCustomField(ctx, "bankAccountNumber", accountNum, accountInfo.getBOSType());
		info.setAccount(accountInfo);
//		
		
		
		info.setLoanNum(jsonObj.getString("loanNum"));
		info.setLoanAmount(getBigDecimalValueByData(ctx, jsonObj.get("loanAmount")));
		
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
		
		info.put("prefix", "DTBG");
//		info.setNumber("DTYH" + getCurrentTimeStamp(ctx));
		
		info.setDataSouce(DataSouceEnum.INTERFACE);
		info.setCreator(UserFactory.getLocalInstance(ctx).getUserByID(ctx.getCaller()));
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
		requiredFieldMap.put("bank", "提款银行");
		requiredFieldMap.put("currency", "币种");
		requiredFieldMap.put("amount", "贷款金额");
		requiredFieldMap.put("loanType", "借款类型");
		requiredFieldMap.put("loanKind", "借款品种");
		requiredFieldMap.put("account", "提款账户");
		requiredFieldMap.put("accountNum", "提款账号");
		requiredFieldMap.put("isAccrue", "是否计提");
		requiredFieldMap.put("loanAmount", "授信总额度");
		requiredFieldMap.put("sourceBillID", "资金系统单据ID");
		requiredFieldMap.put("company", "公司");
		requiredFieldMap.put("period", "期间");
		requiredFieldMap.put("loanNum", "授信编号");
		requiredFieldMap.put("isSameIndustryOld", "是否同业(变更前)");
		requiredFieldMap.put("isPledgeOld", "是否质押(变更前)");
		requiredFieldMap.put("isBailOld", "是否担保(变更前)");
		requiredFieldMap.put("loanTypeOld", "借款类型(变更前)");
		return requiredFieldMap;
	}
}
