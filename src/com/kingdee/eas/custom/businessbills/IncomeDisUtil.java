package com.kingdee.eas.custom.businessbills;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.billdigest.util.format.Json;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.attachment.util.Sout;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.cp.mrm.MonthSetEnum;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.bills.DistributionTaxInCollection;
import com.kingdee.eas.custom.bills.DistributionTaxInEntryCollection;
import com.kingdee.eas.custom.bills.DistributionTaxInEntryFactory;
import com.kingdee.eas.custom.bills.DistributionTaxInEntryInfo;
import com.kingdee.eas.custom.bills.DistributionTaxInFactory;
import com.kingdee.eas.custom.bills.DistributionTaxInInfo;
import com.kingdee.eas.custom.bills.IncomeCalculateCollection;
import com.kingdee.eas.custom.bills.IncomeCalculateEntryCollection;
import com.kingdee.eas.custom.bills.IncomeCalculateEntryFactory;
import com.kingdee.eas.custom.bills.IncomeCalculateEntryInfo;
import com.kingdee.eas.custom.bills.IncomeCalculateFactory;
import com.kingdee.eas.custom.bills.IncomeCalculateInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionInfo;
import com.kingdee.eas.custom.bills.IncomeSummaryCollection;
import com.kingdee.eas.custom.bills.IncomeSummaryFactory;
import com.kingdee.eas.custom.bills.IncomeSummaryInfo;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.custom.bills.TaxRateInfo;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.hr.compensation.util.BIXMLWriter;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.jdbc.rowset.IRowSetMetaData;
import com.kingdee.util.NumericExceptionSubItem;


/**
 * @author xuehe
 *
 */
/**
 * @author xuehe
 *
 */
public class IncomeDisUtil{
	/**
	 * 根据开始日期，结束日期按天（自然日）对时间进行拆分
	 * @param startDate  开始时间 
	 * @param endDate    结束时间
	 * @return    返回拆分好的时间集合
	 * @throws Exception
	 */
	@SuppressWarnings("unused")
	private static List<Date> dateSplit(Date startDate, Date endDate)throws Exception {
		if (!startDate.before(endDate)){
			throw new Exception("开始时间应该在结束时间之后");
		}
		Long spi = endDate.getTime() - startDate.getTime();
		Long step = spi / (24 * 60 * 60 * 1000);// 相隔天数

		List<Date> dateList = new ArrayList<Date>();
		dateList.add(startDate);
		for (int i = 1; i <= step; i++) {
			dateList.add(new Date(dateList.get(i - 1).getTime()
					+ (24 * 60 * 60 * 1000)));// 比上一天减一
		}
		return dateList;
	}


	/**
	 * IRR计算方法
	 * @desc 使用方法参考main方法
	 * @param cashFlow  资金流
	 * @return 收益率
	 */
	public static double getIrr(List<Double> cashFlow){
		/**迭代次数*/
		int LOOPNUM=1000;
		/**最小差异*/
		final double MINDIF=0.001;
		double flowOut=cashFlow.get(0);
		double minValue=0d;
		double maxValue=1d;
		double testValue=0d;
		while(LOOPNUM>0){
			testValue=(minValue+maxValue)/2;
			double npv=NPV(cashFlow,testValue);
			if(Math.abs(flowOut+npv)<MINDIF){
				break;
			}else if(Math.abs(flowOut)>npv){
				maxValue=testValue;
			}else{
				minValue=testValue;
			}
			LOOPNUM--;
		}
		return testValue;
	}

	public static double NPV(List<Double> flowInArr,double rate){
		double npv=0;
		for(int i=1;i<flowInArr.size();i++){
			npv+=flowInArr.get(i)/Math.pow(1+rate, i);
		}
		return npv;
	}

	/**
	 * 更新收入汇总，仅更新汇总的不含税收入，不重算分布，差异重算
	*/
	public static synchronized  void updateIncomeSummaryNoTaxAmount(TenantContractInfo info,Context ctx) throws Exception{ 
	    
		
		IncomeSummaryCollection sumCollection = IncomeSummaryFactory.getLocalInstance(ctx).getIncomeSummaryCollection(" select *,bizNumber.*,entrys.* where bizNumber.number = '"+info.getNumber()+"'");
		
		if(sumCollection.size()<=0){
			return ; //如果该合同没有收入汇总.......
		}
		//获取合同数据对收入汇总中的不含税收入字段值进行计算
		TenantContractAssEntryCollection assEntryCollection =  TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select *   where parent = '"+info.getId()+"'");
		BigDecimal noTaxAmountCha = new BigDecimal(0.00); //手续费不含税金额合计
		BigDecimal noTaxAmountCon = new BigDecimal(0.00); //咨询费不含税金额合计
		BigDecimal noTaxAmountInt =info.getTotalInterestNoTax()==null?BigDecimal.ZERO:info.getTotalInterestNoTax();
		
		//从合同收付情况分录中获取手续费与咨询费的不含税金额合计
		for (int i = 0; i < assEntryCollection.size(); i++) {
			TenantContractAssEntryInfo assEntryInfo =  assEntryCollection.get(i);
			//TaxRateInfo rateInfo =  assEntryInfo.getTaxRate();
			BigDecimal rate = new BigDecimal(0.00);
			String costTypeNumber = "";
			if(assEntryInfo.getTaxRateStr()!=null){
				//rateInfo = TaxRateFactory.getLocalInstance(ctx).getTaxRateInfo(new ObjectUuidPK(rateInfo.getId()));
				rate = assEntryInfo.getTaxRateStr().divide(new BigDecimal(100));
				costTypeNumber = CostTypeFactory.getLocalInstance(ctx).getCostTypeInfo(new ObjectUuidPK(assEntryInfo.getCostType().getId())).getNumber();
			}
			if(costTypeNumber.equals("KXLX_3")){
				BigDecimal decimal = (assEntryInfo.getTaxAmount().divide(rate.add(BigDecimal.ONE),4,BigDecimal.ROUND_HALF_EVEN));
				//合同收付情况分录数据不含税金额合计
				noTaxAmountCha = noTaxAmountCha.add(decimal);
			}else if(costTypeNumber.equals("KXLX_9")||(costTypeNumber.equals("KXLX_8")&&info.isIsNotShare()==true)){
				BigDecimal decimal = (assEntryInfo.getTaxAmount().divide(rate.add(BigDecimal.ONE),4,BigDecimal.ROUND_HALF_EVEN));
				//合同收付情况分录数据不含税金额合计
				noTaxAmountCon = noTaxAmountCon.add(decimal);
			}
		}
		
		
		for(int i=0;i<sumCollection.size();i++)
		{
			boolean needUpdate=false;
			IncomeSummaryInfo sinfo = sumCollection.get(i);
			if(sinfo.getIncomeType().equals(incomeType.POUNDAGE_VALUE)){//手续费
				sinfo.setNoTaxAmount(noTaxAmountCha);
				needUpdate=true;
			}
			else if(sinfo.getIncomeType().equals(incomeType.CONSULTINGFEES)){//咨询费
    			sinfo.setNoTaxAmount(noTaxAmountCon);
    			needUpdate=true;
			}
			else if(sinfo.getIncomeType().equals(incomeType.INTERESTINCOME)){//利息
				sinfo.setNoTaxAmount(noTaxAmountInt);		
				needUpdate=true;
			}
			else{
				
			}
	
			if(needUpdate){
				if(sinfo.getDistributionSum()==null){sinfo.setDistributionSum(BigDecimal.ZERO);}
				if(sinfo.getAdjustAmount()==null){sinfo.setAdjustAmount(BigDecimal.ZERO);}
				sinfo.setDifference(sinfo.getDistributionSum().subtract(sinfo.getNoTaxAmount()).subtract(sinfo.getAdjustAmount()));
			    SelectorItemCollection sc=new SelectorItemCollection();
			    sc.add("noTaxAmount");
			    sc.add("difference");
			    IncomeSummaryFactory.getLocalInstance(ctx).updatePartial(sinfo, sc);
			}	
		}	
	}
	/**
	 * 根据合同号，对合同收入分布进行测算
	 * 按照每天进行测算拆分
	 */
	public static synchronized  void incomeCount(TenantContractInfo info,Context ctx) throws Exception{   
		final Writer result = new StringWriter();
		final PrintWriter print = new PrintWriter(result);
		try {
			TenantContractCollection  collection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,bizTypeDisplay.* where id = '"+info.getId()+"'");
			//获取合同是否需要重新计算收入分布，通过手动更改收入分布数据，不需要重新计算
			boolean needCalIncome = true;
			//当前期间之前所有的咨询费收入之和
			BigDecimal oldConsult = new BigDecimal(0.00);
			//当前期间之前所有的手续费收入之和
			BigDecimal oldCharge = new BigDecimal(0.00);
			//当前期间之前所有的利息收入之和
			BigDecimal oldInterest = new BigDecimal(0.00);
			//是否第一次计算收入分布
			boolean  isNotFirst = true;
			//所有咨询费历史收入分布数据集合
			//Map<String, BigDecimal> conOldAllMap = new HashMap<String, BigDecimal>();
			//所有手续费历史收入分布数据集合
			//Map<String, BigDecimal> chaOldAllMap = new HashMap<String, BigDecimal>();
			//所有利息历史收入分布数据集合
			//Map<String, BigDecimal> intOldAllMap = new HashMap<String, BigDecimal>();
			if(info.containsKey("needCalIncome")){
				Object obj=info.get("needCalIncome");
				if(obj instanceof Boolean){
					needCalIncome=(Boolean)obj;
				}
			}
			/*if(collection.get(0).isIsCalculateIn()){
				System.out.println("该合同收入分布手动修改过，不对其进行重新计算");
				throw new EASBizException(new NumericExceptionSubItem("","该合同收入分布手动修改过，不对其进行重新计算"));
			}*/
			// Richard-2023 Start
			if(!FactoringUtil.isEnableFactoring(ctx)) {
				if(collection.get(0).getBizTypeDisplay().getNumber().equals("YWLX_4")){
					System.out.println("合同："+collection.get(0).getNumber()+"，为保理项目，不对其收入进行计算");
					throw new EASBizException(new NumericExceptionSubItem("","合同："+collection.get(0).getNumber()+"，为保理项目，不对其收入进行计算"));
				}
			}
			// Richard-2023 End
			TenantContractCollection relateTenCollection  = null;
			GeneralAsstActTypeCollection generalAsstActTypeCollection = null;
			if(info.getProject()!=null&&"手工新增".equals(info.getSourceSys())){
				generalAsstActTypeCollection = GeneralAsstActTypeFactory.getLocalInstance(ctx).getGeneralAsstActTypeCollection("where id = '"+info.getProject().getId()+"'");
				if(generalAsstActTypeCollection==null||generalAsstActTypeCollection.size()==0){
					System.out.println("合同编号："+info.getNumber()+"未找到合同对应的核算项目");
					throw new EASBizException(new NumericExceptionSubItem("","未找到合同对应的核算项目"));
				}
				relateTenCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number = '"+generalAsstActTypeCollection.get(0).getNumber()+"' and isLast = 1");
				if(relateTenCollection==null||relateTenCollection.size()==0){
					System.out.println("合同编号："+info.getNumber()+"未找到对应的关联主合同");
					throw new EASBizException(new NumericExceptionSubItem("","未找到关联主合同数据"));
				}
			}
			if(needCalIncome){
				if(tenantStatus.start.equals(info.getStatus())){
					if(interestState.stop.equals(info.getInterestState())){
						System.out.println("该合同为停息状态，不计算收入分布");
						throw new EASBizException(new NumericExceptionSubItem("","该合同为停息状态，不计算收入分布"));
					}
					System.out.println("-----开始测算收入分布-----");
					long startTime = System.currentTimeMillis(); // 获取开始时间
					if(info ==null){
						System.out.println("合同不存在");
						throw new Exception("合同不存在");
					}
					Date startDate = null;
					Date endDate = null;
					//历史咨询费的收入汇总调整金额
					BigDecimal oldAdjustAmountCon = new BigDecimal(0.00);
					//历史手续费的收入汇总调整金额
					BigDecimal oldAdjustAmountCha = new BigDecimal(0.00);
					//历史利息的收入汇总调整金额
					BigDecimal oldAdjustAmountInt = new BigDecimal(0.00);
					//历史咨询费的收入汇总备注
					String oldRemarkCon = "";
					//历史手续费的收入汇总备注
					String oldRemarkCha = "";
					//历史利息的收入汇总备注
					String oldRemarkInt = "";
					//获取当前会计期间
					PeriodInfo nowPeriod = getPeriod(ctx,info.getCompany());
					int currPeriod  = 0;
					if(nowPeriod!=null){
						currPeriod = nowPeriod.getNumber();
					}else{
						System.out.println("-------合同："+info.getNumber()+"收入分布测算失败，失败原因：未能获取到当前会计期间----------");
						throw new EASBizException(new NumericExceptionSubItem("","获取当前期间失败"));
					}
					Date today = new Date();
					//日期格式话处理
					SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM");
					String todayMonth = simpleDateFormat.format(today);
					Map<Date, Object> map = new HashMap<Date, Object>();
					//根据合同编号查找对应合同
					//TenantContractInfo info = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo("select * ,entrys.*,OtherEntrys.*,AssEntrys.*,CashEntry.*,RevCalEntry.* where number = '"+number+"' and isLast =1");
					//获取对应合同的收入分布分录
					TenantContractRevCalEntryCollection calEntryCollection =  info.getRevCalEntry();
					//获取对应合同的收入分布数据
					IncomeDistributionCollection disCollection = IncomeDistributionFactory.getLocalInstance(ctx).getIncomeDistributionCollection("select *,bizNumber.*,entrys.* where bizNumber.number = '"+info.getNumber()+"'");
					if(disCollection.size()>0){
						//历史的数据当期之前的咨询费收入分布合计
						String conSql = "SELECT sum(CFDistributionSum) sumIncome from CT_BIL_IncomeDistributionEntry where FParentID = '"+disCollection.get(0).getId()+"' and CFIncomeType = 0 and CFPeriod <"+currPeriod;
						//历史的数据档期之前的所有咨询费收入数据
						//String conSqlAll = "SELECT * from CT_BIL_IncomeDistributionEntry where FParentID = '"+disCollection.get(0).getId()+"' and CFIncomeType = 0 and CFPeriod <"+currPeriod;
						IRowSet rowSetCon = DbUtil.executeQuery(ctx, conSql);
						//IRowSet rowSetConAll = DbUtil.executeQuery(ctx, conSqlAll);
						if(rowSetCon.next()){
							if(rowSetCon.getBigDecimal("sumIncome")!=null){
								oldConsult = rowSetCon.getBigDecimal("sumIncome"); 
							}
						}
						/*if(rowSetConAll.next()){
							if(rowSetConAll.getString("CFPeriod")!=null&&rowSetConAll.getBigDecimal("CFDistributionSum")!=null){
								conOldAllMap.put(rowSetConAll.getString("CFPeriod"), rowSetConAll.getBigDecimal("CFDistributionSum"));
							}
						}*/
						//历史的数据当期之前的手续费收入分布合计
						String chaSql = "SELECT sum(CFDistributionSum) sumIncome from CT_BIL_IncomeDistributionEntry where FParentID = '"+disCollection.get(0).getId()+"' and CFIncomeType = 1 and CFPeriod <"+currPeriod;
						//历史的数据档期之前的所有手续费收入数据
						//String chaSqlAll = "SELECT * from CT_BIL_IncomeDistributionEntry where FParentID = '"+disCollection.get(0).getId()+"' and CFIncomeType = 1 and CFPeriod <"+currPeriod;
						IRowSet rowSetCha = DbUtil.executeQuery(ctx, chaSql);
						//IRowSet rowSetChaAll = DbUtil.executeQuery(ctx, chaSqlAll);
						if(rowSetCha.next()){
							if(rowSetCha.getBigDecimal("sumIncome")!=null){
								oldCharge = rowSetCha.getBigDecimal("sumIncome"); 
							}
						}
						/*if(rowSetChaAll.next()){
							if(rowSetChaAll.getString("CFPeriod")!=null&&rowSetChaAll.getBigDecimal("CFDistributionSum")!=null){
								chaOldAllMap.put(rowSetChaAll.getString("CFPeriod"), rowSetChaAll.getBigDecimal("CFDistributionSum"));
							}
						}*/
						String intSql = "SELECT sum(CFDistributionSum) sumIncome from CT_BIL_IncomeDistributionEntry where FParentID = '"+disCollection.get(0).getId()+"' and CFIncomeType = 2 and CFPeriod <"+currPeriod;
						//String intSqlAll = "SELECT * from CT_BIL_IncomeDistributionEntry where FParentID = '"+disCollection.get(0).getId()+"' and CFIncomeType = 2 and CFPeriod <"+currPeriod;
						IRowSet rowSetInt = DbUtil.executeQuery(ctx, intSql);
						//IRowSet rowSetIntAll = DbUtil.executeQuery(ctx, intSqlAll);
						if(rowSetInt.next()){
							if(rowSetInt.getBigDecimal("sumIncome")!=null){
								oldInterest = rowSetInt.getBigDecimal("sumIncome"); 
							}
						}
					}
					if(disCollection.size()>0&&info.getExportDate()==null){
						/*if(rowSetIntAll.next()){
							if(rowSetIntAll.getString("CFPeriod")!=null&&rowSetIntAll.getBigDecimal("CFDistributionSum")!=null){
								intOldAllMap.put(rowSetIntAll.getString("CFPeriod"), rowSetIntAll.getBigDecimal("CFDistributionSum"));
							}
						}*/
						//如果存在则将未来的数据进行删除
						//IncomeDistributionFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(disCollection.get(0).getId()));
						String chaSqlDel = "delete from CT_BIL_IncomeDistributionEntry where FParentID = '"+disCollection.get(0).getId()+"' and CFPeriod>="+currPeriod;
						DbUtil.execute(ctx, chaSqlDel);
					}
					//如果合同的收入分布分录中存在数据，则收入分布汇总表单肯定也会存在数据，则去获取对应的数据
					IncomeSummaryCollection sumCollection = IncomeSummaryFactory.getLocalInstance(ctx).getIncomeSummaryCollection(" select *,bizNumber.*,entrys.* where bizNumber.number = '"+info.getNumber()+"'");
					for (int i = 0; i < sumCollection.size(); i++) {
						//将原收入分布中的调整金额数据拿出，后面会将数据放入新的收入分布调整金额中
						if(sumCollection.get(i).getIncomeType().equals(incomeType.CONSULTINGFEES)){
							oldAdjustAmountCon = sumCollection.get(i).getAdjustAmount();
							oldAdjustAmountCon = oldAdjustAmountCon == null?BigDecimal.ZERO:oldAdjustAmountCon;
							oldRemarkCon = sumCollection.get(i).getRemark() == null?"":sumCollection.get(i).getRemark().toString();
						}else if(sumCollection.get(i).getIncomeType().equals(incomeType.INTERESTINCOME)){
							oldAdjustAmountInt = sumCollection.get(i).getAdjustAmount();
							oldAdjustAmountInt = oldAdjustAmountInt == null?BigDecimal.ZERO:oldAdjustAmountInt;
							oldRemarkInt = sumCollection.get(i).getRemark() == null?"":sumCollection.get(i).getRemark().toString();
						}else if(sumCollection.get(i).getIncomeType().equals(incomeType.POUNDAGE)){
							oldAdjustAmountCha = sumCollection.get(i).getAdjustAmount();
							oldAdjustAmountCha = oldAdjustAmountCha == null?BigDecimal.ZERO:oldAdjustAmountCha;
							oldRemarkCha = sumCollection.get(i).getRemark() == null?"":sumCollection.get(i).getRemark().toString();
						}
						if(info.getExportDate()==null){
							IncomeSummaryFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(sumCollection.get(i).getId()));
						}
					}
					//int w= 1/0;
					//判断如果合同收入分布分录中是否存在数据
					if(calEntryCollection.size()>0&&info.getExportDate()==null){
						//如果存在则将数据进行删除
						FilterInfo filter = new FilterInfo();
						filter.getFilterItems().add(new FilterItemInfo("parent",info.getId(),CompareType.EQUALS));
						TenantContractRevCalEntryFactory.getLocalInstance(ctx).delete(filter);
					}
					String cashSqlXw = "";
					if(collection.get(0).isIsXW()){
						cashSqlXw = "select * from CT_BUS_TenantContractCashEntry where fparentid = '"+info.getId()+"' order by cfplandate";
						IRowSet rowSetXW = DbUtil.executeQuery(ctx, cashSqlXw);
						while (rowSetXW.next()) {
							if(rowSetXW.isFirst()){
								if(rowSetXW.first()&&rowSetXW.getDate("cfplanDate")!=null){
									startDate = rowSetXW.getDate("cfplanDate");
								}
							}
							
						}
					}
					String sqlSumAmount = "";
					String cashSql ="";
					//查询起租日当天的现金流量（不含保险费,不含留购价）  并进行汇总
					if(!"手工新增".equals(info.getSourceSys())){
						if(!collection.get(0).isIsXW()){
						sqlSumAmount = "SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
							+"SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
							+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
							+" left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
							+" where t1.fparentid = '"+info.getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and t1.cfplandate = t3.cfstartDate)t4  group by t4.cfplandate";
						//通过sql查询对应合同的现金流分录（不含保险费,不含留购价），并且按照计划日期排序并且对金额进行合并
						cashSql = " SELECT t4.cfplandate as plandate,sum(t4.sumamount) sumAmount FROM ("
							+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 FROM  CT_BUS_TenantContractCashEntry t1"
							+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
							+" left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
							+" where t1.fparentid = '"+info.getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and  t1.cfplandate <> t3.cfstartDate)t4 group by t4.cfplandate order by t4.cfplandate";
						}else{
							sqlSumAmount = "/*dialect*/SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
								+"SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
								+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
								+" left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
								+" where t1.fparentid = '"+info.getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and CONVERT(varchar(100), t1.cfplandate, 23) = '"+startDate+"')t4  group by t4.cfplandate";
							//通过sql查询对应合同的现金流分录（不含保险费,不含留购价），并且按照计划日期排序并且对金额进行合并
							cashSql = " /*dialect*/SELECT t4.cfplandate as plandate,sum(t4.sumamount) sumAmount FROM ("
								+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 FROM  CT_BUS_TenantContractCashEntry t1"
								+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
								+" left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
								+" where t1.fparentid = '"+info.getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and  CONVERT(varchar(100), t1.cfplandate, 23) <> '"+startDate+"')t4 group by t4.cfplandate order by t4.cfplandate";
						}
					}else{
						if(!collection.get(0).isIsXW()){
						relateTenCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number = '"+generalAsstActTypeCollection.get(0).getNumber()+"' and isLast = 1");
						//主合同与子合同现金流合并结果
						sqlSumAmount = "/*dialect*/select plandate,sum(sumAmount) as sumAmount from((SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
							+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
							+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
							+" left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
							+" where t1.fparentid = '"+info.getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and t1.cfplandate = t3.cfstartDate)t4  group by t4.cfplandate) union all"
							+" (SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
							+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
							+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
							+ " left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
							+" where t1.fparentid = '"+relateTenCollection.get(0).getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and t1.cfplandate  =  t3.cfstartDate)t4  group by t4.cfplandate)) t group by t.plandate";
						//通过sql查询对应合同的现金流分录（不含保险费,不含留购价），并且按照计划日期排序并且对金额进行合并
						cashSql = "/*dialect*/select plandate,sum(sumAmount) as sumAmount from((SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
							+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
							+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
							+" left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
							+" where t1.fparentid = '"+info.getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and t1.cfplandate <> t3.cfstartDate)t4  group by t4.cfplandate) union all"
							+" (SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
							+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
							+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
							+ " left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
							+" where t1.fparentid = '"+relateTenCollection.get(0).getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and t1.cfplandate  <>   t3.cfstartDate)t4  group by t4.cfplandate)) t group by t.plandate order by t.plandate";
						}else{
							relateTenCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number = '"+generalAsstActTypeCollection.get(0).getNumber()+"' and isLast = 1");
							//主合同与子合同现金流合并结果
							sqlSumAmount = "select plandate,sum(sumAmount) as sumAmount from((SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
								+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
								+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
								+" left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
								+" where t1.fparentid = '"+info.getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and t1.cfplandate = t3.cfstartDate)t4  group by t4.cfplandate) union all"
								+" (SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
								+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
								+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
								+ " left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
								+" where t1.fparentid = '"+relateTenCollection.get(0).getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and CONVERT(varchar(100), t1.cfplandate, 23)  =  '"+startDate+"')t4  group by t4.cfplandate)) t group by t.plandate";
							//通过sql查询对应合同的现金流分录（不含保险费,不含留购价），并且按照计划日期排序并且对金额进行合并
							cashSql = "select plandate,sum(sumAmount) as sumAmount from((SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
								+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
								+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
								+" left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
								+" where t1.fparentid = '"+info.getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and t1.cfplandate <> t3.cfstartDate)t4  group by t4.cfplandate) union all"
								+" (SELECT t4.cfplandate as plandate,sum(t4.sumamount) as sumAmount FROM ("
								+" SELECT t1.cfplandate,t1.cfamount as sumamount,t2.Fnumber,t2.fname_l2 ,t3.cfstartDate FROM  CT_BUS_TenantContractCashEntry t1"
								+" left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
								+ " left join CT_BUS_TenantContract t3 on t3.fid =  t1.fparentid"
								+" where t1.fparentid = '"+relateTenCollection.get(0).getId()+"' and t2.fnumber <> 'KXLX_6' and t2.fnumber <> 'KXLX_7' and t2.fnumber <> 'KXLX_10' and CONVERT(varchar(100), t1.cfplandate, 23)   '"+startDate+"')t4  group by t4.cfplandate)) t group by t.plandate order by t.plandate";
						}
					}
					IRowSet rowSet = DbUtil.executeQuery(ctx, cashSql);
					IRowSet rowSetSum = DbUtil.executeQuery(ctx, sqlSumAmount);
					if(rowSet.size()<=0){
						System.out.println("------业务编号为："+info.getNumber()+"合同的现金流数据不存在------");
						throw new Exception("业务编号为："+info.getNumber()+"合同的现金流数据不存在");
					}
					while (rowSet.next()) {
						//从合同起租日开始对日期进行拆分
						if(info.getStartDate()!=null){
							if(relateTenCollection!=null&&relateTenCollection.size()>0){
								if(relateTenCollection.get(0).getStartDate()==null){
									throw new  EASBizException(new NumericExceptionSubItem("","-------合同："+info.getNumber()+"收入分布测算失败，失败原因：关联主合同起租日为空-------"));
								}
								
								//小微合同收入分布计算起始日期为现金流里面的最早的日期
								if(!collection.get(0).isIsXW()){
									startDate = relateTenCollection.get(0).getStartDate();
								}
							}else{
								//小微合同收入分布计算起始日期为现金流里面的最早的日期
								if(!collection.get(0).isIsXW()){
									startDate = info.getStartDate();
								}
							}
						}else{
							System.out.println("-------合同："+info.getNumber()+"收入分布测算失败，失败原因：起租日为空-------");
							throw new  EASBizException(new NumericExceptionSubItem("","-------合同："+info.getNumber()+"收入分布测算失败，失败原因：起租日为空-------"));
						}
						//判断当前是否是最后一条数据，并且将最后一条数据的计划日期设置为结束日期方便后续对日期按照天进行拆分
						if(rowSet.isLast()){
							endDate = rowSet.getDate("planDate");
						}
						//将对应的日期与金额放入map集中，方便后续逻辑使用，其中不包含起租日产生的费用，起租日的的费用单独放入map集合
						map.put(rowSet.getDate("planDate"), rowSet.getBigDecimal("sumAmount"));
					}
					String lastDate = "";
					if(endDate!=null){
						lastDate = simpleDateFormat.format(endDate);
					}else{
						System.out.println("-------合同："+info.getNumber()+"收入分布测算失败，失败原因：到期日为空------");
						throw new  EASBizException(new NumericExceptionSubItem("","-------合同："+info.getNumber()+"收入分布测算失败，失败原因：未获取到到期日------"));
						
					}
					//此处用来获取起租日产生的现金流量
					if(rowSetSum.next()){
						map.put(rowSetSum.getDate("plandate"), rowSetSum.getBigDecimal("sumAmount"));
					}else{
						System.out.println("-------合同："+info.getNumber()+"起租日当天无现金流量产生，计算失败-----------");
						throw new EASBizException(new NumericExceptionSubItem("","起租日当日无现金流量产生，收入分布测算失败"));
					}
					//查找历史的收入分布日测算表
					SelectorItemCollection selectorCol = new SelectorItemCollection();
					selectorCol.add(new SelectorItemInfo("lastUpdateTime"));
					selectorCol.add(new SelectorItemInfo("lastUpdateUser"));
					selectorCol.add(new SelectorItemInfo("description"));
					selectorCol.add(new SelectorItemInfo("isLast"));
					IncomeCalculateCollection incomeCalculateCollection = IncomeCalculateFactory.getLocalInstance(ctx).getIncomeCalculateCollection("where number = '"+info.getNumber()+"' and description is  null and isLast = 1");
					for (int i = 0; i <incomeCalculateCollection.size(); i++) {
						isNotFirst = false;
						//通过合同编号查找对应的收入分布测算，查找出来之后对之前的收入分布进行进行版本化处理
						IncomeCalculateInfo  calculateInfo = incomeCalculateCollection.get(i);
						Date date = new Date();
						calculateInfo.setLastUpdateTime(new Timestamp(date.getTime()));
						calculateInfo.setLastUpdateUser(ContextUtil.getCurrentUserInfo(ctx));
						//在之前的收入分布测算中描述字段塞入时间，精确到毫秒
						calculateInfo.setDescription(String.valueOf(date.getTime()));
						//将最新版本标识为设为false
						calculateInfo.setIsLast(false);
						IncomeCalculateFactory.getLocalInstance(ctx).updatePartial(calculateInfo, selectorCol);
					}		
					//新建一个type为汇总类型的收入测算分布对象
					IncomeCalculateInfo calInfoCol= new IncomeCalculateInfo();
					calInfoCol.setType("collect");
					calInfoCol.setTypeName("利息+咨询费+手续费");
					calInfoCol.setIsLast(true);
					//新建一个type为不含咨询费类型的收入测算分布对象
					IncomeCalculateInfo calInfoCon= new IncomeCalculateInfo();
					calInfoCon.setType("noConsult");
					calInfoCon.setTypeName("利息+手续费");
					calInfoCon.setIsLast(true);
					//新建一个type为不含手续费类型的收入测算分布对象
					IncomeCalculateInfo calInfoCha= new IncomeCalculateInfo();
					calInfoCha.setType("noCharge");
					calInfoCha.setTypeName("利息+咨询费");
					calInfoCha.setIsLast(true);
					//新建一个type为纯利息类型的收入测算分布对象
					IncomeCalculateInfo calInfoInt= new IncomeCalculateInfo();
					calInfoInt.setType("interest");
					calInfoInt.setTypeName("利息");
					calInfoInt.setIsLast(true);
					
					calInfoCol.setNumber(info.getNumber());
					calInfoCol.setVersion(info.getVersion()==null?"":info.getVersion().toString());
					calInfoCon.setNumber(info.getNumber());
					calInfoCon.setVersion(info.getVersion()==null?"":info.getVersion().toString());
					calInfoCha.setNumber(info.getNumber());
					calInfoCha.setVersion(info.getVersion()==null?"":info.getVersion().toString());
					calInfoInt.setNumber(info.getNumber());
					calInfoInt.setVersion(info.getVersion()==null?"":info.getVersion().toString());
					
					//获取汇总收入分布测算的分录，方便后面进行数据填充
					IncomeCalculateEntryCollection collectionCol = new IncomeCalculateEntryCollection();
					//获取不含咨询费收入分布测算的分录，方便后面进行数据填充
					IncomeCalculateEntryCollection collectionCon = new IncomeCalculateEntryCollection();
					//获取不含手续费收入分布测算的分录，方便后面进行数据填充
					IncomeCalculateEntryCollection collectionCha = new IncomeCalculateEntryCollection();
					//获取纯利息收入分布测算的分录，方便后面进行数据填充
					IncomeCalculateEntryCollection collectionInt = new IncomeCalculateEntryCollection();
					//调取时间拆分的方法，按照起始日期，结束日期按天进行拆分
					List<Date> timeList = dateSplit(startDate, endDate);
					//汇总数据计算IRR数据集合
					List<Double> flowInArrCol = new ArrayList<Double>();
					//不含咨询费数据计算IRR数据集合
					List<Double> flowInArrCon = new ArrayList<Double>();
					//不含手续费数据计算IRR数据集合
					List<Double> flowInArrCha = new ArrayList<Double>();
					//纯利息数据计算IRR数据集合
					List<Double> flowInArrInt = new ArrayList<Double>();
					//合同中含税利息收入值
					BigDecimal intTaxIncome = new BigDecimal(0.00);
					//合同中含税手续费收入
					BigDecimal chaTaxIncome = new BigDecimal(0.00);
					//合同中含税咨询费收入
					BigDecimal conTaxIncome = new BigDecimal(0.00);
					if(info.getProject()!=null&&"手工新增".equals(info.getSourceSys())){	
						relateTenCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number = '"+generalAsstActTypeCollection.get(0).getNumber()+"' and isLast = 1");
					}
					//循环将拆分好的时间填充进收入分布测算表的分录中
					for (int i = 0; i < timeList.size(); i++) {
						if(i!=0){
							new Date(timeList.get(i - 1).getTime()
									- (24 * 60 * 60 * 1000));
						}
						//新建一个汇总的收入测算的分录对象
						IncomeCalculateEntryInfo entryCol = new IncomeCalculateEntryInfo();
						entryCol.setId(BOSUuid.create("A458C8DC"));
						//新建一个不含咨询费的收入测算的分录对象
						IncomeCalculateEntryInfo entryCon = new IncomeCalculateEntryInfo();
						entryCon.setId(BOSUuid.create("A458C8DC"));
						//新建一个不含手续费的收入测算的分录对象
						IncomeCalculateEntryInfo entryCha = new IncomeCalculateEntryInfo();
						entryCha.setId(BOSUuid.create("A458C8DC"));
						//新建一个纯利息的收入测算的分录对象
						IncomeCalculateEntryInfo entryInt = new IncomeCalculateEntryInfo();
						entryInt.setId(BOSUuid.create("A458C8DC"));
						//将日期填充进入日期字段
						entryCol.setDate(timeList.get(i));
						entryCon.setDate(timeList.get(i));
						entryCha.setDate(timeList.get(i));
						entryInt.setDate(timeList.get(i));
						//判断拆分后的日期在map中是否存在，存在的话将对应金额放入现金流字段
						if(map.containsKey(timeList.get(i))){
							Object object = map.get(timeList.get(i));
							if(object==null){
								throw new Exception("计划日期为："+timeList.get(i)+"对应的金额不存在");
							}
							BigDecimal cashFlowCon = new BigDecimal(0.00);
							BigDecimal cashFlowCha = new BigDecimal(0.00);
							BigDecimal cashFlowInt = new BigDecimal(0.00);
							SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
							if(dateFormat.format(timeList.get(i)).equals(dateFormat.format(startDate))){
								BigDecimal count =  (BigDecimal) map.get(timeList.get(i));
								//不含咨询费(计算手工子合同收入分布时：判断是否存在主合同，存在则用主合同的数据进行计算)
								if(relateTenCollection!=null&&relateTenCollection.size()>0){
									if(relateTenCollection.get(0).getConsult()!=null){	
										cashFlowCon = count.subtract(relateTenCollection.get(0).getConsult());
										conTaxIncome = info.getConsult()==null?BigDecimal.ZERO:info.getConsult().add(relateTenCollection.get(0).getConsult());
									}else{
										cashFlowCon = count.subtract(BigDecimal.ZERO);
										conTaxIncome =BigDecimal.ZERO;
									}
								}else{
									if(info.getConsult()!=null){	
										cashFlowCon = count.subtract(info.getConsult());
										conTaxIncome = info.getConsult();
									}else{
										cashFlowCon = count.subtract(BigDecimal.ZERO);
										conTaxIncome =BigDecimal.ZERO;
									}
								}
								entryCon.setCashFlow(cashFlowCon);
								entryCon.setAmortizedCost(BigDecimal.ZERO.subtract(cashFlowCon));
								flowInArrCon.add(cashFlowCon.doubleValue());
								//不含手续费(计算手工子合同收入分布时：判断是否存在主合同，存在则用主合同的数据进行计算)
								if(relateTenCollection!=null&&relateTenCollection.size()>0){
									if(relateTenCollection.get(0).getCharge()!=null){
										cashFlowCha = count.subtract(relateTenCollection.get(0).getCharge());
										chaTaxIncome = info.getCharge()==null?BigDecimal.ZERO:info.getCharge().add(relateTenCollection.get(0).getCharge());
									}else{
										cashFlowCha = count.subtract(BigDecimal.ZERO);
										chaTaxIncome = BigDecimal.ZERO;
									}
								}else{
									if(info.getCharge()!=null){
										cashFlowCha = count.subtract(info.getCharge());
										chaTaxIncome = info.getCharge();
									}else{
										cashFlowCha = count.subtract(BigDecimal.ZERO);
										chaTaxIncome = BigDecimal.ZERO;
									}
								}
								entryCha.setCashFlow(cashFlowCha);
								entryCha.setAmortizedCost(BigDecimal.ZERO.subtract(cashFlowCha));
								flowInArrCha.add(cashFlowCha.doubleValue());
								//纯利息(计算手工子合同收入分布时：判断是否存在主合同，存在则用主合同的数据进行计算)
								if(relateTenCollection!=null&&relateTenCollection.size()>0){
									intTaxIncome = info.getTotalInterest()==null?BigDecimal.ZERO:info.getTotalInterest().add(relateTenCollection.get(0).getTotalInterest()==null?BigDecimal.ZERO:relateTenCollection.get(0).getTotalInterest());
									if(relateTenCollection.get(0).getConsult()!=null&&relateTenCollection.get(0).getCharge()!=null){
										cashFlowInt = (count.subtract(relateTenCollection.get(0).getConsult())).subtract(relateTenCollection.get(0).getCharge());
									}else if(relateTenCollection.get(0).getConsult()!=null&&relateTenCollection.get(0).getCharge()==null){
										cashFlowInt = (count.subtract(relateTenCollection.get(0).getConsult())).subtract(BigDecimal.ZERO);
									}else if(relateTenCollection.get(0).getConsult()==null&&relateTenCollection.get(0).getCharge()!=null){
										cashFlowInt = (count.subtract(BigDecimal.ZERO)).subtract(relateTenCollection.get(0).getCharge());
									}else{
										cashFlowInt = (count.subtract(BigDecimal.ZERO)).subtract(BigDecimal.ZERO);
									}
								}else{
									intTaxIncome = info.getTotalInterest()==null?BigDecimal.ZERO:info.getTotalInterest();
									if(info.getConsult()!=null&&info.getCharge()!=null){
										cashFlowInt = (count.subtract(info.getConsult())).subtract(info.getCharge());
									}else if(info.getConsult()!=null&&info.getCharge()==null){
										cashFlowInt = (count.subtract(info.getConsult())).subtract(BigDecimal.ZERO);
									}else if(info.getConsult()==null&&info.getCharge()!=null){
										cashFlowInt = (count.subtract(BigDecimal.ZERO)).subtract(info.getCharge());
									}else{
										cashFlowInt = (count.subtract(BigDecimal.ZERO)).subtract(BigDecimal.ZERO);
									}
								}
								entryInt.setCashFlow(cashFlowInt);
								entryInt.setAmortizedCost(BigDecimal.ZERO.subtract(cashFlowInt));
								flowInArrInt.add(cashFlowInt.doubleValue());
								//汇总
								entryCol.setCashFlow(count);
								entryCol.setAmortizedCost(BigDecimal.ZERO.subtract(count));
								flowInArrCol.add(count.doubleValue());
							}else{
								entryCol.setCashFlow((BigDecimal) map.get(timeList.get(i)));
								flowInArrCol.add(((BigDecimal) map.get(timeList.get(i))).doubleValue());
								entryCon.setCashFlow((BigDecimal) map.get(timeList.get(i)));
								flowInArrCon.add(((BigDecimal) map.get(timeList.get(i))).doubleValue());
								entryCha.setCashFlow((BigDecimal) map.get(timeList.get(i)));
								flowInArrCha.add(((BigDecimal) map.get(timeList.get(i))).doubleValue());
								entryInt.setCashFlow((BigDecimal) map.get(timeList.get(i)));
								flowInArrInt.add(((BigDecimal) map.get(timeList.get(i))).doubleValue());
							}
						}else{
							//如果map集合中不存在对应日期，则将这一天的现金流置为零，并将对应数据放入几何中。
							entryCol.setCashFlow(BigDecimal.ZERO);
							flowInArrCol.add(Double.valueOf("0.00"));
							entryCon.setCashFlow(BigDecimal.ZERO);
							flowInArrCon.add(Double.valueOf("0.00"));
							entryCha.setCashFlow(BigDecimal.ZERO);
							flowInArrCha.add(Double.valueOf("0.00"));
							entryInt.setCashFlow(BigDecimal.ZERO);
							flowInArrInt.add(Double.valueOf("0.00"));
						}
						//将拆分后的时间格式化为“YYYYMM”格式，填充进入月份字段，方便后面按月统计收入分布时，使用。
						entryCol.setMonth(simpleDateFormat.format(timeList.get(i)));
						entryCon.setMonth(simpleDateFormat.format(timeList.get(i)));
						entryCha.setMonth(simpleDateFormat.format(timeList.get(i)));
						entryInt.setMonth(simpleDateFormat.format(timeList.get(i)));
						/*if(i==0){
						//判断如果为第一期收入，则用“0”减去对应的现金流，放入摊余成本字段
						entryCol.setAmortizedCost(BigDecimal.ZERO.subtract((BigDecimal) map.get(timeList.get(i))));
						entryCon.setAmortizedCost((BigDecimal.ZERO.subtract((BigDecimal) map.get(timeList.get(i)))).subtract(info.getConsult()));
						entryCha.setAmortizedCost((BigDecimal.ZERO.subtract((BigDecimal) map.get(timeList.get(i)))).subtract(info.getCharge()));
						entryInt.setAmortizedCost((BigDecimal.ZERO.subtract((BigDecimal) map.get(timeList.get(i)))).subtract(info.getCharge().add(info.getConsult())));
					}*/
						//将分录对象填充进入，分录的对象集合中
						collectionCol.add(entryCol);
						collectionCon.add(entryCon);
						collectionCha.add(entryCha);
						collectionInt.add(entryInt);
					}
					IObjectPK  objectPKCol = null;
					IObjectPK  objectPKCon = null;
					IObjectPK  objectPKCha = null;
					IObjectPK  objectPKInt = null;
					IncomeCalculateEntryCollection entryCollectionCol = new IncomeCalculateEntryCollection();
					IncomeCalculateEntryCollection entryCollectionCon = new IncomeCalculateEntryCollection();
					IncomeCalculateEntryCollection entryCollectionCha = new IncomeCalculateEntryCollection();
					IncomeCalculateEntryCollection entryCollectionInt = new IncomeCalculateEntryCollection();
					collectionCol.sort("date");
					collectionCon.sort("date");
					collectionCha.sort("date");
					collectionInt.sort("date");
					calInfoCol.getEntrys().addCollection(collectionCol);
					calInfoCon.getEntrys().addCollection(collectionCon);
					calInfoCha.getEntrys().addCollection(collectionCha);
					calInfoInt.getEntrys().addCollection(collectionInt);
					//根据ID获取对应的收入分布分录对象集合
					//entryCollectionCol = IncomeCalculateEntryFactory.getLocalInstance(ctx).getIncomeCalculateEntryCollection("where parent = '"+objectPKCol.toString()+"' order by date");
					//entryCollectionCon = IncomeCalculateEntryFactory.getLocalInstance(ctx).getIncomeCalculateEntryCollection("where parent = '"+objectPKCon.toString()+"' order by date");
					//entryCollectionCha = IncomeCalculateEntryFactory.getLocalInstance(ctx).getIncomeCalculateEntryCollection("where parent = '"+objectPKCha.toString()+"' order by date");
					//entryCollectionInt = IncomeCalculateEntryFactory.getLocalInstance(ctx).getIncomeCalculateEntryCollection("where parent = '"+objectPKInt.toString()+"' order by date");
					entryCollectionCol = calInfoCol.getEntrys();
					entryCollectionCon = calInfoCon.getEntrys();
					entryCollectionCha = calInfoCha.getEntrys();
					entryCollectionInt = calInfoInt.getEntrys();
					//用之前的每天对应的现金流数据对IRR进行测算
					double IRRCol = getIrr(flowInArrCol)*365;
					double IRRCon = getIrr(flowInArrCon)*365;
					double IRRCha = getIrr(flowInArrCha)*365;
					double IRRInt = getIrr(flowInArrInt)*365;
					BigDecimal bigIRRCol = BigDecimal.valueOf(IRRCol);
					BigDecimal bigIRRCon = BigDecimal.valueOf(IRRCon);
					BigDecimal bigIRRCha = BigDecimal.valueOf(IRRCha);
					BigDecimal bigIRRInt = BigDecimal.valueOf(IRRInt);
					//用算好的IRR除去365计算出平均的IRR值
					BigDecimal avgIRRCol =  bigIRRCol.divide(new BigDecimal(365),8,BigDecimal.ROUND_HALF_EVEN);
					BigDecimal avgIRRCon =  bigIRRCon.divide(new BigDecimal(365),8,BigDecimal.ROUND_HALF_EVEN);
					BigDecimal avgIRRCha =  bigIRRCha.divide(new BigDecimal(365),8,BigDecimal.ROUND_HALF_EVEN);
					BigDecimal avgIRRInt =  bigIRRInt.divide(new BigDecimal(365),8,BigDecimal.ROUND_HALF_EVEN);
					//new一个金额字段，后面对每天的应收利息进行总和，方便在最后一期时计算使用
					BigDecimal recInterestSUMCol = new BigDecimal(0.00);
					BigDecimal recInterestSUMCon = new BigDecimal(0.00);
					BigDecimal recInterestSUMCha = new BigDecimal(0.00);
					BigDecimal recInterestSUMInt = new BigDecimal(0.00);
					for (int i = 0; i < entryCollectionCol.size(); i++) {
						//收入分布测算表，第一行数据不进行计算，从第二天开始计算利息，本金
						if (i>0&&i!=entryCollectionCol.size()-1) {
							//每天应收利息 = 前一天的摊余成本*平均的IRR值（四舍五入保留两位小数）
							BigDecimal recInterestCol = entryCollectionCol.get(i-1).getAmortizedCost().multiply(avgIRRCol).setScale(2,BigDecimal.ROUND_HALF_EVEN);
							BigDecimal recInterestCon = entryCollectionCon.get(i-1).getAmortizedCost().multiply(avgIRRCon).setScale(2,BigDecimal.ROUND_HALF_EVEN);
							BigDecimal recInterestCha = entryCollectionCha.get(i-1).getAmortizedCost().multiply(avgIRRCha).setScale(2,BigDecimal.ROUND_HALF_EVEN);
							BigDecimal recInterestInt = entryCollectionInt.get(i-1).getAmortizedCost().multiply(avgIRRInt).setScale(2,BigDecimal.ROUND_HALF_EVEN);
							//将计算出来的每天的应收利息进行总和
							recInterestSUMCol = recInterestSUMCol.add(recInterestCol);
							recInterestSUMCon = recInterestSUMCon.add(recInterestCon);
							recInterestSUMCha = recInterestSUMCha.add(recInterestCha);
							recInterestSUMInt = recInterestSUMInt.add(recInterestInt);
							//将利息金额数据放入对应字段
							entryCollectionCol.get(i).setRecInterest(recInterestCol);
							entryCollectionCon.get(i).setRecInterest(recInterestCon);
							entryCollectionCha.get(i).setRecInterest(recInterestCha);
							entryCollectionInt.get(i).setRecInterest(recInterestInt);
							//本金金额 = 当天的现金流-当天应收利息
							BigDecimal principalCol = entryCollectionCol.get(i).getCashFlow().subtract(recInterestCol);
							BigDecimal principalCon = entryCollectionCon.get(i).getCashFlow().subtract(recInterestCon);
							BigDecimal principalCha = entryCollectionCha.get(i).getCashFlow().subtract(recInterestCha);
							BigDecimal principalInt = entryCollectionInt.get(i).getCashFlow().subtract(recInterestInt);
							//将本金放入对应字段
							entryCollectionCol.get(i).setPrincipal(principalCol);
							entryCollectionCon.get(i).setPrincipal(principalCon);
							entryCollectionCha.get(i).setPrincipal(principalCha);
							entryCollectionInt.get(i).setPrincipal(principalInt);
							//当天摊余成本 = 前一天的摊余成本-当天的本金
							entryCollectionCol.get(i).setAmortizedCost(entryCollectionCol.get(i-1).getAmortizedCost().subtract(principalCol));
							entryCollectionCon.get(i).setAmortizedCost(entryCollectionCon.get(i-1).getAmortizedCost().subtract(principalCon));
							entryCollectionCha.get(i).setAmortizedCost(entryCollectionCha.get(i-1).getAmortizedCost().subtract(principalCha));
							entryCollectionInt.get(i).setAmortizedCost(entryCollectionInt.get(i-1).getAmortizedCost().subtract(principalInt));
							//判断是否是收入分布的最后一期
						}else if(i == entryCollectionCol.size()-1){
							//最后一期将摊余成本置为零
							entryCollectionCol.get(i).setAmortizedCost(new BigDecimal(0.00));
							entryCollectionCon.get(i).setAmortizedCost(new BigDecimal(0.00));
							entryCollectionCha.get(i).setAmortizedCost(new BigDecimal(0.00));
							entryCollectionInt.get(i).setAmortizedCost(new BigDecimal(0.00));
							//最后应收利息 = 前一天的摊余成本*平均的IRR值（四舍五入保留两位小数）
							BigDecimal recInterestCol = entryCollectionCol.get(i-1).getAmortizedCost().multiply(avgIRRCol).setScale(2,BigDecimal.ROUND_HALF_EVEN);
							BigDecimal recInterestCon = entryCollectionCon.get(i-1).getAmortizedCost().multiply(avgIRRCon).setScale(2,BigDecimal.ROUND_HALF_EVEN);
							BigDecimal recInterestCha = entryCollectionCha.get(i-1).getAmortizedCost().multiply(avgIRRCha).setScale(2,BigDecimal.ROUND_HALF_EVEN);
							BigDecimal recInterestInt = entryCollectionInt.get(i-1).getAmortizedCost().multiply(avgIRRInt).setScale(2,BigDecimal.ROUND_HALF_EVEN);
							//将计算出来的每天的应收利息进行总和
							recInterestSUMCol = recInterestSUMCol.add(recInterestCol);
							recInterestSUMCon = recInterestSUMCon.add(recInterestCon);
							recInterestSUMCha = recInterestSUMCha.add(recInterestCha);
							recInterestSUMInt = recInterestSUMInt.add(recInterestInt);
							//最后一期用合同中各个款项的收入金额-计算得出的各个款项的收入金额，计算得出差异放入第二期收入中
							entryCollectionCol.get(1).setRecInterest(entryCollectionCol.get(1).getRecInterest().add(conTaxIncome.add(chaTaxIncome).add(intTaxIncome).subtract(recInterestSUMCol)));
							entryCollectionCon.get(1).setRecInterest(entryCollectionCon.get(1).getRecInterest().add(intTaxIncome.add(chaTaxIncome).subtract(recInterestSUMCon)));
							entryCollectionCha.get(1).setRecInterest(entryCollectionCha.get(1).getRecInterest().add(intTaxIncome.add(conTaxIncome).subtract(recInterestSUMCha)));
							entryCollectionInt.get(1).setRecInterest(entryCollectionInt.get(1).getRecInterest().add(intTaxIncome.subtract(recInterestSUMInt)));
							//将利息金额数据放入对应字段
							entryCollectionCol.get(i).setRecInterest(recInterestCol);
							entryCollectionCon.get(i).setRecInterest(recInterestCon);
							entryCollectionCha.get(i).setRecInterest(recInterestCha);
							entryCollectionInt.get(i).setRecInterest(recInterestInt);
							//本金金额 = 当天的现金流-当天应收利息
							BigDecimal principalCol = entryCollectionCol.get(i).getCashFlow().subtract(recInterestCol);
							BigDecimal principalCon = entryCollectionCon.get(i).getCashFlow().subtract(recInterestCon);
							BigDecimal principalCha = entryCollectionCha.get(i).getCashFlow().subtract(recInterestCha);
							BigDecimal principalInt = entryCollectionInt.get(i).getCashFlow().subtract(recInterestInt);
							//将本金放入对应字段
							entryCollectionCol.get(i).setPrincipal(principalCol);
							entryCollectionCon.get(i).setPrincipal(principalCon);
							entryCollectionCha.get(i).setPrincipal(principalCha);
							entryCollectionInt.get(i).setPrincipal(principalInt);

						}
						/*SelectorItemCollection sc = new SelectorItemCollection();
					    sc.add(new SelectorItemInfo("principal"));
					    sc.add(new SelectorItemInfo("recInterest"));
					    sc.add(new SelectorItemInfo("amortizedCost"));
						//将计算好的数据更新至数据库中
						IncomeCalculateEntryFactory.getLocalInstance(ctx).updatePartial(entryCollectionCol.get(i), sc);
						IncomeCalculateEntryFactory.getLocalInstance(ctx).updatePartial(entryCollectionCon.get(i),sc);
						IncomeCalculateEntryFactory.getLocalInstance(ctx).updatePartial(entryCollectionCha.get(i),sc);
						IncomeCalculateEntryFactory.getLocalInstance(ctx).updatePartial(entryCollectionInt.get(i),sc);*/
					}
					//将新建的收入分布测算对象进行保存，并获取对应的ID
					objectPKCol=  IncomeCalculateFactory.getLocalInstance(ctx).addnew(calInfoCol);
					objectPKCon=  IncomeCalculateFactory.getLocalInstance(ctx).addnew(calInfoCon);
					objectPKCha=  IncomeCalculateFactory.getLocalInstance(ctx).addnew(calInfoCha);
					objectPKInt=  IncomeCalculateFactory.getLocalInstance(ctx).addnew(calInfoInt);
					System.out.println("-----收入分布日测算完成-----");
					incomeCountMonth(currPeriod,info,objectPKCol.toString(),objectPKCon.toString(),objectPKCha.toString(),objectPKInt.toString(),ctx,oldAdjustAmountCon,oldAdjustAmountCha,oldAdjustAmountInt,lastDate,
							generalAsstActTypeCollection,oldConsult,oldCharge,oldInterest,isNotFirst,oldRemarkCon,oldRemarkCha,oldRemarkInt);
					long endTime = System.currentTimeMillis(); // 获取结束时间
					System.out.println("合同编号为："+info.getNumber()+"的收入分布测算完成，共耗时"+(endTime-startTime)/1000+"秒");
				}else{
					System.out.println("合同编号为："+info.getNumber()+"的收入分布未进行测算，因为合同状态为："+info.getStatus().toString());
				}
			}else{
				System.out.println("---------手动修改收入分布，不对收入分布进行重新计算------------------");
			}
		} catch (Exception e) {
			e.printStackTrace(print);
			System.out.println("合同编号为："+info.getNumber()+"的收入分布测算失败，失败原因为："+result.toString());
			e.printStackTrace();
			throw new EASBizException( new NumericExceptionSubItem("","收入分布测算失败，失败原因："+result.toString()));
		}finally{
			result.close();
			print.close();
		}
	}
	/**
	 * 通过日测算表对收入分布进行按月汇总，并计算每月的不含税收入
	 * @param currPeriod 期间
	 * @param info 合同数据
	 * @param objectPKCol 日测算汇总（咨询费+手续费+利息）数据ID
	 * @param objectPKCon 日测算不含咨询费（手续费+利息）数据ID
	 * @param objectPKCha 日测算不含手续费（咨询费+利息）数据ID
	 * @param objectPKInt 日测算纯利息（利息收入）数据ID
	 * @param ctx 上下文参数
	 * @param oldAdjustAmountCon 原咨询费收入汇总中的调整金额
	 * @param oldAdjustAmountCha 原手续费收入汇总中的调整金额
	 * @param oldAdjustAmountInt 原利息收入汇总中的调整金额
	 * @param lastDate 合同结束日期
	 * @param generalAsstActTypeCollection 合同关联自定义核算项目，相当于主合同（手工合同时用到）
	 * @param isNotFirst 是否第一次计算收入分布（小微合同用）
	 * @param conOldAllMap 当期之前所有的咨询费收入集合
	 * @param chaOldAllMap 当期之前所有的手续费收入集合
	 * @param intOldAllMap 当期之前所有的利息收入集合
	 * @param oldRemarkCon 原咨询费收入汇总中的备注
	 * @param oldRemarkCha 原手续费收入汇总中的备注
	 * @param oldRemarkInt 原利息收入汇总中的备注
	 * @throws Exception
	 */
	public static synchronized  void incomeCountMonth(int currPeriod,TenantContractInfo info, String objectPKCol,String objectPKCon,
			String objectPKCha,String objectPKInt,Context ctx,BigDecimal oldAdjustAmountCon,
			BigDecimal oldAdjustAmountCha,BigDecimal oldAdjustAmountInt,String lastDate,GeneralAsstActTypeCollection generalAsstActTypeCollection,
			BigDecimal oldConsult,BigDecimal oldCharge,BigDecimal oldInterest,Boolean isNotFirst,String oldRemarkCon,String oldRemarkCha,String oldRemarkInt) throws Exception{
		try {
			TenantContractCollection  TenContcollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,CU.* where id = '"+info.getId()+"'");
			TenantContractCollection relateTenCollection = null;
			//通过关联合同号查找主合同的数据
			if(info.getProject()!=null&&"手工新增".equals(info.getSourceSys())){
				relateTenCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where number = '"+generalAsstActTypeCollection.get(0).getNumber()+"' and isLast = 1");
			}
			BigDecimal colDecimal = new BigDecimal(0.00);
			BigDecimal noConDecimal = new BigDecimal(0.00);
			BigDecimal noChaDecimal = new BigDecimal(0.00);
			//通过sql查找汇总收入测算表，并按照月份对应收利息进行统计
			String sql = "select sum(CFRecInterest) as sumAmount from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPKCol+"'";
			IRowSet ColAmount = DbUtil.executeQuery(ctx, sql);
			if(ColAmount.next()){
				if(ColAmount.getBigDecimal("sumAmount")!=null){
					colDecimal = ColAmount.getBigDecimal("sumAmount");	
				}
			}
			//通过sql查找不含咨询费收入测算表，并按照月份对应收利息进行统计
			sql = "select sum(CFRecInterest) as sumAmount from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPKCon+"'";
			IRowSet noConAmount = DbUtil.executeQuery(ctx, sql);
			if(noConAmount.next()){
				if(noConAmount.getBigDecimal("sumAmount")!=null){					
					noConDecimal = noConAmount.getBigDecimal("sumAmount");
				}
			}
			//通过sql查找不含手续费收入测算表，并按照月份对应收利息进行统计
			sql = "select sum(CFRecInterest) as sumAmount from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPKCha+"'";
			IRowSet noChaAmount = DbUtil.executeQuery(ctx, sql);
			if(noChaAmount.next()){
				if(noChaAmount.getBigDecimal("sumAmount")!=null){
					noChaDecimal = noChaAmount.getBigDecimal("sumAmount");
				}
			}
			//通过sql查找纯利息收入测算表，并按照月份对应收利息进行统计
			sql = "select sum(CFRecInterest) as sumAmount,cfmonth from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPKInt+"' group by cfmonth order by cfmonth";
			IRowSet interestAmount = DbUtil.executeQuery(ctx, sql);
			//通过汇总的按月汇总数据-不含咨询费的按月汇总数据 = 咨询费的按月汇总收入（含税）
			sql = "select t2.sumamount-t1.sumamount  as amount,t1.cfmonth as cfmonth from"
				+" (select sum(CFRecInterest) as sumAmount,cfmonth from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPKCon+"' group by cfmonth ) t1"
				+" left join" 
				+" (select sum(CFRecInterest) as sumAmount,cfMonth from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPKCol+"' group by cfmonth ) t2 on t1.cfmonth = t2.cfmonth order by cfmonth";
			IRowSet ConMonth = DbUtil.executeQuery(ctx, sql);
			//通过汇总的按月汇总数据-不含手续费的按月汇总数据 = 手续费的按月汇总收入（含税）
			sql = "select t2.sumamount-t1.sumamount  as amount,t1.cfmonth as cfmonth from"
				+" (select sum(CFRecInterest) as sumAmount,cfmonth from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPKCha+"' group by cfmonth ) t1"
				+" left join" 
				+" (select sum(CFRecInterest) as sumAmount,cfMonth from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPKCol+"' group by cfmonth ) t2 on t1.cfmonth = t2.cfmonth order by cfmonth";
			IRowSet ChaMonth = DbUtil.executeQuery(ctx, sql);
			DistributionTaxInInfo infoCon = new DistributionTaxInInfo();
			if(relateTenCollection==null){
				//如果不存在主则去当前合同收付情况分录查找对应的咨询费的税率
				sql = "SELECT t1.cftaxRateStr as cftax FROM CT_BUS_TenantContractAssEntry t1"
					+" left join"
					+" CT_BAS_CostType t2 on t1.cfcostTypeId = t2.fid"
					+" where t2.fnumber = 'KXLX_9' and t1.fparentid = '"+info.getId()+"' and t1.CFTaxAmount>0";
			}else if(relateTenCollection!=null&&relateTenCollection.size()>0){
				//如果存在主则去主合同收付情况分录查找对应的咨询费的税率
				sql = "SELECT t1.cftaxRateStr as cftax FROM CT_BUS_TenantContractAssEntry t1"
					+" left join"
					+" CT_BAS_CostType t2 on t1.cfcostTypeId = t2.fid"
					+" where t2.fnumber = 'KXLX_9' and t1.fparentid = '"+relateTenCollection.get(0).getId()+"' and t1.CFTaxAmount>0";
			}
			IRowSet taxRateCon = DbUtil.executeQuery(ctx, sql);
			//通过sql查找收入分布测算表(通过收入测算表来判断第一次计算收入分布是否在起租日之后，如果是则将起租日之前的收入合计至第一次计算的那一期,小微处理逻辑)
			//日期格式话处理
			//SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM");
			//int firstCalculateTime = 0;
			/*if(TenContcollection.get(0).isIsXW()){
				sql = "select top 1 FCreateTime from  CT_BIL_IncomeCalculate where fnumber = '"+info.getNumber()+"' order by FCreateTime";
				IRowSet incomeCalculate = DbUtil.executeQuery(ctx, sql);
				if(!isNotFirst){
					while (incomeCalculate.next()) {
						if(incomeCalculate.getDate("FCreateTime")!=null){
							firstCalculateTime =Integer.valueOf(simpleDateFormat.format(incomeCalculate.getDate("FCreateTime")));
							String startDate = simpleDateFormat.format(info.getStartDate());
							if(firstCalculateTime>Integer.valueOf(startDate)){
								isNotFirst = true;
							}
						}
					}
				}else{
					firstCalculateTime = currPeriod;
				}
			}*/
			//计算得出咨询费应收利息（税前）
			BigDecimal consult = colDecimal.subtract(noConDecimal);
			BigDecimal consultNoTax = new BigDecimal(0.00);
			BigDecimal relateConsultNoTax  = new BigDecimal(0.00);//关联主合同税后咨询费（只在计算线下合同，并且存在关联主合同的时候使用）
			BigDecimal taxCon = new BigDecimal(0.00);
			infoCon.setSumAmount(consult);
			if(taxRateCon.next()){
				//计算得出咨询费应收利息（税后）
				if(taxRateCon.getBigDecimal("cftax")!=null){	
					taxCon = taxRateCon.getBigDecimal("cftax").divide(new BigDecimal(100));
				}
				//从合同中获取咨询费
				BigDecimal consuleFee = new BigDecimal(0.00);
				if(relateTenCollection==null){
					if(info.getConsult()!=null){
						consuleFee = info.getConsult();
						consultNoTax = consuleFee.divide(BigDecimal.ONE.add(taxCon),2,BigDecimal.ROUND_HALF_EVEN);
					}
				}else if(relateTenCollection!=null&&relateTenCollection.size()>0){
					if(relateTenCollection.get(0).getConsult()!=null&&info.getConsult()!=null){
						consuleFee = relateTenCollection.get(0).getConsult().add(info.getConsult());
						relateConsultNoTax = relateTenCollection.get(0).getConsult().divide(BigDecimal.ONE.add(taxCon),2,BigDecimal.ROUND_HALF_EVEN);
					}else if(relateTenCollection.get(0).getConsult()!=null&&info.getConsult()==null){
						consuleFee = relateTenCollection.get(0).getConsult();
						relateConsultNoTax = relateTenCollection.get(0).getConsult().divide(BigDecimal.ONE.add(taxCon),2,BigDecimal.ROUND_HALF_EVEN);
					}else if(relateTenCollection.get(0).getConsult()==null&&info.getConsult()!=null){
						consuleFee = info.getConsult();
					}
					consultNoTax = consuleFee.divide(BigDecimal.ONE.add(taxCon),2,BigDecimal.ROUND_HALF_EVEN);
				}
				infoCon.setSumAmountNoTax(consultNoTax);
			}
			infoCon.setIncomeType(incomeType.CONSULTINGFEES);
			infoCon.setBizNumber(info);
			infoCon.setIsLast(true);
			DistributionTaxInInfo infoCha = new DistributionTaxInInfo();
			if(relateTenCollection==null){
				//如果不存在主合同就去当前合同收付情况分录查找手续费对应的税率
				sql = "SELECT t1.cftaxRateStr as cftax FROM CT_BUS_TenantContractAssEntry t1"
					+" left join"
					+" CT_BAS_CostType t2 on t1.cfcostTypeId = t2.fid"
					+" where t2.fnumber = 'KXLX_3' and t1.fparentid = '"+info.getId()+"' and t1.CFTaxAmount>0";
			}else if(relateTenCollection!=null&&relateTenCollection.size()>0){
				//如果存在主合同就去主合同收付情况分录查找手续费对应的税率
				sql = "SELECT t1.cftaxRateStr as cftax FROM CT_BUS_TenantContractAssEntry t1"
					+" left join"
					+" CT_BAS_CostType t2 on t1.cfcostTypeId = t2.fid"
					+" where t2.fnumber = 'KXLX_3' and t1.fparentid = '"+relateTenCollection.get(0).getId()+"' and t1.CFTaxAmount>0";
			}
			IRowSet taxRateCha = DbUtil.executeQuery(ctx, sql);
			//计算得出手续费应收利息（税前）
			BigDecimal charge = colDecimal.subtract(noChaDecimal);
			BigDecimal chargeNoTax = new BigDecimal(0.00);
			BigDecimal relateChargeNoTax = new BigDecimal(0.00);//关联主合同税后手续费（只在计算线下合同，并且存在关联主合同的时候使用）
			infoCha.setSumAmount(charge);
			BigDecimal taxCha = new BigDecimal(0.00);
			if(taxRateCha.next()){
				//从合同获取手续费
				BigDecimal chargeFee = new BigDecimal(0.00);	
				if(taxRateCha.getBigDecimal("cftax")!=null){
					taxCha = taxRateCha.getBigDecimal("cftax").divide(new BigDecimal(100));
				}
				//计算得出手续费应收利息（税后）
				if(relateTenCollection==null){
					if(info.getCharge()!=null){
						chargeFee = info.getCharge();
						chargeNoTax = chargeFee.divide(BigDecimal.ONE.add(taxCha),2,BigDecimal.ROUND_HALF_EVEN);
					}
				}else if(relateTenCollection!=null&&relateTenCollection.size()>0){
					if(relateTenCollection.get(0).getCharge()!=null&&info.getCharge()!=null){
						chargeFee = relateTenCollection.get(0).getCharge().add(info.getCharge());
						relateChargeNoTax = relateTenCollection.get(0).getCharge().divide(BigDecimal.ONE.add(taxCha),2,BigDecimal.ROUND_HALF_EVEN);
					}else if(relateTenCollection.get(0).getCharge()!=null&&info.getCharge()==null){
						chargeFee = relateTenCollection.get(0).getCharge();
						relateChargeNoTax = relateTenCollection.get(0).getCharge().divide(BigDecimal.ONE.add(taxCha),2,BigDecimal.ROUND_HALF_EVEN);
					}else if(relateTenCollection.get(0).getCharge()==null&&info.getCharge()!=null){
						chargeFee = info.getCharge();
					}
					chargeNoTax = chargeFee.divide(BigDecimal.ONE.add(taxCha),2,BigDecimal.ROUND_HALF_EVEN);
				}
				infoCha.setSumAmountNoTax(chargeNoTax);
			}
			infoCha.setIncomeType(incomeType.POUNDAGE);
			infoCha.setBizNumber(info);
			infoCha.setIsLast(true);
			DistributionTaxInInfo infoInt = new DistributionTaxInInfo();
			infoInt.setBizNumber(info);
			infoInt.setIncomeType(incomeType.INTERESTINCOME);
			infoInt.setIsLast(true);
			DistributionTaxInEntryCollection collectionCon = infoCon.getEntrys();
			DistributionTaxInEntryCollection collectionCha = infoCha.getEntrys();
			DistributionTaxInEntryCollection collectionInt = infoInt.getEntrys();
			IncomeDistributionCollection distributionCollection = IncomeDistributionFactory.getLocalInstance(ctx).getIncomeDistributionCollection("select *,biznumber.* where biznumber.id = '"+info.getId()+"'");
			IncomeDistributionInfo distributionInfo = null;
			if(distributionCollection.size()>0){
				distributionInfo = distributionCollection.get(0);
			}else{
				distributionInfo = new IncomeDistributionInfo();
			}
			IncomeSummaryInfo summaryInfoCon = new IncomeSummaryInfo();
			IncomeSummaryInfo summaryInfoCha = new IncomeSummaryInfo();
			IncomeSummaryInfo summaryInfoInt = new IncomeSummaryInfo();
			distributionInfo.setBizNumber(info);
			distributionInfo.setTenant(info.getTenant());
			distributionInfo.setCompany(info.getCompany());
			summaryInfoCon.setBizNumber(info);
			summaryInfoCha.setBizNumber(info);
			summaryInfoInt.setBizNumber(info);
			summaryInfoCon.setTenant(info.getTenant());
			summaryInfoCha.setTenant(info.getTenant());
			summaryInfoInt.setTenant(info.getTenant());
			summaryInfoCon.setCompany(info.getCompany());
			summaryInfoCha.setCompany(info.getCompany());
			summaryInfoInt.setCompany(info.getCompany());
			summaryInfoCon.setStatus(info.getInterestState());
			summaryInfoCha.setStatus(info.getInterestState());
			summaryInfoInt.setStatus(info.getInterestState());
			summaryInfoCon.setBizType(info.getTenBizType());
			summaryInfoCha.setBizType(info.getTenBizType());
			summaryInfoInt.setBizType(info.getTenBizType());
			summaryInfoCon.setStartDate(info.getStartDate());
			summaryInfoCha.setStartDate(info.getStartDate());
			summaryInfoInt.setStartDate(info.getStartDate());
			summaryInfoCon.setDepartureDate(info.getExportDate());
			summaryInfoCha.setDepartureDate(info.getExportDate());
			summaryInfoInt.setDepartureDate(info.getExportDate());
			summaryInfoCon.setIncomeType(incomeType.CONSULTINGFEES);
			summaryInfoCha.setIncomeType(incomeType.POUNDAGE);
			summaryInfoInt.setIncomeType(incomeType.INTERESTINCOME);
			summaryInfoCon.setAdjustAmount(oldAdjustAmountCon);
			summaryInfoCha.setAdjustAmount(oldAdjustAmountCha);
			summaryInfoInt.setAdjustAmount(oldAdjustAmountInt);
			if(oldRemarkCon!=null&&!"".equals(oldRemarkCon)){
				summaryInfoCon.setRemark(oldRemarkCon);
			}
			if(oldRemarkCha!=null&&!"".equals(oldRemarkCha)){
				summaryInfoCha.setRemark(oldRemarkCha);
			}
			if(oldRemarkInt!=null&&!"".equals(oldRemarkInt)){
				summaryInfoInt.setRemark(oldRemarkInt);
			}
			//收入分布单据分录
			IncomeDistributionEntryCollection collection = null;
			if(distributionInfo.getId()!=null){
				collection = IncomeDistributionEntryFactory.getLocalInstance(ctx).getIncomeDistributionEntryCollection("select *  where parent.id = '"+distributionInfo.getId()+"' and period<"+currPeriod);
			}else{
				collection = new IncomeDistributionEntryCollection();
			}
			//合同收入分布分录
			Map<String, BigDecimal> revCalEntryChaMap = new HashMap<String, BigDecimal>();
			Map<String, BigDecimal> revCalEntryConMap = new HashMap<String, BigDecimal>();
			Map<String, BigDecimal> revCalEntryIntMap = new HashMap<String, BigDecimal>();
			BigDecimal oldChargeBud = BigDecimal.ZERO;//合同收入分布预算历史期间手续费合计
			BigDecimal oldInterestBud = BigDecimal.ZERO;//合同收入分布预算历史期间利息合计
			BigDecimal oldConsultBud  = BigDecimal.ZERO;//合同收入分布预算历史期间咨询费合计
			List<TenantContractRevCalEntryInfo> list = new ArrayList<TenantContractRevCalEntryInfo>();
			if(info.getExportDate()==null){
				info.getRevCalEntry().clear();
			}else{
				//合同封包只删除合同收入分布分录中当前期间和未来期间的数据,并用预算字段计算当前期间之前的收入合计
				for (int i = 0; i < info.getRevCalEntry().size(); i++) {
					if(currPeriod<=Integer.valueOf(info.getRevCalEntry().get(i).getPeriod())){	
						list.add(info.getRevCalEntry().get(i));
					}else{
						//预算字段历史期间手续费合计
						oldChargeBud = oldChargeBud.add(info.getRevCalEntry().get(i).getNoTaxHandFeeBud());
						//预算字段历史期间利息合计
						oldInterestBud = oldInterestBud.add(info.getRevCalEntry().get(i).getNoTaxAccrualBud());
						//预算字段历史期间咨询费合计
						oldConsultBud  = oldConsultBud.add(info.getRevCalEntry().get(i).getNoTaxConsultFeeBud());
					}
				}
			}
			TenantContractRevCalEntryCollection revCalEntryCollection = info.getRevCalEntry();
			for (int i = 0; i < list.size(); i++) {
				revCalEntryCollection.removeObject(list.get(i));
			}
			//是否存在历史期间咨询费收入
			Boolean isHistoryCon = false;
			//是否存在历史期间手续费收入
			Boolean isHistoryCha = false;
			if(collection.size()>0&&info.getExportDate()==null){
				for (int i = 0; i < collection.size(); i++) {
					TenantContractRevCalEntryInfo calEntryInfo = new TenantContractRevCalEntryInfo();
					if(collection.get(i).getIncomeType().equals(incomeType.CONSULTINGFEES)){
						isHistoryCon = true;
						revCalEntryConMap.put(collection.get(i).getPeriod(), collection.get(i).getDistributionSum());
						//revCalEntryCollection.add(item)
					}
					if(collection.get(i).getIncomeType().equals(incomeType.INTERESTINCOME)){
						calEntryInfo.setPeriod(collection.get(i).getPeriod());
						revCalEntryCollection.add(calEntryInfo);
						revCalEntryIntMap.put(collection.get(i).getPeriod(), collection.get(i).getDistributionSum());
					}
					if(collection.get(i).getIncomeType().equals(incomeType.POUNDAGE)){
						//isHistoryCha = true;
						revCalEntryChaMap.put(collection.get(i).getPeriod(), collection.get(i).getDistributionSum());
					}
				}
			}
			//咨询费收入分布处理逻辑
			BigDecimal newConsult = new BigDecimal(0.00);
			DistributionTaxInCollection inCollectionCon = DistributionTaxInFactory.getLocalInstance(ctx).getDistributionTaxInCollection("where bizNumber.number = '"+info.getNumber()+"' and isLast = 1 and IncomeType = 0");
			if(inCollectionCon.size()>0){
				inCollectionCon.get(0).setIsLast(false);
				DistributionTaxInFactory.getLocalInstance(ctx).update(new ObjectUuidPK(inCollectionCon.get(0).getId()), inCollectionCon.get(0));
				
			}
			Map<String, BigDecimal> conMap = new HashMap<String, BigDecimal>();
			BigDecimal endBefSumCon = new BigDecimal(0.00);
			//第一期咨询费含税收入分布分录对象
			DistributionTaxInEntryInfo entryFirstCon = null;
			//第一期咨询费收入分布分录对象
			IncomeDistributionEntryInfo distributionEntryInfoFirstCon = null;
			//收入分布尾差
			BigDecimal differenceCon = BigDecimal.ZERO;
			BigDecimal consultNoTaxAmlount = BigDecimal.ZERO; 
			int count = 0;
			//DistributionTaxInCollection relateDistributionTaxInCollectionCon = null;
			TenantContractRevCalEntryCollection tenantContractRevCalEntryCollection = null;
			//通过主合同查找主合同对应的咨询费的含税收入分布测算结果
			if(relateTenCollection!=null&&relateTenCollection.size()>0){
				tenantContractRevCalEntryCollection = TenantContractRevCalEntryFactory.getLocalInstance(ctx).getTenantContractRevCalEntryCollection("select * where parent = '"+relateTenCollection.get(0).getId()+"'");
				if(tenantContractRevCalEntryCollection==null||tenantContractRevCalEntryCollection.size()==0){
					throw new EASBizException(new NumericExceptionSubItem("","合同对应的主合同的收入分布不存在"));
				}
			}
			int countCon = 0;
			List<IncomeDistributionEntryInfo> listCon = new ArrayList<IncomeDistributionEntryInfo>();
			//判断调整金额是否为零如果不为零，则用当前计算出来的不含税咨询费收入加上调整金额作为当前合同的总的咨询费不含税收入
			if(oldAdjustAmountCon.compareTo(BigDecimal.ZERO)!=0){
				consultNoTax = consultNoTax.add(oldAdjustAmountCon);
			}
			while(ConMonth.next()){
				//如果存在主合同则去查找对应的主合同的对应期间的含税收入分布测算结果
				TenantContractRevCalEntryCollection tenantContractRevCalEntryCollectionCon = null;
				if(tenantContractRevCalEntryCollection!=null&&tenantContractRevCalEntryCollection.size()>0){
					tenantContractRevCalEntryCollectionCon = TenantContractRevCalEntryFactory.getLocalInstance(ctx).getTenantContractRevCalEntryCollection("where parent = '"+relateTenCollection.get(0).getId()+"' and period = '"+ConMonth.getString("cfmonth")+"'");
				}
				TenantContractRevCalEntryInfo revCalEntry = new TenantContractRevCalEntryInfo();
				DistributionTaxInEntryInfo entry = new DistributionTaxInEntryInfo();
				IncomeDistributionEntryInfo distributionEntryInfo = new IncomeDistributionEntryInfo();
				entry.setDistributionSum(ConMonth.getBigDecimal("amount"));
				entry.setPeriod(ConMonth.getString("cfmonth"));
				if(currPeriod<=Integer.valueOf(ConMonth.getString("cfmonth"))){
					revCalEntry.setPeriod(ConMonth.getString("cfmonth"));
					distributionEntryInfo.setPeriod(ConMonth.getString("cfmonth"));
					distributionEntryInfo.setIncomeType(incomeType.CONSULTINGFEES);
					distributionEntryInfo.setStartDate(info.getStartDate());
					distributionEntryInfo.setDepartureDate(info.getExportDate());
					distributionEntryInfo.setBizType(info.getTenBizType());
				}/*else if(currPeriod>Integer.valueOf(ConMonth.getString("cfmonth"))){
					if(revCalEntryCollection.size()==0||(TenContcollection.get(0).isIsXW()&&isNotFirst)){
						revCalEntry.setPeriod(ConMonth.getString("cfmonth"));
						distributionEntryInfo.setPeriod(ConMonth.getString("cfmonth"));
						distributionEntryInfo.setIncomeType(incomeType.CONSULTINGFEES);
						distributionEntryInfo.setStartDate(info.getStartDate());
						distributionEntryInfo.setDepartureDate(info.getExportDate());
						distributionEntryInfo.setBizType(info.getTenBizType());
					}
				}*/
				BigDecimal proportion = BigDecimal.ZERO;
				if(consult.compareTo(BigDecimal.ZERO)==1){
					proportion = ConMonth.getBigDecimal("amount")==null?BigDecimal.ZERO:ConMonth.getBigDecimal("amount").divide(consult,10,BigDecimal.ROUND_HALF_EVEN);
				}
				entry.setProportion(proportion);
				BigDecimal distributionSumNoTax = BigDecimal.ZERO;
				//子合同对应的收入分布 = （子合同现金流+主合同现金流计算得出的收入分布）-主合同的收入分布
				if(tenantContractRevCalEntryCollectionCon!=null&&tenantContractRevCalEntryCollectionCon.size()>0){
					if(info.getConsult()!=null&&info.getConsult().compareTo(BigDecimal.ZERO)==1){
						distributionSumNoTax = consultNoTax.multiply(proportion).setScale(2,BigDecimal.ROUND_HALF_EVEN).subtract(tenantContractRevCalEntryCollectionCon.get(0).getNoTaxConsultFee());
					}else{
						distributionSumNoTax = BigDecimal.ZERO;
					}
				}else{
					distributionSumNoTax = consultNoTax.multiply(proportion).setScale(2,BigDecimal.ROUND_HALF_EVEN);
				}
				if(currPeriod>Integer.valueOf(ConMonth.getString("cfmonth").trim())){
					//isHistoryCon = true;
					newConsult = newConsult.add(distributionSumNoTax);
				}
//				if(currPeriod==Integer.valueOf(ConMonth.getString("cfmonth"))){
				BigDecimal monthDif = getMonthDifference(String.valueOf(currPeriod));
				if(isBelongsCurrentYear(currPeriod, Integer.valueOf(ConMonth.getString("cfmonth"))) && Integer.valueOf(ConMonth.getString("cfmonth").trim()) >= currPeriod){
					//if(oldConsult.compareTo(BigDecimal.ZERO)==1){
					//合同未封包用收入分布中的历史期间的数据汇总调整差异，并放入当期
					if(info.getExportDate()==null){
						conMap.put(ConMonth.getString("cfmonth"), distributionSumNoTax.add((newConsult.subtract(oldConsult)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						distributionEntryInfo.setDistributionSum(distributionSumNoTax.add((newConsult.subtract(oldConsult)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						entry.setDistributionSumNoTax(distributionSumNoTax.add((newConsult.subtract(oldConsult)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						endBefSumCon = endBefSumCon.add(distributionSumNoTax.add((newConsult.subtract(oldConsult)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
					}else{
						//合同封包用合同收入分录中的历史期间预算字段的数据汇总调整差异，并放入当期
						conMap.put(ConMonth.getString("cfmonth"), distributionSumNoTax.add((newConsult.subtract(oldConsultBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						distributionEntryInfo.setDistributionSum(distributionSumNoTax.add((newConsult.subtract(oldConsultBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						entry.setDistributionSumNoTax(distributionSumNoTax.add((newConsult.subtract(oldConsultBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						endBefSumCon = endBefSumCon.add(distributionSumNoTax.add((newConsult.subtract(oldConsultBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
					}	
					/*}else{
						conMap.put(ConMonth.getString("cfmonth"), distributionSumNoTax);
						entry.setDistributionSumNoTax(distributionSumNoTax);
						distributionEntryInfo.setDistributionSum(distributionSumNoTax);
						endBefSumCon = endBefSumCon.add(distributionSumNoTax);
					}*/
					//判断是否为最后一期，最后一期的计算尾差，并将尾差合计至第一期收入中 （尾差 = 合同中税后咨询费收入 - 计算出来的 所有的税后咨询费收入总和）
				}else if(currPeriod<Integer.valueOf(ConMonth.getString("cfmonth"))){
					conMap.put(ConMonth.getString("cfmonth"), distributionSumNoTax);
					entry.setDistributionSumNoTax(distributionSumNoTax);
					distributionEntryInfo.setDistributionSum(distributionSumNoTax);
					endBefSumCon = endBefSumCon.add(distributionSumNoTax);
				}else{
					entry.setDistributionSumNoTax(distributionSumNoTax);
					endBefSumCon = endBefSumCon.add(distributionSumNoTax);
				}
				 if(lastDate.equals(ConMonth.getString("cfmonth"))){
						//if(relateTenCollection==null||relateTenCollection.size()==0){	
					 
					 if(info.getConsult()!=null){	 
						 consultNoTaxAmlount =  info.getConsult().divide(BigDecimal.ONE.add(taxCon),2,BigDecimal.ROUND_HALF_EVEN);
					 }
						//differenceCon = consultNoTaxAmlount.subtract(endBefSumCon);
						/*}else{
							if(relateTenCollection.get(0).getConsult()!=null){
								differenceCon = consultNoTax.subtract(endBefSumCon).subtract(relateConsultNoTax);
							}else{
								differenceCon = consultNoTax.subtract(endBefSumCon);
							}	
						}*/
					}
				 String firstPeriod = "";
				if(info.getExportDate()==null&&currPeriod<=Integer.valueOf(ConMonth.getString("cfmonth"))){	
					revCalEntryCollection.add(revCalEntry);
				}else if(info.getExportDate()!=null/*&&info.getRevCalEntry().size()==count*/&&currPeriod<=Integer.valueOf(ConMonth.getString("cfmonth"))){
					revCalEntryCollection.add(revCalEntry);
					count = revCalEntryCollection.size();
				}
				if(currPeriod!=Integer.valueOf(ConMonth.getString("cfmonth"))&&currPeriod<Integer.valueOf(ConMonth.getString("cfmonth"))){
					//第一期收入为0，将尾差放入下一期，循环判断，直到某一期收入不为零为止，记录对应的数据对象，并将尾差合计至当期收入中
					if(distributionEntryInfo.getDistributionSum().compareTo(BigDecimal.ZERO)!=0&&countCon==0){
						countCon++;
						entryFirstCon = entry;
						distributionEntryInfoFirstCon = distributionEntryInfo;
						listCon.add(distributionEntryInfo);
						collection.add(distributionEntryInfo);
					}else{
						collectionCon.add(entry);
						collection.add(distributionEntryInfo);
					}
				}else if(currPeriod==Integer.valueOf(ConMonth.getString("cfmonth"))){
					//如果第一期没有收入的话尾差不放入第一期，封包项目除外
					if(distributionEntryInfo.getDistributionSum().compareTo(BigDecimal.ZERO)!=0||TenContcollection.get(0).getExportDate()!=null){
						countCon++;
						entryFirstCon = entry;
						distributionEntryInfoFirstCon = distributionEntryInfo;
						listCon.add(distributionEntryInfo);
						//collectionCon.add(entry);
						collection.add(distributionEntryInfoFirstCon);
					}else{
						collectionCon.add(entry);
						collection.add(distributionEntryInfo);
					}
				}else{
					collectionCon.add(entry);
				}
			}
			BigDecimal sumCon = BigDecimal.ZERO;
			for (int i = 0; i < collection.size(); i++) {
				if(info.getExportDate()==null){
					if(collection.get(i).getIncomeType().equals(incomeType.CONSULTINGFEES)){
						sumCon = sumCon.add(collection.get(i).getDistributionSum());
					}
				}else{
					if(collection.get(i).getIncomeType().equals(incomeType.CONSULTINGFEES)&&currPeriod<=Integer.valueOf(collection.get(i).getPeriod())){
						sumCon = sumCon.add(collection.get(i).getDistributionSum());
					}
				}
			}
			if(info.getExportDate()==null){
				differenceCon = consultNoTaxAmlount.add(oldAdjustAmountCon).subtract(sumCon);
			}else{
				differenceCon = consultNoTaxAmlount.add(oldAdjustAmountCon).subtract(sumCon.add(oldConsultBud));
			}
			if(entryFirstCon!=null&&distributionEntryInfoFirstCon!=null){
				entryFirstCon.setDistributionSumNoTax(entryFirstCon.getDistributionSumNoTax().add(differenceCon));
				distributionEntryInfoFirstCon.setDistributionSum(distributionEntryInfoFirstCon.getDistributionSum().add(differenceCon));
				for (int i = 0; i < listCon.size(); i++) {
					collection.remove(listCon.get(i));
				}
				collectionCon.add(entryFirstCon);
				collection.add(distributionEntryInfoFirstCon);
				conMap.put(distributionEntryInfoFirstCon.getPeriod(),distributionEntryInfoFirstCon.getDistributionSum());
			}else if(entryFirstCon==null&&distributionEntryInfoFirstCon==null&&endBefSumCon.compareTo(BigDecimal.ZERO)!=0){
				throw new EASBizException(new NumericExceptionSubItem("","循环获取第一期咨询费收入分布异常"));
			}
			//计算完成之后将历史的收入分布设置为原来的
			/*for (int i = 0; i < collection.size(); i++) {
				if(currPeriod > Integer.valueOf(collection.get(i).getPeriod())&&conOldAllMap.get(collection.get(i).getPeriod())!=null){
					//判段收入分布尾差需要放入的期间，是则将尾差继续放入对应期间
					if(collection.get(i).getPeriod().equals(distributionEntryInfoFirstCon.getPeriod())){
						if(conMap.containsKey(collection.get(i).getPeriod())){
							conMap.put(collection.get(i).getPeriod(), conOldAllMap.get(collection.get(i).getPeriod()).add(differenceCon));
						}
						collection.get(i).setDistributionSum(conOldAllMap.get(collection.get(i).getPeriod()).add(differenceCon));
					}else{
						if(conMap.containsKey(collection.get(i).getPeriod())){
							conMap.put(collection.get(i).getPeriod(), conOldAllMap.get(collection.get(i).getPeriod()));
						}
						collection.get(i).setDistributionSum(conOldAllMap.get(collection.get(i).getPeriod()));
					}
				}	
			}*/
			
			infoCon.getEntrys().sort("period");
			DistributionTaxInFactory.getLocalInstance(ctx).save(infoCon);
			
			//手续费收入分布处理逻辑
			BigDecimal newCharge = new BigDecimal(0.00);
			DistributionTaxInCollection inCollectionCha = DistributionTaxInFactory.getLocalInstance(ctx).getDistributionTaxInCollection("where bizNumber.number = '"+info.getNumber()+"' and isLast = 1 and IncomeType = 1");
			if(inCollectionCha.size()>0){
				inCollectionCha.get(0).setIsLast(false);
				DistributionTaxInFactory.getLocalInstance(ctx).update(new ObjectUuidPK(inCollectionCha.get(0).getId()), inCollectionCha.get(0));
			}
			Map<String, BigDecimal>  chaMap = new HashMap<String, BigDecimal>();
			//最后一期之前所有的应收手续费利息数据总和
			BigDecimal endBefSumCha = new BigDecimal(0.00);
			//第一期手续费含税收入分布分录对象
			DistributionTaxInEntryInfo entryFirstCha = null;
			//第一期手续费收入分布分录对象
			IncomeDistributionEntryInfo distributionEntryInfoFirstCha = null;
			//收入分布尾差
			BigDecimal differenceCha = BigDecimal.ZERO;
			BigDecimal chargeNoTaxAmount = BigDecimal.ZERO;
			int countCha = 0;
			//判断调整金额是否为零如果不为零，则用当前计算出来的不含税手续费收入加上调整金额作为当前合同的总的手续费不含税收入
			if(oldAdjustAmountCha.compareTo(BigDecimal.ZERO)!=0){
				chargeNoTax = chargeNoTax.add(oldAdjustAmountCha);
			}
			List<IncomeDistributionEntryInfo> listCha = new ArrayList<IncomeDistributionEntryInfo>();
			while(ChaMonth.next()){
				//如果存在主合同则去查找对应的主合同的对应期间的含税收入分布测算结果
				TenantContractRevCalEntryCollection tenantContractRevCalEntryCollectionCha = null;
				if(tenantContractRevCalEntryCollection!=null&&tenantContractRevCalEntryCollection.size()>0){
					tenantContractRevCalEntryCollectionCha = TenantContractRevCalEntryFactory.getLocalInstance(ctx).getTenantContractRevCalEntryCollection("where parent = '"+relateTenCollection.get(0).getId()+"' and period = '"+ChaMonth.getString("cfmonth")+"'");
				}
				DistributionTaxInEntryInfo entry = new DistributionTaxInEntryInfo();
				IncomeDistributionEntryInfo distributionEntryInfo = new IncomeDistributionEntryInfo();
				entry.setDistributionSum(ChaMonth.getBigDecimal("amount"));
				entry.setPeriod(ChaMonth.getString("cfmonth"));
				if(currPeriod<=Integer.valueOf(ChaMonth.getString("cfmonth"))){
					distributionEntryInfo.setPeriod(ChaMonth.getString("cfmonth"));
					distributionEntryInfo.setIncomeType(incomeType.POUNDAGE);
					distributionEntryInfo.setStartDate(info.getStartDate());
					distributionEntryInfo.setDepartureDate(info.getExportDate());
					distributionEntryInfo.setBizType(info.getTenBizType());
				}
				BigDecimal proportion = BigDecimal.ZERO;
				if(charge.compareTo(BigDecimal.ZERO)==1){
					proportion = ChaMonth.getBigDecimal("amount")==null?BigDecimal.ZERO:ChaMonth.getBigDecimal("amount").divide(charge,10,BigDecimal.ROUND_HALF_EVEN);
				}
				entry.setProportion(proportion);
				//子合同对应的收入分布 = （子合同现金流+主合同现金流计算得出的收入分布）-主合同的收入分布
				BigDecimal distributionSumNoTax = BigDecimal.ZERO;
				if(tenantContractRevCalEntryCollectionCha!=null&&tenantContractRevCalEntryCollectionCha.size()>0){
					if(info.getCharge()!=null&&info.getCharge().compareTo(BigDecimal.ZERO)==1){
						distributionSumNoTax = chargeNoTax.multiply(proportion).setScale(2,BigDecimal.ROUND_HALF_EVEN).subtract(tenantContractRevCalEntryCollectionCha.get(0).getNoTaxHandFee());
					}else{
						distributionSumNoTax = BigDecimal.ZERO;
					}
				}else{
					distributionSumNoTax = chargeNoTax.multiply(proportion).setScale(2,BigDecimal.ROUND_HALF_EVEN);
				}
				if(currPeriod>Integer.valueOf(ChaMonth.getString("cfmonth").trim())){
					//isHistoryCha = true;
					newCharge = newCharge.add(distributionSumNoTax);
				}
				BigDecimal monthDif = getMonthDifference(String.valueOf(currPeriod));
				if(isBelongsCurrentYear(currPeriod, Integer.valueOf(ChaMonth.getString("cfmonth"))) && Integer.valueOf(ChaMonth.getString("cfmonth").trim()) >= currPeriod){
//				if(currPeriod==Integer.valueOf(ChaMonth.getString("cfmonth"))){
					//if(oldCharge.compareTo(BigDecimal.ZERO)==1){
					//合同未封包用收入分布中的历史期间的数据汇总调整差异，并放入当期
					if(info.getExportDate()==null){
						chaMap.put(ChaMonth.getString("cfmonth"), distributionSumNoTax.add((newCharge.subtract(oldCharge)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						distributionEntryInfo.setDistributionSum(distributionSumNoTax.add((newCharge.subtract(oldCharge)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						entry.setDistributionSumNoTax(distributionSumNoTax.add((newCharge.subtract(oldConsult)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						endBefSumCha = endBefSumCha.add(distributionSumNoTax.add((newCharge.subtract(oldCharge)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
					}else{
						//合同封包用合同收入分录中的历史期间预算字段的数据汇总调整差异，并放入当期
						chaMap.put(ChaMonth.getString("cfmonth"), distributionSumNoTax.add((newCharge.subtract(oldChargeBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						distributionEntryInfo.setDistributionSum(distributionSumNoTax.add((newCharge.subtract(oldChargeBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						entry.setDistributionSumNoTax(distributionSumNoTax.add((newCharge.subtract(oldChargeBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						endBefSumCha = endBefSumCha.add(distributionSumNoTax.add((newCharge.subtract(oldChargeBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
					}
					/*}else{
						chaMap.put(ChaMonth.getString("cfmonth"), distributionSumNoTax);
						distributionEntryInfo.setDistributionSum(distributionSumNoTax);
						entry.setDistributionSumNoTax(distributionSumNoTax);
						endBefSumCha = endBefSumCha.add(distributionSumNoTax);
					}*/
				}else if(currPeriod<Integer.valueOf(ChaMonth.getString("cfmonth"))){
					chaMap.put(ChaMonth.getString("cfmonth"), distributionSumNoTax);
					entry.setDistributionSumNoTax(distributionSumNoTax);
					distributionEntryInfo.setDistributionSum(distributionSumNoTax);
					endBefSumCha = endBefSumCha.add(distributionSumNoTax);
				}else{
					entry.setDistributionSumNoTax(distributionSumNoTax);
					endBefSumCha = endBefSumCha.add(distributionSumNoTax);
				}
				//判断是否为最后一期，最后一期的计算尾差，并将尾差合计至第一期收入中 （尾差 = 合同中税后手续费收入 - 计算出来的 所有的税后手续费收入总和）
				 //if(lastDate.equals(ChaMonth.getString("cfmonth"))){
						//if(relateTenCollection==null||relateTenCollection.size()==0){	
					 if(info.getCharge()!=null){
						 chargeNoTaxAmount = info.getCharge().divide(BigDecimal.ONE.add(taxCha),2,BigDecimal.ROUND_HALF_EVEN);
					 }
							//differenceCha = chargeNoTaxAmount.subtract(endBefSumCha);
						/*}else{
							if(relateTenCollection.get(0).getCharge()!=null){
								differenceCha = chargeNoTax.subtract(endBefSumCha).subtract(relateChargeNoTax);
							}else{
								differenceCha = chargeNoTax.subtract(endBefSumCha);
							}
						}*/
					//}
				if(currPeriod!=Integer.valueOf(ChaMonth.getString("cfmonth"))&&currPeriod<Integer.valueOf(ChaMonth.getString("cfmonth"))){
					//第一期收入为0，将尾差放入下一期，循环判断，直到某一期收入不为零为止，记录对应的数据对象，并将尾差合计至当期收入中
					if(distributionEntryInfo.getDistributionSum().compareTo(BigDecimal.ZERO)!=0&&countCha==0){
						countCha++;
						entryFirstCha = entry;
						distributionEntryInfoFirstCha = distributionEntryInfo;
						listCha.add(distributionEntryInfo);
						collection.add(distributionEntryInfo);
					}else{
						collectionCha.add(entry);
						collection.add(distributionEntryInfo);
					}
				}else if(currPeriod==Integer.valueOf(ChaMonth.getString("cfmonth"))){
					//如果第一期没有收入的话尾差不放入第一期，封包项目除外
					if(distributionEntryInfo.getDistributionSum().compareTo(BigDecimal.ZERO)!=0||TenContcollection.get(0).getExportDate()!=null){
						countCha++;
						entryFirstCha = entry;
						distributionEntryInfoFirstCha = distributionEntryInfo;
						listCha.add(distributionEntryInfo);
						//collectionCha.add(entry);
						collection.add(distributionEntryInfo);
					}else{
						collectionCha.add(entry);
						collection.add(distributionEntryInfo);
					}	
				}else{
					collectionCha.add(entry);
				}
			}
			BigDecimal sumCha = BigDecimal.ZERO;
			for (int i = 0; i < collection.size(); i++) {
				if(info.getExportDate()==null){
					if(collection.get(i).getIncomeType().equals(incomeType.POUNDAGE)){
						sumCha = sumCha.add(collection.get(i).getDistributionSum());
					}
				}else{
					if(collection.get(i).getIncomeType().equals(incomeType.POUNDAGE)&&currPeriod<=Integer.valueOf(collection.get(i).getPeriod())){
						sumCha = sumCha.add(collection.get(i).getDistributionSum());
					}
				}
			}
			if(info.getExportDate()==null){
				differenceCha = chargeNoTaxAmount.add(oldAdjustAmountCha).subtract(sumCha);
			}else{
				differenceCha = chargeNoTaxAmount.add(oldAdjustAmountCha).subtract(sumCha.add(oldChargeBud));
			}
			if(entryFirstCha!=null&&distributionEntryInfoFirstCha!=null){
				entryFirstCha.setDistributionSumNoTax(entryFirstCha.getDistributionSumNoTax().add(differenceCha));
				distributionEntryInfoFirstCha.setDistributionSum(distributionEntryInfoFirstCha.getDistributionSum().add(differenceCha));
				chaMap.put(distributionEntryInfoFirstCha.getPeriod(), distributionEntryInfoFirstCha.getDistributionSum());
				for (int i = 0; i < listCha.size(); i++) {
					collection.remove(listCha.get(i));
				}
				collectionCha.add(entryFirstCha);
				collection.add(distributionEntryInfoFirstCha);
			}else if(entryFirstCha==null&&distributionEntryInfoFirstCha==null&&endBefSumCha.compareTo(BigDecimal.ZERO)!=0){
				throw new EASBizException(new NumericExceptionSubItem("","循环获取第一期手续费收入分布异常"));
			}
			//计算完成之后将历史的收入分布设置为原来的
			/*for (int i = 0; i < collection.size(); i++) {
				if(currPeriod > Integer.valueOf(collection.get(i).getPeriod())&&chaOldAllMap.get(collection.get(i).getPeriod())!=null){
					//判段收入分布尾差需要放入的期间，是则将尾差继续放入对应期间
					if(collection.get(i).getPeriod().equals(distributionEntryInfoFirstCha.getPeriod())){
						if(chaMap.containsKey(collection.get(i).getPeriod())){
							chaMap.put(collection.get(i).getPeriod(), chaOldAllMap.get(collection.get(i).getPeriod()).add(differenceCha));
						}
						collection.get(i).setDistributionSum(chaOldAllMap.get(collection.get(i).getPeriod()).add(differenceCha));
					}else{
						if(chaMap.containsKey(collection.get(i).getPeriod())){
							chaMap.put(collection.get(i).getPeriod(), chaOldAllMap.get(collection.get(i).getPeriod()));
						}
						collection.get(i).setDistributionSum(chaOldAllMap.get(collection.get(i).getPeriod()));
					}
				}	
			}*/
			
			infoCha.getEntrys().sort("period");
			DistributionTaxInFactory.getLocalInstance(ctx).save(infoCha);
			
			//纯利息(租金利息)收入分布处理逻辑
//			sql = "SELECT cfbiztypeid,cfcostTypeid,cftax,t2.FNumber FROM  CT_BIL_TaxRate t1"
//				+" left join"
//				+" CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid where CFBizTypeID = '"+info.getTenBizType().getId()+"' and t2.FNumber = 'feetype1'";
//			IRowSet taxRateInt = DbUtil.executeQuery(ctx, sql);
			DistributionTaxInCollection inCollectionInt = DistributionTaxInFactory.getLocalInstance(ctx).getDistributionTaxInCollection("where bizNumber.number = '"+info.getNumber()+"' and isLast = 1 and IncomeType = 2");
			BigDecimal newInterest = new BigDecimal(0.00);
			if(inCollectionInt.size()>0){
				inCollectionInt.get(0).setIsLast(false);
				DistributionTaxInFactory.getLocalInstance(ctx).update(new ObjectUuidPK(inCollectionInt.get(0).getId()), inCollectionInt.get(0));
			}
			sql = "select sum(CFRecInterest) as sumAmount from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPKInt+"'";
			IRowSet interestRow = DbUtil.executeQuery(ctx, sql);
			BigDecimal interest = new BigDecimal(0.00);
			BigDecimal interestNoTax = new BigDecimal(0.00);
			if(interestRow.next()){
				if(interestRow.getBigDecimal("sumAmount")!=null){
					interest = interestRow.getBigDecimal("sumAmount");
				}
			}
			infoInt.setSumAmount(interest);
			/*if(taxRateInt.next()){
				BigDecimal tax = taxRateCha.getBigDecimal("cftax").divide(new BigDecimal(100));
				//计算得出手续费应收利息（税后）
				interestNoTax = interest.divide(BigDecimal.ONE.add(tax),2,BigDecimal.ROUND_HALF_EVEN);
				infoInt.setSumAmountNoTax(interestNoTax);
			}*/
			//不含税的利息收入，直接从合同中获取
			if(relateTenCollection==null){
				if(info.getTotalInterestNoTax()!=null){
					interestNoTax = info.getTotalInterestNoTax();
					infoInt.setSumAmountNoTax(interestNoTax);
				}else{
					System.out.println("-------合同："+info.getNumber()+"单据 中不存在税后利息收入总额--------");
				}
			}else if(relateTenCollection!=null&&relateTenCollection.size()>0){
				if(info.getTotalInterestNoTax()!=null&&relateTenCollection.get(0).getTotalInterestNoTax()!=null){
					interestNoTax = info.getTotalInterestNoTax().add(relateTenCollection.get(0).getTotalInterestNoTax());
					infoInt.setSumAmountNoTax(interestNoTax);
				}else{
					System.out.println("-------合同："+info.getNumber()+"或者主合同单据中不存在税后利息收入总额--------");
				}
			}
			Map<String, BigDecimal> intMap = new HashMap<String, BigDecimal>();
			//收入分布尾差
			BigDecimal differenceInt = BigDecimal.ZERO;
			//第一期含税收入分布分录对象
			DistributionTaxInEntryInfo entryFirstInt = null;
			//第一期收入分布分录对象
			IncomeDistributionEntryInfo distributionEntryInfoFirstInt = null;
			//最后一期之前所有的应收利息数据总和
			BigDecimal endBefSumInt = new BigDecimal(0.00);
			//是否存在历史期间的利息收入
			//Boolean isHistory = false;
			int countInt = 0;
			//判断调整金额是否为零如果不为零，则用当前计算出来的不含税利息收入加上调整金额作为当前合同的总的手续费不含税收入
			if(oldAdjustAmountInt.compareTo(BigDecimal.ZERO)!=0){
				interestNoTax = interestNoTax.add(oldAdjustAmountInt);
			}
			List<IncomeDistributionEntryInfo> listInt = new ArrayList<IncomeDistributionEntryInfo>();
			while(interestAmount.next()){
				//如果存在主合同则去查找对应的主合同的对应期间的收入分布测算结果
				TenantContractRevCalEntryCollection tenantContractRevCalEntryCollectionInt = null;
				if(tenantContractRevCalEntryCollection!=null&&tenantContractRevCalEntryCollection.size()>0){
					tenantContractRevCalEntryCollectionInt = TenantContractRevCalEntryFactory.getLocalInstance(ctx).getTenantContractRevCalEntryCollection("where parent = '"+relateTenCollection.get(0).getId()+"' and period = '"+interestAmount.getString("cfmonth")+"'");
				}
				DistributionTaxInEntryInfo entry = new DistributionTaxInEntryInfo();
				IncomeDistributionEntryInfo distributionEntryInfo = new IncomeDistributionEntryInfo();
				entry.setDistributionSum(interestAmount.getBigDecimal("sumAmount"));
				entry.setPeriod(interestAmount.getString("cfmonth"));
				if(currPeriod<=Integer.valueOf(interestAmount.getString("cfmonth"))){
					distributionEntryInfo.setPeriod(interestAmount.getString("cfmonth"));
					distributionEntryInfo.setIncomeType(incomeType.INTERESTINCOME);
					distributionEntryInfo.setStartDate(info.getStartDate());
					distributionEntryInfo.setDepartureDate(info.getExportDate());
					distributionEntryInfo.setBizType(info.getTenBizType());	
				}
				BigDecimal proportion = BigDecimal.ZERO;
				if(interest.compareTo(BigDecimal.ZERO)==1){
					proportion = interestAmount.getBigDecimal("sumAmount")==null?BigDecimal.ZERO:interestAmount.getBigDecimal("sumAmount").divide(interest,10,BigDecimal.ROUND_HALF_EVEN);
				}
				entry.setProportion(proportion);
				BigDecimal distributionSumNoTax = BigDecimal.ZERO;
				if(tenantContractRevCalEntryCollectionInt!=null&&tenantContractRevCalEntryCollectionInt.size()>0){
					distributionSumNoTax = interestNoTax.multiply(proportion).setScale(2,BigDecimal.ROUND_HALF_EVEN).subtract(tenantContractRevCalEntryCollectionInt.get(0).getNoTaxInterest());
				}else{
					distributionSumNoTax = interestNoTax.multiply(proportion).setScale(2,BigDecimal.ROUND_HALF_EVEN);
				}
				if(currPeriod>Integer.valueOf(interestAmount.getString("cfmonth").trim())){
					newInterest = newInterest.add(distributionSumNoTax);
				}
				BigDecimal monthDif = getMonthDifference(String.valueOf(currPeriod));
				if(isBelongsCurrentYear(currPeriod, Integer.valueOf(interestAmount.getString("cfmonth"))) && Integer.valueOf(interestAmount.getString("cfmonth").trim()) >= currPeriod){
//				if(currPeriod == Integer.valueOf(interestAmount.getString("cfmonth"))){
					/*if(oldInterest.compareTo(BigDecimal.ZERO)==1){*/
					//合同未封包用收入分布中的历史期间的数据汇总调整差异，并放入当期
					if(info.getExportDate()==null){
						intMap.put(interestAmount.getString("cfmonth"), distributionSumNoTax.add((newInterest.subtract(oldInterest)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						distributionEntryInfo.setDistributionSum(distributionSumNoTax.add((newInterest.subtract(oldInterest)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						entry.setDistributionSumNoTax(distributionSumNoTax.add((newInterest.subtract(oldInterest)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						endBefSumInt = endBefSumInt.add(distributionSumNoTax.add((newInterest.subtract(oldInterest)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
					}else{
						//合同封包用合同收入分录中的历史期间预算字段的数据汇总调整差异，并放入当期
						intMap.put(interestAmount.getString("cfmonth"), distributionSumNoTax.add((newInterest.subtract(oldInterestBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						distributionEntryInfo.setDistributionSum(distributionSumNoTax.add((newInterest.subtract(oldInterestBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						entry.setDistributionSumNoTax(distributionSumNoTax.add((newInterest.subtract(oldInterestBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
						endBefSumInt = endBefSumInt.add(distributionSumNoTax.add((newInterest.subtract(oldInterestBud)).divide(monthDif, 2, BigDecimal.ROUND_HALF_UP)));
					}
					/*}else{
						intMap.put(interestAmount.getString("cfmonth"), distributionSumNoTax);
						distributionEntryInfo.setDistributionSum(distributionSumNoTax);
						entry.setDistributionSumNoTax(distributionSumNoTax);
						endBefSumInt = endBefSumInt.add(distributionSumNoTax);
					}*/
				//判断是否为最后一期，最后一期的计算尾差，并将尾差合计至第一期收入中 （尾差 = 合同中税后利息收入 - 计算出来的 所有的税后利息收入总和）
				}else if(currPeriod < Integer.valueOf(interestAmount.getString("cfmonth"))){
					intMap.put(interestAmount.getString("cfmonth"), distributionSumNoTax);
					distributionEntryInfo.setDistributionSum(distributionSumNoTax);
					entry.setDistributionSumNoTax(distributionSumNoTax);
					endBefSumInt = endBefSumInt.add(distributionSumNoTax);
				}else{
					entry.setDistributionSumNoTax(distributionSumNoTax);
					endBefSumInt = endBefSumInt.add(distributionSumNoTax);
				}
				//if(lastDate.equals(interestAmount.getString("cfmonth"))){
					//计算尾差值
					//differenceInt = info.getTotalInterestNoTax().subtract(endBefSumInt);
				//}
				if(currPeriod!=Integer.valueOf(interestAmount.getString("cfmonth"))&&currPeriod<Integer.valueOf(interestAmount.getString("cfmonth"))){
					//第一期收入为0，将尾差放入下一期，循环判断，直到某一期收入不为零为止，记录对应的数据对象，并将尾差合计至当期收入中
					if(distributionEntryInfo.getDistributionSum().compareTo(BigDecimal.ZERO)!=0&&countInt==0){
						countInt++;
						entryFirstInt = entry;
						distributionEntryInfoFirstInt = distributionEntryInfo;
						listInt.add(distributionEntryInfo);
						collection.add(distributionEntryInfo);
					}else{
						collectionInt.add(entry);
						collection.add(distributionEntryInfo);
					}
				}else if(currPeriod==Integer.valueOf(interestAmount.getString("cfmonth"))){
					//如果第一期没有收入的话尾差不放入第一期，封包项目除外
					if(distributionEntryInfo.getDistributionSum().compareTo(BigDecimal.ZERO)!=0||TenContcollection.get(0).getExportDate()!=null){
						countInt++;
						entryFirstInt = entry;
						distributionEntryInfoFirstInt = distributionEntryInfo;
						listInt.add(distributionEntryInfo);
						collection.add(distributionEntryInfo);
					}else{
						collectionInt.add(entry);
						collection.add(distributionEntryInfo);
					}	
				}else{
					collectionInt.add(entry);
				}
			}
			BigDecimal sumInt = BigDecimal.ZERO;
			for (int i = 0; i < collection.size(); i++) {
				if(info.getExportDate()==null){
					//如果合同未出表   用收入分布单据中的数据计算总的收入合计
					if(collection.get(i).getIncomeType().equals(incomeType.INTERESTINCOME)){
						sumInt = sumInt.add(collection.get(i).getDistributionSum());
					}
				}else{
					//如果合同封包，则用收入分布未来期间+合同收入分布历史期间预算字段计算收入合计（封包合同收入分布中未来期间不会保存，此处只是用来计算）
					if(collection.get(i).getIncomeType().equals(incomeType.INTERESTINCOME)&&currPeriod<=Integer.valueOf(collection.get(i).getPeriod())){
						sumInt = sumInt.add(collection.get(i).getDistributionSum());
					}
				}
			}
			if(info.getExportDate()==null){	
				differenceInt = TenContcollection.get(0).getTotalInterestNoTax().add(oldAdjustAmountInt).subtract(sumInt);
			}else{
				differenceInt = TenContcollection.get(0).getTotalInterestNoTax().add(oldAdjustAmountInt).subtract(sumInt.add(oldInterestBud));
			}
			if(entryFirstInt!=null&&distributionEntryInfoFirstInt!=null){
				entryFirstInt.setDistributionSumNoTax(entryFirstInt.getDistributionSumNoTax().add(differenceInt));
				distributionEntryInfoFirstInt.setDistributionSum(distributionEntryInfoFirstInt.getDistributionSum().add(differenceInt));
				intMap.put(distributionEntryInfoFirstInt.getPeriod(), distributionEntryInfoFirstInt.getDistributionSum());
				for (int i = 0; i < listInt.size(); i++) {
					collection.remove(listInt.get(i));
				}
				collectionInt.add(entryFirstInt);
				collection.add(distributionEntryInfoFirstInt);
			}else if(entryFirstInt==null&&distributionEntryInfoFirstInt==null&&endBefSumInt.compareTo(BigDecimal.ZERO)!=0){
				throw new EASBizException(new NumericExceptionSubItem("","循环获取第一期利息收入分布异常"));
			}
			//计算完成之后将历史的收入分布设置为原来的
			/*for (int i = 0; i < collection.size(); i++) {
				if(currPeriod > Integer.valueOf(collection.get(i).getPeriod())&&intOldAllMap.get(collection.get(i).getPeriod())!=null){
					//判段收入分布尾差需要放入的期间，是则将尾差继续放入对应期间
					if(collection.get(i).getPeriod().equals(distributionEntryInfoFirstInt.getPeriod())){
						if(intMap.containsKey(collection.get(i).getPeriod())){
							intMap.put(collection.get(i).getPeriod(), intOldAllMap.get(collection.get(i).getPeriod()).add(differenceInt));
						}
						collection.get(i).setDistributionSum(intOldAllMap.get(collection.get(i).getPeriod()).add(differenceInt));
					}else{
						if(intMap.containsKey(collection.get(i).getPeriod())){
							intMap.put(collection.get(i).getPeriod(), intOldAllMap.get(collection.get(i).getPeriod()));
						}
						collection.get(i).setDistributionSum(intOldAllMap.get(collection.get(i).getPeriod()));
					}
				}	
			}*/
			
			info.getEntrys().sort("period");
			DistributionTaxInFactory.getLocalInstance(ctx).save(infoInt);
			
			if(revCalEntryChaMap.size()>0){
				for (Map.Entry<String, BigDecimal> entry : revCalEntryChaMap.entrySet()) {
					chaMap.put(entry.getKey(), entry.getValue());
				}
			}
			if(revCalEntryConMap.size()>0){
				for (Map.Entry<String, BigDecimal> entry : revCalEntryConMap.entrySet()) {
					conMap.put(entry.getKey(), entry.getValue());
				}
			}
			if(revCalEntryIntMap.size()>0){
				for (Map.Entry<String, BigDecimal> entry : revCalEntryIntMap.entrySet()) {
					intMap.put(entry.getKey(), entry.getValue());
				}
			}
			BigDecimal sumConsult = new BigDecimal(0.00);
			BigDecimal sumCharge = new BigDecimal(0.00);
			BigDecimal sumInterest = new BigDecimal(0.00);
			for (int i = 0; i < revCalEntryCollection.size(); i++) {
				if(revCalEntryCollection.get(i).getId()==null){
					revCalEntryCollection.get(i).setId(BOSUuid.create("915D1404"));
				}
				if(info.getExportDate()==null){
					revCalEntryCollection.get(i).setNoTaxInterest(intMap.get(revCalEntryCollection.get(i).getPeriod()));
					revCalEntryCollection.get(i).setNoTaxAccrualBud(intMap.get(revCalEntryCollection.get(i).getPeriod()));
					sumInterest =  sumInterest.add(intMap.get(revCalEntryCollection.get(i).getPeriod()));
					//sumInterest =  sumInterest.add(intMap.get(revCalEntryCollection.get(i).getPeriod()));
					revCalEntryCollection.get(i).setNoTaxConsultFee(conMap.get(revCalEntryCollection.get(i).getPeriod())==null?BigDecimal.ZERO:conMap.get(revCalEntryCollection.get(i).getPeriod()));
					revCalEntryCollection.get(i).setNoTaxConsultFeeBud(conMap.get(revCalEntryCollection.get(i).getPeriod())==null?BigDecimal.ZERO:conMap.get(revCalEntryCollection.get(i).getPeriod()));
					sumConsult = sumConsult.add(conMap.get(revCalEntryCollection.get(i).getPeriod())==null?BigDecimal.ZERO:conMap.get(revCalEntryCollection.get(i).getPeriod()));
					revCalEntryCollection.get(i).setNoTaxHandFee(chaMap.get(revCalEntryCollection.get(i).getPeriod())==null?BigDecimal.ZERO:chaMap.get(revCalEntryCollection.get(i).getPeriod()));
					revCalEntryCollection.get(i).setNoTaxHandFeeBud(chaMap.get(revCalEntryCollection.get(i).getPeriod())==null?BigDecimal.ZERO:chaMap.get(revCalEntryCollection.get(i).getPeriod()));
					sumCharge = sumCharge.add(chaMap.get(revCalEntryCollection.get(i).getPeriod())==null?BigDecimal.ZERO:chaMap.get(revCalEntryCollection.get(i).getPeriod()));
				}else{
					//如果合同已经封包，则只对预算字段且期间为当前期间和未来期间的数据进行更新,费预算字段置为零。
						if(currPeriod<=Integer.valueOf(revCalEntryCollection.get(i).getPeriod())){
						revCalEntryCollection.get(i).setNoTaxHandFeeBud(chaMap.get(revCalEntryCollection.get(i).getPeriod()));
						revCalEntryCollection.get(i).setNoTaxConsultFeeBud(conMap.get(revCalEntryCollection.get(i).getPeriod()));
						revCalEntryCollection.get(i).setNoTaxAccrualBud(intMap.get(revCalEntryCollection.get(i).getPeriod()));
						revCalEntryCollection.get(i).setNoTaxHandFee(BigDecimal.ZERO);
						revCalEntryCollection.get(i).setNoTaxConsultFee(BigDecimal.ZERO);
						revCalEntryCollection.get(i).setNoTaxInterest(BigDecimal.ZERO);
					}
				}
			}
			//获取合同数据对收入汇总中的不含税收入字段值进行计算
			TenantContractAssEntryCollection assEntryCollection =  TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select *   where parent = '"+info.getId()+"'");
			BigDecimal noTaxAmountCha = new BigDecimal(0.00);
			BigDecimal noTaxAmountCon = new BigDecimal(0.00);
			//开始计算收入汇总中不含税金额合计数据
			for (int i = 0; i < assEntryCollection.size(); i++) {
				TenantContractAssEntryInfo assEntryInfo =  assEntryCollection.get(i);
				//TaxRateInfo rateInfo =  assEntryInfo.getTaxRate();
				BigDecimal rate = new BigDecimal(0.00);
				String costTypeNumber = "";
				if(assEntryInfo.getTaxRateStr()!=null){
					//rateInfo = TaxRateFactory.getLocalInstance(ctx).getTaxRateInfo(new ObjectUuidPK(rateInfo.getId()));
					rate = assEntryInfo.getTaxRateStr().divide(new BigDecimal(100));
					costTypeNumber = CostTypeFactory.getLocalInstance(ctx).getCostTypeInfo(new ObjectUuidPK(assEntryInfo.getCostType().getId())).getNumber();
				}
				if(costTypeNumber.equals("KXLX_3")){
					BigDecimal decimal = (assEntryInfo.getTaxAmount().divide(rate.add(BigDecimal.ONE),4,BigDecimal.ROUND_HALF_EVEN));
					//合同收付情况分录数据不含税金额合计
					noTaxAmountCha = noTaxAmountCha.add(decimal);
				}else if(costTypeNumber.equals("KXLX_9")||(costTypeNumber.equals("KXLX_8")&&info.isIsNotShare()==true)){
					BigDecimal decimal = (assEntryInfo.getTaxAmount().divide(rate.add(BigDecimal.ONE),4,BigDecimal.ROUND_HALF_EVEN));
					//合同收付情况分录数据不含税金额合计
					noTaxAmountCon = noTaxAmountCon.add(decimal);
				}
			}
			if(oldCharge.compareTo(BigDecimal.ZERO)==0&&isHistoryCha&&!info.containsKey("返利分摊")&&!TenContcollection.get(0).isIsXW()){
				summaryInfoCha.setDistributionSum(BigDecimal.ZERO);
				summaryInfoCha.setNoTaxAmount(BigDecimal.ZERO);
				summaryInfoCha.setDifference(BigDecimal.ZERO);	
			}else{
				summaryInfoCha.setDistributionSum(sumCharge);
				summaryInfoCha.setNoTaxAmount(noTaxAmountCha.setScale(2, BigDecimal.ROUND_HALF_EVEN));
				summaryInfoCha.setDifference(sumCharge.subtract(oldAdjustAmountCha.add(noTaxAmountCha.setScale(2, BigDecimal.ROUND_HALF_EVEN))));
			}
			if(oldConsult.compareTo(BigDecimal.ZERO)==0&&isHistoryCon&&!info.containsKey("返利分摊")&&!TenContcollection.get(0).isIsXW()){
				summaryInfoCon.setDistributionSum(BigDecimal.ZERO);
				summaryInfoCon.setNoTaxAmount(BigDecimal.ZERO);
				summaryInfoCon.setDifference(BigDecimal.ZERO);
			}else{
				summaryInfoCon.setDistributionSum(sumConsult);
				summaryInfoCon.setNoTaxAmount(noTaxAmountCon.setScale(2,BigDecimal.ROUND_HALF_EVEN));
				summaryInfoCon.setDifference(sumConsult.subtract(oldAdjustAmountCon.add(noTaxAmountCon.setScale(2, BigDecimal.ROUND_HALF_EVEN))));
			}
			summaryInfoInt.setDistributionSum(sumInterest);
			summaryInfoInt.setNoTaxAmount(info.getTotalInterestNoTax());
			summaryInfoInt.setDifference(sumInterest.subtract(oldAdjustAmountInt.add(info.getTotalInterestNoTax())));
			//List<IncomeDistributionEntryInfo> listIncome = new ArrayList<IncomeDistributionEntryInfo>();
			//List<TenantContractRevCalEntryInfo> listTenRev = new ArrayList<TenantContractRevCalEntryInfo>();
			//判断合同书否已经封包，封包后的合同不对收入分布，汇总进行更新，只更新合同收入分布分录中预算字段
			if(info.getExportDate()==null){
				//设置控制单元
				summaryInfoCha.setCU(TenContcollection.get(0).getCU());
				summaryInfoCon.setCU(TenContcollection.get(0).getCU());
				summaryInfoInt.setCU(TenContcollection.get(0).getCU());
				IncomeSummaryFactory.getLocalInstance(ctx).save(summaryInfoCha);
				IncomeSummaryFactory.getLocalInstance(ctx).save(summaryInfoCon);
				IncomeSummaryFactory.getLocalInstance(ctx).save(summaryInfoInt);
				//BigDecimal sumInt = BigDecimal.ZERO;//当前期间之前的利息收入分布合计
				//BigDecimal sumCon = BigDecimal.ZERO;//当前期间之前的咨询费收入分布合计
				//BigDecimal sumCha = BigDecimal.ZERO;//当前期间之前的手续费收入分布合计
				/*if(TenContcollection.get(0).isIsXW()&&isNotFirst&&(firstCalculateTime!=0)){
					IncomeDistributionEntryInfo entryInfoNowInt = null;
					IncomeDistributionEntryInfo entryInfoNowCha = null;
					IncomeDistributionEntryInfo entryInfoNowCon = null;
					//IncomeDistributionEntryCollection incomeDistributionEntryCollection = collection;
					int size = collection.size();
					for (int i = 0; i < size; i++) {
						IncomeDistributionEntryInfo entryInfo = collection.get(i);
						if(Integer.valueOf(firstCalculateTime)>Integer.valueOf(entryInfo.getPeriod())){
							if(entryInfo.getIncomeType().equals(incomeType.CONSULTINGFEES)){
								sumCon=sumCon.add(entryInfo.getDistributionSum());
							}
							if(entryInfo.getIncomeType().equals(incomeType.INTERESTINCOME)){
								sumInt=sumInt.add(entryInfo.getDistributionSum());
							}
							if(entryInfo.getIncomeType().equals(incomeType.POUNDAGE)){
								sumCha=sumCha.add(entryInfo.getDistributionSum());
							}
							listIncome.add(entryInfo);
						}else if(Integer.valueOf(firstCalculateTime)==Integer.valueOf(entryInfo.getPeriod())){
							if(entryInfo.getIncomeType().equals(incomeType.CONSULTINGFEES)){
								entryInfoNowCon = entryInfo;
							}
							if(entryInfo.getIncomeType().equals(incomeType.INTERESTINCOME)){
								entryInfoNowInt = entryInfo;
							}
							if(entryInfo.getIncomeType().equals(incomeType.POUNDAGE)){
								entryInfoNowCha = entryInfo;
							}
						}
					}
					if(entryInfoNowInt!=null){
						entryInfoNowInt.setDistributionSum(entryInfoNowInt.getDistributionSum().add(sumInt));
					}
					if(entryInfoNowCha!=null){
						entryInfoNowCha.setDistributionSum(entryInfoNowCha.getDistributionSum().add(sumCha));
					}
					if(entryInfoNowCon!=null){
						entryInfoNowCon.setDistributionSum(entryInfoNowCon.getDistributionSum().add(sumCon));
					}
					for (int i = 0; i < listIncome.size(); i++) {
						collection.remove(listIncome.get(i));
					}
				}*/
				distributionInfo.getEntrys().clear();
				for (int i = 0; i < collection.size(); i++) {	
					if(oldCharge.compareTo(BigDecimal.ZERO)==0&&isHistoryCha&&collection.get(i).getIncomeType().equals(incomeType.POUNDAGE)&&!info.containsKey("返利分摊")&&!TenContcollection.get(0).isIsXW()){
						collection.get(i).setDistributionSum(BigDecimal.ZERO);
					}
					if(oldConsult.compareTo(BigDecimal.ZERO)==0&&isHistoryCon&&collection.get(i).getIncomeType().equals(incomeType.CONSULTINGFEES)&&!info.containsKey("返利分摊")&&!TenContcollection.get(0).isIsXW()){
						collection.get(i).setDistributionSum(BigDecimal.ZERO);
					}
					distributionInfo.getEntrys().add(collection.get(i));
				}
				distributionInfo.getEntrys().sort("period");
				//设置控制单元
				distributionInfo.setCU(TenContcollection.get(0).getCU());
				IncomeDistributionFactory.getLocalInstance(ctx).save(distributionInfo);
			}
			/*if(TenContcollection.get(0).isIsXW()&&isNotFirst&&(firstCalculateTime!=0)){
				BigDecimal sumInt = BigDecimal.ZERO;//当前期间之前的利息收入分布合计
				BigDecimal sumCon = BigDecimal.ZERO;//当前期间之前的咨询费收入分布合计
				BigDecimal sumCha = BigDecimal.ZERO;//当前期间之前的手续费收入分布合计
				TenantContractRevCalEntryInfo entryInfoNow = null;
				//TenantContractRevCalEntryCollection contractRevCalEntryCollection = revCalEntryCollection;
				int size = revCalEntryCollection.size();
				for (int i = 0; i < size; i++) {
					TenantContractRevCalEntryInfo entryInfo = revCalEntryCollection.get(i);
					if(firstCalculateTime == Integer.valueOf(entryInfo.getPeriod())){
						entryInfoNow = entryInfo;
					}
					if(firstCalculateTime > Integer.valueOf(entryInfo.getPeriod())){
						sumInt=sumInt.add(entryInfo.getNoTaxInterest());
						sumCon=sumCon.add(entryInfo.getNoTaxConsultFee());
						sumCha=sumCha.add(entryInfo.getNoTaxHandFee());
						listTenRev.add(entryInfo);
					}
				}
				entryInfoNow.setNoTaxInterest(entryInfoNow.getNoTaxInterest().add(sumInt));
				entryInfoNow.setNoTaxAccrualBud(entryInfoNow.getNoTaxAccrualBud().add(sumInt));
				entryInfoNow.setNoTaxConsultFee(entryInfoNow.getNoTaxConsultFee().add(sumCon));
				entryInfoNow.setNoTaxConsultFeeBud(entryInfoNow.getNoTaxConsultFeeBud().add(sumCon));
				entryInfoNow.setNoTaxHandFee(entryInfoNow.getNoTaxHandFee().add(sumCha));
				entryInfoNow.setNoTaxHandFeeBud(entryInfoNow.getNoTaxHandFeeBud().add(sumCha));
				for (int i = 0; i < listTenRev.size(); i++) {
					revCalEntryCollection.remove(listTenRev.get(i));
				}
			}*/
			//info.getRevCalEntry().clear();
			for (int i = 0; i < revCalEntryCollection.size(); i++) {	
				if(oldCharge.compareTo(BigDecimal.ZERO)==0&&isHistoryCha&&!info.containsKey("返利分摊")&&!TenContcollection.get(0).isIsXW()){
					revCalEntryCollection.get(i).setNoTaxHandFee(BigDecimal.ZERO);
					revCalEntryCollection.get(i).setNoTaxHandFeeBud(BigDecimal.ZERO);
				}
				if(oldConsult.compareTo(BigDecimal.ZERO)==0&&isHistoryCon&&!info.containsKey("返利分摊")&&!TenContcollection.get(0).isIsXW()){
					revCalEntryCollection.get(i).setNoTaxConsultFee(BigDecimal.ZERO);
					revCalEntryCollection.get(i).setNoTaxConsultFeeBud(BigDecimal.ZERO);
				}
			}
			info.getRevCalEntry().sort("period");
			info.setIsCalculateIn(false);
			TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(info.getId()),info);
		} catch (Exception e) {
			System.out.println("合同号为："+info.getNumber()+"收入分布测算失败,失败原因为："+e.getMessage());
			e.printStackTrace();
			throw new EASBizException(new NumericExceptionSubItem("","收入分布测算失败，失败原因：incomeCountMonth："+e.getMessage())); 
		}
	}

	/**
	 * 获取当前会计期间
	 * @return 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	public static PeriodInfo getPeriod(Context ctx,CompanyOrgUnitInfo companyOrgUnitInfo) throws BOSException, EASBizException{
		try {
			//CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
			CompanyOrgUnitInfo companyInfo = ContextUtil.getCurrentFIUnit(ctx);
			ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getLocalInstance(ctx);
			if(ctx!=null){
				System.out.println(ctx.toString());
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","----ctx为空------"));
			}
			String oql = "";
			if(companyInfo==null||(companyInfo!=null&&companyInfo.getNumber().equals("GKZL"))){
				oql = " where company='"+companyOrgUnitInfo.getId()
				+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
			}else{
				oql = " where company='"+companyInfo.getId()
				+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
			}
			PeriodInfo currentPeriod = null;
			if(!"".equals(oql)){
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
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","获取当前会计期间失败,查询期间oql语句异常"));
			}
			return currentPeriod;
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("","获取当前会计期间失败"+e));
		}
	}
	
	
	
	
	//	/**
	//	 * 根据合同号，对合同收入分布进行测算
	//	 * @param number
	//	 * @throws Exception
	//	 */
	//	public static synchronized  void incomeCount(TenantContractInfo info,Context ctx) throws Exception{
	//		long startTime = System.currentTimeMillis(); // 获取开始时间
	//		if(info ==null){
	//			System.out.println("合同不存在");
	//			throw new Exception("合同不存在");
	//		}
	//		try {
	//			String id = "";
	//			String sumId = "";
	//			Date startDate = null;
	//			Date endDate = null;
	//			BigDecimal oldAdjustAmount = new BigDecimal(0.00);
	//			Date today = new Date();
	//			//日期格式话处理
	//			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM");
	//			String todayMonth = simpleDateFormat.format(today);
	//			Map<Date, Object> map = new HashMap<Date, Object>();
	//			//根据合同编号查找对应合同
	//			//TenantContractInfo info = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo("select * ,entrys.*,OtherEntrys.*,AssEntrys.*,CashEntry.*,RevCalEntry.* where number = '"+number+"' and isLast =1");
	//			//获取对应合同的收入分布分录
	//			TenantContractRevCalEntryCollection calEntryCollection =  info.getRevCalEntry();
	//			//收入分布表单
	//			IncomeDistributionInfo distributionInfo = null;
	//			//收入分布表单分录
	//			IncomeDistributionEntryCollection distributionEntryCollection = null;
	//			//收入汇总表单
	//			IncomeSummaryInfo summaryInfo = null;
	//			//获取对应合同的收入分布数据
	//			IncomeDistributionCollection disCollection = IncomeDistributionFactory.getLocalInstance(ctx).getIncomeDistributionCollection("select *,bizNumber.*,entrys.* where bizNumber.number = '"+info.getNumber()+"'");
	//			if(disCollection.size()>0){
	//				//如果存在则将原来的数据进行删除
	//				IncomeDistributionFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(disCollection.get(0).getId()));
	//			}
	//			//如果合同的收入分布分录中存在数据，则收入分布汇总表单肯定也会存在数据，则去获取对应的数据
	//			IncomeSummaryCollection sumCollection = IncomeSummaryFactory.getLocalInstance(ctx).getIncomeSummaryCollection(" select *,bizNumber.*,entrys.* where bizNumber.number = '"+info.getNumber()+"'");
	//			if(sumCollection.size()>0){
	//				oldAdjustAmount = sumCollection.get(0).getAdjustAmount();
	//				oldAdjustAmount = oldAdjustAmount == null?BigDecimal.ZERO:oldAdjustAmount;
	//				IncomeSummaryFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(sumCollection.get(0).getId()));
	//			}
	//			//判断如果合同收入分布分录中是否存在数据
	//			if(calEntryCollection.size()>0){
	//				//如果存在则将之前的数据进行清空
	//				calEntryCollection.clear();
	//				TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(info.getId()),info);
	//			}
	//			//new一个新的收入分布表单，并对单据头字段进行赋值
	//			distributionInfo = new IncomeDistributionInfo();
	//			distributionInfo.setTenant(info.getTenant());
	//			distributionInfo.setBizNumber(info);
	//			distributionInfo.setCompany(info.getCompany());
	//			distributionEntryCollection = distributionInfo.getEntrys();
	//			//重新new一个新收入分布汇总的对象，并同步对字段进行赋值
	//			summaryInfo = new IncomeSummaryInfo();
	//			summaryInfo.setCompany(info.getCompany());
	//			summaryInfo.setBizType(info.getTenBizType());
	//			summaryInfo.setStartDate(info.getStartDate());
	//			summaryInfo.setStatus(info.getInterestState());
	//			summaryInfo.setTenant(info.getTenant());
	//			summaryInfo.setBizNumber(info);
	//			//通过sql查询对应合同的现金流分录，并且按照计划日期排序并且对金额进行合并
	//			String cashSql = " SELECT t3.cfplandate as plandate,sum(t3.sumamount) amount FROM ("
	//								+"SELECT t1.cfplandate,sum(t1.cfamount) as sumamount,t2.Fnumber,t2.fname_l2 FROM  CT_BUS_TenantContractCashEntry t1"
	//								+"left join  CT_BAS_CostType t2 on t1.cfcostTypeid = t2.fid"
	//								+"where t1.fparentid = '"+info.getId()+"' and t2.fnumber <> 'feetype21' and t2.fnumber <> 'feetype22'  group by t1.cfplandate,t2.Fnumber,t2.fname_l2)t3 group by t3.cfplandate";
	//			//ISQLExecutor executor = SQLExecutorFactory.getRemoteInstance(cashSql);
	//			IRowSet rowSet = DbUtil.executeQuery(ctx, cashSql);
	//			if(rowSet.size()<=0){
	//				System.out.println("业务编号为："+info.getNumber()+"合同的现金流数据不存在");
	//				throw new Exception("业务编号为："+info.getNumber()+"合同的现金流数据不存在");
	//			}
	//			while (rowSet.next()) {
	//				//判断当前是否是第一条数据，并且将第一条数据的计划日期设置为开始日期方便后续对日期按照天进行拆分
	//				if(rowSet.isFirst()){
	//					startDate = rowSet.getDate("planDate");
	//					//判断当前是否是最后一条数据，并且将最后一条数据的计划日期设置为结束日期方便后续对日期按照天进行拆分
	//				}else if(rowSet.isLast()){
	//					endDate = rowSet.getDate("planDate");
	//				}
	//				//将对应的日期与金额放入map集中，方便后续逻辑使用
	//				map.put(rowSet.getDate("planDate"), rowSet.getBigDecimal("sumAmount"));
	//			}
	//			//通过合同Number查找对应的收入分布测算数据
	//			String sql = " select top 1 * from CT_BIL_IncomeCalculate where fnumber = '"+info.getNumber()+"' and fdescription is  null order by fdescription";
	//			//ISQLExecutor sqlExe = SQLExecutorFactory.getRemoteInstance(sql);
	//			IRowSet set = DbUtil.executeQuery(ctx, sql);
	//			set.size();
	//			//当月之前的所有应收利息合计（此数据只有在收入分布有变更时需要使用）
	//			BigDecimal oldSum = new BigDecimal(0.00);
	//			//判断如果存在对应的收入测算数据，则通过oql语句对数据进行查找（此处先去通过sql语句查找一次，是为了保证oql语句肯定可以查到数据，避免金蝶标准oql查找不到数据报错）
	//			if(set.size()>0){
	//				set.next();
	//				//通过合同编号查找对应的收入分布测算，查找出来之后对之前的收入分布进行进行版本化处理
	//				IncomeCalculateInfo calculateInfo = calculateInfo = IncomeCalculateFactory.getLocalInstance(ctx).getIncomeCalculateInfo("where id = '"+set.getString("FID")+"'");
	//				Date date = new Date();
	//				//在之前的收入分布测算中描述字段塞入时间，精确到毫秒
	//				calculateInfo.setDescription(String.valueOf(date.getTime()));
	//				//通过ID去查找对应分录，并将当月起之前所有的应收
	//				sql= "select SUM(CFRecInterest) as sumAmount from CT_BIL_IncomeCalculateEntry where fparentId = '"+calculateInfo.getId()+"' and CFMonth <"+todayMonth;
	//				//ISQLExecutor sqlExecutor = SQLExecutorFactory.getRemoteInstance(sql);
	//				IRowSet rows = DbUtil.executeQuery(ctx, sql);
	//				if(rows.next()){
	//					oldSum = rows.getBigDecimal("sumAmount");
	//				}
	//				IncomeCalculateFactory.getLocalInstance(ctx).update(new ObjectUuidPK(calculateInfo.getId()), calculateInfo);
	//			}
	//			//新建一个收入测算分布对象
	//			IncomeCalculateInfo calculateInfo= new IncomeCalculateInfo();
	//			calculateInfo.setNumber(info.getNumber());
	//			//获取收入分布测算的分录，方便后面进行数据填充
	//			IncomeCalculateEntryCollection collection = calculateInfo.getEntrys();
	//			//调取时间拆分的方法，按照起始日期，结束日期按天进行拆分
	//			List<Date> timeList = dateSplit(startDate, endDate);
	//			List<Double> flowInArr = new ArrayList<Double>();
	//			//循环将拆分好的时间填充进收入分布测算表的分录中
	//			for (int i = 0; i < timeList.size(); i++) {
	//				if(i!=0){
	//					new Date(timeList.get(i - 1).getTime()
	//							- (24 * 60 * 60 * 1000));
	//				}
	//				//新建一个收入测算的分录对象
	//				IncomeCalculateEntryInfo entry = new IncomeCalculateEntryInfo();
	//				//将日期填充进入日期字段
	//				entry.setDate(timeList.get(i));
	//				//判断拆分后的日期在map中是否存在，存在的话将对应金额放入现金流字段
	//				if(map.containsKey(timeList.get(i))){
	//					Object object = map.get(timeList.get(i));
	//					if(object==null){
	//						throw new Exception("计划日期为："+timeList.get(i)+"对应的金额不存在");
	//					}
	//					entry.setCashFlow((BigDecimal) map.get(timeList.get(i)));
	//					BigDecimal amount = (BigDecimal) map.get(timeList.get(i));
	//					//将现金流对应金额放入集合中，方便后续计算IRR时使用
	//					flowInArr.add(amount.doubleValue());
	//				}else{
	//					//如果map集合中不存在对应日期，则将这一天的现金流置为零，并将对应数据放入几何中。
	//					entry.setCashFlow(BigDecimal.ZERO);
	//					flowInArr.add(Double.valueOf("0.00"));
	//				}
	//				//将拆分后的时间格式化为“YYYYMM”格式，填充进入月份字段，方便后面按月统计收入分布时，使用。
	//				entry.setMonth(simpleDateFormat.format(timeList.get(i)));
	//				if(i==0){
	//					//判断如果为第一期收入，则用“0”减去对应的现金流，放入摊余成本字段
	//					entry.setAmortizedCost(BigDecimal.ZERO.subtract((BigDecimal) map.get(timeList.get(i))));
	//				}
	//				//将分录对象填充进入，分录的对象集合中
	//				collection.add(entry);
	//			}
	//			IObjectPK  objectPK = null;
	//			IncomeCalculateEntryCollection entryCollection = null;
	//			//将新建的收入分布测算对象进行保存，并获取对应的ID
	//			objectPK=  IncomeCalculateFactory.getLocalInstance(ctx).save(calculateInfo);
	//			//根据ID获取对应的收入分布分录对象集合
	//			entryCollection = IncomeCalculateEntryFactory.getLocalInstance(ctx).getIncomeCalculateEntryCollection("where parent = '"+objectPK.toString()+"' order by date");
	//			//用之前的每天对应的现金流数据对IRR进行测算
	//			double IRR = getIrr(flowInArr)*365;
	//			//用算好的IRR除去365计算出平均的IRR值
	//			BigDecimal avgIRR =  BigDecimal.valueOf(IRR/365).setScale(10,BigDecimal.ROUND_HALF_EVEN);
	//			//new一个金额字段，后面对每天的应收利息进行总和，方便在最后一期时计算使用
	//			BigDecimal recInterestSUM = new BigDecimal(0.00);
	//			for (int i = 0; i < entryCollection.size(); i++) {
	//				//收入分布测算表，第一行数据不进行计算，从第二天开始计算利息，本金
	//				if (i>0&&i!=entryCollection.size()-1) {
	//					//每天应收利息 = 前一天的摊余成本*平均的IRR值（四舍五入保留两位小数）
	//					BigDecimal recInterest = entryCollection.get(i-1).getAmortizedCost().multiply(avgIRR).setScale(2,BigDecimal.ROUND_HALF_EVEN);
	//					//将计算出来的每天的应收利息进行总和
	//					recInterestSUM = recInterestSUM.add(recInterest);
	//					//将利息金额数据放入对应字段
	//					entryCollection.get(i).setRecInterest(recInterest);
	//					//本金金额 = 当天的现金流-当天应收利息
	//					BigDecimal principal = entryCollection.get(i).getCashFlow().subtract(recInterest);
	//					//将本金放入对应字段
	//					entryCollection.get(i).setPrincipal(principal);
	//					//当天摊余成本 = 前一天的摊余成本-当天的本金
	//					entryCollection.get(i).setAmortizedCost(entryCollection.get(i-1).getAmortizedCost().subtract(principal));
	//					//判断是否是收入分布的最后一期
	//				}else if(i == entryCollection.size()-1){
	//					//最后一期将摊余成本置为零
	//					entryCollection.get(i).setAmortizedCost(new BigDecimal(0.00));
	//					//合同利息总额
	//					BigDecimal totalInterest = info.getTotalInterest() == null?new BigDecimal(0.00):info.getTotalInterest();
	//					//合同咨询费
	//					BigDecimal consult = info.getConsult() == null?new BigDecimal(0.00):info.getConsult();
	//					//合同手续费
	//					BigDecimal charge = info.getCharge() == null?new BigDecimal(0.00):info.getCharge();
	//					//最后一期应收利息 = （对应合同的利息总额 + 咨询费 + 手续费）- 每一天应收利息的总和
	//					BigDecimal interest = ((totalInterest.add(consult)).add(charge)).subtract(recInterestSUM).setScale(2,BigDecimal.ROUND_HALF_EVEN);
	//					entryCollection.get(i).setRecInterest(interest);
	//					//本金金额 = 当天的现金流-当天应收利息
	//					entryCollection.get(i).setPrincipal(entryCollection.get(i).getCashFlow().subtract(interest));
	//				}
	//				//将计算好的数据更新至数据库中
	//				IncomeCalculateEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK (entryCollection.get(i).getId()),entryCollection.get(i));
	//			}
	//			//通过sql查找对应的收入测算表，并按照月份对应收利息进行统计
	//			sql = "select sum(CFRecInterest) as sumAmount,cfMonth from  CT_BIL_IncomeCalculateEntry where fparentid = '"+objectPK.toString()+"' group by cfmonth order by cfmonth ";
	//			//ISQLExecutor sqlExecutor = SQLExecutorFactory.getRemoteInstance(sql);
	//			IRowSet rows = DbUtil.executeQuery(ctx, sql);
	//			BigDecimal nowSum = new BigDecimal(0.00);
	//			BigDecimal distributionSum = new BigDecimal(0.00);
	//			//对汇总好的收入分布测算数据进行循环，并将对应的结果数ha据放入合同收入分布分录，收入分布表单，收入汇总中
	//			while (rows.next()) {
	//				//重新new一个合同收入分布分录对象
	//				TenantContractRevCalEntryInfo calEntryInfo = new TenantContractRevCalEntryInfo();
	//				//重新new一个收入分布单据分录对象
	//				IncomeDistributionEntryInfo distributionEntryInfo = new IncomeDistributionEntryInfo();
	//				//对收入分布单据分录中的业务类型进行赋值
	//				distributionEntryInfo.setBizType(info.getTenBizType());
	//				//对收入分布单据分录中的起租日进行赋值
	//				distributionEntryInfo.setStartDate(info.getStartDate());
	//				String month = rows.getString("cfMonth");
	//				//对合同收入分布分录对象的期间进行赋值
	//				calEntryInfo.setPeriod(month);
	//				//对收入分布单据分录中的期间进行赋值
	//				distributionEntryInfo.setPeriod(month);
	//				BigDecimal decimal = rows.getBigDecimal("sumAmount");
	//				//判断当前日期跟收入分布测算中的期间日期是否相等，不相等的话进行相加，方便后续计算使用
	//				if(!todayMonth.equals(month.trim())){
	//					nowSum = nowSum.add(decimal);
	//				}
	//				//判断当前日期跟收入分布测算中的期间日期是否相等
	//				if(set.size()>0&&todayMonth.equals(month.trim())){
	//					/*相等的话则按照用新的收入分布测算数据对当期之前的应收利息数据进行汇总，然后减去老数据截止当期之前应收利息合计，
	//				算出来的差额跟汇总至当期应收利息中，写入当月*/
	//					calEntryInfo.setNoTaxInterest(decimal.add(nowSum.subtract(oldSum)));
	//					distributionEntryInfo.setDistributionSum(decimal.add(nowSum.subtract(oldSum)));
	//					//收入分布汇总计算，对每一期的收入分布进行汇总，放入收入汇总对应字段
	//					distributionSum = distributionSum.add(decimal.add(nowSum.subtract(oldSum)));
	//				}else{
	//					//如果判断日期不同，则将新的收入分布应收利息写入
	//					calEntryInfo.setNoTaxInterest(decimal);
	//					distributionEntryInfo.setDistributionSum(decimal);
	//					//收入分布汇总计算，对每一期的收入分布进行汇总，放入收入汇总对应字段
	//					distributionSum = distributionSum.add(decimal.add(nowSum.subtract(oldSum)));
	//				}
	//				//在分录集合中添加分录对象
	//				calEntryCollection.add(calEntryInfo);
	//				distributionEntryCollection.add(distributionEntryInfo);
	//			}
	//			//将计算结果写入收入汇总对应字段
	//			summaryInfo.setDistributionSum(distributionSum);
	//			//获取合同数据对收入汇总中的不含税收入字段值进行计算
	//			TenantContractAssEntryCollection assEntryCollection =  TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select *   where parent = '"+info.getId()+"'");
	//			BigDecimal noTaxAmount = new BigDecimal(0.00);
	//			for (int i = 0; i < assEntryCollection.size(); i++) {
	//				TenantContractAssEntryInfo assEntryInfo =  assEntryCollection.get(i);
	//				TaxRateInfo rateInfo =  assEntryInfo.getTaxRate();
	//				BigDecimal rate = new BigDecimal(0.00);
	//				String costTypeNumber = "";
	//				if(rateInfo!=null){
	//					rateInfo = TaxRateFactory.getLocalInstance(ctx).getTaxRateInfo(new ObjectUuidPK(rateInfo.getId()));
	//					rate = rateInfo.getTax().divide(new BigDecimal(100));
	//					costTypeNumber = CostTypeFactory.getLocalInstance(ctx).getCostTypeInfo(new ObjectUuidPK(assEntryInfo.getCostType().getId())).getNumber();
	//				}
	//				if(costTypeNumber.equals("feetype1")||costTypeNumber.equals("feetype3")||(costTypeNumber.equals("feetype24")&&info.isIsNotShare()==true)){
	//					BigDecimal decimal = (assEntryInfo.getTaxAmount().divide(rate.add(BigDecimal.ONE),4,BigDecimal.ROUND_HALF_EVEN));
	//					//合同收付情况分录数据不含税金额合计
	//					noTaxAmount = noTaxAmount.add(decimal);
	//				}
	//			}
	//			//收入汇总不含税收入合计
	//			BigDecimal sumNotTaxAmount = info.getTotalInterestNoTax().add(noTaxAmount);
	//			summaryInfo.setNoTaxAmount(sumNotTaxAmount);
	//			summaryInfo.setAdjustAmount(oldAdjustAmount);
	//			summaryInfo.setDifference(distributionSum.subtract(sumNotTaxAmount.add(oldAdjustAmount)));
	//			//将收入分布表单先进行保存，并获取到返回的表单ID，方便后续update时使用
	//			IObjectPK objPK =  IncomeDistributionFactory.getLocalInstance(ctx).save(distributionInfo);
	//			id = objPK.toString();
	//			//将收入汇总表单先进行保存
	//			IObjectPK objectSumId =  IncomeSummaryFactory.getLocalInstance(ctx).save(summaryInfo);
	//			sumId = objectSumId.toString();
	//			//对收入分布表单数据进行更新
	//			IncomeDistributionFactory.getLocalInstance(ctx).update(new ObjectUuidPK(id),distributionInfo);
	//			//对合同收入分布进行更新
	//			TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(info.getId()),info);
	//			//对收入分布汇总进行更新
	//			IncomeSummaryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(sumId), summaryInfo);
	//			long endTime = System.currentTimeMillis(); // 获取开始时间
	//			System.out.println("合同编号为："+info.getNumber()+"的收入分布测算完成，共耗时："+(startTime-endTime)/1000+"秒");
	//		} catch (Exception e) {
	//			System.out.println("合同编号为："+info.getNumber()+"的收入分布测算失败,失败原因为："+e.getMessage());
	//			e.printStackTrace();
	//		}
	//	}
	
	private static boolean isBelongsCurrentYear(int current, int month){
		BigDecimal subtract = BigDecimal.valueOf(current).subtract(BigDecimal.valueOf(month)).abs();
		if (subtract.compareTo(new BigDecimal(10)) <= 0) {
			return true;
		} else {
			return false;
		}
	}
	
	private static BigDecimal getMonthDifference(String month){
		BigDecimal result = BigDecimal.ONE;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
		Calendar instance = Calendar.getInstance();
		try {
			Date date1 = sdf.parse(month);
			instance.setTime(date1);
			result = BigDecimal.valueOf(12 - instance.get(Calendar.MONTH));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}
}
