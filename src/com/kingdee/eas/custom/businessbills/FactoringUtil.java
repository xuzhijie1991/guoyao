package com.kingdee.eas.custom.businessbills;

import java.math.BigDecimal;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.CusParamCollection;
import com.kingdee.eas.custom.CusParamFactory;
import com.kingdee.eas.custom.bills.PaymentManagementCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntry;
import com.kingdee.eas.custom.bills.PaymentManagementEntryCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryFactory;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.PreVerifyCollection;
import com.kingdee.eas.custom.bills.PreVerifyEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyEntryInfo;
import com.kingdee.eas.custom.bills.PreVerifyFactory;
import com.kingdee.eas.custom.bills.PreVerifyRedCollection;
import com.kingdee.eas.custom.bills.PreVerifyRedEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyRedEntryInfo;
import com.kingdee.eas.custom.bills.PreVerifyRedFactory;
import com.kingdee.eas.custom.bills.RevVerifyCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntry;
import com.kingdee.eas.custom.bills.RevVerifyEntryInfo;
import com.kingdee.eas.custom.bills.RevVerifyFactory;
import com.kingdee.eas.custom.bills.RevVerifyRedCollection;
import com.kingdee.eas.custom.bills.RevVerifyRedEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyRedEntryInfo;
import com.kingdee.eas.custom.bills.RevVerifyRedFactory;

public class FactoringUtil {
	private final static String COSTTYPE = "IBUAAAAY1+gda64P";
	private final static String COSTTYPE_R = "IBUAAAAY1+kda64P";
	
	public static BigDecimal caculateENoClaimAmount(Context ctx, String enumber) throws Exception {
		//
		BigDecimal ENoClaimAmount = BigDecimal.ZERO;
		//
		RevVerifyCollection revVerifyCollection = null;
		String revVerifySQL = "select ReceiptAmount,SumClaimAmount where ENumber='"+ enumber +"'";
		if(ctx == null) {
			revVerifyCollection = RevVerifyFactory.getRemoteInstance().getRevVerifyCollection(revVerifySQL);
		} else {
			revVerifyCollection = RevVerifyFactory.getLocalInstance(ctx).getRevVerifyCollection(revVerifySQL);
		}
		if(revVerifyCollection.size() == 0) return ENoClaimAmount;
		//
		ENoClaimAmount = ENoClaimAmount.add(revVerifyCollection.get(0).getReceiptAmount());
		ENoClaimAmount = ENoClaimAmount.subtract(revVerifyCollection.get(0).getSumClaimAmount());
		return ENoClaimAmount;
	}
	
	public static BigDecimal[] caculateReturnAmount(Context ctx, String enumber) throws Exception {
		//
		BigDecimal returnAmount = BigDecimal.ZERO;
		BigDecimal cAmount = BigDecimal.ZERO;
		BigDecimal dAmount = BigDecimal.ZERO;
		BigDecimal fAmount = BigDecimal.ZERO;
		BigDecimal gAmount = BigDecimal.ZERO;
		BigDecimal hAmount = BigDecimal.ZERO;
		// C
		RevVerifyCollection revVerifyCollection = null;
		String revVerifySQL = "select entrys.* where ENumber='"+ enumber +"'";
		if(ctx == null) {
			revVerifyCollection = RevVerifyFactory.getRemoteInstance().getRevVerifyCollection(revVerifySQL);
		} else {
			revVerifyCollection = RevVerifyFactory.getLocalInstance(ctx).getRevVerifyCollection(revVerifySQL);
		}
		if(revVerifyCollection.size() == 0) return null;
		for(int i = 0; i < revVerifyCollection.get(0).getEntrys().size(); i ++) {
			RevVerifyEntryInfo entry = revVerifyCollection.get(0).getEntrys().get(i);
			if(entry.getCostTyoe() != null && COSTTYPE.equals(entry.getCostTyoe().getId().toString())
					&& entry.getClaimAmount() != null && entry.getClaimAmount().compareTo(BigDecimal.ZERO) > 0) {
				cAmount = cAmount.add(entry.getClaimAmount());
			}
		}
		// D
		RevVerifyRedCollection revVerifyRedCollection = null;
		String revVerifyRedSQL = "select entrys.* where ENumber='"+ enumber +"'";
		if(ctx == null) {
			revVerifyRedCollection = RevVerifyRedFactory.getRemoteInstance().getRevVerifyRedCollection(revVerifyRedSQL);
		} else {
			revVerifyRedCollection = RevVerifyRedFactory.getLocalInstance(ctx).getRevVerifyRedCollection(revVerifyRedSQL);
		}
		for(int i = 0; i < revVerifyRedCollection.size(); i ++) {
			RevVerifyRedEntryCollection redEntrys = revVerifyRedCollection.get(i).getEntrys();
			for(int k = 0; k < redEntrys.size(); k ++) {
				RevVerifyRedEntryInfo entry = redEntrys.get(k);
				if(entry.getCostTyoe() != null && COSTTYPE.equals(entry.getCostTyoe().getId().toString())
						&& entry.getClaimAmount() != null && entry.getClaimAmount().compareTo(BigDecimal.ZERO) > 0) {
					dAmount = dAmount.add(entry.getClaimAmount());
				}
			}
		}
		// F
		PreVerifyCollection preVerifyCollection = null;
		String preVerifySQL = "select entrys.* where ENumber='"+ enumber +"'";
		if(ctx == null) {
			preVerifyCollection = PreVerifyFactory.getRemoteInstance().getPreVerifyCollection(preVerifySQL);
		} else {
			preVerifyCollection = PreVerifyFactory.getLocalInstance(ctx).getPreVerifyCollection(preVerifySQL);
		}
		for(int i = 0; i < preVerifyCollection.size(); i ++) {
			PreVerifyEntryCollection entrys = preVerifyCollection.get(i).getEntrys();
			for(int k = 0; k < entrys.size(); k ++) {
				PreVerifyEntryInfo entry = entrys.get(k);
				if(entry.getCostTyoe() != null && COSTTYPE.equals(entry.getCostTyoe().getId().toString())
						&& entry.getClaimAmount() != null && entry.getClaimAmount().compareTo(BigDecimal.ZERO) < 0) {
					fAmount = fAmount.add(entry.getClaimAmount());
				}
			}
		}
		// G
		PreVerifyRedCollection preVerifyRedCollection = null;
		String preVerifyRedSQL = "select entrys.* where ENumber='"+ enumber +"'";
		if(ctx == null) {
			preVerifyRedCollection = PreVerifyRedFactory.getRemoteInstance().getPreVerifyRedCollection(preVerifyRedSQL);
		} else {
			preVerifyRedCollection = PreVerifyRedFactory.getLocalInstance(ctx).getPreVerifyRedCollection(preVerifyRedSQL);
		}
		for(int i = 0; i < preVerifyRedCollection.size(); i ++) {
			PreVerifyRedEntryCollection entrys = preVerifyRedCollection.get(i).getEntrys();
			for(int k = 0; k < entrys.size(); k ++) {
				PreVerifyRedEntryInfo entry = entrys.get(k);
				if(entry.getCostTyoe() != null && COSTTYPE.equals(entry.getCostTyoe().getId().toString())
						&& entry.getClaimAmount() != null && entry.getClaimAmount().compareTo(BigDecimal.ZERO) > 0) {
					gAmount = gAmount.add(entry.getClaimAmount());
				}
			}
		}
		// H
		PaymentManagementEntryCollection paymentManagementEntryCollection = null;
		String paymentManagementSQL = "select * where recebanknumber='"+ enumber +"'";
		if(ctx == null) {
			paymentManagementEntryCollection = PaymentManagementEntryFactory.getRemoteInstance().getPaymentManagementEntryCollection(paymentManagementSQL);
		} else {
			paymentManagementEntryCollection = PaymentManagementEntryFactory.getLocalInstance(ctx).getPaymentManagementEntryCollection(paymentManagementSQL);
		}
		for(int i = 0; i < paymentManagementEntryCollection.size(); i ++) {
			PaymentManagementEntryInfo entry = paymentManagementEntryCollection.get(i);
			if(entry.getCostType() != null && COSTTYPE_R.equals(entry.getCostType().getId().toString())
					&& entry.getPayAmount() != null && entry.getPayAmount().compareTo(BigDecimal.ZERO) > 0) {
				hAmount = hAmount.add(entry.getPayAmount());
			}
		}
		//
		returnAmount = returnAmount.add(cAmount).add(dAmount).add(fAmount).add(gAmount).subtract(hAmount);
		return new BigDecimal[]{cAmount,dAmount,fAmount,gAmount,hAmount,returnAmount};
	}
	
	public static boolean isEnableFactoring(Context ctx) {
		try {
			String value = getParamValueByKey(ctx, "factoring_enable");
			if("Y".equals(value)) {
				return true;
			}
			return false;
		} catch (Exception ex) {
			return false;
		}
	}

	public static int generateChangeManageVoucherSize(Context ctx) {
		int size;
		try {
			String value = getParamValueByKey(ctx, "GenerateChangeManageVoucherSize");
			size = Integer.parseInt(value);
			return size;
		} catch (Exception ex) {
			return size = 50;
		}
		}
	public static int generateRentCreationVoucherSize(Context ctx) {
		int size;
		try {
			String value = getParamValueByKey(ctx, "GenerateRentCreationVoucherSize");
			size = Integer.parseInt(value);
			return size;
		} catch (Exception ex) {
			return size = 20;
		}
}
	public static int generatePaymentManagementVoucherSize(Context ctx) {
		int size;
		try {
			String value = getParamValueByKey(ctx, "GeneratePaymentManagementVoucherSize");
			size = Integer.parseInt(value);
			return size;
		} catch (Exception ex) {
			return size = 50;
		}
}
	public static int generatePayConfirmVoucherSize(Context ctx) {
		int size;
		try {
			String value = getParamValueByKey(ctx, "GeneratePayConfirmVoucherSize");
			size = Integer.parseInt(value);
			return size;
		} catch (Exception ex) {
			return size = 50;
		}
}
	public static int generateRevVerifyVoucherSize(Context ctx) {
		int size;
		try {
			String value = getParamValueByKey(ctx, "GenerateRevVerifyVoucherSize");
			size = Integer.parseInt(value);
			return size;
		} catch (Exception ex) {
			return size = 50;
		}
	}
	
	private static String getParamValueByKey(Context ctx, String key) throws BOSException, EASBizException {
		EntityViewInfo viewInfo = new EntityViewInfo();  
		viewInfo.setFilter(new FilterInfo());
        viewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("number", key, CompareType.EQUALS));
        viewInfo.getSelector().add(new SelectorItemInfo("id"));
        viewInfo.getSelector().add(new SelectorItemInfo("simpleName"));
        CusParamCollection coll;
        if(ctx != null) {
        	coll = CusParamFactory.getLocalInstance(ctx).getCusParamCollection(viewInfo);
		} else {
			coll = CusParamFactory.getRemoteInstance().getCusParamCollection(viewInfo);
		}
        if(coll.size() == 0) return null;
        return coll.get(0).getSimpleName();
	}
	
	public static String getBizTypeNumberByContractId(Context ctx, String contractId) throws BOSException, EASBizException {
		EntityViewInfo viewInfo = new EntityViewInfo();  
		viewInfo.setFilter(new FilterInfo());
        viewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("id", contractId, CompareType.EQUALS));
        viewInfo.getSelector().add(new SelectorItemInfo("id"));
        viewInfo.getSelector().add(new SelectorItemInfo("tenBizType.id"));
        viewInfo.getSelector().add(new SelectorItemInfo("tenBizType.number"));
        TenantContractCollection coll;
        if(ctx != null) {
        	coll = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection(viewInfo);
		} else {
			coll = TenantContractFactory.getRemoteInstance().getTenantContractCollection(viewInfo);
		}
        if(coll.size() == 0) return null;
        return coll.get(0).getTenBizType().getNumber();
	}
}
