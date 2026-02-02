package com.kingdee.eas.custom.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.bills.PreVerifyCollection;
import com.kingdee.eas.custom.bills.PreVerifyEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyEntryFactory;
import com.kingdee.eas.custom.bills.PreVerifyEntryInfo;
import com.kingdee.eas.custom.bills.PreVerifyFactory;
import com.kingdee.eas.custom.bills.PreVerifyInfo;
import com.kingdee.eas.custom.bills.PreVerifyRedEntryFactory;
import com.kingdee.eas.custom.bills.PreVerifyRedEntryInfo;
import com.kingdee.eas.custom.bills.PreVerifyRedFactory;
import com.kingdee.eas.custom.bills.PreVerifyRedInfo;
import com.kingdee.eas.custom.bills.RevVerifyCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyEntryInfo;
import com.kingdee.eas.custom.bills.RevVerifyFactory;
import com.kingdee.eas.custom.bills.RevVerifyInfo;
import com.kingdee.eas.custom.bills.RevVerifyRedEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyRedEntryInfo;
import com.kingdee.eas.custom.bills.RevVerifyRedFactory;
import com.kingdee.eas.custom.bills.RevVerifyRedInfo;
import com.kingdee.eas.custom.businessbills.BusinessScenariosEnum;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;
import com.kingdee.eas.util.app.ContextUtil;

public class GenVoucherBillUtil {

	
	private  static String format(Context ctx, Map _map, String _key, int _type,
			boolean _isRequire, String _defaultValue) throws Exception {
        return EleasingFacadeUtil.format(ctx, _map, _key, _type, _isRequire, _defaultValue);
	}

	// 重载，默认必填文本类，无传入默认值
	private  static String format(Context ctx, Map _map, String _key) throws Exception {
		return EleasingFacadeUtil.format(ctx, _map, _key, 0, true, null);
	}
	
	public static void genBillByList(Context ctx,
			BusinessScenariosEnum type, String key,
			List<Map<String, String>> list,EleasingFacadeParm p) throws BaseDataNoFoundException,
			Exception {
		
		
		int finishCount = 0;
		ArrayList<Map<String, String>> result = new ArrayList<Map<String, String>>();
		String isSuccess = "0";
		String errorType = "正常";
		String billType = "未定单据";
		String reason = "未执行";
		Boolean isRed = null;
		Boolean isPre = null;

		// 先预取几个特定款项类型

		CostTypeInfo cRent = null;
		CostTypeInfo cPunish = null;
		CostTypeInfo cPre = null;
		CostTypeInfo cRefund = null;
		CostTypeInfo cContingent = null;
		// 款项类型：租金
		CostTypeCollection cc = CostTypeFactory.getLocalInstance(ctx)
				.getCostTypeCollection("where number='KXLX_13'");
		if (cc.size() > 0) {
			cRent = cc.get(0);
		} else {
			throw new Exception("找不到租金的费用类型");
		}
		// 款项类型：罚息
		cc = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection(
				"where number='KXLX_14'");
		if (cc.size() > 0) {
			cPunish = cc.get(0);
		} else {
			throw new Exception("找不到罚息的费用类型");
		}
		// 款项类型：预收
		cc = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection(
				"where number='KXLX_15'");
		if (cc.size() > 0) {
			cPre = cc.get(0);
		} else {
			throw new Exception("找不到预收的费用类型");
		}
		// 款项类型：退款
		cc = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection(
				"where number='KXLX_16'");
		if (cc.size() > 0) {
			cRefund = cc.get(0);
		} else {
			throw new Exception("找不到退款的费用类型");
		}
		
		// 款项类型：或有租金
		cc = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection(
				"where number='KXLX_17'");
		if (cc.size() > 0) {
			cContingent = cc.get(0);
		} else {
			throw new Exception("找不到或有租金的费用类型");
		}

		// 租金核销，资金核销，网银预收，网银退还可能这里有凭证
		if (type.equals(BusinessScenariosEnum.rentRev)
				|| type.equals(BusinessScenariosEnum.fundRev))// 租金核销 资金核销
		{
			boolean isRent = false; // 租金收款与资金收款的区别
			if (type.equals(BusinessScenariosEnum.rentRev)) {
				isRent = true;
			} else {
				isRent = false;
			}

			// 先循环一遍判定是不是红冲
			for (int i = 0; i < list.size(); i++) {
				Map<String, String> entryMap = list.get(i);
				String invalid = format(ctx, entryMap, "invalid");
				if (invalid.equals("1")) {
					continue;
				}
				String isRedStr = format(ctx, entryMap, "isRed");
				Boolean rowIsRed = isRedStr.equals("1");
				if (isRed == null) {
					isRed = rowIsRed;
				} else {
					if (isRed ^ rowIsRed) {
						throw new Exception("核销与红冲不能在同一次调用中处理，请检查");
					} else {
						// 没问题
					}
				}
			}

			// 然后判断是预收还是收款
			if (!isRed) { // 非红冲，判断是否存在网银收款核销单，且已经核销完毕，如果核销完毕，为预收，否则收款
				RevVerifyCollection rc = RevVerifyFactory.getLocalInstance(ctx)
						.getRevVerifyCollection("where eNumber='" + key + "'");
				if (rc.size() > 0) {
					if ((rc.get(0).getReceiptAmount() == null ? BigDecimal.ZERO
							: rc.get(0).getReceiptAmount())
							.subtract(
									rc.get(0).getSumClaimAmount() == null ? BigDecimal.ZERO
											: rc.get(0).getSumClaimAmount())
							.compareTo(BigDecimal.ZERO) > 0) {
						isPre = false;
					} else {
						isPre = true;
					}
				} else {
					isPre = false;
				}

			} else { // 红冲，判断是否存在该网银的预收核销记录，如果存在则为预收核销红冲，否则为收款核销红冲
				PreVerifyCollection pc = PreVerifyFactory.getLocalInstance(ctx)
						.getPreVerifyCollection("where eNumber='" + key + "'");
				if (pc.size() > 0) {
					isPre = true;
				} else {
					isPre = false;
				}
			}

			int toSaveBillType = 0;
			String toSaveBillTypeStr = "未知单据";
			if (!isPre && !isRed) { // 收款核销
				toSaveBillType = 0;
				toSaveBillTypeStr = "收款核销";
			} else if (!isPre && isRed) // 收款核销红冲
			{
				toSaveBillType = 1;
				toSaveBillTypeStr = "收款核销红冲";
			} else if (isPre && !isRed) { // 预收核销
				toSaveBillType = 2;
				toSaveBillTypeStr = "预收核销";
			} else { // 预收核销红冲
				toSaveBillType = 3;
				toSaveBillTypeStr = "预收核销红冲";
			}

			RevVerifyInfo ri = null;
			RevVerifyRedInfo rri = null;
			PreVerifyInfo pi = null;
			PreVerifyRedInfo pri = null;

			// 预处理，按情况分类
			switch (toSaveBillType) {
			case 0:
				RevVerifyCollection rc = RevVerifyFactory.getLocalInstance(ctx)
						.getRevVerifyCollection("where eNumber='" + key + "'");
				if (rc.size() > 0) {
					ri = rc.get(0);
				} else {
					ri = new RevVerifyInfo();
					ri.setId(BOSUuid.create(ri.getBOSType()));
				}
				break;
			case 1:
				// 检查该网银是否已经有收款核销单
				RevVerifyInfo rip = null;
				RevVerifyCollection rpc = RevVerifyFactory
						.getLocalInstance(ctx).getRevVerifyCollection(
								"select *,entrys.* where eNumber='" + key + "'");
				if (rpc.size() > 0) {
					// 如果有，把未核销部分补上
					rip = rpc.get(0);

					BigDecimal saveAmount = (rip.getReceiptAmount() == null ? BigDecimal.ZERO
							: rip.getReceiptAmount()).subtract(rip
							.getSumClaimAmount() == null ? BigDecimal.ZERO
							: rip.getSumClaimAmount());
					if (saveAmount.compareTo(BigDecimal.ZERO) > 0) {
						RevVerifyEntryInfo rei = new RevVerifyEntryInfo();
						rei.setId(BOSUuid.create(rei.getBOSType()));
						rei.setClaimAmount(saveAmount);
						// 指定款项为预收
						rei.setCostTyoe(cPre);
						// Richard-2023-Start
						if(FactoringUtil.isEnableFactoring(ctx)) {
							if(rip != null && rip.getEntrys() != null && rip.getEntrys().size() > 0) {
								rei.setBizNumber(rip.getEntrys().get(0).getBizNumber());
								if(rip.getEntrys().get(0).getBizNumber() != null) {
									rei.setRevObject(rip.getEntrys().get(0).getRevObject());
								}
							}
						}
						// Richard-2023-End
						rip.getEntrys().add(rei);
						RevVerifyFactory.getLocalInstance(ctx).save(rip);
					}
				} else {
					// TODO 可能要封装一个
					// rip=new RevVerifyInfo();
				}
				rri = new RevVerifyRedInfo();
				rri.setId(BOSUuid.create(rri.getBOSType()));
				break;
			case 2:
				pi = new PreVerifyInfo();
				pi.setId(BOSUuid.create(pi.getBOSType()));
				break;
			case 3:
				pri = new PreVerifyRedInfo();
				pri.setId(BOSUuid.create(pri.getBOSType()));
				break;
			default:
				break;
			}

			// 开始循环遍历
			for (int i = 0; i < list.size(); i++) {

				Map<String, String> entryMap = list.get(i);

				// 解析开始
				String revId = "未获取ID";
				boolean needSavePunish = false;
				boolean needSaveRent = false;
				try {
					// 获取数据
					revId = format(ctx, entryMap, "revId");
					String relativeRevId = format(ctx, entryMap,
							"relativeRevId", 0, false, null);
					String invalid = format(ctx, entryMap, "invalid");
					if (invalid.equals("1")) {
						finishCount++;
						continue;
					}
					// 文本
					String planId = format(ctx, entryMap, "planId");
					String issue = null;
					//slc 2019.12.5
					BigDecimal revPrincipal = BigDecimal.ZERO;//实收本金
					BigDecimal revInterest = BigDecimal.ZERO;//实收利息
					if (isRent) {
						issue = format(ctx, entryMap, "issue");
						//slc 2019.12.5
						revPrincipal = new BigDecimal(format(ctx, entryMap,
								"revPrincipal", 1, true, "0"));
						revInterest = new BigDecimal(format(ctx, entryMap,
								"revInterest", 1, true, "0"));
					}
//					String sourceSys = format(ctx, entryMap, "sourceSys");
					String sourceSys = p.getBizSysNo();
					// 数值
					BigDecimal amount = BigDecimal.ZERO;
					if (isRent) {
						amount = new BigDecimal(format(ctx, entryMap,
								"revRent", 1, true, "0"));
					} else {
						amount = new BigDecimal(format(ctx, entryMap, "amount",
								1, true, "0"));
					}
					BigDecimal revPunish = new BigDecimal(format(ctx, entryMap,
							"revPunish", 1, false, "0"));
					BigDecimal totalAmount = new BigDecimal(format(ctx,
							entryMap, "totalAmount", 1, true, "0"));
					// 日期
					Date revDate = p.getRevDate();
					String revDateStr = format(ctx, entryMap, "revDate");
					// yzh:判断业务日期是否大于2019-09-01
					EleasingFacadeUtil.checkDate(revDateStr);
					try {
						revDate = new SimpleDateFormat("yyyy-MM-dd")
								.parse(revDateStr);
					} catch (Exception e) {
						throw new Exception("网银日期格式有误：" + revDateStr);
					}
					// 基础资料
					CtrlUnitInfo cu = ContextUtil.getCurrentCtrlUnit(ctx);
					String cuIdString = cu.getId().toString();

					String revBank = format(ctx, entryMap, "revBank", 0, false,
							null);
					String revAccount = format(ctx, entryMap, "revAccount", 0,
							false, null);
					String revAccountNumber = format(ctx, entryMap,
							"revAccountNumber", 0, false, null);
					// 付款方式
					String payFund = format(ctx, entryMap, "payFund", 0, false,
							null);
					PayFundInfo pfi = null;
					if (payFund != null && !payFund.equals("")) {
						pfi = EleasingFacadeUtil.getPayFund(ctx, payFund);
					}

					BankAccountInfo myBank = null;
					if (!isRed) {
						if (revBank != null && !revBank.equals("")
								&& revAccount != null && !revAccount.equals("")
								&& revAccountNumber != null
								&& !revAccountNumber.equals("")) {
							myBank = EleasingFacadeUtil.getMyBankInfo(ctx, revBank, revAccount,
									revAccountNumber, payFund, true);
						}
						cu = EleasingFacadeUtil.checkCU(ctx, myBank.getCompany().getNumber());
					}

					// yzh:验证业务日期是否在业务期间内
					// checkRevDate(ctx, cu.getId().toString(), revDateStr);

					// 租赁合同
					String contractNumber = format(ctx, entryMap,
							"contractNumber", 0, false, null);
					Date startDate = null;
					Date exportDate = null;
					TenantContractInfo ti = null;
					if (contractNumber != null && !contractNumber.equals("")) {
						TenantContractCollection tc = TenantContractFactory
								.getLocalInstance(ctx)
								.getTenantContractCollection(
										"select *,company.* where isLast=1 and  number='"
												+ contractNumber + "'");
						if (tc.size() > 0) {
							exportDate = tc.get(0).getExportDate();
							startDate = tc.get(0).getStartDate();
							ti = tc.get(0);
							
							//校验一下期次  2020-03-18
							/*
							if(issue!=null&&!issue.equals("")&&isRent){
							TenantContractEntryCollection tec = TenantContractEntryFactory.getLocalInstance(ctx)
							.getTenantContractEntryCollection(
									"select *,parent.* where parent.isLast=1 and  parent.number='"
											+ contractNumber + "' and issue='"+issue+"'");
							if(tec.size()<=0){
								throw new Exception("找不到编号为" + contractNumber+ "的租赁合同的第"+issue+"期租金");	
							}
							}
							*/
							
						} else {
							//2020-02-13 找不到的合同跳过
							continue;
							//throw new Exception("找不到编号为" + contractNumber+ "的租赁合同");
						}
					}
					// 款项类型：feeType
					CostTypeInfo ci = null;
					if (isRent) {
						ci = cRent;
						if(entryMap.containsKey("contingent")){
							String contingent = format(ctx, entryMap, "contingent");
							if(contingent.equals("1")){
								ci=cContingent;	
							}
						}
						
					} else {
						String feeType = format(ctx, entryMap, "feeType");
						String payTypeStr = "";
						String payType = format(ctx, entryMap, "payType");
						if (payType.equals("pay_type_in")) {
							payTypeStr = "收款";
						} else if (payType.equals("pay_type_out")) {
							payTypeStr = "付款";
						} else {
							throw new Exception(MyMsg.payWay_find_error(payType));
						}
						ci = EleasingFacadeUtil.getCostType(ctx, feeType, payTypeStr, false)
								.getCostType();
						if ("KXLX_8".equals(ci.getNumber())) {
							  //如果是返利收入，则更新为咨询费
							  ci = CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection("where number = 'KXLX_9'").get(0);
						}
					}
					// 收付对象：revObjectName
					SupplierInfo revObj = null;
					String revObjectName = format(ctx, entryMap,
							"revObjectName");
					SupplierCollection sc = SupplierFactory.getLocalInstance(
							ctx).getSupplierCollection(
							"where name='" + revObjectName + "'");
					if (sc.size() <= 0) {
						MyLogUtil.write("收款核销明细第"+(i+1)+"条准备同步客商",p.getLogEntityId());
						SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx, null,
								revObjectName, 1, false,p.getLogEntityId());
						EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
						revObj = si;
					} else {
						revObj = sc.get(0);
					}
					// 获取税率
					BigDecimal taxRate = BigDecimal.ZERO;
					BigDecimal punishRate = BigDecimal.ZERO;
					if (isRent) {
						TenantContractEntryCollection tec = TenantContractEntryFactory
								.getLocalInstance(ctx)
								.getTenantContractEntryCollection(
										"select *,parent.* where parent.isLast=1 and  eleasingId='"
												+ planId + "'");
						if (tec.size() > 0) {
							taxRate = tec.get(0).getTaxRateStr() == null ? BigDecimal.ZERO
									: tec.get(0).getTaxRateStr();
						}
						punishRate = taxRate;
						taxRate = BigDecimal.ZERO;// 租金不需要价税分离
					} else {
						TenantContractAssEntryCollection tec = TenantContractAssEntryFactory
								.getLocalInstance(ctx)
								.getTenantContractAssEntryCollection(
										"select *,parent.*,costType.* where parent.isLast=1 and  eleasingId='"
												+ planId + "'");
						if (tec.size() > 0) {
							taxRate = tec.get(0).getTaxRateStr() == null ? BigDecimal.ZERO
									: tec.get(0).getTaxRateStr();
						}
						punishRate = BigDecimal.ZERO;// 资金不可能有罚息
						String costTypeNumber = tec.get(0).getCostType()
								.getNumber();
						if (costTypeNumber.equals("KXLX_3")
								|| costTypeNumber.equals("KXLX_9")
								|| costTypeNumber.equals("KXLX_10")) {
							// 需要价税分离
						} else {
							taxRate = BigDecimal.ZERO;
						}
					}
					taxRate = taxRate.divide(new BigDecimal(100));
					punishRate = punishRate.divide(new BigDecimal(100));

					// 判断是否要保存租金
					if (amount != null
							&& amount.compareTo(BigDecimal.ZERO) != 0) {
						needSaveRent = true;
					}
					// 判断是否有罚息
					if (revPunish != null
							&& revPunish.compareTo(BigDecimal.ZERO) != 0) {
						needSavePunish = true;
						ci  = cPunish;
					}

					// 解析结束

					// 开始封装
					switch (toSaveBillType) {
					case 0:
						// 开始封装1，收款核销
						if (ri.getEntrys().size() == 0) {
							ri.setCU(cu);
							ri.setENumber(key);
							ri.setBankDate(revDate);
							ri.setBankAccount(myBank);
							ri.setReceiptAmount(totalAmount);
							ri.setIsRed(isRed);
							ri.setBusinessScenarios(type);
						}
						// SLC 做重复校验 2019-09-29
						int s = RevVerifyEntryFactory.getLocalInstance(ctx)
								.getRevVerifyEntryCollection(
										"where revId = '" + revId + "'").size();
						if (s > 0) {
							throw new Exception("收款核销ID:" + revId
									+ "已存在，请勿重复传入");
						}
						// list传入是正数
						RevVerifyEntryInfo rei = new RevVerifyEntryInfo(); //正数行（
						rei.setId(BOSUuid.create(rei.getBOSType()));													
						// 款项
																			// ）
						
						//slc 2019.12.5
						rei.setRevPrincipal(revPrincipal);
						rei.setRevInterest(revInterest);
						
						
						rei.setReceDate(p.getRevDate());
						rei.setCostTyoe(ci);
						rei.setPayFund(pfi);
						rei.setBizNumber(ti);
						rei.setIssue(issue);
						rei.setClaimAmount(amount);
						rei.setNoTaxAmount(amount.divide(taxRate
								.add(new BigDecimal(1)), 2,
								RoundingMode.HALF_EVEN));
						rei.setTax(rei.getClaimAmount().subtract(
								rei.getNoTaxAmount()));
						rei.setRevObject(revObj);
						rei.setCompany(myBank == null ? null : myBank
								.getCompany());
						rei.setPlanId(planId);
						rei.setRevId(revId);
						rei.setIsPackage(ti.getPackageDate() != null);
						rei.setIsExport(ti.getExportDate() != null);
						rei.setIsStart(ti.getStatus()
								.equals(tenantStatus.start));

						RevVerifyEntryInfo reip = null;
						if (needSavePunish) {
							reip = (RevVerifyEntryInfo) rei.clone();
							reip.setId(BOSUuid.create(reip.getBOSType()));
							reip.setCostTyoe(cPunish);
							reip.setClaimAmount(revPunish);
							reip.setNoTaxAmount(revPunish.divide(punishRate
									.add(new BigDecimal(1)), 2,
									RoundingMode.HALF_EVEN));
							reip.setTax(reip.getClaimAmount().subtract(
									reip.getNoTaxAmount()));
							// Richard-2023-Start
							if(FactoringUtil.isEnableFactoring(ctx)) {
								reip.setBizNumber(ti);
							}
							// Richard-2023-End
						}
						if (needSaveRent) {
							ri.getEntrys().add(rei);
						}
						if (needSavePunish) {
							ri.getEntrys().add(reip);
						}
						ri.setLogId(p.getLogEntityId());
						// 封装结束1
						break;
					case 1:
						// 开始封装2，收款核销红冲
						// 红冲，找原单 2024-09-02由于原单收款核销时，罚息行也会携带revId,所以查找原单时必须加上费用类型匹配以确保找到的红冲对应的款项行
						RevVerifyEntryInfo orei = null;
						RevVerifyEntryCollection orec = RevVerifyEntryFactory
								.getLocalInstance(ctx)
								.getRevVerifyEntryCollection(
										"select *,parent.* where revId='"
												+ relativeRevId + "' and costTyoe.id='"+ci.getId().toString()+"'");
						if (orec.size() > 0) {
							orei = orec.get(0);
						}

						if (rri.getEntrys().size() == 0) {
							
							rri.setCU(cu);
							rri.setENumber(key);
							rri.setBankDate(revDate);
							rri.setBankAccount(orei == null ? null : orei
									.getParent().getBankAccount());
							rri.setReceiptAmount(totalAmount);
							rri.setIsRed(isRed);
							rri.setBusinessScenarios(type);
						}
						// SLC 做重复校验 2019-09-29
						int sr = RevVerifyRedEntryFactory.getLocalInstance(ctx)
								.getRevVerifyRedEntryCollection(
										"where revId = '" + revId + "'").size();
						if (sr > 0) {
							throw new Exception("收款红冲核销ID:" + revId
									+ "已存在，请勿重复传入");
						}
						// list传入负值
						RevVerifyRedEntryInfo rrei = new RevVerifyRedEntryInfo();// 正向
																					// （
																					// 预收
																					// ）
						rrei.setId(BOSUuid.create(rrei.getBOSType()));
						//slc 2019.12.5
						rrei.setRevPrincipal(revPrincipal);
						rrei.setRevInterest(revInterest);
						
						rrei.setReceDate(p.getRevDate());
						rrei.setCostTyoe(cPre);
						rrei
								.setPayFund(orei == null ? null : orei
										.getPayFund());
						rrei.setBizNumber(null);
						// Richard-2023-Start
						if(FactoringUtil.isEnableFactoring(ctx)) {
							if(ti != null) {
								rrei.setBizNumber(ti);
							}
						}
						// Richard-2023-End
						rrei.setIssue(issue);
						rrei
								.setClaimAmount(amount.multiply(new BigDecimal(
										-1)));
						rrei.setNoTaxAmount(amount.multiply(new BigDecimal(-1))
								.divide(taxRate.add(new BigDecimal(1)), 2,
										RoundingMode.HALF_EVEN));
						rrei.setTax(rrei.getClaimAmount().subtract(
								rrei.getNoTaxAmount()));
						rrei.setRevObject(orei == null ? revObj : orei
								.getRevObject());
						rrei
								.setCompany(orei == null ? null : orei
										.getCompany());
						// rrei.setPlanId(planId);
						rrei.setRevId(revId);
						rrei.setIsPackage(false);
						rrei.setIsExport(false);
						rrei.setIsStart(false);

						RevVerifyRedEntryInfo rreiR = new RevVerifyRedEntryInfo();// 负向
																					// （
																					// 款项
						rreiR.setId(BOSUuid.create(rreiR.getBOSType()));															// ）
						rreiR.setReceDate(p.getRevDate());
						rreiR.setCostTyoe(ci);
						rreiR.setPayFund(orei == null ? null : orei
								.getPayFund());
						rreiR.setBizNumber(ti);
						rreiR.setIssue(issue);
						rreiR.setClaimAmount(amount);
						rreiR.setNoTaxAmount(amount.divide(taxRate
								.add(new BigDecimal(1)), 2,
								RoundingMode.HALF_EVEN));
						rreiR.setTax(rreiR.getClaimAmount().subtract(
								rreiR.getNoTaxAmount()));
						rreiR.setRevObject(orei == null ? null : orei
								.getRevObject());
						rreiR.setCompany(orei == null ? null : orei
								.getCompany());
						rreiR.setPlanId(planId);
						rreiR.setRevId(revId);
						rreiR.setIsPackage(orei == null ? false : orei
								.isIsPackage());
						rreiR.setIsExport(orei == null ? false : orei
								.isIsExport());
						rreiR
								.setIsStart(orei == null ? false : orei
										.isIsStart());
						if (ci.getNumber().equals("KXLX_2")
								|| ci.getNumber().equals("KXLX_3")
								|| ci.getNumber().equals("KXLX_9")) {
							rreiR.setIsPackage(ti.getPackageDate() != null);
							rreiR.setIsExport(ti.getExportDate() != null);
							rreiR.setIsStart(ti.getStatus().equals(
									tenantStatus.start));
						}

						RevVerifyRedEntryInfo rreip = null;
						RevVerifyRedEntryInfo rreipR = null;
						if (needSavePunish) {
							rreip = (RevVerifyRedEntryInfo) rrei.clone(); // 预收行
							rreip.setId(BOSUuid.create(rreip.getBOSType()));
							rreip.setCostTyoe(cPre);
							rreip.setClaimAmount(revPunish
									.multiply(new BigDecimal(-1)));
							rreip.setNoTaxAmount(revPunish
									.multiply(new BigDecimal(-1)));
							rreip.setTax(rreip.getClaimAmount().subtract(
									rreip.getNoTaxAmount()));
							rreipR = (RevVerifyRedEntryInfo) rreiR.clone();
							rreipR.setId(BOSUuid.create(rreipR.getBOSType()));
							rreipR.setCostTyoe(cPunish);
							rreipR.setClaimAmount(revPunish);
							rreipR.setNoTaxAmount(revPunish.divide(punishRate
									.add(new BigDecimal(1)), 2,
									RoundingMode.HALF_EVEN));
							rreipR.setTax(rreipR.getClaimAmount().subtract(
									rreipR.getNoTaxAmount()));
							
							// Richard-2023-Start
							if(FactoringUtil.isEnableFactoring(ctx)) {
								if(ti != null) {
									rreipR.setBizNumber(ti);
								}
							}
							// Richard-2023-End
						}
						if (needSaveRent) {
							rri.getEntrys().add(rrei);
							rri.getEntrys().add(rreiR);
						}
						if (needSavePunish) {
							rri.getEntrys().add(rreip);
							rri.getEntrys().add(rreipR);
						}
						rri.setLogId(p.getLogEntityId());
						// 封装结束2
						break;
					case 2:
						// 开始封装3，预收核销
						if (pi.getEntrys().size() == 0) {
							pi.setCU(cu);
							pi.setENumber(key);
							pi.setBankDate(revDate);
							pi.setBankAccount(myBank);
							pi.setReceiptAmount(totalAmount);
							pi.setIsRed(isRed);
							pi.setBusinessScenarios(type);
						}
						// SLC 做重复校验 2019-09-29
						int pp = RevVerifyEntryFactory.getLocalInstance(ctx)
								.getRevVerifyEntryCollection(
										"where revId = '" + revId + "'").size();
						if (pp > 0) {
							throw new Exception("收款核销ID:" + revId
									+ "已存在，请勿重复传入");
						}
						pp = PreVerifyEntryFactory.getLocalInstance(ctx)
								.getPreVerifyEntryCollection(
										"where revId = '" + revId + "'").size();
						if (pp > 0) {
							throw new Exception("预收核销ID:" + revId
									+ "已存在，请勿重复传入");
						}

						// list传入正值
						PreVerifyEntryInfo pei = new PreVerifyEntryInfo(); //正数行（
																			// 款项
																			// ）
						pei.setId(BOSUuid.create(pei.getBOSType()));
						//slc 2019.12.5
						pei.setRevPrincipal(revPrincipal);
						pei.setRevInterest(revInterest);
						
						
						pei.setReceDate(p.getRevDate());
						pei.setCostTyoe(ci);
						pei.setPayFund(pfi);
						pei.setBizNumber(ti);
						pei.setIssue(issue);
						pei.setClaimAmount(amount);
						pei.setNoTaxAmount(amount.divide(taxRate
								.add(new BigDecimal(1)), 2,
								RoundingMode.HALF_EVEN));
						pei.setTax(pei.getClaimAmount().subtract(
								pei.getNoTaxAmount()));
						pei.setRevObject(revObj);
						pei.setCompany(myBank == null ? null : myBank
								.getCompany());
						pei.setPlanId(planId);
						pei.setRevId(revId);
						pei.setIsPackage(ti.getPackageDate() != null);
						pei.setIsExport(ti.getExportDate() != null);
						pei.setIsStart(ti.getStatus()
								.equals(tenantStatus.start));

						PreVerifyEntryInfo peiR = new PreVerifyEntryInfo(); // 负数行
																			// （
																			// 预收
																			// ）
						peiR.setId(BOSUuid.create(peiR.getBOSType()));
						peiR.setReceDate(p.getRevDate());
						peiR.setCostTyoe(cPre);
						peiR.setPayFund(pfi);
						peiR.setIssue(issue);
						peiR
								.setClaimAmount(amount.multiply(new BigDecimal(
										-1)));
						peiR
								.setNoTaxAmount(amount.multiply(new BigDecimal(
										-1)));
						peiR.setRevObject(revObj);
						peiR.setRevId(revId);
						// Richard-2023-Start
						if(FactoringUtil.isEnableFactoring(ctx)) {
							if(ti != null) {
								peiR.setBizNumber(ti);
							}
						}
						// Richard-2023-End
						PreVerifyEntryInfo peip = null;// 正数罚息行 （款项）
						PreVerifyEntryInfo peipR = null; // 负数罚息行 （预收）
						if (needSavePunish) {
							peip = (PreVerifyEntryInfo) pei.clone();
							peip.setId(BOSUuid.create(peip.getBOSType()));
							peip.setCostTyoe(cPunish);
							peip.setClaimAmount(revPunish);
							peip.setNoTaxAmount(revPunish.divide(punishRate
									.add(new BigDecimal(1)), 2,
									RoundingMode.HALF_EVEN));
							peip.setTax(peip.getClaimAmount().subtract(
									peip.getNoTaxAmount()));
							// Richard-2023-Start
							if(FactoringUtil.isEnableFactoring(ctx)) {
								if(ti != null) {
									peip.setBizNumber(ti);
								}
							}
							// Richard-2023-End
							peipR = (PreVerifyEntryInfo) peiR.clone();
							peipR.setId(BOSUuid.create(peipR.getBOSType()));
							peipR.setCostTyoe(cPre);
							peipR.setClaimAmount(revPunish
									.multiply(new BigDecimal(-1)));
							peipR.setNoTaxAmount(revPunish
									.multiply(new BigDecimal(-1)));
							// Richard-2023-Start
							if(FactoringUtil.isEnableFactoring(ctx)) {
								if(ti != null) {
									peipR.setBizNumber(ti);
								}
							}
							// Richard-2023-End
						}
						if (needSaveRent) {
							pi.getEntrys().add(pei);
							pi.getEntrys().add(peiR);
						}
						if (needSavePunish) {
							pi.getEntrys().add(peip);
							pi.getEntrys().add(peipR);
						}
						pi.setLogId(p.getLogEntityId());
						// 封装结束3
						break;
					case 3:
						// 开始封装4，预收核销红冲
						// 红冲，找原单 2024-09-02由于原单预售核销时，预收的负数行也会携带revId,所以查找原单时必须加上费用类型匹配以确保找到的是正数的款项行
						PreVerifyEntryInfo opei = null;
						PreVerifyEntryCollection opec = PreVerifyEntryFactory
								.getLocalInstance(ctx)
								.getPreVerifyEntryCollection(
										"select *,parent.* where revId='"
												+ relativeRevId + "' and costTyoe.id='"+ci.getId().toString()+"'");
						if (opec.size() > 0) {
							opei = opec.get(0);
						}
						if (pri.getEntrys().size() == 0) {
							pri.setCU(cu);
							pri.setENumber(key);
							pri.setBankDate(revDate);
							pri.setBankAccount(opei == null ? null : opei
									.getParent().getBankAccount());
							pri.setReceiptAmount(totalAmount);
							pri.setIsRed(isRed);
							pri.setBusinessScenarios(type);
						}

						// SLC 做重复校验 2019-09-29
						int pr = RevVerifyRedEntryFactory.getLocalInstance(ctx)
								.getRevVerifyRedEntryCollection(
										"where revId = '" + revId + "'").size();
						if (pr > 0) {
							throw new Exception("收款红冲核销ID:" + revId
									+ "已存在，请勿重复传入");
						}

						pr = PreVerifyRedEntryFactory.getLocalInstance(ctx)
								.getPreVerifyRedEntryCollection(
										"where revId = '" + revId + "'").size();
						if (pr > 0) {
							throw new Exception("预收红冲核销ID:" + revId
									+ "已存在，请勿重复传入");
						}

						// list传入负值

						PreVerifyRedEntryInfo prei = new PreVerifyRedEntryInfo();// 正向行
																					// （
																					// 预收
																					// ）
						prei.setId(BOSUuid.create(prei.getBOSType()));
						//slc 2019.12.5
						prei.setRevPrincipal(revPrincipal);
						prei.setRevInterest(revInterest);
						
						prei.setReceDate(p.getRevDate());
						prei.setCostTyoe(cPre);
						prei
								.setPayFund(opei == null ? null : opei
										.getPayFund());
						prei.setBizNumber(null);
						// Richard-2023-Start
						if(FactoringUtil.isEnableFactoring(ctx)) {
							if(ti != null) {
								prei.setBizNumber(ti);
							}
						}
						// Richard-2023-End
						prei.setIssue(issue);
						prei
								.setClaimAmount(amount.multiply(new BigDecimal(
										-1)));
						prei
								.setNoTaxAmount(amount.multiply(new BigDecimal(
										-1)));
						prei.setTax(prei.getClaimAmount().subtract(
								prei.getNoTaxAmount()));
						prei.setRevObject(opei == null ? revObj : opei
								.getRevObject());
						prei
								.setCompany(opei == null ? null : opei
										.getCompany());
						// prei.setPlanId(planId);
						prei.setRevId(revId);
						prei.setIsPackage(false);
						prei.setIsExport(false);
						prei.setIsStart(false);

						PreVerifyRedEntryInfo preiR = new PreVerifyRedEntryInfo();// 负向行
																					// （
																					// 款项
																					// ）
						preiR.setId(BOSUuid.create(preiR.getBOSType()));
						preiR.setReceDate(p.getRevDate());
						preiR.setCostTyoe(ci);
						preiR.setPayFund(opei == null ? null : opei
								.getPayFund());
						preiR.setBizNumber(ti);
						preiR.setIssue(issue);
						preiR.setClaimAmount(amount);
						preiR.setNoTaxAmount(amount.divide(taxRate
								.add(new BigDecimal(1)), 2,
								RoundingMode.HALF_EVEN));
						preiR.setTax(preiR.getClaimAmount().subtract(
								preiR.getNoTaxAmount()));
						preiR.setRevObject(opei == null ? null : opei
								.getRevObject());
						preiR.setCompany(opei == null ? null : opei
								.getCompany());
						preiR.setPlanId(planId);
						preiR.setRevId(revId);
						preiR.setIsPackage(opei == null ? false : opei
								.isIsPackage());
						preiR.setIsExport(opei == null ? false : opei
								.isIsExport());
						preiR.setIsStart(opei == null ? false : opei
								.isIsStart());

						PreVerifyRedEntryInfo preip = null; // 罚息正向
						PreVerifyRedEntryInfo preipR = null; // 罚息负向
						if (needSavePunish) {
							preip = (PreVerifyRedEntryInfo) prei.clone(); // 预收行
							preip.setId(BOSUuid.create(preip.getBOSType()));
							preip.setCostTyoe(cPre);
							preip.setClaimAmount(revPunish
									.multiply(new BigDecimal(-1)));
							preip.setNoTaxAmount(revPunish
									.multiply(new BigDecimal(-1)));
							preip.setTax(preip.getClaimAmount().subtract(
									preip.getNoTaxAmount()));

							preipR = (PreVerifyRedEntryInfo) preiR.clone();
							preipR.setId(BOSUuid.create(preipR.getBOSType()));
							preipR.setCostTyoe(cPunish);
							preipR.setClaimAmount(revPunish);
							preipR.setNoTaxAmount(revPunish.divide(punishRate
									.add(new BigDecimal(1)), 2,
									RoundingMode.HALF_EVEN));
							preipR.setTax(preipR.getClaimAmount().subtract(
									preipR.getNoTaxAmount()));
							// Richard-2023-Start
							if(FactoringUtil.isEnableFactoring(ctx)) {
								if(ti != null) {
									preipR.setBizNumber(ti);
								}
							}
							// Richard-2023-End
						}
						if (needSaveRent) {
							pri.getEntrys().add(prei);
							pri.getEntrys().add(preiR);
						}
						if (needSavePunish) {
							pri.getEntrys().add(preip);
							pri.getEntrys().add(preipR);
						}
						pri.setLogId(p.getLogEntityId());
						// 封装结束4
						break;
					default:
						break;
					}

				} catch (Exception e) {
					errorType = "接口异常";
					if (e instanceof BaseDataNoFoundException) {
						errorType = "对照信息缺失";
						throw new BaseDataNoFoundException("封装"
								+ toSaveBillTypeStr + "单据失败，第"
								+ (finishCount + 1) + "行明细：" + e.getMessage());
					}
					throw new Exception("封装" + toSaveBillTypeStr + "单据失败，第"
							+ (finishCount + 1) + "行明细：" + e.getMessage());
				}

			}// 循环结束

			// 开始保存
			switch (toSaveBillType) {
			case 0:
				RevVerifyFactory.getLocalInstance(ctx).save(ri);
				break;
			case 1:
				RevVerifyRedFactory.getLocalInstance(ctx).save(rri);
				break;
			case 2:
				PreVerifyFactory.getLocalInstance(ctx).save(pi);
				break;
			case 3:
				PreVerifyRedFactory.getLocalInstance(ctx).save(pri);
				break;
			default:
				break;
			}

		} else if (type.equals(BusinessScenariosEnum.bankAdvance)) { // 网银预收
			// 需要生成收款核销凭证
			// 不能信报文里给的金额，自己算，补上网银未核销的金额，认领款项为预收
			String bizTypeStr = "网银预收收款核销";
			boolean saveTotalAmount = false;
			BigDecimal toSaveAmount = BigDecimal.ZERO;
			RevVerifyInfo toSaveRevVerify = null;

			// 预处理
			RevVerifyCollection rpc = RevVerifyFactory.getLocalInstance(ctx)
					.getRevVerifyCollection("where eNumber='" + key + "'");
			if (rpc.size() > 0) {
				toSaveRevVerify = rpc.get(0);
				toSaveAmount = (toSaveRevVerify.getReceiptAmount() == null ? BigDecimal.ZERO
						: toSaveRevVerify.getReceiptAmount())
						.subtract(toSaveRevVerify.getSumClaimAmount() == null ? BigDecimal.ZERO
								: toSaveRevVerify.getSumClaimAmount());
				if (toSaveAmount.compareTo(BigDecimal.ZERO) <= 0) {
					toSaveRevVerify = null;/* 不需要补了 */
				}
			} else { // 新增收款核销，款项类型预收，金额为网银流水总金额
				saveTotalAmount = true;
				toSaveRevVerify = new RevVerifyInfo();
			}

			if (toSaveRevVerify != null && list.size() > 0) {
				Map<String, String> entryMap = list.get(0);

				// 解析开始
				String revId = "未获取ID";
				try {
					// 获取数据
					revId = format(ctx, entryMap, "revId");
					// 文本
					// String planId=format(entryMap,"planId");
					String issue = null;
//					String sourceSys = format(ctx, entryMap, "sourceSys");
					String sourceSys = p.getBizSysNo();
					BigDecimal totalAmount = new BigDecimal(format(ctx,
							entryMap, "totalAmount", 1, true, "0"));
					if (saveTotalAmount) {
						toSaveAmount = totalAmount;
					}
					// 日期
					Date revDate = p.getRevDate();
					String revDateStr = format(ctx, entryMap, "revDate");
					try {
						revDate = new SimpleDateFormat("yyyy-MM-dd")
								.parse(revDateStr);
					} catch (Exception e) {
						throw new Exception("网银日期格式有误：" + revDateStr);
					}
					// 基础资料
					String revBank = format(ctx, entryMap, "revBank", 0, false,
							null);
					String revAccount = format(ctx, entryMap, "revAccount", 0,
							false, null);
					String revAccountNumber = format(ctx, entryMap,
							"revAccountNumber", 0, false, null);
					// 付款方式
					// String payFund=format(entryMap,"payFund",0,false,null);
					String payFund = "payfund6";
					PayFundInfo pfi = null;
					if (payFund != null && !payFund.equals("")) {
						pfi = EleasingFacadeUtil.getPayFund(ctx, payFund);
					}
					BankAccountInfo myBank = null;
					CtrlUnitInfo cu = ContextUtil.getCurrentCtrlUnit(ctx);
					if (revBank != null && !revBank.equals("")
							&& revAccount != null && !revAccount.equals("")
							&& revAccountNumber != null
							&& !revAccountNumber.equals("")) {
						myBank = EleasingFacadeUtil.getMyBankInfo(ctx, revBank, revAccount,
								revAccountNumber, payFund, true);
					}
					cu = EleasingFacadeUtil.checkCU(ctx, myBank.getCompany().getNumber());

					// 收付对象：revObjectName
					SupplierInfo revObj = null;
					String revObjectName = format(ctx, entryMap,
							"revObjectName");
					SupplierCollection sc = SupplierFactory.getLocalInstance(
							ctx).getSupplierCollection(
							"where name='" + revObjectName + "'");
					if (sc.size() <= 0) {
						MyLogUtil.write("网银预收准备同步客商",p.getLogEntityId());
						SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx, null,
								revObjectName, 1, false,p.getLogEntityId());
						EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
						revObj = si;
					} else {
						revObj = sc.get(0);
					}
					// 解析结束

					// 开始封装

					if (toSaveRevVerify.getEntrys().size() == 0) {
						toSaveRevVerify.setCU(cu);
						toSaveRevVerify.setENumber(key);
						toSaveRevVerify.setBankDate(revDate);
						toSaveRevVerify.setBankAccount(myBank);
						toSaveRevVerify.setReceiptAmount(totalAmount);
						toSaveRevVerify.setBusinessScenarios(type);
					}
					// list传入是正数
					RevVerifyEntryInfo toSaveEntry = new RevVerifyEntryInfo();
					toSaveEntry.setId(BOSUuid.create(toSaveEntry.getBOSType()));
					// Richard-2023-Start
					if(FactoringUtil.isEnableFactoring(ctx)) {
						if(toSaveRevVerify != null && toSaveRevVerify.getEntrys() != null
								&& toSaveRevVerify.getEntrys().size() > 0) {
							toSaveEntry.setBizNumber(toSaveRevVerify.getEntrys().get(0).getBizNumber());
							if(toSaveRevVerify.getEntrys().get(0).getBizNumber() != null) {
//								toSaveEntry.setRevObject(toSaveRevVerify.getEntrys().get(0).getBizNumber().getSupplier());
							}
						}
					}
					// Richard-2023-End
					toSaveEntry.setReceDate(p.getRevDate());
					toSaveEntry.setCostTyoe(cPre);
					toSaveEntry.setPayFund(pfi);
					toSaveEntry.setClaimAmount(toSaveAmount);
					toSaveEntry.setNoTaxAmount(toSaveAmount);
					toSaveEntry.setRevObject(revObj);
					toSaveEntry.setCompany(myBank == null ? null : myBank
							.getCompany());
					toSaveEntry.setRevId(revId);
					toSaveRevVerify.getEntrys().add(toSaveEntry);
					toSaveRevVerify.setLogId(p.getLogEntityId());
				} catch (Exception e) {
					errorType = "接口异常";
					if (e instanceof BaseDataNoFoundException) {
						errorType = "对照信息缺失";
						throw new BaseDataNoFoundException("封装" + bizTypeStr
								+ "单据失败:" + e.getMessage());
					}
					throw new Exception("封装" + bizTypeStr + "单据失败:"
							+ e.getMessage());

				}
				RevVerifyFactory.getLocalInstance(ctx).save(toSaveRevVerify);

			}//
			else {
			}// 判定为不需要生成预收的收款核销单
		} else if (type.equals(BusinessScenariosEnum.bankRefund)) { // 网银退还
																	// 这个逻辑很复杂

			String bizTypeStr = "网银退还收款核销";

			BigDecimal refundTotalAmount = BigDecimal.ZERO;
			BigDecimal totalAmount = BigDecimal.ZERO;
			Boolean saveRevVerify = true;
			RevVerifyInfo ri = null;
			PreVerifyInfo pi = null;
			// 先循环一遍计算到底要退多少钱以及获取网银总金额
			for (int i = 0; i < list.size(); i++) {
				Map<String, String> entryMap = list.get(i);
				String invalid = format(ctx, entryMap, "invalid");
				if (invalid.equals("1")) {
					continue;
				}
				// 退款金额 重要
				BigDecimal refundAmount = new BigDecimal(format(ctx, entryMap,
						"refundAmount", 1, true, "0"));
				refundTotalAmount = refundTotalAmount.add(refundAmount);
				totalAmount = new BigDecimal(format(ctx, entryMap,
						"totalAmount", 1, true, "0"));
			}

			int bizCase = 0;
			// 预处理
			BigDecimal noClaimAmount = BigDecimal.ZERO;
			RevVerifyCollection rpc = RevVerifyFactory.getLocalInstance(ctx)
					.getRevVerifyCollection("where eNumber='" + key + "'");
			if (rpc.size() > 0) {
				ri = rpc.get(0);
				totalAmount = ri.getReceiptAmount() == null ? totalAmount : ri
						.getReceiptAmount();// 保险起见重新获取一下网银流水总金额
				noClaimAmount = (ri.getReceiptAmount() == null ? BigDecimal.ZERO
						: ri.getReceiptAmount()).subtract(ri
						.getSumClaimAmount() == null ? BigDecimal.ZERO : ri
						.getSumClaimAmount());
				if (noClaimAmount.compareTo(BigDecimal.ZERO) <= 0) { // 已完全核销
																		// 直接生成特殊的预收核销单
					pi = new PreVerifyInfo();
					saveRevVerify = false; // 情况3
					bizCase = 3;
				} else { // 在原来的收款核销单上补退款行或者预收行
					saveRevVerify = true; // 情况2
					bizCase = 2;
				}
			} else { // 新增收款核销，退款行，网银流水总金额如果比退款总金额大，多余部分作为预收补上
				saveRevVerify = true;
				ri = new RevVerifyInfo(); // 情况1
				bizCase = 1;
			}
			BigDecimal preAmount = BigDecimal.ZERO;

			// 计算待补的预收行金额，出现负数说明数据有问题，活该
			switch (bizCase) {
			case 1:
				preAmount = totalAmount.subtract(refundTotalAmount);
				break;
			case 2:
				preAmount = noClaimAmount.subtract(refundTotalAmount);
				break;
			case 3:
				break;
			default:
				break;
			}
			RevVerifyEntryInfo prei = null;

			for (int i = 0; i < list.size(); i++) {
				Map<String, String> entryMap = list.get(i);
				String revId = "未获取ID";

				try {
					// 获取数据
					revId = format(ctx, entryMap, "revId");
					String invalid = format(ctx, entryMap, "invalid");
					if (invalid.equals("1")) {
						finishCount++;
						continue;
					}

//					String sourceSys = format(ctx, entryMap, "sourceSys");
					String sourceSys = p.getBizSysNo();
					String revBank = format(ctx, entryMap, "revBank");
					String revAccount = format(ctx, entryMap, "revAccount");
					String revAccountNumber = format(ctx, entryMap,
							"revAccountNumber");
					String businessScenarios = format(ctx, entryMap,
							"businessScenarios");

					// 付款类型
					String payFund = "payfund6"; // 固定电汇
					PayFundInfo pfi = null;
					pfi = EleasingFacadeUtil.getPayFund(ctx, payFund);
					BankAccountInfo myBankInfo = EleasingFacadeUtil.getMyBankInfo(ctx, revBank,
							revAccount, revAccountNumber, payFund, true);
					CtrlUnitInfo cu = EleasingFacadeUtil.checkCU(ctx, myBankInfo.getCompany()
							.getNumber());
					// 退款金额 重要
					BigDecimal refundAmount = new BigDecimal(format(ctx,
							entryMap, "refundAmount", 1, true, "0"));
					// 日期
					Date revDate = p.getRevDate();
					String revDateStr = format(ctx, entryMap, "revDate");
					try {
						revDate = new SimpleDateFormat("yyyy-MM-dd")
								.parse(revDateStr);
					} catch (Exception e) {
						throw new Exception("网银日期格式有误：" + revDateStr);
					}
					// 收付对象
					String revObjectName = format(ctx, entryMap,
							"revObjectName");
					SupplierInfo revObj = null;
					SupplierCollection sc = SupplierFactory.getLocalInstance(
							ctx).getSupplierCollection(
							"where name='" + revObjectName + "'");
					if (sc.size() <= 0) {
						MyLogUtil.write("收款核销明细第"+(i+1)+"条准备同步客商",p.getLogEntityId());
						SupplierInfo si = (SupplierInfo) EleasingFacadeUtil.sysBasedata(ctx, null,
								revObjectName, 1, false,p.getLogEntityId());
						EleasingFacadeUtil.sysBasedata(ctx, null, revObjectName, 0, false,p.getLogEntityId());// 同时也同步到客户
						revObj = si;
						// throw new Exception("无法识别的收付对象ID："+revObjectId);
					} else {
						revObj = sc.get(0);
					}
					// 租赁合同
					String contractNumber = format(ctx, entryMap,
							"contractNumber", 0, false, null);
					Date startDate = null;
					Date exportDate = null;
					TenantContractInfo ti = null;
					if (contractNumber != null && !contractNumber.equals("")) {
						TenantContractCollection tc = TenantContractFactory
								.getLocalInstance(ctx)
								.getTenantContractCollection(
										"select *,company.* where isLast=1 and  number='"
												+ contractNumber + "'");
						if (tc.size() > 0) {
							exportDate = tc.get(0).getExportDate();
							startDate = tc.get(0).getStartDate();
							ti = tc.get(0);
						} else {
							throw new Exception("找不到编号为" + contractNumber
									+ "的租赁合同");
						}
					}
					// 解析完毕
					// 开始封装

					switch (bizCase) {
					case 1:
						if (ri.getEntrys().size() == 0) {
							ri.setCU(cu);
							ri.setBankAccount(myBankInfo);
							ri.setBusinessScenarios(type);
							ri.setENumber(key);
							ri.setBankDate(revDate);
							ri.setReceiptAmount(totalAmount);

						}

						RevVerifyEntryInfo rei = new RevVerifyEntryInfo();
						rei.setId(BOSUuid.create(rei.getBOSType()));
						rei.setCostTyoe(cRefund);
						rei.setReceDate(p.getRevDate());
						rei.setClaimAmount(refundAmount);
						rei.setNoTaxAmount(refundAmount);
						rei.setRevObject(revObj);
						rei.setRevId(revId);
						rei.setPayFund(pfi);
						rei.setCompany(myBankInfo == null ? null : myBankInfo
								.getCompany());
						rei.setBizNumber(ti);
						rei.setIsPackage(ti == null ? false : ti
								.getPackageDate() == null);
						rei.setIsExport(ti == null ? false
								: ti.getExportDate() == null);
						rei.setIsStart(ti == null ? false : ti.getStatus()
								.equals(tenantStatus.start));
						if (prei == null) {
							prei = (RevVerifyEntryInfo) rei.clone();
							prei.setId(BOSUuid.create(prei.getBOSType()));
						}
						ri.getEntrys().add(rei);
						ri.setLogId(p.getLogEntityId());
						break;
					case 2:
						RevVerifyEntryInfo rpei = new RevVerifyEntryInfo();
						rpei.setId(BOSUuid.create(rpei.getBOSType()));
						rpei.setReceDate(p.getRevDate());
						rpei.setCostTyoe(cRefund);
						rpei.setClaimAmount(refundAmount);
						rpei.setNoTaxAmount(refundAmount);
						rpei.setRevObject(revObj);
						rpei.setRevId(revId);
						rpei.setPayFund(pfi);
						rpei.setCompany(myBankInfo == null ? null : myBankInfo
								.getCompany());
						rpei.setBizNumber(ti);
						rpei.setIsPackage(ti == null ? false : ti
								.getPackageDate() == null);
						rpei.setIsExport(ti == null ? false : ti
								.getExportDate() == null);
						rpei.setIsStart(ti == null ? false : ti.getStatus()
								.equals(tenantStatus.start));

						if (prei == null) {
							prei = (RevVerifyEntryInfo) rpei.clone();
							prei.setId(BOSUuid.create(prei.getBOSType()));
						}
						ri.getEntrys().add(rpei);
						ri.setLogId(p.getLogEntityId());
						break;
					case 3:
						if (pi.getEntrys().size() == 0) {
							pi.setCU(cu);
							pi.setBankAccount(myBankInfo);
							pi.setBusinessScenarios(type);
							pi.setENumber(key);
							pi.setBankDate(revDate);
							pi.setReceiptAmount(totalAmount);
						}

						PreVerifyEntryInfo pei = new PreVerifyEntryInfo(); // 正向
																			// ，
																			// 退款行
						pei.setId(BOSUuid.create(pei.getBOSType()));
						PreVerifyEntryInfo peiR = new PreVerifyEntryInfo(); //负向，
																			// 预收行
						peiR.setId(BOSUuid.create(peiR.getBOSType()));
						pei.setReceDate(p.getRevDate());
						pei.setCostTyoe(cRefund);
						pei.setClaimAmount(refundAmount);
						pei.setNoTaxAmount(refundAmount);
						pei.setRevObject(revObj);
						pei.setRevId(revId);
						pei.setPayFund(pfi);
						pei.setCompany(myBankInfo == null ? null : myBankInfo
								.getCompany());
						pei.setBizNumber(ti);
						pei.setIsPackage(ti == null ? false : ti
								.getPackageDate() == null);
						pei.setIsExport(ti == null ? false
								: ti.getExportDate() == null);
						pei.setIsStart(ti == null ? false : ti.getStatus()
								.equals(tenantStatus.start));
						pi.getEntrys().add(pei);

						peiR.setReceDate(p.getRevDate());
						peiR.setCostTyoe(cPre);
						peiR.setClaimAmount(refundAmount
								.multiply(new BigDecimal(-1)));
						peiR.setNoTaxAmount(refundAmount
								.multiply(new BigDecimal(-1)));
						peiR.setRevObject(revObj);
						peiR.setRevId(revId);
						peiR.setPayFund(pfi);
						peiR.setCompany(myBankInfo == null ? null : myBankInfo
								.getCompany());
						peiR.setBizNumber(ti);
						peiR.setIsPackage(ti == null ? false : ti
								.getPackageDate() == null);
						peiR.setIsExport(ti == null ? false : ti
								.getExportDate() == null);
						peiR.setIsStart(ti == null ? false : ti.getStatus()
								.equals(tenantStatus.start));
						pi.getEntrys().add(peiR);
						pi.setLogId(p.getLogEntityId());
						break;
					default:
						break;

					}

				} catch (Exception e) {
					errorType = "接口异常";
					if (e instanceof BaseDataNoFoundException) {
						errorType = "对照信息缺失";
						throw new BaseDataNoFoundException("封装" + bizTypeStr
								+ "单据失败:" + e.getMessage());
					}
					throw new Exception("封装" + bizTypeStr + "单据失败:"
							+ e.getMessage());
				}

			}// 循环结束

			if (prei != null && ri != null
					&& preAmount.compareTo(BigDecimal.ZERO) != 0) {

				prei.setCostTyoe(cPre);
				prei.setClaimAmount(preAmount);
				prei.setNoTaxAmount(preAmount);
				ri.getEntrys().add(prei);
				ri.setLogId(p.getLogEntityId());
			}

			switch (bizCase) {
			case 1:
				RevVerifyFactory.getLocalInstance(ctx).save(ri);
				break;
			case 2:
				RevVerifyFactory.getLocalInstance(ctx).save(ri);
				break;
			case 3:
				// 网银退还不生成预收核销
//				PreVerifyFactory.getLocalInstance(ctx).save(pi);
				break;
			default:
				break;
			}

		} else {
			// 不做处理
		}

		
		
		
		
		
	}
	
	
}
