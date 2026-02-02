package com.kingdee.eas.custom.gl.skhx;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.base.multiapprove.ISqlFacade;
import com.kingdee.eas.base.multiapprove.SqlFacadeFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bills.IRevVerify;
import com.kingdee.eas.custom.bills.RevVerifyCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyFactory;
import com.kingdee.eas.custom.bills.RevVerifyInfo;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.gl.cf.utils.CFBillCommonUtil;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtilNew;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.jdbc.rowset.IRowSet;


public class SKHXFacadeControllerBean extends AbstractSKHXFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.skhx.SKHXFacadeControllerBean");
   
    protected void _skhx(Context ctx)throws BOSException
    {
    	try {
			fun(ctx);
		} catch (EASBizException e) {
			System.out.println("执行异常：" + e.getMessage());
			e.printStackTrace();
		}
    }
    
    private void fun(Context ctx) throws BOSException, EASBizException{
    	Date startDate = new Date();
    	int collectionSize = SKHXFacadeUtils.getDefaultCount(ctx);
    	
//    	StringBuffer details = new StringBuffer();
    	System.out.println("开始处理收款核销生成预制证");
//    	printDetails(details, "本次默认最多处理" + collectionSize + "条数据（如果需要调整，在请求报文框里输入对应的条数）");
    	String NO_NEED_EXEC = "不符合执行要求";
    	
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_SKHX";
    	//收款核销单
    	List<String> revVerifyIdList = new ArrayList<String>();
//    	printDetails(details, "查询本月未生成预制证的收款核销单");
    	String searchSql = 
    		" select fid from CT_BIL_RevVerify " +
    		" where cfreceiptamount = cfsumclaimamount " +
			" and fcreateTime >= '" + SKHXFacadeUtils.initDateByMonth() + "' " +
//			" and fcreateTime >= '2023-01-01 00:00:00' " +
			" and fid not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%项目收款%'  and FSourceBillID is not null) ";
    	IRowSet rowSet = SQLExecutorFactory.getLocalInstance(ctx, searchSql).executeSQL();
    	int index = 0;
    	
    	String fid = null;
    	int totalCount = 0, succsCount = 0, errorCount = 0;
    	try {
    		while(rowSet.next()) {
    			index++;
    			if (index > collectionSize) {
    				break;
    			}
    			fid = rowSet.getString("fid");
        		revVerifyIdList.add(fid);
        	}
    	} catch (Exception ex) {
    		throw new BOSException(ex);
    	}
    	totalCount = revVerifyIdList.size();
//    	printDetails(details, "本次生成预制证的收款核销单有：" + totalCount + "条");
    	if (totalCount > 0) {
        	//更新特殊标记
//        	if(revVerifyIdList.size() <= collectionSize){
//        		collectionSize = revVerifyIdList.size();
//        	}
        	//遍历更新
//        	int successNumber = 0;
        	ISqlFacade sqlFacade = SqlFacadeFactory.getLocalInstance(ctx);
//        	for (int i = 0; i < revVerifyIdList.size(); i++) {
//        		String updateSql = "update CT_BIL_RevVerify set FDescription = '"+specialFlag+"' where FID = '"+revVerifyIdList.get(i)+"'";
//        		int executeSql = sqlFacade.executeSql(updateSql);
//        		successNumber += executeSql;
//        	}
//        	printDetails(details, "批量标记本次生成预制证的收款核销标记为：" + specialFlag);
        	String updateSql = "update CT_BIL_RevVerify set FDescription = '"+specialFlag+"' where FID in (" + SKHXFacadeUtils.getInCond(revVerifyIdList) + ")";
        	int executeSql = sqlFacade.executeSql(updateSql);
//        	printDetails(details, "本次生成预制证的收款核销更新特殊标记结束，共："+executeSql+"条记录！");
//        	logger.info("时间："+sdf.format(new Date())+"，收款核销事务更新特殊标记，共："+executeSql+"条记录！");
        	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
        	IRevVerify revVerifyRemote = RevVerifyFactory.getLocalInstance(ctx);
        	//只查询当月前后一月的满足条件的数据-查询特殊标记数据
//        	printDetails(details, "查询特殊标记为"+specialFlag+"的收款核销单");
    		RevVerifyCollection revVerifyCollectionSpecial = revVerifyRemote.getRevVerifyCollection("select id, entrys.bizNumber.id, entrys.bizNumber.tenBizType.id, entrys.bizNumber.tenBizType.number where description = '"+specialFlag+"'");
//    		printDetails(details, "一共：" + revVerifyCollectionSpecial.size() + "条");
    		RevVerifyInfo info = null;
    		RevVerifyEntryCollection entrys = null;
    		TenantContractInfo bizNumber = null;
    		SelectorItemCollection sc2 = new SelectorItemCollection();
    		sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    		CoreBaseCollection updateCol = new CoreBaseCollection();
    		revVerifyIdList = new ArrayList<String>();
//    		printDetails(details, "开始遍历循环生成预制证");
        	for (int i = 0; i < revVerifyCollectionSpecial.size(); i++) {
    	    		/*
    				 * 保理、委贷、租赁区分
    				 * @date 2019.11.07
    				 * @author weishengli
    				 */
    				//业务类型判断·默认为租赁
        		String tempTypeStr = "Eleasing_BizChage_ReceiptManagement";
//        		    info = revVerifyRemote.getRevVerifyInfo("select *,entrys.*,entrys.bizNumber.tenBizType.* where id = '"+revVerifyCollectionSpecial.get(i).getId().toString()+"'");
        			info = revVerifyCollectionSpecial.get(i);
        		    entrys = info.getEntrys();
    				for (int j = 0; j < entrys.size(); j++) {
    					bizNumber = entrys.get(j).getBizNumber();
    					if(bizNumber != null){
    						if("YWLX_3".equals(bizNumber.getTenBizType().getNumber())){//委贷
    							tempTypeStr = "Eleasing_BizChage_ReceiptManagementWD";
    						}else if("YWLX_4".equals(bizNumber.getTenBizType().getNumber())){//保理
    							tempTypeStr = "Eleasing_BizChage_ReceiptManagementBl";
    						}
    					}
    				}
//    				printDetails(details, "正在处理" + (i + 1) + "/" + totalCount + "，单据ID为：" + info.getId().toString() + "预制证模板为：" + tempTypeStr);
    				//不同的模板处理
        			String errorMsg = new GenerateVoucherTempUtilNew().generateVoucherTemp(info.getId().toString(),tempTypeStr, ctx);
//        			printDetails(details, "生成预制证结束，响应结果为（如果成功无响应结果）：" + errorMsg);
        			if (errorMsg.length() > 0) {
//        				//2020-02-17 反写原始单据字段，提供错误信息提示
//        				info.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
//            			//更新字段·分录
//        				
//        				//数据库更新
//        				revVerifyRemote.updatePartial(info,sc2);
        				//执行失败，释放特殊标记
        				revVerifyIdList.add(info.getId().toString());
//        				printDetails(details, "生成预制证失败，本单加入释放特殊标记集合中");
//        				String updateSql = "update CT_BIL_RevVerify set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+info.getId().toString()+"'";
//        				sqlFacade.executeSql(updateSql);
        				errorCount++;
        			}
        			else {
//        				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
//        				info.setErrorMsg4Voucher("");
//        				//数据库更新
//        				revVerifyRemote.updatePartial(info,sc2);
        				succsCount++;
        			}
        			info.setErrorMsg4Voucher(errorMsg);
        			updateCol.add(info);
        			
        	}
        	if (revVerifyIdList.size() > 0) {
//        		printDetails(details, "批量释放生成预制证失败的收款核销单特殊标记");
            	updateSql = "update CT_BIL_RevVerify set FDescription = '" + NO_NEED_EXEC + "' where FID in (" + SKHXFacadeUtils.getInCond(revVerifyIdList) + ")";
            	int result = sqlFacade.executeSql(updateSql);
//            	printDetails(details, "批量释放生成预制证失败的收款核销单特殊标记结束，共：" + result + "条记录！");
        	}
//        	printDetails(details, "批量更新收款核销errorMsg4Voucher字段");
    		revVerifyRemote.updateBatchData(updateCol);
    	}
    	if (errorCount > 0) {
    		long spentTime = new Date().getTime() - startDate.getTime();
    		String spentStr= (spentTime/60000)+"分"+ ((spentTime%60000)/1000)+"秒"+(spentTime%1000)+"毫秒";
    		
    		//如果存在错误
    		String body = "收款核销预制证生成结束，共处理" + totalCount + "条，成功" + succsCount + "条，失败" + errorCount + "条，耗时：" + spentStr;
    		String title = "收款核销推送预制证" + "_" + specialFlag;
    		String sender = "EleasingUser";
    		String receiveID = new CFBillCommonUtil().getMsgRecviverID(ctx);
    		//发送邮件
    		com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory.getLocalInstance(ctx).sendMsg(title, body, sender, receiveID);
    	}
		
//		printDetails(details, "收款核销预制证生成结束，共处理" + totalCount + "条，成功" + succsCount + "条，失败" + errorCount + "条，耗时：" + spentStr);
    
    }
}