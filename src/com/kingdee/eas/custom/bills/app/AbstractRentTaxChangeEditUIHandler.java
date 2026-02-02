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
public abstract class AbstractRentTaxChangeEditUIHandler extends com.kingdee.eas.framework.app.CoreBillEditUIHandler

{
	public void handleActionUpdateBasis(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionUpdateBasis(request,response,context);
	}
	protected void _handleActionUpdateBasis(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionCreateVoucher(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionCreateVoucher(request,response,context);
	}
	protected void _handleActionCreateVoucher(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionTemplate(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionTemplate(request,response,context);
	}
	protected void _handleActionTemplate(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionImport(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionImport(request,response,context);
	}
	protected void _handleActionImport(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionUpdateDtata(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionUpdateDtata(request,response,context);
	}
	protected void _handleActionUpdateDtata(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}