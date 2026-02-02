package com.kingdee.eas.custom.util;

import java.util.Comparator;
/**
 * 集合比较器类
 * @author weishengli
 * @date 2020-03-24
 * @description 用于Map集合按照key值排序
 *
 */
public class MapKeyComparator implements Comparator<String>{
	@Override
	public int compare(String str1, String str2) {
		return str1.compareTo(str2);
	}
}
