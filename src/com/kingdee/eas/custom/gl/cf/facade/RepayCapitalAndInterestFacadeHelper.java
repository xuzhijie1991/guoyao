package com.kingdee.eas.custom.gl.cf.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.PayTypeEnum;
import com.kingdee.eas.custom.gl.cf.RepayCapitalAndInterestFactory;
import com.kingdee.eas.custom.gl.cf.RepayCapitalAndInterestInfo;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper;
import com.kingdee.util.NumericExceptionSubItem;

public class RepayCapitalAndInterestFacadeHelper extends FacadeBaseHelper {
	public void repayCapitalAndInterestFacade(Context ctx)
			throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		generateVoucherTemp(ctx);
	}

	@Override
	public BOSObjectType getBosType() {
		// TODO Auto-generated method stub
		return new RepayCapitalAndInterestInfo().getBOSType();
	}

	@Override
	public String getSuffix() {
		// TODO Auto-generated method stub
		return "还本付息";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "T_CF_RepayCapitalAndInterest";
	}

	public String getDefaultTemplateNum(Context ctx, String billId)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		String oql = "select isRedFlush, payType where id = '" + billId + "'";
		RepayCapitalAndInterestInfo billInfo = RepayCapitalAndInterestFactory
				.getLocalInstance(ctx)
				.getRepayCapitalAndInterestCollection(oql).get(0);
		YesOrNoEnum isRedFlush = billInfo.getIsRedFlush();
		PayTypeEnum payType = billInfo.getPayType();
		if (payType == null) {
			throw new EASBizException(new NumericExceptionSubItem("",  "付款类型为空！"));
		}
		if (isRedFlush == null) {
			throw new EASBizException(new NumericExceptionSubItem("",  "是否红冲为空！"));
		}
		if (payType.equals(PayTypeEnum.PAYCAP)) {
			//还本
			if (isRedFlush.equals(YesOrNoEnum.YES)) {
				//还本红冲
				return "repayCapital_RF";
			} else if (isRedFlush.equals(YesOrNoEnum.NO)) {
				return "repayCapital";
			} else {
				throw new EASBizException(new NumericExceptionSubItem("",  "根据是否红冲未匹配到对应的预制证模板编码！"));
			}
		} else if (payType.equals(PayTypeEnum.PAYINT)) {
			//付息
			if (isRedFlush.equals(YesOrNoEnum.YES)) {
				//付息红冲
				return "repayInterest_RF";
			} else if (isRedFlush.equals(YesOrNoEnum.NO)) {
				return "repayInterest";
			} else {
				throw new EASBizException(new NumericExceptionSubItem("",  "根据是否红冲未匹配到对应的预制证模板编码！"));
			}
		} else {
			throw new EASBizException(new NumericExceptionSubItem("",  "根据付款类型未匹配到对应的预制证模板编码！"));
		}
	}
}
