package com.kingdee.eas.custom.gl.bizupdate.basedata.app;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.EASBizException;

public class BizMethodControllerBean extends AbstractBizMethodControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.bizupdate.basedata.app.BizMethodControllerBean");
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stu4	
//    	DealWorkUtils.dealWork(ctx, bizSysNo);
    	return super._save(ctx, model);
    }
}