package com.kingdee.eas.custom.bills.app;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Map;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.bot.BOTRelationCollection;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryFactory;
import com.kingdee.eas.custom.bills.MarginDeductionCollection;
import com.kingdee.eas.custom.bills.MarginDeductionEntryCollection;
import com.kingdee.eas.custom.bills.MarginDeductionEntryFactory;
import com.kingdee.eas.custom.bills.MarginDeductionFactory;
import com.kingdee.eas.custom.bills.PreVerifyCollection;
import com.kingdee.eas.custom.bills.PreVerifyEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyEntryFactory;
import com.kingdee.eas.custom.bills.PreVerifyFactory;
import com.kingdee.eas.custom.bills.PreVerifyRedCollection;
import com.kingdee.eas.custom.bills.PreVerifyRedEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyRedEntryFactory;
import com.kingdee.eas.custom.bills.PreVerifyRedFactory;
import com.kingdee.eas.custom.bills.PutPaymentCollection;
import com.kingdee.eas.custom.bills.PutPaymentEntryCollection;
import com.kingdee.eas.custom.bills.PutPaymentEntryFactory;
import com.kingdee.eas.custom.bills.PutPaymentFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyFactory;
import com.kingdee.eas.custom.bills.RevVerifyRedCollection;
import com.kingdee.eas.custom.bills.RevVerifyRedEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyRedEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyRedFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.fi.gl.GLWebServiceFacadeFactory;
import com.kingdee.eas.fi.gl.VoucherCollection;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * 刷新预制证方法-回表刷新
 * @author weishengli
 * @date 2020.04.20
 * @description 用于回表资产进行相关预制证刷新
 */
public class RefreshBackVoucher implements
		ITask<ResultBean<String>, TenantContractInfo> {

	@Override
	public ResultBean<String> execute(TenantContractInfo e,Map<String, Object> params) {
		Context ctx = null;
		if(params.get("context") instanceof Context){
			ctx = (Context) params.get("context");
		}
		String msg = packageRefreshBackVoucher(e,ctx);
		//结果集
		ResultBean<String> resultBean = ResultBean.newInstance();
		resultBean.setData(msg);
		return resultBean;
	}

	/**
	 * 合同封包回表资产刷新预制证逻辑
	 * @param e
	 * @return
	 */
	public String packageRefreshBackVoucher(TenantContractInfo contractInfo,Context ctx) {
		StringBuffer resultMsg = new StringBuffer();
		try {
			PeriodInfo periodInfo = getPeriod(ctx);
			if(periodInfo == null){
				resultMsg.append("获取当前期间失败");
				return resultMsg.toString();
			}
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Calendar calendar = Calendar.getInstance();
			//设置开始日期
			calendar.setTime(periodInfo.getBeginDate());
			// 将时分秒,毫秒域清零
			calendar.set(Calendar.HOUR_OF_DAY, 0);
			calendar.set(Calendar.MINUTE, 0);
			calendar.set(Calendar.SECOND, 0);
			calendar.set(Calendar.MILLISECOND, 0);
			//期间开始日期
			String beginDate = formatter.format(calendar.getTime());
			//设置结束日期
			calendar.setTime(periodInfo.getEndDate());
			// 将时分秒,毫秒域清零
			calendar.set(Calendar.HOUR_OF_DAY, 23);
			calendar.set(Calendar.MINUTE, 59);
			calendar.set(Calendar.SECOND, 59);
			calendar.set(Calendar.MILLISECOND, 999);
			//期间结束日期
			String endDate = formatter.format(calendar.getTime());
			//收款核销数据ID
			HashSet<String> hashSetRev = new HashSet<String>();
			//收款核销红冲数据ID
			HashSet<String> hashSetRevRed = new HashSet<String>();
			//预收核销数据ID
			HashSet<String> hashSetPre = new HashSet<String>();
			//预收核销红冲数据ID
			HashSet<String> hashSetPreRed = new HashSet<String>();
			//收款数据ID
			HashSet<String> hashSetRec = new HashSet<String>();
			//预收数据ID
			HashSet<String> hashSetAdv = new HashSet<String>();
			//投放付款单ID
			HashSet<String> hashSetPut = new HashSet<String>();
			//抵扣单ID
			HashSet<String> hashSetMar = new HashSet<String>();
			RevVerifyEntryCollection revVerEntryCollection = new RevVerifyEntryCollection();
			PreVerifyEntryCollection preVerEntryCollection = new PreVerifyEntryCollection();
			RevVerifyRedEntryCollection revVerRedEntryCollection = new RevVerifyRedEntryCollection();
			PreVerifyRedEntryCollection preVerRedEntryCollection = new PreVerifyRedEntryCollection();
			if(contractInfo!=null){
				if(contractInfo.getImportDate()==null){
					resultMsg.append("合同："+contractInfo.getNumber()+"没有回表");
					return resultMsg.toString();
				}
				TenantContractCollection collection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("where id = '"+contractInfo.getId()+"'");
				if(collection.get(0).getPackageName()==null){
					resultMsg.append("刷新预制证失败，合同："+collection.get(0).getNumber()+"尚未进行封包");
					return resultMsg.toString();
				}
				//通过合同编号查找对应的收款核销数据
				RevVerifyEntryCollection revVerifyEntryCollection = RevVerifyEntryFactory.getLocalInstance(ctx).getRevVerifyEntryCollection("select *,costTyoe.*,bizNumber.*,parent.* where bizNumber.number = '"+collection.get(0).getNumber()+"' and (costTyoe.number = 'KXLX_13' or costTyoe.number = 'KXLX_14' or costTyoe.number = 'KXLX_10')");
				for (int i = 0; i < revVerifyEntryCollection.size(); i++) {
					RevVerifyCollection revVerifyCollection = RevVerifyFactory.getLocalInstance(ctx).getRevVerifyCollection("where id = '"+revVerifyEntryCollection.get(i).getParent().getId()+"'and bankDate >= '"+beginDate+"'and bankDate <='"+endDate+"'");
					if(revVerifyCollection!=null&&revVerifyCollection.size()>0){
						//设置出表为false-2020.04.20
						revVerifyEntryCollection.get(i).setIsExport(false);
						RevVerifyEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(revVerifyEntryCollection.get(i).getId()),revVerifyEntryCollection.get(i));
						revVerEntryCollection.add(revVerifyEntryCollection.get(i));
					}
				}
				//通过合同编号查找对应的预收核销数据
				PreVerifyEntryCollection preVerifyEntryCollection = PreVerifyEntryFactory.getLocalInstance(ctx).getPreVerifyEntryCollection("select *,costTyoe.*,bizNumber.*,parent.* where bizNumber.number = '"+collection.get(0).getNumber()+"' and (costTyoe.number = 'KXLX_13' or costTyoe.number = 'KXLX_14' or costTyoe.number = 'KXLX_10')");
				for (int i = 0; i < preVerifyEntryCollection.size(); i++) {
					PreVerifyCollection preVerifyCollection = PreVerifyFactory.getLocalInstance(ctx).getPreVerifyCollection("where id = '"+preVerifyEntryCollection.get(i).getParent().getId()+"'and bankDate >= '"+beginDate+"'and bankDate <='"+endDate+"'");
					if(preVerifyCollection!=null&&preVerifyCollection.size()>0){
						//设置出表为false-2020.04.20
						preVerifyEntryCollection.get(i).setIsExport(false);
						PreVerifyEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(preVerifyEntryCollection.get(i).getId()),preVerifyEntryCollection.get(i));
						preVerEntryCollection.add(preVerifyEntryCollection.get(i));
					}
				}
				//通过合同编号查找对应的收款核销红冲数据
				RevVerifyRedEntryCollection revVerifyRedEntryCollection = RevVerifyRedEntryFactory.getLocalInstance(ctx).getRevVerifyRedEntryCollection("select *,costTyoe.*,bizNumber.*,parent.* where bizNumber.number = '"+collection.get(0).getNumber()+"' and (costTyoe.number = 'KXLX_13' or costTyoe.number = 'KXLX_14' or costTyoe.number = 'KXLX_10')");
				for (int i = 0; i < revVerifyRedEntryCollection.size(); i++) {
					RevVerifyRedCollection revVerifyRedCollection = RevVerifyRedFactory.getLocalInstance(ctx).getRevVerifyRedCollection("where id = '"+revVerifyRedEntryCollection.get(i).getParent().getId()+"'and bankDate >= '"+beginDate+"'and bankDate <='"+endDate+"'");
					if(revVerifyRedCollection!=null&&revVerifyRedCollection.size()>0){
						//设置出表为false-2020.04.20
						revVerifyRedEntryCollection.get(i).setIsExport(false);
						RevVerifyRedEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(revVerifyRedEntryCollection.get(i).getId()),revVerifyRedEntryCollection.get(i));
						revVerRedEntryCollection.add(revVerifyRedEntryCollection.get(i));
					}
				}
				//通过合同编号查找对应的预收核销红冲数据
				PreVerifyRedEntryCollection preVerifyRedEntryCollection = PreVerifyRedEntryFactory.getLocalInstance(ctx).getPreVerifyRedEntryCollection("select *,costTyoe.*,bizNumber.*,parent.* where bizNumber.number = '"+collection.get(0).getNumber()+"' and (costTyoe.number = 'KXLX_13' or costTyoe.number = 'KXLX_14' or costTyoe.number = 'KXLX_10')");
				for (int i = 0; i < preVerifyRedEntryCollection.size(); i++) {
					PreVerifyRedCollection preVerifyRedCollection = PreVerifyRedFactory.getLocalInstance(ctx).getPreVerifyRedCollection("where id = '"+preVerifyRedEntryCollection.get(i).getParent().getId()+"'and bankDate >= '"+beginDate+"'and bankDate <='"+endDate+"'");
					if(preVerifyRedCollection!=null&&preVerifyRedCollection.size()>0){
						//设置出表为false-2020.04.20
						preVerifyRedEntryCollection.get(i).setIsExport(false);
						PreVerifyRedEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(preVerifyRedEntryCollection.get(i).getId()),preVerifyRedEntryCollection.get(i));
						preVerRedEntryCollection.add(preVerifyRedEntryCollection.get(i));
					}
				}
				ReceiptManagementEntryCollection recManageEntryCollection = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("select *,costType.*,bizNumber.*,parent.* where bizNumber.number = '"+collection.get(0).getNumber()+"' and (costType.number = 'KXLX_13' or costType.number = 'KXLX_14' or costType.number = 'KXLX_10') and bankDate >= '"+beginDate+"'and bankDate <='"+endDate+"'");
				AdvanceManagementEntryCollection advManageEntryCollection = AdvanceManagementEntryFactory.getLocalInstance(ctx).getAdvanceManagementEntryCollection("select *,costType.*,bizNumber.*,parent.*  where bizNumber.number = '"+collection.get(0).getNumber()+"' and (costType.number = 'KXLX_13' or costType.number = 'KXLX_14' or costType.number = 'KXLX_10') and bankDate >= '"+beginDate+"'and bankDate <='"+endDate+"'");
				PutPaymentCollection paymentCollection = PutPaymentFactory.getLocalInstance(ctx).getPutPaymentCollection("select *,bizNumber.* where bizNumber.number = '"+collection.get(0).getNumber()+"'");
				MarginDeductionCollection deductionCollection = MarginDeductionFactory.getLocalInstance(ctx).getMarginDeductionCollection("select *,bizNumber.* where bizNumber.number = '"+collection.get(0).getNumber()+"'");
				for (int i = 0; i < paymentCollection.size(); i++) {
					PutPaymentEntryCollection putPaymentEntryCollection = PutPaymentEntryFactory.getLocalInstance(ctx).getPutPaymentEntryCollection("select *,costType.* where (costType.number = 'KXLX_13' or costType.number = 'KXLX_14' or costType.number = 'KXLX_10') and bankDate >= '"+beginDate+"'and bankDate <='"+endDate+"'");
					if(putPaymentEntryCollection.size()>0){
						hashSetPut.add(paymentCollection.get(i).getId().toString());
					}
				}
				for (int i = 0; i < deductionCollection.size(); i++) {
					MarginDeductionEntryCollection deductionEntryCollection = MarginDeductionEntryFactory.getLocalInstance(ctx).getMarginDeductionEntryCollection("select *,costType.* where (costType.number = 'KXLX_13' or costType.number = 'KXLX_14' or costType.number = 'KXLX_10') and bankDate >= '"+beginDate+"'and bankDate <='"+endDate+"'");
					if(deductionEntryCollection.size()>0){
						hashSetMar.add(deductionCollection.get(i).getId().toString());
					}
				}
				for (int i = 0; i < revVerEntryCollection.size(); i++) {
					hashSetRev.add(revVerEntryCollection.get(i).getParent().getId().toString());
				}
				for (int i = 0; i < preVerEntryCollection.size(); i++) {
					hashSetPre.add(preVerEntryCollection.get(i).getParent().getId().toString());
				}
				for (int i = 0; i < revVerRedEntryCollection.size(); i++) {
					hashSetRevRed.add(revVerRedEntryCollection.get(i).getParent().getId().toString());
				}
				for (int i = 0; i < preVerRedEntryCollection.size(); i++) {
					hashSetPreRed.add(preVerRedEntryCollection.get(i).getParent().getId().toString());
				}
				for (int i = 0; i < recManageEntryCollection.size(); i++) {
					recManageEntryCollection.get(i).setExportDate(collection.get(0).getExportDate());
					if(recManageEntryCollection.get(i).getSourceSys().equals("手工新增")){	
						hashSetRec.add(recManageEntryCollection.get(i).getParent().getId().toString());
					}
					ReceiptManagementEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(recManageEntryCollection.get(i).getId()),recManageEntryCollection.get(i));
				}
				for (int i = 0; i < advManageEntryCollection.size(); i++) {
					advManageEntryCollection.get(i).setExportDate(collection.get(0).getExportDate());
					if(advManageEntryCollection.get(i).getSourceSys().equals("手工新增")){	
						hashSetAdv.add(advManageEntryCollection.get(i).getParent().getId().toString());
					}
					AdvanceManagementEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(advManageEntryCollection.get(i).getId()),advManageEntryCollection.get(i));
				}
				resultMsg.append(deleteAndCreateVoucher(hashSetRev,"Eleasing_BizChage_ReceiptManagement",ctx,contractInfo));
				resultMsg.append(deleteAndCreateVoucher(hashSetPre, "Eleasing_BizChage_AdvanceManagement",ctx,contractInfo));
				resultMsg.append(deleteAndCreateVoucher(hashSetPut, "Eleasing_BizChage_PutPayment",ctx,contractInfo));
				resultMsg.append(deleteAndCreateVoucher(hashSetMar, "Eleasing_BizChage_MarginDeduction",ctx,contractInfo));
				resultMsg.append(deleteAndCreateVoucher(hashSetRec, "Eleasing_XXSK",ctx,contractInfo));
				resultMsg.append(deleteAndCreateVoucher(hashSetAdv, "Eleasing_BizChage_AdvanceManagement4XX",ctx,contractInfo));
				resultMsg.append(deleteAndCreateVoucher(hashSetRevRed,"XMSK_HC",ctx,contractInfo));
				resultMsg.append(deleteAndCreateVoucher(hashSetPreRed, "YSHX_HC",ctx,contractInfo));
			}
		} catch (Exception e) {
			resultMsg.append(e.getMessage());
		}
		return resultMsg.toString();
	}

    /**
     * 删除原凭证（保存和提交状态的凭证以及预制证）
     * @param hashSet
     * @param rulerNumber
     * @param ctx
     * @param info
     * @return
     * @throws EASBizException
     * @date 2020.04.20
     */
	private String deleteAndCreateVoucher(HashSet<String> hashSet,String rulerNumber,Context ctx,TenantContractInfo info) throws EASBizException{
		StringBuffer errorMsg = new StringBuffer();
		try {
			for (String id : hashSet) {
				EntityViewInfo view = new EntityViewInfo();
				FilterInfo filter = new FilterInfo();
				filter.getFilterItems().add(new FilterItemInfo("srcObjectID", id,CompareType.EQUALS)); //租金收入对应的收款核销单据ID
				filter.getFilterItems().add(new FilterItemInfo("destEntityID", "E9E7296C",CompareType.EQUALS)); //预制证单据BOSType
				view.setFilter(filter);
				//通过对应的收款记录找到单据生成的预制证并进行删除
				BOTRelationCollection relationCollection = BOTRelationFactory.getLocalInstance(ctx).getCollection(view);
				//如果找到了对应的预制凭证则通过目标单据（也就是预制证ID）去查找是否有生成凭证
				if(relationCollection.size()>0){
					EntityViewInfo voucherView = new EntityViewInfo();
					FilterInfo voucherFilter = new FilterInfo();
					voucherFilter.getFilterItems().add(new FilterItemInfo("srcObjectID", relationCollection.get(0).getDestObjectID(),CompareType.EQUALS)); //预制证的单据ID
					voucherFilter.getFilterItems().add(new FilterItemInfo("destEntityID", "2652E01E",CompareType.EQUALS)); //凭证证单据BOSType
					voucherView.setFilter(voucherFilter);
					//通过预制证的ID和凭证的bosType查找生成的凭证
					BOTRelationCollection relationVouCollection = BOTRelationFactory.getLocalInstance(ctx).getCollection(voucherView);
					//如果找到对应关系，则说明生成了预制证，通过目标单据ID（也就是凭证ID）将对应数据进行删除
					if(relationVouCollection.size()>0){
						BOTRelationFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(relationVouCollection.get(0).getId()));
						int result = 0;
						try {
							VoucherCollection voucherCollection = VoucherFactory.getLocalInstance(ctx).getVoucherCollection("select *,company.*,period.*,description where id = '"+relationVouCollection.get(0).getDestObjectID()+"' and bizStatus <> 5");
							if(voucherCollection.size() > 0){
								result = GLWebServiceFacadeFactory.getLocalInstance(ctx).deleteVoucherByID(voucherCollection.get(0).getCompany().getNumber(), voucherCollection.get(0).getId().toString());
							}else{
								result = -1;
							}
						} catch (Exception e) {
							e.printStackTrace();
						}
						if(result!=0){
							if(result == -1){
								throw  new EASBizException(new NumericExceptionSubItem("","删除凭证失败，失败编号："+result));
							}else{
								throw  new EASBizException(new NumericExceptionSubItem("","凭证已过账"));
							}
						}else{
							ActProVoucherInfo actProVoucherInfo = ActProVoucherFactory.getLocalInstance(ctx).getActProVoucherInfo("where id = '"+relationVouCollection.get(0).getSrcObjectID()+"'");
						     if(actProVoucherInfo != null){
						      actProVoucherInfo.setVoucherState(voucherState.pro);
						      actProVoucherInfo.setFivouchered(false);
						      //更新操作
						         SelectorItemCollection sc = new SelectorItemCollection();
						         sc.add(new SelectorItemInfo("voucherState"));
						         sc.add( new SelectorItemInfo("fivouchered"));
						         ActProVoucherFactory.getLocalInstance(ctx).updatePartial(actProVoucherInfo, sc);
						     }
						}
						//VoucherFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(relationVouCollection.get(0).getDestObjectID()));
						//actionDelVoucher_actionPerformed(e);
					}
					//将对应的预制证进行删除（删除预制证之前应该先将预制证的下游单据凭证进行删除）
					BOTRelationFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(relationCollection.get(0).getId()));
					ActProVoucherFactory.getLocalInstance(ctx).delete(new ObjectUuidPK(relationCollection.get(0).getDestObjectID()));
					String generateVoucherTemp = new GenerateVoucherTempUtil().generateVoucherTemp(id,rulerNumber,ctx);
					if (generateVoucherTemp.length() > 0) {
						errorMsg.append(generateVoucherTemp);
					}
				}
			}
			if(errorMsg!=null&&errorMsg.length()>0){
				return errorMsg.toString();
			}
		} catch (Exception e) {
			errorMsg.append("FAILED>>>合同[ 编码："+info.getNumber()+"]预制证刷新失败！\n");
		}
		return errorMsg.toString();
	}



	/**
	 * 获取当前会计期间
	 * @return 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	public static PeriodInfo getPeriod(Context ctx) throws BOSException, EASBizException{
		CompanyOrgUnitInfo companyInfo = ContextUtil.getCurrentFIUnit(ctx);//获取当前公司组织
		ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getLocalInstance(ctx);
		//CompanyOrgUnitInfo companyInfo = ContextUtil.getCurrentFIUnit(ctx);
		//ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();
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
