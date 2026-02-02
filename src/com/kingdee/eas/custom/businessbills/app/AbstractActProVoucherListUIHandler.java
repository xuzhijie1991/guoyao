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
public abstract class AbstractActProVoucherListUIHandler extends com.kingdee.eas.framework.app.CoreBillListUIHandler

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