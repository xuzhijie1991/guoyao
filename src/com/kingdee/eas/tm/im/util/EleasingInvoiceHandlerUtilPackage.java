package com.kingdee.eas.tm.im.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ContextUtils;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.orm.ORMCoreException;
import com.kingdee.eas.basedata.assistant.CurrencyCollection;
import com.kingdee.eas.basedata.assistant.CurrencyFactory;
import com.kingdee.eas.basedata.assistant.MeasureUnitCollection;
import com.kingdee.eas.basedata.assistant.MeasureUnitFactory;
import com.kingdee.eas.basedata.assistant.MeasureUnitInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerCollection;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.BizTypeInfo;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.IncomeLogFactory;
import com.kingdee.eas.custom.bills.TaxRateCollection;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.custom.bills.TaxRateInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.util.BillNumberUtil;
import com.kingdee.eas.custom.bizinterface.util.JsonCacheUtil;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.IntefaceStatusEnum;
import com.kingdee.eas.custom.businessbills.InvoiceTypeEnum;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.eas.custom.businessbills.ReceiptTypeEnum;
import com.kingdee.eas.custom.businessbills.RefFeeTypeUtil;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacadeFactory;
import com.kingdee.eas.custom.gl.dei.util.DeiUtil;
import com.kingdee.eas.custom.util.RedisUtil;
import com.kingdee.eas.tm.im.IMakeInvoiceReq;
import com.kingdee.eas.tm.im.MakeInvoiceReqEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceReqEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqFactory;
import com.kingdee.eas.tm.im.MakeInvoiceReqInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqSrcSystem;
import com.kingdee.eas.tm.im.MakeInvoiceReqStatusEnum;
import com.kingdee.eas.tm.im.TaxClassificationCodeInfo;
import com.kingdee.eas.tm.im.TaxSeparationEntryInfo;
import com.kingdee.eas.tm.im.TaxSeparationInfo;
import com.kingdee.eas.tm.im.TaxSeparationStatusEnum;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.util.StringUtils;

/**
 * 开票内容封装器-新版本开票兼容改造
 * @author weishengli
 * @date 2020-10-21
 */
public class EleasingInvoiceHandlerUtilPackage {
	
	/**
	 * 日志对象
	 */
	private static Logger logger = Logger.getLogger("com.kingdee.eas.tm.im.util.EleasingInvoiceHandlerUtilPackage");
	/****************************************PART 1 封装相关业务数据（开票申请单、收据打印单、数据映射）********************START******************************/		
	/**
	 * 封装开票申请单-旧
	 * @param ctx 内容对象
	 * @param dataJson 封装内容（JSON字符串）
	 * @param errorMsg 
	 * @param alongErrorMsg 
	 * @return	开票申请单
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	public static TaxSeparationInfo packageTaxSeparation(Context ctx, JSONObject dataJson, StringBuffer errorMsg, StringBuffer alongErrorMsg) throws BOSException, EASBizException {
		//数据承载对象
		TaxSeparationInfo taxSeparationInfo = new TaxSeparationInfo();
		//封装开票申请单单头数据
		taxSeparationInfo = packageTaxSeparationHead(ctx, dataJson, errorMsg,alongErrorMsg,taxSeparationInfo);
		//封装开票申请单分录数据
		TaxSeparationEntryInfo tsei = packageTaxSeparationEntry(ctx,dataJson, errorMsg,alongErrorMsg);
		//添加分录
		taxSeparationInfo.getEntries().add(tsei);
		return taxSeparationInfo;
	}
	
	/**
	 * 封装开票申请单-新
	 * @param ctx 内容对象
	 * @param dataJson 封装内容（JSON字符串）
	 * @param errorMsg 
	 * @param alongErrorMsg 
	 * @return	开票申请单
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	public static MakeInvoiceReqInfo packageMakeInvoiceReq(Context ctx, String bizSysNo, JSONObject dataJson, StringBuffer errorMsg, StringBuffer alongErrorMsg) throws EASBizException, BOSException {
		//数据承载对象
		MakeInvoiceReqInfo makeInvoiceReqInfo = new MakeInvoiceReqInfo();
		//封装开票申请单单头数据
		makeInvoiceReqInfo = packageMakeInvoiceReqHead(ctx, bizSysNo, dataJson, errorMsg,alongErrorMsg,makeInvoiceReqInfo);
		//封装开票申请单分录数据
		MakeInvoiceReqEntryInfo mirei = packageMakeInvoiceReqEntry(ctx,dataJson, errorMsg,alongErrorMsg);
		//添加分录
		makeInvoiceReqInfo.getEntries().add(mirei);
		return makeInvoiceReqInfo;
	}

	/**
	 * 封装开票申请单单头数据-旧
	 * @param ctx 上下文对象
	 * @param dataJson	数据JSON	
	 * @param errorMsg	 错误信息
	 * @param alongErrorMsg 单条错误信息
	 * @param taxSeparationInfo	开票申请单
	 * @return
	 * @throws BOSException
	 * @throws EASBizException 
	 */
	public static TaxSeparationInfo packageTaxSeparationHead(Context ctx, JSONObject dataJson,StringBuffer errorMsg, StringBuffer alongErrorMsg, TaxSeparationInfo taxSeparationInfo) throws BOSException, EASBizException {
		/*
		 * 基本内容填充
		 */
		//公司·强校验
		String companyNumber = dataJson.getString("company");
		CompanyOrgUnitCollection coufCollection = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection("where name = '"+companyNumber+"'");
		if(coufCollection.size() > 0){
			taxSeparationInfo.setCompany(coufCollection.get(0));
		}else{
			alongErrorMsg.append("[所传公司："+companyNumber+" 在EAS系统中未找到]");
			errorMsg.append("[接口开票任务："+dataJson.getString("bizID")+"，所传公司："+companyNumber+" 在EAS系统中未找到。]");
		}
		//客户·强校验
		String customerName = dataJson.getString("customer");
		CustomerCollection customerCollection = CustomerFactory.getLocalInstance(ctx).getCustomerCollection("where name like '%"+customerName+"%'");
		if(customerCollection.size() > 0){
			//如果开电票，则客户字段内容不赋值，避免开电票的时候由于客户字段为空下推不了开票单2020-05-12
			if(!"VATOEI".equals(dataJson.getString("invoiceType"))){
				taxSeparationInfo.setCustomer(customerCollection.get(0));
			}
		}else{
			//alongErrorMsg.append("[所传客户： "+customerName+" 在EAS系统中未找到。]");
			//errorMsg.append("[接口开票任务："+dataJson.getString("bizID")+"，所传客户： "+customerName+" 在EAS系统中未找到。]");
		}
		//往来类型：必须校验·2020.01.06
		AsstActTypeInfo asstActTypeInfo = AsstActTypeFactory.getLocalInstance(ctx).getAsstActTypeInfo(new ObjectUuidPK("YW3xsAEJEADgAAUWwKgTB0c4VZA="));
		taxSeparationInfo.setAsstActType(asstActTypeInfo);
		//来源系统
		taxSeparationInfo.setSourceSys("Eleasing接口导入");
		//状态（直接变为已处理，还是手动去调用Action？）·暂时直接为未处理
		taxSeparationInfo.setStatus(TaxSeparationStatusEnum.untreated);
		//业务日期
		taxSeparationInfo.setBizDate(new Date());
		//编码
		taxSeparationInfo.setNumber(BillNumberUtil.getNewNumber(ctx, taxSeparationInfo));
		//CU
		taxSeparationInfo.setCU(SysContext.getSysContext().getCurrentCtrlUnit());
		/*
		 * 参数内容填充
		 */
		String currencyName = dataJson.getString("currency");
		CurrencyCollection currencyCollection = CurrencyFactory.getLocalInstance(ctx).getCurrencyCollection("where isoCode = '"+currencyName+"'");
		//币别
		if(currencyCollection.size() > 0){
			taxSeparationInfo.setCurrency(currencyCollection.get(0));
		}else{
			alongErrorMsg.append("[所传币别："+currencyName+"在EAS系统中未找到。]");
			errorMsg.append("[接口所传币别："+currencyName+"在EAS系统中未找到。]");
		}
		//是否已价税分离（默认均为是）
		taxSeparationInfo.setIsTaxSeparation(true);
		//收票企业名称
		taxSeparationInfo.setRecOrgName(dataJson.getString("recOrgName"));
		//税号
		taxSeparationInfo.setTaxNumber(dataJson.getString("taxNumber").replaceAll("\\s*", "").replace("/", "").replace("\\\\", ""));
		//地址及电话(去掉空格)-2020-05-12
		taxSeparationInfo.setAddress(dataJson.getString("address").replace("/", "").replace("\\\\", "")+dataJson.getString("telNumber").replace("/", "").replace("\\\\", ""));
		//银行账户(去掉空格)-2020-05-12
		taxSeparationInfo.setBankAccount(dataJson.getString("bankAmount").replaceAll("\\s*", "").replace("/", "").replace("\\\\", "")+dataJson.getString("bankNumber").replaceAll("\\s*", "").replace("/", "").replace("\\\\", ""));
		//描述（本金、利息、金额）·开票备注
		taxSeparationInfo.setDescription(dataJson.getString("InvoiceDescripiton"));
		//发票类型
		taxSeparationInfo.put("invoiceTypeName",EleasingInvoiceHandlerUtilDataDic.getInvoiceTypeString(dataJson.getString("invoiceType")));
		return taxSeparationInfo;
	}
	
	/**
	 * 封装开票申请单单头数据-新
	 * @param ctx 上下文对象
	 * @param dataJson	数据JSON	
	 * @param errorMsg	 错误信息
	 * @param alongErrorMsg 单条错误信息
	 * @param taxSeparationInfo	开票申请单
	 * @return
	 * @throws BOSException
	 * @throws EASBizException 
	 */
	public static MakeInvoiceReqInfo packageMakeInvoiceReqHead(Context ctx, String bizSysNo, JSONObject dataJson,StringBuffer errorMsg, StringBuffer alongErrorMsg, MakeInvoiceReqInfo makeInvoiceReqInfo) throws BOSException, EASBizException {
		/*
		 * 基本内容填充
		 */
		//开票任务ID
		makeInvoiceReqInfo.put("oldEleasingInvoiceId",dataJson.getString("bizID"));
		//开票任务ID
		makeInvoiceReqInfo.put("oldEleasingInvoiceType",dataJson.getString("bizTypeNumber"));
		//公司·强校验
		String companyNumber = dataJson.getString("company");
		CompanyOrgUnitCollection coufCollection = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection("where name = '"+companyNumber+"'");
		if(coufCollection.size() > 0){
			makeInvoiceReqInfo.setCompany(coufCollection.get(0));  //√
		}else{
			alongErrorMsg.append("[所传公司："+companyNumber+" 在EAS系统中未找到]");
			errorMsg.append("[接口开票任务："+dataJson.getString("bizID")+"，所传公司："+companyNumber+" 在EAS系统中未找到。]");
		}
		//往来类型：默认-客户
		AsstActTypeInfo asstActTypeInfo = AsstActTypeFactory.getLocalInstance(ctx).getAsstActTypeInfo(new ObjectUuidPK("YW3xsAEJEADgAAUWwKgTB0c4VZA="));
		makeInvoiceReqInfo.setAsstActType(asstActTypeInfo);
		//往来户-客户·强校验
		String customerName = dataJson.getString("customer");
		CustomerCollection customerCollection = CustomerFactory.getLocalInstance(ctx).getCustomerCollection("where name like '%"+customerName+"%'");
		if(customerCollection.size() > 0){
			//如果开电票，则客户字段内容不赋值，避免开电票的时候由于客户字段为空下推不了开票单2020-05-12
			//if(!"VATOEI".equals(dataJson.getString("invoiceType"))){
				//往来户ID
				makeInvoiceReqInfo.setAsstActID(customerCollection.get(0).getId().toString());
				//往来户名称
				makeInvoiceReqInfo.setAsstActName(customerCollection.get(0).getName());
				//往来户编码
				makeInvoiceReqInfo.setAsstActNumber(customerCollection.get(0).getNumber());
			//}
		}
		//来源系统
		makeInvoiceReqInfo.setSrcSystem(MakeInvoiceReqSrcSystem.DOWNLOAD);//接口导入-4
		//来源功能
//		makeInvoiceReqInfo.setSourceFunction("Eleasing接口同步");//Eleasing接口同步
		makeInvoiceReqInfo.setSourceFunction(bizSysNo);//Eleasing接口同步
		//开票备注
		makeInvoiceReqInfo.setAbstractName(dataJson.getString("produceName"));
		//状态-已保存（提交、审核）
		makeInvoiceReqInfo.setStatus(MakeInvoiceReqStatusEnum.AUDITED);
		//业务日期
		makeInvoiceReqInfo.setBizDate(new Date());
		//编码
		makeInvoiceReqInfo.setNumber(BillNumberUtil.getNewNumber(ctx, makeInvoiceReqInfo));
		//CU
		makeInvoiceReqInfo.setCU(SysContext.getSysContext().getCurrentCtrlUnit());
		/*
		 * 参数内容填充
		 */
		String currencyName = dataJson.getString("currency");
		CurrencyCollection currencyCollection = CurrencyFactory.getLocalInstance(ctx).getCurrencyCollection("where isoCode = '"+currencyName+"'");
		//币别
		if(currencyCollection.size() > 0){
			makeInvoiceReqInfo.setCurrency(currencyCollection.get(0));
		}else{
			alongErrorMsg.append("[所传币别："+currencyName+"在EAS系统中未找到。]");
			errorMsg.append("[接口所传币别："+currencyName+"在EAS系统中未找到。]");
		}
		//是否已价税分离（默认均为是）
		makeInvoiceReqInfo.setIsMakeInvoiceReq(true);
		//是否含税（默认为是）
		makeInvoiceReqInfo.setIsInTax(true);
		//汇率-默认为1
		makeInvoiceReqInfo.setExchangeRate(new BigDecimal("1.00"));
		//价税合计
		BigDecimal amount = new BigDecimal(dataJson.getString("amount"));
		makeInvoiceReqInfo.setPriceIncludingTax(amount);
		makeInvoiceReqInfo.setPriceIncludingTaxLocal(amount);
		//是否已生成开票单-否
		makeInvoiceReqInfo.setIsMakeInoviced(false);
		//是否已开发票-否
		makeInvoiceReqInfo.setIsInvoiced(false);
		//收票企业名称
		makeInvoiceReqInfo.setRecBillComName(dataJson.getString("recOrgName"));
		//税号
		makeInvoiceReqInfo.setTaxNumber(dataJson.getString("taxNumber").replaceAll("\\s*", "").replace("/", "").replace("\\\\", ""));
		//地址及电话(去掉空格)-2020-05-12
		makeInvoiceReqInfo.setAddress(dataJson.getString("address").replace("/", "").replace("\\\\", "")+dataJson.getString("telNumber").replace("/", "").replace("\\\\", ""));
		//银行账户(去掉空格)-2020-05-12
		makeInvoiceReqInfo.setBankAccount(dataJson.getString("bankAmount").replaceAll("\\s*", "").replace("/", "").replace("\\\\", "")+dataJson.getString("bankNumber").replaceAll("\\s*", "").replace("/", "").replace("\\\\", ""));
		
		
		/**
		 * 2023-09-19 对接数电票
		 */
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");  
//		makeInvoiceReqInfo.put("cellExt", dataJson.getString("telNumber").replace("/", "").replace("\\\\", ""));
//		makeInvoiceReqInfo.put("accountExt", dataJson.getString("bankNumber").replaceAll("\\s*", "").replace("/", "").replace("\\\\", ""));
		makeInvoiceReqInfo.put("redConfirmNoExt", dataJson.getString("redConfirmNoExt"));
		makeInvoiceReqInfo.put("blueSeqExt", dataJson.getString("blueSeqExt"));
		makeInvoiceReqInfo.put("estateAdressExt", dataJson.getString("simpleaddress"));
		makeInvoiceReqInfo.put("estateDetailAdressExt", dataJson.getString("detailaddress"));
		makeInvoiceReqInfo.put("crossCityLogoExt", dataJson.getString("crosscitysign"));
		makeInvoiceReqInfo.put("areaUnitExt", dataJson.getString("areaunit"));
		makeInvoiceReqInfo.put("estateNoExt", dataJson.getString("estateid"));

		try {
			if (!com.kingdee.util.StringUtils.isEmpty(dataJson.getString("startleasedate"))) {
				makeInvoiceReqInfo.put("startDateZLExt", sdf.parse(dataJson.getString("startleasedate")));
			}
			if (!com.kingdee.util.StringUtils.isEmpty(dataJson.getString("endleasedate"))) {
				makeInvoiceReqInfo.put("endDateZLExt", sdf.parse(dataJson.getString("endleasedate")));
			}
		} catch (ORMCoreException e) {
			alongErrorMsg.append("[所传租赁开始日期或者结束日期格式请用yyyyMMdd。]");
			errorMsg.append("[所传租赁开始日期或者结束日期格式请用yyyyMMdd。]");	
		} catch (ParseException e) {
			alongErrorMsg.append("[所传租赁开始日期或者结束日期格式请用yyyyMMdd。]");
			errorMsg.append("[所传租赁开始日期或者结束日期格式请用yyyyMMdd。]");	
		}
			
		
		
		//描述（本金、利息、金额）·开票备注
		makeInvoiceReqInfo.setAbstractName(dataJson.getString("InvoiceDescripiton"));
		//开票名称
		makeInvoiceReqInfo.setRecOrgName(dataJson.getString("recOrgName"));

		/**
		 DEP添加扩展字段，发票类型枚举   invoiceTypeExtVal
	 	DEFAULTTYPE	-	99
		COMMONINVOICE	普通发票	0
		VALUEADDEDTAXINV	专用发票	1
		ELECTRONICINVOICE	电子发票	2
		DEIC	数电票(普通发票)	3
		DEIV	数电票(专用发票)	4
	 */
		//发票类型
		String invoiceTypeString = EleasingInvoiceHandlerUtilDataDic.getInvoiceTypeString(dataJson.getString("invoiceType"));
		String invoiceTypeExtVal = "0";
		if(invoiceTypeString.contains("普通发票")){
			makeInvoiceReqInfo.setInvoiceType(PayInvoiceTypeEnum.COMMONINVOICE);
			if (invoiceTypeString.contains("数电票")) {
				invoiceTypeExtVal = "10xdp";
			}
		}else if(invoiceTypeString.contains("专用发票")){
			makeInvoiceReqInfo.setInvoiceType(PayInvoiceTypeEnum.VALUEADDEDTAXINV);
			invoiceTypeExtVal = "1";
			if (invoiceTypeString.contains("数电票")) {
				invoiceTypeExtVal = "08xdp";
			} 
		}else if(invoiceTypeString.contains("电子发票")){
			makeInvoiceReqInfo.setInvoiceType(PayInvoiceTypeEnum.ELECTRONICINVOICE);
			invoiceTypeExtVal = "2";
		}else{
			//默认为普通发票
			makeInvoiceReqInfo.setInvoiceType(PayInvoiceTypeEnum.COMMONINVOICE);
		}
		makeInvoiceReqInfo.put("invoiceTypeExt", invoiceTypeExtVal);
		return makeInvoiceReqInfo;
	}

	/**
	 * 封装开票申请单分录数据-旧
	 * @param ctx
	 * @param detialInfo
	 * @param errorMsg 整体错误信息
	 * @param alongErrorMsg 单条错误信息
	 * @return
	 * @throws BOSException
	 * @throws EASBizException 
	 */
	public static TaxSeparationEntryInfo packageTaxSeparationEntry(Context ctx,JSONObject detialInfo, StringBuffer errorMsg, StringBuffer alongErrorMsg) throws BOSException, EASBizException {
		/*
		 * 价税分离分录
		 */
		TaxSeparationEntryInfo tsei = new TaxSeparationEntryInfo();
		//计量单位·弱校验
		MeasureUnitCollection measureUnitCollection = MeasureUnitFactory.getLocalInstance(ctx).getMeasureUnitCollection("where name = '"+detialInfo.getString("measureUnit")+"'");
		if(measureUnitCollection.size() > 0){
			tsei.setMeasureUnit(measureUnitCollection.get(0));
		}else{
			/**
			 * 计量单位非必填验证暂时屏蔽：2019.11.21
			 */
			//errorMsg.append("[接口所传计量单位："+detialInfo.getString("measureUnit")+"在EAS系统中未找到。]");
		}
		//单价
		tsei.setPrice(new BigDecimal(detialInfo.getString("price")));
		//数量·暂时屏蔽看是否影响下推2020-02-19
		/*tsei.setQuantity(new BigDecimal(detialInfo.getString("quantity")));*/
		tsei.setQuantity(new BigDecimal("0"));
		//价税合计
		BigDecimal amount = new BigDecimal(detialInfo.getString("amount"));
		tsei.setPriceIncludingTax(amount);
		//开票名称承载
		StringBuffer produceName = new StringBuffer("");
		/*
		 * 合同·强校验
		 * 2019.12.11由强校验改动为弱校验
		 */
		/*TenantContractCollection tenantContractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number = '"+detialInfo.getString("contractNumber")+"'");
    	if(tenantContractCollection.size() > 0){
    		tsei.put("contractNumber", detialInfo.getString("contractNumber"));
    	}else{
    		logger.info("所传合同号："+detialInfo.getString("contractNumber")+" EAS中不存在！");
    		alongErrorMsg.append("[所传合同："+detialInfo.getString("contractNumber")+"在EAS系统中未找到。]");
    		errorMsg.append("[接口所传合同："+detialInfo.getString("contractNumber")+"在EAS系统中未找到。]");
    	}*/
		tsei.setString("contractNumber", detialInfo.getString("contractNumber"));
		if(!"".equals(detialInfo.getString("contractNumber"))){
			produceName.append(detialInfo.getString("contractNumber"));
		}else{
			logger.error("→→→→接口所传所传合同号为空。←←←←");
		}
		//业务类型·强校验
		BizTypeInfo bti = EleasingInvoiceHandlerUtilDataDic.getBizType(detialInfo.getString("bizType"));
		if(bti != null && bti.getId() != null){
			//2020-05-29合同号、款项类型、业务类型通过字段获取
			tsei.setString("bizType", bti.getName());
			//款项类型·强校验
			CostTypeInfo  cti= EleasingInvoiceHandlerUtilDataDic.getCostType(detialInfo.getString("costType"));
			CostTypeInfo costTypeInfo = CostTypeFactory.getLocalInstance(ctx).getCostTypeInfo("where id='"+cti.getId().toString()+"'");
			if(costTypeInfo != null){
				//2020-05-29合同号、款项类型、业务类型通过字段获取
				tsei.setString("costType", costTypeInfo.getName());
				produceName.append(costTypeInfo.getName());
				//获取税率等相关信息
				TaxRateCollection taxRateCollection = TaxRateFactory.getLocalInstance(ctx).getTaxRateCollection("select *,TaxClassificationCode.* where bizType = '"+bti.getId()+"' and costType = '"+cti.getId()+"'");
				if (taxRateCollection.size() > 0) {
					TaxRateInfo taxRateInfo = taxRateCollection.get(0);
					//税率
					BigDecimal tax = taxRateInfo.getTax();
					// Richard-2023-Start
					// 旧方法不再使用
					// Richard-2023-End
					//税收分类编码
					TaxClassificationCodeInfo taxClassificationCode = taxRateInfo.getTaxClassificationCode();
					//税率
					tsei.setTaxRate(tax.divide(new BigDecimal("100"),2,RoundingMode.HALF_UP));
					//不含税金额 ：金额合计=价税合计/(1+税率) -控制两位小数
					tsei.setPriceExcludingTax(amount.divide(tax.divide(new BigDecimal("100"),2,RoundingMode.HALF_UP).add(new BigDecimal("1")),2,RoundingMode.HALF_UP));
					//税额 ： 税额合计=价税合计-金额合计
					tsei.setTax(amount.subtract(amount.divide(tax.divide(new BigDecimal("100"),2,RoundingMode.HALF_UP).add(new BigDecimal("1")),2,RoundingMode.HALF_UP)));
					//税收分类编码
					if(taxClassificationCode != null){
						tsei.setTaxClassificationCode(taxClassificationCode.getMergeCode());
					}
					//本金-2020-03-13本利拆分
					tsei.put("principal", detialInfo.getString("amountPrincipal"));
					//利息
					tsei.put("interest", detialInfo.getString("amountInterest"));
					//资金计划ID
					tsei.put("planId", detialInfo.getString("planid"));
				} else {
					alongErrorMsg.append("[所传的业务类型："+detialInfo.getString("bizType")+"和款项类型："+detialInfo.getString("costType")+"对应的税率等相关信息在EAS系统中未找到。]");
					errorMsg.append("[接口所传的业务类型："+detialInfo.getString("bizType")+"和款项类型："+detialInfo.getString("costType")+"对应的税率等相关信息在EAS系统中未找到。]");
				}
			}else{
				alongErrorMsg.append("[接口所传款项类型："+detialInfo.getString("costType")+"在EAS系统中未找到。]");
				errorMsg.append("[接口所传款项类型："+detialInfo.getString("costType")+"在EAS系统中未找到。]");
			}
		}else{
			alongErrorMsg.append("[所传业务类型："+detialInfo.getString("bizType")+"在EAS系统中未找到。]");
			errorMsg.append("[接口所传业务类型："+detialInfo.getString("bizType")+"在EAS系统中未找到。]");
		}
		//期次
		String period = detialInfo.getString("period");
		if(period != null && !"".equals(period)){
			produceName.append(period);
		}
		//2020-05-29合同号、款项类型、业务类型、期次通过字段获取
		tsei.setString("periodNumber", period);
		//开票名称produceName.toString())
		if(!"".equals(detialInfo.getString("produceName"))){
			tsei.setProductName(detialInfo.getString("produceName"));
		}else{
			alongErrorMsg.append("[所传开票名称为空。]");
			errorMsg.append("[接口所传开票名称为空。]");
		}
		return tsei;
	}

	/**
	 * 封装开票申请单分录数据-新
	 * @param ctx
	 * @param detialInfo
	 * @param errorMsg 整体错误信息
	 * @param alongErrorMsg 单条错误信息
	 * @return
	 * @throws BOSException
	 * @throws EASBizException 
	 */
	public static MakeInvoiceReqEntryInfo packageMakeInvoiceReqEntry(Context ctx,JSONObject detialInfo, StringBuffer errorMsg, StringBuffer alongErrorMsg) throws BOSException, EASBizException {
		/*
		 * 价税分离分录
		 */
		String ctNum = detialInfo.getString("contractNumber");
		String muName = detialInfo.getString("measureUnit");
		MakeInvoiceReqEntryInfo mirei = new MakeInvoiceReqEntryInfo();
		//计量单位&基本计量单位·弱校验
		MeasureUnitInfo mu = (MeasureUnitInfo)RedisUtil.getCache(ctx, muName);
		if (mu == null) {
			mu = MeasureUnitFactory.getLocalInstance(ctx).getMeasureUnitCollection("where name = '" + muName + "'").get(0);
			RedisUtil.cacheValue(ctx, muName, mu, 3600);
		}
		if (mu != null) {
			mirei.setUnit(mu);
			mirei.setBaseUnit(mu);
		}
		
//		MeasureUnitCollection measureUnitCollection = MeasureUnitFactory.getLocalInstance(ctx).getMeasureUnitCollection("where name = '"++"'");
//		if(measureUnitCollection.size() > 0){
//			mirei.setUnit(measureUnitCollection.get(0));
//			mirei.setBaseUnit(measureUnitCollection.get(0));
//		}
		//规格型号
		mirei.setSpecs(detialInfo.getString("specification"));
		//单价&不含税单价
		mirei.setPrice(new BigDecimal(detialInfo.getString("price")));
		mirei.setNoTaxPrice(new BigDecimal(detialInfo.getString("price")));
		//数量
		mirei.setQty(new BigDecimal(detialInfo.getString("quantity")));
		mirei.setBaseQty(new BigDecimal(detialInfo.getString("quantity")));
		//价税合计&价税合计本位币
		BigDecimal amount = new BigDecimal(detialInfo.getString("amount"));
		mirei.setPriceIncludingTax(amount);
		mirei.setPriceIncludingTaxLocal(amount);
		/*
		 * 合同·强校验
		 * 2019.12.11由强校验改动为弱校验
		 * 2021.02.25由弱校验改为强校验，Eleasing端控制失败可以重新操作
		 */
		// Richard-2023-Start
		TenantContractInfo currentTenantContractInfo = null;
		// Richard-2023-End
		if("".equals(detialInfo.getString("contractNumber"))){
			logger.error("→→→→接口所传所传合同号为空。←←←←");
    		alongErrorMsg.append("[接口所传所传合同号为空。]");
    		errorMsg.append("[接口所传所传合同号为空。]");
		}else{
			TenantContractInfo ct = (TenantContractInfo)RedisUtil.getCache(ctx, ctNum);
			if (ct == null) {
				ct = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number = '"+ctNum+"'").get(0);
				RedisUtil.cacheValue(ctx, ctNum, ct, 3600);
			}
			if (ct == null) {
	    		logger.info("所传合同号："+ctNum+" EAS中不存在！");
	    		alongErrorMsg.append("[所传合同："+ctNum+"在EAS系统中未找到。]");
	    		errorMsg.append("[接口所传合同："+ctNum+"在EAS系统中未找到。]");
			} else {
	    		mirei.setString("contractNumber", ctNum);
	    		// Richard-2023-Start
	    		currentTenantContractInfo = ct;
	    		// Richard-2023-End
	    		//是否出表&是否封包&
	    		if(ct.getPackageDate() != null){
	    			mirei.put("isPackage",true);
	    		}else{
	    			mirei.put("isPackage",false);
	    		}
	    		if(ct.getExportDate() != null){
	    			mirei.put("isOutTable",true);
	    		}else{
	    			mirei.put("isOutTable",false);
	    		}
			}
			//合同信息
//			TenantContractCollection tenantContractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number = '"+detialInfo.getString("contractNumber")+"'");
//	    	if(tenantContractCollection.size() > 0){
//	    		mirei.setString("contractNumber", detialInfo.getString("contractNumber"));
//	    		TenantContractInfo tenantContractInfo = tenantContractCollection.get(0);
//	    		// Richard-2023-Start
//	    		currentTenantContractInfo = tenantContractInfo;
//	    		// Richard-2023-End
//	    		//是否出表&是否封包&
//	    		if(tenantContractInfo.getPackageDate() != null){
//	    			mirei.put("isPackage",true);
//	    		}else{
//	    			mirei.put("isPackage",false);
//	    		}
//	    		if(tenantContractInfo.getExportDate() != null){
//	    			mirei.put("isOutTable",true);
//	    		}else{
//	    			mirei.put("isOutTable",false);
//	    		}
//	    	}else{
//	    		logger.info("所传合同号："+detialInfo.getString("contractNumber")+" EAS中不存在！");
//	    		alongErrorMsg.append("[所传合同："+detialInfo.getString("contractNumber")+"在EAS系统中未找到。]");
//	    		errorMsg.append("[接口所传合同："+detialInfo.getString("contractNumber")+"在EAS系统中未找到。]");
//	    	}
		}
		//业务类型·强校验
		BizTypeInfo bti = EleasingInvoiceHandlerUtilDataDic.getBizType(detialInfo.getString("bizType"));
		if(bti != null && bti.getId() != null){
			//2020-05-29合同号、款项类型、业务类型通过字段获取
			mirei.setString("bizType", bti.getName());
			//款项类型·强校验
			CostTypeInfo  cti= EleasingInvoiceHandlerUtilDataDic.getCostType(detialInfo.getString("costType"));
			CostTypeInfo costTypeInfo = (CostTypeInfo)RedisUtil.getCache(ctx, cti.getId().toString());
			if (costTypeInfo == null) {
				costTypeInfo = CostTypeFactory.getLocalInstance(ctx).getCostTypeInfo("where id='"+cti.getId().toString()+"'");
			}
//			CostTypeInfo costTypeInfo = CostTypeFactory.getLocalInstance(ctx).getCostTypeInfo("where id='"+cti.getId().toString()+"'");
			if(costTypeInfo != null){
				//2020-05-29合同号、款项类型、业务类型通过字段获取
				mirei.setString("costType", costTypeInfo.getName());
				//获取税率等相关信息
				TaxRateInfo taxRateInfo = (TaxRateInfo)RedisUtil.getCache(ctx, bti.getId() + "" + cti.getId());
				if (taxRateInfo == null) {
					taxRateInfo = TaxRateFactory.getLocalInstance(ctx).getTaxRateCollection("select *,TaxClassificationCode.* where bizType = '"+bti.getId()+"' and costType = '"+cti.getId()+"'").get(0);
					RedisUtil.cacheValue(ctx, bti.getId() + "" + cti.getId(), taxRateInfo, 3600);
				}
//				if (taxRateInfo != null) {
//					
//				}
//				TaxRateCollection taxRateCollection = TaxRateFactory.getLocalInstance(ctx).getTaxRateCollection("select *,TaxClassificationCode.* where bizType = '"+bti.getId()+"' and costType = '"+cti.getId()+"'");
				if (taxRateInfo != null) {
//					TaxRateInfo taxRateInfo = taxRateCollection.get(0);
					//税率
					BigDecimal tax = taxRateInfo.getTax();
					// Richard-2023-Start
					if(RefFeeTypeUtil.isEnableRefFeeType(ctx)) {
						if(currentTenantContractInfo != null
								&& currentTenantContractInfo.getRefFeeType() != null
								&& RefFeeTypeUtil.feeTypeNameNeedChangeRate().contains(costTypeInfo.getName())) {
							BigDecimal refRate = RefFeeTypeUtil.getRateByFeeTypeName(ctx, currentTenantContractInfo.getRefFeeType());
							tax = refRate;
						}
					}
					// Richard-2023-End
					//税收分类编码
					TaxClassificationCodeInfo taxClassificationCode = taxRateInfo.getTaxClassificationCode();
					// Richard-2023-Start
					if(RefFeeTypeUtil.isEnableRefFeeType(ctx)) {
						if(currentTenantContractInfo != null
								&& currentTenantContractInfo.getRefFeeType() != null
								&& RefFeeTypeUtil.feeTypeNameNeedChangeRate().contains(costTypeInfo.getName())) {
							TaxClassificationCodeInfo code = RefFeeTypeUtil.getTaxClassificationCodeInfoByFeeTypeName(ctx, currentTenantContractInfo.getRefFeeType());
							taxClassificationCode = code;
						}
					}
					// Richard-2023-End
					//税率
					mirei.setTaxRate(tax);
					//不含税金额&不含税金额本位币 ：金额合计=价税合计/(1+税率) -控制两位小数
					mirei.setPriceExcludingTax(amount.divide(tax.add(new BigDecimal("1")),2,RoundingMode.HALF_UP));
					mirei.setPriceExcludingTaxLocal(amount.divide(tax.add(new BigDecimal("1")),2,RoundingMode.HALF_UP));
					//税额 &税额本位币： 税额合计=价税合计-金额合计
					mirei.setTax(amount.subtract(amount.divide(tax.add(new BigDecimal("1")),2,RoundingMode.HALF_UP)));
					mirei.setTaxLocal(amount.subtract(amount.divide(tax.add(new BigDecimal("1")),2,RoundingMode.HALF_UP)));
					//税收分类编码
					if(taxClassificationCode != null){
						mirei.setTaxClassificationCode(taxClassificationCode.getMergeCode());
					}
					//本金-2020-03-13本利拆分
					mirei.put("principal", detialInfo.getString("amountPrincipal"));
					//利息
					mirei.put("interest", detialInfo.getString("amountInterest"));
					//资金计划ID
					mirei.put("planId", detialInfo.getString("planid"));
				} else {
					alongErrorMsg.append("[所传的业务类型："+detialInfo.getString("bizType")+"和款项类型："+detialInfo.getString("costType")+"对应的税率等相关信息在EAS系统中未找到。]");
					errorMsg.append("[接口所传的业务类型："+detialInfo.getString("bizType")+"和款项类型："+detialInfo.getString("costType")+"对应的税率等相关信息在EAS系统中未找到。]");
				}
			}else{
				alongErrorMsg.append("[接口所传款项类型："+detialInfo.getString("costType")+"在EAS系统中未找到。]");
				errorMsg.append("[接口所传款项类型："+detialInfo.getString("costType")+"在EAS系统中未找到。]");
			}
		}else{
			alongErrorMsg.append("[所传业务类型："+detialInfo.getString("bizType")+"在EAS系统中未找到。]");
			errorMsg.append("[接口所传业务类型："+detialInfo.getString("bizType")+"在EAS系统中未找到。]");
		}
		//期次
		String period = detialInfo.getString("period");
		mirei.setString("periodNumber", period);
		//开票名称produceName.toString())
		if(!"".equals(detialInfo.getString("produceName"))){
			mirei.setProductName(detialInfo.getString("produceName"));
			mirei.setRemark(detialInfo.getString("produceName"));
		}else{
			alongErrorMsg.append("[所传开票名称为空。]");
			errorMsg.append("[接口所传开票名称为空。]");
		}
		return mirei;
	}
	
	/**
	 * 封装收据打印单
	 * @param ctx	上下文对象
	 * @param dataParams	数据
	 * @param errorMsg	错误信息
	 * @param alongErrorMsg 单条错误信息承载
	 * @return	返回收据打印单
	 * @throws BOSException 
	 */
	public static ReceiptPrintingBillInfo packageReceiptPrintingBill(Context ctx, String bizSysNo, JSONObject dataParams, StringBuffer errorMsg, StringBuffer alongErrorMsg) throws BOSException {
		ReceiptPrintingBillInfo rpbInfo = new ReceiptPrintingBillInfo();
		//合同·强校验
		TenantContractCollection tenantContractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number = '"+dataParams.getString("contractNumber")+"'");
		if(tenantContractCollection.size() > 0){
			//合同信息
			TenantContractInfo tenantContractInfo = tenantContractCollection.get(0);
			rpbInfo.setContractNumber(tenantContractInfo);
			//承租人
			rpbInfo.setLessee(tenantContractInfo.getTenant());
		}else{
			alongErrorMsg.append("[接口所传合同："+dataParams.getString("contractNumber")+"在EAS系统中未找到。]");
			errorMsg.append("[接口所传合同："+dataParams.getString("contractNumber")+"在EAS系统中未找到。]");
		}
		//客户·强校验-更改为从报文中获取-2020-05-12
		/**
		 * 承租人：2021-02-24 修改为取开票企业名称
		 */
		//String customerName = dataParams.getString("customer");
		String customerName = dataParams.getString("recOrgName");
		CustomerCollection customerCollection = CustomerFactory.getLocalInstance(ctx).getCustomerCollection("where name = '"+customerName+"'");
		if(customerCollection.size() > 0){
			//承租人
			rpbInfo.setLessee(customerCollection.get(0));
		}else{
			//alongErrorMsg.append("[所传客户： "+customerName+" 在EAS系统中未找到。]");
			//errorMsg.append("[接口开票任务："+dataJson.getString("bizID")+"，所传客户： "+customerName+" 在EAS系统中未找到。]");
		}
		/**承租人元素修改：由原来的对象变为启用现在的字符串 Add By Weishengli  ON 2020-12-03*/
		rpbInfo.setTenantStr(customerName);
		//公司·强校验
		String companyNumber = dataParams.getString("company");
		CompanyOrgUnitCollection coufCollection = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection("where name = '"+companyNumber+"'");
		if(coufCollection.size() > 0){
			rpbInfo.setCompanyID(coufCollection.get(0));
			//设置CU-2020-06-15
			rpbInfo.setCU(coufCollection.get(0).getCU());
		}else{
			alongErrorMsg.append("[接口开收据任务："+dataParams.getString("bizID")+"，所传公司："+companyNumber+" 在EAS系统中未找到。]");
			errorMsg.append("[接口开收据任务："+dataParams.getString("bizID")+"，所传公司："+companyNumber+" 在EAS系统中未找到。]");
		}
		//应收日期
		//    	rpbInfo.setReceiptDate(dataParams.getDate("recOrgName"));
		rpbInfo.setReceiptDate(new Date());
		//业务日期
		rpbInfo.setBizDate(new Date());
		//收款金额
		rpbInfo.setAmount(dataParams.getBigDecimal("amount"));
		//业务类型·强校验
		/*BizTypeInfo bti = getBizType(dataParams.getString("bizType"));
    	if(bti != null && bti.getId() != null){
    		rpbInfo.set
    	}*/
		//款项类型·强校验
		CostTypeInfo  cti= EleasingInvoiceHandlerUtilDataDic.getCostType(dataParams.getString("costType"));
		if(cti != null && cti.getId() != null){
			rpbInfo.setCostType(cti);
		}else{
			alongErrorMsg.append("[接口开收据任务："+dataParams.getString("bizID")+"，所传款项类型："+dataParams.getString("costType")+" 在EAS系统中未找到。]");
			errorMsg.append("[接口开收据任务："+dataParams.getString("bizID")+"，所传款项类型："+dataParams.getString("costType")+" 在EAS系统中未找到。]");
		}
		//期次
		String periodStr = dataParams.getString("period");
		//String periodDes = "";
		if(!"".equals(periodStr)){
			rpbInfo.setPeriodNumber(Integer.parseInt(periodStr));
			//periodDes = "第"+periodStr+"期";
		}
		//参考信息
		rpbInfo.setDescription(dataParams.getString("produceName"));
		//来源功能
		rpbInfo.setSourceFunction(bizSysNo);//Eleasing接口同步
		//开票备注
		rpbInfo.setInvoiceDescripiton(dataParams.getString("InvoiceDescripiton"));
		//编码-调用编码规则自动生成->此处的编码添加暂存信息，未打印（2020-03-12），打印之后才是真正的收据号码 -> 单据编号在传递过来的时候暂时不生成编码，只有打印的时候生成（2020-03-13）
		/*String newNumber = getNewNumber(ctx,rpbInfo);
		if(newNumber  != null && !"".equals(newNumber)){
			rpbInfo.setNumber(newNumber.replace("NO", "暂存_ZCNO"));
		};*/
		//结算方式·2020-02-24
		rpbInfo.setPayType(dataParams.getString("payType"));
		//是否打印和打印次数 2020-03-04
		rpbInfo.setIsPrint(false);
		rpbInfo.setPrintNumber(0);
		//资金计划ID-2020-03-17
		rpbInfo.put("planId", dataParams.getString("planId"));
		//收据类型
		Object object = dataParams.get("invoiceType");
		if(object != null){
			String receiptType = dataParams.getString("invoiceType");
			if("ELRECE".equals(receiptType)){
				rpbInfo.setReceiptType(ReceiptTypeEnum.ELECTRONIC_RECEIPT);
			}else{
				rpbInfo.setReceiptType(ReceiptTypeEnum.ORDINARY_RECEIPT);
			}
		}else{
			alongErrorMsg.append("[接口开收据任务："+dataParams.getString("bizID")+"，所传收据类型为空。]");
			errorMsg.append("[接口开收据任务："+dataParams.getString("bizID")+"，所传收据类型为空。]");
		}
		return rpbInfo;
	}

	/**
	 * 封装税务接口映射数据对象（兼容批量）
	 * @param ctx	上下文对象
	 * @param data		数据对象
	 * @param iili		日志对象
	 * @param isNewInvoice		是否为新版本接口    总部补丁兼容改造  ADD BY weishengli 2020-10-21  映射数据暂未用到
	 * @throws EASBizException
	 * @throws BOSException
	 */
	public static StringBuffer packageInterfaceMapping(Context ctx, String bizSysNo, String transNo, String data,InvoiceIntefaceLogInfo iili,boolean isNewInvoice, JSONArray errorDataArr) throws EASBizException, BOSException {
		//错误日志承载
		StringBuffer errorMsg = new StringBuffer("");
		//日志对象描述信息
		StringBuffer sb = new StringBuffer();
		//数据集
		JSONArray dataArray = JSONObject.parseArray(data);
		SourceSysInfo bizSys = BizUpdateUtils.getSourceSysByNum(ctx, bizSysNo);
//		SourceSysInfo bizSys = SourceSysFactory.getLocalInstance(ctx).getSourceSysCollection("select id, name where number = '" + bizSysNo +"'").get(0);
		List dataList = new ArrayList();
		Timestamp receDate = new Timestamp(new Date().getTime());
		//遍历数据集
		for(int i = 0; i< dataArray.size(); i++){
			JSONObject resultJson = new JSONObject();
			Object[] valObj = new Object[3];
			//数据
			JSONObject dataJson = dataArray.getJSONObject(i);
			//数据承载对象
			InvoiceMappingInfo imi = new InvoiceMappingInfo();
			/*
			 * 封装表头数据
			 */
			//开票任务唯一标识
			imi.setInvoiceTaskId(dataJson.getString("bizID"));
			//任务种类
			imi.setInvoiceType(EleasingInvoiceHandlerUtilDataDic.getInvoiceBizType(dataJson.getString("bizTypeNumber")));
			//当前状态（默认为已接收）
			imi.setCurrentStatus(InvoiceTypeEnum.RECEIVED);
			imi.setTransNo(transNo);
			imi.setBizSys(bizSys);
			//封装前进行数据验证，同一个开票任务不用重复生成映射数据·重复性验证
			InvoiceMappingCollection invoiceMappingCollection = InvoiceMappingFactory.getLocalInstance(ctx).getInvoiceMappingCollection("where InvoiceTaskId = '"+dataJson.getString("bizID")+"' and bizSys.number = '" + bizSysNo + "'");
			IObjectPK id =  null;
			if(invoiceMappingCollection.size() > 0){
				//任务种类
				String bizTypeName = dataJson.getString("bizTypeNumber");
				if("INV".equals(bizTypeName) || "REC".equals(bizTypeName) ||"REDRU".equals(bizTypeName)||"TOVOID".equals(bizTypeName)){
					//开发票、开收据、红冲、作废都是新任务，除了撤销为原任务
					errorMsg.append("[开票任务："+dataJson.getString("bizID")+" （" + bizSys.getName() +"）已被处理，无需重复传输！]");
					logger.warn("[开票任务："+dataJson.getString("bizID")+" （" + bizSys.getName() +"）已生成数据映射，无需重新生成！]");
					resultJson.put("reason", "[开票任务："+dataJson.getString("bizID")+" （" + bizSys.getName() +"）已被处理，无需重复传输！]");
					resultJson.put("success", "0");
					resultJson.put("revId", dataJson.getString("bizID"));
					errorDataArr.add(resultJson);
				}
			}else{
				/*
				 * 封装分录数据
				 *     数据刚接收，未生成对应的单据，无需封装分录数据
				 */
				if(!StringUtils.isEmpty(EleasingInvoiceHandlerUtilDataDic.getInvoiceBizType(dataJson.getString("bizTypeNumber")))){
					id = InvoiceMappingFactory.getLocalInstance(ctx).save(imi);
				}
				if(id == null){
					errorMsg.append("[开票任务："+dataJson.getString("bizID")+" 生成数据映射失败，请检查！]");
					logger.warn("[开票任务："+dataJson.getString("bizID")+"  生成数据映射失败，请检查！]");
					resultJson.put("reason", "[开票任务："+dataJson.getString("bizID")+" 生成数据映射失败，请检查！]");
					resultJson.put("success", "0");
					resultJson.put("revId", dataJson.getString("bizID"));
					errorDataArr.add(resultJson);
				}else{
					//日志对象描述
					sb.append("[开票任务："+dataJson.getString("bizID")+" 生成数据映射成功(ID："+id.toString()+")，当前状态为：已接收！]");
				}
			}
			valObj[0] = id == null ? "映射表为空" : id.toString();
			valObj[1] = dataJson.toJSONString();
			valObj[2] = receDate;
			dataList.add(valObj);
		}
		//记录每条报文  2024-12-04
		BizUpdateUtils.insertIntoTable4Invoice(ctx, dataList);
		//日志对象描述
		if(sb.length() > 100){
			iili.setDescription("封装映射数据失败，请查看具体原因。");
		}else{
			iili.setDescription(sb.toString());
		}
		return errorMsg;
	}
	/****************************************PART 1 封装相关业务数据（开票申请单、收据打印单、数据映射）********************END******************************/			
	/**
     * 封装接口日志对象
     * @param ctx	内容对象
     * @param data		接收数据
	 * @param result 		返回数据
     * @param startDate	接口开始时间
     * @param statusInterface	状态
     * @param iili		日志对象
     * @param endDate		接口结束时间
	 * @param saveCode 	报文保存编码
	 * @param savePath 	报文保存路径
     * @return	日志对象
     */
	public static InvoiceIntefaceLogInfo packageLogInfo(Context ctx, String bizSysNo, String data, String result, Date startDate,IntefaceStatusEnum statusInterface, InvoiceIntefaceLogInfo iili,Date endDate, String savePath, String saveCode) {
		/**
		 * 日期格式化对象
		 */
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");  //2022-10-26 谢伟要求时间戳加毫秒
		SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");  
		iili.setLogTitle("业务系统开票任务调用");
		iili.setStartDate(startDate);
		iili.setEndDate(endDate);
		iili.setStatusInteface(statusInterface);
		//当前时间
		Date date = new Date();
		String currentDate = sdf.format(date);
		//日期名称文件夹
		String fileDateForderName = sdf2.format(date);
		/*
		 * 接收
		 */
		JSONArray jsonArrayData = JSONArray.parseArray(data);
		String formatJsonStrDataRec = JSON.toJSONString(jsonArrayData,SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue,SerializerFeature.WriteDateUseDateFormat);
		JSONObject jsonReturn = JSONObject.parseObject(result);
		String formatJsonStrReturn = JSON.toJSONString(jsonReturn,SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue,SerializerFeature.WriteDateUseDateFormat);
		
		iili.setDataParam(BizUpdateUtils.String2file(formatJsonStrDataRec));
		iili.setReturnParam(BizUpdateUtils.String2file(formatJsonStrReturn));
		iili.setBizSys(BizUpdateUtils.getSourceSysByNum(ctx, bizSysNo));
//		if (StringUtils.isEmpty(formatJsonStrDataRec)) {
//			iili.setDataParam(null);
//			iili.setReturnParam(null);
//		} else {
//			//如果不为空
//			if (formatJsonStrDataRec.length() < 10000) {
//				//直接落库
//				iili.setDataParam(formatJsonStrDataRec);
//				iili.setReturnParam(formatJsonStrReturn);
//			} else {
//				//保存文件
//				String fileNameReceive = currentDate+"@Rec";
//				JsonCacheUtil.saveDataToFile(savePath+"\\"+fileDateForderName, fileNameReceive, formatJsonStrDataRec, saveCode);
//				iili.setDataParam(savePath+"&"+fileNameReceive+"&RECEIVE");
//				/*
//				 * 返回
//				 */
//				String fileNameResponse = currentDate+"@Res";
//				JsonCacheUtil.saveDataToFile(savePath+"\\"+fileDateForderName, fileNameResponse, formatJsonStrReturn, saveCode);
//				iili.setReturnParam(savePath+"&"+fileNameResponse+"&RESPONSE");
//
//			}
//		}
		
		
		//业务日期
		iili.setBizDate(new Date());
		//执行人
		if(ctx != null){
			iili.setRunPerson(ctx.getUserName());
			Object object = ctx.get("param");
			if(object != null){
				HashMap<String,String> params = (HashMap<String,String>)object;
				iili.setLogTitle(params.get("Title"));
				iili.setRunPerson(params.get("RunPerson"));
				iili.setDescription(params.get("Description"));
			}
		}else{
			iili.setRunPerson("Eleasing&EAS_CTX IS NULL");
		}
		return iili;
	}
	
	/**
     * 封装响应结果字符串
     * @author weishengli
     * @date 2019.09.23
     * @param code						响应状态码（int）：							 																					    																						
     * @param status					响应状态（String）：SUCCEED[成功]，FAILED[失败] 
     * @param timeStamp			时间戳（Date）
     * @param msg						接口响应具体信息（String）
     * @return	响应结果（JSON字符串）
     */
	public static String packageResponseStr(int code, boolean status, Date timeStamp, String msg, JSONArray resultArray){
    	//响应对象JSON
    	JSONObject resultJson = new JSONObject();
    	//响应码
    	if(code == 200){
    		resultJson.put("success", 1);
    	}else if(code == 203){
    		resultJson.put("success", -1);
    	}else{
    		resultJson.put("success", 0);
    	}
    	//响应状态
    	//resultJson.put("status", (status?"SUCCEED":"FAILED"));
    	//时间戳（当前时间）
    	resultJson.put("timestamp", new Timestamp(timeStamp.getTime()));
    	//接口返回信息
    	if(msg.length() > 500){
    		System.out.println("错误日志：" + msg);
    		resultJson.put("reason", "任务处理部分失败，请查看详细信息。");
    	}else{
    		resultJson.put("reason", msg);
    	}
    	//接口返回详细信息
    	if(resultArray == null){
    		resultJson.put("result", "");
    	}else{
    		resultJson.put("result", resultArray);
    	}
		return resultJson.toJSONString();
    }
	
	/**
	 * 判断是否数电票，如果是，则推送到星瀚系统
	 * @param ctx
	 * @param dataJson
	 * @throws BOSException 
	 */
	public static void deiMakeInvoiceReqXH(Context ctx, String bizID, String billId) throws BOSException{
		final Context ctx1 = ctx;
		final String billId1 = billId;
		final String bizID1 = bizID;
		new Thread(){
			@Override
			public void run() {
				try {
				JSONObject dataJson = DeiUtil.parseJsonOfMakeInvoiceReq(ctx1, billId1);
				String invoiceTypeString = dataJson.getString("invoiceType");
				if ("08xdp".equals(invoiceTypeString) || "10xdp".equals(invoiceTypeString)) {
						DegitalElecInvoiceFacadeFactory.getLocalInstance(ctx1).invoiceApply2XH(bizID1, JSONObject.toJSONString(dataJson));
					}
				} catch (BOSException e) {
					e.printStackTrace();
				}
			}
		}.start();
	}
	
	
	public static JSONObject deiMakeInvoiceRevokeXH(Context ctx, String bizID, String billId) throws BOSException{
		String sql = "select invoiceTypeExt where id = '" + billId + "'";
		JSONObject result = new JSONObject();
		result.put("isSuccess", true);
		MakeInvoiceReqInfo invoiceReqInfo = MakeInvoiceReqFactory.getLocalInstance(ctx).getMakeInvoiceReqCollection(sql ).get(0);
//		{"detail":"单据编号KPSQ-2023-11-06-00081468非未申请单据不可撤销","isSuccess":false,"msg":"BILL.WITHDRAW调用失败"}
		if (invoiceReqInfo == null) {
			logger.warn("[开票任务：" + bizID + "  生成数据推送星瀚失败，无对应的开票申请单(" + billId +")，请检查！]");
			result.put("isSuccess", "false");
			result.put("msg", "撤销失败");
			result.put("detail", "[开票任务：" + bizID + "  生成数据推送星瀚失败，无对应的开票申请单(" + billId +")，请检查！]");
			return result;
		}
		
		String invoiceTypeString = invoiceReqInfo.getString("invoiceTypeExt");
		if ("08xdp".equals(invoiceTypeString) || "10xdp".equals(invoiceTypeString)) {
			//如果是数电票
//			JSONArray jsonArr = new JSONArray();
//			jsonArr.add(dataJson);
			JSONObject dataJson = DeiUtil.parseJsonOfWithDraw(ctx, billId);
			try {
				result = DegitalElecInvoiceFacadeFactory.getLocalInstance(ctx).invoiceApply2XHWithDraw(bizID, JSONObject.toJSONString(dataJson));
			} catch (BOSException e) {
				result.put("isSuccess", "false");
				result.put("msg", "撤销失败");
				result.put("detail", "星瀚撤销接口调用失败，请检查：" + e.getMessage());
			}
		}
		return result;
	}
	
}
