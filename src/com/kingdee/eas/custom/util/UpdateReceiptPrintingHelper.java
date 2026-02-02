package com.kingdee.eas.custom.util;

import java.io.FileNotFoundException;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.util.UuidException;

public class UpdateReceiptPrintingHelper {
	/**
	  * 根据收据打印单id更新下载url的值
	  */
	 public static String updateUrlToReceiptPrintingBill(String billid, String url,String viewur) throws FileNotFoundException {
		 String  reult="";
		 if(billid!=null){
			 try {
				ReceiptPrintingBillCollection recoll= ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("select * where id ='"+billid+"'");
				if(recoll.size()>0){
					ReceiptPrintingBillInfo reInfo=recoll.get(0);
					reInfo.setDownUrl(url);
					reInfo.setCosViewUrl(viewur);
					ReceiptPrintingBillFactory.getRemoteInstance().update(new ObjectUuidPK(BOSUuid.read(reInfo.getId().toString())),reInfo);
					reult="成功";
				}
				
			} catch (BOSException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				reult=e.getMessage();
			} catch (EASBizException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				reult=e.getMessage();
			} catch (UuidException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				reult=e.getMessage();
			}
		 }
		 return reult;
	 }
	 
	 /**
	  * 根据收据打印单id更新记账url的值
	  */
	 public static String updateAccUrlToReceiptPrintingBill(String billid, String url) throws FileNotFoundException {
		 String  reult="";
		 if(billid!=null){
			 try {
				ReceiptPrintingBillCollection recoll= ReceiptPrintingBillFactory.getRemoteInstance().getReceiptPrintingBillCollection("select * where id ='"+billid+"'");
				if(recoll.size()>0){
					ReceiptPrintingBillInfo reInfo=recoll.get(0);
					reInfo.setAccViewUrl(url);
					ReceiptPrintingBillFactory.getRemoteInstance().update(new ObjectUuidPK(BOSUuid.read(reInfo.getId().toString())),reInfo);
					reult="成功";
				}
				
			} catch (BOSException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				reult=e.getMessage();
			} catch (EASBizException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				reult=e.getMessage();
			} catch (UuidException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				reult=e.getMessage();
			}
		 }
		 return reult;
	 }
	 
}
