package com.kingdee.eas.custom.util;

import java.util.Map;

import com.kingdee.bos.Context;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialInfo;

public class VoucherOtherUtils {
	public static boolean isLoop4VoucherEntry(Context ctx, String templateNumber, PrefabricatedCertMappingRoleDetialInfo configInfo, Map<String, Object> rsMap){
		if ("UP_MODEL_TEMPLATE".equals(templateNumber)) {
			//起租凭证
			return upTemplateCustom(ctx, configInfo, rsMap);
		}
		return false;
	}
	
	private static boolean upTemplateCustom(Context ctx, PrefabricatedCertMappingRoleDetialInfo configInfo, Map<String, Object> rsMap){
		String filedNumber = configInfo.getFiledNumber();
		if ("".equals(filedNumber)) {
			//涉及到调整的字段，抵扣
			
		}
		return false;
	}
}
