package com.kingdee.eas.custom.basedata.app;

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

import com.kingdee.eas.framework.app.DataBaseControllerBean;
import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeCollection;
import com.kingdee.eas.custom.basedata.MoneyTypeFactory;
import com.kingdee.eas.custom.basedata.MoneyTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundCollection;
import com.kingdee.eas.custom.basedata.PayFundFactory;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.custom.basedata.SettlementTypeFactory;
import com.kingdee.eas.custom.basedata.SettlementTypeInfo;
import com.kingdee.eas.framework.ObjectBaseCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.DataBaseCollection;
import com.kingdee.eas.custom.basedata.SettlementTypeCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class SettlementTypeControllerBean extends AbstractSettlementTypeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.basedata.app.SettlementTypeControllerBean");
    
    
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
        SettlementTypeInfo si=(SettlementTypeInfo)model;
        
        String key=si.getEasNumber();
    	if(key!=null&&!key.equals(""))
    	{
    		 PayFundCollection pc= PayFundFactory.getLocalInstance(ctx).getPayFundCollection(" where number ='"+key+"'"); 	
    		 PayFundInfo pi=null;
    		 if(pc.size()<=0){//新增
    			
    			pi=new PayFundInfo();
    		}
    		else{//强制更新
    			 pi=pc.get(0);
    		}	
    		 pi.setNumber(key);
    			pi.setName(si.getEasName());
		
    			PayFundFactory.getLocalInstance(ctx).save(pi);
    			
    			si.setPayfund(pi);
    	 //需要同步更新，所有其他同样easNumber的SettlementType
    			
    			SelectorItemCollection sc=new SelectorItemCollection();
    			sc.add("payfund");
    			sc.add("easName");
    			sc.add("easNumber");
    		
    			SettlementTypeCollection stc=SettlementTypeFactory.getLocalInstance(ctx).getSettlementTypeCollection(" where easNumber='"+key+"' ");
    			for(int i=0;i<stc.size();i++){
    				SettlementTypeInfo ssi=stc.get(i);
    				ssi.setEasNumber(si.getEasNumber());
    				ssi.setEasName(si.getEasName());
    		        ssi.setPayfund(pi);
    				SettlementTypeFactory.getLocalInstance(ctx).updatePartial(ssi, sc);
    			}
    			
    	}    	
    	return super._submit(ctx, si);
    }
}