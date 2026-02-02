package com.kingdee.eas.custom.gl.dei.tool.app;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import javax.ejb.*;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.google.gson.JsonObject;
import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.json.JSONUtils;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.bot.BOTRelationCollection;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK; //import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean; //import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.ormapping.ObjectStringPK;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import com.kingdee.eas.basedata.assistant.MeasureUnitInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bills.IncomeConfirmCacheTaskFacadeFactory;
import com.kingdee.eas.custom.bizinterface.IInvoiceMapping;
import com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.InvoiceTypeEnum;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogInfo;
import com.kingdee.eas.custom.commonutil.basedata.ICommonLog;
import com.kingdee.eas.custom.commonutil.basedata.StatusEnum;
import com.kingdee.eas.custom.gl.cf.CFModuleFacadeFactory;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacadeFactory;
import com.kingdee.eas.custom.gl.dei.util.DeiUtil;
import com.kingdee.eas.tm.common.httpClient.HttpClientUtil;
import com.kingdee.eas.tm.im.AbstractMakeInvoiceInfo;
import com.kingdee.eas.tm.im.IMakeInvoice;
import com.kingdee.eas.tm.im.IMakeInvoiceReq;
import com.kingdee.eas.tm.im.InvoiceBillStatus;
import com.kingdee.eas.tm.im.MakeInvoiceEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqCollection;
import com.kingdee.eas.tm.im.MakeInvoiceReqEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqFactory;
import com.kingdee.eas.tm.im.MakeInvoiceReqInfo;
import com.kingdee.eas.tm.im.TaxClassificationCodeCollection;
import com.kingdee.eas.tm.im.TaxClassificationCodeFactory;
import com.kingdee.eas.tm.im.client.comp.MakeInvoiceReqHelper;
import com.kingdee.eas.util.ExceptionUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class DegitalElecInvoiceFacadeControllerBean extends
		AbstractDegitalElecInvoiceFacadeControllerBean {
	private final String templateNum = "DEI_001";
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.dei.tool.app.DegitalElecInvoiceFacadeControllerBean");

	private final String INTERFACE_TYPE = "数电票";
	
	
	private JSONObject parseResponse(Context ctx, String type, String data){
		JSONObject jsonObj = new JSONObject();
		JSONObject jsonObjTemp = null;
		try {
			jsonObjTemp = pushBill2XH(ctx, type, data);
		} catch (Exception e) {
			jsonObj.put("msg", type + "调用失败");
			jsonObj.put("msg", e.getMessage());
			jsonObj.put("isSuccess", false);
			return jsonObj;
		}
		boolean isSuccess = true;
		String responseData = null;
		if (jsonObjTemp != null) {
			responseData = jsonObjTemp.getString("data");
			isSuccess = jsonObjTemp.getBoolean("success");
		}
		if (isSuccess) {
			jsonObj.put("msg", type + "调用成功");
			try {
				jsonObj.put("detail", DeiUtil.getDecodeBase64(ctx, responseData));
			} catch (BOSException e) {
				// TODO Auto-generated catch block
				jsonObj.put("detail", "解析data异常BOSException：" + e.getMessage());
				e.printStackTrace();
			} catch (UnsupportedEncodingException e) {
				jsonObj.put("detail", "解析data异常UnsupportedEncodingException：" + e.getMessage());
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} else {
			jsonObj.put("msg", type + "调用失败");
			jsonObj.put("detail", jsonObjTemp.getString("message"));
		}
		jsonObj.put("isSuccess", isSuccess);
		return jsonObj;
	}
	
	protected JSONObject _invoiceApply2XH(Context ctx, String bizID, String json)
			throws BOSException {
		JSONObject objectTemp = JSONObject.parseObject(json);
		JSONArray jsonArr = new JSONArray();
		jsonArr.add(objectTemp);
		JSONObject result = parseResponse(ctx, "BILL.PUSH", JSONObject
				.toJSONString(jsonArr));
		if (result.getBoolean("isSuccess")) {
			signMakeInvoiceReq(ctx, objectTemp.getString("billno"), "是");
		} 
		resultMsg(ctx, "开票申请", "invoiceApply2XH", bizID, json, result);
		return result;
		
	}
	private void formatDetailsMsg(StringBuffer sb, String pk, boolean isSuccess, String msg) {
		String result = "";
		if (isSuccess) {
			sb.append(pk).append("：推送成功\n");
		} else {
			sb.append(pk).append("：推送失败，原因:").append(msg).append("\n");
		}
	}
	@Override
	protected JSONObject _invoiceApply2XHBatch(Context ctx, String bizID, String json)
			throws BOSException {
		JSONArray arr = JSONArray.parseArray(json);
		StringBuffer sbTitle = new StringBuffer();
		StringBuffer sbDetails = new StringBuffer();
		JSONObject jsonObj = new JSONObject();
		int successTotal = 0, errorTotal = 0;
		for (int i = 0; i < arr.size(); i++) {
			JSONObject object = arr.getJSONObject(i);
			JSONObject jsonTemp = _invoiceApply2XH(ctx, bizID, JSONObject.toJSONString(object));
			Boolean isSuccess = jsonTemp.getBoolean("isSuccess");
			if (isSuccess) {
				successTotal++;
			} else {
				errorTotal++;
			}
			formatDetailsMsg(sbDetails, object.getString("billno"), isSuccess, jsonTemp.getString("msg"));
		}
		sbTitle.append("推送结束，成功").append(successTotal).append("条，失败").append(errorTotal).append("条，请查看详情");
		
		jsonObj.put("title", sbTitle.toString());
		jsonObj.put("detail", sbDetails.toString());
		return jsonObj;
	}

	@Override
	protected JSONObject _redConfirm2XH(Context ctx, String bizID, String json)
			throws BOSException {
		
		JSONObject result = parseResponse(ctx, "REDCONFIRMBILL.APPLY", json);
		JSONObject objectTemp = JSONObject.parseObject(json);
		resultMsg(ctx, "红字确认单", "redConfirm2XH",bizID, json, result);
		if (result.getBoolean("isSuccess")) {
			signMakeInvoice(ctx, objectTemp.getString("invoiceNo"), "是");
		}

		return result;
	}

	private void signMakeInvoice(Context ctx, String number, String isPush)
			throws BOSException {
		// TODO Auto-generated method stub

		String sql = "/*dialect*/update T_IM_MakeInvoice set CFIsPushXHExt = '"
				+ isPush + "' where FInvoiceNo = '" + number + "'";
		DbUtil.execute(ctx, sql);
	}

	@Override
	protected JSONObject _invoiceApply2XHWithDraw(Context ctx, String bizID,
			String json) throws BOSException {
		// TODO Auto-generated method stub
		JSONObject result = parseResponse(ctx, "BILL.WITHDRAW", json);
		JSONObject objectTemp = JSONObject.parseObject(json);
		resultMsg(ctx, "开票申请撤回", "invoiceApply2XHWithDraw", bizID, json, result);
		if (result.getBoolean("isSuccess")) {
			signMakeInvoiceReq(ctx, objectTemp.getString("serialNos"), "否");
		}
		return result;
	}

	private void signMakeInvoiceReq(Context ctx, String number, String isPush)
			throws BOSException {
		String sql = "/*dialect*/update T_IM_MakeInvoiceReq set CFIsPushXHExt = '"
				+ isPush + "' where fnumber = '" + number + "'";
		DbUtil.execute(ctx, sql);
	}
	@Override
	protected String _callXH(Context ctx, String type, String params)
			throws BOSException {
		Map paramMap = new HashMap<String, String>();
		JSONObject templateJson = CommonUtilFacadeFactory.getLocalInstance(ctx)
				.getTemplateJson(templateNum);
		String url = templateJson.getString("simApiUrl");
		String responseStr = null;
		String charset = templateJson.getString("charset");
		if (StringUtils.isEmpty(charset)) {
			charset = "utf-8";
		}
		paramMap.put("requestId", System.currentTimeMillis());
		paramMap.put("interfaceCode", type);
		paramMap.put("businessSystemCode", "EAS_SYSTEM");

		try {
			paramMap.put("data", new String(Base64.encodeBase64(params
					.getBytes(charset))));
		} catch (UnsupportedEncodingException e1) {
			// TODO Auto-generated catch block
			throw new BOSException("加密异常，字符集：" + charset);
		}
		// paramMap.put("data", new
		// String(Base64.decodeBase64(urlParams.getBytes())));

		String access_token = CommonUtilFacadeFactory.getLocalInstance(ctx)
				.getAccessToken(false);
		if (StringUtils.isEmpty(access_token)) {
			throw new BOSException("未获取到access_token");
		}
		try {
			responseStr = HttpClientUtil.doPost(url + "?access_token="
					+ access_token, JSONObject.toJSONString(paramMap));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			throw new BOSException("推送" + type + "出错，"
					+ e.getMessage());
		}
		return responseStr;
	}
	private JSONObject pushBill2XH(Context ctx, String interfaceCode,
			String data) throws BOSException {
		String responseStr = _callXH(ctx, interfaceCode, data);
		if (responseStr == null) {
			throw new BOSException("推送" + interfaceCode + "出错，response为空。");
		}
		JSONObject result = (JSONObject) JSONObject.parseObject(responseStr);
		return result;
	}

	@Override
	protected JSONObject _invoiceApply2XHWithDrawBatch(Context ctx, String bizID,
			String json) throws BOSException {
		// TODO Auto-generated method stub
		JSONArray arr = JSONArray.parseArray(json);
		StringBuffer sbTitle = new StringBuffer();
		StringBuffer sbDetails = new StringBuffer();
		JSONObject jsonObj = new JSONObject();
		int successTotal = 0, errorTotal = 0;
		for (int i = 0; i < arr.size(); i++) {
			JSONObject object = arr.getJSONObject(i);
			JSONObject jsonTemp = _invoiceApply2XHWithDraw(ctx, bizID, JSONObject.toJSONString(object));
			Boolean isSuccess = jsonTemp.getBoolean("isSuccess");
			if (isSuccess) {
				successTotal++;
			} else {
				errorTotal++;
			}
			formatDetailsMsg(sbDetails, object.getString("serialNos"), isSuccess, jsonTemp.getString("msg"));
		}
		sbTitle.append("推送结束，成功").append(successTotal).append("条，失败").append(errorTotal).append("条，请查看详情");
		
		jsonObj.put("title", sbTitle.toString());
		jsonObj.put("detail", sbDetails.toString());
		return jsonObj;
		
		
	}

	@Override
	protected JSONObject _invoiceApply2XHWithDrawFront(Context ctx, Set billIdSet)
			throws BOSException {
		// TODO Auto-generated method stub
		JSONObject jsonObj = new JSONObject();
		Map<String, Object> resultMap = new HashMap<String, Object>();
		if (billIdSet == null) {
			jsonObj.put("title", "请求数据集合为空");
			return jsonObj;
		}
		int size = billIdSet.size();
		if (size == 0) {
			jsonObj.put("title", "请求数据集合没有元素");
			return jsonObj;
		}
		int errorTotal = 0;
		int successTotal = 0;
		StringBuffer sbDetails = new StringBuffer();
		for (Object billId : billIdSet) {
			String billIdStr = billId.toString();
			JSONObject jsonParam = jsonObj = DeiUtil.parseJsonOfWithDraw(ctx, billIdStr);
			JSONObject jsonTemp = _invoiceApply2XHWithDraw(ctx, "MANUAL-" + System.currentTimeMillis(), JSONObject.toJSONString(jsonParam));
			Boolean isSuccess = jsonTemp.getBoolean("isSuccess");
			if (isSuccess) {
				successTotal++;
			} else {
				errorTotal++;
			}
			formatDetailsMsg(sbDetails, jsonParam.getString("serialNos"), isSuccess, jsonTemp.getString("msg"));
		}
		StringBuffer sbTitle = new StringBuffer();
		sbTitle .append("推送结束，成功").append(successTotal).append("条，失败").append(errorTotal).append("条，请查看详情");
		
		jsonObj.put("title", sbTitle.toString());
		jsonObj.put("detail", sbDetails.toString());
		return jsonObj;
		
	}

	@Override
	protected JSONObject _invoiceApply2XHFront(Context ctx, Set billIdSet)
			throws BOSException {
		// TODO Auto-generated method stub
		JSONObject jsonObj = new JSONObject();
		Map<String, Object> resultMap = new HashMap<String, Object>();
		if (billIdSet == null) {
			jsonObj.put("title", "请求数据集合为空");
			return jsonObj;
		}
		int size = billIdSet.size();
		if (size == 0) {
			jsonObj.put("title", "请求数据集合没有元素");
			return jsonObj;
		}
		int errorTotal = 0;
		int successTotal = 0;
		StringBuffer sbDetails = new StringBuffer();
		for (Object billId : billIdSet) {
			String billIdStr = billId.toString();
			
			try {
				DeiUtil.checkMakeInvoiceReqLegel(ctx, billIdStr);
			} catch (Exception e) {
				errorTotal++;
				sbDetails.append(e.getMessage()).append("\n");
				continue;
			}
			JSONObject jsonParam = DeiUtil.parseJsonOfMakeInvoiceReq(ctx, billIdStr);
			JSONObject jsonTemp = _invoiceApply2XH(ctx, "MANUAL-" + System.currentTimeMillis(), JSONObject.toJSONString(jsonParam));
			Boolean isSuccess = jsonTemp.getBoolean("isSuccess");
			if (isSuccess) {
				successTotal++;
			} else {
				errorTotal++;
			}
			formatDetailsMsg(sbDetails, jsonParam.getString("billno"), isSuccess, jsonTemp.getString("msg"));
		}
		StringBuffer sbTitle = new StringBuffer();
		sbTitle .append("推送结束，成功").append(successTotal).append("条，失败").append(errorTotal).append("条，请查看详情");
		
		jsonObj.put("title", sbTitle.toString());
		jsonObj.put("detail", sbDetails.toString());
		return jsonObj;
	}

	@Override
	protected JSONObject _redConfirm2XHFront(Context ctx, Set billIdSet)
			throws BOSException {
		JSONObject jsonObj = new JSONObject();
		Map<String, Object> resultMap = new HashMap<String, Object>();
		if (billIdSet == null) {
			jsonObj.put("title", "请求数据集合为空");
			return jsonObj;
		}
		int size = billIdSet.size();
		if (size == 0) {
			jsonObj.put("title", "请求数据集合没有元素");
			return jsonObj;
		}
		int errorTotal = 0;
		int successTotal = 0;
		StringBuffer sbDetails = new StringBuffer();
		for (Object billId : billIdSet) {
			String billIdStr = billId.toString();
			try {
				DeiUtil.checkMakeInvoiceLegel(ctx, billIdStr);
			} catch (Exception e) {
				errorTotal++;
				sbDetails.append(e.getMessage()).append("\n");
				continue;
			}
			jsonObj = DeiUtil.parseJsonOfMakeInvoice(ctx, billIdStr);
			JSONObject jsonTemp = _redConfirm2XH(ctx, "MANUAL-" + System.currentTimeMillis(), JSONObject.toJSONString(jsonObj));
			Boolean isSuccess = jsonTemp.getBoolean("isSuccess");
			if (isSuccess) {
				successTotal++;
			} else {
				errorTotal++;
			}
			formatDetailsMsg(sbDetails, jsonObj.getString("invoiceNo"), isSuccess, jsonTemp.getString("msg"));
		}
		StringBuffer sbTitle = new StringBuffer();
		sbTitle .append("推送结束，成功").append(successTotal).append("条，失败").append(errorTotal).append("条，请查看详情");
		
		jsonObj.put("title", sbTitle.toString());
		jsonObj.put("detail", sbDetails.toString());
		
		return jsonObj;
	}

	private void formatMap(Map resultMap, int code, boolean success,
			String msg, String detailMsg) {
		resultMap.put("code", code);
		resultMap.put("status", success);
		resultMap.put("msg", msg);
		resultMap.put("detailMsg", detailMsg);
	}

	@Override
	protected JSONObject _redConfirm2XHBatch(Context ctx, String bizID, String jsonArr)
			throws BOSException {
		// TODO Auto-generated method stub
		
		JSONArray arr = JSONArray.parseArray(jsonArr);
		StringBuffer sbTitle = new StringBuffer();
		StringBuffer sbDetails = new StringBuffer();
		JSONObject jsonObj = new JSONObject();
		int successTotal = 0, errorTotal = 0;
		for (int i = 0; i < arr.size(); i++) {
			JSONObject object = arr.getJSONObject(i);
			JSONObject jsonTemp = _redConfirm2XH(ctx, bizID, JSONObject.toJSONString(object));
			Boolean isSuccess = jsonTemp.getBoolean("isSuccess");
			if (isSuccess) {
				successTotal++;
			} else {
				errorTotal++;
			}
			formatDetailsMsg(sbDetails, object.getString("serialNos"), isSuccess, jsonTemp.getString("msg"));
		}
		sbTitle.append("推送结束，成功").append(successTotal).append("条，失败").append(errorTotal).append("条，请查看详情");
		
		jsonObj.put("title", sbTitle.toString());
		jsonObj.put("detail", sbDetails.toString());
		return jsonObj;
		
	}

	private void resultMsg(Context ctx, String interfaceTypeSub, String method, 
			String eleasingCode, String jsonStr, JSONObject result) {
		try {
			updateLog(ctx, interfaceTypeSub, method, eleasingCode, jsonStr, result);
		} catch (BOSException e) {
			logger.error("updateLog_____BOSException:" + e.getMessage());
			e.printStackTrace();
		} catch (EASBizException e) {
			logger.error("updateLog_____EASBizException:" + e.getMessage());
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private void updateLog(Context ctx, String interfaceTypeSub, String methodName, String eleasingCode, String jsonStr, JSONObject result) throws BOSException, EASBizException{
		ICommonLog commonLog = CommonLogFactory.getLocalInstance(ctx);
//		String pk = interfaceTypeSub + "_" + eleasingCode;
		String oql = "where eleasingCode = '" + eleasingCode + "' and description = '" + methodName + "'";
		CommonLogInfo logInfo = commonLog.getCommonLogCollection(oql).get(0);
		boolean isSuccess = result.getBoolean("isSuccess");
		if (logInfo == null) {
			StackTraceElement[] stackTrace = Thread.currentThread()
			.getStackTrace();
//			String methodName = null;
//			if (stackTrace != null && stackTrace.length > 3) {
//				methodName = stackTrace[3].getMethodName().replaceAll("_", "");
//			}
			com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory.getLocalInstance(ctx).addLog(
					this.INTERFACE_TYPE + "_" + interfaceTypeSub, eleasingCode,
					jsonStr, JSONObject.toJSONString(result), isSuccess, methodName);
		} else {
			logInfo.setStatus(isSuccess ? StatusEnum.SUCCESS : StatusEnum.FAIL);
			logInfo.setResponseMsg(JSONObject.toJSONString(result));
			SelectorItemCollection sic = new SelectorItemCollection();
			sic.add(new SelectorItemInfo("status"));
			sic.add(new SelectorItemInfo("responseMsg"));
			commonLog.updatePartial(logInfo, sic);
		}
	}
	
	@Override
	protected void _redConfirm2XHRevoke(Context ctx, JSONObject jsonObj)
			throws BOSException {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected Map _redConfirm2XHRevokeFront(Context ctx, Set billIdSet)
			throws BOSException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected void _botpMakeInvoiceOfXH(Context ctx, String params)
			throws BOSException {
		// TODO Auto-generated method stub
		if (StringUtils.isEmpty(params)) {
			return;
		}
		JSONObject parseObject = JSONObject.parseObject(params);
		String reqBillID = parseObject.getString("sourceBillId");
		String invoiceBillId = parseObject.getString("destBillId");
		//红票蓝票反写逻辑
		newInvoiceFun(ctx, reqBillID, invoiceBillId);
		IMakeInvoice makeInvoiceInstance = MakeInvoiceFactory
				.getLocalInstance(ctx);
		MakeInvoiceInfo invoiceInfo = makeInvoiceInstance
				.getMakeInvoiceCollection(
						"select id, isRedVoice where id = '" + invoiceBillId
								+ "'").get(0);
		if (invoiceInfo != null) {
			if (invoiceInfo.isIsRedVoice()) {
				redFun(ctx, reqBillID, invoiceBillId);
			} else {
				oldInvoiceFun(ctx, reqBillID, invoiceBillId);
			}
			ArrayList<String> billIDList = new ArrayList<String>();
			billIDList.add(invoiceBillId);
			try {
				CommonUtilFacadeFactory.getLocalInstance(ctx).callEleasingFun(billIDList);
			} catch (EASBizException e) {
				logger.error("自动回传开票失败：" + e.getMessage());
			}
		}

	}

	private void redFun(Context ctx, String reqBillId, String invoiceId) {
		// TODO Auto-generated method stub
		// 红字申请成功，更新税务数据映射
		String oql = "select id, invoiceNo, createTime, oldEleasingInvoiceId\n"
				+ "where id = '" + reqBillId

				+ "'";
		try {
			IMakeInvoiceReq makeInvoiceReqInstance = MakeInvoiceReqFactory
					.getLocalInstance(ctx);
			IMakeInvoice makeInvoiceInstance = MakeInvoiceFactory
					.getLocalInstance(ctx);
			IInvoiceMapping invoiceMappingInstance = InvoiceMappingFactory
					.getLocalInstance(ctx);
			MakeInvoiceReqInfo reqInfo = makeInvoiceReqInstance
					.getMakeInvoiceReqCollection(oql).get(0);
			String bizID = reqInfo.getString("oldEleasingInvoiceId");
			MakeInvoiceInfo invoiceInfo = makeInvoiceInstance
					.getMakeInvoiceCollection(
							"select id, invoiceNo, invoiceUrl, createTime  where id = '"
									+ invoiceId + "'").get(0);
			InvoiceMappingInfo invoiceMappingInfo = invoiceMappingInstance
					.getInvoiceMappingCollection(
							"select *,MoreInvoiceEntry.* where InvoiceTaskId = '"
									+ bizID + "'").get(0);
			if (invoiceMappingInfo != null) {
				InvoiceMappingMoreInvoiceEntryInfo entryInfo = new InvoiceMappingMoreInvoiceEntryInfo();
				entryInfo.setParent(invoiceMappingInfo);
				entryInfo.setInvoiceReqID(reqBillId);
				entryInfo.setInvoiceReqCreatTime(reqInfo.getCreateTime());
				entryInfo.setInvoiceDoneCreatTime(invoiceInfo.getCreateTime());
				entryInfo.setInvoiceID(invoiceId);
				entryInfo.setInvoiceCreatTime(new Date());
				entryInfo.setInvoiceDone_Number(invoiceInfo.getInvoiceNo());
				entryInfo.setInvoiceDownloadURL(invoiceInfo.getInvoiceUrl());
				InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx)
						.addnew(entryInfo);
				SelectorItemCollection sic = new SelectorItemCollection();
				sic.add(new SelectorItemInfo("currentStatus"));
				invoiceMappingInfo
						.setCurrentStatus(InvoiceTypeEnum.CREAT_REDINVOICE);
				invoiceMappingInstance.updatePartial(invoiceMappingInfo, sic);
			}
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	private void newInvoiceFun(Context ctx, String reqBillID,
			String invoiceBillId) throws BOSException {
		// TODO Auto-generated method stub

		String oql = "select id, invoiceNo, invoicedAmt, entries.contractNumber, oldEleasingInvoiceId, oldEleasingInvoiceType,\n"
				+ "entries.bizType, entries.costType, entries.periodNumber, entries.productName, entries.planId, createTime,\n"
				+ "entries.unit.id, sourceFunction, entries.taxClassificationCode\n"
				+ "where id = '" + reqBillID + "'";
		IMakeInvoiceReq makeInvoiceReqInstance = MakeInvoiceReqFactory
				.getLocalInstance(ctx);
		IMakeInvoice makeInvoiceInstance = MakeInvoiceFactory
				.getLocalInstance(ctx);
		MakeInvoiceReqInfo reqInfo = makeInvoiceReqInstance
				.getMakeInvoiceReqCollection(oql).get(0);
		MakeInvoiceInfo invoiceInfo = makeInvoiceInstance
				.getMakeInvoiceCollection(
						"where id = '" + invoiceBillId
								+ "'").get(0);
		// 更新开票单信息
		String bizID = reqInfo.getString("oldEleasingInvoiceId");
		String type = reqInfo.getString("oldEleasingInvoiceType");
		if (invoiceInfo.isIsRedVoice()) {
			type = "REDRU";
		}
		String bizSysNo = reqInfo.getSourceFunction();
		invoiceInfo.setSourceFunction(bizSysNo);
		String planId = reqInfo.getEntries().get(0).get(
				"planId") == null ? " " : reqInfo
				.getEntries().get(0).getString("planId");
		// 合同信息2020-05-29（判空处理，兼容线下）
		String contractNumber = reqInfo.getEntries()
				.get(0).get("contractNumber") == null ? ""
				: reqInfo.getEntries().get(0)
						.getString("contractNumber");
		invoiceInfo.setInvoiceType(PayInvoiceTypeEnum.ELECTRONICINVOICE);
		invoiceInfo.put("oldEleasingInvoiceId", bizID);
		invoiceInfo.put("oldEleasingInvoiceType", type);
		invoiceInfo.setStatus(InvoiceBillStatus.MAKED);
		// TODO 暂定一条明细
		MakeInvoiceEntryInfo invoiceEntryInfo = invoiceInfo.getEntries().get(0);
		
		MakeInvoiceReqEntryInfo reqEntryInfo = reqInfo.getEntries().get(0);
		String taxClassificationCode = reqEntryInfo.getTaxClassificationCode();
		if (!StringUtils.isEmpty(taxClassificationCode)) {
			//税收简称
			EntityViewInfo viewInfo = new EntityViewInfo();  
			viewInfo.setFilter(new FilterInfo());
	        viewInfo.getFilter().getFilterItems().add(
	        		new FilterItemInfo("mergeCode", taxClassificationCode, CompareType.EQUALS));
	        viewInfo.getSelector().add(new SelectorItemInfo("*"));
	        TaxClassificationCodeCollection coll;
	        if(ctx != null) {
	        	coll = TaxClassificationCodeFactory.getLocalInstance(ctx).getTaxClassificationCodeCollection(viewInfo);
			} else {
				coll = TaxClassificationCodeFactory.getRemoteInstance().getTaxClassificationCodeCollection(viewInfo);
			}
	        if (coll != null && coll.size() > 0) {
	        	invoiceEntryInfo.setTaxClassName(coll.get(0).getSimpleName());
	        }
		}
		invoiceEntryInfo.put("contractNumber", reqEntryInfo
				.get("contractNumber"));
		invoiceEntryInfo.put("bizType", reqEntryInfo.get("bizType"));
		invoiceEntryInfo.put("costType", reqEntryInfo.get("costType"));
		invoiceEntryInfo.put("periodNumber", reqEntryInfo.get("periodNumber"));
		invoiceEntryInfo.put("produceName", reqEntryInfo.get("productName"));
		MeasureUnitInfo item = reqEntryInfo.getUnit();
//		invoiceEntryInfo.put("measureUnit", reqEntryInfo.getObjectValue("unit") == null ? "" : reqEntryInfo.getObjectValue("unit").get("id"));
		invoiceEntryInfo.setMeasureUnit(item);

		/**
		 * Step 1 ： 更新合同信息
		 */
		// 设置合同新2020-05-29
		invoiceEntryInfo.setString("planId", planId);
		invoiceEntryInfo.setString("contractNumber", contractNumber);
		// 合同相关的内容：是否出表，是否封包，资产包，项目
		if (contractNumber != null && !"".equals(contractNumber)) {
			/*
			 * 合同
			 */
			TenantContractCollection tcc = TenantContractFactory
					.getLocalInstance(ctx).getTenantContractCollection(
							"where number = '" + contractNumber
									+ "' and islast = 1");
			if (tcc.size() > 0) {
				TenantContractInfo tci = tcc.get(0);
				// 是否封包
				if (tci.getPackageDate() != null) {
					invoiceEntryInfo.setString("isPackage", "1");
				} else {
					invoiceEntryInfo.setString("isPackage", "0");
				}
				// 是否出表
				if (tci.getExportDate() != null) {
					if (tci.getImportDate() != null) {
						invoiceEntryInfo.setString("isOutTable", "0");
					} else {
						invoiceEntryInfo.setString("isOutTable", "1");
					}
				} else {
					invoiceEntryInfo.setString("isOutTable", "0");
				}
				// 资产包
				if (tci.getPackageName() != null
						&& !"".equals(tci.getPackageName())) {
					/*
					 * 资产包
					 */
					GeneralAsstActTypeCollection gaatc = GeneralAsstActTypeFactory
							.getLocalInstance(ctx)
							.getGeneralAsstActTypeCollection(
									"where number = '"
											+ tci.getPackageName()
											+ "' and group.id = 'IBUAAAAAE5YF0s0M'");
					if (gaatc.size() > 0) {
						invoiceEntryInfo.put("packageName", gaatc.get(0));
					}
				}
			} else {
				// 合同未找到，则默认是否出表、是否封包均为“否”
				invoiceEntryInfo.setString("isPackage", "0");
				invoiceEntryInfo.setString("isOutTable", "0");
			}
			/*
			 * 项目
			 */
			GeneralAsstActTypeCollection gaatc = GeneralAsstActTypeFactory
					.getLocalInstance(ctx)
					.getGeneralAsstActTypeCollection(
							"where number = '"
									+ contractNumber
									+ "' and group.id = 'IBUAAAAAE5AF0s0M'");
			if (gaatc.size() > 0) {
				invoiceEntryInfo.put("projectName", gaatc.get(0));
			}
		} else {
			// 无合同号，则默认是否出表、是否封包均为“否”
			invoiceEntryInfo.setString("isPackage", "0");
			invoiceEntryInfo.setString("isOutTable", "0");
		}
		
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("sourceFunction"));
		sic.add(new SelectorItemInfo("invoiceType"));
		sic.add(new SelectorItemInfo("oldEleasingInvoiceId"));
		sic.add(new SelectorItemInfo("oldEleasingInvoiceType"));
		sic.add(new SelectorItemInfo("entries.contractNumber"));
		sic.add(new SelectorItemInfo("entries.bizType"));
		sic.add(new SelectorItemInfo("entries.costType"));
		sic.add(new SelectorItemInfo("entries.periodNumber"));
		sic.add(new SelectorItemInfo("status"));
		sic.add(new SelectorItemInfo("entries.produceName"));
		sic.add(new SelectorItemInfo("entries.measureUnit"));
		sic.add(new SelectorItemInfo("entries.taxClassName"));
		
		sic.add(new SelectorItemInfo("entries.isPackage"));
		sic.add(new SelectorItemInfo("entries.isOutTable"));
		sic.add(new SelectorItemInfo("entries.projectName"));
		sic.add(new SelectorItemInfo("entries.packageName"));
		sic.add(new SelectorItemInfo("entries.planId"));
		
		try {
			makeInvoiceInstance.updatePartial(invoiceInfo, sic);
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		IncomeConfirmCacheTaskFacadeFactory.getLocalInstance(ctx).debitMappingCache(invoiceInfo);
	}

	private void oldInvoiceFun(Context ctx, String reqBillID,
			String invoiceBillId) {
		// TODO Auto-generated method stub
		try {
			newUpdateMakeInvoice(ctx, reqBillID);
			updateMakeInvoieInMapping(ctx, reqBillID, invoiceBillId);
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void newUpdateMakeInvoice(Context ctx, String sourceBillId)
			throws BOSException, EASBizException {
		/*
		 * 查询开票申请单对应的所有开票单
		 */
		// 过滤条件
		EntityViewInfo entityViewInfo = new EntityViewInfo();
		// 过滤器
		FilterInfo filterInfo = new FilterInfo();
		// 源对象ID
		FilterItemInfo srcObjId = new FilterItemInfo("srcObjectID",
				sourceBillId);
		// 对象添加
		filterInfo.getFilterItems().add(srcObjId);
		entityViewInfo.setFilter(filterInfo);
		// 查询到的上下有关系集合
		BOTRelationCollection botpCollection = BOTRelationFactory
				.getLocalInstance(ctx).getCollection(entityViewInfo);
		// 开票申请单信息
		MakeInvoiceReqCollection makeInvoiceReqCollection = MakeInvoiceReqFactory
				.getLocalInstance(ctx).getMakeInvoiceReqCollection(
						"where id = '" + sourceBillId + "'");
		// 合同信息2020-05-29
		String contractNumber = "";
		String bizType = "";
		String costType = "";
		String periodNumber = "";
		// 开票任务ID
		String eleasingInvoiceId = "";
		String eleasingInvoiceType = "";
		String invoiceTypeExt = "";
		// 价税合计金额、本金金额、利息金额、资金计划对应ID
		BigDecimal priceIncludingTax = new BigDecimal("0");
		BigDecimal principal = new BigDecimal("0");
		BigDecimal interest = new BigDecimal("0");
		String planId = "";
		if (makeInvoiceReqCollection.size() > 0) {
			priceIncludingTax = makeInvoiceReqCollection.get(0).getEntries()
					.get(0).getPriceIncludingTax();
			// 分录中的本金和利息（判空处理，兼容线下）
			principal = makeInvoiceReqCollection.get(0).getEntries().get(0)
					.get("principal") == null ? new BigDecimal("0")
					: makeInvoiceReqCollection.get(0).getEntries().get(0)
							.getBigDecimal("principal");
			interest = makeInvoiceReqCollection.get(0).getEntries().get(0).get(
					"interest") == null ? new BigDecimal("0")
					: makeInvoiceReqCollection.get(0).getEntries().get(0)
							.getBigDecimal("interest");
			planId = makeInvoiceReqCollection.get(0).getEntries().get(0).get(
					"planId") == null ? " " : makeInvoiceReqCollection.get(0)
					.getEntries().get(0).getString("planId");
			// 合同信息2020-05-29（判空处理，兼容线下）
			contractNumber = makeInvoiceReqCollection.get(0).getEntries()
					.get(0).get("contractNumber") == null ? ""
					: makeInvoiceReqCollection.get(0).getEntries().get(0)
							.getString("contractNumber");
			bizType = makeInvoiceReqCollection.get(0).getEntries().get(0).get(
					"bizType") == null ? "" : makeInvoiceReqCollection.get(0)
					.getEntries().get(0).getString("bizType");
			costType = makeInvoiceReqCollection.get(0).getEntries().get(0).get(
					"costType") == null ? "" : makeInvoiceReqCollection.get(0)
					.getEntries().get(0).getString("costType");
			periodNumber = makeInvoiceReqCollection.get(0).getEntries().get(0)
					.get("periodNumber") == null ? ""
					: makeInvoiceReqCollection.get(0).getEntries().get(0)
							.getString("periodNumber");
			// 开票任务ID（判空处理，兼容线下）
			eleasingInvoiceId = makeInvoiceReqCollection.get(0).get(
					"oldEleasingInvoiceId") == null ? ""
					: makeInvoiceReqCollection.get(0).getString(
							"oldEleasingInvoiceId");
			eleasingInvoiceType = makeInvoiceReqCollection.get(0).get(
					"oldEleasingInvoiceType") == null ? ""
					: makeInvoiceReqCollection.get(0).getString(
							"oldEleasingInvoiceType");
			invoiceTypeExt = makeInvoiceReqCollection.get(0).get(
					"invoiceTypeExt") == null ? "" : makeInvoiceReqCollection
					.get(0).getString("invoiceTypeExt");
		}
		/*
		 * 遍历开票单信息
		 */
		// 已拆分本利的金额
		BigDecimal alreadPrincipal = new BigDecimal("0");
		BigDecimal alreadInterest = new BigDecimal("0");
		for (int j = 0; j < botpCollection.size(); j++) {
			// 开票单
			MakeInvoiceInfo makeInvoiceInfo = MakeInvoiceFactory
					.getLocalInstance(ctx)
					.getMakeInvoiceInfo(
							"where id = '"
									+ botpCollection.get(j).getDestObjectID()
									+ "' and (isDelete <> 1 or isDelete is null)");
			if (makeInvoiceInfo != null) {
				MakeInvoiceEntryInfo miei = makeInvoiceInfo.getEntries().get(0);
				/**
				 * Step 1 ： 更新合同信息
				 */
				// 设置合同新2020-05-29
				miei.setString("planId", planId);
				miei.setString("costType", costType);
				miei.setString("contractNumber", contractNumber);
				// 合同相关的内容：是否出表，是否封包，资产包，项目
				if (contractNumber != null && !"".equals(contractNumber)) {
					/*
					 * 合同
					 */
					TenantContractCollection tcc = TenantContractFactory
							.getLocalInstance(ctx).getTenantContractCollection(
									"where number = '" + contractNumber
											+ "' and islast = 1");
					if (tcc.size() > 0) {
						TenantContractInfo tci = tcc.get(0);
						// 是否封包
						if (tci.getPackageDate() != null) {
							miei.setString("isPackage", "1");
						} else {
							miei.setString("isPackage", "0");
						}
						// 是否出表
						if (tci.getExportDate() != null) {
							if (tci.getImportDate() != null) {
								miei.setString("isOutTable", "0");
							} else {
								miei.setString("isOutTable", "1");
							}
						} else {
							miei.setString("isOutTable", "0");
						}
						// 资产包
						if (tci.getPackageName() != null
								&& !"".equals(tci.getPackageName())) {
							/*
							 * 资产包
							 */
							GeneralAsstActTypeCollection gaatc = GeneralAsstActTypeFactory
									.getLocalInstance(ctx)
									.getGeneralAsstActTypeCollection(
											"where number = '"
													+ tci.getPackageName()
													+ "' and group.id = 'IBUAAAAAE5YF0s0M'");
							if (gaatc.size() > 0) {
								miei.put("packageName", gaatc.get(0));
							}
						}
					} else {
						// 合同未找到，则默认是否出表、是否封包均为“否”
						miei.setString("isPackage", "0");
						miei.setString("isOutTable", "0");
					}
					/*
					 * 项目
					 */
					GeneralAsstActTypeCollection gaatc = GeneralAsstActTypeFactory
							.getLocalInstance(ctx)
							.getGeneralAsstActTypeCollection(
									"where number = '"
											+ contractNumber
											+ "' and group.id = 'IBUAAAAAE5AF0s0M'");
					if (gaatc.size() > 0) {
						miei.put("projectName", gaatc.get(0));
					}
				} else {
					// 无合同号，则默认是否出表、是否封包均为“否”
					miei.setString("isPackage", "0");
					miei.setString("isOutTable", "0");
				}
				miei.setString("periodNumber", periodNumber);
				miei.setString("bizType", bizType);
				// 更新合同新2020-05-29
				SelectorItemCollection scContract = new
				SelectorItemCollection(); scContract.add(new
				 SelectorItemInfo("costType")); scContract.add(new
				 SelectorItemInfo("contractNumber"));
				  scContract.add(new SelectorItemInfo("periodNumber"));
				  scContract.add(new SelectorItemInfo("bizType"));
				  scContract.add(new SelectorItemInfo("isPackage"));
				  scContract.add(new SelectorItemInfo("isOutTable"));
				  scContract.add(new SelectorItemInfo("projectName"));
				  scContract.add(new SelectorItemInfo("packageName"));
				  MakeInvoiceEntryFactory.getLocalInstance(ctx).updatePartial(miei, scContract);
				/**
				 * Step 2 ：更新本利信息
				 */
				// 判断是否为最后一条，用来调整差异
				if (j == botpCollection.size() - 1) {// 最后一条的时候， 					// 本金和利息金额由总本利减去已拆分的金额
					// 计算拆分后的本金和利息（开票单分录）
					miei.setBigDecimal("principal",
							(principal == null ? new BigDecimal("0")
									: principal).subtract(alreadPrincipal));
					miei.setBigDecimal("interest",
							(interest == null ? new BigDecimal("0") : interest)
									.subtract(alreadInterest));
					miei.setString("planId", planId);
					// 直接更新分录
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("principal"));
					sc.add(new SelectorItemInfo("interest"));
					sc.add(new SelectorItemInfo("planId"));
					MakeInvoiceEntryFactory.getLocalInstance(ctx)
							.updatePartial(miei, sc);
				} else {// 不是最后一条，则按照比例进行拆分
					// 价税合计
					BigDecimal priceTaxTotal = makeInvoiceInfo
							.getPriceTaxTotal();
					// 判断价税合计与开票申请单之间的比例（保留两位，四舍五入）
					BigDecimal proportion = new BigDecimal("1");
					if (priceIncludingTax != null) {
						proportion = priceTaxTotal.divide(priceIncludingTax,
								16, RoundingMode.HALF_UP);
					}
					// 计算拆分后的本金和利息（开票单分录）
					miei.setBigDecimal("principal",
							(principal == null ? new BigDecimal("0")
									: principal).multiply(proportion));
					miei.setBigDecimal("interest",
							(interest == null ? new BigDecimal("0") : interest)
									.multiply(proportion));
					miei.setString("planId", planId);
					// 设置更新分录
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("principal"));
					sc.add(new SelectorItemInfo("interest"));
					sc.add(new SelectorItemInfo("planId"));
					MakeInvoiceEntryFactory.getLocalInstance(ctx)
							.updatePartial(miei, sc);
					// 已拆分金额相加
					alreadPrincipal = alreadPrincipal.add(principal
							.multiply(proportion));
					alreadInterest = alreadInterest.add(interest
							.multiply(proportion));
				}
				/**
				 * Step 3 ： 更新开票单表头：开票任务ID，开票种类
				 */
				/*
				 * //设置开票任务 makeInvoiceInfo.setString("oldEleasingInvoiceId",
				 * eleasingInvoiceId);
				 * makeInvoiceInfo.setString("oldEleasingInvoiceType",
				 * eleasingInvoiceType); SelectorItemCollection scHead = new
				 * SelectorItemCollection(); //更新开票任务 scHead.add(new
				 * SelectorItemInfo("oldEleasingInvoiceId")); scHead.add(new
				 * SelectorItemInfo("oldEleasingInvoiceType"));
				 * MakeInvoiceFactory
				 * .getRemoteInstance().updatePartial(makeInvoiceInfo, scHead);
				 */
				SelectorItemCollection scHead = new SelectorItemCollection();
				scHead.add(new SelectorItemInfo("invoiceTypeExt"));
				makeInvoiceInfo.setString("invoiceTypeExt", invoiceTypeExt);
				MakeInvoiceFactory.getLocalInstance(ctx).updatePartial(
						makeInvoiceInfo, scHead);
			}
		}

	}

	private void updateMakeInvoieInMapping(Context ctx, String sourceBillId,
			String invoiceBillId) throws BOSException, EASBizException {
		IInvoiceMappingMoreInvoiceEntry localInstance = InvoiceMappingMoreInvoiceEntryFactory
		.getLocalInstance(ctx);
		// 中间映射数据（分录）
		InvoiceMappingMoreInvoiceEntryCollection invoiceMappingCollection = localInstance
			.getInvoiceMappingMoreInvoiceEntryCollection(
						"select *,parent.* where InvoiceReqID = '"
								+ sourceBillId + "'");
		MakeInvoiceInfo invoiceInfo = MakeInvoiceFactory.getLocalInstance(ctx)
				.getMakeInvoiceCollection(
						"select id, invoiceDate, invoiceNumber, invoiceNo, createTime, invoiceUrl where id = '" + invoiceBillId
								+ "'").get(0);
		if (invoiceInfo == null) {
			logger.error("updateMakeInvoieInMapping异常，未查询到对应的发票信息("
					+ invoiceBillId + ")");
			return;
		}
		
		Date invocieReqCreateDate = null;
		String billId = null;
		for (int i = 0; i < invoiceMappingCollection.size(); i++) {
			InvoiceMappingMoreInvoiceEntryInfo entryInfo = invoiceMappingCollection
					.get(i);
			String invoiceTempID = entryInfo.getInvoiceID();
			
			if (StringUtils.isEmpty(invoiceTempID) || (invoiceBillId.equals(invoiceTempID))) {
				billId = entryInfo.getParent().getId().toString();
				invocieReqCreateDate = entryInfo.getInvoiceReqCreatTime();
				// 更新发票信息
				entryInfo.setInvoiceID(invoiceBillId);
				entryInfo.setInvoiceDoneCreatTime(invoiceInfo.getInvoiceDate());
				entryInfo.setInvoiceDone_Code(invoiceInfo.getInvoiceNumber());
				entryInfo.setInvoiceDone_Number(invoiceInfo.getInvoiceNo());
				entryInfo.setInvoiceCreatTime(invoiceInfo.getCreateTime());
				entryInfo.setInvoiceDownloadURL(invoiceInfo.getInvoiceUrl());
				SelectorItemCollection sic = new SelectorItemCollection();
				sic.add(new SelectorItemInfo("invoiceID"));
				sic.add(new SelectorItemInfo("invoiceDoneCreatTime"));
				sic.add(new SelectorItemInfo("invoiceDone_Code"));
				sic.add(new SelectorItemInfo("invoiceDone_Number"));
				sic.add(new SelectorItemInfo("invoiceCreatTime"));
				sic.add(new SelectorItemInfo("invoiceDownloadURL"));
				localInstance.updatePartial(entryInfo, sic);
				break;
			}
		}
		if (StringUtils.isEmpty(billId)) {
			//这种场景可能是前台手工导入的
			return;
		}
		IInvoiceMapping localInstance2 = InvoiceMappingFactory.getLocalInstance(ctx);
		InvoiceMappingInfo info = localInstance2.getInvoiceMappingCollection("where id = '" + billId + "'").get(0);
		info.setCurrentStatus(InvoiceTypeEnum.CREAT_INVOICE);
		
		InvoiceMappingMoreInvoiceEntryInfo entryInfoNew = new InvoiceMappingMoreInvoiceEntryInfo();
		entryInfoNew.setInvoiceReqCreatTime(invocieReqCreateDate);
		entryInfoNew.setInvoiceReqID(sourceBillId);
		info.getMoreInvoiceEntry().add(entryInfoNew);
		
//		localInstance.addnew(entryInfoNew);
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("currentStatus"));
		localInstance2.update(new ObjectStringPK(billId), info);
		
//		// 设置当前状态
//		parent.setCurrentStatus(InvoiceTypeEnum.CREAT_INVOICE);// 当前状态·
//		// 已生成开票单
//		InvoiceMappingFactory.getLocalInstance(ctx).update(
//				new ObjectStringPK(parent.getId().toString()), parent);
//		
//		// 过滤条件
//		EntityViewInfo entityViewInfo = new EntityViewInfo();
//		// 过滤器
//		FilterInfo filterInfo = new FilterInfo();
//		// 源对象ID
//		FilterItemInfo srcObjId = new FilterItemInfo("srcObjectID",
//				sourceBillId);
//		// 对象添加
//		filterInfo.getFilterItems().add(srcObjId);
//		entityViewInfo.setFilter(filterInfo);
//		// 查询到的上下有关系集合
//		BOTRelationCollection botpCollection = BOTRelationFactory
//				.getLocalInstance(ctx).getCollection(entityViewInfo);
//		if (botpCollection.size() > 0 && invoiceMappingCollection.size() > 0) {
//			// 属性对照：基本映射&父对象
//			InvoiceMappingMoreInvoiceEntryInfo tempInfo = invoiceMappingCollection
//					.get(0);
//			InvoiceMappingInfo parent = tempInfo.getParent();
//			// 清空分录
//			InvoiceMappingMoreInvoiceEntryCollection immiec = new InvoiceMappingMoreInvoiceEntryCollection();
//			// 创建分录
//			for (int j = 0; j < botpCollection.size(); j++) {
//				InvoiceMappingMoreInvoiceEntryInfo tempEntryInfo = new InvoiceMappingMoreInvoiceEntryInfo();
//				// 开票申请单ID
//				tempEntryInfo.setInvoiceReqID(tempInfo.getInvoiceReqID());
//				// 开票申请单创建时间
//				tempEntryInfo.setInvoiceReqCreatTime(tempInfo
//						.getInvoiceReqCreatTime());
//				// 开票单ID
//				tempEntryInfo.setInvoiceID(botpCollection.get(j)
//						.getDestObjectID());
//				// 开票单创建时间
//				tempEntryInfo.setInvoiceCreatTime(new Date());
//				// 添加到分录
//				immiec.add(tempEntryInfo);
//			}
//			parent.getMoreInvoiceEntry().addCollection(immiec);
//			// 设置当前状态
//			parent.setCurrentStatus(InvoiceTypeEnum.CREAT_INVOICE);// 当前状态·
//			// 已生成开票单
//			InvoiceMappingFactory.getLocalInstance(ctx).update(
//					new ObjectStringPK(parent.getId().toString()), parent);
//		}
	}
	private void checkInvoice(Context ctx, Set billIdSet){
		
		
	}
//	@Override
//	protected JSONObject _selectInvoice2XHFront(Context ctx, Set bilIdSet)
//			throws BOSException {
//		JSONObject jsonObj = new JSONObject();
//		Map<String, Object> resultMap = new HashMap<String, Object>();
//		if (bilIdSet == null) {
//			jsonObj.put("title", "请求数据集合为空");
//			return jsonObj;
//		}
//		int size = bilIdSet.size();
//		if (size == 0) {
//			jsonObj.put("title", "请求数据集合没有元素");
//			return jsonObj;
//		}
//		
//		checkInvoice(ctx, bilIdSet);
//		
//		int errorTotal = 0;
//		int successTotal = 0;
//		StringBuffer sbDetails = new StringBuffer();
//		for (Object billId : bilIdSet) {
//			String billIdStr = billId.toString();
//			JSONObject jsonParam = jsonObj = DeiUtil.parseJsonOfSelectInvice(ctx, billIdStr);
//			JSONObject jsonTemp = _selectInvoice2XH(ctx, "MANUAL-" + System.currentTimeMillis(), JSONObject.toJSONString(jsonParam));
//			Boolean isSuccess = jsonTemp.getBoolean("isSuccess");
//			if (isSuccess) {
//				successTotal++;
//			} else {
//				errorTotal++;
//			}
//			formatDetailsMsg(sbDetails, jsonParam.getString("serialNos"), isSuccess, jsonTemp.getString("msg"));
//		}
//		StringBuffer sbTitle = new StringBuffer();
//		sbTitle .append("推送结束，成功").append(successTotal).append("条，失败").append(errorTotal).append("条，请查看详情");
//		
//		jsonObj.put("title", sbTitle.toString());
//		jsonObj.put("detail", sbDetails.toString());
//		return jsonObj;
//	}
	
//	@Override
//	protected JSONObject _selectInvoice2XH(Context ctx, String bizID,
//			String json) throws BOSException {
//		// TODO Auto-generated method stub
//		JSONObject templateJson = CommonUtilFacadeFactory.getLocalInstance(ctx)
//		.getTemplateJson("INVOICE_SELECT001");
//		String url = templateJson.getString("url");
//		JSONObject result = parseResponse(ctx, "invoiceSelect", json);
//		JSONObject objectTemp = JSONObject.parseObject(json);
//		resultMsg(ctx, "报销单预勾选", "selectInvoice2XH", bizID, json, result);
//		if (result.getBoolean("success")) {
//			signBizExpenseAccountBill(ctx, objectTemp.getString("serialNos"), "否");
//		}
//		return result;
//	}

	private void signBizExpenseAccountBill(Context ctx, String string,
			String string2) {
		// TODO Auto-generated method stub
		
	}
}