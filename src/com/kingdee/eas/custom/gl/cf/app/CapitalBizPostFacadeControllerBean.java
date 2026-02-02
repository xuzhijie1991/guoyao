package com.kingdee.eas.custom.gl.cf.app;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.Map;

import org.apache.commons.lang.math.RandomUtils;
import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogInfo;
import com.kingdee.eas.custom.commonutil.basedata.ICommonLog;
import com.kingdee.eas.custom.commonutil.basedata.StatusEnum;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.cf.AccruedInterestFactory;
import com.kingdee.eas.custom.gl.cf.AccruedInterestInfo;
import com.kingdee.eas.custom.gl.cf.ArcVoucherCFFacadeFactory;
import com.kingdee.eas.custom.gl.cf.IAccruedInterest;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4AccruedInterest;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4AccruedInterestBatch;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4CostShare;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4PaymentCAP;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4PaymentFIN;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4PaymentRF;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4QuotaLimit;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4QuotaLimitBatch;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4RepayCapitalAndInterest;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4RepayCapitalAndInterestBatch;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4SingleBankApply;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4SingleBankChange;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4SysBank;
import com.kingdee.eas.custom.gl.cf.impl.InterfaceHelper4TeamBankApply;
import com.kingdee.eas.custom.gl.cf.utils.GenerateVoucherTempHBUtil;
import com.kingdee.eas.fi.gl.IVoucher;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.fi.gl.VoucherInfo;
import com.kingdee.eas.fi.gl.VoucherUtilImpl;
import com.kingdee.eas.fi.gl.app.VoucherUtil;
import com.kingdee.util.StringUtils;

public class CapitalBizPostFacadeControllerBean extends
		AbstractCapitalBizPostFacadeControllerBean {
	private final String INTERFACE_TYPE = "资财一体化接口";
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.cf.app.CapitalBizPostFacadeControllerBean");

	protected String _test(Context ctx, String jsonStr) throws BOSException {
//		long timeStart = System.currentTimeMillis();
//		jsonStr = "{'startDate':'2023-09-01','capitalAdjust':'0','sourceBillID':'ff8080818a45b642018a4a81c36a0290-2023-09-01','contractNum':'DTDKHT-2023CMHF00042365000622','sectionCapital':'4.87','endDate':'2023-09-28','RN':'1','currency':'人民币','isPledge':'false','rate':'6.88','sectionRate':'5.16','isAccrue':'true','lendingRate':'6.88','loanType':'短期借款','DRAFTID':'ff8080818a45b642018a49443e0a0045','bank':'平安银行上海分行营业部','lendingLimit':'11.2','isBail':'false','sectionTax':'0.29','isSameIndustry':'false','leftCapital':'1000','period':'2023-09-30','taxAdjust':'0','days':'27','company':'国药控股（中国）融资租赁有限公司','month':'2023-09','rateAdjust':'0'}";
//		int count = 100;
//		JSONArray arr = new JSONArray();
//		for (int i = 0; i < count; i++) {
//			arr.add(JSONObject.parseObject(jsonStr));
//		}
//		long timeGen = System.currentTimeMillis();
//		_accruedInterestBatch(ctx, "TEST-2023-0901-0007", JSONObject.toJSONString(arr));
//		long timeEnd = System.currentTimeMillis();
//		return "总耗时"
//		+ (int) ((timeEnd - timeStart)) + "毫秒，构造报文耗时" + (int) ((timeGen - timeStart)) + "毫秒";
//		String billNum = "YJKJ-20230816-000005";
//		int copyCount = 10;
//		IAccruedInterest instance = AccruedInterestFactory.getLocalInstance(ctx);
//		try {
//			AccruedInterestInfo info = instance.getAccruedInterestInfo("where number = '" + billNum +"'");
//			for (int i = 0; i < copyCount; i++) {
//				System.out.println("正在处理" + (i + 1) + "条数据");
//				AccruedInterestInfo clone = (AccruedInterestInfo) info.clone();
//				clone.setSectionCapital(BigDecimal.valueOf(RandomUtils.nextDouble()));
//				clone.setId(BOSUuid.create(info.getBOSType()));
//				clone.setCreateTime(new Timestamp(System.currentTimeMillis()));
//				instance.addnew(clone);
//			}
//		} catch (EASBizException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		try {
//			ArcVoucherCFFacadeFactory.getLocalInstance(ctx).genSingleBankApplyVoucher();
//		} catch (EASBizException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
		
		return "";
	}

	protected String _sysBank(Context ctx, String eleasingCode, String jsonStr)
			throws BOSException {
		String responseStr = new InterfaceHelper4SysBank().sysBank(ctx,
				eleasingCode, jsonStr);
		return resultMsg(ctx, "资金合作方", "sysBank", eleasingCode, jsonStr, responseStr);
	}

	protected String _singleBankApply(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		String responseStr = new InterfaceHelper4SingleBankApply()
				.singleBankApply(ctx, eleasingCode, jsonStr);
		return resultMsg(ctx, "单体银行提款申请", "singleBankApply", eleasingCode, jsonStr, responseStr);
	}

	@Override
	protected String _singleBankChange(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		// TODO Auto-generated method stub
//		String responseStr = new InterfaceHelper4SingleBankChange()
//				.singleBankChange(ctx, eleasingCode, jsonStr);
//		return resultMsg(ctx, "单体银行提款变更", "singleBankChange", eleasingCode, jsonStr, responseStr);
		return "该接口已被禁用";
	}

	protected String _teamBankApply(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		String responseStr = new InterfaceHelper4TeamBankApply().teamBankApply(
				ctx, eleasingCode, jsonStr);
		return resultMsg(ctx, "银团提款申请", "teamBankApply", eleasingCode, jsonStr, responseStr);
	}

	protected String _repayCapitalAndInterest(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		String responseStr = new InterfaceHelper4RepayCapitalAndInterest()
				.repayCapitalAndInterest(ctx, eleasingCode, jsonStr);
		return resultMsg(ctx, "还本付息", "repayCapitalAndInterest", eleasingCode, jsonStr, responseStr);
	}

	protected String _repayCapitalAndInterestBatch(Context ctx,
			String eleasingCode, String jsonStr) throws BOSException {
		String responseStr = new InterfaceHelper4RepayCapitalAndInterestBatch()
				.repayCapitalAndInterestBatch(ctx, eleasingCode, jsonStr);
		return resultMsgFake(ctx, "还本付息批量", "repayCapitalAndInterestBatch", eleasingCode, jsonStr, responseStr);
	}

	protected String _quotaLimit(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		String responseStr = new InterfaceHelper4QuotaLimit().quotaLimit(ctx,
				eleasingCode, jsonStr);
		return resultMsg(ctx, "扣额表", "quotaLimit", eleasingCode, jsonStr, responseStr);
	}

	@Override
	protected String _quotaLimitBatch(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		String responseStr = new InterfaceHelper4QuotaLimitBatch()
				.quotaLimitBatch(ctx, eleasingCode, jsonStr);
		return resultMsg(ctx, "扣额表批量", "quotaLimitBatch", eleasingCode, jsonStr, responseStr);
	}

	protected String _paymentCAP(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		String responseStr = new InterfaceHelper4PaymentCAP().paymentCAP(ctx,
				eleasingCode, jsonStr);
		return resultMsg(ctx, "费用付款_资金", "paymentCAP", eleasingCode, jsonStr, responseStr);
	}

	protected String _paymentFIN(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		String responseStr = new InterfaceHelper4PaymentFIN().paymentFIN(ctx,
				eleasingCode, jsonStr);
		return resultMsg(ctx, "费用付款_财务", "paymentFIN", eleasingCode, jsonStr, responseStr);
	}

	protected String _paymentRF(Context ctx, String eleasingCode, String jsonStr)
			throws BOSException {
		String responseStr = new InterfaceHelper4PaymentRF().paymentRF(ctx,
				eleasingCode, jsonStr);
		return resultMsg(ctx, "费用红冲", "paymentRF", eleasingCode, jsonStr, responseStr);
	}

	protected String _accruedInterest(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		String responseStr = new InterfaceHelper4AccruedInterest()
				.accruedInterest(ctx, eleasingCode, jsonStr);
		return resultMsg(ctx, "应计会计利息", "accruedInterest", eleasingCode, jsonStr, responseStr);
	}

	@Override
	protected String _accruedInterestBatch(Context ctx, String eleasingCode,
			String jsonStr) throws BOSException {
		// TODO Auto-generated method stub
		String responseStr = new InterfaceHelper4AccruedInterestBatch()
				.accruedInterestBatch(ctx, eleasingCode, jsonStr);
		return resultMsgFake(ctx, "应计会计利息批量", "accruedInterestBatch", eleasingCode, jsonStr, responseStr);
	}

	protected String _costShare(Context ctx, String eleasingCode, String jsonStr)
			throws BOSException {
		String responseStr = new InterfaceHelper4CostShare().costShare(ctx,
				eleasingCode, jsonStr);
		return resultMsg(ctx, "费用分摊", "costShare", eleasingCode, jsonStr, responseStr);
	}

	private String resultMsg(Context ctx, String interfaceTypeSub, String methodName, 
			String eleasingCode, String jsonStr, String responseStr) {
		String result = "";
		boolean isSuccess = true;
		if (StringUtils.isEmpty(responseStr)) {
			result = "{\"result\":\"1\",\"msg\":\"推送成功\"}";
		} else {
			isSuccess = false;
			result = "{\"result\":\"-1\",\"msg\":\"" + responseStr + "\"}";
		}
		try {
			updateLog(ctx, interfaceTypeSub, methodName, eleasingCode, jsonStr, result, isSuccess);
		} catch (BOSException e) {
			logger.error("updateLog_____BOSException:" + e.getMessage());
			e.printStackTrace();
		} catch (EASBizException e) {
			logger.error("updateLog_____EASBizException:" + e.getMessage());
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}
	
	private String resultMsgFake(Context ctx, String interfaceTypeSub, String methodName, 
			String eleasingCode, String jsonStr, String responseStr) throws BOSException {
		String result = "";
		if (StringUtils.isEmpty(responseStr)) {
			result = "{\"result\":\"1\",\"msg\":\"推送成功\"}";
			//先记录日志
			CommonUtilFacadeFactory.getLocalInstance(ctx).addLog(
					this.INTERFACE_TYPE + "_" + interfaceTypeSub, eleasingCode,
					jsonStr, result, true, methodName);
			
		} else {
			result = "{\"result\":\"-1\",\"msg\":\"" + responseStr + "\"}";
		}
		return result;
	}
	
	private void updateLog(Context ctx, String interfaceTypeSub, String methodName, String eleasingCode, String jsonStr, String result, boolean isSuccess) throws BOSException, EASBizException{
		ICommonLog commonLog = CommonLogFactory.getLocalInstance(ctx);
		String oql = "where eleasingCode = '" + eleasingCode + "'";
		CommonLogInfo logInfo = commonLog.getCommonLogCollection(oql).get(0);
		if (logInfo == null) {
//			StackTraceElement[] stackTrace = Thread.currentThread()
//			.getStackTrace();
//			String methodName = null;
//			if (stackTrace != null && stackTrace.length > 3) {
//				methodName = stackTrace[3].getMethodName().replaceAll("_", "");
//			}
			CommonUtilFacadeFactory.getLocalInstance(ctx).addLog(
					this.INTERFACE_TYPE + "_" + interfaceTypeSub, eleasingCode,
					jsonStr, result, isSuccess, methodName);
		} else {
			logInfo.setStatus(isSuccess ? StatusEnum.SUCCESS : StatusEnum.FAIL);
			logInfo.setResponseMsg(result);
			SelectorItemCollection sic = new SelectorItemCollection();
			sic.add(new SelectorItemInfo("status"));
			sic.add(new SelectorItemInfo("responseMsg"));
			commonLog.updatePartial(logInfo, sic);
		}
		
	}

}