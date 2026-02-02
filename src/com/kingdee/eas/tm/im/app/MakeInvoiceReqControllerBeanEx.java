package com.kingdee.eas.tm.im.app;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.dei.util.DeiUtil;

public class MakeInvoiceReqControllerBeanEx extends MakeInvoiceReqControllerBean {
	@Override
	protected IObjectPK _save(Context ctx, IObjectValue model)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		model.put("invoiceType", DeiUtil.transInvoiceType(model.getString("invoiceTypeExt")));
		return super._save(ctx, model);
	}
	
	@Override
	protected IObjectPK _addnew(Context ctx, IObjectValue model)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		model.put("invoiceType", DeiUtil.transInvoiceType(model.getString("invoiceTypeExt")));
		return super._addnew(ctx, model);
	}
}
