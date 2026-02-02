package com.kingdee.eas.custom.gl.cf.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.CostShareInfo;
import com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper;

public class CostShareFacadeHelper extends FacadeBaseHelper{

	public void costShareFacade(Context ctx) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		generateVoucherTemp(ctx);
	}

	@Override
	public BOSObjectType getBosType() {
		// TODO Auto-generated method stub
		return new CostShareInfo().getBOSType();
	}

	@Override
	public String getSuffix() {
		// TODO Auto-generated method stub
		return "∑—”√∑÷ÃØ";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "T_CF_CostShare";
	}

	public String getDefaultTemplateNum(Context ctx, String billId) {
		// TODO Auto-generated method stub
		return "costShare";
	}
}
