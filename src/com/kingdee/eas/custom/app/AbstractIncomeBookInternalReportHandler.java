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
public abstract class AbstractIncomeBookInternalReportHandler extends com.kingdee.eas.framework.app.CoreUIHandler

{
	public void handleActionBtu(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionBtu(request,response,context);
	}
	protected void _handleActionBtu(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionPrePage(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionPrePage(request,response,context);
	}
	protected void _handleActionPrePage(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionNextPage(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionNextPage(request,response,context);
	}
	protected void _handleActionNextPage(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionExportAll(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionExportAll(request,response,context);
	}
	protected void _handleActionExportAll(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}