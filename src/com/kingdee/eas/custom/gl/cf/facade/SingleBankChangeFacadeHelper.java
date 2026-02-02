package com.kingdee.eas.custom.gl.cf.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.SingleBankApplyFactory;
import com.kingdee.eas.custom.gl.cf.SingleBankApplyInfo;
import com.kingdee.eas.custom.gl.cf.SingleBankChangeInfo;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper;
import com.kingdee.util.NumericExceptionSubItem;

public class SingleBankChangeFacadeHelper extends FacadeBaseHelper{
	
	
	public void singleBankChangeFacade(Context ctx) throws BOSException, EASBizException {
		generateVoucherTemp(ctx);
	}
	
	public String getDefaultTemplateNum(Context ctx, String billId) throws EASBizException, BOSException{
		return "singleBankChange";
	}

	@Override
	public BOSObjectType getBosType() {
		// TODO Auto-generated method stub
		SingleBankChangeInfo billInfo = new SingleBankChangeInfo();
		return billInfo.getBOSType();
	}
	/**
	 * 单据的统一名称，跟预制证模板配置的视图插入语句中的MATTER字段保持一直
	 */
	@Override
	public String getSuffix() {
		// TODO Auto-generated method stub
		return "单体银行提款变更";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "T_CF_SingleBankChange";
	}
}
