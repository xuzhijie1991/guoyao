package com.kingdee.eas.custom.bills.app;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.util.NumericExceptionSubItem;

public class AdvanceManagementControllerBean extends AbstractAdvanceManagementControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bills.app.AdvanceManagementControllerBean");

    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    throws BOSException, EASBizException {
    	AdvanceManagementInfo info  = (AdvanceManagementInfo) model;
    	//分录信息
    	AdvanceManagementEntryInfo entry = info.getEntrys().get(0);
    	//cu 赋值 （根据合同对应cu）
    	for (int i = 0; i < info.getEntrys().size(); i++) {
    		TenantContractInfo ti = null;
    		if(info.getEntrys().get(i).getBizNumber()!=null){
    			ti = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo(new ObjectUuidPK(info.getEntrys().get(i).getBizNumber().getId().toString()));
    			if(ti.getCU()!=null){
    				info.setCU(ti.getCU());
    			}
    		}
		}
    	//是否仅认领至凭证对应的标记
    	if(!info.containsKey("isBackContract")){
    		int row = info.getEntrys().size();
        	for (int i = 0; i < row; i++) {
        		AdvanceManagementEntryInfo entryInfo = info.getEntrys().get(i);
        	    if(entryInfo.getReceDate()==null){
        	    	entryInfo.setReceDate(new Date());
        	    }
        	}
        	//默认科目：2203001009
        	AccountViewInfo av = AccountViewFactory.getLocalInstance(ctx).getAccountViewInfo(new ObjectUuidPK("IBUAAAAAO/idqZgm"));
        	entry.setAccountView(av);
        	saveToContract(ctx,info,row);
    	}
    	AdvanceManagementEntryCollection ac = null;

    	IObjectPK id = super._save(ctx, model);
    	 //网银编码不为空
    	if(entry.getEBankNumber()!=null){
    		//根据网银编码查询所有预收分录
    		ac = AdvanceManagementEntryFactory.getLocalInstance(ctx).getAdvanceManagementEntryCollection("where eBankNumber = '"+entry.getEBankNumber()+"'");
    		BigDecimal totalAmount =BigDecimal.ZERO;

    		for (int i = 0; i < ac.size(); i++) {
    			//合计金额
    			totalAmount = totalAmount.add(ac.get(i).getAmount());
    		}
    		//合计金额等于0
    		if(totalAmount.compareTo(BigDecimal.ZERO)== 0){
    			//该网银的isBalance设置为true
    			for (int j = 0; j < ac.size(); j++) {
    				ac.get(j).setIsBalance(true);
    				AdvanceManagementEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(ac.get(j).getId().toString()), ac.get(j));
    			}
    		}
    	}
    	
    	return id;
    }
    
    /**
     * 保存反写数据到合同
     * @param ctx
     * @param info
     * @param row
     * @throws BOSException
     * @throws EASBizException
     */
	private void saveToContract(Context ctx, AdvanceManagementInfo info, int row)
			throws BOSException, EASBizException {
		for (int i = 0; i < row; i++) {
			AdvanceManagementEntryInfo entryInfo = info.getEntrys().get(i);
			BOSUuid tenContractid ;
			String issue ;
			String number ;
			String eBankNumber ;
			TenantContractInfo contractNo ;
			CostTypeInfo costType;
			BankAccountInfo accountInfo ;
			BigDecimal rowClaimAmount  ;
			Date bankDate = new Date();//银行日期
			if(entryInfo.getBankDate()!=null){
				bankDate = entryInfo.getBankDate();//反写合同，实收日期等于预收来源--银行日期
			}
			String rentPlanId = entryInfo.getRentPlanId();//租金计划ID
			String planId = entryInfo.getPlanId();//资金计划ID
			Date exportDate = null ;
			tenantStatus status = null;
			//初始化业务合同集合
			TenantContractEntryCollection tenantContractEntryCollection = null;
			//初始化收付计划集合
			TenantContractAssEntryCollection assEntryCollection = null;
			
			if(CheckValue.getValueIsNull(entryInfo.getEBankNumber())){
				throw new EASBizException(new NumericExceptionSubItem("","预收来源网银编码不能为空"));
			}else{
				eBankNumber = entryInfo.getEBankNumber();
			}
			if(CheckValue.getValueIsNull(entryInfo.getBankAccountName())){
				throw new EASBizException(new NumericExceptionSubItem("","预收来源银行账户不能为空"));	
			}else{
				accountInfo = entryInfo.getBankAccountName();
			}
//			//为了初始化数据，允许合同号为空的预收录入，不做反写处理
//			//这个口子开了，以后客户不填业务合同直接保存，有问题找财务。
//			if(!CheckValue.getValueIsNull(entryInfo.getBizNumber())){

				//不是预收和空和退款的款项类型。需要反写到合同（预收认领租金、资金、罚息）
				if(!CheckValue.getValueIsNull(entryInfo.getCostType()) &&!"预收".equals(entryInfo.getCostType().getName())&&!"退款".equals(entryInfo.getCostType().getName())){
					costType = entryInfo.getCostType();
					if(CheckValue.getValueIsNull(entryInfo.getBizNumber())){
						throw new EASBizException(new NumericExceptionSubItem("","业务合同编码不能为空"));
					}else{
						contractNo = entryInfo.getBizNumber();
						number = contractNo.getNumber();//合同编码
						exportDate = contractNo.getExportDate();//出表日
						status = contractNo.getStatus();//业务合同状态
						tenContractid = contractNo.getId();
						//标记合同已执行
						TenantContractInfo contractNoInfo = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo(new ObjectUuidPK(tenContractid));
						contractNoInfo.setIsDone(true);
						TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(tenContractid), contractNoInfo);
					}
					if(CheckValue.getValueIsNull(entryInfo.getAdvanceAmount())){
						throw new EASBizException(new NumericExceptionSubItem("","预收核销金额不能为空"));
					}else{
						rowClaimAmount = entryInfo.getAdvanceAmount();
					}

					//手动新增 反写		款项类型为租金。easID不为空
					if("租金".equals(costType.getName()) && entryInfo.getRentAppId()!=null){

						tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where id ='"+entryInfo.getRentAppId()+"' and parent.isLast = 1");
						if(CheckValue.getValueIsNull(entryInfo.getIssue())){
							throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
						}else{
							issue = entryInfo.getIssue();
						}
						setTenConRentData(ctx, issue, rowClaimAmount, bankDate,
								tenantContractEntryCollection, number,eBankNumber,entryInfo,exportDate,status);

						//接口反写		款项类型为租金。planID不为空
					}else if("租金".equals(costType.getName()) && rentPlanId != null){

						tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where eleasingId = '"+rentPlanId+"' and parent.isLast = 1");
						if(CheckValue.getValueIsNull(entryInfo.getIssue())){
							throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
						}else{
							issue = entryInfo.getIssue();
						}
						setTenConRentData(ctx, issue, rowClaimAmount, bankDate,
								tenantContractEntryCollection, number,eBankNumber,entryInfo,exportDate,status);

						//手工录入		预收核销租金
					}else if("租金".equals(costType.getName()) && rentPlanId == null && entryInfo.getRentAppId()==null){
						tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where eleasingId = '"+rentPlanId+"' and parent.isLast = 1");
						if(CheckValue.getValueIsNull(entryInfo.getIssue())){
							throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
						}else{
							issue = entryInfo.getIssue();
						}
						setTenConRentData(ctx, issue, rowClaimAmount, bankDate,
								tenantContractEntryCollection, number,eBankNumber,entryInfo,exportDate,status);

						//手动新增 反写		款项类型为罚息。easID不为空
					}else if("罚息".equals(costType.getName()) && entryInfo.getRentAppId()!=null){

						tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where id ='"+entryInfo.getRentAppId()+"' and parent.isLast = 1");
						if(CheckValue.getValueIsNull(entryInfo.getIssue())){
							throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
						}else{
							issue = entryInfo.getIssue();
						}
						setRevPuish(ctx, entryInfo, issue, rowClaimAmount, eBankNumber,
								number,exportDate,status,tenantContractEntryCollection);

						//接口反写		款项类型为罚息。planID不为空
					}else if("罚息".equals(costType.getName()) && rentPlanId != null){

						tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where eleasingId = '"+rentPlanId+"' and parent.isLast = 1");
						if(CheckValue.getValueIsNull(entryInfo.getIssue())){
							throw new EASBizException(new NumericExceptionSubItem("","租金序列期次不能为空"));
						}else{
							issue = entryInfo.getIssue();
						}
						setRevPuish(ctx, entryInfo, issue, rowClaimAmount, eBankNumber,
								number,exportDate,status,tenantContractEntryCollection);

						//手动新增 反写		款项类型不等于罚息、租金。easID不为空
					}else if(!"租金".equals(costType.getName()) &&!"罚息".equals(costType.getName())&& planId != null){
						assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("where eleasingId ='"+planId+"' and parent.isLast = 1");
						setAssEntryData(ctx, entryInfo, assEntryCollection, number,exportDate,status);

						//接口反写		款项类型不等于罚息、租金。planID不为空
					}else if(!"租金".equals(costType.getName()) &&!"罚息".equals(costType.getName())&& entryInfo.getAppId()!= null){
						assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("where id='"+entryInfo.getAppId()+"' and parent.isLast = 1");
						setAssEntryData(ctx, entryInfo, assEntryCollection, number,exportDate,status);
					}
				}
			}
//		}
	}
	
	/**
	 * 反写合同租金序列 罚息金额
	 * @param ctx
	 * @param entryInfo
	 * @param issue
	 * @param revPunish
	 * @param eBankNumber
	 * @param number
	 * @param status 
	 * @param exportDate 
	 * @param tenantContractEntryCollection 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void setRevPuish(Context ctx, AdvanceManagementEntryInfo  entryInfo,
			String issue, BigDecimal revPunish, String eBankNumber,
			String number, Date exportDate, tenantStatus status, TenantContractEntryCollection tenantContractEntryCollection) throws BOSException, EASBizException {
//		TenantContractEntryCollection tenantContractEntryCollection;
//		//根据收款单 租金对应的easID匹配
//		tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where id ='"+entryInfo.getRentAppId()+"'");

		//初始化业务合同
		TenantContractEntryInfo tenantContractEntryInfo = null;
		if(tenantContractEntryCollection.size()<= 0){
			tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where issue = '"+issue+"' and parent.isLast = 1 and parent.number = '"+number+"'");
			if(tenantContractEntryCollection.size()<= 0){
//				throw new EASBizException(new NumericExceptionSubItem("","没有找到合同编码："+number+"的数据"));
				//标记改行金额已核销(找不到罚息对应租金，直接跳过，不做处理)
				entryInfo.setIsVerification(true);
				entryInfo.setExportDate(exportDate);
				entryInfo.setStatus(status);
				return ;
			}else{
				tenantContractEntryInfo = tenantContractEntryCollection.get(0);
			}
		}else{
			tenantContractEntryInfo = tenantContractEntryCollection.get(0);
		}
		//合同租金序列分录 --- 实收罚息
		BigDecimal tenRevPunish = tenantContractEntryInfo.getRevPunish() ;
		if(eBankNumber==null){
			tenantContractEntryInfo.setEBankNumber(eBankNumber);
		}else{
			tenantContractEntryInfo.setEBankNumber(tenantContractEntryInfo.getEBankNumber()+","+eBankNumber);
		}
		//如果实收罚息等于空，并且等于0
		if(tenRevPunish != null && tenRevPunish.compareTo(BigDecimal.ZERO)!= 0){
			revPunish =	tenRevPunish.add(revPunish);
		}
		//实收罚息
		tenantContractEntryInfo.setRevPunish(revPunish);
		
		ReceiptManagementEntryCollection rc = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where eBankNumber = '"+eBankNumber+"'");
		if(rc.size()>0){
			entryInfo.setCompany(rc.get(0).getCompany());
		}else{
			throw new EASBizException(new NumericExceptionSubItem("","找不到对应的收款单"));
		}
		
		//标记改行金额已核销
		entryInfo.setIsVerification(true);
		entryInfo.setExportDate(exportDate);
		entryInfo.setStatus(status);
		//反写至合同
		TenantContractEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(tenantContractEntryInfo.getId()),tenantContractEntryInfo);
	}
	
    /**
     * 反写合同租金序列实收金额
     * @param ctx
     * @param issue				期次
     * @param rowClaimAmount	认领金额
     * @param bankDate			银行日期
     * @param tenantContractEntryCollection
     * @param number			合同编号
     * @param entryInfo 
     * @param status 
     * @param exportDate 
     * @throws EASBizException
     * @throws BOSException
     */
	private void setTenConRentData(Context ctx, String issue,
			BigDecimal rowClaimAmount, Date bankDate,
			TenantContractEntryCollection tenantContractEntryCollection, String number,String eBankNumber, AdvanceManagementEntryInfo entryInfo, Date exportDate, tenantStatus status)
			throws EASBizException, BOSException {
		//初始化业务合同
		TenantContractEntryInfo tenantContractEntryInfo = null;
		if(tenantContractEntryCollection.size()<= 0){
			tenantContractEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("where issue = '"+issue+"' and parent.isLast = 1 and parent.number = '"+number+"'");
			if(tenantContractEntryCollection.size()<= 0){
				throw new EASBizException(new NumericExceptionSubItem("","没有找到合同编码："+number+"的数据"));
			}else{
				tenantContractEntryInfo = tenantContractEntryCollection.get(0);
			}
		}else{
			tenantContractEntryInfo = tenantContractEntryCollection.get(0);
		}
		//获取 应收租金
		BigDecimal appRent = tenantContractEntryInfo.getAppRent();
		if(appRent == null){
			throw new EASBizException(new NumericExceptionSubItem("","业务合同编码："+number+"期次为："+issue+"的应收金额为空"));
		}else{
			appRent = tenantContractEntryInfo.getAppRent() ;
		}
		//合同租金序列分录 --- 实收租金
		BigDecimal revRent = tenantContractEntryInfo.getRevRent() ;
		//合同租金序列分录 --- 未收租金
		BigDecimal notRent = tenantContractEntryInfo.getNotRent() ;
		BigDecimal unRent = BigDecimal.ZERO;
		//如果未收租金和实收租金 都等于空（第一次赋值）
		if(appRent== notRent && revRent == null){
			//实收租金等于认领金额
			tenantContractEntryInfo.setRevRent(rowClaimAmount);
			//未收租金 = 应收租金 - 实收租金
			unRent = appRent.subtract(rowClaimAmount);
			tenantContractEntryInfo.setNotRent(unRent);
			//实收日期
			tenantContractEntryInfo.setRevDate(bankDate);
			//如果未收租金不等于空 并且不等于0
		}else if((notRent!= null&& notRent.compareTo(BigDecimal.ZERO)!=0  )||rowClaimAmount.compareTo(BigDecimal.ZERO)==-1){
				//实收租金 = 合同已有实收租金+收款管理认领金额
				revRent = revRent.add(rowClaimAmount);
				tenantContractEntryInfo.setRevRent(revRent);
				//未收租金 = 应收租金 - 实收租金
				unRent = appRent.subtract(revRent);
				tenantContractEntryInfo.setNotRent(unRent);
				if(revRent.compareTo(BigDecimal.ZERO)==0){
					tenantContractEntryInfo.setRevDate(null);
				}else{
					//实收日期
					tenantContractEntryInfo.setRevDate(bankDate);
				}
		}
//		if(eBankNumber==null){
//			tenantContractEntryInfo.setEBankNumber(eBankNumber);
//		}else{
//			tenantContractEntryInfo.setEBankNumber(tenantContractEntryInfo.getEBankNumber()+","+eBankNumber);
//		}
		
		
		ReceiptManagementEntryCollection rc = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where eBankNumber = '"+eBankNumber+"'");
		if(rc.size()>0){
			entryInfo.setCompany(rc.get(0).getCompany());
		}else{
			throw new EASBizException(new NumericExceptionSubItem("","找不到对应的收款单"));
		}
		entryInfo.setIsVerification(true);
		entryInfo.setExportDate(exportDate);
		entryInfo.setStatus(status);
		entryInfo.setRentAppId(tenantContractEntryInfo.getId().toString());
		//反写至合同
		TenantContractEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(tenantContractEntryInfo.getId()),tenantContractEntryInfo);
	}
	
	
    /**
     * 反写收付计划 相关金额
     * @param ctx
     * @param entryInfo
     * @param assEntryCollection
     * @param status 
     * @param exportDate 
     * @throws BOSException
     * @throws EASBizException
     */
	private void setAssEntryData(Context ctx,
			AdvanceManagementEntryInfo entryInfo,
			TenantContractAssEntryCollection assEntryCollection,String number, Date exportDate, tenantStatus status)
	throws BOSException, EASBizException {
		TenantContractAssEntryInfo assEntryInfo;
		
		//预收来源，银行日期不等于空，实收日期=银行日期
		Date bankDate = new Date();
		if(entryInfo.getBankDate()!=null){
			bankDate = entryInfo.getBankDate();
		}
		
		if(assEntryCollection.size()<=0){
			throw new EASBizException(new NumericExceptionSubItem("","没有找到业务合同编号:"+number+"对应的收付情况"));
		}else{
			assEntryInfo = assEntryCollection.get(0);
		}
		
		//(收付计划)	含税金额
		BigDecimal planAmount = assEntryInfo.getTaxAmount();
		if(planAmount==null){
			throw new EASBizException(new NumericExceptionSubItem("","业务合同编号:"+number+"对应收付情况含税金额为空"));
		}
		//(收付计划)	核销金额
		BigDecimal cancelAmount = assEntryInfo.getCancelAmount();
		//(收付计划)	未核销金额
		BigDecimal noCancelAmount = assEntryInfo.getNotCancelAmount();
		//(收款管理)	认领金额
		BigDecimal claimAmount = entryInfo.getAdvanceAmount()== null ? BigDecimal.ZERO :entryInfo.getAdvanceAmount();
		BigDecimal notCancelAmount = BigDecimal.ZERO;
		
		//如果核销金额和未核销金额为空（第一次赋值）
		if(cancelAmount==null && noCancelAmount==planAmount){
			//核销金额  = 认领金额
			assEntryInfo.setCancelAmount(claimAmount);
			//未核销金额 = 含税金额（计划金额） - 认领金额
			notCancelAmount = planAmount.subtract(claimAmount);
			assEntryInfo.setNotCancelAmount(notCancelAmount);//未核销金额
			//如果未核销金额 不等于空并且不等于0
		}else if((noCancelAmount!=null && noCancelAmount.compareTo(BigDecimal.ZERO)!= 0)||claimAmount.compareTo(BigDecimal.ZERO)==-1){
				//核销金额 = （收付情况）核销金额 + （收款管理） 认领金额
				cancelAmount = cancelAmount.add(claimAmount);
				assEntryInfo.setCancelAmount(cancelAmount);
				//未核销金额 = 含税金额（计划金额） - 核销金额
				notCancelAmount = planAmount.subtract(cancelAmount);
				assEntryInfo.setNotCancelAmount(notCancelAmount);//未核销金额
		}
		
		//赋值
		assEntryInfo.setActualDate(bankDate);//实际收款日期  
//		if(entryInfo.getSupplier()!=null){
//			assEntryInfo.setRevObject(entryInfo.getSupplier());//收付对象
//		}
		
		//网银编号
		if(assEntryInfo.getEbankNumber()==null){
			assEntryInfo.setEbankNumber(entryInfo.getEBankNumber());
		}else{
			assEntryInfo.setEbankNumber(assEntryInfo.getEbankNumber()+","+entryInfo.getEBankNumber());
		}
		
		ReceiptManagementEntryCollection rc = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where eBankNumber = '"+entryInfo.getEBankNumber()+"'");
		if(rc.size()>0){
			entryInfo.setCompany(rc.get(0).getCompany());
		}else{
			throw new EASBizException(new NumericExceptionSubItem("","找不到对应的收款单"));
		}
		
		entryInfo.setIsVerification(true);
		entryInfo.setExportDate(exportDate);
		entryInfo.setStatus(status);

		TenantContractAssEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(assEntryInfo.getId()),assEntryInfo);
	}
}