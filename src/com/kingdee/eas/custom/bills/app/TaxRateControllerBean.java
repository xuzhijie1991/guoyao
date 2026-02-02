package com.kingdee.eas.custom.bills.app;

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
import com.kingdee.eas.framework.ObjectBaseCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.TenBizType;
import com.kingdee.eas.custom.basedata.TenBizTypeInfo;
import com.kingdee.eas.custom.bills.TaxRateCollection;
import com.kingdee.eas.custom.bills.TaxRateFactory;

import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.DataBaseCollection;
import com.kingdee.eas.framework.Result;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.eas.custom.bills.TaxRateInfo;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class TaxRateControllerBean extends AbstractTaxRateControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bills.app.TaxRateControllerBean");
    
    
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	TaxRateInfo taxRateInfo = (TaxRateInfo) model;
    	if(taxRateInfo.getCostType()==null){	
    		throw new EASBizException(new NumericExceptionSubItem("","费用类型不能为空"));
    	}
    	if(taxRateInfo.getBizType()==null){	
    		throw new EASBizException(new NumericExceptionSubItem("","业务类型不能为空"));
    	}
    	if(taxRateInfo.getTax()==null){	
    		throw new EASBizException(new NumericExceptionSubItem("","税率不能为空"));
    	}
    	TaxRateCollection taxRateCollection = TaxRateFactory.
    		getLocalInstance(ctx).
    		getTaxRateCollection("select *, costType.*,bizType.* where costType.id = '"+taxRateInfo.getCostType().getId()+"' and bizType.id = '"+taxRateInfo.getBizType().getId()+"' and startUsing = 1");
    	for (int i = 0; i < taxRateCollection.size(); i++) {
			taxRateCollection.get(i).setStartUsing(false);
			TaxRateFactory.getLocalInstance(ctx).update(new ObjectUuidPK(taxRateCollection.get(i).getId()),taxRateCollection.get(i));
		}
    	return super._submit(ctx, model);
    }
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	TaxRateInfo taxRateInfo = (TaxRateInfo) model;
    	if(CheckValue.getValueIsNull(taxRateInfo.getCostType())){	
    		throw new EASBizException(new NumericExceptionSubItem("","款项类型不能为空"));
    	}
    	if(CheckValue.getValueIsNull(taxRateInfo.getBizType())){	
    		throw new EASBizException(new NumericExceptionSubItem("","业务类型不能为空"));
    	}
    	if(CheckValue.getValueIsNull(taxRateInfo.getTax())){	
    		throw new EASBizException(new NumericExceptionSubItem("","税率不能为空"));
    	}
    	if(CheckValue.getValueIsNull(taxRateInfo.getTaxClassificationCode())){
    		throw new EASBizException(new NumericExceptionSubItem("","税收分类不能为空"));
    	}
    	return super._save(ctx, model);
    }
}