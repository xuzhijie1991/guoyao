package com.kingdee.eas.custom.gl.pwci;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import net.sf.json.JSONObject;

import org.apache.commons.collections.ListUtils;
import org.apache.log4j.Logger;

import com.itextpdf.text.log.SysoCounter;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.json.JSONException;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.account.AccountViewCollection;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogFactory;
import com.kingdee.eas.custom.commonutil.basedata.CommonLogInfo;
import com.kingdee.eas.custom.commonutil.basedata.ICommonLog;
import com.kingdee.eas.custom.commonutil.basedata.StatusEnum;
import com.kingdee.eas.custom.commonutil.facade.DBUtilsFacadeFactory;
import com.kingdee.eas.custom.gl.customer.CustomerLogFactory;
import com.kingdee.eas.custom.gl.customer.CustomerLogInfo;
import com.kingdee.eas.custom.gl.customer.ICustomerLog;
import com.kingdee.eas.custom.gl.customer.SucceedEnum;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountViewCollection;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountViewFactory;
import com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountViewInfo;
import com.kingdee.eas.custom.gl.ebd.basedata.InterfaceFieldMappingFactory;
import com.kingdee.eas.custom.gl.ebd.basedata.InterfaceFieldMappingInfo;
import com.kingdee.eas.custom.gl.pwci.dao.FHAuthenticationInfo;
import com.kingdee.eas.custom.gl.pwci.dao.FHAuthenticationUserInfo;
import com.kingdee.eas.custom.gl.pwci.dao.VoucherSubImpInfo;
import com.kingdee.eas.custom.gl.pwci.utils.DBUtils;
import com.kingdee.eas.custom.gl.pwci.utils.HttpClientToFH;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

/**
 * @author Jer
 * 
 */
public class FHIntegrationFacadeControllerBean extends
		AbstractFHIntegrationFacadeControllerBean {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.pwci.FHIntegrationFacadeControllerBean");

	private final String INTERFACE_TYPE = "丰贺凭证接口";
	private final SimpleDateFormat SDF_PERIOD_NUM = new SimpleDateFormat(
			"yyyyMM");

	private String authUrl = "", bizUrl = "", app = "", space = "",
			elementType = "", elementName = "", folderID = "";;

	private String cookie = "", userid = "";
	private Map<String, String> authParams = new HashMap<String, String>();
	
	private String requestMsg = "";
	
	private Context customCtx;

	private String prodAIS = "GY001";
	
	protected String _voucherSub(Context ctx, String json,
			String transactionCode) throws BOSException, EASBizException {
		// com.kingdee.bos.sql.KSqlUtil.decodePassword(
		// "ksqle:J2jwf2jRWCFDnd0iRcwdPu7xmmqn4wX0");
		// TODO Auto-generated method stub
		String ais = ctx.getAIS();
		if (!prodAIS.equals(ais)) {
			throw new EASBizException(new NumericExceptionSubItem("",
			"匹配到的数据中心为" + ais + "，非" + prodAIS +"，请重新调用"));
		}
		if (StringUtils.isEmpty(json)) {
			throw new EASBizException(new NumericExceptionSubItem("",
			"入参json（会计期间等）不能为空"));
		}
		if (StringUtils.isEmpty(transactionCode)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"入参transactionCode（交易码）不能为空"));
		}

		Map requestMap = new HashMap<String, String>();
		requestMap.put("json", json);
		requestMap.put("transactionCode", transactionCode);

		
		requestMsg = JSONObject.fromObject(requestMap)
		.toString();

		
		VoucherSubImpInfo vouImpInfo = null;
		try {
			JSONObject fromObject = JSONObject.fromObject(json);
			vouImpInfo = (VoucherSubImpInfo) JSONObject.toBean(fromObject,
					VoucherSubImpInfo.class);
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"传入参数格式不正确，无法解析！" + json));
		}
		if (null == vouImpInfo) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"传入参数格式不正确，无法解析！" + json));
		}

//		initCustomctx(ctx, vouImpInfo);
		
		// 校验下交易码是否已存在过
		String checkMsg = checkTransactionCodeUnique(getContext(ctx), transactionCode);
		if (null != checkMsg) {
			throw new EASBizException(new NumericExceptionSubItem("", checkMsg));
		}
		checkMsg = checkValidation(getContext(ctx), vouImpInfo);
		if (null != checkMsg) {
			throw new EASBizException(new NumericExceptionSubItem("", checkMsg));
		}

	
		String msg = null;

		// 主函数
		try {
			voucherSubEAS(getContext(ctx), vouImpInfo, transactionCode);
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			System.out.println("voucherSubEAS-----------" + e.getMessage());

			msg = e.getMessage();
		}

		String returnMsg = msg;
		boolean isMidSucceed = true;
		if (!StringUtils.isEmpty(msg)) {
			isMidSucceed = false;
		}

		// 回调丰贺接口
		String callBackMsg = callBackFH(getContext(ctx), transactionCode, isMidSucceed);

		boolean isFHSucceed = true;
		if (!StringUtils.isEmpty(callBackMsg)) {
			System.out.println("callBackFH--------------------" + callBackMsg);
			isFHSucceed = false;
		}
		// 如果插入中间表没有报错
		if (StringUtils.isEmpty(msg)) {
			returnMsg = callBackMsg;
		}

		boolean result = isMidSucceed && isFHSucceed;
		// 记录日志
		addLog(getContext(ctx), INTERFACE_TYPE, requestMsg, resultMsg(transactionCode, result, returnMsg),
				result);
		return resultMsg(transactionCode, result, returnMsg);
	}
	
	private void initCustomctx(Context ctx, VoucherSubImpInfo voucherInfo) {
		
//		if (!StringUtils.isEmpty(voucherInfo.getDataCenterCode())) {
//			this.customCtx = new Context(new ObjectUuidPK(), "eas", voucherInfo.getDataCenterCode(), ctx.getLocale(), ctx.getContextID());
//			this.customCtx.put("disablePermissionForKScript",true);
////			ctx.setAIS(voucherInfo.getDataCenterCode());
//		}
	}

	private Context getContext(Context ctx){
		if (customCtx != null) return customCtx;
		else return ctx;
	}

	/**
	 * 凭证明细账接口主函数
	 * 
	 * @param ctx
	 *            上下文
	 * @param vouImpInfo
	 *            接口对象
	 * @param transactionCode
	 *            交易码
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void voucherSubEAS(Context ctx, VoucherSubImpInfo vouImpInfo,
			String transactionCode) throws BOSException, EASBizException {
		// TODO Auto-generated method stub

		try {
			// 检查丰贺url配置
			initFHUrlMapping(ctx);
		} catch (Exception e1) {
			throw new EASBizException(new NumericExceptionSubItem("", e1
					.getMessage()));
		}

		String period = vouImpInfo.getPeriod();
		PeriodInfo periodInfo = PeriodFactory.getLocalInstance(ctx)
				.getPeriodCollection("where number = '" + period + "'").get(0);
		if (periodInfo == null) {
			throw new EASBizException(new NumericExceptionSubItem("", period
					+ "：查询会计期间异常！"));
		}
		// 会计期间
		String periodID = periodInfo.getId().toString();
		if (StringUtils.isEmpty(periodID)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"查询会计期间异常！"));
		}
		Set<String> accountList = getAccountListOfCustom(ctx);
		System.out.println("维护科目number集合长度：" + accountList.size());
		if (accountList.size() == 0) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"联系财务管理员维护好所需要的会计科目！"));
		}
		List<String> tempList = new ArrayList<String>();
		tempList.addAll(accountList);
		String inCondition = DBUtils.getInConditionByField("FACCOUNTNUM", tempList);
		System.out.println("维护科目number集合转换IN条件字符串为：" + inCondition);
		List<Object[]> paramsList = new ArrayList<Object[]>();
		/**
		 * 
		 CREATE VIEW FH_VIEW_VOUCHERSUB AS 
			SELECT CONCAT(VOUTITLE.FID, ';', ENTRY.FID, ';', ASSISTRECORD.FID) FVOUCHERID, VOUTITLE.FCOMPANYID, COMPANY.FNAME_L2 FCOMPANYNAME, COMPANY.FNUMBER FCOMPANYNUMBER, 
			ACCOUNTTYPE.FNAME_L2 FACCONTVIEWTYPE, ACCOUNT.FNUMBER FACCONTVIEWNUMBER, ACCOUNT.FLONGNAME_L2 FACCONTVIEWNAME,
			--CONVERT(varchar(12) , VOUTITLE.FBOOKEDDATE, 23) FBOOKEDDATE,
			--CONVERT(varchar(12) , VOUTITLE.FBIZDATE, 23) FBIZDATE ,
			VOUTITLE.FBOOKEDDATE FBOOKINGDATE, VOUTITLE.FBIZDATE FBIZDATE,
			PERIOD.FPeriodYear FPERIODYEAR, PERIOD.FPeriodNumber FPERIODNUMBER,
			VOUTITLE.FNUMBER FVOUCHERDESC,  ENTRY.FDESCRIPTION FSUMMARY,
			ASSISTANTHG.FLONGNAMEGROUP_L2, ASSISTANTHG.FNUMBERGROUP_L2,
			ENTRY.cfIsReverse FISREVERSE, ENTRY.cfIsMergeOffSet FISMERGEOFFSET,
			CASE WHEN ENTRY.FENTRYDC = 1 THEN 
				CASE WHEN ASSISTRECORD.FORIGINALAMOUNT IS NULL THEN ENTRY.FORIGINALAMOUNT 
				ELSE ASSISTRECORD.FORIGINALAMOUNT
				END 
			ELSE 0 END JORIMONEY,
			CASE WHEN ENTRY.FENTRYDC = 1 THEN 
				CASE WHEN	ASSISTRECORD.FLOCALAMOUNT IS NULL THEN ENTRY.FLOCALAMOUNT 
				ELSE ASSISTRECORD.FLOCALAMOUNT 
				END 
			ELSE 0 END JLOCALMONEY,
			CASE WHEN ENTRY.FENTRYDC = 0 THEN 
				CASE WHEN	ASSISTRECORD.FORIGINALAMOUNT IS NULL THEN ENTRY.FORIGINALAMOUNT 
				ELSE ASSISTRECORD.FORIGINALAMOUNT 
				END 
			ELSE 0 END DORIMONEY,
			CASE WHEN ENTRY.FENTRYDC = 0 THEN 
				CASE WHEN	ASSISTRECORD.FLOCALAMOUNT IS NULL THEN ENTRY.FLOCALAMOUNT 
				ELSE ASSISTRECORD.FLOCALAMOUNT 
				END 
			ELSE 0 END DLOCALMONEY,
			
			VOUTITLE.fcreatetime FCREATEDATE, VOUTITLE.flastupdatetime FVOUCHERLASTUPDATEDATE,
			VOUTITLE.FPERIODID, VOUTITLE.FNUMBER VOUCHERNUM, ENTRY.FACCOUNTID, ACCOUNT.FNUMBER FACCOUNTNUM
			FROM T_GL_VOUCHERASSISTRECORD ASSISTRECORD
			RIGHT JOIN T_GL_VOUCHERENTRY ENTRY ON ENTRY.FID = ASSISTRECORD.FENTRYID
			INNER JOIN T_GL_VOUCHER VOUTITLE ON ENTRY.FBILLID = VOUTITLE.FID  
			INNER JOIN T_BD_AccountView ACCOUNT ON ENTRY.FACCOUNTID = ACCOUNT.FID
			INNER JOIN T_BD_AccountType ACCOUNTTYPE ON ACCOUNT.FAccountTypeID = ACCOUNTTYPE.FID
			INNER JOIN T_BD_PERIOD PERIOD ON VOUTITLE.FPERIODID = PERIOD.FID
			LEFT JOIN T_BD_ASSISTANTHG ASSISTANTHG ON ASSISTRECORD.FASSGRPID = ASSISTANTHG.FID
			INNER JOIN T_ORG_Company COMPANY ON VOUTITLE.FCOMPANYID = COMPANY.FID
			WHERE VOUTITLE.FBIZSTATUS IN ('1', '3', '5')

		 * 
		 */
		
		
		
		// 拼接条件查询凭证数据
//		String sql = "/*dialect*/SELECT CONCAT(VOUTITLE.FID, ';', ENTRY.FID, ';', ASSISTRECORD.FID) FVOUCHERID, VOUTITLE.FCOMPANYID, COMPANY.FNAME_L2 FCOMPANYNAME, COMPANY.FNUMBER FCOMPANYNUMBER, \n"
//				+ "ACCOUNTTYPE.FNAME_L2 FACCONTVIEWTYPE, ACCOUNT.FNUMBER FACCONTVIEWNUMBER, ACCOUNT.FLONGNAME_L2 FACCONTVIEWNAME,\n"
//				+ "--CONVERT(varchar(12) , VOUTITLE.FBOOKEDDATE, 23) FBOOKEDDATE,\n"
//				+ "--CONVERT(varchar(12) , VOUTITLE.FBIZDATE, 23) FBIZDATE ,\n"
//				+ "VOUTITLE.FBOOKEDDATE FBOOKINGDATE, VOUTITLE.FBIZDATE FBIZDATE,\n"
//				+ "PERIOD.FPeriodYear FPERIODYEAR, PERIOD.FPeriodNumber FPERIODNUMBER,\n"
//				+ "VOUTITLE.FNUMBER FVOUCHERDESC, ENTRY.FDescription FSUMMARY,\n"
//				+ "ASSISTANTHG.FLONGNAMEGROUP_L2, ASSISTANTHG.FNUMBERGROUP_L2,\n"
//				+ "ENTRY.cfIsReverse FISREVERSE, ENTRY.cfIsMergeOffSet FISMERGEOFFSET,\n"
//				+ "CASE WHEN ENTRY.FENTRYDC = 1 THEN ASSISTRECORD.FORIGINALAMOUNT ELSE 0 END JORIMONEY,\n"
//				+ "CASE WHEN ENTRY.FENTRYDC = 1 THEN ASSISTRECORD.FLOCALAMOUNT ELSE 0 END JLOCALMONEY,\n"
//				+ "CASE WHEN ENTRY.FENTRYDC = 0 THEN ASSISTRECORD.FORIGINALAMOUNT ELSE 0 END DORIMONEY,\n"
//				+ "CASE WHEN ENTRY.FENTRYDC = 0 THEN ASSISTRECORD.FLOCALAMOUNT ELSE 0 END DLOCALMONEY,\n"
//				
//				+ "CASE WHEN ENTRY.FENTRYDC = 1 THEN ENTRY.FORIGINALAMOUNT ELSE 0 END ENTRYJORIMONEY,\n" 
//				+ "CASE WHEN ENTRY.FENTRYDC = 1 THEN ENTRY.FLOCALAMOUNT ELSE 0 END ENTRYJLOCALMONEY,\n" 
//				+ "CASE WHEN ENTRY.FENTRYDC = 0 THEN ENTRY.FORIGINALAMOUNT ELSE 0 END ENTRYDORIMONEY,\n" 
//				+ "CASE WHEN ENTRY.FENTRYDC = 0 THEN ENTRY.FLOCALAMOUNT ELSE 0 END ENTRYDLOCALMONEY,"
//				
//				
//				+ "VOUTITLE.fcreatetime FCREATEDATE, VOUTITLE.flastupdatetime FVOUCHERLASTUPDATEDATE\n"
//				+ "FROM T_GL_VOUCHERASSISTRECORD ASSISTRECORD\n"
//				+ "RIGHT JOIN T_GL_VOUCHERENTRY ENTRY ON ENTRY.FID = ASSISTRECORD.FENTRYID\n"
//				+ "INNER JOIN T_GL_VOUCHER VOUTITLE ON ENTRY.FBILLID = VOUTITLE.FID  \n"
//				+ "INNER JOIN T_BD_AccountView ACCOUNT ON ENTRY.FACCOUNTID = ACCOUNT.FID\n"
//				+ "INNER JOIN T_BD_AccountType ACCOUNTTYPE ON ACCOUNT.FAccountTypeID = ACCOUNTTYPE.FID\n"
//				+ "INNER JOIN T_BD_PERIOD PERIOD ON VOUTITLE.FPERIODID = PERIOD.FID\n"
//				+ "LEFT JOIN T_BD_ASSISTANTHG ASSISTANTHG ON ASSISTRECORD.FASSGRPID = ASSISTANTHG.FID\n"
//				+ "INNER JOIN T_ORG_Company COMPANY ON VOUTITLE.FCOMPANYID = COMPANY.FID\n"
//				+ "WHERE VOUTITLE.FBIZSTATUS IN ('1', '3', '5')\n"
//				+ "AND VOUTITLE.FPERIODID = '"
//				+ periodID
//				+ "'\n"
//				+ "AND (\n"
//				+ inCondition + ")";
		String sql = "/*dialect*/select * from FH_VIEW_VOUCHERSUB\n" 
				+ " WHERE  FPERIODID = '"
				+ periodID
				+ "'\n"
				+ "AND (\n"
				+ inCondition + ")";
		try {
			System.out.println("FH_SQL---------------------" + sql);
			IRowSet rs = DbUtil.executeQuery(ctx, sql);
			String groupName = "", groupNumber = "";
			String isClosed = "0";
			while (rs.next()) {
				Map<String, String> nameMap = null, numberMap = null;
				Object[] objInsert = new Object[38];
				objInsert[0] = BOSUuid.create("02DE3CA8").toString(); // FID
				objInsert[1] = transactionCode; // 交易码
				objInsert[2] = rs.getString("FVOUCHERID"); // 凭证ID
				objInsert[3] = rs.getString("FCOMPANYNUMBER"); // 公司编码
				objInsert[4] = rs.getString("FCOMPANYNAME"); // 公司名称
				objInsert[5] = rs.getString("FACCONTVIEWTYPE"); // 科目类别
				objInsert[6] = rs.getString("FACCONTVIEWNUMBER"); // 科目编码
				objInsert[7] = rs.getString("FACCONTVIEWNAME"); // 科目名称
				String oql = "select company.id where company = '"
					+ rs.getString("FCOMPANYID")
					+ "' and startPeriod.number <= '" + period
					+ "' and currentPeriod.number > '" + period
					+ "' and systemStatus.name ="
					+ SystemEnum.GENERALLEDGER_VALUE;
			SystemStatusCtrolInfo sscInfo = SystemStatusCtrolFactory
					.getLocalInstance(ctx).getSystemStatusCtrolCollection(
							oql).get(0);

				if (sscInfo != null) {
					// throw new EASBizException(new NumericExceptionSubItem("",
					// "该公司" + rs.getString("FCOMPANYID") + "在期间"
					// + periodID + "里未查询到总账模块的系统状态控制"));
					isClosed = sscInfo.isIsClosedAccount() ? "1" : "0";
				}

				objInsert[8] = isClosed;// 是否已关账
				objInsert[9] = rs.getDate("FBOOKINGDATE"); // 记账日期
				objInsert[10] = rs.getDate("FBIZDATE"); // 业务日期
				objInsert[11] = rs.getString("FPERIODYEAR"); // 会计期间-年
				objInsert[12] = rs.getString("FPERIODNUMBER"); // 会计期间-月
				objInsert[13] = rs.getString("FVOUCHERDESC"); // 凭证字号
				objInsert[14] = rs.getString("FSUMMARY"); // 摘要

				groupName = rs.getString("FLONGNAMEGROUP_L2");
				groupNumber = rs.getString("FNUMBERGROUP_L2");
				if (groupName != null && !"".equals(groupName)) {
					// 名称处理 项目:XWL2022007589-01;供应商:默认值;
					nameMap = analysisGroup(ctx, rs.getString("FVOUCHERID"), "name", groupName);
				}
				if (groupNumber != null && !"".equals(groupNumber)) {
					// 编码处理
					// 001_!项目:XWL2022007589-01_!XWL2022007589-01;00002_!供应商
					// :04-999999_!默认值;
					numberMap = analysisGroup(ctx, rs.getString("FVOUCHERID"), "number", groupNumber);
				}
				addFieldForMid(ctx, objInsert, nameMap, numberMap, 15);

				objInsert[30] = rs.getString("FISREVERSE"); // 预提冲销
				objInsert[31] = rs.getString("FISMERGEOFFSET"); // 合并抵消
				objInsert[32] = rs.getBigDecimal("JORIMONEY"); // 借方发生额
				objInsert[33] = rs.getBigDecimal("DORIMONEY"); // 贷方发生额
				objInsert[34] = rs.getDate("FCREATEDATE"); // 数据发生日期
				objInsert[35] = rs.getDate("FVOUCHERLASTUPDATEDATE"); // 凭证最新修改日期
				objInsert[36] = "fh"; // 中间表的创建者
				objInsert[37] = "fh"; // 中间表更新者

				paramsList.add(objInsert);
			}
		} catch (BOSException e) {
			throw new EASBizException(new NumericExceptionSubItem("", "查询凭证数据："
					+ e.getMessage()));
		} catch (SQLException e) {
			throw new EASBizException(new NumericExceptionSubItem("", e
					.getMessage()));
		}
		// 将中间表数据转移到历史表中
		String bakSQL = "INSERT INTO OA_MID_VOUCHERSUB_BAK (FID, FTRANSACTIONCODE, FVOUCHERID, \n"
				+ "FCOMPANYNUMBER, FCOMPANYNAME, FACCONTVIEWTYPE, FACCONTVIEWNUMBER,\n"
				+ "FACCONTVIEWNAME, FISCLOSED, FBOOKINGDATE, FBIZDATE, FPERIODYEAR, FPERIODNUMBER,\n"
				+ "FVOUCHERDESC, FSUMMARY, FITEMTYPE1 ,FITEMNUMBER1 ,FITEMNAME1 ,\n"
				+ "FITEMTYPE2 ,FITEMNUMBER2 ,FITEMNAME2 ,FITEMTYPE3 ,FITEMNUMBER3 ,FITEMNAME3 ,\n"
				+ "FITEMTYPE4 ,FITEMNUMBER4 ,FITEMNAME4 ,FITEMTYPE5 ,FITEMNUMBER5 ,FITEMNAME5, \n"
				+ "FISREVERSE, FISMERGEOFFSET, FDEBITAMOUNT, FCREDITAMOUNT, FCREATEDATE,\n"
				+ "FVOUCHERLASTUPDATEDATE, CREATED_BY, CREATED_TIME, UPDATED_BY, UPDATED_TIME, FBAKDATE)\n"
				+ "SELECT FID, FTRANSACTIONCODE, FVOUCHERID, \n"
				+ "FCOMPANYNUMBER, FCOMPANYNAME, FACCONTVIEWTYPE, FACCONTVIEWNUMBER,\n"
				+ "FACCONTVIEWNAME, FISCLOSED, FBOOKINGDATE, FBIZDATE, FPERIODYEAR, FPERIODNUMBER,\n"
				+ "FVOUCHERDESC, FSUMMARY, FITEMTYPE1 ,FITEMNUMBER1 ,FITEMNAME1 ,\n"
				+ "FITEMTYPE2 ,FITEMNUMBER2 ,FITEMNAME2 ,FITEMTYPE3 ,FITEMNUMBER3 ,FITEMNAME3 ,\n"
				+ "FITEMTYPE4 ,FITEMNUMBER4 ,FITEMNAME4 ,FITEMTYPE5 ,FITEMNUMBER5 ,FITEMNAME5, \n"
				+ "FISREVERSE, FISMERGEOFFSET, FDEBITAMOUNT, FCREDITAMOUNT, FCREATEDATE,\n"
				+ "FVOUCHERLASTUPDATEDATE,  CREATED_BY, CREATED_TIME, UPDATED_BY, UPDATED_TIME, getdate() \n"
				+ "FROM OA_MID_VOUCHERSUB";

		try {
			DbUtil.execute(ctx, bakSQL);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw new EASBizException(new NumericExceptionSubItem("", "备份凭证数据："
					+ e.getMessage()));
		}
		// 清空中间表
		String deleteSQL = "DELETE FROM OA_MID_VOUCHERSUB";
		try {
			DbUtil.execute(ctx, deleteSQL);
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"清空中间表数据：" + e.getMessage()));
		}

		// 插入数据
		String insertSQL = "INSERT INTO OA_MID_VOUCHERSUB (FID, FTRANSACTIONCODE, FVOUCHERID, \n"
				+ "FCOMPANYNUMBER, FCOMPANYNAME, FACCONTVIEWTYPE, FACCONTVIEWNUMBER,\n"
				+ "FACCONTVIEWNAME, FISCLOSED, FBOOKINGDATE, FBIZDATE, FPERIODYEAR, \n"
				+ "FPERIODNUMBER, FVOUCHERDESC, FSUMMARY, FITEMTYPE1 ,FITEMNUMBER1 ,\n"
				+ "FITEMNAME1, FITEMTYPE2, FITEMNUMBER2, FITEMNAME2, FITEMTYPE3, \n"
				+ "FITEMNUMBER3, FITEMNAME3, FITEMTYPE4, FITEMNUMBER4, FITEMNAME4,\n"
				+ "FITEMTYPE5, FITEMNUMBER5, FITEMNAME5, FISREVERSE, FISMERGEOFFSET,\n"
				+ "FDEBITAMOUNT, FCREDITAMOUNT, FCREATEDATE, FVOUCHERLASTUPDATEDATE, \n"
				+ "CREATED_BY, CREATED_TIME, UPDATED_BY, UPDATED_TIME)\n"
				+ "VALUES \n"
				+ "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,\n"
				+ "?,getdate(),?,getdate())";

		try {
			DbUtil.executeBatch(ctx, insertSQL, paramsList);
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"更新中间表数据：" + e.getMessage()));
		}

	}

	/**
	 * 初始化丰贺回调接口需要用到的配置变量
	 * 
	 * @param ctx
	 * @throws EASBizException
	 */
	private void initFHUrlMapping(Context ctx) throws EASBizException {
		// TODO Auto-generated method stub
		// 查询认证接口的url配置
		System.out.println("init AuthConfig of FH---------------");
		String queryAuthURLAndParamsSQL = "/*dialect*/SELECT A.URL, B.PARAMNAME, B.PARAMVALUE \n"
				+ "FROM T_INT_FHURLMAPPING A\n"
				+ "LEFT JOIN T_INT_FHURLPARAMS B\n"
				+ "ON A.NUMBER = B.PARENTNUMBER\n"
				+ "WHERE A.NUMBER = 'AUTH001'";
		try {
			IRowSet rs = DbUtil.executeQuery(ctx, queryAuthURLAndParamsSQL);
			while (rs.next()) {
				authUrl = rs.getString("URL");
				System.out.println("authUrl" + authUrl);
				authParams.put(rs.getString("PARAMNAME"), rs
						.getString("PARAMVALUE"));
				System.out.println("paranme:" + rs.getString("PARAMNAME")
						+ "; paramValue:" + rs.getString("PARAMVALUE"));
			}
		} catch (BOSException e1) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"金蝶EAS查询丰贺认证URL【编码：AUTH001】配置表：" + e1.getMessage()));
		} catch (SQLException e) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"金蝶EAS查询丰贺认证URL【编码：AUTH001】配置表：" + e.getMessage()));
		}
		if (StringUtils.isEmpty(authUrl)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"金蝶EAS查询配置表未配置丰贺认证URL【编码：AUTH001】"));
		}
		System.out.println("init bizConfig of FH---------------");
		// 查询业务接口的url配置
		String queryBizUrlSQL = "/*dialect*/SELECT URL, APP, SPACE, ELEMENTTYPE, ELEMENTNAME, FOLDERID \n"
				+ "FROM T_INT_FHURLMAPPING WHERE NUMBER = 'BIZ001'";

		try {
			IRowSet rs = DbUtil.executeQuery(ctx, queryBizUrlSQL);
			if (rs.next()) {
				bizUrl = rs.getString("URL");
				System.out.println("bizUrl:" + bizUrl);
				app = rs.getString("APP");
				System.out.println("app:" + app);
				space = rs.getString("SPACE");
				System.out.println("space:" + space);
				elementType = rs.getString("ELEMENTTYPE");
				System.out.println("elementType:" + elementType);
				elementName = rs.getString("ELEMENTNAME");
				System.out.println("elementName:" + elementName);
				folderID = rs.getString("FOLDERID");
				System.out.println("folderID:" + folderID);
			}
		} catch (BOSException e1) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"金蝶EAS查询丰贺业务URL【编码：BIZ001】配置表：" + e1.getMessage()));
		} catch (SQLException e) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"金蝶EAS查询丰贺业务URL【编码：BIZ001】配置表：" + e.getMessage()));
		}
		if (StringUtils.isEmpty(bizUrl)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"金蝶EAS查询配置表未配置丰贺业务URL【编码：BIZ001】"));
		}
	}

	/**
	 * 回调丰贺认证接口
	 * 
	 * @param ctx
	 *            上下文
	 * @return 认证接口的响应报文字符串
	 * @throws EASBizException
	 */
	private String fhAuthentication(Context ctx,
			FHAuthenticationInfo fhResponseInfo) {
		String responseStr = HttpClientToFH.doGet(authUrl, authParams, "UTF-8");
		System.out.println("丰贺认证接口返回内容：" + responseStr);
		try {
			JSONObject fromObject = JSONObject.fromObject(responseStr);
			fhResponseInfo = (FHAuthenticationInfo) JSONObject.toBean(
					fromObject, FHAuthenticationInfo.class);
			cookie = fhResponseInfo.getData().getCookie();
			userid = fhResponseInfo.getData().getUserId();

		} catch (Exception e) {
			System.out.println("fhAuthentication--------------------"
					+ responseStr);
			return "回调丰贺认证接口返回内容解析异常：" + authUrl;
		}
		if (!fhResponseInfo.isStatus()) {
			return "回调丰贺认证接口返回status为false：" + authUrl;
		}
		if (fhResponseInfo == null || fhResponseInfo.getData() == null) {
			return "回调丰贺认证接口响应报文为空或响应报文中data为空：" + authUrl;
		}
		String cookie = fhResponseInfo.getData().getCookie();
		if (StringUtils.isEmpty(cookie)) {
			return "回调丰贺认证接口cookie为空：" + authUrl;
		}
		return null;
	}

	/**
	 * 回调丰贺业务接口
	 * 
	 * @param ctx
	 *            上下文
	 * @param fhAuthResponseInfo
	 *            认证接口解析后的认证对象
	 * @param transactionCode
	 *            交易码
	 * @return 业务接口的响应报文
	 * @throws JSONException
	 * @throws EASBizException
	 */
	private String fhBizInterface(Context ctx,
			FHAuthenticationInfo fhAuthResponseInfo, String transactionCode,
			boolean isSucceed) throws JSONException, EASBizException {
		// TODO Auto-generated method stub
		System.out.println("丰贺业务接口开始---------------");
		com.kingdee.bos.json.JSONObject jsonObject = new com.kingdee.bos.json.JSONObject();
		jsonObject.put("elementType", elementType);
		jsonObject.put("elementName", elementName);
		jsonObject.put("folderId", folderID);
		Map<String, String> paramMap = new HashMap<String, String>();
		paramMap.put("data_ready", isSucceed ? "1" : "0");
		paramMap.put("transactionCode", transactionCode);
		jsonObject.put("parameter", paramMap);

		Map<String, String> headMap = new HashMap<String, String>();
		headMap.put("cookie", cookie);
		headMap.put("space", space);

		headMap.put("app", app);
		headMap.put("user", userid);
		String bizUrlRespon = HttpClientToFH.doPost2(bizUrl, jsonObject,
				headMap);

		System.out.println("丰贺业务接口结束---------------" + bizUrlRespon);
		return bizUrlRespon;
	}

	/**
	 * 回调丰贺接口主函数
	 * 
	 * @param ctx
	 *            上下文
	 * @param transactionCode
	 *            交易码
	 * @throws Exception
	 */
	private String callBackFH(Context ctx, String transactionCode,
			boolean isSucceed) {
		// TODO Auto-generated method stub
		// 回调丰贺认证接口
		FHAuthenticationInfo fhAuthResponseInfo = new FHAuthenticationInfo();
		String authMsg = fhAuthentication(ctx, fhAuthResponseInfo);
		if (!StringUtils.isEmpty(authMsg)) {
			return authMsg;
		}
		// 回调丰贺业务接口
		String bizUrlRespon = "";
		try {
			bizUrlRespon = fhBizInterface(ctx, fhAuthResponseInfo,
					transactionCode, isSucceed);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			return "回调丰贺业务接口异常：" + e1.getMessage();
		}

		try {
			com.kingdee.bos.json.JSONObject jsonData = new com.kingdee.bos.json.JSONObject(
					bizUrlRespon);
			boolean responStatus = Boolean.valueOf(jsonData.get("status")
					.toString());
			if (!responStatus) {
				String responMsg = jsonData.get("message").toString();
				return "回调丰贺业务接口返回status为false：" + responMsg;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "回调丰贺业务接口返回内容解析异常：" + bizUrlRespon;
		}
		return null;
	}

	/**
	 * 初始化插入数据记录
	 * 
	 * @param ctx
	 *            上下文
	 * @param objInsert
	 *            插入对象
	 * @param nameMap
	 *            核算项目组合名称
	 * @param numberMap
	 *            核算项目组合编码
	 * @param itemTypeIndex
	 *            FItemType1字段在objInsert数组中的下标
	 * @throws EASBizException
	 * @throws BOSException
	 */
	private void addFieldForMid(Context ctx, Object[] objInsert,
			Map<String, String> nameMap, Map<String, String> numberMap,
			int itemTypeIndex) throws EASBizException, BOSException {
		// 初始化核算项目的下标，前提条件是插入语句中，FItemType1的几个字段是按照1，2，3，4，5顺序
		if (numberMap == null || nameMap == null) {
			return;
		}
		Map<String, Integer> itemIndexMap = new HashMap<String, Integer>();
		itemIndexMap.put("FItemType1", itemTypeIndex);
		itemIndexMap.put("FItemType2", itemTypeIndex + 3);
		itemIndexMap.put("FItemType3", itemTypeIndex + 6);
		itemIndexMap.put("FItemType4", itemTypeIndex + 9);
		itemIndexMap.put("FItemType5", itemTypeIndex + 12);

		// 初始化
//		 objInsert[itemTypeIndex] = null; // 核算项目类型1
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型编码1
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型名称1
//		
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型2
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型编码2
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型名称2
//		
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型3
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型编码3
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型名称3
//		
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型4
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型编码4
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型名称4
//		
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型5
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型编码5
//		 objInsert[itemTypeIndex++] = null; // 核算项目类型名称5

		
		
		
		for (String key : numberMap.keySet()) {
			InterfaceFieldMappingInfo billInfo = InterfaceFieldMappingFactory
					.getLocalInstance(ctx).getInterfaceFieldMappingCollection(
							"where itemName = '" + key
									+ "' or asstActType.name = '" + key + "'")
					.get(0);
			if (billInfo == null) {
				continue;
			}
			String itemField = billInfo.getItemField(); // FItemType2
			if (StringUtils.isEmpty(itemField)) {
				throw new EASBizException(new NumericExceptionSubItem("",
						"请先维护【" + key + "】核算项目类型和中间表字段映射关系！"));
			}
			Integer itemTypeIndexTemp = itemIndexMap.get(itemField);
			objInsert[itemTypeIndexTemp] = key; // 核算项目类型2
			objInsert[++itemTypeIndexTemp] = numberMap.get(key); // 核算项目类型编码2
			objInsert[++itemTypeIndexTemp] = nameMap.get(key); // 核算项目类型名称2
		}

	}

	/**
	 * 解析组合信息
	 * 
	 * @param type
	 *            类型，name或者number
	 * @param groupNumber
	 *            横表里的组合信息
	 * @return
	 * @throws BOSException 
	 */
	private Map<String, String> analysisGroup(Context ctx, String voucherId, String type, String groupNumber) throws BOSException {
		// TODO Auto-generated method stub
		if (StringUtils.isEmpty(groupNumber))
			return null;
		Map<String, String> analysisMap = new HashMap<String, String>();
		if ("name".equals(type)) {
			// 名称处理 项目:XWL2022007589-01;供应商:默认值;
			String[] analysisResult = groupNumber.split(";");
			for (int i = 0; i < analysisResult.length; i++) {
				String elem = analysisResult[i];
				if (StringUtils.isEmpty(elem)) {
					continue;
				}
//				供应商:默认值
				String[] elemChild = elem.split(":");
				if (elemChild != null) {
					if (elemChild.length >= 2) {
						analysisMap.put(elemChild[0], elemChild[1]);
					} else {

						System.out.println(voucherId + "凭证横标名称" + groupNumber +"组合分割长度低于2");
						analysisMap.put(elemChild[0], "");
					}
				} else {
					System.out.println(voucherId + "横标名称组合分割结果为空");
				}
				
			}
			return analysisMap;
		}
		if ("number".equals(type)) {
			// 编码处理
			// 001_!项目:XWL2022007589-01_!XWL2022007589-01;00002_!供应商:04-999999
			// _!默认值;
			String[] analysisResult = groupNumber.split(";");
			for (int i = 0; i < analysisResult.length; i++) {
				String elem = analysisResult[i];
				if (StringUtils.isEmpty(elem)) {
					continue;
				}
//				001_!项目:XWL2022007589-01_!XWL2022007589-01
				String[] elemChild = elem.split(":");
				
				if (elemChild != null) {
					if (elemChild.length >= 2) {
//						001_!项目:
						String elemOne = elemChild[0];
//						XWL2022007589-01_!XWL2022007589-01
						String elemTwo = elemChild[1];
						if (elemOne != null && elemTwo != null && elemOne.indexOf("_!") > 0 && elemTwo.indexOf("_!") > 0) {
							analysisMap.put(elemOne.split("_!")[1], elemTwo.split("_!")[0]);
						} else {
							addLog(ctx, this.INTERFACE_TYPE, this.requestMsg, voucherId + "横标编码" + groupNumber + "组合取数异常", false);
							System.out.println(voucherId + "横标编码" + groupNumber + "组合取数异常");
						}
					} else {
						System.out.println(voucherId + "横标编码" + groupNumber + "组合分割长度低于2");
//						001_!项目:
						String elemOne = elemChild[0];
						if (elemOne != null && elemOne.indexOf("_!") > 0) {
							analysisMap.put(elemOne.split("_!")[1], "");
						} else {
							addLog(ctx, this.INTERFACE_TYPE, this.requestMsg, voucherId + "横标编码" + groupNumber + "组合取数异常", false);
							System.out.println(voucherId + "横标编码" + groupNumber + "组合取数异常");
						}
						
						
					}
				} else {
					System.out.println(voucherId + "横标编码组合分割结果为空");
				}
				
			}
			return analysisMap;
		}
		return null;
	}

	/**
	 * 校验交易码唯一性
	 * 
	 * @param ctx
	 *            上下文
	 * @param transactionCode
	 *            交易码
	 * @return 错误信息
	 */
	private String checkTransactionCodeUnique(Context ctx,
			String transactionCode) {
		// TODO Auto-generated method stub
		String sql = "/*dialect*/SELECT TOP 1 FID FROM OA_MID_VOUCHERSUB\n"
				+ "WHERE FTRANSACTIONCODE = '" + transactionCode + "'\n"
				+ "UNION ALL \n"
				+ "SELECT TOP 1 FID FROM OA_MID_VOUCHERSUB_BAK\n"
				+ "WHERE FTRANSACTIONCODE = '" + transactionCode + "'";
		try {
			IRowSet rs = DbUtil.executeQuery(ctx, sql);
			while (rs.next()) {
				return "交易码【 " + transactionCode + "】已存在！";
			}
		} catch (Exception e) {
			return "校验交易码唯一性报错，报错原因如下：" + e.getMessage();
		}
		return null;
	}

	/**
	 * 校验请求参数是否合法性
	 * 
	 * @param info
	 *            参数解析程EAS的对象
	 * @return
	 */
	private String checkValidation(Context ctx, VoucherSubImpInfo info) {
		if (null == info.getPeriod() || "".equals(info.getPeriod())) {
			return "会计期间（period） 不能为空！";
		}
		Date changeDate = null;
		try {
			changeDate = SDF_PERIOD_NUM.parse(info.getPeriod());
		} catch (ParseException e) {
			return "会计期间（period）：" + info.getPeriod() + ", 格式不正确；正确格式yyyyMM";
		}
		return null;
	}

	protected void _addLog(Context ctx, String interfaceType,
			String requestMsg, String responseMsg, boolean isSuccess)
			throws BOSException {
		String success = "20";
		if (isSuccess) {
			success = "10";
		}
		String billNumber = "CN" + new Date().getTime();
		String sql = "insert into T_BAS_CommonLog (FID, FNUMBER, FNAME_L2, FRequestMsg, FResponseMsg, FBIZDATE, FStatus, FCreateTime) "
				+ "values (newbosid('BF5404A2'), '" + 
				billNumber +"', '" + 
				interfaceType +"', '" +
				requestMsg +"', '" +
				responseMsg +"', getdate(), '" +
				success + "', getdate())";
		DbUtil.execute(ctx, sql);
//		try {
//			ICommonLog commonLog = CommonLogFactory.getLocalInstance(ctx);
//			String billNumber = "CN" + new Date().getTime();
//			CommonLogInfo logInfo = new CommonLogInfo();
//			logInfo.setRequestMsg(requestMsg);
//			// if (!StringUtils.isEmpty(responseMsg) && responseMsg.length() >=
//			// 1000) {
//			// responseMsg = responseMsg.substring(0, 1000);
//			// }
//			logInfo.setResponseMsg(responseMsg);
//			logInfo.setName(interfaceType);
//			logInfo.setBizDate(new Date());
//			logInfo.setNumber(billNumber);
//			if (isSuccess) {
//				logInfo.setStatus(StatusEnum.SUCCESS);
//			} else {
//				logInfo.setStatus(StatusEnum.FAIL);
//			}
//			commonLog.addnew(logInfo);
//		} catch (EASBizException e) {
//			e.printStackTrace();
//		} catch (BOSException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}

	private String resultMsg(String transactionCode, Boolean isSucceed,
			String msg) {
		if (isSucceed) {
			return "{\"transactionCode\":" + transactionCode
					+ ",\"result\":\"1\",\"msg\":\"\"}";
		} else {
			return "{\"transactionCode\":" + transactionCode
					+ ",\"result\":\"-1\",\"msg\":" + msg + "}";
		}
	}

	private Set<String> getAccountListOfCustom(Context ctx) {
		Set<String> set = new HashSet<String>();
		String oql = "select accountView.number, accountView.longNumber, isContainDown";

		try {
			ExpenseTypeAccountViewCollection col = ExpenseTypeAccountViewFactory
					.getLocalInstance(ctx).getExpenseTypeAccountViewCollection(
							oql);
			ExpenseTypeAccountViewInfo billInfo = null;
			for (int i = 0; i < col.size(); i++) {
				billInfo = col.get(i);
				set.add(billInfo.getAccountView().getNumber());
				if (billInfo.isIsContainDown()) {
					// 查找下级
					String oql2 = "select number where longNumber like '"
							+ billInfo.getAccountView().getLongNumber() + "!%'";
					AccountViewCollection aCol = AccountViewFactory
							.getLocalInstance(ctx).getAccountViewCollection(
									oql2);
					for (int j = 0; j < aCol.size(); j++) {
						set.add(aCol.get(j).getNumber());
					}
				}
			}
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return set;
	}

}