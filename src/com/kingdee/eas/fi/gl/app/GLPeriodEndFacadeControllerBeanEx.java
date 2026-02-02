package com.kingdee.eas.fi.gl.app;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.fi.cas.utils.PeriodUtils;
import com.kingdee.eas.fi.gl.GLPeriodEndException;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.util.app.ContextUtil;
import org.apache.log4j.Logger;
public class GLPeriodEndFacadeControllerBeanEx extends
		GLPeriodEndFacadeControllerBean {
	private static Logger log = Logger
	.getLogger(GLPeriodEndFacadeControllerBeanEx.class);
	@Override
	protected int _closePeriod(Context ctx, String comId,  boolean isCheckVch)
			throws GLPeriodEndException, BOSException, EASBizException {
		log.info("扩展_closePeriod");
		// TODO Auto-generated method stub
		System.out.println("扩展_closePeriod");
		int result = super._closePeriod(ctx, comId, isCheckVch);
		if (result == 0) {
			//结账成功，推送凭证
			CompanyOrgUnitInfo company = getCugetCurrentCompany(ctx, comId);
			PeriodInfo period = GlUtils.getCurrentPeriod(ctx, comId);
			System.out.println("单组织结账，公司：" + company.getNumber() + "；期间：" + period.getNumber());
		}
		return result;
	}
	
	@Override
	protected int _unclosePeriod(Context ctx) throws BOSException,
			EASBizException {
		// TODO Auto-generated method stub
		log.info("扩展_unclosePeriod");
		System.out.println("扩展_unclosePeriod");
		int result = super._unclosePeriod(ctx);
		if (result == 0) {
			//结账成功，推送凭证
			CompanyOrgUnitInfo company = getCugetCurrentCompany(ctx);
			String curCompanyID = company.getId().toString();
			PeriodInfo[] aryPrd = GlUtils.getStartCurrentPeriod(ctx, curCompanyID);
			System.out.println("单组织反结账，公司：" + company.getNumber() + "；期间：" + aryPrd[1].getNumber());
		}
		return result;
	}
	
	private CompanyOrgUnitInfo getCugetCurrentCompany(Context ctx) throws EASBizException, BOSException {
		String curCompanyID = ContextUtil.getCurrentFIUnit(ctx).getId()
			.toString();
		return getCugetCurrentCompany(ctx, curCompanyID);
	}

	private CompanyOrgUnitInfo getCugetCurrentCompany(Context ctx, String comId) throws EASBizException, BOSException{
		SelectorItemCollection sic = GlUtils.getCompanySic();

		return GlUtils.getCurrentCompany(ctx, comId, sic, true);
	}
}
