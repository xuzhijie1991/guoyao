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
import com.kingdee.eas.custom.businessbills.ContractChangeCollection;
import com.kingdee.eas.custom.businessbills.ContractChangeFactory;
import com.kingdee.eas.custom.businessbills.ContractChangeInfo;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class ContractChangeControllerBean extends AbstractContractChangeControllerBean
{
    private static Logger logger =
        Logger.getLogger("com.kingdee.eas.custom.businessbills.app.ContractChangeControllerBean");
    
    
    private boolean hasDiff=false;
    @Override
    protected void _genByContractDiff(Context ctx, IObjectValue oldContract,
    		IObjectValue newContract) throws BOSException {
    	// TODO Auto-generated method stub
    
    	TenantContractInfo otinfo=(TenantContractInfo)oldContract;
    	TenantContractInfo ntinfo=(TenantContractInfo)newContract;
    	if(otinfo==null||ntinfo==null){
    		throw new BOSException("变更的新/旧单必填");
    	}
    	
    	
    	ContractChangeInfo toSaveInfo=new ContractChangeInfo();
    	hasDiff=false;
    	
    	toSaveInfo.setBizDate(new Date());
    	
    	toSaveInfo.setContractNumber(ntinfo.getNumber());

     	toSaveInfo.setTenBizTypeBefore(otinfo.getTenBizType());
    	toSaveInfo.setTenBizType(ntinfo.getTenBizType());
    	
    	toSaveInfo.setStartDateBefore(otinfo.getStartDate());
    	toSaveInfo.setStartDate(ntinfo.getStartDate());
 
    	toSaveInfo.setEndDateBefore(otinfo.getEndDate());
    	toSaveInfo.setEndDate(ntinfo.getEndDate());
    	
    	toSaveInfo.setChangeType("金额变更");
    	
    	toSaveInfo.setVersionBefore(otinfo.getVersion()==null?"1.0":otinfo.getVersion().setScale(1).toString());
       	toSaveInfo.setVersionAfter(ntinfo.getVersion()==null?"1.0":ntinfo.getVersion().setScale(1).toString());
    	
    	toSaveInfo.setEquipmentBefore(otinfo.getEuipment());
    	toSaveInfo.setEquipmentAfter(ntinfo.getEuipment());
    	toSaveInfo.setEquipment(getDiff(ntinfo.getEuipment(),otinfo.getEuipment()));
    	
    	toSaveInfo.setTotalRentBefore(otinfo.getTotalRent());
    	toSaveInfo.setTotalRentAfter(ntinfo.getTotalRent());
    	toSaveInfo.setTotalRent(getDiff(ntinfo.getTotalRent(),otinfo.getTotalRent()));
    	
    	toSaveInfo.setTotalInterestBefore(otinfo.getTotalInterest());
    	toSaveInfo.setTotalInterestAfter(ntinfo.getTotalInterest());
    	toSaveInfo.setTotalInterest(getDiff(ntinfo.getTotalInterest(),otinfo.getTotalInterest()));
    	
    	toSaveInfo.setNoTaxInterestBefore(otinfo.getTotalInterestNoTax());
    	toSaveInfo.setNoTaxInterestAfter(ntinfo.getTotalInterestNoTax());
    	toSaveInfo.setNoTaxInterest(getDiff(ntinfo.getTotalInterestNoTax(),otinfo.getTotalInterestNoTax()));
    	
    	toSaveInfo.setDepositBefore(otinfo.getDeposit());
    	toSaveInfo.setDepositAfter(ntinfo.getDeposit());
    	toSaveInfo.setDeposit(getDiff(ntinfo.getDeposit(),otinfo.getDeposit()));
    	
    	toSaveInfo.setInitialPaymentBefore(otinfo.getInitialPayment());
    	toSaveInfo.setInitialPaymentAfter(ntinfo.getInitialPayment());
    	toSaveInfo.setInitialPayment(getDiff(ntinfo.getInitialPayment(),otinfo.getInitialPayment()));
    	
    	toSaveInfo.setHirePurchaseBefore(otinfo.getHirePurchase());
    	toSaveInfo.setHirePurchaseAfter(ntinfo.getHirePurchase());
    	toSaveInfo.setHirePurchase(getDiff(ntinfo.getHirePurchase(),otinfo.getHirePurchase()));
    	
    	toSaveInfo.setChargeBefore(otinfo.getCharge());
    	toSaveInfo.setChargeAfter(ntinfo.getCharge());
    	toSaveInfo.setCharge(getDiff(ntinfo.getCharge(),otinfo.getCharge()));
    	
    	toSaveInfo.setConsultBefore(otinfo.getConsult());
    	toSaveInfo.setConsultAfter(ntinfo.getConsult());
    	toSaveInfo.setConsult(getDiff(ntinfo.getConsult(),otinfo.getConsult()));
    	
    	toSaveInfo.setInsuranceLesseeBefore(otinfo.getPremiumIn());
    	toSaveInfo.setInsuranceLesseeAfter(ntinfo.getPremiumIn());
    	toSaveInfo.setInsuranceLessee(getDiff(ntinfo.getPremiumIn(),otinfo.getPremiumIn()));
    	
    	toSaveInfo.setInsuranceLessorBefore(otinfo.getPremiumOut());
    	toSaveInfo.setInsuranceLessorAfter(ntinfo.getPremiumOut());
    	toSaveInfo.setInsuranceLessor(getDiff(ntinfo.getPremiumOut(),otinfo.getPremiumOut()));
    	
    	toSaveInfo.setRebateBefore(otinfo.getRebate());
    	toSaveInfo.setRebateAfter(ntinfo.getRebate());
    	toSaveInfo.setRebate(getDiff(ntinfo.getRebate(),otinfo.getRebate()));
    	
    	toSaveInfo.setOtherAmountBefore(otinfo.getOtherAmount());
    	toSaveInfo.setOtherAmountAfter(ntinfo.getOtherAmount());
    	toSaveInfo.setOtherAmount(getDiff(ntinfo.getOtherAmount(),otinfo.getOtherAmount()));
    	
    	toSaveInfo.setOtherOutBefore(otinfo.getOtherOut());
    	toSaveInfo.setOtherOutAfter(ntinfo.getOtherOut());
    	toSaveInfo.setOtherOut(getDiff(ntinfo.getOtherOut(),otinfo.getOtherOut()));
    	
    	//toSaveInfo.setTotalRentBefore(otinfo.getTotalRent());
    	//toSaveInfo.setTotalRentAfter(ntinfo.getTotalRent());
    	//toSaveInfo.setNetfinancing(getDiff(ntinfo.getNetfinancing(),otinfo.getNetfinancing()));
    	
    	
    	if(hasDiff)
    	{
    		try{
    	ContractChangeFactory.getLocalInstance(ctx).save(toSaveInfo);	
    		}catch(Exception e){
    			throw new BOSException("保存合同变更差异单失败："+e.getMessage());
    		}
    	}
    	else{
    		hasDiff=false;
    	}
    	super._genByContractDiff(ctx, oldContract, newContract);
    }
    
    
    
    private BigDecimal getDiff(BigDecimal a,BigDecimal b){
    	BigDecimal rs=BigDecimal.ZERO;
    	if(a==null)
    	{
    	 if(b==null){
    		rs=BigDecimal.ZERO;
    	 }
    	 else{
    		 rs=rs.subtract(b);
    		 hasDiff=true;
    	 }
    	}
    	else{
    	 if(b==null){
    		 rs=a;
    		 hasDiff=true;
    	 }else{
    		 rs=a.subtract(b);
    		 if(rs.compareTo(BigDecimal.ZERO)==0){
    			
    		 }
    		 else{
    			 hasDiff=true; 
    		 }
    	 }	
    		
    	}
    	
    	return rs;
    }
}