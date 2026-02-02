package com.kingdee.eas.custom.basedata.app;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.kingdee.bos.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.base.multiapprove.SqlFacadeFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.basedata.app.AbstractArcVoucherFacadeControllerBean;
import com.kingdee.eas.custom.bills.BasAssChangeTaxCollection;
import com.kingdee.eas.custom.bills.BasAssChangeTaxFactory;
import com.kingdee.eas.custom.bills.BasAssChangeTaxInfo;
import com.kingdee.eas.custom.bills.MarginDeductionCollection;
import com.kingdee.eas.custom.bills.MarginDeductionFactory;
import com.kingdee.eas.custom.bills.MarginDeductionInfo;
import com.kingdee.eas.custom.bills.PayComfirmCollection;
import com.kingdee.eas.custom.bills.PayComfirmFactory;
import com.kingdee.eas.custom.bills.PayComfirmInfo;
import com.kingdee.eas.custom.bills.PaymentManagementCollection;
import com.kingdee.eas.custom.bills.PaymentManagementEntryInfo;
import com.kingdee.eas.custom.bills.PaymentManagementFactory;
import com.kingdee.eas.custom.bills.PaymentManagementInfo;
import com.kingdee.eas.custom.bills.PreVerifyCollection;
import com.kingdee.eas.custom.bills.PreVerifyEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyFactory;
import com.kingdee.eas.custom.bills.PreVerifyInfo;
import com.kingdee.eas.custom.bills.PreVerifyRedCollection;
import com.kingdee.eas.custom.bills.PreVerifyRedEntryCollection;
import com.kingdee.eas.custom.bills.PreVerifyRedFactory;
import com.kingdee.eas.custom.bills.PreVerifyRedInfo;
import com.kingdee.eas.custom.bills.PutPaymentCollection;
import com.kingdee.eas.custom.bills.PutPaymentFactory;
import com.kingdee.eas.custom.bills.PutPaymentInfo;
import com.kingdee.eas.custom.bills.RentTaxChangeCollection;
import com.kingdee.eas.custom.bills.RentTaxChangeFactory;
import com.kingdee.eas.custom.bills.RentTaxChangeInfo;
import com.kingdee.eas.custom.bills.RevVerifyCollection;
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyFactory;
import com.kingdee.eas.custom.bills.RevVerifyInfo;
import com.kingdee.eas.custom.bills.RevVerifyRedCollection;
import com.kingdee.eas.custom.bills.RevVerifyRedEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyRedFactory;
import com.kingdee.eas.custom.bills.RevVerifyRedInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterCollection;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterFactory;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo;
import com.kingdee.eas.custom.businessbills.ChangeManageCollection;
import com.kingdee.eas.custom.businessbills.ChangeManageFactory;
import com.kingdee.eas.custom.businessbills.ChangeManageInfo;
import com.kingdee.eas.custom.businessbills.FactoringUtil;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.gl.pwci.utils.DBUtils;
import com.kingdee.eas.custom.util.GenerateVoucherTempUtil;
import com.kingdee.eas.mm.pdm.DbUtils;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
/**
 * 生成预制证事务功能
 * @author kingdee
 *
 */
public class ArcVoucherFacadeControllerBean extends AbstractArcVoucherFacadeControllerBean
{
    /**
	 * 序列化串号
	 */
	private static final long serialVersionUID = 7035861358726086110L;
	//日志对象
	//
	private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.basedata.app.ArcVoucherFacadeControllerBean");
    private final static String NO_NEED_EXEC = "不符合执行要求";
	
	
    /**
     * 收款
     */
    protected void _GenerateReceiptManagementVoucher(Context ctx)throws BOSException, EASBizException
    {
    	/*ReceiptManagementCollection receiptManagementCollection = ReceiptManagementFactory.getLocalInstance(ctx).getReceiptManagementCollection();
    	for (int i = 0; i < receiptManagementCollection.size(); i++) {
    			String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(receiptManagementCollection.get(i).getId().toString(),"Eleasing_BizChage_ReceiptManagement",ctx);
    			if (errorMsg.length() > 0) {
    				continue;
    			}
    	}*/
    	logger.info("收款事务弃用！");
    }
    
   /**
    * 投放审批
    */
    protected void _GeneratePayConfirmVoucher(Context ctx)throws BOSException, EASBizException
    {
    	//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_TFSP";
    	//投放审批单
    	PayComfirmCollection payComfirmCollection = PayComfirmFactory.getLocalInstance(ctx).getPayComfirmCollection("select *,contract.*,contract.tenBizType.* where id not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%投放审批%'  and FSourceBillID is not null) and createTime >= '"+initDateByMonth()+"' and description is null");
    	int successNumber = 0;

    	int cSize = 0;//长度控制
    	int max = FactoringUtil.generatePayConfirmVoucherSize(ctx);
    	for (int i = 0; i < payComfirmCollection.size(); i++) {
    		PayComfirmInfo pcif = payComfirmCollection.get(i);
    	    if (pcif != null) {
        	    TenantContractInfo contract = pcif.getContract();
        	    if (contract != null) {
        	    	String cNumber = contract.getNumber();
        	    	if(cNumber.startsWith("XWC")){
        	    		continue;
        	    		} else if (pcif != null && pcif.getId() != null) {
        	    		//更新特殊标记
        	    		String updateSql = "update CT_BIL_PayComfirm set FDescription = '"+specialFlag+"' where FID = '"+pcif.getId().toString()+"'";
        	    		int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
        	    		successNumber += executeSql;
        	    		cSize++;
        	    		if (cSize >= max) {
        	    			break;
        	    			}
    					}
        	    	} 
				}
    	    }
    	logger.info("时间："+sdf.format(new Date())+"，投放审批事务更新特殊标记，共："+successNumber+"条记录！");
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//查询已打标记的内容
    	PayComfirmCollection payComfirmCollectionSpecial = PayComfirmFactory.getLocalInstance(ctx).getPayComfirmCollection("select *,contract.*,contract.tenBizType.* where description = '"+specialFlag+"'");
    	//遍历执行
    	for (int i = 0; i < payComfirmCollectionSpecial.size(); i++) {
    		PayComfirmInfo payComfirmInfo = payComfirmCollectionSpecial.get(i);
    		//合同号
			String contractNumber = payComfirmInfo.getContract().getNumber();
			//模板名称
			String tempNumber = "TFSPD";
			//业务类型区分
			TenBizTypeInfo bizTypeDisplay = payComfirmInfo.getContract().getTenBizType();
			if(bizTypeDisplay!=null && "YWLX_3".equals(bizTypeDisplay.getNumber())){
				 tempNumber = "TFSPD_WD";
			}else if(bizTypeDisplay!=null && "YWLX_4".equals(bizTypeDisplay.getNumber())){
				tempNumber = "TFSPD_BL";
			}
			//小微C的投放审批不用生成预制证20191023
			if(contractNumber.startsWith("XWC")){
				continue;
			}else{
	    		String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(payComfirmCollectionSpecial.get(i).getId().toString(),tempNumber,ctx);
	    		if (errorMsg.length() > 0) {
	    			//2020-02-17 反写原始单据字段，提供错误信息提示
	    			payComfirmInfo.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
	    			//更新字段·分录
					SelectorItemCollection sc2 = new SelectorItemCollection();
					sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
					//数据库更新
					PayComfirmFactory.getLocalInstance(ctx).updatePartial(payComfirmInfo, sc2);
					//如果出现错误，释放特殊标记，避免后续不再执行
					String updateSql = "update CT_BIL_PayComfirm set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+payComfirmInfo.getId().toString()+"'";
		    		SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
					continue;
				}else{
					//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
	    			payComfirmInfo.setErrorMsg4Voucher("");
	    			//更新字段·分录
					SelectorItemCollection sc2 = new SelectorItemCollection();
					sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
					//数据库更新
					PayComfirmFactory.getLocalInstance(ctx).updatePartial(payComfirmInfo, sc2);
				}
			}
		}
    }

    /**
     * 首次投放·二次投放
     */
    protected void _GeneratePutPaymentVoucher(Context ctx)throws BOSException, EASBizException
    {
    	//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_TF";;
    	//投放单
    	PutPaymentCollection putPaymentCollection = PutPaymentFactory.getLocalInstance(ctx).getPutPaymentCollection("select *,bizNumber.*,bizNumber.tenBizType.*  where id not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%投放%'  and FSourceBillID is not null) and createTime >= '"+initDateByMonth()+"' and description is null");
    	//更新特殊标记
    	int collectionSize = 50;//长度控制
    	if(putPaymentCollection.size() <= collectionSize){
    		collectionSize = putPaymentCollection.size();
    	}
    	//遍历更新
    	int successNumber = 0;
    	for (int i = 0; i < collectionSize; i++) {
    		String updateSql = "update CT_BIL_PutPayment set FDescription = '"+specialFlag+"' where FID = '"+putPaymentCollection.get(i).getId().toString()+"'";
    		int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    		successNumber += executeSql;
    	}
    	logger.info("时间："+sdf.format(new Date())+"，首次投放·二次投放事务更新特殊标记，共："+successNumber+"条记录！");
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//查询已打标记的内容
    	PutPaymentCollection putPaymentCollectionSpecial = PutPaymentFactory.getLocalInstance(ctx).getPutPaymentCollection("select *,bizNumber.*,bizNumber.tenBizType.*  where description = '"+specialFlag+"'");
    	for (int i = 0; i < putPaymentCollectionSpecial.size(); i++) {
    		 boolean isFirst = putPaymentCollectionSpecial.get(i).isFirstPutPayment();
    		 boolean isXW = putPaymentCollectionSpecial.get(i).isIsXW();
			 //模板名称
			 String tempNumber = "XMTF_ECTF";
			 //是否首次投放
			 if (isFirst) {
				 tempNumber = "Eleasing_BizChage_PutPayment";
			}
			 //是否小微
			 if(isXW){
				tempNumber = "XWCD"; 
			 }
			//业务类型区分
			TenBizTypeInfo bizTypeDisplay = putPaymentCollectionSpecial.get(i).getBizNumber().getTenBizType();
			if(bizTypeDisplay!=null && "YWLX_3".equals(bizTypeDisplay.getNumber())){
				 tempNumber = "Eleasing_BizChage_PutPayment_WD";
			}else if(bizTypeDisplay!=null && "YWLX_4".equals(bizTypeDisplay.getNumber())){
				tempNumber = "Eleasing_BizChage_PutPayment_BL";
			}
    		String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(putPaymentCollectionSpecial.get(i).getId().toString(),tempNumber,ctx);
    		if (errorMsg.length() > 0) {
    			//2020-02-17 反写原始单据字段，提供错误信息提示
    			PutPaymentInfo putPaymentInfo = putPaymentCollectionSpecial.get(i);
    			putPaymentInfo.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
    			//更新字段·分录
				SelectorItemCollection sc2 = new SelectorItemCollection();
				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
				//数据库更新
				PutPaymentFactory.getLocalInstance(ctx).updatePartial(putPaymentInfo,sc2);
				//如果执行失败，释放标记
				String updateSql = "update CT_BIL_PutPayment set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+putPaymentInfo.getId().toString()+"'";
	    		SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
				continue;
			}else{
				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
    			PutPaymentInfo putPaymentInfo = putPaymentCollectionSpecial.get(i);
    			putPaymentInfo.setErrorMsg4Voucher("");
    			//更新字段·分录
				SelectorItemCollection sc2 = new SelectorItemCollection();
				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
				//数据库更新
				PutPaymentFactory.getLocalInstance(ctx).updatePartial(putPaymentInfo,sc2);
			}
		}
    }
    /**
     * 起租
     */
    protected void _GenerateRentCreationVoucher(Context ctx)throws BOSException, EASBizException
    {
    	//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_QZ";;
    	//起租单
//    	ChangeManageCollection changeManageCollection = ChangeManageFactory.getLocalInstance(ctx).getChangeManageCollection("WHERE isStart = 1 AND id not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%项目起租%' and FSourceBillID is not null ) and createTime >= '"+initDateByMonth()+"' and sourceFunction is null");
//    	//遍历更新
//    	int successNumber = 0;
//    	int cSize = 0;//长度控制
    	int max = FactoringUtil.generateRentCreationVoucherSize(ctx);
//    	for (int i = 0; i < changeManageCollection.size(); i++) {
//    	    if (changeManageCollection != null && changeManageCollection.get(i) != null && changeManageCollection.get(i).isIsXW()){
//    	    		continue;
//    		} else if (changeManageCollection != null && changeManageCollection.get(i) != null && changeManageCollection.get(i).getId()!= null) {
//    			//更新特殊标记
//    			String updateSql = "update CT_BUS_ChangeManage set FSourceFunction = '"+specialFlag+"' where FID = '"+changeManageCollection.get(i).getId().toString()+"'";
//        		int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
//        		successNumber += executeSql;
//				cSize++;
//				if (cSize >= max) {
//					break;
//					}
//				}
//    	}
//    	logger.info("时间："+sdf.format(new Date())+"，起租事务更新特殊标记，共："+successNumber+"条记录！");
    	StringBuilder sql = new StringBuilder();
		sql.append(" /*dialect*/ ");
		sql.append(" select top ");
		sql.append(max);
		sql.append(".a.fid from CT_BUS_ChangeManage a ");
		sql.append(" left join CT_BUS_ActProVoucher b ");
		sql.append(" on a.fid = b.FSourceBillID ");
		sql.append(" where ");
		sql.append(" 	a.cfisStart = 1 and ");
		sql.append(" 	a.cfisxw = 0 and ");
		sql.append(" 	a.fcreateTime > '");
		sql.append(initDateByMonth());
		sql.append("' and ");
		sql.append(" 	a.FSourceFunction is null and  ");
		sql.append(" 	b.fid is null ");
		sql.append(" 	order by a.fcreateTime asc ");
		
		System.out.println("查找起租满足生成预制证的SQL：" + sql.toString());
    	IRowSet rowSet = DbUtil.executeQuery(ctx, sql.toString());
    	List<String> billIdList = new ArrayList<String>();
    	try {
			while (rowSet.next()) {
				billIdList.add(rowSet.getString("fid"));
			}
		} catch (SQLException e) {
			System.out.println("执行SQL异常：" + e.getMessage());
			return;
		}
		if (billIdList.size() == 0) {
			System.out.println("未查询到对应的起租单");
			return;
		}
		String updateSql = "/*dialect*/update CT_BUS_ChangeManage set FSourceFunction = '" + specialFlag + "' where FID in (" + DBUtils.getSubCondition(billIdList) + ")";
		System.out.println("批量更新起租单的特殊标记SQL：" + updateSql);
		DbUtil.execute(ctx, updateSql);
			
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//查询已打标记的内容
//    	ChangeManageCollection changeManageCollectionSpecial = ChangeManageFactory.getLocalInstance(ctx).getChangeManageCollection("WHERE  sourceFunction = '"+specialFlag+"'");
		String lastUpdateSql = "/*dialect*/update CT_BUS_ChangeManage set FSourceFunction = ?, CFErrorMsg4Voucher = ?, flastupdatetime = ?, FLastUpdateUserID = ? where FID = ?";
		List<Object[]> paramsList = new ArrayList<Object[]>();
    	for (int i = 0; i < billIdList.size(); i++) {
    		Object[] objUpdate = new Object[5];
//    	for (int i = 0; i < changeManageCollectionSpecial.size(); i++) {
    		//小微起租则跳过，直接先筛选
//    		if(changeManageCollectionSpecial.get(i).isIsXW()){
//    			continue;
//    		}
    		// Richard-2023 Start  
    		/*
    		if(FactoringUtil.isEnableFactoring(ctx)) {
    			TenantContractInfo contractInfo = changeManageCollectionSpecial.get(i).getContract();
    			String bizTypeNumber = FactoringUtil.getBizTypeNumberByContractId(ctx, contractInfo.getId().toString());
    			if("YWLX_4".equals(bizTypeNumber)) {
    				continue;
    			}
    		}
    		*/
    		// Richard-2023 End
    		objUpdate[0] = specialFlag;
			objUpdate[1] = null;
    		objUpdate[2] = new Timestamp(new Date().getTime());
    		objUpdate[3] = ctx.getCaller().toString();
			objUpdate[4] = billIdList.get(i);
    		String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(billIdList.get(i),"UP_MODEL_TEMPLATE",ctx);
    		if (errorMsg.length() > 0) {
    			System.out.println(billIdList.get(i) + "生成起租预制证异常：" + errorMsg);
    			objUpdate[0] = NO_NEED_EXEC;
    			objUpdate[1] = formatErrorMsg(errorMsg);
    			//2020-02-17 反写原始单据字段，提供错误信息提示
//    			changeManageInfo.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
//    			//更新字段·分录
//				SelectorItemCollection sc2 = new SelectorItemCollection();
//				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
//				//数据库更新
//				ChangeManageFactory.getLocalInstance(ctx).updatePartial(changeManageInfo,sc2);
//				//如果执行失败，则释放特殊标记
//				updateSql = "update CT_BUS_ChangeManage set FSourceFunction = '"+NO_NEED_EXEC+"' where FID = '"+billIdList.get(i)+"'";
//	    		 SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
//				continue;
			}
    		paramsList.add(objUpdate);
		}
    	System.out.println(specialFlag + "更新起租单信息");
    	DbUtil.executeBatch(ctx, lastUpdateSql, paramsList);
    	System.out.println(specialFlag + "更新完毕");
    }

    /**
     * 付款
     */    
    protected void _GeneratePaymentManagementVoucher(Context ctx)throws BOSException, EASBizException
    {
    	//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_FK";
    	//付款单
//    	PaymentManagementCollection paymentManagementCollection = 
//    		PaymentManagementFactory.getLocalInstance(ctx).getPaymentManagementCollection("select *,entrys.noToVoucher, entrys.costType.*,entrys.payFund.* " +
//    				"WHERE  id not in " +
//    				"	(select FSourceBillID from CT_BUS_ActProVoucher " +
//    				"where (CFEvent like '%保证金返还%' OR CFEvent like '%保险费支出%' OR CFEvent like '%网银退款%')  and FSourceBillID is not null) and createTime >= '"+initDateByMonth() +
//    				"' and description is null");
    	Map<String, String> costTypeMap = new HashMap<String, String>();
    	int max = FactoringUtil.generatePaymentManagementVoucherSize(ctx);
    	StringBuilder sql = new StringBuilder();
		sql.append(" /*dialect*/ ");
		sql.append(" select top ");
		sql.append(max);
		sql.append(" t.fid, d.fnumber ");
		sql.append(" from CT_BIL_PaymentManagement t ");
		sql.append(" inner join CT_BIL_PaymentManagementEntry e  ");
		sql.append(" on e.fparentid = t.fid ");
		sql.append(" left join CT_BUS_ActProVoucher b  ");
		sql.append(" on t.fid = b.FSourceBillID ");
		sql.append(" left join CT_BAS_PayFund c ");
		sql.append(" on c.fid = e.CFPayFundID ");		
		sql.append(" left join CT_BAS_CostType d ");
		sql.append(" on d.fid = e.CFCostTypeID ");
		sql.append(" where t.fcreateTime > '");
		sql.append(initDateByMonth());
		sql.append("' and (d.fname_l2 = '保险费支出' ");
		sql.append(" or ");
		sql.append("        d.fname_l2 = '退款'  ");
		sql.append(" or ");
		sql.append(" (d.fname_l2 = '保证金' ");
		sql.append("    and c.fname_l2 <> '抵扣') ");
		sql.append("       ) ");
		sql.append(" and b.fid is null ");
		sql.append(" and (e.CFNoToVoucher = 0 or e.CFNoToVoucher is null) ");
		sql.append(" and (t.CFIsActPro <> 1 or t.CFIsActPro is null) ");
		sql.append(" and t.FDescription is null ");
		sql.append(" order by t.fcreateTime asc ");

		System.out.println("查找付款单满足生成预制证的SQL：" + sql.toString());
    	IRowSet rowSet = DbUtil.executeQuery(ctx, sql.toString());
		List<String> billIdList = new ArrayList<String>();
    	try {
			while (rowSet.next()) {
				billIdList.add(rowSet.getString("fid"));
				costTypeMap.put(rowSet.getString("fid"), rowSet.getString("fnumber"));
			}
		} catch (SQLException e) {
			System.out.println("执行SQL异常：" + e.getMessage());
			return;
		}
		if (billIdList == null || billIdList.size() == 0) {
			System.out.println("未查询到需要生成预制证的付款单");
			return;
		}
		String updateSql = "/*dialect*/update CT_BIL_PaymentManagement set FDescription = '" + specialFlag + "' where FID in (" + DBUtils.getSubCondition(billIdList) + ")";
		System.out.println("批量更新起租单的特殊标记SQL：" + updateSql);
		DbUtil.execute(ctx, updateSql);
		
    	//遍历更新
//    	int cSize = 0;
//    	int successNumber = 0;
//    	for (int i = 0; i < paymentManagementCollection.size(); i++) {
//    		PaymentManagementInfo pmif = paymentManagementCollection.get(i);
//    		if (pmif == null) {
//    			continue;
//    			} 
//    		if (pmif != null && pmif.isCFIsActPro()){
//    				continue;
//    		} else {
//				PaymentManagementEntryInfo pmeif = pmif.getEntrys().get(0);
//	    		if (pmeif != null && pmeif.getCostType() != null && pmeif.getCostType().getNumber() != null){
//	    			String cNumber = pmeif.getCostType().getNumber();
//	    			//款项类型
//	    			if (!pmeif.isNoToVoucher()) {
//	    				/**
//	    				 * 保险费支出 退款 保证金
//	    				 */
//	    				if ("KXLX_7".equals(cNumber)||"KXLX_16".equals(cNumber)||"KXLX_2".equals(cNumber)) {
//	    					//更新特殊标记
//	    		    		String updateSql = "update CT_BIL_PaymentManagement set FDescription = '"+specialFlag+"' where FID = '"+pmif.getId().toString()+"'";
//	    		    		int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
//	    		    		successNumber += executeSql;
//	    					cSize++;
//	    					if (cSize >= max) {
//	    						break;
//	    						}
//	    					}
//	    				}else{
//	    					continue;
//	    				}
//	    			}
//			}
//		}
//    	logger.info("时间："+sdf.format(new Date())+"，付款事务更新特殊标记，共："+successNumber+"条记录！");
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//只查询当月前后一月的满足条件的数据
//    	PaymentManagementCollection paymentManagementCollectionSpecial = PaymentManagementFactory.getLocalInstance(ctx).getPaymentManagementCollection("select *,entrys.noToVoucher, entrys.costType.*,entrys.payFund.* where description = '"+specialFlag+"'");
//    	for (int i = 0; i < paymentManagementCollectionSpecial.size(); i++) {
		String billId;
		String lastUpdateSql = "update CT_BIL_PaymentManagement set FDescription = ?, CFErrorMsg4Voucher = ?, flastupdatetime = ?, FLastUpdateUserID = ? where FID = ?";
		List<Object[]> paramsList = new ArrayList<Object[]>();
		for (int i = 0; i < billIdList.size(); i++) {
			billId = billIdList.get(i);
			Object[] objUpdate = new Object[5];
    		//付款对象
//    		PaymentManagementInfo pmi = paymentManagementCollectionSpecial.get(i);
//    		if (pmi ==null || pmi.isCFIsActPro()) {
//				continue;
//			} else {
				//分录对象
//				PaymentManagementEntryInfo pmei = pmi.getEntrys().get(0);
				//款项类型
//				String costNumber = pmei.getCostType().getNumber();
			String costNumber = costTypeMap.get(billId);
//				if (!pmei.isNoToVoucher()) {
					String tempNumber = "";
					if ("KXLX_7".equals(costNumber)) {
						tempNumber = "XMFK_BXFZC";
					} else if ("KXLX_16".equals(costNumber))  {
						tempNumber = "XMFK_WYTK";
					}else if ("KXLX_2".equals(costNumber))  {
						tempNumber = "XMFK_BZJFH";
					}
					objUpdate[0] = specialFlag;
					objUpdate[1] = null;
		    		objUpdate[2] = new Timestamp(new Date().getTime());
		    		objUpdate[3] = ctx.getCaller().toString();
					objUpdate[4] = billIdList.get(i);
					//不符合上述条件
					if ("".equals(tempNumber)) {
						objUpdate[0] = NO_NEED_EXEC;
		    			objUpdate[1] = costNumber + "款项类型匹配不到预制证映射模板编码";
					}else{
						String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(billId,tempNumber,ctx);
						if (errorMsg.length() > 0) {
							objUpdate[0] = NO_NEED_EXEC;
			    			objUpdate[1] = formatErrorMsg(errorMsg);
							//2020-02-17 反写原始单据字段，提供错误信息提示
//							pmi.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
//			    			//更新字段·分录
//							SelectorItemCollection sc2 = new SelectorItemCollection();
//							sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
//							//数据库更新
//							PaymentManagementFactory.getLocalInstance(ctx).updatePartial(pmi,sc2);
//							//生成失败的时候，释放特殊标记
//							String updateSql = "update CT_BIL_PaymentManagement set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+pmi.getId().toString()+"'";
//				    		SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
//							continue;
//						}else{
							//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
//							pmi.setErrorMsg4Voucher("");
//			    			//更新字段·分录
//							SelectorItemCollection sc2 = new SelectorItemCollection();
//							sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
//							//数据库更新
//							PaymentManagementFactory.getLocalInstance(ctx).updatePartial(pmi,sc2);
						}
					}
//				}else{
//					continue;
//				}
//			}
					paramsList.add(objUpdate);
		}
    	DbUtil.executeBatch(ctx, lastUpdateSql, paramsList);
    }
    /**
     * 预收冲销
     */
    protected void _GenerateAdvanceManagementVoucher(Context ctx)throws BOSException, EASBizException
    {
    	/*AdvanceManagementCollection advanceManagementCollection = AdvanceManagementFactory.getLocalInstance(ctx).getAdvanceManagementCollection();
    	for (int i = 0; i < advanceManagementCollection.size(); i++) {
    		String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(advanceManagementCollection.get(i).getId().toString(),"Eleasing_BizChage_AdvanceManagement",ctx);
    		if (errorMsg.length() > 0) {
				continue;
			}
		}*/
    }
    /**
     * 收入确认
     */
    protected void _GenerateIncomeConfirmVoucher(Context ctx)throws BOSException, EASBizException
    {
    	//手工单
    	/*IncomeConfirmCollection incomeConfirmCollection = IncomeConfirmFactory.getLocalInstance(ctx).getIncomeConfirmCollection();
    	for (int i = 0; i < incomeConfirmCollection.size(); i++) {
    		String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(incomeConfirmCollection.get(i).getId().toString(),"IncomeConfirmToPreVoucher",ctx);
    		if (errorMsg.length() > 0) {
				continue;
			}
		}*/
    }
    /**
     * 利率调整
     */
	protected void _GenerateAdjustInterestMatterVoucher(Context ctx) throws BOSException, EASBizException {
		AdjustInterestMatterCollection adjustInterestMatterCollection = AdjustInterestMatterFactory.getLocalInstance(ctx).getAdjustInterestMatterCollection();
		for (int i = 0; i < adjustInterestMatterCollection.size(); i++) {
			String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(adjustInterestMatterCollection.get(i).getId().toString(),"Eleasing_BizChage_AdjustInterestMatter",ctx);
    		if (errorMsg.length() > 0) {
    			if (errorMsg.length() > 0) {
					//2020-02-17 反写原始单据字段，提供错误信息提示
    				AdjustInterestMatterInfo adjustInterestMatterInfo = adjustInterestMatterCollection.get(i);
    				adjustInterestMatterInfo.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
	    			//更新字段·分录
					SelectorItemCollection sc2 = new SelectorItemCollection();
					sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
					//数据库更新
					AdjustInterestMatterFactory.getLocalInstance(ctx).updatePartial(adjustInterestMatterInfo,sc2);
					continue;
				}else{
					//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
    				AdjustInterestMatterInfo adjustInterestMatterInfo = adjustInterestMatterCollection.get(i);
    				adjustInterestMatterInfo.setErrorMsg4Voucher("");
	    			//更新字段·分录
					SelectorItemCollection sc2 = new SelectorItemCollection();
					sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
					//数据库更新
					AdjustInterestMatterFactory.getLocalInstance(ctx).updatePartial(adjustInterestMatterInfo,sc2);
				}
				continue;
			}
		}
	}
	/**
	 * 税率调整（设备款进项）
	 */
	protected void _GenerateBasAssChangeTaxVoucher(Context ctx) throws BOSException, EASBizException {
		BasAssChangeTaxCollection basAssChangeTaxCollection = BasAssChangeTaxFactory.getLocalInstance(ctx).getBasAssChangeTaxCollection();
		for (int i = 0; i < basAssChangeTaxCollection.size(); i++) {
			String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(basAssChangeTaxCollection.get(i).getId().toString(),"Eleasing_BizChage_BasAssChangeTax",ctx);
    		if (errorMsg.length() > 0) {
    			//2020-02-17 反写原始单据字段，提供错误信息提示
				BasAssChangeTaxInfo basAssChangeTaxInfo = basAssChangeTaxCollection.get(i);
				basAssChangeTaxInfo.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
    			//更新字段·分录
				SelectorItemCollection sc2 = new SelectorItemCollection();
				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
				//数据库更新
				BasAssChangeTaxFactory.getLocalInstance(ctx).updatePartial(basAssChangeTaxInfo,sc2);
				continue;
			}else{
				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
				BasAssChangeTaxInfo basAssChangeTaxInfo = basAssChangeTaxCollection.get(i);
				basAssChangeTaxInfo.setErrorMsg4Voucher("");
    			//更新字段·分录
				SelectorItemCollection sc2 = new SelectorItemCollection();
				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
				//数据库更新
				BasAssChangeTaxFactory.getLocalInstance(ctx).updatePartial(basAssChangeTaxInfo,sc2);
			}
		}
	}
	/**
	 * 合同变更
	 */    
	protected void _GenerateChangeManageVoucher(Context ctx) throws BOSException, EASBizException {
		//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis());
    	//合同变更单
    	ChangeManageCollection changeManageCollection = ChangeManageFactory.getLocalInstance(ctx).getChangeManageCollection("WHERE isStart != 1 AND id not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%资产变更%'  and FSourceBillID is not null) and createTime >= '"+initDateByMonth()+"' and sourceFunction is null");
    	int successNumber = 0;
    	int cSize = 0;//长度控制
    	int max = FactoringUtil.generateChangeManageVoucherSize(ctx);
    	for (int i = 0; i < changeManageCollection.size(); i++) {
    		ChangeManageInfo cmif = changeManageCollection.get(i);
    		if(cmif == null ){
    			continue;
    		}
			boolean isXW = cmif.isIsXW();
			if (cmif.getDescription() != null && ("调息变更".equals(cmif.getDescription()) || "税率变更".equals(cmif.getDescription()) || "其他变更".equals(cmif.getDescription()) ||  "手工变更".equals(cmif.getDescription()))) {
				continue;
			}else if(isXW) {
				continue;
			}else{
				//更新特殊标记
				String updateSql = "update CT_BUS_ChangeManage set FSourceFunction = '"+specialFlag+"' where FID = '"+cmif.getId().toString()+"'";
				int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
				successNumber += executeSql;
				cSize++;
				if (cSize >= max) {
					break;
					}
				}
		}

    	logger.info("时间："+sdf.format(new Date())+"，合同变更事务更新特殊标记，共："+successNumber+"条记录！");
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//只查询当月前后一月的满足条件的数据
		ChangeManageCollection changeManageCollectionSpecial = ChangeManageFactory.getLocalInstance(ctx).getChangeManageCollection("WHERE isStart != 1 AND sourceFunction = '"+specialFlag+"'");
		for (int i = 0; i < changeManageCollectionSpecial.size(); i++) {
			//合同变更信息
			ChangeManageInfo changeManageInfo = changeManageCollectionSpecial.get(i);
			//是否小微项目（小微起租单不生成凭证）
			boolean isXW = changeManageInfo.isIsXW();
			//调息变更不生成预制证
			if (changeManageInfo.getDescription() != null && ("调息变更".equals(changeManageInfo.getDescription()) || "税率变更".equals(changeManageInfo.getDescription()) || "其他变更".equals(changeManageInfo.getDescription()) ||  "手工变更".equals(changeManageInfo.getDescription()) )) {
				continue;
			} else if(isXW){
				continue;
			} else {
				String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(changeManageCollectionSpecial.get(i).getId().toString(),"Eleasing_BizChage_ChangeManage",ctx);
	    		if (errorMsg.length() > 0) {
	    			//2020-02-17 反写原始单据字段，提供错误信息提示
	    			changeManageInfo.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
	    			//更新字段·分录
					SelectorItemCollection sc2 = new SelectorItemCollection();
					sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
					//数据库更新
					ChangeManageFactory.getLocalInstance(ctx).updatePartial(changeManageInfo,sc2);
					//执行失败，释放特殊标记
					String updateSql = "update CT_BUS_ChangeManage set FSourceFunction = '"+NO_NEED_EXEC+"' where FID = '"+changeManageInfo.getId().toString()+"'";
		    		SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
					continue;
				}else{
					//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
	    			changeManageInfo.setErrorMsg4Voucher("");
	    			//更新字段·分录
					SelectorItemCollection sc2 = new SelectorItemCollection();
					sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
					//数据库更新
					ChangeManageFactory.getLocalInstance(ctx).updatePartial(changeManageInfo,sc2);
				}
			}
		}
	}
	/**
	 * 保证金抵扣
	 */
	protected void _GenerateMarginDeductionVoucher(Context ctx) throws BOSException, EASBizException {
		//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_DZJDK";
    	//预收核销红冲单
    	MarginDeductionCollection marginDeductionCollection = MarginDeductionFactory.getLocalInstance(ctx).getMarginDeductionCollection("where id not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%保证金抵扣%'  and FSourceBillID is not null) and createTime >= '"+initDateByMonth()+"' and description is null");
    	//更新特殊标记
    	int collectionSize = 50;//长度控制
    	if(marginDeductionCollection.size() <= collectionSize){
    		collectionSize = marginDeductionCollection.size();
    	}
    	//遍历更新
    	int successNumber = 0;
    	for (int i = 0; i < collectionSize; i++) {
    		String updateSql = "update CT_BIL_MarginDeduction set FDescription = '"+specialFlag+"' where FID = '"+marginDeductionCollection.get(i).getId().toString()+"'";
    		int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    		successNumber += executeSql;
    	}
    	logger.info("时间："+sdf.format(new Date())+"，保证金抵扣事务更新特殊标记，共："+successNumber+"条记录！");
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//只查询当月前后一月的满足条件的数据-查询特殊标记数据
		MarginDeductionCollection marginDeductionCollectionSpecial = MarginDeductionFactory.getLocalInstance(ctx).getMarginDeductionCollection("where description = '"+specialFlag+"'");
		for (int i = 0; i < marginDeductionCollectionSpecial.size(); i++) {
			/*
			 * 保理、委贷、租赁区分
			 * @date 2019.11.07
			 * @author weishengli
			 */
			//业务类型判断·默认为租赁
			String tempTypeStr = "Eleasing_BizChage_MarginDeduction";
			MarginDeductionInfo info = MarginDeductionFactory.getLocalInstance(ctx).getMarginDeductionInfo("select *,bizNUmber.*, bizNUmber.tenBizType.number where id = '"+marginDeductionCollectionSpecial.get(i).getId().toString()+"'");
			TenantContractInfo bizNumber = info.getBizNUmber();
			if(bizNumber != null){
				String number = bizNumber.getTenBizType().getNumber();
				if("YWLX_3".equals(number)){//委贷
					tempTypeStr = "Eleasing_BizChage_MarginDeductionWD";
				}else if("YWLX_4".equals(number)){//保理
					tempTypeStr = "Eleasing_BizChage_MarginDeductionBL";
				}
			}
			String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(marginDeductionCollectionSpecial.get(i).getId().toString(),tempTypeStr,ctx);
    		if (errorMsg.length() > 0) {
    			//2020-02-17 反写原始单据字段，提供错误信息提示
    			info.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
    			//更新字段·分录
				SelectorItemCollection sc2 = new SelectorItemCollection();
				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
				//数据库更新
				MarginDeductionFactory.getLocalInstance(ctx).updatePartial(info,sc2);
				//执行失败，释放特殊标记
				String updateSql = "update CT_BIL_MarginDeduction set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+info.getId().toString()+"'";
	    		SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
				continue;
			}else{
				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
    			info.setErrorMsg4Voucher("");
    			//更新字段·分录
				SelectorItemCollection sc2 = new SelectorItemCollection();
				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
				//数据库更新
				MarginDeductionFactory.getLocalInstance(ctx).updatePartial(info,sc2);
			}
		}
	}
	/**
	 * 税率变更（租金序列销项）
	 */
	protected void _GenerateRentTaxChangeVoucher(Context ctx) throws BOSException, EASBizException {
		RentTaxChangeCollection rentTaxChangeCollection = RentTaxChangeFactory.getLocalInstance(ctx).getRentTaxChangeCollection();
		for (int i = 0; i < rentTaxChangeCollection.size(); i++) {
			String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(rentTaxChangeCollection.get(i).getId().toString(),"Eleasing_BizChage_RentTaxChange",ctx);
    		if (errorMsg.length() > 0) {
    			//2020-02-17 反写原始单据字段，提供错误信息提示
    			RentTaxChangeInfo rentTaxChangeInfo = rentTaxChangeCollection.get(i);
    			rentTaxChangeInfo.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
    			//更新字段·分录
				SelectorItemCollection sc2 = new SelectorItemCollection();
				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
				//数据库更新
				RentTaxChangeFactory.getLocalInstance(ctx).updatePartial(rentTaxChangeInfo,sc2);
				continue;
			}else{
				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
    			RentTaxChangeInfo rentTaxChangeInfo = rentTaxChangeCollection.get(i);
    			rentTaxChangeInfo.setErrorMsg4Voucher("");
    			//更新字段·分录
				SelectorItemCollection sc2 = new SelectorItemCollection();
				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
				//数据库更新
				RentTaxChangeFactory.getLocalInstance(ctx).updatePartial(rentTaxChangeInfo,sc2);
			}
		}
	}
	
	/**
	 * 预收核销红冲
	 */
	@Override
	protected void _GeneratePreVerifyRedVoucher(Context ctx) throws BOSException, EASBizException {
		//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_YSHXHC";
    	//预收核销红冲单
    	PreVerifyRedCollection preVerifyRedCollection = PreVerifyRedFactory.getLocalInstance(ctx).getPreVerifyRedCollection("where id not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%预收核销%红冲%'  and FSourceBillID is not null ) and createTime >= '"+initDateByMonth()+"' and description is null");
    	//更新特殊标记
    	int collectionSize = 50;//长度控制
    	if(preVerifyRedCollection.size() <= collectionSize){
    		collectionSize = preVerifyRedCollection.size();
    	}
    	//遍历更新
    	int successNumber = 0;
    	for (int i = 0; i < collectionSize; i++) {
    		String updateSql = "update CT_BIL_PreVerifyRed set FDescription = '"+specialFlag+"' where FID = '"+preVerifyRedCollection.get(i).getId().toString()+"'";
    		int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    		successNumber += executeSql;
    	}
    	logger.info("时间："+sdf.format(new Date())+"，预收核销红冲事务更新特殊标记，共："+successNumber+"条记录！");
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//只查询当月前后一月的满足条件的数据-查询特殊标记数据
		PreVerifyRedCollection preVerifyRedCollectionSpecial = PreVerifyRedFactory.getLocalInstance(ctx).getPreVerifyRedCollection("where description = '"+specialFlag+"'");
    	for (int i = 0; i < preVerifyRedCollectionSpecial.size(); i++) {
	    		/*
				 * 保理、委贷、租赁区分
				 * @date 2019.11.07
				 * @author weishengli
				 */
				//业务类型判断·默认为租赁
				String tempTypeStr = "YSHX_HC";
				PreVerifyRedInfo preVerifyInfo = PreVerifyRedFactory.getLocalInstance(ctx).getPreVerifyRedInfo("select *,entrys.*,entrys.bizNumber.tenBizType.* where id = '"+preVerifyRedCollectionSpecial.get(i).getId().toString()+"'");
				PreVerifyRedEntryCollection entrys = preVerifyInfo.getEntrys();
				for (int j = 0; j < entrys.size(); j++) {
					TenantContractInfo bizNumber = entrys.get(j).getBizNumber();
					if(bizNumber != null){
						String number = bizNumber.getTenBizType().getNumber();
						if("YWLX_3".equals(number)){//委贷
							tempTypeStr = "Eleasing_BizChage_AdvanceManagementWD_HC";
						}else if("YWLX_4".equals(number)){//保理
							tempTypeStr = "Eleasing_BizChage_AdvanceManagementBL_HC";
						}
					}
				}
    			String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(preVerifyRedCollectionSpecial.get(i).getId().toString(),tempTypeStr,ctx);
    			if (errorMsg.length() > 0) {
    				//2020-02-17 反写原始单据字段，提供错误信息提示
    				preVerifyInfo.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
        			//更新字段·分录
    				SelectorItemCollection sc2 = new SelectorItemCollection();
    				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    				//数据库更新
    				PreVerifyRedFactory.getLocalInstance(ctx).updatePartial(preVerifyInfo,sc2);
    				//执行失败，释放特殊标记
    				String updateSql = "update CT_BIL_PreVerifyRed set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+preVerifyInfo.getId().toString()+"'";
    	    		SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    				continue;
    			}else{
    				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
    				preVerifyInfo.setErrorMsg4Voucher("");
        			//更新字段·分录
    				SelectorItemCollection sc2 = new SelectorItemCollection();
    				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    				//数据库更新
    				PreVerifyRedFactory.getLocalInstance(ctx).updatePartial(preVerifyInfo,sc2);
    			}
    	}
	}
	
	/**
	 * 预收核销
	 */
	@Override
	protected void _GeneratePreVerifyVoucher(Context ctx) throws BOSException,EASBizException {
		//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_YSHX";
    	//预收核销单
    	PreVerifyCollection preVerifyCollection = PreVerifyFactory.getLocalInstance(ctx).getPreVerifyCollection("where id not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%预收核销%' and FSourceBillID is not null) and createTime >= '"+initDateByMonth()+"' and description is null");
    	//更新特殊标记
    	int collectionSize = 50;//长度控制
    	if(preVerifyCollection.size() <= collectionSize){
    		collectionSize = preVerifyCollection.size();
    	}
    	//遍历更新
    	int successNumber = 0;
    	for (int i = 0; i < collectionSize; i++) {
    		String updateSql = "update CT_BIL_PreVerify set FDescription = '"+specialFlag+"' where FID = '"+preVerifyCollection.get(i).getId().toString()+"'";
    		int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    		successNumber += executeSql;
    	}
    	logger.info("时间："+sdf.format(new Date())+"，预收核销事务更新特殊标记，共："+successNumber+"条记录！");
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//只查询当月前后一月的满足条件的数据-查询特殊标记数据
		PreVerifyCollection preVerifyCollectionSpecial = PreVerifyFactory.getLocalInstance(ctx).getPreVerifyCollection("where description = '"+specialFlag+"'");
    	for (int i = 0; i < preVerifyCollectionSpecial.size(); i++) {
	    		/*
				 * 保理、委贷、租赁区分
				 * @date 2019.11.07
				 * @author weishengli
				 */
				//业务类型判断·默认为租赁
				String tempTypeStr = "Eleasing_BizChage_AdvanceManagement";
				PreVerifyInfo preVerifyInfo = PreVerifyFactory.getLocalInstance(ctx).getPreVerifyInfo("select *,entrys.*,entrys.bizNumber.tenBizType.* where id = '"+preVerifyCollectionSpecial.get(i).getId().toString()+"'");
				PreVerifyEntryCollection entrys = preVerifyInfo.getEntrys();
				for (int j = 0; j < entrys.size(); j++) {
					TenantContractInfo bizNumber = entrys.get(j).getBizNumber();
					if(bizNumber != null){
						String number = bizNumber.getTenBizType().getNumber();
						if("YWLX_3".equals(number)){//委贷
							tempTypeStr = "Eleasing_BizChage_AdvanceManagementWD";
						}else if("YWLX_4".equals(number)){//保理
							tempTypeStr = "Eleasing_BizChage_AdvanceManagementBL";
						}
					}
				}
				//不同的模板处理
    			String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(preVerifyCollectionSpecial.get(i).getId().toString(),tempTypeStr,ctx);
    			if (errorMsg.length() > 0) {
    				//2020-02-17 反写原始单据字段，提供错误信息提示
    				preVerifyInfo.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
        			//更新字段·分录
    				SelectorItemCollection sc2 = new SelectorItemCollection();
    				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    				//数据库更新
    				PreVerifyFactory.getLocalInstance(ctx).updatePartial(preVerifyInfo,sc2);
    				//执行失败，释放特殊标记
    				String updateSql = "update CT_BIL_PreVerify set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+preVerifyInfo.getId().toString()+"'";
    	    		SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    				continue;
    			}else{
    				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
    				preVerifyInfo.setErrorMsg4Voucher("");
        			//更新字段·分录
    				SelectorItemCollection sc2 = new SelectorItemCollection();
    				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    				//数据库更新
    				PreVerifyFactory.getLocalInstance(ctx).updatePartial(preVerifyInfo,sc2);
    			}
    	}
	}
	
	/**
	 * 收款核销红冲
	 */
	@Override
	protected void _GenerateRevVerifyRedVoucher(Context ctx)throws BOSException, EASBizException {
		//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_SKHXHC";
    	//收款核销红冲单
    	RevVerifyRedCollection revVerifyRedCollection = RevVerifyRedFactory.getLocalInstance(ctx).getRevVerifyRedCollection("where id not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%项目收款%红冲%'  and FSourceBillID is not null) and createTime >= '"+initDateByMonth()+"' and description is null");
    	//更新特殊标记
    	int collectionSize = 50;//长度控制
    	if(revVerifyRedCollection.size() <= collectionSize){
    		collectionSize = revVerifyRedCollection.size();
    	}
    	//遍历更新
    	int successNumber = 0;
    	for (int i = 0; i < collectionSize; i++) {
    		String updateSql = "update CT_BIL_RevVerifyRed set FDescription = '"+specialFlag+"' where FID = '"+revVerifyRedCollection.get(i).getId().toString()+"'";
    		int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    		successNumber += executeSql;
    	}
    	logger.info("时间："+sdf.format(new Date())+"，收款核销红冲事务更新特殊标记，共："+successNumber+"条记录！");
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//只查询当月前后一月的满足条件的数据-查询特殊标记数据
		RevVerifyRedCollection revVerifyRedCollectionSpecial = RevVerifyRedFactory.getLocalInstance(ctx).getRevVerifyRedCollection("where description = '"+specialFlag+"'");
    	for (int i = 0; i < revVerifyRedCollectionSpecial.size(); i++) {
    		/*
			 * 保理、委贷、租赁区分
			 * @date 2019.11.07
			 * @author weishengli
			 */
			//业务类型判断·默认为租赁
			String tempTypeStr = "XMSK_HC";
			RevVerifyRedInfo info = RevVerifyRedFactory.getLocalInstance(ctx).getRevVerifyRedInfo("select *,entrys.*,entrys.bizNumber.tenBizType.* where id = '"+revVerifyRedCollectionSpecial.get(i).getId().toString()+"'");
			RevVerifyRedEntryCollection entrys = info.getEntrys();
			for (int j = 0; j < entrys.size(); j++) {
				TenantContractInfo bizNumber = entrys.get(j).getBizNumber();
				if(bizNumber != null){
					String number = bizNumber.getTenBizType().getNumber();
					if("YWLX_3".equals(number)){//委贷
						tempTypeStr = "Eleasing_BizChage_ReceiptManagementWD_HC";
					}else if("YWLX_4".equals(number)){//保理
						tempTypeStr = "Eleasing_BizChage_ReceiptManagementBl_HC";
					}
				}
			}
			//不同的模板处理
    			String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(revVerifyRedCollectionSpecial.get(i).getId().toString(),tempTypeStr,ctx);
    			if (errorMsg.length() > 0) {
    				//2020-02-17 反写原始单据字段，提供错误信息提示
    				info.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
        			//更新字段·分录
    				SelectorItemCollection sc2 = new SelectorItemCollection();
    				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    				//数据库更新
    				RevVerifyRedFactory.getLocalInstance(ctx).updatePartial(info,sc2);
    				//执行失败，释放特殊标记
    				String updateSql = "update CT_BIL_RevVerifyRed set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+info.getId().toString()+"'";
    	    		SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    				continue;
    			}else{
    				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
    				info.setErrorMsg4Voucher("");
        			//更新字段·分录
    				SelectorItemCollection sc2 = new SelectorItemCollection();
    				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    				//数据库更新
    				RevVerifyRedFactory.getLocalInstance(ctx).updatePartial(info,sc2);
    			}
    	}
	}
	
	/**
	 * 收款核销
	 */
	@Override
	protected void _GenerateRevVerifyVoucher(Context ctx) throws BOSException,EASBizException {
		//时间转换对象
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	/*
    	 * 特殊标记2020-03-01
    	 */
    	//特殊标记-当前时间段毫秒值+事务类型（中文大写缩写）
    	String specialFlag = String.valueOf(System.currentTimeMillis())+"_SKHX";
    	//收款核销单
    	List<String> revVerifyIdList = new ArrayList<String>();
    	String searchSql = 
    		" select fid from CT_BIL_RevVerify " +
    		" where cfreceiptamount = cfsumclaimamount " +
			" and fcreateTime >= '"+initDateByMonth()+"' " +
			" and fid not in (select FSourceBillID from CT_BUS_ActProVoucher where CFEvent like '%项目收款%'  and FSourceBillID is not null ) ";
    	IRowSet rowSet = DbUtil.executeQuery(ctx, searchSql);
    	try {
    		while(rowSet.next()) {
        		String fid = rowSet.getString("fid");
        		revVerifyIdList.add(fid);
        	}
    	} catch (Exception ex) {
    		throw new BOSException(ex);
    	}
    	int collectionSize = FactoringUtil.generateRevVerifyVoucherSize(ctx);
    	//更新特殊标记
    	if(revVerifyIdList.size() <= collectionSize){
    		collectionSize = revVerifyIdList.size();
    	}
    	//遍历更新
    	int successNumber = 0;
    	for (int i = 0; i < collectionSize; i++) {
    		String updateSql = "update CT_BIL_RevVerify set FDescription = '"+specialFlag+"' where FID = '"+revVerifyIdList.get(i)+"'";
    		int executeSql = SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    		successNumber += executeSql;
    	}
    	logger.info("时间："+sdf.format(new Date())+"，收款核销事务更新特殊标记，共："+successNumber+"条记录！");
    	/*---------------------------------------------------------分割线（2020-03-01）--------------------------------------------------------*/
    	//只查询当月前后一月的满足条件的数据-查询特殊标记数据
		RevVerifyCollection revVerifyCollectionSpecial = RevVerifyFactory.getLocalInstance(ctx).getRevVerifyCollection("where description = '"+specialFlag+"'");
    	for (int i = 0; i < revVerifyCollectionSpecial.size(); i++) {
	    		/*
				 * 保理、委贷、租赁区分
				 * @date 2019.11.07
				 * @author weishengli
				 */
				//业务类型判断·默认为租赁
				String tempTypeStr = "Eleasing_BizChage_ReceiptManagement";
				RevVerifyInfo info = RevVerifyFactory.getLocalInstance(ctx).getRevVerifyInfo("select *,entrys.*,entrys.bizNumber.tenBizType.* where id = '"+revVerifyCollectionSpecial.get(i).getId().toString()+"'");
				RevVerifyEntryCollection entrys = info.getEntrys();
				for (int j = 0; j < entrys.size(); j++) {
					TenantContractInfo bizNumber = entrys.get(j).getBizNumber();
					if(bizNumber != null){
						String number = bizNumber.getTenBizType().getNumber();
						if("YWLX_3".equals(number)){//委贷
							tempTypeStr = "Eleasing_BizChage_ReceiptManagementWD";
						}else if("YWLX_4".equals(number)){//保理
							tempTypeStr = "Eleasing_BizChage_ReceiptManagementBl";
						}
					}
				}
				//不同的模板处理
    			String errorMsg = new GenerateVoucherTempUtil().generateVoucherTemp(revVerifyCollectionSpecial.get(i).getId().toString(),tempTypeStr,ctx);
    			if (errorMsg.length() > 0) {
    				//2020-02-17 反写原始单据字段，提供错误信息提示
    				info.setErrorMsg4Voucher(formatErrorMsg(errorMsg));
        			//更新字段·分录
    				SelectorItemCollection sc2 = new SelectorItemCollection();
    				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    				//数据库更新
    				RevVerifyFactory.getLocalInstance(ctx).updatePartial(info,sc2);
    				//执行失败，释放特殊标记
    				String updateSql = "update CT_BIL_RevVerify set FDescription = '"+NO_NEED_EXEC+"' where FID = '"+info.getId().toString()+"'";
    	    		SqlFacadeFactory.getLocalInstance(ctx).executeSql(updateSql);
    				continue;
    			}else{
    				//2020-03-02 反写原始单据字段，生成成功的时候取消错误信息提示
    				info.setErrorMsg4Voucher("");
        			//更新字段·分录
    				SelectorItemCollection sc2 = new SelectorItemCollection();
    				sc2.add(new SelectorItemInfo("errorMsg4Voucher"));
    				//数据库更新
    				RevVerifyFactory.getLocalInstance(ctx).updatePartial(info,sc2);
    			}
    	}
		
	}
   
	 /**
     * 格式化错误提示信息
     * @author weishengli
     * @param errorMsg
     * @date 2020.04.07
     */
    private String formatErrorMsg(String errorMsg) {
    	String resErrorMsg = "";
    	if(errorMsg.contains("借贷方金额不平") || errorMsg.contains("映射模板")){
    		resErrorMsg = "银行流水未核销完或未配置预制证模板";
    	}else if(errorMsg.contains("取值中对应银行账户ID不存在")){
    		resErrorMsg = "未维护银行科目对照";
    	}else{
    		resErrorMsg = "其他";
    	}
    	return resErrorMsg;
    }
	
	/**
	 * 获得上月月1号零时零分零秒
	 * @return
	 */
	public  String initDateByMonth(){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.add(Calendar.MONTH, -1);
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		return sdf.format(calendar.getTime());
	}
}