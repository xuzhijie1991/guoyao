package com.kingdee.eas.custom.gl.cf.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.reportone.kdrs.biz.BosBizContext;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.ExpenseKindEnum;
import com.kingdee.eas.custom.gl.cf.PaymentFINFactory;
import com.kingdee.eas.custom.gl.cf.PaymentFINInfo;
import com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper;
import com.kingdee.util.NumericExceptionSubItem;

public class PaymentFINFacadeHelper extends FacadeBaseHelper{
	public void paymentFINFacade(Context ctx) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		generateVoucherTemp(ctx);
	}
	@Override
	public BOSObjectType getBosType() {
		// TODO Auto-generated method stub
		return new PaymentFINInfo().getBOSType();
	}
	@Override
	public String getSuffix() {
		// TODO Auto-generated method stub
		return "费用付款_财务";
	}
	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "T_CF_PaymentFIN";
	}
	public String getDefaultTemplateNum(Context ctx, String billId) throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		String oql = "select expenseKind where id = '" + billId + "'";
		PaymentFINInfo billInfo = PaymentFINFactory.getLocalInstance(ctx).getPaymentFINCollection(oql).get(0);
		ExpenseKindEnum expenseKind = billInfo.getExpenseKind();
		if (expenseKind == null) {
			throw new EASBizException(new NumericExceptionSubItem("",  "费用种类为空！"));
		}
		if (expenseKind.equals(ExpenseKindEnum.ONE)) {
			return "paymentFIN_One";
		} else if (expenseKind.equals(ExpenseKindEnum.SHARE)) {
			return "paymentFIN_Share";
		} else {
			throw new EASBizException(new NumericExceptionSubItem("",  "根据费用种类信息未匹配到对应的预制证模板编码！"));
		}
	}
}
