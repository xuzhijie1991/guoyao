/**
 * output package name
 */
package com.kingdee.eas.custom.basedata.app;

import com.kingdee.bos.Context;
import com.kingdee.eas.framework.batchHandler.RequestContext;
import com.kingdee.eas.framework.batchHandler.ResponseContext;


/**
 * output class name
 */
public abstract class AbstractBizPeriodSigleWayListUIHandler extends com.kingdee.eas.framework.app.ListUIHandler

{
	public void handleActionGenerateBizPeriod(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionGenerateBizPeriod(request,response,context);
	}
	protected void _handleActionGenerateBizPeriod(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
	public void handleActionInitBizPeriod(RequestContext request,ResponseContext response, Context context) throws Exception {
		_handleActionInitBizPeriod(request,response,context);
	}
	protected void _handleActionInitBizPeriod(RequestContext request,ResponseContext response, Context context) throws Exception {
	}
}