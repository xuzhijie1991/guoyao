package com.kingdee.eas.custom.util;

import com.kingdee.util.StringUtils;

public class VerifyUtil {

	
	
	/**
	 * @throws Exception 客商 非空检验
	 */
	public static void KGVerify(String number, String name,
			String type, String currency, String company) throws Exception{
		if (StringUtils.isEmpty(number)) {
    		//throw new Exception("编码不能为空");
    	}
    	if (StringUtils.isEmpty(name)) {
    		throw new Exception("名称不能为空");
    	}
    	if (StringUtils.isEmpty(type)) {
    		throw new Exception("分类编码不能为空");
    	}
    	if (StringUtils.isEmpty(currency)) {
    		throw new Exception("币别编码不能为空");
    	}
    	if (StringUtils.isEmpty(company)) {
    		throw new Exception("管理单元编码不能为空");
    	}
	}
	
	 /**
     * @throws Exception 自定义核算项非空校验
     */
    public static void AsstVerify(String number, String name, String type) throws Exception{
    	if (StringUtils.isEmpty(number)) {
    		throw new Exception("编码不能为空");
    	}
    	if (StringUtils.isEmpty(name)) {
    		throw new Exception("名称不能为空");
    	}
    	if (StringUtils.isEmpty(type)) {
    		throw new Exception("类型不能为空");
    	}
    }
}
