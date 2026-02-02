/**
 * output package name
 */
package com.kingdee.eas.custom.bills.app;

import com.kingdee.bos.Context;
import com.kingdee.eas.framework.batchHandler.RequestContext;
import com.kingdee.eas.framework.batchHandler.ResponseContext;


/**
 * output class name
 */
public abstract class AbstractIncomeConfirmEditUIHandler extends com.kingdee.eas.framework.app.CoreBillEditUIHandler

{
	public void handleactionIncomeConfi(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleactionIncomeConfi(request,response,context);
	}
	protected void _handleactionIncomeConfi(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleactionCalAmount(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleactionCalAmount(request,response,context);
	}
	protected void _handleactionCalAmount(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}