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
public abstract class AbstractRentSequenceReportHandler extends com.kingdee.eas.framework.app.TableEditUIHandler

{
	public void handleActionBtn(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionBtn(request,response,context);
	}
	protected void _handleActionBtn(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}