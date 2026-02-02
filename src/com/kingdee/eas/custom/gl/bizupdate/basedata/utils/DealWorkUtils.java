package com.kingdee.eas.custom.gl.bizupdate.basedata.utils;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.json.JSONException;
import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.Invoice4EleasingFacadeFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4FilterCollection;
import com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.businessbills.IInterfaceLog;
import com.kingdee.eas.custom.businessbills.IntefaceStatusEnum;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.util.RedisUtil;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.tm.im.util.EleasingInvoiceHandlerUtil;
import com.kingdee.eas.tm.im.util.EleasingInvoiceHandlerUtilPackage;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class DealWorkUtils {

	private final static String BIZSYSNO_PARAM = "bizSys";
	private final static String GETDATA_FILTER_PARAM = "filter";
	private final static String DEFAULT_COUNT_PARAM = "count";

	public static void dealWork(Context ctx, String bizSysNo)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		System.out.println("处理业务系统" + bizSysNo + "的暂存报文数据");
		
		
		String jobTitle = getJobTitle(ctx, bizSysNo, "执行业务系统报文");
		checkBizSysNo(ctx, bizSysNo);

		String tempNum = "callback_job_config";
//		String filter = (String) getCach4GetData(ctx, tempNum , GETDATA_FILTER_PARAM, "biz_filter", null);
		Integer total = (Integer) getCach4GetData(ctx, tempNum , DEFAULT_COUNT_PARAM, "biz_count", 10);
		EntityViewInfo evi = new EntityViewInfo();
    	FilterInfo filter = new FilterInfo();
    	filter.getFilterItems().add(new FilterItemInfo("bizSys.number", bizSysNo, CompareType.INCLUDE));
    	filter.getFilterItems().add(new FilterItemInfo("isRedo", 0, CompareType.EQUALS));
    	filter.getFilterItems().add(new FilterItemInfo("errorReason", "接收成功，EAS已暂存", CompareType.EQUALS));
//    	 "filter": " and isRedo = 0 and errorReason = '接收成功，EAS已暂存' order by revDate asc",
		evi.setFilter(filter);
		SorterItemCollection sortCol = new SorterItemCollection();
		SorterItemInfo sort1 = new SorterItemInfo("revDate");		
		sort1.setSortType(SortType.ASCEND);
		sortCol.add(sort1);
		evi.setSorter(sortCol);
		evi.setTopCount(total);
		System.out.println("过滤条件：" + evi.toString());
		IInterfaceLog localInstance = InterfaceLogFactory.getLocalInstance(ctx);
		InterfaceLogCollection col = localInstance
				.getInterfaceLogCollection(evi);
		List paramsList = new ArrayList();
		System.out.println("处理业务系统" + bizSysNo + "的暂存报文数据条数：" + total);
		int size = col.size();
//		if (size > 0) {
//			//校验
//			checkInvoiceCol(col);
//		}
		for (int i = 0; i < col.size(); i++) {
			InterfaceLogInfo info = col.get(i);
			if (info != null) {
				Object[] valObj = new Object[5];
				valObj[2] = new Timestamp(new Date().getTime());
				localInstance.redo(info);
				valObj[0] = jobTitle;
				valObj[1] = info.getId().toString();
				valObj[3] = "业财";
				valObj[4] = new Timestamp(new Date().getTime());
				paramsList.add(valObj);
			}
		}
		//
		BizUpdateUtils.insertIntoTable4Job(ctx, paramsList);
	}


	public static void runData(Context ctx, String bizSysNo) throws BOSException, EASBizException {
		System.out.println("处理税务系统" + bizSysNo + "的暂存报文数据");
		String jobTitle = getJobTitle(ctx, bizSysNo, "执行税务系统报文");
		checkBizSysNo(ctx, bizSysNo);
		
		String tempNum = "callback_job_config_invoice";
//		String filter = (String) getCach4GetData(ctx, tempNum, GETDATA_FILTER_PARAM, "invoice_filter", null);
		Integer total = (Integer) getCach4GetData(ctx, tempNum, DEFAULT_COUNT_PARAM, "invoice_count", 10);
		EntityViewInfo evi = new EntityViewInfo();
    	FilterInfo filter = new FilterInfo();
    	filter.getFilterItems().add(new FilterItemInfo("bizSys.number", bizSysNo, CompareType.INCLUDE));
    	filter.getFilterItems().add(new FilterItemInfo("statusInteface", IntefaceStatusEnum.READY, CompareType.EQUALS));
//    	 and statusInteface = 1 order by startDate asc,
		evi.setFilter(filter);
		SorterItemCollection sortCol = new SorterItemCollection();
		SorterItemInfo sort1 = new SorterItemInfo("startDate");		
		sort1.setSortType(SortType.ASCEND);
		sortCol.add(sort1);
		evi.setSorter(sortCol);
		evi.setTopCount(total);
		System.out.println("过滤条件：" + evi.toString());
		IInvoiceIntefaceLog localInstance = InvoiceIntefaceLogFactory.getLocalInstance(ctx);
		InvoiceIntefaceLogCollection col = localInstance
				.getInvoiceIntefaceLogCollection(evi);
		List paramsList = new ArrayList();
		//错误信息提示
		StringBuffer errorMsgTemp;
		IntefaceStatusEnum statusInterface;
		JSONArray errordataArray;
		Object[] valObj;
		//返回结果字符串承载
    	String result = "";
    	String formatJsonStrReturn;
    	SelectorItemCollection sic = new SelectorItemCollection();
    	sic.add(new SelectorItemInfo("statusInteface"));
    	sic.add(new SelectorItemInfo("returnParam"));
    	sic.add(new SelectorItemInfo("endDate"));
    	System.out.println("处理税务系统" + bizSysNo + "的暂存报文数据条数：" + total);
		for (int i = 0; i < total; i++) {
			InvoiceIntefaceLogInfo info = col.get(i);
			if (info != null) {
				valObj = new Object[5];
				valObj[2] = new Timestamp(new Date().getTime());
				errorMsgTemp = new StringBuffer("");
				errordataArray = new JSONArray();
				try {
					EleasingInvoiceHandlerUtil.newInvoiceHandle(ctx, bizSysNo, info.getEleasingCode(), BizUpdateUtils.file2String(info.getDataParam()), new BizInterfaceConfigEntry4FilterCollection(), info, errordataArray, errorMsgTemp);
				} catch (JSONException e) {
					errorMsgTemp.append("服务器异常，请查看日志！");
				}
				if(errorMsgTemp.length() > 0){
					result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), errorMsgTemp.toString(), errordataArray);
					statusInterface = IntefaceStatusEnum.FAILD;
					//控制日志对象中错误信息长度
					if(errorMsgTemp.length() > 20){
						info.setDescription("接口部分调用失败，信息较长，请查看具体响应信息。");
					}else{
						info.setDescription("接口部分调用失败，原因："+errorMsgTemp.toString()+"。");
					}
					System.out.println("[→→→编码为'BIZ_INTER_KP'的接口调用失败！←←←]");
				}else{
					statusInterface = IntefaceStatusEnum.SUCCEED;
					result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(200, true, new Date(), "EAS系统中当前接口调用成功。", null);
					info.setDescription("EAS系统中当前接口调用成功。");
					System.out.println("[→→→编码为'BIZ_INTER_KP'的接口调用失败！←←←]");
				}
				info.setStatusInteface(statusInterface);
				formatJsonStrReturn = JSON.toJSONString(JSONObject.parseObject(result),SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue,SerializerFeature.WriteDateUseDateFormat);
				info.setReturnParam(BizUpdateUtils.String2file(formatJsonStrReturn));
				info.setEndDate(new Date());
				localInstance.updatePartial(info, sic);
				valObj[0] = jobTitle;
				valObj[1] = info.getId().toString();
				valObj[3] = "税务";		
				valObj[4] = new Timestamp(new Date().getTime());
				paramsList.add(valObj);
			}
		}
//		localInstance.updateBatchData(updateCol);
		BizUpdateUtils.insertIntoTable4Job(ctx, paramsList);
		
	}
	
	/**
	 * 从缓存里获取数据
	 * @param ctx
	 * @param tempNum 参数模板
	 * @param param 参数模板的参数名称
	 * @param cacheKey 缓存的值
	 * @param defaultVal 默认值
	 * @return
	 * @throws EASBizException
	 */
	private static Object getCach4GetData(Context ctx, String tempNum, String param, String cacheKey, Object defaultVal) throws EASBizException{
		System.out.println("getCach4GetData:" + tempNum);
		Object val = RedisUtil.getCache(ctx, cacheKey);
		if (val == null) {
			// 如果为空
			try {
				JSONObject templateJson = CommonUtilFacadeFactory
						.getLocalInstance(ctx).getTemplateJson(
								tempNum);
				System.out.println(tempNum + "配置"
						+ templateJson.toJSONString());
				val = templateJson.get(param);
				if (val == null && defaultVal == null) {
					// 如果未配置
					throw new EASBizException(new NumericExceptionSubItem(tempNum + "配置未维护 " + param + "参数", ""));
				} else if (val == null && defaultVal != null) {
					val = defaultVal;
				}
				RedisUtil.cacheValue(ctx, cacheKey, val, 0);
			} catch (Exception e1) {
				throw new EASBizException(new NumericExceptionSubItem(tempNum + "配置查询 " + param + "参数异常", ""));
			}
		}
		return val;
	}
	private static void checkBizSysNo(Context ctx, String bizSysNo) throws EASBizException{
		if (StringUtils.isEmpty(bizSysNo)) {
			throw new EASBizException(new NumericExceptionSubItem("事务未配置来源系统参数", ""));
		}

		SourceSysInfo sourceSysInfo = (SourceSysInfo) RedisUtil.getCache(ctx,
				BIZSYSNO_PARAM);
		if (sourceSysInfo == null) {
			sourceSysInfo = BizUpdateUtils.getSourceSysByNum(ctx, bizSysNo);
		}
		if (sourceSysInfo == null) {
			throw new EASBizException(new NumericExceptionSubItem(bizSysNo + "来源系统未匹配对应对应的基础数据", ""));
		} else {
			RedisUtil.cacheValue(ctx, BIZSYSNO_PARAM, sourceSysInfo, 0);
		}
		boolean isAsyn = sourceSysInfo.isIsAsyn();
		if (!isAsyn) {
			// 如果是同步，则不需要后台启动
			throw new EASBizException(new NumericExceptionSubItem(bizSysNo + "来源系统未配置异步，无需后台处理", ""));
		}
	}
	
	private static String getJobTitle(Context ctx, String bizSysNo, String jobName){
		String jobTitle = jobName + "-未知";
		String sql = "/*dialect*/select fscheduledtime,  fstartedtime, ftitle, fstate  from T_JOB_INST  where ftitle like '" + jobName + "-"
				+ bizSysNo + "%' and fstate <> 'Complete' order by fcreatedtime desc";
		try {
			IRowSet rowSet = DbUtil.executeQuery(ctx, sql);
			if (rowSet.next()) {
				jobTitle = rowSet.getString("ftitle");
			}
		} catch (SQLException e) {
			System.out.println("查询异常：" + e.getMessage());
		} catch (BOSException e1) {
			System.out.println("查询异常：" + e1.getMessage());
		}
		return jobTitle;
	}
}
