package com.kingdee.eas.scm.sd.sale.app;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.derby.client.am.Types;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.kdf.data.datasource.BOSQueryDataSource;
import com.kingdee.bos.ctrl.kdf.data.impl.BOSQueryDelegate;
import com.kingdee.eas.basedata.org.CompanyOrgUnitFactory;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.fm.common.IFMIsqlFacade;
import com.kingdee.eas.framework.report.util.RptParams;
import com.kingdee.eas.framework.report.util.RptRowSet;
import com.kingdee.eas.scm.credit.CreditAnalysisRptFacadeFactory;
import com.kingdee.eas.scm.credit.CreditFormulaSceneEnum;
import com.kingdee.eas.scm.credit.ICreditAnalysisRptFacade;
//import com.kingdee.eas.srt.common.util.ObjectValueHelper;
//import com.kingdee.eas.srt.common.util.ObjectValueHelper;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.jdbc.rowset.impl.DynamicRowSet;
import com.kingdee.util.StringUtils;

public class CustPayNoteDataProvider implements BOSQueryDelegate {
	private List idList;
	private Context ctx;
	private String customerId;
	public boolean isHaveData = false;
	
	public CustPayNoteDataProvider(List idList) {
		this.idList = idList;
		this.ctx = null;
	}

	public CustPayNoteDataProvider(Context ctx, List idList) {
		this.idList = idList;
		this.ctx = ctx;
	}
	
	public CustPayNoteDataProvider(Context ctx, List idList, String customerId) {
		this.idList = idList;
		this.ctx = ctx;
		this.customerId = customerId;
	}

	public IRowSet execute(BOSQueryDataSource bosquerydatasource) {
		isHaveData = false;
		DynamicRowSet drs = null; 
		IRowSet rs = null;
		IFMIsqlFacade iFMIsql = null;
		CompanyOrgUnitInfo curCompanyInfo = null;
		try {
			if(ctx == null){
				iFMIsql = FMIsqlFacadeFactory.getRemoteInstance();
				curCompanyInfo = SysContext.getSysContext().getCurrentFIUnit();
			}else{
				iFMIsql = FMIsqlFacadeFactory.getLocalInstance(ctx);
				Object curFIUnit = ContextUtil.getCurrentFIUnit(ctx);
				String sFIClass=curFIUnit.getClass().getName().toString();
		//curCompanyInfo=(CompanyOrgUnitInfo)ObjectValueHelper.getInfoByNumber(ctx, CompanyOrgUnitFactory.getLocalInstance(ctx), "010101");
				//curCompanyInfo = ContextUtil.getCurrentFIUnit(ctx);
			//	ContextUtil.setCurrentFIUnit(ctx, curCompanyInfo);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		
		Set idSet = new HashSet();
	
		
		
		if(bosquerydatasource.getID().equals("PaymentNoteQuery")){
			try {
				/*
				公司：customerName
				账期类型：creditType
				授权信用额度：creditLimitAmount
				已用信用额度：creditUsedAmount
				剩余信用额度：creditBalanceAmount
			 	发票日期 invoiceDate
				发票金额 amount
				发票号码	invoiceNo
				得捷订单号	dgkOrderNo
				客户采购单号	purOrderNo
				发票到期日	endDate
				快递单号 trackingNo
				 */
				drs = new DynamicRowSet(15);
				drs.setColInfo(1, "customerName", "公司名称", Types.VARCHAR, null);
				drs.setColInfo(2, "creditType", "账期类型", Types.VARCHAR, null);
				drs.setColInfo(3, "creditLimitAmount", "授权信用额度", Types.DECIMAL, null);
				drs.setColInfo(4, "creditUsedAmount", "已用信用额度", Types.DECIMAL, null);
				drs.setColInfo(5, "creditBalanceAmount", "剩余信用额度", Types.DECIMAL, null);
				
				drs.setColInfo(6, "creditFileID", "信用档案ID", Types.VARCHAR, null);
				drs.setColInfo(7, "invoiceDate", "发票日期", Types.DATE, null);
				drs.setColInfo(8, "amount", "发票金额", Types.DECIMAL, null);
				drs.setColInfo(9, "invoiceNo", "发票号码", Types.VARCHAR, null);
				drs.setColInfo(10, "orderNo", "得捷订单号", Types.VARCHAR, null);
				drs.setColInfo(11, "purOrderNo", "客户采购单号", Types.VARCHAR, null);
				drs.setColInfo(12, "endDate", "发票到期日", Types.DATE, null);
				drs.setColInfo(13, "trackingNo", "快递单号 ", Types.VARCHAR, null);
				drs.setColInfo(14, "isOverdue", "是否超期 ", Types.INTEGER, null);
				drs.setColInfo(15, "curDate", "当前日期 ", Types.DATE, null);
				
				for(int i=0;i<idList.size();i++){
					String id = idList.get(i).toString();
					StringBuffer sqlSb = new StringBuffer();
					sqlSb.append("select ").append("\n");
					sqlSb.append("anaylysisCode.fnumber bizCode,anaylysisCode.fname_l2 bizCodeName," +
							"customer.fnumber customerNo,customer.fname_l2 customerName,creditFile.CFCREDITTYPE creditType ").append("\n");
					sqlSb.append("from T_SD_CreditFile creditFile ").append("\n");
					sqlSb.append("left join T_BD_BizAnaylysisCode anaylysisCode on anaylysisCode.fid = creditFile.fbizanscodeid ").append("\n");
					sqlSb.append("left join T_BD_Customer customer on customer.fid = creditFile.fcustomerid ").append("\n");
					sqlSb.append("where creditFile.fid = ? ").append("\n");
					sqlSb.append("order by anaylysisCode.fnumber,customer.fnumber  ").append("\n");
					
					String bizCodeName = "";
					String bizCode = "" ;
					String customerName = "";
					String customerNo = "" ;
					String creditType = "";
					
					try {
						rs = iFMIsql.executeQuery(sqlSb.toString(), new Object[]{id});
						while(rs.next()){
							bizCode = rs.getString("bizCode");
							bizCodeName = rs.getString("bizCodeName");
							customerName = rs.getString("customerName");
							customerNo = rs.getString("customerNo");
							creditType = rs.getString("creditType");
							if("NET".equalsIgnoreCase(creditType)){
								creditType = "NET Customer";
							}else if("EM".equalsIgnoreCase(creditType)){
								creditType  = "EOM Customer";
							}
						}	
					} catch (EASBizException e1) {
						e1.printStackTrace();
					}
					
				    RptParams pp = new RptParams();
					pp.setObject("company",curCompanyInfo );
					pp.setInt("ControlScene", CreditFormulaSceneEnum.ORDER_VALUE);
					if(!StringUtils.isEmpty(bizCode)){
					    pp.setString("customerFrom", null);
				        pp.setString("customerTo", null);
				        pp.setString("bizCodeFrom", bizCode);
				        pp.setString("bizCodeTo", bizCode);
				        pp.setBoolean("isBizCode", true);
					}else if(!StringUtils.isEmpty(customerNo)){
						pp.setString("customerFrom", customerNo);
				        pp.setString("customerTo", customerNo);
				        pp.setString("bizCodeFrom", null);
				        pp.setString("bizCodeTo", null);
				        pp.setBoolean("isBizCode", false);
					}
			        pp.setString("customerGroupFrom", null);
			        pp.setString("customerGroupTo", null);
			        	
			        ICreditAnalysisRptFacade iCreditAnalysisRpt = ctx==null ? CreditAnalysisRptFacadeFactory.getRemoteInstance()
			        				: CreditAnalysisRptFacadeFactory.getLocalInstance(ctx);
			        pp.setString("TempTableName", null);
			        pp.setString("selfCond", null);
			        RptParams retParams = null;
			        try {
//			        	CreditQueryFacadeControllerBean
			        	retParams = iCreditAnalysisRpt.createTempTable(pp);
			        	boolean isByBizCode = retParams.getBoolean("isByBizCode");
			            boolean isByBizCode_Param = retParams.getBoolean("isByBizCode_Param");
			            pp.setBoolean("isByBizCode", isByBizCode);
			            pp.setBoolean("isByBizCode_Param", isByBizCode_Param);
			        	pp.setString("TempTableName",retParams.getString("TempTableName"));
			        	retParams = iCreditAnalysisRpt.query(pp, 0, 10);
					} catch (EASBizException e) {
						throw new BOSException("Query credit error.\n"+e.getMessage());
					}
			        RptRowSet rptRs = (RptRowSet)retParams.getObject("rowset");
			        BigDecimal balanceAmount = BigDecimal.ZERO;
			        BigDecimal creditAmount = BigDecimal.ZERO;
			        BigDecimal creditUsedAmount = BigDecimal.ZERO;
			        while(rptRs.next()){
			        	balanceAmount = rptRs.getBigDecimal("CreditBalance");//FBalance信用余额  
			        	creditAmount = rptRs.getBigDecimal("FAmount");//FCreditBalance信用额度
			        	creditUsedAmount = creditAmount.subtract(balanceAmount);//已使用的帐期额度
			        	break;
			        }		    
			
					sqlSb = new StringBuffer();
					sqlSb.append("SELECT  ").append("\n");
//					sqlSb.append("OTHERBILL.FID  id,  ").append("\n");
//					sqlSb.append("OTHERBILL.FNumber  number,  ").append("\n");
					sqlSb.append("OTHERBILL.FBillDate invoiceDate, ").append("\n");
					sqlSb.append("sum(OBENTRY.FUnVerifyAmountLocal) amount,  ").append("\n");
					sqlSb.append("OTHERBILL.CFDKSHInvoiceNO invoiceNo,  ").append("\n");
					sqlSb.append("OBENTRY.FCoreBillNumber orderNo, ").append("\n");
					sqlSb.append("SALEORDER.FCustomerOrderNumber  purOrderNo, ").append("\n");
					sqlSb.append("OTHERBILLPLAN.FRecievePayDate  endDate, ").append("\n");
					sqlSb.append("OTHERBILL.CFDeliveryNO trackingNo ").append("\n");
					sqlSb.append("FROM T_AR_OtherBill  OTHERBILL ").append("\n");
					sqlSb.append("INNER JOIN T_AR_OtherBillentry  OBENTRY ON OTHERBILL.FID = OBENTRY.FParentID ").append("\n");
					sqlSb.append("LEFT JOIN T_AR_OtherBillPlan  OTHERBILLPLAN ON OTHERBILL.FID = OTHERBILLPLAN.FParentID ").append("\n");
					sqlSb.append("LEFT JOIN T_SD_SaleOrder  SALEORDER ON OBENTRY.FCoreBillId = SALEORDER.FID ").append("\n");
					sqlSb.append("LEFT JOIN T_BD_Customer  CUSTOMER ON OTHERBILL.FAsstActID = CUSTOMER.FID ").append("\n");
					if(!StringUtils.isEmpty(bizCode)){
						sqlSb.append("LEFT JOIN T_SD_CreditFile creditFile on CUSTOMER.FBIZANALYSISCODEID  = creditFile.fbizanscodeid  ").append("\n");
					}else if(!StringUtils.isEmpty(customerNo)){
						sqlSb.append("LEFT JOIN T_SD_CreditFile creditFile on CUSTOMER.FID  = creditFile.fcustomerid  ").append("\n");
					}
					sqlSb.append("WHERE creditFile.FID = ? and OTHERBILL.FBillStatus = 3 ").append("\n");
					sqlSb.append("and OBENTRY.FUnVerifyAmount > 0").append("\n");
					//2022-05-19 luyl 只针对发票号不为空的数据进行催款 
					sqlSb.append("and OTHERBILL.CFDKSHInvoiceNO is not null ");
					//
					sqlSb.append("group by OTHERBILL.FBillDate,OTHERBILL.CFDKSHInvoiceNO,OBENTRY.FCoreBillNumber,SALEORDER.FCustomerOrderNumber," +
							"OTHERBILLPLAN.FRecievePayDate,OTHERBILL.CFDeliveryNO ").append("\n");
					sqlSb.append("order by OTHERBILL.FBillDate ").append("\n");
			
					try {
						//获取当前日期
						Date curUtilDate = new Date();   
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
						String curDateStr = sdf.format(curUtilDate);
						java.sql.Date curDate = new java.sql.Date(sdf.parse(curDateStr).getTime());
						
						rs = iFMIsql.executeQuery(sqlSb.toString(), new Object[]{id});
						boolean isHaveAPEntry = false;
						while(rs.next()){
							drs.moveToInsertRow();
							if(!StringUtils.isEmpty(bizCode)){
								 drs.updateString("customerName", bizCodeName);
							}else{
								 drs.updateString("customerName", customerName);
							}
						    drs.updateString("creditType", creditType);
						    drs.updateBigDecimal("creditLimitAmount", creditAmount);
						    drs.updateBigDecimal("creditUsedAmount", creditUsedAmount);
						    drs.updateBigDecimal("creditBalanceAmount", balanceAmount);
						    drs.updateDate("curDate", curDate);
						    
						    drs.updateDate("invoiceDate", rs.getDate("invoiceDate"));
						    drs.updateBigDecimal("amount", rs.getBigDecimal("amount"));
						    drs.updateString("invoiceNo", rs.getString("invoiceNo"));
						    drs.updateString("orderNo", rs.getString("orderNo"));
						    drs.updateString("purOrderNo", rs.getString("purOrderNo"));
						    java.sql.Date endDate = rs.getDate("endDate");
						    drs.updateDate("endDate", endDate);
						    drs.updateString("trackingNo", rs.getString("trackingNo"));
						    if(endDate.before(curDate)){//如果到期日在当前日期之前，说明已经过期
						    	drs.updateInt("isOverdue", 1);
						    }else{
						    	drs.updateInt("isOverdue", 0);
						    }
						    drs.updateString("creditFileID", id);
						    
						    drs.insertRow();
						    isHaveAPEntry = true;
						    isHaveData = true;
						}
						//如果是前台传递过来，没有应付账单清单也要生成PDF，但是服务器发送邮件，就不需要。
						if(ctx==null && !isHaveAPEntry){
							drs.moveToInsertRow();
							if(!StringUtils.isEmpty(bizCode)){
								 drs.updateString("customerName", bizCodeName);
							}else{
								 drs.updateString("customerName", customerName);
							}
						    drs.updateString("creditType", creditType);
						    drs.updateBigDecimal("creditLimitAmount", creditAmount);
						    drs.updateBigDecimal("creditUsedAmount", creditUsedAmount);
						    drs.updateBigDecimal("creditBalanceAmount", balanceAmount);
						    drs.updateDate("curDate", curDate);
						    drs.updateString("creditFileID", id);
						    
						    drs.updateDate("invoiceDate", null);
						    drs.updateBigDecimal("amount", BigDecimal.ZERO);
						    drs.updateString("invoiceNo", null);
						    drs.updateString("orderNo", null);
						    drs.updateString("purOrderNo", null);
						    drs.updateDate("endDate", null);
						    drs.updateString("trackingNo", null);
						    drs.updateInt("isOverdue", 0);						    
						    drs.insertRow();
						}
						
					} catch (EASBizException e1) {
						e1.printStackTrace();
					} catch (BOSException e) {
						e.printStackTrace();
					}
				}
				drs.beforeFirst();
			    
			} catch (SQLException e) {
				e.printStackTrace();
			} catch (BOSException e) {
				e.printStackTrace();
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return drs;
	}

}
