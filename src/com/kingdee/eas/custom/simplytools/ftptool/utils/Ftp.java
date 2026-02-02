 package com.kingdee.eas.custom.simplytools.ftptool.utils;
 
 public class Ftp
 {
   private String ipAddr;
   private Integer port;
   private String userName;
   private String pwd;
   private String path;
 
   public Ftp(String ipAdderss, String userName, String password, Integer port, String connPath)
   {
     this.ipAddr = ipAdderss;
     this.userName = userName;
     this.pwd = password;
     this.path = connPath;
     this.port = port;
   }
 
   public String getIpAddr() {
     return this.ipAddr;
   }
 
   public void setIpAddr(String ipAddr) {
     this.ipAddr = ipAddr;
   }
 
   public Integer getPort() {
     return this.port;
   }
 
   public void setPort(Integer port) {
     this.port = port;
   }
 
   public String getUserName() {
     return this.userName;
   }
 
   public void setUserName(String userName) {
     this.userName = userName;
   }
 
   public String getPwd() {
     return this.pwd;
   }
 
   public void setPwd(String pwd) {
     this.pwd = pwd;
   }
 
   public String getPath() {
     return this.path;
   }
 
   public void setPath(String path) {
     this.path = path;
   }
 }




//		 Location:           D:\工作\上海项目\浦房集团\三期\EAS\EAS\client-lib\FinancialCus_lib.jar	
// 	 Qualified Name:     com.kingdee.eas.custom.entity.Ftp		
// 	 JD-Core Version:    0.6.0		
