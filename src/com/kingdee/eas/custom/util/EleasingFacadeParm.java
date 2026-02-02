package com.kingdee.eas.custom.util;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;

import net.sf.json.JSONObject;

public class EleasingFacadeParm {
	
	
	private String id ;
	private String eid;
	private String errorType;//错误类型
	private String logId ;    //中间表日志的标识字段
	private String returnJson;  //用于接口返回
	private String logResultJson; //用于记录日志
	
	private boolean isSuccess ;//单条类成功与否记录在该字段
	private boolean isPartSuccess;//多条类成功与否记录在该字段
	private boolean isBreak;  //是否中断
	private boolean isContract; //是否合同类接口
	private boolean needCreateLogEntityWhenRedo;  //是否需要创建日志实体
	private boolean isWebServices; //是否外部接口
	
	private String reason ;   //用于在日志中显示的原因
	//private String detailReason; //用于在报文返回时显示的原因
	private String description;//参考信息
	private String logEntityId; //日志实体对象ID，最重要的标识
	private JSONObject obj ;
	
	private String bizSysNo;
	private String json;
	private String eleasingCode;
	private String typeNumber;   //接口编码
	private String typeName;   //接口名称
	private String billType;   //此次接口调用会产生的单据名
	private String bizBillId; //涉及的业务单据ID，可能是eleasing的revID或者ContractId
	private boolean isEntryResult;//本次调用是否多条型
	private boolean needSub;//本次调用是否需要子日志
	private String mainLogId; //如果此次调用是拆分后的子日志产生的，则保存主日志实体ID
	private String srcLogId; //如果此次调用是被重新执行的旧日志，则保存旧日志实体ID
	private boolean needCheckUser;   //是否需要校验当前用户(银行科目发起调用时无需校验用户)
	
	
	private  Set<String> contractMap;//用于保存本次调用中涉及的合同编码
	private boolean isEffectiveInterface;
	
	private Date revDate; //指报文接收到的时间，与实际执行时间无关，接口调用时，收到即执行，日志重调时则不通
	private Date runDate; //实际执行时间
	
	public EleasingFacadeParm(String _json,String _eleasingCode, String _bizSysNo, String _typeNumber,String _typeName){
		//初始化时没有logEntityId，调用实体方法后再Set进来
		logEntityId=null;
		isWebServices = true;
		id = "";
		eid="";
		errorType = "正常";
		logId = "";
		returnJson = "";
		logResultJson = "";
		isSuccess = false;
		isPartSuccess=false;
		isBreak=false;
		isContract=false;
		needCreateLogEntityWhenRedo=true;
		reason = "未执行";
		//detailReason = "未执行";
		
		description="";
		billType="未定单据";
		bizBillId="";
		
		mainLogId=null;
		srcLogId=null;
		
		obj = null;
		needSub=false;
		json=_json;
		eleasingCode=_eleasingCode;
		bizSysNo = _bizSysNo;
		typeNumber=_typeNumber;
		typeName=_typeName;
		contractMap=new HashSet<String>();
		isEffectiveInterface=true;
		needCheckUser=true;
		
		Date now=new Date();
		revDate=now;
		runDate=now;
		
		if((typeNumber.equals("contractBase"))){
			isEntryResult=false;
		}else if (typeNumber.equals("contractState")){
			isEntryResult=false;
		}else if(typeNumber.equals("fundBill")){
			isEntryResult=true;
		}else if(typeNumber.equals("rentBill")){
			isEntryResult=true;
		}else if(typeNumber.equals("preBill")){
			isEntryResult=true;
		}else if(typeNumber.equals("marginDeduction")){
			isEntryResult=true;
		}else if(typeNumber.equals("putPayment")){
			isEntryResult=true;
		}else if(typeNumber.equals("interestRateChange")){
			isEntryResult=true;
		}else if(typeNumber.equals("payConfirm")){
			isEntryResult=false;
		}else if(typeNumber.equals("closeAccount")){
			isEntryResult=false;
		}else if(typeNumber.equals("queryInvoice")){//弃用
			isEntryResult=false;
		}else{ //无效接口
			isEntryResult=false;
			isEffectiveInterface=false;
		}
	}
	public EleasingFacadeParm createSubParm(String subJson){
		
		EleasingFacadeParm p=new EleasingFacadeParm(subJson,eleasingCode, bizSysNo, typeNumber,typeName);
		p.setMainLogId(logEntityId);
		p.setIsContract(isContract);
		p.setBillType(billType);
		p.setRevDate(revDate);
		p.setIsSuccess(false);
		p.setLogEntityId(null);
		return p;
	}
	public EleasingFacadeParm createCloneParm(){
		EleasingFacadeParm p=new EleasingFacadeParm(json,eleasingCode, bizSysNo,typeNumber,typeName);
		p.setLogEntityId(logEntityId);
		p.setContractMap(contractMap);
		p.setBillType(billType);
		p.setRevDate(revDate);
		p.setObj(obj);
		p.setId(id);
		p.setLogId(logId);
		p.setSrcLogId(srcLogId);
		p.setIsContract(isContract);
		return p;
		
	}
	
	
	public String getDBBackTableName(){
		return "T_bak_"+typeNumber;
	}
	
	
	public String getId(){
		return id;
	}
	public String getEid(){
		return eid;
	}
	
	public String getErrorType(){
	return errorType;
	}
	
	public String getLogId(){
	return logId;
	}
	public String getBizBillId(){
		return bizBillId;
	}
	public String getReturnJson(){
	 return returnJson;
	}
	public String getLogResultJson(){
		 return logResultJson;
		}
	public boolean getIsSuccess(){
	return isSuccess;}
	
	public boolean getIsPartSuccess(){
		return isPartSuccess;}
	public boolean getIsBreak(){
		return isBreak;
	}
	public boolean getIsContract(){
		return isContract;
	}
	public boolean getNeedCreateLogEntityWhenRedo(){
		return needCreateLogEntityWhenRedo;
	}
	public boolean getNeedCheckUser(){
		return needCheckUser;
	}
	
	public String getReason(){
	return reason;
	}
//	public String getDetialReason(){
 //  return detailReason;
//	}
	public String getDescrption(){
		return description;
	}
	
	public String getLogEntityId(){
	return logEntityId;
	}
	
	public String getMainLogId(){
		return mainLogId;
	}
	public String getSrcLogId(){
		return srcLogId;
	}
	public JSONObject getObj(){
	return obj;
	}
		
	public String getJson(){
   return json;	
	}
	
	public String getEleasingCode(){
		return eleasingCode;
	}
	public String getBizSysNo(){
		return bizSysNo;
	}
	
	public String getTypeNumber(){
		return typeNumber;
	}
	
	public String getTypeName(){
		return typeName;
	}
	public String getBillType(){
		return billType;
	}
	
	public boolean isEntryResult(){
		return isEntryResult;
	}
	public boolean needSub(){
		return needSub;
	}
	
	public void setId(String _id){
		 id=_id;
	}
	public void setEid(String _eid){
	      eid=_eid;
	}
	
	public void setErrorType(String _errorType){
	     errorType=_errorType;
	}
	
	public void setLogId(String _logId){
	       logId=_logId;
	}
	
	public void setBillType(String _billType){
		billType=_billType;
	}
	public void setBizBillId(String _bizBillId){
		bizBillId=_bizBillId;
	}
	public void setReturnJson(String _returnJson){
	  returnJson=_returnJson;
	}
	public void setLogResultJson(String _logResultJson){
		logResultJson=_logResultJson;
		}
	public void setIsSuccess(boolean  _isSuccess){
	 isSuccess=_isSuccess;}
	
	public void setIsPartSuccess(boolean  _isPartSuccess){
		 isPartSuccess=_isPartSuccess;}
	public void setIsBreak(boolean _isBreak){
	   isBreak=_isBreak;
	}
	public void setNeedSub(boolean _needSub){
		   needSub=_needSub;
		}
	public void setIsContract(boolean _isContract){
		   isContract=_isContract;
		}
	public void setNeedCreateLogEntityWhenRedo(boolean _needCreateLogEntityWhenRedo)
	{
		needCreateLogEntityWhenRedo=_needCreateLogEntityWhenRedo;
	}
	
	public void setNeedCheckUser(boolean _needCheckUser){
		needCheckUser=_needCheckUser;
	}
	
	public void setReason(String _reason){
	 reason=_reason;
//	 if(detailReason==null||detailReason.trim().equals("")){
//		 detailReason=_reason;	 
//	 }
	}
	
//	public void setDetailReason(String _detailReason){
	//	detailReason=_detailReason;
	//}
	public void setDescription(String _description){
		description=_description;
		}
	
	
	public void appendReason(String _reason){
	 if(reason==null){
	 reason=_reason;
	 }
	 else{
	 reason+=_reason;
	}
	}
	
	//public void appendDetailReason(String _reason){
		// if(detailReason==null){
		//	 detailReason=_reason;
	//	 }
		// else{
	//	 detailReason+=_reason;
	//	}
	//	}
	
	
	public void setLogEntityId(String _logEntityId){
	 logEntityId=_logEntityId;
	}
	public void setRevDate(Date _revDate)
	{
		revDate=_revDate;
	}
	
	public void setMainLogId(String _mainLogId){
	mainLogId=_mainLogId;
	}
	public void setSrcLogId(String _srcLogId){
		srcLogId=_srcLogId;
		}
	
	public void setObj(JSONObject _obj){
     obj=_obj;
	}
	public void setContractMap(Set<String> _contractMap){
		contractMap=_contractMap;
	}
	
	public  void addContractNoToMap(String number) {
		if (contractMap == null) {
			contractMap = new HashSet<String>();
		}
		if (contractMap.contains(number)) {
			//不做处理
		} else {
			contractMap.add(number);
		}
	}
	
	public  String getContractNumbers() {
		String rs = "";
		for (String numbers : contractMap) {
			if (rs.endsWith("")) {
				rs = numbers;
			} else {
				rs = rs + "," + numbers;
			}
		}
		return rs;
	} 
	
	public boolean isEffective(){
		return isEffectiveInterface;
	}
	public Date getRevDate(){
		return revDate;
	}
	
	public Date getRunDate(){
		return runDate;
	}
	
	public boolean isWebServices(){
		return this.isWebServices;
	}
	public void setWebServices(boolean  _isWebServices){
		isWebServices=_isWebServices;}
}
