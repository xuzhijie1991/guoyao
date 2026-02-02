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
import com.kingdee.eas.custom.gl.cf.PayTypeEnum;
import com.kingdee.eas.custom.gl.cf.RepayCapitalAndInterestInfo;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindInfo;
import com.kingdee.eas.custom.gl.cf.utils.WebServiceBaseHelper;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class InterfaceHelper4RepayCapitalAndInterestBase extends
		WebServiceBaseHelper {

	protected RepayCapitalAndInterestInfo genBill(Context ctx, JSONObject jsonObj)
			throws EASBizException, BOSException {
		checkContractNum(ctx, jsonObj);
		checkSupplier4TK(ctx, jsonObj);
		RepayCapitalAndInterestInfo info = new RepayCapitalAndInterestInfo();
		info.setContractNum(jsonObj.getString("contractNum"));

		info.setIsSameIndustry(getYesOrNoEnum(ctx, jsonObj
				.getString("isSameIndustry")));
		info.setIsPledge(getYesOrNoEnum(ctx, jsonObj.getString("isPledge")));
		info.setIsBail(getYesOrNoEnum(ctx, jsonObj.getString("isBail")));

		String payType = jsonObj.getString("payType");
		PayTypeEnum payTypeEnums = (PayTypeEnum) getStringEnum(
				PayTypeEnum.class, payType);
		info.setPayType(payTypeEnums);
		info
				.setIsRedFlush(getYesOrNoEnum(ctx, jsonObj
						.getString("isRedFlush")));
		String loanType = jsonObj.getString("loanType");
		LoanTypeEnum loanTypeEnums = (LoanTypeEnum) getStringEnum(
				LoanTypeEnum.class, loanType);
		info.setLoanType(loanTypeEnums);
		
		String loanKindNum = jsonObj.getString("loanKind");
		LoanKindInfo loanKind = new LoanKindInfo();
		loanKind = (LoanKindInfo) getOnlyObjectByNumber(ctx, loanKindNum, loanKind.getBOSType());
		info.setLoanKind(loanKind.getName());
		
		String bankName = jsonObj.getString("bank");
		BankInfo bankInfo = new BankInfo();
		bankInfo = (BankInfo) getOnlyObjectByName(ctx, bankName, bankInfo
				.getBOSType());
		info.setBank(bankInfo);

		String actAmountRCStr = jsonObj.getString("actAmountRC");
		String actAmountRIStr = jsonObj.getString("actAmountRI");

		if (payTypeEnums.equals(PayTypeEnum.PAYCAP)) {
			//还本
			String accountRCStr = jsonObj.getString("accountRC");
			String accountNumRCStr = jsonObj.getString("accountNumRC");
			String bankRCStr = jsonObj.getString("bankRC");
			if (StringUtils.isEmpty(accountRCStr)
					|| StringUtils.isEmpty(accountNumRCStr)
					|| StringUtils.isEmpty(bankRCStr)) {
				throw new EASBizException(
						new NumericExceptionSubItem("",
								"请完善报文中的还本账户(accountRC)，还本账号(accountNumRC)和还本银行(bankRC)信息。"));
			}
			AccountBankInfo accountRCInfo = new AccountBankInfo();
			accountRCInfo = (AccountBankInfo) getOnlyObjectByCustomField(ctx,
					"bankAccountNumber", accountNumRCStr, accountRCInfo
							.getBOSType());
			info.setAccountRC(accountRCInfo);

			info.setAccountNumRC(accountNumRCStr);

			info.setBankRCTxt(bankRCStr);
			BankInfo bankRCInfo = new BankInfo();
			IObjectCollection objectCollection = getCollectionByName(ctx, bankRCStr, bankRCInfo.getBOSType());
			if (objectCollection != null && objectCollection.size() > 0) {
				bankRCInfo = (BankInfo) objectCollection.getObject(0);
				info.setBankRC(bankRCInfo);
			}
			
			

			info.setActAmountRC(getBigDecimalValueByData(ctx, actAmountRCStr));
		} else if (payTypeEnums.equals(PayTypeEnum.PAYINT)) {
			//付息
			String accountRIStr = jsonObj.getString("accountRI");
			String accountNumRIStr = jsonObj.getString("accountNumRI");
			String bankRIStr = jsonObj.getString("bankRI");
			if (StringUtils.isEmpty(accountRIStr)
					|| StringUtils.isEmpty(accountNumRIStr)
					|| StringUtils.isEmpty(bankRIStr)) {
				throw new EASBizException(
						new NumericExceptionSubItem("",
								"请完善报文中的付息账户(accountRI)，付息账号(accountNumRI)和付息银行(bankRI)信息。"));
			}
			AccountBankInfo accountRIInfo = new AccountBankInfo();
			accountRIInfo = (AccountBankInfo) getOnlyObjectByCustomField(ctx,
					"bankAccountNumber", accountNumRIStr, accountRIInfo
							.getBOSType());
			info.setAccountRI(accountRIInfo);

			info.setAccountNumRI(accountNumRIStr);

			info.setBankRITxt(bankRIStr);
			BankInfo bankRIInfo = new BankInfo();
			
			IObjectCollection objectCollection = getCollectionByName(ctx, bankRIStr, bankRIInfo.getBOSType());
			if (objectCollection != null && objectCollection.size() > 0) {
				bankRIInfo = (BankInfo) getOnlyObjectByName(ctx, bankRIStr,
						bankRIInfo.getBOSType());
				info.setBankRI(bankRIInfo);
			}
			info.setActAmountRI(getBigDecimalValueByData(ctx, actAmountRIStr));
		}
		
//		if (StringUtils.isEmpty(actAmountRCStr)
//				&& StringUtils.isEmpty(actAmountRIStr)) {
//			// 如果付息和还本都为空，则抛出异常
//			throw new EASBizException(new NumericExceptionSubItem("",
//					"报文中实际付息金额(actAmountRI)和实际还本金额(actAmountRC)必须存在一项有值！"));
//		}
//
//		if (!StringUtils.isEmpty(actAmountRCStr)) {
//			// 实际还本金额
//			
//		}
//		if (!StringUtils.isEmpty(actAmountRIStr)) {
//			// 实际付息金额
//			
//		}

		info.setSourceBillId(jsonObj.getString("sourceBillID"));
		String companyStr = jsonObj.getString("company");
		CompanyOrgUnitInfo companyInfo = new CompanyOrgUnitInfo();
		companyInfo = (CompanyOrgUnitInfo) getOnlyObjectByName(ctx, companyStr,
				companyInfo.getBOSType());
		info.setCompany(companyInfo);

		String periodStr = jsonObj.getString("period");
		Date periodDate = getDateValueByData(ctx, periodStr);
		info.setPeriodDate(periodDate);

		PeriodInfo periodInfo = parseObject2Period(ctx, periodStr);
		info.setPeriod(periodInfo);
		info.put("prefix", "HBFX");
		// info.setNumber("HBFX" + getCurrentTimeStamp(ctx));
		info.setDataSouce(DataSouceEnum.INTERFACE);
		info.setId(BOSUuid.create(info.getBOSType()));
		return info;
	}

	@Override
	public Map<String, String> getRequiredFieldMap() {
		Map<String, String> requiredFieldMap = new HashMap<String, String>();
		requiredFieldMap = new HashMap<String, String>();
		requiredFieldMap.put("contractNum", "贷款合同编号");
		requiredFieldMap.put("isSameIndustry", "是否同业");
		requiredFieldMap.put("isPledge", "是否质押");
		requiredFieldMap.put("isBail", "是否担保");
		requiredFieldMap.put("sourceBillID", "资金系统单据ID");
		requiredFieldMap.put("company", "公司");
		requiredFieldMap.put("period", "期间");
		requiredFieldMap.put("bank", "提款银行");
		requiredFieldMap.put("loanType", "借款类型");
		requiredFieldMap.put("isRedFlush", "是否红冲");
		requiredFieldMap.put("payType", "付款类型");
		requiredFieldMap.put("loanKind", "借款品种");
		return requiredFieldMap;
	}
}
