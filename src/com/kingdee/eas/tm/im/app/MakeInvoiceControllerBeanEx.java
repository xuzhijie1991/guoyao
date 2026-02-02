package com.kingdee.eas.tm.im.app;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.extcommon.server.DbUtil;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.orm.ORMCoreException;
import com.kingdee.eas.base.dap.DAPAssistant;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.auxacct.AssistantHGInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.bizupdate.utils.DebitMappingUtil;
import com.kingdee.eas.custom.gl.dei.util.DeiUtil;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.tm.im.MakeInvoiceEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.jdbc.rowset.IRowSet;

public class MakeInvoiceControllerBeanEx extends MakeInvoiceControllerBean{
	@Override
	protected IObjectPK _save(Context ctx, IObjectValue model)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		model.put("invoiceType", DeiUtil.transInvoiceType(model.getString("invoiceTypeExt")));
		this.repairRed(ctx, model);
		return super._save(ctx, model);
	}
	
	@Override
	public IObjectPK[] saveBatchData(Context ctx, CoreBaseCollection colls)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		return super.saveBatchData(ctx, colls);
	}
	
	@Override
	protected IObjectPK _addnew(Context ctx, IObjectValue model)
			throws BOSException, EASBizException {
		// TODO Auto-generated method stub
		model.put("invoiceType", DeiUtil.transInvoiceType(model.getString("invoiceTypeExt")));
		this.repairRed(ctx, model);
		return super._addnew(ctx, model);
	}
	
	// Richard-2023-Start
	private void repairRed(Context ctx, IObjectValue model) throws BOSException, EASBizException {
		MakeInvoiceInfo info = (MakeInvoiceInfo)model;
		for(int k = 0; k < info.getEntries().size(); k ++) {
			MakeInvoiceEntryInfo entry = info.getEntries().get(k);
			if(entry.getPriceTax() != null && entry.getPriceTax().compareTo(BigDecimal.ZERO) < 0) {
				BigDecimal principal = entry.getBigDecimal("principal");
				BigDecimal interest = entry.getBigDecimal("interest");
				if(principal != null && principal.compareTo(BigDecimal.ZERO) > 0) {
					principal = principal.multiply(new BigDecimal(-1));
				}
				if(interest != null && interest.compareTo(BigDecimal.ZERO) > 0) {
					interest = interest.multiply(new BigDecimal(-1));
				}
				entry.setBigDecimal("principal", principal);
				entry.setBigDecimal("interest", interest);
			}
		}
	}
	// Richard-2023-End
}
