package com.kingdee.eas.custom.gl.dei.tool.app;

import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.eas.base.permission.UserFactory;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.CusParamCollection;
import com.kingdee.eas.custom.CusParamFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.gl.cf.CapitalBizPostFacadeFactory;
import com.kingdee.eas.custom.gl.dei.basedata.ParamsConfigFactory;
import com.kingdee.eas.custom.gl.dei.basedata.ParamsConfigInfo;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.httpClient.HttpClientUtil;
import com.kingdee.eas.tm.im.util.HttpClientToInterface;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;

public class CommonUtilFacadeControllerBean extends
		AbstractCommonUtilFacadeControllerBean {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.dei.tool.app.CommonUtilFacadeControllerBean");

	protected JSONObject _getTemplateJson(Context ctx, String templateNum)
			throws BOSException {
		JSONObject json = null;
		if (StringUtils.isEmpty(templateNum)) {
			throw new BOSException("模板编码为空！");
		}
		ParamsConfigInfo billInfo = ParamsConfigFactory.getLocalInstance(ctx)
				.getParamsConfigCollection(
						"select json where number = '" + templateNum + "' and disable = 0")
				.get(0);
		if (billInfo == null) {
			throw new BOSException("模板编码"
					+ templateNum + "未查询到对应的配置！");
		}
		String temp = billInfo.getJson();
		if (StringUtils.isEmpty(temp)) {
			throw new BOSException("模板编码"
					+ templateNum + "查询到对应的配置JSON信息为空！");
		}
		try {
			json = JSONObject.parseObject(temp);
		} catch (Exception e) {
			throw new BOSException("模板编码"
					+ templateNum + "查询到对应的配置JSON信息解析失败，请检查JSON格式！");
		}
		return json;
	}

	@Override
	protected void _test(Context ctx, String param) throws BOSException,
			EASBizException {
	}

	private String getParams() {
		JSONArray arr = new JSONArray();
		JSONObject json = new JSONObject();
		json.put("invoiceIndex", "0");
		json.put("invoiceType", "26");
		json.put("invoiceNo", "23312000000110637058");
		json.put("invoiceDate", "2023-11-02");
		json.put("invoiceAmount", "0.01");
		json.put("totalTaxAmount", "0");
		json.put("totalAmount", "0.01");
		json.put("checkCode", "EF0001");
		JSONArray items = new JSONArray();
		JSONObject item = new JSONObject();
//		item.put("quantity", "1");
//		item.put("unitPrice", "0.01");
		item.put("taxRate", "0.13");
		item.put("taxAmount", "0");
		item.put("amount", "0.01");
		item.put("revenueCode", "3040603990000000000");
		
		
		items.add(item);
		json.put("items", items);
		arr.add(json);
		return JSONArray.toJSONString(arr);
	}

	@Override
	protected String _getAccessToken(Context ctx, boolean isCurrentUser) throws BOSException {
		// TODO Auto-generated method stub
		String templateNum = "XH_TOKEN_CONFIG_001";
		JSONObject json = _getTemplateJson(ctx, templateNum);
		Map map = new HashMap<String, String>();
		map.put("appId", json.getString("appId"));
		map.put("appSecuret", json.getString("appSecuret"));
		map.put("accountId", json.getString("accountId"));
		String responseStr = null;
		String userType = json.getString("usertype");
		if (StringUtils.isEmpty(json.getString("appTokenUrl"))
				|| StringUtils.isEmpty(json.getString("accessTokenUrl"))
				|| StringUtils.isEmpty(json.getString("accountId"))
				|| StringUtils.isEmpty(userType)) {
			throw new BOSException(
					templateNum + "模板配置必须配置appToken地址(appTokenUrl)，login地址(accessTokenUrl)，租户ID(accountId)和登录模式(usertype)");
		}
		if (!"Mobile".equals(userType) && !"UserName".equals(userType) && !"Email".equals(userType)) {
			throw new BOSException(
					templateNum + "模板配置登录模式(usertype)只能为Mobile, UserName, Email其中一种，当前是：" + userType);
		}
		String fieldUser = "cell";
		if ("UserName".equals(userType)) {
			fieldUser = "number";
		} else if ("Email".equals(userType)) {
			fieldUser = "email";
		} 
		String userNo = json.getString("user");
		String msg4User = templateNum + "模板配置必须配置用户信息(user)";
		if (isCurrentUser) {
			msg4User = "当前用户" + fieldUser + "为空，请前往用户信息完善";
			IObjectPK caller = ctx.getCaller();
			UserInfo userInfo = UserFactory.getLocalInstance(ctx).getUserCollection("select " + fieldUser + " where id = '" + caller + "'").get(0);
			userNo = userInfo.getString(fieldUser);
		}
		if (StringUtils.isEmpty(userNo)) {
			throw new BOSException(msg4User);
		}
		logger.info("appTokenUrl:" + json.getString("appTokenUrl"));
		logger.info("params:" + JSONObject.toJSONString(map));
		responseStr = HttpClientToInterface.doPost(json.getString("appTokenUrl"), JSONObject.parseObject(JSONObject.toJSONString(map)));
//		try {
//			
//			responseStr = HttpClientUtil.doPost(json.getString("appTokenUrl"), JSONObject
//					.toJSONString(map));
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			throw new BOSException("获取APP_TOKEN出错。" + e.getMessage());
//		}
		logger.info("responseStr:" + responseStr);
		if (StringUtils.isEmpty(responseStr)) {
			throw new BOSException(
					"未获取到APP_TOKEN，请检查参数！url:" + json.getString("appTokenUrl")
							+ ";params:" + JSONObject.toJSONString(map));
		}
		JSONObject parse = (JSONObject) JSONObject.parse(responseStr);
		Boolean status = parse.getBoolean("status");
		String app_token = "";
		if (status) {
			app_token = ((JSONObject) JSONObject.parse(parse.getString("data")))
					.getString("app_token");
		} else {
			throw new BOSException(
					"解析app_token的response结果：失败，" + parse.getString("errorMsg"));
		}

		map = new HashMap<String, String>();

		map.put("user", userNo);
		map.put("accountId", json.getString("accountId"));
		map.put("apptoken", app_token);
		map.put("usertype", json.getString("usertype"));
		responseStr = HttpClientToInterface.doPost(json.getString("accessTokenUrl"), JSONObject.parseObject(JSONObject.toJSONString(map)));
//		try {
//			responseStr = HttpClientUtil.doPost(json.getString("accessTokenUrl"), JSONObject
//					.toJSONString(map));
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			throw new BOSException(
//					"获取ACCESS_TOKEN出错。" + e.getMessage());
//		}
		if (StringUtils.isEmpty(responseStr)) {
			throw new BOSException(
					"未获取到ACCESS_TOKEN，请检查参数！url:" + json.getString("accessTokenUrl") + ";params:"
							+ JSONObject.toJSONString(map));
		}

		parse = (JSONObject) JSONObject.parse(responseStr);
		status = parse.getBoolean("status");
		String access_token = "";
		if (status) {
			access_token = ((JSONObject) JSONObject.parse(parse
					.getString("data"))).getString("access_token");
			// throw new EASBizException(new NumericExceptionSubItem("",
			// "成功:" + token));
		} else {
			throw new BOSException(
					"解析access_token的response结果：失败，"
							+ parse.getString("errorMsg"));
		}
		return access_token;
	}
	@Override
	protected void _callEleasingFun(Context ctx, ArrayList invoiceIDList)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		Map<String, JSONArray> map = BizUpdateUtils.newPackBill2024(ctx, invoiceIDList, "invoice");
		for (Entry<String, JSONArray> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
            String bizSysNo = entry.getKey();
            logger.info("开票回传" + bizSysNo + "系统");
            String data = entry.getValue().toJSONString();
            BizInteractLogHelperFacadeFactory.getLocalInstance(ctx).deal(bizSysNo, null, null, data, 6);
		}
	}
	
	private JSONObject newPackageResponseData(Context ctx, ArrayList<?> selectedIdValues) throws BOSException, EASBizException, SQLException {
		//请求数据
        JSONObject data = new JSONObject();
        //数组
		JSONArray dataArray = new JSONArray();
		//遍历List集合，进行后续操作
		for (int i = 0; i < selectedIdValues.size(); i++) {
			//开票单信息
			MakeInvoiceInfo makeInvoiceInfo = MakeInvoiceFactory.getLocalInstance(ctx).getMakeInvoiceInfo("select *,company.*,entries.* where id = '"+selectedIdValues.get(i)+"'");
			//区分正常流程与接口流程
			if(makeInvoiceInfo.getString("oldEleasingInvoiceId") != null && !"".equals(makeInvoiceInfo.getString("oldEleasingInvoiceId"))){
				//请求数据
				JSONObject dataJson = new JSONObject();
				//非空且发票号不为空的时候
				if(makeInvoiceInfo!= null 
						&& makeInvoiceInfo.getInvoiceNo() != null 
						&& !"".equals(makeInvoiceInfo.getInvoiceNo())) {
					
						//开票单分录信息
						MakeInvoiceEntryInfo makeInvoiceEntryInfo = makeInvoiceInfo.getEntries().get(0);
						//查询分录数据
						String sql = "SELECT CFContractNumber FROM T_IM_MakeInvoiceEntry WHERE FID = '"+makeInvoiceEntryInfo.getId().toString()+"'";
						IRowSet rs = DbUtil.executeQuery(ctx, sql);
						while (rs.next()) {
							dataJson.put("contractNumber", rs.getString("CFContractNumber"));//合同号
						}
						dataJson.put("id_hasPDF", selectedIdValues.get(i));
						dataJson.put("invoiceId", makeInvoiceInfo.getString("oldEleasingInvoiceId") );//开票任务ID
						dataJson.put("taskType",makeInvoiceInfo.getString("oldEleasingInvoiceType"));//开票种类
						dataJson.put("taskStatus", "success");//开票状态
						//开票时间
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						Date invoiceDate = makeInvoiceInfo.getInvoiceDate();
						if(invoiceDate != null){
							dataJson.put("invoiceTime", sdf.format(invoiceDate));//开票任务ID
						}
						//如果是红冲发票，则回传蓝字发票信息，否则，是正常的发票信息2020-02-20
						if(makeInvoiceInfo.getBlueVoiceNum() != null){
							dataJson.put("invoiceNumber",makeInvoiceInfo.getBlueVoiceNum());
						}else{
							dataJson.put("invoiceNumber",makeInvoiceInfo.getInvoiceNo());
						}
						dataJson.put("amount",makeInvoiceInfo.getPriceTaxTotal().abs());//含税总金额
						dataJson.put("interest",(makeInvoiceEntryInfo.get("interest")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("interest")).abs());
						dataJson.put("principal",(makeInvoiceEntryInfo.get("principal")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("principal")).abs() );
						dataJson.put("downloadUrl",makeInvoiceInfo.getInvoiceUrl());//发票预览地址
//						dataJson.put("downloadUrl_odf",makeInvoiceInfo.getSnapShotUrl());//发票预览地址
						dataJson.put("remark", "");
					}
				//数组赋值
				dataArray.add(dataJson);
			}
		}
		 //数据
        data.put("data", dataArray);
        //返回
		return data;
	}
	
	private boolean isGeneratePdf(String invoiceUrl) {
		// TODO Auto-generated method stub
		// 2022-07-08 luyl
		// 根据传入url，下载pdf并判断，如果文件小于10k，则表示发票文件未生成
		// 测试链接如下:
		// https://api.piaozone.com/m5/download/img/pdffile?fileSno=3234420220517164304
		//kevin xu 2022-07-09 below
		if(invoiceUrl == null) return false;
		if (bSkipInvoicePDFSizeCheck())
			return true;
		int vnLastSignIndex=invoiceUrl.indexOf("=");
		String vsDisk="d:\\";//孟东的C盘不能写入，而我开发机没D盘
		if ("172_17_0_4".equalsIgnoreCase(System.getenv().get("COMPUTERNAME").toString()))
			vsDisk="c:\\";
		String vsFilePath=vsDisk+invoiceUrl.substring(vnLastSignIndex+1)+".pdf";
		//孟东的电脑C盘写还要额外权限
		boolean rb=downloadFromUrl_stepped(invoiceUrl,vsFilePath);
		return rb;
	}
	private boolean bSkipInvoicePDFSizeCheck()
	{
		try {
			String vs=getParamValueByKey(null,"bSkipCheckInvoiceSize");
			if ("true".equalsIgnoreCase(vs))
				return true;
		} catch (Exception e) {
			
		}
		return false;
	}
	private String getParamValueByKey(Context ctx, String key) throws BOSException, EASBizException 
	{
		//copied from com.kingdee.eas.custom.app.DisCheckFacadeControllerBean
		//only called by bSkipInvoicePDFSizeCheck by isGeneratePdf by newPackageResponseData 
		EntityViewInfo viewInfo = new EntityViewInfo();  
		viewInfo.setFilter(new FilterInfo());
        viewInfo.getFilter().getFilterItems().add(
        		new FilterItemInfo("number", key, CompareType.EQUALS));
        viewInfo.getSelector().add(new SelectorItemInfo("id"));
        viewInfo.getSelector().add(new SelectorItemInfo("simpleName"));
        CusParamCollection coll = CusParamFactory.getLocalInstance(ctx).getCusParamCollection(viewInfo);
        if(coll.size() == 0) return null;
        return coll.get(0).getSimpleName();
	}
	private String rms_errorAt_downloadPDF="";
	
	private void vStep(String psStep)
	{
		rms_errorAt_downloadPDF=psStep;
	}
	
	private boolean downloadFromUrl_stepped(String psURL,String psLocalFilePath)
	{
		long rlFileSize=0;
		File file=null;
		boolean rbFileGenerated=false;
		File storeFile = null;
		FileOutputStream output=null;
		rms_errorAt_downloadPDF="";
        try {
			storeFile = new File(psLocalFilePath);
        	vStep("new http and method");
            HttpClient httpClient = new HttpClient();
        	GetMethod get = new GetMethod(psURL);
        	vStep("execute method");
            int i = httpClient.executeMethod(get);
            vStep("try 200");
            
            if (200 == i)
            {
            	vStep("new file");
            	storeFile = new File(psLocalFilePath);
            	vStep("output file "+psLocalFilePath);
            	output = new FileOutputStream(storeFile);
                vStep("write response body");
                  // 得到网络资源的字节数组,并写入文件                          
                  output.write(get.getResponseBody());
                  vStep("measure length");
              	rlFileSize=storeFile.length();
                //	long ln=org.apache.commons.io.FileUtils.sizeOfDirectory(file);
	        	if (rlFileSize>10240)
	        		rbFileGenerated= true;                                      
            }
            else
            	System.out.println("error at download PDF of MakeInvoiceList, result code is not 200 insteadof "+i);
        } catch (Exception e) {
        	System.out.println("error at download PDF of MakeInvoiceList "+rms_errorAt_downloadPDF);
            return false;
        } finally
        {
    		try{
    			if (storeFile!=null)
    				storeFile.delete();	
    			if (output!=null)
    				output.close(); 	        			
    		}catch (Exception e)
    		{
    			
    		}	
        }
        return rbFileGenerated;  
	}
}