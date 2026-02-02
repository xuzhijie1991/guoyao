package com.kingdee.eas.custom.gl.dei.basedata.app;

import java.util.HashMap;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.bizupdate.utils.BizUpdateUtils;
import com.kingdee.eas.custom.gl.dei.basedata.ParamsConfigFactory;
import com.kingdee.eas.custom.gl.dei.basedata.ParamsConfigInfo;
import com.kingdee.eas.fi.gl.app.VoucherImportTest;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class ParamsConfigControllerBean extends AbstractParamsConfigControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.dei.basedata.app.ParamsConfigControllerBean");
    
    
    @Override
    protected IObjectPK _addnew(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	ParamsConfigInfo billInfo = (ParamsConfigInfo)model;
    	checkBaseData(ctx, billInfo);
    	return super._addnew(ctx, model);
    }
    
	@Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
		ParamsConfigInfo billInfo = (ParamsConfigInfo)model;
		checkBaseData(ctx, billInfo);
    	return super._save(ctx, model);
    }
    
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	ParamsConfigInfo billInfo = (ParamsConfigInfo)model;
    	checkBaseData(ctx, billInfo);
    	return super._submit(ctx, model);
    }
    private void checkBaseData(Context ctx, ParamsConfigInfo billInfo) throws EASBizException, BOSException {
		// TODO Auto-generated method stub
		String number = billInfo.getNumber();
		if (StringUtils.isEmpty(number)) {
			throw new EASBizException(new NumericExceptionSubItem("", "编码必填"));
		}
		String oql = "where number = '" + number + "'";
		if (billInfo.getId() != null) {
			oql += " and id != '" + billInfo.getId().toString() + "'";
		}
		ParamsConfigInfo configInfo = ParamsConfigFactory.getLocalInstance(ctx).getParamsConfigCollection(oql).get(0);
		if (configInfo != null) {
			throw new EASBizException(new NumericExceptionSubItem("", "数据已存在"));
		}
	}
}