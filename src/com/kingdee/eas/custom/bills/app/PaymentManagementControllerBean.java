package com.kingdee.eas.custom.bills.app;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.service.formula.builder.bosmeta.BOSType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleInfo;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRule;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementInfo;
import com.kingdee.eas.custom.bills.PaymentManagementEntryCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryFactory;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.PaymentManagementInfo;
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

public class PaymentManagementControllerBean extends AbstractPaymentManagementControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bills.app.PaymentManagementControllerBean");

    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    throws BOSException, EASBizException {
    	PaymentManagementInfo info = (PaymentManagementInfo) model;
    	int row = info.getEntrys().size();
    	for (int i = 0; i < row; i++) {
    		PaymentManagementEntryInfo entryInfo = info.getEntrys().get(i);
    	    if(entryInfo.getReceDate()==null){
    	    	entryInfo.setReceDate(new Date());
    	    }
    	}
    	String codeRuleMgr = getEBankNumber(info, ctx);
    	Map<String ,BigDecimal>checkMap=new HashMap<String, BigDecimal>();

    	//非首次投放或保证金抵扣的单据不反写合同实付
    	if(!info.containsKey("putPayment")||!info.containsKey("MarginDeduction")){
    		
    		for (int i = 0; i < row; i++) {
    			PaymentManagementEntryInfo entryInfo = info.getEntrys().get(i);
    			BOSUuid tenContractid ;
    			TenantContractInfo contractNo;
    			CostTypeInfo costType ;
    			BankAccountInfo accountInfo ;
    			SupplierInfo supplier;
    			Date startDate = null;
    			TenantContractAssEntryCollection assEntryCollection = null;
    			String planId = entryInfo.getPlanId();//计划ID
    			Date exportDate = null ;
    			tenantStatus status = null;

    			if(CheckValue.getValueIsNull(entryInfo.getCostType())){
    				throw new EASBizException(new NumericExceptionSubItem("","款项类型为空"));	
    			}else{
    				costType = entryInfo.getCostType();
    			}
    			if(CheckValue.getValueIsNull(entryInfo.getBankAccountName())){
    				throw new EASBizException(new NumericExceptionSubItem("","银行账户为空"));	
    			}else{
    				accountInfo = entryInfo.getBankAccountName();
    			}
    			if(CheckValue.getValueIsNull(entryInfo.getRevObject())){
    				throw new EASBizException(new NumericExceptionSubItem("","供应商为空"));	
    			}else{
    				supplier = entryInfo.getRevObject(); 
    			}
    			
    			if(CheckValue.getValueIsNull(entryInfo.getPayFund())){
    				throw new EASBizException(new NumericExceptionSubItem("","结算方式为空"));	
    			}
    			if(CheckValue.getValueIsNull(entryInfo.getPayAmount())){
    				throw new EASBizException(new NumericExceptionSubItem("","收付金额为空为空"));	
    			}
    			if(CheckValue.getValueIsNull(info.getNumber())||CheckValue.getValueIsNull(entryInfo.getEBankNumber())){
    				PayFundInfo fundInfo = entryInfo.getPayFund();
    				String fundNumber = "";
    				if(fundInfo!=null){
    					fundNumber = fundInfo.getNumber();
    				}
    				Date date = new Date();
    				if(entryInfo.getBankDate()!=null){
    					date = entryInfo.getBankDate();
    				}
    				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
    				String dateStr = simpleDateFormat.format(date);
    				String number = "";
    				if(codeRuleMgr!=null&&!"".equals(codeRuleMgr)){
    					String strs[]  = codeRuleMgr.split("-");
    					for (int j = 0; j < strs.length; j++) {
    						if(j==0){
    							if(!"".equals(fundNumber)&&"JSFS_1".equals(fundNumber)){
    								number = "FK"+dateStr;
    							}else if(!"".equals(fundNumber)&&("JSFS_2".equals(fundNumber)||"JSFS_3".equals(fundNumber))){
    								number = "HP"+dateStr;
    							}else{
    								//目前付款单不支持多条明细付款记录，导致付款接口程序无法生成付款单。修复方案：修改程序支持多行付款记录
    								//number = strs[i]+dateStr;
    								number = strs[j]+dateStr;
    							}
    						}else{
    							//目前付款单不支持多条明细付款记录，导致付款接口程序无法生成付款单。修复方案：修改程序支持多行付款记录
    							//number = number + strs[i];
    							number = number + strs[j];
    						}
    					}
    				}else{
    					throw new EASBizException(new NumericExceptionSubItem("","获取编码规则失败"));
    				}
    				if(number!=null&&!"".equals(number)){	
    					info.setNumber(number);
    					entryInfo.setEBankNumber(number);
    				}else{
    					throw new EASBizException(new NumericExceptionSubItem("","生成网银编码失败"));
    				}
    			}
    			//如果业务合同号不为空
    			if(!CheckValue.getValueIsNull(entryInfo.getBizNumber())){
    				//业务合同信息
    				contractNo = entryInfo.getBizNumber();
    				startDate = contractNo.getStartDate();//起租日
    				exportDate = contractNo.getExportDate();//出表日
    				status = contractNo.getStatus();//业务合同状态
    				tenContractid = contractNo.getId();
    				//标记合同已执行
    				TenantContractInfo contractNoInfo = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo(new ObjectUuidPK(tenContractid));
    				contractNoInfo.setIsDone(true);
    				TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(tenContractid), contractNoInfo);
    			}
    			
    			
    			if(!entryInfo.isIsVerification()){


    				if(entryInfo.getAppId()!= null&& !entryInfo.getCostType().getName().equals("退款")){
    					//根据业务合同编号与款项类型找到合同中对应付款计划
    					assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("where id='"+entryInfo.getAppId()+"' and parent.isLast = 1");
    					setAssEntryData(ctx, entryInfo, assEntryCollection,startDate , accountInfo ,supplier,exportDate,status);

    				}else if(entryInfo.getPlanId()!=null&&!entryInfo.getCostType().getName().equals("退款")){
    					//根据计划ID编号找到合同中对应付款计划
    					assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("where eleasingId ='"+planId+"' and parent.isLast = 1");
    					setAssEntryData(ctx, entryInfo, assEntryCollection, startDate, accountInfo ,supplier,exportDate,status);

    					// 退款不生成预收
    				}else if(entryInfo.getCostType().getName().equals("退款") && false){
    					String advid = entryInfo.getAdvId() ;
    					AdvanceManagementInfo adinfo =null;
    					if(advid==null||"".equals(advid)){
    						AdvanceManagementEntryInfo adentry  = new AdvanceManagementEntryInfo();
    						AdvanceManagementEntryCollection advc = AdvanceManagementEntryFactory.getLocalInstance(ctx).getAdvanceManagementEntryCollection("select * , parent where eBankNumber = '"+entryInfo.getRecEbankNumber()+"'");
    						if(advc.size()>0){
    							BOSUuid id = advc.get(0).getParent().getId();
    							adinfo = AdvanceManagementFactory.getLocalInstance(ctx).getAdvanceManagementInfo(new ObjectUuidPK(id));
    						}else{
    							throw new EASBizException(new NumericExceptionSubItem("","预收单中没有预收网银编码为：'"+entryInfo.getRecEbankNumber()+"'的数据"));
    						}
    						//默认科目：2203001009
    						AccountViewInfo av = AccountViewFactory.getLocalInstance(ctx).getAccountViewInfo(new ObjectUuidPK("IBUAAAAAO/idqZgm"));
    						adentry.setAccountView(av);
    						adentry.setSupplier(supplier);
    						adentry.setCostType(entryInfo.getCostType());
    						adentry.setAdvanceAmount(entryInfo.getPayAmount());
    						adentry.setAmount(entryInfo.getPayAmount().multiply(new BigDecimal(-1)));
    						adentry.setEBankNumber(entryInfo.getRecEbankNumber());
    						adentry.setReceDate(entryInfo.getReceDate());
    						ReceiptManagementEntryCollection rc = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where eBankNumber = '"+entryInfo.getRecEbankNumber()+"'");
    						if(rc.size()>0){
    							adentry.setBankDate(rc.get(0).getBankDate());
//    							adentry.setBankAccount(rc.get(0).getBankAccount());
    							adentry.setBankAccountName(rc.get(0).getBankAccountName());
    							adentry.setCashAmount(rc.get(0).getReceiptAmount());
    						}else{
    							throw new EASBizException(new NumericExceptionSubItem("","没有对应的收款网银"));
    						}
    						adentry.setNoToVoucher(true);
    						adinfo.getEntrys().add(adentry);
    						IObjectPK advId  = AdvanceManagementFactory.getLocalInstance(ctx).save(adinfo);
    						entryInfo.setAdvId(advId.toString());
    					}else{
    						AdvanceManagementCollection ac = AdvanceManagementFactory.getLocalInstance(ctx).getAdvanceManagementCollection("select * where id = '"+advid+"'");
    						if(ac.size()>0){
    							AdvanceManagementInfo oldinfo = ac.get(0);
    							AdvanceManagementEntryInfo aentry = oldinfo.getEntrys().get(0);
    							//默认科目：2203001009
    							AccountViewInfo av = AccountViewFactory.getLocalInstance(ctx).getAccountViewInfo(new ObjectUuidPK("IBUAAAAAO/idqZgm"));
    							aentry.setAccountView(av);
    							aentry.setSupplier(supplier);
    							aentry.setCostType(entryInfo.getCostType());
    							aentry.setReceDate(entryInfo.getReceDate());
    							aentry.setAdvanceAmount(entryInfo.getPayAmount());
    							aentry.setAmount(entryInfo.getPayAmount().multiply(new BigDecimal(-1)));
    							aentry.setEBankNumber(entryInfo.getRecEbankNumber());
    							ReceiptManagementEntryCollection rc = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where eBankNumber = '"+entryInfo.getRecEbankNumber()+"'");
    							if(rc.size()>0){
    								aentry.setBankDate(rc.get(0).getBankDate());
    								aentry.setBankAccountName(rc.get(0).getBankAccountName());
    								aentry.setCashAmount(rc.get(0).getReceiptAmount());
    							}else{
    								throw new EASBizException(new NumericExceptionSubItem("","预收款中没有找到对应款项类型为预收的付款信息"));
    							}
    							aentry.setNoToVoucher(true);
    							AdvanceManagementFactory.getLocalInstance(ctx).update(new ObjectUuidPK(advid), oldinfo);
    						}
    					}	
    				}
    			}
    		}
    	}
    	return super._save(ctx, model);
    }

	private TenantContractAssEntryInfo setAssEntryData(Context ctx,
			PaymentManagementEntryInfo entryInfo,
			TenantContractAssEntryCollection assEntryCollection, Date startDate, BankAccountInfo accountInfo, SupplierInfo supplier, Date exportDate, tenantStatus status)
			throws EASBizException, BOSException {
		TenantContractAssEntryInfo assEntryInfo;
		if(assEntryCollection.size()<=0){
			throw new EASBizException(new NumericExceptionSubItem("","没有找到对应收付计划"));
		}else{
			assEntryInfo = assEntryCollection.get(0);
		}
		//(收付计划)	含税金额
		BigDecimal planAmount = assEntryInfo.getTaxAmount();
		if(planAmount==null){
			throw new EASBizException(new NumericExceptionSubItem("","对应收付情况含税金额为空"));
		}
		//(收付计划)	核销金额
		BigDecimal cancelAmount = assEntryInfo.getCancelAmount();
		//(收付计划)	未核销金额
		BigDecimal noCancelAmount = assEntryInfo.getNotCancelAmount();
		//(付款管理)  收付金额
		BigDecimal claimAmount = entryInfo.getPayAmount()== null ? BigDecimal.ZERO :entryInfo.getPayAmount();
		BigDecimal notCancelAmount = BigDecimal.ZERO;
		
		//如果核销金额和未核销金额为空（第一次赋值）
		if(cancelAmount==null && noCancelAmount==planAmount){
			//核销金额  = 认领金额
			assEntryInfo.setCancelAmount(claimAmount);
			//未核销金额 = 含税金额（计划金额） - 认领金额
			notCancelAmount = planAmount.subtract(claimAmount);
			assEntryInfo.setNotCancelAmount(notCancelAmount);//未核销金额
		}else 
			//如果未核销金额 不等于空并且不等于0
			if(noCancelAmount!=null && !( noCancelAmount.compareTo(BigDecimal.ZERO)== 0)){
				//核销金额 = （收付情况）核销金额 + （收款管理） 认领金额
				cancelAmount = cancelAmount.add(claimAmount);
				assEntryInfo.setCancelAmount(cancelAmount);
				//未核销金额 = 含税金额（计划金额） - 核销金额
				notCancelAmount = planAmount.subtract(cancelAmount);
				if(notCancelAmount.compareTo(BigDecimal.ZERO)==-1){
					throw new EASBizException(new NumericExceptionSubItem("","核销金额大于计划金额，请检查收款单数据"));
				}else{
					assEntryInfo.setNotCancelAmount(notCancelAmount);//未核销金额
					assEntryInfo.setCancelAmount(cancelAmount);
				}
		}
		
		//赋值
		assEntryInfo.setActualDate(entryInfo.getBankDate());//实际收款日期 = 银行日期
		assEntryInfo.setRevObject(supplier);//收付对象
		
		//网银编号
		if(assEntryInfo.getEbankNumber()==null){
			assEntryInfo.setEbankNumber(entryInfo.getEBankNumber());
		}else{
			assEntryInfo.setEbankNumber(assEntryInfo.getEbankNumber()+","+entryInfo.getEBankNumber());
		}
		
		
		entryInfo.setIsVerification(true);
		entryInfo.setStartDate(startDate);
		entryInfo.setCompany(accountInfo.getCompany());
		entryInfo.setExportDate(exportDate);
		entryInfo.setStatus(status);
		
		TenantContractAssEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(assEntryInfo.getId()),assEntryInfo);
		return assEntryInfo;
	}
	
	
	/**
	 * 获取网银编码
	 * @param number 编码规则的编码
	 * @param object 需要生成编码的对象
	 * @param fundInfo 结算方式，根据不同的结算方式生成不同的网银编码
	 * @param date 银行日期
	 * @return
	 */
	private String getEBankNumber(IObjectValue object,Context ctx){
		//新增单据创建网银编码
		String codeRuleMgr = "";
		try {
			ICodingRule codingRule;
			codingRule = CodingRuleFactory.getLocalInstance(ctx);
			ICodingRuleManager codingRuleManager = CodingRuleManagerFactory.getLocalInstance(ctx);
			CodingRuleInfo codingInfo = codingRule.getCodingRuleInfo("where number='SLCCR-00000048'");//编码规则id
			codeRuleMgr = codingRuleManager.getNumber(object,codingInfo);
		} catch (BOSException e) {
			e.printStackTrace();
		} catch (EASBizException e) {
			e.printStackTrace();
		}
		return codeRuleMgr;
	}
}