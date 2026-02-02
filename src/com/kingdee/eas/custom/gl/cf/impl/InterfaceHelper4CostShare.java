package com.kingdee.eas.custom.gl.cf.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.BankInfo;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.AccruedInterestFactory;
import com.kingdee.eas.custom.gl.cf.CostShareFactory;
import com.kingdee.eas.custom.gl.cf.CostShareInfo;
import com.kingdee.eas.custom.gl.cf.DataSouceEnum;
import com.kingdee.eas.custom.gl.cf.LoanTypeEnum;
import com.kingdee.eas.custom.gl.cf.utils.WebServiceBaseHelper;

/**
 * 费用分摊接口处理类
 * 
 * @author Jer
 * 
 */
public class InterfaceHelper4CostShare extends WebServiceBaseHelper {

	public String costShare(Context ctx, String eleasingCode, String jsonStr) {
		String msg = null;
		try {
			costShareEAS(ctx, eleasingCode, jsonStr);
		} catch (Exception e) {
			msg = e.getMessage();
			e.printStackTrace();
		}
		return msg;
	}

	private void costShareEAS(Context ctx, String eleasingCode, String jsonStr)
			throws EASBizException, BOSException {
		// 初始化json报文
		JSONObject jsonObj = initJsonStr(ctx, eleasingCode, jsonStr);
		// 落库
		CostShareInfo info = genBill(ctx, jsonObj);
		IObjectPK pk = CostShareFactory.getLocalInstance(ctx).addnew(info);
		bindEleasingCodeAndBizPk(ctx, eleasingCode, pk);
	}

	private CostShareInfo genBill(Context ctx, JSONObject jsonObj)
			throws EASBizException, BOSException {
		checkSupplier4FT(ctx, jsonObj);
		checkContractNum(ctx, jsonObj);
		CostShareInfo info = new CostShareInfo();
		info.setContractNum(jsonObj.getString("contractNum"));
		info.setExpenseType(jsonObj.getString("expenseType"));
		info.setAmortMonth(jsonObj.getString("amortMonth"));

		info.setIsSameIndustry(getYesOrNoEnum(ctx, jsonObj
				.getString("isSameIndustry")));
		info.setIsPledge(getYesOrNoEnum(ctx, jsonObj.getString("isPledge")));
		info.setIsBail(getYesOrNoEnum(ctx, jsonObj.getString("isBail")));
		info.setIsAmort(getYesOrNoEnum(ctx, jsonObj.getString("isAmort")));

		String loanType = jsonObj.getString("loanType");
		LoanTypeEnum loanTypeEnums = (LoanTypeEnum) getStringEnum(
				LoanTypeEnum.class, loanType);
		info.setLoanType(loanTypeEnums);

		String bankStr = jsonObj.getString("bank");
		BankInfo bankInfo = new BankInfo();
		bankInfo = (BankInfo) getOnlyObjectByName(ctx, bankStr, bankInfo
				.getBOSType());
		info.setBank(bankInfo);

		info.setStartDate(getDateValueByData(ctx, jsonObj
				.getString("startDate")));
		info.setEndDate(getDateValueByData(ctx, jsonObj.getString("endDate")));
		info.setPlanedRecDate(getDateValueByData(ctx, jsonObj
				.getString("planedRecDate")));
		info.setActPayDate(getDateValueByData(ctx, jsonObj
				.getString("actPayDate")));

		info.setPlanedPayAmount(getBigDecimalValueByData(ctx, jsonObj
				.getString("planedPayAmount")));
		info.setActPayAmount(getBigDecimalValueByData(ctx, jsonObj
				.getString("actPayAmount")));
		info.setAmortAmount(getBigDecimalValueByData(ctx, jsonObj
				.getString("amortAmount")));

		info.setAmortTotalCount(getIntValueByData(ctx, jsonObj
				.getString("amortTotalCount")));
		info.setAmortedCount(getIntValueByData(ctx, jsonObj
				.getString("amortedCount")));
		info.setAmortLeftCount(getIntValueByData(ctx, jsonObj
				.getString("amortLeftCount")));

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
		info.put("prefix", "HBFT");
//		info.setNumber("HBFT" + getCurrentTimeStamp(ctx));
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
		requiredFieldMap.put("sourceBillID", "资金系统单据ID");

		requiredFieldMap.put("bank", "资金合作方");
		requiredFieldMap.put("startDate", "贷款起始日");
		requiredFieldMap.put("endDate", "贷款终止日");
		requiredFieldMap.put("expenseType", "费用类型");
		requiredFieldMap.put("planedRecDate", "计划收付日期");
		requiredFieldMap.put("planedPayAmount", "计划支付金额");
		requiredFieldMap.put("isAmort", "是否摊销");
		requiredFieldMap.put("actPayDate", "实际支付日");
		requiredFieldMap.put("actPayAmount", "实际支付金额");
		requiredFieldMap.put("amortTotalCount", "总摊销期次");
		requiredFieldMap.put("amortedCount", "已摊销期次");
		requiredFieldMap.put("amortLeftCount", "剩余摊销期次");
		requiredFieldMap.put("amortMonth", "摊销月份");
		requiredFieldMap.put("amortAmount", "摊销金额");
		requiredFieldMap.put("company", "公司");
		requiredFieldMap.put("period", "期间");
		requiredFieldMap.put("loanType", "借款类型");
		return requiredFieldMap;
	}

}
