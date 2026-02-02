package com.kingdee.eas.custom.businessbills;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import net.sf.json.JSONObject;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.gl.customer.CustomerPostFacadeFactory;
import com.kingdee.eas.custom.gl.customer.client.CustomerImpInfo;
import com.kingdee.util.NumericExceptionSubItem;
/**
 * Eleasing业财一体化接口主体
 * @author YuShuSoft & FangWenTao
 * @updater weishengli @2020-12-15
 */
public class EleasingFacadeControllerBeanEx extends EleasingFacadeControllerBean {
	
	//日志
	private static Logger logger = Logger.getLogger("com.kingdee.eas.custom.businessbills.EleasingFacadeControllerBeanEx");

	@Override
	protected String _customerChange(Context ctx, String csm,
			String eleasingCode) throws BOSException, EASBizException {
		logger.info("客商名称变更接口调用，交易码是：" + eleasingCode);
		try {
			JSONObject fromObject = JSONObject.fromObject(csm);
			fromObject.put("eleasingCode", eleasingCode);
			fromObject.put("bizSysNo", "eleasing");
			csm = fromObject.toString();
		} catch (Exception e) {
			//json解析失败不错其他处理
		}
		return CustomerPostFacadeFactory.getLocalInstance(ctx).customerChange(csm);
	}
	
	@Override
	protected String _customerChange(Context ctx, String csm,
			String eleasingCode, String bizSysNo) throws BOSException,
			EASBizException {
		logger.info("客商名称变更接口调用，交易码是：" + eleasingCode);	
		try {
			JSONObject fromObject = JSONObject.fromObject(csm);
			fromObject.put("eleasingCode", eleasingCode);
			fromObject.put("bizSysNo", bizSysNo);
			csm = fromObject.toString();
		} catch (Exception e) {
			//json解析失败不错其他处理
		}
		return CustomerPostFacadeFactory.getLocalInstance(ctx).customerChange(csm);
	}

}