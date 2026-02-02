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

import com.kingdee.eas.custom.basedata.CostTypeCollection;
import com.kingdee.eas.custom.basedata.CostTypeFactory;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeFactory;
import com.kingdee.eas.custom.basedata.MoneyTypeInfo;
import com.kingdee.eas.framework.app.DataBaseControllerBean;
import com.kingdee.eas.framework.ObjectBaseCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.custom.basedata.MoneyTypeCollection;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.DataBaseCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class MoneyTypeControllerBean extends AbstractMoneyTypeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.basedata.app.MoneyTypeControllerBean");
    
    
    
    
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
        MoneyTypeInfo mi=(MoneyTypeInfo)model;
        
        String key=mi.getEasNumber();
    	if(key!=null&&!key.equals(""))
    	{
    		 CostTypeCollection cc= CostTypeFactory.getLocalInstance(ctx).getCostTypeCollection(" where number ='"+key+"'"); 	
    		 CostTypeInfo ci=null;
    		 if(cc.size()<=0){//新增
    			
    			ci=new CostTypeInfo();
    		}
    		else{//强制更新
    			 ci=cc.get(0);
    		}	
    		    ci.setNumber(key);
    			ci.setName(mi.getEasName());
    			ci.setZLHT(mi.isIsContract());
    			ci.setSKGL(mi.isIsRev());
    			ci.setFKGL(mi.isIsPay());
    			ci.setYSGL(mi.isIsPre());
    		
    			CostTypeFactory.getLocalInstance(ctx).save(ci);
    			
    			mi.setCostType(ci);
    	 //需要同步更新，所有其他同样easNumber的moneyType
    			
    			SelectorItemCollection sc=new SelectorItemCollection();
    			sc.add("costType");
    			sc.add("easName");
    			sc.add("easNumber");
    			sc.add("isContract");
    			sc.add("isPay");
    			sc.add("isRev");
    			sc.add("isPre");
    			MoneyTypeCollection mc=MoneyTypeFactory.getLocalInstance(ctx).getMoneyTypeCollection(" where easNumber='"+key+"' ");
    			for(int i=0;i<mc.size();i++){
    				MoneyTypeInfo mmi=mc.get(i);
    				mmi.setEasNumber(mi.getEasNumber());
    				mmi.setEasName(mi.getEasName());
    				mmi.setIsContract(mi.isIsContract());
    				mmi.setIsRev(mi.isIsRev());
    				mmi.setIsPay(mi.isIsPay());
    				mmi.setIsPre(mi.isIsPre());
    				MoneyTypeFactory.getLocalInstance(ctx).updatePartial(mmi, sc);
    			}
    			
    	}    	
    	return super._submit(ctx, mi);
    }
}