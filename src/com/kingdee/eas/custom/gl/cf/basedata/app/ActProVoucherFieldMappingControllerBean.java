package com.kingdee.eas.custom.gl.cf.basedata.app;

import org.apache.log4j.Logger;
import javax.ejb.*;
import java.rmi.RemoteException;
import com.kingdee.bos.*;
import com.kingdee.bos.util.BOSObjectType;
import com.kingdee.bos.util.BOSUuid;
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
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingCollection;
import com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingFactory;
import com.kingdee.eas.custom.gl.cf.basedata.IActProVoucherFieldMapping;

import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.DataBaseCollection;
import com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ActProVoucherFieldMappingControllerBean extends AbstractActProVoucherFieldMappingControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.gl.cf.basedata.app.ActProVoucherFieldMappingControllerBean");
   
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	return super._save(ctx, model);
    }
    
    @Override
    protected IObjectPK _submit(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	// TODO Auto-generated method stub
    	ActProVoucherFieldMappingInfo billInfo = (ActProVoucherFieldMappingInfo) model;
    	String name = billInfo.getName();
    	String field = billInfo.getField();
    	if (StringUtils.isEmpty(name) || StringUtils.isEmpty(field)) {
    		throw new EASBizException(new NumericExceptionSubItem("", "请维护辅助账类型名称和对应的字段名称"));
    	}
    	BOSUuid billId = billInfo.getId();
    	IActProVoucherFieldMapping localInstance = ActProVoucherFieldMappingFactory.getLocalInstance(ctx);
    	String oql = "where (name = '" + name +"' or field = '" + field + "')";
    	if (billId != null) {
    		oql = oql + " and id != '" + billId.toString() +"'";
    	}
    	ActProVoucherFieldMappingCollection collection = localInstance.getActProVoucherFieldMappingCollection(oql);
		if (collection != null && collection.size() > 0) {
			throw new EASBizException(new NumericExceptionSubItem("", "辅助账类型" + name + "或者对应的字段" + field +"已经维护，请勿重复添加"));
    	}
    	System.out.println("单据ID:" + billId);
    	return super._submit(ctx, model);
    }
}