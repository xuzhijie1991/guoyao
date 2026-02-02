package com.kingdee.eas.custom.gl.cf.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.SingleBankApplyFactory;
import com.kingdee.eas.custom.gl.cf.SingleBankApplyInfo;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper;
import com.kingdee.util.NumericExceptionSubItem;

public class SingleBankApplyFacadeHelper extends FacadeBaseHelper{
	
	
	public void singleBankApplyFacade(Context ctx) throws BOSException, EASBizException {
		generateVoucherTemp(ctx);
	}
	
	public String getDefaultTemplateNum(Context ctx, String billId) throws EASBizException, BOSException{

		String oql = "select isAccrue, loanKind where id = '" + billId +"'";
		SingleBankApplyInfo billInfo = SingleBankApplyFactory.getLocalInstance(ctx).getSingleBankApplyInfo(oql );
		//不同的模板处理
		YesOrNoEnum isAccrue = billInfo.getIsAccrue();
		if (isAccrue == null) {
			throw new EASBizException(new NumericExceptionSubItem("",  "是否计提为空！"));
		}
		String loanKind = billInfo.getLoanKind();
		//股东借款不需要生成计提凭证 20250701
		if (isAccrue.equals(YesOrNoEnum.YES) && !"股东借款".equals(loanKind)) {
			return "singleBankApply_JT";
		} else if (isAccrue.equals(YesOrNoEnum.NO)) {
			return "singleBankApply_TK";
		} else {
			throw new EASBizException(new NumericExceptionSubItem("",  "根据借款品种[" + loanKind + "]和计提[" + isAccrue + "]未匹配到对应的预制证模板编码！"));
		}
	}

	@Override
	public BOSObjectType getBosType() {
		// TODO Auto-generated method stub
		SingleBankApplyInfo billInfo = new SingleBankApplyInfo();
		return billInfo.getBOSType();
	}
	/**
	 * 单据的统一名称，跟预制证模板配置的视图插入语句中的MATTER字段保持一直
	 */
	@Override
	public String getSuffix() {
		// TODO Auto-generated method stub
		return "单体银行提款申请";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "T_CF_SingleBankApply";
	}
}
