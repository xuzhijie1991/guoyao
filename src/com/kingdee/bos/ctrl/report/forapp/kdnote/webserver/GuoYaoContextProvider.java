package com.kingdee.bos.ctrl.report.forapp.kdnote.webserver;

import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.bizshare.ConnectException;
import com.kingdee.bos.ctrl.reportone.kdrs.biz.IBizContext;

public class GuoYaoContextProvider implements IContextProvider {

	private Context ctx;
	
	public GuoYaoContextProvider(Context ctx) {
		super();
		this.ctx = ctx;
	}
	
	public IBizContext getBizContext(Context context) {
		IBizContext bizCtx = null;
	    try {
	    	bizCtx = KDNoteWebServerHelper.makeContext(this.ctx);
		} catch (ConnectException e) {
			e.printStackTrace();
		}
		return bizCtx;
	}

}
