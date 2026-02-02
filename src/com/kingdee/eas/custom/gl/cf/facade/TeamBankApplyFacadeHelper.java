package com.kingdee.eas.custom.gl.cf.facade;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.SingleBankApplyFactory;
import com.kingdee.eas.custom.gl.cf.SingleBankApplyInfo;
import com.kingdee.eas.custom.gl.cf.TeamBankApply;
import com.kingdee.eas.custom.gl.cf.TeamBankApplyFactory;
import com.kingdee.eas.custom.gl.cf.TeamBankApplyInfo;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.custom.gl.cf.utils.FacadeBaseHelper;
import com.kingdee.util.NumericExceptionSubItem;

public class TeamBankApplyFacadeHelper extends FacadeBaseHelper{
	public void teamBankApplyFacade(Context ctx) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		generateVoucherTemp(ctx);
	}
	
	

	@Override
	public BOSObjectType getBosType() {
		// TODO Auto-generated method stub
		return new TeamBankApplyInfo().getBOSType();
	}

	@Override
	public String getSuffix() {
		// TODO Auto-generated method stub
		return "银团提款申请";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "T_CF_TeamBankApply";
	}



	public String getDefaultTemplateNum(Context ctx, String billId) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		String oql = "select isAccrue where id = '" + billId +"'";
		TeamBankApplyInfo billInfo = TeamBankApplyFactory.getLocalInstance(ctx).getTeamBankApplyInfo(oql );
		//不同的模板处理
		YesOrNoEnum isAccrue = billInfo.getIsAccrue();
		if (isAccrue == null) {
			throw new EASBizException(new NumericExceptionSubItem("",  "是否计提为空！"));
		}
		if (isAccrue.equals(YesOrNoEnum.YES)) {
			return "teamBankApply_JT";
		} else if (isAccrue.equals(YesOrNoEnum.NO)) {
			return "teamBankApply_TK";
		} else {
			throw new EASBizException(new NumericExceptionSubItem("",  "根据是否计提信息未匹配到对应的预制证模板编码！"));
		}
	}
}
