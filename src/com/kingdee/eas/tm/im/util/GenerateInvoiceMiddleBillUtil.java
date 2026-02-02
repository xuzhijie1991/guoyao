package com.kingdee.eas.tm.im.util;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.log4j.Logger;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.businessbills.IncomeCertificationInfo;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillEntryInfo;
import com.kingdee.eas.custom.businessbills.SalesInvoiceBillInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.tm.im.IncomeInvoiceEntryCollection;
import com.kingdee.eas.tm.im.IncomeInvoiceInfo;
import com.kingdee.eas.tm.im.MakeInvoiceEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;

/**
 * 生成税务相关中间单据工具类
 * @author weishengli
 * @date 2019.09.10
 * @description 生成税务相关的中间单据（销项开票单、进项认证单）
 */
@SuppressWarnings("all")
public class GenerateInvoiceMiddleBillUtil {

	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(GenerateInvoiceMiddleBillUtil.class);
	
	/**
	 * 生成税务发票中间单据
	 * @param <T>	泛型
	 * @param targetClassInfo 目标对象Class信息
	 * @param mi	来源对象·开票单，如果不是则置为null
	 * @param ii	来源对象·收票单，如果不是则置为null
	 * @return 对应的数据对象（销项开票、进项认证）
	 * @see 使用泛型统一中间单据的的相关信息
	 */
	public <T> T  generateInvoiceMiddleBill(Class<T> targetClassInfo, MakeInvoiceInfo mi, IncomeInvoiceInfo ii){
		//错误信息
		StringBuffer errorMsg = new StringBuffer("");
		
		//对应单据处理
		if (mi != null) {//----------开票单-------------
			String className = targetClassInfo.getName();
			if (className != null && !"".equals(className) && className.indexOf("SalesInvoiceBillInfo") > 0) {//销项开票单
				//开票单分录对象
				MakeInvoiceEntryCollection entries = mi.getEntries();
				//封装销项开票单
				SalesInvoiceBillInfo salsInvoiceBill = getSalsInvoiceBill(mi, errorMsg, entries);
				if (errorMsg.length() > 0) {
					//有错误信息的时候，返回空值
					salsInvoiceBill = null;
				}
				return (T) salsInvoiceBill;
			}else if (className != null && !"".equals(className) && className.indexOf("ReceiptPrintingBillInfo") > 0) {//收据打印单
				//开票单分录对象
				MakeInvoiceEntryCollection entries = mi.getEntries();
				//封装收据打印单
				ReceiptPrintingBillInfo receiptPrintingBill = getReceiptPrintingBill(mi, errorMsg, entries);
				if (errorMsg.length() > 0) {
					//有错误信息的时候，返回空值
					receiptPrintingBill = null;
				}
				return (T) receiptPrintingBill;
			}else{
				return null;
			}
		}else if( ii != null){//----------收票单-------------
			//收票单直接使用表头内容，不使用分录对象(预留)
			IncomeCertificationInfo incomeCertifition = getIncomeCertification(ii,errorMsg,null);
			if (errorMsg.length() > 0) {
				//有错误信息的时候，返回空值
				incomeCertifition = null;
			}
			return (T) incomeCertifition;
		}else{
			return null;
		}
	}

	/**
	 * 封装收据打印单
	 * @param mi	开票单
	 * @param errorMsg 错误提示信息
	 * @param entries	开票单分录
	 * @return 收据打印单中间单据
	 */
	private ReceiptPrintingBillInfo getReceiptPrintingBill(MakeInvoiceInfo mi,StringBuffer errorMsg, MakeInvoiceEntryCollection entries) {
		ReceiptPrintingBillInfo receiptPrintingBillInfo = new ReceiptPrintingBillInfo();
		try {
			//合同编号
			String contractNumber = (String)entries.get(0).get("contractNumber");
			if (contractNumber != null && !"".equals(contractNumber)) {
				//合同
				TenantContractCollection collection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number = '"+contractNumber+"'");
				if (collection.size() > 0) {
					TenantContractInfo tenantContractInfo = collection.get(0);
					//合同
					receiptPrintingBillInfo.setContractNumber(tenantContractInfo);
					//承租人
					receiptPrintingBillInfo.setLessee(tenantContractInfo.getTenant());
				}else{
					errorMsg.append("开票单：（编号为："+mi.getNumber()+"）中的合同（编号为："+contractNumber+"）在系统中未找到，请查看！\n");
					logger.error("开票单：（编号为："+mi.getNumber()+"）中的合同（编号为："+contractNumber+"）在系统中未找到，请查看！\n");
				}
				//合同对象
			}else{
				errorMsg.append("开票单：（编号为："+mi.getNumber()+"）中合同编号字段（DEP）为空，请查看！\n");
				logger.error("开票单：（编号为："+mi.getNumber()+"）中合同编号字段（DEP）为空，请查看！\n");
			}
			//公司
			receiptPrintingBillInfo.setCompanyID(mi.getCompany());
			//开票日期
			receiptPrintingBillInfo.setReceiptDate(mi.getApplicateDate());
			//业务日期·当前时间
			receiptPrintingBillInfo.setBizDate(new Date());
			//金额
			receiptPrintingBillInfo.setAmount(mi.getNoTaxAmtTotal());
			//款项类型
			String costType = (String)entries.get(0).get("costType");
			if (costType != null && !"".equals(costType)) {
				CostTypeCollection collection = CostTypeFactory.getRemoteInstance().getCostTypeCollection("where name = '"+costType+"'");
				if (collection.size() > 0) {
					receiptPrintingBillInfo.setCostType(collection.get(0));
				}else{
					errorMsg.append("开票单：（编号为："+mi.getNumber()+"）中的款项类型（名称为："+costType+"）在系统中未找到，请查看！\n");
					logger.error("开票单：（编号为："+mi.getNumber()+"）中的款项类型（名称为："+costType+"）在系统中未找到，请查看！\n");
				}
			}else{
				errorMsg.append("开票单：（编号为："+mi.getNumber()+"）中款项类型字段（DEP）为空，请查看！\n");
				logger.error("开票单：（编号为："+mi.getNumber()+"）中款项类型字段（DEP）为空，请查看！\n");
			}
			//期次
			if (entries.get(0).get("periodNumber") != null && !"".equals(entries.get(0).get("periodNumber").toString())) {
				receiptPrintingBillInfo.setPeriodNumber(Integer.parseInt(entries.get(0).get("periodNumber").toString()));
			}
			//摘要
			receiptPrintingBillInfo.setDescription(entries.get(0).getProduceName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		//返回结果
		return receiptPrintingBillInfo;
	}

	/**
	 * 封装进项认证单对象
	 * @param ii	收票单
	 * @param errorMsg		错误提示信息
	 * @param entries		收票单分录（预留）
	 * @return	进项认证单中间单据
	 */
	private IncomeCertificationInfo getIncomeCertification(IncomeInvoiceInfo ii, StringBuffer errorMsg,IncomeInvoiceEntryCollection entries) {
		IncomeCertificationInfo ici = new IncomeCertificationInfo();
		try {
			//合同
			TenantContractInfo tenantContractInfo = (TenantContractInfo)ii.get("contractNumber");
			if (tenantContractInfo != null ) {
					ici.setContractNumber(tenantContractInfo);
					//根据合同信息填充是否起租、是否出表、是否封包
					tenantStatus status = tenantContractInfo.getStatus();
					if ("2".equals(status.getValue())) {//起租
						ici.setIsStart(true);
					}
					if (tenantContractInfo.getExportDate() != null) {
						ici.setIsExport(true);
					}
					if (tenantContractInfo.getPackageDate() != null) {
						ici.setIsPackage(true);
					}
			}else{
				errorMsg.append("收票单：（编号为："+ii.getNumber()+"）中合同编号字段（DEP）为空，请查看！\n");
				logger.error("收票单：（编号为："+ii.getNumber()+"）中合同编号字段（DEP）为空，请查看！\n");
			}
			//公司
			ici.setCompanyID(ii.getCompany());
			//发票类型
			ici.setInvoiceType(ii.getInvoiceType());
			//销方公司
			ici.setTaxComName(ii.getBillingCompany());
			//销方公司识别号
			ici.setTaxComNumber(ii.getTaxNumber());
			//签收日期
			ici.setReceiveDate(ii.getReceiveDate());
			//发票代码
			ici.setInvoiceTypeCode(ii.getInvoiceCode());
			//发票号
			ici.setInvoiceNumber(ii.getInvoiceNumber());
			//不含税金额
			ici.setTotalAmount_H(ii.getAmount());
			//税额
			ici.setTotalTaxAmount_H(ii.getTax());
			//价税合计
			ici.setTotalAdValorem_H(ii.getAmountTax());
			//款项类型
			CostTypeInfo costType = (CostTypeInfo) ii.get("costType");
			if (costType != null && !"".equals(costType)) {
				ici.setCostType_H(costType);
			}else{
				errorMsg.append("收票单：（编号为："+ii.getNumber()+"）中款项类型字段（DEP）为空，请查看！\n");
				logger.error("收票单：（编号为："+ii.getNumber()+"）中款项类型字段（DEP）为空，请查看！\n");
			}
			//期次
			String periodStr = "第";
			if (ii.get("periodNumber") != null && !"".equals(ii.get("periodNumber").toString())) {
				ici.setPeriodNumber_H(Integer.parseInt(ii.get("periodNumber").toString()));
				periodStr = periodStr+ii.get("periodNumber").toString()+"期";
			}
			//摘要
			ici.setDescripiton_H(tenantContractInfo.getNumber()+costType.getName()+periodStr);
			/*
			 * 分录信息
			 * TODO 预留
			 */
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ici;
	}

	/**
	 * 封装销项开票单对象
	 * @param mi	开票单
	 * @param errorMsg 错误提示信息
	 * @param entries	开票单分录
	 * @return	销项开票单中间单据
	 */
	private SalesInvoiceBillInfo getSalsInvoiceBill(MakeInvoiceInfo mi, StringBuffer errorMsg, MakeInvoiceEntryCollection entries) {
		//结果集承载对象·销项开票单
		SalesInvoiceBillInfo sii = new SalesInvoiceBillInfo();
		try {
			//合同编号
			String contractNumber = (String)entries.get(0).get("contractNumber");
			if (contractNumber != null && !"".equals(contractNumber)) {
				//合同
				TenantContractCollection collection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where number = '"+contractNumber+"'");
				if (collection.size() > 0) {
					TenantContractInfo tenantContractInfo = collection.get(0);
					sii.setContractNumber(tenantContractInfo);
					//根据合同信息填充是否起租、是否出表、是否封包
					tenantStatus status = tenantContractInfo.getStatus();
					if ("2".equals(status.getValue())) {//起租
						sii.setIsStart(true);
					}
					if (tenantContractInfo.getExportDate() != null) {
						sii.setIsExport(true);
					}
					if (tenantContractInfo.getPackageDate() != null) {
						sii.setIsPackage(true);
					}
				}else{
					errorMsg.append("开票单：（编号为："+mi.getNumber()+"）中的合同（编号为："+contractNumber+"）在系统中未找到，请查看！\n");
					logger.error("开票单：（编号为："+mi.getNumber()+"）中的合同（编号为："+contractNumber+"）在系统中未找到，请查看！\n");
				}
				//合同对象
			}else{
				errorMsg.append("开票单：（编号为："+mi.getNumber()+"）中合同编号字段（DEP）为空，请查看！\n");
				logger.error("开票单：（编号为："+mi.getNumber()+"）中合同编号字段（DEP）为空，请查看！\n");
			}
			//公司
			sii.setCompanyID(mi.getCompany());
			//发票类型
			sii.setInvoiceType(mi.getInvoiceType());
			//开票名称
			sii.setInvoiceName(mi.getReceiveCompany());
			//纳税人识别号
			sii.setTaxpayerNumber(mi.getTaxNumber());
			//开票日期
			sii.setInvoiceDate(mi.getApplicateDate());
			//发票代码
			sii.setInvoiceTypeCode(mi.getInvoiceNumber());
			//发票号
			sii.setInvoiceNumber(mi.getInvoiceNo());
			//不含税金额
			sii.setTotalAmount_H(mi.getNoTaxAmtTotal());
			//税额
			sii.setTotalTaxAmount_H(mi.getTaxAmtTotal());
			//价税合计
			sii.setTotalAdValorem_H(mi.getPriceTaxTotal());
			/*
			 * 分录信息
			 */
			for (int i = 0; i < entries.size(); i++) {
				//开票单分录
				MakeInvoiceEntryInfo miei = entries.get(i);
				//销项开票单分录
				SalesInvoiceBillEntryInfo sibei = new SalesInvoiceBillEntryInfo();
				//金额
				sibei.setTotalAmount(miei.getNoTaxAmt());
				//税额
				sibei.setTotalTaxAmount(miei.getTaxAmt());
				//价税合计
				sibei.setTotalAdValorem(miei.getPriceTax());
				//款项类型
				String costType = (String)miei.get("costType");
				if (costType != null && !"".equals(costType)) {
					CostTypeCollection collection = CostTypeFactory.getRemoteInstance().getCostTypeCollection("where name = '"+costType+"'");
					if (collection.size() > 0) {
						sibei.setCostType(collection.get(0));
					}else{
						errorMsg.append("开票单：（编号为："+mi.getNumber()+"）中的款项类型（名称为："+costType+"）在系统中未找到，请查看！\n");
						logger.error("开票单：（编号为："+mi.getNumber()+"）中的款项类型（名称为："+costType+"）在系统中未找到，请查看！\n");
					}
				}else{
					errorMsg.append("开票单：（编号为："+mi.getNumber()+"）中分录序号为"+miei.getSeq()+"的记录中款项类型字段（DEP）为空，请查看！\n");
					logger.error("开票单：（编号为："+mi.getNumber()+"）中分录序号为"+miei.getSeq()+"的记录中款项类型字段（DEP）为空，请查看！\n");
				}
				//期次
				if (miei.get("periodNumber") != null && !"".equals(miei.get("periodNumber").toString())) {
					sibei.setPeriodNumber(new BigDecimal(miei.get("periodNumber").toString()));
				}
				//摘要
				sibei.setDescripiton(miei.getProduceName());
				//添加分录
				sii.getEntry().add(sibei);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		//返回结果
		return sii;
	}
}
