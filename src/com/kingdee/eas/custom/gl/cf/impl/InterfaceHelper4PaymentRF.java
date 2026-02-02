package com.kingdee.eas.custom.gl.cf.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.AccountBankInfo;
import com.kingdee.eas.basedata.assistant.BankInfo;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.DataSouceEnum;
import com.kingdee.eas.custom.gl.cf.ExpenseKindEnum;
import com.kingdee.eas.custom.gl.cf.LoanTypeEnum;
import com.kingdee.eas.custom.gl.cf.PaymentRFEntryInfo;
import com.kingdee.eas.custom.gl.cf.PaymentRFFactory;
import com.kingdee.eas.custom.gl.cf.PaymentRFInfo;
import com.kingdee.eas.custom.gl.cf.utils.WebServiceBaseHelper;
import com.kingdee.eas.framework.CoreBaseCollection;

/**
 * 费用红冲接口处理类
 * @author Jer
 *
 */
public class InterfaceHelper4PaymentRF extends WebServiceBaseHelper{
//	private Map<String, PaymentRFInfo> billMapByPeriod = new HashMap<String, PaymentRFInfo>();
	
	public String paymentRF(Context ctx, String eleasingCode,
			String jsonStr) {
		String msg = null;
		try {
			paymentRFEAS(ctx, eleasingCode, jsonStr);
		} catch (Exception e) {
			msg = e.getMessage();
			e.printStackTrace();
		}
		return msg;
	}

	private void paymentRFEAS(Context ctx, String eleasingCode,
			String jsonStr) throws EASBizException, BOSException {
		//初始化json报文
		JSONObject jsonObj = initJsonStr(ctx, eleasingCode, jsonStr);
		//落库
//		PaymentRFInfo info = genBill(ctx, jsonObj);
//		PaymentRFFactory.getLocalInstance(ctx).addnew(info);
		//单据付款明细的付款日期作为做账的会计期间依据   2023-07-17
		CoreBaseCollection col = genBillCol(ctx, jsonObj);
		IObjectPK[] pks = PaymentRFFactory.getLocalInstance(ctx).addnewBatchData(col);
		bindEleasingCodeAndBizPks(ctx, eleasingCode, pks);
	}

	private CoreBaseCollection genBillCol(Context ctx, JSONObject jsonObj)
			throws EASBizException, BOSException {
		checkSupplier4FK(ctx, jsonObj);
		checkContractNum(ctx, jsonObj);
		CoreBaseCollection col = new CoreBaseCollection();

		String entrysStr = jsonObj.getString(getEntryName());
		JSONArray objectArr = parseJson2ObjectArr(entrysStr);

		for (int i = 0; i < objectArr.size(); i++) {
			JSONObject jsonObjTemp = (JSONObject)objectArr.get(i);
			//构造单据
			PaymentRFInfo info = new PaymentRFInfo();
			info.setContractNum(jsonObj.getString("contractNum"));
			
			info.setIsSameIndustry(getYesOrNoEnum(ctx, jsonObj.getString("isSameIndustry")));
			info.setIsPledge(getYesOrNoEnum(ctx, jsonObj.getString("isPledge")));
			info.setIsBail(getYesOrNoEnum(ctx, jsonObj.getString("isBail")));
			
			String loanType = jsonObj.getString("loanType");
			LoanTypeEnum loanTypeEnums = (LoanTypeEnum) getStringEnum(LoanTypeEnum.class, loanType);
			info.setLoanType(loanTypeEnums);
			
			String bankStr = jsonObj.getString("bank");
			BankInfo bankInfo = new BankInfo();
			bankInfo = (BankInfo) getOnlyObjectByName(ctx, bankStr,
					bankInfo.getBOSType());
			info.setBank(bankInfo);
			
			String expenseKindStr = jsonObj.getString("expenseKind");
			ExpenseKindEnum expsenseKind = (ExpenseKindEnum) getStringEnum(
					ExpenseKindEnum.class, expenseKindStr);
			info.setExpenseKind(expsenseKind);
			info.setId(BOSUuid.create(info.getBOSType()));
			info.setDataSouce(DataSouceEnum.INTERFACE);
			
			info.setSourceBillId(jsonObj.getString("sourceBillID"));
			String companyStr = jsonObj.getString("company");
			CompanyOrgUnitInfo companyInfo = new CompanyOrgUnitInfo();
			companyInfo = (CompanyOrgUnitInfo) getOnlyObjectByName(ctx, companyStr, companyInfo.getBOSType());
			info.setCompany(companyInfo);
			String periodStr = jsonObjTemp.getString("payDate");
			Date periodDate = getDateValueByData(ctx, periodStr);
			info.setPeriodDate(periodDate);
			PeriodInfo periodInfo = parseObject2Period(ctx, periodStr);
			//单独处理会计期间
			info.setPeriod(periodInfo);
			info.put("prefix", "FKHC");
			PaymentRFEntryInfo entryInfo = new PaymentRFEntryInfo();
			entryInfo.setPayNo(jsonObjTemp.getString("payNo"));
			entryInfo.setExpenseType(jsonObjTemp.getString("expenseType"));
			entryInfo.setPayObj(jsonObjTemp.getString("payObj"));
			entryInfo.setAmount(getBigDecimalValueByData(ctx, jsonObjTemp
					.getString("amount")));
			entryInfo.setPayDate(getDateValueByData(ctx, jsonObjTemp.getString("payDate")));
			entryInfo.setSettlement(jsonObjTemp.getString("settlement"));

			String accountNumOur = jsonObjTemp.getString("accountNumOur");
			entryInfo.setAccountNumOur(accountNumOur);
			
			AccountBankInfo accountInfo = new AccountBankInfo();
			accountInfo = (AccountBankInfo) getOnlyObjectByCustomField(ctx, "bankAccountNumber", accountNumOur, accountInfo.getBOSType());
			entryInfo.setAccountOur(accountInfo);

			String bankOurStr = jsonObjTemp.getString("bankOur");
			BankInfo bankOurInfo = new BankInfo();
//			bankOurInfo = (BankInfo) getOnlyObjectByName(ctx, bankOurStr,
//					bankOurInfo.getBOSType());
//			entryInfo.setBankOur(bankOurInfo);
			entryInfo.setBankOurTxt(bankOurStr);
			IObjectCollection objectCollection = getCollectionByName(ctx, bankOurStr, bankOurInfo.getBOSType());
			if (objectCollection != null && objectCollection.size() > 0) {
				bankOurInfo = (BankInfo) objectCollection.getObject(0);
				entryInfo.setBankOur(bankOurInfo);
			}
			/**
			String accountNumOpposite = jsonObjTemp.getString("accountNumOpposite");
			entryInfo.setAccountNumOpposite(accountNumOpposite);
			
			AccountBankInfo accountOppositeInfo = new AccountBankInfo();
			accountOppositeInfo = (AccountBankInfo) getOnlyObjectByCustomField(ctx, "bankAccountNumber", accountNumOpposite, accountInfo.getBOSType());
			entryInfo.setAccountOpposite(accountOppositeInfo);


			String bankOppositeStr = jsonObjTemp.getString("bankOpposite");
			BankInfo bankOppositeInfo = new BankInfo();
			bankOppositeInfo = (BankInfo) getOnlyObjectByName(ctx, bankOppositeStr,
					bankOppositeInfo.getBOSType());
			entryInfo.setBankOpposite(bankOppositeInfo);
			**/
			entryInfo.setEntryID(jsonObjTemp.getString("entryID"));

			
			info.getEntrys().add(entryInfo);
			col.add(info);
		}
		
//		for (Map.Entry<String, PaymentRFInfo> entry : billMapByPeriod.entrySet()){
//			PaymentRFInfo billInfo = entry.getValue();
//			col.add(billInfo);
//		}
		return col;
	}

	/**
	 * 暂时废弃
	 * @param ctx
	 * @param jsonObj
	 * @return
	 * @throws EASBizException
	 * @throws BOSException
	 */
	private PaymentRFInfo genBill(Context ctx, JSONObject jsonObj) throws EASBizException, BOSException{
		checkSupplier4FK(ctx, jsonObj);
		checkContractNum(ctx, jsonObj);
		PaymentRFInfo info = new PaymentRFInfo();
		info.setContractNum(jsonObj.getString("contractNum"));
		
		info.setIsSameIndustry(getYesOrNoEnum(ctx, jsonObj.getString("isSameIndustry")));
		info.setIsPledge(getYesOrNoEnum(ctx, jsonObj.getString("isPledge")));
		info.setIsBail(getYesOrNoEnum(ctx, jsonObj.getString("isBail")));
		
		String loanType = jsonObj.getString("loanType");
		LoanTypeEnum loanTypeEnums = (LoanTypeEnum) getStringEnum(LoanTypeEnum.class, loanType);
		info.setLoanType(loanTypeEnums);
		
		String bankStr = jsonObj.getString("bank");
		BankInfo bankInfo = new BankInfo();
		bankInfo = (BankInfo) getOnlyObjectByName(ctx, bankStr,
				bankInfo.getBOSType());
		info.setBank(bankInfo);
		
		String expenseKindStr = jsonObj.getString("expenseKind");
		ExpenseKindEnum expsenseKind = (ExpenseKindEnum) getStringEnum(
				ExpenseKindEnum.class, expenseKindStr);
		info.setExpenseKind(expsenseKind);
		info.setId(BOSUuid.create(info.getBOSType()));
		info.setDataSouce(DataSouceEnum.INTERFACE);
		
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
		info.put("prefix", "FKHC");
		
		String entrysStr = jsonObj.getString(getEntryName());
		JSONArray objectArr = parseJson2ObjectArr(entrysStr);

		for (int i = 0; i < objectArr.size(); i++) {
			JSONObject jsonObjTemp = (JSONObject)objectArr.get(i);
			PaymentRFEntryInfo entryInfo = new PaymentRFEntryInfo();
			entryInfo.setPayNo(jsonObjTemp.getString("payNo"));
			entryInfo.setExpenseType(jsonObjTemp.getString("expenseType"));
			entryInfo.setPayObj(jsonObjTemp.getString("payObj"));
			entryInfo.setAmount(getBigDecimalValueByData(ctx, jsonObjTemp
					.getString("amount")));
			entryInfo.setPayDate(getDateValueByData(ctx, jsonObjTemp.getString("payDate")));
			entryInfo.setSettlement(jsonObjTemp.getString("settlement"));

			String accountNumOur = jsonObjTemp.getString("accountNumOur");
			entryInfo.setAccountNumOur(accountNumOur);
			
			AccountBankInfo accountInfo = new AccountBankInfo();
			accountInfo = (AccountBankInfo) getOnlyObjectByCustomField(ctx, "bankAccountNumber", accountNumOur, accountInfo.getBOSType());
			entryInfo.setAccountOur(accountInfo);

			String bankOurStr = jsonObjTemp.getString("bankOur");
			BankInfo bankOurInfo = new BankInfo();
			bankOurInfo = (BankInfo) getOnlyObjectByName(ctx, bankOurStr,
					bankOurInfo.getBOSType());
			entryInfo.setBankOur(bankOurInfo);

			
			String accountNumOpposite = jsonObjTemp.getString("accountNumOpposite");
			entryInfo.setAccountNumOpposite(accountNumOpposite);
			
			AccountBankInfo accountOppositeInfo = new AccountBankInfo();
			accountOppositeInfo = (AccountBankInfo) getOnlyObjectByCustomField(ctx, "bankAccountNumber", accountNumOpposite, accountInfo.getBOSType());
			entryInfo.setAccountOpposite(accountOppositeInfo);


			String bankOppositeStr = jsonObjTemp.getString("bankOpposite");
			BankInfo bankOppositeInfo = new BankInfo();
			bankOppositeInfo = (BankInfo) getOnlyObjectByName(ctx, bankOppositeStr,
					bankOppositeInfo.getBOSType());
			entryInfo.setBankOpposite(bankOppositeInfo);
			entryInfo.setEntryID(jsonObjTemp.getString("entryID"));

			info.getEntrys().add(entryInfo);
		}
		
		
//		info.setNumber("FYHC" + getCurrentTimeStamp(ctx));
		return info;
	}

	@Override
	public Map<String, String> getRequiredFieldMap() {
		Map<String, String> requiredFieldMap = new HashMap<String, String>();
		requiredFieldMap.put("contractNum", "贷款合同编号");
		requiredFieldMap.put("isSameIndustry", "是否同业");
		requiredFieldMap.put("isPledge", "是否质押");
		requiredFieldMap.put("isBail", "是否担保");
		requiredFieldMap.put("bank", "提款银行");
		requiredFieldMap.put("sourceBillID", "资金系统单据ID");
		requiredFieldMap.put("company", "公司");
//		requiredFieldMap.put("period", "期间");
		requiredFieldMap.put("loanType", "借款类型");
		
		requiredFieldMap.put("Entrys_payNo", "付款编号");
		requiredFieldMap.put("Entrys_expenseType", "费用类型");
		requiredFieldMap.put("Entrys_payObj", "支付对象");
		requiredFieldMap.put("Entrys_payDate", "付款日期");
		requiredFieldMap.put("Entrys_amount", "付款金额");
		requiredFieldMap.put("Entrys_settlement", "结算方式");
		requiredFieldMap.put("Entrys_bankOur", "本方银行");
		requiredFieldMap.put("Entrys_accountOur", "本方账户");
		requiredFieldMap.put("Entrys_accountNumOur", "本方账号");
//		requiredFieldMap.put("Entrys_bankOpposite", "对方银行");
//		requiredFieldMap.put("Entrys_accountOpposite", "对方账户");
//		requiredFieldMap.put("Entrys_accountNumOpposite", "对方账号");
		requiredFieldMap.put("Entrys_entryID", "源分录ID");
		return requiredFieldMap;
	}
	@Override
	public String getEntryName() {
		// TODO Auto-generated method stub
		return "Entrys";
	}
}
