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
public abstract class AbstractRebateShareListUIHandler extends com.kingdee.eas.framework.app.CoreBillListUIHandler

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
	public void handleActionVerifyShare(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionVerifyShare(request,response,context);
	}
	protected void _handleActionVerifyShare(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionRefVoucher(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionRefVoucher(request,response,context);
	}
	protected void _handleActionRefVoucher(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}