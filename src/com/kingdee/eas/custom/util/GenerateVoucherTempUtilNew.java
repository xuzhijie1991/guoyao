package com.kingdee.eas.custom.util;


import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import redis.clients.jedis.Jedis;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.eas.base.dap.DAPAssistant;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.auxacct.AssistantHGInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.ITableManagerFacade;
import com.kingdee.eas.common.TableManagerFacadeFactory;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingCollection;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingFactory;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialCollection;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.fm.common.IFMIsqlFacade;
import com.kingdee.jdbc.rowset.IRowSet;

/**
 * 生成预制证性能优化
 * @author kingdee
 * @date 2024-08
 * @version 0.1
 * @description
 */
public class GenerateVoucherTempUtilNew extends  GenerateVoucherTempUtil{
	
	public  static Map<String,PrefabricatedCertMappingRoleDetialInfo> roleDetailMap = new HashMap<String, PrefabricatedCertMappingRoleDetialInfo>();
	public  static Map<String,PrefabricatedCertMappingInfo> mappingMap = new HashMap<String, PrefabricatedCertMappingInfo>();
	private final String proKey = "eas:roleDetail:";

	
	@Override
	public boolean clearRoleDetailCache() {
		roleDetailMap.clear();
		mappingMap.clear();
		return super.clearRoleDetailCache();
	}
	
	/**
	 * 获取并缓存预制证配置分录行记录
	 * @param key ROLEDETAILID
	 * @param ctx 
	 * @param roleDetials
	 */
	public PrefabricatedCertMappingRoleDetialInfo getRoleDetailByCache(Context ctx, String key,PrefabricatedCertMappingRoleDetialCollection roleDetials){
		Boolean isUseRedis = false;
		int timeOut = 60 * 30;
//		try {
//			JSONObject RedisConfig = null;
//			if(ctx == null){
//				RedisConfig = CommonUtilFacadeFactory.getRemoteInstance().getTemplateJson("RedisConfig");
//			}else{				
//				RedisConfig = CommonUtilFacadeFactory.getLocalInstance(ctx).getTemplateJson("RedisConfig");
//			}
//			timeOut = (Integer)RedisConfig.get("timeOut");
//			isUseRedis = (Boolean)RedisConfig.get("isUseRedis");
//		} catch (BOSException e1) {
//			e1.printStackTrace();
//		}
		PrefabricatedCertMappingRoleDetialInfo  rs = null;
		if(isUseRedis){
			//使用Redis缓存
			String redisKey = proKey + key;
			rs = (PrefabricatedCertMappingRoleDetialInfo)RedisUtil.getCache(ctx, redisKey);
			if(rs == null){
				Map<String,PrefabricatedCertMappingRoleDetialInfo> roleDetail = new HashMap<String, PrefabricatedCertMappingRoleDetialInfo>();
				for (int i = 0; i < roleDetials.size(); i++) {
					String cacheKey = proKey + roleDetials.get(i).getId().toString();
					PrefabricatedCertMappingRoleDetialInfo roleDetial = roleDetials.get(i);
					roleDetail.put(roleDetials.get(i).getId().toString(), roleDetial);
					//缓存
					RedisUtil.cacheValue(ctx,cacheKey, roleDetial, timeOut);
				}
				rs = roleDetail.get(key);
			}
		}else{
			//使用map进行缓存
			rs = roleDetailMap.get(key);
			if(rs == null){
				for (int i = 0; i < roleDetials.size(); i++) {
					roleDetailMap.put(roleDetials.get(i).getId().toString(), roleDetials.get(i));
				}
				rs = roleDetailMap.get(key);
			}
		}
		return rs;
	}
	
	/**
	 * 生成预制证
	 * @param billID 单据ID
	 * @param ctx 
	 */
	public String generateVoucherTemp(String billID, String templateNumber, Context ctx){
		//错误信息
		StringBuffer errormsg = new StringBuffer("");
		try {
			//预制证映射管理
//			PrefabricatedCertMappingRoleDetialInfo prefabricatedCertMappingRoleDetialInfo = new PrefabricatedCertMappingRoleDetialInfo();
			PrefabricatedCertMappingCollection prefabricatedCertMappingCollection = null;
			//查询字段进行必要判断
			String prefaSelectors = "select *,RoleDetials.*,RoleDetials.DebitEntry.*,RoleDetials.LendingEntry.*,RoleDetials.Conditions.*,RoleDetials.ChargeType.*,RoleDetials.PayWay.*,RoleDetials.TenBizType.*  where number = '"+templateNumber+"'";
			//是否服务器端调用
			if (ctx != null) {
				prefabricatedCertMappingCollection = PrefabricatedCertMappingFactory.getLocalInstance(ctx).getPrefabricatedCertMappingCollection(prefaSelectors);
			}else{
				prefabricatedCertMappingCollection = PrefabricatedCertMappingFactory.getRemoteInstance().getPrefabricatedCertMappingCollection(prefaSelectors);
			}
			String sqlCode = "";
			Boolean isUseSql = false;
			PrefabricatedCertMappingInfo prefabricatedCertMappingInfo = null;
			PrefabricatedCertMappingRoleDetialCollection roleDetials = null;
			String templateView = "";
			if (prefabricatedCertMappingCollection.size() > 0) {
				prefabricatedCertMappingInfo = prefabricatedCertMappingCollection.get(0);
				roleDetials = prefabricatedCertMappingInfo.getRoleDetials();
				templateView = prefabricatedCertMappingInfo.getTemplateView();
				sqlCode = prefabricatedCertMappingInfo.getSqlCode();
				isUseSql = (Boolean)prefabricatedCertMappingInfo.get("IsUseSql");
			}else{
				errormsg.append("映射模板[ 编码："+templateNumber+" ]不存在，请检查！\n");
				return errormsg.toString();
			}
			//是否配置规则
			if (roleDetials.size() <= 0) {
				errormsg.append("映射模板[ 编码："+templateNumber+" ]分录中未配置相应规则，请检查！\n");
				return errormsg.toString();
			}
			
			//TODO 兼容2种模式，直接视图查询，或者通过配置表内的SQL进行查询;     根据[是否使用视图查询]判断进行不同的查询操作
			if(!isUseSql){
				//对应视图是否存在
				String checkViewSql = "SELECT 1 AS isExistView FROM sys.views WHERE name='"+templateView+"'";
				IRowSet rsView = null;
				if (ctx != null) {
					rsView = SQLExecutorFactory.getLocalInstance(ctx,checkViewSql).executeSQL();
				}else{
					rsView = SQLExecutorFactory.getRemoteInstance(checkViewSql).executeSQL();
				}
				if (rsView.size() <= 0) {
					errormsg.append("映射模板[ 编码："+templateNumber+" ]配置的视图"+templateView+"不存在，请检查！\n");
					return errormsg.toString();
				}
			}
			
			//缓存一下预制证配置分录行记录 TODO 后续考虑缓存
//			Map<String,PrefabricatedCertMappingRoleDetialInfo> roleDetail = new HashMap<String, PrefabricatedCertMappingRoleDetialInfo>();
//			for (int i = 0; i < roleDetials.size(); i++) {
//				roleDetail.put(roleDetials.get(i).getId().toString(), roleDetials.get(i));
//			}
			//预制证对象
			ActProVoucherInfo actProVoucherInfo = null;
			//源对象ID（用于创建BOTP关系）
			String sourceBillId = "",sourceBillNumber = "";
			//借贷方金额（不相等则不生成预制证）
			BigDecimal debitAmount = new BigDecimal("0");
			BigDecimal lendingAmount = new BigDecimal("0");
			//投放审批单数据是否存在标记·2019.09.24
			boolean isExistPayComfirm = true;
			//业务类型是否配置标记·2019.09.24
			boolean isConfigBizType = true;
			//判断是否已经生成预制证
			ActProVoucherCollection collection = null;
			if (ctx != null) {
				collection = ActProVoucherFactory.getLocalInstance(ctx).getActProVoucherCollection("where sourceBillId = '"+billID+"'");
			}else{
				collection = ActProVoucherFactory.getRemoteInstance().getActProVoucherCollection("where sourceBillId = '"+billID+"'");
			}
			if (collection.size() > 0) {
				String msg = "";
				if (sourceBillNumber == null || "".equals(sourceBillNumber)) {
					msg = "所选单据已生成预制证，单所选单据编号为空！\n";
				}else{
					msg = "单据编号："+sourceBillNumber+" 已生成预制证！\n";
				}
				errormsg.replace(0, errormsg.length(), msg);
			}else{
				//源数据插入临时表， 临时表数据与预制证模板数据进行关联查询匹配
				List<Map<String, Object>> rsData4List = getVoucherTempData(ctx,isUseSql,sqlCode,templateView,billID,templateNumber);
				//是否有源数据2019-09-29
				if (rsData4List.size() <= 0) {
					errormsg.append("数据不符合要求，请检查！\n");
					return errormsg.toString();
				}
				PrefabricatedCertMappingRoleDetialInfo prefabricatedCertMappingRoleDetialInfo  = null;
				//遍历结果集List
				for (int j = 0; j < rsData4List.size(); j++) {
					Map<String, Object> rsMap = rsData4List.get(j);
					//根据分录ID获取预制证配置模板分录行
//					prefabricatedCertMappingRoleDetialInfo = roleDetail.get(rsMap.get("ROLEDETAILID"));
					prefabricatedCertMappingRoleDetialInfo = getRoleDetailByCache(ctx, rsMap.get("ROLEDETAILID").toString(), roleDetials);
					if (prefabricatedCertMappingRoleDetialInfo == null) { continue; }
					//如果预制证对象为空，则封装
					if (actProVoucherInfo == null && "".equals(sourceBillId)) {
						actProVoucherInfo = packageActProVoucherHeader(ctx,templateNumber,errormsg,rsMap,rsData4List,prefabricatedCertMappingInfo);
						sourceBillId = rsMap.get("ID").toString();
						sourceBillNumber = rsMap.get("NUMBER").toString();
					}
					//检查合同号是否为空，为空的时候验证其他记录是否合同号不为空，不为空赋值
					String number = actProVoucherInfo.getNumber();
					if("".equals(number) && rsMap.get("CONTRACT_NUMBER") != null && !"".equals(rsMap.get("CONTRACT_NUMBER") )){
						//actProVoucherInfo.setNumber(rsMap.get("CONTRACT_NUMBER").toString());
					}
					//封装预制证分录
					ActProVoucherEntryInfo actProVoucherEntryInfo = new ActProVoucherEntryInfo();
					//会计科目
					BigDecimal amount = BigDecimal.ZERO;
					//是否表头（ENTRY：分录；HEAD：表头）
					String isHeadFlag = "ENTRY";
					//如果是表头字段，则判断分录序列号是否为1
					if (prefabricatedCertMappingRoleDetialInfo.isIsHeader()) {
						isHeadFlag = "HEAD";
						if(rsMap.get("ENTRY_SEQ") != null && !"".equals(rsMap.get("ENTRY_SEQ").toString())){
							if (!"1".equals(rsMap.get("ENTRY_SEQ").toString())) {
								//如果分录序列号不是1，则跳过此次
								continue; 
							}
						}else{
							//标记为false·2019.09.24
							isExistPayComfirm = false;
						}
					}
					if (VoucherOtherUtils.isLoop4VoucherEntry(ctx, templateNumber, prefabricatedCertMappingRoleDetialInfo, rsMap)) {
						continue;
					}
					//获取配置金额
					amount = getBigDecimal(rsMap.get(prefabricatedCertMappingRoleDetialInfo.getFiledNumber()).toString());
					if (amount == null || amount.compareTo(BigDecimal.ZERO) == 0){
						continue;
					}
					//是否默认供应商
					boolean isDefaultSupplier = prefabricatedCertMappingRoleDetialInfo.isIsDefaultSupplier();
					//默认供应商承载对象 TODO 处理逻辑待优化
					SupplierInfo defaultSupplierInfo = null;
					String  DEFAULT_SUPPLIER_NUMBER = (String)rsMap.get("DEFAULT_SUPPLIER_NUMBER");
					if (isDefaultSupplier) {
						if (baseDataMap.containsKey(DEFAULT_SUPPLIER_NUMBER)) {
							defaultSupplierInfo = (SupplierInfo)baseDataMap.get(DEFAULT_SUPPLIER_NUMBER);
						}else{
							//数据库返回的判断条件对应字段的值 TODO 默认值则直接封装不需要重复查询
							if (ctx != null) {
								defaultSupplierInfo = SupplierFactory.getLocalInstance(ctx).getSupplierInfo("where number = '"+DEFAULT_SUPPLIER_NUMBER+"'");
							}else{
								defaultSupplierInfo = SupplierFactory.getRemoteInstance().getSupplierInfo("where number = '"+DEFAULT_SUPPLIER_NUMBER+"'");
							}
							if (defaultSupplierInfo != null) {
								//缓存默认供应商数据
								baseDataMap.put(DEFAULT_SUPPLIER_NUMBER, defaultSupplierInfo);
							}
						}
					}
					
					//借方分录---科目
					AccountViewInfo debitAcount = prefabricatedCertMappingRoleDetialInfo.getDebitEntry();
					if (debitAcount != null) {
						//科目"适配"
						ActProVoucherEntryInfo adaptAccount = adaptAccount(ctx,templateNumber,errormsg,defaultSupplierInfo,debitAcount,actProVoucherEntryInfo,prefabricatedCertMappingRoleDetialInfo,billID,actProVoucherInfo.getCompany(),amount,rsMap,"debit",isHeadFlag);
						//添加借方分录
						actProVoucherInfo.getEntrys().add(adaptAccount);
						//借方金额累加
						debitAmount = debitAmount.add(amount.setScale(2,BigDecimal.ROUND_HALF_UP));
					}
					//贷方分录-科目
					AccountViewInfo lendingAccount = prefabricatedCertMappingRoleDetialInfo.getLendingEntry();
					if (lendingAccount != null) {
						//科目"适配"
						ActProVoucherEntryInfo adaptAccount = adaptAccount(ctx,templateNumber,errormsg,defaultSupplierInfo,lendingAccount,actProVoucherEntryInfo,prefabricatedCertMappingRoleDetialInfo,billID,actProVoucherInfo.getCompany(),amount,rsMap,"lending",isHeadFlag);
						//添加贷方分录
						actProVoucherInfo.getEntrys().add(adaptAccount);
						//贷方金额累加
						lendingAmount = lendingAmount.add(amount.setScale(2,BigDecimal.ROUND_HALF_UP));
					}
				}
			}
			//判断条件
			if (!isExistPayComfirm) {
				errormsg.append("合同对应的投放审批数据不存在，请查看！\n");
			}
			if (!isConfigBizType) {
				errormsg.append("所选单据业务类型未配置，请查看！\n");
			}
			//判断借贷方金额累计是否相同（2019-08-13由原先金额不平不生成预制证变为可生成预制证但是添加备注）
			boolean flag =lendingAmount.compareTo(debitAmount) != 0;
			if(flag) {
				//借贷方金额不平
				errormsg.append("单据编号："+((sourceBillNumber==null || "".equals(sourceBillNumber))?"[编号为空]":sourceBillNumber)+"借贷方金额不平，差额为（借方减去贷方）："+lendingAmount.subtract(debitAmount)+"。 请检查！\n");
				StringBuffer sb = new StringBuffer("");
				sb.append(actProVoucherInfo.getDescription());
				sb.append("\n\t 注：借贷方金额不平，差额为（借方减去贷方）："+debitAmount.subtract(lendingAmount));
				actProVoucherInfo.setDescription(sb.toString());
				//只有税率变更的情况下才可以生成预制证2019-08-20需求修改（其他情况借贷金额不平不能生成预制证，只有税率变更可以）
				if ("Eleasing_BizChage_BasAssChangeTax".equals(templateNumber)||"Eleasing_BizChage_RentTaxChange".equals(templateNumber)) {
					actProVoucherInfo.setDescription("\n 注：税率变更借贷金额不平仍然可生成预制证！");
					//借贷方金额相平
					IObjectPK voucherid = null;
					if (ctx != null) {
						voucherid = ActProVoucherFactory.getLocalInstance(ctx).addnew(actProVoucherInfo);
					}else{
						voucherid = ActProVoucherFactory.getRemoteInstance().addnew(actProVoucherInfo);
					}
					//创建BOTP关系
					if (voucherid  != null) {
						creatBotpRelation(ctx,sourceBillId, voucherid);
					}
				}
			}else{
				//金额为0，备注提示
				if (actProVoucherInfo !=null) {
					if (lendingAmount.compareTo(new BigDecimal("0")) == 0) {
						actProVoucherInfo.setDescription("借贷方总金额均为0，请注意对比原数据！");
					}
					//没有分录不生成预制证
					if (actProVoucherInfo.getEntrys().size() >0) {
						//有错误信息的时候不生成预制证
						if(errormsg.length() <= 0){
							//借贷方金额相平
							IObjectPK voucherid = null;
							if (ctx != null) {
								voucherid = ActProVoucherFactory.getLocalInstance(ctx).addnew(actProVoucherInfo);
							}else{
								voucherid = ActProVoucherFactory.getRemoteInstance().addnew(actProVoucherInfo);
							}
							//创建BOTP关系
							if (voucherid  != null) {
								creatBotpRelation(ctx,sourceBillId, voucherid);
							}
						}
					}else{
						errormsg.append("数据不符合规范，无法生成预制证分录数据，请查看！\n");
					}
				}
			}
		} catch (Exception e) {
			if (errormsg.length()  <= 0) {
				errormsg.append("服务端异常，请查看服务器日志！\n");
			}
			e.printStackTrace();
		} 
		return errormsg.toString();
	}
	
	/**
	 * 获取数据源与预制证规则匹配后的预制证分录数据包
	 * @param ctx
	 * @param templateView
	 * @param billID
	 * @return
	 * @throws BOSException
	 */
	private List<Map<String, Object>>  getVoucherTempData(Context ctx,boolean isUseSql,String sqlCode,String templateView,String billID,String templateNumber) throws Exception{
		//查询单据信息·使用sql，别名区分字段---包含计算。
		String insertTempTableSql = "SELECT * FROM "+templateView+" WHERE ID ='"+billID+"' ORDER BY ENTRY_SEQ ASC";
//		TempTableUtil.

		ITableManagerFacade tableManagerFacade = null;
		IFMIsqlFacade FMIsqlFacade = null;
		if (ctx != null) {
			tableManagerFacade = TableManagerFacadeFactory.getLocalInstance(ctx);
			FMIsqlFacade = FMIsqlFacadeFactory.getLocalInstance(ctx);
		}else{
			tableManagerFacade = com.kingdee.eas.common.TableManagerFacadeFactory.getRemoteInstance();
			FMIsqlFacade = FMIsqlFacadeFactory.getRemoteInstance();
		}
		//获取临时表表名
		String tempTableName = tableManagerFacade.getTableName("VoucherTempData");
		//TODO 创建临时表SQL
		//TODO 数据插入临时表，后续进行预制证业务规则校验
		//TODO 临时表构建 起租、出表、预收业务逻辑字段
		/* '%起租%' IS_RENTEND_DESCRIOTION, '%出表%' IS_OUTTABLE_DESCRIOTION,
			case when '"+templateNumber+"' not in('UP_MODEL_TEMPLATE','XWCD')  then  D.IS_PAYED 
        	else '' END IS_PAYED_NEW,
		case when '"+templateNumber+"'  not in('UP_MODEL_TEMPLATE','XWCD')  then  '忽略判断条件（出表、起租、预付）' else '%预收%' END IS_PAYED_DESCRIPTION
        */
		StringBuffer createtableSql = new StringBuffer("/*dialect*/SELECT * INTO ").append(tempTableName).append(" FROM (select *,'%起租%' IS_RENTEND_DESCRIPTION, '%出表%' IS_OUTTABLE_DESCRIPTION,")
		.append("case when '").append(templateNumber).append("' not in('UP_MODEL_TEMPLATE','XWCD')  then  IS_PAYED else '' END IS_PAYED_NEW,")
		.append("case when '").append(templateNumber).append("' not in('UP_MODEL_TEMPLATE','XWCD')  then  '忽略判断条件（出表、起租、预付）' else '%预收%' END IS_PAYED_DESCRIPTION FROM ");
		if (!isUseSql) {
			createtableSql.append(templateView).append(" WHERE ID =? ) D").toString();
		}else{
			createtableSql.append("(").append(sqlCode).append(")T ) D");
		}
		System.out.println("临时数据封装插入数据sql:"+createtableSql);
//		tableManagerFacade.createTable(createtableSql);
		//TODO 临时表创建表语句待确认，本次先创建实体表
		FMIsqlFacade.executeSql(createtableSql.toString(),new Object[]{billID});
		//获取临时表数据源的数据结构
		String columnNameSql = "SELECT top 1 * FROM "+tempTableName;
		IRowSet rs = FMIsqlFacade.executeQuery(columnNameSql, null);
		//获取数据源的字段结构，构造SQL时判断是否需要进行规则过滤
		ResultSetMetaData metaData = rs.getMetaData();
		List<String> columnNameList = new ArrayList<String>();
		for (int i = 1; i < metaData.getColumnCount(); i++) {
			columnNameList.add(metaData.getColumnName(i).toUpperCase());
		}
		//封装业务查询数据sql
		String voucherTempSelectSql = getVoucherTempSelectSql(tempTableName,columnNameList,templateNumber);
		//结果集List对象,参数为预制证模板
		IRowSet rsData = FMIsqlFacade.executeQuery(voucherTempSelectSql, new Object[]{templateNumber});
		List<Map<String, Object>> rsData4List = getRsData4List(rsData);
		//处理完关联数据后直接清理临时表  根据设置参数，便于检查问题
		if (dropTempTableAfterUsed) {
			try {
				//忽略报错，如果报错了由临时表回收机制去完成处理
				FMIsqlFacade.executeSql("drop table "+tempTableName);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return rsData4List;
	}

	/**
	 * @param tempTableName
	 * @param columnNameList
	 * @return
	 */
	private String getVoucherTempSelectSql(String tempTableName,List<String> columnNameList,String templateNumber){
		//封装业务查询数据sql
		StringBuffer sql = new StringBuffer();
		//查询预制证配置分录ID+数据包所有行
		sql.append("/*dialect*/ select E.FID RoleDetailID,D.* from T_BAS_PrefabricatedCMRD E \n");
		sql.append(" INNER JOIN T_BAS_PrefabricatedCertMapping H ON H.FID  = E.FPARENTID  \n");
		sql.append(" LEFT  JOIN CT_BAS_TenBizType TenBizType ON TenBizType.FID = E.FTenBizTypeID \n");
		sql.append(" LEFT  JOIN CT_BAS_CostType  CostType on CostType.FID = E.FChargeTypeID \n");
		sql.append(" LEFT  JOIN CT_BAS_PayFund PayFund on PayFund.FID = E.FPayWayID \n");
		sql.append(" INNER JOIN ").append(tempTableName).append(" D ON  \n");
//		sql.append(" --业务类型过滤    规则内业务类型为空的话适配除委贷外的所有业务场景，其中保理业务不生成以下预制证\n");
		sql.append(" (TenBizType.FNUMBER = D.TENBIZ_TYPE_NUMBER    OR  (TenBizType.FNUMBER IS NULL AND D.TENBIZ_TYPE_NUMBER IN ('YWLX_1','YWLX_2','YWLX_4','YWLX_5') ");
		// 保理合同不生成以下几种预制证
		//10.资产变更（租赁）  Eleasing_BizChage_ChangeManage
		//11.资产变更（租赁）-利率变更  Eleasing_BizChage_AdjustInterestMatter
		//15.税率变更（租赁）-租金序列销项  Eleasing_BizChage_RentTaxChange
		//16.税率变更（租赁）-设备款进项  Eleasing_BizChage_BasAssChangeTax
		sql.append(" AND CASE WHEN H.FNUMBER IN ('Eleasing_BizChage_ChangeManage','Eleasing_BizChage_AdjustInterestMatter','Eleasing_BizChage_RentTaxChange','Eleasing_BizChage_BasAssChangeTax') AND D.TENBIZ_TYPE_NUMBER = 'YWLX_4' THEN 0  ELSE 1 END = 1)   ) \n");
		if (columnNameList.contains("COST_TYPE_NUMBER")) {
//			sql.append(" --费用类型过滤 \n");
			sql.append(" AND (CostType.FNUMBER = D.COST_TYPE_NUMBER COLLATE Chinese_PRC_CS_AS  OR CostType.FNUMBER IS NULL) \n");
		}
		if (columnNameList.contains("PAY_WAY_NUMBER")) {
//			sql.append(" --付款方式过滤 \n");
			sql.append(" AND (PayFund.FNUMBER = D.PAY_WAY_NUMBER  OR PayFund.FNUMBER IS NULL) \n");
		}
//		sql.append(" --是否起租过滤 \n");
		sql.append(" AND ((E.FIsRentend = 1  AND D.IS_RENTEND =   'RENTED' ) OR (E.FIsRentend  = 0 AND (D.IS_RENTEND in ('', 'UNRENTED')  OR  E.FDebitPro2GetDataSql like D.IS_RENTEND_DESCRIPTION COLLATE Chinese_PRC_CS_AS)  )) \n");
//		sql.append(" --是否出表过滤 \n");
		sql.append(" AND ((E.FIsOutTable = 1 AND D.IS_OUTTABLE = 'OUTTABLE') OR (E.FIsOutTable = 0 AND (D.IS_OUTTABLE in ('', 'UNOUTTABLE') OR  E.FDebitPro2GetDataSql like D.IS_OUTTABLE_DESCRIPTION COLLATE Chinese_PRC_CS_AS) )) \n");
//		sql.append(" --是否预收过滤 \n");
		sql.append(" AND ( (E.FIsReady = 1 AND (case when H.FNUMBER NOT IN ('UP_MODEL_TEMPLATE','XWCD') then D.IS_PAYED \n");
		if ("UP_MODEL_TEMPLATE".equals(templateNumber) || "XWCD".equals(templateNumber)) {
			sql.append(" 							when E.FFiledNumber = 'INITIAL_PAYMENT' then D.INITIAL_PAYMENT_ISPRE  \n");
			sql.append(" 							when E.FFiledNumber ='CHARGE' then D.CHARGE_PAYMENT_ISPRE \n");
			sql.append(" 							when E.FFiledNumber ='CONSULT' then D.CONSULT_PAYMENT_ISPRE  \n");
			sql.append(" 							when E.FFiledNumber ='PRE_DEPOSIT' then D.PRE_DEPOSIT_PAYMENT_ISPRE  \n");
		}
		sql.append(" 							else '' END) = 'PAYED') OR  \n");
		sql.append(" (E.FIsReady = 0 AND ( (case when H.FNUMBER NOT IN ('UP_MODEL_TEMPLATE','XWCD') then D.IS_PAYED \n");
		if ("UP_MODEL_TEMPLATE".equals(templateNumber) || "XWCD".equals(templateNumber)) {
			sql.append(" 							when E.FFiledNumber = 'INITIAL_PAYMENT' then D.INITIAL_PAYMENT_ISPRE  \n");
			sql.append(" 							when E.FFiledNumber ='CHARGE' then D.CHARGE_PAYMENT_ISPRE \n");
			sql.append(" 							when E.FFiledNumber ='CONSULT' then D.CONSULT_PAYMENT_ISPRE  \n");
			sql.append(" 							when E.FFiledNumber ='PRE_DEPOSIT' then D.PRE_DEPOSIT_PAYMENT_ISPRE  \n");
		}
		sql.append(" 							else '' END) in ('','UNPAYED') OR E.FDebitPro2GetDataSql like D.IS_PAYED_DESCRIPTION  COLLATE Chinese_PRC_CS_AS))) \n");
		//如果是表头映射字段，则直接获取ENTRY_ID为1的
//		sql.append("   AND (E.FIsHeader = 0 OR (E.FIsHeader = 1 AND D.ENTRY_SEQ = 1))   \n");
		sql.append(" WHERE 1=1  \n");
		sql.append(" AND H.FNUMBER = ? \n");
		sql.append(" ORDER BY D.ENTRY_SEQ,E.FSEQ ASC \n");
		System.out.println("封装业务查询数据sql:"+sql);
		return sql.toString();
	}
	
	
}
