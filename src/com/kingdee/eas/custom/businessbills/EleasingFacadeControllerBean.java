package com.kingdee.eas.custom.businessbills;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.apache.log4j.Logger;
import org.apache.taglibs.standard.lang.jpath.adapter.Convert;
import com.google.gson.JsonObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.codingrule.CodingRuleCollection;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.base.permission.util.cloud.bean.Department;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupCollection;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupFactory;
import com.kingdee.eas.basedata.master.cssp.CSSPGroupInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerCollection;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.CustomerGroupDetailInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierGroupDetailInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.master.cssp.UsedStatusEnum;
import com.kingdee.eas.basedata.org.CompanyOrgUnitCollection;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.CtrlUnitCollection;
import com.kingdee.eas.basedata.org.CtrlUnitFactory;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum;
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
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.DepartmentCollection;
import com.kingdee.eas.custom.basedata.DepartmentFactory;
import com.kingdee.eas.custom.basedata.DepartmentInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeCollection;
import com.kingdee.eas.custom.basedata.MoneyTypeFactory;
import com.kingdee.eas.custom.basedata.MoneyTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundFactory;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.basedata.SettlementTypeCollection;
import com.kingdee.eas.custom.basedata.SettlementTypeFactory;
import com.kingdee.eas.custom.basedata.SettlementTypeInfo;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementInfo;
import com.kingdee.eas.custom.bills.MarginDeductionEntryInfo;
import com.kingdee.eas.custom.bills.MarginDeductionFactory;
import com.kingdee.eas.custom.bills.MarginDeductionInfo;
import com.kingdee.eas.custom.bills.PayComfirmEntryCollection;
import com.kingdee.eas.custom.bills.PayComfirmEntryFactory;
import com.kingdee.eas.custom.bills.PayComfirmEntryInfo;
import com.kingdee.eas.custom.bills.PayComfirmFactory;
import com.kingdee.eas.custom.bills.PayComfirmInfo;
import com.kingdee.eas.custom.bills.PaymentManagementCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryFactory;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.PaymentManagementFactory;
import com.kingdee.eas.custom.bills.PaymentManagementInfo;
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
import com.kingdee.eas.custom.bills.PutPaymentEntryCollection;
import com.kingdee.eas.custom.bills.PutPaymentEntryInfo;
import com.kingdee.eas.custom.bills.PutPaymentFactory;
import com.kingdee.eas.custom.bills.PutPaymentInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementEntryInfo;
import com.kingdee.eas.custom.bills.ReceiptManagementFactory;
import com.kingdee.eas.custom.bills.ReceiptManagementInfo;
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
import com.kingdee.eas.custom.bizinterface.util.BillNumberUtil;
import com.kingdee.eas.custom.businessbills.lpr.AdjustStatusEnum;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryInfo;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.SummaryLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus;
import com.kingdee.eas.custom.businessbills.lpr.util.LPRUtils;
import com.kingdee.eas.custom.util.EleasingFacadeParm;
import com.kingdee.eas.custom.util.EleasingFacadeUtil;
import com.kingdee.eas.custom.util.EleasingInterfaceDealer;
import com.kingdee.eas.custom.util.GenVoucherBillUtil;
import com.kingdee.eas.custom.util.JSONResultUtil;
import com.kingdee.eas.custom.util.MyLogUtil;
import com.kingdee.eas.custom.util.MyMsg;
import com.kingdee.eas.custom.util.SysSupplierUtil;
import com.kingdee.eas.custom.util.UtilClass;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.BaseDataNoFoundException;
import com.kingdee.eas.custom.util.EleasingFacadeUtil.NoDataToSaveException;
import com.kingdee.eas.custom.util.genBillUtils.DealCloseAccountUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenAdjustInterestUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenBankAdvanceUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenBankRefundUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenContractUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenFirstDeliveryUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenFundPayUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenFundRevUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenMarginDeductionUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenPayconfirmBillUtil;
import com.kingdee.eas.custom.util.genBillUtils.GenRentRevUtil;
import com.kingdee.eas.tm.im.TaxpayerTypeEnum;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
/**
 * Eleasing业财一体化接口主体
 * @author YuShuSoft & FangWenTao
 * @updater weishengli @2020-12-15
 */
public class EleasingFacadeControllerBean extends AbstractEleasingFacadeControllerBean {
	
	/**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = 8148457029554752582L;
	//日志
	private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.businessbills.EleasingFacadeControllerBean");
	//测试接口	
	@Override
	protected String _test(Context ctx, String json) throws BOSException {
		// TODO Auto-generated method stub
		/*
		 * String sql="select * from T_init_importJSON "; IRowSet set =
		 * DbUtil.executeQuery(ctx, sql); try{ while(set.next()){
		 * 
		 * String myJson=set.getString("json"); String
		 * myType=set.getString("type"); String myDate=set.getString("date");
		 * Date date=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(myDate);
		 * String resultJson= getResultJson("1", "", "接收成功，EAS已暂存", false);
		 * ctx.put("runTime", date); ctx.put("revDate", date);
		 * if(myType.equals("rentBill")){ saveLogEntity(ctx, myJson, resultJson,
		 * "接口未执行", "rentBill", "未定", false, false, "T_bak_rentbill:???"); }
		 * else if(myType.equals("fundBill")){ saveLogEntity(ctx, myJson,
		 * resultJson, "接口未执行", "fundBill", "未定", false, false,
		 * "T_bak_fundBill:???"); } else if(myType.equals("contractBase")){
		 * saveLogEntity(ctx, myJson, resultJson, "接口未执行", "contractBase", "未定",
		 * false, false, "T_bak_contractBase:???"); } else
		 * if(myType.equals("preBill")){ saveLogEntity(ctx, myJson, resultJson,
		 * "接口未执行", "preBill", "未定", false, false, "T_bak_preBill:???"); } else
		 * if(myType.equals("payConfirm")){ saveLogEntity(ctx, myJson,
		 * resultJson, "接口未执行", "payConfirm", "未定", false, false,
		 * "T_bak_payConfirm:???"); } else if(myType.equals("closeAccount")){
		 * saveLogEntity(ctx, myJson, resultJson, "接口未执行", "closeAccount", "未定",
		 * false, false, "T_bak_closeAccount:???"); } else
		 * if(myType.equals("interestRateChange")){ saveLogEntity(ctx, myJson,
		 * resultJson, "接口未执行", "interestRateChange", "未定", false, false,
		 * "T_bak_interestRateChange:???"); } else
		 * if(myType.equals("marginDeduction")){ saveLogEntity(ctx, myJson,
		 * resultJson, "接口未执行", "marginDeduction", "未定", false, false,
		 * "T_bak_marginDeduction:???"); } else if(myType.equals("putPayment")){
		 * saveLogEntity(ctx, myJson, resultJson, "接口未执行", "putPayment", "未定",
		 * false, false, "T_bak_putPayment:???"); } else
		 * if(myType.equals("contractState")){ saveLogEntity(ctx, myJson,
		 * resultJson, "接口未执行", "contractState", "未定", false, false,
		 * "T_bak_contractState:???"); }
		 * } }catch(Exception e){}
		 * sql="delete from T_init_importJSON "; DbUtil.execute(ctx,sql);
		 */
		return json;
	}
	/**
	 * 接口处理-入口
	 * @param ctx
	 * @param json
	 * @param _eleasingCode
	 * @param typeNumber
	 * @param typeName
	 * @return
	 * @throws BOSException
	 */
	private String dealBill(Context ctx,String json,String _eleasingCode, String  _bizSysNo, String typeNumber) throws BOSException{
		//接口处理中需要用到的各种参数都记录在这个对象中	
		EleasingFacadeParm p=new EleasingFacadeParm(json,_eleasingCode, _bizSysNo,typeNumber,EleasingFacadeUtil.getInterfaceNameByNumber(typeNumber));
        EleasingInterfaceDealer dealer=new EleasingInterfaceDealer(ctx,p);    
		String rs=dealer.doWork();
		return rs;
	}
	
	
	//合同基本信息接口
	@Override
	protected String _contractBase(Context ctx, String json,String _eleasingCode, String _bizSysNo)throws BOSException {
		return dealBill(ctx, json, _eleasingCode, _bizSysNo, "contractBase");
	}
	//合同状态变更
	@Override
	protected String _contractState(Context ctx, String json,String _eleasingCode, String _bizSysNo)throws BOSException {
		return dealBill(ctx, json, _eleasingCode, _bizSysNo,  "contractState");
	}
	//资金核销
	@Override
	protected String _fundBill(Context ctx, String json,String _eleasingCode, String _bizSysNo) throws BOSException {
		return dealBill(ctx,json,_eleasingCode, _bizSysNo, "fundBill");
	}
	//租金核销
	@Override
	protected String _rentBill(Context ctx, String json,String _eleasingCode, String _bizSysNo) throws BOSException {
		return dealBill(ctx,json,_eleasingCode, _bizSysNo, "rentBill");
	}
	//预收
	@Override
	protected String _preBill(Context ctx, String json,String _eleasingCode, String _bizSysNo) throws BOSException {
		return dealBill(ctx,json,_eleasingCode, _bizSysNo, "preBill");
	}
	//保证金抵扣
	@Override
	protected String _marginDeduction(Context ctx, String json,String _eleasingCode, String _bizSysNo)throws BOSException {
		return dealBill(ctx, json, _eleasingCode, _bizSysNo,  "marginDeduction");
	}
	//首次投放
	@Override
	protected String _putPayment(Context ctx, String json,String _eleasingCode, String _bizSysNo) throws BOSException {
		return dealBill(ctx, json, _eleasingCode, _bizSysNo,  "putPayment");
	}
	//利率调整
	@Override
	protected String _payConfirm(Context ctx, String json, String eleasingCode, String _bizSysNo)throws BOSException {
		return  dealBill(ctx, json, eleasingCode, _bizSysNo,  "payConfirm");
	}
	@Override
	protected String _interestRateChange(Context ctx, String json,String _eleasingCode, String _bizSysNo)throws BOSException {
		return dealBill(ctx, json, _eleasingCode, _bizSysNo,  "interestRateChange");
	}
	//已弃用
	@Override
	protected String _queryInvoice(Context ctx, String json,String _eleasingCode) throws BOSException {
		return dealBill(ctx, json, _eleasingCode, null,  "queryInvoice");
	}
	//关账
	@Override
	protected String _closeAccount(Context ctx, String json,String _eleasingCode)throws BOSException {
		return dealBill(ctx, json, _eleasingCode, null, "closeAccount");
	}
	@Override
	protected String _customerChange(Context ctx, String csm,
			String eleasingCode) throws BOSException, EASBizException {
		//EX实现类
		return null;
	}
	@Override
	protected String _customerChange(Context ctx, String csm,
			String eleasingCode, String bizSysNo) throws BOSException,
			EASBizException {
		//EX实现类
		return null;
	}
}