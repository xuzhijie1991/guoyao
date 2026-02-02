package com.kingdee.eas.custom.businessbills.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.Date;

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

import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import java.math.BigDecimal;

import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.base.form.core.UserDefinedData.client.UserDefinedDataMainUI.intComparator;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterCollection;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterEntryInfo;
import com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryCollection;
import com.kingdee.eas.custom.businessbills.TenantContractEntryFactory;
import com.kingdee.eas.custom.businessbills.TenantContractEntryInfo;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class AdjustInterestMatterControllerBean extends AbstractAdjustInterestMatterControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.businessbills.app.AdjustInterestMatterControllerBean");
    
    
    
    
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    
    	AdjustInterestMatterInfo ai=(AdjustInterestMatterInfo)model;
    	
    	boolean needUpdateCon=false;
    	if(ai.getTakeEffectDate()==null){
    		needUpdateCon=true;
    		ai.setTakeEffectDate(new Date());
    	}

    	TenantContractInfo toUpdateInfo=ai.getContractNo();
    	TenantContractCollection tc=TenantContractFactory.getLocalInstance(ctx).getTenantContractCollection("select *,Tenant.*,TenBizType.*,Entrys.*,entrys.taxRate.*,AssEntrys.*,AssEntrys.costType.*,AssEntrys.taxRate.*,RevCalEntry.* where id='"+toUpdateInfo.getId()+"' ");
    	if(tc.size()>0){
    		toUpdateInfo=tc.get(0);	
            //更新合同的最新版本号
        	if(needUpdateCon){
    		BigDecimal versionBefore=toUpdateInfo.getVersion()==null?BigDecimal.ONE:toUpdateInfo.getVersion();
        	for(int i=0;i<ai.getEntrys().size();i++){
        		ai.getEntrys().get(i).setVersionBefore(versionBefore.toString());
        	}
        	for(int j = 0 ; j < ai.getFundEntrys().size() ; j++){
        		ai.getFundEntrys().get(j).setVersionBefore(versionBefore.toString());
        	}
        	}
    	}
    	
    	IObjectPK pk= super._save(ctx, ai);
    
       return pk;
    }
    
    
}