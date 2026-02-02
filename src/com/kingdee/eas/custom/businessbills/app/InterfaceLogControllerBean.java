package com.kingdee.eas.custom.businessbills.app;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.apache.log4j.Logger;
import org.apache.taglibs.standard.lang.jpath.adapter.Convert;

import javax.ejb.*;
import java.rmi.RemoteException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import com.kingdee.eas.fi.arap.util.DBUtil;
import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.base.codingrule.CodingRuleCollection;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.core.util.DbUtil;
import com.kingdee.eas.base.message.BMCMessageFactory;
import com.kingdee.eas.base.message.BMCMessageInfo;
import com.kingdee.eas.base.message.MsgBizType;
import com.kingdee.eas.base.message.MsgPriority;
import com.kingdee.eas.base.message.MsgStatus;
import com.kingdee.eas.base.message.MsgType;
import com.kingdee.eas.base.permission.UserFactory;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeCollection;
import com.kingdee.eas.custom.basedata.MoneyTypeFactory;
import com.kingdee.eas.custom.basedata.SettlementTypeCollection;
import com.kingdee.eas.custom.basedata.SettlementTypeFactory;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.EleasingFacadeFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogEntryInfo;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.interfaceType;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.EleasingInterfaceDealer;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringReader;
import java.lang.String;
import java.math.BigDecimal;

import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.ma.budget.CompareTyeEnum;
import com.kingdee.eas.scm.sm.pur.client.eventresource.EntryMaterialChange;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import freemarker.core._MiscTemplateException;

public class InterfaceLogControllerBean extends AbstractInterfaceLogControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.businessbills.app.InterfaceLogControllerBean");
    
    public static byte[] String2file(String json){
    	/*
    	byte[] buffer=null;
    	try{
    	File tmpFile = File.createTempFile("temp", ".txt");
     	BufferedReader bufferedReader =new BufferedReader(new StringReader(json));
    	BufferedWriter  bufferedWriter = new BufferedWriter(new FileWriter(tmpFile));
        char buf[] = new char[1024];         //字符缓冲区 
        int len; 
        while ((len = bufferedReader.read(buf)) != -1) { 
                bufferedWriter.write(buf, 0, len); 
        } 
        bufferedWriter.flush(); 
        bufferedReader.close(); 
        bufferedWriter.close(); 
        
        buffer=null;
        FileInputStream fis = new FileInputStream(tmpFile);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        byte[] b = new byte[1024];
        int n;
        while ((n = fis.read(b)) != -1)
        {
            bos.write(b, 0, n);
        }
        fis.close();
        bos.close();
        buffer = bos.toByteArray();
        tmpFile.deleteOnExit();
    	}catch(Exception e){
    		throw new Exception("字符串转换二进制文件失败"+e.getMessage());
    	//com.kingdee.eas.util.client.MsgBox.showWarning("字符串转换二进制文件失败"+e.getMessage());
    
    	}
    	return buffer;*/
    	byte[] buffer=null;
    	try{
    		
    	buffer=	json.getBytes("GBK");
    	}catch(Exception e){}
    	
    	return buffer;
    }
    
    public static  String file2String(byte[] file)throws Exception{
    	/*
    	String rs=null;
        try{
            OutputStream stream = null;
        	File tmpFile = File.createTempFile("temp", ".txt");
        	stream = new FileOutputStream(tmpFile);
            stream.write(file);
           
            BufferedReader br = null;
            StringBuffer sb = null;
            
            br = new BufferedReader(new InputStreamReader(new FileInputStream(tmpFile),"GBK")); 
            sb = new StringBuffer();
            String line = null;
            while((line = br.readLine()) != null) {
                sb.append(line);
            }
            
           rs=new String(sb);
            tmpFile.deleteOnExit();
            br.close();
            stream.close();
            }catch(Exception e){ 
            	//com.kingdee.eas.util.client.MsgBox.showWarning("二进制文件转换字符串失败"+e.getMessage());
            	throw new Exception("二进制文件转换字符串失败"+e.getMessage());
            }
    	
    	return rs;*/
   	 String str =null;
	 try{
	 str=new String(file, "GBK");
	 }catch(Exception e){}
	 return str;
    }
    
    
    
    @Override
    protected boolean _genInterfaceLog(Context ctx, String json,
    		String reasonJson, String errorType, String bizType,
    		String billType, boolean isSuccess, boolean isPartSuccess,
    		String description,String _logId,String _mainLogId, String bizSysNo) throws BOSException {
    	//保存日志
    	boolean success=false;
        	
       //2020-02-17 功能修改，解析日志全部移动至update，此方法仅创建保存原始报文的info

      String logId=null; 
    	//判断是更新日志还是新增日志  更新日志会从CTX传入旧ID 
        //2019-09-26 调整逻辑，即使是新增日志，也会从外部先生成好指定ID，需要实际查询后判断ID是否存在
    	//2024-08-13 不从CTX中取了，直接参数指定
        logId=_logId;
      
        try{
        	
        InterfaceLogInfo ii=null;
        InterfaceLogInfo im=null;
        if(logId!=null){
        InterfaceLogCollection ic=InterfaceLogFactory.getLocalInstance(ctx).getInterfaceLogCollection("where id='"+logId+"'");   
        if(ic.size()>0)  //生成日志时，该ID已经存在？不应该出现的情况
        {  
        	//不应该出现的情况
        	ii=ic.get(0);       
        }
        else{//外部预先生成LOGID的情况    
        	ii=new InterfaceLogInfo();
            ii.setId(BOSUuid.read(logId));	
        }
        }
        else{  //生成日志时未指定ID
            //不应该出现的情况
        	ii=new InterfaceLogInfo();
        }
  
        //开始封装
        //由于某些报文会包含有多条不同合同编码，网银编码，甚至业务场景也不同的数据，不能以一条日志处理，所以这种情况自动根据合同或者网银或者业务场景分组，生成子日志，在子日志中处理单一场景
        if(_mainLogId!=null){ //生成指定日志的子日志   
        	
            InterfaceLogCollection ic=InterfaceLogFactory.getLocalInstance(ctx).getInterfaceLogCollection("where id='"+_mainLogId+"' and isSub='0' ");   
            if(ic.size()>0)
            {  
            	//应该只有一个
            	im=ic.get(0);       
            }
            else{
                //有问题
            	throw new Exception("生成子日志时传入的主日志ID"+_mainLogId+"不存在");
            }
        	ii.setIsSub(true);
        	ii.setMainNumber(im.getNumber());
        	
        	ii.setJsonFile(InterfaceLogControllerBean.String2file(json));  //这里是被拆分后的报文
            ii.setReasonFile(InterfaceLogControllerBean.String2file("报文未执行"));
            ii.setErrorReason("报文未执行");
        	//其他重要信息和主日志一致
        	ii.setBizDate(im.getBizDate());
        	ii.setRevDate(im.getRevDate());
        	ii.setEleasingCode(im.getEleasingCode());
        	ii.setBizSys(im.getBizSys());
        	ii.setBizTypeEnum(im.getBizTypeEnum());
        	ii.setIp(im.getIp());
            ii.setIsTest(im.isIsTest());
        }
        else{
        	
        	ii.setIsSub(false);
        	ii.setMainNumber(null);
        

            ii.setJsonFile(InterfaceLogControllerBean.String2file(json));  //这里是原始的报文
            ii.setReasonFile(InterfaceLogControllerBean.String2file("报文未执行"));
            ii.setErrorReason("报文未执行");
            
            Date receDate=null;
        	if(ctx.getUserDefineFieldKeySet().contains("runTime"))
        	{
        		Object obj = ctx.get("runTime");
        		if(obj instanceof Timestamp)
        		{
        			receDate=(Date)ctx.get("runTime");
        		
        		}
        		else if(obj instanceof Date){
        			receDate=(Date)ctx.get("runTime");	
        		}
        		else{
        			receDate=new Date();
        		}
        	}
        	else{
        		receDate=new Date();
             }
            
            if(ii.getBizDate()==null){
                ii.setBizDate(receDate);
            }
            ii.setRevDate(receDate);
            ii.setEleasingCode(description);//描述字段用来暂存eleasingCode
            ii.setBizSys(SourceSysFactory.getLocalInstance(ctx).getSourceSysCollection("where number = '" + bizSysNo +"'").get(0));
            if(bizType!=null)
            {
            	if(bizType.equals("contractBase")){
            		ii.setBizTypeEnum(interfaceType.contractBase);

            	}else  if(bizType.equals("rentBill")){
            		ii.setBizTypeEnum(interfaceType.rentBill);
            		
            		
            	}else  if(bizType.equals("fundBill")){
            		ii.setBizTypeEnum(interfaceType.fundBill);
            		
            		
            	}else  if(bizType.equals("preBill")){
            		ii.setBizTypeEnum(interfaceType.preBill);
            		
            		
            	}else  if(bizType.equals("payConfirm")){
            		ii.setBizTypeEnum(interfaceType.payConfirm);
        		
            	}
            	else if(bizType.equals("closeAccount")){
            		ii.setBizTypeEnum(interfaceType.closeAccount);
            		
            	}
            	else if(bizType.equals("interestRateChange"))
            	{
            		ii.setBizTypeEnum(interfaceType.interestRateChange);
            	}
            	else if(bizType.equals("marginDeduction")){
            		ii.setBizTypeEnum(interfaceType.marginDeduction);
            	}
            	else if(bizType.equals("putPayment")){
            		ii.setBizTypeEnum(interfaceType.putPayment);
            	}
            	else if(bizType.equals("contractState")){
            		
            		ii.setBizTypeEnum(interfaceType.contractState);
            	}
            	else{
            		ii.setBizTypeEnum(interfaceType.other);
            	}      
            }
            else{
            	ii.setBizTypeEnum(interfaceType.other);
            }
            ii.setIp(ctx.getClientHostIP());
          
           
        }//新增主日志的情况结束
        
        
            //测试：指定重复ID
            //ii.setId(BOSUuid.read("a2zS0XUjSKShdQUsVJnSm6dtSDI="));
        
            //初始化日志记录字段：报文原文，接口类型，状态，IP，接收日期 ,eleasing交易码
            try{
            	
            _save(ctx,ii);
            }catch(Exception e){
            	_save(ctx,ii);//必须保证这个保存成功，极小概率失败了就再调用一次 （真的有效吗？）
            } 
            success=true;
            
            /*
        	try{
            	BMCMessageInfo msg=new BMCMessageInfo();
            	msg.setReceiver("user");
            	msg.setTitle("原始日志接收成功");
            	msg.setBody("接收日志成功，日志编码"+ii.getNumber());
            	msg.setSender("EleasingUser");
            	msg.setType(MsgType.NOTICE);
            	msg.setBizType(MsgBizType.FORWARN);
            	msg.setStatus(MsgStatus.UNREADED);
            	msg.setPriority(MsgPriority.LOW);     
            	BMCMessageFactory.getLocalInstance(ctx).addnew(msg);
            	}catch(Exception ee){
            		 //这里出错真的无解了	
            	}
            */
        }catch(Exception e){
       
        	System.out.println(bizType+"保存原始日志失败"+e.getMessage());
        	//暂且发个站内信告知
        	try{
        	BMCMessageInfo msg=new BMCMessageInfo();
           	msg.setReceiver(UserFactory.getLocalInstance(ctx).getUserInfo("where number='user'").getId().toString());
        	msg.setSendTime(new Timestamp(System.currentTimeMillis()));
           	msg.setTitle("保存原始日志失败");
        	msg.setBody(bizType+"报文交易码:"+description+"保存原始日志失败"+e.getMessage());
        	msg.setSender("EleasingUser");
        	msg.setType(MsgType.NOTICE);
        	msg.setBizType(MsgBizType.FORWARN);
        	msg.setStatus(MsgStatus.UNREADED);
        	msg.setPriority(MsgPriority.HIGH);     
        	BMCMessageFactory.getLocalInstance(ctx).addnew(msg);
        	}catch(Exception ee){
        		 //这里出错真的无解了	
        	}
        	
        }
    	return success;
    
    }
    
    
    //创建日志和更新日志分开
    @Override
    protected boolean _updateInterfaceLog(Context ctx, String logId,
    		String json, String reasonJson, String errorType, String bizType,
    		String billType, boolean isSuccess, boolean isPartSuccess,
    		String description) throws BOSException {
    	//传入json不需要使用，直接根据logId取到原日志json
    	//保存日志
    	boolean success=false;
    	 	
    	
  	   JSONObject jobj=null;
 	   try{
 		 jobj= JSONObject.fromObject(reasonJson);
 	   }catch(Exception e){	
 		 jobj=null;
 	   }
 	   String reason="";
      if(jobj!=null){  //从两种不同封装的resultJson中获取错误信息
 	   Map<String,String> map=jobj;
                 if(map.containsKey("result")){
                       	 
               	    JSONArray reusltArray=JSONArray.fromObject(map.get("result"));
               	    Object[] s=reusltArray.toArray();
               	    ArrayList<String> reasonList=new ArrayList<String>();
               	    
               	    for(int i=0;i<s.length;i++){ 
               	        
               	    	//for(int i=0;i<s.length;i++){
               	    	Map<String,String> a	=JSONObject.fromObject(s[i]);
               	        //明细类直接取第一条就行了，反正每条都一样
               	    	//2020-02-13 明细信息可能每条不一样了，当然也可能一样，去除重复拼接
               	    	
               	    	if(a.containsKey("reason")){
               	    		String detailReason=(String)a.get("reason");
                          if(!reasonList.contains(detailReason)){
                        	  reasonList.add(detailReason);
                        	  
              	    		if(reason.equals("")){
               	    			reason=	detailReason;
               	    		}
               	    		else{
               	    		reason=reason+"\n"+detailReason;
               	    		}
                        	  
                          }
               	    	}
               	    	//}
               	    }
               	  
      
                 }
                 else if(map.containsKey("reason")){
                         	reason=(String)map.get("reason");
               }
      }

        try{ 
        InterfaceLogInfo ii=null;
        if(logId!=null){
        InterfaceLogCollection ic=InterfaceLogFactory.getLocalInstance(ctx).getInterfaceLogCollection("where id='"+logId+"'");
        if(ic.size()>0)
        {         
        	ii=ic.get(0);  
        }
        else{
            throw new Exception("ID为"+logId+"的日志记录不存在");
        }
        }
        else{
        }
        //必须确保logId一定要找到才能更新
        
       String getJson=file2String(ii.getJsonFile());
      //开始封装
            //ii.setJsonFile(InterfaceLogControllerBean.String2file(json));  //原始报文不需要更新
            ii.setReasonFile(InterfaceLogControllerBean.String2file(reason));//这里是全部的反馈信息
            if(reason.length()>255){
            	ii.setErrorReason(reason.substring(0, 254));	//如果错误信息太长，压缩到255字
            }
            else{
            ii.setErrorReason(reason);  
            }
            
             //接收日期无需更新
            ii.setDescription(description);
           
            ii.setIsSuccess(isSuccess);
            ii.setIsPartSuccess(isPartSuccess);
            if(isPartSuccess)
            {
            	ii.setIsSuccess(isPartSuccess);//部分成功视为成功
            }
            ii.setBillType(billType);
            
            //bizType理论上不会更新
            
            
            if(errorType.equals("split")){
            	ii.setErrorType("拆分执行报文");
            	ii.setIsShowError(false);
            }
            else{
            ii.setErrorType(errorType);
            if(errorType.equals("对照信息缺失")){
            	ii.setIsShowError(true);
            }
            else{
            	ii.setIsShowError(false);
            }
            }
            
            ii.setIsRedo(false);
           
            //IP还是更新一下比较好
            ii.setIp(ctx.getClientHostIP());
            
            genEntry(ctx,ii,getJson,ii.getBizTypeEnum().getValue());
            
            _save(ctx,ii);
            success=true;
            
            /*
        	try{
            	BMCMessageInfo msg=new BMCMessageInfo();
               	msg.setReceiver(UserFactory.getLocalInstance(ctx).getUserInfo("where number='user'").getId().toString());
               	msg.setSendTime(new Timestamp(System.currentTimeMillis()));
               	msg.setTitle("执行报文更新日志成功");
            	msg.setBody("执行报文更新日志成功，日志编码："+ii.getNumber());
            	msg.setSender("EleasingUser");
            	msg.setType(MsgType.NOTICE);
            	msg.setBizType(MsgBizType.FORWARN);
            	msg.setStatus(MsgStatus.UNREADED);
            	msg.setPriority(MsgPriority.LOW);     
            	IObjectPK pk = BMCMessageFactory.getLocalInstance(ctx).addnew(msg);
            	System.out.println("消息发送成功"+pk.toString());
            	}catch(Exception ee){
            		 //这里出错真的无解了	
              }*/
            
        }catch(Exception e){
        //这里出错真的无解了
        	System.out.println(bizType+"更新日志失败"+e.getMessage());
        }
    	return success;
    }
    
    
    
    private void genEntry(Context ctx,InterfaceLogInfo ii,String json,String bizType)
    {
        //有个反人类需求居然要我在收日志的时候就解析出一些信息仅供核对检查 
        ii.getEntry().clear();
        if(bizType.equals("contractBase"))//单条的，合同信息接口，合同状态变更
        {
        	InterfaceLogEntryInfo iie=new InterfaceLogEntryInfo();
        	iie.setId(BOSUuid.create(iie.getBOSType()));
            iie.setDate(ii.getRevDate()==null?new Date():ii.getRevDate());
            iie.setInterfaceType(ii.getBizTypeEnum());
            iie.setBusinessScenario(null);
        	JSONObject obj=null;
    	   try{
    		 obj= JSONObject.fromObject(json);
    		 Map<String,String> map=obj;

              String changeType=Convert.toString(map.get("changeType"));
              String status=Convert.toString(map.get("contractStatus"));
              String bizEvent="";
              String fiEvent="";
              if(changeType.equals("1")){
            	  bizEvent="合同起租";
            	  fiEvent="合同起租";
              }
              else if(changeType.equals("0")){
            	  bizEvent="合同新增";
            	  if(status.equals("21")){
            	  fiEvent="合同签约";}
            	  else if(status.equals("31")){
            	  fiEvent="合同起租";
            	  }
            	  else if(status.equals("102")){
            	   fiEvent="合同撤销";
            	  }
            	  else if(status.equals("103")){
               	   fiEvent="合同结束";
               	  }
            	  else {
               	   fiEvent="合同状态："+status;
               	  }
              }
              else{
            	  if(changeType.equals("2")){
            		  bizEvent="承租人变更"; 
            	  }
            	  else if(changeType.equals("3")){
            		  bizEvent="租金日变更"; 
            	  }
                  else if(changeType.equals("4")){
                	  bizEvent="提前结清";
            	  }
                  else if(changeType.equals("5")){
                	  bizEvent="展期";
                  }
                  else if(changeType.equals("6")){
                	  bizEvent="租金金额变更";
                  }
                  else if(changeType.equals("7")){
                	  bizEvent="其他变更";
                  }
                  else { throw new Exception("不可识别的变更类型"+changeType);
                  }
            	  fiEvent="合同变更";
              }
              iie.setBizEvent(bizEvent);
              iie.setFiEvent(fiEvent);
              iie.setContractNumber(Convert.toString(map.get("contractNumber")));     		 
              iie.setCustomer(Convert.toString(map.get("tenantName")));
              iie.setCostType("");
              iie.setAmount(null);
              iie.setRemark("");
    	   }catch(Exception e){	
    	      iie.setSpare1("合同信息接口解析失败:"+e.getMessage());
       	   }
    	   ii.getEntry().add(iie);
        }
        else if(bizType.equals("contractState")){
        	InterfaceLogEntryInfo iie=new InterfaceLogEntryInfo();
        	iie.setId(BOSUuid.create(iie.getBOSType()));
        	iie.setDate(ii.getRevDate()==null?new Date():ii.getRevDate());
            iie.setInterfaceType(ii.getBizTypeEnum());
           
        	JSONObject obj=null;
    	   try{
    		 obj= JSONObject.fromObject(json);
    		 Map<String,String> map=obj;
             String status=Convert.toString(map.get("contractStatus"));
             if(status.equals("102")){
            	 iie.setBizEvent("合同撤销");
          	  }
          	  else if(status.equals("103")){
          		 iie.setBizEvent("合同结束");
             	  }
            
             iie.setFiEvent("合同状态变更");
             iie.setContractNumber(Convert.toString(map.get("contractNumber")));  
    	   }catch(Exception e){	
     	      iie.setSpare1("合同状态变更接口解析失败:"+e.getMessage());
        	   }
     	   ii.getEntry().add(iie);
        	
        }
    	else if(bizType.equals("closeAccount"))
    	{
    		InterfaceLogEntryInfo iie=new InterfaceLogEntryInfo();
    		iie.setId(BOSUuid.create(iie.getBOSType()));
    		iie.setDate(ii.getRevDate()==null?new Date():ii.getRevDate());
              iie.setInterfaceType(ii.getBizTypeEnum());
          	   JSONObject obj=null;
         	   try{
         		 obj= JSONObject.fromObject(json);
         		  Map<String,String> map=obj;
         		 iie.setRemark("期间："+Convert.toString(map.get("period"))+"，公司："+Convert.toString(map.get("companyId")));
         		iie.setFiEvent(Convert.toString(map.get("isClose")).equals("1")?"关账":"反关账");
         	   }catch(Exception e){	
                 iie.setSpare1("关账解析失败"+e.getMessage());
         	   }
              iie.setBizEvent("关账");
              ii.getEntry().add(iie);
    	}
    	else if(bizType.equals("interestRateChange")){ //array套info再套entries的
    		 Object[] adjustObjects=null;
            try{
        	    JSONArray adjustJson=JSONArray.fromObject(json);
        	    adjustObjects=adjustJson.toArray();

             for(int i=0;i<adjustObjects.length;i++)
             {
            	 String adjustObjStr=adjustObjects[i].toString();
            	 Map<String,String> billMap=JSONObject.fromObject(adjustObjStr);
    		
            	 Object[] adjustEntryObjects=null;
            	  JSONArray adjustEntryJson=JSONArray.fromObject(billMap.get("entries"));
              	   adjustEntryObjects=adjustEntryJson.toArray();
              	 String contractId=Convert.toString(billMap.get("contractId"));
              	   TenantContractInfo ti=null;
                   TenantContractCollection tc= TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,tenant.*,company.* where isLast=1 and  eleasingId='"+contractId+"'");
                   if(tc.size()>0){
                   ti=tc.get(0);
                   }
              	   
              	   for(int j=0;j<adjustEntryObjects.length;j++)
                   {
              		  String adjustEntryObjStr=adjustEntryObjects[j].toString();
                   	  Map<String,String> entryMap=JSONObject.fromObject(adjustEntryObjStr);
                  	 InterfaceLogEntryInfo iie=new InterfaceLogEntryInfo();
                  	iie.setId(BOSUuid.create(iie.getBOSType()));
                  	iie.setDate(ii.getRevDate()==null?new Date():ii.getRevDate());
                     iie.setInterfaceType(ii.getBizTypeEnum());      
                     iie.setBizEvent("调息");
                     iie.setFiEvent("调息");
                     iie.setContractNumber(ti.getNumber());
                     iie.setCustomer(ti.getTenant().getName());
                     iie.setCostType("租金");
                     iie.setAmount(new BigDecimal(Convert.toString(entryMap.get("appRent"))));
                     iie.setRemark(Convert.toString(entryMap.get("issue")));
                     
           		    ii.getEntry().add(iie); 
                   }

             }
             
            }catch(Exception e){
            	 InterfaceLogEntryInfo iie=new InterfaceLogEntryInfo();
            	 iie.setId(BOSUuid.create(iie.getBOSType()));
            	 iie.setDate(ii.getRevDate()==null?new Date():ii.getRevDate());
       		     iie.setInterfaceType(ii.getBizTypeEnum());
       		     iie.setBizEvent("调息");
       		     iie.setSpare1("调息解析失败"+e.getMessage());
       		     ii.getEntry().add(iie);
             }
    	}
        else{  //多条的
        	String bizEvent="";
        	
        	
      	   JSONObject obj=null;
     	   try{
     		 obj= JSONObject.fromObject(json);
     		Map<String,String> map=obj;
        	JSONArray entryJson=JSONArray.fromObject(map.get("details"));
        	Object[] entryObjs=null;
        	entryObjs =entryJson.toArray();
        	for(int i=0;i<entryObjs.length;i++){
        	 InterfaceLogEntryInfo iie=new InterfaceLogEntryInfo();
        	 iie.setId(BOSUuid.create(iie.getBOSType()));
        	 BigDecimal punish=BigDecimal.ZERO;	
        	 	 
        	 	 
  	  	     String entryObjStr=entryObjs[i].toString();
    	     Map<String,String> entryMap=JSONObject.fromObject(entryObjStr);
             if(entryMap.keySet().contains("businessScenarios"))
             {
          	   String bs=Convert.toString(entryMap.get("businessScenarios"));
        		 if(bs.equals("1")){
        			iie.setBusinessScenario(BusinessScenariosEnum.marginDeduction); 
       			
       		 }
       		 else if(bs.equals("2")){
       			iie.setBusinessScenario(BusinessScenariosEnum.rentRev);
       		 }
       		 else if(bs.equals("3")){
       			iie.setBusinessScenario(BusinessScenariosEnum.fundRev); 
       		 }
       		 else if(bs.equals("4")){
       			iie.setBusinessScenario(BusinessScenariosEnum.firstDelivery);
       			
       		 }
       		 else if(bs.equals("5")){
       			iie.setBusinessScenario(BusinessScenariosEnum.fundPay); 
       		
       		 }
       		 else if(bs.equals("6")){
       			iie.setBusinessScenario(BusinessScenariosEnum.bankAdvance); 
       		 }
       		 else if(bs.equals("7")){
       			 iie.setBusinessScenario(BusinessScenariosEnum.bankRefund);
       		 }
             }
    	     if(entryMap.containsKey("bankCash")){
    	    	 
    	    	 iie.setBankCash(entryMap.get("bankCash"));
    	     }
    	     
    	     String contractNumber=Convert.toString(entryMap.get("contractNumber"));
        	   TenantContractInfo ti=null;
               TenantContractCollection tc= TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,tenant.*,company.* where isLast=1 and  number='"+contractNumber+"'");
               if(tc.size()>0){
               ti=tc.get(0);
               }
              if(iie.getBusinessScenario()!=null&&iie.getBusinessScenario().equals(BusinessScenariosEnum.bankAdvance)){
            	  iie.setCostType("预收");
            	  iie.setRemark("电汇");
                  if(entryMap.containsKey("amount")){
                      iie.setAmount(new BigDecimal(Convert.toString(entryMap.get("amount"))));
                      }
              }
              else if(iie.getBusinessScenario()!=null&&iie.getBusinessScenario().equals(BusinessScenariosEnum.bankRefund)){
               	  iie.setCostType("退款");
            	  iie.setRemark("电汇");
                  if(entryMap.containsKey("refundAmount")){
                      iie.setAmount(new BigDecimal(Convert.toString(entryMap.get("refundAmount"))));
                      }
              }
              else{
               String costTypeNumber=Convert.toString(entryMap.get("feeType"));
         	  String payTypeStr="";
        	  
         	  if(ii.getBizTypeEnum().getValue().equals("payConfirm")){
         		 payTypeStr="付款";    
         	  }
         	  else{
         	  String payType=Convert.toString(entryMap.get("payType"));
        	  if(payType.equals("pay_type_in"))
        	  {           		 
        		  payTypeStr="收款";
              }else if(payType.equals("pay_type_out")){
           		  payTypeStr="付款";            		  
        	  }
              else{
            	  payTypeStr="未知收款方向"; 
              }
         	  }
               if(iie.getBusinessScenario()!=null&&iie.getBusinessScenario().equals(BusinessScenariosEnum.marginDeduction)){
            	   if(payTypeStr.equals("收款")){
            		   iie.setCostType("租金");
            		   iie.setRemark("保证金抵扣收入");
            	   }
            	   else if(payTypeStr.equals("付款")){
            		   iie.setCostType("保证金");
            		   iie.setRemark("保证金抵扣出");
            	   }
            	   else{
            		   iie.setCostType("可能是租金");
            		   iie.setRemark("保证金抵扣payType未提供，无法识别收付方向");
            	   }
            	   
                   if(entryMap.containsKey("amount")){
                       iie.setAmount(new BigDecimal(Convert.toString(entryMap.get("amount"))));
                       }
               }
               else if(iie.getBusinessScenario()!=null&&iie.getBusinessScenario().equals(BusinessScenariosEnum.firstDelivery)){
            	   if(payTypeStr.equals("付款")){
                	   CostTypeInfo ci=null;
                	   MoneyTypeCollection mc=MoneyTypeFactory.getLocalInstance(ctx).getMoneyTypeCollection("select *,costType.* where number='"+costTypeNumber+"' and payWayStr='"+payTypeStr+"'"); 
                    ci=mc.get(0).getCostType();
                    iie.setCostType(ci.getName());
                    if(entryMap.containsKey("payFund")){
                    String payFundStr=entryMap.get("payFund");
                    if(payFundStr!=null&&!payFundStr.equals("")){
                	SettlementTypeCollection sc=SettlementTypeFactory.getLocalInstance(ctx).getSettlementTypeCollection("select *,payFund.* where number='"+payFundStr+"'");
                    if(sc.size()>0){
                    iie.setRemark(sc.get(0).getPayfund().getName());
                    }
                    else{
                    	iie.setRemark("找不到payFund:"+payFundStr);
                    }
                    }}
            	   }
            	   else if(payTypeStr.equals("收款")){
                	   CostTypeInfo ci=null;
                	   MoneyTypeCollection mc=MoneyTypeFactory.getLocalInstance(ctx).getMoneyTypeCollection("select *,costType.* where number='"+costTypeNumber+"' and payWayStr='"+payTypeStr+"'"); 
                       ci=mc.get(0).getCostType();
            		   if(ci==null){//找不到则为租金，否则可能是保证金
                       iie.setCostType("租金");
            		   }
            		   else{
            			   iie.setCostType(ci.getName());   
            		   }
            		   iie.setRemark("坐扣");
            	   }
            	   else{
            		   iie.setCostType("未知款项");
            		   iie.setRemark("资金投放payType未提供，无法识别收付方向"); 
            	   }
                   if(entryMap.containsKey("amount")){
                       iie.setAmount(new BigDecimal(Convert.toString(entryMap.get("amount"))));
                       }  
               }
               else if(iie.getBusinessScenario()==null||!iie.getBusinessScenario().equals(BusinessScenariosEnum.rentRev)){
            	   CostTypeInfo ci=null;
            	   MoneyTypeCollection mc=MoneyTypeFactory.getLocalInstance(ctx).getMoneyTypeCollection("select *,costType.* where number='"+costTypeNumber+"' and payWayStr='"+payTypeStr+"'"); 
                ci=mc.get(0).getCostType();
                iie.setCostType(ci.getName());
                if(entryMap.containsKey("payFund")){
                String payFundStr=entryMap.get("payFund");
                if(payFundStr!=null&&!payFundStr.equals("")){
            	SettlementTypeCollection sc=SettlementTypeFactory.getLocalInstance(ctx).getSettlementTypeCollection("select *,payFund.* where number='"+payFundStr+"'");
                if(sc.size()>0){
                iie.setRemark(sc.get(0).getPayfund().getName());
                }
                else{
                	iie.setRemark("找不到payFund:"+payFundStr);
                }
                }}
                
                if(entryMap.containsKey("amount")){
                    iie.setAmount(new BigDecimal(Convert.toString(entryMap.get("amount"))));
                    }
               }
               else{ //租金收款
            	   iie.setCostType("租金");
            	   iie.setRemark(entryMap.get("issue"));
                   if(entryMap.containsKey("revRent")){
                       iie.setAmount(new BigDecimal(Convert.toString(entryMap.get("revRent"))));
                   }
					if(entryMap.containsKey("contingent")){
						String contingent=entryMap.get("contingent");
						if (contingent!=null&&contingent.equals("1")) {
				           iie.setCostType("或有租金");
						}
					}
                   if(entryMap.containsKey("revPunish")){
                	 try{
                		 punish =new BigDecimal(Convert.toString(entryMap.get("revPunish")));
                	 }catch(Exception e){
                		 punish=BigDecimal.ZERO;
                	 }
                   }
                   
               }
              }
            	   
              iie.setDate(ii.getRevDate()==null?new Date():ii.getRevDate());
             iie.setInterfaceType(ii.getBizTypeEnum());      
  
             iie.setBizEvent(ii.getBizTypeEnum().getAlias());
             
             if(bizType.equals("payConfirm")||bizType.equals("marginDeduction")||bizType.equals("putPayment")){
            	 iie.setFiEvent(ii.getBizTypeEnum().getAlias());
             }
             else if(iie.getBusinessScenario()!=null){
             iie.setFiEvent(iie.getBusinessScenario().getAlias());
             }
             else{
            	 iie.setFiEvent("未知财务事件");
             }
             iie.setContractNumber(contractNumber);
             if(ti!=null){
             iie.setContractNumber(contractNumber);
             iie.setCustomer(ti.getTenant().getName());
             }
             else{
               if(entryMap.containsKey("revObjectName")&&entryMap.get("revObjectName")!=null) 	 
               {
            	   iie.setCustomer(Convert.toString(entryMap.get("revObjectName")));
               }
             }
            
            if(iie.getAmount()!=null&&iie.getAmount().compareTo(BigDecimal.ZERO)!=0){ 
   		    ii.getEntry().add(iie);
            }
        	//处理罚息
   		    if(punish.compareTo(BigDecimal.ZERO)>0){
   		    InterfaceLogEntryInfo piie=(InterfaceLogEntryInfo) iie.clone();
   		     piie.setId(BOSUuid.create(piie.getBOSType()));
   		     piie.setCostType("罚息");
   		     piie.setAmount(punish);
   		     ii.getEntry().add(piie);
   		    }
           }
       	   }catch(Exception e){	
       	  	 InterfaceLogEntryInfo iie=new InterfaceLogEntryInfo();
       	     iie.setId(BOSUuid.create(iie.getBOSType()));
       	     iie.setDate(ii.getRevDate()==null?new Date():ii.getRevDate());
   		     iie.setInterfaceType(ii.getBizTypeEnum());  
   		     iie.setSpare1(ii.getBizTypeEnum().getAlias()+"解析失败"+e.getMessage());
   		     ii.getEntry().add(iie);
     	   }
        	
        }
    	
    }
    
    
    @Override
    protected IObjectValue _redo(Context ctx, IObjectValue model)
    		throws BOSException {
    	// TODO Auto-generated method stub
    	//EleasingFacadeFactory.getLocalInstance(ctx).test("");
        //  if(true){
        //	return model;
        //  }
    	
    	InterfaceLogInfo ii=(InterfaceLogInfo)model;
   	
    	try{
    	if(ii.getNumber()==null||ii.getNumber().equals(""))
    	{
    		
    		
    		CodingRuleCollection codingCollection = CodingRuleFactory.getLocalInstance(ctx).getCodingRuleCollection("where isEnabled='1' and businessObjectID='"+ii.getBOSType().toString()+"'");//编码规则id
    		if(codingCollection.size()>0){
    		String number= CodingRuleManagerFactory.getLocalInstance(ctx).getNumber(ii,codingCollection.get(0));
    		ii.setNumber(number);
    		}
    	}
    	IObjectPK pk = super.save(ctx, ii);
    	
    	//重新执行前，把原日志可能存在的子日志全删了
        FilterInfo fi=new FilterInfo();
        fi.getFilterItems().add(new FilterItemInfo("mainNumber",ii.getNumber(),CompareType.EQUALS));
        fi.getFilterItems().add(new FilterItemInfo("isSub",true,CompareType.EQUALS));
        InterfaceLogFactory.getLocalInstance(ctx).delete(fi);	
    	
    	}catch(Exception e){
    		throw new BOSException(e.getMessage());   		
    	}
    	if(ii.getRevDate()!=null){
    		ctx.put("runTime", ii.getRevDate());
    		ctx.put("revDate", ii.getRevDate());
    	}
    	else if(ii.getCreateTime()!=null){
    		
    		ctx.put("runTime", ii.getCreateTime());
    		ctx.put("revDate", ii.getCreateTime());
    	}
    	
    	
    	//重调接口
    	//if(ii.getId()!=null){
    	//ctx.put("logId", ii.getId().toString());
    	//ctx.put("redoLogId", ii.getId().toString());
    	//}
    	
    	if(ii.getJsonFile()!=null){
    		String testJson="";
    	try{
    	 testJson=file2String(ii.getJsonFile());
     	}catch(Exception e){
    		throw new BOSException("日志文件转码失败:"+e.getMessage());
    	}
     	
    	String resultJson="";
    	//String type=ii.getBizType()==null?"":ii.getBizType();
    	String type=ii.getBizTypeEnum()==null?"":ii.getBizTypeEnum().getValue().toString();
    	String bizSysNo = ii.getBizSys() == null?"": BizUpdateUtils.getBizSysNo(ctx, ii.getBizSys().getId().toString());
    	//构建调用参数
    	EleasingFacadeParm p=new EleasingFacadeParm(testJson,ii.getEleasingCode(), bizSysNo, type,EleasingFacadeUtil.getInterfaceNameByNumber(type));
    	
    	//重调接口时，设置srcLogId
    	if(ii.getId()!=null){
    	p.setSrcLogId(ii.getId().toString());
    	//重新调用接口时，创建新的日志实体
    	
    	if(ii.isIsTest()){
    	p.setNeedCreateLogEntityWhenRedo(false);	
    	}
    	else{
    	p.setNeedCreateLogEntityWhenRedo(true);
    	}
    	}
    	
    	//银行科目发起不需要校验用户
		if(model.containsKey("bankAccount")){
			 p.setNeedCheckUser(false);
		}
    	
		p.setWebServices(false);
		p.setNeedCreateLogEntityWhenRedo(false);
		
		
    	EleasingInterfaceDealer dealer=new EleasingInterfaceDealer(ctx,p);    
    	resultJson=dealer.doWork();
    	System.out.println(resultJson);
    	 
    	/*
    	if(type.equals("contractBase")){
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).contractBase(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
    		
    		
    	}else  if(type.equals("rentBill")){
    		if(model.containsKey("bankAccount")){
    			ctx.put("bankAccount", true);
    		}
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).rentBill(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
    		
    		
    	}else  if(type.equals("fundBill")){
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).fundBill(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
    		
    		
    	}else  if(type.equals("preBill")){
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).preBill(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
    		
    		
    	}else  if(type.equals("payConfirm")){
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).payConfirm(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
		
    	}
    	else if(type.equals("closeAccount")){
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).closeAccount(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
    		
    	}
    	else if(type.equals("interestRateChange"))
    	{
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).interestRateChange(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
    	}
    	else if(type.equals("marginDeduction")){
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).marginDeduction(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
    	}
    	else if(type.equals("putPayment")){
    		//为了来自银行科目的调用不校验
    		if(model.containsKey("bankAccount")){
    			ctx.put("bankAccount", true);
    		}
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).putPayment(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
    	}
    	else if(type.equals("contractState")){
    		resultJson=EleasingFacadeFactory.getLocalInstance(ctx).contractState(testJson,ii.getEleasingCode());
            System.out.println(resultJson);
    	}
    	else{
    		resultJson="未识别的业务类型";
    	}*/
    	
    	 byte[] reason=String2file(resultJson);
    	 
    	 ii.setReasonFile(reason);
    	 ii.setIsRedo(true);
    	 	
    	}
    	
    	return ii;

    }
    
    
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	InterfaceLogInfo ii=(InterfaceLogInfo)model;
    	if(ii.getNumber()==null||ii.getNumber().equals(""))
    	{
    		
        	
    		CodingRuleCollection codingCollection = CodingRuleFactory.getLocalInstance(ctx).getCodingRuleCollection("where isEnabled='1' and businessObjectID='"+ii.getBOSType().toString()+"'");//编码规则id
    		if(codingCollection.size()>0){
    		String number= CodingRuleManagerFactory.getLocalInstance(ctx).getNumber(ii,codingCollection.get(0));
    		ii.setNumber(number);
    		}
    	}
    	if(ii.getRevDate()==null){
    		ii.setRevDate(new Date());
    	}
    
    	
    	return super._save(ctx, ii);
    }
    
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	
    	
    	InterfaceLogInfo ii=(InterfaceLogInfo)model;
    	
    	if(ii.getNumber()==null||ii.getNumber().equals(""))
    	{
    		
    		
    		CodingRuleCollection codingCollection = CodingRuleFactory.getLocalInstance(ctx).getCodingRuleCollection("where isEnabled='1' and businessObjectID='"+ii.getBOSType().toString()+"'");//编码规则id
    		if(codingCollection.size()>0){
    		String number= CodingRuleManagerFactory.getLocalInstance(ctx).getNumber(ii,codingCollection.get(0));
    		ii.setNumber(number);
    		}
    	}
    	IObjectPK pk = super._submit(ctx, ii);
    	
    	
    	
  
    	
    	return pk;
    }

	@Override
	protected IRowSet _getPageInterceLog(Context ctx, String sql, int pageSize,
			int curPage) throws BOSException {
		// TODO Auto-generated method stub
		IRowSet rowSet = DBUtil.executeQuery(ctx, sql, (curPage-1)*pageSize, pageSize);
		return rowSet;
	}
}