/**
 * output package name
 */
package com.kingdee.eas.custom.bizinterface.app;

import com.kingdee.bos.Context;
import com.kingdee.eas.framework.batchHandler.RequestContext;
import com.kingdee.eas.framework.batchHandler.ResponseContext;


/**
 * output class name
 */
public abstract class AbstractInvoiceIntefaceLogEditUIHandler extends com.kingdee.eas.framework.app.EditUIHandler

{
	public void handleActionReRunInvoiceLog(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionReRunInvoiceLog(request,response,context);
	}
	protected void _handleActionReRunInvoiceLog(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}