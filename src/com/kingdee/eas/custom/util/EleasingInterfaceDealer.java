package com.kingdee.eas.custom.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.util.LPRUtils;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.utils.BizInterfaceLogUtils;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.NoDataToSaveException;
import com.kingdee.eas.custom.util.genBillUtils.DealCloseAccountUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenAdjustInterestUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenBankAdvanceUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenBankRefundUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenContractUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenFirstDeliveryUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenFundPayUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenFundRevUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenMarginDeductionUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenPayconfirmBillUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenRentRevUtil;

public class EleasingInterfaceDealer {
       
	   private Context ctx;
	   private EleasingFacadeParm p;
	   
	   public EleasingInterfaceDealer(Context _ctx,EleasingFacadeParm _p){
		    ctx=_ctx;
		    p=_p;		    
	   }
	  //两个入口，分别位于EleasingFacadeControllerBean和InterfaceLogControllerBean
	   public String doWork(){	
			//一些前置校验   
			interfaceBasicDeal();
		   
			//如果有需要，这里直接终止通过webserve方式接口调用的后续处理
			//if(p.getSrcLogId()==null){
			//breakAndWriteContractEntityLogWithNoException(ctx, p, "接口调用中断");
			//}
			if(p.getIsBreak()){
	    	   MyLogUtil.write("校验中断，接口"+p.getTypeNumber()+"即将返回报文\r\n"+p.getReturnJson(),p.getLogEntityId());
	    	   return p.getReturnJson();
	        } else {
	        	//处理明细
				detailInterfaceDeal();
				MyLogUtil.write("接口"+p.getTypeNumber()+"即将返回报文\r\n"+p.getReturnJson(),p.getLogEntityId());
				try {
					new BizInterfaceLogUtils().interfaceEntrance(ctx, p.getBizSysNo(), p.getTypeNumber(), p.getEleasingCode(), p.getReturnJson(), 5);
				} catch (EASBizException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (BOSException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return p.getReturnJson();
	       }
	   }
	 
	//前置校验中断
	   private void breakAndWriteContractEntityLog(Context ctx,EleasingFacadeParm p,String errorType,String reason)	
	   {
			p.setIsBreak(true);
			p.setIsContract(true);
			p.setErrorType(errorType);
			p.setReason(reason);
			p.setDescription(p.getDBBackTableName()+":" + p.getLogId());
			String[] resultJsons = JSONResultUtil.getResultJson(p);
			p.setReturnJson(resultJsons[1]);
			p.setLogResultJson(resultJsons[0]);
			EleasingFacadeUtil.updateLogEntity(ctx, p);
	   }
	   //人为中断
	   private void breakAndWriteContractEntityLogWithNoException(Context ctx,EleasingFacadeParm p,String exReason){
			p.setIsBreak(true);
			p.setIsSuccess(true);
			p.setIsContract(false);
			p.setErrorType( MyMsg.unEffectInterface);
			p.setReason(exReason);
			p.setDescription(p.getDBBackTableName()+":" + p.getLogId());
			p.setBizBillId(p.getId());
			String[] resultJsons =JSONResultUtil. getResultJson(p);
			p.setReturnJson(resultJsons[1]);
			p.setLogResultJson(resultJsons[0]);
			EleasingFacadeUtil.updateLogEntity(ctx, p);
	   }
	   
	 //接口初步处理，包括写日志，校验是否可以执行
		private void interfaceBasicDeal(){
			//setDefaultDate(ctx);
			MyLogUtil.write("开始接口同步"+p.getTypeNumber(),null);
			//判断接口类型
			if(!p.isEffective()){
				breakAndWriteContractEntityLog(ctx,p,"接口异常",p.getTypeNumber()+"接口类型非法");
				MyLogUtil.write("接口类型校验出错，"+p.getTypeNumber()+"接口类型非法",null);
			    return;
			}
			//判断接口调用来源
			if(p.getSrcLogId()!=null){
				//p.setLogEntityId(EleasingFacadeUtil.getLogEntityId(ctx));
				if(p.getNeedCreateLogEntityWhenRedo()){ //重调需要创建新实体日志
					EleasingFacadeUtil.addLogEntity(ctx,p);
				}
				else{  //重调直接更新旧实体日志
					p.setLogEntityId(p.getSrcLogId());
				}
				//EleasingFacadeUtil.setLogEntityId(ctx,p.getLogEntityId());
				MyLogUtil.write("本次调用为日志触发调用，调用日志的ID为"+p.getSrcLogId(),p.getLogEntityId());
			}else{
				EleasingFacadeUtil.addLogEntity(ctx,p);
				MyLogUtil.write("本次调用为webservice，日志实体创建完毕，ID为"+p.getLogEntityId(),p.getLogEntityId());
			}
			//先将收到的json不作任何处理保存至日志表留作核对依据
			try {
				p.setLogId(EleasingFacadeUtil.saveDBLog(ctx,p));
			} catch (Exception e) {
				breakAndWriteContractEntityLog(ctx,p,"接口异常",MyMsg.bak_log_error(e.getMessage()));
				MyLogUtil.write("日志备份表出错，终止",p.getLogEntityId());
			    return;
			}
			MyLogUtil.write("日志备份表插入完毕",p.getLogEntityId());
			
			// SLC 2019-9-20  //判断是不是参数控制只需要保存日志
			if (EleasingFacadeUtil.onlySaveLog(ctx)) {
				breakAndWriteContractEntityLogWithNoException(ctx,p,MyMsg.unEffectInterface_save);
				MyLogUtil.write("公共参数为仅暂存，终止",p.getLogEntityId());
			   return ;
			}
			MyLogUtil.write("仅暂存校验通过",p.getLogEntityId());
			try {
				EleasingFacadeUtil.checkParams(ctx, p);
			} catch (Exception e1) {
				breakAndWriteContractEntityLog(ctx,p,"参数异常","参数异常：" + e1.getMessage());
				MyLogUtil.write("接口参数异常，终止。",p.getLogEntityId());
			    return;
			}
			// 校验调用接口用户
			if(p.getNeedCheckUser()){
			try {
				BizUpdateUtils.isUserLeggel(ctx, p.getBizSysNo());
			} catch (Exception e1) {
				breakAndWriteContractEntityLog(ctx,p,"登陆异常","登陆异常：" + e1.getMessage());
				MyLogUtil.write("不为指定用户，终止",p.getLogEntityId());
			    return;
			}
			MyLogUtil.write("用户校验通过，开始解析",p.getLogEntityId());
			}
			else{
			MyLogUtil.write("本次调用无需校验用户，开始解析",p.getLogEntityId());	
			}
			
			try {
				/*
				 * 校验时区分调息和正常流程
				 * 		CASE 1：正常流程是JSONObject
				 * 		CASE 2：调息流程是JSONArray
				 *  @author weishengli
				 *  @date 2020-01-02
				 */
				if(p.getTypeNumber().equals("interestRateChange")){
					p.setObj(JSONArray.fromObject(p.getJson()).getJSONObject(0));
				}else{
					p.setObj(JSONObject.fromObject(p.getJson()));
				}
				
			} catch (Exception e) {
				p.setObj(null);
			}
			if (p.getObj() == null) {
				breakAndWriteContractEntityLog(ctx,p,"接口异常","解析出错");
				 return;
			}
			Map<String, String> map =p.getObj();
			//合同的额外校验
			if(p.getTypeNumber().equals("contractBase")){
				// 做一些基本校验
				if (!map.keySet().contains("rentSeq")) {
					breakAndWriteContractEntityLog(ctx,p,"接口异常","找不到租金序列分录");		  
					return;
				}
				if (!map.keySet().contains("revPlan")) {
					breakAndWriteContractEntityLog(ctx,p,"接口异常","找不到收付计划分录");
					return;
				}
			}
			//判断是否异步，如果人为操作，或者后台事务自动跑批，则设置中断
			if (BizUpdateUtils.isSysnc(ctx, p.getBizSysNo()) && p.isWebServices()) {
				//异步
				System.out.println(p.getBizSysNo() + "业务系统异步");
				breakAndWriteContractEntityLogWithNoException(ctx,p, MyMsg.unEffectInterface_save);	
			} else {
				System.out.println(p.getBizSysNo() + "业务系统同步");
			}
			
			MyLogUtil.write("基本校验通过",p.getLogEntityId());
		}	
		//接口处理明细
		private void detailInterfaceDeal(){
			MyLogUtil.write("开始实际处理接口逻辑"+p.getTypeNumber(),p.getLogEntityId());
			Map<String, String> map = p.getObj();	
			if(p.isEntryResult()){//明细类报文处理	
				MyLogUtil.write("多条类报文，接口类型"+p.getTypeNumber(),p.getLogEntityId());
				try {
					//明细类报文的明细日志已在方法内写完，没必要返回详细执行结果，只需要返回成功条目数用于判断空数据，但是p中得记录最后的返回报文
					int successCount=0;
					if(p.getTypeNumber().equals("interestRateChange")){ //调息
						p.setBillType("调息单");
						successCount = genAdjustInterest();
					}else{ //租金核销，资金核销，预收核销，保证金抵扣，投放付款
						successCount = genBillByDetailsJsonMap();
					}
					p.setIsSuccess(true);
					p.setErrorType("正常");
					p.setReason("同步成功");
					
					//空数据校验
					if (successCount == 0) {
						p.setIsContract(false);			
						p.setErrorType("正常");
						p.setReason("空数据");
						p.setDescription(p.getDBBackTableName()+":" + p.getLogId());
						String[] resultJsons = JSONResultUtil.getResultJson(p);
						p.setReturnJson(resultJsons[1]);
						p.setLogResultJson(resultJsons[0]);
						EleasingFacadeUtil.updateLogEntity(ctx,p);
					} else {
						//p.setResultJson(JSONResultUtil.getArrayResultJson(resultJsonEntrys));
					}
					//更新bak表标识
					try {
						EleasingFacadeUtil.updateDBLogSuccess(ctx, p);
						MyLogUtil.write("更新日志备份表成功",p.getLogEntityId());
					} catch (Exception e) {
						//明细类没有再写日志的机会了，这里出错也写不了，//p.appendReason("，但是更新备份日志出错");
					}
				} catch (Exception e) {
					//写失败日志 
					p.setIsContract(false);		
					p.setErrorType("接口异常");
					p.setReason(p.getTypeName()+"接口同步失败" + e.getMessage());
					p.setDescription(p.getDBBackTableName()+":" + p.getLogId());
					String[] resultJsons = JSONResultUtil.getResultJson(p);
					p.setReturnJson(resultJsons[1]);
					p.setLogResultJson(resultJsons[0]);
					EleasingFacadeUtil.updateLogEntity(ctx,p);		
			}
			}else{//单条类报文处理
				MyLogUtil.write("单条类报文，接口类型"+p.getTypeNumber(),p.getLogEntityId());
				if(p.getTypeNumber().equals("contractBase")){
					p.setBillType("租赁合同");
					try {
						dealContractBase(ctx, p);
					} catch (Exception e) {
						p.setIsSuccess(false);
						p.setErrorType("接口异常");
						p.appendReason("合同信息接口出错：" + e.getMessage());
						if (e instanceof BaseDataNoFoundException) {
							p.setErrorType("对照信息缺失");
						}
					}
				}else if(p.getTypeNumber().equals("contractState")){				
					p.setBillType("租赁合同");
					try {
						//业务系统编码通过map传后校验
						map.put("sourceSys", p.getBizSysNo());
						p.setId(GenContractUtil.dealContractState(ctx, map));
						p.setIsSuccess(true);
						p.setReason("合同状态信息同步成功");
						
					} catch (Exception e) {
						p.setIsSuccess(false);
						p.setErrorType("接口异常");
						p.setReason("合同状态变更失败:" + e.getMessage());
					}
				}else if(p.getTypeNumber().equals("queryInvoice")){//弃用
					p.setBillType("发票查询已弃用");
					try{
						dealQueryInvoice(ctx, map);
						p.setErrorType("正常");
						p.setReason("发票查询已弃用");
					}catch(Exception e){}
					p.setIsSuccess(true);
					p.setErrorType("无效接口");
					p.setReason("发票查询已弃用");
				}else if(p.getTypeNumber().equals("closeAccount")){
					p.setBillType("关账无单据");
					try{
						DealCloseAccountUtil.closeAccount(ctx, map);
						p.setIsSuccess(true);
						p.setErrorType("正常");
						p.setReason("关账接口调用成功");
					}catch(Exception e){
						p.setIsSuccess(false);
						p.setErrorType("接口异常");
						p.setReason("关账失败：" + e.getMessage());
					}
				}else if(p.getTypeNumber().equals("payConfirm")){
					p.setBillType("投放审批单");
					try {
						//preHasError = false;
						p.setId(GenPayconfirmBillUtil.genBill(ctx, p));
						p.setIsSuccess(true);
						p.setErrorType("正常");
						p.setReason("投放审批同步成功");
					} catch (Exception e) {
						if (e instanceof NoDataToSaveException) {
							p.setIsSuccess(true);
							//payHasError = false;
							p.setReason( e.getMessage());
						} else if (e instanceof BaseDataNoFoundException) {
							p.setErrorType("对照信息缺失");
							//payHasError = true;
							p.setReason("生成应付款单失败" + e.getMessage());
							p.setIsSuccess(false);
						} else {
							p.setErrorType("接口异常");
							//payHasError = true;
							p.setReason("生成应付款单失败" + e.getMessage());
							p.setIsSuccess(false);
						}
					}
				}
				MyLogUtil.write("单条类封装保存业务单据完成",p.getLogEntityId());
				if (p.getIsSuccess()) {
					//更新bak表标识
					try {
						EleasingFacadeUtil.updateDBLogSuccess(ctx, p);
					} catch (Exception e) {
						p.appendReason("，但是更新备份日志出错");
					}
					MyLogUtil.write("单条类更新日志备份表成功",p.getLogEntityId());
				}
				String resultId= p.getId();
				if(p.getTypeNumber().equals("contractBase")){//合同信息同步返回Eid
					resultId=p.getEid();
				}
				//单条类需要最后集中写日志		
				p.setIsContract(false);
				p.setBizBillId(resultId);
				p.setDescription(p.getDBBackTableName()+":" + p.getLogId());
				String[] resultJsons = JSONResultUtil.getResultJson(p);
				p.setReturnJson(resultJsons[1]);
				p.setLogResultJson(resultJsons[0]);
				//payHasError = false;
				EleasingFacadeUtil.updateLogEntity(ctx,p);
				MyLogUtil.write("单条类更新实体日志成功",p.getLogEntityId());
			}
		}
		
		
		/**
		 * 实际处理逻辑开始
		 * @param ctx
		 * @param map
		 * @param p
		 * @throws Exception
		 */
		//合同信息同步处理逻辑
		protected void dealContractBase(Context ctx,EleasingFacadeParm p)throws Exception{
			p.setReason("");
			String contractId =EleasingFacadeUtil. format(ctx, p.getObj(), "contractId");
			String changeType =EleasingFacadeUtil. format(ctx, p.getObj(), "changeType");
			// 变更类型0 ，新增
			if (changeType.equals("0")) {
				p.setId(contractId);
				if (contractId.equals("")) {// 理论上不会再进入此分支
					MyLogUtil.write("进入变更类型0，无contractId分支",p.getLogEntityId());
					Map<String, String> rs = GenContractUtil.genBill(ctx, p, null, false);
					p.setId(rs.get("id"));
					p.setEid(rs.get("eid"));
					p.setIsSuccess(true);
					p.setReason( "理论上不会再进入此分支，但是谜之新增合同成功"+MyMsg.hideMsg(":"+p.getId()));
				} else {
					TenantContractCollection tc = TenantContractFactory
					.getLocalInstance(ctx)
					.getTenantContractCollection(
							"select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where isLast=1 and eleasingId='"
							+ contractId + "'");
					if (tc.size() >= 1) {  //合同已经存在，不生产变更单直接覆盖
						MyLogUtil.write("进入覆盖现有合同分支",p.getLogEntityId());
						Map<String, String> rs = GenContractUtil.genBill(ctx,  p, tc.get(0), false);// 覆盖新增
						p.setId(rs.get("id"));
						p.setEid(rs.get("eid"));
						p.setIsSuccess(true);
						p.setReason("合同覆盖新增成功"+MyMsg.hideMsg("，"+rs.get("detail")+"，ID:"+p.getId()));
					} else {   
						MyLogUtil.write("进入新增合同分支",p.getLogEntityId());
						//纯新增合同，但是新增的合同可能是签约的，也可能是起租
						Map<String, String> rs =GenContractUtil.genBill(ctx, p, null, false);
						p.setId(rs.get("id"));
						p.setEid(rs.get("eid"));
						p.setIsSuccess( true);
						p.setReason("新增合同成功"+MyMsg.hideMsg("，"+rs.get("detail")+"，ID:"+p.getId()));
					}
				}
				// throw new Exception("传入contractId，但是变更类型为0(非变更)");
			} else {  //变更类型不是0，起租，或者变更
				if (contractId.equals("")) {
					throw new Exception("contractId没有传入，但是变更类型不为0(非变更)");
				}
				p.setId(contractId);
				TenantContractCollection tc = TenantContractFactory
				.getLocalInstance(ctx)
				.getTenantContractCollection(
						"select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where isLast=1 and eleasingId='"
						+ contractId + "'");
				if (tc.size() == 1) {  //如果合同存在
					// yzh判断合同是否已结束(20191115)
					if (tenantStatus.end.equals(tc.get(0).getStatus())) {
						throw new Exception("该合同已经结束，不能在进行业务处理!");
					}
					if (changeType.equals("1")) {
						MyLogUtil.write("进入起租分支",p.getLogEntityId());
						if (tc.get(0).getStatus().equals(tenantStatus.sign)) {
							Map<String, String> rs = GenContractUtil.genBill(ctx, p, tc.get(0),false);// 起租 和 覆盖新增处理方式一致？按changeType判定
							p.setId(rs.get("id"));
							p.setEid(rs.get("eid"));
							p.setIsSuccess(true);
							p.setReason("新增起租成功"+MyMsg.hideMsg("，"+rs.get("detail")));
						} else {
							if (tc.get(0).getStatus().equals(tenantStatus.start)) {
								throw new Exception("该合同已经起租，请勿重复起租");
							} else {
								throw new Exception("合同状态不是签约，不能起租");
							}
						}
					} else {
						MyLogUtil.write("进入变更合同分支",p.getLogEntityId());
						Map<String, String> rs = GenContractUtil.genBill(ctx, p, tc.get(0), true);
						p.setId(rs.get("id"));
						p.setEid(rs.get("eid"));
						p.setIsSuccess(true);
						p.setReason("合同资产变更成功"+MyMsg.hideMsg("，"+rs.get("detail")));
					}
				} else if (tc.size() == 0) {  //如果合同不存在，当作新增合同处理，签约的还是起租的？
					MyLogUtil.write("进入直接新增起租合同分支",p.getLogEntityId());
					Map<String, String> rs =GenContractUtil.genBill(ctx, p, null, false);
					p.setId(rs.get("id"));
					p.setEid(rs.get("eid"));
					p.setIsSuccess(true);
					p.setReason("新增起租合同成功"+MyMsg.hideMsg("，"+rs.get("detail")));
					// throw new Exception("找不到此ID的租赁合同");
				} else {
					throw new Exception("此ID对应的最新状态租赁合同存在多条，请检查");
				}
			}
		}	


		/**
		 * 租金核销，资金核销，预收核销，保证金抵扣，投放付款
		 * @param ctx
		 * @param map
		 * @param _from
		 * @param mainLogId
		 * @return
		 * @throws Exception
		 */
	//分组生成单据
		protected int genBillByDetailsJsonMap() throws Exception {
			// 最终的返回信息，分录形式
			ArrayList<Map<String, String>> resultJsonEntrys = new ArrayList<Map<String, String>>();
			Object[] entryObjs = null;
			Map<String ,String> map=p.getObj();
			String detailsKey="details";
			try {
				JSONArray json = JSONArray.fromObject(map.get(detailsKey));
				entryObjs = json.toArray();
			} catch (Exception e) {
				throw new Exception("JSON解析出错" + e.getMessage());
			}
			// 所有明细信息在一起的列表，待分组
			List<Map<String, String>> jsonMapList = new ArrayList<Map<String, String>>();
			for (int i = 0; i < entryObjs.length; i++) {
				String entryObjStr = entryObjs[i].toString();
				Map<String, String> entryMap = JSONObject.fromObject(entryObjStr);
				jsonMapList.add(entryMap);
			}
			// 根据业务场景分组
			Map<String, List<Map<String, String>>> groupMap = groupByKey(ctx,"businessScenarios", jsonMapList);
			String nextGroupKey = "bankCash";
			int groupSize=groupMap.keySet().size();
			for (String groupKey : groupMap.keySet()) {
				BusinessScenariosEnum type;
				boolean hasTypeError = false;
				// 判断业务场景
				if (groupKey.equals("1")) {
					type = BusinessScenariosEnum.marginDeduction;
					nextGroupKey = "contractNumber";
				} else if (groupKey.equals("2")) {
					type = BusinessScenariosEnum.rentRev;
				} else if (groupKey.equals("3")) {
					type = BusinessScenariosEnum.fundRev;
				} else if (groupKey.equals("4")) {
					type = BusinessScenariosEnum.firstDelivery;
					nextGroupKey = "contractNumber";
				} else if (groupKey.equals("5")) {
					type = BusinessScenariosEnum.fundPay;
					nextGroupKey = "contractNumber";
				} else if (groupKey.equals("6")) {
					type = BusinessScenariosEnum.bankAdvance;
				} else if (groupKey.equals("7")) {
					type = BusinessScenariosEnum.bankRefund;
				} else {
					type = BusinessScenariosEnum.rentRev;
					// 未识别的业务场景
					hasTypeError = true;
				}
				List<Map<String, String>> sameBSList = groupMap.get(groupKey);
				if (!hasTypeError) {// 如果业务场景识别成功
					// 根据网银流水号分组 //首次投放，保证金抵扣，付款根据合同号分组
					Map<String, List<Map<String, String>>> groupSubMap = groupByKey(ctx, nextGroupKey, sameBSList);
					int nextGroupSize=groupSubMap.keySet().size();
					//判断是否有多条
					if(nextGroupSize*groupSize>1){//有分组的情况出现
						//更新主日志
						p.setIsContract(false);
						p.setErrorType("split");
						p.setBillType("未定单据");
						p.setReason("该报文存在多条业务场景或业务合同/网银编码，已将报文拆分至子日志执行处理，本原始报文仅作留档");
						p.setIsSuccess(true);
						p.setIsPartSuccess(true);
						p.setDescription("已拆分");
						String[] rsJsons = JSONResultUtil.getResultJson(p);
						//p.setResultJson(rsJsons[1]);
						p.setLogResultJson(rsJsons[0]);
						p.setNeedSub(true);
						EleasingFacadeUtil.updateLogEntity(ctx, p);
						
						MyLogUtil.write("业务场景分组出多条，更新主日志完成",p.getLogEntityId());
					}
					if (nextGroupKey.equals("contractNumber")) { //保证金抵扣，资金投放，资金付款
						for (String subKey : groupSubMap.keySet()) {
							if (subKey.equals("")) { // 没有合同编号的首次投放和保证金抵扣记录是有问题的
								List<Map<String, String>> errorList = groupSubMap.get(subKey);
								for (int i = 0; i < errorList.size(); i++) {
									Map<String, String> entryMap = errorList.get(i);
									String revId = "拼接返回信息，未获取ID";
									try {
										revId = EleasingFacadeUtil.format(ctx, entryMap, "revId");
									} catch (Exception ee) {
										//未处理
									}
									resultJsonEntrys.add(JSONResultUtil.getResultMap(false, revId,"资金投放与保证金抵扣单业务合同号不能为空",p.getLogEntityId(), false));
								}
								continue;
							}
							// 每个业务场景，每分组，生成单据，
							ArrayList<Map<String, String>> rs = genBillsByBusiness(ctx, type, subKey, groupSubMap.get(subKey), false);
							// 拼接所有信息
							resultJsonEntrys.addAll(rs);
						}
					} else { //租金收款，资金收款，网银预收，网银退还
						if (groupSubMap.containsKey("")) { // 获取没有网易流水号的记录
							List<Map<String, String>> noBankList = groupSubMap.get("");
							// 干一些事情 ？
						}
						for (String subKey : groupSubMap.keySet()) {
							if (subKey.equals("")) {
								continue;
							}
							ArrayList<Map<String, String>> rs = genBillsByBusiness(ctx, type, subKey, groupSubMap.get(subKey), true);
							// 拼接所有信息
							resultJsonEntrys.addAll(rs);
						}
					}
				} else { // 出现了未识别的业务场景
					// 整个分组标为失败
					for (int i = 0; i < sameBSList.size(); i++) {
						Map<String, String> entryMap = sameBSList.get(i);
						String revId = "拼接返回信息，未获取ID";
						try {
							revId = EleasingFacadeUtil.format(ctx, entryMap, "revId");
						} catch (Exception ee) {
							//未做处理
						}
						resultJsonEntrys.add(JSONResultUtil.getResultMap(false, revId, "未识别的业务场景编码("+ groupKey + ")",p.getLogEntityId(), false));
					}
				}
			}// 业务场景循环结束
		   
			//即使p已更新实体日志，也需要设置最后的返回值	
			p.setReturnJson(JSONResultUtil.getArrayResultJson(resultJsonEntrys));
			return resultJsonEntrys.size();
		}
		//分组逻辑
		protected Map<String, List<Map<String, String>>> groupByKey(Context ctx,String key, List<Map<String, String>> list) {
			Map<String, List<Map<String, String>>> rs = new HashMap<String, List<Map<String, String>>>();
			for (int i = 0; i < list.size(); i++) {
				Map<String, String> entryMap = list.get(i);
				String groupKey = "";
				if (entryMap.containsKey(key)) {
					try {
						groupKey =EleasingFacadeUtil. format(ctx, entryMap, key, 0, false, "");
						// 小微生成网银流水号
						entryMap = addBankCash(entryMap, groupKey, key);
					} catch (Exception e) {
						//未做处理
					}
					if (groupKey.equals("")) {
						System.out.println("分组依据" + key + "有空值");// 仅记录日志，正常情况确实有发生
					}
				} else {
					//未做处理
				}// 不存在键则视为和""值进一组
				if (rs.containsKey(groupKey)){ // 存在组
					List<Map<String, String>> oldGroup = rs.get(groupKey);
					oldGroup.add(entryMap);
				} else { // 新增组
					List<Map<String, String>> newGroup = new ArrayList<Map<String, String>>();
					newGroup.add(entryMap);
					rs.put(groupKey, newGroup);
				}
			}
			return rs;
		}
		
		//根据分好组的map生成单据，返回值是resultMap的list
		protected ArrayList<Map<String, String>> genBillsByBusiness(Context ctx,BusinessScenariosEnum type, String key,List<Map<String, String>> list, boolean isBankNumber) {
			// list需要经过分组后再传入，每次传入list中所有数据作为一张对应单据的分录		
			//int finishCount = 0;
			ArrayList<Map<String, String>> result = new ArrayList<Map<String, String>>();

			//2020-02-13 用来记录可以容忍的错误行
			HashMap<String,String> errorLineMap=new HashMap<String,String>();
			//准备拆分日志
			Map<String, List<Map<String, String>>> map = new HashMap<String, List<Map<String, String>>>();
			map.put("details", list);	
			String json = JSONObject.fromObject(map).toString();
			EleasingFacadeParm subp;
			//判断是否需要子日志
			if(!p.needSub()){
				//必须克隆一个，以防被篡改
				subp=p.createCloneParm();
				MyLogUtil.write("无需产生子日志",subp.getLogEntityId());
			}else{	
			  //子日志，需要重新生成p
				subp=p.createSubParm(json);
				EleasingFacadeUtil.addLogEntity(ctx,subp);
				MyLogUtil.write("主日志"+subp.getMainLogId()+"产生子日志"+subp.getLogEntityId(),subp.getMainLogId());
			}
			MyLogUtil.write("开始封装多条类明细",p.getLogEntityId());
			subp.setBillType("未定单据");
			subp.setIsSuccess(false);
			subp.setErrorType("正常");
			subp.setReason("未执行");
			
			try {
				// 生成凭证单据
				MyLogUtil.write("开始封装凭证用单据",subp.getLogEntityId());
				GenVoucherBillUtil.genBillByList(ctx, type, key, list,subp);
				MyLogUtil.write("开始封装业务单据，业务场景为"+type,subp.getLogEntityId());
				if (type.equals(BusinessScenariosEnum.marginDeduction)){// 保证金抵扣                          
					GenMarginDeductionUtil.genBill(ctx, subp, key, list,errorLineMap);                         
				} else if (type.equals(BusinessScenariosEnum.rentRev)){// 租金核销			  
					GenRentRevUtil.genBill(ctx, subp, key, list,errorLineMap);
				} else if (type.equals(BusinessScenariosEnum.fundRev)){// 资金收款，
					GenFundRevUtil.genBill(ctx, subp, key, list,errorLineMap);		
				} else if (type.equals(BusinessScenariosEnum.firstDelivery)){// 首次投放
					GenFirstDeliveryUtil.genBill(ctx, subp, key, list,errorLineMap);				
				} else if (type.equals(BusinessScenariosEnum.fundPay)){// 资金付款		   
					GenFundPayUtil.genBill(ctx, subp, key, list,errorLineMap);
				} else if (type.equals(BusinessScenariosEnum.bankAdvance)){// 网银预收
					GenBankAdvanceUtil.genBill(ctx, subp, key, list,errorLineMap);
				} else if (type.equals(BusinessScenariosEnum.bankRefund)){// 网银退还			
					GenBankRefundUtil.genBill(ctx, subp, key, list,errorLineMap);
			  }else {// 未知情况，错误
					subp.setIsSuccess(false);
					subp.setIsPartSuccess(false);
					subp.setReason("未处理的业务场景" + type);
				}
			} catch (Exception e) {
				if (e instanceof BaseDataNoFoundException) {
					subp.setErrorType( "对照信息缺失");
				} else {
					subp.setErrorType("接口异常");
				}
				subp.setIsSuccess(false);
				subp.setIsPartSuccess(false);
				subp.setReason(e.getMessage());
			}
			MyLogUtil.write("封装保存业务单据完成",subp.getLogEntityId());
			// 封装返回信息，每次生成一张单据，成功则所有revid同样的成功信息，一条错整条失败
			for (int i = 0; i < list.size(); i++) {
				Map<String, String> entryMap = list.get(i);
				String revId = "拼接返回信息，未获取ID";
				try {
					revId =	EleasingFacadeUtil.format(ctx, entryMap, "revId", 0, true, null);
				} catch (Exception ee) {
					//未作处理
				}
				if(errorLineMap.keySet().contains(revId)){
					result.add(JSONResultUtil.getResultMap(false, revId, "编码为"+errorLineMap.get(revId)+"的合同不存在",subp.getLogEntityId(), false));
				}else{
					result.add(JSONResultUtil.getResultMap(subp.getIsSuccess(), revId, subp.getReason(),subp.getLogEntityId(), false));
				}
			}
			String resultJson = JSONResultUtil.getArrayResultJson(result);
			subp.setReturnJson(resultJson);
			subp.setLogResultJson(resultJson);
			EleasingFacadeUtil.updateLogEntity(ctx,subp);
			MyLogUtil.write("多条类明细更新实体日志完成",subp.getLogEntityId());
			return result;
		}
     //调息逻辑处理
		protected int genAdjustInterest() throws Exception {
			String arrayJson=p.getJson();
			ArrayList<Map<String, String>> rs = new ArrayList<Map<String, String>>();
			Object[] adjustObjects = null;
			try {
				JSONArray adjustJson = JSONArray.fromObject(arrayJson);
				adjustObjects = adjustJson.toArray();
				/**
				 * 通过每个批次的第一条数据进行处理
				 * @author weishengli
				 * @date 2020-12-22
				 */
				if(adjustJson.size() > 0){
					SummaryLPRInfo sli = new SummaryLPRInfo();
					//第一条数据
					JSONObject firstData = adjustJson.getJSONObject(0);
					//流程ID
					String flowUnid = firstData.getString("flowUnid");
					//本次批次号
					int currentBatch = firstData.getInt("currentBatch");
					//总批次数
					int allBatch = firstData.getInt("allBatch");
					//封装其他信息
					LPRUtils.packageSummaryLPRInfo(sli, firstData, flowUnid, currentBatch,allBatch);
					/*
					 * 前置校验
					 *  1、所传批次数据是否已被传输；
					 *  2、所传流程的所有批次是否均已被传输；
					 *  3、传输的当前批次数是否大于总批次数；
					 */
					LPRUtils.beforeCheck(ctx,flowUnid,currentBatch,allBatch);
					/*
					 * 封装调息汇总信息
					 */
					LPRUtils.saveSummaryLPRInfo(ctx,sli);	
				}
			} catch (Exception e) {
				MyLogUtil.write("调息解析出错或者LPR校验不通过",p.getLogEntityId());
				throw new Exception("调息解析出错，原因："+e.getMessage());
			}
			int finishCount = 0;
			int finishRowCount = -1;
			if(adjustObjects.length>1){
				//有超过一条调息记录
				p.setIsContract(false);
				p.setErrorType("split");
				p.setBillType("调息单");
				p.setReason("该调息报文存在多条调息记录，已将报文拆分至子日志执行处理，本原始报文仅作留档");
				p.setIsSuccess(true);
				p.setIsPartSuccess(true);
				p.setDescription("已拆分");
				String[] rsJsons = JSONResultUtil.getResultJson(p);
				//p.setReturnJson(rsJsons[1]);
				p.setLogResultJson(rsJsons[0]);
				p.setNeedSub(true);
				EleasingFacadeUtil.updateLogEntity(ctx, p);
				
				MyLogUtil.write("调息记录拆分多条，更新主日志完成",p.getLogEntityId());
			}
			else{
				MyLogUtil.write("只需生成一张调息单",p.getLogEntityId());
			}
			
			for (int i = 0; i < adjustObjects.length; i++) {
				Map<String, String> rsMap = new HashMap<String, String>();
				JSONArray JsonArray = new JSONArray();
				JsonArray.add(adjustObjects[i]);
				String Json = JsonArray.toString();
				// 调息的解析格式是jsonArray所以即使只有一条，也要按照jsonArray形式记录日志
				
				EleasingFacadeParm subp;
				if(p.needSub())
				{
					subp=p.createSubParm(Json);
					EleasingFacadeUtil.addLogEntity(ctx, subp);
					MyLogUtil.write("调息主日志"+subp.getMainLogId()+"产生子日志"+subp.getLogEntityId(),subp.getMainLogId());
				}
				else{
					subp=p.createCloneParm();
					MyLogUtil.write("调息无需产生子日志",subp.getLogEntityId());
				}
				GenAdjustInterestUtil.genBill(ctx, subp);
				


				rsMap = JSONResultUtil.getResultMap(subp.getIsPartSuccess(), subp.getBizBillId(), subp.getReason(), subp.getLogEntityId(),true);
				ArrayList<Map<String, String>> list = new ArrayList<Map<String, String>>();
				list.add(rsMap);
				String logResult = JSONResultUtil.getArrayResultJson(list);
				subp.setLogResultJson(logResult);
				EleasingFacadeUtil.updateLogEntity(ctx,subp);

				rs.add(rsMap);
			}// 循环结束
			p.setReturnJson(JSONResultUtil.getArrayResultJson(rs));
			return rs.size();
		}

		//已弃用
		protected String dealQueryInvoice(Context ctx,Map<String, String> map)throws Exception{
			return "";
		}

		protected Map<String, String> addBankCash(Map<String, String> map,
				String key, String groupKey) {
			if ("bankCash".equals(groupKey)) {
				String str = map.get("contractNumber").substring(0, 4);
				if ("XWCL".equals(str)) {
					if ((null == map.get("bankCash") || "".equals(map
							.get("bankCash")))) {
						if (!"".equals(key)) {
							map.put("bankCash", key);
						}
					}
					if (null == map.get("totalAmount")
							|| "".equals(map.get("totalAmount"))) {
						map.put("totalAmount", map.get("revRent"));
					}
					if (null == map.get("revAccountNumber")
							|| "".equals(map.get("revAccountNumber"))) {
						map.put("revAccountNumber", map.get("revBank"));
					}
				}
			}
			return map;
		}
	
}
