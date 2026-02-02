package com.kingdee.eas.tm.im.util;

import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.custom.basedata.BizTypeInfo;
import com.kingdee.eas.custom.basedata.CostTypeInfo;

/**
 * 开票内容数据字典-新版本开票兼容改造
 * @author weishengli
 * @date 2020-10-21
 */
public class EleasingInvoiceHandlerUtilDataDic {
	
	/*********************************************************PART 3 基础资料映射（非中间表）********************START*****************************************/	
	/**
	 * 开票类型映射
	 * @param invoiceBizTypeStr
	 * @return
	 */
	public static String getInvoiceBizType(String invoiceBizTypeStr) {
		String invoiceBizTypeName = "";
		if ("INV".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "开发票";
		}else if ("REC".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "开收据";
		}else if ("REVO".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "撤销";
		}else if ("REDRU".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "红冲";
		}else if ("TOVOID".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "作废";
		}
		return invoiceBizTypeName;
	}

	/**
	 * 发票类型映射
	 * @param invoiceTypeStr
	 * @return
	 */
	public static String getInvoiceTypeString(String invoiceTypeStr) {
		//默认为普通发票
		String invoiceType = "增值税普通发票";
		if ("VATOI".equals(invoiceTypeStr)) {
			invoiceType = "增值税普通发票";
		}else if ("VATSI".equals(invoiceTypeStr)) {
			invoiceType = "增值税专用发票";
		}else if ("VATOEI".equals(invoiceTypeStr)) {
			invoiceType = "增值税普通电子发票";
		}else if ("DVATSI".equals(invoiceTypeStr)) {
			invoiceType = "数电票(增值税专用发票)";
		}else if ("DINVOCE".equals(invoiceTypeStr)) {
			invoiceType = "数电票(普通发票)";
		}
		return invoiceType;
	}

	/**
	 * 款项类型映射
	 * @param costTypeStr
	 * @return
	 */
	public static CostTypeInfo getCostType(String costTypeStr) {
		CostTypeInfo cti = new CostTypeInfo();
		if ("AR".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY19oda64P"));
			cti.setName("应收账款金额");
		}else if ("PP".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+Mda64P"));
			cti.setName("留购价款");
		}else if ("FP".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+Qda64P"));
			cti.setName("首付款");
		}else if ("OI".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+Uda64P"));
			cti.setName("其他收入");
		}else if ("RE".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+Yda64P"));
			cti.setName("租金");
		}else if ("PI".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+cda64P"));
			cti.setName("罚息");
		}else if ("CIA".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+gda64P"));
			cti.setName("预收");
		}else if ("REF".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+kda64P"));
			cti.setName("退款");
		}else if ("BO".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY19sda64P"));
			cti.setName("保证金");
		}else if ("SC".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY19wda64P"));
			cti.setName("手续费");
		}else if ("EF".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY190da64P"));
			cti.setName("设备款");
		}else if ("OE".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY194da64P"));
			cti.setName("其他支出");
		}else if ("IPI".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY198da64P"));
			cti.setName("保险费收入");
		}else if ("IPE".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+Ada64P"));
			cti.setName("保险费支出");
		}else if ("RI".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+Eda64P"));
			cti.setName("返利收入");
		}else if ("CF".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAY1+Ida64P"));
			cti.setName("咨询费");
		}else if ("CGR".equals(costTypeStr)) {
			cti.setId(BOSUuid.read("IBUAAAAgDUYda64P"));
			cti.setName("或有租金");
		}
		return cti;
	}

	/**
	 * 业务类型映射
	 * @param bizTypeStr
	 * @return
	 */
	public static BizTypeInfo getBizType(String bizTypeStr) {
		BizTypeInfo bti = new BizTypeInfo();
		if ("CL".equals(bizTypeStr)) {
			bti.setId(BOSUuid.read("IBUAAAAJ26am5pt4"));
			bti.setName("委贷");
		}else if ("F".equals(bizTypeStr)) {
			bti.setId(BOSUuid.read("IBUAAAAJ26em5pt4"));
			bti.setName("保理");
		}else if ("DR".equals(bizTypeStr)) {
			bti.setId(BOSUuid.read("IBUAAAAJmQim5pt4"));
			bti.setName("直租");
		}else if ("LB".equals(bizTypeStr)) {
			bti.setId(BOSUuid.read("IBUAAAAJxACm5pt4"));
			bti.setName("回租");
		}else if ("OL".equals(bizTypeStr)) {
			bti.setId(BOSUuid.read("IBUAAAAlpLim5pt4"));
			bti.setName("经营租赁");
		}
		return bti;
	}
	/*********************************************************PART 3 基础资料映射（非中间表）********************END*****************************************/	
}
