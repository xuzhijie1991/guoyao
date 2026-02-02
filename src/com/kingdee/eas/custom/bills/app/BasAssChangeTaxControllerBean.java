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
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.metadata.IMetaDataPK;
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

import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.BasAssChangeTaxCollection;
import com.kingdee.eas.custom.bills.BasAssChangeTaxEntryCollection;
import com.kingdee.eas.custom.bills.BasAssChangeTaxEntryFactory;
import com.kingdee.eas.custom.bills.BasAssChangeTaxEntryInfo;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import java.math.BigDecimal;

import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.custom.bills.BasAssChangeTaxInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.beforeOrAfterEnum;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.Result;
import com.kingdee.eas.mm.report.commetns;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class BasAssChangeTaxControllerBean extends AbstractBasAssChangeTaxControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bills.app.BasAssChangeTaxControllerBean");
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	BasAssChangeTaxInfo info = (BasAssChangeTaxInfo) model;
    	if(getPeriod(ctx)!=null){
			PeriodInfo period = getPeriod(ctx);
	        Calendar calendar = Calendar.getInstance();
	        calendar.setTime(period.getBeginDate());
	        calendar.set(Calendar.DATE, 1);
	        Date theDate = calendar.getTime();
	        info.setUpdateDate(theDate);
		}
   	 	BasAssChangeTaxEntryCollection collection =  info.getEntrys();
   	 	info.setChangeCount(collection.size());
    	IObjectPK id = super._save(ctx, model);
    	if(info.containsKey("updateBasAss")){
    		try {
        		updateBasAss(info,ctx,id);
    		} catch (Exception e) {
    			throw new EASBizException(new NumericExceptionSubItem("","税率变更失败，失败原因："+e.getMessage()));
    		}
    	}
    	return id;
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
	
	private void updateBasAss(BasAssChangeTaxInfo assChangeTaxInfo,Context ctx,IObjectPK changeId) throws EASBizException{
		try {
			//storeFields();
			//String resultMsg = "";
			String srcId= changeId==null?"基础资产税率变更":changeId.toString();
			Map<String, TenantContractInfo> map = new HashMap<String, TenantContractInfo>();
			BasAssChangeTaxEntryCollection entryCollection = assChangeTaxInfo.getEntrys();
			if(entryCollection.size()>0){
				for (int i = 0; i < entryCollection.size(); i++) {
					//IRow row = kdtEntrys.getRow(i);
					BasAssChangeTaxEntryInfo changeTaxEntryInfo = BasAssChangeTaxEntryFactory.getLocalInstance(ctx).getBasAssChangeTaxEntryInfo("select *,contractNo.*,lessee.*,tenBizType.*,costType.*,revObject.* where id = '"+entryCollection.get(i).getId()+"'");
					TenantContractInfo info = changeTaxEntryInfo.getContractNo();
					if(info!=null){
						//通过合同编号获取合同数据
						TenantContractInfo tenInfo = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo("select *,Tenant.*,TenBizType.*,Entrys.*,entrys.taxRate.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,AssEntrys.revObject.*,RevCalEntry.* where number = '"+info.getNumber()+"' and isLast = 1");
						if(map.containsKey(info.getNumber())){
							tenInfo = map.get(info.getNumber());
						}
						//获取合同的收付情况分录
						TenantContractAssEntryCollection collection = tenInfo.getAssEntrys();
						TenantContractAssEntryInfo assEntryInfo = new TenantContractAssEntryInfo();
						TenantContractAssEntryInfo assInfo = new TenantContractAssEntryInfo();
						if(changeTaxEntryInfo.getCostType()!=null){
							assEntryInfo.setCostType(changeTaxEntryInfo.getCostType());
							assInfo.setCostType(changeTaxEntryInfo.getCostType());
						}else{
							throw new EASBizException(new NumericExceptionSubItem("","款项类型不能为空"));
						}
						if(changeTaxEntryInfo.getPayWay()!=null){
							assEntryInfo.setPayWay(changeTaxEntryInfo.getPayWay());
							assInfo.setPayWay(changeTaxEntryInfo.getPayWay());
						}
						if(changeTaxEntryInfo.getRevObject()!=null){
							assEntryInfo.setRevObject(changeTaxEntryInfo.getRevObject());
							assInfo.setRevObject(changeTaxEntryInfo.getRevObject());
						}
						if(changeTaxEntryInfo.getPlanDate()!=null){
							assEntryInfo.setPlanDate(changeTaxEntryInfo.getPlanDate());
							assInfo.setPlanDate(changeTaxEntryInfo.getPlanDate());
						}else{
							throw new EASBizException(new NumericExceptionSubItem("","计划日期不能为空"));
						}
						if(changeTaxEntryInfo.getAdjAmount()!=null){
							assEntryInfo.setTaxAmount(changeTaxEntryInfo.getAdjAmount());
						}else{
							throw new EASBizException(new NumericExceptionSubItem("","调整金额不能为空"));
						}
						if(changeTaxEntryInfo.getAftTaxRate()!=null){
							assEntryInfo.setTaxRateStr(changeTaxEntryInfo.getAftTaxRate());
						}else{
							throw new EASBizException(new NumericExceptionSubItem("","变更后税率不能为空"));
						}
						beforeOrAfterEnum afterEnum  = null;
						if(changeTaxEntryInfo.getSuperId()!=null){
							assEntryInfo.setSuperId(changeTaxEntryInfo.getSuperId());
							//						String sql = "delete from  CT_BUS_TenantContractAssEntry  where CFSuperid = '"+row.getCell("superId").getValue().toString()+"'";
							//						ISQLExecutor executor = SQLExecutorFactory.getRemoteInstance(sql);
							//						IRowSet set = executor.executeSQL();
							TenantContractAssEntryCollection assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("where id = '"+changeTaxEntryInfo.getSuperId()+"'");
							if(assEntryCollection.size()>0){
							    afterEnum = assEntryCollection.get(0).getBeginEnd();
							}
//							TenantContractAssEntryCollection assCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select * where superId = '"+changeTaxEntryInfo.getSuperId()+"'");
//							for (int j = 0; j < assCollection.size(); j++) {
//								 collection.removeObject(assCollection.get(j).getId());
//							}
							
						}
						if(afterEnum!=null){
							assInfo.setBeginEnd(afterEnum);
							assEntryInfo.setBeginEnd(afterEnum);
						}
						collection.add(assEntryInfo);
						if(changeTaxEntryInfo.getAdjAmount()!=null){
							BigDecimal adjAmount = changeTaxEntryInfo.getAdjAmount();
							assInfo.setTaxAmount(BigDecimal.ZERO.subtract(adjAmount));
						}
						if(changeTaxEntryInfo.getBefTaxRate()!=null){
							assInfo.setTaxRateStr(changeTaxEntryInfo.getBefTaxRate());
						}
						if(changeTaxEntryInfo.getSuperId()!=null){
							assInfo.setSuperId(changeTaxEntryInfo.getSuperId());
						}
						collection.add(assInfo);
						//tenInfo.put("needCalIncome", false);
						//tenInfo.put("adjTaxId",);
						map.put(tenInfo.getNumber(), tenInfo);
						//TenantContractFactory.getRemoteInstance().update(new ObjectUuidPK(tenInfo.getId()),tenInfo);
					}
				}
			}
			for (String key : map.keySet()) {
				TenantContractInfo contractInfo = map.get(key);
				ChangeManageFactory.getLocalInstance(ctx).genChangeMange(contractInfo,ContractChangeTypeEnum.taxRateChange,srcId,null,false);
			}
			/*if(!map.isEmpty()){
				actionSave_actionPerformed(e);
				MsgBox.showConfirm2("基础资料刷新成功！");
			}*/
		} catch (Exception e2) {
			throw new EASBizException(new NumericExceptionSubItem("","基础资料刷新失败，失败原因："+e2.getMessage()));
		}
	}
}