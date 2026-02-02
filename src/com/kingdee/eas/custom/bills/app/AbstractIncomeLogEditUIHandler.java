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
public abstract class AbstractIncomeLogEditUIHandler extends com.kingdee.eas.framework.app.CoreBillEditUIHandler

{
	public void handleActionResetState(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionResetState(request,response,context);
	}
	protected void _handleActionResetState(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionRedo(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionRedo(request,response,context);
	}
	protected void _handleActionRedo(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}