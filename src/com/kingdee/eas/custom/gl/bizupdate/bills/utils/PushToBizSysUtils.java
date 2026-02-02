package com.kingdee.eas.custom.gl.bizupdate.bills.utils;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.httpclient.HttpException;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.IntefaceStatusEnum;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.app.StateEnum;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.tm.im.util.EleasingInvoiceHandlerUtilPackage;
import com.kingdee.eas.util.ExceptionUtil;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class PushToBizSysUtils extends BizUpdateUtilsBase{

	public void callbackBiz(Context ctx, String bizSysNo, String bizMethodNo,
			String tranNo, String data, boolean manual) throws BOSException, EASBizException {
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("state"));
		sic.add(new SelectorItemInfo("bizSys.callbackURL"));
		sic.add(new SelectorItemInfo("bizSys.name"));
		// TODO Auto-generated method stub
		SourceSysInfo billInfo = BizUpdateUtils.getSourceSysByNum(ctx, bizSysNo);
		try {
			BizUpdateUtils.isUserLeggel(ctx, bizSysNo);
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("", e.getMessage()));
		}
		if (billInfo == null) {
			throw new EASBizException(new NumericExceptionSubItem("", bizSysNo + "来源系统未维护，请手动维护或核查是否禁用"));
		}
		String responseStr = "";
		StateEnum status = null;
		String url = billInfo.getCallbackURL();
		if (StringUtils.isEmpty(url)) {
			responseStr = bizSysNo + "来源系统基础数据未维护业务系统回调地址";
			status = StateEnum.FAIL;
		} else {
			Map result = callback(url, bizSysNo, data, billInfo.isTransfer());
			responseStr = (String) result.get("msg");
			status = (Boolean) result.get("result") ? StateEnum.SUCCESS : StateEnum.FAIL;
		}
//		checkBizLog(billInfo);
//		String url = billInfo.getBizSys().getCallbackURL();
//		if (StringUtils.isEmpty(data)) {
//			data = BizUpdateUtils.getBizInterBW(ctx, bizSysNo, bizMethodNo, tranNo);
//		}
//		callBackToBizSys(ctx, bizSysNo, bizMethodNo, tranNo, url, data );
		BizUpdateUtils.logBizCallBack(ctx, bizSysNo, bizMethodNo, tranNo, data, responseStr, status, manual);
		
	}
	
	/**
	 * 发票/收据回传
	 * @param ctx
	 * @param bizSysNo
	 * @param bizMethodNo
	 * @param data
	 * @throws EASBizException
	 * @throws BOSException 
	 */
	public void callbackInvoiceOrPrint(Context ctx, String bizSysNo, String data) throws EASBizException, BOSException{
		if (StringUtils.isEmpty(data)) {
			System.out.println("本次推送发票/收据回传数据为空");
			return;
		}
		JSONArray parseArray = JSONObject.parseArray(data);
		String responseStr = null;
		IntefaceStatusEnum status = IntefaceStatusEnum.SUCCEED;
		SourceSysInfo billInfo = BizUpdateUtils.getSourceSysByNum(ctx, bizSysNo);
		if (billInfo == null) {
			responseStr = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), "请维护" + bizSysNo + "来源系统基础数据", null);
			status = IntefaceStatusEnum.FAILD;
		} else {
			String url = billInfo.getInvoiceCallBackUrl();
			if (StringUtils.isEmpty(url)) {
				
				responseStr = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), "请维护" + bizSysNo + "业务系统的发票回调地址", null);
				status = IntefaceStatusEnum.FAILD;
			} else {
				Map result = callback(url, bizSysNo, parseArray, billInfo.isTransfer());
				responseStr = (String) result.get("msg");
				status = (Boolean) result.get("result") ? IntefaceStatusEnum.SUCCEED : IntefaceStatusEnum.FAILD;
			}
		}
		//记录日志
		BizUpdateUtils.logInvoiceOrPrint(ctx, bizSysNo, data, responseStr, status);
	}
	
	private Map callback(String url, String bizSysNo, Object data, boolean transfer){
		Map<String, Object> result = new HashMap<String, Object>();
		boolean status = true;
		String responseStr = null;
		JSONObject params = new JSONObject();;
		if (transfer) {
			params = getParams(bizSysNo, data);
		} else {
			params = getParamsNotTransfer(data);
		}
//		String paramStr = params.toJSONString();
//		JSONObject object = JSONObject.parseObject(paramStr);
		try {
			System.out.println("httpClient url:" + url);
			System.out.println("httpClient request:" + JSONObject.toJSONString(params));
			responseStr = BizUpdateUtils.doPost(url, params);
		} catch (HttpException e) {
			responseStr = BizUpdateUtils.getExMsg4Fail(ExceptionUtil.getExcLinkStackTrace(e));
			status = false;
		} catch (IOException e) {
			responseStr = BizUpdateUtils.getExMsg4Fail(ExceptionUtil.getExcLinkStackTrace(e));;
//			status = IntefaceStatusEnum.FAILD;
			status = false;
		}
		System.out.println("httpClient response:" + responseStr);
		result.put("msg", responseStr);
		result.put("result", status);
		return result;
	}
	
}
