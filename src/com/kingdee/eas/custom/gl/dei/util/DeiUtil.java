package com.kingdee.eas.custom.gl.dei.util;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.commons.codec.binary.Base64;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.bos.framework.IDynamicObject;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.cp.bc.BizAccountBillFactory;
import com.kingdee.eas.cp.bc.ExpenseAccountBillInfo;
import com.kingdee.eas.cp.bc.IBizAccountBill;
import com.kingdee.eas.cp.bc.IExpenseAccountBill;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade;
import com.kingdee.eas.tm.im.IMakeInvoice;
import com.kingdee.eas.tm.im.IMakeInvoiceReq;
import com.kingdee.eas.tm.im.InvoiceBillStatus;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceReqEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqFactory;
import com.kingdee.eas.tm.im.MakeInvoiceReqInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqStatusEnum;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.StringUtils;

public class DeiUtil {

	public static void checkMakeInvoiceReqLegel(Context ctx, String billId)
			throws BOSException {
		if (StringUtils.isEmpty(billId)) {
			throw new BOSException("单据ID为空");
		}
		IMakeInvoiceReq instance = null;
		if (ctx == null) {
			instance = MakeInvoiceReqFactory.getRemoteInstance();
		} else {
			instance = MakeInvoiceReqFactory.getLocalInstance(ctx);
		}
		String oql = "select number, status, isPushXHExt, invoiceTypeExt where id = '"
				+ billId + "'";
		MakeInvoiceReqInfo billInfo = instance.getMakeInvoiceReqCollection(oql)
				.get(0);
		if (billInfo != null) {
			MakeInvoiceReqStatusEnum status = billInfo.getStatus();
			String billno = billInfo.getNumber();
			String isPushed = billInfo.getString("isPushXHExt");
			if ("是".equals(isPushed)) {
				// 已经推送星瀚
				throw new BOSException(billno + "推送失败：已经推送星瀚");
			}
			String invoiceType = billInfo.getString("invoiceTypeExt");
			if ("08xdp".equals(invoiceType) || "10xdp".equals(invoiceType)) {

			} else {
				throw new BOSException(billno + "推送失败：只能推送数电票");
			}
			if (!MakeInvoiceReqStatusEnum.AUDITED.equals(status)) {
				// 如果未审核
				throw new BOSException(billno + "推送失败：状态未审核");
			}
			// 收票手机或者邮箱必须有一个

		} else {
			throw new BOSException(billId + "推送失败：未找到对应的单据");
		}
	}

	public static void checkMakeInvoiceLegel(Context ctx, String billId)
			throws BOSException {
		if (StringUtils.isEmpty(billId)) {
			throw new BOSException("单据ID为空");
		}
		IMakeInvoice instance = null;
		if (ctx == null) {
			instance = MakeInvoiceFactory.getRemoteInstance();
		} else {
			instance = MakeInvoiceFactory.getLocalInstance(ctx);
		}
		String oql = "select number, status, isPushXHExt, invoiceTypeExt, isRedVoice where id = '"
				+ billId + "'";
		MakeInvoiceInfo billInfo = instance.getMakeInvoiceCollection(oql)
				.get(0);
		if (billInfo != null) {
			InvoiceBillStatus status = billInfo.getStatus();
			String billno = billInfo.getNumber();
			String isPushed = billInfo.getString("isPushXHExt");
			if ("是".equals(isPushed)) {
				// 已经推送星瀚
				throw new BOSException(billno + "推送失败：已经推送星瀚");
			}
			String invoiceType = billInfo.getString("invoiceTypeExt");
			if ("08xdp".equals(invoiceType) || "10xdp".equals(invoiceType)) {

			} else {
				throw new BOSException(billno + "推送失败：只能推送数电票");
			}
			boolean isRedVoice = billInfo.isIsRedVoice();
			if (isRedVoice) {
				throw new BOSException(billno + "推送失败：红冲开票单不支持");
			}
			if (!InvoiceBillStatus.MAKED.equals(status)) {
				// 如果未开票
				throw new BOSException(billno + "推送失败：状态未开票");
			}
		} else {
			throw new BOSException("未找到对应的单据，单据ID：" + billId);
		}
	}

	public static JSONObject parseJsonOfWithDraw(Context ctx, String billId)
			throws BOSException {
		JSONObject jsonObj = new JSONObject();
		IMakeInvoiceReq instance = null;
		if (ctx == null) {
			instance = MakeInvoiceReqFactory.getRemoteInstance();
		} else {
			instance = MakeInvoiceReqFactory.getLocalInstance(ctx);
		}
		String oql = "select number, company.number\n" + "where id = '"
				+ billId + "'";
		MakeInvoiceReqInfo billInfo = instance.getMakeInvoiceReqCollection(oql)
				.get(0);
		if (billInfo != null) {
			jsonObj.put("orgCode", billInfo.getCompany().getNumber());
			jsonObj.put("serialNos", billInfo.getNumber());
		}
		return jsonObj;
	}

	public static JSONObject parseJsonOfMakeInvoice(Context ctx, String billId)
			throws BOSException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMd");
		JSONObject jsonObj = new JSONObject();
		MakeInvoiceInfo billInfo = null;
		IMakeInvoice instance = null;
		if (ctx == null) {
			instance = MakeInvoiceFactory.getRemoteInstance();
		} else {
			instance = MakeInvoiceFactory.getLocalInstance(ctx);
		}
		String oql = "select id, number, blueVoiceNum, invoiceSn, invoiceNo, redVoiceRemark\n"
				+ " where id = '" + billId + "'";
		billInfo = instance.getMakeInvoiceCollection(oql).get(0);
		if (billInfo != null) {
			jsonObj.put("invoiceNo", billInfo.getInvoiceNo());
			// jsonObj.put("orderNo", sdf.format(new Date()) +
			// System.currentTimeMillis());
			jsonObj.put("orderNo", "REDCONF" + System.currentTimeMillis());
			jsonObj
					.put("redReason",
							getRedReason(billInfo.getRedVoiceRemark()));
		} else {
			throw new BOSException("未找到对应的单据，单据ID：" + billId);
		}
		return jsonObj;
	}


	public static String getDecodeBase64(Context ctx, String data)
			throws BOSException, UnsupportedEncodingException {
		if (StringUtils.isEmpty(data)) {
			return null;
		}
		ICommonUtilFacade instance = null;
		if (ctx == null) {
			instance = CommonUtilFacadeFactory.getRemoteInstance();
		} else {
			instance = CommonUtilFacadeFactory.getLocalInstance(ctx);
		}
		JSONObject templateJson = instance.getTemplateJson("DEI_001");
		String charset = templateJson.getString("charset");
		if (StringUtils.isEmpty(charset)) {
			charset = "utf-8";
		}
		String ms = new String(Base64.decodeBase64(data.getBytes(charset)));
		return ms;
	}

	/**
	 * 转换成星瀚的报文格式
	 * 
	 * @param ctx
	 * @param billId
	 *            开票申请单ID
	 * @return
	 * @throws BOSException
	 */
	public static JSONObject parseJsonOfMakeInvoiceReq(Context ctx,
			String billId) throws BOSException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		JSONObject jsonObj = new JSONObject();
		MakeInvoiceReqInfo billInfo = null;
		IMakeInvoiceReq instance = null;
		if (ctx == null) {
			instance = MakeInvoiceReqFactory.getRemoteInstance();
		} else {
			instance = MakeInvoiceReqFactory.getLocalInstance(ctx);
		}
		String oql = "select id, number, company.number, bizDate, priceIncludingTax,\n"
				+ " invoiceTypeExt, recBillComName, taxNumber, bankAccount, accountExt,\n"
				+ "recOrgName, taxNumber, bankAccount, accountExt, address, cellExt\n"
				+ " cellExt, address, entries.priceIncludingTax, entries.id, entries.priceExcludingTax, \n"
				+ "isInTax, entries.tax, abstractName, \n"
				+ "entries.contractNumber, entries.productName, entries.taxRate, entries.specs,\n"
				+ "entries.qty, entries.price, entries.noTaxPrice, entries.unit.name, entries.taxClassificationCode, \n"
				+ "estateNoExt, endDateZLExt, startDateZLExt, areaUnitExt, crossCityLogoExt, estateDetailAdressExt, estateAdressExt\n"
				+ " where id = '" + billId + "'";
		billInfo = instance.getMakeInvoiceReqCollection(oql).get(0);
		if (billInfo != null) {
			jsonObj.put("billno", billInfo.getNumber());
			jsonObj.put("orgCode", billInfo.getCompany().getNumber());
			jsonObj.put("billDate", sdf.format(billInfo.getBizDate()));
			jsonObj.put("totalAmount", billInfo.getPriceExcludingTax());
			jsonObj.put("invoiceType", billInfo.getString("invoiceTypeExt"));
			jsonObj.put("buyerName", billInfo.getRecOrgName());
			jsonObj.put("buyerTaxPayerId", billInfo.getTaxNumber());
			// jsonObj.put("buyerBankAndAccount", billInfo.getBankAccount() + ""
			// + billInfo.getString("accountExt"));
			jsonObj.put("buyerBankAndAccount", billInfo.getBankAccount());
			// jsonObj.put("buyerAddressAndTel", billInfo.getAddress() + "" +
			// billInfo.getString("cellExt"));
			jsonObj.put("buyerAddressAndTel", billInfo.getAddress());
			jsonObj.put("includeTaxFlag", billInfo.isIsInTax() ? "1" : "0");
			
			jsonObj.put("remark", billInfo.getAbstractName());
			
			String contractNo = "";
			// 明细
			JSONArray billDetails = new JSONArray();
			MakeInvoiceReqEntryCollection entries = billInfo.getEntries();
			for (int i = 0; i < entries.size(); i++) {
				JSONObject billDetail = new JSONObject();
				MakeInvoiceReqEntryInfo entryInfo = entries.get(i);
				contractNo = entryInfo.getString("contractNumber");
				// billDetail.put("amount", entryInfo.getPriceIncludingTax());
				billDetail.put("amount", billInfo.isIsInTax() ? entryInfo
						.getPriceIncludingTax() : entryInfo
						.getPriceExcludingTax());
				// billDetail.put("amount", 0.01);
				// billDetail.put("detailId", entryInfo.getId().toString());
				billDetail.put("lineProperty", 2);
				billDetail.put("goodsName", entryInfo.getProductName());
				BigDecimal taxRate = entryInfo.getTaxRate().divide(
						new BigDecimal(100), 2, BigDecimal.ROUND_HALF_UP);
				billDetail.put("taxRate", taxRate);
				billDetail.put("quantity", entryInfo.getQty());
				billDetail.put("units", entryInfo.getUnit() == null ? ""
						: entryInfo.getUnit().getName());
				billDetail.put("specification", entryInfo.getSpecs());
				billDetail.put("revenueCode", entryInfo
						.getTaxClassificationCode());

				// 处理税率0.01尾差特殊情况
				BigDecimal tax = entryInfo.getTax();
				if (tax != null && tax.compareTo(BigDecimal.ZERO) == 0
						&& taxRate.compareTo(BigDecimal.ZERO) != 0) {
					// 如果税额是0
					BigDecimal taxTemp = billDetail.getBigDecimal("amount")
							.divide(taxRate.add(BigDecimal.ONE), 8,
									BigDecimal.ROUND_HALF_UP).multiply(taxRate);

					BigDecimal gz = new BigDecimal("0.01");
					tax = taxTemp.abs().compareTo(gz) == -1 ? gz : taxTemp
							.setScale(2, RoundingMode.DOWN);
				}
//				billDetail.put("taxAmount", tax);
				billDetail.put("price", billInfo.isIsInTax() ? entryInfo
						.getPrice() : entryInfo.getNoTaxPrice());
				billDetails.add(billDetail);
			}
			jsonObj.put("contractNo", contractNo);
			jsonObj.put("billDetail", billDetails);

			JSONObject estateSale = new JSONObject();
			estateSale.put("estateCode", billInfo.getString("estateNoExt"));
			estateSale.put("simpleAddress", billInfo
					.getString("estateAdressExt"));
			estateSale.put("detailAddress", billInfo
					.getString("estateDetailAdressExt"));
			estateSale.put("crossCitySign", billInfo
					.getString("crossCityLogoExt"));
			estateSale.put("areaunit", billInfo.getString("areaUnitExt"));
			estateSale.put("estateId", billInfo.getString("estateNoExt"));

			JSONObject estateLease = new JSONObject();
			estateLease.put("estateCode", billInfo.getString("estateNoExt"));
			estateLease.put("simpleAddress", billInfo
					.getString("estateAdressExt"));
			estateLease.put("detailAddress", billInfo
					.getString("estateDetailAdressExt"));
			estateLease.put("crossCitySign", billInfo
					.getString("crossCityLogoExt"));
			estateLease.put("areaunit", billInfo.getString("areaUnitExt"));
			estateLease.put("estateId", billInfo.getString("estateNoExt"));
			estateLease.put("startLeaseDate", billInfo
					.getString("startDateZLExt"));
			estateLease.put("endLeaseDate", billInfo.getString("endDateZLExt"));

			jsonObj.put("estateSaleInfo", estateSale);
			jsonObj.put("estateLeaseInfo", estateLease);
			JSONObject extJson = new JSONObject();
			extJson.put("shkd_makeinvoicestatus", 10);
			jsonObj.put("extJson", extJson);
		} else {
			throw new BOSException("未找到对应的单据，单据ID：" + billId);
		}
		JSONObject templateJson = CommonUtilFacadeFactory.getLocalInstance(ctx)
				.getTemplateJson("BILL_PUSH_001");
		jsonObj.putAll(templateJson);
		return jsonObj;
	}

	public static JSONObject parseJsonOfRedConfirmBill(Context ctx,
			String billId, String reason) throws BOSException {
		JSONObject jsonObj = new JSONObject();
		MakeInvoiceInfo billInfo = null;
		IMakeInvoice instance = null;
		if (ctx == null) {
			instance = MakeInvoiceFactory.getRemoteInstance();
		} else {
			instance = MakeInvoiceFactory.getLocalInstance(ctx);
		}
		String oql = "select id, invoiceSn, invoiceNo, invoiceTypeExt where id = '"
				+ billId + "'";
		billInfo = instance.getMakeInvoiceCollection(oql).get(0);
		if (billInfo != null) {
			jsonObj.put("orderNo", "REDCONF" + System.currentTimeMillis());
			jsonObj.put("invoiceNo", billInfo.getInvoiceNo());
			// jsonObj.put("invoiceType", billInfo.getString("invoiceTypeExt"));
			jsonObj
					.put("redReason",
							getRedReason(billInfo.getRedVoiceRemark()));
		}
		return jsonObj;

	}

	public static String transInvoiceType(String invoiceType) {
		if ("08xdp".equals(invoiceType) || "10xdp".equals(invoiceType)) {
			// 数电票专用发票或者普票
			invoiceType = "2";
		}
		return invoiceType;
	}

	public static boolean isDeiType(String invoiceType) {
		if ("08xdp".equals(invoiceType) || "10xdp".equals(invoiceType)) {
			return true;
		}
		return false;
	}

	public static String getRedReason(String invoiceBizTypeStr) {
		String redReasonVal = "2";
		if ("销货退回".equals(invoiceBizTypeStr)) {
			redReasonVal = "1";
		} else if ("服务终止".equals(invoiceBizTypeStr)) {
			redReasonVal = "3";
		} else if ("销售折让".equals(invoiceBizTypeStr)) {
			redReasonVal = "4";
		}
		return redReasonVal;
	}

	public static void isDei(ArrayList selectedIdValues) throws BOSException {
		// TODO Auto-generated method stub
		if (selectedIdValues == null || selectedIdValues.size() == 0) {
			return;
		}
		Set<String> deiInvoice = new HashSet<String>();
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("number"));
		sic.add(new SelectorItemInfo("invoiceTypeExt"));
		try {
			IDynamicObject instance = DynamicObjectFactory.getRemoteInstance();
			for (int i = 0; i < selectedIdValues.size(); i++) {
				String billId = selectedIdValues.get(i).toString();
				BOSUuid uuid = BOSUuid.read(billId);
				String s = "";
				IObjectValue objectValue = instance.getValue(uuid.getType(),
						new ObjectUuidPK(billId), sic);
				// MakeInvoiceInfo info = instance.getMakeInvoiceCollection(
				// "select number, invoiceTypeExt where id = '" + billId +
				// "'").get(0);
				if (objectValue != null
						&& isDeiType(objectValue.getString("invoiceTypeExt"))) {
					deiInvoice.add(objectValue.getString("number"));
				}
			}
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (deiInvoice.size() > 0) {
			throw new BOSException("操作失败，存在数电票的记录" + deiInvoice.toString());
		}
	}

	public static void isDei(String billId) throws BOSException {
		// TODO Auto-generated method stub
		if (StringUtils.isEmpty(billId)) {
			return;
		}
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("number"));
		sic.add(new SelectorItemInfo("invoiceTypeExt"));
		IObjectValue objectValue = null;
		try {
			IDynamicObject instance = DynamicObjectFactory.getRemoteInstance();
			BOSUuid uuid = BOSUuid.read(billId);
			objectValue = instance.getValue(uuid.getType(), new ObjectUuidPK(
					billId), sic);
			// MakeInvoiceInfo info = instance.getMakeInvoiceCollection(
			// "select number, invoiceTypeExt where id = '" + billId +
			// "'").get(0);
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (objectValue != null
				&& isDeiType(objectValue.getString("invoiceTypeExt"))) {
			throw new BOSException("操作失败，当前记录为数电票");
		}
	}

}
