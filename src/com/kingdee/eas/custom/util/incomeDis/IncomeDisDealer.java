package com.kingdee.eas.custom.util.incomeDis;

import icepdf.is;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemCollection;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.form.SqlExecutorFacade;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.assistant.IPeriod;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.IGeneralAsstActType;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.cp.bc.app.control.util.ControlUtil;
import com.kingdee.eas.custom.bills.DistributionTaxInEntryInfo;
import com.kingdee.eas.custom.bills.DistributionTaxInFactory;
import com.kingdee.eas.custom.bills.DistributionTaxInInfo;
import com.kingdee.eas.custom.bills.IDistributionTaxIn;
import com.kingdee.eas.custom.bills.IIncomeCalculate;
import com.kingdee.eas.custom.bills.IIncomeDistribution;
import com.kingdee.eas.custom.bills.IIncomeDistributionEntry;
import com.kingdee.eas.custom.bills.IIncomeSummary;
import com.kingdee.eas.custom.bills.IncomeCalculateEntryCollection;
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
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.ITenantContract;
import com.kingdee.eas.custom.businessbills.ITenantContractCashEntry;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.custom.businessbills.interestState;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.gl.dei.tool.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.dei.tool.ICommonUtilFacade;
import com.kingdee.eas.custom.gl.stopstartofinterest.utils.StopStartInterestUtil;
import com.kingdee.eas.custom.gl.stopstartofinterest.utils.XIRRCalculator;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.util.NumericExceptionSubItem;

//考虑批量的处理方式
public class IncomeDisDealer{
	
	 private Context ctx; //上下文

		//日期格式化处理
	// private	SimpleDateFormat monthFormat ;
	// private	SimpleDateFormat dayFormat;
	 private    String allErrorInfo;   //错误信息
	 private 	boolean isStopInterest = true;	//是否启用复息逻辑，默认是
	 private	ICommonUtilFacade icu = null;
	 private	IIncomeDistribution iid=null;
	 private	IIncomeDistributionEntry iide=null;
	 private	IIncomeSummary iis=null;
	 private	IIncomeCalculate iic=null;
	 private	IDistributionTaxIn idt=null;
	 private	ITenantContract itc=null;
	 private	ITenantContractCashEntry itcce=null;
	 private	IGeneralAsstActType iga=null;
	 private	ISystemStatusCtrol issc =null;
	 private	IPeriod ip=null;
	 private	CompanyOrgUnitInfo defaultCom=null;
	 private    CtrlUnitInfo defaultCU=null;
	 private	UserInfo defaultUser=null;
	 private    String defaultKey;//本次处理事件的标识
	 private    String defaultConId;//默认合同ID为空
	 
	 //外部传入的合同列表
	 private    ArrayList<TenantContractInfo> rawConList;
	 //实际处理数据的map
	 private    LinkedHashMap<String, IncomeDisBean> realConMap;
	 private HashSet<String> realConIdSet;
	 //组织期间查询缓存map
	 private    HashMap<String, Integer> companyPeriodMap;
	 
	//最后需要更新的数据集合
	 private CoreBaseCollection toSaveDis;
	 private CoreBaseCollection toSaveDay;
	 private CoreBaseCollection toSaveMonth;
	 private CoreBaseCollection toSaveSum;
	 private CoreBaseCollection toSaveCon;
	 
	 private int disEntryCount;
	 private int dayEntryCount;
	 private int monthEntryCount;
	 private int sumEntryCount;
	 private int conEntryCount;
	 
	 //更新sql时使用
	 private String contractNumberStr;
	 private String contractIdStr;
	 
	 
	//构造函数
	 public IncomeDisDealer(Context _ctx){
		   ctx=_ctx;
			//记录错误的信息
			allErrorInfo="未执行";
			
			//monthFormat = new SimpleDateFormat("yyyyMM");
			//dayFormat = new SimpleDateFormat("yyyyMMdd"); 
			
			defaultKey=new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
			defaultConId=null;
			
			
			rawConList=new ArrayList<TenantContractInfo>();
			realConMap=new LinkedHashMap<String, IncomeDisBean>();
			realConIdSet=new HashSet<String>();
			companyPeriodMap=new HashMap<String, Integer>();
			
			
			//初始化最后需要更新的数据集合
			toSaveDis=new CoreBaseCollection();
			toSaveDay=new CoreBaseCollection();
			toSaveMonth=new CoreBaseCollection();
			toSaveSum=new CoreBaseCollection();
			toSaveCon=new CoreBaseCollection();
			
			contractNumberStr="";
			contractIdStr="";
			
			
			disEntryCount=0;
			dayEntryCount=0;
		    monthEntryCount=0;
			sumEntryCount=0;
			conEntryCount=0;
			
	 }
	 //外部添加需要处理的合同 
	 public void addContract(TenantContractInfo info){
		 rawConList.add(info);
	 }
	 
	/**
	   主方法
	 */
	public  synchronized  IncomeDisResult incomeCount(){   
		IncomeDisResult rs=new IncomeDisResult();
		final Writer result = new StringWriter();
		final PrintWriter print = new PrintWriter(result);
		
		if(rawConList.size()==1){//单条的情况简化一下标识
			defaultKey=rawConList.get(0).getId().toString();
			defaultConId=defaultKey;
		}
		
		MyLogUtil.writeIncomeCalLogEx("开始计算收入分布，共"+rawConList.size()+"条合同，"+(ctx==null?"本次计算为客户端调用":"本次计算为服务端调用"),defaultKey,defaultConId);
		//初步筛选
		calRealConMap();
		
		if(realConMap.keySet().size()>0){	
		MyLogUtil.writeIncomeCalLogEx("经筛选，实际共"+realConMap.keySet().size()+"条合同",defaultKey,defaultConId);
		
		long startTime = System.currentTimeMillis(); // 正式执行计算的开始时间	
		
		try {	
		//加载用到的所有工厂类
		loadFactory();
		
			
		MyLogUtil.writeIncomeCalLogEx("确认需要计算，开始执行",defaultKey,defaultConId);
		
      loadData();
      
      //数据加载完毕，开始进行计算和封装，这里可以多线程处理

      ExecutorService executor  = Executors.newCachedThreadPool(); 
      
      int effectCount=0;
      for(String key:realConMap.keySet()){
      	final IncomeDisBean bean = realConMap.get(key);
  	    if(bean.isHasError()){	    	
  	    	continue;
		}
  	   effectCount++;
      	//calData不会抛出异常(实际计算时异常全部内部处理掉了)
      	executor.submit(new Runnable(){
				@Override
				public void run() {
					 calData(bean);
				}});      	
      }
      executor.shutdown();
      executor.awaitTermination(10*realConMap.keySet().size(), TimeUnit.SECONDS);//等待多线程执行完毕
     
		MyLogUtil.writeIncomeCalLogEx("全部数据封装完成，共"+effectCount+"条有效合同生成了关联测算数据，开始入库",defaultKey,defaultConId);
					
					//统一执行数据库操作		
			       //更新收入分布对象
		               FilterInfo disDeleteFilter = getDisEntryDeleterFilter();
		               if(disDeleteFilter!=null){
					     iide.delete(disDeleteFilter);
		               }
		              if(toSaveDis.size()>0){
					   iid.saveBatchData(toSaveDis);
					    MyLogUtil.writeIncomeCalLogEx("更新收入分布对象完成，共"+toSaveDis.size()+"条(明细"+disEntryCount+"条)",defaultKey,defaultConId);
		              }
				   //旧日测算对象更新状态，并保存新的，直接sql更新效率高，日测算的编码与合同编码一致
				   //旧月测算对象更新状态，并保存新的，直接sql更新效率高，通过bizNumber匹配合同id	
				   if(!contractNumberStr.equals("")&&!contractIdStr.equals("")){
				   String sqlUpdateDayCal="update CT_BIL_IncomeCalculate set CFIsLast=0 where CFIsLast=1 and Fnumber in ("+contractNumberStr+") and Fdescription is null";
		           String sqlUpdateMonthCal="update CT_BIL_DistributionTaxIn set CFIsLast=0 where CFIsLast=1 and CFBizNumberID in ("+contractIdStr+")";
					if(ctx==null){
					     FMIsqlFacadeFactory.getRemoteInstance().executeSql(sqlUpdateDayCal);
					     FMIsqlFacadeFactory.getRemoteInstance().executeSql(sqlUpdateMonthCal);
					}
					else{
						 DbUtil.execute(ctx, sqlUpdateDayCal);
						 DbUtil.execute(ctx, sqlUpdateMonthCal);
					}
					MyLogUtil.writeIncomeCalLogEx("更新旧日测算与月测算完成",defaultKey,defaultConId);
					}
				   
				    if(toSaveDay.size()>0){
		            iic.saveBatchData(toSaveDay);
					MyLogUtil.writeIncomeCalLogEx("保存新日测算完成，共"+toSaveDay.size()+"条(明细"+dayEntryCount+"条)",defaultKey,defaultConId);
				    }
				    if(toSaveMonth.size()>0){
					idt.saveBatchData(toSaveMonth);
					MyLogUtil.writeIncomeCalLogEx("保存新月测算完成，共"+toSaveMonth.size()+"条(明细"+monthEntryCount+"条)",defaultKey,defaultConId);
				    }
				    
				  //删除旧收入汇总对象，保存新的
					FilterInfo sumDeleteFilter = getSumDeleteFilter();
					if(sumDeleteFilter!=null){
					iis.delete(getSumDeleteFilter());
					}
					if(toSaveSum.size()>0){
					iis.saveBatchData(toSaveSum);
					MyLogUtil.writeIncomeCalLogEx("更新收入汇总完成，共"+toSaveSum.size()+"条(明细"+sumEntryCount+"条)",defaultKey,defaultConId);
					}
					//删除合同的收入分布分录，并保存新的
					if(!contractIdStr.equals("")){
					itcce.delete("where parent.id in ("+contractIdStr+")");
					}
					if(toSaveCon.size()>0){
					itc.updateBatchData(toSaveCon);
					MyLogUtil.writeIncomeCalLogEx("更新合同完成，共"+toSaveCon.size()+"条(明细"+conEntryCount+"条)",defaultKey,defaultConId);
					}
					
					MyLogUtil.writeIncomeCalLogEx("收入分布计算完成，封装返回信息",defaultKey,defaultConId);				
			
					
					for(String key:realConMap.keySet()){
					    IncomeDisBean bean = realConMap.get(key);
					    
					    if(bean.isHasError()){
					    	rs.addInfo(key, "0", bean.getErrorMsg());
					    }
					    else{
					    	rs.addInfo(key, "1", bean.getErrorMsg());					    	
					    }
					}
					rs.checkDetail();
					
					long endTime = System.currentTimeMillis(); // 获取结束时间
					String endInfo="共"+realConMap.keySet().size()+"条收入分布测算完成，共耗时"+(endTime-startTime)/1000+"秒";
					System.out.println(endInfo);
					MyLogUtil.writeIncomeCalLogEx(endInfo,defaultKey,defaultConId);	

		} catch (Exception e) { //抛出异常可能在加载数据阶段，或者最后的批量入库阶段
			e.printStackTrace(print);
			String errorInfo=result.toString();
			System.out.println(errorInfo);
			MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey, defaultConId);
			e.printStackTrace();
			rs.setSuccessCode(IncomeDisResult.allFailure);
			rs.setMainInfo(errorInfo);
		
		}finally{
			try{
			result.close();
			print.close();
			}catch(Exception e){}
		}
		
		}else{
		   System.out.println("---------手动修改收入分布，不对收入分布进行重新计算------------------");
		   String errorInfo="经筛选，本次无需实际计算收入分布";
		   MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,defaultConId);
		   rs.setSuccessCode(IncomeDisResult.noResult);
		   rs.addMainInfo(errorInfo);
		}
		
		return rs;
	}
	 
    private void calRealConMap(){
    	//初步筛选
    	for(int i=0;i<rawConList.size();i++){
    		 TenantContractInfo info=rawConList.get(i);
    		 if(info.getId()==null){continue;}
    		 String key=info.getId().toString();
    		IncomeDisBean bean=new IncomeDisBean(info);
    		
    		if(bean.isNeedCalIncome()&&!realConMap.containsKey(key)){
    			realConMap.put(key, bean);
    			if(!realConIdSet.contains(key))
    			{
    				realConIdSet.add(key);
    			}
    		}
    	}
    }
	
    //一些数学上的算法方法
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
	private double getIrr(List<Double> cashFlow){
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
    //计算npv
	private  double NPV(List<Double> flowInArr,double rate){
		double npv=0;
		for(int i=1;i<flowInArr.size();i++){
			npv+=flowInArr.get(i)/Math.pow(1+rate, i);
		}
		return npv;
	}

    //加载处理
	private void loadFactory()throws BOSException{
		MyLogUtil.writeIncomeCalLogEx("开始加载工厂类",defaultKey,null);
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
		    icu = CommonUtilFacadeFactory.getRemoteInstance();
		    defaultCU= SysContext.getSysContext().getCurrentCtrlUnit();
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
		  icu = CommonUtilFacadeFactory.getLocalInstance(ctx);
		  defaultCU=ContextUtil.getCurrentCtrlUnit(ctx);
		  defaultCom=ContextUtil.getCurrentFIUnit(ctx);
		  defaultUser=ContextUtil.getCurrentUserInfo(ctx);
		}
		
		
	}
	private void loadData()throws EASBizException{
		if(realConMap.keySet().size()==0){
			MyLogUtil.writeIncomeCalLogEx("没有需要加载的数据",defaultKey,defaultConId);
			return;
		}
		//加载合同对象的详细数据，关联主合同，核算项目，会计期间
		loadContractData();
		//获取收入分布的数据，分录仅保留当前期间前（不包含当前期间）
		loadIncomeDis();
		//获取收入汇总的数据，待删除
		loadIncomeSum();
		
		//日测算和月测算都不需要加载了，浪费性能
		//loadIncomeMonth();
		//获取现金流分录，合并主合同
		loadCash();	
		loadBaseConfig();
	}	
	/**
	 * 复息配置表
	 */
	private void loadBaseConfig() {
		// TODO Auto-generated method stub
		try {
			JSONObject json = icu.getTemplateJson("stopAndStartInterest");
			this.isStopInterest = json.getBooleanValue("isStopStart");
		} catch (BOSException e) {
			System.out.println("stopAndStartInterest参数配置异常");
		}
	}
	private void loadContractData()throws EASBizException{
		MyLogUtil.writeIncomeCalLogEx("开始加载基础数据",defaultKey,defaultConId);
	
		//加载info
		EntityViewInfo ev=new EntityViewInfo();
		SelectorItemCollection selectors=new SelectorItemCollection();
		selectors.add("*");
		selectors.add("project.*");
		selectors.add("bizTypeDisplay.*");
		selectors.add("AssEntrys.*");
		selectors.add("AssEntrys.costType.*");
		selectors.add("CashEntry.*");
		selectors.add("RevCalEntry.*");
		ev.setSelector(selectors);
		FilterInfo fi=new FilterInfo();
		fi.getFilterItems().add(new FilterItemInfo("id",realConIdSet,CompareType.INCLUDE));
		ev.setFilter(fi);
		
		TenantContractCollection contracts=new TenantContractCollection();
		try{
			 contracts =itc.getTenantContractCollection(ev);
		}catch(Exception e){
			allErrorInfo="获取合同详细数据失败"+e.getMessage();
			MyLogUtil.writeIncomeCalLogEx(allErrorInfo,defaultKey,defaultConId);
			throw new EASBizException(new NumericExceptionSubItem("",allErrorInfo));
		}
		
		for(int i=0;i<contracts.size();i++){
		    TenantContractInfo contract = contracts.get(i);
		    String key=contract.getId().toString();
		    MyLogUtil.writeIncomeCalLogEx("开始加载合同信息",defaultKey,key);
		    
		    if(!realConMap.containsKey(key)){
			  continue;
		    }
		    
		    IncomeDisBean bean = realConMap.get(key);
		    
		    try{
		    	checkStatus(contract);
		    }catch(Exception e){
		    	bean.setHasError(true);
		    	bean.setErrorMsg("合同"+contract.getNumber()+e.getMessage());
		    	continue;
		    }
		    bean.setInfo(contract);  
		    
			CompanyOrgUnitInfo company=contract.getCompany();
			String companyKey=company.getId().toString();
			int currentPeriodNumber=0;
			
			//加载当前会计期间
			if(companyPeriodMap.containsKey(companyKey)){
			 currentPeriodNumber=companyPeriodMap.get(companyKey);		
			}
			else{
		    try{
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
		      companyPeriodMap.put(companyKey, currentPeriodNumber);
		    }catch(Exception e){
		    	String errorInfo="合同"+contract.getNumber()+"获取当前会计期间失败"+e.getMessage();
			    MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,key);
			    bean.setHasError(true);
			    bean.setErrorMsg(errorInfo);
			    continue;
		     }
			}
		    bean.setCurrentPeriodNumber(currentPeriodNumber);
			
			
		  //加载预算
		  TenantContractRevCalEntryCollection calEntryCollection =contract.getRevCalEntry();
		   if(calEntryCollection.size()>0&&contract.getExportDate()==null){
			}else{
				//加载预算数据预算字段计算当前期间之前的收入合计
				for (int j = 0; j < calEntryCollection.size(); j++) {
					TenantContractRevCalEntryInfo oneRevCal = calEntryCollection.get(j);	
					if(currentPeriodNumber<=Integer.valueOf(oneRevCal.getPeriod())){	
						//list.add(info.getRevCalEntry().get(i));
					}else{
						//预算字段历史期间咨询费、手续费、利息合计						
						BigDecimal oneBudConsult=oneRevCal.getNoTaxConsultFeeBud()==null?BigDecimal.ZERO:oneRevCal.getNoTaxConsultFeeBud();
						BigDecimal oneBudCharge=oneRevCal.getNoTaxHandFeeBud()==null?BigDecimal.ZERO:oneRevCal.getNoTaxHandFeeBud();
						BigDecimal oneBudInterest=oneRevCal.getNoTaxAccrualBud()==null?BigDecimal.ZERO:oneRevCal.getNoTaxAccrualBud();						
						bean.setOldConsultBud(bean.getOldConsultBud().add(oneBudConsult));
						bean.setOldChargeBud(bean.getOldChargeBud().add(oneBudCharge));
						bean.setOldInterestBud(bean.getOldInterestBud().add(oneBudInterest));

					}
				}
			}
		   
		
		//通过自定义核算项目查询可能存在的关联主合同
		if(contract.getProject()!=null&&"手工新增".equals(contract.getSourceSys())){
			GeneralAsstActTypeInfo asstConInfo=null;
			try{
			asstConInfo = iga.getGeneralAsstActTypeInfo("where id = '"+contract.getProject().getId()+"'");
			}catch(Exception e){}
			if(asstConInfo==null){
				String errorInfo="合同"+contract.getNumber()+"未找到合同对应的核算项目";
				MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,key);
				bean.setHasError(true);
				bean.setErrorMsg(errorInfo);
				continue;
			}
			bean.setAsstConInfo(asstConInfo);
			
			TenantContractInfo relateInfo=null;
			try{
			relateInfo =itc.getTenantContractInfo("select *,AssEntrys.*,AssEntrys.costType.*,RevCalEntry.*  where number = '"+asstConInfo.getNumber()+"' and isLast = 1");
			}catch(Exception e){}
			if(relateInfo==null){
				String errorInfo="合同"+contract.getNumber()+"未找到对应的关联主合同";
				MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,key);
				bean.setHasError(true);
				bean.setErrorMsg(errorInfo);
				continue;
			}
			bean.setRelateInfo(relateInfo);
		}
		}
	}
	
	private void checkStatus(TenantContractInfo info)throws EASBizException{
		MyLogUtil.writeIncomeCalLogEx("开始前置校验",defaultKey,info.getId().toString());
		//判断保理
		
		 if (!FactoringUtil.isEnableFactoring(ctx) && info.getBizTypeDisplay().getNumber().equals("YWLX_4")){
			String errorInfo="合同："+info.getNumber()+"，为保理项目，不对其收入进行计算";
			MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,info.getId().toString());
			throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
		}
	      //起租状态判断
			if(!tenantStatus.start.equals(info.getStatus())){
				String errorInfo="该合同不为起租("+info.getStatus().getAlias()+")，不计算收入分布";
				MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,info.getId().toString());
				throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
				
			}
				//停息状态判断
				if(interestState.stop.equals(info.getInterestState())){
					String errorInfo="该合同为停息状态，不计算收入分布";
					MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,info.getId().toString());
					throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
				}
				//是否计算收入分布的判断，待定
				//if(!info.isIsCalculateIn()){
				//	String errorInfo="该合同标识为不计算收入分布";
				//	MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,info.getId().toString());
				//	throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
				//}
				if(!info.isIsLast()){
					String errorInfo="该合同不为最新版本，不计算收入分布";
					MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,info.getId().toString());
					throw new EASBizException(new NumericExceptionSubItem("",errorInfo));
				}
	}
	
	
	//获取收入分布的数据
	private void loadIncomeDis()throws EASBizException{
		MyLogUtil.writeIncomeCalLogEx("获取收入分布对象数据",defaultKey,defaultConId);
		
		EntityViewInfo ev=new EntityViewInfo();
		SelectorItemCollection selectors=new SelectorItemCollection();
		selectors.add("*");
		selectors.add("bizNumber.*");
		selectors.add("entrys.*");

		ev.setSelector(selectors);
		FilterInfo fi=new FilterInfo();
		fi.getFilterItems().add(new FilterItemInfo("bizNumber.id",realConIdSet,CompareType.INCLUDE));
		ev.setFilter(fi);
		
		IncomeDistributionCollection incomeDisCol=new IncomeDistributionCollection();
		HashSet<String> incomeDisKeySet=new HashSet<String>();
		
		
		try{
			incomeDisCol=iid.getIncomeDistributionCollection(ev);
		}catch(Exception e){}

		for(int i=0;i<incomeDisCol.size();i++){
		    IncomeDistributionInfo oneIncomeDis = incomeDisCol.get(i);
		    String incomeDisKey=oneIncomeDis.getId().toString();
		    if(incomeDisKeySet.contains(incomeDisKey)||oneIncomeDis.getBizNumber()==null){//防重复遍历
		    	continue;
		    }
		    else{
		    	incomeDisKeySet.add(incomeDisKey);
		    }
		    String key=oneIncomeDis.getBizNumber().getId().toString();
		    if(!realConMap.containsKey(key)){
		    	continue;
		    }
		    IncomeDisBean bean = realConMap.get(key);
		    if(bean.isHasError()){
		    	continue;
		    }
		    
		    bean.setNotFirst(true);//说明不是第一次测算
		    int currentPeriodNumber=bean.getCurrentPeriodNumber();
		
		IncomeDistributionEntryCollection removeCol=new IncomeDistributionEntryCollection();
		BigDecimal oldConsult=BigDecimal.ZERO;
		BigDecimal oldCharge=BigDecimal.ZERO;
		BigDecimal oldInterest=BigDecimal.ZERO;
		for(int j=0;j<oneIncomeDis.getEntrys().size();j++)
		{
			IncomeDistributionEntryInfo idei = oneIncomeDis.getEntrys().get(j);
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
            	String errorInfo="合同"+bean.getInfo().getNumber()+"的收入分布对象"+oneIncomeDis.getNumber()+"第"+(j+1)+"行明细，会计期间"+idei.getPeriod()+"无法解析为数值"+e.getMessage();
				MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,key);
				bean.setHasError(true);
				bean.setErrorMsg(errorInfo);
				continue;
            }
		}
		
		for(int j=removeCol.size()-1;j>=0;j--){
			oneIncomeDis.getEntrys().removeObject(removeCol.getObject(j));
		}
		 bean.setOldConsult(oldConsult);
		 bean.setOldCharge(oldCharge);
		 bean.setOldInterest(oldInterest);
		 bean.setIncomeDisInfo(oneIncomeDis);
		}

	}
    //获取收入汇总的数据
	private void loadIncomeSum()throws EASBizException{
		//如果合同的收入分布分录中存在数据，则收入分布汇总表单肯定也会存在数据，则去获取对应的数据
		MyLogUtil.writeIncomeCalLogEx("获取收入汇总对象数据",defaultKey,defaultConId);
	
		EntityViewInfo ev=new EntityViewInfo();
		SelectorItemCollection selectors=new SelectorItemCollection();
		selectors.add("*");
		selectors.add("bizNumber.*");
		selectors.add("entrys.*");

		ev.setSelector(selectors);
		FilterInfo fi=new FilterInfo();
		fi.getFilterItems().add(new FilterItemInfo("bizNumber.id",realConIdSet,CompareType.INCLUDE));
		ev.setFilter(fi);
		
		IncomeSummaryCollection incomeSumCol=new IncomeSummaryCollection();
		
		try{
			incomeSumCol=	iis.getIncomeSummaryCollection(ev);
		}catch(Exception e){	
		}
		
		for (int i = 0; i < incomeSumCol.size(); i++) {
			IncomeSummaryInfo oneIncomeSum = incomeSumCol.get(i);
			if(oneIncomeSum.getBizNumber()==null){
				continue;
			}
			String key=oneIncomeSum.getBizNumber().getId().toString();
			if(!realConMap.containsKey(key)){
				continue;
			}
			IncomeDisBean bean = realConMap.get(key);
		    if(bean.isHasError()){
		    	continue;
		    }
			
			incomeType type = oneIncomeSum.getIncomeType();
			BigDecimal amount= oneIncomeSum.getAdjustAmount() == null?BigDecimal.ZERO:oneIncomeSum.getAdjustAmount();
			String remark= oneIncomeSum.getRemark() == null?"":oneIncomeSum.getRemark().toString();
			
			bean.getIncomeSumCol().add(oneIncomeSum);
			//将原收入分布中的调整金额数据拿出，后面会将数据放入新的收入分布调整金额中
			if(type.equals(incomeType.CONSULTINGFEES)){
				bean.setOldAdjustAmountCon(amount);
				bean.setOldRemarkCon(remark);
			}else if(type.equals(incomeType.INTERESTINCOME)){
				bean.setOldAdjustAmountInt(amount);
				bean.setOldRemarkInt(remark);
			}else if(type.equals(incomeType.POUNDAGE)){
				bean.setOldAdjustAmountCha(amount);
				bean.setOldRemarkCha(remark);
			}
		}

	}
	
	/*
	//获取月测算的数据
	private void loadIncomeMonth(){
		MyLogUtil.writeIncomeCalLog("获取月测算对象数据",defaultKey);
		
		EntityViewInfo ev=new EntityViewInfo();
		SelectorItemCollection selectors=new SelectorItemCollection();
		selectors.add("*");
		selectors.add("bizNumber.*");
	
		ev.setSelector(selectors);
		FilterInfo fi=new FilterInfo();
		fi.getFilterItems().add(new FilterItemInfo("bizNumber.id",realConMap.keySet(),CompareType.INCLUDE));
		fi.getFilterItems().add(new FilterItemInfo("isLast","1",CompareType.EQUALS));//需要加载最新
		ev.setFilter(fi);
		
		DistributionTaxInCollection incomeMonthCol=new DistributionTaxInCollection();
	       try{
			 incomeMonthCol= idt.getDistributionTaxInCollection(ev);
	       }catch(Exception e){	   
	       }
	       
	     for(int i=0;i<incomeMonthCol.size();i++){
	    	 DistributionTaxInInfo oneIncomeMonth = incomeMonthCol.get(i);
	    	 if(oneIncomeMonth.getBizNumber()==null){
	    		 continue;
	    	 }
	    	 String key=oneIncomeMonth.getBizNumber().getId().toString();
	    	 if(!realConMap.containsKey(key)){
	    		 continue;
	    	 }
	    	 IncomeDisBean bean = realConMap.get(key);
	 	    if(bean.isHasError()){
		    	continue;
		    }
	    	 
	    	 bean.getIncomeMonthCol().add(oneIncomeMonth);
	     }  
	       
	}*/
	//获取现金流数据
	private void loadCash(){
		MyLogUtil.writeIncomeCalLogEx("获取合同现金流数据",defaultKey,defaultConId);
		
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
			
			HashMap<String,HashSet<String>> mainConMap=new HashMap<String, HashSet<String>>();//保存每个主合同关联的不重复子合同id
			
			
			for(String key:realConMap.keySet()){
				IncomeDisBean bean = realConMap.get(key);
			    if(bean.isHasError()){
			    	continue;
			    }
				
			    TenantContractInfo info = bean.getInfo();
			 if(!"手工新增".equals(info.getSourceSys())){
				if(!parentIdSet.contains(key)){
				 parentIdSet.add(key);
				}
			}
			else{   //手工新增，需要与主合同合并
				if(!parentIdSet.contains(key)){
				parentIdSet.add(key);
				}
				if(bean.getRelateInfo()!=null){
				  String relateConKey=	bean.getRelateInfo().getId().toString();
				  if(!relateConKey.equals(key)){
				  if(mainConMap.containsKey(relateConKey)){
					  if(mainConMap.get(relateConKey).contains(key)){
						  mainConMap.get(relateConKey).add(key);
					  }
				  }
				  else{
					  HashSet<String> newSet=new HashSet<String>();
					  newSet.add(key);
					  mainConMap.put(relateConKey, newSet);
				  }
				  if(!parentIdSet.contains(relateConKey)){
				  parentIdSet.add(relateConKey);
				  }
				  }
				}
			}
			}
			fic.add(new FilterItemInfo("parent.id",parentIdSet,CompareType.INCLUDE));
			cashEntryView.setFilter(cashEntryFilter);
			cashEntryView.setSorter(cashEntrySorter);
			
			TenantContractCashEntryCollection tccec=new TenantContractCashEntryCollection();
			try{
				 tccec = itcce.getTenantContractCashEntryCollection(cashEntryView);
			}catch(Exception e){}
			
			for(int i=0;i<tccec.size();i++){
				TenantContractCashEntryInfo oneCashEntry = tccec.get(i);
				String key=oneCashEntry.getParent().getId().toString();
                if(realConMap.containsKey(key)){
                	realConMap.get(key).getTccec().add(oneCashEntry);
                }
				if(mainConMap.containsKey(key)){
					for(String subKey:mainConMap.get(key)){
					if(realConMap.containsKey(subKey)){
						realConMap.get(subKey).getTccec().add(oneCashEntry);	
					}	
					}
				}
	
			}

	}
	
	
	//清除收入分布对象中需要删除的对象
	  private FilterInfo getDisEntryDeleterFilter(){
		    
		  FilterInfo deleteDisEntryFilter=null;
		  for(String key:realConMap.keySet()){
			    IncomeDisBean bean = realConMap.get(key);
			    if(bean.isHasError()){
			    	continue;
			    }
		    	
	        if(bean.getInfo().getExportDate()==null&&bean.getIncomeDisInfo()!=null){//未出表则清楚当前期间（包括当前）之后的收入分布分录
	        	FilterInfo oneFilter=  new FilterInfo();
	        	oneFilter.getFilterItems().add(new FilterItemInfo("parent.id",bean.getIncomeDisInfo().getId(),CompareType.EQUALS));
	        	oneFilter.getFilterItems().add(new FilterItemInfo("period",bean.getCurrentPeriodNumber(),CompareType.GREATER_EQUALS));
	            if(deleteDisEntryFilter==null){
	            	deleteDisEntryFilter=oneFilter;
	            }
	            else{
	            	try{
	            	deleteDisEntryFilter.mergeFilter(oneFilter, "OR");
	            	}catch(Exception e){}
	            }
	        
	        }	 
		    }
			return deleteDisEntryFilter;
	   }
	//删除收入汇总的filter
	private FilterInfo getSumDeleteFilter(){
		FilterInfo deleteSumFilter=null;
		HashSet<String> deleteKeys=new HashSet<String>();
		  for(String key:realConMap.keySet()){
			    IncomeDisBean bean = realConMap.get(key);
			    if(bean.isHasError()){
			    	continue;
			    }
			    
		     if(bean.getInfo().getExportDate()==null){
			   deleteKeys.add(key);
		    }
		  }
		 if(deleteKeys.size()>0){
			 deleteSumFilter=new FilterInfo();
			 deleteSumFilter.getFilterItems().add(new FilterItemInfo("bizNumber.id",deleteKeys,CompareType.INCLUDE));
		 }
		  
		return deleteSumFilter;
	}



	
    //核心数据封装方法
	private void calData(IncomeDisBean bean){
		TenantContractInfo info = bean.getInfo();
		boolean isPackage=!(info.getPackageDate()==null);//是否已经封包
		MyLogUtil.writeIncomeCalLogEx("开始单条数据封装，该合同"+(isPackage?"已":"未")+"封包",defaultKey,info.getId().toString());
		           try{ 
		           //重新计算现金流map,计算开始结束日期
		            HashMap<Date, BigDecimal> map = calCashMap(bean);		
					//计算日测算对象
		            CoreBaseCollection calculateRs = createIncomeCalculateInfo(bean,map);
		            toSaveDay.addCollection(calculateRs);
					MyLogUtil.writeIncomeCalLogEx("四种日测算对象封装完成",defaultKey,info.getId().toString());
					 
					if(isPackage){
						MyLogUtil.writeIncomeCalLogEx("封包合同仅更新日测算对象",defaultKey,info.getId().toString());						
					}
					else{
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
					
					LinkedHashMap<String, BigDecimal> consultMap = substractMonthMap(allMap, noConMap);
					LinkedHashMap<String, BigDecimal> chargeMap = substractMonthMap(allMap, noChaMap);
					  //2025-03-11 付息停息功能优化 
					/**
					 * 判断是否启用停息复息逻辑，并且是否按照月份分摊
					 * 如果是，则进行月测算表的分摊处理
					 */
					bean.setOldIntMap((Map<String, BigDecimal>)(intMap.clone()));
					bean.setOldChaMap((Map<String, BigDecimal>)(chargeMap.clone()));
					bean.setOldConMap((Map<String, BigDecimal>)(consultMap.clone()));
					if (isStopInterest) {
						MyLogUtil.writeIncomeCalLog("停息起息逻辑处理",info.getId().toString());
						StopStartInterestUtil.compatibleStartInterest(ctx, info, chargeMap, consultMap, intMap);
					} 
					//conMap,chaMap,intMap用于更新收入分布分录
					MyLogUtil.writeIncomeCalLogEx("开始重新封装收入分布对象",defaultKey,info.getId().toString());
					 
                    IncomeDistributionInfo disInfo=createIncomeDis(bean,consultMap,chargeMap,intMap);
					toSaveDis.add(disInfo);
					disEntryCount+=disInfo.getEntrys().size();
					
					MyLogUtil.writeIncomeCalLogEx("开始封装月测算",defaultKey,info.getId().toString());
				   //月测算对象需要根据收入分布对象和日测算汇总的月度map来计算
				    DistributionTaxInInfo conMonthInfo = createMonthDis(disInfo,consultMap, incomeType.CONSULTINGFEES);
				    DistributionTaxInInfo chaMonthInfo = createMonthDis(disInfo,chargeMap, incomeType.POUNDAGE);
				    DistributionTaxInInfo intMonthInfo = createMonthDis(disInfo,intMap,incomeType.INTERESTINCOME);
				    toSaveMonth.add(conMonthInfo);
				 	toSaveMonth.add(chaMonthInfo);
				 	toSaveMonth.add(intMonthInfo);
				 	monthEntryCount+=(conMonthInfo.getEntrys().size()+chaMonthInfo.getEntrys().size()+intMonthInfo.getEntrys().size());
				    
					MyLogUtil.writeIncomeCalLogEx("开始封装新的合同收入分布分录",defaultKey,info.getId().toString());
					createContractCalEntry(bean);
					toSaveCon.add(bean.getInfo());
					conEntryCount+=bean.getInfo().getRevCalEntry().size();
					
	
					
					MyLogUtil.writeIncomeCalLogEx("开始封装收入汇总",defaultKey,info.getId().toString());
					CoreBaseCollection incomeSumNewCollection = createIncomeSum(bean);
					
					toSaveSum.addCollection(incomeSumNewCollection);
					
				    //拼接Sql更新日测算，月测算，合同分录时需要用的标识
					if(contractNumberStr.equals("")){
						contractNumberStr="'"+bean.getInfo().getNumber()+"'";
					}
					else{
						contractNumberStr=contractNumberStr+",'"+bean.getInfo().getNumber()+"'";
					}
                    if(contractIdStr.equals("")){
                    	contractIdStr="'"+bean.getInfo().getId().toString()+"'";
					}
					else{
						contractIdStr=contractIdStr+",'"+bean.getInfo().getId().toString()+"'";
					}
				   }
					
		           }catch(Exception e){
		        	   e.printStackTrace();
		        	   String errorInfo="合同"+info.getNumber()+"关联的测算数据封装出错，"+e.getMessage();
		        	   bean.setHasError(true);
		        	   bean.setErrorMsg(errorInfo);
		        	   MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,info.getId().toString());
		           }
		           testPrintRs(info);
		           MyLogUtil.writeIncomeCalLogEx("单条数据封装结束",defaultKey,info.getId().toString());
	}
	
	
	
	//获取合同现金流分录的数据，并计算真正的开始结束时间，封装成map
	private HashMap<Date,BigDecimal>calCashMap(IncomeDisBean bean)throws Exception{
		TenantContractInfo info=bean.getInfo();
		TenantContractInfo relateInfo=bean.getRelateInfo();
		
		Date startDate=new Date();
		Date endDate=new Date();
		
		MyLogUtil.writeIncomeCalLogEx("准备获取合同现金流数据并计算开始结束日期",defaultKey,info.getId().toString());
		SimpleDateFormat dayFormat = new SimpleDateFormat("yyyyMMdd");
		HashMap<Date, BigDecimal> map = new HashMap<Date, BigDecimal>();
		TenantContractCashEntryCollection tce = bean.getInfo().getCashEntry();
		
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
		   String errorInfo="获取起租日失败："+(info.isIsXW()?"小微合同缺少现金流分录":(relateInfo==null?"合同缺少起租日":"关联主合同缺少起租日"));
		    MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,info.getId().toString());
		    throw new Exception(errorInfo);
	    }		
	   MyLogUtil.writeIncomeCalLogEx("开始日期计算完成："+dayFormat.format(startDate),defaultKey,info.getId().toString());

		MyLogUtil.writeIncomeCalLogEx("开始遍历封装现金流map",defaultKey,info.getId().toString());
		TenantContractCashEntryCollection tccec=bean.getTccec();
		if(tccec.size()==0){
			String errorInfo="现金流数据不存在";
			MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey, info.getId().toString());
			throw new Exception(errorInfo);
		}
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
			String errorInfo="起租日当日无现金流量产生，收入分布测算失败";
			MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey, info.getId().toString());
			throw new Exception(errorInfo);
		}
		
		String lastDate = "";
		if(endDate!=null){
			lastDate = dayFormat.format(endDate);
		}else{
			String errorInfo="到期日为空，收入分布测算失败";
			MyLogUtil.writeIncomeCalLogEx(errorInfo, defaultKey,info.getId().toString());
			throw new Exception(errorInfo);
		}
		  MyLogUtil.writeIncomeCalLogEx("结束日期计算完成："+dayFormat.format(endDate),defaultKey,info.getId().toString());
			
		  if (!startDate.before(endDate)){
				String errorInfo="开始时间应该在结束时间之前";
				MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,info.getId().toString());
				throw new Exception(errorInfo);
		  }
		  
		  bean.setStartDate(startDate);
		  bean.setEndDate(endDate);
		
		return map;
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
	//创建收入分布对象
	private  IncomeDistributionInfo createIncomeDis(IncomeDisBean bean,LinkedHashMap<String,BigDecimal> consultMap,LinkedHashMap<String,BigDecimal> chargeMap,LinkedHashMap<String,BigDecimal> intMap) throws Exception{
		TenantContractInfo info=bean.getInfo();
		TenantContractInfo relateInfo=bean.getRelateInfo();
		int currentPeriod=bean.getCurrentPeriodNumber();
		IncomeDistributionInfo disInfo = bean.getIncomeDisInfo();//旧的收入分布对象					
		if(!bean.isNotFirst()){ //新增的收入分布，需要补充表头字段
			disInfo.setCreator(defaultUser);
			disInfo.setLastUpdateUser(defaultUser);
			disInfo.setCreateTime(new Timestamp(new Date().getTime()));	
			disInfo.setLastUpdateTime(new Timestamp(new Date().getTime()));
			CtrlUnitInfo ct1 = new CtrlUnitInfo();
			ct1.setId(info.getCompany().getId());
			disInfo.setCU(ct1);
			disInfo.setCompany(info.getCompany());
			disInfo.setBizNumber(info);
			disInfo.setTenant(info.getTenant());
		}
		
		//构建分录：咨询费、手续费、利息各自需要用到的参数
		Object[] params1=new Object[]{info,relateInfo,currentPeriod,bean.getOldConsult(),bean.getOldAdjustAmountCon(),bean.getOldConsultBud(),consultMap, bean.getOldConMap(), incomeType.CONSULTINGFEES};
		Object[] params2=new Object[]{info,relateInfo,currentPeriod,bean.getOldCharge(),bean.getOldAdjustAmountCha(),bean.getOldChargeBud(),chargeMap, bean.getOldChaMap(), incomeType.POUNDAGE};
		Object[] params3=new Object[]{info,relateInfo,currentPeriod,bean.getOldInterest(),bean.getOldAdjustAmountInt(),bean.getOldInterestBud(),intMap, bean.getOldIntMap(), incomeType.INTERESTINCOME};
		
		updateIncomeDisEntry(disInfo,params1);
		updateIncomeDisEntry(disInfo,params2);
		updateIncomeDisEntry(disInfo,params3);
		
		//结果按期间排序
		disInfo.getEntrys().sort("period");
		return disInfo;
	}
	//更新收入分布对象分录
	private void updateIncomeDisEntry(IncomeDistributionInfo disInfo,Object[] params) throws Exception{
		TenantContractInfo info=(TenantContractInfo) params[0];
		TenantContractInfo relateInfo=(TenantContractInfo) params[1];
		int currentPeriod=(Integer)params[2];
		BigDecimal oldAmount=(BigDecimal)params[3];
		BigDecimal oldAdjustAmount=(BigDecimal)params[4];
		BigDecimal oldBudAmount=(BigDecimal)params[5];
		LinkedHashMap<String,BigDecimal> map=(LinkedHashMap<String,BigDecimal>)params[6];
		LinkedHashMap<String,BigDecimal> oldMap=(LinkedHashMap<String,BigDecimal>)params[7];
		incomeType type=(incomeType)params[8];
		MyLogUtil.writeIncomeCalLogEx("准备重新封装收入分布对象分录，类型为"+type.getAlias(),defaultKey,info.getId().toString());
		String costTypeNumber="";
		BigDecimal amount=null;
		BigDecimal relateAmount=null;
		BigDecimal taxAmount =BigDecimal.ZERO;
		BigDecimal noTaxAmount=BigDecimal.ZERO;
	    BigDecimal relateNoTaxAmount=  BigDecimal.ZERO;
		
		IncomeDistributionEntryInfo entryInfo = disInfo.getEntrys().get(0);
		String startMonth = entryInfo != null ? entryInfo.getStartMonth() : "", 
				endMonth = entryInfo != null ? entryInfo.getEndMonth() : "";
		String revEntryNoTaxAmountKey="";//取不同字段用标识
		
		if(type.equals(incomeType.CONSULTINGFEES)){ //咨询费
			costTypeNumber="KXLX_9";
			amount=info.getConsult();
			relateAmount=relateInfo==null?null:relateInfo.getConsult();
			revEntryNoTaxAmountKey="noTaxConsultFee";
		}
		else if(type.equals(incomeType.POUNDAGE)){  //手续费
			costTypeNumber="KXLX_3";			
			amount=info.getCharge();
			relateAmount=relateInfo==null?null:relateInfo.getCharge();
			revEntryNoTaxAmountKey="noTaxChargeFee";
		}
		else if(type.equals(incomeType.INTERESTINCOME)){ //利息
			costTypeNumber="KXLX_9";
			//taxAmount=info.getinter
			amount=info.getTotalInterest();
			relateAmount=relateInfo==null?null:relateInfo.getTotalInterest();
			relateNoTaxAmount=relateInfo==null?null:relateInfo.getTotalInterestNoTax();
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
        for(String key:oldMap.keySet()){
           sumAmount=sumAmount.add(oldMap.get(key));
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

		MyLogUtil.writeIncomeCalLogEx("税率计算完毕:"+taxRate,defaultKey,info.getId().toString());
	     }



		IncomeDistributionEntryCollection disEntryCollection = disInfo.getEntrys();
		//查找已有数据的最大期间
		int maxPeriod=-1;
		for(int i=0;i<disEntryCollection.size();i++)
		{
			 IncomeDistributionEntryInfo disEntry = disEntryCollection.get(i);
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
					
			if(currentPeriod<=monthInt){//当前期间之后的，一定是新增的
				//revCalEntry.setPeriod(month);
				disEntry.setPeriod(month);
				disEntry.setIncomeType(type);
				disEntry.setStartDate(info.getStartDate());
				disEntry.setDepartureDate(info.getExportDate());
				disEntry.setBizType(info.getTenBizType());
				disEntry.setStartMonth(startMonth);
				disEntry.setEndMonth(endMonth);
			}
			else if(monthInt>maxPeriod){ //当前遍历期间已经大于已有分布数据中最大的期间，也需要新增
				disEntry.setPeriod(month);
				disEntry.setIncomeType(type);
				disEntry.setStartDate(info.getStartDate());
				disEntry.setDepartureDate(info.getExportDate());
				disEntry.setBizType(info.getTenBizType());		
				disEntry.setStartMonth(startMonth);
				disEntry.setEndMonth(endMonth);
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
			
			

			if(currentPeriod==monthInt){
				//合同未封包用收入分布中的历史期间的数据汇总调整差异，并放入当期
				if(info.getExportDate()==null){
					//
					BigDecimal realAmount=monthNoTaxAmount.add(newAmount.subtract(oldAmount));
					disEntry.setDistributionSum(realAmount);
					realSumAmount = realSumAmount.add(monthNoTaxAmount);
					disEntryCollection.add(disEntry);
				}else{
					//合同封包用合同收入分录中的历史期间预算字段的数据汇总调整差异，并放入当期
					BigDecimal realAmount=monthNoTaxAmount.add(newAmount.subtract(oldBudAmount));
					disEntry.setDistributionSum(realAmount);
					realSumAmount = realSumAmount.add(monthNoTaxAmount);
					disEntryCollection.add(disEntry);
				}
				fixedNew=true;//代表已经在本期修正了重新计算收入分布产生的差异
			}
			else if(currentPeriod>monthInt){  //已发生期间
				newAmount = newAmount.add(monthNoTaxAmount);
				realSumAmount=realSumAmount.add(monthNoTaxAmount);
				if(monthInt>maxPeriod){
					disEntry.setDistributionSum(monthNoTaxAmount);
					disEntryCollection.add(disEntry);
				}
			}		
			else if(currentPeriod<monthInt){ //未来期间的收入分布
				disEntry.setDistributionSum(monthNoTaxAmount);
				realSumAmount = realSumAmount.add(monthNoTaxAmount);
				disEntryCollection.add(disEntry);
			}
			//判断是不是用于修正尾差的行
			if(currentPeriod<monthInt){
				//如果遍历期间大于当前期间且此时还没有找到可以修正尾差的行，则取此行，看金额是否为0
				if(disEntry.getDistributionSum().compareTo(BigDecimal.ZERO)!=0&&fixPeriodStr==null){
					fixPeriodStr=month;		
				}
			}else if(currentPeriod==monthInt){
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
			String errorInfo="类型为"+type.getAlias()+"的收入分布修正尾差失败，找不到可供修正的期间";
			MyLogUtil.writeIncomeCalLogEx(errorInfo,defaultKey,info.getId().toString());
			throw new Exception(errorInfo);
		}
	}
	//创建月分布测算
	private DistributionTaxInInfo createMonthDis(IncomeDistributionInfo disInfo,LinkedHashMap<String, BigDecimal> map, incomeType type){
		TenantContractInfo info=disInfo.getBizNumber();
		MyLogUtil.writeIncomeCalLogEx("准备封装月测算对象，类型为"+type.getAlias(),defaultKey,info.getId().toString());
		
		DistributionTaxInInfo monthDisInfo = new DistributionTaxInInfo();
        BigDecimal taxAmount=BigDecimal.ZERO;
		for(String month:map.keySet()){
			taxAmount=taxAmount.add(map.get(month));
		}
		
		monthDisInfo.setCreator(defaultUser);
		monthDisInfo.setLastUpdateUser(defaultUser);
		monthDisInfo.setCreateTime(new Timestamp(new Date().getTime()));	
		monthDisInfo.setLastUpdateTime(new Timestamp(new Date().getTime()));
		monthDisInfo.setCU(defaultCU);
		
		 monthDisInfo.setSumAmount(taxAmount);
	     monthDisInfo.setIncomeType(type);
	     monthDisInfo.setBizNumber(info);
	     monthDisInfo.setIsLast(true);
		MyLogUtil.writeIncomeCalLogEx(type.getAlias()+"月测算分布表头初始化完成",defaultKey,info.getId().toString());
		
		BigDecimal noTaxAmount=BigDecimal.ZERO;
		IncomeDistributionEntryCollection disEntrys = disInfo.getEntrys();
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
	private void createContractCalEntry(IncomeDisBean bean){
		 TenantContractInfo info=bean.getInfo();
		 BigDecimal sumInterest=BigDecimal.ZERO;
		 BigDecimal sumConsult=BigDecimal.ZERO;
		 BigDecimal sumCharge=BigDecimal.ZERO;
		 
		 
		 info.getRevCalEntry().clear();
		 Map<String, BigDecimal> conMap = new HashMap<String, BigDecimal>();
		 Map<String, BigDecimal> chaMap = new HashMap<String, BigDecimal>();
		 Map<String, BigDecimal> intMap = new HashMap<String, BigDecimal>();
		 List<String> periodList=new ArrayList<String>();
		 IncomeDistributionEntryCollection disEntrys = bean.getIncomeDisInfo().getEntrys();
		 
		for(int i=0;i< disEntrys.size();i++) 
		{
			IncomeDistributionEntryInfo entry =  disEntrys.get(i);
			BigDecimal amount=entry.getDistributionSum()==null?BigDecimal.ZERO:entry.getDistributionSum();
		    String key=entry.getPeriod();
			incomeType type = entry.getIncomeType();
			if(type.equals(incomeType.CONSULTINGFEES)){
			    conMap.put(key,amount);
			}
			else if(type.equals(incomeType.POUNDAGE)){
				chaMap.put(key,amount);	
			}
			else if(type.equals(incomeType.INTERESTINCOME)){
				intMap.put(key,amount);
			}
			if(!periodList.contains(entry.getPeriod())){
				periodList.add(key);
			}
		}
		

		for (int i = 0; i < periodList.size(); i++) {
	        TenantContractRevCalEntryInfo revEntry=new TenantContractRevCalEntryInfo();
	        revEntry.setPeriod(periodList.get(i));
			String key=revEntry.getPeriod();
			BigDecimal intAmt=intMap.containsKey(key)?intMap.get(key):BigDecimal.ZERO;
			BigDecimal conAmt=conMap.containsKey(key)?conMap.get(key):BigDecimal.ZERO;			
			BigDecimal chaAmt=chaMap.containsKey(key)?chaMap.get(key):BigDecimal.ZERO;
			if(info.getExportDate()==null){			
				revEntry.setNoTaxInterest(intAmt);
				revEntry.setNoTaxAccrualBud(intAmt);
				sumInterest =sumInterest.add(intAmt);
				//sumInterest =  sumInterest.add(intMap.get(revCalEntryCollection.get(i).getPeriod()));
				revEntry.setNoTaxConsultFee(conAmt);
				revEntry.setNoTaxConsultFeeBud(conAmt);
				sumConsult = sumConsult.add(conAmt);
				revEntry.setNoTaxHandFee(chaAmt);
				revEntry.setNoTaxHandFeeBud(chaAmt);
				sumCharge = sumCharge.add(chaAmt);
			}else{
				//如果合同已经封包，则只对预算字段且期间为当前期间和未来期间的数据进行更新,费预算字段置为零。
					if(bean.getCurrentPeriodNumber()<=Integer.valueOf(revEntry.getPeriod())){
						revEntry.setNoTaxHandFeeBud(chaAmt);
						revEntry.setNoTaxConsultFeeBud(conAmt);
						revEntry.setNoTaxAccrualBud(intAmt);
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
		bean.setSumCharge(sumCharge);
		bean.setSumConsult(sumConsult);
		bean.setSumInterest(sumInterest);
		
		
	}
	//创建合同收入汇总
	private CoreBaseCollection createIncomeSum(IncomeDisBean bean){
		TenantContractInfo info=bean.getInfo();
		
		//开始封装新的收入汇总
		IncomeSummaryInfo summaryInfoCon = new IncomeSummaryInfo();
		IncomeSummaryInfo summaryInfoCha = new IncomeSummaryInfo();
		IncomeSummaryInfo summaryInfoInt = new IncomeSummaryInfo();

		summaryInfoCon.setCreator(defaultUser);
		summaryInfoCon.setLastUpdateUser(defaultUser);
		summaryInfoCon.setCreateTime(new Timestamp(new Date().getTime()));	
		summaryInfoCon.setLastUpdateTime(new Timestamp(new Date().getTime()));
		summaryInfoCha.setCreator(defaultUser);
		summaryInfoCha.setLastUpdateUser(defaultUser);
		summaryInfoCha.setCreateTime(new Timestamp(new Date().getTime()));	
		summaryInfoCha.setLastUpdateTime(new Timestamp(new Date().getTime()));
		summaryInfoInt.setCreator(defaultUser);
		summaryInfoInt.setLastUpdateUser(defaultUser);
		summaryInfoInt.setCreateTime(new Timestamp(new Date().getTime()));	
		summaryInfoInt.setLastUpdateTime(new Timestamp(new Date().getTime()));
		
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
		summaryInfoCon.setAdjustAmount(bean.getOldAdjustAmountCon());
		summaryInfoCha.setAdjustAmount(bean.getOldAdjustAmountCha());
		summaryInfoInt.setAdjustAmount(bean.getOldAdjustAmountInt());
		if(bean.getOldRemarkCon()!=null&&!"".equals(bean.getOldRemarkCon())){
			summaryInfoCon.setRemark(bean.getOldRemarkCon());
		}
		if(bean.getOldRemarkCha()!=null&&!"".equals(bean.getOldRemarkCha())){
			summaryInfoCha.setRemark(bean.getOldRemarkCha());
		}
		if(bean.getOldRemarkInt()!=null&&!"".equals(bean.getOldRemarkInt())){
			summaryInfoInt.setRemark(bean.getOldRemarkInt());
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
		

			summaryInfoCha.setDistributionSum(bean.getSumCharge());
			summaryInfoCha.setNoTaxAmount(noTaxAmountCha.setScale(2, BigDecimal.ROUND_HALF_EVEN));
			summaryInfoCha.setDifference(bean.getSumCharge().subtract(bean.getOldAdjustAmountCha().add(noTaxAmountCha.setScale(2, BigDecimal.ROUND_HALF_EVEN))));
		

			summaryInfoCon.setDistributionSum(bean.getSumConsult());
			summaryInfoCon.setNoTaxAmount(noTaxAmountCon.setScale(2,BigDecimal.ROUND_HALF_EVEN));
			summaryInfoCon.setDifference(bean.getSumConsult().subtract(bean.getOldAdjustAmountCon().add(noTaxAmountCon.setScale(2, BigDecimal.ROUND_HALF_EVEN))));
		
		summaryInfoInt.setDistributionSum(bean.getSumInterest());
		summaryInfoInt.setNoTaxAmount(info.getTotalInterestNoTax());
		summaryInfoInt.setDifference(bean.getSumInterest().subtract(bean.getOldAdjustAmountInt().add(info.getTotalInterestNoTax())));

		summaryInfoCha.setCU(info.getCU());
		summaryInfoCon.setCU(info.getCU());
		summaryInfoInt.setCU(info.getCU());
		
		CoreBaseCollection rs=new CoreBaseCollection();
		rs.add(summaryInfoCon);
		rs.add(summaryInfoCha);
		rs.add(summaryInfoInt);
		sumEntryCount+=(summaryInfoCon.getEntrys().size()+summaryInfoCha.getEntrys().size()+summaryInfoInt.getEntrys().size());
		
		return rs;
		
	}
	//创建日测算对象
	private CoreBaseCollection createIncomeCalculateInfo(IncomeDisBean bean,HashMap<Date,BigDecimal> map){
		TenantContractInfo info=bean.getInfo();
		TenantContractInfo relateInfo=bean.getRelateInfo();
		Date startDate=bean.getStartDate();
		Date endDate=bean.getEndDate();
		
		MyLogUtil.writeIncomeCalLogEx("开始封装新的日测算对象",defaultKey,info.getId().toString());
		//重要，循环依据
		//调取时间拆分的方法，按照起始日期，结束日期按天进行拆分
		List<Date> timeList = dateSplit(startDate, endDate);
		CoreBaseCollection rs=new CoreBaseCollection();
		//新建一个type为汇总类型的收入测算分布对象
		IncomeCalculateInfo calInfoCol= new IncomeCalculateInfo();
		calInfoCol.setType("collect");
		calInfoCol.setTypeName("利息+咨询费+手续费");
		calInfoCol.setIsLast(true);
		calInfoCol.setCreator(defaultUser);
		calInfoCol.setCU(defaultCU);
		calInfoCol.setCreateTime(new Timestamp(new Date().getTime()));
		calInfoCol.setLastUpdateUser(defaultUser);
		calInfoCol.setLastUpdateTime(new Timestamp(new Date().getTime()));
		
		//新建一个type为不含咨询费类型的收入测算分布对象
		IncomeCalculateInfo calInfoCon= new IncomeCalculateInfo();
		calInfoCon.setType("noConsult");
		calInfoCon.setTypeName("利息+手续费");
		calInfoCon.setIsLast(true);
		calInfoCon.setCreator(defaultUser);
		calInfoCon.setCU(defaultCU);
		calInfoCon.setCreateTime(new Timestamp(new Date().getTime()));
		calInfoCon.setLastUpdateUser(defaultUser);
		calInfoCon.setLastUpdateTime(new Timestamp(new Date().getTime()));
		//新建一个type为不含手续费类型的收入测算分布对象
		IncomeCalculateInfo calInfoCha= new IncomeCalculateInfo();
		calInfoCha.setType("noCharge");
		calInfoCha.setTypeName("利息+咨询费");
		calInfoCha.setIsLast(true);
		calInfoCha.setCreator(defaultUser);
		calInfoCha.setCU(defaultCU);
		calInfoCha.setCreateTime(new Timestamp(new Date().getTime()));
		calInfoCha.setLastUpdateUser(defaultUser);
		calInfoCha.setLastUpdateTime(new Timestamp(new Date().getTime()));
		//新建一个type为纯利息类型的收入测算分布对象
		IncomeCalculateInfo calInfoInt= new IncomeCalculateInfo();
		calInfoInt.setType("interest");
		calInfoInt.setTypeName("利息");
		calInfoInt.setIsLast(true);
		calInfoInt.setCreator(defaultUser);
		calInfoInt.setCU(defaultCU);
		calInfoInt.setCreateTime(new Timestamp(new Date().getTime()));
		calInfoInt.setLastUpdateUser(defaultUser);
		calInfoInt.setLastUpdateTime(new Timestamp(new Date().getTime()));
		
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


		MyLogUtil.writeIncomeCalLogEx("开始循环初始化日测算对象分录",defaultKey,info.getId().toString());
		SimpleDateFormat monthFormat = new SimpleDateFormat("yyyyMM");
		//循环将拆分好的时间填充进收入分布测算表的分录中
		for (int i = 0; i < timeList.size(); i++) {
			Date oneDate=timeList.get(i);
	
			String monthStr=monthFormat.format(oneDate);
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
				if(dateFormat.format(oneDate).equals(dateFormat.format(startDate))){
					BigDecimal count = map.get(oneDate)==null?BigDecimal.ZERO: map.get(oneDate);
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
					entryCol.setCashFlow((BigDecimal) map.get(oneDate));
					flowInArrCol.add(((BigDecimal) map.get(oneDate)).doubleValue());
					entryCon.setCashFlow((BigDecimal) map.get(oneDate));
					flowInArrCon.add(((BigDecimal) map.get(oneDate)).doubleValue());
					entryCha.setCashFlow((BigDecimal) map.get(oneDate));
					flowInArrCha.add(((BigDecimal) map.get(oneDate)).doubleValue());
					entryInt.setCashFlow((BigDecimal) map.get(oneDate));
					flowInArrInt.add(((BigDecimal) map.get(oneDate)).doubleValue());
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
			entryCol.setMonth(monthStr);
			entryCon.setMonth(monthStr);
			entryCha.setMonth(monthStr);
			entryInt.setMonth(monthStr);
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
		MyLogUtil.writeIncomeCalLogEx("初始化完成，开始循环计算日测算对象",defaultKey,info.getId().toString());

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
		dayEntryCount+=(calInfoCol.getEntrys().size()+calInfoCon.getEntrys().size()+calInfoCha.getEntrys().size()+calInfoInt.getEntrys().size());
		
		MyLogUtil.writeIncomeCalLogEx("日测算对象封装完成",defaultKey,info.getId().toString());
		return rs;
	}
	
	private void testPrintRs(TenantContractInfo info){
		System.out.println("测试打印测算结果");
		System.out.println("期间\t咨询费\t手续费\t利息");
		for(int i=0;i<info.getRevCalEntry().size();i++)
		{
			TenantContractRevCalEntryInfo entry = info.getRevCalEntry().get(i);
			System.out.println(entry.getPeriod()+"\t"+entry.getNoTaxConsultFee()+"\t"+entry.getNoTaxHandFee()+"\t"+entry.getNoTaxInterest());
	
		}
	}
	
}
