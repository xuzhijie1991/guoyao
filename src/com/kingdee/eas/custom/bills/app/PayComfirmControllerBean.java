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

import com.kingdee.eas.framework.app.CoreBillBaseControllerBean;
import com.kingdee.eas.base.codingrule.CodingRuleCollection;
import com.kingdee.eas.base.codingrule.CodingRuleFactory;
import com.kingdee.eas.base.codingrule.CodingRuleInfo;
import com.kingdee.eas.base.codingrule.CodingRuleManagerFactory;
import com.kingdee.eas.custom.bills.PayComfirmInfo;
import com.kingdee.eas.custom.bills.PaymentManagementInfo;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.custom.bills.PayComfirmCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.custom.util.CheckValue;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.Result;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class PayComfirmControllerBean extends AbstractPayComfirmControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bills.app.PayComfirmControllerBean");
    
@Override
protected IObjectPK _save(Context ctx, IObjectValue model)
		throws BOSException, EASBizException {

	PayComfirmInfo pi=(PayComfirmInfo)model;
	if(pi.getNumber()==null||pi.getNumber().equals(""))
	{
		
		CodingRuleCollection codingCollection = CodingRuleFactory.getLocalInstance(ctx).getCodingRuleCollection("where isEnabled='1' and businessObjectID='"+pi.getBOSType().toString()+"'");//编码规则id
		if(codingCollection.size()>0){
		String number= CodingRuleManagerFactory.getLocalInstance(ctx).getNumber(pi,codingCollection.get(0));
		pi.setNumber(number);
		}
	}
	
	if(!CheckValue.getValueIsNull(pi.getContract())){
		TenantContractInfo ti = null;
		pi.setCompany(pi.getContract().getCompany());
		//投放审批，打上isdone标记，可以前台查看到合同
		ti = TenantContractFactory.getLocalInstance(ctx).getTenantContractInfo(new ObjectUuidPK(pi.getContract().getId()));
		ti.setIsDone(true);
		TenantContractFactory.getLocalInstance(ctx).update(new ObjectUuidPK(pi.getContract().getId()), ti);
	}else{
		throw new EASBizException(new NumericExceptionSubItem("","业务合同编号不能为空"));
	}

	return super._save(ctx, pi);
}
}