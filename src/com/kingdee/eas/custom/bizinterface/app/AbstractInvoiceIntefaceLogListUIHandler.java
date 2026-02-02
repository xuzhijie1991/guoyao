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
public abstract class AbstractInvoiceIntefaceLogListUIHandler extends com.kingdee.eas.framework.app.ListUIHandler

{
	public void handleActionReRunMore(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionReRunMore(request,response,context);
	}
	protected void _handleActionReRunMore(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}