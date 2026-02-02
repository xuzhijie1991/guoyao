package com.kingdee.eas.custom.bills.app;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleInfo;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.codingrule.ICodingRule;
import com.kingdee.eas.base.codingrule.ICodingRuleManager;
import com.kingdee.eas.base.uict.OrgUictInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.bills.PaymentManagementEntryCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.PaymentManagementFactory;
import com.kingdee.eas.custom.bills.PaymentManagementInfo;
import com.kingdee.eas.custom.bills.PutPaymentCollection;
import com.kingdee.eas.custom.bills.PutPaymentEntryCollection;
import com.kingdee.eas.custom.bills.PutPaymentEntryFactory;
import com.kingdee.eas.custom.bills.PutPaymentEntryInfo;
import com.kingdee.eas.custom.bills.PutPaymentFactory;
import com.kingdee.eas.custom.bills.PutPaymentInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.IncomeDisUtil;
import com.kingdee.eas.custom.businessbills.RevDirectionEnum;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.eas.custom.util.IncomeDisUtilNew;
import com.kingdee.eas.custom.util.incomeDis.IncomeDisUtilEx;
import com.kingdee.util.NumericExceptionSubItem;

public class PutPaymentControllerBean extends AbstractPutPaymentControllerBean
{
	private static Logger logger =
		Logger.getLogger("com.kingdee.eas.custom.bills.app.PutPaymentControllerBean");
	private static ExecutorService executor  = Executors.newCachedThreadPool(); 

	@Override
	protected IObjectPK _save(Context ctx, IObjectValue model)
	throws BOSException, EASBizException {
		try {
			CtrlUnitInfo orgUictInfo;
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			BigDecimal sumAmount = new BigDecimal(0.00);
			PutPaymentInfo paymentInfo = (PutPaymentInfo) model;
			Map<String, BigDecimal> cancelAmountMap = new HashMap<String, BigDecimal>();
			Map<String, SupplierInfo> supplierMap = new HashMap<String, SupplierInfo>();
			Map<String, CostTypeInfo> costTypeMap = new HashMap<String, CostTypeInfo>();
			SupplierCollection supplierCollection = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where number = '04-999999'");//默认供应商
			if(paymentInfo.getBizNumber()!=null){
				//通过合同编号获取合同数据
				TenantContractCollection tenantContractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,entrys.*,tenant.* ,AssEntrys.*,AssEntrys.CostType.* where number = '"+paymentInfo.getBizNumber().getNumber()+"' and isLast = 1");
				if(!(tenantContractCollection.size()>0)){
					throw new EASBizException(new NumericExceptionSubItem("","该笔投放未找到对应合同"));
				}
				//判断是否为第一次投放
				BigDecimal sumCancelAmount = BigDecimal.ZERO;
				TenantContractAssEntryCollection assCollection = tenantContractCollection.get(0).getAssEntrys();
				for (int i = 0; i < assCollection.size(); i++) {
					if(assCollection.get(i).getCostType().getNumber().equals("KXLX_4")&&assCollection.get(i).getCancelAmount()!=null){
						sumCancelAmount = sumCancelAmount.add(assCollection.get(i).getCancelAmount());
					}
				}
				if(sumCancelAmount.compareTo(BigDecimal.ZERO)!=1){
					paymentInfo.setFirstPutPayment(true);
				}
				tenantContractCollection.get(0).setIsDone(true);
				orgUictInfo = tenantContractCollection.get(0).getCU();
				SelectorItemCollection sc = new SelectorItemCollection();
			    sc.add(new SelectorItemInfo("isDone"));
				//判断是否为为小微项目，小微项目首次投放既起租，如果是小微项目则将合同状态更改为起租,并且将起租日更改为投放日期
				if(paymentInfo.isFirstPutPayment()&&paymentInfo.isIsXW()){
					
					if(!tenantContractCollection.get(0).getStatus().equals(tenantStatus.start)){
						tenantContractCollection.get(0).put("isStart", true);
					}
					tenantContractCollection.get(0).setStatus(tenantStatus.start);
					sc.add(new SelectorItemInfo("status"));
					if(paymentInfo.getBizDate()==null){
						throw new EASBizException(new NumericExceptionSubItem("","小微合同投放业务日期不能为空"));
					}
					tenantContractCollection.get(0).setStartDate(paymentInfo.getBizDate());
					sc.add(new SelectorItemInfo("startDate"));

				}
				
				
				TenantContractFactory.getLocalInstance(ctx).save(tenantContractCollection.get(0));
				//TenantContractFactory.getLocalInstance(ctx).updatePartial(tenantContractCollection.get(0),sc);
				
				paymentInfo.setCompany(tenantContractCollection.get(0).getCompany());//公司字段
				paymentInfo.setStatus(tenantContractCollection.get(0).getStatus());//合同状态
				if(tenantContractCollection.get(0).getTenant()!=null){
					String tenNumber = tenantContractCollection.get(0).getTenant().getNumber() == null?"":tenantContractCollection.get(0).getTenant().getName();
					SupplierCollection supplierTenCollection = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where name = '"+tenNumber+"'");//承租人
					if(supplierCollection.size()>0){
						paymentInfo.setTenant(supplierTenCollection.get(0));//承租人
					}
				}
				List<PutPaymentEntryInfo> list = new ArrayList<PutPaymentEntryInfo>();
				PutPaymentEntryCollection collection = paymentInfo.getEntrys();
				for (int i = 0; i < collection.size(); i++) {
					collection.get(i).setStartDate(tenantContractCollection.get(0).getStartDate());//起租日
					collection.get(i).setExportDate(tenantContractCollection.get(0).getExportDate());//出表日
					if(CheckValue.getValueIsNull(collection.get(i).getAmount())){
						throw new EASBizException(new NumericExceptionSubItem("","该笔投放记录中金额为空"));
					}
					if(CheckValue.getValueIsNull(collection.get(i).getPlanId())){
						throw new EASBizException(new NumericExceptionSubItem("","该笔投放记录中eleasing计划ID为空"));
					}
					if(CheckValue.getValueIsNull(collection.get(i).getPayType())){
						throw new EASBizException(new NumericExceptionSubItem("","该笔投放记录中结算方式为空"));
					}
					if(CheckValue.getValueIsNull(collection.get(i).getCostType())){
						throw new EASBizException(new NumericExceptionSubItem("","该笔投放记录中款项类型为空"));
					}
					if(CheckValue.getValueIsNull(collection.get(i).getRevId())){
						throw new EASBizException(new NumericExceptionSubItem("","该笔投放记录中RevID为空"));
					}else{
						PutPaymentEntryCollection putPaymentEntryCollection = PutPaymentEntryFactory.getLocalInstance(ctx).getPutPaymentEntryCollection("where revId = '"+collection.get(i).getRevId()+"'");
						if(putPaymentEntryCollection.size()>0){
							throw new EASBizException(new NumericExceptionSubItem("","该笔投放数据重复传入"));
						}
					}
					//判断款项类型是否为设备款，如果是则记录下标，排序使用
					if("KXLX_4".equals(collection.get(i).getCostType().getNumber())){
						list.add(collection.get(i));
					}
					//计算投放总额
					//SLC 2019-10-08 表头总金额汇总，根据收付方向为付款或付款抵扣的金额合计
					if(collection.get(i).getAmount()!=null&&(RevDirectionEnum.PAYMENT.equals(collection.get(i).getPayWay())||RevDirectionEnum.PAYMENT_deduction.equals(collection.get(i).getPayWay()))){	
						sumAmount = sumAmount.add(collection.get(i).getAmount());
					}
					if(cancelAmountMap.containsKey(collection.get(i).getPlanId())){
						BigDecimal decimal =  cancelAmountMap.get(collection.get(i).getPlanId()).add(collection.get(i).getAmount());
						cancelAmountMap.put(collection.get(i).getPlanId(),decimal);
					}else{
						cancelAmountMap.put(collection.get(i).getPlanId(),collection.get(i).getAmount());
					}
					//处理供应商
					if(collection.get(i).getRelativeRevId()!=null){
						supplierMap.put(collection.get(i).getRelativeRevId(),collection.get(i).getSupplier());	
					}
					//处理款项类型
					if((collection.get(i).getRelativeRevId()==null||"".equals(collection.get(i).getRelativeRevId()))&&collection.get(i).getCostType()!=null){
						costTypeMap.put(collection.get(i).getPlanId(), collection.get(i).getCostType());
					}
				}
				//本次核销总金额
				paymentInfo.setTotalAmout(sumAmount);
				for (int i = 0; i<collection.size();i++) {
					TenantContractAssEntryCollection assEntryCollection = null;
					TenantContractEntryCollection tenEntryCollection = null;
					//获取对应合同的收付情况分录（通过ele计划ID进行获取，线上投放）
					if(collection.get(i).getCostType()!=null&&!"KXLX_13".equals(collection.get(i).getCostType().getNumber())){	
						assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select *,parent.*,costType.* where parent.islast=1 and parent = '"+tenantContractCollection.get(0).getId()+"' and eleasingId = '"+collection.get(i).getPlanId()+"'");
						if(assEntryCollection.size()>0){
							String id = assEntryCollection.get(0).getId() == null?"":assEntryCollection.get(0).getId().toString();
							collection.get(i).setAppId(id);
						}
					}else if(collection.get(i).getCostType()!=null&&"KXLX_13".equals(collection.get(i).getCostType().getNumber())){
						tenEntryCollection = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection("select *,costType.* where parent = '"+tenantContractCollection.get(0).getId()+"' and issue = '"+collection.get(i).getIssue()+"'");
						if(tenEntryCollection.size()>0){
							String id = tenEntryCollection.get(0).getId() == null?"":tenEntryCollection.get(0).getId().toString();
							collection.get(i).setAppId(id);
						}
					}
					//处理供应商数据对应
					if(collection.get(i).getSupplier() == null){
						if(supplierMap.containsKey(collection.get(i).getPlanId())){
							collection.get(i).setSupplier(supplierMap.get(collection.get(i).getPlanId()));
						}else{
							collection.get(i).setSupplier(supplierCollection.get(0));
						}
					}
					//处理对照款项字段
					if(collection.get(i).getRelativeRevId()!=null&&!paymentInfo.isIsRed()){
						if(costTypeMap.containsKey(collection.get(i).getRelativeRevId())){
							collection.get(i).setMappCostType(costTypeMap.get(collection.get(i).getRelativeRevId()));
						}
					}else if(collection.get(i).getRelativeRevId()!=null&&paymentInfo.isIsRed()){
						PutPaymentEntryCollection paymentEntryCollection = PutPaymentEntryFactory.getLocalInstance(ctx).getPutPaymentEntryCollection("select *,costType.*,mappCostType.* where revId = '"+collection.get(i).getRelativeRevId()+"'");
						if(paymentEntryCollection.size()>0){
							collection.get(i).setMappCostType(paymentEntryCollection.get(0).getMappCostType());
						}
					}
					BigDecimal amount = BigDecimal.ZERO;
					//----------开始处理收款单数据-------------------------------
					ReceiptManagementInfo receiptInfo = new ReceiptManagementInfo();
					receiptInfo.setId(BOSUuid.create(receiptInfo.getBOSType()));
					if(collection.get(i).getPayWay().equals(RevDirectionEnum.PROCEEDS)){
						String number = getEBankNumber("SLCCR-00000046", receiptInfo,ctx);
						String bankDate = "";
						if(collection.get(i).getBankDate()!=null){
							bankDate = simpleDateFormat.format(collection.get(i).getBankDate());
						}else if(paymentInfo.getBizDate()!=null){
							bankDate = simpleDateFormat.format(paymentInfo.getBizDate());
							Date date = dateFormat.parse(dateFormat.format(paymentInfo.getBizDate()));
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
								if(collection.get(i).getPayType().getNumber().equals("JSFS_5")){	
									number = "ZK"+bankDate;
								}else if(collection.get(i).getPayType().getNumber().equals("JSFS_2")||collection.get(i).getPayType().getNumber().equals("JSFS_3")){
									number = "HP"+bankDate;
								}else{
									number = "FK"+bankDate;
								}
							}else if(j==2){
								number = number + numbers[j];
							}
						}
						collection.get(i).setEBankNumber(number);
						receiptInfo.put("putPayment", true);
						receiptInfo.setNumber(number);//表头编码
						receiptInfo.setCU(orgUictInfo);//控制单元
						ReceiptManagementEntryCollection entryController = receiptInfo.getEntrys();
						ReceiptManagementEntryInfo entryInfo = new ReceiptManagementEntryInfo();
						entryInfo.setId(BOSUuid.create(entryInfo.getBOSType()));
						if(collection.get(i).getSupplier()!=null){
							entryInfo.setRevObject(collection.get(i).getSupplier());//收付对象
						}else{
							//SupplierCollection supplierCollection = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where number = '04-999999'");
							entryInfo.setRevObject(supplierCollection.get(0));
							//collection.get(i).setSupplier(supplierCollection.get(0));
						}
						entryInfo.setEBankNumber(number);//网银编码
						entryInfo.setReceiptAmount(collection.get(i).getAmount());//收款金额
						entryInfo.setBankDate(collection.get(i).getBankDate());//银行日期
						entryInfo.setBankAccountName(collection.get(i).getBankAccount());//银行账号
						entryInfo.setCostType(collection.get(i).getCostType());//款项类型 
						entryInfo.setBizNumber(paymentInfo.getBizNumber());//业务合同编号
						entryInfo.setClaimAmount(collection.get(i).getAmount());//认领金额
						entryInfo.setSourceSys(collection.get(i).getSourceSys());//来源系统
						entryInfo.setPayFund(collection.get(i).getPayType());//结算方式
						entryInfo.setStartDate(collection.get(i).getStartDate());//起租日
						entryInfo.setCompany(tenantContractCollection.get(0).getCompany());//公司
						entryInfo.setExportDate(tenantContractCollection.get(0).getExportDate());//出表日
						entryInfo.setStatus(tenantContractCollection.get(0).getStatus());//合同状态
						if(paymentInfo.getReceDate()!=null){
							entryInfo.setReceDate(paymentInfo.getReceDate());//报文接收日期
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
						entryInfo.setNoToVoucher(true);//是否需要生成凭证
						entryInfo.setIssue(collection.get(i).getIssue());//期次
						entryController.add(entryInfo);
						ReceiptManagementFactory.getLocalInstance(ctx).addnew(receiptInfo);
					//-------------------开始处理付款单数据------------------------------------
					}else{
						PaymentManagementInfo paymentManageInfo = new PaymentManagementInfo();
						PaymentManagementEntryCollection entryCollection = paymentManageInfo.getEntrys();
						PaymentManagementEntryInfo entryInfo = new PaymentManagementEntryInfo();
						String number = getEBankNumber("SLCCR-00000048", paymentManageInfo,ctx);
						String bankDate = "";
						if(collection.get(i).getBankDate()!=null){
							bankDate = simpleDateFormat.format(collection.get(i).getBankDate());
						}else if(paymentInfo.getBizDate()!=null){
							bankDate = simpleDateFormat.format(paymentInfo.getBizDate());
						}else{
							bankDate = simpleDateFormat.format(new Date());
						}
						String[] numbers = number.split("-");
						for (int j = 0; j < numbers.length; j++) {
							if(j==0){
								if(collection.get(i).getPayType().getNumber().equals("JSFS_5")){	
									number = "ZK"+bankDate;
								}else if(collection.get(i).getPayType().getNumber().equals("JSFS_2")||collection.get(i).getPayType().getNumber().equals("JSFS_3")){
									number = "HP"+bankDate;
								}else{
									number = "FK"+bankDate;
								}
							}else{
								number = number + numbers[j];
							}
						}
						collection.get(i).setEBankNumber(number);
						paymentManageInfo.put("putPayment", true);
						paymentManageInfo.setCU(orgUictInfo);//控制单元
						paymentManageInfo.setNumber(number);//网银编码
						entryInfo.setCostType(collection.get(i).getCostType());//款项类型
						entryInfo.setPayFund(collection.get(i).getPayType());//付款类型
						entryInfo.setBizNumber(paymentInfo.getBizNumber());//业务合同编号
						entryInfo.setEBankNumber(number);//网银编码
						entryInfo.setBankDate(collection.get(i).getBankDate());//银行日期
						entryInfo.setPayAmount(collection.get(i).getAmount());//收付金额
						entryInfo.setBankAccountName(collection.get(i).getBankAccount());//银行账户
						entryInfo.setSourceSys(collection.get(i).getSourceSys());//来源系统
						entryInfo.setPlanId(collection.get(i).getPlanId());//ele资金计划ID
						entryInfo.setAppId(collection.get(i).getAppId());//EAS资金计划ID
						entryInfo.setStartDate(collection.get(i).getStartDate());//起租日
						entryInfo.setCompany(tenantContractCollection.get(0).getCompany());//公司
						entryInfo.setExportDate(tenantContractCollection.get(0).getExportDate());//出表日
						entryInfo.setStatus(tenantContractCollection.get(0).getStatus());//合同状态
						if(paymentInfo.getReceDate()!=null){
							entryInfo.setReceDate(paymentInfo.getReceDate());//报文接收日期
						}else{
							entryInfo.setReceDate(new Date());//报文接收日期
						}
						if(collection.get(i).getSupplier()!=null){
							entryInfo.setRevObject(collection.get(i).getSupplier());//收付对象
						}else{
							entryInfo.setRevObject(supplierCollection.get(0));
							//collection.get(i).setSupplier(supplierCollection.get(0));
						}
						entryInfo.setNoToVoucher(true);//不需要生成预制证
						entryCollection.add(entryInfo);
						PaymentManagementFactory.getLocalInstance(ctx).addnew(paymentManageInfo);
					}
					//---------------开始处理合同数据----------------------
					if(collection.get(i).getAmount()!=null){	
						amount =  collection.get(i).getAmount();
					}
					if(collection.get(i).getPlanId()!=null){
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
									//收付情况中的原已核销金额
									cancelAmountOld = assEntryCollection.get(j).getCancelAmount();
								}
								if("JSFS_5".equals(collection.get(i).getPayType().getNumber())){
									BigDecimal putPayMent = BigDecimal.ZERO;
									if(assEntryCollection.get(j).getPutPayAmount()!=null){
										putPayMent = putPayMent.add(assEntryCollection.get(j).getPutPayAmount());
									}
									BigDecimal newPutPayMent = putPayMent.add(amount);
									assEntryCollection.get(j).setPutPayAmount(newPutPayMent);//合同资金计划分录中的坐扣金额字段
									//只有在手续费或咨询费的时候打预收标记
									if("KXLX_3".equals(collection.get(i).getCostType().getNumber()) || "KXLX_9".equals(collection.get(i).getCostType().getNumber())){
										assEntryCollection.get(j).setIsPre(true);
									}
								}
								//收付情况中新的已核销金额 = 原来的已核销金额 + 本次核销金额
								if(assEntryCollection.get(j).getCancelAmount()!=null){
									assEntryCollection.get(j).setCancelAmount(cancelAmountOld.add(amount));
								}else{
									assEntryCollection.get(j).setCancelAmount(amount);
								}
								//收付情况中原来的未核销金额
								BigDecimal noCancelAmountOld = BigDecimal.ZERO;
								if(assEntryCollection.get(j).getNotCancelAmount()!=null){
									noCancelAmountOld = assEntryCollection.get(j).getNotCancelAmount();
								}
								/*
								//新的未核销金额 = 原未核销金额 - 本次核销金额
								if(cancelAmount.containsKey(assEntryCollection.get(j).getEleasingId())){
									if(noCancelAmountOld.subtract(cancelAmount.get(assEntryCollection.get(j).getEleasingId())).compareTo(BigDecimal.ZERO)==-1){
    									throw new EASBizException(new NumericExceptionSubItem("","核销金额大于未核销金额"));
    								}
									assEntryCollection.get(j).setNotCancelAmount(noCancelAmountOld.subtract(cancelAmount.get(assEntryCollection.get(j).getEleasingId())));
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
						}else if(tenEntryCollection!=null&&tenEntryCollection.size()>0){
							for (int j = 0; j < tenEntryCollection.size(); j++) {
								BigDecimal revAmountOld = BigDecimal.ZERO;
								if(tenEntryCollection.get(j).getEBankNumber()!=null&&!"".equals(tenEntryCollection.get(j).getEBankNumber())){
    								String EbankNumber = tenEntryCollection.get(j).getEBankNumber() + ","+collection.get(i).getEBankNumber();
    								tenEntryCollection.get(j).setEBankNumber(EbankNumber);
    							}else{
    								tenEntryCollection.get(j).setEBankNumber(collection.get(i).getEBankNumber());
    							}
								if(collection.get(i).getBankDate()!=null){
									tenEntryCollection.get(j).setRevDate(collection.get(i).getBankDate());//实收日期
								}else if(paymentInfo.getBizDate()!=null){
									tenEntryCollection.get(j).setRevDate(paymentInfo.getBizDate());//实收日期
								}else{
									tenEntryCollection.get(j).setRevDate(new Date());
								}
								if(tenEntryCollection.get(j).getRevRent()!=null){
									//收付情况中的原已核销金额
									revAmountOld = tenEntryCollection.get(j).getRevRent();
								}
								if("JSFS_5".equals(collection.get(i).getPayType().getNumber())){
									BigDecimal putPayMent = BigDecimal.ZERO;
									if(tenEntryCollection.get(j).getPutPayAmount()!=null){
										putPayMent = putPayMent.add(tenEntryCollection.get(j).getPutPayAmount());
									}
									BigDecimal newPutPayMent = putPayMent.add(amount);
									tenEntryCollection.get(j).setPutPayAmount(newPutPayMent);//合同资金计划分录中的坐扣金额字段
								}
								//收付情况中新的已核销金额 = 原来的已核销金额 + 本次核销金额
								if(tenEntryCollection.get(j).getRevRent()!=null){	
									tenEntryCollection.get(j).setRevRent(revAmountOld.add(amount));
								}else{
									tenEntryCollection.get(j).setRevRent(amount);
								}
								//收付情况中原来的未核销金额
								BigDecimal noRevAmountOld = BigDecimal.ZERO;
								if(tenEntryCollection.get(j).getNotRent()!=null){
									noRevAmountOld = tenEntryCollection.get(j).getNotRent();
								}
								//新的未核销金额 = 原未核销金额 - 本次核销金额
								/*if(cancelAmountMap.containsKey(tenEntryCollection.get(j).getEleasingId())){
									tenEntryCollection.get(j).setNotRent(noRevAmountOld.subtract(cancelAmountMap.get(tenEntryCollection.get(j).getEleasingId())));
								}else{
									tenEntryCollection.get(j).setNotRent(noRevAmountOld.subtract(amount));
								}*/
								if(noRevAmountOld.subtract(amount).compareTo(BigDecimal.ZERO)<0){
									throw new EASBizException(new NumericExceptionSubItem("","核销金额大于未核销金额"));	
								}
								tenEntryCollection.get(j).setNotRent(noRevAmountOld.subtract(amount));
								TenantContractEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(tenEntryCollection.get(j).getId()),tenEntryCollection.get(j));
							}
						}
					}
				}
				//小微合同，首次投放即起租，同时计算收入分布
				if(paymentInfo.isFirstPutPayment()&&paymentInfo.isIsXW()){
					fun(paymentInfo.getNumber(),tenantContractCollection.get(0),ctx);
				}
				for (int i = 0; i < list.size(); i++) {
					PutPaymentEntryInfo entryInfo = list.get(i);
					collection.remove(entryInfo);
					collection.addObject(0, entryInfo);
				}
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","该笔投放合同编号为空"));
			}
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("","投放保存失败，失败原因："+e));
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
	
	//创建一条新线程去执行收入分布测算
	public void fun(final String billNumber,final TenantContractInfo info,final Context ctx) throws Exception {
		
		executor.submit(new Runnable(){
			public void run() {
			
					//IncomeDisUtil.incomeCount(info,ctx);
					//IncomeDisUtilNew util=new IncomeDisUtilNew(ctx,info);	
				    //util.incomeCount();
				    IncomeDisUtilEx util=new IncomeDisUtilEx(ctx);
				    TenantContractCollection contracts=new TenantContractCollection();
				    contracts.add(info);
				    util.addData("首次投放"+billNumber, contracts);
				    String rs=util.doIncomeDisAndCreateLog();
				    if(!rs.equals("")){
				    	throw new RuntimeException(rs);
				    }

			}
		});
	}
	
	//弃用       首次投放保存反写合同资金计划逻辑
/*	@Override
	protected IObjectPK _save(Context ctx, IObjectValue model)
	throws BOSException, EASBizException {
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
			BigDecimal sumAmount = new BigDecimal(0.00);
			PutPaymentInfo paymentInfo = (PutPaymentInfo) model;
			if(paymentInfo.getBizNumber()!=null){
				//通过合同编号获取合同数据
				TenantContractCollection tenantContractCollection = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,tenant.* ,AssEntrys.* where number = '"+paymentInfo.getBizNumber().getNumber()+"' and isLast = 1");
				if(!(tenantContractCollection.size()>0)){
					throw new EASBizException(new NumericExceptionSubItem("","该笔投放未找到对应合同"));
				}
				paymentInfo.setCompany(tenantContractCollection.get(0).getCompany());
				if(tenantContractCollection.get(0).getTenant()!=null){
					String tenNumber = tenantContractCollection.get(0).getTenant().getNumber() == null?"":tenantContractCollection.get(0).getTenant().getNumber();
					SupplierCollection supplierCollection = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where number = '"+tenNumber+"'");
					if(supplierCollection.size()>0){
						paymentInfo.setTenant(supplierCollection.get(0));
					}
				}
				//Map<BOSUuid, BigDecimal> mapSupplier = new HashMap<BOSUuid, BigDecimal>();
				PutPaymentEntryCollection controller = paymentInfo.getEntrys();
				for (int i = 0; i < controller.size(); i++) {
					controller.get(i).setBankDate(paymentInfo.getBizDate());
					controller.get(i).setStartDate(tenantContractCollection.get(0).getStartDate());
					controller.get(i).setExportDate(tenantContractCollection.get(0).getExportDate());
					if(CheckValue.getValueIsNull(controller.get(i).getAmount())){
						throw new EASBizException(new NumericExceptionSubItem("","该笔投放记录中金额为空"));
					}
					if(CheckValue.getValueIsNull(controller.get(i).getPlanId())){
						throw new EASBizException(new NumericExceptionSubItem("","该笔投放记录中eleasing计划ID为空"));
					}
					if(CheckValue.getValueIsNull(controller.get(i).getPayType())){
						throw new EASBizException(new NumericExceptionSubItem("","该笔投放记录中结算方式为空"));
					}
					if(CheckValue.getValueIsNull(controller.get(i).getCostType())){
						throw new EASBizException(new NumericExceptionSubItem("","该笔投放记录中款项类型为空"));
					}
					ReceiptManagementInfo receiptInfo = new ReceiptManagementInfo();
					if(controller.get(i).getPayType().getNumber().equals("JSFS_5")){
						String number = getEBankNumber("SLCCR-00000046", receiptInfo,ctx);
						String bankDate = simpleDateFormat.format(controller.get(i).getBankDate());
						String[] numbers = number.split("-");
						for (int j = 0; j < numbers.length; j++) {
							if(j==0){
								number = "ZK"+bankDate;
							}else{
								number = number + numbers[j];
							}
						}
						controller.get(i).setEBankNumber(number);
						receiptInfo.put("putPayment", true);
						receiptInfo.setNumber(number);//表头编码
						ReceiptManagementEntryCollection entryController = receiptInfo.getEntrys();
						ReceiptManagementEntryInfo entryInfo = new ReceiptManagementEntryInfo();
						entryInfo.setBankDate(paymentInfo.getBizDate());//银行日期
						entryInfo.setRevObject(controller.get(i).getSupplier());//收付对象
						entryInfo.setEBankNumber(number);//网银编码
						entryInfo.setReceiptAmount(controller.get(i).getAmount());//收款金额
						entryInfo.setBankAccountName(controller.get(i).getBankAccount());//银行账号
						entryInfo.setCostType(controller.get(i).getCostType());//款项类型 
						entryInfo.setBizNumber(paymentInfo.getBizNumber());//业务合同编号
						entryInfo.setClaimAmount(controller.get(i).getAmount());//认领金额
						entryInfo.setSourceSys(controller.get(i).getSourceSys());//来源系统
						entryInfo.setPayFund(controller.get(i).getPayType());//结算方式
						entryInfo.setStartDate(controller.get(i).getStartDate());//起租日
						entryInfo.setNoToVoucher(true);//是否需要生成凭证
						entryController.add(entryInfo);
						ReceiptManagementFactory.getLocalInstance(ctx).addnew(receiptInfo);
						if(controller.get(i).getAmount().compareTo(BigDecimal.ZERO)==1){	
							sumAmount = sumAmount.add(controller.get(i).getAmount());
							//按照收付对象进行合并，坐扣时区分坐扣的是那一笔设备款（坐扣）
							if(mapSupplier.containsKey(controller.get(i).getSupplier().getId())){
						BigDecimal decimal = mapSupplier.get(controller.get(i).getSupplier().getId());
						mapSupplier.put(controller.get(i).getSupplier().getId(), decimal.add(controller.get(i).getAmount()));
					}else{
						mapSupplier.put(controller.get(i).getSupplier().getId(),controller.get(i).getAmount());
					}
						}else{
					sumAmount = sumAmount.add(controller.get(i).getAmount());
					//按照收付对象进行合并，坐扣时区分坐扣的是那一笔设备款（坐扣）
					if(mapSupplier.containsKey(controller.get(i).getSupplier().getId())){
						BigDecimal decimal = mapSupplier.get(controller.get(i).getSupplier().getId());
						mapSupplier.put(controller.get(i).getSupplier().getId(), decimal.add(controller.get(i).getAmount()));
					}else{
						mapSupplier.put(controller.get(i).getSupplier().getId(),controller.get(i).getAmount());
					}
				}
					}else{
						PaymentManagementInfo paymentManageInfo = new PaymentManagementInfo();
						PaymentManagementEntryCollection entryCollection = paymentManageInfo.getEntrys();
						PaymentManagementEntryInfo entryInfo = new PaymentManagementEntryInfo();
						String number = getEBankNumber("SLCCR-00000048", paymentManageInfo,ctx);
						String bankDate = simpleDateFormat.format(controller.get(i).getBankDate());
						String[] numbers = number.split("-");
						for (int j = 0; j < numbers.length; j++) {
							if(j==0){
								number = "ZK"+bankDate;
							}else{
								number = number + numbers[j];
							}
						}
						controller.get(i).setEBankNumber(number);
						paymentManageInfo.put("putPayment", true);
						paymentManageInfo.setNumber(number);//网银编码
						entryInfo.setCostType(controller.get(i).getCostType());//款项类型
						entryInfo.setPayFund(controller.get(i).getPayType());//付款类型
						entryInfo.setBizNumber(paymentInfo.getBizNumber());//业务合同编号
						entryInfo.setEBankNumber(number);//网银编码
						entryInfo.setBankDate(paymentInfo.getBizDate());//银行日期
						entryInfo.setPayAmount(controller.get(i).getAmount());//收付金额
						entryInfo.setBankAccountName(controller.get(i).getBankAccount());//银行账户
						entryInfo.setSourceSys(controller.get(i).getSourceSys());//来源系统
						entryInfo.setStartDate(controller.get(i).getStartDate());//起租日
						entryInfo.setRevObject(controller.get(i).getSupplier());//收付对象
						entryInfo.setNoToVoucher(true);//不需要生成预制证
						entryCollection.add(entryInfo);
						PaymentManagementFactory.getLocalInstance(ctx).addnew(paymentManageInfo);
					}
				}
				//本次核销总金额
				paymentInfo.setTotalAmout(sumAmount);
				for (int i = 0; i<controller.size();i++) {
					BigDecimal amount = BigDecimal.ZERO;
					if(controller.get(i).getAmount()!=null){	
						amount =  controller.get(i).getAmount();
					}
					if(controller.get(i).getPlanId()!=null){
						//获取对应合同的收付情况分录（通过ele计划ID进行获取，线上投放）
						TenantContractAssEntryCollection assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select *,costType.* where parent = '"+tenantContractCollection.get(0).getId()+"' and eleasingId = '"+controller.get(i).getPlanId()+"'");
						if(assEntryCollection.size()>0){
							for (int j = 0; j < assEntryCollection.size(); j++) {
								BigDecimal cancelAmountOld = BigDecimal.ZERO;
								assEntryCollection.get(j).setEbankNumber(controller.get(i).getEBankNumber());
								if(assEntryCollection.get(j).getCancelAmount()!=null){
									//收付情况中的原已核销金额
									cancelAmountOld = assEntryCollection.get(j).getCancelAmount();
								}
								//若果款项类型为设备款则 
								//BigDecimal decimal = BigDecimal.ZERO;
								if(assEntryCollection.get(j).getCostType().getNumber().equals("KXLX_4")){
									if(mapSupplier.containsKey(assEntryCollection.get(j).getRevObject().getId())){
									decimal = mapSupplier.get(assEntryCollection.get(j).getRevObject().getId()).add(amount);
								}else{
									decimal = amount;
								}
									assEntryCollection.get(j).setCancelAmount(cancelAmountOld.add(amount));
								}else{
									assEntryCollection.get(j).setCancelAmount(cancelAmountOld.add(amount));
								}
								//收付情况中原来的未核销金额
								BigDecimal noCancelAmountOld = BigDecimal.ZERO;
								if(assEntryCollection.get(j).getNotCancelAmount()!=null){
									noCancelAmountOld = assEntryCollection.get(j).getNotCancelAmount();
								}
								if(assEntryCollection.get(j).getCostType().getNumber().equals("KXLX_4")){
									//新的未核销金额 = 原未核销金额 - 本次核销金额
									assEntryCollection.get(j).setNotCancelAmount(noCancelAmountOld.subtract(sumAmount));
								}else{
									assEntryCollection.get(j).setNotCancelAmount(noCancelAmountOld.subtract(amount));
								}
								TenantContractAssEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(assEntryCollection.get(j).getId()),assEntryCollection.get(j));
							}
						}
					}else if(map.getKey()!=null){
					//获取对应合同的收付情况分录（通过EAS资金计划ID获取，线下投放）
					TenantContractAssEntryCollection assEntryCollection = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection("select * where parent = '"+tenantContractCollection.get(0).getId()+"' and id = '"+map.getKey()+"'");
					for (int j = 0; j < assEntryCollection.size(); j++) {
						BigDecimal cancelAmountOld = BigDecimal.ZERO;
						if(assEntryCollection.get(j).getCancelAmount()!=null){
							//收付情况中的原已核销金额
							cancelAmountOld = assEntryCollection.get(j).getCancelAmount();
						}
						assEntryCollection.get(j).setCancelAmount(cancelAmountOld.add(sumAmount));
						//收付情况中原来的未核销金额
						BigDecimal noCancelAmountOld = BigDecimal.ZERO;
						if(assEntryCollection.get(j)!=null){
							noCancelAmountOld = assEntryCollection.get(j).getNotCancelAmount();
						}
						//新的未核销金额 = 原未核销金额 - 本次核销金额
						assEntryCollection.get(j).setNotCancelAmount(noCancelAmountOld.subtract(sumAmount));
						TenantContractAssEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(assEntryCollection.get(j).getId()),assEntryCollection.get(j));
					}
				}
				}
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","该笔投放合同编号为空"));
			}
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("","投放单保存失败，失败原因："+e));
		}
		return super._save(ctx, model);
	}*/
}