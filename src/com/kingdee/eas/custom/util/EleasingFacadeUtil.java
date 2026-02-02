package com.kingdee.eas.custom.util;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.apache.log4j.Logger;
import org.apache.taglibs.standard.lang.jpath.adapter.Convert;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.codingrule.CodingRuleCollection;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupCollection;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupFactory;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.CustomerGroupDetailInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.master.cssp.UsedStatusEnum;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.CtrlUnitCollection;
import com.kingdee.eas.basedata.org.CtrlUnitFactory;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.BankAccountCollection;
import com.kingdee.eas.custom.basedata.BankAccountFactory;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.BizPeriodSigleWayCollection;
import com.kingdee.eas.custom.basedata.BizPeriodSigleWayFactory;
import com.kingdee.eas.custom.basedata.BizPeriodSigleWayInfo;
import com.kingdee.eas.custom.basedata.BizTypeCollection;
import com.kingdee.eas.custom.basedata.BizTypeFactory;
import com.kingdee.eas.custom.basedata.BizTypeInfo;
import com.kingdee.eas.custom.basedata.DepartmentCollection;
import com.kingdee.eas.custom.basedata.DepartmentFactory;
import com.kingdee.eas.custom.basedata.DepartmentInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeCollection;
import com.kingdee.eas.custom.basedata.MoneyTypeFactory;
import com.kingdee.eas.custom.basedata.MoneyTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.basedata.SettlementTypeCollection;
import com.kingdee.eas.custom.basedata.SettlementTypeFactory;
import com.kingdee.eas.custom.basedata.SettlementTypeInfo;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
import com.kingdee.eas.custom.businessbills.IInterfaceLog;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import com.kingdee.eas.custom.businessbills.MsgUtil;
import com.kingdee.eas.custom.businessbills.ParamUtil;
import com.kingdee.eas.custom.businessbills.interfaceType;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysCollection;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.StringUtils;
/**
 * Eleasing业财一体化接口-工具类
 * @author YuShuSoft & FangWenTao
 * @updater weishengli @2020-12-15
 */
public class EleasingFacadeUtil {
	private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.util.EleasingFacadeUtil");
	private static boolean needSaveDBLog = true;
	
	public static class NoDataToSaveException extends Exception {
		public NoDataToSaveException(String string) {
			super(string);
		}
	}

	public static class BaseDataNoFoundException extends Exception {
		public BaseDataNoFoundException(String string) {
			super(string);
		}
	}

	// 从map中获取值
	// _type为类型 0:文本 1:数值 2:基础资料
	// _isRequire代表是否必填，如果非必填，则即使键不存在也不报错，
	// 返回传入默认值，如果是数值类，则检查传入默认值是否可以转换为数值类型，如果不可转换为数值，则返回0
	// 如果键存在，则指定数值类的情况下，必须可转换成数值，否则报错，其余情况不报错
	// 如果键不存在且没有指定默认值，即_defaultValue为null，文本类默认""，数值类默认"0"，基础资料默认null，
	// 如果为必填项，则必须存在键，且如果是数值类，此值必须可以转换为数字，_defaultValue不会起到任何作用，不满足的情况下会抛出相应错误
	public static String format(Context ctx, Map _map, String _key, int _type,boolean _isRequire, String _defaultValue) throws Exception {
		if (_isRequire) {
			if (_map.containsKey(_key)) {
				if (_map.get(_key) == null|| Convert.toString(_map.get(_key)).trim().equals("")) {// 值不存在
					// 即指定为空值
					throw new Exception("字段" + _key + "：不能为空");
				} else {
					String rs = Convert.toString(_map.get(_key)).trim();
					if (_type == 0) {
						return rs;
					} else if (_type == 1) {// 数值类检查传入值是否能转换成数值，需抛出异常
						try {
							BigDecimal v = new BigDecimal(rs);
							return rs;
						} catch (Exception e) {
							throw new Exception("字段" + _key + "：必填，" + rs+ "无法转换为数值类型");
						}
					} else {
						return rs;
					}
				}
			} else { // 键不存在
				throw new Exception("map中不存在键:" + _key + "且此字段必填");
			}
		} else {// 非必填
			if (_map.containsKey(_key)){// 键存在
				if (_map.get(_key) == null || _map.get(_key).equals("")) {//值不存在，
					// 即指定为空值
					if (_type == 0) {
						// yzh:判断是否是小微,如网银流水号为空自动生成
						return createBankSerialNumber(ctx, _map, _key);
					} else if (_type == 1) {// 数值类检查传入指定默认值，其余不检查
						if (_defaultValue == null) {
							return "0";
						} else {
							try {
								BigDecimal v = new BigDecimal(_defaultValue);
								return _defaultValue;
							} catch (Exception e) {
								return "0";
							}
						}
					} else {
						return null;
					}

				} else {
					String rs = Convert.toString(_map.get(_key)).trim();
					if (_type == 0) {
						return rs;
					} else if (_type == 1)// 数值类检查传入值是否能转换成数值，需抛出异常
					{
						try {
							BigDecimal v = new BigDecimal(rs);
							return rs;
						} catch (Exception e) {
							throw new Exception("字段" + _key + "：" + rs+ "无法转换为数值类型");
						}
					} else {
						return rs;
					}
				}
			} else { // 键不存在，理论上不该发生
				if (_defaultValue == null) {
					if (_type == 0) {
						return _defaultValue;
					} else if (_type == 1) {
						try {
							BigDecimal v = new BigDecimal(_defaultValue);
							return _defaultValue;
						} catch (Exception e) {
							return "0";
						}
					} else {
						return _defaultValue;
					}
				} else {
					if (_type == 0) {
						return "";
					} else if (_type == 1) {
						return "0";
					} else {
						return null;
					}
				}
			}
		}
	}

	// 重载，默认必填文本类，无传入默认值
	public static String format(Context ctx, Map _map, String _key) throws Exception {
		return format(ctx, _map, _key, 0, true, null);
	}

	/**
	 * 判断是否是小微核销，是生成网易流程号
	 */
	private  static String createBankSerialNumber(Context ctx, Map<String, String> map,
			String key) {
		if ("bankCash".equals(key)) {
			String str = map.get("contractNumber").substring(0, 4);
			if ((null == map.get(key) || "".equals(map.get(key)))
					&& "XWCL".equals(str)) {
				return genENumber(ctx);
			}
		}
		return "";
	}

	public static  String genENumber(Context ctx) {// 调用收款管理的编码规则生成Enumber
		// 规则编码为CR-00000034
		try {
			ReceiptManagementInfo ri = new ReceiptManagementInfo();
			CodingRuleCollection codingCollection = CodingRuleFactory
				.getLocalInstance(ctx).getCodingRuleCollection(
					"where number='CR-00000034' and businessObjectID='"
					+ ri.getBOSType().toString() + "'");// 编码规则id
			if (codingCollection.size() > 0) {
				String number = CodingRuleManagerFactory.getLocalInstance(ctx)
				.getNumber(ri, codingCollection.get(0));
				return number;
			} else {
				return null;
			}
		} catch (Exception e) {
			return null;
		}
	}

	public static CtrlUnitInfo checkCU(Context ctx, String companyNumber)throws Exception {
		// yzh：修改只接收上海和天津的数据
		/* if(companyNumber!=null&&companyNumber.equals("TJZL"))
		 {
		 	throw new Exception("天津数据暂不接收");
		 }*/
		/**
		 * 组织限制取消：
		 * 	2020-12-15 LPR改造合同内容需求项
		 * @author weishengli
		 * @date 2020-12-15
		 */
		/*if (companyNumber == null|| (!companyNumber.equals("SHZL") && !companyNumber.equals("TJZL") && !companyNumber.equals("ZJGS") )) {
			throw new Exception("只接收SHZL、TJZL、ZJGS数据");
		}*/
		try {
			CtrlUnitInfo ci = CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitInfo("where number='" + companyNumber + "'");
			return ci;
		} catch (Exception e) {
			throw new Exception(MyMsg.CU_find_error(e.getMessage()));
		}
	}	

	public static String getContractNumbers(Set<String> contractMap) {
		String rs = "";
		for (String numbers : contractMap) {
			if (rs.endsWith("")) {
				rs = numbers;
			} else {
				rs = rs + "," + numbers;
			}
		}
		return rs;
	}
	
	public static void addContractNoToMap(String number,Set<String> contractMap) {
		if (contractMap == null) {
			contractMap = new HashSet<String>();
		}
		if (contractMap.contains(number)) {
			//不做处理
		} else {
			contractMap.add(number);
		}
	}

	public static Date getDefaultDate(Context ctx){
		if (ctx.getUserDefineFieldKeySet().contains("runTime")) {
			Object obj = ctx.get("runTime");
			if (obj instanceof Timestamp) {
				return (Date) ctx.get("runTime");
			} else if (obj instanceof Date) {
				return (Date) ctx.get("runTime");
			} else {
				return new Date();
			}
		} else {
			return new Date();
		}
	}

	//处理接收日期时使用，正常eleasing调用时，取报文的接收时间，IT测试重调时，取调用ctx里的时间
	public static void setDefaultDate(Context ctx) {
		if (ctx.getUserDefineFieldKeySet().contains("revDate")&& ctx.get("revDate") != null) {
			ctx.put("runTime", ctx.get("revDate"));
			ctx.remove("revDate");
		} else {
			ctx.put("runTime", new Date());
		}
	}


	public static String saveDBLog(Context ctx,EleasingFacadeParm p)throws Exception {
		String tableName=p.getDBBackTableName();
		String logStr=p.getJson();
		String id = "";
		if (needSaveDBLog) {
			Date now = new Date();
			String sql = " insert into "
				+ tableName
				+ "(bizDate,success,json) values('"
				+ new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss")
			.format(now) + "','0','"
			+ logStr.replace("'", "''") + "')";
			DbUtil.execute(ctx, sql);
			IRowSet set = DbUtil.executeQuery(ctx,
					"/*dialect*/ select IDENT_CURRENT('" + tableName
					+ "') as id");
			if (set.next()) {
			}
			id = set.getString("id");
		}
		return id;
	}

	public static void updateDBLogSuccess(Context ctx, EleasingFacadeParm p)throws Exception {
		String id=p.getLogId();
		String tableName=p.getDBBackTableName();
		if (needSaveDBLog) {
			if (id != null && !id.equals("")) {
				String sql = "update " + tableName
				+ " set success=1 where id='" + id + "'";
				DbUtil.execute(ctx, sql);
			}
		}
	}
	//2024-08-13 日志实体ID全部用参数处理，不要动CTX
	/*
	//返回值返回此次调用是否是重调的
	public static  boolean setLogEntityId(Context ctx) {
		if (ctx.getUserDefineFieldKeySet().contains("redoLogId")) {
			ctx.put("logId", ctx.get("redoLogId"));
			ctx.remove("redoLogId");
			return true;
		} else {
			return false;
		}
	}*/
   //警惕子日志的ID冲突，目前情况还没有出bug
	//public static void  setLogEntityId(Context ctx,String id) {
	//		ctx.put("logId", id);
	//}
	public static void addLogEntity(Context ctx,EleasingFacadeParm p) {
		try {
			String logId=null;
			logId = BOSUuid.create(new InterfaceLogInfo().getBOSType()).toString();
			//ctx.put("logId", logId);
			//mainLogId传入的情况下，json参数必要，interfaceType和eleasingCode不需要
			String json=p.getJson();
			String interfaceType=p.getTypeNumber();
			String eleasingCode=p.getEleasingCode();
			String mainLogId=p.getMainLogId();
			String bizSysNo = p.getBizSysNo();
			boolean rs = InterfaceLogFactory.getLocalInstance(ctx).genInterfaceLog(json, MyMsg.unExcutedJson, null, interfaceType,null, false, false,eleasingCode,logId,mainLogId, bizSysNo);
			if(!rs){
				MyLogUtil.write("严重错误，生成实体日志失败",logId);
			}else{
		       p.setLogEntityId(logId);
			}
		} catch (Exception e) {
			MyLogUtil.write("严重错误，生成实体日志失败"+e.getMessage(),"未获取日志实体ID");
		}
	}

	public static boolean updateLogEntity(Context ctx,EleasingFacadeParm p) {
		//根据接口调用参数对象中的实体日志ID
	  //更新实体日志中的原始json，返回json（包含错误信息解析），错误类型，接口类型，单据类型，是否成功，是否部分成功，备注
		if(p.getLogEntityId()==null)
		{
			MyLogUtil.write("错误的更新日志，丢失日志实体ID", null);
			return false;
		}
		try {
			boolean rs = InterfaceLogFactory.getLocalInstance(ctx)
			.updateInterfaceLog(p.getLogEntityId(), p.getJson(), p.getLogResultJson(), p.getErrorType(), p.getTypeNumber(),
					p.getBillType(),p.getIsSuccess(),p.getIsPartSuccess(),
				p.getDescrption()+ " " + p.getContractNumbers());
			
			
			if(p.getSrcLogId()!=null){			
			   SelectorItemCollection sc=new SelectorItemCollection();
			   sc.add("isRedo");
				InterfaceLogCollection ic = InterfaceLogFactory.getLocalInstance(ctx).getInterfaceLogCollection("where id='"+p.getSrcLogId()+"'");
				if(ic.size()>0){
					InterfaceLogInfo ii = ic.get(0);
					ii.setIsRedo(true);
					InterfaceLogFactory.getLocalInstance(ctx).updatePartial(ii, sc);
				}
			}
			//String newLogEntityId = BOSUuid.create(new InterfaceLogInfo().getBOSType()).toString();
			//ctx.put("logId", newLogEntityId);
			return rs;
		} catch (Exception e) {
			System.out.println("更新日志出现了问题："+e.getMessage());
			return false;
		}
	}
	
	//四个基础资料对照
	public static BankAccountInfo getMyBankInfo(Context ctx, String _revBank,
			String _revAccount, String _revAccountNumber, String _payFund,
			boolean _needCreate) throws BaseDataNoFoundException, Exception {
		// 逻辑待定
		PayFundInfo pi = getPayFund(ctx, _payFund);
		CompanyOrgUnitInfo ci = null;
		CompanyOrgUnitCollection cc = CompanyOrgUnitFactory.getLocalInstance(ctx).getCompanyOrgUnitCollection("where name='" + _revAccount + "'");
		if (cc.size() >= 0) {
			ci = cc.get(0);
		} else {
			throw new Exception(MyMsg.bank_company_find_error(_revAccount));
		}
		CtrlUnitInfo co = null;
		try {
			co = CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitInfo("where name='" + _revAccount + "'");
		} catch (Exception e) {
			throw new Exception(MyMsg.CU_find_error(e.getMessage()));
		}
		BankAccountCollection bc = BankAccountFactory.getLocalInstance(ctx)
			.getBankAccountCollection(
				"select *,company.*,settlement.* where eleAccount='"
				+ _revAccount + "' and eleNumber='"
				+ _revAccountNumber + "'  and settlement.id='"
				+ pi.getId() + "' and company.id='"
				+ ci.getId() + "'");
		if (bc.size() > 0) {
			if (bc.get(0).getBankSimpleName() == null
					|| bc.get(0).getBankSimpleName().equals("")) {
				String msg = MyMsg.bank_simpleName_error(_revBank, _revAccount, _revAccountNumber, _payFund);
				MsgUtil.sendMessageToCenter(ctx, bc.get(0).getId().toString(),
						"接口", MsgUtil.getRevId(ctx), msg, MyMsg.mappingNotFound+"（"
						+ new Date() + "）");
				throw new BaseDataNoFoundException(msg);
			} else {
				return bc.get(0);
			}
		} else {
			String msg = MyMsg.bank_find_error(_revBank, _revAccount, _revAccountNumber);
			if (_needCreate) {
				BankAccountInfo bi = new BankAccountInfo();
				bi.setSettlement(pi);
				bi.setCompany(ci);
				bi.setBanktxt(_revBank);
				bi.setEleAccount(_revAccount);
				bi.setEleNumber(_revAccountNumber);
				bi.setCU(co);
				try {
					BankAccountFactory.getLocalInstance(ctx).save(bi);
				} catch (Exception e) {
					throw new Exception(MyMsg.bank_save_error(e.getMessage()));
				}
				MsgUtil.sendMessageToCenter(ctx, bi.getId().toString(), "接口",
						MsgUtil.getRevId(ctx), msg, MyMsg.mappingNotFound+"（" + new Date()
				+ "）");
			}
			throw new BaseDataNoFoundException(msg);
		}
	}
	public static MoneyTypeInfo getCostType(Context ctx, String number,String payWayStr, boolean needCreate)throws BaseDataNoFoundException, Exception {
		MoneyTypeCollection mc = MoneyTypeFactory.getLocalInstance(ctx).getMoneyTypeCollection("select *,costType.* where number='" + number+ "' and payWayStr='" + payWayStr + "'");
		if (mc.size() <= 0) {
			if (needCreate && number != null && !number.equals("")&& payWayStr != null && !payWayStr.equals("")) {
				MoneyTypeInfo mi = new MoneyTypeInfo();
				mi.setNumber(number);
				mi.setPayWayStr(payWayStr);
				try {
					MoneyTypeFactory.getLocalInstance(ctx).save(mi);
				} catch (Exception e) {
					throw new Exception(MyMsg.money_save_error(e.getMessage()));
				}
			}
			throw new BaseDataNoFoundException("未维护费用类型" + number + payWayStr+ "的费用类型对照");
		} else {
			if (mc.get(0).getCostType() == null) {
				throw new BaseDataNoFoundException("费用类型对照未维护" + number+ payWayStr + "所对应的EAS费用类型");
			} else if (mc.get(0).getBeforeOrAfter() == null) {
				throw new BaseDataNoFoundException("费用类型对照未维护" + number+ payWayStr + "所对应的EAS收入分布现金流");
			} else if (mc.get(0).getPayWay() == null) {
				throw new BaseDataNoFoundException("费用类型对照未维护" + number+ payWayStr + "所对应的EAS收付方向");
			}else {
				return mc.get(0);
			}
		}
	}

	public static TenBizTypeInfo getTenBizType(Context ctx, String number)throws BaseDataNoFoundException, Exception {
		BizTypeCollection bc = BizTypeFactory.getLocalInstance(ctx).getBizTypeCollection("select *,tenBizType.* where number='" + number + "'");
		if (bc.size() <= 0) {
			BizTypeInfo bi = new BizTypeInfo();
			bi.setNumber(number);
			try {
				BizTypeFactory.getLocalInstance(ctx).save(bi);
			} catch (Exception e) {
				throw new Exception(MyMsg.bizType_save_error(e.getMessage()));
			}
			throw new BaseDataNoFoundException("未维护业务类型" + number + "的业务类型对照");
		} else {
			if (bc.get(0).getTenBizType() == null) {
				throw new BaseDataNoFoundException("业务类型对照未维护" + number+ "所对应的EAS业务类型");
			} else {
				return bc.get(0).getTenBizType();
			}
		}
	}

	public static PayFundInfo getPayFund(Context ctx, String number)throws BaseDataNoFoundException, Exception {
		SettlementTypeCollection sc = SettlementTypeFactory.getLocalInstance(ctx).getSettlementTypeCollection("select *,payFund.* where number='" + number + "'");
		if (sc.size() <= 0) {
			SettlementTypeInfo si = new SettlementTypeInfo();
			si.setNumber(number);
			try {
				SettlementTypeFactory.getLocalInstance(ctx).save(si);
			} catch (Exception e) {
				throw new Exception(MyMsg.payFund_save_error(e.getMessage()));
			}
			throw new BaseDataNoFoundException("未维护付款类型" + number + "的付款类型对照");
		} else {
			if (sc.get(0).getPayfund() == null) {
				throw new BaseDataNoFoundException("付款类型对照未维护" + number+ "所对应的EAS付款类型");
			} else {
				return sc.get(0).getPayfund();
			}
		}
	}

	public static void  checkDate(String revDate) throws Exception {
		String date = "2019-09-01";
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date d1 = sdf.parse(revDate);
		Date d2 = sdf.parse(date);
		if (d1.getTime() < d2.getTime()) {
			throw new Exception("小于2019-09-01的业务日期数据暂不接收");
		}
	}

	//校验相关
	public static boolean onlySaveLog(Context ctx) {
		boolean rs = false;
		boolean param = ParamUtil.getSystemParameterBooleanValueDefaultTrue(ctx, ParamUtil.ENABLE_ELEASING_REVBILL_INTERFACE);
		rs = !param;
		return rs;
		// return false;
	}
	/**
	 * 判断用户是否是eleasingUser 预防数据飘到正式环境，只允许eleasing用户使用接口
	 * @param ctx
	 * @throws Exception
	 */
	  public static void isEleasingUser(Context ctx) throws Exception {
			try {
				UserInfo user = ContextUtil.getCurrentUserInfo(ctx);
				// UserInfo eleUser =
				// UserFactory.getLocalInstance(ctx).getUserInfo
				// (" where name = 'EleasingUser'");
				if (!user.getNumber().equals("EleasingUser")) {
					// 暂时返回错误信息，等待方总补充日志
					throw new Exception(MyMsg.illegal_user(user.getNumber()));
				}
			} catch (EASBizException e) {
				throw new Exception(MyMsg.loginUser_find_error);
			}
	
	}
		
		 
		  public static void checkParams(Context ctx, EleasingFacadeParm p) throws Exception {
			  String bizSysNo = p.getBizSysNo();
			  if (StringUtils.isEmpty(bizSysNo)) {
				  throw new Exception("接口报文中完善bizSysNo信息");
			  }
			checkSourceSys(ctx, bizSysNo);
		}
		  
		 
	/**
	 * 判断业务日期是否在业务期间内
	 * @throws Exception
	 */
	public static void checkRevDate(Context ctx, String companyNumber, String revDate)throws Exception {
		BizPeriodSigleWayCollection collection = BizPeriodSigleWayFactory
			.getLocalInstance(ctx).getBizPeriodSigleWayCollection(
				"where isCurrentPeriod = 1 and company = '"
				+ companyNumber + "'");
		if (collection.size() > 0) {
			BizPeriodSigleWayInfo info = collection.get(0);
			Date startDate = info.getStartTime();
			Date endDate = info.getEndTime();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date d1 = sdf.parse(revDate);
			if (d1.getTime() < startDate.getTime()
					|| d1.getTime() > endDate.getTime()) {
				throw new Exception("业务日期未在业务期间中,请确认提交,当前公司编码为:"
						+ companyNumber + ";业务期间:" + "开始时间为:" + startDate
						+ ",结束时间为:" + endDate);
			}
		} else {
			throw new Exception("未找到当前业务期间,公司编码为:" + companyNumber);
		}
	}

	public static Object sysBasedata(Context ctx, String _number, String _name,
			int _type, boolean _judgeByNumber,String _logId) throws Exception {
		// 开始同步基础资料
		// 根据type同步不同类型的基础资料 0:承租人 1:供应商 2:自定义核算项，其他:预留空
		String baseGroupNumber = "05"; // 基本分类的编码，很重要
		// 承租人，供应商 ，项目 需要同步至基础资料，eleasing仅提供编码名称
		Object result = null;
		CtrlUnitInfo cu = null;
		// Context ctx2=ctx;
		// ContextUtil.setCurrentCtrlUnit(ctx2, cu);
		try {
			cu = CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection(
			"where level=1").get(0);
		} catch (Exception e) {
			//不作处理
		}
		if (cu == null) {
			throw new Exception("获取CU失败");
		}
		CSSPGroupInfo baseCustomerGroup = null;
		CSSPGroupInfo baseSupplierGroup = null;
		CSSPGroupCollection cc = CSSPGroupFactory.getLocalInstance(ctx).getCSSPGroupCollection(
				"select *,groupStandard.* where number='"
				+ baseGroupNumber + "' ");
		for (int i = 0; i < cc.size(); i++) {
			if (cc.get(i).getGroupStandard() != null
					&& cc.get(i).getGroupStandard().getNumber().equals(
					"customerGroupStandard")) {
				baseCustomerGroup = cc.get(i);
			} else if (cc.get(i).getGroupStandard() != null
					&& cc.get(i).getGroupStandard().getNumber().equals(
					"supplierGroupStandard")) {
				baseSupplierGroup = cc.get(i);
			}
		}
		if (baseCustomerGroup == null && _type == 0) {
			throw new Exception("找不到基本客户分类" + baseGroupNumber);
		}
		if (baseSupplierGroup == null && _type == 1) {
			throw new Exception("找不到基本供应商分类" + baseGroupNumber);
		}
		try {
			if (_type == 0) {
				String tenantId = _number;
				String tenantName = _name;
				String judgeOql = "where number='" + tenantId + "'";
				if (!_judgeByNumber) {
					judgeOql = "where name='" + tenantName + "'";
				}
				MyLogUtil.write("开始同步客户",_logId);
				// 客户
				if (CustomerFactory.getLocalInstance(ctx)
						.getCustomerCollection(judgeOql).size() <= 0) {
					CustomerInfo ci = new CustomerInfo();
					ci.setName(tenantName);
					ci.setBrowseGroup(baseCustomerGroup);
					if (_judgeByNumber) {
						ci.setTaxRegisterNo(tenantId);
					} else {
						ci.setTaxRegisterNo(tenantName);
					}
					ci.setUsedStatus(UsedStatusEnum.APPROVED);
					CustomerGroupDetailInfo cgdInfo = new CustomerGroupDetailInfo();
					cgdInfo.setCustomerGroup(baseCustomerGroup);
					cgdInfo.setCustomer(ci);
					cgdInfo.setCustomerGroupStandard(baseCustomerGroup.getGroupStandard());
					ci.getCustomerGroupDetails().add(cgdInfo);
					ci.setCU(cu);
					ci.setAdminCU(cu);
					CustomerFactory.getLocalInstance(ctx).save(ci);
					if (_judgeByNumber) {
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add("number");
						ci.setNumber(tenantId);
						CustomerFactory.getLocalInstance(ctx).updatePartial(ci,sc);
					}
					CtrlUnitCollection ac = CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection("where level>1");
					try {
						for (int i = 0; i < ac.size(); i++) {
							CustomerFactory.getLocalInstance(ctx).assign(
									new ObjectUuidPK(cu.getId()),
									new ObjectUuidPK(ci.getId()),
									new ObjectUuidPK(ac.get(i).getId()));
						}
					} catch (Exception e) {
						throw new Exception("分配新增承租人至客户失败");
					}
					result = ci;
				} else {
					CustomerInfo ci = CustomerFactory.getLocalInstance(ctx)
					.getCustomerCollection(judgeOql).get(0);
					ci.setName(tenantName);
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add("name");
					CustomerFactory.getLocalInstance(ctx).updatePartial(ci, sc);
					result = ci;

				}
				MyLogUtil.write("同步客户完成",_logId);
				/*
				 * if(CustomerFactory.getLocalInstance(ctx).getCustomerCollection
				 * ("where number='"+supplierId+"'").size()<=0) { CustomerInfo
				 * ci=new CustomerInfo();
				 * ci.setName(supplierName);
				 * ci.setBrowseGroup(baseCustomerGroup);
				 * ci.setTaxRegisterNo(tenantId);
				 * ci.setUsedStatus(UsedStatusEnum.APPROVED);
				 * CustomerGroupDetailInfo cgdInfo=new
				 * CustomerGroupDetailInfo();
				 * cgdInfo.setCustomerGroup(baseCustomerGroup);
				 * cgdInfo.setCustomer(ci);
				 * cgdInfo.setCustomerGroupStandard(baseCustomerGroup
				 * .getGroupStandard());
				 * ci.getCustomerGroupDetails().add(cgdInfo); ci.setCU(cu);
				 * ci.setAdminCU(cu);
				 * CustomerFactory.getLocalInstance(ctx).save(ci);
				 * SelectorItemCollection sc=new SelectorItemCollection();
				 * sc.add("number"); ci.setNumber(supplierId);
				 * CustomerFactory.getLocalInstance(ctx).updatePartial(ci, sc);
				 * CtrlUnitCollection ac=
				 * CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection
				 * ("where level>1"); try{ for(int i=0;i<ac.size();i++){
				 * CustomerFactory.getLocalInstance(ctx).assign(new
				 * ObjectUuidPK(cu.getId()), new ObjectUuidPK(ci.getId()), new
				 * ObjectUuidPK(ac.get(i).getId())); } }catch(Exception e){
				 * throw new Exception("分配新增供应商至客户失败"); }
				 * } else{ CustomerInfo
				 * ci=CustomerFactory.getLocalInstance(ctx).
				 * getCustomerCollection
				 * ("where number='"+supplierId+"'").get(0);
				 * ci.setName(supplierName); SelectorItemCollection sc=new
				 * SelectorItemCollection(); sc.add("name");
				 * CustomerFactory.getLocalInstance(ctx).updatePartial(ci, sc);
				 * }
				 */

			} else if (_type == 1) {
				MyLogUtil.write("开始同步供应商",_logId);
				String supplierId = _number;
				String supplierName = _name;
				String judgeOql = "where number='" + supplierId + "'";
				if (!_judgeByNumber) {
					judgeOql = "where name='" + supplierName + "'";
				}
				// 供应商
				/*
				 * if(SupplierFactory.getLocalInstance(ctx).getSupplierCollection
				 * ("where number='"+tenantId+"'").size()<=0) { SupplierInfo
				 * si=new SupplierInfo();
				 * 
				 * si.setName(tenantName); si.setBrowseGroup(baseSupplierGroup);
				 * //si.setTaxRegisterNo(tenantId);
				 * si.setUsedStatus(UsedStatusEnum.APPROVED);
				 * SupplierGroupDetailInfo sgdInfo=new
				 * SupplierGroupDetailInfo();
				 * sgdInfo.setSupplierGroup(baseSupplierGroup);
				 * sgdInfo.setSupplier(si);
				 * sgdInfo.setSupplierGroupStandard(baseSupplierGroup
				 * .getGroupStandard());
				 * si.getSupplierGroupDetails().add(sgdInfo); si.setCU(cu);
				 * si.setAdminCU(cu);
				 * SupplierFactory.getLocalInstance(ctx).save(si);
				 * SelectorItemCollection sc=new SelectorItemCollection();
				 * sc.add("number"); si.setNumber(tenantId);
				 * SupplierFactory.getLocalInstance(ctx).updatePartial(si, sc);
				 * 
				 * CtrlUnitCollection ac=
				 * CtrlUnitFactory.getLocalInstance(ctx).getCtrlUnitCollection
				 * ("where level>1"); try{ for(int i=0;i<ac.size();i++){
				 * SupplierFactory.getLocalInstance(ctx).assign(new
				 * ObjectUuidPK(cu.getId()), new ObjectUuidPK(si.getId()), new
				 * ObjectUuidPK(ac.get(i).getId())); } }catch(Exception e){
				 * throw new Exception("分配新增承租人至供应商失败"); }
				 * 
				 * } else{ SupplierInfo
				 * si=SupplierFactory.getLocalInstance(ctx).
				 * getSupplierCollection("where number='"+tenantId+"'").get(0);
				 * si.setName(tenantName); SelectorItemCollection sc=new
				 * SelectorItemCollection(); sc.add("name");
				 * SupplierFactory.getLocalInstance(ctx).updatePartial(si, sc);
				 * 
				 * }
				 */
				if (SupplierFactory.getLocalInstance(ctx).getSupplierCollection(judgeOql).size() <= 0) {
					/*SupplierInfo si = new SupplierInfo();
				si.setName(supplierName);
				si.setBrowseGroup(baseSupplierGroup);
				// si.setTaxRegisterNo(tenantId);
				si.setUsedStatus(UsedStatusEnum.APPROVED);
				SupplierGroupDetailInfo sgdInfo = new SupplierGroupDetailInfo();
				sgdInfo.setSupplierGroup(baseSupplierGroup);
				sgdInfo.setSupplier(si);
				sgdInfo.setSupplierGroupStandard(baseSupplierGroup.getGroupStandard());
				si.getSupplierGroupDetails().add(sgdInfo);
				si.setCU(cu);
				si.setAdminCU(cu);
				SupplierFactory.getLocalInstance(ctx).save(si);
				if (_judgeByNumber) {
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add("number");
					si.setNumber(supplierId);
					SupplierFactory.getLocalInstance(ctx).updatePartial(si,
							sc);
				}
				CtrlUnitCollection ac = CtrlUnitFactory.getLocalInstance(
						ctx).getCtrlUnitCollection("where level>1");
				try {
					for (int i = 0; i < ac.size(); i++) {
						SupplierFactory.getLocalInstance(ctx).assign(
								new ObjectUuidPK(cu.getId()),
								new ObjectUuidPK(si.getId()),
								new ObjectUuidPK(ac.get(i).getId()));
					}
				} catch (Exception e) {
					throw new Exception("分配新增供应商至供应商失败");
				}
				result = si;*/
					/**
					 * 新增供应商（项目分类下）(同时分配给其他管理单元)
					 * @date 2019.12.05
					 * @author weishengli
					 */
					Object info = new SysSupplierUtil().dealWithSupplier(ctx, supplierId, supplierName, "05", "BB01", "GKZL", 1, 0,judgeOql,_logId);
					MyLogUtil.write("同步供应商完成",_logId);
					return info;
				} else {
					SupplierInfo si = SupplierFactory.getLocalInstance(ctx)
					.getSupplierCollection(judgeOql).get(0);
					/*
				si.setName(supplierName);
				SelectorItemCollection sc = new SelectorItemCollection();
				sc.add("name");
				SupplierFactory.getLocalInstance(ctx).updatePartial(si, sc);
				result = si;*/
					/**
					 * 修改供应商（项目分类下）(同时分配给其他管理单元)
					 * @date 2019.12.05
					 * @author weishengli
					 */
					//SupplierInfo info = new SysSupplierUtil().dealWithSupplier(ctx, supplierId, supplierName, "05", "BB01", "GKZL", 1, 1,judgeOql);
					MyLogUtil.write("同步供应商完成",_logId);
					return si;
				}
			} else if (_type == 2) {
				// 项目需同步至自定义核算项目
				GeneralAsstActTypeGroupInfo group = null;
				GeneralAsstActTypeGroupCollection groups = GeneralAsstActTypeGroupFactory
					.getLocalInstance(ctx)
					.getGeneralAsstActTypeGroupCollection("where number='001'");
				if (groups.size() > 0) {
					group = groups.get(0);
				}
				if (group == null) {
					throw new Exception("找不到自定义核算项目组别：项目（编码001）");
				}
				String projectId = _number;
				String projectName = _name;
				String judgeOql = " number='" + projectId + "'";
				if (!_judgeByNumber) {
					judgeOql = " name='" + projectName + "'";
				}
				GeneralAsstActTypeCollection ps = GeneralAsstActTypeFactory.getLocalInstance(ctx).getGeneralAsstActTypeCollection(
						"select *,group.* where  group.number='001' and "
						+ judgeOql);
				if (ps.size() <= 0) {
					GeneralAsstActTypeInfo pinfo = new GeneralAsstActTypeInfo();
					pinfo.setName(projectName);
					pinfo.setGroup(group);
					// si.setTaxRegisterNo(tenantId);
					pinfo.setIsEnabled(true);
					if (_judgeByNumber) {
						pinfo.setNumber(projectId);
						pinfo.setLongNumber(projectId);
					}
					pinfo.setDescription(projectName);
					pinfo.setCreatorCompany(CompanyOrgUnitFactory
							.getLocalInstance(ctx).getCompanyOrgUnitCollection(
							"where level=1").get(0));
					pinfo.setCU(cu);
					GeneralAsstActTypeFactory.getLocalInstance(ctx).save(pinfo);
					// SelectorItemCollection sc=new SelectorItemCollection();
					// sc.add("number");
					// pinfo.setNumber(projectId);
					// GeneralAsstActTypeFactory.getLocalInstance(ctx).
					// updatePartial(pinfo, sc);
					// CtrlUnitCollection ac=
					// CtrlUnitFactory.getLocalInstance(ctx
					// ).getCtrlUnitCollection("where level>1");
					// try{
					// for(int i=0;i<ac.size();i++){
					//GeneralAsstActTypeFactory.getLocalInstance(ctx).assign(new
					// ObjectUuidPK(cu.getId()), new ObjectUuidPK(si.getId()),
					// new ObjectUuidPK(ac.get(i).getId()));
					// }
					// }catch(Exception e){
					// return
					// getResultJson(isSuccess,contractId,"分配新增供应商失败",true);
					// }
					result = pinfo;
				} else {
					GeneralAsstActTypeInfo pinfo = ps.get(0);
					pinfo.setName(projectName);
					SelectorItemCollection sc = new SelectorItemCollection();
					sc.add("name");
					GeneralAsstActTypeFactory.getLocalInstance(ctx)
					.updatePartial(pinfo, sc);
					result = pinfo;
				}

			} else {// 预留的待定类型
				result = null;
			}
		} catch (Exception e) {
			throw new Exception("同步基础资料出错，参数:"+_type+"、" +_number+"、"+_name+"，详情:"+ e.getMessage());
		}
		// 同步基础资料完成
		return result;
	}

	public static void sysDepart(Context ctx,String name){
		try{
			DepartmentCollection dc = null;
			if(name!=null&&!name.trim().equals("")){
				dc=	DepartmentFactory.getLocalInstance(ctx).getDepartmentCollection("where name='"+name.trim()+"'");
			}
			if(dc.size()==0){
				DepartmentInfo di=new DepartmentInfo();
				di.setName(name.trim());
				di.setId(BOSUuid.create(di.getBOSType()));
				//部门维护同步，编码呢？
				DepartmentFactory.getLocalInstance(ctx).save(di);
			}		
		}catch(Exception e){
			//不作处理
		}
	}
	
	
	public static String getInterfaceNameByNumber(String interfaceNumber){
		if(interfaceNumber.equals("contractBase")){
			return "租赁合同";
		}
		else if(interfaceNumber.equals("contractState")){
			return "合同状态变更";
		}
		else if(interfaceNumber.equals("fundBill")){
			return "资金核销";
		}
		else if(interfaceNumber.equals("rentBill")){
			return "租金核销";
		}
		else if(interfaceNumber.equals("preBill")){
			return "预收核销";
		}
		else if(interfaceNumber.equals("marginDeduction")){
			return "保证金抵扣单";
		}
		else if(interfaceNumber.equals("putPayment")){
			return "首次投放单";
		}
		else if(interfaceNumber.equals("payConfirm")){
			return "投放审批单";
		}
		else if(interfaceNumber.equals("interestRateChange")){
			return "调息单";
		}
		else if(interfaceNumber.equals("queryInvoice")){
			return "发票查询";
		}
		else if(interfaceNumber.equals("closeAccount")){
			return "关账";
		}
		else{
			return "未知接口";
		}
	}
	public static void checkSourceSys(Context ctx, String sys) throws Exception{
		checkSourceSys(ctx, "number", sys);
	}
	public static void checkSourceSys(Context ctx, String field, String sys) throws Exception{
		if (StringUtils.isEmpty(sys)) {
			throw new Exception("查找来源系统基础数据失败，比较值为空");
		}
		String oql = "where " + field + " = '" + sys + "'";
		try {
			SourceSysInfo info = SourceSysFactory.getLocalInstance(ctx).getSourceSysCollection(oql).get(0);
			if (info == null) {
				throw new Exception("提供的来源系统" + sys + "未查找到对应的基础数据");
			}
		} catch (BOSException e) {
			throw new Exception("查找来源系统基础数据异常" + e.getMessage());
		}
	}
}
