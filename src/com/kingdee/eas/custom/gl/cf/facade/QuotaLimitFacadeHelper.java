package com.kingdee.eas.custom.gl.cf.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.QuotaLimitInfo;
import com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper;

public class QuotaLimitFacadeHelper extends FacadeBaseHelper{
	public void quotaLimitFacade(Context ctx) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		generateVoucherTemp(ctx, "loanKind = '股东借款'");
		generateVoucherTemp(ctx, "loanKind <> '股东借款'");
	}

	@Override
	public BOSObjectType getBosType() {
		// TODO Auto-generated method stub
		return new QuotaLimitInfo().getBOSType();
	}

	@Override
	public String getSuffix() {
		// TODO Auto-generated method stub
		return "扣额表";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "T_CF_QuotaLimit";
	}

	public String getDefaultTemplateNum(Context ctx, String billId) {
		// TODO Auto-generated method stub
		return "quotaLimit";
	}
}
