package com.kingdee.eas.custom.gl.cf.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import shaded.org.apache.parquet.it.unimi.dsi.fastutil.Hash;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.bot.BOTRelationInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.base.multiapprove.SqlFacadeFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.cf.ArcVoucherCFFacadeFactory;
import com.kingdee.eas.custom.gl.cf.CFModuleFacadeFactory;
import com.kingdee.eas.custom.gl.cf.CapitalBizPostFacadeFactory;
import com.kingdee.util.StringUtils;

public abstract class FacadeBaseHelper {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper");

	private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	
	private final String INTERFACE_TYPE = "资财一体化后台事务";

	/**
	 * 默认一次性处理20条单据
	 * 
	 * @return
	 */
	public int getBatchCount() {
		return 200;
	}

	public void generateVoucherTemp(Context ctx, String filter) throws BOSException,
	EASBizException {
		String suffix = getSuffix();
		BOSObjectType bosType = getBosType();
		String table = getTableName();
		Map<String, String> idAndNumMap = new HashMap<String, String>();
		// TODO Auto-generated method stub
		String specialFlag = String.valueOf(System.currentTimeMillis()) + "_"
				+ suffix;
		String oql = "select * where id not in (" 
				+ "select FSRCOBJECTID  from T_BOT_Relation where FDESTENTITYID = 'E9E7296C' and FSRCENTITYID = '" 
				+ bosType.toString()
				+ "'" 
				+ ") and "
				+ " createTime >= '"
				+ initDateByMonth() + "'\n"
				+ (StringUtils.isEmpty(filter) ? "" : " and " + filter + "\n")
				+ "order by lastUpdateTime asc";
		//按照最新修改时间排序，避免重复读取生成凭证失败的数据
		IObjectCollection col = DynamicObjectFactory.getLocalInstance(ctx)
				.getCollection(bosType, oql);
		// 更新特殊标记
//		int collectionSize = getBatchCount();// 长度控制
//		if (col.size() <= collectionSize) {
//			collectionSize = col.size();
//		}
		// 遍历更新
		int successNumber = 0;
		int collectionSize = col.size();
		Set<String> billSet = new HashSet<String>();
		String billNum = null, billId = null;
		IObjectValue objectValue = null;
//		int executeSql = 0;
		for (int i = 0; i < collectionSize ; i++) {
			objectValue = col.getObject(i);
			billId = objectValue.getString("id");
			billNum = objectValue.getString("number");
//			String updateSql = "update " + table + " set FDescription = '"
//					+ specialFlag + "' where FID = '"
//					+ billId + "'";
//			executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(
//					updateSql);
//			successNumber += executeSql;
			billSet.add(billId);
			idAndNumMap.put(billId, billNum);
		}
		String resultMsg = CFModuleFacadeFactory.getLocalInstance(ctx).genProVoucherPackage(billSet);;
		Map<String, Map<String, String>> rsMap = (Map<String, Map<String, String>>)JSONObject.parse(resultMsg);
		Map<String, String> map = null;
		int successTotal = 0, errorTotal = 0;
		StringBuffer msgSB = new StringBuffer();
		boolean isSuccess = true;
		for (String billIdTemp : rsMap.keySet()) {
			map = rsMap.get(billIdTemp);
			billNum = idAndNumMap.get(billIdTemp);
			if (map != null) {
				if (Boolean.valueOf(map.get("result").toString())) {
					successTotal++;
					// 2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
					String updateSql = "update " + table
						+ " set FErrorMsg4Voucher = null where FID = '" + billIdTemp
						+ "'";
					SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
					msgSB.append(billNum).append("单据推送成功").append("\n");
				} else {
					// 如果出现错误，释放特殊标记，避免后续不再执行
					String updateSql = "update " + table
							+ " set FDescription = null, FErrorMsg4Voucher = '" 
							+ formatErrorMsg(map.get("msg")) 
							+ "' where FID = '" + billIdTemp
							+ "'";
					SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
					msgSB.append(billNum).append("单据推送失败，原因：").append(map.get("msg")).append("\n");
					continue;
				}
			}
		}
		StringBuffer reSB = new StringBuffer();
		if (successTotal == collectionSize) {
			reSB.append("全部成功，总执行条数：").append(collectionSize).append("条");
		} else if (errorTotal == collectionSize) {
			reSB.append("全部失败，总执行条数：").append(collectionSize).append("条");
		} else {
			reSB.append("部分成功，总执行条数：").append(collectionSize).append("条，成功：").append(successTotal).append("条，失败：").append(errorTotal).append("条");
		}
		if (!isSuccess) {
			String body = msgSB.toString();
			String title = this.INTERFACE_TYPE + "_" + suffix + reSB.toString();
			String sender = "FundUser";
			String receiveID = new CFBillCommonUtil().getMsgRecviverID(ctx);
			//发送邮件
			CommonUtilFacadeFactory.getLocalInstance(ctx).sendMsg(title, body, sender, receiveID);
		}
		//添加日志
		CommonUtilFacadeFactory.getLocalInstance(ctx).addLog(this.INTERFACE_TYPE + "_" + suffix, null, filter, msgSB.toString(), isSuccess, reSB.toString());
	}
	public void generateVoucherTemp(Context ctx) throws BOSException,
			EASBizException {
		generateVoucherTemp(ctx, null);
	}

	private String formatErrorMsg(String errorMsg) {
		String resErrorMsg = "";
		if (errorMsg.contains("借贷方金额不平") || errorMsg.contains("映射模板")) {
			resErrorMsg = "借贷方金额不平或者映射模板出错，请检查预制证模板的配置;";
		} else if (errorMsg.contains("取值中对应银行账户ID不存在")) {
			resErrorMsg = "未维护银行科目对照;";
		} else {
			resErrorMsg = "其他;";
		}
		return resErrorMsg;
	}
	
	

	/**
	 * 获得上月月1号零时零分零秒
	 * 
	 * @return
	 */
	public String initDateByMonth() {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.add(Calendar.MONTH, -1);
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		return sdf.format(calendar.getTime());
	}

	public abstract String getSuffix();

	public abstract BOSObjectType getBosType();

	public abstract String getTableName();
}
