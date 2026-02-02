package com.kingdee.eas.custom.client;

import java.util.HashMap;
import java.util.Map;

public class BLImportField {
	public final static String TYPE_STRING = "string";
	public final static String TYPE_DATE = "date";
	public final static String TYPE_DOUBLE = "double";
	
	public final static Map<String, String> getHeadMandatoryFields() {
		Map<String, String> map = new HashMap<String, String>();
		map.put("FNumber", TYPE_STRING);
		map.put("CFEleasingId", TYPE_STRING);
		return map;
	}
	
	public final static Map<String, String> getHeadOptionalFields() {
		Map<String, String> map = new HashMap<String, String>();
		map.put("CFEndDate", TYPE_DATE);
		map.put("CFTotalRent", TYPE_DOUBLE);
		map.put("CFTotalInterest", TYPE_DOUBLE);
//		map.put("CFTotalInterestNoTax", TYPE_DOUBLE); // Eleasing不能提供税率
		map.put("CFEuipment", TYPE_DOUBLE);
		map.put("CFDeposit", TYPE_DOUBLE);
		map.put("CFInitialPayment", TYPE_DOUBLE);
		map.put("CFHirePurchase", TYPE_DOUBLE);
		map.put("CFNetfinancing", TYPE_DOUBLE);
		map.put("CFCharge", TYPE_DOUBLE);
		map.put("CFConsult", TYPE_DOUBLE);
		map.put("CFRebate", TYPE_DOUBLE);
		map.put("CFOtherAmount", TYPE_DOUBLE);
		map.put("CFPayType", TYPE_STRING);
		map.put("CFPremiumIn", TYPE_DOUBLE);
		map.put("CFPremiumOut", TYPE_DOUBLE);
		map.put("CFInvType", TYPE_STRING);		// 0， 1
		map.put("CFAddress", TYPE_STRING);
		map.put("CFTaxCoding", TYPE_STRING);
		map.put("CFOpenBank", TYPE_STRING);
		map.put("CFCardBank", TYPE_STRING);
		map.put("CFTelephone", TYPE_STRING);
		map.put("CFAdjustInterestWay", TYPE_STRING);
		map.put("CFAdjustInterestTime", TYPE_STRING);
		map.put("CFIRR", TYPE_DOUBLE);
		map.put("CFXIRR", TYPE_DOUBLE);
		map.put("CFInterestRate", TYPE_DOUBLE);
		map.put("CFOtherOut", TYPE_DOUBLE);
		map.put("CFAlsoRentInt", TYPE_STRING);
		map.put("CFSuppliers", TYPE_STRING);
//		map.put("CFIRR_ele", TYPE_DOUBLE); 	// eleasing无法提供
//		map.put("CFXIRR_ele", TYPE_DOUBLE); // eleasing无法提供
//		map.put("CFInterestRate_ele", TYPE_DOUBLE);	// eleasing无法提供
		map.put("CFDepartStr", TYPE_STRING);	
		map.put("CFBizDepartStr", TYPE_STRING);
		map.put("CFSubBizDepartStr", TYPE_STRING);
		map.put("CFIsXW", TYPE_STRING);				// 0，1
		return map;
	}
	
	public final static Map<String, String> getHeadFields() {
		Map<String, String> mMap = getHeadMandatoryFields();
		Map<String, String> oMap = getHeadOptionalFields();
		for (Map.Entry<String, String> entry : mMap.entrySet()) {
			oMap.put(entry.getKey(), entry.getValue());
		}
		return oMap;
	}
	
	public final static Map<String, String> getHead2MandatoryFields() {
		Map<String, String> map = new HashMap<String, String>();
		map.put("FNumber", TYPE_STRING);
		return map;
	}
	
	public final static Map<String, String> getHead2OptionalFields() {
		Map<String, String> map = new HashMap<String, String>();
		return map;
	}
	
	public final static Map<String, String> getHead2Fields() {
		Map<String, String> mMap = getHead2MandatoryFields();
		Map<String, String> oMap = getHead2OptionalFields();
		for (Map.Entry<String, String> entry : mMap.entrySet()) {
			oMap.put(entry.getKey(), entry.getValue());
		}
		return oMap;
	}
	
	public final static Map<String, String> getEntryMandatoryFields() {
		Map<String, String> map = new HashMap<String, String>();
		map.put("FSeq", TYPE_STRING);
		map.put("FParentID", TYPE_STRING);	// 填合同号
		map.put("CFAppDate", TYPE_DATE);
		map.put("CFAppRent", TYPE_DOUBLE);
		map.put("CFAppPrincipal", TYPE_DOUBLE);
		map.put("CFAppInterest", TYPE_DOUBLE);
//		map.put("CFNoTaxInterest", TYPE_DOUBLE);    // Eleasing无法提供
		map.put("CFIssue", TYPE_STRING);
		map.put("CFEleasingId", TYPE_STRING);
//		map.put("CFTaxRateStr", TYPE_STRING);		// Eleasing无法提供
		return map;
	}
	
	public final static Map<String, String> getEntryOptionalFields() {
		Map<String, String> map = new HashMap<String, String>();
		map.put("CFRevDate", TYPE_DATE);
		map.put("CFRevRent", TYPE_DOUBLE);
		map.put("CFRevPrincipal", TYPE_DOUBLE);
		map.put("CFRevInterest", TYPE_DOUBLE);
		map.put("CFRevBalance", TYPE_DOUBLE);
		map.put("CFRevPunish", TYPE_DOUBLE);
//		map.put("CFTaxInfo", TYPE_STRING);
//		map.put("CFNotRent", TYPE_DOUBLE);
//		map.put("CFAmountAdj", TYPE_DOUBLE);
//		map.put("CFRatioAdj", TYPE_DOUBLE);
//		map.put("CFTaxRateID", TYPE_DOUBLE); 不处理
//		map.put("CFEBankNumber", TYPE_STRING);
//		map.put("CFPutPayAmount", TYPE_DOUBLE);
		map.put("CFmarginAmount", TYPE_DOUBLE);
		return map;
	}
	
	public final static Map<String, String> getEntryFields() {
		Map<String, String> mMap = getEntryMandatoryFields();
		Map<String, String> oMap = getEntryOptionalFields();
		for (Map.Entry<String, String> entry : mMap.entrySet()) {
			oMap.put(entry.getKey(), entry.getValue());
		}
		return oMap;
	}
	
	public final static Map<String, String> getAssEntryMandatoryFields() {
		Map<String, String> map = new HashMap<String, String>();
		map.put("FParentID", TYPE_STRING);	// 合同号
		map.put("CFPayWay", TYPE_STRING);
		map.put("CFPlanDate", TYPE_DATE);
		map.put("CFTaxAmount", TYPE_DOUBLE);
		map.put("CFEleasingId", TYPE_STRING);
		map.put("CFCostTypeID", TYPE_STRING);	// 费用类型编码
		return map;
	}
	
	public final static Map<String, String> getAssEntryOptionalFields() {
		Map<String, String> map = new HashMap<String, String>();
		map.put("FSeq", TYPE_STRING);
		map.put("CFRevObjectID", TYPE_STRING);	// 供应商名称
		map.put("CFActualDate", TYPE_DATE);
		map.put("CFActualAmount", TYPE_DOUBLE);
//		map.put("CFRevAccount", TYPE_STRING);
		map.put("CFCancelAmount", TYPE_DOUBLE);
		map.put("CFNotCancelAmount", TYPE_DOUBLE);
//		map.put("CFEbankNumber", TYPE_STRING);
//		map.put("CFBankDate", TYPE_DATE);
//		map.put("CFTaxInfo", TYPE_STRING);
//		map.put("CFTaxRateID", TYPE_DOUBLE);   不处理
//		map.put("CFBeginEnd", TYPE_STRING);
//		map.put("CFMarginAmount", TYPE_DOUBLE);
//		map.put("CFPutPayAmount", TYPE_DOUBLE);
//		map.put("CFIsPre", TYPE_STRING);
		return map;
	}
	
	public final static Map<String, String> getAssEntryFields() {
		Map<String, String> mMap = getAssEntryMandatoryFields();
		Map<String, String> oMap = getAssEntryOptionalFields();
		for (Map.Entry<String, String> entry : mMap.entrySet()) {
			oMap.put(entry.getKey(), entry.getValue());
		}
		return oMap;
	}
}
