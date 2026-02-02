package com.kingdee.eas.custom.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONObject;

public class JSONResultUtil {

	
	public static String[] getResultJson(EleasingFacadeParm p) {
        return  getResultJson(p.getIsSuccess(),p.getBizBillId(),p.getReason(),p.getLogEntityId(),p.getIsContract());
	}
	
	
	public static String[] getResultJson(boolean isSuccess,String bizBillId,String reason,String logEntityId,boolean isContract) {
		String result = "";
		String result1="";
		// 拼接返回json
		Map<String, String> rsMap = new HashMap<String, String>();
		Map<String, String> rsMap1 = new HashMap<String, String>();
		rsMap.put("success",isSuccess?"1":"0");
		rsMap1.put("success", isSuccess?"1":"0");
		if (isContract) {
			rsMap.put("contractId",bizBillId);
			rsMap1.put("contractId", bizBillId);
		} else {
			rsMap.put("revId",bizBillId);
			rsMap1.put("revId",bizBillId);
		}
		rsMap.put("reason",reason);
		rsMap1.put("reason", subRangeStr(reason,MyMsg.splitBegin,MyMsg.splitEnd));
		
		rsMap.put("logId",logEntityId);
		rsMap1.put("logId", logEntityId);
		try {
			result = JSONObject.fromObject(rsMap).toString();
			result1 = JSONObject.fromObject(rsMap1).toString();
		} catch (Exception e) {
			if (isContract) {
				result = "{\"success\":\"0\",\"contractId\":\"\",\"logId\":\"\",\"reason\":\"拼接合同类返回值出错\"}";
				result1 = "{\"success\":\"0\",\"contractId\":\"\",\"logId\":\"\",\"reason\":\"拼接合同类返回值出错\"}";
			} else {
				result = "{\"success\":\"0\",\"revId\":\"\",\"logId\":\"\",\"reason\":\"拼接收付类返回值出错\"}";
				result1 = "{\"success\":\"0\",\"revId\":\"\",\"logId\":\"\",\"reason\":\"拼接收付类返回值出错\"}";
			}
		}
		String[] results={result,result1};
		return results;
	}
	
	
	private static String subRangeStr(String str,String start,String end){
		String str0=" "+str+" ";
		String rs=str0;
		String[] sp1 = str0.split(start);
		String[] sp2=str0.split(end);
		if(sp1.length>1&&sp2.length>1){
			rs=sp1[0]+sp2[sp2.length-1];
		}else if(
				sp1.length>1){rs=sp1[0];
		}else if(
				sp2.length>1){rs=sp2[sp2.length-1];
		}else {
			rs=str;
		}	
		return rs.trim();
	}
	public static  Map getResultMap(boolean  _success, String _contractId,String _reason,String _logId, boolean isContract) {
		// 拼接返回json
		Map<String, String> rsMap = new HashMap<String, String>();
		rsMap.put("success", _success?"1":"0");
		if (isContract) {
			rsMap.put("contractId", _contractId);
		} else {
			rsMap.put("revId", _contractId);
		}
		rsMap.put("reason", _reason);
		rsMap.put("logId", _logId);
		return rsMap;
	}
	public static String getArrayResultJson(ArrayList<Map<String, String>> _list) {
		String result = "";
		// 拼接返回json
		try {
			Map<String, ArrayList<Map<String, String>>> rsMap = new HashMap<String, ArrayList<Map<String, String>>>();
			rsMap.put("result", _list);
			result = JSONObject.fromObject(rsMap).toString();
		} catch (Exception e) {
			result = "{\"result\":[{\"success\":\"0\",\"contractId\":\"\",\"logId\":\"\",\"reason\":\"拼接列表返回值出错\"}]}";
		}
		return result;
	}
}
