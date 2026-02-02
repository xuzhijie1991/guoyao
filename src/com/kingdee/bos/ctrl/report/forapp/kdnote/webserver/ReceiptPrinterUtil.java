package com.kingdee.bos.ctrl.report.forapp.kdnote.webserver;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.log4j.Logger;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfCopy;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfSmartCopy;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.custom.businessbills.IReceiptPrintingBill;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.eas.custom.businessbills.client.ReceiptPrintingBillListUI;
import com.kingdee.eas.custom.util.UtilClass;

public class ReceiptPrinterUtil {
//guoyaoS1g2p1_202210121
	
	private static final Logger logger = CoreUIObject.getLogger(ReceiptPrinterUtil.class);
	/**
     * 更新编号和业务日期
     * @author weishengli
     * @date 2020-03-12 11:30
     * @param 收据ID
     * @param currentDate	当天
     * moved to Util by Kevin Xu 2022-07-15
     */
    public static void updataNumberAndBizDate(com.kingdee.bos.Context ctx,IReceiptPrintingBill pReceiptPrintingBillInstance, String id, Date currentDate) 
    {
    	//called by Client from ReceiptPrintingBillListUI/invokePrintFunction
    	//called by Server from PrintingBillFacadeControllerBean/sPrintOneReceipt
    	
    	try {
    		//收据集合
    		ReceiptPrintingBillCollection receiptPrintingBillCollection = pReceiptPrintingBillInstance.getReceiptPrintingBillCollection("select *,companyID.* where id = '"+id+"'");
    		if(receiptPrintingBillCollection.size() > 0){
    			//收据对象
    			ReceiptPrintingBillInfo receiptPrintingBillInfo = receiptPrintingBillCollection.get(0);
    			//更新之前判断是否打印，如果已有打印，则单据编号不再重新生成
    			boolean isPrint = receiptPrintingBillInfo.isIsPrint();
    			if(!isPrint){
    				/*
    				 * 如果之前未打印-则先回收编码
    				 */
    				 /*ICodingRuleManager iCodingRuleManager = CodingRuleManagerFactory.getRemoteInstance();
    				 iCodingRuleManager.recycleNumber(receiptPrintingBillInfo, receiptPrintingBillInfo.getCompanyID().getId().toString(), receiptPrintingBillInfo.getNumber()); */
    				//提示信息
    				/*boolean alertReturn = UtilClass.alertReturn("是否确认打印，如果确认且之前未打印过，则会按照当天时间更新对应的编号以及业务日期...");
    				if(alertReturn){*/
    					logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·开始...");
    					//新编号
    					CompanyOrgUnitInfo company = receiptPrintingBillInfo.getCompanyID();
    					String newNumber = UtilClass.getNewNumber(ctx, receiptPrintingBillInfo,company);
    					//数据库更新
    					receiptPrintingBillInfo.setNumber(newNumber);
    					receiptPrintingBillInfo.setBizDate(currentDate);
    					//更新字段
    					SelectorItemCollection sc=new SelectorItemCollection();
    					sc.add("number");
    					sc.add("bizDate");
    					pReceiptPrintingBillInstance.updatePartial(receiptPrintingBillInfo, sc);
    					logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·成功...");
    				/*}*/
    			}else{
    				logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·取消，该单据已打印，不用重新生成编号及日期...");
    			}
    		}
    		logger.info("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·结束！");
		} catch (Exception e) {
			logger.error("收据打印单[ID:"+id+"]->打印前置操作->更新单据编号与业务日期·失败，原因："+e.getMessage()+"！");
		}
	}
    public static String sUploadPDF(String psSrcFilePath,String psTargetUrl)
    {
    	String rs="";
    	String rsMes="";
    	Document document = new Document(); // 建立文档
    	PdfReader reader = null;
    	FileOutputStream output = null;
		try {
	    	PdfNumber pdfNumber = new PdfNumber(90);
			
			reader = new PdfReader(psSrcFilePath);
			int n = reader.getNumberOfPages(); // 获取源文件的页数
			
			output=new FileOutputStream(psTargetUrl);
			PdfCopy p = new PdfSmartCopy(document,output); // 生成的目标PDF文件
			document.open();
			PdfDictionary pd;
			for(int j=1;j<=n;j++){
				pd = reader.getPageN(j);
				pd.put(PdfName.ROTATE, pdfNumber); // 顺时针旋转90°
			}
			for (int page = 0; page < n; ) {
				p.addPage(p.getImportedPage(reader, ++page));
			}
		} catch (IOException e) {
			rsMes=e.getMessage();
		} // 读取源文件
		catch (DocumentException e) {
			rsMes=e.getMessage();
		}
		finally
		{
			if (document!=null)
				document.close();
			if (reader!=null)
				reader.close();
			if (output!=null)
				try {
					output.close();
				} catch (IOException e) {
				}
		}
		rs+=rsMes;
    	return rs;
    }
    
    
}
