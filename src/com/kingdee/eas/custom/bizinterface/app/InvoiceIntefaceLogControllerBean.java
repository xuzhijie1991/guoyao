package com.kingdee.eas.custom.bizinterface.app;

import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.*;

import java.lang.String;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bizinterface.util.JsonCacheUtil;
import com.kingdee.eas.tm.im.util.ResInvoice4EleasingInterfaceUtil;

public class InvoiceIntefaceLogControllerBean extends AbstractInvoiceIntefaceLogControllerBean
{
    private static Logger logger =  Logger.getLogger("com.kingdee.eas.custom.bizinterface.app.InvoiceIntefaceLogControllerBean");

    /**
     * 服务器读取文件
     */
	@Override
	protected String _readDateFromFileByJsonCashUtil(Context ctx,String dyncFolder, String dyncFileName, String characterCode)throws BOSException, EASBizException {
		return JsonCacheUtil.readDateFromFile(dyncFolder, dyncFileName, characterCode);
	}

	/**
	 * 服务器读取配置文件
	 */
	@Override
	protected void _callEleasingInterfaceRes(Context ctx,String requestDateJsonStr) throws BOSException, EASBizException {
		JSONObject param = JSONObject.parseObject(requestDateJsonStr);
		if(param.containsKey("isCancelSuccess")) {
			boolean isCancelSuccess = param.getBooleanValue("isCancelSuccess");
			if(isCancelSuccess) {
				ResInvoice4EleasingInterfaceUtil.callEleasingInterfaceNoLog(param, ctx);
				return;
			}
		}
		ResInvoice4EleasingInterfaceUtil.callEleasingInterface(JSONObject.parseObject(requestDateJsonStr),ctx);
	}
	
}