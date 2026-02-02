package com.kingdee.eas.custom.bills.app;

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
import com.kingdee.eas.custom.bills.RevVerifyEntryCollection;
import com.kingdee.eas.custom.bills.RevVerifyInfo;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.ObjectBaseCollection;
import java.lang.String;
import java.math.BigDecimal;

import com.kingdee.eas.framework.CoreBillBaseCollection;
import com.kingdee.eas.custom.bills.RevVerifyCollection;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class RevVerifyControllerBean extends AbstractRevVerifyControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.bills.app.RevVerifyControllerBean");
    
    @Override
    protected IObjectPK _save(Context ctx, IObjectValue model)
    		throws BOSException, EASBizException {
    	BigDecimal sumClaimAmount = BigDecimal.ZERO;
    	BigDecimal sumNoTaxAmount = BigDecimal.ZERO;
    	BigDecimal sumTax = BigDecimal.ZERO;
    	RevVerifyInfo revVerifyInfo = (RevVerifyInfo) model;
    	revVerifyInfo.setBizDate(new Date());
    	RevVerifyEntryCollection entryCollection = revVerifyInfo.getEntrys();
    	for (int i = 0; i < entryCollection.size(); i++) {
			sumClaimAmount = sumClaimAmount.add(entryCollection.get(i).getClaimAmount()==null?BigDecimal.ZERO:entryCollection.get(i).getClaimAmount());
			sumNoTaxAmount = sumNoTaxAmount.add(entryCollection.get(i).getNoTaxAmount()==null?BigDecimal.ZERO:entryCollection.get(i).getNoTaxAmount());
			sumTax = sumTax.add(entryCollection.get(i).getTax()==null?BigDecimal.ZERO:entryCollection.get(i).getTax());
		}
    	revVerifyInfo.setSumClaimAmount(sumClaimAmount);
    	revVerifyInfo.setSumNoTaxAmount(sumNoTaxAmount);
    	revVerifyInfo.setSumTax(sumTax);
    	return super._save(ctx, model);
    }
}