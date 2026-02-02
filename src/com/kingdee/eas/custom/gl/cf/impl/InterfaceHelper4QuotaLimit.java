package com.kingdee.eas.custom.gl.cf.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.AccountBankInfo;
import com.kingdee.eas.basedata.assistant.BankInfo;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.DataSouceEnum;
import com.kingdee.eas.custom.gl.cf.LoanTypeEnum;
import com.kingdee.eas.custom.gl.cf.QuotaLimitFactory;
import com.kingdee.eas.custom.gl.cf.QuotaLimitInfo;
import com.kingdee.eas.custom.gl.cf.utils.WebServiceBaseHelper;

/**
 * 扣额表接口处理类
 * @author Jer
 *
 */
public class InterfaceHelper4QuotaLimit extends InterfaceHelper4QuotaLimitBase{

	
	public String quotaLimit(Context ctx, String eleasingCode,
			String jsonStr) {
		String msg = null;
		try {
			quotaLimitEAS(ctx, eleasingCode, jsonStr);
		} catch (Exception e) {
			msg = e.getMessage();
			e.printStackTrace();
		}
		return msg;
	}

	private void quotaLimitEAS(Context ctx, String eleasingCode,
			String jsonStr) throws EASBizException, BOSException {
		//初始化json报文
		JSONObject jsonObj = initJsonStr(ctx, eleasingCode, jsonStr);
		//落库
		QuotaLimitInfo info = genBill(ctx, jsonObj);
		IObjectPK pk = QuotaLimitFactory.getLocalInstance(ctx).addnew(info);
		bindEleasingCodeAndBizPk(ctx, eleasingCode, pk);
	}

}
