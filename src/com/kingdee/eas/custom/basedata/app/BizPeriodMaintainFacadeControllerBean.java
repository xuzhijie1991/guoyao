package com.kingdee.eas.custom.basedata.app;
/**
 * 业务期间事务功能
 * @author weishengli
 * @date 2019-09-03
 */
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.apache.log4j.Logger;
import org.apache.taglibs.standard.lang.jpath.adapter.Convert;

import com.kingdee.bos.*;
import com.kingdee.bos.dao.ObjectNotFoundException;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.util.BOSUuid;

import java.lang.String;
import java.math.BigDecimal;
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

import com.kingdee.eas.base.message.BMCMessageFactory;
import com.kingdee.eas.base.message.BMCMessageInfo;
import com.kingdee.eas.base.message.MsgBizType;
import com.kingdee.eas.base.message.MsgPriority;
import com.kingdee.eas.base.message.MsgStatus;
import com.kingdee.eas.base.message.MsgType;
import com.kingdee.eas.base.permission.UserFactory;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolCollection;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.CtrlUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.BankAccountCollection;
import com.kingdee.eas.custom.basedata.BankAccountFactory;
import com.kingdee.eas.custom.basedata.BizPeriodSigleWayCollection;
import com.kingdee.eas.custom.basedata.BizPeriodSigleWayFactory;
import com.kingdee.eas.custom.basedata.BizPeriodSigleWayInfo;
import com.kingdee.eas.custom.basedata.IBizPeriodSigleWay;
import com.kingdee.eas.custom.basedata.util.AdjustmentHandleTask;
import com.kingdee.eas.custom.bills.IncomeDistributionCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionEntryInfo;
import com.kingdee.eas.custom.bills.IncomeDistributionFactory;
import com.kingdee.eas.custom.bills.IncomeDistributionInfo;
import com.kingdee.eas.custom.bills.IncomeLogCollection;
import com.kingdee.eas.custom.bills.IncomeLogFactory;
import com.kingdee.eas.custom.bills.IncomeSummaryCollection;
import com.kingdee.eas.custom.bills.IncomeSummaryFactory;
import com.kingdee.eas.custom.bills.PutPaymentCollection;
import com.kingdee.eas.custom.bills.PutPaymentFactory;
import com.kingdee.eas.custom.bills.PutPaymentInfo;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigFactory;
import com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo;
import com.kingdee.eas.custom.bizinterface.IBizInterfaceConfig;
import com.kingdee.eas.custom.bizinterface.IInvoiceIntefaceLog;
import com.kingdee.eas.custom.bizinterface.IInvoiceMapping;
import com.kingdee.eas.custom.bizinterface.IInvoiceMappingMoreInvoiceEntry;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryFactory;
import com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterCollection;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterEntryInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterFactory;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterFundEntryInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageAssEntryInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageEntryCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageEntryFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageEntryInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.IReceiptPrintingBill;
import com.kingdee.eas.custom.businessbills.IncomeDisUtil;
import com.kingdee.eas.custom.businessbills.InterfaceLogCollection;
import com.kingdee.eas.custom.businessbills.InterfaceLogFactory;
import com.kingdee.eas.custom.businessbills.InterfaceLogInfo;
import com.kingdee.eas.custom.businessbills.InvoiceTypeEnum;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillCollection;
import com.kingdee.eas.custom.businessbills.ReceiptPrintingBillFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractAssEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractRevCalEntryInfo;
import com.kingdee.eas.custom.businessbills.incomeType;
import com.kingdee.eas.custom.businessbills.interfaceType;
import com.kingdee.eas.custom.businessbills.tenantStatus;
import com.kingdee.eas.custom.businessbills.lpr.AdjustStatusEnum;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRCollection;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryCollection;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryFactory;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryInfo;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRCollection;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRFactory;
import com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo;
import com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysFactory;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysSourceSysEntryCollection;
import com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysSourceSysEntryFactory;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.eas.custom.util.IncomeDisUtilNew;
import com.kingdee.eas.custom.util.RefreshVoucherUtil;
import com.kingdee.eas.custom.util.UtilClass;
import com.kingdee.eas.custom.util.incomeDis.IncomeDisUtilEx;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.tm.im.IMakeInvoice;
import com.kingdee.eas.tm.im.MakeInvoiceCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.MultiThreadUtils;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;

public class BizPeriodMaintainFacadeControllerBean extends AbstractBizPeriodMaintainFacadeControllerBean{
	 /**
	 * 序列化标记
	 */
	private static final long serialVersionUID = -1222429621670886500L;
	//日志对象
	private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.basedata.app.BizPeriodMaintainControllerBean");
	//业务期间维护对象
    protected String _bizPeriodMaintain(Context ctx)throws BOSException, EASBizException {
    	/*
    	 * 操作：
    	 * 	1、查询会计期间；
    	 * 	2、查询当前会计期间；
    	 * 	3、获取业务期间相关信息；
    	 * 	4、对应业务期间信息调整；
    	 */
    	//当前CU
    	CompanyOrgUnitInfo FU = ContextUtil.getCurrentFIUnit(ctx);
    	CtrlUnitInfo CU = ContextUtil.getCurrentCtrlUnit(ctx);
    	//数据库操作对象
    	IBizPeriodSigleWay instance = null;
    	if (ctx != null) {//区分服务器和客户端
			instance = BizPeriodSigleWayFactory.getLocalInstance(ctx);
		}else{
			instance = BizPeriodSigleWayFactory.getRemoteInstance();
		}
    	//错误信息承载对象
    	StringBuffer errorMsg = new StringBuffer("");
    	//查询当前会计期间
    	PeriodInfo currentPeriod = getCurrentPeriod(ctx);
    	if (currentPeriod != null && instance != null) {
    		//前置·更新条件·是否当前期间
    		SelectorItemCollection sc = new SelectorItemCollection();
    		sc.add(new SelectorItemInfo("isCurrentPeriod"));
    		//前置·更新条件·是否关账
    		SelectorItemCollection sc2 = new SelectorItemCollection();
    		sc2.add(new SelectorItemInfo("isClost"));
    		sc2.add(new SelectorItemInfo("closeTime"));
    		//当前会计期间的内容·年份·期间编码
    		int year = currentPeriod.getPeriodYear();
    		int number = currentPeriod.getPeriodNumber();
    		//业务期间·满足当前期间
    		BizPeriodSigleWayInfo bizPeriodSigleWayInfo = instance.getBizPeriodSigleWayInfo("where periodYear = "+year +" and periodNumber = "+number +"and company = '"+FU.getId()+"' and CU = '"+CU.getId()+"'");    		
    		//设置为当前业务期间
    		if (bizPeriodSigleWayInfo != null) {
    			//先将其他当前业务期间置为非当前业务期间-一般只存在一个，规避极端情况
    			BizPeriodSigleWayCollection bizPeriodSigleWayCollection = instance.getBizPeriodSigleWayCollection("where isCurrentPeriod = 1 and company = '"+FU.getId()+"' and CU = '"+CU.getId()+"'");
    			if (bizPeriodSigleWayCollection.size() > 0) {
					for (int i = 0; i < bizPeriodSigleWayCollection.size(); i++) {
						BizPeriodSigleWayInfo tempInfo = bizPeriodSigleWayCollection.get(i);
						tempInfo.setIsCurrentPeriod(false);
						instance.updatePartial(tempInfo, sc);
					}
				}
    			//更新对应业务期间为当前业务期间
    			bizPeriodSigleWayInfo.setIsCurrentPeriod(true);
    			instance.updatePartial(bizPeriodSigleWayInfo, sc);
			}else{
				logger.error("业务期间中无对应当前会计期间的记录！");
				errorMsg.append("业务期间中无对应当前会计期间的记录，请查看！\n");
			}
    		//业务期间集合·满足是否关账
    		BizPeriodSigleWayCollection tempConnection = instance.getBizPeriodSigleWayCollection("select * where isClost is not null and company = '"+FU.getId()+"' and CU = '"+CU.getId()+"' order by periodYear asc,startTime asc");
    		//设置是否关账
    		for (int i = 0; i < tempConnection.size(); i++) {
    			//业务期间遍历
    			BizPeriodSigleWayInfo sigleWayInfo = tempConnection.get(i);
    			//业务期间年份
    			int periodYear = sigleWayInfo.getPeriodYear();
    			//业务期间编码
    			String periodNumber = sigleWayInfo.getPeriodNumber();
    			//如果业务期间在当前期间之前，则为关账？
    			if(periodYear < currentPeriod.getPeriodYear() || (periodYear<=currentPeriod.getPeriodYear() && Integer.parseInt(periodNumber)<currentPeriod.getPeriodNumber())){
    				//更新为关账
    				sigleWayInfo.setIsClost(true);
    				//设置关账时间
    				sigleWayInfo.setCloseTime(new Date());
    				//更新操作
    				instance.updatePartial(sigleWayInfo, sc2);
    			}
			}
		}else{
			logger.error("查询当前会计期间失败或获取业务期间数据库操作对象失败！");
			errorMsg.append("查询当前会计期间失败或获取业务期间数据库操作对象失败，请查看！\n");
		}
    	return errorMsg.toString();
    }
    
    /**
     * 已作废  2024-10-21
     */
    /**
     *重新执行回传发票的动作
     *@param preDayNumber 同步范围，包含前几天
     *@param ctx 上下文对象
     *@author weishengli
     *@date 2020-05-21
     */
    @Override
	protected void _redoInvoiceResponse(Context ctx, int preDayNumber) throws BOSException, EASBizException {
		/*
		 * step1：查询符合条件的开票单
		 * step2：执行回传动作
		 * step3：更新税务数据映射
		 * @note 异常捕获-持久化到中间表中
		 */
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	//step0：获取时间范围
    	Date dateNow = new Date();
    	Date dateBefore = UtilClass.getDateBefore(dateNow,preDayNumber);
    	//区分服务器和客户端
    	IMakeInvoice instance;
		if (ctx != null) {
			instance = MakeInvoiceFactory.getLocalInstance(ctx);
		}else{
			instance = MakeInvoiceFactory.getRemoteInstance();
		}
    	//step1：查询符合条件的开票单
		MakeInvoiceCollection makeInvoiceCollection = instance.getMakeInvoiceCollection("WHERE invoiceDate >= '"+sdf.format(dateBefore)+"' AND invoiceDate <= '"+sdf.format(dateNow)+"' AND status = 4");
		ArrayList<String> selectedIdValues = new ArrayList<String>();
		for (int i = 0; i < makeInvoiceCollection.size(); i++) {
			selectedIdValues.add(makeInvoiceCollection.get(i).getId().toString());
		}
		//step2：执行回传动作
    	if(selectedIdValues.size() > 0){
    		try {
				//封装回传数据
				com.alibaba.fastjson.JSONObject resData = packageResponseData(selectedIdValues,ctx);
				com.alibaba.fastjson.JSONArray array = resData.getJSONArray("data");
				if(array != null && array.size() > 0){
					IInvoiceIntefaceLog iiiinstance;
					if (ctx != null) {
						iiiinstance = InvoiceIntefaceLogFactory.getLocalInstance(ctx);
					}else{
						iiiinstance = InvoiceIntefaceLogFactory.getRemoteInstance();
					}
					iiiinstance.callEleasingInterfaceRes(resData.toJSONString());
				}else{
					logger.error("部分开票单不属于Eleasing接口流程单据，不可用于回传，请检查。");
				}
				/*
				 * step3：更新税务数据映射
				 * @author&date weishengli&2019-11-15
				 */
				updateInvoiceMapping(ctx,selectedIdValues);
			} catch (Exception e) {
				//捕获异常信息
				logger.error("开票回传事务执行失败，原因："+e.getMessage());
			}
    	}
	}
    
    /**
     *重新执行回传收据的动作
     *@param preDayNumber 同步范围，包含前几天
     *@param ctx 上下文对象
     *@author weishengli
     *@date 2020-05-21
     */
	@Override
	protected void _redoPrintBillResponse(Context ctx, int preDayNumber) throws BOSException {
		/*
		 * step1：查询符合条件的收据
		 * step2：执行回传动作
		 * step3：更新税务数据映射
		 * @note 异常捕获-持久化到中间表中
		 */
    	try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			//step0：获取时间范围
			Date dateNow = new Date();
			Date dateBefore = UtilClass.getDateBefore(dateNow,preDayNumber);
			//step1：查询符合条件的开票单
			 IReceiptPrintingBill remoteInstance = null;
			if (ctx != null) {
				remoteInstance = ReceiptPrintingBillFactory.getLocalInstance(ctx);
			}else{
				remoteInstance = ReceiptPrintingBillFactory.getRemoteInstance();
			}
			ReceiptPrintingBillCollection receiptPrintingBillCollection = remoteInstance.getReceiptPrintingBillCollection("WHERE bizDate >= '"+sdf.format(dateBefore)+"' AND bizDate <= '"+sdf.format(dateNow)+"' AND isPrint = 1 AND printNumber >= 1");
			//step2：执行回传动作
			IReceiptPrintingBill irrbInstance;
			if (ctx != null) {
				irrbInstance = ReceiptPrintingBillFactory.getLocalInstance(ctx);
			}else{
				irrbInstance = ReceiptPrintingBillFactory.getRemoteInstance();
			}
			String vsUpdateString = "UPDATE T_BIZ_InvoiceMapping set XXX=XXX where XXX=XXX";
			java.sql.Connection conn = this.getConnection(ctx);
			//https://vip.kingdee.com/article/43437086515724301?productLineId=8
			//stmt.executeUpdate(updateString);
			java.sql.PreparedStatement ps = null;		
			conn.setAutoCommit(true);
			ps = conn.prepareStatement(vsUpdateString);
			
			for (int i = 0; i < receiptPrintingBillCollection.size(); i++) {
				irrbInstance.afterPrint(receiptPrintingBillCollection.get(i));
			}
			ps.execute();
		} catch (Exception e) {
			logger.info("收据回传事务执行失败...原因："+e.getMessage());
		}
	}
	
    /**
     * 获取当前会计期间
     * @param ctx 
     * @return
     * @throws BOSException
     * @throws EASBizException
     */
	private PeriodInfo getCurrentPeriod(Context ctx) throws BOSException, EASBizException {
		CompanyOrgUnitInfo companyInfo= null;
		if (ctx != null) {
			companyInfo = ContextUtil.getCurrentFIUnit(ctx);//获取当前公司组织
		}else{
			companyInfo = SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
		}
		PeriodInfo currentPeriod = GlUtils.getCurrentPeriod(ctx, companyInfo.getId().toString());
    	logger.info("→当前为：会计期间："+currentPeriod+",组织为："+companyInfo.getName()+"!");
    	return currentPeriod;
	}
	
	/**
	 * 前提：项目封包，利息收入、咨询费、手续费从当月开始擦掉；
	 * 关账后将总账数据（收入分布数据）进行反写
	 * shenlingchao
	 */
	@Override
	protected String _glUpdateIncomeData(Context ctx) throws BOSException {
		int period = 0;
		//公司+ 期间
		SystemStatusCtrolCollection sc = SystemStatusCtrolFactory.getLocalInstance(ctx).getSystemStatusCtrolCollection("select *,company.*,currentPeriod.* where  systemStatus.name ='"+ SystemEnum.GENERALLEDGER_VALUE+"' and currentPeriod is not null ");
//		SimpleDateFormat format = new SimpleDateFormat("yyyy");
//		Date date = new Date();
//		String year= format.format(date);
		String runMsg="";
		String year = null ;
		for (int i = 0; i < sc.size(); i++) {
			String id = sc.get(i).getCurrentPeriod().getId().toString();
			CompanyOrgUnitInfo comp = sc.get(i).getCompany();
			CtrlUnitInfo cu=comp.getCU();
			try {
 				PeriodInfo currentPeriod = PeriodFactory.getLocalInstance(ctx).getPeriodInfo(new ObjectUuidPK(id));
 				year = String.valueOf(currentPeriod.getPeriodYear());
				int number  = currentPeriod.getNumber();
				if(number == Integer.valueOf(year+"01")){
					period = number - 89 ;
					year = String.valueOf((Integer.valueOf(year)-1));
				}else{
					period = number-1;
				}
				
			} catch (EASBizException e) {
				e.printStackTrace();
			}
			//period为当期期间的上一个期间
			//year是当期期间的上一个期间的所属年
			String firstPeriod = year+"01";
			StringBuffer sb = new StringBuffer();
		//拼期间
		sb.append("SELECT fdebitfor, fcreditfor AS result1 , fcreditfor - fdebitfor AS resultaa, AcctCode , AcctDesc, CentCode, CentDesc,0-FMONTHPNLLOCAL as result FROM ( " +
				" SELECT b.FMONTHPNLLOCAL,b.FPERIOD, c.fnumber AS EntCode, c.fname_l2 AS EntDesc, av.FNUMBER AS AcctCode, av.FNAME_l2 AS AcctDesc , CASE WHEN hcc.FNUMBER IS NULL THEN N'<NONE>' ELSE hcc.FNUMBER END AS CentCode , CASE WHEN hcc.fname_l2 IS NULL THEN N'<NONE>' ELSE hcc.fname_l2 END AS CentDesc , CASE WHEN ha.fnumber IS NULL THEN N'<NONE>' ELSE ha.fnumber END AS DeptCode , CASE WHEN ha.fname_l2 IS NULL THEN N'<NONE>' ELSE ha.fname_l2 END AS DeptDesc , CASE WHEN hm.FNUMBER IS NULL THEN N'<NONE>' ELSE hm.FNUMBER END AS ProdCode , CASE WHEN hm.fname_l2 IS NULL THEN N'<NONE>' ELSE hm.fname_l2 END AS ProdDesc , CASE WHEN hcus.FNUMBER IS NULL THEN N'<NONE>' ELSE hcus.FNUMBER END AS CustCode , CASE WHEN hcus.FNAME_l2 IS NULL THEN N'<NONE>' ELSE hcus.FNAME_l2 END AS CustDesc , CASE WHEN hs.FNUMBER IS NULL THEN N'<NONE>' ELSE hs.FNUMBER END AS SuppCode , CASE WHEN hs.fname_l2 IS NULL THEN N'<NONE>' ELSE hs.fname_l2 END AS SuppDesc , CASE WHEN hga.FNUMBER IS NULL THEN N'<NONE>' ELSE hga.FNUMBER END AS IcpCode , CASE WHEN hga.FNAME_l2 IS NULL THEN N'<NONE>' ELSE hga.FNAME_l2 END AS IcpDesc , CASE WHEN hc.FNUMBER IS NULL THEN N'<NONE>' ELSE hc.FNUMBER END AS CompCode , CASE WHEN hc.FNAME_l2 IS NULL THEN N'<NONE>' ELSE hc.FNAME_l2 END AS CompDesc, bb.fnumber AS CurrCode, bb.fname_l2 AS CurrDesc, bs.FBeginBalanceLocal AS BookAmtBeg, b.FYearDebitLocal AS BookAmtDR , b.FYearCreditLocal AS BookAmtCR, b.FEndBalanceLocal AS BookAmtBal, b.FYearPnLLocal AS BookAmtPlBal, bs.FBeginBalanceFor AS CurrAmtBeg, b.FYearDebitFor AS CurrAmtDR , b.FYearCreditFor AS CurrAmtCR, b.FEndBalanceFor AS CurrAmtBal, b.FYearPnLFor AS CurrAmtPlBal, b.fdebitfor AS fdebitfor, b.fcreditfor AS fcreditfor " +
				" FROM T_GL_ASSISTBALANCE_5F b " +
				" LEFT JOIN T_GL_ASSISTBALANCE_5F bs ON b.forgunitid = bs.forgunitid AND b.faccountid = bs.faccountid AND b.FAssistGrpId = bs.FAssistGrpId AND b.fcurrencyid = bs.fcurrencyid  " +
				" AND bs.FPERIOD = '"+firstPeriod+"'" +//年余额
				" INNER JOIN T_BD_AccountView av ON av.FID = b.FAccountID AND av.FIsLeaf = 1 and av.fcompanyid='"+comp.getId()+"' INNER JOIN T_BD_AssistantHG hg ON hg.FID = b.FAssistGrpId " +
				" INNER JOIN T_ORG_COMPANY C ON C.FID = b.FORGUNITID " +
				" INNER JOIN T_BD_CURRENCY bb ON bb.fid = b.FCURRENCYID " +
				" LEFT JOIN T_ORG_COMPANY hc ON hc.fid = hg.FCOMPANYORGID " +
				" LEFT JOIN T_ORG_COSTCENTER ha ON ha.FID = hg.FCOSTORGID " +
				" LEFT JOIN T_BD_GeneralAsstActType hcc ON hcc.fid = hg.FGeneralAssActType1ID " +
				" LEFT JOIN T_BD_MATERIAL hm ON hm.FID = hg.FMATERIALID " +
				" LEFT JOIN t_bd_supplier hs ON hs.fid = hg.FPROVIDERID " +
				" LEFT JOIN t_bd_customer hcus ON hcus.fid = hg.FCUSTOMERID " +
				" LEFT JOIN T_BD_GeneralAsstActType hga ON hga.fid = hg.FGeneralAssActType8ID " +
				" UNION ALL"+
				" SELECT b.FMONTHPNLLOCAL,b.FPERIOD, c.fnumber AS EntCode, c.fname_l2 AS EntDesc, av.FNUMBER AS AcctCode, av.FNAME_l2 AS AcctDesc , N'<NONE>' AS CentCode, N'<NONE>' AS CentDesc, N'<NONE>' AS DeptCode, N'<NONE>' AS DeptDesc, N'<NONE>' AS ProdCode , N'<NONE>' AS ProdDesc, N'<NONE>' AS CustCode, N'<NONE>' AS CustDesc, N'<NONE>' AS SuppCode, N'<NONE>' AS SuppDesc , N'<NONE>' AS IcpCode, N'<NONE>' AS IcpDesc, N'<NONE>' AS CompCode, N'<NONE>' AS CompDesc, bb.fnumber AS CurrCode , bb.fname_l2 AS CurrDesc, bs.FBeginBalanceLocal AS BookAmtBeg, b.FYearDebitLocal AS BookAmtDR, b.FYearCreditLocal AS BookAmtCR, b.FEndBalanceLocal AS BookAmtBal , b.FYearPnLLocal AS BookAmtPlBal, bs.FBeginBalanceFor AS CurrAmtBeg, b.FYearDebitFor AS CurrAmtDR, b.FYearCreditFor AS CurrAmtCR, b.FEndBalanceFor AS CurrAmtBal , b.FYearPnLFor AS CurrAmtPlBal, b.fdebitfor AS fdebitfor, b.fcreditfor AS fcreditfor "+
				" FROM T_GL_ACCOUNTBALANCE_5F b "+
				" LEFT JOIN t_gl_accountbalance_5F bs ON b.forgunitid = bs.forgunitid AND b.faccountid = bs.faccountid AND b.fcurrencyid = bs.fcurrencyid "+
				" AND bs.FPERIOD = '"+firstPeriod+"'"+//年余额
				" INNER JOIN T_BD_AccountView av ON av.FID = b.FAccountID AND av.FCAA IS NULL AND av.FIsLeaf = 1 and av.fcompanyid='"+comp.getId()+"' "+
				" INNER JOIN T_ORG_COMPANY C ON C.FID = b.FORGUNITID "+
				" INNER JOIN T_BD_CURRENCY bb ON bb.fid = b.FCURRENCYID ) A "+
				" WHERE A.FPERIOD = '"+period+"' "+ 
		//		" WHERE A.FPERIOD = '"+period+"' and CentCode = 'PL2016000386-01' "+ 
				" AND A.AcctCode IN ( '6001001001', '6001001002', '6001001003', '6001002001', '6001002002', '6001003001', '6001003003' ) "+
				" GROUP BY AcctCode, AcctDesc, CentCode, CentDesc, fdebitfor, fcreditfor,FMONTHPNLLOCAL");
				IRowSet it=DbUtil.executeQuery(ctx, sb.toString());
				try {
					TenantContractCollection tc=null;
					TenantContractRevCalEntryCollection trc = null;
					String msg=comp.getName()+"，计算期间："+period+"，共"+it.size()+"条";
					runMsg+=msg+"\r\n";
					System.out.println(msg);
					while(it.next()){
						String project = it.getString("CentCode");
						System.out.println(project+"开始");
						String incomeNumber = it.getString("AcctCode");
						//查询此合同
						tc = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,RevCalEntry.* where number = '"+project+"' and isLast = 1 " );
                        
						//查询此合同的收入分布此期间的分录
						trc = TenantContractRevCalEntryFactory.getLocalInstance(ctx).getTenantContractRevCalEntryCollection("select *,parent.*,parent.project where parent.number = '"+project+"' and parent.isLast = 1 and period = '"+period+"' and parent.cu.id = '"+comp.getId()+"'");
						
                        
                        
                        if(tc.size()>0){//合同得保证有
                        //int w = 1/0;
					    //查询合同对应的收入分布表头
					    IncomeDistributionCollection distributionCollection = IncomeDistributionFactory.getLocalInstance(ctx).getIncomeDistributionCollection("select entrys.*,*,biznumber.* where biznumber.id = '"+tc.get(0).getId()+"'");
						//查询合同对应的收入汇总
						IncomeSummaryCollection summaryCollection = IncomeSummaryFactory.getLocalInstance(ctx).getIncomeSummaryCollection("select *,biznumber.* where biznumber.id = '"+tc.get(0).getId()+"'");
								
							
						if(trc.size()>0){ //合同此期间收入分布存在的情况
							SelectorItemCollection tensC = new SelectorItemCollection();
	                         if("6001001001".equals(incomeNumber)){
								//利息
								trc.get(0).setNoTaxAccrualBud(it.getBigDecimal("result"));
								trc.get(0).setNoTaxInterest(it.getBigDecimal("result"));
								tensC.add(new SelectorItemInfo("noTaxInterest"));
								//tensC.add(new SelectorItemInfo("noTaxAccrualBud"));
							}else if("6001001002".equals(incomeNumber)){
								//咨询费
								trc.get(0).setNoTaxConsultFee(it.getBigDecimal("result"));
								trc.get(0).setNoTaxConsultFeeBud(it.getBigDecimal("result"));
								tensC.add(new SelectorItemInfo("noTaxConsultFee"));
								//tensC.add(new SelectorItemInfo("noTaxConsultFeeBud"));
							}else if("6001001003".equals(incomeNumber)){
								//手续费
								trc.get(0).setNoTaxHandFeeBud(it.getBigDecimal("result"));
								trc.get(0).setNoTaxHandFee(it.getBigDecimal("result"));
								tensC.add(new SelectorItemInfo("noTaxHandFee"));
								//tensC.add(new SelectorItemInfo("noTaxHandFeeBud"));
							}else if("6001002001".equals(incomeNumber)){
								//利息
								trc.get(0).setNoTaxAccrualBud(it.getBigDecimal("result"));
								trc.get(0).setNoTaxInterest(it.getBigDecimal("result"));
								tensC.add(new SelectorItemInfo("noTaxInterest"));
								//tensC.add(new SelectorItemInfo("noTaxAccrualBud"));
							}else if("6001002002".equals(incomeNumber)){
								//手续费
								trc.get(0).setNoTaxHandFeeBud(it.getBigDecimal("result"));
								trc.get(0).setNoTaxHandFee(it.getBigDecimal("result"));
								tensC.add(new SelectorItemInfo("noTaxHandFee"));
								//tensC.add(new SelectorItemInfo("noTaxHandFeeBud"));
							}else if("6001003001".equals(incomeNumber)){
								//利息
								trc.get(0).setNoTaxAccrualBud(it.getBigDecimal("result"));
								trc.get(0).setNoTaxInterest(it.getBigDecimal("result"));
								tensC.add(new SelectorItemInfo("noTaxInterest"));
								//tensC.add(new SelectorItemInfo("noTaxAccrualBud"));
							}else if("6001003003".equals(incomeNumber)){
								//手续费
								trc.get(0).setNoTaxHandFeeBud(it.getBigDecimal("result"));
								trc.get(0).setNoTaxHandFee(it.getBigDecimal("result"));
								tensC.add(new SelectorItemInfo("noTaxHandFee"));
								//tensC.add(new SelectorItemInfo("noTaxHandFeeBud"));
							}
							//收入分布咨询费收入汇总
							BigDecimal sumIncomeCon = BigDecimal.ZERO;
							//收入分布手续费收入汇总
							BigDecimal sumIncomeCha = BigDecimal.ZERO;
							//收入分布利息收入汇总
							BigDecimal sumIncomeInt = BigDecimal.ZERO;
							
							if(distributionCollection.size()>0){//此合同存在收入分布实体
								//查找合同对应的收入分布的分录
								IncomeDistributionEntryCollection distributionEntryCollection = IncomeDistributionEntryFactory.getLocalInstance(ctx).getIncomeDistributionEntryCollection("select *,parent.* where parent.id = '"+distributionCollection.get(0).getId()+"'");
								
								boolean findPeriod=false;
								boolean findIncomeNumber=false;
								
								for (int j = 0; j < distributionEntryCollection.size(); j++) { //遍历所有期间，所有款项
									IncomeDistributionEntryInfo distributionEntryInfo = distributionEntryCollection.get(j);
									if(Integer.valueOf(distributionEntryInfo.getPeriod()) == period){
										findPeriod=true;
										
										if("6001001001".equals(incomeNumber)&&distributionEntryInfo.getIncomeType().equals(incomeType.INTERESTINCOME)){
											//利息
											findIncomeNumber=true;
											distributionEntryInfo.setDistributionSum(it.getBigDecimal("result"));
										}else if("6001001002".equals(incomeNumber)&&distributionEntryInfo.getIncomeType().equals(incomeType.CONSULTINGFEES)){
											//咨询费
											findIncomeNumber=true;
											distributionEntryInfo.setDistributionSum(it.getBigDecimal("result"));
										}else if("6001001003".equals(incomeNumber)&&distributionEntryInfo.getIncomeType().equals(incomeType.POUNDAGE)){
											//手续费
											findIncomeNumber=true;
											distributionEntryInfo.setDistributionSum(it.getBigDecimal("result"));
										}else if("6001002001".equals(incomeNumber)&&distributionEntryInfo.getIncomeType().equals(incomeType.INTERESTINCOME)){
											//利息
											findIncomeNumber=true;
											distributionEntryInfo.setDistributionSum(it.getBigDecimal("result"));
										}else if("6001002002".equals(incomeNumber)&&distributionEntryInfo.getIncomeType().equals(incomeType.POUNDAGE)){
											//手续费
											findIncomeNumber=true;
											distributionEntryInfo.setDistributionSum(it.getBigDecimal("result"));
										}else if("6001003001".equals(incomeNumber)&&distributionEntryInfo.getIncomeType().equals(incomeType.INTERESTINCOME)){
											//利息
											findIncomeNumber=true;
											distributionEntryInfo.setDistributionSum(it.getBigDecimal("result"));
										}else if("6001003003".equals(incomeNumber)&&distributionEntryInfo.getIncomeType().equals(incomeType.POUNDAGE)){
											//手续费
											findIncomeNumber=true;
											distributionEntryInfo.setDistributionSum(it.getBigDecimal("result"));
										}
										SelectorItemCollection itemCollection = new SelectorItemCollection();
										itemCollection.add(new SelectorItemInfo("distributionSum"));
										IncomeDistributionEntryFactory.getLocalInstance(ctx).updatePartial(distributionEntryInfo, itemCollection);
									}
									if(distributionEntryInfo.getIncomeType().equals(incomeType.CONSULTINGFEES)){
										sumIncomeCon = sumIncomeCon.add(distributionEntryInfo.getDistributionSum());
									}
									if(distributionEntryInfo.getIncomeType().equals(incomeType.POUNDAGE)){
										sumIncomeCha = sumIncomeCha.add(distributionEntryInfo.getDistributionSum());
									}
									if(distributionEntryInfo.getIncomeType().equals(incomeType.INTERESTINCOME)){
										sumIncomeInt = sumIncomeInt.add(distributionEntryInfo.getDistributionSum());
									}
								} //期间款项遍历结束
								
								
								//处理意外情况，没有此款项此期间的收入分布实体分录，也要补
								//这种情况应该仅仅发生在通过此方法先补了此期间一个款项收入分布实体分录，但是又要添加另一个款项的分录时
								if(!findPeriod||!findIncomeNumber){
								
									//判断款项
								incomeType itp=incomeType.CLEAR;
								if("6001001001".equals(incomeNumber)){
									//利息
									itp=incomeType.INTERESTINCOME;							
								}else if("6001001002".equals(incomeNumber)){
									//咨询费
								itp=incomeType.CONSULTINGFEES;					
								}else if("6001001003".equals(incomeNumber)){
									//手续费
								itp=incomeType.POUNDAGE;									
								}else if("6001002001".equals(incomeNumber)){
									//利息
									itp=incomeType.INTERESTINCOME;									
								}else if("6001002002".equals(incomeNumber)){
									//手续费
									itp=incomeType.POUNDAGE;								
								}else if("6001003001".equals(incomeNumber)){
									//利息
									itp=incomeType.INTERESTINCOME;									
								}else if("6001003003".equals(incomeNumber)){
									//手续费
									itp=incomeType.POUNDAGE;								
								}
								IncomeDistributionInfo di = distributionCollection.get(0);
								IncomeDistributionEntryInfo dei =new IncomeDistributionEntryInfo();
								dei.setId(BOSUuid.create(dei.getBOSType()));
								dei.setParent(di);
								dei.setIncomeType(itp);
								dei.setBizType(tc.get(0).getTenBizType());
								dei.setPeriod(Integer.toString(period));
								dei.setDistributionSum(it.getBigDecimal("result"));
								
								di.getEntrys().add(dei);
								
								IncomeDistributionFactory.getLocalInstance(ctx).save(di);
								
								if(itp.equals(incomeType.CONSULTINGFEES)){
									sumIncomeCon = sumIncomeCon.add(dei.getDistributionSum());
								}
								if(itp.equals(incomeType.POUNDAGE)){
									sumIncomeCha = sumIncomeCha.add(dei.getDistributionSum());
								}
								if(itp.equals(incomeType.INTERESTINCOME)){
									sumIncomeInt = sumIncomeInt.add(dei.getDistributionSum());
								}
								
								}//意外处理完毕
								
								if(summaryCollection.size()>0){ //存在收入汇总实体
									for (int j = 0; j < summaryCollection.size(); j++) {
										if(summaryCollection.get(j).getIncomeType().equals(incomeType.CONSULTINGFEES)){
											summaryCollection.get(j).setDistributionSum(sumIncomeCon);
											summaryCollection.get(j).setDifference(sumIncomeCon.subtract(summaryCollection.get(j).getNoTaxAmount().add(summaryCollection.get(j).getAdjustAmount())));	
										}
										if(summaryCollection.get(j).getIncomeType().equals(incomeType.POUNDAGE)){
											summaryCollection.get(j).setDistributionSum(sumIncomeCha);
											summaryCollection.get(j).setDifference(sumIncomeCha.subtract(summaryCollection.get(j).getNoTaxAmount().add(summaryCollection.get(j).getAdjustAmount())));	
										}
										if(summaryCollection.get(j).getIncomeType().equals(incomeType.INTERESTINCOME)){
											summaryCollection.get(j).setDistributionSum(sumIncomeInt);
											summaryCollection.get(j).setDifference(sumIncomeInt.subtract(summaryCollection.get(j).getNoTaxAmount().add(summaryCollection.get(j).getAdjustAmount())));	
										}
										SelectorItemCollection itemCollection = new SelectorItemCollection();
										itemCollection.add(new SelectorItemInfo("distributionSum"));
										itemCollection.add(new SelectorItemInfo("difference"));
										IncomeSummaryFactory.getLocalInstance(ctx).updatePartial(summaryCollection.get(j), itemCollection);
									}
								}
							}//else 合同没有收入分布实体，不应该
							TenantContractRevCalEntryFactory.getLocalInstance(ctx).updatePartial(trc.get(0), tensC);
						}
						else{ //合同存在，但是此期间收入分布分录不存在，要补
							if(it.getBigDecimal("result").compareTo(BigDecimal.ZERO)==0){ //等于零就跳过
								continue;
							}
							int maxSeq=1;
							for(int k=0;k<tc.get(0).getRevCalEntry().size();k++){
								if(tc.get(0).getRevCalEntry().get(k).getSeq()>=maxSeq){
									maxSeq=tc.get(0).getRevCalEntry().get(k).getSeq();
								}
							}

							TenantContractRevCalEntryInfo trcei=new TenantContractRevCalEntryInfo();
							trcei.setId(BOSUuid.create(trcei.getBOSType()));
							trcei.setParent(tc.get(0));
							//字段初始化
							trcei.setSeq(maxSeq);
							trcei.setNoTaxAccrualBud(BigDecimal.ZERO);
							trcei.setNoTaxInterest(BigDecimal.ZERO);
							trcei.setNoTaxConsultFee(BigDecimal.ZERO);
							trcei.setNoTaxConsultFeeBud(BigDecimal.ZERO);
							trcei.setNoTaxHandFeeBud(BigDecimal.ZERO);
							trcei.setNoTaxHandFee(BigDecimal.ZERO);
							trcei.setPeriod(Integer.toString(period));
							if("6001001001".equals(incomeNumber)){
								//利息
								trcei.setNoTaxAccrualBud(it.getBigDecimal("result"));
								trcei.setNoTaxInterest(it.getBigDecimal("result"));
							}else if("6001001002".equals(incomeNumber)){
								//咨询费
								trcei.setNoTaxConsultFee(it.getBigDecimal("result"));
								trcei.setNoTaxConsultFeeBud(it.getBigDecimal("result"));
					
							}else if("6001001003".equals(incomeNumber)){
								//手续费
								trcei.setNoTaxHandFeeBud(it.getBigDecimal("result"));
								trcei.setNoTaxHandFee(it.getBigDecimal("result"));
							}else if("6001002001".equals(incomeNumber)){
								//利息
								trcei.setNoTaxAccrualBud(it.getBigDecimal("result"));
								trcei.setNoTaxInterest(it.getBigDecimal("result"));
							}else if("6001002002".equals(incomeNumber)){
								//手续费
								trcei.setNoTaxHandFeeBud(it.getBigDecimal("result"));
								trcei.setNoTaxHandFee(it.getBigDecimal("result"));
							
							}else if("6001003001".equals(incomeNumber)){
								//利息
								trcei.setNoTaxAccrualBud(it.getBigDecimal("result"));
								trcei.setNoTaxInterest(it.getBigDecimal("result"));
								
							}else if("6001003003".equals(incomeNumber)){
								//手续费
								trcei.setNoTaxHandFeeBud(it.getBigDecimal("result"));
								trcei.setNoTaxHandFee(it.getBigDecimal("result"));
							}
							TenantContractRevCalEntryFactory.getLocalInstance(ctx).addnew(trcei);
							
							//收入分布咨询费收入汇总
							BigDecimal sumIncomeCon = BigDecimal.ZERO;
							//收入分布手续费收入汇总
							BigDecimal sumIncomeCha = BigDecimal.ZERO;
							//收入分布利息收入汇总
							BigDecimal sumIncomeInt = BigDecimal.ZERO;
							
							//判断款项类型
							incomeType itp=incomeType.CLEAR;
							if("6001001001".equals(incomeNumber)){
								//利息
								itp=incomeType.INTERESTINCOME;							
							}else if("6001001002".equals(incomeNumber)){
								//咨询费
							itp=incomeType.CONSULTINGFEES;					
							}else if("6001001003".equals(incomeNumber)){
								//手续费
							itp=incomeType.POUNDAGE;									
							}else if("6001002001".equals(incomeNumber)){
								//利息
								itp=incomeType.INTERESTINCOME;									
							}else if("6001002002".equals(incomeNumber)){
								//手续费
								itp=incomeType.POUNDAGE;								
							}else if("6001003001".equals(incomeNumber)){
								//利息
								itp=incomeType.INTERESTINCOME;									
							}else if("6001003003".equals(incomeNumber)){
								//手续费
								itp=incomeType.POUNDAGE;								
							}
							
							
							IncomeDistributionInfo di=null;
							if(distributionCollection.size()>0){
								//此合同存在收入分布实体
								//查找是否存在此期间此类型分录
								di = distributionCollection.get(0);
								int maxSeqD=1;
								
								for(int k=0;k<di.getEntrys().size();k++){
									if(di.getEntrys().get(k).getSeq()>=maxSeqD){
										maxSeqD=di.getEntrys().get(k).getSeq();
									}
								}
								
								IncomeDistributionEntryCollection dec = IncomeDistributionEntryFactory.getLocalInstance(ctx).getIncomeDistributionEntryCollection("select *,parent.* where parent.id='"+di.getId()+"' and period='"+period+"' and incomeType='"+itp.getValue()+"'");
								if(dec.size()>0){
									//合同上没有此期间收入分布，收入分布实体却有此款项此期间分录，不合理啊
								}
								else{
								IncomeDistributionEntryInfo dei =new IncomeDistributionEntryInfo();
								dei.setId(BOSUuid.create(dei.getBOSType()));
								dei.setParent(di);
								dei.setSeq(maxSeqD);
								dei.setIncomeType(itp);
								dei.setBizType(tc.get(0).getTenBizType());
								dei.setStartDate(tc.get(0).getStartDate());
								dei.setDepartureDate(tc.get(0).getExportDate());
								
								dei.setPeriod(Integer.toString(period));
								dei.setDistributionSum(it.getBigDecimal("result"));
								IncomeDistributionEntryFactory.getLocalInstance(ctx).addnew(dei);
								}
							}
							else{ 
								//此合同不存在收入分布实体，这种情况不该发生
								//直接补上分布实体，带此类型，此期间分录
								di = new IncomeDistributionInfo();
								di.setCU(cu);
								di.setId(BOSUuid.create(di.getBOSType()));
								IncomeDistributionEntryInfo dei =new IncomeDistributionEntryInfo();
								dei.setId(BOSUuid.create(dei.getBOSType()));
								dei.setParent(di);
								dei.setIncomeType(itp);
								dei.setBizType(tc.get(0).getTenBizType());
								dei.setPeriod(Integer.toString(period));
								dei.setDistributionSum(it.getBigDecimal("result"));
                                di.getEntrys().add(dei);
             					IncomeDistributionFactory.getLocalInstance(ctx).save(di);
								
							}
	
								//重新计算此合同的收入汇总	
						    IncomeDistributionCollection dc2 = IncomeDistributionFactory.getLocalInstance(ctx).getIncomeDistributionCollection("select *,entrys.*,biznumber.* where biznumber.id = '"+tc.get(0).getId()+"'");
							if(dc2.size()>0){
								IncomeDistributionInfo di2 = dc2.get(0);
								for(int j=0;j<di2.getEntrys().size();j++){
									 IncomeDistributionEntryInfo distributionEntryInfo = di2.getEntrys().get(j);
									if(distributionEntryInfo.getIncomeType().equals(incomeType.CONSULTINGFEES)){
										sumIncomeCon = sumIncomeCon.add(distributionEntryInfo.getDistributionSum());
									}
									if(distributionEntryInfo.getIncomeType().equals(incomeType.POUNDAGE)){
										sumIncomeCha = sumIncomeCha.add(distributionEntryInfo.getDistributionSum());
									}
									if(distributionEntryInfo.getIncomeType().equals(incomeType.INTERESTINCOME)){
										sumIncomeInt = sumIncomeInt.add(distributionEntryInfo.getDistributionSum());
									}
								}
							    //存在收入汇总实体
								if(summaryCollection.size()>0){
									for (int j = 0; j < summaryCollection.size(); j++) {
										if(summaryCollection.get(j).getIncomeType().equals(incomeType.CONSULTINGFEES)){
											summaryCollection.get(j).setDistributionSum(sumIncomeCon);
											summaryCollection.get(j).setDifference(sumIncomeCon.subtract(summaryCollection.get(j).getNoTaxAmount().add(summaryCollection.get(j).getAdjustAmount())));	
										}
										if(summaryCollection.get(j).getIncomeType().equals(incomeType.POUNDAGE)){
											summaryCollection.get(j).setDistributionSum(sumIncomeCha);
											summaryCollection.get(j).setDifference(sumIncomeCha.subtract(summaryCollection.get(j).getNoTaxAmount().add(summaryCollection.get(j).getAdjustAmount())));	
										}
										if(summaryCollection.get(j).getIncomeType().equals(incomeType.INTERESTINCOME)){
											summaryCollection.get(j).setDistributionSum(sumIncomeInt);
											summaryCollection.get(j).setDifference(sumIncomeInt.subtract(summaryCollection.get(j).getNoTaxAmount().add(summaryCollection.get(j).getAdjustAmount())));	
										}
										SelectorItemCollection itemCollection = new SelectorItemCollection();
										itemCollection.add(new SelectorItemInfo("distributionSum"));
										itemCollection.add(new SelectorItemInfo("difference"));
										IncomeSummaryFactory.getLocalInstance(ctx).updatePartial(summaryCollection.get(j), itemCollection);
									}
								}
								else{//如果收入汇总实体不存在....不应该

								}
							}//如果这时候还找不到收入分布那就有问题了
							
	
						}//补反写的情况结束
						
						
						}//else是合同在系统里不存在，不做处理
					}
				} catch (SQLException e) {
					e.printStackTrace();
				} catch (EASBizException e) {
					e.printStackTrace();
				}
		}
		//通知关账人//user
		try{
			String receiverId=UserFactory.getLocalInstance(ctx).getUserInfo("where number='user'").getId().toString();
			
			BMCMessageInfo msg=new BMCMessageInfo();
        	msg.setReceiver(receiverId);
        	msg.setTitle("收入分布反写完成");
        	msg.setSendTime(new Timestamp(System.currentTimeMillis()));
        	msg.setBody("本次刷写详情："+runMsg);
        	msg.setSender("user");
        	msg.setType(MsgType.NOTICE);
        	msg.setBizType(MsgBizType.FORWARN);
        	msg.setStatus(MsgStatus.UNREADED);
        	msg.setPriority(MsgPriority.LOW);     
        	BMCMessageFactory.getLocalInstance(ctx).addnew(msg);
			
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
				return super._glUpdateIncomeData(ctx);
	}
	
	/**
	 * 调息执行后台事务（异步）
	 * @author fangwentao
	 * @date long long ago
	 * @version old_version
	 */
	@Override
	protected String _adjInterest(Context ctx) throws BOSException,EASBizException {
    	/*
    	 * 调息单：操作已确认调息的调息单
    	 */
    	AdjustInterestMatterCollection collection = AdjustInterestMatterFactory.getLocalInstance(ctx).getAdjustInterestMatterCollection("where ischange = 0 and contractNum = '已确认' and description is null  ");
    	//遍历处理
    	if(collection.size() > 0){
    		/**
    		 * CASE A：单线程循环执行
    		 */
    		//singleThreadRun(ctx, collection);
    		/**
    		 * CASE B：多线程循环执行
    		 */
    		moreThreadRun(ctx, collection);
    	}
		return super._adjInterest(ctx);
	}

	/**
	 * 多线程执行
	 * @date 2021-02-24
	 * @author weishengli
	 * @param ctx
	 * @param collection
	 */
	@SuppressWarnings("unchecked")
	private void moreThreadRun(Context ctx,AdjustInterestMatterCollection collection) {
		if(collection.size() > 0){
			List<AdjustInterestMatterInfo> dataList = new ArrayList<AdjustInterestMatterInfo>();
			//将结果集转换为List
			for (int i = 0; i < collection.size(); i++) {
				dataList.add(collection.get(i));
			}
			//创建多线程处理任务
			MultiThreadUtils<AdjustInterestMatterInfo> threadUtils = MultiThreadUtils.newInstance(10);
			ITask<ResultBean<String>, AdjustInterestMatterInfo> task = new AdjustmentHandleTask();
			// 执行多线程处理，并返回处理结果
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("ctx", ctx);
			ResultBean<List<ResultBean<String>>> resultBean = threadUtils.execute(dataList, params, task);
			List<ResultBean<String>> data = resultBean.getData();
			for (int i = 0; i < data.size(); i++) {
				System.out.println(data.get(i).getData());
			}
		}
	}

	/**
	 * 单线程循环执行
	 * @date 2021-02-24
	 * @author weishengli
	 * @param ctx
	 * @param collection
	 * @throws BOSException
	 * @throws EASBizException
	 */
	private void singleThreadRun(Context ctx,AdjustInterestMatterCollection collection) throws BOSException,EASBizException {
		//更新合同
		for(int index = 0 ; index < collection.size() ; index++){
			//调息单
			AdjustInterestMatterInfo info = collection.get(index);
			//合同ID
			String id = info.getContractNo().getId().toString();
			//调息执行情况 Add by weishengli @2021-01-05 
			ImplementationLPRInfo implementationLPRInfo = null;
			//调息明细 Add by weishengli @2021-01-05
			DetialLPRInfo detialLPRInfo = null;
			/**
			 * 调息处理明细+调息执行情况更新
			 * @author weishengli
			 * @date 2021-01-02
			 * @description 调息明细以及调息执行情况中关于状态，执行时间等类型的参数在此处进行真正调息时更新
			 */
			ImplementationLPRCollection implementationLPRCollection = ImplementationLPRFactory.getLocalInstance(ctx).getImplementationLPRCollection("where adjustBill.id = '"+info.getId().toString()+"'");
			if(implementationLPRCollection.size() > 0){
				implementationLPRInfo = implementationLPRCollection.get(0);
			}
			DetialLPRCollection detialLPRCollection = DetialLPRFactory.getLocalInstance(ctx).getDetialLPRCollection("where adjustBill.id = '"+info.getId().toString()+"'");
			if(detialLPRCollection.size() > 0){
				detialLPRInfo = detialLPRCollection.get(0);
			}
			//调息处理开始时间&调息处理状态（未执行）Add by weishengli @2021-01-05
			if(implementationLPRInfo != null){
				implementationLPRInfo.setAdjustStatus(adjustRunStatus.UN_RUN);
				implementationLPRInfo.setAdjustStartDate(new Date());
			}
			//合同信息
			TenantContractCollection toUpdateInfos = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,Tenant.*,TenBizType.*,Entrys.*,entrys.taxRate.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.*  where id = '" + id + "'");
			if(toUpdateInfos.size() <= 0){
				continue;
			}
			TenantContractInfo toUpdateInfo = toUpdateInfos.get(0);
			//租金序列
			for(int i = 0;i < info.getEntrys().size(); i++){
				AdjustInterestMatterEntryInfo aei = info.getEntrys().get(i);	
		        for(int j = 0; j < toUpdateInfo.getEntrys().size(); j++){
		        	TenantContractEntryInfo rentEntry = toUpdateInfo.getEntrys().get(j);
		        	String key = rentEntry.getIssue();  
			    	if(key.equals(aei.getBefIssue())){
				    	rentEntry.setAppPrincipal(aei.getAfterRentAmt().subtract(aei.getAfterIntAmt()));
			            rentEntry.setAppInterest(aei.getAfterIntAmt());
			    	    rentEntry.setAppRent(aei.getAfterRentAmt());
			    		//调息明细处理信息 Add by weishengli @2021-01-05
			    		if(detialLPRInfo != null){
			    			DetialLPREntryCollection detialLPREntryCollection = DetialLPREntryFactory.getLocalInstance(ctx).getDetialLPREntryCollection("where period = '"+key+"'");
			    			if(detialLPREntryCollection.size() > 0){
			    				DetialLPREntryInfo detialLPREntryInfo = detialLPREntryCollection.get(0);
			    				detialLPREntryInfo.setAdjustStatus(AdjustStatusEnum.SUCCESS);
			    				detialLPREntryInfo.setDescription("第"+key+"期当前租金记录调整完成，合同整体执行状态以调息执行情况记录为准！");
			    				//更新分录 Add by weishengli @2021-01-05
			    				DetialLPREntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(detialLPREntryInfo.getId().toString()), detialLPREntryInfo);
			    			}
			    		}
				    	break;
			    	}
		        }		
			}
			//收付计划
			for(int i = 0;i < info.getFundEntrys().size(); i++){
				AdjustInterestMatterFundEntryInfo afei = info.getFundEntrys().get(i);	
				for(int j = 0; j < toUpdateInfo.getAssEntrys().size(); j++){
		        	TenantContractAssEntryInfo rentAssEntry = toUpdateInfo.getAssEntrys().get(j);
		        	String eleasingId = rentAssEntry.getEleasingId();
		        	if(eleasingId.equals(afei.getPlanId())){
		        		rentAssEntry.setTaxAmount(afei.getAfterAmt());
		        		rentAssEntry.setPlanDate(afei.getAfterDate());
		        		break;
		        	}
		        }		
			}
			//更新合同信息
			toUpdateInfo.put("isChange", true);
			toUpdateInfo.setChangeType("调息变更");
			toUpdateInfo.setChangeDate(info.getReceDate());
			toUpdateInfo.put("adjInterestId", info.getId().toString());
			try{
		    	TenantContractFactory.getLocalInstance(ctx).save(toUpdateInfo);
		    	info.setIschange(true);
		    	info.setDescription("调息成功!");
		    	//调息处理状态-成功 Add by weishengli @2021-01-05
				if(implementationLPRInfo != null){
					implementationLPRInfo.setAdjustStatus(adjustRunStatus.SUCCESS_RUN);
					implementationLPRInfo.setAdjustEndDate(new Date());
					implementationLPRInfo.setAdjustWrongMsg("");
					//更新执行情况
					ImplementationLPRFactory.getLocalInstance(ctx).update(new ObjectUuidPK(implementationLPRInfo.getId().toString()), implementationLPRInfo);
				}
			}catch (Exception e) {
				info.setIschange(false);
		    	info.setDescription("调息失败！原因:" + e.getMessage());
		    	//调息处理状态-失败 Add by weishengli @2021-01-05
				if(implementationLPRInfo != null){
					implementationLPRInfo.setAdjustStatus(adjustRunStatus.FAIL_RUN);
					implementationLPRInfo.setAdjustEndDate(new Date());
					implementationLPRInfo.setAdjustWrongMsg(e.getMessage());
					//更新执行情况
					ImplementationLPRFactory.getLocalInstance(ctx).update(new ObjectUuidPK(implementationLPRInfo.getId().toString()), implementationLPRInfo);
				}
			}
			AdjustInterestMatterFactory.getLocalInstance(ctx).update(new ObjectUuidPK(info.getId()), info);
		}
	}
	
	/**
	 * 定时计算收入分布逻辑
	 * HXH 20191219
	 * @throws EASBizException 
	 */
	@Override
	protected String _incomeComput(Context ctx) throws BOSException, EASBizException {
		IncomeLogCollection logCollection = IncomeLogFactory.getLocalInstance(ctx).getIncomeLogCollection("where isNotDispose = 0");
		
		IncomeDisUtilEx util=new IncomeDisUtilEx(ctx);
		
		util.setOldLogs(logCollection);
		
		String rs=util.doIncomeDisByOldLog(false);
		
		if(!rs.equals("")){
			BMCMessageInfo msg=new BMCMessageInfo();
           	msg.setReceiver(UserFactory.getLocalInstance(ctx).getUserInfo("where number='user'").getId().toString());
        	msg.setSendTime(new Timestamp(System.currentTimeMillis()));
           	msg.setTitle("重算收入分布出现问题");
        	msg.setBody(rs);
        	msg.setSender("EleasingUser");
        	msg.setType(MsgType.NOTICE);
        	msg.setBizType(MsgBizType.FORWARN);
        	msg.setStatus(MsgStatus.UNREADED);
        	msg.setPriority(MsgPriority.HIGH);     
        	BMCMessageFactory.getLocalInstance(ctx).addnew(msg);
		}
		
		/*
		for (int i = 0; i < logCollection.size(); i++) {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss:sss");
			logCollection.get(i).setIsNotDispose(true);
			logCollection.get(i).setDescription("已重新计算，处理时间："+simpleDateFormat.format(new Date()));
			try {
				// Richard-2023-Start
				TenantContractCollection tenColl = null;
				if(FactoringUtil.isEnableFactoring(ctx)) {
					tenColl = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,company.*,tenant.*,bizTypeDisplay.*,entrys.*," +
							"Assentrys.*,Assentrys.costType.*,RevCalEntry.*,AssEntrys.taxRate.*,OtherEntrys.*,CashEntry.*  where  isLast = 1 and status = 2 and interestState = 1  and id = '"+logCollection.get(i).getBizNumberId()+"' and isCalculateIn <> 0 ");
				} else {
					tenColl = TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,company.*,tenant.*,bizTypeDisplay.*,entrys.*," +
							"Assentrys.*,Assentrys.costType.*,RevCalEntry.*,AssEntrys.taxRate.*,OtherEntrys.*,CashEntry.*  where  isLast = 1 and bizTypeDisplay.number<>'YWLX_4' and status = 2 and interestState = 1  and id = '"+logCollection.get(i).getBizNumberId()+"' and isCalculateIn <> 0 ");//标记-不进行计算收入分布
				}
				// Richard-2023-End
				for (int j = 0; j < tenColl.size(); j++) {
					if(tenColl.get(j).getRevCalEntry().size()==0&&tenColl.get(j).getCashEntry().size()>0){
						//IncomeDisUtil.incomeCount(, ctx);
    					IncomeDisUtilNew util=new IncomeDisUtilNew(ctx,tenColl.get(j));	
    				    util.incomeCount();
					}
				}
			} catch (Exception e) {
				logCollection.get(i).setIsNotDispose(false);
				logCollection.get(i).setDescription(null);
				logCollection.get(i).setExceptionMsg("事务处理失败：失败原因："+e.getLocalizedMessage());
			
	        	BMCMessageInfo msg=new BMCMessageInfo();
	           	msg.setReceiver(UserFactory.getLocalInstance(ctx).getUserInfo("where number='user'").getId().toString());
	        	msg.setSendTime(new Timestamp(System.currentTimeMillis()));
	           	msg.setTitle("重算收入分布失败");
	        	msg.setBody("ID为"+logCollection.get(i).getBizNumberId()+"的租赁合同重算收入分布失败"+e.getMessage());
	        	msg.setSender("EleasingUser");
	        	msg.setType(MsgType.NOTICE);
	        	msg.setBizType(MsgBizType.FORWARN);
	        	msg.setStatus(MsgStatus.UNREADED);
	        	msg.setPriority(MsgPriority.HIGH);     
	        	BMCMessageFactory.getLocalInstance(ctx).addnew(msg);
			
			
			
			}
			IncomeLogFactory.getLocalInstance(ctx).update(new ObjectUuidPK(logCollection.get(i).getId()), logCollection.get(i));
		}*/
		return super._incomeComput(ctx);
	}

	@Override
	protected String _redoLogforBank(Context ctx) throws BOSException,
	EASBizException {
		int count=0;
		try{
			InterfaceLogCollection ic=new InterfaceLogCollection();
			BankAccountCollection ba = new BankAccountCollection();
			String errMsg = "";
			ic = InterfaceLogFactory.getLocalInstance(ctx).getInterfaceLogCollection("where errorReason like '%银行账号维护表未维护%' or errorReason like '%未维护%对应的银行账号%'");
			ba = BankAccountFactory.getLocalInstance(ctx).getBankAccountCollection("where bankSimpleName is  null or bankSimpleName=''");
			if(ba.size()>  0){
				return "银行简称未全部维护";
			}
			ic.sort("createTime");
			for(int i=0;i<ic.size();i++){
				InterfaceLogInfo ii=ic.get(i);
				errMsg = ii.getErrorReason();
				ii.put("bankAccount", true);	//为了来自银行科目的调用不校验
				InterfaceLogFactory.getLocalInstance(ctx).redo(ii);
				InterfaceLogInfo info = InterfaceLogFactory.getLocalInstance(ctx).getInterfaceLogInfo(new ObjectUuidPK(ii.getId()));
				if(!"正常".equals(info.getErrorType())){
					InterfaceLogFactory.getLocalInstance(ctx).update(new ObjectUuidPK(ii.getId()),ii);
					throw new Exception(info.getErrorReason());

				}else{
					/**
					 * 重跑报文后续操作
					 * 前提：筛选日志业务类型为：putPayment的数据
					 * 1.修改投放单的业务合同状态（起租）
					 * 2.遍历合同，查找坐扣数据，根据eleasingId 修改起租单数据
					 * 3.删除预制证及凭证，生成预制证和凭证
					 */
					//日志业务类型
					String type=ii.getBizTypeEnum()==null?"":ii.getBizTypeEnum().getValue().toString();
					if(type.equals("putPayment")){
						String json = file2String(ii.getJsonFile());
						JSONObject obj=null;
						try{
							obj= JSONObject.fromObject(json);
						}catch(Exception e){	
							obj=null;
						}
						Map<String,String> map=obj;
						String contractID =  genConByDetailsJsonMap(map,"details","putPayment");
						Set<String> planSet = genPlanIdByDetailsJsonMap(map, "details", "putPayment");
						ChangeManageCollection cc = null;
						//资金投放报文，查询是否有起租单
						cc = ChangeManageFactory.getLocalInstance(ctx).getChangeManageCollection("where description = '合同起租' and contract.number = '"+contractID+"'");
						if(cc.size()>0){
							PutPaymentCollection pc = null;
							pc = PutPaymentFactory.getLocalInstance(ctx).getPutPaymentCollection("select *,entrys.*,entrys.payType.*,entrys.costType.*,entrys.mappCostType.*  where bizNumber.number = '"+contractID+"' order by receDate ");
							if(pc.size()>0){
								HashSet<String> hashSetPut = new HashSet<String>();
								for (int j = 0; j < pc.size(); j++) {
									//第一步	修改投放单的业务合同状态（起租）
									PutPaymentInfo pi = pc.get(j);
									if(j == 0){
										//投放单根据接受日期排序，所以第一行数据为首次投放
										pi.setFirstPutPayment(true);
									}else{
										pi.setFirstPutPayment(false);
									}
									pi.setStatus(tenantStatus.sign);//按照道理应该查下起租单的创建时间和投放单的接受日期比较一下，到底是起租还是签约，但是= =我觉得应该不会
									hashSetPut.add(pi.getId().toString());//可能修改过投放单的首次投放字段，为了安全一起删除预制证
									PutPaymentFactory.getLocalInstance(ctx).update(new ObjectUuidPK(pi.getId()), pi);
								}
								//后台方法和前台方法别搞错了
								RefreshVoucherUtil.deleteAndCreateVoucher(hashSetPut, "UP_MODEL_TEMPLATE",ctx);
								//第二步	遍历合同，查找坐扣数据，根据eleasingId 修改起租单数据
								TenantContractEntryCollection tr = null;
								TenantContractAssEntryCollection ta = null;
								for (String eleasingId : planSet) {
									tr = TenantContractEntryFactory.getLocalInstance(ctx).getTenantContractEntryCollection(" where eleasingId = '"+eleasingId+"' and parent.isLast = 1 ");
									ta = TenantContractAssEntryFactory.getLocalInstance(ctx).getTenantContractAssEntryCollection(" where eleasingId = '"+eleasingId+"' and parent.isLast = 1 ");
									if(tr.size()>0){
										ChangeManageEntryCollection car = ChangeManageEntryFactory.getLocalInstance(ctx).getChangeManageEntryCollection(" where planIdBefore = '"+eleasingId+"' and parent.description = '合同起租'");
										ChangeManageEntryInfo cr = car.get(0);	
										if(!CheckValue.getValueIsNull(tr.get(0).getPutPayAmount())){
											cr.setPutPayAmount(tr.get(0).getPutPayAmount());
										}
										if(!CheckValue.getValueIsNull(tr.get(0).getRevRent())){
											cr.setRevAmount(tr.get(0).getRevRent());
										}
										ChangeManageEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(cr.getId()),cr);
									}else if(ta.size()>0){
										ChangeManageAssEntryCollection caa = ChangeManageAssEntryFactory.getLocalInstance(ctx).getChangeManageAssEntryCollection(" where planIdBefore = '"+eleasingId+"' and parent.description = '合同起租'");
										ChangeManageAssEntryInfo ca = caa.get(0);
										if(!CheckValue.getValueIsNull(ta.get(0).getPutPayAmount())){
											ca.setPutPayAmount(ta.get(0).getPutPayAmount());
											ca.setRevDate(ta.get(0).getActualDate());
										}
										if(!CheckValue.getValueIsNull(ta.get(0).getCancelAmount())){
											ca.setRevAmount(ta.get(0).getCancelAmount());
										}
										ChangeManageAssEntryFactory.getLocalInstance(ctx).update(new ObjectUuidPK(ca.getId()),ca);
									}
								}

								HashSet<String> hashSet = new HashSet<String>();
								for (int j = 0; j < cc.size(); j++) {
									hashSet.add(cc.get(j).getId().toString());
								}
								//第三部	删除预制证及凭证，生成预制证和凭证		
								//后台方法和前台方法别搞错了
								RefreshVoucherUtil.deleteAndCreateVoucher(hashSet, "UP_MODEL_TEMPLATE",ctx);
								count++;

							}
						}
					}
				}
			}
//			MsgBox.showInfo("重新调用成功，共"+count+"条");
			System.out.println("重新调用成功，共"+count+"条");
		}catch(Exception ee){
//			MsgBox.showWarning("第"+(count)+"条重新执行报文失败："+ee.getMessage());
			System.out.println("第"+(count)+"条重新执行报文失败："+ee.getMessage());
		}
		return super._redoLogforBank(ctx);
	}
	
	
	@Override
	protected void _redoInterfaceLog(Context ctx) throws BOSException {
		// TODO Auto-generated method stub
		try{
		//UserInfo ui=UserFactory.getLocalInstance(ctx).getUserInfo("where number='EleasingUser'");
		//ContextUtil.setCurrentUserInfo(ctx, ui);
		//ContextUtil.getCurrentUserInfo(ctx);
		
		HashMap<String,UserInfo> userMap=new HashMap<String,UserInfo>();
		InterfaceLogCollection ic = InterfaceLogFactory.getLocalInstance(ctx).getInterfaceLogCollection("where errorReason='报文未执行'");
		for(int i=0;i<ic.size();i++)
		{
			InterfaceLogInfo logInfo=ic.get(i);
			if(!logInfo.getBizTypeEnum().equals(interfaceType.UNEXECUTED_VALUE)){
			
				String sourceSysId=logInfo.getBizSys()==null?"":logInfo.getBizSys().getId().toString();
				UserInfo user=null;
				
				if(userMap.containsKey(sourceSysId)){
					user=userMap.get(sourceSysId);
				}
				else{
				SourceSysSourceSysEntryCollection owners = SourceSysSourceSysEntryFactory.getLocalInstance(ctx).getSourceSysSourceSysEntryCollection("select owner.* where parent.id='"+sourceSysId+"' and parent.disable='0'");
				if(owners.size()>0){
					user= owners.get(0).getOwner();	
				    userMap.put(sourceSysId, user);
				}
				}
				
				if(user==null){
					continue;
				}
				else{
				   ContextUtil.setCurrentUserInfo(ctx, user);
			       InterfaceLogFactory.getLocalInstance(ctx).redo(ic.get(i));
				}
			}
		}
		
		}catch(Exception e){}
		
		super._redoInterfaceLog(ctx);
	}

	protected String genConByDetailsJsonMap(Map<String,String> map,String detailsKey,String _from)throws Exception
	{
		String contractNumber = null;
		String planId = null;
		Set<String> planIdSet =new HashSet<String>();
		Object[] entryObjs=null;
		try{ 
			JSONArray json=JSONArray.fromObject(map.get(detailsKey));
			entryObjs =json.toArray();
		}catch(Exception e){
			throw new Exception("JSON解析出错"+e.getMessage());
		}

		//所有明细信息在一起的列表，待分组
		for(int i=0;i<entryObjs.length;i++)
		{
			String entryObjStr=entryObjs[i].toString();
			Map<String,String> entryMap=JSONObject.fromObject(entryObjStr);
			contractNumber=format(entryMap,"contractNumber");
			planId=format(entryMap,"planId");
			planIdSet.add(planId);
		}

		return contractNumber;

	}

	protected Set<String>  genPlanIdByDetailsJsonMap(Map<String,String> map,String detailsKey,String _from)throws Exception
	{
		String planId = null;
		Set<String> planIdSet =new HashSet<String>();
		Object[] entryObjs=null;
		try{ 
			JSONArray json=JSONArray.fromObject(map.get(detailsKey));
			entryObjs =json.toArray();
		}catch(Exception e){
			throw new Exception("JSON解析出错"+e.getMessage());
		}

		//所有明细信息在一起的列表，待分组
		for(int i=0;i<entryObjs.length;i++)
		{
			String entryObjStr=entryObjs[i].toString();
			Map<String,String> entryMap=JSONObject.fromObject(entryObjStr);
			planId=format(entryMap,"planId");
			planIdSet.add(planId);
		}

		return planIdSet;

	}

	//默认必填文本类，无传入默认值
	private String format(Map _map,String _key) throws Exception{
		if(_map.containsKey(_key)){
			if(_map.get(_key)==null||Convert.toString(_map.get(_key)).trim().equals("")){//值不存在，即指定为空值

				throw new Exception("字段"+_key+"：不能为空");
			}
			else{
				String rs=Convert.toString(_map.get(_key)).trim();	 
				return rs;
			}
		}
		else{ //键不存在
			throw new Exception("map中不存在键:"+_key+"且此字段必填");
		}
	}

	public static  String file2String(byte[] file)throws Exception{
		String str =null;
		try{
			str=new String(file, "GBK");
		}catch(Exception e){}
		return str;
	}
	
	/**
	 * 封装回传业务系统的JSON数据
	 * @return 回传的数据
	 * @throws BOSException
	 * @throws EASBizException
	 * @author weishengli
	 * @param selectedIdValues 所选元素ID
	 * @param ctx 
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @throws SQLException 
	 * @date 20191215
	 */
	private com.alibaba.fastjson.JSONObject packageResponseData(ArrayList<?> selectedIdValues, Context ctx) throws BOSException, EASBizException, SQLException {
		//加载接口配置信息（编码唯一）
		IBizInterfaceConfig remoteInstance = null;
		if(ctx != null){
			remoteInstance = BizInterfaceConfigFactory.getLocalInstance(ctx);
		}else{
			remoteInstance = BizInterfaceConfigFactory.getRemoteInstance();
		}
		BizInterfaceConfigInfo bizInterfaceConfigInfo = remoteInstance.getBizInterfaceConfigInfo("where interfaceNumber = 'BIZ_INTER_KP'");
		//判断EAS系统中接口是否已做配置-区分新旧版本开票接口
		if (bizInterfaceConfigInfo != null) {
			if(bizInterfaceConfigInfo.isIsNewInvoice()){
				return newPackageResponseData(selectedIdValues,ctx);
			}else{
				return oldPackageResponseData(selectedIdValues,ctx);
			}
		}else{
			return null;
		}
	}
	
	/**
	 * 新版本回传
	 * @param selectedIdValues
	 * @param ctx 
	 * @return
	 * @throws BOSException 
	 * @throws BOSException
	 * @throws EASBizException 
	 * @throws EASBizException
	 * @throws SQLException 
	 * @throws SQLException
	 */
	private com.alibaba.fastjson.JSONObject newPackageResponseData(ArrayList<?> selectedIdValues, Context ctx) throws BOSException, EASBizException, SQLException {
		//请求数据
		com.alibaba.fastjson.JSONObject data = new com.alibaba.fastjson.JSONObject();
        //数组
		com.alibaba.fastjson.JSONArray dataArray = new com.alibaba.fastjson.JSONArray();
		//遍历List集合，进行后续操作
		for (int i = 0; i < selectedIdValues.size(); i++) {
			//开票单信息
			IMakeInvoice remoteInstance = null;
			if(ctx != null){
				remoteInstance = MakeInvoiceFactory.getLocalInstance(ctx);
			}else{
				remoteInstance = MakeInvoiceFactory.getRemoteInstance();
			}
			MakeInvoiceInfo makeInvoiceInfo = remoteInstance.getMakeInvoiceInfo("select *,company.*,entries.* where id = '"+selectedIdValues.get(i)+"'");
			//区分正常流程与接口流程
			if(makeInvoiceInfo.getString("oldEleasingInvoiceId") != null && !"".equals(makeInvoiceInfo.getString("oldEleasingInvoiceId"))){
				//请求数据
				JSONObject dataJson = new JSONObject();
				//非空且发票号不为空的时候
				if(makeInvoiceInfo!= null && makeInvoiceInfo.getInvoiceNo() != null && !"".equals(makeInvoiceInfo.getInvoiceNo())){
						//开票单分录信息
						MakeInvoiceEntryInfo makeInvoiceEntryInfo = makeInvoiceInfo.getEntries().get(0);
						//查询分录数据
						String sql = "SELECT CFContractNumber FROM T_IM_MakeInvoiceEntry WHERE FID = '"+makeInvoiceEntryInfo.getId().toString()+"'";
						IRowSet rs = null;
						if(ctx != null){
							rs = SQLExecutorFactory.getLocalInstance(ctx, sql).executeSQL();
						}else{
							rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
						}
						while (rs.next()) {
							dataJson.put("contractNumber", rs.getString("CFContractNumber"));//合同号
						}
						dataJson.put("invoiceId", makeInvoiceInfo.getString("oldEleasingInvoiceId") );//开票任务ID
						dataJson.put("taskType",makeInvoiceInfo.getString("oldEleasingInvoiceType"));//开票种类
						dataJson.put("taskStatus", "success");//开票状态
						//开票时间
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						Date invoiceDate = makeInvoiceInfo.getInvoiceDate();
						if(invoiceDate != null){
							dataJson.put("invoiceTime", sdf.format(invoiceDate));//开票任务ID
						}
						//如果是红冲发票，则回传蓝字发票信息，否则，是正常的发票信息2020-02-20
						if(makeInvoiceInfo.getBlueVoiceNum() != null){
							dataJson.put("invoiceNumber",makeInvoiceInfo.getBlueVoiceNum());
						}else{
							dataJson.put("invoiceNumber",makeInvoiceInfo.getInvoiceNo());
						}
						dataJson.put("amount",makeInvoiceInfo.getPriceTaxTotal().abs());//含税总金额
						dataJson.put("interest",(makeInvoiceEntryInfo.get("interest")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("interest")).abs());
						dataJson.put("principal",(makeInvoiceEntryInfo.get("principal")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("principal")).abs() );
						dataJson.put("downloadUrl",makeInvoiceInfo.getInvoiceUrl());//发票预览地址
						dataJson.put("remark", "");
					}
				//数组赋值
				dataArray.add(dataJson);
			}
		}
		 //数据
        data.put("data", dataArray);
        //返回
		return data;
	}

	/**
	 * 旧版本回传
	 * @param selectedIdValues
	 * @param ctx 
	 * @return
	 * @throws BOSException
	 * @throws EASBizException
	 * @throws SQLException
	 */
	private com.alibaba.fastjson.JSONObject oldPackageResponseData(ArrayList<?> selectedIdValues, Context ctx)throws BOSException, EASBizException, SQLException {
		//请求数据
		com.alibaba.fastjson.JSONObject data = new com.alibaba.fastjson.JSONObject();
        //数组
		com.alibaba.fastjson.JSONArray dataArray = new com.alibaba.fastjson.JSONArray();
		//遍历List集合，进行后续操作
		for (int i = 0; i < selectedIdValues.size(); i++) {
			//检查标记
			boolean isCheck = true;
			try {
				//开票单信息
				if(ctx != null){
					InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx).getInvoiceMappingMoreInvoiceEntryInfo("where InvoiceID = '"+selectedIdValues.get(i)+"'");
				}else{
					InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance().getInvoiceMappingMoreInvoiceEntryInfo("where InvoiceID = '"+selectedIdValues.get(i)+"'");
				}
			} catch (ObjectNotFoundException e) {
				isCheck = false;
			}
			//区分正常流程与接口流程
			if(isCheck){
				IInvoiceMappingMoreInvoiceEntry instance =null;
				IMakeInvoice remoteInstance = null;
				if(ctx != null){
					instance = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx);
					remoteInstance = MakeInvoiceFactory.getLocalInstance(ctx);
				}else{
					instance = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance();
					remoteInstance = MakeInvoiceFactory.getRemoteInstance();
				}
				//中间映射数据（分录）
				InvoiceMappingMoreInvoiceEntryInfo invoiceMappingInfo = instance.getInvoiceMappingMoreInvoiceEntryInfo("select *,parent.* where InvoiceID = '"+selectedIdValues.get(i)+"'");
				//开票单信息
				MakeInvoiceInfo makeInvoiceInfo = remoteInstance.getMakeInvoiceInfo("select *,company.*,entries.* where id = '"+selectedIdValues.get(i)+"'");
				//请求数据
				JSONObject dataJson = new JSONObject();
				//非空且发票号不为空的时候
				if(makeInvoiceInfo!= null && makeInvoiceInfo.getInvoiceNo() != null && !"".equals(makeInvoiceInfo.getInvoiceNo())){
					//存在中间数据映射-接口传递
					if(invoiceMappingInfo != null){
						//开票单分录信息（只有一条分录？）
						MakeInvoiceEntryInfo makeInvoiceEntryInfo = makeInvoiceInfo.getEntries().get(0);
						//查询分录数据
						String sql = "SELECT CFContractNumber FROM T_IM_MakeInvoiceEntry WHERE FID = '"+makeInvoiceEntryInfo.getId().toString()+"'";
						IRowSet rs = null;
						if(ctx != null){
							rs = SQLExecutorFactory.getLocalInstance(ctx, sql).executeSQL();
						}else{
							rs = SQLExecutorFactory.getRemoteInstance(sql).executeSQL();
						}
						while (rs.next()) {
							dataJson.put("contractNumber", rs.getString("CFContractNumber"));//合同号
						}
						//映射数据父对象
						InvoiceMappingInfo invoiceMappingParent = invoiceMappingInfo.getParent();
						dataJson.put("invoiceId", invoiceMappingParent.getInvoiceTaskId());//开票任务ID
						dataJson.put("taskType",getInvoiceBizType(invoiceMappingParent.getInvoiceType()));//开票种类
						dataJson.put("taskStatus", "success");//开票状态
						//开票时间
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						Date invoiceDate = makeInvoiceInfo.getInvoiceDate();
						if(invoiceDate != null){
							dataJson.put("invoiceTime", sdf.format(invoiceDate));//开票任务ID
						}
						//dataJson.put("invoiceNumber",makeInvoiceInfo.getInvoiceNo());//如果是红冲发票，则回传蓝字发票信息，否则，是正常的发票信息2020-02-20
						if(makeInvoiceInfo.getBlueVoiceNum() != null){
							dataJson.put("invoiceNumber",makeInvoiceInfo.getBlueVoiceNum());
						}else{
							dataJson.put("invoiceNumber",makeInvoiceInfo.getInvoiceNo());
						}
						dataJson.put("amount",makeInvoiceInfo.getPriceTaxTotal().abs());//含税总金额
						dataJson.put("interest",(makeInvoiceEntryInfo.get("interest")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("interest")).abs());
						dataJson.put("principal",(makeInvoiceEntryInfo.get("principal")==null?BigDecimal.ZERO:(BigDecimal)makeInvoiceEntryInfo.get("principal")).abs() );
						dataJson.put("downloadUrl",makeInvoiceInfo.getInvoiceUrl());//发票预览地址
						dataJson.put("remark", "");
					}
				}
				//数组赋值
				dataArray.add(dataJson);
			}
		}
		 //数据
        data.put("data", dataArray);
        //返回
		return data;
	}
	
	/**
	 * 更新到中间映射数据
	 * @throws BOSException
	 * @throws EASBizException
	 * @author weishengli
	 * @param ctx 
	 * @param selectedIdValues 所选元素ID
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @date 20191215
	 */
	private void updateInvoiceMapping(Context ctx, ArrayList<?> selectedIdValues) throws EASBizException, BOSException {
		//遍历List集合，进行后续操作
		for (int i = 0; i < selectedIdValues.size(); i++) {
			//检查标记
			boolean isCheck = true;
			try {
				IInvoiceMappingMoreInvoiceEntry iimmeinstanse;
				if (ctx != null) {
					iimmeinstanse = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx);
				}else{
					iimmeinstanse = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance();
				}
				iimmeinstanse.getInvoiceMappingMoreInvoiceEntryInfo("where InvoiceID = '"+selectedIdValues.get(i)+"'");
			} catch (ObjectNotFoundException e) {
				isCheck = false;
			}
			//区分手工流程与接口流程
			if(isCheck){
				IInvoiceMappingMoreInvoiceEntry iimmeinstanseAgain;
				if (ctx != null) {
					iimmeinstanseAgain = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx);
				}else{
					iimmeinstanseAgain = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance();
				}
				InvoiceMappingMoreInvoiceEntryInfo invoiceMappingInfo = iimmeinstanseAgain.getInvoiceMappingMoreInvoiceEntryInfo("where InvoiceID = '"+selectedIdValues.get(i)+"'");
				//中间映射数据表头
				InvoiceMappingInfo invoiceMappingParent = invoiceMappingInfo.getParent();
				//开票单信息
				IMakeInvoice instance;
				if (ctx != null) {
					instance = MakeInvoiceFactory.getLocalInstance(ctx);
				}else{
					instance = MakeInvoiceFactory.getRemoteInstance();
				}
				MakeInvoiceInfo makeInvoiceInfo = instance.getMakeInvoiceInfo("select *,company.*,entries.* where id = '"+selectedIdValues.get(i)+"'");
				//非空且发票号不为空的时候
				if(makeInvoiceInfo!= null && makeInvoiceInfo.getInvoiceNo() != null && !"".equals(makeInvoiceInfo.getInvoiceNo())){
					//存在中间数据映射-接口传递
					if(invoiceMappingInfo != null){
						//更新状态·表头
						invoiceMappingParent.setCurrentStatus(InvoiceTypeEnum.INVOICED);//状态为已返回
						//更新字段
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add(new SelectorItemInfo("currentStatus"));
						//数据库更新
						IInvoiceMapping imInstance;
						if (ctx != null) {
							imInstance = InvoiceMappingFactory.getLocalInstance(ctx);
						}else{
							imInstance = InvoiceMappingFactory.getRemoteInstance();
						}
						imInstance.updatePartial(invoiceMappingParent, sc);
						//更新发票代码、发票号码、发票下载地址、开票完成时间
						invoiceMappingInfo.setInvoiceDone_Code(makeInvoiceInfo.getInvoiceNumber());
						invoiceMappingInfo.setInvoiceDone_Number(makeInvoiceInfo.getInvoiceNo());
						invoiceMappingInfo.setInvoiceDownloadURL(makeInvoiceInfo.getInvoiceUrl());
						invoiceMappingInfo.setInvoiceDoneCreatTime(new Date());
						//更新字段·分录
						SelectorItemCollection sc2 = new SelectorItemCollection();
						sc2.add(new SelectorItemInfo("InvoiceDone_Code"));
						sc2.add(new SelectorItemInfo("InvoiceDone_Number"));
						sc2.add(new SelectorItemInfo("InvoiceDownloadURL"));
						sc2.add(new SelectorItemInfo("InvoiceDoneCreatTime"));
						//数据库更新
						IInvoiceMappingMoreInvoiceEntry immieInstance;
						if (ctx != null) {
							immieInstance = InvoiceMappingMoreInvoiceEntryFactory.getLocalInstance(ctx);
						}else{
							immieInstance = InvoiceMappingMoreInvoiceEntryFactory.getRemoteInstance();
						}
						immieInstance.updatePartial(invoiceMappingInfo, sc2);
					}
				}
			}
		}
	}
	
	/**
	 * 开票类型映射
	 * @param invoiceBizTypeStr
	 * @return
	 */
	private String getInvoiceBizType(String invoiceBizTypeStr) {
		//默认为开发票
		String invoiceBizTypeName = "INV";
		if ("开发票".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "INV";
		}else if ("开收据".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "REC";
		}else if ("撤销".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "REVO";
		}else if ("红冲".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "REDRU";
		}else if ("作废".equals(invoiceBizTypeStr)) {
			invoiceBizTypeName = "TOVOID";
		}
		return invoiceBizTypeName;
	}
}