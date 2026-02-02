package com.kingdee.eas.custom.businessbills;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.CusParamCollection;
import com.kingdee.eas.custom.CusParamFactory;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.tm.im.TaxClassificationCodeCollection;
import com.kingdee.eas.tm.im.TaxClassificationCodeFactory;
import com.kingdee.eas.tm.im.TaxClassificationCodeInfo;

// Richard-2023
public class RefFeeTypeUtil {
	
	private static final String REBAT_INCOME_NAME = "返利收入";
	private static final String CONSUALTANT_NAME = "咨询费";
	
	public static List<String> feeTypeNameNeedChangeRate() {
		List<String> list = new ArrayList();
		list.add(REBAT_INCOME_NAME);
		list.add(CONSUALTANT_NAME);
		return list;
	}
	
	private static void getFeeTypeMap(Context ctx, 
			Map<String, String> numberNameMap, 
			Map<String, String> nameNumberMap, 
			Map<String, BigDecimal> nameRateMap) throws BOSException, EASBizException {
		String value = getParamValueByKey(ctx, "ref_fee_type");
		String[] vals = value.split(",");
		for(int i = 0; i < vals.length; i ++) {
			String[] subs = vals[i].split("\\|");
			numberNameMap.put(subs[0], subs[1]);
			nameNumberMap.put(subs[1], subs[0]);
			nameRateMap.put(subs[1], new BigDecimal(subs[2]));
		}
	}
	
	public static TaxClassificationCodeInfo getTaxClassificationCodeInfoByFeeTypeName(Context ctx, String name) throws BOSException, EASBizException {
		Map<String, String> numberNameMap = new HashMap<String, String>();
		Map<String, String> nameNumberMap = new HashMap<String, String>();
		Map<String, BigDecimal> nameRateMap = new HashMap<String, BigDecimal>();
		getFeeTypeMap(ctx, numberNameMap, nameNumberMap, nameRateMap);
		//
		String number = nameNumberMap.get(name);
		String paramValue = getParamValueByKey(ctx, "ref_fee_taxcode_" + number);
		TaxClassificationCodeInfo info = getTaxClassificationCodeInfoByMergeCode(ctx, paramValue);
		return info;
	}
	
	public static BigDecimal getRateByFeeTypeName(Context ctx, String name) throws BOSException, EASBizException {
		Map<String, String> numberNameMap = new HashMap<String, String>();
		Map<String, String> nameNumberMap = new HashMap<String, String>();
		Map<String, BigDecimal> nameRateMap = new HashMap<String, BigDecimal>();
		getFeeTypeMap(ctx, numberNameMap, nameNumberMap, nameRateMap);
		//
		return nameRateMap.get(name);
	}
	
	public static String getFeeTypeNameByNumber(Context ctx, String number) throws BOSException, EASBizException {
		Map<String, String> numberNameMap = new HashMap<String, String>();
		Map<String, String> nameNumberMap = new HashMap<String, String>();
		Map<String, BigDecimal> nameRateMap = new HashMap<String, BigDecimal>();
		getFeeTypeMap(ctx, numberNameMap, nameNumberMap, nameRateMap);
		//
		return numberNameMap.get(number);
	}
	
	public static boolean isEnableRefFeeType(Context ctx) {
		try {
			String value = getParamValueByKey(ctx, "ref_fee_type_enable");
			if("Y".equals(value)) {
				return true;
			}
			return false;
		} catch (Exception ex) {
			return false;
		}
	}
	
	private static TaxClassificationCodeInfo getTaxClassificationCodeInfoByMergeCode(Context ctx, String mergeCode) throws BOSException, EASBizException {
		EntityViewInfo viewInfo = new EntityViewInfo();  
		viewInfo.setFilter(new FilterInfo());
        viewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("mergeCode", mergeCode, CompareType.EQUALS));
        viewInfo.getSelector().add(new SelectorItemInfo("*"));
        TaxClassificationCodeCollection coll;
        if(ctx != null) {
        	coll = TaxClassificationCodeFactory.getLocalInstance(ctx).getTaxClassificationCodeCollection(viewInfo);
		} else {
			coll = TaxClassificationCodeFactory.getRemoteInstance().getTaxClassificationCodeCollection(viewInfo);
		}
        if(coll.size() == 0) return null;
        return coll.get(0);
	}
	
	public static CostTypeInfo getCostTypeInfoById(Context ctx, String id) throws BOSException, EASBizException {
		EntityViewInfo viewInfo = new EntityViewInfo();  
		viewInfo.setFilter(new FilterInfo());
        viewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("id", id, CompareType.EQUALS));
        viewInfo.getSelector().add(new SelectorItemInfo("*"));
        CostTypeCollection coll;
        if(ctx != null) {
        	coll = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection(viewInfo);
		} else {
			coll = CostTypeFactory.getRemoteInstance().getCostTypeCollection(viewInfo);
		}
        if(coll.size() == 0) return null;
        return coll.get(0);
	}
	
	private static String getParamValueByKey(Context ctx, String key) throws BOSException, EASBizException {
		EntityViewInfo viewInfo = new EntityViewInfo();  
		viewInfo.setFilter(new FilterInfo());
        viewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("number", key, CompareType.EQUALS));
        viewInfo.getSelector().add(new SelectorItemInfo("id"));
        viewInfo.getSelector().add(new SelectorItemInfo("simpleName"));
        CusParamCollection coll;
        if(ctx != null) {
        	coll = CusParamFactory.getLocalInstance(ctx).getCusParamCollection(viewInfo);
		} else {
			coll = CusParamFactory.getRemoteInstance().getCusParamCollection(viewInfo);
		}
        if(coll.size() == 0) return null;
        return coll.get(0).getSimpleName();
	}
}
