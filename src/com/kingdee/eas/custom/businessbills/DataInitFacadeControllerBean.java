package com.kingdee.eas.custom.businessbills;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.metadata.IMetaDataPK;
import com.kingdee.bos.metadata.rule.RuleExecutor;
import com.kingdee.bos.metadata.MetaDataPK;
//import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.framework.ejb.AbstractEntityControllerBean;
import com.kingdee.bos.framework.ejb.AbstractBizControllerBean;
//import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.service.ServiceContext;
import com.kingdee.bos.service.IServiceContext;


public class DataInitFacadeControllerBean extends AbstractDataInitFacadeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.businessbills.DataInitFacadeControllerBean");
    
    
    @Override
    protected void _contractInit(Context ctx) throws BOSException {
    	// TODO Auto-generated method stub    
    	try{
    	new  ContractInitUtil().importContract(ctx);
    	super._contractInit(ctx);
    	}catch(Exception e){
    		throw new BOSException(e.getMessage());
    	}
    }
    
    @Override
    protected void _contractRentInit(Context ctx) throws BOSException {
    	// TODO Auto-generated method stub
    	
    	try {
			new ContractInitUtil().importContractRent(ctx);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	super._contractRentInit(ctx);
    }
    
    @Override
    //同步资金序列
    protected void _actRevInit(Context ctx) throws BOSException {
    	// TODO Auto-generated method stub
    	try{
    	new  actRevInitUtil().importActRev(ctx);
    	}catch(Exception e){
    		throw new BOSException(e.getMessage());
    	}
    	super._actRevInit(ctx);
    }
    
    @Override
    protected void _revBillInit(Context ctx) throws BOSException {
    	// TODO Auto-generated method stub
    	try{
    	new revBillInitUtil().importRevBill(ctx);
    	}catch(Exception e){
    		throw new BOSException(e.getMessage());
    	}
    	
    	super._revBillInit(ctx);
    }
}