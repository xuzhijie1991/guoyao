/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.app;

import com.kingdee.bos.Context;
import com.kingdee.eas.framework.batchHandler.RequestContext;
import com.kingdee.eas.framework.batchHandler.ResponseContext;


/**
 * output class name
 */
public abstract class AbstractActProVoucherEditUIHandler extends com.kingdee.eas.framework.app.CoreBillEditUIHandler

{
	public void handleActionToVoid(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionToVoid(request,response,context);
	}
	protected void _handleActionToVoid(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionReduction(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionReduction(request,response,context);
	}
	protected void _handleActionReduction(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}