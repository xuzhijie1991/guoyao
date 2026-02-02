package com.kingdee.eas.custom.gl.cf.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;

import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.SingleBankApplyFactory;
import com.kingdee.eas.custom.gl.cf.SingleBankApplyInfo;
import com.kingdee.eas.custom.gl.cf.YesOrNoEnum;
import com.kingdee.eas.custom.gl.cf.facade.AccruedInterestFacadeHelper;
import com.kingdee.eas.custom.gl.cf.facade.CostShareFacadeHelper;
import com.kingdee.eas.custom.gl.cf.facade.PaymentCAPFacadeHelper;
import com.kingdee.eas.custom.gl.cf.facade.PaymentFINFacadeHelper;
import com.kingdee.eas.custom.gl.cf.facade.PaymentRFFacadeHelper;
import com.kingdee.eas.custom.gl.cf.facade.QuotaLimitFacadeHelper;
import com.kingdee.eas.custom.gl.cf.facade.RepayCapitalAndInterestFacadeHelper;
import com.kingdee.eas.custom.gl.cf.facade.SingleBankApplyFacadeHelper;
import com.kingdee.eas.custom.gl.cf.facade.SingleBankChangeFacadeHelper;
import com.kingdee.eas.custom.gl.cf.facade.TeamBankApplyFacadeHelper;
import com.kingdee.util.StringUtils;

public class ArcVoucherCFFacadeControllerBean extends AbstractArcVoucherCFFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.cf.app.ArcVoucherCFFacadeControllerBean");
    protected void _genSingleBankApplyVoucher(Context ctx)throws BOSException, EASBizException {
    	new SingleBankApplyFacadeHelper().singleBankApplyFacade(ctx);
    }
    @Override
	protected void _genSingleBankChangeVoucher(Context ctx) throws BOSException, EASBizException {
//    	new SingleBankChangeFacadeHelper().singleBankChangeFacade(ctx);
	}
    protected void _genTeamBankApplyVoucher(Context ctx)throws BOSException, EASBizException
    {
    	new TeamBankApplyFacadeHelper().teamBankApplyFacade(ctx);
    }
    protected void _genRepayCapitalAndInterestVoucher(Context ctx)throws BOSException, EASBizException
    {
    	new RepayCapitalAndInterestFacadeHelper().repayCapitalAndInterestFacade(ctx);
    }
    protected void _genQuotaLimitVoucher(Context ctx)throws BOSException, EASBizException
    {
    	new QuotaLimitFacadeHelper().quotaLimitFacade(ctx);
    }
    protected void _genPaymentCAPVoucher(Context ctx)throws BOSException, EASBizException
    {
    	new PaymentCAPFacadeHelper().paymentCAPFacade(ctx);
    }
    protected void _genPaymentFINVoucher(Context ctx)throws BOSException, EASBizException
    {
    	new PaymentFINFacadeHelper().paymentFINFacade(ctx);
    }
    protected void _genPaymentRFVoucher(Context ctx)throws BOSException, EASBizException
    {
    	new PaymentRFFacadeHelper().paymentRFFacade(ctx);
    }
    protected void _genAccruedInterestVoucher(Context ctx)throws BOSException, EASBizException
    {
    	new AccruedInterestFacadeHelper().accruedInterestFacade(ctx);
    }
    protected void _genCostShareVoucher(Context ctx)throws BOSException, EASBizException
    {
    	new CostShareFacadeHelper().costShareFacade(ctx);
    }
    
    
    
	@Override
	protected String _getDefaultTemplateNum(Context ctx, String billId) throws BOSException,
			EASBizException {
		if (StringUtils.isEmpty(billId)) {
			return null;
		}
		ObjectUuidPK objectUuidPK = new ObjectUuidPK(billId);
		BOSObjectType objectType = objectUuidPK.getObjectType();
		String bosTypeStr = objectType.toString();
		
		if ("B2E55963".equals(bosTypeStr)) {
			//单体银行申请提款
			return new SingleBankApplyFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		if ("ACB7FC5B".equals(bosTypeStr)) {
			//单体银行申请变更
			return new SingleBankChangeFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		if ("2B96DD2E".equals(bosTypeStr)) {
			//银团提款申请
			return new TeamBankApplyFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		if ("2866B747".equals(bosTypeStr)) {
			//还本付息
			return new RepayCapitalAndInterestFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		if ("DC4BCE4A".equals(bosTypeStr)) {
			//扣额表
			return new QuotaLimitFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		if ("F7E0B213".equals(bosTypeStr)) {
			//费用付款资金
			return new PaymentCAPFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		if ("F7E0BE4C".equals(bosTypeStr)) {
			//费用付款财务
			return new PaymentFINFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		if ("CE308BB3".equals(bosTypeStr)) {
			//费用付款红冲
			return new PaymentRFFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		if ("6CA278A6".equals(bosTypeStr)) {
			//会计利息
			return new AccruedInterestFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		if ("C293410B".equals(bosTypeStr)) {
			//费用分摊
			return new CostShareFacadeHelper().getDefaultTemplateNum(ctx, billId);
		}
		
		return null;
	}
}