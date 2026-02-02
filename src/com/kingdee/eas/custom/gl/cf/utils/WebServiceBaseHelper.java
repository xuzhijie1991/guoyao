package com.kingdee.eas.custom.gl.cf.utils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.axis.AxisEngine;
import org.apache.axis.MessageContext;
import org.apache.axis.transport.http.HTTPConstants;
import org.apache.tools.ant.util.DateUtils;

import net.sf.json.JSONArray;
import net.sf.json.JSONException;
import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.bos.framework.IDynamicObject;
import com.kingdee.bos.metadata.IMetaDataLoader;
import com.kingdee.bos.metadata.MetaDataLoaderFactory;
import com.kingdee.bos.metadata.entity.EntityObjectInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.orm.ORMCoreException;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.webservice.WSConfig;
import com.kingdee.eas.base.param.ParamInfo;
import com.kingdee.eas.base.param.util.ParamManager;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.IGeneralAsstActType;
import com.kingdee.eas.basedata.master.auxacct.IGeneralAsstActTypeGroup;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.ICompanyOrgUnit;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogCollection;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory;
import com.kingdee.eas.custom.commonutil.basedata.ICommonLog;
import com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleFactory;
import com.kingdee.eas.custom.commonutil.basedata.WSIPVisitScheduleInfo;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.cf.ExpenseKindEnum;
import com.kingdee.eas.custom.gl.cf.PaymentCAPEntryInfo;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksCollection;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksEntry;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksEntryFactory;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksEntryInfo;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksFactory;
import com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksInfo;
import com.kingdee.eas.custom.gl.cf.basedata.IEleasingCodeBizPks;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindInfo;
import com.kingdee.eas.custom.util.SysSupplierUtil;
import com.kingdee.util.DateTimeUtils;
import com.kingdee.util.IllegalConversionException;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.util.enums.EnumUtils;
import com.kingdee.util.enums.StringEnum;

public abstract class WebServiceBaseHelper {
	
	public int DIFF_SECONDS = 4000;
	private SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMM");
	public abstract Map<String, String> getRequiredFieldMap();
	/**
	 * 初始化json字符串
	 * 1：校验eleasingCode是否存在成功的记录
	 * 2：json字符串格式是否准确
	 * 3：校验json参数的必填
	 * @param ctx
	 * @param eleasingCode
	 * @param jsonStr
	 * @return
	 * @throws EASBizException
	 * @throws BOSException
	 */
	public JSONObject initJsonStr(Context ctx, String eleasingCode,
			String jsonStr) throws EASBizException, BOSException {
		Object loginType = ctx.get("LOGIN_TYPE");
		if (loginType != null && !"GUI".equals(loginType.toString())) {
			checkMulCalls(ctx);
			checkRomoteLocate(ctx);
			isExistEleasingCode(ctx, eleasingCode);
		}
		
		JSONObject formObj = null;
		formObj = parseJson2Object(jsonStr);
		checkParams(formObj);
		return formObj;
	}
	
	private void checkMulCalls(Context ctx) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
//		DIFF_SECONDS	接口调用间隔时间	1500	是		2023-07-13	administrator
		ParamInfo paramInfo = ParamManager.getParamByNumber(ctx, "DIFF_SECONDS");
		if (paramInfo != null) {
			this.DIFF_SECONDS = Integer.valueOf(paramInfo.getDefaultValue());
		}
		CommonUtilFacadeFactory.getLocalInstance(ctx).checkMulCalls(this.DIFF_SECONDS);
	}
	
	private void checkRomoteLocate(Context ctx) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		CommonUtilFacadeFactory.getLocalInstance(ctx).checkRomoteLocate();
	}
	
	public JSONArray initBatchJsonStr(Context ctx, String eleasingCode,
			String jsonStr) throws EASBizException, BOSException, JSONException {
		System.out.println("eleasingCode_______________" + eleasingCode);
		Object loginType = ctx.get("LOGIN_TYPE");
		if (loginType != null && !"GUI".equals(loginType.toString())) {
			checkMulCalls(ctx);
			checkRomoteLocate(ctx);
			isExistEleasingCode(ctx, eleasingCode);
		}
		JSONArray formArr = null;
		formArr = parseJson2ObjectArr(jsonStr);
		checkParamsArr(formArr);
		return formArr;
	}
	
	public String getCurrentTimeStamp(Context ctx) throws BOSException{
		return CommonUtilFacadeFactory.getLocalInstance(ctx).getCurrentTimeStamp();
	}
	
	/**
	 * json字符串格式是否准确
	 * @param jsonStr
	 * @return
	 * @throws EASBizException
	 */
	public  JSONObject parseJson2Object(String jsonStr) throws EASBizException{
		JSONObject formObj = null;
		try {
			formObj = JSONObject.fromObject(jsonStr);
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("","传入参数格式不正确，无法解析！"));
		}
		if(null == formObj){
			throw new EASBizException(new NumericExceptionSubItem("", "传入参数格式不正确，无法解析！"));
		}
		return formObj;
	}
	
	public  JSONArray parseJson2ObjectArr(String jsonStr) throws EASBizException{
		JSONArray array = null;
		try {
			array = JSONArray.fromObject(jsonStr.trim());
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("","传入参数格式[数组格式]不正确，无法解析！"));
		}
		if(null == array){
			throw new EASBizException(new NumericExceptionSubItem("", "传入参数格式[数组格式]不正确，无法解析！"));
		}
		return array;
	}
	
	/**
	 * 校验eleasingCode是否存在成功的记录
	 * @param ctx
	 * @param eleasingCode
	 * @throws BOSException
	 * @throws EASBizException
	 */
	public  void isExistEleasingCode(Context ctx, String eleasingCode) throws BOSException, EASBizException{
		ICommonLog commonLog = CommonLogFactory.getLocalInstance(ctx);
		CommonLogCollection commonLogCollection = commonLog.getCommonLogCollection("where eleasingCode = '"+ eleasingCode + "' and status = '10'");
		if (commonLogCollection != null && commonLogCollection.size() > 0) {
			throw new EASBizException(new NumericExceptionSubItem("", "eleasingCode已存在，请重新生成唯一码再推送。"));
		}
	}
	/**
	 * 校验json参数的必填
	 * @param jsonObj
	 * @throws BOSException
	 * @throws EASBizException
	 */
	public  void checkParams(JSONObject jsonObj) throws BOSException, EASBizException{
		Map<String, String> requiredFieldMap = getRequiredFieldMap();
		if (requiredFieldMap == null || requiredFieldMap.isEmpty()) {
			throw new EASBizException(new NumericExceptionSubItem("", "联系管理员配置接口报文的必填字段项。"));
		}
		for (Map.Entry<String, String> entry : requiredFieldMap.entrySet()){
			String key = entry.getKey();
			String value = entry.getValue();
			String[] keySplit = key.split("_");
			if (keySplit.length > 1) {
				//分录
				String entrysStr = jsonObj.getString(getEntryName());
				JSONArray objectArr = parseJson2ObjectArr(entrysStr);

				for (int i = 0; i < objectArr.size(); i++) {
					JSONObject jsonObjTemp = (JSONObject)objectArr.get(i);
					if (jsonObjTemp.get(keySplit[1]) == null || StringUtils.isEmpty(jsonObjTemp.get(keySplit[1]).toString().trim())) {
						throw new EASBizException(new NumericExceptionSubItem("", keySplit[1] + "(" + value + ")不能为空。"));
					}
				}
			} else {
				if (jsonObj.get(key) == null || StringUtils.isEmpty(jsonObj.get(key).toString().trim())) {
					throw new EASBizException(new NumericExceptionSubItem("", key + "(" + value + ")不能为空。"));
				}
			}
			
        }
	}
	
	public  void checkParamsArr(JSONArray jsonArr) throws BOSException, EASBizException, JSONException{
		for (int i = 0; i < jsonArr.size(); i++) {
			JSONObject jsonObj = (JSONObject)jsonArr.get(i);
			checkParams(jsonObj);
		}
	}
	
	/**
	 * 字符串的true和false转义成是否
	 * @param value
	 * @return
	 * @throws EASBizException 
	 */
	public  YesOrNoEnum getYesOrNoEnum(Context ctx, String value) throws EASBizException{
		if (StringUtils.isEmpty(value)) {
			return null;
		}
		String valueUp = value.toUpperCase();
		if ("TRUE".equals(valueUp) || "FALSE".equals(valueUp)) {
			boolean bv = Boolean.valueOf(valueUp);
			if (bv) {
				return YesOrNoEnum.YES;
			} else {
				return YesOrNoEnum.NO;
			}
		}
		throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + value + "]数据错误，只能为true/false"));
	}
	
	public  IObjectCollection getCollectionByNumber(Context ctx, Object data,
			BOSObjectType bosType) throws BOSException {
		IDynamicObject loader = null;
		if (ctx == null) {
			loader = DynamicObjectFactory.getRemoteInstance();
		} else {
			loader = DynamicObjectFactory.getLocalInstance(ctx);
		}
		IObjectCollection col = loader.getCollection(
				bosType,
				"select * where number ='" + data + "'");
		return col;
	}
	
	public  IObjectCollection getCollectionByName(Context ctx, Object data,
			BOSObjectType bosType) throws BOSException {
		IObjectCollection col = DynamicObjectFactory.getLocalInstance(ctx).getCollection(
				bosType,
				"select * where name ='" + data + "'");
		return col;
	}
	
	public  IObjectCollection getCollectionByCustomerField(Context ctx, String field, Object data,
			BOSObjectType bosType) throws BOSException {
		IObjectCollection col = DynamicObjectFactory.getLocalInstance(ctx).getCollection(
				bosType,
				"select * where " + field + " = '" + data + "'");
		return col;
	}
	
	public  IObjectValue getOnlyObjectByCustomField(Context ctx, String field, Object data, BOSObjectType bosType) throws EASBizException, BOSException{
		if (data == null || StringUtils.isEmpty(field)) {
			return null;
		}
		EntityObjectInfo entity = MetaDataLoaderFactory.getLocalMetaDataLoader(ctx).getEntity(bosType);
		String entityName = entity.getAlias();
		IObjectCollection collection = getCollectionByCustomerField(ctx, field, data, bosType);
		if (collection != null && collection.size() > 1) {
			throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + data + "]在金蝶系统" + entityName + "存在多个，请联系管理员处理"));
		}
		IObjectValue objectValue = collection.getObject(0);
		if (objectValue == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + data + "]在金蝶系统" + entityName + "未匹配到对应的数据，请联系管理员处理"));
		}
		return objectValue;
	}
	
	
	public  IObjectValue getOnlyObjectByName(Context ctx, Object data, BOSObjectType bosType) throws EASBizException, BOSException{
		if (data == null) {
			return null;
		}
		EntityObjectInfo entity = MetaDataLoaderFactory.getLocalMetaDataLoader(ctx).getEntity(bosType);
		String entityName = entity.getAlias();
		IObjectCollection collection = getCollectionByName(ctx, data, bosType);
		if (collection != null && collection.size() > 1) {
			throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + data + "]在金蝶系统" + entityName + "存在多个，请联系管理员处理"));
		}
		IObjectValue objectValue = collection.getObject(0);
		if (objectValue == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + data + "]在金蝶系统" + entityName + "未匹配到对应的数据，请联系管理员处理"));
		}
		return objectValue;
	}
	
	public  IObjectValue getOnlyObjectByNumber(Context ctx, Object data, BOSObjectType bosType) throws EASBizException, BOSException{
		if (data == null) {
			return null;
		}
		IMetaDataLoader loader = null;
		if (ctx == null) {
			loader = MetaDataLoaderFactory.getRemoteMetaDataLoader();
		} else {
			loader = MetaDataLoaderFactory.getLocalMetaDataLoader(ctx);
		}
		
		EntityObjectInfo entity = loader.getEntity(bosType);
		String entityName = entity.getAlias();
		IObjectCollection collection = getCollectionByNumber(ctx, data, bosType);
		if (collection != null && collection.size() > 1) {
			throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + data + "]在金蝶系统" + entityName + "存在多个，请联系管理员处理"));
		}
		IObjectValue objectValue = collection.getObject(0);
		if (objectValue == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + data + "]在金蝶系统" + entityName + "未匹配到对应的数据，请联系管理员处理"));
		}
		return objectValue;
	}
	
	public  BigDecimal getBigDecimalValueByData(Context ctx, Object data) throws EASBizException{
		if ((data == null) || (data.toString().trim().length() == 0)) {
			return new BigDecimal("0");
		}
		BigDecimal value = null;
		try {
			value = TypeConversionUtils.objToBigDecimal(data);
		} catch (IllegalConversionException e) {
			throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + data + "]转换出错"));
		}
		return value;
	}
	
	
	public  com.kingdee.util.enums.Enum getStringEnum(Class enumClass, String alias) throws EASBizException{
		if (enumClass == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "枚举Class不能为空，请联系管理员处理"));
		}
		if (StringUtils.isEmpty(alias)) {
			return null;
		}
		List list = EnumUtils.getEnumList(enumClass);
		for (Iterator it = list.iterator(); it.hasNext();) {
			StringEnum _enum = (StringEnum) it.next();
			if (_enum.getAlias().equals(alias)) {
				return _enum;
			}
		}
		throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + alias + "]无法匹配到对应的枚举值，可选项为：" + Arrays.toString(EnumUtils.getEnumAliases(enumClass))));
	}
	
	public  Date getDateValueByData(Context ctx, Object data) throws BOSException, EASBizException {
		if ((data == null) || (data.toString().trim().length() == 0)) {
			return null;
		}
		Date date = null;
		try {
			date = TypeConversionUtils.objToUtilDate(data);
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("", "报文内容[" + data + "]日期转换错误！请检查日期输入是否正确(格式yyyy-MM-dd)！"));
		}

		return date;
	}
	
	public  int getIntValueByData(Context ctx, Object data) throws BOSException {
		if ((data == null) || (data.toString().trim().length() == 0)) {
			return 0;
		}
		int value;
		try {
			value = TypeConversionUtils.objToInt(data);
		} catch (Exception e) {
			throw new BOSException(data + " 数值转换出错！");
		}
		return value;
	}
	
	public PeriodInfo parseObject2Period(Context ctx, Object data) throws EASBizException, BOSException{
		PeriodInfo periodInfo = new PeriodInfo();
		Date date = getDateValueByData(ctx, data);
		String periodNum = sdf1.format(date);
		periodInfo = (PeriodInfo) getCollectionByNumber(ctx, periodNum, periodInfo.getBOSType()).getObject(0);
		return periodInfo;
	}
	
	public String getEntryName(){
		return "entrys";
	}
	
	public void checkSupplier4TK(Context ctx, JSONObject jsonObj) throws EASBizException{
		String bankName = jsonObj.getString("bank");
		if (!StringUtils.isEmpty(bankName)) {
			//提款银行名字不为空
			dealWithSupplierByName(ctx, bankName);
		}
	}
	
	public void checkSupplier4FK(Context ctx, JSONObject jsonObj) throws EASBizException{
		String expenseKindStr = jsonObj.getString("expenseKind");
		ExpenseKindEnum expenseKind = (ExpenseKindEnum) getStringEnum(
				ExpenseKindEnum.class, expenseKindStr);
		if (expenseKind.equals(ExpenseKindEnum.ONE)) {
			//一次性
			String entrysStr = jsonObj.getString(getEntryName());
			JSONArray objectArr = parseJson2ObjectArr(entrysStr);

			for (int i = 0; i < objectArr.size(); i++) {
				JSONObject jsonObjTemp = (JSONObject)objectArr.get(i);
				String payObj = jsonObjTemp.getString("payObj");
				if (!StringUtils.isEmpty(payObj)) {
					//支付对象名字不为空
					dealWithSupplierByName(ctx, payObj);
				} else {
					//支付对象为空
//					jsonObjTemp.put("payObj", "");
				}
			}
		}
	}
	public void checkSupplier4FT(Context ctx, JSONObject jsonObj) throws EASBizException{
		String bankName = jsonObj.getString("bank");
		if (!StringUtils.isEmpty(bankName)) {
			//提款银行名字不为空
			dealWithSupplierByName(ctx, bankName);
		}
	}
	
	private void dealWithSupplierByName(Context ctx, String name){
		new SysSupplierUtil().dealWithSupplier(ctx, "", name, "03", "BB01", "GKZL", 1, 0, "where name = '" + name + "'", "");
	}
	
	public void checkContractNum(Context ctx, JSONObject jsonObj) throws EASBizException, BOSException{
		String contractNum = jsonObj.getString("contractNum");
		dealWithContractNum(ctx, "005" , contractNum);
		
		if (jsonObj.containsKey("loanKind")) {
			String loanKindNum = jsonObj.getString("loanKind");
			if (!StringUtils.isEmpty(loanKindNum)) {
				//如果借款品种不为空，并且是股东借款，将提款编号同步到项目核算项目  2025-07-07
				LoanKindInfo loanKind = new LoanKindInfo();
				loanKind = (LoanKindInfo) getOnlyObjectByNumber(ctx, loanKindNum, loanKind.getBOSType());
				if ("股东借款".equals(loanKind.getName())) {
					dealWithContractNum(ctx, "001" , contractNum);
				}
			}
		}
	}
	public void dealWithContractNum(Context ctx, String type, String contractNum){
		try {
			IGeneralAsstActType localInstance = null;
			if (ctx == null) {
				 localInstance = GeneralAsstActTypeFactory.getRemoteInstance();
			} else {
				 localInstance = GeneralAsstActTypeFactory.getLocalInstance(ctx);
			}
			
			
			GeneralAsstActTypeCollection asstActTypeCollection = localInstance.getGeneralAsstActTypeCollection("where number = '" + contractNum + "' and group.number = '" + type +"'");
			if (asstActTypeCollection == null || asstActTypeCollection.size() == 0) {
				//新增
				createGeneralAsstActType(ctx, type, contractNum);
			}
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}
	
	public void createGeneralAsstActType(Context ctx, String type, String name) {
		GeneralAsstActTypeGroupInfo groupInfo;
		CompanyOrgUnitInfo company;
		
		try {
			IGeneralAsstActTypeGroup igg = null;
			ICompanyOrgUnit ic = null;
			IGeneralAsstActType iga = null;
			if (ctx == null) {
				igg = GeneralAsstActTypeGroupFactory.getRemoteInstance();
				ic = CompanyOrgUnitFactory.getRemoteInstance();
				iga = GeneralAsstActTypeFactory.getRemoteInstance();
			} else {
				igg = GeneralAsstActTypeGroupFactory.getLocalInstance(ctx);
				ic = CompanyOrgUnitFactory.getLocalInstance(ctx);
				iga = GeneralAsstActTypeFactory.getLocalInstance(ctx);
			}
			
			//TODO	自定义核算项目类别   暂时使用项目，待添加供应商自定义核算类别后更换
			groupInfo = igg.getGeneralAsstActTypeGroupInfo("where number = '" + type + "'");
			company = ic.getCompanyOrgUnitInfo("where number = 'GKZL'");
			GeneralAsstActTypeInfo typeInfo = new GeneralAsstActTypeInfo();
			typeInfo.setGroup(groupInfo);
			typeInfo.setIsEnabled(true);
			typeInfo.setIsLeaf(true);
			typeInfo.setLevel(1);
			typeInfo.setCreatorCompany(company);
			typeInfo.setName(name);
			typeInfo.setNumber(name);
			iga.save(typeInfo);
		} catch (EASBizException e) {
			e.printStackTrace();
		} catch (BOSException e) {
			e.printStackTrace();
		}
	}
	
	public void bindEleasingCodeAndBizPk(Context ctx, String eleasingCode, IObjectPK pk){
		try {
			IEleasingCodeBizPks localInstance = EleasingCodeBizPksFactory.getLocalInstance(ctx);
			EleasingCodeBizPksCollection pksCollection = localInstance.getEleasingCodeBizPksCollection("where eleasingCode = '" + eleasingCode + "'");
			EleasingCodeBizPksInfo billInfo = null;
			boolean isExist = pksCollection != null && pksCollection.size() > 0;
			EleasingCodeBizPksEntryInfo entryInfo = new EleasingCodeBizPksEntryInfo();
			entryInfo.setBizPk(pk.toString());
			if (isExist) {
				billInfo = pksCollection.get(0);
				entryInfo.setParent(billInfo);
				EleasingCodeBizPksEntryFactory.getLocalInstance(ctx).save(entryInfo);
			} else {
				billInfo = new EleasingCodeBizPksInfo();
				billInfo.setBizDate(new Date());
				billInfo.put("prefix", "GLB");
				String num = CommonUtilFacadeFactory.getLocalInstance(ctx).getCustomNum(billInfo, 6);
				billInfo.setNumber(num);
				billInfo.setEleasingCode(eleasingCode);
				billInfo.getEntrys().add(entryInfo);
				localInstance.save(billInfo);
			}
		} catch (EASBizException e) {
			System.out.println("bindEleasingCodeAndBizPk异常，eleasingCode：" + eleasingCode);
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			System.out.println("bindEleasingCodeAndBizPk异常，eleasingCode：" + eleasingCode);
			e.printStackTrace();
		} catch (ORMCoreException e) {
			// TODO Auto-generated catch block
			System.out.println("bindEleasingCodeAndBizPk异常，eleasingCode：" + eleasingCode);
			e.printStackTrace();
		}
	}
	
	public void bindEleasingCodeAndBizPks(Context ctx, String eleasingCode, IObjectPK[] pks){
		if (pks == null) {
			System.out.println("pks为空——————————————————————————————————————————————");
			return;
		}
		for (int i = 0; i < pks.length; i ++) {
			bindEleasingCodeAndBizPk(ctx, eleasingCode, pks[i]);
		}
	}
	
	public PeriodInfo getPeriod(Context ctx, String keyField, JSONObject jsonObj) throws EASBizException, BOSException{
		String dateStr = jsonObj.getString(keyField);
		PeriodInfo periodInfo = parseObject2Period(ctx, dateStr);
		return periodInfo;
	}
}
