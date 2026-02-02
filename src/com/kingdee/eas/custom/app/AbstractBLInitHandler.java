/**
 * output package name
 */
package com.kingdee.eas.custom.app;

import com.kingdee.bos.Context;
import com.kingdee.eas.framework.batchHandler.RequestContext;
import com.kingdee.eas.framework.batchHandler.ResponseContext;


/**
 * output class name
 */
public abstract class AbstractBLInitHandler extends com.kingdee.eas.framework.app.CoreUIHandler

{
	public void handleActionSelectHead(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionSelectHead(request,response,context);
	}
	protected void _handleActionSelectHead(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionSelectEntry(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionSelectEntry(request,response,context);
	}
	protected void _handleActionSelectEntry(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionSelectAssEntry(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionSelectAssEntry(request,response,context);
	}
	protected void _handleActionSelectAssEntry(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionImpHead(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionImpHead(request,response,context);
	}
	protected void _handleActionImpHead(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionImpEntry(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionImpEntry(request,response,context);
	}
	protected void _handleActionImpEntry(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionImpAssEntry(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionImpAssEntry(request,response,context);
	}
	protected void _handleActionImpAssEntry(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionSelectHead2(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionSelectHead2(request,response,context);
	}
	protected void _handleActionSelectHead2(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionImpTax(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionImpTax(request,response,context);
	}
	protected void _handleActionImpTax(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}