package com.kingdee.eas.tm.im.util;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.swing.StringUtils;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectStringPK;
import com.kingdee.bos.json.JSONException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.BizTypeInfo;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.IncomeConfirmCacheTaskFacadeFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.InvoiceTypeEnum;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogHelperFacadeFactory;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacadeFactory;
import com.kingdee.eas.custom.gl.dei.util.DeiUtil;
import com.kingdee.eas.tm.im.MakeInvoiceCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.MakeInvoiceReqFactory;
import com.kingdee.eas.tm.im.MakeInvoiceReqInfo;
import com.kingdee.eas.tm.im.TaxSeparationFactory;
import com.kingdee.eas.tm.im.TaxSeparationInfo;

/**
 * 开票内容处理器-新版本开票兼容改造
 * @author weishengli
 * @date 2020-10-21
 */
public class EleasingInvoiceHandlerUtilProcess {

	/**
	 * 日志对象
	 */
	private static Logger logger = Logger.getLogger("com.kingdee.eas.tm.im.util.EleasingInvoiceHandlerUtilProcess");
	/**
	 * 开发票
	 * @param ctx	上下文对象
	 * @param dataParams	数据集
	 * @param iili 日志对象
	 * @param errorMsg 错误信息
	 * @param alongErrorMsg 单条提示信息
	 * @param isNewInvoice 是否为新版本开票
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	public static void creatInvoiceReq(Context ctx, String bizSysNo, JSONObject dataParams, InvoiceIntefaceLogInfo iili, StringBuffer errorMsg, StringBuffer alongErrorMsg, boolean isNewInvoice) throws EASBizException, BOSException {
		//封装开票申请单
		logger.info("[→→→封装开票申请单开始！←←←]");
		if(isNewInvoice){
			MakeInvoiceReqInfo miri = EleasingInvoiceHandlerUtilPackage.packageMakeInvoiceReq(ctx, bizSysNo, dataParams,errorMsg,alongErrorMsg);
			//用单条错误信息判断
			if (alongErrorMsg.length() > 0) {
				logger.info("[→→→开票任务：[唯一标识："+dataParams.getString("bizID")+"]对应开票申请单保存失败，原因："+errorMsg.toString()+"！←←←]");
			}else{
				//开票申请单数据保存
				IObjectPK ID = MakeInvoiceReqFactory.getLocalInstance(ctx).save(miri);
				logger.info("[→→→开票任务：[唯一标识："+dataParams.getString("bizID")+"]对应开票申请单保存成功，ID为："+ID.toString()+"！←←←]");
				//更新税务数据映射
				InvoiceMappingInfo invoiceMappingInfo = InvoiceMappingFactory.getLocalInstance(ctx).getInvoiceMappingInfo("where InvoiceTaskId = '"+dataParams.getString("bizID")+"' and bizSys.number = '" + bizSysNo +"'");
				if(invoiceMappingInfo != null){
					//封装税务数据映射分录
					InvoiceMappingMoreInvoiceEntryInfo entryInfo = new InvoiceMappingMoreInvoiceEntryInfo();
					//开票申请单ID
					entryInfo.setInvoiceReqID(ID.toString());
					//开票申请单创建时间
					entryInfo.setInvoiceReqCreatTime(new Date());
					//子表关系
					entryInfo.setParent(invoiceMappingInfo);
					//数据库更新
					InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx).save(entryInfo);
					//更新状态
					invoiceMappingInfo.setCurrentStatus(InvoiceTypeEnum.CREAT_INVOICEREQ);
					//更新字段
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("currentStatus"));
					//数据库更新
					InvoiceMappingFactory.getLocalInstance(ctx).updatePartial(invoiceMappingInfo, sc);
				}
				//如果是数电票
				EleasingInvoiceHandlerUtilPackage.deiMakeInvoiceReqXH(ctx, dataParams.getString("bizID"), ID.toString());
			}
		}else{
			TaxSeparationInfo tsi = EleasingInvoiceHandlerUtilPackage.packageTaxSeparation(ctx,dataParams,errorMsg,alongErrorMsg);
			if (errorMsg.length() > 0) {
				logger.info("[→→→开票任务：[唯一标识："+dataParams.getString("bizID")+"]对应开票申请单保存失败，原因："+errorMsg.toString()+"！←←←]");
			}else{
				//开票申请单数据保存
				IObjectPK ID = TaxSeparationFactory.getLocalInstance(ctx).save(tsi);
				logger.info("[→→→开票任务：[唯一标识："+dataParams.getString("bizID")+"]对应开票申请单保存成功，ID为："+ID.toString()+"！←←←]");
				//更新税务数据映射
				InvoiceMappingInfo invoiceMappingInfo = InvoiceMappingFactory.getLocalInstance(ctx).getInvoiceMappingInfo("where InvoiceTaskId = '"+dataParams.getString("bizID")+"'");
				if(invoiceMappingInfo != null){
					//封装税务数据映射分录-控制为仅有一个分录
					if(invoiceMappingInfo.getMoreInvoiceEntry().size() > 0){
						InvoiceMappingMoreInvoiceEntryInfo entryInfo = invoiceMappingInfo.getMoreInvoiceEntry().get(0);
						//开票申请单ID
						entryInfo.setInvoiceReqID(ID.toString());
						//开票申请单创建时间
						entryInfo.setInvoiceReqCreatTime(new Date());
						//更新字段
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add(new SelectorItemInfo("InvoiceReqID"));
						sc.add(new SelectorItemInfo("InvoiceReqCreatTime"));
						//数据库更新
						InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx).updatePartial(entryInfo, sc);
					}else{
						InvoiceMappingMoreInvoiceEntryInfo entryInfo = new InvoiceMappingMoreInvoiceEntryInfo();
						//开票申请单ID
						entryInfo.setInvoiceReqID(ID.toString());
						//开票申请单创建时间
						entryInfo.setInvoiceReqCreatTime(new Date());
						//子表关系
						entryInfo.setParent(invoiceMappingInfo);
						//数据库更新
						InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx).save(entryInfo);
					}
					//更新状态
					invoiceMappingInfo.setCurrentStatus(InvoiceTypeEnum.CREAT_INVOICEREQ);
					//更新字段
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("currentStatus"));
					//数据库更新
					InvoiceMappingFactory.getLocalInstance(ctx).updatePartial(invoiceMappingInfo, sc);
				}
			}
		}
		logger.error("[→→→封装开票申请单完成！←←←]");
	}

	/**
	 * 开收据（封装收据打印单）
	 * @param ctx	上下文对象
	 * @param iili		日志对象
	 * @param errorMsg		错误信息承载
	 * @param dataParams	数据
	 * @param alongErrorMsg 单条错误信息
	 * @param isNewInvoice 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	public static void creatInvoicePrintBill(Context ctx, String bizSysNo, JSONObject dataParams,InvoiceIntefaceLogInfo iili, StringBuffer errorMsg, StringBuffer alongErrorMsg, boolean isNewInvoice) throws BOSException, EASBizException {
		//封装收据打印单
		logger.error("[→→→封装收据打印单开始！←←←]");
		/*
		 * 封装收据打印单
		 */
		ReceiptPrintingBillInfo tsi = EleasingInvoiceHandlerUtilPackage.packageReceiptPrintingBill(ctx, bizSysNo, dataParams,errorMsg, alongErrorMsg);
		if (alongErrorMsg.length() > 0) {
			logger.error("[→→→传输的数据明细中为收据，对应收据打印单保存失败，原因："+errorMsg.toString()+"！←←←]");
		}else{
			//收据打印单数据保存
			IObjectPK ID = ReceiptPrintingBillFactory.getLocalInstance(ctx).save(tsi);
			logger.info("[→→→传输的数据明细中为收据，对应收据打印单保存成功，ID为："+ID.toString()+"！←←←]");
			//更新税务数据映射20191111
			InvoiceMappingInfo invoiceMappingInfo = InvoiceMappingFactory.getLocalInstance(ctx).getInvoiceMappingInfo("where InvoiceTaskId = '"+dataParams.getString("bizID")+"' and bizSys.number = '" + bizSysNo +"'");
			if(invoiceMappingInfo != null){
				//封装税务数据映射分录-控制为仅有一个分录
				if(invoiceMappingInfo.getMoreInvoiceEntry().size() > 0){
					InvoiceMappingMoreInvoiceEntryInfo entryInfo = invoiceMappingInfo.getMoreInvoiceEntry().get(0);
					//收据打印单ID
					entryInfo.setReceiptPrintBillID(ID.toString());
					//更新字段
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add(new SelectorItemInfo("ReceiptPrintBillID"));
					//数据库更新
					InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx).updatePartial(entryInfo, sc);
				}else{
					InvoiceMappingMoreInvoiceEntryInfo entryInfo = new InvoiceMappingMoreInvoiceEntryInfo();
					//收据打印单ID
					entryInfo.setReceiptPrintBillID(ID.toString());
					//子表关系
					entryInfo.setParent(invoiceMappingInfo);
					//数据库更新
					InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx).save(entryInfo);
				}

			}
		}
		iili.setContractNumber(dataParams.getString("contractNumber"));
		//款项类型
		CostTypeInfo  cti= EleasingInvoiceHandlerUtilDataDic.getCostType(dataParams.getString("costType"));
		iili.setCostType(cti);
		//业务类型
		BizTypeInfo bti = EleasingInvoiceHandlerUtilDataDic.getBizType(dataParams.getString("bizType"));
		iili.setBizType(bti);
		logger.error("[→→→封装收据打印单完成！←←←]");
	}

	/**
	 * 撤销任务（对没有已开票的内容进行状态更新，更新为已撤销）
	 * @param ctx 上下文对象
	 * @param dataParams 数据参数
	 * @param iili 日志对象
	 * @param errorMsg 错误信息
	 * @param alongErrorMsg 单条错误信息
	 * @param isNewInvoice 
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @description 2020.04.07-添加收据撤销内容，对之前只对发票内容撤销进行部分改造
	 */
	public static void revokeInvoiceTask(Context ctx, String bizSysNo, JSONObject dataParams,InvoiceIntefaceLogInfo iili, StringBuffer errorMsg,StringBuffer alongErrorMsg, boolean isNewInvoice) throws BOSException, EASBizException {
		//撤销开票任务
		logger.info("[→→→撤销开票任务开始！←←←]");
		//查询开票任务
		InvoiceMappingCollection invoiceMappingCollection = InvoiceMappingFactory.getLocalInstance(ctx).getInvoiceMappingCollection("select *,MoreInvoiceEntry.* where InvoiceTaskId = '"
				+dataParams.getString("bizID")+"' and currentStatus <> 6 and bizSys.number = '" + bizSysNo +"'");
		if(invoiceMappingCollection.size() > 0){
			//税务数据映射
			InvoiceMappingInfo invoiceMappingInfo = invoiceMappingCollection.get(0);
			//税务数据映射分录数据
			InvoiceMappingMoreInvoiceEntryCollection moreInvoiceEntry = invoiceMappingInfo.getMoreInvoiceEntry();
			//控制信息：是否需要撤销开票任务
			


			//撤销操作
		
			if(invoiceMappingInfo != null){
				// 对应的开票申请单、收据打印单记录删除（直接删除还是给相应的状态）
				for (int i = 0; i < moreInvoiceEntry.size(); i++) {
					//遍历分录·
					//2022-07-23 要求不再以任务为维度检查撤回
					//Kevin Xu 查询是否存在已有开票的记录，有的话，控制标记为false-已开票、收据已打印不允许撤销
					//分录对象
					InvoiceMappingMoreInvoiceEntryInfo invoiceMappingMoreInvoiceEntryInfo = moreInvoiceEntry.get(i);
					boolean wbFlag_canbeRevoke=true;
					
					//已开票
					if(invoiceMappingMoreInvoiceEntryInfo.getInvoiceDone_Code() != null 
							||invoiceMappingMoreInvoiceEntryInfo.getInvoiceDone_Number() != null 
							||invoiceMappingMoreInvoiceEntryInfo.getInvoiceDownloadURL() != null )
						wbFlag_canbeRevoke=false;
					//收据已打印
					if (wbFlag_canbeRevoke)
					{
						String receiptPrintBillID = invoiceMappingMoreInvoiceEntryInfo.getReceiptPrintBillID();
						if(!StringUtils.isEmpty(receiptPrintBillID)){
							ReceiptPrintingBillCollection receiptPrintingBillCollection = ReceiptPrintingBillFactory.getLocalInstance(ctx).getReceiptPrintingBillCollection("where id = '"+receiptPrintBillID+"'");
							if(receiptPrintingBillCollection.size() > 0){
								//收据打印单的编码生成后置，打印的时候才生成，故此处判断是否打印只需要用编码即可
								String number = receiptPrintingBillCollection.get(0).getNumber();
								if(!StringUtils.isEmpty(number)){
									wbFlag_canbeRevoke=false;
								}
						}
					}
					if (wbFlag_canbeRevoke==false)
					{
						//不允许撤销
						alongErrorMsg.append("[任务："+dataParams.getString("bizID")+" 已开票或收据已打印，不允许撤销！]");
						errorMsg.append("[任务："+dataParams.getString("bizID")+" 已开票或收据已打印，不允许撤销！]");
						logger.error("[任务："+dataParams.getString("bizID")+" 已开票或收据已打印，不允许撤销！！]");
						continue;
					}
					/*------------------------------2020.04.07、此处添加收据兼容（收据撤销）-----------------------------------*/
					if(isNewInvoice){
						//开票撤销
						String invoiceReqID = invoiceMappingMoreInvoiceEntryInfo.getInvoiceReqID();
						if(!StringUtils.isEmpty(invoiceReqID)){
							//数电票撤销
							JSONObject result = EleasingInvoiceHandlerUtilPackage.deiMakeInvoiceRevokeXH(ctx, dataParams.getString("bizID"), invoiceReqID);
							if (result.getBoolean("isSuccess")) {
								//2022-07-07 luyl  判断是否已经开票，如未开票，则先反审核，再删除 
								MakeInvoiceReqInfo reqInfo = MakeInvoiceReqFactory.getLocalInstance(ctx).getMakeInvoiceReqInfo(new ObjectStringPK(invoiceReqID));
								if(!reqInfo.isIsInvoiced()){
									MakeInvoiceReqFactory.getLocalInstance(ctx).unpassAudit(new ObjectStringPK(invoiceReqID), reqInfo);
								}
								//end
								MakeInvoiceReqFactory.getLocalInstance(ctx).delete(new ObjectStringPK(invoiceReqID));
							} else {
								String detail = result.getString("detail");
								alongErrorMsg.append("[任务："+dataParams.getString("bizID")+" 撤销失败！" + detail + "]");
								errorMsg.append("[任务："+dataParams.getString("bizID")+" 撤销失败！" + detail + "]");
								logger.error("[任务："+dataParams.getString("bizID")+" 撤销失败！" + detail + "]");
								continue;
							}
						}
					}else{
						//开票撤销
						String invoiceReqID = invoiceMappingMoreInvoiceEntryInfo.getInvoiceReqID();
						if(!StringUtils.isEmpty(invoiceReqID)){
							TaxSeparationFactory.getLocalInstance(ctx).delete(new ObjectStringPK(invoiceReqID));
						}
					}
					//收据撤销
					if(!StringUtils.isEmpty(receiptPrintBillID)){
						ReceiptPrintingBillFactory.getLocalInstance(ctx).delete(new ObjectStringPK(receiptPrintBillID));
					}
				}
				//更新状态
				invoiceMappingInfo.setCurrentStatus(InvoiceTypeEnum.REVOKE);
				//更新字段
				SelectorItemCollection sc = new SelectorItemCollection();
				sc.add(new SelectorItemInfo("currentStatus"));
				//数据库更新
				InvoiceMappingFactory.getLocalInstance(ctx).updatePartial(invoiceMappingInfo, sc);
				}
			}
		}else{
			alongErrorMsg.append("[任务："+dataParams.getString("bizID")+"已撤销或不存在！]");
			errorMsg.append("[任务："+dataParams.getString("bizID")+"已撤销或不存在！]");
			logger.error("[任务："+dataParams.getString("bizID")+"已撤销或不存在！]");
		}
		logger.info("[→→→撤销开票任务完成！←←←]");
	}

	/**
	 * 作废发票（调用开票单中作废）
	 * @param ctx	上下文对象
	 * @param dataParams	数据对象
	 * @param iili 日志对象
	 * @param errorMsg 错误信息
	 * @param alongErrorMsg 单条错误新
	 * @param isNewInvoice 
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @throws JSONException 
	 */
	public static void toVoidInvoice(Context ctx, String bizSysNo, JSONObject dataParams,InvoiceIntefaceLogInfo iili, StringBuffer errorMsg,StringBuffer alongErrorMsg, boolean isNewInvoice) throws EASBizException, BOSException, JSONException {
		/*
		 * 1、查询开票单中是否存在相关发票
		 * 1.1、存在：调用作废
		 * 1.2、提示未找到相应发票
		 * 1.3、回调Eleasing接口，传递作废结果2020-02-19
		 */
		//发票或者收据标记，收据打印单ID
		String typeFlag = "INV",recBillId = "";
		//作废成功的标记，用于回传
		boolean cancleFlag = false;
		//请求数据
		JSONObject data = new JSONObject();
		//数组
		JSONArray dataArray = new JSONArray();
		String transNo = (String) iili.get("transNo");
		if(!StringUtils.isEmpty(dataParams.getString("details"))){
			//转换为Json数组
			JSONArray invoiceArray = JSON.parseArray(dataParams.getString("details"));
			for (int i = 0; i < invoiceArray.size(); i++) {
				//发票号码 / 收据号码-收据作废2020-03-11
				String invoiceNumber = invoiceArray.getJSONObject(i).getString("invoiceNumber");
				//请求数据
				JSONObject dataJson = new JSONObject();
				dataJson.put("invoiceId", dataParams.getString("oldBizID"));//开票任务ID（对应旧的开票任务ID）
				if(!StringUtils.isEmpty(invoiceNumber)){
					//以NO开头则默认为收据，否则为发票·收据作废2020-03-11
					if(invoiceNumber.startsWith("NO")){
//						String companyName = dataParams.getString("company");
						String companyName = invoiceArray.getJSONObject(i).getString("company");
						if (StringUtils.isEmpty(companyName)) {
							errorMsg.append("[收据："+invoiceNumber+" 的公司为空，无法查询到具体的收据！]");
							alongErrorMsg.append("[收据："+invoiceNumber+" 的公司为空，无法查询到具体的收据！]");
							logger.error("[收据："+invoiceNumber+" 的公司为空，无法查询到具体的收据！]");
						} else {
							ReceiptPrintingBillCollection receiptPrintingBillCollection = ReceiptPrintingBillFactory.getLocalInstance(ctx).getReceiptPrintingBillCollection("select *,contractNumber.*,lessee.*,costType.*,companyID.*  where number = '"
									+ invoiceNumber 
									+ "' and companyID.name = '" 
									+ companyName
									+ "' and ( isCancle <> 1 or isCancle is null )");
							
							if(receiptPrintingBillCollection.size() > 0){
								//标记
								typeFlag = "REC";
								recBillId = receiptPrintingBillCollection.get(0).getId().toString();
								//合同号
								dataJson.put("contractNumber", receiptPrintingBillCollection.get(0).getContractNumber().getNumber());//合同号
								//设置状态为已作废
								ReceiptPrintingBillInfo receiptPrintingBillInfo = receiptPrintingBillCollection.get(0);
								receiptPrintingBillInfo.setIsCancle(true);
								//更新字段
								SelectorItemCollection sc = new SelectorItemCollection();
								sc.add(new SelectorItemInfo("isCancle"));
								//数据库更新
								ReceiptPrintingBillFactory.getLocalInstance(ctx).updatePartial(receiptPrintingBillInfo, sc);
								//成功作废
								cancleFlag = true;
							}else{
								errorMsg.append("[收据："+invoiceNumber+" 未找到或已作废，不允许作废！]");
								alongErrorMsg.append("[收据："+invoiceNumber+" 未找到或已作废，不允许作废！]");
								logger.error("[收据："+invoiceNumber+" 未找到或已作废，不允许作废！]");
							}
						}
						
					}else{
						//开票单
						MakeInvoiceCollection makeInvoiceCollection = MakeInvoiceFactory.getLocalInstance(ctx).getMakeInvoiceCollection("select *,company.*,entries.* where invoiceNo = '"+invoiceNumber+"'");
						//发票作废功能调整20200605
						if(makeInvoiceCollection != null && makeInvoiceCollection.size() > 0){
							//合同号
							dataJson.put("contractNumber", makeInvoiceCollection.get(0).getEntries().get(0).getString("contractNumber"));//合同号
							cancleFlag = true;
							/*//开票单ID信息
							ArrayList mkBillIds = new ArrayList();
							mkBillIds.add(makeInvoiceCollection.get(0).getId().toString());
							//获取公司信息
							CompanyOrgUnitInfo company = makeInvoiceCollection.get(0).getCompany();
							//封装票无忧信息
							ArrayList list = IMInvoiceFacadeFactory.getLocalInstance(ctx).buildPwyParam(mkBillIds, PwyServiceType.OPR_INV_PAPER_CANCEL, TransSrcSystemEnum.easgui);
							//循环获取开票信息
							for (int j = 0; j < list.size(); ++j) {
								Map resultMap = (Map)list.get(j);
								String invoiceNum = (String)resultMap.get("number");
								if (resultMap.get("error") != null) {
									String message = (String)resultMap.get("exception");
									errorMsg.append("[发票："+invoiceNum+" 作废失败："+message+"！]");
									alongErrorMsg.append("[发票："+invoiceNum+" 作废失败："+message+"！]");
									logger.error("[发票："+invoiceNum+" 作废失败："+message+"！]");
								}else {
									PwyInvokeParam invokeParam = (PwyInvokeParam)resultMap.get("invokeParam");
									MakeInvoicePwyService pwyService = (MakeInvoicePwyService)PwyServiceHelper.getPwyService(ctx, invokeParam);
									pwyService.invoke();
									//调用结果
									if (!(pwyService.isSuccess())){
										String message = pwyService.getInvokeParam().getDescription() ;
										errorMsg.append("[发票："+invoiceNum+" 作废失败："+message+"！]");
										alongErrorMsg.append("[发票："+invoiceNum+" 作废失败："+message+"！]");
										logger.error("[发票："+invoiceNum+" 作废失败："+message+"！]");
									}else{
										cancleFlag = true;
									}
								}
								
								String accountData = resultMap.get("accountData").toString();
								
								 * 绕过发票云组件进行作废操作
								 * @date 2020-06-16

									String accountUrl = "";
									if(company != null ){
										if("国药控股（中国）融资租赁有限公司".equals(company.getName())){
											accountUrl = "https://wss.piaozone.com/bill-websocket/invoicewebsocket/push?name=0516de9abcde40b9aee8b68f3f80d60544661920799829";
										}else if( "国药控股（中国）融资租赁有限公司".equals(company.getName())){
											accountUrl = "https://wss.piaozone.com/bill-websocket/invoicewebsocket/push?name=d521303004df4a7bb9ea06b144329a0144661804006393";
										}else{
											//如果其他公司，则按照发票云配置取访问地址-（取决于服务端可以访问开票电脑）
											accountUrl = resultMap.get("accountUrl").toString();
										}
									}else{
										//如果公司为空，则按照发票云配置取访问地址
										accountUrl = resultMap.get("accountUrl").toString();
									}
									String invoiceID = (String)resultMap.get("billId");
									//回传发票云
									String retStr = HttpClientUtil.doPost(accountUrl, accountData);
									com.kingdee.bos.json.JSONObject jsonData = new com.kingdee.bos.json.JSONObject(retStr);
									String errorCode = jsonData.get("errcode").toString();
									String message = jsonData.get("description").toString();
									if ("6011".equals(errorCode)){
										//返回成功后处理后续操作
										MakeInvoiceFactory.getLocalInstance(ctx).afterCancelInvoice(new ObjectUuidPK(invoiceID));
										cancleFlag = true;
									}else{
										errorMsg.append("[发票："+invoiceNum+" 作废失败："+message+"！]");
										alongErrorMsg.append("[发票："+invoiceNum+" 作废失败："+message+"！]");
										logger.error("[发票："+invoiceNum+" 作废失败："+message+"！]");
									}
							}					*/
						}else{
							errorMsg.append("[未找到对应的发票信息（"+invoiceNumber+"）！]");
							alongErrorMsg.append("[未找到对应的发票信息（"+invoiceNumber+"）！]");
							logger.error("[未找到对应的发票信息（"+invoiceNumber+"）！]");
						}
					}
				}
				dataJson.put("taskType",dataParams.getString("bizTypeNumber"));//开票种类
				String cancleInvoiceStatus = "fail";
				if(cancleFlag){
					cancleInvoiceStatus = "success";
					/**更新税务数据映射2020-02-19*/
					if("INV".equals(typeFlag)){//发票
						//开票单
						MakeInvoiceCollection makeInvoiceCollection = MakeInvoiceFactory.getLocalInstance(ctx).getMakeInvoiceCollection("where invoiceNo = '"+invoiceNumber+"'");
						//中间映射数据（分录）-对应的旧ID
						InvoiceMappingMoreInvoiceEntryInfo invoiceMappingInfo = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx).getInvoiceMappingMoreInvoiceEntryInfo("select *,parent.* where parent.invoiceTaskId = '"+makeInvoiceCollection.get(0).getString("oldEleasingInvoiceId")+"' and invoiceDone_Number = '"+invoiceNumber+"'");
						//中间映射数据表头
						InvoiceMappingInfo invoiceMappingParent = invoiceMappingInfo.getParent();
						//更新状态·表头
						invoiceMappingParent.setCurrentStatus(InvoiceTypeEnum.REVOID);//状态为已作废
						//更新字段
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add(new SelectorItemInfo("currentStatus"));
						//数据库更新
						InvoiceMappingFactory.getLocalInstance(ctx).updatePartial(invoiceMappingParent, sc);
						/**删除新过来的作废任务*/
						//中间映射数据-对应的新ID-2020-03-10保留作废任务，状态更改为与主任务一致
						InvoiceMappingInfo invoiceMappingInfo2 = InvoiceMappingFactory.getLocalInstance(ctx).getInvoiceMappingInfo("where InvoiceTaskId = '"+dataParams.getString("bizID")+"' and bizSys.number = '" + bizSysNo +"'");
						invoiceMappingInfo2.setCurrentStatus(InvoiceTypeEnum.REVOID);//状态为已作废
						//数据库删除-数据库更新状态
						InvoiceMappingFactory.getLocalInstance(ctx).updatePartial(invoiceMappingInfo2,sc);
					}else{//收据
						if(!StringUtils.isEmpty(recBillId)){
							//中间映射数据（分录）-对应的旧ID
							InvoiceMappingMoreInvoiceEntryInfo invoiceMappingInfo = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx).getInvoiceMappingMoreInvoiceEntryInfo("select *,parent.* where ReceiptPrintBillID = '"+recBillId+"'");
							//中间映射数据表头
							InvoiceMappingInfo invoiceMappingParent = invoiceMappingInfo.getParent();
							//更新状态·表头
							invoiceMappingParent.setCurrentStatus(InvoiceTypeEnum.REVOID);//状态为已作废
							//更新字段
							SelectorItemCollection sc = new SelectorItemCollection();
							sc.add(new SelectorItemInfo("currentStatus"));
							//数据库更新
							InvoiceMappingFactory.getLocalInstance(ctx).updatePartial(invoiceMappingParent, sc);
							/**删除新过来的作废任务*/
							//中间映射数据-对应的新ID-2020-03-10保留作废任务，状态更改为与主任务一致
							InvoiceMappingInfo invoiceMappingInfo2 = InvoiceMappingFactory.getLocalInstance(ctx).getInvoiceMappingInfo("where InvoiceTaskId = '"+dataParams.getString("bizID")+"' and bizSys.number = '" + bizSysNo +"'");
							invoiceMappingInfo2.setCurrentStatus(InvoiceTypeEnum.REVOID);//状态为已作废
							//数据库删除-数据库更新状态
							InvoiceMappingFactory.getLocalInstance(ctx).updatePartial(invoiceMappingInfo2,sc);
						}
					}
				}
				dataJson.put("taskStatus", cancleInvoiceStatus);//开票状态
				dataJson.put("invoiceNumber",invoiceNumber);
				dataJson.put("amount", "");//含税总金额
				dataJson.put("principal", "");//含税本金
				dataJson.put("interest", "");//含税利息
				dataJson.put("downloadUrl","");//发票预览地址
				dataJson.put("remark", alongErrorMsg.toString());
				//数组赋值
				dataArray.add(dataJson);
			}
			//作废信息回传
			data.put("data", dataArray);
			//2020-03-04回传信息之前休眠10秒，用于业务系统处理逻辑（提交事务等）
			try {
				Thread.sleep(10000);
			} catch (InterruptedException e) {
				logger.error("线程休眠失败：原因-"+e.getMessage());
			}
//			ResInvoice4EleasingInterfaceUtil.callEleasingInterface(data,ctx);
//			new BizInterfaceLogUtils().interfaceEntrance(ctx, bizSysNo, BizUpdateUtils.getBizMethodNumByBizTypeNum(dataParams.getString("bizTypeNumber")), transNo, dataArray.toJSONString(), 6);
			BizInteractLogHelperFacadeFactory.getLocalInstance(ctx).deal(bizSysNo, null, null, dataArray.toJSONString(), 6);
		}
	}

	/**
	 * 红冲发票（生成红字开票单，携带原发票号）
	 * @param ctx 上下文对象
	 * @param dataParams 数据
	 * @param iili 日志对象
	 * @param errorMsg 错误信息
	 * @param alongErrorMsg 单条错误信息
	 * @param isNewInvoice 
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	public static void redRushInvoice(Context ctx, String bizSysNo, JSONObject dataParams,InvoiceIntefaceLogInfo iili, StringBuffer errorMsg,StringBuffer alongErrorMsg, boolean isNewInvoice) throws EASBizException, BOSException {
		//需要红冲的发票信息
		StringBuffer invoiceNumbers = new StringBuffer("");
		//红冲发票信息拼接
		if(!StringUtils.isEmpty(dataParams.getString("details"))){
			//转换为Json数组
			JSONArray invoiceArray = JSON.parseArray(dataParams.getString("details"));
			for (int i = 0; i < invoiceArray.size(); i++) {
				//发票号码
				String invoiceNumber = invoiceArray.getJSONObject(i).getString("invoiceNumber");
				invoiceNumbers.append(invoiceNumber).append(",");
			}
		}
		if(StringUtils.isEmpty(dataParams.getString("redRuReason")))
		{//kevin Xu 2022-07-12
		//	String lsLogErrorForRedRush="红冲失败：红冲原因是必填项";
		//	alongErrorMsg.append("开票任务：["+dataParams.getString("bizID")+"]"+lsLogErrorForRedRush+"\r\n");
		//	errorMsg.append("开票任务：["+dataParams.getString("bizID")+"]"+lsLogErrorForRedRush+"\r\n");
		//	logger.error("开票任务：["+dataParams.getString("bizID")+"]"+lsLogErrorForRedRush+"\r\n");
		//	return;
		}
		
		//封装红字开票单（红冲）
		logger.error("[→→→封装红字开票单（红冲）开始！←←←]");
		InvoiceMappingInfo invoiceMappingInfo = InvoiceMappingFactory.getLocalInstance(ctx).getInvoiceMappingCollection("select *,MoreInvoiceEntry.* where InvoiceTaskId = '"+dataParams.getString("oldBizID")+"' and bizSys.number = '" + bizSysNo +"'").get(0);
		if(invoiceMappingInfo != null){
			//封装税务数据映射分录-控制为仅有一个分录
			if(invoiceMappingInfo.getMoreInvoiceEntry().size() > 0){
				for (int i = 0; i < invoiceMappingInfo.getMoreInvoiceEntry().size(); i++) {
					//映射分录
					InvoiceMappingMoreInvoiceEntryInfo invoiceMappingMoreInvoiceEntryInfo = invoiceMappingInfo.getMoreInvoiceEntry().get(i);
					//已开票的发票号码
					String invoiceDone_Number = invoiceMappingMoreInvoiceEntryInfo.getInvoiceDone_Number();
					if(invoiceDone_Number == null || "".equals(invoiceDone_Number)){
						continue;
					}
					//如果红冲的发票数组中包含此张开票单
					if(invoiceNumbers.toString().contains(invoiceDone_Number)){
						//获取开票单，生成红字开票单，关联蓝字
						String invoiceID = invoiceMappingMoreInvoiceEntryInfo.getInvoiceID();
						//开票单
						MakeInvoiceInfo makeInvoiceInfo= MakeInvoiceFactory.getLocalInstance(ctx).getMakeInvoiceInfo("where id = '"+invoiceID+"'");
						if(makeInvoiceInfo != null){
							String errorMsg4Back = "";
							//调用红冲操作
							MakeInvoiceInfo  red = null;
							try {
								red =  (MakeInvoiceInfo) MakeInvoiceFactory.getLocalInstance(ctx).red(makeInvoiceInfo.getId().toString());
							} catch (Exception e) {
								//捕获异常，用于信息提示
								errorMsg4Back = e.getMessage();
							}
							if(red != null && "".equals(errorMsg4Back)){
								String oldEleasingInvoiceId = makeInvoiceInfo.getString("oldEleasingInvoiceId");
								String invoiceTypeExt = makeInvoiceInfo.getString("invoiceTypeExt");
								if ("08xdp".equals(invoiceTypeExt) || "10xdp".equals(invoiceTypeExt)) {
									JSONObject dataJson = DeiUtil.parseJsonOfRedConfirmBill(ctx, invoiceID, dataParams.getString("redRuReason"));
									//如果是数电票
									try {
										DegitalElecInvoiceFacadeFactory.getLocalInstance(ctx).redConfirm2XH(oldEleasingInvoiceId, JSONObject.toJSONString(dataJson));
									} catch (BOSException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
								} else {
									//保存红字申请单
									red.setSourceFunction(bizSysNo);
									MakeInvoiceFactory.getLocalInstance(ctx).save(red);
									//红字申请成功，更新税务数据映射
									InvoiceMappingMoreInvoiceEntryInfo invoiceMappingMoreInvoiceEntryInfo2 = (InvoiceMappingMoreInvoiceEntryInfo) invoiceMappingMoreInvoiceEntryInfo.clone();
									invoiceMappingMoreInvoiceEntryInfo2.setId(BOSUuid.create("DB272838"));
									//单据ID
									String redId = red.getId().toString();
									invoiceMappingMoreInvoiceEntryInfo2.setInvoiceID(redId);
									invoiceMappingMoreInvoiceEntryInfo2.setInvoiceCreatTime(new Date());
									//同时需要将旧的也添加到分录集合中
									invoiceMappingInfo.getMoreInvoiceEntry().add(invoiceMappingMoreInvoiceEntryInfo);
									invoiceMappingInfo.getMoreInvoiceEntry().add(invoiceMappingMoreInvoiceEntryInfo2);
									//更新红字开票单开票任务相关信息-新接口兼容
									MakeInvoiceInfo redMakeInvoiceInfo = MakeInvoiceFactory.getLocalInstance(ctx).getMakeInvoiceInfo("where id = '"+redId+"'");
									
									//String oldEleasingInvoiceType = makeInvoiceInfo.getString("oldEleasingInvoiceType");
									//设置开票任务
									redMakeInvoiceInfo.setString("oldEleasingInvoiceId", oldEleasingInvoiceId);
									redMakeInvoiceInfo.setString("oldEleasingInvoiceType", "REDRU");//oldEleasingInvoiceType---红字发票默认开票种类为红冲
									SelectorItemCollection scHead = new SelectorItemCollection();
									//更新开票任务
									scHead.add(new SelectorItemInfo("oldEleasingInvoiceId"));
									scHead.add(new SelectorItemInfo("oldEleasingInvoiceType"));
									
								//	redMakeInvoiceInfo.setRedVoiceRemark(dataParams.getString("redRuReason"));//红冲原因
									redMakeInvoiceInfo.setString("oldEleasingInvoiceId", oldEleasingInvoiceId);
									MakeInvoiceFactory.getLocalInstance(ctx).updatePartial(redMakeInvoiceInfo, scHead);
									// Richard-2023-Start
									redMakeInvoiceInfo = MakeInvoiceFactory.getLocalInstance(ctx).getMakeInvoiceInfo("select *,Entries.* where id = '"+redId+"'");
									for(int k = 0; k < redMakeInvoiceInfo.getEntries().size(); k ++) {
										MakeInvoiceEntryInfo entry = redMakeInvoiceInfo.getEntries().get(k);
										if(entry.getPriceTax() != null && entry.getPriceTax().compareTo(BigDecimal.ZERO) < 0) {
											BigDecimal principal = entry.getBigDecimal("principal");
											BigDecimal interest = entry.getBigDecimal("interest");
											if(principal != null && principal.compareTo(BigDecimal.ZERO) > 0) {
												principal = principal.multiply(new BigDecimal(-1));
											}
											if(interest != null && interest.compareTo(BigDecimal.ZERO) > 0) {
												interest = interest.multiply(new BigDecimal(-1));
											}
											entry.setBigDecimal("principal", principal);
											entry.setBigDecimal("interest", interest);
											SelectorItemCollection scEntry = new SelectorItemCollection();
											scEntry.add(new SelectorItemInfo("id"));
											scEntry.add(new SelectorItemInfo("principal"));
											scEntry.add(new SelectorItemInfo("interest"));
											MakeInvoiceEntryFactory.getLocalInstance(ctx).updatePartial(entry, scEntry);
										}
									}
									IncomeConfirmCacheTaskFacadeFactory.getLocalInstance(ctx).debitMappingCache(redMakeInvoiceInfo);
									// Richard-2023-End
								}
							}else{
								//错误提示信息
								alongErrorMsg.append("发票："+invoiceDone_Number+"红冲失败，原因："+errorMsg4Back+";");
								errorMsg.append("发票："+invoiceDone_Number+"红冲失败，原因："+errorMsg4Back+";");
							}
						}
					}
				}
			}else{
				alongErrorMsg.append("开票任务：["+dataParams.getString("bizID")+"]对应的红冲任务：["+dataParams.getString("oldBizID")+"]无开票信息分录！");
				errorMsg.append("开票任务：["+dataParams.getString("bizID")+"]对应的红冲任务：["+dataParams.getString("oldBizID")+"]无开票信息分录！");
				logger.error("开票任务：["+dataParams.getString("bizID")+"]对应的红冲任务：["+dataParams.getString("oldBizID")+"]无开票信息分录！");
			}
		}else{
			alongErrorMsg.append("开票任务：["+dataParams.getString("bizID")+"]对应的红冲任务：["+dataParams.getString("oldBizID")+"]找不到！");
			errorMsg.append("开票任务：["+dataParams.getString("bizID")+"]对应的红冲任务：["+dataParams.getString("oldBizID")+"]找不到！");
			logger.error("开票任务：["+dataParams.getString("bizID")+"]对应的红冲任务：["+dataParams.getString("oldBizID")+"]找不到！");
		}
		//更新税务数据映射
		if(invoiceMappingInfo != null){
			//更新状态
			invoiceMappingInfo.setCurrentStatus(InvoiceTypeEnum.CREAT_REDINVOICE);//当前状态·已生成红字开票单
			//更新开票类型
			invoiceMappingInfo.setInvoiceType("红冲");//当前开票类型：由开发票变为红冲
			//数据库更新
			InvoiceMappingFactory.getLocalInstance(ctx).update(new ObjectStringPK(invoiceMappingInfo.getId().toString()), invoiceMappingInfo);
		}
		//删除红冲任务-2020-03-10更改为保留原任务，状态修改为于主任务ID状态一致
		InvoiceMappingInfo invoiceMappingInfoNew = InvoiceMappingFactory.getLocalInstance(ctx).getInvoiceMappingInfo("where InvoiceTaskId = '"+dataParams.getString("bizID")+"' and bizSys.number = '" + bizSysNo +"'");
		if(invoiceMappingInfoNew != null){
			invoiceMappingInfoNew.setCurrentStatus(InvoiceTypeEnum.CREAT_REDINVOICE);
			InvoiceMappingFactory.getLocalInstance(ctx).update(new ObjectStringPK(invoiceMappingInfoNew.getId().toString()),invoiceMappingInfoNew);
		}
		logger.error("[→→→封装红字开票申请单（红冲）完成！←←←]");
	}
}
