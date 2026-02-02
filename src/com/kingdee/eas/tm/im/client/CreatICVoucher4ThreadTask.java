package com.kingdee.eas.tm.im.client;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo;
import com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialInfo;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;

/**
 * 多线程生成收入确认预制凭证
 * @author weishengli
 * @date 2019-10-17
 * @description 收入确认预制凭证生成时间单线程在7min作用，使用多线程处理相关数据
 */
public class CreatICVoucher4ThreadTask implements ITask<ResultBean<String>, StringBuffer> {

	@Override
	public ResultBean<String> execute(StringBuffer rsStr, Map<String, Object> params) {
		/**
		 * 方案1
		 * ：直接在前端进行多线程处理，优化有限
		 */
		//上下文参数
		Context ctx = (Context) params.get("ctx");
		//错误信息承载
		StringBuffer errorMsg = new StringBuffer("");
		//数据信息
		String[] split = rsStr.toString().split("&");
		//数据处理
		if (split.length > 0) {
			String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(split[0],split[1],ctx);
			if (generateVoucherTemp.length() > 0) {
				errorMsg.append(generateVoucherTemp);
			}
		}
		//结果集
		ResultBean<String> resultBean = ResultBean.newInstance();
		resultBean.setData(errorMsg.toString());
		/**
		 * 方案2：在生成预制证的过程中进行线程控制，但是多线程竞争机制面对共享资源的情况下很难把控，暂时弃用此种方案
		 */
		//结果集
		//ResultBean<Map<String, Object>> resultBean = ResultBean.newInstance();
		/*try {
			//执行数据处理
			Map<String, Object> runData  = runData(rsMap,params);
			resultBean.setData(runData);
		} catch (Exception e) {
			e.printStackTrace();
		} */
		return resultBean;
	}
	
	/**
	 * 多线程处理数据
	 * @param rsMap
	 * @param params
	 * @throws SQLException 
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @throws ParseException 
	 */
	private Map<String, Object> runData(Map<String, Object> rsMap,Map<String, Object> params) throws EASBizException, BOSException, SQLException, ParseException{
		//返回结果集对象
		Map<String, Object> resultMap = new HashMap<String, Object>();
		//内容上下文对象
		Context ctx = (Context)params.get("ctx");
		//单据ID
		String billID  = (String)params.get("billID");
		//模板名称
		String templateNumber = params.get("templateNumber").toString();
		//源对象ID（用于创建BOTP关系）
		String sourceBillId = (String)params.get("sourceBillId");
		String sourceBillNumber = (String)params.get("sourceBillNumber");
		//错误信息记录
		StringBuffer errormsg = (StringBuffer)params.get("errormsg");
		//预制证对象
		ActProVoucherInfo actProVoucherInfo = (ActProVoucherInfo)params.get("actProVoucherInfo");
		//预制证配置映射对象
		PrefabricatedCertMappingInfo prefabricatedCertMappingInfo = (PrefabricatedCertMappingInfo)params.get("prefabricatedCertMappingInfo");
		//预制证配置映射对象分录
		PrefabricatedCertMappingRoleDetialInfo prefabricatedCertMappingRoleDetialInfo = (PrefabricatedCertMappingRoleDetialInfo)params.get("prefabricatedCertMappingRoleDetialInfo");
		//结果集对象
		List<Map<String, Object>> rsData4List= (List<Map<String, Object>>)params.get("rsData4List");
		//是否存在投放审批单标记
		boolean isExistPayComfirm = (Boolean)params.get("isExistPayComfirm");
		//是否配置业务类型
		boolean isConfigBizType =  (Boolean)params.get("isConfigBizType");
		//借贷方金额
		BigDecimal debitAmount = new BigDecimal("0.00");
		BigDecimal lendingAmount = new BigDecimal("0.00");
		/*
		 * 数据操作
		 */
		//如果预制证对象为空，则封装
		if (actProVoucherInfo == null && "".equals(sourceBillId)) {
			sourceBillId = rsMap.get("ID").toString();
			sourceBillNumber = rsMap.get("NUMBER").toString();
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
					return null; 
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
				return null; 
			}else{
				if (!tenBizTypeNumber.equals(tenBizTypeNumberByDb)) {
					//数据库返回的与配置的条件不一致，跳过此次
					return null; 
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
				return null; 
			}else{
				if (!"YWLX_1".equals(tenBizTypeNumberByDb) && !"YWLX_2".equals(tenBizTypeNumberByDb)) {
					//数据库返回的与配置的条件不一致，跳过此次
					return null; 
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
				return null; 
			}else{
				if (!costTypeNumberByDb.equals(costTypeNumber)) {
					//数据库返回的与配置的条件不一致，跳过此次
					return null; 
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
				return null; 
			}else{
				if (!payWayNumber.equals(payWayNumberByDb)) {
					//数据库返回的与配置的条件不一致，跳过此次
					return null; 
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
				return null; 
			}
		}else{
			if ("RENTED".equals(rsMap.get("IS_RENTEND").toString()) && description != null &&  !description.contains("起租") ) {
				return null; 
			}
		}
		//是否出表
		boolean isOutTable = prefabricatedCertMappingRoleDetialInfo.isIsOutTable();
		if (isOutTable) {
			//数据库返回的判断条件对应字段的值(为空或者未出表，则跳过)
			if ("".equals(rsMap.get("IS_OUTTABLE").toString()) || "UNOUTTABLE".equals(rsMap.get("IS_OUTTABLE").toString())) {
				return null; 
			}
		}else{
			if ("OUTTABLE".equals(rsMap.get("IS_OUTTABLE").toString()) && description != null &&  !description.contains("出表")) {
				return null; 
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
					return null; 
				}
			}else{
				if ("PAYED".equals(payMentIsPre) &&  description != null &&  !description.contains("预收")) {
					return null; 
				}
			}
		}else{
			//其他
			boolean isReady = prefabricatedCertMappingRoleDetialInfo.isIsReady();
			if (isReady) {
				//数据库返回的判断条件对应字段的值(为空或者非预收，则跳过)
				if ("".equals(rsMap.get("IS_PAYED").toString()) || "UNPAYED".equals(rsMap.get("IS_PAYED").toString())) {
					return null; 
				}
			}else{
				if ("PAYED".equals(rsMap.get("IS_PAYED").toString()) &&  !"忽略判断条件（出表、起租、预付）".equals(description)) {
					return null; 
				}
			}
		}
		//获取配置金额
		amount = new GenerateVoucherTempUtil().getBigDecimal(rsMap.get(prefabricatedCertMappingRoleDetialInfo.getFiledNumber()).toString());
		if (amount == null || amount.compareTo(BigDecimal.ZERO) == 0){
			return null; 
		}
		//借方分录---科目
		AccountViewInfo debitAcount = prefabricatedCertMappingRoleDetialInfo.getDebitEntry();
		if (debitAcount != null) {
			//科目"适配"
			ActProVoucherEntryInfo adaptAccount =new GenerateVoucherTempUtil().adaptAccount(ctx,templateNumber,errormsg,defaultSupplierInfo,debitAcount,actProVoucherEntryInfo,prefabricatedCertMappingRoleDetialInfo,billID,actProVoucherInfo.getCompany(),amount,rsMap,"debit",isHeadFlag);
			//添加借方分录
			actProVoucherInfo.getEntrys().add(adaptAccount);
			//借方金额累加
			debitAmount = debitAmount.add(amount.setScale(2,BigDecimal.ROUND_HALF_UP));
		}
		//贷方分录-科目
		AccountViewInfo lendingAccount = prefabricatedCertMappingRoleDetialInfo.getLendingEntry();
		if (lendingAccount != null) {
			//科目"适配"
			ActProVoucherEntryInfo adaptAccount = new GenerateVoucherTempUtil().adaptAccount(ctx,templateNumber,errormsg,defaultSupplierInfo,lendingAccount,actProVoucherEntryInfo,prefabricatedCertMappingRoleDetialInfo,billID,actProVoucherInfo.getCompany(),amount,rsMap,"lending",isHeadFlag);
			//添加贷方分录
			actProVoucherInfo.getEntrys().add(adaptAccount);
			//贷方金额累加
			lendingAmount = lendingAmount.add(amount.setScale(2,BigDecimal.ROUND_HALF_UP));
		}
		//返回数据填充
		resultMap.put("actProVoucherInfo", actProVoucherInfo);
		resultMap.put("isExistPayComfirm", isExistPayComfirm);
		resultMap.put("isConfigBizType", isConfigBizType);
		resultMap.put("debitAmount", debitAmount);
		resultMap.put("lendingAmount", lendingAmount);
		resultMap.put("sourceBillId", sourceBillId);
		resultMap.put("sourceBillNumber", sourceBillNumber);
		//返回
		return resultMap;
	}
}
