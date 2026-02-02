package com.kingdee.eas.custom.commonutil.utils;


import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.bot.BOTRelationInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.AccountBankCollection;
import com.kingdee.eas.basedata.assistant.AccountBankFactory;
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
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingCollection;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingFactory;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialCollection;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialInfo;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageInfo;
import com.kingdee.eas.custom.businessbills.IChangeManage;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.fi.gl.IVoucherFacade;
import com.kingdee.eas.fi.gl.VoucherFacadeFactory;
import com.kingdee.eas.fi.gl.VoucherInfo.DynamicColumnInfo;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.UuidException;

/**
 * 生成预制证
 * @author kingdee
 * @date 2019-07-30
 * @version 0.1
 * @description
 */
public class GenerateVoucherTempUtil {


	/**
	 * @param billID
	 * @param templateNumber
	 * @param ctx
	 * @param flag 1为忽略借贷校验，2为咨询费坐扣
	 * @return
	 */
	public String generateVoucherTemp(String billID, String templateNumber, Context ctx, int flag){
		//错误信息
		StringBuffer errormsg = new StringBuffer("");
		try {
			//预制证映射管理
			PrefabricatedCertMappingRoleDetialInfo prefabricatedCertMappingRoleDetialInfo = new PrefabricatedCertMappingRoleDetialInfo();
			PrefabricatedCertMappingCollection prefabricatedCertMappingCollection = null;
			//是否服务器端调用
			if (ctx != null) {
				prefabricatedCertMappingCollection = PrefabricatedCertMappingFactory.getLocalInstance(ctx).getPrefabricatedCertMappingCollection("select *,RoleDetials.*,RoleDetials.DebitEntry.*,RoleDetials.LendingEntry.*,RoleDetials.Conditions.*,RoleDetials.ChargeType.*,RoleDetials.PayWay.*,RoleDetials.TenBizType.* where number = '"+templateNumber+"'");
			}else{
				prefabricatedCertMappingCollection = PrefabricatedCertMappingFactory.getRemoteInstance().getPrefabricatedCertMappingCollection("select *,RoleDetials.*,RoleDetials.DebitEntry.*,RoleDetials.LendingEntry.*,RoleDetials.Conditions.*,RoleDetials.ChargeType.*,RoleDetials.PayWay.*,RoleDetials.TenBizType.* where number = '"+templateNumber+"'");
			}
			PrefabricatedCertMappingInfo prefabricatedCertMappingInfo = null;
			PrefabricatedCertMappingRoleDetialCollection roleDetials = null;
			String templateView = "";
			if (prefabricatedCertMappingCollection.size() > 0) {
				prefabricatedCertMappingInfo = prefabricatedCertMappingCollection.get(0);
				roleDetials = prefabricatedCertMappingInfo.getRoleDetials();
				templateView = prefabricatedCertMappingInfo.getTemplateView();
			}else{
				errormsg.append("映射模板[ 编码："+templateNumber+" ]不存在，请检查！\n");
				return errormsg.toString();
			}
			//是否配置规则
			if (roleDetials.size() <= 0) {
				errormsg.append("映射模板[ 编码："+templateNumber+" ]分录中未配置相应规则，请检查！\n");
				return errormsg.toString();
			}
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
			//查询单据信息·使用sql，别名区分字段---包含计算
			String sql = "SELECT * FROM "+templateView+" WHERE ID ='"+billID+"' ORDER BY ENTRY_SEQ ASC";
			//结果集
			IRowSet rs = null;
			if (ctx != null) {
				rs = SQLExecutorFactory.getLocalInstance(ctx, sql).executeSQL();
			}else{
				rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
			}
			//是否有源数据2019-09-29
			if (rs.size() <= 0) {
				errormsg.append("数据不符合要求，请检查！\n");
				return errormsg.toString();
			}
			//预制证对象
			ActProVoucherInfo actProVoucherInfo = null;
			//源对象ID（用于创建BOTP关系）
			String sourceBillId = "",sourceBillNumber = "";
			//借贷方金额（不相等则不生成预制证）
			BigDecimal debitAmount = new BigDecimal("0");
			BigDecimal lendingAmount = new BigDecimal("0");
			//结果集List对象
			List<Map<String, Object>> rsData4List = getRsData4List(rs);
			//投放审批单数据是否存在标记·2019.09.24
			boolean isExistPayComfirm = true;
			//业务类型是否配置标记·2019.09.24
			boolean isConfigBizType = true;
			//判断是否已经生成预制证
			ActProVoucherCollection collection = null;

			BigDecimal consultAmt = BigDecimal.ZERO;
			BigDecimal initialPaymentAmt = BigDecimal.ZERO;
			
			if (ctx != null) {
				collection = ActProVoucherFactory.getLocalInstance(ctx).getActProVoucherCollection("where sourceBillId = '"+billID+"'");
			}else{
				collection = ActProVoucherFactory.getRemoteInstance().getActProVoucherCollection("where sourceBillId = '"+billID+"'");
			}
			collection = new ActProVoucherCollection();
			if (collection.size() > 0) {
				String msg = "";
				if (sourceBillNumber == null || "".equals(sourceBillNumber)) {
					msg = "所选单据已生成预制证，单所选单据编号为空！";
				}else{
					msg = "单据编号："+sourceBillNumber+" 已生成预制证！";
				}
				errormsg.replace(0, errormsg.length(), msg);
			}else{
				//查询字段映射科目
				for (int i = 0; i < roleDetials.size(); i++) {
					//模板规则
					prefabricatedCertMappingRoleDetialInfo = roleDetials.get(i);
					if (prefabricatedCertMappingRoleDetialInfo.getFiledName().contains("坐扣的咨询费")) {
						String s = "";
					}
					//遍历结果集List
					for (int j = 0; j < rsData4List.size(); j++) {
						Map<String, Object> rsMap = rsData4List.get(j);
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
						/*
						 * 判断条件 
						 */
						//业务类型
						TenBizTypeInfo tenBizType = prefabricatedCertMappingRoleDetialInfo.getTenBizType();
						if (tenBizType != null) {
							//所选对应业务类型编码
							String tenBizTypeNumber = tenBizType.getNumber();
							//数据库返回的判断条件对应字段的值
							String tenBizTypeNumberByDb = rsMap.get("TENBIZ_TYPE_NUMBER").toString();
							if ("".equals(tenBizTypeNumberByDb)) {
								//数据库视图未配置相应条件（模板规则中已配置），跳过此次循环
								continue;
							}else{
								if (!tenBizTypeNumber.equals(tenBizTypeNumberByDb)) {
									//数据库返回的与配置的条件不一致，跳过此次
									continue;
								}
							}
						}else{
							/*
							 * 业务类型区分：2019.09.24（租赁、保理、委贷）
							 */
							//业务类型为空的时候默认为租赁项目（直租和回租）·业务类型字段值必须
							String tenBizTypeNumberByDb = rsMap.get("TENBIZ_TYPE_NUMBER").toString();
							if ("".equals(tenBizTypeNumberByDb)) {
								//数据库视图未配置相应条件（模板规则中对应的为租赁），跳过此次循环
								isConfigBizType = false;
								continue;
							}else{
								if (!"YWLX_1".equals(tenBizTypeNumberByDb) && !"YWLX_2".equals(tenBizTypeNumberByDb)) {
									//数据库返回的与配置的条件不一致，跳过此次
									continue;
								}
							}
						}
						//费用类型
						CostTypeInfo chargeType = prefabricatedCertMappingRoleDetialInfo.getChargeType();
						if (chargeType != null) {
							//所选对应费用类型编码
							String costTypeNumber = chargeType.getNumber();
							//数据库返回的判断条件对应字段的值
							String costTypeNumberByDb = rsMap.get("COST_TYPE_NUMBER").toString();
							if ("".equals(costTypeNumberByDb)||costTypeNumberByDb==null) {
								//数据库视图未配置相应条件（模板规则中已配置），跳过此次循环
								continue;
							}else{
								if (!costTypeNumberByDb.equals(costTypeNumber)) {
									//数据库返回的与配置的条件不一致，跳过此次
									continue;
								}
							}
						}
						//付款方式
						PayFundInfo payWay = prefabricatedCertMappingRoleDetialInfo.getPayWay();
						if (payWay != null) {
							//所选对应业务类型编码
							String payWayNumber = payWay.getNumber();
							//数据库返回的判断条件对应字段的值
							String payWayNumberByDb = rsMap.get("PAY_WAY_NUMBER").toString();
							if ("".equals(payWayNumberByDb)) {
								//数据库视图未配置相应条件（模板规则中已配置），跳过此次循环
								continue;
							}else{
								if (!payWayNumber.equals(payWayNumberByDb)) {
									//数据库返回的与配置的条件不一致，跳过此次
									continue;
								}
							}
						}
						//是否默认供应商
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
						//描述信息
						String description = prefabricatedCertMappingRoleDetialInfo.getDebitPro2GetDataSql();
						//是否起租
						boolean isRentend = prefabricatedCertMappingRoleDetialInfo.isIsRentend();
						if (isRentend) {
							//数据库返回的判断条件对应字段的值(为空或者未起租，则跳过)
							if ("UNRENTED".equals(rsMap.get("IS_RENTEND").toString())) {
								continue;
							}
						}else{
							if ("RENTED".equals(rsMap.get("IS_RENTEND").toString()) && description != null &&  !description.contains("起租") ) {
								continue;
							}
						}
						//是否出表
						boolean isOutTable = prefabricatedCertMappingRoleDetialInfo.isIsOutTable();
						if (isOutTable) {
							//数据库返回的判断条件对应字段的值(为空或者未出表，则跳过)
							if ("".equals(rsMap.get("IS_OUTTABLE").toString()) || "UNOUTTABLE".equals(rsMap.get("IS_OUTTABLE").toString())) {
								continue;
							}
						}else{
							if ("OUTTABLE".equals(rsMap.get("IS_OUTTABLE").toString()) && description != null &&  !description.contains("出表")) {
								continue;
							}
						}
						//是否预收
						if ("UP_MODEL_TEMPLATE".equals(templateNumber)) {
							
							//起租预制证定制化内容
							boolean isReady = prefabricatedCertMappingRoleDetialInfo.isIsReady();
							//款项类型编码
							String filedNumber = prefabricatedCertMappingRoleDetialInfo.getFiledNumber();
							//匹配操作·4种
							String payMentIsPre = "";
							if ("INITIAL_PAYMENT".equals(filedNumber)) {//首付款
								payMentIsPre = rsMap.get("INITIAL_PAYMENT_ISPRE").toString();
							}else if("CHARGE".equals(filedNumber)){//手续费
								payMentIsPre = rsMap.get("CHARGE_PAYMENT_ISPRE").toString();
							}else if("CONSULT".equals(filedNumber)){//咨询费
								payMentIsPre = rsMap.get("CONSULT_PAYMENT_ISPRE").toString();
							}else if("PRE_DEPOSIT".equals(filedNumber)){//保证金
								payMentIsPre = rsMap.get("PRE_DEPOSIT_PAYMENT_ISPRE").toString();
							}
							if (isReady) {
								//数据库返回的判断条件对应字段的值(为空或者非预收，则跳过)
								if ("".equals(payMentIsPre) || "UNPAYED".equals(payMentIsPre)) {
									continue;
								}
							}else{
								if ("PAYED".equals(payMentIsPre) &&  description != null &&  !description.contains("预收")) {
									continue;
								}
							}
						}else if ("XWCD".equals(templateNumber)) {
							//C端起租预制证定制化内容
							boolean isReady = prefabricatedCertMappingRoleDetialInfo.isIsReady();
							//款项类型编码
							String filedNumber = prefabricatedCertMappingRoleDetialInfo.getFiledNumber();
							//匹配操作·4种
							String payMentIsPre = "";
							if ("INITIAL_PAYMENT".equals(filedNumber)) {//首付款
								payMentIsPre = rsMap.get("INITIAL_PAYMENT_ISPRE").toString();
							}else if("CHARGE".equals(filedNumber)){//手续费
								payMentIsPre = rsMap.get("CHARGE_PAYMENT_ISPRE").toString();
							}else if("CONSULT".equals(filedNumber)){//咨询费
								payMentIsPre = rsMap.get("CONSULT_PAYMENT_ISPRE").toString();
							}else if("PRE_DEPOSIT".equals(filedNumber)){//保证金
								payMentIsPre = rsMap.get("PRE_DEPOSIT_PAYMENT_ISPRE").toString();
							}
							if (isReady) {
								//数据库返回的判断条件对应字段的值(为空或者非预收，则跳过)
								if ("".equals(payMentIsPre) || "UNPAYED".equals(payMentIsPre)) {
									continue;
								}
							}else{
								if ("PAYED".equals(payMentIsPre) &&  description != null &&  !description.contains("预收")) {
									continue;
								}
							}
						}else{
							//其他
							boolean isReady = prefabricatedCertMappingRoleDetialInfo.isIsReady();
							if (isReady) {
								//数据库返回的判断条件对应字段的值(为空或者非预收，则跳过)
								if ("".equals(rsMap.get("IS_PAYED").toString()) || "UNPAYED".equals(rsMap.get("IS_PAYED").toString())) {
									continue;
								}
							}else{
								if ("PAYED".equals(rsMap.get("IS_PAYED").toString()) &&  !"忽略判断条件（出表、起租、预付）".equals(description)) {
									continue;
								}
							}
						}
						//获取配置金额
						amount = getBigDecimal(rsMap.get(prefabricatedCertMappingRoleDetialInfo.getFiledNumber()).toString());
						if (amount == null || amount.compareTo(BigDecimal.ZERO) == 0){
							continue;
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
				boolean isRight = lendingAmount.compareTo(debitAmount) != 0;
				if(true) {
					//借贷方金额不平
//					errormsg.append("单据编号："+((sourceBillNumber==null || "".equals(sourceBillNumber))?"[编号为空]":sourceBillNumber)+"借贷方金额不平，差额为（借方减去贷方）："+lendingAmount.subtract(debitAmount)+"。 请检查！\n");
//					StringBuffer sb = new StringBuffer("");
//					sb.append(actProVoucherInfo.getDescription());
//					sb.append("\n\t 注：借贷方金额不平，差额为（借方减去贷方）："+debitAmount.subtract(lendingAmount));
//					actProVoucherInfo.setDescription(sb.toString());
					//只有税率变更的情况下才可以生成预制证2019-08-20需求修改（其他情况借贷金额不平不能生成预制证，只有税率变更可以）
//					actProVoucherInfo.setDescription("\n 注：税率变更借贷金额不平仍然可生成预制证！");
					//借贷方金额相平
					BigDecimal leftAmt = lendingAmount.subtract(debitAmount);
					System.out.println("借贷差额：" + leftAmt);
					
					//咨询费坐扣
					if ("UP_MODEL_TEMPLATE".equals(templateNumber) && flag == 2) {
						ActProVoucherEntryInfo item = new ActProVoucherEntryInfo();
						item.setDebit(leftAmt.abs().setScale(2,BigDecimal.ROUND_HALF_UP));
						item.setAccountNumber("2203001004");
						AccountViewInfo avi;
						ChangeManageAssEntryInfo assEntryInfo;
						if (ctx != null) {
							avi = AccountViewFactory.getLocalInstance(ctx).getAccountViewCollection("where number = '2203001004' and companyID = '"+actProVoucherInfo.getCompany().getId().toString()+"'").get(0);

							assEntryInfo = ChangeManageAssEntryFactory.getLocalInstance(ctx).getChangeManageAssEntryCollection("select revObjectAfter.id, revObjectAfter.name where parent.id = '" + billID +"' and costTypeAfter.name = '咨询费'").get(0);
						}else{
							avi = AccountViewFactory.getRemoteInstance().getAccountViewCollection("where number = '2203001004' and companyID = '"+actProVoucherInfo.getCompany().getId().toString()+"'").get(0);
							assEntryInfo = ChangeManageAssEntryFactory.getRemoteInstance().getChangeManageAssEntryCollection("select revObjectAfter.id, revObjectAfter.name where parent.id = '" + billID +"' and costTypeAfter.name = '咨询费'").get(0);
						}
						item.setAccount(avi);
						ActProVoucherEntryInfo entryInfo = actProVoucherInfo.getEntrys().get(0);
						item.setRemark(entryInfo.getRemark());
						item.setAsstAccount1(entryInfo.getAsstAccount1());
						item.setAsstActTypeID1(entryInfo.getAsstActTypeID1());
						item.setAsstActTypeName1(entryInfo.getAsstActTypeName1());

						item.setAsstAccount2(entryInfo.getAsstAccount2());
						//供应商
						item.setAsstActTypeID2(assEntryInfo.getRevObjectAfter().getId().toString());
						item.setAsstActTypeName2(assEntryInfo.getRevObjectAfter().getName());
						actProVoucherInfo.getEntrys().add(item);
					} else if ("UP_MODEL_TEMPLATE".equals(templateNumber) && flag == 3) {
						//起租差额
						ActProVoucherEntryInfo item = null;
						ActProVoucherEntryCollection entrysTemp = actProVoucherInfo.getEntrys();
						for (int i = 0; i < entrysTemp.size(); i++) {
							if ("1221008".equals(entrysTemp.get(i).getAccount().getNumber())) {
								//如果是发票科目
								item = entrysTemp.get(i);
							}
						}
						if (item == null) {
							errormsg.append("没找到对应的发票科目1221008");
						} else {
							item.setDebit(item.getDebit().add(leftAmt));
						}
					} else if ("UP_MODEL_TEMPLATE".equals(templateNumber) && flag == 4) {
//						//返回差额
						if (leftAmt.compareTo(BigDecimal.ZERO) != 0) {
							IChangeManage instance = ChangeManageFactory.getRemoteInstance();
							ChangeManageInfo info = instance.getChangeManageCollection("select id, consultBefore, initialPaymentBefore where id = '" + billID +"'").get(0);
				    		BigDecimal consult = info.getConsultBefore();
				    		BigDecimal initialPayment = info.getInitialPaymentBefore();
							
							if (BigDecimal.ONE.compareTo(leftAmt) > 0) {
								ActProVoucherEntryInfo item = null;
								ActProVoucherEntryCollection entrysTemp = actProVoucherInfo.getEntrys();
								for (int i = 0; i < entrysTemp.size(); i++) {
									if ("1221008".equals(entrysTemp.get(i).getAccount().getNumber())) {
										//如果是发票科目
										item = entrysTemp.get(i);
									}
								}
								if (item == null) {
									errormsg.append("没找到对应的发票科目1221008");
								} else {
									item.setDebit(item.getDebit().add(leftAmt));
								}
			    			} 
			    			if (consult != null && consult.compareTo(leftAmt) == 0) {
			    				ActProVoucherEntryInfo item = new ActProVoucherEntryInfo();
								item.setDebit(leftAmt.abs().setScale(2,BigDecimal.ROUND_HALF_UP));
								item.setAccountNumber("2203001004");
								AccountViewInfo avi;
								ChangeManageAssEntryInfo assEntryInfo;
								if (ctx != null) {
									avi = AccountViewFactory.getLocalInstance(ctx).getAccountViewCollection("where number = '2203001004' and companyID = '"+actProVoucherInfo.getCompany().getId().toString()+"'").get(0);

									assEntryInfo = ChangeManageAssEntryFactory.getLocalInstance(ctx).getChangeManageAssEntryCollection("select revObjectAfter.id, revObjectAfter.name where parent.id = '" + billID +"' and costTypeAfter.name = '咨询费'").get(0);
								}else{
									avi = AccountViewFactory.getRemoteInstance().getAccountViewCollection("where number = '2203001004' and companyID = '"+actProVoucherInfo.getCompany().getId().toString()+"'").get(0);
									assEntryInfo = ChangeManageAssEntryFactory.getRemoteInstance().getChangeManageAssEntryCollection("select revObjectAfter.id, revObjectAfter.name where parent.id = '" + billID +"' and costTypeAfter.name = '咨询费'").get(0);
								}
								item.setAccount(avi);
								ActProVoucherEntryInfo entryInfo = actProVoucherInfo.getEntrys().get(0);
								item.setRemark(entryInfo.getRemark());
								item.setAsstAccount1(entryInfo.getAsstAccount1());
								item.setAsstActTypeID1(entryInfo.getAsstActTypeID1());
								item.setAsstActTypeName1(entryInfo.getAsstActTypeName1());

								item.setAsstAccount2(entryInfo.getAsstAccount2());
								//供应商
								item.setAsstActTypeID2(assEntryInfo.getRevObjectAfter().getId().toString());
								item.setAsstActTypeName2(assEntryInfo.getRevObjectAfter().getName());
								actProVoucherInfo.getEntrys().add(item);
			    			}
			    			if (initialPayment != null && initialPayment.compareTo(leftAmt) == 0) {
			    				return leftAmt.toString();
			    			} 
						}
					}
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
					
				}else{
					//金额为0，备注提示
					if (actProVoucherInfo !=null) {
						if (lendingAmount.compareTo(new BigDecimal("0")) == 0) {
							actProVoucherInfo.setDescription("借贷方总金额均为0，请注意对比原数据！");
						}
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
	 * 检查模板配置信息内容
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
	private String checkPropertiesMapping(Context ctx,PrefabricatedCertMappingCollection prefabricatedCertMappingCollection,PrefabricatedCertMappingInfo prefabricatedCertMappingInfo,PrefabricatedCertMappingRoleDetialCollection roleDetials,String templateView,String templateNumber,StringBuffer errormsg) throws BOSException{
		if (prefabricatedCertMappingCollection.size() > 0) {
			prefabricatedCertMappingInfo = prefabricatedCertMappingCollection.get(0);
			roleDetials = prefabricatedCertMappingInfo.getRoleDetials();
			templateView = prefabricatedCertMappingInfo.getTemplateView();
		}else{
			errormsg.append("映射模板[ 编码："+templateNumber+" ]不存在，请检查！\n");
		}
		//是否配置规则
		if (roleDetials.size() <= 0) {
			errormsg.append("映射模板[ 编码："+templateNumber+" ]分录中未配置相应规则，请检查！\n");
		}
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
		}
		return errormsg.toString();
	}
	
	/**
	 * 将结果集对象封装到List中
	 * @param rs
	 * @throws SQLException
	 */
	private List<Map<String,Object>> getRsData4List(IRowSet rs) throws SQLException {	
		ResultSetMetaData rsmd = rs.getMetaData();
		//list结果集存放对象
		List<Map<String,Object>> result  = new ArrayList<Map<String,Object>> ();
		//获得返回此 ResultSet 对象中的列数
		int count = rsmd.getColumnCount();
		//结果集遍历
		while(rs.next()){
			Map<String,Object> map=new HashMap<String,Object>();
			for(int i=1; i<count+1; i++){
				//获取指定列的表目录名称
				String label=rsmd.getColumnLabel(i);
				//以 Java 编程语言中 Object 的形式获取此 ResultSet 对象的当前行中指定列的值
				Object object= rs.getObject(i);
				//把数据库中的字段名和值对应为一个map对象中的一个键值对
				map.put(label.toUpperCase(), object);
			}
			//把每条对象封装成的map对象放进list中
			result.add(map);
		}
		return result;
	}
	
	/**
	 * 封装预制证表头内容
	 * @param ctx 内容对象
	 * @param templateNumber 模板编码
	 * @param rsData4List 
	 * @param prefabricatedCertMappingInfo 
	 * @return 预制证对象
	 * @throws SQLException 
	 * @throws ParseException 
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private ActProVoucherInfo packageActProVoucherHeader(Context ctx, String templateNumber, StringBuffer errormsg,Map<String, Object> rsMap, List<Map<String, Object>> rsData4List, PrefabricatedCertMappingInfo prefabricatedCertMappingInfo) throws SQLException, ParseException, EASBizException, BOSException{
		//时间格式化对象
		SimpleDateFormat format = new SimpleDateFormat("yyyy-M-dd HH:mm:ss"); 
        //编码
		String number = "";
		//空值判断
		if ("".equals(rsMap.get("CONTRACT_NUMBER").toString()) || null == rsMap.get("CONTRACT_NUMBER").toString()) {
			//errormsg.append("单据对应合同编号不存在，请查看！\n");
			number = System.currentTimeMillis()+"";
			//number = "";
		}else{
			number = rsMap.get("CONTRACT_NUMBER").toString();
			//只有在收款的情况下进行预收状态回写
			if (templateNumber != null ) {
				if ("Eleasing_BizChage_ReceiptManagement".equals(templateNumber) || "Eleasing_BizChage_AdvanceManagement".equals(templateNumber)) {
					for (int i = 0; i < rsData4List.size(); i++) {
						//数据对象
						Map<String, Object> map = rsData4List.get(i);
						String contractNumber = (String)map.get("CONTRACT_NUMBER");
						if (!"".equals(contractNumber) && contractNumber != null) {
							updateTenantContractIsPre(ctx, map, contractNumber);
						}else{
							updateTenantContractIsPre(ctx, map, number);
						}
					}
					
				}else if("XMSK_HC".equals(templateNumber) || "YSHX_HC".equals(templateNumber) ){//在做收款红冲的时候，将已经打了预收标记的去掉
					for (int i = 0; i < rsData4List.size(); i++) {
						//数据对象
						Map<String, Object> map = rsData4List.get(i);
						String contractNumber = (String)map.get("CONTRACT_NUMBER");
						if (!"".equals(contractNumber) && contractNumber != null) {
							updateTenantContractNotPre(ctx, map, contractNumber);
						}else{
							updateTenantContractNotPre(ctx, map, number);
						}
					}
				}
			}
		}
		//预制证
		ActProVoucherInfo actProVoucherInfo = new ActProVoucherInfo();
		//公司
		CompanyOrgUnitInfo companyInfo = new CompanyOrgUnitInfo();
		companyInfo.setId(BOSUuid.read(rsMap.get("COMPANY_ID").toString()));
		actProVoucherInfo.setCompany(companyInfo);
		//凭证日期·对应每个上游单据的相应日期字段
		if (rsMap.get("PERIOD") != null && !"".equals(rsMap.get("PERIOD"))) {
			actProVoucherInfo.setVoucherDate(format.parse(rsMap.get("PERIOD").toString()));
		}else{
			errormsg.append("对应生成凭证的日期为空，请查看！\n");
		}
		//业务日期
		actProVoucherInfo.setBizDate(new Date());
		//事项
		actProVoucherInfo.setEvent(rsMap.get("MATTER").toString());
		//凭证状态·预制证
		actProVoucherInfo.setVoucherState(voucherState.pro);
		//合同号
		actProVoucherInfo.setNumber(number);
		//原始单据ID
		actProVoucherInfo.setSourceBillId(rsMap.get("ID").toString());
		//业务映射类型-对应模板
		actProVoucherInfo.setPrefabricatedCertMapping(prefabricatedCertMappingInfo);
		//CU
		CtrlUnitInfo cu = null;
		if (ctx != null) {
			companyInfo = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitInfo("where id = '"+rsMap.get("COMPANY_ID").toString()+"'");
			cu = CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitInfo("where number = '"+companyInfo.getNumber()+"'");
		} else {
			companyInfo = CompanyOrgUnitFactory.getRemoteInstance().getCompanyOrgUnitInfo("where id = '"+rsMap.get("COMPANY_ID").toString()+"'");
			cu = CtrlUnitFactory.getRemoteInstance().getCtrlUnitInfo("where number = '"+companyInfo.getNumber()+"'");
		}
		//如果查不到，则赋值上游单据的CU
		if(cu == null){
			cu = new CtrlUnitInfo();
			cu.setId(BOSUuid.read(rsMap.get("CUID").toString()));
		}
		actProVoucherInfo.setCU(cu);
		return actProVoucherInfo;
	}

	/**
	 * 更新合同状态中某条分录数据去掉预收标记
	 * @param ctx
	 * @param rsMap
	 * @param number
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void updateTenantContractNotPre(Context ctx,Map<String, Object> rsMap, String number) throws EASBizException, BOSException {
		//合同对象
		TenantContractInfo contractInfo = null;
		if (ctx != null) {
			contractInfo = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo("select *,AssEntrys.*,AssEntrys.CostType.* where number = '"+number+"' and isLast = 1");
			
		}else{
			contractInfo = TenantContractFactory.getRemoteInstance().getTenantContractInfo("select *,AssEntrys.*,AssEntrys.CostType.* where number = '"+number+"' and isLast = 1");
		}
		//预收租金总和承载
		BigDecimal totalPreRent = new BigDecimal("0");;
		if(contractInfo.get("preRent") != null){
			totalPreRent = contractInfo.getBigDecimal("preRent");
		}
		/*
		 * 对合同中的“是否预收“状态进行反写”
		 */
		if (contractInfo != null) {
			//tenantStatus status = contractInfo.getStatus();
			//for (int j = 0; j < rsMap.size(); j++) {
				//Map<String, Object> rsMap = rsMap.get(j);
				//费用类型编码
				String costTypeNumber = rsMap.get("COST_TYPE_NUMBER").toString();
				//合同资金计划数据
				TenantContractAssEntryCollection assEntrys = contractInfo.getAssEntrys();
				for (int i = 0; i < assEntrys.size(); i++) {
					//收付计划分录
					TenantContractAssEntryInfo assEntryInfo = assEntrys.get(i);
					String tempNumber = assEntryInfo.getCostType().getNumber();
					//更新前提
					if (costTypeNumber.equals(tempNumber)) {
						//如果为预收的时候
						if (assEntryInfo.isIsPre()) {
							//取消预收状态
							assEntryInfo.setIsPre(false);
							//更新
							SelectorItemCollection sc = new SelectorItemCollection();
							sc.add(new SelectorItemInfo("isPre"));
							if (ctx != null) {
								TenantContractAssEntryFactory.getLocalInstance(ctx).updatePartial(assEntryInfo, sc);
							}else{
								TenantContractAssEntryFactory.getRemoteInstance().updatePartial(assEntryInfo, sc);
							}
						}
					}
				}
				//租金（预收）
				if("KXLX_13".equals(costTypeNumber)){
					//预收减少
					totalPreRent = totalPreRent.subtract((BigDecimal)rsMap.get("AMOUNT"));
				}
			//}
			//更新合同预收租金总额字段
			SelectorItemCollection sc2 = new SelectorItemCollection();
			sc2.add(new SelectorItemInfo("preRent"));
			contractInfo.setBigDecimal("preRent", totalPreRent);
			if (ctx != null) {
				TenantContractFactory.getLocalInstance(ctx).updatePartial(contractInfo, sc2);
			}else{
				TenantContractFactory.getRemoteInstance().updatePartial(contractInfo, sc2);
			}
		}
	}

	/**
	 * 更新合同状态中某条分录数据是否为预收
	 * @param ctx
	 * @param rsMap
	 * @param number
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void updateTenantContractIsPre(Context ctx,Map<String, Object> rsMap, String number) throws BOSException,EASBizException {
		//合同对象
		TenantContractInfo contractInfo = null;
		if (ctx != null) {
			contractInfo = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo("select *,AssEntrys.*,AssEntrys.CostType.* where number = '"+number+"' and isLast = 1");
			
		}else{
			contractInfo = TenantContractFactory.getRemoteInstance().getTenantContractInfo("select *,AssEntrys.*,AssEntrys.CostType.* where number = '"+number+"' and isLast = 1");
		}
		/*
		 * 对合同中的“是否预收“状态进行反写”
		 */
		//预收租金总和承载
		BigDecimal totalPreRent = new BigDecimal("0");;
		if(contractInfo.get("preRent") != null){
			totalPreRent = contractInfo.getBigDecimal("preRent");
		}
		//更新数据
		if (contractInfo != null) {
			//tenantStatus status = contractInfo.getStatus();
			//for (int j = 0; j < rsData4List.size(); j++) {
				//Map<String, Object> rsMap = rsMap.get(j);
				//费用类型编码
				String costTypeNumber = rsMap.get("COST_TYPE_NUMBER").toString();
				//是否起租·上游单据
				String isRented = rsMap.get("IS_RENTEND").toString();
				//未起租状态下打预收标记
				if ("UNRENTED".equals(isRented)) {
					//租金（预收）
					if("KXLX_13".equals(costTypeNumber)){
						//预收增加
						totalPreRent = totalPreRent.add((BigDecimal)rsMap.get("AMOUNT"));
					}
					//合同资金计划数据
					TenantContractAssEntryCollection assEntrys = contractInfo.getAssEntrys();
					for (int i = 0; i < assEntrys.size(); i++) {
						//收付计划分录
						TenantContractAssEntryInfo assEntryInfo = assEntrys.get(i);
						String tempNumber = assEntryInfo.getCostType().getNumber();
						//更新前提
						if (costTypeNumber.equals(tempNumber)) {
							//设置预收状态为“预收”
							assEntryInfo.setIsPre(true);
							//更新
							SelectorItemCollection sc = new SelectorItemCollection();
							sc.add(new SelectorItemInfo("isPre"));
							if (ctx != null) {
								TenantContractAssEntryFactory.getLocalInstance(ctx).updatePartial(assEntryInfo, sc);
							}else{
								TenantContractAssEntryFactory.getRemoteInstance().updatePartial(assEntryInfo, sc);
							}
						}
					}
				//}
			}
			//更新合同预收租金总额字段
			SelectorItemCollection sc2 = new SelectorItemCollection();
			sc2.add(new SelectorItemInfo("preRent"));
			contractInfo.setBigDecimal("preRent", totalPreRent);
			if (ctx != null) {
				TenantContractFactory.getLocalInstance(ctx).updatePartial(contractInfo, sc2);
			}else{
				TenantContractFactory.getRemoteInstance().updatePartial(contractInfo, sc2);
			}
		}
	}
	
	/**
	 * 科目适配
	 * @param templateNumber 
	 * @param errormsg 错误提示信息
	 * @param defaultSupplierInfo 默认供应商
	 * @param accountViewInfo 源科目
	 * @param actProVoucherEntryInfo 预制证分录
	 * @param prefabricatedCertMappingRoleDetialInfo 映射配置对象
	 * @param contractID 
	 * @param companyInfo	公司 
	 * @param amount	金额
	 * @param rsMap 
	 * @param isHead 
	 * @return
	 * @throws BOSException
	 * @throws EASBizException
	 * @throws SQLException 
	 */
	public ActProVoucherEntryInfo adaptAccount(Context ctx,String templateNumber, StringBuffer errormsg, SupplierInfo defaultSupplierInfo, AccountViewInfo accountViewInfo, ActProVoucherEntryInfo actProVoucherEntryInfo, PrefabricatedCertMappingRoleDetialInfo prefabricatedCertMappingRoleDetialInfo, String billID, CompanyOrgUnitInfo companyInfo, BigDecimal amount, Map<String, Object> rsMap, String debitOrCredit, String isHead) throws BOSException, EASBizException, SQLException{
		ActProVoucherEntryInfo infoClone = (ActProVoucherEntryInfo) actProVoucherEntryInfo.clone();
		//空值判断
		if (companyInfo == null) {
			errormsg.append("对应公司不存在，请查看！\n");
		}
		//摘要信息
		infoClone.setRemark(rsMap.get("DESCRIPTION").toString());
		//根据公司及科目编码过滤查询对应科目对象
		if (ctx != null) {
			accountViewInfo = AccountViewFactory.getLocalInstance(ctx).getAccountViewCollection("select *,LenderMainCashFlowItem.*,BorrowerMainCashFlowItem.*   where number = '"+accountViewInfo.get("number")+"' and companyID = '"+companyInfo.getId()+"'").get(0);
		}else{
			accountViewInfo = AccountViewFactory.getRemoteInstance().getAccountViewCollection("select *,LenderMainCashFlowItem.*,BorrowerMainCashFlowItem.*   where number = '"+accountViewInfo.get("number")+"' and companyID = '"+companyInfo.getId()+"'").get(0);
		}
		infoClone.setAccount(accountViewInfo);
		if ("lending".equals(debitOrCredit)) {
			//贷方金额--保留两位小数，截取
			infoClone.setCredit(amount.setScale(2,BigDecimal.ROUND_HALF_UP));
			//现金流-只有收款、付款、首次投放三个预制证需要定义现金流量2019-08-20需求修改
			if ("Eleasing_BizChage_ReceiptManagement".equals(templateNumber)||"Eleasing_BizChage_PaymentManagement".equals(templateNumber)||"Eleasing_BizChage_PutPayment".equals(templateNumber)) {
				infoClone.setCashFlowItem(accountViewInfo.getLenderMainCashFlowItem());
			}
		}else{
			//借方金额-保留两位小数，截取
			infoClone.setDebit(amount.setScale(2,BigDecimal.ROUND_HALF_UP));
			//现金流-只有收款、付款、首次投放三个预制证需要定义现金流量2019-08-20需求修改
			if ("Eleasing_BizChage_ReceiptManagement".equals(templateNumber)||"Eleasing_BizChage_PaymentManagement".equals(templateNumber)||"Eleasing_BizChage_PutPayment".equals(templateNumber)) {
				infoClone.setCashFlowItem(accountViewInfo.getBorrowerMainCashFlowItem());
			}
		}
		//辅助核算内容
		IVoucherFacade voucherFacade = null;
		if (ctx != null) {
			voucherFacade = VoucherFacadeFactory.getLocalInstance(ctx);
		}else{
			voucherFacade = VoucherFacadeFactory.getRemoteInstance();
		}
		Object[] fetchAssColumnInfo = null;
		if(accountViewInfo.getCAA() != null){
			fetchAssColumnInfo = voucherFacade.fetchAssColumnInfo(accountViewInfo.getId().toString(), accountViewInfo.getCAA().getId().toString(), null);
			if ((fetchAssColumnInfo != null) && (fetchAssColumnInfo.length > 0)) {
				//辅助核算项明细1、2
				if ("HEAD".equals(isHead)) {
					infoClone.setAsstActTypeName1(rsMap.get("ACCOUNT_DETIAL1_H").toString());
					infoClone.setAsstActTypeID1(rsMap.get("ACCOUNT_DETIAL1_H_ID").toString());
					//默认供应商
					if (defaultSupplierInfo != null) {
						infoClone.setAsstActTypeName2(defaultSupplierInfo.getName());
						infoClone.setAsstActTypeID2(defaultSupplierInfo.getId().toString());
					}else{
						infoClone.setAsstActTypeName2(rsMap.get("ACCOUNT_DETIAL2_H").toString());
						infoClone.setAsstActTypeID2(rsMap.get("ACCOUNT_DETIAL2_H_ID").toString());
					}
				}else{
					infoClone.setAsstActTypeName1(rsMap.get("ACCOUNT_DETIAL1_E").toString());
					infoClone.setAsstActTypeID1(rsMap.get("ACCOUNT_DETIAL1_E_ID").toString());
					//默认供应商
					if (defaultSupplierInfo != null) {
						infoClone.setAsstActTypeName2(defaultSupplierInfo.getName());
						infoClone.setAsstActTypeID2(defaultSupplierInfo.getId().toString());
					}else{
						infoClone.setAsstActTypeName2(rsMap.get("ACCOUNT_DETIAL2_E").toString());
						infoClone.setAsstActTypeID2(rsMap.get("ACCOUNT_DETIAL2_E_ID").toString());
					}
				}
				//辅助核算项类型1、2
				DynamicColumnInfo[] dyColumnInfos = (DynamicColumnInfo[])(DynamicColumnInfo[])fetchAssColumnInfo[0];
				for (int j = 0; j < dyColumnInfos.length; ++j){
					DynamicColumnInfo dyColumnInfo = dyColumnInfos[j];
					AsstActTypeInfo actTypeInfo = null;
					if (ctx != null) {
						actTypeInfo = AsstActTypeFactory.getLocalInstance(ctx).getAsstActTypeInfo(new ObjectUuidPK(dyColumnInfo.getId()));
					}else{
						actTypeInfo = AsstActTypeFactory.getRemoteInstance().getAsstActTypeInfo(new ObjectUuidPK(dyColumnInfo.getId()));
					}
					infoClone.put("asstAccount"+(j+1),actTypeInfo);
					String actTypeName = actTypeInfo.getName();
					if ("银行账户".equals(actTypeName)) {
						if ("".equals(rsMap.get("ACCOUNT_DETIAL1_H_ID").toString()) || null == rsMap.get("ACCOUNT_DETIAL1_H_ID").toString()) {
							errormsg.append("科目：\""+accountViewInfo.getName()+"\"取值中对应银行账户ID不存在，请检查！\n");
							continue;
						}
						//动态会计科目控制
						AccountBankCollection accountBankCollection = null;
						if (ctx != null) {
							accountBankCollection = AccountBankFactory.getLocalInstance(ctx).getAccountBankCollection("where id = '"+rsMap.get("ACCOUNT_DETIAL1_H_ID").toString()+"'");
						}else{
							accountBankCollection = AccountBankFactory.getRemoteInstance().getAccountBankCollection("where id = '"+rsMap.get("ACCOUNT_DETIAL1_H_ID").toString()+"'");
						}
						if (accountBankCollection.size() > 0) {
							//如果是银行账户的话根据相应银行账户的会计类型进行预制证分录对应会计科目重置
							infoClone.setAccount(accountBankCollection.get(0).getAccount());
							//重置核算项明细(银行科目只有一个辅助核算项明细)
							infoClone.setAsstActTypeName1(rsMap.get("ACCOUNT_DETIAL1_H").toString());
							infoClone.setAsstActTypeID1(rsMap.get("ACCOUNT_DETIAL1_H_ID").toString());
							//收款+付款的备注信息
							if ("Eleasing_BizChage_ReceiptManagement".equals(templateNumber)) {
								//收款摘要特殊处理
								infoClone.setRemark(rsMap.get("ACCOUNT_DETIAL1_E").toString()+"_收款");
							}else if("XMFK_BXFZC".equals(templateNumber) || "XMFK_BZJFH".equals(templateNumber) || "XMFK_WYTK".equals(templateNumber)){
								//付款摘要特殊处理
								infoClone.setRemark(rsMap.get("ACCOUNT_DETIAL1_E").toString()+"_"+rsMap.get("COST_TYPE4NOTE").toString());
							}else if("Eleasing_BizChage_PutPayment".equals(templateNumber) || "XMTF_ECTF".equals(templateNumber)){
								//投放摘要特殊处理
								infoClone.setRemark(infoClone.getRemark().substring(0, infoClone.getRemark().lastIndexOf("_")));
							}
						}
						infoClone.setAsstActTypeName2("");
						infoClone.setAsstActTypeID2("");
					}else if("直接融资".equals(actTypeName)){
							infoClone.setAsstActTypeName2(rsMap.get("ACCOUNT_DETIAL2_H").toString());
							infoClone.setAsstActTypeID2(rsMap.get("ACCOUNT_DETIAL2_H_ID").toString());
					}else if("金融机构".equals(actTypeName)){
						//投放摘要特殊处理
						 if("Eleasing_BizChage_PutPayment".equals(templateNumber) || "XMTF_ECTF".equals(templateNumber)){
								//投放摘要特殊处理
								infoClone.setRemark(infoClone.getRemark().substring(0, infoClone.getRemark().lastIndexOf("_")));
							}
						infoClone.setAsstActTypeName1(rsMap.get("ACCOUNT_DETIAL2_H").toString());
						infoClone.setAsstActTypeID1(rsMap.get("ACCOUNT_DETIAL2_H_ID").toString());
						infoClone.setAsstActTypeName2(rsMap.get("ACCOUNT_DETIAL1_E").toString());
						infoClone.setAsstActTypeID2(rsMap.get("ACCOUNT_DETIAL1_E_ID").toString());
				}
				}
			}
		}		
		//摘要特殊处理
		if ("TFSPD".equals(templateNumber) && "1531006001".equals(accountViewInfo.getNumber())) {
			//投放审批-摘要特殊处理(1531006001：租赁资产成本摘要添加"签约总额")
			infoClone.setRemark(infoClone.getRemark()+"总额");
		}else if("Eleasing_BizChage_BasAssChangeTax".equals(templateNumber) && "1221008".equals(accountViewInfo.getNumber())){
			//税率变更-设备款进项-摘要特殊处理(1221008：其他应收款-发票摘要添加"供应商")
			String[] splitRemark = infoClone.getRemark().split("_");
			infoClone.setRemark(splitRemark[0]+"_"+rsMap.get("ACCOUNT_DETIAL2_E").toString()+"_"+splitRemark[1]);
		}
		//特殊情况处理-如果会计科目是“预收账款-其他”或“其他应付款-其他”，预制证分录描述字段置为空
		if ("2203009".equals(accountViewInfo.getNumber())) {
			//只有在收款核销中该科目的摘要需要添加内容
			/*
			 * 2019.11.07修改为不进行限制
			 */
			//if ("Eleasing_BizChage_ReceiptManagement".equals(templateNumber)) {
				infoClone.setRemark(rsMap.get("ACCOUNT_DETIAL2_H").toString()+"_"+rsMap.get("ACCOUNT_DETIAL1_H").toString());
			//}else{
			//	infoClone.setRemark("");
			//}
			infoClone.setAsstActTypeID1(rsMap.get("ACCOUNT_DETIAL2_H_ID").toString());
			infoClone.setAsstActTypeName1(rsMap.get("ACCOUNT_DETIAL2_H").toString());
			infoClone.setAsstActTypeID2("");
			infoClone.setAsstActTypeName2("");
		}else if("2241019".equals(accountViewInfo.getNumber())){
			//只有在收款核销中该科目的摘要需要添加内容
			if ("Eleasing_BizChage_ReceiptManagement".equals(templateNumber)) {
				//业务编号_待退款_银行&后4位
				infoClone.setRemark(rsMap.get("CONTRACT_NUMBER").toString()+"_待退款"+rsMap.get("ACCOUNT_DETIAL1_H").toString());
			}else if("Eleasing_BizChage_AdvanceManagement".equals(templateNumber)){
				//业务编号_待退款_银行&后4位
				String oldRemark = infoClone.getRemark();
				String bankInfo = oldRemark.substring(oldRemark.lastIndexOf("_"), oldRemark.length()-1);
				infoClone.setRemark(rsMap.get("CONTRACT_NUMBER").toString()+"_待退款"+bankInfo);
			}
			infoClone.setAsstActTypeID1(rsMap.get("ACCOUNT_DETIAL2_H_ID").toString());
			infoClone.setAsstActTypeName1(rsMap.get("ACCOUNT_DETIAL2_H").toString());
			infoClone.setAsstActTypeID2("");
			infoClone.setAsstActTypeName2("");
		}else if("2221001002004".equals(accountViewInfo.getNumber()) || "2221001002007".equals(accountViewInfo.getNumber())){//销项税科目描述特殊处理
			infoClone.setRemark(rsMap.get("DESCRIPTION_T").toString());
		}else if("1221008".equals(accountViewInfo.getNumber())){//进项认证摘要特殊处理
			infoClone.setRemark(rsMap.get("DESCRIPTION_T").toString());
		}
		return infoClone;
	}
	
	/**
	 * 创建BOTP关系
	 * @param ctx 
	 * @param sourceBillId
	 * @param voucherid
	 * @throws BOSException
	 * @throws SQLException 
	 * @throws UuidException 
	 */
	private void creatBotpRelation(Context ctx, String sourceBillId, IObjectPK voucherid) throws BOSException, UuidException, SQLException {
			//ID重构
			if (sourceBillId.contains("_")) {
				sourceBillId = sourceBillId.split("_")[0];
			}
			BOTRelationInfo botRelationInfo = new BOTRelationInfo();
			String currentUserID  = "";
			if (ctx != null) {
				currentUserID = ContextUtil.getCurrentUserInfo(ctx).getId().toString();
			}else{
				currentUserID = SysContext.getSysContext().getCurrentUserInfo().getId().toString();
			}
			botRelationInfo.setOperatorID(currentUserID);
			botRelationInfo.setDate(new Date());
			botRelationInfo.setSrcEntityID(BOSUuid.read(sourceBillId).getType().toString());
			botRelationInfo.setSrcObjectID(BOSUuid.read(sourceBillId).toString());
			botRelationInfo.setDestEntityID(BOSUuid.read(voucherid.toString()).getType().toString());
			botRelationInfo.setDestObjectID(voucherid.toString());
			if (ctx != null) {
				BOTRelationFactory.getLocalInstance(ctx).addnew(botRelationInfo);
			}else{
				BOTRelationFactory.getRemoteInstance().addnew(botRelationInfo);
			}
	}
	
	/**
	 * Obj转BigDecimal
	 * @param value Obj对象
	 * @return BigDecimal
	 */
	public BigDecimal getBigDecimal(Object value) {  
	        BigDecimal ret = null;  
	        if( value != null ) {  
	            if( value instanceof BigDecimal ) {  
	                ret = (BigDecimal) value;  
	            } else if( value instanceof String ) {  
	                ret = new BigDecimal( (String) value );  
	            } else if( value instanceof BigInteger ) {  
	                ret = new BigDecimal( (BigInteger) value );  
	            } else if( value instanceof Number ) {  
	                ret = new BigDecimal( ((Number)value).doubleValue() );  
	            } else {  
	                throw new ClassCastException("无法将对象 ["+value+"] 从"+value.getClass()+" 转换为 BigDecimal.");  
	            }  
	        }  
	        return ret;  
	    }  
}
