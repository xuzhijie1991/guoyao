package com.kingdee.eas.custom.util.incomeDis;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.org.CtrlUnit;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.bills.IIncomeLog;
import com.kingdee.eas.custom.bills.IncomeLog;
import com.kingdee.eas.custom.bills.IncomeLogCollection;
import com.kingdee.eas.custom.bills.IncomeLogFactory;
import com.kingdee.eas.custom.bills.IncomeLogInfo;
import com.kingdee.eas.custom.businessbills.ITenantContract;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.ws.ca.impl.DetailSignTextImpl;

public class IncomeDisUtilEx {
	private Context ctx;
	private IIncomeLog ilog;
	private ITenantContract itc;
	private UserInfo defaultUser;
	private CtrlUnitInfo defaultCU;
	private String errorHead;
	private HashMap<String,String> keyTitleMap;//记录不重复合同唯一对应的有效触发来源信息
	private HashMap<String,HashSet<String>> keyRepeatTitleMap;//记录合同因被重复关联，去除重复时所排除的来源信息
	
	private TenantContractCollection contracts; //传入需要计算的合同列表，去重
	private IncomeLogCollection oldLogs; //由日志本身触发的计算重算的日志列表
	
	public IncomeDisUtilEx(Context _ctx){
		ctx=_ctx;
		errorHead="收入分布测算失败";
		keyTitleMap=new HashMap<String, String>();
		keyRepeatTitleMap=new HashMap<String, HashSet<String>>();
		contracts=new TenantContractCollection();
		oldLogs=new IncomeLogCollection();
		
		try{
			if(ctx==null){
				  ilog=IncomeLogFactory.getRemoteInstance();
				  itc=TenantContractFactory.getRemoteInstance();
				  defaultCU= SysContext.getSysContext().getCurrentCtrlUnit();
				  defaultUser= SysContext.getSysContext().getCurrentUserInfo();
			}
			else{
				  ilog=IncomeLogFactory.getLocalInstance(ctx);
				  itc=TenantContractFactory.getLocalInstance(ctx);
				  defaultCU=ContextUtil.getCurrentCtrlUnit(ctx);
				  defaultUser = ContextUtil.getCurrentUserInfo(ctx);
			}
		}catch(Exception e){
			ilog=null;
			defaultUser=null;
			defaultCU=null;
		}	
	}
	//添加日志来源
	public void setOldLogs(IncomeLogCollection _oldLogs){
		oldLogs=_oldLogs;
	}
	//添加业务单据来源
	public void addData(String _title,TenantContractCollection _contracts){
		//来源单据信息长度不能超长
		String title="未知的来源单据";
		if(_title.length()>50){
			title=_title.substring(0,50);
		}
		else{
			title=_title;
		}
		
		
		for(int i=0;i<_contracts.size();i++){
			TenantContractInfo info = _contracts.get(i);
		    String key=info.getId().toString();	
            
		    //不重复的contract才加入集合
			if(!keyTitleMap.containsKey(key)){	
				keyTitleMap.put(key, title);
				contracts.add(info);
			}
			else{ //如果出现了重复合同
				if(keyRepeatTitleMap.containsKey(key)){
					keyRepeatTitleMap.get(key).add(title);
				}
				else{
					HashSet<String> repeatTitleSet=new HashSet<String>();
					repeatTitleSet.add(title);
					keyRepeatTitleMap.put(key, repeatTitleSet);
				}
			}
		}
	}
	

	
	//根据已有日志执行收入分布重新计算
	public  String doIncomeDisByOldLog(boolean forceRedo){ //是否强制执行
		String info="";
        try{
		if(ilog==null||itc==null){
             throw new Exception("加载日志或合同工厂类失败");
        }
        CoreBaseCollection effectLogs=new CoreBaseCollection();
		CoreBaseCollection needUpdateLogs=new CoreBaseCollection();//需要更新的日志集合，有些可能关联合同重复，并不实际执行
		
		HashMap<String,IncomeLogInfo> contractLogMap=new HashMap<String, IncomeLogInfo>();//保存合同id与日志的映射map;
		HashSet<String> contractIds=new HashSet<String>();
		Date beginDate=new Date();	
		
		for(int i=0;i<oldLogs.size();i++){
			IncomeLogInfo oneLog = oldLogs.get(i);
		    if((oneLog.isIsWorking()||oneLog.isIsNotDispose())&&!forceRedo){ //如果不是强制执行，跳过已处理和处理中的
		    	continue;
		    }	
		    String key=oneLog.getBizNumberId();
			oneLog.setBeginDate(beginDate);
			oneLog.setBizDate(beginDate);
		    if(!contractLogMap.containsKey(key)){
                oneLog.setRedoCount(oneLog.getRedoCount()+1);
		    	oneLog.setDescription("收入分布重新开始计算");
		    	oneLog.setExceptionMsg("");
		    	oneLog.setIsWorking(true); 
		    	oneLog.setIsNotDispose(false);
		    	contractLogMap.put(key, oneLog);
		    	contractIds.add(key);
		    	effectLogs.add(oneLog);
		    }
		    else{//重复了，修改一些字段值
		    	oneLog.setDescription("关联合同本批次已重算，跳过");
		    	oneLog.setExceptionMsg("关联合同本批次已重算，跳过");
		    	oneLog.setIsWorking(false); 
		    	oneLog.setIsNotDispose(true);
		    }
		    needUpdateLogs.add(oneLog);
		}
		
		
		
	    //先执行日志保存
	    try {
	    	if(needUpdateLogs.size()>0){
			ilog.updateBatchData(needUpdateLogs);
	    	}
		} catch (Exception e) {
	         throw new Exception("重置日志失败"+e.getMessage());
		}
		
		IncomeDisDealer dealer=new IncomeDisDealer(ctx);

		if(contractIds.size()==0){
			 throw new Exception("没有有效的可重新计算收入分布的合同");
		}
		else{
			EntityViewInfo ev=new EntityViewInfo();
			FilterInfo fi=new FilterInfo();
			fi.getFilterItems().add(new FilterItemInfo("id",contractIds,CompareType.INCLUDE));
			ev.setFilter(fi);
		     
			try{
			contracts=itc.getTenantContractCollection(ev);
			}catch(Exception e){
				 throw new Exception("查询日志关联合同失败"+e.getMessage());
			}
			
			for(int i=0;i<contracts.size();i++){
				dealer.addContract(contracts.get(i)); 
			}
			
			
		    //可能长时间的执行
		    IncomeDisResult rs = dealer.incomeCount();
		   
		    String rsDs=dealResult(rs,contractLogMap,effectLogs);

		    
		    
		    //最后再更新一次日志
		    try {
		    	if(effectLogs.size()>0){
				ilog.updateBatchData(effectLogs);
		    	}
			} catch (Exception e) {
				 throw new Exception("更新日志失败"+e.getMessage());
			}
			
		    if(!rsDs.equals("")){
		    	throw new Exception(rsDs);
		    }
		}
		
        }catch(Exception e){//拼接最终错误信息
        	info=errorHead+"：\r\n"+e.getMessage();
        }
		return info;
	}
	
	//根据其他单据触发执行收入分布重算，并记录日志
	public  String doIncomeDisAndCreateLog(){
		String info="";
        
		try{
		if(contracts==null||contracts.size()==0){
			throw new Exception("传入合同为空");
		}
        if(ilog==null){
        	throw new Exception("加载日志工厂类失败");
        }
		
		
		IncomeDisDealer dealer=new IncomeDisDealer(ctx);
		CoreBaseCollection effectLogs=new CoreBaseCollection();//待更新的日志
		CoreBaseCollection toSaveLogsAll=new CoreBaseCollection(); //全部需要保存的日志
		
		HashMap<String,IncomeLogInfo> contractLogMap=new HashMap<String, IncomeLogInfo>();//保存合同id与日志的映射map;
		
	    for(int i=0;i<contracts.size();i++){ //第一次循环，初始化日志，contracts已确保没有重复数据
	    	TenantContractInfo contract = contracts.get(i);
	    	String key=contract.getId().toString();
	    	String contractId=contract.getId().toString();

	    	String title="未知的单据";
	    	Date beginDate=new Date();	    	
	    	if(keyTitleMap.containsKey(key)){
	    		title=keyTitleMap.get(key);
	    	}
			IncomeLogInfo incomeLogInfo = new IncomeLogInfo();
			//每次触发创建新的日志
			incomeLogInfo.setId(BOSUuid.create(incomeLogInfo.getBOSType()));//预先创建一个ID，保证能映射正确
			incomeLogInfo.setCreateTime(new Timestamp(new Date().getTime()));
			incomeLogInfo.setCU(defaultCU);
			incomeLogInfo.setCreator(defaultUser);
			incomeLogInfo.setLastUpdateUser(defaultUser);
			incomeLogInfo.setLastUpdateTime(new Timestamp(new Date().getTime()));
			
			incomeLogInfo.setRedoCount(0);
			incomeLogInfo.setSourceInfo(title);
			incomeLogInfo.setDescription("收入分布计算中");
		    incomeLogInfo.setExceptionMsg("");
		    incomeLogInfo.setNumber(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()));
		    incomeLogInfo.setContractNumber(contract.getNumber());
			incomeLogInfo.setBizNumberId(contractId);
			incomeLogInfo.setIsWorking(true); //状态为正在处理
			incomeLogInfo.setIsNotDispose(false);
			incomeLogInfo.setBizDate(beginDate);
			incomeLogInfo.setBeginDate(beginDate);
			
			effectLogs.add(incomeLogInfo);
			toSaveLogsAll.add(incomeLogInfo);
			
			//该合同加入处理工具类
			dealer.addContract(contract);
			
			//保存合同id与日志的映射
			contractLogMap.put(contractId,incomeLogInfo);
			
			//如果该合同存在重复的计算请求，仅需保存日志即可
			if(keyRepeatTitleMap.containsKey(key)){
				for(String repeatTitle:keyRepeatTitleMap.get(key)){
					IncomeLogInfo repeatIncomeLogInfo = new IncomeLogInfo();
					//每次触发创建新的日志
					repeatIncomeLogInfo.setId(BOSUuid.create(incomeLogInfo.getBOSType()));//预先创建一个ID，保证能映射正确
					repeatIncomeLogInfo.setCreateTime(new Timestamp(new Date().getTime()));
					repeatIncomeLogInfo.setCU(defaultCU);
					repeatIncomeLogInfo.setCreator(defaultUser);
					repeatIncomeLogInfo.setRedoCount(0);
					repeatIncomeLogInfo.setSourceInfo(repeatTitle);
					repeatIncomeLogInfo.setDescription("关联合同本批次已重算，跳过");
					repeatIncomeLogInfo.setExceptionMsg("关联合同本批次已重算，跳过");
					repeatIncomeLogInfo.setNumber(contract.getNumber());
					repeatIncomeLogInfo.setNumber(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()));
					repeatIncomeLogInfo.setContractNumber(contract.getNumber());
					repeatIncomeLogInfo.setBizNumberId(contractId);
					repeatIncomeLogInfo.setIsWorking(false); 
					repeatIncomeLogInfo.setIsNotDispose(true);
					repeatIncomeLogInfo.setBizDate(beginDate);
					repeatIncomeLogInfo.setBeginDate(beginDate);
					toSaveLogsAll.add(repeatIncomeLogInfo);	
				}	
			}
	    }
	    
	    //先执行日志保存
	    try {
	    	if(toSaveLogsAll.size()>0){
			ilog.saveBatchData(toSaveLogsAll);
	    	}
		} catch (Exception e) {
			throw new Exception("保存日志失败"+e.getMessage());		
		}
		
		if(contractLogMap.keySet().size()==0){
			 throw new Exception("没有有效的可重新计算收入分布的合同");
		}
		else{
	    //可能长时间的执行
	    IncomeDisResult rs = dealer.incomeCount();
	   
	    String rsDs=dealResult(rs,contractLogMap,effectLogs);

	    
	    //最后再更新一次日志
	    try {
	    	if(effectLogs.size()>0){
			ilog.updateBatchData(effectLogs);
	    	}
		} catch (Exception e) {
			throw new Exception("更新日志失败"+e.getMessage());
		}
		
	    if(!rsDs.equals("")){
	    	throw new Exception(rsDs);
	    }
		
		}
		
        }catch(Exception e){//拼接最终错误信息
        	info=errorHead+"：\r\n"+e.getMessage();
        }
		return info;
	}
	
	
	//分析结果
	private String dealResult(IncomeDisResult rs,HashMap<String,IncomeLogInfo> contractLogMap,CoreBaseCollection effectLogs){
			String info="";
			 HashMap<String, String[]> detailRs = rs.getDetail();
			    
			    //产生结果之后
				Date endDate=new Date();
			    if(rs.getSuccessCode().equals(IncomeDisResult.allFailure)&&detailRs.size()==0){  //出现了重大错误，甚至还没来得及构建明细结果
			    	for(int i=0;i<effectLogs.size();i++){ 
		  		
			    	IncomeLogInfo incomeLogInfo=(IncomeLogInfo)effectLogs.get(i);
			    
			    	long spentTime=endDate.getTime()-incomeLogInfo.getBeginDate().getTime();
					String spentStr= (spentTime/60000)+"分"+ ((spentTime%60000)/1000)+"秒"+(spentTime%1000)+"毫秒";
					incomeLogInfo.setBizDate(endDate);
					incomeLogInfo.setIsWorking(false); 
					incomeLogInfo.setIsNotDispose(true);
					incomeLogInfo.setDescription("收入分布计算出错，耗时"+spentStr);
					incomeLogInfo.setExceptionMsg(rs.getMainInfo());
			    	}
			    	info=rs.getMainInfo();
			    }
			    else if(detailRs.size()>0){   //遍历明细的执行结果
			    	String errorInfo="";
			    	for(String key:detailRs.keySet()){
		                if(contractLogMap.containsKey(key)){
		                	IncomeLogInfo incomeLogInfo=contractLogMap.get(key);
		        	    	                	                	
		                	String[] oneRs=detailRs.get(key);
		                	long spentTime=endDate.getTime()-incomeLogInfo.getBeginDate().getTime();
		    				String spentStr= (spentTime/60000)+"分"+ ((spentTime%60000)/1000)+"秒"+(spentTime%1000)+"毫秒";
		    				incomeLogInfo.setBizDate(endDate);
		    				incomeLogInfo.setIsWorking(false); 
		    				incomeLogInfo.setIsNotDispose(true);
		    				
		    				if(oneRs[0].equals(IncomeDisResult.detailSuccess)){
		    				incomeLogInfo.setDescription("收入分布计算完成，耗时"+spentStr);
		    				incomeLogInfo.setExceptionMsg("");	
		    				}
		    				else{
		    	   				incomeLogInfo.setDescription("收入分布计算出错，耗时"+spentStr);
		        				incomeLogInfo.setExceptionMsg(oneRs[1]);	
		        				errorInfo=errorInfo+oneRs[1]+"\r\n";
		    				}
		                	
		                }
				     }
			    	info=errorInfo;
			    	if(rs.getSuccessCode().equals(IncomeDisResult.partSuccess)){
			    		errorHead="收入分布测算部分成功部分失败";
			    	}
			    	else if(rs.getSuccessCode().equals(IncomeDisResult.allFailure)&&detailRs.size()>1){//批量全部失败
			    		errorHead="收入分布测算全部失败";
			    	}
			    }
			    return info;
	}
	

}
