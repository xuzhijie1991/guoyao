package com.kingdee.eas.custom.businessbills.app;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.*;
import com.kingdee.bos.dao.IObjectValue;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.String;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.InvoiceTypeEnum;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.util.FileToBinaryHelper;
import com.kingdee.eas.custom.util.FtpUtil;
import com.kingdee.eas.custom.util.KmConfig;
import com.kingdee.eas.custom.util.QiyesuoHelper;
import com.kingdee.eas.fi.gl.util.StringUitls;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.tm.im.util.ResInvoice4EleasingInterfaceUtil;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.sql.util.StringUtil;
import com.qiyuesuo.sdk.v2.utils.MD5;

public class ReceiptPrintingBillControllerBean extends AbstractReceiptPrintingBillControllerBean
{
    /**
	 * 串号
	 */
	private static final long serialVersionUID = 7339208642391959193L;
	private static Logger logger =  Logger.getLogger("com.kingdee.eas.custom.businessbills.app.ReceiptPrintingBillControllerBean");

	private void afterPrint4isCancelSuccess(Context ctx, ReceiptPrintingBillInfo tsi, 
			InvoiceMappingInfo invoiceMappingInfo, String contractNumber)throws BOSException {
    	JSONObject data = new JSONObject();
    	JSONArray dataArray = new JSONArray();
    	JSONObject dataJson = new JSONObject();
    	dataJson.put("invoiceId", invoiceMappingInfo.getInvoiceTaskId());//开票任务ID
    	dataJson.put("contractNumber", contractNumber);//合同号
    	dataJson.put("taskType","TOVOID");//开票种类·收据 固定值TOVOID
    	dataJson.put("taskStatus", "success");//状态
    	dataJson.put("invoiceNumber",tsi.getNumber());
    	dataJson.put("amount", "");//含税总金额
    	dataJson.put("principal", "");//含税本金，收据不拆本息
    	dataJson.put("interest", "");//含税利息，收据不拆本息
    	dataJson.put("downloadUrl","");//发票预览地址
    	dataJson.put("remark", "");
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	//回传时间2020-07-01
    	dataJson.put("invoiceTime", sdf.format(new Date()));
    	//数组赋值
    	dataArray.add(dataJson);
    	//数据
    	data.put("data", dataArray);
    	//
//    	ResInvoice4EleasingInterfaceUtil.callEleasingInterfaceNoLog(data, ctx);
    	try {
			BizInteractLogHelperFacadeFactory.getLocalInstance(ctx).deal(tsi.getSourceFunction(), null, null, dataArray.toJSONString(), 6);
		} catch (EASBizException e) {
			throw new BOSException("推送业务系统报错(" + data.toJSONString() +")："+e.getMessage());
		}
	}
	
    @Override
    protected void _afterPrint(Context ctx, IObjectValue model)throws BOSException {
    	//合同
    	ReceiptPrintingBillInfo tsi=(ReceiptPrintingBillInfo)model;

    	String contractNumber="找不到合同号";
    	TenantContractCollection tc = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where id='"+tsi.getContractNumber().getId()+"'");
    	if(tc.size()>0){ 
    		contractNumber=tc.get(0).getNumber();
    	}
    	InvoiceMappingInfo invoiceMappingInfo=null;
    	try{
    		InvoiceMappingMoreInvoiceEntryInfo imi = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx).getInvoiceMappingMoreInvoiceEntryInfo("select *,parent.* where ReceiptPrintBillID = '"+tsi.getId()+"'");
    		invoiceMappingInfo =imi.getParent() ;
    	}catch(Exception e){
    		throw new BOSException("找不到映射表"+e.getMessage());
    	}
    	
    	// 判断是否是作废成功的操作
    	boolean isCancelSuccess = tsi.getBoolean("isCancelSuccess");
    	if(isCancelSuccess) {
    		this.afterPrint4isCancelSuccess(ctx, tsi, invoiceMappingInfo, contractNumber);
    		return;
    	}
    	
    	//2022-07-08 luyl 此处做判断，如果几个发票地址为空，则不回传ELeasing系统
    	//downUrl,accViewUrl,cosViewUrl
    	if(StringUtil.isEmpty(tsi.getDownUrl())
    			|| StringUtil.isEmpty(tsi.getAccViewUrl())
    			|| StringUtil.isEmpty(tsi.getCosViewUrl()))
    	{
    		System.out.println(tsi.getNumber() + "getDownUrl,getAccViewUrl,getCosViewUrl为空");
    		return ;
    	}
    	//更新字段
    	SelectorItemCollection sc = new SelectorItemCollection();
    	sc.add(new SelectorItemInfo("currentStatus"));

    	/**
    	 * 回传业务系统2020-02-19  04-01调整位置
    	 */
    	//请求数据
    	JSONObject data = new JSONObject();
    	//数组
    	JSONArray dataArray = new JSONArray();
    	//请求数据
    	JSONObject dataJson = new JSONObject();
    	dataJson.put("invoiceId", invoiceMappingInfo.getInvoiceTaskId());//开票任务ID
    	dataJson.put("contractNumber", contractNumber);//合同号
    	dataJson.put("taskType","REC");//开票种类·收据 固定值REC
    	dataJson.put("taskStatus", "success");//状态
    	dataJson.put("invoiceNumber",tsi.getNumber());
    	dataJson.put("amount", tsi.getAmount());//含税总金额
    	dataJson.put("principal", "0");//含税本金，收据不拆本息
    	dataJson.put("interest", "0");//含税利息，收据不拆本息
    	dataJson.put("downloadUrl",tsi.getDownUrl());//发票预览地址
    	
    	
    	//
    	
    	dataJson.put("remark", "");
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	//回传时间2020-07-01
    	dataJson.put("invoiceTime", sdf.format(new Date()));
    	//数组赋值
    	dataArray.add(dataJson);
    	//数据
    	data.put("data", dataArray);
    	/*
    	 * （只回传一次，即第一次打印的时候）如果已打印，则控制不继续回传
    	 *  @author weishengli
    	 *  @date 2020.04.07
    	 */
    	if(tsi.getPrintNumber() <= 10){
    		if(ctx != null){
    			ctx.put("Type", "收据");
    		}
    		try {
				BizInteractLogHelperFacadeFactory.getLocalInstance(ctx).deal(tsi.getSourceFunction(), null, null, dataArray.toJSONString(), 6);
			} catch (EASBizException e) {
				throw new BOSException("推送业务系统报错(" + data.toJSONString() +")："+e.getMessage());
			}
//    		ResInvoice4EleasingInterfaceUtil.callEleasingInterface(data,ctx);
    	}
    	//更新状态
    	invoiceMappingInfo.setCurrentStatus(InvoiceTypeEnum.RETURN);//当前状态·已返回
    	//数据库更新
    	try{
    		InvoiceMappingFactory.getLocalInstance(ctx).updatePartial(invoiceMappingInfo, sc);
    	}catch(Exception e){
    		throw new BOSException("更新映射表数据出错"+e.getMessage());
    	}
    	super._afterPrint(ctx, model);
    }

    //调用契约锁接口
	@Override
	protected Map _foundDownUrl(Context ctx, Map map) throws BOSException {
		// TODO Auto-generated method stub
		Map backmap=new HashMap();
		//String easpath="D:/KingdeeServer/EAS82/ServerFile/pdf/";//服务上，固定地址
		byte[] pdfby=null;//返回前端的二进制流
		try {
			// TODO Auto-generated method stub
			String url =map.get("url")!=null?map.get("url").toString():null;
	    	String appkey =map.get("appkey")!=null?map.get("appkey").toString():null;
	    	String appsecret =map.get("appsecret")!=null?map.get("appsecret").toString():null;
	    	long category =map.get("category")!=null?Long.parseLong(map.get("category").toString()):0;
	    	long sealId =map.get("sealId")!=null?Long.parseLong(map.get("sealId").toString()):0;
	    	byte[] by=map.get("by")!=null?(byte[])map.get("by"):null;
	    	String easpath =map.get("easpath")!=null?map.get("easpath").toString():null;
	    	String company =map.get("company")!=null?map.get("company").toString():null;
			
	    	if(url==null || appkey==null || appsecret==null || category ==0 || sealId==0){
	    		  return backmap;
	    	}
	    	
			//二进制流转换成文件保存
			String newpdfpath=easpath+System.currentTimeMillis()+".pdf";//新建的pdf文件
			String fileNameNew =FileToBinaryHelper.BinarybyFile(newpdfpath, by);
			System.out.println("服务端保存pdf：" +fileNameNew);
			
			//调用契约锁接口
			Long documentId = QiyesuoHelper.signContract(url, appkey, appsecret, fileNameNew, category, sealId,company);
			System.out.println("Sign Success:" + documentId);
			System.out.println("下载加密前：" + fileNameNew);
			fileNameNew = MD5.toMD5(fileNameNew);
			System.out.println("下载地址加密后：" + fileNameNew);
			//download sealedPDF files
			String pdfFileName = QiyesuoHelper.downloadContract(documentId, easpath , fileNameNew);
			System.out.println("下载成功：" + pdfFileName);

			//将生成的电子文档转换成二进制流
			pdfby=FileToBinaryHelper.FilebyBinary(pdfFileName);
			backmap.put("pdfby", pdfby);//二进流
			backmap.put("pdfname", fileNameNew);//加密后的名称
			System.out.println("返回前端map：" + map.toString());
			
			//删除pdf文件
			FileToBinaryHelper.FileDelete(fileNameNew);
			//FileToBinaryHelper.FileDelete(pdfFileName);
				 
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			backmap.put("mess", e.getMessage());//加密后的名称
		}
		return backmap;
	}
}