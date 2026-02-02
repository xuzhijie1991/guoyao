package com.kingdee.eas.custom.gl.bizupdate.bills.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.Date;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK; //import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean; //import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacade;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogFactory;
import com.kingdee.eas.custom.gl.bizupdate.bills.BizInteractLogInfo;
import com.kingdee.eas.custom.gl.bizupdate.bills.IBizInteractLog;
import com.kingdee.eas.custom.gl.bizupdate.bills.utils.BizInterfaceLogUtils;
import com.kingdee.eas.custom.gl.bizupdate.bills.utils.PushToBizSysUtils;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.tm.im.util.GenerateInvoiceMiddleBillUtil;
import com.kingdee.eas.tm.im.util.HttpClientToInterface;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

import java.lang.String;

public class BizInteractLogHelperFacadeControllerBean extends
		AbstractBizInteractLogHelperFacadeControllerBean {
	private static Logger logger = Logger
			.getLogger("com.kingdee.eas.custom.gl.bizupdate.bills.app.BizInteractLogHelperFacadeControllerBean");

	
	
	protected void _deal(Context ctx, String bizSysNo, String bizMethodNo,
			String tranNo, String data, int state) throws BOSException, EASBizException {
		if (StringUtils.isEmpty(bizSysNo)) {
			return;
		}
		BizInterfaceLogUtils utils = new BizInterfaceLogUtils();
		switch (state) {
		case 1:
			// 新建
			utils.addNewBizLog(ctx, bizSysNo, bizMethodNo, tranNo);
			break;
		case 2:
			// 成功
			utils.updateBizLogState(ctx, bizSysNo, bizMethodNo, tranNo,
					StateEnum.SUCCESS, data);
			break;
		case 3:
			// 失败
			utils.updateBizLogState(ctx, bizSysNo, bizMethodNo, tranNo,
					StateEnum.FAIL, data);
			break;
		case 4:
			// 手动执行
			// 业务接口回调
			new PushToBizSysUtils().callbackBiz(ctx, bizSysNo, bizMethodNo, tranNo, data, true);
			break;
		case 5:
			// 业务接口回调
			new PushToBizSysUtils().callbackBiz(ctx, bizSysNo, bizMethodNo, tranNo, data, false);
			break;
		case 6:
			// 发票回传回调
			new PushToBizSysUtils().callbackInvoiceOrPrint(ctx, bizSysNo, data);
			break;
		default:
			logger.error("未知指令");
			break;
		}
	}


}