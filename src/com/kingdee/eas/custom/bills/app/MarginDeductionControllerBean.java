package com.kingdee.eas.custom.bills.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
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
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import java.math.BigDecimal;

import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleInfo;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRule;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.custom.bills.MarginDeductionEntryCollection;
import com.kingdee.eas.custom.bills.MarginDeductionEntryFactory;
import com.kingdee.eas.custom.bills.MarginDeductionEntryInfo;
import com.kingdee.eas.custom.bills.MarginDeductionInfo;
import com.kingdee.eas.custom.bills.MarginDeductionCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.PaymentManagementFactory;
import com.kingdee.eas.custom.bills.PaymentManagementInfo;
import com.kingdee.eas.custom.bills.PutPaymentEntryCollection;
import com.kingdee.eas.custom.bills.PutPaymentInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.util.IPropertyContainer;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class MarginDeductionControllerBean extends AbstractMarginDeductionControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bills.app.MarginDeductionControllerBean");

    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	try{
    		CtrlUnitInfo orgUictInfo;
    		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
    		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    		BigDecimal sumAmount = new BigDecimal(0.00);
    		MarginDeductionInfo deductionInfo = (MarginDeductionInfo) model;
    		Map<String, BigDecimal> cancelAmountMap = new HashMap<String, BigDecimal>();
    		if(deductionInfo.getBizNUmber()!=null){
    			//通过合同编号获取合同数据
    			TenantContractCollection tenantContractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,tenant.* ,AssEntrys.* where number = '"+deductionInfo.getBizNUmber().getNumber()+"' and isLast = 1");
    			if(!(tenantContractCollection.size()>0)){
    				throw new EASBizException(new NumericExceptionSubItem("","该笔抵扣未找到对应合同"));
    			}
    			tenantContractCollection.get(0).setIsDone(true);
    			orgUictInfo = tenantContractCollection.get(0).getCU();
				TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(tenantContractCollection.get(0).getId()),tenantContractCollection.get(0));
    			deductionInfo.setCompany(tenantContractCollection.get(0).getCompany());//公司
    			deductionInfo.setStatus(tenantContractCollection.get(0).getStatus());//合同状态
    			if(tenantContractCollection.get(0).getTenant()!=null){
    				String tenNumber = tenantContractCollection.get(0).getTenant().getNumber() == null?"":tenantContractCollection.get(0).getTenant().getName();
    				SupplierCollection supplierCollection = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where name = '"+tenNumber+"'");
    				if(supplierCollection.size()>0){
    					deductionInfo.setTenant(supplierCollection.get(0));
    				}
    			}
    			MarginDeductionEntryCollection collection = deductionInfo.getEntrys();
    			for (int i = 0; i < collection.size(); i++) {
    				TenantContractAssEntryCollection assEntryCollection = null;
					TenantContractEntryCollection tenEntryCollection = null;
					//获取对应合同的收付情况分录（通过ele计划ID进行获取，线上投放）
					if(collection.get(i).getCostType()!=null&&!"KXLX_13".equals(collection.get(i).getCostType().getNumber())){	
						assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select *,costType.* where parent = '"+tenantContractCollection.get(0).getId()+"' and eleasingId = '"+collection.get(i).getPlanId()+"'");
						if(assEntryCollection.size()>0){
							String id = assEntryCollection.get(0).getId() == null?"":assEntryCollection.get(0).getId().toString();
							collection.get(i).setAppId(id);
						}else{
							throw new EASBizException(new NumericExceptionSubItem("","写入合同数据失败，未找到对应的保证金"));
						}
					}else if(collection.get(i).getCostType()!=null&&"KXLX_13".equals(collection.get(i).getCostType().getNumber())){
						tenEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("select *,costType.* where parent = '"+tenantContractCollection.get(0).getId()+"' and issue = '"+collection.get(i).getIssue()+"'");
						if(tenEntryCollection.size()>0){
							String id = tenEntryCollection.get(0).getId() == null?"":tenEntryCollection.get(0).getId().toString();
							collection.get(i).setAppId(id);
						}else{
							throw new EASBizException(new NumericExceptionSubItem("","写入合同数据失败，未找到对应的租金"));
						}
					}
    				collection.get(i).setStartDate(tenantContractCollection.get(0).getStartDate());//起租日
    				collection.get(i).setExportDate(tenantContractCollection.get(0).getExportDate());//出表日
    				if(CheckValue.getValueIsNull(collection.get(i).getRentAmount())||CheckValue.getValueIsNull(collection.get(i).getCancelAmount())){
    					throw new EASBizException(new NumericExceptionSubItem("","该笔抵扣记录中金额为空"));
    				}
    				if(CheckValue.getValueIsNull(collection.get(i).getPlanId())){
    					throw new EASBizException(new NumericExceptionSubItem("","该笔抵扣记录中eleasing计划ID为空"));
    				}
    				if(CheckValue.getValueIsNull(collection.get(i).getPayfun())){
    					throw new EASBizException(new NumericExceptionSubItem("","该笔抵扣记录中结算方式为空"));
    				}
    				if(CheckValue.getValueIsNull(collection.get(i).getCostType())){
    					throw new EASBizException(new NumericExceptionSubItem("","该笔抵扣记录中款项类型为空"));
    				}
    				if(CheckValue.getValueIsNull(collection.get(i).getRevId())){
    					throw new EASBizException(new NumericExceptionSubItem("","该笔抵扣记录中RevId为空"));
    				}else{
    					MarginDeductionEntryCollection marginDeductionEntryCollection = MarginDeductionEntryFactory.getLocalInstance(ctx).getMarginDeductionEntryCollection("where revId = '"+collection.get(i).getRevId()+"'");
    					if(marginDeductionEntryCollection.size()>0){
    						throw new EASBizException(new NumericExceptionSubItem("","该笔抵扣记录数据重复传入"));
    					}
    				}
    				if(cancelAmountMap.containsKey(collection.get(i).getPlanId())){
    					BigDecimal decimal = BigDecimal.ZERO;
    					if("KXLX_13".equals(collection.get(i).getCostType().getNumber())){
    						decimal =  cancelAmountMap.get(collection.get(i).getPlanId()).add(collection.get(i).getRentAmount());
    						sumAmount = sumAmount.add(collection.get(i).getRentAmount());
    					}else{
    						decimal =  cancelAmountMap.get(collection.get(i).getPlanId()).add(collection.get(i).getCancelAmount());
    						sumAmount = sumAmount.add(collection.get(i).getCancelAmount());
    					}
    					cancelAmountMap.put(collection.get(i).getPlanId(),decimal);
    				}else{
    					if("KXLX_13".equals(collection.get(i).getCostType().getNumber())){
    						cancelAmountMap.put(collection.get(i).getPlanId(),collection.get(i).getRentAmount());
    						sumAmount = sumAmount.add(collection.get(i).getRentAmount());
    					}else{
    						cancelAmountMap.put(collection.get(i).getPlanId(),collection.get(i).getCancelAmount());
    						sumAmount = sumAmount.add(collection.get(i).getCancelAmount());
    					}
    				}
    				ReceiptManagementInfo receiptInfo = new ReceiptManagementInfo();
    				receiptInfo.setId(BOSUuid.create(receiptInfo.getBOSType()));
    				
    				if("KXLX_13".equals(collection.get(i).getCostType().getNumber())){
    					String number = getEBankNumber("SLCCR-00000046", receiptInfo,ctx);
    					String bankDate = "";
    					if(collection.get(i).getBankDate()!=null){
    						bankDate = simpleDateFormat.format(collection.get(i).getBankDate());
    					}else if(deductionInfo.getBizDate()!=null){
    						bankDate = simpleDateFormat.format(deductionInfo.getBizDate());
    						Date date = dateFormat.parse(dateFormat.format(deductionInfo.getBizDate()));
    						collection.get(i).setBankDate(date);
    					}else{
    						bankDate = simpleDateFormat.format(new Date());
    						Date date = dateFormat.parse(dateFormat.format(new Date()));
    						collection.get(i).setBankDate(date);
    					}
    					//String bankDate = simpleDateFormat.format(collection.get(i).getBankDate());
    					String[] numbers = number.split("-");
    					for (int j = 0; j < numbers.length; j++) {
    						if(j==0){
    							if(collection.get(i).getPayfun().getNumber().equals("JSFS_4")){	
    								number = "DK"+bankDate;
    							}else if(collection.get(i).getPayfun().getNumber().equals("JSFS_2")||collection.get(i).getPayfun().getNumber().equals("JSFS_3")){
    								number = "HP"+bankDate;
    							}else{
    								number = "SK"+bankDate;
    							}
    						}else if(j==2){
    							number = number + numbers[j];
    						}
    					}
    					collection.get(i).setEBankNumber(number);
    					receiptInfo.put("MarginDeduction", true);
    					receiptInfo.setNumber(number);//表头编码
    					receiptInfo.setCU(orgUictInfo);//控制单元
    					ReceiptManagementEntryCollection entryController = receiptInfo.getEntrys();
    					ReceiptManagementEntryInfo entryInfo = new ReceiptManagementEntryInfo();
    					entryInfo.setId(BOSUuid.create(entryInfo.getBOSType()));
    					
    					if(collection.get(i).getRevObject()!=null){
    						entryInfo.setRevObject(collection.get(i).getRevObject());//收付对象
    					}else{
    						SupplierCollection supplierCollection = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where number = '04-999999'");
    						entryInfo.setRevObject(supplierCollection.get(0));
    						collection.get(i).setRevObject(supplierCollection.get(0));
    					}
    					entryInfo.setEBankNumber(number);//网银编码
    					entryInfo.setReceiptAmount(collection.get(i).getRentAmount());//收款金额
    					entryInfo.setBankDate(collection.get(i).getBankDate());//银行日期
    					entryInfo.setBankAccountName(collection.get(i).getBankAccount());//银行账号
    					entryInfo.setCostType(collection.get(i).getCostType());//款项类型 
    					entryInfo.setBizNumber(deductionInfo.getBizNUmber());//业务合同编号
    					entryInfo.setClaimAmount(collection.get(i).getRentAmount());//认领金额
    					entryInfo.setSourceSys(collection.get(i).getSourceSys());//来源系统
    					entryInfo.setPayFund(collection.get(i).getPayfun());//结算方式
    					entryInfo.setStartDate(collection.get(i).getStartDate());//起租日
    					entryInfo.setCompany(tenantContractCollection.get(0).getCompany());//公司
    					entryInfo.setExportDate(tenantContractCollection.get(0).getExportDate());//出表日
    					entryInfo.setStatus(tenantContractCollection.get(0).getStatus());//合同状态
    					entryInfo.setNoToVoucher(true);//是否需要生成凭证
    					entryInfo.setIssue(collection.get(i).getIssue());//期次
    					if(deductionInfo.getReceDate()!=null){
    						entryInfo.setReceDate(deductionInfo.getReceDate());//报文接收日期
    					}else{
    						entryInfo.setReceDate(new Date());//报文接收日期
    					}
    					if(collection.get(i).getCostType()!=null&&"KXLX_13".equals(collection.get(i).getCostType().getNumber())){
							entryInfo.setRentPlanId(collection.get(i).getPlanId());//ele资金计划ID
							entryInfo.setRentAppId(collection.get(i).getAppId());//EAS资金计划ID
						}else{
							entryInfo.setPlanId(collection.get(i).getPlanId());//ele资金计划ID
							entryInfo.setAppId(collection.get(i).getAppId());//EAS资金计划ID
						}
    					entryController.add(entryInfo);
    					ReceiptManagementFactory.getLocalInstance(ctx).addnew(receiptInfo);
    				}else{
    					PaymentManagementInfo paymentManageInfo = new PaymentManagementInfo();
    					PaymentManagementEntryCollection entryCollection = paymentManageInfo.getEntrys();
    					PaymentManagementEntryInfo entryInfo = new PaymentManagementEntryInfo();
    					String number = getEBankNumber("SLCCR-00000048", paymentManageInfo,ctx);
    					String bankDate = "";
    					if(collection.get(i).getBankDate()!=null){
    						bankDate = simpleDateFormat.format(collection.get(i).getBankDate());
    					}else if(deductionInfo.getBizDate()!=null){
    						bankDate = simpleDateFormat.format(deductionInfo.getBizDate());
    						Date date = dateFormat.parse(dateFormat.format(deductionInfo.getBizDate()));
    						collection.get(i).setBankDate(date);
    					}else{
    						bankDate = simpleDateFormat.format(new Date());
    						Date date = dateFormat.parse(dateFormat.format(new Date()));
    						collection.get(i).setBankDate(date);
    					}
    					String[] numbers = number.split("-");
    					for (int j = 0; j < numbers.length; j++) {
    						if(j==0){
    							if(collection.get(i).getPayfun().getNumber().equals("JSFS_4")){	
    								number = "DK"+bankDate;
    							}else if(collection.get(i).getPayfun().getNumber().equals("JSFS_2")||collection.get(i).getPayfun().getNumber().equals("JSFS_3")){
    								number = "HP"+bankDate;
    							}else{
    								number = "SK"+bankDate;
    							}
    						}else{
    							number = number + numbers[j];
    						}
    					}
    					collection.get(i).setEBankNumber(number);
    					paymentManageInfo.put("MarginDeduction", true);
    					paymentManageInfo.setNumber(number);//网银编码
    					paymentManageInfo.setCU(orgUictInfo);//控制单元
    					entryInfo.setCostType(collection.get(i).getCostType());//款项类型
    					entryInfo.setPayFund(collection.get(i).getPayfun());//付款类型
    					entryInfo.setBizNumber(deductionInfo.getBizNUmber());//业务合同编号
    					entryInfo.setEBankNumber(number);//网银编码
    					entryInfo.setBankDate(collection.get(i).getBankDate());//银行日期
    					entryInfo.setPayAmount(collection.get(i).getRentAmount());//收付金额
    					entryInfo.setBankAccountName(collection.get(i).getBankAccount());//银行账户
    					entryInfo.setSourceSys(collection.get(i).getSourceSys());//来源系统
    					entryInfo.setStartDate(collection.get(i).getStartDate());//起租日
    					entryInfo.setCompany(tenantContractCollection.get(0).getCompany());//公司
    					entryInfo.setExportDate(tenantContractCollection.get(0).getExportDate());//出表日
    					entryInfo.setStatus(tenantContractCollection.get(0).getStatus());//合同状态
    					entryInfo.setPlanId(collection.get(i).getPlanId());//ele资金计划ID
    					entryInfo.setAppId(collection.get(i).getAppId());//EAS资金计划ID
    					if(deductionInfo.getReceDate()!=null){
    						entryInfo.setReceDate(deductionInfo.getReceDate());//报文接收日期
    					}else{
    						entryInfo.setReceDate(new Date());//报文接收日期
    					}
    					if(collection.get(i).getRevObject()!=null){
    						entryInfo.setRevObject(collection.get(i).getRevObject());//收付对象
    					}else{
    						SupplierCollection supplierCollection = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where number = '04-999999'");
    						entryInfo.setRevObject(supplierCollection.get(0));
    						collection.get(i).setRevObject(supplierCollection.get(0));
    					}
    					entryInfo.setNoToVoucher(true);//不需要生成预制证
    					entryCollection.add(entryInfo);
    					PaymentManagementFactory.getLocalInstance(ctx).addnew(paymentManageInfo);
    				}
    			}
    			//本次核销总金额
    			deductionInfo.setDeductionAmount(sumAmount);
    			for (int i = 0; i<collection.size();i++) {
    				BigDecimal amount = BigDecimal.ZERO;
    				TenantContractAssEntryCollection assEntryCollection = null;
    				TenantContractEntryCollection entryCollection = null;
    				if(collection.get(i).getPlanId()!=null){
    					//获取对应合同的收付情况分录（通过ele计划ID进行获取，线上投放） KXLX_13=租金
    					if(collection.get(i).getCostType()!=null&&!"KXLX_13".equals(collection.get(i).getCostType().getNumber())){
    						amount = collection.get(i).getCancelAmount();
    						assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select *,costType.* where parent = '"+tenantContractCollection.get(0).getId()+"' and eleasingId = '"+collection.get(i).getPlanId()+"'");
    					}else if(collection.get(i).getCostType()!=null&&"KXLX_13".equals(collection.get(i).getCostType().getNumber())){
    						entryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("select *,costType.* where parent = '"+tenantContractCollection.get(0).getId()+"' and issue = '"+collection.get(i).getIssue()+"'");
    						amount = collection.get(i).getRentAmount();
    					}
    					if(assEntryCollection!=null&&assEntryCollection.size()>0){
    						for (int j = 0; j < assEntryCollection.size(); j++) {
    							BigDecimal cancelAmountOld = BigDecimal.ZERO;
    							if(assEntryCollection.get(j).getEbankNumber()!=null&&!"".equals(assEntryCollection.get(j).getEbankNumber())){
    								String EbankNumber = assEntryCollection.get(j).getEbankNumber() + ","+collection.get(i).getEBankNumber();
    								assEntryCollection.get(j).setEbankNumber(EbankNumber);
    							}else{
    								assEntryCollection.get(j).setEbankNumber(collection.get(i).getEBankNumber());
    							}
    							if(assEntryCollection.get(j).getCancelAmount()!=null){
    								//收付情况中的原已核销金额 0
    								cancelAmountOld = assEntryCollection.get(j).getCancelAmount();
    							}
    							if("JSFS_4".equals(collection.get(i).getPayfun().getNumber())){
									BigDecimal putPayMent = BigDecimal.ZERO;
									if(assEntryCollection.get(j).getMarginAmount()!=null){
										putPayMent = putPayMent.add(assEntryCollection.get(j).getMarginAmount());
									}
									assEntryCollection.get(j).setMarginAmount(putPayMent.add(amount));//合同资金计划分录中的抵扣金额字段
								}
    							//收付情况中新的已核销金额 = 原来的已核销金额 + 本次核销金额3910
    							if(assEntryCollection.get(j).getCancelAmount()!=null){
									assEntryCollection.get(j).setCancelAmount(cancelAmountOld.add(amount));
								}else{
									assEntryCollection.get(j).setCancelAmount(amount);
								}
    							//收付情况中原来的未核销金额3910
    							BigDecimal noCancelAmountOld = BigDecimal.ZERO;
    							if(assEntryCollection.get(j).getNotCancelAmount()!=null){
    								noCancelAmountOld = assEntryCollection.get(j).getNotCancelAmount();
    							}
    							//新的未核销金额 = 原未核销金额 - 本次核销金额
    							/*if(cancelAmountMap.containsKey(assEntryCollection.get(j).getEleasingId())){
    								if(noCancelAmountOld.subtract(cancelAmountMap.get(assEntryCollection.get(j).getEleasingId())).compareTo(BigDecimal.ZERO)==-1){
    									throw new EASBizException(new NumericExceptionSubItem("","核销金额大于未核销金额"));
    								}
    								assEntryCollection.get(j).setNotCancelAmount(noCancelAmountOld.subtract(cancelAmountMap.get(assEntryCollection.get(j).getEleasingId())));
    							}else{
    								if(noCancelAmountOld.subtract(amount).compareTo(BigDecimal.ZERO)==-1){
    									throw new EASBizException(new NumericExceptionSubItem("","核销金额大于未核销金额"));
    								}
    								assEntryCollection.get(j).setNotCancelAmount(noCancelAmountOld.subtract(amount));
    							}*/
    							if(noCancelAmountOld.subtract(amount).compareTo(BigDecimal.ZERO)<0){
									throw new EASBizException(new NumericExceptionSubItem("","核销金额大于未核销金额"));	
								}
    							//实收日期
								assEntryCollection.get(j).setActualDate(collection.get(i).getBankDate());
								assEntryCollection.get(j).setNotCancelAmount(noCancelAmountOld.subtract(amount));
    							TenantContractAssEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(assEntryCollection.get(j).getId()),assEntryCollection.get(j));
    						}
    					}else if(entryCollection!=null&&entryCollection.size()>0){
    						for (int j = 0; j < entryCollection.size(); j++) {
    							BigDecimal revAmountOld = BigDecimal.ZERO;
    							if(entryCollection.get(j).getEBankNumber()!=null&&!"".equals(entryCollection.get(j).getEBankNumber())){
    								String EbankNumber = entryCollection.get(j).getEBankNumber() + ","+collection.get(i).getEBankNumber();
    								entryCollection.get(j).setEBankNumber(EbankNumber);
    							}else{
    								entryCollection.get(j).setEBankNumber(collection.get(i).getEBankNumber());
    							}
    							entryCollection.get(j).setEBankNumber(collection.get(i).getEBankNumber());
    							if(collection.get(i).getBankDate()!=null){
    								entryCollection.get(j).setRevDate(collection.get(i).getBankDate());//实收日期
    							}else if(deductionInfo.getBizDate()!=null){
    								entryCollection.get(j).setRevDate(deductionInfo.getBizDate());//实收日期
    							}else{
    								entryCollection.get(j).setRevDate(new Date());
    							}
    							if(entryCollection.get(j).getRevRent()!=null){
    								//收付情况中的原已核销金额
    								revAmountOld = entryCollection.get(j).getRevRent();
    							}
    							if("JSFS_4".equals(collection.get(i).getPayfun().getNumber())){
									BigDecimal putPayMent = BigDecimal.ZERO;
									if(entryCollection.get(j).getMarginAmount()!=null){
										putPayMent = putPayMent.add(entryCollection.get(j).getMarginAmount());
									}
									entryCollection.get(j).setMarginAmount(putPayMent.add(amount));//合同资金计划分录中的抵扣金额字段
								}
    							//收付情况中新的已核销金额 = 原来的已核销金额 + 本次核销金额
    							if(entryCollection.get(j).getRevRent()!=null){	
    								entryCollection.get(j).setRevRent(revAmountOld.add(amount));
								}else{
									entryCollection.get(j).setRevRent(amount);
								}
    							//收付情况中原来的未核销金额
    							BigDecimal noRevAmountOld = BigDecimal.ZERO;
    							if(entryCollection.get(j).getNotRent()!=null){
    								noRevAmountOld = entryCollection.get(j).getNotRent();
    							}
    							//新的未核销金额 = 原未核销金额 - 本次核销金额
    							/*if(cancelAmountMap.containsKey(entryCollection.get(j).getEleasingId())){
    								entryCollection.get(j).setNotRent(noRevAmountOld.subtract(cancelAmountMap.get(entryCollection.get(j).getEleasingId())));
    							}else{
    								entryCollection.get(j).setNotRent(noRevAmountOld.subtract(amount));
    							}*/
    							if(noRevAmountOld.subtract(amount).compareTo(BigDecimal.ZERO)<0){
									throw new EASBizException(new NumericExceptionSubItem("","核销金额大于未核销金额"));	
								}
    							entryCollection.get(j).setNotRent(noRevAmountOld.subtract(amount));
    							TenantContractEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(entryCollection.get(j).getId()),entryCollection.get(j));
    						}
    					}
    				}
    			}
    		}else{
    			throw new EASBizException(new NumericExceptionSubItem("","未找到该笔抵扣对应的合同"));
    		}

    	}catch (Exception e) {
    		throw new EASBizException(new NumericExceptionSubItem("","生成抵扣失败，失败原因："+e));
    	}
    	return super._save(ctx, model);
    }
    
    
	/**
	 * 获取网银编码
	 * @param number 编码规则的编码
	 * @param object 需要生成编码的对象
	 * @return
	 */
	private String getEBankNumber(String number,IObjectValue object,Context ctx){
		  //新增单据创建网银编码
		String codeRuleMgr = "";
    	try {
    		ICodingRule codingRule;
    		codingRule = CodingRuleFactory.getLocalInstance(ctx);
    		ICodingRuleManager codingRuleManager = CodingRuleManagerFactory.getLocalInstance(ctx);
    		CodingRuleInfo codingInfo = codingRule.getCodingRuleInfo("where number='"+number+"'");//编码规则id
    		codeRuleMgr = codingRuleManager.getNumber(object,codingInfo);
    	} catch (BOSException e) {
    		e.printStackTrace();
    	} catch (EASBizException e) {
    		e.printStackTrace();
    	}
    	return codeRuleMgr;
	}
}