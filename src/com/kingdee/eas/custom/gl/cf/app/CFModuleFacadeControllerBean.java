package com.kingdee.eas.custom.gl.cf.app;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.bos.framework.IDynamicObject;
import com.kingdee.bos.metadata.IMetaDataLoader;
import com.kingdee.bos.metadata.MetaDataLoaderFactory;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.bot.BOTRelationInfo;
import com.kingdee.bos.metadata.bot.IBOTRelation;
import com.kingdee.bos.metadata.entity.EntityObjectInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.multiapprove.ISqlFacade;
import com.kingdee.eas.base.multiapprove.SqlFacadeFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.IPrefabricatedCertMappingRoleDetial;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialCollection;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialFactory;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.IActProVoucher;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.custom.gl.cf.ArcVoucherCFFacadeFactory;
import com.kingdee.eas.custom.gl.cf.IArcVoucherCFFacade;
import com.kingdee.eas.custom.gl.cf.basedata.ILoanKind;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindCollection;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindFactory;
import com.kingdee.eas.custom.gl.cf.utils.GenerateVoucherTempHBUtil;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class CFModuleFacadeControllerBean extends
		AbstractCFModuleFacadeControllerBean {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.cf.app.CFModuleFacadeControllerBean");

	protected String _removeProVoucher(Context ctx, String billID,
			String billNum) throws BOSException {
		// TODO Auto-generated method stub
		try {
			removeProVoucherEAS(ctx, billID);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return e.getMessage();
		}
		return null;
	}

	private void removeProVoucherEAS(Context ctx, String billID)
			throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		if (StringUtils.isEmpty(billID)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"参数单据ID不合法！"));
		}
		EntityViewInfo evi = new EntityViewInfo();
		// 设置过滤
		FilterInfo filter = new FilterInfo();
		filter.getFilterItems().add(
				new FilterItemInfo("srcObjectID", billID, CompareType.EQUALS));
		evi.setFilter(filter);
		BOTRelationInfo relationInfo = BOTRelationFactory.getLocalInstance(ctx)
				.getCollection(evi).get(0);
		if (relationInfo == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "当前单据"
					+ billID + "未查询到对应的BOTP关系"));
		}
		IActProVoucher actProVoucherFactory = ActProVoucherFactory
				.getLocalInstance(ctx);
		String oql = "select * where id = '" + relationInfo.getDestObjectID()
				+ "'";
		ActProVoucherInfo proVoucherInfo = actProVoucherFactory
				.getActProVoucherCollection(oql).get(0);
		if (proVoucherInfo == null) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"未查询到对应的预制证！"));
		}
		checkValiateOfRemove(ctx, proVoucherInfo);
		actProVoucherFactory.delete(new ObjectUuidPK(proVoucherInfo.getId()
				.toString()));
		// 删除原单据的标记
		IDynamicObject dynamicObject = DynamicObjectFactory
				.getLocalInstance(ctx);
		ObjectUuidPK objectUuidPK = new ObjectUuidPK(billID);
		BOSObjectType objectType = objectUuidPK.getObjectType();
		IObjectValue objectValue = dynamicObject.getValue(objectType,
				objectUuidPK);
		objectValue.put("description", null);
		dynamicObject.update(objectType, objectUuidPK, objectValue);
	}

	protected void _checkValiateOfRemove(Context ctx, IObjectValue billInfo)
			throws BOSException, EASBizException {
		ActProVoucherInfo proVoucherInfo = (ActProVoucherInfo) billInfo;
		voucherState state = proVoucherInfo.getVoucherState();
		if (state.equals(voucherState.vouchered)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"查询到的预制证已经制证！"));
		}
	}

	@Override
	protected StringBuffer _checkActPro4LoanKind(Context ctx, String templeteNum)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		StringBuffer sb = new StringBuffer();
		if (StringUtils.isEmpty(templeteNum)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"模板编号解析为空"));
		}
		IPrefabricatedCertMappingRoleDetial mappingRoleDetial = PrefabricatedCertMappingRoleDetialFactory
				.getLocalInstance(ctx);
		ILoanKind loanKind = LoanKindFactory.getLocalInstance(ctx);
		PrefabricatedCertMappingRoleDetialInfo templateEntryInfo = null;
		String oql = "where parent.number = '" + templeteNum + "'";
		PrefabricatedCertMappingRoleDetialCollection templateEntryCollection = mappingRoleDetial
				.getPrefabricatedCertMappingRoleDetialCollection(oql);
		if (templateEntryCollection == null
				|| templateEntryCollection.size() == 0) {
			sb.append("未查询到对应的模板信息").append("\n");
		} else {
			Set<String> successSet = new HashSet<String>();
			Set<String> errorSet = new HashSet<String>();
			for (int j = 0; j < templateEntryCollection.size(); j++) {
				templateEntryInfo = templateEntryCollection.get(j);
				if (templateEntryInfo == null) {
					continue;
				}
				String desc = templateEntryInfo.getDebitPro1GetDataSql();
				if (StringUtils.isEmpty(desc)) {
					continue;
				}
				String oql1 = "where name = '" + desc + "'";
				LoanKindCollection loanKindCollection = loanKind
						.getLoanKindCollection(oql1);
				if (loanKindCollection == null
						|| loanKindCollection.size() == 0) {
					errorSet.add(desc);
					// sb.append(desc).append("未维护，请联系管理员维护").append(";");
				} else {
					successSet.add(desc);
					// sb.append(desc).append("已维护").append(";");
				}
			}
			if (successSet.size() > 0) {
				sb.append(successSet.toString()).append("已维护").append(";");
			}
			if (errorSet.size() > 0) {
				sb.append(errorSet.toString()).append("未维护，请联系管理员维护").append(
						";");
			}
			if (successSet.size() == 0 && errorSet.size() == 0) {
				sb.append("模板明细未查询到借款品种信息").append(";");
			}
			sb.append("\n");
		}
		return sb;
	}

	@Override
	protected String _removeProVoucherPackage(Context ctx, Set billIds)
			throws BOSException, EASBizException {
		String billId = null;
		Map<String, Map<String, String>> rs = new HashMap<String, Map<String, String>>();
		Map<String, String> mapTemp = null;
		BOTRelationInfo relationInfo = null;
		IActProVoucher actProVoucherFactory = ActProVoucherFactory
		.getLocalInstance(ctx);
		ActProVoucherInfo proVoucherInfo = null;
		Set<IObjectPK> voucherSet = new HashSet<IObjectPK>();
		IBOTRelation botpInstance = BOTRelationFactory.getLocalInstance(ctx); 
		Map<String, String> voucherAndBillBosTypeMap = new HashMap<String, String>();
		for (Object obj : billIds) {
			if (obj == null) {
				continue;
			}
			billId = obj.toString();
			EntityViewInfo evi = new EntityViewInfo();
			// 设置过滤
			FilterInfo filter = new FilterInfo();
			filter.getFilterItems().add(
					new FilterItemInfo("srcObjectID", billId,
							CompareType.EQUALS));
			evi.setFilter(filter);
			relationInfo = 
				botpInstance.getCollection(evi).get(0);
			if (relationInfo == null) {
				mapTemp = new HashMap<String, String>();
				mapTemp.put("result", "false");
				mapTemp.put("msg", "未查询到对应的BOTP关系！");
				rs.put(billId, mapTemp);
				continue;
			}
			proVoucherInfo = actProVoucherFactory
					.getActProVoucherCollection("select * where id = '"
							+ relationInfo.getDestObjectID() + "'").get(0);
			if (proVoucherInfo == null) {
				mapTemp = new HashMap<String, String>();
				mapTemp.put("result", "false");
				mapTemp.put("msg", "未查询到对应的预制证！");
				rs.put(billId, mapTemp);
				continue;
			}
			//
			try {
				_checkValiateOfRemove(ctx, proVoucherInfo);
			} catch (Exception e) {
				mapTemp = new HashMap<String, String>();
				mapTemp.put("result", "false");
				mapTemp.put("msg", e.getMessage());
				rs.put(billId, mapTemp);
				continue;
			}
			
			
			mapTemp = new HashMap<String, String>();
			mapTemp.put("result", "true");
			mapTemp.put("msg", "操作成功");
			rs.put(billId, mapTemp);
			voucherSet.add(new ObjectUuidPK(proVoucherInfo.getId().toString()));
			voucherAndBillBosTypeMap.put(proVoucherInfo.getId().toString(),  new ObjectUuidPK(billId).getObjectType().toString());
		}
		
		actProVoucherFactory.deleteBatchData(voucherSet.toArray(new ObjectUuidPK[]{}));
		IDynamicObject dynamicObject = DynamicObjectFactory
		.getLocalInstance(ctx);
		ObjectUuidPK objectUuidPK = null;
		BOSObjectType objectType = null;
		EntityObjectInfo entity = null;
		String tableName = null;
		IMetaDataLoader loader = MetaDataLoaderFactory.getLocalMetaDataLoader(ctx);
		ISqlFacade sqlFacade = SqlFacadeFactory.getLocalInstance(ctx);
		StringBuffer updateSqlSB = null;
		for (String key : rs.keySet()) {
			Map<String, String> map = rs.get(key);
			if (Boolean.valueOf(map.get("result"))) {
				updateSqlSB = new StringBuffer();
				// 删除原单据的标记
				objectUuidPK = new ObjectUuidPK(billId);
				objectType = objectUuidPK.getObjectType();
				entity = loader.getEntity(objectType);
				tableName = entity.getTable().getName();
				updateSqlSB.append("update ").append(tableName).append(" set FDescription = null where FID = '").append(key).append("'");
				sqlFacade.executeSql(updateSqlSB.toString());
//				IObjectValue objectValue = dynamicObject.getValue(objectType,
//						objectUuidPK);
//				objectValue.put("description", null);
//				dynamicObject.update(objectType, objectUuidPK, objectValue);
			}
		}
		//删除BOTP关系
		for (IObjectPK key : voucherSet) {
			botpInstance.removeRelationByDestObjId(key.toString(), voucherAndBillBosTypeMap.get(key));
		}
		return JSONObject.toJSONString(rs);
	}

	@Override
	protected String _genProVoucherPackage(Context ctx, Set billIds)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		String billId = null, templateNum = null;
		IArcVoucherCFFacade instance2 = ArcVoucherCFFacadeFactory
				.getLocalInstance(ctx);
		SelectorItemCollection selector = new SelectorItemCollection();
		selector.add(new SelectorItemInfo("number"));
		GenerateVoucherTempHBUtil util = new GenerateVoucherTempHBUtil();
		List<ActProVoucherInfo> voucherList = new ArrayList<ActProVoucherInfo>();
		ActProVoucherInfo voucherTemp = null;
		String voucherDateStr = null;
		Map<String, Set<String>> voucherDateBillIds = new HashMap<String, Set<String>>();
		Set<String> billIdSet = null;
		Map<String, Map<String, String>> rs = new HashMap<String, Map<String, String>>();
		Map<String, String> mapTemp = null;
		String pk = null;
		String event = "";
		Map<String, Boolean> eventIsMerge = util.getBillIsMergeMap(ctx);
		List<ActProVoucherInfo> notMegerVoucher = new ArrayList<ActProVoucherInfo>();
		for (Object obj : billIds) {
			if (obj == null) {
				continue;
			}
			billId = obj.toString();
			try {
				templateNum = instance2.getDefaultTemplateNum(billId);
				// 构造凭证
				voucherTemp = util.genVoucher(ctx, billId, templateNum);
			} catch (Exception e) {
				mapTemp = new HashMap<String, String>();
				mapTemp.put("result", "false");
				mapTemp.put("msg", e.getMessage());
				rs.put(billId, mapTemp);
				continue;
			}
			mapTemp = new HashMap<String, String>();
			mapTemp.put("result", "true");
			mapTemp.put("msg", "操作成功");
			rs.put(billId, mapTemp);
			event = voucherTemp.getEvent();
			if (eventIsMerge.get(event) != null && !eventIsMerge.get(event)) {
				//如果不需要合并
				pk = voucherTemp.getNumber();
			} else {
				pk = util.mergeVoucher4PK(voucherTemp);
			}
			
			voucherList.add(voucherTemp);
			// 获取当前凭证的期间
			
			billIdSet = voucherDateBillIds.get(pk);
			if (billIdSet == null) {
				billIdSet = new HashSet<String>();
			}
			billIdSet.add(billId);
			voucherDateBillIds.put(pk, billIdSet);
		}
		// 合并\
		CoreBaseCollection voucherCol = new CoreBaseCollection();
		Map<String, ActProVoucherInfo> mapVoucher = new HashMap<String, ActProVoucherInfo>();

		ActProVoucherInfo billTemp = null;
		ActProVoucherEntryCollection entrysTemp = null;
		int index = 0;
		for (ActProVoucherInfo proVoucher : voucherList) {
			if (proVoucher == null) {
				continue;
			}
			index++;
			event = proVoucher.getEvent();
			if (eventIsMerge.get(event) != null && !eventIsMerge.get(event)) {
				//如果不需要合并
				pk = proVoucher.getNumber();
			} else {
				pk = util.mergeVoucher4PK(proVoucher);
			}
			billTemp = mapVoucher.get(pk);
			//如果为空，或者不需要合并的凭证
			if (billTemp == null) {
				mapVoucher.put(pk, proVoucher);
				continue;
			} else {
				// 如果存在了，合并分录
				billTemp.setNumber("合并凭证");
				entrysTemp = proVoucher.getEntrys();
				billTemp.getEntrys().addCollection(entrysTemp);
			}
		}
		// 预制证集合
		Map<String, Set<String>> voucherIdBillIds = new HashMap<String, Set<String>>();
		for (String key : mapVoucher.keySet()) {
			IObjectPK addnew = ActProVoucherFactory.getLocalInstance(ctx)
					.addnew(mapVoucher.get(key));
			voucherIdBillIds
					.put(addnew.toString(), voucherDateBillIds.get(key));
		}

		ObjectUuidPK objectUuidPK = null;
		BOSObjectType objectType = null;
		EntityObjectInfo entity = null;
		String tableName = null;
		IMetaDataLoader loader = MetaDataLoaderFactory.getLocalMetaDataLoader(ctx);
		ISqlFacade sqlFacade = SqlFacadeFactory.getLocalInstance(ctx);
		StringBuffer updateSqlSB = null;
		// 反写规则
		for (String key : voucherIdBillIds.keySet()) {
			Set<String> set = voucherIdBillIds.get(key);
			for (String billIdTemp : set) {
				_creatBotpRelation(ctx, billIdTemp, key);
				//反写源单的备注字段
				updateSqlSB = new StringBuffer();
				objectUuidPK = new ObjectUuidPK(billId);
				objectType = objectUuidPK.getObjectType();
				entity = loader.getEntity(objectType);
				tableName = entity.getTable().getName();
				updateSqlSB.append("update ").append(tableName).append(" set FDescription = '").append(key).append("' where FID = '").append(billIdTemp).append("'");
				sqlFacade.executeSql(updateSqlSB.toString());
			}
		}
		return JSONObject.toJSONString(rs);
	}

	@Override
	protected void _creatBotpRelation(Context ctx, String sourceBillId,
			String destBillId) throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		// ID重构
		if (sourceBillId.contains("_")) {
			sourceBillId = sourceBillId.split("_")[0];
		}
		BOTRelationInfo botRelationInfo = new BOTRelationInfo();
		String currentUserID = "";
		currentUserID = ContextUtil.getCurrentUserInfo(ctx).getId().toString();
		botRelationInfo.setOperatorID(currentUserID);
		botRelationInfo.setDate(new Date());
		botRelationInfo.setIsEffected(true);
		botRelationInfo.setSrcEntityID(BOSUuid.read(sourceBillId).getType()
				.toString());
		botRelationInfo.setSrcObjectID(BOSUuid.read(sourceBillId).toString());
		botRelationInfo.setDestEntityID(BOSUuid.read(destBillId.toString())
				.getType().toString());
		botRelationInfo.setDestObjectID(destBillId.toString());
		BOTRelationFactory.getLocalInstance(ctx).addnew(botRelationInfo);
	}
}