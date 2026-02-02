package com.kingdee.eas.custom.basedata.app;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.org.OrgType;
import com.kingdee.eas.basedata.org.OrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigCollection;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4FilterCollection;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4UserFilterCollection;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.businessbills.IntefaceStatusEnum;
import com.kingdee.eas.custom.businessbills.RoleLevelEnum;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.utils.BizInterfaceLogUtils;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.framework.CoreBillBaseInfo;
import com.kingdee.eas.tm.im.util.EleasingInvoiceHandlerUtil;
import com.kingdee.eas.tm.im.util.EleasingInvoiceHandlerUtilPackage;
import com.kingdee.eas.tm.im.util.ResInvoice4EleasingInterfaceUtil;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.util.StringUtils;

/**
 * 税务发票接口功能
 * @author weishengli
 * @date 2019.09.23
 * @description 税务发票相关内容数据导入接口
 *
 */
public class Invoice4EleasingFacadeControllerBean extends AbstractInvoice4EleasingFacadeControllerBean
{
    /**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = 4365192281611583636L;
	/**
	 * 日志对象
	 */
	private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.basedata.app.Invoice4EleasingFacadeControllerBean");
	/**
	 * 日期格式化对象
	 */
	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");  
	SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");  
/****************************************PART 0 接口访问入口（基础验证）********************END*****************************************/	
	/**
	 * 创建开票申请单具体功能方式
	 */
    protected String _creatMakeInvoiceReq(Context ctx, String data, String timeStamp, boolean isEncrypt, String eleasingCode, String bizSysNo)throws BOSException, EASBizException{
    	long start = System.currentTimeMillis();
    	long jiaoyan = 0, run = 0, mapping = 0;
    	//返回结果字符串承载
    	String result = "";
    	//接口传递报文保存配置（保存路径、编码）
    	String savePath = "";
    	String saveCode = "";
    	//接口调用开始时间
    	Date startDate = new Date();
    	//接口调用状态·就绪
    	IntefaceStatusEnum statusInterface = IntefaceStatusEnum.START;
    	//接口日志
    	InvoiceIntefaceLogInfo iili = new InvoiceIntefaceLogInfo();
    	String checkSysNoResult = checkBizSourceSys(ctx, bizSysNo);
    	logger.info(">>>>>接口调用开始---START <<<<<");
    	if (StringUtils.isEmpty(timeStamp)) {
    		//时间戳空值验证
    		logger.error("[→→→时间戳为空，请检查接口调用数据！←←←]");
    		result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(101, false, new Date(), "接口调用所需时间戳为空，请检查后重新调用。", null);
    		statusInterface = IntefaceStatusEnum.FAILD;
    		iili.setDescription("接口参数时间戳为空。");
		} else if (checkSysNoResult != null) {
    		//时间戳空值验证
    		logger.error("[→→→" + checkSysNoResult +"，请检查接口调用数据！←←←]");
    		result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(103, false, new Date(), "接口调用" + checkSysNoResult +"，请检查后重新调用。", null);
    		statusInterface = IntefaceStatusEnum.FAILD;
    		iili.setDescription(checkSysNoResult);
		} else if (StringUtils.isEmpty(data)){
			//接口数据空值验证
			logger.error("[→→→接口数据为空，请检查接口调用数据！←←←]");
    		result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(102, false, new Date(), "接口调用数据为空，请检查后重新调用。", null);
    		statusInterface = IntefaceStatusEnum.FAILD;
    		iili.setDescription("接口调用数据为空。");
		} else if (StringUtils.isEmpty(eleasingCode)){
			//接口数据空值验证
			logger.error("[→→→接口交易码为空，请检查接口调用数据！←←←]");
    		result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(102, false, new Date(), "接口交易码为空，请检查后重新调用。", null);
    		statusInterface = IntefaceStatusEnum.FAILD;
    		iili.setDescription("接口交易码为空。");
		} else {
			//加载接口配置信息（编码唯一）
			IBizInterfaceConfig instance = BizInterfaceConfigFactory.getLocalInstance(ctx);
			BizInterfaceConfigCollection bizInterfaceConfigColTest = instance.getBizInterfaceConfigCollection();
			
			
			BizInterfaceConfigCollection bizInterfaceConfigCol = BizInterfaceConfigFactory
			.getLocalInstance(ctx).getBizInterfaceConfigCollection("where interfaceNumber = 'BIZ_INTER_KP'");
			
			BizInterfaceConfigInfo bizInterfaceConfigInfo = null;
			if (bizInterfaceConfigCol.size()>0)
				bizInterfaceConfigInfo=bizInterfaceConfigCol.get(0);
			
			SourceSysInfo bizSys = SourceSysFactory.getLocalInstance(ctx).getSourceSysCollection("where number = '" + bizSysNo +"'").get(0);
			iili.setBizSys(bizSys);
			iili.setEleasingCode(eleasingCode);
			//判断EAS系统中接口是否已做配置
			if (bizInterfaceConfigInfo != null) {
				//报文保存路径，编码
				savePath = bizInterfaceConfigInfo.getSavePath();
				saveCode = bizInterfaceConfigInfo.getMassageCode().getValue();
				//过滤条件
				BizInterfaceConfigEntry4FilterCollection dataFilter = bizInterfaceConfigInfo.getEntry4Filter();
				//用户过滤
				BizInterfaceConfigEntry4UserFilterCollection entry4UserFilter = bizInterfaceConfigInfo.getEntry4UserFilter();
				//用户验证
//				boolean checkUserAndRole = checkUserAndRole(ctx, entry4UserFilter);
				try {
					BizUpdateUtils.isUserLeggel(ctx, bizSysNo);
				} catch (Exception e) {
					logger.error("[→→→编码为'BIZ_INTER_KP'的接口当前用户无权访问！←←←]");
			    	result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), e.getMessage(), null);
			    	statusInterface = IntefaceStatusEnum.FAILD;
			    	iili.setDescription("接口无权访问。");
				}
					//判断配置中接口是否已开启
					if (bizInterfaceConfigInfo.isInterfaceStatus()) {
						//判断接口传输方式是否为加密
						if (bizInterfaceConfigInfo.isInterfaceEncryption()) {
							//加密处理-暂未启用-见末尾
						} else {
							/*
							 * 未加密
							 */
							if (isEncrypt) {
								logger.error("[→→→编码为'BIZ_INTER_KP'的接口EAS配置为不加密传输，但调用方式为加密！←←←]");
						   		result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), "EAS系统中当前接口配置为不加密传输，请更改调用方式或联系相关人员调整为加密后重新调用。", null);
						   		statusInterface = IntefaceStatusEnum.FAILD;
						    	iili.setDescription("当前接口配置为非加密传输，接口调用方式为加密。");
							}else{
								jiaoyan = System.currentTimeMillis();
								//数据集
								JSONArray dataArray = JSONArray.parseArray(data);
								//错误信息数据集
								JSONArray errordataArray = new JSONArray();
								//错误信息提示
								StringBuffer errorMsgTemp = new StringBuffer("");
								//开票任务ID组合
								StringBuffer bizNumbers = new StringBuffer("");
								String bizTypeNumber = "";
								/**
								 * BEFORE.0 开票任务唯一标识验证 
								 */
								for (int i = 0; i < dataArray.size(); i++) {
									//数据数组
									JSONObject dataParam = dataArray.getJSONObject(i);
									//开票任务编号
									String bizId = dataParam.getString("bizID");
									//数据校验
									if (StringUtils.isEmpty(bizId)) {
										//唯一标识为空
										logger.error("[→→→接口数据中第"+(i+1)+"条记录唯一标识（开票任务号）为空，请检查接口调用数据！←←←]");
										errorMsgTemp.append("[接口调用数据中第"+(i+1)+"条记录唯一标识（开票任务号）为空。]");
									} else {
										//日志对象中开票任务单号拼接
										bizNumbers.append(bizId+"、");
									}
									bizTypeNumber = dataParam.getString("bizTypeNumber");
								}
								//留痕，后续有用
								iili.put("bizTypeNumber", bizTypeNumber);
								iili.put("transNo", eleasingCode);
								
								/**
								 * BEFORE.1 接口数据映射封装
								 * @ADD weishengli 2020-10-21 判断是否为新版本接口
								 */
								StringBuffer errorMsg = EleasingInvoiceHandlerUtilPackage.packageInterfaceMapping(ctx, bizSysNo, eleasingCode, data,iili,bizInterfaceConfigInfo.isIsNewInvoice(), errordataArray);

								 mapping = System.currentTimeMillis();
								 //同步执行，或者手工执行的报文需要立马执行
								 if (!bizSys.isIsAsyn() || "EAS手动执行".equals(eleasingCode)) {
//									 同步
									 /**
										 * EXECUT 执行数据处理  errordataArray无论错误正确都会记录
										 * @ADD weishengli 2020-10-21 判断是否为新版本接口
										 */
										String resultStr = runDataWithFilter(ctx,bizSysNo, eleasingCode, data,dataFilter,iili,errordataArray,bizInterfaceConfigInfo.isIsNewInvoice());
										if (resultStr.length() >0) {
											errorMsgTemp.append("[接口调用数据调用失败："+resultStr+"]");
											logger.error("[→→→编码为'BIZ_INTER_KP'的接口数据中调用失败，原因为："+resultStr+"！←←←]");
										} 
								 } else {
										//可能未封装成功映射数据
//										String dataTemp = data;
										if (errorMsg.length() >0) {
											errorMsgTemp.append("[接口调用数据中："+errorMsg.toString()+"]");
											logger.error("[→→→编码为'BIZ_INTER_KP'的接口中："+errorMsg+"！←←←]");
//											JSONArray arrayTemp = JSONArray.parseArray(data);
											splitLogWhenFail(ctx, bizSysNo, eleasingCode, data, iili, errordataArray, errorMsg);
//											data = arrayTemp.toJSONString();
//											errorMsgTemp = new StringBuffer();
										}
								 }
								 
								 
								
								run = System.currentTimeMillis();
								/*
								 * 日志对象赋值
								 * 2019.12.11修改：拼接内容过长适配
								 */
								if(bizNumbers.length() > 20){
									iili.setBizId("大批量任务，请查看具体请求信息。");
								}else{
									iili.setBizId(bizNumbers.toString());
								}
								//存在错误信息
								if(errorMsgTemp.length() > 0){
									result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), errorMsgTemp.toString(), errordataArray);
									statusInterface = IntefaceStatusEnum.FAILD;
									//控制日志对象中错误信息长度
									if(errorMsgTemp.length() > 20){
										iili.setDescription("接口部分调用失败，信息较长，请查看具体响应信息。");
									}else{
										iili.setDescription("接口部分调用失败，原因："+errorMsgTemp.toString()+"。");
									}
									logger.error("[→→→编码为'BIZ_INTER_KP'的接口调用失败！←←←]");
								}else{
									if (!bizSys.isIsAsyn()  || "EAS手动执行".equals(eleasingCode)) {
										//如果是同步
										statusInterface = IntefaceStatusEnum.SUCCEED;
									} else {
										statusInterface = IntefaceStatusEnum.READY;
									}
									result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(200, true, new Date(), "EAS系统中当前接口调用成功。", null);
//									statusInterface = IntefaceStatusEnum.SUCCEED;
									iili.setDescription("EAS系统中当前接口调用成功。");
									logger.info("[→→→编码为'BIZ_INTER_KP'的接口调用成功！←←←]");
								}
							}
						}
					} else {
						logger.error("[→→→编码为'BIZ_INTER_KP'的接口配置为关闭！←←←]");
				    	result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), "EAS系统中当前接口已关闭，请联系相关人员进行开启后重新调用。", null);
				    	statusInterface = IntefaceStatusEnum.FAILD;
				    	iili.setDescription("接口已关闭。");
					}
			} else {
				logger.error("[→→→当前接口编码为'BIZ_INTER_KP'，请先配置！←←←]");
		    	result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), "EAS系统中当前接口未配置，请联系相关人员进行配置后重新调用。", null);
		    	statusInterface = IntefaceStatusEnum.FAILD;
		    	iili.setDescription("接口未在系统中进行配置。");
			}
		}
    	Long end = System.currentTimeMillis();
    	//接口调用结束时间
    	Date endDate = new Date();
    	//封装日志
    	logger.info("[→→→接口调用日志开始封装！←←←]");
    	if (savePath.length() > 0 && saveCode.length() > 0) {
    		//eleasing的唯一交易码：2020-02-24（暂时不做必填验证2020-02-28）
    		if(!StringUtils.isEmpty(eleasingCode)){
//    			iili.setEleasingCode(eleasingCode);
    			//系统中手动触发功能2020-12-30
    			if("EAS手动执行".equals(eleasingCode)){
    				iili.setIsPersonalRun(true);
    			}
    		}
    		//移除手动执行的上下文属性2020-12-30
    		ctx.remove("param");
    		InvoiceIntefaceLogInfo logInfo = EleasingInvoiceHandlerUtilPackage.packageLogInfo(ctx, bizSysNo, data,result, startDate, statusInterface, iili, endDate,savePath,saveCode);
    		IObjectPK ID = InvoiceIntefaceLogFactory.getLocalInstance(ctx).save(logInfo);
    		/**
    		 * 判断是否失败，用于回传
    		 * @date 2021-02-24
    		 */
    		if(logInfo.getStatusInteface().equals(IntefaceStatusEnum.FAILD)){
    			 try {
		        	  //加载接口配置信息（编码唯一）
		    		BizInterfaceConfigInfo bizInterfaceConfigInfo = BizInterfaceConfigFactory.getLocalInstance(ctx).getBizInterfaceConfigInfo("where interfaceNumber = 'BIZ_INTER_KP'");
		    		//判断EAS系统中接口是否已做配置
		    		if (bizInterfaceConfigInfo != null) {
						InvoiceIntefaceLogInfo invoiceIntefaceLogInfo = InvoiceIntefaceLogFactory.getLocalInstance(ctx).getInvoiceIntefaceLogInfo("where id='"+logInfo.getId()+"'");
						if (invoiceIntefaceLogInfo != null) {
							//文件路径动态处理
//							String dyncFolderRes = "";
//							String[] returnParam = BizUpdateUtils.file2String(invoiceIntefaceLogInfo.getReturnParam()).split("&");
//							if(returnParam[0] != null && !"".equals(returnParam[0])){
//								dyncFolderRes = returnParam[0]+	returnParam[1].substring(0, 8)+"\\";
//							}
//							String resPonse = InvoiceIntefaceLogFactory.getLocalInstance(ctx).readDateFromFileByJsonCashUtil(dyncFolderRes, returnParam[1], bizInterfaceConfigInfo.getMassageCode().getValue());
							String resPonse = BizUpdateUtils.file2String(invoiceIntefaceLogInfo.getReturnParam());
							JSONObject responseJson = JSONObject.parseObject(formatJsonStrByFastJson(resPonse,"res"));
							if(responseJson != null && !StringUtils.isEmpty(responseJson.getString("result"))){
								JSONArray array = responseJson.getJSONArray("result");
								//数组
								JSONArray dataArray = new JSONArray();
								for (int i = 0; i < array.size(); i++) {
									JSONObject ob = array.getJSONObject(i);
									if(ob.getString("success") != null && !"".equals(ob.getString("success")) && !"1".equals(ob.getString("success")) ){
										//请求数据
										JSONObject dataObj = new JSONObject();
										
										//请求数据
										JSONObject dataJson = new JSONObject();
										dataJson.put("invoiceId", ob.getString("revId"));//开票任务ID（对应旧的开票任务ID）
										dataJson.put("taskStatus", "failed");//开票状态
										dataJson.put("remark", ob.getString("reason"));
										String bizTypeNumber = ob.getString("bizTypeNumber");
										//数组赋值
										dataArray.add(dataJson);
										dataObj.put("data", dataArray);
										//回传
//										ResInvoice4EleasingInterfaceUtil.callEleasingInterface(dataObj,ctx);
										
//										new BizInterfaceLogUtils().interfaceEntrance(ctx, bizSysNo, BizUpdateUtils.getBizMethodNumByBizTypeNum(bizTypeNumber), eleasingCode, JSONObject.toJSONString(dataObj), 6);
									}
								}
								BizInteractLogHelperFacadeFactory.getLocalInstance(ctx).deal(bizSysNo, null, null, JSONObject.toJSONString(dataArray), 6);
							}
						}
		    		}
		        } catch (EASBizException e) {
					e.printStackTrace();
				} catch (BOSException e) {
					e.printStackTrace();
				}
    		}
    		
    		
    		
    		logger.info("[→→→接口调用日志封装完成，日志对象ID为："+ID.toString()+"！←←←]");
		} else {
			logger.warn("[→→→接口调用报文未配置保存路径及编码，报文不进行保存！←←←]");
		}
    	logger.info(">>>>>接口调用结束---END <<<<<");
    	StringBuffer sb = new StringBuffer();
    	long spentTime = end - start;
		sb.append("总耗时：").append(BizUpdateUtils.formatSpendTime(spentTime ))
		.append("（校验：").append(BizUpdateUtils.formatSpendTime(jiaoyan - start))
		.append("，映射：").append(BizUpdateUtils.formatSpendTime(mapping - jiaoyan))
		.append("，执行：").append(BizUpdateUtils.formatSpendTime(run - mapping)).append("）");
		System.out.println(sb.toString());
        return result;
    }
    
	/**
	 * 如果存在失败的报文，则分割出待执行的正确报文，将错误的报文直接返回
	 * 并且初始化data，errordataArray等参数
	 * @param ctx
	 * @param bizSysNo
	 * @param eleasingCode
	 * @param data
	 * @param iili
	 * @param errordataArray
	 * @param errorMsg
	 * @throws EASBizException
	 * @throws BOSException
	 */
	private void splitLogWhenFail(Context ctx, String bizSysNo, String eleasingCode,
			String data, InvoiceIntefaceLogInfo iili, JSONArray errordataArray,
			StringBuffer errorMsg) throws EASBizException, BOSException {
		Set<String> errorBizId = new HashSet<String>();
		JSONArray jsonData = JSONArray.parseArray(data);
		JSONArray jsonDataFinal = new JSONArray();
		if (jsonData.size() != errordataArray.size()) {
			for (int i = 0; i < errordataArray.size(); i++) {
				JSONObject json = errordataArray.getJSONObject(i);
				errorBizId.add(json.getString("revId"));
			}
			for (int j = 0; j < jsonData.size(); j++) {
				//对应数据结果
				JSONObject dataParams = jsonData.getJSONObject(j);
				String bizIDTemp = dataParams.getString("bizID");
				if (errorBizId.contains(bizIDTemp)) {
					//如果包含这个ID，则需要剔除
					jsonData.remove(j);
					jsonDataFinal.add(dataParams);
				}
			}
			data = jsonData.toJSONString();
			InvoiceIntefaceLogInfo clone = (InvoiceIntefaceLogInfo) iili.clone();
//			String result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), "调用失败，已拆分", errordataArray);
			String result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(200, true, new Date(), "EAS系统中当前接口调用成功。", null);
			ctx.remove("param");
			InvoiceIntefaceLogInfo logInfoTemp = EleasingInvoiceHandlerUtilPackage.packageLogInfo(ctx, bizSysNo, jsonData.toJSONString(), result, new Date(), IntefaceStatusEnum.READY, clone, new Date(), null, null);
    		IObjectPK cloneID = InvoiceIntefaceLogFactory.getLocalInstance(ctx).save(logInfoTemp);
			
			
			
//			clone.setDataParam(BizUpdateUtils.String2file(data.toJSONString()));
//			clone.setReturnParam(BizUpdateUtils.String2file(errordataArray.toJSONString()));
//			clone.setStatusInteface(IntefaceStatusEnum.FAILD);
//			
//			IObjectPK cloneID = InvoiceIntefaceLogFactory.getLocalInstance(ctx).save(clone);
			
			
			iili.setLogTitle(iili.getLogTitle() + "-拆分");
			iili.setNumber(cloneID.toString());
			//正确的报文已经落表，将错误的集合返回
			data = jsonDataFinal.toJSONString();
		} 
	}

	/**
     * 执行接口数据（*）
     * @param ctx 内容对象
     * @param data	数据
     * @param dataFilter 数据过滤器
     * @param iili 日志对象
	 * @param errorArray 详细错误信息
	 * @param isNewInvoice 是否为新版本开票 ADD BY weishengli 2020-10-21 兼容总部补丁改造
     */
	private String runDataWithFilter(Context ctx, String bizSysNo, String transNo, String data, BizInterfaceConfigEntry4FilterCollection dataFilter, InvoiceIntefaceLogInfo iili, JSONArray errorArray, boolean isNewInvoice) {
		StringBuffer errorMsg = new StringBuffer("");
		try {
			if(isNewInvoice){
				EleasingInvoiceHandlerUtil.newInvoiceHandle(ctx, bizSysNo, transNo, data, dataFilter, iili, errorArray, errorMsg);
			}else{
				EleasingInvoiceHandlerUtil.oldInvoiceHandle(ctx, bizSysNo, data, dataFilter, iili, errorArray, errorMsg);
			}
		} catch (Exception e) {
			e.printStackTrace();
			errorMsg.append("服务器异常，请查看日志！");
		} 
		return errorMsg.toString();
	}
	
/****************************************PART 0 接口访问入口（基础验证）********************END*****************************************/	 
	
	 
/****************************************PART 2 用户验证&结果集输出对象封装&日志对象封装********************START***************************************/	
	/**
     * 验证访问接口的用户和权限
     * @param ctx
     * @param entry4UserFilter
     */
	private boolean checkUserAndRole(Context ctx,BizInterfaceConfigEntry4UserFilterCollection entry4UserFilter) {
		//验证结果
		boolean isCanVisit = false;
		//字符串承载
		StringBuffer sb = new StringBuffer("");
		//获取当前登录用户
		UserInfo user = ContextUtil.getCurrentUserInfo(ctx);
		for(int k = 0; k < entry4UserFilter.size(); k++){
			String userName = entry4UserFilter.get(k).getUserName();
			//存在配置用户
			if(userName.equals(user.getNumber())){
				RoleLevelEnum roleLevel = entry4UserFilter.get(k).getRoleLevel();
				sb.append("true");
				logger.error("[→→→接口用户验证成功，用户："+userName+"，权限为："+roleLevel.getName()+"，可以访问接口！←←←]");
			}else{
				sb.append("false");
			}
		}
		//返回结果
		if(sb.toString().contains("true")){
			isCanVisit = true;
		}
		return isCanVisit;
	}
	
	/**
	 * 获取编码规则，自动生成编码
	 * @param ctx 上下文对象
	 * @param info	对象
	 * @return 返回值
	 */
	public  String getNewNumber(Context ctx,CoreBillBaseInfo info){
		String number = "";
		ICodingRuleManager iCodingRuleManager = null;
		OrgUnitInfo orgUnit = ContextUtil.getCurrentOrgUnit(ctx, OrgType.ControlUnit);
		if(orgUnit == null) {return null;}
		try {
			iCodingRuleManager = CodingRuleManagerFactory.getLocalInstance(ctx);
			if(iCodingRuleManager.isExist(info, orgUnit.getId().toString()))
				number = iCodingRuleManager.getNumber(info, orgUnit.getId().toString());
			else
				return null;
		} catch (EASBizException e) {
			e.printStackTrace();
		} catch (BOSException e) {
			e.printStackTrace();
		}
		return number;
	}
/****************************************PART 2 用户验证&结果集输出对象封装&日志对象封装********************END*****************************************/	
	 /**
     * 格式化JSON串
     * @param oldJsonStr	旧JSON串
     * @param type 接受和返回类型
     * @return	新JSON串
     * @description 使用fastJson格式化JSON
     */
    private String formatJsonStrByFastJson(String oldJsonStr, String type) {
    	if("rec".equals(type)){
    		JSONArray json = JSONArray.parseArray(oldJsonStr);
    		String formatJsonStr = JSON.toJSONString(json,SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue,SerializerFeature.WriteDateUseDateFormat);
    		return formatJsonStr;
    	}else {
    		JSONObject json = JSONObject.parseObject(oldJsonStr);
    		String formatJsonStr = JSON.toJSONString(json,SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue,SerializerFeature.WriteDateUseDateFormat);
    		return formatJsonStr;
    	}
	}
	/*
	 * 加密
	 */
	/*if (isEncrypt) {
		logger.error("[→→→数据解密中......←←←]");
		//解密数据
		if (bizInterfaceConfigInfo.getEncryptRole() != null && !StringUtils.isEmpty(bizInterfaceConfigInfo.getEncryptRole())) {
			String dncodeStr = SymmetricEncoder.AESDncode(bizInterfaceConfigInfo.getEncryptRole(), data);
			logger.error("[→→→数据解密成功！←←←]");
			//数据集
			JSONArray dataArray = JSONArray.parseArray(dncodeStr);
			//错误信息数据集
			JSONArray errordataArray = new JSONArray();
			//错误信息提示
			StringBuffer errorMsgTemp = new StringBuffer("");
			//开票任务ID组合
			StringBuffer bizNumbers = new StringBuffer("");
			*//**
			 * BEFORE.0 开票任务唯一标识验证 
			 *//*
			for (int i = 0; i < dataArray.size(); i++) {
				//数据数组
				JSONObject dataParam = dataArray.getJSONObject(i);
				//开票任务编号
				String bizId = dataParam.getString("bizID");
				//数据校验
				if (StringUtils.isEmpty(bizId)) {
					//唯一标识为空
					logger.error("[→→→接口数据中第"+(i+1)+"条记录唯一标识（开票任务号）为空，请检查接口调用数据！←←←]");
					errorMsgTemp.append("[接口调用数据中第"+(i+1)+"条记录唯一标识（开票任务号）为空。]");
				} else {
					//日志对象中开票任务单号拼接
					bizNumbers.append(bizId+"、");
				}
			}
			*//**
			 * BEFORE.1 接口数据映射封装
			 * @ADD weishengli 2020-10-21 判断是否为新版本接口
			 *//*
			StringBuffer errorMsg = EleasingInvoiceHandlerUtilPackage.packageInterfaceMapping(ctx,dncodeStr,iili,bizInterfaceConfigInfo.isIsNewInvoice());
			//可能未封装成功映射数据
			if (errorMsg.length() >0) {
				errorMsgTemp.append("[接口调用数据中："+errorMsg.toString()+"]");
				logger.error("[→→→编码为'BIZ_INTER_KP'的接口中："+errorMsg+"！←←←]");
			}
			*//**
			 * EXECUT 执行数据处理
			 * @ADD weishengli 2020-10-21 判断是否为新版本接口
			 *//*
			String resultStr = runDataWithFilter(ctx,dncodeStr,dataFilter,iili,errordataArray,bizInterfaceConfigInfo.isIsNewInvoice());
			if (resultStr.length() >0) {
				errorMsgTemp.append("[接口调用数据调用失败："+resultStr+"]");
				logger.error("[→→→编码为'BIZ_INTER_KP'的接口数据中调用失败，原因为："+resultStr+"！←←←]");
			} 
			//日志对象赋值
			iili.setBizId(bizNumbers.toString());
			//存在错误信息
			if(errorMsgTemp.length() > 0){
				result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), errorMsgTemp.toString(), errordataArray);
				statusInterface = IntefaceStatusEnum.FAILD;
				//控制日志对象中错误信息长度
				if(errorMsgTemp.length() > 20){
					iili.setDescription("接口部分调用失败，信息较长，请查看具体响应信息。");
				}else{
					iili.setDescription("接口部分调用失败，原因："+errorMsgTemp.toString()+"。");
				}
				logger.error("[→→→编码为'BIZ_INTER_KP'的接口调用失败！←←←]");
			}else{
				result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(200, true, new Date(), "EAS系统中当前接口调用成功。", null);
				statusInterface = IntefaceStatusEnum.SUCCEED;
				iili.setDescription("EAS系统中当前接口调用成功。");
				logger.info("[→→→编码为'BIZ_INTER_KP'的接口调用成功！←←←]");
			}
		}else{
			logger.error("[→→→编码为'BIZ_INTER_KP'的接口加密，但未配置密钥！←←←]");
			logger.error("[→→→数据解密失败！←←←]");
	   		result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(500, false, new Date(), "EAS系统中当前接口未设置密钥，请联系相关人员调整后重新调用。", null);
	   		statusInterface = IntefaceStatusEnum.FAILD;
    		iili.setDescription("当前接口未设置密钥。");
		}
	}else{
		logger.error("[→→→编码为'BIZ_INTER_KP'的接口EAS配置为加密传输，但调用方式为不加密！←←←]");
    	result = EleasingInvoiceHandlerUtilPackage.packageResponseStr(202, false, new Date(), "EAS系统中当前接口配置为加密传输，请更改调用方式或联系相关人员调整为不加密后重新调用。", null);
    	statusInterface = IntefaceStatusEnum.FAILD;
   		iili.setDescription("当前接口配置为加密传输，接口调用方式为非加密。");
	}*/
    
    private String checkBizSourceSys(Context ctx, String bizSysNo){
    	if (StringUtils.isEmpty(bizSysNo)) {
    		return "业务来源编码为空";
    	}
    	//校验业务来源编码
		try {
			EleasingFacadeUtil.checkSourceSys(ctx, bizSysNo);
		} catch (Exception e) {
			return e.getMessage();
		}
		return null;
    }
}