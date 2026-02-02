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
public abstract class AbstractContractPackageEditUIHandler extends com.kingdee.eas.framework.app.CoreBillEditUIHandler

{
	public void handlecountAmount(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handlecountAmount(request,response,context);
	}
	protected void _handlecountAmount(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handlerefreshBase(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handlerefreshBase(request,response,context);
	}
	protected void _handlerefreshBase(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handlerefreshVouch(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handlerefreshVouch(request,response,context);
	}
	protected void _handlerefreshVouch(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleactionExportEdit(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleactionExportEdit(request,response,context);
	}
	protected void _handleactionExportEdit(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleactionImportEdit(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleactionImportEdit(request,response,context);
	}
	protected void _handleactionImportEdit(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}