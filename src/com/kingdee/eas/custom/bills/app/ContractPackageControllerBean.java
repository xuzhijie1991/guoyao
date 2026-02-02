package com.kingdee.eas.custom.bills.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.ctrl.kdf.table.IRow;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.custom.bills.ContractPackageCollection;
import com.kingdee.eas.custom.bills.ContractPackageEntryCollection;
import com.kingdee.eas.custom.bills.ContractPackageEntryFactory;
import com.kingdee.eas.custom.bills.ContractPackageEntryInfo;
import com.kingdee.eas.custom.bills.ContractPackageFactory;
import com.kingdee.eas.custom.bills.ContractPackageRentCountCollection;
import com.kingdee.eas.custom.bills.ContractPackageRentCountInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionInfo;
import com.kingdee.eas.custom.bills.IncomeSummaryCollection;
import com.kingdee.eas.custom.bills.IncomeSummaryFactory;
import com.kingdee.eas.custom.bills.IncomeSummaryInfo;
import com.kingdee.eas.custom.bills.MarginDeductionCollection;
import com.kingdee.eas.custom.bills.MarginDeductionEntryCollection;
import com.kingdee.eas.custom.bills.MarginDeductionEntryFactory;
import com.kingdee.eas.custom.bills.MarginDeductionFactory;
import com.kingdee.eas.custom.bills.PreVerifyCollection;
import com.kingdee.eas.custom.bills.PreVerifyEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyEntryFactory;
import com.kingdee.eas.custom.bills.PreVerifyFactory;
import com.kingdee.eas.custom.bills.PreVerifyRedCollection;
import com.kingdee.eas.custom.bills.PreVerifyRedEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyRedEntryFactory;
import com.kingdee.eas.custom.bills.PreVerifyRedFactory;
import com.kingdee.eas.custom.bills.RevVerifyCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyFactory;
import com.kingdee.eas.custom.bills.RevVerifyRedCollection;
import com.kingdee.eas.custom.bills.RevVerifyRedEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyRedEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyRedFactory;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import java.math.BigDecimal;

import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.custom.bills.ContractPackageInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.bos.metadata.bot.BOTRelationCollection;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.tm.im.IncomeInvoiceInfo;
import com.kingdee.eas.tm.im.client.RefreshVoucher;
import com.kingdee.eas.tm.im.client.UpdateIncomeInvoiceTask;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.MultiThreadUtils;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ContractPackageControllerBean extends AbstractContractPackageControllerBean
{
	private static Logger logger =
		Logger.getLogger("com.kingdee.eas.custom.bills.app.ContractPackageControllerBean");

	@Override
	protected IObjectPK _save(Context ctx, IObjectValue model)
	throws BOSException, EASBizException {
		IObjectPK id = super._save(ctx, model);
		ContractPackageInfo info = (ContractPackageInfo) model;
		if(info.containsKey("refreshBase")){
			try {
				checkRepeat(ctx, info);
				refreshBasics(info,ctx);
			} catch (Exception e) {
				throw new  EASBizException(new NumericExceptionSubItem("","合同封包失败，失败原因："+e.getMessage()));
			}
		}else if(info.containsKey("refreshVoucher")){
			try {
				refreshVoucher(info,ctx);
			} catch (Exception e) {
				throw new  EASBizException(new NumericExceptionSubItem("",e.getMessage()));
			}
		}else if(info.containsKey("backAssets")){//资产回表
			try {
				//检查资产包是否存在其他包中
				checkRepeat(ctx, info);
				//刷新对应基础资料-回表
				Boolean isYes = refreshBackBasics(info,ctx);
				//Thread.sleep(10000);
				if(isYes){
					//刷新预制证-回表逻辑
					refreshBackVoucher(info,ctx);
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new  EASBizException(new NumericExceptionSubItem("",e.getMessage()));
			}
		}/*else if(info.containsKey("voucherAndBase")){
			try {
				checkRepeat(ctx, info);
				refreshBasics(info,ctx);
				refreshVoucher(info,ctx);
			} catch (Exception e) {
				throw new  EASBizException(new NumericExceptionSubItem("",e.getMessage()));
			}
		}*/
		return id;
	}

	/**
	 * 判断合同在其他包中是否存在
	 * @param ctx
	 * @param info
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void checkRepeat(Context ctx, ContractPackageInfo info)
	throws BOSException, EASBizException {
		HashSet<TenantContractInfo> hashSet = new HashSet<TenantContractInfo>();
		int rowindex = info.getEntrys().size();
		for (int i = 0; i < rowindex; i++) {
			ContractPackageEntryInfo entryInfo = info.getEntrys().get(i);
			TenantContractInfo contractInfo = entryInfo.getContractNo();
			hashSet.add(contractInfo);
		}
		ContractPackageEntryCollection cp;
		for (TenantContractInfo contractInfo : hashSet) {
			if(info.getId()!=null){
				cp = ContractPackageEntryFactory.getLocalInstance(ctx).getContractPackageEntryCollection("where contractNo.id = '"+contractInfo.getId()+"' and parent <> '"+info.getId()+"'");
			}else{
				cp = ContractPackageEntryFactory.getLocalInstance(ctx).getContractPackageEntryCollection("where contractNo.id = '"+contractInfo.getId()+"'");
			}
			if(cp.size()>0){
				ContractPackageInfo packageInfo = ContractPackageFactory.getLocalInstance(ctx).getContractPackageInfo("where id = '"+cp.get(0).getParent().getId()+"'");
				throw new EASBizException(new NumericExceptionSubItem("","合同："+contractInfo.getNumber()+"已经存在于名称为："+packageInfo.getAssetBundleName()+"的资产包中"));
			}
		}
	}

	/**
	 * 刷新基础资产逻辑 -回表
	 * @param info
	 * @param ctx
	 * @throws EASBizException
	 * @date 2020.04.20
	 */
	private Boolean refreshBackBasics(ContractPackageInfo info,Context ctx) throws EASBizException{
		try {
			String  tenId= "";
			//获取出表日
			Date departureDate = info.getDepartureDate();
			//获取封包日
			Date packetDate = info.getPacketDate();
			//获取资产包名称
			String assetBundleName = info.getAssetBundleName();
			//获取回表日
			Date backDate = info.getBackDate();
			//获取发行日
			Date issueDate =  info.getIssueDate();
			//获取租金合计分录中的所有合同数据
			ContractPackageRentCountCollection collectionRent = info.getRentCount();
			if(collectionRent.size()>0){
				//循环所有的合同，对收入分布进行更新
				//for (int j= 0 ;j < collectionRent.size(); j++) {
				for (int j= 0 ;j < collectionRent.size(); j++) {
					if(collectionRent.get(j).getContractNo()!=null){
						/*
						 * Step 1.查询资产包下的所有合同数据
						 */
						TenantContractInfo tenantContractInfo = collectionRent.get(j).getContractNo();
						tenId = tenId + tenantContractInfo.getId();
						//查询合同数据
						TenantContractCollection collection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,Tenant.*,TenBizType.*,Entrys.*,entrys.taxRate.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+tenantContractInfo.getNumber()+"' and isLast = 1");
						//开始处理合同相关标记数据
						if(collection.size()>0){
							logger.info("资产包[ "+assetBundleName+" ]下第"+(j+1)+"条合同："+collection.get(0).getNumber()+"回表刷新基础资料开始..."+new Date().getTime());
							collection.get(0).setPackageName(assetBundleName);
							//封包日
							if(packetDate instanceof Date){	
								//回表资产，封包日置为空
								collection.get(0).setPackageDate(null);
								//回表资产，出表日也置为空：出表信息判断是以出表日为准2020-08-04
								collection.get(0).setExportDate(null);
							}
							//发行日
							if(issueDate instanceof Date){	
								collection.get(0).setPublishDate((Date)issueDate);
							}
							//出表日
							if(departureDate instanceof Date){	
								collection.get(0).setExportDate((Date)departureDate);
							}
							//回表日
							if(backDate instanceof Date){	
								collection.get(0).setImportDate((Date)backDate);
							}
							/*
							 * Step 2.收入数据不进行刷新-由财务老师手动进行测算并导入2020.04.20
							 */
							/*
							 *Step 3. 刷新合同中的记停息状态为计息（1）
							 */
							TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(collection.get(0).getId()),collection.get(0));
							if(backDate!=null){
								String updateSql = "update CT_BUS_TenantContract set CFInterestState = 1 where fid = '"+collection.get(0).getId()+"'";
								DbUtil.execute(ctx, updateSql);
							}
							logger.info("资产包[ "+assetBundleName+" ]下第"+(j+1)+"条合同："+collection.get(0).getNumber()+"回表刷新基础资料结束..."+new Date().getTime());
						}else{
							throw new EASBizException(new NumericExceptionSubItem ("","合同："+tenantContractInfo.getNumber()+"数据不存在"));
						}
					}else{
						throw new EASBizException(new NumericExceptionSubItem("","请确认租金合计分录中数据是否完整"));
					}
				}
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","请先点击刷新按钮，刷新租金合计"));
			}
			return true;
		} catch (Exception e2) {
			throw new  EASBizException(new NumericExceptionSubItem("",e2.getMessage()));
		}
	}

	/**
	 * 刷新预制证逻辑-回表
	 * @param info
	 * @param ctx
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @date 2020.04.20
	 */
	private void refreshBackVoucher(ContractPackageInfo info, Context ctx) throws BOSException, EASBizException {
		Map<String, Object> map = new HashMap<String, Object>();
		StringBuffer errMsg = new StringBuffer();
		ContractPackageRentCountCollection rentCountCollection = info.getRentCount();
		//List<TenantContractInfo> dateList = new ArrayList<TenantContractInfo>();
		if(rentCountCollection.size()>0){
			for (int j = 0; j < rentCountCollection.size(); j++) {
				TenantContractCollection contractInfo = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where id = '"+rentCountCollection.get(j).getContractNo().getId()+"' and isLast = 1");;
				//由多线程修改为单线程
				String errorMsg = new RefreshBackVoucher().packageRefreshBackVoucher(contractInfo.get(0), ctx);
				if(contractInfo.size() > 0){
					logger.info("第【"+j+"】条合同"+contractInfo.get(0).getNumber()+"处理结果："+errorMsg);
				}else{
					logger.info("第【"+j+"】条合同处理结果："+errorMsg);
				}
				errMsg.append(errorMsg);
				//dateList.add(contractInfo.get(0));
			}
		}
		map.put("context", ctx);
		//多任务处理
		/*if (dateList.size() > 0) {
			//创建多线程处理任务
			MultiThreadUtils<TenantContractInfo> threadUtils = MultiThreadUtils.newInstance(5);
			ITask<ResultBean<String>, TenantContractInfo> task = new RefreshBackVoucher();
			// 执行多线程处理，并返回处理结果
			ResultBean<List<ResultBean<String>>> resultBean = threadUtils.execute(dateList, map, task);
			if(resultBean.getData().size()>0){
				for (int i = 0; i < resultBean.getData().size(); i++) {
					logger.info("拼装多线程处理结果【"+i+"】："+resultBean.getData().get(i).getData());
					errMsg.append(resultBean.getData().get(i).getData());
				}
			}
		}*/
		if(errMsg!=null&&errMsg.length()>0){
			logger.error("回表资产刷新预制证失败："+errMsg.toString());
			//throw new EASBizException(new NumericExceptionSubItem("","回表资产刷新预制证失败："+errMsg.toString()));
		}
	}
	
	/**
	 * 刷新预制证逻辑
	 * @param info
	 * @param ctx
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private void refreshVoucher(ContractPackageInfo info, Context ctx) throws BOSException, EASBizException {
		Map<String, Object> map = new HashMap<String, Object>();
		StringBuffer errMsg = new StringBuffer();
		ContractPackageRentCountCollection rentCountCollection = info.getRentCount();
		List<TenantContractInfo> dateList = new ArrayList<TenantContractInfo>();
		if(rentCountCollection.size()>0){
			for (int j = 0; j < rentCountCollection.size(); j++) {
				TenantContractCollection contractInfo = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where id = '"+rentCountCollection.get(j).getContractNo().getId()+"' and isLast = 1");;
				dateList.add(contractInfo.get(0));
			}
		}
		map.put("context", ctx);
		//多任务处理
		if (dateList.size() > 0) {
			//创建多线程处理任务
			MultiThreadUtils<TenantContractInfo> threadUtils = MultiThreadUtils.newInstance(5);
			ITask<ResultBean<String>, TenantContractInfo> task = new RefreshVoucher();
			// 执行多线程处理，并返回处理结果
			ResultBean<List<ResultBean<String>>> resultBean = threadUtils.execute(dateList, map, task);
			if(resultBean.getData().size()>0){
				for (int i = 0; i < resultBean.getData().size(); i++) {
					errMsg.append(resultBean.getData().get(i).getData());
				}
			}
		}
		if(errMsg!=null&&errMsg.length()>0){
			throw new EASBizException(new NumericExceptionSubItem("","刷新预制证失败："+errMsg.toString()));
		}
	}

	/**
	 * 回表资产刷新（基础资料）
	 * @param info 封包合同对象
	 * @param ctx 上下文对象
	 * @throws EASBizException  业务基类异常
	 * @date 2020.04.20
	 */
	private Boolean refreshBasics(ContractPackageInfo info, Context ctx) throws EASBizException {
		try {
			//封包处理 2025-01-06代码优化by 方文滔
			//boolean result = false;
			String  resultMsg = "";
			//String  tenId= "";
			Date date = new Date();
			SimpleDateFormat format = new SimpleDateFormat("yyyyMM");
			String todayStr = format.format(date);
			PeriodInfo periodInfo = getPeriod(ctx);
			int thisPeriod = 0;
			
			//获取出表日
			Date departureDate = info.getDepartureDate();
			//获取封包日
			Date packetDate = info.getPacketDate();
			//获取资产包名称
			String assetBundleName = info.getAssetBundleName();
			//获取回表日
			Date backDate = info.getBackDate();
			//获取发行日
			Date issueDate =  info.getIssueDate();
			if(periodInfo!=null){
				thisPeriod = periodInfo.getNumber();
			}else{
				throw new EASBizException( new NumericExceptionSubItem("","获取当前期间失败"));
			}
			//获取租金合计分录中的所有合同数据
			ContractPackageRentCountCollection collectionRent = info.getRentCount();
			if(collectionRent.size()>0){
				//循环所有的合同，对收入分布进行更新
				for (int j= 0 ;j < collectionRent.size(); j++) {
					TenantContractInfo rawContract = collectionRent.get(j).getContractNo();
					if(rawContract!=null&&rawContract.getId()!=null){
						String oneContractId=rawContract.getId().toString();
						//重新加载合同的完整数据
						TenantContractCollection collection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,Tenant.*,TenBizType.*,Entrys.*,entrys.taxRate.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where id = '"+oneContractId+"' and isLast = 1");
						TenantContractInfo contract=null;
						if(collection.size()>0){
							contract=collection.get(0);
						}
						
						
						//tenId = tenId + rawContract.getId();
						BigDecimal sumChaFee = BigDecimal.ZERO;
						BigDecimal sumConFee = BigDecimal.ZERO;
						BigDecimal sumIntFee = BigDecimal.ZERO;
                        
						
					//开始处理合同收入分布数据
						if(contract!=null){
							
							String contractNumber=contract.getNumber();
							//加载收入分布对象数据，一个合同应该只有一条对应的收入分布对象
							IncomeDistributionCollection distributionCollection = IncomeDistributionFactory.getLocalInstance(ctx).getIncomeDistributionCollection("select * ,entry.*,entrys.*,entrys.incomeType.* where bizNumber.number = '"+contractNumber+"'");
							IncomeDistributionInfo distributionInfo=null;
							if(distributionCollection.size()>0){
								distributionInfo=distributionCollection.get(0);
							}
							
							//加载收入汇总数据，一个合同应该有三条对应的收入汇总，分别对应利息，手续费，咨询费
							IncomeSummaryCollection summaryCollection = IncomeSummaryFactory.getLocalInstance(ctx).getIncomeSummaryCollection("select * ,incomeType.*,biznumber.* where bizNumber.number = '"+contractNumber+"'");

							
							
							//设置资产包名
							contract.setPackageName(assetBundleName);
							if(packetDate !=null){	//设置封包日
								contract.setPackageDate(packetDate);
							}
							if(issueDate!=null){	//设置发行日
								contract.setPublishDate(issueDate);
							}
							if(backDate!=null){	 //设置回表日
								contract.setImportDate(backDate);
							}
							//如果出表则将收入进行刷新，如果没有则不刷新收入
							if(departureDate!=null){
							    //设置出表日
								contract.setExportDate(departureDate);
								
								TenantContractRevCalEntryCollection calEntryCollection = contract.getRevCalEntry();
								//TenantContractRevCalEntryInfo calEntryInfo = null;
								//BigDecimal chaFee =  BigDecimal.ZERO;
								//BigDecimal conFee =  BigDecimal.ZERO;
								//BigDecimal intFee =  BigDecimal.ZERO;
								for (int i = 0; i < calEntryCollection.size(); i++) { //遍历合同的收入分布分录，清空未来期间的不含税金额
									TenantContractRevCalEntryInfo oneRevCal=calEntryCollection.get(i);							
									if(oneRevCal.getPeriod()==null){
										throw new EASBizException(new NumericExceptionSubItem("","合同："+contractNumber+"的收入分布存在期间为空的数据"));
									}
									
									int period = 0;
									if(isNumeric(oneRevCal.getPeriod())){
										period = Integer.valueOf(oneRevCal.getPeriod());
									}
									//当该期间大于等于当前期间时
									if(period>=thisPeriod){
										oneRevCal.setNoTaxInterest(BigDecimal.ZERO);
										oneRevCal.setNoTaxConsultFee(BigDecimal.ZERO);
										oneRevCal.setNoTaxHandFee(BigDecimal.ZERO);
										//chaFee =  calEntryCollection.get(i).getNoTaxHandFee();
										//conFee =  calEntryCollection.get(i).getNoTaxConsultFee();
										//sumChaFee =sumChaFee.add(chaFee);
										//sumConFee =sumConFee.add(conFee);

									}/*else if(period == today){
									calEntryInfo = calEntryCollection.get(i);
									sumChaFee = sumChaFee.add(calEntryCollection.get(i).getNoTaxHandFee());
									sumConFee = sumConFee.add(calEntryCollection.get(i).getNoTaxConsultFee());
								}*/
									/*if(calEntryInfo!=null){
									calEntryInfo.setNoTaxConsultFee(sumConFee);
									calEntryInfo.setNoTaxHandFee(sumChaFee);
								}*/
								}
								//collection.get(0).put("needCalIncome", false);
								//collection.get(0).setInterestState(null);
								
								//开始处理收入分布对象数据
								if(distributionInfo!=null){
									//IncomeDistributionEntryCollection entryCollection = distributionInfo.getEntrys();
									for (int i = 0; i < distributionInfo.getEntrys().size(); i++) {
										IncomeDistributionEntryInfo distributionEntry=distributionInfo.getEntrys().get(i);
										distributionEntry.setDepartureDate(departureDate);
										
										int period = 0;
										if(isNumeric(distributionEntry.getPeriod())){
											period = Integer.valueOf(distributionEntry.getPeriod());
										}
										if(period>=thisPeriod){ //如果大于等于当前期间，无论任何类型，分布金额设为0
											distributionEntry.setDistributionSum(BigDecimal.ZERO);
										}/*else if(period == today){
										if(entryCollection.get(i).getIncomeType().equals(incomeType.CONSULTINGFEES)){
											entryCollection.get(i).setDistributionSum(sumConFee);
										}
										if(entryCollection.get(i).getIncomeType().equals(incomeType.POUNDAGE)){
											entryCollection.get(i).setDistributionSum(sumChaFee);
										}
										if(entryCollection.get(i).getIncomeType().equals(incomeType.INTERESTINCOME)){
											intFee = entryCollection.get(i).getDistributionSum();
											sumIntFee = sumIntFee.add(intFee);
										}
									}*/else if(period<thisPeriod){ //已经过去的期间，合计对应类型的金额
										BigDecimal oneDisAmount=distributionEntry.getDistributionSum()==null?BigDecimal.ZERO:distributionEntry.getDistributionSum();
										if(distributionEntry.equals(incomeType.INTERESTINCOME)){	
											sumIntFee = sumIntFee.add(oneDisAmount);
										}
										if(distributionEntry.equals(incomeType.CONSULTINGFEES)){	
											sumConFee = sumConFee.add(oneDisAmount);
										}
										if(distributionEntry.getIncomeType().equals(incomeType.POUNDAGE)){	
											sumChaFee = sumChaFee.add(oneDisAmount);
										}
									   }
										//IncomeDistributionEntryFactory.getRemoteInstance().update(new ObjectUuidPK(entryCollection.get(i).getId()),entryCollection.get(i));
									}
									//更新收入分布对象数据
									IncomeDistributionFactory.getLocalInstance(ctx).update(new ObjectUuidPK(distributionInfo.getId()),distributionInfo);
								}
				                    
								    //遍历收入汇总对象，应该有三条
									for (int i = 0; i < summaryCollection.size(); i++) {
										IncomeSummaryInfo oneSumInfo = summaryCollection.get(i);
										oneSumInfo.setDepartureDate(departureDate);//设置出表日
										//summaryCollection.get(i).setStatus(null);
										BigDecimal noTaxAmt=oneSumInfo.getNoTaxAmount()==null?BigDecimal.ZERO:oneSumInfo.getNoTaxAmount();
										BigDecimal adjustAmt=oneSumInfo.getAdjustAmount()==null?BigDecimal.ZERO:oneSumInfo.getAdjustAmount();
										BigDecimal oldAmt=noTaxAmt.add(adjustAmt);
										
										if(oneSumInfo.getIncomeType().equals(incomeType.INTERESTINCOME)){ //利息
											oneSumInfo.setDistributionSum(sumIntFee);
											oneSumInfo.setDifference(sumIntFee.subtract(oldAmt));
										}
										if(oneSumInfo.getIncomeType().equals(incomeType.CONSULTINGFEES)){ //咨询费
											oneSumInfo.setDistributionSum(sumConFee);
											oneSumInfo.setDifference(sumConFee.subtract(oldAmt));
										}
										if(oneSumInfo.getIncomeType().equals(incomeType.POUNDAGE)){ //手续费
											oneSumInfo.setDistributionSum(sumChaFee);
											oneSumInfo.setDifference(sumChaFee.subtract(oldAmt));
										}
										IncomeSummaryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(oneSumInfo.getId()),oneSumInfo);
										
										//用sql更新状态，既不是计息也不是停息，意图不明
										String updateSumSql = " update CT_BIL_IncomeSummary set cfstatus = null  where fid = '"+oneSumInfo.getId()+"'";
										DbUtil.execute(ctx, updateSumSql);
									}
								
							}
							
							//更新合同数据
							TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(contract.getId()),contract);
							if(departureDate!=null){
								//用sql更新状态，既不是计息也不是停息，意图不明
								String updateSql = "update CT_BUS_TenantContract set CFInterestState = null where fid = '"+contract.getId()+"'";
								DbUtil.execute(ctx, updateSql);
							}
						}else{
							throw new EASBizException(new NumericExceptionSubItem ("","合同："+oneContractId+"数据不存在"));
						}
					}else{
						throw new EASBizException(new NumericExceptionSubItem("","请确认租金合计分录中数据是否完整"));
					}
				}
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","请先点击刷新按钮，刷新租金合计"));
			}
			return true;
		} catch (Exception e2) {
			throw new  EASBizException(new NumericExceptionSubItem("",e2.getMessage()));
		}
	}

	/**
	 * 判断是否为数字
	 * @param str
	 * @return
	 */
	public boolean isNumeric(String str) {
		Pattern pattern = Pattern.compile("^(\\-|\\+)?\\d+(\\.\\d+)?$");
		Matcher isNum = pattern.matcher(str);
		if (!isNum.matches()) {
			return false;
		}
		Double qty = new Double(str);
		/*if (qty == 0) {
			return false;
		}*/
		return true;
	}

	@Override
	protected boolean _deleteVoucher(Context ctx, IObjectPK sourceBillPk)
	throws BOSException, EASBizException {
		return super._deleteVoucher(ctx, sourceBillPk);
	}

	/**
	 * 获取当前会计期间
	 * @return 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	public static PeriodInfo getPeriod(Context ctx) throws BOSException, EASBizException{
		CompanyOrgUnitInfo companyInfo = ContextUtil.getCurrentFIUnit(ctx);//获取当前公司组织
		ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getLocalInstance(ctx);
		//CompanyOrgUnitInfo companyInfo = ContextUtil.getCurrentFIUnit(ctx);
		//ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();
		String oql = " where company='"+companyInfo.getId()
		+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
		PeriodInfo currentPeriod = null;
		if (iSSC.exists(oql)) {
			SystemStatusCtrolInfo ssc = iSSC.getSystemStatusCtrolInfo(oql);
			if (ssc != null) {
				currentPeriod = ssc.getCurrentPeriod();
				if (currentPeriod != null) {
					currentPeriod = PeriodFactory.getLocalInstance(ctx).getPeriodInfo(new ObjectUuidPK(currentPeriod.getId()));
					//MsgBox.showConfirm2("当前为：会计期间："+currentPeriod+",组织为："+companyInfo.getName()+"的收入确认");
				}
			}
		}
		return currentPeriod;
	}
}