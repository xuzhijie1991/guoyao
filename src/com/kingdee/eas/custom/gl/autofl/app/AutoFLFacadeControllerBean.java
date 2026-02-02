package com.kingdee.eas.custom.gl.autofl.app;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.bills.IRebateShare;
import com.kingdee.eas.custom.bills.RebateShareFactory;
import com.kingdee.eas.custom.bills.RebateShareInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryFactory;
import com.kingdee.eas.custom.bills.RevVerifyFactory;
import com.kingdee.eas.custom.bills.RevVerifyInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageInfo;
import com.kingdee.eas.custom.businessbills.IActProVoucher;
import com.kingdee.eas.custom.businessbills.ITenantContract;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.autofl.AutoFLFacadeFactory;
import com.kingdee.eas.custom.util.RefreshVoucherUtil;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class AutoFLFacadeControllerBean extends
		AbstractAutoFLFacadeControllerBean {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.autofl.app.AutoFLFacadeControllerBean");

	private String INTERFACE_TYPE = "返利分摊后台事务";

	protected String _test(Context ctx, String param) throws BOSException {
		return "返利分摊自动化测试，参数：" + param;
	}

	protected String _autoFunction(Context ctx) throws BOSException,
			EASBizException {
		System.out.println("返利分摊自动化任务开始__________________________");
		// String queryCompany =
		// "/*dialect*/select FID, fname_l2 from T_ORG_Company where fnumber = 'SHZL'"
		// ;
		// IRowSet rowSet = null;
		// try {
		// rowSet = DbUtil.executeQuery(ctx, queryCompany);
		// }catch (BOSException e) {
		// throw new EASBizException(new
		// NumericExceptionSubItem("","获取财务组织出错"));
		// }
		//
		// try {
		// while (rowSet.next()) {
		// try{
		// String companyId = rowSet.getString("FID");
		// String companyName = rowSet.getString("fname_l2");
		// System.out.println("正在返利分摊，公司：" + companyName);
		// autoFL(ctx, companyId);
		// } catch ( Exception e ) {
		// logger.error("返利分摊自动化失败：" + e.getMessage());
		// }
		// }
		// } catch (SQLException e) {
		// return "返利分摊自动化失败：" + e.getMessage();
		// }
		// 第二版本
		/**
		 * 1：查询中间表数据，根据起租日开始时间升序，选择第一条数据，并且判断是否已经完成 2：如果已完成，则删除该数据，并且选第二条数据
		 * 3：如果未完成，则事务结束
		 */
		// try {
		// flSecondVsersion(ctx);
		// } catch (SQLException e) {
		// // TODO Auto-generated catch block
		// System.out.println("返利分摊自动化任务异常__________________________" +
		// e.getMessage());
		// e.printStackTrace();
		// }
		// 第三版本
		/**
		 * 查询后台事务监控表是否存在返利分摊自动化事务
		 */
		try {
			flThirdVersion(ctx);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("返利分摊自动化任务异常__________________________"
					+ e.getMessage());
			e.printStackTrace();
		}

		System.out.println("返利分摊自动化任务结束__________________________");
		return null;
	}

	private void flThirdVersion(Context ctx) throws BOSException, SQLException,
			EASBizException {
		System.out
				.println("flThirdVersion.begin_________________________________");
		// 查询失败的合同记录单号
		String sqlRecord = "/*dialect*/select FRequestMsg from T_BAS_CommonLog where FStatus = 20 and fname_l2 = '"
				+ this.INTERFACE_TYPE + "'";
		IRowSet rowSetRecord = DbUtil.executeQuery(ctx, sqlRecord);
		Set<String> errorBillIDSet = new HashSet<String>();
		while (rowSetRecord.next()) {
			String contractIDTemp = rowSetRecord.getString("FRequestMsg");
			if (!StringUtils.isEmpty(contractIDTemp)) {
				errorBillIDSet.add(contractIDTemp);
			}
		}
		String sql = "/*dialect*/select * from T_JOB_INST where ftitle like '返利分摊自动化%' and fstate in ('Running', 'Created')";
		IRowSet rowSet = DbUtil.executeQuery(ctx, sql);
		if (rowSet.size() == 1) {
			// 如果后台任务没有返利分摊正在运行中的，则跑一条数据
			String queryCompany = "/*dialect*/select FID, fname_l2 from T_ORG_Company";
			System.out
					.println("flThirdVersion.queryCompany_________________________");
			rowSet = DbUtil.executeQuery(ctx, queryCompany);
			boolean isSuccess = true;
			StringBuffer sbMsg = new StringBuffer();
			while (rowSet.next()) {
				String companyId = rowSet.getString("FID");
				PeriodInfo curPeriod = null;
				try {
					curPeriod = GlUtils.getCurrentPeriod(ctx, companyId);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					System.out.println("组织ID'" + companyId + "',获取期间出错!");
					continue;
				}

				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				String data1 = "", data2 = "";
				// 当前会计期间的开始日期
				Date beginDate = curPeriod.getBeginDate();
				// 当前会计期间的结束日期
				Date endDate = curPeriod.getEndDate();
				data1 = dateFormat.format(beginDate);
				data2 = dateFormat.format(endDate);

				sql = "/*dialect*/select * from (select a.fid contractId, a.fnumber contractNum, a.cfisNotShare, b.cFisRefVoucher, \n"
						+ "b.fid rebateShareId, a.CFStartDate startDate \n"
						+ "from CT_BUS_TenantContract a\n"
						+ "LEFT OUTER JOIN CT_BIL_RebateShare AS b\n"
						+ "ON a.FID = b.CFContractNoID\n"
						+ "where a.CFRebate is not null and a.CFRebate > 0\n"
						+ "and CONVERT(varchar(100), a.cfstartDate, 23) >= '"
						+ data1
						+ "'\n"
						+ "and CONVERT(varchar(100), a.cfstartDate, 23) <= '"
						+ data2
						+ "'\n"
						+ "and a.cfisLast = 1 \n"
						+ "AND a.cfstatus = '2'\n"
						+ "AND (a.cfisNotShare = 0 OR (a.cfisNotShare IS NULL)) \n"
						+ "AND a.CFCompanyID = '"
						+ companyId
						+ "'\n"
						+ "union all\n"
						+ "select a.fid contractId, a.fnumber contractNum, a.cfisNotShare, b.cFisRefVoucher, \n"
						+ "b.fid rebateShareId, a.CFStartDate startDate \n"
						+ "from CT_BUS_TenantContract a\n"
						+ "LEFT OUTER JOIN CT_BIL_RebateShare AS b\n"
						+ "ON a.FID = b.CFContractNoID\n"
						+ "where CONVERT(varchar(100), a.cfstartDate, 23) >= '"
						+ data1
						+ "'\n"
						+ "and CONVERT(varchar(100), a.cfstartDate, 23) <= '"
						+ data2
						+ "'\n"
						+ "and a.cfisLast = 1 \n"
						+ "AND a.cfstatus = '2'\n"
						+ "AND (b.cFisRefVoucher = 0 OR (b.cFisRefVoucher IS NULL)) \n"
						+ "AND a.cfisNotShare = 1 \n"
						+ "AND a.CFCompanyID = '"
						+ companyId + "') a \n" + "order by a.startDate";
				System.out.println("查询需要返利分摊的合同SQL：____________________" + sql);
				// try {
				IRowSet rowSetTemp = DbUtil.executeQuery(ctx, sql);
				int size = rowSetTemp.size();
				System.out.println("查询总数：" + size);
				while (rowSetTemp.next()) {
					String contractNum = rowSetTemp.getString("contractNum");
					String isNotShare = rowSetTemp.getString("cfisNotShare");
					String isRefVoucher = rowSetTemp
							.getString("cFisRefVoucher");
					String contractID = rowSetTemp.getString("contractId");
					System.out
							.println("flThirdVersion.result______________________isNotShare:"
									+ isNotShare
									+ ";isRefVoucher:"
									+ isRefVoucher
									+ ";contractID:"
									+ contractID);
					if (errorBillIDSet.contains(contractID)) {
						sbMsg.append("当前合同").append(contractNum).append(
								"存在失败事务，跳过该合同；\n");
						// 如果存在错误单据，则跳出，继续下一条
						System.out
								.println("flThirdVersion.errorBillIDSet contains contractID_________________________");
						continue;
					}
					// 判断是否核销，并且已生成预制证
					RevVerifyEntryCollection revVerifyEntryCol = RevVerifyEntryFactory
							.getLocalInstance(ctx)
							.getRevVerifyEntryCollection(
									"select parent.id, costTyoe.number, bizNumber.id where costTyoe.number in ('KXLX_8', 'KXLX_9') and bizNumber.id = '"
											+ contractID + "'");
					if (revVerifyEntryCol == null
							|| revVerifyEntryCol.size() != 1) {
						sbMsg.append("当前合同").append(contractNum).append(
								"未找到对应的返利收入/咨询费的收款核销明细数据，或者存在多条数据，跳过该合同；\n");
						System.out
								.println("flThirdVersion.revVerifyInfoCol not contains contractID_________________________");
						continue;
					}
					// 如果存在核销数据，判断当前核销数据是否生成对应的预制证
					RevVerifyInfo revVerifyInfo = revVerifyEntryCol.get(0).getParent();
					if (revVerifyInfo == null || revVerifyInfo.getId() == null) {
						sbMsg.append("当前合同").append(contractNum).append(
						"未找到对应的返利收入/咨询费的收款核销数据，或者核销数据的ID未查询到，跳过该合同；\n");
						System.out
								.println("flThirdVersion.revVerifyInfoCol not contains contractID_________________________");
						continue;
					}
					String oql = "select * where sourceBillId = '"
							+ revVerifyInfo.getId().toString() + "'";
					ActProVoucherCollection proVoucherCol = ActProVoucherFactory
							.getLocalInstance(ctx).getActProVoucherCollection(
									oql);
					if (proVoucherCol == null || proVoucherCol.size() == 0) {
						sbMsg.append("当前合同").append(contractNum).append(
								"对应的返利收入/咨询费的收款核销数据未生成预制证，跳过该合同；\n");
						System.out
								.println("flThirdVersion.proVoucherCol not contains contractID_________________________");
						continue;
					}
					if ("0".equals(isNotShare)) {
						System.out
								.println("flThirdVersion.shareFL_________________________");
						// 执行返利分摊
						List<String> conIdList = new ArrayList<String>();
						conIdList.add(contractID);
						try {
							shareFL(ctx, conIdList); // 执行返利分摊方法
						} catch (Exception e) {
							isSuccess = false;
							sbMsg.append("返利分摊失败，原因：").append(e.getMessage())
									.append("\n");
							e.printStackTrace();
						}
						// refVoucher(ctx, idMap.get(contractID)); // 刷新凭证
					}
					if ("0".equals(isRefVoucher) || isRefVoucher == null) {
						System.out
								.println("flThirdVersion.refVoucher_________________________");
						// 执行返利分摊
						IRebateShare reInstance = RebateShareFactory
								.getLocalInstance(ctx);
						RebateShareInfo shareInfo = reInstance
								.getRebateShareCollection(
										"where contractNo.id = '" + contractID
												+ "'").get(0);
						if (shareInfo == null) {
							isSuccess = false;
							sbMsg.append("刷新凭证失败，原因：合同ID\"").append(contractID)
									.append("\"未查找到对应的返利数据;\n");
						} else {
							try {
								refVoucher(ctx, shareInfo.getId().toString()); // 刷新凭证
							} catch (Exception e) {
								isSuccess = false;
								sbMsg.append("刷新凭证失败，原因：").append(
										e.getMessage()).append("\n");
								e.printStackTrace();
							}
						}

					}
					// addCalLog(ctx, contractID, contractNum, isSuccess, msg);
					CommonUtilFacadeFactory.getLocalInstance(ctx).addLog(
							this.INTERFACE_TYPE, "无", contractID,
							sbMsg.toString(), isSuccess, contractNum);
					// 记录
					System.out
							.println("flThirdVersion.end_________________________________");
					return;
				}
			}
			CommonUtilFacadeFactory.getLocalInstance(ctx).addLog(
					this.INTERFACE_TYPE, "无", null,
					sbMsg.append("无返利分摊数据\n").toString(), isSuccess, null);
		} else {
			CommonUtilFacadeFactory.getLocalInstance(ctx).addLog(
					this.INTERFACE_TYPE, "无", null, "当前事务已有实例正在处理分摊数据，跳过\n",
					true, null);
		}
		System.out
				.println("flThirdVersion.end_________________________________");
	}

	// private void addCalLog(Context ctx, String contractID, String
	// contractNum,
	// boolean isSuccess, String msg) throws EASBizException, BOSException {
	// // TODO Auto-generated method stub
	// Object jobInstId = ctx.get("jobInstId");
	// String title = null;
	// if (jobInstId != null) {
	// String sql = "select ftitle from T_JOB_INST where fjobInstId = '" +
	// jobInstId.toString() + "'";
	// IRowSet rowSet = DbUtil.executeQuery(ctx, sql);
	// try {
	// if (rowSet.next()) {
	// title = rowSet.getString("ftitle");
	// }
	// } catch (SQLException e) {
	// // TODO Auto-generated catch block
	// e.printStackTrace();
	// }
	// }
	// ErrorContractBillInfo billInfo = new ErrorContractBillInfo();
	// billInfo.setContractID(contractID);
	// billInfo.setContractNum(contractNum);
	// billInfo.setIsSuccess(isSuccess);
	// billInfo.setDescription(msg);
	// billInfo.setBizDate(new Date());
	// billInfo.setJobTitle(title);
	// billInfo.setNumber("FLFT_" + String.valueOf(System.currentTimeMillis()));
	// ErrorContractBillFactory.getLocalInstance(ctx).addnew(billInfo);
	// }

	private void flfun(Context ctx, IRowSet rowSet) throws SQLException,
			EASBizException, BOSException {
		String contractID = rowSet.getString("contractID");
		System.out.println("flSecondVsersion.running__________________________"
				+ contractID);
		String isNotShare = rowSet.getString("isNotShare");
		String isRefVoucher = rowSet.getString("isRefVoucher");
		if ("0".equals(isNotShare)) {
			// 执行返利分摊
			List<String> conIdList = new ArrayList<String>();
			conIdList.add(contractID);
			Map<String, String> idMap = shareFL(ctx, conIdList); // 执行返利分摊方法
			// refVoucher(ctx, idMap.get(contractID)); // 刷新凭证
		}
		if ("0".equals(isRefVoucher)) {
			IRebateShare reInstance = RebateShareFactory.getLocalInstance(ctx);
			RebateShareInfo shareInfo = reInstance.getRebateShareCollection(
					"where contractNo.id = '" + contractID + "'").get(0);
			if (shareInfo == null) {
				throw new EASBizException(new NumericExceptionSubItem("",
						"合同ID：'" + contractID + "'未查找到对应的返利数据，无法刷新凭证"));
			}
			refVoucher(ctx, shareInfo.getId().toString()); // 刷新凭证

		}
		String sql = "update t_ct_fl set isFinished = 1 where contractID = '"
				+ contractID + "'";
		DbUtil.execute(ctx, sql);
		System.out.println("flSecondVsersion.end__________________________");
	}

	private void flSecondVsersion(Context ctx) throws BOSException,
			SQLException, EASBizException {

		// String sql =
		// "select * from T_JOB_INST where ftitle like '返利分摊自动化%' and fstate = 'Running'"
		// ;
		System.out.println("flSecondVsersion.begin__________________________");
		System.out
				.println("flSecondVsersion.queryt_ct_fl__________________________");
		String sql = "/*dialect*/select id, contractID, isNotShare, isRefVoucher, isFinished from t_ct_fl order by startDate asc";
		IRowSet rowSet = DbUtil.executeQuery(ctx, sql);
		boolean isFirstRow = true;
		if (rowSet.size() == 0) {
			System.out
					.println("flSecondVsersion.insertIntoTable__________________________");
			insertIntoTable(ctx);
			rowSet = DbUtil.executeQuery(ctx, sql);
			if (rowSet.next()) {
				flfun(ctx, rowSet);
			}
			System.out
					.println("flSecondVsersion.end__________________________");
			return;
		}
		while (rowSet.next()) {
			//
			String isFinished = rowSet.getString("isFinished");
			if ("0".equals(isFinished)) {
				if (!isFirstRow) {
					flfun(ctx, rowSet);
				}
				System.out
						.println("flSecondVsersion.end__________________________");
				return;
			} else {
				System.out
						.println("flSecondVsersion.deleteCurrentRow__________________________");
				// 删除该记录
				String id = rowSet.getString("id");
				deleteCurrentRow(ctx, id);
				isFirstRow = false;
				continue;
			}
		}
	}

	private void deleteCurrentRow(Context ctx, String id) throws BOSException {
		String sql = "delete from t_ct_fl where id = '" + id + "'";
		DbUtil.execute(ctx, sql);
	}

	private void insertIntoTable(Context ctx) throws BOSException,
			EASBizException, SQLException {
		System.out.println("insertIntoTable.begin_________________________");
		List paramsList = new ArrayList();
		String queryCompany = "/*dialect*/select FID, fname_l2 from T_ORG_Company";
		System.out
				.println("insertIntoTable.queryCompany_________________________");
		IRowSet rowSet = DbUtil.executeQuery(ctx, queryCompany);
		while (rowSet.next()) {
			String companyId = rowSet.getString("FID");
			PeriodInfo curPeriod = null;
			try {
				curPeriod = GlUtils.getCurrentPeriod(ctx, companyId);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				System.out.println("组织ID'" + companyId + "',获取期间出错!");
				continue;
			}
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
			String data1 = "", data2 = "";
			Date beginDate = curPeriod.getBeginDate();
			data1 = dateFormat.format(beginDate) + "-01";
			data2 = dateFormat.format(beginDate) + "-31";

			String sql = "/*dialect*/select a.fid contractId, a.cfisNotShare, b.cFisRefVoucher, \n"
					+ "b.fid rebateShareId, a.CFStartDate startDate \n"
					+ "from CT_BUS_TenantContract a\n"
					+ "LEFT OUTER JOIN CT_BIL_RebateShare AS b\n"
					+ "ON a.FID = b.CFContractNoID\n"
					+ "where a.CFRebate is not null and a.CFRebate > 0\n"
					+ "and CONVERT(varchar(100), a.cfstartDate, 23) >= '"
					+ data1
					+ "'\n"
					+ "and CONVERT(varchar(100), a.cfstartDate, 23) < '"
					+ data2
					+ "'\n"
					+ "and a.cfisLast = 1 \n"
					+ "AND a.cfstatus = '2'\n"
					+
					// "AND ((b.cFisRefVoucher = 0 OR (b.cFisRefVoucher IS NULL)) \n"
					// +
					"AND (a.cfisNotShare = 0 OR (a.cfisNotShare IS NULL)) \n"
					+ "AND a.CFCompanyID = '" + companyId + "' ";
			System.out.println("查询需要返利分摊的合同SQL：____________________" + sql);
			// try {
			IRowSet rowSet1 = DbUtil.executeQuery(ctx, sql);
			int size = rowSet1.size();
			System.out.println("查询总数：" + size);

			while (rowSet1.next()) {
				Object[] valObj = new Object[6];
				int isNotShare = rowSet1.getInt("cfisNotShare");
				int isRefVoucher = rowSet1.getInt("cFisRefVoucher");
				String contractId = rowSet1.getString("contractId");
				Date startDate = rowSet1.getDate("startDate");
				valObj[0] = contractId;
				valObj[1] = isNotShare;
				valObj[2] = isRefVoucher;
				valObj[3] = startDate;
				valObj[4] = 0;
				valObj[5] = BOSUuid.create("A6A86084").toString();
				paramsList.add(valObj);
			}
		}
		System.out
				.println("insertIntoTable.executeBatch_________________________");
		String sql = "insert into t_ct_fl (contractID, isNotShare, isRefVoucher, startDate, isFinished, id) values (?, ?, ?, ?, ?, ?)";
		;
		DbUtil.executeBatch(ctx, sql, paramsList);
		System.out.println("insertIntoTable.end_________________________");

	}

	/**
	 * 循环公司查询返利分摊合同并调用分摊方法
	 * 
	 * @param ctx
	 * @param companyId
	 * @throws BOSException
	 * @throws EASBizException
	 * @throws SQLException
	 */
	private void autoFL(Context ctx, String companyId) throws EASBizException,
			BOSException, SQLException {
		PeriodInfo curPeriod = null;
		curPeriod = GlUtils.getCurrentPeriod(ctx, companyId);
		if (curPeriod == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "组织ID'"
					+ companyId + "',获取期间出错!"));
		}
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
		String data1 = "", data2 = "";
		Date beginDate = curPeriod.getBeginDate();
		data1 = dateFormat.format(beginDate) + "-01";
		data2 = dateFormat.format(beginDate) + "-31";

		String sql = "/*dialect*/select a.fid contractId, a.cfisNotShare, b.cFisRefVoucher, \n"
				+ "b.fid rebateShareId \n"
				+ "from CT_BUS_TenantContract a\n"
				+ "LEFT OUTER JOIN CT_BIL_RebateShare AS b\n"
				+ "ON a.FID = b.CFContractNoID\n"
				+ "where a.CFRebate is not null and a.CFRebate > 0\n"
				+ "and CONVERT(varchar(100), a.cfstartDate, 23) >= '"
				+ data1
				+ "'\n"
				+ "and CONVERT(varchar(100), a.cfstartDate, 23) < '"
				+ data2
				+ "'\n"
				+ "and a.cfisLast = 1 \n"
				+ "AND a.cfstatus = '2'\n"
				+
				// "AND ((b.cFisRefVoucher = 0 OR (b.cFisRefVoucher IS NULL)) \n"
				// +
				"AND (a.cfisNotShare = 0 OR (a.cfisNotShare IS NULL)) \n"
				+ "AND a.CFCompanyID = '" + companyId + "' ";
		System.out.println("查询需要返利分摊的合同SQL：____________________" + sql);
		// try {
		IRowSet rowSet = DbUtil.executeQuery(ctx, sql);
		int size = rowSet.size();
		System.out.println("查询总数：" + size);

		List<String> conIdList = new ArrayList<String>();// 需要分摊的合同ID
		HashMap<String, Integer> isRefVoucherMap = new HashMap<String, Integer>();// 需要刷新凭证的合同
		String contractId = null;
		while (rowSet.next()) {
			int isNotShare = rowSet.getInt("cfisNotShare");
			int isRefVoucher = rowSet.getInt("cFisRefVoucher");
			// String rebateShareId = rowSet.getString("rebateShareId");
			if (isNotShare == 0) {
				// 分摊
				contractId = rowSet.getString("contractId");
				conIdList.add(contractId);
			}
			if (isRefVoucher == 0) {
				isRefVoucherMap.put(contractId, isRefVoucher);
			}
		}

		// 返利分摊&&刷新凭证
		// 返利分摊ID
		Map<String, String> idMap = shareFL(ctx, conIdList); // 执行返利分摊方法
		// 刷新凭证
		for (Map.Entry<String, Integer> entry : isRefVoucherMap.entrySet()) {
			String mapKey = entry.getKey();
			int mapValue = entry.getValue();
			try {
				if (idMap.containsKey(mapKey) && mapValue == 0) {
					refVoucher(ctx, idMap.get(mapKey)); // 刷新凭证
				}
			} catch (Exception e) {
				logger.error("合同ID'" + mapKey + "'，刷新凭证出错： '" + e.getMessage()
						+ "'");
			}
		}
	}

	/**
	 * 分摊
	 * 
	 * @param ctx
	 * @param conIdList
	 *            租赁合同id
	 * @return
	 * @throws EASBizException
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private Map<String, String> shareFL(Context ctx, List<String> conIdList)
			throws BOSException, EASBizException {

		System.out.println("合同[" + conIdList
				+ "]自动分摊开始_________________________");
		ITenantContract conInstance = TenantContractFactory
				.getLocalInstance(ctx);
		IRebateShare reInstance = RebateShareFactory.getLocalInstance(ctx);
		Map<String, String> hashMap = new HashMap<String, String>();
		String conId = null;
		IObjectPK objectPK = null;
		for (int i = 0; i < conIdList.size(); i++) {
			RebateShareInfo shareInfo = new RebateShareInfo();
			conId = conIdList.get(i);
			shareInfo.setIsRefVoucher(false);

			TenantContractInfo contractInfo = conInstance
					.getTenantContractInfo(new ObjectUuidPK(conId));
			shareInfo.setContractNo(contractInfo);
			shareInfo.put("share", true);
			try {
				objectPK = reInstance.save(shareInfo);
				hashMap.put(conId, objectPK.toString());
			} catch (Exception e) {
				logger.error("合同ID:" + conId + ",调用返利分摊保存方法失败:"
						+ e.getMessage());
				System.out.println("合同ID:" + conId + ",调用返利分摊保存方法失败:"
						+ e.getMessage());
			}
		}

		System.out.println("本批次合同[" + conIdList
				+ "]自动分摊结束_________________________");
		return hashMap;
	}

	/**
	 * 刷新凭证
	 * 
	 * @param ctx
	 * @param rebateShareId
	 *            返利分摊id
	 * @throws EASBizException
	 * @throws BOSException
	 */
	private void refVoucher(Context ctx, String rebateShareId)
			throws EASBizException, BOSException {
		// TODO: 待优化，避免多次查询，以及避免直接查询*
		// RebateShareFactory.getLocalInstance(ctx).refVoucher(rebateShareId);
		System.out.println("返利分摊[" + rebateShareId
				+ "]自动刷新凭证开始_________________________");
			RebateShareInfo ri = RebateShareFactory.getLocalInstance(ctx)
					.getRebateShareInfo(
							"select id, number,  contractNo.number where id='"
									+ rebateShareId + "'");
			TenantContractInfo ti = ri.getContractNo();
			ChangeManageCollection cc = ChangeManageFactory.getLocalInstance(
					ctx).getChangeManageCollection(
					"select id  where contract.number = '" + ti.getNumber()
							+ "' and description = '合同起租'");
			if (cc.size() <= 0) {
				throw new EASBizException(new NumericExceptionSubItem("", "找不到合同" + ti.getNumber() + "的起租单"));
			}
			ChangeManageInfo ci = cc.get(0);
			// CostTypeCollection costTypes =
			// CostTypeFactory.getLocalInstance(ctx
			// ).getCostTypeCollection("where number = 'KXLX_9'");
			ReceiptManagementEntryCollection collection = null;
			RevVerifyEntryCollection revVerifyEntryCollection = null;

			String assEntryId = ri.getNumber(); // 分摊的资金序列分录ID

			TenantContractAssEntryInfo ai = TenantContractAssEntryFactory
					.getLocalInstance(ctx).getTenantContractAssEntryInfo(
							"select id, eleasingId where id='" + assEntryId
									+ "'");

			if (ai.getEleasingId() != null) {
				// 返利收入对应的收款单对象
				collection = ReceiptManagementEntryFactory
						.getLocalInstance(ctx)
						.getReceiptManagementEntryCollection(
								"select id, sourceSys where planId = '"
										+ ai.getEleasingId() + "' or appId = '"
										+ ai.getId() + "'");
				// 返利收入对应的收款核销对象
				revVerifyEntryCollection = RevVerifyEntryFactory
						.getLocalInstance(ctx).getRevVerifyEntryCollection(
								"select id, parent.id where planId = '"
										+ ai.getEleasingId() + "'");
			} else {
				// 返利收入对应的收款单对象
				collection = ReceiptManagementEntryFactory
						.getLocalInstance(ctx)
						.getReceiptManagementEntryCollection(
								"select id, sourceSys where appId = '"
										+ ai.getId() + "'");
				// 返利收入对应的收款核销对象
				revVerifyEntryCollection = RevVerifyEntryFactory
						.getLocalInstance(ctx).getRevVerifyEntryCollection(
								"select id, parent.id where bizNumber.id = '"
										+ ai.getParent().getId()
										+ "' and costTyoe.number = 'KXLX_9'");
			}
			// 更新起租单
			HashSet<String> hashSetChange = new HashSet<String>();
			hashSetChange.add(ci.getId().toString());
			RefreshVoucherUtil.deleteAndCreateVoucher(hashSetChange,
					"UP_MODEL_TEMPLATE", ctx);

			// 更新收款单
			for (int i = 0; i < collection.size(); i++) {
				if (collection.get(i).getSourceSys().equals("手工新增")) {
					HashSet<String> hashSetRec = new HashSet<String>();
					hashSetRec.add(collection.get(i).getId().toString());
					RefreshVoucherUtil.deleteAndCreateVoucher(hashSetRec,
							"Eleasing_XXSK", ctx);
				}

			}
			// 更新收款核销单
			if (revVerifyEntryCollection.size() > 0) {
				for (int i = 0; i < revVerifyEntryCollection.size(); i++) {
					HashSet<String> hashSetRev = new HashSet<String>();
					hashSetRev.add(revVerifyEntryCollection.get(i).getParent()
							.getId().toString());
					RefreshVoucherUtil.deleteAndCreateVoucher(hashSetRev,
							"Eleasing_BizChage_ReceiptManagement", ctx);
				}
			}

			// 更新返利分摊记录
			ri.setIsRefVoucher(true);
			SelectorItemCollection sc = new SelectorItemCollection();
			sc.add("isRefVoucher");
			RebateShareFactory.getLocalInstance(ctx).updatePartial(ri, sc);

		
		System.out.println("返利分摊[" + rebateShareId
				+ "]自动刷新凭证开始_________________________");
	}
}