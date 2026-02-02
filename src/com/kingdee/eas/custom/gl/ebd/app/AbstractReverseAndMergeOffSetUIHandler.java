/**
 * output package name
 */
package com.kingdee.eas.custom.gl.ebd.app;

import com.kingdee.bos.Context;
import com.kingdee.eas.framework.batchHandler.RequestContext;
import com.kingdee.eas.framework.batchHandler.ResponseContext;


/**
 * output class name
 */
public abstract class AbstractReverseAndMergeOffSetUIHandler extends com.kingdee.eas.framework.app.CoreUIHandler

{
	public void handleActionOk(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionOk(request,response,context);
	}
	protected void _handleActionOk(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionCancle(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionCancle(request,response,context);
	}
	protected void _handleActionCancle(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}