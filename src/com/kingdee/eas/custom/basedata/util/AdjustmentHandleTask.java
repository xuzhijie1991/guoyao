package com.kingdee.eas.custom.basedata.util;

import java.util.Date;
import java.util.Map;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterEntryInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterFactory;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterFundEntryInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.lpr.AdjustStatusEnum;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRCollection;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryCollection;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryFactory;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryInfo;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRCollection;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;

/**
 * 调息处理多线程任务处理类
 * @author weishengli
 * @date 2021-02-24
 * @description 用于调息记录多线程处理
 */
public class AdjustmentHandleTask implements ITask<ResultBean<String>, AdjustInterestMatterInfo>{

	/**
	 * 任务处理类
	 */
	@Override
	public ResultBean<String> execute(AdjustInterestMatterInfo info,Map<String, Object> params) {
		//上下文参数
		Context ctx = (Context) params.get("ctx");
		String handleMsg = handleAdjust(info,ctx);
		//结果集
		ResultBean<String> resultBean = ResultBean.newInstance();
		resultBean.setData(handleMsg.toString());
		return resultBean;
	}

	/**
	 * 调息处理具体方式
	 * @param ctx 
	 * @param e
	 * @return
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private String handleAdjust(AdjustInterestMatterInfo info, Context ctx){
		String errorMsg = "";
		try {
			//合同ID
			String id = info.getContractNo().getId().toString();
			//调息执行情况 Add by weishengli @2021-01-05 
			ImplementationLPRInfo implementationLPRInfo = null;
			//调息明细 Add by weishengli @2021-01-05
			DetialLPRInfo detialLPRInfo = null;
			/**
			 * 调息处理明细+调息执行情况更新
			 * @author weishengli
			 * @date 2021-01-02
			 * @description 调息明细以及调息执行情况中关于状态，执行时间等类型的参数在此处进行真正调息时更新
			 */
			ImplementationLPRCollection implementationLPRCollection = ImplementationLPRFactory.getLocalInstance(ctx).getImplementationLPRCollection("where adjustBill.id = '"+info.getId().toString()+"'");
			if(implementationLPRCollection.size() > 0){
				implementationLPRInfo = implementationLPRCollection.get(0);
			}
			DetialLPRCollection detialLPRCollection = DetialLPRFactory.getLocalInstance(ctx).getDetialLPRCollection("where adjustBill.id = '"+info.getId().toString()+"'");
			if(detialLPRCollection.size() > 0){
				detialLPRInfo = detialLPRCollection.get(0);
			}
			//调息处理开始时间&调息处理状态（未执行）Add by weishengli @2021-01-05
			if(implementationLPRInfo != null){
				implementationLPRInfo.setAdjustStatus(adjustRunStatus.UN_RUN);
				implementationLPRInfo.setAdjustStartDate(new Date());
			}
			//合同信息
			TenantContractCollection toUpdateInfos = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,Tenant.*,TenBizType.*,Entrys.*,entrys.taxRate.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.*  where id = '" + id + "'");
			if(toUpdateInfos.size() > 0){
				TenantContractInfo toUpdateInfo = toUpdateInfos.get(0);
				//租金序列
				for(int i = 0;i < info.getEntrys().size(); i++){
					AdjustInterestMatterEntryInfo aei = info.getEntrys().get(i);	
			        for(int j = 0; j < toUpdateInfo.getEntrys().size(); j++){
			        	TenantContractEntryInfo rentEntry = toUpdateInfo.getEntrys().get(j);
			        	String key = rentEntry.getIssue();  
				    	if(key.equals(aei.getBefIssue())){
					    	rentEntry.setAppPrincipal(aei.getAfterRentAmt().subtract(aei.getAfterIntAmt()));
				            rentEntry.setAppInterest(aei.getAfterIntAmt());
				    	    rentEntry.setAppRent(aei.getAfterRentAmt());
				    		//调息明细处理信息 Add by weishengli @2021-01-05
				    		if(detialLPRInfo != null){
				    			DetialLPREntryCollection detialLPREntryCollection = DetialLPREntryFactory.getLocalInstance(ctx).getDetialLPREntryCollection("where period = '"+key+"'");
				    			if(detialLPREntryCollection.size() > 0){
				    				DetialLPREntryInfo detialLPREntryInfo = detialLPREntryCollection.get(0);
				    				detialLPREntryInfo.setAdjustStatus(AdjustStatusEnum.SUCCESS);
				    				detialLPREntryInfo.setDescription("第"+key+"期当前租金记录调整完成，合同整体执行状态以调息执行情况记录为准！");
				    				//更新分录 Add by weishengli @2021-01-05
				    				DetialLPREntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(detialLPREntryInfo.getId().toString()), detialLPREntryInfo);
				    			}
				    		}
					    	break;
				    	}
			        }		
				}
				//收付计划
				for(int i = 0;i < info.getFundEntrys().size(); i++){
					AdjustInterestMatterFundEntryInfo afei = info.getFundEntrys().get(i);	
					for(int j = 0; j < toUpdateInfo.getAssEntrys().size(); j++){
			        	TenantContractAssEntryInfo rentAssEntry = toUpdateInfo.getAssEntrys().get(j);
			        	String eleasingId = rentAssEntry.getEleasingId();
			        	if(eleasingId.equals(afei.getPlanId())){
			        		rentAssEntry.setTaxAmount(afei.getAfterAmt());
			        		rentAssEntry.setPlanDate(afei.getAfterDate());
			        		break;
			        	}
			        }		
				}
				//更新合同信息
				toUpdateInfo.put("isChange", true);
				toUpdateInfo.setChangeType("调息变更");
				toUpdateInfo.setChangeDate(info.getReceDate());
				toUpdateInfo.put("adjInterestId", info.getId().toString());
				try{
			    	TenantContractFactory.getLocalInstance(ctx).save(toUpdateInfo);
			    	info.setIschange(true);
			    	info.setDescription("调息成功!");
			    	//调息处理状态-成功 Add by weishengli @2021-01-05
					if(implementationLPRInfo != null){
						implementationLPRInfo.setAdjustStatus(adjustRunStatus.SUCCESS_RUN);
						implementationLPRInfo.setAdjustEndDate(new Date());
						implementationLPRInfo.setAdjustWrongMsg("");
						//更新执行情况
						ImplementationLPRFactory.getLocalInstance(ctx).update(new ObjectUuidPK(implementationLPRInfo.getId().toString()), implementationLPRInfo);
					}
				}catch (Exception e) {
					e.printStackTrace();
					info.setIschange(false);
			    	info.setDescription("调息失败！原因:" + e.getMessage());
			    	//调息处理状态-失败 Add by weishengli @2021-01-05
					if(implementationLPRInfo != null){
						implementationLPRInfo.setAdjustStatus(adjustRunStatus.FAIL_RUN);
						implementationLPRInfo.setAdjustEndDate(new Date());
						implementationLPRInfo.setAdjustWrongMsg(e.getMessage());
						//更新执行情况
						ImplementationLPRFactory.getLocalInstance(ctx).update(new ObjectUuidPK(implementationLPRInfo.getId().toString()), implementationLPRInfo);
					}
				}
				AdjustInterestMatterFactory.getLocalInstance(ctx).update(new ObjectUuidPK(info.getId()), info);
			}
		} catch (Exception e) {
			e.printStackTrace();
			errorMsg = e.getMessage();
		}
		return errorMsg;
	}
}
