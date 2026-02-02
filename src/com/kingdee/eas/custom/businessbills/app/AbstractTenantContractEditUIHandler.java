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
public abstract class AbstractTenantContractEditUIHandler extends com.kingdee.eas.framework.app.CoreBillEditUIHandler

{
	public void handleActionBillEdit(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionBillEdit(request,response,context);
	}
	protected void _handleActionBillEdit(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionIncDisCal(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionIncDisCal(request,response,context);
	}
	protected void _handleActionIncDisCal(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionRentChange(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionRentChange(request,response,context);
	}
	protected void _handleActionRentChange(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionGenerateChangeManage(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionGenerateChangeManage(request,response,context);
	}
	protected void _handleActionGenerateChangeManage(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionGenerateRentCreat(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionGenerateRentCreat(request,response,context);
	}
	protected void _handleActionGenerateRentCreat(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionExportData(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionExportData(request,response,context);
	}
	protected void _handleActionExportData(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionNewExport(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionNewExport(request,response,context);
	}
	protected void _handleActionNewExport(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionNewImport(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionNewImport(request,response,context);
	}
	protected void _handleActionNewImport(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}