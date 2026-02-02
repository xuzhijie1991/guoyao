package com.kingdee.eas.custom.util.incomeDis;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.custom.bills.DistributionTaxInCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionInfo;
import com.kingdee.eas.custom.bills.IncomeSummaryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.MyLogUtil;

public class IncomeDisBean {
	 private TenantContractInfo info; //需要被计算收入分布的合同对象
	 private int currentPeriodNumber;
	 private boolean needCalIncome; //是否需要计算
     private boolean hasError;  //是否出现错误
     private String errorMsg;  //错误信息

	 
		public boolean isHasError() {
		return hasError;
	}


	public void setHasError(boolean hasError) {
		this.hasError = hasError;
	}


	public String getErrorMsg() {
		return errorMsg;
	}


	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}


		TenantContractInfo relateInfo ;  //关联主合同
		GeneralAsstActTypeInfo asstConInfo ; //关联自定义核算项目
		IncomeDistributionInfo incomeDisInfo;//收入分布对象，每个合同只有一个的
		IncomeSummaryCollection incomeSumCol;//收入汇总对象，每个合同可有三条
	   // IncomeCalculateCollection incomeDayCol;//日测算对象，每个合同可有四条     测试发现加载日测算旧数据消耗了大量时间，没必要
	   // DistributionTaxInCollection incomeMonthCol;//月测算对象，每个合同可有三条
	    TenantContractCashEntryCollection tccec;//现金流分类集合，可能包含其他合同的分录 

	    Map<String, BigDecimal> oldIntMap;
	    Map<String, BigDecimal> oldChaMap;
	    Map<String, BigDecimal> oldConMap;
	    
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
		
		
		public IncomeDisBean(TenantContractInfo _info){
			
			    info=_info;
			    currentPeriodNumber=0;
			    needCalIncome = true;	 
		 
	           //额外携带的参数
				if(info!=null&&info.containsKey("needCalIncome")){
					Object obj=info.get("needCalIncome");
					if(obj instanceof Boolean){
						needCalIncome=(Boolean)obj;
					}
				}
							 
			     startDate = null;
				 endDate = null;
				 
				 //加载收入汇总时获取的字段
				//历史咨询费的收入汇总调整金额
				 oldAdjustAmountCon =BigDecimal.ZERO;
				//历史手续费的收入汇总调整金额
				 oldAdjustAmountCha = BigDecimal.ZERO;
				//历史利息的收入汇总调整金额
				 oldAdjustAmountInt =BigDecimal.ZERO;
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
					 
					 incomeDisInfo=new IncomeDistributionInfo();//收入分布对象，默认new一个
					 incomeSumCol=new IncomeSummaryCollection();//收入汇总集合
					// incomeDayCol=null;
					// incomeMonthCol=new DistributionTaxInCollection();//月测算对象集合
					 tccec =new TenantContractCashEntryCollection();//现金流分录集合，是有顺序的
					 
					 errorMsg="";
					 hasError=false;
		}


		public TenantContractCashEntryCollection getTccec() {
			return tccec;
		}


		public void setTccec(TenantContractCashEntryCollection tccec) {
			this.tccec = tccec;
		}


		public TenantContractInfo getInfo() {
			return info;
		}


		public void setInfo(TenantContractInfo info) {
			this.info = info;
		}


		public int getCurrentPeriodNumber() {
			return currentPeriodNumber;
		}


		public void setCurrentPeriodNumber(int currentPeriodNumber) {
			this.currentPeriodNumber = currentPeriodNumber;
		}


		public boolean isNeedCalIncome() {
			return needCalIncome;
		}


		public void setNeedCalIncome(boolean needCalIncome) {
			this.needCalIncome = needCalIncome;
		}


		public TenantContractInfo getRelateInfo() {
			return relateInfo;
		}


		public void setRelateInfo(TenantContractInfo relateInfo) {
			this.relateInfo = relateInfo;
		}


		public GeneralAsstActTypeInfo getAsstConInfo() {
			return asstConInfo;
		}


		public void setAsstConInfo(GeneralAsstActTypeInfo asstConInfo) {
			this.asstConInfo = asstConInfo;
		}


		public IncomeDistributionInfo getIncomeDisInfo() {
			return incomeDisInfo;
		}


		public void setIncomeDisInfo(IncomeDistributionInfo incomeDisInfo) {
			this.incomeDisInfo = incomeDisInfo;
		}


		public IncomeSummaryCollection getIncomeSumCol() {
			return incomeSumCol;
		}


		public void setIncomeSumCol(IncomeSummaryCollection incomeSumCol) {
			this.incomeSumCol = incomeSumCol;
		}


		//public DistributionTaxInCollection getIncomeMonthCol() {
		//	return incomeMonthCol;
		//}


		//public void setIncomeMonthCol(DistributionTaxInCollection incomeMonthCol) {
		//	this.incomeMonthCol = incomeMonthCol;
		//}


		public Date getStartDate() {
			return startDate;
		}


		public void setStartDate(Date startDate) {
			this.startDate = startDate;
		}


		public Date getEndDate() {
			return endDate;
		}


		public void setEndDate(Date endDate) {
			this.endDate = endDate;
		}


		public BigDecimal getOldAdjustAmountCon() {
			return oldAdjustAmountCon;
		}


		public void setOldAdjustAmountCon(BigDecimal oldAdjustAmountCon) {
			this.oldAdjustAmountCon = oldAdjustAmountCon;
		}


		public BigDecimal getOldAdjustAmountCha() {
			return oldAdjustAmountCha;
		}


		public void setOldAdjustAmountCha(BigDecimal oldAdjustAmountCha) {
			this.oldAdjustAmountCha = oldAdjustAmountCha;
		}


		public BigDecimal getOldAdjustAmountInt() {
			return oldAdjustAmountInt;
		}


		public void setOldAdjustAmountInt(BigDecimal oldAdjustAmountInt) {
			this.oldAdjustAmountInt = oldAdjustAmountInt;
		}


		public String getOldRemarkCon() {
			return oldRemarkCon;
		}


		public void setOldRemarkCon(String oldRemarkCon) {
			this.oldRemarkCon = oldRemarkCon;
		}


		public String getOldRemarkCha() {
			return oldRemarkCha;
		}


		public void setOldRemarkCha(String oldRemarkCha) {
			this.oldRemarkCha = oldRemarkCha;
		}


		public String getOldRemarkInt() {
			return oldRemarkInt;
		}


		public void setOldRemarkInt(String oldRemarkInt) {
			this.oldRemarkInt = oldRemarkInt;
		}


		public BigDecimal getOldConsult() {
			return oldConsult;
		}


		public void setOldConsult(BigDecimal oldConsult) {
			this.oldConsult = oldConsult;
		}


		public BigDecimal getOldCharge() {
			return oldCharge;
		}


		public void setOldCharge(BigDecimal oldCharge) {
			this.oldCharge = oldCharge;
		}


		public BigDecimal getOldInterest() {
			return oldInterest;
		}


		public void setOldInterest(BigDecimal oldInterest) {
			this.oldInterest = oldInterest;
		}


		public BigDecimal getOldChargeBud() {
			return oldChargeBud;
		}


		public void setOldChargeBud(BigDecimal oldChargeBud) {
			this.oldChargeBud = oldChargeBud;
		}


		public BigDecimal getOldConsultBud() {
			return oldConsultBud;
		}


		public void setOldConsultBud(BigDecimal oldConsultBud) {
			this.oldConsultBud = oldConsultBud;
		}


		public BigDecimal getOldInterestBud() {
			return oldInterestBud;
		}


		public void setOldInterestBud(BigDecimal oldInterestBud) {
			this.oldInterestBud = oldInterestBud;
		}


		public BigDecimal getSumConsult() {
			return sumConsult;
		}


		public void setSumConsult(BigDecimal sumConsult) {
			this.sumConsult = sumConsult;
		}


		public BigDecimal getSumCharge() {
			return sumCharge;
		}


		public void setSumCharge(BigDecimal sumCharge) {
			this.sumCharge = sumCharge;
		}


		public BigDecimal getSumInterest() {
			return sumInterest;
		}


		public void setSumInterest(BigDecimal sumInterest) {
			this.sumInterest = sumInterest;
		}


		public boolean isNotFirst() {
			return isNotFirst;
		}


		public void setNotFirst(boolean isNotFirst) {
			this.isNotFirst = isNotFirst;
		}
		
		
		public void setOldIntMap(Map<String, BigDecimal> _oldIntMap){
			this.oldIntMap = _oldIntMap;
		}
		public Map<String, BigDecimal> getOldIntMap() {
			return this.oldIntMap;
		}
		
		public void setOldChaMap(Map<String, BigDecimal> _oldChaMap){
			this.oldChaMap = _oldChaMap;
		}
		public Map<String, BigDecimal> getOldChaMap() {
			return this.oldChaMap;
		}
		
		public void setOldConMap(Map<String, BigDecimal> _oldConMap){
			this.oldConMap = _oldConMap;
		}
		public Map<String, BigDecimal> getOldConMap() {
			return this.oldConMap;
		}
}
