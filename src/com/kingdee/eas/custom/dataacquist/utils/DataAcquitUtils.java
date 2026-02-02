package com.kingdee.eas.custom.dataacquist.utils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.kingdee.eas.custom.dataacquist.bill.app.ProjectTypeEnum;
import com.kingdee.util.StringUtils;


public class DataAcquitUtils {

	public static ProjectTypeEnum parseProjectTypeByAlias(String alias){
		if (StringUtils.isEmpty(alias)) {
			return null;
		}
		List enumList = ProjectTypeEnum.getEnumList();
		for (int i = 0; i < enumList.size(); i++) {
			ProjectTypeEnum type = (ProjectTypeEnum) enumList.get(i);
			if (type.getAlias().equals(alias)) {
				return type;
			}
		}
		return null;
		
	}
	
	public static String outStringProjectType(){
		Set<String> aliasSet = new HashSet<String>();
		List enumList = ProjectTypeEnum.getEnumList();
		for (int i = 0; i < enumList.size(); i++) {
			ProjectTypeEnum type = (ProjectTypeEnum) enumList.get(i);
			aliasSet.add(type.getAlias());
		}
		return aliasSet.toString();
		
	}
}
