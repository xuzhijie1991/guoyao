package com.kingdee.eas.custom.gl.autovoucher.app;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigCollection;
import com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigFactory;
import com.kingdee.eas.custom.gl.autovoucher.CreatorAutoSumitConfigInfo;
import com.kingdee.eas.custom.gl.autovoucher.ICreatorAutoSumitConfig;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;

public class CreatorAutoSumitConfigControllerBean extends AbstractCreatorAutoSumitConfigControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.autovoucher.app.CreatorAutoSumitConfigControllerBean");
    @Override
    protected IObjectPK _addnew(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	model.put("number", "CONFIG-" + String.valueOf(System.currentTimeMillis()));
    	model.put("description", "999");
    	check(ctx, (CreatorAutoSumitConfigInfo)model);
    	return super._addnew(ctx, model);
    }
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	check(ctx, (CreatorAutoSumitConfigInfo)model);
    	return super._save(ctx, model);
    }
    private void check(Context ctx, CreatorAutoSumitConfigInfo billInfo) throws EASBizException, BOSException{
    	UserInfo voucherUser = billInfo.getVoucherUser();
    	if (voucherUser == null) {
    		throw new  EASBizException(new NumericExceptionSubItem("", "凭证制单人不能为空"));
    	}
    	String oql = "where voucherUser.id = '" + voucherUser.getId().toString() + "'";
    	if (billInfo.getId() != null) {
    		oql += " and id <> '" + billInfo.getId().toString() + "'";
    	}
    	ICreatorAutoSumitConfig instance = CreatorAutoSumitConfigFactory.getLocalInstance(ctx);
    	CreatorAutoSumitConfigCollection col = instance.getCreatorAutoSumitConfigCollection(oql);
    	if (col != null && col.size() > 0) {
    		throw new  EASBizException(new NumericExceptionSubItem("", "凭证制单人" + voucherUser.getName() + "已经维护"));
    	}
    	String description = billInfo.getDescription();
    	if (StringUtils.isEmpty(description)) {
    		throw new  EASBizException(new NumericExceptionSubItem("", "描述不能为空，默认999"));
    	}
    }
    @Override
    protected void _save(Context ctx, IObjectPK pk, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	super._save(ctx, pk, model);
    }
    
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	check(ctx, (CreatorAutoSumitConfigInfo)model);
    	return super._submit(ctx, model);
    }
}