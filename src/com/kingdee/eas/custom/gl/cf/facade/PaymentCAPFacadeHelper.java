package com.kingdee.eas.custom.gl.cf.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.ExpenseKindEnum;
import com.kingdee.eas.custom.gl.cf.PaymentCAPFactory;
import com.kingdee.eas.custom.gl.cf.PaymentCAPInfo;
import com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper;
import com.kingdee.util.NumericExceptionSubItem;

public class PaymentCAPFacadeHelper extends FacadeBaseHelper{
	public void paymentCAPFacade(Context ctx) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		generateVoucherTemp(ctx);
	}
	@Override
	public BOSObjectType getBosType() {
		// TODO Auto-generated method stub
		return new PaymentCAPInfo().getBOSType();
	}
	@Override
	public String getSuffix() {
		// TODO Auto-generated method stub
		return "费用付款_资金";
	}
	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "T_CF_PaymentCAP";
	}
	public String getDefaultTemplateNum(Context ctx, String billId) throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		String oql = "select expenseKind where id = '" + billId + "'";
		PaymentCAPInfo billInfo = PaymentCAPFactory.getLocalInstance(ctx).getPaymentCAPCollection(oql).get(0);
		ExpenseKindEnum expenseKind = billInfo.getExpenseKind();
		if (expenseKind == null) {
			throw new EASBizException(new NumericExceptionSubItem("",  "费用种类为空！"));
		}
		if (expenseKind.equals(ExpenseKindEnum.ONE)) {
			return "paymentCAP_One";
		} else if (expenseKind.equals(ExpenseKindEnum.SHARE)) {
			return "paymentCAP_Share";
		} else {
			throw new EASBizException(new NumericExceptionSubItem("",  "根据费用种类信息未匹配到对应的预制证模板编码！"));
		}
	}
}
