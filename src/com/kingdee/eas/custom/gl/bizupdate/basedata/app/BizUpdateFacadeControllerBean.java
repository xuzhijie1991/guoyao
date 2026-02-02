package com.kingdee.eas.custom.gl.bizupdate.basedata.app;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.sql.Clob;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.Invoice4EleasingFacadeFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigCollection;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.eas.custom.businessbills.IInterfaceLog;
import com.kingdee.eas.custom.businessbills.IReceiptPrintingBill;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.interfaceType;
import com.kingdee.eas.custom.gl.bizupdate.basedata.BizUpdateFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.basedata.utils.DealWorkUtils;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.utils.BizInterfaceLogUtils;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.gl.bizupdate.utils.JsonCacheUtil;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.moe.util.KHK.LTimer;
import com.kingdee.eas.custom.util.UtilClass;
import com.kingdee.eas.tm.im.IMakeInvoice;
import com.kingdee.eas.tm.im.MakeInvoiceCollection;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.util.HttpClientToInterface;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class BizUpdateFacadeControllerBean extends
		AbstractBizUpdateFacadeControllerBean {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.bizupdate.basedata.app.BizUpdateFacadeControllerBean");
	private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMddHHmmssSSS");  //2022-10-26 谢伟要求时间戳加毫秒
	SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");  
	/**
	 * 一个月执行一次
	 */
	@Override
	protected void _clearBigLog4Invoice(Context ctx) throws BOSException {
		// TODO Auto-generated method stub
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		// 去年
		cal.set(Calendar.YEAR, cal.get(Calendar.YEAR) - 1);
		String lastYearStr = sdf.format(cal.getTime());
		String sql = "/*dialect*/select fid, FDataParam, FRETURNPARAM, FCREATETIME \n"
				+ "from T_BIZ_InvoiceIntefaceLog \n" + "where FCREATETIME  < '"
				+ lastYearStr + "' and DATALENGTH (FDataParam) > 1000";
		

	
		String billId = null;
		Clob requestContent = null;
		Clob responContent = null;
		Date createTime = null;
		BizInterfaceConfigCollection bizInterfaceConfigCol = BizInterfaceConfigFactory
		.getLocalInstance(ctx).getBizInterfaceConfigCollection("where interfaceNumber = 'BIZ_INTER_KP'");
		
		BizInterfaceConfigInfo bizInterfaceConfigInfo = null;
		if (bizInterfaceConfigCol.size()>0)
			bizInterfaceConfigInfo=bizInterfaceConfigCol.get(0);
		
		//判断EAS系统中接口是否已做配置
		if (bizInterfaceConfigInfo != null) {
			//报文保存路径，编码
			String savePath = bizInterfaceConfigInfo.getSavePath();
			String saveCode = bizInterfaceConfigInfo.getMassageCode().getValue();
			IRowSet rs = DbUtil.executeQuery(ctx, sql);
			String fileNameReceive = null, fileNameRespon = null;
			String updateSql = "update T_BIZ_InvoiceIntefaceLog set FDataParam = ?, FRETURNPARAM = ? where FID = ?";
			List paramsList = new ArrayList();
			try {
				while (rs.next()) {
					requestContent = rs.getClob("FDataParam");
					billId = rs.getString("fid");
					responContent = rs.getClob("FRETURNPARAM");
					createTime = rs.getDate("FCREATETIME");
					//保存文件
					fileNameReceive = sdf1.format(createTime)+"@Rec";
//					JsonCacheUtil.saveDataToFile(savePath+"\\"+sdf2.format(createTime), fileNameReceive, new String(requestContent.getBytes((long)1, (int)requestContent.length())), saveCode);
					JsonCacheUtil.saveDataToFile(savePath+"\\"+sdf2.format(createTime), fileNameReceive, clobToString(requestContent), saveCode);
					fileNameRespon = sdf1.format(createTime)+"@Res";
//					JsonCacheUtil.saveDataToFile(savePath+"\\"+sdf2.format(createTime), fileNameReceive, new String(requestContent.getBytes((long)1, (int)responContent.length())), saveCode);
					JsonCacheUtil.saveDataToFile(savePath+"\\"+sdf2.format(createTime), fileNameRespon, clobToString(responContent), saveCode);
					Object[] valObj = new Object[3];
					valObj[0] = savePath+"&"+fileNameReceive+"&RECEIVE";
					valObj[1] = savePath+"&"+fileNameRespon+"&RESPONSE";
					valObj[2] = billId;
					paramsList.add(valObj);
				}
				DbUtil.executeBatch(ctx, updateSql, paramsList );
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	
	@Override
	protected String _callbackBiz(Context ctx, String bizSysNo, JSONObject jsonObj)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		LTimer ltimer=new LTimer();
		String rsFailAt="";
		String requestUrl = "";//生产环境
		SourceSysInfo sourceInfo = null;
		String sysName = "未知系统";
		try {
			sourceInfo = SourceSysFactory.getLocalInstance(ctx).getSourceSysCollection("where number = '" 
					+ bizSysNo 
					+ "'").get(0);
		} catch (BOSException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		if (sourceInfo == null) {
			throw new EASBizException(new NumericExceptionSubItem("未配置" + bizSysNo + "业务来源编码信息", ""));
		}
		requestUrl = sourceInfo.getCallbackURL();
		if (StringUtils.isEmpty(requestUrl)) {
			//如果未配置
			throw new EASBizException(new NumericExceptionSubItem(bizSysNo + "业务来源编码未配置回调地址", ""));
		}
		sysName = sourceInfo.getName();
//		String requestUrl = "http://10.51.3.222:8380/sinopharm/integration/invoice/invoiceResultNotification.action";
		//66 is test 11 is prod
		//请求接口*/
		rsFailAt="send to " + sysName;
		ltimer.vPrint("send to " + sysName);
		JSONObject params = new JSONObject();
		params.put("bizSysNo", bizSysNo);
		params.put("bizMethod", null);
		params.put("data", jsonObj);
		String responseStr = HttpClientToInterface.doPost(requestUrl, params);
		logger.info("响应结果："+responseStr);
		ltimer.vPrint("get Instance of InvoiceInterfaceLogFactory");
		//记录日志
		
		ltimer.msPrintTimeUsage(300);
		return responseStr;
	}
	
    /**
     * Clob类型 转String
     */
    public String clobToString(Clob clob) throws SQLException, IOException {
        String str = "";
        Reader reader = clob.getCharacterStream();
        BufferedReader br = new BufferedReader(reader);
        String readLine = br.readLine();
        StringBuilder sb = new StringBuilder();
        while (readLine != null) {
            sb.append(readLine);
            readLine = br.readLine();
        }
        str = sb.toString();
        br.close();
        reader.close();
        return str;
    }
    
	@Override
	protected String _stressTestOfInvoice(Context ctx, int times, boolean isSDP)
			throws BOSException {
		if (times <= 0) {
			return "times输入错误";
		}
		long start = System.currentTimeMillis();
		String request = "";
		if (isSDP) {
			//如果是本地
			request = testDEV(ctx, times);
		} else {
			try {
				request = testPROD(ctx, times);
			} catch (EASBizException e) {
				return "请检查服务器D:\\invoiceStress\\request.txt文件";
			}
		}
		long build = System.currentTimeMillis();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		 StringBuffer sb = new StringBuffer();
		 String rs="";
		 try {
			 rs = Invoice4EleasingFacadeFactory.getLocalInstance(ctx).creatMakeInvoiceReq(request, sdf.format(new Date()), false, "开发调试", "eleasing");
		} catch (EASBizException e) {
			rs = e.getMessage();
		} catch (BOSException e) {
			rs = e.getMessage();
		}
		long end = System.currentTimeMillis();
		long spentTime = end - start;
		long buildSpendTime = build - start;
		long pushSpendTime = end - build;
		
		sb.append("推送总条数").append(times).append("，总耗时：").append(BizUpdateUtils.formatSpendTime(spentTime))
			.append("（构造数据耗时：").append(BizUpdateUtils.formatSpendTime(buildSpendTime))
			.append("，调用接口耗时：").append(BizUpdateUtils.formatSpendTime(pushSpendTime)).append("）");
		 return sb.append("\r\n处理结果：").append(rs).toString();
	}
	
	private String testPROD(Context ctx, int times) throws EASBizException, BOSException {
//		file = new File("/\\10.51.1.69\\"+filePath + fileName+ ".txt");
		String jsonStr = JsonCacheUtil.readDateFromFile(ctx, "D:\\invoiceStress\\", "request", "UTF-8");
//		String jsonStr = InvoiceIntefaceLogFactory.getLocalInstance(ctx).readDateFromFileByJsonCashUtil("D:\\invoiceStress\\", "request", "UTF-8");
		if (StringUtils.isEmpty(jsonStr)) {
			throw new EASBizException(new NumericExceptionSubItem("", "服务器上D:\\invoiceStress\\request.txt文件不存在或者无内容"));
		}
		logger.info("报文数据：" + jsonStr);
		List<JSONObject> json = JSONArray.parseArray(jsonStr, JSONObject.class);
		JSONArray jsonAll = new JSONArray();
		JSONObject temp = null;
		String biz = "DEV" + System.currentTimeMillis() + "_";
		int index = 0;
		 for (int i = 0; i < times; i++) {
			 String bizTemp = biz + i;
			 index = index * i;
			 for (int j = 0; j < json.size(); j++) {
				 logger.info("正在构造" + j);
				 index++;
				 temp = json.get(j);
				 temp.put("bizID", bizTemp + "_" + j);
				 temp.put("rowNum", index);
				 jsonAll.add(temp.clone());
			 }
		 }
		return jsonAll.toJSONString();
	}

	private String testDEV(Context ctx, int times){
		String biz = "DEV_" + System.currentTimeMillis() + "_";
		JSONArray vJA_DataArray = new JSONArray();
		 JSONObject vjo_OnlyObj=new JSONObject();
    	 String invoiceType = "VATSI";
//    	 if (isSDP) {
//    		 invoiceType = "DVATSI";
//    	 }
		 vjo_OnlyObj.put("bizTypeNumber", "INV");
		 vjo_OnlyObj.put("measureUnit","期");
		 vjo_OnlyObj.put("amountPrincipal","145000");
		 vjo_OnlyObj.put("customer","沈阳市浑南区医院");
		 vjo_OnlyObj.put("currency","RMB");
		 vjo_OnlyObj.put("amount","0.01");
		 vjo_OnlyObj.put("amountInterest","0");
		 vjo_OnlyObj.put("costType","RE");
		 vjo_OnlyObj.put("quantity","1");
		 vjo_OnlyObj.put("contractNumber","PL2018001617-01");
		 vjo_OnlyObj.put("taxNumber","12210112738659602J");
		 vjo_OnlyObj.put("InvoiceDescripiton","");
		 vjo_OnlyObj.put("invoiceType", invoiceType);
		 vjo_OnlyObj.put("period","21");
		 vjo_OnlyObj.put("bankNumber","21050110078000000201");
		 vjo_OnlyObj.put("produceName","PL2018001617-01第21期租金");
		 vjo_OnlyObj.put("planid","");
		 vjo_OnlyObj.put("price","0.01");
		 vjo_OnlyObj.put("bankAmount","建行沈阳白塔堡支行");
		 vjo_OnlyObj.put("address","沈阳市浑南区华园东路3号");
		 vjo_OnlyObj.put("company","国药控股（中国）融资租赁有限公司");
		 vjo_OnlyObj.put("bizType","DR");
		 vjo_OnlyObj.put("payType","电汇");
		 vjo_OnlyObj.put("recOrgName","沈阳市浑南区医院");
		 vjo_OnlyObj.put("telNumber","024-23691587");
		 for (int i = 0; i < times; i++) {
			 vjo_OnlyObj.put("bizID", biz + i);
			 vjo_OnlyObj.put("rowNum",i + 1);
			 vJA_DataArray.add(vjo_OnlyObj.clone());
		 }
		 String dataParamStr = vJA_DataArray.toJSONString();
		 return dataParamStr;
	}
	
    
	@Override
	protected void _newInvocieReturn(Context ctx, int preDayNumber)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	//step0：获取时间范围
    	Date dateNow = new Date();
    	Date dateBefore = UtilClass.getDateBefore(dateNow,preDayNumber);
    	//区分服务器和客户端
    	IMakeInvoice instance;
		if (ctx != null) {
			instance = MakeInvoiceFactory.getLocalInstance(ctx);
		}else{
			instance = MakeInvoiceFactory.getRemoteInstance();
		}
    	//step1：查询符合条件的开票单
		MakeInvoiceCollection makeInvoiceCollection = instance.getMakeInvoiceCollection("WHERE invoiceDate >= '"+sdf.format(dateBefore)+"' AND invoiceDate <= '"+sdf.format(dateNow)+"' AND status = 4");
		ArrayList<String> selectedIdValues = new ArrayList<String>();
		for (int i = 0; i < makeInvoiceCollection.size(); i++) {
			selectedIdValues.add(makeInvoiceCollection.get(i).getId().toString());
		}
		//step2：执行回传动作
    	if(selectedIdValues.size() > 0){
    		try {
				//封装回传数据
    			//多业务系统对接回传
    			Map<String, JSONArray> map = BizUpdateUtils.newPackBill2024(ctx, selectedIdValues, "invoice");
    			for (Entry<String, JSONArray> entry : map.entrySet()) {
		            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
		            String bizSysNo = entry.getKey();
		            logger.info("开票回传" + bizSysNo + "系统");
		            String data = entry.getValue().toJSONString();
		            new BizInterfaceLogUtils().interfaceEntrance(ctx, bizSysNo, null, null, data, 6);
    			}
				/*
				 * step3：更新税务数据映射
				 * @author&date weishengli&2019-11-15
				 */
    			BizUpdateUtils.updateInvoiceMapping(ctx,selectedIdValues);
			} catch (Exception e) {
				//捕获异常信息
				logger.error("开票回传事务执行失败，原因："+e.getMessage());
			}
    	}
	}
	@Override
	protected void _newPrintReturn(Context ctx, int preDayNumber)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			//step0：获取时间范围
			Date dateNow = new Date();
			Date dateBefore = UtilClass.getDateBefore(dateNow,preDayNumber);
			//step1：查询符合条件的开票单
			 IReceiptPrintingBill remoteInstance = null;
			if (ctx != null) {
				remoteInstance = ReceiptPrintingBillFactory.getLocalInstance(ctx);
			}else{
				remoteInstance = ReceiptPrintingBillFactory.getRemoteInstance();
			}
			ReceiptPrintingBillCollection receiptPrintingBillCollection = remoteInstance.getReceiptPrintingBillCollection("WHERE bizDate >= '"+sdf.format(dateBefore)+"' AND bizDate <= '"+sdf.format(dateNow)+"' AND isPrint = 1 AND printNumber >= 1");
			//step2：执行回传动作
			if(receiptPrintingBillCollection.size() > 0){
				IReceiptPrintingBill irrbInstance;
				if (ctx != null) {
					irrbInstance = ReceiptPrintingBillFactory.getLocalInstance(ctx);
				}else{
					irrbInstance = ReceiptPrintingBillFactory.getRemoteInstance();
				}
				ArrayList<String> selectedIdValues = new ArrayList<String>();
				for (int i = 0; i < receiptPrintingBillCollection.size(); i++) {
					irrbInstance.afterPrint(receiptPrintingBillCollection.get(i));
//					selectedIdValues.add(receiptPrintingBillCollection.get(i).getId().toString());
				}
//				Map<String, JSONArray> map = BizUpdateUtils.newPackBill2024(ctx, selectedIdValues, "printBill");
//				for (Entry<String, JSONArray> entry : map.entrySet()) {
//		            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
//		            //TODO 
//		            new BizInterfaceLogUtils().interfaceEntrance(ctx, entry.getKey(), null, null, entry.getValue().toJSONString(), 6);
//				}
	    	}
			
		} catch (Exception e) {
			logger.info("收据回传事务执行失败...原因："+e.getMessage());
		}
	}
	
	
	/**
	 * 开票类型映射
	 * @param invoiceBizTypeStr
	 * @return
	 */
	private String getInvoiceBizType(String invoiceBizTypeStr) {
		//默认为开发票
		String invoiceBizTypeName = "INV";
		if ("开发票".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "INV";
		}else if ("开收据".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "REC";
		}else if ("撤销".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "REVO";
		}else if ("红冲".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "REDRU";
		}else if ("作废".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "TOVOID";
		}
		return invoiceBizTypeName;
	}

	@Override
	protected void _dealWork(Context ctx, String bizSysNo) throws BOSException,
			EASBizException {
		DealWorkUtils.dealWork(ctx, bizSysNo);
	}
	
	@Override
	protected void _runData(Context ctx, String bizSysNo) throws BOSException,
			EASBizException {
		DealWorkUtils.runData(ctx, bizSysNo);
	}
}