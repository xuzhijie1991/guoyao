package com.kingdee.eas.custom.gl.autovoucher.app;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.param.ParamInfo;
import com.kingdee.eas.base.param.util.ParamManager;
import com.kingdee.eas.base.permission.UserFactory;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.assistant.CashFlowDirection;
import com.kingdee.eas.basedata.assistant.CashFlowItemInfo;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigCollection;
import com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigFactory;
import com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigInfo;
import com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig;
import com.kingdee.eas.custom.gl.autovoucher.IVoucherThreadRecords;
import com.kingdee.eas.custom.gl.autovoucher.VoucherThreadRecordsCollection;
import com.kingdee.eas.custom.gl.autovoucher.VoucherThreadRecordsFactory;
import com.kingdee.eas.custom.gl.autovoucher.VoucherThreadRecordsInfo;
import com.kingdee.eas.fi.gl.CashflowFlag;
import com.kingdee.eas.fi.gl.CashflowRecordCollection;
import com.kingdee.eas.fi.gl.CashflowRecordFactory;
import com.kingdee.eas.fi.gl.CashflowRecordInfo;
import com.kingdee.eas.fi.gl.EntryDC;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.fi.gl.IVoucher;
import com.kingdee.eas.fi.gl.IVoucherEntry;
import com.kingdee.eas.fi.gl.ItemFlag;
import com.kingdee.eas.fi.gl.VoucherCollection;
import com.kingdee.eas.fi.gl.VoucherEntryCollection;
import com.kingdee.eas.fi.gl.VoucherEntryFactory;
import com.kingdee.eas.fi.gl.VoucherEntryInfo;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.fi.gl.VoucherInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class AutoSubmitVoucherFacadeControllerBean extends
		AbstractAutoSubmitVoucherFacadeControllerBean {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.autovoucher.app.AutoSubmitVoucherFacadeControllerBean");
	private final String INTERFACE_TYPE = "凭证自动化后台事务";

	private static ExecutorService executor = Executors.newCachedThreadPool();

	private SimpleDateFormat sdf = new SimpleDateFormat(
			"yyyy-MM-dd-HH:mm:ss.SSS");

	private boolean isLog = true;

	private void munalSubmitVoucher(Context ctx, VoucherThreadRecordsInfo info,
			String userIDCondition) throws EASBizException, BOSException {
		if (StringUtils.isEmpty(userIDCondition)) {
			updateSecdule(ctx, info, "配置表凭证制单人集合为空，直接跳过...");
			updateSecdule(ctx, info, "已结束...");
			return;
		}
		updateSecdule(ctx, info, "筛选公司中...");
		// TODO Auto-generated method stub
		CompanyOrgUnitCollection unitCollection = CompanyOrgUnitFactory
				.getLocalInstance(ctx).getCompanyOrgUnitCollection();// "where number='SHZL'"

		if (unitCollection.size() > 0) {
			for (int i = 0; i < unitCollection.size(); i++) {
				CompanyOrgUnitInfo orgInfo = unitCollection.get(i);
				PeriodInfo period = null;
				try {
					period = GlUtils.getCurrentPeriod(ctx, orgInfo.getId()
							.toString()); // 获取该公司当前期间
				} catch (Exception e) {
					System.out.println("获取公司" + orgInfo.getNumber() + "当前期间异常");
					continue;
				}
				String orgNum = orgInfo.getNumber();
				String periodNum = period.getNumber() + "";
				// String queryVoucher =
				// "/*dialect*/SELECT   TOP (100) PERCENT voucher.FID AS voucherId, voucher.fnumber, com.FNumber AS companyNum, peri.Fnumber AS periodNum, \n"
				// +
				// "CONCAT(config.FDescription, ':', CONVERT(varchar(100), config.FCreateTime, 20), ':',  u.fname_l2, ':', voucher.fnumber) AS uniqueKey\n"
				// + "FROM  T_GL_Voucher AS voucher LEFT OUTER JOIN\n"
				// +
				// "T_ORG_Company AS com ON voucher.FCompanyID = com.FID LEFT OUTER JOIN\n"
				// + "T_BD_Period AS peri ON voucher.FPeriodID = peri.FID \n"
				// +
				// "left OUTER join T_AUT_CreatorAutoSumitConfig AS config ON voucher.FCreatorID = config.FVoucherUserID\n"
				// +
				// "left OUTER join t_pm_user u on config.FVoucherUserID = u.fid\n"
				// +
				// "WHERE   (voucher.FBizStatus = 0) AND voucher.FCreatorID IN ("
				// + userIDCondition
				// + ")\n"
				// + "AND com.FNumber = '"
				// + orgNum
				// + "' and peri.Fnumber = '"
				// + periodNum
				// + "'\n"
				// + "ORDER BY uniqueKey ASC";
				String queryVoucher = "/*dialect*/select * from manualSubmitVocuher_view \n"
						+ "where voucherCreatorID IN ("
						+ userIDCondition
						+ ")\n"
						+ "AND companyNum = '"
						+ orgNum
						+ "' and periodNum = '"
						+ periodNum
						+ "'\n"
						+ "ORDER BY uniqueKey ASC";
				System.out.println(queryVoucher);
				submitVoucher(ctx, info, queryVoucher, orgNum, periodNum);
			}
		}
	}

	private void submitVoucher(Context ctx,
			VoucherThreadRecordsInfo recordInfo, String queryVoucher,
			String orgNum, String periodNum) throws EASBizException,
			BOSException {
		IVoucher voucherInstance = VoucherFactory.getLocalInstance(ctx);
		StringBuffer sbMsgSuccess = new StringBuffer("成功凭证ID：\n");
		StringBuffer sbMsgError = new StringBuffer("失败凭证号：\n");
		// String queryVoucher = "select voucherId from autoSubmitVocuher_view "
		// +
		//"where companyNum = '"+orgInfo.getNumber()+"' and periodNum = '"+period
		// .getNumber()+"' order by uniqueKey asc";
		// System.out.println("查询凭证Sql================:"+queryVoucher);
		try {
			int successCount = 0;
			int failedCount = 0;
			CoreBaseCollection baseCollection = new CoreBaseCollection();
			IRowSet rs = DbUtil.executeQuery(ctx, queryVoucher);
			int total = rs.size(), index = 0;
			updateSecdule(ctx, recordInfo, "查询凭证" + orgNum + "组织下的凭证结束，总共"
					+ total + "条...");
			if (total == 0) {
				// updateSecdule(ctx, recordInfo, "凭证数量为0，跳过" + orgNum +
				// "组织...");
				return;
			}
			// 向下取整数
			int num1 = (int) Math.floor(new BigDecimal(total).divide(
					new BigDecimal(4)).doubleValue());
			long timeBegin = System.currentTimeMillis();
			SelectorItemCollection sic = new SelectorItemCollection();
			sic.add(new SelectorItemInfo("creator"));
			if (rs != null) {
				UserInfo creator = null;
				while (rs.next()) {
					index++;
					updateThreadField(ctx, recordInfo, "simpleName", "详细进度："
							+ index + "/" + total);
					if (index == 1 && index != total) {
						updateSecdule(ctx, recordInfo, "提交" + orgNum
								+ "组织下的凭证进度1%...");
					} else if (index == num1) {
						updateSecdule(ctx, recordInfo, "提交" + orgNum
								+ "组织下的凭证进度25%...");
					} else if (index == num1 * 2) {
						updateSecdule(ctx, recordInfo, "提交" + orgNum
								+ "组织下的凭证进度50%...");
					} else if (index == num1 * 3) {
						updateSecdule(ctx, recordInfo, "提交" + orgNum
								+ "组织下的凭证进度75%...");
					} else if (index == total) {
						updateSecdule(ctx, recordInfo, "提交" + orgNum
								+ "组织下的凭证进度100%...");
					}
					String voucherId = rs.getString("voucherId");
					String voucherNum = "";
					try {
						// if
						// ("0PpTX5d4QzWT+T7rI18vJCZS4B4=".equals(voucherId)){
						VoucherCollection collection = voucherInstance
								.getVoucherCollection("where id = '"
										+ voucherId + "'");
						if (collection.size() > 0) {
							creator = collection.get(0).getHandler();
							voucherNum = collection.get(0).getNumber();
						}

						// 提交前指定现金流量
						saveCashFlow(ctx, voucherId);
						voucherInstance.submitVoucher(new ObjectUuidPK(BOSUuid
								.read(voucherId))); // 凭证提交

						// 提交完成后更新制单人(提交人)为原制单人
						VoucherCollection voucherCollection = voucherInstance
								.getVoucherCollection("where id = '"
										+ voucherId + "'");
						if (voucherCollection.size() > 0) {
							VoucherInfo voucherInfo = voucherCollection.get(0);
							voucherInfo.setCreator(creator);
//							baseCollection.add(voucherInfo);
							voucherInstance.updatePartial(voucherInfo, sic);
						}
						sbMsgSuccess.append(voucherId).append(";");
						successCount++;
					} catch (Exception e) {
						System.out.println(voucherNum + "失败原因："
								+ e.getMessage());
						sbMsgError.append(voucherNum).append("失败原因：").append(
								e.getMessage()).append(";");
						failedCount++;
					}
				}
			}
			long timeEnd = System.currentTimeMillis();

			updateSecdule(ctx, recordInfo, "提交" + orgNum + "组织下的凭证耗时"
					+ (int) ((timeEnd - timeBegin) / 60000) + "分钟...");
//			updateSecdule(ctx, recordInfo, "更新" + orgNum + "组织刚提交的凭证的制单人...");
			// 更新制单人
//			try {
//				voucherInstance.updateBatchData(baseCollection);
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
			updateSecdule(ctx, recordInfo, orgNum + "组织下的凭证已全部提交，记录日志...");
		} catch (SQLException e) {
			throw new EASBizException(new NumericExceptionSubItem("执行查询凭证ID",
					"查询公司'" + orgNum + "'凭证异常:'" + e.getMessage() + "'"));
		}
	}

	/**
	 * 凭证自动提交
	 */
	protected void _autoSubmitVoucher(Context ctx) throws BOSException,
			EASBizException {
		// 查询所有公司
		CompanyOrgUnitCollection unitCollection = CompanyOrgUnitFactory
				.getLocalInstance(ctx).getCompanyOrgUnitCollection();// "where number='SHZL'"
		IVoucher voucherInstance = VoucherFactory.getLocalInstance(ctx);

		if (unitCollection.size() > 0) {
			for (int i = 0; i < unitCollection.size(); i++) {
				CompanyOrgUnitInfo orgInfo = unitCollection.get(i);
				PeriodInfo period = null;
				try {
					period = GlUtils.getCurrentPeriod(ctx, orgInfo.getId()
							.toString()); // 获取该公司当前期间
				} catch (Exception e) {
					System.out.println("获取公司" + orgInfo.getNumber() + "当前期间异常");
					continue;
				}
				StringBuffer sbMsgSuccess = new StringBuffer("成功凭证ID：\n");
				StringBuffer sbMsgError = new StringBuffer("失败凭证号：\n");
				String queryVoucher = "select voucherId from autoSubmitVocuher_view "
						+ "where companyNum = '"
						+ orgInfo.getNumber()
						+ "' and periodNum = '"
						+ period.getNumber()
						+ "' order by uniqueKey asc";

				System.out.println("查询凭证Sql================:" + queryVoucher);
				try {
					int successCount = 0;
					int failedCount = 0;
					CoreBaseCollection baseCollection = new CoreBaseCollection();
					IRowSet rs = DbUtil.executeQuery(ctx, queryVoucher);
					if (rs != null) {
						UserInfo creator = null;
						while (rs.next()) {
							String voucherId = rs.getString("voucherId");
							String voucherNum = "";
							try {
								// if ("0PpTX5d4QzWT+T7rI18vJCZS4B4=".equals(
								// voucherId)){
								VoucherCollection collection = voucherInstance
										.getVoucherCollection("where id = '"
												+ voucherId + "'");
								if (collection.size() > 0) {
									creator = collection.get(0).getHandler();
									voucherNum = collection.get(0).getNumber();
								}

								// 提交前指定现金流量
								saveCashFlow(ctx, voucherId);
								voucherInstance.submitVoucher(new ObjectUuidPK(
										BOSUuid.read(voucherId))); // 凭证提交

								// 提交完成后更新制单人(提交人)为原制单人
								VoucherCollection voucherCollection = voucherInstance
										.getVoucherCollection("where id = '"
												+ voucherId + "'");
								if (voucherCollection.size() > 0) {
									VoucherInfo voucherInfo = voucherCollection
											.get(0);
									voucherInfo.setCreator(creator);
									baseCollection.add(voucherInfo);
								}
								sbMsgSuccess.append(voucherId).append(";");
								successCount++;
								// }
							} catch (Exception e) {
								System.out.println(voucherNum + "失败原因："
										+ e.getMessage());
								sbMsgError.append(voucherNum).append("失败原因：")
										.append(e.getMessage()).append(";");
								failedCount++;
							}
						}
					}
					// 更新制单人
					try {
						voucherInstance.updateBatchData(baseCollection);
					} catch (Exception e) {
						e.printStackTrace();
					}
					String msg = "自动提交凭证记录:本次提交公司" + orgInfo.getNumber() + ","
							+ orgInfo.getName() + ",期间" + period + ",提交成功"
							+ successCount + "条,失败" + failedCount + "条";
					CommonUtilFacadeFactory.getLocalInstance(ctx).addLog(
							this.INTERFACE_TYPE,
							null,
							msg,
							sbMsgSuccess.append("\n").append(sbMsgError)
									.toString(), failedCount == 0, null);
				} catch (SQLException e) {
					throw new EASBizException(new NumericExceptionSubItem(
							"执行查询凭证ID", "查询公司'" + orgInfo.getNumber()
									+ "'凭证异常:'" + e.getMessage() + "'"));
				}
			}
		}
	}

	/**
	 * 指定现金流量
	 * 
	 * @param ctx
	 * @param voucherId
	 * @throws Exception
	 */
	protected void saveCashFlow(Context ctx, String voucherId) throws Exception {
		// 凭证
		VoucherInfo voucherInfo = null;
		IVoucher voucher = VoucherFactory.getLocalInstance(ctx);
		IVoucherEntry voucherEntry = VoucherEntryFactory.getLocalInstance(ctx);
		VoucherCollection voucherCollection = voucher
				.getVoucherCollection("select *,entries.*,entries.account.*,entries.account.lenderMainCashFlowItem.*,entries.account.borrowerMainCashFlowItem.* where id = '"
						+ voucherId + "'");
		if (voucherCollection.size() > 0 && voucherCollection.get(0) != null) {
			voucherInfo = voucherCollection.get(0);
		}
		DecimalFormat decimalFormat = new DecimalFormat("#.00");
		VoucherEntryCollection voucherEntries = voucherInfo.getEntries();
		Map<String, CashFlowItemInfo> cashFlowItemMap = new HashMap<String, CashFlowItemInfo>();
		for (int i = 0; voucherEntries != null && i < voucherEntries.size(); i++) {
			VoucherEntryInfo voucherEntryInfo = voucherEntries.get(i);
			// if (entryInfo.get("oppAccount") == null) {
			// // 对方科目为空异常处理
			// logger.error("单据" + billInfo.get("number") + "第" +
			// entryInfo.get("seq") + "分录没有对方科目信息，无法自动生成凭证现金流");
			// return;
			// }
			// String keyValue = ((IObjectValue)
			// entryInfo.get("oppAccount")).get("number") + "-" +
			// decimalFormat.format(entryInfo.get("amount"));
			String keyValue = decimalFormat.format(voucherEntryInfo
					.getOriginalAmount());
			if (voucherEntryInfo.getAccount() != null
					&& !(voucherEntryInfo.getAccount().isIsCash())
					&& !(voucherEntryInfo.getAccount().isIsBank())) {
				EntryDC entryDC = voucherEntryInfo.getEntryDC();
				// if
				//(BalanceDirectionEnum.CREDIT.equals(voucherEntryInfo.getAccount
				// ().getDC()) ) {
				if (EntryDC.CREDIT.equals(entryDC)) {
					CashFlowItemInfo lenderMainCashFlowItem = voucherEntryInfo
							.getAccount().getLenderMainCashFlowItem();
					if (lenderMainCashFlowItem == null) {
						continue;
					}
					cashFlowItemMap.put(keyValue, lenderMainCashFlowItem);
				} else {
					CashFlowItemInfo borrowerMainCashFlowItem = voucherEntryInfo
							.getAccount().getBorrowerMainCashFlowItem();
					if (borrowerMainCashFlowItem == null) {
						continue;
					}
					cashFlowItemMap.put(keyValue, borrowerMainCashFlowItem);
				}
			}
		}

		// 检验次凭证是否是需要凭证的指定现金流
		CashflowFlag flag = com.kingdee.eas.fi.gl.CashFlowUtils
				.computeCashflowFlag(voucherInfo);
		if (!(CashflowFlag.NONE.equals(flag))) {
			CashflowRecordCollection cashFlowRecords = new CashflowRecordCollection();
			VoucherEntryInfo cashVoucherInfo = null;

			for (int i = 0; i < voucherEntries.size(); i++) {
				VoucherEntryInfo voucherEntryInfo = voucherEntries.get(i);
				if (voucherEntryInfo.getAccount() != null
						&& !(voucherEntryInfo.getAccount().isIsCash())
						&& !(voucherEntryInfo.getAccount().isIsBank())) {
					// String companyKeyValue =
					// voucherEntryInfo.getAccount().getNumber() + "-" +
					// decimalFormat
					// .format(voucherEntryInfo.getOriginalAmount());
					String companyKeyValue = decimalFormat
							.format(voucherEntryInfo.getOriginalAmount());
					if (!cashFlowItemMap.containsKey(companyKeyValue)) {
						continue;
					}
					for (int j = 0; j < voucherEntries.size(); j++) {
						VoucherEntryInfo voucherEntryInfo2 = voucherEntries
								.get(j);
						String amountKey = decimalFormat
								.format(voucherEntryInfo2.getOriginalAmount());
						if (voucherEntryInfo2.getAccount() != null
								&& (voucherEntryInfo2.getAccount().isIsCash() || voucherEntryInfo2
										.getAccount().isIsBank())) {
							cashVoucherInfo = voucherEntryInfo2;
							break;
						}
					}

					if (cashVoucherInfo != null) {
						CashFlowItemInfo cashFlowItemInfo = cashFlowItemMap
								.get(companyKeyValue);
						// 获取对应的系数
						int primaryCoefficient = getPrimaryCoefficient(
								cashVoucherInfo.getEntryDC(), cashFlowItemInfo);
						// //转换对应的金额数据
						// BigDecimal multiplyCoefficient =
						// BigDecimal.valueOf(primaryCoefficient
						// ).multiply(entryDc);
						CashflowRecordInfo cashflowInfo = new CashflowRecordInfo();
						cashflowInfo.setSeq(0);
						cashflowInfo.setOppAccount(voucherEntryInfo
								.getAccount());
						cashflowInfo
								.setCurrency(voucherEntryInfo.getCurrency());
						cashflowInfo.setAccount(cashVoucherInfo.getAccount());
						cashflowInfo.setItemFlag(ItemFlag.PRIMARY);
						cashflowInfo.setEntryDC(cashVoucherInfo.getEntryDC());
						cashflowInfo.setOriginalAmount(voucherEntryInfo
								.getOriginalAmount());
						cashflowInfo.setLocalAmount(voucherEntryInfo
								.getLocalAmount());
						cashflowInfo.setReportingAmount(voucherEntryInfo
								.getLocalAmount());
						cashflowInfo.setPrimaryItem(cashFlowItemMap
								.get(companyKeyValue));
						cashflowInfo.setPrimaryCoefficient(primaryCoefficient);
						cashflowInfo.setVoucher(voucherInfo);
						cashflowInfo.setSupplementaryItem(null);
						// cashflowInfo.setType(CashflowTypeEnum.getEnum(
						// cashFlowItemInfo.getInt("type")));
						cashflowInfo
								.setType(com.kingdee.eas.fi.gl.CashflowTypeEnum.OUT); // 默认外部

						// 设置
						// AssistantHGInfo hg = new AssistantHGInfo();
						// if(orgid != "" ){
						// hg = getCompany(ctx, orgid);
						// }
						//					      
						// if(hg != null ){
						// cashflowInfo.setAssGrp(hg);
						// }
						// 银行现金科目分录行
						cashflowInfo.setEntry(cashVoucherInfo);
						cashflowInfo.setOpposingAccountEntry(voucherEntryInfo);
						cashFlowRecords.add(cashflowInfo);

						Map mapParam = new HashMap();
						mapParam.put("vchid", voucherInfo.getId().toString());
						mapParam.put("vch", voucherInfo);
						mapParam.put("cfReq", "true");
						CashflowRecordFactory.getLocalInstance(ctx)
								.saveCashflowCols(cashFlowRecords, mapParam);
					}

				}
			}

		}
	}

	/**
	 * 获取主表金额系数（只处理现金银行一借多贷或一贷多借场景）
	 * <p>
	 * 现金科目【借】,现金流【流出】 = -1
	 * </p>
	 * <p>
	 * 现金科目【贷】,现金流【流入】 = -1
	 * </p>
	 * <p>
	 * 现金科目【借】,现金流【流入】 = 1
	 * </p>
	 * <p>
	 * 现金科目【贷】,现金流【流出】 = 1
	 * </p>
	 * 
	 * @param editData
	 * @param cashflowItem
	 * @return
	 */
	protected static int getPrimaryCoefficient(EntryDC entryDc,
			CashFlowItemInfo cashflowItem) {
		CashFlowDirection cfDc = cashflowItem.getDirection();
		if (EntryDC.DEBIT.compareTo(entryDc) == 0
				&& CashFlowDirection.OUT.compareTo(cfDc) == 0) {// 借
			// 流出
			// -
			// 1
			return -1;
		} else if (EntryDC.CREDIT.compareTo(entryDc) == 0
				&& CashFlowDirection.IN.compareTo(cfDc) == 0) {// 贷
			// 流入
			// -
			// 1
			return -1;
		} else if (EntryDC.DEBIT.compareTo(entryDc) == 0
				&& CashFlowDirection.IN.compareTo(cfDc) == 0) {// 借
			// 流入
			// 1
			return 1;
		} else if (EntryDC.CREDIT.compareTo(entryDc) == 0
				&& CashFlowDirection.OUT.compareTo(cfDc) == 0) {// 贷
			// 流出
			// 1
			return 1;
		}
		return 0;
	}

	@Override
	protected void _threadExec(Context ctx, Set configIds) throws BOSException,
			EASBizException {
		// TODO Auto-generated method stub
		initParams(ctx);
		regThread(ctx, configIds);
		// fun(ctx, configIds);
		try {
			funSingle(ctx, configIds);
		} catch (InterruptedException e) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"运行失败，请联系管理员！" + e.getMessage()));
		}
	}

	private void initParams(Context ctx) throws EASBizException, BOSException {
		ParamInfo paramInfo = ParamManager.getParamByNumber(ctx,
				"VOUCHER_ISLOG");
		if (paramInfo == null
				|| StringUtils.isEmpty(paramInfo.getDefaultValue())) {

		} else {
			this.isLog = Boolean.valueOf(paramInfo.getDefaultValue());
		}
	}

	private void regThread(Context ctx, Set configIds) throws BOSException,
			EASBizException {
		// TODO Auto-generated method stub
		IVoucherThreadRecords instance = VoucherThreadRecordsFactory
				.getLocalInstance(ctx);
		VoucherThreadRecordsCollection col = instance
				.getVoucherThreadRecordsCollection("where state = '运行中'");
		if (col != null && col.size() > 0) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"已存在手动操作的凭证提交事务，请等该事务结束后再做操作！"));
		}
		VoucherThreadRecordsInfo billInfo = new VoucherThreadRecordsInfo();
		String num = "THREAD-" + String.valueOf(System.currentTimeMillis());
		ctx.put("threadNum", num);
		billInfo.setNumber(num);
		billInfo.setOperateTime(new Date());
		billInfo.setOperator(UserFactory.getLocalInstance(ctx).getUserByID(
				ctx.getCaller()));
		Set<String> tempSet = new HashSet<String>();
		EntityViewInfo evi = new EntityViewInfo();
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("voucherUser.name"));
		evi.setSelector(sic);
		if (configIds != null) {
			FilterInfo filter = new FilterInfo();
			filter.getFilterItems().add(
					new FilterItemInfo("id", configIds, CompareType.INCLUDE));
			evi.setFilter(filter);
		}
		CreatorAutoSumitConfigCollection colTemp = null;
		try {
			colTemp = CreatorAutoSumitConfigFactory.getLocalInstance(ctx)
					.getCreatorAutoSumitConfigCollection(evi);
		} catch (BOSException e) {
			e.printStackTrace();
		}
		if (colTemp == null) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"凭证制单人配置表未维护数据，无法筛选对应的凭证数据！"));
		}
		for (int i = 0; i < colTemp.size(); i++) {
			tempSet.add(colTemp.get(i).getVoucherUser().getName());
		}
		billInfo.setName("提交" + tempSet.toString() + "暂存凭证");
		billInfo.setState("运行中");
		instance.addnew(billInfo);
	}

	private void cancelThread(Context ctx, VoucherThreadRecordsInfo info,
			String state) {
		// updateSecdule(ctx, info, state);
		IVoucherThreadRecords instance;
		try {
			instance = VoucherThreadRecordsFactory.getLocalInstance(ctx);
			info.setState(state);
			info.setEndTime(new Date());
			SelectorItemCollection sic = new SelectorItemCollection();
			sic.add(new SelectorItemInfo("state"));
			sic.add(new SelectorItemInfo("endTime"));
			instance.updatePartial(info, sic);
			if (!executor.isShutdown()) {
				executor.shutdown();
			}
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private void updateSecdule(Context ctx, VoucherThreadRecordsInfo info,
			String content) {
		if (StringUtils.isEmpty(content)) {
			return;
		}
		if (!this.isLog) {
			// 如果不需要记录详细日志
			System.out.println(content);
			return;
		}
		String details = info.getDetails() == null ? "" : info.getDetails();
		String newDetails = sdf.format(new Date()) + ":" + content + "\n"
				+ details;
		if (newDetails.length() > 2000) {
			newDetails = newDetails.substring(0, 2000);
		}
		updateThreadField(ctx, info, "details", newDetails);
	}

	private void updateThreadField(Context ctx, VoucherThreadRecordsInfo info,
			String field, Object value) {
		IVoucherThreadRecords instance;
		try {
			instance = VoucherThreadRecordsFactory.getLocalInstance(ctx);
			info.put(field, value);
			SelectorItemCollection sic = new SelectorItemCollection();
			sic.add(new SelectorItemInfo(field));
			instance.updatePartial(info, sic);
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void mainFun(Context ctx, Set configIds){
		VoucherThreadRecordsInfo recordsInfo = null;
		try {
			IVoucherThreadRecords instance = VoucherThreadRecordsFactory
					.getLocalInstance(ctx);
			Object threadNum = ctx.get("threadNum");
			VoucherThreadRecordsCollection col = instance
					.getVoucherThreadRecordsCollection("where number = '"
							+ threadNum + "'");
			if (col != null && col.size() == 1) {
				long threadID = Thread.currentThread().getId();
				recordsInfo = col.get(0);
				updateThreadField(ctx, recordsInfo, "description",
						threadID);
				updateSecdule(ctx, recordsInfo, "已开始");
				updateSecdule(ctx, recordsInfo, "构造凭证制单人ID中...");
				StringBuffer tempSB = new StringBuffer();
				EntityViewInfo evi = new EntityViewInfo();
				SelectorItemCollection sic = new SelectorItemCollection();
				sic.add(new SelectorItemInfo("voucherUser.id"));
				evi.setSelector(sic);
				if (configIds != null) {
					FilterInfo filter = new FilterInfo();
					filter.getFilterItems().add(
							new FilterItemInfo("id", configIds,
									CompareType.INCLUDE));
					evi.setFilter(filter);
				}
				CreatorAutoSumitConfigCollection colTemp = null;
				try {
					colTemp = CreatorAutoSumitConfigFactory
							.getLocalInstance(ctx)
							.getCreatorAutoSumitConfigCollection(evi);
				} catch (BOSException e) {
					e.printStackTrace();
				}
				if (colTemp != null) {
					for (int i = 0; i < colTemp.size(); i++) {
						tempSB.append("'").append(
								colTemp.get(i).getVoucherUser().getId()
										.toString()).append("',");
					}
					String con = tempSB.toString().substring(0,
							tempSB.toString().length() - 1);
					updateSecdule(ctx, recordsInfo, "构造凭证制单人ID结束："
							+ con + "...");
					munalSubmitVoucher(ctx, recordsInfo, con);
				} else {
					updateSecdule(ctx, recordsInfo,
							"构造凭证制单人ID结束，未找到对应的用户配置...");
				}
				updateSecdule(ctx, recordsInfo, "已结束");
				cancelThread(ctx, recordsInfo, "已结束");
			}

		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			updateSecdule(ctx, recordsInfo, e.getMessage());
			updateSecdule(ctx, recordsInfo, "已结束");
			cancelThread(ctx, recordsInfo, "已挂起");
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			updateSecdule(ctx, recordsInfo, e.getMessage());
			updateSecdule(ctx, recordsInfo, "已结束");
			cancelThread(ctx, recordsInfo, "已挂起");
		}
	}
	
	public void funSingle(final Context ctx, final Set configIds)
			throws InterruptedException {
		new Thread() {
			@Override
			public void run() {
				mainFun(ctx, configIds);
			}
		}.start();
	}

	/**
	 * 执行方法-多线程形式
	 * 
	 * @param ctx
	 * @throws Exception
	 */
	public void fun(final Context ctx, final Set configIds) {
		executor.submit(new Runnable() {
			public void run() {
				mainFun(ctx, configIds);
			}
		});
	}

	@Override
	protected void _threadForbid(Context ctx, String threadNum)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		// Set<Thread> threadSet = Thread.getAllStackTraces().keySet();
		IVoucherThreadRecords instance = VoucherThreadRecordsFactory
				.getLocalInstance(ctx);
		VoucherThreadRecordsInfo recordsInfo = instance
				.getVoucherThreadRecordsCollection(
						"select state where id = '" + threadNum + "'").get(0);
		// for (Thread t : threadSet) {
		// String name = t.getName();
		// long id = t.getId();
		// if (id == Long.valueOf(description)) {
		// State state = t.getState();
		// ThreadGroup threadGroup = t.getThreadGroup();
		// try {
		// t.sleep(1000);
		// } catch (InterruptedException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// }
		// t.stop();
		// }
		// }
		String state = recordsInfo.getState();
		if (state == null || "运行中".equals(state)) {
			recordsInfo.setState("已挂起");
			SelectorItemCollection sic = new SelectorItemCollection();
			sic.add(new SelectorItemInfo("state"));
			instance.updatePartial(recordsInfo, sic);
		} else {
			throw new EASBizException(new NumericExceptionSubItem("",
					"只可以挂起运行中的执行事务"));
		}
	}

	private String getIndexOfArr(String element, String[] arr) {
		String indexStr = "999";
		for (int i = 1; i <= arr.length; i++) {
			if (element.equals(arr[i - 1])) {
				String temp = "000000" + i;
				indexStr = temp.substring(temp.length() - 3);
				return indexStr;
			}
		}
		return indexStr;

	}

	@Override
	protected void _setSort(Context ctx, String IDs) throws BOSException,
			EASBizException {
		// TODO Auto-generated method stub
		String[] idsArr = JSONObject.parseObject(IDs, String[].class);
		ICreatorAutoSumitConfig instance = CreatorAutoSumitConfigFactory
				.getLocalInstance(ctx);
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("description"));
		CreatorAutoSumitConfigCollection collection = instance
				.getCreatorAutoSumitConfigCollection("select voucherUser.id");
		for (int i = 0; i < collection.size(); i++) {
			CreatorAutoSumitConfigInfo configInfo = collection.get(i);
			String id = configInfo.getVoucherUser().getId().toString();
			configInfo.setDescription(getIndexOfArr(id, idsArr));
			instance.updatePartial(configInfo, sic);
		}
	}
}