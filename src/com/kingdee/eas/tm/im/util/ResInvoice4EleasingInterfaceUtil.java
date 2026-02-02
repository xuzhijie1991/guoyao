package com.kingdee.eas.tm.im.util;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;

import org.apache.axis.providers.java.util.PropertiesUtil;
import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.businessbills.IntefaceStatusEnum;
import com.kingdee.eas.custom.moe.util.KHK.LTimer;
//sp_guoyao_s2g2p1
/**
 * 访问业务系统接口返回开票相关任务的结果
* @author weishengli
 * @date 2019.12.15
 * @description 通过访问业务系统提供的接口用于传递对应的开票任务信息
 */
public class ResInvoice4EleasingInterfaceUtil {
	
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(ResInvoice4EleasingInterfaceUtil.class);
	
	//public static final String const_requestUrlProd = "http://10.51.3.66:8080/sinopharm/integration/invoice/invoiceResultNotification.action";
//	public static final String const_requestUrlTest = "http://10.51.3.66:8080/sinopharm/integration/invoice/invoiceResultNotification.action";
	public static final String const_requestUrlTest = "http://10.51.3.116:8080/sinopharm/integration/invoice/invoiceResultNotification.action";
	public static final String const_requestUrlProd = "http://10.51.1.11:8080/rzzl/integration/invoice/invoiceResultNotification.action";
	//public static final String const_requestUrlTest = "http://10.51.3.66:8080/sinopharm/integration/invoice/invoiceResultNotification.action";
	public static boolean bRefreshTestMode()
	{
		if (true||"rzzl-fi-app".equalsIgnoreCase(System.getenv().get("COMPUTERNAME").toString()))
			return false;
		return true;
		//gtbTestMode="1".equals(sGetPropWithDefault("environment.properties","bIsDebugMode","1"));
		//return gtbTestMode;
	}
	public static String sGetRequestURL()
	{
		String s = "1";
		boolean vbRequestUrlFromTest=bRefreshTestMode();
		return vbRequestUrlFromTest?const_requestUrlTest:const_requestUrlProd;
	}
	public static boolean gtbTestMode=bRefreshTestMode();
	public static void callEleasingInterfaceNoLog(JSONObject requestData,Context ctx){
		String requestUrl = sGetRequestURL();//生产环境
		String responseStr = HttpClientToInterface.doPost(requestUrl, requestData);
		logger.info("响应结果："+responseStr);
	}
	
	/**
	 * @title 调用接口
	 * @author weishengli
	 * @date 2019.12.15
	 * @description 接口调用
	 */
	public static void callEleasingInterface(JSONObject requestData,Context ctx){
		//组合访问地址
		LTimer ltimer=new LTimer();
		String rsFailAt="";
		//String requestUrl = const_requestUrl;//生产环境
		String requestUrlKey =sGetPropWithDefault("environment.properties","ELeasingRespURL","ELeasingTestURL");
		String requestUrl=sGetPropWithDefault("environment.properties",requestUrlKey,"");
		bRefreshTestMode();
		if (requestUrl.length()==0)
			requestUrl= sGetRequestURL();//测试环境
		
		requestUrl = "http://10.51.3.222:8380/sinopharm/integration/invoice/invoiceResultNotification.action";
		//66 is test 11 is prod
		//请求接口*/
		rsFailAt="send to ELeasing";
		ltimer.vPrint("send to eLeasing");
		String responseStr = HttpClientToInterface.doPost(requestUrl, requestData);
		logger.info("响应结果："+responseStr);
		ltimer.vPrint("get Instance of InvoiceInterfaceLogFactory");
		//记录日志
		try {
			BizInterfaceConfigInfo bizInterfaceConfigInfo = null;
			IInvoiceIntefaceLog remoteInstance =null;
			if(ctx != null){
				remoteInstance = InvoiceIntefaceLogFactory.getLocalInstance(ctx);
				bizInterfaceConfigInfo = BizInterfaceConfigFactory.getLocalInstance(ctx).getBizInterfaceConfigInfo("where interfaceNumber = 'BIZ_INTER_KP'");
			}else{
				bizInterfaceConfigInfo = BizInterfaceConfigFactory.getRemoteInstance().getBizInterfaceConfigInfo("where interfaceNumber = 'BIZ_INTER_KP'");
				remoteInstance = InvoiceIntefaceLogFactory.getRemoteInstance();
			}
			//判断EAS系统中接口是否已做配置
			if (bizInterfaceConfigInfo != null) {
				//报文保存路径，编码
				InvoiceIntefaceLogInfo iili = new InvoiceIntefaceLogInfo();
				String savePath = bizInterfaceConfigInfo.getSavePath();
				String saveCode = bizInterfaceConfigInfo.getMassageCode().getValue();
				//回传日志个性化内容
				Map<String,String> params = new HashMap<String,String>();
				if(ctx != null){
					if(ctx.get("Type") != null){
						params.put("Title", 	ctx.get("Type")+"_EAS回传Eleasing");
						//获取之后移除上下文属性
						ctx.remove("Type");
					}else{
						params.put("Title", 	"发票_EAS回传Eleasing");
					}
				}else{
					params.put("Title", "EAS回传Eleasing");
				}
				params.put("RunPerson", "Eleasing回传");
				params.put("Description", "Eleasing回传调用成功，具体数据调用结果查看响应数据");
				ctx.put("param", params);
				//封装对象
				InvoiceIntefaceLogInfo logInfo = EleasingInvoiceHandlerUtilPackage.packageLogInfo(ctx, "", requestData.getJSONArray("data").toJSONString(),responseStr, new Date(), IntefaceStatusEnum.SUCCEED, iili, new Date(),savePath,saveCode);
				ltimer.vPrint("save LogInfo");
				remoteInstance.save(logInfo);
				//执行完毕移除属性
				ctx.remove("param");
				requestData.put("success", "true");
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.info("响应结果："+e.getLocalizedMessage());
			requestData.put("failReason", rsFailAt+" "+e.getMessage());
		}
		ltimer.msPrintTimeUsage(300);
	}
    public static String sGetPropWithDefault(String psFileName,String psKeyName,String psDefaultValue)
    {
		String rsFinalReturn=psDefaultValue;
		FileInputStream fileInputStream = null;
		InputStream vis_loadProp = null;
		try {
			File file = new File(psFileName);
			if (file.exists()==false)
				return rsFinalReturn;
			fileInputStream = new FileInputStream(psFileName);
			vis_loadProp = new BufferedInputStream(fileInputStream);
			if (vis_loadProp==null)
				return rsFinalReturn;
			ResourceBundle vResBundle = new PropertyResourceBundle(vis_loadProp);
			if (vResBundle.containsKey(psKeyName))
				rsFinalReturn=vResBundle.getString(psKeyName);
		} catch (Exception e) {
			
		}
		finally
		{
			try {
				if (fileInputStream!=null)
					fileInputStream.close();
			} catch (IOException e) {
			}			
			return rsFinalReturn;
		}
    }
    public static int nGetPropWithDefault(String psFileName,String psKeyName,int pnDefaultValue)
    {
    	int rn=pnDefaultValue;
    	String vsGetValue=sGetPropWithDefault(psFileName,psKeyName,""+pnDefaultValue);
    	try
    	{
    		rn=Integer.parseInt(vsGetValue);
    	}catch (Exception e)
    	{
    	}
    	return rn;
    }
    
    
}
