package com.kingdee.eas.custom.bills.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.HashSet;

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
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import com.kingdee.eas.fi.gl.GLWebServiceFacadeFactory;
import com.kingdee.eas.fi.gl.VoucherCollection;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.fi.gl.WSVoucher;
import com.kingdee.eas.fi.gl.WSVoucherFactory;
import com.kingdee.eas.fi.gl.app.webservice.WSGLWebServiceFacadeSrvProxy;
import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import java.math.BigDecimal;

import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.RebateShareFactory;
import com.kingdee.eas.custom.bills.RebateShareInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryFactory;
import com.kingdee.eas.custom.bills.TaxRateCollection;
import com.kingdee.eas.custom.bills.TaxRateFactory;
import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.custom.bills.RebateShareCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntry;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageInfo;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.RefFeeTypeUtil;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.custom.util.RefreshVoucherUtil;
import com.kingdee.bos.metadata.bot.BOTRelationCollection;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class RebateShareControllerBean extends AbstractRebateShareControllerBean
{
	private static Logger logger =
		Logger.getLogger("com.kingdee.eas.custom.bills.app.RebateShareControllerBean");



	@Override
	protected IObjectPK _save(Context ctx, IObjectValue model)
	throws BOSException, EASBizException {
		RebateShareInfo info = (RebateShareInfo) model;
		if(info.containsKey("share")){
			queryData(ctx,info.getContractNo(),info,false);
		}
		return super._save(ctx, model);
	}

	/**
	 * 查找返利需要刷新的所有单据
	 * @param ctx
	 * @param contractInfo
	 * @param shareInfo
	 * @throws BOSException
	 * @throws EASBizException 
	 */
	private void queryData(Context ctx,TenantContractInfo contractInfo,RebateShareInfo shareInfo,boolean doVoucher) throws BOSException, EASBizException{
		try {
			HashSet<String> hashSet = new HashSet<String>();
//			TenantContractCollection info =  TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+contractInfo.getNumber()+"' and isLast = 1");
			TenantContractCollection info =  TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,entrys.*,entrys.taxRate.*,tenBizType.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where number = '"+contractInfo.getNumber()+"' and isLast = 1");

			ChangeManageCollection manageCollection = ChangeManageFactory.getLocalInstance(ctx).getChangeManageCollection("select *,bizTypeAfter.*,entrys.*,AssEntrys.*,AssEntrys.costTypeBefore.*,AssEntrys.costTypeBefore.*,AssEntrys.costTypeAfter,OtherEntrys.*,contract.*  where contract.number = '"+contractInfo.getNumber()+"' and description = '合同起租'");
			TenantContractAssEntryCollection assEntryCollection = info.get(0).getAssEntrys();
			CostTypeCollection costTypes = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number = 'KXLX_8'");
			ReceiptManagementEntryCollection collection = null;
			RevVerifyEntryCollection revVerifyEntryCollection = null;
			for (int i = 0; i < assEntryCollection.size(); i++) {
				TenantContractAssEntryInfo assEntryInfo = assEntryCollection.get(i);
				//查找收款核销单和收款单对象
				if(assEntryInfo.getCostType().getId().equals(costTypes.get(0).getId())){
					if(assEntryInfo.getEleasingId()!=null){
						//返利收入对应的收款单对象
						collection = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where planId = '"+assEntryInfo.getEleasingId()+"' or appId = '"+assEntryInfo.getId()+"'");
						//返利收入对应的收款核销对象
						revVerifyEntryCollection = RevVerifyEntryFactory.getLocalInstance(ctx).getRevVerifyEntryCollection("where planId = '"+assEntryInfo.getEleasingId()+"'");
					}else{
						//返利收入对应的收款单对象
						collection = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where appId = '"+assEntryInfo.getId()+"'");
						//返利收入对应的收款核销对象
						revVerifyEntryCollection = RevVerifyEntryFactory.getLocalInstance(ctx).getRevVerifyEntryCollection("select *,bizNumber.*,costTyoe.* where bizNumber.id = '"+assEntryInfo.getParent().getId()+"' and costTyoe.id = '"+costTypes.get(0).getId()+"'");
					}
				}
			}
			if(shareInfo.containsKey("share")){
				shareRebate(manageCollection,ctx,shareInfo,info,collection,revVerifyEntryCollection);
			}
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("",e.getMessage()));
		}
	}

	//集中处理凭证刷新的工作
	@Override
	protected void _refVoucher(Context ctx, String rebateShareId)
			throws BOSException,EASBizException {
		
		try{
		RebateShareInfo ri=RebateShareFactory.getLocalInstance(ctx).getRebateShareInfo("select *,contractNo.* where id='"+rebateShareId+"'");
		TenantContractInfo ti=ri.getContractNo();
		 ChangeManageCollection cc = ChangeManageFactory.getLocalInstance(ctx).getChangeManageCollection("select *,bizTypeAfter.*,entrys.*,AssEntrys.*,AssEntrys.costTypeBefore.*,AssEntrys.costTypeBefore.*,AssEntrys.costTypeAfter,OtherEntrys.*,contract.*  where contract.number = '"+ti.getNumber()+"' and description = '合同起租'");
		if(cc.size()<=0)
		{
			throw new Exception("找不到合同"+ti.getNumber()+"的起租单");
		}
		ChangeManageInfo ci = cc.get(0);
		CostTypeCollection costTypes = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number = 'KXLX_9'");
		ReceiptManagementEntryCollection collection = null;
		RevVerifyEntryCollection revVerifyEntryCollection = null;

		String assEntryId=ri.getNumber(); //分摊的资金序列分录ID
		
		TenantContractAssEntryInfo ai = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryInfo("select *,parent.* where id='"+assEntryId+"'");
		
		
		if(ai.getEleasingId()!=null){
			//返利收入对应的收款单对象
			collection = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where planId = '"+ai.getEleasingId()+"' or appId = '"+ai.getId()+"'");
			//返利收入对应的收款核销对象
			revVerifyEntryCollection = RevVerifyEntryFactory.getLocalInstance(ctx).getRevVerifyEntryCollection("where planId = '"+ai.getEleasingId()+"'");
		}else{
			//返利收入对应的收款单对象
			collection = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where appId = '"+ai.getId()+"'");
			//返利收入对应的收款核销对象
			revVerifyEntryCollection = RevVerifyEntryFactory.getLocalInstance(ctx).getRevVerifyEntryCollection("select *,bizNumber.*,costTyoe.* where bizNumber.id = '"+ai.getParent().getId()+"' and costTyoe.id = '"+costTypes.get(0).getId()+"'");
		}
		//更新起租单
		HashSet<String> hashSetChange = new HashSet<String>();
		hashSetChange.add(ci.getId().toString());
		RefreshVoucherUtil.deleteAndCreateVoucher(hashSetChange,"UP_MODEL_TEMPLATE",ctx);
		
		//更新收款单
		for (int i = 0; i < collection.size(); i++) {
			if(collection.get(i).getSourceSys().equals("手工新增")){
				HashSet<String> hashSetRec = new HashSet<String>();
				hashSetRec.add(collection.get(i).getId().toString());
				RefreshVoucherUtil.deleteAndCreateVoucher(hashSetRec,"Eleasing_XXSK",ctx);
			}

		}
		
		//更新收款核销单
		if(revVerifyEntryCollection.size()>0){
			for (int i = 0; i < revVerifyEntryCollection.size(); i++) {
				HashSet<String> hashSetRev = new HashSet<String>();
				hashSetRev.add(revVerifyEntryCollection.get(i).getParent().getId().toString());
			RefreshVoucherUtil.deleteAndCreateVoucher(hashSetRev,"Eleasing_BizChage_ReceiptManagement",ctx);
			}
		}

		//更新返利分摊记录
		ri.setIsRefVoucher(true);
		SelectorItemCollection sc=new SelectorItemCollection();
		sc.add("isRefVoucher");
		RebateShareFactory.getLocalInstance(ctx).updatePartial(ri, sc);
		
		}catch(Exception e){
			throw new EASBizException(new NumericExceptionSubItem("","刷新相关凭证失败："+e.getMessage()));
		}
		
		// TODO Auto-generated method stub
		super._refVoucher(ctx, rebateShareId);
	}

	/**
	 * 返利分摊逻辑
	 * @param contractInfo 合同数据
	 * @param ctx 上下文环境信息
	 * @param shareInfo 返利分摊数据
	 * @throws EASBizException
	 */
	private void shareRebate(ChangeManageCollection manageCollection,Context ctx,RebateShareInfo shareInfo,TenantContractCollection info,ReceiptManagementEntryCollection collection,RevVerifyEntryCollection revVerifyEntryCollection) throws EASBizException{
		try {
			refVoucher(collection,revVerifyEntryCollection,ctx);
			//HashSet<String> hashSetChange = new HashSet<String>();
			if(manageCollection.size()>0){
				ChangeManageAssEntryCollection changeManageAssEntryCollection = manageCollection.get(0).getAssEntrys();
				for (int z = 0; z < changeManageAssEntryCollection.size(); z++) {
					ChangeManageAssEntryInfo assEntryInfoChange  = changeManageAssEntryCollection.get(z);
					if(assEntryInfoChange.getCostTypeBefore()!=null&&"KXLX_8".equals(assEntryInfoChange.getCostTypeBefore().getNumber())){
						CostTypeCollection costTypeCollection = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number = 'KXLX_9'");
						TaxRateCollection rateCollection = TaxRateFactory.getLocalInstance(ctx).getTaxRateCollection("select *,bizType.*,costType.* where bizType.id = '"+info.get(0).getTenBizType().getId()+"' and costType.id = '"+costTypeCollection.get(0).getId()+"'");
						if(costTypeCollection.size()>0){	
							assEntryInfoChange.setCostTypeAfter(costTypeCollection.get(0));
							assEntryInfoChange.setCostTypeBefore(costTypeCollection.get(0));
						}
						if(rateCollection.size()>0){
							if(rateCollection.get(0).getTax()!=null){
							assEntryInfoChange.setTaxRateAfter(rateCollection.get(0).getTax());
							assEntryInfoChange.setTaxRateBefore(rateCollection.get(0).getTax());
							// Richard-2023-Start
							if(RefFeeTypeUtil.isEnableRefFeeType(ctx)) {
								if(info.get(0).getRefFeeType() != null) {
									BigDecimal refRate = RefFeeTypeUtil.getRateByFeeTypeName(ctx, info.get(0).getRefFeeType());
									assEntryInfoChange.setTaxRateAfter(refRate);
									assEntryInfoChange.setTaxRateBefore(refRate);
								}
							}
							// Richard-2023-End
						}
						}
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add(new SelectorItemInfo("costTypeAfter"));
						sc.add(new SelectorItemInfo("costTypeBefore"));
						sc.add(new SelectorItemInfo("taxRateAfter"));
						sc.add(new SelectorItemInfo("taxRateBefore"));
						ChangeManageAssEntryFactory.getLocalInstance(ctx).updatePartial(assEntryInfoChange, sc);
					}

				}
				//hashSetChange.add(manageCollection.get(0).getId().toString());
				//int i = 1/0;
				//RefreshVoucherUtil.deleteAndCreateVoucher(hashSetChange,"UP_MODEL_TEMPLATE",ctx);
			}
			//获取合同收付计划分录
			TenantContractAssEntryCollection assEntryCollection = info.get(0).getAssEntrys();
			//获取合同中的返利收入金额
			BigDecimal rebate = info.get(0).getRebate();
			//获取合同中的咨询费
			BigDecimal consult =  info.get(0).getConsult();
			if(rebate!=null&&rebate.compareTo(BigDecimal.ZERO)==1){
				info.get(0).setConsult(rebate.add(consult));
				info.get(0).setRebate(BigDecimal.ZERO);
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","合同："+info.get(0).getNumber()+"不存在返利金额或返利金额为零"));
			}
			for (int j = 0; j < assEntryCollection.size(); j++) {
				TenantContractAssEntryInfo assEntryInfo  = assEntryCollection.get(j);
				if("KXLX_8".equals(assEntryInfo.getCostType().getNumber())){
					shareInfo.setNumber(assEntryInfo.getId().toString());
					shareInfo.setRebateAmount(rebate);
					shareInfo.setIsNotShare(true);
					CostTypeCollection costTypeCollection = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number = 'KXLX_9'");
					TaxRateCollection rateCollection = TaxRateFactory.getLocalInstance(ctx).getTaxRateCollection("select *,bizType.*,costType.* where bizType.id = '"+info.get(0).getTenBizType().getId()+"' and costType.id = '"+costTypeCollection.get(0).getId()+"'");
					if(costTypeCollection.size()>0){	
						assEntryInfo.setCostType(costTypeCollection.get(0));
					}
					if(rateCollection.size()>0){
						assEntryInfo.setTaxRateStr(rateCollection.get(0).getTax());			
						// Richard-2023-Start
						if(RefFeeTypeUtil.isEnableRefFeeType(ctx)) {
							if(info.get(0).getRefFeeType() != null) {
								BigDecimal refRate = RefFeeTypeUtil.getRateByFeeTypeName(ctx, info.get(0).getRefFeeType());
								assEntryInfo.setTaxRateStr(refRate);	
							}
						}
						// Richard-2023-End
					}
				}
			}
			info.get(0).setIsNotShare(true);
			info.get(0).put("rebateShare", "返利分摊");
			ChangeManageFactory.getLocalInstance(ctx).genChangeMange(info.get(0),ContractChangeTypeEnum.rebateShare,shareInfo.getId().toString(),null,true);
			//再刷一次起租预制证：2020-02-28 weishengli
			//if(manageCollection.size()>0){
				//hashSetChange.add(manageCollection.get(0).getId().toString());
				//int i = 1/0;
			//	RefreshVoucherUtil.deleteAndCreateVoucher(hashSetChange,"UP_MODEL_TEMPLATE",ctx);
			//}
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("",e.getMessage()));
		}
	}


	/**
	 * 刷新预制证
	 * @param assEntryInfo 合同收付情况分录数据
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private void refVoucher(ReceiptManagementEntryCollection collection,RevVerifyEntryCollection revVerifyEntryCollection,Context ctx) throws BOSException, EASBizException{
		try {
			HashSet<String> hashSetRev = new HashSet<String>();
			HashSet<String> hashSetRec = new HashSet<String>();
			StringBuffer errorMsg = null;
			CostTypeCollection costTypeCollection = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number = 'KXLX_9'");
			if(collection.size()>0){
				for (int i = 0; i < collection.size(); i++) {
					if(costTypeCollection.size()>0){	
						collection.get(i).setCostType(costTypeCollection.get(0));
					}
					if(collection.get(i).getSourceSys().equals("手工新增")){
						hashSetRec.add(collection.get(i).getParent().getId().toString());
					}
					ReceiptManagementEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(collection.get(i).getId()),collection.get(i));
					//RefreshVoucherUtil.deleteAndCreateVoucher(hashSetRec,"Eleasing_XXSK",ctx);
				}
			}
			if(revVerifyEntryCollection.size()>0){
				for (int i = 0; i < revVerifyEntryCollection.size(); i++) {
					if(costTypeCollection.size()>0){	
						revVerifyEntryCollection.get(i).setCostTyoe(costTypeCollection.get(0));
					}
					hashSetRev.add(revVerifyEntryCollection.get(i).getParent().getId().toString());
					RevVerifyEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(revVerifyEntryCollection.get(i).getId()),revVerifyEntryCollection.get(i));
					//RefreshVoucherUtil.deleteAndCreateVoucher(hashSetRev,"Eleasing_BizChage_ReceiptManagement",ctx);
				}
			}
			if(errorMsg!=null&&errorMsg.length()>0){
				throw new EASBizException(new NumericExceptionSubItem("",errorMsg.toString()));
			}
			//int i = 1/0;
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("","刷新收款单或者收款核销单失败："+e));
		}
	}

}