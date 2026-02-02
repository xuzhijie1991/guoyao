package com.kingdee.eas.custom.basedata.app;

import org.apache.log4j.Logger;
import com.kingdee.bos.*;
import com.kingdee.bos.ctrl.extcommon.server.DbUtil;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;

import java.lang.String;
import java.sql.SQLException;
import com.kingdee.eas.fi.arap.util.DBUtil;
import com.kingdee.eas.fm.common.FMIsqlFacadeFactory;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.Result;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceFactory;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.bills.IIncomeConfirmCacheTaskFacade;
import com.kingdee.eas.custom.bills.IncomeConfirmCacheTaskFacadeFactory;
import com.kingdee.eas.custom.gl.bizupdate.utils.DebitMappingUtil;
import com.kingdee.jdbc.rowset.IRowSet;

public class DebitAccountMappingControllerBean extends AbstractDebitAccountMappingControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.basedata.app.DebitAccountMappingControllerBean");

  
    @Override
    protected void _submit(Context ctx, IObjectPK pk, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	super._submit(ctx, pk, model);
    }
    
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	IObjectPK pk =  super._submit(ctx, model);
		IncomeConfirmCacheTaskFacadeFactory.getLocalInstance(ctx).debitMappingCheck("60", true);
    	return pk;
    }
    
    //更新开票单未生成凭证的会计科目和核算组合项id
    private boolean updateMakeInvoice(Context ctx, IObjectValue model)throws BOSException, EASBizException {
			DebitMappingUtil.init();
			IncomeConfirmCacheTaskFacadeFactory.getLocalInstance(ctx).debitMappingCheck("60", true);
//			
//			//查询开票单未生成凭证的条数
//			rs = DBUtil.executeQuery(ctx,"SELECT count(1) as count FROM T_IM_MakeInvoice where FIsVouchered = '0' AND FInvoiceDate > now()-60");
//	    	rs.next();
//	    	int count = rs.getInt("count");
//	    	int pageSize = 1;
//	    	//分批保存  更新会计科目和核算组合项id
//	    	for(int page = 0; page < Math.ceil((count+0.0)/pageSize); page++){
//	    		IRowSet rowSet = DBUtil.executeQuery(ctx, "select fid from T_IM_MakeInvoice where FIsVouchered = '0'  AND FInvoiceDate > now()-60 order by fnumber", page*pageSize, pageSize);
//	    		String ids= "";
//				while(rowSet.next()){
//					String id = rowSet.getString("fid");
//					ids += "'" + id + "'";
//					if(!rowSet.isLast()){
//						ids += ",";
//					}
//				}
//	    	
//	        	CoreBaseCollection col = MakeInvoiceFactory.getLocalInstance(ctx).getCollection("where id in (" +ids+")");
//	        	IIncomeConfirmCacheTaskFacade cacheTaskInstance = IncomeConfirmCacheTaskFacadeFactory.getLocalInstance(ctx);
//	        	for (int i = 0; i < col.size(); i++) {
//	        		cacheTaskInstance.debitMappingCache(col.get(i));
//				}
//	    	}
		System.out.println("更新成功");
		return true;
    }

}