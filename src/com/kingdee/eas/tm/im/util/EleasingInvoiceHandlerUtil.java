package com.kingdee.eas.tm.im.util;

import java.math.BigDecimal;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.json.JSONException;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4FilterCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.utils.BizInterfaceLogUtils;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;

/**
 * 新版本开票兼容-入口工具类
 * @author weishengli
 * @date 2020-10-21
 */
public class EleasingInvoiceHandlerUtil {

	/**
	 * 旧版本开票处理
	 * @param ctx
	 * @param data
	 * @param dataFilter
	 * @param iili
	 * @param errorArray
	 * @param errorMsg
	 * @throws EASBizException
	 * @throws BOSException
	 * @throws JSONException
	 */
	public static void oldInvoiceHandle(Context ctx, String bizSysNo, String data,BizInterfaceConfigEntry4FilterCollection dataFilter,InvoiceIntefaceLogInfo iili, JSONArray errorArray,StringBuffer errorMsg) throws EASBizException, BOSException,JSONException {
		//数据集
		JSONArray dataArray = JSONObject.parseArray(data);
		for (int j = 0; j < dataArray.size(); j++) {
			//对应数据结果
			JSONObject dataParams = dataArray.getJSONObject(j);
			if (dataFilter.size() > 0) {
				/*
				 * 配置了过滤条件，预留后期扩展
				 * @CASE 1
				 */
			}else{
				/*
				 * 未配置过滤条件
				 * @CASE 2
				 */
				//提示信息JSON
				JSONObject errorJson = new JSONObject();
				//单条提示信息
				StringBuffer alongErrorMsg = new StringBuffer("");
				//日志对象赋值·2019.12.11适配批量，不进行赋值
				//iili.setCompany(dataParams.getString("company"));
				//任务种类
				String bizTypeName = dataParams.getString("bizTypeNumber");
				if("INV".equals(bizTypeName)){
					//金额
					BigDecimal amout = dataParams.getBigDecimal("amount");
					if (amout.compareTo(BigDecimal.ZERO) == 0 ) {
						errorMsg.append( "→·传输的数据[开票任务："+dataParams.getString("bizID")+"]对应金额为0。·←");
					}else{
						//开发票-开票申请单
						EleasingInvoiceHandlerUtilProcess.creatInvoiceReq(ctx,bizSysNo, dataParams,iili,errorMsg,alongErrorMsg,false);
						if(alongErrorMsg.length() > 0){
							errorJson.put("reason", alongErrorMsg.toString());
							errorJson.put("success", "0");
							errorJson.put("revId", dataParams.getString("bizID"));
						}else{
							errorJson.put("reason", "开发票流程接收成功。");
							errorJson.put("success", "1");
							errorJson.put("revId", dataParams.getString("bizID"));
						}
						errorArray.add(errorJson);
					}
				}else if("ORRECE".equals(bizTypeName)||"ELRECE".equals(bizTypeName)){
					//金额
					BigDecimal amout = dataParams.getBigDecimal("amount");
					if (amout.compareTo(BigDecimal.ZERO) == 0 ) {
						errorMsg.append( "→·传输的数据[开收据任务："+dataParams.getString("bizID")+"]对应金额为0。·←");
					}else{
						//开收据
						EleasingInvoiceHandlerUtilProcess.creatInvoicePrintBill(ctx, bizSysNo, dataParams,iili, errorMsg, alongErrorMsg,false);
						if(alongErrorMsg.length() > 0){
							errorJson.put("reason", alongErrorMsg.toString());
							errorJson.put("success", "0");
							errorJson.put("revId", dataParams.getString("bizID"));
						}else{
							errorJson.put("reason", "开收据流程接收成功。");
							errorJson.put("success", "1");
							errorJson.put("revId", dataParams.getString("bizID"));
						}
						errorArray.add(errorJson);
					}
				}else if("REVO".equals(bizTypeName)){
					//撤销
					EleasingInvoiceHandlerUtilProcess.revokeInvoiceTask(ctx, bizSysNo, dataParams,iili, errorMsg,alongErrorMsg,false);
					if(alongErrorMsg.length() > 0){
						errorJson.put("reason", alongErrorMsg.toString());
						errorJson.put("success", "0");
						errorJson.put("revId", dataParams.getString("bizID"));
					}else{
						errorJson.put("reason", "撤销开票任务成功。");
						errorJson.put("success", "1");
						errorJson.put("revId", dataParams.getString("bizID"));
					}
					errorArray.add(errorJson);
				}else if("REDRU".equals(bizTypeName)){
					//红冲
					EleasingInvoiceHandlerUtilProcess.redRushInvoice(ctx, bizSysNo, dataParams,iili, errorMsg, alongErrorMsg,false);
					if(alongErrorMsg.length() > 0){
						errorJson.put("reason", alongErrorMsg.toString());
						errorJson.put("success", "0");
						errorJson.put("revId", dataParams.getString("bizID"));
					}else{
						errorJson.put("reason", "红冲发票流程接收成功。");
						errorJson.put("success", "1");
						errorJson.put("revId", dataParams.getString("bizID"));
					}
					errorArray.add(errorJson);
				}else if("TOVOID".equals(bizTypeName)){
					//作废
					EleasingInvoiceHandlerUtilProcess.toVoidInvoice(ctx, bizSysNo, dataParams,iili, errorMsg, alongErrorMsg,false);
					if(alongErrorMsg.length() > 0){
						errorJson.put("reason", alongErrorMsg.toString());
						errorJson.put("success", "0");
						errorJson.put("revId", dataParams.getString("bizID"));
					}else{
						errorJson.put("reason", "作废发票流程接收成功。");
						errorJson.put("success", "1");
						errorJson.put("revId", dataParams.getString("bizID"));
					}
					errorArray.add(errorJson);
				}else{
					errorJson.put("reason", "[开票任务："+dataParams.getString("bizID")+"]对应的任务种类不存在或错误。");
					errorJson.put("success", "0");
					errorJson.put("revId", dataParams.getString("bizID"));
					errorArray.add(errorJson);
					errorMsg.append( "[开票任务："+dataParams.getString("bizID")+"]对应的任务种类不存在或错误。");
				}
			}
		}
	}

	/**
	 * 新版本开票处理
	 * @param ctx
	 * @param data
	 * @param dataFilter
	 * @param iili
	 * @param errorArray
	 * @param errorMsg
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @throws EASBizException
	 * @throws BOSException
	 * @throws JSONException 
	 * @throws JSONException
	 */
	public static void newInvoiceHandle(Context ctx, String bizSysNo, String transNo, String data,BizInterfaceConfigEntry4FilterCollection dataFilter,InvoiceIntefaceLogInfo iili, JSONArray errorArray,StringBuffer errorMsg) throws EASBizException, BOSException, JSONException {
		
		//数据集
		JSONArray dataArray = JSONObject.parseArray(data);
		for (int j = 0; j < dataArray.size(); j++) {
			//对应数据结果
			JSONObject dataParams = dataArray.getJSONObject(j);
			/*
			 * 未配置过滤条件
			 * @CASE 2
			 */
			//提示信息JSON
			JSONObject errorJson = new JSONObject();
			//单条提示信息
			StringBuffer alongErrorMsg = new StringBuffer("");
			//任务种类
			String bizTypeName = dataParams.getString("bizTypeNumber");
			errorJson.put("bizTypeNumber", bizTypeName);
			if("INV".equals(bizTypeName)){
				//金额
				BigDecimal amout = dataParams.getBigDecimal("amount");
				if (amout.compareTo(BigDecimal.ZERO) == 0 ) {
					errorMsg.append( "→·传输的数据[开票任务："+dataParams.getString("bizID")+"]对应金额为0。·←");
				}else{
					//开发票-开票申请单
					EleasingInvoiceHandlerUtilProcess.creatInvoiceReq(ctx, bizSysNo, dataParams,iili,errorMsg,alongErrorMsg,true);
					if(alongErrorMsg.length() > 0){
						errorJson.put("reason", alongErrorMsg.toString());
						errorJson.put("success", "0");
						errorJson.put("revId", dataParams.getString("bizID"));
					}else{
						errorJson.put("reason", "开发票流程接收成功。");
						errorJson.put("success", "1");
						errorJson.put("revId", dataParams.getString("bizID"));
					}
					errorArray.add(errorJson);
				}
			}else if("REC".equals(bizTypeName)){
				//金额
				BigDecimal amout = dataParams.getBigDecimal("amount");
				if (amout.compareTo(BigDecimal.ZERO) == 0 ) {
					errorMsg.append( "→·传输的数据[开收据任务："+dataParams.getString("bizID")+"]对应金额为0。·←");
				}else{
					//开收据
					EleasingInvoiceHandlerUtilProcess.creatInvoicePrintBill(ctx, bizSysNo, dataParams,iili, errorMsg, alongErrorMsg,true);
					if(alongErrorMsg.length() > 0){
						errorJson.put("reason", alongErrorMsg.toString());
						errorJson.put("success", "0");
						errorJson.put("revId", dataParams.getString("bizID"));
					}else{
						errorJson.put("reason", "开收据流程接收成功。");
						errorJson.put("success", "1");
						errorJson.put("revId", dataParams.getString("bizID"));
					}
					errorArray.add(errorJson);
				}
			}else if("REVO".equals(bizTypeName)){
				//撤销
				EleasingInvoiceHandlerUtilProcess.revokeInvoiceTask(ctx, bizSysNo, dataParams,iili, errorMsg,alongErrorMsg,true);
				if(alongErrorMsg.length() > 0){
					errorJson.put("reason", alongErrorMsg.toString());
					errorJson.put("success", "0");
					errorJson.put("revId", dataParams.getString("bizID"));
				}else{
					errorJson.put("reason", "撤销开票任务成功。");
					errorJson.put("success", "1");
					errorJson.put("revId", dataParams.getString("bizID"));
				}
				errorArray.add(errorJson);
			}else if("REDRU".equals(bizTypeName)){
				//红冲
				EleasingInvoiceHandlerUtilProcess.redRushInvoice(ctx, bizSysNo, dataParams,iili, errorMsg, alongErrorMsg,true);
				if(alongErrorMsg.length() > 0){
					errorJson.put("reason", alongErrorMsg.toString());
					errorJson.put("success", "0");
					errorJson.put("revId", dataParams.getString("bizID"));
				}else{
					errorJson.put("reason", "红冲发票流程接收成功。");
					errorJson.put("success", "1");
					errorJson.put("revId", dataParams.getString("bizID"));
				}
				errorArray.add(errorJson);
			}else if("TOVOID".equals(bizTypeName)){
				//作废
				EleasingInvoiceHandlerUtilProcess.toVoidInvoice(ctx, bizSysNo, dataParams,iili, errorMsg, alongErrorMsg,true);
				if(alongErrorMsg.length() > 0){
					errorJson.put("reason", alongErrorMsg.toString());
					errorJson.put("success", "0");
					errorJson.put("revId", dataParams.getString("bizID"));
				}else{
					errorJson.put("reason", "作废发票流程接收成功。");
					errorJson.put("success", "1");
					errorJson.put("revId", dataParams.getString("bizID"));
				}
				errorArray.add(errorJson);
			}else{
				errorJson.put("reason", "[开票任务："+dataParams.getString("bizID")+"]对应的任务种类不存在或错误。");
				errorJson.put("success", "0");
				errorJson.put("revId", dataParams.getString("bizID"));
				errorArray.add(errorJson);
				errorMsg.append( "[开票任务："+dataParams.getString("bizID")+"]对应的任务种类不存在或错误。");
			}
		}
	}
}
