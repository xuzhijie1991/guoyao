package com.kingdee.eas.custom.gl.stopstartofinterest.basedata.app;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.facade.CommonUtilFacadeFactory;
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogInfo;

public class InterestCalLogControllerBean extends AbstractInterestCalLogControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.stopstartofinterest.basedata.app.InterestCalLogControllerBean");
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	InterestCalLogInfo billInfo = (InterestCalLogInfo)model;
    	base(ctx, billInfo);
    	return super._save(ctx, billInfo);
    }
    
    @Override
    protected IObjectPK _addnew(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	InterestCalLogInfo billInfo = (InterestCalLogInfo)model;
    	base(ctx, billInfo);
    	return super._addnew(ctx, model);
    }
    
    private void base(Context ctx, InterestCalLogInfo billInfo) throws BOSException, EASBizException{
    	billInfo.put("prefix", "CTSSLOG");
    	billInfo.setNumber(CommonUtilFacadeFactory.getLocalInstance(ctx).getCustomNum(billInfo, 6));
    	billInfo.setLastUpdateTime(new Timestamp(new Date().getTime()));
    }
}