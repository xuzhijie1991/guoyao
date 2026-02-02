package com.kingdee.eas.custom.gl.pwci.utils;

import java.util.ArrayList;
import java.util.List;

public class DBUtils {

	private final static int POINTS_DATA_LIMIT = 900;
	
	public static String getSubCondition(List<String> list){
		StringBuffer sb = new StringBuffer();
  		for(int i = 0;i < list.size(); i++){
  			String conStr = list.get(i);
  	  		if(i == list.size()-1){
  	  			sb.append("'" + conStr + "'");
  	  		}else{
  	  			sb.append("'" + conStr + "',");
  	  		}
  	  	}
  	  	return sb.toString();
	}
	
	public static String getInConditionByField(String fieldName, List<String> list) {
		String defaultCondition = fieldName + " IN ('')";
		if (list == null || list.size() == 0) { return defaultCondition; }
		int size = list.size();
		StringBuffer sb = new StringBuffer();
		if (POINTS_DATA_LIMIT < size) {
			sb.append(defaultCondition);
			int part = size / POINTS_DATA_LIMIT;// 分批数
			System.out.println("共有 ： " + size + "条，！" + " 分为 ：" + (part + 1)
					+ "批");
			for (int i = 0; i < part; i++) {
				List<String> listPage = new ArrayList<String>();
				listPage.addAll(list.subList(0, POINTS_DATA_LIMIT));
				System.out.println("第" + (i + 1) + "次,执行处理。");
				sb.append(" OR \n").append(fieldName + " IN (" + getSubCondition(listPage) + ") \n");
				list.subList(0, POINTS_DATA_LIMIT).clear();
			}
			if (!list.isEmpty()) {
				System.out.println("最后一批数据,执行处理");// 表示最后剩下的数据
				sb.append(" OR \n").append(fieldName + " IN (" + getSubCondition(list) + ") \n");
				
			}
			System.out.println("处理完成");
			return sb.toString();
		} else {
			return fieldName + " IN (" + getSubCondition(list) + ")";
		}
  	}
}
