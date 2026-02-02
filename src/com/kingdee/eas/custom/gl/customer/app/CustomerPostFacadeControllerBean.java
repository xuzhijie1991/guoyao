package com.kingdee.eas.custom.gl.customer.app;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import net.sf.json.JSONObject;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.base.commonquery.BooleanEnum;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.cssp.CustomerCollection;
import com.kingdee.eas.basedata.master.cssp.CustomerFactory;
import com.kingdee.eas.basedata.master.cssp.CustomerInfo;
import com.kingdee.eas.basedata.master.cssp.ICustomer;
import com.kingdee.eas.basedata.master.cssp.ISupplier;
import com.kingdee.eas.basedata.master.cssp.SupplierCollection;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.customer.CustomerLogFactory;
import com.kingdee.eas.custom.gl.customer.CustomerLogInfo;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeFactory;
import com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo;
import com.kingdee.eas.custom.gl.customer.CustomerPostFacadeFactory;
import com.kingdee.eas.custom.gl.customer.ICustomerLog;
import com.kingdee.eas.custom.gl.customer.ICustomerNameChange;
import com.kingdee.eas.custom.gl.customer.ICustomerPostFacade;
import com.kingdee.eas.custom.gl.customer.SucceedEnum;
import com.kingdee.eas.custom.gl.customer.client.CustomerImpInfo;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.NumericExceptionSubItem;

public class CustomerPostFacadeControllerBean extends AbstractCustomerPostFacadeControllerBean
{
	private static Logger logger =
		Logger.getLogger("com.kingdee.eas.custom.gl.customer.app.CustomerPostFacadeControllerBean");


	@Override
	protected String _customerChange(Context ctx, String csm)
	throws BOSException, EASBizException {

		String msg = null;
		String billNumber="CN"+new Date().getTime();
		ICustomerPostFacade ipostFacade = CustomerPostFacadeFactory.getLocalInstance(ctx);
		try {
			ipostFacade.customerChangeEas(billNumber,csm);
		} catch (Exception e) {
			e.printStackTrace();
			msg = e.getMessage();
		}

		boolean isSucceed = true;
		if(null!=msg){
			isSucceed =false;
		}
		ipostFacade.addLog(billNumber,csm,resultMsg(isSucceed,msg),isSucceed);
		return resultMsg(isSucceed,msg);

	}


	@Override
	protected void _customerChangeEas(Context ctx, String billNumber,String csm)
	throws BOSException, EASBizException {
		//		  UserInfo info = new UserInfo();
		//		  info.setId(BOSUuid.read("/7eSX7j8QjqH1hmOo0D0URO33n8="));
		//		  info.setDescription("测试数据回滚");
		//		  SelectorItemCollection itemCollection = new SelectorItemCollection();
		//		  itemCollection.add(new SelectorItemInfo("description"));
		//          UserFactory.getLocalInstance(ctx).updatePartial(info, itemCollection);
		//          if(true){
		//        	  throw new EASBizException(new NumericExceptionSubItem("","处理数据发生异常！")); 
		//          }

		CustomerImpInfo cusInfo =  null;
		try {
			JSONObject fromObject = JSONObject.fromObject(csm);
			cusInfo= (CustomerImpInfo)JSONObject.toBean(fromObject,CustomerImpInfo.class);
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("","传入参数格式不正确，无法解析！"));
		}
		if(null == cusInfo){
			throw new EASBizException(new NumericExceptionSubItem("", "传入参数格式不正确，无法解析！"));
		}


		//数据格式检查
		CustomerNameChangeInfo  changeInfo = new CustomerNameChangeInfo();
		String msg = changeInfo.addCustomerImpInfo(cusInfo);
		if(null!=msg){
			throw new EASBizException(new NumericExceptionSubItem("", msg));
		}

		//客户变更信息绑定客户对象
		ICustomer icustomer = CustomerFactory.getLocalInstance(ctx);
		CustomerCollection customerCollection = icustomer.getCustomerCollection("select id,number,name where name='"+changeInfo.getOldName()+"'");
		if(customerCollection.size()==0){
			throw new EASBizException(new NumericExceptionSubItem("",  "客户名称（变更前）(oldName):"+changeInfo.getOldName()+",在EAS中无法匹配到客户信息！"));
		}
		if(customerCollection.size()>1){
			throw new EASBizException(new NumericExceptionSubItem("",  "客户名称（变更前）(oldName):"+changeInfo.getOldName()+",在EAS中匹配到多个客户信息！"));
		}
		CustomerInfo customerInfo = customerCollection.get(0);
		changeInfo.setCustomer(customerInfo);

		//客户变更信息绑定供应商
		ISupplier isupplier = SupplierFactory.getLocalInstance(ctx);
		SupplierCollection supplierCollection = isupplier.getSupplierCollection("select id ,name,number where name='"+changeInfo.getOldName()+"'");
		if(supplierCollection.size()==0){
			throw new EASBizException(new NumericExceptionSubItem("",  "客户名称（变更前）(oldName):"+changeInfo.getOldName()+",在EAS中无法匹配到供应商信息！"));
		}
		if(supplierCollection.size()>1){
			throw new EASBizException(new NumericExceptionSubItem("",  "客户名称（变更前）(oldName):"+changeInfo.getOldName()+",在EAS中匹配到多个供应商信息！"));
		}
		changeInfo.setSupplier(supplierCollection.get(0));


		//客户名称变更
		if(changeInfo.isChangeName()){
			String returnMsg = changeCustomerName(ctx,changeInfo);
			if(null!=returnMsg){
				throw new EASBizException(new NumericExceptionSubItem("", returnMsg));
			}
		}
		//客户开票信息变更
		if(cusInfo.isInvoice()){
			String returnMsg = changeChangeInvoice(ctx,changeInfo);
			if(null!=returnMsg){
				throw new EASBizException(new NumericExceptionSubItem("", returnMsg));
			}
		}

		ICustomerNameChange inameChange = CustomerNameChangeFactory.getLocalInstance(ctx);
		changeInfo.setNumber(billNumber);
		inameChange.addnew(changeInfo);


	}



	/**
	 * 发票信息变更
	 * @param ctx
	 * @param changeInfo
	 * @return
	 */
	private  String changeChangeInvoice(Context ctx,CustomerNameChangeInfo  changeInfo){
		try {
			String updateSql="/*dialect*/UPDATE CT_BUS_TenantContract \n" +
			"SET cfinvType = ?,\n" +
			"cfisElectronicInvoice = ?,\n" +
			"cftaxerTyper = ?,\n" +
			"cftaxCoding = ?,\n" +
			"cftelephone = ?,\n" +
			"cfcardBank = ?,\n" +
			"cfopenBank = ?,\n" +
			"cfaddress = ? \n" +
			"WHERE CFTenantID = ?";;
			Object[] params =new Object[9];
			params[0]=changeInfo.getInvType().getValue();//发票类型
			if(changeInfo.isExtendedPropertiesEmpty()){//是否电子发票（变更后）
				params[1]=1;
			}else{
				params[1]=0;
			}
			params[2]=changeInfo.getTaxerTyper().getValue();//纳税人类别（变更后）
			params[3]=changeInfo.getTaxCoding();//纳税人识别号（变更后）
			params[4]=changeInfo.getTelephone();//开票电话（变更后）
			params[5]=changeInfo.getCardBank();//开户账号（变更后）
			params[6]=changeInfo.getOpenBank();//开户银行（变更后）
			params[7]=changeInfo.getAddress();//开票地址（变更后）
			params[8]=changeInfo.getCustomer().getId().toString();
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "客户名开票信息变更失败："+e.getMessage();
		}
		return null;
	}

	/**
	 *  客户名称变更
	 * @param changeInfo
	 * @return
	 */
	private String changeCustomerName(Context ctx,CustomerNameChangeInfo  changeInfo){
		//修改客户名称
		SelectorItemCollection itemCollection = new SelectorItemCollection();
		itemCollection.add(new SelectorItemInfo("name"));

		//1.修改客户名称
		CustomerInfo customerInfo =  null;
		try {
			ICustomer icustomer = CustomerFactory.getLocalInstance(ctx);
			customerInfo = changeInfo.getCustomer();
			customerInfo.setName(changeInfo.getNewName());
			icustomer.updatePartial(customerInfo, itemCollection);
		} catch (Exception e) {
			return "客户名称变更失败："+e.getMessage();
		} 

		//2.修改租赁合同中的 承租人名称（文本字段）
		try {
			String updateSql="update CT_BUS_TenantContract    SET CFTenantStr =? WHERE CFTenantID=? ";
			Object[] params =new Object[]{changeInfo.getNewName(),customerInfo.getId().toString()};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e1) {
			return "变更合同承租人字段失败："+e1.getMessage();
		}

		//2.修改供应商名称
		try {
			ISupplier isupplier = SupplierFactory.getLocalInstance(ctx);
			SupplierInfo supplierInfo = changeInfo.getSupplier();
			supplierInfo.setName(changeInfo.getNewName());
			isupplier.updatePartial(supplierInfo, itemCollection);
		} catch (Exception e) {

		}


		//内部税金及附加
		try {
			String  updateSql="UPDATE CT_MID_TaxesAndSurchargesReportTableData  SET TENANT_NAME =? WHERE TENANTID=?";
			Object[] params =new Object[]{changeInfo.getNewName(),customerInfo.getId().toString()};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "内部税金及附加承租人变更失败："+e.getMessage();
		}


		//内部资金成本
		try {
			String  updateSql="UPDATE CT_MID_CapitalCostReportTableData  SET TENANT_NAME =? WHERE TENANTID=?";
			Object[] params =new Object[]{changeInfo.getNewName(),customerInfo.getId().toString()};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "内部资金成本承租人变更失败："+e.getMessage();
		}

		//当月资金占用（内部考核）
		try {
			String  updateSql="UPDATE CT_MID_CapitalOccReportTableData  SET TENANT_NAME =? WHERE TENANTID=?";
			Object[] params =new Object[]{changeInfo.getNewName(),customerInfo.getId().toString()};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "当月资金占用（内部考核）承租人变更失败："+e.getMessage();
		}


		//发票信息
		try {
			String updateSql="UPDATE T_mid_invoiceInfo \n" +
			"SET TENANTNAME = ? \n" +
			"WHERE\n" +
			"	fid IN (\n" +
			"	SELECT\n" +
			"		a.fid \n" +
			"	FROM\n" +
			"		T_mid_invoiceInfo A\n" +
			"		INNER JOIN CT_BUS_TenantContractEntry B ON B.FID = A.appid\n" +
			"		INNER JOIN CT_BUS_TenantContract C ON C.FID = B.FParentID\n" +
			"		INNER JOIN T_BD_Customer D ON D.FID = C.CFTenantID \n" +
			"	WHERE\n" +
			"		d.fid = ? \n" +
			"	GROUP BY\n" +
			"	a.fid \n" +
			"	)";
			Object[] params =new Object[]{changeInfo.getNewName(),customerInfo.getId().toString()};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "发票信息表承租人变更失败："+e.getMessage();
		}
		

//		//开票信息，更新开票名称
//		try {
//			String updateSql="update T_IM_MakeInvoice \n" +
//			"set FReceiveCompany = ? \n" +
//			"where FCurrAcctCustomerID = ? \n";
//			Object[] params =new Object[]{changeInfo.getNewName(),customerInfo.getId().toString()};
//			DbUtil.execute(ctx, updateSql, params);
//		} catch (Exception e) {
//			return "开票信息表开票名称变更失败："+e.getMessage();
//		}
//		
//		//收据打印单，更新承租人（新）
//		try {
//			String updateSql="update T_BUS_ReceiptPrintingBill \n" +
//			"set CFTenantStr = ? \n" +
//			"where FLesseeID = ? \n";
//			Object[] params =new Object[]{changeInfo.getNewName(),customerInfo.getId().toString()};
//			DbUtil.execute(ctx, updateSql, params);
//		} catch (Exception e) {
//			return "收据打印单表承租人（新）变更失败："+e.getMessage();
//		}


		try {
			String updateSql="/*dialect*/UPDATE CT_BUS_TenantContract \n" +
			"SET CFSuppliers = REPLACE ( CFSuppliers, ?, ? ) \n" +
			"WHERE\n" +
			"	fid IN (\n" +
			"	SELECT\n" +
			"		a.fid \n" +
			"	FROM\n" +
			"		CT_BUS_TenantContract a\n" +
			"		INNER JOIN CT_BUS_TenantContractAssEntry b ON a.fid = b.FParentID\n" +
			"		INNER JOIN CT_BAS_CostType c ON c.fid = b.CFCostTypeID \n" +
			"	WHERE\n" +
			"		b.CFRevObjectID = ? \n" +
			"		AND c.fname_l2 = '设备款' \n" +
			"	GROUP BY\n" +
			"	a.fid \n" +
			"	)";
			Object[] params =new Object[]{changeInfo.getOldName(),changeInfo.getNewName(),changeInfo.getSupplier().getId().toString()};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "合同供应商变更失败："+e.getMessage();
		}

		
//		String queryCompany = "/*dialect*/select FID from T_ORG_Company";
//		try {
//			IRowSet rowSet = DbUtil.executeQuery(ctx, queryCompany);
//			while(rowSet.next()) {
//				String companyId = rowSet.getString("FID");
//				updateActProVoucher(ctx, companyId, changeInfo);
//			}
//		} catch (BOSException e1) {
//			// TODO Auto-generated catch block
//			return "预制凭证辅助核算项目明细变更失败："+e1.getMessage();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			return "预制凭证辅助核算项目明细变更失败："+e.getMessage();
//		}

		//预制凭证辅助核算项目明细1
		try {
			String updateSql = "UPDATE CT_BUS_ActProVoucherEntry \n" +
			"SET CFAsstActTypeName1 = ? \n" +
			"WHERE\n" +
			"	FID IN (\n" +
			"	SELECT\n" +
			"		A.FID \n" +
			"	FROM\n" +
			"		CT_BUS_ActProVoucherEntry A\n" +
			"		INNER JOIN T_BD_Supplier B ON A.CFAsstActTypeID1 = B.FID\n" +
			"		INNER JOIN CT_BUS_ActProVoucher C ON C.FID = A.FParentID \n" +
			"	WHERE\n" +
			"		B.FID = ? \n" +
			"	AND C.CFVoucherState = 2 \n" +
			"	)";
			Object[] params =new Object[]{changeInfo.getNewName(),changeInfo.getSupplier().getId().toString()};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "预制凭证辅助核算项目明细1变更失败："+e.getMessage();
		}
		//预制凭证辅助核算项目明细2
		try {
			String updateSql = "UPDATE CT_BUS_ActProVoucherEntry \n" +
			"SET CFAsstActTypeName2 = ? \n" +
			"WHERE\n" +
			"	FID IN (\n" +
			"	SELECT\n" +
			"		A.FID \n" +
			"	FROM\n" +
			"		CT_BUS_ActProVoucherEntry A\n" +
			"		INNER JOIN T_BD_Supplier B ON A.CFAsstActTypeID2 = B.FID\n" +
			"		INNER JOIN CT_BUS_ActProVoucher C ON C.FID = A.FParentID \n" +
			"	WHERE\n" +
			"		B.FID = ? \n" +
			"	AND C.CFVoucherState = 2 \n" +
			"	)";
			Object[] params =new Object[]{changeInfo.getNewName(),changeInfo.getSupplier().getId().toString()};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "预制凭证辅助核算项目明细2变更失败："+e.getMessage();
		}
		
		return null;
	}

	
	private String updateActProVoucher(Context ctx, String companyId, CustomerNameChangeInfo changeInfo){
		PeriodInfo curPeriod = null;
		try {
			curPeriod = GlUtils.getCurrentPeriod(ctx, companyId);
		} catch (EASBizException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (BOSException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		if (curPeriod == null) {return null;}
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
        String data1 = "", data2 = "", data3 = "";
		//			SystemStatusCtrolInfo sscInfo = SystemStatusCtrolFactory
		//					.getLocalInstance(arg0).getSystemStatusCtrolCollection(
		//							oql).get(0);
		//			PeriodInfo currentPeriod = sscInfo.getCurrentPeriod();
					Date beginDate = curPeriod.getBeginDate();
					data1 = dateFormat.format(beginDate) + "-01";
					data2 = dateFormat.format(beginDate) + "-31";
				        Calendar calendar = Calendar.getInstance(); //得到日历
				        calendar.setTime(beginDate);//把当前时间赋给日历
				        calendar.add(calendar.MONTH, -2); //设置为前2月，可根据需求进行修改
				        Date twoDate = calendar.getTime();//获取2个月前的时间
				        data3 = dateFormat.format(twoDate) + "-01";
		//预制凭证辅助核算项目明细1
		try {
			String updateSql = "/*dialect*/UPDATE CT_BUS_ActProVoucherEntry \n" +
			"SET CFAsstActTypeName1 = ? \n" +
			"WHERE\n" +
			"	FID IN (\n" +
			"	SELECT\n" +
			"		A.FID \n" +
			"	FROM\n" +
			"		CT_BUS_ActProVoucherEntry A\n" +
			"		INNER JOIN T_BD_Supplier B ON A.CFAsstActTypeID1 = B.FID\n" +
			"		INNER JOIN CT_BUS_ActProVoucher C ON C.FID = A.FParentID \n" +
			"	WHERE\n" +
			"		B.FID = ? \n" +
			" AND C.CFCOMPANYID = ? \n" +
			"	AND ( \n" +
			" (C.CFVoucherState = 2 and CONVERT(varchar(100), C.CFVoucherDate, 23) >= '" + data3 +"' and CONVERT(varchar(100), C.CFVoucherDate, 23) < '" + data1 +"') \n" +
			" OR \n" +
			"(CONVERT(varchar(100), C.CFVoucherDate, 23) >= '" + data1 +"' and CONVERT(varchar(100), C.CFVoucherDate, 23) <= '" + data2 +"') \n" +
			") \n" +
			"	)";
			Object[] params =new Object[]{changeInfo.getNewName(),changeInfo.getSupplier().getId().toString(),companyId};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "预制凭证辅助核算项目明细1变更失败："+e.getMessage();
		}
		//预制凭证辅助核算项目明细2
		try {
			String updateSql = "/*dialect*/UPDATE CT_BUS_ActProVoucherEntry \n" +
			"SET CFAsstActTypeName2 = ? \n" +
			"WHERE\n" +
			"	FID IN (\n" +
			"	SELECT\n" +
			"		A.FID \n" +
			"	FROM\n" +
			"		CT_BUS_ActProVoucherEntry A\n" +
			"		INNER JOIN T_BD_Supplier B ON A.CFAsstActTypeID2 = B.FID\n" +
			"		INNER JOIN CT_BUS_ActProVoucher C ON C.FID = A.FParentID \n" +
			"	WHERE\n" +
			"		B.FID = ? \n" +
			" AND C.CFCOMPANYID = ? \n" +
			"	AND ( \n" +
			" (C.CFVoucherState = 2 and CONVERT(varchar(100), C.CFVoucherDate, 23) >= '" + data3 +"' and CONVERT(varchar(100), C.CFVoucherDate, 23) < '" + data1 +"') \n" +
			" OR \n" +
			"(CONVERT(varchar(100), C.CFVoucherDate, 23) >= '" + data1 +"' and CONVERT(varchar(100), C.CFVoucherDate, 23) <= '" + data2 +"') \n" +
			") \n" +
			"	)";
			Object[] params =new Object[]{changeInfo.getNewName(),changeInfo.getSupplier().getId().toString(), companyId};
			DbUtil.execute(ctx, updateSql, params);
		} catch (Exception e) {
			return "预制凭证辅助核算项目明细2变更失败："+e.getMessage();
		}
		return null;
	}




	@Override
	protected void _addLog(Context ctx, String number, String requestMsg,
			String responseMsg, boolean isSucceed) throws BOSException {
		try {
			ICustomerLog icustomerLog = CustomerLogFactory.getLocalInstance(ctx);
			CustomerLogInfo logInfo = new CustomerLogInfo();
			logInfo.setRequestMsg(requestMsg);
			logInfo.setResponseMsg(responseMsg);
			logInfo.setName("客户变更接口");
			logInfo.setCallDate(new Date());
			logInfo.setNumber(number);
			if(isSucceed){
				logInfo.setState(SucceedEnum.SUCCEED);
			}else{
				logInfo.setState(SucceedEnum.FAIL);
			}
			icustomerLog.addnew(logInfo);
		} catch (EASBizException e) {
			e.printStackTrace();
		}
	}


	/**
	 *手动更新
	 */
	protected void _manual(Context ctx, IObjectValue billi)
	throws BOSException, EASBizException {
		CustomerNameChangeInfo changeInfo=(CustomerNameChangeInfo)billi;
		changeInfo=CustomerNameChangeFactory.getLocalInstance(ctx).getCustomerNameChangeInfo("select * ,supplier.id,supplier.name,supplier.number,customer.id,customer.number,customer.name where id='"+changeInfo.getId()+"'");		
		if(!changeInfo.getOldName().equals(changeInfo.getCustomer().getName())){
			throw new EASBizException(new NumericExceptionSubItem("", "数据发生变化，请保存数据重新执行跟新操作！"));
		}
		
		//客户名称变更
		if(changeInfo.isChangeName()){
			String returnMsg = changeCustomerName(ctx,changeInfo);
			if(null!=returnMsg){
				throw new EASBizException(new NumericExceptionSubItem("", returnMsg));
			}
		}
		//客户开票信息变更
		if(changeInfo.getInvoice().equals(BooleanEnum.TRUE)){
			String returnMsg = changeChangeInvoice(ctx,changeInfo);
			if(null!=returnMsg){
				throw new EASBizException(new NumericExceptionSubItem("", returnMsg));
			}
		}

	}



	private String resultMsg(Boolean isSucceed,String msg){
		if(isSucceed){
			return "{\"result\":\"1\",\"msg\":\"\"}";
		}else{
			return "{\"result\":\"-1\",\"msg\":\""+msg+"\"}";
		}
	}


}