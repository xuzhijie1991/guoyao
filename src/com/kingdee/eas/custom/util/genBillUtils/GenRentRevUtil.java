package com.kingdee.eas.custom.util.genBillUtils;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundFactory;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;

public class GenRentRevUtil extends GenBillBaseUtil {
           
	public static void genBill(Context ctx,EleasingFacadeParm p,String key,List<Map<String, String>> list,HashMap<String,String> errorLineMap)throws BaseDataNoFoundException,Exception{
		int finishCount=0;
		BusinessScenariosEnum type=BusinessScenariosEnum.rentRev;
		boolean isSuccess=false;
		String reason="";
		String errorType="正常";
		
		String billType="租金核销未定单据";
		//2020-02-19 租金核销需要考虑或有租金的情况
		// 判定网银编码是否在预收单明细里存在，存在则说明是预收核销，生成负数预收单，网银编码取第一条即可
		boolean needSaveAdvance = false;
		AdvanceManagementInfo ai = new AdvanceManagementInfo();
		ai.setId(BOSUuid.create(ai.getBOSType()));
		ReceiptManagementInfo ri = new ReceiptManagementInfo();
		ri.setId(BOSUuid.create(ri.getBOSType()));
		Boolean isRed = null;
		ReceiptManagementEntryInfo pri = null;// 红冲情况补的收款行
		for (int i = 0; i < list.size(); i++) {
			System.out.println("第"+(i+1)+"条明细");
			boolean needSaveRent = false;
			Map<String, String> entryMap = list.get(i);
			ReceiptManagementEntryInfo rei = new ReceiptManagementEntryInfo();
			rei.setId(BOSUuid.create(rei.getBOSType()));
			AdvanceManagementEntryInfo aei = new AdvanceManagementEntryInfo();
			aei.setId(BOSUuid.create(aei.getBOSType()));
			String revId = "未获取ID";
			boolean needSavePunish = false;
			try {
				// 获取数据
				revId = format(ctx, entryMap, "revId");
				String invalid = format(ctx, entryMap, "invalid");
				if (invalid.equals("1")) {
					finishCount++;
					continue;
				}
				// 文本
				String planId = format(ctx, entryMap, "planId");
				String preId = format(ctx, entryMap, "preId", 0, false,null);
				String issue = format(ctx, entryMap, "issue");
				String isRedStr = format(ctx, entryMap, "isRed");
				Boolean rowIsRed = isRedStr.equals("1");
				if (isRed == null) {
					isRed = rowIsRed;
				} else {
					if (isRed ^ rowIsRed) {
						throw new Exception("租金核销与红冲不能在同一次调用中处理，请检查");
					} else {
						// 没问题
					}
				}
				String relativeRevId = format(ctx, entryMap,"relativeRevId", 0, rowIsRed, null);
				ReceiptManagementEntryInfo redSourceEntry = null;
				AdvanceManagementEntryInfo redAdvanceEntry = null;
				boolean bs = false;
				boolean ps = false;
				// 做重复校验以及红冲是否存在原单校验
				int s = ReceiptManagementEntryFactory.getLocalInstance(ctx).getReceiptManagementEntryCollection("where revId='" + revId + "'").size();
				// SLC
				int pre = AdvanceManagementEntryFactory
					.getLocalInstance(ctx)
					.getAdvanceManagementEntryCollection("where revId='" + revId + "'").size();
				if (s > 0) {
					throw new Exception("租金收款ID:" + revId+ "已存在，请勿重复传入");
				}
				if (pre > 0) {
					throw new Exception("资金收款ID:" + revId+ "已存在，请勿重复传入");
				}
				if (isRed) {
					// SLC 红冲 ，有收款单或有预收
					if (relativeRevId != null&& !relativeRevId.equals("")) {
						ReceiptManagementEntryCollection rec = ReceiptManagementEntryFactory
							.getLocalInstance(ctx)
							.getReceiptManagementEntryCollection(
								"select *,payFund.*,bankAccountName.*,bankAccountName.company.* where revId='"
								+ relativeRevId + "'");
						AdvanceManagementEntryCollection adv = AdvanceManagementEntryFactory
							.getLocalInstance(ctx)
							.getAdvanceManagementEntryCollection(
								"select *,bankAccountName.*,bankAccountName.company.* where revId='"
								+ relativeRevId + "'");
						if (rec.size() != 1 && adv.size() == 0) {// SLC
							// 收款
							throw new Exception("租金红冲单据，"
									+ (rec.size() == 0 ? "不存在" : "")
									+ "revId为" + relativeRevId + "的收款单"
									+ (rec.size() == 0 ? "" : "不唯一"));
						} else if (rec.size() == 1) {
							redSourceEntry = rec.get(0);
							bs = true;
						}
						if (adv.size() != 1 && rec.size() == 0) {// SLC
							// 预收
							throw new Exception("租金红冲单据，"
									+ (adv.size() == 0 ? "不存在" : "")
									+ "revId为" + relativeRevId + "的收款单"
									+ (adv.size() == 0 ? "" : "不唯一"));
						} else if (adv.size() == 1) {
							redAdvanceEntry = adv.get(0);
							ps = true;
						}
					} else {
						throw new Exception("租金红冲单据，relativeRevId不能为空");
					}
				}
				String bankCash = format(ctx, entryMap, "bankCash", 0,false, null);// 网银编码，租金核销中必填，很重要
				if (bankCash == null || bankCash.equals("")) {
					bankCash = EleasingFacadeUtil.genENumber(ctx); // 没有就自己生成一个
				}
				// if(isRed){
				// needSaveAdvance=false;
				// billType="租金红冲预收单";
				// }
				if (isRed && bs && !ps) {
					needSaveAdvance = false;
					billType = "租金红冲预收单";
					// billType="资金红冲";
				} else if (isRed && ps && !bs) {
					needSaveAdvance = true;
					billType = "预收租金红冲";
				} else {
					AdvanceManagementEntryCollection aec = AdvanceManagementEntryFactory
						.getLocalInstance(ctx)
						.getAdvanceManagementEntryCollection(
							"where eBankNumber='" + bankCash
							+ "'");
					if (aec.size() > 0) {
						needSaveAdvance = true;
						billType = "预收租金核销单";
					} else {
						needSaveAdvance = false;
						billType = "租金核销收款单";
					}
				}
//				String sourceSys = format(ctx, entryMap, "sourceSys");
				String sourceSys = p.getBizSysNo();
				// 数值
				BigDecimal revRent = new BigDecimal(format(ctx,entryMap, "revRent", 1, true, "0"));
				BigDecimal revPrincipal = new BigDecimal(format(ctx,entryMap, "revPrincipal", 1, true, "0"));
				BigDecimal revInterest = new BigDecimal(format(ctx,entryMap, "revInterest", 1, true, "0"));
				BigDecimal revPunish = new BigDecimal(format(ctx,entryMap, "revPunish", 1, false, "0"));
				BigDecimal totalAmount = new BigDecimal(format(ctx,entryMap, "totalAmount", 1, true, "0"));
				// 日期
				Date revDate = p.getRevDate();
				String revDateStr = format(ctx, entryMap, "revDate");
				try {
					revDate = new SimpleDateFormat("yyyy-MM-dd").parse(revDateStr);
				} catch (Exception e) {
					throw new Exception("网银日期格式有误：" + revDateStr);
				}
				// 基础资料
				String revBank = format(ctx, entryMap, "revBank");
				String revAccount = format(ctx, entryMap, "revAccount");
				String revAccountNumber = format(ctx, entryMap,"revAccountNumber");
				String payFund = format(ctx, entryMap, "payFund");
				// 付款类型
				PayFundInfo pi = null;
				if (isRed) {
					// if(bs && !ps){
					// pi =redSourceEntry.getPayFund();
					// }
					try {
						pi = PayFundFactory.getLocalInstance(ctx).getPayFundInfo("where number='JSFS_6'");
					} catch (Exception e) {
						throw new Exception("找不到红冲的付款方式");
					}
				} else {
					pi =  EleasingFacadeUtil.getPayFund(ctx, payFund);
				}
				// 银行科目
				BankAccountInfo myBankInfo = null;
				if (isRed && bs && !ps) {
					myBankInfo = redSourceEntry.getBankAccountName();
				} else if (isRed && ps && !bs) {
					myBankInfo = redAdvanceEntry.getBankAccountName();
				} else {
					myBankInfo =  EleasingFacadeUtil.getMyBankInfo(ctx, revBank,revAccount, revAccountNumber, payFund, true);
				}
				String myBank = myBankInfo.getBankSimpleName();
				String companyNumber = myBankInfo.getCompany().getNumber();
				CtrlUnitInfo cu = checkCU(ctx, companyNumber);
				// 租赁合同
				String contractNumber = format(ctx, entryMap,"contractNumber");
				p.addContractNoToMap(contractNumber);
				Date startDate = null;
				Date exportDate = null;
				TenantContractInfo ti = null;
				TenantContractCollection tc = TenantContractFactory
					.getLocalInstance(ctx)
					.getTenantContractCollection(
						"select *,company.* where isLast=1 and  number='"
						+ contractNumber + "'");
				if (tc.size() > 0) {
					// companyNumber=tc.get(0).getNumber();
					exportDate = tc.get(0).getExportDate();
					startDate = tc.get(0).getStartDate();
					ti = tc.get(0);
				} else {
					//2020-02-13 可能合同不存在，放行，但是要记录
					if(!errorLineMap.containsKey(revId)){
						errorLineMap.put(revId,contractNumber);
					}
					continue;
					//throw new Exception("找不到编号为" + contractNumber+ "的租赁合同");
				}
				// 款项类型：限定租金
				CostTypeInfo ci = null;
				CostTypeInfo ci2 = null;
				CostTypeInfo ci3 = null;
				CostTypeCollection cc = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number='KXLX_13'");
				if (cc.size() > 0) {
					ci = cc.get(0);
				} else {
					throw new Exception("找不到租金的费用类型");
				}
				// 判断是否要保存租金
				if (revRent != null&& revRent.compareTo(BigDecimal.ZERO) != 0) {
					needSaveRent = true;
				}
				// 罚息，待定
				if (revPunish.compareTo(BigDecimal.ZERO) != 0) {
					needSavePunish = true;
					cc = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number='KXLX_14'");
					if (cc.size() > 0) {
						ci2 = cc.get(0);
					} else {
						throw new Exception("找不到罚息的费用类型");
					}
				}
				// 2020 02 19 或有租金
				if(entryMap.containsKey("contingent")){
					String contingent=format(ctx, entryMap,"contingent");
					if (contingent.equals("1")) {
						cc = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number='KXLX_17'");
						if (cc.size() > 0) {
							ci3 = cc.get(0);
						} else {
							throw new Exception("找不到或有租金的费用类型");
						}
					}
				}
				SupplierInfo revObj = null;
				String revObjectName = format(ctx, entryMap,"revObjectName");
				SupplierCollection sc = SupplierFactory.getLocalInstance(ctx).getSupplierCollection("where name='" + revObjectName + "'");
				if (sc.size() <= 0) {
					MyLogUtil.write("租金核销明细第"+(i+1)+"条准备同步供应商",p.getLogEntityId());
					SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx,null, revObjectName, 1, false,p.getLogEntityId());
					EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
					revObj = si;
					// throw new Exception("无法识别的收付对象ID："+revObjectId);
				} else {
					revObj = sc.get(0);
				}
				if(i==14){
				System.out.println("封装单据类型判断，注意，后面会出错");
				
				}
				if (needSaveAdvance) { // 封装预收单
					// 封装表头字段，以第一行为准
					if (ai.getEntrys().size() == 0) {
						ai.setCU(cu);
						ai.setBusinessScenarios(type);
						ai.setNumber(bankCash);
					}
					// 开始封装分录
					aei.setCostType(ci);
					aei.setReceDate(p.getRevDate());

					aei.setIssue(issue);
					aei.setBankDate(revDate);
					aei.setEBankNumber(bankCash);
					aei.setAmount(revRent.multiply(new BigDecimal(-1)));
					aei.setAdvanceAmount(revRent);
					aei.setCashAmount(totalAmount);
					aei.setBankAccount(myBank);
					aei.setBankAccountName(myBankInfo);
					aei.setExportDate(exportDate);
					aei.setStartDate(startDate);
					aei.setSupplier(revObj);
					aei.setRevId(revId);
					aei.setRentPlanId(planId);
					// aei.setIsRed(isRed.equals("1"));
					aei.setSourceSys(sourceSys);
					aei.setVerPeriod(getNowPeriod(ctx, companyNumber));
					if (needSavePunish) {
						AdvanceManagementEntryInfo paei = (AdvanceManagementEntryInfo) aei.clone();
						paei.setId(BOSUuid.create(paei.getBOSType()));
						paei.setParent(ai);  //在clone前给parent赋值会导致数据量大的时候内存溢出
						paei.setBizNumber(ti);
						paei.setCostType(ci2);
						paei.setAmount(revPunish.multiply(new BigDecimal(-1)));
						paei.setAdvanceAmount(revPunish);
						ai.getEntrys().add(paei);
					}
					if (needSaveRent) {
						aei.setParent(ai);
						aei.setBizNumber(ti);
						ai.getEntrys().add(aei);
					}
					finishCount++;
				} else {// 封装收款单
					// 封装表头字段，以第一行为准
					if (ri.getEntrys().size() == 0) {
						ri.setCU(cu);
						ri.setBusinessScenarios(type);
						ri.setNumber(bankCash);
					}
					// 开始封装分录
					rei.setCostType(ci);
					//2020 02 19 或有租金
					if(ci3!=null){
						rei.setCostType(ci3);
					}
					rei.setReceDate(p.getRevDate());
				
					
					rei.setIssue(issue);
					rei.setPayFund(pi);
					rei.setBankDate(revDate);
					rei.setEBankNumber(bankCash);
					rei.setClaimAmount(revRent);
					rei.setBankAccount(myBank);
					rei.setBankAccountName(myBankInfo);
					rei.setExportDate(exportDate);
					rei.setStartDate(startDate);
					rei.setReceiptAmount(totalAmount);
					rei.setENoClaimAmount(totalAmount.subtract(revRent));
					rei.setRevObject(revObj);
					rei.setRevId(revId);
					rei.setRentPlanId(planId);
					rei.setIsRed(isRed.equals("1"));
					// rei.setpreId(preId);
					rei.setRelativeRevId(relativeRevId);
					rei.setSourceSys(sourceSys);
					rei.setRevPrincipal(revPrincipal);
					rei.setRevInterest(revInterest);
					rei.setRevPunish(revPunish);
					rei.setVerPeriod(getNowPeriod(ctx, companyNumber));
					if (needSavePunish) {
						ReceiptManagementEntryInfo prei = (ReceiptManagementEntryInfo) rei.clone();
						prei.setBizNumber(ti);
						prei.setParent(ri);//在clone前给parent赋值会导致数据量大的时候内存溢出
						prei.setId(BOSUuid.create(prei.getBOSType()));
						prei.setCostType(ci2);
						prei.setClaimAmount(revPunish);
						ri.getEntrys().add(prei);
					}

					if (needSaveRent) {
						rei.setBizNumber(ti);
						rei.setParent(ri);
						ri.getEntrys().add(rei);
					}
					finishCount++;
				}
				// SLC 非预收红冲，需要新增收款单
				if (!ps && bs) {
					if (isRed && pri == null) {
						// 封装红冲预收行 //暂时先取第一行的数据
						pri = new ReceiptManagementEntryInfo();
						pri.setId(BOSUuid.create(pri.getBOSType()));
						pri.setCostType(ci);
						pri.setBizNumber(ti);
						pri.setPayFund(pi);
						pri.setBankDate(revDate);
						pri.setEBankNumber(bankCash);
						pri.setClaimAmount(revRent == null ? BigDecimal.ZERO: revRent);
						pri.setBankAccount(myBank);
						pri.setBankAccountName(myBankInfo);
						pri.setReceiptAmount(totalAmount);
						pri.setRevObject(revObj);
						pri.setSourceSys(sourceSys);
						pri.setVerPeriod(getNowPeriod(ctx,companyNumber));
					} else if (pri != null) {
						pri.setClaimAmount(revRent.add(pri.getClaimAmount()));
					}
				}
			} catch (Exception e) {
				errorType = "接口异常";
				String errorReason="封装租金核销单据失败，第" + (finishCount + 1)+ "行明细：" + e.getMessage();
				if (e instanceof BaseDataNoFoundException) {
					errorType = "对照信息缺失";
					throw new  BaseDataNoFoundException(errorReason); 
				}else{
					throw new Exception(errorReason);
				}
			}
		}// 循环结束
		MyLogUtil.write("单据封装完成，准备保存",p.getLogEntityId());
		
		//2024-10-11 允许两种单子同时需要保存的情况
		// 开始保存单据，两种
		//if (ai.getEntrys().size() * ri.getEntrys().size() != 0) {
		//	isSuccess = false;
		//	errorType = "接口异常";
	//		reason = "预收单和收款单均需要保存，错误";
		//} else {
		   try{
			if (ri.getEntrys().size() > 0) {
				try {
					if (!isRed) { // 非红冲处理
						ReceiptManagementCollection rc = ReceiptManagementFactory
							.getLocalInstance(ctx)
							.getReceiptManagementCollection(
								"where number='"
								+ ri.getNumber() + "'");
						if (rc.size() == 0 || ri.getNumber() == null|| ri.getNumber().equals("")) {
							ri.getEntrys().sort("costType");
							MyLogUtil.write("保存收款管理单，ID为"+ri.getId(),p.getLogEntityId());
							ReceiptManagementFactory.getLocalInstance(ctx).save(ri);
						} else {
							ReceiptManagementInfo ori = rc.get(0);
							ori.getEntrys().addCollection(ri.getEntrys());
							ori.getEntrys().sort("costType");
							MyLogUtil.write("保存收款管理单，ID为"+ori.getId(),p.getLogEntityId());
							ReceiptManagementFactory.getLocalInstance(ctx).save(ori);
						}
						isSuccess = true;
						reason = "生成租金核销单据成功";
					} else { // 红冲处理
						ReceiptManagementCollection rc = ReceiptManagementFactory
							.getLocalInstance(ctx)
							.getReceiptManagementCollection(
								"select *,entrys.*,entrys.payFund.* where number='"
								+ ri.getNumber() + "'");
						if (rc.size() <= 0) {
							throw new Exception("红冲单据，找不到网银编码为"+ ri.getNumber() + "的收款单");
						} else {
							ReceiptManagementInfo ori = rc.get(0);
							BigDecimal totalAmount = ori.getEntrys().size() == 0 ? BigDecimal.ZERO: ori.getEntrys().get(0).getReceiptAmount();
							ori.getEntrys().addCollection(ri.getEntrys());
							for (int i = 0; i < ori.getEntrys().size(); i++) {
								if (!ori.getEntrys().get(i).getPayFund().getNumber().equals("JSFS_6")) {
									totalAmount = totalAmount.subtract(ori.getEntrys().get(i)
											.getClaimAmount() == null ? BigDecimal.ZERO
													: ori
													.getEntrys()
													.get(i)
													.getClaimAmount());
								}
							}
							if (totalAmount.compareTo(BigDecimal.ZERO) < 0) {
								throw new Exception("红冲单据，红冲认领至预收金额"+ totalAmount + "必须大于零");
							}
							CostTypeInfo ci = null;
							CostTypeCollection cc = CostTypeFactory
								.getLocalInstance(ctx)
								.getCostTypeCollection(
									"where number='KXLX_15'");
							if (cc.size() > 0) {
								ci = cc.get(0);
							} else {
								throw new Exception("找不到预收的费用类型");
							}
							pri.setClaimAmount(totalAmount);
							pri.setParent(ori);
							pri.setReceDate(p.getRevDate());
							pri.setCostType(ci);
							if (totalAmount.compareTo(BigDecimal.ZERO) > 0) {
								ori.getEntrys().add(pri);
							}
							ori.getEntrys().sort("costType");
							MyLogUtil.write("保存收款管理单，ID为"+ori.getId(),p.getLogEntityId());
							ReceiptManagementFactory.getLocalInstance(ctx).save(ori);
						}
						isSuccess = true;
						reason = "生成租金红冲单据成功";
					}
				} catch (Exception e) {
					throw new Exception("生成租金核销单据失败" + e.getMessage());
				}
			} 
			if (ai.getEntrys().size() > 0) { // 预收认领租金处理
				try {
					// AdvanceManagementCollection ac =
					// AdvanceManagementFactory.getLocalInstance(ctx).
					// getAdvanceManagementCollection
					// ("where number='"+ai.getNumber()+"'");
					//if(ac.size()==0||ai.getNumber()==null||ai.getNumber
					// ().equals("")){
					// ai.getEntrys().sort("costType");
					//AdvanceManagementFactory.getLocalInstance(ctx).save
					// (ai);
					// }
					// else{
					// AdvanceManagementInfo oai= ac.get(0);
					// oai.getEntrys().addCollection(ai.getEntrys());
					// oai.getEntrys().sort("costType");
					//AdvanceManagementFactory.getLocalInstance(ctx).save
					// (oai);
					// }
					// SLC 直接新增预售单.单分录
					AdvanceManagementInfo ac = new AdvanceManagementInfo();
					ac.getEntrys().addCollection(ai.getEntrys());
					ac.getEntrys().sort("costType");
					MyLogUtil.write("保存预收管理单，ID为"+ac.getId(),p.getLogEntityId());
					AdvanceManagementFactory.getLocalInstance(ctx).save(ac);
					isSuccess = true;
					reason = "生成预收租金核销单据成功";
				} catch (Exception e) {
					throw new Exception("生成预收租金核销单据失败" + e.getMessage());
				}			
				
			    }			
			    if(ai.getEntrys().size()==0&& ri.getEntrys().size() == 0){
					isSuccess = true;
					reason = "没有需要保存的租金核销单据";
				}
			}catch(Exception e){
				isSuccess = false;
				errorType = "接口异常";
				reason=e.getMessage();
			}
				

	//	}
		
		
 	   if(p.getMainLogId()==null){
		   p.setIsSuccess(isSuccess);  
		   p.setIsPartSuccess(isSuccess);
	   }
	   else{
		  p.setIsPartSuccess(isSuccess);
	   }
	   p.setErrorType(errorType);
	   p.setReason(reason);
	   p.setBillType(billType);
	}
	
	    
}
