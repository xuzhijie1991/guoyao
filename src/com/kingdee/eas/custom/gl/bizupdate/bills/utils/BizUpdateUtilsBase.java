package com.kingdee.eas.custom.gl.bizupdate.bills.utils;

import java.util.Date;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacade;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog;
import com.kingdee.eas.custom.gl.bizupdate.bills.app.BizWFStateEnum;
import com.kingdee.eas.custom.gl.bizupdate.bills.app.StateEnum;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class BizUpdateUtilsBase {
	/**
	 * 业务系统编码
	 */
	private static final String INTERFACE_PARAMS_1 = "bizSysNo";
	/**
	 * 报文数据
	 */
	private static final String INTERFACE_PARAMS_2 = "data";
	
	protected BizInteractLogInfo getBizInteractLogInfo(Context ctx,
			String bizSysNo, String bizMethodNo, String tranNo)
			throws BOSException {
		return getBizInteractLogInfo(ctx, bizSysNo, bizMethodNo, tranNo, null);
	}
	

	protected IBizInteractLog getInstance(Context ctx) throws BOSException {
		IBizInteractLog instance = BizInteractLogFactory.getLocalInstance(ctx);
		return instance;
	}
	/**
	 * 通过来源系统编码+业务方法编码+交易码三码合一去查询对应的日志记录
	 * 
	 * @param ctx
	 * @param bizSysNo
	 * @param bizMethodNo
	 * @param tranNo
	 * @return
	 * @throws BOSException
	 */
	protected BizInteractLogInfo getBizInteractLogInfo(Context ctx,
			String bizSysNo, String bizMethodNo, String tranNo, SelectorItemCollection sic)
			throws BOSException {
		IBizInteractLog instance = getInstance(ctx);
		EntityViewInfo evi = new EntityViewInfo();
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(
				new FilterItemInfo("bizSys.number", bizSysNo));
		filter.getFilterItems().add(
				new FilterItemInfo("bizMethod.number", bizMethodNo));
		filter.getFilterItems().add(new FilterItemInfo("transacteNum", tranNo));
		evi.setFilter(filter);
		if (sic != null) {
			evi.setSelector(sic);
		}
		BizInteractLogInfo billInfo = instance.getBizInteractLogCollection(evi)
				.get(0);

		return billInfo;
	}
	public static JSONObject getParams(String bizSysNo,
			Object data){
		JSONObject params = new JSONObject();
		params.put(INTERFACE_PARAMS_1, bizSysNo);
		params.put(INTERFACE_PARAMS_2, data);
		return params;
	}
	
	public static JSONObject getParamsNotTransfer(Object data){
		JSONObject params = new JSONObject();
		params.put(INTERFACE_PARAMS_2, data);
		return params;
	}
	
	
	/**
	 * 通过字段名称去更新数据，如果是多个，字段名称和值要一一匹配
	 * 
	 * @param ctx
	 * @param bizSysNo
	 * @param bizMethodNo
	 * @param tranNo
	 * @param fields
	 *            字段名称
	 * @param vals
	 *            值
	 * @throws EASBizException
	 * @throws BOSException
	 */
	protected void updateBizLogByField(Context ctx, String bizSysNo,
			String bizMethodNo, String tranNo, String[] fields, Object[] vals)
			throws EASBizException, BOSException {
		BizInteractLogInfo billInfo = getBizInteractLogInfo(ctx, bizSysNo,
				bizMethodNo, tranNo);
		SelectorItemCollection sic = new SelectorItemCollection();
		for (int i = 0; i < fields.length; i++) {
			billInfo.put(fields[i], vals[i]);
			sic.add(fields[i]);
		}
		getInstance(ctx).updatePartial(billInfo, sic);
	}
	
	protected void checkBizLog(BizInteractLogInfo billInfo) throws EASBizException {
		// TODO Auto-generated method stub
		if (billInfo == null) {
			throw new EASBizException(new NumericExceptionSubItem("未找打对应的日志", ""));
		}
		if (StringUtils.isEmpty(billInfo.getBizSys().getCallbackURL())) {
			throw new EASBizException(new NumericExceptionSubItem("请配置" + billInfo.getBizSys().getName() +"业务系统的回调地址", ""));
		}
	}
	
	/**
	 * 解析回调结果
	 * @param respon
	 * @return
	 */
	private int jxResponse(String respon) {
		// TODO Auto-generated method stub
		return 2;
	}

	protected void checkManual(BizInteractLogInfo billInfo) throws EASBizException {
		// TODO Auto-generated method stub
		checkBizLog(billInfo);
		if (billInfo.getState().equals(StateEnum.SUCCESS)) {
			throw new EASBizException(new NumericExceptionSubItem("成功报文不允许手动执行", ""));
		}
	}
	
	
}
