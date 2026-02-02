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
public abstract class AbstractIncomeCertificationListUIHandler extends com.kingdee.eas.framework.app.ListUIHandler

{
	public void handleActionTraceDown(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionTraceDown(request,response,context);
	}
	protected void _handleActionTraceDown(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionTraceUp(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionTraceUp(request,response,context);
	}
	protected void _handleActionTraceUp(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}