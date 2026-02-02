package com.kingdee.eas.custom.util.incomeDis;

import java.util.HashMap;

public class IncomeDisResult {
	
	public static String undo="-1";
	public static String noResult="0";
	public static String allSuccess="1";
	public static String allFailure="2";
	public static String partSuccess="3";
	
	public static String detailSuccess="1";
	public static String detailFailure="0";
	
	private String successCode;  //0未执行，1全部成功，2全部失败，3部分成功
	private String mainInfo;
	private HashMap<String,String[]> detailResult;
	
	public IncomeDisResult(){
		successCode=undo;
		mainInfo="未执行";
		detailResult=new HashMap<String, String[]>();
	}
	
	public void addInfo(String key,String success,String info){
		if(!detailResult.containsKey(key)){
			detailResult.put(key, new String[]{success,info});
		}
	}
	
	public void checkDetail(){
		int successCount=0;
		int failureCount=0;
		for(String key:detailResult.keySet()){
			String[] oneRs = detailResult.get(key);
			String oneSuccess=oneRs[0];
			if(oneSuccess.equals(detailSuccess)){
				successCount++;
			}
			else if(oneSuccess.equals(detailFailure)){
				failureCount++;
			}
		}
		
		if(successCount>0&&failureCount==0){
			successCode=allSuccess;
			mainInfo=successCount+"条数据全部处理成功";
		}
		else if(successCount==0&&failureCount>0){
			successCode=allFailure;
			mainInfo=failureCount+"条数据全部处理失败";
		}
		else if(successCount>0&&failureCount>0){
			successCode=partSuccess;
			mainInfo="部分成功，"+successCount+"条成功，"+failureCount+"条失败";
		}
		else if(successCount==0&&failureCount==0){
			successCode=noResult;
			mainInfo="没有数据处理结果";
		}
	}
	
	public void addMainInfo(String exInfo){
		mainInfo=mainInfo+"："+exInfo;
	}
	public void setMainInfo(String exInfo){
		mainInfo=exInfo;
	}
	public String getMainInfo(){
		return mainInfo;
	}	
	public void setSuccessCode(String _code){
		successCode=_code;
	}
	public String getSuccessCode(){
		return successCode;
	}
	public HashMap<String,String[]> getDetail(){
		return detailResult;
	}
}
