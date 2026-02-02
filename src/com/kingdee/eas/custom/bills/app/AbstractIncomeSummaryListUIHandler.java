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
public abstract class AbstractIncomeSummaryListUIHandler extends com.kingdee.eas.framework.app.CoreBillListUIHandler

{
	public void handleActionTDPrint(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionTDPrint(request,response,context);
	}
	protected void _handleActionTDPrint(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionTDPrintPreview(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionTDPrintPreview(request,response,context);
	}
	protected void _handleActionTDPrintPreview(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionStopMonth(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionStopMonth(request,response,context);
	}
	protected void _handleActionStopMonth(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionStartMonth(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionStartMonth(request,response,context);
	}
	protected void _handleActionStartMonth(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionEditBiz(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionEditBiz(request,response,context);
	}
	protected void _handleActionEditBiz(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}