package com.kingdee.eas.custom.bills.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.custom.bills.IncomeSummaryCollection;
import com.kingdee.eas.custom.bills.IncomeSummaryFactory;
import com.kingdee.eas.custom.bills.RentTaxChangeEntryCollection;
import com.kingdee.eas.custom.bills.RentTaxChangeEntryInfo;
import com.kingdee.eas.custom.bills.RentTaxChangeInfo;
import com.kingdee.eas.custom.bills.RentTaxChangeCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import java.math.BigDecimal;

import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.Result;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class RentTaxChangeControllerBean extends AbstractRentTaxChangeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bills.app.RentTaxChangeControllerBean");
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	RentTaxChangeInfo info = (RentTaxChangeInfo) model;
    	if(getPeriod(ctx)!=null){
			PeriodInfo period = getPeriod(ctx);
	        Calendar calendar = Calendar.getInstance();
	        calendar.setTime(period.getBeginDate());
	        calendar.set(Calendar.DATE, 1);
	        Date theDate = calendar.getTime();
	        info.setUpdateDate(theDate);
		}
    	RentTaxChangeEntryCollection collection = info.getEntrys();
    	info.setChangeCount(collection.size());
    	IObjectPK id =  super._save(ctx, model);
    	if(info.containsKey("updateRent")){
    		try {
    			updateRent(info,ctx,id);
			} catch (Exception e) {
				throw new EASBizException(new NumericExceptionSubItem("",e.getMessage()));
			}
    	}
    	return id;
    }
    
    private void updateRent(RentTaxChangeInfo changeInfo,Context ctx,IObjectPK changeId) throws EASBizException{
    	
    	 String srcId=changeId==null?"租金序列税率变更":changeId.toString();
    	try {
			Map<String, TenantContractInfo> map = new HashMap<String, TenantContractInfo>();
			int count = changeInfo.getEntrys().size();
			if(count<=0){
				throw  new EASBizException(new NumericExceptionSubItem("","请至少填写一条数据"));
			}
			RentTaxChangeEntryCollection changeEntryCollection = changeInfo.getEntrys();
			for (int i = 0; i < count; i++) {
				RentTaxChangeEntryInfo changeEntryInfo = changeEntryCollection.get(i);
				TenantContractInfo info= changeEntryInfo.getContractNo();
				//获取收入分布汇总对象
				if(info!=null){
					//判断对应合同在map集合中是否存在，存在继续在之前合同的基础上进行更新
					if(map.containsKey(info.getNumber())){		
						info = map.get(info.getNumber());
					}else{
						info = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo("select *,Tenant.*,TenBizType.*,Entrys.*,entrys.taxRate.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+info.getNumber()+"' and isLast = 1");
					}
					IncomeSummaryCollection collection = IncomeSummaryFactory.getLocalInstance(ctx).getIncomeSummaryCollection(" select *,bizNumber.* where bizNumber.number = '"+info.getNumber()+"' and incomeType = 2");
					//获取变更本金税金
					BigDecimal  changePriTax = changeEntryInfo.getChangePriTax();
					if(changePriTax==null){
						throw new EASBizException(new NumericExceptionSubItem("","变更本金税金不能为空"));
					}
					if(collection.size()>0){
						BigDecimal adjAmount = collection.get(0).getAdjustAmount()==null?BigDecimal.ZERO:collection.get(0).getAdjustAmount();
						collection.get(0).setAdjustAmount(adjAmount.add(changePriTax));
					}
					//获取分录期次
					String issue = changeEntryInfo.getIssue()==null?"":changeEntryInfo.getIssue();
					//获取变更后的税率
					//String aftTaxRateStr = "";
					BigDecimal aftTax = changeEntryInfo.getAftTaxRate();;
					//获取应收利息
					BigDecimal  appInterest = changeEntryInfo.getAppInterest();
					//通过合同编号，期次查找对应合同数据
					TenantContractEntryCollection entryCollection = info.getEntrys();
					for (int j = 0; j < entryCollection.size(); j++) {
						if(issue.equals(entryCollection.get(j).getIssue())&&!appInterest.equals(BigDecimal.ZERO)&&aftTax.compareTo(BigDecimal.ZERO)==1){
							BigDecimal noTaxInterest =  appInterest.divide((aftTax.divide(new BigDecimal(100))).add(BigDecimal.ONE),2,BigDecimal.ROUND_HALF_UP);
							//TaxRateCollection rateCollection = TaxRateFactory.getRemoteInstance().getTaxRateCollection("where id = '"+id+"' and startUsing = 1");
							entryCollection.get(j).setTaxRateStr(aftTax);
							entryCollection.get(j).setNoTaxInterest(noTaxInterest);
						}
					}
					//TenantContractFactory.getRemoteInstance().update(new ObjectUuidPK(info.getId()), info);
					//info.put("adjTaxId",changeId==null?"租金序列税率变更":changeId.toString());
					map.put(info.getNumber(), info);
				}

			}
			for (String key : map.keySet()) {
				TenantContractInfo contractInfo = map.get(key);
				ChangeManageFactory.getLocalInstance(ctx).genChangeMange(contractInfo,ContractChangeTypeEnum.taxRateChange,srcId,null,true);
			}
		} catch (Exception e2) {
			throw new EASBizException(new NumericExceptionSubItem("","租金税率变更失败，失败原因:"+e2.getMessage()));
		}
    }
    
	private static PeriodInfo getPeriod(Context ctx) throws EASBizException, BOSException{
		CompanyOrgUnitInfo companyInfo = ContextUtil.getCurrentFIUnit(ctx);//获取当前公司组织
		ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getLocalInstance(ctx);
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