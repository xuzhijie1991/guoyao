package com.kingdee.eas.custom.gl.cf.utils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import sun.util.calendar.CalendarUtils;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.bot.BOTRelationInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.param.ParamInfo;
import com.kingdee.eas.base.param.util.ParamManager;
import com.kingdee.eas.basedata.assistant.AccountBankCollection;
import com.kingdee.eas.basedata.assistant.AccountBankFactory;
import com.kingdee.eas.basedata.assistant.IAccountBank;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.CtrlUnitFactory;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.basedata.scm.sd.channel.util.CalendarUtil;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingCollection;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingFactory;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialCollection;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingCollection;
import com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingFactory;
import com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingInfo;
import com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping;
import com.kingdee.eas.fi.gl.IVoucherFacade;
import com.kingdee.eas.fi.gl.VoucherFacadeFactory;
import com.kingdee.eas.fi.gl.VoucherInfo.DynamicColumnInfo;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.util.UuidException;

/**
 * 生成预制证
 * 
 * @author kingdee
 * @date 2019-07-30
 * @version 0.1
 * @description
 */
public class GenerateVoucherTempHBUtil {

	private SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
	
	public void hbVoucher(Context ctx, String billID, String billNum, String templateNum){
		try {
			ActProVoucherInfo actProVoucherInfo = genVoucher(ctx, billID, templateNum);
			if (actProVoucherInfo != null) {
				IObjectPK voucherid = null;
				if (ctx != null) {
					voucherid = ActProVoucherFactory
							.getLocalInstance(ctx).addnew(
									actProVoucherInfo);
				} else {
					voucherid = ActProVoucherFactory
							.getRemoteInstance().addnew(
									actProVoucherInfo);
				}
				// 创建BOTP关系
				if (voucherid != null) {
					creatBotpRelation(ctx, billID,
							voucherid);
				}
			}
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (UuidException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	/**
	 * 生成预制证
	 * 
	 * @param billID
	 *            单据ID
	 * @param ctx
	 * @throws EASBizException 
	 */
	public ActProVoucherInfo genVoucher(Context ctx, String billID,
			String templateNumber) throws EASBizException {
		// 预制证对象
		ActProVoucherInfo actProVoucherInfo = null;
		// 错误信息
		StringBuffer errormsg = new StringBuffer("");
		try {
			// 预制证映射管理
			PrefabricatedCertMappingRoleDetialInfo prefabricatedCertMappingRoleDetialInfo = new PrefabricatedCertMappingRoleDetialInfo();
			PrefabricatedCertMappingCollection prefabricatedCertMappingCollection = null;
			// 是否服务器端调用
			if (ctx != null) {
				prefabricatedCertMappingCollection = PrefabricatedCertMappingFactory
						.getLocalInstance(ctx)
						.getPrefabricatedCertMappingCollection(
								"select *,RoleDetials.*,RoleDetials.DebitEntry.*,RoleDetials.LendingEntry.*,RoleDetials.Conditions.*,RoleDetials.ChargeType.*,RoleDetials.PayWay.*,RoleDetials.TenBizType.* where number = '"
										+ templateNumber + "'");
			} else {
				prefabricatedCertMappingCollection = PrefabricatedCertMappingFactory
						.getRemoteInstance()
						.getPrefabricatedCertMappingCollection(
								"select *,RoleDetials.*,RoleDetials.DebitEntry.*,RoleDetials.LendingEntry.*,RoleDetials.Conditions.*,RoleDetials.ChargeType.*,RoleDetials.PayWay.*,RoleDetials.TenBizType.* where number = '"
										+ templateNumber + "'");
			}
			PrefabricatedCertMappingInfo prefabricatedCertMappingInfo = null;
			PrefabricatedCertMappingRoleDetialCollection roleDetials = null;
			String templateView = "";
			if (prefabricatedCertMappingCollection.size() > 0) {
				prefabricatedCertMappingInfo = prefabricatedCertMappingCollection
						.get(0);
				roleDetials = prefabricatedCertMappingInfo.getRoleDetials();
				templateView = prefabricatedCertMappingInfo.getTemplateView();
			} else {
				errormsg.append("映射模板[ 编码：" + templateNumber
						+ " ]不存在，请联系管理员！\n");
				throw new EASBizException(new NumericExceptionSubItem("", errormsg.toString()));
			}
			// 是否配置规则
			if (roleDetials.size() <= 0) {
				errormsg.append("映射模板[ 编码：" + templateNumber
						+ " ]分录中未配置相应规则，请联系管理员！");
				throw new EASBizException(new NumericExceptionSubItem("", errormsg.toString()));
			}
			// 对应视图是否存在
			String checkViewSql = "SELECT 1 AS isExistView FROM sys.views WHERE name='"
					+ templateView + "'";
			IRowSet rsView = null;
			if (ctx != null) {
				rsView = SQLExecutorFactory.getLocalInstance(ctx, checkViewSql)
						.executeSQL();
			} else {
				rsView = SQLExecutorFactory.getRemoteInstance(checkViewSql)
						.executeSQL();
			}
			if (rsView.size() <= 0) {
				errormsg.append("映射模板[ 编码：" + templateNumber + " ]配置的视图"
						+ templateView + "不存在，请联系管理员！");
				throw new EASBizException(new NumericExceptionSubItem("", errormsg.toString()));
			}
			// 查询单据信息·使用sql，别名区分字段---包含计算
			String sql = "SELECT * FROM " + templateView + " WHERE ID ='"
					+ billID + "'";
			// 结果集
			IRowSet rs = null;
			if (ctx != null) {
				rs = SQLExecutorFactory.getLocalInstance(ctx, sql).executeSQL();
			} else {
				rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
			}
			// 是否有源数据2019-09-29
			if (rs.size() <= 0) {
				errormsg.append("数据不符合要求，请联系管理员！");
				throw new EASBizException(new NumericExceptionSubItem("", errormsg.toString()));
			}
			
			// 源对象ID（用于创建BOTP关系）
			String sourceBillId = "", sourceBillNumber = "";
			// 借贷方金额（不相等则不生成预制证）
			BigDecimal debitAmount = new BigDecimal("0");
			BigDecimal lendingAmount = new BigDecimal("0");
			// 结果集List对象
			List<Map<String, Object>> rsData4List = getRsData4List(rs);
			// 判断是否已经生成预制证
			ActProVoucherCollection collection = null;
			EntityViewInfo evi = new EntityViewInfo();
		   	 //设置过滤
				FilterInfo filter = new FilterInfo();
				filter.getFilterItems().add(new FilterItemInfo("srcObjectID", billID, CompareType.EQUALS));
				evi.setFilter(filter);
				BOTRelationInfo relationInfo = null;
			if (ctx != null) {
//				collection = ActProVoucherFactory.getLocalInstance(ctx)
//						.getActProVoucherCollection(
//								"where sourceBillId = '" + billID + "'");
				relationInfo = BOTRelationFactory.getLocalInstance(ctx).getCollection(evi ).get(0);
			} else {
//				collection = ActProVoucherFactory.getRemoteInstance()
//						.getActProVoucherCollection(
//								"where sourceBillId = '" + billID + "'");
				relationInfo = BOTRelationFactory.getRemoteInstance().getCollection(evi ).get(0);
			}
//			if (collection.size() > 0) {
			if (relationInfo != null) {
				String msg = "";
				msg = "已生成预制证！";
				errormsg.replace(0, errormsg.length(), msg);
			} else {
				// 查询字段映射科目
				for (int i = 0; i < roleDetials.size(); i++) {
					// 模板规则
					prefabricatedCertMappingRoleDetialInfo = roleDetials.get(i);
					// 遍历结果集List
					for (int j = 0; j < rsData4List.size(); j++) {
						Map<String, Object> rsMap = rsData4List.get(j);
						// 如果预制证对象为空，则封装
						if (actProVoucherInfo == null
								&& "".equals(sourceBillId)) {
							actProVoucherInfo = packageActProVoucherHeader(ctx,
									templateNumber, errormsg, rsMap,
									rsData4List, prefabricatedCertMappingInfo);
							sourceBillId = rsMap.get("ID").toString();
							sourceBillNumber = rsMap.get("NUMBER").toString();
						}
						// 检查合同号是否为空，为空的时候验证其他记录是否合同号不为空，不为空赋值
						String number = actProVoucherInfo.getNumber();

						// 封装预制证分录
						ActProVoucherEntryInfo actProVoucherEntryInfo = new ActProVoucherEntryInfo();
						// 会计科目
						BigDecimal amount = BigDecimal.ZERO;
						// 是否表头（ENTRY：分录；HEAD：表头）
						/*
						 * 判断条件
						 */
						boolean isDefaultSupplier = prefabricatedCertMappingRoleDetialInfo.isIsDefaultSupplier();
						//默认供应商承载对象
						SupplierInfo defaultSupplierInfo = null;
						if (isDefaultSupplier) {
							//数据库返回的判断条件对应字段的值
							if (ctx != null) {
								defaultSupplierInfo = SupplierFactory.getLocalInstance(ctx).getSupplierInfo("where number = '"+rsMap.get("DEFAULT_SUPPLIER_NUMBER").toString()+"'");
							}else{
								defaultSupplierInfo = SupplierFactory.getRemoteInstance().getSupplierInfo("where number = '"+rsMap.get("DEFAULT_SUPPLIER_NUMBER").toString()+"'");
							}
						}
						// 描述信息
						String conditions = prefabricatedCertMappingRoleDetialInfo
								.getDebitPro1GetDataSql();

						String billCon = rsMap.get("CONDITIONS").toString();
						if (!StringUtils.isEmpty(conditions)
								&& !billCon.equals(conditions)) {
							continue;
						}
						// 获取配置金额
						amount = getBigDecimal(rsMap.get(
								prefabricatedCertMappingRoleDetialInfo
										.getFiledNumber()).toString());
						if (amount == null
								|| amount.compareTo(BigDecimal.ZERO) == 0) {
//							continue;
						}
						// 借方分录---科目
						AccountViewInfo debitAcount = prefabricatedCertMappingRoleDetialInfo
								.getDebitEntry();
						if (debitAcount != null) {
							// 科目"适配"
							ActProVoucherEntryInfo adaptAccount = adaptAccount(
									ctx, templateNumber, errormsg, defaultSupplierInfo, debitAcount,
									actProVoucherEntryInfo,
									prefabricatedCertMappingRoleDetialInfo,
									billID, actProVoucherInfo.getCompany(),
									amount, rsMap, "debit");
							// 添加借方分录
							actProVoucherInfo.getEntrys().add(adaptAccount);
							// boolean isMerge =
							// mergeEntryByAccount(actProVoucherInfo,
							// adaptAccount, "debit");
							// if (!isMerge) {
							// // 添加借方分录
							// actProVoucherInfo.getEntrys().add(adaptAccount);
							// }
							// 借方金额累加
							debitAmount = debitAmount.add(amount.setScale(2,
									BigDecimal.ROUND_HALF_UP));
						}
						// 贷方分录-科目
						AccountViewInfo lendingAccount = prefabricatedCertMappingRoleDetialInfo
								.getLendingEntry();
						if (lendingAccount != null) {

							// 科目"适配"
							ActProVoucherEntryInfo adaptAccount = adaptAccount(
									ctx, templateNumber, errormsg, defaultSupplierInfo,
									lendingAccount, actProVoucherEntryInfo,
									prefabricatedCertMappingRoleDetialInfo,
									billID, actProVoucherInfo.getCompany(),
									amount, rsMap, "lending");
							// boolean isMerge =
							// mergeEntryByAccount(actProVoucherInfo,
							// adaptAccount, "credit");
							// if (!isMerge) {
							// // 添加贷方分录
							// actProVoucherInfo.getEntrys().add(adaptAccount);
							// }
							actProVoucherInfo.getEntrys().add(adaptAccount);
							// 贷方金额累加
							lendingAmount = lendingAmount.add(amount.setScale(
									2, BigDecimal.ROUND_HALF_UP));
						}
					}
				}
				// 判断条件
				// 判断借贷方金额累计是否相同（2019-08-13由原先金额不平不生成预制证变为可生成预制证但是添加备注）
				if (lendingAmount.compareTo(debitAmount) != 0) {
					// 借贷方金额不平
					errormsg.append("单据编号："
							+ ((sourceBillNumber == null || ""
									.equals(sourceBillNumber)) ? "[编号为空]"
									: sourceBillNumber)
							+ "借贷方金额不平，差额为（借方减去贷方）："
							+ lendingAmount.subtract(debitAmount) + "。 请检查！");
					StringBuffer sb = new StringBuffer("");
					sb.append(actProVoucherInfo.getDescription());
					sb.append("\n\t 注：借贷方金额不平，差额为（借方减去贷方）："
							+ debitAmount.subtract(lendingAmount));
					actProVoucherInfo.setDescription(sb.toString());
					//只有税率变更的情况下才可以生成预制证2019-08-20需求修改（其他情况借贷金额不平不能生成预制证，只有税率变更可以
					// ）
				} else {
					// 金额为0，备注提示
					if (actProVoucherInfo != null) {
						if (lendingAmount.compareTo(new BigDecimal("0")) == 0) {
							actProVoucherInfo
									.setDescription("借贷方总金额均为0，请注意对比原数据！");
						}
						// 没有分录不生成预制证
						if (actProVoucherInfo.getEntrys().size() <= 0) {
							errormsg.append("模板未匹配到对应的明细数据，无法生成预制证分录数据，请查看模板配置条件！");
//							throw new EASBizException(new NumericExceptionSubItem("",
//							"模板未匹配到对应的明细数据，无法生成预制证分录数据，请查看模板配置条件！"));
						} 
					}
				}
			}
		} catch (Exception e) {
			if (errormsg.length() <= 0) {
				errormsg.append("服务端异常，请查看服务器日志！");
			}
			e.printStackTrace();
		}
		// 有错误信息的时候不生成预制证
		if (errormsg.length() > 0) {
			// 借贷方金额相平
			throw new EASBizException(new NumericExceptionSubItem("", errormsg.toString()));
		} else {
			return actProVoucherInfo;
		}
		
	}

	private boolean mergeEntryByAccount(ActProVoucherInfo actProVoucherInfo,
			ActProVoucherEntryInfo actProVoucherEntryInfo, String flag) {
		// TODO Auto-generated method stub
		ActProVoucherEntryCollection entrys = actProVoucherInfo.getEntrys();

		AccountViewInfo accountTemp = actProVoucherEntryInfo.getAccount();
		BigDecimal decimal = actProVoucherEntryInfo.getBigDecimal(flag);
		for (int i = 0; i < entrys.size(); i++) {
			ActProVoucherEntryInfo entryInfo = entrys.get(i);
			AccountViewInfo account = entryInfo.getAccount();
			if (accountTemp.getId().toString().equals(
					account.getId().toString())) {
				// 如果存在，则更新
				BigDecimal decimal2 = entryInfo.getBigDecimal(flag);
				entryInfo.put(flag, decimal2.add(decimal));
				return true;
			} else {
				continue;
			}

		}
		return false;
	}

	/**
	 * 检查模板配置信息内容
	 * 
	 * @param ctx
	 * @param prefabricatedCertMappingCollection
	 * @param prefabricatedCertMappingInfo
	 * @param roleDetials
	 * @param templateView
	 * @param templateNumber
	 * @param errormsg
	 * @return 如果有错误，则返回错误提示信息
	 * @throws BOSException
	 */
	@SuppressWarnings("unused")
	private String checkPropertiesMapping(
			Context ctx,
			PrefabricatedCertMappingCollection prefabricatedCertMappingCollection,
			PrefabricatedCertMappingInfo prefabricatedCertMappingInfo,
			PrefabricatedCertMappingRoleDetialCollection roleDetials,
			String templateView, String templateNumber, StringBuffer errormsg)
			throws BOSException {
		if (prefabricatedCertMappingCollection.size() > 0) {
			prefabricatedCertMappingInfo = prefabricatedCertMappingCollection
					.get(0);
			roleDetials = prefabricatedCertMappingInfo.getRoleDetials();
			templateView = prefabricatedCertMappingInfo.getTemplateView();
		} else {
			errormsg.append("映射模板[ 编码：" + templateNumber + " ]不存在，请检查！\n");
		}
		// 是否配置规则
		if (roleDetials.size() <= 0) {
			errormsg.append("映射模板[ 编码：" + templateNumber
					+ " ]分录中未配置相应规则，请检查！\n");
		}
		// 对应视图是否存在
		String checkViewSql = "SELECT 1 AS isExistView FROM sys.views WHERE name='"
				+ templateView + "'";
		IRowSet rsView = null;
		if (ctx != null) {
			rsView = SQLExecutorFactory.getLocalInstance(ctx, checkViewSql)
					.executeSQL();
		} else {
			rsView = SQLExecutorFactory.getRemoteInstance(checkViewSql)
					.executeSQL();
		}
		if (rsView.size() <= 0) {
			errormsg.append("映射模板[ 编码：" + templateNumber + " ]配置的视图"
					+ templateView + "不存在，请检查！\n");
		}
		return errormsg.toString();
	}

	/**
	 * 将结果集对象封装到List中
	 * 
	 * @param rs
	 * @throws SQLException
	 */
	private List<Map<String, Object>> getRsData4List(IRowSet rs)
			throws SQLException {
		ResultSetMetaData rsmd = rs.getMetaData();
		// list结果集存放对象
		List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
		// 获得返回此 ResultSet 对象中的列数
		int count = rsmd.getColumnCount();
		// 结果集遍历
		while (rs.next()) {
			Map<String, Object> map = new HashMap<String, Object>();
			for (int i = 1; i < count + 1; i++) {
				// 获取指定列的表目录名称
				String label = rsmd.getColumnLabel(i);
				// 以 Java 编程语言中 Object 的形式获取此 ResultSet 对象的当前行中指定列的值
				Object object = rs.getObject(i);
				// 把数据库中的字段名和值对应为一个map对象中的一个键值对
				map.put(label.toUpperCase(), object);
			}
			// 把每条对象封装成的map对象放进list中
			result.add(map);
		}
		return result;
	}

	/**
	 * 封装预制证表头内容
	 * 
	 * @param ctx
	 *            内容对象
	 * @param templateNumber
	 *            模板编码
	 * @param rsData4List
	 * @param prefabricatedCertMappingInfo
	 * @return 预制证对象
	 * @throws SQLException
	 * @throws ParseException
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private ActProVoucherInfo packageActProVoucherHeader(Context ctx,
			String templateNumber, StringBuffer errormsg,
			Map<String, Object> rsMap, List<Map<String, Object>> rsData4List,
			PrefabricatedCertMappingInfo prefabricatedCertMappingInfo)
			throws SQLException, ParseException, EASBizException, BOSException {
		// 时间格式化对象
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		// 预制证
		ActProVoucherInfo actProVoucherInfo = new ActProVoucherInfo();
		// 编码
		if (rsMap.get("NUMBER") != null && !"".equals(rsMap.get("NUMBER"))) {
			actProVoucherInfo.setNumber(rsMap.get("NUMBER").toString());
		}
		// 公司
		CompanyOrgUnitInfo companyInfo = new CompanyOrgUnitInfo();
		if (rsMap.get("COMPANY_ID") != null
				&& !"".equals(rsMap.get("COMPANY_ID"))) {
			companyInfo.setId(BOSUuid.read(rsMap.get("COMPANY_ID").toString()));
		} else {
			errormsg.append("对应生成凭证的公司为空，请查看！");
		}
		actProVoucherInfo.setCompany(companyInfo);
		// 凭证日期·对应每个上游单据的相应日期字段
		if (rsMap.get("PERIOD") != null && !"".equals(rsMap.get("PERIOD"))) {
			//取月份的最后一天
			actProVoucherInfo.setVoucherDate(CFBillCommonUtil.getMonthLastDay(format.parse(rsMap.get("PERIOD")
					.toString())));
		} else {
			errormsg.append("对应生成凭证的日期为空，请查看！");
		}
		// 业务日期
		actProVoucherInfo.setBizDate(new Date());
		// 事项
		actProVoucherInfo.setEvent(rsMap.get("MATTER") == null ? "" : rsMap
				.get("MATTER").toString());
		// 凭证状态·预制证
		actProVoucherInfo.setVoucherState(voucherState.pro);
		// 原始单据ID
		if (rsMap.get("ID") != null && !"".equals(rsMap.get("ID"))) {
			actProVoucherInfo.setSourceBillId(rsMap.get("ID").toString());
		} else {
			errormsg.append("对应生成凭证的源单据ID为空，请查看！");
		}
		// 业务映射类型-对应模板
		actProVoucherInfo
				.setPrefabricatedCertMapping(prefabricatedCertMappingInfo);
		// CU
		CtrlUnitInfo cu = null;
		if (ctx != null) {
			companyInfo = CompanyOrgUnitFactory.getLocalInstance(ctx)
					.getCompanyOrgUnitInfo(
							"where id = '" + rsMap.get("COMPANY_ID").toString()
									+ "'");
			cu = CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitInfo(
					"where number = '" + companyInfo.getNumber() + "'");
		} else {
			companyInfo = CompanyOrgUnitFactory.getRemoteInstance()
					.getCompanyOrgUnitInfo(
							"where id = '" + rsMap.get("COMPANY_ID").toString()
									+ "'");
			cu = CtrlUnitFactory.getRemoteInstance().getCtrlUnitInfo(
					"where number = '" + companyInfo.getNumber() + "'");
		}
		// 如果查不到，则赋值上游单据的CU
		if (cu == null) {
			cu = new CtrlUnitInfo();
			if (rsMap.get("CUID") != null && !"".equals(rsMap.get("CUID"))) {
				cu.setId(BOSUuid.read(rsMap.get("CUID").toString()));
			} else {
				errormsg.append("对应生成凭证的CU为空，请查看！");
			}
		}
		actProVoucherInfo.setCU(cu);
		return actProVoucherInfo;
	}

	/**
	 * 科目适配
	 * 
	 * @param templateNumber
	 * @param errormsg
	 *            错误提示信息
	 * @param defaultSupplierInfo 
	 * @param defaultSupplierInfo
	 *            默认供应商
	 * @param accountViewInfo
	 *            源科目
	 * @param actProVoucherEntryInfo
	 *            预制证分录
	 * @param prefabricatedCertMappingRoleDetialInfo
	 *            映射配置对象
	 * @param contractID
	 * @param companyInfo
	 *            公司
	 * @param amount
	 *            金额
	 * @param rsMap
	 * @param isHead
	 * @return
	 * @throws BOSException
	 * @throws EASBizException
	 * @throws SQLException
	 */
	public ActProVoucherEntryInfo adaptAccount(
			Context ctx,
			String templateNumber,
			StringBuffer errormsg,
			SupplierInfo defaultSupplierInfo, AccountViewInfo accountViewInfo,
			ActProVoucherEntryInfo actProVoucherEntryInfo,
			PrefabricatedCertMappingRoleDetialInfo prefabricatedCertMappingRoleDetialInfo,
			String billID, CompanyOrgUnitInfo companyInfo, BigDecimal amount,
			Map<String, Object> rsMap, String debitOrCredit)
			throws BOSException, EASBizException, SQLException {
		ActProVoucherEntryInfo infoClone = (ActProVoucherEntryInfo) actProVoucherEntryInfo
				.clone();
		// 空值判断
		if (companyInfo == null) {
			errormsg.append("对应公司不存在，请查看！\n");
		}
		// 摘要信息
		infoClone.setRemark(rsMap.get("DESCRIPTION").toString());
		// 根据公司及科目编码过滤查询对应科目对象
		if (ctx != null) {
			accountViewInfo = AccountViewFactory
					.getLocalInstance(ctx)
					.getAccountViewCollection(
							"select *,LenderMainCashFlowItem.*,BorrowerMainCashFlowItem.*   where number = '"
									+ accountViewInfo.get("number")
									+ "' and companyID = '"
									+ companyInfo.getId() + "'").get(0);
		} else {
			accountViewInfo = AccountViewFactory
					.getRemoteInstance()
					.getAccountViewCollection(
							"select *,LenderMainCashFlowItem.*,BorrowerMainCashFlowItem.*   where number = '"
									+ accountViewInfo.get("number")
									+ "' and companyID = '"
									+ companyInfo.getId() + "'").get(0);
		}
		infoClone.setAccount(accountViewInfo);
		if ("lending".equals(debitOrCredit)) {
			// 贷方金额--保留两位小数，截取
			infoClone.setCredit(amount.setScale(2, BigDecimal.ROUND_HALF_UP));
//			 if ("singleBankApply_TK".equals(templateNumber)) {
//			infoClone.setCashFlowItem(accountViewInfo.getLenderMainCashFlowItem());
//			 }
		} else {
			// 借方金额-保留两位小数，截取
			infoClone.setDebit(amount.setScale(2, BigDecimal.ROUND_HALF_UP));
			// if ("singleBankApply_TK".equals(templateNumber)) {
			// infoClone.setCashFlowItem(accountViewInfo.
			// getBorrowerMainCashFlowItem());
			// }
		}
		// 辅助核算内容
		IVoucherFacade voucherFacade = null;
		if (ctx != null) {
			voucherFacade = VoucherFacadeFactory.getLocalInstance(ctx);
		} else {
			voucherFacade = VoucherFacadeFactory.getRemoteInstance();
		}
		Map<String, String> actTypeFieldMapping = getActProVoucherFieldMapping(ctx);
		if (actTypeFieldMapping == null || actTypeFieldMapping.size() == 0) {
			errormsg.append("预制证辅助帐字段映射关系未初始化，请查看！\n");
			return null;
		}
		Object[] fetchAssColumnInfo = null;
		if (accountViewInfo.getCAA() != null) {
			fetchAssColumnInfo = voucherFacade.fetchAssColumnInfo(
					accountViewInfo.getId().toString(), accountViewInfo
							.getCAA().getId().toString(), null);
			if ((fetchAssColumnInfo != null) && (fetchAssColumnInfo.length > 0)) {
				// 辅助核算项明细1、2
				// infoClone.setAsstActTypeName1(rsMap.get("ACCOUNT_DETIAL1_H")
				// .toString());
				// infoClone.setAsstActTypeID1(rsMap.get("ACCOUNT_DETIAL1_H_ID")
				// .toString());
				// infoClone.setAsstActTypeName2(rsMap.get("ACCOUNT_DETIAL2_H")
				// .toString());
				// infoClone.setAsstActTypeID2(rsMap.get("ACCOUNT_DETIAL2_H_ID")
				// .toString());
				infoClone.setAsstActTypeName1(null);
				infoClone.setAsstActTypeID1(null);
				infoClone.setAsstActTypeName2(null);
				infoClone.setAsstActTypeID2(null);
				// 辅助核算项类型1、2
				DynamicColumnInfo[] dyColumnInfos = (DynamicColumnInfo[]) (DynamicColumnInfo[]) fetchAssColumnInfo[0];
				for (int j = 0; j < dyColumnInfos.length; ++j) {
					int index = j + 1;
					DynamicColumnInfo dyColumnInfo = dyColumnInfos[j];
					AsstActTypeInfo actTypeInfo = null;
					if (ctx != null) {
						actTypeInfo = AsstActTypeFactory.getLocalInstance(ctx)
								.getAsstActTypeInfo(
										new ObjectUuidPK(dyColumnInfo.getId()));
					} else {
						actTypeInfo = AsstActTypeFactory.getRemoteInstance()
								.getAsstActTypeInfo(
										new ObjectUuidPK(dyColumnInfo.getId()));
					}
					String actTypeName = actTypeInfo.getName();
					infoClone.put("asstAccount" + index, actTypeInfo);
					if ("供应商".equals(actTypeName) && defaultSupplierInfo != null) {
						//如果供应商是默认值
						infoClone.put("asstActTypeName" + index, defaultSupplierInfo.getName());
						infoClone.put("asstActTypeID" + index, defaultSupplierInfo.getId().toString());
						continue;
					}
					
					String fieldName = actTypeFieldMapping.get(actTypeName);
					if (StringUtils.isEmpty(fieldName)) {
						errormsg.append("辅助帐：\"" + actTypeName
								+ "\"未映射对应的字段信息，请联系管理员！\n");
						continue;
					}
					Object fieldNameValue = rsMap.get(fieldName);
					Object fieldIDValue = rsMap.get(fieldName + "_ID");
					if (fieldNameValue == null || fieldIDValue == null) {

						if ("供应商".equals(actTypeName)) {
							String tempField = actTypeFieldMapping
									.get(actTypeName);
							if (StringUtils.isEmpty(tempField)) {
								errormsg.append("辅助帐：" + actTypeName
										+ "未映射对应的字段信息，请联系管理员！\n");
								continue;
							}
							errormsg.append("辅助帐：\"" + actTypeName
									+ "\"无数据，或者映射的字段" + fieldName
									+ "在视图中未配置，请前往金蝶系统\\企业建模\\主数据\\供应商手动维护\""
									+ rsMap.get(tempField) + "\"信息！\n");
						} else {
							errormsg.append("辅助帐：\"" + actTypeName
									+ "\"无数据，或者映射的字段" + fieldName
									+ "在视图中未配置，请核查！\n");
						}
						continue;
							
					}
					if (actTypeName.equals("银行账户")) {
						IAccountBank localInstance = null;
						if (ctx == null) {
							localInstance = AccountBankFactory.getRemoteInstance();
						} else {
							localInstance = AccountBankFactory
							.getLocalInstance(ctx);
						}
						AccountBankCollection accountBankCollection = localInstance
								.getAccountBankCollection(
										"where id = '"
												+ fieldIDValue.toString() + "'");
						if (accountBankCollection.size() > 0) { 
							infoClone.setAccount(accountBankCollection.get(0).getAccount());
						}
					}
					infoClone.put("asstActTypeName" + index, fieldNameValue
							.toString());
					infoClone.put("asstActTypeID" + index, fieldIDValue
							.toString());

					// if ("银行账户".equals(actTypeName)) {
					// if ("".equals(rsMap.get("ACCOUNT_DETIAL1_H_ID")
					// .toString())
					// || null == rsMap.get("ACCOUNT_DETIAL1_H_ID")
					// .toString()) {
					// errormsg.append("科目：\"" + accountViewInfo.getName()
					// + "\"取值中对应银行账户ID不存在，请检查！\n");
					// continue;
					// }
					// // 动态会计科目控制
					// AccountBankCollection accountBankCollection = null;
					// if (ctx != null) {
					// accountBankCollection = AccountBankFactory
					// .getLocalInstance(ctx)
					// .getAccountBankCollection(
					// "where id = '"
					// + rsMap
					// .get(
					// "ACCOUNT_DETIAL3_H_ID")
					// .toString() + "'");
					// } else {
					// accountBankCollection = AccountBankFactory
					// .getRemoteInstance()
					// .getAccountBankCollection(
					// "where id = '"
					// + rsMap
					// .get(
					// "ACCOUNT_DETIAL3_H_ID")
					// .toString() + "'");
					// }
					// if (accountBankCollection.size() > 0) {
					// // 如果是银行账户的话根据相应银行账户的会计类型进行预制证分录对应会计科目重置
					// infoClone.setAccount(accountBankCollection.get(0)
					// .getAccount());
					// // 重置核算项明细(银行科目只有一个辅助核算项明细)
					// infoClone.setAsstActTypeName1(rsMap.get(
					// "ACCOUNT_DETIAL3_H").toString());
					// infoClone.setAsstActTypeID1(rsMap.get(
					// "ACCOUNT_DETIAL3_H_ID").toString());
					//
					// }
					// infoClone.setAsstActTypeName2("");
					// infoClone.setAsstActTypeID2("");
					// } else if ("直接融资".equals(actTypeName)) {
					// infoClone.setAsstActTypeName2(rsMap.get(
					// "ACCOUNT_DETIAL2_H").toString());
					// infoClone.setAsstActTypeID2(rsMap.get(
					// "ACCOUNT_DETIAL2_H_ID").toString());
					// } else if ("金融机构".equals(actTypeName)) {
					// // 投放摘要特殊处理
					//
					// } else if ("供应商".equals(actTypeName)) {
					// // 投放摘要特殊处理
					// if ("".equals(rsMap.get("ACCOUNT_DETIAL4_H_ID")
					// .toString())
					// || null == rsMap.get("ACCOUNT_DETIAL4_H_ID")
					// .toString()) {
					// errormsg.append("科目：\"" + accountViewInfo.getName()
					// + "\"取值中对应供应商ID不存在，请检查！\n");
					// continue;
					// }
					// infoClone.setAsstActTypeName1(rsMap.get(
					// "ACCOUNT_DETIAL4_H").toString());
					// infoClone.setAsstActTypeID1(rsMap.get(
					// "ACCOUNT_DETIAL4_H_ID").toString());
					// infoClone.setAsstActTypeName2("");
					// infoClone.setAsstActTypeID2("");
					// }
				}
			}
		}
		// 摘要特殊处理
		// if ("singleBankApply_JT".equals(templateNumber)
		// && "项目贷款".equals(rsMap.get("FLOANKIND").toString())) {
		// // 计提+“借款品种”+“授信编号”
		// infoClone.setRemark("计提" + rsMap.get("FLOANKIND").toString()
		// + "授信编号(待对接)");
		// // infoClone.setRemark("计提" + rsMap.get("FLOANKIND").toString() +
		// // rsMap.get("FLOANKIND").toString());
		// }
		// 特殊情况处理-如果会计科目是“预收账款-其他”或“其他应付款-其他”，预制证分录描述字段置为空
		return infoClone;
	}

	private Map<String, String> getActProVoucherFieldMapping(Context ctx)
			throws BOSException {
		// TODO Auto-generated method stub
		Map<String, String> map = new HashMap<String, String>();
		IActProVoucherFieldMapping fieldMappingFacade = null;
		if (ctx != null) {
			fieldMappingFacade = ActProVoucherFieldMappingFactory
					.getLocalInstance(ctx);
		} else {
			fieldMappingFacade = ActProVoucherFieldMappingFactory
					.getRemoteInstance();
		}
		String oql = "select name, field";
		ActProVoucherFieldMappingCollection collection = fieldMappingFacade
				.getActProVoucherFieldMappingCollection(oql);
		for (int i = 0; i < collection.size(); i++) {
			ActProVoucherFieldMappingInfo fieldMappingInfo = collection.get(i);
			map.put(fieldMappingInfo.getName(), fieldMappingInfo.getField());
		}
		return map;
	}

	/**
	 * 创建BOTP关系
	 * 
	 * @param ctx
	 * @param sourceBillId
	 * @param voucherid
	 * @throws BOSException
	 * @throws SQLException
	 * @throws UuidException
	 */
	private void creatBotpRelation(Context ctx, String sourceBillId,
			IObjectPK voucherid) throws BOSException, UuidException,
			SQLException {
		// ID重构
		if (sourceBillId.contains("_")) {
			sourceBillId = sourceBillId.split("_")[0];
		}
		BOTRelationInfo botRelationInfo = new BOTRelationInfo();
		String currentUserID = "";
		if (ctx != null) {
			currentUserID = ContextUtil.getCurrentUserInfo(ctx).getId()
					.toString();
		} else {
			currentUserID = SysContext.getSysContext().getCurrentUserInfo()
					.getId().toString();
		}
		botRelationInfo.setOperatorID(currentUserID);
		botRelationInfo.setDate(new Date());
		botRelationInfo.setSrcEntityID(BOSUuid.read(sourceBillId).getType()
				.toString());
		botRelationInfo.setSrcObjectID(BOSUuid.read(sourceBillId).toString());
		botRelationInfo.setDestEntityID(BOSUuid.read(voucherid.toString())
				.getType().toString());
		botRelationInfo.setDestObjectID(voucherid.toString());
		if (ctx != null) {
			BOTRelationFactory.getLocalInstance(ctx).addnew(botRelationInfo);
		} else {
			BOTRelationFactory.getRemoteInstance().addnew(botRelationInfo);
		}
	}

	/**
	 * Obj转BigDecimal
	 * 
	 * @param value
	 *            Obj对象
	 * @return BigDecimal
	 */
	public BigDecimal getBigDecimal(Object value) {
		BigDecimal ret = null;
		if (value != null) {
			if (value instanceof BigDecimal) {
				ret = (BigDecimal) value;
			} else if (value instanceof String) {
				ret = new BigDecimal((String) value);
			} else if (value instanceof BigInteger) {
				ret = new BigDecimal((BigInteger) value);
			} else if (value instanceof Number) {
				ret = new BigDecimal(((Number) value).doubleValue());
			} else {
				throw new ClassCastException("无法将对象 [" + value + "] 从"
						+ value.getClass() + " 转换为 BigDecimal.");
			}
		}
		return ret;
	}
	
	public Map getBillIsMergeMap(Context ctx) throws EASBizException, BOSException{
		Map<String, Boolean> rs = new HashMap<String, Boolean>();
		ParamInfo paramInfo = ParamManager.getParamByNumber(ctx, "BILL_MERGE_RULE");
		if (paramInfo == null || StringUtils.isEmpty(paramInfo.getDefaultValue())) {
			throw new EASBizException(new NumericExceptionSubItem("", "联系管理员配置资财一体单据凭证合并规则BILL_MERGE_RULE"));
		}
		String value = paramInfo.getDefaultValue();
		rs = JSONObject.parseObject(value, new TypeReference<Map<String, Boolean>>(){});
		return rs;
	}
	
	/**
	 * 合并凭证的判断因素
	 * @param voucherInfo
	 * @return
	 */
	public String mergeVoucher4PK(ActProVoucherInfo voucherInfo){
		return voucherInfo.getEvent() + "_" + voucherInfo.getCompany().getId() + "_" 
		+ format.format(voucherInfo.getVoucherDate());
	}
}
