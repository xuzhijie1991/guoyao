package com.kingdee.eas.custom.basedata.app;

import org.apache.log4j.Logger;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import com.kingdee.bos.*;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectStringPK;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.businessbills.ITenantContract;
import com.kingdee.eas.custom.businessbills.ITenantContractCashEntry;
import com.kingdee.eas.custom.businessbills.ITenantContractRevCalEntry;
import com.kingdee.eas.custom.businessbills.IncomeDisUtil;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractOtherEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo;
import com.kingdee.eas.custom.util.IncomeDisUtilNew;
import com.kingdee.eas.custom.util.incomeDis.IncomeDisUtilEx;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;

/**
 * 报表相关后台事务
 * @author weishengli
 * @date 2020-03-09
 * @description 用于报表相关后台事务
 */
public class DiscountProDataFacadeControllerBean extends AbstractDiscountProDataFacadeControllerBean{
	/**
	 * 串号
	 */
	private static final long serialVersionUID = 1211265253596249522L;
	//日志记录
	private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.basedata.app.DiscountProDataFacadeControllerBean");
	/**
	 * 历史贴息合同数据计算
	 * @author weishengli
	 * @date 2020-03-05
	 */
	protected void _data4OldTenantContract(Context ctx)throws BOSException, EASBizException{
		/**
		 * case1：历史合同
		 */
		/*
		 * Step1：按照项目号统一的条件查询出线上线下合同
		 * Step2：将查询出的各组线下线下合同的收入合并
		 * Step3：把合并后的收入数据保存至新的贴息合同中
		 */
		try {
			//S1:查询线上线上合同组
			HashMap<String,String> discountContractMap = getDiscountContract("<=","2019-10-31 23:59:59",ctx);
			//S2:遍历Map存放合同合并后的收入数据
			for (Map.Entry<String, String> entry : discountContractMap.entrySet()) {
				//获取合并的收入数据
				TenantContractRevCalEntryCollection mergeIncomeCrce = getMergeIncome(entry.getKey(),entry.getValue(),ctx);
				//添加到合并收入新的合同中
				ITenantContract localInstance = null;
				if(ctx != null){
					 localInstance = TenantContractFactory.getLocalInstance(ctx);
				}else{
					 localInstance = TenantContractFactory.getRemoteInstance();
				}
				TenantContractInfo tenantContractInfo = localInstance.getTenantContractInfo("select *,entrys.*,AssEntrys.*,AssEntrys.costType.*,CashEntry.*,RevCalEntry.*,OtherEntrys.*,company.*,tenant.*,tenBizType.* where number = '"+entry.getKey()+"' and isLast = 1");
				if(tenantContractInfo != null){
					//创建ID
					tenantContractInfo.setId(BOSUuid.create("FBFC3703"));
					//更新特殊的合同编号，用于过滤(TXZY：贴息项目专用)
					tenantContractInfo.setNumber(tenantContractInfo.getNumber()+"_TXZY");
					//将对应的eleasingId置为特殊标记，避免影响正常合同的资产变更流程2020-05-12
					tenantContractInfo.setEleasingId("TXZY");
					//塞入新的收入分布分布(先清除旧的，在添加新的)
					tenantContractInfo.getRevCalEntry().clear();
					tenantContractInfo.getRevCalEntry().addCollection(mergeIncomeCrce);
					//将原来的租金序列分录ID、收付情况分录ID、现金流分录ID、租金变更都清空，并重新添加至新合同
					TenantContractEntryCollection entrys = new TenantContractEntryCollection();
					entrys.addCollection(tenantContractInfo.getEntrys());
					for (int i = 0; i < entrys.size(); i++) {
						entrys.get(i).setId(null);
						entrys.get(i).setParent(null);
					}
					tenantContractInfo.getEntrys().clear();
					tenantContractInfo.getEntrys().addCollection(entrys);
					TenantContractAssEntryCollection assEntrys = new TenantContractAssEntryCollection();
					assEntrys.addCollection(tenantContractInfo.getAssEntrys());
					for (int i = 0; i < assEntrys.size(); i++) {
						assEntrys.get(i).setId(null);
						assEntrys.get(i).setParent(null);
					}
					tenantContractInfo.getAssEntrys().clear();
					tenantContractInfo.getAssEntrys().addCollection(assEntrys);
					TenantContractCashEntryCollection cashEntry = new TenantContractCashEntryCollection();
					cashEntry.addCollection(tenantContractInfo.getCashEntry());
					for (int i = 0; i < cashEntry.size(); i++) {
						cashEntry.get(i).setId(null);
						cashEntry.get(i).setParent(null);
					}
					tenantContractInfo.getCashEntry().clear();
					tenantContractInfo.getCashEntry().addCollection(cashEntry);
					//租金变更分录置为空
					TenantContractOtherEntryCollection coEntrys = new TenantContractOtherEntryCollection();
					coEntrys.addCollection(tenantContractInfo.getOtherEntrys());
					for (int i = 0; i < coEntrys.size(); i++) {
						coEntrys.get(i).setId(null);
						coEntrys.get(i).setParent(null);
					}
					tenantContractInfo.getOtherEntrys().clear();
					tenantContractInfo.getOtherEntrys().addCollection(coEntrys);
				}
				//保存后的信息
				IObjectPK id = null;
				//S3:保存新合同
				if(ctx != null){
					 id = TenantContractFactory.getLocalInstance(ctx).addnew(tenantContractInfo);
				}else{
					id = TenantContractFactory.getRemoteInstance().addnew(tenantContractInfo);
				}
				/*
				 * 如果贴息项目有变更记录则重新测算，按照新合同逻辑处理
				 * @date 2020-03-12
				 */
				/*if(id != null && tenantContractInfo.getOtherEntrys().size() > 0){
					//合并现金流
					TenantContractCashEntryCollection mergeCashFlowCollection = getMergeCashFlow(entry.getKey(),entry.getValue(), ctx);
					tenantContractInfo.getCashEntry().clear();
					tenantContractInfo.getCashEntry().addCollection(mergeCashFlowCollection);
					//合并表头数据
					tenantContractInfo = getMergeTableHeader(tenantContractInfo,entry.getKey(),entry.getValue(), ctx);
					//更新数据
					TenantContractFactory.getLocalInstance(ctx).update(new ObjectStringPK(id.toString()), tenantContractInfo);
					//重新测算收入分布
					IncomeDisUtil.incomeCount(tenantContractInfo, ctx);
				}*/
			 }
		} catch (Exception e) {
			logger.error("历史贴息合同数据同步失败，原因："+e.getMessage());
		}
	}
	/**
	 * 新合同数据计算
	 * @author weishengli
	 * @date 2020-03-05
	 */
	protected void _data4NewTenantContract(Context ctx)throws BOSException, EASBizException{
		/**
		 * case2：新合同
		 */
		/*
		 * Step1：按照项目号统一的条件查询出线上线下合同
		 * Step2：将查询出的各组线下线下合同的现金流合并（根据日期，款项类型进行相加）
		 * Step3：使用合并后的现金流数据保存至新合同（贴息项目专用）
		 * 	注：合并后的合同现金流数据要考虑保证金末期抵扣的情况
		 * Step4：调用现行收入分布计算逻辑测算，得到到天的应收利息和摊余成本集合数据
		 */
		try {
			//S1:查询线上线上合同组
			HashMap<String,String> discountContractMapNew = getDiscountContract(">","2019-10-31 23:59:59",ctx);
			
			IncomeDisUtilEx util=new IncomeDisUtilEx(ctx);
			TenantContractCollection contracts=new TenantContractCollection();
			
			//S2:遍历Map存放合同合并后的现金流数据
			for (Map.Entry<String, String> entry : discountContractMapNew.entrySet()) {
				//获取合并的现金流数据
				TenantContractCashEntryCollection mergeCashFlowCollection = getMergeCashFlow(entry.getKey(),entry.getValue(), ctx);
				//添加合并现金流到新的合同中
				ITenantContract localInstance = null;
				if(ctx != null){
					 localInstance = TenantContractFactory.getLocalInstance(ctx);
				}else{
					 localInstance = TenantContractFactory.getRemoteInstance();
				}
				TenantContractInfo tenantContractInfo = localInstance.getTenantContractInfo("select number,*,entrys.*,AssEntrys.*,AssEntrys.costType.*,CashEntry.*,RevCalEntry.*,OtherEntrys.*,company.*,tenant.*,tenBizType.* where number = '"+entry.getKey()+"' and isLast = 1");
				//是否已存在贴息合并项目-2020-05-19
				TenantContractInfo allreadMergeContract = null;
				try {
					//allreadMergeContract = localInstance.getTenantContractInfo("select * where number = '"+entry.getKey()+"_TXZY' and isLast = 1");
				} catch (Exception e) {
					logger.error("新贴息合同数据不存在【"+e.getMessage()+"】。");
				}
				//获取合并表头数据并赋值到返回合同对象中，新合同测算需要，历史合同是否也需要2020-03-11
				tenantContractInfo = getMergeTableHeader(tenantContractInfo,entry.getKey(),entry.getValue(), ctx);
				//是否更新标记2020-05-19
				boolean isNeedUpdate = false;
				if(tenantContractInfo != null && allreadMergeContract == null){
					//创建ID
					tenantContractInfo.setId(BOSUuid.create("FBFC3703"));
					//更新特殊的合同编号，用于过滤(TXZY：贴息项目专用)
					tenantContractInfo.setNumber(tenantContractInfo.getNumber()+"_TXZY2");
					//塞入新的收入分布分布(先清除旧的，在添加新的)
					tenantContractInfo.getCashEntry().clear();
					tenantContractInfo.getCashEntry().addCollection(mergeCashFlowCollection);
					//将原来的租金序列分录ID、收付情况分录ID、收入分布分录ID、租金变更分录ID都清空，并重新添加至新合同
					TenantContractEntryCollection entrys = new TenantContractEntryCollection();
					entrys.addCollection(tenantContractInfo.getEntrys());
					for (int i = 0; i < entrys.size(); i++) {
						entrys.get(i).setId(null);
						entrys.get(i).setParent(null);
					}
					tenantContractInfo.getEntrys().clear();
					tenantContractInfo.getEntrys().addCollection(entrys);
					TenantContractAssEntryCollection assEntrys = new TenantContractAssEntryCollection();
					assEntrys.addCollection(tenantContractInfo.getAssEntrys());
					for (int i = 0; i < assEntrys.size(); i++) {
						assEntrys.get(i).setId(null);
						assEntrys.get(i).setParent(null);
					}
					tenantContractInfo.getAssEntrys().clear();
					tenantContractInfo.getAssEntrys().addCollection(assEntrys);
					TenantContractRevCalEntryCollection rcEntry = new TenantContractRevCalEntryCollection();
					//获取合并的收入数据2020-05-19
					TenantContractRevCalEntryCollection mergeIncomeCrce = getMergeIncome(entry.getKey(),entry.getValue(),ctx);
					rcEntry.addCollection(mergeIncomeCrce);
					for (int i = 0; i < rcEntry.size(); i++) {
						rcEntry.get(i).setId(null);
						rcEntry.get(i).setParent(null);
					}
					tenantContractInfo.getRevCalEntry().clear();
					tenantContractInfo.getRevCalEntry().addCollection(rcEntry);
					//租金变更分录置为空
					TenantContractOtherEntryCollection coEntrys = new TenantContractOtherEntryCollection();
					//coEntrys.addCollection(tenantContractInfo.getOtherEntrys());
					for (int i = 0; i < coEntrys.size(); i++) {
						coEntrys.get(i).setId(null);
						coEntrys.get(i).setParent(null);
					}
					tenantContractInfo.getOtherEntrys().clear();
					tenantContractInfo.getOtherEntrys().addCollection(coEntrys);
				}else if(allreadMergeContract != null){//贴息合并合同存在
					//合并现金流
					allreadMergeContract.getCashEntry().clear();
					allreadMergeContract.getCashEntry().addCollection(mergeCashFlowCollection);
					//设置版本号
					allreadMergeContract.setVersion(allreadMergeContract.getVersion().add(new BigDecimal("0.1")));
					//更新标记
					isNeedUpdate = true;
				}
				//S3:保存新合同
				IObjectPK saveId = null; 
				if(ctx != null){
					if(isNeedUpdate){
						//更新TXZY，并测算收入-2020-05-19
						TenantContractFactory.getLocalInstance(ctx).update(new ObjectStringPK(allreadMergeContract.getId().toString()), allreadMergeContract);
						//IncomeDisUtil.incomeCount(allreadMergeContract, ctx);
						//获取合并的收入数据2020-05-19
						TenantContractRevCalEntryCollection mergeIncomeCrce = getMergeIncome(entry.getKey(),entry.getValue(),ctx);
						allreadMergeContract.getRevCalEntry().clear();
						allreadMergeContract.getRevCalEntry().addCollection(mergeIncomeCrce);
						TenantContractFactory.getLocalInstance(ctx).update(new ObjectStringPK(allreadMergeContract.getId().toString()), allreadMergeContract);
					}else{
						saveId = TenantContractFactory.getLocalInstance(ctx).addnew(tenantContractInfo);
					}
				}else{
					if(isNeedUpdate){
						//更新TXZY，并测算收入-2020-05-19
						TenantContractFactory.getRemoteInstance().update(new ObjectStringPK(allreadMergeContract.getId().toString()), allreadMergeContract);
						//IncomeDisUtil.incomeCount(allreadMergeContract, ctx);
						//获取合并的收入数据2020-05-19
						TenantContractRevCalEntryCollection mergeIncomeCrce = getMergeIncome(entry.getKey(),entry.getValue(),ctx);
						allreadMergeContract.getRevCalEntry().clear();
						allreadMergeContract.getRevCalEntry().addCollection(mergeIncomeCrce);
						TenantContractFactory.getLocalInstance(ctx).update(new ObjectStringPK(allreadMergeContract.getId().toString()), allreadMergeContract);
					}else{
						saveId = TenantContractFactory.getRemoteInstance().addnew(tenantContractInfo);
					}
				}
				//S4:调用收入分布测算逻辑
				if(saveId != null){
					//IncomeDisUtilNew util=new IncomeDisUtilNew(ctx,tenantContractInfo);	
				    //util.incomeCount();
					//IncomeDisUtil.incomeCount(tenantContractInfo, ctx);
					contracts.add(tenantContractInfo);
					
				
				}else{
					if(!isNeedUpdate){
						logger.error("新贴息专用合同数据保存失败");
					}
				}
				
				util.addData("贴息处理", contracts);
				String rs=util.doIncomeDisAndCreateLog();
				if(!rs.equals("")){
					throw new Exception(rs);
				}
				
			 }
		} catch (Exception e) {
			logger.error("新贴息合同数据同步失败，原因："+e.getMessage());
		} 
	}
	
	/**
	 * 根据时间拆分查询对应的贴息合同
	 * @param codeSplit 拆分的符号（大于：> ；小于：<）
	 * @param timeSplit 拆分的时间段（'2019-10-31 23:59:59'）
	 * @param ctx 
	 * @return 使用HashMap存储数据，key值为线上合同，value值为线下合同
	 * @throws BOSException 
	 * @throws SQLException 
	 */
	private HashMap<String, String> getDiscountContract(String codeSplit,String timeSplit, Context ctx) throws BOSException, SQLException {
		//0、存放数据的结果集
		HashMap<String,String> result = new HashMap<String,String>();
		//1、查询统一的项目（自定义核算项）的ID
		//String querySql = "SELECT CFProjectID FROM CT_BUS_TenantContract WHERE CFStartDate "+codeSplit+" '"+timeSplit+"' AND CFIsLast = 1  AND FNumber NOT LIKE '%_TXZY%'  GROUP BY CFProjectID HAVING COUNT(FNumber) > 1 ORDER BY CFProjectID";
		String querySql = "SELECT CFProjectID FROM CT_BUS_TenantContract WHERE  FNumber LIKE '%PL2020004166-01%'  AND CFIsLast = 1 ";
		IRowSet projectIdRowSet  =  DbUtil.executeQuery(ctx, querySql);
		while (projectIdRowSet.next()) {
			//项目ID
			String projectId = projectIdRowSet.getString("CFProjectID");
			//2、查询合同信息（长度控制为2，一个线上合同，一个线下合同）
			if(ctx != null){
				TenantContractCollection tenantContractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where project.id = '"+projectId+"' and isLast = 1 and number not like '%_TXZY%' order by number desc");
				if(tenantContractCollection.size() >= 2){
					//result.put("PL2020003755-01_TXZY2", "PL2020003755-000-1");
					result.put(tenantContractCollection.get(0).getNumber(), tenantContractCollection.get(1).getNumber());
				}
			}else{
				TenantContractCollection tenantContractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("where project.id = '"+projectId+"' and isLast = 1 and number not like '%_TXZY%' order by number desc");
				//可能有多部分的贴息
				if(tenantContractCollection.size() > 2){
					//result.put("PL2020003755-01_TXZY2", "PL2020003755-000-1");
					result.put(tenantContractCollection.get(0).getNumber(), tenantContractCollection.get(1).getNumber());
				}
			}
		}
		return result;
	}
	
	/**
	 * 获取两个合同合并后的收入分录集合（历史贴息项目专用）
	 * @param contractKey	合同号1（主合同）
	 * @param contractValue	合同号2（贴息合同）
	 * @param ctx 
	 * @return	结果集
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private TenantContractRevCalEntryCollection getMergeIncome(String contractKey, String contractValue, Context ctx) throws EASBizException, BOSException {
		//0、承载结果集
		TenantContractRevCalEntryCollection resultRCECollection = new TenantContractRevCalEntryCollection();
		//1、分别查询收入数据
		ITenantContractRevCalEntry localInstance  = null;
		if(ctx != null){
			 localInstance = TenantContractRevCalEntryFactory.getLocalInstance(ctx);
		}else{
			 localInstance = TenantContractRevCalEntryFactory.getRemoteInstance();
		}
		/*
		 * CASE1：以主合同为参照
		 */
		TenantContractRevCalEntryCollection contractKeyCrceCollection = localInstance.getTenantContractRevCalEntryCollection("where parent.number = '"+contractKey+"' and parent.isLast = 1 order by period");
		for (int i = 0; i < contractKeyCrceCollection.size(); i++) {
			//收入分录对象
			TenantContractRevCalEntryInfo tenantContractRevCalEntryInfo = contractKeyCrceCollection.get(i);
			//期间数
			String period = tenantContractRevCalEntryInfo.getPeriod();
			//收入数据（主合同）
			BigDecimal noTaxAccrualBudKey = new BigDecimal("0");//利息
			BigDecimal noTaxConsultFeeBudKey = new BigDecimal("0");//咨询费
			BigDecimal noTaxHandFeeBudKey = new BigDecimal("0");//手续费
			if( tenantContractRevCalEntryInfo.getNoTaxAccrualBud() != null){
				noTaxAccrualBudKey = tenantContractRevCalEntryInfo.getNoTaxAccrualBud();//利息
			}
			if( tenantContractRevCalEntryInfo.getNoTaxConsultFeeBud() != null){
				noTaxConsultFeeBudKey = tenantContractRevCalEntryInfo.getNoTaxConsultFeeBud();//咨询费
			}
			if( tenantContractRevCalEntryInfo.getNoTaxHandFeeBud() != null){
				noTaxHandFeeBudKey = tenantContractRevCalEntryInfo.getNoTaxHandFeeBud();//手续费
			}
			//贴息合同的信息
			ITenantContractRevCalEntry remoteInstance = null;
			if(ctx != null){
				 remoteInstance = TenantContractRevCalEntryFactory.getLocalInstance(ctx);
			}else{
				remoteInstance = TenantContractRevCalEntryFactory.getRemoteInstance();
			}
			TenantContractRevCalEntryCollection contractValueCrceCollection = remoteInstance.getTenantContractRevCalEntryCollection("where parent.number = '"+contractValue+"' and parent.isLast = 1 and period = '"+period+"' order by period");
			//收入数据（贴息合同）
			BigDecimal noTaxAccrualBudValue = new BigDecimal("0");
			BigDecimal noTaxConsultFeeBudValue = new BigDecimal("0");
			BigDecimal noTaxHandFeeBudValue = new BigDecimal("0");
			if(contractValueCrceCollection.size() > 0){
				//收入数据（贴息合同）
				noTaxAccrualBudValue = contractValueCrceCollection.get(0).getNoTaxAccrualBud();//利息
				noTaxConsultFeeBudValue = contractValueCrceCollection.get(0).getNoTaxConsultFeeBud();//咨询费
				noTaxHandFeeBudValue = contractValueCrceCollection.get(0).getNoTaxHandFeeBud();//手续费
			}
			//合并后的收入
			tenantContractRevCalEntryInfo.setNoTaxAccrualBud(noTaxAccrualBudValue.add(noTaxAccrualBudKey));
			tenantContractRevCalEntryInfo.setNoTaxHandFeeBud(noTaxHandFeeBudValue.add(noTaxHandFeeBudKey));
			tenantContractRevCalEntryInfo.setNoTaxConsultFeeBud(noTaxConsultFeeBudValue.add(noTaxConsultFeeBudKey));
			//重新设置ID以及父ID(将ID清空)
			tenantContractRevCalEntryInfo.setId(null);
			tenantContractRevCalEntryInfo.setParent(null);
			//结果集赋值
			resultRCECollection.add(tenantContractRevCalEntryInfo);
		}
		/*
		 * CASE2：以贴息合同为参照
		 */
		TenantContractRevCalEntryCollection contractValueCrceCollection = localInstance.getTenantContractRevCalEntryCollection("where parent.number = '"+contractValue+"' and parent.isLast = 1 order by period");
		for (int i = 0; i < contractValueCrceCollection.size(); i++) {
			//收入分录对象
			TenantContractRevCalEntryInfo tenantContractRevCalEntryInfo = contractValueCrceCollection.get(i);
			//期间数
			String period = tenantContractRevCalEntryInfo.getPeriod();
			//收入数据（贴息合同）
			BigDecimal noTaxAccrualBudKey = new BigDecimal("0");//利息
			BigDecimal noTaxConsultFeeBudKey = new BigDecimal("0");//咨询费
			BigDecimal noTaxHandFeeBudKey = new BigDecimal("0");//手续费
			if( tenantContractRevCalEntryInfo.getNoTaxAccrualBud() != null){
				noTaxAccrualBudKey = tenantContractRevCalEntryInfo.getNoTaxAccrualBud();//利息
			}
			if( tenantContractRevCalEntryInfo.getNoTaxConsultFeeBud() != null){
				noTaxConsultFeeBudKey = tenantContractRevCalEntryInfo.getNoTaxConsultFeeBud();//咨询费
			}
			if( tenantContractRevCalEntryInfo.getNoTaxHandFeeBud() != null){
				noTaxHandFeeBudKey = tenantContractRevCalEntryInfo.getNoTaxHandFeeBud();//手续费
			}
			//主合同的信息
			ITenantContractRevCalEntry remoteInstance = null;
			if(ctx != null){
				 remoteInstance = TenantContractRevCalEntryFactory.getLocalInstance(ctx);
			}else{
				remoteInstance = TenantContractRevCalEntryFactory.getRemoteInstance();
			}
			TenantContractRevCalEntryCollection contractKeyCrceCollectionAgain = remoteInstance.getTenantContractRevCalEntryCollection("where parent.number = '"+contractKey+"' and parent.isLast = 1 and period = '"+period+"' order by period");
			if(contractKeyCrceCollectionAgain.size() <= 0){
				//合并后的收入
				tenantContractRevCalEntryInfo.setNoTaxAccrualBud(noTaxAccrualBudKey);
				tenantContractRevCalEntryInfo.setNoTaxHandFeeBud(noTaxHandFeeBudKey);
				tenantContractRevCalEntryInfo.setNoTaxConsultFeeBud(noTaxConsultFeeBudKey);
				//重新设置ID以及父ID(将ID清空)
				tenantContractRevCalEntryInfo.setId(null);
				tenantContractRevCalEntryInfo.setParent(null);
				//结果集赋值
				resultRCECollection.add(tenantContractRevCalEntryInfo);
			}else{
				//收入数据（贴息合同）
				BigDecimal noTaxAccrualBudValue = contractKeyCrceCollectionAgain.get(0).getNoTaxAccrualBud();//利息
				BigDecimal noTaxConsultFeeBudValue = contractKeyCrceCollectionAgain.get(0).getNoTaxConsultFeeBud();//咨询费
				BigDecimal noTaxHandFeeBudValue = contractKeyCrceCollectionAgain.get(0).getNoTaxHandFeeBud();//手续费
				logger.info("贴息合同："+contractValue+"对应的主合同[ "+contractKey+" ]中，期次："+period+"对应的数据已存在，不进行合并...(合并后-利息收入金额："+noTaxAccrualBudKey.add(noTaxAccrualBudValue)+"，手续费收入金额："+noTaxHandFeeBudValue.add(noTaxHandFeeBudKey)+"，咨询费收入金额："+noTaxConsultFeeBudValue.add(noTaxConsultFeeBudKey)+")");
			}
		}
		return resultRCECollection;
	}
	
	/**
	 * 获取两个合同合并后的现金流分录集合（新贴息项目专用）
	 * @param contractKey	合同号1（主合同）
	 * @param contractValue	合同号2（贴息合同）
	 * @param ctx 
	 * @return	结果集
	 * @throws BOSException 
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private TenantContractCashEntryCollection getMergeCashFlow(String contractKey, String contractValue, Context ctx) throws BOSException {
		//0、承载结果集
		TenantContractCashEntryCollection resultCCECollection = new TenantContractCashEntryCollection();
		//1、分别查询现金流数据
		ITenantContractCashEntry localInstance  = null;
		if(ctx != null){
			 localInstance = TenantContractCashEntryFactory.getLocalInstance(ctx);
		}else{
			 localInstance = TenantContractCashEntryFactory.getRemoteInstance();
		}
		/*
		 * CASE1：以主合同为参照
		 */
		TenantContractCashEntryCollection contractKeyCceCollection = localInstance.getTenantContractCashEntryCollection("where parent.number = '"+contractKey+"' and parent.isLast = 1 order by planDate");
		for (int i = 0; i < contractKeyCceCollection.size(); i++) {
			/*
			 * 主合同
			 */
			//现金流分录对象
			TenantContractCashEntryInfo tenantContractCashInfo = contractKeyCceCollection.get(i);
			//计划日期
			//Date planDate = tenantContractCashInfo.getPlanDate();
			//期次
			String issue = tenantContractCashInfo.getIssue();
			//款项类型
			CostTypeInfo costType = tenantContractCashInfo.getCostType();
			//现金流数据（主合同）
			BigDecimal amountKey = tenantContractCashInfo.getAmount();
			/*
			 * 贴息合同
			 */
			ITenantContractCashEntry remoteInstance = null;
			if(ctx != null){
				 remoteInstance = TenantContractCashEntryFactory.getLocalInstance(ctx);
			}else{
				remoteInstance = TenantContractCashEntryFactory.getRemoteInstance();
			}
			//现金流数据（贴息合同）-计划日期一致，款项类型一致
			TenantContractCashEntryCollection contractValueCceCollection = remoteInstance.getTenantContractCashEntryCollection("where parent.number = '"+contractValue+"' and parent.isLast = 1 and issue = '"+issue+"' and costType.id = '"+costType.getId().toString()+"' order by planDate");
			BigDecimal amountValue = new BigDecimal("0");
			if(contractValueCceCollection.size() > 0){
				//现金数据（贴息合同）
				amountValue = contractValueCceCollection.get(0).getAmount();
			}
			//合并后的现金流数据
			tenantContractCashInfo.setAmount(amountKey.add(amountValue));
			//重新设置ID以及父ID(将ID清空)
			tenantContractCashInfo.setId(null);
			tenantContractCashInfo.setParent(null);
			//结果集赋值
			resultCCECollection.add(tenantContractCashInfo);
		}
		/*
		 * CASE2：以贴息合同为参照
		 */
		TenantContractCashEntryCollection contractValueCceCollection = localInstance.getTenantContractCashEntryCollection("where parent.number = '"+contractValue+"' and parent.isLast = 1 order by planDate");
		for (int i = 0; i < contractValueCceCollection.size(); i++) {
			/*
			 * 贴息合同
			 */
			//现金流分录对象
			TenantContractCashEntryInfo tenantContractCashInfo = contractValueCceCollection.get(i);
			//计划日期
			//Date planDate = tenantContractCashInfo.getPlanDate();
			//期次
			String issue = tenantContractCashInfo.getIssue();
			//款项类型
			CostTypeInfo costType = tenantContractCashInfo.getCostType();
			//现金流数据（贴息合同）
			BigDecimal amountValue = tenantContractCashInfo.getAmount();
			/*
			 * 主合同
			 */
			ITenantContractCashEntry remoteInstance = null;
			if(ctx != null){
				 remoteInstance = TenantContractCashEntryFactory.getLocalInstance(ctx);
			}else{
				remoteInstance = TenantContractCashEntryFactory.getRemoteInstance();
			}
			//现金流数据（主合同）-计划日期一致，款项类型一致
			TenantContractCashEntryCollection contractKeyCceCollectionAgain = remoteInstance.getTenantContractCashEntryCollection("where parent.number = '"+contractKey+"' and parent.isLast = 1 and issue = '"+issue+"' and costType.id = '"+costType.getId().toString()+"' order by planDate");
			if(contractKeyCceCollectionAgain.size() <=  0){
				//合并后的现金流数据
				tenantContractCashInfo.setAmount(amountValue);
				//重新设置ID以及父ID(将ID清空)
				tenantContractCashInfo.setId(null);
				tenantContractCashInfo.setParent(null);
				//结果集赋值
				resultCCECollection.add(tenantContractCashInfo);
			}else{
				//期次同时对应的现金流数据
				BigDecimal amount = contractKeyCceCollectionAgain.get(0).getAmount();
				logger.info("贴息合同："+contractValue+"对应的主合同[ "+contractKey+" ]中，期次："+issue+"的数据已存在，不进行合并...(合并后金额："+amount.add(amountValue)+")");
			}
		}
		return resultCCECollection;
	}
	
	/**
	 * 合并表头中的：租金总额，利息总额，税后利息三个字段值（贴息合同只有利息）
	 * @param tenantContractInfo	合同对象
	 * @param key	主合同号
	 * @param value	贴息合同号
	 * @param ctx	上下文对象
	 * @return	赋值后返回合同对象
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private TenantContractInfo getMergeTableHeader(TenantContractInfo tenantContractInfo, String key, String value,Context ctx) throws EASBizException, BOSException {
		//添加到合并收入新的合同中
		ITenantContract localInstance = null;
		if(ctx != null){
			 localInstance = TenantContractFactory.getLocalInstance(ctx);
		}else{
			 localInstance = TenantContractFactory.getRemoteInstance();
		}
		/*
		 * 主合同
		 */
		TenantContractInfo tenantContractKeyInfo = localInstance.getTenantContractInfo("select *,entrys.*,AssEntrys.*,AssEntrys.costType.*,CashEntry.*,RevCalEntry.*,OtherEntrys.*,company.*,tenant.*,tenBizType.* where number = '"+key+"' and isLast = 1");
		//租金总额
		BigDecimal totalRentKey = tenantContractKeyInfo.getTotalRent();
		//利息总额
		BigDecimal totalInterestKey = tenantContractKeyInfo.getTotalInterest();
		//税后利息
		BigDecimal totalInterestNoTaxKey = tenantContractKeyInfo.getTotalInterestNoTax();
		/*
		 * 贴息合同
		 */
		TenantContractInfo tenantContractValueInfo = localInstance.getTenantContractInfo("select *,entrys.*,AssEntrys.*,AssEntrys.costType.*,CashEntry.*,RevCalEntry.*,OtherEntrys.*,company.*,tenant.*,tenBizType.* where number = '"+value+"' and isLast = 1");
		//租金总额
		BigDecimal totalRentValue = tenantContractValueInfo.getTotalRent();
		//利息总额
		BigDecimal totalInterestValue = tenantContractValueInfo.getTotalInterest();
		//税后利息
		BigDecimal totalInterestNoTaxValue = tenantContractValueInfo.getTotalInterestNoTax();
		/*
		 * 合并后
		 */
		tenantContractInfo.setTotalRent(totalRentKey.add(totalRentValue));
		tenantContractInfo.setTotalInterest(totalInterestKey.add(totalInterestValue));
		tenantContractInfo.setTotalInterestNoTax(totalInterestNoTaxKey.add(totalInterestNoTaxValue));
		return tenantContractInfo;
	}
	
	/**
     * 获取某个月份天数
     * @param period 输入的日期
     * @return 当月天数
	 * @throws ParseException 
	 * @throws ParseException  转换异常
     */
    public int getDaysOfMonth(String period) throws ParseException{
    	//格式化对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-hh");
    	//期间年
    	String year = period.substring(0, 3);
    	//期间月
    	String month = period.substring(4, 5);
    	//日期
    	String dateStr = year+"-"+month+"-01";
    	Date date = sdf.parse(dateStr);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    }
}