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

import com.kingdee.eas.custom.basedata.TenantBizTypeCollection;
import com.kingdee.eas.framework.app.DataBaseControllerBean;
import com.kingdee.eas.framework.ObjectBaseCollection;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.Result;
import com.kingdee.eas.custom.basedata.TenantBizTypeInfo;
import com.kingdee.eas.custom.businessbills.EleasingFacadeFactory;
import com.kingdee.eas.framework.DataBaseCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class TenantBizTypeControllerBean extends AbstractTenantBizTypeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.basedata.app.TenantBizTypeControllerBean");
    //弃用
  @Override
protected IObjectPK _submit(Context ctx, IObjectValue model)
		throws BOSException, EASBizException {
	// TODO Auto-generated method stub

	  
		// TODO Auto-generated method stub
      //仅供测试调用接口
   	
   	
   //	String testJson="{\"companyNumber\":\"ORG001\",\"bizDepart\":\"DEP001\",\"subBizDepart\":\"DEP001-001\",\"bizType\":\"直租\",\"contractId\":\"\",\"contractNumber\":\"BIZ001\",\"tenantId\":\"TEN011\",\"tenantName\":\"承租人011改2\",\"supplierId\":\"SUP011\",\"supplierName\":\"供应商011改2\",\"contractStatus\":\"已审核\",\"startDate\":\"2019-03-01\",\"endDate\":\"2020-03-01\",\"euipment\":\"10000\",\"deposit\":\"5000\",\"initialPayment\":\"3000\",\"hirePurchase\":\"2000\",\"netfinancing\":\"1000\",\"charge\":\"700\",\"consult\":\"500\",\"premium\":\"200\",\"rebate\":\"100\",\"XIRR\":\"50\",\"IRR\":\"40\",\"interestRate\":\"22\",\"otherAmount\":\"11\",\"projectName\":\"XX公司汽车租赁\",\"projectId\":\"P-1234\",\"manager\":\"小明\",\"investment\":\"12000\",\"periodType\":\"period_type_0\",\"alsoRentInt\":\"12\"}";
   //	EleasingFacadeFactory.getLocalInstance(ctx).contractBase(testJson);
   	
	  
	  return super._submit(ctx, model);
}
}