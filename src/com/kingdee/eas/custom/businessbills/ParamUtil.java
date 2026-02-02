package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.eas.base.param.ParamCollection;
import com.kingdee.eas.base.param.ParamFactory;
import com.kingdee.eas.base.param.ParamInfo;
import com.kingdee.eas.base.param.ParamItemCollection;
import com.kingdee.eas.base.param.ParamItemFactory;
import com.kingdee.eas.common.EASBizException;

public class ParamUtil {
	public static final String ENABLE_ELEASING_REVBILL_INTERFACE = "enableEleasingRevBillInterface";

	
	/**
	 * 获取系统配置参数 Y - true, 其他 - false
	 */
	public static boolean getSystemParameterBooleanValueDefaultTrue(Context ctx, String key){
		try {
			String parameterValue = getSystemParameterValue(ctx, key);
			if("false".equals(parameterValue)) return false;
			return true;
		} catch (Exception e) {
			return true;
		}
	}
	public static boolean getSystemParameterBooleanValueDefaultFalse(Context ctx, String key){
		try {
			String parameterValue = getSystemParameterValue(ctx, key);
			if("true".equals(parameterValue)) return true;
			return false;
		} catch (Exception e) {
			return false;
		}
	}
	/**
	 * 获取系统配置参数
	 */
	public static String getSystemParameterValue(Context ctx, String key) throws EASBizException, BOSException{
		EntityViewInfo viewInfo = new EntityViewInfo();  
		viewInfo.setFilter(new FilterInfo());
		viewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("number", key, CompareType.EQUALS));
		viewInfo.getSelector().add(new SelectorItemInfo("*"));
		ParamCollection paramCollection = null;
		if(ctx != null) {
			paramCollection = ParamFactory.getLocalInstance(ctx).getParamCollection(viewInfo);
		} else {
			paramCollection = ParamFactory.getRemoteInstance().getParamCollection(viewInfo);
		}
		if(paramCollection.size() == 0) {
			return null;
		}
		ParamInfo paramInfo = paramCollection.get(0);
		//
		EntityViewInfo itemViewInfo = new EntityViewInfo();  
		itemViewInfo.setFilter(new FilterInfo());
		itemViewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("keyid", paramInfo.getId().toString(), CompareType.EQUALS));
		viewInfo.getSelector().add(new SelectorItemInfo("*"));
		ParamItemCollection paramItemInfoCollection = null;
		if(ctx != null) {
			paramItemInfoCollection = ParamItemFactory.getLocalInstance(ctx).getParamItemCollection(itemViewInfo);
		} else {
			paramItemInfoCollection = ParamItemFactory.getRemoteInstance().getParamItemCollection(itemViewInfo);
		}
		//
		String itemValue = null;
		if(paramItemInfoCollection.size() > 0) {
			itemValue = paramItemInfoCollection.get(0).getValue();
		} else {
			itemValue = paramInfo.getDefaultValue();
		}
		return itemValue;
	}
	
}
