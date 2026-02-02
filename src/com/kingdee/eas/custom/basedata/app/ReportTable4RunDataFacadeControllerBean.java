package com.kingdee.eas.custom.basedata.app;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.log4j.Logger;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.framework.ejb.EJBFactory;
import com.kingdee.eas.base.license.app.webservice.WSLicenseCtrlFacadeSrvProxy;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.util.UtilClass;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.db.SQLUtils;
/**
 * 预算报表相关执行数据处理事务
 * @author weishengli
 * @date 2020-03-01
 * @desctiption 用于报表中相关中间表数据同步处理等操作
 */
public class ReportTable4RunDataFacadeControllerBean extends AbstractReportTable4RunDataFacadeControllerBean{
	/**
	 * 串号
	 */
	private static final long serialVersionUID = 6631766071411153525L;
	//日志对象
    private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.basedata.app.ReportTable4RunDataFacadeControllerBean");
    //日期格式化对象（仅用于合同包更报表处理事务，切勿修改-2020.03.24 weishengli）
   // private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
    
    /**
     * 预算报表后台事务执行
     * @author wsl
     * @date 2021-02-03
     */
    @Override
    protected void _budgetReportPOne(Context ctx) throws BOSException,EASBizException {
    	logger.info("【预算报表后台事务（成本&收入端）】·数据执行开始...");
    	//Java代码端调用数据库存储过程
    	Connection conn = null;
    	CallableStatement pc = null;
    	try {
    		conn = EJBFactory.getConnection(ctx);
    		pc = conn.prepareCall("{call insertRevenueAccountReportTableData () }");
    		pc.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【预算报表后台事务（收入端）】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}finally {
    		logger.info("【预算报表后台事务（收入端）】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pc, conn);
    	}
    	Connection connAgain = null;
    	CallableStatement pcAgain = null;
    	try {
    		connAgain = EJBFactory.getConnection(ctx);
    		pcAgain = conn.prepareCall("{call insertReportTableData  () }");
    		pcAgain.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【预算报表后台事务（成本端）】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}finally {
    		logger.info("【预算报表后台事务（成本端）】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pcAgain, connAgain);
    	}
    	logger.info("【预算报表后台事务（成本&收入端）】·数据执行结束！");
    }
    
    /**
     * 生息资产报表相关
     * @author weishengli
     * @date 2020-03-01
     * @see v0.1
     * @description 生息资产报表中更新未确认收入和未收租金中间表数据
     */
    protected void _updateUnpaidRentAndIncome(Context ctx)throws BOSException, EASBizException{
    	logger.info("【生息资产报表中更新未确认收入和未收租金中间表数据】·数据执行开始...");
    	//Java代码端调用数据库存储过程
    	Connection conn = null;
    	CallableStatement pc = null;
    	try {
    		conn = EJBFactory.getConnection(ctx);
    		pc = conn.prepareCall("{call updateUnpaidRentAndIncome () }");
    		pc.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【生息资产报表中更新未确认收入和未收租金中间表数据】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}finally {
    		logger.info("【生息资产报表中更新未确认收入和未收租金中间表数据】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pc, conn);
    	}
    	logger.info("【生息资产报表中更新未确认收入和未收租金中间表数据】·数据执行结束！");
    }
    
    /**
     * 生息资产报表相关
     * @author weishengli
     * @date 2020-03-01
     * @see v0.1
     * @description 生息资产报表中更新未确认收入和未收租金中间表数据（委贷）
     */
    protected void _updateUnpaidRentAndIncome4wd(Context ctx)throws BOSException, EASBizException{
    	logger.info("【生息资产报表中更新未确认收入和未收租金中间表数据（委贷）】·数据执行开始...");
    	//Java代码端调用数据库存储过程
    	Connection conn = null;
    	CallableStatement pc = null;
    	try {
    		conn = EJBFactory.getConnection(ctx);
    		pc = conn.prepareCall("{call updateUnpaidRentAndIncome4wd () }");
    		pc.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【生息资产报表中更新未确认收入和未收租金中间表数据（委贷）】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}finally {
    		logger.info("【生息资产报表中更新未确认收入和未收租金中间表数据（委贷）】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pc, conn);
    	}
    	logger.info("【生息资产报表中更新未确认收入和未收租金中间表数据（委贷）】·数据执行结束！");
    }
    
    /**
     * 税金及附加报表相关
     * @author weishengli
     * @date 2020-03-01
     * @see v0.1
     * @description 更新税金及附加报表所关联的资金成本中间表数据
     */
    protected void _updateCappitalCost(Context ctx)throws BOSException, EASBizException{
    	logger.info("【更新税金及附加报表所关联的资金成本中间表数据】·数据执行开始...");
    	//Java代码端调用数据库存储过程
    	Connection conn = null;
    	CallableStatement pc = null;
    	try {
    		conn = EJBFactory.getConnection(ctx);
    		pc = conn.prepareCall("{call updateCappitalCost () }");
    		pc.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【更新税金及附加报表所关联的资金成本中间表数据】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}
    	finally {
    		logger.info("【更新税金及附加报表所关联的资金成本中间表数据】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pc, conn);
    	}
    	logger.info("【更新税金及附加报表所关联的资金成本中间表数据】·数据执行结束！");
    }

    /**
      * 租金序列报表相关
     * @author fangwengtao
     * @date 2020-03-01
     * @see v0.1
     * @description 更新租金序列报表中间表数据 
     */
	@Override
	protected void _contractRentMidPro(Context ctx) throws BOSException,EASBizException {
		logger.info("【更新租金序列报表中间表数据 】·数据执行开始...");
    	//Java代码端调用数据库存储过程
    	Connection conn = null;
    	CallableStatement pc = null;
    	try {
    		conn = EJBFactory.getConnection(ctx);
    		pc = conn.prepareCall("{call ContractRentMidPro () }");
    		pc.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【更新租金序列报表中间表数据 】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}
    	finally {
    		logger.info("【更新租金序列报表中间表数据 】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pc, conn);
    	}
    	logger.info("【更新租金序列报表中间表数据 】·数据执行结束！");
	}
	
	/**
     * 租金序列报表相关
    * @author fangwengtao
    * @date 2020-03-01
    * @see v0.1
    * @description 更新租金序列报表中间表数据
    */
	@Override
	protected void _invoiceInfoPro(Context ctx) throws BOSException,EASBizException {
		logger.info("【更新租金序列报表中间表数据 】·数据执行开始...");
   	//Java代码端调用数据库存储过程
   	Connection conn = null;
   	CallableStatement pc = null;
   	try {
   		conn = EJBFactory.getConnection(ctx);
   		pc = conn.prepareCall("{call InvoiceInfoPro () }");
   		pc.executeUpdate();
   	} catch (SQLException e) {
   		logger.error("【更新租金序列报表中间表数据 】·数据执行失败，原因："+e.getMessage());
   		e.printStackTrace();
   	}
   	finally {
   		logger.info("【更新租金序列报表中间表数据 】·数据库连接缓存清理...");
   		SQLUtils.cleanup(pc, conn);
   	}
   	logger.info("【更新租金序列报表中间表数据 】·数据执行结束！");
	}

	/**
	 * 摊余成本相关的三张报表：
	 * @author weishengli
	 * @date 2020-03-23
	 * @description 合同在2019.10.31系统上线节点后进行变更，如果涉及到重算收入分布，则所对应的报表计算逻辑需要保持历史期间数据不变， 调整差异到当期，未来期间使用重新计算的数据逻辑·预计耗时3~5分钟
	 */
	@Override
	protected void _contractChangeReloadData(Context ctx) throws BOSException,EASBizException {
		/**
		 * 合同变更信息：
		 *     a、初始化历史合同和新合同的初始版本
		 *     b、持久化合同的变更报表，以到天收入计算逻辑（找到每次变更的记录，对应变更时间：租金变更、资金变更、返利分摊、调息变更、调税变更  -此五种变更会重算收入数据）
		 *     c、遍历变更记录数据，找到对应的报表数据，进行数据拼接，同时调整差异到变更的当期；
		 *     d、持久化到最终的报表数据结果
		 *     TODO 将方法抽象化
		 */
		try {
			//删除中间表历史数据
			clearnMiddleVersionData(ctx);
			//初始化历史合同初始版本数据
			insertHistoryInitVersion(ctx);
			//初始化新合同初始版本数据
			insertNewInitVersion(ctx);
			//变更版本数据
			insertChangeVersion(ctx);
			//执行当月资金占用数据
			runCaptialOccData(ctx);
			//执行内部资金成本数据
			runCaptialCostData(ctx);
			//执行内部税金及附加数据
			runTaxesAndSurchargesData(ctx);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	/**
	 * 当月资金占用执行
	 * @param ctx
	 * @throws BOSException
	 * @throws SQLException
	 */
	private void runCaptialOccData(Context ctx) throws BOSException,SQLException {
		/*
		 * Step1：查询有变更的合同（涉及重算收入分布的变更） -报表数据版本大于2的合同（以2020.01.01为时间节点）
		 */
		String querySql4Contract = "SELECT A.NUMBER NUMBER FROM ( SELECT NUMBER,VERSION FROM CT_MID_CapitalOccHistoryVersionData GROUP BY NUMBER,VERSION ) A GROUP BY A.NUMBER HAVING COUNT(A.VERSION) > 1";
		IRowSet executeQuery4Contract = DbUtil.executeQuery(ctx, querySql4Contract);
		while (executeQuery4Contract.next()) {
			//0、用于承载获取到的不同版本数据
			Map<String,JSONArray> dataResult = new HashMap<String,JSONArray>();
			//1、查询合同合同编号
			String contractNumber  = executeQuery4Contract.getString("NUMBER");
			//2、查询报表中间表版本数据
			String querySql4Version = "SELECT VERSION FROM CT_MID_CapitalOccHistoryVersionData WHERE NUMBER = '"+contractNumber+"' GROUP BY VERSION ORDER BY VERSION";
			IRowSet executeQuery4Version = DbUtil.executeQuery(ctx, querySql4Version);
			while (executeQuery4Version.next()) {
				//版本号
				String version  = executeQuery4Version.getString("VERSION");
				String querySql4Caculate = "SELECT * FROM CT_MID_CapitalOccHistoryVersionData WHERE NUMBER = '"+contractNumber+"' AND VERSION = '"+version+"'";
				IRowSet executeQuery4Caculate = DbUtil.executeQuery(ctx, querySql4Caculate);
				//查询出来的数据
				JSONArray extractJSONArrayOld = extractJSONArray(executeQuery4Caculate);
				//添加到结果集
				dataResult.put(version, extractJSONArrayOld);
			}
			/*
			 * Step2：将获取的不同版本数据遍历拼接，并调整差异
			 */
			//将Map集合按照key值排序
			dataResult =UtilClass.sortMapByKey(dataResult);
			//索引值记录
			int index = 0;
			//记录迭代版本结果的JSON数组
			JSONArray iterationResult = new JSONArray();
			/*//记录迭代版本的金额总和（用于调整差异）·版本V1
			BigDecimal iterationAmount = new BigDecimal("0");*/
			//遍历集合
			for (Map.Entry<String, JSONArray> entry : dataResult.entrySet()) {  
				//版本号
				//String version = entry.getKey();
				//结果数组
				JSONArray value = entry.getValue();
				if(index == 0){//第一条
					//结果集直接赋值
					iterationResult = value;
					/*//JSONArray数组中对应的金额求和·版本V1
					iterationAmount = getMergerAmount4JSONArray(value,"AMOUNT");*/
				}else if(index > 0){//非第一条，则获取其对应的变更时间
					//变更日期毫秒值
					String changeDateMill = value.getJSONObject(0).getString("BIZDATE");
					/*//日期转换
					Date date = sdf.parse(changeDateMill);*/
					//格式化后的期间（用于调整的期间）
					String formatDataStr = changeDateMill.substring(0, 7);
					/*//JSONArray数组中对应的金额求和·版本V1
					BigDecimal mergerAmount4JSONArray = getMergerAmount4JSONArray(value,"AMOUNT");*/
					//JSONArray数组中对应的金额求和：新版本前半段与迭代版本前半段的差异·版本V2
					BigDecimal mergerAmount4JSONArrayChangeOld = getMergerAmount4JSONArrayChange(iterationResult,"AMOUNT",formatDataStr);
					BigDecimal mergerAmount4JSONArrayChangeNew = getMergerAmount4JSONArrayChange(value,"AMOUNT",formatDataStr);
					/*//与上一版本总金额对比差异·版本V1
					BigDecimal different = mergerAmount4JSONArray.subtract(iterationAmount);*/
					//与上一版本总金额对比差异·版本V2 
					BigDecimal different = mergerAmount4JSONArrayChangeNew.subtract(mergerAmount4JSONArrayChangeOld);
					//获取上一迭代版本小于变更期间的JSON数组
					JSONArray minPartArray = getMinPartFromJsonArray(iterationResult,formatDataStr);
					//获取新版本大于变更期间的JSON数组
					JSONArray maxPartArray = getMaxPartFromJsonArray(value,formatDataStr);
					//获取调整差异的当期数据
					JSONArray middlePartArray = getMiddlePartFromJsonArray(iterationResult,value,formatDataStr,different);
					//将三部分结果组合
					minPartArray.addAll(middlePartArray);
					minPartArray.addAll(maxPartArray);
					//赋值给迭代版本
					iterationResult = minPartArray;
					/*//迭代金额以新值代替·版本V1
					iterationAmount = 	mergerAmount4JSONArray;*/
				}
				//索引加1
				index++;
			}  
			/*
			 * Step3：将最终的结果保存到中间表中（之前先把历史的数据清空）
			 */
			execDBInsertDataFromArray(ctx,iterationResult,"CT_MID_CapitalOccResultData");
		}
	}
	
	/**
	 * 内部资金成本执行
	 * @param ctx
	 * @throws BOSException
	 * @throws SQLException
	 */
	private void runCaptialCostData(Context ctx) throws BOSException,SQLException {
		/*
		 * Step1：查询有变更的合同（涉及重算收入分布的变更） -报表数据版本大于2的合同（以2020.01.01为时间节点）
		 */
		String querySql4Contract = "SELECT A.NUMBER NUMBER FROM ( SELECT NUMBER,VERSION FROM CT_MID_CapitalCostHistoryVersionData GROUP BY NUMBER,VERSION ) A GROUP BY A.NUMBER HAVING COUNT(A.VERSION) > 1";
		IRowSet executeQuery4Contract = DbUtil.executeQuery(ctx, querySql4Contract);
		while (executeQuery4Contract.next()) {
			//0、用于承载获取到的不同版本数据
			Map<String,JSONArray> dataResult = new HashMap<String,JSONArray>();
			//1、查询合同合同编号
			String contractNumber  = executeQuery4Contract.getString("NUMBER");
			//2、查询报表中间表版本数据
			String querySql4Version = "SELECT VERSION FROM CT_MID_CapitalCostHistoryVersionData WHERE NUMBER = '"+contractNumber+"' GROUP BY VERSION ORDER BY VERSION";
			IRowSet executeQuery4Version = DbUtil.executeQuery(ctx, querySql4Version);
			while (executeQuery4Version.next()) {
				//版本号
				String version  = executeQuery4Version.getString("VERSION");
				String querySql4Caculate = "SELECT * FROM CT_MID_CapitalCostHistoryVersionData WHERE NUMBER = '"+contractNumber+"' AND VERSION = '"+version+"'";
				IRowSet executeQuery4Caculate = DbUtil.executeQuery(ctx, querySql4Caculate);
				//查询出来的数据
				JSONArray extractJSONArrayOld = extractJSONArray(executeQuery4Caculate);
				//添加到结果集
				dataResult.put(version, extractJSONArrayOld);
			}
			/*
			 * Step2：将获取的不同版本数据遍历拼接，并调整差异
			 */
			//将Map集合按照key值排序
			dataResult =UtilClass.sortMapByKey(dataResult);
			//索引值记录
			int index = 0;
			//记录迭代版本结果的JSON数组
			JSONArray iterationResult = new JSONArray();
			//记录迭代版本的金额总和（用于调整差异）·版本V1
			//BigDecimal iterationAmount = new BigDecimal("0");
			//遍历集合
			for (Map.Entry<String, JSONArray> entry : dataResult.entrySet()) {  
				//版本号
				//String version = entry.getKey();
				//结果数组
				JSONArray value = entry.getValue();
				if(index == 0){//第一条
					//结果集直接赋值
					iterationResult = value;
					/*//JSONArray数组中对应的金额求和·版本V1
					iterationAmount = getMergerAmount4JSONArray(value,"AMOUNT");*/
				}else if(index > 0){//非第一条，则获取其对应的变更时间
					//变更日期毫秒值
					String changeDateMill = value.getJSONObject(0).getString("BIZDATE");
					/*//日期转换
					Date date = sdf.parse(changeDateMill);*/
					//格式化后的期间（用于调整的期间）
					String formatDataStr = changeDateMill.substring(0, 7);
					/*//JSONArray数组中对应的金额求和·版本V1
					BigDecimal mergerAmount4JSONArray = getMergerAmount4JSONArray(value,"AMOUNT");*/
					//JSONArray数组中对应的金额求和：新版本前半段与迭代版本前半段的差异·版本V2
					BigDecimal mergerAmount4JSONArrayChangeOld = getMergerAmount4JSONArrayChange(iterationResult,"AMOUNT",formatDataStr);
					BigDecimal mergerAmount4JSONArrayChangeNew = getMergerAmount4JSONArrayChange(value,"AMOUNT",formatDataStr);
					//与上一版本总金额对比差异 
					BigDecimal different = mergerAmount4JSONArrayChangeNew.subtract(mergerAmount4JSONArrayChangeOld);
					//获取上一迭代版本小于变更期间的JSON数组
					JSONArray minPartArray = getMinPartFromJsonArray(iterationResult,formatDataStr);
					//获取新版本大于变更期间的JSON数组
					JSONArray maxPartArray = getMaxPartFromJsonArray(value,formatDataStr);
					//获取调整差异的当期数据
					JSONArray middlePartArray = getMiddlePartFromJsonArray(iterationResult,value,formatDataStr,different);
					//将三部分结果组合
					minPartArray.addAll(middlePartArray);
					minPartArray.addAll(maxPartArray);
					//赋值给迭代版本
					iterationResult = minPartArray;
					/*//迭代金额以新值代替·版本V1
					iterationAmount = 	mergerAmount4JSONArrayChangeNew;*/
				}
				//索引加1
				index++;
			}  
			/*
			 * Step3：将最终的结果保存到中间表中（之前先把历史的数据清空）
			 */
			execDBInsertDataFromArray(ctx,iterationResult,"CT_MID_CapitalCostResultData");
		}
	}
	
	/**
	 * 内部税金及附加执行
	 * @param ctx
	 * @throws BOSException 
	 * @throws BOSException
	 * @throws SQLException 
	 * @throws SQLException
	 */
	private void runTaxesAndSurchargesData(Context ctx) throws BOSException, SQLException {
		/*
		 * Step1：查询有变更的合同（涉及重算收入分布的变更） -报表数据版本大于2的合同（以2020.01.01为时间节点）
		 */
		String querySql4Contract = "SELECT A.NUMBER NUMBER FROM ( SELECT NUMBER,VERSION FROM CT_MID_TaxesAndSurchargesHistoryVersionData GROUP BY NUMBER,VERSION ) A GROUP BY A.NUMBER HAVING COUNT(A.VERSION) > 1";
		IRowSet executeQuery4Contract = DbUtil.executeQuery(ctx, querySql4Contract);
		while (executeQuery4Contract.next()) {
			//0、用于承载获取到的不同版本数据
			Map<String,JSONArray> dataResult = new HashMap<String,JSONArray>();
			//1、查询合同合同编号
			String contractNumber  = executeQuery4Contract.getString("NUMBER");
			//2、查询报表中间表版本数据
			String querySql4Version = "SELECT VERSION FROM CT_MID_TaxesAndSurchargesHistoryVersionData WHERE NUMBER = '"+contractNumber+"' GROUP BY VERSION ORDER BY VERSION";
			IRowSet executeQuery4Version = DbUtil.executeQuery(ctx, querySql4Version);
			while (executeQuery4Version.next()) {
				//版本号
				String version  = executeQuery4Version.getString("VERSION");
				String querySql4Caculate = "SELECT * FROM CT_MID_TaxesAndSurchargesHistoryVersionData WHERE NUMBER = '"+contractNumber+"' AND VERSION = '"+version+"'";
				IRowSet executeQuery4Caculate = DbUtil.executeQuery(ctx, querySql4Caculate);
				//查询出来的数据
				JSONArray extractJSONArrayOld = extractJSONArray(executeQuery4Caculate);
				//添加到结果集
				dataResult.put(version, extractJSONArrayOld);
			}
			/*
			 * Step2：将获取的不同版本数据遍历拼接，并调整差异
			 */
			//将Map集合按照key值排序
			dataResult =UtilClass.sortMapByKey(dataResult);
			//索引值记录
			int index = 0;
			//记录迭代版本结果的JSON数组
			JSONArray iterationResult = new JSONArray();
			/*//记录迭代版本的金额总和（用于调整差异）·版本V1
			BigDecimal iterationAmount = new BigDecimal("0");*/
			//遍历集合
			for (Map.Entry<String, JSONArray> entry : dataResult.entrySet()) {  
				//版本号
				//String version = entry.getKey();
				//结果数组
				JSONArray value = entry.getValue();
				if(index == 0){//第一条
					//结果集直接赋值
					iterationResult = value;
					/*//JSONArray数组中对应的金额求和·版本V1
					iterationAmount = getMergerAmount4JSONArray(value,"AMOUNT");*/
				}else if(index > 0){//非第一条，则获取其对应的变更时间
					//变更日期毫秒值
					String changeDateMill = value.getJSONObject(0).getString("BIZDATE");
					/*//日期转换
					Date date = sdf.parse(changeDateMill);*/
					//格式化后的期间（用于调整的期间）
					String formatDataStr = changeDateMill.substring(0, 7);
					/*//JSONArray数组中对应的金额求和·版本V1
					BigDecimal mergerAmount4JSONArray = getMergerAmount4JSONArray(value,"AMOUNT");*/
					//JSONArray数组中对应的金额求和：新版本前半段与迭代版本前半段的差异·版本V2
					BigDecimal mergerAmount4JSONArrayChangeOld = getMergerAmount4JSONArrayChange(iterationResult,"AMOUNT",formatDataStr);
					BigDecimal mergerAmount4JSONArrayChangeNew = getMergerAmount4JSONArrayChange(value,"AMOUNT",formatDataStr);
					/*//与上一版本总金额对比差异·版本V1
					BigDecimal different = mergerAmount4JSONArray.subtract(iterationAmount);*/
					//与上一版本总金额对比差异·版本V2 
					BigDecimal different = mergerAmount4JSONArrayChangeNew.subtract(mergerAmount4JSONArrayChangeOld);
					//获取上一迭代版本小于变更期间的JSON数组
					JSONArray minPartArray = getMinPartFromJsonArray(iterationResult,formatDataStr);
					//获取新版本大于变更期间的JSON数组
					JSONArray maxPartArray = getMaxPartFromJsonArray(value,formatDataStr);
					//获取调整差异的当期数据
					JSONArray middlePartArray = getMiddlePartFromJsonArray(iterationResult,value,formatDataStr,different);
					//将三部分结果组合
					minPartArray.addAll(middlePartArray);
					minPartArray.addAll(maxPartArray);
					//赋值给迭代版本
					iterationResult = minPartArray;
					/*//迭代金额以新值代替·版本V1
					iterationAmount = 	mergerAmount4JSONArray;*/
				}
				//索引加1
				index++;
			}  
			/*
			 * Step3：将最终的结果保存到中间表中（之前先把历史的数据清空）
			 */
			execDBInsertDataFromArray(ctx,iterationResult,"CT_MID_TaxesAndSurchargesResultData");
		}
	}
	
	/**
	 * 清除中间表数据
	 * @author weishengli
	 * @param ctx 
	 * @date 2020-03-24
	 */
	private void clearnMiddleVersionData(Context ctx) {
		logger.info("【 清除中间表数据】·数据执行开始...");
    	//Java代码端调用数据库存储过程
    	Connection conn = null;
    	CallableStatement pc = null;
    	try {
    		conn = EJBFactory.getConnection(ctx);
    		pc = conn.prepareCall("{call clearnMiddleVersionData () }");
    		pc.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【 清除中间表数据】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}finally {
    		logger.info("【 清除中间表数据】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pc, conn);
    	}
    	logger.info("【 清除中间表数据】·数据执行结束！");
	}

	/**
	 * 插入中间表数据，初始化新的初始报表版本数据
	 * @author weishengli
	 * @param ctx 
	 * @date 2020-03-24
	 */
	private void insertNewInitVersion(Context ctx) {
		logger.info("【插入中间表数据，初始化历史合同的初始报表版本数据】·数据执行开始...");
    	//Java代码端调用数据库存储过程
    	Connection conn = null;
    	CallableStatement pc = null;
    	try {
    		conn = EJBFactory.getConnection(ctx);
    		pc = conn.prepareCall("{call insertHistoryInitVersion () }");
    		pc.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【插入中间表数据，初始化历史合同的初始报表版本数据】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}finally {
    		logger.info("【插入中间表数据，初始化历史合同的初始报表版本数据】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pc, conn);
    	}
    	logger.info("【插入中间表数据，初始化历史合同的初始报表版本数据】·数据执行结束！");
	}
	
	/**
	 * 插入中间表数据，变更版本报表数据
	 * @author weishengli
	 * @param ctx 
	 * @date 2020-03-24
	 */
	private void insertChangeVersion(Context ctx) {
		logger.info("【插入中间表数据，变更版本报表数据】·数据执行开始...");
    	//Java代码端调用数据库存储过程
    	Connection conn = null;
    	CallableStatement pc = null;
    	try {
    		conn = EJBFactory.getConnection(ctx);
    		pc = conn.prepareCall("{call insertChangeVersion () }");
    		pc.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【插入中间表数据，变更版本报表数据】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}finally {
    		logger.info("【插入中间表数据，变更版本报表数据】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pc, conn);
    	}
    	logger.info("【插入中间表数据，变更版本报表数据】·数据执行结束！");
	}

	/**
	 * 插入中间表数据，初始化历史合同的初始报表版本数据
	 * @author weishengli
	 * @param ctx 
	 * @date 2020-03-24
	 */
	private void insertHistoryInitVersion(Context ctx) {
		logger.info("【插入中间表数据，初始化新合同的初始报表版本数据】·数据执行开始...");
    	//Java代码端调用数据库存储过程
    	Connection conn = null;
    	CallableStatement pc = null;
    	try {
    		conn = EJBFactory.getConnection(ctx);
    		pc = conn.prepareCall("{call insertNewInitVersion () }");
    		pc.executeUpdate();
    	} catch (SQLException e) {
    		logger.error("【插入中间表数据，初始化新合同的初始报表版本数据】·数据执行失败，原因："+e.getMessage());
    		e.printStackTrace();
    	}finally {
    		logger.info("【插入中间表数据，初始化新合同的初始报表版本数据】·数据库连接缓存清理...");
    		SQLUtils.cleanup(pc, conn);
    	}
    	logger.info("【插入中间表数据，初始化新合同的初始报表版本数据】·数据执行结束！");
	}
	
	/**
	 * 执行数据库插入数据操作
	 * @param ctx 
	 * @param iterationResult Json数据
	 * @param tableName 表名
	 * @throws BOSException 
	 */
	private void execDBInsertDataFromArray(Context ctx, JSONArray iterationResult,String tableName) throws BOSException {
		//遍历数组
		for(int i=0;i<iterationResult.size();i++){
			//执行SQL
			StringBuffer execSql = new StringBuffer("INSERT INTO "+tableName+"( ");
			//Json数据
			JSONObject json = iterationResult.getJSONObject(i);   
			//迭代器获取key值
			 Iterator<String> keys =json.keySet().iterator();
			 //索引值
			 int index = 0;
			 //然后通过循环遍历出的key值-拼接表列
			 while (keys.hasNext()){
				 String key = keys.next();
				 if(index == (json.size()-1)){
					 execSql.append(key).append(")");
				 }else{
					 execSql.append(key).append(",");
				 }
				 index++;
			 }
			 //拼接Value值列
			 execSql.append(" VALUES ( ");
			//迭代器获取key值
			 Iterator<String> keys2 =json.keySet().iterator();
			 //索引值
			 int index2 = 0;
			 //然后通过循环遍历出的key值-拼接值列
			 while (keys2.hasNext()){
				 String value = json.getString(keys2.next());
				 if(value == null){
					 value = "";
				 }
				 if(index2 == (json.size()-1)){
					 execSql.append("'").append(value).append("'").append(")");
				 }else{
					 execSql.append("'").append(value).append("'").append(",");
				 }
				 index2++;
			 }
			//执行数据库插入
			 DbUtil.execute(ctx, execSql.toString());
		}
	}

	/**
	 * 获取调整当期的数据
	 * @param iterationResult 上一版本的数据
	 * @param value 新版本的数据
	 * @param formatDataStr 匹配条件
	 * @param different  总的差异
	 * @return
	 */
	private JSONArray getMiddlePartFromJsonArray(JSONArray iterationResult,JSONArray value, String formatDataStr, BigDecimal different) {
		//结果集
		JSONArray result = new JSONArray(); 
		/*//迭代版本的数据
		BigDecimal iterationBigDecimal = new BigDecimal("0");
		//遍历迭代版本
		for(int i=0;i<iterationResult.size();i++){
			//Json数据
			JSONObject json = iterationResult.getJSONObject(i);   
			//期间数据
			String dateStr = json.getString("PERIOD");
			//如果期间是调整期间
			if(dateStr.equals(formatDataStr)){
				iterationBigDecimal = json.getBigDecimal("AMOUNT");
				break;
			}
		}*/
		//遍历新版本
		for(int i=0;i<value.size();i++){
			//Json数据
			JSONObject json = value.getJSONObject(i);   
			//期间数据
			String dateStr = json.getString("PERIOD");
			//如果期间是调整期间
			if(dateStr.equals(formatDataStr)){
				//当前金额值
				BigDecimal bigDecimal = json.getBigDecimal("AMOUNT");
				/*//当前版本与迭代版本的差异
				BigDecimal subtract = bigDecimal.subtract(iterationBigDecimal);*/
				//调整后的数据
				BigDecimal targetResult = bigDecimal.add(different);
				//重新赋值
				json.put("AMOUNT", targetResult);
				//赋值到数组中（理论上只有一条）
				result.add(json);
				break;
			}
		}
		return result;
	}

	/**
	 * 获取Json数组中大于匹配条件的部分数据
	 * @param iterationResult 数组
	 * @param formatDataStr 大于的匹配条件
	 * @return
	 */
	private JSONArray getMaxPartFromJsonArray(JSONArray value,String formatDataStr) {
		//结果集
		JSONArray result = new JSONArray(); 
		//遍历
		for(int i=0;i<value.size();i++){
			//Json数据
			JSONObject json = value.getJSONObject(i);   
			//期间数据
			String dateStr = json.getString("PERIOD");
			//如果期间在调整期间之后
			if(dateStr.compareTo(formatDataStr) > 0){
				result.add(json);
			}
		}
		return result;
	}

	/**
	 * 获取Json数组中小于匹配条件的部分数据
	 * @param iterationResult 数组
	 * @param formatDataStr 小于的匹配条件
	 * @return
	 */
	private JSONArray getMinPartFromJsonArray(JSONArray iterationResult,String formatDataStr) {
		//结果集
		JSONArray result = new JSONArray(); 
		//遍历
		for(int i=0;i<iterationResult.size();i++){
			//Json数据
			JSONObject json = iterationResult.getJSONObject(i);   
			//期间数据
			String dateStr = json.getString("PERIOD");
			//如果期间在调整期间之后
			if(dateStr.compareTo(formatDataStr) < 0){
				result.add(json);
			}
		}
		return result;
	}

	/**
	 * JSONArray数组中特定字段求和
	 * @param value	数组
	 * @param mergeField 用于求和的字段
	 */
	private BigDecimal getMergerAmount4JSONArray(JSONArray value,String mergeField) {
		BigDecimal result = new BigDecimal("0");
		for(int i=0;i<value.size();i++){
			 //1、把里面的对象转化为JSONObject
			  JSONObject json = value.getJSONObject(i);   
			  //2、获取对应属性值
			  BigDecimal bigDecimal = json.getBigDecimal(mergeField);
			  //3、与结果值相加
			  result = result.add(bigDecimal);
		  }
		return result;
	}

	/**
	 * 获取两个版本对应变更前的金额差异
	 * @param value 新版本数组
	 * @param mergeField 差异字段
	 * @param formatDataStr 变更日期
	 * @return
	 */
	private BigDecimal getMergerAmount4JSONArrayChange(JSONArray value,String mergeField, String formatDataStr) {
		BigDecimal result = new BigDecimal("0");
		for(int i=0;i<value.size();i++){
			//1、把里面的对象转化为JSONObject
			JSONObject json = value.getJSONObject(i);   
			//2、获取对应属性值
			BigDecimal bigDecimal = json.getBigDecimal(mergeField);
			//期间数据
			String dateStr = json.getString("PERIOD");
			//如果期间在调整期间之前
			if(dateStr.compareTo(formatDataStr) < 0){
				//3、与结果值相加
				result = result.add(bigDecimal);
			}
		}
		return result;
	}
	
	/**
	 * 通用取结果方案,返回JSONArray
	 * @param rs
	 * @return
	 * @throws SQLException
	 */
	private JSONArray extractJSONArray(IRowSet rs) throws SQLException {
		ResultSetMetaData md = rs.getMetaData();
		int num = md.getColumnCount();
		JSONArray array = new JSONArray();
		while (rs.next()) {
			JSONObject mapOfColValues = new JSONObject();
			for (int i = 1; i <= num; i++) {
				mapOfColValues.put(md.getColumnName(i), rs.getObject(i));
			}
			array.add(mapOfColValues);
		}
		return array;
	}
	
}