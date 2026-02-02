package com.kingdee.eas.custom.gl.bizupdate.utils;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpException;
import org.apache.commons.httpclient.methods.PostMethod;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ObjectNotFoundException;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.json.JSONException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.base.permission.UserFactory;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog;
import com.kingdee.eas.custom.bizinterface.IInvoiceMapping;
import com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.IntefaceStatusEnum;
import com.kingdee.eas.custom.businessbills.InvoiceTypeEnum;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.BizMethodFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.BizMethodInfo;
import com.kingdee.eas.custom.gl.bizupdate.basedata.IBizMethod;
import com.kingdee.eas.custom.gl.bizupdate.basedata.ISourceSys;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog;
import com.kingdee.eas.custom.gl.bizupdate.bills.app.StateEnum;
import com.kingdee.eas.custom.util.MyMsg;
import com.kingdee.eas.custom.util.RedisUtil;
import com.kingdee.eas.tm.im.IMakeInvoice;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.util.EleasingInvoiceHandlerUtil;
import com.kingdee.eas.tm.im.util.EleasingInvoiceHandlerUtilPackage;
import com.kingdee.eas.tm.im.util.HttpClientToInterface;
import com.kingdee.eas.util.ExceptionUtil;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;

public class BizUpdateUtils {
	/**
	 * 业务系统编码
	 */
	private static final String INTERFACE_PARAMS_1 = "bizSysNo";
	/**
	 * 业务调用方法
	 */
	private static final String INTERFACE_PARAMS_2 = "bizMethodNo";
	/**
	 * 交易码，类似之前的eleasingCode
	 */
	private static final String INTERFACE_PARAMS_3 = "tranNo";
	/**
	 * 响应报文
	 */
	private static final String INTERFACE_PARAMS_4 = "data";
	
	public static String getInterfaceParams1(){
		return INTERFACE_PARAMS_1;
	}
	public static String getInterfaceParams2(){
		return INTERFACE_PARAMS_2;
	}
	public static String getInterfaceParams3(){
		return INTERFACE_PARAMS_3;
	}
	public static String getInterfaceParams4(){
		return INTERFACE_PARAMS_4;
	}
	/**
	 * 根据业务系统编码查询对象
	 * @param ctx
	 * @param bizSysNo
	 * @return
	 */
	public static SourceSysInfo getSourceSysByNum(Context ctx, String bizSysNo){
		SourceSysInfo info = null;
		ISourceSys instance = null;
		try {
			if (ctx == null) {
				instance = SourceSysFactory.getRemoteInstance();
			} else {
				instance = SourceSysFactory.getLocalInstance(ctx);
			}
			info = instance.getSourceSysCollection("where number = '" + bizSysNo + "' and disable = 0").get(0);
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return info;
	}
	
	/**
	 * 根据业务系统编码查询回调地址
	 * @param ctx
	 * @param bizSysNo
	 * @return
	 */
	public static String getCallBackUrl(Context ctx, String bizSysNo){
		String url = null;
		SourceSysInfo info = getSourceSysByNum(ctx, bizSysNo);
		if (info != null) {
			url = info.getCallbackURL();
		}
		return url;
	}

	public static BizMethodInfo getBizMethodByNum(Context ctx,
			String bizMethodNo) {
		// TODO Auto-generated method stub
		BizMethodInfo info = null;
		try {
			info = BizMethodFactory.getLocalInstance(ctx).getBizMethodCollection("where number = '" + bizMethodNo + "'").get(0);
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return info;
	}
	
	/**
	 * 获取要推送到中转平台的报文数据，其中包含租赁的响应结果
	 * @param ctx
	 * @param bizSysNo
	 * @param bizMethodNo
	 * @param tranNo
	 * @return
	 */
	public static String getBizInterBW(Context ctx, String bizSysNo,
			String bizMethodNo, String tranNo){
		//TODO 根据来源系统编码等信息查询金蝶财务系统处理结果
		return "";
	}
	
	/**
	 * 通过简称来获取业务系统调用方法
	 * @param ctx
	 * @param simple 金蝶接口的方法简称
	 * @return
	 */
	public static String getBizMethodNumBySimple(Context ctx, String simple){
		String method = "未知方法";
		try {
			IBizMethod instance = null;
			if (ctx == null) {
				instance = BizMethodFactory.getRemoteInstance();
			} else {
				instance = BizMethodFactory.getLocalInstance(ctx);
			}
			BizMethodInfo info = instance.getBizMethodCollection("where simpleName = '" + simple + "'").get(0);
			if (info != null) {
				method = info.getNumber();
			}
		} catch (BOSException e) {
			e.printStackTrace();
		}
		return method;
	}
	/**
	 * 通过业务接口的业务类型编码来获取业务方法的编码
	 * @param invoiceBizTypeStr
	 * @return
	 */
	public static String getBizMethodNumByBizTypeNum(String bizTypeNumber) {
		String bizMethodNum = "";
		if ("INV".equals(bizTypeNumber) || "REC".equals(bizTypeNumber)) {
			bizMethodNum = "creatMakeInvoiceReq0";
		} else if ("REVO".equals(bizTypeNumber)) {
			bizMethodNum = "creatMakeInvoiceReq1";
		} else if ("REDRU".equals(bizTypeNumber) || "TOVOID".equals(bizTypeNumber)) {
			bizMethodNum = "creatMakeInvoiceReq2";
		} else {
			bizMethodNum = "UN_KNOWN";
		}
		return bizMethodNum;
	}
	public static String formatSpendTime(long spendTime){
		StringBuffer sb = new StringBuffer();
		if (spendTime/3600000 != 0) {
			sb.append(spendTime/60000/60).append("时");
		}
		if (spendTime%3600000/60000 != 0) {
			sb.append(spendTime%3600000/60000).append("分");
		}
		if ((spendTime%3600000%60000)/1000 != 0) {
			sb.append((spendTime%3600000%60000)/1000).append("秒");
		}
		if (spendTime%1000 != 0) {
			sb.append(spendTime%1000).append("毫秒");
		}
		
		return sb.toString();
	}
	public static boolean isSysnc(Context ctx, String bizSysNo){
		boolean isSysnc = false;
		SourceSysInfo billInfo = getSourceSysByNum(ctx, bizSysNo);
		if (billInfo != null) {
			isSysnc = billInfo.isIsAsyn();
		}
		return isSysnc;
	}
	
	public static byte[] String2file(String json){
    	byte[] buffer=null;
    	try{
    		
    	buffer=	json.getBytes("GBK");
    	}catch(Exception e){}
    	
    	return buffer;
    }
	public static String file2String(byte[] file) {

		String str = null;
		try {
			str = new String(file, "GBK");
		} catch (Exception e) {
		}
		return str;
	}
	
	
	
	public static String getInCond(ArrayList<?> idList) {
  		StringBuffer sb = new StringBuffer();
  		for(int i = 0;i < idList.size(); i++){
  	  		if (i == idList.size() - 1) {
  	  			sb.append("'" + idList.get(i) + "'");
  	  		}else{
  	  			sb.append("'" + idList.get(i) + "',");
  	  		}
  	  	}
  	  	return sb.toString();
  	}
	/**
	 * 判断当前用户是否具备调用接口的权力
	 * @param ctx
	 * @throws Exception
	 */
	  public static void isUserLeggel(Context ctx, String bizSysNo) throws Exception {
			try {
				if (ctx == null) {
					UserInfo user = SysContext.getSysContext().getCurrentUserInfo();
					String sql = "select * from T_BAS_SourceSys a \n" +
	                "left join T_BAS_SourceSysSourceSysEntry b \n" +
	                "on a.fid = b.fparentid\n" +
	                "where a.fnumber = '" + bizSysNo + "' and a.FDisable = 0 and b.FOwnerID = '" + user.getId().toString() + "'";
					IRowSet rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
					if (!rs.next()) {
						// 暂时返回错误信息，等待方总补充日志
						throw new Exception(MyMsg.illegal_user(user.getNumber()));
					}
				} else {
					UserInfo user = ContextUtil.getCurrentUserInfo(ctx);
					String sql = "select * from T_BAS_SourceSys a \n" +
	                "left join T_BAS_SourceSysSourceSysEntry b \n" +
	                "on a.fid = b.fparentid\n" +
	                "where a.fnumber = '" + bizSysNo + "' and a.FDisable = 0 and b.FOwnerID = '" + user.getId().toString() + "'";
					IRowSet rs = DbUtil.executeQuery(ctx, sql);
					if (!rs.next()) {
						// 暂时返回错误信息，等待方总补充日志
						throw new Exception(MyMsg.illegal_user(user.getNumber()));
					}
				}
				
			} catch (EASBizException e) {
				throw new Exception(MyMsg.loginUser_find_error);
			}
	}
	  
	  public static void logInvoiceOrPrint(Context ctx, String bizSysNo, String request, String respon, IntefaceStatusEnum status) throws EASBizException, BOSException{
		  InvoiceIntefaceLogInfo iili = new InvoiceIntefaceLogInfo();
		  Map<String,String> params = new HashMap<String,String>();
		  IInvoiceIntefaceLog remoteInstance =null;
			if(ctx != null){
				remoteInstance = InvoiceIntefaceLogFactory.getLocalInstance(ctx);
			}else{
				remoteInstance = InvoiceIntefaceLogFactory.getRemoteInstance();
			}
			if(ctx != null){
				if(ctx.get("Type") != null){
					params.put("Title", 	ctx.get("Type")+"_EAS回传" + bizSysNo);
					//获取之后移除上下文属性
					ctx.remove("Type");
				}else{
					params.put("Title", 	"发票/收据_EAS回传" + bizSysNo);
				}
			}else{
				params.put("Title", "EAS回传" + bizSysNo);
			}
			params.put("RunPerson", bizSysNo + "回传");
			params.put("Description", bizSysNo + "回传调用成功，具体数据调用结果查看响应数据");
			ctx.put("param", params);
			InvoiceIntefaceLogInfo logInfo = EleasingInvoiceHandlerUtilPackage.packageLogInfo(ctx, bizSysNo, request, respon, new Date(), status, iili, new Date(), null, null);
		  remoteInstance.save(logInfo);
	  }
	  
	   public static String doPost(String url, JSONObject json) throws HttpException, IOException{
	        HttpClient httpClient = new HttpClient();
	        PostMethod postMethod = new PostMethod(url);
	        //请求头
	        postMethod.addRequestHeader("accept", "*/*");
	        postMethod.addRequestHeader("connection", "Keep-Alive");
	        //设置json格式传送
	        postMethod.addRequestHeader("Content-Type", "application/json;charset=utf-8");
	        //必须设置下面这个Header
	        postMethod.addRequestHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/58.0.3029.81 Safari/537.36");
	        //添加请求参数
	        postMethod.setRequestBody(json.toString());
	        //响应结果
	        String res = "";
	        int code = httpClient.executeMethod(postMethod);
            if (code == 200 || code == 302){
                res = postMethod.getResponseBodyAsString();
            }
	        return res;
	    }
	   
	   public static String getExMsg4Fail(String msg){
		   JSONObject json = new JSONObject();
		   json.put("code", "500");
		   json.put("msg", msg);
		   return json.toJSONString();
	   }
	   
	   public static Map<String, JSONArray> newPackBill2024(Context ctx, ArrayList<?> selectedIdValues, String type) throws BOSException, EASBizException {
			String view = "cv_invoice_request ";
			if ("printBill".equals(type)) {
				view = "cv_printbill_request";
			}
			Map<String, JSONArray> map = new HashMap<String, JSONArray>();
			String sql = "/*dialect*/select * from " + view + " \n" +
			        "where billid in (\n" + 
			        BizUpdateUtils.getInCond(selectedIdValues) +
			        ")";
			IRowSet rs = null;
			if (ctx == null) {
				//前台
				rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
			} else {
				//后台
				rs = DbUtil.executeQuery(ctx, sql);
			}
			if (rs != null) {
				try {
					while (rs.next()) {
						
						String sourceSysNo = rs.getString("bizSysNo");
						JSONArray array = map.get(sourceSysNo);
						if (array == null) {
							array = new JSONArray();
						}
						JSONObject dataJson = new JSONObject();
						dataJson.put("invoiceId", rs.getString("invoiceId"));//开票任务ID
				    	dataJson.put("contractNumber", rs.getString("contractNumber"));//合同号
				    	dataJson.put("taskType", rs.getString("taskType"));//开票种类·收据 固定值REC
				    	dataJson.put("taskStatus", rs.getString("taskStatus"));//状态
				    	dataJson.put("invoiceNumber", rs.getString("invoiceNumber"));
				    	dataJson.put("amount", rs.getString("amount"));//含税总金额
				    	dataJson.put("principal", rs.getString("principal"));//含税本金，收据不拆本息
				    	dataJson.put("interest", rs.getString("interest"));//含税利息，收据不拆本息
				    	dataJson.put("downloadUrl", rs.getString("downloadUrl"));//发票预览地址
				    	
				    	dataJson.put("remark", rs.getString("remark"));
				    	dataJson.put("invoiceTime", rs.getString("invoiceTime"));
							
							array.add(dataJson);
							map.put(sourceSysNo, array);
					}
				} catch (SQLException e) {
					throw new EASBizException(new NumericExceptionSubItem("", "SQL异常：" + sql));
				} 
			}
	        //返回
			return map;
		}
	   
	   public static void updateInvoiceMapping(Context ctx, ArrayList<?> selectedIdValues) throws EASBizException, BOSException {
			//遍历List集合，进行后续操作
			for (int i = 0; i < selectedIdValues.size(); i++) {
				//检查标记
				boolean isCheck = true;
				try {
					IInvoiceMappingMoreInvoiceEntry iimmeinstanse;
					if (ctx != null) {
						iimmeinstanse = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx);
					}else{
						iimmeinstanse = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance();
					}
					iimmeinstanse.getInvoiceMappingMoreInvoiceEntryInfo("where InvoiceID = '"+selectedIdValues.get(i)+"'");
				} catch (ObjectNotFoundException e) {
					isCheck = false;
				}
				//区分手工流程与接口流程
				if(isCheck){
					IInvoiceMappingMoreInvoiceEntry iimmeinstanseAgain;
					if (ctx != null) {
						iimmeinstanseAgain = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx);
					}else{
						iimmeinstanseAgain = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance();
					}
					InvoiceMappingMoreInvoiceEntryInfo invoiceMappingInfo = iimmeinstanseAgain.getInvoiceMappingMoreInvoiceEntryInfo("where InvoiceID = '"+selectedIdValues.get(i)+"'");
					//中间映射数据表头
					InvoiceMappingInfo invoiceMappingParent = invoiceMappingInfo.getParent();
					//开票单信息
					IMakeInvoice instance;
					if (ctx != null) {
						instance = MakeInvoiceFactory.getLocalInstance(ctx);
					}else{
						instance = MakeInvoiceFactory.getRemoteInstance();
					}
					MakeInvoiceInfo makeInvoiceInfo = instance.getMakeInvoiceInfo("select *,company.*,entries.* where id = '"+selectedIdValues.get(i)+"'");
					//非空且发票号不为空的时候
					if(makeInvoiceInfo!= null && makeInvoiceInfo.getInvoiceNo() != null && !"".equals(makeInvoiceInfo.getInvoiceNo())){
						//存在中间数据映射-接口传递
						if(invoiceMappingInfo != null){
							//更新状态·表头
							invoiceMappingParent.setCurrentStatus(InvoiceTypeEnum.INVOICED);//状态为已返回
							//更新字段
							SelectorItemCollection sc = new SelectorItemCollection();
							sc.add(new SelectorItemInfo("currentStatus"));
							//数据库更新
							IInvoiceMapping imInstance;
							if (ctx != null) {
								imInstance = InvoiceMappingFactory.getLocalInstance(ctx);
							}else{
								imInstance = InvoiceMappingFactory.getRemoteInstance();
							}
							imInstance.updatePartial(invoiceMappingParent, sc);
							//更新发票代码、发票号码、发票下载地址、开票完成时间
							invoiceMappingInfo.setInvoiceDone_Code(makeInvoiceInfo.getInvoiceNumber());
							invoiceMappingInfo.setInvoiceDone_Number(makeInvoiceInfo.getInvoiceNo());
							invoiceMappingInfo.setInvoiceDownloadURL(makeInvoiceInfo.getInvoiceUrl());
							invoiceMappingInfo.setInvoiceDoneCreatTime(new Date());
							//更新字段·分录
							SelectorItemCollection sc2 = new SelectorItemCollection();
							sc2.add(new SelectorItemInfo("InvoiceDone_Code"));
							sc2.add(new SelectorItemInfo("InvoiceDone_Number"));
							sc2.add(new SelectorItemInfo("InvoiceDownloadURL"));
							sc2.add(new SelectorItemInfo("InvoiceDoneCreatTime"));
							//数据库更新
							IInvoiceMappingMoreInvoiceEntry immieInstance;
							if (ctx != null) {
								immieInstance = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx);
							}else{
								immieInstance = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance();
							}
							immieInstance.updatePartial(invoiceMappingInfo, sc2);
						}
					}
				}
			}
		}
	   
	   public static String getBizSysNo(Context ctx, String id){
		   try {
			ISourceSys remoteInstance = null;
			   if (ctx == null) {
				   remoteInstance =  SourceSysFactory.getRemoteInstance();
			   } else {
				   remoteInstance =  SourceSysFactory.getLocalInstance(ctx);
			   }
			   SourceSysInfo s = remoteInstance.getSourceSysInfo(new ObjectUuidPK(id));
			   return s.getNumber();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   return null;
	   }
	public static void logBizCallBack(Context ctx, String bizSysNo,
			String bizMethodNo, String tranNo, String request, String response, StateEnum status, boolean manual) {
		// TODO Auto-generated method stub
		try {
			IBizInteractLog instance = BizInteractLogFactory.getLocalInstance(ctx);
			BizInteractLogInfo billInfo = new BizInteractLogInfo();
			if (manual) {
				//如果是人工推送
				billInfo.setManual(true);
				billInfo.setManualDate(new Date());
				billInfo.setManualUser(UserFactory.getLocalInstance(ctx).getUserByID(ctx.getCaller()));
				billInfo.setTransacteNum("人工操作，无交易码");
			}
			billInfo.put("prefix", "BIZCALL");
			String num = CommonUtilFacadeFactory.getLocalInstance(ctx).getCustomNum(
					billInfo, 6);
			billInfo.setNumber(num);
			billInfo.setRequest(BizUpdateUtils.String2file(request));
			billInfo.setResponse(BizUpdateUtils.String2file(response));
			billInfo.setBizSys(BizUpdateUtils.getSourceSysByNum(ctx, bizSysNo));
			billInfo.setBizMethod(BizUpdateUtils.getBizMethodByNum(ctx, bizMethodNo));
			billInfo.setTransacteNum(tranNo);
			billInfo.setState(status);
			billInfo.setCreateTime(new Timestamp(System.currentTimeMillis()));
			billInfo.setBizDate(new Date());
			instance.save(billInfo);
		} catch (BOSException e) {
			e.printStackTrace();
		} catch (EASBizException e) {
			e.printStackTrace();
		}
	}
	
	public static void clearRedisCacheWhenSave(Context ctx){
		boolean isAutoClear = false;
		try {
			if (ctx == null) {
				JSONObject templateJson = com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory.getRemoteInstance().getTemplateJson("redis_auto_clear");
				System.out.println("callback_job_config配置" + templateJson.toJSONString());
				isAutoClear = templateJson.getBoolean("isAutoClear");
			} else {
				JSONObject templateJson = com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory.getLocalInstance(ctx).getTemplateJson("redis_auto_clear");
				System.out.println("callback_job_config配置" + templateJson.toJSONString());
				isAutoClear = templateJson.getBoolean("isAutoClear");
			}
		} catch (BOSException e) {
			System.out.println(e.getMessage());
			return;
		}
		if (isAutoClear) {
			RedisUtil.clearCache(ctx);
		}
	}
	
	public static void insertIntoTable4Job(Context ctx, List paramsList) {
		System.out.println("批量插入ct_bizupdate_mulsys_job：" + paramsList.size());
		String sql = "insert into ct_bizupdate_mulsys_job (job_title, interfacelog_id, createtime, type, endtime) values (?, ?, ?, ?, ?)";
		try {
			DbUtil.executeBatch(ctx, sql, paramsList);
		} catch (BOSException e) {
			System.out.println("insertIntoTable4Invoice异常" + e.getMessage());
		}
	}
	public static void insertIntoTable4Invoice(Context ctx, List paramsList) {
		System.out.println("批量插入ct_bizupdate_invoice：" + paramsList.size());
		String sql = "insert into ct_bizupdate_invoice (mapping_id, json, createtime) values (?, ?, ?)";
		try {
			DbUtil.executeBatch(ctx, sql, paramsList);
		} catch (BOSException e) {
			System.out.println("insertIntoTable4Invoice异常" + e.getMessage());
		}
	}
}
