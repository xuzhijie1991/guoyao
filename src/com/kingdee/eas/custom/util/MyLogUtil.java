package com.kingdee.eas.custom.util;

import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MyLogUtil {
	
 private static boolean showLog=true;
 
 /**
  * 

 public static void write(String info,String _logId){
	 if(showLog){
		 try{
			 File myPath = new File("D:\\EleasingInterfaceRunningLog");
			 if(!myPath.exists()){
				 try{
					 myPath.mkdir();
					 System.out.println("fwt日志绝对路径："+myPath.getAbsolutePath());
				 }catch(Exception e){
					 myPath = new File("./myLog");
					 myPath.mkdir();
					 System.out.println("fwt日志绝对路径："+myPath.getAbsolutePath());
				 }
			 }
			 String fileName="Log"+new SimpleDateFormat("yyyyMMdd").format(new Date())+".txt";
			 FileWriter fw = new FileWriter(myPath + "\\" + fileName,true);
			 String logId=(_logId==null?"未获取日志实体":_logId);
			 String outValue="["+logId+"]:"+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date())+":"+info;
			 fw.write(outValue+"\n");
			 fw.close();
			 System.out.println(outValue);
		 }catch(Exception e){
			 System.out.println("fwt文件日志输出失败"+e.getMessage());
		 }
	 }
 }  
  * 
  * 
  */
 public static void write(String info,String _logId){
	 String logId=(_logId==null?"未获取日志实体":_logId);
	 String outValue="["+logId+"]:"+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date())+":"+info;
	 System.out.println(outValue);
 }
 public static void writeIncomeCalLog(String info,String contractId){
	 if(showLog){
		 try{
			 File myPath = new File("D:\\EASIncomeCalculateLog");
			 if(!myPath.exists()){
				 try{
					 myPath.mkdir();
					 System.out.println("fwt日志绝对路径："+myPath.getAbsolutePath());
				 }catch(Exception e){
					 myPath = new File("./myLog");
					 myPath.mkdir();
					 System.out.println("fwt日志绝对路径："+myPath.getAbsolutePath());
				 }
			 }
			 String fileName="IncomeLog"+new SimpleDateFormat("yyyyMMdd").format(new Date())+".txt";
			 FileWriter fw = new FileWriter(myPath + "\\" + fileName,true);
			 String logId=(contractId==null?"未获取合同ID":contractId);
			 String outValue="["+logId+"]:"+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date())+":"+info;
			 fw.write(outValue+"\n");
			 fw.close();
			 System.out.println(outValue);
		 }catch(Exception e){
			 System.out.println("fwt文件日志输出失败"+e.getMessage());
		 }
	 }
 }
 
 public static void writeIncomeCalLogEx(String info,String mainKey,String contractId){
	 if(showLog){
		 try{
			 File myPath = new File("D:\\EASIncomeCalculateLogEx");
			 if(!myPath.exists()){
				 try{
					 myPath.mkdir();
					 System.out.println("fwt日志绝对路径："+myPath.getAbsolutePath());
				 }catch(Exception e){
					 myPath = new File("./myLog");
					 myPath.mkdir();
					 System.out.println("fwt日志绝对路径："+myPath.getAbsolutePath());
				 }
			 }
			 String fileName="IncomeLog"+new SimpleDateFormat("yyyyMMdd").format(new Date())+".txt";
			 FileWriter fw = new FileWriter(myPath + "\\" + fileName,true);
			 String logId=(mainKey==null?"未生成测算标识":mainKey);
			 String contractShowStr=(contractId==null?"":"合同Id："+contractId);
			 String outValue="["+logId+"]["+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date())+"]["+contractShowStr+"]:"+info;
			 fw.write(outValue+"\n");
			 fw.close();
			 System.out.println(outValue);
		 }catch(Exception e){
			 System.out.println("fwt文件日志输出失败"+e.getMessage());
		 }
	 }
 }
 
}
