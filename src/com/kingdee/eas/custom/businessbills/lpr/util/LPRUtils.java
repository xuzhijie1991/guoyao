package com.kingdee.eas.custom.businessbills.lpr.util;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

import org.springframework.scheduling.annotation.Scheduled;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.lpr.AdjustStatusEnum;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryCollection;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryInfo;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.IDetialLPR;
import com.kingdee.eas.custom.businessbills.lpr.IImplementationLPR;
import com.kingdee.eas.custom.businessbills.lpr.ISummaryLPR;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRCollection;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPREntryCollection;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPREntryInfo;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRCollection;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus;
import com.kingdee.eas.custom.util.UtilClass;

/**
 * LPR调息相关工具类
 * @author weishengli
 * @date 2020-12-22
 * @description 拆分原调息与LPR调息，尽可能解耦
 */
public class LPRUtils {
	/**
	 * LPR调息前置校验（区分前后台）
	 * @param ctx 上下文对象
	 * @param flowUnid 流程ID
	 * @param currentBatch 当前批次号
	 * @param allBatch 总批次数
	 * @throws Exception 
	 */
	public static void beforeCheck(Context ctx, String flowUnid, int currentBatch,int allBatch) throws Exception {
		//0、当前流程的所有汇总数据
		SummaryLPRCollection summaryLPRCollection = null;
		ImplementationLPRCollection implementationLPRCollection = null;
		if(ctx != null){
			summaryLPRCollection = SummaryLPRFactory.getLocalInstance(ctx).getSummaryLPRCollection("where flowUnid = '"+flowUnid+"'");
			implementationLPRCollection = ImplementationLPRFactory.getLocalInstance(ctx).getImplementationLPRCollection("where flowUnid = '"+flowUnid+"'");
		}else{
			summaryLPRCollection = SummaryLPRFactory.getRemoteInstance().getSummaryLPRCollection("where flowUnid = '"+flowUnid+"'");
			implementationLPRCollection = ImplementationLPRFactory.getRemoteInstance().getImplementationLPRCollection("where flowUnid = '"+flowUnid+"'");
		}
		//1、判断流程中当前批次是否已被传输
		if(summaryLPRCollection.size() > 0){
			//弃用LPR汇总信息
			/*for (int i = 0; i < summaryLPRCollection.size(); i++) {
				if(currentBatch == summaryLPRCollection.get(i).getCurrentBatch()){
					throw new Exception(">> 当前流程:"+flowUnid+"的当前批次:"+currentBatch+"已被传输！");
				}
			}*/
			//使用LPR执行情况进行判断（流程已被传输，且非处理失败才校验）-2021-01-07
			for (int i = 0; i < implementationLPRCollection.size(); i++) {
				ImplementationLPRInfo ili = implementationLPRCollection.get(i);
				if(currentBatch == ili.getCurrentBatch() && !adjustRunStatus.FAIL_RUN.equals(ili.getAdjustBill())){
					throw new Exception(">> 当前流程:"+flowUnid+"的当前批次:"+currentBatch+"已被传输！");
				}
			}
		}
		//2、判断当前流程的所有批次是否均已被传输
		if(currentBatch == allBatch){
			//简单粗暴：根据汇总记录的集合大小和总批次数比较
			if(summaryLPRCollection.size() < (allBatch - 1)){
				throw new Exception(">> 当前流程:"+flowUnid+"的数据传输批次缺少！");
			}
		}
		//3、传输的当前批次数是否大于总批次数；
		if(currentBatch > allBatch){
			throw new Exception(">> 当前流程:"+flowUnid+"的当前所传批次号大于总批次数！");
		}
	}
	/**
	 * 封装调息汇总信息（区分前后台）
	 * @param ctx 上下文
	 * @param sli 调息汇总单
	 * @throws BOSException 
	 * @throws EASBizException
	 */
	public static void saveSummaryLPRInfo(Context ctx,SummaryLPRInfo sli)
			throws BOSException, EASBizException {
		//实体操作
		ISummaryLPR instance = null;
		if(ctx != null){
			instance = SummaryLPRFactory.getLocalInstance(ctx);
		}else{
			instance = SummaryLPRFactory.getRemoteInstance();
		}
		//接收时间，此处为处理第一条的时间，可能与真正接收报文的时间存在误差
		sli.setReceiveTime(new Date());
		sli.setDescription("流程："+sli.getFlowUnid()+" 当前所传批次："+sli.getCurrentBatch()+"，总批次："+sli.getAllBatch()+"，当前流程传输状态：成功！");//校验结果
		instance.save(sli);
	}
	
	/**
	 * 封装调息明细表
 	 */
	public static void saveDetialLPRInfo(Context ctx,DetialLPRInfo dli)throws BOSException, EASBizException{
		 //实体操作
		 IDetialLPR instance =null;
		 if(ctx != null){
				instance = DetialLPRFactory.getLocalInstance(ctx);
			}else{
				instance = DetialLPRFactory.getRemoteInstance();
			}
   		 instance.save(dli);
	}
	
	/**
	 * 封装LPR执行情况
 	 */
	public static void saveImplementationLPRInfo(Context ctx,ImplementationLPRInfo ili)throws BOSException, EASBizException{
		 //实体操作
		IImplementationLPR instance =null;
		 if(ctx != null){
				instance = ImplementationLPRFactory.getLocalInstance(ctx);
			}else{
				instance = ImplementationLPRFactory.getRemoteInstance();
			}
   		 instance.save(ili);
	}
	
	/**
	 * 封装LPR调息汇总
	 * @param sli 调息汇总单据
	 * @param firstData 第一条记录
	 * @param flowUnid 流程ID
	 * @param currentBatch 当前批次
	 * @param allBatch 总批次
	 * @return 调息汇总单据
	 */
	public static SummaryLPRInfo packageSummaryLPRInfo(SummaryLPRInfo sli,net.sf.json.JSONObject firstData, String flowUnid, int currentBatch,int allBatch) {
		sli.setCurrentBatch(currentBatch);
		sli.setFlowUnid(flowUnid);
		sli.setAllBatch(allBatch);
		//总合同数
		int allContractCount = firstData.getInt("allContractCount");
		sli.setAllContractCount(allContractCount);
		//总本金数
		BigDecimal allCorpus = new BigDecimal("".equals(firstData.getString("allCorpus"))?"0":firstData.getString("allCorpus"));
		sli.setAllCorpus(allCorpus);
		//总利息数
		BigDecimal allInterest = new BigDecimal("".equals(firstData.getString("allInterest"))?"0":firstData.getString("allInterest"));
		sli.setAllInterest(allInterest);
		//总租金数
		BigDecimal allRent = new BigDecimal("".equals(firstData.getString("allRent"))?"0":firstData.getString("allRent"));
		sli.setAllRent(allRent);
		//本批合同数
		int currentContractCount = firstData.getInt("currentContractCount");
		sli.setCurrentContractCount(currentContractCount);
		//本批本金数
		BigDecimal currentCorpus = new BigDecimal("".equals(firstData.getString("currentCorpus"))?"0":firstData.getString("currentCorpus"));
		sli.setCurrentCorpus(currentCorpus);
		//本批利息数
		BigDecimal currentInterest = new BigDecimal("".equals(firstData.getString("currentInterest"))?"0":firstData.getString("currentInterest"));
		sli.setCurrentInterest(currentInterest);
		//本批租金数
		BigDecimal currentRent = new BigDecimal("".equals(firstData.getString("currentRent"))?"0":firstData.getString("currentRent"));
		sli.setCurrentRent(currentRent);
		//返回
		return sli;
	}
	
	/**
	 * 校验数据锁
	 * @param contractIdStr
	 */
	public static void checkLock(final String contractIdStr) {
		Timer timer = new Timer();
		timer.schedule(new TimerTask(){
			//执行
			@Override
			public void run() {
				try {
					System.out.println("当前数据一分钟后仍然被锁定，当前线程继续等待...");
					Thread.currentThread().wait();
				} catch (InterruptedException e) {
					System.out.println("当前线程休眠失败！！！");
				}
			}
		}, 60000);
	}
}
