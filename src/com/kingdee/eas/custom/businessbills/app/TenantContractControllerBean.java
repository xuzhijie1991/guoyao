package com.kingdee.eas.custom.businessbills.app;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import mondrian.rolap.BitKey.Big;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.attachment.util.Sout;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupCollection;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupFactory;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.CustomerGroupDetailInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierGroupDetailInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.master.cssp.UsedStatusEnum;
import com.kingdee.eas.basedata.org.CtrlUnitCollection;
import com.kingdee.eas.basedata.org.CtrlUnitFactory;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.IncomeLogCollection;
import com.kingdee.eas.custom.bills.IncomeLogFactory;
import com.kingdee.eas.custom.bills.IncomeLogInfo;
import com.kingdee.eas.custom.bills.TaxRateCollection;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.custom.bills.TaxRateInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.IncomeDisUtil;
import com.kingdee.eas.custom.businessbills.RefFeeTypeUtil;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCashEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractOtherEntryInfo;
import com.kingdee.eas.custom.businessbills.beforeOrAfterEnum;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.IncomeDisUtilNew;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.incomeDis.IncomeDisUtilEx;
import com.kingdee.util.NumericExceptionSubItem;

@SuppressWarnings("serial")
public class TenantContractControllerBean extends AbstractTenantContractControllerBean
{
	private static Logger logger =
		Logger.getLogger("com.kingdee.eas.custom.businessbills.app.TenantContractControllerBean");

	private static ExecutorService executor  = Executors.newCachedThreadPool(); 

	@Override
	protected IObjectPK _save(Context ctx, IObjectValue model)
	throws BOSException, EASBizException {
		TenantContractInfo info  = (TenantContractInfo)model;
		
		/*
		if(info.containsKey("调息变更")){
			System.out.println("---合同："+info.getNumber()+"调息变更,不对客商进行同步，避免线程阻塞！----");
		}else{
			try{
				CustomerInfo ci= (CustomerInfo)EleasingFacadeUtil.sysBasedata(ctx, null, info.getTenantStr(), 0, false,null);
				EleasingFacadeUtil.sysBasedata(ctx, null, info.getTenantStr(), 1, false,null);
				info.setTenant(ci);
			}catch(Exception e){
				throw new BOSException("合同保存同步客商失败");
			}
		}
		Boolean isChange=false;
		Boolean isStart=false;
		Boolean isSpecialChange=false;
		if(info.containsKey("isChange")){   //判断是否变更

			Object obj=info.get("isChange");
			if(obj instanceof Boolean){
				isChange=(Boolean)obj;
			}
		}	
		if(info.containsKey("isSpecialChange")){   //判断是否变更

			Object obj=info.get("isSpecialChange");
			if(obj instanceof Boolean){
				isSpecialChange=(Boolean)obj;
			}
		}	

		if(info.containsKey("isStart")){  //判断是否起租 
			Object obj=info.get("isStart");
			if(obj instanceof Boolean){
				isStart=(Boolean)obj;
			}
		}*/
		// Richard-2023 Start
		if(FactoringUtil.isEnableFactoring(ctx)) {
			if(("YWLX_1").equals(info.getTenBizType().getNumber())
					||("YWLX_2").equals(info.getTenBizType().getNumber())
					||("YWLX_4").equals(info.getTenBizType().getNumber())){	
				TenantContractServerUtil.checkEquipmentAndDeposit(info);
			}
		} else {
			if(("YWLX_1").equals(info.getTenBizType().getNumber())||("YWLX_2").equals(info.getTenBizType().getNumber())){	
				TenantContractServerUtil.checkEquipmentAndDeposit(info);
			}
		}
		// Richard-2023 End
		TenantContractServerUtil.setExData(ctx, info);

//		info.getAssEntrys().sort("planDate");

	//	if(!isChange&&!isStart){ //特殊变更为true时isChange一定为true，所以无需单独考虑

		TenantContractServerUtil.setChangeHisRecordEntry(ctx,info);
			IObjectPK ObjectUuidPK =null;
			try{
				ObjectUuidPK = super._save(ctx, info);
				// Richard-2023 Start
//				if(FactoringUtil.isEnableFactoring(ctx)) {
//					ObjectUuidPK = super._save(ctx, info);
//				} else {
//					if(!("YWLX_4").equals(info.getTenBizType().getNumber())) {
//						ObjectUuidPK = super._save(ctx, info);
//					} else {
//						ObjectUuidPK = new ObjectUuidPK();
//					}
//				}
				// Richard-2023 End
			}catch(Exception e){
				System.out.println(e.getMessage());	
			}
			
			//收入分布重算另外想办法处理，放这里必然卡爆
			
			
			/*
			if(info.containsKey("调息变更")||info.containsKey("税率变更")||info.containsKey("合同起租")||info.containsKey("手动变更")||info.containsKey("租金变更")||info.containsKey("返利分摊")){		
				try {
					//2021-02-25
					if(info.containsKey("调息变更")){
						System.out.println("---合同："+info.getNumber()+"调息变更,不对收入分布进行测算，用于事务进行计算，否则线程阻塞----");
					}else{
						fun(info,ctx);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}else{
				System.out.println("---合同："+info.getNumber()+"此次变更,不对收入分布进行测算----");
			}
			//强制同步收入汇总的不含税金额于合同上的相应不含税金额一致
			try{
			IncomeDisUtil.updateIncomeSummaryNoTaxAmount(info,ctx);
			}catch(Exception e){
				System.out.println("---合同："+info.getNumber()+"强制同步收入汇总不含税金额失败----"+e.getMessage());	
			}
			
			
			return ObjectUuidPK;
		}*/
	//	else {
			//生成变更单逻辑 ，包括起租类型

	//		IObjectPK pk= ChangeManageFactory.getLocalInstance(ctx).genChangeMange(info);
	//		System.out.println("变更单/起租单ID:"+pk.toString());
	//		return null;  
	//	}
			
			//强制同步收入汇总的不含税金额于合同上的相应不含税金额一致
			try{
			IncomeDisUtil.updateIncomeSummaryNoTaxAmount(info,ctx);
			}catch(Exception e){
				System.out.println("---合同："+info.getNumber()+"强制同步收入汇总不含税金额失败----"+e.getMessage());	
			}
			return ObjectUuidPK;
	}

/*
	private Object sysBase(Context ctx, TenantContractInfo info)
	throws EASBizException, BOSException {
		String tenantName = info.getTenantStr();
		//开始同步基础资料
		String baseGroupNumber="05";  //基本分类的编码，很重要

		Object result=null;
		CtrlUnitInfo cu=null;

		try{
			cu= CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection("where level=1").get(0);
		}catch(Exception e){  }

		if(cu==null){
			throw new EASBizException(new NumericExceptionSubItem("","获取CU失败"));
		}


		CSSPGroupInfo baseCustomerGroup=null;
		CSSPGroupInfo baseSupplierGroup=null;
		CSSPGroupCollection cc= CSSPGroupFactory.getLocalInstance(ctx).getCSSPGroupCollection("select *,groupStandard.* where number='"+baseGroupNumber+"' " );
		for(int i=0;i<cc.size();i++)
		{
			if(cc.get(i).getGroupStandard()!=null&&cc.get(i).getGroupStandard().getNumber().equals("customerGroupStandard"))
			{
				baseCustomerGroup=cc.get(i);
			}
			else if(cc.get(i).getGroupStandard()!=null&&cc.get(i).getGroupStandard().getNumber().equals("supplierGroupStandard")){

				baseSupplierGroup=cc.get(i);
			}

		}
		if(baseCustomerGroup==null)
		{
			throw new EASBizException(new NumericExceptionSubItem("","找不到基本客户分类"+baseGroupNumber));
		}
		if(baseSupplierGroup==null)
		{
			throw new EASBizException(new NumericExceptionSubItem("","找不到基本供应商分类"+baseGroupNumber));
		}

		if(CustomerFactory.getLocalInstance(ctx).getCustomerCollection("where name='"+tenantName+"'").size()<=0)
		{
			CustomerInfo ci=new CustomerInfo();

			ci.setName(tenantName);
			ci.setBrowseGroup(baseCustomerGroup);
			ci.setTaxRegisterNo(tenantName);	
			ci.setUsedStatus(UsedStatusEnum.APPROVED);
			CustomerGroupDetailInfo cgdInfo=new CustomerGroupDetailInfo();
			cgdInfo.setCustomerGroup(baseCustomerGroup);
			cgdInfo.setCustomer(ci);
			cgdInfo.setCustomerGroupStandard(baseCustomerGroup.getGroupStandard());
			ci.getCustomerGroupDetails().add(cgdInfo);
			ci.setCU(cu);
			ci.setAdminCU(cu);
			CustomerFactory.getLocalInstance(ctx).save(ci);
			CtrlUnitCollection ac=  CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection("where level>1");
			try{
				for(int i=0;i<ac.size();i++){
					CustomerFactory.getLocalInstance(ctx).assign(new ObjectUuidPK(cu.getId()), new ObjectUuidPK(ci.getId()), new ObjectUuidPK(ac.get(i).getId()));
				}
			}catch(Exception e){
				throw new EASBizException(new NumericExceptionSubItem("","分配新增承租人至客户失败"));
			}
			result=ci;
		}
		else{
			CustomerInfo ci=CustomerFactory.getLocalInstance(ctx).getCustomerCollection("where name='"+tenantName+"'").get(0);
			ci.setName(tenantName);
			SelectorItemCollection sc=new SelectorItemCollection();
			sc.add("name");
			CustomerFactory.getLocalInstance(ctx).updatePartial(ci, sc);
			result=ci;

		}
		//供应商
		if(SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where name='"+tenantName+"'").size()<=0)
		{
			SupplierInfo si=new SupplierInfo();

			si.setName(tenantName);
			si.setBrowseGroup(baseSupplierGroup);
			//si.setTaxRegisterNo(tenantId);
			si.setUsedStatus(UsedStatusEnum.APPROVED);
			SupplierGroupDetailInfo sgdInfo=new SupplierGroupDetailInfo();
			sgdInfo.setSupplierGroup(baseSupplierGroup);
			sgdInfo.setSupplier(si);
			sgdInfo.setSupplierGroupStandard(baseSupplierGroup.getGroupStandard());
			si.getSupplierGroupDetails().add(sgdInfo);
			si.setCU(cu);
			si.setAdminCU(cu);
			SupplierFactory.getLocalInstance(ctx).save(si);
			CtrlUnitCollection ac=  CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection("where level>1");
			try{
				for(int i=0;i<ac.size();i++){
					SupplierFactory.getLocalInstance(ctx).assign(new ObjectUuidPK(cu.getId()), new ObjectUuidPK(si.getId()), new ObjectUuidPK(ac.get(i).getId()));
				}
			}catch(Exception e){
				throw new EASBizException(new NumericExceptionSubItem("","分配新增供应商至供应商失败"));
			}
//			result=si;
		}
		else{
			SupplierInfo si=SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where name='"+tenantName+"'").get(0);
			si.setName(tenantName);
			SelectorItemCollection sc=new SelectorItemCollection();
			sc.add("name");
			SupplierFactory.getLocalInstance(ctx).updatePartial(si, sc);
//			result=si;

		}
		return result;
	}
	*/
	@Override
	protected IObjectPK _submit(Context ctx, IObjectValue model)
			throws BOSException, EASBizException {
		TenantContractInfo info = (TenantContractInfo) model;
		Boolean culateIncome = false;
		Boolean handWork = false;
		if(info.containsKey("culateIncome")){
			Object obj =  info.get("culateIncome");
			if(obj instanceof Boolean){
				culateIncome = (Boolean) obj;
			}
		}else if(info.containsKey("handWork")){
			Object obj =  info.get("handWork");
			if(obj instanceof Boolean){
				handWork = (Boolean) obj;
			}
		}
		if(culateIncome){
		
				//IncomeDisUtilNew util=new IncomeDisUtilNew(ctx,info);	
			    //util.incomeCount();
				//IncomeDisUtil.incomeCount(info, ctx);
				
			    IncomeDisUtilEx util=new IncomeDisUtilEx(ctx);
			    TenantContractCollection contracts=new TenantContractCollection();
			    contracts.add(info);
			    util.addData("合同"+info.getNumber(), contracts);
			    String rs=util.doIncomeDisAndCreateLog();
			    if(!rs.equals("")){		
			    	throw new EASBizException(new NumericExceptionSubItem("",rs));
			    }
				

			return null;
		}else if(handWork){
			try {
				fun(info, ctx);
			} catch (Exception e) {
				throw new EASBizException(new NumericExceptionSubItem("","测算收入分布失败："+e.getLocalizedMessage()));
			}
			return null;
		}else{
			
			//强制同步收入汇总的不含税金额于合同上的相应不含税金额一致
			try{
			IncomeDisUtil.updateIncomeSummaryNoTaxAmount(info,ctx);
			}catch(Exception e){
				System.out.println("---合同："+info.getNumber()+"强制同步收入汇总不含税金额失败----"+e.getMessage());	
			}
			return super._submit(ctx, model);
		}
	}



	public void fun(final TenantContractInfo info,final Context ctx) throws Exception {
	
		executor.submit(new Runnable(){
			public void run() {
				
			    IncomeDisUtilEx util=new IncomeDisUtilEx(ctx);
			    TenantContractCollection contracts=new TenantContractCollection();
			    contracts.add(info);
			    util.addData("合同"+info.getNumber(), contracts);
			    String rs=util.doIncomeDisAndCreateLog();
			    if(!rs.equals("")){
			    	throw new RuntimeException(rs);
			    }
				
				
				/*
				try {
					//IncomeDisUtil.incomeCount(info,ctx);
					IncomeDisUtilNew util=new IncomeDisUtilNew(ctx,info);	
				    util.incomeCount();
					
					
				}catch(Exception e) {
					try {
						Writer result = new StringWriter();
						PrintWriter print = new PrintWriter(result);
						e.printStackTrace(print);
						IncomeLogInfo incomeLogInfo = new IncomeLogInfo();
						IncomeLogCollection collection = IncomeLogFactory.getLocalInstance(ctx).getIncomeLogCollection("where biznumberid = '"+info.getId()+"' and isNotDispose = 0");
						if(collection.size()>0){
							incomeLogInfo = collection.get(0);
						}
						//数据库字段类型需要注意（varchar(max)）
						incomeLogInfo.setExceptionMsg(result.toString());
						incomeLogInfo.setNumber(info.getNumber());
						incomeLogInfo.setBizNumberId(info.getId().toString());
						incomeLogInfo.setIsNotDispose(false);
						incomeLogInfo.setBizDate(new Date());
						result.close();
						print.close();
						IncomeLogFactory.getLocalInstance(ctx).save(incomeLogInfo);
					} catch (Exception e1) {
						e1.printStackTrace();
					}
					throw new RuntimeException(e.getMessage());
				}*/
			}
		});
	}
	
	@Override
	protected IObjectPK _sysContract(Context ctx, IObjectValue info,
			String logId) throws BOSException, EASBizException {
		TenantContractInfo ti  = (TenantContractInfo)info;
		try{
			CustomerInfo ci= (CustomerInfo)EleasingFacadeUtil.sysBasedata(ctx, null, ti.getTenantStr(), 0, false,logId);
			EleasingFacadeUtil.sysBasedata(ctx, null, ti.getTenantStr(), 1, false,logId);
			ti.setTenant(ci);
		}catch(Exception e){
			throw new BOSException("合同保存同步客商失败");
		}
		
		IObjectPK pk=_save(ctx, ti);
		return pk;
		
	}
	@Override
	protected IObjectPK _start(Context ctx, IObjectValue info, String logId)
			throws BOSException, EASBizException {
		TenantContractInfo ti  = (TenantContractInfo)info;
		TenantContractServerUtil.setExData(ctx, ti);
		MyLogUtil.write("起租开始生产起租单",logId);
		IObjectPK pk= ChangeManageFactory.getLocalInstance(ctx).genChangeMange(ti,ContractChangeTypeEnum.start,null,logId,true);
		System.out.println("起租单ID:"+pk.toString());
		MyLogUtil.write("起租单生成完毕开始重算收入分布",logId);
		try {
		    //重新加载对象
			String tid = ChangeManageFactory.getLocalInstance(ctx).getChangeManageInfo(pk).getNewId();
			if(tid!=null&&!tid.equals("")){
			ti=(TenantContractInfo) _getValue(ctx, new ObjectUuidPK(tid));
			fun(ti,ctx);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		MyLogUtil.write("起租完成",logId);
		return pk;  
	}

	@Override
	protected IObjectPK _change(Context ctx, IObjectValue info,ContractChangeTypeEnum changeType, String logId)
			throws BOSException, EASBizException {
		TenantContractInfo ti  = (TenantContractInfo)info;
		TenantContractServerUtil.setExData(ctx, ti);
		
		try{
			CustomerInfo ci= (CustomerInfo)EleasingFacadeUtil.sysBasedata(ctx, null, ti.getTenantStr(), 0, false,logId);
			EleasingFacadeUtil.sysBasedata(ctx, null, ti.getTenantStr(), 1, false,logId);
			ti.setTenant(ci);
		}catch(Exception e){
			throw new BOSException("合同保存同步客商失败");
		}
		
		IObjectPK pk= ChangeManageFactory.getLocalInstance(ctx).genChangeMange(ti,changeType,null,logId,true);
		System.out.println("变更单ID:"+pk.toString());
		try {
			if(!changeType.equals(ContractChangeTypeEnum.interestChange)){
			    //重新加载对象
				String tid = ChangeManageFactory.getLocalInstance(ctx).getChangeManageInfo(pk).getNewId();
				if(tid!=null&&!tid.equals("")){
				ti=(TenantContractInfo) _getValue(ctx, new ObjectUuidPK(tid));
				fun(ti,ctx);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pk; 
	}

	@Override
	protected void _interestChange(Context ctx, IObjectValue info, String logId)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		
	}




}