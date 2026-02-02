package com.kingdee.eas.custom.gl.cf.utils;

import java.util.Calendar;
import java.util.Date;

import net.sf.json.util.JSONUtils;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.permission.IPermission;
import com.kingdee.eas.base.permission.PermissionFactory;
import com.kingdee.eas.base.permission.UserFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.businessbills.ActProVoucherCollection;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.IActProVoucher;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.cf.DataSouceEnum;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindFactory;
import com.kingdee.eas.custom.gl.cf.basedata.LoanKindInfo;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.util.enums.EnumUtils;
import com.kingdee.util.enums.StringEnum;

public class CFBillCommonUtil {

	private final String EVENT_TYPE = "资财一体化手动操作";
	private final String EVENT_NAME_ADDNEW = "新增";
	private final String EVENT_NAME_EDIT = "修改";
	private final String EVENT_NAME_DEL = "删除";

	public void beforeDelete(Context ctx, IObjectPK pk) throws BOSException,
			EASBizException {
		// TODO Auto-generated method stub
		checkDataSource(ctx, pk);
		// 校验是否已生成预制证
		IActProVoucher iVoucher = ActProVoucherFactory.getLocalInstance(ctx);
		String oql = "where sourceBillId = '" + pk.toString() + "'";
		ActProVoucherCollection voucherCollection = iVoucher
				.getActProVoucherCollection(oql);
		if (voucherCollection != null && voucherCollection.size() > 0) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"该单据已生成预制证！"));
		}
	}

	private void checkDataSource(Context ctx, IObjectPK pk)
			throws EASBizException {
		if (pk == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "主键为空！"));
		}
		String billId = pk.toString();
		IObjectValue billInfo = getBillInfoByID(ctx, billId,
				"number, dataSouce");
		if (billInfo == null) {
			throw new EASBizException(new NumericExceptionSubItem("", "根据主键"
					+ billId + "未查询到对应的单据信息！"));
		}
		String dataSourceStr = billInfo.getString("dataSouce");
		String billNum = billInfo.getString("number");
		if (StringUtils.isEmpty(dataSourceStr)) {
			throw new EASBizException(new NumericExceptionSubItem("", "单据编号"
					+ billNum + "查询到的单据信息中的数据来源字段值为空！"));
		}
		StringEnum dataSource = EnumUtils.getEnumByValue(DataSouceEnum.class,
				dataSourceStr);

		if (dataSource == null) {
			throw new EASBizException(
					new NumericExceptionSubItem("", "单据编号" + billNum
							+ "查询到的单据信息中的数据来源字段值" + dataSourceStr + "转换枚举异常！"));
		}
		if (dataSource.equals(DataSouceEnum.INTERFACE)) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"不允许操作外部接口的数据！"));
		}
	}

	public IObjectValue getBillInfoByID(Context ctx, String billId,
			String selector) throws EASBizException {
		BOSObjectType bosType = BOSUuid.read(billId).getType();
		IObjectCollection col = null;
		try {
			col = DynamicObjectFactory.getLocalInstance(ctx)
					.getCollection(
							bosType,
							"select " + selector + " \n" + "where id ='"
									+ billId + "'");
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (col == null || col.size() == 0) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"未查询到对应的单据信息！"));
		}
		IObjectValue objectValue = col.getObject(0);
		if (objectValue == null) {
			throw new EASBizException(new NumericExceptionSubItem("",
					"未查询到对应的单据信息！"));
		}
		return objectValue;
	}

	public void beforeAddNew4Num(Context ctx, IObjectValue model, int ws)
			throws EASBizException, BOSException {
		String num = CommonUtilFacadeFactory.getLocalInstance(ctx)
				.getCustomNum(model, ws);
		model.put("number", num);
	}

	public void beforeAddNew4Bill(Context ctx, IObjectValue model, int ws)
			throws EASBizException, BOSException {
		beforeAddNew4Num(ctx, model, ws);
		model.put("creator", UserFactory.getLocalInstance(ctx).getUserByID(
				ctx.getCaller()));
		model.put("createTime", new Date());
	}

	public void beforeAddNew4CF(Context ctx, IObjectValue model)
			throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		Object object = model.get("id");
		if (object == null) {
			// 手动新增
			model.put("dataSouce", DataSouceEnum.MANUAL_VALUE);
			model.put("sourceBillId", null);
		}
		beforeAddNew4Bill(ctx, model, 6);
		model.put("description", null);
	}

	public void beforeAddNew4LoanKind(Context ctx, IObjectValue model)
			throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		Object object = model.get("loanKind");
		if (object != null) {
			String loanKindStr = object.toString();
			LoanKindInfo loanKindInfo = LoanKindFactory
					.getLocalInstance(ctx)
					.getLoanKindCollection("where name = '" + loanKindStr + "'")
					.get(0);
			if (loanKindInfo == null) {
				throw new EASBizException(new NumericExceptionSubItem("",
						"未匹配到" + loanKindStr + "的借款/授信品种，请核对准确的品种编码或联系管理员维护"));
			}
		}
	}

	public void afterSave4Log(Context ctx, IObjectValue model, String billType, boolean isSave)
			throws BOSException {
		// TODO Auto-generated method stub
		String eventName = this.EVENT_NAME_ADDNEW;
		if (!isSave) {
			// 手动新增
			eventName = this.EVENT_NAME_EDIT;
		}
		String number = model.get("number").toString();
		addLog4Cal(ctx, number, eventName + billType);
	}
	
	public void afterDel4Log(Context ctx, IObjectPK pk, String billType) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		IObjectValue objectValue = getBillInfoByID(ctx, pk.toString(), "number");
		addLog4Cal(ctx, objectValue.getString("number"), this.EVENT_NAME_DEL + billType);
	}

	private void addLog4Cal(Context ctx, String billNum, String eventName) throws BOSException {
		CommonUtilFacadeFactory.getLocalInstance(ctx).addLog(this.EVENT_TYPE,
				null, billNum, null, true, eventName);
	}

	public static String getMsgRecviverID(Context ctx){
		try{
			 return UserFactory.getLocalInstance(ctx).getUserInfo("where number = 'user'").getId().toString();
			}catch(Exception e){
				return null;
			}
	}
	
	public static void checkPerimission(){
		try {
			IPermission iPermission = PermissionFactory.getRemoteInstance();			
			IObjectPK userPk = new ObjectUuidPK(SysContext.getSysContext().getCurrentUserInfo().getId());
			IObjectPK orgPk = new ObjectUuidPK(SysContext.getSysContext().getCurrentOrgUnit().getId());	
			boolean isHavePermiss = iPermission.hasFunctionPermission(userPk, orgPk, "common_genProVoucher");
			if (!isHavePermiss) {
				MsgBox.showError("您无权限执行该操作，请联系管理员分权权限");
			}
		} catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			MsgBox.showError("权限校验异常，联系管理员！" + e.getMessage());
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			MsgBox.showError("权限校验异常，联系管理员！" + e.getMessage());
		}
		
	}
	
	public static Date getMonthLastDay(Date date){
		Calendar c = Calendar.getInstance();
		c.setTime(date);
		c.set(Calendar.DAY_OF_MONTH, c.getActualMaximum(Calendar.DAY_OF_MONTH));
		return c.getTime();
	}
}
