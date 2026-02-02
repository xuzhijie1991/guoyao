package com.kingdee.eas.custom.util;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemCollection;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.assistant.IPeriod;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.IGeneralAsstActType;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.bills.DistributionTaxInCollection;
import com.kingdee.eas.custom.bills.DistributionTaxInEntryCollection;
import com.kingdee.eas.custom.bills.DistributionTaxInEntryFactory;
import com.kingdee.eas.custom.bills.DistributionTaxInEntryInfo;
import com.kingdee.eas.custom.bills.DistributionTaxInFactory;
import com.kingdee.eas.custom.bills.DistributionTaxInInfo;
import com.kingdee.eas.custom.bills.IDistributionTaxIn;
import com.kingdee.eas.custom.bills.IIncomeCalculate;
import com.kingdee.eas.custom.bills.IIncomeDistribution;
import com.kingdee.eas.custom.bills.IIncomeDistributionEntry;
import com.kingdee.eas.custom.bills.IIncomeSummary;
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
import com.kingdee.eas.custom.businessbills.ITenantContract;
import com.kingdee.eas.custom.businessbills.ITenantContractCashEntry;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.custom.businessbills.interestState;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.gl.stopstartofinterest.utils.StopStartInterestUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * @author xuehe
 *
 */
/**
 * @author xuehe
 *
 */
public class IncomeDisUtilNew{
	
	 private Context ctx; //上下文
	 private TenantContractInfo info; //需要被计算收入分布的合同对象
	 private int currentPeriodNumber;
	 private boolean needCalIncome; //是否需要计算
	 private String errorInfo;   //错误信息
	 
		//日期格式化处理
	 private	SimpleDateFormat monthFormat ;
	 private	SimpleDateFormat dayFormat;
	 
		TenantContractInfo relateInfo ;  //关联主合同
		GeneralAsstActTypeInfo asstConInfo ; //关联自定义核算项目
		IncomeDistributionInfo incomeDisInfo;//收入分布对象，每个合同只有一个的
		IncomeSummaryCollection incomeSumCol;//收入汇总对象，每个合同可有三条
	   // IncomeCalculateCollection incomeDayCol;//日测算对象，每个合同可有四条     测试发现加载日测算旧数据消耗了大量时间，没必要
	    DistributionTaxInCollection incomeMonthCol;//月测算对象，每个合同可有三条
	   
	    Date startDate;
		Date endDate;
		//历史咨询费的收入汇总调整金额
		BigDecimal oldAdjustAmountCon;
		//历史手续费的收入汇总调整金额
		BigDecimal oldAdjustAmountCha;
		//历史利息的收入汇总调整金额
		BigDecimal oldAdjustAmountInt;
		//历史咨询费的收入汇总备注
		String oldRemarkCon ;
		//历史手续费的收入汇总备注
		String oldRemarkCha;
		//历史利息的收入汇总备注
		String oldRemarkInt ;
	 
		//当前期间之前所有的咨询费收入之和
		BigDecimal oldConsult ;
		//当前期间之前所有的手续费收入之和
		BigDecimal oldCharge;
		//当前期间之前所有的利息收入之和
		BigDecimal oldInterest ;
		
		BigDecimal oldChargeBud;
		BigDecimal oldConsultBud;
		BigDecimal oldInterestBud;
		
		//最终计算的合计
		BigDecimal sumConsult;
		BigDecimal sumCharge;
		BigDecimal sumInterest;
		
		//是否第一次计算收入分布
		boolean  isNotFirst ;
	 

		IIncomeDistribution iid=null;
		IIncomeDistributionEntry iide=null;
		IIncomeSummary iis=null;
		IIncomeCalculate iic=null;
		IDistributionTaxIn idt=null;
		ITenantContract itc=null;
		ITenantContractCashEntry itcce=null;
		IGeneralAsstActType iga=null;
		ISystemStatusCtrol issc =null;
		IPeriod ip=null;
		CompanyOrgUnitInfo defaultCom=null;
		UserInfo defaultUser=null;
		
	//构造函数
	 public IncomeDisUtilNew(Context _ctx,TenantContractInfo _info)throws Exception{
		   ctx=_ctx;
		   info=_info;
		   
		   currentPeriodNumber=0;
		    needCalIncome = true;	 
			//记录错误的信息
			errorInfo="未执行";
			
			monthFormat = new SimpleDateFormat("yyyyMM");
			dayFormat = new SimpleDateFormat("yyyyMMdd"); 
		  
			if(info ==null){
			  errorInfo="计算收入分布时合同参数传入有误，终止计算！！";
				MyLogUtil.writeIncomeCalLog(errorInfo, null);
				throw new Exception(errorInfo);
		    }
			 
           //额外携带的参数
			if(info.containsKey("needCalIncome")){
				Object obj=info.get("needCalIncome");
				if(obj instanceof Boolean){
					needCalIncome=(Boolean)obj;
				}
			}
			

		 
		     startDate = null;
			 endDate = null;
			 
			 //加载收入汇总时获取的字段
			//历史咨询费的收入汇总调整金额
			 oldAdjustAmountCon = new BigDecimal(0.00);
			//历史手续费的收入汇总调整金额
			 oldAdjustAmountCha = new BigDecimal(0.00);
			//历史利息的收入汇总调整金额
			 oldAdjustAmountInt = new BigDecimal(0.00);
			//历史咨询费的收入汇总备注
			 oldRemarkCon = "";
			//历史手续费的收入汇总备注
			 oldRemarkCha = "";
			//历史利息的收入汇总备注
			 oldRemarkInt = "";
			
			 //加载收入分布时获取的字段
			 //当前期间之前所有的咨询费收入之和
				 oldConsult =BigDecimal.ZERO;
				//当前期间之前所有的手续费收入之和
				 oldCharge =BigDecimal.ZERO;
				//当前期间之前所有的利息收入之和
				 oldInterest =BigDecimal.ZERO;
				
				 oldConsultBud=BigDecimal.ZERO;
				 oldChargeBud=BigDecimal.ZERO;
				 oldInterestBud=BigDecimal.ZERO;
				 
					 sumConsult =BigDecimal.ZERO;
					 sumCharge=BigDecimal.ZERO;
					 sumInterest=BigDecimal.ZERO;
				 //是否第一次计算收入分布
				  isNotFirst = false;
				  
				 relateInfo  = null;
				 asstConInfo = null;
				 incomeDisInfo=null;
				 incomeSumCol=null;
				// incomeDayCol=null;
				 incomeMonthCol=null;
	 }
	 
	/**
	 * 根据开始日期，结束日期按天（自然日）对时间进行拆分
	 * @param startDate  开始时间 
	 * @param endDate    结束时间
	 * @return    返回拆分好的时间集合
	 * @throws Exception
	 */
	@SuppressWarnings("unused")
	private static List<Date> dateSplit(Date startDate, Date endDate) {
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
		while(LOOPNUM>0){  //如果暴利(真实内部收益率大于100%)或者亏钱(真实年内部收益率小于0%)，这里就会无效计算1000次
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
	public synchronized  void updateIncomeSummaryNoTaxAmount() throws Exception{ 
	    loadFactory();
	    loadData();
	    loadIncomeSum();

		if(incomeSumCol.size()<=0){
			return ; //如果该合同没有收入汇总.......
		}
		//获取合同数据对收入汇总中的不含税收入字段值进行计算
		TenantContractAssEntryCollection assEntryCollection =info.getAssEntrys();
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
				costTypeNumber =assEntryInfo.getCostType().getNumber();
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
		
		
		for(int i=0;i<incomeSumCol.size();i++)
		{
			boolean needUpdate=false;
			IncomeSummaryInfo sinfo = incomeSumCol.get(i);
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
			    iis.updatePartial(sinfo, sc);
			}	
		}	
	}
	
	private void loadFactory()throws BOSException{
		MyLogUtil.writeIncomeCalLog("开始加载工厂类",info.getId().toString());
		if(ctx==null){
			iid=IncomeDistributionFactory.getRemoteInstance();
			iide=IncomeDistributionEntryFactory.getRemoteInstance();
			iis=IncomeSummaryFactory.getRemoteInstance();
			iic=IncomeCalculateFactory.getRemoteInstance();
			idt=DistributionTaxInFactory.getRemoteInstance();
			itc=TenantContractFactory.getRemoteInstance();
			itcce=TenantContractCashEntryFactory.getRemoteInstance();
			iga=GeneralAsstActTypeFactory.getRemoteInstance();
			issc=SystemStatusCtrolFactory.getRemoteInstance();
		    ip=PeriodFactory.getRemoteInstance();
		
		  defaultCom= SysContext.getSysContext().getCurrentFIUnit();
		  defaultUser= SysContext.getSysContext().getCurrentUserInfo();
		}
		else{
			iid=IncomeDistributionFactory.getLocalInstance(ctx);	
			iide=IncomeDistributionEntryFactory.getLocalInstance(ctx);
			iis=IncomeSummaryFactory.getLocalInstance(ctx);
			iic=IncomeCalculateFactory.getLocalInstance(ctx);
			idt=DistributionTaxInFactory.getLocalInstance(ctx);
			itc=TenantContractFactory.getLocalInstance(ctx);
			itcce=TenantContractCashEntryFactory.getLocalInstance(ctx);
		   iga=GeneralAsstActTypeFactory.getLocalInstance(ctx);
		   issc=SystemStatusCtrolFactory.getLocalInstance(ctx);
		  ip=PeriodFactory.getLocalInstance(ctx);
		  
		  defaultCom=ContextUtil.getCurrentFIUnit(ctx);
		  defaultUser=ContextUtil.getCurrentUserInfo(ctx);
		}
		
		
	}
	
	private void loadData()throws EASBizException{
		MyLogUtil.writeIncomeCalLog("开始加载基础数据",info.getId().toString());
		//加载info与period
		try{
		info =itc.getTenantContractInfo("select *,bizTypeDisplay.*,AssEntrys.*,AssEntrys.costType.*,CashEntry.*,RevCalEntry.*  where id = '"+info.getId()+"'");
		}catch(Exception e){
			errorInfo="获取合同详细数据失败"+e.getMessage();
			MyLogUtil.writeIncomeCalLog(errorInfo,info.getId().toString());
			throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
		}
		try{
			CompanyOrgUnitInfo company=info.getCompany();
		    String periodOql = "";
		  if(defaultCom==null||(defaultCom!=null&&defaultCom.getNumber().equals("GKZL"))){
			periodOql = " where company='"+company.getId()
			+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
		}else{
			periodOql = " where company='"+defaultCom.getId()
			+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
		}
		SystemStatusCtrolInfo ssc =issc.getSystemStatusCtrolInfo(periodOql);
		PeriodInfo currentPeriod=ip.getPeriodInfo(new ObjectUuidPK(ssc.getCurrentPeriod().getId()));
		currentPeriodNumber=currentPeriod.getNumber();
		}catch(Exception e){
			errorInfo="获取当前会计期间失败"+e.getMessage();
			MyLogUtil.writeIncomeCalLog(errorInfo,info.getId().toString());
			throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
		}
		  //加载预算
		  TenantContractRevCalEntryCollection calEntryCollection =  info.getRevCalEntry();
		   if(calEntryCollection.size()>0&&info.getExportDate()==null){
			}else{
				//加载预算数据预算字段计算当前期间之前的收入合计
				for (int i = 0; i < info.getRevCalEntry().size(); i++) {
					if(currentPeriodNumber<=Integer.valueOf(info.getRevCalEntry().get(i).getPeriod())){	
						//list.add(info.getRevCalEntry().get(i));
					}else{
						//预算字段历史期间咨询费合计
						oldConsultBud  = oldConsultBud.add(info.getRevCalEntry().get(i).getNoTaxConsultFeeBud());
						//预算字段历史期间手续费合计
						oldChargeBud = oldChargeBud.add(info.getRevCalEntry().get(i).getNoTaxHandFeeBud());
						//预算字段历史期间利息合计
						oldInterestBud = oldInterestBud.add(info.getRevCalEntry().get(i).getNoTaxAccrualBud());

					}
				}
			}
		/*if(collection.get(0).isIsCalculateIn()){
			System.out.println("该合同收入分布手动修改过，不对其进行重新计算");
			throw new EASBizException(new NumericExceptionSubItem("","该合同收入分布手动修改过，不对其进行重新计算"));
		}*/
		
		
		//通过自定义核算项目查询可能存在的关联主合同
		if(info.getProject()!=null&&"手工新增".equals(info.getSourceSys())){
			try{
			asstConInfo = iga.getGeneralAsstActTypeInfo("where id = '"+info.getProject().getId()+"'");
			}catch(Exception e){}
			if(asstConInfo==null){
				errorInfo="合同编号："+info.getNumber()+"未找到合同对应的核算项目";
				MyLogUtil.writeIncomeCalLog(errorInfo,info.getId().toString());
				throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
			}
			try{
			relateInfo =itc.getTenantContractInfo("select *,AssEntrys.*,AssEntrys.costType.*,RevCalEntry.*  where number = '"+asstConInfo.getNumber()+"' and isLast = 1");
			}catch(Exception e){}
			if(relateInfo==null){
				errorInfo="合同编号："+info.getNumber()+"未找到对应的关联主合同";
				MyLogUtil.writeIncomeCalLog(errorInfo,info.getId().toString());
				throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
			}
		}
	}
	
	private void checkStatus()throws EASBizException{
		MyLogUtil.writeIncomeCalLog("开始前置校验",info.getId().toString());
		//判断保理
		if(info.getBizTypeDisplay().getNumber().equals("YWLX_4")){
			errorInfo="合同："+info.getNumber()+"，为保理项目，不对其收入进行计算";
			MyLogUtil.writeIncomeCalLog(errorInfo,info.getId().toString());
			throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
		}
	      //起租状态判断
			if(!tenantStatus.start.equals(info.getStatus())){
				errorInfo="该合同不为起租("+info.getStatus().getAlias()+")，不计算收入分布";
				MyLogUtil.writeIncomeCalLog(errorInfo,info.getId().toString());
				throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
				
			}
				//停息状态判断
				if(interestState.stop.equals(info.getInterestState())){
					errorInfo="该合同为停息状态，不计算收入分布";
					MyLogUtil.writeIncomeCalLog(errorInfo,info.getId().toString());
					throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
				}
	}
	
	
	//获取收入分布的数据
	private void loadIncomeDis()throws EASBizException{
		MyLogUtil.writeIncomeCalLog("获取收入分布对象数据",info.getId().toString());
		try{
			incomeDisInfo=iid.getIncomeDistributionCollection("select *,bizNumber.*,entrys.* where bizNumber.number = '"+info.getNumber()+"'").get(0);
		}catch(Exception e){}
		if(incomeDisInfo==null){
			incomeDisInfo=new IncomeDistributionInfo();
		}
		else{
			 isNotFirst=true;
		}
		IncomeDistributionEntryCollection removeCol=new IncomeDistributionEntryCollection();
		for(int i=0;i<incomeDisInfo.getEntrys().size();i++)
		{
			IncomeDistributionEntryInfo idei = incomeDisInfo.getEntrys().get(i);
            try{
              if(Integer.parseInt(idei.getPeriod())<currentPeriodNumber){
            	     if(idei.getIncomeType().equals(incomeType.CONSULTINGFEES)){ //咨询费
            	    	 oldConsult=oldConsult.add(idei.getDistributionSum()==null?BigDecimal.ZERO:idei.getDistributionSum()); 
            	     }else if(idei.getIncomeType().equals(incomeType.POUNDAGE)){   //手续费
            	    	 oldCharge=oldCharge.add(idei.getDistributionSum()==null?BigDecimal.ZERO:idei.getDistributionSum()); 
            	     }else if(idei.getIncomeType().equals(incomeType.INTERESTINCOME)){   //利息
            	    	 oldInterest=oldInterest.add(idei.getDistributionSum()==null?BigDecimal.ZERO:idei.getDistributionSum()); 
            	     } 	  
              }	
              else{
            	//当前期间（包含）之后的收入分布分录对象先从实体中剔除  
            	  removeCol.add(idei);
              }
            }catch(Exception e){
            	errorInfo="收入分布对象第"+(i+1)+"行明细，会计期间"+idei.getPeriod()+"无法解析为数值"+e.getMessage();
				MyLogUtil.writeIncomeCalLog(errorInfo,info.getId().toString());
				throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
            }
		}
		
		for(int i=removeCol.size()-1;i>=0;i--){
			incomeDisInfo.getEntrys().removeObject(removeCol.getObject(i));
		}

	}
    //获取收入汇总的数据
	private void loadIncomeSum()throws EASBizException{
		//如果合同的收入分布分录中存在数据，则收入分布汇总表单肯定也会存在数据，则去获取对应的数据
		MyLogUtil.writeIncomeCalLog("获取收入汇总对象数据",info.getId().toString());
	
		try{
			incomeSumCol=	iis.getIncomeSummaryCollection(" select *,bizNumber.*,entrys.* where bizNumber.number = '"+info.getNumber()+"'");
		}catch(Exception e){	
			incomeSumCol=new IncomeSummaryCollection();
		}
		
		for (int i = 0; i < incomeSumCol.size(); i++) {
			//将原收入分布中的调整金额数据拿出，后面会将数据放入新的收入分布调整金额中
			if(incomeSumCol.get(i).getIncomeType().equals(incomeType.CONSULTINGFEES)){
				oldAdjustAmountCon = incomeSumCol.get(i).getAdjustAmount();
				oldAdjustAmountCon = oldAdjustAmountCon == null?BigDecimal.ZERO:oldAdjustAmountCon;
				oldRemarkCon = incomeSumCol.get(i).getRemark() == null?"":incomeSumCol.get(i).getRemark().toString();
			}else if(incomeSumCol.get(i).getIncomeType().equals(incomeType.INTERESTINCOME)){
				oldAdjustAmountInt = incomeSumCol.get(i).getAdjustAmount();
				oldAdjustAmountInt = oldAdjustAmountInt == null?BigDecimal.ZERO:oldAdjustAmountInt;
				oldRemarkInt = incomeSumCol.get(i).getRemark() == null?"":incomeSumCol.get(i).getRemark().toString();
			}else if(incomeSumCol.get(i).getIncomeType().equals(incomeType.POUNDAGE)){
				oldAdjustAmountCha = incomeSumCol.get(i).getAdjustAmount();
				oldAdjustAmountCha = oldAdjustAmountCha == null?BigDecimal.ZERO:oldAdjustAmountCha;
				oldRemarkCha = incomeSumCol.get(i).getRemark() == null?"":incomeSumCol.get(i).getRemark().toString();
			}
		}

	}
	
	/*  加载日测算太消耗性能，更改算法，直接通过sql更新
	//获取日测算的数据
	private void loadIncomeDay()throws EASBizException{
		MyLogUtil.writeIncomeCalLog("获取日测算对象数据",info.getId().toString());
       try{
    	  String oql="select id,isLast where number = '"+info.getNumber()+"' and description is  null and isLast = 1";
		 // isNotFirst=iic.exists(oql);
    	    incomeDayCol= iic.getIncomeCalculateCollection(oql);
       }catch(Exception e){
            incomeDayCol=new IncomeCalculateCollection();	
       }
      if(incomeDayCol.size()>0){
    	  isNotFirst=true;
      }
	}*/
	
	//获取月测算的数据
	private void loadIncomeMonth(){
		MyLogUtil.writeIncomeCalLog("获取月测算对象数据",info.getId().toString());
	       try{
			 incomeMonthCol= idt.getDistributionTaxInCollection("where bizNumber.number = '"+info.getNumber()+"' and isLast = 1 ");
	       }catch(Exception e){
	    	   incomeMonthCol=new DistributionTaxInCollection();	   
	       }
	}
	
	
	//清除收入分布对象中需要删除的对象
	  private FilterInfo getDisEntryDeleterFilter(){
			FilterInfo deleteDisEntryFilter=null;
	        if(info.getExportDate()==null&&incomeDisInfo.getId()!=null){//未出表则清楚当前期间（包括当前）之后的收入分布分录
	          deleteDisEntryFilter=  new FilterInfo();
	      	  deleteDisEntryFilter.getFilterItems().add(new FilterItemInfo("parent.id",incomeDisInfo.getId(),CompareType.EQUALS));
	      	  deleteDisEntryFilter.getFilterItems().add(new FilterItemInfo("period",currentPeriodNumber,CompareType.GREATER_EQUALS));
	         //是否现在就执行删除呢？还是后面集中进行数据库操作？
	      	 // iide.delete(deleteDisEntryFilter);
	        // MyLogUtil.writeIncomeCalLog("删除历史生成的当前期间之后的收入分布数据完成",info.getId().toString());
	        }	
			return deleteDisEntryFilter;
	   }
	//删除收入汇总的filter
	private FilterInfo getSumDeleteFilter(){
		FilterInfo deleteSumFilter=null;
		if(info.getExportDate()==null){
			 deleteSumFilter=new FilterInfo();
			deleteSumFilter.getFilterItems().add(new FilterItemInfo("bizNumber.number",info.getNumber(),CompareType.EQUALS));
			//现在就删除吗？
		//	iis.delete(deleteSumFilter);
		//	MyLogUtil.writeIncomeCalLog("清除收入汇总数据",info.getId().toString());
		}
		return deleteSumFilter;
	}


	
	//获取合同现金流分录的数据，并计算真正的开始结束时间，封装成map
	private HashMap<Date,BigDecimal>loadCash()throws EASBizException{
		MyLogUtil.writeIncomeCalLog("准备获取合同现金流数据并计算开始结束日期",info.getId().toString());
		HashMap<Date, BigDecimal> map = new HashMap<Date, BigDecimal>();
		TenantContractCashEntryCollection tce = info.getCashEntry();
		
		//计算开始时间，小微合同以现金流最早的一天作为起租日，否则取合同起租日
		if(info.isIsXW()&&tce.size()>0){
    	  tce.sort("plandate");
    	  startDate=tce.get(0).getPlanDate();
         }
        else if(!info.isIsXW()&&relateInfo!=null)
        {
    	   startDate=relateInfo.getStartDate();
        }
        else if(!info.isIsXW()){
        	startDate=info.getStartDate();
        }
	   if(startDate==null)
	   {
		    errorInfo="获取起租日失败："+(info.isIsXW()?"小微合同缺少现金流分录":(relateInfo==null?"合同缺少起租日":"关联主合同缺少起租日"));
				MyLogUtil.writeIncomeCalLog(errorInfo,info.getId().toString());
			throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
	  }		
	   MyLogUtil.writeIncomeCalLog("开始日期计算完成："+dayFormat.format(startDate),info.getId().toString());
	   
	   EntityViewInfo cashEntryView=new EntityViewInfo();//声明一个查询现金流分录的view
	    SorterItemCollection cashEntrySorter=new SorterItemCollection();//排序依据
	    cashEntrySorter.add(new SorterItemInfo("plandate"));
		FilterInfo cashEntryFilter=new FilterInfo();   //过滤依据，
		FilterItemCollection fic = cashEntryFilter.getFilterItems();
		
		Set<String> exceptCostTypeNumberSet=new HashSet<String> ();//排除保险费，留购价
		exceptCostTypeNumberSet.add("KXLX_6");
		exceptCostTypeNumberSet.add("KXLX_7");
		exceptCostTypeNumberSet.add("KXLX_10");
		fic.add(new FilterItemInfo("costType.number",exceptCostTypeNumberSet,CompareType.NOTINCLUDE));
		
		Set<String> parentIdSet=new HashSet<String> ();
		if(!"手工新增".equals(info.getSourceSys())){
				parentIdSet.add(info.getId().toString());
		}
		else{   //手工新增，需要与主合同合并
			parentIdSet.add(info.getId().toString());
			parentIdSet.add(relateInfo.getId().toString());
		}
		fic.add(new FilterItemInfo("parent.id",parentIdSet,CompareType.INCLUDE));
		cashEntryView.setFilter(cashEntryFilter);
		cashEntryView.setSorter(cashEntrySorter);
		TenantContractCashEntryCollection tccec =new TenantContractCashEntryCollection();
		try{
			tccec=itcce.getTenantContractCashEntryCollection(cashEntryView);
		}catch(Exception e){}
		MyLogUtil.writeIncomeCalLog("获取合同现金流数据，行数"+tccec.size()+"，开始遍历封装现金流map",info.getId().toString());
		boolean findStartDate=false;
		for(int i=0;i<tccec.size();i++)
		{
			TenantContractCashEntryInfo tccei = tccec.get(i);
			if(i==tccec.size()-1){ 						//最后一天设为结束日期
				endDate =tccei.getPlanDate();
			}	
			Date thisPlanDate=tccei.getPlanDate();
			if(startDate.compareTo(thisPlanDate)==0){
				findStartDate=true;
			}
			if(map.keySet().contains(thisPlanDate)){
				map.put(thisPlanDate, map.get(thisPlanDate).add(tccei.getAmount()));		
			}
			else{
				map.put(thisPlanDate, tccei.getAmount());		
			}
		}
		if(!findStartDate){
			errorInfo="起租日当日无现金流量产生，收入分布测算失败";
			MyLogUtil.writeIncomeCalLog(errorInfo, info.getId().toString());
			throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
		}
		
		String lastDate = "";
		if(endDate!=null){
			lastDate = dayFormat.format(endDate);
		}else{
			errorInfo="到期日为空，收入分布测算失败";
			MyLogUtil.writeIncomeCalLog(errorInfo, info.getId().toString());
			throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
		}
		  MyLogUtil.writeIncomeCalLog("结束日期计算完成："+dayFormat.format(endDate),info.getId().toString());
			
		  if (!startDate.before(endDate)){
				errorInfo="开始时间应该在结束时间之后";
				MyLogUtil.writeIncomeCalLog(errorInfo, info.getId().toString());
				throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
		}
		
		return map;
	}
	
	/**
	 * 根据合同号，对合同收入分布进行测算
	 * 按照每天进行测算拆分
	 */
	public  synchronized  void incomeCount() throws Exception{   
		final Writer result = new StringWriter();
		final PrintWriter print = new PrintWriter(result);
		
		if(needCalIncome){	
		MyLogUtil.writeIncomeCalLog("开始计算收入分布，"+(ctx==null?"本次计算为客户端调用":"本次计算为服务端调用"),info.getId().toString());
		
		try {
		
		//加载用到的所有工厂类
		loadFactory();
        //加载合同对象的详细数据，关联主合同，核算项目，会计期间
		loadData();
		//状态校验
		checkStatus();
		
		//System.out.println("-----开始测算收入分布-----");
		long startTime = System.currentTimeMillis(); // 正式执行计算的开始时间				
		MyLogUtil.writeIncomeCalLog("确认需要计算，开始执行",info.getId().toString());
	
		//获取收入分布的数据，分录仅保留当前期间前（不包含当前期间）
		loadIncomeDis();

		//获取收入汇总的数据，待删除
		loadIncomeSum();
		
		//获取日测算记录，待更新状态   //不加载日测算了，太耗时
		//loadIncomeDay();
		
		//获取月测算记录，待更新状态
		loadIncomeMonth();

		//获取现金流map，计算开始结束日期
		HashMap<Date, BigDecimal> map = loadCash();
		
					//计算日测算对象
		            CoreBaseCollection calculateRs = createIncomeCalculateInfo(map);	 
					MyLogUtil.writeIncomeCalLog("四种日测算对象封装完成",info.getId().toString());
					 
					BigDecimal allAmount = BigDecimal.ZERO;
					BigDecimal noConAmount = BigDecimal.ZERO;
					BigDecimal noChaAmount = BigDecimal.ZERO;
		            BigDecimal intAmount = BigDecimal.ZERO;
			        BigDecimal conAmount=BigDecimal.ZERO;
			        BigDecimal chaAmount=BigDecimal.ZERO;
		            
			       //将日测算结果封装成map
					LinkedHashMap<String, BigDecimal> allMap = createMonthMap((IncomeCalculateInfo) calculateRs.get(0), allAmount);
					LinkedHashMap<String, BigDecimal> noConMap = createMonthMap((IncomeCalculateInfo) calculateRs.get(1), noConAmount);
					LinkedHashMap<String, BigDecimal> noChaMap = createMonthMap((IncomeCalculateInfo) calculateRs.get(2), noChaAmount);
					LinkedHashMap<String, BigDecimal> intMap = createMonthMap((IncomeCalculateInfo) calculateRs.get(3), intAmount);
								
					conAmount=allAmount.subtract(noConAmount);
					chaAmount=allAmount.subtract(noChaAmount);
					
					LinkedHashMap<String, BigDecimal> conMap = substractMonthMap(allMap, noConMap);
					LinkedHashMap<String, BigDecimal> chaMap = substractMonthMap(allMap, noChaMap);
					
					//conMap,chaMap,intMap用于更新收入分布分录
					MyLogUtil.writeIncomeCalLog("开始重新封装收入分布对象",info.getId().toString());
					  //2025-03-11 付息停息功能优化
					MyLogUtil.writeIncomeCalLog("停息起息逻辑处理",info.getId().toString());
					testPrintRs();
					StopStartInterestUtil.compatibleStartInterest(ctx, info, chaMap, conMap, intMap);
					
					updateIncomeDisEntry(conMap, incomeType.CONSULTINGFEES);
					updateIncomeDisEntry(chaMap, incomeType.POUNDAGE);
					updateIncomeDisEntry(intMap, incomeType.INTERESTINCOME);
					

						
					MyLogUtil.writeIncomeCalLog("开始封装月测算",info.getId().toString());
				   
				    DistributionTaxInInfo conMonthInfo = createMonthDis(conMap, incomeType.CONSULTINGFEES);
				    DistributionTaxInInfo chaMonthInfo = createMonthDis(chaMap, incomeType.POUNDAGE);
				    DistributionTaxInInfo intMonthInfo = createMonthDis( intMap,incomeType.INTERESTINCOME);
				 	
				    
					MyLogUtil.writeIncomeCalLog("开始封装新的合同收入分布分录",info.getId().toString());
					createContractCalEntry();
					
					MyLogUtil.writeIncomeCalLog("开始封装收入汇总",info.getId().toString());
					CoreBaseCollection incomeSumNewCollection = createIncomeSum();
					
					MyLogUtil.writeIncomeCalLog("数据封装完成，开始入库",info.getId().toString());
					testPrintRs();
					
					//统一执行数据库操作		
					SelectorItemCollection sc=new SelectorItemCollection();
					sc.add("isLast");
			     //更新收入分布对象
					  iide.delete(getDisEntryDeleterFilter());
					  iid.save(incomeDisInfo);
					  MyLogUtil.writeIncomeCalLog("更新收入分布对象完成",info.getId().toString());
				 
					  //旧日测算对象更新状态，并保存新的
					//通过sql直接更新日测算状态
					  /*
					 for(int i=0;i<incomeDayCol.size();i++){
						incomeDayCol.get(i).setIsLast(false);
						iic.updatePartial(incomeDayCol.get(i), sc);
					}*/  
		String sqlUpdateDayCal="update CT_BIL_IncomeCalculate set CFIsLast=0 where CFIsLast=1 and Fnumber='"+info.getNumber()+"' and Fdescription is null";
					if(ctx==null){
						FMIsqlFacadeFactory.getRemoteInstance().executeSql(sqlUpdateDayCal);
					}
					else{
						 DbUtil.execute(ctx, sqlUpdateDayCal);
					}
					MyLogUtil.writeIncomeCalLog("更新旧日测算完成",info.getId().toString());
		          iic.saveBatchData(calculateRs);
					MyLogUtil.writeIncomeCalLog("保存新日测算完成",info.getId().toString());
				 //旧月测算对象更新状态，保存新的
					for(int i=0;i<incomeMonthCol.size();i++)
					{
						incomeMonthCol.get(i).setIsLast(false);
						idt.updatePartial(incomeMonthCol.get(i), sc);
					}
					idt.save(conMonthInfo);
					idt.save(chaMonthInfo);
					idt.save(intMonthInfo);
					MyLogUtil.writeIncomeCalLog("更新月测算完成",info.getId().toString());
				//删除旧收入汇总对象，保存新的
					iis.delete(getSumDeleteFilter());
					iis.saveBatchData(incomeSumNewCollection);
					MyLogUtil.writeIncomeCalLog("更新收入汇总完成",info.getId().toString());
				//删除合同的收入分布分录，并保存新的
					itcce.delete("where parent.id='"+info.getId()+"'");
					itc.update(new ObjectUuidPK(info.getId()),info);
					MyLogUtil.writeIncomeCalLog("更新合同完成",info.getId().toString());
					MyLogUtil.writeIncomeCalLog("收入分布计算完成",info.getId().toString());
				//	incomeCountMonth(currPeriod,info,objectPKCol.toString(),objectPKCon.toString(),objectPKCha.toString(),objectPKInt.toString(),ctx,oldAdjustAmountCon,oldAdjustAmountCha,oldAdjustAmountInt,lastDate,
				//			generalAsstActTypeCollection,oldConsult,oldCharge,oldInterest,isNotFirst,oldRemarkCon,oldRemarkCha,oldRemarkInt);
					long endTime = System.currentTimeMillis(); // 获取结束时间
					System.out.println("合同编号为："+info.getNumber()+"的收入分布测算完成，共耗时"+(endTime-startTime)/1000+"秒");
				

		} catch (Exception e) {
			e.printStackTrace(print);
			System.out.println("合同编号为："+info.getNumber()+"的收入分布测算失败，失败原因为："+result.toString());
			MyLogUtil.writeIncomeCalLog("合同编号为："+info.getNumber()+"的收入分布测算失败，失败原因为："+result.toString(), info.getId().toString());
			e.printStackTrace();
			throw new EASBizException( new NumericExceptionSubItem("","收入分布测算失败，失败原因："+result.toString()));
		}finally{
			result.close();
			print.close();
		}
		
		}else{
			System.out.println("---------手动修改收入分布，不对收入分布进行重新计算------------------");
		   MyLogUtil.writeIncomeCalLog("本次无需计算收入分布", info.getId().toString());
		}
	}
	
	//根据日测算表汇总出月测算合计排序map
	private LinkedHashMap<String,BigDecimal> createMonthMap(IncomeCalculateInfo calculateInfo,BigDecimal sumAmount)
	{
		sumAmount=BigDecimal.ZERO;
		calculateInfo.getEntrys().sort("month");
		LinkedHashMap<String,BigDecimal> monthMap=new LinkedHashMap<String, BigDecimal>();
        for(int i=0;i<calculateInfo.getEntrys().size();i++){
        	 IncomeCalculateEntryInfo entry = calculateInfo.getEntrys().get(i);
        	 BigDecimal oneAmount = (entry.getRecInterest()==null?BigDecimal.ZERO:entry.getRecInterest());
        	 sumAmount=sumAmount.add(oneAmount);       
        	 String key=entry.getMonth();
        	 if(key!=null){
                  if(monthMap.containsKey(key)){
                	  monthMap.put(key, monthMap.get(key).add(oneAmount));
                 }
                 else{
                	 monthMap.put(key,oneAmount);
                 }
        	 }
        }
		return monthMap;
	}
	//计算两个月测算表的差额，用于计算咨询费+手续费+利息的总表减去无咨询费表和无手续费表，分别算出单独的咨询费和手续费表
	private LinkedHashMap<String,BigDecimal> substractMonthMap( LinkedHashMap<String,BigDecimal> allMap, LinkedHashMap<String,BigDecimal> subMap){
		 LinkedHashMap<String,BigDecimal> rsMap=new LinkedHashMap<String, BigDecimal>();
		for(String key:subMap.keySet())
		{
			BigDecimal diff=BigDecimal.ZERO;
			if(allMap.containsKey(key)){
			   diff=allMap.get(key).subtract(subMap.get(key));	
			}
			else{
				diff=diff.subtract(subMap.get(key));
			}
			rsMap.put(key, diff);
		}
		return rsMap;
	}
	//更新收入分布对象
	private void updateIncomeDisEntry(LinkedHashMap<String,BigDecimal> map,incomeType type) throws EASBizException{
		MyLogUtil.writeIncomeCalLog("准备重新封装收入分布对象分录，类型为"+type.getAlias(),info.getId().toString());
		
		String costTypeNumber="";
		BigDecimal amount=null;
		BigDecimal relateAmount=null;
		BigDecimal taxAmount =BigDecimal.ZERO;
		BigDecimal noTaxAmount=BigDecimal.ZERO;
	     BigDecimal relateNoTaxAmount=  BigDecimal.ZERO;
		
		BigDecimal oldBudAmount=BigDecimal.ZERO;
		BigDecimal oldAmount=BigDecimal.ZERO;
		BigDecimal oldAdjustAmount=BigDecimal.ZERO;
		String revEntryNoTaxAmountKey="";//取不同字段用标识
		
		if(type.equals(incomeType.CONSULTINGFEES)){ //咨询费
			costTypeNumber="KXLX_9";
			amount=info.getConsult();
			relateAmount=relateInfo==null?null:relateInfo.getConsult();
			oldAdjustAmount=oldAdjustAmountCon;
			oldBudAmount=oldConsultBud;
			oldAmount=oldConsult;
			revEntryNoTaxAmountKey="noTaxConsultFee";
		}
		else if(type.equals(incomeType.POUNDAGE)){  //手续费
			costTypeNumber="KXLX_3";			
			amount=info.getCharge();
			relateAmount=relateInfo==null?null:relateInfo.getCharge();
			oldAmount=oldCharge;
			oldAdjustAmount=oldAdjustAmountCha;
			oldBudAmount=oldChargeBud;
			revEntryNoTaxAmountKey="noTaxChargeFee";
		}
		else if(type.equals(incomeType.INTERESTINCOME)){ //利息
			costTypeNumber="KXLX_9";
			//taxAmount=info.getinter
			amount=info.getTotalInterest();
			relateAmount=relateInfo==null?null:relateInfo.getTotalInterest();
			relateNoTaxAmount=relateInfo==null?null:relateInfo.getTotalInterestNoTax();
			oldAmount=oldInterest;
			oldAdjustAmount=oldAdjustAmountInt;
			oldBudAmount=oldInterestBud;
			revEntryNoTaxAmountKey="noTaxInterest";
		}
		
		TenantContractAssEntryCollection asc =null;
		if(relateInfo==null){
			asc= info.getAssEntrys();
			if(amount!=null){
				taxAmount=amount;
			}
		}else {
			asc=relateInfo.getAssEntrys();			
			if(relateAmount!=null&&amount!=null){
				taxAmount = relateAmount.add(amount);
			}else if(relateAmount!=null&&amount==null){
				taxAmount =relateAmount;	
			}else if(relateAmount==null&&amount!=null){
				taxAmount = amount;
			}			
		}
		//本类收入分布的总金额
		BigDecimal sumAmount=BigDecimal.ZERO;
        for(String key:map.keySet()){
           sumAmount=sumAmount.add(map.get(key));
        }



	     if(type.equals(incomeType.INTERESTINCOME)){
	     noTaxAmount=info.getTotalInterestNoTax(); 
	     if(relateInfo!=null){
	    	 noTaxAmount=noTaxAmount.add(relateNoTaxAmount);
	     }
	     }
	     else{
	 		BigDecimal taxRate=BigDecimal.ZERO;
	 		//计算税率
		     for(int i=0;i<asc.size();i++){
			   if(asc.get(i).getTaxAmount().compareTo(BigDecimal.ZERO)>0&&asc.get(i).getCostType().getNumber().equals(costTypeNumber)){
				   BigDecimal taxRateStr=(asc.get(i).getTaxRateStr()==null?BigDecimal.ZERO:asc.get(i).getTaxRateStr());
				   taxRate=taxRateStr.divide(new BigDecimal(100));	   
			   }} 
	    	 
	     noTaxAmount = taxAmount.divide(BigDecimal.ONE.add(taxRate),2,BigDecimal.ROUND_HALF_EVEN);
	     if(relateAmount!=null){
	 	     relateNoTaxAmount =relateAmount.divide(BigDecimal.ONE.add(taxRate),2,BigDecimal.ROUND_HALF_EVEN);
	     }

		MyLogUtil.writeIncomeCalLog("税率计算完毕:"+taxRate,info.getId().toString());
	     }


	  

	

		IncomeDistributionEntryCollection disEntryCollection = incomeDisInfo.getEntrys();
		//查找已有数据的最大期间
		int maxPeriod=-1;
		for(int i=0;i< incomeDisInfo.getEntrys().size();i++)
		{
			 IncomeDistributionEntryInfo disEntry = incomeDisInfo.getEntrys().get(i);
			 if(disEntry.getIncomeType().equals(type)){
				   int periodInt=Integer.parseInt(disEntry.getPeriod()); 
				 if(periodInt>maxPeriod){
					 maxPeriod=periodInt;
				 }
			 }
		}
		
		
		//判断调整金额是否为零如果不为零，则用当前计算出来的不含税收入加上调整金额作为当前合同的总的不含税收入	
		if(oldAdjustAmount.compareTo(BigDecimal.ZERO)!=0){
			noTaxAmount = noTaxAmount.add(oldAdjustAmount);
		}
		
		//用于补尾差的期间
		String  fixPeriodStr=null;
		//收入尾差和差异
		BigDecimal diffAmount = BigDecimal.ZERO;
		//记录最终累加值，用于修正尾差和差异
		BigDecimal realSumAmount = BigDecimal.ZERO;
		
		//记录新计算的分布金额累加值，用于在本期修正差异时作为比较基准
		BigDecimal newAmount = BigDecimal.ZERO;
		//记录是否已经修正了差异
		boolean fixedNew=false;
		//开始循环月测算分录
		int count=0;
		for(String month:map.keySet()){
			BigDecimal oneMonthAmount=map.get(month);
			int monthInt=Integer.valueOf(month);
			
			//如果存在主合同则去查找对应的主合同的对应期间的含税收入分布测算结果
			TenantContractRevCalEntryInfo relateEntry = null;
			if(relateInfo!=null&&relateInfo.getRevCalEntry().size()>0){
			   for(int i=0;i<relateInfo.getRevCalEntry().size();i++){
				 if(relateInfo.getRevCalEntry().get(i).getPeriod().equals(month)){
					   relateEntry=relateInfo.getRevCalEntry().get(i);
					   break;
				 }}}
			

			IncomeDistributionEntryInfo disEntry = new IncomeDistributionEntryInfo();
					
			if(currentPeriodNumber<=monthInt){//当前期间之后的，一定是新增的
				//revCalEntry.setPeriod(month);
				disEntry.setPeriod(month);
				disEntry.setIncomeType(type);
				disEntry.setStartDate(info.getStartDate());
				disEntry.setDepartureDate(info.getExportDate());
				disEntry.setBizType(info.getTenBizType());
			}
			else if(monthInt>maxPeriod){ //当前遍历期间已经大于已有分布数据中最大的期间，也需要新增
				disEntry.setPeriod(month);
				disEntry.setIncomeType(type);
				disEntry.setStartDate(info.getStartDate());
				disEntry.setDepartureDate(info.getExportDate());
				disEntry.setBizType(info.getTenBizType());		
			}
			
			//算比例，本月分布的金额，占全部分布的比例
			BigDecimal proportion = BigDecimal.ZERO;
			if(sumAmount.compareTo(BigDecimal.ZERO)==1){
				proportion =oneMonthAmount==null?BigDecimal.ZERO:oneMonthAmount.divide(sumAmount,10,BigDecimal.ROUND_HALF_EVEN);
			}

			
			//本月的不含税收入分布总额
			BigDecimal monthNoTaxAmount = BigDecimal.ZERO;
			//子合同对应的收入分布 = （子合同现金流+主合同现金流计算得出的收入分布）-主合同的收入分布
			if(relateEntry!=null){
				if(amount!=null&&amount.compareTo(BigDecimal.ZERO)>0){
					monthNoTaxAmount = noTaxAmount.multiply(proportion).setScale(2,BigDecimal.ROUND_HALF_EVEN).subtract(relateEntry.getBigDecimal(revEntryNoTaxAmountKey));
				}else{
					monthNoTaxAmount = BigDecimal.ZERO;
				}
			}else{
				monthNoTaxAmount = noTaxAmount.multiply(proportion).setScale(2,BigDecimal.ROUND_HALF_EVEN);
			}
			
			//monthNoTaxAmount的累加值会和noTaxAmount有尾差
			

			

			if(currentPeriodNumber==monthInt){
				//合同未封包用收入分布中的历史期间的数据汇总调整差异，并放入当期
			
				if(info.getExportDate()==null){
					BigDecimal realAmount=monthNoTaxAmount.add(newAmount.subtract(oldAmount));
					disEntry.setDistributionSum(realAmount);
					realSumAmount = realSumAmount.add(realAmount);
					disEntryCollection.add(disEntry);
				}else{
					//合同封包用合同收入分录中的历史期间预算字段的数据汇总调整差异，并放入当期
					BigDecimal realAmount=monthNoTaxAmount.add(newAmount.subtract(oldBudAmount));
					disEntry.setDistributionSum(realAmount);
					realSumAmount = realSumAmount.add(realAmount);
					disEntryCollection.add(disEntry);
				}
				fixedNew=true;//代表已经在本期修正了重新计算收入分布产生的差异
			
			}
			else if(currentPeriodNumber>monthInt){  //已发生期间
				
				newAmount = newAmount.add(monthNoTaxAmount);
				realSumAmount=realSumAmount.add(monthNoTaxAmount);
				if(monthInt>maxPeriod){
					disEntry.setDistributionSum(monthNoTaxAmount);
					disEntryCollection.add(disEntry);
				}
			}		
			else if(currentPeriodNumber<monthInt){ //未来期间的收入分布
				disEntry.setDistributionSum(monthNoTaxAmount);
				realSumAmount = realSumAmount.add(monthNoTaxAmount);
				disEntryCollection.add(disEntry);
			}

			//判断是不是用于修正尾差的行
			if(currentPeriodNumber<monthInt){
				//如果遍历期间大于当前期间且此时还没有找到可以修正尾差的行，则取此行，看金额是否为0
				if(disEntry.getDistributionSum().compareTo(BigDecimal.ZERO)!=0&&fixPeriodStr==null){
					fixPeriodStr=month;		
				}
			}else if(currentPeriodNumber==monthInt){
				//如果第一期没有收入的话尾差不放入第一期，封包项目除外
				if(disEntry.getDistributionSum().compareTo(BigDecimal.ZERO)!=0||info.getExportDate()!=null){
					fixPeriodStr=month;
				}
			}
			else{//当前期间前，不拿来修正
				
			}
			 if(fixPeriodStr==null&&count==map.keySet().size()-1){
				//已经是最后一行还没找到修正行，把最后一行用来修正
				fixPeriodStr=month;
			 }
			count++;
		}  //遍历月测算map结束
		
		//计算最终修正值的基准
		BigDecimal stardardAmount=noTaxAmount;  
		if(relateInfo!=null){
			stardardAmount=stardardAmount.subtract(relateNoTaxAmount);
	      }
		diffAmount=stardardAmount.subtract(realSumAmount);
		//如果重算差异未修正，则不仅要修正尾差，还要修正重算差异
		if(!fixedNew){
			diffAmount=diffAmount.add(newAmount.subtract(oldAmount));
		}

		
		if(fixPeriodStr!=null&&diffAmount.compareTo(BigDecimal.ZERO)!=0){
			//修正收入分布对象的尾差
			for(int i=0;i<disEntryCollection.size();i++)
			{
				if(disEntryCollection.get(i).getPeriod().equals(fixPeriodStr)&&disEntryCollection.get(i).getIncomeType().equals(type)){
					disEntryCollection.get(i).setDistributionSum(disEntryCollection.get(i).getDistributionSum().add(diffAmount));
			       break;		
				}
			}
			//conMap.put(firstDisEntry.getPeriod(),firstDisEntry.getDistributionSum());
		}
		else if(fixPeriodStr==null&&diffAmount.compareTo(BigDecimal.ZERO)!=0){
			throw new EASBizException(new NumericExceptionSubItem("","无法修正尾差，找不到可供修正的期间"));
		}
		
	}
	//创建月分布测算
	private DistributionTaxInInfo createMonthDis(LinkedHashMap<String, BigDecimal> map, incomeType type) throws EASBizException{
		MyLogUtil.writeIncomeCalLog("准备封装月测算对象，类型为"+type.getAlias(),info.getId().toString());
		
		DistributionTaxInInfo monthDisInfo = new DistributionTaxInInfo();
        BigDecimal taxAmount=BigDecimal.ZERO;
		for(String month:map.keySet()){
			taxAmount=taxAmount.add(map.get(month));
		}
		
		
		 monthDisInfo.setSumAmount(taxAmount);
	     monthDisInfo.setIncomeType(type);
	     monthDisInfo.setBizNumber(info);
	     monthDisInfo.setIsLast(true);
		MyLogUtil.writeIncomeCalLog(type.getAlias()+"月测算分布表头初始化完成",info.getId().toString());
		
		BigDecimal noTaxAmount=BigDecimal.ZERO;
		IncomeDistributionEntryCollection disEntrys = incomeDisInfo.getEntrys();
		for(int i=0;i<disEntrys.size();i++)
		{
			if(!disEntrys.get(i).getIncomeType().equals(type))
			{
		      continue;
			}
			BigDecimal monthTaxAmount=BigDecimal.ZERO;
			IncomeDistributionEntryInfo disEntry = disEntrys.get(i);
			String period=disEntry.getPeriod();
			DistributionTaxInEntryInfo monthDisEntry=new DistributionTaxInEntryInfo();
			if(map.containsKey(period))
			{
				monthTaxAmount=map.get(period);
			}
			else{
				monthTaxAmount=disEntry.getDistributionSum();
			}
			monthDisEntry.setDistributionSum(monthTaxAmount);
			monthDisEntry.setDistributionSumNoTax(disEntry.getDistributionSum());
			monthDisEntry.setPeriod(period);
			BigDecimal proportion =(monthTaxAmount==null||taxAmount==null||taxAmount.compareTo(BigDecimal.ZERO)==0)?BigDecimal.ZERO:monthTaxAmount.divide(taxAmount,10,BigDecimal.ROUND_HALF_EVEN);
			monthDisEntry.setProportion(proportion);
			noTaxAmount=noTaxAmount.add(disEntry.getDistributionSum());
			
			monthDisInfo.getEntrys().add(monthDisEntry);
		}
	    monthDisInfo.setSumAmountNoTax(noTaxAmount);
		
	  return monthDisInfo;
	}
	//更新合同分录
	private void createContractCalEntry(){
		 info.getRevCalEntry().clear();
		 Map<String, BigDecimal> conMap = new HashMap<String, BigDecimal>();
		 Map<String, BigDecimal> chaMap = new HashMap<String, BigDecimal>();
		 Map<String, BigDecimal> intMap = new HashMap<String, BigDecimal>();
		 List<String> periodList=new ArrayList<String>();
		for(int i=0;i< incomeDisInfo.getEntrys().size();i++) 
		{
			IncomeDistributionEntryInfo entry = incomeDisInfo.getEntrys().get(i);
		  incomeType type = entry.getIncomeType();
			if(type.equals(incomeType.CONSULTINGFEES)){
			     conMap.put(entry.getPeriod(), entry.getDistributionSum());	
			}
			else if(type.equals(incomeType.POUNDAGE)){
				chaMap.put(entry.getPeriod(), entry.getDistributionSum());	
			}
			else if(type.equals(incomeType.INTERESTINCOME)){
				intMap.put(entry.getPeriod(), entry.getDistributionSum());	
			}
			if(!periodList.contains(entry.getPeriod())){
				periodList.add(entry.getPeriod());
			}
		}
		

		for (int i = 0; i < periodList.size(); i++) {
	        TenantContractRevCalEntryInfo revEntry=new TenantContractRevCalEntryInfo();
	        revEntry.setPeriod(periodList.get(i));
			if(info.getExportDate()==null){
				revEntry.setNoTaxInterest(intMap.get(revEntry.getPeriod()));
				revEntry.setNoTaxAccrualBud(intMap.get(revEntry.getPeriod()));
				sumInterest =  sumInterest.add(intMap.get(revEntry.getPeriod()));
				//sumInterest =  sumInterest.add(intMap.get(revCalEntryCollection.get(i).getPeriod()));
				revEntry.setNoTaxConsultFee(conMap.get(revEntry.getPeriod())==null?BigDecimal.ZERO:conMap.get(revEntry.getPeriod()));
				revEntry.setNoTaxConsultFeeBud(conMap.get(revEntry.getPeriod())==null?BigDecimal.ZERO:conMap.get(revEntry.getPeriod()));
				sumConsult = sumConsult.add(conMap.get(revEntry.getPeriod())==null?BigDecimal.ZERO:conMap.get(revEntry.getPeriod()));
				revEntry.setNoTaxHandFee(chaMap.get(revEntry.getPeriod())==null?BigDecimal.ZERO:chaMap.get(revEntry.getPeriod()));
				revEntry.setNoTaxHandFeeBud(chaMap.get(revEntry.getPeriod())==null?BigDecimal.ZERO:chaMap.get(revEntry.getPeriod()));
				sumCharge = sumCharge.add(chaMap.get(revEntry.getPeriod())==null?BigDecimal.ZERO:chaMap.get(revEntry.getPeriod()));
			}else{
				//如果合同已经封包，则只对预算字段且期间为当前期间和未来期间的数据进行更新,费预算字段置为零。
					if(currentPeriodNumber<=Integer.valueOf(revEntry.getPeriod())){
						revEntry.setNoTaxHandFeeBud(chaMap.get(revEntry.getPeriod()));
						revEntry.setNoTaxConsultFeeBud(conMap.get(revEntry.getPeriod()));
						revEntry.setNoTaxAccrualBud(intMap.get(revEntry.getPeriod()));
						revEntry.setNoTaxHandFee(BigDecimal.ZERO);
						revEntry.setNoTaxConsultFee(BigDecimal.ZERO);
						revEntry.setNoTaxInterest(BigDecimal.ZERO);
				}
			}
			info.getRevCalEntry().add(revEntry);
		}
	
		info.getRevCalEntry().sort("period");
		/*
		for (int i = 0; i < info.getRevCalEntry().size(); i++) {	
			if(oldCharge.compareTo(BigDecimal.ZERO)==0&&isHistoryCha&&!info.containsKey("返利分摊")&&!info.isIsXW()){
				 info.getRevCalEntry().get(i).setNoTaxHandFee(BigDecimal.ZERO);
				 info.getRevCalEntry().get(i).setNoTaxHandFeeBud(BigDecimal.ZERO);
			}
			if(oldConsult.compareTo(BigDecimal.ZERO)==0&&isHistoryCon&&!info.containsKey("返利分摊")&&!info.isIsXW()){
				 info.getRevCalEntry().get(i).setNoTaxConsultFee(BigDecimal.ZERO);
				 info.getRevCalEntry().get(i).setNoTaxConsultFeeBud(BigDecimal.ZERO);
			}
		}
		*/
		info.getRevCalEntry().sort("period");
		info.setIsCalculateIn(false);
		
	}
	//创建合同收入汇总
	private CoreBaseCollection createIncomeSum(){
		//开始封装新的收入汇总
		IncomeSummaryInfo summaryInfoCon = new IncomeSummaryInfo();
		IncomeSummaryInfo summaryInfoCha = new IncomeSummaryInfo();
		IncomeSummaryInfo summaryInfoInt = new IncomeSummaryInfo();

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
		
		//获取合同数据对收入汇总中的不含税收入字段值进行计算
		TenantContractAssEntryCollection assEntryCollection =  info.getAssEntrys();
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
				costTypeNumber =assEntryInfo.getCostType().getNumber();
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
		

			summaryInfoCha.setDistributionSum(sumCharge);
			summaryInfoCha.setNoTaxAmount(noTaxAmountCha.setScale(2, BigDecimal.ROUND_HALF_EVEN));
			summaryInfoCha.setDifference(sumCharge.subtract(oldAdjustAmountCha.add(noTaxAmountCha.setScale(2, BigDecimal.ROUND_HALF_EVEN))));
		

			summaryInfoCon.setDistributionSum(sumConsult);
			summaryInfoCon.setNoTaxAmount(noTaxAmountCon.setScale(2,BigDecimal.ROUND_HALF_EVEN));
			summaryInfoCon.setDifference(sumConsult.subtract(oldAdjustAmountCon.add(noTaxAmountCon.setScale(2, BigDecimal.ROUND_HALF_EVEN))));
		
		summaryInfoInt.setDistributionSum(sumInterest);
		summaryInfoInt.setNoTaxAmount(info.getTotalInterestNoTax());
		summaryInfoInt.setDifference(sumInterest.subtract(oldAdjustAmountInt.add(info.getTotalInterestNoTax())));

		summaryInfoCha.setCU(info.getCU());
		summaryInfoCon.setCU(info.getCU());
		summaryInfoInt.setCU(info.getCU());
		
		CoreBaseCollection rs=new CoreBaseCollection();
		rs.add(summaryInfoCon);
		rs.add(summaryInfoCha);
		rs.add(summaryInfoInt);
		
		return rs;
		
	}
	//创建日测算对象
	private CoreBaseCollection createIncomeCalculateInfo(HashMap<Date,BigDecimal> map){
		MyLogUtil.writeIncomeCalLog("开始封装新的日测算对象",info.getId().toString());
		//重要，循环依据
		//调取时间拆分的方法，按照起始日期，结束日期按天进行拆分
		List<Date> timeList = dateSplit(startDate, endDate);
		CoreBaseCollection rs=new CoreBaseCollection();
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


		MyLogUtil.writeIncomeCalLog("开始循环初始化测算对象分录",info.getId().toString());
		//循环将拆分好的时间填充进收入分布测算表的分录中
		for (int i = 0; i < timeList.size(); i++) {
			
			BOSObjectType  calculateEntryType=new IncomeCalculateEntryInfo().getBOSType();
			//新建一个汇总的收入测算的分录对象
			IncomeCalculateEntryInfo entryCol = new IncomeCalculateEntryInfo();
			entryCol.setId(BOSUuid.create(calculateEntryType));
			//新建一个不含咨询费的收入测算的分录对象
			IncomeCalculateEntryInfo entryCon = new IncomeCalculateEntryInfo();
			entryCon.setId(BOSUuid.create(calculateEntryType));
			//新建一个不含手续费的收入测算的分录对象
			IncomeCalculateEntryInfo entryCha = new IncomeCalculateEntryInfo();
			entryCha.setId(BOSUuid.create(calculateEntryType));
			//新建一个纯利息的收入测算的分录对象
			IncomeCalculateEntryInfo entryInt = new IncomeCalculateEntryInfo();
			entryInt.setId(BOSUuid.create(calculateEntryType));
			//将日期填充进入日期字段
			entryCol.setDate(timeList.get(i));
			entryCon.setDate(timeList.get(i));
			entryCha.setDate(timeList.get(i));
			entryInt.setDate(timeList.get(i));
			//判断拆分后的日期在map中是否存在，存在的话将对应金额放入现金流字段
			if(map.containsKey(timeList.get(i))){
				BigDecimal cashFlowCon = new BigDecimal(0.00);
				BigDecimal cashFlowCha = new BigDecimal(0.00);
				BigDecimal cashFlowInt = new BigDecimal(0.00);
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				if(dateFormat.format(timeList.get(i)).equals(dateFormat.format(startDate))){
					BigDecimal count = map.get(timeList.get(i))==null?BigDecimal.ZERO: map.get(timeList.get(i));
					//不含咨询费(计算手工子合同收入分布时：判断是否存在主合同，存在则用主合同的数据进行计算)
					if(relateInfo!=null){
						if(relateInfo.getConsult()!=null){	
							cashFlowCon = count.subtract(relateInfo.getConsult());
							conTaxIncome = info.getConsult()==null?BigDecimal.ZERO:info.getConsult().add(relateInfo.getConsult());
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
					if(relateInfo!=null){
						if(relateInfo.getCharge()!=null){
							cashFlowCha = count.subtract(relateInfo.getCharge());
							chaTaxIncome = info.getCharge()==null?BigDecimal.ZERO:info.getCharge().add(relateInfo.getCharge());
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
					if(relateInfo!=null){
						intTaxIncome = info.getTotalInterest()==null?BigDecimal.ZERO:info.getTotalInterest().add(relateInfo.getTotalInterest()==null?BigDecimal.ZERO:relateInfo.getTotalInterest());
						if(relateInfo.getConsult()!=null&&relateInfo.getCharge()!=null){
							cashFlowInt = (count.subtract(relateInfo.getConsult())).subtract(relateInfo.getCharge());
						}else if(relateInfo.getConsult()!=null&&relateInfo.getCharge()==null){
							cashFlowInt = (count.subtract(relateInfo.getConsult())).subtract(BigDecimal.ZERO);
						}else if(relateInfo.getConsult()==null&&relateInfo.getCharge()!=null){
							cashFlowInt = (count.subtract(BigDecimal.ZERO)).subtract(relateInfo.getCharge());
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
			entryCol.setMonth(monthFormat.format(timeList.get(i)));
			entryCon.setMonth(monthFormat.format(timeList.get(i)));
			entryCha.setMonth(monthFormat.format(timeList.get(i)));
			entryInt.setMonth(monthFormat.format(timeList.get(i)));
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
		//此时日测算对象还未保存
		MyLogUtil.writeIncomeCalLog("初始化完成，开始循环计算",info.getId().toString());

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
		rs.add(calInfoCol);
		rs.add(calInfoCon);
		rs.add(calInfoCha);
		rs.add(calInfoInt);
		MyLogUtil.writeIncomeCalLog("测算对象封装完成",info.getId().toString());
		return rs;
	}
	
	private void testPrintRs(){
		System.out.println("测试打印测算结果");
		System.out.println("期间\t咨询费\t手续费\t利息");
		for(int i=0;i<info.getRevCalEntry().size();i++)
		{
			TenantContractRevCalEntryInfo entry = info.getRevCalEntry().get(i);
			System.out.println(entry.getPeriod()+"\t"+entry.getNoTaxConsultFee()+"\t"+entry.getNoTaxHandFee()+"\t"+entry.getNoTaxInterest());
	
		}
	}
	
}
